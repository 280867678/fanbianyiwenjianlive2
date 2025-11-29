package com.beloo.widget.chipslayoutmanager.p117b;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.b.w */
/* loaded from: classes.dex */
public class RTLDownLayouter extends AbstractLayouter {

    /* renamed from: f */
    private boolean f10342f;

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: m */
    boolean mo28217m() {
        return false;
    }

    private RTLDownLayouter(C1573a aVar) {
        super(aVar);
    }

    /* renamed from: D */
    public static C1573a m28231D() {
        return new C1573a();
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: n */
    void mo28216n() {
        if (!this.f10240a.isEmpty()) {
            if (!this.f10342f) {
                this.f10342f = true;
                m28367i().mo28150f(m28364q().m32746e((View) this.f10240a.get(0).second));
            }
            m28367i().mo28161a(this.f10240a);
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: o */
    void mo28215o() {
        this.f10243d = mo28147a();
        this.f10242c = this.f10241b;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: c */
    boolean mo28219c(View view) {
        return this.f10241b <= m28364q().m32725p(view) && m28364q().m32724q(view) > this.f10243d;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: b */
    Rect mo28220b(View view) {
        Rect rect = new Rect(this.f10243d - m28376A(), this.f10242c, this.f10243d, this.f10242c + m28375B());
        this.f10243d = rect.left;
        this.f10241b = Math.max(this.f10241b, rect.bottom);
        return rect;
    }

    @Override // com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter
    /* renamed from: d */
    public void mo28218d(View view) {
        this.f10242c = m28364q().m32725p(view);
        this.f10243d = m28364q().m32726o(view);
        this.f10241b = Math.max(this.f10241b, m28364q().m32723r(view));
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

    /* compiled from: RTLDownLayouter.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.b.w$a */
    /* loaded from: classes.dex */
    public static final class C1573a extends AbstractLayouter.AbstractC1561a {
        private C1573a() {
        }

        @NonNull
        /* renamed from: c */
        public RTLDownLayouter mo28212a() {
            return new RTLDownLayouter(this);
        }
    }
}
