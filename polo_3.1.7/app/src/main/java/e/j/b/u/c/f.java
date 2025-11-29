package e.j.b.u.c;

import e.j.b.k;

/* compiled from: QRCodeDecoderMetaData.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f11345a;

    public f(boolean z) {
        this.f11345a = z;
    }

    public void a(k[] kVarArr) {
        if (this.f11345a && kVarArr != null && kVarArr.length >= 3) {
            k kVar = kVarArr[0];
            kVarArr[0] = kVarArr[2];
            kVarArr[2] = kVar;
        }
    }
}
