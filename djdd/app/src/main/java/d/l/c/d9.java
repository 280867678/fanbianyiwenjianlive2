package d.l.c;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class d9 {

    /* renamed from: d  reason: collision with root package name */
    private static volatile d9 f10162d;

    /* renamed from: a  reason: collision with root package name */
    private Context f10163a;

    /* renamed from: b  reason: collision with root package name */
    private Handler f10164b = new Handler(Looper.getMainLooper());

    /* renamed from: c  reason: collision with root package name */
    private Map<String, Map<String, String>> f10165c = new HashMap();

    private d9(Context context) {
        this.f10163a = context;
    }

    public static d9 a(Context context) {
        if (f10162d == null) {
            synchronized (d9.class) {
                if (f10162d == null) {
                    f10162d = new d9(context);
                }
            }
        }
        return f10162d;
    }

    private synchronized String a(String str, String str2) {
        if (this.f10165c != null && !TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                try {
                    Map<String, String> map = this.f10165c.get(str);
                    if (map == null) {
                        return "";
                    }
                    return map.get(str2);
                } catch (Throwable unused) {
                    return "";
                }
            }
        }
        return "";
    }

    private synchronized void b(String str, String str2, String str3) {
        if (this.f10165c == null) {
            this.f10165c = new HashMap();
        }
        Map<String, String> map = this.f10165c.get(str);
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(str2, str3);
        this.f10165c.put(str, map);
    }

    public synchronized String a(String str, String str2, String str3) {
        String a2 = a(str, str2);
        if (!TextUtils.isEmpty(a2)) {
            return a2;
        }
        return this.f10163a.getSharedPreferences(str, 4).getString(str2, str3);
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized void m5684a(String str, String str2, String str3) {
        b(str, str2, str3);
        this.f10164b.post(new e9(this, str, str2, str3));
    }
}
