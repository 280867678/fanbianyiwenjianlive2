package androidx.work.impl.utils.p069b;

import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.SerialExecutor;
import java.util.concurrent.Executor;

/* compiled from: TaskExecutor.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.b.a */
/* loaded from: classes.dex */
public interface AbstractC1391a {
    /* renamed from: a */
    Executor mo34481a();

    /* renamed from: a */
    void mo34480a(Runnable runnable);

    /* renamed from: b */
    SerialExecutor mo34479b();

    /* renamed from: b */
    void mo34478b(Runnable runnable);
}
