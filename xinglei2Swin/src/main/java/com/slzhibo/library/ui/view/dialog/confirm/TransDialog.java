package com.slzhibo.library.ui.view.dialog.confirm;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class TransDialog extends BaseDialogFragment {
    private OnClickListener transListener;

    public static TransDialog newInstance(OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        Fragment transDialog = new TransDialog();
        transDialog.setArguments(bundle);
        transDialog.setTransListener(onClickListener);
        return transDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_auth_tips;
    }

    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_content);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_sure);
        ((TextView) view.findViewById(R.id.tv_title)).setText(R.string.fq_open_translation_tips);
        textView.setText(R.string.fq_text_list_trans_tips);
        textView2.setText(R.string.fq_open_translation);
        view.findViewById(R.id.tv_cancel).setOnClickListener(new -$$Lambda$TransDialog$kcoeRywiFGOvCidIuTF3n7AdtC8());
        view.findViewById(R.id.tv_sure).setOnClickListener(new -$$Lambda$TransDialog$yr4_ZyVHGVdN-IzA_dXb9UWzgnU());
    }

    public /* synthetic */ void lambda$initView$0$TransDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$TransDialog(View view) {
        if (this.transListener != null) {
            dismiss();
            this.transListener.onClick(view);
        }
    }

    public OnClickListener getAuthListener() {
        return this.transListener;
    }

    private void setTransListener(OnClickListener onClickListener) {
        this.transListener = onClickListener;
    }
}
