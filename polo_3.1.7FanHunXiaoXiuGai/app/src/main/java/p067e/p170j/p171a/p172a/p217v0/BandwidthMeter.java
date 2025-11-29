package p067e.p170j.p171a.p172a.p217v0;

import android.os.Handler;
import android.support.annotation.Nullable;

/* renamed from: e.j.a.a.v0.e */
/* loaded from: classes.dex */
public interface BandwidthMeter {

    /* compiled from: BandwidthMeter.java */
    /* renamed from: e.j.a.a.v0.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC4623a {
        void onBandwidthSample(int i, long j, long j2);
    }

    @Nullable
    /* renamed from: a */
    AbstractC4617a0 mo6449a();

    /* renamed from: a */
    void mo6446a(Handler handler, AbstractC4623a aVar);

    /* renamed from: a */
    void mo6445a(AbstractC4623a aVar);

    /* renamed from: b */
    long mo6442b();
}
