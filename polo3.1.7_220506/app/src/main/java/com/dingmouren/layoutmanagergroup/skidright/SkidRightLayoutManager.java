package com.dingmouren.layoutmanagergroup.skidright;

import android.support.p001v4.view.ViewCompat;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import java.util.ArrayList;
import p067e.p162h.p163a.p164a.ItemViewInfo;

/* loaded from: classes.dex */
public class SkidRightLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: a */
    public boolean f1994a;

    /* renamed from: b */
    public int f1995b;

    /* renamed from: c */
    public int f1996c;

    /* renamed from: d */
    public int f1997d;

    /* renamed from: e */
    public float f1998e;

    /* renamed from: f */
    public float f1999f;

    /* renamed from: g */
    public int f2000g;

    /* renamed from: h */
    public SkidRightSnapHelper f2001h;

    /* renamed from: a */
    public int m19926a(int i, float f) {
        if (!this.f1994a) {
            return -1;
        }
        int i2 = this.f1997d;
        int i3 = this.f1995b;
        if (i2 % i3 == 0) {
            return -1;
        }
        float f2 = (i2 * 1.0f) / i3;
        return m19919d(((int) (i > 0 ? f2 + f : f2 + (1.0f - f))) - 1);
    }

    /* renamed from: b */
    public final void m19922b(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        view.measure(View.MeasureSpec.makeMeasureSpec((this.f1995b - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec((this.f1996c - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, AntiCollisionHashMap.MAXIMUM_CAPACITY));
    }

    /* renamed from: c */
    public int m19920c(int i) {
        return (this.f1995b * (m19918e(i) + 1)) - this.f1997d;
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return true;
    }

    /* renamed from: d */
    public int m19919d(int i) {
        return (this.f2000g - 1) - i;
    }

    /* renamed from: e */
    public int m19918e(int i) {
        return (this.f2000g - 1) - i;
    }

    /* renamed from: f */
    public final int m19917f(int i) {
        return Math.min(Math.max(this.f1995b, i), this.f2000g * this.f1995b);
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f2001h.attachToRecyclerView(recyclerView);
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.getItemCount() != 0 && !state.isPreLayout()) {
            removeAndRecycleAllViews(recycler);
            if (!this.f1994a) {
                this.f1996c = m19921c();
                this.f1995b = (int) (this.f1996c / this.f1998e);
                this.f1994a = true;
            }
            this.f2000g = getItemCount();
            this.f1997d = m19917f(this.f1997d);
            m19925a(recycler);
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i2 = this.f1997d + i;
        this.f1997d = m19917f(i2);
        m19925a(recycler);
        return (this.f1997d - i2) + i;
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        if (i > 0 && i < this.f2000g) {
            this.f1997d = this.f1995b * (m19918e(i) + 1);
            requestLayout();
        }
    }

    /* renamed from: c */
    public int m19921c() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    /* renamed from: a */
    public void m19925a(RecyclerView.Recycler recycler) {
        int i;
        int i2;
        int i3;
        int floor = (int) Math.floor(this.f1997d / this.f1995b);
        int i4 = this.f1997d;
        int i5 = this.f1995b;
        int i6 = i4 % i5;
        float f = i6 * 1.0f;
        float f2 = f / i5;
        int b = m19923b();
        ArrayList arrayList = new ArrayList();
        int i7 = floor - 1;
        int i8 = b - this.f1995b;
        int i9 = 1;
        while (true) {
            if (i7 < 0) {
                i = floor;
                i2 = b;
                i3 = 0;
                break;
            }
            double b2 = (m19923b() - this.f1995b) / 2;
            double pow = Math.pow(this.f1999f, i9);
            Double.isNaN(b2);
            double d = b2 * pow;
            double d2 = i8;
            double d3 = f2;
            Double.isNaN(d3);
            Double.isNaN(d2);
            int i10 = (int) (d2 - (d3 * d));
            double d4 = i9 - 1;
            double pow2 = Math.pow(this.f1999f, d4);
            i = floor;
            double d5 = 1.0f - ((1.0f - this.f1999f) * f2);
            Double.isNaN(d5);
            float f3 = (float) (pow2 * d5);
            i2 = b;
            ItemViewInfo aVar = new ItemViewInfo(i10, f3, f2, (i10 * 1.0f) / i2);
            i3 = 0;
            arrayList.add(0, aVar);
            Double.isNaN(d2);
            int i11 = (int) (d2 - d);
            if (i11 <= 0) {
                double d6 = i11;
                Double.isNaN(d6);
                aVar.m8847a((int) (d6 + d));
                aVar.m8845b(0.0f);
                aVar.m8848a(aVar.m8846b() / i2);
                aVar.m8843c((float) Math.pow(this.f1999f, d4));
                break;
            }
            i7--;
            i9++;
            i8 = i11;
            b = i2;
            floor = i;
        }
        if (i < this.f2000g) {
            int i12 = i2 - i6;
            ItemViewInfo aVar2 = new ItemViewInfo(i12, 1.0f, f / this.f1995b, (i12 * 1.0f) / i2);
            aVar2.m8844c();
            arrayList.add(aVar2);
        } else {
            i--;
        }
        int size = arrayList.size();
        int i13 = i - (size - 1);
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int e = m19918e(getPosition(childAt));
            if (e > i || e < i13) {
                removeAndRecycleView(childAt, recycler);
            }
        }
        detachAndScrapAttachedViews(recycler);
        while (i3 < size) {
            m19924a(recycler.getViewForPosition(m19919d(i13 + i3)), (ItemViewInfo) arrayList.get(i3));
            i3++;
        }
    }

    /* renamed from: b */
    public int m19923b() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    /* renamed from: a */
    public final void m19924a(View view, ItemViewInfo aVar) {
        addView(view);
        m19922b(view);
        int a = (int) ((this.f1995b * (1.0f - aVar.m8849a())) / 2.0f);
        int paddingTop = getPaddingTop();
        layoutDecoratedWithMargins(view, aVar.m8846b() - a, paddingTop, (aVar.m8846b() + this.f1995b) - a, paddingTop + this.f1996c);
        ViewCompat.setScaleX(view, aVar.m8849a());
        ViewCompat.setScaleY(view, aVar.m8849a());
    }
}
