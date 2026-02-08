/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import constants.Message;
import dto.DoctorRequestDTO;
import dto.DoctorResponseDTO;
import java.util.HashMap;
import java.util.Map;
import repository.DoctorRepository;
import view.DoctorView;

/**
 *
 * @author Huy Hoang
 */
public class DoctorController {
    private DoctorRepository doctorRepository;
    private DoctorView doctorView;
    
    //Khoi tao controller gom view va repository
    public DoctorController() {
        doctorRepository = new DoctorRepository();
        doctorView = new DoctorView();
    }
    
   //Fuction 1: Them doctor
    public void addDoctor(DoctorRequestDTO request) throws Exception{
        //Kiem tra trung code truoc khi them
        if(doctorRepository.isDuplicate(request.getCode())){
            throw new Exception(Message.DUPLICATE);
        }
        doctorRepository.addDoctor(request);
    }
    
    //Fuction 2: Update doctor
    public void updateDoctor(DoctorRequestDTO request) throws Exception{
        //Kiem tra xem bac si co ton tai hay khong
        if(!doctorRepository.isExistDoctor(request.getCode())){
            throw new Exception(Message.NO_DOCTOR_AVAILABLE);
        }
        doctorRepository.updateDoctor(request);
    }
    
    //Fuction 3: delete doctor
    public void deleteDoctor(DoctorRequestDTO request)throws Exception{
        //Kiem tra xem doc tor co ton tai hay k
        if(!doctorRepository.isExistDoctor(request.getCode())){
            throw new Exception(Message.NO_DOCTOR_AVAILABLE);
        }
        doctorRepository.deleteDoctor(request);
    }
    
    //Fuction 4: Search doctor
    public void searchDoctor(String input)throws Exception{
        //Kiem tra dâtbase co du lieu truoc khi tim kiem
        if(doctorRepository.isEmpty()){
            throw new Exception(Message.DATABASE_EMPTY);
        }
        
        Map<String, DoctorResponseDTO> result
                = doctorRepository.searchDoctor(input);
        
        //Truyen du lieu sang view
        doctorView.setDoctorMap((HashMap<String, DoctorResponseDTO>) result);
        doctorView.display();
    }
}
