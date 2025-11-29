package com.blankj.utilcode.util;

import android.support.p019v4.util.SimpleArrayMap;
import com.blankj.utilcode.p116a.C3549d;
import com.one.cucumber.constants.AbstractC8888a;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.blankj.utilcode.util.am */
/* loaded from: classes2.dex */
public final class C3632am {

    /* renamed from: a */
    private static final SimpleArrayMap<String, String> f10920a = new SimpleArrayMap<>();

    private C3632am() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m59243a(CharSequence charSequence) {
        return m59242a(C3549d.f10619a, charSequence);
    }

    /* renamed from: b */
    public static boolean m59239b(CharSequence charSequence) {
        return m59242a(C3549d.f10620b, charSequence);
    }

    /* renamed from: c */
    public static boolean m59236c(CharSequence charSequence) {
        return m59242a(C3549d.f10621c, charSequence);
    }

    /* renamed from: d */
    public static boolean m59235d(CharSequence charSequence) {
        return m59242a(C3549d.f10622d, charSequence);
    }

    /* renamed from: e */
    public static boolean m59234e(CharSequence charSequence) {
        return m59242a(C3549d.f10623e, charSequence);
    }

    /* renamed from: f */
    public static boolean m59233f(CharSequence charSequence) {
        if (!m59234e(charSequence)) {
            return false;
        }
        int[] iArr = {7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2};
        char[] cArr = {'1', '0', 'X', '9', '8', '7', '6', '5', '4', '3', '2'};
        if (f10920a.isEmpty()) {
            f10920a.put(AbstractC8888a.f28881k, "北京");
            f10920a.put(AbstractC8888a.f28882l, "天津");
            f10920a.put("13", "河北");
            f10920a.put("14", "山西");
            f10920a.put(ConstantUtils.DEFAULT_CHARACTER_LIMIT, "内蒙古");
            f10920a.put("21", "辽宁");
            f10920a.put("22", "吉林");
            f10920a.put("23", "黑龙江");
            f10920a.put("31", "上海");
            f10920a.put("32", "江苏");
            f10920a.put("33", "浙江");
            f10920a.put("34", "安徽");
            f10920a.put("35", "福建");
            f10920a.put("36", "江西");
            f10920a.put("37", "山东");
            f10920a.put("41", "河南");
            f10920a.put("42", "湖北");
            f10920a.put("43", "湖南");
            f10920a.put("44", "广东");
            f10920a.put("45", "广西");
            f10920a.put("46", "海南");
            f10920a.put("50", "重庆");
            f10920a.put("51", "四川");
            f10920a.put("52", "贵州");
            f10920a.put("53", "云南");
            f10920a.put("54", "西藏");
            f10920a.put("61", "陕西");
            f10920a.put("62", "甘肃");
            f10920a.put("63", "青海");
            f10920a.put("64", "宁夏");
            f10920a.put("65", "新疆");
            f10920a.put("71", "台湾");
            f10920a.put("81", "香港");
            f10920a.put("82", "澳门");
            f10920a.put("91", "国外");
        }
        if (f10920a.get(charSequence.subSequence(0, 2).toString()) == null) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < 17; i2++) {
            i += (charSequence.charAt(i2) - '0') * iArr[i2];
        }
        return charSequence.charAt(17) == cArr[i % 11];
    }

    /* renamed from: g */
    public static boolean m59232g(CharSequence charSequence) {
        return m59242a(C3549d.f10624f, charSequence);
    }

    /* renamed from: h */
    public static boolean m59231h(CharSequence charSequence) {
        return m59242a(C3549d.f10625g, charSequence);
    }

    /* renamed from: i */
    public static boolean m59230i(CharSequence charSequence) {
        return m59242a(C3549d.f10626h, charSequence);
    }

    /* renamed from: j */
    public static boolean m59229j(CharSequence charSequence) {
        return m59242a(C3549d.f10627i, charSequence);
    }

    /* renamed from: k */
    public static boolean m59228k(CharSequence charSequence) {
        return m59242a(C3549d.f10628j, charSequence);
    }

    /* renamed from: l */
    public static boolean m59227l(CharSequence charSequence) {
        return m59242a(C3549d.f10629k, charSequence);
    }

    /* renamed from: a */
    public static boolean m59242a(String str, CharSequence charSequence) {
        return charSequence != null && charSequence.length() > 0 && Pattern.matches(str, charSequence);
    }

    /* renamed from: b */
    public static List<String> m59238b(String str, CharSequence charSequence) {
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
    public static String[] m59241a(String str, String str2) {
        if (str == null) {
            return new String[0];
        }
        return str.split(str2);
    }

    /* renamed from: a */
    public static String m59240a(String str, String str2, String str3) {
        return str == null ? "" : Pattern.compile(str2).matcher(str).replaceFirst(str3);
    }

    /* renamed from: b */
    public static String m59237b(String str, String str2, String str3) {
        return str == null ? "" : Pattern.compile(str2).matcher(str).replaceAll(str3);
    }
}
