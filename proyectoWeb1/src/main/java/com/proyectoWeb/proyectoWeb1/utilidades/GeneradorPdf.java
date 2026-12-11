package com.proyectoWeb.proyectoWeb1.utilidades;

import java.io.OutputStream;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;

public class GeneradorPdf {
    /**
     * Genera un archivo PDF con el contenido proporcionado y lo escribe en el flujo de salida especificado.
     * @author Daniel
     * @param salida
     * @param contenido
     * @throws DocumentException
     */
    public void generarPdf(OutputStream salida, String contenido) throws DocumentException {
    // creación del documento PDF.
    Document documento = new Document();
    // conecta el documento con la salida.
    PdfWriter.getInstance(documento, salida);
    // abre el documento para escribir en él.
    documento.open();
    // agrega el texto como un párrafo al documento.
    documento.add(new Paragraph(contenido));
    // cierra el documento y termina de generar el pdf.
    documento.close();
}
}
