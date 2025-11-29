package com.slzhibo.library.ui.view.dialog.confirm;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.activity.home.AnchorAuthActivity;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class AnchorAuthDialog extends BaseDialogFragment {
    private OnClickListener authListener;

    public static AnchorAuthDialog newInstance() {
        Bundle bundle = new Bundle();
        Fragment anchorAuthDialog = new AnchorAuthDialog();
        anchorAuthDialog.setArguments(bundle);
        return anchorAuthDialog;
    }

    public static AnchorAuthDialog newInstance(OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        Fragment anchorAuthDialog = new AnchorAuthDialog();
        anchorAuthDialog.setArguments(bundle);
        anchorAuthDialog.setAuthListener(onClickListener);
        return anchorAuthDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_auth_tips;
    }

    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_sure);
        textView.setText(R.string.fq_btn_go_auth);
        view.findViewById(R.id.tv_cancel).setOnClickListener(new -$$Lambda$AnchorAuthDialog$tMOCete9t9OXIQjyIh5mzNFqCrI());
        textView.setOnClickListener(new -$$Lambda$AnchorAuthDialog$241991UUZGbS3vIKtDouQKT1EJ0());
    }

    public /* synthetic */ void lambda$initView$0$AnchorAuthDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$AnchorAuthDialog(View view) {
        dismiss();
        view = this.mContext;
        view.startActivity(new Intent(view, AnchorAuthActivity.class));
    }

    private void setAuthListener(OnClickListener onClickListener) {
        this.authListener = onClickListener;
    }
}
