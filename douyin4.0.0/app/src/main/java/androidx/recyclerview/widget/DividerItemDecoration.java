package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.j */
/* loaded from: classes.dex */
public class DividerItemDecoration extends RecyclerView.AbstractC0937e {

    /* renamed from: a */
    public static final int f7861a = 0;

    /* renamed from: b */
    public static final int f7862b = 1;

    /* renamed from: c */
    private static final String f7863c = "DividerItem";

    /* renamed from: d */
    private static final int[] f7864d = {16843284};

    /* renamed from: e */
    private Drawable f7865e;

    /* renamed from: f */
    private int f7866f;

    /* renamed from: g */
    private final Rect f7867g = new Rect();

    public DividerItemDecoration(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f7864d);
        this.f7865e = obtainStyledAttributes.getDrawable(0);
        if (this.f7865e == null) {
            Log.w(f7863c, "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()");
        }
        obtainStyledAttributes.recycle();
        m36213a(i);
    }

    /* renamed from: a */
    public void m36213a(int i) {
        if (i == 0 || i == 1) {
            this.f7866f = i;
            return;
        }
        throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
    }

    /* renamed from: a */
    public void m36211a(@NonNull Drawable drawable) {
        if (drawable != null) {
            this.f7865e = drawable;
            return;
        }
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    @Nullable
    /* renamed from: a */
    public Drawable m36214a() {
        return this.f7865e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0937e
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0956q qVar) {
        if (recyclerView.getLayoutManager() != null && this.f7865e != null) {
            if (this.f7866f == 1) {
                m36212a(canvas, recyclerView);
            } else {
                m36210b(canvas, recyclerView);
            }
        }
    }

    /* renamed from: a */
    private void m36212a(Canvas canvas, RecyclerView recyclerView) {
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
            recyclerView.getDecoratedBoundsWithMargins(childAt, this.f7867g);
            int round = this.f7867g.bottom + Math.round(childAt.getTranslationY());
            this.f7865e.setBounds(i2, round - this.f7865e.getIntrinsicHeight(), i, round);
            this.f7865e.draw(canvas);
        }
        canvas.restore();
    }

    /* renamed from: b */
    private void m36210b(Canvas canvas, RecyclerView recyclerView) {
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
            recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.f7867g);
            int round = this.f7867g.right + Math.round(childAt.getTranslationX());
            this.f7865e.setBounds(round - this.f7865e.getIntrinsicWidth(), i2, round, i);
            this.f7865e.draw(canvas);
        }
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0937e
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0956q qVar) {
        Drawable drawable = this.f7865e;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.f7866f == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }
}
