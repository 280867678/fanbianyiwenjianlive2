package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
import p063c.p118i.p119a.p166b.p177v.AbstractC2592f;
import p063c.p118i.p119a.p166b.p177v.C2588d;

/* renamed from: com.google.android.material.internal.k */
/* loaded from: classes.dex */
public class C4877k {

    /* renamed from: c */
    private float f18932c;

    /* renamed from: f */
    private C2588d f18935f;

    /* renamed from: a */
    private final TextPaint f18930a = new TextPaint(1);

    /* renamed from: b */
    private final AbstractC2592f f18931b = new C4878a();

    /* renamed from: d */
    private boolean f18933d = true;

    /* renamed from: e */
    private WeakReference<AbstractC4879b> f18934e = new WeakReference<>(null);

    /* renamed from: com.google.android.material.internal.k$a */
    /* loaded from: classes.dex */
    class C4878a extends AbstractC2592f {
        C4878a() {
        }

        @Override // p063c.p118i.p119a.p166b.p177v.AbstractC2592f
        /* renamed from: a */
        public void mo9318a(int i) {
            C4877k.this.f18933d = true;
            AbstractC4879b abstractC4879b = (AbstractC4879b) C4877k.this.f18934e.get();
            if (abstractC4879b != null) {
                abstractC4879b.mo9316a();
            }
        }

        @Override // p063c.p118i.p119a.p166b.p177v.AbstractC2592f
        /* renamed from: b */
        public void mo9317b(Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            C4877k.this.f18933d = true;
            AbstractC4879b abstractC4879b = (AbstractC4879b) C4877k.this.f18934e.get();
            if (abstractC4879b == null) {
                return;
            }
            abstractC4879b.mo9316a();
        }
    }

    /* renamed from: com.google.android.material.internal.k$b */
    /* loaded from: classes.dex */
    public interface AbstractC4879b {
        /* renamed from: a */
        void mo9316a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public C4877k(AbstractC4879b abstractC4879b) {
        m9322g(abstractC4879b);
    }

    /* renamed from: c */
    private float m9326c(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f18930a.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: d */
    public C2588d m9325d() {
        return this.f18935f;
    }

    /* renamed from: e */
    public TextPaint m9324e() {
        return this.f18930a;
    }

    /* renamed from: f */
    public float m9323f(String str) {
        if (!this.f18933d) {
            return this.f18932c;
        }
        float m9326c = m9326c(str);
        this.f18932c = m9326c;
        this.f18933d = false;
        return m9326c;
    }

    /* renamed from: g */
    public void m9322g(AbstractC4879b abstractC4879b) {
        this.f18934e = new WeakReference<>(abstractC4879b);
    }

    /* renamed from: h */
    public void m9321h(C2588d c2588d, Context context) {
        if (this.f18935f != c2588d) {
            this.f18935f = c2588d;
            if (c2588d != null) {
                c2588d.m16628k(context, this.f18930a, this.f18931b);
                AbstractC4879b abstractC4879b = this.f18934e.get();
                if (abstractC4879b != null) {
                    this.f18930a.drawableState = abstractC4879b.getState();
                }
                c2588d.m16629j(context, this.f18930a, this.f18931b);
                this.f18933d = true;
            }
            AbstractC4879b abstractC4879b2 = this.f18934e.get();
            if (abstractC4879b2 == null) {
                return;
            }
            abstractC4879b2.mo9316a();
            abstractC4879b2.onStateChange(abstractC4879b2.getState());
        }
    }

    /* renamed from: i */
    public void m9320i(boolean z) {
        this.f18933d = z;
    }

    /* renamed from: j */
    public void m9319j(Context context) {
        this.f18935f.m16629j(context, this.f18930a, this.f18931b);
    }
}
