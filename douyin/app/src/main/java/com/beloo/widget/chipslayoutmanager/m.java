package com.beloo.widget.chipslayoutmanager;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: SpacingItemDecoration.java */
/* loaded from: classes.dex */
public class m extends RecyclerView.l {

    /* renamed from: a  reason: collision with root package name */
    private int f3265a;

    /* renamed from: b  reason: collision with root package name */
    private int f3266b;

    public m(int i, int i2) {
        this.f3265a = i;
        this.f3266b = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        int i = this.f3265a;
        rect.left = i / 2;
        rect.right = i / 2;
        int i2 = this.f3266b;
        rect.top = i2 / 2;
        rect.bottom = i2 / 2;
    }
}
