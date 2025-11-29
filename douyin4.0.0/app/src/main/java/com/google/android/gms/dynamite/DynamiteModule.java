package com.google.android.gms.dynamite;

import android.content.Context;
import android.database.Cursor;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.C3135e;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.C3322i;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.AbstractC3352d;
import com.google.android.gms.dynamic.BinderC3356f;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
/* loaded from: classes.dex */
public final class DynamiteModule {
    @GuardedBy("DynamiteModule.class")

    /* renamed from: f */
    private static Boolean f21865f = null;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: g */
    private static AbstractC3379i f21866g = null;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: h */
    private static AbstractC3381k f21867h = null;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: i */
    private static String f21868i = null;
    @GuardedBy("DynamiteModule.class")

    /* renamed from: j */
    private static int f21869j = -1;

    /* renamed from: n */
    private final Context f21873n;

    /* renamed from: k */
    private static final ThreadLocal<C3369b> f21870k = new ThreadLocal<>();

    /* renamed from: l */
    private static final AbstractC3366a.AbstractC3367a f21871l = new C3371a();
    @KeepForSdk

    /* renamed from: a */
    public static final AbstractC3366a f21860a = new C3372b();
    @KeepForSdk

    /* renamed from: b */
    public static final AbstractC3366a f21861b = new C3373c();
    @KeepForSdk

    /* renamed from: c */
    public static final AbstractC3366a f21862c = new C3374d();
    @KeepForSdk

    /* renamed from: d */
    public static final AbstractC3366a f21863d = new C3375e();
    @KeepForSdk

    /* renamed from: e */
    public static final AbstractC3366a f21864e = new C3376f();

    /* renamed from: m */
    private static final AbstractC3366a f21872m = new C3377g();

    @DynamiteApi
    /* loaded from: classes.dex */
    public static class DynamiteLoaderClassLoader {
        @GuardedBy("DynamiteLoaderClassLoader.class")
        public static ClassLoader sClassLoader;
    }

    /* renamed from: com.google.android.gms.dynamite.DynamiteModule$a */
    /* loaded from: classes.dex */
    public interface AbstractC3366a {

        /* renamed from: com.google.android.gms.dynamite.DynamiteModule$a$a */
        /* loaded from: classes.dex */
        public interface AbstractC3367a {
            /* renamed from: a */
            int mo20877a(Context context, String str);

            /* renamed from: a */
            int mo20876a(Context context, String str, boolean z) throws LoadingException;
        }

        /* renamed from: com.google.android.gms.dynamite.DynamiteModule$a$b */
        /* loaded from: classes.dex */
        public static class C3368b {

            /* renamed from: a */
            public int f21874a = 0;

            /* renamed from: b */
            public int f21875b = 0;

            /* renamed from: c */
            public int f21876c = 0;
        }

        /* renamed from: a */
        C3368b mo20875a(Context context, String str, AbstractC3367a aVar) throws LoadingException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.dynamite.DynamiteModule$b */
    /* loaded from: classes.dex */
    public static class C3369b {

        /* renamed from: a */
        public Cursor f21877a;

        private C3369b() {
        }

        /* synthetic */ C3369b(C3371a aVar) {
            this();
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static DynamiteModule m20889a(Context context, AbstractC3366a aVar, String str) throws LoadingException {
        C3369b bVar = f21870k.get();
        C3369b bVar2 = new C3369b(null);
        f21870k.set(bVar2);
        try {
            AbstractC3366a.C3368b a = aVar.mo20875a(context, str, f21871l);
            int i = a.f21874a;
            int i2 = a.f21875b;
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
            if (a.f21876c == 0 || ((a.f21876c == -1 && a.f21874a == 0) || (a.f21876c == 1 && a.f21875b == 0))) {
                int i3 = a.f21874a;
                int i4 = a.f21875b;
                StringBuilder sb2 = new StringBuilder(91);
                sb2.append("No acceptable module found. Local version is ");
                sb2.append(i3);
                sb2.append(" and remote version is ");
                sb2.append(i4);
                sb2.append(".");
                throw new LoadingException(sb2.toString(), (C3371a) null);
            } else if (a.f21876c == -1) {
                DynamiteModule c = m20879c(context, str);
                if (bVar2.f21877a != null) {
                    bVar2.f21877a.close();
                }
                f21870k.set(bVar);
                return c;
            } else if (a.f21876c == 1) {
                try {
                    DynamiteModule a2 = m20887a(context, str, a.f21875b);
                    if (bVar2.f21877a != null) {
                        bVar2.f21877a.close();
                    }
                    f21870k.set(bVar);
                    return a2;
                } catch (LoadingException e) {
                    String valueOf = String.valueOf(e.getMessage());
                    Log.w("DynamiteModule", valueOf.length() != 0 ? "Failed to load remote module: ".concat(valueOf) : new String("Failed to load remote module: "));
                    if (a.f21874a == 0 || aVar.mo20875a(context, str, new C3370c(a.f21874a, 0)).f21876c != -1) {
                        throw new LoadingException("Remote load failed. No local fallback found.", e, null);
                    }
                    DynamiteModule c2 = m20879c(context, str);
                    if (bVar2.f21877a != null) {
                        bVar2.f21877a.close();
                    }
                    f21870k.set(bVar);
                    return c2;
                }
            } else {
                int i5 = a.f21876c;
                StringBuilder sb3 = new StringBuilder(47);
                sb3.append("VersionPolicy returned invalid code:");
                sb3.append(i5);
                throw new LoadingException(sb3.toString(), (C3371a) null);
            }
        } catch (Throwable th) {
            if (bVar2.f21877a != null) {
                bVar2.f21877a.close();
            }
            f21870k.set(bVar);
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

        /* synthetic */ LoadingException(String str, C3371a aVar) {
            this(str);
        }

        /* synthetic */ LoadingException(String str, Throwable th, C3371a aVar) {
            this(str, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.dynamite.DynamiteModule$c */
    /* loaded from: classes.dex */
    public static class C3370c implements AbstractC3366a.AbstractC3367a {

        /* renamed from: a */
        private final int f21878a;

        /* renamed from: b */
        private final int f21879b = 0;

        public C3370c(int i, int i2) {
            this.f21878a = i;
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.AbstractC3366a.AbstractC3367a
        /* renamed from: a */
        public final int mo20876a(Context context, String str, boolean z) {
            return 0;
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.AbstractC3366a.AbstractC3367a
        /* renamed from: a */
        public final int mo20877a(Context context, String str) {
            return this.f21878a;
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static int m20888a(Context context, String str) {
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
    public static int m20886a(Context context, String str, boolean z) {
        Class<?> loadClass;
        Field declaredField;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f21865f;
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
                                    m20885a(classLoader);
                                } catch (LoadingException unused) {
                                }
                                bool = Boolean.TRUE;
                            }
                        } else if ("com.google.android.gms".equals(context.getApplicationContext().getPackageName())) {
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                        } else {
                            try {
                                int c = m20878c(context, str, z);
                                if (f21868i != null && !f21868i.isEmpty()) {
                                    C3378h hVar = new C3378h(f21868i, ClassLoader.getSystemClassLoader());
                                    m20885a(hVar);
                                    declaredField.set(null, hVar);
                                    f21865f = Boolean.TRUE;
                                    return c;
                                }
                                return c;
                            } catch (LoadingException unused2) {
                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                bool = Boolean.FALSE;
                            }
                        }
                        f21865f = bool;
                    }
                }
                if (!bool.booleanValue()) {
                    return m20880b(context, str, z);
                }
                try {
                    return m20878c(context, str, z);
                } catch (LoadingException e2) {
                    String valueOf2 = String.valueOf(e2.getMessage());
                    Log.w("DynamiteModule", valueOf2.length() != 0 ? "Failed to retrieve remote module version: ".concat(valueOf2) : new String("Failed to retrieve remote module version: "));
                    return 0;
                }
            }
        } catch (Throwable th) {
            C3322i.m21035a(context, th);
            throw th;
        }
    }

    /* renamed from: b */
    private static int m20880b(Context context, String str, boolean z) {
        AbstractC3379i a = m20890a(context);
        if (a == null) {
            return 0;
        }
        try {
            if (a.mo20874a() >= 2) {
                return a.mo20870b(BinderC3356f.m20922a(context), str, z);
            }
            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
            return a.mo20872a(BinderC3356f.m20922a(context), str, z);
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
    private static int m20878c(android.content.Context r8, java.lang.String r9, boolean r10) throws com.google.android.gms.dynamite.DynamiteModule.LoadingException {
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
            com.google.android.gms.dynamite.DynamiteModule.f21868i = r1     // Catch: all -> 0x007e
            java.lang.String r1 = "loaderVersion"
            int r1 = r8.getColumnIndex(r1)     // Catch: all -> 0x007e
            if (r1 < 0) goto L_0x006b
            int r1 = r8.getInt(r1)     // Catch: all -> 0x007e
            com.google.android.gms.dynamite.DynamiteModule.f21869j = r1     // Catch: all -> 0x007e
        L_0x006b:
            monitor-exit(r10)     // Catch: all -> 0x007e
            java.lang.ThreadLocal<com.google.android.gms.dynamite.DynamiteModule$b> r10 = com.google.android.gms.dynamite.DynamiteModule.f21870k     // Catch: all -> 0x0096, Exception -> 0x009a
            java.lang.Object r10 = r10.get()     // Catch: all -> 0x0096, Exception -> 0x009a
            com.google.android.gms.dynamite.DynamiteModule$b r10 = (com.google.android.gms.dynamite.DynamiteModule.C3369b) r10     // Catch: all -> 0x0096, Exception -> 0x009a
            if (r10 == 0) goto L_0x0081
            android.database.Cursor r1 = r10.f21877a     // Catch: all -> 0x0096, Exception -> 0x009a
            if (r1 != 0) goto L_0x0081
            r10.f21877a = r8     // Catch: all -> 0x0096, Exception -> 0x009a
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.m20878c(android.content.Context, java.lang.String, boolean):int");
    }

    @KeepForSdk
    /* renamed from: b */
    public static int m20882b(Context context, String str) {
        return m20886a(context, str, false);
    }

    /* renamed from: c */
    private static DynamiteModule m20879c(Context context, String str) {
        String valueOf = String.valueOf(str);
        Log.i("DynamiteModule", valueOf.length() != 0 ? "Selected local version of ".concat(valueOf) : new String("Selected local version of "));
        return new DynamiteModule(context.getApplicationContext());
    }

    /* renamed from: a */
    private static DynamiteModule m20887a(Context context, String str, int i) throws LoadingException {
        Boolean bool;
        AbstractC3352d dVar;
        try {
            synchronized (DynamiteModule.class) {
                bool = f21865f;
            }
            if (bool == null) {
                throw new LoadingException("Failed to determine which loading route to use.", (C3371a) null);
            } else if (bool.booleanValue()) {
                return m20881b(context, str, i);
            } else {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51);
                sb.append("Selected remote version of ");
                sb.append(str);
                sb.append(", version >= ");
                sb.append(i);
                Log.i("DynamiteModule", sb.toString());
                AbstractC3379i a = m20890a(context);
                if (a != null) {
                    if (a.mo20874a() >= 2) {
                        dVar = a.mo20871b(BinderC3356f.m20922a(context), str, i);
                    } else {
                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                        dVar = a.mo20873a(BinderC3356f.m20922a(context), str, i);
                    }
                    if (BinderC3356f.m20923a(dVar) != null) {
                        return new DynamiteModule((Context) BinderC3356f.m20923a(dVar));
                    }
                    throw new LoadingException("Failed to load remote module.", (C3371a) null);
                }
                throw new LoadingException("Failed to create IDynamiteLoader.", (C3371a) null);
            }
        } catch (RemoteException e) {
            throw new LoadingException("Failed to load remote module.", e, null);
        } catch (LoadingException e2) {
            throw e2;
        } catch (Throwable th) {
            C3322i.m21035a(context, th);
            throw new LoadingException("Failed to load remote module.", th, null);
        }
    }

    /* renamed from: a */
    private static AbstractC3379i m20890a(Context context) {
        AbstractC3379i iVar;
        synchronized (DynamiteModule.class) {
            if (f21866g != null) {
                return f21866g;
            } else if (C3135e.m21778b().mo21783a(context) != 0) {
                return null;
            } else {
                try {
                    IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                    if (iBinder == null) {
                        iVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                        if (queryLocalInterface instanceof AbstractC3379i) {
                            iVar = (AbstractC3379i) queryLocalInterface;
                        } else {
                            iVar = new C3380j(iBinder);
                        }
                    }
                    if (iVar != null) {
                        f21866g = iVar;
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
    public final Context m20891a() {
        return this.f21873n;
    }

    /* renamed from: b */
    private static DynamiteModule m20881b(Context context, String str, int i) throws LoadingException, RemoteException {
        AbstractC3381k kVar;
        AbstractC3352d dVar;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51);
        sb.append("Selected remote version of ");
        sb.append(str);
        sb.append(", version >= ");
        sb.append(i);
        Log.i("DynamiteModule", sb.toString());
        synchronized (DynamiteModule.class) {
            kVar = f21867h;
        }
        if (kVar != null) {
            C3369b bVar = f21870k.get();
            if (bVar == null || bVar.f21877a == null) {
                throw new LoadingException("No result cursor", (C3371a) null);
            }
            Context applicationContext = context.getApplicationContext();
            Cursor cursor = bVar.f21877a;
            BinderC3356f.m20922a((Object) null);
            if (m20883b().booleanValue()) {
                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                dVar = kVar.mo20868b(BinderC3356f.m20922a(applicationContext), str, i, BinderC3356f.m20922a(cursor));
            } else {
                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                dVar = kVar.mo20869a(BinderC3356f.m20922a(applicationContext), str, i, BinderC3356f.m20922a(cursor));
            }
            Context context2 = (Context) BinderC3356f.m20923a(dVar);
            if (context2 != null) {
                return new DynamiteModule(context2);
            }
            throw new LoadingException("Failed to get module context", (C3371a) null);
        }
        throw new LoadingException("DynamiteLoaderV2 was not cached.", (C3371a) null);
    }

    /* renamed from: b */
    private static Boolean m20883b() {
        Boolean valueOf;
        synchronized (DynamiteModule.class) {
            valueOf = Boolean.valueOf(f21869j >= 2);
        }
        return valueOf;
    }

    @GuardedBy("DynamiteModule.class")
    /* renamed from: a */
    private static void m20885a(ClassLoader classLoader) throws LoadingException {
        AbstractC3381k kVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                kVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                if (queryLocalInterface instanceof AbstractC3381k) {
                    kVar = (AbstractC3381k) queryLocalInterface;
                } else {
                    kVar = new C3382l(iBinder);
                }
            }
            f21867h = kVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new LoadingException("Failed to instantiate dynamite loader", e, null);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public final IBinder m20884a(String str) throws LoadingException {
        try {
            return (IBinder) this.f21873n.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            String valueOf = String.valueOf(str);
            throw new LoadingException(valueOf.length() != 0 ? "Failed to instantiate module class: ".concat(valueOf) : new String("Failed to instantiate module class: "), e, null);
        }
    }

    private DynamiteModule(Context context) {
        this.f21873n = (Context) C3156aa.m21635a(context);
    }
}
