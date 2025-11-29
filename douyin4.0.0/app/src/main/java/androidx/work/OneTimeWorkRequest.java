package androidx.work;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.work.WorkRequest;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.work.k */
/* loaded from: classes.dex */
public final class OneTimeWorkRequest extends WorkRequest {
    @NonNull
    /* renamed from: a */
    public static OneTimeWorkRequest m34411a(@NonNull Class<? extends ListenableWorker> cls) {
        return new C1412a(cls).m34334e();
    }

    @NonNull
    /* renamed from: a */
    public static List<OneTimeWorkRequest> m34410a(@NonNull List<Class<? extends ListenableWorker>> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Class<? extends ListenableWorker> cls : list) {
            arrayList.add(new C1412a(cls).m34334e());
        }
        return arrayList;
    }

    OneTimeWorkRequest(C1412a aVar) {
        super(aVar.f10069b, aVar.f10070c, aVar.f10071d);
    }

    /* compiled from: OneTimeWorkRequest.java */
    /* renamed from: androidx.work.k$a */
    /* loaded from: classes.dex */
    public static final class C1412a extends WorkRequest.AbstractC1420a<C1412a, OneTimeWorkRequest> {
        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: b */
        public C1412a mo34338c() {
            return this;
        }

        public C1412a(@NonNull Class<? extends ListenableWorker> cls) {
            super(cls);
            this.f10070c.f9590e = OverwritingInputMerger.class.getName();
        }

        @NonNull
        /* renamed from: a */
        public C1412a m34408a(@NonNull Class<? extends InputMerger> cls) {
            this.f10070c.f9590e = cls.getName();
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @NonNull
        /* renamed from: a */
        public OneTimeWorkRequest mo34336d() {
            if (this.f10068a && Build.VERSION.SDK_INT >= 23 && this.f10070c.f9596k.m34936c()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            } else if (!this.f10070c.f9603r || Build.VERSION.SDK_INT < 23 || !this.f10070c.f9596k.m34936c()) {
                return new OneTimeWorkRequest(this);
            } else {
                throw new IllegalArgumentException("Cannot run in foreground with an idle mode constraint");
            }
        }
    }
}
