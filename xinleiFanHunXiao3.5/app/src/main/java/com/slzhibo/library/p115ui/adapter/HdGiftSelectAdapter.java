package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.HdGiftSelectAdapter */
/* loaded from: classes6.dex */
public class HdGiftSelectAdapter extends BaseQuickAdapter<GiftDownloadItemEntity, BaseViewHolder> {
    private boolean isQMInteract;
    private int selectedPosition;

    @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i;
    }

    public HdGiftSelectAdapter(int i) {
        super(i);
        this.selectedPosition = -1;
        this.isQMInteract = false;
    }

    public HdGiftSelectAdapter(int i, boolean z) {
        super(i);
        this.selectedPosition = -1;
        this.isQMInteract = false;
        this.isQMInteract = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, GiftDownloadItemEntity giftDownloadItemEntity) {
        if (giftDownloadItemEntity != null) {
            int i = 0;
            boolean z = this.selectedPosition == baseViewHolder.getAdapterPosition();
            baseViewHolder.setText(C6134R.C6139id.tv_item_title, giftDownloadItemEntity.name).setText(C6134R.C6139id.tv_item_desc, AppUtils.getLiveMoneyUnitStr(this.mContext, AppUtils.formatDisplayPrice(giftDownloadItemEntity.price, false)));
            GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_item_logo), giftDownloadItemEntity.imgurl, C6134R.C6138drawable.fq_ic_gift_default);
            RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(C6134R.C6139id.ll_item_layout);
            relativeLayout.setBackgroundResource(this.isQMInteract ? C6134R.C6138drawable.fq_qm_shape_gift_item_bg : C6134R.C6138drawable.fq_hd_shape_gift_item_bg);
            relativeLayout.setSelected(z);
            ImageView imageView = (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_selected);
            imageView.setImageResource(this.isQMInteract ? C6134R.C6138drawable.fq_ic_qm_check_selected : C6134R.C6138drawable.fq_ic_hd_lottery_check_selected);
            if (!z) {
                i = 4;
            }
            imageView.setVisibility(i);
        }
    }

    public void setCheckItem(int i) {
        this.selectedPosition = i;
        notifyDataSetChanged();
    }

    public String getGiftTips(GiftDownloadItemEntity giftDownloadItemEntity) {
        return StringUtils.formatStrLen(giftDownloadItemEntity.name, 5) + "   " + AppUtils.getLiveMoneyUnitStr(this.mContext, AppUtils.formatDisplayPrice(giftDownloadItemEntity.price, false));
    }
}
