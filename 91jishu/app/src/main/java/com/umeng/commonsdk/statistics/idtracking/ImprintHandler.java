package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.analytics.pro.C6475am;
import com.umeng.analytics.pro.C6495ay;
import com.umeng.analytics.pro.C6504be;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.internal.AbstractC6757d;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback;
import com.umeng.commonsdk.statistics.proto.C6785d;
import com.umeng.commonsdk.statistics.proto.C6792e;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import java.io.File;
import java.io.FileInputStream;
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
    private static final String f28006a = "ImprintHandler";

    /* renamed from: c */
    private static final String f28008c = ".imprint";

    /* renamed from: k */
    private static Context f28013k = null;

    /* renamed from: l */
    private static FileLockUtil f28014l = null;

    /* renamed from: m */
    private static final int f28015m = 0;

    /* renamed from: n */
    private static final int f28016n = 1;

    /* renamed from: e */
    private AbstractC6757d f28019e;

    /* renamed from: h */
    private C6735a f28020h = new C6735a();

    /* renamed from: i */
    private C6785d f28021i = null;

    /* renamed from: b */
    private static Object f28007b = new Object();

    /* renamed from: d */
    private static final byte[] f28009d = "pbl0".getBytes();

    /* renamed from: f */
    private static Map<String, ArrayList<UMImprintChangeCallback>> f28010f = new HashMap();

    /* renamed from: g */
    private static Object f28011g = new Object();

    /* renamed from: j */
    private static ImprintHandler f28012j = null;

    /* renamed from: o */
    private static Map<String, UMImprintPreProcessCallback> f28017o = new HashMap();

    /* renamed from: p */
    private static Object f28018p = new Object();

    /* renamed from: com.umeng.commonsdk.statistics.idtracking.ImprintHandler$a */
    /* loaded from: classes.dex */
    public static class C6735a {

        /* renamed from: a */
        private Map<String, String> f28022a = new HashMap();

        C6735a() {
        }

        C6735a(C6785d c6785d) {
            m3059a(c6785d);
        }

        /* renamed from: b */
        private synchronized void m3056b(C6785d c6785d) {
            C6792e c6792e;
            if (c6785d != null) {
                if (c6785d.m2873e()) {
                    Map<String, C6792e> m2876c = c6785d.m2876c();
                    for (String str : m2876c.keySet()) {
                        if (!TextUtils.isEmpty(str) && (c6792e = m2876c.get(str)) != null) {
                            String m2845b = c6792e.m2845b();
                            if (!TextUtils.isEmpty(m2845b)) {
                                this.f28022a.put(str, m2845b);
                                if (AnalyticsConstants.UM_DEBUG) {
                                    Log.i(ImprintHandler.f28006a, "imKey is " + str + ", imValue is " + m2845b);
                                }
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        public synchronized String m3057a(String str, String str2) {
            if (!TextUtils.isEmpty(str) && this.f28022a.size() > 0) {
                String str3 = this.f28022a.get(str);
                return !TextUtils.isEmpty(str3) ? str3 : str2;
            }
            return str2;
        }

        /* renamed from: a */
        public void m3059a(C6785d c6785d) {
            if (c6785d == null) {
                return;
            }
            m3056b(c6785d);
        }

        /* renamed from: a */
        public synchronized void m3058a(String str) {
            Map<String, String> map = this.f28022a;
            if (map != null && map.size() > 0 && !TextUtils.isEmpty(str) && this.f28022a.containsKey(str)) {
                this.f28022a.remove(str);
            }
        }
    }

    private ImprintHandler(Context context) {
        f28013k = context.getApplicationContext();
    }

    /* renamed from: a */
    private C6785d m3074a(C6785d c6785d, C6785d c6785d2, Map<String, String> map) {
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        ArrayList<UMImprintChangeCallback> arrayList;
        if (c6785d2 == null) {
            return c6785d;
        }
        Map<String, C6792e> m2876c = c6785d.m2876c();
        for (Map.Entry<String, C6792e> entry : c6785d2.m2876c().entrySet()) {
            int i = 0;
            if (entry.getValue().m2840d()) {
                String key = entry.getKey();
                String str = entry.getValue().f28168a;
                synchronized (f28018p) {
                    if (!TextUtils.isEmpty(key) && f28017o.containsKey(key) && (uMImprintPreProcessCallback = f28017o.get(key)) != null && uMImprintPreProcessCallback.onPreProcessImprintKey(key, str)) {
                        i = 1;
                    }
                }
                if (i == 0) {
                    m2876c.put(entry.getKey(), entry.getValue());
                    synchronized (f28011g) {
                        if (!TextUtils.isEmpty(key) && f28010f.containsKey(key) && f28010f.get(key) != null) {
                            map.put(key, str);
                        }
                    }
                } else {
                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> merge: [" + key + "] should be ignored.");
                }
            } else {
                String key2 = entry.getKey();
                synchronized (f28011g) {
                    if (!TextUtils.isEmpty(key2) && f28010f.containsKey(key2) && (arrayList = f28010f.get(key2)) != null) {
                        while (i < arrayList.size()) {
                            arrayList.get(i).onImprintValueChanged(key2, null);
                            i++;
                        }
                    }
                }
                m2876c.remove(key2);
                this.f28020h.m3058a(key2);
            }
        }
        c6785d.m2886a(c6785d2.m2872f());
        c6785d.m2883a(m3075a(c6785d));
        return c6785d;
    }

    /* renamed from: a */
    private void m3072a(File file) {
        if (this.f28021i == null) {
            return;
        }
        try {
            synchronized (f28007b) {
                byte[] m3833a = new C6504be().m3833a(this.f28021i);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write(m3833a);
                    fileOutputStream.flush();
                } finally {
                    HelperUtils.safeClose(fileOutputStream);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    private static void m3070a(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        synchronized (f28011g) {
            int i = 0;
            if (f28010f.containsKey(str)) {
                ArrayList<UMImprintChangeCallback> arrayList = f28010f.get(str);
                int size = arrayList.size();
                ULog.m3128i("--->>> addCallback: before add: callbacks size is: " + size);
                while (i < size) {
                    if (uMImprintChangeCallback == arrayList.get(i)) {
                        ULog.m3128i("--->>> addCallback: callback has exist, just exit");
                        return;
                    }
                    i++;
                }
                arrayList.add(uMImprintChangeCallback);
                ULog.m3128i("--->>> addCallback: after add: callbacks size is: " + arrayList.size());
            } else {
                ArrayList<UMImprintChangeCallback> arrayList2 = new ArrayList<>();
                int size2 = arrayList2.size();
                ULog.m3128i("--->>> addCallback: before add: callbacks size is: " + size2);
                while (i < size2) {
                    if (uMImprintChangeCallback == arrayList2.get(i)) {
                        ULog.m3128i("--->>> addCallback: callback has exist, just exit");
                        return;
                    }
                    i++;
                }
                arrayList2.add(uMImprintChangeCallback);
                ULog.m3128i("--->>> addCallback: after add: callbacks size is: " + arrayList2.size());
                f28010f.put(str, arrayList2);
            }
        }
    }

    /* renamed from: a */
    private boolean m3069a(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    /* renamed from: b */
    private static void m3066b(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        synchronized (f28011g) {
            try {
                if (f28010f.containsKey(str)) {
                    ArrayList<UMImprintChangeCallback> arrayList = f28010f.get(str);
                    if (arrayList.size() > 0) {
                        int size = arrayList.size();
                        ULog.m3128i("--->>> removeCallback: before remove: callbacks size is: " + size);
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                break;
                            } else if (uMImprintChangeCallback == arrayList.get(i)) {
                                ULog.m3128i("--->>> removeCallback: remove index " + i);
                                arrayList.remove(i);
                                break;
                            } else {
                                i++;
                            }
                        }
                        ULog.m3128i("--->>> removeCallback: after remove: callbacks size is: " + arrayList.size());
                        if (arrayList.size() == 0) {
                            ULog.m3128i("--->>> removeCallback: remove key from map: key = " + str);
                            f28010f.remove(str);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private boolean m3064c(C6785d c6785d) {
        if (!c6785d.m2869i().equals(m3075a(c6785d))) {
            return false;
        }
        for (C6792e c6792e : c6785d.m2876c().values()) {
            String m2836h = c6792e.m2836h();
            if (!TextUtils.isEmpty(m2836h)) {
                byte[] reverseHexString = DataHelper.reverseHexString(m2836h);
                byte[] m3073a = m3073a(c6792e);
                for (int i = 0; i < 4; i++) {
                    if (reverseHexString[i] != m3073a[i]) {
                        return false;
                    }
                }
                continue;
            }
        }
        return true;
    }

    /* renamed from: d */
    private C6785d m3062d(C6785d c6785d) {
        Map<String, C6792e> m2876c = c6785d.m2876c();
        if (m2876c.containsKey(C6475am.f26204f)) {
            m2876c.remove(C6475am.f26204f);
            this.f28020h.m3058a(C6475am.f26204f);
            c6785d.m2886a(c6785d.m2872f());
            c6785d.m2883a(m3075a(c6785d));
        }
        return c6785d;
    }

    /* renamed from: e */
    private C6785d m3060e(C6785d c6785d) {
        ArrayList<UMImprintChangeCallback> arrayList;
        boolean z;
        ArrayList<UMImprintChangeCallback> arrayList2;
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        Map<String, C6792e> m2876c = c6785d.m2876c();
        ArrayList<String> arrayList3 = new ArrayList(m2876c.size() / 2);
        Iterator<Map.Entry<String, C6792e>> it = m2876c.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, C6792e> next = it.next();
            if (!next.getValue().m2840d()) {
                arrayList3.add(next.getKey());
            } else {
                String key = next.getKey();
                String str = next.getValue().f28168a;
                synchronized (f28018p) {
                    z = !TextUtils.isEmpty(key) && f28017o.containsKey(key) && (uMImprintPreProcessCallback = f28017o.get(key)) != null && uMImprintPreProcessCallback.onPreProcessImprintKey(key, str);
                }
                if (z) {
                    arrayList3.add(key);
                }
                synchronized (f28011g) {
                    if (!TextUtils.isEmpty(key) && f28010f.containsKey(key) && (arrayList2 = f28010f.get(key)) != null) {
                        for (int i = 0; i < arrayList2.size(); i++) {
                            arrayList2.get(i).onImprintValueChanged(key, str);
                        }
                    }
                }
            }
        }
        for (String str2 : arrayList3) {
            synchronized (f28011g) {
                if (!TextUtils.isEmpty(str2) && f28010f.containsKey(str2) && (arrayList = f28010f.get(str2)) != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        arrayList.get(i2).onImprintValueChanged(str2, null);
                    }
                }
            }
            m2876c.remove(str2);
        }
        return c6785d;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m3061e() {
        FileInputStream fileInputStream;
        Throwable th;
        File file = new File(f28013k.getFilesDir(), f28008c);
        synchronized (f28007b) {
            if (!file.exists()) {
                return;
            }
            byte[] bArr = null;
            try {
                fileInputStream = f28013k.openFileInput(f28008c);
                try {
                    try {
                        bArr = HelperUtils.readStreamToByteArray(fileInputStream);
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        HelperUtils.safeClose(fileInputStream);
                        if (bArr != null) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    HelperUtils.safeClose(fileInputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileInputStream = null;
            } catch (Throwable th3) {
                fileInputStream = null;
                th = th3;
                HelperUtils.safeClose(fileInputStream);
                throw th;
            }
            HelperUtils.safeClose(fileInputStream);
            if (bArr != null) {
                try {
                    C6785d c6785d = new C6785d();
                    new C6495ay().m3851a(c6785d, bArr);
                    this.f28021i = c6785d;
                    this.f28020h.m3059a(c6785d);
                    this.f28021i = m3062d(this.f28021i);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    public static synchronized ImprintHandler getImprintService(Context context) {
        ImprintHandler imprintHandler;
        synchronized (ImprintHandler.class) {
            if (f28012j == null) {
                f28012j = new ImprintHandler(context);
                FileLockUtil fileLockUtil = new FileLockUtil();
                f28014l = fileLockUtil;
                if (fileLockUtil != null) {
                    f28014l.doFileOperateion(new File(f28013k.getFilesDir(), f28008c), f28012j, 0);
                }
            }
            imprintHandler = f28012j;
        }
        return imprintHandler;
    }

    /* renamed from: a */
    public String m3075a(C6785d c6785d) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : new TreeMap(c6785d.m2876c()).entrySet()) {
            sb.append((String) entry.getKey());
            if (((C6792e) entry.getValue()).m2840d()) {
                sb.append(((C6792e) entry.getValue()).m2845b());
            }
        }
        sb.append(c6785d.f28150b);
        return HelperUtils.MD5(sb.toString()).toLowerCase(Locale.US);
    }

    /* renamed from: a */
    public void m3076a(AbstractC6757d abstractC6757d) {
        this.f28019e = abstractC6757d;
    }

    /* renamed from: a */
    public void m3071a(String str) {
        if (!TextUtils.isEmpty(str)) {
            synchronized (f28018p) {
                try {
                    if (f28017o.containsKey(str)) {
                        UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> unregistPreProcessCallback: unregist [" + str + "] success.");
                        f28010f.remove(str);
                    } else {
                        UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> unregistPreProcessCallback: can't find [" + str + "], pls regist first.");
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public byte[] m3077a() {
        try {
            synchronized (this) {
                C6785d c6785d = this.f28021i;
                if (c6785d == null) {
                    return null;
                }
                if (c6785d.m2879b() <= 0) {
                    return null;
                }
                return new C6504be().m3833a(this.f28021i);
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f28013k, th);
            return null;
        }
    }

    /* renamed from: a */
    public byte[] m3073a(C6792e c6792e) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(null);
        allocate.putLong(c6792e.m2839e());
        byte[] array = allocate.array();
        byte[] bArr = f28009d;
        byte[] bArr2 = new byte[4];
        for (int i = 0; i < 4; i++) {
            bArr2[i] = (byte) (array[i] ^ bArr[i]);
        }
        return bArr2;
    }

    /* renamed from: b */
    public synchronized C6785d m3068b() {
        return this.f28021i;
    }

    /* renamed from: b */
    public void m3067b(C6785d c6785d) {
        boolean z;
        if (c6785d == null) {
            if (!AnalyticsConstants.UM_DEBUG) {
                return;
            }
            UMRTLog.m3360d(UMRTLog.RTLOG_TAG, "Imprint is null");
        } else if (!m3064c(c6785d)) {
            if (!AnalyticsConstants.UM_DEBUG) {
                return;
            }
            UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "Imprint is not valid");
        } else {
            boolean z2 = AnalyticsConstants.UM_DEBUG;
            HashMap hashMap = new HashMap();
            synchronized (this) {
                C6785d c6785d2 = this.f28021i;
                C6785d m3062d = m3062d(c6785d);
                String str = null;
                String m2869i = c6785d2 == null ? null : c6785d2.m2869i();
                C6785d m3060e = c6785d2 == null ? m3060e(m3062d) : m3074a(c6785d2, m3062d, hashMap);
                this.f28021i = m3060e;
                if (m3060e != null) {
                    str = m3060e.m2869i();
                }
                z = !m3069a(m2869i, str);
            }
            C6785d c6785d3 = this.f28021i;
            if (c6785d3 != null && z) {
                this.f28020h.m3059a(c6785d3);
                AbstractC6757d abstractC6757d = this.f28019e;
                if (abstractC6757d != null) {
                    abstractC6757d.onImprintChanged(this.f28020h);
                }
            }
            if (hashMap.size() <= 0) {
                return;
            }
            synchronized (f28011g) {
                for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key) && f28010f.containsKey(key)) {
                        ULog.m3128i("--->>> target imprint key is: " + key + "; value is: " + value);
                        ArrayList<UMImprintChangeCallback> arrayList = f28010f.get(key);
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                arrayList.get(i).onImprintValueChanged(key, value);
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public C6735a m3065c() {
        return this.f28020h;
    }

    /* renamed from: d */
    public void m3063d() {
        if (this.f28021i == null || f28014l == null) {
            return;
        }
        File file = new File(f28013k.getFilesDir(), f28008c);
        if (!file.exists()) {
            try {
                try {
                    file.createNewFile();
                } catch (IOException e) {
                    UMCrashManager.reportCrash(f28013k, e);
                }
            } catch (IOException unused) {
                file.createNewFile();
            }
        }
        f28014l.doFileOperateion(file, f28012j, 1);
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(File file, int i) {
        if (i == 0) {
            f28012j.m3061e();
        } else if (i == 1) {
            f28012j.m3072a(file);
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
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        m3070a(str, uMImprintChangeCallback);
    }

    public void registPreProcessCallback(String str, UMImprintPreProcessCallback uMImprintPreProcessCallback) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str) || uMImprintPreProcessCallback == null) {
            return;
        }
        synchronized (f28018p) {
            try {
                if (!f28017o.containsKey(str)) {
                    f28017o.put(str, uMImprintPreProcessCallback);
                    str2 = UMRTLog.RTLOG_TAG;
                    str3 = "--->>> registPreProcessCallback: key : " + str + " regist success.";
                } else {
                    str2 = UMRTLog.RTLOG_TAG;
                    str3 = "--->>> key : " + str + " PreProcesser has registed!";
                }
                UMRTLog.m3358i(str2, str3);
            }
        }
    }

    public void unregistImprintCallback(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        m3066b(str, uMImprintChangeCallback);
    }
}
