package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* renamed from: com.amap.api.a.a.ah */
/* loaded from: classes.dex */
public class OfflineDownloadManager {

    /* renamed from: a */
    public static String f8633a = "";

    /* renamed from: b */
    public static boolean f8634b = false;

    /* renamed from: d */
    public static String f8635d = "";

    /* renamed from: k */
    private static volatile OfflineDownloadManager f8636k;

    /* renamed from: f */
    public OfflineMapDownloadList f8639f;

    /* renamed from: g */
    OfflineMapRemoveTask f8640g;

    /* renamed from: i */
    private Context f8642i;

    /* renamed from: l */
    private AbstractC1992a f8644l;

    /* renamed from: m */
    private TaskManager f8645m;

    /* renamed from: n */
    private OfflineDBOperation f8646n;

    /* renamed from: j */
    private boolean f8643j = true;

    /* renamed from: c */
    List<CityObject> f8637c = new Vector();

    /* renamed from: o */
    private ExecutorService f8647o = null;

    /* renamed from: p */
    private ExecutorService f8648p = null;

    /* renamed from: q */
    private ExecutorService f8649q = null;

    /* renamed from: e */
    HandlerC1993b f8638e = null;

    /* renamed from: h */
    OfflineMapDataVerify f8641h = null;

    /* renamed from: r */
    private boolean f8650r = true;

    /* compiled from: OfflineDownloadManager.java */
    /* renamed from: com.amap.api.a.a.ah$a */
    /* loaded from: classes.dex */
    public interface AbstractC1992a {
        /* renamed from: a */
        void mo12684a();

        /* renamed from: a */
        void mo12683a(CityObject agVar);

        /* renamed from: b */
        void mo12682b(CityObject agVar);

        /* renamed from: c */
        void mo12681c(CityObject agVar);
    }

    private OfflineDownloadManager(Context context) {
        this.f8642i = context;
    }

    /* renamed from: a */
    public static OfflineDownloadManager m16157a(Context context) {
        if (f8636k == null) {
            synchronized (OfflineDownloadManager.class) {
                if (f8636k == null && !f8634b) {
                    f8636k = new OfflineDownloadManager(context.getApplicationContext());
                }
            }
        }
        return f8636k;
    }

    /* renamed from: a */
    public void m16158a() {
        this.f8646n = OfflineDBOperation.m16043a(this.f8642i.getApplicationContext());
        m16125h();
        this.f8638e = new HandlerC1993b(this.f8642i.getMainLooper());
        this.f8639f = new OfflineMapDownloadList(this.f8642i, this.f8638e);
        this.f8645m = TaskManager.m16071a(1);
        m16126g(C2044en.m15379c(this.f8642i));
        try {
            m16123i();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        synchronized (this.f8637c) {
            Iterator<OfflineMapProvince> it2 = this.f8639f.m16107a().iterator();
            while (it2.hasNext()) {
                Iterator<OfflineMapCity> it3 = it2.next().getCityList().iterator();
                while (it3.hasNext()) {
                    OfflineMapCity next = it3.next();
                    if (next != null) {
                        this.f8637c.add(new CityObject(this.f8642i, next));
                    }
                }
            }
        }
        this.f8641h = new OfflineMapDataVerify(this.f8642i);
        this.f8641h.start();
    }

    /* renamed from: h */
    private void m16125h() {
        try {
            UpdateItem a = this.f8646n.m16041a("000001");
            if (a != null) {
                this.f8646n.m16032c("000001");
                a.m16055c("100000");
                this.f8646n.m16042a(a);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "OfflineDownloadManager", "changeBadCase");
        }
    }

    /* renamed from: i */
    private void m16123i() {
        String str;
        if (!"".equals(C2044en.m15379c(this.f8642i))) {
            File file = new File(C2044en.m15379c(this.f8642i) + "offlinemapv4.png");
            if (!file.exists()) {
                str = Utility.m15977a(this.f8642i, "offlinemapv4.png");
            } else {
                str = Utility.m15966c(file);
            }
            if (str != null) {
                try {
                    m16124h(str);
                } catch (JSONException e) {
                    if (file.exists()) {
                        file.delete();
                    }
                    SDKLogHandler.m14807c(e, "MapDownloadManager", "paseJson io");
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: h */
    private void m16124h(String str) throws JSONException {
        OfflineMapDownloadList alVar;
        List<OfflineMapProvince> a = Utility.m15974a(str, this.f8642i.getApplicationContext());
        if (a != null && a.size() != 0 && (alVar = this.f8639f) != null) {
            alVar.m16096a(a);
        }
    }

    /* renamed from: j */
    private void m16121j() {
        Iterator<UpdateItem> it2 = this.f8646n.m16044a().iterator();
        while (it2.hasNext()) {
            UpdateItem next = it2.next();
            if (!(next == null || next.m16054d() == null || next.m16050f().length() < 1)) {
                if (!(next.f8698l == 4 || next.f8698l == 7 || next.f8698l < 0)) {
                    next.f8698l = 3;
                }
                CityObject i = m16122i(next.m16054d());
                if (i != null) {
                    String e = next.m16052e();
                    if (e == null || !m16148a(f8635d, e)) {
                        i.m16183a(next.f8698l);
                        i.setCompleteCode(next.m16047h());
                    } else {
                        i.m16183a(7);
                    }
                    if (next.m16052e().length() > 0) {
                        i.setVersion(next.m16052e());
                    }
                    List<String> b = this.f8646n.m16033b(next.m16050f());
                    StringBuffer stringBuffer = new StringBuffer();
                    for (String str : b) {
                        stringBuffer.append(str);
                        stringBuffer.append(";");
                    }
                    i.m16178a(stringBuffer.toString());
                    OfflineMapDownloadList alVar = this.f8639f;
                    if (alVar != null) {
                        alVar.m16104a(i);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m16147a(ArrayList<UpdateItem> arrayList) {
        m16121j();
        AbstractC1992a aVar = this.f8644l;
        if (aVar != null) {
            try {
                aVar.mo12684a();
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "OfflineDownloadManager", "verifyCallBack");
            }
        }
    }

    /* renamed from: a */
    public void m16149a(final String str) {
        try {
            if (str != null) {
                if (this.f8647o == null) {
                    this.f8647o = new ThreadPoolExecutor(1, 2, 1, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("AMapOfflineCheckUpdate"), new ThreadPoolExecutor.AbortPolicy());
                }
                this.f8647o.execute(new Runnable() { // from class: com.amap.api.a.a.ah.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CityObject i = OfflineDownloadManager.this.m16122i(str);
                        if (i != null) {
                            try {
                                if (!i.m16176c().equals(i.f8614c) && !i.m16176c().equals(i.f8616e)) {
                                    String pinyin = i.getPinyin();
                                    if (pinyin.length() > 0) {
                                        String d = OfflineDownloadManager.this.f8646n.m16031d(pinyin);
                                        if (d == null) {
                                            d = i.getVersion();
                                        }
                                        if (OfflineDownloadManager.f8635d.length() > 0 && d != null && OfflineDownloadManager.this.m16148a(OfflineDownloadManager.f8635d, d)) {
                                            i.m16169j();
                                        }
                                    }
                                }
                                if (OfflineDownloadManager.this.f8644l != null) {
                                    synchronized (OfflineDownloadManager.this) {
                                        OfflineDownloadManager.this.f8644l.mo12682b(i);
                                    }
                                    return;
                                }
                                return;
                            } catch (Exception unused) {
                                if (OfflineDownloadManager.this.f8644l != null) {
                                    synchronized (OfflineDownloadManager.this) {
                                        OfflineDownloadManager.this.f8644l.mo12682b(i);
                                        return;
                                    }
                                }
                                return;
                            } catch (Throwable th) {
                                if (OfflineDownloadManager.this.f8644l != null) {
                                    synchronized (OfflineDownloadManager.this) {
                                        OfflineDownloadManager.this.f8644l.mo12682b(i);
                                    }
                                }
                                throw th;
                            }
                        }
                        OfflineDownloadManager.this.m16119k();
                        OfflineInitBean c = new OfflineInitHandlerAbstract(OfflineDownloadManager.this.f8642i, OfflineDownloadManager.f8635d).m15956c();
                        if (OfflineDownloadManager.this.f8644l != null) {
                            if (c == null) {
                                if (OfflineDownloadManager.this.f8644l != null) {
                                    synchronized (OfflineDownloadManager.this) {
                                        OfflineDownloadManager.this.f8644l.mo12682b(i);
                                    }
                                    return;
                                }
                                return;
                            } else if (c.m16118a()) {
                                OfflineDownloadManager.this.m16146b();
                            }
                        }
                        if (OfflineDownloadManager.this.f8644l != null) {
                            synchronized (OfflineDownloadManager.this) {
                                OfflineDownloadManager.this.f8644l.mo12682b(i);
                            }
                        }
                    }
                });
            } else if (this.f8644l != null) {
                this.f8644l.mo12682b(null);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "OfflineDownloadManager", "checkUpdate");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m16119k() throws AMapException {
        if (!C2044en.m15377d(this.f8642i)) {
            throw new AMapException(AMapException.ERROR_CONNECTION);
        }
    }

    /* renamed from: b */
    protected void m16146b() throws AMapException {
        if (this.f8639f != null) {
            OfflineUpdateCityHandlerAbstract aoVar = new OfflineUpdateCityHandlerAbstract(this.f8642i, "");
            aoVar.m16075a(this.f8642i);
            List<OfflineMapProvince> c = aoVar.m15956c();
            if (this.f8637c != null) {
                this.f8639f.m16096a(c);
            }
            List<CityObject> list = this.f8637c;
            if (list != null) {
                synchronized (list) {
                    Iterator<OfflineMapProvince> it2 = this.f8639f.m16107a().iterator();
                    while (it2.hasNext()) {
                        Iterator<OfflineMapCity> it3 = it2.next().getCityList().iterator();
                        while (it3.hasNext()) {
                            OfflineMapCity next = it3.next();
                            for (CityObject agVar : this.f8637c) {
                                if (next.getPinyin().equals(agVar.getPinyin())) {
                                    String version = agVar.getVersion();
                                    if (agVar.getState() != 4 || f8635d.length() <= 0 || !m16148a(f8635d, version)) {
                                        agVar.setCity(next.getCity());
                                        agVar.setUrl(next.getUrl());
                                        agVar.m16165t();
                                        agVar.setAdcode(next.getAdcode());
                                        agVar.setVersion(next.getVersion());
                                        agVar.setSize(next.getSize());
                                        agVar.setCode(next.getCode());
                                        agVar.setJianpin(next.getJianpin());
                                        agVar.setPinyin(next.getPinyin());
                                    } else {
                                        agVar.m16169j();
                                        agVar.setUrl(next.getUrl());
                                        agVar.m16165t();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m16148a(String str, String str2) {
        for (int i = 0; i < str2.length(); i++) {
            try {
                if (str.charAt(i) > str2.charAt(i)) {
                    return true;
                }
                if (str.charAt(i) < str2.charAt(i)) {
                    return false;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m16143b(String str) {
        return m16122i(str) != null;
    }

    /* renamed from: c */
    public void m16139c(String str) {
        CityObject i = m16122i(str);
        if (i == null) {
            AbstractC1992a aVar = this.f8644l;
            if (aVar != null) {
                try {
                    aVar.mo12681c(i);
                } catch (Throwable th) {
                    SDKLogHandler.m14807c(th, "OfflineDownloadManager", "remove");
                }
            }
        } else {
            m16137d(i);
            m16155a(i, true);
        }
    }

    /* renamed from: a */
    public void m16156a(CityObject agVar) {
        m16155a(agVar, false);
    }

    /* renamed from: a */
    private void m16155a(final CityObject agVar, final boolean z) {
        if (this.f8640g == null) {
            this.f8640g = new OfflineMapRemoveTask(this.f8642i);
        }
        if (this.f8648p == null) {
            this.f8648p = new ThreadPoolExecutor(1, 2, 1, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("AMapOfflineRemove"), new ThreadPoolExecutor.AbortPolicy());
        }
        try {
            this.f8648p.execute(new Runnable() { // from class: com.amap.api.a.a.ah.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (!agVar.m16176c().equals(agVar.f8612a)) {
                            if (!(agVar.getState() == 7 || agVar.getState() == -1)) {
                                OfflineDownloadManager.this.f8640g.m16079a(agVar);
                                if (OfflineDownloadManager.this.f8644l != null) {
                                    OfflineDownloadManager.this.f8644l.mo12681c(agVar);
                                    return;
                                }
                                return;
                            }
                            OfflineDownloadManager.this.f8640g.m16079a(agVar);
                            if (z && OfflineDownloadManager.this.f8644l != null) {
                                OfflineDownloadManager.this.f8644l.mo12681c(agVar);
                            }
                        } else if (OfflineDownloadManager.this.f8644l != null) {
                            OfflineDownloadManager.this.f8644l.mo12681c(agVar);
                        }
                    } catch (Throwable th) {
                        SDKLogHandler.m14807c(th, "requestDelete", "removeExcecRunnable");
                    }
                }
            });
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "requestDelete", "removeExcecRunnable");
        }
    }

    /* renamed from: b */
    public void m16145b(CityObject agVar) {
        try {
            if (this.f8645m != null) {
                this.f8645m.m16069a(agVar, this.f8642i, null);
            }
        } catch (AMapCoreException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public void m16141c(CityObject agVar) {
        OfflineMapDownloadList alVar = this.f8639f;
        if (alVar != null) {
            alVar.m16104a(agVar);
        }
        HandlerC1993b bVar = this.f8638e;
        if (bVar != null) {
            Message obtainMessage = bVar.obtainMessage();
            obtainMessage.obj = agVar;
            this.f8638e.sendMessage(obtainMessage);
        }
    }

    /* renamed from: c */
    public void m16142c() {
        synchronized (this.f8637c) {
            for (CityObject agVar : this.f8637c) {
                if (agVar.m16176c().equals(agVar.f8614c) || agVar.m16176c().equals(agVar.f8613b)) {
                    m16137d(agVar);
                    agVar.m16172g();
                }
            }
        }
    }

    /* renamed from: d */
    public void m16138d() {
        synchronized (this.f8637c) {
            Iterator<CityObject> it2 = this.f8637c.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                CityObject next = it2.next();
                if (next.m16176c().equals(next.f8614c)) {
                    next.m16172g();
                    break;
                }
            }
        }
    }

    /* renamed from: e */
    public void m16134e() {
        ExecutorService executorService = this.f8647o;
        if (executorService != null && !executorService.isShutdown()) {
            this.f8647o.shutdownNow();
        }
        ExecutorService executorService2 = this.f8649q;
        if (executorService2 != null && !executorService2.isShutdown()) {
            this.f8649q.shutdownNow();
        }
        OfflineMapDataVerify akVar = this.f8641h;
        if (akVar != null) {
            if (akVar.isAlive()) {
                this.f8641h.interrupt();
            }
            this.f8641h = null;
        }
        HandlerC1993b bVar = this.f8638e;
        if (bVar != null) {
            bVar.removeCallbacksAndMessages(null);
            this.f8638e = null;
        }
        TaskManager aqVar = this.f8645m;
        if (aqVar != null) {
            aqVar.m16067b();
        }
        OfflineMapDownloadList alVar = this.f8639f;
        if (alVar != null) {
            alVar.m16085g();
        }
        m16130f();
        this.f8643j = true;
        m16127g();
    }

    /* renamed from: f */
    public static void m16130f() {
        f8636k = null;
        f8634b = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001a A[Catch: all -> 0x0038, TryCatch #0 {, blocks: (B:8:0x000e, B:9:0x0014, B:11:0x001a, B:13:0x002a, B:15:0x0034, B:17:0x0036), top: B:23:0x000e }] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.amap.api.p213a.p214a.CityObject m16122i(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L_0x003b
            int r1 = r6.length()
            r2 = 1
            if (r1 >= r2) goto L_0x000b
            goto L_0x003b
        L_0x000b:
            java.util.List<com.amap.api.a.a.ag> r1 = r5.f8637c
            monitor-enter(r1)
            java.util.List<com.amap.api.a.a.ag> r2 = r5.f8637c     // Catch: all -> 0x0038
            java.util.Iterator r2 = r2.iterator()     // Catch: all -> 0x0038
        L_0x0014:
            boolean r3 = r2.hasNext()     // Catch: all -> 0x0038
            if (r3 == 0) goto L_0x0036
            java.lang.Object r3 = r2.next()     // Catch: all -> 0x0038
            com.amap.api.a.a.ag r3 = (com.amap.api.p213a.p214a.CityObject) r3     // Catch: all -> 0x0038
            java.lang.String r4 = r3.getCity()     // Catch: all -> 0x0038
            boolean r4 = r6.equals(r4)     // Catch: all -> 0x0038
            if (r4 != 0) goto L_0x0034
            java.lang.String r4 = r3.getPinyin()     // Catch: all -> 0x0038
            boolean r4 = r6.equals(r4)     // Catch: all -> 0x0038
            if (r4 == 0) goto L_0x0014
        L_0x0034:
            monitor-exit(r1)     // Catch: all -> 0x0038
            return r3
        L_0x0036:
            monitor-exit(r1)     // Catch: all -> 0x0038
            return r0
        L_0x0038:
            r6 = move-exception
            monitor-exit(r1)     // Catch: all -> 0x0038
            throw r6
        L_0x003b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.OfflineDownloadManager.m16122i(java.lang.String):com.amap.api.a.a.ag");
    }

    /* renamed from: j */
    private CityObject m16120j(String str) {
        if (str == null || str.length() < 1) {
            return null;
        }
        synchronized (this.f8637c) {
            for (CityObject agVar : this.f8637c) {
                if (str.equals(agVar.getCode())) {
                    return agVar;
                }
            }
            return null;
        }
    }

    /* renamed from: d */
    public void m16135d(String str) throws AMapException {
        CityObject i = m16122i(str);
        if (str == null || str.length() < 1 || i == null) {
            throw new AMapException(AMapException.ERROR_INVALID_PARAMETER);
        }
        m16129f(i);
    }

    /* renamed from: e */
    public void m16131e(String str) throws AMapException {
        CityObject j = m16120j(str);
        if (j != null) {
            m16129f(j);
            return;
        }
        throw new AMapException(AMapException.ERROR_INVALID_PARAMETER);
    }

    /* renamed from: f */
    private void m16129f(final CityObject agVar) throws AMapException {
        m16119k();
        if (agVar != null) {
            if (this.f8649q == null) {
                this.f8649q = new ThreadPoolExecutor(1, 2, 1, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("AMapOfflineDownload"), new ThreadPoolExecutor.AbortPolicy());
            }
            try {
                this.f8649q.execute(new Runnable() { // from class: com.amap.api.a.a.ah.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (OfflineDownloadManager.this.f8643j) {
                                OfflineDownloadManager.this.m16119k();
                                OfflineInitBean c = new OfflineInitHandlerAbstract(OfflineDownloadManager.this.f8642i, OfflineDownloadManager.f8635d).m15956c();
                                if (c != null) {
                                    OfflineDownloadManager.this.f8643j = false;
                                    if (c.m16118a()) {
                                        OfflineDownloadManager.this.m16146b();
                                    }
                                }
                            }
                            agVar.setVersion(OfflineDownloadManager.f8635d);
                            agVar.m16173f();
                        } catch (AMapException e) {
                            e.printStackTrace();
                        } catch (Throwable th) {
                            SDKLogHandler.m14807c(th, "OfflineDownloadManager", "startDownloadRunnable");
                        }
                    }
                });
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "startDownload", "downloadExcecRunnable");
            }
        } else {
            throw new AMapException(AMapException.ERROR_INVALID_PARAMETER);
        }
    }

    /* renamed from: d */
    public void m16137d(CityObject agVar) {
        TaskManager aqVar = this.f8645m;
        if (aqVar != null) {
            aqVar.m16070a(agVar);
        }
    }

    /* renamed from: e */
    public void m16133e(CityObject agVar) {
        TaskManager aqVar = this.f8645m;
        if (aqVar != null) {
            aqVar.m16066b(agVar);
        }
    }

    /* renamed from: a */
    public void m16154a(AbstractC1992a aVar) {
        this.f8644l = aVar;
    }

    /* renamed from: g */
    public void m16127g() {
        synchronized (this) {
            this.f8644l = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OfflineDownloadManager.java */
    /* renamed from: com.amap.api.a.a.ah$b */
    /* loaded from: classes.dex */
    public class HandlerC1993b extends Handler {
        public HandlerC1993b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                message.getData();
                Object obj = message.obj;
                if (obj instanceof CityObject) {
                    CityObject agVar = (CityObject) obj;
                    Utility.m15975a("OfflineMapHandler handleMessage CitObj  name: " + agVar.getCity() + " complete: " + agVar.getcompleteCode() + " status: " + agVar.getState());
                    if (OfflineDownloadManager.this.f8644l != null) {
                        OfflineDownloadManager.this.f8644l.mo12683a(agVar);
                    }
                } else {
                    Utility.m15975a("Do not callback by CityObject! ");
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: f */
    public String m16128f(String str) {
        CityObject i;
        if (str == null || (i = m16122i(str)) == null) {
            return "";
        }
        return i.getAdcode();
    }

    /* renamed from: g */
    public static void m16126g(String str) {
        f8633a = str;
    }
}
