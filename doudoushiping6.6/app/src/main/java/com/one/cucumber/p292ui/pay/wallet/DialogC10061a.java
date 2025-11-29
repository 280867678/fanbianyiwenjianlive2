package com.one.cucumber.p292ui.pay.wallet;

import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.p277b.DialogC8838b;
import java.util.concurrent.TimeUnit;

/* renamed from: com.one.cucumber.ui.pay.wallet.a */
/* loaded from: classes4.dex */
public class DialogC10061a extends DialogC8838b {

    /* renamed from: c */
    private static final String f33807c = "LoopPayResult";

    /* renamed from: d */
    private CountDownTimer f33808d;

    /* renamed from: e */
    private AbstractC10063a f33809e;

    /* renamed from: f */
    private int f33810f;

    /* renamed from: g */
    private TextView f33811g;

    /* renamed from: com.one.cucumber.ui.pay.wallet.a$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10063a {
        /* renamed from: a */
        void mo38219a();

        /* renamed from: a */
        void mo38218a(int i);
    }

    public DialogC10061a(@AbstractC0208af Context context, int i, @AbstractC0209ag AbstractC10063a aVar) {
        super(context, 0.0f);
        this.f33809e = aVar;
        this.f33810f = i;
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.p277b.DialogC8838b, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C8607R.C8611layout.dialog_loop_pay_result);
        this.f33811g = (TextView) findViewById(C8607R.C8610id.tv_content);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        m38303d();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        m38302e();
    }

    /* renamed from: d */
    private void m38303d() {
        m38302e();
        this.f33808d = new CountDownTimer(TimeUnit.SECONDS.toMillis(this.f33810f), TimeUnit.SECONDS.toMillis(1L)) { // from class: com.one.cucumber.ui.pay.wallet.a.1
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                int seconds = (int) TimeUnit.MILLISECONDS.toSeconds(j);
                if (DialogC10061a.this.f33811g != null) {
                    DialogC10061a.this.f33811g.setText(DialogC10061a.this.m41558a(C8607R.string.f_request_pay_result_countdown, Integer.valueOf(seconds)));
                }
                if (DialogC10061a.this.f33809e != null) {
                    DialogC10061a.this.f33809e.mo38218a(seconds);
                }
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                DialogC10061a.this.m38302e();
                if (DialogC10061a.this.f33809e != null) {
                    DialogC10061a.this.f33809e.mo38219a();
                }
            }
        };
        this.f33808d.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m38302e() {
        CountDownTimer countDownTimer = this.f33808d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f33808d = null;
        }
    }
}
