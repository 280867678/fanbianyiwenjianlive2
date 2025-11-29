package com.seven.movie.pay.mvp.presenter;

import android.content.Intent;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.mvp.contract.WithdrawCheckContract;
import com.seven.movie.pay.mvp.model.entity.rep.FindAuditRecordp;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes2.dex */
public class WithdrawCheckPresenter extends HLWBasePresenter<WithdrawCheckContract.Model, WithdrawCheckContract.View> {
    private String desc = "";
    private PopupWindowService mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);

    @Inject
    public WithdrawCheckPresenter(WithdrawCheckContract.Model model, WithdrawCheckContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        ((WithdrawCheckContract.View) this.mRootView).showTitle();
        findAuditRecord();
        findAuditDescription();
    }

    public void rightOnClick() {
        if (StringUtils.isNotEmpty(this.desc)) {
            this.mPopupWindowService.withdrawCheck(((WithdrawCheckContract.View) this.mRootView).getHActivity(), this.desc.replace(IOUtils.LINE_SEPARATOR_UNIX, "\n\n"));
            return;
        }
        ToastUtils.showShort("数据丢失");
    }

    public void findAuditRecord() {
        ((WithdrawCheckContract.Model) this.mModel).findAuditRecord().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<FindAuditRecordp>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.WithdrawCheckPresenter.1
            public void onSuccessHandler(FindAuditRecordp findAuditRecordp) throws Exception {
                ((WithdrawCheckContract.View) ((BasePresenter) WithdrawCheckPresenter.this).mRootView).setGridValue(findAuditRecordp);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((WithdrawCheckContract.View) ((BasePresenter) WithdrawCheckPresenter.this).mRootView).setGridValue(null);
            }
        });
    }

    public void findAuditDescription() {
        ((WithdrawCheckContract.Model) this.mModel).findAuditDescription().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<String>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.WithdrawCheckPresenter.2
            public void onSuccessHandler(String str) throws Exception {
                WithdrawCheckPresenter.this.desc = str;
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
            }
        });
    }
}
