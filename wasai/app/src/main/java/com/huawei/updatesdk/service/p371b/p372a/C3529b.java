package com.huawei.updatesdk.service.p371b.p372a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p354a.p359c.AbstractC3500d;
import com.huawei.updatesdk.p353a.p354a.p359c.AbstractC3503g;
import com.huawei.updatesdk.p353a.p354a.p359c.C3485a;
import com.huawei.updatesdk.p353a.p354a.p359c.p360a.C3486a;
import com.huawei.updatesdk.p353a.p354a.p359c.p360a.C3489b;
import com.huawei.updatesdk.p353a.p363b.p364a.C3504a;
import com.huawei.updatesdk.p353a.p363b.p368d.p369a.AbstractC3515b;
import com.huawei.updatesdk.service.p370a.C3523a;
import com.huawei.updatesdk.service.p370a.C3525c;
import com.huawei.updatesdk.service.p377f.C3553b;
import com.huawei.updatesdk.service.p377f.C3554c;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: com.huawei.updatesdk.service.b.a.b */
/* loaded from: classes.dex */
public class C3529b extends C3525c {

    /* renamed from: a */
    private String f16529a;

    /* renamed from: b */
    private String f16530b;

    /* renamed from: c */
    private String f16531c;

    /* renamed from: d */
    private String f16532d;

    /* renamed from: e */
    private String f16533e;

    /* renamed from: f */
    private int f16534f;

    /* renamed from: g */
    private String f16535g;

    /* renamed from: h */
    private int f16536h;

    /* renamed from: i */
    private String f16537i;

    /* renamed from: o */
    private C3530a f16543o;

    /* renamed from: p */
    private String f16544p;

    /* renamed from: r */
    private int f16546r;

    /* renamed from: s */
    private C3486a f16547s;

    /* renamed from: t */
    private String f16548t;

    /* renamed from: j */
    private int f16538j = 0;

    /* renamed from: k */
    private int f16539k = 0;

    /* renamed from: l */
    private int f16540l = 0;

    /* renamed from: m */
    private int f16541m = 0;

    /* renamed from: n */
    private int f16542n = 1;

    /* renamed from: q */
    private int f16545q = 0;

    /* renamed from: com.huawei.updatesdk.service.b.a.b$a */
    /* loaded from: classes.dex */
    public static class C3530a extends AbstractC3515b {

        /* renamed from: a */
        private List<C3531b> f16549a;

        /* renamed from: b */
        public void m7532b(List<C3531b> list) {
            this.f16549a = list;
        }
    }

    /* renamed from: com.huawei.updatesdk.service.b.a.b$b */
    /* loaded from: classes.dex */
    public static class C3531b extends AbstractC3515b {

        /* renamed from: a */
        private String f16550a;

        /* renamed from: b */
        private String f16551b;

        /* renamed from: c */
        private int f16552c;

        /* renamed from: d */
        private String f16553d;

        /* renamed from: e */
        private String f16554e;

        /* renamed from: f */
        private int f16555f;

        /* renamed from: g */
        private int f16556g;

        /* renamed from: h */
        private int f16557h;

        public C3531b() {
        }

        public C3531b(PackageInfo packageInfo) {
            this.f16550a = packageInfo.packageName;
            this.f16552c = packageInfo.versionCode;
            this.f16553d = packageInfo.versionName == null ? "null" : packageInfo.versionName;
            this.f16555f = packageInfo.applicationInfo.targetSdkVersion;
            this.f16556g = C3529b.m7548b(packageInfo);
            this.f16557h = C3554c.m7463b(this.f16550a);
            if (packageInfo.signatures != null) {
                String c = AbstractC3503g.m7695c(C3485a.m7776a(AbstractC3503g.m7694d(packageInfo.signatures[0].toCharsString())));
                if (!TextUtils.isEmpty(c)) {
                    this.f16554e = c.toLowerCase(Locale.getDefault());
                }
            }
            String str = "packagekey" + this.f16550a;
            String str2 = "fileshakey" + this.f16550a;
            if (TextUtils.isEmpty(packageInfo.applicationInfo.sourceDir)) {
                this.f16551b = null;
                C3523a.m7603a().m7594d(str);
                C3523a.m7603a().m7594d(str2);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(packageInfo.lastUpdateTime);
            sb.append(packageInfo.versionCode);
            sb.append(this.f16550a);
            boolean z = !TextUtils.equals(sb.toString(), C3523a.m7603a().m7596c(str));
            if (z) {
                C3523a.m7603a().m7600a(str, sb.toString());
            }
            String c2 = C3523a.m7603a().m7596c(str2);
            if (TextUtils.isEmpty(c2) || z) {
                c2 = AbstractC3500d.m7706a(packageInfo.applicationInfo.sourceDir, "SHA-256");
                C3523a.m7603a().m7600a(str2, c2);
            }
            this.f16551b = c2;
        }
    }

    public C3529b() {
        Context b = C3504a.m7692a().m7690b();
        m7641b("client.updateCheck");
        m7640c("1.2");
        m7542f(C3489b.m7754e());
        m7586d(C3489b.m7760b());
        m7539h(C3489b.m7746i(b));
        m7538i(C3489b.m7767a());
        m7537j(Build.MODEL);
        m7540g(C3489b.m7766a(b));
        m7545e(C3489b.m7751f(b));
        m7543f(C3489b.m7753e(b) ? 1 : 0);
        m7536k(C3489b.m7755d(b));
        m7535l(C3504a.m7692a().m7690b().getPackageName());
        m7541g(C3553b.m7475a().m7473b());
        m7534m(C3523a.m7603a().m7599b());
        m7547c(C3489b.m7752f().m7750g());
        m7546d(C3489b.m7752f().m7748h());
        this.f16547s = new C3486a.C3488a(b).m7769a(true).m7770a();
        m7533n(C3489b.m7747h(b));
    }

    /* renamed from: a */
    public static C3529b m7550a(List<PackageInfo> list) {
        C3529b bVar = new C3529b();
        C3530a aVar = new C3530a();
        bVar.m7551a(aVar);
        ArrayList arrayList = new ArrayList();
        aVar.m7532b((List<C3531b>) arrayList);
        for (PackageInfo packageInfo : list) {
            arrayList.add(new C3531b(packageInfo));
        }
        return bVar;
    }

    /* renamed from: a */
    private static boolean m7553a(ApplicationInfo applicationInfo) {
        String str;
        StringBuilder sb;
        String str2;
        int i = applicationInfo.flags;
        Integer a = C3554c.m7470a();
        if (a != null && (i & a.intValue()) != 0) {
            return true;
        }
        Field b = C3554c.m7465b();
        if (b == null) {
            return false;
        }
        try {
            return (b.getInt(applicationInfo) & NTLMConstants.FLAG_UNIDENTIFIED_8) != 0;
        } catch (IllegalAccessException e) {
            str2 = "UpgradeRequest";
            sb = new StringBuilder();
            sb.append("can not get hwflags");
            str = e.toString();
            sb.append(str);
            C3484a.m7781a(str2, sb.toString());
            return false;
        } catch (IllegalArgumentException e2) {
            str2 = "UpgradeRequest";
            sb = new StringBuilder();
            sb.append("can not get hwflags");
            str = e2.toString();
            sb.append(str);
            C3484a.m7781a(str2, sb.toString());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static int m7548b(PackageInfo packageInfo) {
        if ((packageInfo.applicationInfo.flags & 1) == 0) {
            return 0;
        }
        return m7553a(packageInfo.applicationInfo) ? 1 : 2;
    }

    /* renamed from: e */
    public static C3529b m7544e(String str) {
        PackageInfo packageInfo = new PackageInfo();
        packageInfo.packageName = str;
        packageInfo.versionName = "1.0";
        packageInfo.versionCode = 1;
        ApplicationInfo applicationInfo = new ApplicationInfo();
        applicationInfo.targetSdkVersion = 19;
        packageInfo.applicationInfo = applicationInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(packageInfo);
        C3529b a = m7550a(arrayList);
        a.m7549b(1);
        return a;
    }

    /* renamed from: a */
    public void m7554a(int i) {
        this.f16540l = i;
    }

    /* renamed from: a */
    public void m7551a(C3530a aVar) {
        this.f16543o = aVar;
    }

    /* renamed from: b */
    public void m7549b(int i) {
        this.f16541m = i;
    }

    /* renamed from: c */
    public void m7547c(int i) {
        this.f16545q = i;
    }

    /* renamed from: d */
    public void m7546d(int i) {
        this.f16546r = i;
    }

    /* renamed from: e */
    public void m7545e(int i) {
        this.f16534f = i;
    }

    /* renamed from: f */
    public void m7543f(int i) {
        this.f16536h = i;
    }

    /* renamed from: f */
    public void m7542f(String str) {
        this.f16529a = str;
    }

    /* renamed from: g */
    public void m7541g(int i) {
        this.f16539k = i;
    }

    /* renamed from: g */
    public void m7540g(String str) {
        this.f16530b = str;
    }

    /* renamed from: h */
    public void m7539h(String str) {
        this.f16531c = str;
    }

    /* renamed from: i */
    public void m7538i(String str) {
        this.f16532d = str;
    }

    /* renamed from: j */
    public void m7537j(String str) {
        this.f16533e = str;
    }

    /* renamed from: k */
    public void m7536k(String str) {
        this.f16535g = str;
    }

    /* renamed from: l */
    public void m7535l(String str) {
        this.f16537i = str;
    }

    /* renamed from: m */
    public void m7534m(String str) {
        this.f16544p = str;
    }

    /* renamed from: n */
    public void m7533n(String str) {
        this.f16548t = str;
    }
}
