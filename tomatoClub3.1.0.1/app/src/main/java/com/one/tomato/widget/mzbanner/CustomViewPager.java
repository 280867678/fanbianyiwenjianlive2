package com.one.tomato.widget.mzbanner;

import android.content.Context;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public class CustomViewPager extends ViewPager {
    private ArrayList<Integer> a = new ArrayList<>();
    private SparseArray<Integer> b = new SparseArray<>();

    public CustomViewPager(Context context) {
        super(context);
        a();
    }

    private void a() {
        setClipToPadding(false);
        setOverScrollMode(2);
    }

    @Override // android.support.v4.view.ViewPager, android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (i2 == 0 || this.b.size() != i) {
            this.a.clear();
            this.b.clear();
            int a = a(this);
            for (int i3 = 0; i3 < i; i3++) {
                int abs = Math.abs(a - a(getChildAt(i3)));
                if (this.b.get(abs) != null) {
                    abs++;
                }
                this.a.add(Integer.valueOf(abs));
                this.b.append(abs, Integer.valueOf(i3));
            }
            Collections.sort(this.a);
        }
        return this.b.get(this.a.get((i - 1) - i2).intValue()).intValue();
    }

    private int a(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr[0] + (view.getWidth() / 2);
    }

    public CustomViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }
}
