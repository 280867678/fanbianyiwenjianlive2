package com.one.tomato.mvp.p080ui.login.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.one.tomato.R$id;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.login.view.LoginActivity$addListener$16 */
/* compiled from: LoginActivity.kt */
public final class LoginActivity$addListener$16 implements TextWatcher {
    final /* synthetic */ LoginActivity this$0;

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    LoginActivity$addListener$16(LoginActivity loginActivity) {
        this.this$0 = loginActivity;
    }

    public void afterTextChanged(Editable editable) {
        Intrinsics.checkParameterIsNotNull(editable, "s");
        boolean z = false;
        this.this$0.isInputPassword = (editable.length() > 0) && editable.length() >= 6;
        if (2 == this.this$0.loginType) {
            TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.tv_login);
            Intrinsics.checkExpressionValueIsNotNull(textView, "tv_login");
            if ((this.this$0.isInputAccount) && (this.this$0.isInputPassword)) {
                z = true;
            }
            textView.setEnabled(z);
        } else if (this.this$0.loginType == 3) {
            TextView textView2 = (TextView) this.this$0._$_findCachedViewById(R$id.tv_login);
            Intrinsics.checkExpressionValueIsNotNull(textView2, "tv_login");
            if ((this.this$0.isInputPhone) && (this.this$0.isInputPassword)) {
                z = true;
            }
            textView2.setEnabled(z);
        } else if (10 == this.this$0.loginType) {
            TextView textView3 = (TextView) this.this$0._$_findCachedViewById(R$id.tv_login);
            Intrinsics.checkExpressionValueIsNotNull(textView3, "tv_login");
            textView3.setEnabled(true);
        }
    }
}
