package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.work.impl.WorkManagerImpl;
import com.google.p157a.p158a.p159a.ListenableFuture;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* renamed from: androidx.work.k */
/* loaded from: classes.dex */
public abstract class WorkManager {
    @NonNull
    /* renamed from: a */
    public abstract Operation mo30514a(@NonNull String str);

    @NonNull
    /* renamed from: a */
    public abstract Operation mo30513a(@NonNull String str, @NonNull ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, @NonNull PeriodicWorkRequest iVar);

    @NonNull
    /* renamed from: a */
    public abstract Operation mo30510a(@NonNull List<? extends WorkRequest> list);

    @NonNull
    /* renamed from: a */
    public abstract Operation mo30509a(@NonNull UUID uuid);

    @NonNull
    /* renamed from: a */
    public abstract WorkContinuation mo30511a(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<OneTimeWorkRequest> list);

    @NonNull
    /* renamed from: b */
    public abstract LiveData<WorkInfo> mo30503b(@NonNull UUID uuid);

    @NonNull
    /* renamed from: b */
    public abstract Operation mo30508b();

    @NonNull
    /* renamed from: b */
    public abstract Operation mo30507b(@NonNull String str);

    @NonNull
    /* renamed from: b */
    public abstract Operation mo30505b(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<OneTimeWorkRequest> list);

    @NonNull
    /* renamed from: b */
    public abstract WorkContinuation mo30504b(@NonNull List<OneTimeWorkRequest> list);

    @NonNull
    /* renamed from: c */
    public abstract LiveData<List<WorkInfo>> mo30501c(@NonNull String str);

    @NonNull
    /* renamed from: c */
    public abstract Operation mo30502c();

    @NonNull
    /* renamed from: c */
    public abstract ListenableFuture<WorkInfo> mo30500c(@NonNull UUID uuid);

    @NonNull
    /* renamed from: d */
    public abstract LiveData<Long> mo30499d();

    @NonNull
    /* renamed from: d */
    public abstract ListenableFuture<List<WorkInfo>> mo30498d(@NonNull String str);

    @NonNull
    /* renamed from: e */
    public abstract LiveData<List<WorkInfo>> mo30496e(@NonNull String str);

    @NonNull
    /* renamed from: e */
    public abstract ListenableFuture<Long> mo30497e();

    @NonNull
    /* renamed from: f */
    public abstract ListenableFuture<List<WorkInfo>> mo30495f(@NonNull String str);

    @NonNull
    /* renamed from: a */
    public static WorkManager m30518a() {
        WorkManagerImpl f = WorkManagerImpl.m30657f();
        if (f != null) {
            return f;
        }
        throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
    }

    /* renamed from: a */
    public static void m30517a(@NonNull Context context, @NonNull Configuration aVar) {
        WorkManagerImpl.m30660b(context, aVar);
    }

    @NonNull
    /* renamed from: a */
    public final Operation m30515a(@NonNull WorkRequest lVar) {
        return mo30510a(Collections.singletonList(lVar));
    }

    @NonNull
    /* renamed from: a */
    public final WorkContinuation m30516a(@NonNull OneTimeWorkRequest gVar) {
        return mo30504b(Collections.singletonList(gVar));
    }

    @NonNull
    /* renamed from: a */
    public final WorkContinuation m30512a(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull OneTimeWorkRequest gVar) {
        return mo30511a(str, existingWorkPolicy, Collections.singletonList(gVar));
    }

    @NonNull
    /* renamed from: b */
    public Operation m30506b(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull OneTimeWorkRequest gVar) {
        return mo30505b(str, existingWorkPolicy, Collections.singletonList(gVar));
    }
}
