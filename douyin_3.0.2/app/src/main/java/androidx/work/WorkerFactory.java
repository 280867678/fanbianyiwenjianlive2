package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* renamed from: androidx.work.m */
/* loaded from: classes.dex */
public abstract class WorkerFactory {

    /* renamed from: a */
    private static final String f8549a = Logger.m30898a("WorkerFactory");

    @Nullable
    /* renamed from: a */
    public abstract ListenableWorker mo30474a(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters);

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public final ListenableWorker m30475b(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters) {
        ListenableWorker a = mo30474a(context, str, workerParameters);
        if (a != null) {
            return a;
        }
        try {
            try {
                return (ListenableWorker) Class.forName(str).asSubclass(ListenableWorker.class).getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            } catch (Exception e) {
                Logger a2 = Logger.m30900a();
                String str2 = f8549a;
                a2.mo30893e(str2, "Could not instantiate " + str, e);
                return null;
            }
        } catch (ClassNotFoundException unused) {
            Logger a3 = Logger.m30900a();
            String str3 = f8549a;
            a3.mo30893e(str3, "Class not found: " + str, new Throwable[0]);
            return null;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static WorkerFactory m30476a() {
        return new WorkerFactory() { // from class: androidx.work.m.1
            @Override // androidx.work.WorkerFactory
            @Nullable
            /* renamed from: a */
            public ListenableWorker mo30474a(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters) {
                return null;
            }
        };
    }
}
