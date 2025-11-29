package com.dingmouren.layoutmanagergroup.echelon;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import e.h.a.a.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class EchelonLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: a  reason: collision with root package name */
    public int f1233a;

    /* renamed from: b  reason: collision with root package name */
    public int f1234b;

    /* renamed from: c  reason: collision with root package name */
    public int f1235c;

    /* renamed from: d  reason: collision with root package name */
    public int f1236d;

    /* renamed from: e  reason: collision with root package name */
    public float f1237e;

    public final void a(RecyclerView.Recycler recycler) {
        int i2;
        int i3;
        float f2;
        EchelonLayoutManager echelonLayoutManager;
        EchelonLayoutManager echelonLayoutManager2 = this;
        if (getItemCount() != 0) {
            int floor = (int) Math.floor(echelonLayoutManager2.f1236d / echelonLayoutManager2.f1234b);
            int c2 = c();
            int i4 = echelonLayoutManager2.f1234b;
            int i5 = c2 - i4;
            int i6 = echelonLayoutManager2.f1236d % i4;
            float f3 = i6 * 1.0f;
            float f4 = f3 / i4;
            ArrayList arrayList = new ArrayList();
            int i7 = floor - 1;
            int i8 = i7;
            int i9 = 1;
            while (true) {
                if (i8 < 0) {
                    i2 = floor;
                    i3 = i6;
                    f2 = f3;
                    echelonLayoutManager = echelonLayoutManager2;
                    i2 = i7;
                    break;
                }
                double c3 = (c() - echelonLayoutManager2.f1234b) / 2;
                i2 = i7;
                double pow = Math.pow(0.8d, i9);
                Double.isNaN(c3);
                double d2 = c3 * pow;
                double d3 = i5;
                double d4 = f4;
                Double.isNaN(d4);
                Double.isNaN(d3);
                int i10 = (int) (d3 - (d4 * d2));
                echelonLayoutManager = this;
                i3 = i6;
                f2 = f3;
                double d5 = i9 - 1;
                double pow2 = Math.pow(echelonLayoutManager.f1237e, d5);
                i2 = floor;
                double d6 = 1.0f - ((1.0f - echelonLayoutManager.f1237e) * f4);
                Double.isNaN(d6);
                a aVar = new a(i10, (float) (pow2 * d6), f4, (i10 * 1.0f) / c());
                arrayList.add(0, aVar);
                Double.isNaN(d3);
                int i11 = (int) (d3 - d2);
                if (i11 <= 0) {
                    double d7 = i11;
                    Double.isNaN(d7);
                    aVar.a((int) (d7 + d2));
                    aVar.b(0.0f);
                    aVar.a(aVar.b() / c());
                    aVar.c((float) Math.pow(echelonLayoutManager.f1237e, d5));
                    break;
                }
                i8--;
                i9++;
                echelonLayoutManager2 = echelonLayoutManager;
                i7 = i2;
                i6 = i3;
                f3 = f2;
                i5 = i11;
                floor = i2;
            }
            if (i2 < echelonLayoutManager.f1235c) {
                int c4 = c() - i3;
                a aVar2 = new a(c4, 1.0f, f2 / echelonLayoutManager.f1234b, (c4 * 1.0f) / c());
                aVar2.c();
                arrayList.add(aVar2);
            }
            int size = arrayList.size();
            int i12 = i2 - (size - 1);
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = echelonLayoutManager.getChildAt(childCount);
                int position = echelonLayoutManager.getPosition(childAt);
                if (position > i2 || position < i12) {
                    echelonLayoutManager.removeAndRecycleView(childAt, recycler);
                }
            }
            detachAndScrapAttachedViews(recycler);
            for (int i13 = 0; i13 < size; i13++) {
                View viewForPosition = recycler.getViewForPosition(i12 + i13);
                a aVar3 = (a) arrayList.get(i13);
                echelonLayoutManager.addView(viewForPosition);
                echelonLayoutManager.b(viewForPosition);
                int b2 = (b() - echelonLayoutManager.f1233a) / 2;
                layoutDecoratedWithMargins(viewForPosition, b2, aVar3.b(), b2 + echelonLayoutManager.f1233a, aVar3.b() + echelonLayoutManager.f1234b);
                viewForPosition.setPivotX(viewForPosition.getWidth() / 2);
                viewForPosition.setPivotY(0.0f);
                viewForPosition.setScaleX(aVar3.a());
                viewForPosition.setScaleY(aVar3.a());
            }
        }
    }

    public final void b(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(this.f1233a, AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(this.f1234b, AntiCollisionHashMap.MAXIMUM_CAPACITY));
    }

    public int c() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return true;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.getItemCount() != 0 && !state.isPreLayout()) {
            removeAndRecycleAllViews(recycler);
            this.f1233a = (int) (b() * 0.87f);
            this.f1234b = (int) (this.f1233a * 1.46f);
            this.f1235c = getItemCount();
            this.f1236d = Math.min(Math.max(this.f1234b, this.f1236d), this.f1235c * this.f1234b);
            a(recycler);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i3 = this.f1236d;
        int i4 = i3 + i2;
        this.f1236d = Math.min(Math.max(this.f1234b, i3 + i2), this.f1235c * this.f1234b);
        a(recycler);
        return (this.f1236d - i4) + i2;
    }

    public int b() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }
}
