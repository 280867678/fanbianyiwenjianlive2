package com.niming.framework.widget.dialog;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: DividerItemDecoration.java */
/* loaded from: classes2.dex */
public class a extends RecyclerView.l {

    /* renamed from: d  reason: collision with root package name */
    public static final int f8359d = 0;
    public static final int e = 1;
    private static final String f = "DividerItem";
    private static final int[] g = {16843284};

    /* renamed from: a  reason: collision with root package name */
    private Drawable f8360a;

    /* renamed from: b  reason: collision with root package name */
    private int f8361b;

    /* renamed from: c  reason: collision with root package name */
    private final Rect f8362c = new Rect();

    public a(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(g);
        this.f8360a = obtainStyledAttributes.getDrawable(0);
        if (this.f8360a == null) {
            Log.w(f, "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()");
        }
        obtainStyledAttributes.recycle();
        a(i);
    }

    private void b(Canvas canvas, RecyclerView recyclerView) {
        int i;
        int i2;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            i2 = recyclerView.getPaddingLeft();
            i = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(i2, recyclerView.getPaddingTop(), i, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            i = recyclerView.getWidth();
            i2 = 0;
        }
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount - 1; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            recyclerView.getDecoratedBoundsWithMargins(childAt, this.f8362c);
            int round = this.f8362c.bottom + Math.round(childAt.getTranslationY());
            this.f8360a.setBounds(i2, round - this.f8360a.getIntrinsicHeight(), i, round);
            this.f8360a.draw(canvas);
        }
        canvas.restore();
    }

    public void a(int i) {
        if (i == 0 || i == 1) {
            this.f8361b = i;
            return;
        }
        throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        Drawable drawable = this.f8360a;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.f8361b == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.x xVar) {
        if (recyclerView.getLayoutManager() != null && this.f8360a != null) {
            if (this.f8361b == 1) {
                b(canvas, recyclerView);
            } else {
                a(canvas, recyclerView);
            }
        }
    }

    public void a(@NonNull Drawable drawable) {
        if (drawable != null) {
            this.f8360a = drawable;
            return;
        }
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    private void a(Canvas canvas, RecyclerView recyclerView) {
        int i;
        int i2;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            i2 = recyclerView.getPaddingTop();
            i = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), i2, recyclerView.getWidth() - recyclerView.getPaddingRight(), i);
        } else {
            i = recyclerView.getHeight();
            i2 = 0;
        }
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.f8362c);
            int round = this.f8362c.right + Math.round(childAt.getTranslationX());
            this.f8360a.setBounds(round - this.f8360a.getIntrinsicWidth(), i2, round, i);
            this.f8360a.draw(canvas);
        }
        canvas.restore();
    }
}
