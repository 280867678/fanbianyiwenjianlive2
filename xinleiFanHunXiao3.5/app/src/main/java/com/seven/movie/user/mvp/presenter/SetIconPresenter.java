package com.seven.movie.user.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.user.mvp.contract.SetIconContract;
import com.seven.movie.user.mvp.p113ui.activity.SetIconActivity;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class SetIconPresenter extends HLWBasePresenter<SetIconContract.Model, SetIconContract.View> {
    @Inject
    public SetIconPresenter(SetIconContract.Model model, SetIconContract.View view) {
        super(model, view);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, SetIconActivity.class));
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
    }

    public void setSelectIcon(int i) {
        ((SetIconContract.View) this.mRootView).setSelectIcon(i);
    }

    public void setSelectNormalStatus(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            ((SetIconContract.View) this.mRootView).setNormalIcon(i2);
        }
    }
}
