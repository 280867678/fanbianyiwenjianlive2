package cn.jiguang.p117g;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import cn.jiguang.android.BuildConfig;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p111bq.C1150d;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cn.jiguang.g.b */
/* loaded from: classes.dex */
public class C1193b {

    /* renamed from: a */
    private static final Map<String, SharedPreferences> f6141a = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jiguang.g.b$a */
    /* loaded from: classes.dex */
    public static class C1195a {

        /* renamed from: a */
        private static Handler f6144a;

        /* renamed from: b */
        private static final Object f6145b = new Object();

        /* renamed from: c */
        private static final LinkedList<Runnable> f6146c = new LinkedList<>();

        /* renamed from: d */
        private static boolean f6147d = true;

        /* renamed from: e */
        private static final Object f6148e = new Object();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: cn.jiguang.g.b$a$a */
        /* loaded from: classes.dex */
        public static class HandlerC1196a extends Handler {
            HandlerC1196a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    C1146d.m19769a("FUTURE_TASK", new AbstractRunnableC1142b() { // from class: cn.jiguang.g.b.a.a.1
                        @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
                        /* renamed from: a */
                        public void mo19294a() {
                            C1195a.m19308c();
                        }
                    });
                }
            }
        }

        /* renamed from: a */
        public static void m19310a(Runnable runnable, boolean z) {
            try {
                Handler b = m19309b();
                if (b != null) {
                    synchronized (f6145b) {
                        f6146c.add(runnable);
                        if (!z || !f6147d) {
                            b.sendEmptyMessage(1);
                        } else {
                            b.sendEmptyMessageDelayed(1, 100L);
                        }
                    }
                }
            } catch (Throwable th) {
                C1037c.m20337g("Sp", "sp task add queue failed, " + th.getMessage());
            }
        }

        /* renamed from: b */
        private static Handler m19309b() {
            if (f6144a == null) {
                synchronized (f6145b) {
                    if (f6144a == null) {
                        f6144a = new HandlerC1196a(Looper.getMainLooper());
                    }
                }
            }
            return f6144a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static void m19308c() {
            LinkedList linkedList;
            try {
                long currentTimeMillis = System.currentTimeMillis();
                synchronized (f6148e) {
                    synchronized (f6145b) {
                        linkedList = (LinkedList) f6146c.clone();
                        f6146c.clear();
                        Handler b = m19309b();
                        if (b != null) {
                            b.removeMessages(1);
                        }
                    }
                    if (linkedList.size() > 0) {
                        Iterator it2 = linkedList.iterator();
                        while (it2.hasNext()) {
                            ((Runnable) it2.next()).run();
                        }
                        if (JConstants.INTERNAL_USE && JConstants.DEBUG_MODE) {
                            C1037c.m20344c("Sp", "sp processing " + linkedList.size() + " items took " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                        }
                    }
                }
            } catch (Throwable th) {
                C1037c.m20337g("Sp", "sp commit task error, " + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    public static <T> T m19325a(Context context, C1192a<T> aVar) {
        T t = (T) m19318b(context, aVar);
        return t != null ? t : aVar.f6138e;
    }

    /* renamed from: a */
    private static <T> T m19319a(SharedPreferences sharedPreferences, String str, T t) {
        if (sharedPreferences != null && sharedPreferences.contains(str)) {
            try {
                if (t instanceof Boolean) {
                    return (T) Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) t).booleanValue()));
                }
                if (t instanceof String) {
                    return (T) sharedPreferences.getString(str, (String) t);
                }
                if (t instanceof Integer) {
                    return (T) Integer.valueOf(sharedPreferences.getInt(str, ((Integer) t).intValue()));
                }
                if (t instanceof Long) {
                    return (T) Long.valueOf(sharedPreferences.getLong(str, ((Long) t).longValue()));
                }
                if (t instanceof Float) {
                    return (T) Float.valueOf(sharedPreferences.getFloat(str, ((Float) t).floatValue()));
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static <T> void m19324a(Context context, C1192a<T> aVar, C1192a<T> aVar2) {
        Object b;
        if (m19318b(context, aVar) == null && (b = m19318b(context, aVar2)) != null) {
            m19321a(context, aVar.m19365a((C1192a<T>) b));
            m19321a(context, aVar2.m19365a((C1192a<T>) null));
        }
    }

    /* renamed from: a */
    public static void m19323a(Context context, String str) {
        SharedPreferences e = m19312e(context, str);
        if (e != null) {
            e.edit().clear().apply();
        }
    }

    /* renamed from: a */
    private static void m19322a(final Context context, boolean z, final C1192a<?>... aVarArr) {
        try {
            AbstractRunnableC1142b bVar = new AbstractRunnableC1142b() { // from class: cn.jiguang.g.b.1
                @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
                /* renamed from: a */
                public void mo19294a() {
                    C1192a[] aVarArr2;
                    SharedPreferences e;
                    try {
                        HashMap hashMap = new HashMap();
                        for (C1192a aVar : aVarArr) {
                            SharedPreferences.Editor editor = (SharedPreferences.Editor) hashMap.get(aVar.f6136c);
                            if (editor == null && (e = C1193b.m19312e(context, aVar.f6136c)) != null) {
                                editor = e.edit();
                                hashMap.put(aVar.f6136c, editor);
                            }
                            C1193b.m19315b(editor, aVar.f6137d, aVar.f6138e, aVar.f6140g);
                        }
                        for (String str : hashMap.keySet()) {
                            SharedPreferences.Editor editor2 = (SharedPreferences.Editor) hashMap.get(str);
                            if (editor2 != null && !editor2.commit()) {
                                C1037c.m20337g("Sp", "sp commit failed, sp_file: " + str);
                            }
                        }
                    } catch (Throwable th) {
                        C1037c.m20337g("Sp", "sp commit failed, " + th.getMessage());
                    }
                }
            };
            if (z) {
                C1195a.m19310a(bVar, false);
            } else {
                bVar.run();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m19321a(Context context, C1192a<?>... aVarArr) {
        if (aVarArr != null && aVarArr.length > 0) {
            if (m19326a()) {
                C1037c.m20344c("Sp", "main thread, async sp set");
                m19322a(context, true, aVarArr);
                return;
            }
            m19316b(context, aVarArr);
        }
    }

    /* renamed from: a */
    private static boolean m19326a() {
        try {
            return Looper.getMainLooper().getThread().getId() == Thread.currentThread().getId();
        } catch (Throwable th) {
            C1037c.m20337g("Sp", "[isMainThread] failed:" + th.getMessage());
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static <T> T m19318b(Context context, C1192a<T> aVar) {
        Object a = m19319a(m19312e(context, aVar.f6136c), aVar.f6137d, aVar.f6138e);
        if (a == null && aVar.f6139f) {
            a = (T) m19319a(m19313d(context, aVar.f6136c), aVar.f6137d, aVar.f6138e);
        }
        if (a == null) {
            return null;
        }
        if (aVar.f6140g && (a instanceof String)) {
            String str = (String) a;
            if (str.length() > 0) {
                a = (T) C1150d.m19727b(str);
            }
        }
        aVar.m19365a((C1192a<T>) a);
        return (T) a;
    }

    /* renamed from: b */
    public static void m19316b(Context context, C1192a<?>... aVarArr) {
        if (aVarArr != null && aVarArr.length > 0) {
            m19322a(context, false, aVarArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static <T> void m19315b(SharedPreferences.Editor editor, String str, T t, boolean z) {
        if (editor == null) {
            return;
        }
        if (t == null) {
            editor.remove(str);
        } else if (t instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) t).booleanValue());
        } else if (t instanceof String) {
            if (z) {
                String str2 = (String) t;
                if (str2.length() > 0) {
                    t = (T) C1150d.m19736a(str2);
                }
            }
            editor.putString(str, (String) t);
        } else if (t instanceof Integer) {
            editor.putInt(str, ((Integer) t).intValue());
        } else if (t instanceof Long) {
            editor.putLong(str, ((Long) t).longValue());
        } else if (t instanceof Float) {
            editor.putFloat(str, ((Float) t).floatValue());
        }
    }

    /* renamed from: c */
    private static void m19314c(Context context, String str) {
        C1192a G;
        C1192a<String> G2;
        String str2;
        C1192a<String> i;
        String str3 = (String) m19325a(context, C1192a.m19327z());
        if ((TextUtils.isEmpty(str3) || str3.startsWith("1.")) && BuildConfig.VERSION_NAME.startsWith("2.")) {
            if (str.equals(C1192a.f6134a)) {
                m19324a(context, C1192a.m19341l(), C1192a.m19341l().m19346h("cn.jpush.android.user.profile"));
                m19324a(context, C1192a.m19340m(), C1192a.m19340m().m19346h("cn.jpush.android.user.profile"));
                G = C1192a.m19339n();
                i = C1192a.m19339n().m19346h("cn.jpush.android.user.profile");
            } else if (str.equals("cn.jiguang.sdk.user.set.profile")) {
                m19324a(context, C1192a.m19338o(), C1192a.m19338o().m19346h("cn.jpush.preferences.v2"));
                G = C1192a.m19337p();
                i = C1192a.m19337p().m19365a((C1192a<String>) "cn.jpush.android.user.profile");
            } else {
                if (str.equals("cn.jiguang.sdk.user.profile")) {
                    m19324a(context, C1192a.m19351f(), C1192a.m19351f().m19346h("cn.jpush.android.user.profile").m19344i("device_uid"));
                    m19324a(context, C1192a.m19349g(), C1192a.m19349g().m19346h("cn.jpush.android.user.profile").m19344i("device_registration_id"));
                    G = C1192a.m19347h();
                    G2 = C1192a.m19347h().m19346h("cn.jpush.android.user.profile");
                    str2 = "device_password";
                } else if (str.equals("cn.jiguang.sdk.address")) {
                    m19324a(context, C1192a.m19372S(), C1192a.m19372S().m19346h("cn.jpush.android.user.profile").m19344i("conn"));
                    G = C1192a.m19371T();
                    G2 = C1192a.m19371T().m19346h("cn.jpush.android.user.profile");
                    str2 = "srv";
                } else if (str.equals(C1192a.f6135b)) {
                    m19324a(context, C1192a.m19385F(), C1192a.m19385F().m19344i("device_registered_appkey"));
                    G = C1192a.m19384G();
                    G2 = C1192a.m19384G();
                    str2 = "imei";
                } else {
                    return;
                }
                i = G2.m19344i(str2);
            }
            m19324a(context, G, i);
        }
    }

    /* renamed from: d */
    private static SharedPreferences m19313d(Context context, String str) {
        Context appContext = JConstants.getAppContext(context);
        if (appContext == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 11) {
            appContext.getSharedPreferences(str, 4);
        }
        return appContext.getSharedPreferences(str, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static SharedPreferences m19312e(Context context, String str) {
        Context appContext;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        SharedPreferences sharedPreferences = f6141a.get(str);
        if (sharedPreferences != null || (appContext = JConstants.getAppContext(context)) == null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = appContext.getSharedPreferences(str, 0);
        f6141a.put(str, sharedPreferences2);
        m19314c(appContext, str);
        return sharedPreferences2;
    }
}
