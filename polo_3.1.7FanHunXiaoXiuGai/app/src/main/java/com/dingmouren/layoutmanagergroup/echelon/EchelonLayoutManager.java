package com.dingmouren.layoutmanagergroup.echelon;

import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import java.util.ArrayList;
import p067e.p162h.p163a.p164a.ItemViewInfo;

/* loaded from: classes.dex */
public class EchelonLayoutManager extends RecyclerView.LayoutManager {

    /* renamed from: a */
    public int f1980a;

    /* renamed from: b */
    public int f1981b;

    /* renamed from: c */
    public int f1982c;

    /* renamed from: d */
    public int f1983d;

    /* renamed from: e */
    public float f1984e;

    /* renamed from: a */
    public final void m19933a(RecyclerView.Recycler recycler) {
        int i;
        int i2;
        float f;
        EchelonLayoutManager echelonLayoutManager;
        EchelonLayoutManager echelonLayoutManager2 = this;
        if (getItemCount() != 0) {
            int floor = (int) Math.floor(echelonLayoutManager2.f1983d / echelonLayoutManager2.f1981b);
            int c = m19930c();
            int i3 = echelonLayoutManager2.f1981b;
            int i4 = c - i3;
            int i5 = echelonLayoutManager2.f1983d % i3;
            float f2 = i5 * 1.0f;
            float f3 = f2 / i3;
            ArrayList arrayList = new ArrayList();
            int i6 = floor - 1;
            int i7 = i6;
            int i8 = 1;
            while (true) {
                if (i7 < 0) {
                    i = floor;
                    i2 = i5;
                    f = f2;
                    echelonLayoutManager = echelonLayoutManager2;
                    i = i6;
                    break;
                }
                double c2 = (m19930c() - echelonLayoutManager2.f1981b) / 2;
                i = i6;
                double pow = Math.pow(0.8d, i8);
                Double.isNaN(c2);
                double d = c2 * pow;
                double d2 = i4;
                double d3 = f3;
                Double.isNaN(d3);
                Double.isNaN(d2);
                int i9 = (int) (d2 - (d3 * d));
                echelonLayoutManager = this;
                i2 = i5;
                f = f2;
                double d4 = i8 - 1;
                double pow2 = Math.pow(echelonLayoutManager.f1984e, d4);
                i = floor;
                double d5 = 1.0f - ((1.0f - echelonLayoutManager.f1984e) * f3);
                Double.isNaN(d5);
                ItemViewInfo aVar = new ItemViewInfo(i9, (float) (pow2 * d5), f3, (i9 * 1.0f) / m19930c());
                arrayList.add(0, aVar);
                Double.isNaN(d2);
                int i10 = (int) (d2 - d);
                if (i10 <= 0) {
                    double d6 = i10;
                    Double.isNaN(d6);
                    aVar.m8847a((int) (d6 + d));
                    aVar.m8845b(0.0f);
                    aVar.m8848a(aVar.m8846b() / m19930c());
                    aVar.m8843c((float) Math.pow(echelonLayoutManager.f1984e, d4));
                    break;
                }
                i7--;
                i8++;
                echelonLayoutManager2 = echelonLayoutManager;
                i6 = i;
                i5 = i2;
                f2 = f;
                i4 = i10;
                floor = i;
            }
            if (i < echelonLayoutManager.f1982c) {
                int c3 = m19930c() - i2;
                ItemViewInfo aVar2 = new ItemViewInfo(c3, 1.0f, f / echelonLayoutManager.f1981b, (c3 * 1.0f) / m19930c());
                aVar2.m8844c();
                arrayList.add(aVar2);
            }
            int size = arrayList.size();
            int i11 = i - (size - 1);
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = echelonLayoutManager.getChildAt(childCount);
                int position = echelonLayoutManager.getPosition(childAt);
                if (position > i || position < i11) {
                    echelonLayoutManager.removeAndRecycleView(childAt, recycler);
                }
            }
            detachAndScrapAttachedViews(recycler);
            for (int i12 = 0; i12 < size; i12++) {
                View viewForPosition = recycler.getViewForPosition(i11 + i12);
                ItemViewInfo aVar3 = (ItemViewInfo) arrayList.get(i12);
                echelonLayoutManager.addView(viewForPosition);
                echelonLayoutManager.m19931b(viewForPosition);
                int b = (m19932b() - echelonLayoutManager.f1980a) / 2;
                layoutDecoratedWithMargins(viewForPosition, b, aVar3.m8846b(), b + echelonLayoutManager.f1980a, aVar3.m8846b() + echelonLayoutManager.f1981b);
                viewForPosition.setPivotX(viewForPosition.getWidth() / 2);
                viewForPosition.setPivotY(0.0f);
                viewForPosition.setScaleX(aVar3.m8849a());
                viewForPosition.setScaleY(aVar3.m8849a());
            }
        }
    }

    /* renamed from: b */
    public final void m19931b(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(this.f1980a, AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(this.f1981b, AntiCollisionHashMap.MAXIMUM_CAPACITY));
    }

    /* renamed from: c */
    public int m19930c() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return true;
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.getItemCount() != 0 && !state.isPreLayout()) {
            removeAndRecycleAllViews(recycler);
            this.f1980a = (int) (m19932b() * 0.87f);
            this.f1981b = (int) (this.f1980a * 1.46f);
            this.f1982c = getItemCount();
            this.f1983d = Math.min(Math.max(this.f1981b, this.f1983d), this.f1982c * this.f1981b);
            m19933a(recycler);
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i2 = this.f1983d;
        int i3 = i2 + i;
        this.f1983d = Math.min(Math.max(this.f1981b, i2 + i), this.f1982c * this.f1981b);
        m19933a(recycler);
        return (this.f1983d - i3) + i;
    }

    /* renamed from: b */
    public int m19932b() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }
}
