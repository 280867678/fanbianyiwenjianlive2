package tencent.p681v6;

/* renamed from: tencent.v6.m0 */
/* loaded from: classes.dex */
public interface TimeBar {

    /* compiled from: TimeBar.java */
    /* renamed from: tencent.v6.m0$a */
    /* loaded from: classes.dex */
    public interface AbstractC5837a {
        /* renamed from: a */
        void mo2392a(TimeBar m0Var, long j);

        /* renamed from: b */
        void mo2391b(TimeBar m0Var, long j);

        /* renamed from: c */
        void mo2390c(TimeBar m0Var, long j, boolean z);
    }

    /* renamed from: a */
    void mo2394a(long[] jArr, boolean[] zArr, int i);

    /* renamed from: b */
    void mo2393b(AbstractC5837a aVar);

    long getPreferredUpdateDelay();

    void setBufferedPosition(long j);

    void setDuration(long j);

    void setEnabled(boolean z);

    void setPosition(long j);
}
