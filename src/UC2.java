
public class UC2 {

    public static void main(String[] args) {

        String[] o = {
                " ******** ",
                "*        *",
                "*        *",
                "*        *",
                "*        *",
                "*        *",
                " ******** "
        };

        String[] p = {
                " ********* ",
                "*         *",
                "*         *",
                " ********* ",
                "*          ",
                "*          ",
                "*          ",
        };

        String[] s = {
                " ******** ",
                "*         ",
                "*         ",
                " ******** ",
                "         *",
                "         *",
                " ******** ",
        };
        String[] banner = new String[7];

        for (int i = 0; i < 7; i++) {
            banner[i] = String.join(
                    "  ",
                    o[i], o[i], p[i], s[i]
            );

        }
        for(String line  : banner){
            System.out.println(line);
        }
    }
}
