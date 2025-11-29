package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.WorkInfo;
import androidx.work.WorkQuery;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.utils.p068a.SettableFuture;
import com.google.p177a.p178a.p179a.ListenableFuture;
import java.util.List;
import java.util.UUID;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.k */
/* loaded from: classes.dex */
public abstract class StatusRunnable<T> implements Runnable {

    /* renamed from: a */
    private final SettableFuture<T> f9992a = SettableFuture.m34490e();

    @WorkerThread
    /* renamed from: a */
    abstract T mo34444a();

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f9992a.mo34492a((SettableFuture<T>) mo34444a());
        } catch (Throwable th) {
            this.f9992a.mo34491a(th);
        }
    }

    @NonNull
    /* renamed from: b */
    public ListenableFuture<T> m34450b() {
        return this.f9992a;
    }

    @NonNull
    /* renamed from: a */
    public static StatusRunnable<List<WorkInfo>> m34452a(@NonNull final WorkManagerImpl jVar, @NonNull final List<String> list) {
        return new StatusRunnable<List<WorkInfo>>() { // from class: androidx.work.impl.utils.k.1
            /* renamed from: c */
            public List<WorkInfo> mo34444a() {
                return WorkSpec.f9585s.mo34461a(WorkManagerImpl.this.m34562h().mo34846d().mo34725b(list));
            }
        };
    }

    @NonNull
    /* renamed from: a */
    public static StatusRunnable<WorkInfo> m34451a(@NonNull final WorkManagerImpl jVar, @NonNull final UUID uuid) {
        return new StatusRunnable<WorkInfo>() { // from class: androidx.work.impl.utils.k.2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: c */
            public WorkInfo mo34444a() {
                WorkSpec.C1326b g = WorkManagerImpl.this.m34562h().mo34846d().mo34714g(uuid.toString());
                if (g != null) {
                    return g.m34743a();
                }
                return null;
            }
        };
    }

    @NonNull
    /* renamed from: a */
    public static StatusRunnable<List<WorkInfo>> m34453a(@NonNull final WorkManagerImpl jVar, @NonNull final String str) {
        return new StatusRunnable<List<WorkInfo>>() { // from class: androidx.work.impl.utils.k.3
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: c */
            public List<WorkInfo> mo34444a() {
                return WorkSpec.f9585s.mo34461a(WorkManagerImpl.this.m34562h().mo34846d().mo34713h(str));
            }
        };
    }

    @NonNull
    /* renamed from: b */
    public static StatusRunnable<List<WorkInfo>> m34449b(@NonNull final WorkManagerImpl jVar, @NonNull final String str) {
        return new StatusRunnable<List<WorkInfo>>() { // from class: androidx.work.impl.utils.k.4
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: c */
            public List<WorkInfo> mo34444a() {
                return WorkSpec.f9585s.mo34461a(WorkManagerImpl.this.m34562h().mo34846d().mo34711j(str));
            }
        };
    }

    @NonNull
    /* renamed from: a */
    public static StatusRunnable<List<WorkInfo>> m34454a(@NonNull final WorkManagerImpl jVar, @NonNull final WorkQuery sVar) {
        return new StatusRunnable<List<WorkInfo>>() { // from class: androidx.work.impl.utils.k.5
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: c */
            public List<WorkInfo> mo34444a() {
                return WorkSpec.f9585s.mo34461a(WorkManagerImpl.this.m34562h().mo34833k().mo34772a(RawQueries.m34459a(sVar)));
            }
        };
    }
}
