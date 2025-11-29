package com.asha.vrlib.plugins;

import android.content.Context;

/* renamed from: com.asha.vrlib.plugins.a */
/* loaded from: classes2.dex */
public abstract class AbstractC3429a {

    /* renamed from: a */
    private boolean f10232a;

    /* renamed from: b */
    private long f10233b;

    /* renamed from: a */
    public abstract void mo60469a(int i, int i2, int i3);

    /* renamed from: a */
    protected abstract void mo60468a(Context context);

    /* renamed from: b */
    public abstract void mo60466b(int i, int i2, int i3);

    /* renamed from: b */
    public final void m60473b(Context context) {
        long id = Thread.currentThread().getId();
        if (this.f10233b != id) {
            this.f10233b = id;
            this.f10232a = false;
        }
        if (!this.f10232a) {
            mo60468a(context);
            this.f10232a = true;
        }
    }
}
