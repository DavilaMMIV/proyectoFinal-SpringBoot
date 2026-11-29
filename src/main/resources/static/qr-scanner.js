"use strict";

const scannerPanel = document.getElementById("qr-scanner");
const video = document.getElementById("qr-camera");
const statusMessage = document.getElementById("qr-scanner-status");
const closeButton = document.getElementById("qr-scanner-stop");

let controls;
let scanTarget;
let scanSession = 0;

function stopCamera() {
    controls?.stop();
    controls = undefined;

    const stream = video.srcObject;
    if (stream instanceof MediaStream) {
        stream.getTracks().forEach((track) => track.stop());
    }
    video.srcObject = null;
}

function closeScanner() {
    scanSession++;
    stopCamera();
    scannerPanel.hidden = true;
    scanTarget = undefined;
}

function cameraError(error) {
    if (error?.name === "NotAllowedError" || error?.name === "PermissionDeniedError") {
        return "Se denegó el acceso a la cámara. Permite su uso en Brave e inténtalo de nuevo.";
    }
    if (error?.name === "NotFoundError" || error?.name === "DevicesNotFoundError") {
        return "No se encontró una cámara disponible.";
    }
    return "No se pudo iniciar el lector QR. Comprueba los permisos y vuelve a intentarlo.";
}

function registrarCodigo(codigo, session, streamControls) {
    if (session !== scanSession || !scanTarget) {
        streamControls.stop();
        return;
    }

    const { form, inputName } = scanTarget;
    const input = form.elements.namedItem(inputName);
    if (!(input instanceof HTMLInputElement)) {
        statusMessage.textContent = "No se encontró el campo que recibirá el código.";
        closeScanner();
        return;
    }

    input.value = codigo.trim();
    closeScanner();
    form.requestSubmit();
}

async function iniciarEscaner(button) {
    closeScanner();
    const activeSession = scanSession;
    scannerPanel.hidden = false;
    statusMessage.textContent = "Solicitando acceso a la cámara…";
    scanTarget = {
        form: button.closest("form"),
        inputName: button.dataset.qrInput
    };

    if (!window.isSecureContext) {
        statusMessage.textContent = "La cámara requiere HTTPS o abrir la aplicación en localhost.";
        return;
    }
    if (!navigator.mediaDevices?.getUserMedia) {
        statusMessage.textContent = "Este navegador no permite acceder a la cámara. Puedes ingresar el código manualmente.";
        return;
    }
    if (!window.ZXingBrowser?.BrowserQRCodeReader) {
        statusMessage.textContent = "No se pudo cargar el lector ZXing. Comprueba tu conexión e ingresa el código manualmente.";
        return;
    }

    try {
        const lector = new window.ZXingBrowser.BrowserQRCodeReader();
        const streamControls = await lector.decodeFromConstraints(
            { audio: false, video: { facingMode: { ideal: "environment" } } },
            video,
            (resultado, _error, controlesActivos) => {
                if (resultado) {
                    controls = controlesActivos;
                    registrarCodigo(resultado.getText(), activeSession, controlesActivos);
                }
            }
        );

        if (activeSession !== scanSession) {
            streamControls.stop();
            return;
        }
        controls = streamControls;
        statusMessage.textContent = "Apunta la cámara al código QR.";
    } catch (error) {
        stopCamera();
        statusMessage.textContent = cameraError(error);
    }
}

document.querySelectorAll("[data-qr-scan]").forEach((button) => {
    button.addEventListener("click", () => iniciarEscaner(button));
});

closeButton.addEventListener("click", closeScanner);
window.addEventListener("pagehide", stopCamera);
