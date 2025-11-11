package yeamin.sarder.smileyclock;

import java.util.Map;
import static java.util.Map.entry;

public class Prefs {

    static Map<String, Integer> colorPalette = Map.ofEntries(
                entry("white", 0xfffdfdfd),
                entry("black", 0xff1d1d1d),
                entry("yellow", 0xffebce2b),
                entry("purple", 0xff702c8c),
                entry("orange", 0xffdb6917),
                entry("lightBlue", 0xff96cde6), entry("aqua", 0xff96cde6),
                entry("red", 0xffba1c30),
                entry("buff", 0xffc0bd7f),
                entry("grey", 0xff7f7e80), entry("gray", 0xff7f7e80),
                entry("green", 0xff5fa641),
                entry("purplePink", 0xffd485b2), entry("pink", 0xffd485b2),
                entry("blue", 0xff4277b6),
                entry("yellowPink", 0xffdf8461), entry("mediumOrange", 0xffdf8461), entry("lightBrown", 0xffdf8461), entry("papaya", 0xffdf8461),
                entry("violet", 0xff463397), entry("navyBlue", 0xff463397), entry("navy", 0xff463397),
                entry("orangeYellow", 0xffe1a11a), entry("lightOrange", 0xffe1a11a), entry("manilla", 0xffe1a11a),
                entry("purpleRed", 0xff91218c), entry("lightPurple", 0xff91218c), entry("plum", 0xff91218c),
                entry("greenYellow", 0xffe8e948), entry("lightYellow", 0xffe8e948), entry("lemon", 0xffe8e948),
                entry("redBrown", 0xff7e1510), entry("brown", 0xff7e1510),
                entry("yellowGreen", 0xff92ae31), entry("mediumGreen", 0xff92ae31), entry("lime", 0xff92ae31),
                entry("yellowBrown", 0xff6f340d), entry("darkBrown", 0xff6f340d), entry("dirt", 0xff6f340d),
                entry("redOrange", 0xffd32b1e), entry("lightRed", 0xffd32b1e), entry("crimson", 0xffd32b1e),
                entry("oliveGreen", 0xff2b3514), entry("darkGreen", 0xff2b3514), entry("olive", 0xff2b3514)
            );
    static Integer[] color = {
            colorPalette.get("grey"),
            colorPalette.get("white"),
            colorPalette.get("yellow"),
            colorPalette.get("purple"),
            colorPalette.get("orange"),
            colorPalette.get("lightBlue"),
            colorPalette.get("red"),
            colorPalette.get("buff"),

    };
}
