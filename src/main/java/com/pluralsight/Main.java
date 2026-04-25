package com.pluralsight;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LocalDateTime today = LocalDateTime.now();
        ZonedDateTime gmtTime = ZonedDateTime.now(ZoneId.of("GMT"));
        ZonedDateTime pstTime = ZonedDateTime.now(ZoneId.of("US/Pacific"));
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        DateTimeFormatter fmtt;
        System.out.println(today.format(fmt));
        fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        System.out.println(today.format(fmt));
        fmt = DateTimeFormatter.ofPattern("EEEE d, u");
        System.out.println(today.format(fmt));
        fmt = DateTimeFormatter.ofPattern("EEEE, MMM d, u");
        System.out.println(today.format(fmt));
        fmt = DateTimeFormatter.ofPattern("EEEE, MMM d, u HH:mm");
        System.out.println(gmtTime.format(fmt));
        fmt = DateTimeFormatter.ofPattern("HH:mm");
        fmtt = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
        System.out.println(pstTime.format(fmt) + " on " + pstTime.format(fmtt));





    }
}