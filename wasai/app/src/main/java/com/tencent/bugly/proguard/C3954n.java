package com.tencent.bugly.proguard;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import com.tencent.bugly.crashreport.common.info.C3888a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.n */
/* loaded from: classes.dex */
public final class C3954n {

    /* renamed from: a */
    public static final long f18526a = System.currentTimeMillis();

    /* renamed from: b */
    private static C3954n f18527b;

    /* renamed from: c */
    private Context f18528c;

    /* renamed from: f */
    private SharedPreferences f18531f;

    /* renamed from: e */
    private Map<Integer, Map<String, C3953m>> f18530e = new HashMap();

    /* renamed from: d */
    private String f18529d = C3888a.m6258b().f18102d;

    private C3954n(Context context) {
        this.f18528c = context;
        this.f18531f = context.getSharedPreferences("crashrecord", 0);
    }

    /* renamed from: a */
    public static synchronized C3954n m5949a(Context context) {
        C3954n nVar;
        synchronized (C3954n.class) {
            if (f18527b == null) {
                f18527b = new C3954n(context);
            }
            nVar = f18527b;
        }
        return nVar;
    }

    /* renamed from: a */
    public static synchronized C3954n m5953a() {
        C3954n nVar;
        synchronized (C3954n.class) {
            nVar = f18527b;
        }
        return nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public synchronized boolean m5945b(int i) {
        try {
            List<C3953m> c = m5942c(i);
            if (c == null) {
                return false;
            }
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (C3953m mVar : c) {
                if (mVar.f18520b != null && mVar.f18520b.equalsIgnoreCase(this.f18529d) && mVar.f18522d > 0) {
                    arrayList.add(mVar);
                }
                if (mVar.f18521c + JConstants.DAY < currentTimeMillis) {
                    arrayList2.add(mVar);
                }
            }
            Collections.sort(arrayList);
            if (arrayList.size() < 2) {
                c.removeAll(arrayList2);
                m5950a(i, (int) c);
                return false;
            } else if (arrayList.size() <= 0 || ((C3953m) arrayList.get(arrayList.size() - 1)).f18521c + JConstants.DAY >= currentTimeMillis) {
                return true;
            } else {
                c.clear();
                m5950a(i, (int) c);
                return false;
            }
        } catch (Exception unused) {
            C3971x.m5864e("isFrequentCrash failed", new Object[0]);
            return false;
        }
    }

    /* renamed from: a */
    public final void m5951a(int i, final int i2) {
        C3969w.m5879a().m5878a(new Runnable() { // from class: com.tencent.bugly.proguard.n.1
            @Override // java.lang.Runnable
            public final void run() {
                C3953m mVar;
                try {
                    if (!TextUtils.isEmpty(C3954n.this.f18529d)) {
                        List<C3953m> c = C3954n.this.m5942c(r2);
                        if (c == null) {
                            c = new ArrayList();
                        }
                        if (C3954n.this.f18530e.get(Integer.valueOf(r2)) == null) {
                            C3954n.this.f18530e.put(Integer.valueOf(r2), new HashMap());
                        }
                        if (((Map) C3954n.this.f18530e.get(Integer.valueOf(r2))).get(C3954n.this.f18529d) == null) {
                            mVar = new C3953m();
                            mVar.f18519a = r2;
                            mVar.f18525g = C3954n.f18526a;
                            mVar.f18520b = C3954n.this.f18529d;
                            mVar.f18524f = C3888a.m6258b().f18108j;
                            mVar.f18523e = C3888a.m6258b().f18104f;
                            mVar.f18521c = System.currentTimeMillis();
                            mVar.f18522d = i2;
                            ((Map) C3954n.this.f18530e.get(Integer.valueOf(r2))).put(C3954n.this.f18529d, mVar);
                        } else {
                            mVar = (C3953m) ((Map) C3954n.this.f18530e.get(Integer.valueOf(r2))).get(C3954n.this.f18529d);
                            mVar.f18522d = i2;
                        }
                        ArrayList arrayList = new ArrayList();
                        boolean z = false;
                        for (C3953m mVar2 : c) {
                            if (mVar2.f18525g == mVar.f18525g && mVar2.f18520b != null && mVar2.f18520b.equalsIgnoreCase(mVar.f18520b)) {
                                z = true;
                                mVar2.f18522d = mVar.f18522d;
                            }
                            if (!(mVar2.f18523e == null || mVar2.f18523e.equalsIgnoreCase(mVar.f18523e)) || (!(mVar2.f18524f == null || mVar2.f18524f.equalsIgnoreCase(mVar.f18524f)) || mVar2.f18522d <= 0)) {
                                arrayList.add(mVar2);
                            }
                        }
                        c.removeAll(arrayList);
                        if (!z) {
                            c.add(mVar);
                        }
                        C3954n.this.m5950a(r2, (int) c);
                    }
                } catch (Exception unused) {
                    C3971x.m5864e("saveCrashRecord failed", new Object[0]);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
        if (r6 == null) goto L_0x0065;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
        if (r6 == null) goto L_0x0065;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized <T extends java.util.List<?>> T m5942c(int r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            r0 = 0
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch: all -> 0x005c, Exception -> 0x005e
            android.content.Context r3 = r5.f18528c     // Catch: all -> 0x005c, Exception -> 0x005e
            java.lang.String r4 = "crashrecord"
            java.io.File r3 = r3.getDir(r4, r1)     // Catch: all -> 0x005c, Exception -> 0x005e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x005c, Exception -> 0x005e
            r4.<init>()     // Catch: all -> 0x005c, Exception -> 0x005e
            r4.append(r6)     // Catch: all -> 0x005c, Exception -> 0x005e
            java.lang.String r6 = r4.toString()     // Catch: all -> 0x005c, Exception -> 0x005e
            r2.<init>(r3, r6)     // Catch: all -> 0x005c, Exception -> 0x005e
            boolean r6 = r2.exists()     // Catch: all -> 0x005c, Exception -> 0x005e
            if (r6 != 0) goto L_0x0024
            monitor-exit(r5)
            return r0
        L_0x0024:
            java.io.ObjectInputStream r6 = new java.io.ObjectInputStream     // Catch: all -> 0x0039, ClassNotFoundException -> 0x003c, IOException -> 0x004a
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: all -> 0x0039, ClassNotFoundException -> 0x003c, IOException -> 0x004a
            r3.<init>(r2)     // Catch: all -> 0x0039, ClassNotFoundException -> 0x003c, IOException -> 0x004a
            r6.<init>(r3)     // Catch: all -> 0x0039, ClassNotFoundException -> 0x003c, IOException -> 0x004a
            java.lang.Object r2 = r6.readObject()     // Catch: ClassNotFoundException -> 0x003d, IOException -> 0x004b, all -> 0x0055
            java.util.List r2 = (java.util.List) r2     // Catch: ClassNotFoundException -> 0x003d, IOException -> 0x004b, all -> 0x0055
            r6.close()     // Catch: all -> 0x005c, Exception -> 0x005e
            monitor-exit(r5)
            return r2
        L_0x0039:
            r2 = move-exception
            r6 = r0
            goto L_0x0056
        L_0x003c:
            r6 = r0
        L_0x003d:
            java.lang.String r2 = "get object error"
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: all -> 0x0055
            com.tencent.bugly.proguard.C3971x.m5871a(r2, r3)     // Catch: all -> 0x0055
            if (r6 == 0) goto L_0x0065
        L_0x0046:
            r6.close()     // Catch: all -> 0x005c, Exception -> 0x005e
            goto L_0x0065
        L_0x004a:
            r6 = r0
        L_0x004b:
            java.lang.String r2 = "open record file error"
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: all -> 0x0055
            com.tencent.bugly.proguard.C3971x.m5871a(r2, r3)     // Catch: all -> 0x0055
            if (r6 == 0) goto L_0x0065
            goto L_0x0046
        L_0x0055:
            r2 = move-exception
        L_0x0056:
            if (r6 == 0) goto L_0x005b
            r6.close()     // Catch: all -> 0x005c, Exception -> 0x005e
        L_0x005b:
            throw r2     // Catch: all -> 0x005c, Exception -> 0x005e
        L_0x005c:
            r6 = move-exception
            goto L_0x0067
        L_0x005e:
            java.lang.String r6 = "readCrashRecord error"
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: all -> 0x005c
            com.tencent.bugly.proguard.C3971x.m5864e(r6, r1)     // Catch: all -> 0x005c
        L_0x0065:
            monitor-exit(r5)
            return r0
        L_0x0067:
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.C3954n.m5942c(int):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized <T extends List<?>> void m5950a(int i, T t) {
        ObjectOutputStream objectOutputStream;
        Throwable th;
        IOException e;
        ObjectOutputStream objectOutputStream2;
        if (t != null) {
            try {
                File dir = this.f18528c.getDir("crashrecord", 0);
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
                C3971x.m5864e("writeCrashRecord error", new Object[0]);
            }
            try {
                objectOutputStream2.writeObject(t);
                objectOutputStream2.close();
            } catch (IOException e3) {
                e = e3;
                objectOutputStream = objectOutputStream2;
                e.printStackTrace();
                C3971x.m5871a("open record file error", new Object[0]);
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
    public final synchronized boolean m5952a(final int i) {
        boolean z;
        z = true;
        try {
            SharedPreferences sharedPreferences = this.f18531f;
            z = sharedPreferences.getBoolean(i + "_" + this.f18529d, true);
            C3969w.m5879a().m5878a(new Runnable() { // from class: com.tencent.bugly.proguard.n.2
                @Override // java.lang.Runnable
                public final void run() {
                    boolean b = C3954n.this.m5945b(i);
                    SharedPreferences.Editor edit = C3954n.this.f18531f.edit();
                    edit.putBoolean(i + "_" + C3954n.this.f18529d, !b).commit();
                }
            });
        } catch (Exception unused) {
            C3971x.m5864e("canInit error", new Object[0]);
            return z;
        }
        return z;
    }
}
