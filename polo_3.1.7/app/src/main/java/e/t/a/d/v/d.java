package e.t.a.d.v;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import e.t.a.d.v.g.a;
import e.t.a.d.v.g.b;
import e.t.a.d.v.g.c;
import e.t.a.d.v.g.e;
import e.t.a.d.v.g.f;
import e.t.a.d.v.g.g;
import java.util.concurrent.Future;

/* compiled from: PersistentLoader.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static volatile d f11795a;

    /* renamed from: b  reason: collision with root package name */
    public static Future<SharedPreferences> f11796b;

    public d(Context context) {
        context.getApplicationContext();
        f11796b = new f().a(context, "com.slzhibo.live.analytics.SensorsDataAPI");
    }

    public static d a(Context context) {
        if (f11795a == null) {
            f11795a = new d(context);
        }
        return f11795a;
    }

    public static e.t.a.d.v.g.d a(String str) {
        if (f11795a == null) {
            throw new RuntimeException("you should call 'PersistentLoader.initLoader(Context)' first");
        } else if (TextUtils.isEmpty(str)) {
            return null;
        } else {
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1173524450:
                    if (str.equals("session_interval_time")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -951089033:
                    if (str.equals("super_properties")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 791585128:
                    if (str.equals("app_start_time")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 947194773:
                    if (str.equals("sensorsdata_sdk_configuration")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 1521941740:
                    if (str.equals("app_end_data")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 1522425871:
                    if (str.equals("app_end_time")) {
                        c2 = 1;
                        break;
                    }
                    break;
            }
            if (c2 == 0) {
                return new a(f11796b);
            }
            if (c2 == 1) {
                return new b(f11796b);
            }
            if (c2 == 2) {
                return new f(f11796b);
            }
            if (c2 == 3) {
                return new c(f11796b);
            }
            if (c2 == 4) {
                return new e(f11796b);
            }
            if (c2 != 5) {
                return null;
            }
            return new g(f11796b);
        }
    }
}
