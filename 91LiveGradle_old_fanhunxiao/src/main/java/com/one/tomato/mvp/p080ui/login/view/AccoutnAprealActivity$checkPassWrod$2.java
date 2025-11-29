package com.one.tomato.mvp.p080ui.login.view;

import com.one.tomato.entity.ApprealBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;

/* renamed from: com.one.tomato.mvp.ui.login.view.AccoutnAprealActivity$checkPassWrod$2 */
/* compiled from: AccoutnAprealActivity.kt */
public final class AccoutnAprealActivity$checkPassWrod$2 extends ApiDisposableObserver<ApprealBean> {
    final /* synthetic */ AccoutnAprealActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    AccoutnAprealActivity$checkPassWrod$2(AccoutnAprealActivity accoutnAprealActivity) {
        this.this$0 = accoutnAprealActivity;
    }

    public void onResult(ApprealBean apprealBean) {
        this.this$0.hideWaitingDialog();
        AccoutnAprealActivity.access$checkPassWordSucess(this.this$0, apprealBean);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.hideWaitingDialog();
    }
}
