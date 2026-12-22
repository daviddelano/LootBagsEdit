package dev.lootbags.ascension;

public final class DropPolicyCheck {
    public static void main(String[] args) {
        expect(-1, DropPolicy.rank(4, 100, 0, 0));
        expect(-1, DropPolicy.rank(30, 7, 0, 0));
        expect(1, DropPolicy.rank(5, 8, 0, 0.0039));
        expect(-1, DropPolicy.rank(5, 8, 0, 0.0040));
        expect(2, DropPolicy.rank(8, 16, 0, 0));
        expect(3, DropPolicy.rank(10, 22, 0, 0));
        expect(-1, DropPolicy.rank(10, 22, 0, 0.99));

        expect(0, DropPolicy.rank(0, 0, 4, 0.99));
        expect(0, DropPolicy.rank(10, 22, 1, 0.99));
        expect(1, DropPolicy.rank(10, 22, 2, 0.99));
        expect(2, DropPolicy.rank(10, 22, 3, 0.99));
        expect(3, DropPolicy.rank(10, 22, 4, 0.99));
        expect(2, DropPolicy.rank(10, 21.9, 4, 0.99));
        expect(3, DropPolicy.rank(10, 22, 1, 0));

        expect(1, DropPolicy.copies(-1));
        expect(1, DropPolicy.copies(0));
        expect(3, DropPolicy.copies(2));
        expect(4, DropPolicy.copies(30));
        System.out.println("Ascension drop policy passed all 17 checks.");
    }

    private static void expect(int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
    }
}
