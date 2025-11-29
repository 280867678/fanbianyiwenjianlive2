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
import com.google.p177a.p178a.p179a.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.g */
/* loaded from: classes.dex */
public class WorkContinuationImpl extends WorkContinuation {

    /* renamed from: a */
    private static final String f9815a = Logger.m34417a("WorkContinuationImpl");

    /* renamed from: b */
    private final WorkManagerImpl f9816b;

    /* renamed from: c */
    private final String f9817c;

    /* renamed from: d */
    private final ExistingWorkPolicy f9818d;

    /* renamed from: e */
    private final List<? extends WorkRequest> f9819e;

    /* renamed from: f */
    private final List<String> f9820f;

    /* renamed from: g */
    private final List<String> f9821g;

    /* renamed from: h */
    private final List<WorkContinuationImpl> f9822h;

    /* renamed from: i */
    private boolean f9823i;

    /* renamed from: j */
    private Operation f9824j;

    @NonNull
    /* renamed from: d */
    public WorkManagerImpl m34590d() {
        return this.f9816b;
    }

    @Nullable
    /* renamed from: e */
    public String m34589e() {
        return this.f9817c;
    }

    /* renamed from: f */
    public ExistingWorkPolicy m34588f() {
        return this.f9818d;
    }

    @NonNull
    /* renamed from: g */
    public List<? extends WorkRequest> m34587g() {
        return this.f9819e;
    }

    @NonNull
    /* renamed from: h */
    public List<String> m34586h() {
        return this.f9820f;
    }

    /* renamed from: i */
    public List<String> m34585i() {
        return this.f9821g;
    }

    /* renamed from: j */
    public boolean m34584j() {
        return this.f9823i;
    }

    /* renamed from: k */
    public void m34583k() {
        this.f9823i = true;
    }

    /* renamed from: l */
    public List<WorkContinuationImpl> m34582l() {
        return this.f9822h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WorkContinuationImpl(@NonNull WorkManagerImpl jVar, @NonNull List<? extends WorkRequest> list) {
        this(jVar, null, ExistingWorkPolicy.KEEP, list, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WorkContinuationImpl(@NonNull WorkManagerImpl jVar, String str, ExistingWorkPolicy existingWorkPolicy, @NonNull List<? extends WorkRequest> list) {
        this(jVar, str, existingWorkPolicy, list, null);
    }

    WorkContinuationImpl(@NonNull WorkManagerImpl jVar, String str, ExistingWorkPolicy existingWorkPolicy, @NonNull List<? extends WorkRequest> list, @Nullable List<WorkContinuationImpl> list2) {
        this.f9816b = jVar;
        this.f9817c = str;
        this.f9818d = existingWorkPolicy;
        this.f9819e = list;
        this.f9822h = list2;
        this.f9820f = new ArrayList(this.f9819e.size());
        this.f9821g = new ArrayList();
        if (list2 != null) {
            for (WorkContinuationImpl gVar : list2) {
                this.f9821g.addAll(gVar.f9821g);
            }
        }
        for (int i = 0; i < list.size(); i++) {
            String b = ((WorkRequest) list.get(i)).m34352b();
            this.f9820f.add(b);
            this.f9821g.add(b);
        }
    }

    @Override // androidx.work.WorkContinuation
    @NonNull
    /* renamed from: a */
    public WorkContinuation mo34396a(@NonNull List<OneTimeWorkRequest> list) {
        return list.isEmpty() ? this : new WorkContinuationImpl(this.f9816b, this.f9817c, ExistingWorkPolicy.KEEP, list, Collections.singletonList(this));
    }

    @Override // androidx.work.WorkContinuation
    @NonNull
    /* renamed from: a */
    public LiveData<List<WorkInfo>> mo34398a() {
        return this.f9816b.m34566c(this.f9821g);
    }

    @Override // androidx.work.WorkContinuation
    @NonNull
    /* renamed from: b */
    public ListenableFuture<List<WorkInfo>> mo34395b() {
        StatusRunnable<List<WorkInfo>> a = StatusRunnable.m34452a(this.f9816b, this.f9821g);
        this.f9816b.m34556l().mo34478b(a);
        return a.m34450b();
    }

    @Override // androidx.work.WorkContinuation
    @NonNull
    /* renamed from: c */
    public Operation mo34393c() {
        if (!this.f9823i) {
            EnqueueRunnable bVar = new EnqueueRunnable(this);
            this.f9816b.m34556l().mo34478b(bVar);
            this.f9824j = bVar.m34489a();
        } else {
            Logger.m34419a().mo34413d(f9815a, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.f9820f)), new Throwable[0]);
        }
        return this.f9824j;
    }

    @Override // androidx.work.WorkContinuation
    @NonNull
    /* renamed from: c */
    protected WorkContinuation mo34392c(@NonNull List<WorkContinuation> list) {
        OneTimeWorkRequest e = new OneTimeWorkRequest.C1412a(CombineContinuationsWorker.class).m34408a(ArrayCreatingInputMerger.class).m34334e();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<WorkContinuation> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((WorkContinuationImpl) it.next());
        }
        return new WorkContinuationImpl(this.f9816b, null, ExistingWorkPolicy.KEEP, Collections.singletonList(e), arrayList);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: m */
    public boolean m34581m() {
        return m34591a(this, new HashSet());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    private static boolean m34591a(@NonNull WorkContinuationImpl gVar, @NonNull Set<String> set) {
        set.addAll(gVar.m34586h());
        Set<String> a = m34592a(gVar);
        for (String str : set) {
            if (a.contains(str)) {
                return true;
            }
        }
        List<WorkContinuationImpl> l = gVar.m34582l();
        if (l != null && !l.isEmpty()) {
            for (WorkContinuationImpl gVar2 : l) {
                if (m34591a(gVar2, set)) {
                    return true;
                }
            }
        }
        set.removeAll(gVar.m34586h());
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static Set<String> m34592a(WorkContinuationImpl gVar) {
        HashSet hashSet = new HashSet();
        List<WorkContinuationImpl> l = gVar.m34582l();
        if (l != null && !l.isEmpty()) {
            for (WorkContinuationImpl gVar2 : l) {
                hashSet.addAll(gVar2.m34586h());
            }
        }
        return hashSet;
    }
}
