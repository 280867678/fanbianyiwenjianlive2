package e.t.a.i.k0;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.tencent.qcloud.core.util.IOUtils;
import e.t.a.i.b0;
import e.t.a.i.i;

/* compiled from: HomeLiveAdapterUtils.java */
/* loaded from: classes2.dex */
public class h {
    public static void a(Context context, BaseViewHolder baseViewHolder, LiveEntity liveEntity) {
        baseViewHolder.setText(R$id.tv_live_title, b0.a(liveEntity.topic, 15)).setText(R$id.tv_personal, liveEntity.getLivePopularityStr()).setText(R$id.tv_nick_name, liveEntity.nickname).setText(R$id.tv_pre_notice, a(liveEntity)).setVisible(R$id.rl_live_status, !b(liveEntity)).setGone(R$id.iv_live_dot, !liveEntity.isAd).setVisible(R$id.rl_pre_notice_bg, c(liveEntity)).setVisible(R$id.tv_ad, liveEntity.isAd).setVisible(R$id.tv_personal, !liveEntity.isAd);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_pendant);
        String str = liveEntity.pendantUrl;
        int i2 = 8;
        imageView.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        if (!TextUtils.isEmpty(str)) {
            GlideUtils.loadImageNormal(context, imageView, str);
        }
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R$id.iv_label);
        String str2 = liveEntity.markerUrl;
        imageView2.setVisibility(TextUtils.isEmpty(str2) ? 8 : 0);
        if (!TextUtils.isEmpty(str2)) {
            GlideUtils.loadImageNormal(context, imageView2, str2);
        }
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R$id.iv_cover_identity);
        String coverIdentityUrl = liveEntity.getCoverIdentityUrl();
        if (!TextUtils.isEmpty(coverIdentityUrl)) {
            i2 = 0;
        }
        imageView3.setVisibility(i2);
        if (!TextUtils.isEmpty(coverIdentityUrl)) {
            GlideUtils.loadImageNormal(context, imageView3, coverIdentityUrl);
        }
        GlideUtils.loadAdBannerImageForRoundView(context, (ImageView) baseViewHolder.getView(R$id.iv_cover), TextUtils.isEmpty(liveEntity.liveCoverUrl) ? liveEntity.avatar : liveEntity.liveCoverUrl, R$drawable.fq_ic_placeholder_corners);
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_pay_ticket);
        if (!liveEntity.isPayLiveTicket() || !b(liveEntity) || liveEntity.isAd) {
            textView.setVisibility(4);
            return;
        }
        textView.setVisibility(0);
        textView.setText(context.getString(R$string.fq_pay_ticket_price, AppUtils.formatMoneyUnitStr(context, liveEntity.getPayLivePrice(), false)));
    }

    public static boolean b(LiveEntity liveEntity) {
        if (liveEntity.isAd) {
            return true;
        }
        return liveEntity.isOnLiving();
    }

    public static boolean c(LiveEntity liveEntity) {
        return !liveEntity.isAd && !TextUtils.isEmpty(liveEntity.herald) && !liveEntity.isOnLiving();
    }

    public static String a(LiveEntity liveEntity) {
        if (liveEntity.isAd) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(liveEntity.herald);
        if (!TextUtils.isEmpty(liveEntity.publishTime)) {
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            sb.append("(");
            sb.append(i.b(NumberUtils.string2long(liveEntity.publishTime) * 1000));
            sb.append(")");
        }
        return sb.toString();
    }
}
