package com.google.android.exoplayer2.p327ui;

/* renamed from: com.google.android.exoplayer2.ui.u0 */
/* loaded from: classes.dex */
public interface AbstractC4552u0 {

    /* renamed from: com.google.android.exoplayer2.ui.u0$a */
    /* loaded from: classes.dex */
    public interface AbstractC4553a {
        /* renamed from: a */
        void mo12163a(AbstractC4552u0 abstractC4552u0, long j);

        /* renamed from: b */
        void mo12162b(AbstractC4552u0 abstractC4552u0, long j, boolean z);

        /* renamed from: c */
        void mo12161c(AbstractC4552u0 abstractC4552u0, long j);
    }

    /* renamed from: a */
    void mo12165a(long[] jArr, boolean[] zArr, int i);

    /* renamed from: b */
    void mo12164b(AbstractC4553a abstractC4553a);

    long getPreferredUpdateDelay();

    void setBufferedPosition(long j);

    void setDuration(long j);

    void setEnabled(boolean z);

    void setPosition(long j);
}
