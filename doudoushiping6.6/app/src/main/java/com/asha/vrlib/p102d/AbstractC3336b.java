package com.asha.vrlib.p102d;

import android.content.Context;
import com.asha.vrlib.C3408l;
import com.asha.vrlib.common.C3324c;
import com.asha.vrlib.common.C3325d;
import com.asha.vrlib.common.C3327f;
import com.asha.vrlib.p102d.AbstractC3330a;
import java.util.Arrays;

/* renamed from: com.asha.vrlib.d.b */
/* loaded from: classes2.dex */
public abstract class AbstractC3336b<T extends AbstractC3330a> {

    /* renamed from: a */
    private int f9937a;

    /* renamed from: b */
    private T f9938b;

    /* renamed from: c */
    private C3408l.AbstractC3424l f9939c;

    /* renamed from: d */
    private C3324c f9940d;

    /* renamed from: a */
    protected abstract T mo60783a(int i);

    /* renamed from: a */
    protected abstract int[] mo60784a();

    public AbstractC3336b(int i, C3324c cVar) {
        this.f9940d = cVar;
        this.f9937a = i;
    }

    /* renamed from: a */
    public void m60832a(Context context, C3408l.AbstractC3424l lVar) {
        this.f9939c = lVar;
        m60830b(context, this.f9937a);
    }

    /* renamed from: b */
    private void m60830b(Context context, final int i) {
        if (this.f9938b != null) {
            m60828c(context);
        }
        this.f9938b = mo60783a(i);
        if (!this.f9938b.mo60768c(context)) {
            C3325d.m60871b().post(new Runnable() { // from class: com.asha.vrlib.d.b.1
                @Override // java.lang.Runnable
                public void run() {
                    if (AbstractC3336b.this.f9939c != null) {
                        AbstractC3336b.this.f9939c.mo36970a(i);
                    }
                }
            });
        } else {
            mo60779b(context);
        }
    }

    /* renamed from: a */
    public void m60833a(Context context) {
        int[] a = mo60784a();
        mo60782a(context, a[(Arrays.binarySearch(a, m60829c()) + 1) % a.length]);
    }

    /* renamed from: a */
    public void mo60782a(Context context, int i) {
        if (i != m60829c()) {
            this.f9937a = i;
            m60830b(context, this.f9937a);
        }
    }

    /* renamed from: b */
    public void mo60779b(final Context context) {
        C3327f.m60861a("strategy on must call from main thread!");
        final T t = this.f9938b;
        if (t.mo60768c(context)) {
            m60827d().m60874a(new Runnable() { // from class: com.asha.vrlib.d.b.2
                @Override // java.lang.Runnable
                public void run() {
                    t.mo60772a(context);
                }
            });
        }
    }

    /* renamed from: c */
    public void m60828c(final Context context) {
        C3327f.m60861a("strategy off must call from main thread!");
        final T t = this.f9938b;
        if (t.mo60768c(context)) {
            m60827d().m60874a(new Runnable() { // from class: com.asha.vrlib.d.b.3
                @Override // java.lang.Runnable
                public void run() {
                    t.mo60769b(context);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m_ */
    public T m60826m_() {
        return this.f9938b;
    }

    /* renamed from: c */
    public int m60829c() {
        return this.f9937a;
    }

    /* renamed from: d */
    public C3324c m60827d() {
        return this.f9940d;
    }
}
