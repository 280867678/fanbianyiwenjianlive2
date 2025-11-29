package com.slzhibo.library.ui.view.dialog.alert;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class ChatTipDialog extends BaseDialogFragment {
    private static final String CONTENT = "content";
    private static final String IS_RED_TIPS = "isRedTips";

    public boolean getCancelOutside() {
        return false;
    }

    public static ChatTipDialog newInstance(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("content", str);
        bundle.putBoolean(IS_RED_TIPS, false);
        str = new ChatTipDialog();
        str.setArguments(bundle);
        return str;
    }

    public static ChatTipDialog newInstance(String str, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putString("content", str);
        bundle.putBoolean(IS_RED_TIPS, z);
        str = new ChatTipDialog();
        str.setArguments(bundle);
        return str;
    }

    public int getLayoutRes() {
        return R.layout.fq_chat_tip_dialog;
    }

    public void initView(View view) {
        ((TextView) view.findViewById(R.id.tv_sure)).setText(R.string.fq_know);
        TextView textView = (TextView) view.findViewById(R.id.tv_tips);
        CharSequence argumentsString = getArgumentsString("content");
        if (getArgumentsBoolean(IS_RED_TIPS, false)) {
            textView.setText(Html.fromHtml(argumentsString));
        } else {
            textView.setText(argumentsString);
        }
    }

    protected void initListener(View view) {
        super.initListener(view);
        view.findViewById(R.id.ll_button).setOnClickListener(new -$$Lambda$ChatTipDialog$g_NCymHKhLyTSy3VIsQiHTIkFqs());
    }

    public /* synthetic */ void lambda$initListener$0$ChatTipDialog(View view) {
        dismiss();
    }
}
