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
public class C4798a extends RecyclerView.AbstractC0810f {

    /* renamed from: a */
    public static final int f26807a = 0;

    /* renamed from: b */
    public static final int f26808b = 1;

    /* renamed from: c */
    private static final String f26809c = "DividerItem";

    /* renamed from: d */
    private static final int[] f26810d = {16843284};

    /* renamed from: e */
    private Drawable f26811e;

    /* renamed from: f */
    private int f26812f;

    /* renamed from: g */
    private final Rect f26813g = new Rect();

    public C4798a(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f26810d);
        this.f26811e = obtainStyledAttributes.getDrawable(0);
        if (this.f26811e == null) {
            Log.w(f26809c, "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()");
        }
        obtainStyledAttributes.recycle();
        m9189a(i);
    }

    /* renamed from: a */
    public void m9189a(int i) {
        if (i == 0 || i == 1) {
            this.f26812f = i;
            return;
        }
        throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
    }

    /* renamed from: a */
    public void m9187a(@NonNull Drawable drawable) {
        if (drawable != null) {
            this.f26811e = drawable;
            return;
        }
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0810f
    /* renamed from: a */
    public void mo9188a(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0829r rVar) {
        if (recyclerView.getLayoutManager() != null && this.f26811e != null) {
            if (this.f26812f == 1) {
                m9186c(canvas, recyclerView);
            } else {
                m9185d(canvas, recyclerView);
            }
        }
    }

    /* renamed from: c */
    private void m9186c(Canvas canvas, RecyclerView recyclerView) {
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
            recyclerView.m32976a(childAt, this.f26813g);
            int round = this.f26813g.bottom + Math.round(childAt.getTranslationY());
            this.f26811e.setBounds(i2, round - this.f26811e.getIntrinsicHeight(), i, round);
            this.f26811e.draw(canvas);
        }
        canvas.restore();
    }

    /* renamed from: d */
    private void m9185d(Canvas canvas, RecyclerView recyclerView) {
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
            recyclerView.getLayoutManager().m32790a(childAt, this.f26813g);
            int round = this.f26813g.right + Math.round(childAt.getTranslationX());
            this.f26811e.setBounds(round - this.f26811e.getIntrinsicWidth(), i2, round, i);
            this.f26811e.draw(canvas);
        }
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0810f
    /* renamed from: a */
    public void mo6142a(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0829r rVar) {
        Drawable drawable = this.f26811e;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.f26812f == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }
}
