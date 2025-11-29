package androidx.work.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import androidx.work.ArrayCreatingInputMerger;
import androidx.work.ExistingWorkPolicy;
import androidx.work.Logger;
import androidx.work.OneTimeWorkRequest;
import androidx.work.Operation;
import androidx.work.WorkContinuation;
import androidx.work.WorkInfo;
import androidx.work.WorkRequest;
import androidx.work.impl.utils.EnqueueRunnable;
import androidx.work.impl.utils.StatusRunnable;
import androidx.work.impl.workers.CombineContinuationsWorker;
import com.google.p157a.p158a.p159a.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.f */
/* loaded from: classes.dex */
public class WorkContinuationImpl extends WorkContinuation {

    /* renamed from: a */
    private static final String f8352a = Logger.m30898a("WorkContinuationImpl");

    /* renamed from: b */
    private final WorkManagerImpl f8353b;

    /* renamed from: c */
    private final String f8354c;

    /* renamed from: d */
    private final ExistingWorkPolicy f8355d;

    /* renamed from: e */
    private final List<? extends WorkRequest> f8356e;

    /* renamed from: f */
    private final List<String> f8357f;

    /* renamed from: g */
    private final List<String> f8358g;

    /* renamed from: h */
    private final List<WorkContinuationImpl> f8359h;

    /* renamed from: i */
    private boolean f8360i;

    /* renamed from: j */
    private Operation f8361j;

    @NonNull
    /* renamed from: d */
    public WorkManagerImpl m30675d() {
        return this.f8353b;
    }

    @Nullable
    /* renamed from: e */
    public String m30674e() {
        return this.f8354c;
    }

    /* renamed from: f */
    public ExistingWorkPolicy m30673f() {
        return this.f8355d;
    }

    @NonNull
    /* renamed from: g */
    public List<? extends WorkRequest> m30672g() {
        return this.f8356e;
    }

    @NonNull
    /* renamed from: h */
    public List<String> m30671h() {
        return this.f8357f;
    }

    /* renamed from: i */
    public List<String> m30670i() {
        return this.f8358g;
    }

    /* renamed from: j */
    public boolean m30669j() {
        return this.f8360i;
    }

    /* renamed from: k */
    public void m30668k() {
        this.f8360i = true;
    }

    /* renamed from: l */
    public List<WorkContinuationImpl> m30667l() {
        return this.f8359h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WorkContinuationImpl(@NonNull WorkManagerImpl hVar, @NonNull List<? extends WorkRequest> list) {
        this(hVar, null, ExistingWorkPolicy.KEEP, list, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WorkContinuationImpl(@NonNull WorkManagerImpl hVar, String str, ExistingWorkPolicy existingWorkPolicy, @NonNull List<? extends WorkRequest> list) {
        this(hVar, str, existingWorkPolicy, list, null);
    }

    WorkContinuationImpl(@NonNull WorkManagerImpl hVar, String str, ExistingWorkPolicy existingWorkPolicy, @NonNull List<? extends WorkRequest> list, @Nullable List<WorkContinuationImpl> list2) {
        this.f8353b = hVar;
        this.f8354c = str;
        this.f8355d = existingWorkPolicy;
        this.f8356e = list;
        this.f8359h = list2;
        this.f8357f = new ArrayList(this.f8356e.size());
        this.f8358g = new ArrayList();
        if (list2 != null) {
            for (WorkContinuationImpl fVar : list2) {
                this.f8358g.addAll(fVar.f8358g);
            }
        }
        for (int i = 0; i < list.size(); i++) {
            String b = ((WorkRequest) list.get(i)).m30493b();
            this.f8357f.add(b);
            this.f8358g.add(b);
        }
    }

    @Override // androidx.work.WorkContinuation
    @NonNull
    /* renamed from: a */
    public WorkContinuation mo30523a(List<OneTimeWorkRequest> list) {
        return new WorkContinuationImpl(this.f8353b, this.f8354c, ExistingWorkPolicy.KEEP, list, Collections.singletonList(this));
    }

    @Override // androidx.work.WorkContinuation
    @NonNull
    /* renamed from: a */
    public LiveData<List<WorkInfo>> mo30525a() {
        return this.f8353b.m30658c(this.f8358g);
    }

    @Override // androidx.work.WorkContinuation
    @NonNull
    /* renamed from: b */
    public ListenableFuture<List<WorkInfo>> mo30522b() {
        StatusRunnable<List<WorkInfo>> a = StatusRunnable.m30545a(this.f8353b, this.f8358g);
        this.f8353b.m30649l().mo30567b(a);
        return a.m30543b();
    }

    @Override // androidx.work.WorkContinuation
    @NonNull
    /* renamed from: c */
    public Operation mo30520c() {
        if (!this.f8360i) {
            EnqueueRunnable bVar = new EnqueueRunnable(this);
            this.f8353b.m30649l().mo30567b(bVar);
            this.f8361j = bVar.m30578a();
        } else {
            Logger.m30900a().mo30894d(f8352a, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.f8357f)), new Throwable[0]);
        }
        return this.f8361j;
    }

    @Override // androidx.work.WorkContinuation
    @NonNull
    /* renamed from: c */
    protected WorkContinuation mo30519c(@NonNull List<WorkContinuation> list) {
        OneTimeWorkRequest e = new OneTimeWorkRequest.C1118a(CombineContinuationsWorker.class).m30888a(ArrayCreatingInputMerger.class).m30477e();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<WorkContinuation> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((WorkContinuationImpl) it.next());
        }
        return new WorkContinuationImpl(this.f8353b, null, ExistingWorkPolicy.KEEP, Collections.singletonList(e), arrayList);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: m */
    public boolean m30666m() {
        return m30676a(this, new HashSet());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    private static boolean m30676a(@NonNull WorkContinuationImpl fVar, @NonNull Set<String> set) {
        set.addAll(fVar.m30671h());
        Set<String> a = m30677a(fVar);
        for (String str : set) {
            if (a.contains(str)) {
                return true;
            }
        }
        List<WorkContinuationImpl> l = fVar.m30667l();
        if (l != null && !l.isEmpty()) {
            for (WorkContinuationImpl fVar2 : l) {
                if (m30676a(fVar2, set)) {
                    return true;
                }
            }
        }
        set.removeAll(fVar.m30671h());
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static Set<String> m30677a(WorkContinuationImpl fVar) {
        HashSet hashSet = new HashSet();
        List<WorkContinuationImpl> l = fVar.m30667l();
        if (l != null && !l.isEmpty()) {
            for (WorkContinuationImpl fVar2 : l) {
                hashSet.addAll(fVar2.m30671h());
            }
        }
        return hashSet;
    }
}
