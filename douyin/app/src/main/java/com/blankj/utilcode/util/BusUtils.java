package com.blankj.utilcode.util;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class BusUtils {
    private static final Object e = "nULl";
    private static final String f = "BusUtils";

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, List<b>> f3457a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Set<Object>> f3458b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, List<String>> f3459c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, Map<String, Object>> f3460d;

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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        final /* synthetic */ Object o0;
        final /* synthetic */ Object p0;
        final /* synthetic */ b q0;
        final /* synthetic */ boolean r0;

        a(Object obj, Object obj2, b bVar, boolean z) {
            this.o0 = obj;
            this.p0 = obj2;
            this.q0 = bVar;
            this.r0 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            BusUtils.this.c(this.o0, this.p0, this.q0, this.r0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        String f3461a;

        /* renamed from: b  reason: collision with root package name */
        String f3462b;

        /* renamed from: c  reason: collision with root package name */
        String f3463c;

        /* renamed from: d  reason: collision with root package name */
        String f3464d;
        String e;
        boolean f;
        String g;
        int h;
        Method i;
        List<String> j = new CopyOnWriteArrayList();

        b(String str, String str2, String str3, String str4, String str5, boolean z, String str6, int i) {
            this.f3461a = str;
            this.f3462b = str2;
            this.f3463c = str3;
            this.f3464d = str4;
            this.e = str5;
            this.f = z;
            this.g = str6;
            this.h = i;
        }

        private String a() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append(this.f3462b);
            sb.append("#");
            sb.append(this.f3463c);
            if ("".equals(this.f3464d)) {
                str = "()";
            } else {
                str = "(" + this.f3464d + " " + this.e + ")";
            }
            sb.append(str);
            return sb.toString();
        }

        public String toString() {
            return "BusInfo { tag : " + this.f3461a + ", desc: " + a() + ", sticky: " + this.f + ", threadMode: " + this.g + ", method: " + this.i + ", priority: " + this.h + " }";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private static final BusUtils f3465a = new BusUtils(null);

        private c() {
        }
    }

    /* synthetic */ BusUtils(a aVar) {
        this();
    }

    private void b() {
    }

    public static void b(@Nullable Object obj) {
        a().c(obj);
    }

    public static void c(@NonNull String str) {
        if (str != null) {
            c(str, e);
            return;
        }
        throw new NullPointerException("Argument 'tag' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void d(@Nullable Object obj) {
        a().e(obj);
    }

    private void e(Object obj) {
        if (obj != null) {
            String name = obj.getClass().getName();
            synchronized (this.f3458b) {
                Set<Object> set = this.f3458b.get(name);
                if (set != null && set.contains(obj)) {
                    set.remove(obj);
                    return;
                }
                Log.e(f, "The bus of <" + obj + "> was not registered before.");
            }
        }
    }

    public String toString() {
        return "BusUtils: " + this.f3457a;
    }

    private BusUtils() {
        this.f3457a = new ConcurrentHashMap();
        this.f3458b = new ConcurrentHashMap();
        this.f3459c = new ConcurrentHashMap();
        this.f3460d = new ConcurrentHashMap();
        b();
    }

    private void a(String str, String str2, String str3, String str4, String str5, boolean z, String str6) {
        a(str, str2, str3, str4, str5, z, str6, 0);
    }

    public static void b(@NonNull String str) {
        if (str != null) {
            a(str, e);
            return;
        }
        throw new NullPointerException("Argument 'tag' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void d(String str) {
        a().e(str);
    }

    private void a(String str, String str2, String str3, String str4, String str5, boolean z, String str6, int i) {
        List<b> list = this.f3457a.get(str);
        if (list == null) {
            list = new CopyOnWriteArrayList<>();
            this.f3457a.put(str, list);
        }
        list.add(new b(str, str2, str3, str4, str5, z, str6, i));
    }

    public static void c(@NonNull String str, Object obj) {
        if (str != null) {
            a().d(str, obj);
            return;
        }
        throw new NullPointerException("Argument 'tag' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    private void d(String str, Object obj) {
        List<b> list = this.f3457a.get(str);
        if (list == null) {
            Log.e(f, "The bus of tag <" + str + "> is not exists.");
            return;
        }
        for (b bVar : list) {
            if (!bVar.f) {
                a(obj, bVar, false);
            } else {
                synchronized (this.f3460d) {
                    Map<String, Object> map = this.f3460d.get(bVar.f3462b);
                    if (map == null) {
                        map = new ConcurrentHashMap<>();
                        this.f3460d.put(bVar.f3462b, map);
                    }
                    map.put(str, obj);
                }
                a(obj, bVar, true);
            }
        }
    }

    private void b(String str, Object obj) {
        a(str, obj, false);
    }

    private void b(Object obj, b bVar, boolean z) {
        b(null, obj, bVar, z);
    }

    public static String c() {
        return a().toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void b(Object obj, Object obj2, b bVar, boolean z) {
        char c2;
        a aVar = new a(obj, obj2, bVar, z);
        String str = bVar.g;
        switch (str.hashCode()) {
            case -1848936376:
                if (str.equals("SINGLE")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 2342:
                if (str.equals("IO")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 66952:
                if (str.equals("CPU")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 2358713:
                if (str.equals("MAIN")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 1980249378:
                if (str.equals("CACHED")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            b1.a(aVar);
        } else if (c2 == 1) {
            b1.g().execute(aVar);
        } else if (c2 == 2) {
            b1.e().execute(aVar);
        } else if (c2 == 3) {
            b1.d().execute(aVar);
        } else if (c2 != 4) {
            aVar.run();
        } else {
            b1.i().execute(aVar);
        }
    }

    private void c(@Nullable Object obj) {
        if (obj != null) {
            Class<?> cls = obj.getClass();
            String name = cls.getName();
            boolean z = false;
            synchronized (this.f3458b) {
                Set<Object> set = this.f3458b.get(name);
                if (set == null) {
                    set = new CopyOnWriteArraySet<>();
                    this.f3458b.put(name, set);
                    z = true;
                }
                if (set.contains(obj)) {
                    Log.w(f, "The bus of <" + obj + "> already registered.");
                    return;
                }
                set.add(obj);
                if (z) {
                    a(cls, name);
                }
                a(obj);
            }
        }
    }

    public static void a(@NonNull String str, @NonNull Object obj) {
        if (str == null) {
            throw new NullPointerException("Argument 'tag' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (obj != null) {
            a().b(str, obj);
        } else {
            throw new NullPointerException("Argument 'arg' of type Object (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    private static BusUtils a() {
        return c.f3465a;
    }

    private void a(Class<?> cls, String str) {
        if (this.f3459c.get(str) == null) {
            synchronized (this.f3459c) {
                if (this.f3459c.get(str) == null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    for (Map.Entry<String, List<b>> entry : this.f3457a.entrySet()) {
                        for (b bVar : entry.getValue()) {
                            try {
                                if (Class.forName(bVar.f3462b).isAssignableFrom(cls)) {
                                    copyOnWriteArrayList.add(entry.getKey());
                                    bVar.j.add(str);
                                }
                            } catch (ClassNotFoundException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    this.f3459c.put(str, copyOnWriteArrayList);
                }
            }
        }
    }

    private void e(String str) {
        List<b> list = this.f3457a.get(str);
        if (list == null) {
            Log.e(f, "The bus of tag <" + str + "> is not exists.");
            return;
        }
        for (b bVar : list) {
            if (bVar.f) {
                synchronized (this.f3460d) {
                    Map<String, Object> map = this.f3460d.get(bVar.f3462b);
                    if (map != null && map.containsKey(str)) {
                        map.remove(str);
                    }
                    return;
                }
            }
        }
    }

    static void b(String str, String str2, String str3, String str4, String str5, boolean z, String str6, int i) {
        a().a(str, str2, str3, str4, str5, z, str6, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Object obj, Object obj2, b bVar, boolean z) {
        Set<Object> hashSet = new HashSet<>();
        if (obj == null) {
            for (String str : bVar.j) {
                Set<Object> set = this.f3458b.get(str);
                if (set != null && !set.isEmpty()) {
                    hashSet.addAll(set);
                }
            }
            if (hashSet.size() == 0) {
                if (!z) {
                    Log.e(f, "The " + bVar + " was not registered before.");
                    return;
                }
                return;
            }
        } else {
            hashSet.add(obj);
        }
        a(obj2, bVar, hashSet);
    }

    private void a(Object obj) {
        Map<String, Object> map = this.f3460d.get(obj.getClass().getName());
        if (map != null) {
            synchronized (this.f3460d) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    a(obj, entry.getKey(), entry.getValue());
                }
            }
        }
    }

    private void a(Object obj, String str, Object obj2) {
        List<b> list = this.f3457a.get(str);
        if (list == null) {
            Log.e(f, "The bus of tag <" + str + "> is not exists.");
            return;
        }
        for (b bVar : list) {
            if (bVar.j.contains(obj.getClass().getName()) && bVar.f) {
                synchronized (this.f3460d) {
                    Map<String, Object> map = this.f3460d.get(bVar.f3462b);
                    if (map != null && map.containsKey(str)) {
                        a(obj, obj2, bVar, true);
                    }
                }
            }
        }
    }

    private void a(String str, Object obj, boolean z) {
        List<b> list = this.f3457a.get(str);
        if (list == null) {
            Log.e(f, "The bus of tag <" + str + "> is not exists.");
            if (this.f3457a.isEmpty()) {
                Log.e(f, "Please check whether the bus plugin is applied.");
                return;
            }
            return;
        }
        for (b bVar : list) {
            a(obj, bVar, z);
        }
    }

    private void a(Object obj, b bVar, boolean z) {
        a(null, obj, bVar, z);
    }

    private void a(Object obj, Object obj2, b bVar, boolean z) {
        if (bVar.i == null) {
            Method a2 = a(bVar);
            if (a2 != null) {
                bVar.i = a2;
            } else {
                return;
            }
        }
        b(obj, obj2, bVar, z);
    }

    private Method a(b bVar) {
        try {
            return "".equals(bVar.f3464d) ? Class.forName(bVar.f3462b).getDeclaredMethod(bVar.f3463c, new Class[0]) : Class.forName(bVar.f3462b).getDeclaredMethod(bVar.f3463c, a(bVar.f3464d));
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private Class a(String str) throws ClassNotFoundException {
        char c2;
        switch (str.hashCode()) {
            case -1325958191:
                if (str.equals("double")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 104431:
                if (str.equals("int")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 3039496:
                if (str.equals("byte")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 3052374:
                if (str.equals("char")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case 3327612:
                if (str.equals("long")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 64711720:
                if (str.equals("boolean")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 97526364:
                if (str.equals("float")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case 109413500:
                if (str.equals("short")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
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

    private void a(Object obj, b bVar, Set<Object> set) {
        try {
            if (obj == e) {
                for (Object obj2 : set) {
                    bVar.i.invoke(obj2, new Object[0]);
                }
                return;
            }
            for (Object obj3 : set) {
                bVar.i.invoke(obj3, obj);
            }
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }
}
