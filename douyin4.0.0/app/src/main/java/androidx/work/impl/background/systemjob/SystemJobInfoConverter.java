package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.ContentUriTriggers;
import androidx.work.Logger;
import androidx.work.NetworkType;
import androidx.work.impl.p066b.WorkSpec;

@RequiresApi(api = 23)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.systemjob.a */
/* loaded from: classes.dex */
class SystemJobInfoConverter {

    /* renamed from: a */
    static final String f9745a = "EXTRA_WORK_SPEC_ID";

    /* renamed from: b */
    static final String f9746b = "EXTRA_IS_PERIODIC";

    /* renamed from: c */
    private static final String f9747c = Logger.m34417a("SystemJobInfoConverter");

    /* renamed from: d */
    private final ComponentName f9748d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting(otherwise = 3)
    public SystemJobInfoConverter(@NonNull Context context) {
        this.f9748d = new ComponentName(context.getApplicationContext(), SystemJobService.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public JobInfo m34641a(WorkSpec rVar, int i) {
        Constraints bVar = rVar.f9596k;
        int a = m34643a(bVar.m34944a());
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(f9745a, rVar.f9587b);
        persistableBundle.putBoolean(f9746b, rVar.m34751a());
        JobInfo.Builder extras = new JobInfo.Builder(i, this.f9748d).setRequiredNetworkType(a).setRequiresCharging(bVar.m34939b()).setRequiresDeviceIdle(bVar.m34936c()).setExtras(persistableBundle);
        if (!bVar.m34936c()) {
            extras.setBackoffCriteria(rVar.f9599n, rVar.f9598m == BackoffPolicy.LINEAR ? 0 : 1);
        }
        long max = Math.max(rVar.m34746c() - System.currentTimeMillis(), 0L);
        if (Build.VERSION.SDK_INT <= 28) {
            extras.setMinimumLatency(max);
        } else if (max > 0) {
            extras.setMinimumLatency(max);
        } else {
            extras.setImportantWhileForeground(true);
        }
        if (Build.VERSION.SDK_INT >= 24 && bVar.m34928i()) {
            for (ContentUriTriggers.C1299a aVar : bVar.m34929h().m34916a()) {
                extras.addTriggerContentUri(m34642a(aVar));
            }
            extras.setTriggerContentUpdateDelay(bVar.m34931f());
            extras.setTriggerContentMaxDelay(bVar.m34930g());
        }
        extras.setPersisted(false);
        if (Build.VERSION.SDK_INT >= 26) {
            extras.setRequiresBatteryNotLow(bVar.m34934d());
            extras.setRequiresStorageNotLow(bVar.m34932e());
        }
        return extras.build();
    }

    @RequiresApi(24)
    /* renamed from: a */
    private static JobInfo.TriggerContentUri m34642a(ContentUriTriggers.C1299a aVar) {
        return new JobInfo.TriggerContentUri(aVar.m34913a(), aVar.m34912b() ? 1 : 0);
    }

    /* renamed from: a */
    static int m34643a(NetworkType networkType) {
        switch (networkType) {
            case NOT_REQUIRED:
                return 0;
            case CONNECTED:
                return 1;
            case UNMETERED:
                return 2;
            case NOT_ROAMING:
                if (Build.VERSION.SDK_INT >= 24) {
                    return 3;
                }
                break;
            case METERED:
                if (Build.VERSION.SDK_INT >= 26) {
                    return 4;
                }
                break;
        }
        Logger.m34419a().mo34415b(f9747c, String.format("API version too low. Cannot convert network type value %s", networkType), new Throwable[0]);
        return 1;
    }
}
