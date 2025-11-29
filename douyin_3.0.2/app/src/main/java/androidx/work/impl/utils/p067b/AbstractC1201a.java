package androidx.work.impl.utils.p067b;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;

/* compiled from: TaskExecutor.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.b.a */
/* loaded from: classes.dex */
public interface AbstractC1201a {
    /* renamed from: a */
    Executor mo30570a();

    /* renamed from: a */
    void mo30569a(Runnable runnable);

    @NonNull
    /* renamed from: b */
    Thread mo30568b();

    /* renamed from: b */
    void mo30567b(Runnable runnable);

    /* renamed from: c */
    Executor mo30566c();
}
