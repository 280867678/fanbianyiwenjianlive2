package androidx.work.impl.utils.t;

import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.i;
import java.util.concurrent.Executor;

/* compiled from: TaskExecutor.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public interface a {
    Executor a();

    void a(Runnable runnable);

    i b();

    void b(Runnable runnable);
}
