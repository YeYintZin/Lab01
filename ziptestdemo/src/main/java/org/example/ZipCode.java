package main.java.org.example;

import java.util.Objects;

public class ZipCode {
    int Zip;
    int decimals;

    public ZipCode(int zip) {
        if (zip > 99999) {
            System.out.println(zip + " zip code is more than 5 digits");
        }
        this.Zip = zip;
    }

    public ZipCode(String BarCode) {
        if (BarCode.length() != 27) {
            System.out.println("Error!");
            return;
        }
//        for (char character : BarCode.toCharArray()) {
//            if (character == '0' || character == '1') {
//               System.out.println("Error! Bar code contains other than 0 or 1");
//                return;
//            }
//        }
        this.Zip = parseBarCode(BarCode);
    }

    public String GetBarCode() {
        if (Zip > 99999) {
            this.Zip = Integer.parseInt(String.valueOf(Zip).substring(String.valueOf(Zip).length() - 5));
        }
        String BarCode = "";
        String zipString = String.valueOf(Zip);
        if (Zip == 0) {
            zipString = "00000";
        }
        String[] nums = {"11000", "00011", "00101", "00110", "01001", "01010", "01100", "10001", "10010", "10100"};
        for (int i = 0; i < zipString.length(); i++) {
            BarCode += nums[Character.getNumericValue(zipString.charAt(i))];
        }
        return "1" + BarCode + "1";
    }

    public int parseBarCode(String BarCode) {
        String result = "";
        String twentyfive = BarCode.substring(1, BarCode.length() - 1);
        String[] nums = {"11000", "00011", "00101", "00110", "01001", "01010", "01100", "10001", "10010", "10100"};
        for (int i = 0; i < 25; i += 5) {
            String temp = twentyfive.substring(i, i + 5);
            for (int j = 0; j < 10; j++) {
                if (Objects.equals(temp, nums[j])) {
                    result += j;
                    break;
                }
            }
        }
        this.Zip = Integer.parseInt(result);
        return Integer.parseInt(result);
    }
}
