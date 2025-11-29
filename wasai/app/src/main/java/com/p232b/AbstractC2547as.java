package com.p232b;

import android.text.TextUtils;
import java.net.Proxy;
import java.util.Map;

/* compiled from: Request.java */
/* renamed from: com.b.as */
/* loaded from: classes.dex */
public abstract class AbstractC2547as {

    /* renamed from: c */
    int f12511c = 20000;

    /* renamed from: d */
    int f12512d = 20000;

    /* renamed from: e */
    Proxy f12513e = null;

    /* renamed from: a */
    public abstract Map<String, String> mo11581a();

    /* renamed from: a */
    public final void m12445a(int i) {
        this.f12511c = i;
    }

    /* renamed from: a */
    public final void m12444a(Proxy proxy) {
        this.f12513e = proxy;
    }

    /* renamed from: b */
    public abstract Map<String, String> mo11580b();

    /* renamed from: b */
    public final void m12443b(int i) {
        this.f12512d = i;
    }

    /* renamed from: c */
    public abstract String mo11579c();

    /* renamed from: d */
    public byte[] mo11683d() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public String mo12166k() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public final boolean m12442l() {
        return !TextUtils.isEmpty(mo12166k());
    }
}
