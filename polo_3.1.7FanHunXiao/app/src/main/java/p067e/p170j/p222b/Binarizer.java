package p067e.p170j.p222b;

import com.google.zxing.NotFoundException;
import p067e.p170j.p222b.p226o.BitArray;
import p067e.p170j.p222b.p226o.BitMatrix;

/* renamed from: e.j.b.a */
/* loaded from: classes.dex */
public abstract class Binarizer {

    /* renamed from: a */
    public final LuminanceSource f16614a;

    public Binarizer(LuminanceSource dVar) {
        this.f16614a = dVar;
    }

    /* renamed from: a */
    public abstract BitArray mo5788a(int i, BitArray aVar) throws NotFoundException;

    /* renamed from: a */
    public abstract BitMatrix mo5782a() throws NotFoundException;

    /* renamed from: b */
    public final int m5937b() {
        return this.f16614a.m5926a();
    }

    /* renamed from: c */
    public final LuminanceSource m5936c() {
        return this.f16614a;
    }

    /* renamed from: d */
    public final int m5935d() {
        return this.f16614a.m5925c();
    }
}
