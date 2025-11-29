package com.leochuan;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.leochuan.f */
/* loaded from: classes.dex */
public class ScrollHelper {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m11803a(RecyclerView recyclerView, ViewPagerLayoutManager viewPagerLayoutManager, int i) {
        int t = viewPagerLayoutManager.m11848t(i);
        if (viewPagerLayoutManager.mo11854k() == 1) {
            recyclerView.m32951b(0, t);
        } else {
            recyclerView.m32951b(t, 0);
        }
    }

    /* renamed from: a */
    public static void m11804a(RecyclerView recyclerView, View view) {
        RecyclerView.AbstractC0811g layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof ViewPagerLayoutManager) {
            ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) layoutManager;
            m11803a(recyclerView, viewPagerLayoutManager, viewPagerLayoutManager.m11846w(view));
        }
    }
}
