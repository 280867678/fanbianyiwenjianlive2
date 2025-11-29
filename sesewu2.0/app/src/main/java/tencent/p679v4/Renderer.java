package tencent.p679v4;

import tencent.p679v4.PlayerMessage;
import tencent.p774y6.MediaClock;
import tencent.p804z5.SampleStream;

/* renamed from: tencent.v4.s1 */
/* loaded from: classes.dex */
public interface Renderer extends PlayerMessage.AbstractC5758b {

    /* compiled from: Renderer.java */
    /* renamed from: tencent.v4.s1$a */
    /* loaded from: classes.dex */
    public interface AbstractC5763a {
        /* renamed from: a */
        void mo2714a();

        /* renamed from: b */
        void mo2713b(long j);
    }

    /* renamed from: a */
    boolean mo1457a();

    /* renamed from: e */
    void mo2746e();

    /* renamed from: f */
    String mo143f();

    /* renamed from: g */
    boolean mo141g();

    int getState();

    int getTrackType();

    /* renamed from: h */
    void mo2745h(int i);

    /* renamed from: i */
    boolean mo2744i();

    /* renamed from: j */
    void mo2743j(RendererConfiguration u1Var, Format[] y0VarArr, SampleStream l0Var, long j, boolean z, boolean z2, long j2, long j3);

    /* renamed from: l */
    void mo2742l(long j, long j2);

    /* renamed from: n */
    SampleStream mo2741n();

    /* renamed from: o */
    void mo2740o(Format[] y0VarArr, SampleStream l0Var, long j, long j2);

    /* renamed from: p */
    void mo2739p();

    /* renamed from: q */
    void mo2738q();

    /* renamed from: r */
    long mo2737r();

    void reset();

    /* renamed from: s */
    void mo2736s(long j);

    void start();

    void stop();

    /* renamed from: t */
    boolean mo2735t();

    /* renamed from: u */
    MediaClock mo1455u();

    /* renamed from: v */
    RendererCapabilities mo2734v();

    /* renamed from: x */
    default void mo131x(float f, float f2) {
    }
}
