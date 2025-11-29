package com.limit.cache.p339g;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import com.basics.frame.base.ApplicationC3325b;
import com.basics.frame.bean.Advertisment;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UserInfo;
import com.blankj.utilcode.util.ToastUtils;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.HostEntity;
import com.limit.cache.bean.HostItemEntity;
import com.limit.cache.bean.config.WinEntity;
import com.limit.cache.bean.config.WinNewEntity;
import com.limit.cache.bean.login.AutoRegisterEntity;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p338f.AbstractC5470b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5480h;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p340h.C5546t;
import com.limit.cache.p340h.C5552y;
import com.limit.cache.p341i.AbstractC5559e;
import com.limit.cache.p342ui.page.login.C5782e;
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
import java.util.concurrent.TimeUnit;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1466l;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1481x;
import p421f.C7145r;
import p421f.p424c0.C7106d;
import p421f.p424c0.C7113i;
import p421f.p424c0.C7122p;
import p421f.p424c0.C7123q;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.C7267q;
import p421f.p439y.AbstractC7276c;
import p421f.p441z.C7283c;
import p421f.p441z.C7287f;
import p446h.AbstractC7318e;
import p446h.AbstractC7322f;
import p446h.AbstractC7323f0;
import p446h.C7292a0;
import p446h.C7308c0;
import p446h.C7320e0;

/* renamed from: com.limit.cache.g.i */
/* loaded from: classes.dex */
public final class C5511i {

    /* renamed from: a */
    private final AbstractC5559e f23150a;

    /* renamed from: b */
    private ConfigEntity f23151b;

    /* renamed from: c */
    private boolean f23152c;

    /* renamed from: d */
    private int f23153d;

    /* renamed from: e */
    private HashMap<String, String> f23154e = new HashMap<>();

    /* renamed from: f */
    private boolean f23155f;

    /* renamed from: com.limit.cache.g.i$a */
    /* loaded from: classes.dex */
    public interface AbstractC5512a {
        /* renamed from: a */
        void mo7006a(String str, boolean z, String str2);
    }

    /* renamed from: com.limit.cache.g.i$b */
    /* loaded from: classes.dex */
    public static final class C5513b extends AbstractC5471c<AutoRegisterEntity> {
        C5513b(AbstractC5559e abstractC5559e) {
            super((RxAppCompatActivity) abstractC5559e, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(AutoRegisterEntity autoRegisterEntity) {
            if (autoRegisterEntity == null) {
                ToastUtils.m14501s("注册失败！", new Object[0]);
                return;
            }
            ApplicationC5344b.f22811h.m14596m(autoRegisterEntity.getAccount());
            ApplicationC5344b.f22811h.m14595n(autoRegisterEntity.getPassword());
            C5511i.this.m7040E(autoRegisterEntity.getAccount(), autoRegisterEntity.getPassword());
        }
    }

    /* renamed from: com.limit.cache.g.i$c */
    /* loaded from: classes.dex */
    public static final class C5514c extends AbstractC5471c<ConfigEntity> {
        C5514c(AbstractC5559e abstractC5559e) {
            super((Activity) abstractC5559e, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ConfigEntity configEntity) {
            C7261l.m1863e(configEntity, "entity");
            C5379k.f22897a.m7477B(configEntity);
            C5511i.this.m7016t(configEntity);
        }
    }

    /* renamed from: com.limit.cache.g.i$d */
    /* loaded from: classes.dex */
    public static final class C5515d implements AbstractC7322f {

        /* renamed from: b */
        final /* synthetic */ List<HostItemEntity> f23159b;

        /* renamed from: c */
        final /* synthetic */ HostItemEntity f23160c;

        /* JADX WARN: Multi-variable type inference failed */
        C5515d(List<? extends HostItemEntity> list, HostItemEntity hostItemEntity) {
            this.f23159b = list;
            this.f23160c = hostItemEntity;
        }

        @Override // p446h.AbstractC7322f
        /* renamed from: c */
        public void mo323c(AbstractC7318e abstractC7318e, C7320e0 c7320e0) {
            List<String> m2096j0;
            C7261l.m1863e(abstractC7318e, "call");
            C7261l.m1863e(c7320e0, "response");
            AbstractC7323f0 m1604b = c7320e0.m1604b();
            String string = m1604b == null ? null : m1604b.string();
            C1459g.f6860a.m20682b("启动json==", string);
            if (!TextUtils.isEmpty(string)) {
                try {
                    byte[] decode = Base64.decode(string, 0);
                    C7261l.m1864d(decode, "decode(result, Base64.DEFAULT)");
                    Charset charset = C7106d.f29104a;
                    String substring = new String(decode, charset).substring(7);
                    C7261l.m1864d(substring, "(this as java.lang.String).substring(startIndex)");
                    byte[] decode2 = Base64.decode(substring, 0);
                    C7261l.m1864d(decode2, "decode(\n                                                    base641.substring(7),\n                                                    Base64.DEFAULT\n                                                )");
                    m2096j0 = C7123q.m2096j0(new String(decode2, charset), new String[]{","}, false, 0, 6, null);
                    C5511i c5511i = C5511i.this;
                    for (String str : m2096j0) {
                        C1459g.f6860a.m20682b("解析以后的host==", str);
                        c5511i.m7017s(str);
                    }
                } catch (Exception e) {
                    C1459g.f6860a.m20682b("解析以后的host==", e.toString());
                }
            }
        }

        @Override // p446h.AbstractC7322f
        /* renamed from: d */
        public void mo322d(AbstractC7318e abstractC7318e, IOException iOException) {
            String m2154f;
            C7261l.m1863e(abstractC7318e, "call");
            C7261l.m1863e(iOException, "e");
            if (C5511i.this.m7020p() == 0) {
                C5511i.this.m7023m(this.f23159b);
                C5511i c5511i = C5511i.this;
                c5511i.m7036I(c5511i.m7020p() + 1);
            } else {
                ToastUtils.m14501s("线路获取失败-100", new Object[0]);
            }
            C1459g.f6860a.m20682b("启动json==", C7261l.m1857k("getHostJson失败", iOException));
            StringBuilder sb = new StringBuilder();
            sb.append("host文件请求失败：");
            HostItemEntity hostItemEntity = this.f23160c;
            sb.append((Object) (hostItemEntity == null ? null : hostItemEntity.getUrl()));
            sb.append('\n');
            sb.append((Object) iOException.getMessage());
            m2154f = C7113i.m2154f(sb.toString());
            C1481x c1481x = C1481x.f6880a;
            ApplicationC3325b applicationC3325b = ApplicationC3325b.f13554a;
            C7261l.m1864d(applicationC3325b, "appContext");
            c1481x.m20603f(applicationC3325b, m2154f);
        }
    }

    /* renamed from: com.limit.cache.g.i$e */
    /* loaded from: classes.dex */
    public static final class C5516e extends AbstractC5471c<UserInfo> {
        C5516e(AbstractC5559e abstractC5559e) {
            super((RxAppCompatActivity) abstractC5559e, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(UserInfo userInfo) {
            C5782e.f23785a.m6296a(userInfo, null);
            C5511i.this.m7024l();
        }
    }

    /* renamed from: com.limit.cache.g.i$f */
    /* loaded from: classes.dex */
    public static final class C5517f implements AbstractC5512a {
        C5517f() {
        }

        @Override // com.limit.cache.p339g.C5511i.AbstractC5512a
        /* renamed from: a */
        public void mo7006a(String str, boolean z, String str2) {
            String m2154f;
            C7261l.m1863e(str2, "msg");
            C5511i c5511i = C5511i.this;
            synchronized (this) {
                if (z) {
                    if (!TextUtils.isEmpty(str)) {
                        if (!c5511i.f23152c) {
                            c5511i.f23152c = true;
                            C5482i.m7098e(str);
                            c5511i.m7010z();
                        }
                        C7145r c7145r = C7145r.f29143a;
                    }
                }
                ToastUtils.m14501s("线路获取失败-101", new Object[0]);
                m2154f = C7113i.m2154f("域名ping失败：" + ((Object) str) + '\n' + str2);
                C1481x c1481x = C1481x.f6880a;
                ApplicationC3325b applicationC3325b = ApplicationC3325b.f13554a;
                C7261l.m1864d(applicationC3325b, "appContext");
                c1481x.m20603f(applicationC3325b, m2154f);
                C7145r c7145r2 = C7145r.f29143a;
            }
        }
    }

    /* renamed from: com.limit.cache.g.i$g */
    /* loaded from: classes.dex */
    public static final class C5518g extends AbstractC5471c<Auth> {

        /* renamed from: e */
        final /* synthetic */ String f23164e;

        /* renamed from: f */
        final /* synthetic */ C7267q<String> f23165f;

        /* renamed from: g */
        final /* synthetic */ String f23166g;

        /* renamed from: h */
        final /* synthetic */ String f23167h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5518g(String str, C7267q<String> c7267q, String str2, String str3, AbstractC5559e abstractC5559e) {
            super((Activity) abstractC5559e, false);
            this.f23164e = str;
            this.f23165f = c7267q;
            this.f23166g = str2;
            this.f23167h = str3;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
            if (C5379k.m7457m() != null) {
                ApplicationC5344b.f22811h.m14594o(C5379k.m7457m());
            }
            C5511i.this.m7037H(false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: g */
        public void mo6181g(Throwable th, String str) {
            String m2154f;
            super.mo6181g(th, str);
            C5511i.this.m7037H(false);
            StringBuilder sb = new StringBuilder();
            sb.append("游客错误，接口报错：\n ");
            sb.append((Object) C5379k.m7462h());
            sb.append("/api/app/init_userinfo,\n参数deviceId=");
            sb.append(this.f23164e);
            sb.append(",strClipboard=");
            sb.append(this.f23165f.f29202a);
            sb.append(",time=");
            sb.append(this.f23166g);
            sb.append(",sign=");
            sb.append(this.f23167h);
            sb.append("\n错误信息：【");
            sb.append((Object) (th == null ? null : th.getMessage()));
            sb.append("】\n【msg=+");
            sb.append((Object) str);
            sb.append((char) 12305);
            m2154f = C7113i.m2154f(sb.toString());
            C1481x.f6880a.m20603f(ApplicationC5344b.f22811h, m2154f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(Auth auth) {
            C7261l.m1863e(auth, "auth");
            C5379k.m7447w(auth);
            ApplicationC5344b.f22811h.m14594o(auth);
            C5511i.this.m7037H(false);
            C5511i.this.m7025k();
        }
    }

    /* renamed from: com.limit.cache.g.i$h */
    /* loaded from: classes.dex */
    public static final class C5519h extends AbstractC5471c<Auth> {

        /* renamed from: d */
        final /* synthetic */ String f23168d;

        /* renamed from: e */
        final /* synthetic */ String f23169e;

        /* renamed from: f */
        final /* synthetic */ C5511i f23170f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5519h(String str, String str2, C5511i c5511i, AbstractC5559e abstractC5559e) {
            super((RxAppCompatActivity) abstractC5559e, false);
            this.f23168d = str;
            this.f23169e = str2;
            this.f23170f = c5511i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(Auth auth) {
            ApplicationC5344b.f22811h.m14595n(this.f23168d);
            ApplicationC5344b.f22811h.m14596m(this.f23169e);
            ApplicationC5344b applicationC5344b = ApplicationC5344b.f22811h;
            String str = null;
            String user_id = auth == null ? null : auth.getUser_id();
            if (auth != null) {
                str = auth.getToken();
            }
            applicationC5344b.m14594o(new Auth(user_id, str));
            this.f23170f.m7018r();
        }
    }

    public C5511i(AbstractC5559e abstractC5559e) {
        this.f23150a = abstractC5559e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public static final void m7044A(C5511i c5511i) {
        C7261l.m1863e(c5511i, "this$0");
        c5511i.m7010z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public final void m7040E(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            ToastUtils.m14501s("账号为空", new Object[0]);
        } else if (TextUtils.isEmpty(str2)) {
            ToastUtils.m14501s("密码为空", new Object[0]);
        } else {
            C5482i.m7101b().m7189M(str, str2).m2454k(C1477v.m20621f((RxAppCompatActivity) this.f23150a)).mo2376d(new C5519h(str2, str, this, this.f23150a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public final void m7025k() {
        C5482i.m7101b().m7160d0().m2454k(C1477v.m20621f((RxAppCompatActivity) this.f23150a)).mo2376d(new C5513b(this.f23150a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public final C7145r m7024l() {
        AbstractC5470b m7101b = C5482i.m7101b();
        m7101b.m7183P("2", C5546t.m6950a(ApplicationC5344b.f22811h) + "").m2454k(C1477v.m20621f((RxAppCompatActivity) this.f23150a)).mo2376d(new C5514c(this.f23150a));
        return C7145r.f29143a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0035, code lost:
        if (r2 == true) goto L14;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7023m(List<? extends HostItemEntity> list) {
        String url;
        boolean m2132z;
        if (list != null) {
            Iterator<? extends HostItemEntity> it = list.iterator();
            while (it.hasNext()) {
                HostItemEntity next = it.next();
                if (!TextUtils.isEmpty(next == null ? null : next.getUrl())) {
                    boolean z = true;
                    if (next != null && (url = next.getUrl()) != null) {
                        m2132z = C7122p.m2132z(url, "http", false, 2, null);
                    }
                    z = false;
                    if (z) {
                        C7308c0.C7309a c7309a = new C7308c0.C7309a();
                        String url2 = next.getUrl();
                        C7261l.m1864d(url2, "hostItemEntity.url");
                        new C7292a0().m1747y().m1725f(15L, TimeUnit.SECONDS).m1728c().mo1622a(c7309a.m1654i(url2).m1662a()).mo1336V(new C5515d(list, next));
                    }
                }
            }
        }
    }

    /* renamed from: n */
    private final C7145r m7022n() {
        if (C7261l.m1867a("mmTest", "douyin") || C7261l.m1867a("mmDev", "douyin") || C7261l.m1867a("kmProduce", "douyin")) {
            String m7462h = C5379k.m7462h();
            C7261l.m1865c(m7462h);
            m7017s(m7462h);
        } else {
            HostEntity m7468b = C5379k.f22897a.m7468b((Activity) this.f23150a);
            if (m7468b != null) {
                m7023m(m7468b.getJson());
            }
        }
        return C7145r.f29143a;
    }

    /* renamed from: q */
    private final C7145r m7019q() {
        m7011y();
        m7012x();
        return C7145r.f29143a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public final void m7018r() {
        C5482i.m7101b().m7171W().m2454k(C1477v.m20621f((RxAppCompatActivity) this.f23150a)).mo2376d(new C5516e(this.f23150a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public final void m7017s(String str) {
        synchronized (this) {
            boolean z = false;
            if (str != null) {
                if (!str.equals(m7021o().get(str))) {
                    z = true;
                }
            }
            if (z && !this.f23152c) {
                m7021o().put(str, str);
                C5480h.m7103b(str, (Activity) this.f23150a, new C5517f());
            }
            C7145r c7145r = C7145r.f29143a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public final void m7016t(ConfigEntity configEntity) {
        if (configEntity != null) {
            this.f23151b = configEntity;
            ApplicationC5344b.f22811h.m14593p(configEntity.getPromo_link());
            m7015u(configEntity);
        }
        m7013w();
    }

    /* renamed from: u */
    private final void m7015u(final ConfigEntity configEntity) {
        new Thread(new Runnable() { // from class: com.limit.cache.g.c
            @Override // java.lang.Runnable
            public final void run() {
                C5511i.m7014v(ConfigEntity.this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public static final void m7014v(ConfigEntity configEntity) {
        WinEntity wintick;
        WinEntity wintick2;
        WinEntity wintick3;
        List<String> games;
        int m1798f;
        int m1798f2;
        int m1798f3;
        int m1798f4;
        int m1798f5;
        int m1798f6;
        String sb;
        C7283c m1796h;
        int m1798f7;
        String valueOf;
        String str;
        ConfigEntity m7464f;
        WinEntity wintick4;
        Integer valueOf2;
        ConfigEntity m7464f2;
        WinEntity wintick5;
        String url;
        if (configEntity != null) {
            ArrayList arrayList = new ArrayList();
            ConfigEntity m7464f3 = C5379k.m7464f();
            Integer valueOf3 = (m7464f3 == null || (wintick = m7464f3.getWintick()) == null) ? null : Integer.valueOf(wintick.getMax_money());
            C7261l.m1865c(valueOf3);
            int intValue = valueOf3.intValue();
            ConfigEntity m7464f4 = C5379k.m7464f();
            Integer valueOf4 = (m7464f4 == null || (wintick2 = m7464f4.getWintick()) == null) ? null : Integer.valueOf(wintick2.getMin_money());
            C7261l.m1865c(valueOf4);
            int intValue2 = valueOf4.intValue();
            ConfigEntity m7464f5 = C5379k.m7464f();
            if (m7464f5 != null && (wintick3 = m7464f5.getWintick()) != null && (games = wintick3.getGames()) != null) {
                for (String str2 : games) {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append('1');
                        C7283c c7283c = new C7283c(5, 9);
                        AbstractC7276c.C7277a c7277a = AbstractC7276c.f29208b;
                        m1798f = C7287f.m1798f(c7283c, c7277a);
                        sb2.append(m1798f);
                        m1798f2 = C7287f.m1798f(new C7283c(5, 9), c7277a);
                        sb2.append(m1798f2);
                        sb2.append("****");
                        m1798f3 = C7287f.m1798f(new C7283c(0, 9), c7277a);
                        sb2.append(m1798f3);
                        m1798f4 = C7287f.m1798f(new C7283c(0, 9), c7277a);
                        sb2.append(m1798f4);
                        m1798f5 = C7287f.m1798f(new C7283c(0, 9), c7277a);
                        sb2.append(m1798f5);
                        m1798f6 = C7287f.m1798f(new C7283c(0, 9), c7277a);
                        sb2.append(m1798f6);
                        sb = sb2.toString();
                        m1796h = C7287f.m1796h(intValue2, intValue);
                        m1798f7 = C7287f.m1798f(m1796h, c7277a);
                        valueOf = String.valueOf(m1798f7);
                        str = str2.toString();
                        m7464f = C5379k.m7464f();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (m7464f != null && (wintick4 = m7464f.getWintick()) != null) {
                        valueOf2 = Integer.valueOf(wintick4.getUrl_type());
                        C7261l.m1865c(valueOf2);
                        int intValue3 = valueOf2.intValue();
                        m7464f2 = C5379k.m7464f();
                        if (m7464f2 != null && (wintick5 = m7464f2.getWintick()) != null) {
                            url = wintick5.getUrl();
                            arrayList.add(new WinNewEntity(sb, valueOf, str, intValue3, url));
                        }
                        url = null;
                        arrayList.add(new WinNewEntity(sb, valueOf, str, intValue3, url));
                    }
                    valueOf2 = null;
                    C7261l.m1865c(valueOf2);
                    int intValue32 = valueOf2.intValue();
                    m7464f2 = C5379k.m7464f();
                    if (m7464f2 != null) {
                        url = wintick5.getUrl();
                        arrayList.add(new WinNewEntity(sb, valueOf, str, intValue32, url));
                    }
                    url = null;
                    arrayList.add(new WinNewEntity(sb, valueOf, str, intValue32, url));
                }
            }
            Collections.shuffle(arrayList);
            C5379k.m7446x(arrayList);
        }
    }

    /* renamed from: w */
    private final void m7013w() {
        if (ApplicationC5344b.f22811h.m14607b() != null) {
            m7019q();
        } else {
            m7010z();
        }
    }

    /* renamed from: x */
    private final void m7012x() {
        ConfigEntity configEntity = this.f23151b;
        if (configEntity != null) {
            List<Advertisment> start_page = configEntity == null ? null : configEntity.getStart_page();
            if (start_page != null && start_page.size() > 0) {
                AbstractC5559e abstractC5559e = this.f23150a;
                if (abstractC5559e == null) {
                    return;
                }
                abstractC5559e.mo5894W(start_page);
                return;
            }
        }
        m7039F();
    }

    /* renamed from: y */
    private final void m7011y() {
        ConfigEntity configEntity = this.f23151b;
        if (configEntity != null) {
            ApplicationC5344b.f22811h.m14591r(configEntity == null ? null : configEntity.getInit_loading_tips());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.String] */
    /* renamed from: z */
    public final void m7010z() {
        if (!UMConfigure.getInitStatus() || TextUtils.isEmpty(DeviceConfig.getAndroidId(ApplicationC5344b.f22811h))) {
            C1459g.f6860a.m20682b("deviceid-initUsers-sleep", C1466l.m20651a());
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.limit.cache.g.d
                @Override // java.lang.Runnable
                public final void run() {
                    C5511i.m7044A(C5511i.this);
                }
            }, 2000L);
        } else if (this.f23155f) {
        } else {
            this.f23155f = true;
            String m20651a = C1466l.m20651a();
            C1459g.C1460a c1460a = C1459g.f6860a;
            c1460a.m20682b("deviceid-initUsers", m20651a);
            if (this.f23150a == null || ApplicationC5344b.f22811h.m14607b() != null) {
                m7024l();
                return;
            }
            c1460a.m20682b("deviceid-initUsers-initVisitor", m20651a);
            C7267q c7267q = new C7267q();
            c7267q.f29202a = "";
            try {
                c7267q.f29202a = C5552y.f23221a.m6925b();
            } catch (Exception e) {
                C1459g.f6860a.m20683a(e.toString());
            }
            String m6982i = C5534k.m6982i();
            String m6983h = C5534k.m6983h(m6982i);
            C5482i.m7101b().m7175T(m20651a, (String) c7267q.f29202a, m6982i, m6983h).m2454k(C1477v.m20621f((RxAppCompatActivity) this.f23150a)).mo2376d(new C5518g(m20651a, c7267q, m6982i, m6983h, this.f23150a));
        }
    }

    /* renamed from: B */
    public void m7043B() {
        C5377i.m7511c((Activity) this.f23150a);
        Activity activity = (Activity) this.f23150a;
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    /* renamed from: F */
    public final void m7039F() {
        m7043B();
    }

    /* renamed from: G */
    public void m7038G() {
        this.f23152c = false;
        m7022n();
    }

    /* renamed from: H */
    public final void m7037H(boolean z) {
        this.f23155f = z;
    }

    /* renamed from: I */
    public final void m7036I(int i) {
        this.f23153d = i;
    }

    /* renamed from: o */
    public final HashMap<String, String> m7021o() {
        return this.f23154e;
    }

    /* renamed from: p */
    public final int m7020p() {
        return this.f23153d;
    }
}
