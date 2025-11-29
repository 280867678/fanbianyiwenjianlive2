package tencent.p740x3;

import java.util.HashMap;
import java.util.Map;
import tencent.p740x3.C6634w1;
import tencent.p740x3.C6666y3;

/* renamed from: tencent.x3.z1 */
/* loaded from: classes.dex */
public final class C6677z1 {

    /* renamed from: i */
    public static C6677z1 f24880i;

    /* renamed from: a */
    public C6634w1.AbstractC6636b f24881a;

    /* renamed from: b */
    public C6596t1 f24882b;

    /* renamed from: d */
    public boolean f24884d = false;

    /* renamed from: e */
    public long f24885e = 0;

    /* renamed from: f */
    public long f24886f = 0;

    /* renamed from: g */
    public int f24887g = 0;

    /* renamed from: h */
    public boolean f24888h = false;

    /* renamed from: c */
    public Map<String, C6596t1> f24883c = new HashMap();

    /* renamed from: a */
    public static synchronized C6677z1 m1466a() {
        C6677z1 z1Var;
        synchronized (C6677z1.class) {
            if (f24880i == null) {
                f24880i = new C6677z1();
            }
            z1Var = f24880i;
        }
        return z1Var;
    }

    /* renamed from: b */
    public static /* synthetic */ void m1465b(String str, String str2, long j) {
        HashMap hashMap = new HashMap();
        hashMap.put("fl.current.screen", str2);
        hashMap.put(str, Long.toString(j));
        C6325a.m1623l().m1625j("Flurry.ForegroundTime", C6666y3.EnumC6667a.PERFORMANCE, hashMap);
    }
}
