package com.cxw.hv_yxfm.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_yxfm.R$id;
import com.cxw.hv_yxfm.R$layout;
import com.cxw.hv_yxfm.bean.RadioDetailEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes7.dex */
public final class RadioListAdapter extends BaseQuickAdapter<RadioDetailEntity.C1033T.Radio, BaseViewHolder> {
    public RadioListAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ RadioListAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.yxfm_item_radio_list_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, RadioDetailEntity.C1033T.Radio radio) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(radio, "item");
        baseViewHolder.setText(R$id.radio_name, radio.getName());
    }

    public RadioListAdapter(int i) {
        super(i, null, 2, null);
    }
}
