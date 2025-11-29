package com.monter.scrollpiker.piker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.monter.scrollpiker.R;

/* loaded from: classes2.dex */
public class ScrollPickerView extends RecyclerView {
    private Runnable o0;
    private Paint p0;
    private int q0;
    private int r0;
    private int s0;
    private int t0;
    private int u0;
    private boolean v0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            if (ScrollPickerView.this.s0 != ScrollPickerView.this.getScrollYDistance()) {
                ScrollPickerView scrollPickerView = ScrollPickerView.this;
                scrollPickerView.s0 = scrollPickerView.getScrollYDistance();
                ScrollPickerView scrollPickerView2 = ScrollPickerView.this;
                scrollPickerView2.postDelayed(scrollPickerView2.o0, 30L);
            } else if (ScrollPickerView.this.q0 > 0 && (i = ScrollPickerView.this.s0 % ScrollPickerView.this.q0) != 0) {
                if (i >= ScrollPickerView.this.q0 / 2) {
                    ScrollPickerView scrollPickerView3 = ScrollPickerView.this;
                    scrollPickerView3.smoothScrollBy(0, scrollPickerView3.q0 - i);
                } else if (i < ScrollPickerView.this.q0 / 2) {
                    ScrollPickerView.this.smoothScrollBy(0, -i);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b extends RecyclerView.q {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0) {
                ScrollPickerView.this.b();
            }
        }
    }

    public ScrollPickerView(@NonNull Context context) {
        this(context, null);
    }

    private void f() {
        this.s0 = getScrollYDistance();
        postDelayed(this.o0, 30L);
    }

    private int getItemSelectedOffset() {
        com.monter.scrollpiker.piker.b bVar = (com.monter.scrollpiker.piker.b) getAdapter();
        if (bVar != null) {
            return bVar.a();
        }
        return 1;
    }

    private int getLineColor() {
        com.monter.scrollpiker.piker.b bVar = (com.monter.scrollpiker.piker.b) getAdapter();
        if (bVar == null || bVar.b() == 0) {
            return getResources().getColor(R.color.colorPrimary);
        }
        return bVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getScrollYDistance() {
        int findFirstVisibleItemPosition;
        View findViewByPosition;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) getLayoutManager();
        if (linearLayoutManager == null || (findViewByPosition = linearLayoutManager.findViewByPosition((findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()))) == null) {
            return 0;
        }
        return (findFirstVisibleItemPosition * findViewByPosition.getHeight()) - findViewByPosition.getTop();
    }

    private int getVisibleItemNumber() {
        com.monter.scrollpiker.piker.b bVar = (com.monter.scrollpiker.piker.b) getAdapter();
        if (bVar != null) {
            return bVar.c();
        }
        return 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void addOnScrollListener(@NonNull RecyclerView.q qVar) {
        super.addOnScrollListener(qVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a(canvas);
        if (!this.v0) {
            this.v0 = true;
            ((LinearLayoutManager) getLayoutManager()).scrollToPositionWithOffset(getItemSelectedOffset(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
        e();
        setMeasuredDimension(this.r0, this.q0 * getVisibleItemNumber());
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrolled(int i, int i2) {
        super.onScrolled(i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            f();
        }
        return super.onTouchEvent(motionEvent);
    }

    public ScrollPickerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        int itemCount = getAdapter().getItemCount();
        int childCount = getChildCount();
        Log.d("ScrollPickerView", "childCount = " + childCount);
        Log.d("ScrollPickerView", "itemCount = " + itemCount);
        for (int i = 0; i < childCount; i++) {
            float top2 = getChildAt(i).getTop() + (this.q0 / 2);
            if (this.t0 < top2 && top2 < this.u0) {
                int childLayoutPosition = getChildLayoutPosition(getChildAt(i));
                Log.d("ScrollPickerView", "childLayoutPosition = " + childLayoutPosition);
                a(getChildAt(i), childLayoutPosition + (-2));
            }
            a(getChildAt(i), ((float) this.t0) < top2 && top2 < ((float) this.u0));
        }
    }

    private void c() {
        if (this.p0 == null) {
            this.p0 = new Paint();
            this.p0.setColor(getLineColor());
            this.p0.setStrokeWidth(e.a(1.0f));
        }
    }

    private void d() {
        a();
        this.o0 = new a();
    }

    private void e() {
        if (getChildCount() > 0) {
            if (this.q0 == 0) {
                this.q0 = getChildAt(0).getMeasuredHeight();
            }
            if (this.r0 == 0) {
                this.r0 = getChildAt(0).getMeasuredWidth();
            }
            if (this.t0 == 0 || this.u0 == 0) {
                this.t0 = this.q0 * getItemSelectedOffset();
                this.u0 = this.q0 * (getItemSelectedOffset() + 1);
            }
        }
    }

    public ScrollPickerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        d();
    }

    public void a(Canvas canvas) {
        if (this.q0 > 0) {
            int width = ((getWidth() / 2) - (this.r0 / 2)) - e.a(5);
            int a2 = this.r0 + width + e.a(5);
            float f = width;
            int i = this.t0;
            float f2 = a2;
            canvas.drawLine(f, i, f2, i, this.p0);
            int i2 = this.u0;
            canvas.drawLine(f, i2, f2, i2, this.p0);
        }
    }

    private void a(View view, boolean z) {
        com.monter.scrollpiker.piker.b bVar = (com.monter.scrollpiker.piker.b) getAdapter();
        if (bVar != null) {
            bVar.a(view, z);
        }
    }

    private void a(View view, int i) {
        com.monter.scrollpiker.piker.b bVar = (com.monter.scrollpiker.piker.b) getAdapter();
        if (bVar != null) {
            bVar.a(view, i);
        }
    }

    private void a() {
        com.monter.scrollpiker.piker.b bVar = (com.monter.scrollpiker.piker.b) getAdapter();
        addOnScrollListener(new b());
    }
}
