package androidx.work;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;

/* compiled from: RunnableScheduler.java */
/* loaded from: classes.dex */
public interface o {
    void a(@IntRange(from = 0) long j, @NonNull Runnable runnable);

    void a(@NonNull Runnable runnable);
}
