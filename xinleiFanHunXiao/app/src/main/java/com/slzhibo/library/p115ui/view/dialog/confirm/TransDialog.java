package com.slzhibo.library.p115ui.view.dialog.confirm;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.p115ui.view.dialog.base.BaseDialogFragment;

/* renamed from: com.slzhibo.library.ui.view.dialog.confirm.TransDialog */
/* loaded from: classes11.dex */
public class TransDialog extends BaseDialogFragment {
    private View.OnClickListener transListener;

    public static TransDialog newInstance(View.OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        TransDialog transDialog = new TransDialog();
        transDialog.setArguments(bundle);
        transDialog.setTransListener(onClickListener);
        return transDialog;
    }

    @Override // com.slzhibo.library.p115ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return C6128R.C6135layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.p115ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        ((TextView) view.findViewById(C6128R.C6133id.tv_title)).setText(C6128R.string.fq_open_translation_tips);
        ((TextView) view.findViewById(C6128R.C6133id.tv_content)).setText(C6128R.string.fq_text_list_trans_tips);
        ((TextView) view.findViewById(C6128R.C6133id.tv_sure)).setText(C6128R.string.fq_open_translation);
        view.findViewById(C6128R.C6133id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.dialog.confirm.-$$Lambda$TransDialog$kcoeRywiFGOvCidIuTF3n7AdtC8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TransDialog.this.lambda$initView$0$TransDialog(view2);
            }
        });
        view.findViewById(C6128R.C6133id.tv_sure).setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.dialog.confirm.-$$Lambda$TransDialog$yr4_ZyVHGVdN-IzA_dXb9UWzgnU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TransDialog.this.lambda$initView$1$TransDialog(view2);
            }
        });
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

    public View.OnClickListener getAuthListener() {
        return this.transListener;
    }

    private void setTransListener(View.OnClickListener onClickListener) {
        this.transListener = onClickListener;
    }
}
