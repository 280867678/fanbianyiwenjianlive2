package p063c.p099g.p100a;

import java.io.File;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.TrustManager;
import p063c.p099g.p100a.p101t.AbstractC1499a;
import p063c.p099g.p100a.p101t.AbstractC1501c;
import p063c.p099g.p100a.p102u.AbstractC1511b;
import p063c.p099g.p100a.p103v.AbstractC1514c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.g.a.c */
/* loaded from: classes.dex */
public class C1473c {

    /* renamed from: a */
    public final File f6900a;

    /* renamed from: b */
    public final AbstractC1501c f6901b;

    /* renamed from: c */
    public final AbstractC1499a f6902c;

    /* renamed from: d */
    public final AbstractC1514c f6903d;

    /* renamed from: e */
    public final AbstractC1511b f6904e;

    /* renamed from: f */
    public final HostnameVerifier f6905f;

    /* renamed from: g */
    public final TrustManager[] f6906g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1473c(File file, AbstractC1501c abstractC1501c, AbstractC1499a abstractC1499a, AbstractC1514c abstractC1514c, AbstractC1511b abstractC1511b, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this.f6900a = file;
        this.f6901b = abstractC1501c;
        this.f6902c = abstractC1499a;
        this.f6903d = abstractC1514c;
        this.f6904e = abstractC1511b;
        this.f6905f = hostnameVerifier;
        this.f6906g = trustManagerArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public File mo6803a(String str) {
        return new File(this.f6900a, this.f6901b.mo6851a(str));
    }
}
