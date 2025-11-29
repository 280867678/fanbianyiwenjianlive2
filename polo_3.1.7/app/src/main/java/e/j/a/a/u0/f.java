package e.j.a.a.u0;

import android.support.annotation.Nullable;

/* compiled from: TimeBar.java */
/* loaded from: classes.dex */
public interface f {

    /* compiled from: TimeBar.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(f fVar, long j);

        void a(f fVar, long j, boolean z);

        void b(f fVar, long j);
    }

    void addListener(a aVar);

    void removeListener(a aVar);

    void setAdGroupTimesMs(@Nullable long[] jArr, @Nullable boolean[] zArr, int i2);

    void setBufferedPosition(long j);

    void setDuration(long j);

    void setEnabled(boolean z);

    void setPosition(long j);
}
