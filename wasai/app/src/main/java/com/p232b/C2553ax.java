package com.p232b;

import android.content.Context;

/* compiled from: OfflineLocEntity.java */
/* renamed from: com.b.ax */
/* loaded from: classes.dex */
public final class C2553ax {

    /* renamed from: a */
    private Context f12529a;

    /* renamed from: b */
    private C2651dn f12530b;

    /* renamed from: c */
    private String f12531c;

    public C2553ax(Context context, C2651dn dnVar, String str) {
        this.f12529a = context.getApplicationContext();
        this.f12530b = dnVar;
        this.f12531c = str;
    }

    /* renamed from: a */
    private static String m12433a(Context context, C2651dn dnVar, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("\"sdkversion\":\"");
            sb.append(dnVar.m11748c());
            sb.append("\",\"product\":\"");
            sb.append(dnVar.m11754a());
            sb.append("\",\"nt\":\"");
            sb.append(C2641dh.m11816e(context));
            sb.append("\",\"details\":");
            sb.append(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final byte[] m12434a() {
        return C2653do.m11724a(m12433a(this.f12529a, this.f12530b, this.f12531c));
    }
}
