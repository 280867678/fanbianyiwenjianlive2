package com.one.tomato.mvp.p080ui.login.view;

import android.widget.EditText;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.mvp.p080ui.login.presenter.LoginPresenter;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.utils.TimerTaskUtil;
import com.one.tomato.widget.ClearEditText;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.login.view.LoginActivity$sendCode$1 */
/* compiled from: LoginActivity.kt */
public final class LoginActivity$sendCode$1 implements Runnable {
    final /* synthetic */ LoginActivity this$0;

    LoginActivity$sendCode$1(LoginActivity loginActivity) {
        this.this$0 = loginActivity;
    }

    public final void run() {
        LoginPresenter access$getMPresenter$p;
        ((ClearEditText) this.this$0._$_findCachedViewById(R$id.et_input_code)).setText("");
        this.this$0.showWaitingDialog();
        if (this.this$0.loginType == 3 && (access$getMPresenter$p = LoginActivity.access$getMPresenter$p(this.this$0)) != null) {
            StringBuilder sb = new StringBuilder();
            DomainServer instance = DomainServer.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
            sb.append(instance.getServerUrl());
            sb.append("/app/login/loginSmsCode");
            String sb2 = sb.toString();
            EditText editText = (EditText) this.this$0._$_findCachedViewById(R$id.et_country_code);
            Intrinsics.checkExpressionValueIsNotNull(editText, "et_country_code");
            String obj = editText.getText().toString();
            ClearEditText clearEditText = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_phone);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText, "et_phone");
            access$getMPresenter$p.requestPhoneCode(sb2, obj, clearEditText.getText().toString(), 5);
        }
        TimerTaskUtil.getInstance().onStart(60, new TimerTaskUtil.TimeTask(this) {
            /* class com.one.tomato.mvp.p080ui.login.view.LoginActivity$sendCode$1.C24581 */
            final /* synthetic */ LoginActivity$sendCode$1 this$0;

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
