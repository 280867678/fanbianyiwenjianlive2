package com.limit.cache.p348ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.os.CountDownTimer;
import com.basics.frame.widget.DialogC3421o;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.HintDialog1BtnActivity */
/* loaded from: classes.dex */
public final class HintDialog1BtnActivity extends Activity {

    /* renamed from: a */
    private boolean f24292a;

    /* renamed from: b */
    private CountDownTimer f24293b;

    /* renamed from: com.limit.cache.ui.page.dialogAct.HintDialog1BtnActivity$a */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5995a extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ DialogC3421o f24294a;

        /* renamed from: b */
        final /* synthetic */ HintDialog1BtnActivity f24295b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5995a(DialogC3421o dialogC3421o, HintDialog1BtnActivity hintDialog1BtnActivity) {
            super(5000L, 1000L);
            this.f24294a = dialogC3421o;
            this.f24295b = hintDialog1BtnActivity;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.f24294a.dismiss();
            this.f24295b.finish();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            DialogC3421o dialogC3421o = this.f24294a;
            dialogC3421o.m15439d("确定 (" + (j / ((long) IjkMediaCodecInfo.RANK_MAX)) + "s)");
        }
    }

    /* renamed from: b */
    private final void m6745b() {
        Bundle extras = getIntent().getExtras();
        String str = null;
        String string = extras == null ? null : extras.getString("title");
        if (extras != null) {
            str = extras.getString("hint");
        }
        boolean z = true;
        if (extras == null || !extras.getBoolean("autoClose", false)) {
            z = false;
        }
        this.f24292a = z;
        m6744c(string, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m6743d(HintDialog1BtnActivity hintDialog1BtnActivity, DialogC3421o dialogC3421o) {
        C7603l.m1980e(hintDialog1BtnActivity, "this$0");
        C7603l.m1980e(dialogC3421o, "$dialog");
        CountDownTimer countDownTimer = hintDialog1BtnActivity.f24293b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        dialogC3421o.dismiss();
        hintDialog1BtnActivity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: c */
    public final void m6744c(String str, String str2) {
        final DialogC3421o dialogC3421o = new DialogC3421o(this, str, str2);
        dialogC3421o.show();
        dialogC3421o.setCancelable(false);
        dialogC3421o.setCanceledOnTouchOutside(false);
        dialogC3421o.m15439d("确定");
        dialogC3421o.m15438e(new DialogC3421o.AbstractC3422a() { // from class: com.limit.cache.ui.page.dialogAct.e
            @Override // com.basics.frame.widget.DialogC3421o.AbstractC3422a
            /* renamed from: a */
            public final void mo6620a() {
                HintDialog1BtnActivity.m6743d(HintDialog1BtnActivity.this, dialogC3421o);
            }
        });
        if (this.f24292a) {
            CountDownTimerC5995a countDownTimerC5995a = new CountDownTimerC5995a(dialogC3421o, this);
            this.f24293b = countDownTimerC5995a;
            if (countDownTimerC5995a == null) {
                return;
            }
            countDownTimerC5995a.start();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        CountDownTimer countDownTimer = this.f24293b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        super.finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m6745b();
    }
}
