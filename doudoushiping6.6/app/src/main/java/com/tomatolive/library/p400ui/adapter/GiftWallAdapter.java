package com.tomatolive.library.p400ui.adapter;

import android.support.p019v4.content.ContextCompat;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.GiftWallEntity;
import com.tomatolive.library.utils.GlideUtils;

/* renamed from: com.tomatolive.library.ui.adapter.GiftWallAdapter */
/* loaded from: classes5.dex */
public class GiftWallAdapter extends BaseQuickAdapter<GiftWallEntity.GiftWallGiftItemEntity, BaseViewHolder> {
    public GiftWallAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, GiftWallEntity.GiftWallGiftItemEntity giftWallGiftItemEntity) {
        baseViewHolder.setText(C14375R.C14378id.iv_gift_name, giftWallGiftItemEntity.name).setTextColor(C14375R.C14378id.iv_gift_name, ContextCompat.getColor(this.mContext, giftWallGiftItemEntity.isLight ? C14375R.color.fq_colorBlack : C14375R.color.fq_text_gray));
        if (giftWallGiftItemEntity.isLight) {
            GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_gift_img), giftWallGiftItemEntity.imgurl, C14375R.C14377drawable.fq_live_giftlist_comingsoon);
        } else {
            GlideUtils.loadImageByGray(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_gift_img), giftWallGiftItemEntity.imgurl, C14375R.C14377drawable.fq_live_giftlist_comingsoon);
        }
    }
}
