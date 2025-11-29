package com.google.android.exoplayer2.p180ui;

import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.ui.f */
/* loaded from: classes.dex */
public interface TimeBar {

    /* compiled from: TimeBar.java */
    /* renamed from: com.google.android.exoplayer2.ui.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC2469a {
        /* renamed from: a */
        void mo20667a(TimeBar fVar, long j);

        /* renamed from: a */
        void mo20666a(TimeBar fVar, long j, boolean z);

        /* renamed from: b */
        void mo20665b(TimeBar fVar, long j);
    }

    /* renamed from: a */
    void mo20670a(AbstractC2469a aVar);

    /* renamed from: a */
    void mo20669a(@Nullable long[] jArr, @Nullable boolean[] zArr, int i);

    /* renamed from: b */
    void mo20668b(AbstractC2469a aVar);

    void setBufferedPosition(long j);

    void setDuration(long j);

    void setEnabled(boolean z);

    void setKeyCountIncrement(int i);

    void setKeyTimeIncrement(long j);

    void setPosition(long j);
}
