package mtopsdk.xstate;

import android.content.Context;
import android.os.RemoteException;
import com.ali.auth.third.core.model.Constants;
import com.ali.auth.third.login.LoginConstants;
import com.stub.StubApp;
import com.ta.utdid2.device.UTDevice;
import f.b.c.a;
import f.b.c.d;
import f.b.c.e;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: XState.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    private static a<mtopsdk.xstate.d.a> f12985b;

    /* renamed from: a  reason: collision with root package name */
    private static final ConcurrentHashMap<String, String> f12984a = new ConcurrentHashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private static AtomicBoolean f12986c = new AtomicBoolean(false);

    /* renamed from: d  reason: collision with root package name */
    static volatile AtomicBoolean f12987d = new AtomicBoolean(false);

    /* renamed from: e  reason: collision with root package name */
    private static Context f12988e = null;

    public static void a(Context context, HashMap<String, Object> hashMap) {
        if (hashMap != null) {
            try {
                String str = (String) hashMap.get("deviceId");
                if (str != null) {
                    f12984a.put(LoginConstants.UTDID, str);
                }
            } catch (Throwable unused) {
                e.b("mtopsdk.XState", "[init]init error, params get exception");
                return;
            }
        }
        a(context);
    }

    public static String b(String str) {
        return b(null, str);
    }

    public static String c() {
        return a("lat");
    }

    public static String d() {
        return a("lng");
    }

    public static String e() {
        return a("nq");
    }

    public static String f() {
        return a("netType");
    }

    public static String g() {
        return a("t_offset");
    }

    public static boolean h() {
        String a2 = a("AppBackground");
        if (a2 != null) {
            try {
                return Boolean.valueOf(a2).booleanValue();
            } catch (Exception unused) {
                e.b("mtopsdk.XState", "[isAppBackground] parse KEY_APP_BACKGROUND error");
            }
        }
        return false;
    }

    public static void i() {
        if (b()) {
            try {
                f12985b.b().E();
            } catch (RemoteException e2) {
                e.a("mtopsdk.XState", "[unInit] unInit error", e2);
            }
        }
        f12984a.clear();
        f12986c.set(false);
    }

    public static String b(String str, String str2) {
        if (d.a(str2)) {
            return null;
        }
        if (d.c(str)) {
            str2 = d.a(str, str2);
        }
        if (!b() || !f12987d.get()) {
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.XState", "[removeKey]Attention :Use XState Local Mode: key:" + str2);
            }
            f12984a.remove(str2);
        } else {
            try {
                return f12985b.b().f(str2);
            } catch (Exception e2) {
                e.a("mtopsdk.XState", "[removeKey] IXState.removeKey(key) failed,key:" + str2, e2);
                if (e.a(e.a.InfoEnable)) {
                    e.c("mtopsdk.XState", "[removeKey]Attention :Use XState Local Mode: key:" + str2);
                }
                f12984a.remove(str2);
            }
        }
        return null;
    }

    public static void c(String str, String str2) {
        a(null, str, str2);
    }

    public static void a(Context context) {
        String utdid;
        if (context == null) {
            e.b("mtopsdk.XState", "[init]init error,context is null");
        } else if (f12986c.compareAndSet(false, true)) {
            f12988e = StubApp.getOrigApplicationContext(context.getApplicationContext());
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.XState", "[init]XState init called");
            }
            try {
                String g2 = mtopsdk.xstate.g.a.g(context);
                if (g2 != null) {
                    f12984a.put(Constants.UA, g2);
                }
                if (f12984a.get(LoginConstants.UTDID) == null && (utdid = UTDevice.getUtdid(context)) != null) {
                    f12984a.put(LoginConstants.UTDID, utdid);
                }
                f12984a.put("t_offset", "0");
            } catch (Throwable th) {
                e.a("mtopsdk.XState", "[initPhoneInfo]initPhoneInfo error", th);
            }
            if (f12985b == null) {
                c cVar = new c(mtopsdk.xstate.d.a.class, XStateService.class);
                f12985b = cVar;
                cVar.a(context);
                return;
            }
            a();
        }
    }

    private static boolean b() {
        a<mtopsdk.xstate.d.a> aVar = f12985b;
        if (aVar == null) {
            return false;
        }
        if (aVar.b() != null) {
            return true;
        }
        f12985b.a(f12988e);
        return false;
    }

    public static void a(boolean z) {
        c("AppBackground", String.valueOf(z));
    }

    public static String a(String str) {
        return a((String) null, str);
    }

    public static String a(String str, String str2) {
        if (d.a(str2)) {
            return null;
        }
        if (d.c(str)) {
            str2 = d.a(str, str2);
        }
        if (!b() || !f12987d.get()) {
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.XState", "[getValue]Attention :Use XState Local Mode: key:" + str2);
            }
            return f12984a.get(str2);
        }
        try {
            return f12985b.b().e(str2);
        } catch (Exception e2) {
            e.a("mtopsdk.XState", "[getValue] IXState.getValue(Key) failed,key:" + str2, e2);
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.XState", "[getValue]Attention :Use XState Local Mode: key:" + str2);
            }
            return f12984a.get(str2);
        }
    }

    public static void a(String str, String str2, String str3) {
        if (!d.a(str2) && !d.a(str3)) {
            if (d.c(str)) {
                str2 = d.a(str, str2);
            }
            if (!b() || !f12987d.get()) {
                if (e.a(e.a.WarnEnable)) {
                    e.c("mtopsdk.XState", "[setValue]Attention :Use XState Local Mode: key:" + str2 + ",value:" + str3);
                }
                f12984a.put(str2, str3);
                return;
            }
            try {
                f12985b.b().c(str2, str3);
            } catch (Exception e2) {
                e.a("mtopsdk.XState", "[setValue] IXState.setValue(key,value) failed,key:" + str2 + ",value:" + str3, e2);
                if (e.a(e.a.InfoEnable)) {
                    e.c("mtopsdk.XState", "[setValue]Attention :Use XState Local Mode: key:" + str2 + ",value:" + str3);
                }
                f12984a.put(str2, str3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a() {
        if (b()) {
            mtopsdk.xstate.d.a b2 = f12985b.b();
            try {
                b2.init();
                for (Map.Entry<String, String> entry : f12984a.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    try {
                        b2.c(key, value);
                        if (e.a(e.a.InfoEnable)) {
                            e.c("mtopsdk.XState", "[syncToRemote] sync succeed, key:" + key + ",value:" + value);
                        }
                    } catch (Exception e2) {
                        e.a("mtopsdk.XState", "[syncToRemote] sync error, key:" + key + ",value:" + value, e2);
                    }
                }
                f12987d.compareAndSet(false, true);
            } catch (Throwable th) {
                e.a("mtopsdk.XState", "syncToRemote error.", th);
            }
        }
    }
}
