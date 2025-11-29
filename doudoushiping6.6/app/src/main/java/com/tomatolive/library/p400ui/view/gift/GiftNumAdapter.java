package com.tomatolive.library.p400ui.view.gift;

import android.graphics.Color;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0209ag;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.GiftBatchItemEntity;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.view.gift.GiftNumAdapter */
/* loaded from: classes5.dex */
public class GiftNumAdapter extends BaseQuickAdapter<GiftBatchItemEntity, BaseViewHolder> {
    private int pos = -1;

    public GiftNumAdapter(int i) {
        super(i);
    }

    public GiftNumAdapter(@AbstractC0203aa int i, @AbstractC0209ag List<GiftBatchItemEntity> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, GiftBatchItemEntity giftBatchItemEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_gift_num, String.valueOf(giftBatchItemEntity.num));
        baseViewHolder.setText(C14375R.C14378id.tv_gift_desc, giftBatchItemEntity.desc);
        baseViewHolder.setBackgroundColor(C14375R.C14378id.item_root, baseViewHolder.getLayoutPosition() == this.pos ? Color.parseColor("#FFE2E2") : -1);
        baseViewHolder.setTextColor(C14375R.C14378id.tv_gift_desc, Color.parseColor(baseViewHolder.getLayoutPosition() == this.pos ? "#F24335" : "#292929"));
    }

    public void setSelectPos(int i) {
        this.pos = i;
        notifyDataSetChanged();
    }
}
