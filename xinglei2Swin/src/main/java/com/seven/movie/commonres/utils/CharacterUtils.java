package com.seven.movie.commonres.utils;

import java.util.regex.Pattern;

public class CharacterUtils {
    public static int getChineseCharacterNum(String str) {
        str = Pattern.compile("[\\u4e00-\\u9fa5]").matcher(str);
        int i = 0;
        while (str.find()) {
            int i2 = i;
            for (i = 0; i <= str.groupCount(); i++) {
                i2++;
            }
            i = i2;
        }
        return i;
    }

    public static boolean isMaxNicknameNum(String str, int i) {
        int chineseCharacterNum = getChineseCharacterNum(str);
        return (i - (chineseCharacterNum * 2)) - (str.length() - chineseCharacterNum) >= 0 ? true : null;
    }

    public static boolean isMaxNicknameNum(String str) {
        int chineseCharacterNum = getChineseCharacterNum(str);
        return (16 - (chineseCharacterNum * 2)) - (str.length() - chineseCharacterNum) >= 0 ? true : null;
    }
}
