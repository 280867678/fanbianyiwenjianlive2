package com.limit.cache.p342ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.os.CountDownTimer;
import com.basics.frame.widget.DialogC3348k;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.HintDialog1BtnActivity */
/* loaded from: classes.dex */
public final class HintDialog1BtnActivity extends Activity {

    /* renamed from: a */
    private boolean f23714a;

    /* renamed from: b */
    private CountDownTimer f23715b;

    /* renamed from: com.limit.cache.ui.page.dialogAct.HintDialog1BtnActivity$a */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5742a extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ DialogC3348k f23716a;

        /* renamed from: b */
        final /* synthetic */ HintDialog1BtnActivity f23717b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5742a(DialogC3348k dialogC3348k, HintDialog1BtnActivity hintDialog1BtnActivity) {
            super(5000L, 1000L);
            this.f23716a = dialogC3348k;
            this.f23717b = hintDialog1BtnActivity;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.f23716a.dismiss();
            this.f23717b.finish();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            DialogC3348k dialogC3348k = this.f23716a;
            dialogC3348k.m14528d("确定 (" + (j / ((long) IjkMediaCodecInfo.RANK_MAX)) + "s)");
        }
    }

    /* renamed from: b */
    private final void m6388b() {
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
        this.f23714a = z;
        m6387c(string, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m6386d(HintDialog1BtnActivity hintDialog1BtnActivity, DialogC3348k dialogC3348k) {
        C7261l.m1863e(hintDialog1BtnActivity, "this$0");
        C7261l.m1863e(dialogC3348k, "$dialog");
        CountDownTimer countDownTimer = hintDialog1BtnActivity.f23715b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        dialogC3348k.dismiss();
        hintDialog1BtnActivity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: c */
    public final void m6387c(String str, String str2) {
        final DialogC3348k dialogC3348k = new DialogC3348k(this, str, str2);
        dialogC3348k.show();
        dialogC3348k.setCancelable(false);
        dialogC3348k.setCanceledOnTouchOutside(false);
        dialogC3348k.m14528d("确定");
        dialogC3348k.m14527e(new DialogC3348k.AbstractC3349a() { // from class: com.limit.cache.ui.page.dialogAct.d
            @Override // com.basics.frame.widget.DialogC3348k.AbstractC3349a
            /* renamed from: a */
            public final void mo6297a() {
                HintDialog1BtnActivity.m6386d(HintDialog1BtnActivity.this, dialogC3348k);
            }
        });
        if (this.f23714a) {
            CountDownTimerC5742a countDownTimerC5742a = new CountDownTimerC5742a(dialogC3348k, this);
            this.f23715b = countDownTimerC5742a;
            if (countDownTimerC5742a == null) {
                return;
            }
            countDownTimerC5742a.start();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        CountDownTimer countDownTimer = this.f23715b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        super.finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m6388b();
    }
}
