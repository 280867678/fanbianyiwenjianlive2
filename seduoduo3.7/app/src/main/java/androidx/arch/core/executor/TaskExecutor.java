package androidx.arch.core.executor;

import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public abstract class TaskExecutor {
    /* renamed from: a */
    public abstract void mo41562a(@NonNull Runnable runnable);

    /* renamed from: a */
    public abstract boolean mo41563a();

    /* renamed from: b */
    public void m41561b(@NonNull Runnable runnable) {
        if (mo41563a()) {
            runnable.run();
        } else {
            mo41560c(runnable);
        }
    }

    /* renamed from: c */
    public abstract void mo41560c(@NonNull Runnable runnable);
}
