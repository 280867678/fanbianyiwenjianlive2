package com.seven.movie.agent.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.PaymentDetailContract;
import com.seven.movie.agent.mvp.p063ui.activity.PaymentDetailActivity;
import com.seven.movie.common.base.HLWBasePresenter;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes9.dex */
public class PaymentDetailPresenter extends HLWBasePresenter<PaymentDetailContract.Model, PaymentDetailContract.View> {
    @Inject
    public PaymentDetailPresenter(PaymentDetailContract.Model model, PaymentDetailContract.View view) {
        super(model, view);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, PaymentDetailActivity.class));
    }
}
