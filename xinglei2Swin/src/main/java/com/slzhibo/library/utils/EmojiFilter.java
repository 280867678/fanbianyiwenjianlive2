package com.slzhibo.library.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.text.Typography;
import okio.Utf8;

public class EmojiFilter {
    public static boolean containsEmoji(String str) {
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if ('?' > charAt || charAt > CharCompanionObject.MAX_HIGH_SURROGATE) {
                if ('℀' > charAt || charAt > '⟿' || charAt == '☻') {
                    if ('⬅' > charAt || charAt > '⬇') {
                        if ('⤴' > charAt || charAt > '⤵') {
                            if ('㊗' > charAt || charAt > '㊙') {
                                if (!(charAt == Typography.copyright || charAt == Typography.registered || charAt == '〽' || charAt == '〰' || charAt == '⭕' || charAt == '⬜' || charAt == '⬛' || charAt == '⭐')) {
                                    if (charAt == '⌚') {
                                    }
                                    if (z) {
                                        if (str.length() <= 1) {
                                            if (i >= str.length() - 1) {
                                                if (str.charAt(i + 1) != '⃣') {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                z = true;
                if (z) {
                    if (str.length() <= 1) {
                        if (i >= str.length() - 1) {
                            if (str.charAt(i + 1) != '⃣') {
                            }
                        }
                    }
                }
            } else {
                if (str.length() > 1) {
                    int charAt2 = (((charAt - 55296) * 1024) + (str.charAt(i + 1) - Utf8.LOG_SURROGATE_HEADER)) + 65536;
                    if (118784 <= charAt2 && charAt2 <= 128895) {
                    }
                }
            }
            z = true;
        }
        return z;
    }

    public static String filterEmoji(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile("☎|🕿|✆|℡|📞|📱|🕻|🕽|☏|🖀|📲||U+005cU+006e|U+005cU+0074|||".replaceAll("U\\+", "\\\\u"), 66).matcher(str);
        if (matcher.find()) {
            str = matcher.replaceAll("*");
        }
        return str;
    }
}
