package e.t.a.h.b;

import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.LiveListItemEntity;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import e.t.a.i.b0;

/* compiled from: HomeLiveBannerAdapter.java */
/* loaded from: classes2.dex */
public class h implements BGABanner.b<View, LiveListItemEntity> {

    /* renamed from: a  reason: collision with root package name */
    public Context f12232a;

    public h(Context context) {
        this.f12232a = context;
    }

    public void a(BGABanner bGABanner, View view, @Nullable LiveListItemEntity liveListItemEntity, int i2) {
        ((TextView) view.findViewById(R$id.tv_live_title)).setText(b0.a(liveListItemEntity.topic, 15));
        TextView textView = (TextView) view.findViewById(R$id.tv_personal);
        textView.setText(liveListItemEntity.getLivePopularityStr());
        textView.setVisibility(!liveListItemEntity.isAd ? 0 : 4);
        view.findViewById(R$id.tv_ad).setVisibility(liveListItemEntity.isAd ? 0 : 4);
        ((TextView) view.findViewById(R$id.tv_nick_name)).setText(liveListItemEntity.nickname);
        int i3 = 8;
        view.findViewById(R$id.iv_live_dot).setVisibility(!liveListItemEntity.isAd ? 0 : 8);
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_pendant);
        String str = liveListItemEntity.pendantUrl;
        imageView.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        if (!TextUtils.isEmpty(str)) {
            GlideUtils.loadImageNormal(this.f12232a, imageView, str);
        }
        ImageView imageView2 = (ImageView) view.findViewById(R$id.iv_label);
        String str2 = liveListItemEntity.markerUrl;
        imageView2.setVisibility(TextUtils.isEmpty(str2) ? 8 : 0);
        if (!TextUtils.isEmpty(str2)) {
            GlideUtils.loadImageNormal(this.f12232a, imageView2, str2);
        }
        ImageView imageView3 = (ImageView) view.findViewById(R$id.iv_cover_identity);
        String coverIdentityUrl = liveListItemEntity.getCoverIdentityUrl();
        if (!TextUtils.isEmpty(coverIdentityUrl)) {
            i3 = 0;
        }
        imageView3.setVisibility(i3);
        if (!TextUtils.isEmpty(coverIdentityUrl)) {
            GlideUtils.loadImageNormal(this.f12232a, imageView3, coverIdentityUrl);
        }
        ImageView imageView4 = (ImageView) view.findViewById(R$id.iv_cover);
        String str3 = TextUtils.isEmpty(liveListItemEntity.liveCoverUrl) ? liveListItemEntity.avatar : liveListItemEntity.liveCoverUrl;
        if (liveListItemEntity.isAd) {
            GlideUtils.loadAdBannerImageForRoundView(this.f12232a, imageView4, str3, R$drawable.fq_ic_placeholder_corners);
            return;
        }
        GlideUtils.loadImage(this.f12232a, imageView4, str3, R$drawable.fq_ic_placeholder_corners);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_pay_ticket);
        if (!liveListItemEntity.isPayLiveTicket() || !liveListItemEntity.isOnLiving()) {
            textView2.setVisibility(4);
            return;
        }
        textView2.setVisibility(0);
        Context context = this.f12232a;
        textView2.setText(context.getString(R$string.fq_pay_ticket_price, AppUtils.formatMoneyUnitStr(context, liveListItemEntity.getPayLivePrice(), false)));
    }
}
