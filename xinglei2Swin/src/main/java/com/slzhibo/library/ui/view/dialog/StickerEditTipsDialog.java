package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class StickerEditTipsDialog extends BaseDialogFragment {
    private static final String TIPS = "tips";
    private OnClickListener authListener;

    public static StickerEditTipsDialog newInstance(OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        Fragment stickerEditTipsDialog = new StickerEditTipsDialog();
        stickerEditTipsDialog.setArguments(bundle);
        stickerEditTipsDialog.setSureListener(onClickListener);
        return stickerEditTipsDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_auth_tips;
    }

    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_content);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_cancel);
        TextView textView3 = (TextView) view.findViewById(R.id.tv_sure);
        textView.setText(R.string.fq_sticker_add_edit_dialog_tips);
        textView2.setText(R.string.fq_waiver_exit);
        textView3.setText(R.string.fq_think_again);
        textView3.setOnClickListener(new -$$Lambda$StickerEditTipsDialog$4VCyoO9gXBPNX7qHWU5xATKJs0k());
        textView2.setOnClickListener(new -$$Lambda$StickerEditTipsDialog$Xn2kYnJ7sdxhAcqCRWcuA2qUyDs());
    }

    public /* synthetic */ void lambda$initView$0$StickerEditTipsDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$StickerEditTipsDialog(View view) {
        if (this.authListener != null) {
            dismiss();
            this.authListener.onClick(view);
        }
    }

    private void setSureListener(OnClickListener onClickListener) {
        this.authListener = onClickListener;
    }
}
