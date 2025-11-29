package tencent.p679v4;

import java.util.Collection;
import java.util.HashMap;
import tencent.p804z5.ShuffleOrder;

/* renamed from: tencent.v4.q1 */
/* loaded from: classes.dex */
public final class PlaylistTimeline extends AbstractConcatenatedTimeline {

    /* renamed from: e */
    public final int f22007e;

    /* renamed from: f */
    public final int f22008f;

    /* renamed from: g */
    public final int[] f22009g;

    /* renamed from: h */
    public final int[] f22010h;

    /* renamed from: i */
    public final Timeline[] f22011i;

    /* renamed from: j */
    public final Object[] f22012j;

    /* renamed from: k */
    public final HashMap<Object, Integer> f22013k = new HashMap<>();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaylistTimeline(Collection<? extends MediaSourceInfoHolder> collection, ShuffleOrder n0Var) {
        super(false, n0Var);
        int i = 0;
        int size = collection.size();
        this.f22009g = new int[size];
        this.f22010h = new int[size];
        this.f22011i = new Timeline[size];
        this.f22012j = new Object[size];
        int i2 = 0;
        int i3 = 0;
        for (MediaSourceInfoHolder i1Var : collection) {
            this.f22011i[i3] = i1Var.mo2717b();
            this.f22010h[i3] = i;
            this.f22009g[i3] = i2;
            i += this.f22011i[i3].mo191p();
            i2 += this.f22011i[i3].mo194i();
            this.f22012j[i3] = i1Var.mo2718a();
            HashMap<Object, Integer> hashMap = this.f22013k;
            Object obj = this.f22012j[i3];
            i3++;
            hashMap.put(obj, Integer.valueOf(i3));
        }
        this.f22007e = i;
        this.f22008f = i2;
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: i */
    public int mo194i() {
        return this.f22008f;
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: p */
    public int mo191p() {
        return this.f22007e;
    }
}
