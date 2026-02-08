/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import constants.Message;
import controller.DoctorController;
import dto.DoctorRequestDTO;
import java.util.Scanner;
import utils.Validation;

/**
 *
 * @author Huy Hoang
 */
public class Main {
   public static void main(String[] args) {
        //Khoi tao nhap du lieu tu ban phim
        Scanner sc = new Scanner(System.in);
        DoctorController controller = new DoctorController();

        while (true) {
            //Hien thi Menu
            System.out.println(Message.MENU);
            System.out.print(Message.INPUT_CHOICE);

            try {
                //Lay lua chon Menu va kiem tra hop le
                int choice = Validation.getChoice(sc.nextLine(), 1, 5);
                //Xu ly theo lua chon cua nguoi dung
                switch (choice) {
                    case 1:
                        //Tao doi tuong dto de chua du lieu nhap vao
                        DoctorRequestDTO dto = new DoctorRequestDTO();
                        //Nhap code Doctor
                        System.out.print(Message.INPUT_CODE);
                        dto.setCode(Validation.getString(sc.nextLine()));
                        //Nhap ten doctor
                        System.out.print(Message.INPUT_NAME);
                        dto.setName(Validation.getString(sc.nextLine()));
                        //Nhap specialization
                        System.out.print(Message.INPUT_SPECIALIZATION);
                        dto.setSpecialization(Validation.getString(sc.nextLine()));
                        //Nhap availability
                        System.out.print(Message.INPUT_AVAILABILITY);
                        dto.setAvailability(Validation.getPositiveInt(sc.nextLine()));
                        //Goi controller de them quoc gia moi
                        controller.addDoctor(dto);
                        break;

                    case 2:
                        //Cap nhat thong tin dooctor
                        DoctorRequestDTO updateDto = new DoctorRequestDTO();
                        System.out.print(Message.INPUT_CODE);
                        String updateCode = Validation.getString(sc.nextLine());
                        updateDto.setCode(updateCode);
                        System.out.print(Message.INPUT_NAME);
                        updateDto.setName(Validation.getString(sc.nextLine()));
                        System.out.print(Message.INPUT_SPECIALIZATION);
                        updateDto.setSpecialization(Validation.getString(sc.nextLine()));
                        System.out.print(Message.INPUT_AVAILABILITY);
                        updateDto.setAvailability(Validation.getPositiveInt(sc.nextLine()));
                        controller.updateDoctor(updateDto);
                        break;

                    case 3:
                        //delete doctor
                        DoctorRequestDTO deletedto = new DoctorRequestDTO();
                        System.out.print(Message.INPUT_CODE);
                        String deleteCode = Validation.getString(sc.nextLine());
                        deletedto.setCode(deleteCode);
                        controller.deleteDoctor(deletedto);
                        break;

                    case 4:
                        //Tim kiem doctor
                        System.out.print(Message.INPUT_SEARCH);
                        String input = Validation.getString(sc.nextLine());
                        controller.searchDoctor(input);
                        break;

                    case 5:
                        //Thoat chuong trinh
                        return;
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
