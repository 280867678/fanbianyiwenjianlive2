package com.tencent.qcloud.tim.uikit.component;

import android.content.Context;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class CustomLinearLayoutManager extends LinearLayoutManager {
    public CustomLinearLayoutManager(Context context) {
        super(context);
    }

    public CustomLinearLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
    }

    public CustomLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onLayoutChildren(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        try {
            super.onLayoutChildren(pVar, uVar);
        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
        }
    }
}
