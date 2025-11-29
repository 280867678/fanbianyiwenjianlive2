package com.wasai.apk.view.recycle;

import android.graphics.Rect;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;

/* renamed from: com.wasai.apk.view.recycle.f */
/* loaded from: classes2.dex */
public class RecycleGridDivider extends RecyclerView.AbstractC0657h {

    /* renamed from: a */
    private int f23445a;

    public RecycleGridDivider(int i) {
        this.f23445a = i;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0657h
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0678u uVar) {
        GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
        int i = this.f23445a / 2;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int a = gridLayoutManager.m22811a().mo4150a(childAdapterPosition);
        int b = gridLayoutManager.m22800b();
        if (a == b) {
            rect.set(0, 0, 0, 0);
            return;
        }
        int a2 = gridLayoutManager.m22811a().mo22789a(childAdapterPosition, b) % b;
        if (a2 == 0) {
            int i2 = this.f23445a;
            rect.set(i2, i2, i, 0);
        } else if (a2 == b - 1) {
            int i3 = this.f23445a;
            rect.set(i, i3, i3, 0);
        } else {
            rect.set(i, this.f23445a, i, 0);
        }
    }
}
