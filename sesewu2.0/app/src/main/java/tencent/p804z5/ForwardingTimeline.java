package tencent.p804z5;

import tencent.p679v4.Timeline;

/* renamed from: tencent.z5.v */
/* loaded from: classes.dex */
public abstract class ForwardingTimeline extends Timeline {

    /* renamed from: b */
    public final Timeline f27216b;

    public ForwardingTimeline(Timeline z1Var) {
        this.f27216b = z1Var;
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: a */
    public int mo230a(boolean z) {
        return this.f27216b.mo230a(z);
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: b */
    public int mo196b(Object obj) {
        return this.f27216b.mo196b(obj);
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: c */
    public int mo229c(boolean z) {
        return this.f27216b.mo229c(z);
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: e */
    public int mo228e(int i, int i2, boolean z) {
        return this.f27216b.mo228e(i, i2, z);
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: g */
    public Timeline.C5790b mo195g(int i, Timeline.C5790b bVar, boolean z) {
        return this.f27216b.mo195g(i, bVar, z);
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: i */
    public int mo194i() {
        return this.f27216b.mo194i();
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: l */
    public int mo227l(int i, int i2, boolean z) {
        return this.f27216b.mo227l(i, i2, z);
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: m */
    public Object mo193m(int i) {
        return this.f27216b.mo193m(i);
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: o */
    public Timeline.C5791c mo192o(int i, Timeline.C5791c cVar, long j) {
        return this.f27216b.mo192o(i, cVar, j);
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: p */
    public int mo191p() {
        return this.f27216b.mo191p();
    }
}
