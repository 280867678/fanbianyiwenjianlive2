package androidx.work.impl.p061a.p063b;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.impl.p061a.ConstraintListener;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.a.b.d */
/* loaded from: classes.dex */
public abstract class ConstraintTracker<T> {

    /* renamed from: a */
    private static final String f8129a = Logger.m30898a("ConstraintTracker");

    /* renamed from: c */
    protected final Context f8131c;

    /* renamed from: e */
    private T f8133e;

    /* renamed from: b */
    private final Object f8130b = new Object();

    /* renamed from: d */
    private final Set<ConstraintListener<T>> f8132d = new LinkedHashSet();

    /* renamed from: c */
    public abstract T mo30830c();

    /* renamed from: d */
    public abstract void mo30837d();

    /* renamed from: e */
    public abstract void mo30836e();

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConstraintTracker(Context context) {
        this.f8131c = context.getApplicationContext();
    }

    /* renamed from: a */
    public void m30842a(ConstraintListener<T> aVar) {
        synchronized (this.f8130b) {
            if (this.f8132d.add(aVar)) {
                if (this.f8132d.size() == 1) {
                    this.f8133e = mo30830c();
                    Logger.m30900a().mo30896b(f8129a, String.format("%s: initial state = %s", getClass().getSimpleName(), this.f8133e), new Throwable[0]);
                    mo30837d();
                }
                aVar.mo30860a(this.f8133e);
            }
        }
    }

    /* renamed from: b */
    public void m30840b(ConstraintListener<T> aVar) {
        synchronized (this.f8130b) {
            if (this.f8132d.remove(aVar) && this.f8132d.isEmpty()) {
                mo30836e();
            }
        }
    }

    /* renamed from: a */
    public void m30841a(T t) {
        synchronized (this.f8130b) {
            if (this.f8133e != t && (this.f8133e == null || !this.f8133e.equals(t))) {
                this.f8133e = t;
                for (ConstraintListener aVar : new ArrayList(this.f8132d)) {
                    aVar.mo30860a(this.f8133e);
                }
            }
        }
    }
}
