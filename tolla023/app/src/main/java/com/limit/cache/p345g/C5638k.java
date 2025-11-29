package com.limit.cache.p345g;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import com.basics.frame.bean.Advertisment;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UserInfo;
import com.blankj.utilcode.util.ToastUtils;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.HostEntity;
import com.limit.cache.bean.HostItemEntity;
import com.limit.cache.bean.config.WinEntity;
import com.limit.cache.bean.config.WinNewEntity;
import com.limit.cache.bean.login.AutoRegisterEntity;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.AbstractC5582b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5592h;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5655d0;
import com.limit.cache.p346h.C5662g0;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p346h.C5689y;
import com.limit.cache.p347i.AbstractC5697g;
import com.limit.cache.p348ui.page.login.C6057j;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1482m;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.C7487r;
import p426f.p429c0.C7448d;
import p426f.p429c0.C7455i;
import p426f.p429c0.C7464p;
import p426f.p429c0.C7465q;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7610r;
import p426f.p444y.AbstractC7619c;
import p426f.p446z.C7626c;
import p426f.p446z.C7630f;
import p451h.AbstractC7661e;
import p451h.AbstractC7665f;
import p451h.AbstractC7666f0;
import p451h.C7635a0;
import p451h.C7651c0;
import p451h.C7663e0;

/* renamed from: com.limit.cache.g.k */
/* loaded from: classes.dex */
public final class C5638k {

    /* renamed from: a */
    private final AbstractC5697g f23473a;

    /* renamed from: b */
    private ConfigEntity f23474b;

    /* renamed from: c */
    private boolean f23475c;

    /* renamed from: d */
    private HashMap<String, String> f23476d = new HashMap<>();

    /* renamed from: e */
    private boolean f23477e;

    /* renamed from: com.limit.cache.g.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC5639a {
        /* renamed from: a */
        void mo7699a(String str, boolean z);
    }

    /* renamed from: com.limit.cache.g.k$b */
    /* loaded from: classes.dex */
    public static final class C5640b extends AbstractC5583c<AutoRegisterEntity> {
        C5640b(AbstractC5697g abstractC5697g) {
            super((RxAppCompatActivity) abstractC5697g, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(AutoRegisterEntity autoRegisterEntity) {
            if (autoRegisterEntity == null) {
                ToastUtils.m15411t("注册失败！", new Object[0]);
                return;
            }
            ApplicationC5437b.f23061h.m15533m(autoRegisterEntity.getAccount());
            ApplicationC5437b.f23061h.m15532n(autoRegisterEntity.getPassword());
            C5638k.this.m7732E(autoRegisterEntity.getAccount(), autoRegisterEntity.getPassword());
        }
    }

    /* renamed from: com.limit.cache.g.k$c */
    /* loaded from: classes.dex */
    public static final class C5641c extends AbstractC5583c<ConfigEntity> {
        C5641c(AbstractC5697g abstractC5697g) {
            super((Activity) abstractC5697g, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ConfigEntity configEntity) {
            C7603l.m1980e(configEntity, "entity");
            C5479l.f23177a.m8272F(configEntity);
            C5638k.this.m7712q();
            C5638k.this.m7709t(configEntity);
        }
    }

    /* renamed from: com.limit.cache.g.k$d */
    /* loaded from: classes.dex */
    public static final class C5642d implements AbstractC7665f {
        C5642d() {
        }

        @Override // p451h.AbstractC7665f
        /* renamed from: c */
        public void mo355c(AbstractC7661e abstractC7661e, C7663e0 c7663e0) {
            List<String> m2220m0;
            C7603l.m1980e(abstractC7661e, "call");
            C7603l.m1980e(c7663e0, "response");
            AbstractC7666f0 m1715b = c7663e0.m1715b();
            String string = m1715b == null ? null : m1715b.string();
            C1474g.f6864a.m21703b("启动json==", string);
            if (!TextUtils.isEmpty(string)) {
                try {
                    byte[] decode = Base64.decode(string, 0);
                    C7603l.m1981d(decode, "decode(result, Base64.DEFAULT)");
                    Charset charset = C7448d.f29862a;
                    String substring = new String(decode, charset).substring(7);
                    C7603l.m1981d(substring, "(this as java.lang.String).substring(startIndex)");
                    byte[] decode2 = Base64.decode(substring, 0);
                    C7603l.m1981d(decode2, "decode(base641.substring(7), Base64.DEFAULT)");
                    m2220m0 = C7465q.m2220m0(new String(decode2, charset), new String[]{","}, false, 0, 6, null);
                    C5638k c5638k = C5638k.this;
                    for (String str : m2220m0) {
                        C1474g.f6864a.m21703b("解析以后的host==", str);
                        c5638k.m7710s(str);
                    }
                } catch (Exception e) {
                    C1474g.f6864a.m21703b("解析以后的host==", e.toString());
                }
            }
        }

        @Override // p451h.AbstractC7665f
        /* renamed from: d */
        public void mo354d(AbstractC7661e abstractC7661e, IOException iOException) {
            C7603l.m1980e(abstractC7661e, "call");
            C7603l.m1980e(iOException, "e");
            C1474g.f6864a.m21703b("启动json==", C7603l.m1974k("getHostJson失败", iOException));
            ToastUtils.m15411t("线路获取失败-100", new Object[0]);
        }
    }

    /* renamed from: com.limit.cache.g.k$e */
    /* loaded from: classes.dex */
    public static final class C5643e extends AbstractC5583c<UserInfo> {
        C5643e(AbstractC5697g abstractC5697g) {
            super((RxAppCompatActivity) abstractC5697g, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(UserInfo userInfo) {
            C6057j.f24392a.m6619a(userInfo, null);
            C5638k.this.m7717l();
        }
    }

    /* renamed from: com.limit.cache.g.k$f */
    /* loaded from: classes.dex */
    public static final class C5644f implements AbstractC5639a {
        C5644f() {
        }

        @Override // com.limit.cache.p345g.C5638k.AbstractC5639a
        /* renamed from: a */
        public void mo7699a(String str, boolean z) {
            C1474g.f6864a.m21704a("ping success");
            C5638k c5638k = C5638k.this;
            synchronized (this) {
                if (z) {
                    if (!TextUtils.isEmpty(str)) {
                        if (!c5638k.f23475c) {
                            c5638k.f23475c = true;
                            C5594i.m7836e(str);
                            c5638k.m7703z();
                        }
                        C7487r c7487r = C7487r.f29901a;
                    }
                }
                ToastUtils.m15411t("线路获取失败-101", new Object[0]);
                C7487r c7487r2 = C7487r.f29901a;
            }
        }
    }

    /* renamed from: com.limit.cache.g.k$g */
    /* loaded from: classes.dex */
    public static final class C5645g extends AbstractC5583c<Auth> {

        /* renamed from: e */
        final /* synthetic */ String f23484e;

        /* renamed from: f */
        final /* synthetic */ C7610r<String> f23485f;

        /* renamed from: g */
        final /* synthetic */ String f23486g;

        /* renamed from: h */
        final /* synthetic */ String f23487h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5645g(String str, C7610r<String> c7610r, String str2, String str3, AbstractC5697g abstractC5697g) {
            super((Activity) abstractC5697g, false);
            this.f23484e = str;
            this.f23485f = c7610r;
            this.f23486g = str2;
            this.f23487h = str3;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
            if (C5479l.m8245q() != null) {
                ApplicationC5437b.f23061h.m15531o(C5479l.m8245q());
            }
            C5638k.this.m7729H(false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: g */
        public void mo6488g(Throwable th, String str) {
            String m2281f;
            super.mo6488g(th, str);
            C5638k.this.m7729H(false);
            StringBuilder sb = new StringBuilder();
            sb.append("游客错误，接口报错：\n ");
            sb.append((Object) C5479l.m8254h());
            sb.append("/api/app/init_userinfo,\n参数deviceId=");
            sb.append(this.f23484e);
            sb.append(",strClipboard=");
            sb.append(this.f23485f.f29961a);
            sb.append(",time=");
            sb.append(this.f23486g);
            sb.append(",sign=");
            sb.append(this.f23487h);
            sb.append("\n错误信息：【");
            sb.append((Object) (th == null ? null : th.getMessage()));
            sb.append("】\n【msg=+");
            sb.append((Object) str);
            sb.append((char) 12305);
            m2281f = C7455i.m2281f(sb.toString());
            C1498z.f6887a.m21615f(ApplicationC5437b.f23061h, m2281f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(Auth auth) {
            C7603l.m1980e(auth, "auth");
            C5479l.m8277A(auth);
            ApplicationC5437b.f23061h.m15531o(auth);
            C5638k.this.m7729H(false);
            C5638k.this.m7718k();
        }
    }

    /* renamed from: com.limit.cache.g.k$h */
    /* loaded from: classes.dex */
    public static final class C5646h extends AbstractC5583c<Auth> {

        /* renamed from: d */
        final /* synthetic */ String f23488d;

        /* renamed from: e */
        final /* synthetic */ String f23489e;

        /* renamed from: f */
        final /* synthetic */ C5638k f23490f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5646h(String str, String str2, C5638k c5638k, AbstractC5697g abstractC5697g) {
            super((RxAppCompatActivity) abstractC5697g, false);
            this.f23488d = str;
            this.f23489e = str2;
            this.f23490f = c5638k;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(Auth auth) {
            ApplicationC5437b.f23061h.m15532n(this.f23488d);
            ApplicationC5437b.f23061h.m15533m(this.f23489e);
            ApplicationC5437b applicationC5437b = ApplicationC5437b.f23061h;
            String str = null;
            String user_id = auth == null ? null : auth.getUser_id();
            if (auth != null) {
                str = auth.getToken();
            }
            applicationC5437b.m15531o(new Auth(user_id, str));
            this.f23490f.m7711r();
        }
    }

    public C5638k(AbstractC5697g abstractC5697g) {
        this.f23473a = abstractC5697g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public static final void m7736A(C5638k c5638k) {
        C7603l.m1980e(c5638k, "this$0");
        c5638k.m7703z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public final void m7732E(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            ToastUtils.m15411t("账号为空", new Object[0]);
        } else if (TextUtils.isEmpty(str2)) {
            ToastUtils.m15411t("密码为空", new Object[0]);
        } else {
            C5594i.m7839b().m7930W(str, str2).m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23473a)).mo2505d(new C5646h(str2, str, this, this.f23473a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public final void m7718k() {
        C5594i.m7839b().m7868s0().m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23473a)).mo2505d(new C5640b(this.f23473a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public final C7487r m7717l() {
        AbstractC5582b m7839b = C5594i.m7839b();
        m7839b.m7924Z("2", C5689y.m7605a(ApplicationC5437b.f23061h) + "").m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23473a)).mo2505d(new C5641c(this.f23473a));
        return C7487r.f29901a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0035, code lost:
        if (r1 == true) goto L14;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m7716m(List<? extends HostItemEntity> list) {
        String url;
        boolean m2274A;
        if (list != null) {
            Iterator<? extends HostItemEntity> it = list.iterator();
            while (it.hasNext()) {
                HostItemEntity next = it.next();
                if (!TextUtils.isEmpty(next == null ? null : next.getUrl())) {
                    boolean z = true;
                    if (next != null && (url = next.getUrl()) != null) {
                        m2274A = C7464p.m2274A(url, "http", false, 2, null);
                    }
                    z = false;
                    if (z) {
                        C7651c0.C7652a c7652a = new C7651c0.C7652a();
                        String url2 = next.getUrl();
                        C7603l.m1981d(url2, "hostItemEntity.url");
                        C7651c0 m1776a = c7652a.m1768i(url2).m1776a();
                        C1474g.f6864a.m21704a(C7603l.m1974k("开始请求域名集合 ： ", next.getUrl()));
                        new C7635a0().mo1733a(m1776a).mo1436V(new C5642d());
                    }
                }
            }
        }
    }

    /* renamed from: n */
    private final C7487r m7715n() {
        if (C7603l.m1984a("mmTest", "_91luo") || C7603l.m1984a("mmDev", "_91luo") || C7603l.m1984a("kmProduce", "_91luo")) {
            String m8254h = C5479l.m8254h();
            C7603l.m1982c(m8254h);
            m7710s(m8254h);
        } else {
            HostEntity m8260b = C5479l.f23177a.m8260b((Activity) this.f23473a);
            if (m8260b != null) {
                C1474g.f6864a.m21704a(C7603l.m1974k("本地json：", m8260b.getJson()));
                m7716m(m8260b.getJson());
            } else {
                C1474g.f6864a.m21702c("Welcome", "本地json读取失败");
            }
        }
        return C7487r.f29901a;
    }

    /* renamed from: p */
    private final C7487r m7713p() {
        m7704y();
        m7705x();
        return C7487r.f29901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public final void m7712q() {
        C5662g0 c5662g0 = C5662g0.f23513a;
        AbstractC5697g abstractC5697g = this.f23473a;
        Objects.requireNonNull(abstractC5697g, "null cannot be cast to non-null type android.app.Activity");
        c5662g0.m7671b((Activity) abstractC5697g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public final void m7711r() {
        C5594i.m7839b().m7891k0().m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23473a)).mo2505d(new C5643e(this.f23473a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public final void m7710s(String str) {
        synchronized (this) {
            boolean z = false;
            if (str != null) {
                if (!str.equals(m7714o().get(str))) {
                    z = true;
                }
            }
            if (z && !this.f23475c) {
                m7714o().put(str, str);
                C1474g.f6864a.m21704a(C7603l.m1974k("ping:", str));
                C5592h.m7841b(str, (Activity) this.f23473a, new C5644f());
            }
            C7487r c7487r = C7487r.f29901a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public final void m7709t(ConfigEntity configEntity) {
        if (configEntity != null) {
            this.f23474b = configEntity;
            ApplicationC5437b.f23061h.m15530p(configEntity.getPromo_link());
            m7708u(configEntity);
        }
        m7706w();
    }

    /* renamed from: u */
    private final void m7708u(final ConfigEntity configEntity) {
        new Thread(new Runnable() { // from class: com.limit.cache.g.c
            @Override // java.lang.Runnable
            public final void run() {
                C5638k.m7707v(ConfigEntity.this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public static final void m7707v(ConfigEntity configEntity) {
        WinEntity wintick;
        WinEntity wintick2;
        WinEntity wintick3;
        List<String> games;
        int m1915f;
        int m1915f2;
        int m1915f3;
        int m1915f4;
        int m1915f5;
        int m1915f6;
        String sb;
        C7626c m1913h;
        int m1915f7;
        String valueOf;
        String str;
        ConfigEntity m8256f;
        WinEntity wintick4;
        Integer valueOf2;
        ConfigEntity m8256f2;
        WinEntity wintick5;
        String url;
        if (configEntity != null) {
            ArrayList arrayList = new ArrayList();
            ConfigEntity m8256f3 = C5479l.m8256f();
            Integer valueOf3 = (m8256f3 == null || (wintick = m8256f3.getWintick()) == null) ? null : Integer.valueOf(wintick.getMax_money());
            C7603l.m1982c(valueOf3);
            int intValue = valueOf3.intValue();
            ConfigEntity m8256f4 = C5479l.m8256f();
            Integer valueOf4 = (m8256f4 == null || (wintick2 = m8256f4.getWintick()) == null) ? null : Integer.valueOf(wintick2.getMin_money());
            C7603l.m1982c(valueOf4);
            int intValue2 = valueOf4.intValue();
            ConfigEntity m8256f5 = C5479l.m8256f();
            if (m8256f5 != null && (wintick3 = m8256f5.getWintick()) != null && (games = wintick3.getGames()) != null) {
                for (String str2 : games) {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append('1');
                        C7626c c7626c = new C7626c(5, 9);
                        AbstractC7619c.C7620a c7620a = AbstractC7619c.f29967b;
                        m1915f = C7630f.m1915f(c7626c, c7620a);
                        sb2.append(m1915f);
                        m1915f2 = C7630f.m1915f(new C7626c(5, 9), c7620a);
                        sb2.append(m1915f2);
                        sb2.append("****");
                        m1915f3 = C7630f.m1915f(new C7626c(0, 9), c7620a);
                        sb2.append(m1915f3);
                        m1915f4 = C7630f.m1915f(new C7626c(0, 9), c7620a);
                        sb2.append(m1915f4);
                        m1915f5 = C7630f.m1915f(new C7626c(0, 9), c7620a);
                        sb2.append(m1915f5);
                        m1915f6 = C7630f.m1915f(new C7626c(0, 9), c7620a);
                        sb2.append(m1915f6);
                        sb = sb2.toString();
                        m1913h = C7630f.m1913h(intValue2, intValue);
                        m1915f7 = C7630f.m1915f(m1913h, c7620a);
                        valueOf = String.valueOf(m1915f7);
                        str = str2.toString();
                        m8256f = C5479l.m8256f();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (m8256f != null && (wintick4 = m8256f.getWintick()) != null) {
                        valueOf2 = Integer.valueOf(wintick4.getUrl_type());
                        C7603l.m1982c(valueOf2);
                        int intValue3 = valueOf2.intValue();
                        m8256f2 = C5479l.m8256f();
                        if (m8256f2 != null && (wintick5 = m8256f2.getWintick()) != null) {
                            url = wintick5.getUrl();
                            arrayList.add(new WinNewEntity(sb, valueOf, str, intValue3, url));
                        }
                        url = null;
                        arrayList.add(new WinNewEntity(sb, valueOf, str, intValue3, url));
                    }
                    valueOf2 = null;
                    C7603l.m1982c(valueOf2);
                    int intValue32 = valueOf2.intValue();
                    m8256f2 = C5479l.m8256f();
                    if (m8256f2 != null) {
                        url = wintick5.getUrl();
                        arrayList.add(new WinNewEntity(sb, valueOf, str, intValue32, url));
                    }
                    url = null;
                    arrayList.add(new WinNewEntity(sb, valueOf, str, intValue32, url));
                }
            }
            Collections.shuffle(arrayList);
            C5479l.m8276B(arrayList);
        }
    }

    /* renamed from: w */
    private final void m7706w() {
        if (ApplicationC5437b.f23061h.m15544b() != null) {
            m7713p();
        } else {
            m7703z();
        }
    }

    /* renamed from: x */
    private final void m7705x() {
        ConfigEntity configEntity = this.f23474b;
        if (configEntity != null) {
            List<Advertisment> start_page = configEntity == null ? null : configEntity.getStart_page();
            if (start_page != null && start_page.size() > 0) {
                AbstractC5697g abstractC5697g = this.f23473a;
                if (abstractC5697g == null) {
                    return;
                }
                abstractC5697g.mo6169g0(start_page);
                return;
            }
        }
        m7731F();
    }

    /* renamed from: y */
    private final void m7704y() {
        ConfigEntity configEntity = this.f23474b;
        if (configEntity != null) {
            ApplicationC5437b.f23061h.m15528r(configEntity == null ? null : configEntity.getInit_loading_tips());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.String] */
    /* renamed from: z */
    public final void m7703z() {
        if (!UMConfigure.getInitStatus() || TextUtils.isEmpty(DeviceConfig.getAndroidId(ApplicationC5437b.f23061h))) {
            C1474g.f6864a.m21703b("deviceid-initUsers-sleep", C1482m.m21668a());
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.limit.cache.g.d
                @Override // java.lang.Runnable
                public final void run() {
                    C5638k.m7736A(C5638k.this);
                }
            }, 2000L);
        } else if (this.f23477e) {
        } else {
            this.f23477e = true;
            String m21668a = C1482m.m21668a();
            C1474g.C1475a c1475a = C1474g.f6864a;
            c1475a.m21703b("deviceid-initUsers", m21668a);
            if (this.f23473a == null || ApplicationC5437b.f23061h.m15544b() != null) {
                m7717l();
                return;
            }
            c1475a.m21703b("deviceid-initUsers-initVisitor", m21668a);
            C7610r c7610r = new C7610r();
            c7610r.f29961a = "";
            try {
                c7610r.f29961a = C5655d0.f23505a.m7679b();
            } catch (Exception e) {
                C1474g.f6864a.m21704a(e.toString());
            }
            String m7637i = C5677p.m7637i();
            String m7638h = C5677p.m7638h(m7637i);
            C5594i.m7839b().m7903g0(m21668a, (String) c7610r.f29961a, m7637i, m7638h).m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23473a)).mo2505d(new C5645g(m21668a, c7610r, m7637i, m7638h, this.f23473a));
        }
    }

    /* renamed from: B */
    public void m7735B() {
        C5477j.m8306g((Activity) this.f23473a);
        Activity activity = (Activity) this.f23473a;
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    /* renamed from: F */
    public final void m7731F() {
        m7735B();
    }

    /* renamed from: G */
    public void m7730G() {
        this.f23475c = false;
        m7715n();
    }

    /* renamed from: H */
    public final void m7729H(boolean z) {
        this.f23477e = z;
    }

    /* renamed from: o */
    public final HashMap<String, String> m7714o() {
        return this.f23476d;
    }
}
