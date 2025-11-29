package com.beloo.widget.chipslayoutmanager.p124b;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.b.p */
/* loaded from: classes.dex */
public class LTRDownLayouter extends AbstractLayouter {

    /* renamed from: f */
    private boolean f11849f;

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: m */
    boolean mo32066m() {
        return false;
    }

    private LTRDownLayouter(C1777a aVar) {
        super(aVar);
    }

    /* renamed from: D */
    public static C1777a m32112D() {
        return new C1777a();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: b */
    Rect mo32069b(View view) {
        Rect rect = new Rect(this.f11774e, this.f11772c, this.f11774e + m32224A(), this.f11772c + m32223B());
        this.f11774e = rect.right;
        this.f11771b = Math.max(this.f11771b, rect.bottom);
        return rect;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: n */
    void mo32065n() {
        if (!this.f11770a.isEmpty()) {
            if (!this.f11849f) {
                this.f11849f = true;
                m32215i().mo31999f(m32212q().getPosition((View) this.f11770a.get(0).second));
            }
            m32215i().mo32010a(this.f11770a);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: o */
    void mo32064o() {
        this.f11774e = mo31994c();
        this.f11772c = this.f11771b;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: c */
    boolean mo32068c(View view) {
        return this.f11771b <= m32212q().getDecoratedTop(view) && m32212q().getDecoratedLeft(view) < this.f11774e;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: d */
    public void mo32067d(View view) {
        this.f11772c = m32212q().getDecoratedTop(view);
        this.f11774e = m32212q().getDecoratedRight(view);
        this.f11771b = Math.max(this.f11771b, m32212q().getDecoratedBottom(view));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: t */
    public int mo32063t() {
        return mo32138s();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: u */
    public int mo32062u() {
        return mo32136w();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: C */
    public int mo32071C() {
        return this.f11774e - mo31994c();
    }

    /* compiled from: LTRDownLayouter.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.b.p$a */
    /* loaded from: classes.dex */
    public static final class C1777a extends AbstractLayouter.AbstractC1773a {
        private C1777a() {
        }

        @NonNull
        /* renamed from: c */
        public LTRDownLayouter mo32061a() {
            return new LTRDownLayouter(this);
        }
    }
}
