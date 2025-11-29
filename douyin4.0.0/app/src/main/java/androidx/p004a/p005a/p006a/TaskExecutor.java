package androidx.p004a.p005a.p006a;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.a.a.a.c */
/* loaded from: classes.dex */
public abstract class TaskExecutor {
    /* renamed from: a */
    public abstract void mo43872a(@NonNull Runnable runnable);

    /* renamed from: b */
    public abstract void mo43871b(@NonNull Runnable runnable);

    /* renamed from: d */
    public abstract boolean mo43869d();

    /* renamed from: c */
    public void m43870c(@NonNull Runnable runnable) {
        if (mo43869d()) {
            runnable.run();
        } else {
            mo43871b(runnable);
        }
    }
}
