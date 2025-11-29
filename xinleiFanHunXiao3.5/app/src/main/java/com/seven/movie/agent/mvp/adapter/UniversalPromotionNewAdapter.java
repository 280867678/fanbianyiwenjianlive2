package com.seven.movie.agent.mvp.adapter;

import androidx.annotation.Nullable;
import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.seven.movie.agent.mvp.adapter.provider.UniversalPromotionNoDataProvider;
import com.seven.movie.agent.mvp.adapter.provider.UniversalPromotionProvider;
import com.seven.movie.agent.mvp.model.req.MultiTypeData;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.wallet.bean.PromotionGamep;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class UniversalPromotionNewAdapter extends MultipleItemRvAdapter<MultiTypeData, HLWBaseViewHolder> {
    private OnClickLisenter onClickLisenter;

    /* loaded from: classes.dex */
    public interface OnClickLisenter {
        void onShareUrl(PromotionGamep promotionGamep);
    }

    public UniversalPromotionNewAdapter(OnClickLisenter onClickLisenter) {
        super(new ArrayList());
        this.onClickLisenter = onClickLisenter;
        finishInitialize();
    }

    public UniversalPromotionNewAdapter(@Nullable List<MultiTypeData> list) {
        super(list);
        finishInitialize();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getViewType(MultiTypeData multiTypeData) {
        return multiTypeData.getPosterType();
    }

    @Override // com.chad.library.adapter.base.MultipleItemRvAdapter
    public void registerItemProvider() {
        this.mProviderDelegate.registerProvider(new UniversalPromotionProvider(this.onClickLisenter));
        this.mProviderDelegate.registerProvider(new UniversalPromotionNoDataProvider());
    }
}
