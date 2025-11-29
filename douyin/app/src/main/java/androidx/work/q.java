package androidx.work;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.work.impl.j;
import c.c.b.a.a.a;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* compiled from: WorkManager.java */
@SuppressLint({"AddedAbstractMethod"})
/* loaded from: classes.dex */
public abstract class q {
    @NonNull
    public static q a(@NonNull Context context) {
        return j.a(context);
    }

    @NonNull
    @Deprecated
    public static q e() {
        j e = j.e();
        if (e != null) {
            return e;
        }
        throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
    }

    @NonNull
    public abstract l a();

    @NonNull
    public abstract l a(@NonNull String str);

    @NonNull
    public abstract l a(@NonNull String str, @NonNull ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, @NonNull m mVar);

    @NonNull
    public abstract l a(@NonNull UUID uuid);

    @NonNull
    public abstract p a(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<k> list);

    @NonNull
    public abstract p a(@NonNull List<k> list);

    @NonNull
    public abstract a<List<WorkInfo>> a(@NonNull WorkQuery rVar);

    @NonNull
    public abstract PendingIntent b(@NonNull UUID uuid);

    @NonNull
    public abstract LiveData<List<WorkInfo>> b(@NonNull WorkQuery rVar);

    @NonNull
    public abstract l b(@NonNull String str);

    @NonNull
    public l b(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull k kVar) {
        return b(str, existingWorkPolicy, Collections.singletonList(kVar));
    }

    @NonNull
    public abstract l b(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<k> list);

    @NonNull
    public abstract l b(@NonNull List<? extends s> list);

    @NonNull
    public abstract a<Long> b();

    @NonNull
    public abstract LiveData<Long> c();

    @NonNull
    public abstract a<List<WorkInfo>> c(@NonNull String str);

    @NonNull
    public abstract a<WorkInfo> c(@NonNull UUID uuid);

    @NonNull
    public abstract LiveData<List<WorkInfo>> d(@NonNull String str);

    @NonNull
    public abstract LiveData<WorkInfo> d(@NonNull UUID uuid);

    @NonNull
    public abstract l d();

    @NonNull
    public abstract a<List<WorkInfo>> e(@NonNull String str);

    @NonNull
    public abstract LiveData<List<WorkInfo>> f(@NonNull String str);

    public static void a(@NonNull Context context, @NonNull a aVar) {
        j.a(context, aVar);
    }

    @NonNull
    public final l a(@NonNull s sVar) {
        return b(Collections.singletonList(sVar));
    }

    @NonNull
    public final p a(@NonNull k kVar) {
        return a(Collections.singletonList(kVar));
    }

    @NonNull
    public final p a(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull k kVar) {
        return a(str, existingWorkPolicy, Collections.singletonList(kVar));
    }
}
