package com.one.cucumber.widget;

import android.content.res.Resources;
import android.graphics.Rect;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;

/* loaded from: classes4.dex */
public class ShortVideoAttentionUserItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    private final int f37574a;

    public ShortVideoAttentionUserItemDecoration(float f) {
        this.f37574a = m35162a(f);
    }

    @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i = this.f37574a;
        rect.left = i;
        rect.right = i;
    }

    /* renamed from: a */
    private int m35162a(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }
}
