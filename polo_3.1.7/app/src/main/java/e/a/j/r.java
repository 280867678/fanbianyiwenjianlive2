package e.a.j;

import com.amazonaws.AmazonClientException;
import com.amazonaws.auth.SignatureVersion;
import com.amazonaws.auth.SigningAlgorithm;
import com.google.gson.internal.bind.util.ISO8601Utils;
import com.tencent.qcloud.core.util.IOUtils;
import e.a.f;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;

/* compiled from: QueryStringSigner.java */
/* loaded from: classes.dex */
public class r extends g implements u {

    /* renamed from: b  reason: collision with root package name */
    public Date f7586b;

    @Override // e.a.j.u
    public void a(f<?> fVar, c cVar) {
        a(fVar, SignatureVersion.V2, SigningAlgorithm.HmacSHA256, cVar);
    }

    public final String b(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        treeMap.putAll(map);
        for (Map.Entry entry : treeMap.entrySet()) {
            sb.append((String) entry.getKey());
            sb.append((String) entry.getValue());
        }
        return sb.toString();
    }

    public final String g(f<?> fVar) {
        URI i2 = fVar.i();
        Map<String, String> e2 = fVar.e();
        return "POST" + IOUtils.LINE_SEPARATOR_UNIX + a(i2) + IOUtils.LINE_SEPARATOR_UNIX + h(fVar) + IOUtils.LINE_SEPARATOR_UNIX + a(e2);
    }

    public final String h(f<?> fVar) {
        String str = "";
        if (fVar.i().getPath() != null) {
            str = str + fVar.i().getPath();
        }
        if (fVar.h() != null) {
            if (str.length() > 0 && !str.endsWith("/") && !fVar.h().startsWith("/")) {
                str = str + "/";
            }
            str = str + fVar.h();
        } else if (!str.endsWith("/")) {
            str = str + "/";
        }
        if (!str.startsWith("/")) {
            str = "/" + str;
        }
        return str.startsWith("//") ? str.substring(1) : str;
    }

    public void a(f<?> fVar, SignatureVersion signatureVersion, SigningAlgorithm signingAlgorithm, c cVar) {
        String str;
        c a2 = a(cVar);
        fVar.a("AWSAccessKeyId", a2.a());
        fVar.a("SignatureVersion", signatureVersion.toString());
        fVar.a("Timestamp", b(f(fVar)));
        if (a2 instanceof f) {
            a(fVar, (f) a2);
        }
        if (signatureVersion.equals(SignatureVersion.V1)) {
            str = b(fVar.e());
        } else if (signatureVersion.equals(SignatureVersion.V2)) {
            fVar.a("SignatureMethod", signingAlgorithm.toString());
            str = g(fVar);
        } else {
            throw new AmazonClientException("Invalid Signature Version specified");
        }
        fVar.a("Signature", a(str, a2.b(), signingAlgorithm));
    }

    public final String b(int i2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(ISO8601Utils.UTC_ID));
        Date date = this.f7586b;
        if (date != null) {
            return simpleDateFormat.format(date);
        }
        return simpleDateFormat.format(a(i2));
    }

    public void a(f<?> fVar, f fVar2) {
        fVar.a("SecurityToken", fVar2.getSessionToken());
    }
}
