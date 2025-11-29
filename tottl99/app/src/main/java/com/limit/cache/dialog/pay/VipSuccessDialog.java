package com.limit.cache.dialog.pay;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.basics.frame.dialog.AbsDialogFragment;
import com.p486fq.p000x2d5a7ca1.R;

/* loaded from: classes.dex */
public class VipSuccessDialog extends AbsDialogFragment {

    /* renamed from: a */
    private final String f20906a;

    /* renamed from: b */
    private final String f20907b;

    public VipSuccessDialog(String str, String str2) {
        this.f20906a = str;
        this.f20907b = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public /* synthetic */ void mo20957J(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public /* synthetic */ void mo20958L(View view) {
        dismiss();
    }

    /* renamed from: M */
    private void m24148M() {
        View findViewById = findViewById(R.id.tv_dialog_vip_success_know);
        View findViewById2 = findViewById(R.id.iv_dialog_vip_success_know_close);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.pay.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipSuccessDialog.this.mo20957J(view);
            }
        });
        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.pay.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipSuccessDialog.this.mo20958L(view);
            }
        });
        ((TextView) findViewById(R.id.tv_dialog_vip_success_hint)).setText(this.f20906a);
        ((TextView) findViewById(R.id.tv_dialog_vip_success_gift)).setVisibility(TextUtils.isEmpty(this.f20907b) ? 8 : 0);
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected boolean canCancel() {
        return false;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getDialogStyle() {
        return R.style.update_dialog;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_vip_success;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m24148M();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected void setWindowAttributes(Window window) {
        try {
            ((WindowManager) requireContext().getSystemService("window")).getDefaultDisplay().getMetrics(new DisplayMetrics());
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity |= 17;
            window.setAttributes(attributes);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
