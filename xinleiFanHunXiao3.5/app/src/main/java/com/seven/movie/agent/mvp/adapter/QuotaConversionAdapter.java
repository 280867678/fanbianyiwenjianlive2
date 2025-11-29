package com.seven.movie.agent.mvp.adapter;

import androidx.annotation.Nullable;
import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.seven.movie.agent.mvp.adapter.provider.QuotaConversionBalanceProvider;
import com.seven.movie.agent.mvp.adapter.provider.QuotaConversionOtherProvider;
import com.seven.movie.agent.mvp.model.req.MultiTypeData;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class QuotaConversionAdapter extends MultipleItemRvAdapter<MultiTypeData, HLWBaseViewHolder> {
    private OnRecyClingClickListener mOnClickLisenter;
    private int platformId;

    /* loaded from: classes9.dex */
    public interface OnRecyClingClickListener {
        void onRecyclingData(int i, int i2);

        void onSwitchData(boolean z);
    }

    public QuotaConversionAdapter(OnRecyClingClickListener onRecyClingClickListener) {
        super(new ArrayList());
        this.mOnClickLisenter = onRecyClingClickListener;
        finishInitialize();
    }

    public QuotaConversionAdapter(OnRecyClingClickListener onRecyClingClickListener, int i) {
        super(new ArrayList());
        this.mOnClickLisenter = onRecyClingClickListener;
        this.platformId = i;
        finishInitialize();
    }

    public QuotaConversionAdapter(@Nullable List<MultiTypeData> list) {
        super(list);
        finishInitialize();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getViewType(MultiTypeData multiTypeData) {
        return multiTypeData.getPosterType();
    }

    @Override // com.chad.library.adapter.base.MultipleItemRvAdapter
    public void registerItemProvider() {
        this.mProviderDelegate.registerProvider(new QuotaConversionBalanceProvider(this.mOnClickLisenter));
        this.mProviderDelegate.registerProvider(new QuotaConversionOtherProvider(this.platformId));
    }
}
