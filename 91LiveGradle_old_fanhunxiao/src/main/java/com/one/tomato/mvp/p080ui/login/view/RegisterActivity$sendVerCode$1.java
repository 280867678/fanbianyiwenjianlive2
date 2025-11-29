package com.one.tomato.mvp.p080ui.login.view;

import android.text.Editable;
import android.widget.EditText;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.mvp.p080ui.login.presenter.RegisterPresenter;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.utils.TimerTaskUtil;
import com.one.tomato.widget.ClearEditText;
import com.totfq.liverr.R;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.login.view.RegisterActivity$sendVerCode$1 */
/* compiled from: RegisterActivity.kt */
public final class RegisterActivity$sendVerCode$1 implements Runnable {
    final /* synthetic */ RegisterActivity this$0;

    RegisterActivity$sendVerCode$1(RegisterActivity registerActivity) {
        this.this$0 = registerActivity;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0049, code lost:
        if (r2 != null) goto L_0x0056;
     */
    public final void run() {
        String str;
        Editable text;
        String obj;
        ((ClearEditText) this.this$0._$_findCachedViewById(R$id.et_verify_code)).setText("");
        int i = this.this$0.type;
        if (i == 1) {
            RegisterPresenter access$getMPresenter$p = RegisterActivity.access$getMPresenter$p(this.this$0);
            if (access$getMPresenter$p != null) {
                StringBuilder sb = new StringBuilder();
                DomainServer instance = DomainServer.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
                sb.append(instance.getServerUrl());
                sb.append("/app/memberInfo/sendVerifyCode");
                String sb2 = sb.toString();
                EditText editText = (EditText) this.this$0._$_findCachedViewById(R$id.et_country_code);
                Intrinsics.checkExpressionValueIsNotNull(editText, "et_country_code");
                String obj2 = editText.getText().toString();
                ClearEditText clearEditText = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_phone);
                Intrinsics.checkExpressionValueIsNotNull(clearEditText, "et_phone");
                access$getMPresenter$p.requestPhoneCode(sb2, obj2, clearEditText.getText().toString(), 4);
            }
            this.this$0.phoneCode = "";
        } else if (i == 2) {
            RegisterPresenter access$getMPresenter$p2 = RegisterActivity.access$getMPresenter$p(this.this$0);
            if (access$getMPresenter$p2 != null) {
                ClearEditText clearEditText2 = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_input_email);
                if (!(clearEditText2 == null || (text = clearEditText2.getText()) == null || (obj = text.toString()) == null)) {
                    if (obj != null) {
                        str = StringsKt__StringsKt.trim(obj).toString();
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                }
                str = "";
                access$getMPresenter$p2.senMail(str, 4);
            }
            this.this$0.emailCode = "";
        }
        TimerTaskUtil.getInstance().onStart(60, new TimerTaskUtil.TimeTask(this) {
            /* class com.one.tomato.mvp.p080ui.login.view.RegisterActivity$sendVerCode$1.C24601 */
            final /* synthetic */ RegisterActivity$sendVerCode$1 this$0;

            /* JADX WARN: Incorrect args count in method signature: ()V */
            {
                this.this$0 = r1;
            }

            @Override // com.one.tomato.utils.TimerTaskUtil.TimeTask
            public void position(int i) {
                TextView textView = (TextView) this.this$0.this$0._$_findCachedViewById(R$id.tv_get_code);
                Intrinsics.checkExpressionValueIsNotNull(textView, "tv_get_code");
                textView.setText(String.valueOf(i) + "s");
                TextView textView2 = (TextView) this.this$0.this$0._$_findCachedViewById(R$id.tv_get_code);
                Intrinsics.checkExpressionValueIsNotNull(textView2, "tv_get_code");
                textView2.setEnabled(false);
            }

            @Override // com.one.tomato.utils.TimerTaskUtil.TimeTask
            public void stop() {
                ((TextView) this.this$0.this$0._$_findCachedViewById(R$id.tv_get_code)).setText(R.string.register_get_code);
                TextView textView = (TextView) this.this$0.this$0._$_findCachedViewById(R$id.tv_get_code);
                Intrinsics.checkExpressionValueIsNotNull(textView, "tv_get_code");
                textView.setEnabled(true);
            }
        });
    }
}
