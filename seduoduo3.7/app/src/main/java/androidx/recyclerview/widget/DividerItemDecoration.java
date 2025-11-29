package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class DividerItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public static final int[] f5053a = {16843284};

    /* renamed from: b */
    public Drawable f5054b;

    /* renamed from: c */
    public int f5055c;

    /* renamed from: d */
    public final Rect f5056d;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /* renamed from: a */
    public void mo14724a(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (recyclerView.getLayoutManager() != null && this.f5054b != null) {
            if (this.f5055c == 1) {
                m37849d(canvas, recyclerView);
            } else {
                m37850c(canvas, recyclerView);
            }
        }
    }

    /* renamed from: c */
    public final void m37850c(Canvas canvas, RecyclerView recyclerView) {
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
            recyclerView.getLayoutManager().m37335c(childAt, this.f5056d);
            int round = this.f5056d.right + Math.round(childAt.getTranslationX());
            this.f5054b.setBounds(round - this.f5054b.getIntrinsicWidth(), i2, round, i);
            this.f5054b.draw(canvas);
        }
        canvas.restore();
    }

    /* renamed from: d */
    public final void m37849d(Canvas canvas, RecyclerView recyclerView) {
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
            recyclerView.m37552a(childAt, this.f5056d);
            int round = this.f5056d.bottom + Math.round(childAt.getTranslationY());
            this.f5054b.setBounds(i2, round - this.f5054b.getIntrinsicHeight(), i, round);
            this.f5054b.draw(canvas);
        }
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /* renamed from: a */
    public void mo8803a(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        Drawable drawable = this.f5054b;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.f5055c == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }
}
