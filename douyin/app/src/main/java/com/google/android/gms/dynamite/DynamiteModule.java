package com.google.android.gms.dynamite;

import android.content.Context;
import android.database.Cursor;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.e;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.common.util.i;
import com.google.android.gms.dynamic.d;
import com.google.android.gms.dynamic.f;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
/* loaded from: classes.dex */
public final class DynamiteModule {
    @GuardedBy("DynamiteModule.class")

    /* renamed from: b  reason: collision with root package name */
    private static Boolean f6144b = null;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: c  reason: collision with root package name */
    private static i f6145c = null;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: d  reason: collision with root package name */
    private static k f6146d = null;
    @GuardedBy("DynamiteModule.class")
    private static String e = null;
    @GuardedBy("DynamiteModule.class")
    private static int f = -1;
    private static final ThreadLocal<b> g = new ThreadLocal<>();
    private static final a.AbstractC0228a h = new com.google.android.gms.dynamite.a();
    @KeepForSdk
    public static final a i = new com.google.android.gms.dynamite.b();
    @KeepForSdk
    public static final a j = new com.google.android.gms.dynamite.c();
    @KeepForSdk
    public static final a k = new d();
    @KeepForSdk
    public static final a l = new e();
    @KeepForSdk
    public static final a m = new f();
    private static final a n = new g();

    /* renamed from: a  reason: collision with root package name */
    private final Context f6147a;

    @DynamiteApi
    /* loaded from: classes.dex */
    public static class DynamiteLoaderClassLoader {
        @GuardedBy("DynamiteLoaderClassLoader.class")
        public static ClassLoader sClassLoader;
    }

    @KeepForSdk
    /* loaded from: classes.dex */
    public static class LoadingException extends Exception {
        private LoadingException(String str) {
            super(str);
        }

        private LoadingException(String str, Throwable th) {
            super(str, th);
        }

        /* synthetic */ LoadingException(String str, com.google.android.gms.dynamite.a aVar) {
            this(str);
        }

        /* synthetic */ LoadingException(String str, Throwable th, com.google.android.gms.dynamite.a aVar) {
            this(str, th);
        }
    }

    /* loaded from: classes.dex */
    public interface a {

        /* renamed from: com.google.android.gms.dynamite.DynamiteModule$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public interface AbstractC0228a {
            int a(Context context, String str);

            int a(Context context, String str, boolean z) throws LoadingException;
        }

        /* loaded from: classes.dex */
        public static class b {

            /* renamed from: a  reason: collision with root package name */
            public int f6148a = 0;

            /* renamed from: b  reason: collision with root package name */
            public int f6149b = 0;

            /* renamed from: c  reason: collision with root package name */
            public int f6150c = 0;
        }

        b a(Context context, String str, AbstractC0228a aVar) throws LoadingException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public Cursor f6151a;

        private b() {
        }

        /* synthetic */ b(com.google.android.gms.dynamite.a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c implements a.AbstractC0228a {

        /* renamed from: a  reason: collision with root package name */
        private final int f6152a;

        /* renamed from: b  reason: collision with root package name */
        private final int f6153b = 0;

        public c(int i, int i2) {
            this.f6152a = i;
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.a.AbstractC0228a
        public final int a(Context context, String str) {
            return this.f6152a;
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.a.AbstractC0228a
        public final int a(Context context, String str, boolean z) {
            return 0;
        }
    }

    private DynamiteModule(Context context) {
        this.f6147a = (Context) a0.a(context);
    }

    @KeepForSdk
    public static DynamiteModule a(Context context, a aVar, String str) throws LoadingException {
        b bVar = g.get();
        b bVar2 = new b(null);
        g.set(bVar2);
        try {
            a.b a2 = aVar.a(context, str, h);
            int i2 = a2.f6148a;
            int i3 = a2.f6149b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 68 + String.valueOf(str).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(i2);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i3);
            Log.i("DynamiteModule", sb.toString());
            if (a2.f6150c == 0 || ((a2.f6150c == -1 && a2.f6148a == 0) || (a2.f6150c == 1 && a2.f6149b == 0))) {
                int i4 = a2.f6148a;
                int i5 = a2.f6149b;
                StringBuilder sb2 = new StringBuilder(91);
                sb2.append("No acceptable module found. Local version is ");
                sb2.append(i4);
                sb2.append(" and remote version is ");
                sb2.append(i5);
                sb2.append(".");
                throw new LoadingException(sb2.toString(), (com.google.android.gms.dynamite.a) null);
            } else if (a2.f6150c == -1) {
                DynamiteModule c2 = c(context, str);
                Cursor cursor = bVar2.f6151a;
                if (cursor != null) {
                    cursor.close();
                }
                g.set(bVar);
                return c2;
            } else if (a2.f6150c == 1) {
                try {
                    DynamiteModule a3 = a(context, str, a2.f6149b);
                    Cursor cursor2 = bVar2.f6151a;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    g.set(bVar);
                    return a3;
                } catch (LoadingException e2) {
                    String valueOf = String.valueOf(e2.getMessage());
                    Log.w("DynamiteModule", valueOf.length() != 0 ? "Failed to load remote module: ".concat(valueOf) : new String("Failed to load remote module: "));
                    if (a2.f6148a == 0 || aVar.a(context, str, new c(a2.f6148a, 0)).f6150c != -1) {
                        throw new LoadingException("Remote load failed. No local fallback found.", e2, null);
                    }
                    DynamiteModule c3 = c(context, str);
                    Cursor cursor3 = bVar2.f6151a;
                    if (cursor3 != null) {
                        cursor3.close();
                    }
                    g.set(bVar);
                    return c3;
                }
            } else {
                int i6 = a2.f6150c;
                StringBuilder sb3 = new StringBuilder(47);
                sb3.append("VersionPolicy returned invalid code:");
                sb3.append(i6);
                throw new LoadingException(sb3.toString(), (com.google.android.gms.dynamite.a) null);
            }
        } catch (Throwable th) {
            Cursor cursor4 = bVar2.f6151a;
            if (cursor4 != null) {
                cursor4.close();
            }
            g.set(bVar);
            throw th;
        }
    }

    private static int b(Context context, String str, boolean z) {
        i a2 = a(context);
        if (a2 == null) {
            return 0;
        }
        try {
            if (a2.u() >= 2) {
                return a2.a(f.a(context), str, z);
            }
            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
            return a2.b(f.a(context), str, z);
        } catch (RemoteException e2) {
            String valueOf = String.valueOf(e2.getMessage());
            Log.w("DynamiteModule", valueOf.length() != 0 ? "Failed to retrieve remote module version: ".concat(valueOf) : new String("Failed to retrieve remote module version: "));
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int c(android.content.Context r8, java.lang.String r9, boolean r10) throws com.google.android.gms.dynamite.DynamiteModule.LoadingException {
        /*
            r0 = 0
            android.content.ContentResolver r1 = r8.getContentResolver()     // Catch: all -> 0x009b, Exception -> 0x009d
            if (r10 == 0) goto L_0x000a
            java.lang.String r8 = "api_force_staging"
            goto L_0x000c
        L_0x000a:
            java.lang.String r8 = "api"
        L_0x000c:
            int r10 = r8.length()     // Catch: all -> 0x009b, Exception -> 0x009d
            int r10 = r10 + 42
            java.lang.String r2 = java.lang.String.valueOf(r9)     // Catch: all -> 0x009b, Exception -> 0x009d
            int r2 = r2.length()     // Catch: all -> 0x009b, Exception -> 0x009d
            int r10 = r10 + r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x009b, Exception -> 0x009d
            r2.<init>(r10)     // Catch: all -> 0x009b, Exception -> 0x009d
            java.lang.String r10 = "content://com.google.android.gms.chimera/"
            r2.append(r10)     // Catch: all -> 0x009b, Exception -> 0x009d
            r2.append(r8)     // Catch: all -> 0x009b, Exception -> 0x009d
            java.lang.String r8 = "/"
            r2.append(r8)     // Catch: all -> 0x009b, Exception -> 0x009d
            r2.append(r9)     // Catch: all -> 0x009b, Exception -> 0x009d
            java.lang.String r8 = r2.toString()     // Catch: all -> 0x009b, Exception -> 0x009d
            android.net.Uri r2 = android.net.Uri.parse(r8)     // Catch: all -> 0x009b, Exception -> 0x009d
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r8 = r1.query(r2, r3, r4, r5, r6)     // Catch: all -> 0x009b, Exception -> 0x009d
            if (r8 == 0) goto L_0x0083
            boolean r9 = r8.moveToFirst()     // Catch: all -> 0x0092, Exception -> 0x0096
            if (r9 == 0) goto L_0x0083
            r9 = 0
            int r9 = r8.getInt(r9)     // Catch: all -> 0x0092, Exception -> 0x0096
            if (r9 <= 0) goto L_0x007d
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r10 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r10)     // Catch: all -> 0x0092, Exception -> 0x0096
            r1 = 2
            java.lang.String r1 = r8.getString(r1)     // Catch: all -> 0x007a
            com.google.android.gms.dynamite.DynamiteModule.e = r1     // Catch: all -> 0x007a
            java.lang.String r1 = "loaderVersion"
            int r1 = r8.getColumnIndex(r1)     // Catch: all -> 0x007a
            if (r1 < 0) goto L_0x0067
            int r1 = r8.getInt(r1)     // Catch: all -> 0x007a
            com.google.android.gms.dynamite.DynamiteModule.f = r1     // Catch: all -> 0x007a
        L_0x0067:
            monitor-exit(r10)     // Catch: all -> 0x007a
            java.lang.ThreadLocal<com.google.android.gms.dynamite.DynamiteModule$b> r10 = com.google.android.gms.dynamite.DynamiteModule.g     // Catch: all -> 0x0092, Exception -> 0x0096
            java.lang.Object r10 = r10.get()     // Catch: all -> 0x0092, Exception -> 0x0096
            com.google.android.gms.dynamite.DynamiteModule$b r10 = (com.google.android.gms.dynamite.DynamiteModule.b) r10     // Catch: all -> 0x0092, Exception -> 0x0096
            if (r10 == 0) goto L_0x007d
            android.database.Cursor r1 = r10.f6151a     // Catch: all -> 0x0092, Exception -> 0x0096
            if (r1 != 0) goto L_0x007d
            r10.f6151a = r8     // Catch: all -> 0x0092, Exception -> 0x0096
            r8 = r0
            goto L_0x007d
        L_0x007a:
            r9 = move-exception
            monitor-exit(r10)     // Catch: all -> 0x007a
            throw r9     // Catch: all -> 0x0092, Exception -> 0x0096
        L_0x007d:
            if (r8 == 0) goto L_0x0082
            r8.close()
        L_0x0082:
            return r9
        L_0x0083:
            java.lang.String r9 = "DynamiteModule"
            java.lang.String r10 = "Failed to retrieve remote module version."
            android.util.Log.w(r9, r10)     // Catch: all -> 0x0092, Exception -> 0x0096
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r9 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch: all -> 0x0092, Exception -> 0x0096
            java.lang.String r10 = "Failed to connect to dynamite module ContentResolver."
            r9.<init>(r10, r0)     // Catch: all -> 0x0092, Exception -> 0x0096
            throw r9     // Catch: all -> 0x0092, Exception -> 0x0096
        L_0x0092:
            r9 = move-exception
            r0 = r8
            r8 = r9
            goto L_0x00ae
        L_0x0096:
            r9 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
            goto L_0x009f
        L_0x009b:
            r8 = move-exception
            goto L_0x00ae
        L_0x009d:
            r8 = move-exception
            r9 = r0
        L_0x009f:
            boolean r10 = r8 instanceof com.google.android.gms.dynamite.DynamiteModule.LoadingException     // Catch: all -> 0x00ac
            if (r10 == 0) goto L_0x00a4
            throw r8     // Catch: all -> 0x00ac
        L_0x00a4:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r10 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch: all -> 0x00ac
            java.lang.String r1 = "V2 version check failed"
            r10.<init>(r1, r8, r0)     // Catch: all -> 0x00ac
            throw r10     // Catch: all -> 0x00ac
        L_0x00ac:
            r8 = move-exception
            r0 = r9
        L_0x00ae:
            if (r0 == 0) goto L_0x00b3
            r0.close()
        L_0x00b3:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.c(android.content.Context, java.lang.String, boolean):int");
    }

    @KeepForSdk
    public static int b(Context context, String str) {
        return a(context, str, false);
    }

    private static DynamiteModule b(Context context, String str, int i2) throws LoadingException, RemoteException {
        k kVar;
        d dVar;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51);
        sb.append("Selected remote version of ");
        sb.append(str);
        sb.append(", version >= ");
        sb.append(i2);
        Log.i("DynamiteModule", sb.toString());
        synchronized (DynamiteModule.class) {
            kVar = f6146d;
        }
        if (kVar != null) {
            b bVar = g.get();
            if (bVar == null || bVar.f6151a == null) {
                throw new LoadingException("No result cursor", (com.google.android.gms.dynamite.a) null);
            }
            Context applicationContext = context.getApplicationContext();
            Cursor cursor = bVar.f6151a;
            f.a((Object) null);
            if (b().booleanValue()) {
                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                dVar = kVar.b(f.a(applicationContext), str, i2, f.a(cursor));
            } else {
                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                dVar = kVar.a(f.a(applicationContext), str, i2, f.a(cursor));
            }
            Context context2 = (Context) f.c(dVar);
            if (context2 != null) {
                return new DynamiteModule(context2);
            }
            throw new LoadingException("Failed to get module context", (com.google.android.gms.dynamite.a) null);
        }
        throw new LoadingException("DynamiteLoaderV2 was not cached.", (com.google.android.gms.dynamite.a) null);
    }

    private static DynamiteModule c(Context context, String str) {
        String valueOf = String.valueOf(str);
        Log.i("DynamiteModule", valueOf.length() != 0 ? "Selected local version of ".concat(valueOf) : new String("Selected local version of "));
        return new DynamiteModule(context.getApplicationContext());
    }

    @KeepForSdk
    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> loadClass = classLoader.loadClass(sb.toString());
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (declaredField.get(null).equals(str)) {
                return declaredField2.getInt(null);
            }
            String valueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 51 + String.valueOf(str).length());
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
        } catch (Exception e2) {
            String valueOf2 = String.valueOf(e2.getMessage());
            Log.e("DynamiteModule", valueOf2.length() != 0 ? "Failed to load module descriptor class: ".concat(valueOf2) : new String("Failed to load module descriptor class: "));
            return 0;
        }
    }

    private static Boolean b() {
        Boolean valueOf;
        synchronized (DynamiteModule.class) {
            valueOf = Boolean.valueOf(f >= 2);
        }
        return valueOf;
    }

    public static int a(Context context, String str, boolean z) {
        Class<?> loadClass;
        Field declaredField;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f6144b;
                if (bool == null) {
                    try {
                        loadClass = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName());
                        declaredField = loadClass.getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        String valueOf = String.valueOf(e2);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(valueOf);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                    synchronized (loadClass) {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        if (classLoader != null) {
                            if (classLoader == ClassLoader.getSystemClassLoader()) {
                                bool = Boolean.FALSE;
                            } else {
                                try {
                                    a(classLoader);
                                } catch (LoadingException unused) {
                                }
                                bool = Boolean.TRUE;
                            }
                        } else if ("com.google.android.gms".equals(context.getApplicationContext().getPackageName())) {
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                        } else {
                            try {
                                int c2 = c(context, str, z);
                                if (e != null && !e.isEmpty()) {
                                    h hVar = new h(e, ClassLoader.getSystemClassLoader());
                                    a(hVar);
                                    declaredField.set(null, hVar);
                                    f6144b = Boolean.TRUE;
                                    return c2;
                                }
                                return c2;
                            } catch (LoadingException unused2) {
                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                bool = Boolean.FALSE;
                            }
                        }
                        f6144b = bool;
                    }
                }
                if (!bool.booleanValue()) {
                    return b(context, str, z);
                }
                try {
                    return c(context, str, z);
                } catch (LoadingException e3) {
                    String valueOf2 = String.valueOf(e3.getMessage());
                    Log.w("DynamiteModule", valueOf2.length() != 0 ? "Failed to retrieve remote module version: ".concat(valueOf2) : new String("Failed to retrieve remote module version: "));
                    return 0;
                }
            }
        } catch (Throwable th) {
            i.a(context, th);
            throw th;
        }
    }

    private static DynamiteModule a(Context context, String str, int i2) throws LoadingException {
        Boolean bool;
        d dVar;
        try {
            synchronized (DynamiteModule.class) {
                bool = f6144b;
            }
            if (bool == null) {
                throw new LoadingException("Failed to determine which loading route to use.", (com.google.android.gms.dynamite.a) null);
            } else if (bool.booleanValue()) {
                return b(context, str, i2);
            } else {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51);
                sb.append("Selected remote version of ");
                sb.append(str);
                sb.append(", version >= ");
                sb.append(i2);
                Log.i("DynamiteModule", sb.toString());
                i a2 = a(context);
                if (a2 != null) {
                    if (a2.u() >= 2) {
                        dVar = a2.b(f.a(context), str, i2);
                    } else {
                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                        dVar = a2.a(f.a(context), str, i2);
                    }
                    if (f.c(dVar) != null) {
                        return new DynamiteModule((Context) f.c(dVar));
                    }
                    throw new LoadingException("Failed to load remote module.", (com.google.android.gms.dynamite.a) null);
                }
                throw new LoadingException("Failed to create IDynamiteLoader.", (com.google.android.gms.dynamite.a) null);
            }
        } catch (RemoteException e2) {
            throw new LoadingException("Failed to load remote module.", e2, null);
        } catch (LoadingException e3) {
            throw e3;
        } catch (Throwable th) {
            i.a(context, th);
            throw new LoadingException("Failed to load remote module.", th, null);
        }
    }

    private static i a(Context context) {
        i iVar;
        synchronized (DynamiteModule.class) {
            if (f6145c != null) {
                return f6145c;
            } else if (e.a().d(context) != 0) {
                return null;
            } else {
                try {
                    IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                    if (iBinder == null) {
                        iVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                        if (queryLocalInterface instanceof i) {
                            iVar = (i) queryLocalInterface;
                        } else {
                            iVar = new j(iBinder);
                        }
                    }
                    if (iVar != null) {
                        f6145c = iVar;
                        return iVar;
                    }
                } catch (Exception e2) {
                    String valueOf = String.valueOf(e2.getMessage());
                    Log.e("DynamiteModule", valueOf.length() != 0 ? "Failed to load IDynamiteLoader from GmsCore: ".concat(valueOf) : new String("Failed to load IDynamiteLoader from GmsCore: "));
                }
                return null;
            }
        }
    }

    @KeepForSdk
    public final Context a() {
        return this.f6147a;
    }

    @GuardedBy("DynamiteModule.class")
    private static void a(ClassLoader classLoader) throws LoadingException {
        k kVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                kVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                if (queryLocalInterface instanceof k) {
                    kVar = (k) queryLocalInterface;
                } else {
                    kVar = new l(iBinder);
                }
            }
            f6146d = kVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new LoadingException("Failed to instantiate dynamite loader", e2, null);
        }
    }

    @KeepForSdk
    public final IBinder a(String str) throws LoadingException {
        try {
            return (IBinder) this.f6147a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            String valueOf = String.valueOf(str);
            throw new LoadingException(valueOf.length() != 0 ? "Failed to instantiate module class: ".concat(valueOf) : new String("Failed to instantiate module class: "), e2, null);
        }
    }
}
