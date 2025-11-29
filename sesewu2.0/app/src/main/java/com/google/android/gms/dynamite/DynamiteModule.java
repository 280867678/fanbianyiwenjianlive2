package com.google.android.gms.dynamite;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.util.DynamiteApi;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
import javax.annotation.concurrent.GuardedBy;
import tencent.p341k7.AbstractC2846a;
import tencent.p341k7.BinderC2848b;
import tencent.p372l7.C3052b;
import tencent.p372l7.C3053c;
import tencent.p372l7.C3054d;
import tencent.p372l7.C3055e;
import tencent.p372l7.C3056f;
import tencent.p372l7.C3057g;
import tencent.p372l7.C3059i;
import tencent.p372l7.C3060j;
import tencent.p372l7.C3061k;
import tencent.p372l7.C3062l;
import tencent.p434n7.C3413c;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* loaded from: classes.dex */
public final class DynamiteModule {
    @GuardedBy("DynamiteModule.class")

    /* renamed from: d */
    public static Boolean f1917d = null;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: e */
    public static String f1918e = null;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: f */
    public static boolean f1919f = false;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: g */
    public static int f1920g = -1;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: k */
    public static C3061k f1924k;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: l */
    public static C3062l f1925l;

    /* renamed from: a */
    public final Context f1926a;

    /* renamed from: h */
    public static final ThreadLocal<C3059i> f1921h = new ThreadLocal<>();

    /* renamed from: i */
    public static final ThreadLocal<Long> f1922i = new C3054d();

    /* renamed from: j */
    public static final AbstractC0335b.AbstractC0336a f1923j = new C3055e();

    /* renamed from: b */
    public static final AbstractC0335b f1915b = new C3056f();

    /* renamed from: c */
    public static final AbstractC0335b f1916c = new C3057g();

    /* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    @DynamiteApi
    /* loaded from: classes.dex */
    public static class DynamiteLoaderClassLoader {
        @GuardedBy("DynamiteLoaderClassLoader.class")
        public static ClassLoader sClassLoader;
    }

    /* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    /* renamed from: com.google.android.gms.dynamite.DynamiteModule$a */
    /* loaded from: classes.dex */
    public static class C0334a extends Exception {
        public /* synthetic */ C0334a(String str) {
            super(str);
        }

        public /* synthetic */ C0334a(String str, Throwable th) {
            super(str, th);
        }
    }

    /* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    /* renamed from: com.google.android.gms.dynamite.DynamiteModule$b */
    /* loaded from: classes.dex */
    public interface AbstractC0335b {

        /* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
        /* renamed from: com.google.android.gms.dynamite.DynamiteModule$b$a */
        /* loaded from: classes.dex */
        public interface AbstractC0336a {
            /* renamed from: a */
            int mo7202a(Context context, String str);

            /* renamed from: b */
            int mo7201b(Context context, String str, boolean z);
        }

        /* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
        /* renamed from: com.google.android.gms.dynamite.DynamiteModule$b$b */
        /* loaded from: classes.dex */
        public static class C0337b {

            /* renamed from: a */
            public int f1927a = 0;

            /* renamed from: b */
            public int f1928b = 0;

            /* renamed from: c */
            public int f1929c = 0;
        }

        /* renamed from: a */
        C0337b mo7203a(Context context, String str, AbstractC0336a aVar);
    }

    public DynamiteModule(Context context) {
        Objects.requireNonNull(context, "null reference");
        this.f1926a = context;
    }

    /* renamed from: a */
    public static int m11911a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".");
            sb.append("ModuleDescriptor");
            Class<?> loadClass = classLoader.loadClass(sb.toString());
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (C5817h0.m2515G(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String valueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(valueOf.length() + 51 + String.valueOf(str).length());
            sb2.append("Module descriptor id '");
            sb2.append(valueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e) {
            String valueOf2 = String.valueOf(e.getMessage());
            Log.e("DynamiteModule", valueOf2.length() != 0 ? "Failed to load module descriptor class: ".concat(valueOf2) : new String("Failed to load module descriptor class: "));
            return 0;
        }
    }

    /* renamed from: c */
    public static DynamiteModule m11909c(Context context, AbstractC0335b bVar, String str) {
        Boolean bool;
        DynamiteModule dynamiteModule;
        AbstractC2846a aVar;
        C3062l lVar;
        Boolean valueOf;
        AbstractC2846a aVar2;
        ThreadLocal<C3059i> threadLocal = f1921h;
        C3059i iVar = threadLocal.get();
        C3059i iVar2 = new C3059i(null);
        threadLocal.set(iVar2);
        ThreadLocal<Long> threadLocal2 = f1922i;
        long longValue = threadLocal2.get().longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.elapsedRealtime()));
            AbstractC0335b.C0337b a = bVar.mo7203a(context, str, f1923j);
            int i = a.f1927a;
            int i2 = a.f1928b;
            StringBuilder sb = new StringBuilder(str.length() + 68 + str.length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(i);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i2);
            Log.i("DynamiteModule", sb.toString());
            int i3 = a.f1929c;
            if (i3 != 0) {
                if (i3 == -1) {
                    if (a.f1927a != 0) {
                        i3 = -1;
                    }
                }
                if (!(i3 == 1 && a.f1928b == 0)) {
                    if (i3 == -1) {
                        DynamiteModule f = m11906f(context, str);
                        if (longValue == 0) {
                            threadLocal2.remove();
                        } else {
                            threadLocal2.set(Long.valueOf(longValue));
                        }
                        Cursor cursor = iVar2.f13236a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        threadLocal.set(iVar);
                        return f;
                    } else if (i3 == 1) {
                        try {
                            int i4 = a.f1928b;
                            try {
                                synchronized (DynamiteModule.class) {
                                    bool = f1917d;
                                }
                                if (bool != null) {
                                    if (bool.booleanValue()) {
                                        StringBuilder sb2 = new StringBuilder(str.length() + 51);
                                        sb2.append("Selected remote version of ");
                                        sb2.append(str);
                                        sb2.append(", version >= ");
                                        sb2.append(i4);
                                        Log.i("DynamiteModule", sb2.toString());
                                        synchronized (DynamiteModule.class) {
                                            lVar = f1925l;
                                        }
                                        if (lVar != null) {
                                            C3059i iVar3 = threadLocal.get();
                                            if (iVar3 == null || iVar3.f13236a == null) {
                                                throw new C0334a("No result cursor");
                                            }
                                            Context applicationContext = context.getApplicationContext();
                                            Cursor cursor2 = iVar3.f13236a;
                                            new BinderC2848b(null);
                                            synchronized (DynamiteModule.class) {
                                                valueOf = Boolean.valueOf(f1920g >= 2);
                                            }
                                            if (valueOf.booleanValue()) {
                                                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                aVar2 = lVar.m7195D(new BinderC2848b(applicationContext), str, i4, new BinderC2848b(cursor2));
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                aVar2 = lVar.m7196C(new BinderC2848b(applicationContext), str, i4, new BinderC2848b(cursor2));
                                            }
                                            Context context2 = (Context) BinderC2848b.m7446C(aVar2);
                                            if (context2 != null) {
                                                dynamiteModule = new DynamiteModule(context2);
                                            } else {
                                                throw new C0334a("Failed to get module context");
                                            }
                                        } else {
                                            throw new C0334a("DynamiteLoaderV2 was not cached.");
                                        }
                                    } else {
                                        StringBuilder sb3 = new StringBuilder(str.length() + 51);
                                        sb3.append("Selected remote version of ");
                                        sb3.append(str);
                                        sb3.append(", version >= ");
                                        sb3.append(i4);
                                        Log.i("DynamiteModule", sb3.toString());
                                        C3061k i5 = m11903i(context);
                                        if (i5 != null) {
                                            Parcel A = i5.m6826A(6, i5.m6825B());
                                            int readInt = A.readInt();
                                            A.recycle();
                                            if (readInt >= 3) {
                                                C3059i iVar4 = threadLocal.get();
                                                if (iVar4 != null) {
                                                    aVar = i5.m7199D(new BinderC2848b(context), str, i4, new BinderC2848b(iVar4.f13236a));
                                                } else {
                                                    throw new C0334a("No cached result cursor holder");
                                                }
                                            } else if (readInt == 2) {
                                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                aVar = i5.m7198E(new BinderC2848b(context), str, i4);
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                aVar = i5.m7200C(new BinderC2848b(context), str, i4);
                                            }
                                            if (BinderC2848b.m7446C(aVar) != null) {
                                                dynamiteModule = new DynamiteModule((Context) BinderC2848b.m7446C(aVar));
                                            } else {
                                                throw new C0334a("Failed to load remote module.");
                                            }
                                        } else {
                                            throw new C0334a("Failed to create IDynamiteLoader.");
                                        }
                                    }
                                    if (longValue == 0) {
                                        threadLocal2.remove();
                                    } else {
                                        threadLocal2.set(Long.valueOf(longValue));
                                    }
                                    Cursor cursor3 = iVar2.f13236a;
                                    if (cursor3 != null) {
                                        cursor3.close();
                                    }
                                    threadLocal.set(iVar);
                                    return dynamiteModule;
                                }
                                throw new C0334a("Failed to determine which loading route to use.");
                            } catch (RemoteException e) {
                                throw new C0334a("Failed to load remote module.", e);
                            } catch (C0334a e2) {
                                throw e2;
                            } catch (Throwable th) {
                                try {
                                    Objects.requireNonNull(context, "null reference");
                                } catch (Exception e3) {
                                    Log.e("CrashUtils", "Error adding exception to DropBox!", e3);
                                }
                                throw new C0334a("Failed to load remote module.", th);
                            }
                        } catch (C0334a e4) {
                            String valueOf2 = String.valueOf(e4.getMessage());
                            Log.w("DynamiteModule", valueOf2.length() != 0 ? "Failed to load remote module: ".concat(valueOf2) : new String("Failed to load remote module: "));
                            int i6 = a.f1927a;
                            if (i6 == 0 || bVar.mo7203a(context, str, new C3060j(i6)).f1929c != -1) {
                                throw new C0334a("Remote load failed. No local fallback found.", e4);
                            }
                            DynamiteModule f2 = m11906f(context, str);
                            if (longValue == 0) {
                                f1922i.remove();
                            } else {
                                f1922i.set(Long.valueOf(longValue));
                            }
                            Cursor cursor4 = iVar2.f13236a;
                            if (cursor4 != null) {
                                cursor4.close();
                            }
                            f1921h.set(iVar);
                            return f2;
                        }
                    } else {
                        StringBuilder sb4 = new StringBuilder(47);
                        sb4.append("VersionPolicy returned invalid code:");
                        sb4.append(i3);
                        throw new C0334a(sb4.toString());
                    }
                }
            }
            int i7 = a.f1927a;
            int i8 = a.f1928b;
            StringBuilder sb5 = new StringBuilder(str.length() + 92);
            sb5.append("No acceptable module ");
            sb5.append(str);
            sb5.append(" found. Local version is ");
            sb5.append(i7);
            sb5.append(" and remote version is ");
            sb5.append(i8);
            sb5.append(".");
            throw new C0334a(sb5.toString());
        } catch (Throwable th2) {
            if (longValue == 0) {
                f1922i.remove();
            } else {
                f1922i.set(Long.valueOf(longValue));
            }
            Cursor cursor5 = iVar2.f13236a;
            if (cursor5 != null) {
                cursor5.close();
            }
            f1921h.set(iVar);
            throw th2;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static int m11908d(Context context, String str, boolean z) {
        Field declaredField;
        Throwable th;
        Cursor cursor;
        RemoteException e;
        int i;
        Cursor cursor2;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f1917d;
                Cursor cursor3 = null;
                if (bool == null) {
                    try {
                        declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        String obj = e2.toString();
                        StringBuilder sb = new StringBuilder(obj.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(obj);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                    synchronized (declaredField.getDeclaringClass()) {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        if (classLoader == null) {
                            if (!f1919f) {
                                Boolean bool2 = Boolean.TRUE;
                                if (!bool2.equals(null)) {
                                    try {
                                        int e3 = m11907e(context, str, z);
                                        String str2 = f1918e;
                                        if (str2 != null && !str2.isEmpty()) {
                                            ClassLoader a = C3052b.m7206a();
                                            if (a == null) {
                                                if (Build.VERSION.SDK_INT >= 29) {
                                                    String str3 = f1918e;
                                                    Objects.requireNonNull(str3, "null reference");
                                                    a = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                } else {
                                                    String str4 = f1918e;
                                                    Objects.requireNonNull(str4, "null reference");
                                                    a = new C3053c(str4, ClassLoader.getSystemClassLoader());
                                                }
                                            }
                                            m11905g(a);
                                            declaredField.set(null, a);
                                            f1917d = bool2;
                                            return e3;
                                        }
                                        return e3;
                                    } catch (C0334a unused) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                        } else if (classLoader == ClassLoader.getSystemClassLoader()) {
                            bool = Boolean.FALSE;
                        } else {
                            try {
                                m11905g(classLoader);
                            } catch (C0334a unused2) {
                            }
                            bool = Boolean.TRUE;
                        }
                        f1917d = bool;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return m11907e(context, str, z);
                    } catch (C0334a e4) {
                        String valueOf = String.valueOf(e4.getMessage());
                        Log.w("DynamiteModule", valueOf.length() != 0 ? "Failed to retrieve remote module version: ".concat(valueOf) : new String("Failed to retrieve remote module version: "));
                        return 0;
                    }
                } else {
                    C3061k i2 = m11903i(context);
                    try {
                        if (i2 == null) {
                            return 0;
                        }
                        try {
                            Parcel A = i2.m6826A(6, i2.m6825B());
                            int readInt = A.readInt();
                            A.recycle();
                            if (readInt >= 3) {
                                C3059i iVar = f1921h.get();
                                if (iVar != null && (cursor2 = iVar.f13236a) != null) {
                                    return cursor2.getInt(0);
                                }
                                cursor = (Cursor) BinderC2848b.m7446C(i2.m7197F(new BinderC2848b(context), str, z, f1922i.get().longValue()));
                                if (cursor != null) {
                                    try {
                                        if (cursor.moveToFirst()) {
                                            i = cursor.getInt(0);
                                            if (i <= 0 || !m11904h(cursor)) {
                                                cursor3 = cursor;
                                            }
                                            if (cursor3 != null) {
                                                cursor3.close();
                                            }
                                        }
                                    } catch (RemoteException e5) {
                                        e = e5;
                                        cursor3 = cursor;
                                        String valueOf2 = String.valueOf(e.getMessage());
                                        Log.w("DynamiteModule", valueOf2.length() != 0 ? "Failed to retrieve remote module version: ".concat(valueOf2) : new String("Failed to retrieve remote module version: "));
                                        if (cursor3 == null) {
                                            return 0;
                                        }
                                        cursor3.close();
                                        return 0;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th;
                                    }
                                }
                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                if (cursor == null) {
                                    return 0;
                                }
                                cursor.close();
                                return 0;
                            } else if (readInt == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                BinderC2848b bVar = new BinderC2848b(context);
                                Parcel B = i2.m6825B();
                                C3413c.m6822b(B, bVar);
                                B.writeString(str);
                                B.writeInt(z);
                                Parcel A2 = i2.m6826A(5, B);
                                i = A2.readInt();
                                A2.recycle();
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                BinderC2848b bVar2 = new BinderC2848b(context);
                                Parcel B2 = i2.m6825B();
                                C3413c.m6822b(B2, bVar2);
                                B2.writeString(str);
                                B2.writeInt(z ? 1 : 0);
                                Parcel A3 = i2.m6826A(3, B2);
                                i = A3.readInt();
                                A3.recycle();
                            }
                            return i;
                        } catch (RemoteException e6) {
                            e = e6;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cursor = null;
                    }
                }
            }
        } catch (Throwable th4) {
            try {
                Objects.requireNonNull(context, "null reference");
            } catch (Exception e7) {
                Log.e("CrashUtils", "Error adding exception to DropBox!", e7);
            }
            throw th4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
        if (m11904h(r10) != false) goto L29;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m11907e(android.content.Context r10, java.lang.String r11, boolean r12) {
        /*
            r0 = 0
            java.lang.ThreadLocal<java.lang.Long> r1 = com.google.android.gms.dynamite.DynamiteModule.f1922i     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            java.lang.Long r1 = (java.lang.Long) r1     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            long r1 = r1.longValue()     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            android.content.ContentResolver r3 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            java.lang.String r10 = "api_force_staging"
            java.lang.String r4 = "api"
            r9 = 1
            if (r9 == r12) goto L19
            r10 = r4
        L19:
            android.net.Uri$Builder r12 = new android.net.Uri$Builder     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            r12.<init>()     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            java.lang.String r4 = "content"
            android.net.Uri$Builder r12 = r12.scheme(r4)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            java.lang.String r4 = "com.google.android.gms.chimera"
            android.net.Uri$Builder r12 = r12.authority(r4)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            android.net.Uri$Builder r10 = r12.path(r10)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            android.net.Uri$Builder r10 = r10.appendPath(r11)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            java.lang.String r11 = "requestStartTime"
            java.lang.String r12 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            android.net.Uri$Builder r10 = r10.appendQueryParameter(r11, r12)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            android.net.Uri r4 = r10.build()     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r10 = r3.query(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            if (r10 == 0) goto La2
            boolean r11 = r10.moveToFirst()     // Catch: java.lang.Throwable -> Lb1 java.lang.Exception -> Lb5
            if (r11 == 0) goto La2
            r11 = 0
            int r12 = r10.getInt(r11)     // Catch: java.lang.Throwable -> Lb1 java.lang.Exception -> Lb5
            if (r12 <= 0) goto L8d
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r1 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r1)     // Catch: java.lang.Throwable -> Lb1 java.lang.Exception -> Lb5
            r2 = 2
            java.lang.String r2 = r10.getString(r2)     // Catch: java.lang.Throwable -> L8a
            com.google.android.gms.dynamite.DynamiteModule.f1918e = r2     // Catch: java.lang.Throwable -> L8a
            java.lang.String r2 = "loaderVersion"
            int r2 = r10.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L8a
            if (r2 < 0) goto L6f
            int r2 = r10.getInt(r2)     // Catch: java.lang.Throwable -> L8a
            com.google.android.gms.dynamite.DynamiteModule.f1920g = r2     // Catch: java.lang.Throwable -> L8a
        L6f:
            java.lang.String r2 = "disableStandaloneDynamiteLoader"
            int r2 = r10.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L8a
            if (r2 < 0) goto L82
            int r2 = r10.getInt(r2)     // Catch: java.lang.Throwable -> L8a
            if (r2 == 0) goto L7e
            goto L7f
        L7e:
            r9 = r11
        L7f:
            com.google.android.gms.dynamite.DynamiteModule.f1919f = r9     // Catch: java.lang.Throwable -> L8a
            r11 = r9
        L82:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8a
            boolean r1 = m11904h(r10)     // Catch: java.lang.Throwable -> Lb1 java.lang.Exception -> Lb5
            if (r1 == 0) goto L8d
            goto L8e
        L8a:
            r11 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8a
            throw r11     // Catch: java.lang.Throwable -> Lb1 java.lang.Exception -> Lb5
        L8d:
            r0 = r10
        L8e:
            if (r11 != 0) goto L96
            if (r0 == 0) goto L95
            r0.close()
        L95:
            return r12
        L96:
            com.google.android.gms.dynamite.DynamiteModule$a r10 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            java.lang.String r11 = "forcing fallback to container DynamiteLoader impl"
            r10.<init>(r11)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
            throw r10     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La0
        L9e:
            r10 = move-exception
            goto Lc6
        La0:
            r10 = move-exception
            goto Lb8
        La2:
            java.lang.String r11 = "DynamiteModule"
            java.lang.String r12 = "Failed to retrieve remote module version."
            android.util.Log.w(r11, r12)     // Catch: java.lang.Throwable -> Lb1 java.lang.Exception -> Lb5
            com.google.android.gms.dynamite.DynamiteModule$a r11 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> Lb1 java.lang.Exception -> Lb5
            java.lang.String r12 = "Failed to connect to dynamite module ContentResolver."
            r11.<init>(r12)     // Catch: java.lang.Throwable -> Lb1 java.lang.Exception -> Lb5
            throw r11     // Catch: java.lang.Throwable -> Lb1 java.lang.Exception -> Lb5
        Lb1:
            r11 = move-exception
            r0 = r10
            r10 = r11
            goto Lc6
        Lb5:
            r11 = move-exception
            r0 = r10
            r10 = r11
        Lb8:
            boolean r11 = r10 instanceof com.google.android.gms.dynamite.DynamiteModule.C0334a     // Catch: java.lang.Throwable -> L9e
            if (r11 == 0) goto Lbe
            throw r10     // Catch: java.lang.Throwable -> L9e
        Lbe:
            com.google.android.gms.dynamite.DynamiteModule$a r11 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L9e
            java.lang.String r12 = "V2 version check failed"
            r11.<init>(r12, r10)     // Catch: java.lang.Throwable -> L9e
            throw r11     // Catch: java.lang.Throwable -> L9e
        Lc6:
            if (r0 == 0) goto Lcb
            r0.close()
        Lcb:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.m11907e(android.content.Context, java.lang.String, boolean):int");
    }

    /* renamed from: f */
    public static DynamiteModule m11906f(Context context, String str) {
        String valueOf = String.valueOf(str);
        Log.i("DynamiteModule", valueOf.length() != 0 ? "Selected local version of ".concat(valueOf) : new String("Selected local version of "));
        return new DynamiteModule(context.getApplicationContext());
    }

    @GuardedBy("DynamiteModule.class")
    /* renamed from: g */
    public static void m11905g(ClassLoader classLoader) {
        C3062l lVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                lVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                if (queryLocalInterface instanceof C3062l) {
                    lVar = (C3062l) queryLocalInterface;
                } else {
                    lVar = new C3062l(iBinder);
                }
            }
            f1925l = lVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new C0334a("Failed to instantiate dynamite loader", e);
        }
    }

    /* renamed from: h */
    public static boolean m11904h(Cursor cursor) {
        C3059i iVar = f1921h.get();
        if (iVar == null || iVar.f13236a != null) {
            return false;
        }
        iVar.f13236a = cursor;
        return true;
    }

    /* renamed from: i */
    public static C3061k m11903i(Context context) {
        C3061k kVar;
        synchronized (DynamiteModule.class) {
            C3061k kVar2 = f1924k;
            if (kVar2 != null) {
                return kVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    kVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    kVar = queryLocalInterface instanceof C3061k ? (C3061k) queryLocalInterface : new C3061k(iBinder);
                }
                if (kVar != null) {
                    f1924k = kVar;
                    return kVar;
                }
            } catch (Exception e) {
                String valueOf = String.valueOf(e.getMessage());
                Log.e("DynamiteModule", valueOf.length() != 0 ? "Failed to load IDynamiteLoader from GmsCore: ".concat(valueOf) : new String("Failed to load IDynamiteLoader from GmsCore: "));
            }
            return null;
        }
    }

    /* renamed from: b */
    public IBinder m11910b(String str) {
        try {
            return (IBinder) this.f1926a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            throw new C0334a(str.length() != 0 ? "Failed to instantiate module class: ".concat(str) : new String("Failed to instantiate module class: "), e);
        }
    }
}
