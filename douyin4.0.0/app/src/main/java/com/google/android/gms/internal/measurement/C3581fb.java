package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fb */
/* loaded from: classes.dex */
final class C3581fb implements AbstractC3588fi {

    /* renamed from: a */
    private AbstractC3588fi[] f22181a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3581fb(AbstractC3588fi... fiVarArr) {
        this.f22181a = fiVarArr;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3588fi
    /* renamed from: a */
    public final boolean mo20490a(Class<?> cls) {
        for (AbstractC3588fi fiVar : this.f22181a) {
            if (fiVar.mo20490a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3588fi
    /* renamed from: b */
    public final AbstractC3589fj mo20489b(Class<?> cls) {
        AbstractC3588fi[] fiVarArr;
        for (AbstractC3588fi fiVar : this.f22181a) {
            if (fiVar.mo20490a(cls)) {
                return fiVar.mo20489b(cls);
            }
        }
        String valueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(valueOf.length() != 0 ? "No factory is available for message type: ".concat(valueOf) : new String("No factory is available for message type: "));
    }
}
