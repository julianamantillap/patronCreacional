/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.reportefactory;

/**
 *
 * @author julia
 */
public class ExcelReportFactory implements reportFactory{
    @Override
    public report createReport(){
        return new reportExcel();
    }
    
}
