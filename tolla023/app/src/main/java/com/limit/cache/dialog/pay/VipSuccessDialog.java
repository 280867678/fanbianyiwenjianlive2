package com.limit.cache.dialog.pay;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.basics.frame.dialog.AbsDialogFragment;
import com.limit.cache.p341d.C5477j;
import com.p490wr.p491xf0493707.R;

/* loaded from: classes.dex */
public class VipSuccessDialog extends AbsDialogFragment {

    /* renamed from: a */
    private final String f23361a;

    /* renamed from: b */
    private final String f23362b;

    public VipSuccessDialog(String str, String str2) {
        this.f23361a = str;
        this.f23362b = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public /* synthetic */ void m7995M(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public /* synthetic */ void m7993P(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public /* synthetic */ void m7991S(View view) {
        C5477j.m8318Y(getActivity());
    }

    /* renamed from: T */
    private void m7990T() {
        View findViewById = findViewById(R.id.tv_dialog_vip_success_know);
        View findViewById2 = findViewById(R.id.iv_dialog_vip_success_know_close);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.pay.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipSuccessDialog.this.m7995M(view);
            }
        });
        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.pay.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipSuccessDialog.this.m7993P(view);
            }
        });
        ((TextView) findViewById(R.id.tv_dialog_vip_success_hint)).setText(this.f23361a);
        TextView textView = (TextView) findViewById(R.id.tv_dialog_vip_success_gift_money);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.lly_dialog_vip_success_gift);
        TextView textView2 = (TextView) findViewById(R.id.tv_dialog_vip_success_gift);
        if (TextUtils.isEmpty(this.f23362b)) {
            textView2.setVisibility(8);
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        textView2.setVisibility(0);
        textView.setText(this.f23362b);
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.pay.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipSuccessDialog.this.m7991S(view);
            }
        });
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
        m7990T();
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
