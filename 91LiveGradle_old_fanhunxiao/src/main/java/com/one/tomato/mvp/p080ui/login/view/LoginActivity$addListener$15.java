package com.one.tomato.mvp.p080ui.login.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.one.tomato.R$id;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.login.view.LoginActivity$addListener$15 */
/* compiled from: LoginActivity.kt */
public final class LoginActivity$addListener$15 implements TextWatcher {
    final /* synthetic */ LoginActivity this$0;

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    LoginActivity$addListener$15(LoginActivity loginActivity) {
        this.this$0 = loginActivity;
    }

    public void afterTextChanged(Editable editable) {
        Intrinsics.checkParameterIsNotNull(editable, "s");
        boolean z = true;
        this.this$0.isInputAccount = editable.length() > 0;
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.tv_get_code);
        Intrinsics.checkExpressionValueIsNotNull(textView, "tv_get_code");
        textView.setEnabled(this.this$0.isInputAccount);
        TextView textView2 = (TextView) this.this$0._$_findCachedViewById(R$id.tv_login);
        Intrinsics.checkExpressionValueIsNotNull(textView2, "tv_login");
        if (!(this.this$0.isInputAccount) || !(this.this$0.isInputPassword)) {
            z = false;
        }
        textView2.setEnabled(z);
    }
}
