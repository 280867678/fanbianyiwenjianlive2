package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3550ed;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ez */
/* loaded from: classes.dex */
public final class C3578ez implements AbstractC3611ge {

    /* renamed from: b */
    private static final AbstractC3588fi f22172b = new C3582fc();

    /* renamed from: a */
    private final AbstractC3588fi f22173a;

    public C3578ez() {
        this(new C3581fb(C3557ee.m20547a(), m20511a()));
    }

    private C3578ez(AbstractC3588fi fiVar) {
        this.f22173a = (AbstractC3588fi) C3558ef.m20541a(fiVar, "messageInfoFactory");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3611ge
    /* renamed from: a */
    public final <T> AbstractC3608gb<T> mo20304a(Class<T> cls) {
        C3610gd.m20347a((Class<?>) cls);
        AbstractC3589fj b = this.f22173a.mo20489b(cls);
        if (b.mo20279b()) {
            if (AbstractC3550ed.class.isAssignableFrom(cls)) {
                return C3597fr.m20431a(C3610gd.m20335c(), C3539dt.m20620a(), b.mo20278c());
            }
            return C3597fr.m20431a(C3610gd.m20360a(), C3539dt.m20619b(), b.mo20278c());
        } else if (AbstractC3550ed.class.isAssignableFrom(cls)) {
            if (m20510a(b)) {
                return C3595fp.m20465a(cls, b, C3601fv.m20428b(), AbstractC3574ev.m20519b(), C3610gd.m20335c(), C3539dt.m20620a(), C3586fg.m20500b());
            }
            return C3595fp.m20465a(cls, b, C3601fv.m20428b(), AbstractC3574ev.m20519b(), C3610gd.m20335c(), (AbstractC3538ds<?>) null, C3586fg.m20500b());
        } else if (m20510a(b)) {
            return C3595fp.m20465a(cls, b, C3601fv.m20429a(), AbstractC3574ev.m20520a(), C3610gd.m20360a(), C3539dt.m20619b(), C3586fg.m20501a());
        } else {
            return C3595fp.m20465a(cls, b, C3601fv.m20429a(), AbstractC3574ev.m20520a(), C3610gd.m20343b(), (AbstractC3538ds<?>) null, C3586fg.m20501a());
        }
    }

    /* renamed from: a */
    private static boolean m20510a(AbstractC3589fj fjVar) {
        return fjVar.mo20280a() == AbstractC3550ed.C3555e.f22144h;
    }

    /* renamed from: a */
    private static AbstractC3588fi m20511a() {
        try {
            return (AbstractC3588fi) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return f22172b;
        }
    }
}
