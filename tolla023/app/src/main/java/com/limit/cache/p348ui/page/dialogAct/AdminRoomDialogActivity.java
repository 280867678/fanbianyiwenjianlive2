package com.limit.cache.p348ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.os.CountDownTimer;
import com.basics.frame.widget.DialogC3421o;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.AdminRoomDialogActivity */
/* loaded from: classes.dex */
public final class AdminRoomDialogActivity extends Activity {

    /* renamed from: a */
    private CountDownTimer f24288a;

    /* renamed from: com.limit.cache.ui.page.dialogAct.AdminRoomDialogActivity$a */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5994a extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ DialogC3421o f24289a;

        /* renamed from: b */
        final /* synthetic */ AdminRoomDialogActivity f24290b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5994a(DialogC3421o dialogC3421o, AdminRoomDialogActivity adminRoomDialogActivity) {
            super(5000L, 1000L);
            this.f24289a = dialogC3421o;
            this.f24290b = adminRoomDialogActivity;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.f24289a.dismiss();
            this.f24290b.finish();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            DialogC3421o dialogC3421o = this.f24289a;
            dialogC3421o.m15439d("确定 (" + (j / ((long) IjkMediaCodecInfo.RANK_MAX)) + "s)");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m6757c(AdminRoomDialogActivity adminRoomDialogActivity, DialogC3421o dialogC3421o) {
        C7603l.m1980e(adminRoomDialogActivity, "this$0");
        C7603l.m1980e(dialogC3421o, "$dialog");
        CountDownTimer countDownTimer = adminRoomDialogActivity.f24288a;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        dialogC3421o.dismiss();
        adminRoomDialogActivity.finish();
    }

    /* renamed from: d */
    private final void m6756d() {
        Bundle extras = getIntent().getExtras();
        Integer num = null;
        String string = extras == null ? null : extras.getString("title");
        if (extras != null) {
            num = Integer.valueOf(extras.getInt("optype"));
        }
        m6758b(string, num);
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: b */
    public final void m6758b(String str, Integer num) {
        String str2 = (num != null && num.intValue() == 1) ? "您已经被管理员踢出" : (num != null && num.intValue() == 2) ? "您已经被管理员禁止发言" : (num != null && num.intValue() == 3) ? "您已经被管理员解除禁止发言" : "";
        if (num != null) {
            final DialogC3421o dialogC3421o = new DialogC3421o(this, "提示", str2);
            dialogC3421o.show();
            dialogC3421o.setCancelable(false);
            dialogC3421o.setCanceledOnTouchOutside(false);
            dialogC3421o.m15439d("确定");
            dialogC3421o.m15438e(new DialogC3421o.AbstractC3422a() { // from class: com.limit.cache.ui.page.dialogAct.a
                @Override // com.basics.frame.widget.DialogC3421o.AbstractC3422a
                /* renamed from: a */
                public final void mo6620a() {
                    AdminRoomDialogActivity.m6757c(AdminRoomDialogActivity.this, dialogC3421o);
                }
            });
            CountDownTimerC5994a countDownTimerC5994a = new CountDownTimerC5994a(dialogC3421o, this);
            this.f24288a = countDownTimerC5994a;
            if (countDownTimerC5994a == null) {
                return;
            }
            countDownTimerC5994a.start();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        CountDownTimer countDownTimer = this.f24288a;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        super.finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_dialog_pay);
        m6756d();
    }
}
