
public class Main {
    public static void main(String[] args) {
        AppServer legacyAppUi = new LegacyAppUi();
        legacyAppUi.displayData(new XmlData());

        AppServer modernUiAdapter = new ModernUiAdapter();
        modernUiAdapter.displayData(new XmlData());
    }
}