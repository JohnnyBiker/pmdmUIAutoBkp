package uiUtility;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortingUtilities {

    public static boolean isSortedIntegers(List<WebElement> sortedList, String order) {
        List<Integer> iList = new ArrayList<>();
        for (WebElement e : sortedList) {
            iList.add(Integer.parseInt(e.getText()));
        }
        if (order.toLowerCase().contains("desc")) {
            iList.sort(Collections.reverseOrder());
        } else {
            Collections.sort(iList);
        }
        for (int i = 0; i < sortedList.size(); i++) {
            if (!iList.get(i).equals(Integer.parseInt(sortedList.get(i).getText()))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isSortedStrings(List<WebElement> sortedList, String order) {
        List<String> wList = new ArrayList<>();
        for (WebElement e : sortedList) {
            wList.add(e.getText());
        }
        if (order.toLowerCase().contains("desc")) {
            wList.sort(Collections.reverseOrder());
        }
        else {
            Collections.sort(wList);
        }
        for (int i = 0; i < sortedList.size(); i++) {
//            System.out.println(wList.get(i));
//            System.out.println (sortedList.get(i).getText());
//            System.out.println();
            if (!wList.get(i).equals(sortedList.get(i).getText())) {
                System.out.println(wList.get(i));
                System.out.println (sortedList.get(i).getText());
                return false;
            }
        }
        return true;
    }

    public static boolean isSortedDates(List<WebElement> sortedList, String order) {
        List<LocalDate> dateList = new ArrayList<>();
        for (WebElement e : sortedList) {
            String date = e.getText();
            if (date.isBlank()) {
                dateList.add(LocalDate.of(1, 1, 1));
            } else {
                String[] parts = date.split("/");
                dateList.add(LocalDate.of(Integer.parseInt(parts[2]), Integer.parseInt(parts[0]), Integer.parseInt(parts[1])));
            }
        }
        if (order.toLowerCase().contains("desc")) {
            dateList.sort(Collections.reverseOrder());
        } else {
            Collections.sort(dateList);
        }
        for (int i = 0; i < sortedList.size(); i++) {
            String date = sortedList.get(i).getText();
            LocalDate d = date.isBlank() ? LocalDate.of(1, 1, 1) : LocalDate.of(Integer.parseInt(date.split("/")[2]), Integer.parseInt(date.split("/")[0]), Integer.parseInt(date.split("/")[1]));
            if (!dateList.get(i).equals(d)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isSortedDateTime(List<WebElement> sortedList, String order)
    {
        String format="";
        for(WebElement e:sortedList)
        {
            String date=e.getText();
            if(!date.isBlank())
            {
                format=date;
                break;
            }
        }
        if(format.isBlank())
        {
            return true;
        }
        if(format.length()==10 && format.charAt(2)=='/'
                && format.charAt(5)=='/')
            return isSortedDates(sortedList,order);
        else if(format.length()==24 && format.charAt(2)=='/'
                && format.charAt(5)=='/' && format.charAt(10)==' '
                && format.charAt(11)==',' && format.charAt(14)==':'
                && format.charAt(17)==':'  && format.charAt(20)=='.' )
         return   isSortedDateTimes(sortedList,order);
        //isSortedDateTimes // MM/dd/yyyy ,HH:mm:ss.SSS

        else if(format.length()==19 && format.charAt(2)=='/'
                && format.charAt(5)=='/' && format.charAt(10)==' '
                && format.charAt(13)==':' && format.charAt(16)==':' )
         return   isSortedDateTimes2(sortedList,order);
        //isSortedDateTimes2 // MM/dd/yyyy HH:mm:ss

        else if(format.length()==23 && format.charAt(4)=='-'
                && format.charAt(7)=='-' && format.charAt(10)==' '
                 && format.charAt(13)==':'
                && format.charAt(16)==':'  && format.charAt(19)=='.' )
            return    isSortedDateTimes3(sortedList,order);
        //isSortedDateTimes3 // 2025-01-27 02:06:42.021

        else if(format.length()==23 && format.charAt(2)=='/'
                && format.charAt(5)=='/' && format.charAt(10)==' '
                && format.charAt(13)==':'
                && format.charAt(16)==':'  && format.charAt(19)=='.' )
            return   isSortedDateTimes4(sortedList,order);
        //isSortedDateTimes4 // 08/30/2024 05:45:01.906

        else if((format.length()==20||format.length()==21)
                && format.charAt(2)=='/' && format.charAt(5)=='/'
                && format.charAt(10)==' ' && format.charAt(11)==','
                && format.contains(":") && !format.contains("."))
            return   isSortedDateTimes5(sortedList,order);

        else if(format.length()==25 && format.charAt(2)=='/'
                && format.charAt(5)=='/' && format.charAt(10)==' ' && format.charAt(12)==' '
                && format.charAt(11)==',' && format.charAt(15)==':'
                && format.charAt(18)==':'  && format.charAt(21)=='.')
            return   isSortedDateTimes6(sortedList,order);
            //isSortedDateTimes // MM/dd/yyyy , HH:mm:ss.SSS
        else
        {
            Assertions.fail("Date format is not supported "+format);
        }
        return false;
    }
    private static boolean isSortedDateTimes3(List<WebElement> sortedList, String order) //2025-01-27 02:06:42.021
    {
        List<LocalDate> dateList = new ArrayList<>();
        DateTimeFormatter dtFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
        for (WebElement e : sortedList) {
            String date = e.getText();
            dateList.add(date.isBlank() ? LocalDate.parse("0001-01-01 00:00:00.000", dtFormat) : LocalDate.parse(date, dtFormat));
        }
        if (order.toLowerCase().contains("desc")) {
            dateList.sort(Collections.reverseOrder());
        } else {
            Collections.sort(dateList);
        }
        for (int i = 0; i < sortedList.size(); i++) {
            String date = sortedList.get(i).getText();
            LocalDate d = date.isBlank() ? LocalDate.parse("0001-01-01 00:00:00.000", dtFormat) : LocalDate.parse(date, dtFormat);
            if (!dateList.get(i).equals(d)) {
                return false;
            }
        }
        return true;
    }
    //08/30/2024 05:45:01.906
    private static boolean isSortedDateTimes4(List<WebElement> sortedList, String order) {
       System.out.print("Inside isSortedDateTimes4");
        List<LocalDate> dateList = new ArrayList<>();
        DateTimeFormatter dtFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss.SSS");
        for (WebElement e : sortedList) {
            String date = e.getText();
            dateList.add(date.isBlank() ? LocalDate.parse("01/01/0001 00:00:00.000", dtFormat) : LocalDate.parse(date, dtFormat));
        }
        if (order.toLowerCase().contains("desc")) {
            dateList.sort(Collections.reverseOrder());
        }
        else {
            Collections.sort(dateList);
        }
        for (int i = 0; i < sortedList.size(); i++) {
            String date = sortedList.get(i).getText();
            LocalDate d = date.isBlank() ? LocalDate.parse("01/01/0001 00:00:00.000", dtFormat) : LocalDate.parse(date, dtFormat);
            if (!dateList.get(i).equals(d)) {
               System.out.println(dateList.get(i));
                System.out.println(d);
                return false;
            }
        }
        return true;
    }
//08/29/2024 , 01:08:46
    private static boolean isSortedDateTimes5(List<WebElement> sortedList, String order) {
        System.out.print("Inside isSortedDateTimes4");
        List<LocalDate> dateList = new ArrayList<>();
        DateTimeFormatter dtFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy , HH:mm:ss");
        for (WebElement e : sortedList) {
            String date = e.getText();

            if(date.length()==20)
            {
                date=date.substring(0,13)+"0"+date.substring(13);
            }
            System.out.println(date);
            dateList.add(date.isBlank() ? LocalDate.parse("01/01/0001 , 00:00:00", dtFormat) : LocalDate.parse(date, dtFormat));
        }
        if (order.toLowerCase().contains("desc")) {
            dateList.sort(Collections.reverseOrder());
        }
        else {
            Collections.sort(dateList);
        }
        for (int i = 0; i < sortedList.size(); i++) {
            String date = sortedList.get(i).getText();
            if(date.length()==20)
            {
                date=date.substring(0,13)+"0"+date.substring(13);
            }
            LocalDate d = date.isBlank() ? LocalDate.parse("01/01/0001 , 00:00:00", dtFormat) : LocalDate.parse(date, dtFormat);
            if (!dateList.get(i).equals(d)) {
                System.out.println(dateList.get(i));
                System.out.println(d);
                return false;
            }
        }
        return true;
    }

    private static boolean isSortedDateTimes6(List<WebElement> sortedList, String order) {
        List<LocalDate> dateList = new ArrayList<>();
        DateTimeFormatter dtFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy , HH:mm:ss.SSS");
        for (WebElement e : sortedList) {
            String date = e.getText();
            dateList.add(date.isBlank() ? LocalDate.parse("01/01/0001 , 00:00:00.000", dtFormat) : LocalDate.parse(date, dtFormat));
        }
        if (order.toLowerCase().contains("desc")) {
            dateList.sort(Collections.reverseOrder());
        } else {
            Collections.sort(dateList);
        }
        for (int i = 0; i < sortedList.size(); i++) {
            String date = sortedList.get(i).getText();
            LocalDate d = date.isBlank() ? LocalDate.parse("01/01/0001 , 00:00:00.000", dtFormat) : LocalDate.parse(date, dtFormat);
            if (!dateList.get(i).equals(d)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isSortedDateTimes(List<WebElement> sortedList, String order) {
        List<LocalDate> dateList = new ArrayList<>();
        DateTimeFormatter dtFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy ,HH:mm:ss.SSS");
        for (WebElement e : sortedList) {
            String date = e.getText();
            dateList.add(date.isBlank() ? LocalDate.parse("01/01/0001 ,00:00:00.000", dtFormat) : LocalDate.parse(date, dtFormat));
        }
        if (order.toLowerCase().contains("desc")) {
            dateList.sort(Collections.reverseOrder());
        } else {
            Collections.sort(dateList);
        }
        for (int i = 0; i < sortedList.size(); i++) {
            String date = sortedList.get(i).getText();
            LocalDate d = date.isBlank() ? LocalDate.parse("01/01/0001 ,00:00:00.000", dtFormat) : LocalDate.parse(date, dtFormat);
            if (!dateList.get(i).equals(d)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isSortedDateTimes2(List<WebElement> sortedList, String order) {
        List<LocalDate> dateList = new ArrayList<>();
        DateTimeFormatter dtFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");
        for (WebElement e : sortedList) {
            String date = e.getText();
            dateList.add(date.isBlank() ? LocalDate.parse("01/01/0001 00:00:00", dtFormat) : LocalDate.parse(date, dtFormat));
        }
        if (order.toLowerCase().contains("desc")) {
            dateList.sort(Collections.reverseOrder());
        } else {
            Collections.sort(dateList);
        }
        for (int i = 0; i < sortedList.size(); i++) {
            String date = sortedList.get(i).getText();
            LocalDate d = date.isBlank() ? LocalDate.parse("01/01/0001 00:00:00", dtFormat) : LocalDate.parse(date, dtFormat);
            if (!dateList.get(i).equals(d)) {
                return false;
            }
        }
        return true;
    }
}