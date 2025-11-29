package com.p232b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.DPoint;
import com.autonavi.amap.mapcore.tools.GlMapUtil;
import com.tencent.imsdk.BaseConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.b.cy */
/* loaded from: classes.dex */
public final class GpsLocation {

    /* renamed from: j */
    static AMapLocation f13044j;

    /* renamed from: k */
    static long f13045k;

    /* renamed from: l */
    static Object f13046l = new Object();

    /* renamed from: q */
    static long f13047q = 0;

    /* renamed from: t */
    static boolean f13048t = false;

    /* renamed from: u */
    static boolean f13049u = false;

    /* renamed from: B */
    private Context f13051B;

    /* renamed from: a */
    Handler f13059a;

    /* renamed from: b */
    LocationManager f13060b;

    /* renamed from: c */
    AMapLocationClientOption f13061c;

    /* renamed from: f */
    LocFilter f13064f;

    /* renamed from: C */
    private long f13052C = 0;

    /* renamed from: d */
    long f13062d = 0;

    /* renamed from: e */
    boolean f13063e = false;

    /* renamed from: D */
    private int f13053D = 0;

    /* renamed from: g */
    int f13065g = GlMapUtil.DEVICE_DISPLAY_DPI_MEDIAN;

    /* renamed from: h */
    int f13066h = 80;

    /* renamed from: i */
    AMapLocation f13067i = null;

    /* renamed from: m */
    long f13068m = 0;

    /* renamed from: n */
    float f13069n = 0.0f;

    /* renamed from: o */
    Object f13070o = new Object();

    /* renamed from: p */
    Object f13071p = new Object();

    /* renamed from: r */
    AMapLocationClientOption.GeoLanguage f13072r = AMapLocationClientOption.GeoLanguage.DEFAULT;

    /* renamed from: s */
    boolean f13073s = true;

    /* renamed from: v */
    long f13074v = 0;

    /* renamed from: w */
    int f13075w = 0;

    /* renamed from: x */
    LocationListener f13076x = new LocationListener() { // from class: com.b.cy.1
        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            if (GpsLocation.this.f13059a != null) {
                GpsLocation.this.f13059a.removeMessages(8);
            }
            if (location != null) {
                try {
                    AMapLocation aMapLocation = new AMapLocation(location);
                    if (C2613cu.m11998a(aMapLocation)) {
                        aMapLocation.setLocationType(1);
                        if (!GpsLocation.this.f13063e && C2613cu.m11998a(aMapLocation)) {
                            ReportUtil.m12052a(GpsLocation.this.f13051B, C2613cu.m11989b() - GpsLocation.this.f13052C, C2607cm.m12103a(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
                            GpsLocation.this.f13063e = true;
                        }
                        if (C2613cu.m12001a(location, GpsLocation.this.f13077y)) {
                            aMapLocation.setMock(true);
                            if (!GpsLocation.this.f13061c.isMockEnable()) {
                                if (GpsLocation.this.f13075w > 3) {
                                    ReportUtil.m12041a((String) null, 2152);
                                    aMapLocation.setErrorCode(15);
                                    aMapLocation.setLocationDetail("GpsLocation has been mocked!#1501");
                                    aMapLocation.setLatitude(0.0d);
                                    aMapLocation.setLongitude(0.0d);
                                    aMapLocation.setAltitude(0.0d);
                                    aMapLocation.setSpeed(0.0f);
                                    aMapLocation.setAccuracy(0.0f);
                                    aMapLocation.setBearing(0.0f);
                                    aMapLocation.setExtras(null);
                                    GpsLocation.this.m11902b(aMapLocation);
                                    return;
                                }
                                GpsLocation.this.f13075w++;
                                return;
                            }
                        } else {
                            GpsLocation.this.f13075w = 0;
                        }
                        aMapLocation.setSatellites(GpsLocation.this.f13077y);
                        GpsLocation.m11899b(GpsLocation.this, aMapLocation);
                        GpsLocation.m11895c(GpsLocation.this, aMapLocation);
                        AMapLocation d = GpsLocation.m11892d(GpsLocation.this, aMapLocation);
                        GpsLocation.m11889e(GpsLocation.this, d);
                        GpsLocation.this.m11910a(d);
                        synchronized (GpsLocation.this.f13070o) {
                            GpsLocation.m11905a(GpsLocation.this, d, GpsLocation.this.f13050A);
                        }
                        if (C2613cu.m11998a(d)) {
                            if (GpsLocation.this.f13067i != null) {
                                GpsLocation.this.f13068m = location.getTime() - GpsLocation.this.f13067i.getTime();
                                GpsLocation.this.f13069n = C2613cu.m11997a(GpsLocation.this.f13067i, d);
                            }
                            synchronized (GpsLocation.this.f13071p) {
                                GpsLocation.this.f13067i = d.clone();
                            }
                            GpsLocation.this.f13055F = null;
                            GpsLocation.this.f13056G = false;
                            GpsLocation.this.f13057H = 0;
                        }
                        GpsLocation.this.m11902b(d);
                    }
                } catch (Throwable th) {
                    C2607cm.m12093a(th, "GpsLocation", "onLocationChanged");
                }
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            try {
                if ("gps".equalsIgnoreCase(str)) {
                    GpsLocation.this.f13062d = 0L;
                    GpsLocation.this.f13077y = 0;
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
            if (i == 0) {
                try {
                    GpsLocation.this.f13062d = 0L;
                    GpsLocation.this.f13077y = 0;
                } catch (Throwable unused) {
                }
            }
        }
    };

    /* renamed from: y */
    int f13077y = 0;

    /* renamed from: z */
    GpsStatus f13078z = null;

    /* renamed from: E */
    private GpsStatus.Listener f13054E = new GpsStatus.Listener() { // from class: com.b.cy.2
        @Override // android.location.GpsStatus.Listener
        public final void onGpsStatusChanged(int i) {
            Iterable<GpsSatellite> satellites;
            try {
                if (GpsLocation.this.f13060b != null) {
                    GpsLocation.this.f13078z = GpsLocation.this.f13060b.getGpsStatus(GpsLocation.this.f13078z);
                    int i2 = 0;
                    switch (i) {
                        case 1:
                        default:
                            return;
                        case 2:
                            GpsLocation.this.f13077y = 0;
                            return;
                        case 3:
                            return;
                        case 4:
                            if (!(GpsLocation.this.f13078z == null || (satellites = GpsLocation.this.f13078z.getSatellites()) == null)) {
                                Iterator<GpsSatellite> it2 = satellites.iterator();
                                int maxSatellites = GpsLocation.this.f13078z.getMaxSatellites();
                                while (it2.hasNext() && i2 < maxSatellites) {
                                    if (it2.next().usedInFix()) {
                                        i2++;
                                    }
                                }
                            }
                            GpsLocation.this.f13077y = i2;
                            return;
                    }
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "GpsLocation", "onGpsStatusChanged");
            }
        }
    };

    /* renamed from: A */
    public AMapLocation f13050A = null;

    /* renamed from: F */
    private String f13055F = null;

    /* renamed from: G */
    private boolean f13056G = false;

    /* renamed from: H */
    private int f13057H = 0;

    /* renamed from: I */
    private boolean f13058I = false;

    public GpsLocation(Context context, Handler handler) {
        this.f13064f = null;
        this.f13051B = context;
        this.f13059a = handler;
        try {
            this.f13060b = (LocationManager) this.f13051B.getSystemService("location");
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GpsLocation", "<init>");
        }
        this.f13064f = new LocFilter();
    }

    /* renamed from: a */
    private void m11913a(int i, int i2, String str, long j) {
        try {
            if (this.f13059a != null && this.f13061c.getLocationMode() == AMapLocationClientOption.AMapLocationMode.Device_Sensors) {
                Message obtain = Message.obtain();
                AMapLocation aMapLocation = new AMapLocation("");
                aMapLocation.setProvider("gps");
                aMapLocation.setErrorCode(i2);
                aMapLocation.setLocationDetail(str);
                aMapLocation.setLocationType(1);
                obtain.obj = aMapLocation;
                obtain.what = i;
                this.f13059a.sendMessageDelayed(obtain, j);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m11905a(GpsLocation cyVar, AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        if (aMapLocation2 != null && cyVar.f13061c.isNeedAddress() && C2613cu.m11997a(aMapLocation, aMapLocation2) < cyVar.f13065g) {
            C2607cm.m12099a(aMapLocation, aMapLocation2);
        }
    }

    /* renamed from: a */
    private static boolean m11912a(LocationManager locationManager) {
        try {
            if (f13048t) {
                return f13049u;
            }
            List<String> allProviders = locationManager.getAllProviders();
            if (allProviders == null || allProviders.size() <= 0) {
                f13049u = false;
            } else {
                f13049u = allProviders.contains("gps");
            }
            f13048t = true;
            return f13049u;
        } catch (Throwable unused) {
            return f13049u;
        }
    }

    /* renamed from: a */
    private boolean m11904a(String str) {
        try {
            ArrayList<String> d = C2613cu.m11969d(str);
            ArrayList<String> d2 = C2613cu.m11969d(this.f13055F);
            if (d == null || d.size() < 8 || d2 == null || d2.size() < 8) {
                return false;
            }
            return C2613cu.m11993a(this.f13055F, str);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m11902b(AMapLocation aMapLocation) {
        if (aMapLocation.getErrorCode() == 15 && !AMapLocationClientOption.AMapLocationMode.Device_Sensors.equals(this.f13061c.getLocationMode())) {
            return;
        }
        if (this.f13061c.getLocationMode().equals(AMapLocationClientOption.AMapLocationMode.Device_Sensors) && this.f13061c.getDeviceModeDistanceFilter() > 0.0f) {
            m11897c(aMapLocation);
        } else if (C2613cu.m11989b() - this.f13074v >= this.f13061c.getInterval() - 200) {
            this.f13074v = C2613cu.m11989b();
            m11897c(aMapLocation);
        }
    }

    /* renamed from: b */
    static /* synthetic */ void m11899b(GpsLocation cyVar, AMapLocation aMapLocation) {
        try {
            if (!C2607cm.m12103a(aMapLocation.getLatitude(), aMapLocation.getLongitude()) || !cyVar.f13061c.isOffset()) {
                aMapLocation.setOffset(false);
                aMapLocation.setCoordType(AMapLocation.COORD_TYPE_WGS84);
                return;
            }
            DPoint a = C2608cn.m12083a(cyVar.f13051B, new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
            aMapLocation.setLatitude(a.getLatitude());
            aMapLocation.setLongitude(a.getLongitude());
            aMapLocation.setOffset(cyVar.f13061c.isOffset());
            aMapLocation.setCoordType(AMapLocation.COORD_TYPE_GCJ02);
        } catch (Throwable unused) {
            aMapLocation.setOffset(false);
            aMapLocation.setCoordType(AMapLocation.COORD_TYPE_WGS84);
        }
    }

    /* renamed from: c */
    private void m11897c(AMapLocation aMapLocation) {
        if (this.f13059a != null) {
            Message obtain = Message.obtain();
            obtain.obj = aMapLocation;
            obtain.what = 2;
            this.f13059a.sendMessage(obtain);
        }
    }

    /* renamed from: c */
    static /* synthetic */ void m11895c(GpsLocation cyVar, AMapLocation aMapLocation) {
        try {
            if (cyVar.f13077y >= 4) {
                aMapLocation.setGpsAccuracyStatus(1);
            } else if (cyVar.f13077y == 0) {
                aMapLocation.setGpsAccuracyStatus(-1);
            } else {
                aMapLocation.setGpsAccuracyStatus(0);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    static /* synthetic */ AMapLocation m11892d(GpsLocation cyVar, AMapLocation aMapLocation) {
        if (!C2613cu.m11998a(aMapLocation) || cyVar.f13053D < 3) {
            return aMapLocation;
        }
        if (aMapLocation.getAccuracy() < 0.0f || aMapLocation.getAccuracy() == Float.MAX_VALUE) {
            aMapLocation.setAccuracy(0.0f);
        }
        if (aMapLocation.getSpeed() < 0.0f || aMapLocation.getSpeed() == Float.MAX_VALUE) {
            aMapLocation.setSpeed(0.0f);
        }
        return cyVar.f13064f.m12362a(aMapLocation);
    }

    /* renamed from: e */
    static /* synthetic */ void m11889e(GpsLocation cyVar, AMapLocation aMapLocation) {
        if (C2613cu.m11998a(aMapLocation)) {
            cyVar.f13062d = C2613cu.m11989b();
            synchronized (f13046l) {
                f13045k = C2613cu.m11989b();
                f13044j = aMapLocation.clone();
            }
            cyVar.f13053D++;
        }
    }

    /* renamed from: g */
    private static boolean m11887g() {
        try {
            return ((Boolean) C2609cp.m12064a(C2653do.m11714c("KY29tLmFtYXAuYXBpLm5hdmkuQU1hcE5hdmk="), C2653do.m11714c("UaXNOYXZpU3RhcnRlZA=="), (Object[]) null, (Class<?>[]) null)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: h */
    private AMapLocation m11886h() {
        float f;
        float f2;
        try {
            if (C2613cu.m11998a(this.f13067i) && C2605cl.m12105z() && m11887g()) {
                JSONObject jSONObject = new JSONObject((String) C2609cp.m12064a(C2653do.m11714c("KY29tLmFtYXAuYXBpLm5hdmkuQU1hcE5hdmk="), C2653do.m11714c("UZ2V0TmF2aUxvY2F0aW9u"), (Object[]) null, (Class<?>[]) null));
                long optLong = jSONObject.optLong("time");
                if (!this.f13058I) {
                    this.f13058I = true;
                    ReportUtil.m12040a("useNaviLoc", "use NaviLoc");
                }
                if (C2613cu.m12012a() - optLong <= 5500) {
                    double optDouble = jSONObject.optDouble("lat", 0.0d);
                    double optDouble2 = jSONObject.optDouble("lng", 0.0d);
                    float f3 = 0.0f;
                    try {
                        f = Float.parseFloat(jSONObject.optString("accuracy", "0"));
                    } catch (NumberFormatException unused) {
                        f = 0.0f;
                    }
                    double optDouble3 = jSONObject.optDouble("altitude", 0.0d);
                    try {
                        f2 = Float.parseFloat(jSONObject.optString("bearing", "0"));
                    } catch (NumberFormatException unused2) {
                        f2 = 0.0f;
                    }
                    try {
                        f3 = Float.parseFloat(jSONObject.optString("speed", "0"));
                    } catch (NumberFormatException unused3) {
                    }
                    AMapLocation aMapLocation = new AMapLocation("lbs");
                    aMapLocation.setLocationType(9);
                    aMapLocation.setLatitude(optDouble);
                    aMapLocation.setLongitude(optDouble2);
                    aMapLocation.setAccuracy(f);
                    aMapLocation.setAltitude(optDouble3);
                    aMapLocation.setBearing(f2);
                    aMapLocation.setSpeed(f3);
                    aMapLocation.setTime(optLong);
                    aMapLocation.setCoordType(AMapLocation.COORD_TYPE_GCJ02);
                    if (C2613cu.m11997a(aMapLocation, this.f13067i) <= 300.0f) {
                        synchronized (this.f13071p) {
                            this.f13067i.setLongitude(optDouble2);
                            this.f13067i.setLatitude(optDouble);
                            this.f13067i.setAccuracy(f);
                            this.f13067i.setBearing(f2);
                            this.f13067i.setSpeed(f3);
                            this.f13067i.setTime(optLong);
                            this.f13067i.setCoordType(AMapLocation.COORD_TYPE_GCJ02);
                        }
                        return aMapLocation;
                    }
                }
            }
        } catch (Throwable unused4) {
        }
        return null;
    }

    /* renamed from: a */
    public final AMapLocation m11909a(AMapLocation aMapLocation, String str) {
        if (this.f13067i == null) {
            return aMapLocation;
        }
        if ((!this.f13061c.isMockEnable() && this.f13067i.isMock()) || !C2613cu.m11998a(this.f13067i)) {
            return aMapLocation;
        }
        AMapLocation h = m11886h();
        if (h != null && C2613cu.m11998a(h)) {
            return h;
        }
        float speed = this.f13067i.getSpeed();
        if (speed == 0.0f) {
            long j = this.f13068m;
            if (j > 0 && j < 8) {
                float f = this.f13069n;
                if (f > 0.0f) {
                    speed = f / ((float) j);
                }
            }
        }
        long j2 = BaseConstants.DEFAULT_MSG_TIMEOUT;
        if (aMapLocation != null && C2613cu.m11998a(aMapLocation)) {
            if (aMapLocation.getAccuracy() < 200.0f) {
                this.f13057H++;
                if (this.f13055F == null && this.f13057H >= 2) {
                    this.f13056G = true;
                }
                j2 = speed > 5.0f ? 10000L : 15000L;
            } else {
                if (!TextUtils.isEmpty(this.f13055F)) {
                    this.f13056G = false;
                    this.f13057H = 0;
                }
                if (speed > 5.0f) {
                    j2 = 20000;
                }
            }
        }
        if (C2613cu.m11989b() - this.f13062d < j2) {
            if (this.f13055F == null && this.f13057H >= 2) {
                this.f13055F = str;
            }
            return this.f13067i.clone();
        } else if (this.f13056G && m11904a(str)) {
            return this.f13067i.clone();
        } else {
            this.f13055F = null;
            this.f13057H = 0;
            synchronized (this.f13071p) {
                this.f13067i = null;
            }
            this.f13068m = 0L;
            this.f13069n = 0.0f;
            return aMapLocation;
        }
    }

    /* renamed from: a */
    public final void m11914a() {
        LocationManager locationManager = this.f13060b;
        if (locationManager != null) {
            try {
                if (this.f13076x != null) {
                    locationManager.removeUpdates(this.f13076x);
                }
            } catch (Throwable unused) {
            }
            try {
                if (this.f13054E != null) {
                    this.f13060b.removeGpsStatusListener(this.f13054E);
                }
            } catch (Throwable unused2) {
            }
            try {
                if (this.f13059a != null) {
                    this.f13059a.removeMessages(8);
                }
            } catch (Throwable unused3) {
            }
            this.f13077y = 0;
            this.f13052C = 0L;
            this.f13074v = 0L;
            this.f13062d = 0L;
            this.f13053D = 0;
            this.f13075w = 0;
            this.f13064f.m12363a();
            this.f13067i = null;
            this.f13068m = 0L;
            this.f13069n = 0.0f;
            this.f13055F = null;
            this.f13058I = false;
        }
    }

    /* renamed from: a */
    public final void m11911a(Bundle bundle) {
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                this.f13065g = bundle.getInt("I_MAX_GEO_DIS");
                this.f13066h = bundle.getInt("I_MIN_GEO_DIS");
                AMapLocation aMapLocation = (AMapLocation) bundle.getParcelable("loc");
                if (!TextUtils.isEmpty(aMapLocation.getAdCode())) {
                    synchronized (this.f13070o) {
                        this.f13050A = aMapLocation;
                    }
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "GpsLocation", "setLastGeoLocation");
            }
        }
    }

    /* renamed from: a */
    final void m11910a(AMapLocation aMapLocation) {
        Handler handler;
        if (C2613cu.m11998a(aMapLocation) && this.f13059a != null && this.f13061c.isNeedAddress()) {
            long b = C2613cu.m11989b();
            if (this.f13061c.getInterval() <= 8000 || b - this.f13074v > this.f13061c.getInterval() - 8000) {
                Bundle bundle = new Bundle();
                bundle.putDouble("lat", aMapLocation.getLatitude());
                bundle.putDouble("lon", aMapLocation.getLongitude());
                Message obtain = Message.obtain();
                obtain.setData(bundle);
                obtain.what = 5;
                synchronized (this.f13070o) {
                    if (this.f13050A == null) {
                        handler = this.f13059a;
                    } else if (C2613cu.m11997a(aMapLocation, this.f13050A) > this.f13066h) {
                        handler = this.f13059a;
                    }
                    handler.sendMessage(obtain);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m11908a(AMapLocationClientOption aMapLocationClientOption) {
        LocationManager locationManager;
        String str;
        long j;
        float f;
        LocationListener locationListener;
        this.f13061c = aMapLocationClientOption;
        if (this.f13061c == null) {
            this.f13061c = new AMapLocationClientOption();
        }
        try {
            f13047q = C2611ct.m12016b(this.f13051B, "pref", "lagt", f13047q);
        } catch (Throwable unused) {
        }
        if (this.f13060b != null) {
            try {
                if (C2613cu.m11989b() - f13045k <= 5000 && C2613cu.m11998a(f13044j) && (this.f13061c.isMockEnable() || !f13044j.isMock())) {
                    this.f13062d = C2613cu.m11989b();
                    m11902b(f13044j);
                }
                this.f13073s = true;
                Looper myLooper = Looper.myLooper();
                if (myLooper == null) {
                    myLooper = this.f13051B.getMainLooper();
                }
                this.f13052C = C2613cu.m11989b();
                if (m11912a(this.f13060b)) {
                    try {
                        if (C2613cu.m12012a() - f13047q >= 259200000) {
                            this.f13060b.sendExtraCommand("gps", "force_xtra_injection", null);
                            f13047q = C2613cu.m12012a();
                            C2611ct.m12021a(this.f13051B, "pref", "lagt", f13047q);
                        }
                    } catch (Throwable unused2) {
                    }
                    if (!this.f13061c.getLocationMode().equals(AMapLocationClientOption.AMapLocationMode.Device_Sensors) || this.f13061c.getDeviceModeDistanceFilter() <= 0.0f) {
                        locationManager = this.f13060b;
                        str = "gps";
                        j = 900;
                        f = 0.0f;
                        locationListener = this.f13076x;
                    } else {
                        locationManager = this.f13060b;
                        str = "gps";
                        j = this.f13061c.getInterval();
                        f = this.f13061c.getDeviceModeDistanceFilter();
                        locationListener = this.f13076x;
                    }
                    locationManager.requestLocationUpdates(str, j, f, locationListener, myLooper);
                    this.f13060b.addGpsStatusListener(this.f13054E);
                    m11913a(8, 14, "no enough satellites#1401", this.f13061c.getHttpTimeOut());
                    return;
                }
                m11913a(8, 14, "no gps provider#1402", 0L);
            } catch (SecurityException e) {
                this.f13073s = false;
                ReportUtil.m12041a((String) null, 2121);
                m11913a(2, 12, e.getMessage() + "#1201", 0L);
            } catch (Throwable th) {
                C2607cm.m12093a(th, "GpsLocation", "requestLocationUpdates part2");
            }
        }
    }

    /* renamed from: b */
    public final void m11901b(AMapLocationClientOption aMapLocationClientOption) {
        Handler handler;
        if (aMapLocationClientOption == null) {
            aMapLocationClientOption = new AMapLocationClientOption();
        }
        this.f13061c = aMapLocationClientOption;
        if (!(this.f13061c.getLocationMode() == AMapLocationClientOption.AMapLocationMode.Device_Sensors || (handler = this.f13059a) == null)) {
            handler.removeMessages(8);
        }
        if (this.f13072r != this.f13061c.getGeoLanguage()) {
            synchronized (this.f13070o) {
                this.f13050A = null;
            }
        }
        this.f13072r = this.f13061c.getGeoLanguage();
    }

    /* renamed from: b */
    public final boolean m11903b() {
        return C2613cu.m11989b() - this.f13062d <= 2800;
    }

    /* renamed from: c */
    public final void m11898c() {
        this.f13075w = 0;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: d */
    public final int m11894d() {
        LocationManager locationManager = this.f13060b;
        if (locationManager == null || !m11912a(locationManager)) {
            return 1;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            int i = Settings.Secure.getInt(this.f13051B.getContentResolver(), "location_mode", 0);
            if (i == 0) {
                return 2;
            }
            if (i == 2) {
                return 3;
            }
        } else if (!this.f13060b.isProviderEnabled("gps")) {
            return 2;
        }
        return !this.f13073s ? 4 : 0;
    }

    /* renamed from: e */
    public final int m11891e() {
        return this.f13077y;
    }

    /* renamed from: f */
    public final boolean m11888f() {
        return C2613cu.m11989b() - this.f13062d > 300000;
    }
}
