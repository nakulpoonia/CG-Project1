public class UC3 {
    public static void main(String[] args) {
        String[]O=getOPattern();
        String[]p=getPPattern();
        String[]s=getSPattern();
        String[] banner = new String[7];

        for(int i=0;i<7;i++){
            banner[i]=O[i]+" "+O[i]+" "+p[i]+" "+s[i];
        }
        for(String line : banner){
            System.out.println(line);
        }

    }
    public static String[] getOPattern(){
        String[]O={
                " ******** ",
                "*        *",
                "*        *",
                "*        *",
                "*        *",
                "*        *",
                " ******** ",
        };
        return O;
    }
    public static String[] getPPattern(){
        String[]p={
                " ********* ",
                "*         *",
                "*         *",
                " ********* ",
                "*          ",
                "*          ",
                "*          ",
        };
        return p;
    }
    public static String[] getSPattern(){
        String[]s={
                " ******** ",
                "*         ",
                "*         ",
                " ******** ",
                "         *",
                "         *",
                " ******** ",
        };
        return s;
    }



}
