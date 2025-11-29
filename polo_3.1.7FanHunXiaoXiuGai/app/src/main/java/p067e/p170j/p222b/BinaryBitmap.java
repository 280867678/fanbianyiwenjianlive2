package p067e.p170j.p222b;

import com.google.zxing.NotFoundException;
import p067e.p170j.p222b.p226o.BitArray;
import p067e.p170j.p222b.p226o.BitMatrix;

/* renamed from: e.j.b.b */
/* loaded from: classes.dex */
public final class BinaryBitmap {

    /* renamed from: a */
    public final Binarizer f16615a;

    /* renamed from: b */
    public BitMatrix f16616b;

    public BinaryBitmap(Binarizer aVar) {
        if (aVar != null) {
            this.f16615a = aVar;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    /* renamed from: a */
    public BitArray m5933a(int i, BitArray aVar) throws NotFoundException {
        return this.f16615a.mo5788a(i, aVar);
    }

    /* renamed from: b */
    public int m5932b() {
        return this.f16615a.m5937b();
    }

    /* renamed from: c */
    public int m5931c() {
        return this.f16615a.m5935d();
    }

    /* renamed from: d */
    public boolean m5930d() {
        return this.f16615a.m5936c().m5924d();
    }

    /* renamed from: e */
    public BinaryBitmap m5929e() {
        this.f16615a.m5936c().m5923e();
        throw null;
    }

    public String toString() {
        try {
            return m5934a().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }

    /* renamed from: a */
    public BitMatrix m5934a() throws NotFoundException {
        if (this.f16616b == null) {
            this.f16616b = this.f16615a.mo5782a();
        }
        return this.f16616b;
    }
}
