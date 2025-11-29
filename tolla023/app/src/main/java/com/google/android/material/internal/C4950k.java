package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
import p063c.p120j.p121a.p168b.p179v.AbstractC2616f;
import p063c.p120j.p121a.p168b.p179v.C2612d;

/* renamed from: com.google.android.material.internal.k */
/* loaded from: classes.dex */
public class C4950k {

    /* renamed from: c */
    private float f19105c;

    /* renamed from: f */
    private C2612d f19108f;

    /* renamed from: a */
    private final TextPaint f19103a = new TextPaint(1);

    /* renamed from: b */
    private final AbstractC2616f f19104b = new C4951a();

    /* renamed from: d */
    private boolean f19106d = true;

    /* renamed from: e */
    private WeakReference<AbstractC4952b> f19107e = new WeakReference<>(null);

    /* renamed from: com.google.android.material.internal.k$a */
    /* loaded from: classes.dex */
    class C4951a extends AbstractC2616f {
        C4951a() {
        }

        @Override // p063c.p120j.p121a.p168b.p179v.AbstractC2616f
        /* renamed from: a */
        public void mo10228a(int i) {
            C4950k.this.f19106d = true;
            AbstractC4952b abstractC4952b = (AbstractC4952b) C4950k.this.f19107e.get();
            if (abstractC4952b != null) {
                abstractC4952b.mo10226a();
            }
        }

        @Override // p063c.p120j.p121a.p168b.p179v.AbstractC2616f
        /* renamed from: b */
        public void mo10227b(Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            C4950k.this.f19106d = true;
            AbstractC4952b abstractC4952b = (AbstractC4952b) C4950k.this.f19107e.get();
            if (abstractC4952b == null) {
                return;
            }
            abstractC4952b.mo10226a();
        }
    }

    /* renamed from: com.google.android.material.internal.k$b */
    /* loaded from: classes.dex */
    public interface AbstractC4952b {
        /* renamed from: a */
        void mo10226a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public C4950k(AbstractC4952b abstractC4952b) {
        m10232g(abstractC4952b);
    }

    /* renamed from: c */
    private float m10236c(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f19103a.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: d */
    public C2612d m10235d() {
        return this.f19108f;
    }

    /* renamed from: e */
    public TextPaint m10234e() {
        return this.f19103a;
    }

    /* renamed from: f */
    public float m10233f(String str) {
        if (!this.f19106d) {
            return this.f19105c;
        }
        float m10236c = m10236c(str);
        this.f19105c = m10236c;
        this.f19106d = false;
        return m10236c;
    }

    /* renamed from: g */
    public void m10232g(AbstractC4952b abstractC4952b) {
        this.f19107e = new WeakReference<>(abstractC4952b);
    }

    /* renamed from: h */
    public void m10231h(C2612d c2612d, Context context) {
        if (this.f19108f != c2612d) {
            this.f19108f = c2612d;
            if (c2612d != null) {
                c2612d.m17635k(context, this.f19103a, this.f19104b);
                AbstractC4952b abstractC4952b = this.f19107e.get();
                if (abstractC4952b != null) {
                    this.f19103a.drawableState = abstractC4952b.getState();
                }
                c2612d.m17636j(context, this.f19103a, this.f19104b);
                this.f19106d = true;
            }
            AbstractC4952b abstractC4952b2 = this.f19107e.get();
            if (abstractC4952b2 == null) {
                return;
            }
            abstractC4952b2.mo10226a();
            abstractC4952b2.onStateChange(abstractC4952b2.getState());
        }
    }

    /* renamed from: i */
    public void m10230i(boolean z) {
        this.f19106d = z;
    }

    /* renamed from: j */
    public void m10229j(Context context) {
        this.f19108f.m17636j(context, this.f19103a, this.f19104b);
    }
}
