package com.google.android.gms.common.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.p190e.C2775c;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.ac */
/* loaded from: classes.dex */
public class C2947ac {

    /* renamed from: a */
    private static final int f19754a = Process.myUid();

    /* renamed from: b */
    private static final Method f19755b = m18512a();

    /* renamed from: c */
    private static final Method f19756c = m18504b();

    /* renamed from: d */
    private static final Method f19757d = m18501c();

    /* renamed from: e */
    private static final Method f19758e = m18500d();

    /* renamed from: f */
    private static final Method f19759f = m18499e();

    /* renamed from: g */
    private static final Method f19760g = m18498f();

    /* renamed from: h */
    private static final Method f19761h = m18497g();

    private C2947ac() {
    }

    /* renamed from: a */
    private static WorkSource m18511a(int i, String str) {
        WorkSource workSource = new WorkSource();
        m18505a(workSource, i, str);
        return workSource;
    }

    @Nullable
    @KeepForSdk
    /* renamed from: a */
    public static WorkSource m18509a(Context context, @Nullable String str) {
        if (context == null || context.getPackageManager() == null || str == null) {
            return null;
        }
        try {
            ApplicationInfo a = C2775c.m19172a(context).m19177a(str, 0);
            if (a != null) {
                return m18511a(a.uid, str);
            }
            String valueOf = String.valueOf(str);
            Log.e("WorkSourceUtil", valueOf.length() != 0 ? "Could not get applicationInfo from package: ".concat(valueOf) : new String("Could not get applicationInfo from package: "));
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            String valueOf2 = String.valueOf(str);
            Log.e("WorkSourceUtil", valueOf2.length() != 0 ? "Could not find package: ".concat(valueOf2) : new String("Could not find package: "));
            return null;
        }
    }

    /* renamed from: a */
    private static void m18505a(WorkSource workSource, int i, @Nullable String str) {
        if (f19756c != null) {
            if (str == null) {
                str = "";
            }
            try {
                f19756c.invoke(workSource, Integer.valueOf(i), str);
            } catch (Exception e) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
            }
        } else {
            Method method = f19755b;
            if (method != null) {
                try {
                    method.invoke(workSource, Integer.valueOf(i));
                } catch (Exception e2) {
                    Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
                }
            }
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static WorkSource m18508a(Context context, String str, String str2) {
        if (context == null || context.getPackageManager() == null || str2 == null || str == null) {
            Log.w("WorkSourceUtil", "Unexpected null arguments");
            return null;
        }
        int b = m18503b(context, str);
        if (b < 0) {
            return null;
        }
        WorkSource workSource = new WorkSource();
        Method method = f19760g;
        if (method == null || f19761h == null) {
            m18505a(workSource, b, str);
        } else {
            try {
                Object invoke = method.invoke(workSource, new Object[0]);
                if (b != f19754a) {
                    f19761h.invoke(invoke, Integer.valueOf(b), str);
                }
                f19761h.invoke(invoke, Integer.valueOf(f19754a), str2);
            } catch (Exception e) {
                Log.w("WorkSourceUtil", "Unable to assign chained blame through WorkSource", e);
            }
        }
        return workSource;
    }

    /* renamed from: b */
    private static int m18502b(WorkSource workSource) {
        Method method = f19757d;
        if (method != null) {
            try {
                return ((Integer) method.invoke(workSource, new Object[0])).intValue();
            } catch (Exception e) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
            }
        }
        return 0;
    }

    @Nullable
    /* renamed from: a */
    private static String m18506a(WorkSource workSource, int i) {
        Method method = f19759f;
        if (method == null) {
            return null;
        }
        try {
            return (String) method.invoke(workSource, Integer.valueOf(i));
        } catch (Exception e) {
            Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
            return null;
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static List<String> m18507a(@Nullable WorkSource workSource) {
        int b = workSource == null ? 0 : m18502b(workSource);
        if (b == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i++) {
            String a = m18506a(workSource, i);
            if (!C2945aa.m18515b(a)) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }

    @KeepForSdk
    /* renamed from: a */
    public static boolean m18510a(Context context) {
        return (context == null || context.getPackageManager() == null || C2775c.m19172a(context).m19175a("android.permission.UPDATE_DEVICE_STATS", context.getPackageName()) != 0) ? false : true;
    }

    /* renamed from: b */
    private static int m18503b(Context context, String str) {
        try {
            ApplicationInfo a = C2775c.m19172a(context).m19177a(str, 0);
            if (a != null) {
                return a.uid;
            }
            String valueOf = String.valueOf(str);
            Log.e("WorkSourceUtil", valueOf.length() != 0 ? "Could not get applicationInfo from package: ".concat(valueOf) : new String("Could not get applicationInfo from package: "));
            return -1;
        } catch (PackageManager.NameNotFoundException unused) {
            String valueOf2 = String.valueOf(str);
            Log.e("WorkSourceUtil", valueOf2.length() != 0 ? "Could not find package: ".concat(valueOf2) : new String("Could not find package: "));
            return -1;
        }
    }

    /* renamed from: a */
    private static Method m18512a() {
        try {
            return WorkSource.class.getMethod("add", Integer.TYPE);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    private static Method m18504b() {
        if (C2972v.m18403g()) {
            try {
                return WorkSource.class.getMethod("add", Integer.TYPE, String.class);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: c */
    private static Method m18501c() {
        try {
            return WorkSource.class.getMethod("size", new Class[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static Method m18500d() {
        try {
            return WorkSource.class.getMethod("get", Integer.TYPE);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: e */
    private static Method m18499e() {
        if (C2972v.m18403g()) {
            try {
                return WorkSource.class.getMethod("getName", Integer.TYPE);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: f */
    private static final Method m18498f() {
        if (C2972v.m18395o()) {
            try {
                return WorkSource.class.getMethod("createWorkChain", new Class[0]);
            } catch (Exception e) {
                Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", e);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: g */
    private static final Method m18497g() {
        if (C2972v.m18395o()) {
            try {
                return Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", Integer.TYPE, String.class);
            } catch (Exception e) {
                Log.w("WorkSourceUtil", "Missing WorkChain class", e);
            }
        }
        return null;
    }
}
