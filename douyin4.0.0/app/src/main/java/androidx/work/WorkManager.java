package androidx.work;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.work.impl.WorkManagerImpl;
import com.google.p177a.p178a.p179a.ListenableFuture;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@SuppressLint({"AddedAbstractMethod"})
/* renamed from: androidx.work.q */
/* loaded from: classes.dex */
public abstract class WorkManager {
    @NonNull
    /* renamed from: a */
    public abstract LiveData<List<WorkInfo>> mo34387a(@NonNull WorkQuery sVar);

    @NonNull
    /* renamed from: a */
    public abstract Operation mo34385a(@NonNull String str);

    @NonNull
    /* renamed from: a */
    public abstract Operation mo34384a(@NonNull String str, @NonNull ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, @NonNull PeriodicWorkRequest mVar);

    @NonNull
    /* renamed from: a */
    public abstract Operation mo34381a(@NonNull List<? extends WorkRequest> list);

    @NonNull
    /* renamed from: a */
    public abstract Operation mo34380a(@NonNull UUID uuid);

    @NonNull
    /* renamed from: a */
    public abstract WorkContinuation mo34382a(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<OneTimeWorkRequest> list);

    @NonNull
    /* renamed from: b */
    public abstract PendingIntent mo34373b(@NonNull UUID uuid);

    @NonNull
    /* renamed from: b */
    public abstract Operation mo34379b();

    @NonNull
    /* renamed from: b */
    public abstract Operation mo34377b(@NonNull String str);

    @NonNull
    /* renamed from: b */
    public abstract Operation mo34375b(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<OneTimeWorkRequest> list);

    @NonNull
    /* renamed from: b */
    public abstract WorkContinuation mo34374b(@NonNull List<OneTimeWorkRequest> list);

    @NonNull
    /* renamed from: b */
    public abstract ListenableFuture<List<WorkInfo>> mo34378b(@NonNull WorkQuery sVar);

    @NonNull
    /* renamed from: c */
    public abstract LiveData<List<WorkInfo>> mo34371c(@NonNull String str);

    @NonNull
    /* renamed from: c */
    public abstract LiveData<WorkInfo> mo34370c(@NonNull UUID uuid);

    @NonNull
    /* renamed from: c */
    public abstract Operation mo34372c();

    @NonNull
    /* renamed from: d */
    public abstract LiveData<Long> mo34369d();

    @NonNull
    /* renamed from: d */
    public abstract ListenableFuture<List<WorkInfo>> mo34368d(@NonNull String str);

    @NonNull
    /* renamed from: d */
    public abstract ListenableFuture<WorkInfo> mo34367d(@NonNull UUID uuid);

    @NonNull
    /* renamed from: e */
    public abstract LiveData<List<WorkInfo>> mo34365e(@NonNull String str);

    @NonNull
    /* renamed from: e */
    public abstract ListenableFuture<Long> mo34366e();

    @NonNull
    /* renamed from: f */
    public abstract ListenableFuture<List<WorkInfo>> mo34364f(@NonNull String str);

    @NonNull
    @Deprecated
    /* renamed from: a */
    public static WorkManager m34391a() {
        WorkManagerImpl f = WorkManagerImpl.m34565f();
        if (f != null) {
            return f;
        }
        throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
    }

    @NonNull
    /* renamed from: a */
    public static WorkManager m34390a(@NonNull Context context) {
        return WorkManagerImpl.m34569b(context);
    }

    /* renamed from: a */
    public static void m34389a(@NonNull Context context, @NonNull Configuration aVar) {
        WorkManagerImpl.m34568b(context, aVar);
    }

    @NonNull
    /* renamed from: a */
    public final Operation m34386a(@NonNull WorkRequest tVar) {
        return mo34381a(Collections.singletonList(tVar));
    }

    @NonNull
    /* renamed from: a */
    public final WorkContinuation m34388a(@NonNull OneTimeWorkRequest kVar) {
        return mo34374b(Collections.singletonList(kVar));
    }

    @NonNull
    /* renamed from: a */
    public final WorkContinuation m34383a(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull OneTimeWorkRequest kVar) {
        return mo34382a(str, existingWorkPolicy, Collections.singletonList(kVar));
    }

    @NonNull
    /* renamed from: b */
    public Operation m34376b(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull OneTimeWorkRequest kVar) {
        return mo34375b(str, existingWorkPolicy, Collections.singletonList(kVar));
    }
}
