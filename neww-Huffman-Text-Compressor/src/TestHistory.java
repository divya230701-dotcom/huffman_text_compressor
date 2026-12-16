public class TestHistory {

    public static void main(String[] args) {

        HistoryManager history = new HistoryManager();

        history.saveCompression(
            "hiiii",
            "01111",
            40,
            5
        );

        history.viewHistory();
    }
}