package com.one.tomato.mvp.p080ui.login.view;

import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;

/* renamed from: com.one.tomato.mvp.ui.login.view.AccoutnAprealActivity$checkAccount$2 */
/* compiled from: AccoutnAprealActivity.kt */
public final class AccoutnAprealActivity$checkAccount$2 extends ApiDisposableObserver<Object> {
    final /* synthetic */ AccoutnAprealActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    AccoutnAprealActivity$checkAccount$2(AccoutnAprealActivity accoutnAprealActivity) {
        this.this$0 = accoutnAprealActivity;
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResult(Object obj) {
        this.this$0.hideWaitingDialog();
        AccoutnAprealActivity.access$checkAccountSucess(this.this$0);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.hideWaitingDialog();
    }
}
