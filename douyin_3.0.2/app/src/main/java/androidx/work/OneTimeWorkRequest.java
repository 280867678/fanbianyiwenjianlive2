package androidx.work;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.work.WorkRequest;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: androidx.work.g */
/* loaded from: classes.dex */
public final class OneTimeWorkRequest extends WorkRequest {
    @NonNull
    /* renamed from: a */
    public static OneTimeWorkRequest m30892a(@NonNull Class<? extends ListenableWorker> cls) {
        return new C1118a(cls).m30477e();
    }

    @NonNull
    /* renamed from: a */
    public static List<OneTimeWorkRequest> m30891a(@NonNull List<Class<? extends ListenableWorker>> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Class<? extends ListenableWorker> cls : list) {
            arrayList.add(new C1118a(cls).m30477e());
        }
        return arrayList;
    }

    OneTimeWorkRequest(C1118a aVar) {
        super(aVar.f8546b, aVar.f8547c, aVar.f8548d);
    }

    /* compiled from: OneTimeWorkRequest.java */
    /* renamed from: androidx.work.g$a */
    /* loaded from: classes.dex */
    public static final class C1118a extends WorkRequest.AbstractC1215a<C1118a, OneTimeWorkRequest> {
        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: b */
        public C1118a mo30481c() {
            return this;
        }

        public C1118a(@NonNull Class<? extends ListenableWorker> cls) {
            super(cls);
            this.f8547c.f8175e = OverwritingInputMerger.class.getName();
        }

        @NonNull
        /* renamed from: a */
        public C1118a m30889a(long j, @NonNull TimeUnit timeUnit) {
            this.f8547c.f8178h = timeUnit.toMillis(j);
            return this;
        }

        @NonNull
        @RequiresApi(26)
        /* renamed from: a */
        public C1118a m30887a(@NonNull Duration duration) {
            this.f8547c.f8178h = duration.toMillis();
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1118a m30888a(@NonNull Class<? extends InputMerger> cls) {
            this.f8547c.f8175e = cls.getName();
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public OneTimeWorkRequest mo30479d() {
            if (!this.f8545a || Build.VERSION.SDK_INT < 23 || !this.f8547c.f8181k.m30964c()) {
                return new OneTimeWorkRequest(this);
            }
            throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
        }
    }
}
