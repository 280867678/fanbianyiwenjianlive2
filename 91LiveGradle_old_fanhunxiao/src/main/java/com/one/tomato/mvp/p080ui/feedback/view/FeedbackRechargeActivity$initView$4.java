package com.one.tomato.mvp.p080ui.feedback.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.widget.ClearEditText;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackRechargeActivity$initView$4 */
/* compiled from: FeedbackRechargeActivity.kt */
public final class FeedbackRechargeActivity$initView$4 implements TextWatcher {
    final /* synthetic */ FeedbackRechargeActivity this$0;

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(charSequence, "s");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    FeedbackRechargeActivity$initView$4(FeedbackRechargeActivity feedbackRechargeActivity) {
        this.this$0 = feedbackRechargeActivity;
    }

    public void afterTextChanged(Editable editable) {
        Intrinsics.checkParameterIsNotNull(editable, "s");
        ClearEditText clearEditText = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_input);
        Intrinsics.checkExpressionValueIsNotNull(clearEditText, "et_input");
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
        int length2 = obj.subSequence(i, length + 1).toString().length();
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.tv_input_num);
        Intrinsics.checkExpressionValueIsNotNull(textView, "tv_input_num");
        textView.setText(AppUtil.getString(R.string.update_report_text_num, Integer.valueOf(length2)));
    }
}
