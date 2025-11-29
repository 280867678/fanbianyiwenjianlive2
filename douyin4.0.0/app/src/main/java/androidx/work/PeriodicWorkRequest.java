package androidx.work;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.work.WorkRequest;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

/* renamed from: androidx.work.m */
/* loaded from: classes.dex */
public final class PeriodicWorkRequest extends WorkRequest {
    @SuppressLint({"MinMaxConstant"})

    /* renamed from: a */
    public static final long f10054a = 900000;
    @SuppressLint({"MinMaxConstant"})

    /* renamed from: b */
    public static final long f10055b = 300000;

    PeriodicWorkRequest(C1418a aVar) {
        super(aVar.f10069b, aVar.f10070c, aVar.f10071d);
    }

    /* compiled from: PeriodicWorkRequest.java */
    /* renamed from: androidx.work.m$a */
    /* loaded from: classes.dex */
    public static final class C1418a extends WorkRequest.AbstractC1420a<C1418a, PeriodicWorkRequest> {
        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: b */
        public C1418a mo34338c() {
            return this;
        }

        public C1418a(@NonNull Class<? extends ListenableWorker> cls, long j, @NonNull TimeUnit timeUnit) {
            super(cls);
            this.f10070c.m34747b(timeUnit.toMillis(j));
        }

        @RequiresApi(26)
        public C1418a(@NonNull Class<? extends ListenableWorker> cls, @NonNull Duration duration) {
            super(cls);
            this.f10070c.m34747b(duration.toMillis());
        }

        public C1418a(@NonNull Class<? extends ListenableWorker> cls, long j, @NonNull TimeUnit timeUnit, long j2, @NonNull TimeUnit timeUnit2) {
            super(cls);
            this.f10070c.m34749a(timeUnit.toMillis(j), timeUnit2.toMillis(j2));
        }

        @RequiresApi(26)
        public C1418a(@NonNull Class<? extends ListenableWorker> cls, @NonNull Duration duration, @NonNull Duration duration2) {
            super(cls);
            this.f10070c.m34749a(duration.toMillis(), duration2.toMillis());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public PeriodicWorkRequest mo34336d() {
            if (this.f10068a && Build.VERSION.SDK_INT >= 23 && this.f10070c.f9596k.m34936c()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            } else if (!this.f10070c.f9603r || Build.VERSION.SDK_INT < 23 || !this.f10070c.f9596k.m34936c()) {
                return new PeriodicWorkRequest(this);
            } else {
                throw new IllegalArgumentException("Cannot run in foreground with an idle mode constraint");
            }
        }
    }
}
