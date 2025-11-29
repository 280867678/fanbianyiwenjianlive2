package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.GiftWallEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.GiftWallAdapter */
/* loaded from: classes6.dex */
public class GiftWallAdapter extends BaseQuickAdapter<GiftWallEntity.GiftWallGiftItemEntity, BaseViewHolder> {
    public GiftWallAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, GiftWallEntity.GiftWallGiftItemEntity giftWallGiftItemEntity) {
        baseViewHolder.setText(C6134R.C6139id.iv_gift_name, giftWallGiftItemEntity.name).setTextColor(C6134R.C6139id.iv_gift_name, ContextCompat.getColor(this.mContext, giftWallGiftItemEntity.isLight ? C6134R.C6137color.fq_colorBlack : C6134R.C6137color.fq_text_gray));
        if (giftWallGiftItemEntity.isLight) {
            GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_gift_img), giftWallGiftItemEntity.imgurl, C6134R.C6138drawable.fq_live_giftlist_comingsoon);
        } else {
            GlideUtils.loadImageByGray(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_gift_img), giftWallGiftItemEntity.imgurl, C6134R.C6138drawable.fq_live_giftlist_comingsoon);
        }
    }
}
