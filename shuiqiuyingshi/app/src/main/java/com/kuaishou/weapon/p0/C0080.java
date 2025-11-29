package com.kuaishou.weapon.p0;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.UUID;

/* renamed from: com.kuaishou.weapon.p0.ʻᐧ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C0080 {

    /* renamed from: ʾ  reason: contains not printable characters */
    public static final String f49 = "weapon.set";

    /* renamed from: ʿ  reason: contains not printable characters */
    public static String f50;

    /* renamed from: ʻ  reason: contains not printable characters */
    public static String f46 = C0217.m2290("Y29tLmt3YWkud2VhcG9u", 2);

    /* renamed from: ʼ  reason: contains not printable characters */
    public static String f47 = C0217.m2290(f47, 2);

    /* renamed from: ʼ  reason: contains not printable characters */
    public static String f47 = C0217.m2290(f47, 2);

    /* renamed from: ʽ  reason: contains not printable characters */
    public static String f48 = C0217.m2290(f48, 2);

    /* renamed from: ʽ  reason: contains not printable characters */
    public static String f48 = C0217.m2290(f48, 2);

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:3:0x0002, B:8:0x001d, B:10:0x0023, B:11:0x002b, B:16:0x0047, B:18:0x004d, B:20:0x0057, B:25:0x0043, B:26:0x0019), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:3:0x0002, B:8:0x001d, B:10:0x0023, B:11:0x002b, B:16:0x0047, B:18:0x004d, B:20:0x0057, B:25:0x0043, B:26:0x0019), top: B:2:0x0002 }] */
    /* renamed from: ʻ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m1508(Context context) {
        String m2179;
        String m2208;
        try {
            C0145 m1703 = C0145.m1703(context);
            boolean m1722 = m1703.m1722("a1_p_s_p_s");
            boolean m17222 = m1703.m1722("a1_p_s_p_s_c_b");
            if (!m1722 && !m17222) {
                m2179 = "";
                if (TextUtils.isEmpty(m2179)) {
                    m2179 = UUID.randomUUID().toString();
                }
                String str = m2179 + f46;
                if (!m1722 && !m17222) {
                    m2208 = "";
                    if (!TextUtils.isEmpty(m2208) || m2208.startsWith("RISK")) {
                        m2208 = "0";
                    }
                    String stringBuffer = new StringBuffer(m2208).reverse().toString();
                    String m1488 = C0075.m1488(str);
                    return new C0068(context).m1466(m1488.toUpperCase() + "|" + stringBuffer.toUpperCase(), C0224.f716);
                }
                m2208 = C0204.m2208(context);
                if (!TextUtils.isEmpty(m2208)) {
                }
                m2208 = "0";
                String stringBuffer2 = new StringBuffer(m2208).reverse().toString();
                String m14882 = C0075.m1488(str);
                return new C0068(context).m1466(m14882.toUpperCase() + "|" + stringBuffer2.toUpperCase(), C0224.f716);
            }
            m2179 = C0204.m2179(context);
            if (TextUtils.isEmpty(m2179)) {
            }
            String str2 = m2179 + f46;
            if (!m1722) {
                m2208 = "";
                if (!TextUtils.isEmpty(m2208)) {
                }
                m2208 = "0";
                String stringBuffer22 = new StringBuffer(m2208).reverse().toString();
                String m148822 = C0075.m1488(str2);
                return new C0068(context).m1466(m148822.toUpperCase() + "|" + stringBuffer22.toUpperCase(), C0224.f716);
            }
            m2208 = C0204.m2208(context);
            if (!TextUtils.isEmpty(m2208)) {
            }
            m2208 = "0";
            String stringBuffer222 = new StringBuffer(m2208).reverse().toString();
            String m1488222 = C0075.m1488(str2);
            return new C0068(context).m1466(m1488222.toUpperCase() + "|" + stringBuffer222.toUpperCase(), C0224.f716);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static String m1509(Context context, String str) {
        try {
            return Settings.System.getString(context.getContentResolver(), str);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static synchronized String m1510(Context context) {
        synchronized (C0080.class) {
            if (!TextUtils.isEmpty(f50)) {
                return f50;
            }
            String m1517 = m1517(context);
            f50 = m1517;
            return m1517;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static void m1511(Context context, String str) {
        try {
            if (!m1513(context)) {
                return;
            }
            ContentResolver contentResolver = context.getContentResolver();
            Settings.System.putString(contentResolver, f47, str);
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis());
            Settings.System.putString(contentResolver, f49, sb.toString());
        } catch (Exception unused) {
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public static void m1512(Context context, String str) {
        C0145.m1703(context).m1737(str);
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public static boolean m1513(Context context) {
        return Build.VERSION.SDK_INT < 23 || Settings.System.canWrite(context.getApplicationContext());
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public static String m1514(Context context) {
        try {
            return C0145.m1703(context).m1733();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public static void m1515(Context context, String str) {
        m1511(context, str);
        m1512(context, str);
    }

    /* renamed from: ʿ  reason: contains not printable characters */
    public static String m1516(Context context) {
        String m1509 = m1509(context, f47);
        String m1514 = m1514(context);
        if (TextUtils.isEmpty(m1509) || !TextUtils.equals(m1509, m1514)) {
            if (!TextUtils.isEmpty(m1509)) {
                m1512(context, m1509);
                return m1509;
            } else if (TextUtils.isEmpty(m1514)) {
                return "";
            } else {
                m1511(context, m1514);
                return m1514;
            }
        }
        return m1509;
    }

    /* renamed from: ˆ  reason: contains not printable characters */
    public static String m1517(Context context) {
        String m1516 = m1516(context);
        if (!TextUtils.isEmpty(m1516)) {
            return m1516;
        }
        String m1508 = m1508(context);
        if (!TextUtils.isEmpty(m1508)) {
            m1515(context, m1508);
        }
        return m1508;
    }
}
