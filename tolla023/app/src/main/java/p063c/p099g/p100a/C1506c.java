package p063c.p099g.p100a;

import java.io.File;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.TrustManager;
import p063c.p099g.p100a.p101t.AbstractC1532a;
import p063c.p099g.p100a.p101t.AbstractC1534c;
import p063c.p099g.p100a.p102u.AbstractC1544b;
import p063c.p099g.p100a.p103v.AbstractC1547c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.g.a.c */
/* loaded from: classes.dex */
public class C1506c {

    /* renamed from: a */
    public final File f6911a;

    /* renamed from: b */
    public final AbstractC1534c f6912b;

    /* renamed from: c */
    public final AbstractC1532a f6913c;

    /* renamed from: d */
    public final AbstractC1547c f6914d;

    /* renamed from: e */
    public final AbstractC1544b f6915e;

    /* renamed from: f */
    public final HostnameVerifier f6916f;

    /* renamed from: g */
    public final TrustManager[] f6917g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1506c(File file, AbstractC1534c abstractC1534c, AbstractC1532a abstractC1532a, AbstractC1547c abstractC1547c, AbstractC1544b abstractC1544b, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this.f6911a = file;
        this.f6912b = abstractC1534c;
        this.f6913c = abstractC1532a;
        this.f6914d = abstractC1547c;
        this.f6915e = abstractC1544b;
        this.f6916f = hostnameVerifier;
        this.f6917g = trustManagerArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public File m21608a(String str) {
        return new File(this.f6911a, this.f6912b.mo21485a(str));
    }
}
