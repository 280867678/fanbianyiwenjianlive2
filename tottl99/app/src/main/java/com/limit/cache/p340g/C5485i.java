package com.limit.cache.p340g;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import com.basics.frame.base.ApplicationC3307b;
import com.basics.frame.bean.Advertisment;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UserInfo;
import com.blankj.utilcode.util.ToastUtils;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.HostEntity;
import com.limit.cache.bean.HostItemEntity;
import com.limit.cache.bean.config.WinEntity;
import com.limit.cache.bean.config.WinNewEntity;
import com.limit.cache.bean.login.AutoRegisterEntity;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p339f.AbstractC5444b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5454h;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p341h.C5520t;
import com.limit.cache.p341h.C5526y;
import com.limit.cache.p342i.AbstractC5533e;
import com.limit.cache.p343ui.page.login.C5756e;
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
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1448l;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1463x;
import p423f.C7118r;
import p423f.p426c0.C7079d;
import p423f.p426c0.C7086i;
import p423f.p426c0.C7095p;
import p423f.p426c0.C7096q;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.C7240q;
import p423f.p441y.AbstractC7249c;
import p423f.p443z.C7256c;
import p423f.p443z.C7260f;
import p448h.AbstractC7291e;
import p448h.AbstractC7295f;
import p448h.AbstractC7296f0;
import p448h.C7265a0;
import p448h.C7281c0;
import p448h.C7293e0;

/* renamed from: com.limit.cache.g.i */
/* loaded from: classes.dex */
public final class C5485i {

    /* renamed from: a */
    private final AbstractC5533e f20998a;

    /* renamed from: b */
    private ConfigEntity f20999b;

    /* renamed from: c */
    private boolean f21000c;

    /* renamed from: d */
    private int f21001d;

    /* renamed from: e */
    private HashMap<String, String> f21002e = new HashMap<>();

    /* renamed from: f */
    private boolean f21003f;

    /* renamed from: com.limit.cache.g.i$a */
    /* loaded from: classes.dex */
    public interface AbstractC5486a {
        /* renamed from: a */
        void mo21138a(String str, boolean z, String str2);
    }

    /* renamed from: com.limit.cache.g.i$b */
    /* loaded from: classes.dex */
    public static final class C5487b extends AbstractC5445c<AutoRegisterEntity> {
        C5487b(AbstractC5533e abstractC5533e) {
            super((RxAppCompatActivity) abstractC5533e, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(AutoRegisterEntity autoRegisterEntity) {
            if (autoRegisterEntity == null) {
                ToastUtils.m15311s("注册失败！", new Object[0]);
                return;
            }
            ApplicationC5319b.f20658h.mo12210m(autoRegisterEntity.getAccount());
            ApplicationC5319b.f20658h.mo12211n(autoRegisterEntity.getPassword());
            C5485i.this.m24385E(autoRegisterEntity.getAccount(), autoRegisterEntity.getPassword());
        }
    }

    /* renamed from: com.limit.cache.g.i$c */
    /* loaded from: classes.dex */
    public static final class C5488c extends AbstractC5445c<ConfigEntity> {
        C5488c(AbstractC5533e abstractC5533e) {
            super((Activity) abstractC5533e, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            super.mo19353f(str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ConfigEntity configEntity) {
            C7234l.m30617e(configEntity, "entity");
            C5354k.f20744a.mo20829B(configEntity);
            C5485i.this.m24403t(configEntity);
        }
    }

    /* renamed from: com.limit.cache.g.i$d */
    /* loaded from: classes.dex */
    public static final class C5489d implements AbstractC7295f {

        /* renamed from: b */
        final /* synthetic */ List<HostItemEntity> f21007b;

        /* renamed from: c */
        final /* synthetic */ HostItemEntity f21008c;

        /* JADX WARN: Multi-variable type inference failed */
        C5489d(List<? extends HostItemEntity> list, HostItemEntity hostItemEntity) {
            this.f21007b = list;
            this.f21008c = hostItemEntity;
        }

        @Override // p448h.AbstractC7295f
        /* renamed from: c */
        public void mo20817c(AbstractC7291e abstractC7291e, C7293e0 c7293e0) {
            List<String> m30364j0;
            C7234l.m30617e(abstractC7291e, "call");
            C7234l.m30617e(c7293e0, "response");
            AbstractC7296f0 mo25253b = c7293e0.mo25253b();
            String string = mo25253b == null ? null : mo25253b.string();
            C1441g.f6854a.mo6766b("启动json==", string);
            if (!TextUtils.isEmpty(string)) {
                try {
                    byte[] decode = Base64.decode(string, 0);
                    C7234l.m30616d(decode, "decode(result, Base64.DEFAULT)");
                    Charset charset = C7079d.f26255a;
                    String substring = new String(decode, charset).substring(7);
                    C7234l.m30616d(substring, "(this as java.lang.String).substring(startIndex)");
                    byte[] decode2 = Base64.decode(substring, 0);
                    C7234l.m30616d(decode2, "decode(\n                                                    base641.substring(7),\n                                                    Base64.DEFAULT\n                                                )");
                    m30364j0 = C7096q.m30364j0(new String(decode2, charset), new String[]{","}, false, 0, 6, null);
                    C5485i c5485i = C5485i.this;
                    for (String str : m30364j0) {
                        C1441g.f6854a.mo6766b("解析以后的host==", str);
                        c5485i.m24402s(str);
                    }
                } catch (Exception e) {
                    C1441g.f6854a.mo6766b("解析以后的host==", e.toString());
                }
            }
        }

        @Override // p448h.AbstractC7295f
        /* renamed from: d */
        public void mo20818d(AbstractC7291e abstractC7291e, IOException iOException) {
            String m30304f;
            C7234l.m30617e(abstractC7291e, "call");
            C7234l.m30617e(iOException, "e");
            if (C5485i.this.mo21137p() == 0) {
                C5485i.this.m24398m(this.f21007b);
                C5485i c5485i = C5485i.this;
                c5485i.mo21135I(c5485i.mo21137p() + 1);
            } else {
                ToastUtils.m15311s("线路获取失败-100", new Object[0]);
            }
            C1441g.f6854a.mo6766b("启动json==", C7234l.m30623k("getHostJson失败", iOException));
            StringBuilder sb = new StringBuilder();
            sb.append("host文件请求失败：");
            HostItemEntity hostItemEntity = this.f21008c;
            sb.append((Object) (hostItemEntity == null ? null : hostItemEntity.getUrl()));
            sb.append('\n');
            sb.append((Object) iOException.getMessage());
            m30304f = C7086i.m30304f(sb.toString());
            C1463x c1463x = C1463x.f6874a;
            ApplicationC3307b applicationC3307b = ApplicationC3307b.f13548a;
            C7234l.m30616d(applicationC3307b, "appContext");
            c1463x.mo6789f(applicationC3307b, m30304f);
        }
    }

    /* renamed from: com.limit.cache.g.i$e */
    /* loaded from: classes.dex */
    public static final class C5490e extends AbstractC5445c<UserInfo> {
        C5490e(AbstractC5533e abstractC5533e) {
            super((RxAppCompatActivity) abstractC5533e, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(UserInfo userInfo) {
            C5756e.f21633a.mo21450a(userInfo, null);
            C5485i.this.m24397l();
        }
    }

    /* renamed from: com.limit.cache.g.i$f */
    /* loaded from: classes.dex */
    public static final class C5491f implements AbstractC5486a {
        C5491f() {
        }

        @Override // com.limit.cache.p340g.C5485i.AbstractC5486a
        /* renamed from: a */
        public void mo21138a(String str, boolean z, String str2) {
            String m30304f;
            C7234l.m30617e(str2, "msg");
            C5485i c5485i = C5485i.this;
            synchronized (this) {
                if (z) {
                    if (!TextUtils.isEmpty(str)) {
                        if (!c5485i.f21000c) {
                            c5485i.f21000c = true;
                            C5456i.m24300e(str);
                            c5485i.m24409z();
                        }
                        C7118r c7118r = C7118r.f26294a;
                    }
                }
                ToastUtils.m15311s("线路获取失败-101", new Object[0]);
                m30304f = C7086i.m30304f("域名ping失败：" + ((Object) str) + '\n' + str2);
                C1463x c1463x = C1463x.f6874a;
                ApplicationC3307b applicationC3307b = ApplicationC3307b.f13548a;
                C7234l.m30616d(applicationC3307b, "appContext");
                c1463x.mo6789f(applicationC3307b, m30304f);
                C7118r c7118r2 = C7118r.f26294a;
            }
        }
    }

    /* renamed from: com.limit.cache.g.i$g */
    /* loaded from: classes.dex */
    public static final class C5492g extends AbstractC5445c<Auth> {

        /* renamed from: e */
        final /* synthetic */ String f21012e;

        /* renamed from: f */
        final /* synthetic */ C7240q<String> f21013f;

        /* renamed from: g */
        final /* synthetic */ String f21014g;

        /* renamed from: h */
        final /* synthetic */ String f21015h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5492g(String str, C7240q<String> c7240q, String str2, String str3, AbstractC5533e abstractC5533e) {
            super((Activity) abstractC5533e, false);
            this.f21012e = str;
            this.f21013f = c7240q;
            this.f21014g = str2;
            this.f21015h = str3;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            super.mo19353f(str);
            if (C5354k.m23873m() != null) {
                ApplicationC5319b.f20658h.mo12212o(C5354k.m23873m());
            }
            C5485i.this.mo21134H(false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: g */
        public void mo21076g(Throwable th, String str) {
            String m30304f;
            super.mo21076g(th, str);
            C5485i.this.mo21134H(false);
            StringBuilder sb = new StringBuilder();
            sb.append("游客错误，接口报错：\n ");
            sb.append((Object) C5354k.m23868h());
            sb.append("/api/app/init_userinfo,\n参数deviceId=");
            sb.append(this.f21012e);
            sb.append(",strClipboard=");
            sb.append(this.f21013f.f26353a);
            sb.append(",time=");
            sb.append(this.f21014g);
            sb.append(",sign=");
            sb.append(this.f21015h);
            sb.append("\n错误信息：【");
            sb.append((Object) (th == null ? null : th.getMessage()));
            sb.append("】\n【msg=+");
            sb.append((Object) str);
            sb.append((char) 12305);
            m30304f = C7086i.m30304f(sb.toString());
            C1463x.f6874a.mo6789f(ApplicationC5319b.f20658h, m30304f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(Auth auth) {
            C7234l.m30617e(auth, "auth");
            C5354k.m23882w(auth);
            ApplicationC5319b.f20658h.mo12212o(auth);
            C5485i.this.mo21134H(false);
            C5485i.this.m24396k();
        }
    }

    /* renamed from: com.limit.cache.g.i$h */
    /* loaded from: classes.dex */
    public static final class C5493h extends AbstractC5445c<Auth> {

        /* renamed from: d */
        final /* synthetic */ String f21016d;

        /* renamed from: e */
        final /* synthetic */ String f21017e;

        /* renamed from: f */
        final /* synthetic */ C5485i f21018f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5493h(String str, String str2, C5485i c5485i, AbstractC5533e abstractC5533e) {
            super((RxAppCompatActivity) abstractC5533e, false);
            this.f21016d = str;
            this.f21017e = str2;
            this.f21018f = c5485i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(Auth auth) {
            ApplicationC5319b.f20658h.mo12211n(this.f21016d);
            ApplicationC5319b.f20658h.mo12210m(this.f21017e);
            ApplicationC5319b applicationC5319b = ApplicationC5319b.f20658h;
            String str = null;
            String user_id = auth == null ? null : auth.getUser_id();
            if (auth != null) {
                str = auth.getToken();
            }
            applicationC5319b.mo12212o(new Auth(user_id, str));
            this.f21018f.m24401r();
        }
    }

    public C5485i(AbstractC5533e abstractC5533e) {
        this.f20998a = abstractC5533e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public static final void m24382A(C5485i c5485i) {
        C7234l.m30617e(c5485i, "this$0");
        c5485i.m24409z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public final void m24385E(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            ToastUtils.m15311s("账号为空", new Object[0]);
        } else if (TextUtils.isEmpty(str2)) {
            ToastUtils.m15311s("密码为空", new Object[0]);
        } else {
            C5456i.m24297b().mo21002M(str, str2).mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20998a)).mo24598d(new C5493h(str2, str, this, this.f20998a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public final void m24396k() {
        C5456i.m24297b().mo21031d0().mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20998a)).mo24598d(new C5487b(this.f20998a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public final C7118r m24397l() {
        AbstractC5444b m24297b = C5456i.m24297b();
        m24297b.mo21008P("2", C5520t.m24494a(ApplicationC5319b.f20658h) + "").mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20998a)).mo24598d(new C5488c(this.f20998a));
        return C7118r.f26294a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0035, code lost:
        if (r2 == true) goto L14;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m24398m(List<? extends HostItemEntity> list) {
        String url;
        boolean m30328z;
        if (list != null) {
            Iterator<? extends HostItemEntity> it = list.iterator();
            while (it.hasNext()) {
                HostItemEntity next = it.next();
                if (!TextUtils.isEmpty(next == null ? null : next.getUrl())) {
                    boolean z = true;
                    if (next != null && (url = next.getUrl()) != null) {
                        m30328z = C7095p.m30328z(url, "http", false, 2, null);
                    }
                    z = false;
                    if (z) {
                        C7281c0.C7282a c7282a = new C7281c0.C7282a();
                        String url2 = next.getUrl();
                        C7234l.m30616d(url2, "hostItemEntity.url");
                        new C7265a0().mo25108y().mo25130f(15L, TimeUnit.SECONDS).mo25127c().mo25087a(c7282a.mo25203i(url2).mo25195a()).mo25235V(new C5489d(list, next));
                    }
                }
            }
        }
    }

    /* renamed from: n */
    private final C7118r m24399n() {
        if (C7234l.m30613a("mmTest", "_91tantan") || C7234l.m30613a("mmDev", "_91tantan") || C7234l.m30613a("kmProduce", "_91tantan")) {
            String m23868h = C5354k.m23868h();
            C7234l.m30615c(m23868h);
            m24402s(m23868h);
        } else {
            HostEntity mo20832b = C5354k.f20744a.mo20832b((Activity) this.f20998a);
            if (mo20832b != null) {
                m24398m(mo20832b.getJson());
            }
        }
        return C7118r.f26294a;
    }

    /* renamed from: q */
    private final C7118r m24400q() {
        m24408y();
        m24407x();
        return C7118r.f26294a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public final void m24401r() {
        C5456i.m24297b().mo21020W().mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20998a)).mo24598d(new C5490e(this.f20998a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public final void m24402s(String str) {
        synchronized (this) {
            boolean z = false;
            if (str != null) {
                if (!str.equals(mo21136o().get(str))) {
                    z = true;
                }
            }
            if (z && !this.f21000c) {
                mo21136o().put(str, str);
                C5454h.m24293b(str, (Activity) this.f20998a, new C5491f());
            }
            C7118r c7118r = C7118r.f26294a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public final void m24403t(ConfigEntity configEntity) {
        if (configEntity != null) {
            this.f20999b = configEntity;
            ApplicationC5319b.f20658h.mo12214p(configEntity.getPromo_link());
            m24404u(configEntity);
        }
        m24406w();
    }

    /* renamed from: u */
    private final void m24404u(final ConfigEntity configEntity) {
        new Thread(new Runnable() { // from class: com.limit.cache.g.c
            @Override // java.lang.Runnable
            public final void run() {
                C5485i.m24405v(ConfigEntity.this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public static final void m24405v(ConfigEntity configEntity) {
        WinEntity wintick;
        WinEntity wintick2;
        WinEntity wintick3;
        List<String> games;
        int m30692f;
        int m30692f2;
        int m30692f3;
        int m30692f4;
        int m30692f5;
        int m30692f6;
        String sb;
        C7256c m30694h;
        int m30692f7;
        String valueOf;
        String str;
        ConfigEntity m23866f;
        WinEntity wintick4;
        Integer valueOf2;
        ConfigEntity m23866f2;
        WinEntity wintick5;
        String url;
        if (configEntity != null) {
            ArrayList arrayList = new ArrayList();
            ConfigEntity m23866f3 = C5354k.m23866f();
            Integer valueOf3 = (m23866f3 == null || (wintick = m23866f3.getWintick()) == null) ? null : Integer.valueOf(wintick.getMax_money());
            C7234l.m30615c(valueOf3);
            int intValue = valueOf3.intValue();
            ConfigEntity m23866f4 = C5354k.m23866f();
            Integer valueOf4 = (m23866f4 == null || (wintick2 = m23866f4.getWintick()) == null) ? null : Integer.valueOf(wintick2.getMin_money());
            C7234l.m30615c(valueOf4);
            int intValue2 = valueOf4.intValue();
            ConfigEntity m23866f5 = C5354k.m23866f();
            if (m23866f5 != null && (wintick3 = m23866f5.getWintick()) != null && (games = wintick3.getGames()) != null) {
                for (String str2 : games) {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append('1');
                        C7256c c7256c = new C7256c(5, 9);
                        AbstractC7249c.C7250a c7250a = AbstractC7249c.f26359b;
                        m30692f = C7260f.m30692f(c7256c, c7250a);
                        sb2.append(m30692f);
                        m30692f2 = C7260f.m30692f(new C7256c(5, 9), c7250a);
                        sb2.append(m30692f2);
                        sb2.append("****");
                        m30692f3 = C7260f.m30692f(new C7256c(0, 9), c7250a);
                        sb2.append(m30692f3);
                        m30692f4 = C7260f.m30692f(new C7256c(0, 9), c7250a);
                        sb2.append(m30692f4);
                        m30692f5 = C7260f.m30692f(new C7256c(0, 9), c7250a);
                        sb2.append(m30692f5);
                        m30692f6 = C7260f.m30692f(new C7256c(0, 9), c7250a);
                        sb2.append(m30692f6);
                        sb = sb2.toString();
                        m30694h = C7260f.m30694h(intValue2, intValue);
                        m30692f7 = C7260f.m30692f(m30694h, c7250a);
                        valueOf = String.valueOf(m30692f7);
                        str = str2.toString();
                        m23866f = C5354k.m23866f();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (m23866f != null && (wintick4 = m23866f.getWintick()) != null) {
                        valueOf2 = Integer.valueOf(wintick4.getUrl_type());
                        C7234l.m30615c(valueOf2);
                        int intValue3 = valueOf2.intValue();
                        m23866f2 = C5354k.m23866f();
                        if (m23866f2 != null && (wintick5 = m23866f2.getWintick()) != null) {
                            url = wintick5.getUrl();
                            arrayList.add(new WinNewEntity(sb, valueOf, str, intValue3, url));
                        }
                        url = null;
                        arrayList.add(new WinNewEntity(sb, valueOf, str, intValue3, url));
                    }
                    valueOf2 = null;
                    C7234l.m30615c(valueOf2);
                    int intValue32 = valueOf2.intValue();
                    m23866f2 = C5354k.m23866f();
                    if (m23866f2 != null) {
                        url = wintick5.getUrl();
                        arrayList.add(new WinNewEntity(sb, valueOf, str, intValue32, url));
                    }
                    url = null;
                    arrayList.add(new WinNewEntity(sb, valueOf, str, intValue32, url));
                }
            }
            Collections.shuffle(arrayList);
            C5354k.m23883x(arrayList);
        }
    }

    /* renamed from: w */
    private final void m24406w() {
        if (ApplicationC5319b.f20658h.mo12199b() != null) {
            m24400q();
        } else {
            m24409z();
        }
    }

    /* renamed from: x */
    private final void m24407x() {
        ConfigEntity configEntity = this.f20999b;
        if (configEntity != null) {
            List<Advertisment> start_page = configEntity == null ? null : configEntity.getStart_page();
            if (start_page != null && start_page.size() > 0) {
                AbstractC5533e abstractC5533e = this.f20998a;
                if (abstractC5533e == null) {
                    return;
                }
                abstractC5533e.mo21198W(start_page);
                return;
            }
        }
        mo21132F();
    }

    /* renamed from: y */
    private final void m24408y() {
        ConfigEntity configEntity = this.f20999b;
        if (configEntity != null) {
            ApplicationC5319b.f20658h.mo12216r(configEntity == null ? null : configEntity.getInit_loading_tips());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.String] */
    /* renamed from: z */
    public final void m24409z() {
        if (!UMConfigure.getInitStatus() || TextUtils.isEmpty(DeviceConfig.getAndroidId(ApplicationC5319b.f20658h))) {
            C1441g.f6854a.mo6766b("deviceid-initUsers-sleep", C1448l.m7389a());
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.limit.cache.g.d
                @Override // java.lang.Runnable
                public final void run() {
                    C5485i.m24382A(C5485i.this);
                }
            }, 2000L);
        } else if (this.f21003f) {
        } else {
            this.f21003f = true;
            String m7389a = C1448l.m7389a();
            C1441g.C1442a c1442a = C1441g.f6854a;
            c1442a.mo6766b("deviceid-initUsers", m7389a);
            if (this.f20998a == null || ApplicationC5319b.f20658h.mo12199b() != null) {
                m24397l();
                return;
            }
            c1442a.mo6766b("deviceid-initUsers-initVisitor", m7389a);
            C7240q c7240q = new C7240q();
            c7240q.f26353a = "";
            try {
                c7240q.f26353a = C5526y.f21069a.mo21177b();
            } catch (Exception e) {
                C1441g.f6854a.mo6765a(e.toString());
            }
            String m24459i = C5508k.m24459i();
            String m24458h = C5508k.m24458h(m24459i);
            C5456i.m24297b().mo21016T(m7389a, (String) c7240q.f26353a, m24459i, m24458h).mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20998a)).mo24598d(new C5492g(m7389a, c7240q, m24459i, m24458h, this.f20998a));
        }
    }

    /* renamed from: B */
    public void mo21131B() {
        C5352i.m23825c((Activity) this.f20998a);
        Activity activity = (Activity) this.f20998a;
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    /* renamed from: F */
    public final void mo21132F() {
        mo21131B();
    }

    /* renamed from: G */
    public void mo21133G() {
        this.f21000c = false;
        m24399n();
    }

    /* renamed from: H */
    public final void mo21134H(boolean z) {
        this.f21003f = z;
    }

    /* renamed from: I */
    public final void mo21135I(int i) {
        this.f21001d = i;
    }

    /* renamed from: o */
    public final HashMap<String, String> mo21136o() {
        return this.f21002e;
    }

    /* renamed from: p */
    public final int mo21137p() {
        return this.f21001d;
    }
}
