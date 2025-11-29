package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fb */
/* loaded from: classes.dex */
final class C3218fb implements AbstractC3225fi {

    /* renamed from: a */
    private AbstractC3225fi[] f20155a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3218fb(AbstractC3225fi... fiVarArr) {
        this.f20155a = fiVarArr;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3225fi
    /* renamed from: a */
    public final boolean mo17905a(Class<?> cls) {
        for (AbstractC3225fi fiVar : this.f20155a) {
            if (fiVar.mo17905a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3225fi
    /* renamed from: b */
    public final AbstractC3226fj mo17904b(Class<?> cls) {
        AbstractC3225fi[] fiVarArr;
        for (AbstractC3225fi fiVar : this.f20155a) {
            if (fiVar.mo17905a(cls)) {
                return fiVar.mo17904b(cls);
            }
        }
        String valueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(valueOf.length() != 0 ? "No factory is available for message type: ".concat(valueOf) : new String("No factory is available for message type: "));
    }
}
