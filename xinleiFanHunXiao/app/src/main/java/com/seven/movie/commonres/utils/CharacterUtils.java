package com.seven.movie.commonres.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class CharacterUtils {
    public static int getChineseCharacterNum(String str) {
        Matcher matcher = Pattern.compile("[\\u4e00-\\u9fa5]").matcher(str);
        int i = 0;
        while (matcher.find()) {
            int i2 = i;
            for (int i3 = 0; i3 <= matcher.groupCount(); i3++) {
                i2++;
            }
            i = i2;
        }
        return i;
    }

    public static boolean isMaxNicknameNum(String str, int i) {
        int chineseCharacterNum = getChineseCharacterNum(str);
        return (i - (chineseCharacterNum * 2)) - (str.length() - chineseCharacterNum) >= 0;
    }

    public static boolean isMaxNicknameNum(String str) {
        int chineseCharacterNum = getChineseCharacterNum(str);
        return (16 - (chineseCharacterNum * 2)) - (str.length() - chineseCharacterNum) >= 0;
    }
}
