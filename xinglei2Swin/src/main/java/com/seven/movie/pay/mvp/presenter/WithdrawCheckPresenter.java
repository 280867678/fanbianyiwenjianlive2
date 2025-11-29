package com.seven.movie.pay.mvp.presenter;

import android.content.Intent;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.mvp.contract.WithdrawCheckContract.Model;
import com.seven.movie.pay.mvp.contract.WithdrawCheckContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.FindAuditRecordp;
import javax.inject.Inject;

@ActivityScope
public class WithdrawCheckPresenter extends HLWBasePresenter<Model, View> {
    private String desc = "";
    private PopupWindowService mPopupWindowService = ((PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE));

    @Inject
    public WithdrawCheckPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Intent intent) {
        super.init(intent);
        ((View) this.mRootView).showTitle();
        findAuditRecord();
        findAuditDescription();
    }

    public void rightOnClick() {
        if (StringUtils.isNotEmpty(this.desc)) {
            this.mPopupWindowService.withdrawCheck(((View) this.mRootView).getHActivity(), this.desc.replace(IOUtils.LINE_SEPARATOR_UNIX, "\n\n"));
            return;
        }
        ToastUtils.showShort("数据丢失");
    }

    public void findAuditRecord() {
        ((Model) this.mModel).findAuditRecord().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<FindAuditRecordp>(this.mApplication) {
            public void onSuccessHandler(FindAuditRecordp findAuditRecordp) throws Exception {
                ((View) WithdrawCheckPresenter.this.mRootView).setGridValue(findAuditRecordp);
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((View) WithdrawCheckPresenter.this.mRootView).setGridValue(null);
            }
        });
    }

    public void findAuditDescription() {
        ((Model) this.mModel).findAuditDescription().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<String>(this.mApplication) {
            public void onSuccessHandler(String str) throws Exception {
                WithdrawCheckPresenter.this.desc = str;
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
            }
        });
    }
}
