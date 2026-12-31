package main;

import javax.swing.*;
import java.time.LocalTime;

public record Globals() {

    public static LocalTime now = LocalTime.now();
    public static String request_value_1 = "http://api.waqi.info/feed/A576154/?token=fa9794d456056c4ea3c6f3793565ec3acbb7b7d5";
    public static String request_value_2 = "http://api.waqi.info/feed/A899581/?token=fa9794d456056c4ea3c6f3793565ec3acbb7b7d5";
    public static String request_value_3 = "http://api.waqi.info/feed/A246502/?token=fa9794d456056c4ea3c6f3793565ec3acbb7b7d5";

    public static String name_1 = "Sofia, Sveta Troitsa";
    public static String name_2 = "Sofia, Bul Makedonia";
    public static String name_3 = "Valencia";

}
