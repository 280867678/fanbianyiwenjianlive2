package com.limit.cache.p348ui.page.pay;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.TextView;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.R$id;
import com.limit.cache.bean.RechargeStatus;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.ui.page.pay.PayWaitActivity */
/* loaded from: classes.dex */
public final class PayWaitActivity extends BaseActivity {

    /* renamed from: u */
    private CountDownTimer f24875u;

    /* renamed from: v */
    private Boolean f24876v = Boolean.FALSE;

    /* renamed from: com.limit.cache.ui.page.pay.PayWaitActivity$a */
    /* loaded from: classes.dex */
    public static final class C6311a extends AbstractC5583c<RechargeStatus> {
        C6311a() {
            super(PayWaitActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(RechargeStatus rechargeStatus) {
            boolean z = false;
            if (rechargeStatus != null && rechargeStatus.getStatus() == 0) {
                z = true;
            }
            if (z) {
                Boolean bool = PayWaitActivity.this.f24876v;
                C7603l.m1982c(bool);
                if (bool.booleanValue()) {
                    return;
                }
                CountDownTimer countDownTimer = PayWaitActivity.this.f24875u;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                PayWaitActivity.this.f24876v = Boolean.TRUE;
                C1467b0.m21713e(PayWaitActivity.this, "转账成功");
                C5477j.m8309d0(PayWaitActivity.this, PaySuccessActivity.class);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.pay.PayWaitActivity$b */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC6312b extends CountDownTimer {
        CountDownTimerC6312b() {
            super(10000L, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            C1467b0.m21713e(PayWaitActivity.this, "订单处理中,请稍后再试");
            PayWaitActivity.this.finish();
        }

        @Override // android.os.CountDownTimer
        @SuppressLint({"SetTextI18n"})
        public void onTick(long j) {
            StringBuilder sb = new StringBuilder();
            long j2 = j / ((long) IjkMediaCodecInfo.RANK_MAX);
            sb.append(j2);
            sb.append('S');
            ((TextView) PayWaitActivity.this.findViewById(R$id.tv_activity_pay_wait)).setText(sb.toString());
            PayWaitActivity.this.m5889U0((int) j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public final void m5889U0(int i) {
        if (i % 3 == 1) {
            C5594i.m7839b().m7933U0(getIntent().getStringExtra("order_id")).m2583k(C1493w.m21634f(this)).mo2505d(new C6311a());
        }
    }

    /* renamed from: V0 */
    private final void m5888V0() {
        CountDownTimerC6312b countDownTimerC6312b = new CountDownTimerC6312b();
        this.f24875u = countDownTimerC6312b;
        Objects.requireNonNull(countDownTimerC6312b, "null cannot be cast to non-null type android.os.CountDownTimer");
        countDownTimerC6312b.start();
    }

    @Override // android.app.Activity
    public void finish() {
        CountDownTimer countDownTimer = this.f24875u;
        C7603l.m1982c(countDownTimer);
        countDownTimer.cancel();
        this.f24875u = null;
        super.finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            setResult(-1);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_pay_wait);
        m15552L0(findViewById(R.id.toolbar));
        m5888V0();
    }
}
