package tencent.p411mf;

import android.util.Base64;
import android.util.Log;
import java.net.URLEncoder;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import tencent.p127dc.C1537k;
import tencent.p583s1.outline;

/* renamed from: tencent.mf.b */
/* loaded from: classes.dex */
public class HGUtil {

    /* renamed from: a */
    public static final String f13757a = "b";

    /* renamed from: b */
    public static TreeMap<String, String> f13758b;

    static {
        TreeMap<String, String> treeMap = new TreeMap<>();
        f13758b = treeMap;
        treeMap.put("pkg", "cuke0001");
        f13758b.put("release", C1537k.f7625j);
        f13758b.put("terminal", "4");
    }

    /* renamed from: a */
    public static Map<String, String> m7051a(HGRequestType aVar, String str, TreeMap<String, String> treeMap) {
        String str2 = "";
        String valueOf = String.valueOf(new Random().nextInt(10000));
        String valueOf2 = String.valueOf(System.currentTimeMillis());
        StringBuilder sb = new StringBuilder();
        sb.append(aVar.m7052a());
        sb.append(str);
        sb.append("?");
        sb.append("Authorization=");
        if (str.contains("/mov/browse2")) {
            sb.append(C1537k.f7620e);
        }
        sb.append("&Seq=");
        sb.append(C1537k.f7619d);
        sb.append("&X-Auth-Key=");
        outline.m3602s0(sb, C1537k.f7621f, "&X-Auth-Nonce=", valueOf, "&X-Auth-TimeStamp=");
        sb.append(valueOf2);
        treeMap.putAll(f13758b);
        for (String str3 : treeMap.keySet()) {
            sb.append("&");
            sb.append(str3);
            sb.append("=");
            sb.append(treeMap.get(str3));
        }
        String str4 = f13757a;
        StringBuilder T = outline.m3646T("param list is => ");
        T.append(sb.toString());
        Log.d(str4, T.toString());
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(C1537k.f7618c.getBytes(), "HmacSHA1");
            Mac mac = Mac.getInstance(secretKeySpec.getAlgorithm());
            mac.init(secretKeySpec);
            str2 = URLEncoder.encode(new String(Base64.encode(mac.doFinal(sb.toString().getBytes()), 0)).replace("\n", str2), "utf-8");
        } catch (Exception e) {
            e.printStackTrace();
        }
        treeMap.clear();
        treeMap.putAll(f13758b);
        treeMap.put("seq", C1537k.f7619d);
        treeMap.put("x-auth-key", C1537k.f7621f);
        treeMap.put("x-auth-nonce", valueOf);
        treeMap.put("x-auth-sign", str2);
        treeMap.put("x-auth-timestamp", valueOf2);
        if (str.contains("/mov/browse2")) {
            treeMap.put("authorization", C1537k.f7620e);
        }
        treeMap.put("user-agent", "okhttp/4.2.2");
        return treeMap;
    }
}
