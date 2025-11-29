package p063c.p099g.p100a;

import java.io.File;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.TrustManager;
import p063c.p099g.p100a.p101t.AbstractC1517a;
import p063c.p099g.p100a.p101t.AbstractC1519c;
import p063c.p099g.p100a.p102u.AbstractC1529b;
import p063c.p099g.p100a.p103v.AbstractC1532c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.g.a.c */
/* loaded from: classes.dex */
public class C1491c {

    /* renamed from: a */
    public final File f6906a;

    /* renamed from: b */
    public final AbstractC1519c f6907b;

    /* renamed from: c */
    public final AbstractC1517a f6908c;

    /* renamed from: d */
    public final AbstractC1532c f6909d;

    /* renamed from: e */
    public final AbstractC1529b f6910e;

    /* renamed from: f */
    public final HostnameVerifier f6911f;

    /* renamed from: g */
    public final TrustManager[] f6912g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1491c(File file, AbstractC1519c abstractC1519c, AbstractC1517a abstractC1517a, AbstractC1532c abstractC1532c, AbstractC1529b abstractC1529b, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this.f6906a = file;
        this.f6907b = abstractC1519c;
        this.f6908c = abstractC1517a;
        this.f6909d = abstractC1532c;
        this.f6910e = abstractC1529b;
        this.f6911f = hostnameVerifier;
        this.f6912g = trustManagerArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public File m20578a(String str) {
        return new File(this.f6906a, this.f6907b.mo20455a(str));
    }
}
