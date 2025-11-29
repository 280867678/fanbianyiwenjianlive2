package com.google.android.exoplayer2.p323ui;

/* renamed from: com.google.android.exoplayer2.ui.u0 */
/* loaded from: classes.dex */
public interface AbstractC4457u0 {

    /* renamed from: com.google.android.exoplayer2.ui.u0$a */
    /* loaded from: classes.dex */
    public interface AbstractC4458a {
        /* renamed from: a */
        void mo15416a(AbstractC4457u0 abstractC4457u0, long j);

        /* renamed from: b */
        void mo15417b(AbstractC4457u0 abstractC4457u0, long j, boolean z);

        /* renamed from: c */
        void mo15418c(AbstractC4457u0 abstractC4457u0, long j);
    }

    /* renamed from: a */
    void mo15351a(long[] jArr, boolean[] zArr, int i);

    /* renamed from: b */
    void mo15352b(AbstractC4458a abstractC4458a);

    long getPreferredUpdateDelay();

    void setBufferedPosition(long j);

    void setDuration(long j);

    void setEnabled(boolean z);

    void setPosition(long j);
}
