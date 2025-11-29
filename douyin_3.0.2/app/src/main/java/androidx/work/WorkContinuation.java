package androidx.work;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import com.google.p157a.p158a.p159a.ListenableFuture;
import java.util.Collections;
import java.util.List;

/* renamed from: androidx.work.j */
/* loaded from: classes.dex */
public abstract class WorkContinuation {
    @NonNull
    /* renamed from: a */
    public abstract LiveData<List<WorkInfo>> mo30525a();

    @NonNull
    /* renamed from: a */
    public abstract WorkContinuation mo30523a(@NonNull List<OneTimeWorkRequest> list);

    @NonNull
    /* renamed from: b */
    public abstract ListenableFuture<List<WorkInfo>> mo30522b();

    @NonNull
    /* renamed from: c */
    public abstract Operation mo30520c();

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: c */
    protected abstract WorkContinuation mo30519c(@NonNull List<WorkContinuation> list);

    @NonNull
    /* renamed from: a */
    public final WorkContinuation m30524a(@NonNull OneTimeWorkRequest gVar) {
        return mo30523a(Collections.singletonList(gVar));
    }

    @NonNull
    /* renamed from: b */
    public static WorkContinuation m30521b(@NonNull List<WorkContinuation> list) {
        return list.get(0).mo30519c(list);
    }
}
