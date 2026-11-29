package ma.emsi.bachar.outil.meteo;

public class TestMeteo {
    public static void main(String[] args) {
        MeteoTool meteo = new MeteoTool();
        System.out.println(meteo.isPluiePrevue(34.02, -6.84, 0, 3));
    }
}