package p067e.p170j.p171a.p172a.p215u0;

import android.support.annotation.Nullable;

/* renamed from: e.j.a.a.u0.f */
/* loaded from: classes.dex */
public interface TimeBar {

    /* compiled from: TimeBar.java */
    /* renamed from: e.j.a.a.u0.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC4610a {
        /* renamed from: a */
        void mo6612a(TimeBar fVar, long j);

        /* renamed from: a */
        void mo6611a(TimeBar fVar, long j, boolean z);

        /* renamed from: b */
        void mo6610b(TimeBar fVar, long j);
    }

    void addListener(AbstractC4610a aVar);

    void removeListener(AbstractC4610a aVar);

    void setAdGroupTimesMs(@Nullable long[] jArr, @Nullable boolean[] zArr, int i);

    void setBufferedPosition(long j);

    void setDuration(long j);

    void setEnabled(boolean z);

    void setPosition(long j);
}
