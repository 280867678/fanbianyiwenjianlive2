package com.slzhibo.library.ui.adapter;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import p067e.slzhibo.library.utils.C5970b0;

/* renamed from: com.slzhibo.library.ui.adapter.HdGiftSelectAdapter */
/* loaded from: classes2.dex */
public class HdGiftSelectAdapter extends BaseQuickAdapter<GiftDownloadItemEntity, BaseViewHolder> {

    /* renamed from: a */
    public int f5677a = -1;

    /* renamed from: b */
    public boolean f5678b;

    public HdGiftSelectAdapter(int i, boolean z) {
        super(i);
        this.f5678b = false;
        this.f5678b = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, GiftDownloadItemEntity giftDownloadItemEntity) {
        if (giftDownloadItemEntity != null) {
            int i = 0;
            boolean z = this.f5677a == baseViewHolder.getAdapterPosition();
            baseViewHolder.setText(R$id.tv_item_title, giftDownloadItemEntity.name).setText(R$id.tv_item_desc, AppUtils.getLiveMoneyUnitStr(this.mContext, AppUtils.formatDisplayPrice(giftDownloadItemEntity.price, false)));
            GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_item_logo), giftDownloadItemEntity.imgurl, R$drawable.fq_ic_gift_default);
            RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R$id.ll_item_layout);
            relativeLayout.setBackgroundResource(this.f5678b ? R$drawable.fq_qm_shape_gift_item_bg : R$drawable.fq_hd_shape_gift_item_bg);
            relativeLayout.setSelected(z);
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_selected);
            imageView.setImageResource(this.f5678b ? R$drawable.fq_ic_qm_check_selected : R$drawable.fq_ic_hd_lottery_check_selected);
            if (!z) {
                i = 4;
            }
            imageView.setVisibility(i);
        }
    }

    @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter, android.support.p004v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i;
    }

    /* renamed from: a */
    public void m17011a(int i) {
        this.f5677a = i;
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public String m17010a(GiftDownloadItemEntity giftDownloadItemEntity) {
        return C5970b0.m1622a(giftDownloadItemEntity.name, 5) + "   " + AppUtils.getLiveMoneyUnitStr(this.mContext, AppUtils.formatDisplayPrice(giftDownloadItemEntity.price, false));
    }
}
