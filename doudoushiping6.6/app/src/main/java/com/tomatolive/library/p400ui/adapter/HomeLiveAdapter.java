package com.tomatolive.library.p400ui.adapter;

import android.support.p019v4.app.Fragment;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.LiveEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.DateUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.StringUtils;

/* renamed from: com.tomatolive.library.ui.adapter.HomeLiveAdapter */
/* loaded from: classes5.dex */
public class HomeLiveAdapter extends BaseQuickAdapter<LiveEntity, BaseViewHolder> {
    private Fragment fragment;

    public HomeLiveAdapter(int i) {
        super(i);
        this.fragment = null;
    }

    public HomeLiveAdapter(Fragment fragment, int i) {
        super(i);
        this.fragment = null;
        this.fragment = fragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, LiveEntity liveEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_live_title, StringUtils.formatStrLen(liveEntity.topic, 15)).setText(C14375R.C14378id.tv_personal, liveEntity.getLivePopularityStr()).setText(C14375R.C14378id.tv_nick_name, liveEntity.nickname).setText(C14375R.C14378id.tv_pre_notice, getPreNoticeStr(liveEntity)).setVisible(C14375R.C14378id.rl_live_status, !isLiving(liveEntity)).setGone(C14375R.C14378id.iv_live_dot, !liveEntity.isAd).setVisible(C14375R.C14378id.rl_pre_notice_bg, isPreNotice(liveEntity)).setVisible(C14375R.C14378id.tv_ad, liveEntity.isAd).setVisible(C14375R.C14378id.tv_personal, !liveEntity.isAd);
        ImageView imageView = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_pendant);
        String str = liveEntity.pendantUrl;
        int i = 8;
        imageView.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        if (!TextUtils.isEmpty(str)) {
            GlideUtils.loadImageNormal(this.mContext, imageView, str);
        }
        ImageView imageView2 = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_label);
        String str2 = liveEntity.markerUrl;
        imageView2.setVisibility(TextUtils.isEmpty(str2) ? 8 : 0);
        if (!TextUtils.isEmpty(str2)) {
            GlideUtils.loadImageNormal(this.mContext, imageView2, str2);
        }
        ImageView imageView3 = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_cover_identity);
        String coverIdentityUrl = liveEntity.getCoverIdentityUrl();
        if (!TextUtils.isEmpty(coverIdentityUrl)) {
            i = 0;
        }
        imageView3.setVisibility(i);
        if (!TextUtils.isEmpty(coverIdentityUrl)) {
            GlideUtils.loadImageNormal(this.mContext, imageView3, coverIdentityUrl);
        }
        ImageView imageView4 = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_cover);
        String str3 = TextUtils.isEmpty(liveEntity.liveCoverUrl) ? liveEntity.avatar : liveEntity.liveCoverUrl;
        if (liveEntity.isAd) {
            GlideUtils.loadAdBannerImageForRoundView(this.mContext, imageView4, str3, C14375R.C14377drawable.fq_ic_placeholder_corners);
            return;
        }
        Fragment fragment = this.fragment;
        if (fragment != null) {
            GlideUtils.loadRoundCornersImage(fragment, imageView4, str3, 6, C14375R.C14377drawable.fq_ic_placeholder_corners);
        } else {
            GlideUtils.loadRoundCornersImage(this.mContext, imageView4, str3, 6, C14375R.C14377drawable.fq_ic_placeholder_corners);
        }
        TextView textView = (TextView) baseViewHolder.getView(C14375R.C14378id.tv_pay_ticket);
        if (!liveEntity.isPayLiveTicket() || !isLiving(liveEntity)) {
            textView.setVisibility(4);
            return;
        }
        textView.setVisibility(0);
        textView.setText(this.mContext.getString(C14375R.string.fq_pay_ticket_price, AppUtils.formatMoneyUnitStr(this.mContext, liveEntity.getPayLivePrice(), false)));
    }

    private boolean isPreNotice(LiveEntity liveEntity) {
        return !liveEntity.isAd && !TextUtils.isEmpty(liveEntity.herald) && !liveEntity.isOnLiving();
    }

    private String getPreNoticeStr(LiveEntity liveEntity) {
        if (liveEntity.isAd) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(liveEntity.herald);
        if (!TextUtils.isEmpty(liveEntity.publishTime)) {
            sb.append("\n");
            sb.append("(");
            sb.append(DateUtils.getShortTime(NumberUtils.string2long(liveEntity.publishTime) * 1000));
            sb.append(")");
        }
        return sb.toString();
    }

    private boolean isLiving(LiveEntity liveEntity) {
        if (liveEntity.isAd) {
            return true;
        }
        return liveEntity.isOnLiving();
    }
}
