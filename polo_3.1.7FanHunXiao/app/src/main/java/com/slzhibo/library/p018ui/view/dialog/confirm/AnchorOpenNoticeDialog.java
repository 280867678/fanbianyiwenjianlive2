package com.slzhibo.library.p018ui.view.dialog.confirm;

import android.support.p001v4.content.ContextCompat;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.p018ui.view.dialog.confirm.AnchorOpenNoticeDialog;
import p067e.p304t.p305a.p316h.p325d.CommonConfirmClickListener;

/* renamed from: com.slzhibo.library.ui.view.dialog.confirm.AnchorOpenNoticeDialog */
/* loaded from: classes2.dex */
public class AnchorOpenNoticeDialog extends BaseDialogFragment {

    /* renamed from: b */
    public CommonConfirmClickListener f7679b;

    /* renamed from: a */
    public /* synthetic */ void m14667a(View view) {
        dismiss();
        CommonConfirmClickListener aVar = this.f7679b;
        if (aVar != null) {
            aVar.m4288a(view);
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m14666b(View view) {
        dismiss();
        CommonConfirmClickListener aVar = this.f7679b;
        if (aVar != null) {
            aVar.m4287b(view);
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return false;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.75d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_content);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_sure);
        TextView textView3 = (TextView) view.findViewById(R$id.tv_cancel);
        ((TextView) view.findViewById(R$id.tv_title)).setText(R$string.fq_achieve_open_notice);
        textView.setText(R$string.fq_achieve_open_notice_content);
        textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_black));
        textView2.setText(R$string.fq_achieve_no_use);
        textView3.setText(this.mContext.getString(R$string.fq_achieve_use, getArgumentsString("COUNT_KEY")));
        textView2.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d4.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AnchorOpenNoticeDialog.this.m14667a(view2);
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d4.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AnchorOpenNoticeDialog.this.m14666b(view2);
            }
        });
    }
}
