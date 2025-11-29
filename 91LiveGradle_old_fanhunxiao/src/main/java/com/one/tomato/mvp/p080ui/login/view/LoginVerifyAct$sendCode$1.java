package com.one.tomato.mvp.p080ui.login.view;

import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.mvp.p080ui.login.presenter.LoginPresenter;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.utils.TimerTaskUtil;
import com.one.tomato.widget.ClearEditText;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.login.view.LoginVerifyAct$sendCode$1 */
/* compiled from: LoginVerifyAct.kt */
public final class LoginVerifyAct$sendCode$1 implements Runnable {
    final /* synthetic */ LoginVerifyAct this$0;

    LoginVerifyAct$sendCode$1(LoginVerifyAct loginVerifyAct) {
        this.this$0 = loginVerifyAct;
    }

    public final void run() {
        ((ClearEditText) this.this$0._$_findCachedViewById(R$id.et_input_code)).setText("");
        this.this$0.showWaitingDialog();
        if (this.this$0.loginQuickType == 6) {
            LoginPresenter access$getMPresenter$p = LoginVerifyAct.access$getMPresenter$p(this.this$0);
            if (access$getMPresenter$p != null) {
                access$getMPresenter$p.senMail(this.this$0.account, 5);
            }
        } else {
            LoginPresenter access$getMPresenter$p2 = LoginVerifyAct.access$getMPresenter$p(this.this$0);
            if (access$getMPresenter$p2 != null) {
                StringBuilder sb = new StringBuilder();
                DomainServer instance = DomainServer.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
                sb.append(instance.getServerUrl());
                sb.append("/app/login/loginSmsCode");
                access$getMPresenter$p2.requestPhoneCode(sb.toString(), this.this$0.country_code, this.this$0.account, 5);
            }
        }
        TimerTaskUtil.getInstance().onStart(60, new TimerTaskUtil.TimeTask(this) {
            /* class com.one.tomato.mvp.p080ui.login.view.LoginVerifyAct$sendCode$1.C24591 */
            final /* synthetic */ LoginVerifyAct$sendCode$1 this$0;

            /* JADX WARN: Incorrect args count in method signature: ()V */
            {
                this.this$0 = r1;
            }

            @Override // com.one.tomato.utils.TimerTaskUtil.TimeTask
            public void position(int i) {
                TextView textView = (TextView) this.this$0.this$0._$_findCachedViewById(R$id.tv_get_code);
                Intrinsics.checkExpressionValueIsNotNull(textView, "tv_get_code");
                textView.setText(String.valueOf(i) + "s");
                TextView textView2 = (TextView) this.this$0.this$0._$_findCachedViewById(R$id.tv_get_code);
                Intrinsics.checkExpressionValueIsNotNull(textView2, "tv_get_code");
                textView2.setEnabled(false);
            }

            @Override // com.one.tomato.utils.TimerTaskUtil.TimeTask
            public void stop() {
                ((TextView) this.this$0.this$0._$_findCachedViewById(R$id.tv_get_code)).setText(R.string.register_get_code);
                TextView textView = (TextView) this.this$0.this$0._$_findCachedViewById(R$id.tv_get_code);
                Intrinsics.checkExpressionValueIsNotNull(textView, "tv_get_code");
                textView.setEnabled(true);
            }
        });
    }
}
