package com.youdao.sdk.app;

import android.util.Base64;
import com.youdao.sdk.app.other.C17341i;
import com.youdao.sdk.p449a.C17316h;
import com.youdao.sdk.ydtranslate.TranslateSdk;

/* renamed from: com.youdao.sdk.app.b */
/* loaded from: classes5.dex */
public class C17320b {
    /* renamed from: a */
    public static String[] m18768a(String str) {
        try {
            return new String[]{m18767a(C17341i.m18668a(m18769a(), str)), "0"};
        } catch (Exception unused) {
            return new String[]{m18767a(str.getBytes()), "1"};
        }
    }

    /* renamed from: b */
    public static String m18766b(String str) {
        try {
            return C17341i.m18666b(m18769a(), str);
        } catch (Exception e) {
            C17316h.m18780f("decrypt error", e);
            return null;
        }
    }

    /* renamed from: c */
    public static String m18764c(String str) {
        try {
            return m18767a(C17341i.m18668a(m18769a(), str));
        } catch (Exception e) {
            C17316h.m18780f("encrypt error", e);
            return null;
        }
    }

    /* renamed from: a */
    public static String m18769a() {
        return new TranslateSdk().signKey();
    }

    /* renamed from: a */
    public static String m18767a(byte[] bArr) {
        return new StringBuffer(Base64.encodeToString(bArr, 2)).toString();
    }

    /* renamed from: b */
    public static String m18765b(byte[] bArr) {
        return new StringBuffer(Base64.encodeToString(bArr, 2)).reverse().toString();
    }
}
