package tencent.p740x3;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import tencent.p676v1.C5708a;
import tencent.p709w3.C6047b;
import tencent.p740x3.C6325a;

/* renamed from: tencent.x3.p0 */
/* loaded from: classes.dex */
public final class C6537p0 {

    /* renamed from: b */
    public static C6537p0 f24513b;

    /* renamed from: a */
    public int f24514a = C5708a.m2869t("invalid.payload.count", 0);

    /* renamed from: tencent.x3.p0$a */
    /* loaded from: classes.dex */
    public static class C6538a {
    }

    /* renamed from: tencent.x3.p0$b */
    /* loaded from: classes.dex */
    public enum EnumC6539b {
        UNKNOWN(0),
        SUCCEED(1),
        IOEXCEPTION(2),
        EOF(3),
        PAYLOAD_ERROR(4),
        FRAME_MISSING(5);
        

        /* renamed from: g */
        public String f24522g = null;

        /* renamed from: h */
        public int f24523h = 0;

        /* renamed from: i */
        public int f24524i = 0;

        /* renamed from: j */
        public List<EnumC6626v6> f24525j = null;

        /* renamed from: k */
        public Set<EnumC6626v6> f24526k = null;

        /* renamed from: l */
        private final int f24527l;

        EnumC6539b(int i) {
            this.f24527l = i;
        }
    }

    /* renamed from: a */
    public static synchronized C6537p0 m1545a() {
        C6537p0 p0Var;
        synchronized (C6537p0.class) {
            if (f24513b == null) {
                f24513b = new C6537p0();
            }
            p0Var = f24513b;
        }
        return p0Var;
    }

    /* renamed from: b */
    public static void m1544b(String str, String str2, Throwable th) {
        Map emptyMap = Collections.emptyMap();
        if (C6325a.m1622m() && C6047b.m1902a()) {
            C6325a l = C6325a.m1623l();
            if (!C6325a.f24088j.get()) {
                C6483l1.m1574a(2, "FlurryAgentImpl", "Invalid call to onError. Flurry is not initialized");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            HashMap hashMap = new HashMap();
            if (emptyMap != null) {
                hashMap.putAll(emptyMap);
            }
            l.mo1542e(new C6325a.C6328c(l, str, currentTimeMillis, str2, th, hashMap));
        }
    }
}
