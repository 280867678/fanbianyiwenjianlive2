package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zziv implements zzjd {

    /* renamed from: a */
    public zzjd[] f20706a;

    public zziv(zzjd... zzjdVarArr) {
        this.f20706a = zzjdVarArr;
    }

    @Override // com.google.android.gms.internal.measurement.zzjd
    /* renamed from: a */
    public final boolean mo23473a(Class<?> cls) {
        for (zzjd zzjdVar : this.f20706a) {
            if (zzjdVar.mo23473a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzjd
    /* renamed from: b */
    public final zzje mo23472b(Class<?> cls) {
        zzjd[] zzjdVarArr;
        for (zzjd zzjdVar : this.f20706a) {
            if (zzjdVar.mo23473a(cls)) {
                return zzjdVar.mo23472b(cls);
            }
        }
        String valueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(valueOf.length() != 0 ? "No factory is available for message type: ".concat(valueOf) : new String("No factory is available for message type: "));
    }
}
