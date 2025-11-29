package com.bilibili.boxing_impl.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class HackyGridLayoutManager extends GridLayoutManager {
    public HackyGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public HackyGridLayoutManager(Context context, int i) {
        super(context, i);
    }

    public HackyGridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i, i2, z);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onLayoutChildren(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        try {
            super.onLayoutChildren(lVar, qVar);
        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
        }
    }
}
