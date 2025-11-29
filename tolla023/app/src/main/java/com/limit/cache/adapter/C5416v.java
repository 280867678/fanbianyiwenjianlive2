package com.limit.cache.adapter;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.limit.cache.adapter.v */
/* loaded from: classes.dex */
public class C5416v extends RecyclerView.AbstractC0690o {

    /* renamed from: a */
    private int f23022a;

    /* renamed from: b */
    private int f23023b;

    /* renamed from: c */
    private boolean f23024c;

    public C5416v(int i, int i2, boolean z) {
        this.f23022a = i;
        this.f23023b = i2;
        this.f23024c = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0690o
    /* renamed from: d */
    public void mo8193d(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0) {
        int m24769g0 = recyclerView.m24769g0(view);
        int i = this.f23022a;
        int i2 = m24769g0 % i;
        if (this.f23024c) {
            int i3 = this.f23023b;
            rect.left = i3 - ((i2 * i3) / i);
            rect.right = ((i2 + 1) * i3) / i;
            if (m24769g0 < i) {
                rect.top = i3;
            }
            rect.bottom = i3;
            return;
        }
        int i4 = this.f23023b;
        rect.left = (i2 * i4) / i;
        rect.right = i4 - (((i2 + 1) * i4) / i);
        if (m24769g0 < i) {
            return;
        }
        rect.top = i4;
    }
}
