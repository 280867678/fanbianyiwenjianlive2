package e.a.j;

import com.amazonaws.auth.SigningAlgorithm;
import com.amazonaws.logging.LogFactory;
import com.lzy.okgo.cookie.SerializableCookie;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.util.IOUtils;
import e.a.f;
import e.a.o.c;
import e.a.w.g;
import e.a.w.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;

/* compiled from: AWS3Signer.java */
/* loaded from: classes.dex */
public class a extends g {

    /* renamed from: c  reason: collision with root package name */
    public static final c f7545c = LogFactory.a(a.class);

    /* renamed from: b  reason: collision with root package name */
    public String f7546b;

    @Override // e.a.j.u
    public void a(f<?> fVar, c cVar) {
        c a2 = a(cVar);
        SigningAlgorithm signingAlgorithm = SigningAlgorithm.HmacSHA256;
        UUID.randomUUID().toString();
        String b2 = e.a.w.f.b(a(f(fVar)));
        String str = this.f7546b;
        if (str != null) {
            b2 = str;
        }
        fVar.b("Date", b2);
        fVar.b("X-Amz-Date", b2);
        String host = fVar.i().getHost();
        if (g.a(fVar.i())) {
            host = host + ":" + fVar.i().getPort();
        }
        fVar.b(HttpConstants.Header.HOST, host);
        if (a2 instanceof f) {
            a(fVar, (f) a2);
        }
        String a3 = g.a(fVar.i().getPath(), fVar.h());
        String str2 = fVar.f().toString() + IOUtils.LINE_SEPARATOR_UNIX + c(a3) + IOUtils.LINE_SEPARATOR_UNIX + a(fVar.e()) + IOUtils.LINE_SEPARATOR_UNIX + g(fVar) + IOUtils.LINE_SEPARATOR_UNIX + e(fVar);
        byte[] d2 = d(str2);
        f7545c.a("Calculated StringToSign: " + str2);
        String a4 = a(d2, a2.b(), signingAlgorithm);
        StringBuilder sb = new StringBuilder();
        sb.append("AWS3");
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("AWSAccessKeyId=" + a2.a() + ",");
        sb.append("Algorithm=" + signingAlgorithm.toString() + ",");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i(fVar));
        sb2.append(",");
        sb.append(sb2.toString());
        sb.append("Signature=" + a4);
        fVar.b("X-Amzn-Authorization", sb.toString());
    }

    public String g(f<?> fVar) {
        List<String> h2 = h(fVar);
        for (int i2 = 0; i2 < h2.size(); i2++) {
            h2.set(i2, m.a(h2.get(i2)));
        }
        TreeMap treeMap = new TreeMap();
        for (Map.Entry<String, String> entry : fVar.getHeaders().entrySet()) {
            if (h2.contains(m.a(entry.getKey()))) {
                treeMap.put(m.a(entry.getKey()), entry.getValue());
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry2 : treeMap.entrySet()) {
            sb.append(m.a((String) entry2.getKey()));
            sb.append(":");
            sb.append((String) entry2.getValue());
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        return sb.toString();
    }

    public List<String> h(f<?> fVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : fVar.getHeaders().entrySet()) {
            String key = entry.getKey();
            String a2 = m.a(key);
            if (a2.startsWith("x-amz") || SerializableCookie.HOST.equals(a2)) {
                arrayList.add(key);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public final String i(f<?> fVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("SignedHeaders=");
        boolean z = true;
        for (String str : h(fVar)) {
            if (!z) {
                sb.append(";");
            }
            sb.append(str);
            z = false;
        }
        return sb.toString();
    }

    public void a(f<?> fVar, f fVar2) {
        fVar.b("x-amz-security-token", fVar2.getSessionToken());
    }
}
