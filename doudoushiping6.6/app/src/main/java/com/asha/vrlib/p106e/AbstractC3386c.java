package com.asha.vrlib.p106e;

import com.asha.vrlib.C3328d;

/* renamed from: com.asha.vrlib.e.c */
/* loaded from: classes2.dex */
public abstract class AbstractC3386c {

    /* renamed from: a */
    private static final int f10076a = 0;

    /* renamed from: b */
    private static final String f10077b = "MD360Texture";

    /* renamed from: c */
    private int f10078c = 0;

    /* renamed from: a */
    protected abstract int mo60733a();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final boolean m60735a(int i) {
        return i == 0;
    }

    /* renamed from: a */
    public abstract boolean mo60732a(C3328d dVar);

    /* renamed from: b */
    public abstract void mo60731b();

    /* renamed from: c */
    public abstract boolean mo60729c();

    /* renamed from: d */
    public abstract void mo60728d();

    /* renamed from: e */
    public abstract void mo60727e();

    /* renamed from: f */
    public void mo60726f() {
        int a = mo60733a();
        if (a != 0) {
            this.f10078c = a;
        }
    }

    /* renamed from: g */
    public int m60734g() {
        return this.f10078c;
    }
}
