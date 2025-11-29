package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: androidx.work.e */
/* loaded from: classes.dex */
public class DelegatingWorkerFactory extends WorkerFactory {

    /* renamed from: a */
    private static final String f9488a = Logger.m34417a("DelegatingWkrFctry");

    /* renamed from: b */
    private final List<WorkerFactory> f9489b = new CopyOnWriteArrayList();

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    List<WorkerFactory> m34867a() {
        return this.f9489b;
    }

    /* renamed from: a */
    public final void m34866a(@NonNull WorkerFactory uVar) {
        this.f9489b.add(uVar);
    }

    @Override // androidx.work.WorkerFactory
    @Nullable
    /* renamed from: a */
    public final ListenableWorker mo34331a(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters) {
        for (WorkerFactory uVar : this.f9489b) {
            try {
                ListenableWorker a = uVar.mo34331a(context, str, workerParameters);
                if (a != null) {
                    return a;
                }
            } catch (Throwable th) {
                Logger.m34419a().mo34412e(f9488a, String.format("Unable to instantiate a ListenableWorker (%s)", str), th);
                throw th;
            }
        }
        return null;
    }
}
