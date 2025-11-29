package com.seven.movie.home.mvp.ui.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.home.R;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/UpAdProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/chad/library/adapter/base/BaseViewHolder;", "()V", "convert", "", "viewHolder", "model", "p2", "", "layout", "viewType", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UpAdProvider extends BaseItemProvider<MultiTypeItem, BaseViewHolder> {
    public int viewType() {
        return 23;
    }

    public int layout() {
        return R.layout.item_home_up_ad;
    }

    public void convert(@Nullable BaseViewHolder baseViewHolder, @Nullable MultiTypeItem multiTypeItem, int i) {
        i = 0;
        baseViewHolder = baseViewHolder != null ? (ImageView) baseViewHolder.getView(R.id.iv_item_home_up_ad) : null;
        HImageConfig hImageConfig = new HImageConfig(this.mContext);
        hImageConfig.providerPlaceholderPosterVertical();
        multiTypeItem = multiTypeItem != null ? (PBootADs) multiTypeItem.getData() : null;
        if (multiTypeItem != null) {
            i = multiTypeItem.getThumbnailUrl();
        }
        if (!(baseViewHolder == null || i == 0)) {
            hImageConfig.loadRounderImage(baseViewHolder, i, 4);
        }
        if (baseViewHolder != null) {
            baseViewHolder.setOnClickListener(new UpAdProvider$convert$1(multiTypeItem, 1000));
        }
    }
}
