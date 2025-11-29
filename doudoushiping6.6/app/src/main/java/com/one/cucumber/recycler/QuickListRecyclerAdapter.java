package com.one.cucumber.recycler;

import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0208af;
import android.view.ViewGroup;

/* loaded from: classes4.dex */
public abstract class QuickListRecyclerAdapter<DATA> extends ListRecyclerAdapter<DATA, RecyclerViewHolder> {

    /* renamed from: a */
    private final int f30793a;

    public QuickListRecyclerAdapter(@AbstractC0203aa int i) {
        this.f30793a = i;
    }

    @AbstractC0208af
    /* renamed from: a */
    public RecyclerViewHolder onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        return new RecyclerViewHolder(viewGroup, this.f30793a);
    }
}
