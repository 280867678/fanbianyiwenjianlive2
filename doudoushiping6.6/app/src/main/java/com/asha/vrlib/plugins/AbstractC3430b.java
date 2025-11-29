package com.asha.vrlib.plugins;

import android.content.Context;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.p099b.AbstractC3300k;

/* renamed from: com.asha.vrlib.plugins.b */
/* loaded from: classes2.dex */
public abstract class AbstractC3430b {

    /* renamed from: a */
    private boolean f10234a;

    /* renamed from: b */
    private long f10235b;

    /* renamed from: c */
    private AbstractC3300k f10236c = AbstractC3300k.m60967a();

    /* renamed from: a */
    public abstract void mo60447a();

    /* renamed from: a */
    public abstract void mo60446a(int i, int i2);

    /* renamed from: a */
    public abstract void mo60433a(int i, int i2, int i3, C3285b bVar);

    /* renamed from: b */
    protected abstract void mo60431b(Context context);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public abstract boolean mo60440c();

    /* renamed from: a */
    public final void m60472a(Context context) {
        long id = Thread.currentThread().getId();
        if (id != this.f10235b) {
            this.f10235b = id;
            this.f10234a = false;
        }
        if (!this.f10234a) {
            mo60431b(context);
            this.f10234a = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public AbstractC3300k mo60453b() {
        return this.f10236c;
    }

    /* renamed from: a */
    public void m60471a(AbstractC3300k kVar) {
        this.f10236c = kVar;
    }
}
