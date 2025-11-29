package com.limit.cache.p346h;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.basics.frame.widget.DialogC3419n;
import com.basics.frame.widget.DialogC3421o;
import com.p490wr.p491xf0493707.R;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.h.n */
/* loaded from: classes.dex */
public final class C5672n {

    /* renamed from: a */
    public static final C5672n f23530a = new C5672n();

    /* renamed from: com.limit.cache.h.n$a */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5673a extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ DialogC3421o f23531a;

        /* renamed from: b */
        final /* synthetic */ String f23532b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5673a(DialogC3421o dialogC3421o, String str) {
            super(5000L, 1000L);
            this.f23531a = dialogC3421o;
            this.f23532b = str;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.f23531a.dismiss();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            DialogC3421o dialogC3421o = this.f23531a;
            dialogC3421o.m15439d(this.f23532b + " (" + (j / ((long) IjkMediaCodecInfo.RANK_MAX)) + "s)");
        }
    }

    /* renamed from: com.limit.cache.h.n$b */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5674b extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ DialogC3421o f23533a;

        /* renamed from: b */
        final /* synthetic */ String f23534b;

        /* renamed from: c */
        final /* synthetic */ AbstractC7567a<C7487r> f23535c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5674b(DialogC3421o dialogC3421o, String str, AbstractC7567a<C7487r> abstractC7567a) {
            super(5000L, 1000L);
            this.f23533a = dialogC3421o;
            this.f23534b = str;
            this.f23535c = abstractC7567a;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.f23535c.mo851b();
            this.f23533a.dismiss();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            DialogC3421o dialogC3421o = this.f23533a;
            dialogC3421o.m15439d(this.f23534b + " (" + (j / ((long) IjkMediaCodecInfo.RANK_MAX)) + "s)");
        }
    }

    /* renamed from: com.limit.cache.h.n$c */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5675c extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ TextView f23536a;

        /* renamed from: b */
        final /* synthetic */ Activity f23537b;

        /* renamed from: c */
        final /* synthetic */ Dialog f23538c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5675c(TextView textView, Activity activity, Dialog dialog) {
            super(5000L, 1000L);
            this.f23536a = textView;
            this.f23537b = activity;
            this.f23538c = dialog;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.f23538c.dismiss();
            this.f23537b.finish();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            TextView textView = this.f23536a;
            textView.setText("确定 (" + (j / ((long) IjkMediaCodecInfo.RANK_MAX)) + "s)");
            this.f23536a.setBackgroundResource(R.drawable.notice_bg);
            this.f23536a.setTextColor(this.f23537b.getResources().getColor(R.color.color_33));
        }
    }

    private C5672n() {
    }

    /* renamed from: i */
    public static final void m7658i(AbstractC7578l abstractC7578l, DialogC3419n dialogC3419n) {
        C7603l.m1980e(abstractC7578l, "$dismissInterface1");
        C7603l.m1980e(dialogC3419n, "$dialog");
        abstractC7578l.mo368a(dialogC3419n);
    }

    /* renamed from: j */
    public static final void m7657j(AbstractC7578l abstractC7578l, DialogC3419n dialogC3419n) {
        C7603l.m1980e(abstractC7578l, "$dismissInterface2");
        C7603l.m1980e(dialogC3419n, "$dialog");
        abstractC7578l.mo368a(dialogC3419n);
    }

    /* renamed from: k */
    public static final void m7656k(DialogC3419n dialogC3419n) {
        C7603l.m1980e(dialogC3419n, "$dialog");
        dialogC3419n.dismiss();
    }

    /* renamed from: n */
    public static final void m7653n(DialogC3421o dialogC3421o) {
        C7603l.m1980e(dialogC3421o, "$dialog");
        dialogC3421o.dismiss();
    }

    /* renamed from: o */
    public static final void m7652o(AbstractC7567a abstractC7567a, DialogC3421o dialogC3421o) {
        C7603l.m1980e(abstractC7567a, "$dismissInterface");
        C7603l.m1980e(dialogC3421o, "$dialog");
        abstractC7567a.mo851b();
        dialogC3421o.dismiss();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: p */
    public static final void m7651p(final Activity activity) {
        C7603l.m1980e(activity, "activity");
        final DialogC3421o dialogC3421o = new DialogC3421o(activity, "友情提示", "请勿使用模拟器观看，用手机更流畅");
        dialogC3421o.show();
        dialogC3421o.setCancelable(false);
        dialogC3421o.setCanceledOnTouchOutside(false);
        dialogC3421o.m15439d("确定");
        dialogC3421o.m15438e(new DialogC3421o.AbstractC3422a() { // from class: com.limit.cache.h.c
            @Override // com.basics.frame.widget.DialogC3421o.AbstractC3422a
            /* renamed from: a */
            public final void mo6620a() {
                C5672n.m7650q(activity, dialogC3421o);
            }
        });
    }

    /* renamed from: q */
    public static final void m7650q(Activity activity, DialogC3421o dialogC3421o) {
        C7603l.m1980e(activity, "$activity");
        C7603l.m1980e(dialogC3421o, "$dialog");
        activity.finish();
        dialogC3421o.dismiss();
    }

    /* renamed from: s */
    public static final void m7648s(Dialog dialog, Activity activity, View view) {
        C7603l.m1980e(dialog, "$dialog");
        C7603l.m1980e(activity, "$activity");
        dialog.dismiss();
        activity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: h */
    public final DialogC3419n m7659h(Context context, String str, String str2, String str3, String str4, String str5, final AbstractC7578l<? super DialogC3419n, C7487r> abstractC7578l, final AbstractC7578l<? super DialogC3419n, C7487r> abstractC7578l2) {
        C7603l.m1980e(context, "content");
        C7603l.m1980e(abstractC7578l, "dismissInterface1");
        C7603l.m1980e(abstractC7578l2, "dismissInterface2");
        final DialogC3419n dialogC3419n = new DialogC3419n(context, str, str2);
        dialogC3419n.show();
        dialogC3419n.setCancelable(false);
        dialogC3419n.setCanceledOnTouchOutside(false);
        dialogC3419n.m15447i(str3);
        dialogC3419n.m15446j(str4);
        dialogC3419n.m15448h(str5);
        dialogC3419n.m15445k(new DialogC3419n.AbstractC3420a() { // from class: com.limit.cache.h.e
            @Override // com.basics.frame.widget.DialogC3419n.AbstractC3420a
            /* renamed from: a */
            public final void mo7673a() {
                C5672n.m7658i(abstractC7578l, dialogC3419n);
            }
        });
        dialogC3419n.m15444l(new DialogC3419n.AbstractC3420a() { // from class: com.limit.cache.h.b
            @Override // com.basics.frame.widget.DialogC3419n.AbstractC3420a
            /* renamed from: a */
            public final void mo7673a() {
                C5672n.m7657j(abstractC7578l2, dialogC3419n);
            }
        });
        dialogC3419n.m15443m(new DialogC3419n.AbstractC3420a() { // from class: com.limit.cache.h.g
            @Override // com.basics.frame.widget.DialogC3419n.AbstractC3420a
            /* renamed from: a */
            public final void mo7673a() {
                C5672n.m7656k(dialogC3419n);
            }
        });
        return dialogC3419n;
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: l */
    public final void m7655l(Activity activity, String str, String str2, String str3) {
        C7603l.m1980e(str, "title");
        C7603l.m1980e(str3, "btnStr");
        if (activity != null) {
            final DialogC3421o dialogC3421o = new DialogC3421o(activity, str, str2);
            dialogC3421o.show();
            dialogC3421o.setCancelable(false);
            dialogC3421o.setCanceledOnTouchOutside(false);
            dialogC3421o.m15439d(str3);
            dialogC3421o.m15438e(new DialogC3421o.AbstractC3422a() { // from class: com.limit.cache.h.f
                @Override // com.basics.frame.widget.DialogC3421o.AbstractC3422a
                /* renamed from: a */
                public final void mo6620a() {
                    C5672n.m7653n(dialogC3421o);
                }
            });
            new CountDownTimerC5673a(dialogC3421o, str3).start();
        }
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: m */
    public final void m7654m(Activity activity, String str, String str2, String str3, final AbstractC7567a<C7487r> abstractC7567a) {
        C7603l.m1980e(str, "title");
        C7603l.m1980e(str3, "btnStr");
        C7603l.m1980e(abstractC7567a, "dismissInterface");
        if (activity == null || activity.isFinishing()) {
            return;
        }
        final DialogC3421o dialogC3421o = new DialogC3421o(activity, str, str2);
        dialogC3421o.show();
        dialogC3421o.setCancelable(false);
        dialogC3421o.setCanceledOnTouchOutside(false);
        dialogC3421o.m15439d(str3);
        dialogC3421o.m15438e(new DialogC3421o.AbstractC3422a() { // from class: com.limit.cache.h.a
            @Override // com.basics.frame.widget.DialogC3421o.AbstractC3422a
            /* renamed from: a */
            public final void mo6620a() {
                C5672n.m7652o(abstractC7567a, dialogC3421o);
            }
        });
        new CountDownTimerC5674b(dialogC3421o, str3, abstractC7567a).start();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: r */
    public final void m7649r(final Activity activity, String str) {
        C7603l.m1980e(activity, "activity");
        C7603l.m1980e(str, "hint");
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        View inflate = LayoutInflater.from(activity).inflate(R.layout.dialog_mine_vip, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.tv_hint_dialog_mine_vip)).setText(C7603l.m1974k("", str));
        TextView textView = (TextView) inflate.findViewById(R.id.tv_btn_dialog_mine_vip);
        textView.setText("确定 (5s)");
        final AlertDialog create = builder.create();
        C7603l.m1981d(create, "builder.create()");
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
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.h.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5672n.m7648s(create, activity, view);
            }
        });
        new CountDownTimerC5675c(textView, activity, create).start();
    }
}
