class TimeMap {
    private record TimeRecord(int timestamp, String value) {}
    private Map<String, List<TimeRecord>> store;
    private static final Comparator<TimeRecord> BY_TIMESTAMP =
            Comparator.comparingInt(TimeRecord::timestamp);
    public TimeMap() {
        store = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        store.computeIfAbsent(key, k -> new ArrayList<>())
                .add(new TimeRecord(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        List<TimeRecord> timerecords = store.get(key);
        if(timerecords==null || timerecords.size()==0) {
            return "";
        }
        int index = Collections.binarySearch(timerecords, new TimeRecord(timestamp, ""), BY_TIMESTAMP);
        if (index >= 0) {
            return timerecords.get(index).value();
        }
        int insertionPoint = -index - 1;
        if (insertionPoint == 0) {
            return "";
        }
        return timerecords.get(insertionPoint - 1).value();
    }
}
