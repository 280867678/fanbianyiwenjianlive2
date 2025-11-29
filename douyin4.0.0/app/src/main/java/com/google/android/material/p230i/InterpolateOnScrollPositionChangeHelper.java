package com.google.android.material.p230i;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import com.google.android.material.internal.Experimental;

@Experimental("The shapes API is currently experimental and subject to change")
/* renamed from: com.google.android.material.i.d */
/* loaded from: classes.dex */
public class InterpolateOnScrollPositionChangeHelper {

    /* renamed from: a */
    private View f24325a;

    /* renamed from: b */
    private MaterialShapeDrawable f24326b;

    /* renamed from: c */
    private ScrollView f24327c;

    /* renamed from: d */
    private final int[] f24328d = new int[2];

    /* renamed from: e */
    private final int[] f24329e = new int[2];

    /* renamed from: f */
    private final ViewTreeObserver.OnScrollChangedListener f24330f = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.material.i.d.1
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            InterpolateOnScrollPositionChangeHelper.this.m17425a();
        }
    };

    public InterpolateOnScrollPositionChangeHelper(View view, MaterialShapeDrawable eVar, ScrollView scrollView) {
        this.f24325a = view;
        this.f24326b = eVar;
        this.f24327c = scrollView;
    }

    /* renamed from: a */
    public void m17422a(MaterialShapeDrawable eVar) {
        this.f24326b = eVar;
    }

    /* renamed from: a */
    public void m17423a(ScrollView scrollView) {
        this.f24327c = scrollView;
    }

    /* renamed from: a */
    public void m17424a(ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.addOnScrollChangedListener(this.f24330f);
    }

    /* renamed from: b */
    public void m17421b(ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.removeOnScrollChangedListener(this.f24330f);
    }

    /* renamed from: a */
    public void m17425a() {
        ScrollView scrollView = this.f24327c;
        if (scrollView != null) {
            if (scrollView.getChildCount() != 0) {
                this.f24327c.getLocationInWindow(this.f24328d);
                this.f24327c.getChildAt(0).getLocationInWindow(this.f24329e);
                int top2 = (this.f24325a.getTop() - this.f24328d[1]) + this.f24329e[1];
                int height = this.f24325a.getHeight();
                int height2 = this.f24327c.getHeight();
                if (top2 < 0) {
                    this.f24326b.m17419a(Math.max(0.0f, Math.min(1.0f, (top2 / height) + 1.0f)));
                    this.f24325a.invalidate();
                    return;
                }
                int i = top2 + height;
                if (i > height2) {
                    this.f24326b.m17419a(Math.max(0.0f, Math.min(1.0f, 1.0f - ((i - height2) / height))));
                    this.f24325a.invalidate();
                } else if (this.f24326b.m17397d() != 1.0f) {
                    this.f24326b.m17419a(1.0f);
                    this.f24325a.invalidate();
                }
            } else {
                throw new IllegalStateException("Scroll bar must contain a child to calculate interpolation.");
            }
        }
    }
}
