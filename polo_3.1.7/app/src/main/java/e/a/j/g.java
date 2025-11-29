package e.a.j;

import android.support.v4.app.NotificationCompat;
import com.amazonaws.AmazonClientException;
import com.amazonaws.auth.SigningAlgorithm;
import com.amazonaws.util.Base64;
import com.slzhibo.library.utils.litepal.util.cipher.AESCrypt;
import e.a.f;
import e.a.i;
import e.a.n.b;
import e.a.w.d;
import e.a.w.m;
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

/* compiled from: AbstractAWSSigner.java */
/* loaded from: classes.dex */
public abstract class g implements u {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal<MessageDigest> f7560a = new a();

    /* compiled from: AbstractAWSSigner.java */
    /* loaded from: classes.dex */
    public static class a extends ThreadLocal<MessageDigest> {
        @Override // java.lang.ThreadLocal
        public MessageDigest initialValue() {
            try {
                return MessageDigest.getInstance(AESCrypt.HASH_ALGORITHM);
            } catch (NoSuchAlgorithmException e2) {
                throw new AmazonClientException("Unable to get SHA256 Function" + e2.getMessage(), e2);
            }
        }
    }

    static {
        d.b(e(""));
    }

    public static byte[] e(String str) {
        try {
            MessageDigest a2 = a();
            a2.update(str.getBytes(m.f7853a));
            return a2.digest();
        } catch (Exception e2) {
            throw new AmazonClientException("Unable to compute hash while signing request: " + e2.getMessage(), e2);
        }
    }

    public String a(String str, String str2, SigningAlgorithm signingAlgorithm) {
        return a(str.getBytes(m.f7853a), str2, signingAlgorithm);
    }

    public InputStream b(f<?> fVar) {
        try {
            InputStream g2 = fVar.g();
            if (g2 == null) {
                return new ByteArrayInputStream(new byte[0]);
            }
            if (g2.markSupported()) {
                return fVar.g();
            }
            throw new AmazonClientException("Unable to read request payload to sign request.");
        } catch (Exception e2) {
            throw new AmazonClientException("Unable to read request payload to sign request: " + e2.getMessage(), e2);
        }
    }

    public byte[] c(f<?> fVar) {
        InputStream b2 = b(fVar);
        try {
            b2.mark(-1);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[NotificationCompat.Builder.MAX_CHARSEQUENCE_LENGTH];
            while (true) {
                int read = b2.read(bArr);
                if (read == -1) {
                    byteArrayOutputStream.close();
                    b2.reset();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (Exception e2) {
            throw new AmazonClientException("Unable to read request payload to sign request: " + e2.getMessage(), e2);
        }
    }

    public byte[] d(String str) {
        return e(str);
    }

    public int f(f<?> fVar) {
        return i.a() != 0 ? i.a() : fVar.c();
    }

    public String a(byte[] bArr, String str, SigningAlgorithm signingAlgorithm) {
        try {
            return Base64.encodeAsString(a(bArr, str.getBytes(m.f7853a), signingAlgorithm));
        } catch (Exception e2) {
            throw new AmazonClientException("Unable to calculate a request signature: " + e2.getMessage(), e2);
        }
    }

    public String d(f<?> fVar) {
        return e.a.w.g.b(fVar) ? "" : a(fVar.e());
    }

    public byte[] a(String str, byte[] bArr, SigningAlgorithm signingAlgorithm) {
        try {
            return a(str.getBytes(m.f7853a), bArr, signingAlgorithm);
        } catch (Exception e2) {
            throw new AmazonClientException("Unable to calculate a request signature: " + e2.getMessage(), e2);
        }
    }

    public String e(f<?> fVar) {
        return b(c(fVar));
    }

    public String b(byte[] bArr) {
        return new String(bArr, m.f7853a);
    }

    public byte[] a(byte[] bArr, byte[] bArr2, SigningAlgorithm signingAlgorithm) {
        try {
            Mac instance = Mac.getInstance(signingAlgorithm.toString());
            instance.init(new SecretKeySpec(bArr2, signingAlgorithm.toString()));
            return instance.doFinal(bArr);
        } catch (Exception e2) {
            throw new AmazonClientException("Unable to calculate a request signature: " + e2.getMessage(), e2);
        }
    }

    public String c(String str) {
        return a(str, true);
    }

    public byte[] a(InputStream inputStream) {
        try {
            b bVar = new b(inputStream, a());
            while (bVar.read(new byte[1024]) > -1) {
            }
            return bVar.getMessageDigest().digest();
        } catch (Exception e2) {
            throw new AmazonClientException("Unable to compute hash while signing request: " + e2.getMessage(), e2);
        }
    }

    public byte[] a(byte[] bArr) {
        try {
            MessageDigest instance = MessageDigest.getInstance(AESCrypt.HASH_ALGORITHM);
            instance.update(bArr);
            return instance.digest();
        } catch (Exception e2) {
            throw new AmazonClientException("Unable to compute hash while signing request: " + e2.getMessage(), e2);
        }
    }

    public String a(Map<String, String> map) {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            treeMap.put(e.a.w.g.a(entry.getKey(), false), e.a.w.g.a(entry.getValue(), false));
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

    public InputStream a(f<?> fVar) {
        if (!e.a.w.g.b(fVar)) {
            return b(fVar);
        }
        String a2 = e.a.w.g.a(fVar);
        if (a2 == null) {
            return new ByteArrayInputStream(new byte[0]);
        }
        return new ByteArrayInputStream(a2.getBytes(m.f7853a));
    }

    public String a(String str, boolean z) {
        if (str == null || str.length() == 0) {
            return "/";
        }
        if (z) {
            str = e.a.w.g.a(str, true);
        }
        return str.startsWith("/") ? str : "/".concat(str);
    }

    public String a(URI uri) {
        String a2 = m.a(uri.getHost());
        if (!e.a.w.g.a(uri)) {
            return a2;
        }
        return a2 + ":" + uri.getPort();
    }

    public c a(c cVar) {
        String a2;
        String b2;
        String sessionToken;
        synchronized (cVar) {
            a2 = cVar.a();
            b2 = cVar.b();
            sessionToken = cVar instanceof f ? ((f) cVar).getSessionToken() : null;
        }
        if (b2 != null) {
            b2 = b2.trim();
        }
        if (a2 != null) {
            a2 = a2.trim();
        }
        if (sessionToken != null) {
            sessionToken = sessionToken.trim();
        }
        if (cVar instanceof f) {
            return new j(a2, b2, sessionToken);
        }
        return new i(a2, b2);
    }

    public Date a(int i2) {
        Date date = new Date();
        return i2 != 0 ? new Date(date.getTime() - (i2 * 1000)) : date;
    }

    public static MessageDigest a() {
        MessageDigest messageDigest = f7560a.get();
        messageDigest.reset();
        return messageDigest;
    }
}
