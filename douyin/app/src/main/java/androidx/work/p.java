package androidx.work;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import c.c.b.a.a.a;
import java.util.Collections;
import java.util.List;

/* compiled from: WorkContinuation.java */
/* loaded from: classes.dex */
public abstract class p {
    @NonNull
    public static p c(@NonNull List<p> list) {
        return list.get(0).a(list);
    }

    @NonNull
    public abstract l a();

    @NonNull
    public final p a(@NonNull k kVar) {
        return b(Collections.singletonList(kVar));
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected abstract p a(@NonNull List<p> list);

    @NonNull
    public abstract p b(@NonNull List<k> list);

    @NonNull
    public abstract a<List<WorkInfo>> b();

    @NonNull
    public abstract LiveData<List<WorkInfo>> c();
}
