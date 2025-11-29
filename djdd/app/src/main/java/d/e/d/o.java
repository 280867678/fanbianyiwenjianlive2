package d.e.d;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.o;
import android.support.v4.app.t;
import android.webkit.WebView;
import com.ali.auth.third.core.model.Constants;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.p;
import com.duoduo.data.model.q;
import com.duoduo.data.model.r;
import com.duoduo.data.model.s;
import com.duoduo.data.model.v;
import com.duoduo.dj.CreditActivity;
import com.duoduo.dj.RootActivity;
import com.duoduo.ui.video.l;
import com.duoduo.ui.video.n;
import com.duoduo.ui.video.u;
import com.duoduo.ui.video.w;
import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.d0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;
import d.e.a.a.c;
import d.e.b.g.q;
import d.e.d.y0.j;
import d.e.d.y0.k;
import d.e.d.y0.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: FragmentNavigation.java */
/* loaded from: classes.dex */
public class o {

    /* compiled from: FragmentNavigation.java */
    /* loaded from: classes.dex */
    static class a implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FragmentActivity f8972a;

        a(FragmentActivity fragmentActivity) {
            this.f8972a = fragmentActivity;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            o.b(this.f8972a, (Fragment) new d.e.d.y0.f());
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* compiled from: FragmentNavigation.java */
    /* loaded from: classes.dex */
    static class b implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v f8973a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FragmentActivity f8974b;

        b(v vVar, FragmentActivity fragmentActivity) {
            this.f8973a = vVar;
            this.f8974b = fragmentActivity;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            if (q.k().c() != this.f8973a.f3717a) {
                com.duoduo.data.model.q qVar = new com.duoduo.data.model.q(null);
                v vVar = this.f8973a;
                if (vVar != null) {
                    q.b bVar = q.b.MessageList;
                    q.c cVar = q.c.Chat;
                    qVar = new com.duoduo.data.model.q(bVar, cVar, cVar, vVar.f3717a, vVar.f3720d);
                }
                o.b(this.f8974b, (Fragment) d.e.d.y0.c.a(qVar, this.f8973a));
                return;
            }
            n0.a(k0.b((int) R.string.ui_can_not_send_oneself));
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* compiled from: FragmentNavigation.java */
    /* loaded from: classes.dex */
    static class c implements d0.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FragmentActivity f8975a;

        c(FragmentActivity fragmentActivity) {
            this.f8975a = fragmentActivity;
        }

        @Override // com.duoduo.util.d0.g
        public void a(List<String> list) {
        }

        @Override // com.duoduo.util.d0.g
        public void a(List<String> list, boolean z) {
            try {
                o.b(this.f8975a, (Fragment) new d.e.d.y0.a());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* compiled from: FragmentNavigation.java */
    /* loaded from: classes.dex */
    static class d implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FragmentActivity f8976a;

        d(FragmentActivity fragmentActivity) {
            this.f8976a = fragmentActivity;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            o.b(this.f8976a, (Fragment) new l());
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* compiled from: FragmentNavigation.java */
    /* loaded from: classes.dex */
    static class e implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f8977a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FragmentActivity f8978b;

        e(r rVar, FragmentActivity fragmentActivity) {
            this.f8977a = rVar;
            this.f8978b = fragmentActivity;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            d.e.d.x0.c cVar = new d.e.d.x0.c();
            r rVar = this.f8977a;
            cVar.f9228a = rVar.f3687a;
            cVar.f9229b = rVar.f3688b;
            cVar.f9230c = rVar.f3695i;
            d.e.b.a.Project = cVar;
            com.duoduo.util.q.a(rVar.i(), cVar.d(), (com.duoduo.util.w0.b) null);
            o.b(this.f8978b, (Fragment) new d.e.d.x0.b());
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentNavigation.java */
    /* loaded from: classes.dex */
    public static class f implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8979a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f8980b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f8981c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ FragmentActivity f8982d;

        /* compiled from: FragmentNavigation.java */
        /* loaded from: classes.dex */
        class a extends c.d {
            a() {
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                String b2 = k0.b((int) R.string.ui_buy_vip);
                if (f.this.f8979a == 1) {
                    b2 = k0.b((int) R.string.ui_recharge);
                }
                f fVar = f.this;
                o.b(f.this.f8982d, (Fragment) d.e.d.i1.a.a(b2, fVar.f8980b, fVar.f8979a, fVar.f8981c));
            }
        }

        f(int i2, String str, int i3, FragmentActivity fragmentActivity) {
            this.f8979a = i2;
            this.f8980b = str;
            this.f8981c = i3;
            this.f8982d = fragmentActivity;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            d.e.a.a.c.b().a(500, new a());
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentNavigation.java */
    /* loaded from: classes.dex */
    public static class h implements com.duoduo.util.w0.o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FragmentActivity f8985a;

        h(FragmentActivity fragmentActivity) {
            this.f8985a = fragmentActivity;
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            n0.a(k0.b((int) R.string.ui_load_fail));
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            o.d(this.f8985a, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentNavigation.java */
    /* loaded from: classes.dex */
    public static class i implements CreditActivity.h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FragmentActivity f8986a;

        i(FragmentActivity fragmentActivity) {
            this.f8986a = fragmentActivity;
        }

        @Override // com.duoduo.dj.CreditActivity.h
        public void onCopyCode(WebView webView, String str) {
            new AlertDialog.Builder(webView.getContext()).setTitle(k0.b((int) R.string.ui_copy_code)).setMessage(String.format(k0.b((int) R.string.ui_copied), str)).setPositiveButton(k0.b((int) R.string.ui_yes), (DialogInterface.OnClickListener) null).setNegativeButton(k0.b((int) R.string.ui_no), (DialogInterface.OnClickListener) null).show();
        }

        @Override // com.duoduo.dj.CreditActivity.h
        public void onLocalRefresh(WebView webView, String str) {
        }

        @Override // com.duoduo.dj.CreditActivity.h
        public void onLoginClick(Activity activity, WebView webView, String str) {
            o0.d("Duiba", "Login");
            d.e.b.g.q.k().b(activity, new a(str));
        }

        @Override // com.duoduo.dj.CreditActivity.h
        public void onShareClick(WebView webView, String str, String str2, String str3, String str4) {
            o0.d("Duiba", "Share");
            d.e.d.d1.b.a(CreditActivity.instance, str, str3, str2);
        }

        /* compiled from: FragmentNavigation.java */
        /* loaded from: classes.dex */
        class a implements q.g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f8987a;

            a(String str) {
                this.f8987a = str;
            }

            @Override // d.e.b.g.q.g
            public void a() {
                n0.a(k0.b((int) R.string.ui_login_success));
                o.b(i.this.f8986a, this.f8987a);
            }

            @Override // d.e.b.g.q.g
            public void a(String str) {
                n0.b(n0.e.Error, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void A(FragmentActivity fragmentActivity) {
        q.b bVar = q.b.SelLocalSong;
        q.c cVar = q.c.Local;
        b(fragmentActivity, (Fragment) d.e.d.g1.g.a(new com.duoduo.data.model.q(bVar, cVar, cVar, 2, "本地")));
    }

    public static void B(FragmentActivity fragmentActivity) {
        b(fragmentActivity, (Fragment) new j());
    }

    public static void C(FragmentActivity fragmentActivity) {
        d.e.b.g.q.k().a((Activity) fragmentActivity, (q.g) new d(fragmentActivity));
    }

    public static void D(FragmentActivity fragmentActivity) {
        b(fragmentActivity, (Fragment) m.I0());
    }

    public static void b(FragmentActivity fragmentActivity, com.duoduo.data.model.q qVar, s sVar) {
        b(fragmentActivity, (Fragment) d.e.d.e1.j.a(qVar, sVar));
    }

    public static void c(FragmentActivity fragmentActivity, v vVar) {
        b(fragmentActivity, (Fragment) d.e.d.g1.d.a(new com.duoduo.data.model.q(q.b.CommentList, q.c.User, q.c.CommentList, vVar.f3717a, vVar.f3720d)));
    }

    public static void d(FragmentActivity fragmentActivity, v vVar) {
        d.e.b.a.UserMap.put(vVar.f3717a, vVar);
        q.b bVar = q.b.User;
        q.c cVar = q.c.User;
        try {
            b(fragmentActivity, (Fragment) n.a(new com.duoduo.data.model.q(bVar, cVar, cVar, vVar.f3717a, vVar.f3720d)));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void e(FragmentActivity fragmentActivity) {
        b(fragmentActivity, (Fragment) new d.e.d.x0.a());
    }

    public static void f(FragmentActivity fragmentActivity) {
        b(fragmentActivity, (Fragment) new com.duoduo.ui.widgets.q());
    }

    public static void g(FragmentActivity fragmentActivity) {
        b(fragmentActivity, (Fragment) new d.e.d.a1.b());
    }

    public static void h(FragmentActivity fragmentActivity) {
        try {
            b(fragmentActivity, (Fragment) new k());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void i(FragmentActivity fragmentActivity) {
        HashMap hashMap = new HashMap();
        hashMap.put("相机", "认证功能需要拍摄身份证照片");
        d0.a(fragmentActivity, true, new c(fragmentActivity), hashMap, com.yanzhenjie.permission.n.e.CAMERA);
    }

    public static void j(FragmentActivity fragmentActivity) {
        try {
            b(fragmentActivity, (Fragment) new d.e.d.w0.a());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void k(FragmentActivity fragmentActivity) {
        b(fragmentActivity, (Fragment) new d.e.d.i());
    }

    public static void l(FragmentActivity fragmentActivity) {
        b(fragmentActivity, (Fragment) new d.e.d.g1.k());
    }

    public static void m(FragmentActivity fragmentActivity) {
        b(fragmentActivity, (Fragment) d.e.d.f1.e.K0());
    }

    public static void n(FragmentActivity fragmentActivity) {
        b(fragmentActivity, (Fragment) new d.e.d.c1.a());
    }

    public static void o(FragmentActivity fragmentActivity) {
        d.e.b.g.q.k().a((Activity) fragmentActivity, (q.g) new a(fragmentActivity));
    }

    public static void p(FragmentActivity fragmentActivity) {
        try {
            b(fragmentActivity, (Fragment) new d.e.d.y0.g());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void q(FragmentActivity fragmentActivity) {
        z zVar = new z();
        t a2 = fragmentActivity.getSupportFragmentManager().a();
        a2.a((int) R.anim.fragment_slide_in_from_bottom, (int) R.anim.fragment_slide_out_to_bottom, (int) R.anim.fragment_slide_in_from_bottom, (int) R.anim.fragment_slide_out_to_bottom);
        a2.b((int) R.id.main_layout, zVar);
        a2.a((String) null);
        a2.f();
    }

    public static void r(FragmentActivity fragmentActivity) {
        e(fragmentActivity, "");
    }

    public static void s(FragmentActivity fragmentActivity) {
        b(fragmentActivity, (Fragment) new d.e.d.g1.l());
    }

    public static void t(FragmentActivity fragmentActivity) {
        b(fragmentActivity, (Fragment) new f0());
    }

    public static void u(FragmentActivity fragmentActivity) {
        b(fragmentActivity, (Fragment) h0.F0());
    }

    public static void v(FragmentActivity fragmentActivity) {
        try {
            b(fragmentActivity, (Fragment) new d.e.d.y0.i());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void w(FragmentActivity fragmentActivity) {
        b(fragmentActivity, (Fragment) new d.e.d.c1.b());
    }

    public static void x(FragmentActivity fragmentActivity) {
        b(fragmentActivity, (Fragment) new d.e.d.x0.d());
    }

    public static void y(FragmentActivity fragmentActivity) {
        b(fragmentActivity, (Fragment) new d.e.d.g1.n());
    }

    public static void z(FragmentActivity fragmentActivity) {
        b(fragmentActivity, (Fragment) new com.duoduo.ui.video.m());
    }

    public static void b(FragmentActivity fragmentActivity, s sVar) {
        b(fragmentActivity, (Fragment) d.e.d.e1.m.a(sVar));
    }

    public static void e(FragmentActivity fragmentActivity, String str) {
        d.e.d.b1.b bVar = new d.e.d.b1.b();
        bVar.d(str);
        c(fragmentActivity, (Fragment) bVar);
    }

    public static void a(FragmentActivity fragmentActivity, s sVar, ArrayList<r> arrayList) {
        b(fragmentActivity, (Fragment) d.e.d.e1.b.a(sVar, arrayList));
    }

    public static void c(FragmentActivity fragmentActivity, int i2, String str) {
        b(fragmentActivity, (Fragment) c0.a(new com.duoduo.data.model.q(q.b.SongList, q.c.Rank, q.c.Songlist, i2, str)));
    }

    /* compiled from: FragmentNavigation.java */
    /* loaded from: classes.dex */
    static class g implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FragmentActivity f8984a;

        g(FragmentActivity fragmentActivity) {
            this.f8984a = fragmentActivity;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            if (d.e.b.g.q.k().f8059c.f3725i < 5) {
                n0.a(com.duoduo.util.g.TIP_NO_UPLOAD_ACCESS);
            } else if (d.e.b.g.q.k().f8059c.f3726j < 1) {
                n0.a(com.duoduo.util.g.TIP_HAS_NO_UPLOAD_LEFT);
            } else {
                o.A(this.f8984a);
            }
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            n0.b(n0.e.Error, str);
        }
    }

    public static void b(FragmentActivity fragmentActivity, v vVar) {
        a(fragmentActivity, vVar, false);
    }

    public static void a(FragmentActivity fragmentActivity, s sVar) {
        b(fragmentActivity, (Fragment) d.e.d.e1.d.a(sVar));
    }

    public static void b(FragmentActivity fragmentActivity, r rVar) {
        a(fragmentActivity, rVar, "");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(FragmentActivity fragmentActivity) {
        String b2 = k0.b((int) R.string.ui_fung_wan_list);
        q.b bVar = q.b.FansList;
        q.c cVar = q.c.HotUser;
        String b3 = k0.b((int) R.string.ui_lyrics_list);
        q.b bVar2 = q.b.FansList;
        q.c cVar2 = q.c.LyricUser;
        String b4 = k0.b((int) R.string.ui_gift_list);
        q.b bVar3 = q.b.Gift;
        q.c cVar3 = q.c.GiftBang;
        String b5 = k0.b((int) R.string.ui_rich_list);
        q.b bVar4 = q.b.Gift;
        q.c cVar4 = q.c.UserFond;
        b(fragmentActivity, (Fragment) d.e.d.g1.s.b(k0.b((int) R.string.ui_vip_list), new n0[]{new n0(b2, new com.duoduo.data.model.q(bVar, cVar, cVar, 0, "")), new n0(b3, new com.duoduo.data.model.q(bVar2, cVar2, cVar2, 0, "")), new n0(b4, new com.duoduo.data.model.q(bVar3, cVar3, cVar3, 0, "")), new n0(b5, new com.duoduo.data.model.q(bVar4, cVar4, cVar4, 0, ""))}, 0));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(FragmentActivity fragmentActivity, int i2, String str) {
        q.b bVar = q.b.SongList;
        q.c cVar = q.c.Rank;
        b(fragmentActivity, (Fragment) c0.a(new com.duoduo.data.model.q(bVar, cVar, cVar, i2, str)));
    }

    public static void c(FragmentActivity fragmentActivity, String str) {
        a(fragmentActivity, str, 0);
    }

    public static void a(FragmentActivity fragmentActivity, com.duoduo.data.model.q qVar, s sVar) {
        b(fragmentActivity, (Fragment) d.e.d.e1.i.a(qVar, sVar));
    }

    private static void c(FragmentActivity fragmentActivity, Fragment fragment) {
        t a2 = fragmentActivity.getSupportFragmentManager().a();
        a2.a((int) R.id.main_layout, fragment);
        a2.a((String) null);
        a2.f();
    }

    public static void a(FragmentActivity fragmentActivity, int i2, String str) {
        c(fragmentActivity, (Fragment) d.e.d.b.a(new com.duoduo.data.model.q(null, null, null, i2, str)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(FragmentActivity fragmentActivity, com.duoduo.data.model.c cVar) {
        b(fragmentActivity, (Fragment) d.e.d.z0.d.a(new com.duoduo.data.model.q(q.b.MVList, q.c.MVCategory, q.c.Hottest, cVar.f3605a, cVar.f3606b)));
    }

    public static void c(FragmentActivity fragmentActivity) {
        if (!NetworkStateUtil.l()) {
            n0.a(com.duoduo.util.g.TIP_SEARCH_NONETWORK);
        } else {
            d.e.b.g.q.k().a((Activity) fragmentActivity, (q.g) new g(fragmentActivity));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(FragmentActivity fragmentActivity, String str) {
        CreditActivity creditActivity = CreditActivity.instance;
        if (creditActivity != null) {
            creditActivity.a(str);
            return;
        }
        Intent intent = new Intent();
        intent.setClass(fragmentActivity, CreditActivity.class);
        intent.putExtra("navColor", "#ff0000");
        intent.putExtra("titleColor", "#ffffff");
        intent.putExtra(Constants.URL, str);
        fragmentActivity.startActivity(intent);
        CreditActivity.creditsListener = new i(fragmentActivity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(FragmentActivity fragmentActivity, com.duoduo.data.model.c cVar) {
        b(fragmentActivity, (Fragment) d.e.d.e.b(cVar.f3606b, new n0[]{new n0(k0.b((int) R.string.ui_new), new com.duoduo.data.model.q(q.b.SongList, q.c.Category, q.c.Latest, cVar.f3605a, cVar.f3606b)), new n0(k0.b((int) R.string.ui_surge), new com.duoduo.data.model.q(q.b.SongList, q.c.Category, q.c.Soarest, cVar.f3605a, cVar.f3606b)), new n0(k0.b((int) R.string.ui_hot), new com.duoduo.data.model.q(q.b.SongList, q.c.Category, q.c.Hottest, cVar.f3605a, cVar.f3606b))}, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(FragmentActivity fragmentActivity, Fragment fragment) {
        c(fragmentActivity, fragment);
    }

    public static boolean b(FragmentActivity fragmentActivity) {
        return a(fragmentActivity, false);
    }

    public static void b(FragmentActivity fragmentActivity, String str) {
        String str2 = d.e.b.a.g() + "/duiba/duibaapi.php?act=login&uid=" + (d.e.b.g.q.k().f8059c != null ? d.e.b.g.q.k().f8059c.f3717a : 0);
        if (!k0.e(str)) {
            str2 = str2 + "&redirect=" + str;
        }
        com.duoduo.util.q.a(str2, new h(fragmentActivity));
    }

    public static void a(FragmentActivity fragmentActivity, com.duoduo.data.model.d dVar) {
        b(fragmentActivity, (Fragment) d.e.d.g1.b.a(dVar));
    }

    public static void a(FragmentActivity fragmentActivity, v vVar) {
        d.e.b.g.q.k().a((Activity) fragmentActivity, (q.g) new b(vVar, fragmentActivity));
    }

    public static void a(FragmentActivity fragmentActivity, v vVar, boolean z) {
        if (vVar != null) {
            d.e.b.a.UserMap.put(vVar.f3717a, vVar);
            q.b bVar = q.b.User;
            q.c cVar = q.c.User;
            try {
                b(fragmentActivity, (Fragment) p0.a(new com.duoduo.data.model.q(bVar, cVar, cVar, vVar.f3717a, vVar.f3720d), z ? 1 : 0));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void a(FragmentActivity fragmentActivity, q.c cVar, r rVar, String str) {
        int i2;
        if (rVar != null && (i2 = rVar.f3687a) >= 0) {
            d.e.b.a.IntMap.put(i2, rVar);
            q.b bVar = q.b.SongDetail;
            q.c cVar2 = q.c.SongDetail;
            com.duoduo.data.model.q qVar = new com.duoduo.data.model.q(bVar, cVar2, cVar2, rVar.f3687a, rVar.f3688b);
            if (cVar != null) {
                qVar.f3680d = cVar;
            }
            b(fragmentActivity, (Fragment) d.e.d.g1.j.b(qVar, str));
        }
    }

    public static void a(FragmentActivity fragmentActivity, r rVar, String str) {
        a(fragmentActivity, (q.c) null, rVar, str);
    }

    public static void a(FragmentActivity fragmentActivity, ArrayList<Video> arrayList, Video video, com.duoduo.data.model.q qVar, int i2) {
        a(fragmentActivity, arrayList, video, qVar, i2, "");
    }

    public static void a(FragmentActivity fragmentActivity, ArrayList<Video> arrayList, Video video, com.duoduo.data.model.q qVar, int i2, String str) {
        b(fragmentActivity, (Fragment) w.a(arrayList, video, qVar, i2, str));
    }

    public static void a(FragmentActivity fragmentActivity, Video video) {
        if (video != null) {
            d.e.b.a.StrMap.put(Integer.valueOf(video.f3577a), video);
            q.b bVar = q.b.VideoDetail;
            q.c cVar = q.c.VideoDetail;
            b(fragmentActivity, (Fragment) u.a(new com.duoduo.data.model.q(bVar, cVar, cVar, video.f3577a, video.f3578b)));
        }
    }

    public static void a(FragmentActivity fragmentActivity, v vVar, int i2) {
        com.duoduo.data.model.q qVar;
        q.b bVar = q.b.FansList;
        q.c cVar = q.c.Fans;
        com.duoduo.data.model.q qVar2 = new com.duoduo.data.model.q(bVar, cVar, cVar, 0, "");
        if (vVar != null) {
            q.b bVar2 = q.b.FansList;
            q.c cVar2 = q.c.Fans;
            qVar = new com.duoduo.data.model.q(bVar2, cVar2, cVar2, vVar.f3717a, vVar.f3720d);
        } else {
            qVar = qVar2;
        }
        if (i2 == 1) {
            q.c cVar3 = q.c.Follower;
            qVar.f3678b = cVar3;
            qVar.f3679c = cVar3;
        } else if (i2 == 2) {
            q.c cVar4 = q.c.HotUser;
            qVar.f3678b = cVar4;
            qVar.f3679c = cVar4;
        }
        b(fragmentActivity, (Fragment) d.e.d.g1.f.a(qVar));
    }

    public static void a(FragmentActivity fragmentActivity, com.duoduo.data.model.q qVar) {
        b(fragmentActivity, (Fragment) d.e.d.i1.e.a(qVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(FragmentActivity fragmentActivity, p pVar) {
        b(fragmentActivity, (Fragment) d.e.d.z0.d.a(new com.duoduo.data.model.q(q.b.MVList, q.c.MVAlbum, q.c.Hottest, pVar.f3667a, pVar.f3668b)));
    }

    public static void a(FragmentActivity fragmentActivity, d.e.d.h1.c cVar, String str, q.c cVar2) {
        com.duoduo.data.model.q qVar = new com.duoduo.data.model.q(q.b.SongList, q.c.Search, cVar2, 0, str);
        qVar.f3680d = q.c.Search;
        d.e.d.b1.c a2 = d.e.d.b1.c.a(qVar);
        t a3 = fragmentActivity.getSupportFragmentManager().a();
        a3.b((int) R.id.main_layout, a2);
        a3.a((String) null);
        a3.f();
    }

    public static void a(FragmentActivity fragmentActivity, r rVar) {
        if (rVar != null && rVar.f3687a >= 10000) {
            if (d.e.b.g.q.k().c() != rVar.f3690d) {
                int a2 = d.e.b.g.f.b().a("Lyric", "MaxDuration", 360);
                int a3 = d.e.b.g.f.b().a("Lyric", "MinDuration", 120);
                long j2 = rVar.f3695i;
                if (j2 > a2 || j2 < a3) {
                    n0.a(k0.b((int) R.string.lyric_tips_wrong_duration));
                    return;
                }
            }
            d.e.b.g.q.k().a((Activity) fragmentActivity, (q.g) new e(rVar, fragmentActivity));
        }
    }

    public static void a(FragmentActivity fragmentActivity, String str, String str2) {
        b(fragmentActivity, (Fragment) new t0(str, str2));
    }

    public static void a(FragmentActivity fragmentActivity, String str, int i2) {
        a(fragmentActivity, str, 0, i2);
    }

    public static void a(FragmentActivity fragmentActivity, String str, int i2, int i3) {
        d.e.b.g.q.k().a((Activity) fragmentActivity, (q.g) new f(i2, str, i3, fragmentActivity));
    }

    public static boolean a(FragmentActivity fragmentActivity, boolean z) {
        int i2;
        if (fragmentActivity == null) {
            return false;
        }
        i.b.a.c.e().c(new d.e.b.f.m());
        fragmentActivity.onStateNotSaved();
        android.support.v4.app.o supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        int c2 = supportFragmentManager.c();
        if (c2 > 0) {
            o.a b2 = supportFragmentManager.b(c2 - 1);
            if (z) {
                supportFragmentManager.b(b2.getId(), 1);
            } else {
                supportFragmentManager.a(b2.getId(), 1);
            }
            return true;
        }
        d.e.d.h1.c a2 = ((RootActivity) fragmentActivity).a(d.e.b.a.CurTabIdx);
        android.support.v4.app.o h2 = a2.h();
        int c3 = h2.c();
        if (c3 <= 0 || ((i2 = d.e.b.a.CurTabIdx) != 0 && i2 != 1 && i2 != 2 && i2 != 3)) {
            return false;
        }
        h2.a(h2.b(c3 - 1).getId(), 1);
        a2.x0();
        return true;
    }

    public static boolean a(FragmentActivity fragmentActivity, int i2, int i3) {
        while (i3 > 0) {
            a(fragmentActivity, true);
            i3--;
        }
        return false;
    }
}
