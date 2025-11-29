package com.one.tomato.mvp.p080ui.login.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.one.tomato.R$id;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.login.view.ForgetPsActivity$addListener$11 */
/* compiled from: ForgetPsActivity.kt */
public final class ForgetPsActivity$addListener$11 implements TextWatcher {
    final /* synthetic */ ForgetPsActivity this$0;

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    ForgetPsActivity$addListener$11(ForgetPsActivity forgetPsActivity) {
        this.this$0 = forgetPsActivity;
    }

    public void afterTextChanged(Editable editable) {
        Intrinsics.checkParameterIsNotNull(editable, "s");
        boolean z = true;
        ForgetPsActivity.access$setCodeInput$p(this.this$0, editable.length() > 0);
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.tv_input_account_next);
        Intrinsics.checkExpressionValueIsNotNull(textView, "tv_input_account_next");
        if (!ForgetPsActivity.access$isPhoneInput$p(this.this$0) || !ForgetPsActivity.access$isCodeInput$p(this.this$0)) {
            z = false;
        }
        textView.setEnabled(z);
    }
}
