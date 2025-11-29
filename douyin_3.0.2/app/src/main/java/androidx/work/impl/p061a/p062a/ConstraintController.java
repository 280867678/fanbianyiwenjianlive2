package androidx.work.impl.p061a.p062a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.impl.p061a.ConstraintListener;
import androidx.work.impl.p061a.p063b.ConstraintTracker;
import androidx.work.impl.p064b.WorkSpec;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.work.impl.a.a.c */
/* loaded from: classes.dex */
public abstract class ConstraintController<T> implements ConstraintListener<T> {

    /* renamed from: a */
    private final List<String> f8112a = new ArrayList();

    /* renamed from: b */
    private T f8113b;

    /* renamed from: c */
    private ConstraintTracker<T> f8114c;

    /* renamed from: d */
    private AbstractC1127a f8115d;

    /* compiled from: ConstraintController.java */
    /* renamed from: androidx.work.impl.a.a.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC1127a {
        /* renamed from: b */
        void mo30820b(@NonNull List<String> list);

        /* renamed from: c */
        void mo30819c(@NonNull List<String> list);
    }

    /* renamed from: a */
    abstract boolean mo30852a(@NonNull WorkSpec jVar);

    /* renamed from: b */
    abstract boolean mo30850b(@NonNull T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConstraintController(ConstraintTracker<T> dVar) {
        this.f8114c = dVar;
    }

    /* renamed from: a */
    public void m30861a(AbstractC1127a aVar) {
        if (this.f8115d != aVar) {
            this.f8115d = aVar;
            m30857b();
        }
    }

    /* renamed from: a */
    public void m30858a(@NonNull List<WorkSpec> list) {
        this.f8112a.clear();
        for (WorkSpec jVar : list) {
            if (mo30852a(jVar)) {
                this.f8112a.add(jVar.f8172b);
            }
        }
        if (this.f8112a.isEmpty()) {
            this.f8114c.m30840b(this);
        } else {
            this.f8114c.m30842a((ConstraintListener) this);
        }
        m30857b();
    }

    /* renamed from: a */
    public void m30862a() {
        if (!this.f8112a.isEmpty()) {
            this.f8112a.clear();
            this.f8114c.m30840b(this);
        }
    }

    /* renamed from: a */
    public boolean m30859a(@NonNull String str) {
        T t = this.f8113b;
        return t != null && mo30850b(t) && this.f8112a.contains(str);
    }

    /* renamed from: b */
    private void m30857b() {
        if (!this.f8112a.isEmpty() && this.f8115d != null) {
            T t = this.f8113b;
            if (t == null || mo30850b(t)) {
                this.f8115d.mo30819c(this.f8112a);
            } else {
                this.f8115d.mo30820b(this.f8112a);
            }
        }
    }

    @Override // androidx.work.impl.p061a.ConstraintListener
    /* renamed from: a */
    public void mo30860a(@Nullable T t) {
        this.f8113b = t;
        m30857b();
    }
}
