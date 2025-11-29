package com.blankj.utilcode.util;

import androidx.p013b.SimpleArrayMap;
import androidx.room.RoomMasterTable;
import com.blankj.utilcode.constant.RegexConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.blankj.utilcode.util.ao */
/* loaded from: classes.dex */
public final class RegexUtils {

    /* renamed from: a */
    private static final SimpleArrayMap<String, String> f12621a = new SimpleArrayMap<>();

    private RegexUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m30572a(CharSequence charSequence) {
        return m30570a(RegexConstants.f12261a, charSequence);
    }

    /* renamed from: b */
    public static boolean m30567b(CharSequence charSequence) {
        return m30571a(charSequence, (List<String>) null);
    }

    /* renamed from: a */
    public static boolean m30571a(CharSequence charSequence, List<String> list) {
        if (m30570a(RegexConstants.f12262b, charSequence)) {
            return true;
        }
        if (list == null || charSequence == null || charSequence.length() != 11) {
            return false;
        }
        String charSequence2 = charSequence.toString();
        for (char c : charSequence2.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        for (String str : list) {
            if (charSequence2.startsWith(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m30564c(CharSequence charSequence) {
        return m30570a(RegexConstants.f12263c, charSequence);
    }

    /* renamed from: d */
    public static boolean m30563d(CharSequence charSequence) {
        return m30570a(RegexConstants.f12264d, charSequence);
    }

    /* renamed from: e */
    public static boolean m30562e(CharSequence charSequence) {
        return m30570a(RegexConstants.f12265e, charSequence);
    }

    /* renamed from: f */
    public static boolean m30561f(CharSequence charSequence) {
        if (m30562e(charSequence)) {
            int[] iArr = {7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2};
            char[] cArr = {'1', '0', 'X', '9', '8', '7', '6', '5', '4', '3', '2'};
            if (f12621a.isEmpty()) {
                f12621a.put("11", "北京");
                f12621a.put("12", "天津");
                f12621a.put("13", "河北");
                f12621a.put("14", "山西");
                f12621a.put("15", "内蒙古");
                f12621a.put("21", "辽宁");
                f12621a.put("22", "吉林");
                f12621a.put("23", "黑龙江");
                f12621a.put("31", "上海");
                f12621a.put("32", "江苏");
                f12621a.put("33", "浙江");
                f12621a.put("34", "安徽");
                f12621a.put("35", "福建");
                f12621a.put("36", "江西");
                f12621a.put("37", "山东");
                f12621a.put("41", "河南");
                f12621a.put(RoomMasterTable.f8260c, "湖北");
                f12621a.put("43", "湖南");
                f12621a.put("44", "广东");
                f12621a.put("45", "广西");
                f12621a.put("46", "海南");
                f12621a.put("50", "重庆");
                f12621a.put("51", "四川");
                f12621a.put("52", "贵州");
                f12621a.put("53", "云南");
                f12621a.put("54", "西藏");
                f12621a.put("61", "陕西");
                f12621a.put("62", "甘肃");
                f12621a.put("63", "青海");
                f12621a.put("64", "宁夏");
                f12621a.put("65", "新疆");
                f12621a.put("71", "台湾");
                f12621a.put("81", "香港");
                f12621a.put("82", "澳门");
                f12621a.put("91", "国外");
            }
            if (f12621a.get(charSequence.subSequence(0, 2).toString()) != null) {
                int i = 0;
                for (int i2 = 0; i2 < 17; i2++) {
                    i += (charSequence.charAt(i2) - '0') * iArr[i2];
                }
                return charSequence.charAt(17) == cArr[i % 11];
            }
        }
        return false;
    }

    /* renamed from: g */
    public static boolean m30560g(CharSequence charSequence) {
        return m30570a(RegexConstants.f12266f, charSequence);
    }

    /* renamed from: h */
    public static boolean m30559h(CharSequence charSequence) {
        return m30570a(RegexConstants.f12267g, charSequence);
    }

    /* renamed from: i */
    public static boolean m30558i(CharSequence charSequence) {
        return m30570a(RegexConstants.f12268h, charSequence);
    }

    /* renamed from: j */
    public static boolean m30557j(CharSequence charSequence) {
        return m30570a(RegexConstants.f12269i, charSequence);
    }

    /* renamed from: k */
    public static boolean m30556k(CharSequence charSequence) {
        return m30570a(RegexConstants.f12270j, charSequence);
    }

    /* renamed from: l */
    public static boolean m30555l(CharSequence charSequence) {
        return m30570a(RegexConstants.f12271k, charSequence);
    }

    /* renamed from: a */
    public static boolean m30570a(String str, CharSequence charSequence) {
        return charSequence != null && charSequence.length() > 0 && Pattern.matches(str, charSequence);
    }

    /* renamed from: b */
    public static List<String> m30566b(String str, CharSequence charSequence) {
        if (charSequence == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile(str).matcher(charSequence);
        while (matcher.find()) {
            arrayList.add(matcher.group());
        }
        return arrayList;
    }

    /* renamed from: a */
    public static String[] m30569a(String str, String str2) {
        if (str == null) {
            return new String[0];
        }
        return str.split(str2);
    }

    /* renamed from: a */
    public static String m30568a(String str, String str2, String str3) {
        return str == null ? "" : Pattern.compile(str2).matcher(str).replaceFirst(str3);
    }

    /* renamed from: b */
    public static String m30565b(String str, String str2, String str3) {
        return str == null ? "" : Pattern.compile(str2).matcher(str).replaceAll(str3);
    }
}
