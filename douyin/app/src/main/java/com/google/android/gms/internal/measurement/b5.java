package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class b5 implements i5 {

    /* renamed from: a  reason: collision with root package name */
    private i5[] f6176a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b5(i5... i5VarArr) {
        this.f6176a = i5VarArr;
    }

    @Override // com.google.android.gms.internal.measurement.i5
    public final boolean a(Class<?> cls) {
        for (i5 i5Var : this.f6176a) {
            if (i5Var.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.i5
    public final j5 b(Class<?> cls) {
        i5[] i5VarArr;
        for (i5 i5Var : this.f6176a) {
            if (i5Var.a(cls)) {
                return i5Var.b(cls);
            }
        }
        String valueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(valueOf.length() != 0 ? "No factory is available for message type: ".concat(valueOf) : new String("No factory is available for message type: "));
    }
}
