import java.util.Set;

public class Lab07 {
    private static void check(String name, boolean passed) {
        System.out.println((passed ? "PASS " : "FAIL ") + name);
    }

    public static void main(String[] args) {
        Set<String> a = new MySet<>();
        check("new set is empty", a.isEmpty() && a.size() == 0);
        check("add new", a.add("x"));
        check("add duplicate", !a.add("x") && a.size() == 1);
        check("contains", a.contains("x") && !a.contains("y"));
        check("remove existing", a.remove("x") && !a.contains("x"));
        check("remove missing", !a.remove("x"));
        check("null element", a.add(null) && a.contains(null) && a.remove(null));

        Set<String> b = new MySet<>();
        b.add("1");
        b.add("2");
        b.add("3");

        check("addAll", a.addAll(b) && a.size() == 3);
        check("addAll no change", !a.addAll(b));
        check("containsAll", a.containsAll(b));

        Set<String> c = new MySet<>();
        c.add("2");

        check("retainAll", a.retainAll(c) && a.size() == 1 && a.contains("2"));
        check("removeAll", b.removeAll(c) && b.size() == 2 && !b.contains("2"));

        int count = 0;
        for (String s : b) {
            if (b.contains(s)) count++;
        }
        check("iterator", count == 2);

        b.clear();
        check("clear", b.isEmpty());
    }
}
