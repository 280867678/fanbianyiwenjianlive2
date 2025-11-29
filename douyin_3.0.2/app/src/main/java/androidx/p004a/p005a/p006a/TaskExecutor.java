package androidx.p004a.p005a.p006a;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.a.a.a.c */
/* loaded from: classes.dex */
public abstract class TaskExecutor {
    /* renamed from: a */
    public abstract void mo38939a(@NonNull Runnable runnable);

    /* renamed from: b */
    public abstract void mo38938b(@NonNull Runnable runnable);

    /* renamed from: d */
    public abstract boolean mo38936d();

    /* renamed from: c */
    public void m38937c(@NonNull Runnable runnable) {
        if (mo38936d()) {
            runnable.run();
        } else {
            mo38938b(runnable);
        }
    }
}
