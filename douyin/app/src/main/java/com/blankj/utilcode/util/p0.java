package com.blankj.utilcode.util;

import androidx.room.r1;
import b.b.i;
import com.blankj.utilcode.constant.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RegexUtils.java */
/* loaded from: classes.dex */
public final class p0 {

    /* renamed from: a  reason: collision with root package name */
    private static final i<String, String> f3617a = new i<>();

    private p0() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static boolean a(CharSequence charSequence, List<String> list) {
        if (b(b.f3450b, charSequence)) {
            return true;
        }
        if (!(list == null || charSequence == null || charSequence.length() != 11)) {
            String charSequence2 = charSequence.toString();
            for (char c2 : charSequence2.toCharArray()) {
                if (!Character.isDigit(c2)) {
                    return false;
                }
            }
            for (String str : list) {
                if (charSequence2.startsWith(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b(CharSequence charSequence) {
        return b(b.f, charSequence);
    }

    public static boolean c(CharSequence charSequence) {
        return b(b.f3452d, charSequence);
    }

    public static boolean d(CharSequence charSequence) {
        return b(b.e, charSequence);
    }

    public static boolean e(CharSequence charSequence) {
        if (!d(charSequence)) {
            return false;
        }
        int[] iArr = {7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2};
        char[] cArr = {'1', '0', 'X', '9', '8', '7', '6', '5', '4', '3', '2'};
        if (f3617a.isEmpty()) {
            f3617a.put("11", "北京");
            f3617a.put("12", "天津");
            f3617a.put("13", "河北");
            f3617a.put("14", "山西");
            f3617a.put("15", "内蒙古");
            f3617a.put("21", "辽宁");
            f3617a.put("22", "吉林");
            f3617a.put("23", "黑龙江");
            f3617a.put("31", "上海");
            f3617a.put("32", "江苏");
            f3617a.put("33", "浙江");
            f3617a.put("34", "安徽");
            f3617a.put("35", "福建");
            f3617a.put("36", "江西");
            f3617a.put("37", "山东");
            f3617a.put("41", "河南");
            f3617a.put(r1.e, "湖北");
            f3617a.put("43", "湖南");
            f3617a.put("44", "广东");
            f3617a.put("45", "广西");
            f3617a.put("46", "海南");
            f3617a.put("50", "重庆");
            f3617a.put("51", "四川");
            f3617a.put("52", "贵州");
            f3617a.put("53", "云南");
            f3617a.put("54", "西藏");
            f3617a.put("61", "陕西");
            f3617a.put("62", "甘肃");
            f3617a.put("63", "青海");
            f3617a.put("64", "宁夏");
            f3617a.put("65", "新疆");
            f3617a.put("71", "台湾老");
            f3617a.put("81", "香港");
            f3617a.put("82", "澳门");
            f3617a.put("83", "台湾新");
            f3617a.put("91", "国外");
        }
        if (f3617a.get(charSequence.subSequence(0, 2).toString()) == null) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < 17; i2++) {
            i += (charSequence.charAt(i2) - '0') * iArr[i2];
        }
        return charSequence.charAt(17) == cArr[i % 11];
    }

    public static boolean f(CharSequence charSequence) {
        return b(b.k, charSequence);
    }

    public static boolean g(CharSequence charSequence) {
        return a(charSequence, (List<String>) null);
    }

    public static boolean h(CharSequence charSequence) {
        return b(b.f3449a, charSequence);
    }

    public static boolean i(CharSequence charSequence) {
        return b(b.f3451c, charSequence);
    }

    public static boolean j(CharSequence charSequence) {
        return b(b.g, charSequence);
    }

    public static boolean k(CharSequence charSequence) {
        return b(b.i, charSequence);
    }

    public static boolean l(CharSequence charSequence) {
        return b(b.h, charSequence);
    }

    public static boolean b(String str, CharSequence charSequence) {
        return charSequence != null && charSequence.length() > 0 && Pattern.matches(str, charSequence);
    }

    public static String b(String str, String str2, String str3) {
        return str == null ? "" : Pattern.compile(str2).matcher(str).replaceFirst(str3);
    }

    public static boolean a(CharSequence charSequence) {
        return b(b.j, charSequence);
    }

    public static List<String> a(String str, CharSequence charSequence) {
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

    public static String[] a(String str, String str2) {
        return str == null ? new String[0] : str.split(str2);
    }

    public static String a(String str, String str2, String str3) {
        return str == null ? "" : Pattern.compile(str2).matcher(str).replaceAll(str3);
    }
}
