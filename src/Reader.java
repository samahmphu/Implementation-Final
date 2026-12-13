public class Reader {

    public static String findSolution(String digits) {
        String result = solutionHelper(digits, 0, "", 0, 0);
        return result == null ? "IMPOSSIBLE" : result;
    }

    public static String solutionHelper(String digits, int index, String expression,
                                      long sum, long currentTerm) {
        if (index == digits.length()) {
            return sum + currentTerm == 2000 ? expression : null;
        }

        for (int end = index + 1; end <= digits.length(); end++) {
            if (digits.charAt(index) == '0' && end > index + 1) {
                break;
            }

            String nextDigits = digits.substring(index,end);
            long num = Long.parseLong(nextDigits);

            if (index == 0) {
                String result = solutionHelper(digits, end, nextDigits, 0, num); {
                    if (result != null) {
                        return result;
                    }
                }
                continue;
            }

            long finishedSum = sum + currentTerm;

            String result = solutionHelper(digits,end,expression+ "+" + nextDigits, finishedSum, num);

            if (result != null) {
                return result;
            }

            result = solutionHelper(digits, end, expression + "-" + nextDigits,
                    finishedSum, -num);

            if (result != null) {
                return result;
            }
            result = solutionHelper(digits,end,expression+ "*" + nextDigits, sum, currentTerm * num);
            if (result != null) {
                return result;
            }

        }

        return null;
    }
}
