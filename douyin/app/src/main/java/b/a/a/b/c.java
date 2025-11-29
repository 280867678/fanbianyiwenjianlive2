package b.a.a.b;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* compiled from: TaskExecutor.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public abstract class c {
    public abstract void a(@NonNull Runnable runnable);

    public abstract boolean a();

    public void b(@NonNull Runnable runnable) {
        if (a()) {
            runnable.run();
        } else {
            c(runnable);
        }
    }

    public abstract void c(@NonNull Runnable runnable);
}
