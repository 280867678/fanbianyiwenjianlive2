package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.p036v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;

/* renamed from: android.support.v7.widget.ak */
/* loaded from: classes.dex */
public class DividerItemDecoration extends RecyclerView.AbstractC0657h {

    /* renamed from: a */
    private static final int[] f3848a = {16843284};

    /* renamed from: b */
    private Drawable f3849b;

    /* renamed from: c */
    private int f3850c;

    /* renamed from: d */
    private final Rect f3851d = new Rect();

    public DividerItemDecoration(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f3848a);
        this.f3849b = obtainStyledAttributes.getDrawable(0);
        if (this.f3849b == null) {
            Log.w("DividerItem", "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()");
        }
        obtainStyledAttributes.recycle();
        m22308a(i);
    }

    /* renamed from: a */
    public void m22308a(int i) {
        if (i == 0 || i == 1) {
            this.f3850c = i;
            return;
        }
        throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
    }

    /* renamed from: a */
    public void m22306a(Drawable drawable) {
        if (drawable != null) {
            this.f3849b = drawable;
            return;
        }
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0657h
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0678u uVar) {
        if (recyclerView.getLayoutManager() != null && this.f3849b != null) {
            if (this.f3850c == 1) {
                m22307a(canvas, recyclerView);
            } else {
                m22305b(canvas, recyclerView);
            }
        }
    }

    /* renamed from: a */
    private void m22307a(Canvas canvas, RecyclerView recyclerView) {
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
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            recyclerView.getDecoratedBoundsWithMargins(childAt, this.f3851d);
            int round = this.f3851d.bottom + Math.round(childAt.getTranslationY());
            this.f3849b.setBounds(i2, round - this.f3849b.getIntrinsicHeight(), i, round);
            this.f3849b.draw(canvas);
        }
        canvas.restore();
    }

    /* renamed from: b */
    private void m22305b(Canvas canvas, RecyclerView recyclerView) {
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
            recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.f3851d);
            int round = this.f3851d.right + Math.round(childAt.getTranslationX());
            this.f3849b.setBounds(round - this.f3849b.getIntrinsicWidth(), i2, round, i);
            this.f3849b.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0657h
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0678u uVar) {
        Drawable drawable = this.f3849b;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.f3850c == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }
}
