package com.limit.cache.p336d;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.CountDownTimer;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.basics.frame.bean.BaseEntity;
import com.basics.frame.widget.DialogC3342g;
import com.basics.frame.widget.DialogC3348k;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.adapter.C5327t;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.ObGameToken;
import com.limit.cache.bean.config.WinEntity;
import com.limit.cache.bean.config.WinNewEntity;
import com.limit.cache.dialog.VipPayTipsDialog;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5472d;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5530h;
import com.p481cw.p482x173d658.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import me.bakumon.library.view.BulletinView;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1481x;
import p392d.p393a.AbstractC6910g;
import p421f.C7145r;
import p421f.p424c0.C7122p;
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.d.m */
/* loaded from: classes.dex */
public final class C5383m {

    /* renamed from: a */
    public static final C5383m f22899a = new C5383m();

    /* renamed from: com.limit.cache.d.m$a */
    /* loaded from: classes.dex */
    public static final class C5384a extends AbstractC5471c<ObGameToken> {

        /* renamed from: d */
        final /* synthetic */ Context f22900d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5384a(Context context) {
            super((Activity) context, true);
            this.f22900d = context;
            Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ObGameToken obGameToken) {
            boolean m2145m;
            String str = null;
            m2145m = C7122p.m2145m(SdkVersion.MINI_VERSION, obGameToken == null ? null : obGameToken.getLink_type(), true);
            if (m2145m) {
                C5377i.m7499o(this.f22900d, obGameToken == null ? null : obGameToken.getUrl());
            } else {
                C5377i.m7495s(this.f22900d, obGameToken == null ? null : obGameToken.getUrl());
            }
            C1481x c1481x = C1481x.f6880a;
            if (obGameToken != null) {
                str = obGameToken.getUrl();
            }
            c1481x.m20601h("home_ob", str);
        }
    }

    /* renamed from: com.limit.cache.d.m$b */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5385b extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ CardView f22901a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5385b(CardView cardView, long j) {
            super(j, 1000L);
            this.f22901a = cardView;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            CardView cardView = this.f22901a;
            if (cardView == null) {
                return;
            }
            cardView.setVisibility(8);
        }

        @Override // android.os.CountDownTimer
        @SuppressLint({"SetTextI18n"})
        public void onTick(long j) {
        }
    }

    private C5383m() {
    }

    /* renamed from: b */
    private final void m7441b(Context context) {
        AbstractC6910g<BaseEntity<ObGameToken>> m7208C0 = C5482i.m7101b().m7208C0();
        Objects.requireNonNull(context, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        m7208C0.m2454k(C1477v.m20621f((RxAppCompatActivity) context)).mo2376d(new C5384a(context));
    }

    /* renamed from: c */
    private final void m7440c(List<? extends WinNewEntity> list, BulletinView bulletinView, int i) {
        Context context = null;
        if (C7261l.m1867a(String.valueOf(list.get(i).getUrl_type()), SdkVersion.MINI_VERSION)) {
            m7441b(bulletinView == null ? null : bulletinView.getContext());
        } else {
            C5377i.m7495s(bulletinView == null ? null : bulletinView.getContext(), list.get(i).getUrl());
        }
        C5472d c5472d = C5472d.f23102a;
        if (bulletinView != null) {
            context = bulletinView.getContext();
        }
        c5472d.m7109d(context, list.get(i).getUrl());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:3:0x0007, B:7:0x0016, B:11:0x002b, B:15:0x004c, B:21:0x006a, B:28:0x00a4, B:31:0x00c3, B:34:0x00ab, B:37:0x00b2, B:38:0x009c, B:39:0x0080, B:42:0x0094, B:43:0x0087, B:46:0x008e, B:47:0x0071, B:48:0x0067, B:49:0x0054, B:52:0x005b, B:55:0x0035, B:58:0x003c, B:61:0x0043, B:64:0x001e, B:67:0x0025, B:71:0x00d6, B:73:0x0010), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:3:0x0007, B:7:0x0016, B:11:0x002b, B:15:0x004c, B:21:0x006a, B:28:0x00a4, B:31:0x00c3, B:34:0x00ab, B:37:0x00b2, B:38:0x009c, B:39:0x0080, B:42:0x0094, B:43:0x0087, B:46:0x008e, B:47:0x0071, B:48:0x0067, B:49:0x0054, B:52:0x005b, B:55:0x0035, B:58:0x003c, B:61:0x0043, B:64:0x001e, B:67:0x0025, B:71:0x00d6, B:73:0x0010), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7434i(CardView cardView, final BulletinView bulletinView, String str) {
        WinEntity wintick;
        List<String> games;
        WinEntity wintick2;
        List<String> pages;
        boolean z;
        WinEntity wintick3;
        boolean z2;
        WinEntity wintick4;
        WinEntity wintick5;
        C7261l.m1863e(str, "page");
        try {
            ConfigEntity m7464f = C5379k.m7464f();
            Long l = null;
            if ((m7464f == null ? null : m7464f.getWintick()) != null) {
                ConfigEntity m7464f2 = C5379k.m7464f();
                if (m7464f2 != null && (wintick = m7464f2.getWintick()) != null) {
                    games = wintick.getGames();
                    if (games != null) {
                        ConfigEntity m7464f3 = C5379k.m7464f();
                        int i = 1;
                        if (m7464f3 != null && (wintick2 = m7464f3.getWintick()) != null && (pages = wintick2.getPages()) != null && pages.contains(str)) {
                            z = true;
                            if (z) {
                                ConfigEntity m7464f4 = C5379k.m7464f();
                                if (m7464f4 != null && (wintick3 = m7464f4.getWintick()) != null && wintick3.getStatus() == 1) {
                                    z2 = true;
                                    if (z2) {
                                        if (cardView != null) {
                                            cardView.setVisibility(0);
                                        }
                                        final List<WinNewEntity> m7456n = C5379k.m7456n();
                                        if (bulletinView != null) {
                                            bulletinView.setAdapter(new C5327t(bulletinView.getContext(), m7456n));
                                        }
                                        if (bulletinView != null) {
                                            ConfigEntity m7464f5 = C5379k.m7464f();
                                            if (m7464f5 != null && (wintick4 = m7464f5.getWintick()) != null) {
                                                i = wintick4.getInterval() * 60;
                                            }
                                            bulletinView.setFlipInterval(i * IjkMediaCodecInfo.RANK_MAX);
                                        }
                                        if (bulletinView != null) {
                                            bulletinView.setOnBulletinItemClickListener(new BulletinView.AbstractC7772a() { // from class: com.limit.cache.d.e
                                                @Override // me.bakumon.library.view.BulletinView.AbstractC7772a
                                                /* renamed from: a */
                                                public final void mo207a(int i2) {
                                                    C5383m.m7433j(m7456n, bulletinView, i2);
                                                }
                                            });
                                        }
                                        ConfigEntity m7464f6 = C5379k.m7464f();
                                        if (m7464f6 != null && (wintick5 = m7464f6.getWintick()) != null) {
                                            l = Long.valueOf(wintick5.getTimes() * m7456n.size() * IjkMediaCodecInfo.RANK_MAX);
                                        }
                                        C7261l.m1865c(l);
                                        new CountDownTimerC5385b(cardView, l.longValue()).start();
                                        return;
                                    }
                                }
                                z2 = false;
                                if (z2) {
                                }
                            }
                        }
                        z = false;
                        if (z) {
                        }
                    }
                }
                games = null;
                if (games != null) {
                }
            }
            if (cardView == null) {
                return;
            }
            cardView.setVisibility(8);
        } catch (Exception unused) {
            if (cardView == null) {
                return;
            }
            cardView.setVisibility(8);
        }
    }

    /* renamed from: j */
    public static final void m7433j(List list, BulletinView bulletinView, int i) {
        C7261l.m1863e(list, "$list");
        f22899a.m7440c(list, bulletinView, i);
    }

    /* renamed from: k */
    public static final void m7432k(final Context context) {
        if (context == null || C5530h.m7000a()) {
            return;
        }
        DialogC3342g dialogC3342g = new DialogC3342g(context, "请先绑定手机号！");
        dialogC3342g.show();
        dialogC3342g.m14552f("去绑定");
        dialogC3342g.m14551g(new DialogC3342g.AbstractC3343a() { // from class: com.limit.cache.d.d
            @Override // com.basics.frame.widget.DialogC3342g.AbstractC3343a
            /* renamed from: a */
            public final void mo5347a() {
                C5383m.m7431l(context);
            }
        });
    }

    /* renamed from: l */
    public static final void m7431l(Context context) {
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        C5377i.m7501m((Activity) context, 0);
    }

    /* renamed from: m */
    public static final void m7430m(BaseViewHolder baseViewHolder, Context context, String str, int i, int i2) {
        int i3;
        int i4;
        int color;
        String m1857k;
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(context, "mContext");
        C7261l.m1863e(str, "price");
        ConfigEntity.VideoCornerMaker m7463g = C5379k.m7463g();
        if (m7463g != null) {
            i4 = m7463g.getMovie_show_free();
            i3 = m7463g.getMovie_show_type();
        } else {
            i3 = 0;
            i4 = 0;
        }
        if (i != 1) {
            if (i == 2) {
                baseViewHolder.setGone(R.id.tvType, true);
                if (i2 == 1) {
                    baseViewHolder.setText(R.id.tvType, R.string.purchased);
                    baseViewHolder.setBackgroundRes(R.id.tvType, R.drawable.corner_purchased_bg);
                } else if (i3 == 1) {
                    baseViewHolder.setText(R.id.tvType, R.string.charge);
                    baseViewHolder.setBackgroundRes(R.id.tvType, R.drawable.corner_pay_bg);
                    color = context.getResources().getColor(R.color.color_B25B00);
                    baseViewHolder.setTextColor(R.id.tvType, color);
                } else {
                    m1857k = C7261l.m1857k("¥", str);
                }
            } else if (i != 3) {
                baseViewHolder.setGone(R.id.tvType, false);
                return;
            } else {
                baseViewHolder.setGone(R.id.tvType, true);
                m1857k = "VIP";
            }
            baseViewHolder.setText(R.id.tvType, m1857k);
            baseViewHolder.setBackgroundRes(R.id.tvType, R.drawable.corner_pay_bg);
            color = context.getResources().getColor(R.color.color_B25B00);
            baseViewHolder.setTextColor(R.id.tvType, color);
        } else if (i4 == 1) {
            baseViewHolder.setText(R.id.tvType, R.string.free);
            baseViewHolder.setGone(R.id.tvType, true);
            baseViewHolder.setTextColor(R.id.tvType, context.getResources().getColor(R.color.white));
            baseViewHolder.setBackgroundRes(R.id.tvType, R.drawable.corner_free_bg);
            return;
        } else {
            baseViewHolder.setText(R.id.tvType, "");
            baseViewHolder.setGone(R.id.tvType, false);
        }
        color = context.getResources().getColor(R.color.text_646464);
        baseViewHolder.setTextColor(R.id.tvType, color);
    }

    /* renamed from: o */
    public static final void m7428o(AbstractC7225a abstractC7225a, DialogC3348k dialogC3348k) {
        C7261l.m1863e(abstractC7225a, "$buyVipInterface");
        C7261l.m1863e(dialogC3348k, "$tipsDialog");
        abstractC7225a.mo803b();
        dialogC3348k.dismiss();
    }

    /* renamed from: p */
    public static final void m7427p(String str) {
        C7261l.m1863e(str, "msg");
        C5377i.m7510d(str);
    }

    /* renamed from: q */
    public static final void m7426q(final Context context) {
        VipPayTipsDialog m7258a;
        if (context == null || C5530h.m7000a()) {
            return;
        }
        if (ApplicationC5344b.f22811h.m14597l()) {
            DialogC3342g dialogC3342g = new DialogC3342g(context, context.getString(R.string.view_time_tips));
            dialogC3342g.show();
            dialogC3342g.m14552f(context.getString(R.string.login_register));
            dialogC3342g.m14551g(new DialogC3342g.AbstractC3343a() { // from class: com.limit.cache.d.f
                @Override // com.basics.frame.widget.DialogC3342g.AbstractC3343a
                /* renamed from: a */
                public final void mo5347a() {
                    C5383m.m7424s(context);
                }
            });
        } else if (ApplicationC5344b.f22811h.m14600i() || (m7258a = VipPayTipsDialog.f23028a.m7258a(context)) == null) {
        } else {
            m7258a.show(((AppCompatActivity) context).m24335c0(), "VipPayTipsDialog");
        }
    }

    /* renamed from: r */
    public static final void m7425r(final Context context, VipPayTipsDialog.AbstractC5428b abstractC5428b) {
        VipPayTipsDialog m7257b;
        if (context == null || C5530h.m7000a()) {
            return;
        }
        if (ApplicationC5344b.f22811h.m14597l()) {
            DialogC3342g dialogC3342g = new DialogC3342g(context, context.getString(R.string.view_time_tips));
            dialogC3342g.show();
            dialogC3342g.m14552f(context.getString(R.string.login_register));
            dialogC3342g.m14551g(new DialogC3342g.AbstractC3343a() { // from class: com.limit.cache.d.h
                @Override // com.basics.frame.widget.DialogC3342g.AbstractC3343a
                /* renamed from: a */
                public final void mo5347a() {
                    C5383m.m7423t(context);
                }
            });
        } else if (ApplicationC5344b.f22811h.m14600i() || abstractC5428b == null || (m7257b = VipPayTipsDialog.f23028a.m7257b(context, abstractC5428b)) == null) {
        } else {
            m7257b.show(((AppCompatActivity) context).m24335c0(), "VipPayTipsDialog");
        }
    }

    /* renamed from: s */
    public static final void m7424s(Context context) {
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        C5377i.m7491w((Activity) context);
    }

    /* renamed from: t */
    public static final void m7423t(Context context) {
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        C5377i.m7491w((Activity) context);
    }

    /* renamed from: a */
    public final long m7442a(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
        Calendar calendar = Calendar.getInstance();
        try {
            Date parse = simpleDateFormat.parse(str);
            Objects.requireNonNull(parse);
            calendar.setTime(parse);
            return (calendar.get(11) * 60 * 60 * IjkMediaCodecInfo.RANK_MAX) + (calendar.get(12) * 60 * IjkMediaCodecInfo.RANK_MAX) + (calendar.get(13) * IjkMediaCodecInfo.RANK_MAX);
        } catch (ParseException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: n */
    public final DialogC3348k m7429n(Context context, String str, final AbstractC7225a<C7145r> abstractC7225a) {
        C7261l.m1863e(abstractC7225a, "buyVipInterface");
        C7261l.m1865c(context);
        final DialogC3348k dialogC3348k = new DialogC3348k(context, str);
        dialogC3348k.show();
        dialogC3348k.m14528d("立即充值");
        dialogC3348k.m14527e(new DialogC3348k.AbstractC3349a() { // from class: com.limit.cache.d.g
            @Override // com.basics.frame.widget.DialogC3348k.AbstractC3349a
            /* renamed from: a */
            public final void mo6297a() {
                C5383m.m7428o(abstractC7225a, dialogC3348k);
            }
        });
        return dialogC3348k;
    }
}
