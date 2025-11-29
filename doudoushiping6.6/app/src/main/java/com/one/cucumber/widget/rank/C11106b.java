package com.one.cucumber.widget.rank;

import android.support.p022v7.widget.RecyclerView;
import android.view.View;

/* renamed from: com.one.cucumber.widget.rank.b */
/* loaded from: classes4.dex */
public class C11106b {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m34620a(RecyclerView recyclerView, ViewPagerLayoutManager viewPagerLayoutManager, int i) {
        int c = viewPagerLayoutManager.m34670c(i);
        if (viewPagerLayoutManager.getOrientation() == 1) {
            recyclerView.smoothScrollBy(0, c);
        } else {
            recyclerView.smoothScrollBy(c, 0);
        }
    }

    /* renamed from: a */
    public static void m34621a(RecyclerView recyclerView, View view) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof ViewPagerLayoutManager) {
            ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) layoutManager;
            m34620a(recyclerView, viewPagerLayoutManager, viewPagerLayoutManager.m34680a(view));
        }
    }
}
