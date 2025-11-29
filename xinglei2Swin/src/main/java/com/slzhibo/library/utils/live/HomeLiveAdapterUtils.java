package com.slzhibo.library.utils.live;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.BaseUserEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class HomeLiveAdapterUtils {
    public static void convert(Context context, BaseViewHolder baseViewHolder, LiveEntity liveEntity, String str) {
        Context context2 = context;
        BaseViewHolder baseViewHolder2 = baseViewHolder;
        BaseUserEntity baseUserEntity = liveEntity;
        baseViewHolder2.setText(R.id.tv_live_title, StringUtils.formatStrLen(baseUserEntity.topic, 15)).setText(R.id.tv_personal, liveEntity.getLivePopularityStr()).setText(R.id.tv_nick_name, baseUserEntity.nickname).setText(R.id.tv_pre_notice, liveEntity.getPreNoticeStr()).setVisible(R.id.rl_live_status, liveEntity.isLiving() ^ true).setGone(R.id.iv_live_dot, baseUserEntity.isAd ^ true).setVisible(R.id.rl_pre_notice_bg, liveEntity.isShowPreNotice()).setVisible(R.id.tv_ad, baseUserEntity.isAd).setVisible(R.id.tv_personal, baseUserEntity.isAd ^ true);
        ImageView imageView = (ImageView) baseViewHolder2.getView(R.id.iv_pendant);
        ImageView imageView2 = (ImageView) baseViewHolder2.getView(R.id.iv_label);
        ImageView imageView3 = (ImageView) baseViewHolder2.getView(R.id.iv_cover_identity);
        ImageView imageView4 = (ImageView) baseViewHolder2.getView(R.id.iv_cover);
        TextView textView = (TextView) baseViewHolder2.getView(R.id.tv_location_name);
        String str2 = baseUserEntity.pendantUrl;
        Object obj = baseUserEntity.markerUrl;
        Object coverIdentityUrl = liveEntity.getCoverIdentityUrl();
        Object obj2 = "";
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(4);
            obj2 = str2;
        } else {
            textView.setText(str);
            textView.setVisibility(0);
            imageView.setVisibility(4);
            imageView2.setVisibility(4);
            imageView3.setVisibility(4);
            obj = obj2;
            coverIdentityUrl = obj;
        }
        int i = 8;
        imageView.setVisibility(TextUtils.isEmpty(obj2) ? 8 : 0);
        if (!TextUtils.isEmpty(obj2)) {
            GlideUtils.loadImageNormal(context2, imageView, obj2);
        }
        imageView2.setVisibility(TextUtils.isEmpty(obj) ? 8 : 0);
        if (!TextUtils.isEmpty(obj)) {
            GlideUtils.loadImageNormal(context2, imageView2, obj);
        }
        if (!TextUtils.isEmpty(coverIdentityUrl)) {
            i = 0;
        }
        imageView3.setVisibility(i);
        if (!TextUtils.isEmpty(coverIdentityUrl)) {
            GlideUtils.loadImageNormal(context2, imageView3, coverIdentityUrl);
        }
        GlideUtils.loadImageForAllFormat(context2, imageView4, TextUtils.isEmpty(baseUserEntity.liveCoverUrl) ? baseUserEntity.avatar : baseUserEntity.liveCoverUrl, R.drawable.fq_ic_placeholder_corners);
        TextView textView2 = (TextView) baseViewHolder2.getView(R.id.tv_pay_ticket);
        if (liveEntity.isPayLiveTicket() && liveEntity.isLiving() && !baseUserEntity.isAd) {
            textView2.setVisibility(0);
            textView2.setText(context2.getString(R.string.fq_pay_ticket_price, new Object[]{AppUtils.formatMoneyUnitStr(context2, liveEntity.getPayLivePrice(), false)}));
            return;
        }
        textView2.setVisibility(4);
    }
}
