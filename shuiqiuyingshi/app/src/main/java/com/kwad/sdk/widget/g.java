package com.kwad.sdk.widget;

import android.view.View;
import android.view.ViewTreeObserver;
import com.kwad.sdk.utils.bb;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a */
    private final View f3805a;

    /* renamed from: b */
    private final i f3806b;
    private final bb c;
    private final int d;
    private boolean f;
    private boolean g;
    private ViewTreeObserver.OnScrollChangedListener i;
    private float e = 0.1f;
    private boolean h = true;

    public g(View view, i iVar) {
        this.f3805a = view;
        this.f3806b = iVar;
        this.c = new bb(view);
        this.d = com.kwad.sdk.utils.j.c(view.getContext());
    }

    private void e() {
        if (this.h) {
            f();
        }
    }

    private void f() {
        if (h()) {
            g();
            return;
        }
        j();
        i();
    }

    public void g() {
        j();
        i iVar = this.f3806b;
        if (iVar != null) {
            iVar.a(this.f3805a);
        }
    }

    public boolean h() {
        return this.c.a() && ((float) Math.abs(this.c.f3734a.height() - this.f3805a.getHeight())) <= ((float) this.f3805a.getHeight()) * (1.0f - this.e) && this.f3805a.getHeight() > 0 && this.f3805a.getWidth() > 0 && this.c.f3734a.bottom > 0 && this.c.f3734a.top < this.d;
    }

    private void i() {
        if (this.i == null) {
            this.i = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.kwad.sdk.widget.g.1
                {
                    g.this = this;
                }

                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    if (g.this.h()) {
                        g.this.g();
                    }
                }
            };
            ViewTreeObserver viewTreeObserver = this.f3805a.getViewTreeObserver();
            if (viewTreeObserver == null) {
                return;
            }
            viewTreeObserver.addOnScrollChangedListener(this.i);
        }
    }

    private void j() {
        if (this.i == null) {
            return;
        }
        try {
            ViewTreeObserver viewTreeObserver = this.f3805a.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnScrollChangedListener(this.i);
            }
            this.i = null;
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
        }
    }

    public final float a() {
        return this.e;
    }

    public final void a(float f) {
        this.e = f;
    }

    public final void a(int i, int i2, int i3, int i4) {
        this.g = false;
        if (this.f || (i3 | i4) != 0 || (i | i2) == 0) {
            return;
        }
        this.g = true;
        this.f = true;
    }

    public final void a(boolean z) {
        this.h = z;
    }

    public final void b() {
        if (this.g) {
            e();
        }
    }

    public final void c() {
        i();
    }

    public final void d() {
        j();
        this.f = false;
    }
}
