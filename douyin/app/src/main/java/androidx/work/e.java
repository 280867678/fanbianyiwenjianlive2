package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: DelegatingWorkerFactory.java */
/* loaded from: classes.dex */
public class e extends t {

    /* renamed from: c  reason: collision with root package name */
    private static final String f2188c = j.a("DelegatingWkrFctry");

    /* renamed from: b  reason: collision with root package name */
    private final List<t> f2189b = new CopyOnWriteArrayList();

    public final void a(@NonNull t tVar) {
        this.f2189b.add(tVar);
    }

    @NonNull
    @VisibleForTesting
    List<t> b() {
        return this.f2189b;
    }

    @Override // androidx.work.t
    @Nullable
    public final ListenableWorker a(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters) {
        for (t tVar : this.f2189b) {
            try {
                ListenableWorker a2 = tVar.a(context, str, workerParameters);
                if (a2 != null) {
                    return a2;
                }
            } catch (Throwable th) {
                j.a().b(f2188c, String.format("Unable to instantiate a ListenableWorker (%s)", str), th);
                throw th;
            }
        }
        return null;
    }
}
