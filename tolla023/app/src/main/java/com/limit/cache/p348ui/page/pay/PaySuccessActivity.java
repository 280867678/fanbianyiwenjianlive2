package com.limit.cache.p348ui.page.pay;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.R$id;
import com.p490wr.p491xf0493707.R;
import java.util.Objects;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.page.pay.PaySuccessActivity */
/* loaded from: classes.dex */
public final class PaySuccessActivity extends BaseActivity {

    /* renamed from: u */
    private CountDownTimer f24873u;

    /* renamed from: com.limit.cache.ui.page.pay.PaySuccessActivity$a */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC6310a extends CountDownTimer {
        CountDownTimerC6310a() {
            super(10000L, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            PaySuccessActivity.this.finish();
        }

        @Override // android.os.CountDownTimer
        @SuppressLint({"SetTextI18n"})
        public void onTick(long j) {
            ((TextView) PaySuccessActivity.this.findViewById(R$id.tv_activity_pay_success_hint)).setText((j / ((long) IjkMediaCodecInfo.RANK_MAX)) + "S 后自动返回主页面");
        }
    }

    /* renamed from: Q0 */
    private final void m5897Q0() {
        ((LinearLayout) findViewById(R$id.lly_btn_activity_pay_success)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.pay.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaySuccessActivity.m5896R0(PaySuccessActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final void m5896R0(PaySuccessActivity paySuccessActivity, View view) {
        C7603l.m1980e(paySuccessActivity, "this$0");
        paySuccessActivity.finish();
    }

    /* renamed from: T0 */
    private final void m5894T0() {
        CountDownTimerC6310a countDownTimerC6310a = new CountDownTimerC6310a();
        this.f24873u = countDownTimerC6310a;
        Objects.requireNonNull(countDownTimerC6310a, "null cannot be cast to non-null type android.os.CountDownTimer");
        countDownTimerC6310a.start();
    }

    @Override // android.app.Activity
    public void finish() {
        CountDownTimer countDownTimer = this.f24873u;
        C7603l.m1982c(countDownTimer);
        countDownTimer.cancel();
        this.f24873u = null;
        setResult(-1);
        super.finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_pay_success);
        m15552L0(findViewById(R.id.toolbar));
        m5894T0();
        m5897Q0();
    }
}
