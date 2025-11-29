package com.beloo.widget.chipslayoutmanager.p117b;

import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.b.z */
/* loaded from: classes.dex */
public class RTLUpLayouter extends AbstractLayouter implements ILayouter {

    /* renamed from: f */
    private static final String f10344f = "z";

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: m */
    boolean mo28217m() {
        return true;
    }

    private RTLUpLayouter(C1575a aVar) {
        super(aVar);
    }

    /* renamed from: D */
    public static C1575a m28221D() {
        return new C1575a();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: n */
    void mo28216n() {
        int i = -(mo28147a() - this.f10244e);
        this.f10244e = this.f10240a.size() > 0 ? Integer.MAX_VALUE : 0;
        for (Pair<Rect, View> pair : this.f10240a) {
            Rect rect = (Rect) pair.first;
            rect.left -= i;
            rect.right -= i;
            this.f10244e = Math.min(this.f10244e, rect.left);
            this.f10242c = Math.min(this.f10242c, rect.top);
            this.f10241b = Math.max(this.f10241b, rect.bottom);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: o */
    void mo28215o() {
        this.f10244e = mo28145c();
        this.f10241b = this.f10242c;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: c */
    boolean mo28219c(View view) {
        return this.f10242c >= m28364q().m32723r(view) && m28364q().m32726o(view) < this.f10244e;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: b */
    Rect mo28220b(View view) {
        int A = this.f10244e + m28376A();
        Rect rect = new Rect(this.f10244e, this.f10241b - m28375B(), A, this.f10241b);
        this.f10244e = rect.right;
        return rect;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: d */
    public void mo28218d(View view) {
        if (this.f10244e == mo28145c() || this.f10244e + m28376A() <= mo28147a()) {
            this.f10244e = m28364q().m32724q(view);
        } else {
            this.f10244e = mo28145c();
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
        return mo28147a() - this.f10244e;
    }

    /* compiled from: RTLUpLayouter.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.b.z$a */
    /* loaded from: classes.dex */
    public static final class C1575a extends AbstractLayouter.AbstractC1561a {
        private C1575a() {
        }

        @NonNull
        /* renamed from: c */
        public RTLUpLayouter mo28212a() {
            return new RTLUpLayouter(this);
        }
    }
}
