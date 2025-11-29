package com.seven.movie.agent.mvp.adapter.provider;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonservice.operation.bean.CUPromote;
import com.seven.movie.commonservice.wallet.bean.PromotionGamep;

class UniversalPromotionProvider$1 implements OnClickListener {
    final /* synthetic */ UniversalPromotionProvider this$0;
    final /* synthetic */ PromotionGamep val$promotionGamep;

    UniversalPromotionProvider$1(UniversalPromotionProvider universalPromotionProvider, PromotionGamep promotionGamep) {
        this.this$0 = universalPromotionProvider;
        this.val$promotionGamep = promotionGamep;
    }

    public void onClick(View view) {
        if (UniversalPromotionProvider.access$000(this.this$0) != null) {
            UniversalPromotionProvider.access$000(this.this$0).onShareUrl(this.val$promotionGamep);
            view = this.val$promotionGamep;
            if (view != null) {
                new CUPromote(2, view.getId()).record();
            }
        }
    }
}
