package com.slzhibo.library.ui.view.divider.decoration;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.annotation.ColorInt;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import p067e.slzhibo.library.ui.view.divider.decoration.Dp2Px;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import p067e.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;

/* renamed from: com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration */
/* loaded from: classes2.dex */
public abstract class Y_DividerItemDecoration extends RecyclerView.ItemDecoration {
    public Context context;
    public Paint mPaint = new Paint(1);

    public Y_DividerItemDecoration(Context context) {
        this.context = context;
        this.mPaint.setStyle(Paint.Style.FILL);
    }

    private void drawChildBottomHorizontal(View view, Canvas canvas, RecyclerView recyclerView, @ColorInt int i, int i2, int i3, int i4) {
        if (i3 <= 0) {
            i3 = -i2;
        }
        int i5 = i4 <= 0 ? i2 : -i4;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        int left = (view.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) + i3;
        int right = view.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i5;
        int bottom = view.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        this.mPaint.setColor(i);
        canvas.drawRect(left, bottom, right, i2 + bottom, this.mPaint);
    }

    private void drawChildLeftVertical(View view, Canvas canvas, RecyclerView recyclerView, @ColorInt int i, int i2, int i3, int i4) {
        if (i3 <= 0) {
            i3 = -i2;
        }
        int i5 = i4 <= 0 ? i2 : -i4;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        int top = (view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + i3;
        int bottom = view.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i5;
        int left = view.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        this.mPaint.setColor(i);
        canvas.drawRect(left - i2, top, left, bottom, this.mPaint);
    }

    private void drawChildRightVertical(View view, Canvas canvas, RecyclerView recyclerView, @ColorInt int i, int i2, int i3, int i4) {
        if (i3 <= 0) {
            i3 = -i2;
        }
        int i5 = i4 <= 0 ? i2 : -i4;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        int top = (view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + i3;
        int bottom = view.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i5;
        int right = view.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        this.mPaint.setColor(i);
        canvas.drawRect(right, top, i2 + right, bottom, this.mPaint);
    }

    private void drawChildTopHorizontal(View view, Canvas canvas, RecyclerView recyclerView, @ColorInt int i, int i2, int i3, int i4) {
        if (i3 <= 0) {
            i3 = -i2;
        }
        int i5 = i4 <= 0 ? i2 : -i4;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        int left = (view.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) + i3;
        int right = view.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i5;
        int top = view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        this.mPaint.setColor(i);
        canvas.drawRect(left, top - i2, right, top, this.mPaint);
    }

    @Nullable
    public abstract Y_Divider getDivider(int i);

    @Override // android.support.p004v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        Y_Divider divider = getDivider(((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition());
        if (divider == null) {
            divider = new Y_DividerBuilder().m3324a();
        }
        int i = 0;
        int a = divider.m3327b().m3315e() ? Dp2Px.m3329a(this.context, divider.m3327b().m3316d()) : 0;
        int a2 = divider.m3325d().m3315e() ? Dp2Px.m3329a(this.context, divider.m3325d().m3316d()) : 0;
        int a3 = divider.m3326c().m3315e() ? Dp2Px.m3329a(this.context, divider.m3326c().m3316d()) : 0;
        if (divider.m3328a().m3315e()) {
            i = Dp2Px.m3329a(this.context, divider.m3328a().m3316d());
        }
        rect.set(a, a2, a3, i);
    }

    @Override // android.support.p004v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            Y_Divider divider = getDivider(((RecyclerView.LayoutParams) childAt.getLayoutParams()).getViewLayoutPosition());
            if (divider == null) {
                super.onDraw(canvas, recyclerView, state);
                return;
            }
            if (divider.m3327b().m3315e()) {
                drawChildLeftVertical(childAt, canvas, recyclerView, divider.m3327b().m3319a(), Dp2Px.m3329a(this.context, divider.m3327b().m3316d()), Dp2Px.m3329a(this.context, divider.m3327b().m3317c()), Dp2Px.m3329a(this.context, divider.m3327b().m3318b()));
            }
            if (divider.m3325d().m3315e()) {
                drawChildTopHorizontal(childAt, canvas, recyclerView, divider.f18874b.m3319a(), Dp2Px.m3329a(this.context, divider.m3325d().m3316d()), Dp2Px.m3329a(this.context, divider.m3325d().m3317c()), Dp2Px.m3329a(this.context, divider.m3325d().m3318b()));
            }
            if (divider.m3326c().m3315e()) {
                drawChildRightVertical(childAt, canvas, recyclerView, divider.m3326c().m3319a(), Dp2Px.m3329a(this.context, divider.m3326c().m3316d()), Dp2Px.m3329a(this.context, divider.m3326c().m3317c()), Dp2Px.m3329a(this.context, divider.m3326c().m3318b()));
            }
            if (divider.m3328a().m3315e()) {
                drawChildBottomHorizontal(childAt, canvas, recyclerView, divider.m3328a().m3319a(), Dp2Px.m3329a(this.context, divider.m3328a().m3316d()), Dp2Px.m3329a(this.context, divider.m3328a().m3317c()), Dp2Px.m3329a(this.context, divider.m3328a().m3318b()));
            }
        }
    }
}
