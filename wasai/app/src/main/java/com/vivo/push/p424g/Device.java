package com.vivo.push.p424g;

import android.os.Build;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.vivo.push.g.o */
/* loaded from: classes2.dex */
public final class Device {

    /* renamed from: a */
    public static final boolean f19241a = C4596ad.m5209b("ro.vivo.product.overseas", "no").equals("yes");

    /* renamed from: b */
    public static final String f19242b;

    /* renamed from: c */
    public static final boolean f19243c;

    /* renamed from: d */
    public static final boolean f19244d;

    /* renamed from: e */
    public static final boolean f19245e;

    /* renamed from: f */
    public static final boolean f19246f;

    /* renamed from: g */
    public static final boolean f19247g;

    /* renamed from: h */
    public static final boolean f19248h;

    /* renamed from: i */
    private static Method f19249i;

    /* renamed from: j */
    private static String f19250j;

    /* renamed from: k */
    private static String f19251k;

    /* renamed from: l */
    private static String f19252l;

    /* renamed from: m */
    private static String f19253m;

    /* renamed from: a */
    public static String m5153a(String str, String str2) {
        String str3;
        try {
            str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception e) {
            e.printStackTrace();
            str3 = str2;
        }
        return (str3 == null || str3.length() == 0) ? str2 : str3;
    }

    /* renamed from: a */
    public static synchronized String m5155a() {
        synchronized (Device.class) {
            if (f19250j == null && f19251k == null) {
                try {
                    Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class, String.class);
                    f19249i = declaredMethod;
                    declaredMethod.setAccessible(true);
                    f19250j = (String) f19249i.invoke(null, "ro.vivo.rom", "@><@");
                    f19251k = (String) f19249i.invoke(null, "ro.vivo.rom.version", "@><@");
                } catch (Exception unused) {
                    C4598s.m5126b("Device", "getRomCode error");
                }
            }
            C4598s.m5122d("Device", "sRomProperty1 : " + f19250j + " ; sRomProperty2 : " + f19251k);
            String a = m5154a(f19250j);
            if (!TextUtils.isEmpty(a)) {
                return a;
            }
            String a2 = m5154a(f19251k);
            if (!TextUtils.isEmpty(a2)) {
                return a2;
            }
            return null;
        }
    }

    /* renamed from: a */
    private static String m5154a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = Pattern.compile("rom_([\\d]*).?([\\d]*)", 2).matcher(str);
        if (!matcher.find()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(matcher.group(1));
        sb.append(TextUtils.isEmpty(matcher.group(2)) ? "0" : matcher.group(2).substring(0, 1));
        return sb.toString();
    }

    /* renamed from: b */
    private static boolean m5151b(String str) {
        String b = C4596ad.m5209b("ro.vivo.rom", "");
        String b2 = C4596ad.m5209b("ro.vivo.rom.version", "");
        C4598s.m5122d("Device", "ro.vivo.rom = " + b + " ; ro.vivo.rom.version = " + b2);
        if (b == null || !b.contains(str)) {
            return b2 != null && b2.contains(str);
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m5152b() {
        if (TextUtils.isEmpty(Build.MANUFACTURER)) {
            C4598s.m5122d("Device", "Build.MANUFACTURER is null");
            return false;
        }
        C4598s.m5122d("Device", "Build.MANUFACTURER is " + Build.MANUFACTURER);
        return Build.MANUFACTURER.toLowerCase().contains("bbk") || Build.MANUFACTURER.toLowerCase().startsWith("vivo");
    }

    static {
        String str;
        if (Build.VERSION.SDK_INT >= 26) {
            str = C4596ad.m5209b("ro.product.country.region", "N");
        } else {
            str = C4596ad.m5209b("ro.product.customize.bbk", "N");
        }
        f19242b = str;
        f19243c = "RU".equals(f19242b);
        f19244d = "IN".equals(f19242b);
        f19245e = m5151b("rom_1.0");
        f19246f = m5151b("rom_2.0");
        f19247g = m5151b("rom_2.5");
        f19248h = m5151b("rom_3.0");
        f19250j = null;
        f19251k = null;
        f19252l = "";
        f19253m = "";
    }
}
