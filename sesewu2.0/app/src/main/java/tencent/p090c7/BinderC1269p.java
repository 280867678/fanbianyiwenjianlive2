package tencent.p090c7;

import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.p */
/* loaded from: classes.dex */
public final class BinderC1269p extends AbstractBinderC1268o {

    /* renamed from: c */
    public final byte[] f6615c;

    public BinderC1269p(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f6615c = bArr;
    }

    @Override // tencent.p090c7.AbstractBinderC1268o
    /* renamed from: C */
    public final byte[] mo9492C() {
        return this.f6615c;
    }
}
