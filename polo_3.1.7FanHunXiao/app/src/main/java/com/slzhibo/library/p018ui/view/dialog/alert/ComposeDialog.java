package com.slzhibo.library.p018ui.view.dialog.alert;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.PropConfigEntity;
import com.slzhibo.library.p018ui.view.dialog.alert.ComposeDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;

/* renamed from: com.slzhibo.library.ui.view.dialog.alert.ComposeDialog */
/* loaded from: classes2.dex */
public class ComposeDialog extends BaseDialogFragment implements View.OnClickListener {

    /* renamed from: b */
    public AbstractC2792a f7661b;

    /* renamed from: c */
    public PropConfigEntity f7662c;

    /* renamed from: com.slzhibo.library.ui.view.dialog.alert.ComposeDialog$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2792a {
        /* renamed from: a */
        void mo4314a(PropConfigEntity propConfigEntity);
    }

    /* renamed from: a */
    public static ComposeDialog m14694a(PropConfigEntity propConfigEntity, boolean z, AbstractC2792a aVar) {
        Bundle bundle = new Bundle();
        ComposeDialog composeDialog = new ComposeDialog();
        bundle.putBoolean("KEY_SUC", z);
        composeDialog.setArguments(bundle);
        composeDialog.m14692c(propConfigEntity);
        composeDialog.m14693a(aVar);
        return composeDialog;
    }

    /* renamed from: c */
    public final void m14692c(PropConfigEntity propConfigEntity) {
        this.f7662c = propConfigEntity;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_compose_tips;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_cancel);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_tips);
        TextView textView3 = (TextView) view.findViewById(R$id.tv_content_tips);
        TextView textView4 = (TextView) view.findViewById(R$id.tv_start);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.ll_root);
        TextView textView5 = (TextView) view.findViewById(R$id.tv_know);
        if (getArguments().getBoolean("KEY_SUC")) {
            linearLayout.setVisibility(0);
            textView5.setVisibility(8);
            textView2.setText(getString(R$string.fq_sure_compose, this.f7662c.propName));
            textView3.setText(getString(R$string.fq_compose_sure_tip, "50", this.f7662c.propName));
        } else {
            linearLayout.setVisibility(8);
            textView5.setVisibility(0);
            textView2.setText(R$string.fq_compose_fail_tips);
            textView3.setText(getString(R$string.fq_compose_tips, "50"));
        }
        textView5.setOnClickListener(this);
        textView.setOnClickListener(this);
        textView4.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.b4.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ComposeDialog.this.m14695a(view2);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        dismiss();
    }

    /* renamed from: a */
    public /* synthetic */ void m14695a(View view) {
        if (this.f7661b != null) {
            dismiss();
            this.f7661b.mo4314a(this.f7662c);
        }
    }

    /* renamed from: a */
    public final void m14693a(AbstractC2792a aVar) {
        this.f7661b = aVar;
    }
}
