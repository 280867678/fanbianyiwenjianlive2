package cn.jpush.android.p158r;

import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p141ad.C1324c;
import cn.jpush.android.p141ad.C1333i;
import cn.jpush.android.p159s.C1438g;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.r.e */
/* loaded from: classes.dex */
public class C1418e {

    /* renamed from: a */
    private static volatile C1418e f6925a;

    /* renamed from: b */
    private HashMap<String, C1420f> f6926b = new HashMap<>();

    /* renamed from: c */
    private LinkedBlockingQueue<C1416d> f6927c = new LinkedBlockingQueue<>();

    /* renamed from: d */
    private LinkedHashMap<String, C1416d> f6928d;

    /* renamed from: e */
    private Context f6929e;

    /* renamed from: f */
    private Handler f6930f;

    /* renamed from: cn.jpush.android.r.e$a */
    /* loaded from: classes.dex */
    class HandlerC1419a extends Handler {
        public HandlerC1419a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C1418e eVar;
            super.handleMessage(message);
            try {
                C1416d dVar = (C1416d) message.obj;
                boolean z = true;
                switch (message.what) {
                    case 4:
                        C1418e.this.m18139a(C1418e.this.f6929e, dVar);
                    case 5:
                    case 7:
                        eVar = C1418e.this;
                        z = eVar.m18135a(dVar);
                        break;
                    case 9:
                        C1418e.this.m18139a(C1418e.this.f6929e, dVar);
                        eVar = C1418e.this;
                        z = eVar.m18135a(dVar);
                        break;
                }
                if (z) {
                    C1413b.m18167a(C1418e.this.f6929e).m18166a(dVar);
                } else {
                    C1413b.m18167a(C1418e.this.f6929e).m18168a();
                }
            } catch (Throwable th) {
                Logger.m18388w("InAppDownloadServiceHelper", "handle notify action failed, " + th.getMessage());
            }
        }
    }

    private C1418e(Context context) {
        this.f6929e = context;
        this.f6928d = m18128b(context);
        try {
            HandlerThread handlerThread = new HandlerThread("jg_thread_data_watcher");
            handlerThread.start();
            this.f6930f = new HandlerC1419a(handlerThread.getLooper() == null ? Looper.getMainLooper() : handlerThread.getLooper());
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadServiceHelper", "create handler failed,error: " + th.getMessage());
            this.f6930f = new HandlerC1419a(Looper.getMainLooper());
        }
    }

    /* renamed from: a */
    public static C1416d m18140a(Context context, Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        try {
            String string = bundle.getString("message_id");
            String string2 = bundle.getString("app_name");
            String string3 = bundle.getString("app_icon");
            String string4 = bundle.getString("app_pkg_name");
            String string5 = bundle.getString("download_url");
            boolean z = bundle.getBoolean("swipe_cancel");
            boolean z2 = bundle.getBoolean("use_range");
            int i = bundle.getInt("download_status");
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string5)) {
                return null;
            }
            C1416d a = C1416d.m18153d().m18149a(string).m18144d(string3).m18145c(string2).m18147b(string5).m18143e(string4).m18146b(z2).m18150a(i).m18148a(z).m18151a();
            Logger.m18398d("InAppDownloadServiceHelper", "get Intent: parse download entry success: " + a.m18152e());
            return a;
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadServiceHelper", "parse download entry from bundle failed, " + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static C1418e m18141a(Context context) {
        if (f6925a == null) {
            synchronized (C1418e.class) {
                if (f6925a == null) {
                    f6925a = new C1418e(context);
                }
            }
        }
        return f6925a;
    }

    /* renamed from: a */
    private void m18142a() {
        C1416d poll;
        if (this.f6926b.size() == 0 && (poll = this.f6927c.poll()) != null) {
            Logger.m18398d("InAppDownloadServiceHelper", "start wait task, url: " + poll.f6912b);
            m18123f(poll);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18139a(Context context, C1416d dVar) {
        String str = "";
        boolean z = false;
        if (!(context == null || dVar == null)) {
            try {
                str = dVar.f6911a;
                m18129b();
                File file = new File(dVar.m18155b());
                Logger.m18398d("InAppDownloadServiceHelper", "start install apk, path: " + file.getAbsolutePath());
                z = C1423h.m18098a(context, file.getAbsolutePath());
                if (z) {
                    dVar.f6923m = System.currentTimeMillis();
                    String d = C1320a.m18645d(dVar.f6915e);
                    if (!TextUtils.isEmpty(d)) {
                        this.f6928d.put(d, dVar);
                        m18138a(context, this.f6928d);
                    }
                }
            } catch (Throwable th) {
                Logger.m18388w("InAppDownloadServiceHelper", "install apk error, " + th.getMessage());
            }
        }
        if (!TextUtils.isEmpty(str)) {
            C1374c.m18377a(str, z ? 1255 : 1246, this.f6929e);
        }
    }

    /* renamed from: a */
    private static void m18138a(Context context, LinkedHashMap<String, C1416d> linkedHashMap) {
        try {
            File a = C1324c.m18618a(context, "pkg.cfg.cache");
            if (a != null) {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, C1416d> entry : linkedHashMap.entrySet()) {
                    jSONObject.put(entry.getKey(), new JSONObject(entry.getValue().m18152e()));
                }
                Logger.m18398d("InAppDownloadServiceHelper", "[saveInstallPkgInfo] install-pkg config info: " + jSONObject.toString());
                C1324c.m18612a(a.getAbsolutePath(), jSONObject.toString());
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadServiceHelper", "save install-pkg config to file failed. error: " + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m18135a(C1416d dVar) {
        this.f6926b.remove(dVar.f6912b);
        C1416d poll = this.f6927c.poll();
        boolean z = poll != null;
        if (z) {
            m18123f(poll);
        }
        return z;
    }

    /* renamed from: b */
    private static LinkedHashMap<String, C1416d> m18128b(Context context) {
        Throwable th;
        LinkedHashMap<String, C1416d> linkedHashMap = new LinkedHashMap<>();
        if (context == null) {
            Logger.m18388w("InAppDownloadServiceHelper", "unexcepted , context is null");
            return linkedHashMap;
        }
        FileInputStream fileInputStream = null;
        String str = "";
        try {
            File a = C1324c.m18618a(context, "pkg.cfg.cache");
            if (a != null && a.exists()) {
                FileInputStream fileInputStream2 = new FileInputStream(a);
                try {
                    JSONObject jSONObject = new JSONObject(new String(C1333i.m18577a((InputStream) fileInputStream2)));
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        C1416d a2 = C1416d.m18156a(jSONObject.getJSONObject(keys.next()).toString());
                        if (a2 != null) {
                            String d = C1320a.m18645d(a2.f6915e);
                            if (!TextUtils.isEmpty(d)) {
                                linkedHashMap.put(d, a2);
                                str = str + a2.m18152e();
                            }
                        }
                    }
                    fileInputStream = fileInputStream2;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    try {
                        Logger.m18388w("InAppDownloadServiceHelper", "load install package info error:" + th.getMessage());
                        Logger.m18398d("InAppDownloadServiceHelper", "read pkg-info config: " + str);
                        return linkedHashMap;
                    } finally {
                        C1333i.m18578a((Closeable) fileInputStream);
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        Logger.m18398d("InAppDownloadServiceHelper", "read pkg-info config: " + str);
        return linkedHashMap;
    }

    /* renamed from: b */
    private void m18129b() {
        boolean z = false;
        try {
            for (Map.Entry<String, C1416d> entry : this.f6928d.entrySet()) {
                C1416d value = entry.getValue();
                String key = entry.getKey();
                if (value != null && System.currentTimeMillis() - value.f6923m > 600000) {
                    this.f6928d.remove(key);
                    z = true;
                    C1374c.m18377a(value.f6911a, 1246, this.f6929e);
                }
            }
            if (z) {
                m18138a(this.f6929e, this.f6928d);
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadServiceHelper", "check timeout install task failed, " + th.getMessage());
        }
    }

    /* renamed from: b */
    private void m18127b(C1416d dVar) {
        String str;
        String str2;
        if (dVar != null) {
            boolean z = true;
            try {
                C1420f remove = this.f6926b.remove(dVar.f6912b);
                if (remove != null) {
                    remove.m18114d();
                    m18142a();
                    str = "InAppDownloadServiceHelper";
                    str2 = "[cancelDownload]***Task Size:" + this.f6926b.size() + "***Waiting Queue:" + this.f6927c.size();
                } else {
                    z = false;
                    this.f6927c.remove(dVar);
                    dVar.f6918h = 6;
                    if (this.f6926b.size() == 0) {
                        Iterator<C1416d> it2 = this.f6927c.iterator();
                        while (it2.hasNext()) {
                            it2.next();
                            it2.remove();
                        }
                    }
                    str = "InAppDownloadServiceHelper";
                    str2 = "[cancelDownload]***Task Size:" + this.f6926b.size() + "***Waiting Queue:" + this.f6927c.size();
                }
                Logger.m18398d(str, str2);
                if (!z) {
                    C1374c.m18377a(dVar.f6911a, 1243, this.f6929e);
                }
            } catch (Throwable th) {
                Logger.m18388w("InAppDownloadServiceHelper", "cancel download failed, " + th.getMessage());
            }
        }
    }

    /* renamed from: c */
    private void m18126c(C1416d dVar) {
        C1420f fVar = this.f6926b.get(dVar.f6912b);
        if (fVar != null) {
            fVar.m18115c();
        } else {
            m18124e(dVar);
        }
    }

    /* renamed from: d */
    private void m18125d(C1416d dVar) {
        C1420f fVar = this.f6926b.get(dVar.f6912b);
        if (fVar != null) {
            fVar.m18116b();
            return;
        }
        this.f6927c.remove(dVar);
        dVar.f6918h = 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044 A[Catch: Throwable -> 0x004e, TRY_LEAVE, TryCatch #0 {Throwable -> 0x004e, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x0010, B:10:0x0015, B:11:0x0019, B:12:0x003c, B:14:0x0044), top: B:18:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m18124e(cn.jpush.android.p158r.C1416d r5) {
        /*
            r4 = this;
            boolean r0 = r4.m18122g(r5)     // Catch: Throwable -> 0x004e
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            java.util.HashMap<java.lang.String, cn.jpush.android.r.f> r0 = r4.f6926b     // Catch: Throwable -> 0x004e
            int r0 = r0.size()     // Catch: Throwable -> 0x004e
            r1 = 1
            if (r0 >= r1) goto L_0x0019
            int r0 = r5.f6918h     // Catch: Throwable -> 0x004e
            if (r0 != r1) goto L_0x0015
            goto L_0x0019
        L_0x0015:
            r4.m18123f(r5)     // Catch: Throwable -> 0x004e
            goto L_0x003c
        L_0x0019:
            java.util.concurrent.LinkedBlockingQueue<cn.jpush.android.r.d> r0 = r4.f6927c     // Catch: Throwable -> 0x004e
            r0.offer(r5)     // Catch: Throwable -> 0x004e
            r5.f6918h = r1     // Catch: Throwable -> 0x004e
            java.lang.String r0 = "InAppDownloadServiceHelper"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: Throwable -> 0x004e
            r2.<init>()     // Catch: Throwable -> 0x004e
            java.lang.String r3 = "task numb more max numb, new task wait to download, waitQueueSize: "
            r2.append(r3)     // Catch: Throwable -> 0x004e
            java.util.concurrent.LinkedBlockingQueue<cn.jpush.android.r.d> r3 = r4.f6927c     // Catch: Throwable -> 0x004e
            int r3 = r3.size()     // Catch: Throwable -> 0x004e
            r2.append(r3)     // Catch: Throwable -> 0x004e
            java.lang.String r2 = r2.toString()     // Catch: Throwable -> 0x004e
            cn.jpush.android.helper.Logger.m18398d(r0, r2)     // Catch: Throwable -> 0x004e
        L_0x003c:
            java.util.HashMap<java.lang.String, cn.jpush.android.r.f> r0 = r4.f6926b     // Catch: Throwable -> 0x004e
            int r0 = r0.size()     // Catch: Throwable -> 0x004e
            if (r0 > r1) goto L_0x0069
            android.content.Context r0 = r4.f6929e     // Catch: Throwable -> 0x004e
            cn.jpush.android.r.b r0 = cn.jpush.android.p158r.C1413b.m18167a(r0)     // Catch: Throwable -> 0x004e
            r0.m18166a(r5)     // Catch: Throwable -> 0x004e
            goto L_0x0069
        L_0x004e:
            r5 = move-exception
            java.lang.String r0 = "InAppDownloadServiceHelper"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "add download to task queue error, "
            r1.append(r2)
            java.lang.String r5 = r5.getMessage()
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            cn.jpush.android.helper.Logger.m18388w(r0, r5)
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p158r.C1418e.m18124e(cn.jpush.android.r.d):void");
    }

    /* renamed from: f */
    private void m18123f(C1416d dVar) {
        C1420f fVar = new C1420f(this.f6929e, dVar, this.f6930f);
        this.f6926b.put(dVar.f6912b, fVar);
        fVar.m18121a();
    }

    /* renamed from: g */
    private boolean m18122g(C1416d dVar) {
        if (this.f6926b.get(dVar.f6912b) != null) {
            Logger.m18398d("InAppDownloadServiceHelper", "download task find the downloadUrl: " + dVar.f6912b);
            return true;
        } else if (!this.f6927c.contains(dVar)) {
            return false;
        } else {
            Logger.m18388w("InAppDownloadServiceHelper", "download queue find the same download task, url: " + dVar.f6912b);
            return true;
        }
    }

    /* renamed from: a */
    public void m18137a(Intent intent) {
        if (intent != null) {
            try {
                if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                    NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                    if (networkInfo != null && networkInfo.isAvailable()) {
                        int type = networkInfo.getType();
                        String typeName = networkInfo.getTypeName();
                        Logger.m18398d("InAppDownloadServiceHelper", "connect change, " + type + "--" + typeName);
                        switch (type) {
                            case 1:
                                m18142a();
                                break;
                        }
                    } else {
                        Logger.m18398d("InAppDownloadServiceHelper", "no network connect");
                    }
                }
            } catch (Throwable th) {
                Logger.m18388w("InAppDownloadServiceHelper", "network state listen error, " + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    public void m18136a(Bundle bundle) {
        if (bundle != null) {
            try {
                String string = bundle.getString("download_action");
                C1416d a = m18140a(this.f6929e, bundle);
                if (!(a == null || string == null)) {
                    char c = 65535;
                    int hashCode = string.hashCode();
                    if (hashCode != 71186961) {
                        if (hashCode != 504484804) {
                            if (hashCode != 984140671) {
                                if (hashCode == 1109388394 && string.equals("download_add")) {
                                    c = 0;
                                }
                            } else if (string.equals("download_pause")) {
                                c = 1;
                            }
                        } else if (string.equals("download_resume")) {
                            c = 2;
                        }
                    } else if (string.equals("download_cancel")) {
                        c = 3;
                    }
                    switch (c) {
                        case 0:
                            m18124e(a);
                            return;
                        case 1:
                            m18125d(a);
                            return;
                        case 2:
                            m18126c(a);
                            return;
                        case 3:
                            m18127b(a);
                            return;
                        default:
                            return;
                    }
                }
                Logger.m18388w("InAppDownloadServiceHelper", "start command occur null, action: " + string + ", entry: " + a);
                if (a != null) {
                    C1438g.m18015a(this.f6929e, "startCommand", a.f6911a);
                }
            } catch (Throwable th) {
                Logger.m18388w("InAppDownloadServiceHelper", "[startCommand] service handle action failed, " + th.getMessage());
            }
        } else {
            Logger.m18388w("InAppDownloadServiceHelper", "[startCommand] bundle is null");
        }
    }

    /* renamed from: a */
    public void m18131a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String d = C1320a.m18645d(str);
                if (TextUtils.isEmpty(d)) {
                    Logger.m18388w("InAppDownloadServiceHelper", "packageName md5 is null, pkgName: " + str);
                    return;
                }
                C1416d dVar = this.f6928d.get(d);
                if (dVar != null) {
                    String str2 = dVar.f6911a;
                    long j = dVar.f6923m;
                    Logger.m18398d("InAppDownloadServiceHelper", "new apk installed, installPkgName: " + str + ", messageId: " + str2);
                    if (System.currentTimeMillis() - j <= 600000) {
                        C1374c.m18377a(str2, 1247, this.f6929e);
                        this.f6928d.remove(d);
                        String b = dVar.m18155b();
                        if (!TextUtils.isEmpty(b) && new File(b).exists()) {
                            new File(b).delete();
                            Logger.m18398d("InAppDownloadServiceHelper", "p: " + str + " installed, d cache, path: " + b);
                        }
                        m18138a(this.f6929e, this.f6928d);
                    }
                }
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadServiceHelper", "[onApkInstalledCallback] install apk packageName: " + str + " success, report failed, " + th.getMessage());
        }
    }

    /* renamed from: a */
    public void m18130a(String str, String str2) {
        try {
            Logger.m18398d("InAppDownloadServiceHelper", "save install package info, messageId: " + str + ", md5PkgName: " + str2);
            C1416d dVar = new C1416d();
            dVar.f6911a = str;
            String d = C1320a.m18645d(str2);
            if (!TextUtils.isEmpty(d)) {
                this.f6928d.put(d, dVar);
                m18138a(this.f6929e, this.f6928d);
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadServiceHelper", "[saveInstallPkgInfo] failed, err: " + th.getMessage());
        }
    }
}
