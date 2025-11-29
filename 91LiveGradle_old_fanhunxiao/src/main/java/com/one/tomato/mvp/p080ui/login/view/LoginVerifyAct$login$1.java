package com.one.tomato.mvp.p080ui.login.view;

import android.support.p002v4.app.NotificationCompat;
import com.one.tomato.R$id;
import com.one.tomato.mvp.p080ui.login.presenter.LoginPresenter;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.widget.ClearEditText;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.login.view.LoginVerifyAct$login$1 */
/* compiled from: LoginVerifyAct.kt */
public final class LoginVerifyAct$login$1 implements Runnable {
    final /* synthetic */ String $validate;
    final /* synthetic */ LoginVerifyAct this$0;

    LoginVerifyAct$login$1(LoginVerifyAct loginVerifyAct, String str) {
        this.this$0 = loginVerifyAct;
        this.$validate = str;
    }

    public final void run() {
        String str;
        this.this$0.showWaitingDialog();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.this$0.loginQuickType == 6) {
            ClearEditText clearEditText = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_input_code);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText, "et_input_code");
            linkedHashMap.put("verifyCode", clearEditText.getText().toString());
            linkedHashMap.put(NotificationCompat.CATEGORY_EMAIL, this.this$0.account);
            str = "/app/login/userEmailCodeLogin";
        } else {
            linkedHashMap.put("phoneNum", this.this$0.account);
            linkedHashMap.put("countryCode", this.this$0.country_code);
            ClearEditText clearEditText2 = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_input_code);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText2, "et_input_code");
            linkedHashMap.put("smsCode", clearEditText2.getText().toString());
            str = "/app/login/userSmsLogin";
        }
        String str2 = this.$validate;
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("validate", str2);
        LoginPresenter access$getMPresenter$p = LoginVerifyAct.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            StringBuilder sb = new StringBuilder();
            DomainServer instance = DomainServer.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
            sb.append(instance.getServerUrl());
            sb.append(str);
            access$getMPresenter$p.requestLogin(sb.toString(), linkedHashMap, true);
        }
    }
}
