package com.seven.movie.community.mvp.ui.adapter.item;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.delayclick.HOnClickListener;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.community.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/item/CommunityAdsItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "model", "p2", "", TtmlNode.TAG_LAYOUT, "viewType", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class CommunityAdsItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 2;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return R.layout.item_community_ads;
    }

    public void convert(@NotNull HLWBaseViewHolder holder, @Nullable MultiTypeItem multiTypeItem, int i) {
        final PBootADs pBootADs;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (multiTypeItem != null && (pBootADs = (PBootADs) multiTypeItem.getData()) != null) {
            ImageView ivCover = (ImageView) holder.getView(R.id.iv_ads_cover);
            holder.setText(R.id.iv_ads_title, pBootADs.getTitle());
            holder.setText(R.id.tv_ads_content, pBootADs.getContent());
            Intrinsics.checkNotNullExpressionValue(ivCover, "ivCover");
            HImageConfig hImageConfig = new HImageConfig(ivCover.getContext());
            hImageConfig.loadImg((ImageView) holder.getView(R.id.iv_ads_avatar), pBootADs.getIcon(), R.drawable.bg_avtar, true);
            hImageConfig.loadRounderImage(ivCover, pBootADs.getThumbnailUrl(), R.drawable.bg_ads_image, (int) DeviceUtils.dpToPixel(ivCover.getContext(), 8.0f));
            ivCover.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.adapter.item.CommunityAdsItemProvider$convert$1$2
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    EventBus.getDefault().post(PBootADs.this, EventBusHub.AD.CLICK_BOOT_ADS);
                }
            });
            ((TextView) holder.getView(R.id.rtv_ads_click)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.adapter.item.CommunityAdsItemProvider$convert$1$3
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    EventBus.getDefault().post(PBootADs.this, EventBusHub.AD.CLICK_BOOT_ADS);
                }
            });
        }
    }
}
