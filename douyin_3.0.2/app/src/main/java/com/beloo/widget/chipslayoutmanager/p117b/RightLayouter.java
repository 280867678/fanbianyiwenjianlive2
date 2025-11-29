package com.beloo.widget.chipslayoutmanager.p117b;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.b.aa */
/* loaded from: classes.dex */
public class RightLayouter extends AbstractLayouter {

    /* renamed from: f */
    private boolean f10283f;

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: m */
    boolean mo28217m() {
        return false;
    }

    private RightLayouter(C1563a aVar) {
        super(aVar);
    }

    /* renamed from: D */
    public static C1563a m28330D() {
        return new C1563a();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: b */
    Rect mo28220b(View view) {
        Rect rect = new Rect(this.f10244e, this.f10242c, this.f10244e + m28376A(), this.f10242c + m28375B());
        this.f10241b = rect.bottom;
        this.f10242c = this.f10241b;
        this.f10243d = Math.max(this.f10243d, rect.right);
        return rect;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: n */
    void mo28216n() {
        if (!this.f10240a.isEmpty()) {
            if (!this.f10283f) {
                this.f10283f = true;
                m28367i().mo28150f(m28364q().m32746e((View) this.f10240a.get(0).second));
            }
            m28367i().mo28161a(this.f10240a);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: o */
    void mo28215o() {
        this.f10244e = m28361z();
        this.f10242c = mo28144d();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: c */
    boolean mo28219c(View view) {
        return this.f10243d <= m28364q().m32726o(view) && m28364q().m32725p(view) < this.f10242c;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: d */
    void mo28218d(View view) {
        this.f10242c = m28364q().m32723r(view);
        this.f10244e = m28364q().m32726o(view);
        this.f10243d = Math.max(this.f10243d, m28364q().m32724q(view));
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
        return this.f10242c - mo28144d();
    }

    /* compiled from: RightLayouter.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.b.aa$a */
    /* loaded from: classes.dex */
    public static final class C1563a extends AbstractLayouter.AbstractC1561a {
        private C1563a() {
        }

        @NonNull
        /* renamed from: c */
        public RightLayouter mo28212a() {
            return new RightLayouter(this);
        }
    }
}
