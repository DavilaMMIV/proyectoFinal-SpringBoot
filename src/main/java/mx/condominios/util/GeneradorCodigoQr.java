package mx.condominios.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.qrcode.QRCodeWriter;

public final class GeneradorCodigoQr {
    private GeneradorCodigoQr() {
    }

    public static byte[] generarPng(String contenido) throws WriterException, IOException {
        var matriz = new QRCodeWriter().encode(contenido, BarcodeFormat.QR_CODE, 240, 240);
        var salida = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(matriz, "PNG", salida);
        return salida.toByteArray();
    }
}
