package com.seven.movie.community.mvp.ui.adapter.item;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.community.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/item/CommunityAdsItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "model", "p2", "", "layout", "viewType", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityAdsItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    public int viewType() {
        return 2;
    }

    public int layout() {
        return R.layout.item_community_ads;
    }

    public void convert(@NotNull HLWBaseViewHolder hLWBaseViewHolder, @Nullable MultiTypeItem multiTypeItem, int i) {
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "holder");
        if (multiTypeItem != null) {
            PBootADs pBootADs = (PBootADs) multiTypeItem.getData();
            if (pBootADs != null) {
                ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.iv_ads_avatar);
                ImageView imageView2 = (ImageView) hLWBaseViewHolder.getView(R.id.iv_ads_cover);
                hLWBaseViewHolder.setText(R.id.iv_ads_title, pBootADs.getTitle());
                hLWBaseViewHolder.setText(R.id.tv_ads_content, pBootADs.getContent());
                Intrinsics.checkNotNullExpressionValue(imageView2, "ivCover");
                HImageConfig hImageConfig = new HImageConfig(imageView2.getContext());
                hImageConfig.loadImg(imageView, pBootADs.getIcon(), R.drawable.bg_avtar, true);
                hImageConfig.loadRounderImage(imageView2, pBootADs.getThumbnailUrl(), R.drawable.bg_ads_image, (int) DeviceUtils.dpToPixel(imageView2.getContext(), 8.0f));
                imageView2.setOnClickListener(new CommunityAdsItemProvider$convert$1$2(pBootADs));
                ((TextView) hLWBaseViewHolder.getView(R.id.rtv_ads_click)).setOnClickListener(new CommunityAdsItemProvider$convert$1$3(pBootADs));
            }
        }
    }
}
