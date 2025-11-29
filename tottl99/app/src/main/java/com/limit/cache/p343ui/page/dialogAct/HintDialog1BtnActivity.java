package com.limit.cache.p343ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.os.CountDownTimer;
import com.basics.frame.widget.DialogC3330k;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.HintDialog1BtnActivity */
/* loaded from: classes.dex */
public final class HintDialog1BtnActivity extends Activity {

    /* renamed from: a */
    private boolean f21562a;

    /* renamed from: b */
    private CountDownTimer f21563b;

    /* renamed from: com.limit.cache.ui.page.dialogAct.HintDialog1BtnActivity$a */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5716a extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ DialogC3330k f21564a;

        /* renamed from: b */
        final /* synthetic */ HintDialog1BtnActivity f21565b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5716a(DialogC3330k dialogC3330k, HintDialog1BtnActivity hintDialog1BtnActivity) {
            super(5000L, 1000L);
            this.f21564a = dialogC3330k;
            this.f21565b = hintDialog1BtnActivity;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.f21564a.dismiss();
            this.f21565b.finish();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            DialogC3330k dialogC3330k = this.f21564a;
            dialogC3330k.mo12575d("确定 (" + (j / ((long) IjkMediaCodecInfo.RANK_MAX)) + "s)");
        }
    }

    /* renamed from: b */
    private final void m25281b() {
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
        this.f21562a = z;
        mo21397c(string, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m25282d(HintDialog1BtnActivity hintDialog1BtnActivity, DialogC3330k dialogC3330k) {
        C7234l.m30617e(hintDialog1BtnActivity, "this$0");
        C7234l.m30617e(dialogC3330k, "$dialog");
        CountDownTimer countDownTimer = hintDialog1BtnActivity.f21563b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        dialogC3330k.dismiss();
        hintDialog1BtnActivity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: c */
    public final void mo21397c(String str, String str2) {
        final DialogC3330k dialogC3330k = new DialogC3330k(this, str, str2);
        dialogC3330k.show();
        dialogC3330k.setCancelable(false);
        dialogC3330k.setCanceledOnTouchOutside(false);
        dialogC3330k.mo12575d("确定");
        dialogC3330k.mo12576e(new DialogC3330k.AbstractC3331a() { // from class: com.limit.cache.ui.page.dialogAct.d
            @Override // com.basics.frame.widget.DialogC3330k.AbstractC3331a
            /* renamed from: a */
            public final void mo12578a() {
                HintDialog1BtnActivity.m25282d(HintDialog1BtnActivity.this, dialogC3330k);
            }
        });
        if (this.f21562a) {
            CountDownTimerC5716a countDownTimerC5716a = new CountDownTimerC5716a(dialogC3330k, this);
            this.f21563b = countDownTimerC5716a;
            if (countDownTimerC5716a == null) {
                return;
            }
            countDownTimerC5716a.start();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        CountDownTimer countDownTimer = this.f21563b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        super.finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m25281b();
    }
}
