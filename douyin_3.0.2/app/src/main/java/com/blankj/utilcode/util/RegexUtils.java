package com.blankj.utilcode.util;

import androidx.p013b.SimpleArrayMap;
import androidx.room.RoomMasterTable;
import com.blankj.utilcode.constant.RegexConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.blankj.utilcode.util.ak */
/* loaded from: classes.dex */
public final class RegexUtils {

    /* renamed from: a */
    private static final SimpleArrayMap<String, String> f10972a = new SimpleArrayMap<>();

    private RegexUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m27004a(CharSequence charSequence) {
        return m27003a(RegexConstants.f10736a, charSequence);
    }

    /* renamed from: b */
    public static boolean m27000b(CharSequence charSequence) {
        return m27003a(RegexConstants.f10737b, charSequence);
    }

    /* renamed from: c */
    public static boolean m26997c(CharSequence charSequence) {
        return m27003a(RegexConstants.f10738c, charSequence);
    }

    /* renamed from: d */
    public static boolean m26996d(CharSequence charSequence) {
        return m27003a(RegexConstants.f10739d, charSequence);
    }

    /* renamed from: e */
    public static boolean m26995e(CharSequence charSequence) {
        return m27003a(RegexConstants.f10740e, charSequence);
    }

    /* renamed from: f */
    public static boolean m26994f(CharSequence charSequence) {
        if (m26995e(charSequence)) {
            int[] iArr = {7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2};
            char[] cArr = {'1', '0', 'X', '9', '8', '7', '6', '5', '4', '3', '2'};
            if (f10972a.isEmpty()) {
                f10972a.put("11", "北京");
                f10972a.put("12", "天津");
                f10972a.put("13", "河北");
                f10972a.put("14", "山西");
                f10972a.put("15", "内蒙古");
                f10972a.put("21", "辽宁");
                f10972a.put("22", "吉林");
                f10972a.put("23", "黑龙江");
                f10972a.put("31", "上海");
                f10972a.put("32", "江苏");
                f10972a.put("33", "浙江");
                f10972a.put("34", "安徽");
                f10972a.put("35", "福建");
                f10972a.put("36", "江西");
                f10972a.put("37", "山东");
                f10972a.put("41", "河南");
                f10972a.put(RoomMasterTable.f6904c, "湖北");
                f10972a.put("43", "湖南");
                f10972a.put("44", "广东");
                f10972a.put("45", "广西");
                f10972a.put("46", "海南");
                f10972a.put("50", "重庆");
                f10972a.put("51", "四川");
                f10972a.put("52", "贵州");
                f10972a.put("53", "云南");
                f10972a.put("54", "西藏");
                f10972a.put("61", "陕西");
                f10972a.put("62", "甘肃");
                f10972a.put("63", "青海");
                f10972a.put("64", "宁夏");
                f10972a.put("65", "新疆");
                f10972a.put("71", "台湾");
                f10972a.put("81", "香港");
                f10972a.put("82", "澳门");
                f10972a.put("91", "国外");
            }
            if (f10972a.get(charSequence.subSequence(0, 2).toString()) != null) {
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
    public static boolean m26993g(CharSequence charSequence) {
        return m27003a(RegexConstants.f10741f, charSequence);
    }

    /* renamed from: h */
    public static boolean m26992h(CharSequence charSequence) {
        return m27003a(RegexConstants.f10742g, charSequence);
    }

    /* renamed from: i */
    public static boolean m26991i(CharSequence charSequence) {
        return m27003a(RegexConstants.f10743h, charSequence);
    }

    /* renamed from: j */
    public static boolean m26990j(CharSequence charSequence) {
        return m27003a(RegexConstants.f10744i, charSequence);
    }

    /* renamed from: k */
    public static boolean m26989k(CharSequence charSequence) {
        return m27003a(RegexConstants.f10745j, charSequence);
    }

    /* renamed from: l */
    public static boolean m26988l(CharSequence charSequence) {
        return m27003a(RegexConstants.f10746k, charSequence);
    }

    /* renamed from: a */
    public static boolean m27003a(String str, CharSequence charSequence) {
        return charSequence != null && charSequence.length() > 0 && Pattern.matches(str, charSequence);
    }

    /* renamed from: b */
    public static List<String> m26999b(String str, CharSequence charSequence) {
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
    public static String[] m27002a(String str, String str2) {
        if (str == null) {
            return new String[0];
        }
        return str.split(str2);
    }

    /* renamed from: a */
    public static String m27001a(String str, String str2, String str3) {
        return str == null ? "" : Pattern.compile(str2).matcher(str).replaceFirst(str3);
    }

    /* renamed from: b */
    public static String m26998b(String str, String str2, String str3) {
        return str == null ? "" : Pattern.compile(str2).matcher(str).replaceAll(str3);
    }
}
