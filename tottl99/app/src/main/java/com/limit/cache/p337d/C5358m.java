package com.limit.cache.p337d;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.CountDownTimer;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.basics.frame.bean.BaseEntity;
import com.basics.frame.widget.DialogC3324g;
import com.basics.frame.widget.DialogC3330k;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.adapter.C5302t;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.ObGameToken;
import com.limit.cache.bean.config.WinEntity;
import com.limit.cache.bean.config.WinNewEntity;
import com.limit.cache.dialog.VipPayTipsDialog;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5446d;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5504h;
import com.p486fq.p000x2d5a7ca1.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1463x;
import p393d.p394a.AbstractC6883g;
import p423f.C7118r;
import p423f.p426c0.C7095p;
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p439c.C7234l;
import p478me.bakumon.library.view.BulletinView;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.d.m */
/* loaded from: classes.dex */
public final class C5358m {

    /* renamed from: a */
    public static final C5358m f20746a = new C5358m();

    /* renamed from: com.limit.cache.d.m$a */
    /* loaded from: classes.dex */
    public static final class C5359a extends AbstractC5445c<ObGameToken> {

        /* renamed from: d */
        final /* synthetic */ Context f20747d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5359a(Context context) {
            super((Activity) context, true);
            this.f20747d = context;
            Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ObGameToken obGameToken) {
            boolean m30315m;
            String str = null;
            m30315m = C7095p.m30315m(SdkVersion.MINI_VERSION, obGameToken == null ? null : obGameToken.getLink_type(), true);
            if (m30315m) {
                C5352i.m23837o(this.f20747d, obGameToken == null ? null : obGameToken.getUrl());
            } else {
                C5352i.m23841s(this.f20747d, obGameToken == null ? null : obGameToken.getUrl());
            }
            C1463x c1463x = C1463x.f6874a;
            if (obGameToken != null) {
                str = obGameToken.getUrl();
            }
            c1463x.mo6791h("home_ob", str);
        }
    }

    /* renamed from: com.limit.cache.d.m$b */
    /* loaded from: classes.dex */
    public static final class CountDownTimerC5360b extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ CardView f20748a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5360b(CardView cardView, long j) {
            super(j, 1000L);
            this.f20748a = cardView;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            CardView cardView = this.f20748a;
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

    private C5358m() {
    }

    /* renamed from: b */
    private final void m23894b(Context context) {
        AbstractC6883g<BaseEntity<ObGameToken>> mo20983C0 = C5456i.m24297b().mo20983C0();
        Objects.requireNonNull(context, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        mo20983C0.mo24599k(C1459v.m7424f((RxAppCompatActivity) context)).mo24598d(new C5359a(context));
    }

    /* renamed from: c */
    private final void m23895c(List<? extends WinNewEntity> list, BulletinView bulletinView, int i) {
        Context context = null;
        if (C7234l.m30613a(String.valueOf(list.get(i).getUrl_type()), SdkVersion.MINI_VERSION)) {
            m23894b(bulletinView == null ? null : bulletinView.getContext());
        } else {
            C5352i.m23841s(bulletinView == null ? null : bulletinView.getContext(), list.get(i).getUrl());
        }
        C5446d c5446d = C5446d.f20950a;
        if (bulletinView != null) {
            context = bulletinView.getContext();
        }
        c5446d.mo21081d(context, list.get(i).getUrl());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:3:0x0007, B:7:0x0016, B:11:0x002b, B:15:0x004c, B:21:0x006a, B:28:0x00a4, B:31:0x00c3, B:34:0x00ab, B:37:0x00b2, B:38:0x009c, B:39:0x0080, B:42:0x0094, B:43:0x0087, B:46:0x008e, B:47:0x0071, B:48:0x0067, B:49:0x0054, B:52:0x005b, B:55:0x0035, B:58:0x003c, B:61:0x0043, B:64:0x001e, B:67:0x0025, B:71:0x00d6, B:73:0x0010), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:3:0x0007, B:7:0x0016, B:11:0x002b, B:15:0x004c, B:21:0x006a, B:28:0x00a4, B:31:0x00c3, B:34:0x00ab, B:37:0x00b2, B:38:0x009c, B:39:0x0080, B:42:0x0094, B:43:0x0087, B:46:0x008e, B:47:0x0071, B:48:0x0067, B:49:0x0054, B:52:0x005b, B:55:0x0035, B:58:0x003c, B:61:0x0043, B:64:0x001e, B:67:0x0025, B:71:0x00d6, B:73:0x0010), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m23901i(CardView cardView, final BulletinView bulletinView, String str) {
        WinEntity wintick;
        List<String> games;
        WinEntity wintick2;
        List<String> pages;
        boolean z;
        WinEntity wintick3;
        boolean z2;
        WinEntity wintick4;
        WinEntity wintick5;
        C7234l.m30617e(str, "page");
        try {
            ConfigEntity m23866f = C5354k.m23866f();
            Long l = null;
            if ((m23866f == null ? null : m23866f.getWintick()) != null) {
                ConfigEntity m23866f2 = C5354k.m23866f();
                if (m23866f2 != null && (wintick = m23866f2.getWintick()) != null) {
                    games = wintick.getGames();
                    if (games != null) {
                        ConfigEntity m23866f3 = C5354k.m23866f();
                        int i = 1;
                        if (m23866f3 != null && (wintick2 = m23866f3.getWintick()) != null && (pages = wintick2.getPages()) != null && pages.contains(str)) {
                            z = true;
                            if (z) {
                                ConfigEntity m23866f4 = C5354k.m23866f();
                                if (m23866f4 != null && (wintick3 = m23866f4.getWintick()) != null && wintick3.getStatus() == 1) {
                                    z2 = true;
                                    if (z2) {
                                        if (cardView != null) {
                                            cardView.setVisibility(0);
                                        }
                                        final List<WinNewEntity> m23874n = C5354k.m23874n();
                                        if (bulletinView != null) {
                                            bulletinView.setAdapter(new C5302t(bulletinView.getContext(), m23874n));
                                        }
                                        if (bulletinView != null) {
                                            ConfigEntity m23866f5 = C5354k.m23866f();
                                            if (m23866f5 != null && (wintick4 = m23866f5.getWintick()) != null) {
                                                i = wintick4.getInterval() * 60;
                                            }
                                            bulletinView.setFlipInterval(i * IjkMediaCodecInfo.RANK_MAX);
                                        }
                                        if (bulletinView != null) {
                                            bulletinView.setOnBulletinItemClickListener(new BulletinView.AbstractC7745a() { // from class: com.limit.cache.d.e
                                                @Override // p478me.bakumon.library.view.BulletinView.AbstractC7745a
                                                /* renamed from: a */
                                                public final void mo20827a(int i2) {
                                                    C5358m.m23902j(m23874n, bulletinView, i2);
                                                }
                                            });
                                        }
                                        ConfigEntity m23866f6 = C5354k.m23866f();
                                        if (m23866f6 != null && (wintick5 = m23866f6.getWintick()) != null) {
                                            l = Long.valueOf(wintick5.getTimes() * m23874n.size() * IjkMediaCodecInfo.RANK_MAX);
                                        }
                                        C7234l.m30615c(l);
                                        new CountDownTimerC5360b(cardView, l.longValue()).start();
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
    public static final void m23902j(List list, BulletinView bulletinView, int i) {
        C7234l.m30617e(list, "$list");
        f20746a.m23895c(list, bulletinView, i);
    }

    /* renamed from: k */
    public static final void m23903k(final Context context) {
        if (context == null || C5504h.m24441a()) {
            return;
        }
        DialogC3324g dialogC3324g = new DialogC3324g(context, "请先绑定手机号！");
        dialogC3324g.show();
        dialogC3324g.mo12558f("去绑定");
        dialogC3324g.mo12559g(new DialogC3324g.AbstractC3325a() { // from class: com.limit.cache.d.d
            @Override // com.basics.frame.widget.DialogC3324g.AbstractC3325a
            /* renamed from: a */
            public final void mo12564a() {
                C5358m.m23904l(context);
            }
        });
    }

    /* renamed from: l */
    public static final void m23904l(Context context) {
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        C5352i.m23835m((Activity) context, 0);
    }

    /* renamed from: m */
    public static final void m23905m(BaseViewHolder baseViewHolder, Context context, String str, int i, int i2) {
        int i3;
        int i4;
        int color;
        String m30623k;
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(context, "mContext");
        C7234l.m30617e(str, "price");
        ConfigEntity.VideoCornerMaker m23867g = C5354k.m23867g();
        if (m23867g != null) {
            i4 = m23867g.getMovie_show_free();
            i3 = m23867g.getMovie_show_type();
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
                    m30623k = C7234l.m30623k("¥", str);
                }
            } else if (i != 3) {
                baseViewHolder.setGone(R.id.tvType, false);
                return;
            } else {
                baseViewHolder.setGone(R.id.tvType, true);
                m30623k = "VIP";
            }
            baseViewHolder.setText(R.id.tvType, m30623k);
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
    public static final void m23906o(AbstractC7198a abstractC7198a, DialogC3330k dialogC3330k) {
        C7234l.m30617e(abstractC7198a, "$buyVipInterface");
        C7234l.m30617e(dialogC3330k, "$tipsDialog");
        abstractC7198a.mo21221b();
        dialogC3330k.dismiss();
    }

    /* renamed from: p */
    public static final void m23907p(String str) {
        C7234l.m30617e(str, "msg");
        C5352i.m23826d(str);
    }

    /* renamed from: q */
    public static final void m23908q(final Context context) {
        VipPayTipsDialog mo20925a;
        if (context == null || C5504h.m24441a()) {
            return;
        }
        if (ApplicationC5319b.f20658h.mo12209l()) {
            DialogC3324g dialogC3324g = new DialogC3324g(context, context.getString(R.string.view_time_tips));
            dialogC3324g.show();
            dialogC3324g.mo12558f(context.getString(R.string.login_register));
            dialogC3324g.mo12559g(new DialogC3324g.AbstractC3325a() { // from class: com.limit.cache.d.f
                @Override // com.basics.frame.widget.DialogC3324g.AbstractC3325a
                /* renamed from: a */
                public final void mo12564a() {
                    C5358m.m23910s(context);
                }
            });
        } else if (ApplicationC5319b.f20658h.mo12206i() || (mo20925a = VipPayTipsDialog.f20875a.mo20925a(context)) == null) {
        } else {
            mo20925a.show(((AppCompatActivity) context).mo3155c0(), "VipPayTipsDialog");
        }
    }

    /* renamed from: r */
    public static final void m23909r(final Context context, VipPayTipsDialog.AbstractC5402b abstractC5402b) {
        VipPayTipsDialog mo20926b;
        if (context == null || C5504h.m24441a()) {
            return;
        }
        if (ApplicationC5319b.f20658h.mo12209l()) {
            DialogC3324g dialogC3324g = new DialogC3324g(context, context.getString(R.string.view_time_tips));
            dialogC3324g.show();
            dialogC3324g.mo12558f(context.getString(R.string.login_register));
            dialogC3324g.mo12559g(new DialogC3324g.AbstractC3325a() { // from class: com.limit.cache.d.h
                @Override // com.basics.frame.widget.DialogC3324g.AbstractC3325a
                /* renamed from: a */
                public final void mo12564a() {
                    C5358m.m23911t(context);
                }
            });
        } else if (ApplicationC5319b.f20658h.mo12206i() || abstractC5402b == null || (mo20926b = VipPayTipsDialog.f20875a.mo20926b(context, abstractC5402b)) == null) {
        } else {
            mo20926b.show(((AppCompatActivity) context).mo3155c0(), "VipPayTipsDialog");
        }
    }

    /* renamed from: s */
    public static final void m23910s(Context context) {
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        C5352i.m23845w((Activity) context);
    }

    /* renamed from: t */
    public static final void m23911t(Context context) {
        Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
        C5352i.m23845w((Activity) context);
    }

    /* renamed from: a */
    public final long mo20836a(String str) {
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
    public final DialogC3330k mo20837n(Context context, String str, final AbstractC7198a<C7118r> abstractC7198a) {
        C7234l.m30617e(abstractC7198a, "buyVipInterface");
        C7234l.m30615c(context);
        final DialogC3330k dialogC3330k = new DialogC3330k(context, str);
        dialogC3330k.show();
        dialogC3330k.mo12575d("立即充值");
        dialogC3330k.mo12576e(new DialogC3330k.AbstractC3331a() { // from class: com.limit.cache.d.g
            @Override // com.basics.frame.widget.DialogC3330k.AbstractC3331a
            /* renamed from: a */
            public final void mo12578a() {
                C5358m.m23906o(abstractC7198a, dialogC3330k);
            }
        });
        return dialogC3330k;
    }
}
