package com.example.library.banner.layoutmanager;

import android.support.p022v7.widget.RecyclerView;
import com.example.library.banner.layoutmanager.OverFlyingLayoutManager;

/* loaded from: classes2.dex */
public class CenterScrollListener extends RecyclerView.OnScrollListener {

    /* renamed from: a */
    private boolean f13484a = false;

    @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        OverFlyingLayoutManager overFlyingLayoutManager = (OverFlyingLayoutManager) recyclerView.getLayoutManager();
        OverFlyingLayoutManager.AbstractC4641a aVar = overFlyingLayoutManager.f13502l;
        if (aVar != null) {
            aVar.m55191b(i);
        }
        if (i == 0) {
            if (this.f13484a) {
                if (aVar != null) {
                    aVar.m55192a(overFlyingLayoutManager.m55205p());
                }
                this.f13484a = false;
                return;
            }
            int q = overFlyingLayoutManager.m55204q();
            if (q != 0) {
                if (overFlyingLayoutManager.m55216f() == 1) {
                    recyclerView.smoothScrollBy(0, q);
                } else {
                    recyclerView.smoothScrollBy(q, 0);
                }
                this.f13484a = true;
                return;
            }
            if (aVar != null) {
                aVar.m55192a(overFlyingLayoutManager.m55205p());
            }
            this.f13484a = false;
        } else if (i == 1 || i == 2) {
            this.f13484a = false;
        }
    }
}
