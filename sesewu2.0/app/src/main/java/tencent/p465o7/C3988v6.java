package tencent.p465o7;

import java.nio.charset.Charset;
import java.util.Objects;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.v6 */
/* loaded from: classes.dex */
public class C3988v6 extends AbstractC3973u6 {
    public final byte[] zza;

    public C3988v6(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.zza = bArr;
    }

    @Override // tencent.p465o7.AbstractC4018x6
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC4018x6) || mo5563h() != ((AbstractC4018x6) obj).mo5563h()) {
            return false;
        }
        if (mo5563h() == 0) {
            return true;
        }
        if (!(obj instanceof C3988v6)) {
            return obj.equals(this);
        }
        C3988v6 v6Var = (C3988v6) obj;
        int q = m5556q();
        int q2 = v6Var.m5556q();
        if (q != 0 && q2 != 0 && q != q2) {
            return false;
        }
        int h = mo5563h();
        if (h > v6Var.mo5563h()) {
            throw new IllegalArgumentException("Length too large: " + h + mo5563h());
        } else if (h <= v6Var.mo5563h()) {
            byte[] bArr = this.zza;
            byte[] bArr2 = v6Var.zza;
            v6Var.mo5621s();
            int i = 0;
            int i2 = 0;
            while (i < h) {
                if (bArr[i] != bArr2[i2]) {
                    return false;
                }
                i++;
                i2++;
            }
            return true;
        } else {
            throw new IllegalArgumentException(outline.m3590z("Ran off end of other: 0, ", h, ", ", v6Var.mo5563h()));
        }
    }

    @Override // tencent.p465o7.AbstractC4018x6
    /* renamed from: f */
    public byte mo5565f(int i) {
        return this.zza[i];
    }

    @Override // tencent.p465o7.AbstractC4018x6
    /* renamed from: g */
    public byte mo5564g(int i) {
        return this.zza[i];
    }

    @Override // tencent.p465o7.AbstractC4018x6
    /* renamed from: h */
    public int mo5563h() {
        return this.zza.length;
    }

    @Override // tencent.p465o7.AbstractC4018x6
    /* renamed from: i */
    public final int mo5562i(int i, int i2, int i3) {
        byte[] bArr = this.zza;
        Charset charset = C3675a8.f15512a;
        for (int i4 = 0; i4 < i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    @Override // tencent.p465o7.AbstractC4018x6
    /* renamed from: j */
    public final AbstractC4018x6 mo5561j(int i, int i2) {
        int p = AbstractC4018x6.m5557p(0, i2, mo5563h());
        return p == 0 ? AbstractC4018x6.f16140a : new C3958t6(this.zza, p);
    }

    @Override // tencent.p465o7.AbstractC4018x6
    /* renamed from: l */
    public final String mo5560l(Charset charset) {
        return new String(this.zza, 0, mo5563h(), charset);
    }

    @Override // tencent.p465o7.AbstractC4018x6
    /* renamed from: m */
    public final void mo5559m(C3913q6 q6Var) {
        ((C4046z6) q6Var).m5465y(this.zza, 0, mo5563h());
    }

    @Override // tencent.p465o7.AbstractC4018x6
    /* renamed from: o */
    public final boolean mo5558o() {
        return C3812ja.m6096d(this.zza, 0, mo5563h());
    }

    /* renamed from: s */
    public int mo5621s() {
        return 0;
    }
}
