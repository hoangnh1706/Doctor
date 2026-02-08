/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

/**
 *dto de tra du lieu qua view
 * constructor
 * getter
 * To String
 * @author Huy Hoang
 */
public class DoctorResponseDTO {
    private String code;
    private String name;
    private String specialization;
    private int availability;

    //Constructor co tham so
    public DoctorResponseDTO(String code, String name, String specialization, int availability) {
        this.code = code;
        this.name = name;
        this.specialization = specialization;
        this.availability = availability;
    }

    //getter de lay thong tin qua view

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public int getAvailability() {
        return availability;
    }
    
    //hien thi thong tin

    @Override
    public String toString() {
       return String.format("%-10s%-15s%-20s%-10d", code, name, specialization, availability);
    }
    
    
}
