package p063c.p120j.p121a.p122a.p153m2.p155v0;

import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4653r;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.m2.v0.a */
/* loaded from: classes.dex */
public abstract class AbstractC2301a extends AbstractC2317m {

    /* renamed from: k */
    public final long f9692k;

    /* renamed from: l */
    public final long f9693l;

    /* renamed from: m */
    private C2303c f9694m;

    /* renamed from: n */
    private int[] f9695n;

    public AbstractC2301a(AbstractC4649o abstractC4649o, C4653r c4653r, C2545v0 c2545v0, int i, Object obj, long j, long j2, long j3, long j4, long j5) {
        super(abstractC4649o, c4653r, c2545v0, i, obj, j, j2, j5);
        this.f9692k = j3;
        this.f9693l = j4;
    }

    /* renamed from: i */
    public final int m19253i(int i) {
        return ((int[]) C2469f.m18564h(this.f9695n))[i];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public final C2303c m19252j() {
        return (C2303c) C2469f.m18564h(this.f9694m);
    }

    /* renamed from: k */
    public void m19251k(C2303c c2303c) {
        this.f9694m = c2303c;
        this.f9695n = c2303c.m19249a();
    }
}
