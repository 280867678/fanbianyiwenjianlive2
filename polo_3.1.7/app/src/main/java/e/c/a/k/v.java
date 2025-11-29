package e.c.a.k;

import com.blmvl.blvl.AppContext;
import com.flurry.android.FlurryAgent;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.f.a.d.n0;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LogUtil.java */
/* loaded from: classes.dex */
public class v {
    public static void a(String str) {
        FlurryAgent.logEvent(str, a());
    }

    public static void a(String str, int i2) {
        Map<String, String> a2 = a();
        a2.put("vid", String.valueOf(i2));
        FlurryAgent.logEvent(str, a2);
    }

    public static void a(String str, String str2) {
        Map<String, String> a2 = a();
        a2.put("from", str2);
        FlurryAgent.logEvent(str, a2);
    }

    public static void a(String str, String str2, String str3, String str4) {
        Map<String, String> a2 = a();
        a2.put("from", str2);
        a2.put("pt", str3);
        a2.put("pm", str4);
        FlurryAgent.logEvent(str, a2);
    }

    public static Map<String, String> a() {
        HashMap hashMap = new HashMap();
        hashMap.put("oauth_id", b0.D().i());
        hashMap.put("channel", "blvl");
        hashMap.put("time", String.valueOf(System.currentTimeMillis()));
        hashMap.put(LitePalParser.NODE_VERSION, n0.a(AppContext.a()));
        return hashMap;
    }
}
