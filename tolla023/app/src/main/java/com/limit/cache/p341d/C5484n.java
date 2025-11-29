package com.limit.cache.p341d;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.CountDownTimer;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.basics.frame.bean.BaseEntity;
import com.basics.frame.widget.DialogC3413j;
import com.basics.frame.widget.DialogC3421o;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.adapter.C5419x;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.ObGameToken;
import com.limit.cache.bean.config.WinEntity;
import com.limit.cache.bean.config.WinNewEntity;
import com.limit.cache.dialog.VipPayTipsDialog;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5584d;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5671m;
import com.p490wr.p491xf0493707.R;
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
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1498z;
import p397d.p398a.AbstractC7252g;
import p426f.C7487r;
import p426f.p429c0.C7464p;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.d.n */
/* loaded from: classes.dex */
public final class C5484n {

    /* renamed from: a */
    public static final C5484n f23179a = new C5484n();

    /* renamed from: com.limit.cache.d.n$a */
    /* loaded from: classes.dex */
    public static final class C5485a extends AbstractC5583c<ObGameToken> {

        /* renamed from: d */
        final /* synthetic */ Context f23180d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5485a(Context context) {
            super((Activity) context, true);
            this.f23180d = context;
            Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ObGameToken obGameToken) {
            boolean m2271m;
            String str = null;
            m2271m = C7464p.m2271m(SdkVersion.MINI_VERSION, obGameToken == null ? null : obGameToken.getLink_type(), true);
            if (m2271m) {
                C5477j.m8294s(this.f23180d, obGameToken == null ? null : obGameToken.getUrl());
            } else {
                C5477j.m8289x(this.f23180d, obGameToken == null ? null : obGameToken.getUrl());
            }
            C1498z c1498z = C1498z.f6887a;
            if (obGameToken != null) {
                str = obGameToken.getUrl();
            }
            c1498z.m21613h("home_ob", str);
        }
    }

    /* renamed from: com.limit.cache.d.n$b */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5486b extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ CardView f23181a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5486b(CardView cardView, long j) {
            super(j, 1000L);
            this.f23181a = cardView;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            CardView cardView = this.f23181a;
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

    private C5484n() {
    }

    /* renamed from: b */
    private final void m8233b(Context context) {
        AbstractC7252g<BaseEntity<ObGameToken>> m7925Y0 = C5594i.m7839b().m7925Y0();
        Objects.requireNonNull(context, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        m7925Y0.m2583k(C1493w.m21634f((RxAppCompatActivity) context)).mo2505d(new C5485a(context));
    }

    /* renamed from: c */
    private final void m8232c(List<? extends WinNewEntity> list, BulletinView bulletinView, int i) {
        Context context = null;
        if (C7603l.m1984a(String.valueOf(list.get(i).getUrl_type()), SdkVersion.MINI_VERSION)) {
            m8233b(bulletinView == null ? null : bulletinView.getContext());
        } else {
            C5477j.m8289x(bulletinView == null ? null : bulletinView.getContext(), list.get(i).getUrl());
        }
        C5584d c5584d = C5584d.f23406a;
        if (bulletinView != null) {
            context = bulletinView.getContext();
        }
        c5584d.m7847d(context, list.get(i).getUrl());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:3:0x0007, B:7:0x0016, B:11:0x002b, B:15:0x004c, B:21:0x006a, B:28:0x00a4, B:31:0x00c3, B:34:0x00ab, B:37:0x00b2, B:38:0x009c, B:39:0x0080, B:42:0x0094, B:43:0x0087, B:46:0x008e, B:47:0x0071, B:48:0x0067, B:49:0x0054, B:52:0x005b, B:55:0x0035, B:58:0x003c, B:61:0x0043, B:64:0x001e, B:67:0x0025, B:71:0x00d6, B:73:0x0010), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:3:0x0007, B:7:0x0016, B:11:0x002b, B:15:0x004c, B:21:0x006a, B:28:0x00a4, B:31:0x00c3, B:34:0x00ab, B:37:0x00b2, B:38:0x009c, B:39:0x0080, B:42:0x0094, B:43:0x0087, B:46:0x008e, B:47:0x0071, B:48:0x0067, B:49:0x0054, B:52:0x005b, B:55:0x0035, B:58:0x003c, B:61:0x0043, B:64:0x001e, B:67:0x0025, B:71:0x00d6, B:73:0x0010), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8226i(CardView cardView, final BulletinView bulletinView, String str) {
        WinEntity wintick;
        List<String> games;
        WinEntity wintick2;
        List<String> pages;
        boolean z;
        WinEntity wintick3;
        boolean z2;
        WinEntity wintick4;
        WinEntity wintick5;
        C7603l.m1980e(str, "page");
        try {
            ConfigEntity m8256f = C5479l.m8256f();
            Long l = null;
            if ((m8256f == null ? null : m8256f.getWintick()) != null) {
                ConfigEntity m8256f2 = C5479l.m8256f();
                if (m8256f2 != null && (wintick = m8256f2.getWintick()) != null) {
                    games = wintick.getGames();
                    if (games != null) {
                        ConfigEntity m8256f3 = C5479l.m8256f();
                        int i = 1;
                        if (m8256f3 != null && (wintick2 = m8256f3.getWintick()) != null && (pages = wintick2.getPages()) != null && pages.contains(str)) {
                            z = true;
                            if (z) {
                                ConfigEntity m8256f4 = C5479l.m8256f();
                                if (m8256f4 != null && (wintick3 = m8256f4.getWintick()) != null && wintick3.getStatus() == 1) {
                                    z2 = true;
                                    if (z2) {
                                        if (cardView != null) {
                                            cardView.setVisibility(0);
                                        }
                                        final List<WinNewEntity> m8244r = C5479l.m8244r();
                                        if (bulletinView != null) {
                                            bulletinView.setAdapter(new C5419x(bulletinView.getContext(), m8244r));
                                        }
                                        if (bulletinView != null) {
                                            ConfigEntity m8256f5 = C5479l.m8256f();
                                            if (m8256f5 != null && (wintick4 = m8256f5.getWintick()) != null) {
                                                i = wintick4.getInterval() * 60;
                                            }
                                            bulletinView.setFlipInterval(i * IjkMediaCodecInfo.RANK_MAX);
                                        }
                                        if (bulletinView != null) {
                                            bulletinView.setOnBulletinItemClickListener(new BulletinView.AbstractC8148a() { // from class: com.limit.cache.d.e
                                                @Override // me.bakumon.library.view.BulletinView.AbstractC8148a
                                                /* renamed from: a */
                                                public final void mo207a(int i2) {
                                                    C5484n.m8225j(m8244r, bulletinView, i2);
                                                }
                                            });
                                        }
                                        ConfigEntity m8256f6 = C5479l.m8256f();
                                        if (m8256f6 != null && (wintick5 = m8256f6.getWintick()) != null) {
                                            l = Long.valueOf(wintick5.getTimes() * m8244r.size() * IjkMediaCodecInfo.RANK_MAX);
                                        }
                                        C7603l.m1982c(l);
                                        new CountDownTimerC5486b(cardView, l.longValue()).start();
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
    public static final void m8225j(List list, BulletinView bulletinView, int i) {
        C7603l.m1980e(list, "$list");
        f23179a.m8232c(list, bulletinView, i);
    }

    /* renamed from: k */
    public static final void m8224k(final Context context) {
        if (context == null || C5671m.m7668a()) {
            return;
        }
        DialogC3413j dialogC3413j = new DialogC3413j(context, "请先绑定手机号！");
        dialogC3413j.show();
        dialogC3413j.m15476f("去绑定");
        dialogC3413j.m15475g(new DialogC3413j.AbstractC3414a() { // from class: com.limit.cache.d.d
            @Override // com.basics.frame.widget.DialogC3413j.AbstractC3414a
            /* renamed from: a */
            public final void mo5478a() {
                C5484n.m8223l(context);
            }
        });
    }

    /* renamed from: l */
    public static final void m8223l(Context context) {
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        C5477j.m8296q((Activity) context, 0);
    }

    /* renamed from: m */
    public static final void m8222m(BaseViewHolder baseViewHolder, Context context, String str, int i, int i2) {
        int i3;
        int i4;
        int color;
        String m1974k;
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(context, "mContext");
        C7603l.m1980e(str, "price");
        ConfigEntity.VideoCornerMaker m8255g = C5479l.m8255g();
        if (m8255g != null) {
            i4 = m8255g.getMovie_show_free();
            i3 = m8255g.getMovie_show_type();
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
                    m1974k = C7603l.m1974k("¥", str);
                }
            } else if (i != 3) {
                baseViewHolder.setGone(R.id.tvType, false);
                return;
            } else {
                baseViewHolder.setGone(R.id.tvType, true);
                m1974k = "VIP";
            }
            baseViewHolder.setText(R.id.tvType, m1974k);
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
    public static final void m8220o(AbstractC7567a abstractC7567a, DialogC3421o dialogC3421o) {
        C7603l.m1980e(abstractC7567a, "$buyVipInterface");
        C7603l.m1980e(dialogC3421o, "$tipsDialog");
        abstractC7567a.mo851b();
        dialogC3421o.dismiss();
    }

    /* renamed from: p */
    public static final void m8219p(String str) {
        C7603l.m1980e(str, "msg");
        C5477j.m8305h(str);
    }

    /* renamed from: q */
    public static final void m8218q(final Context context) {
        VipPayTipsDialog m8021a;
        if (context == null || C5671m.m7668a()) {
            return;
        }
        if (ApplicationC5437b.f23061h.m15534l()) {
            DialogC3413j dialogC3413j = new DialogC3413j(context, context.getString(R.string.view_time_tips));
            dialogC3413j.show();
            dialogC3413j.m15476f(context.getString(R.string.login_register));
            dialogC3413j.m15475g(new DialogC3413j.AbstractC3414a() { // from class: com.limit.cache.d.f
                @Override // com.basics.frame.widget.DialogC3413j.AbstractC3414a
                /* renamed from: a */
                public final void mo5478a() {
                    C5484n.m8216s(context);
                }
            });
        } else if (ApplicationC5437b.f23061h.m15537i() || (m8021a = VipPayTipsDialog.f23322a.m8021a(context)) == null) {
        } else {
            m8021a.show(((AppCompatActivity) context).m25370m0(), "VipPayTipsDialog");
        }
    }

    /* renamed from: r */
    public static final void m8217r(final Context context, VipPayTipsDialog.AbstractC5533b abstractC5533b) {
        VipPayTipsDialog m8020b;
        if (context == null || C5671m.m7668a()) {
            return;
        }
        if (ApplicationC5437b.f23061h.m15534l()) {
            DialogC3413j dialogC3413j = new DialogC3413j(context, context.getString(R.string.view_time_tips));
            dialogC3413j.show();
            dialogC3413j.m15476f(context.getString(R.string.login_register));
            dialogC3413j.m15475g(new DialogC3413j.AbstractC3414a() { // from class: com.limit.cache.d.h
                @Override // com.basics.frame.widget.DialogC3413j.AbstractC3414a
                /* renamed from: a */
                public final void mo5478a() {
                    C5484n.m8215t(context);
                }
            });
        } else if (ApplicationC5437b.f23061h.m15537i() || abstractC5533b == null || (m8020b = VipPayTipsDialog.f23322a.m8020b(context, abstractC5533b)) == null) {
        } else {
            m8020b.show(((AppCompatActivity) context).m25370m0(), "VipPayTipsDialog");
        }
    }

    /* renamed from: s */
    public static final void m8216s(Context context) {
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        C5477j.m8341B((Activity) context);
    }

    /* renamed from: t */
    public static final void m8215t(Context context) {
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        C5477j.m8341B((Activity) context);
    }

    /* renamed from: a */
    public final long m8234a(String str) {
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
    public final DialogC3421o m8221n(Context context, String str, final AbstractC7567a<C7487r> abstractC7567a) {
        C7603l.m1980e(abstractC7567a, "buyVipInterface");
        C7603l.m1982c(context);
        final DialogC3421o dialogC3421o = new DialogC3421o(context, str);
        dialogC3421o.show();
        dialogC3421o.m15439d("立即充值");
        dialogC3421o.m15438e(new DialogC3421o.AbstractC3422a() { // from class: com.limit.cache.d.g
            @Override // com.basics.frame.widget.DialogC3421o.AbstractC3422a
            /* renamed from: a */
            public final void mo6620a() {
                C5484n.m8220o(abstractC7567a, dialogC3421o);
            }
        });
        return dialogC3421o;
    }
}
