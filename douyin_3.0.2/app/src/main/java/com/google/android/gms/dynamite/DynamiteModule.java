package com.google.android.gms.dynamite;

import android.content.Context;
import android.database.Cursor;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.C2772e;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.C2959i;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.AbstractC2989d;
import com.google.android.gms.dynamic.BinderC2993f;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
/* loaded from: classes.dex */
public final class DynamiteModule {
    @GuardedBy("DynamiteModule.class")

    /* renamed from: f */
    private static Boolean f19839f = null;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: g */
    private static AbstractC3016i f19840g = null;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: h */
    private static AbstractC3018k f19841h = null;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: i */
    private static String f19842i = null;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: j */
    private static int f19843j = -1;

    /* renamed from: n */
    private final Context f19847n;

    /* renamed from: k */
    private static final ThreadLocal<C3006b> f19844k = new ThreadLocal<>();

    /* renamed from: l */
    private static final AbstractC3003a.AbstractC3004a f19845l = new C3008a();
    @KeepForSdk

    /* renamed from: a */
    public static final AbstractC3003a f19834a = new C3009b();
    @KeepForSdk

    /* renamed from: b */
    public static final AbstractC3003a f19835b = new C3010c();
    @KeepForSdk

    /* renamed from: c */
    public static final AbstractC3003a f19836c = new C3011d();
    @KeepForSdk

    /* renamed from: d */
    public static final AbstractC3003a f19837d = new C3012e();
    @KeepForSdk

    /* renamed from: e */
    public static final AbstractC3003a f19838e = new C3013f();

    /* renamed from: m */
    private static final AbstractC3003a f19846m = new C3014g();

    @DynamiteApi
    /* loaded from: classes.dex */
    public static class DynamiteLoaderClassLoader {
        @GuardedBy("DynamiteLoaderClassLoader.class")
        public static ClassLoader sClassLoader;
    }

    /* renamed from: com.google.android.gms.dynamite.DynamiteModule$a */
    /* loaded from: classes.dex */
    public interface AbstractC3003a {

        /* renamed from: com.google.android.gms.dynamite.DynamiteModule$a$a */
        /* loaded from: classes.dex */
        public interface AbstractC3004a {
            /* renamed from: a */
            int mo18292a(Context context, String str);

            /* renamed from: a */
            int mo18291a(Context context, String str, boolean z) throws LoadingException;
        }

        /* renamed from: com.google.android.gms.dynamite.DynamiteModule$a$b */
        /* loaded from: classes.dex */
        public static class C3005b {

            /* renamed from: a */
            public int f19848a = 0;

            /* renamed from: b */
            public int f19849b = 0;

            /* renamed from: c */
            public int f19850c = 0;
        }

        /* renamed from: a */
        C3005b mo18290a(Context context, String str, AbstractC3004a aVar) throws LoadingException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.dynamite.DynamiteModule$b */
    /* loaded from: classes.dex */
    public static class C3006b {

        /* renamed from: a */
        public Cursor f19851a;

        private C3006b() {
        }

        /* synthetic */ C3006b(C3008a aVar) {
            this();
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static DynamiteModule m18304a(Context context, AbstractC3003a aVar, String str) throws LoadingException {
        C3006b bVar = f19844k.get();
        C3006b bVar2 = new C3006b(null);
        f19844k.set(bVar2);
        try {
            AbstractC3003a.C3005b a = aVar.mo18290a(context, str, f19845l);
            int i = a.f19848a;
            int i2 = a.f19849b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 68 + String.valueOf(str).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(i);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i2);
            Log.i("DynamiteModule", sb.toString());
            if (a.f19850c == 0 || ((a.f19850c == -1 && a.f19848a == 0) || (a.f19850c == 1 && a.f19849b == 0))) {
                int i3 = a.f19848a;
                int i4 = a.f19849b;
                StringBuilder sb2 = new StringBuilder(91);
                sb2.append("No acceptable module found. Local version is ");
                sb2.append(i3);
                sb2.append(" and remote version is ");
                sb2.append(i4);
                sb2.append(".");
                throw new LoadingException(sb2.toString(), (C3008a) null);
            } else if (a.f19850c == -1) {
                DynamiteModule c = m18294c(context, str);
                if (bVar2.f19851a != null) {
                    bVar2.f19851a.close();
                }
                f19844k.set(bVar);
                return c;
            } else if (a.f19850c == 1) {
                try {
                    DynamiteModule a2 = m18302a(context, str, a.f19849b);
                    if (bVar2.f19851a != null) {
                        bVar2.f19851a.close();
                    }
                    f19844k.set(bVar);
                    return a2;
                } catch (LoadingException e) {
                    String valueOf = String.valueOf(e.getMessage());
                    Log.w("DynamiteModule", valueOf.length() != 0 ? "Failed to load remote module: ".concat(valueOf) : new String("Failed to load remote module: "));
                    if (a.f19848a == 0 || aVar.mo18290a(context, str, new C3007c(a.f19848a, 0)).f19850c != -1) {
                        throw new LoadingException("Remote load failed. No local fallback found.", e, null);
                    }
                    DynamiteModule c2 = m18294c(context, str);
                    if (bVar2.f19851a != null) {
                        bVar2.f19851a.close();
                    }
                    f19844k.set(bVar);
                    return c2;
                }
            } else {
                int i5 = a.f19850c;
                StringBuilder sb3 = new StringBuilder(47);
                sb3.append("VersionPolicy returned invalid code:");
                sb3.append(i5);
                throw new LoadingException(sb3.toString(), (C3008a) null);
            }
        } catch (Throwable th) {
            if (bVar2.f19851a != null) {
                bVar2.f19851a.close();
            }
            f19844k.set(bVar);
            throw th;
        }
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

        /* synthetic */ LoadingException(String str, C3008a aVar) {
            this(str);
        }

        /* synthetic */ LoadingException(String str, Throwable th, C3008a aVar) {
            this(str, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.dynamite.DynamiteModule$c */
    /* loaded from: classes.dex */
    public static class C3007c implements AbstractC3003a.AbstractC3004a {

        /* renamed from: a */
        private final int f19852a;

        /* renamed from: b */
        private final int f19853b = 0;

        public C3007c(int i, int i2) {
            this.f19852a = i;
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.AbstractC3003a.AbstractC3004a
        /* renamed from: a */
        public final int mo18291a(Context context, String str, boolean z) {
            return 0;
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.AbstractC3003a.AbstractC3004a
        /* renamed from: a */
        public final int mo18292a(Context context, String str) {
            return this.f19852a;
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static int m18303a(Context context, String str) {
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
        } catch (Exception e) {
            String valueOf2 = String.valueOf(e.getMessage());
            Log.e("DynamiteModule", valueOf2.length() != 0 ? "Failed to load module descriptor class: ".concat(valueOf2) : new String("Failed to load module descriptor class: "));
            return 0;
        }
    }

    /* renamed from: a */
    public static int m18301a(Context context, String str, boolean z) {
        Class<?> loadClass;
        Field declaredField;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f19839f;
                if (bool == null) {
                    try {
                        loadClass = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName());
                        declaredField = loadClass.getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
                        String valueOf = String.valueOf(e);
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
                                    m18300a(classLoader);
                                } catch (LoadingException unused) {
                                }
                                bool = Boolean.TRUE;
                            }
                        } else if ("com.google.android.gms".equals(context.getApplicationContext().getPackageName())) {
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                        } else {
                            try {
                                int c = m18293c(context, str, z);
                                if (f19842i != null && !f19842i.isEmpty()) {
                                    C3015h hVar = new C3015h(f19842i, ClassLoader.getSystemClassLoader());
                                    m18300a(hVar);
                                    declaredField.set(null, hVar);
                                    f19839f = Boolean.TRUE;
                                    return c;
                                }
                                return c;
                            } catch (LoadingException unused2) {
                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                bool = Boolean.FALSE;
                            }
                        }
                        f19839f = bool;
                    }
                }
                if (!bool.booleanValue()) {
                    return m18295b(context, str, z);
                }
                try {
                    return m18293c(context, str, z);
                } catch (LoadingException e2) {
                    String valueOf2 = String.valueOf(e2.getMessage());
                    Log.w("DynamiteModule", valueOf2.length() != 0 ? "Failed to retrieve remote module version: ".concat(valueOf2) : new String("Failed to retrieve remote module version: "));
                    return 0;
                }
            }
        } catch (Throwable th) {
            C2959i.m18450a(context, th);
            throw th;
        }
    }

    /* renamed from: b */
    private static int m18295b(Context context, String str, boolean z) {
        AbstractC3016i a = m18305a(context);
        if (a == null) {
            return 0;
        }
        try {
            if (a.mo18289a() >= 2) {
                return a.mo18285b(BinderC2993f.m18337a(context), str, z);
            }
            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
            return a.mo18287a(BinderC2993f.m18337a(context), str, z);
        } catch (RemoteException e) {
            String valueOf = String.valueOf(e.getMessage());
            Log.w("DynamiteModule", valueOf.length() != 0 ? "Failed to retrieve remote module version: ".concat(valueOf) : new String("Failed to retrieve remote module version: "));
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00b4  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int m18293c(android.content.Context r8, java.lang.String r9, boolean r10) throws com.google.android.gms.dynamite.DynamiteModule.LoadingException {
        /*
            r0 = 0
            android.content.ContentResolver r1 = r8.getContentResolver()     // Catch: all -> 0x009f, Exception -> 0x00a1
            if (r10 == 0) goto L_0x000a
            java.lang.String r8 = "api_force_staging"
            goto L_0x000c
        L_0x000a:
            java.lang.String r8 = "api"
        L_0x000c:
            java.lang.String r10 = java.lang.String.valueOf(r8)     // Catch: all -> 0x009f, Exception -> 0x00a1
            int r10 = r10.length()     // Catch: all -> 0x009f, Exception -> 0x00a1
            int r10 = r10 + 42
            java.lang.String r2 = java.lang.String.valueOf(r9)     // Catch: all -> 0x009f, Exception -> 0x00a1
            int r2 = r2.length()     // Catch: all -> 0x009f, Exception -> 0x00a1
            int r10 = r10 + r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x009f, Exception -> 0x00a1
            r2.<init>(r10)     // Catch: all -> 0x009f, Exception -> 0x00a1
            java.lang.String r10 = "content://com.google.android.gms.chimera/"
            r2.append(r10)     // Catch: all -> 0x009f, Exception -> 0x00a1
            r2.append(r8)     // Catch: all -> 0x009f, Exception -> 0x00a1
            java.lang.String r8 = "/"
            r2.append(r8)     // Catch: all -> 0x009f, Exception -> 0x00a1
            r2.append(r9)     // Catch: all -> 0x009f, Exception -> 0x00a1
            java.lang.String r8 = r2.toString()     // Catch: all -> 0x009f, Exception -> 0x00a1
            android.net.Uri r2 = android.net.Uri.parse(r8)     // Catch: all -> 0x009f, Exception -> 0x00a1
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r8 = r1.query(r2, r3, r4, r5, r6)     // Catch: all -> 0x009f, Exception -> 0x00a1
            if (r8 == 0) goto L_0x0087
            boolean r9 = r8.moveToFirst()     // Catch: all -> 0x0096, Exception -> 0x009a
            if (r9 == 0) goto L_0x0087
            r9 = 0
            int r9 = r8.getInt(r9)     // Catch: all -> 0x0096, Exception -> 0x009a
            if (r9 <= 0) goto L_0x0081
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r10 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r10)     // Catch: all -> 0x0096, Exception -> 0x009a
            r1 = 2
            java.lang.String r1 = r8.getString(r1)     // Catch: all -> 0x007e
            com.google.android.gms.dynamite.DynamiteModule.f19842i = r1     // Catch: all -> 0x007e
            java.lang.String r1 = "loaderVersion"
            int r1 = r8.getColumnIndex(r1)     // Catch: all -> 0x007e
            if (r1 < 0) goto L_0x006b
            int r1 = r8.getInt(r1)     // Catch: all -> 0x007e
            com.google.android.gms.dynamite.DynamiteModule.f19843j = r1     // Catch: all -> 0x007e
        L_0x006b:
            monitor-exit(r10)     // Catch: all -> 0x007e
            java.lang.ThreadLocal<com.google.android.gms.dynamite.DynamiteModule$b> r10 = com.google.android.gms.dynamite.DynamiteModule.f19844k     // Catch: all -> 0x0096, Exception -> 0x009a
            java.lang.Object r10 = r10.get()     // Catch: all -> 0x0096, Exception -> 0x009a
            com.google.android.gms.dynamite.DynamiteModule$b r10 = (com.google.android.gms.dynamite.DynamiteModule.C3006b) r10     // Catch: all -> 0x0096, Exception -> 0x009a
            if (r10 == 0) goto L_0x0081
            android.database.Cursor r1 = r10.f19851a     // Catch: all -> 0x0096, Exception -> 0x009a
            if (r1 != 0) goto L_0x0081
            r10.f19851a = r8     // Catch: all -> 0x0096, Exception -> 0x009a
            r8 = r0
            goto L_0x0081
        L_0x007e:
            r9 = move-exception
            monitor-exit(r10)     // Catch: all -> 0x007e
            throw r9     // Catch: all -> 0x0096, Exception -> 0x009a
        L_0x0081:
            if (r8 == 0) goto L_0x0086
            r8.close()
        L_0x0086:
            return r9
        L_0x0087:
            java.lang.String r9 = "DynamiteModule"
            java.lang.String r10 = "Failed to retrieve remote module version."
            android.util.Log.w(r9, r10)     // Catch: all -> 0x0096, Exception -> 0x009a
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r9 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch: all -> 0x0096, Exception -> 0x009a
            java.lang.String r10 = "Failed to connect to dynamite module ContentResolver."
            r9.<init>(r10, r0)     // Catch: all -> 0x0096, Exception -> 0x009a
            throw r9     // Catch: all -> 0x0096, Exception -> 0x009a
        L_0x0096:
            r9 = move-exception
            r0 = r8
            r8 = r9
            goto L_0x00b2
        L_0x009a:
            r9 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
            goto L_0x00a3
        L_0x009f:
            r8 = move-exception
            goto L_0x00b2
        L_0x00a1:
            r8 = move-exception
            r9 = r0
        L_0x00a3:
            boolean r10 = r8 instanceof com.google.android.gms.dynamite.DynamiteModule.LoadingException     // Catch: all -> 0x00b0
            if (r10 == 0) goto L_0x00a8
            throw r8     // Catch: all -> 0x00b0
        L_0x00a8:
            com.google.android.gms.dynamite.DynamiteModule$LoadingException r10 = new com.google.android.gms.dynamite.DynamiteModule$LoadingException     // Catch: all -> 0x00b0
            java.lang.String r1 = "V2 version check failed"
            r10.<init>(r1, r8, r0)     // Catch: all -> 0x00b0
            throw r10     // Catch: all -> 0x00b0
        L_0x00b0:
            r8 = move-exception
            r0 = r9
        L_0x00b2:
            if (r0 == 0) goto L_0x00b7
            r0.close()
        L_0x00b7:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.m18293c(android.content.Context, java.lang.String, boolean):int");
    }

    @KeepForSdk
    /* renamed from: b */
    public static int m18297b(Context context, String str) {
        return m18301a(context, str, false);
    }

    /* renamed from: c */
    private static DynamiteModule m18294c(Context context, String str) {
        String valueOf = String.valueOf(str);
        Log.i("DynamiteModule", valueOf.length() != 0 ? "Selected local version of ".concat(valueOf) : new String("Selected local version of "));
        return new DynamiteModule(context.getApplicationContext());
    }

    /* renamed from: a */
    private static DynamiteModule m18302a(Context context, String str, int i) throws LoadingException {
        Boolean bool;
        AbstractC2989d dVar;
        try {
            synchronized (DynamiteModule.class) {
                bool = f19839f;
            }
            if (bool == null) {
                throw new LoadingException("Failed to determine which loading route to use.", (C3008a) null);
            } else if (bool.booleanValue()) {
                return m18296b(context, str, i);
            } else {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51);
                sb.append("Selected remote version of ");
                sb.append(str);
                sb.append(", version >= ");
                sb.append(i);
                Log.i("DynamiteModule", sb.toString());
                AbstractC3016i a = m18305a(context);
                if (a != null) {
                    if (a.mo18289a() >= 2) {
                        dVar = a.mo18286b(BinderC2993f.m18337a(context), str, i);
                    } else {
                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                        dVar = a.mo18288a(BinderC2993f.m18337a(context), str, i);
                    }
                    if (BinderC2993f.m18338a(dVar) != null) {
                        return new DynamiteModule((Context) BinderC2993f.m18338a(dVar));
                    }
                    throw new LoadingException("Failed to load remote module.", (C3008a) null);
                }
                throw new LoadingException("Failed to create IDynamiteLoader.", (C3008a) null);
            }
        } catch (RemoteException e) {
            throw new LoadingException("Failed to load remote module.", e, null);
        } catch (LoadingException e2) {
            throw e2;
        } catch (Throwable th) {
            C2959i.m18450a(context, th);
            throw new LoadingException("Failed to load remote module.", th, null);
        }
    }

    /* renamed from: a */
    private static AbstractC3016i m18305a(Context context) {
        AbstractC3016i iVar;
        synchronized (DynamiteModule.class) {
            if (f19840g != null) {
                return f19840g;
            } else if (C2772e.m19193b().mo19198a(context) != 0) {
                return null;
            } else {
                try {
                    IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                    if (iBinder == null) {
                        iVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                        if (queryLocalInterface instanceof AbstractC3016i) {
                            iVar = (AbstractC3016i) queryLocalInterface;
                        } else {
                            iVar = new C3017j(iBinder);
                        }
                    }
                    if (iVar != null) {
                        f19840g = iVar;
                        return iVar;
                    }
                } catch (Exception e) {
                    String valueOf = String.valueOf(e.getMessage());
                    Log.e("DynamiteModule", valueOf.length() != 0 ? "Failed to load IDynamiteLoader from GmsCore: ".concat(valueOf) : new String("Failed to load IDynamiteLoader from GmsCore: "));
                }
                return null;
            }
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public final Context m18306a() {
        return this.f19847n;
    }

    /* renamed from: b */
    private static DynamiteModule m18296b(Context context, String str, int i) throws LoadingException, RemoteException {
        AbstractC3018k kVar;
        AbstractC2989d dVar;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51);
        sb.append("Selected remote version of ");
        sb.append(str);
        sb.append(", version >= ");
        sb.append(i);
        Log.i("DynamiteModule", sb.toString());
        synchronized (DynamiteModule.class) {
            kVar = f19841h;
        }
        if (kVar != null) {
            C3006b bVar = f19844k.get();
            if (bVar == null || bVar.f19851a == null) {
                throw new LoadingException("No result cursor", (C3008a) null);
            }
            Context applicationContext = context.getApplicationContext();
            Cursor cursor = bVar.f19851a;
            BinderC2993f.m18337a((Object) null);
            if (m18298b().booleanValue()) {
                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                dVar = kVar.mo18283b(BinderC2993f.m18337a(applicationContext), str, i, BinderC2993f.m18337a(cursor));
            } else {
                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                dVar = kVar.mo18284a(BinderC2993f.m18337a(applicationContext), str, i, BinderC2993f.m18337a(cursor));
            }
            Context context2 = (Context) BinderC2993f.m18338a(dVar);
            if (context2 != null) {
                return new DynamiteModule(context2);
            }
            throw new LoadingException("Failed to get module context", (C3008a) null);
        }
        throw new LoadingException("DynamiteLoaderV2 was not cached.", (C3008a) null);
    }

    /* renamed from: b */
    private static Boolean m18298b() {
        Boolean valueOf;
        synchronized (DynamiteModule.class) {
            valueOf = Boolean.valueOf(f19843j >= 2);
        }
        return valueOf;
    }

    @GuardedBy("DynamiteModule.class")
    /* renamed from: a */
    private static void m18300a(ClassLoader classLoader) throws LoadingException {
        AbstractC3018k kVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                kVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                if (queryLocalInterface instanceof AbstractC3018k) {
                    kVar = (AbstractC3018k) queryLocalInterface;
                } else {
                    kVar = new C3019l(iBinder);
                }
            }
            f19841h = kVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new LoadingException("Failed to instantiate dynamite loader", e, null);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public final IBinder m18299a(String str) throws LoadingException {
        try {
            return (IBinder) this.f19847n.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            String valueOf = String.valueOf(str);
            throw new LoadingException(valueOf.length() != 0 ? "Failed to instantiate module class: ".concat(valueOf) : new String("Failed to instantiate module class: "), e, null);
        }
    }

    private DynamiteModule(Context context) {
        this.f19847n = (Context) C2793aa.m19050a(context);
    }
}
