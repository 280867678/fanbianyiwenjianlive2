package com.one.tomato.mvp.p080ui.login.view;

import android.support.p002v4.app.NotificationCompat;
import com.one.tomato.R$id;
import com.one.tomato.mvp.p080ui.login.presenter.RegisterPresenter;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.widget.ClearEditText;
import java.util.LinkedHashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.login.view.ForgetPsActivity$login$1 */
/* compiled from: ForgetPsActivity.kt */
public final class ForgetPsActivity$login$1 implements Runnable {
    final /* synthetic */ String $validate;
    final /* synthetic */ ForgetPsActivity this$0;

    ForgetPsActivity$login$1(ForgetPsActivity forgetPsActivity, String str) {
        this.this$0 = forgetPsActivity;
        this.$validate = str;
    }

    public final void run() {
        String str;
        this.this$0.showWaitingDialog();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = this.this$0.type;
        if (i == 1) {
            ClearEditText clearEditText = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_phone);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText, "et_phone");
            String obj = clearEditText.getText().toString();
            if (obj != null) {
                linkedHashMap.put("phone", StringsKt__StringsKt.trim(obj).toString());
                StringBuilder sb = new StringBuilder();
                DomainServer instance = DomainServer.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
                sb.append(instance.getServerUrl());
                sb.append("/app/memberInfo/resetPasswordByPhone");
                str = sb.toString();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
        } else if (i != 2) {
            str = "";
        } else {
            ClearEditText clearEditText2 = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_input_email);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText2, "et_input_email");
            String obj2 = clearEditText2.getText().toString();
            if (obj2 != null) {
                linkedHashMap.put(NotificationCompat.CATEGORY_EMAIL, StringsKt__StringsKt.trim(obj2).toString());
                StringBuilder sb2 = new StringBuilder();
                DomainServer instance2 = DomainServer.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(instance2, "DomainServer.getInstance()");
                sb2.append(instance2.getServerUrl());
                sb2.append("/app/email/resetPasswordByEmail");
                str = sb2.toString();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
        }
        ClearEditText clearEditText3 = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_input_ps1);
        Intrinsics.checkExpressionValueIsNotNull(clearEditText3, "et_input_ps1");
        String obj3 = clearEditText3.getText().toString();
        if (obj3 != null) {
            linkedHashMap.put("firstNewPassword", StringsKt__StringsKt.trim(obj3).toString());
            ClearEditText clearEditText4 = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_input_ps2);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText4, "et_input_ps2");
            String obj4 = clearEditText4.getText().toString();
            if (obj4 != null) {
                linkedHashMap.put("secondNewPassword", StringsKt__StringsKt.trim(obj4).toString());
                linkedHashMap.put("sec", this.this$0.sec);
                String str2 = this.$validate;
                if (str2 == null) {
                    str2 = "";
                }
                linkedHashMap.put("validate", str2);
                RegisterPresenter access$getMPresenter$p = ForgetPsActivity.access$getMPresenter$p(this.this$0);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.requestLogin(str, linkedHashMap, true);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }
}
