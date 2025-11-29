package com.limit.cache.dialog;

import android.app.Activity;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.dialog.AbsDialogFragment;
import com.limit.cache.bean.RechargeMoney;
import com.p486fq.p000x2d5a7ca1.R;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1436b0;
import p063c.p089d.p090a.p093l.C1464y;

/* loaded from: classes.dex */
public class ManualRechargeDialog extends AbsDialogFragment {

    /* renamed from: a */
    private int f20816a;

    /* renamed from: b */
    private RechargeMoney f20817b;

    /* renamed from: c */
    private Activity f20818c;

    /* renamed from: d */
    private ImageView f20819d;

    /* renamed from: e */
    private TextView f20820e;

    /* renamed from: f */
    private TextView f20821f;

    /* renamed from: g */
    private TextView f20822g;

    /* renamed from: com.limit.cache.dialog.ManualRechargeDialog$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5389a implements View.OnClickListener {
        View$OnClickListenerC5389a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C1464y.m7449b(ManualRechargeDialog.this.f20822g.getText().toString(), ManualRechargeDialog.this.f20818c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public /* synthetic */ void mo20892L(View view) {
        dismiss();
    }

    /* renamed from: M */
    public void mo20893M(RechargeMoney rechargeMoney, int i) {
        TextView textView;
        String qq;
        if (i == 0) {
            C1427c.m7326c(this.f20819d, rechargeMoney.getWeixin_qrcode());
            this.f20820e.setText(getString(R.string.copy_tips, getString(R.string.wx)));
            this.f20821f.setText(R.string.wx_plus);
            textView = this.f20822g;
            qq = rechargeMoney.getWeixin();
        } else {
            C1427c.m7326c(this.f20819d, rechargeMoney.getQq_qrcode());
            this.f20820e.setText(getString(R.string.copy_tips, getString(R.string.qq)));
            this.f20821f.setText(R.string.qq_plus);
            textView = this.f20822g;
            qq = rechargeMoney.getQq();
        }
        textView.setText(qq);
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected boolean canCancel() {
        return true;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getDialogStyle() {
        return R.style.friend_dialog;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_manual_recharge;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f20819d = (ImageView) findViewById(R.id.iv_qr);
        this.f20820e = (TextView) findViewById(R.id.tv_copy_tips);
        this.f20821f = (TextView) findViewById(R.id.tv_number_plus);
        this.f20822g = (TextView) findViewById(R.id.tv_number);
        ((ImageView) findViewById(R.id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManualRechargeDialog.this.mo20892L(view);
            }
        });
        ((Button) findViewById(R.id.btn_copy)).setOnClickListener(new View$OnClickListenerC5389a());
        mo20893M(this.f20817b, this.f20816a);
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected void setWindowAttributes(Window window) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = displayMetrics.widthPixels - 100;
        attributes.height = displayMetrics.heightPixels - C1436b0.m7349a(this.f20818c, 180);
        attributes.gravity |= 17;
        window.setAttributes(attributes);
    }
}
