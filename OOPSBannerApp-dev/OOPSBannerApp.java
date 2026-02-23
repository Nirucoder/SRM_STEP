public class OOPSBannerApp {
    public static void main(String[] args) {
        // Storing banner lines in an array for better modularity (UC4)
        String[] bannerLines = {
            String.join(" ", "  *   ", "  *   ", " ** ", " *** "),
            String.join(" ", " *  * ", " *  * ", " *  * ", " **    "),
            String.join(" ", "*    *", "*    *", " *  * ", " **    "),
            String.join(" ", "*    *", "*    *", " ** ", "  ** "),
            String.join(" ", "*    *", "*    *", " *     ", "     *"),
            String.join(" ", " *  * ", " *  * ", " *     ", "     *"),
            String.join(" ", "  *   ", "  *   ", " *     ", " ** ")
        };

        // Using a loop to print the banner lines
        for (String line : bannerLines) {
            System.out.println(line);
        }
    }
}