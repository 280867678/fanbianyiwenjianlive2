package io1.reactivex.p484b0.p497i;

import android.support.p004v7.widget.RecyclerView;
import java.util.concurrent.atomic.AtomicLong;
import io1.reactivex.plugins.RxJavaPlugins;

/* renamed from: f.a.b0.i.b */
/* loaded from: classes2.dex */
public final class BackpressureHelper {
    /* renamed from: a */
    public static long m628a(long j, long j2) {
        long j3 = j + j2;
        return j3 < 0 ? RecyclerView.FOREVER_NS : j3;
    }

    /* renamed from: a */
    public static long m627a(AtomicLong atomicLong, long j) {
        long j2;
        do {
            j2 = atomicLong.get();
            if (j2 == RecyclerView.FOREVER_NS) {
                return RecyclerView.FOREVER_NS;
            }
        } while (!atomicLong.compareAndSet(j2, m628a(j2, j)));
        return j2;
    }

    /* renamed from: b */
    public static long m626b(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            if (j2 == RecyclerView.FOREVER_NS) {
                return RecyclerView.FOREVER_NS;
            }
            j3 = j2 - j;
            if (j3 < 0) {
                RxJavaPlugins.m586b(new IllegalStateException("More produced than requested: " + j3));
                j3 = 0L;
            }
        } while (!atomicLong.compareAndSet(j2, j3));
        return j3;
    }
}
