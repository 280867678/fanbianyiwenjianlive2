package tencent.p465o7;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.x6 */
/* loaded from: classes.dex */
public abstract class AbstractC4018x6 implements Iterable, Serializable {

    /* renamed from: a */
    public static final AbstractC4018x6 f16140a = new C3988v6(C3675a8.f15513b);
    private int zzc = 0;

    static {
        int i = C3868n6.f15948a;
    }

    /* renamed from: p */
    public static int m5557p(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(outline.m3591y("Beginning index: ", i, " < 0"));
        } else if (i2 < i) {
            throw new IndexOutOfBoundsException(outline.m3590z("Beginning index larger than ending index: ", i, ", ", i2));
        } else {
            throw new IndexOutOfBoundsException(outline.m3590z("End index: ", i2, " >= ", i3));
        }
    }

    /* renamed from: r */
    public static AbstractC4018x6 m5555r(byte[] bArr, int i, int i2) {
        m5557p(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new C3988v6(bArr2);
    }

    public abstract boolean equals(Object obj);

    /* renamed from: f */
    public abstract byte mo5565f(int i);

    /* renamed from: g */
    public abstract byte mo5564g(int i);

    /* renamed from: h */
    public abstract int mo5563h();

    public final int hashCode() {
        int i = this.zzc;
        if (i == 0) {
            int h = mo5563h();
            i = mo5562i(h, 0, h);
            if (i == 0) {
                i = 1;
            }
            this.zzc = i;
        }
        return i;
    }

    /* renamed from: i */
    public abstract int mo5562i(int i, int i2, int i3);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C3928r6(this);
    }

    /* renamed from: j */
    public abstract AbstractC4018x6 mo5561j(int i, int i2);

    /* renamed from: l */
    public abstract String mo5560l(Charset charset);

    /* renamed from: m */
    public abstract void mo5559m(C3913q6 q6Var);

    /* renamed from: o */
    public abstract boolean mo5558o();

    /* renamed from: q */
    public final int m5556q() {
        return this.zzc;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(mo5563h());
        objArr[2] = mo5563h() <= 50 ? C5817h0.m2526A0(this) : C5817h0.m2526A0(mo5561j(0, 47)).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }
}
