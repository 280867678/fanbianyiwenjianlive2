package e.x.a.a;

import android.content.Context;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import com.lzy.okgo.model.Progress;
import com.youdao.sdk.app.Language;
import e.x.a.a.j.e;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static final SimpleDateFormat f14214a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    /* renamed from: b  reason: collision with root package name */
    public static e f14215b;

    /* renamed from: c  reason: collision with root package name */
    public static e.x.a.a.j.a f14216c;

    public static void a(Context context) {
        try {
            if (f14215b == null) {
                f14215b = new e(context, "statistics");
            }
            if (f14216c == null) {
                f14216c = new e.x.a.a.j.a(context.getApplicationContext());
            }
            if (g.a("init" + new e.x.a.a.j.a(context).a() + "stats", context)) {
                f14215b.a();
            }
        } catch (Exception unused) {
        }
    }

    public static void b(Map<String, ? extends Object> map) {
        String a2;
        if (f14215b != null && (a2 = a(map)) != null) {
            f14215b.a(a2);
            Log.i("Stats", String.format("doStatistics ----> %s", a2));
        }
    }

    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public Map<String, Object> f14217a;

        public a() {
            this.f14217a = new HashMap();
            this.f14217a = new HashMap();
        }

        public final a a(String str, Object obj) {
            if (obj instanceof String) {
                if (!TextUtils.isEmpty((String) obj)) {
                    this.f14217a.put(str, obj);
                }
            } else if (obj != null) {
                this.f14217a.put(str, obj);
            }
            return this;
        }

        public a a(String str, String str2) {
            a(str, (Object) str2);
            return this;
        }

        public Map<String, Object> a() {
            return this.f14217a;
        }
    }

    public static void a(String str, String str2, String str3, Language language, Language language2) {
        if (str2 != null) {
            if (language == null || language2 == null) {
                if (g.a(str2)) {
                    language = Language.CHINESE;
                    language2 = Language.ENGLISH;
                } else {
                    language2 = Language.CHINESE;
                    language = Language.ENGLISH;
                }
            }
            String[] split = str.split("querysdk_");
            String str4 = split.length == 2 ? split[1] : "";
            a aVar = new a();
            aVar.a("action", str4);
            aVar.a("query", str2);
            aVar.a(NotificationCompat.CATEGORY_MESSAGE, str3);
            aVar.a("from", language.getCode());
            aVar.a("to", language2.getCode());
            b(aVar.a());
        }
    }

    public static String a(Map<String, ?> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, ?> entry : map.entrySet()) {
                if (!(entry.getKey() == null || entry.getValue() == null)) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            if (!TextUtils.isEmpty(f14216c.c())) {
                jSONObject.put("ssid", f14216c.c());
            }
            String d2 = f14216c.d();
            if (!TextUtils.isEmpty(d2)) {
                jSONObject.put("network", d2);
            }
            jSONObject.put(Progress.DATE, f14214a.format(new Date()));
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public static void a() {
        e eVar = f14215b;
        if (eVar != null) {
            eVar.b();
        }
    }
}
