package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.common.use.util.StringUtils;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.contract.ModifyPasswordContract.Model;
import com.seven.movie.pay.mvp.contract.ModifyPasswordContract.View;
import com.seven.movie.pay.mvp.model.entity.req.ModifyPasswordq;
import com.seven.movie.pay.mvp.ui.activity.ModifyPasswordActivity;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class ModifyPasswordPresenter extends HLWBasePresenter<Model, View> {
    private String invationCode;
    private String newPassword;
    private String oldPassword;
    private int stepType;
    private int type;

    @Inject
    public ModifyPasswordPresenter(Model model, View view) {
        super(model, view);
    }

    public static void startActivity(Context context, Bundle bundle) {
        Intent intent = new Intent(context, ModifyPasswordActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    public void init(Intent intent) {
        super.init(intent);
        intent = intent.getExtras();
        this.type = intent.getInt("type");
        this.invationCode = intent.getString(ApiConstant.DATA);
        if (this.type == 101) {
            setOneStep();
        } else {
            setTwoStep();
        }
    }

    public void setStatus() {
        int i = this.stepType;
        if (i == 1) {
            this.oldPassword = ((View) this.mRootView).getPassword();
            setFirstPassword();
        } else if (i == 2) {
            this.newPassword = ((View) this.mRootView).getPassword();
            if (this.newPassword.equals(StringUtils.emptyString(this.oldPassword))) {
                ((View) this.mRootView).showMessage("与旧密码相同，请重新输入");
                return;
            }
            setThreeStep();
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
        }
        if (i != 1) {
            if (i != 2) {
                return false;
            }
        }
        ((View) this.mRootView).killMyself();
        return true;
    }

    public void setOneStep() {
        this.stepType = 1;
        ((View) this.mRootView).showOneStep();
    }

    public void setTwoStep() {
        this.stepType = 2;
        ((View) this.mRootView).showTwoStep();
    }

    public void setThreeStep() {
        this.stepType = 3;
        ((View) this.mRootView).showThreeStep();
    }

    public void setPassword() {
        ModifyPasswordq modifyPasswordq = new ModifyPasswordq();
        if (this.newPassword.equals(((View) this.mRootView).getPassword())) {
            modifyPasswordq.setCaptcha(StringUtils.emptyString(this.invationCode));
            modifyPasswordq.setPrePassword(this.oldPassword);
            modifyPasswordq.setPassword(this.newPassword);
            ((Model) this.mModel).setPassword(modifyPasswordq).compose(compose(this.mApplication, this.mRootView)).subscribe(new ModifyPasswordPresenter$1(this, this.mApplication));
            return;
        }
        ((View) this.mRootView).showMessage("与新密码不同，请重新输入");
    }

    public void setFirstPassword() {
        ModifyPasswordq modifyPasswordq = new ModifyPasswordq();
        modifyPasswordq.setPrePassword(this.oldPassword);
        ((Model) this.mModel).setPassword(modifyPasswordq).compose(compose(this.mApplication, this.mRootView)).subscribe(new ModifyPasswordPresenter$2(this, this.mApplication));
    }

    public void setTitle() {
        if (SessionManager.getDefault().getSessionUser().isWithdrawPwd()) {
            ((View) this.mRootView).setTitleText(R.string.modify_pay_password);
        } else {
            ((View) this.mRootView).setTitleText(R.string.set_pay_password);
        }
    }

    public void setLeftTitleOnClick() {
        int i = this.stepType;
        if (i == 3) {
            setStepType(2);
            showNoClearTwoStep();
        } else if (i == 1 || i == 2) {
            ((View) this.mRootView).killMyself();
        }
    }

    public void showNoClearTwoStep() {
        ((View) this.mRootView).setNoClearDataTwoStep(this.newPassword);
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
        ((View) this.mRootView).killMyself();
    }
}
