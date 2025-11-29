package com.beloo.widget.chipslayoutmanager.p124b;

import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.b.u */
/* loaded from: classes.dex */
public class LeftLayouter extends AbstractLayouter {
    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: m */
    boolean mo32066m() {
        return true;
    }

    private LeftLayouter(C1781a aVar) {
        super(aVar);
    }

    /* renamed from: D */
    public static C1781a m32097D() {
        return new C1781a();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: b */
    Rect mo32069b(View view) {
        Rect rect = new Rect(this.f11773d - m32224A(), this.f11771b - m32223B(), this.f11773d, this.f11771b);
        this.f11771b = rect.top;
        return rect;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: n */
    void mo32065n() {
        int d = this.f11771b - mo31993d();
        this.f11771b = 0;
        for (Pair<Rect, View> pair : this.f11770a) {
            Rect rect = (Rect) pair.first;
            rect.top -= d;
            rect.bottom -= d;
            this.f11771b = Math.max(this.f11771b, rect.bottom);
            this.f11774e = Math.min(this.f11774e, rect.left);
            this.f11773d = Math.max(this.f11773d, rect.right);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: o */
    void mo32064o() {
        this.f11771b = mo31995b();
        this.f11773d = this.f11774e;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: c */
    boolean mo32068c(View view) {
        return this.f11774e >= m32212q().getDecoratedRight(view) && m32212q().getDecoratedBottom(view) > this.f11771b;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: d */
    void mo32067d(View view) {
        if (this.f11771b == mo31995b() || this.f11771b - m32223B() >= mo31993d()) {
            this.f11771b = m32212q().getDecoratedTop(view);
        } else {
            this.f11771b = mo31995b();
            this.f11773d = this.f11774e;
        }
        this.f11774e = Math.min(this.f11774e, m32212q().getDecoratedLeft(view));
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
        return this.f11771b - mo31993d();
    }

    /* compiled from: LeftLayouter.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.b.u$a */
    /* loaded from: classes.dex */
    public static final class C1781a extends AbstractLayouter.AbstractC1773a {
        private C1781a() {
        }

        @NonNull
        /* renamed from: c */
        public LeftLayouter mo32061a() {
            return new LeftLayouter(this);
        }
    }
}
