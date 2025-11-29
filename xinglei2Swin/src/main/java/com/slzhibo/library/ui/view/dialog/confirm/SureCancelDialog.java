package com.slzhibo.library.ui.view.dialog.confirm;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class SureCancelDialog extends BaseDialogFragment {
    private static final String BTN_CANCEL = "btnCancel";
    private static final String BTN_SURE = "btnSure";
    private static final String CONTENT_COLOR = "content_color";
    private static final String IS_CANCEL_BTN_RED_COLOR = "isCancelBtnRedColor";
    private static final String TIPS = "tips";
    private static final String TITLE = "title";
    private OnClickListener onCancelListener;
    private OnClickListener onSureListener;

    public static SureCancelDialog newInstance(String str, OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        Fragment sureCancelDialog = new SureCancelDialog();
        sureCancelDialog.setArguments(bundle);
        bundle.putString(TIPS, str);
        sureCancelDialog.setOnSureListener(onClickListener);
        return sureCancelDialog;
    }

    public static SureCancelDialog newInstance(String str, String str2, String str3, OnClickListener onClickListener) {
        return newInstance(str, str2, null, str3, R.color.fq_text_black, onClickListener);
    }

    public static SureCancelDialog newInstance(String str, String str2, @ColorRes int i, OnClickListener onClickListener) {
        return newInstance(str, str2, null, null, i, onClickListener);
    }

    public static SureCancelDialog newInstance(String str, String str2, String str3, String str4, OnClickListener onClickListener) {
        return newInstance(str, str2, str3, str4, R.color.fq_text_gray, onClickListener);
    }

    public static SureCancelDialog newInstance(String str, String str2, String str3, String str4, @ColorRes int i, OnClickListener onClickListener) {
        return newInstance(str, str2, str3, str4, i, null, onClickListener);
    }

    public static SureCancelDialog newInstance(String str, String str2, String str3, String str4, @ColorRes int i, OnClickListener onClickListener, OnClickListener onClickListener2) {
        return newInstance(str, str2, str3, str4, i, false, onClickListener, onClickListener2);
    }

    public static SureCancelDialog newInstance(String str, String str2, String str3, String str4, @ColorRes int i, boolean z, OnClickListener onClickListener, OnClickListener onClickListener2) {
        Bundle bundle = new Bundle();
        Fragment sureCancelDialog = new SureCancelDialog();
        sureCancelDialog.setArguments(bundle);
        bundle.putString("title", str);
        bundle.putString(TIPS, str2);
        bundle.putString(BTN_CANCEL, str3);
        bundle.putString(BTN_SURE, str4);
        bundle.putInt(CONTENT_COLOR, i);
        bundle.putBoolean(IS_CANCEL_BTN_RED_COLOR, z);
        sureCancelDialog.setOnCancelListener(onClickListener);
        sureCancelDialog.setOnSureListener(onClickListener2);
        return sureCancelDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_auth_tips;
    }

    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_content);
        TextView textView3 = (TextView) view.findViewById(R.id.tv_sure);
        TextView textView4 = (TextView) view.findViewById(R.id.tv_cancel);
        CharSequence argumentsString = getArgumentsString("title");
        CharSequence argumentsString2 = getArgumentsString(TIPS);
        CharSequence argumentsString3 = getArgumentsString(BTN_CANCEL);
        CharSequence argumentsString4 = getArgumentsString(BTN_SURE);
        if (getArgumentsBoolean(IS_CANCEL_BTN_RED_COLOR, false)) {
            textView4.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_colorRed));
            textView3.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black));
        } else {
            textView4.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black));
            textView3.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_colorRed));
        }
        String str = CONTENT_COLOR;
        if (getArgumentsInt(str, -1) != -1) {
            textView2.setTextColor(ContextCompat.getColor(this.mContext, getArgumentsInt(str)));
        }
        if (!TextUtils.isEmpty(argumentsString)) {
            textView.setText(argumentsString);
        }
        textView2.setText(argumentsString2);
        if (TextUtils.isEmpty(argumentsString4)) {
            textView3.setText(getString(R.string.fq_btn_sure));
        } else {
            textView3.setText(argumentsString4);
        }
        if (!TextUtils.isEmpty(argumentsString3)) {
            textView4.setText(argumentsString3);
        }
        textView4.setOnClickListener(new -$$Lambda$SureCancelDialog$5qtvawUYmPhsOyPo4iWGHMAzLPk());
        textView3.setOnClickListener(new -$$Lambda$SureCancelDialog$jkx8IcCoKkZiXBrao8MjNbK7H7Q());
    }

    public /* synthetic */ void lambda$initView$0$SureCancelDialog(View view) {
        dismiss();
        OnClickListener onClickListener = this.onCancelListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$1$SureCancelDialog(View view) {
        dismiss();
        OnClickListener onClickListener = this.onSureListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void setOnSureListener(OnClickListener onClickListener) {
        this.onSureListener = onClickListener;
    }

    public OnClickListener getOnCancelListener() {
        return this.onCancelListener;
    }

    public void setOnCancelListener(OnClickListener onClickListener) {
        this.onCancelListener = onClickListener;
    }
}
