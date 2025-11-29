package com.amazonaws.auth;

import com.alipay.sdk.util.C2794j;
import com.amazonaws.AmazonClientException;
import com.amazonaws.Request;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.util.AwsHostNameUtils;
import com.amazonaws.util.BinaryUtils;
import com.amazonaws.util.DateUtils;
import com.amazonaws.util.HttpUtils;
import com.amazonaws.util.StringUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;

/* loaded from: classes2.dex */
public class AWS4Signer extends AbstractAWSSigner implements Presigner, RegionAwareSigner, ServiceAwareSigner {

    /* renamed from: a */
    protected static final String f5954a = "AWS4-HMAC-SHA256";

    /* renamed from: b */
    protected static final String f5955b = "aws4_request";

    /* renamed from: g */
    protected static final Log f5956g = LogFactory.m65837a(AWS4Signer.class);

    /* renamed from: i */
    private static final String f5957i = "yyyyMMdd";

    /* renamed from: j */
    private static final String f5958j = "yyyyMMdd'T'HHmmss'Z'";

    /* renamed from: k */
    private static final long f5959k = 1000;

    /* renamed from: l */
    private static final long f5960l = 604800;

    /* renamed from: c */
    protected String f5961c;

    /* renamed from: d */
    protected String f5962d;

    /* renamed from: e */
    protected Date f5963e;

    /* renamed from: f */
    protected boolean f5964f;

    /* renamed from: a */
    protected void mo63340a(Request<?> request, HeaderSigningResult headerSigningResult) {
    }

    public AWS4Signer() {
        this(true);
    }

    public AWS4Signer(boolean z) {
        this.f5964f = z;
    }

    @Override // com.amazonaws.auth.Signer
    /* renamed from: a */
    public void mo63263a(Request<?> request, AWSCredentials aWSCredentials) {
        if (!(aWSCredentials instanceof AnonymousAWSCredentials)) {
            AWSCredentials a = m66257a(aWSCredentials);
            if (a instanceof AWSSessionCredentials) {
                mo63261a(request, (AWSSessionCredentials) a);
            }
            m66281d(request);
            long c = m66283c(request);
            String b = m66287b(c);
            String b2 = m66285b(request, b);
            String e = mo63339e(request);
            String a2 = m66294a(c);
            request.mo66330a("X-Amz-Date", a2);
            if (request.mo66326b().get("x-amz-content-sha256") != null && "required".equals(request.mo66326b().get("x-amz-content-sha256"))) {
                request.mo66330a("x-amz-content-sha256", e);
            }
            HeaderSigningResult a3 = m66291a(request, b, a2, f5954a, e, a);
            request.mo66330a("Authorization", "AWS4-HMAC-SHA256 " + ("Credential=" + (a.mo66164a() + "/" + b2)) + ", " + ("SignedHeaders=" + m66286b(request)) + ", " + ("Signature=" + BinaryUtils.m61970a(a3.m66277d())));
            mo63340a(request, a3);
        }
    }

    @Override // com.amazonaws.auth.ServiceAwareSigner
    /* renamed from: a */
    public void mo66154a(String str) {
        this.f5961c = str;
    }

    @Override // com.amazonaws.auth.RegionAwareSigner
    /* renamed from: b */
    public void mo66168b(String str) {
        this.f5962d = str;
    }

    @Override // com.amazonaws.auth.AbstractAWSSigner
    /* renamed from: a */
    protected void mo63261a(Request<?> request, AWSSessionCredentials aWSSessionCredentials) {
        request.mo66330a(Headers.f8300x, aWSSessionCredentials.mo66161d());
    }

    /* renamed from: a */
    protected String m66289a(URI uri) {
        String str = this.f5962d;
        return str != null ? str : AwsHostNameUtils.m61991a(uri.getHost(), this.f5961c);
    }

    /* renamed from: b */
    protected String m66284b(URI uri) {
        String str = this.f5961c;
        return str != null ? str : AwsHostNameUtils.m61988b(uri);
    }

    /* renamed from: a */
    void m66288a(Date date) {
        this.f5963e = date;
    }

    /* renamed from: a */
    protected String m66293a(Request<?> request) {
        ArrayList<String> arrayList = new ArrayList();
        arrayList.addAll(request.mo66326b().keySet());
        Collections.sort(arrayList, String.CASE_INSENSITIVE_ORDER);
        StringBuilder sb = new StringBuilder();
        for (String str : arrayList) {
            if (m66282c(str)) {
                String replaceAll = StringUtils.m61888d(str).replaceAll("\\s+", ConstantUtils.PLACEHOLDER_STR_ONE);
                String str2 = request.mo66326b().get(str);
                sb.append(replaceAll);
                sb.append(C16737c.f52579I);
                if (str2 != null) {
                    sb.append(str2.replaceAll("\\s+", ConstantUtils.PLACEHOLDER_STR_ONE));
                }
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    protected String m66286b(Request<?> request) {
        ArrayList<String> arrayList = new ArrayList();
        arrayList.addAll(request.mo66326b().keySet());
        Collections.sort(arrayList, String.CASE_INSENSITIVE_ORDER);
        StringBuilder sb = new StringBuilder();
        for (String str : arrayList) {
            if (m66282c(str)) {
                if (sb.length() > 0) {
                    sb.append(C2794j.f5764b);
                }
                sb.append(StringUtils.m61888d(str));
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    protected String m66292a(Request<?> request, String str) {
        String a = HttpUtils.m61943a(request.mo66318f().getPath(), request.mo66322c());
        String str2 = request.mo66319e().toString() + "\n" + m66253a(a, this.f5964f) + "\n" + m66243g(request) + "\n" + m66293a(request) + "\n" + m66286b(request) + "\n" + str;
        f5956g.mo65850b("AWS4 Canonical Request: '\"" + str2 + "\"");
        return str2;
    }

    /* renamed from: a */
    protected String m66290a(String str, String str2, String str3, String str4) {
        String str5 = str + "\n" + str2 + "\n" + str3 + "\n" + BinaryUtils.m61970a(m66245d(str4));
        f5956g.mo65850b("AWS4 String to Sign: '\"" + str5 + "\"");
        return str5;
    }

    /* renamed from: a */
    protected final HeaderSigningResult m66291a(Request<?> request, String str, String str2, String str3, String str4, AWSCredentials aWSCredentials) {
        String a = m66289a(request.mo66318f());
        String b = m66284b(request.mo66318f());
        String str5 = str + "/" + a + "/" + b + "/" + f5955b;
        String a2 = m66290a(str3, str2, str5, m66292a(request, str4));
        byte[] a3 = m66252a(f5955b, m66252a(b, m66252a(a, m66252a(str, ("AWS4" + aWSCredentials.mo66163b()).getBytes(StringUtils.f9201a), SigningAlgorithm.HmacSHA256), SigningAlgorithm.HmacSHA256), SigningAlgorithm.HmacSHA256), SigningAlgorithm.HmacSHA256);
        return new HeaderSigningResult(str2, str5, a3, m66248a(a2.getBytes(StringUtils.f9201a), a3, SigningAlgorithm.HmacSHA256));
    }

    /* renamed from: a */
    protected final String m66294a(long j) {
        return DateUtils.m61954a("yyyyMMdd'T'HHmmss'Z'", new Date(j));
    }

    /* renamed from: b */
    protected final String m66287b(long j) {
        return DateUtils.m61954a(f5957i, new Date(j));
    }

    /* renamed from: c */
    protected final long m66283c(Request<?> request) {
        Date a = m66258a(m66236n(request));
        Date date = this.f5963e;
        if (date != null) {
            a = date;
        }
        return a.getTime();
    }

    /* renamed from: d */
    protected void m66281d(Request<?> request) {
        String host = request.mo66318f().getHost();
        if (HttpUtils.m61940a(request.mo66318f())) {
            host = host + C16737c.f52579I + request.mo66318f().getPort();
        }
        request.mo66330a("Host", host);
    }

    /* renamed from: b */
    protected String m66285b(Request<?> request, String str) {
        String a = m66289a(request.mo66318f());
        String b = m66284b(request.mo66318f());
        return str + "/" + a + "/" + b + "/" + f5955b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public String mo63339e(Request<?> request) {
        InputStream l = m66238l(request);
        l.mark(-1);
        String a = BinaryUtils.m61970a(m66256a(l));
        try {
            l.reset();
            return a;
        } catch (IOException e) {
            throw new AmazonClientException("Unable to reset stream after calculating AWS4 signature", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public static class HeaderSigningResult {

        /* renamed from: a */
        private final String f5965a;

        /* renamed from: b */
        private final String f5966b;

        /* renamed from: c */
        private final byte[] f5967c;

        /* renamed from: d */
        private final byte[] f5968d;

        public HeaderSigningResult(String str, String str2, byte[] bArr, byte[] bArr2) {
            this.f5965a = str;
            this.f5966b = str2;
            this.f5967c = bArr;
            this.f5968d = bArr2;
        }

        /* renamed from: a */
        public String m66280a() {
            return this.f5965a;
        }

        /* renamed from: b */
        public String m66279b() {
            return this.f5966b;
        }

        /* renamed from: c */
        public byte[] m66278c() {
            byte[] bArr = this.f5967c;
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }

        /* renamed from: d */
        public byte[] m66277d() {
            byte[] bArr = this.f5968d;
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }
    }

    @Override // com.amazonaws.auth.Presigner
    /* renamed from: a */
    public void mo66175a(Request<?> request, AWSCredentials aWSCredentials, Date date) {
        if (!(aWSCredentials instanceof AnonymousAWSCredentials)) {
            long time = date != null ? (date.getTime() - System.currentTimeMillis()) / 1000 : 604800L;
            if (time <= f5960l) {
                m66281d(request);
                AWSCredentials a = m66257a(aWSCredentials);
                if (a instanceof AWSSessionCredentials) {
                    request.mo66324b("X-Amz-Security-Token", ((AWSSessionCredentials) a).mo66161d());
                }
                long c = m66283c(request);
                String b = m66287b(c);
                String a2 = m66294a(c);
                request.mo66324b("X-Amz-Algorithm", f5954a);
                request.mo66324b("X-Amz-Date", a2);
                request.mo66324b("X-Amz-SignedHeaders", m66286b(request));
                request.mo66324b("X-Amz-Expires", Long.toString(time));
                request.mo66324b("X-Amz-Credential", a.mo66164a() + "/" + m66285b(request, b));
                request.mo66324b("X-Amz-Signature", BinaryUtils.m61970a(m66291a(request, b, a2, f5954a, mo63338f(request), a).m66277d()));
                return;
            }
            throw new AmazonClientException("Requests that are pre-signed by SigV4 algorithm are valid for at most 7 days. The expiration date set on the current request [" + m66294a(date.getTime()) + "] has exceeded this limit.");
        }
    }

    /* renamed from: f */
    protected String mo63338f(Request<?> request) {
        return mo63339e(request);
    }

    /* renamed from: c */
    boolean m66282c(String str) {
        return "date".equalsIgnoreCase(str) || "Content-MD5".equalsIgnoreCase(str) || "host".equalsIgnoreCase(str) || str.startsWith("x-amz") || str.startsWith("X-Amz");
    }
}
