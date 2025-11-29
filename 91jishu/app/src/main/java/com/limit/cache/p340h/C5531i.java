package com.limit.cache.p340h;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.basics.frame.widget.DialogC3348k;
import com.p481cw.p482x173d658.R;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.h.i */
/* loaded from: classes.dex */
public final class C5531i {

    /* renamed from: a */
    public static final C5531i f23190a = new C5531i();

    /* renamed from: com.limit.cache.h.i$a */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5532a extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ TextView f23191a;

        /* renamed from: b */
        final /* synthetic */ Activity f23192b;

        /* renamed from: c */
        final /* synthetic */ Dialog f23193c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5532a(TextView textView, Activity activity, Dialog dialog) {
            super(5000L, 1000L);
            this.f23191a = textView;
            this.f23192b = activity;
            this.f23193c = dialog;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.f23193c.dismiss();
            this.f23192b.finish();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            TextView textView = this.f23191a;
            textView.setText("确定 (" + (j / ((long) IjkMediaCodecInfo.RANK_MAX)) + "s)");
            this.f23191a.setBackgroundResource(R.drawable.notice_bg);
            this.f23191a.setTextColor(this.f23192b.getResources().getColor(R.color.color_33));
        }
    }

    private C5531i() {
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: c */
    public static final void m6996c(final Activity activity) {
        C7261l.m1863e(activity, "activity");
        final DialogC3348k dialogC3348k = new DialogC3348k(activity, "友情提示", "请勿使用模拟器观看，用手机更流畅");
        dialogC3348k.show();
        dialogC3348k.setCancelable(false);
        dialogC3348k.setCanceledOnTouchOutside(false);
        dialogC3348k.m14528d("确定");
        dialogC3348k.m14527e(new DialogC3348k.AbstractC3349a() { // from class: com.limit.cache.h.a
            @Override // com.basics.frame.widget.DialogC3348k.AbstractC3349a
            /* renamed from: a */
            public final void mo6297a() {
                C5531i.m6995d(activity, dialogC3348k);
            }
        });
    }

    /* renamed from: d */
    public static final void m6995d(Activity activity, DialogC3348k dialogC3348k) {
        C7261l.m1863e(activity, "$activity");
        C7261l.m1863e(dialogC3348k, "$dialog");
        activity.finish();
        dialogC3348k.dismiss();
    }

    /* renamed from: f */
    public static final void m6993f(Dialog dialog, Activity activity, View view) {
        C7261l.m1863e(dialog, "$dialog");
        C7261l.m1863e(activity, "$activity");
        dialog.dismiss();
        activity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: e */
    public final void m6994e(final Activity activity, String str) {
        C7261l.m1863e(activity, "activity");
        C7261l.m1863e(str, "hint");
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        View inflate = LayoutInflater.from(activity).inflate(R.layout.dialog_mine_vip, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.tv_hint_dialog_mine_vip)).setText(C7261l.m1857k("", str));
        TextView textView = (TextView) inflate.findViewById(R.id.tv_btn_dialog_mine_vip);
        textView.setText("确定 (5s)");
        final AlertDialog create = builder.create();
        C7261l.m1864d(create, "builder.create()");
        create.setCancelable(false);
        create.show();
        Window window = create.getWindow();
        if (window != null) {
            window.setContentView(inflate);
        }
        Window window2 = create.getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.h.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5531i.m6993f(create, activity, view);
            }
        });
        new CountDownTimerC5532a(textView, activity, create).start();
    }
}
