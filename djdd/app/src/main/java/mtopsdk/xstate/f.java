package mtopsdk.xstate;

import android.content.Context;
import android.content.IntentFilter;
import com.ali.auth.third.login.LoginConstants;
import f.b.c.e;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.xstate.a.a;

/* compiled from: XStateDelegate.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static ConcurrentHashMap<String, String> f12996a;

    /* renamed from: b  reason: collision with root package name */
    private static a f12997b;

    /* renamed from: c  reason: collision with root package name */
    private static Context f12998c;

    /* renamed from: d  reason: collision with root package name */
    private static volatile boolean f12999d;

    public static void a(Context context) {
        if (!f12999d) {
            try {
                if (f12999d) {
                    return;
                }
                if (context == null) {
                    e.b("mtopsdk.XStateDelegate", "[checkInit]parameter context for init(Context context) is null.");
                    return;
                }
                if (f12996a == null) {
                    f12996a = new ConcurrentHashMap<>();
                }
                f12998c = context;
                if (f12997b == null) {
                    f12997b = new a();
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    context.registerReceiver(f12997b, intentFilter);
                }
                f12999d = true;
                if (e.a(e.a.InfoEnable)) {
                    e.c("mtopsdk.XStateDelegate", "[checkInit] init XState OK,isInit=" + f12999d);
                }
            } catch (Throwable th) {
                e.b("mtopsdk.XStateDelegate", "[checkInit] checkInit error --" + th.toString());
            }
        }
    }

    public static String b(String str) {
        if (f12996a == null || str == null) {
            return null;
        }
        if (e.a(e.a.DebugEnable)) {
            e.a("mtopsdk.XStateDelegate", "remove XState key=" + str);
        }
        return f12996a.remove(str);
    }

    public static void a() {
        if (f12999d) {
            try {
                if (f12999d) {
                    if (f12996a != null) {
                        f12996a.clear();
                        f12996a = null;
                    }
                    if (f12998c == null) {
                        e.b("mtopsdk.XStateDelegate", "[unInit] context in Class XState is null.");
                        return;
                    }
                    if (f12997b != null) {
                        f12998c.unregisterReceiver(f12997b);
                        f12997b = null;
                    }
                    f12999d = false;
                    if (e.a(e.a.InfoEnable)) {
                        e.c("mtopsdk.XStateDelegate", "[unInit] unInit XState OK,isInit=" + f12999d);
                    }
                }
            } catch (Exception e2) {
                e.b("mtopsdk.XStateDelegate", "[unInit] unInit error --" + e2.toString());
            }
        }
    }

    public static String a(String str) {
        ConcurrentHashMap<String, String> concurrentHashMap = f12996a;
        if (concurrentHashMap == null || str == null) {
            return null;
        }
        return concurrentHashMap.get(str);
    }

    public static void a(String str, String str2) {
        ConcurrentHashMap<String, String> concurrentHashMap = f12996a;
        if (concurrentHashMap != null && str != null && str2 != null) {
            concurrentHashMap.put(str, str2);
            if (e.a(e.a.DebugEnable)) {
                e.a("mtopsdk.XStateDelegate", "[setValue]set  XStateID succeed," + str + LoginConstants.EQUAL + str2);
            }
        } else if (e.a(e.a.DebugEnable)) {
            e.a("mtopsdk.XStateDelegate", "[setValue]set  XStateID failed,key=" + str + ",value=" + str2);
        }
    }
}
