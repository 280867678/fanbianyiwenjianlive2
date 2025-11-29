package com.zhouwei.mzbanner;

import android.content.Context;
import android.support.p019v4.view.ViewPager;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes5.dex */
public class CustomViewPager extends ViewPager {

    /* renamed from: a */
    private ArrayList<Integer> f55481a = new ArrayList<>();

    /* renamed from: b */
    private SparseArray<Integer> f55482b = new SparseArray<>();

    public CustomViewPager(Context context) {
        super(context);
        m18285a();
    }

    public CustomViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m18285a();
    }

    /* renamed from: a */
    private void m18285a() {
        setClipToPadding(false);
        setOverScrollMode(2);
    }

    @Override // android.support.p019v4.view.ViewPager, android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (i2 == 0 || this.f55482b.size() != i) {
            this.f55481a.clear();
            this.f55482b.clear();
            int a = m18284a(this);
            for (int i3 = 0; i3 < i; i3++) {
                int abs = Math.abs(a - m18284a(getChildAt(i3)));
                if (this.f55482b.get(abs) != null) {
                    abs++;
                }
                this.f55481a.add(Integer.valueOf(abs));
                this.f55482b.append(abs, Integer.valueOf(i3));
            }
            Collections.sort(this.f55481a);
        }
        return this.f55482b.get(this.f55481a.get((i - 1) - i2).intValue()).intValue();
    }

    /* renamed from: a */
    private int m18284a(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr[0] + (view.getWidth() / 2);
    }
}
