package com.google.android.exoplayer2.p200ui;

import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.ui.f */
/* loaded from: classes.dex */
public interface TimeBar {

    /* compiled from: TimeBar.java */
    /* renamed from: com.google.android.exoplayer2.ui.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC2831a {
        /* renamed from: a */
        void mo23252a(TimeBar fVar, long j);

        /* renamed from: a */
        void mo23251a(TimeBar fVar, long j, boolean z);

        /* renamed from: b */
        void mo23250b(TimeBar fVar, long j);
    }

    /* renamed from: a */
    void mo23255a(AbstractC2831a aVar);

    /* renamed from: a */
    void mo23254a(@Nullable long[] jArr, @Nullable boolean[] zArr, int i);

    /* renamed from: b */
    void mo23253b(AbstractC2831a aVar);

    void setBufferedPosition(long j);

    void setDuration(long j);

    void setEnabled(boolean z);

    void setKeyCountIncrement(int i);

    void setKeyTimeIncrement(long j);

    void setPosition(long j);
}
