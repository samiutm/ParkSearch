import java.awt.Color;

public class Main {
    private static String selectedCampus;
    private static String selectedLot;
    private static String selectedRow;
    private static java.util.List<RowWatchItem> watchlist = new java.util.ArrayList<>();

    public static class RowWatchItem {
        private final String lot;
        private final String row;
        private final java.util.List<Color> spotColors;

        public RowWatchItem(String lot, String row, java.util.List<Color> spotColors) {
            this.lot = lot;
            this.row = row;
            this.spotColors = new java.util.ArrayList<>(spotColors);
        }

        public String getLot() {
            return lot;
        }

        public String getRow() {
            return row;
        }

        public java.util.List<Color> getSpotColors() {
            return java.util.Collections.unmodifiableList(spotColors);
        }

        public int getAvailableCount() {
            int count = 0;
            for (Color c : spotColors) {
                if (Color.GREEN.equals(c)) count++;
            }
            return count;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof RowWatchItem)) return false;
            RowWatchItem other = (RowWatchItem) o;
            return lot.equals(other.lot) && row.equals(other.row);
        }

        @Override
        public int hashCode() {
            return java.util.Objects.hash(lot, row);
        }
    }

    public static String getSelectedCampus() {
        return selectedCampus;
    }

    public static void setSelectedCampus(String campus) {
        selectedCampus = campus;
    }

    public static String getSelectedLot() {
        return selectedLot;
    }

    public static void setSelectedLot(String lot) {
        selectedLot = lot;
    }

    public static String getSelectedRow() {
        return selectedRow;
    }

    public static void setSelectedRow(String row) {
        selectedRow = row;
    }

    public static java.util.List<RowWatchItem> getWatchlist() {
        return java.util.Collections.unmodifiableList(watchlist);
    }

    private static java.util.Map<String, int[]> lotAvailability = new java.util.HashMap<>();

    public static void setLotAvailability(String lot, int available, int total) {
        lotAvailability.put(lot, new int[]{available, total});
    }

    public static int[] getLotAvailability(String lot) {
        return lotAvailability.getOrDefault(lot, new int[]{0, 0});
    }

    public static void addWatchlistItem(RowWatchItem item) {
        if (item != null && !watchlist.contains(item)) {
            watchlist.add(item);
        }
    }

    public static void clearWatchlist() {
        watchlist.clear();
    }

    public static void main(String[] args) {
        new HomePage().setVisible(true);
    }
}