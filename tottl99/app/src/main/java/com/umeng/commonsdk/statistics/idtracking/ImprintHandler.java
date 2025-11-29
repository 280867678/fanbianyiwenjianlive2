package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.analytics.pro.C6448am;
import com.umeng.analytics.pro.C6468ay;
import com.umeng.analytics.pro.C6477be;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.internal.AbstractC6730d;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback;
import com.umeng.commonsdk.statistics.proto.C6758d;
import com.umeng.commonsdk.statistics.proto.C6765e;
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
    private static final String f25157a = "ImprintHandler";

    /* renamed from: c */
    private static final String f25159c = ".imprint";

    /* renamed from: k */
    private static Context f25164k = null;

    /* renamed from: l */
    private static FileLockUtil f25165l = null;

    /* renamed from: m */
    private static final int f25166m = 0;

    /* renamed from: n */
    private static final int f25167n = 1;

    /* renamed from: e */
    private AbstractC6730d f25170e;

    /* renamed from: h */
    private C6708a f25171h = new C6708a();

    /* renamed from: i */
    private C6758d f25172i = null;

    /* renamed from: b */
    private static Object f25158b = new Object();

    /* renamed from: d */
    private static final byte[] f25160d = "pbl0".getBytes();

    /* renamed from: f */
    private static Map<String, ArrayList<UMImprintChangeCallback>> f25161f = new HashMap();

    /* renamed from: g */
    private static Object f25162g = new Object();

    /* renamed from: j */
    private static ImprintHandler f25163j = null;

    /* renamed from: o */
    private static Map<String, UMImprintPreProcessCallback> f25168o = new HashMap();

    /* renamed from: p */
    private static Object f25169p = new Object();

    /* renamed from: com.umeng.commonsdk.statistics.idtracking.ImprintHandler$a */
    /* loaded from: classes.dex */
    public static class C6708a {

        /* renamed from: a */
        private Map<String, String> f25173a = new HashMap();

        C6708a() {
        }

        C6708a(C6758d c6758d) {
            mo24047a(c6758d);
        }

        /* renamed from: b */
        private synchronized void m29207b(C6758d c6758d) {
            C6765e c6765e;
            if (c6758d != null) {
                if (c6758d.mo24231e()) {
                    Map<String, C6765e> mo24228c = c6758d.mo24228c();
                    for (String str : mo24228c.keySet()) {
                        if (!TextUtils.isEmpty(str) && (c6765e = mo24228c.get(str)) != null) {
                            String mo24252b = c6765e.mo24252b();
                            if (!TextUtils.isEmpty(mo24252b)) {
                                this.f25173a.put(str, mo24252b);
                                if (AnalyticsConstants.UM_DEBUG) {
                                    Log.i(ImprintHandler.f25157a, "imKey is " + str + ", imValue is " + mo24252b);
                                }
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        public synchronized String mo24046a(String str, String str2) {
            if (!TextUtils.isEmpty(str) && this.f25173a.size() > 0) {
                String str3 = this.f25173a.get(str);
                return !TextUtils.isEmpty(str3) ? str3 : str2;
            }
            return str2;
        }

        /* renamed from: a */
        public void mo24047a(C6758d c6758d) {
            if (c6758d == null) {
                return;
            }
            m29207b(c6758d);
        }

        /* renamed from: a */
        public synchronized void mo24048a(String str) {
            Map<String, String> map = this.f25173a;
            if (map != null && map.size() > 0 && !TextUtils.isEmpty(str) && this.f25173a.containsKey(str)) {
                this.f25173a.remove(str);
            }
        }
    }

    private ImprintHandler(Context context) {
        f25164k = context.getApplicationContext();
    }

    /* renamed from: a */
    private C6758d m29189a(C6758d c6758d, C6758d c6758d2, Map<String, String> map) {
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        ArrayList<UMImprintChangeCallback> arrayList;
        if (c6758d2 == null) {
            return c6758d;
        }
        Map<String, C6765e> mo24228c = c6758d.mo24228c();
        for (Map.Entry<String, C6765e> entry : c6758d2.mo24228c().entrySet()) {
            int i = 0;
            if (entry.getValue().mo24256d()) {
                String key = entry.getKey();
                String str = entry.getValue().f25319a;
                synchronized (f25169p) {
                    if (!TextUtils.isEmpty(key) && f25168o.containsKey(key) && (uMImprintPreProcessCallback = f25168o.get(key)) != null && uMImprintPreProcessCallback.onPreProcessImprintKey(key, str)) {
                        i = 1;
                    }
                }
                if (i == 0) {
                    mo24228c.put(entry.getKey(), entry.getValue());
                    synchronized (f25162g) {
                        if (!TextUtils.isEmpty(key) && f25161f.containsKey(key) && f25161f.get(key) != null) {
                            map.put(key, str);
                        }
                    }
                } else {
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> merge: [" + key + "] should be ignored.");
                }
            } else {
                String key2 = entry.getKey();
                synchronized (f25162g) {
                    if (!TextUtils.isEmpty(key2) && f25161f.containsKey(key2) && (arrayList = f25161f.get(key2)) != null) {
                        while (i < arrayList.size()) {
                            arrayList.get(i).onImprintValueChanged(key2, null);
                            i++;
                        }
                    }
                }
                mo24228c.remove(key2);
                this.f25171h.mo24048a(key2);
            }
        }
        c6758d.mo24220a(c6758d2.mo24232f());
        c6758d.mo24221a(mo24034a(c6758d));
        return c6758d;
    }

    /* renamed from: a */
    private void m29190a(File file) {
        if (this.f25172i == null) {
            return;
        }
        try {
            synchronized (f25158b) {
                byte[] mo23648a = new C6477be().mo23648a(this.f25172i);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write(mo23648a);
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
    private static void m29191a(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        synchronized (f25162g) {
            int i = 0;
            if (f25161f.containsKey(str)) {
                ArrayList<UMImprintChangeCallback> arrayList = f25161f.get(str);
                int size = arrayList.size();
                ULog.m29138i("--->>> addCallback: before add: callbacks size is: " + size);
                while (i < size) {
                    if (uMImprintChangeCallback == arrayList.get(i)) {
                        ULog.m29138i("--->>> addCallback: callback has exist, just exit");
                        return;
                    }
                    i++;
                }
                arrayList.add(uMImprintChangeCallback);
                ULog.m29138i("--->>> addCallback: after add: callbacks size is: " + arrayList.size());
            } else {
                ArrayList<UMImprintChangeCallback> arrayList2 = new ArrayList<>();
                int size2 = arrayList2.size();
                ULog.m29138i("--->>> addCallback: before add: callbacks size is: " + size2);
                while (i < size2) {
                    if (uMImprintChangeCallback == arrayList2.get(i)) {
                        ULog.m29138i("--->>> addCallback: callback has exist, just exit");
                        return;
                    }
                    i++;
                }
                arrayList2.add(uMImprintChangeCallback);
                ULog.m29138i("--->>> addCallback: after add: callbacks size is: " + arrayList2.size());
                f25161f.put(str, arrayList2);
            }
        }
    }

    /* renamed from: a */
    private boolean m29192a(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    /* renamed from: b */
    private static void m29193b(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        synchronized (f25162g) {
            try {
                if (f25161f.containsKey(str)) {
                    ArrayList<UMImprintChangeCallback> arrayList = f25161f.get(str);
                    if (arrayList.size() > 0) {
                        int size = arrayList.size();
                        ULog.m29138i("--->>> removeCallback: before remove: callbacks size is: " + size);
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                break;
                            } else if (uMImprintChangeCallback == arrayList.get(i)) {
                                ULog.m29138i("--->>> removeCallback: remove index " + i);
                                arrayList.remove(i);
                                break;
                            } else {
                                i++;
                            }
                        }
                        ULog.m29138i("--->>> removeCallback: after remove: callbacks size is: " + arrayList.size());
                        if (arrayList.size() == 0) {
                            ULog.m29138i("--->>> removeCallback: remove key from map: key = " + str);
                            f25161f.remove(str);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private boolean m29194c(C6758d c6758d) {
        if (!c6758d.mo24235i().equals(mo24034a(c6758d))) {
            return false;
        }
        for (C6765e c6765e : c6758d.mo24228c().values()) {
            String mo24260h = c6765e.mo24260h();
            if (!TextUtils.isEmpty(mo24260h)) {
                byte[] reverseHexString = DataHelper.reverseHexString(mo24260h);
                byte[] mo24038a = mo24038a(c6765e);
                for (int i = 0; i < 4; i++) {
                    if (reverseHexString[i] != mo24038a[i]) {
                        return false;
                    }
                }
                continue;
            }
        }
        return true;
    }

    /* renamed from: d */
    private C6758d m29195d(C6758d c6758d) {
        Map<String, C6765e> mo24228c = c6758d.mo24228c();
        if (mo24228c.containsKey(C6448am.f24043f)) {
            mo24228c.remove(C6448am.f24043f);
            this.f25171h.mo24048a(C6448am.f24043f);
            c6758d.mo24220a(c6758d.mo24232f());
            c6758d.mo24221a(mo24034a(c6758d));
        }
        return c6758d;
    }

    /* renamed from: e */
    private C6758d m29196e(C6758d c6758d) {
        ArrayList<UMImprintChangeCallback> arrayList;
        boolean z;
        ArrayList<UMImprintChangeCallback> arrayList2;
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        Map<String, C6765e> mo24228c = c6758d.mo24228c();
        ArrayList<String> arrayList3 = new ArrayList(mo24228c.size() / 2);
        Iterator<Map.Entry<String, C6765e>> it = mo24228c.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, C6765e> next = it.next();
            if (!next.getValue().mo24256d()) {
                arrayList3.add(next.getKey());
            } else {
                String key = next.getKey();
                String str = next.getValue().f25319a;
                synchronized (f25169p) {
                    z = !TextUtils.isEmpty(key) && f25168o.containsKey(key) && (uMImprintPreProcessCallback = f25168o.get(key)) != null && uMImprintPreProcessCallback.onPreProcessImprintKey(key, str);
                }
                if (z) {
                    arrayList3.add(key);
                }
                synchronized (f25162g) {
                    if (!TextUtils.isEmpty(key) && f25161f.containsKey(key) && (arrayList2 = f25161f.get(key)) != null) {
                        for (int i = 0; i < arrayList2.size(); i++) {
                            arrayList2.get(i).onImprintValueChanged(key, str);
                        }
                    }
                }
            }
        }
        for (String str2 : arrayList3) {
            synchronized (f25162g) {
                if (!TextUtils.isEmpty(str2) && f25161f.containsKey(str2) && (arrayList = f25161f.get(str2)) != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        arrayList.get(i2).onImprintValueChanged(str2, null);
                    }
                }
            }
            mo24228c.remove(str2);
        }
        return c6758d;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m29197e() {
        FileInputStream fileInputStream;
        Throwable th;
        File file = new File(f25164k.getFilesDir(), f25159c);
        synchronized (f25158b) {
            if (!file.exists()) {
                return;
            }
            byte[] bArr = null;
            try {
                fileInputStream = f25164k.openFileInput(f25159c);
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
                    C6758d c6758d = new C6758d();
                    new C6468ay().mo23629a(c6758d, bArr);
                    this.f25172i = c6758d;
                    this.f25171h.mo24047a(c6758d);
                    this.f25172i = m29195d(this.f25172i);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    public static synchronized ImprintHandler getImprintService(Context context) {
        ImprintHandler imprintHandler;
        synchronized (ImprintHandler.class) {
            if (f25163j == null) {
                f25163j = new ImprintHandler(context);
                FileLockUtil fileLockUtil = new FileLockUtil();
                f25165l = fileLockUtil;
                if (fileLockUtil != null) {
                    f25165l.doFileOperateion(new File(f25164k.getFilesDir(), f25159c), f25163j, 0);
                }
            }
            imprintHandler = f25163j;
        }
        return imprintHandler;
    }

    /* renamed from: a */
    public String mo24034a(C6758d c6758d) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : new TreeMap(c6758d.mo24228c()).entrySet()) {
            sb.append((String) entry.getKey());
            if (((C6765e) entry.getValue()).mo24256d()) {
                sb.append(((C6765e) entry.getValue()).mo24252b());
            }
        }
        sb.append(c6758d.f25301b);
        return HelperUtils.MD5(sb.toString()).toLowerCase(Locale.US);
    }

    /* renamed from: a */
    public void mo24035a(AbstractC6730d abstractC6730d) {
        this.f25170e = abstractC6730d;
    }

    /* renamed from: a */
    public void mo24036a(String str) {
        if (!TextUtils.isEmpty(str)) {
            synchronized (f25169p) {
                try {
                    if (f25168o.containsKey(str)) {
                        UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> unregistPreProcessCallback: unregist [" + str + "] success.");
                        f25161f.remove(str);
                    } else {
                        UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> unregistPreProcessCallback: can't find [" + str + "], pls regist first.");
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public byte[] mo24037a() {
        try {
            synchronized (this) {
                C6758d c6758d = this.f25172i;
                if (c6758d == null) {
                    return null;
                }
                if (c6758d.mo24225b() <= 0) {
                    return null;
                }
                return new C6477be().mo23648a(this.f25172i);
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f25164k, th);
            return null;
        }
    }

    /* renamed from: a */
    public byte[] mo24038a(C6765e c6765e) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(null);
        allocate.putLong(c6765e.mo24257e());
        byte[] array = allocate.array();
        byte[] bArr = f25160d;
        byte[] bArr2 = new byte[4];
        for (int i = 0; i < 4; i++) {
            bArr2[i] = (byte) (array[i] ^ bArr[i]);
        }
        return bArr2;
    }

    /* renamed from: b */
    public synchronized C6758d mo24039b() {
        return this.f25172i;
    }

    /* renamed from: b */
    public void mo24040b(C6758d c6758d) {
        boolean z;
        if (c6758d == null) {
            if (!AnalyticsConstants.UM_DEBUG) {
                return;
            }
            UMRTLog.m28907d(UMRTLog.RTLOG_TAG, "Imprint is null");
        } else if (!m29194c(c6758d)) {
            if (!AnalyticsConstants.UM_DEBUG) {
                return;
            }
            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "Imprint is not valid");
        } else {
            boolean z2 = AnalyticsConstants.UM_DEBUG;
            HashMap hashMap = new HashMap();
            synchronized (this) {
                C6758d c6758d2 = this.f25172i;
                C6758d m29195d = m29195d(c6758d);
                String str = null;
                String mo24235i = c6758d2 == null ? null : c6758d2.mo24235i();
                C6758d m29196e = c6758d2 == null ? m29196e(m29195d) : m29189a(c6758d2, m29195d, hashMap);
                this.f25172i = m29196e;
                if (m29196e != null) {
                    str = m29196e.mo24235i();
                }
                z = !m29192a(mo24235i, str);
            }
            C6758d c6758d3 = this.f25172i;
            if (c6758d3 != null && z) {
                this.f25171h.mo24047a(c6758d3);
                AbstractC6730d abstractC6730d = this.f25170e;
                if (abstractC6730d != null) {
                    abstractC6730d.onImprintChanged(this.f25171h);
                }
            }
            if (hashMap.size() <= 0) {
                return;
            }
            synchronized (f25162g) {
                for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key) && f25161f.containsKey(key)) {
                        ULog.m29138i("--->>> target imprint key is: " + key + "; value is: " + value);
                        ArrayList<UMImprintChangeCallback> arrayList = f25161f.get(key);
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
    public C6708a mo24041c() {
        return this.f25171h;
    }

    /* renamed from: d */
    public void mo24042d() {
        if (this.f25172i == null || f25165l == null) {
            return;
        }
        File file = new File(f25164k.getFilesDir(), f25159c);
        if (!file.exists()) {
            try {
                try {
                    file.createNewFile();
                } catch (IOException e) {
                    UMCrashManager.reportCrash(f25164k, e);
                }
            } catch (IOException unused) {
                file.createNewFile();
            }
        }
        f25165l.doFileOperateion(file, f25163j, 1);
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(File file, int i) {
        if (i == 0) {
            f25163j.m29197e();
        } else if (i == 1) {
            f25163j.m29190a(file);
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
        m29191a(str, uMImprintChangeCallback);
    }

    public void registPreProcessCallback(String str, UMImprintPreProcessCallback uMImprintPreProcessCallback) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str) || uMImprintPreProcessCallback == null) {
            return;
        }
        synchronized (f25169p) {
            try {
                if (!f25168o.containsKey(str)) {
                    f25168o.put(str, uMImprintPreProcessCallback);
                    str2 = UMRTLog.RTLOG_TAG;
                    str3 = "--->>> registPreProcessCallback: key : " + str + " regist success.";
                } else {
                    str2 = UMRTLog.RTLOG_TAG;
                    str3 = "--->>> key : " + str + " PreProcesser has registed!";
                }
                UMRTLog.m28909i(str2, str3);
            }
        }
    }

    public void unregistImprintCallback(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        m29193b(str, uMImprintChangeCallback);
    }
}
