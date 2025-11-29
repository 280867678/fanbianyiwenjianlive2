package com.slzhibo.library.ui.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.BaseUserEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveListItemEntity;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseMultiItemQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.live.HomeLiveAdapterUtils;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType;
import java.util.List;

public class HomeLiveAllAdapter extends BaseMultiItemQuickAdapter<LiveEntity, BaseViewHolder> {
    private String virtualCityName = null;

    public HomeLiveAllAdapter(List<LiveEntity> list) {
        super(list);
        addItemType();
    }

    private void addItemType() {
        addItemType(1, R.layout.fq_item_list_live_view_new);
        addItemType(2, R.layout.fq_layout_home_all_banner_view);
        addItemType(3, R.layout.fq_layout_home_all_dynamic_view);
        addItemType(4, R.layout.fq_item_list_live_view_new_empty);
        addItemType(5, R.layout.fq_layout_home_all_live_banner_view);
        addItemType(6, R.layout.fq_ml_layout_hot_banner);
    }

    protected void convert(BaseViewHolder baseViewHolder, LiveEntity liveEntity) {
        if (liveEntity != null) {
            int itemViewType = baseViewHolder.getItemViewType();
            boolean z = true;
            if (itemViewType == 1) {
                HomeLiveAdapterUtils.convert(this.mContext, baseViewHolder, liveEntity, this.virtualCityName);
            } else if (itemViewType == 2) {
                r10 = (BGABanner) baseViewHolder.getView(R.id.iv_banner);
                liveEntity = liveEntity.bannerList;
                if (liveEntity != null) {
                    if (!liveEntity.isEmpty()) {
                        r10.setAdapter(new -$$Lambda$HomeLiveAllAdapter$kE_Y3awkoKAKuuCkoVFTojbJw40());
                        r10.setData(liveEntity, null);
                        if (liveEntity.size() <= 1) {
                            z = false;
                        }
                        r10.setAutoPlayAble(z);
                        r10.setDelegate(new -$$Lambda$HomeLiveAllAdapter$wTYOakC9yr9ZWY5SGzznCmQHxMY());
                    }
                }
            } else if (itemViewType == 3) {
                liveEntity = liveEntity.bannerList;
                TextView textView = (TextView) baseViewHolder.getView(R.id.tv_dynamic_content);
                TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_dynamic_content_2);
                TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_dynamic_empty);
                TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_dynamic_more);
                if (liveEntity == null || liveEntity.isEmpty()) {
                    textView.setVisibility(4);
                    textView2.setVisibility(4);
                    textView4.setVisibility(4);
                    textView3.setVisibility(0);
                } else {
                    textView4.setVisibility(0);
                    textView.setVisibility(0);
                    textView2.setVisibility(4);
                    textView3.setVisibility(4);
                    textView.setText(((BannerEntity) liveEntity.get(0)).content);
                    if (liveEntity.size() >= 2) {
                        textView2.setVisibility(0);
                        textView2.setText(((BannerEntity) liveEntity.get(1)).content);
                    }
                }
                baseViewHolder.addOnClickListener(new int[]{R.id.tv_dynamic_content});
                baseViewHolder.addOnClickListener(new int[]{R.id.tv_dynamic_content_2});
                baseViewHolder.addOnClickListener(new int[]{R.id.tv_dynamic_more});
            } else if (itemViewType == 5) {
                r10 = (BGABanner) baseViewHolder.getView(R.id.iv_live_banner);
                liveEntity = liveEntity.liveCarousel;
                if (!(liveEntity == null || liveEntity.isEmpty())) {
                    r10.setIndicatorVisibility(false);
                    r10.setAllowUserScrollable(false);
                    if (liveEntity.size() <= 1) {
                        z = false;
                    }
                    r10.setAutoPlayAble(z);
                    r10.setData(R.layout.fq_item_list_live_view_new, liveEntity, null);
                    r10.setAdapter(new HomeLiveBannerAdapter(this.mContext));
                    r10.setDelegate(new -$$Lambda$HomeLiveAllAdapter$7PvttrvSNiXy7QB4HjJDFByI0M8());
                }
            } else if (itemViewType == 6) {
                BGABanner bGABanner = (BGABanner) baseViewHolder.getView(R.id.banner);
                ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_default_cover);
                liveEntity = liveEntity.bannerList;
                if (liveEntity != null) {
                    if (!liveEntity.isEmpty()) {
                        bGABanner.setVisibility(0);
                        imageView.setVisibility(4);
                        bGABanner.setAdapter(new -$$Lambda$HomeLiveAllAdapter$iOG64dSJ3EfULyzQhA-fweJPI-k());
                        if (liveEntity.size() <= 1) {
                            z = false;
                        }
                        bGABanner.setAutoPlayAble(z);
                        bGABanner.setData(liveEntity, null);
                        bGABanner.setDelegate(new -$$Lambda$HomeLiveAllAdapter$EOtdIjbXWtZ0iJIAtrUGKe__6rk());
                    }
                }
                bGABanner.setVisibility(4);
                imageView.setVisibility(0);
                GlideUtils.loadRoundCornersImage(this.mContext, imageView, R.drawable.fq_shape_default_banner_cover_bg, 6, CornerType.ALL);
            }
        }
    }

    public /* synthetic */ void lambda$convert$0$HomeLiveAllAdapter(BGABanner bGABanner, ImageView imageView, BannerEntity bannerEntity, int i) {
        GlideUtils.loadImageForAllFormat(this.mContext, imageView, bannerEntity.img, R.drawable.fq_shape_default_banner_cover_bg);
    }

    public /* synthetic */ void lambda$convert$1$HomeLiveAllAdapter(BGABanner bGABanner, ImageView imageView, BannerEntity bannerEntity, int i) {
        AppUtils.clickBannerEvent(this.mContext, bannerEntity);
    }

    public /* synthetic */ void lambda$convert$2$HomeLiveAllAdapter(BGABanner bGABanner, View view, Object obj, int i) {
        if ((obj instanceof LiveListItemEntity) != null) {
            LiveListItemEntity liveListItemEntity = (LiveListItemEntity) obj;
            if (liveListItemEntity != null) {
                AppUtils.startSLLiveActivity(this.mContext, formatLiveEntity(liveListItemEntity), "2", this.mContext.getString(R.string.fq_hot_list));
            }
        }
    }

    public /* synthetic */ void lambda$convert$3$HomeLiveAllAdapter(BGABanner bGABanner, ImageView imageView, BannerEntity bannerEntity, int i) {
        GlideUtils.loadImageForAllFormat(this.mContext, imageView, bannerEntity.img, R.drawable.fq_shape_default_banner_cover_bg);
    }

    public /* synthetic */ void lambda$convert$4$HomeLiveAllAdapter(BGABanner bGABanner, ImageView imageView, BannerEntity bannerEntity, int i) {
        AppUtils.clickBannerEvent(this.mContext, bannerEntity);
    }

    public void setVirtualCityName(String str) {
        this.virtualCityName = str;
        notifyDataSetChanged();
    }

    private LiveEntity formatLiveEntity(LiveListItemEntity liveListItemEntity) {
        BaseUserEntity liveEntity = new LiveEntity();
        liveEntity.markerUrl = liveListItemEntity.markerUrl;
        liveEntity.expGrade = liveListItemEntity.expGrade;
        liveEntity.openId = liveListItemEntity.openId;
        liveEntity.liveType = liveListItemEntity.liveType;
        liveEntity.chargeType = liveListItemEntity.chargeType;
        liveEntity.coverIdentityUrl = liveListItemEntity.coverIdentityUrl;
        liveEntity.liveCount = liveListItemEntity.liveCount;
        liveEntity.pullStreamUrl = liveListItemEntity.pullStreamUrl;
        liveEntity.appId = liveListItemEntity.appId;
        liveEntity.popularity = liveListItemEntity.popularity;
        liveEntity.nickname = liveListItemEntity.nickname;
        liveEntity.tag = liveListItemEntity.tag;
        liveEntity.liveStatus = liveListItemEntity.liveStatus;
        liveEntity.ticketPrice = liveListItemEntity.ticketPrice;
        liveEntity.sex = liveListItemEntity.sex;
        liveEntity.avatar = liveListItemEntity.avatar;
        liveEntity.userId = liveListItemEntity.userId;
        liveEntity.liveId = liveListItemEntity.liveId;
        liveEntity.topic = liveListItemEntity.topic;
        liveEntity.liveCoverUrl = liveListItemEntity.liveCoverUrl;
        liveEntity.otherChannelCoverIdentityUrl = liveListItemEntity.otherChannelCoverIdentityUrl;
        liveEntity.isPrivateAnchor = liveListItemEntity.isPrivateAnchor;
        liveEntity.privateAnchorPrice = liveListItemEntity.privateAnchorPrice;
        return liveEntity;
    }
}
