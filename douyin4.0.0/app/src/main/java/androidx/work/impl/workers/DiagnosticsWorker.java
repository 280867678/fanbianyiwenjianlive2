package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.p066b.SystemIdInfo;
import androidx.work.impl.p066b.SystemIdInfoDao;
import androidx.work.impl.p066b.WorkNameDao;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.p066b.WorkSpecDao;
import androidx.work.impl.p066b.WorkTagDao;
import java.util.List;
import java.util.concurrent.TimeUnit;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class DiagnosticsWorker extends Worker {

    /* renamed from: b */
    private static final String f10045b = Logger.m34417a("DiagnosticsWrkr");

    public DiagnosticsWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    @NonNull
    /* renamed from: s */
    public ListenableWorker.AbstractC1286a mo6042s() {
        WorkDatabase h = WorkManagerImpl.m34569b(m35006a()).m34562h();
        WorkSpecDao d = h.mo34846d();
        WorkNameDao h2 = h.mo34838h();
        WorkTagDao f = h.mo34842f();
        SystemIdInfoDao g = h.mo34840g();
        List<WorkSpec> a = d.mo34740a(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List<WorkSpec> f2 = d.mo34717f();
        List<WorkSpec> d2 = d.mo34721d();
        if (a != null && !a.isEmpty()) {
            Logger.m34419a().mo34414c(f10045b, "Recently completed work:\n\n", new Throwable[0]);
            Logger.m34419a().mo34414c(f10045b, m34421a(h2, f, g, a), new Throwable[0]);
        }
        if (f2 != null && !f2.isEmpty()) {
            Logger.m34419a().mo34414c(f10045b, "Running work:\n\n", new Throwable[0]);
            Logger.m34419a().mo34414c(f10045b, m34421a(h2, f, g, f2), new Throwable[0]);
        }
        if (d2 != null && !d2.isEmpty()) {
            Logger.m34419a().mo34414c(f10045b, "Enqueued work:\n\n", new Throwable[0]);
            Logger.m34419a().mo34414c(f10045b, m34421a(h2, f, g, d2), new Throwable[0]);
        }
        return ListenableWorker.AbstractC1286a.m34990a();
    }

    @NonNull
    /* renamed from: a */
    private static String m34421a(@NonNull WorkNameDao mVar, @NonNull WorkTagDao vVar, @NonNull SystemIdInfoDao jVar, @NonNull List<WorkSpec> list) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", Build.VERSION.SDK_INT >= 23 ? "Job Id" : "Alarm Id"));
        for (WorkSpec rVar : list) {
            Integer num = null;
            SystemIdInfo a = jVar.mo34764a(rVar.f9587b);
            if (a != null) {
                num = Integer.valueOf(a.f9564b);
            }
            sb.append(m34420a(rVar, TextUtils.join(",", mVar.mo34759b(rVar.f9587b)), num, TextUtils.join(",", vVar.mo34700b(rVar.f9587b))));
        }
        return sb.toString();
    }

    @NonNull
    /* renamed from: a */
    private static String m34420a(@NonNull WorkSpec rVar, @Nullable String str, @Nullable Integer num, @NonNull String str2) {
        return String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", rVar.f9587b, rVar.f9589d, num, rVar.f9588c.name(), str, str2);
    }
}
