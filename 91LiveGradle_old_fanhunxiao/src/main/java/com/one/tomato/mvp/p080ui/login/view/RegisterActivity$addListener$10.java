package com.one.tomato.mvp.p080ui.login.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.one.tomato.R$id;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.login.view.RegisterActivity$addListener$10 */
/* compiled from: RegisterActivity.kt */
public final class RegisterActivity$addListener$10 implements TextWatcher {
    final /* synthetic */ RegisterActivity this$0;

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RegisterActivity$addListener$10(RegisterActivity registerActivity) {
        this.this$0 = registerActivity;
    }

    public void afterTextChanged(Editable editable) {
        Intrinsics.checkParameterIsNotNull(editable, "s");
        int i = this.this$0.type;
        boolean z = false;
        if (i == 1) {
            this.this$0.isPhoneCodeInput = editable.length() > 0;
            TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.tv_input_account_next);
            Intrinsics.checkExpressionValueIsNotNull(textView, "tv_input_account_next");
            if ((this.this$0.isPhoneInput) && (this.this$0.isPhoneCodeInput)) {
                z = true;
            }
            textView.setEnabled(z);
            this.this$0.phoneCode = editable.toString();
        } else if (i == 2) {
            this.this$0.isEmailCodeInput = editable.length() > 0;
            TextView textView2 = (TextView) this.this$0._$_findCachedViewById(R$id.tv_input_account_next);
            Intrinsics.checkExpressionValueIsNotNull(textView2, "tv_input_account_next");
            if ((this.this$0.isEmailInput) && (this.this$0.isEmailCodeInput)) {
                z = true;
            }
            textView2.setEnabled(z);
            this.this$0.emailCode = editable.toString();
        }
    }
}
