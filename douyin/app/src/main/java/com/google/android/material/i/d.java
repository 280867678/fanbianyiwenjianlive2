package com.google.android.material.i;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import com.google.android.material.internal.Experimental;

/* compiled from: InterpolateOnScrollPositionChangeHelper.java */
@Experimental("The shapes API is currently experimental and subject to change")
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private View f6873a;

    /* renamed from: b  reason: collision with root package name */
    private e f6874b;

    /* renamed from: c  reason: collision with root package name */
    private ScrollView f6875c;

    /* renamed from: d  reason: collision with root package name */
    private final int[] f6876d = new int[2];
    private final int[] e = new int[2];
    private final ViewTreeObserver.OnScrollChangedListener f = new a();

    /* compiled from: InterpolateOnScrollPositionChangeHelper.java */
    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnScrollChangedListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            d.this.a();
        }
    }

    public d(View view, e eVar, ScrollView scrollView) {
        this.f6873a = view;
        this.f6874b = eVar;
        this.f6875c = scrollView;
    }

    public void a(e eVar) {
        this.f6874b = eVar;
    }

    public void b(ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.removeOnScrollChangedListener(this.f);
    }

    public void a(ScrollView scrollView) {
        this.f6875c = scrollView;
    }

    public void a(ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.addOnScrollChangedListener(this.f);
    }

    public void a() {
        ScrollView scrollView = this.f6875c;
        if (scrollView != null) {
            if (scrollView.getChildCount() != 0) {
                this.f6875c.getLocationInWindow(this.f6876d);
                this.f6875c.getChildAt(0).getLocationInWindow(this.e);
                int top2 = (this.f6873a.getTop() - this.f6876d[1]) + this.e[1];
                int height = this.f6873a.getHeight();
                int height2 = this.f6875c.getHeight();
                if (top2 < 0) {
                    this.f6874b.a(Math.max(0.0f, Math.min(1.0f, (top2 / height) + 1.0f)));
                    this.f6873a.invalidate();
                    return;
                }
                int i = top2 + height;
                if (i > height2) {
                    this.f6874b.a(Math.max(0.0f, Math.min(1.0f, 1.0f - ((i - height2) / height))));
                    this.f6873a.invalidate();
                } else if (this.f6874b.a() != 1.0f) {
                    this.f6874b.a(1.0f);
                    this.f6873a.invalidate();
                }
            } else {
                throw new IllegalStateException("Scroll bar must contain a child to calculate interpolation.");
            }
        }
    }
}
