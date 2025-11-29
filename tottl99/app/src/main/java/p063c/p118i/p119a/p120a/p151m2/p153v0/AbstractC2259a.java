package p063c.p118i.p119a.p120a.p151m2.p153v0;

import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4558r;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.m2.v0.a */
/* loaded from: classes.dex */
public abstract class AbstractC2259a extends AbstractC2275m {

    /* renamed from: k */
    public final long f9658k;

    /* renamed from: l */
    public final long f9659l;

    /* renamed from: m */
    private C2261c f9660m;

    /* renamed from: n */
    private int[] f9661n;

    public AbstractC2259a(AbstractC4554o abstractC4554o, C4558r c4558r, C2503v0 c2503v0, int i, Object obj, long j, long j2, long j3, long j4, long j5) {
        super(abstractC4554o, c4558r, c2503v0, i, obj, j, j2, j5);
        this.f9658k = j3;
        this.f9659l = j4;
    }

    /* renamed from: i */
    public final int mo8486i(int i) {
        return ((int[]) C2427f.m11769h(this.f9661n))[i];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public final C2261c mo8487j() {
        return (C2261c) C2427f.m11769h(this.f9660m);
    }

    /* renamed from: k */
    public void mo8488k(C2261c c2261c) {
        this.f9660m = c2261c;
        this.f9661n = c2261c.mo8490a();
    }
}
