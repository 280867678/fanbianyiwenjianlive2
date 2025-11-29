package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.Processor;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.p066b.WorkSpecDao;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.l */
/* loaded from: classes.dex */
public class StopWorkRunnable implements Runnable {

    /* renamed from: a */
    private static final String f10003a = Logger.m34417a("StopWorkRunnable");

    /* renamed from: b */
    private final WorkManagerImpl f10004b;

    /* renamed from: c */
    private final String f10005c;

    /* renamed from: d */
    private final boolean f10006d;

    public StopWorkRunnable(@NonNull WorkManagerImpl jVar, @NonNull String str, boolean z) {
        this.f10004b = jVar;
        this.f10005c = str;
        this.f10006d = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        WorkDatabase h = this.f10004b.m34562h();
        Processor k = this.f10004b.m34557k();
        WorkSpecDao d = h.mo34846d();
        h.beginTransaction();
        try {
            boolean h2 = k.m34620h(this.f10005c);
            if (this.f10006d) {
                z = this.f10004b.m34557k().m34625b(this.f10005c);
            } else {
                if (!h2 && d.mo34716f(this.f10005c) == WorkInfo.State.RUNNING) {
                    d.mo34738a(WorkInfo.State.ENQUEUED, this.f10005c);
                }
                z = this.f10004b.m34557k().m34624c(this.f10005c);
            }
            Logger.m34419a().mo34415b(f10003a, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.f10005c, Boolean.valueOf(z)), new Throwable[0]);
            h.setTransactionSuccessful();
        } finally {
            h.endTransaction();
        }
    }
}
