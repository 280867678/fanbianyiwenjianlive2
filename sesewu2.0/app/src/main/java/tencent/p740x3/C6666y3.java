package tencent.p740x3;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import tencent.p676v1.C5708a;

/* renamed from: tencent.x3.y3 */
/* loaded from: classes.dex */
public final class C6666y3 extends AbstractC6601t6 {

    /* renamed from: b */
    public final String f24853b;

    /* renamed from: c */
    public int f24854c;

    /* renamed from: d */
    public final EnumC6667a f24855d;

    /* renamed from: e */
    public final Map<String, String> f24856e;

    /* renamed from: f */
    public final Map<String, String> f24857f;

    /* renamed from: g */
    public final boolean f24858g;

    /* renamed from: h */
    public final boolean f24859h;

    /* renamed from: i */
    public final long f24860i;

    /* renamed from: j */
    public final long f24861j;

    /* renamed from: k */
    public long f24862k;

    /* renamed from: tencent.x3.y3$a */
    /* loaded from: classes.dex */
    public enum EnumC6667a {
        UNKNOWN(0),
        CUSTOM(1),
        PURCHASE(8),
        MESSAGE(9),
        USER_STANDARD(10),
        PERFORMANCE(1),
        SDK_LOG(1);
        

        /* renamed from: h */
        public final int f24871h;

        EnumC6667a(int i) {
            this.f24871h = i;
        }
    }

    public C6666y3(String str, int i, EnumC6667a aVar, Map<String, String> map, Map<String, String> map2, boolean z, boolean z2, long j, long j2, long j3) {
        this.f24658a = 2;
        this.f24853b = str;
        this.f24854c = i;
        this.f24855d = aVar;
        this.f24856e = map;
        this.f24857f = map2;
        this.f24858g = z;
        this.f24859h = z2;
        this.f24860i = j;
        this.f24861j = j2;
        this.f24862k = j3;
    }

    /* renamed from: b */
    public static Map<String, String> m1473b(Map<String, String> map, List<String> list) {
        String str;
        String str2;
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!list.contains(entry.getKey())) {
                str = C5708a.m2863w(entry.getKey());
                str2 = C5708a.m2863w(entry.getValue());
            } else {
                str = C5708a.m2863w(entry.getKey());
                str2 = entry.getValue();
            }
            if (!TextUtils.isEmpty(str)) {
                hashMap.put(str, str2);
            }
        }
        return hashMap;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.event.name", this.f24853b);
        a.put("fl.event.id", this.f24854c);
        a.put("fl.event.type", this.f24855d.f24871h);
        a.put("fl.event.timed", this.f24858g);
        a.put("fl.timed.event.starting", this.f24859h);
        long j = this.f24862k;
        if (j > 0) {
            a.put("fl.timed.event.duration", j);
        }
        a.put("fl.event.timestamp", this.f24860i);
        a.put("fl.event.uptime", this.f24861j);
        a.put("fl.event.user.parameters", C5708a.m2897f(this.f24856e));
        a.put("fl.event.flurry.parameters", C5708a.m2897f(this.f24857f));
        return a;
    }
}
