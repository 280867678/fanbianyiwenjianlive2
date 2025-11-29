package co.tinode.tinodesdk;

import android.text.TextUtils;
import java.util.regex.Pattern;
import p477jc.pinyin4j.PinyinHelper;
import p477jc.pinyin4j.format.HanyuPinyinOutputFormat;

/* loaded from: classes2.dex */
public final class PinyinUtil {
    private static final HanyuPinyinOutputFormat hpoformat = new HanyuPinyinOutputFormat();

    public static String chineneToSpell(String str) {
        try {
            return PinyinHelper.toHanYuPinyinString(str, hpoformat, "", false);
        } catch (Exception unused) {
            return str;
        }
    }

    public static String formatAlpha(String str) {
        char charAt;
        String chineneToSpell = chineneToSpell((str == null || str.length() <= 0) ? "" : str.substring(0, 1));
        if (!TextUtils.isEmpty(chineneToSpell)) {
            char charAt2 = chineneToSpell.substring(0, 1).charAt(0);
            return Pattern.compile("^[A-Za-z]+$").matcher(String.valueOf(charAt2)).matches() ? String.valueOf(charAt2).toUpperCase() : "#";
        } else if (str == null || str.length() <= 0 || (((charAt = str.charAt(0)) < 'a' || charAt > 'z') && (charAt < 'A' || charAt > 'Z'))) {
            return "#";
        } else {
            return ("" + charAt).toUpperCase();
        }
    }
}
