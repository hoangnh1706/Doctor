/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package constants;

/**
 *
 * @author Admin
 */
public final class Message {

    //private constructor
    private Message() {

    }
    //Message cua so Menu
    public static final String MENU
            = "\n                               MENU\n"
            + "===========================================================================\n"
            + "1. Add doctor\n"
            + "2. Update Doctor\n"
            + "3. Delete Doctor\n"
            + "4. Search Doctor\n"
            + "5. Exit\n"
            + "===========================================================================";

    //Message thong bao nhap
    public static final String INPUT_CODE = "Enter Code:";
    public static final String INPUT_NAME = "Enter Name:";
    public static final String INPUT_SPECIALIZATION = "Enter Specialization:";
    public static final String INPUT_AVAILABILITY = "Enter Availability:";
    public static final String INPUT_CHOICE = "Enter your choice:";
    public static final String INPUT_SEARCH = "Enter Text:";
    //Message thong bao loi
    public static final String EMPTY_INPUT = "Input cannot be empty";
    public static final String INVALID_RANGE = "Value is out of allowed range";
    public static final String DATABASE_EMPTY = "Number must be greater than 0";
    public static final String DUPLICATE = "Doctor code is already existed!";
    public static final String INVALID_NUMBER = "Invalid number!";
    public static final String NO_DOCTOR_AVAILABLE = "No Doctor information available!";
}
