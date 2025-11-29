package com.one.tomato.utils;

import android.content.Context;
import com.one.tomato.base.BaseActivity;
import com.one.tomato.entity.RechargeAccount;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Functions;

/* compiled from: PostUtils.kt */
public final class PostUtils$requestBalance$2 extends ApiDisposableObserver<RechargeAccount> {
    final /* synthetic */ Functions $callError;
    final /* synthetic */ Function1 $callSuccess;
    final /* synthetic */ Context $mContext;

    PostUtils$requestBalance$2(Context context, Function1 function1, Functions function0) {
        this.$mContext = context;
        this.$callSuccess = function1;
        this.$callError = function0;
    }

    public void onResult(RechargeAccount rechargeAccount) {
        Function1 function1;
        Context context = this.$mContext;
        if (context instanceof BaseActivity) {
            ((BaseActivity) context).hideWaitingDialog();
        }
        Context context2 = this.$mContext;
        if (context2 instanceof MvpBaseActivity) {
            ((MvpBaseActivity) context2).hideWaitingDialog();
        }
        if (rechargeAccount != null && (function1 = this.$callSuccess) != null) {
            Unit unit = (Unit) function1.invoke(String.valueOf(rechargeAccount.balance));
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Context context = this.$mContext;
        if (context instanceof BaseActivity) {
            ((BaseActivity) context).hideWaitingDialog();
        }
        Context context2 = this.$mContext;
        if (context2 instanceof MvpBaseActivity) {
            ((MvpBaseActivity) context2).hideWaitingDialog();
        }
        Functions function0 = this.$callError;
        if (function0 != null) {
            Unit unit = (Unit) function0.invoke();
        }
    }
}
