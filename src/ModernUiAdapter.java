public class ModernUiAdapter implements AppServer {
    private final ModernAppUi modernAppUi;

    public ModernUiAdapter() {
        this.modernAppUi = new ModernAppUi();
    }

    @Override
    public void displayData(XmlData xmldata) {
        JsonData jsonData = converter(xmldata);
        modernAppUi.displayData(jsonData);
    }

    private JsonData converter(XmlData xmldata) {
        return new JsonData();
    }
}
