package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* renamed from: androidx.work.u */
/* loaded from: classes.dex */
public abstract class WorkerFactory {

    /* renamed from: a */
    private static final String f10073a = Logger.m34417a("WorkerFactory");

    @Nullable
    /* renamed from: a */
    public abstract ListenableWorker mo34331a(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters);

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public final ListenableWorker m34332b(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters) {
        ListenableWorker listenableWorker;
        ListenableWorker a = mo34331a(context, str, workerParameters);
        if (a == null) {
            Class cls = null;
            try {
                cls = Class.forName(str).asSubclass(ListenableWorker.class);
            } catch (Throwable th) {
                Logger a2 = Logger.m34419a();
                String str2 = f10073a;
                a2.mo34412e(str2, "Invalid class: " + str, th);
            }
            if (cls != null) {
                try {
                    listenableWorker = (ListenableWorker) cls.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                } catch (Throwable th2) {
                    Logger a3 = Logger.m34419a();
                    String str3 = f10073a;
                    a3.mo34412e(str3, "Could not instantiate " + str, th2);
                }
                if (listenableWorker != null || !listenableWorker.m34994m()) {
                    return listenableWorker;
                }
                throw new IllegalStateException(String.format("WorkerFactory (%s) returned an instance of a ListenableWorker (%s) which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.", getClass().getName(), str));
            }
        }
        listenableWorker = a;
        if (listenableWorker != null) {
        }
        return listenableWorker;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public static WorkerFactory m34333b() {
        return new WorkerFactory() { // from class: androidx.work.u.1
            @Override // androidx.work.WorkerFactory
            @Nullable
            /* renamed from: a */
            public ListenableWorker mo34331a(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters) {
                return null;
            }
        };
    }
}
