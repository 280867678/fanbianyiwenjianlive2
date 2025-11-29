package androidx.work.impl.background.p065a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Scheduler;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.p061a.WorkConstraintsCallback;
import androidx.work.impl.p061a.WorkConstraintsTracker;
import androidx.work.impl.p064b.WorkSpec;
import java.util.ArrayList;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.a.a */
/* loaded from: classes.dex */
public class GreedyScheduler implements ExecutionListener, WorkConstraintsCallback, Scheduler {

    /* renamed from: b */
    private static final String f8247b = Logger.m30898a("GreedyScheduler");

    /* renamed from: c */
    private WorkManagerImpl f8248c;

    /* renamed from: d */
    private WorkConstraintsTracker f8249d;

    /* renamed from: f */
    private boolean f8251f;

    /* renamed from: e */
    private List<WorkSpec> f8250e = new ArrayList();

    /* renamed from: g */
    private final Object f8252g = new Object();

    public GreedyScheduler(Context context, WorkManagerImpl hVar) {
        this.f8248c = hVar;
        this.f8249d = new WorkConstraintsTracker(context, this);
    }

    @VisibleForTesting
    public GreedyScheduler(WorkManagerImpl hVar, WorkConstraintsTracker dVar) {
        this.f8248c = hVar;
        this.f8249d = dVar;
    }

    @Override // androidx.work.impl.Scheduler
    /* renamed from: a */
    public void mo30681a(WorkSpec... jVarArr) {
        m30745a();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (WorkSpec jVar : jVarArr) {
            if (jVar.f8173c == WorkInfo.State.ENQUEUED && !jVar.m30802a() && jVar.f8178h == 0 && !jVar.m30799b()) {
                if (!jVar.m30796d()) {
                    Logger.m30900a().mo30896b(f8247b, String.format("Starting work for %s", jVar.f8172b), new Throwable[0]);
                    this.f8248c.m30655g(jVar.f8172b);
                } else if (Build.VERSION.SDK_INT < 24 || !jVar.f8181k.m30956i()) {
                    arrayList.add(jVar);
                    arrayList2.add(jVar.f8172b);
                }
            }
        }
        synchronized (this.f8252g) {
            if (!arrayList.isEmpty()) {
                Logger.m30900a().mo30896b(f8247b, String.format("Starting tracking for [%s]", TextUtils.join(",", arrayList2)), new Throwable[0]);
                this.f8250e.addAll(arrayList);
                this.f8249d.m30821a(this.f8250e);
            }
        }
    }

    @Override // androidx.work.impl.Scheduler
    /* renamed from: a */
    public void mo30682a(@NonNull String str) {
        m30745a();
        Logger.m30900a().mo30896b(f8247b, String.format("Cancelling work ID %s", str), new Throwable[0]);
        this.f8248c.m30653h(str);
    }

    @Override // androidx.work.impl.p061a.WorkConstraintsCallback
    /* renamed from: a */
    public void mo30534a(@NonNull List<String> list) {
        for (String str : list) {
            Logger.m30900a().mo30896b(f8247b, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.f8248c.m30655g(str);
        }
    }

    @Override // androidx.work.impl.p061a.WorkConstraintsCallback
    /* renamed from: b */
    public void mo30533b(@NonNull List<String> list) {
        for (String str : list) {
            Logger.m30900a().mo30896b(f8247b, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f8248c.m30653h(str);
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    /* renamed from: a */
    public void mo30688a(@NonNull String str, boolean z) {
        m30744b(str);
    }

    /* renamed from: b */
    private void m30744b(@NonNull String str) {
        synchronized (this.f8252g) {
            int size = this.f8250e.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                } else if (this.f8250e.get(i).f8172b.equals(str)) {
                    Logger.m30900a().mo30896b(f8247b, String.format("Stopping tracking for %s", str), new Throwable[0]);
                    this.f8250e.remove(i);
                    this.f8249d.m30821a(this.f8250e);
                    break;
                } else {
                    i++;
                }
            }
        }
    }

    /* renamed from: a */
    private void m30745a() {
        if (!this.f8251f) {
            this.f8248c.m30650k().m30691a(this);
            this.f8251f = true;
        }
    }
}
