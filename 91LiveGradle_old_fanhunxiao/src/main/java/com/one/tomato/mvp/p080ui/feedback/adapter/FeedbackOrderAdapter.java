package com.one.tomato.mvp.p080ui.feedback.adapter;

import android.content.Context;
import android.support.p005v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.entity.RechargeProblemOrder;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.slzhibo.library.utils.ConstantUtils;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* renamed from: com.one.tomato.mvp.ui.feedback.adapter.FeedbackOrderAdapter */
/* compiled from: FeedbackOrderAdapter.kt */
public final class FeedbackOrderAdapter extends BaseRecyclerViewAdapter<RechargeProblemOrder> {
    public FeedbackOrderAdapterListener listener;

    /* renamed from: com.one.tomato.mvp.ui.feedback.adapter.FeedbackOrderAdapter$FeedbackOrderAdapterListener */
    /* compiled from: FeedbackOrderAdapter.kt */
    public interface FeedbackOrderAdapterListener {
        void onItemClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i);
    }

    public FeedbackOrderAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.item_feedback_problem_order, recyclerView);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, RechargeProblemOrder rechargeProblemOrder) {
        super.convert(baseViewHolder, (Object) rechargeProblemOrder);
        String str = null;
        if (baseViewHolder != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(AppUtil.getString(R.string.problem_order_id));
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(rechargeProblemOrder != null ? rechargeProblemOrder.getId() : null);
            baseViewHolder.setText(R.id.tv_order, sb.toString());
        }
        if (baseViewHolder != null) {
            baseViewHolder.setText(R.id.tv_money, rechargeProblemOrder != null ? rechargeProblemOrder.getMoney() : null);
        }
        if (baseViewHolder != null) {
            if (rechargeProblemOrder != null) {
                str = rechargeProblemOrder.getDate();
            }
            baseViewHolder.setText(R.id.tv_date, str);
        }
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        super.onRecyclerItemClick(baseQuickAdapter, view, i);
        T t = this.mData.get(i);
        Intrinsics.checkExpressionValueIsNotNull(t, "mData[position]");
        if (t.getIsJinYu() == 1) {
            showJYTipDialog(baseQuickAdapter, view, i);
            return;
        }
        FeedbackOrderAdapterListener feedbackOrderAdapterListener = this.listener;
        if (feedbackOrderAdapterListener != null) {
            feedbackOrderAdapterListener.onItemClick(baseQuickAdapter, view, i);
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            throw null;
        }
    }

    private final void showJYTipDialog(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = (T) new CustomAlertDialog(this.mContext);
        ref$ObjectRef.element.bottomLayoutGone();
        View inflate = LayoutInflater.from(this.mContext).inflate(R.layout.dialog_recharge_feedback_pay_order_tip, (ViewGroup) null);
        ref$ObjectRef.element.setContentView(inflate);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_get);
        ImageLoaderUtil.loadNormalDrawableGif(this.mContext, (ImageView) inflate.findViewById(R.id.iv_demo), R.drawable.recharge_feedback_img_pay_order);
        textView.setOnClickListener(new FeedbackOrderAdapter$showJYTipDialog$1(this, ref$ObjectRef, baseQuickAdapter, inflate, i));
    }

    public final FeedbackOrderAdapterListener getListener() {
        FeedbackOrderAdapterListener feedbackOrderAdapterListener = this.listener;
        if (feedbackOrderAdapterListener != null) {
            return feedbackOrderAdapterListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        throw null;
    }

    public final void setFeedbackOrderAdapterListener(FeedbackOrderAdapterListener feedbackOrderAdapterListener) {
        Intrinsics.checkParameterIsNotNull(feedbackOrderAdapterListener, "listener");
        this.listener = feedbackOrderAdapterListener;
    }
}
