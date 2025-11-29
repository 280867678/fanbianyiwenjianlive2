package com.slzhibo.library.p018ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;

/* renamed from: com.slzhibo.library.ui.view.dialog.LYSendGiftTipsDialog */
/* loaded from: classes2.dex */
public class LYSendGiftTipsDialog extends BaseDialogFragment {

    /* renamed from: b */
    public TextView f6901b;

    /* renamed from: c */
    public CheckBox f6902c;

    /* renamed from: d */
    public String f6903d;

    /* renamed from: e */
    public int f6904e;

    /* renamed from: f */
    public View.OnClickListener f6905f;

    /* renamed from: com.slzhibo.library.ui.view.dialog.LYSendGiftTipsDialog$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2515a implements View.OnClickListener {
        public View$OnClickListenerC2515a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LYSendGiftTipsDialog.this.dismiss();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LYSendGiftTipsDialog$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2516b implements View.OnClickListener {
        public View$OnClickListenerC2516b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LYSendGiftTipsDialog.this.dismiss();
            if (LYSendGiftTipsDialog.this.f6905f != null) {
                LYSendGiftTipsDialog.this.f6905f.onClick(view);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LYSendGiftTipsDialog$c */
    /* loaded from: classes2.dex */
    public class C2517c implements CompoundButton.OnCheckedChangeListener {
        public C2517c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            SysConfigInfoManager.getInstance().setLYSendGiftPrompt(LYSendGiftTipsDialog.this.f6904e, z);
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f6903d = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.f6904e = bundle.getInt(ConstantUtils.RESULT_FLAG, 0);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_ly_send_gift_tips;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.tv_cancel).setOnClickListener(new View$OnClickListenerC2515a());
        view.findViewById(R$id.tv_sure).setOnClickListener(new View$OnClickListenerC2516b());
        this.f6902c.setOnCheckedChangeListener(new C2517c());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f6901b = (TextView) view.findViewById(R$id.tv_content);
        this.f6902c = (CheckBox) view.findViewById(R$id.cb_not_remind);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.f6901b.setText(this.f6903d);
        this.f6902c.setChecked(SysConfigInfoManager.getInstance().isLYSendGiftPrompt(this.f6904e));
    }

    public void setOnSureListener(View.OnClickListener onClickListener) {
        this.f6905f = onClickListener;
    }

    /* renamed from: a */
    public static LYSendGiftTipsDialog m15528a(String str, int i, View.OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        LYSendGiftTipsDialog lYSendGiftTipsDialog = new LYSendGiftTipsDialog();
        lYSendGiftTipsDialog.setArguments(bundle);
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        bundle.putInt(ConstantUtils.RESULT_FLAG, i);
        lYSendGiftTipsDialog.setOnSureListener(onClickListener);
        return lYSendGiftTipsDialog;
    }
}
