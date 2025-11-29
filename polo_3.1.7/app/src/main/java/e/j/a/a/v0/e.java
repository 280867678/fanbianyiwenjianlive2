package e.j.a.a.v0;

import android.os.Handler;
import android.support.annotation.Nullable;

/* compiled from: BandwidthMeter.java */
/* loaded from: classes.dex */
public interface e {

    /* compiled from: BandwidthMeter.java */
    /* loaded from: classes.dex */
    public interface a {
        void onBandwidthSample(int i2, long j, long j2);
    }

    @Nullable
    a0 a();

    void a(Handler handler, a aVar);

    void a(a aVar);

    long b();
}
