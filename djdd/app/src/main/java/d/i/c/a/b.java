package d.i.c.a;

import android.content.Context;
import android.util.Base64;
import d.i.a.b.d;
import d.i.c.a.a.a;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static long f9551a = 0;

    /* renamed from: b  reason: collision with root package name */
    static int f9552b = 504;

    /* renamed from: c  reason: collision with root package name */
    static boolean f9553c = false;

    /* renamed from: d  reason: collision with root package name */
    static String f9554d = "";

    /* renamed from: e  reason: collision with root package name */
    static String f9555e = "";

    public static String a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("os", "Android");
            jSONObject.put("version", "1.0.3");
            if (f9553c) {
                jSONObject.put("token_id", f9555e);
            } else {
                jSONObject.put("token_id", "");
            }
            jSONObject.put("code", f9552b);
            return Base64.encodeToString(jSONObject.toString().getBytes(), 2);
        } catch (Throwable unused) {
            d.a("Call onEvent Error");
            return "";
        }
    }

    public static void a(Context context, String str, a aVar) {
        int i2 = f9552b;
        if (i2 != 102 && i2 != 202 && i2 != 200) {
            f9551a = System.currentTimeMillis();
            f9553c = false;
            f9554d = str;
            f9552b = 102;
            Thread thread = new Thread(new d(context, aVar));
            thread.setName("CZL-3");
            thread.start();
        }
    }
}
