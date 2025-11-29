package com.slzhibo.library.p018ui.view.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.ConstantUtils;

/* renamed from: com.slzhibo.library.ui.view.dialog.YYNoticeManageDialog */
/* loaded from: classes2.dex */
public class YYNoticeManageDialog extends BaseDialogFragment {

    /* renamed from: b */
    public TextView f7656b;

    /* renamed from: c */
    public TextView f7657c;

    /* renamed from: d */
    public String f7658d;

    /* renamed from: e */
    public String f7659e;

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYNoticeManageDialog$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2791a implements View.OnClickListener {
        public View$OnClickListenerC2791a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YYNoticeManageDialog.this.dismiss();
        }
    }

    /* renamed from: a */
    public static YYNoticeManageDialog m14699a(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        YYNoticeManageDialog yYNoticeManageDialog = new YYNoticeManageDialog();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_ITEM, str2);
        bundle.putString(ConstantUtils.RESULT_FLAG, str3);
        yYNoticeManageDialog.setArguments(bundle);
        return yYNoticeManageDialog;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        bundle.getString(ConstantUtils.RESULT_ID);
        this.f7658d = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.f7659e = bundle.getString(ConstantUtils.RESULT_FLAG);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_yy_notice_manage;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.8d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.iv_close).setOnClickListener(new View$OnClickListenerC2791a());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f7656b = (TextView) view.findViewById(R$id.tv_live_title);
        this.f7657c = (TextView) view.findViewById(R$id.tv_notice_content);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        String str = "";
        this.f7656b.setText(TextUtils.isEmpty(this.f7658d) ? str : this.f7658d);
        TextView textView = this.f7657c;
        if (!TextUtils.isEmpty(this.f7659e)) {
            str = this.f7659e;
        }
        textView.setText(str);
    }
}
