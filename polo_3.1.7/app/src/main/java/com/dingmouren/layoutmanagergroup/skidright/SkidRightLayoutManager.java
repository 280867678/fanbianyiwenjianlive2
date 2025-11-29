package com.dingmouren.layoutmanagergroup.skidright;

import android.support.v4.view.ViewCompat;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import e.h.a.a.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class SkidRightLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1246a;

    /* renamed from: b  reason: collision with root package name */
    public int f1247b;

    /* renamed from: c  reason: collision with root package name */
    public int f1248c;

    /* renamed from: d  reason: collision with root package name */
    public int f1249d;

    /* renamed from: e  reason: collision with root package name */
    public float f1250e;

    /* renamed from: f  reason: collision with root package name */
    public float f1251f;

    /* renamed from: g  reason: collision with root package name */
    public int f1252g;

    /* renamed from: h  reason: collision with root package name */
    public SkidRightSnapHelper f1253h;

    public int a(int i2, float f2) {
        if (!this.f1246a) {
            return -1;
        }
        int i3 = this.f1249d;
        int i4 = this.f1247b;
        if (i3 % i4 == 0) {
            return -1;
        }
        float f3 = (i3 * 1.0f) / i4;
        return d(((int) (i2 > 0 ? f3 + f2 : f3 + (1.0f - f2))) - 1);
    }

    public final void b(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        view.measure(View.MeasureSpec.makeMeasureSpec((this.f1247b - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec((this.f1248c - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, AntiCollisionHashMap.MAXIMUM_CAPACITY));
    }

    public int c(int i2) {
        return (this.f1247b * (e(i2) + 1)) - this.f1249d;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return true;
    }

    public int d(int i2) {
        return (this.f1252g - 1) - i2;
    }

    public int e(int i2) {
        return (this.f1252g - 1) - i2;
    }

    public final int f(int i2) {
        return Math.min(Math.max(this.f1247b, i2), this.f1252g * this.f1247b);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f1253h.attachToRecyclerView(recyclerView);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.getItemCount() != 0 && !state.isPreLayout()) {
            removeAndRecycleAllViews(recycler);
            if (!this.f1246a) {
                this.f1248c = c();
                this.f1247b = (int) (this.f1248c / this.f1250e);
                this.f1246a = true;
            }
            this.f1252g = getItemCount();
            this.f1249d = f(this.f1249d);
            a(recycler);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i3 = this.f1249d + i2;
        this.f1249d = f(i3);
        a(recycler);
        return (this.f1249d - i3) + i2;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i2) {
        if (i2 > 0 && i2 < this.f1252g) {
            this.f1249d = this.f1247b * (e(i2) + 1);
            requestLayout();
        }
    }

    public int c() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public void a(RecyclerView.Recycler recycler) {
        int i2;
        int i3;
        int i4;
        int floor = (int) Math.floor(this.f1249d / this.f1247b);
        int i5 = this.f1249d;
        int i6 = this.f1247b;
        int i7 = i5 % i6;
        float f2 = i7 * 1.0f;
        float f3 = f2 / i6;
        int b2 = b();
        ArrayList arrayList = new ArrayList();
        int i8 = floor - 1;
        int i9 = b2 - this.f1247b;
        int i10 = 1;
        while (true) {
            if (i8 < 0) {
                i2 = floor;
                i3 = b2;
                i4 = 0;
                break;
            }
            double b3 = (b() - this.f1247b) / 2;
            double pow = Math.pow(this.f1251f, i10);
            Double.isNaN(b3);
            double d2 = b3 * pow;
            double d3 = i9;
            double d4 = f3;
            Double.isNaN(d4);
            Double.isNaN(d3);
            int i11 = (int) (d3 - (d4 * d2));
            double d5 = i10 - 1;
            double pow2 = Math.pow(this.f1251f, d5);
            i2 = floor;
            double d6 = 1.0f - ((1.0f - this.f1251f) * f3);
            Double.isNaN(d6);
            float f4 = (float) (pow2 * d6);
            i3 = b2;
            a aVar = new a(i11, f4, f3, (i11 * 1.0f) / i3);
            i4 = 0;
            arrayList.add(0, aVar);
            Double.isNaN(d3);
            int i12 = (int) (d3 - d2);
            if (i12 <= 0) {
                double d7 = i12;
                Double.isNaN(d7);
                aVar.a((int) (d7 + d2));
                aVar.b(0.0f);
                aVar.a(aVar.b() / i3);
                aVar.c((float) Math.pow(this.f1251f, d5));
                break;
            }
            i8--;
            i10++;
            i9 = i12;
            b2 = i3;
            floor = i2;
        }
        if (i2 < this.f1252g) {
            int i13 = i3 - i7;
            a aVar2 = new a(i13, 1.0f, f2 / this.f1247b, (i13 * 1.0f) / i3);
            aVar2.c();
            arrayList.add(aVar2);
        } else {
            i2--;
        }
        int size = arrayList.size();
        int i14 = i2 - (size - 1);
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int e2 = e(getPosition(childAt));
            if (e2 > i2 || e2 < i14) {
                removeAndRecycleView(childAt, recycler);
            }
        }
        detachAndScrapAttachedViews(recycler);
        while (i4 < size) {
            a(recycler.getViewForPosition(d(i14 + i4)), (a) arrayList.get(i4));
            i4++;
        }
    }

    public int b() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public final void a(View view, a aVar) {
        addView(view);
        b(view);
        int a2 = (int) ((this.f1247b * (1.0f - aVar.a())) / 2.0f);
        int paddingTop = getPaddingTop();
        layoutDecoratedWithMargins(view, aVar.b() - a2, paddingTop, (aVar.b() + this.f1247b) - a2, paddingTop + this.f1248c);
        ViewCompat.setScaleX(view, aVar.a());
        ViewCompat.setScaleY(view, aVar.a());
    }
}
