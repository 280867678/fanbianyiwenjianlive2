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
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1471d0;

/* loaded from: classes.dex */
public class ManualRechargeDialog extends AbsDialogFragment {

    /* renamed from: a */
    private int f23263a;

    /* renamed from: b */
    private RechargeMoney f23264b;

    /* renamed from: c */
    private Activity f23265c;

    /* renamed from: d */
    private ImageView f23266d;

    /* renamed from: e */
    private TextView f23267e;

    /* renamed from: f */
    private TextView f23268f;

    /* renamed from: g */
    private TextView f23269g;

    /* renamed from: com.limit.cache.dialog.ManualRechargeDialog$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5519a implements View.OnClickListener {
        View$OnClickListenerC5519a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C1465a0.m21729b(ManualRechargeDialog.this.f23269g.getText().toString(), ManualRechargeDialog.this.f23265c);
        }
    }

    public ManualRechargeDialog(Activity activity, RechargeMoney rechargeMoney, int i) {
        this.f23265c = activity;
        this.f23264b = rechargeMoney;
        this.f23263a = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public /* synthetic */ void m8085P(View view) {
        dismiss();
    }

    /* renamed from: Q */
    public void m8084Q(RechargeMoney rechargeMoney, int i) {
        TextView textView;
        String qq;
        if (i == 0) {
            C1457d.m21751c(this.f23266d, rechargeMoney.getWeixin_qrcode());
            this.f23267e.setText(getString(R.string.copy_tips, getString(R.string.wx)));
            this.f23268f.setText(R.string.wx_plus);
            textView = this.f23269g;
            qq = rechargeMoney.getWeixin();
        } else {
            C1457d.m21751c(this.f23266d, rechargeMoney.getQq_qrcode());
            this.f23267e.setText(getString(R.string.copy_tips, getString(R.string.qq)));
            this.f23268f.setText(R.string.qq_plus);
            textView = this.f23269g;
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
        this.f23266d = (ImageView) findViewById(R.id.iv_qr);
        this.f23267e = (TextView) findViewById(R.id.tv_copy_tips);
        this.f23268f = (TextView) findViewById(R.id.tv_number_plus);
        this.f23269g = (TextView) findViewById(R.id.tv_number);
        ((ImageView) findViewById(R.id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManualRechargeDialog.this.m8085P(view);
            }
        });
        ((Button) findViewById(R.id.btn_copy)).setOnClickListener(new View$OnClickListenerC5519a());
        m8084Q(this.f23264b, this.f23263a);
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected void setWindowAttributes(Window window) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = displayMetrics.widthPixels - 100;
        attributes.height = displayMetrics.heightPixels - C1471d0.m21710a(this.f23265c, 180);
        attributes.gravity |= 17;
        window.setAttributes(attributes);
    }
}
