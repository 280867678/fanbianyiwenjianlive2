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
import com.monter.scrollpiker.C4698R;

/* loaded from: classes2.dex */
public class ScrollPickerView extends RecyclerView {

    /* renamed from: al */
    private Runnable f26401al;

    /* renamed from: am */
    private Paint f26402am;

    /* renamed from: an */
    private int f26403an;

    /* renamed from: ao */
    private int f26404ao;

    /* renamed from: ap */
    private int f26405ap;

    /* renamed from: aq */
    private int f26406aq;

    /* renamed from: ar */
    private int f26407ar;

    /* renamed from: as */
    private boolean f26408as;

    public ScrollPickerView(@NonNull Context context) {
        this(context, null);
    }

    public ScrollPickerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrollPickerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m9920H();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    /* renamed from: a */
    public void mo9914a(@NonNull RecyclerView.AbstractC0819k kVar) {
        super.mo9914a(kVar);
    }

    /* renamed from: a */
    public void m9917a(Canvas canvas) {
        if (this.f26403an > 0) {
            int width = ((getWidth() / 2) - (this.f26404ao / 2)) - ScreenUtil.m9897a(5);
            int a = this.f26404ao + width + ScreenUtil.m9897a(5);
            float f = width;
            int i = this.f26406aq;
            float f2 = a;
            canvas.drawLine(f, i, f2, i, this.f26402am);
            int i2 = this.f26407ar;
            canvas.drawLine(f, i2, f2, i2, this.f26402am);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m9917a(canvas);
        if (!this.f26408as) {
            this.f26408as = true;
            ((LinearLayoutManager) getLayoutManager()).m33071b(getItemSelectedOffset(), 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    /* renamed from: i */
    public void mo9907i(int i, int i2) {
        super.mo9907i(i, i2);
    }

    /* renamed from: E */
    private void m9923E() {
        if (this.f26402am == null) {
            this.f26402am = new Paint();
            this.f26402am.setColor(getLineColor());
            this.f26402am.setStrokeWidth(ScreenUtil.m9898a(1.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getScrollYDistance() {
        int t;
        View c;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) getLayoutManager();
        if (linearLayoutManager == null || (c = linearLayoutManager.mo11873c((t = linearLayoutManager.m33039t()))) == null) {
            return 0;
        }
        return (t * c.getHeight()) - c.getTop();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            m9921G();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
        m9922F();
        setMeasuredDimension(this.f26404ao, this.f26403an * getVisibleItemNumber());
    }

    /* renamed from: F */
    private void m9922F() {
        if (getChildCount() > 0) {
            if (this.f26403an == 0) {
                this.f26403an = getChildAt(0).getMeasuredHeight();
            }
            if (this.f26404ao == 0) {
                this.f26404ao = getChildAt(0).getMeasuredWidth();
            }
            if (this.f26406aq == 0 || this.f26407ar == 0) {
                this.f26406aq = this.f26403an * getItemSelectedOffset();
                this.f26407ar = this.f26403an * (getItemSelectedOffset() + 1);
            }
        }
    }

    /* renamed from: G */
    private void m9921G() {
        this.f26405ap = getScrollYDistance();
        postDelayed(this.f26401al, 30L);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    /* renamed from: m */
    public void mo9906m(int i) {
        super.mo9906m(i);
    }

    /* renamed from: H */
    private void m9920H() {
        m9919I();
        this.f26401al = new Runnable() { // from class: com.monter.scrollpiker.piker.ScrollPickerView.1
            @Override // java.lang.Runnable
            public void run() {
                int i;
                if (ScrollPickerView.this.f26405ap != ScrollPickerView.this.getScrollYDistance()) {
                    ScrollPickerView scrollPickerView = ScrollPickerView.this;
                    scrollPickerView.f26405ap = scrollPickerView.getScrollYDistance();
                    ScrollPickerView scrollPickerView2 = ScrollPickerView.this;
                    scrollPickerView2.postDelayed(scrollPickerView2.f26401al, 30L);
                } else if (ScrollPickerView.this.f26403an > 0 && (i = ScrollPickerView.this.f26405ap % ScrollPickerView.this.f26403an) != 0) {
                    if (i >= ScrollPickerView.this.f26403an / 2) {
                        ScrollPickerView scrollPickerView3 = ScrollPickerView.this;
                        scrollPickerView3.m32951b(0, scrollPickerView3.f26403an - i);
                    } else if (i < ScrollPickerView.this.f26403an / 2) {
                        ScrollPickerView.this.m32951b(0, -i);
                    }
                }
            }
        };
    }

    private int getVisibleItemNumber() {
        IPickerViewOperation bVar = (IPickerViewOperation) getAdapter();
        if (bVar != null) {
            return bVar.mo9881b();
        }
        return 3;
    }

    private int getItemSelectedOffset() {
        IPickerViewOperation bVar = (IPickerViewOperation) getAdapter();
        if (bVar != null) {
            return bVar.mo9892a();
        }
        return 1;
    }

    private int getLineColor() {
        IPickerViewOperation bVar = (IPickerViewOperation) getAdapter();
        if (bVar == null || bVar.mo9878c() == 0) {
            return getResources().getColor(C4698R.color.colorPrimary);
        }
        return bVar.mo9878c();
    }

    /* renamed from: a */
    private void m9915a(View view, boolean z) {
        IPickerViewOperation bVar = (IPickerViewOperation) getAdapter();
        if (bVar != null) {
            bVar.mo9889a(view, z);
        }
    }

    /* renamed from: a */
    private void m9916a(View view, int i) {
        IPickerViewOperation bVar = (IPickerViewOperation) getAdapter();
        if (bVar != null) {
            bVar.mo9890a(view, i);
        }
    }

    /* renamed from: I */
    private void m9919I() {
        IPickerViewOperation bVar = (IPickerViewOperation) getAdapter();
        mo9914a(new RecyclerView.AbstractC0819k() { // from class: com.monter.scrollpiker.piker.ScrollPickerView.2
            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0819k
            /* renamed from: a */
            public void mo9905a(@NonNull RecyclerView recyclerView, int i) {
                super.mo9905a(recyclerView, i);
                if (i == 0) {
                    ScrollPickerView.this.m9918J();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m9918J() {
        int itemCount = getAdapter().getItemCount();
        int childCount = getChildCount();
        Log.d("ScrollPickerView", "childCount = " + childCount);
        Log.d("ScrollPickerView", "itemCount = " + itemCount);
        for (int i = 0; i < childCount; i++) {
            float top2 = getChildAt(i).getTop() + (this.f26403an / 2);
            if (this.f26406aq < top2 && top2 < this.f26407ar) {
                int h = m32911h(getChildAt(i));
                Log.d("ScrollPickerView", "childLayoutPosition = " + h);
                m9916a(getChildAt(i), h + (-2));
            }
            m9915a(getChildAt(i), ((float) this.f26406aq) < top2 && top2 < ((float) this.f26407ar));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m9923E();
    }
}
