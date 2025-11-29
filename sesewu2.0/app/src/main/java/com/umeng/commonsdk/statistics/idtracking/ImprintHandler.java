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

/* loaded from: classes.dex */
public class ImprintHandler implements FileLockCallback {

    /* renamed from: a */
    private static final String f4617a = "ImprintHandler";

    /* renamed from: c */
    private static final String f4619c = ".imprint";

    /* renamed from: k */
    private static Context f4624k = null;

    /* renamed from: l */
    private static FileLockUtil f4625l = null;

    /* renamed from: m */
    private static final int f4626m = 0;

    /* renamed from: n */
    private static final int f4627n = 1;

    /* renamed from: e */
    private OnImprintChangedListener f4630e;

    /* renamed from: h */
    private C0730a f4631h = new C0730a();

    /* renamed from: i */
    private Imprint f4632i = null;

    /* renamed from: b */
    private static Object f4618b = new Object();

    /* renamed from: d */
    private static final byte[] f4620d = "pbl0".getBytes();

    /* renamed from: f */
    private static Map<String, ArrayList<UMImprintChangeCallback>> f4621f = new HashMap();

    /* renamed from: g */
    private static Object f4622g = new Object();

    /* renamed from: j */
    private static ImprintHandler f4623j = null;

    /* renamed from: o */
    private static Map<String, UMImprintPreProcessCallback> f4628o = new HashMap();

    /* renamed from: p */
    private static Object f4629p = new Object();

    private ImprintHandler(Context context) {
        f4624k = context.getApplicationContext();
    }

    /* renamed from: a */
    private static void m10271a(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        synchronized (f4622g) {
            int i = 0;
            if (f4621f.containsKey(str)) {
                ArrayList<UMImprintChangeCallback> arrayList = f4621f.get(str);
                int size = arrayList.size();
                ULog.m10328i("--->>> addCallback: before add: callbacks size is: " + size);
                while (i < size) {
                    if (uMImprintChangeCallback == arrayList.get(i)) {
                        ULog.m10328i("--->>> addCallback: callback has exist, just exit");
                        return;
                    }
                    i++;
                }
                arrayList.add(uMImprintChangeCallback);
                ULog.m10328i("--->>> addCallback: after add: callbacks size is: " + arrayList.size());
            } else {
                ArrayList<UMImprintChangeCallback> arrayList2 = new ArrayList<>();
                int size2 = arrayList2.size();
                ULog.m10328i("--->>> addCallback: before add: callbacks size is: " + size2);
                while (i < size2) {
                    if (uMImprintChangeCallback == arrayList2.get(i)) {
                        ULog.m10328i("--->>> addCallback: callback has exist, just exit");
                        return;
                    }
                    i++;
                }
                arrayList2.add(uMImprintChangeCallback);
                ULog.m10328i("--->>> addCallback: after add: callbacks size is: " + arrayList2.size());
                f4621f.put(str, arrayList2);
            }
        }
    }

    /* renamed from: b */
    private static void m10267b(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (!TextUtils.isEmpty(str) && uMImprintChangeCallback != null) {
            synchronized (f4622g) {
                try {
                    if (f4621f.containsKey(str)) {
                        ArrayList<UMImprintChangeCallback> arrayList = f4621f.get(str);
                        if (arrayList.size() > 0) {
                            int size = arrayList.size();
                            ULog.m10328i("--->>> removeCallback: before remove: callbacks size is: " + size);
                            int i = 0;
                            while (true) {
                                if (i >= size) {
                                    break;
                                } else if (uMImprintChangeCallback == arrayList.get(i)) {
                                    ULog.m10328i("--->>> removeCallback: remove index " + i);
                                    arrayList.remove(i);
                                    break;
                                } else {
                                    i++;
                                }
                            }
                            ULog.m10328i("--->>> removeCallback: after remove: callbacks size is: " + arrayList.size());
                            if (arrayList.size() == 0) {
                                ULog.m10328i("--->>> removeCallback: remove key from map: key = " + str);
                                f4621f.remove(str);
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private boolean m10265c(Imprint dVar) {
        if (!dVar.m10064i().equals(m10276a(dVar))) {
            return false;
        }
        for (ImprintValue eVar : dVar.m10071c().values()) {
            byte[] reverseHexString = DataHelper.reverseHexString(eVar.m10031h());
            byte[] a = m10274a(eVar);
            for (int i = 0; i < 4; i++) {
                if (reverseHexString[i] != a[i]) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: d */
    private Imprint m10263d(Imprint dVar) {
        ArrayList<UMImprintChangeCallback> arrayList;
        boolean z;
        ArrayList<UMImprintChangeCallback> arrayList2;
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        Map<String, ImprintValue> c = dVar.m10071c();
        ArrayList arrayList3 = new ArrayList(c.size() / 2);
        Iterator<Map.Entry<String, ImprintValue>> it = c.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, ImprintValue> next = it.next();
            if (!next.getValue().m10035d()) {
                arrayList3.add(next.getKey());
            } else {
                String key = next.getKey();
                String str = next.getValue().f4799a;
                synchronized (f4629p) {
                    z = !TextUtils.isEmpty(key) && f4628o.containsKey(key) && (uMImprintPreProcessCallback = f4628o.get(key)) != null && uMImprintPreProcessCallback.onPreProcessImprintKey(key, str);
                }
                if (z) {
                    arrayList3.add(key);
                }
                synchronized (f4622g) {
                    if (!TextUtils.isEmpty(key) && f4621f.containsKey(key) && (arrayList2 = f4621f.get(key)) != null) {
                        for (int i = 0; i < arrayList2.size(); i++) {
                            arrayList2.get(i).onImprintValueChanged(key, str);
                        }
                    }
                }
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            synchronized (f4622g) {
                if (!TextUtils.isEmpty(str2) && f4621f.containsKey(str2) && (arrayList = f4621f.get(str2)) != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        arrayList.get(i2).onImprintValueChanged(str2, null);
                    }
                }
            }
            c.remove(str2);
        }
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.InputStream] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m10262e() {
        /*
            r5 = this;
            java.io.File r0 = new java.io.File
            android.content.Context r1 = com.umeng.commonsdk.statistics.idtracking.ImprintHandler.f4624k
            java.io.File r1 = r1.getFilesDir()
            java.lang.String r2 = ".imprint"
            r0.<init>(r1, r2)
            java.lang.Object r1 = com.umeng.commonsdk.statistics.idtracking.ImprintHandler.f4618b
            monitor-enter(r1)
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L58
            if (r0 != 0) goto L18
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            return
        L18:
            r0 = 0
            android.content.Context r2 = com.umeng.commonsdk.statistics.idtracking.ImprintHandler.f4624k     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L30
            java.lang.String r3 = ".imprint"
            java.io.FileInputStream r2 = r2.openFileInput(r3)     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L30
            byte[] r0 = com.umeng.commonsdk.statistics.common.HelperUtils.readStreamToByteArray(r2)     // Catch: java.lang.Exception -> L29 java.lang.Throwable -> L53
        L25:
            com.umeng.commonsdk.statistics.common.HelperUtils.safeClose(r2)     // Catch: java.lang.Throwable -> L58
            goto L36
        L29:
            r3 = move-exception
            goto L32
        L2b:
            r2 = move-exception
            r4 = r2
            r2 = r0
            r0 = r4
            goto L54
        L30:
            r3 = move-exception
            r2 = r0
        L32:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L53
            goto L25
        L36:
            if (r0 == 0) goto L51
            com.umeng.commonsdk.statistics.proto.d r2 = new com.umeng.commonsdk.statistics.proto.d     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L58
            r2.<init>()     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L58
            com.umeng.commonsdk.proguard.l r3 = new com.umeng.commonsdk.proguard.l     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L58
            r3.<init>()     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L58
            r3.m10545a(r2, r0)     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L58
            r5.f4632i = r2     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L58
            com.umeng.commonsdk.statistics.idtracking.ImprintHandler$a r0 = r5.f4631h     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L58
            r0.m10261a(r2)     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L58
            goto L51
        L4d:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L58
        L51:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            return
        L53:
            r0 = move-exception
        L54:
            com.umeng.commonsdk.statistics.common.HelperUtils.safeClose(r2)     // Catch: java.lang.Throwable -> L58
            throw r0     // Catch: java.lang.Throwable -> L58
        L58:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.idtracking.ImprintHandler.m10262e():void");
    }

    public static synchronized ImprintHandler getImprintService(Context context) {
        ImprintHandler imprintHandler;
        synchronized (ImprintHandler.class) {
            if (f4623j == null) {
                f4623j = new ImprintHandler(context);
                FileLockUtil fileLockUtil = new FileLockUtil();
                f4625l = fileLockUtil;
                if (fileLockUtil != null) {
                    f4625l.doFileOperateion(new File(f4624k.getFilesDir(), f4619c), f4623j, 0);
                }
            }
            imprintHandler = f4623j;
        }
        return imprintHandler;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(File file, int i) {
        if (i == 0) {
            f4623j.m10262e();
        } else if (i == 1) {
            f4623j.m10273a(file);
        }
        return true;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str) {
        return false;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str, Object obj) {
        return false;
    }

    public void registImprintCallback(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (!TextUtils.isEmpty(str) && uMImprintChangeCallback != null) {
            m10271a(str, uMImprintChangeCallback);
        }
    }

    public void registPreProcessCallback(String str, UMImprintPreProcessCallback uMImprintPreProcessCallback) {
        if (!TextUtils.isEmpty(str) && uMImprintPreProcessCallback != null) {
            synchronized (f4629p) {
                try {
                    if (!f4628o.containsKey(str)) {
                        f4628o.put(str, uMImprintPreProcessCallback);
                        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> registPreProcessCallback: key : " + str + " regist success.");
                    } else {
                        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> key : " + str + " PreProcesser has registed!");
                    }
                }
            }
        }
    }

    public void unregistImprintCallback(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (!TextUtils.isEmpty(str) && uMImprintChangeCallback != null) {
            m10267b(str, uMImprintChangeCallback);
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.idtracking.ImprintHandler$a */
    /* loaded from: classes.dex */
    public static class C0730a {

        /* renamed from: a */
        private Map<String, String> f4633a = new HashMap();

        public C0730a() {
        }

        /* renamed from: b */
        private synchronized void m10258b(Imprint dVar) {
            ImprintValue eVar;
            if (dVar != null) {
                if (dVar.m10068e()) {
                    Map<String, ImprintValue> c = dVar.m10071c();
                    for (String str : c.keySet()) {
                        if (!TextUtils.isEmpty(str) && (eVar = c.get(str)) != null) {
                            String b = eVar.m10040b();
                            if (!TextUtils.isEmpty(b)) {
                                this.f4633a.put(str, b);
                                if (AnalyticsConstants.UM_DEBUG) {
                                    Log.i(ImprintHandler.f4617a, "imKey is " + str + ", imValue is " + b);
                                }
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        public synchronized void m10260a(String str) {
            Map<String, String> map = this.f4633a;
            if (map != null && map.size() > 0 && !TextUtils.isEmpty(str) && this.f4633a.containsKey(str)) {
                this.f4633a.remove(str);
            }
        }

        public C0730a(Imprint dVar) {
            m10261a(dVar);
        }

        /* renamed from: a */
        public void m10261a(Imprint dVar) {
            if (dVar != null) {
                m10258b(dVar);
            }
        }

        /* renamed from: a */
        public synchronized String m10259a(String str, String str2) {
            if (!TextUtils.isEmpty(str) && this.f4633a.size() > 0) {
                String str3 = this.f4633a.get(str);
                return !TextUtils.isEmpty(str3) ? str3 : str2;
            }
            return str2;
        }
    }

    /* renamed from: c */
    public C0730a m10266c() {
        return this.f4631h;
    }

    /* renamed from: b */
    public void m10268b(Imprint dVar) {
        Imprint dVar2;
        boolean z;
        if (dVar == null) {
            if (AnalyticsConstants.UM_DEBUG) {
                MLog.m10370d("Imprint is null");
            }
        } else if (m10265c(dVar)) {
            if (AnalyticsConstants.UM_DEBUG) {
                MLog.m10370d("Imprint is ok");
            }
            HashMap hashMap = new HashMap();
            synchronized (this) {
                Imprint dVar3 = this.f4632i;
                String str = null;
                String i = dVar3 == null ? null : dVar3.m10064i();
                if (dVar3 == null) {
                    dVar2 = m10263d(dVar);
                } else {
                    dVar2 = m10275a(dVar3, dVar, hashMap);
                }
                this.f4632i = dVar2;
                if (dVar2 != null) {
                    str = dVar2.m10064i();
                }
                z = !m10270a(i, str);
            }
            Imprint dVar4 = this.f4632i;
            if (dVar4 != null && z) {
                this.f4631h.m10261a(dVar4);
                OnImprintChangedListener dVar5 = this.f4630e;
                if (dVar5 != null) {
                    dVar5.onImprintChanged(this.f4631h);
                }
            }
            if (hashMap.size() > 0) {
                synchronized (f4622g) {
                    for (Map.Entry entry : hashMap.entrySet()) {
                        String str2 = (String) entry.getKey();
                        String str3 = (String) entry.getValue();
                        if (!TextUtils.isEmpty(str2) && f4621f.containsKey(str2)) {
                            ULog.m10328i("--->>> target imprint key is: " + str2 + "; value is: " + str3);
                            ArrayList<UMImprintChangeCallback> arrayList = f4621f.get(str2);
                            if (arrayList != null) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    arrayList.get(i2).onImprintValueChanged(str2, str3);
                                }
                            }
                        }
                    }
                }
            }
        } else if (AnalyticsConstants.UM_DEBUG) {
            MLog.m10364e("Imprint is not valid");
        }
    }

    /* renamed from: a */
    public void m10272a(String str) {
        if (!TextUtils.isEmpty(str)) {
            synchronized (f4629p) {
                try {
                    if (f4628o.containsKey(str)) {
                        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> unregistPreProcessCallback: unregist [" + str + "] success.");
                        f4621f.remove(str);
                    } else {
                        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> unregistPreProcessCallback: can't find [" + str + "], pls regist first.");
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m10277a(OnImprintChangedListener dVar) {
        this.f4630e = dVar;
    }

    /* renamed from: d */
    public void m10264d() {
        if (this.f4632i != null && f4625l != null) {
            File file = new File(f4624k.getFilesDir(), f4619c);
            if (!file.exists()) {
                try {
                    try {
                        file.createNewFile();
                    } catch (IOException e) {
                        UMCrashManager.reportCrash(f4624k, e);
                    }
                } catch (IOException unused) {
                    file.createNewFile();
                }
            }
            f4625l.doFileOperateion(file, f4623j, 1);
        }
    }

    /* renamed from: a */
    public String m10276a(Imprint dVar) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : new TreeMap(dVar.m10071c()).entrySet()) {
            sb.append((String) entry.getKey());
            if (((ImprintValue) entry.getValue()).m10035d()) {
                sb.append(((ImprintValue) entry.getValue()).m10040b());
            }
            sb.append(((ImprintValue) entry.getValue()).m10034e());
            sb.append(((ImprintValue) entry.getValue()).m10031h());
        }
        sb.append(dVar.f4781b);
        return HelperUtils.MD5(sb.toString()).toLowerCase(Locale.US);
    }

    /* renamed from: a */
    public byte[] m10274a(ImprintValue eVar) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(null);
        allocate.putLong(eVar.m10034e());
        byte[] array = allocate.array();
        byte[] bArr = f4620d;
        byte[] bArr2 = new byte[4];
        for (int i = 0; i < 4; i++) {
            bArr2[i] = (byte) (array[i] ^ bArr[i]);
        }
        return bArr2;
    }

    /* renamed from: a */
    public byte[] m10278a() {
        try {
            synchronized (this) {
                if (this.f4632i == null) {
                    return null;
                }
                return new TSerializer().m10532a(this.f4632i);
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f4624k, th);
            return null;
        }
    }

    /* renamed from: b */
    public synchronized Imprint m10269b() {
        return this.f4632i;
    }

    /* renamed from: a */
    private boolean m10270a(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    /* renamed from: a */
    private Imprint m10275a(Imprint dVar, Imprint dVar2, Map<String, String> map) {
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        ArrayList<UMImprintChangeCallback> arrayList;
        if (dVar2 == null) {
            return dVar;
        }
        Map<String, ImprintValue> c = dVar.m10071c();
        for (Map.Entry<String, ImprintValue> entry : dVar2.m10071c().entrySet()) {
            int i = 0;
            if (entry.getValue().m10035d()) {
                String key = entry.getKey();
                String str = entry.getValue().f4799a;
                synchronized (f4629p) {
                    if (!TextUtils.isEmpty(key) && f4628o.containsKey(key) && (uMImprintPreProcessCallback = f4628o.get(key)) != null && uMImprintPreProcessCallback.onPreProcessImprintKey(key, str)) {
                        i = 1;
                    }
                }
                if (i == 0) {
                    c.put(entry.getKey(), entry.getValue());
                    synchronized (f4622g) {
                        if (!TextUtils.isEmpty(key) && f4621f.containsKey(key) && f4621f.get(key) != null) {
                            map.put(key, str);
                        }
                    }
                } else {
                    UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> merge: [" + key + "] should be ignored.");
                }
            } else {
                String key2 = entry.getKey();
                synchronized (f4622g) {
                    if (!TextUtils.isEmpty(key2) && f4621f.containsKey(key2) && (arrayList = f4621f.get(key2)) != null) {
                        while (i < arrayList.size()) {
                            arrayList.get(i).onImprintValueChanged(key2, null);
                            i++;
                        }
                    }
                }
                c.remove(key2);
                this.f4631h.m10260a(key2);
            }
        }
        dVar.m10081a(dVar2.m10067f());
        dVar.m10078a(m10276a(dVar));
        return dVar;
    }

    /* renamed from: a */
    private void m10273a(File file) {
        if (this.f4632i != null) {
            try {
                synchronized (f4618b) {
                    byte[] a = new TSerializer().m10532a(this.f4632i);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(a);
                        fileOutputStream.flush();
                    } finally {
                        HelperUtils.safeClose(fileOutputStream);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
