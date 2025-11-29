package d.e.d;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.duoduo.dj.App;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.w0.l;
import com.qq.e.ads.nativ.widget.NativeAdContainer;
import com.shoujiduoduo.dj.R;
import d.e.a.a.c;
import d.e.b.f.u;
import d.e.b.f.z;
import d.e.b.g.q;
import d.e.d.m;
import g.s;
import i.b.a.o;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* compiled from: HomeFragment.java */
/* loaded from: classes.dex */
public class q extends d.e.d.h1.d {
    private static final String j1 = "NEXT_AD_TIME";
    TextView T0;
    ImageView U0;
    Timer V0;
    TimerTask W0;
    View X0;
    ImageView Y0;
    ImageView Z0;
    ImageView a1;
    RelativeLayout b1;
    NativeAdContainer c1;
    RelativeLayout d1;
    View e1;
    View f1;
    Timer g1;
    boolean h1;
    int i1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HomeFragment.java */
    /* loaded from: classes.dex */
    public class a extends TimerTask {

        /* compiled from: HomeFragment.java */
        /* renamed from: d.e.d.q$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0250a implements Runnable {
            RunnableC0250a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                q qVar = q.this;
                qVar.i1--;
                int i2 = qVar.i1;
                if (i2 <= 0) {
                    qVar.V0.cancel();
                    if (d.e.b.g.a.L().i0 == 0) {
                        q.this.U0.setImageResource(R.drawable.icon_video_ad);
                    } else {
                        q.this.U0.setImageResource(R.drawable.icon_video_ad_coin);
                    }
                    q.this.T0.setVisibility(8);
                    return;
                }
                qVar.T0.setText(qVar.a(i2));
            }
        }

        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            q.this.T0.post(new RunnableC0250a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HomeFragment.java */
    /* loaded from: classes.dex */
    public class c implements m.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.video.a f9015a;

        c(com.duoduo.ui.video.a aVar) {
            this.f9015a = aVar;
        }

        @Override // d.e.d.m.c
        public void a(List<n0> list) {
            if (!list.equals(((d.e.d.h1.d) q.this).z0)) {
                q.this.a(list);
            }
        }

        @Override // d.e.d.m.c
        public void onCancel() {
            this.f9015a.x0();
        }
    }

    /* compiled from: HomeFragment.java */
    /* loaded from: classes.dex */
    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q.this.K0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HomeFragment.java */
    /* loaded from: classes.dex */
    public class e extends TimerTask {

        /* compiled from: HomeFragment.java */
        /* loaded from: classes.dex */
        class a extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ com.duoduo.data.model.y.f f9019e;

            a(com.duoduo.data.model.y.f fVar) {
                this.f9019e = fVar;
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                q.this.a(this.f9019e);
            }
        }

        e() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (q.this.e1.getVisibility() == 8 || q.this.b() == null) {
                q.this.g1.cancel();
                return;
            }
            d.e.a.a.c.b().a(0, new a(d.e.b.g.a.L().f()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HomeFragment.java */
    /* loaded from: classes.dex */
    public class f implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.y.f f9021a;

        f(com.duoduo.data.model.y.f fVar) {
            this.f9021a = fVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f9021a.c(q.this.b1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HomeFragment.java */
    /* loaded from: classes.dex */
    public class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (q.this.T0.getVisibility() != 0) {
                q.this.L0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HomeFragment.java */
    /* loaded from: classes.dex */
    public class h implements Runnable {

        /* compiled from: HomeFragment.java */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* compiled from: HomeFragment.java */
            /* renamed from: d.e.d.q$h$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class RunnableC0251a implements Runnable {
                RunnableC0251a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    q.this.I0();
                }
            }

            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.e.b.g.q.k().f8059c == null) {
                    q.this.a(new RunnableC0251a());
                } else {
                    q.this.J0();
                }
            }
        }

        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String G0 = q.this.G0();
            int a2 = f0.a(G0, 0) + 1;
            f0.b(G0, a2);
            f0.b(q.j1, (System.currentTimeMillis() / 1000) + d.e.b.g.a.L().R);
            if (a2 < d.e.b.g.a.L().T) {
                q.this.N0();
            } else {
                q.this.X0.findViewById(R.id.video_ad_layout).setVisibility(8);
            }
            q.this.U0.post(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HomeFragment.java */
    /* loaded from: classes.dex */
    public class i implements q.g {
        i() {
        }

        @Override // d.e.b.g.q.g
        public void a() {
            q.this.J0();
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.a(f.c.j.a.ERRMSG_ANDROID_SYS_LOGIN_FAIL);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HomeFragment.java */
    /* loaded from: classes.dex */
    public class j implements DialogInterface.OnClickListener {
        j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HomeFragment.java */
    /* loaded from: classes.dex */
    public class k implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f9029a;

        k(Runnable runnable) {
            this.f9029a = runnable;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            Runnable runnable = this.f9029a;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public q() {
        this.z0 = d.e.b.g.i.b().a();
        this.y0 = com.duoduo.util.g.APP_NAME;
        this.v0 = false;
        this.w0 = true;
        this.N0 = 5;
    }

    private void F0() {
        if (!d.e.b.g.a.L().p()) {
            d.e.b.g.a.L().a();
            this.e1.setVisibility(8);
        }
        if (!d.e.b.g.a.L().r()) {
            this.X0.findViewById(R.id.video_ad_layout).setVisibility(8);
            Timer timer = this.V0;
            if (timer != null) {
                timer.cancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String G0() {
        String format = SimpleDateFormat.getDateInstance(2, Locale.CHINA).format(new Date(System.currentTimeMillis()));
        return "watchAdCnt_" + format;
    }

    private void H0() {
        int a2 = f0.a(G0(), 0);
        if (!d.e.b.g.a.L().r() || a2 >= d.e.b.g.a.L().T) {
            this.X0.findViewById(R.id.video_ad_layout).setVisibility(8);
        } else if (this.X0.findViewById(R.id.video_ad_layout).getVisibility() != 0) {
            f(this.X0);
            N0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I0() {
        d.e.b.g.q.k().a((Activity) b(), (q.g) new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0() {
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("User", d.e.b.g.q.k().f8059c.f3720d);
            jSONObject.put("OpenId", d.e.b.g.q.k().f8059c.f3718b);
            jSONObject.put("UserId", d.e.b.g.q.k().f8059c.f3717a);
            jSONObject.put("Info", "看视频得现金");
            jSONObject.put("Coin", d.e.b.g.a.L().S);
            jSONObject.put("DeviceId", com.duoduo.util.h.a());
            jSONObject.put("Type", 1);
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "video_money");
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.t(), aVar, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K0() {
        com.duoduo.ui.video.a aVar = new com.duoduo.ui.video.a();
        m mVar = new m();
        mVar.a(new c(aVar));
        aVar.a(n(), q.class.getSimpleName(), mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0() {
        d.e.b.g.a.L().a((Activity) b(), "Coin", (Runnable) new h());
        o0.b("2", "Coin", "WatchAd");
        o0.a("2", "Coin", "Open");
    }

    private void M0() {
        Timer timer = this.g1;
        if (timer != null) {
            timer.cancel();
        }
        this.g1 = new Timer();
        this.g1.schedule(new e(), 0L, d.e.b.g.a.L().g0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N0() {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        this.i1 = (int) (f0.a(j1, currentTimeMillis) - currentTimeMillis);
        if (this.i1 > 0) {
            this.T0.setVisibility(0);
            this.U0.setImageResource(R.drawable.icon_next_video_ad);
            Timer timer = this.V0;
            if (timer != null) {
                timer.cancel();
            }
            this.V0 = new Timer();
            this.W0 = new a();
            this.V0.schedule(this.W0, 1000L, 1000L);
        }
    }

    @Override // d.e.d.h1.d
    protected void A0() {
        this.F0.setVisibility(0);
        this.F0.setImageResource(R.drawable.search_selector);
    }

    @Override // d.e.d.h1.d
    protected void B0() {
        this.G0.setVisibility(0);
        this.G0.setImageResource(R.drawable.skin_selector);
    }

    @Override // d.e.d.h1.d
    protected void D0() {
        o.r(b());
    }

    @Override // d.e.d.h1.d
    protected void E0() {
        k0.a(b()).b(b().a());
    }

    public void c0() {
        q.super.c0();
        Timer timer = this.V0;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = this.g1;
        if (timer2 != null) {
            timer2.cancel();
        }
    }

    public void e0() {
        q.super.e0();
        o0.b("HomeFragment");
    }

    public void f0() {
        q.super.f0();
        o0.c("HomeFragment");
    }

    public void g0() {
        q.super.g0();
        i.b.a.c.e().e(this);
        if (d.e.b.g.a.L().p() && d.e.b.g.a.L().c()) {
            M0();
        }
        F0();
    }

    public void h0() {
        q.super.h0();
        this.h1 = false;
        i.b.a.c.e().g(this);
        Timer timer = this.g1;
        if (timer != null) {
            timer.cancel();
        }
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventAdLoaded(d.e.b.f.a aVar) {
        if (aVar.f7815a == 3 && !this.h1 && d.e.b.g.a.L().c()) {
            M0();
        }
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventBannerShowed(d.e.b.f.c cVar) {
        if (!this.h1) {
            M0();
        }
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventThemeChange(u uVar) {
        this.K0.b();
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventVivoRewardAdLoaded(z zVar) {
        H0();
    }

    private void f(View view) {
        View findViewById = view.findViewById(R.id.video_ad_layout);
        findViewById.setVisibility(0);
        this.T0 = (TextView) view.findViewById(R.id.tv_ad_video);
        this.U0 = (ImageView) view.findViewById(R.id.iv_ad_video);
        if (d.e.b.g.a.L().i0 == 0) {
            this.U0.setImageResource(R.drawable.icon_video_ad);
        } else {
            this.U0.setImageResource(R.drawable.icon_video_ad_coin);
        }
        findViewById.setOnClickListener(new g());
    }

    @Override // d.e.d.h1.d
    public void c(Bundle bundle) {
        super.c(bundle);
        this.e0 = 1;
    }

    @Override // d.e.d.h1.d
    protected void e(View view) {
        this.X0 = view;
        this.d1 = (RelativeLayout) view.findViewById(R.id.ad_content);
        this.a1 = (ImageView) view.findViewById(R.id.iv_ad_src);
        this.Y0 = (ImageView) view.findViewById(R.id.iv_ad_feed_on_banner);
        this.Z0 = (ImageView) view.findViewById(R.id.iv_gdt_feed_on_banner);
        this.b1 = (RelativeLayout) view.findViewById(R.id.layout_feed_on_banner);
        this.c1 = view.findViewById(R.id.layout_gdt_feed_on_banner);
        this.e1 = view.findViewById(R.id.layout_ad);
        this.f1 = view.findViewById(R.id.btn_close_ad);
        d.e.b.g.a.L().a((Activity) b(), this.d1, this.f1, this.e1);
        if (!"Vivo".equals(com.duoduo.util.b.UMENG_CHANNEL)) {
            H0();
        }
        view.findViewById(R.id.iv_edit_item).setOnClickListener(new d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HomeFragment.java */
    /* loaded from: classes.dex */
    public class b implements com.duoduo.util.w0.o {
        b() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            n0.b(n0.e.Error, String.format(k0.b((int) R.string.add_coin_fail_tips), iOException.getMessage()));
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!k0.e(e2)) {
                l a2 = l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    n0.b(n0.e.Success, a2.f5080b);
                } else if (i3 == 0) {
                    n0.c(k0.b((int) R.string.add_coin_fail) + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, (int) R.string.add_coin_fail);
                }
            } else {
                n0.c(App.d().getString(R.string.unknown_err) + str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.duoduo.data.model.y.f fVar) {
        if (fVar != null && this.e1.getVisibility() != 8 && b() != null) {
            this.h1 = true;
            int d2 = d.e.b.g.a.L().d();
            if (d2 == 1) {
                this.a1.setVisibility(8);
                this.c1.setVisibility(0);
                this.b1.setVisibility(8);
                ViewGroup.LayoutParams layoutParams = this.Z0.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f1.getLayoutParams();
                layoutParams.height = com.duoduo.util.j.a(50.0f, b());
                layoutParams2.setMargins(0, com.duoduo.util.j.a(10.0f, b()), 0, 0);
                this.f1.setLayoutParams(layoutParams2);
                layoutParams.width = com.duoduo.util.h.WIDTH / 4;
                this.Z0.setLayoutParams(layoutParams);
                com.duoduo.util.u0.b.a(fVar.b(), this.Z0);
                fVar.b(i(), this.c1, this.Z0);
                return;
            }
            this.a1.setVisibility(0);
            this.c1.setVisibility(8);
            this.b1.setVisibility(0);
            ViewGroup.LayoutParams layoutParams3 = this.Y0.getLayoutParams();
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f1.getLayoutParams();
            if (d2 == 0) {
                layoutParams3.height = com.duoduo.util.j.a(54.0f, b());
                layoutParams4.setMargins(0, com.duoduo.util.j.a(6.0f, b()), 0, 0);
            } else {
                layoutParams3.height = com.duoduo.util.j.a(60.0f, b());
                layoutParams4.setMargins(0, 0, 0, 0);
            }
            this.f1.setLayoutParams(layoutParams4);
            layoutParams3.width = com.duoduo.util.h.WIDTH / 4;
            this.Y0.setLayoutParams(layoutParams3);
            com.duoduo.util.u0.b.a(fVar.b(), this.Y0);
            this.b1.setOnClickListener(new f(fVar));
            fVar.d(this.b1);
            fVar.a(this.a1);
        }
    }

    public void a(boolean z) {
        q.super.a(z);
        if (!z) {
            H0();
            F0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Runnable runnable) {
        if (b() != null) {
            new AlertDialog.Builder(b()).setTitle("观看完成").setMessage("登录后即可领取金币").setPositiveButton("去登录", new k(runnable)).setNegativeButton("放弃", new j()).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(long j2) {
        String str;
        String str2;
        String str3;
        long j3 = j2 / 3600;
        long j4 = j2 % 3600;
        long j5 = j4 / 60;
        long j6 = j4 % 60;
        if (j3 < 10) {
            str = "0" + j3;
        } else {
            str = "" + j3;
        }
        if (j5 < 10) {
            str2 = "0" + j5;
        } else {
            str2 = "" + j5;
        }
        if (j6 < 10) {
            str3 = "0" + j6;
        } else {
            str3 = "" + j6;
        }
        return str + ":" + str2 + ":" + str3;
    }
}
