package com.slzhibo.library.p018ui.view.dialog.confirm;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.p018ui.view.dialog.confirm.NetworkPromptDialog;

/* renamed from: com.slzhibo.library.ui.view.dialog.confirm.NetworkPromptDialog */
/* loaded from: classes2.dex */
public class NetworkPromptDialog extends BaseDialogFragment {

    /* renamed from: b */
    public View.OnClickListener f7681b;

    /* renamed from: c */
    public View.OnClickListener f7682c;

    /* renamed from: a */
    public static NetworkPromptDialog m14661a(String str, String str2, String str3, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        Bundle bundle = new Bundle();
        NetworkPromptDialog networkPromptDialog = new NetworkPromptDialog();
        networkPromptDialog.setArguments(bundle);
        bundle.putString("tips", str);
        bundle.putString("sureStr", str2);
        bundle.putString("cancelStr", str3);
        networkPromptDialog.setCancelListener(onClickListener2);
        networkPromptDialog.setSureListener(onClickListener);
        return networkPromptDialog;
    }

    private void setCancelListener(View.OnClickListener onClickListener) {
        this.f7682c = onClickListener;
    }

    private void setSureListener(View.OnClickListener onClickListener) {
        this.f7681b = onClickListener;
    }

    /* renamed from: b */
    public /* synthetic */ void m14660b(View view) {
        if (this.f7681b != null) {
            dismiss();
            this.f7681b.onClick(view);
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
        ((TextView) view.findViewById(R$id.tv_content)).setText(getArgumentsString("tips"));
        textView.setText(getArgumentsString("cancelStr"));
        textView2.setText(getArgumentsString("sureStr"));
        textView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d4.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NetworkPromptDialog.this.m14662a(view2);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d4.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NetworkPromptDialog.this.m14660b(view2);
            }
        });
    }

    /* renamed from: a */
    public /* synthetic */ void m14662a(View view) {
        if (this.f7682c != null) {
            dismiss();
            this.f7682c.onClick(view);
        }
    }
}
