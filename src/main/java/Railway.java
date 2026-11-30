public class Railway {

    public static boolean validRoute(String from, String to) {

        return from != null && to != null
            && !from.isBlank()
            && !to.isBlank()
            && !from.equalsIgnoreCase(to);
    }
}
