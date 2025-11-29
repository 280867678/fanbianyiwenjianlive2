package com.tomatolive.library.p400ui.adapter;

import android.support.p019v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.BannerEntity;
import com.tomatolive.library.model.LiveEntity;
import com.tomatolive.library.p400ui.view.widget.bgabanner.BGABanner;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.DateUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.StringUtils;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.adapter.HomeLiveAllAdapter */
/* loaded from: classes5.dex */
public class HomeLiveAllAdapter extends BaseMultiItemQuickAdapter<LiveEntity, BaseViewHolder> {
    public static final int IMG_BANNER = 2;
    public static final int IMG_TEXT = 1;
    private Fragment fragment;

    public HomeLiveAllAdapter(List<LiveEntity> list) {
        super(list);
        this.fragment = null;
        addItemType();
    }

    public HomeLiveAllAdapter(Fragment fragment, List<LiveEntity> list) {
        super(list);
        this.fragment = null;
        this.fragment = fragment;
        addItemType();
    }

    private void addItemType() {
        addItemType(1, C14375R.C14379layout.fq_item_list_live_view_new);
        addItemType(2, C14375R.C14379layout.fq_layout_home_all_banner_view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, LiveEntity liveEntity) {
        int itemViewType = baseViewHolder.getItemViewType();
        boolean z = false;
        if (itemViewType == 1) {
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
            Fragment fragment = this.fragment;
            if (fragment != null) {
                GlideUtils.loadAdBannerImageForRoundView(fragment, imageView4, str3, C14375R.C14377drawable.fq_ic_placeholder_corners);
            } else {
                GlideUtils.loadAdBannerImageForRoundView(this.mContext, imageView4, str3, C14375R.C14377drawable.fq_ic_placeholder_corners);
            }
            TextView textView = (TextView) baseViewHolder.getView(C14375R.C14378id.tv_pay_ticket);
            if (!liveEntity.isPayLiveTicket() || !isLiving(liveEntity)) {
                textView.setVisibility(4);
                return;
            }
            textView.setVisibility(0);
            textView.setText(this.mContext.getString(C14375R.string.fq_pay_ticket_price, AppUtils.formatMoneyUnitStr(this.mContext, liveEntity.getPayLivePrice(), false)));
        } else if (itemViewType == 2) {
            BGABanner bGABanner = (BGABanner) baseViewHolder.getView(C14375R.C14378id.iv_banner);
            List<BannerEntity> imgBannerItem = AppUtils.getImgBannerItem(liveEntity.bannerList);
            if (imgBannerItem != null && !imgBannerItem.isEmpty()) {
                bGABanner.setAdapter(new BGABanner.Adapter() { // from class: com.tomatolive.library.ui.adapter.-$$Lambda$HomeLiveAllAdapter$KC3F1ZQKmMZDoFKu6VU8Eqdeffk
                    @Override // com.tomatolive.library.p400ui.view.widget.bgabanner.BGABanner.Adapter
                    public final void fillBannerItem(BGABanner bGABanner2, View view, Object obj, int i2) {
                        HomeLiveAllAdapter.this.lambda$convert$0$HomeLiveAllAdapter(bGABanner2, (ImageView) view, (BannerEntity) obj, i2);
                    }
                });
                bGABanner.setData(imgBannerItem, null);
                if (imgBannerItem.size() > 1) {
                    z = true;
                }
                bGABanner.setAutoPlayAble(z);
                bGABanner.setDelegate(new BGABanner.Delegate() { // from class: com.tomatolive.library.ui.adapter.-$$Lambda$HomeLiveAllAdapter$C6n3sBbrF_XI7IwQ2sQE8KMC6jw
                    @Override // com.tomatolive.library.p400ui.view.widget.bgabanner.BGABanner.Delegate
                    public final void onBannerItemClick(BGABanner bGABanner2, View view, Object obj, int i2) {
                        HomeLiveAllAdapter.this.lambda$convert$1$HomeLiveAllAdapter(bGABanner2, (ImageView) view, (BannerEntity) obj, i2);
                    }
                });
            }
        }
    }

    public /* synthetic */ void lambda$convert$0$HomeLiveAllAdapter(BGABanner bGABanner, ImageView imageView, BannerEntity bannerEntity, int i) {
        GlideUtils.loadAdBannerImageForRoundView(this.mContext, imageView, bannerEntity.img, C14375R.C14377drawable.fq_shape_default_banner_cover_bg);
    }

    public /* synthetic */ void lambda$convert$1$HomeLiveAllAdapter(BGABanner bGABanner, ImageView imageView, BannerEntity bannerEntity, int i) {
        AppUtils.clickBannerEvent(this.mContext, bannerEntity);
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
