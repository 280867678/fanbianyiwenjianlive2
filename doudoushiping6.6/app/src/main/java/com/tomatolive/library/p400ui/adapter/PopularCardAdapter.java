package com.tomatolive.library.p400ui.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jakewharton.rxbinding2.p260a.C7794o;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.PopularCardEntity;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import java.util.concurrent.TimeUnit;

/* renamed from: com.tomatolive.library.ui.adapter.PopularCardAdapter */
/* loaded from: classes5.dex */
public class PopularCardAdapter extends BaseQuickAdapter<PopularCardEntity, BaseViewHolder> {
    private OnPopularCardListener listener;

    /* renamed from: com.tomatolive.library.ui.adapter.PopularCardAdapter$OnPopularCardListener */
    /* loaded from: classes5.dex */
    public interface OnPopularCardListener {
        void onItemClick(PopularCardEntity popularCardEntity);
    }

    public PopularCardAdapter(int i) {
        super(i);
    }

    public void setOnPopularCardListener(OnPopularCardListener onPopularCardListener) {
        this.listener = onPopularCardListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, final PopularCardEntity popularCardEntity) {
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_card_style), popularCardEntity.coverUrl, C14375R.C14377drawable.fq_ic_week_star_popularity_card_default);
        baseViewHolder.setText(C14375R.C14378id.tv_card_value, getCardValue(popularCardEntity));
        baseViewHolder.setText(C14375R.C14378id.tv_card_time, this.mContext.getString(C14375R.string.fq_popular_card_time, popularCardEntity.duration));
        baseViewHolder.setText(C14375R.C14378id.tv_card_remaining, this.mContext.getString(C14375R.string.fq_popular_card_remaining, popularCardEntity.validDays));
        C7794o.m43912d(baseViewHolder.itemView).m15110m(500L, TimeUnit.MILLISECONDS).subscribe(new SimpleRxObserver<Object>() { // from class: com.tomatolive.library.ui.adapter.PopularCardAdapter.1
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                if (PopularCardAdapter.this.listener != null) {
                    PopularCardAdapter.this.listener.onItemClick(popularCardEntity);
                }
            }
        });
    }

    private String getCardValue(PopularCardEntity popularCardEntity) {
        return popularCardEntity.name + " + " + popularCardEntity.addition;
    }
}
