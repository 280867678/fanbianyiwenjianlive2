package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
import p063c.p118i.p119a.p166b.p177v.AbstractC2574f;
import p063c.p118i.p119a.p166b.p177v.C2570d;

/* renamed from: com.google.android.material.internal.k */
/* loaded from: classes.dex */
public class C4853k {

    /* renamed from: c */
    private float f18919c;

    /* renamed from: f */
    private C2570d f18922f;

    /* renamed from: a */
    private final TextPaint f18917a = new TextPaint(1);

    /* renamed from: b */
    private final AbstractC2574f f18918b = new C4854a();

    /* renamed from: d */
    private boolean f18920d = true;

    /* renamed from: e */
    private WeakReference<AbstractC4855b> f18921e = new WeakReference<>(null);

    /* renamed from: com.google.android.material.internal.k$a */
    /* loaded from: classes.dex */
    class C4854a extends AbstractC2574f {
        C4854a() {
        }

        @Override // p063c.p118i.p119a.p166b.p177v.AbstractC2574f
        /* renamed from: a */
        public void mo9244a(int i) {
            C4853k.this.f18920d = true;
            AbstractC4855b abstractC4855b = (AbstractC4855b) C4853k.this.f18921e.get();
            if (abstractC4855b != null) {
                abstractC4855b.mo9158a();
            }
        }

        @Override // p063c.p118i.p119a.p166b.p177v.AbstractC2574f
        /* renamed from: b */
        public void mo9245b(Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            C4853k.this.f18920d = true;
            AbstractC4855b abstractC4855b = (AbstractC4855b) C4853k.this.f18921e.get();
            if (abstractC4855b == null) {
                return;
            }
            abstractC4855b.mo9158a();
        }
    }

    /* renamed from: com.google.android.material.internal.k$b */
    /* loaded from: classes.dex */
    public interface AbstractC4855b {
        /* renamed from: a */
        void mo9158a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public C4853k(AbstractC4855b abstractC4855b) {
        mo17573g(abstractC4855b);
    }

    /* renamed from: c */
    private float m21695c(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f18917a.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: d */
    public C2570d mo17570d() {
        return this.f18922f;
    }

    /* renamed from: e */
    public TextPaint mo17571e() {
        return this.f18917a;
    }

    /* renamed from: f */
    public float mo17572f(String str) {
        if (!this.f18920d) {
            return this.f18919c;
        }
        float m21695c = m21695c(str);
        this.f18919c = m21695c;
        this.f18920d = false;
        return m21695c;
    }

    /* renamed from: g */
    public void mo17573g(AbstractC4855b abstractC4855b) {
        this.f18921e = new WeakReference<>(abstractC4855b);
    }

    /* renamed from: h */
    public void mo17574h(C2570d c2570d, Context context) {
        if (this.f18922f != c2570d) {
            this.f18922f = c2570d;
            if (c2570d != null) {
                c2570d.mo9253k(context, this.f18917a, this.f18918b);
                AbstractC4855b abstractC4855b = this.f18921e.get();
                if (abstractC4855b != null) {
                    this.f18917a.drawableState = abstractC4855b.getState();
                }
                c2570d.mo9252j(context, this.f18917a, this.f18918b);
                this.f18920d = true;
            }
            AbstractC4855b abstractC4855b2 = this.f18921e.get();
            if (abstractC4855b2 == null) {
                return;
            }
            abstractC4855b2.mo9158a();
            abstractC4855b2.onStateChange(abstractC4855b2.getState());
        }
    }

    /* renamed from: i */
    public void mo17575i(boolean z) {
        this.f18920d = z;
    }

    /* renamed from: j */
    public void mo17576j(Context context) {
        this.f18922f.mo9252j(context, this.f18917a, this.f18918b);
    }
}
