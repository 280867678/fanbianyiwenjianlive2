package com.one.tomato.mvp.p080ui.login.view;

import android.text.Editable;
import android.widget.EditText;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.mvp.p080ui.login.presenter.RegisterPresenter;
import com.one.tomato.utils.TimerTaskUtil;
import com.one.tomato.widget.ClearEditText;
import com.totfq.liverr.R;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.login.view.ForgetPsActivity$sendCode$1 */
/* compiled from: ForgetPsActivity.kt */
public final class ForgetPsActivity$sendCode$1 implements Runnable {
    final /* synthetic */ ForgetPsActivity this$0;

    ForgetPsActivity$sendCode$1(ForgetPsActivity forgetPsActivity) {
        this.this$0 = forgetPsActivity;
    }

    public final void run() {
        Editable text;
        String obj;
        String str = "";
        ((ClearEditText) this.this$0._$_findCachedViewById(R$id.et_verify_code)).setText(str);
        this.this$0.showWaitingDialog();
        if (this.this$0.type == 2) {
            RegisterPresenter access$getMPresenter$p = ForgetPsActivity.access$getMPresenter$p(this.this$0);
            if (access$getMPresenter$p != null) {
                ClearEditText clearEditText = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_input_email);
                if (!(clearEditText == null || (text = clearEditText.getText()) == null || (obj = text.toString()) == null)) {
                    if (obj != null) {
                        String obj2 = StringsKt__StringsKt.trim(obj).toString();
                        if (obj2 != null) {
                            str = obj2;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                }
                access$getMPresenter$p.forgetPsBySendEmail(str, 7);
            }
        } else {
            RegisterPresenter access$getMPresenter$p2 = ForgetPsActivity.access$getMPresenter$p(this.this$0);
            if (access$getMPresenter$p2 != null) {
                EditText editText = (EditText) this.this$0._$_findCachedViewById(R$id.et_country_code);
                Intrinsics.checkExpressionValueIsNotNull(editText, "et_country_code");
                String obj3 = editText.getText().toString();
                ClearEditText clearEditText2 = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_phone);
                Intrinsics.checkExpressionValueIsNotNull(clearEditText2, "et_phone");
                access$getMPresenter$p2.forgetPsBySendPhone(obj3, clearEditText2.getText().toString(), 7);
            }
        }
        TimerTaskUtil.getInstance().onStart(60, new TimerTaskUtil.TimeTask(this) {
            /* class com.one.tomato.mvp.p080ui.login.view.ForgetPsActivity$sendCode$1.C24571 */
            final /* synthetic */ ForgetPsActivity$sendCode$1 this$0;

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
