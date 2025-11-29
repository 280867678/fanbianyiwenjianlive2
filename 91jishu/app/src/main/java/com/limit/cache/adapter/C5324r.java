package com.limit.cache.adapter;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.limit.cache.adapter.r */
/* loaded from: classes.dex */
public class C5324r extends RecyclerView.AbstractC0690o {

    /* renamed from: a */
    private int f22776a;

    /* renamed from: b */
    private int f22777b;

    /* renamed from: c */
    private boolean f22778c;

    public C5324r(int i, int i2, boolean z) {
        this.f22776a = i;
        this.f22777b = i2;
        this.f22778c = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0690o
    /* renamed from: d */
    public void mo7403d(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0) {
        int m23735g0 = recyclerView.m23735g0(view);
        int i = this.f22776a;
        int i2 = m23735g0 % i;
        if (this.f22778c) {
            int i3 = this.f22777b;
            rect.left = i3 - ((i2 * i3) / i);
            rect.right = ((i2 + 1) * i3) / i;
            if (m23735g0 < i) {
                rect.top = i3;
            }
            rect.bottom = i3;
            return;
        }
        int i4 = this.f22777b;
        rect.left = (i2 * i4) / i;
        rect.right = i4 - (((i2 + 1) * i4) / i);
        if (m23735g0 < i) {
            return;
        }
        rect.top = i4;
    }
}
