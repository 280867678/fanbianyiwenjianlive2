package com.slzhibo.library.p018ui.view.dialog;

import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p018ui.view.dialog.StickerEditTipsDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;

/* renamed from: com.slzhibo.library.ui.view.dialog.StickerEditTipsDialog */
/* loaded from: classes2.dex */
public class StickerEditTipsDialog extends BaseDialogFragment {

    /* renamed from: b */
    public View.OnClickListener f7397b;

    private void setSureListener(View.OnClickListener onClickListener) {
        this.f7397b = onClickListener;
    }

    /* renamed from: a */
    public /* synthetic */ void m14981a(View view) {
        dismiss();
    }

    /* renamed from: b */
    public /* synthetic */ void m14980b(View view) {
        if (this.f7397b != null) {
            dismiss();
            this.f7397b.onClick(view);
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_cancel);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_sure);
        ((TextView) view.findViewById(R$id.tv_content)).setText(R$string.fq_sticker_add_edit_dialog_tips);
        textView.setText(R$string.fq_waiver_exit);
        textView2.setText(R$string.fq_think_again);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.u2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StickerEditTipsDialog.this.m14981a(view2);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.v2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StickerEditTipsDialog.this.m14980b(view2);
            }
        });
    }
}
