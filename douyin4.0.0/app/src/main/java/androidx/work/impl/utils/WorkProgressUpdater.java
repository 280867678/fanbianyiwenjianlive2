package androidx.work.impl.utils;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Data;
import androidx.work.Logger;
import androidx.work.ProgressUpdater;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.p066b.WorkProgress;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.utils.p068a.SettableFuture;
import androidx.work.impl.utils.p069b.AbstractC1391a;
import com.google.p177a.p178a.p179a.ListenableFuture;
import java.util.UUID;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.p */
/* loaded from: classes.dex */
public class WorkProgressUpdater implements ProgressUpdater {

    /* renamed from: a */
    static final String f10017a = Logger.m34417a("WorkProgressUpdater");

    /* renamed from: b */
    final WorkDatabase f10018b;

    /* renamed from: c */
    final AbstractC1391a f10019c;

    public WorkProgressUpdater(@NonNull WorkDatabase workDatabase, @NonNull AbstractC1391a aVar) {
        this.f10018b = workDatabase;
        this.f10019c = aVar;
    }

    @Override // androidx.work.ProgressUpdater
    @NonNull
    /* renamed from: a */
    public ListenableFuture<Void> mo34401a(@NonNull Context context, @NonNull final UUID uuid, @NonNull final Data dVar) {
        final SettableFuture e = SettableFuture.m34490e();
        this.f10019c.mo34478b(new Runnable() { // from class: androidx.work.impl.utils.p.1
            @Override // java.lang.Runnable
            public void run() {
                WorkSpec b;
                String uuid2 = uuid.toString();
                Logger.m34419a().mo34415b(WorkProgressUpdater.f10017a, String.format("Updating progress for %s (%s)", uuid, dVar), new Throwable[0]);
                WorkProgressUpdater.this.f10018b.beginTransaction();
                try {
                    b = WorkProgressUpdater.this.f10018b.mo34846d().mo34727b(uuid2);
                } catch (Throwable th) {
                    try {
                        Logger.m34419a().mo34412e(WorkProgressUpdater.f10017a, "Error updating Worker progress", th);
                        e.mo34491a(th);
                    } finally {
                        WorkProgressUpdater.this.f10018b.endTransaction();
                    }
                }
                if (b != null) {
                    if (b.f9588c == WorkInfo.State.RUNNING) {
                        WorkProgressUpdater.this.f10018b.mo34836i().mo34756a(new WorkProgress(uuid2, dVar));
                    } else {
                        Logger.m34419a().mo34413d(WorkProgressUpdater.f10017a, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state.", uuid2), new Throwable[0]);
                    }
                    e.mo34492a((SettableFuture) null);
                    WorkProgressUpdater.this.f10018b.setTransactionSuccessful();
                    return;
                }
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
        });
        return e;
    }
}
