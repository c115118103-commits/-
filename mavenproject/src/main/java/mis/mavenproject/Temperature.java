/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mis.mavenproject;

/**
 *
 * @author User
 */

public class Temperature {

    private double celsius;

    // 設定攝氏溫度
    public void setCelsius(double c) {
        celsius = c;
    }

    // 攝氏轉華氏
    public double toFahrenheit() {
        return celsius * 9 / 5 + 32;
    }

    // 判斷體感溫度
    public String suggest() {
        if (celsius < 15) {
            return "冷";
        } else if (celsius <= 27) {
            return "舒適";
        } else {
            return "熱";
        }
    }
}

