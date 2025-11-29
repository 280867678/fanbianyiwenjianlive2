package com.cxw.hv_zlt.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.cxw.hv_zlt.bean.FindEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes6.dex */
public final class FindChoiceAdapter extends BaseQuickAdapter<FindEntity.Select.C1036T, BaseViewHolder> {
    public FindChoiceAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ FindChoiceAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.zlt_item_choice_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, FindEntity.Select.C1036T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        RequestManager with = Glide.with(OooOOo());
        with.load("Zlt" + t.getCover()).into((ImageView) baseViewHolder.getView(R$id.thumb));
        int i = R$id.title;
        baseViewHolder.setText(i, '#' + t.getTitle());
    }

    public FindChoiceAdapter(int i) {
        super(i, null, 2, null);
    }
}
