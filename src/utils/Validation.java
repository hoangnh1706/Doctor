/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

/**
 *
 * @author Huy Hoang
 */
import constants.Message;

public final class Validation {

    //private constructor
    private Validation() {
    }

    //Kiem tra chuoi hop le
    public static String getString(String input) throws Exception {
        if ((input.equals(null)) || (input.trim().isEmpty())) {
            throw new Exception(Message.EMPTY_INPUT);
        }
        return input.trim();
    }

    //Kiem tra va chuyen doi chuoi sang so nguyen duong
    public static int getPositiveInt(String input) throws Exception {
        try {
            int number = Integer.parseInt(input);
            if (number <= 0) {
                throw new Exception(Message.INVALID_RANGE);
            }
            return number;
        } catch (NumberFormatException e) {
            throw new Exception(Message.INVALID_NUMBER);
        }
    }

    //Kiem tra lua chon Menu nam trong khoang cho phep
    public static int getChoice(String input, int min, int max) throws Exception {
        try {
            int choice = Integer.parseInt(input);
            if ((choice < min) || (choice > max)) {
                throw new Exception(Message.INVALID_RANGE);
            }
            return choice;
        } catch (NumberFormatException e) {
            throw new Exception(Message.INVALID_NUMBER);
        }
    }

}
