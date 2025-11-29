package androidx.work.impl.utils;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.ForegroundInfo;
import androidx.work.ForegroundUpdater;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import androidx.work.impl.p066b.WorkSpecDao;
import androidx.work.impl.utils.p068a.SettableFuture;
import androidx.work.impl.utils.p069b.AbstractC1391a;
import com.google.p177a.p178a.p179a.ListenableFuture;
import java.util.UUID;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.o */
/* loaded from: classes.dex */
public class WorkForegroundUpdater implements ForegroundUpdater {

    /* renamed from: a */
    final ForegroundProcessor f10009a;

    /* renamed from: b */
    final WorkSpecDao f10010b;

    /* renamed from: c */
    private final AbstractC1391a f10011c;

    public WorkForegroundUpdater(@NonNull WorkDatabase workDatabase, @NonNull ForegroundProcessor aVar, @NonNull AbstractC1391a aVar2) {
        this.f10009a = aVar;
        this.f10011c = aVar2;
        this.f10010b = workDatabase.mo34846d();
    }

    @Override // androidx.work.ForegroundUpdater
    @NonNull
    /* renamed from: a */
    public ListenableFuture<Void> mo34440a(@NonNull final Context context, @NonNull final UUID uuid, @NonNull final ForegroundInfo fVar) {
        final SettableFuture e = SettableFuture.m34490e();
        this.f10011c.mo34478b(new Runnable() { // from class: androidx.work.impl.utils.o.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!e.isCancelled()) {
                        String uuid2 = uuid.toString();
                        WorkInfo.State f = WorkForegroundUpdater.this.f10010b.mo34716f(uuid2);
                        if (f == null || f.isFinished()) {
                            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                        }
                        WorkForegroundUpdater.this.f10009a.mo34610a(uuid2, fVar);
                        context.startService(SystemForegroundDispatcher.m34601b(context, uuid2, fVar));
                    }
                    e.mo34492a((SettableFuture) null);
                } catch (Throwable th) {
                    e.mo34491a(th);
                }
            }
        });
        return e;
    }
}
