package com.limit.cache.adapter;

import androidx.recyclerview.widget.C0751h;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.callback.ItemDragAndSwipeCallback;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.adapter.s */
/* loaded from: classes.dex */
public final class C5413s extends ItemDragAndSwipeCallback {

    /* renamed from: a */
    private final MyChannelAdapter f23017a;

    public C5413s(MyChannelAdapter myChannelAdapter) {
        super(myChannelAdapter);
        this.f23017a = myChannelAdapter;
    }

    @Override // com.chad.library.adapter.base.callback.ItemDragAndSwipeCallback, androidx.recyclerview.widget.C0751h.AbstractC0757f
    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.AbstractC0675d0 abstractC0675d0) {
        C7603l.m1980e(recyclerView, "recyclerView");
        C7603l.m1980e(abstractC0675d0, "viewHolder");
        return C0751h.AbstractC0757f.makeMovementFlags(recyclerView.getLayoutManager() instanceof GridLayoutManager ? 15 : recyclerView.getLayoutManager() instanceof LinearLayoutManager ? 3 : 0, 0);
    }
}
