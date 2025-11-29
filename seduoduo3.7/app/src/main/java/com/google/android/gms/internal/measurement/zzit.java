package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzhv;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzit implements zzjy {

    /* renamed from: a */
    public static final zzjd f20701a = new zziw();

    /* renamed from: b */
    public final zzjd f20702b;

    public zzit() {
        this(new zziv(zzhw.m23547a(), m23501a()));
    }

    @Override // com.google.android.gms.internal.measurement.zzjy
    /* renamed from: a */
    public final <T> zzjv<T> mo23292a(Class<T> cls) {
        zzjx.m23335a((Class<?>) cls);
        zzje b = this.f20702b.mo23472b(cls);
        if (b.mo23265l()) {
            if (zzhv.class.isAssignableFrom(cls)) {
                return zzjm.m23414a(zzjx.m23323c(), zzhl.m23621a(), b.mo23264m());
            }
            return zzjm.m23414a(zzjx.m23348a(), zzhl.m23620b(), b.mo23264m());
        } else if (zzhv.class.isAssignableFrom(cls)) {
            if (m23500a(b)) {
                return zzjk.m23448a(cls, b, zzjq.m23411b(), zziq.m23508b(), zzjx.m23323c(), zzhl.m23621a(), zzjb.m23483b());
            }
            return zzjk.m23448a(cls, b, zzjq.m23411b(), zziq.m23508b(), zzjx.m23323c(), (zzhk<?>) null, zzjb.m23483b());
        } else if (m23500a(b)) {
            return zzjk.m23448a(cls, b, zzjq.m23412a(), zziq.m23509a(), zzjx.m23348a(), zzhl.m23620b(), zzjb.m23484a());
        } else {
            return zzjk.m23448a(cls, b, zzjq.m23412a(), zziq.m23509a(), zzjx.m23331b(), (zzhk<?>) null, zzjb.m23484a());
        }
    }

    public zzit(zzjd zzjdVar) {
        zzhx.m23541a(zzjdVar, "messageInfoFactory");
        this.f20702b = zzjdVar;
    }

    /* renamed from: a */
    public static boolean m23500a(zzje zzjeVar) {
        return zzjeVar.mo23266b() == zzhv.zze.f20657i;
    }

    /* renamed from: a */
    public static zzjd m23501a() {
        try {
            return (zzjd) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return f20701a;
        }
    }
}
