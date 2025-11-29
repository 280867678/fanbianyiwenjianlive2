package p067e.p170j.p171a.p172a.p196r0;

import p067e.p170j.p171a.p172a.Timeline;

/* renamed from: e.j.a.a.r0.w */
/* loaded from: classes.dex */
public abstract class ForwardingTimeline extends Timeline {

    /* renamed from: b */
    public final Timeline f15699b;

    public ForwardingTimeline(Timeline g0Var) {
        this.f15699b = g0Var;
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public int mo7046a(boolean z) {
        return this.f15699b.mo7046a(z);
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: b */
    public int mo7036b() {
        return this.f15699b.mo7036b();
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public Timeline.C4353c mo7048a(int i, Timeline.C4353c cVar, boolean z, long j) {
        return this.f15699b.mo7048a(i, cVar, z, j);
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: b */
    public int mo7045b(boolean z) {
        return this.f15699b.mo7045b(z);
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public int mo7037a() {
        return this.f15699b.mo7037a();
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public Timeline.C4352b mo7049a(int i, Timeline.C4352b bVar, boolean z) {
        return this.f15699b.mo7049a(i, bVar, z);
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public int mo7047a(Object obj) {
        return this.f15699b.mo7047a(obj);
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public Object mo7050a(int i) {
        return this.f15699b.mo7050a(i);
    }
}
