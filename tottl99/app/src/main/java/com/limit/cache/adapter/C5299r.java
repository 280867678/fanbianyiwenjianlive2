package com.limit.cache.adapter;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.limit.cache.adapter.r */
/* loaded from: classes.dex */
public class C5299r extends RecyclerView.AbstractC0673o {

    /* renamed from: a */
    private int f20623a;

    /* renamed from: b */
    private int f20624b;

    /* renamed from: c */
    private boolean f20625c;

    public C5299r(int i, int i2, boolean z) {
        this.f20623a = i;
        this.f20624b = i2;
        this.f20625c = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0673o
    /* renamed from: d */
    public void mo4184d(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0652a0 c0652a0) {
        int mo3814g0 = recyclerView.mo3814g0(view);
        int i = this.f20623a;
        int i2 = mo3814g0 % i;
        if (this.f20625c) {
            int i3 = this.f20624b;
            rect.left = i3 - ((i2 * i3) / i);
            rect.right = ((i2 + 1) * i3) / i;
            if (mo3814g0 < i) {
                rect.top = i3;
            }
            rect.bottom = i3;
            return;
        }
        int i4 = this.f20624b;
        rect.left = (i2 * i4) / i;
        rect.right = i4 - (((i2 + 1) * i4) / i);
        if (mo3814g0 < i) {
            return;
        }
        rect.top = i4;
    }
}
