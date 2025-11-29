package com.google.android.material.p210i;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import com.google.android.material.internal.Experimental;

@Experimental("The shapes API is currently experimental and subject to change")
/* renamed from: com.google.android.material.i.d */
/* loaded from: classes.dex */
public class InterpolateOnScrollPositionChangeHelper {

    /* renamed from: a */
    private View f22299a;

    /* renamed from: b */
    private MaterialShapeDrawable f22300b;

    /* renamed from: c */
    private ScrollView f22301c;

    /* renamed from: d */
    private final int[] f22302d = new int[2];

    /* renamed from: e */
    private final int[] f22303e = new int[2];

    /* renamed from: f */
    private final ViewTreeObserver.OnScrollChangedListener f22304f = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.material.i.d.1
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            InterpolateOnScrollPositionChangeHelper.this.m14840a();
        }
    };

    public InterpolateOnScrollPositionChangeHelper(View view, MaterialShapeDrawable eVar, ScrollView scrollView) {
        this.f22299a = view;
        this.f22300b = eVar;
        this.f22301c = scrollView;
    }

    /* renamed from: a */
    public void m14837a(MaterialShapeDrawable eVar) {
        this.f22300b = eVar;
    }

    /* renamed from: a */
    public void m14838a(ScrollView scrollView) {
        this.f22301c = scrollView;
    }

    /* renamed from: a */
    public void m14839a(ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.addOnScrollChangedListener(this.f22304f);
    }

    /* renamed from: b */
    public void m14836b(ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.removeOnScrollChangedListener(this.f22304f);
    }

    /* renamed from: a */
    public void m14840a() {
        ScrollView scrollView = this.f22301c;
        if (scrollView != null) {
            if (scrollView.getChildCount() != 0) {
                this.f22301c.getLocationInWindow(this.f22302d);
                this.f22301c.getChildAt(0).getLocationInWindow(this.f22303e);
                int top2 = (this.f22299a.getTop() - this.f22302d[1]) + this.f22303e[1];
                int height = this.f22299a.getHeight();
                int height2 = this.f22301c.getHeight();
                if (top2 < 0) {
                    this.f22300b.m14834a(Math.max(0.0f, Math.min(1.0f, (top2 / height) + 1.0f)));
                    this.f22299a.invalidate();
                    return;
                }
                int i = top2 + height;
                if (i > height2) {
                    this.f22300b.m14834a(Math.max(0.0f, Math.min(1.0f, 1.0f - ((i - height2) / height))));
                    this.f22299a.invalidate();
                } else if (this.f22300b.m14812d() != 1.0f) {
                    this.f22300b.m14834a(1.0f);
                    this.f22299a.invalidate();
                }
            } else {
                throw new IllegalStateException("Scroll bar must contain a child to calculate interpolation.");
            }
        }
    }
}
