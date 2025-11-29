package com.tencent.beacon.qimei;

import android.content.Context;
import android.os.Build;
import android.support.annotation.WorkerThread;
import android.text.TextUtils;
import com.tencent.beacon.p023a.p024a.BeaconBus;
import com.tencent.beacon.p023a.p024a.BusEvent;
import com.tencent.beacon.p023a.p024a.EventObserver;
import com.tencent.beacon.p023a.p025b.AbsAsyncTask;
import com.tencent.beacon.p023a.p026c.AppInfo;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p029b.BeaconIdJNI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public class QimeiSDK implements EventObserver {
    public static final String TAG = "[Qimei]";
    public static volatile QimeiSDK instance;
    public String appKey;
    public Context mContext;
    public String beaconId = "";
    public final List<IAsyncQimeiListener> qimeiListeners = Collections.synchronizedList(new ArrayList(3));
    public String omgID = "";
    public String oaID = "";

    /* renamed from: com.tencent.beacon.qimei.QimeiSDK$a */
    /* loaded from: classes2.dex */
    public class RunnableC3308a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ IAsyncQimeiListener f10192b;

        public RunnableC3308a(IAsyncQimeiListener iAsyncQimeiListener) {
            this.f10192b = iAsyncQimeiListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (QimeiSDK.this.qimeiListeners) {
                Qimei qimei = QimeiSDK.this.getQimei();
                if (qimei == null || qimei.isEmpty()) {
                    QimeiSDK.this.qimeiListeners.add(this.f10192b);
                } else {
                    this.f10192b.onQimeiDispatch(qimei);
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
        ELog.m12899d("[qimei] QimeiSdk not init", new Object[0]);
        return false;
    }

    private boolean isUpdateQimei() {
        if (QimeiUtil.m12514b()) {
            return false;
        }
        Qimei qimei = getQimei();
        return qimei == null || qimei.isEmpty() || QimeiUtil.m12519a() || QimeiUtil.m12511c() || AppInfo.m13018g();
    }

    public synchronized String getAppKey() {
        return this.appKey;
    }

    @Deprecated
    public synchronized String getBeaconIdInfo() {
        if (TextUtils.isEmpty(this.beaconId)) {
            this.beaconId = BeaconIdJNI.m12884a(Build.VERSION.SDK_INT);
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
        AbsAsyncTask.m13063a().mo13048a(new RunnableC3308a(iAsyncQimeiListener));
    }

    @Deprecated
    public synchronized String getQimeiInternal() {
        if (!isInit()) {
            return "";
        }
        Qimei b = QimeiInfo.m12534a().m12532b();
        if (TextUtils.isEmpty(b.getQimeiOld())) {
            return "";
        }
        return b.getQimeiOld();
    }

    public synchronized QimeiSDK init(Context context) {
        if (!isInit()) {
            ELog.m12910a(TAG, "QimeiSDK init!", new Object[0]);
            this.mContext = context;
            BeaconBus.m13071a().m13069a(1, this);
            boolean isUpdateQimei = isUpdateQimei();
            ELog.m12910a(TAG, "isUpdate Qimei: %s", Boolean.valueOf(isUpdateQimei));
            if (isUpdateQimei) {
                AbsAsyncTask.m13063a().mo13048a(new QimeiQueryTask(context));
            }
        }
        return this;
    }

    @Override // com.tencent.beacon.p023a.p024a.EventObserver
    @WorkerThread
    public void onEvent(BusEvent cVar) {
        if (cVar.f9803a == 1) {
            synchronized (this.qimeiListeners) {
                Qimei b = QimeiInfo.m12534a().m12532b();
                if (b == null || !b.isEmpty()) {
                    for (IAsyncQimeiListener iAsyncQimeiListener : this.qimeiListeners) {
                        iAsyncQimeiListener.onQimeiDispatch(b);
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
        ELog.m12907a(z);
        ELog.m12903b(z);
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
        if (isInit() || BeaconInfo.m13006d().m13008c() != null) {
            return QimeiInfo.m12534a().m12532b();
        }
        return null;
    }
}
