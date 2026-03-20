public class MyCharacter {
    private char v;

    public MyCharacter(char value) { v = value; }
    public char charValue() { return v; }
    public int compareTo(MyCharacter o) { return v - o.v; }
    public boolean equals(Object o) { return o instanceof MyCharacter && v == ((MyCharacter)o).v; }
    public boolean isDigit() { return v >= '0' && v <= '9'; }
    public static boolean isDigit(MyCharacter ch) { return ch.v >= '0' && ch.v <= '9'; }
    public static boolean isLetter(MyCharacter ch) { return (ch.v >= 'A' && ch.v <= 'Z') || (ch.v >= 'a' && ch.v <= 'z'); }
    public static boolean isLetterOrDigit(MyCharacter ch) { return isLetter(ch) || isDigit(ch); }
}
