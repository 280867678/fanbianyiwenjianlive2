package com.one.tomato.mvp.p080ui.login.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.one.tomato.R$id;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.login.view.LoginActivity$addListener$14 */
/* compiled from: LoginActivity.kt */
public final class LoginActivity$addListener$14 implements TextWatcher {
    final /* synthetic */ LoginActivity this$0;

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    LoginActivity$addListener$14(LoginActivity loginActivity) {
        this.this$0 = loginActivity;
    }

    public void afterTextChanged(Editable editable) {
        Intrinsics.checkParameterIsNotNull(editable, "s");
        boolean z = true;
        this.this$0.isInputPhone = editable.length() > 0;
        if (3 == this.this$0.loginType) {
            TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.tv_login);
            Intrinsics.checkExpressionValueIsNotNull(textView, "tv_login");
            if (!(this.this$0.isInputPhone) || !(this.this$0.isInputCode)) {
                z = false;
            }
            textView.setEnabled(z);
            TextView textView2 = (TextView) this.this$0._$_findCachedViewById(R$id.tv_get_code);
            Intrinsics.checkExpressionValueIsNotNull(textView2, "tv_get_code");
            textView2.setEnabled(this.this$0.isInputPhone);
        }
    }
}
