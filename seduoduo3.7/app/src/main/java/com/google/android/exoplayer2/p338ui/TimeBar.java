package com.google.android.exoplayer2.p338ui;

import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.ui.TimeBar */
/* loaded from: classes.dex */
public interface TimeBar {

    /* renamed from: com.google.android.exoplayer2.ui.TimeBar$OnScrubListener */
    /* loaded from: classes.dex */
    public interface OnScrubListener {
        /* renamed from: a */
        void mo26052a(TimeBar timeBar, long j);

        /* renamed from: a */
        void mo26051a(TimeBar timeBar, long j, boolean z);

        /* renamed from: b */
        void mo26050b(TimeBar timeBar, long j);
    }

    /* renamed from: a */
    void mo26054a(OnScrubListener onScrubListener);

    /* renamed from: a */
    void mo26053a(@Nullable long[] jArr, @Nullable boolean[] zArr, int i);

    long getPreferredUpdateDelay();

    void setBufferedPosition(long j);

    void setDuration(long j);

    void setEnabled(boolean z);

    void setPosition(long j);
}
