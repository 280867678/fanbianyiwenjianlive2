package p067e.p068a.p069j;

import com.amazonaws.AmazonClientException;
import com.amazonaws.auth.SignatureVersion;
import com.amazonaws.auth.SigningAlgorithm;
import com.google.gson.internal.bind.util.ISO8601Utils;
import com.tencent.qcloud.core.util.IOUtils;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import p067e.p068a.Request;

/* renamed from: e.a.j.r */
/* loaded from: classes.dex */
public class QueryStringSigner extends AbstractAWSSigner implements Signer {

    /* renamed from: b */
    public Date f11806b;

    @Override // p067e.p068a.p069j.Signer
    /* renamed from: a */
    public void mo10580a(Request<?> fVar, AWSCredentials cVar) {
        m10906a(fVar, SignatureVersion.V2, SigningAlgorithm.HmacSHA256, cVar);
    }

    /* renamed from: b */
    public final String m10903b(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        treeMap.putAll(map);
        for (Map.Entry entry : treeMap.entrySet()) {
            sb.append((String) entry.getKey());
            sb.append((String) entry.getValue());
        }
        return sb.toString();
    }

    /* renamed from: g */
    public final String m10902g(Request<?> fVar) {
        URI i = fVar.mo10968i();
        Map<String, String> e = fVar.mo10972e();
        return "POST" + IOUtils.LINE_SEPARATOR_UNIX + m10932a(i) + IOUtils.LINE_SEPARATOR_UNIX + m10901h(fVar) + IOUtils.LINE_SEPARATOR_UNIX + m10931a(e);
    }

    /* renamed from: h */
    public final String m10901h(Request<?> fVar) {
        String str = "";
        if (fVar.mo10968i().getPath() != null) {
            str = str + fVar.mo10968i().getPath();
        }
        if (fVar.mo10969h() != null) {
            if (str.length() > 0 && !str.endsWith("/") && !fVar.mo10969h().startsWith("/")) {
                str = str + "/";
            }
            str = str + fVar.mo10969h();
        } else if (!str.endsWith("/")) {
            str = str + "/";
        }
        if (!str.startsWith("/")) {
            str = "/" + str;
        }
        return str.startsWith("//") ? str.substring(1) : str;
    }

    /* renamed from: a */
    public void m10906a(Request<?> fVar, SignatureVersion signatureVersion, SigningAlgorithm signingAlgorithm, AWSCredentials cVar) {
        String str;
        AWSCredentials a = m10937a(cVar);
        fVar.mo10981a("AWSAccessKeyId", a.mo10908a());
        fVar.mo10981a("SignatureVersion", signatureVersion.toString());
        fVar.mo10981a("Timestamp", m10904b(m10919f(fVar)));
        if (a instanceof AWSSessionCredentials) {
            m10905a(fVar, (AWSSessionCredentials) a);
        }
        if (signatureVersion.equals(SignatureVersion.V1)) {
            str = m10903b(fVar.mo10972e());
        } else if (signatureVersion.equals(SignatureVersion.V2)) {
            fVar.mo10981a("SignatureMethod", signingAlgorithm.toString());
            str = m10902g(fVar);
        } else {
            throw new AmazonClientException("Invalid Signature Version specified");
        }
        fVar.mo10981a("Signature", m10935a(str, a.mo10907b(), signingAlgorithm));
    }

    /* renamed from: b */
    public final String m10904b(int i) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(ISO8601Utils.UTC_ID));
        Date date = this.f11806b;
        if (date != null) {
            return simpleDateFormat.format(date);
        }
        return simpleDateFormat.format(m10939a(i));
    }

    /* renamed from: a */
    public void m10905a(Request<?> fVar, AWSSessionCredentials fVar2) {
        fVar.mo10981a("SecurityToken", fVar2.getSessionToken());
    }
}
