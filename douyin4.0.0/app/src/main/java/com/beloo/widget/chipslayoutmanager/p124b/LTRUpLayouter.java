package com.beloo.widget.chipslayoutmanager.p124b;

import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.b.s */
/* loaded from: classes.dex */
public class LTRUpLayouter extends AbstractLayouter implements ILayouter {
    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: m */
    boolean mo32066m() {
        return true;
    }

    private LTRUpLayouter(C1779a aVar) {
        super(aVar);
    }

    /* renamed from: D */
    public static C1779a m32110D() {
        return new C1779a();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: b */
    Rect mo32069b(View view) {
        Rect rect = new Rect(this.f11773d - m32224A(), this.f11771b - m32223B(), this.f11773d, this.f11771b);
        this.f11773d = rect.left;
        return rect;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: n */
    void mo32065n() {
        int c = this.f11773d - mo31994c();
        this.f11774e = 0;
        for (Pair<Rect, View> pair : this.f11770a) {
            Rect rect = (Rect) pair.first;
            rect.left -= c;
            rect.right -= c;
            this.f11774e = Math.max(rect.right, this.f11774e);
            this.f11772c = Math.min(this.f11772c, rect.top);
            this.f11771b = Math.max(this.f11771b, rect.bottom);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: o */
    void mo32064o() {
        this.f11773d = mo31996a();
        this.f11771b = this.f11772c;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: c */
    boolean mo32068c(View view) {
        return this.f11772c >= m32212q().getDecoratedBottom(view) && m32212q().getDecoratedRight(view) > this.f11773d;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: d */
    public void mo32067d(View view) {
        if (this.f11773d == mo31996a() || this.f11773d - m32224A() >= mo31994c()) {
            this.f11773d = m32212q().getDecoratedLeft(view);
        } else {
            this.f11773d = mo31996a();
            this.f11771b = this.f11772c;
        }
        this.f11772c = Math.min(this.f11772c, m32212q().getDecoratedTop(view));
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
        return mo31996a() - this.f11773d;
    }

    /* compiled from: LTRUpLayouter.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.b.s$a */
    /* loaded from: classes.dex */
    public static final class C1779a extends AbstractLayouter.AbstractC1773a {
        private C1779a() {
        }

        @NonNull
        /* renamed from: c */
        public LTRUpLayouter mo32061a() {
            return new LTRUpLayouter(this);
        }
    }
}
