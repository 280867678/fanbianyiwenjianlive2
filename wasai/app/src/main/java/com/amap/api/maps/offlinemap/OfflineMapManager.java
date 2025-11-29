package com.amap.api.maps.offlinemap;

import android.content.Context;
import android.os.Handler;
import com.amap.api.maps.AMap;
import com.amap.api.maps.AMapException;
import com.amap.api.p213a.p214a.C2044en;
import com.amap.api.p213a.p214a.CityObject;
import com.amap.api.p213a.p214a.HttpsDecisionUtil;
import com.amap.api.p213a.p214a.OfflineDownloadManager;
import com.amap.api.p213a.p214a.OfflineMapDownloadList;
import com.amap.api.p213a.p214a.SDKLogHandler;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class OfflineMapManager {

    /* renamed from: a */
    OfflineMapDownloadList f12281a;

    /* renamed from: b */
    OfflineDownloadManager f12282b;

    /* renamed from: c */
    private Context f12283c;

    /* renamed from: d */
    private OfflineMapDownloadListener f12284d;

    /* renamed from: e */
    private OfflineLoadedListener f12285e;

    /* renamed from: f */
    private Handler f12286f;

    /* renamed from: g */
    private Handler f12287g;

    /* loaded from: classes.dex */
    public interface OfflineLoadedListener {
        void onVerifyComplete();
    }

    /* loaded from: classes.dex */
    public interface OfflineMapDownloadListener {
        void onCheckUpdate(boolean z, String str);

        void onDownload(int i, int i2, String str);

        void onRemove(boolean z, String str, String str2);
    }

    public void restart() {
    }

    public OfflineMapManager(Context context, OfflineMapDownloadListener offlineMapDownloadListener) {
        this.f12284d = offlineMapDownloadListener;
        this.f12283c = context.getApplicationContext();
        this.f12286f = new Handler(this.f12283c.getMainLooper());
        this.f12287g = new Handler(this.f12283c.getMainLooper());
        m12690a(context);
        HttpsDecisionUtil.m14963a().m14962a(this.f12283c);
    }

    public OfflineMapManager(Context context, OfflineMapDownloadListener offlineMapDownloadListener, AMap aMap) {
        this.f12284d = offlineMapDownloadListener;
        this.f12283c = context.getApplicationContext();
        this.f12286f = new Handler(this.f12283c.getMainLooper());
        this.f12287g = new Handler(this.f12283c.getMainLooper());
        try {
            m12690a(context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m12690a(Context context) {
        this.f12283c = context.getApplicationContext();
        OfflineDownloadManager.f8634b = false;
        this.f12282b = OfflineDownloadManager.m16157a(this.f12283c);
        this.f12282b.m16154a(new OfflineDownloadManager.AbstractC1992a() { // from class: com.amap.api.maps.offlinemap.OfflineMapManager.1
            @Override // com.amap.api.p213a.p214a.OfflineDownloadManager.AbstractC1992a
            /* renamed from: a */
            public void mo12683a(final CityObject agVar) {
                if (OfflineMapManager.this.f12284d != null && agVar != null) {
                    OfflineMapManager.this.f12286f.post(new Runnable() { // from class: com.amap.api.maps.offlinemap.OfflineMapManager.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                OfflineMapManager.this.f12284d.onDownload(agVar.m16176c().m15944b(), agVar.getcompleteCode(), agVar.getCity());
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    });
                }
            }

            @Override // com.amap.api.p213a.p214a.OfflineDownloadManager.AbstractC1992a
            /* renamed from: b */
            public void mo12682b(final CityObject agVar) {
                if (OfflineMapManager.this.f12284d != null && agVar != null) {
                    OfflineMapManager.this.f12286f.post(new Runnable() { // from class: com.amap.api.maps.offlinemap.OfflineMapManager.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (!agVar.m16176c().equals(agVar.f8618g) && !agVar.m16176c().equals(agVar.f8612a)) {
                                    OfflineMapManager.this.f12284d.onCheckUpdate(false, agVar.getCity());
                                }
                                OfflineMapManager.this.f12284d.onCheckUpdate(true, agVar.getCity());
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    });
                }
            }

            @Override // com.amap.api.p213a.p214a.OfflineDownloadManager.AbstractC1992a
            /* renamed from: c */
            public void mo12681c(final CityObject agVar) {
                if (OfflineMapManager.this.f12284d != null && agVar != null) {
                    OfflineMapManager.this.f12286f.post(new Runnable() { // from class: com.amap.api.maps.offlinemap.OfflineMapManager.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (agVar.m16176c().equals(agVar.f8612a)) {
                                    OfflineMapManager.this.f12284d.onRemove(true, agVar.getCity(), "");
                                } else {
                                    OfflineMapManager.this.f12284d.onRemove(false, agVar.getCity(), "");
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    });
                }
            }

            @Override // com.amap.api.p213a.p214a.OfflineDownloadManager.AbstractC1992a
            /* renamed from: a */
            public void mo12684a() {
                if (OfflineMapManager.this.f12285e != null) {
                    OfflineMapManager.this.f12286f.post(new Runnable() { // from class: com.amap.api.maps.offlinemap.OfflineMapManager.1.4
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                OfflineMapManager.this.f12285e.onVerifyComplete();
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    });
                }
            }
        });
        try {
            this.f12282b.m16158a();
            this.f12281a = this.f12282b.f8639f;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void downloadByCityCode(String str) throws AMapException {
        try {
            this.f12282b.m16131e(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void downloadByCityName(String str) throws AMapException {
        try {
            this.f12282b.m16135d(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void downloadByProvinceName(String str) throws AMapException {
        try {
            m12691a();
            OfflineMapProvince itemByProvinceName = getItemByProvinceName(str);
            if (itemByProvinceName != null) {
                Iterator<OfflineMapCity> it2 = itemByProvinceName.getCityList().iterator();
                while (it2.hasNext()) {
                    final String city = it2.next().getCity();
                    this.f12287g.post(new Runnable() { // from class: com.amap.api.maps.offlinemap.OfflineMapManager.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                OfflineMapManager.this.f12282b.m16135d(city);
                            } catch (AMapException e) {
                                SDKLogHandler.m14807c(e, "OfflineMapManager", "downloadByProvinceName");
                            }
                        }
                    });
                }
                return;
            }
            throw new AMapException(AMapException.ERROR_INVALID_PARAMETER);
        } catch (Throwable th) {
            if (!(th instanceof AMapException)) {
                SDKLogHandler.m14807c(th, "OfflineMapManager", "downloadByProvinceName");
                return;
            }
            throw ((AMapException) th);
        }
    }

    public void remove(String str) {
        try {
            if (this.f12282b.m16143b(str)) {
                this.f12282b.m16139c(str);
                return;
            }
            OfflineMapProvince c = this.f12281a.m16089c(str);
            if (!(c == null || c.getCityList() == null)) {
                Iterator<OfflineMapCity> it2 = c.getCityList().iterator();
                while (it2.hasNext()) {
                    final String city = it2.next().getCity();
                    this.f12287g.post(new Runnable() { // from class: com.amap.api.maps.offlinemap.OfflineMapManager.3
                        @Override // java.lang.Runnable
                        public void run() {
                            OfflineMapManager.this.f12282b.m16139c(city);
                        }
                    });
                }
                return;
            }
            if (this.f12284d != null) {
                this.f12284d.onRemove(false, str, "没有该城市");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public ArrayList<OfflineMapProvince> getOfflineMapProvinceList() {
        return this.f12281a.m16107a();
    }

    public OfflineMapCity getItemByCityCode(String str) {
        return this.f12281a.m16097a(str);
    }

    public OfflineMapCity getItemByCityName(String str) {
        return this.f12281a.m16091b(str);
    }

    public OfflineMapProvince getItemByProvinceName(String str) {
        return this.f12281a.m16089c(str);
    }

    public ArrayList<OfflineMapCity> getOfflineMapCityList() {
        return this.f12281a.m16095b();
    }

    public ArrayList<OfflineMapCity> getDownloadingCityList() {
        return this.f12281a.m16087e();
    }

    public ArrayList<OfflineMapProvince> getDownloadingProvinceList() {
        return this.f12281a.m16086f();
    }

    public ArrayList<OfflineMapCity> getDownloadOfflineMapCityList() {
        return this.f12281a.m16090c();
    }

    public ArrayList<OfflineMapProvince> getDownloadOfflineMapProvinceList() {
        return this.f12281a.m16088d();
    }

    /* renamed from: a */
    private void m12688a(String str, String str2) throws AMapException {
        this.f12282b.m16149a(str);
    }

    public void updateOfflineCityByCode(String str) throws AMapException {
        OfflineMapCity itemByCityCode = getItemByCityCode(str);
        if (itemByCityCode == null || itemByCityCode.getCity() == null) {
            throw new AMapException(AMapException.ERROR_INVALID_PARAMETER);
        }
        m12688a(itemByCityCode.getCity(), "cityname");
    }

    public void updateOfflineCityByName(String str) throws AMapException {
        m12688a(str, "cityname");
    }

    public void updateOfflineMapProvinceByName(String str) throws AMapException {
        m12688a(str, "cityname");
    }

    /* renamed from: a */
    private void m12691a() throws AMapException {
        if (!C2044en.m15377d(this.f12283c)) {
            throw new AMapException(AMapException.ERROR_CONNECTION);
        }
    }

    public void stop() {
        this.f12282b.m16142c();
    }

    public void pause() {
        this.f12282b.m16138d();
    }

    public void destroy() {
        try {
            if (this.f12282b != null) {
                this.f12282b.m16134e();
            }
            m12687b();
            if (this.f12286f != null) {
                this.f12286f.removeCallbacksAndMessages(null);
            }
            this.f12286f = null;
            if (this.f12287g != null) {
                this.f12287g.removeCallbacksAndMessages(null);
            }
            this.f12287g = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    private void m12687b() {
        this.f12284d = null;
    }

    public void setOnOfflineLoadedListener(OfflineLoadedListener offlineLoadedListener) {
        this.f12285e = offlineLoadedListener;
    }
}
