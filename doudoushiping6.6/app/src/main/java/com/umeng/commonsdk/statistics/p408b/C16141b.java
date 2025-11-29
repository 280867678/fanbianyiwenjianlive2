package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.commonsdk.proguard.C16057ba;
import com.umeng.commonsdk.statistics.C16111a;
import com.umeng.commonsdk.statistics.p407a.C16112a;
import com.umeng.commonsdk.statistics.p407a.C16114c;
import com.umeng.commonsdk.statistics.p407a.C16115d;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import com.umeng.commonsdk.statistics.p409c.AbstractC16169c;
import com.umeng.commonsdk.statistics.p409c.AbstractC16176g;
import com.umeng.commonsdk.statistics.proto.C16212d;
import com.umeng.commonsdk.statistics.proto.C16219e;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.umeng.commonsdk.statistics.b.b */
/* loaded from: classes3.dex */
public class C16141b {

    /* renamed from: a */
    private static final String f50217a = "ImprintHandler";

    /* renamed from: c */
    private static final String f50219c = ".imprint";

    /* renamed from: k */
    private static Context f50224k;

    /* renamed from: e */
    private AbstractC16176g f50225e;

    /* renamed from: h */
    private C16142a f50226h = new C16142a();

    /* renamed from: i */
    private C16212d f50227i = null;

    /* renamed from: b */
    private static Object f50218b = new Object();

    /* renamed from: d */
    private static final byte[] f50220d = "pbl0".getBytes();

    /* renamed from: f */
    private static Map<String, ArrayList<AbstractC16169c>> f50221f = new HashMap();

    /* renamed from: g */
    private static Object f50222g = new Object();

    /* renamed from: j */
    private static C16141b f50223j = null;

    private C16141b(Context context) {
        f50224k = context.getApplicationContext();
    }

    /* renamed from: a */
    public static synchronized C16141b m23858a(Context context) {
        C16141b bVar;
        synchronized (C16141b.class) {
            if (f50223j == null) {
                f50223j = new C16141b(context);
                f50223j.m23842e();
            }
            bVar = f50223j;
        }
        return bVar;
    }

    /* renamed from: c */
    private static void m23846c(String str, AbstractC16169c cVar) {
        synchronized (f50222g) {
            int i = 0;
            if (f50221f.containsKey(str)) {
                ArrayList<AbstractC16169c> arrayList = f50221f.get(str);
                int size = arrayList.size();
                C16138j.m23891c("--->>> addCallback: before add: callbacks size is: " + size);
                while (i < size) {
                    if (cVar == arrayList.get(i)) {
                        C16138j.m23891c("--->>> addCallback: callback has exist, just exit");
                        return;
                    }
                    i++;
                }
                arrayList.add(cVar);
                C16138j.m23891c("--->>> addCallback: after add: callbacks size is: " + arrayList.size());
            } else {
                ArrayList<AbstractC16169c> arrayList2 = new ArrayList<>();
                int size2 = arrayList2.size();
                C16138j.m23891c("--->>> addCallback: before add: callbacks size is: " + size2);
                while (i < size2) {
                    if (cVar == arrayList2.get(i)) {
                        C16138j.m23891c("--->>> addCallback: callback has exist, just exit");
                        return;
                    }
                    i++;
                }
                arrayList2.add(cVar);
                C16138j.m23891c("--->>> addCallback: after add: callbacks size is: " + arrayList2.size());
                f50221f.put(str, arrayList2);
            }
        }
    }

    /* renamed from: d */
    private static void m23843d(String str, AbstractC16169c cVar) {
        if (!TextUtils.isEmpty(str) && cVar != null) {
            synchronized (f50222g) {
                if (f50221f.containsKey(str)) {
                    ArrayList<AbstractC16169c> arrayList = f50221f.get(str);
                    if (cVar != null && arrayList.size() > 0) {
                        int size = arrayList.size();
                        C16138j.m23891c("--->>> removeCallback: before remove: callbacks size is: " + size);
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                break;
                            } else if (cVar == arrayList.get(i)) {
                                C16138j.m23891c("--->>> removeCallback: remove index " + i);
                                arrayList.remove(i);
                                break;
                            } else {
                                i++;
                            }
                        }
                        C16138j.m23891c("--->>> removeCallback: after remove: callbacks size is: " + arrayList.size());
                        if (arrayList.size() == 0) {
                            C16138j.m23891c("--->>> removeCallback: remove key from map: key = " + str);
                            f50221f.remove(str);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m23853a(String str, AbstractC16169c cVar) {
        if (!TextUtils.isEmpty(str) && cVar != null) {
            m23846c(str, cVar);
        }
    }

    /* renamed from: b */
    public void m23849b(String str, AbstractC16169c cVar) {
        if (!TextUtils.isEmpty(str) && cVar != null) {
            m23843d(str, cVar);
        }
    }

    /* renamed from: a */
    public void m23857a(AbstractC16176g gVar) {
        this.f50225e = gVar;
    }

    /* renamed from: a */
    public String m23856a(C16212d dVar) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : new TreeMap(dVar.m23594c()).entrySet()) {
            sb.append((String) entry.getKey());
            if (((C16219e) entry.getValue()).m23558d()) {
                sb.append(((C16219e) entry.getValue()).m23563b());
            }
            sb.append(((C16219e) entry.getValue()).m23557e());
            sb.append(((C16219e) entry.getValue()).m23554h());
        }
        sb.append(dVar.f50472b);
        return C16114c.m23980a(sb.toString()).toLowerCase(Locale.US);
    }

    /* renamed from: c */
    private boolean m23847c(C16212d dVar) {
        if (!dVar.m23587i().equals(m23856a(dVar))) {
            return false;
        }
        for (C16219e eVar : dVar.m23594c().values()) {
            byte[] a = C16112a.m24045a(eVar.m23554h());
            byte[] a2 = m23854a(eVar);
            for (int i = 0; i < 4; i++) {
                if (a[i] != a2[i]) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public byte[] m23854a(C16219e eVar) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(null);
        allocate.putLong(eVar.m23557e());
        byte[] array = allocate.array();
        byte[] bArr = f50220d;
        byte[] bArr2 = new byte[4];
        for (int i = 0; i < 4; i++) {
            bArr2[i] = (byte) (array[i] ^ bArr[i]);
        }
        return bArr2;
    }

    /* renamed from: b */
    public void m23850b(C16212d dVar) {
        C16212d dVar2;
        boolean z;
        if (dVar == null) {
            if (C16111a.f50125f) {
                C16115d.m23967b("Imprint is null");
            }
        } else if (m23847c(dVar)) {
            if (C16111a.f50125f) {
                C16115d.m23967b("Imprint is ok");
            }
            HashMap hashMap = new HashMap();
            synchronized (this) {
                C16212d dVar3 = this.f50227i;
                String str = null;
                String i = dVar3 == null ? null : dVar3.m23587i();
                if (dVar3 == null) {
                    dVar2 = m23844d(dVar);
                } else {
                    dVar2 = m23855a(dVar3, dVar, hashMap);
                }
                this.f50227i = dVar2;
                if (dVar2 != null) {
                    str = dVar2.m23587i();
                }
                z = !m23852a(i, str);
            }
            if (this.f50227i != null) {
                boolean z2 = C16111a.f50125f;
                if (z) {
                    this.f50226h.m23841a(this.f50227i);
                    AbstractC16176g gVar = this.f50225e;
                    if (gVar != null) {
                        gVar.mo23725a(this.f50226h);
                    }
                }
            }
            if (hashMap.size() > 0) {
                synchronized (f50222g) {
                    for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (!TextUtils.isEmpty(key) && f50221f.containsKey(key)) {
                            C16138j.m23891c("--->>> target imprint key is: " + key + "; value is: " + value);
                            ArrayList<AbstractC16169c> arrayList = f50221f.get(key);
                            if (arrayList != null) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    arrayList.get(i2).m23784a(key, value);
                                }
                            }
                        }
                    }
                }
            }
        } else if (C16111a.f50125f) {
            C16115d.m23949e("Imprint is not valid");
        }
    }

    /* renamed from: a */
    private boolean m23852a(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    /* renamed from: a */
    private C16212d m23855a(C16212d dVar, C16212d dVar2, Map<String, String> map) {
        if (dVar2 == null) {
            return dVar;
        }
        Map<String, C16219e> c = dVar.m23594c();
        for (Map.Entry<String, C16219e> entry : dVar2.m23594c().entrySet()) {
            if (entry.getValue().m23558d()) {
                c.put(entry.getKey(), entry.getValue());
                synchronized (f50222g) {
                    String key = entry.getKey();
                    String str = entry.getValue().f50490a;
                    if (!TextUtils.isEmpty(key) && f50221f.containsKey(key) && f50221f.get(key) != null) {
                        map.put(key, str);
                    }
                }
            } else {
                String key2 = entry.getKey();
                c.remove(key2);
                this.f50226h.m23840a(key2);
            }
        }
        dVar.m23604a(dVar2.m23590f());
        dVar.m23601a(m23856a(dVar));
        return dVar;
    }

    /* renamed from: d */
    private C16212d m23844d(C16212d dVar) {
        Map<String, C16219e> c = dVar.m23594c();
        ArrayList<String> arrayList = new ArrayList(c.size() / 2);
        for (Map.Entry<String, C16219e> entry : c.entrySet()) {
            if (!entry.getValue().m23558d()) {
                arrayList.add(entry.getKey());
            }
        }
        for (String str : arrayList) {
            c.remove(str);
        }
        return dVar;
    }

    /* renamed from: a */
    public synchronized C16212d m23859a() {
        return this.f50227i;
    }

    /* renamed from: b */
    public C16142a m23851b() {
        return this.f50226h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0035 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.InputStream] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m23842e() {
        /*
            r5 = this;
            java.io.File r0 = new java.io.File
            android.content.Context r1 = com.umeng.commonsdk.statistics.p408b.C16141b.f50224k
            java.io.File r1 = r1.getFilesDir()
            java.lang.String r2 = ".imprint"
            r0.<init>(r1, r2)
            java.lang.Object r1 = com.umeng.commonsdk.statistics.p408b.C16141b.f50218b
            monitor-enter(r1)
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L58
            if (r0 != 0) goto L18
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            return
        L18:
            r0 = 0
            android.content.Context r2 = com.umeng.commonsdk.statistics.p408b.C16141b.f50224k     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L2d
            java.lang.String r3 = ".imprint"
            java.io.FileInputStream r2 = r2.openFileInput(r3)     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L2d
            byte[] r0 = com.umeng.commonsdk.statistics.p407a.C16114c.m23977b(r2)     // Catch: java.lang.Exception -> L29 java.lang.Throwable -> L50
        L25:
            com.umeng.commonsdk.statistics.p407a.C16114c.m23975c(r2)     // Catch: java.lang.Throwable -> L58
            goto L33
        L29:
            r3 = move-exception
            goto L2f
        L2b:
            r2 = move-exception
            goto L54
        L2d:
            r3 = move-exception
            r2 = r0
        L2f:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L50
            goto L25
        L33:
            if (r0 == 0) goto L4e
            com.umeng.commonsdk.statistics.proto.d r2 = new com.umeng.commonsdk.statistics.proto.d     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L58
            r2.<init>()     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L58
            com.umeng.commonsdk.proguard.au r3 = new com.umeng.commonsdk.proguard.au     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L58
            r3.<init>()     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L58
            r3.m24357a(r2, r0)     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L58
            r5.f50227i = r2     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L58
            com.umeng.commonsdk.statistics.b.b$a r0 = r5.f50226h     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L58
            r0.m23841a(r2)     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L58
            goto L4e
        L4a:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L58
        L4e:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            return
        L50:
            r0 = move-exception
            r4 = r2
            r2 = r0
            r0 = r4
        L54:
            com.umeng.commonsdk.statistics.p407a.C16114c.m23975c(r0)     // Catch: java.lang.Throwable -> L58
            throw r2     // Catch: java.lang.Throwable -> L58
        L58:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            goto L5c
        L5b:
            throw r0
        L5c:
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.p408b.C16141b.m23842e():void");
    }

    /* renamed from: c */
    public void m23848c() {
        if (this.f50227i != null) {
            try {
                synchronized (f50218b) {
                    byte[] a = new C16057ba().m24342a(this.f50227i);
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(f50224k.getFilesDir(), f50219c));
                    fileOutputStream.write(a);
                    fileOutputStream.flush();
                    C16114c.m23981a(fileOutputStream);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    public boolean m23845d() {
        return new File(f50224k.getFilesDir(), f50219c).delete();
    }

    /* renamed from: com.umeng.commonsdk.statistics.b.b$a */
    /* loaded from: classes3.dex */
    public static class C16142a {

        /* renamed from: a */
        private Map<String, String> f50228a = new HashMap();

        C16142a() {
        }

        /* renamed from: a */
        public synchronized void m23840a(String str) {
            if (this.f50228a != null && this.f50228a.size() > 0 && !TextUtils.isEmpty(str) && this.f50228a.containsKey(str)) {
                this.f50228a.remove(str);
            }
        }

        C16142a(C16212d dVar) {
            m23841a(dVar);
        }

        /* renamed from: a */
        public void m23841a(C16212d dVar) {
            if (dVar != null) {
                m23838b(dVar);
            }
        }

        /* renamed from: b */
        private synchronized void m23838b(C16212d dVar) {
            C16219e eVar;
            if (dVar != null) {
                if (dVar.m23591e()) {
                    Map<String, C16219e> c = dVar.m23594c();
                    for (String str : c.keySet()) {
                        if (!TextUtils.isEmpty(str) && (eVar = c.get(str)) != null) {
                            String b = eVar.m23563b();
                            if (!TextUtils.isEmpty(b)) {
                                this.f50228a.put(str, b);
                                if (C16111a.f50125f) {
                                    Log.i(C16141b.f50217a, "imKey is " + str + ", imValue is " + b);
                                }
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        public synchronized String m23839a(String str, String str2) {
            if (!TextUtils.isEmpty(str) && this.f50228a.size() > 0) {
                String str3 = this.f50228a.get(str);
                return !TextUtils.isEmpty(str3) ? str3 : str2;
            }
            return str2;
        }
    }
}
