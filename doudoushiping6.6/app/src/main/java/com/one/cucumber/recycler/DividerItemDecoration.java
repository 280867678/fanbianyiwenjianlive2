package com.one.cucumber.recycler;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import java.util.Objects;

/* loaded from: classes4.dex */
public class DividerItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public static final int f30776a = 0;

    /* renamed from: b */
    public static final int f30777b = 1;

    /* renamed from: c */
    private static final int f30778c = 1;

    /* renamed from: d */
    private static final int[] f30779d = {16843284};

    /* renamed from: g */
    private Drawable f30782g;

    /* renamed from: h */
    private int f30783h;

    /* renamed from: i */
    private final int f30784i;

    /* renamed from: e */
    private boolean f30780e = false;

    /* renamed from: f */
    private boolean f30781f = false;

    /* renamed from: j */
    private final Rect f30785j = new Rect();

    public DividerItemDecoration(int i, @AbstractC0237k int i2, int i3) {
        this.f30783h = 1;
        this.f30782g = new ColorDrawable(i2);
        this.f30783h = Math.max(1, i);
        this.f30784i = i3;
    }

    public DividerItemDecoration(@AbstractC0208af Context context, @AbstractC0242p int i, int i2) {
        this.f30783h = 1;
        this.f30782g = (Drawable) Objects.requireNonNull(ContextCompat.getDrawable(context, i));
        this.f30783h = Math.max(1, this.f30782g.getIntrinsicHeight());
        this.f30784i = i2;
    }

    public DividerItemDecoration(@AbstractC0208af Context context, int i) {
        this.f30783h = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f30779d);
        this.f30782g = (Drawable) Objects.requireNonNull(obtainStyledAttributes.getDrawable(0));
        obtainStyledAttributes.recycle();
        this.f30783h = Math.max(1, this.f30782g.getIntrinsicHeight());
        this.f30784i = i;
    }

    /* renamed from: a */
    public boolean m40629a() {
        return this.f30780e;
    }

    /* renamed from: a */
    public DividerItemDecoration m40627a(boolean z) {
        this.f30780e = z;
        return this;
    }

    /* renamed from: b */
    public boolean m40626b() {
        return this.f30781f;
    }

    /* renamed from: b */
    public DividerItemDecoration m40624b(boolean z) {
        this.f30781f = z;
        return this;
    }

    @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (recyclerView.getLayoutManager() != null && this.f30782g != null) {
            if (this.f30784i == 1) {
                m40628a(canvas, recyclerView, state);
            } else {
                m40625b(canvas, recyclerView, state);
            }
        }
    }

    /* renamed from: a */
    private void m40628a(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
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
        int itemCount = state.getItemCount();
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            if (i3 != childCount - 1 || this.f30781f || recyclerView.getChildAdapterPosition(childAt) != itemCount - 1) {
                recyclerView.getDecoratedBoundsWithMargins(childAt, this.f30785j);
                if (i3 == 0 && this.f30780e && recyclerView.getChildAdapterPosition(childAt) == 0) {
                    this.f30782g.setBounds(i2, this.f30785j.top, i, this.f30785j.top + this.f30783h);
                    this.f30782g.draw(canvas);
                }
                int round = this.f30785j.bottom + Math.round(childAt.getTranslationY());
                this.f30782g.setBounds(i2, round - this.f30783h, i, round);
                this.f30782g.draw(canvas);
            }
        }
        canvas.restore();
    }

    /* renamed from: b */
    private void m40625b(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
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
        int itemCount = state.getItemCount();
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            if (i3 != childCount - 1 || this.f30781f || recyclerView.getChildAdapterPosition(childAt) != itemCount - 1) {
                recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.f30785j);
                if (i3 == 0 && this.f30780e && recyclerView.getChildAdapterPosition(childAt) == 0) {
                    this.f30782g.setBounds(this.f30785j.left, i2, this.f30785j.left + this.f30783h, i);
                    this.f30782g.draw(canvas);
                }
                int round = this.f30785j.right + Math.round(childAt.getTranslationX());
                this.f30782g.setBounds(round - this.f30783h, i2, round, i);
                this.f30782g.draw(canvas);
            }
        }
        canvas.restore();
    }

    @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i = 0;
        if (this.f30782g == null) {
            rect.set(0, 0, 0, 0);
            return;
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (this.f30784i == 1) {
            rect.left = 0;
            rect.right = 0;
            rect.top = (!this.f30780e || childAdapterPosition != 0) ? 0 : this.f30783h;
            if (this.f30781f || childAdapterPosition != state.getItemCount() - 1) {
                i = this.f30783h;
            }
            rect.bottom = i;
            return;
        }
        rect.top = 0;
        rect.bottom = 0;
        rect.left = (!this.f30780e || childAdapterPosition != 0) ? 0 : this.f30783h;
        if (this.f30781f || childAdapterPosition != state.getItemCount() - 1) {
            i = this.f30783h;
        }
        rect.right = i;
    }
}
