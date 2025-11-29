package com.beloo.widget.chipslayoutmanager.p117b;

import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.b.u */
/* loaded from: classes.dex */
public class LeftLayouter extends AbstractLayouter {
    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: m */
    boolean mo28217m() {
        return true;
    }

    private LeftLayouter(C1569a aVar) {
        super(aVar);
    }

    /* renamed from: D */
    public static C1569a m28249D() {
        return new C1569a();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: b */
    Rect mo28220b(View view) {
        Rect rect = new Rect(this.f10243d - m28376A(), this.f10241b - m28375B(), this.f10243d, this.f10241b);
        this.f10241b = rect.top;
        return rect;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: n */
    void mo28216n() {
        int d = this.f10241b - mo28144d();
        this.f10241b = 0;
        for (Pair<Rect, View> pair : this.f10240a) {
            Rect rect = (Rect) pair.first;
            rect.top -= d;
            rect.bottom -= d;
            this.f10241b = Math.max(this.f10241b, rect.bottom);
            this.f10244e = Math.min(this.f10244e, rect.left);
            this.f10243d = Math.max(this.f10243d, rect.right);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: o */
    void mo28215o() {
        this.f10241b = mo28146b();
        this.f10243d = this.f10244e;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: c */
    boolean mo28219c(View view) {
        return this.f10244e >= m28364q().m32724q(view) && m28364q().m32723r(view) > this.f10241b;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: d */
    void mo28218d(View view) {
        if (this.f10241b == mo28146b() || this.f10241b - m28375B() >= mo28144d()) {
            this.f10241b = m28364q().m32725p(view);
        } else {
            this.f10241b = mo28146b();
            this.f10243d = this.f10244e;
        }
        this.f10244e = Math.min(this.f10244e, m28364q().m32726o(view));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: t */
    public int mo28214t() {
        return m28362y();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: u */
    public int mo28213u() {
        return m28361z();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: C */
    public int mo28222C() {
        return this.f10241b - mo28144d();
    }

    /* compiled from: LeftLayouter.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.b.u$a */
    /* loaded from: classes.dex */
    public static final class C1569a extends AbstractLayouter.AbstractC1561a {
        private C1569a() {
        }

        @NonNull
        /* renamed from: c */
        public LeftLayouter mo28212a() {
            return new LeftLayouter(this);
        }
    }
}
