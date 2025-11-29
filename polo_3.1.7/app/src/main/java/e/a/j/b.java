package e.a.j;

import com.amazonaws.AmazonClientException;
import com.amazonaws.auth.SigningAlgorithm;
import com.amazonaws.logging.LogFactory;
import com.lzy.okgo.cookie.SerializableCookie;
import com.lzy.okgo.model.Progress;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.util.IOUtils;
import e.a.f;
import e.a.o.c;
import e.a.w.d;
import e.a.w.g;
import e.a.w.m;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;

/* compiled from: AWS4Signer.java */
/* loaded from: classes.dex */
public class b extends g implements t, s, p {

    /* renamed from: f  reason: collision with root package name */
    public static final c f7547f = LogFactory.a(b.class);

    /* renamed from: b  reason: collision with root package name */
    public String f7548b;

    /* renamed from: c  reason: collision with root package name */
    public String f7549c;

    /* renamed from: d  reason: collision with root package name */
    public Date f7550d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f7551e;

    /* compiled from: AWS4Signer.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f7552a;

        /* renamed from: b  reason: collision with root package name */
        public final String f7553b;

        /* renamed from: c  reason: collision with root package name */
        public final byte[] f7554c;

        /* renamed from: d  reason: collision with root package name */
        public final byte[] f7555d;

        public a(String str, String str2, byte[] bArr, byte[] bArr2) {
            this.f7552a = str;
            this.f7553b = str2;
            this.f7554c = bArr;
            this.f7555d = bArr2;
        }

        public String a() {
            return this.f7552a;
        }

        public byte[] b() {
            byte[] bArr = this.f7554c;
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }

        public String c() {
            return this.f7553b;
        }

        public byte[] d() {
            byte[] bArr = this.f7555d;
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }
    }

    public b() {
        this(true);
    }

    public void a(f<?> fVar, a aVar) {
    }

    @Override // e.a.j.u
    public void a(f<?> fVar, c cVar) {
        c a2 = a(cVar);
        if (a2 instanceof f) {
            a(fVar, (f) a2);
        }
        g(fVar);
        long j = j(fVar);
        String a3 = a(j);
        String b2 = b(fVar, a3);
        String h2 = h(fVar);
        String b3 = b(j);
        fVar.b("X-Amz-Date", b3);
        if (fVar.getHeaders().get("x-amz-content-sha256") != null && "required".equals(fVar.getHeaders().get("x-amz-content-sha256"))) {
            fVar.b("x-amz-content-sha256", h2);
        }
        a a4 = a(fVar, a3, b3, "AWS4-HMAC-SHA256", h2, a2);
        fVar.b(HttpConstants.Header.AUTHORIZATION, "AWS4-HMAC-SHA256 " + ("Credential=" + (a2.a() + "/" + b2)) + ", " + ("SignedHeaders=" + k(fVar)) + ", " + ("Signature=" + d.b(a4.d())));
        a(fVar, a4);
    }

    @Override // e.a.j.s
    public void b(String str) {
        this.f7549c = str;
    }

    public String c(URI uri) {
        String str = this.f7548b;
        return str != null ? str : e.a.w.b.a(uri);
    }

    public boolean f(String str) {
        return Progress.DATE.equalsIgnoreCase(str) || HttpConstants.Header.CONTENT_MD5.equalsIgnoreCase(str) || SerializableCookie.HOST.equalsIgnoreCase(str) || str.startsWith("x-amz") || str.startsWith("X-Amz");
    }

    public void g(f<?> fVar) {
        String host = fVar.i().getHost();
        if (g.a(fVar.i())) {
            host = host + ":" + fVar.i().getPort();
        }
        fVar.b(HttpConstants.Header.HOST, host);
    }

    public String h(f<?> fVar) {
        InputStream a2 = a(fVar);
        a2.mark(-1);
        String b2 = d.b(a(a2));
        try {
            a2.reset();
            return b2;
        } catch (IOException e2) {
            throw new AmazonClientException("Unable to reset stream after calculating AWS4 signature", e2);
        }
    }

    public String i(f<?> fVar) {
        ArrayList<String> arrayList = new ArrayList();
        arrayList.addAll(fVar.getHeaders().keySet());
        Collections.sort(arrayList, String.CASE_INSENSITIVE_ORDER);
        StringBuilder sb = new StringBuilder();
        for (String str : arrayList) {
            if (f(str)) {
                String replaceAll = m.a(str).replaceAll("\\s+", ConstantUtils.PLACEHOLDER_STR_ONE);
                String str2 = fVar.getHeaders().get(str);
                sb.append(replaceAll);
                sb.append(":");
                if (str2 != null) {
                    sb.append(str2.replaceAll("\\s+", ConstantUtils.PLACEHOLDER_STR_ONE));
                }
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
        return sb.toString();
    }

    public final long j(f<?> fVar) {
        Date a2 = a(f(fVar));
        Date date = this.f7550d;
        if (date != null) {
            a2 = date;
        }
        return a2.getTime();
    }

    public String k(f<?> fVar) {
        ArrayList<String> arrayList = new ArrayList();
        arrayList.addAll(fVar.getHeaders().keySet());
        Collections.sort(arrayList, String.CASE_INSENSITIVE_ORDER);
        StringBuilder sb = new StringBuilder();
        for (String str : arrayList) {
            if (f(str)) {
                if (sb.length() > 0) {
                    sb.append(";");
                }
                sb.append(m.a(str));
            }
        }
        return sb.toString();
    }

    public b(boolean z) {
        this.f7551e = z;
    }

    public String b(URI uri) {
        String str = this.f7549c;
        return str != null ? str : e.a.w.b.a(uri.getHost(), this.f7548b);
    }

    public final String b(long j) {
        return e.a.w.f.a("yyyyMMdd'T'HHmmss'Z'", new Date(j));
    }

    public String b(f<?> fVar, String str) {
        String b2 = b(fVar.i());
        String c2 = c(fVar.i());
        return str + "/" + b2 + "/" + c2 + "/aws4_request";
    }

    @Override // e.a.j.t
    public void a(String str) {
        this.f7548b = str;
    }

    public void a(f<?> fVar, f fVar2) {
        fVar.b("x-amz-security-token", fVar2.getSessionToken());
    }

    public String a(f<?> fVar, String str) {
        String a2 = g.a(fVar.i().getPath(), fVar.h());
        String str2 = fVar.f().toString() + IOUtils.LINE_SEPARATOR_UNIX + a(a2, this.f7551e) + IOUtils.LINE_SEPARATOR_UNIX + d(fVar) + IOUtils.LINE_SEPARATOR_UNIX + i(fVar) + IOUtils.LINE_SEPARATOR_UNIX + k(fVar) + IOUtils.LINE_SEPARATOR_UNIX + str;
        f7547f.a("AWS4 Canonical Request: '\"" + str2 + "\"");
        return str2;
    }

    public String a(String str, String str2, String str3, String str4) {
        String str5 = str + IOUtils.LINE_SEPARATOR_UNIX + str2 + IOUtils.LINE_SEPARATOR_UNIX + str3 + IOUtils.LINE_SEPARATOR_UNIX + d.b(d(str4));
        f7547f.a("AWS4 String to Sign: '\"" + str5 + "\"");
        return str5;
    }

    public final a a(f<?> fVar, String str, String str2, String str3, String str4, c cVar) {
        String b2 = b(fVar.i());
        String c2 = c(fVar.i());
        String str5 = str + "/" + b2 + "/" + c2 + "/aws4_request";
        String a2 = a(str3, str2, str5, a(fVar, str4));
        byte[] a3 = a("aws4_request", a(c2, a(b2, a(str, ("AWS4" + cVar.b()).getBytes(m.f7853a), SigningAlgorithm.HmacSHA256), SigningAlgorithm.HmacSHA256), SigningAlgorithm.HmacSHA256), SigningAlgorithm.HmacSHA256);
        return new a(str2, str5, a3, a(a2.getBytes(m.f7853a), a3, SigningAlgorithm.HmacSHA256));
    }

    public final String a(long j) {
        return e.a.w.f.a("yyyyMMdd", new Date(j));
    }
}
