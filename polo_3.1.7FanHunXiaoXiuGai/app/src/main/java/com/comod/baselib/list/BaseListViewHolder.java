package com.comod.baselib.list;

import android.support.annotation.NonNull;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.list.BaseListViewAdapter.C0890c;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class BaseListViewHolder<T extends BaseListViewAdapter.C0890c> extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public VHDelegateImpl<T> f1525a;

    public BaseListViewHolder(@NonNull View view, VHDelegateImpl<T> dVar) {
        super(view);
        try {
            this.f1525a = dVar;
            this.f1525a.mo9237a(view);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public VHDelegateImpl<T> m20148a() {
        return this.f1525a;
    }
}
