package com;

/* compiled from: ۢۖۖۖۖۢۖۖۢۖۢۖۢۢۖۖۢۢۢۖۢۖۢۢۢۖۖۖۖۢ */
/* renamed from: com.az */
/* loaded from: classes6.dex */
public class C3456az extends AbstractC3455ay {

    /* renamed from: c */
    public static volatile C3456az f10324c;

    /* renamed from: a */
    public AbstractC3455ay f10325a;

    /* renamed from: b */
    public AbstractC3455ay f10326b;

    public C3456az() {
        C3799bz bzVar = new C3799bz();
        this.f10326b = bzVar;
        this.f10325a = bzVar;
    }

    /* renamed from: b */
    public static C3456az m60409b() {
        if (f10324c != null) {
            return f10324c;
        }
        synchronized (C3456az.class) {
            if (f10324c == null) {
                f10324c = new C3456az();
            }
        }
        return f10324c;
    }

    @Override // com.AbstractC3455ay
    /* renamed from: a */
    public boolean mo57868a() {
        return this.f10325a.mo57868a();
    }
}
