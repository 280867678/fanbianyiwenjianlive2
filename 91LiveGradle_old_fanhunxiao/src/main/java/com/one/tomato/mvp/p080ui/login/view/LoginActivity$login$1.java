package com.one.tomato.mvp.p080ui.login.view;

import android.widget.EditText;
import com.one.tomato.R$id;
import com.one.tomato.mvp.p080ui.login.presenter.LoginPresenter;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.widget.ClearEditText;
import java.util.LinkedHashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.login.view.LoginActivity$login$1 */
/* compiled from: LoginActivity.kt */
public final class LoginActivity$login$1 implements Runnable {
    final /* synthetic */ String $validate;
    final /* synthetic */ LoginActivity this$0;

    LoginActivity$login$1(LoginActivity loginActivity, String str) {
        this.this$0 = loginActivity;
        this.$validate = str;
    }

    public final void run() {
        LoginActivity loginActivity = this.this$0;
        loginActivity.hideKeyBoard(loginActivity);
        this.this$0.showWaitingDialog();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "/app/memberInfo/userAccountLogin";
        if (2 == this.this$0.loginType) {
            ClearEditText clearEditText = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_account);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText, "et_account");
            String obj = clearEditText.getText().toString();
            int length = obj.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = obj.charAt(!z ? i : length) <= ' ';
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            linkedHashMap.put("account", obj.subSequence(i, length + 1).toString());
            ClearEditText clearEditText2 = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_password);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText2, "et_password");
            String obj2 = clearEditText2.getText().toString();
            if (obj2 != null) {
                linkedHashMap.put("password", StringsKt__StringsKt.trim(obj2).toString());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
        } else if (3 == this.this$0.loginType) {
            ClearEditText clearEditText3 = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_phone);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText3, "et_phone");
            String obj3 = clearEditText3.getText().toString();
            int length2 = obj3.length() - 1;
            int i2 = 0;
            boolean z3 = false;
            while (i2 <= length2) {
                boolean z4 = obj3.charAt(!z3 ? i2 : length2) <= ' ';
                if (!z3) {
                    if (!z4) {
                        z3 = true;
                    } else {
                        i2++;
                    }
                } else if (!z4) {
                    break;
                } else {
                    length2--;
                }
            }
            linkedHashMap.put("phoneNum", obj3.subSequence(i2, length2 + 1).toString());
            EditText editText = (EditText) this.this$0._$_findCachedViewById(R$id.et_country_code);
            Intrinsics.checkExpressionValueIsNotNull(editText, "et_country_code");
            String obj4 = editText.getText().toString();
            if (obj4 != null) {
                linkedHashMap.put("countryCode", StringsKt__StringsKt.trim(obj4).toString());
                ClearEditText clearEditText4 = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_input_code);
                Intrinsics.checkExpressionValueIsNotNull(clearEditText4, "et_input_code");
                linkedHashMap.put("smsCode", clearEditText4.getText().toString());
                str = "/app/login/userSmsLogin";
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
        } else if (this.this$0.loginType == 10) {
            linkedHashMap.put("account", this.this$0.loginLastAccount);
            ClearEditText clearEditText5 = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_password);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText5, "et_password");
            String obj5 = clearEditText5.getText().toString();
            if (obj5 != null) {
                linkedHashMap.put("password", StringsKt__StringsKt.trim(obj5).toString());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
        } else {
            str = "";
        }
        String str2 = this.$validate;
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("validate", str2);
        LoginPresenter access$getMPresenter$p = LoginActivity.access$getMPresenter$p(this.this$0);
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
