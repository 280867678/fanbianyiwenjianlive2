package com.one.tomato.mvp.p080ui.login.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.one.tomato.R$id;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.login.view.RegisterActivity$addListener$9 */
/* compiled from: RegisterActivity.kt */
public final class RegisterActivity$addListener$9 implements TextWatcher {
    final /* synthetic */ RegisterActivity this$0;

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RegisterActivity$addListener$9(RegisterActivity registerActivity) {
        this.this$0 = registerActivity;
    }

    public void afterTextChanged(Editable editable) {
        Intrinsics.checkParameterIsNotNull(editable, "s");
        boolean z = true;
        this.this$0.isEmailInput = editable.length() > 0;
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.tv_get_code);
        Intrinsics.checkExpressionValueIsNotNull(textView, "tv_get_code");
        textView.setEnabled(this.this$0.isEmailInput);
        TextView textView2 = (TextView) this.this$0._$_findCachedViewById(R$id.tv_input_account_next);
        Intrinsics.checkExpressionValueIsNotNull(textView2, "tv_input_account_next");
        if (!(this.this$0.isEmailInput) || !(this.this$0.isEmailCodeInput)) {
            z = false;
        }
        textView2.setEnabled(z);
    }
}
