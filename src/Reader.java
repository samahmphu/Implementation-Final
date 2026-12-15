import java.util.ArrayList;

public class Reader {

    public static String findSolution(String digits) {

        ArrayList<String> solutions = new ArrayList<>();

        solutionHelper(digits, 0, "", 0, 0, solutions);
        if (solutions.isEmpty()) {
            return "IMPOSSIBLE";
        }

        return " " + String.join("\n ", solutions);

    }

    public static void solutionHelper(String digits, int index, String expression,
                                      long sum, long currentTerm, ArrayList<String> solutions) {
        if (index == digits.length()) {
            if  (sum + currentTerm == 2000) {
                solutions.add(expression + "=");
            }
            return;
        }

        for (int end = index + 1; end <= digits.length(); end++) {
            if (digits.charAt(index) == '0' && end > index + 1) {
                break;
            }

            String nextDigits = digits.substring(index,end);
            long num = Long.parseLong(nextDigits);

            if (index == 0) {
                solutionHelper(digits, end, nextDigits, 0, num, solutions);
                continue;
                }

            long finishedSum = sum + currentTerm;

            solutionHelper(digits,end,expression+ "+" + nextDigits, finishedSum, num, solutions);


            solutionHelper(digits, end, expression + "-" + nextDigits,
                    finishedSum, -num, solutions);

            solutionHelper(digits,end,expression+ "*" + nextDigits, sum, currentTerm * num, solutions);

        }
    }
}
