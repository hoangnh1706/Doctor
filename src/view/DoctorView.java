/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import dto.DoctorResponseDTO;
import java.util.Map;

/**
 *
 * @author Huy Hoang
 */
public class DoctorView {
    private Map<String,DoctorResponseDTO> doctorMap;
    
    //setter de controller truyen du lieu vao view
    public void setDoctorMap(Map<String, DoctorResponseDTO> doctorMap) {
        this.doctorMap = doctorMap;
    }
    
    //Hien thi thogn tin doctor

    
    public void display() {
        System.out.printf("%-10s%-15s%-20s%-10s\n", "Code", "Name", "Specialization", "Availability");
        //inra tung doctor
        for (DoctorResponseDTO doctor : doctorMap.values()) {
            System.out.println(doctor);
        }
    }
    
}
