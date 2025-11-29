package com.slzhibo.library.p018ui.view.divider;

import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.support.p004v7.widget.RecyclerView;
import android.view.ViewTreeObserver;

/* renamed from: com.slzhibo.library.ui.view.divider.RecyclerViewCornerRadius */
/* loaded from: classes2.dex */
public class RecyclerViewCornerRadius extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public RectF f7736a;

    /* renamed from: b */
    public Path f7737b;

    /* renamed from: c */
    public int f7738c = 0;

    /* renamed from: d */
    public int f7739d = 0;

    /* renamed from: e */
    public int f7740e = 0;

    /* renamed from: f */
    public int f7741f = 0;

    /* renamed from: com.slzhibo.library.ui.view.divider.RecyclerViewCornerRadius$a */
    /* loaded from: classes2.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC2794a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        public final /* synthetic */ RecyclerView f7742b;

        public ViewTreeObserver$OnGlobalLayoutListenerC2794a(RecyclerView recyclerView) {
            this.f7742b = recyclerView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            RecyclerViewCornerRadius.this.f7736a = new RectF(0.0f, 0.0f, this.f7742b.getMeasuredWidth(), this.f7742b.getMeasuredHeight());
            RecyclerViewCornerRadius.this.f7737b = new Path();
            RecyclerViewCornerRadius.this.f7737b.reset();
            RecyclerViewCornerRadius.this.f7737b.addRoundRect(RecyclerViewCornerRadius.this.f7736a, new float[]{RecyclerViewCornerRadius.this.f7738c, RecyclerViewCornerRadius.this.f7738c, RecyclerViewCornerRadius.this.f7739d, RecyclerViewCornerRadius.this.f7739d, RecyclerViewCornerRadius.this.f7740e, RecyclerViewCornerRadius.this.f7740e, 0.0f, 0.0f}, Path.Direction.CCW);
            this.f7742b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.divider.RecyclerViewCornerRadius$b */
    /* loaded from: classes2.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC2795b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        public final /* synthetic */ RecyclerView f7744b;

        public ViewTreeObserver$OnGlobalLayoutListenerC2795b(RecyclerView recyclerView) {
            this.f7744b = recyclerView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            RecyclerViewCornerRadius.this.f7736a = new RectF(0.0f, 0.0f, this.f7744b.getMeasuredWidth(), this.f7744b.getMeasuredHeight());
            RecyclerViewCornerRadius.this.f7737b = new Path();
            RecyclerViewCornerRadius.this.f7737b.reset();
            RecyclerViewCornerRadius.this.f7737b.addRoundRect(RecyclerViewCornerRadius.this.f7736a, new float[]{RecyclerViewCornerRadius.this.f7738c, RecyclerViewCornerRadius.this.f7738c, RecyclerViewCornerRadius.this.f7739d, RecyclerViewCornerRadius.this.f7739d, RecyclerViewCornerRadius.this.f7740e, RecyclerViewCornerRadius.this.f7740e, RecyclerViewCornerRadius.this.f7741f, RecyclerViewCornerRadius.this.f7741f}, Path.Direction.CCW);
            this.f7744b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        canvas.clipRect(this.f7736a);
        if (Build.VERSION.SDK_INT >= 28) {
            canvas.clipPath(this.f7737b);
        } else {
            canvas.clipPath(this.f7737b, Region.Op.REPLACE);
        }
    }

    /* renamed from: b */
    public void m14628b(RecyclerView recyclerView) {
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC2794a(recyclerView));
    }

    /* renamed from: a */
    public void m14632a(RecyclerView recyclerView) {
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC2795b(recyclerView));
    }

    /* renamed from: a */
    public void m14633a(int i) {
        this.f7738c = i;
        this.f7739d = i;
        this.f7740e = i;
        this.f7741f = i;
    }
}
