package p063c.p118i.p119a.p120a.p151m2.p153v0;

import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4580r;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.m2.v0.a */
/* loaded from: classes.dex */
public abstract class AbstractC2277a extends AbstractC2293m {

    /* renamed from: k */
    public final long f9664k;

    /* renamed from: l */
    public final long f9665l;

    /* renamed from: m */
    private C2279c f9666m;

    /* renamed from: n */
    private int[] f9667n;

    public AbstractC2277a(AbstractC4576o abstractC4576o, C4580r c4580r, C2521v0 c2521v0, int i, Object obj, long j, long j2, long j3, long j4, long j5) {
        super(abstractC4576o, c4580r, c2521v0, i, obj, j, j2, j5);
        this.f9664k = j3;
        this.f9665l = j4;
    }

    /* renamed from: i */
    public final int m18246i(int i) {
        return ((int[]) C2445f.m17557h(this.f9667n))[i];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public final C2279c m18245j() {
        return (C2279c) C2445f.m17557h(this.f9666m);
    }

    /* renamed from: k */
    public void m18244k(C2279c c2279c) {
        this.f9666m = c2279c;
        this.f9667n = c2279c.m18242a();
    }
}
