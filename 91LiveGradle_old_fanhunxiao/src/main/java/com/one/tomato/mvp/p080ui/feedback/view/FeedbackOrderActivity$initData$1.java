package com.one.tomato.mvp.p080ui.feedback.view;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.one.tomato.entity.RechargeProblemOrder;
import com.one.tomato.mvp.p080ui.feedback.adapter.FeedbackOrderAdapter;
import com.one.tomato.mvp.p080ui.feedback.presenter.FeedbackOrderPresenter;
import com.one.tomato.utils.DBUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackOrderActivity$initData$1 */
/* compiled from: FeedbackOrderActivity.kt */
public final class FeedbackOrderActivity$initData$1 implements FeedbackOrderAdapter.FeedbackOrderAdapterListener {
    final /* synthetic */ FeedbackOrderActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    FeedbackOrderActivity$initData$1(FeedbackOrderActivity feedbackOrderActivity) {
        this.this$0 = feedbackOrderActivity;
    }

    @Override // com.one.tomato.mvp.p080ui.feedback.adapter.FeedbackOrderAdapter.FeedbackOrderAdapterListener
    public void onItemClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        this.this$0.showWaitingDialog();
        FeedbackOrderPresenter access$getMPresenter$p = FeedbackOrderActivity.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            int memberId = DBUtil.getMemberId();
            FeedbackOrderAdapter access$getAdapter$p = FeedbackOrderActivity.access$getAdapter$p(this.this$0);
            RechargeProblemOrder rechargeProblemOrder = access$getAdapter$p != null ? (RechargeProblemOrder) access$getAdapter$p.getItem(i) : null;
            if (rechargeProblemOrder != null) {
                Intrinsics.checkExpressionValueIsNotNull(rechargeProblemOrder, "adapter?.getItem(position)!!");
                access$getMPresenter$p.requestCheckOrder(memberId, rechargeProblemOrder);
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
