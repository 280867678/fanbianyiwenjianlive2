package com.hex.wanshiwu.v2.nidongde.loufeng;

import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.LouFengListAdapter */
/* loaded from: classes2.dex */
public class LouFengListAdapter extends BaseQuickAdapter<String, LouFengListViewHolder> {
    public LouFengListAdapter() {
        super(R.layout.lou_feng_list_item);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull LouFengListViewHolder louFengListViewHolder, String str) {
        louFengListViewHolder.onBind(str);
    }
}
