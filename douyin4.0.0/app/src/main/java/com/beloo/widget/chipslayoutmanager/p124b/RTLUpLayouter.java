package com.beloo.widget.chipslayoutmanager.p124b;

import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.b.z */
/* loaded from: classes.dex */
public class RTLUpLayouter extends AbstractLayouter implements ILayouter {

    /* renamed from: f */
    private static final String f11874f = "z";

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: m */
    boolean mo32066m() {
        return true;
    }

    private RTLUpLayouter(C1787a aVar) {
        super(aVar);
    }

    /* renamed from: D */
    public static C1787a m32070D() {
        return new C1787a();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: n */
    void mo32065n() {
        int i = -(mo31996a() - this.f11774e);
        this.f11774e = this.f11770a.size() > 0 ? Integer.MAX_VALUE : 0;
        for (Pair<Rect, View> pair : this.f11770a) {
            Rect rect = (Rect) pair.first;
            rect.left -= i;
            rect.right -= i;
            this.f11774e = Math.min(this.f11774e, rect.left);
            this.f11772c = Math.min(this.f11772c, rect.top);
            this.f11771b = Math.max(this.f11771b, rect.bottom);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: o */
    void mo32064o() {
        this.f11774e = mo31994c();
        this.f11771b = this.f11772c;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: c */
    boolean mo32068c(View view) {
        return this.f11772c >= m32212q().getDecoratedBottom(view) && m32212q().getDecoratedLeft(view) < this.f11774e;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: b */
    Rect mo32069b(View view) {
        int A = this.f11774e + m32224A();
        Rect rect = new Rect(this.f11774e, this.f11771b - m32223B(), A, this.f11771b);
        this.f11774e = rect.right;
        return rect;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter
    /* renamed from: d */
    public void mo32067d(View view) {
        if (this.f11774e == mo31994c() || this.f11774e + m32224A() <= mo31996a()) {
            this.f11774e = m32212q().getDecoratedRight(view);
        } else {
            this.f11774e = mo31994c();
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
        return mo31996a() - this.f11774e;
    }

    /* compiled from: RTLUpLayouter.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.b.z$a */
    /* loaded from: classes.dex */
    public static final class C1787a extends AbstractLayouter.AbstractC1773a {
        private C1787a() {
        }

        @NonNull
        /* renamed from: c */
        public RTLUpLayouter mo32061a() {
            return new RTLUpLayouter(this);
        }
    }
}
