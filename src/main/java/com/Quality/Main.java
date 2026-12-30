package com.Quality;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import javax.swing.table.DefaultTableCellRenderer;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.NoSuchElementException;

import com.github.cliftonlabs.json_simple.JsonArray;
import com.github.cliftonlabs.json_simple.JsonException;
import com.github.cliftonlabs.json_simple.JsonKey;
import com.github.cliftonlabs.json_simple.JsonObject;
import com.github.cliftonlabs.json_simple.Jsonable;
import com.github.cliftonlabs.json_simple.Jsoner;

public class Main {


    static JPanel colored(Color c) {
        JPanel p = new JPanel();
        p.setBackground(c);
        p.add(new JLabel(""));   // <-- the field you'll set text on
        return p;
    }

    static String JSONparse(String[] path, String input) throws JsonException {

        JsonObject jsonData = (JsonObject) Jsoner.deserialize(input);
        JsonObject jsonDataSecond = null;

        int size = path.length;
        for (int i = 0; i < size; i++) {

            if ( i == size-1) {
                String step = path[i];
                if (jsonData != null) {
                    Object value = (Object) jsonData.get(step);
                    return value.toString();
                } else if (jsonDataSecond != null) {
                    Object value = (Object) jsonDataSecond.get(step);
                    return value.toString();
                } else {
                    throw new RuntimeException();
                }

            }
            if (jsonDataSecond == null) {
                jsonDataSecond = (JsonObject) jsonData.get(path[i]);
                jsonData = null;
            } else if (jsonData == null) {
                jsonData = (JsonObject) jsonDataSecond.get(path[i]);
                jsonDataSecond = null;
            }
        }

//        JsonObject jsonData = (JsonObject) Jsoner.deserialize(body_ilindedn);
//        JsonObject jsonData2 = (JsonObject) jsonData.get("data");
//        JsonObject jsonData3 = (JsonObject) jsonData2.get("iaqi");
//        JsonObject jsonData4 = (JsonObject) jsonData3.get("pm25");
//        BigDecimal pm25Value = (BigDecimal) jsonData4.get("v");
//        String dasda = "gwe";

        return "";
    }

    static void main() throws IOException, InterruptedException, JsonException {

        String request_value_Sofia_ilinden = "http://api.waqi.info/feed/A576154/?token=fa9794d456056c4ea3c6f3793565ec3acbb7b7d5";
        String request_value_Valencia = "http://api.waqi.info/feed/A899581/?token=fa9794d456056c4ea3c6f3793565ec3acbb7b7d5";
        String request_value_Sofia_Dondukov = "http://api.waqi.info/feed/A77143/?token=fa9794d456056c4ea3c6f3793565ec3acbb7b7d5";

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request_ilinden = HttpRequest.newBuilder()
                .uri(URI.create(request_value_Sofia_ilinden))
                .GET()
                .build();

        HttpRequest request_dondukov = HttpRequest.newBuilder()
                .uri(URI.create(request_value_Sofia_Dondukov))
                .GET()
                .build();

        HttpRequest request_valencia = HttpRequest.newBuilder()
                .uri(URI.create(request_value_Valencia))
                .GET()
                .build();



        HttpResponse<String> response_ilinden = client.send(
                request_ilinden, HttpResponse.BodyHandlers.ofString());

        HttpResponse<String> response_dondukov = client.send(
                request_dondukov, HttpResponse.BodyHandlers.ofString());

        HttpResponse<String> response_valencia = client.send(
                request_valencia, HttpResponse.BodyHandlers.ofString());

        String body_ilindedn = response_ilinden.body();
        int status_ilinden = response_ilinden.statusCode();
        System.out.println(body_ilindedn);

        String body_dondukov = response_dondukov.body();
        int status_dondukov = response_dondukov.statusCode();
        System.out.println(body_dondukov);


        String body_valencia = response_valencia.body();
        int status_valencia = response_valencia.statusCode();
        System.out.println(body_valencia);

        Map<String, Double> Sofia_Ilinden_data = new HashMap<>();
        Map<String, Double> Sofia_Dondukov_data = new HashMap<>();
        Map<String, Double> Valencia_data = new HashMap<>();

        String pm25value = JSONparse(new String[]{"data", "iaqi", "pm25", "v"}, body_ilindedn);
        String pm10value = JSONparse(new String[]{"data", "iaqi", "pm10", "v"}, body_ilindedn);
        String time = JSONparse(new String[]{"data", "time", "s"}, body_ilindedn);




//        SwingUtilities.invokeLater(() -> {
//            JFrame f = new JFrame("Colors");
//            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//            f.setSize(200, 300);
//
//            JPanel box = new JPanel(new GridLayout(3, 3));
//
//            // create panels, keep references
//            JPanel p1 = colored(new Color(0xA63737));
//            JPanel p2 = colored(new Color(0xFFFFFF));
//            JPanel p3 = colored(new Color(0xFFFFFF));
//
//            box.add(p1);
//            box.add(p2);
//            box.add(p3);
//
//            ((JLabel) p1.getComponent(0)).setText("Row 1");
//            ((JLabel) p2.getComponent(0)).setText("Row 2");
//            ((JLabel) p3.getComponent(0)).setText("Row 3");
//
//            f.setContentPane(box);
//            f.setVisible(true);
//        });


//        String jsonString ="{\"Full Name\":\"Ritu Sharma\",\"Tuition Fees\":65400.0,\"Roll No.\":1704310046}";
//
//        Object obj = JSONValue.parse(jsonString);
//        JSONObject jsonObject = (JSONObject) obj;
//        String name = (String) jsonObject.get("Full Name");
//        double fees = (Double) jsonObject.get("Tuition Fees");
//        long rollNo = (Long) jsonObject.get("Roll No.");
//
//        System.out.println(name + " " + fees + " " + rollNo);


        SwingUtilities.invokeLater(() -> {
            // 3x3 grid, data is color names
            String[][] data = {
                    {"Sofia, Sv. Troitsa", "GREEN", "BLUE"},
                    {"Sofia, Dondukov", "CYAN", "MAGENTA"},
                    {"Valencia", "GRAY", "BLACK"}
            };
            String[] cols = {"City", "PM2.5", "PM10"};

            JTable table = new JTable(data, cols);

            // One renderer handles all cells
            table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(
                        JTable t, Object value, boolean isSelected,
                        boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(
                            t, value, isSelected, hasFocus, row, column);

                    // Set background color based on text
                    String s = String.valueOf(value);
                    switch (s) {
                        case "RED"    -> c.setBackground(Color.RED);
                        case "GREEN"  -> c.setBackground(Color.GREEN);
                        case "BLUE"   -> c.setBackground(Color.BLUE);
                        case "YELLOW" -> c.setBackground(Color.YELLOW);
                        case "CYAN"   -> c.setBackground(Color.CYAN);
                        case "MAGENTA"-> c.setBackground(Color.MAGENTA);
                        case "WHITE"  -> c.setBackground(Color.WHITE);
                        case "GRAY"   -> c.setBackground(Color.GRAY);
                        case "BLACK"  -> c.setBackground(Color.BLACK);
                        default       -> c.setBackground(Color.WHITE);
                    }
                    return c;
                }
            });

            JFrame f = new JFrame("Colors");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.add(new JScrollPane(table));
            f.setSize(300, 200);
            f.setVisible(true);
        });

    }
}