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
import com.monter.scrollpiker.C5087R;

/* loaded from: classes2.dex */
public class ScrollPickerView extends RecyclerView {

    /* renamed from: a */
    private Runnable f28597a;

    /* renamed from: b */
    private Paint f28598b;

    /* renamed from: c */
    private int f28599c;

    /* renamed from: d */
    private int f28600d;

    /* renamed from: e */
    private int f28601e;

    /* renamed from: f */
    private int f28602f;

    /* renamed from: g */
    private int f28603g;

    /* renamed from: h */
    private boolean f28604h;

    public ScrollPickerView(@NonNull Context context) {
        this(context, null);
    }

    public ScrollPickerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrollPickerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m12323d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void addOnScrollListener(@NonNull RecyclerView.AbstractC0946j jVar) {
        super.addOnScrollListener(jVar);
    }

    /* renamed from: a */
    public void m12332a(Canvas canvas) {
        if (this.f28599c > 0) {
            int width = ((getWidth() / 2) - (this.f28600d / 2)) - ScreenUtil.m12311a(5);
            int a = this.f28600d + width + ScreenUtil.m12311a(5);
            float f = width;
            int i = this.f28602f;
            float f2 = a;
            canvas.drawLine(f, i, f2, i, this.f28598b);
            int i2 = this.f28603g;
            canvas.drawLine(f, i2, f2, i2, this.f28598b);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m12332a(canvas);
        if (!this.f28604h) {
            this.f28604h = true;
            ((LinearLayoutManager) getLayoutManager()).scrollToPositionWithOffset(getItemSelectedOffset(), 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrolled(int i, int i2) {
        super.onScrolled(i, i2);
    }

    /* renamed from: a */
    private void m12333a() {
        if (this.f28598b == null) {
            this.f28598b = new Paint();
            this.f28598b.setColor(getLineColor());
            this.f28598b.setStrokeWidth(ScreenUtil.m12312a(1.0f));
        }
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

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            m12325c();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
        m12327b();
        setMeasuredDimension(this.f28600d, this.f28599c * getVisibleItemNumber());
    }

    /* renamed from: b */
    private void m12327b() {
        if (getChildCount() > 0) {
            if (this.f28599c == 0) {
                this.f28599c = getChildAt(0).getMeasuredHeight();
            }
            if (this.f28600d == 0) {
                this.f28600d = getChildAt(0).getMeasuredWidth();
            }
            if (this.f28602f == 0 || this.f28603g == 0) {
                this.f28602f = this.f28599c * getItemSelectedOffset();
                this.f28603g = this.f28599c * (getItemSelectedOffset() + 1);
            }
        }
    }

    /* renamed from: c */
    private void m12325c() {
        this.f28601e = getScrollYDistance();
        postDelayed(this.f28597a, 30L);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
    }

    /* renamed from: d */
    private void m12323d() {
        m12321e();
        this.f28597a = new Runnable() { // from class: com.monter.scrollpiker.piker.ScrollPickerView.1
            @Override // java.lang.Runnable
            public void run() {
                int i;
                if (ScrollPickerView.this.f28601e != ScrollPickerView.this.getScrollYDistance()) {
                    ScrollPickerView scrollPickerView = ScrollPickerView.this;
                    scrollPickerView.f28601e = scrollPickerView.getScrollYDistance();
                    ScrollPickerView scrollPickerView2 = ScrollPickerView.this;
                    scrollPickerView2.postDelayed(scrollPickerView2.f28597a, 30L);
                } else if (ScrollPickerView.this.f28599c > 0 && (i = ScrollPickerView.this.f28601e % ScrollPickerView.this.f28599c) != 0) {
                    if (i >= ScrollPickerView.this.f28599c / 2) {
                        ScrollPickerView scrollPickerView3 = ScrollPickerView.this;
                        scrollPickerView3.smoothScrollBy(0, scrollPickerView3.f28599c - i);
                    } else if (i < ScrollPickerView.this.f28599c / 2) {
                        ScrollPickerView.this.smoothScrollBy(0, -i);
                    }
                }
            }
        };
    }

    private int getVisibleItemNumber() {
        IPickerViewOperation bVar = (IPickerViewOperation) getAdapter();
        if (bVar != null) {
            return bVar.mo12295b();
        }
        return 3;
    }

    private int getItemSelectedOffset() {
        IPickerViewOperation bVar = (IPickerViewOperation) getAdapter();
        if (bVar != null) {
            return bVar.mo12306a();
        }
        return 1;
    }

    private int getLineColor() {
        IPickerViewOperation bVar = (IPickerViewOperation) getAdapter();
        if (bVar == null || bVar.mo12292c() == 0) {
            return getResources().getColor(C5087R.color.colorPrimary);
        }
        return bVar.mo12292c();
    }

    /* renamed from: a */
    private void m12330a(View view, boolean z) {
        IPickerViewOperation bVar = (IPickerViewOperation) getAdapter();
        if (bVar != null) {
            bVar.mo12303a(view, z);
        }
    }

    /* renamed from: a */
    private void m12331a(View view, int i) {
        IPickerViewOperation bVar = (IPickerViewOperation) getAdapter();
        if (bVar != null) {
            bVar.mo12304a(view, i);
        }
    }

    /* renamed from: e */
    private void m12321e() {
        IPickerViewOperation bVar = (IPickerViewOperation) getAdapter();
        addOnScrollListener(new RecyclerView.AbstractC0946j() { // from class: com.monter.scrollpiker.piker.ScrollPickerView.2
            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0946j
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (i == 0) {
                    ScrollPickerView.this.m12319f();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m12319f() {
        int itemCount = getAdapter().getItemCount();
        int childCount = getChildCount();
        Log.d("ScrollPickerView", "childCount = " + childCount);
        Log.d("ScrollPickerView", "itemCount = " + itemCount);
        for (int i = 0; i < childCount; i++) {
            float top2 = getChildAt(i).getTop() + (this.f28599c / 2);
            if (this.f28602f < top2 && top2 < this.f28603g) {
                int childLayoutPosition = getChildLayoutPosition(getChildAt(i));
                Log.d("ScrollPickerView", "childLayoutPosition = " + childLayoutPosition);
                m12331a(getChildAt(i), childLayoutPosition + (-2));
            }
            m12330a(getChildAt(i), ((float) this.f28602f) < top2 && top2 < ((float) this.f28603g));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m12333a();
    }
}
