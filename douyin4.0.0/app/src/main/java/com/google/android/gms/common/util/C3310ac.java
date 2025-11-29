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
import com.google.android.gms.common.p210e.C3138c;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.ac */
/* loaded from: classes.dex */
public class C3310ac {

    /* renamed from: a */
    private static final int f21780a = Process.myUid();

    /* renamed from: b */
    private static final Method f21781b = m21097a();

    /* renamed from: c */
    private static final Method f21782c = m21089b();

    /* renamed from: d */
    private static final Method f21783d = m21086c();

    /* renamed from: e */
    private static final Method f21784e = m21085d();

    /* renamed from: f */
    private static final Method f21785f = m21084e();

    /* renamed from: g */
    private static final Method f21786g = m21083f();

    /* renamed from: h */
    private static final Method f21787h = m21082g();

    private C3310ac() {
    }

    /* renamed from: a */
    private static WorkSource m21096a(int i, String str) {
        WorkSource workSource = new WorkSource();
        m21090a(workSource, i, str);
        return workSource;
    }

    @Nullable
    @KeepForSdk
    /* renamed from: a */
    public static WorkSource m21094a(Context context, @Nullable String str) {
        if (context == null || context.getPackageManager() == null || str == null) {
            return null;
        }
        try {
            ApplicationInfo a = C3138c.m21757a(context).m21762a(str, 0);
            if (a != null) {
                return m21096a(a.uid, str);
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
    private static void m21090a(WorkSource workSource, int i, @Nullable String str) {
        if (f21782c != null) {
            if (str == null) {
                str = "";
            }
            try {
                f21782c.invoke(workSource, Integer.valueOf(i), str);
            } catch (Exception e) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
            }
        } else {
            Method method = f21781b;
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
    public static WorkSource m21093a(Context context, String str, String str2) {
        if (context == null || context.getPackageManager() == null || str2 == null || str == null) {
            Log.w("WorkSourceUtil", "Unexpected null arguments");
            return null;
        }
        int b = m21088b(context, str);
        if (b < 0) {
            return null;
        }
        WorkSource workSource = new WorkSource();
        Method method = f21786g;
        if (method == null || f21787h == null) {
            m21090a(workSource, b, str);
        } else {
            try {
                Object invoke = method.invoke(workSource, new Object[0]);
                if (b != f21780a) {
                    f21787h.invoke(invoke, Integer.valueOf(b), str);
                }
                f21787h.invoke(invoke, Integer.valueOf(f21780a), str2);
            } catch (Exception e) {
                Log.w("WorkSourceUtil", "Unable to assign chained blame through WorkSource", e);
            }
        }
        return workSource;
    }

    /* renamed from: b */
    private static int m21087b(WorkSource workSource) {
        Method method = f21783d;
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
    private static String m21091a(WorkSource workSource, int i) {
        Method method = f21785f;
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
    public static List<String> m21092a(@Nullable WorkSource workSource) {
        int b = workSource == null ? 0 : m21087b(workSource);
        if (b == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i++) {
            String a = m21091a(workSource, i);
            if (!C3308aa.m21100b(a)) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }

    @KeepForSdk
    /* renamed from: a */
    public static boolean m21095a(Context context) {
        return (context == null || context.getPackageManager() == null || C3138c.m21757a(context).m21760a("android.permission.UPDATE_DEVICE_STATS", context.getPackageName()) != 0) ? false : true;
    }

    /* renamed from: b */
    private static int m21088b(Context context, String str) {
        try {
            ApplicationInfo a = C3138c.m21757a(context).m21762a(str, 0);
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
    private static Method m21097a() {
        try {
            return WorkSource.class.getMethod("add", Integer.TYPE);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    private static Method m21089b() {
        if (C3335v.m20988g()) {
            try {
                return WorkSource.class.getMethod("add", Integer.TYPE, String.class);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: c */
    private static Method m21086c() {
        try {
            return WorkSource.class.getMethod("size", new Class[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static Method m21085d() {
        try {
            return WorkSource.class.getMethod("get", Integer.TYPE);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: e */
    private static Method m21084e() {
        if (C3335v.m20988g()) {
            try {
                return WorkSource.class.getMethod("getName", Integer.TYPE);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: f */
    private static final Method m21083f() {
        if (C3335v.m20980o()) {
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
    private static final Method m21082g() {
        if (C3335v.m20980o()) {
            try {
                return Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", Integer.TYPE, String.class);
            } catch (Exception e) {
                Log.w("WorkSourceUtil", "Missing WorkChain class", e);
            }
        }
        return null;
    }
}
