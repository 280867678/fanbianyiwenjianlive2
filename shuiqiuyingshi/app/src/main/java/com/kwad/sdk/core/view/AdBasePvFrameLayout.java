package com.kwad.sdk.core.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import com.kwad.sdk.core.d.b;
import com.kwad.sdk.utils.bb;
import com.kwad.sdk.widget.j;

/* loaded from: classes6.dex */
public class AdBasePvFrameLayout extends AdBaseFrameLayout {
    private boolean c;
    private int e;
    private ViewTreeObserver.OnScrollChangedListener f;
    private ViewTreeObserver g;
    private bb h;
    private j i;

    /* renamed from: a  reason: collision with root package name */
    private long f3505a = 500;

    /* renamed from: b  reason: collision with root package name */
    private float f3506b = 0.1f;
    private boolean d = true;

    public AdBasePvFrameLayout(Context context) {
        super(context);
        a();
    }

    public AdBasePvFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public AdBasePvFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }

    private void a() {
        this.h = new bb(this);
        this.e = com.kwad.sdk.utils.j.c(getContext());
        this.d = true;
    }

    private void b() {
        if (this.d) {
            c();
        }
    }

    private void c() {
        if (d()) {
            j();
        } else {
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d() {
        return this.h.a() && ((float) Math.abs(this.h.f3734a.height() - getHeight())) <= ((float) getHeight()) * (1.0f - this.f3506b) && getHeight() > 0 && getWidth() > 0 && this.h.f3734a.bottom > 0 && this.h.f3734a.top < this.e;
    }

    private void e() {
        if (this.f == null) {
            this.f = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.kwad.sdk.core.view.AdBasePvFrameLayout.1
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    if (AdBasePvFrameLayout.this.d()) {
                        AdBasePvFrameLayout.this.j();
                    }
                }
            };
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            this.g = viewTreeObserver;
            if (viewTreeObserver == null) {
                return;
            }
            viewTreeObserver.addOnScrollChangedListener(this.f);
        }
    }

    private void f() {
        ViewTreeObserver viewTreeObserver;
        try {
            if (this.f != null && (viewTreeObserver = this.g) != null && viewTreeObserver.isAlive()) {
                this.g.removeOnScrollChangedListener(this.f);
            }
            this.f = null;
        } catch (Exception e) {
            b.a(e);
        }
    }

    protected final void j() {
        f();
        j jVar = this.i;
        if (jVar != null) {
            jVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f();
        this.c = false;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z = true;
        if (this.c || (i3 | i4) != 0 || (i | i2) == 0) {
            z = false;
        } else {
            this.c = true;
        }
        super.onSizeChanged(i, i2, i3, i4);
        if (z) {
            b();
        }
    }

    public void setCheckDefaultImpressionLogThreshold(float f) {
        this.f3506b = f;
    }

    public void setVisibleListener(j jVar) {
        this.i = jVar;
    }
}
