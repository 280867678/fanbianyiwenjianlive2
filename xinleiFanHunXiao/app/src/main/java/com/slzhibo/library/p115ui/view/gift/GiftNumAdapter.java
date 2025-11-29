package com.slzhibo.library.p115ui.view.gift;

import android.graphics.Color;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.GiftBatchItemEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.gift.GiftNumAdapter */
/* loaded from: classes11.dex */
public class GiftNumAdapter extends BaseQuickAdapter<GiftBatchItemEntity, BaseViewHolder> {
    private int pos = -1;

    public GiftNumAdapter(int i) {
        super(i);
    }

    public GiftNumAdapter(@LayoutRes int i, @Nullable List<GiftBatchItemEntity> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, GiftBatchItemEntity giftBatchItemEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_gift_num, String.valueOf(giftBatchItemEntity.num));
        baseViewHolder.setText(C6128R.C6133id.tv_gift_desc, giftBatchItemEntity.desc);
        baseViewHolder.setBackgroundColor(C6128R.C6133id.item_root, baseViewHolder.getLayoutPosition() == this.pos ? Color.parseColor("#FFE2E2") : -1);
        baseViewHolder.setTextColor(C6128R.C6133id.tv_gift_desc, Color.parseColor(baseViewHolder.getLayoutPosition() == this.pos ? "#F24335" : "#292929"));
    }

    public void setSelectPos(int i) {
        this.pos = i;
        notifyDataSetChanged();
    }
}
