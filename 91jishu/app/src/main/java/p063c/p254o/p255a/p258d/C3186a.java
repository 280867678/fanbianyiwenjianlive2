package p063c.p254o.p255a.p258d;

import android.content.Context;
import java.util.HashMap;
import org.json.JSONObject;
import p063c.p254o.p255a.C3178b;
import p063c.p254o.p261b.p262a.p263a.C3214f;

/* renamed from: c.o.a.d.a */
/* loaded from: classes.dex */
public class C3186a {
    /* renamed from: a */
    public static String m14872a(String str) {
        Context m14884f = C3178b.m14888b().m14884f();
        return m14884f == null ? "" : C3214f.m14792d(String.format("{\"type\":\"%s\",\"timestamp\":%s,\"data\":%s}", "audid", C3178b.m14888b().m14887c(), m14871b(str, "", "", m14884f.getPackageName())));
    }

    /* renamed from: b */
    private static String m14871b(String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap();
        hashMap.put("audid", str2);
        hashMap.put("utdid", str);
        hashMap.put("appkey", str3);
        hashMap.put("appName", str4);
        return new JSONObject(C3214f.m14794b(hashMap)).toString();
    }
}
