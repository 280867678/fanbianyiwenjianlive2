package com.kwad.components.core.page.recycle;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes6.dex */
public class b extends g {

    /* renamed from: a  reason: collision with root package name */
    private Rect f2719a;

    /* renamed from: b  reason: collision with root package name */
    private int f2720b;
    private int c;
    private boolean d;
    private int e;
    private a f;
    private boolean g;
    private boolean h;

    /* loaded from: classes6.dex */
    public interface a {
        boolean a();
    }

    public b(Context context) {
        this(context, null);
    }

    public b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public b(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = Integer.MIN_VALUE;
        this.h = false;
    }

    private void a() {
        Rect rect = this.f2719a;
        if (rect == null) {
            this.f2719a = new Rect();
        } else {
            rect.setEmpty();
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0) {
                this.f2719a.union(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
            }
        }
    }

    private void a(int i, int i2) {
        a(i, getHeight(), 0);
    }

    private void a(int i, int i2, int i3) {
        while (true) {
            if (this.e == Integer.MIN_VALUE) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                this.e = iArr[1];
            }
            int a2 = f.a(this).a();
            int b2 = f.a(this).b();
            if (a2 == -1 || b2 == -1) {
                return;
            }
            if (i >= a2 && i <= b2) {
                int i4 = i - a2;
                if (getChildCount() <= i4) {
                    return;
                }
                int[] iArr2 = new int[2];
                getChildAt(i4).getLocationOnScreen(iArr2);
                scrollBy(0, (iArr2[1] - this.e) - i3);
                return;
            } else if (i > b2) {
                scrollBy(0, i2);
                a(i, i2, i3);
                return;
            } else {
                scrollBy(0, -i2);
            }
        }
    }

    private void b() {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter instanceof d) {
            ((d) adapter).a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f2720b != 0) {
            a();
            Rect rect = this.f2719a;
            if (rect != null && !rect.isEmpty()) {
                canvas.save();
                canvas.clipRect(this.f2719a);
                canvas.drawColor(this.f2720b);
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.g) {
            return false;
        }
        if (motionEvent.getAction() == 0 && this.h) {
            stopScroll();
        }
        a aVar = this.f;
        if (aVar != null && aVar.a()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int i3 = this.c;
        if (i3 > 0 && i3 < size) {
            i2 = View.MeasureSpec.makeMeasureSpec(this.c, View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.g) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(int i) {
        if (this.d) {
            a(i, 0);
        } else {
            super.scrollToPosition(i);
        }
    }

    public void setDisableScroll(boolean z) {
        this.g = z;
    }

    public void setDownStop(boolean z) {
        this.h = z;
    }

    public void setIgnoreTouchSwipeHandler(a aVar) {
        this.f = aVar;
    }

    public void setUnderneathColor(int i) {
        this.f2720b = i;
        a();
        invalidate();
    }

    public void setUseCustomScrollToPosition(boolean z) {
        this.d = z;
    }
}
