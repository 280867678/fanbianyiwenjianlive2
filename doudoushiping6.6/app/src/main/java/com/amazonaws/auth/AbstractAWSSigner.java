package com.amazonaws.auth;

import com.alipay.sdk.p086g.C2773a;
import com.amazonaws.AmazonClientException;
import com.amazonaws.Request;
import com.amazonaws.SDKGlobalConfiguration;
import com.amazonaws.internal.SdkDigestInputStream;
import com.amazonaws.util.Base64;
import com.amazonaws.util.BinaryUtils;
import com.amazonaws.util.HttpUtils;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes2.dex */
public abstract class AbstractAWSSigner implements Signer {

    /* renamed from: b */
    private static final int f5981b = 1024;

    /* renamed from: c */
    private static final int f5982c = 5;

    /* renamed from: d */
    private static final int f5983d = 1000;

    /* renamed from: a */
    private static final ThreadLocal<MessageDigest> f5980a = new ThreadLocal<MessageDigest>() { // from class: com.amazonaws.auth.AbstractAWSSigner.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public MessageDigest initialValue() {
            try {
                return MessageDigest.getInstance(CommonUtils.f55851b);
            } catch (NoSuchAlgorithmException e) {
                throw new AmazonClientException("Unable to get SHA256 Function" + e.getMessage(), e);
            }
        }
    };

    /* renamed from: h */
    public static final String f5984h = BinaryUtils.m61970a(m66255a(""));

    /* renamed from: a */
    protected abstract void mo63261a(Request<?> request, AWSSessionCredentials aWSSessionCredentials);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public String m66254a(String str, String str2, SigningAlgorithm signingAlgorithm) {
        return m66249a(str.getBytes(StringUtils.f9201a), str2, signingAlgorithm);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public String m66249a(byte[] bArr, String str, SigningAlgorithm signingAlgorithm) {
        try {
            return Base64.encodeAsString(m66248a(bArr, str.getBytes(StringUtils.f9201a), signingAlgorithm));
        } catch (Exception e) {
            throw new AmazonClientException("Unable to calculate a request signature: " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public byte[] m66252a(String str, byte[] bArr, SigningAlgorithm signingAlgorithm) {
        try {
            return m66248a(str.getBytes(StringUtils.f9201a), bArr, signingAlgorithm);
        } catch (Exception e) {
            throw new AmazonClientException("Unable to calculate a request signature: " + e.getMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public byte[] m66248a(byte[] bArr, byte[] bArr2, SigningAlgorithm signingAlgorithm) {
        try {
            Mac mac = Mac.getInstance(signingAlgorithm.toString());
            mac.init(new SecretKeySpec(bArr2, signingAlgorithm.toString()));
            return mac.doFinal(bArr);
        } catch (Exception e) {
            throw new AmazonClientException("Unable to calculate a request signature: " + e.getMessage(), e);
        }
    }

    /* renamed from: d */
    public byte[] m66245d(String str) {
        return m66255a(str);
    }

    /* renamed from: a */
    private static byte[] m66255a(String str) {
        try {
            MessageDigest a = m66259a();
            a.update(str.getBytes(StringUtils.f9201a));
            return a.digest();
        } catch (Exception e) {
            throw new AmazonClientException("Unable to compute hash while signing request: " + e.getMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public byte[] m66256a(InputStream inputStream) {
        try {
            SdkDigestInputStream sdkDigestInputStream = new SdkDigestInputStream(inputStream, m66259a());
            while (sdkDigestInputStream.read(new byte[1024]) > -1) {
            }
            return sdkDigestInputStream.getMessageDigest().digest();
        } catch (Exception e) {
            throw new AmazonClientException("Unable to compute hash while signing request: " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public byte[] m66250a(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(CommonUtils.f55851b);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Exception e) {
            throw new AmazonClientException("Unable to compute hash while signing request: " + e.getMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public String m66251a(Map<String, String> map) {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            treeMap.put(HttpUtils.m61941a(entry.getKey(), false), HttpUtils.m61941a(entry.getValue(), false));
        }
        StringBuilder sb = new StringBuilder();
        Iterator it2 = treeMap.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            sb.append((String) entry2.getKey());
            sb.append("=");
            sb.append((String) entry2.getValue());
            if (it2.hasNext()) {
                sb.append(C2773a.f5664b);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public String m66243g(Request<?> request) {
        return HttpUtils.m61945a(request) ? "" : m66251a(request.mo66320d());
    }

    /* renamed from: h */
    protected byte[] m66242h(Request<?> request) {
        if (!HttpUtils.m61945a(request)) {
            return m66239k(request);
        }
        String b = HttpUtils.m61937b(request);
        if (b == null) {
            return new byte[0];
        }
        return b.getBytes(StringUtils.f9201a);
    }

    /* renamed from: i */
    protected String m66241i(Request<?> request) {
        return m66247b(m66242h(request));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public String m66240j(Request<?> request) {
        return m66247b(m66239k(request));
    }

    /* renamed from: k */
    protected byte[] m66239k(Request<?> request) {
        InputStream m = m66237m(request);
        try {
            m.mark(-1);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[5120];
            while (true) {
                int read = m.read(bArr);
                if (read == -1) {
                    byteArrayOutputStream.close();
                    m.reset();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (Exception e) {
            throw new AmazonClientException("Unable to read request payload to sign request: " + e.getMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public InputStream m66238l(Request<?> request) {
        if (!HttpUtils.m61945a(request)) {
            return m66237m(request);
        }
        String b = HttpUtils.m61937b(request);
        if (b == null) {
            return new ByteArrayInputStream(new byte[0]);
        }
        return new ByteArrayInputStream(b.getBytes(StringUtils.f9201a));
    }

    /* renamed from: m */
    protected InputStream m66237m(Request<?> request) {
        try {
            InputStream h = request.mo66316h();
            if (h == null) {
                return new ByteArrayInputStream(new byte[0]);
            }
            if (h instanceof StringInputStream) {
                return h;
            }
            if (h.markSupported()) {
                return request.mo66316h();
            }
            throw new AmazonClientException("Unable to read request payload to sign request.");
        } catch (Exception e) {
            throw new AmazonClientException("Unable to read request payload to sign request: " + e.getMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public String m66244e(String str) {
        return m66253a(str, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public String m66253a(String str, boolean z) {
        if (str == null || str.length() == 0) {
            return "/";
        }
        if (z) {
            str = HttpUtils.m61941a(str, true);
        }
        return str.startsWith("/") ? str : "/".concat(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public String m66246c(URI uri) {
        String d = StringUtils.m61888d(uri.getHost());
        if (!HttpUtils.m61940a(uri)) {
            return d;
        }
        return d + C16737c.f52579I + uri.getPort();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public AWSCredentials m66257a(AWSCredentials aWSCredentials) {
        String a;
        String b;
        String d;
        synchronized (aWSCredentials) {
            a = aWSCredentials.mo66164a();
            b = aWSCredentials.mo66163b();
            d = aWSCredentials instanceof AWSSessionCredentials ? ((AWSSessionCredentials) aWSCredentials).mo66161d() : null;
        }
        if (b != null) {
            b = b.trim();
        }
        if (a != null) {
            a = a.trim();
        }
        if (d != null) {
            d = d.trim();
        }
        if (aWSCredentials instanceof AWSSessionCredentials) {
            return new BasicSessionCredentials(a, b, d);
        }
        return new BasicAWSCredentials(a, b);
    }

    /* renamed from: b */
    protected String m66247b(byte[] bArr) {
        return new String(bArr, StringUtils.f9201a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Date m66258a(int i) {
        Date date = new Date();
        return i != 0 ? new Date(date.getTime() - (i * 1000)) : date;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public int m66236n(Request<?> request) {
        return SDKGlobalConfiguration.m66303a() != 0 ? SDKGlobalConfiguration.m66303a() : request.mo66315i();
    }

    /* renamed from: a */
    private static MessageDigest m66259a() {
        MessageDigest messageDigest = f5980a.get();
        messageDigest.reset();
        return messageDigest;
    }
}
