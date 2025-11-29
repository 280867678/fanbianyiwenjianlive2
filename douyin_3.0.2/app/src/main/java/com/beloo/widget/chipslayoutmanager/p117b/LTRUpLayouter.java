package com.beloo.widget.chipslayoutmanager.p117b;

import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.b.s */
/* loaded from: classes.dex */
public class LTRUpLayouter extends AbstractLayouter implements ILayouter {
    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: m */
    boolean mo28217m() {
        return true;
    }

    private LTRUpLayouter(C1567a aVar) {
        super(aVar);
    }

    /* renamed from: D */
    public static C1567a m28262D() {
        return new C1567a();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: b */
    Rect mo28220b(View view) {
        Rect rect = new Rect(this.f10243d - m28376A(), this.f10241b - m28375B(), this.f10243d, this.f10241b);
        this.f10243d = rect.left;
        return rect;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: n */
    void mo28216n() {
        int c = this.f10243d - mo28145c();
        this.f10244e = 0;
        for (Pair<Rect, View> pair : this.f10240a) {
            Rect rect = (Rect) pair.first;
            rect.left -= c;
            rect.right -= c;
            this.f10244e = Math.max(rect.right, this.f10244e);
            this.f10242c = Math.min(this.f10242c, rect.top);
            this.f10241b = Math.max(this.f10241b, rect.bottom);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: o */
    void mo28215o() {
        this.f10243d = mo28147a();
        this.f10241b = this.f10242c;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: c */
    boolean mo28219c(View view) {
        return this.f10242c >= m28364q().m32723r(view) && m28364q().m32724q(view) > this.f10243d;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: d */
    public void mo28218d(View view) {
        if (this.f10243d == mo28147a() || this.f10243d - m28376A() >= mo28145c()) {
            this.f10243d = m28364q().m32726o(view);
        } else {
            this.f10243d = mo28147a();
            this.f10241b = this.f10242c;
        }
        this.f10242c = Math.min(this.f10242c, m28364q().m32725p(view));
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: t */
    public int mo28214t() {
        return mo28290s();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: u */
    public int mo28213u() {
        return mo28288w();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: C */
    public int mo28222C() {
        return mo28147a() - this.f10243d;
    }

    /* compiled from: LTRUpLayouter.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.b.s$a */
    /* loaded from: classes.dex */
    public static final class C1567a extends AbstractLayouter.AbstractC1561a {
        private C1567a() {
        }

        @NonNull
        /* renamed from: c */
        public LTRUpLayouter mo28212a() {
            return new LTRUpLayouter(this);
        }
    }
}
