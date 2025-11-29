package p063c.p254o.p255a.p258d;

import android.content.Context;
import java.util.HashMap;
import org.json.JSONObject;
import p063c.p254o.p255a.C3160b;
import p063c.p254o.p261b.p262a.p263a.C3196f;

/* renamed from: c.o.a.d.a */
/* loaded from: classes.dex */
public class C3168a {
    /* renamed from: a */
    public static String m14908a(String str) {
        Context mo10644f = C3160b.m14889b().mo10644f();
        return mo10644f == null ? "" : C3196f.m14988d(String.format("{\"type\":\"%s\",\"timestamp\":%s,\"data\":%s}", "audid", C3160b.m14889b().mo10641c(), m14909b(str, "", "", mo10644f.getPackageName())));
    }

    /* renamed from: b */
    private static String m14909b(String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap();
        hashMap.put("audid", str2);
        hashMap.put("utdid", str);
        hashMap.put("appkey", str3);
        hashMap.put("appName", str4);
        return new JSONObject(C3196f.m14986b(hashMap)).toString();
    }
}
