package f.c.a.b.a;

import android.text.TextUtils;
import com.ali.auth.third.login.LoginConstants;
import com.taobao.tao.remotebusiness.b.e;
import f.c.a.b.b;
import f.c.c.e;
import f.c.c.j;
import f.c.d.g;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.network.domain.ParcelableRequestBodyImpl;
import mtopsdk.network.domain.d;

/* compiled from: AbstractNetworkConverter.java */
/* loaded from: classes.dex */
public abstract class a implements b {
    protected abstract Map<String, String> a();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v16 */
    @Override // f.c.a.b.b
    public final d a(e eVar) {
        d dVar;
        Throwable th;
        URL url;
        byte[] bytes;
        j jVar = eVar.d;
        f.c.f.a e2 = eVar.a.e();
        String str = eVar.h;
        d.a aVar = new d.a();
        aVar.f(str);
        aVar.a(jVar.R);
        if (!TextUtils.isEmpty(jVar.F)) {
            aVar.d(jVar.F);
        } else {
            aVar.a(jVar.E);
        }
        aVar.b(jVar.C);
        aVar.d(jVar.D);
        aVar.e(jVar.f11500h);
        aVar.b(jVar.K);
        aVar.c(jVar.L);
        f.c.d.d dVar2 = e2.f11556c;
        if (dVar2 != null) {
            int i2 = b.f11476a[dVar2.ordinal()];
            if (i2 == 1) {
                aVar.c(0);
            } else if (i2 == 2) {
                aVar.c(1);
            } else if (i2 == 3 || i2 == 4) {
                aVar.c(2);
            }
        }
        g gVar = jVar.f11494b;
        Map<String, String> map = eVar.i;
        Map<String, String> map2 = jVar.f11501i;
        Map<String, String> map3 = e2.G;
        if (!map3.isEmpty()) {
            if (map2 != null) {
                for (Map.Entry<String, String> entry : map3.entrySet()) {
                    String key = entry.getKey();
                    if (!map2.containsKey(key)) {
                        map2.put(key, entry.getValue());
                    }
                }
            } else {
                map2 = map3;
            }
        }
        Map<String, String> a2 = a(map, map2, e2.D);
        try {
            String remove = map.remove("api");
            aVar.a(remove);
            String a3 = a(eVar, remove, map.remove("v"));
            f.c.g.a aVar2 = eVar.a;
            if (f.c.f.e.m().l()) {
                Iterator<Map.Entry<String, String>> it = aVar2.e().a().entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, String> next = it.next();
                    try {
                        String key2 = next.getKey();
                        if (!f.b.c.d.c(key2) || !key2.startsWith("mtopsdk.")) {
                            it = it;
                        } else {
                            it = it;
                            try {
                                map.put(key2.substring(8), next.getValue());
                            } catch (Exception unused) {
                                f.b.c.e.b("mtopsdk.AbstractNetworkConverter", "[addMtopSdkProperty]get mtopsdk properties error,key=" + next.getKey() + ",value=" + next.getValue());
                            }
                        }
                    } catch (Exception unused2) {
                        it = it;
                    }
                }
            }
            if (jVar.B != null && !jVar.B.isEmpty()) {
                for (Map.Entry<String, String> entry2 : jVar.B.entrySet()) {
                    map.put(entry2.getKey(), entry2.getValue());
                }
            }
            Map<String, String> map4 = e2.H;
            if (!map4.isEmpty()) {
                for (Map.Entry<String, String> entry3 : map4.entrySet()) {
                    String key3 = entry3.getKey();
                    if (!map.containsKey(key3)) {
                        map.put(key3, entry3.getValue());
                    }
                }
            }
            a2.put("content-type", "application/x-www-form-urlencoded;charset=UTF-8");
            dVar = g.POST.a().equals(gVar.a());
            try {
                if (dVar != 0) {
                    String b2 = com.taobao.tao.remotebusiness.b.b(map, "utf-8");
                    if (b2 != null) {
                        try {
                            bytes = b2.getBytes("utf-8");
                        } catch (Exception unused3) {
                            f.b.c.e.b("mtopsdk.AbstractNetworkConverter", "[createParamPostData]getPostData error");
                        }
                        aVar.a(gVar.a(), new ParcelableRequestBodyImpl("application/x-www-form-urlencoded;charset=UTF-8", bytes));
                        dVar = 0;
                        url = com.taobao.tao.remotebusiness.b.a(a3, (Map) null);
                    }
                    bytes = null;
                    aVar.a(gVar.a(), new ParcelableRequestBodyImpl("application/x-www-form-urlencoded;charset=UTF-8", bytes));
                    dVar = 0;
                    url = com.taobao.tao.remotebusiness.b.a(a3, (Map) null);
                } else {
                    dVar = 0;
                    if (!(eVar.e instanceof e.a) && !jVar.r) {
                        a2.put("cache-control", "no-cache");
                    }
                    url = com.taobao.tao.remotebusiness.b.a(a3, map);
                }
                if (url != null) {
                    eVar.g.x = url.getHost();
                    aVar.g(url.toString());
                }
                aVar.a(a2);
                return aVar.a();
            } catch (Throwable th2) {
                th = th2;
                f.b.c.e.a("mtopsdk.AbstractNetworkConverter", str, "[convert]convert Request failed!", th);
                return dVar;
            }
        } catch (Throwable th3) {
            th = th3;
            dVar = 0;
            f.b.c.e.a("mtopsdk.AbstractNetworkConverter", str, "[convert]convert Request failed!", th);
            return dVar;
        }
    }

    private Map<String, String> a(Map<String, String> map, Map<String, String> map2, boolean z) {
        Map<String, String> a2 = a();
        if (a2 == null) {
            f.b.c.e.b("mtopsdk.AbstractNetworkConverter", "[buildRequestHeaders]headerConversionMap is null,buildRequestHeaders error.");
            return map2;
        }
        HashMap hashMap = new HashMap(64);
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (z) {
                    if (value != null) {
                        try {
                            value = URLEncoder.encode(value, "utf-8");
                        } catch (Exception unused) {
                            f.b.c.e.b("mtopsdk.AbstractNetworkConverter", "[buildRequestHeaders]urlEncode " + key + LoginConstants.EQUAL + value + "error");
                        }
                    } else {
                        value = null;
                    }
                }
                hashMap.put(key, value);
            }
        }
        for (Map.Entry<String, String> entry2 : a2.entrySet()) {
            String key2 = entry2.getKey();
            String remove = map.remove(entry2.getValue());
            if (remove != null) {
                try {
                    hashMap.put(key2, URLEncoder.encode(remove, "utf-8"));
                } catch (Exception unused2) {
                    f.b.c.e.b("mtopsdk.AbstractNetworkConverter", "[buildRequestHeaders]urlEncode " + key2 + LoginConstants.EQUAL + remove + "error");
                }
            }
        }
        String remove2 = map.remove("lng");
        String remove3 = map.remove("lat");
        if (!(remove2 == null || remove3 == null)) {
            StringBuilder sb = new StringBuilder();
            sb.append(remove2);
            sb.append(",");
            sb.append(remove3);
            try {
                hashMap.put("x-location", URLEncoder.encode(sb.toString(), "utf-8"));
            } catch (Exception unused3) {
                f.b.c.e.b("mtopsdk.AbstractNetworkConverter", "[buildRequestHeaders]urlEncode x-location=" + sb.toString() + "error");
            }
        }
        return hashMap;
    }

    private String a(com.taobao.tao.remotebusiness.b.e eVar, String str, String str2) {
        f.c.f.a e2;
        j jVar;
        String str3;
        StringBuilder sb = new StringBuilder(64);
        try {
            e2 = eVar.a.e();
            j jVar2 = eVar.d;
            jVar2.G = e2.f11556c;
            sb.append(jVar2.f11493a.a());
            jVar = eVar.d;
        } catch (Exception e3) {
            f.b.c.e.a("mtopsdk.AbstractNetworkConverter", eVar.h, "[buildBaseUrl] build mtop baseUrl error.", e3);
        }
        if (f.b.c.d.c(jVar.f11495c)) {
            str3 = jVar.f11495c;
        } else {
            int i2 = b.f11476a[jVar.G.ordinal()];
            if (i2 == 1) {
                if (f.b.c.d.c(jVar.f11496d)) {
                    str3 = jVar.f11496d;
                }
                str3 = null;
            } else if (i2 != 2) {
                if (i2 == 3 && f.b.c.d.c(jVar.f11498f)) {
                    str3 = jVar.f11498f;
                }
                str3 = null;
            } else {
                if (f.b.c.d.c(jVar.f11497e)) {
                    str3 = jVar.f11497e;
                }
                str3 = null;
            }
            f.b.c.e.a("mtopsdk.AbstractNetworkConverter", eVar.h, "[buildBaseUrl] build mtop baseUrl error.", e3);
            return sb.toString();
        }
        if (f.b.c.d.c(str3)) {
            sb.append(str3);
        } else {
            sb.append(e2.M.a(eVar.d.G));
        }
        sb.append(com.github.mjdev.libaums.e.e.separator);
        sb.append(e2.f11557d.a());
        sb.append(com.github.mjdev.libaums.e.e.separator);
        sb.append(str);
        sb.append(com.github.mjdev.libaums.e.e.separator);
        sb.append(str2);
        sb.append(com.github.mjdev.libaums.e.e.separator);
        return sb.toString();
    }
}
