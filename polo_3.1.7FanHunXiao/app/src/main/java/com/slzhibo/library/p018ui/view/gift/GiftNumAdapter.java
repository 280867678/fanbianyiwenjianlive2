package com.slzhibo.library.p018ui.view.gift;

import android.graphics.Color;
import android.support.annotation.LayoutRes;
import android.support.annotation.Nullable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.GiftBatchItemEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.gift.GiftNumAdapter */
/* loaded from: classes2.dex */
public class GiftNumAdapter extends BaseQuickAdapter<GiftBatchItemEntity, BaseViewHolder> {

    /* renamed from: a */
    public int f7794a = -1;

    public GiftNumAdapter(@LayoutRes int i, @Nullable List<GiftBatchItemEntity> list) {
        super(i, list);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, GiftBatchItemEntity giftBatchItemEntity) {
        baseViewHolder.setText(R$id.tv_gift_num, String.valueOf(giftBatchItemEntity.num));
        baseViewHolder.setText(R$id.tv_gift_desc, giftBatchItemEntity.desc);
        baseViewHolder.setBackgroundColor(R$id.item_root, baseViewHolder.getLayoutPosition() == this.f7794a ? Color.parseColor("#FFE2E2") : -1);
        baseViewHolder.setTextColor(R$id.tv_gift_desc, Color.parseColor(baseViewHolder.getLayoutPosition() == this.f7794a ? "#F24335" : "#292929"));
    }

    /* renamed from: a */
    public void m14576a(int i) {
        this.f7794a = i;
        notifyDataSetChanged();
    }
}
