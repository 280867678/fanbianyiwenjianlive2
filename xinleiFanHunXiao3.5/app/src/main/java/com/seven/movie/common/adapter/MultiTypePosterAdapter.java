package com.seven.movie.common.adapter;

import androidx.annotation.Nullable;
import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.seven.movie.common.adapter.multi.MultiTypePoster;
import com.seven.movie.common.adapter.provider.AvatarItemProvider;
import com.seven.movie.common.adapter.provider.BannerItemProvider;
import com.seven.movie.common.adapter.provider.LineViewProvider;
import com.seven.movie.common.adapter.provider.PosterViewHeaderProvider;
import com.seven.movie.common.adapter.provider.PosterViewItemProvider;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class MultiTypePosterAdapter extends MultipleItemRvAdapter<MultiTypePoster, HLWBaseViewHolder> {
    private int playType;

    public MultiTypePosterAdapter() {
        super(new ArrayList());
        finishInitialize();
    }

    public MultiTypePosterAdapter(int i) {
        super(new ArrayList());
        this.playType = i;
        finishInitialize();
    }

    public MultiTypePosterAdapter(@Nullable List<MultiTypePoster> list) {
        super(list);
        finishInitialize();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getViewType(MultiTypePoster multiTypePoster) {
        return multiTypePoster.getPosterType();
    }

    @Override // com.chad.library.adapter.base.MultipleItemRvAdapter
    public void registerItemProvider() {
        this.mProviderDelegate.registerProvider(new BannerItemProvider());
        this.mProviderDelegate.registerProvider(new LineViewProvider());
        this.mProviderDelegate.registerProvider(new PosterViewHeaderProvider());
        this.mProviderDelegate.registerProvider(new PosterViewItemProvider(this.playType));
        this.mProviderDelegate.registerProvider(new AvatarItemProvider());
    }

    public void setBannerStyle(int i) {
        BannerItemProvider bannerItemProvider = (BannerItemProvider) this.mProviderDelegate.getItemProvider(1);
        if (bannerItemProvider != null) {
            bannerItemProvider.setBannerStyle(i);
        }
    }
}
