package p067e.p068a.p069j;

import com.amazonaws.auth.SigningAlgorithm;
import com.amazonaws.logging.LogFactory;
import com.lzy.okgo.cookie.SerializableCookie;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import p067e.p068a.Request;
import p067e.p068a.p075o.Log;
import p067e.p068a.p097w.DateUtils;
import p067e.p068a.p097w.HttpUtils;
import p067e.p068a.p097w.StringUtils;

/* renamed from: e.a.j.a */
/* loaded from: classes.dex */
public class AWS3Signer extends AbstractAWSSigner {

    /* renamed from: c */
    public static final Log f11759c = LogFactory.m21444a(AWS3Signer.class);

    /* renamed from: b */
    public String f11760b;

    @Override // p067e.p068a.p069j.Signer
    /* renamed from: a */
    public void mo10580a(Request<?> fVar, AWSCredentials cVar) {
        AWSCredentials a = m10937a(cVar);
        SigningAlgorithm signingAlgorithm = SigningAlgorithm.HmacSHA256;
        UUID.randomUUID().toString();
        String b = DateUtils.m10487b(m10939a(m10919f(fVar)));
        String str = this.f11760b;
        if (str != null) {
            b = str;
        }
        fVar.mo10976b("Date", b);
        fVar.mo10976b("X-Amz-Date", b);
        String host = fVar.mo10968i().getHost();
        if (HttpUtils.m10481a(fVar.mo10968i())) {
            host = host + ":" + fVar.mo10968i().getPort();
        }
        fVar.mo10976b(HttpConstants.Header.HOST, host);
        if (a instanceof AWSSessionCredentials) {
            m10962a(fVar, (AWSSessionCredentials) a);
        }
        String a2 = HttpUtils.m10484a(fVar.mo10968i().getPath(), fVar.mo10969h());
        String str2 = fVar.mo10971f().toString() + IOUtils.LINE_SEPARATOR_UNIX + m10924c(a2) + IOUtils.LINE_SEPARATOR_UNIX + m10931a(fVar.mo10972e()) + IOUtils.LINE_SEPARATOR_UNIX + m10961g(fVar) + IOUtils.LINE_SEPARATOR_UNIX + m10921e(fVar);
        byte[] d = m10922d(str2);
        f11759c.mo10792a("Calculated StringToSign: " + str2);
        String a3 = m10929a(d, a.mo10907b(), signingAlgorithm);
        StringBuilder sb = new StringBuilder();
        sb.append("AWS3");
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("AWSAccessKeyId=" + a.mo10908a() + ",");
        sb.append("Algorithm=" + signingAlgorithm.toString() + ",");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m10959i(fVar));
        sb2.append(",");
        sb.append(sb2.toString());
        sb.append("Signature=" + a3);
        fVar.mo10976b("X-Amzn-Authorization", sb.toString());
    }

    /* renamed from: g */
    public String m10961g(Request<?> fVar) {
        List<String> h = m10960h(fVar);
        for (int i = 0; i < h.size(); i++) {
            h.set(i, StringUtils.m10466a(h.get(i)));
        }
        TreeMap treeMap = new TreeMap();
        for (Map.Entry<String, String> entry : fVar.getHeaders().entrySet()) {
            if (h.contains(StringUtils.m10466a(entry.getKey()))) {
                treeMap.put(StringUtils.m10466a(entry.getKey()), entry.getValue());
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry2 : treeMap.entrySet()) {
            sb.append(StringUtils.m10466a((String) entry2.getKey()));
            sb.append(":");
            sb.append((String) entry2.getValue());
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        return sb.toString();
    }

    /* renamed from: h */
    public List<String> m10960h(Request<?> fVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : fVar.getHeaders().entrySet()) {
            String key = entry.getKey();
            String a = StringUtils.m10466a(key);
            if (a.startsWith("x-amz") || SerializableCookie.HOST.equals(a)) {
                arrayList.add(key);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: i */
    public final String m10959i(Request<?> fVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("SignedHeaders=");
        boolean z = true;
        for (String str : m10960h(fVar)) {
            if (!z) {
                sb.append(";");
            }
            sb.append(str);
            z = false;
        }
        return sb.toString();
    }

    /* renamed from: a */
    public void m10962a(Request<?> fVar, AWSSessionCredentials fVar2) {
        fVar.mo10976b("x-amz-security-token", fVar2.getSessionToken());
    }
}
