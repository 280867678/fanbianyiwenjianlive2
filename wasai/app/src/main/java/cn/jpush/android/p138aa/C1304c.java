package cn.jpush.android.p138aa;

import android.text.TextUtils;
import cn.jpush.android.helper.Logger;

/* renamed from: cn.jpush.android.aa.c */
/* loaded from: classes.dex */
public class C1304c {
    /* renamed from: a */
    public static byte[] m18780a(int i) {
        C1306e eVar = new C1306e(128);
        eVar.m18768a(i);
        return eVar.m18769a();
    }

    /* renamed from: a */
    public static byte[] m18779a(int i, byte b, long j, String str) {
        C1306e eVar = new C1306e(128);
        eVar.m18762b(i);
        eVar.m18768a((int) b);
        eVar.m18767a(j);
        if (!TextUtils.isEmpty(str)) {
            eVar.m18764a(m18774b(str));
        }
        return eVar.m18769a();
    }

    /* renamed from: a */
    public static byte[] m18778a(int i, int i2, int i3, int i4, int i5, int i6, String str, String str2) {
        C1306e eVar = new C1306e(128);
        eVar.m18768a(i);
        eVar.m18768a(i2);
        eVar.m18768a(i3);
        eVar.m18768a(i4);
        eVar.m18768a(i5);
        eVar.m18768a(i6);
        eVar.m18765a(str);
        eVar.m18765a(str2);
        return eVar.m18769a();
    }

    /* renamed from: a */
    public static byte[] m18777a(String str) {
        C1306e eVar = new C1306e(128);
        eVar.m18768a(7);
        eVar.m18768a(1);
        eVar.m18764a(str != null ? m18774b(str) : new byte[0]);
        return eVar.m18769a();
    }

    /* renamed from: a */
    public static byte[] m18776a(String str, byte b) {
        C1306e eVar = new C1306e(8192);
        eVar.m18764a(TextUtils.isEmpty(str) ? new byte[0] : m18774b(str));
        eVar.m18768a((int) b);
        return eVar.m18769a();
    }

    /* renamed from: a */
    public static byte[] m18775a(String str, int i, String str2) {
        C1306e eVar = new C1306e(8192);
        if (i == 10) {
            eVar.m18764a(m18774b(str));
        }
        eVar.m18764a(m18774b(str2));
        return eVar.m18769a();
    }

    /* renamed from: b */
    public static byte[] m18774b(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (Throwable th) {
            Logger.m18394ee("PushPackage", "stringToUtf8Bytes error:" + th.getMessage());
            return str.getBytes();
        }
    }

    /* renamed from: c */
    public static byte[] m18773c(String str) {
        C1306e eVar = new C1306e(8192);
        eVar.m18764a(m18774b(str));
        return eVar.m18769a();
    }
}
