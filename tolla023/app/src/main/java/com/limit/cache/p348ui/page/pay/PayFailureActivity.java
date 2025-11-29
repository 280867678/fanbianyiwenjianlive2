package com.limit.cache.p348ui.page.pay;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.TextView;
import com.basics.frame.base.BaseActivity;
import com.p490wr.p491xf0493707.R;

/* renamed from: com.limit.cache.ui.page.pay.PayFailureActivity */
/* loaded from: classes.dex */
public class PayFailureActivity extends BaseActivity {

    /* renamed from: u */
    private CountDownTimer f24870u;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.pay.PayFailureActivity$a */
    /* loaded from: classes.dex */
    public class CountDownTimerC6309a extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ TextView f24871a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC6309a(long j, long j2, TextView textView) {
            super(j, j2);
            this.f24871a = textView;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.f24871a.setText("自动返回主页面");
            PayFailureActivity.this.finish();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            TextView textView = this.f24871a;
            textView.setText((j / 1000) + "S 后自动返回主页面");
        }
    }

    /* renamed from: Q0 */
    private void m5899Q0() {
    }

    /* renamed from: R0 */
    private void m5898R0() {
        CountDownTimerC6309a countDownTimerC6309a = new CountDownTimerC6309a(5000L, 1000L, (TextView) findViewById(R.id.tv_activity_pay_success_hint));
        this.f24870u = countDownTimerC6309a;
        countDownTimerC6309a.start();
    }

    @Override // android.app.Activity
    public void finish() {
        this.f24870u.cancel();
        this.f24870u = null;
        super.finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_pay_failure);
        m5899Q0();
        m5898R0();
    }
}
