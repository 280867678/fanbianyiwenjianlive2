package com.leochuan;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.leochuan.f */
/* loaded from: classes2.dex */
public class ScrollHelper {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m14205a(RecyclerView recyclerView, ViewPagerLayoutManager viewPagerLayoutManager, int i) {
        int h = viewPagerLayoutManager.m14260h(i);
        if (viewPagerLayoutManager.getOrientation() == 1) {
            recyclerView.smoothScrollBy(0, h);
        } else {
            recyclerView.smoothScrollBy(h, 0);
        }
    }

    /* renamed from: a */
    public static void m14206a(RecyclerView recyclerView, View view) {
        RecyclerView.AbstractC0938f layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof ViewPagerLayoutManager) {
            ViewPagerLayoutManager viewPagerLayoutManager = (ViewPagerLayoutManager) layoutManager;
            m14205a(recyclerView, viewPagerLayoutManager, viewPagerLayoutManager.m14282a(view));
        }
    }
}
