package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.j */
/* loaded from: classes.dex */
public class DividerItemDecoration extends RecyclerView.AbstractC0810f {

    /* renamed from: a */
    public static final int f6572a = 0;

    /* renamed from: b */
    public static final int f6573b = 1;

    /* renamed from: c */
    private static final String f6574c = "DividerItem";

    /* renamed from: d */
    private static final int[] f6575d = {16843284};

    /* renamed from: e */
    private Drawable f6576e;

    /* renamed from: f */
    private int f6577f;

    /* renamed from: g */
    private final Rect f6578g = new Rect();

    public DividerItemDecoration(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f6575d);
        this.f6576e = obtainStyledAttributes.getDrawable(0);
        if (this.f6576e == null) {
            Log.w(f6574c, "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()");
        }
        obtainStyledAttributes.recycle();
        m32160a(i);
    }

    /* renamed from: a */
    public void m32160a(int i) {
        if (i == 0 || i == 1) {
            this.f6577f = i;
            return;
        }
        throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
    }

    /* renamed from: a */
    public void m32159a(@NonNull Drawable drawable) {
        if (drawable != null) {
            this.f6576e = drawable;
            return;
        }
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0810f
    /* renamed from: a */
    public void mo9188a(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0829r rVar) {
        if (recyclerView.getLayoutManager() != null && this.f6576e != null) {
            if (this.f6577f == 1) {
                m32158c(canvas, recyclerView);
            } else {
                m32157d(canvas, recyclerView);
            }
        }
    }

    /* renamed from: c */
    private void m32158c(Canvas canvas, RecyclerView recyclerView) {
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
            recyclerView.m32976a(childAt, this.f6578g);
            int round = this.f6578g.bottom + Math.round(childAt.getTranslationY());
            this.f6576e.setBounds(i2, round - this.f6576e.getIntrinsicHeight(), i, round);
            this.f6576e.draw(canvas);
        }
        canvas.restore();
    }

    /* renamed from: d */
    private void m32157d(Canvas canvas, RecyclerView recyclerView) {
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
            recyclerView.getLayoutManager().m32790a(childAt, this.f6578g);
            int round = this.f6578g.right + Math.round(childAt.getTranslationX());
            this.f6576e.setBounds(round - this.f6576e.getIntrinsicWidth(), i2, round, i);
            this.f6576e.draw(canvas);
        }
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0810f
    /* renamed from: a */
    public void mo6142a(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0829r rVar) {
        Drawable drawable = this.f6576e;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.f6577f == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }
}
