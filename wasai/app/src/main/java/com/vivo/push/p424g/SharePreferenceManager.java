package com.vivo.push.p424g;

import android.content.Context;

/* renamed from: com.vivo.push.g.aa */
/* loaded from: classes2.dex */
public final class SharePreferenceManager extends BaseSharePreference {

    /* renamed from: b */
    private static SharePreferenceManager f19194b;

    /* renamed from: b */
    public static synchronized SharePreferenceManager m5224b() {
        SharePreferenceManager aaVar;
        synchronized (SharePreferenceManager.class) {
            if (f19194b == null) {
                f19194b = new SharePreferenceManager();
            }
            aaVar = f19194b;
        }
        return aaVar;
    }

    /* renamed from: a */
    public final synchronized void m5225a(Context context) {
        if (this.f19226a == null) {
            this.f19226a = context;
            m5183a(context, "com.vivo.push_preferences");
        }
    }

    /* renamed from: c */
    public final byte[] m5223c() {
        byte[] c = m5222c(m5173b("com.vivo.push.secure_cache_iv", ""));
        return (c == null || c.length <= 0) ? new byte[]{34, 32, 33, 37, 33, 34, 32, 33, 33, 33, 34, 41, 35, 32, 32, 32} : c;
    }

    /* renamed from: d */
    public final byte[] m5221d() {
        byte[] c = m5222c(m5173b("com.vivo.push.secure_cache_key", ""));
        return (c == null || c.length <= 0) ? new byte[]{33, 34, 35, 36, 37, 38, 39, 40, 41, 32, 38, 37, 36, 35, 34, 33} : c;
    }

    /* renamed from: c */
    private static byte[] m5222c(String str) {
        int i;
        byte[] bArr = null;
        try {
            String[] split = str.split(",");
            if (split.length > 0) {
                bArr = new byte[split.length];
                i = split.length;
            } else {
                i = 0;
            }
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = Byte.parseByte(split[i2].trim());
            }
        } catch (Exception e) {
            C4598s.m5133a("SharePreferenceManager", "getCodeBytes error:" + e.getMessage());
        }
        return bArr;
    }
}
