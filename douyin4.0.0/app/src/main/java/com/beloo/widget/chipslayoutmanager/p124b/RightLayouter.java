package com.beloo.widget.chipslayoutmanager.p124b;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.b.aa */
/* loaded from: classes.dex */
public class RightLayouter extends AbstractLayouter {

    /* renamed from: f */
    private boolean f11813f;

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: m */
    boolean mo32066m() {
        return false;
    }

    private RightLayouter(C1775a aVar) {
        super(aVar);
    }

    /* renamed from: D */
    public static C1775a m32178D() {
        return new C1775a();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: b */
    Rect mo32069b(View view) {
        Rect rect = new Rect(this.f11774e, this.f11772c, this.f11774e + m32224A(), this.f11772c + m32223B());
        this.f11771b = rect.bottom;
        this.f11772c = this.f11771b;
        this.f11773d = Math.max(this.f11773d, rect.right);
        return rect;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: n */
    void mo32065n() {
        if (!this.f11770a.isEmpty()) {
            if (!this.f11813f) {
                this.f11813f = true;
                m32215i().mo31999f(m32212q().getPosition((View) this.f11770a.get(0).second));
            }
            m32215i().mo32010a(this.f11770a);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: o */
    void mo32064o() {
        this.f11774e = m32209z();
        this.f11772c = mo31993d();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: c */
    boolean mo32068c(View view) {
        return this.f11773d <= m32212q().getDecoratedLeft(view) && m32212q().getDecoratedTop(view) < this.f11772c;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: d */
    void mo32067d(View view) {
        this.f11772c = m32212q().getDecoratedBottom(view);
        this.f11774e = m32212q().getDecoratedLeft(view);
        this.f11773d = Math.max(this.f11773d, m32212q().getDecoratedRight(view));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: t */
    public int mo32063t() {
        return m32210y();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: u */
    public int mo32062u() {
        return m32209z();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: C */
    public int mo32071C() {
        return this.f11772c - mo31993d();
    }

    /* compiled from: RightLayouter.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.b.aa$a */
    /* loaded from: classes.dex */
    public static final class C1775a extends AbstractLayouter.AbstractC1773a {
        private C1775a() {
        }

        @NonNull
        /* renamed from: c */
        public RightLayouter mo32061a() {
            return new RightLayouter(this);
        }
    }
}
