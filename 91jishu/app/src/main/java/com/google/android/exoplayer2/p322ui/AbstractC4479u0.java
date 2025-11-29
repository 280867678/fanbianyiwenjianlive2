package com.google.android.exoplayer2.p322ui;

/* renamed from: com.google.android.exoplayer2.ui.u0 */
/* loaded from: classes.dex */
public interface AbstractC4479u0 {

    /* renamed from: com.google.android.exoplayer2.ui.u0$a */
    /* loaded from: classes.dex */
    public interface AbstractC4480a {
        /* renamed from: a */
        void mo11253a(AbstractC4479u0 abstractC4479u0, long j);

        /* renamed from: b */
        void mo11252b(AbstractC4479u0 abstractC4479u0, long j, boolean z);

        /* renamed from: c */
        void mo11251c(AbstractC4479u0 abstractC4479u0, long j);
    }

    /* renamed from: a */
    void mo11255a(long[] jArr, boolean[] zArr, int i);

    /* renamed from: b */
    void mo11254b(AbstractC4480a abstractC4480a);

    long getPreferredUpdateDelay();

    void setBufferedPosition(long j);

    void setDuration(long j);

    void setEnabled(boolean z);

    void setPosition(long j);
}
