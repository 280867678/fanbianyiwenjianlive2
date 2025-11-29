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
/* renamed from: com.niming.framework.widget.dialog.a */
/* loaded from: classes2.dex */
public class C5203a extends RecyclerView.AbstractC0937e {

    /* renamed from: a */
    public static final int f29042a = 0;

    /* renamed from: b */
    public static final int f29043b = 1;

    /* renamed from: c */
    private static final String f29044c = "DividerItem";

    /* renamed from: d */
    private static final int[] f29045d = {16843284};

    /* renamed from: e */
    private Drawable f29046e;

    /* renamed from: f */
    private int f29047f;

    /* renamed from: g */
    private final Rect f29048g = new Rect();

    public C5203a(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f29045d);
        this.f29046e = obtainStyledAttributes.getDrawable(0);
        if (this.f29046e == null) {
            Log.w(f29044c, "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()");
        }
        obtainStyledAttributes.recycle();
        m11544a(i);
    }

    /* renamed from: a */
    public void m11544a(int i) {
        if (i == 0 || i == 1) {
            this.f29047f = i;
            return;
        }
        throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
    }

    /* renamed from: a */
    public void m11542a(@NonNull Drawable drawable) {
        if (drawable != null) {
            this.f29046e = drawable;
            return;
        }
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0937e
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0956q qVar) {
        if (recyclerView.getLayoutManager() != null && this.f29046e != null) {
            if (this.f29047f == 1) {
                m11543a(canvas, recyclerView);
            } else {
                m11541b(canvas, recyclerView);
            }
        }
    }

    /* renamed from: a */
    private void m11543a(Canvas canvas, RecyclerView recyclerView) {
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
            recyclerView.getDecoratedBoundsWithMargins(childAt, this.f29048g);
            int round = this.f29048g.bottom + Math.round(childAt.getTranslationY());
            this.f29046e.setBounds(i2, round - this.f29046e.getIntrinsicHeight(), i, round);
            this.f29046e.draw(canvas);
        }
        canvas.restore();
    }

    /* renamed from: b */
    private void m11541b(Canvas canvas, RecyclerView recyclerView) {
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
            recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.f29048g);
            int round = this.f29048g.right + Math.round(childAt.getTranslationX());
            this.f29046e.setBounds(round - this.f29046e.getIntrinsicWidth(), i2, round, i);
            this.f29046e.draw(canvas);
        }
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0937e
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0956q qVar) {
        Drawable drawable = this.f29046e;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.f29047f == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }
}
