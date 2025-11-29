package com.seven.movie.agent.mvp.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.seven.movie.agent.R;
import com.seven.movie.agent.mvp.model.rep.PromotionFriendp;
import com.seven.movie.commonres.utils.HideUtils;

/* loaded from: classes9.dex */
public class PromoteFriendAdapter extends BaseQuickAdapter<PromotionFriendp, BaseViewHolder> {
    private OnPromoteListener onPromoteListener;

    /* loaded from: classes8.dex */
    public interface OnPromoteListener {
        void onPromoteItem(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$convert$0(View view) {
    }

    public PromoteFriendAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(final BaseViewHolder baseViewHolder, PromotionFriendp promotionFriendp) {
        baseViewHolder.setText(R.id.tv_num, HideUtils.hidePhoneNo(StringUtils.emptyString(promotionFriendp.getCellphone())));
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_invate);
        if (promotionFriendp.isPromotionAgent()) {
            baseViewHolder.setText(R.id.tv_invate, "已邀请");
            baseViewHolder.setBackgroundRes(R.id.tv_invate, R.drawable.tv_friend_grey_bg);
            baseViewHolder.setTextColor(R.id.tv_invate, ContextCompat.getColor(this.mContext, R.color.text_dd));
            ((TextView) baseViewHolder.getView(R.id.tv_invate)).setOnClickListener($$Lambda$PromoteFriendAdapter$rKiZFLhV1Wgx2ToF12hVe18GGc.INSTANCE);
            return;
        }
        textView.setText("邀请");
        baseViewHolder.setBackgroundRes(R.id.tv_invate, R.drawable.tv_friend_yellow_bg);
        baseViewHolder.setTextColor(R.id.tv_invate, ContextCompat.getColor(this.mContext, R.color.theme));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.agent.mvp.adapter.-$$Lambda$PromoteFriendAdapter$h7hm8Eq3YB815q_16_Q966aTVtY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PromoteFriendAdapter.this.lambda$convert$1$PromoteFriendAdapter(baseViewHolder, view);
            }
        });
    }

    public /* synthetic */ void lambda$convert$1$PromoteFriendAdapter(BaseViewHolder baseViewHolder, View view) {
        OnPromoteListener onPromoteListener = this.onPromoteListener;
        if (onPromoteListener != null) {
            onPromoteListener.onPromoteItem(baseViewHolder.getLayoutPosition() - getHeaderLayoutCount());
        }
    }

    public void setOnPromoteListener(OnPromoteListener onPromoteListener) {
        this.onPromoteListener = onPromoteListener;
    }
}
