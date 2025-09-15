/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.reportefactory;

import java.util.Scanner;

/**
 *
 * @author julia
 */
public class main {
    public static void main (String[]args){
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Ingrese el tipo de reporte que desea generar (puede ser PDF, Excel o HTML)");
        String reportType = scanner.nextLine().trim();
        
        reportFactory Factory = null;
        
        switch (reportType.toUpperCase()){
            case "PDF":
                Factory = new PDFReportFactory();
                break;
            case "EXCEL":
                Factory = new ExcelReportFactory();
                break;
            case "HTML":
                Factory = new HTMLReportFactory();
                break;
            default:
                System.out.println("tipo de reporte no disponible");
                scanner.close();
                return;
        }
        
        report Report = Factory.createReport();
        Report.generate();
        
        scanner.close();
    }
    


    
}
