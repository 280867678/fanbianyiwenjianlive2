package com.one.tomato.mvp.p080ui.login.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.one.tomato.R$id;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.login.view.RegisterActivity$addListener$16 */
/* compiled from: RegisterActivity.kt */
public final class RegisterActivity$addListener$16 implements TextWatcher {
    final /* synthetic */ RegisterActivity this$0;

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RegisterActivity$addListener$16(RegisterActivity registerActivity) {
        this.this$0 = registerActivity;
    }

    public void afterTextChanged(Editable editable) {
        Intrinsics.checkParameterIsNotNull(editable, "s");
        boolean z = true;
        this.this$0.isPSInput1 = editable.length() > 0;
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.tv_input_ps_next);
        Intrinsics.checkExpressionValueIsNotNull(textView, "tv_input_ps_next");
        if (!(this.this$0.isPSInput1) || !(this.this$0.isPSInput2)) {
            z = false;
        }
        textView.setEnabled(z);
    }
}
