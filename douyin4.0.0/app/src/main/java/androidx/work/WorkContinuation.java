package androidx.work;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import com.google.p177a.p178a.p179a.ListenableFuture;
import java.util.Collections;
import java.util.List;

/* renamed from: androidx.work.p */
/* loaded from: classes.dex */
public abstract class WorkContinuation {
    @NonNull
    /* renamed from: a */
    public abstract LiveData<List<WorkInfo>> mo34398a();

    @NonNull
    /* renamed from: a */
    public abstract WorkContinuation mo34396a(@NonNull List<OneTimeWorkRequest> list);

    @NonNull
    /* renamed from: b */
    public abstract ListenableFuture<List<WorkInfo>> mo34395b();

    @NonNull
    /* renamed from: c */
    public abstract Operation mo34393c();

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: c */
    protected abstract WorkContinuation mo34392c(@NonNull List<WorkContinuation> list);

    @NonNull
    /* renamed from: a */
    public final WorkContinuation m34397a(@NonNull OneTimeWorkRequest kVar) {
        return mo34396a(Collections.singletonList(kVar));
    }

    @NonNull
    /* renamed from: b */
    public static WorkContinuation m34394b(@NonNull List<WorkContinuation> list) {
        return list.get(0).mo34392c(list);
    }
}
