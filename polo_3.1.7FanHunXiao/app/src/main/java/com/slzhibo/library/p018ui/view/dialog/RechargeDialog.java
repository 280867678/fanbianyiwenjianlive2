package com.slzhibo.library.p018ui.view.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p018ui.view.dialog.RechargeDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;

/* renamed from: com.slzhibo.library.ui.view.dialog.RechargeDialog */
/* loaded from: classes2.dex */
public class RechargeDialog extends BaseDialogFragment {

    /* renamed from: b */
    public View.OnClickListener f7386b;

    /* renamed from: a */
    public static RechargeDialog m15004a(String str, View.OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        bundle.putString("tips", str);
        RechargeDialog rechargeDialog = new RechargeDialog();
        rechargeDialog.setRechargeListener(onClickListener);
        rechargeDialog.setArguments(bundle);
        return rechargeDialog;
    }

    private void setRechargeListener(View.OnClickListener onClickListener) {
        this.f7386b = onClickListener;
    }

    /* renamed from: b */
    public /* synthetic */ void m15003b(View view) {
        dismiss();
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_content);
        String argumentsString = getArgumentsString("tips");
        if (!TextUtils.isEmpty(argumentsString)) {
            textView.setText(argumentsString);
        } else {
            textView.setText(R$string.fq_money_not_enough);
        }
        view.findViewById(R$id.tv_sure).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.o2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RechargeDialog.this.m15005a(view2);
            }
        });
        view.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.p2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RechargeDialog.this.m15003b(view2);
            }
        });
    }

    /* renamed from: a */
    public /* synthetic */ void m15005a(View view) {
        dismiss();
        View.OnClickListener onClickListener = this.f7386b;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
