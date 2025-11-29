package com.one.tomato.mvp.p080ui.login.view;

import android.text.TextUtils;
import android.view.View;
import com.one.tomato.R$id;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.widget.ClearEditText;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.login.view.LoginVerifyAct$addOnclick$2 */
/* compiled from: LoginVerifyAct.kt */
public final class LoginVerifyAct$addOnclick$2 implements View.OnClickListener {
    final /* synthetic */ LoginVerifyAct this$0;

    LoginVerifyAct$addOnclick$2(LoginVerifyAct loginVerifyAct) {
        this.this$0 = loginVerifyAct;
    }

    public final void onClick(View view) {
        ClearEditText clearEditText = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_input_code);
        Intrinsics.checkExpressionValueIsNotNull(clearEditText, "et_input_code");
        if (TextUtils.isEmpty(clearEditText.getText().toString())) {
            ToastUtil.showCenterToast(AppUtil.getString(R.string.register_input_code));
        } else {
            this.this$0.showImageVer();
        }
    }
}
