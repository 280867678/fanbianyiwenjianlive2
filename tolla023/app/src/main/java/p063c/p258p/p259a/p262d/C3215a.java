package p063c.p258p.p259a.p262d;

import android.content.Context;
import java.util.HashMap;
import org.json.JSONObject;
import p063c.p258p.p259a.C3207b;
import p063c.p258p.p265b.p266a.p267a.C3243f;

/* renamed from: c.p.a.d.a */
/* loaded from: classes.dex */
public class C3215a {
    /* renamed from: a */
    public static String m15859a(String str) {
        Context m15871f = C3207b.m15875b().m15871f();
        return m15871f == null ? "" : C3243f.m15779d(String.format("{\"type\":\"%s\",\"timestamp\":%s,\"data\":%s}", "audid", C3207b.m15875b().m15874c(), m15858b(str, "", "", m15871f.getPackageName())));
    }

    /* renamed from: b */
    private static String m15858b(String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap();
        hashMap.put("audid", str2);
        hashMap.put("utdid", str);
        hashMap.put("appkey", str3);
        hashMap.put("appName", str4);
        return new JSONObject(C3243f.m15781b(hashMap)).toString();
    }
}
