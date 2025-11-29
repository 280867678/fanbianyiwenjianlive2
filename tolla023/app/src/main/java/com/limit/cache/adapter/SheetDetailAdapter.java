package com.limit.cache.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.SheetDetail;
import com.limit.cache.p341d.C5479l;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;

/* loaded from: classes.dex */
public class SheetDetailAdapter extends BaseQuickAdapter<SheetDetail.VideoSheet, BaseViewHolder> {
    public SheetDetailAdapter(int i) {
        super(i);
    }

    /* renamed from: b */
    private void m8613b(BaseViewHolder baseViewHolder, SheetDetail.VideoSheet videoSheet) {
        int i;
        int i2;
        int color;
        String str;
        int type = videoSheet.getType();
        int is_buy = videoSheet.getIs_buy();
        ConfigEntity.VideoCornerMaker m8255g = C5479l.m8255g();
        if (m8255g != null) {
            i2 = m8255g.getMovie_show_free();
            i = m8255g.getMovie_show_type();
        } else {
            i = 0;
            i2 = 0;
        }
        if (type != 1) {
            if (type == 2) {
                baseViewHolder.setGone(R.id.tvType, true);
                if (is_buy == 1) {
                    baseViewHolder.setText(R.id.tvType, R.string.purchased);
                    baseViewHolder.setBackgroundRes(R.id.tvType, R.drawable.corner_purchased_bg);
                } else if (i == 1) {
                    baseViewHolder.setText(R.id.tvType, R.string.charge);
                    baseViewHolder.setBackgroundRes(R.id.tvType, R.drawable.corner_pay_bg);
                    color = this.mContext.getResources().getColor(R.color.color_B25B00);
                    baseViewHolder.setTextColor(R.id.tvType, color);
                } else {
                    str = "¥" + videoSheet.getPrice();
                }
            } else if (type != 3) {
                baseViewHolder.setGone(R.id.tvType, false);
                return;
            } else {
                baseViewHolder.setGone(R.id.tvType, true);
                str = "VIP";
            }
            baseViewHolder.setText(R.id.tvType, str);
            baseViewHolder.setBackgroundRes(R.id.tvType, R.drawable.corner_pay_bg);
            color = this.mContext.getResources().getColor(R.color.color_B25B00);
            baseViewHolder.setTextColor(R.id.tvType, color);
        } else if (i2 == 1) {
            baseViewHolder.setText(R.id.tvType, R.string.free);
            baseViewHolder.setGone(R.id.tvType, true);
            baseViewHolder.setTextColor(R.id.tvType, this.mContext.getResources().getColor(R.color.white));
            baseViewHolder.setBackgroundRes(R.id.tvType, R.drawable.corner_free_bg);
            return;
        } else {
            baseViewHolder.setText(R.id.tvType, "");
            baseViewHolder.setGone(R.id.tvType, false);
        }
        color = this.mContext.getResources().getColor(R.color.text_646464);
        baseViewHolder.setTextColor(R.id.tvType, color);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, SheetDetail.VideoSheet videoSheet) {
        baseViewHolder.setText(R.id.tvSheetTitle, videoSheet.getTitle());
        baseViewHolder.setText(R.id.tvDuration, videoSheet.getDuration());
        C1457d.m21751c((ImageView) baseViewHolder.getView(R.id.iv_cover), videoSheet.getCover());
        m8613b(baseViewHolder, videoSheet);
    }
}
