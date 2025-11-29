package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.analytics.pro.C6817am;
import com.umeng.analytics.pro.C6837ay;
import com.umeng.analytics.pro.C6846be;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.internal.AbstractC7099d;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback;
import com.umeng.commonsdk.statistics.proto.C7127d;
import com.umeng.commonsdk.statistics.proto.C7134e;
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

/* loaded from: classes2.dex */
public class ImprintHandler implements FileLockCallback {

    /* renamed from: a */
    private static final String f28764a = "ImprintHandler";

    /* renamed from: c */
    private static final String f28766c = ".imprint";

    /* renamed from: k */
    private static Context f28771k = null;

    /* renamed from: l */
    private static FileLockUtil f28772l = null;

    /* renamed from: m */
    private static final int f28773m = 0;

    /* renamed from: n */
    private static final int f28774n = 1;

    /* renamed from: e */
    private AbstractC7099d f28777e;

    /* renamed from: h */
    private C7077a f28778h = new C7077a();

    /* renamed from: i */
    private C7127d f28779i = null;

    /* renamed from: b */
    private static Object f28765b = new Object();

    /* renamed from: d */
    private static final byte[] f28767d = "pbl0".getBytes();

    /* renamed from: f */
    private static Map<String, ArrayList<UMImprintChangeCallback>> f28768f = new HashMap();

    /* renamed from: g */
    private static Object f28769g = new Object();

    /* renamed from: j */
    private static ImprintHandler f28770j = null;

    /* renamed from: o */
    private static Map<String, UMImprintPreProcessCallback> f28775o = new HashMap();

    /* renamed from: p */
    private static Object f28776p = new Object();

    /* renamed from: com.umeng.commonsdk.statistics.idtracking.ImprintHandler$a */
    /* loaded from: classes2.dex */
    public static class C7077a {

        /* renamed from: a */
        private Map<String, String> f28780a = new HashMap();

        C7077a() {
        }

        C7077a(C7127d c7127d) {
            m3188a(c7127d);
        }

        /* renamed from: b */
        private synchronized void m3185b(C7127d c7127d) {
            C7134e c7134e;
            if (c7127d != null) {
                if (c7127d.m3002e()) {
                    Map<String, C7134e> m3005c = c7127d.m3005c();
                    for (String str : m3005c.keySet()) {
                        if (!TextUtils.isEmpty(str) && (c7134e = m3005c.get(str)) != null) {
                            String m2974b = c7134e.m2974b();
                            if (!TextUtils.isEmpty(m2974b)) {
                                this.f28780a.put(str, m2974b);
                                if (AnalyticsConstants.UM_DEBUG) {
                                    Log.i(ImprintHandler.f28764a, "imKey is " + str + ", imValue is " + m2974b);
                                }
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        public synchronized String m3186a(String str, String str2) {
            if (!TextUtils.isEmpty(str) && this.f28780a.size() > 0) {
                String str3 = this.f28780a.get(str);
                return !TextUtils.isEmpty(str3) ? str3 : str2;
            }
            return str2;
        }

        /* renamed from: a */
        public void m3188a(C7127d c7127d) {
            if (c7127d == null) {
                return;
            }
            m3185b(c7127d);
        }

        /* renamed from: a */
        public synchronized void m3187a(String str) {
            Map<String, String> map = this.f28780a;
            if (map != null && map.size() > 0 && !TextUtils.isEmpty(str) && this.f28780a.containsKey(str)) {
                this.f28780a.remove(str);
            }
        }
    }

    private ImprintHandler(Context context) {
        f28771k = context.getApplicationContext();
    }

    /* renamed from: a */
    private C7127d m3203a(C7127d c7127d, C7127d c7127d2, Map<String, String> map) {
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        ArrayList<UMImprintChangeCallback> arrayList;
        if (c7127d2 == null) {
            return c7127d;
        }
        Map<String, C7134e> m3005c = c7127d.m3005c();
        for (Map.Entry<String, C7134e> entry : c7127d2.m3005c().entrySet()) {
            int i = 0;
            if (entry.getValue().m2969d()) {
                String key = entry.getKey();
                String str = entry.getValue().f28926a;
                synchronized (f28776p) {
                    if (!TextUtils.isEmpty(key) && f28775o.containsKey(key) && (uMImprintPreProcessCallback = f28775o.get(key)) != null && uMImprintPreProcessCallback.onPreProcessImprintKey(key, str)) {
                        i = 1;
                    }
                }
                if (i == 0) {
                    m3005c.put(entry.getKey(), entry.getValue());
                    synchronized (f28769g) {
                        if (!TextUtils.isEmpty(key) && f28768f.containsKey(key) && f28768f.get(key) != null) {
                            map.put(key, str);
                        }
                    }
                } else {
                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> merge: [" + key + "] should be ignored.");
                }
            } else {
                String key2 = entry.getKey();
                synchronized (f28769g) {
                    if (!TextUtils.isEmpty(key2) && f28768f.containsKey(key2) && (arrayList = f28768f.get(key2)) != null) {
                        while (i < arrayList.size()) {
                            arrayList.get(i).onImprintValueChanged(key2, null);
                            i++;
                        }
                    }
                }
                m3005c.remove(key2);
                this.f28778h.m3187a(key2);
            }
        }
        c7127d.m3015a(c7127d2.m3001f());
        c7127d.m3012a(m3204a(c7127d));
        return c7127d;
    }

    /* renamed from: a */
    private void m3201a(File file) {
        if (this.f28779i == null) {
            return;
        }
        try {
            synchronized (f28765b) {
                byte[] m3962a = new C6846be().m3962a(this.f28779i);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write(m3962a);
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
    private static void m3199a(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        synchronized (f28769g) {
            int i = 0;
            if (f28768f.containsKey(str)) {
                ArrayList<UMImprintChangeCallback> arrayList = f28768f.get(str);
                int size = arrayList.size();
                ULog.m3257i("--->>> addCallback: before add: callbacks size is: " + size);
                while (i < size) {
                    if (uMImprintChangeCallback == arrayList.get(i)) {
                        ULog.m3257i("--->>> addCallback: callback has exist, just exit");
                        return;
                    }
                    i++;
                }
                arrayList.add(uMImprintChangeCallback);
                ULog.m3257i("--->>> addCallback: after add: callbacks size is: " + arrayList.size());
            } else {
                ArrayList<UMImprintChangeCallback> arrayList2 = new ArrayList<>();
                int size2 = arrayList2.size();
                ULog.m3257i("--->>> addCallback: before add: callbacks size is: " + size2);
                while (i < size2) {
                    if (uMImprintChangeCallback == arrayList2.get(i)) {
                        ULog.m3257i("--->>> addCallback: callback has exist, just exit");
                        return;
                    }
                    i++;
                }
                arrayList2.add(uMImprintChangeCallback);
                ULog.m3257i("--->>> addCallback: after add: callbacks size is: " + arrayList2.size());
                f28768f.put(str, arrayList2);
            }
        }
    }

    /* renamed from: a */
    private boolean m3198a(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    /* renamed from: b */
    private static void m3195b(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        synchronized (f28769g) {
            try {
                if (f28768f.containsKey(str)) {
                    ArrayList<UMImprintChangeCallback> arrayList = f28768f.get(str);
                    if (arrayList.size() > 0) {
                        int size = arrayList.size();
                        ULog.m3257i("--->>> removeCallback: before remove: callbacks size is: " + size);
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                break;
                            } else if (uMImprintChangeCallback == arrayList.get(i)) {
                                ULog.m3257i("--->>> removeCallback: remove index " + i);
                                arrayList.remove(i);
                                break;
                            } else {
                                i++;
                            }
                        }
                        ULog.m3257i("--->>> removeCallback: after remove: callbacks size is: " + arrayList.size());
                        if (arrayList.size() == 0) {
                            ULog.m3257i("--->>> removeCallback: remove key from map: key = " + str);
                            f28768f.remove(str);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private boolean m3193c(C7127d c7127d) {
        if (!c7127d.m2998i().equals(m3204a(c7127d))) {
            return false;
        }
        for (C7134e c7134e : c7127d.m3005c().values()) {
            String m2965h = c7134e.m2965h();
            if (!TextUtils.isEmpty(m2965h)) {
                byte[] reverseHexString = DataHelper.reverseHexString(m2965h);
                byte[] m3202a = m3202a(c7134e);
                for (int i = 0; i < 4; i++) {
                    if (reverseHexString[i] != m3202a[i]) {
                        return false;
                    }
                }
                continue;
            }
        }
        return true;
    }

    /* renamed from: d */
    private C7127d m3191d(C7127d c7127d) {
        Map<String, C7134e> m3005c = c7127d.m3005c();
        if (m3005c.containsKey(C6817am.f26962f)) {
            m3005c.remove(C6817am.f26962f);
            this.f28778h.m3187a(C6817am.f26962f);
            c7127d.m3015a(c7127d.m3001f());
            c7127d.m3012a(m3204a(c7127d));
        }
        return c7127d;
    }

    /* renamed from: e */
    private C7127d m3189e(C7127d c7127d) {
        ArrayList<UMImprintChangeCallback> arrayList;
        boolean z;
        ArrayList<UMImprintChangeCallback> arrayList2;
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        Map<String, C7134e> m3005c = c7127d.m3005c();
        ArrayList<String> arrayList3 = new ArrayList(m3005c.size() / 2);
        Iterator<Map.Entry<String, C7134e>> it = m3005c.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, C7134e> next = it.next();
            if (!next.getValue().m2969d()) {
                arrayList3.add(next.getKey());
            } else {
                String key = next.getKey();
                String str = next.getValue().f28926a;
                synchronized (f28776p) {
                    z = !TextUtils.isEmpty(key) && f28775o.containsKey(key) && (uMImprintPreProcessCallback = f28775o.get(key)) != null && uMImprintPreProcessCallback.onPreProcessImprintKey(key, str);
                }
                if (z) {
                    arrayList3.add(key);
                }
                synchronized (f28769g) {
                    if (!TextUtils.isEmpty(key) && f28768f.containsKey(key) && (arrayList2 = f28768f.get(key)) != null) {
                        for (int i = 0; i < arrayList2.size(); i++) {
                            arrayList2.get(i).onImprintValueChanged(key, str);
                        }
                    }
                }
            }
        }
        for (String str2 : arrayList3) {
            synchronized (f28769g) {
                if (!TextUtils.isEmpty(str2) && f28768f.containsKey(str2) && (arrayList = f28768f.get(str2)) != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        arrayList.get(i2).onImprintValueChanged(str2, null);
                    }
                }
            }
            m3005c.remove(str2);
        }
        return c7127d;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m3190e() {
        FileInputStream fileInputStream;
        Throwable th;
        File file = new File(f28771k.getFilesDir(), f28766c);
        synchronized (f28765b) {
            if (!file.exists()) {
                return;
            }
            byte[] bArr = null;
            try {
                fileInputStream = f28771k.openFileInput(f28766c);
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
                    C7127d c7127d = new C7127d();
                    new C6837ay().m3980a(c7127d, bArr);
                    this.f28779i = c7127d;
                    this.f28778h.m3188a(c7127d);
                    this.f28779i = m3191d(this.f28779i);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    public static synchronized ImprintHandler getImprintService(Context context) {
        ImprintHandler imprintHandler;
        synchronized (ImprintHandler.class) {
            if (f28770j == null) {
                f28770j = new ImprintHandler(context);
                FileLockUtil fileLockUtil = new FileLockUtil();
                f28772l = fileLockUtil;
                if (fileLockUtil != null) {
                    f28772l.doFileOperateion(new File(f28771k.getFilesDir(), f28766c), f28770j, 0);
                }
            }
            imprintHandler = f28770j;
        }
        return imprintHandler;
    }

    /* renamed from: a */
    public String m3204a(C7127d c7127d) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : new TreeMap(c7127d.m3005c()).entrySet()) {
            sb.append((String) entry.getKey());
            if (((C7134e) entry.getValue()).m2969d()) {
                sb.append(((C7134e) entry.getValue()).m2974b());
            }
        }
        sb.append(c7127d.f28908b);
        return HelperUtils.MD5(sb.toString()).toLowerCase(Locale.US);
    }

    /* renamed from: a */
    public void m3205a(AbstractC7099d abstractC7099d) {
        this.f28777e = abstractC7099d;
    }

    /* renamed from: a */
    public void m3200a(String str) {
        if (!TextUtils.isEmpty(str)) {
            synchronized (f28776p) {
                try {
                    if (f28775o.containsKey(str)) {
                        UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> unregistPreProcessCallback: unregist [" + str + "] success.");
                        f28768f.remove(str);
                    } else {
                        UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> unregistPreProcessCallback: can't find [" + str + "], pls regist first.");
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public byte[] m3206a() {
        try {
            synchronized (this) {
                C7127d c7127d = this.f28779i;
                if (c7127d == null) {
                    return null;
                }
                if (c7127d.m3008b() <= 0) {
                    return null;
                }
                return new C6846be().m3962a(this.f28779i);
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f28771k, th);
            return null;
        }
    }

    /* renamed from: a */
    public byte[] m3202a(C7134e c7134e) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(null);
        allocate.putLong(c7134e.m2968e());
        byte[] array = allocate.array();
        byte[] bArr = f28767d;
        byte[] bArr2 = new byte[4];
        for (int i = 0; i < 4; i++) {
            bArr2[i] = (byte) (array[i] ^ bArr[i]);
        }
        return bArr2;
    }

    /* renamed from: b */
    public synchronized C7127d m3197b() {
        return this.f28779i;
    }

    /* renamed from: b */
    public void m3196b(C7127d c7127d) {
        boolean z;
        if (c7127d == null) {
            if (!AnalyticsConstants.UM_DEBUG) {
                return;
            }
            UMRTLog.m3489d(UMRTLog.RTLOG_TAG, "Imprint is null");
        } else if (!m3193c(c7127d)) {
            if (!AnalyticsConstants.UM_DEBUG) {
                return;
            }
            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "Imprint is not valid");
        } else {
            boolean z2 = AnalyticsConstants.UM_DEBUG;
            HashMap hashMap = new HashMap();
            synchronized (this) {
                C7127d c7127d2 = this.f28779i;
                C7127d m3191d = m3191d(c7127d);
                String str = null;
                String m2998i = c7127d2 == null ? null : c7127d2.m2998i();
                C7127d m3189e = c7127d2 == null ? m3189e(m3191d) : m3203a(c7127d2, m3191d, hashMap);
                this.f28779i = m3189e;
                if (m3189e != null) {
                    str = m3189e.m2998i();
                }
                z = !m3198a(m2998i, str);
            }
            C7127d c7127d3 = this.f28779i;
            if (c7127d3 != null && z) {
                this.f28778h.m3188a(c7127d3);
                AbstractC7099d abstractC7099d = this.f28777e;
                if (abstractC7099d != null) {
                    abstractC7099d.onImprintChanged(this.f28778h);
                }
            }
            if (hashMap.size() <= 0) {
                return;
            }
            synchronized (f28769g) {
                for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key) && f28768f.containsKey(key)) {
                        ULog.m3257i("--->>> target imprint key is: " + key + "; value is: " + value);
                        ArrayList<UMImprintChangeCallback> arrayList = f28768f.get(key);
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
    public C7077a m3194c() {
        return this.f28778h;
    }

    /* renamed from: d */
    public void m3192d() {
        if (this.f28779i == null || f28772l == null) {
            return;
        }
        File file = new File(f28771k.getFilesDir(), f28766c);
        if (!file.exists()) {
            try {
                try {
                    file.createNewFile();
                } catch (IOException e) {
                    UMCrashManager.reportCrash(f28771k, e);
                }
            } catch (IOException unused) {
                file.createNewFile();
            }
        }
        f28772l.doFileOperateion(file, f28770j, 1);
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(File file, int i) {
        if (i == 0) {
            f28770j.m3190e();
        } else if (i == 1) {
            f28770j.m3201a(file);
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
        m3199a(str, uMImprintChangeCallback);
    }

    public void registPreProcessCallback(String str, UMImprintPreProcessCallback uMImprintPreProcessCallback) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str) || uMImprintPreProcessCallback == null) {
            return;
        }
        synchronized (f28776p) {
            try {
                if (!f28775o.containsKey(str)) {
                    f28775o.put(str, uMImprintPreProcessCallback);
                    str2 = UMRTLog.RTLOG_TAG;
                    str3 = "--->>> registPreProcessCallback: key : " + str + " regist success.";
                } else {
                    str2 = UMRTLog.RTLOG_TAG;
                    str3 = "--->>> key : " + str + " PreProcesser has registed!";
                }
                UMRTLog.m3487i(str2, str3);
            }
        }
    }

    public void unregistImprintCallback(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        m3195b(str, uMImprintChangeCallback);
    }
}
