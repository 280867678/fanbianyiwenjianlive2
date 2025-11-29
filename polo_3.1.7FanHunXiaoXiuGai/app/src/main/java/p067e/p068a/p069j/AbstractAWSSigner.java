package p067e.p068a.p069j;

import android.support.p001v4.app.NotificationCompat;
import com.amazonaws.AmazonClientException;
import com.amazonaws.auth.SigningAlgorithm;
import com.amazonaws.util.Base64;
import com.slzhibo.library.utils.litepal.util.cipher.AESCrypt;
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
import p067e.p068a.Request;
import p067e.p068a.SDKGlobalConfiguration;
import p067e.p068a.p073n.SdkDigestInputStream;
import p067e.p068a.p097w.BinaryUtils;
import p067e.p068a.p097w.HttpUtils;
import p067e.p068a.p097w.StringUtils;

/* renamed from: e.a.j.g */
/* loaded from: classes.dex */
public abstract class AbstractAWSSigner implements Signer {

    /* renamed from: a */
    public static final ThreadLocal<MessageDigest> f11774a = new C3914a();

    /* compiled from: AbstractAWSSigner.java */
    /* renamed from: e.a.j.g$a */
    /* loaded from: classes.dex */
    public static class C3914a extends ThreadLocal<MessageDigest> {
        @Override // java.lang.ThreadLocal
        public MessageDigest initialValue() {
            try {
                return MessageDigest.getInstance(AESCrypt.HASH_ALGORITHM);
            } catch (NoSuchAlgorithmException e) {
                throw new AmazonClientException("Unable to get SHA256 Function" + e.getMessage(), e);
            }
        }
    }

    static {
        BinaryUtils.m10494b(m10920e(""));
    }

    /* renamed from: e */
    public static byte[] m10920e(String str) {
        try {
            MessageDigest a = m10940a();
            a.update(str.getBytes(StringUtils.f12095a));
            return a.digest();
        } catch (Exception e) {
            throw new AmazonClientException("Unable to compute hash while signing request: " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public String m10935a(String str, String str2, SigningAlgorithm signingAlgorithm) {
        return m10929a(str.getBytes(StringUtils.f12095a), str2, signingAlgorithm);
    }

    /* renamed from: b */
    public InputStream m10927b(Request<?> fVar) {
        try {
            InputStream g = fVar.mo10970g();
            if (g == null) {
                return new ByteArrayInputStream(new byte[0]);
            }
            if (g.markSupported()) {
                return fVar.mo10970g();
            }
            throw new AmazonClientException("Unable to read request payload to sign request.");
        } catch (Exception e) {
            throw new AmazonClientException("Unable to read request payload to sign request: " + e.getMessage(), e);
        }
    }

    /* renamed from: c */
    public byte[] m10925c(Request<?> fVar) {
        InputStream b = m10927b(fVar);
        try {
            b.mark(-1);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[NotificationCompat.Builder.MAX_CHARSEQUENCE_LENGTH];
            while (true) {
                int read = b.read(bArr);
                if (read == -1) {
                    byteArrayOutputStream.close();
                    b.reset();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (Exception e) {
            throw new AmazonClientException("Unable to read request payload to sign request: " + e.getMessage(), e);
        }
    }

    /* renamed from: d */
    public byte[] m10922d(String str) {
        return m10920e(str);
    }

    /* renamed from: f */
    public int m10919f(Request<?> fVar) {
        return SDKGlobalConfiguration.m10964a() != 0 ? SDKGlobalConfiguration.m10964a() : fVar.mo10974c();
    }

    /* renamed from: a */
    public String m10929a(byte[] bArr, String str, SigningAlgorithm signingAlgorithm) {
        try {
            return Base64.encodeAsString(m10928a(bArr, str.getBytes(StringUtils.f12095a), signingAlgorithm));
        } catch (Exception e) {
            throw new AmazonClientException("Unable to calculate a request signature: " + e.getMessage(), e);
        }
    }

    /* renamed from: d */
    public String m10923d(Request<?> fVar) {
        return HttpUtils.m10480b(fVar) ? "" : m10931a(fVar.mo10972e());
    }

    /* renamed from: a */
    public byte[] m10933a(String str, byte[] bArr, SigningAlgorithm signingAlgorithm) {
        try {
            return m10928a(str.getBytes(StringUtils.f12095a), bArr, signingAlgorithm);
        } catch (Exception e) {
            throw new AmazonClientException("Unable to calculate a request signature: " + e.getMessage(), e);
        }
    }

    /* renamed from: e */
    public String m10921e(Request<?> fVar) {
        return m10926b(m10925c(fVar));
    }

    /* renamed from: b */
    public String m10926b(byte[] bArr) {
        return new String(bArr, StringUtils.f12095a);
    }

    /* renamed from: a */
    public byte[] m10928a(byte[] bArr, byte[] bArr2, SigningAlgorithm signingAlgorithm) {
        try {
            Mac instance = Mac.getInstance(signingAlgorithm.toString());
            instance.init(new SecretKeySpec(bArr2, signingAlgorithm.toString()));
            return instance.doFinal(bArr);
        } catch (Exception e) {
            throw new AmazonClientException("Unable to calculate a request signature: " + e.getMessage(), e);
        }
    }

    /* renamed from: c */
    public String m10924c(String str) {
        return m10934a(str, true);
    }

    /* renamed from: a */
    public byte[] m10936a(InputStream inputStream) {
        try {
            SdkDigestInputStream bVar = new SdkDigestInputStream(inputStream, m10940a());
            while (bVar.read(new byte[1024]) > -1) {
            }
            return bVar.getMessageDigest().digest();
        } catch (Exception e) {
            throw new AmazonClientException("Unable to compute hash while signing request: " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public byte[] m10930a(byte[] bArr) {
        try {
            MessageDigest instance = MessageDigest.getInstance(AESCrypt.HASH_ALGORITHM);
            instance.update(bArr);
            return instance.digest();
        } catch (Exception e) {
            throw new AmazonClientException("Unable to compute hash while signing request: " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public String m10931a(Map<String, String> map) {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            treeMap.put(HttpUtils.m10482a(entry.getKey(), false), HttpUtils.m10482a(entry.getValue(), false));
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = treeMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append((String) entry2.getKey());
            sb.append("=");
            sb.append((String) entry2.getValue());
            if (it.hasNext()) {
                sb.append("&");
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public InputStream m10938a(Request<?> fVar) {
        if (!HttpUtils.m10480b(fVar)) {
            return m10927b(fVar);
        }
        String a = HttpUtils.m10485a(fVar);
        if (a == null) {
            return new ByteArrayInputStream(new byte[0]);
        }
        return new ByteArrayInputStream(a.getBytes(StringUtils.f12095a));
    }

    /* renamed from: a */
    public String m10934a(String str, boolean z) {
        if (str == null || str.length() == 0) {
            return "/";
        }
        if (z) {
            str = HttpUtils.m10482a(str, true);
        }
        return str.startsWith("/") ? str : "/".concat(str);
    }

    /* renamed from: a */
    public String m10932a(URI uri) {
        String a = StringUtils.m10466a(uri.getHost());
        if (!HttpUtils.m10481a(uri)) {
            return a;
        }
        return a + ":" + uri.getPort();
    }

    /* renamed from: a */
    public AWSCredentials m10937a(AWSCredentials cVar) {
        String a;
        String b;
        String sessionToken;
        synchronized (cVar) {
            a = cVar.mo10908a();
            b = cVar.mo10907b();
            sessionToken = cVar instanceof AWSSessionCredentials ? ((AWSSessionCredentials) cVar).getSessionToken() : null;
        }
        if (b != null) {
            b = b.trim();
        }
        if (a != null) {
            a = a.trim();
        }
        if (sessionToken != null) {
            sessionToken = sessionToken.trim();
        }
        if (cVar instanceof AWSSessionCredentials) {
            return new BasicSessionCredentials(a, b, sessionToken);
        }
        return new BasicAWSCredentials(a, b);
    }

    /* renamed from: a */
    public Date m10939a(int i) {
        Date date = new Date();
        return i != 0 ? new Date(date.getTime() - (i * 1000)) : date;
    }

    /* renamed from: a */
    public static MessageDigest m10940a() {
        MessageDigest messageDigest = f11774a.get();
        messageDigest.reset();
        return messageDigest;
    }
}
