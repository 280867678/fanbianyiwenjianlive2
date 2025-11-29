package org.greenrobot.eventbus.util;

/* renamed from: org.greenrobot.eventbus.util.f */
/* loaded from: classes.dex */
public class C21127f implements AbstractC21126e {

    /* renamed from: a */
    protected final Throwable f65614a;

    /* renamed from: b */
    protected final boolean f65615b;

    /* renamed from: c */
    private Object f65616c;

    public C21127f(Throwable th) {
        this.f65614a = th;
        this.f65615b = false;
    }

    public C21127f(Throwable th, boolean z) {
        this.f65614a = th;
        this.f65615b = z;
    }

    /* renamed from: b */
    public Throwable m2787b() {
        return this.f65614a;
    }

    /* renamed from: c */
    public boolean m2786c() {
        return this.f65615b;
    }

    @Override // org.greenrobot.eventbus.util.AbstractC21126e
    /* renamed from: a */
    public Object mo2789a() {
        return this.f65616c;
    }

    @Override // org.greenrobot.eventbus.util.AbstractC21126e
    /* renamed from: a */
    public void mo2788a(Object obj) {
        this.f65616c = obj;
    }
}
