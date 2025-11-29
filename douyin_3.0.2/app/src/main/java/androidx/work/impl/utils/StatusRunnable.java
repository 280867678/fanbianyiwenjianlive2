package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.p064b.WorkSpec;
import androidx.work.impl.utils.p066a.SettableFuture;
import com.google.p157a.p158a.p159a.ListenableFuture;
import java.util.List;
import java.util.UUID;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.i */
/* loaded from: classes.dex */
public abstract class StatusRunnable<T> implements Runnable {

    /* renamed from: a */
    private final SettableFuture<T> f8515a = SettableFuture.m30579e();

    @WorkerThread
    /* renamed from: a */
    abstract T mo30538a();

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f8515a.mo30581a((SettableFuture<T>) mo30538a());
        } catch (Throwable th) {
            this.f8515a.mo30580a(th);
        }
    }

    /* renamed from: b */
    public ListenableFuture<T> m30543b() {
        return this.f8515a;
    }

    /* renamed from: a */
    public static StatusRunnable<List<WorkInfo>> m30545a(@NonNull final WorkManagerImpl hVar, @NonNull final List<String> list) {
        return new StatusRunnable<List<WorkInfo>>() { // from class: androidx.work.impl.utils.i.1
            /* renamed from: c */
            public List<WorkInfo> mo30538a() {
                return WorkSpec.f8170r.mo30645a(WorkManagerImpl.this.m30654h().mo30872d().mo30779b(list));
            }
        };
    }

    /* renamed from: a */
    public static StatusRunnable<WorkInfo> m30544a(@NonNull final WorkManagerImpl hVar, @NonNull final UUID uuid) {
        return new StatusRunnable<WorkInfo>() { // from class: androidx.work.impl.utils.i.2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: c */
            public WorkInfo mo30538a() {
                WorkSpec.C1140b g = WorkManagerImpl.this.m30654h().mo30872d().mo30769g(uuid.toString());
                if (g != null) {
                    return g.m30794a();
                }
                return null;
            }
        };
    }

    /* renamed from: a */
    public static StatusRunnable<List<WorkInfo>> m30546a(@NonNull final WorkManagerImpl hVar, @NonNull final String str) {
        return new StatusRunnable<List<WorkInfo>>() { // from class: androidx.work.impl.utils.i.3
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: c */
            public List<WorkInfo> mo30538a() {
                return WorkSpec.f8170r.mo30645a(WorkManagerImpl.this.m30654h().mo30872d().mo30768h(str));
            }
        };
    }

    /* renamed from: b */
    public static StatusRunnable<List<WorkInfo>> m30542b(@NonNull final WorkManagerImpl hVar, @NonNull final String str) {
        return new StatusRunnable<List<WorkInfo>>() { // from class: androidx.work.impl.utils.i.4
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: c */
            public List<WorkInfo> mo30538a() {
                return WorkSpec.f8170r.mo30645a(WorkManagerImpl.this.m30654h().mo30872d().mo30766j(str));
            }
        };
    }
}
