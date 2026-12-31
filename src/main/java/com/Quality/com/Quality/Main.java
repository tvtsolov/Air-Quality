package main.java.com.Quality.com.Quality;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import javax.swing.table.DefaultTableCellRenderer;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import com.github.cliftonlabs.json_simple.JsonException;
import com.github.cliftonlabs.json_simple.JsonObject;
import com.github.cliftonlabs.json_simple.Jsoner;
import main.Globals;
import static java.lang.Double.parseDouble;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeUnit;

public class Main {

    static JTable table;
    static JPanel colored(Color c) {
        JPanel p = new JPanel();
        p.setBackground(c);
        p.add(new JLabel(""));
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

        return "";
    }



    static HttpRequest[] makeRequests() {
        HttpRequest request_1 = HttpRequest.newBuilder()
                .uri(URI.create(Globals.request_value_1))
                .GET()
                .build();

        HttpRequest request_2 = HttpRequest.newBuilder()
                .uri(URI.create(Globals.request_value_2))
                .GET()
                .build();

        HttpRequest request_3 = HttpRequest.newBuilder()
                .uri(URI.create(Globals.request_value_3))
                .GET()
                .build();

        return new HttpRequest[] { request_1, request_2, request_3 };
    }


    private static HashMap<String, String>[] getData(HttpClient client, HttpRequest[] requests) throws IOException, InterruptedException, JsonException {

        HttpResponse<String> response_1 = client.send(
                requests[0], HttpResponse.BodyHandlers.ofString());
        HttpResponse<String> response_2 = client.send(
                requests[1], HttpResponse.BodyHandlers.ofString());
        HttpResponse<String> response_3 = client.send(
                requests[2], HttpResponse.BodyHandlers.ofString());

        String body_1 = response_1.body();
        System.out.println(body_1);
        String body_2 = response_2.body();
        System.out.println(body_2);
        String body_3 = response_3.body();
        System.out.println(body_3);
        //int status_3 = response_3.statusCode();

        HashMap<String, String> data_1 = new HashMap<>();
        HashMap<String, String> data_2 = new HashMap<>();
        HashMap<String, String> data_3 = new HashMap<>();
        String pm25value = "";
        String pm10value = "";
        String time = "";

        pm25value = JSONparse(new String[]{"data", "iaqi", "pm25", "v"}, body_1);
        pm10value = JSONparse(new String[]{"data", "iaqi", "pm10", "v"}, body_1);
        time = JSONparse(new String[]{"data", "time", "s"}, body_1);

        data_1.put("pm25", pm25value);
        data_1.put("pm10", pm10value);
        data_1.put("time", time);
//--

        pm25value = JSONparse(new String[]{"data", "iaqi", "pm25", "v"}, body_2);
        pm10value = JSONparse(new String[]{"data", "iaqi", "pm10", "v"}, body_2);
        time = JSONparse(new String[]{"data", "time", "s"}, body_2);

        data_2.put("pm25", pm25value);
        data_2.put("pm10", pm10value);
        data_2.put("time", time);

//--
        pm25value = JSONparse(new String[]{"data", "iaqi", "pm25", "v"}, body_3);
        pm10value = JSONparse(new String[]{"data", "iaqi", "pm10", "v"}, body_3);
        time = JSONparse(new String[]{"data", "time", "s"}, body_3);

        data_3.put("pm25", pm25value);
        data_3.put("pm10", pm10value);
        data_3.put("time", time);

        return new HashMap[] { data_1, data_2, data_3 };
    }

    static void main() throws IOException, InterruptedException, JsonException {

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest[] requests = makeRequests();
        Map<String, String> data_full[] = getData(client, requests);

        String[][] data = {
                {Globals.name_1, data_full[0].get("pm25"), data_full[0].get("pm10"), data_full[0].get("time")},
                {Globals.name_2, data_full[1].get("pm25"), data_full[1].get("pm10"), data_full[1].get("time")},
                {Globals.name_3 , data_full[2].get("pm25"), data_full[2].get("pm10"), data_full[2].get("time")},
        };

        String[] cols = {"City", "PM2.5", "PM10", "Time"};
        table = new JTable(data, cols);

        SwingUtilities.invokeLater(() -> {
            table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(
                        JTable t, Object value, boolean isSelected,
                        boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(
                            t, value, isSelected, hasFocus, row, column);

                    c.setBackground(t.getBackground());

                    if (column == 1) {
                        Double pm = parseDouble((String) value);
                        if (pm > 50 && pm < 100) c.setBackground(Color.YELLOW);
                        else if (pm > 100 && pm < 150) c.setBackground(Color.ORANGE);
                        else if (pm > 150 && pm < 200) c.setBackground(Color.RED);
                        else if (pm > 200 && pm <300) c.setBackground(new Color(115, 1, 122));
                        else if (pm > 300) c.setBackground(new Color(179, 0, 52));
                        else c.setBackground(Color.GREEN);
                    }
                    if (column == 2) {
                        Double pm = parseDouble((String) value);
                        if (pm > 50 && pm < 100) c.setBackground(Color.YELLOW);
                        else if (pm > 100 && pm < 150) c.setBackground(Color.ORANGE);
                        else if (pm > 150 && pm < 200) c.setBackground(Color.RED);
                        else if (pm > 200 && pm <300) c.setBackground(new Color(115, 1, 122));
                        else if (pm > 300) c.setBackground(new Color(179, 0, 52));
                        else c.setBackground(Color.GREEN);
                    }
                    if (column == 3) {
                        String timeStr = (String) value;
                        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                        LocalDateTime timeValue = LocalDateTime.parse(timeStr, fmt);
                        LocalDateTime passed25minutes = (LocalDateTime.now().minusMinutes(25));
                        LocalDateTime passed65minutes = (LocalDateTime.now().minusMinutes(60));
                        LocalDateTime passed120minutes = (LocalDateTime.now().minusMinutes(120));
                        if (timeValue.isBefore(passed120minutes)){
                            c.setBackground(new Color(214, 24, 80));
                        }
                        else if (timeValue.isBefore(passed65minutes))
                        {
                            c.setBackground(new Color(237, 118, 152));
                        } else if (timeValue.isBefore(passed25minutes)) {
                            c.setBackground(new Color(243, 173, 191));
                        }

                    }
                    return c;
                }
            });

            table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
            table.setPreferredScrollableViewportSize(new Dimension(600, 200));
            int[] widths = {200, 50, 50, 150};
            for (int i = 0; i < widths.length; i++) {
                table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
            }


            JFrame f = new JFrame("AQI");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.add(new JScrollPane(table));
            f.setSize(500, 200);
            f.setVisible(true);
            f.setLocationRelativeTo(null);
            //f.pack();

        });

//        SwingUtilities.invokeLater(() -> {
//            table.setValueAt("2431", 2, 2);              // row 2, col 2 (PM10)
//        });

        while (true) {

            try {
                TimeUnit.MINUTES.sleep(30);
                System.out.println("Last check: " + Globals.now);
                requests = makeRequests();
                data_full = getData(client, requests);
                String[][] dataNew = {
                        {Globals.name_1, data_full[0].get("pm25"), data_full[0].get("pm10"), data_full[0].get("time")},
                        {Globals.name_2, data_full[1].get("pm25"), data_full[1].get("pm10"), data_full[1].get("time")},
                        {Globals.name_3 , data_full[2].get("pm25"), data_full[2].get("pm10"), data_full[2].get("time")},
                };
                System.out.println("++++++++++++CLICK++++++++++++");

                SwingUtilities.invokeLater(() -> {
                    table.setValueAt(dataNew[0][0], 0, 0);
                    table.setValueAt(dataNew[0][1], 0, 1);
                    table.setValueAt(dataNew[0][2], 0, 2);
                    table.setValueAt(dataNew[0][3], 0, 3);

                    table.setValueAt(dataNew[1][0], 1, 0);
                    table.setValueAt(dataNew[1][1], 1, 1);
                    table.setValueAt(dataNew[1][2], 1, 2);
                    table.setValueAt(dataNew[1][3], 1, 3);

                    table.setValueAt(dataNew[2][0], 2, 0);
                    table.setValueAt(dataNew[2][1], 2, 1);
                    table.setValueAt(dataNew[2][2], 2, 2);
                    table.setValueAt(dataNew[2][3], 2, 3);
                });


            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

    }


}