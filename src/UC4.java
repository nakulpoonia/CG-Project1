
public class UC4 {

    public static void main(String[] args) {

        CharacterPatternMap o = new CharacterPatternMap(
                'O',
                new String[]{
                        " ******** ",
                        "*     dek   *",
                        "*        *",
                        "*        *",
                        "*        *",
                        "*        *",
                        " ******** "
                }
        );

        CharacterPatternMap p = new CharacterPatternMap(
                'P',
                new String[]{
                        " *********",
                        "*         *",
                        "*         *",
                        " *********",
                        "*         ",
                        "*         ",
                        "*         "
                }
        );

        CharacterPatternMap s = new CharacterPatternMap(
                'S',
                new String[]{
                        " ******** ",
                        "*         ",
                        "*         ",
                        " ******** ",
                        "         *",
                        "         *",
                        " ******** "
                }
        );

        CharacterPatternMap[] word = { o, o, p, s };

        printBanner(word);
    }


    private static void printBanner(CharacterPatternMap[] characters) {

        for (int i = 0; i < 7; i++) {
            String line = "";
            for (CharacterPatternMap c : characters) {
                line += c.getPattern()[i] + "  ";
            }
            System.out.println(line);
        }
    }


    static class CharacterPatternMap {

        private char character;
        private String[] pattern;


        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }


        public char getCharacter() {
            return character;
        }


        public String[] getPattern() {
            return pattern;
        }
    }
}
