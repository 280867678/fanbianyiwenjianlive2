package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.ModifyPasswordContract;
import com.seven.movie.pay.mvp.model.entity.req.ModifyPasswordq;
import com.seven.movie.pay.mvp.p097ui.activity.ModifyPasswordActivity;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class ModifyPasswordPresenter extends HLWBasePresenter<ModifyPasswordContract.Model, ModifyPasswordContract.View> {
    private String invationCode;
    private String newPassword;
    private String oldPassword;
    private int stepType;
    private int type;

    @Inject
    public ModifyPasswordPresenter(ModifyPasswordContract.Model model, ModifyPasswordContract.View view) {
        super(model, view);
    }

    public static void startActivity(Context context, Bundle bundle) {
        Intent intent = new Intent(context, ModifyPasswordActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        Bundle extras = intent.getExtras();
        this.type = extras.getInt("type");
        this.invationCode = extras.getString(ApiConstant.DATA);
        if (this.type == 101) {
            setOneStep();
        } else {
            setTwoStep();
        }
    }

    public void setStatus() {
        int i = this.stepType;
        if (i == 1) {
            this.oldPassword = ((ModifyPasswordContract.View) this.mRootView).getPassword();
            setFirstPassword();
        } else if (i == 2) {
            this.newPassword = ((ModifyPasswordContract.View) this.mRootView).getPassword();
            if (this.newPassword.equals(StringUtils.emptyString(this.oldPassword))) {
                ((ModifyPasswordContract.View) this.mRootView).showMessage("与旧密码相同，请重新输入");
            } else {
                setThreeStep();
            }
        } else if (i == 3) {
            setPassword();
        }
    }

    public boolean setKeyDownBack() {
        int i = this.stepType;
        if (i == 3) {
            setStepType(2);
            showNoClearTwoStep();
            return true;
        } else if (i != 1 && i != 2) {
            return false;
        } else {
            ((ModifyPasswordContract.View) this.mRootView).killMyself();
            return true;
        }
    }

    public void setOneStep() {
        this.stepType = 1;
        ((ModifyPasswordContract.View) this.mRootView).showOneStep();
    }

    public void setTwoStep() {
        this.stepType = 2;
        ((ModifyPasswordContract.View) this.mRootView).showTwoStep();
    }

    public void setThreeStep() {
        this.stepType = 3;
        ((ModifyPasswordContract.View) this.mRootView).showThreeStep();
    }

    public void setPassword() {
        ModifyPasswordq modifyPasswordq = new ModifyPasswordq();
        if (!this.newPassword.equals(((ModifyPasswordContract.View) this.mRootView).getPassword())) {
            ((ModifyPasswordContract.View) this.mRootView).showMessage("与新密码不同，请重新输入");
            return;
        }
        modifyPasswordq.setCaptcha(StringUtils.emptyString(this.invationCode));
        modifyPasswordq.setPrePassword(this.oldPassword);
        modifyPasswordq.setPassword(this.newPassword);
        ((ModifyPasswordContract.Model) this.mModel).setPassword(modifyPasswordq).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.ModifyPasswordPresenter.1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
                EventBus.getDefault().post(true, EventBusHub.CLOSE_PASSWORD);
                EventBus.getDefault().post(1, EventBusHub.REFRESH_USERINFO);
                if (!SessionManager.getDefault().getSessionUser().isWithdrawPwd()) {
                    ((ModifyPasswordContract.View) ((BasePresenter) ModifyPasswordPresenter.this).mRootView).showMessage("设置交易密码成功");
                } else {
                    ((ModifyPasswordContract.View) ((BasePresenter) ModifyPasswordPresenter.this).mRootView).showMessage("修改交易密码成功");
                }
                if (!TextUtils.isEmpty(ModifyPasswordPresenter.this.getInvationCode())) {
                    EventBus.getDefault().post(true, "close_modify_password");
                }
                ((ModifyPasswordContract.View) ((BasePresenter) ModifyPasswordPresenter.this).mRootView).killMyself();
            }
        });
    }

    public void setFirstPassword() {
        ModifyPasswordq modifyPasswordq = new ModifyPasswordq();
        modifyPasswordq.setPrePassword(this.oldPassword);
        ((ModifyPasswordContract.Model) this.mModel).setPassword(modifyPasswordq).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.ModifyPasswordPresenter.2
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
                ModifyPasswordPresenter.this.setTwoStep();
            }
        });
    }

    public void setTitle() {
        if (!SessionManager.getDefault().getSessionUser().isWithdrawPwd()) {
            ((ModifyPasswordContract.View) this.mRootView).setTitleText(C5080R.string.set_pay_password);
        } else {
            ((ModifyPasswordContract.View) this.mRootView).setTitleText(C5080R.string.modify_pay_password);
        }
    }

    public void setLeftTitleOnClick() {
        int i = this.stepType;
        if (i == 3) {
            setStepType(2);
            showNoClearTwoStep();
        } else if (i == 1 || i == 2) {
            ((ModifyPasswordContract.View) this.mRootView).killMyself();
        }
    }

    public void showNoClearTwoStep() {
        ((ModifyPasswordContract.View) this.mRootView).setNoClearDataTwoStep(this.newPassword);
    }

    public void setStepType(int i) {
        this.stepType = i;
    }

    public int getStepType() {
        return this.stepType;
    }

    public String getInvationCode() {
        return this.invationCode;
    }

    @Subscriber(tag = "close_modify_password")
    public void closeActivity(boolean z) {
        ((ModifyPasswordContract.View) this.mRootView).killMyself();
    }
}
