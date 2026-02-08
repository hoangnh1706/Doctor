/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import dto.DoctorRequestDTO;
import dto.DoctorResponseDTO;
import java.util.HashMap;
import java.util.Map;
import model.Doctor;

/**
 *
 * @author Huy Hoang
 */
public class DoctorRepository {
    //Gia lap data base bang HashMap
    private HashMap<String, Doctor> doctorMap;

    //contructor
    public DoctorRepository() {
        doctorMap = new HashMap<>();
    }
    
    //Fuction 1: them bac si
    public boolean addDoctor(DoctorRequestDTO requestDTO) throws Exception{
        //Tao doi tuong doctor tu dto request
        Doctor doctor = new Doctor(
                requestDTO.getCode(),
                requestDTO.getName(),
                requestDTO.getSpecialization(),
                requestDTO.getAvailability()
        );
        
        //Luu bac si vao database
        doctorMap.put(doctor.getCode(), doctor);
        return true;
    }
    
    //Fuction 2: Cap nhat bac si
    public boolean updateDoctor(DoctorRequestDTO requestDTO)throws Exception{
        //Lay bac si tu database theo code
        Doctor doctor =  doctorMap.get(requestDTO.getCode());
        //cap nhat thong tin bac si
        doctor.setName(requestDTO.getName());
        doctor.setSpecialization(requestDTO.getSpecialization());
        doctor.setAvailability(requestDTO.getAvailability());
        return true;
    }
    
    //Fuction 3: Xoa bac si
    public boolean deleteDoctor(DoctorRequestDTO requestDTO) throws Exception{
        
        //xoa bac si theo code
        doctorMap.remove(requestDTO.getCode());
        return true;
    }
    
    //Fuction 4: Tim kiem bac si
    //Map<String Doctor responseDTO
    public Map<String, DoctorResponseDTO> searchDoctor(String input)throws Exception{
        //HashMap luu ket qua tim kiem
        Map<String, DoctorResponseDTO> result = new HashMap<>();
        
        //Duyet tat ca cac bac si trong database
        for (Doctor doctor : doctorMap.values()) {
            //Kiem tra dieu kien can tim
            if(doctor.getCode().contains(input)
                    ||doctor.getName().contains(input)
                    ||doctor.getSpecialization().contains(input)){
                //Neu thoa man , chuyen sang rsponseDTO va dua vao ket qua 
                result.put(doctor.getCode(), new DoctorResponseDTO(
                        doctor.getCode(),
                        doctor.getName(),
                        doctor.getSpecialization(),
                        doctor.getAvailability()
                )
                );
                     
            }
        }
        return result;
    }
    
    //Kiem tra xem bac si co ton tai trong database hay k
    public boolean isExistDoctor(String code){
        return doctorMap.containsKey(code);
    }
    
    //Kiem tra trung code doctor
    public boolean isDuplicate(String code){
        return doctorMap.containsKey(code);
    }
    
    //Kiem tra database xem co rong hay k
    public boolean isEmpty(){
        return doctorMap.isEmpty();
    }
}


