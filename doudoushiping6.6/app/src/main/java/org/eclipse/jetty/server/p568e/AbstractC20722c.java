package org.eclipse.jetty.server.p568e;

import java.io.File;
import java.security.Security;
import javax.net.ssl.SSLContext;
import org.eclipse.jetty.server.AbstractC20741h;
import org.eclipse.jetty.util.p577f.C20932c;

/* renamed from: org.eclipse.jetty.server.e.c */
/* loaded from: classes.dex */
public interface AbstractC20722c extends AbstractC20741h {
    @Deprecated

    /* renamed from: a */
    public static final String f64461a;
    @Deprecated

    /* renamed from: b */
    public static final String f64462b;
    @Deprecated

    /* renamed from: c */
    public static final String f64463c;
    @Deprecated

    /* renamed from: d */
    public static final String f64464d = "org.eclipse.jetty.ssl.keypassword";
    @Deprecated

    /* renamed from: e */
    public static final String f64465e = "org.eclipse.jetty.ssl.password";

    @Deprecated
    /* renamed from: a */
    void mo4677a(SSLContext sSLContext);

    @Deprecated
    /* renamed from: a */
    void mo4675a(boolean z);

    @Deprecated
    /* renamed from: a */
    void mo4674a(String[] strArr);

    @Deprecated
    boolean aa_();

    @Deprecated
    String ab_();

    @Deprecated
    String ac_();

    @Deprecated
    boolean ad_();

    @Deprecated
    String ae_();

    @Deprecated
    String af_();

    @Deprecated
    String ag_();

    @Deprecated
    String ah_();

    @Deprecated
    String ai_();

    @Deprecated
    String aj_();

    @Deprecated
    SSLContext ak_();

    /* renamed from: b */
    C20932c mo4670b();

    @Deprecated
    /* renamed from: b */
    void mo4669b(String[] strArr);

    @Deprecated
    /* renamed from: b_ */
    void mo4668b_(boolean z);

    @Deprecated
    /* renamed from: d */
    void mo4667d(boolean z);

    @Deprecated
    /* renamed from: e_ */
    void mo4666e_(String str);

    @Deprecated
    /* renamed from: f */
    String[] mo4665f();

    @Deprecated
    /* renamed from: f_ */
    void mo4664f_(String str);

    @Deprecated
    /* renamed from: g_ */
    void mo4663g_(String str);

    @Deprecated
    /* renamed from: h */
    String[] mo4662h();

    @Deprecated
    /* renamed from: h_ */
    void mo4661h_(String str);

    @Deprecated
    /* renamed from: i_ */
    void mo4660i_(String str);

    @Deprecated
    /* renamed from: j_ */
    void mo4659j_(String str);

    @Deprecated
    /* renamed from: k */
    String mo4658k();

    @Deprecated
    /* renamed from: k_ */
    void mo4657k_(String str);

    @Deprecated
    /* renamed from: l */
    void mo4656l(String str);

    @Deprecated
    /* renamed from: l_ */
    void mo4655l_(String str);

    @Deprecated
    /* renamed from: m */
    void mo4654m(String str);

    @Deprecated
    /* renamed from: m_ */
    void mo4653m_(String str);

    @Deprecated
    /* renamed from: n_ */
    void mo4651n_(String str);

    @Deprecated
    /* renamed from: r */
    boolean mo4650r();

    static {
        String str = "SunX509";
        f64461a = Security.getProperty("ssl.KeyManagerFactory.algorithm") == null ? str : Security.getProperty("ssl.KeyManagerFactory.algorithm");
        if (Security.getProperty("ssl.TrustManagerFactory.algorithm") != null) {
            str = Security.getProperty("ssl.TrustManagerFactory.algorithm");
        }
        f64462b = str;
        f64463c = System.getProperty("user.home") + File.separator + ".keystore";
    }
}
