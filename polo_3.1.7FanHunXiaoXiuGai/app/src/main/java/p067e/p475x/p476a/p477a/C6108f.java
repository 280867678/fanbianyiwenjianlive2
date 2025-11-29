package p067e.p475x.p476a.p477a;

import android.content.Context;
import android.support.p001v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import com.lzy.okgo.model.Progress;
import com.youdao.sdk.app.Language;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import p067e.p475x.p476a.p477a.p478j.C6113a;
import p067e.p475x.p476a.p477a.p478j.C6117e;

/* renamed from: e.x.a.a.f */
/* loaded from: classes2.dex */
public class C6108f {

    /* renamed from: a */
    public static final SimpleDateFormat f20477a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    /* renamed from: b */
    public static C6117e f20478b;

    /* renamed from: c */
    public static C6113a f20479c;

    /* renamed from: a */
    public static void m819a(Context context) {
        try {
            if (f20478b == null) {
                f20478b = new C6117e(context, "statistics");
            }
            if (f20479c == null) {
                f20479c = new C6113a(context.getApplicationContext());
            }
            if (C6110g.m810a("init" + new C6113a(context).m795a() + "stats", context)) {
                f20478b.m784a();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public static void m816b(Map<String, ? extends Object> map) {
        String a;
        if (f20478b != null && (a = m817a(map)) != null) {
            f20478b.m782a(a);
            Log.i("Stats", String.format("doStatistics ----> %s", a));
        }
    }

    /* renamed from: e.x.a.a.f$a */
    /* loaded from: classes2.dex */
    public static class C6109a {

        /* renamed from: a */
        public Map<String, Object> f20480a;

        public C6109a() {
            this.f20480a = new HashMap();
            this.f20480a = new HashMap();
        }

        /* renamed from: a */
        public final C6109a m814a(String str, Object obj) {
            if (obj instanceof String) {
                if (!TextUtils.isEmpty((String) obj)) {
                    this.f20480a.put(str, obj);
                }
            } else if (obj != null) {
                this.f20480a.put(str, obj);
            }
            return this;
        }

        /* renamed from: a */
        public C6109a m813a(String str, String str2) {
            m814a(str, (Object) str2);
            return this;
        }

        /* renamed from: a */
        public Map<String, Object> m815a() {
            return this.f20480a;
        }
    }

    /* renamed from: a */
    public static void m818a(String str, String str2, String str3, Language language, Language language2) {
        if (str2 != null) {
            if (language == null || language2 == null) {
                if (C6110g.m811a(str2)) {
                    language = Language.CHINESE;
                    language2 = Language.ENGLISH;
                } else {
                    language2 = Language.CHINESE;
                    language = Language.ENGLISH;
                }
            }
            String[] split = str.split("querysdk_");
            String str4 = split.length == 2 ? split[1] : "";
            C6109a aVar = new C6109a();
            aVar.m813a("action", str4);
            aVar.m813a("query", str2);
            aVar.m813a(NotificationCompat.CATEGORY_MESSAGE, str3);
            aVar.m813a("from", language.getCode());
            aVar.m813a("to", language2.getCode());
            m816b(aVar.m815a());
        }
    }

    /* renamed from: a */
    public static String m817a(Map<String, ?> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, ?> entry : map.entrySet()) {
                if (!(entry.getKey() == null || entry.getValue() == null)) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            if (!TextUtils.isEmpty(f20479c.m793c())) {
                jSONObject.put("ssid", f20479c.m793c());
            }
            String d = f20479c.m792d();
            if (!TextUtils.isEmpty(d)) {
                jSONObject.put("network", d);
            }
            jSONObject.put(Progress.DATE, f20477a.format(new Date()));
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m820a() {
        C6117e eVar = f20478b;
        if (eVar != null) {
            eVar.m780b();
        }
    }
}
