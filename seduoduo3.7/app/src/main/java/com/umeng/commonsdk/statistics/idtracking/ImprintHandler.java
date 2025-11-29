package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.proguard.TSerializer;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.internal.OnImprintChangedListener;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback;
import com.umeng.commonsdk.statistics.proto.Imprint;
import com.umeng.commonsdk.statistics.proto.ImprintValue;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes2.dex */
public class ImprintHandler implements FileLockCallback {

    /* renamed from: f */
    public static Context f34809f;

    /* renamed from: g */
    public static FileLockUtil f34810g;

    /* renamed from: j */
    public OnImprintChangedListener f34813j;

    /* renamed from: k */
    public C5065a f34814k = new C5065a();

    /* renamed from: l */
    public Imprint f34815l = null;

    /* renamed from: a */
    public static Object f34804a = new Object();

    /* renamed from: b */
    public static final byte[] f34805b = "pbl0".getBytes();

    /* renamed from: c */
    public static Map<String, ArrayList<UMImprintChangeCallback>> f34806c = new HashMap();

    /* renamed from: d */
    public static Object f34807d = new Object();

    /* renamed from: e */
    public static ImprintHandler f34808e = null;

    /* renamed from: h */
    public static Map<String, UMImprintPreProcessCallback> f34811h = new HashMap();

    /* renamed from: i */
    public static Object f34812i = new Object();

    public ImprintHandler(Context context) {
        f34809f = context.getApplicationContext();
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    /* renamed from: a */
    public boolean mo6341a(File file, int i) {
        if (i == 0) {
            f34808e.m6561d();
        } else if (i == 1) {
            f34808e.m6570a(file);
        }
        return true;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    /* renamed from: a */
    public boolean mo6340a(String str) {
        return false;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    /* renamed from: a */
    public boolean mo6339a(String str, Object obj) {
        return false;
    }

    /* renamed from: b */
    public void m6564b(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (!TextUtils.isEmpty(str) && uMImprintChangeCallback != null) {
            m6569a(str, uMImprintChangeCallback);
        }
    }

    /* renamed from: c */
    public final boolean m6562c(Imprint dVar) {
        if (!dVar.m6380g().equals(m6573a(dVar))) {
            return false;
        }
        for (ImprintValue eVar : dVar.m6385c().values()) {
            byte[] d = DataHelper.m6689d(eVar.m6358g());
            byte[] a = m6571a(eVar);
            for (int i = 0; i < 4; i++) {
                if (d[i] != a[i]) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: d */
    public final Imprint m6560d(Imprint dVar) {
        ArrayList<UMImprintChangeCallback> arrayList;
        boolean z;
        ArrayList<UMImprintChangeCallback> arrayList2;
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        Map<String, ImprintValue> c = dVar.m6385c();
        ArrayList<String> arrayList3 = new ArrayList(c.size() / 2);
        Iterator<Map.Entry<String, ImprintValue>> it = c.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, ImprintValue> next = it.next();
            if (!next.getValue().m6361d()) {
                arrayList3.add(next.getKey());
            } else {
                String key = next.getKey();
                String str = next.getValue().f34987g;
                synchronized (f34812i) {
                    z = !TextUtils.isEmpty(key) && f34811h.containsKey(key) && (uMImprintPreProcessCallback = f34811h.get(key)) != null && uMImprintPreProcessCallback.mo6510b(key, str);
                }
                if (z) {
                    arrayList3.add(key);
                }
                synchronized (f34807d) {
                    if (!TextUtils.isEmpty(key) && f34806c.containsKey(key) && (arrayList2 = f34806c.get(key)) != null) {
                        for (int i = 0; i < arrayList2.size(); i++) {
                            arrayList2.get(i).mo6511a(key, str);
                        }
                    }
                }
            }
        }
        for (String str2 : arrayList3) {
            synchronized (f34807d) {
                if (!TextUtils.isEmpty(str2) && f34806c.containsKey(str2) && (arrayList = f34806c.get(str2)) != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        arrayList.get(i2).mo6511a(str2, null);
                    }
                }
            }
            c.remove(str2);
        }
        return dVar;
    }

    /* renamed from: a */
    public static synchronized ImprintHandler m6575a(Context context) {
        ImprintHandler imprintHandler;
        synchronized (ImprintHandler.class) {
            if (f34808e == null) {
                f34808e = new ImprintHandler(context);
                f34810g = new FileLockUtil();
                if (f34810g != null) {
                    f34810g.m6337a(new File(f34809f.getFilesDir(), ".imprint"), f34808e, 0);
                }
            }
            imprintHandler = f34808e;
        }
        return imprintHandler;
    }

    /* renamed from: b */
    public void m6565b(Imprint dVar) {
        boolean z;
        if (dVar == null) {
            if (AnalyticsConstants.f34725d) {
                MLog.m6632a("Imprint is null");
            }
        } else if (m6562c(dVar)) {
            if (AnalyticsConstants.f34725d) {
                MLog.m6632a("Imprint is ok");
            }
            HashMap hashMap = new HashMap();
            synchronized (this) {
                Imprint dVar2 = this.f34815l;
                String str = null;
                String g = dVar2 == null ? null : dVar2.m6380g();
                if (dVar2 == null) {
                    m6560d(dVar);
                } else {
                    m6572a(dVar2, dVar, hashMap);
                    dVar = dVar2;
                }
                this.f34815l = dVar;
                if (dVar != null) {
                    str = dVar.m6380g();
                }
                z = !m6567a(g, str);
            }
            Imprint dVar3 = this.f34815l;
            if (dVar3 != null) {
                boolean z2 = AnalyticsConstants.f34725d;
                if (z) {
                    this.f34814k.m6559a(dVar3);
                    OnImprintChangedListener dVar4 = this.f34813j;
                    if (dVar4 != null) {
                        dVar4.mo6477a(this.f34814k);
                    }
                }
            }
            if (hashMap.size() > 0) {
                synchronized (f34807d) {
                    for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (!TextUtils.isEmpty(key) && f34806c.containsKey(key)) {
                            ULog.m6599c("--->>> target imprint key is: " + key + "; value is: " + value);
                            ArrayList<UMImprintChangeCallback> arrayList = f34806c.get(key);
                            if (arrayList != null) {
                                for (int i = 0; i < arrayList.size(); i++) {
                                    arrayList.get(i).mo6511a(key, value);
                                }
                            }
                        }
                    }
                }
            }
        } else if (AnalyticsConstants.f34725d) {
            MLog.m6627b("Imprint is not valid");
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.idtracking.ImprintHandler$a */
    /* loaded from: classes2.dex */
    public static class C5065a {

        /* renamed from: a */
        public Map<String, String> f34816a = new HashMap();

        /* renamed from: a */
        public synchronized void m6558a(String str) {
            if (this.f34816a != null && this.f34816a.size() > 0 && !TextUtils.isEmpty(str) && this.f34816a.containsKey(str)) {
                this.f34816a.remove(str);
            }
        }

        /* renamed from: b */
        public final synchronized void m6556b(Imprint dVar) {
            ImprintValue eVar;
            if (dVar != null) {
                if (dVar.m6383d()) {
                    Map<String, ImprintValue> c = dVar.m6385c();
                    for (String str : c.keySet()) {
                        if (!TextUtils.isEmpty(str) && (eVar = c.get(str)) != null) {
                            String c2 = eVar.m6363c();
                            if (!TextUtils.isEmpty(c2)) {
                                this.f34816a.put(str, c2);
                                if (AnalyticsConstants.f34725d) {
                                    Log.i("ImprintHandler", "imKey is " + str + ", imValue is " + c2);
                                }
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        public void m6559a(Imprint dVar) {
            if (dVar != null) {
                m6556b(dVar);
            }
        }

        /* renamed from: a */
        public synchronized String m6557a(String str, String str2) {
            if (!TextUtils.isEmpty(str) && this.f34816a.size() > 0) {
                String str3 = this.f34816a.get(str);
                return !TextUtils.isEmpty(str3) ? str3 : str2;
            }
            return str2;
        }
    }

    /* renamed from: c */
    public void m6563c() {
        if (this.f34815l != null && f34810g != null) {
            File file = new File(f34809f.getFilesDir(), ".imprint");
            if (!file.exists()) {
                try {
                    try {
                        file.createNewFile();
                    } catch (IOException e) {
                        UMCrashManager.m7016a(f34809f, e);
                    }
                } catch (IOException unused) {
                    file.createNewFile();
                }
            }
            f34810g.m6337a(file, f34808e, 1);
        }
    }

    /* renamed from: a */
    public static void m6569a(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        synchronized (f34807d) {
            int i = 0;
            if (f34806c.containsKey(str)) {
                ArrayList<UMImprintChangeCallback> arrayList = f34806c.get(str);
                int size = arrayList.size();
                ULog.m6599c("--->>> addCallback: before add: callbacks size is: " + size);
                while (i < size) {
                    if (uMImprintChangeCallback == arrayList.get(i)) {
                        ULog.m6599c("--->>> addCallback: callback has exist, just exit");
                        return;
                    }
                    i++;
                }
                arrayList.add(uMImprintChangeCallback);
                ULog.m6599c("--->>> addCallback: after add: callbacks size is: " + arrayList.size());
            } else {
                ArrayList<UMImprintChangeCallback> arrayList2 = new ArrayList<>();
                int size2 = arrayList2.size();
                ULog.m6599c("--->>> addCallback: before add: callbacks size is: " + size2);
                while (i < size2) {
                    if (uMImprintChangeCallback == arrayList2.get(i)) {
                        ULog.m6599c("--->>> addCallback: callback has exist, just exit");
                        return;
                    }
                    i++;
                }
                arrayList2.add(uMImprintChangeCallback);
                ULog.m6599c("--->>> addCallback: after add: callbacks size is: " + arrayList2.size());
                f34806c.put(str, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0035 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.InputStream] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m6561d() {
        /*
            r5 = this;
            java.io.File r0 = new java.io.File
            android.content.Context r1 = com.umeng.commonsdk.statistics.idtracking.ImprintHandler.f34809f
            java.io.File r1 = r1.getFilesDir()
            java.lang.String r2 = ".imprint"
            r0.<init>(r1, r2)
            java.lang.Object r1 = com.umeng.commonsdk.statistics.idtracking.ImprintHandler.f34804a
            monitor-enter(r1)
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L58
            if (r0 != 0) goto L18
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            return
        L18:
            r0 = 0
            android.content.Context r2 = com.umeng.commonsdk.statistics.idtracking.ImprintHandler.f34809f     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L2d
            java.lang.String r3 = ".imprint"
            java.io.FileInputStream r2 = r2.openFileInput(r3)     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L2d
            byte[] r0 = com.umeng.commonsdk.statistics.common.HelperUtils.m6641a(r2)     // Catch: java.lang.Exception -> L29 java.lang.Throwable -> L50
        L25:
            com.umeng.commonsdk.statistics.common.HelperUtils.m6635c(r2)     // Catch: java.lang.Throwable -> L58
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
            com.umeng.commonsdk.proguard.l r3 = new com.umeng.commonsdk.proguard.l     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L58
            r3.<init>()     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L58
            r3.m6815a(r2, r0)     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L58
            r5.f34815l = r2     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L58
            com.umeng.commonsdk.statistics.idtracking.ImprintHandler$a r0 = r5.f34814k     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L58
            r0.m6559a(r2)     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L58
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
            com.umeng.commonsdk.statistics.common.HelperUtils.m6635c(r0)     // Catch: java.lang.Throwable -> L58
            throw r2     // Catch: java.lang.Throwable -> L58
        L58:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.idtracking.ImprintHandler.m6561d():void");
    }

    /* renamed from: a */
    public void m6568a(String str, UMImprintPreProcessCallback uMImprintPreProcessCallback) {
        if (!TextUtils.isEmpty(str) && uMImprintPreProcessCallback != null) {
            synchronized (f34812i) {
                if (!f34811h.containsKey(str)) {
                    f34811h.put(str, uMImprintPreProcessCallback);
                    UMRTLog.m7104c("MobclickRT", "--->>> registPreProcessCallback: key : " + str + " regist success.");
                } else {
                    UMRTLog.m7104c("MobclickRT", "--->>> key : " + str + " PreProcesser has registed!");
                }
            }
        }
    }

    /* renamed from: b */
    public C5065a m6566b() {
        return this.f34814k;
    }

    /* renamed from: a */
    public void m6574a(OnImprintChangedListener dVar) {
        this.f34813j = dVar;
    }

    /* renamed from: a */
    public String m6573a(Imprint dVar) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : new TreeMap(dVar.m6385c()).entrySet()) {
            sb.append((String) entry.getKey());
            if (((ImprintValue) entry.getValue()).m6361d()) {
                sb.append(((ImprintValue) entry.getValue()).m6363c());
            }
            sb.append(((ImprintValue) entry.getValue()).m6360e());
            sb.append(((ImprintValue) entry.getValue()).m6358g());
        }
        sb.append(dVar.f34971h);
        return HelperUtils.m6639a(sb.toString()).toLowerCase(Locale.US);
    }

    /* renamed from: a */
    public byte[] m6571a(ImprintValue eVar) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(null);
        allocate.putLong(eVar.m6360e());
        byte[] array = allocate.array();
        byte[] bArr = f34805b;
        byte[] bArr2 = new byte[4];
        for (int i = 0; i < 4; i++) {
            bArr2[i] = (byte) (array[i] ^ bArr[i]);
        }
        return bArr2;
    }

    /* renamed from: a */
    public byte[] m6576a() {
        try {
            synchronized (this) {
                if (this.f34815l == null) {
                    return null;
                }
                return new TSerializer().m6814a(this.f34815l);
            }
        } catch (Throwable th) {
            UMCrashManager.m7016a(f34809f, th);
            return null;
        }
    }

    /* renamed from: a */
    public final boolean m6567a(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    /* renamed from: a */
    public final Imprint m6572a(Imprint dVar, Imprint dVar2, Map<String, String> map) {
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        ArrayList<UMImprintChangeCallback> arrayList;
        if (dVar2 == null) {
            return dVar;
        }
        Map<String, ImprintValue> c = dVar.m6385c();
        for (Map.Entry<String, ImprintValue> entry : dVar2.m6385c().entrySet()) {
            int i = 0;
            if (entry.getValue().m6361d()) {
                String key = entry.getKey();
                String str = entry.getValue().f34987g;
                synchronized (f34812i) {
                    if (!TextUtils.isEmpty(key) && f34811h.containsKey(key) && (uMImprintPreProcessCallback = f34811h.get(key)) != null && uMImprintPreProcessCallback.mo6510b(key, str)) {
                        i = 1;
                    }
                }
                if (i == 0) {
                    c.put(entry.getKey(), entry.getValue());
                    synchronized (f34807d) {
                        if (!TextUtils.isEmpty(key) && f34806c.containsKey(key) && f34806c.get(key) != null) {
                            map.put(key, str);
                        }
                    }
                } else {
                    UMRTLog.m7104c("MobclickRT", "--->>> merge: [" + key + "] should be ignored.");
                }
            } else {
                String key2 = entry.getKey();
                synchronized (f34807d) {
                    if (!TextUtils.isEmpty(key2) && f34806c.containsKey(key2) && (arrayList = f34806c.get(key2)) != null) {
                        while (i < arrayList.size()) {
                            arrayList.get(i).mo6511a(key2, null);
                            i++;
                        }
                    }
                }
                c.remove(key2);
                this.f34814k.m6558a(key2);
            }
        }
        dVar.m6389a(dVar2.m6382e());
        dVar.m6388a(m6573a(dVar));
        return dVar;
    }

    /* renamed from: a */
    public final void m6570a(File file) {
        if (this.f34815l != null) {
            try {
                synchronized (f34804a) {
                    byte[] a = new TSerializer().m6814a(this.f34815l);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(a);
                        fileOutputStream.flush();
                    } finally {
                        HelperUtils.m6640a(fileOutputStream);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
