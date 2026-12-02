package aoc;


public final class Main {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.err.println("Usage: Main <day 1-25> [input file, default input.txt]");
            System.exit(1);
        }
        int dayNumber = Integer.parseInt(args[0]);
        String className = String.format("aoc.day%02d.Day%02d", dayNumber, dayNumber);
        Day day = (Day) Class.forName(className).getDeclaredConstructor().newInstance();

        String[] rest = new String[args.length - 1];
        System.arraycopy(args, 1, rest, 0, rest.length);
        Runner.run(day, rest);
    }
}
