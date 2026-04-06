public class BabyName implements Comparable<BabyName> {
    private String name;
    private String gender;
    private int count;
    private int rank;

    public BabyName(String name, String gender, int count, int rank) {
        this.name = name;
        this.gender = gender;
        this.count = count;
        this.rank = rank;
    }

    public String getName() { return name; }
    public String getGender() { return gender; }
    public int getCount() { return count; }
    public int getRank() { return rank; }

    @Override
    public int compareTo(BabyName other) {
        return Integer.compare(this.rank, other.rank);
    }

    @Override
    public String toString() {
        return "Ім'я: " + name + ", Стать: " + gender + ", Кількість: " + count + ", Рейтинг: " + rank;
    }
}