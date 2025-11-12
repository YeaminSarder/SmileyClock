package yeamin.sarder.smileyclock;

public class Smiley {
    static String[] brow = {
            "", ">", "O"
    };
    static String[] eye = {
            "=", ":", ";", "X", "#", "%"
    };
    static String[] mouth = {
            "|", ")", "(", "')", "'(", "P", "D", "O", "*", "/"
    };
    static String from180(int v) {
        return brow[v/60] + eye[(v % 60)/10] + mouth[v % 10];
    }
}
