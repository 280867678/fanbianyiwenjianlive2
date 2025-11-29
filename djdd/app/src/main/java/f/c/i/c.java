package f.c.i;

import com.heytap.mcssdk.n.d;
import f.b.c.e;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PrefetchStatistics.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: c  reason: collision with root package name */
    private static volatile AtomicBoolean f11615c = new AtomicBoolean(false);

    /* renamed from: a  reason: collision with root package name */
    private a f11616a;

    /* renamed from: b  reason: collision with root package name */
    private String f11617b = "";

    public c(a aVar) {
        this.f11616a = aVar;
    }

    public final void a(String str, HashMap<String, String> hashMap) {
        int i2;
        if (hashMap != null) {
            this.f11617b = hashMap.get("data_seq");
            if (this.f11616a == null) {
                e.b("mtopsdk.PrefetchStatistics", this.f11617b, "[doPrefetchCommit]register MtopStats error, uploadStats=null");
                return;
            }
            if ("TYPE_HIT".equals(str)) {
                i2 = 1;
            } else if ("TYPE_MISS".equals(str)) {
                i2 = 2;
            } else if ("TYPE_EXPIRE".equals(str)) {
                i2 = 3;
            } else {
                i2 = "TYPE_CLEAR".equals(str) ? 4 : 0;
            }
            if (f11615c.compareAndSet(false, true)) {
                try {
                    if (this.f11616a == null) {
                        e.b("mtopsdk.PrefetchStatistics", this.f11617b, "[registerPrefetchStats]register MtopStats error, uploadStats=null");
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.add("api");
                        hashSet.add("version");
                        hashSet.add("key");
                        HashSet hashSet2 = new HashSet();
                        hashSet2.add("time");
                        hashSet2.add(d.TYPE);
                        if (this.f11616a != null) {
                            this.f11616a.a("mtopsdk", "mtopPrefetch", hashSet, hashSet2, false);
                        }
                    }
                } catch (Throwable th) {
                    String str2 = this.f11617b;
                    e.b("mtopsdk.PrefetchStatistics", str2, "[registerPrefetchStats] register MtopStats error ---" + th.toString());
                }
            }
            try {
                HashMap hashMap2 = new HashMap();
                hashMap2.put("api", hashMap.get("data_api"));
                hashMap2.put("version", hashMap.get("data_version"));
                hashMap2.put("key", hashMap.get("data_key"));
                HashMap hashMap3 = new HashMap();
                hashMap3.put("time", Double.valueOf(Double.parseDouble(hashMap.get("data_cost_time"))));
                hashMap3.put(d.TYPE, Double.valueOf(i2));
                this.f11616a.a("mtopsdk", "mtopPrefetch", hashMap2, hashMap3);
            } catch (Throwable th2) {
                String str3 = this.f11617b;
                e.b("mtopsdk.PrefetchStatistics", str3, "[doPrefetchCommit] commit mtopStats error ---" + th2.toString());
            }
        }
    }
}
