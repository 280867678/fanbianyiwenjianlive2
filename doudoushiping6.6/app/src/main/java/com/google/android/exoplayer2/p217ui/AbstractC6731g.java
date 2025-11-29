package com.google.android.exoplayer2.p217ui;

import android.support.annotation.AbstractC0209ag;

/* renamed from: com.google.android.exoplayer2.ui.g */
/* loaded from: classes4.dex */
public interface AbstractC6731g {

    /* renamed from: com.google.android.exoplayer2.ui.g$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6732a {
        /* renamed from: a */
        void mo48094a(AbstractC6731g gVar, long j);

        /* renamed from: a */
        void mo48093a(AbstractC6731g gVar, long j, boolean z);

        /* renamed from: b */
        void mo48092b(AbstractC6731g gVar, long j);
    }

    void addListener(AbstractC6732a aVar);

    void removeListener(AbstractC6732a aVar);

    void setAdGroupTimesMs(@AbstractC0209ag long[] jArr, @AbstractC0209ag boolean[] zArr, int i);

    void setBufferedPosition(long j);

    void setDuration(long j);

    void setEnabled(boolean z);

    void setKeyCountIncrement(int i);

    void setKeyTimeIncrement(long j);

    void setPosition(long j);
}
