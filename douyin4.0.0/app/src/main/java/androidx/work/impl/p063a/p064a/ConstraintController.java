package androidx.work.impl.p063a.p064a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.impl.p063a.ConstraintListener;
import androidx.work.impl.p063a.p065b.ConstraintTracker;
import androidx.work.impl.p066b.WorkSpec;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.work.impl.a.a.c */
/* loaded from: classes.dex */
public abstract class ConstraintController<T> implements ConstraintListener<T> {

    /* renamed from: a */
    private final List<String> f9508a = new ArrayList();

    /* renamed from: b */
    private T f9509b;

    /* renamed from: c */
    private ConstraintTracker<T> f9510c;

    /* renamed from: d */
    private AbstractC1305a f9511d;

    /* compiled from: ConstraintController.java */
    /* renamed from: androidx.work.impl.a.a.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC1305a {
        /* renamed from: a */
        void mo34787a(@NonNull List<String> list);

        /* renamed from: b */
        void mo34786b(@NonNull List<String> list);
    }

    /* renamed from: a */
    abstract boolean mo34819a(@NonNull WorkSpec rVar);

    /* renamed from: b */
    abstract boolean mo34817b(@NonNull T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConstraintController(ConstraintTracker<T> dVar) {
        this.f9510c = dVar;
    }

    /* renamed from: a */
    public void m34828a(@Nullable AbstractC1305a aVar) {
        if (this.f9511d != aVar) {
            this.f9511d = aVar;
            m34827a(this.f9511d, this.f9509b);
        }
    }

    /* renamed from: a */
    public void m34826a(@NonNull Iterable<WorkSpec> iterable) {
        this.f9508a.clear();
        for (WorkSpec rVar : iterable) {
            if (mo34819a(rVar)) {
                this.f9508a.add(rVar.f9587b);
            }
        }
        if (this.f9508a.isEmpty()) {
            this.f9510c.m34807b(this);
        } else {
            this.f9510c.m34809a((ConstraintListener) this);
        }
        m34827a(this.f9511d, this.f9509b);
    }

    /* renamed from: a */
    public void m34829a() {
        if (!this.f9508a.isEmpty()) {
            this.f9508a.clear();
            this.f9510c.m34807b(this);
        }
    }

    /* renamed from: a */
    public boolean m34824a(@NonNull String str) {
        T t = this.f9509b;
        return t != null && mo34817b(t) && this.f9508a.contains(str);
    }

    /* renamed from: a */
    private void m34827a(@Nullable AbstractC1305a aVar, @Nullable T t) {
        if (!this.f9508a.isEmpty() && aVar != null) {
            if (t == null || mo34817b(t)) {
                aVar.mo34786b(this.f9508a);
            } else {
                aVar.mo34787a(this.f9508a);
            }
        }
    }

    @Override // androidx.work.impl.p063a.ConstraintListener
    /* renamed from: a */
    public void mo34825a(@Nullable T t) {
        this.f9509b = t;
        m34827a(this.f9511d, this.f9509b);
    }
}
