package com.one.cucumber.widget;

import android.graphics.Rect;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;

/* loaded from: classes4.dex */
public class SpacesItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    private int f37591a;

    public SpacesItemDecoration(int i) {
        this.f37591a = i;
    }

    @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i = this.f37591a;
        rect.bottom = i;
        rect.top = i;
    }
}
