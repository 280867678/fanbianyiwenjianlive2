package androidx.work;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.work.WorkRequest;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

/* renamed from: androidx.work.i */
/* loaded from: classes.dex */
public final class PeriodicWorkRequest extends WorkRequest {

    /* renamed from: a */
    public static final long f8099a = 900000;

    /* renamed from: b */
    public static final long f8100b = 300000;

    PeriodicWorkRequest(C1124a aVar) {
        super(aVar.f8546b, aVar.f8547c, aVar.f8548d);
    }

    /* compiled from: PeriodicWorkRequest.java */
    /* renamed from: androidx.work.i$a */
    /* loaded from: classes.dex */
    public static final class C1124a extends WorkRequest.AbstractC1215a<C1124a, PeriodicWorkRequest> {
        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: b */
        public C1124a mo30481c() {
            return this;
        }

        public C1124a(@NonNull Class<? extends ListenableWorker> cls, long j, @NonNull TimeUnit timeUnit) {
            super(cls);
            this.f8547c.m30798b(timeUnit.toMillis(j));
        }

        @RequiresApi(26)
        public C1124a(@NonNull Class<? extends ListenableWorker> cls, @NonNull Duration duration) {
            super(cls);
            this.f8547c.m30798b(duration.toMillis());
        }

        public C1124a(@NonNull Class<? extends ListenableWorker> cls, long j, @NonNull TimeUnit timeUnit, long j2, @NonNull TimeUnit timeUnit2) {
            super(cls);
            this.f8547c.m30800a(timeUnit.toMillis(j), timeUnit2.toMillis(j2));
        }

        @RequiresApi(26)
        public C1124a(@NonNull Class<? extends ListenableWorker> cls, @NonNull Duration duration, @NonNull Duration duration2) {
            super(cls);
            this.f8547c.m30800a(duration.toMillis(), duration2.toMillis());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public PeriodicWorkRequest mo30479d() {
            if (!this.f8545a || Build.VERSION.SDK_INT < 23 || !this.f8547c.f8181k.m30964c()) {
                return new PeriodicWorkRequest(this);
            }
            throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
        }
    }
}
