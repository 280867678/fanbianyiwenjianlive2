package com.limit.cache.p341h;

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
import com.basics.frame.widget.DialogC3330k;
import com.p486fq.p000x2d5a7ca1.R;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.h.i */
/* loaded from: classes.dex */
public final class C5505i {

    /* renamed from: a */
    public static final C5505i f21038a = new C5505i();

    /* renamed from: com.limit.cache.h.i$a */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5506a extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ TextView f21039a;

        /* renamed from: b */
        final /* synthetic */ Activity f21040b;

        /* renamed from: c */
        final /* synthetic */ Dialog f21041c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5506a(TextView textView, Activity activity, Dialog dialog) {
            super(5000L, 1000L);
            this.f21039a = textView;
            this.f21040b = activity;
            this.f21041c = dialog;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.f21041c.dismiss();
            this.f21040b.finish();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            TextView textView = this.f21039a;
            textView.setText("确定 (" + (j / ((long) IjkMediaCodecInfo.RANK_MAX)) + "s)");
            this.f21039a.setBackgroundResource(R.drawable.notice_bg);
            this.f21039a.setTextColor(this.f21040b.getResources().getColor(R.color.color_33));
        }
    }

    private C5505i() {
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: c */
    public static final void m24445c(final Activity activity) {
        C7234l.m30617e(activity, "activity");
        final DialogC3330k dialogC3330k = new DialogC3330k(activity, "友情提示", "请勿使用模拟器观看，用手机更流畅");
        dialogC3330k.show();
        dialogC3330k.setCancelable(false);
        dialogC3330k.setCanceledOnTouchOutside(false);
        dialogC3330k.mo12575d("确定");
        dialogC3330k.mo12576e(new DialogC3330k.AbstractC3331a() { // from class: com.limit.cache.h.a
            @Override // com.basics.frame.widget.DialogC3330k.AbstractC3331a
            /* renamed from: a */
            public final void mo12578a() {
                C5505i.m24446d(activity, dialogC3330k);
            }
        });
    }

    /* renamed from: d */
    public static final void m24446d(Activity activity, DialogC3330k dialogC3330k) {
        C7234l.m30617e(activity, "$activity");
        C7234l.m30617e(dialogC3330k, "$dialog");
        activity.finish();
        dialogC3330k.dismiss();
    }

    /* renamed from: f */
    public static final void m24447f(Dialog dialog, Activity activity, View view) {
        C7234l.m30617e(dialog, "$dialog");
        C7234l.m30617e(activity, "$activity");
        dialog.dismiss();
        activity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: e */
    public final void mo21151e(final Activity activity, String str) {
        C7234l.m30617e(activity, "activity");
        C7234l.m30617e(str, "hint");
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        View inflate = LayoutInflater.from(activity).inflate(R.layout.dialog_mine_vip, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.tv_hint_dialog_mine_vip)).setText(C7234l.m30623k("", str));
        TextView textView = (TextView) inflate.findViewById(R.id.tv_btn_dialog_mine_vip);
        textView.setText("确定 (5s)");
        final AlertDialog create = builder.create();
        C7234l.m30616d(create, "builder.create()");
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
                C5505i.m24447f(create, activity, view);
            }
        });
        new CountDownTimerC5506a(textView, activity, create).start();
    }
}
