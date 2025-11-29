package androidx.work.impl.utils;

import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.p064b.WorkSpecDao;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.j */
/* loaded from: classes.dex */
public class StopWorkRunnable implements Runnable {

    /* renamed from: a */
    private static final String f8524a = Logger.m30898a("StopWorkRunnable");

    /* renamed from: b */
    private WorkManagerImpl f8525b;

    /* renamed from: c */
    private String f8526c;

    public StopWorkRunnable(WorkManagerImpl hVar, String str) {
        this.f8525b = hVar;
        this.f8526c = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        WorkDatabase h = this.f8525b.m30654h();
        WorkSpecDao d = h.mo30872d();
        h.beginTransaction();
        try {
            if (d.mo30770f(this.f8526c) == WorkInfo.State.RUNNING) {
                d.mo30790a(WorkInfo.State.ENQUEUED, this.f8526c);
            }
            Logger.m30900a().mo30896b(f8524a, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.f8526c, Boolean.valueOf(this.f8525b.m30650k().m30686b(this.f8526c))), new Throwable[0]);
            h.setTransactionSuccessful();
        } finally {
            h.endTransaction();
        }
    }
}
