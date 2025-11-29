package tencent.p465o7;

import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.t6 */
/* loaded from: classes.dex */
public final class C3958t6 extends C3988v6 {
    private final int zzc;

    public C3958t6(byte[] bArr, int i) {
        super(bArr);
        AbstractC4018x6.m5557p(0, i, bArr.length);
        this.zzc = i;
    }

    @Override // tencent.p465o7.C3988v6, tencent.p465o7.AbstractC4018x6
    /* renamed from: f */
    public final byte mo5565f(int i) {
        int i2 = this.zzc;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.zza[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(outline.m3595w("Index < 0: ", i));
        }
        throw new ArrayIndexOutOfBoundsException(outline.m3590z("Index > length: ", i, ", ", i2));
    }

    @Override // tencent.p465o7.C3988v6, tencent.p465o7.AbstractC4018x6
    /* renamed from: g */
    public final byte mo5564g(int i) {
        return this.zza[i];
    }

    @Override // tencent.p465o7.C3988v6, tencent.p465o7.AbstractC4018x6
    /* renamed from: h */
    public final int mo5563h() {
        return this.zzc;
    }

    @Override // tencent.p465o7.C3988v6
    /* renamed from: s */
    public final int mo5621s() {
        return 0;
    }
}
