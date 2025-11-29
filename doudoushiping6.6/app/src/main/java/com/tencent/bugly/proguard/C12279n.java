package com.tencent.bugly.proguard;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.tencent.bugly.crashreport.common.info.C12213a;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.bugly.proguard.n */
/* loaded from: classes5.dex */
public final class C12279n {

    /* renamed from: a */
    public static final long f41861a = System.currentTimeMillis();

    /* renamed from: b */
    private static C12279n f41862b;

    /* renamed from: c */
    private Context f41863c;

    /* renamed from: f */
    private SharedPreferences f41866f;

    /* renamed from: e */
    private Map<Integer, Map<String, C12278m>> f41865e = new HashMap();

    /* renamed from: d */
    private String f41864d = C12213a.m30989b().f41437d;

    private C12279n(Context context) {
        this.f41863c = context;
        this.f41866f = context.getSharedPreferences("crashrecord", 0);
    }

    /* renamed from: a */
    public static synchronized C12279n m30673a(Context context) {
        C12279n nVar;
        synchronized (C12279n.class) {
            if (f41862b == null) {
                f41862b = new C12279n(context);
            }
            nVar = f41862b;
        }
        return nVar;
    }

    /* renamed from: a */
    public static synchronized C12279n m30677a() {
        C12279n nVar;
        synchronized (C12279n.class) {
            nVar = f41862b;
        }
        return nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public synchronized boolean m30669b(int i) {
        try {
            List<C12278m> c = m30666c(i);
            if (c == null) {
                return false;
            }
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (C12278m mVar : c) {
                if (mVar.f41855b != null && mVar.f41855b.equalsIgnoreCase(this.f41864d) && mVar.f41857d > 0) {
                    arrayList.add(mVar);
                }
                if (mVar.f41856c + 86400000 < currentTimeMillis) {
                    arrayList2.add(mVar);
                }
            }
            Collections.sort(arrayList);
            if (arrayList.size() < 2) {
                c.removeAll(arrayList2);
                m30674a(i, (int) c);
                return false;
            } else if (arrayList.size() <= 0 || ((C12278m) arrayList.get(arrayList.size() - 1)).f41856c + 86400000 >= currentTimeMillis) {
                return true;
            } else {
                c.clear();
                m30674a(i, (int) c);
                return false;
            }
        } catch (Exception unused) {
            C12296x.m30569e("isFrequentCrash failed", new Object[0]);
            return false;
        }
    }

    /* renamed from: a */
    public final void m30675a(int i, final int i2) {
        C12294w.m30584a().m30583a(new Runnable() { // from class: com.tencent.bugly.proguard.n.1
            @Override // java.lang.Runnable
            public final void run() {
                C12278m mVar;
                try {
                    if (!TextUtils.isEmpty(C12279n.this.f41864d)) {
                        List<C12278m> c = C12279n.this.m30666c(r2);
                        if (c == null) {
                            c = new ArrayList();
                        }
                        if (C12279n.this.f41865e.get(Integer.valueOf(r2)) == null) {
                            C12279n.this.f41865e.put(Integer.valueOf(r2), new HashMap());
                        }
                        if (((Map) C12279n.this.f41865e.get(Integer.valueOf(r2))).get(C12279n.this.f41864d) == null) {
                            mVar = new C12278m();
                            mVar.f41854a = r2;
                            mVar.f41860g = C12279n.f41861a;
                            mVar.f41855b = C12279n.this.f41864d;
                            mVar.f41859f = C12213a.m30989b().f41444k;
                            mVar.f41858e = C12213a.m30989b().f41439f;
                            mVar.f41856c = System.currentTimeMillis();
                            mVar.f41857d = i2;
                            ((Map) C12279n.this.f41865e.get(Integer.valueOf(r2))).put(C12279n.this.f41864d, mVar);
                        } else {
                            mVar = (C12278m) ((Map) C12279n.this.f41865e.get(Integer.valueOf(r2))).get(C12279n.this.f41864d);
                            mVar.f41857d = i2;
                        }
                        ArrayList arrayList = new ArrayList();
                        boolean z = false;
                        for (C12278m mVar2 : c) {
                            if (mVar2.f41860g == mVar.f41860g && mVar2.f41855b != null && mVar2.f41855b.equalsIgnoreCase(mVar.f41855b)) {
                                z = true;
                                mVar2.f41857d = mVar.f41857d;
                            }
                            if (!(mVar2.f41858e == null || mVar2.f41858e.equalsIgnoreCase(mVar.f41858e)) || (!(mVar2.f41859f == null || mVar2.f41859f.equalsIgnoreCase(mVar.f41859f)) || mVar2.f41857d <= 0)) {
                                arrayList.add(mVar2);
                            }
                        }
                        c.removeAll(arrayList);
                        if (!z) {
                            c.add(mVar);
                        }
                        C12279n.this.m30674a(r2, (int) c);
                    }
                } catch (Exception unused) {
                    C12296x.m30569e("saveCrashRecord failed", new Object[0]);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
        if (r6 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
        if (r6 == null) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.ObjectInputStream] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized <T extends java.util.List<?>> T m30666c(int r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            r0 = 0
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5e
            android.content.Context r3 = r5.f41863c     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5e
            java.lang.String r4 = "crashrecord"
            java.io.File r3 = r3.getDir(r4, r1)     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5e
            r4.<init>()     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5e
            r4.append(r6)     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5e
            java.lang.String r6 = r4.toString()     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5e
            r2.<init>(r3, r6)     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5e
            boolean r6 = r2.exists()     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5e
            if (r6 != 0) goto L24
            monitor-exit(r5)
            return r0
        L24:
            java.io.ObjectInputStream r6 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L39 java.lang.ClassNotFoundException -> L3c java.io.IOException -> L4a
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L39 java.lang.ClassNotFoundException -> L3c java.io.IOException -> L4a
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L39 java.lang.ClassNotFoundException -> L3c java.io.IOException -> L4a
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L39 java.lang.ClassNotFoundException -> L3c java.io.IOException -> L4a
            java.lang.Object r2 = r6.readObject()     // Catch: java.lang.ClassNotFoundException -> L3d java.io.IOException -> L4b java.lang.Throwable -> L55
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.ClassNotFoundException -> L3d java.io.IOException -> L4b java.lang.Throwable -> L55
            r6.close()     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5e
            monitor-exit(r5)
            return r2
        L39:
            r2 = move-exception
            r6 = r0
            goto L56
        L3c:
            r6 = r0
        L3d:
            java.lang.String r2 = "get object error"
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L55
            com.tencent.bugly.proguard.C12296x.m30576a(r2, r3)     // Catch: java.lang.Throwable -> L55
            if (r6 == 0) goto L65
        L46:
            r6.close()     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5e
            goto L65
        L4a:
            r6 = r0
        L4b:
            java.lang.String r2 = "open record file error"
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L55
            com.tencent.bugly.proguard.C12296x.m30576a(r2, r3)     // Catch: java.lang.Throwable -> L55
            if (r6 == 0) goto L65
            goto L46
        L55:
            r2 = move-exception
        L56:
            if (r6 == 0) goto L5b
            r6.close()     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5e
        L5b:
            throw r2     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5e
        L5c:
            r6 = move-exception
            goto L67
        L5e:
            java.lang.String r6 = "readCrashRecord error"
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L5c
            com.tencent.bugly.proguard.C12296x.m30569e(r6, r1)     // Catch: java.lang.Throwable -> L5c
        L65:
            monitor-exit(r5)
            return r0
        L67:
            monitor-exit(r5)
            goto L6a
        L69:
            throw r6
        L6a:
            goto L69
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.C12279n.m30666c(int):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized <T extends List<?>> void m30674a(int i, T t) {
        ObjectOutputStream objectOutputStream;
        Throwable th;
        IOException e;
        ObjectOutputStream objectOutputStream2;
        if (t != null) {
            try {
                File dir = this.f41863c.getDir("crashrecord", 0);
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                objectOutputStream = null;
                try {
                    try {
                        objectOutputStream2 = new ObjectOutputStream(new FileOutputStream(new File(dir, sb.toString())));
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (Exception unused) {
                C12296x.m30569e("writeCrashRecord error", new Object[0]);
            }
            try {
                objectOutputStream2.writeObject(t);
                objectOutputStream2.close();
            } catch (IOException e3) {
                e = e3;
                objectOutputStream = objectOutputStream2;
                e.printStackTrace();
                C12296x.m30576a("open record file error", new Object[0]);
                if (objectOutputStream != null) {
                    objectOutputStream.close();
                }
            } catch (Throwable th3) {
                th = th3;
                objectOutputStream = objectOutputStream2;
                if (objectOutputStream != null) {
                    objectOutputStream.close();
                }
                throw th;
            }
        }
    }

    /* renamed from: a */
    public final synchronized boolean m30676a(final int i) {
        boolean z;
        z = true;
        try {
            SharedPreferences sharedPreferences = this.f41866f;
            z = sharedPreferences.getBoolean(i + AbstractC17582d.f55805a + this.f41864d, true);
            C12294w.m30584a().m30583a(new Runnable() { // from class: com.tencent.bugly.proguard.n.2
                @Override // java.lang.Runnable
                public final void run() {
                    boolean b = C12279n.this.m30669b(i);
                    SharedPreferences.Editor edit = C12279n.this.f41866f.edit();
                    edit.putBoolean(i + AbstractC17582d.f55805a + C12279n.this.f41864d, !b).commit();
                }
            });
        } catch (Exception unused) {
            C12296x.m30569e("canInit error", new Object[0]);
            return z;
        }
        return z;
    }
}
