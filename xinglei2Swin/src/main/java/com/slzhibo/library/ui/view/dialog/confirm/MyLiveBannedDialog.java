package com.slzhibo.library.ui.view.dialog.confirm;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class MyLiveBannedDialog extends BaseDialogFragment {
    private static final String TIPS = "tips";
    private OnClickListener authListener;

    public static MyLiveBannedDialog newInstance(String str, OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        Fragment myLiveBannedDialog = new MyLiveBannedDialog();
        myLiveBannedDialog.setArguments(bundle);
        bundle.putString(TIPS, str);
        myLiveBannedDialog.setAuthListener(onClickListener);
        return myLiveBannedDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_auth_tips;
    }

    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_content);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_sure);
        textView.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black));
        textView.setText(Html.fromHtml(getString(R.string.fq_my_live_banned_dialog_tips, new Object[]{getArgumentsString(TIPS)})));
        textView2.setText(getString(R.string.fq_btn_sure));
        view.findViewById(R.id.tv_cancel).setOnClickListener(new -$$Lambda$MyLiveBannedDialog$8o35OezIayneSdY5kErgP_8cquk());
        textView2.setOnClickListener(new -$$Lambda$MyLiveBannedDialog$4Y-EpSuL32r6Ylg1fxTDaPMC6Jc());
    }

    public /* synthetic */ void lambda$initView$0$MyLiveBannedDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$MyLiveBannedDialog(View view) {
        if (this.authListener != null) {
            dismiss();
            this.authListener.onClick(view);
        }
    }

    public OnClickListener getAuthListener() {
        return this.authListener;
    }

    private void setAuthListener(OnClickListener onClickListener) {
        this.authListener = onClickListener;
    }
}
