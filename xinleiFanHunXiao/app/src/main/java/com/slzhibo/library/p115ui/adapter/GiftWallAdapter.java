package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.GiftWallEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.GiftWallAdapter */
/* loaded from: classes10.dex */
public class GiftWallAdapter extends BaseQuickAdapter<GiftWallEntity.GiftWallGiftItemEntity, BaseViewHolder> {
    public GiftWallAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, GiftWallEntity.GiftWallGiftItemEntity giftWallGiftItemEntity) {
        baseViewHolder.setText(C6128R.C6133id.iv_gift_name, giftWallGiftItemEntity.name).setTextColor(C6128R.C6133id.iv_gift_name, ContextCompat.getColor(this.mContext, giftWallGiftItemEntity.isLight ? C6128R.C6131color.fq_colorBlack : C6128R.C6131color.fq_text_gray));
        if (giftWallGiftItemEntity.isLight) {
            GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_gift_img), giftWallGiftItemEntity.imgurl, C6128R.C6132drawable.fq_live_giftlist_comingsoon);
        } else {
            GlideUtils.loadImageByGray(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_gift_img), giftWallGiftItemEntity.imgurl, C6128R.C6132drawable.fq_live_giftlist_comingsoon);
        }
    }
}
