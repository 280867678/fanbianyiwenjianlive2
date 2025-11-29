package com.seven.movie.agent.mvp.adapter.provider;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.adapter.UniversalPromotionNewAdapter;
import com.seven.movie.agent.mvp.model.req.MultiTypeData;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.operation.bean.CUPromote;
import com.seven.movie.commonservice.wallet.bean.PromotionGamep;

/* loaded from: classes9.dex */
public class UniversalPromotionProvider extends BaseItemProvider<MultiTypeData, HLWBaseViewHolder> {
    private UniversalPromotionNewAdapter.OnClickLisenter onClickLisenter;

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 1;
    }

    public UniversalPromotionProvider(UniversalPromotionNewAdapter.OnClickLisenter onClickLisenter) {
        this.onClickLisenter = onClickLisenter;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C3715R.C3722layout.item_universal;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypeData multiTypeData, int i) {
        if (multiTypeData.getData() != null && (multiTypeData.getData() instanceof PromotionGamep)) {
            final PromotionGamep promotionGamep = (PromotionGamep) multiTypeData.getData();
            int i2 = C3715R.C3720id.tv_cash_back;
            hLWBaseViewHolder.setText(i2, "返利" + promotionGamep.getRate());
            new HImageConfig(this.mContext).loadImg((ImageView) hLWBaseViewHolder.getView(C3715R.C3720id.iv_game), promotionGamep.getLogoUrl());
            hLWBaseViewHolder.getView(C3715R.C3720id.iv_game).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.agent.mvp.adapter.provider.UniversalPromotionProvider.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (UniversalPromotionProvider.this.onClickLisenter != null) {
                        UniversalPromotionProvider.this.onClickLisenter.onShareUrl(promotionGamep);
                        PromotionGamep promotionGamep2 = promotionGamep;
                        if (promotionGamep2 != null) {
                            new CUPromote(2, promotionGamep2.getId()).record();
                        }
                    }
                }
            });
        }
    }
}
