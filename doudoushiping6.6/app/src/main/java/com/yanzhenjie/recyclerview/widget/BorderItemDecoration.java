package com.yanzhenjie.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0237k;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;

/* loaded from: classes5.dex */
public class BorderItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    static final /* synthetic */ boolean f54991a = !BorderItemDecoration.class.desiredAssertionStatus();

    /* renamed from: b */
    private final int f54992b;

    /* renamed from: c */
    private final int f54993c;

    /* renamed from: d */
    private final C17305b f54994d;

    public BorderItemDecoration(@AbstractC0237k int i) {
        this(i, 4, 4);
    }

    public BorderItemDecoration(@AbstractC0237k int i, int i2, int i3) {
        this.f54992b = Math.round(i2 / 2.0f);
        this.f54993c = Math.round(i3 / 2.0f);
        this.f54994d = new C17304a(i, this.f54992b, this.f54993c);
    }

    @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@AbstractC0208af Rect rect, @AbstractC0208af View view, @AbstractC0208af RecyclerView recyclerView, @AbstractC0208af RecyclerView.State state) {
        int i = this.f54992b;
        int i2 = this.f54993c;
        rect.set(i, i2, i, i2);
    }

    @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
    public void onDraw(@AbstractC0208af Canvas canvas, @AbstractC0208af RecyclerView recyclerView, @AbstractC0208af RecyclerView.State state) {
        canvas.save();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (f54991a || layoutManager != null) {
            int childCount = layoutManager.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = layoutManager.getChildAt(i);
                this.f54994d.m18830a(childAt, canvas);
                this.f54994d.m18829b(childAt, canvas);
                this.f54994d.m18828c(childAt, canvas);
                this.f54994d.m18827d(childAt, canvas);
            }
            canvas.restore();
            return;
        }
        throw new AssertionError();
    }
}
