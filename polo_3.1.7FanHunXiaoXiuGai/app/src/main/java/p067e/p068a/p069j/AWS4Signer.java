package p067e.p068a.p069j;

import com.amazonaws.AmazonClientException;
import com.amazonaws.auth.SigningAlgorithm;
import com.amazonaws.logging.LogFactory;
import com.lzy.okgo.cookie.SerializableCookie;
import com.lzy.okgo.model.Progress;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import p067e.p068a.Request;
import p067e.p068a.p075o.Log;
import p067e.p068a.p097w.AwsHostNameUtils;
import p067e.p068a.p097w.BinaryUtils;
import p067e.p068a.p097w.DateUtils;
import p067e.p068a.p097w.HttpUtils;
import p067e.p068a.p097w.StringUtils;

/* renamed from: e.a.j.b */
/* loaded from: classes.dex */
public class AWS4Signer extends AbstractAWSSigner implements ServiceAwareSigner, RegionAwareSigner, Presigner {

    /* renamed from: f */
    public static final Log f11761f = LogFactory.m21444a(AWS4Signer.class);

    /* renamed from: b */
    public String f11762b;

    /* renamed from: c */
    public String f11763c;

    /* renamed from: d */
    public Date f11764d;

    /* renamed from: e */
    public boolean f11765e;

    /* compiled from: AWS4Signer.java */
    /* renamed from: e.a.j.b$a */
    /* loaded from: classes.dex */
    public static class C3913a {

        /* renamed from: a */
        public final String f11766a;

        /* renamed from: b */
        public final String f11767b;

        /* renamed from: c */
        public final byte[] f11768c;

        /* renamed from: d */
        public final byte[] f11769d;

        public C3913a(String str, String str2, byte[] bArr, byte[] bArr2) {
            this.f11766a = str;
            this.f11767b = str2;
            this.f11768c = bArr;
            this.f11769d = bArr2;
        }

        /* renamed from: a */
        public String m10944a() {
            return this.f11766a;
        }

        /* renamed from: b */
        public byte[] m10943b() {
            byte[] bArr = this.f11768c;
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }

        /* renamed from: c */
        public String m10942c() {
            return this.f11767b;
        }

        /* renamed from: d */
        public byte[] m10941d() {
            byte[] bArr = this.f11769d;
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }
    }

    public AWS4Signer() {
        this(true);
    }

    /* renamed from: a */
    public void mo10620a(Request<?> fVar, C3913a aVar) {
    }

    @Override // p067e.p068a.p069j.Signer
    /* renamed from: a */
    public void mo10580a(Request<?> fVar, AWSCredentials cVar) {
        AWSCredentials a = m10937a(cVar);
        if (a instanceof AWSSessionCredentials) {
            m10957a(fVar, (AWSSessionCredentials) a);
        }
        m10948g(fVar);
        long j = m10946j(fVar);
        String a2 = m10958a(j);
        String b = m10952b(fVar, a2);
        String h = mo10619h(fVar);
        String b2 = m10953b(j);
        fVar.mo10976b("X-Amz-Date", b2);
        if (fVar.getHeaders().get("x-amz-content-sha256") != null && "required".equals(fVar.getHeaders().get("x-amz-content-sha256"))) {
            fVar.mo10976b("x-amz-content-sha256", h);
        }
        C3913a a3 = m10955a(fVar, a2, b2, "AWS4-HMAC-SHA256", h, a);
        fVar.mo10976b(HttpConstants.Header.AUTHORIZATION, "AWS4-HMAC-SHA256 " + ("Credential=" + (a.mo10908a() + "/" + b)) + ", " + ("SignedHeaders=" + m10945k(fVar)) + ", " + ("Signature=" + BinaryUtils.m10494b(a3.m10941d())));
        mo10620a(fVar, a3);
    }

    @Override // p067e.p068a.p069j.RegionAwareSigner
    /* renamed from: b */
    public void mo10900b(String str) {
        this.f11763c = str;
    }

    /* renamed from: c */
    public String m10950c(URI uri) {
        String str = this.f11762b;
        return str != null ? str : AwsHostNameUtils.m10509a(uri);
    }

    /* renamed from: f */
    public boolean m10949f(String str) {
        return Progress.DATE.equalsIgnoreCase(str) || HttpConstants.Header.CONTENT_MD5.equalsIgnoreCase(str) || SerializableCookie.HOST.equalsIgnoreCase(str) || str.startsWith("x-amz") || str.startsWith("X-Amz");
    }

    /* renamed from: g */
    public void m10948g(Request<?> fVar) {
        String host = fVar.mo10968i().getHost();
        if (HttpUtils.m10481a(fVar.mo10968i())) {
            host = host + ":" + fVar.mo10968i().getPort();
        }
        fVar.mo10976b(HttpConstants.Header.HOST, host);
    }

    /* renamed from: h */
    public String mo10619h(Request<?> fVar) {
        InputStream a = m10938a(fVar);
        a.mark(-1);
        String b = BinaryUtils.m10494b(m10936a(a));
        try {
            a.reset();
            return b;
        } catch (IOException e) {
            throw new AmazonClientException("Unable to reset stream after calculating AWS4 signature", e);
        }
    }

    /* renamed from: i */
    public String m10947i(Request<?> fVar) {
        ArrayList<String> arrayList = new ArrayList();
        arrayList.addAll(fVar.getHeaders().keySet());
        Collections.sort(arrayList, String.CASE_INSENSITIVE_ORDER);
        StringBuilder sb = new StringBuilder();
        for (String str : arrayList) {
            if (m10949f(str)) {
                String replaceAll = StringUtils.m10466a(str).replaceAll("\\s+", ConstantUtils.PLACEHOLDER_STR_ONE);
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

    /* renamed from: j */
    public final long m10946j(Request<?> fVar) {
        Date a = m10939a(m10919f(fVar));
        Date date = this.f11764d;
        if (date != null) {
            a = date;
        }
        return a.getTime();
    }

    /* renamed from: k */
    public String m10945k(Request<?> fVar) {
        ArrayList<String> arrayList = new ArrayList();
        arrayList.addAll(fVar.getHeaders().keySet());
        Collections.sort(arrayList, String.CASE_INSENSITIVE_ORDER);
        StringBuilder sb = new StringBuilder();
        for (String str : arrayList) {
            if (m10949f(str)) {
                if (sb.length() > 0) {
                    sb.append(";");
                }
                sb.append(StringUtils.m10466a(str));
            }
        }
        return sb.toString();
    }

    public AWS4Signer(boolean z) {
        this.f11765e = z;
    }

    /* renamed from: b */
    public String m10951b(URI uri) {
        String str = this.f11763c;
        return str != null ? str : AwsHostNameUtils.m10510a(uri.getHost(), this.f11762b);
    }

    /* renamed from: b */
    public final String m10953b(long j) {
        return DateUtils.m10490a("yyyyMMdd'T'HHmmss'Z'", new Date(j));
    }

    /* renamed from: b */
    public String m10952b(Request<?> fVar, String str) {
        String b = m10951b(fVar.mo10968i());
        String c = m10950c(fVar.mo10968i());
        return str + "/" + b + "/" + c + "/aws4_request";
    }

    @Override // p067e.p068a.p069j.ServiceAwareSigner
    /* renamed from: a */
    public void mo10899a(String str) {
        this.f11762b = str;
    }

    /* renamed from: a */
    public void m10957a(Request<?> fVar, AWSSessionCredentials fVar2) {
        fVar.mo10976b("x-amz-security-token", fVar2.getSessionToken());
    }

    /* renamed from: a */
    public String m10956a(Request<?> fVar, String str) {
        String a = HttpUtils.m10484a(fVar.mo10968i().getPath(), fVar.mo10969h());
        String str2 = fVar.mo10971f().toString() + IOUtils.LINE_SEPARATOR_UNIX + m10934a(a, this.f11765e) + IOUtils.LINE_SEPARATOR_UNIX + m10923d(fVar) + IOUtils.LINE_SEPARATOR_UNIX + m10947i(fVar) + IOUtils.LINE_SEPARATOR_UNIX + m10945k(fVar) + IOUtils.LINE_SEPARATOR_UNIX + str;
        f11761f.mo10792a("AWS4 Canonical Request: '\"" + str2 + "\"");
        return str2;
    }

    /* renamed from: a */
    public String m10954a(String str, String str2, String str3, String str4) {
        String str5 = str + IOUtils.LINE_SEPARATOR_UNIX + str2 + IOUtils.LINE_SEPARATOR_UNIX + str3 + IOUtils.LINE_SEPARATOR_UNIX + BinaryUtils.m10494b(m10922d(str4));
        f11761f.mo10792a("AWS4 String to Sign: '\"" + str5 + "\"");
        return str5;
    }

    /* renamed from: a */
    public final C3913a m10955a(Request<?> fVar, String str, String str2, String str3, String str4, AWSCredentials cVar) {
        String b = m10951b(fVar.mo10968i());
        String c = m10950c(fVar.mo10968i());
        String str5 = str + "/" + b + "/" + c + "/aws4_request";
        String a = m10954a(str3, str2, str5, m10956a(fVar, str4));
        byte[] a2 = m10933a("aws4_request", m10933a(c, m10933a(b, m10933a(str, ("AWS4" + cVar.mo10907b()).getBytes(StringUtils.f12095a), SigningAlgorithm.HmacSHA256), SigningAlgorithm.HmacSHA256), SigningAlgorithm.HmacSHA256), SigningAlgorithm.HmacSHA256);
        return new C3913a(str2, str5, a2, m10928a(a.getBytes(StringUtils.f12095a), a2, SigningAlgorithm.HmacSHA256));
    }

    /* renamed from: a */
    public final String m10958a(long j) {
        return DateUtils.m10490a("yyyyMMdd", new Date(j));
    }
}
