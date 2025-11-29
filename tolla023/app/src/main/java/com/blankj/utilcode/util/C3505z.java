package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: com.blankj.utilcode.util.z */
/* loaded from: classes.dex */
public final class C3505z {

    /* renamed from: a */
    private static final ThreadLocal<Map<String, SimpleDateFormat>> f14009a = new C3506a();

    /* renamed from: b */
    private static final String[] f14010b = {"猴", "鸡", "狗", "猪", "鼠", "牛", "虎", "兔", "龙", "蛇", "马", "羊"};

    /* renamed from: c */
    private static final int[] f14011c = {20, 19, 21, 21, 21, 22, 23, 23, 23, 24, 23, 22};

    /* renamed from: d */
    private static final String[] f14012d = {"水瓶座", "双鱼座", "白羊座", "金牛座", "双子座", "巨蟹座", "狮子座", "处女座", "天秤座", "天蝎座", "射手座", "摩羯座"};

    /* renamed from: com.blankj.utilcode.util.z$a */
    /* loaded from: classes.dex */
    static class C3506a extends ThreadLocal<Map<String, SimpleDateFormat>> {
        C3506a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public Map<String, SimpleDateFormat> initialValue() {
            return new HashMap();
        }
    }

    /* renamed from: a */
    private static SimpleDateFormat m15111a() {
        return m15110b("yyyy-MM-dd HH:mm:ss");
    }

    @SuppressLint({"SimpleDateFormat"})
    /* renamed from: b */
    public static SimpleDateFormat m15110b(String str) {
        Map<String, SimpleDateFormat> map = f14009a.get();
        SimpleDateFormat simpleDateFormat = map.get(str);
        if (simpleDateFormat == null) {
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str);
            map.put(str, simpleDateFormat2);
            return simpleDateFormat2;
        }
        return simpleDateFormat;
    }

    /* renamed from: c */
    public static long m15109c(String str) {
        return m15108d(str, m15111a());
    }

    /* renamed from: d */
    public static long m15108d(String str, DateFormat dateFormat) {
        Objects.requireNonNull(dateFormat, "Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        try {
            return dateFormat.parse(str).getTime();
        } catch (ParseException e) {
            e.printStackTrace();
            return -1L;
        }
    }
}
