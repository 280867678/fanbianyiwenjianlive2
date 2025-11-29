package com.wasai.apk.banner;

import android.content.Context;
import android.support.p025v4.view.ViewPager;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public class CustomViewPager extends ViewPager {

    /* renamed from: a */
    private ArrayList<Integer> f21974a = new ArrayList<>();

    /* renamed from: b */
    private SparseArray<Integer> f21975b = new SparseArray<>();

    public CustomViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m4544a();
    }

    /* renamed from: a */
    private void m4544a() {
        setClipToPadding(false);
        setOverScrollMode(2);
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (i2 == 0 || this.f21975b.size() != i) {
            this.f21974a.clear();
            this.f21975b.clear();
            int a = m4543a(this);
            for (int i3 = 0; i3 < i; i3++) {
                int abs = Math.abs(a - m4543a(getChildAt(i3)));
                if (this.f21975b.get(abs) != null) {
                    abs++;
                }
                this.f21974a.add(Integer.valueOf(abs));
                this.f21975b.append(abs, Integer.valueOf(i3));
            }
            Collections.sort(this.f21974a);
        }
        return this.f21975b.get(this.f21974a.get((i - 1) - i2).intValue()).intValue();
    }

    /* renamed from: a */
    private int m4543a(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr[0] + (view.getWidth() / 2);
    }
}
