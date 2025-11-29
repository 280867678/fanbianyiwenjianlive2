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
import androidx.work.impl.p064b.WorkSpec;

@RequiresApi(api = 23)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.systemjob.a */
/* loaded from: classes.dex */
class SystemJobInfoConverter {

    /* renamed from: a */
    static final String f8326a = "EXTRA_WORK_SPEC_ID";

    /* renamed from: b */
    static final String f8327b = "EXTRA_IS_PERIODIC";

    /* renamed from: c */
    private static final String f8328c = Logger.m30898a("SystemJobInfoConverter");

    /* renamed from: d */
    private final ComponentName f8329d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting(otherwise = 3)
    public SystemJobInfoConverter(@NonNull Context context) {
        this.f8329d = new ComponentName(context.getApplicationContext(), SystemJobService.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public JobInfo m30696a(WorkSpec jVar, int i) {
        Constraints bVar = jVar.f8181k;
        int a = m30698a(bVar.m30972a());
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(f8326a, jVar.f8172b);
        persistableBundle.putBoolean(f8327b, jVar.m30802a());
        JobInfo.Builder extras = new JobInfo.Builder(i, this.f8329d).setRequiredNetworkType(a).setRequiresCharging(bVar.m30967b()).setRequiresDeviceIdle(bVar.m30964c()).setExtras(persistableBundle);
        if (!bVar.m30964c()) {
            extras.setBackoffCriteria(jVar.f8184n, jVar.f8183m == BackoffPolicy.LINEAR ? 0 : 1);
        }
        if (!jVar.m30802a()) {
            extras.setMinimumLatency(jVar.f8178h);
        } else if (Build.VERSION.SDK_INT >= 24) {
            extras.setPeriodic(jVar.f8179i, jVar.f8180j);
        } else {
            Logger.m30900a().mo30896b(f8328c, "Flex duration is currently not supported before API 24. Ignoring.", new Throwable[0]);
            extras.setPeriodic(jVar.f8179i);
        }
        if (Build.VERSION.SDK_INT >= 24 && bVar.m30956i()) {
            for (ContentUriTriggers.C1115a aVar : bVar.m30957h().m30944a()) {
                extras.addTriggerContentUri(m30697a(aVar));
            }
            extras.setTriggerContentUpdateDelay(bVar.m30959f());
            extras.setTriggerContentMaxDelay(bVar.m30958g());
        }
        extras.setPersisted(false);
        if (Build.VERSION.SDK_INT >= 26) {
            extras.setRequiresBatteryNotLow(bVar.m30962d());
            extras.setRequiresStorageNotLow(bVar.m30960e());
        }
        return extras.build();
    }

    @RequiresApi(24)
    /* renamed from: a */
    private static JobInfo.TriggerContentUri m30697a(ContentUriTriggers.C1115a aVar) {
        return new JobInfo.TriggerContentUri(aVar.m30941a(), aVar.m30940b() ? 1 : 0);
    }

    /* renamed from: a */
    static int m30698a(NetworkType networkType) {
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
        Logger.m30900a().mo30896b(f8328c, String.format("API version too low. Cannot convert network type value %s", networkType), new Throwable[0]);
        return 1;
    }
}
