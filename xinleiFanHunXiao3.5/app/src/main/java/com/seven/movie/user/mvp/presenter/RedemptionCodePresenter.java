package com.seven.movie.user.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.user.mvp.contract.RedemptionCodeContract;
import com.seven.movie.user.mvp.model.entity.rep.Redemptionp;
import com.seven.movie.user.mvp.p113ui.activity.RedemptionCodeActivity;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;

@ActivityScope
/* loaded from: classes6.dex */
public class RedemptionCodePresenter extends HLWBasePresenter<RedemptionCodeContract.Model, RedemptionCodeContract.View> {
    private static final String NO_LOGIN_CODE = "2037";

    @Inject
    public RedemptionCodePresenter(RedemptionCodeContract.Model model, RedemptionCodeContract.View view) {
        super(model, view);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, RedemptionCodeActivity.class));
    }

    public static void startActivity(Context context, Bundle bundle) {
        Intent intent = new Intent(context, RedemptionCodeActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        ((RedemptionCodeContract.View) this.mRootView).setShowType(intent.getExtras().getInt("type"));
    }

    public void setRedemptionCode(String str) {
        ((RedemptionCodeContract.Model) this.mModel).setRedemptionInfo(str).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<Redemptionp>(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.RedemptionCodePresenter.1
            public void onSuccessHandler(Redemptionp redemptionp) {
                ((RedemptionCodeContract.View) ((BasePresenter) RedemptionCodePresenter.this).mRootView).success(redemptionp);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String str2) {
                if (str2.contains(RedemptionCodePresenter.NO_LOGIN_CODE)) {
                    ((RedemptionCodeContract.View) ((BasePresenter) RedemptionCodePresenter.this).mRootView).initIsLogin();
                } else {
                    super.onErrorHandlerMsg(str2);
                }
            }
        });
    }
}
