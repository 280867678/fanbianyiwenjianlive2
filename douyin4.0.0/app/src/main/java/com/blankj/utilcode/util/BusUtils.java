package com.blankj.utilcode.util;

import android.util.Log;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class BusUtils {

    /* renamed from: a */
    private static final Object f12290a = "nULl";

    /* renamed from: b */
    private static final String f12291b = "BusUtils";

    /* renamed from: c */
    private final Map<String, List<C1864a>> f12292c;

    /* renamed from: d */
    private final Map<String, Set<Object>> f12293d;

    /* renamed from: e */
    private final Map<String, List<String>> f12294e;

    /* renamed from: f */
    private final Map<String, Map<String, Object>> f12295f;

    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.CLASS)
    /* loaded from: classes.dex */
    public @interface Bus {
        int priority() default 0;

        boolean sticky() default false;

        String tag();

        ThreadMode threadMode() default ThreadMode.POSTING;
    }

    /* loaded from: classes.dex */
    public enum ThreadMode {
        MAIN,
        IO,
        CPU,
        CACHED,
        SINGLE,
        POSTING
    }

    /* renamed from: b */
    private void m31564b() {
    }

    private BusUtils() {
        this.f12292c = new HashMap();
        this.f12293d = new ConcurrentHashMap();
        this.f12294e = new ConcurrentHashMap();
        this.f12295f = new ConcurrentHashMap();
        m31564b();
    }

    /* renamed from: a */
    private void m31566a(String str, String str2, String str3, String str4, String str5, boolean z, String str6) {
        m31558b(str, str2, str3, str4, str5, z, str6, 0);
    }

    /* renamed from: b */
    private void m31558b(String str, String str2, String str3, String str4, String str5, boolean z, String str6, int i) {
        List<C1864a> list = this.f12292c.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f12292c.put(str, list);
        }
        list.add(new C1864a(str2, str3, str4, str5, z, str6, i));
    }

    /* renamed from: a */
    public static void m31571a(Object obj) {
        m31557c().m31556c(obj);
    }

    /* renamed from: b */
    public static void m31563b(Object obj) {
        m31557c().m31549e(obj);
    }

    /* renamed from: a */
    public static void m31570a(String str) {
        m31569a(str, f12290a);
    }

    /* renamed from: a */
    public static void m31569a(String str, Object obj) {
        m31557c().m31554c(str, obj);
    }

    /* renamed from: b */
    public static void m31562b(String str) {
        m31561b(str, f12290a);
    }

    /* renamed from: b */
    public static void m31561b(String str, Object obj) {
        m31557c().m31550d(str, obj);
    }

    /* renamed from: c */
    public static void m31555c(String str) {
        m31557c().m31548e(str);
    }

    /* renamed from: a */
    public static String m31574a() {
        return m31557c().toString();
    }

    public String toString() {
        return "BusUtils: " + this.f12292c;
    }

    /* renamed from: c */
    private static BusUtils m31557c() {
        return C1865b.f12312a;
    }

    /* renamed from: c */
    private void m31556c(Object obj) {
        if (obj != null) {
            Class<?> cls = obj.getClass();
            String name = cls.getName();
            synchronized (this.f12293d) {
                Set<Object> set = this.f12293d.get(name);
                if (set == null) {
                    set = new CopyOnWriteArraySet<>();
                    this.f12293d.put(name, set);
                }
                set.add(obj);
            }
            if (this.f12294e.get(name) == null) {
                synchronized (this.f12294e) {
                    if (this.f12294e.get(name) == null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                        for (Map.Entry<String, List<C1864a>> entry : this.f12292c.entrySet()) {
                            for (C1864a aVar : entry.getValue()) {
                                try {
                                    if (Class.forName(aVar.f12303a).isAssignableFrom(cls)) {
                                        copyOnWriteArrayList.add(entry.getKey());
                                        aVar.f12311i.add(name);
                                    }
                                } catch (ClassNotFoundException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                        this.f12294e.put(name, copyOnWriteArrayList);
                    }
                }
            }
            m31552d(obj);
        }
    }

    /* renamed from: d */
    private void m31552d(Object obj) {
        Map<String, Object> map = this.f12295f.get(obj.getClass().getName());
        if (map != null) {
            synchronized (this.f12295f) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    m31559b(entry.getKey(), entry.getValue(), true);
                }
            }
        }
    }

    /* renamed from: e */
    private void m31549e(Object obj) {
        if (obj != null) {
            String name = obj.getClass().getName();
            synchronized (this.f12293d) {
                Set<Object> set = this.f12293d.get(name);
                if (set != null && set.contains(obj)) {
                    set.remove(obj);
                    return;
                }
                Log.e(f12291b, "The bus of <" + obj + "> was not registered before.");
            }
        }
    }

    /* renamed from: c */
    private void m31554c(String str, Object obj) {
        m31567a(str, obj, false);
    }

    /* renamed from: a */
    private void m31567a(String str, Object obj, boolean z) {
        List<C1864a> list = this.f12292c.get(str);
        if (list == null) {
            Log.e(f12291b, "The bus of tag <" + str + "> is not exists.");
            return;
        }
        for (C1864a aVar : list) {
            m31568a(str, obj, aVar, z);
        }
    }

    /* renamed from: a */
    private void m31568a(String str, Object obj, C1864a aVar, boolean z) {
        if (aVar.f12310h == null) {
            Method a = m31573a(aVar);
            if (a != null) {
                aVar.f12310h = a;
            } else {
                return;
            }
        }
        m31560b(str, obj, aVar, z);
    }

    /* renamed from: a */
    private Method m31573a(C1864a aVar) {
        try {
            return "".equals(aVar.f12305c) ? Class.forName(aVar.f12303a).getDeclaredMethod(aVar.f12304b, new Class[0]) : Class.forName(aVar.f12303a).getDeclaredMethod(aVar.f12304b, m31551d(aVar.f12305c));
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: d */
    private Class m31551d(String str) throws ClassNotFoundException {
        char c;
        switch (str.hashCode()) {
            case -1325958191:
                if (str.equals("double")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 104431:
                if (str.equals("int")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 3039496:
                if (str.equals("byte")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 3052374:
                if (str.equals("char")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 3327612:
                if (str.equals("long")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 64711720:
                if (str.equals("boolean")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 97526364:
                if (str.equals("float")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 109413500:
                if (str.equals("short")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return Boolean.TYPE;
            case 1:
                return Integer.TYPE;
            case 2:
                return Long.TYPE;
            case 3:
                return Short.TYPE;
            case 4:
                return Byte.TYPE;
            case 5:
                return Double.TYPE;
            case 6:
                return Float.TYPE;
            case 7:
                return Character.TYPE;
            default:
                return Class.forName(str);
        }
    }

    /* renamed from: b */
    private void m31560b(final String str, final Object obj, final C1864a aVar, final boolean z) {
        char c;
        Runnable runnable = new Runnable() { // from class: com.blankj.utilcode.util.BusUtils.1
            @Override // java.lang.Runnable
            public void run() {
                BusUtils.this.m31553c(str, obj, aVar, z);
            }
        };
        String str2 = aVar.f12308f;
        int hashCode = str2.hashCode();
        if (hashCode == -1848936376) {
            if (str2.equals("SINGLE")) {
                c = 4;
            }
            c = 65535;
        } else if (hashCode == 2342) {
            if (str2.equals("IO")) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == 66952) {
            if (str2.equals("CPU")) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != 2358713) {
            if (hashCode == 1980249378 && str2.equals("CACHED")) {
                c = 3;
            }
            c = 65535;
        } else {
            if (str2.equals("MAIN")) {
                c = 0;
            }
            c = 65535;
        }
        switch (c) {
            case 0:
                ThreadUtils.m30255a(runnable);
                return;
            case 1:
                ThreadUtils.m30214e().execute(runnable);
                return;
            case 2:
                ThreadUtils.m30209f().execute(runnable);
                return;
            case 3:
                ThreadUtils.m30222d().execute(runnable);
                return;
            case 4:
                ThreadUtils.m30232c().execute(runnable);
                return;
            default:
                runnable.run();
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m31553c(String str, Object obj, C1864a aVar, boolean z) {
        HashSet<Object> hashSet = new HashSet();
        for (String str2 : aVar.f12311i) {
            Set<Object> set = this.f12293d.get(str2);
            if (set != null && !set.isEmpty()) {
                hashSet.addAll(set);
            }
        }
        if (hashSet.size() != 0) {
            try {
                if (obj == f12290a) {
                    for (Object obj2 : hashSet) {
                        aVar.f12310h.invoke(obj2, new Object[0]);
                    }
                    return;
                }
                for (Object obj3 : hashSet) {
                    aVar.f12310h.invoke(obj3, obj);
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        } else if (!z) {
            Log.e(f12291b, "The bus of tag <" + str + "> was not registered before.");
        }
    }

    /* renamed from: d */
    private void m31550d(String str, Object obj) {
        m31559b(str, obj, false);
    }

    /* renamed from: b */
    private void m31559b(String str, Object obj, boolean z) {
        List<C1864a> list = this.f12292c.get(str);
        if (list == null) {
            Log.e(f12291b, "The bus of tag <" + str + "> is not exists.");
            return;
        }
        for (C1864a aVar : list) {
            if (aVar.f12307e) {
                synchronized (this.f12295f) {
                    Map<String, Object> map = this.f12295f.get(aVar.f12303a);
                    if (map == null) {
                        map = new HashMap<>();
                        this.f12295f.put(aVar.f12303a, map);
                    }
                    map.put(str, obj);
                }
                m31568a(str, obj, aVar, true);
            } else if (!z) {
                m31568a(str, obj, aVar, false);
            }
        }
    }

    /* renamed from: e */
    private void m31548e(String str) {
        List<C1864a> list = this.f12292c.get(str);
        if (list == null) {
            Log.e(f12291b, "The bus of tag <" + str + "> is not exists.");
            return;
        }
        for (C1864a aVar : list) {
            if (!aVar.f12307e) {
                Log.e(f12291b, "The bus of tag <" + str + "> is not sticky.");
                return;
            }
            synchronized (this.f12295f) {
                Map<String, Object> map = this.f12295f.get(aVar.f12303a);
                if (map != null && map.containsKey(str)) {
                    map.remove(str);
                }
                Log.e(f12291b, "The sticky bus of tag <" + str + "> didn't post.");
                return;
            }
        }
    }

    /* renamed from: a */
    static void m31565a(String str, String str2, String str3, String str4, String str5, boolean z, String str6, int i) {
        m31557c().m31558b(str, str2, str3, str4, str5, z, str6, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.BusUtils$a */
    /* loaded from: classes.dex */
    public static final class C1864a {

        /* renamed from: a */
        String f12303a;

        /* renamed from: b */
        String f12304b;

        /* renamed from: c */
        String f12305c;

        /* renamed from: d */
        String f12306d;

        /* renamed from: e */
        boolean f12307e;

        /* renamed from: f */
        String f12308f;

        /* renamed from: g */
        int f12309g;

        /* renamed from: h */
        Method f12310h;

        /* renamed from: i */
        List<String> f12311i = new CopyOnWriteArrayList();

        C1864a(String str, String str2, String str3, String str4, boolean z, String str5, int i) {
            this.f12303a = str;
            this.f12304b = str2;
            this.f12305c = str3;
            this.f12306d = str4;
            this.f12307e = z;
            this.f12308f = str5;
            this.f12309g = i;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("BusInfo { desc: ");
            sb.append(this.f12303a);
            sb.append("#");
            sb.append(this.f12304b);
            if ("".equals(this.f12305c)) {
                str = "()";
            } else {
                str = "(" + this.f12305c + " " + this.f12306d + ")";
            }
            sb.append(str);
            sb.append(", sticky: ");
            sb.append(this.f12307e);
            sb.append(", threadMode: ");
            sb.append(this.f12308f);
            sb.append(", method: ");
            sb.append(this.f12310h);
            sb.append(", priority: ");
            sb.append(this.f12309g);
            sb.append(" }");
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.BusUtils$b */
    /* loaded from: classes.dex */
    public static class C1865b {

        /* renamed from: a */
        private static final BusUtils f12312a = new BusUtils();

        private C1865b() {
        }
    }
}
