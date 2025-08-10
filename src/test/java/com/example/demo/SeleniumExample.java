package com.example.demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;

public class SeleniumExample {
    public static void main(String[] args) {

        try {
            Process process = Runtime.getRuntime().exec("cmd /c C:\\Program Files (x86)\\LeiGod_Acc\\leigod_launcher.exe");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("hhhh");
            System.out.println("hhhh");
            System.out.println("hhhh");
            System.out.println("hhhh");
            System.out.println("hhhh");
            System.out.println("hhhh");
            System.out.println("hhhh");
        }


        // 设置ChromeDriver的路径
        System.setProperty("webdriver.chrome.driver", "D:\\software\\google\\driver\\chromedriver-win64\\chromedriver-win64\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");

        // 创建WebDriver实例
        WebDriver driver = new ChromeDriver();

        // 打开Google网站
        driver.get("https://www.baidu.com");

    }
}