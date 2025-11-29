package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.slzhibo.library.R;
import com.slzhibo.library.model.LiveListItemEntity;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.Adapter;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;

public class HomeLiveBannerAdapter implements Adapter<View, LiveListItemEntity> {
    protected Context mContext;

    public HomeLiveBannerAdapter(Context context) {
        this.mContext = context;
    }

    public void fillBannerItem(BGABanner bGABanner, View view, @Nullable LiveListItemEntity liveListItemEntity, int i) {
        ((TextView) view.findViewById(R.id.tv_live_title)).setText(StringUtils.formatStrLen(liveListItemEntity.topic, 15));
        TextView textView = (TextView) view.findViewById(R.id.tv_personal);
        textView.setText(liveListItemEntity.getLivePopularityStr());
        textView.setVisibility(liveListItemEntity.isAd == 0 ? 0 : 4);
        view.findViewById(R.id.tv_ad).setVisibility(liveListItemEntity.isAd != 0 ? 0 : 4);
        ((TextView) view.findViewById(R.id.tv_nick_name)).setText(liveListItemEntity.nickname);
        int i2 = 8;
        view.findViewById(R.id.iv_live_dot).setVisibility(liveListItemEntity.isAd == 0 ? 0 : 8);
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_pendant);
        i = liveListItemEntity.pendantUrl;
        imageView.setVisibility(TextUtils.isEmpty(i) ? 8 : 0);
        if (!TextUtils.isEmpty(i)) {
            GlideUtils.loadImageNormal(this.mContext, imageView, i);
        }
        imageView = (ImageView) view.findViewById(R.id.iv_label);
        i = liveListItemEntity.markerUrl;
        imageView.setVisibility(TextUtils.isEmpty(i) ? 8 : 0);
        if (!TextUtils.isEmpty(i)) {
            GlideUtils.loadImageNormal(this.mContext, imageView, i);
        }
        imageView = (ImageView) view.findViewById(R.id.iv_cover_identity);
        i = liveListItemEntity.getCoverIdentityUrl();
        if (!TextUtils.isEmpty(i)) {
            i2 = 0;
        }
        imageView.setVisibility(i2);
        if (!TextUtils.isEmpty(i)) {
            GlideUtils.loadImageNormal(this.mContext, imageView, i);
        }
        imageView = (ImageView) view.findViewById(R.id.iv_cover);
        i = TextUtils.isEmpty(liveListItemEntity.liveCoverUrl) != 0 ? liveListItemEntity.avatar : liveListItemEntity.liveCoverUrl;
        if (liveListItemEntity.isAd) {
            GlideUtils.loadImageForAllFormat(this.mContext, imageView, i, R.drawable.fq_ic_placeholder_corners);
            return;
        }
        GlideUtils.loadImage(this.mContext, imageView, i, R.drawable.fq_ic_placeholder_corners);
        textView = (TextView) view.findViewById(R.id.tv_pay_ticket);
        if (liveListItemEntity.isPayLiveTicket() == null || liveListItemEntity.isOnLiving() == null) {
            textView.setVisibility(4);
        } else {
            textView.setVisibility(0);
            textView.setText(this.mContext.getString(R.string.fq_pay_ticket_price, new Object[]{AppUtils.formatMoneyUnitStr(view, liveListItemEntity.getPayLivePrice(), false)}));
        }
    }
}
