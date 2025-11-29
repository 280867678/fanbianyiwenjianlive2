package com.tencent.beacon.qimei;

import android.content.Context;
import android.os.Build;
import android.support.annotation.WorkerThread;
import android.text.TextUtils;
import com.tencent.beacon.a.a.d;
import com.tencent.beacon.a.c.b;
import com.tencent.beacon.a.e.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public class QimeiSDK implements d {
    public static final String TAG = "[Qimei]";
    public static volatile QimeiSDK instance;
    public String appKey;
    public Context mContext;
    public String beaconId = "";
    public final List<IAsyncQimeiListener> qimeiListeners = Collections.synchronizedList(new ArrayList(3));
    public String omgID = "";
    public String oaID = "";

    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ IAsyncQimeiListener f6239b;

        public a(IAsyncQimeiListener iAsyncQimeiListener) {
            this.f6239b = iAsyncQimeiListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (QimeiSDK.this.qimeiListeners) {
                Qimei qimei = QimeiSDK.this.getQimei();
                if (qimei == null || qimei.isEmpty()) {
                    QimeiSDK.this.qimeiListeners.add(this.f6239b);
                } else {
                    this.f6239b.onQimeiDispatch(qimei);
                }
            }
        }
    }

    public static QimeiSDK getInstance() {
        if (instance == null) {
            synchronized (QimeiSDK.class) {
                if (instance == null) {
                    instance = new QimeiSDK();
                }
            }
        }
        return instance;
    }

    private synchronized boolean isInit() {
        if (this.mContext != null) {
            return true;
        }
        c.d("[qimei] QimeiSdk not init", new Object[0]);
        return false;
    }

    private boolean isUpdateQimei() {
        if (f.b()) {
            return false;
        }
        Qimei qimei = getQimei();
        return qimei == null || qimei.isEmpty() || f.a() || f.c() || b.g();
    }

    public synchronized String getAppKey() {
        return this.appKey;
    }

    @Deprecated
    public synchronized String getBeaconIdInfo() {
        if (TextUtils.isEmpty(this.beaconId)) {
            this.beaconId = com.tencent.beacon.b.a.a(Build.VERSION.SDK_INT);
        }
        return this.beaconId;
    }

    public synchronized Context getContext() {
        return this.mContext;
    }

    @Deprecated
    public String getOAID() {
        return "";
    }

    public String getOmgID() {
        return this.omgID;
    }

    public synchronized void getQimei(IAsyncQimeiListener iAsyncQimeiListener) {
        com.tencent.beacon.a.b.a.a().a(new a(iAsyncQimeiListener));
    }

    @Deprecated
    public synchronized String getQimeiInternal() {
        if (!isInit()) {
            return "";
        }
        Qimei b2 = com.tencent.beacon.qimei.a.a().b();
        if (TextUtils.isEmpty(b2.getQimeiOld())) {
            return "";
        }
        return b2.getQimeiOld();
    }

    public synchronized QimeiSDK init(Context context) {
        if (!isInit()) {
            c.a(TAG, "QimeiSDK init!", new Object[0]);
            this.mContext = context;
            com.tencent.beacon.a.a.b.a().a(1, this);
            boolean isUpdateQimei = isUpdateQimei();
            c.a(TAG, "isUpdate Qimei: %s", Boolean.valueOf(isUpdateQimei));
            if (isUpdateQimei) {
                com.tencent.beacon.a.b.a.a().a(new c(context));
            }
        }
        return this;
    }

    @Override // com.tencent.beacon.a.a.d
    @WorkerThread
    public void onEvent(com.tencent.beacon.a.a.c cVar) {
        if (cVar.f5902a == 1) {
            synchronized (this.qimeiListeners) {
                Qimei b2 = com.tencent.beacon.qimei.a.a().b();
                if (b2 == null || !b2.isEmpty()) {
                    for (IAsyncQimeiListener iAsyncQimeiListener : this.qimeiListeners) {
                        iAsyncQimeiListener.onQimeiDispatch(b2);
                    }
                    this.qimeiListeners.clear();
                }
            }
        }
    }

    public QimeiSDK setAppKey(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.appKey = str;
        }
        return this;
    }

    public synchronized QimeiSDK setLogAble(boolean z) {
        c.a(z);
        c.b(z);
        return this;
    }

    @Deprecated
    public void setOAID(String str) {
    }

    public QimeiSDK setOmgId(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.omgID = str;
        }
        return this;
    }

    public Qimei getQimei() {
        if (isInit() || com.tencent.beacon.a.c.c.d().c() != null) {
            return com.tencent.beacon.qimei.a.a().b();
        }
        return null;
    }
}
