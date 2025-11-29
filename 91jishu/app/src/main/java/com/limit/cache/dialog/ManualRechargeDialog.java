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
import com.p481cw.p482x173d658.R;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1454b0;
import p063c.p089d.p090a.p093l.C1482y;

/* loaded from: classes.dex */
public class ManualRechargeDialog extends AbsDialogFragment {

    /* renamed from: a */
    private int f22969a;

    /* renamed from: b */
    private RechargeMoney f22970b;

    /* renamed from: c */
    private Activity f22971c;

    /* renamed from: d */
    private ImageView f22972d;

    /* renamed from: e */
    private TextView f22973e;

    /* renamed from: f */
    private TextView f22974f;

    /* renamed from: g */
    private TextView f22975g;

    /* renamed from: com.limit.cache.dialog.ManualRechargeDialog$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5414a implements View.OnClickListener {
        View$OnClickListenerC5414a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C1482y.m20596b(ManualRechargeDialog.this.f22975g.getText().toString(), ManualRechargeDialog.this.f22971c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public /* synthetic */ void m7322L(View view) {
        dismiss();
    }

    /* renamed from: M */
    public void m7321M(RechargeMoney rechargeMoney, int i) {
        TextView textView;
        String qq;
        if (i == 0) {
            C1445c.m20708c(this.f22972d, rechargeMoney.getWeixin_qrcode());
            this.f22973e.setText(getString(R.string.copy_tips, getString(R.string.wx)));
            this.f22974f.setText(R.string.wx_plus);
            textView = this.f22975g;
            qq = rechargeMoney.getWeixin();
        } else {
            C1445c.m20708c(this.f22972d, rechargeMoney.getQq_qrcode());
            this.f22973e.setText(getString(R.string.copy_tips, getString(R.string.qq)));
            this.f22974f.setText(R.string.qq_plus);
            textView = this.f22975g;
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
        this.f22972d = (ImageView) findViewById(R.id.iv_qr);
        this.f22973e = (TextView) findViewById(R.id.tv_copy_tips);
        this.f22974f = (TextView) findViewById(R.id.tv_number_plus);
        this.f22975g = (TextView) findViewById(R.id.tv_number);
        ((ImageView) findViewById(R.id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManualRechargeDialog.this.m7322L(view);
            }
        });
        ((Button) findViewById(R.id.btn_copy)).setOnClickListener(new View$OnClickListenerC5414a());
        m7321M(this.f22970b, this.f22969a);
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected void setWindowAttributes(Window window) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = displayMetrics.widthPixels - 100;
        attributes.height = displayMetrics.heightPixels - C1454b0.m20689a(this.f22971c, 180);
        attributes.gravity |= 17;
        window.setAttributes(attributes);
    }
}
