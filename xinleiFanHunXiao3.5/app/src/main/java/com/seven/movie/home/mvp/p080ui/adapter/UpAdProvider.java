package com.seven.movie.home.mvp.p080ui.adapter;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.delayclick.HOnClickListener;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.home.C4541R;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/UpAdProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/chad/library/adapter/base/BaseViewHolder;", "()V", "convert", "", "viewHolder", "model", "p2", "", TtmlNode.TAG_LAYOUT, "viewType", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.UpAdProvider */
/* loaded from: classes12.dex */
public final class UpAdProvider extends BaseItemProvider<MultiTypeItem, BaseViewHolder> {
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 23;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4541R.C4548layout.item_home_up_ad;
    }

    public void convert(@Nullable BaseViewHolder baseViewHolder, @Nullable MultiTypeItem multiTypeItem, int i) {
        final PBootADs pBootADs;
        String str = null;
        ImageView imageView = baseViewHolder != null ? (ImageView) baseViewHolder.getView(C4541R.C4546id.iv_item_home_up_ad) : null;
        HImageConfig hImageConfig = new HImageConfig(this.mContext);
        hImageConfig.providerPlaceholderPosterVertical();
        if (multiTypeItem != null) {
            pBootADs = (PBootADs) multiTypeItem.getData();
        } else {
            pBootADs = null;
        }
        if (pBootADs != null) {
            str = pBootADs.getThumbnailUrl();
        }
        if (!(imageView == null || str == null)) {
            hImageConfig.loadRounderImage(imageView, str, 4);
        }
        if (imageView != null) {
            imageView.setOnClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.home.mvp.ui.adapter.UpAdProvider$convert$1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    EventBus.getDefault().post(PBootADs.this, EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS);
                }
            });
        }
    }
}
