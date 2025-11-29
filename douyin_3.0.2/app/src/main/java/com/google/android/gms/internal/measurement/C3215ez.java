package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3187ed;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ez */
/* loaded from: classes.dex */
public final class C3215ez implements AbstractC3248ge {

    /* renamed from: b */
    private static final AbstractC3225fi f20146b = new C3219fc();

    /* renamed from: a */
    private final AbstractC3225fi f20147a;

    public C3215ez() {
        this(new C3218fb(C3194ee.m17962a(), m17926a()));
    }

    private C3215ez(AbstractC3225fi fiVar) {
        this.f20147a = (AbstractC3225fi) C3195ef.m17956a(fiVar, "messageInfoFactory");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3248ge
    /* renamed from: a */
    public final <T> AbstractC3245gb<T> mo17719a(Class<T> cls) {
        C3247gd.m17762a((Class<?>) cls);
        AbstractC3226fj b = this.f20147a.mo17904b(cls);
        if (b.mo17694b()) {
            if (AbstractC3187ed.class.isAssignableFrom(cls)) {
                return C3234fr.m17846a(C3247gd.m17750c(), C3176dt.m18035a(), b.mo17693c());
            }
            return C3234fr.m17846a(C3247gd.m17775a(), C3176dt.m18034b(), b.mo17693c());
        } else if (AbstractC3187ed.class.isAssignableFrom(cls)) {
            if (m17925a(b)) {
                return C3232fp.m17880a(cls, b, C3238fv.m17843b(), AbstractC3211ev.m17934b(), C3247gd.m17750c(), C3176dt.m18035a(), C3223fg.m17915b());
            }
            return C3232fp.m17880a(cls, b, C3238fv.m17843b(), AbstractC3211ev.m17934b(), C3247gd.m17750c(), (AbstractC3175ds<?>) null, C3223fg.m17915b());
        } else if (m17925a(b)) {
            return C3232fp.m17880a(cls, b, C3238fv.m17844a(), AbstractC3211ev.m17935a(), C3247gd.m17775a(), C3176dt.m18034b(), C3223fg.m17916a());
        } else {
            return C3232fp.m17880a(cls, b, C3238fv.m17844a(), AbstractC3211ev.m17935a(), C3247gd.m17758b(), (AbstractC3175ds<?>) null, C3223fg.m17916a());
        }
    }

    /* renamed from: a */
    private static boolean m17925a(AbstractC3226fj fjVar) {
        return fjVar.mo17695a() == AbstractC3187ed.C3192e.f20118h;
    }

    /* renamed from: a */
    private static AbstractC3225fi m17926a() {
        try {
            return (AbstractC3225fi) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return f20146b;
        }
    }
}
