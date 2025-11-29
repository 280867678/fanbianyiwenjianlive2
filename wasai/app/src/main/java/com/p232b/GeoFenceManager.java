package com.p232b;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.util.Log;
import com.amap.api.fence.GeoFence;
import com.amap.api.fence.GeoFenceListener;
import com.amap.api.fence.GeoFenceManagerBase;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.DPoint;
import com.amap.api.maps.model.MyLocationStyle;
import com.p416ut.device.AidConstants;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@SuppressLint({"NewApi"})
/* renamed from: com.b.a */
/* loaded from: classes.dex */
public class GeoFenceManager implements GeoFenceManagerBase {

    /* renamed from: b */
    Context f12370b;

    /* renamed from: a */
    ReportUtil f12369a = null;

    /* renamed from: c */
    PendingIntent f12371c = null;

    /* renamed from: d */
    String f12372d = null;

    /* renamed from: e */
    GeoFenceListener f12373e = null;

    /* renamed from: z */
    private Object f12394z = new Object();

    /* renamed from: f */
    volatile int f12374f = 1;

    /* renamed from: g */
    ArrayList<GeoFence> f12375g = new ArrayList<>();

    /* renamed from: h */
    HandlerC2509c f12376h = null;

    /* renamed from: i */
    Object f12377i = new Object();

    /* renamed from: j */
    Object f12378j = new Object();

    /* renamed from: k */
    HandlerC2507a f12379k = null;

    /* renamed from: l */
    HandlerThreadC2508b f12380l = null;

    /* renamed from: m */
    volatile boolean f12381m = false;

    /* renamed from: n */
    volatile boolean f12382n = false;

    /* renamed from: o */
    volatile boolean f12383o = false;

    /* renamed from: p */
    GeoFenceNetManager f12384p = null;

    /* renamed from: q */
    GeoFenceSearchResultParser f12385q = null;

    /* renamed from: r */
    AMapLocationClient f12386r = null;

    /* renamed from: s */
    volatile AMapLocation f12387s = null;

    /* renamed from: t */
    long f12388t = 0;

    /* renamed from: u */
    AMapLocationClientOption f12389u = null;

    /* renamed from: v */
    int f12390v = 0;

    /* renamed from: w */
    AMapLocationListener f12391w = new AMapLocationListener() { // from class: com.b.a.1
        @Override // com.amap.api.location.AMapLocationListener
        public final void onLocationChanged(AMapLocation aMapLocation) {
            boolean z;
            int i;
            try {
                if (!GeoFenceManager.this.f12393y && GeoFenceManager.this.f12383o) {
                    GeoFenceManager.this.f12387s = aMapLocation;
                    if (aMapLocation != null) {
                        i = aMapLocation.getErrorCode();
                        if (aMapLocation.getErrorCode() == 0) {
                            GeoFenceManager.this.f12388t = C2613cu.m11989b();
                            GeoFenceManager.this.m12625a(5, null, 0L);
                            z = true;
                        } else {
                            GeoFenceManager aVar = GeoFenceManager.this;
                            GeoFenceManager.m12616a("定位失败", aMapLocation.getErrorCode(), aMapLocation.getErrorInfo(), "locationDetail:" + aMapLocation.getLocationDetail());
                            z = false;
                        }
                    } else {
                        z = false;
                        i = 8;
                    }
                    if (z) {
                        GeoFenceManager.this.f12390v = 0;
                        GeoFenceManager.this.m12625a(6, null, 0L);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    if (!GeoFenceManager.this.f12381m) {
                        GeoFenceManager.this.m12627a(7);
                        bundle.putLong("interval", 2000L);
                        GeoFenceManager.this.m12625a(8, bundle, 2000L);
                    }
                    GeoFenceManager.this.f12390v++;
                    if (GeoFenceManager.this.f12390v >= 3) {
                        bundle.putInt(GeoFence.BUNDLE_KEY_LOCERRORCODE, i);
                        GeoFenceManager.this.m12626a(1002, bundle);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    };

    /* renamed from: x */
    final int f12392x = 3;

    /* renamed from: y */
    volatile boolean f12393y = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GeoFenceManager.java */
    /* renamed from: com.b.a$a */
    /* loaded from: classes.dex */
    public class HandlerC2507a extends Handler {
        public HandlerC2507a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 0:
                        GeoFenceManager.this.m12611b(message.getData());
                        return;
                    case 1:
                        GeoFenceManager.this.m12605c(message.getData());
                        return;
                    case 2:
                        GeoFenceManager.this.m12601e(message.getData());
                        return;
                    case 3:
                        GeoFenceManager.this.m12603d(message.getData());
                        return;
                    case 4:
                        GeoFenceManager.this.m12599f(message.getData());
                        return;
                    case 5:
                        GeoFenceManager.this.m12606c();
                        return;
                    case 6:
                        GeoFenceManager.this.m12619a(GeoFenceManager.this.f12387s);
                        return;
                    case 7:
                        GeoFenceManager.this.m12614b();
                        return;
                    case 8:
                        GeoFenceManager.this.m12594j(message.getData());
                        return;
                    case 9:
                        GeoFenceManager.this.m12624a(message.getData());
                        return;
                    case 10:
                        GeoFenceManager.this.m12628a();
                        return;
                    case 11:
                        GeoFenceManager.this.m12596h(message.getData());
                        return;
                    case 12:
                        GeoFenceManager.this.m12597g(message.getData());
                        return;
                    case 13:
                        GeoFenceManager.this.m12604d();
                        return;
                    default:
                        return;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GeoFenceManager.java */
    /* renamed from: com.b.a$b */
    /* loaded from: classes.dex */
    public static class HandlerThreadC2508b extends HandlerThread {
        public HandlerThreadC2508b(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GeoFenceManager.java */
    /* renamed from: com.b.a$c */
    /* loaded from: classes.dex */
    public class HandlerC2509c extends Handler {
        public HandlerC2509c() {
        }

        public HandlerC2509c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                Bundle data = message.getData();
                switch (message.what) {
                    case AidConstants.EVENT_REQUEST_STARTED /* 1000 */:
                        GeoFenceManager.this.m12595i(data);
                        return;
                    case 1001:
                        GeoFenceManager.this.m12622a((GeoFence) data.getParcelable("geoFence"));
                        return;
                    case 1002:
                        GeoFenceManager.this.m12613b(data.getInt(GeoFence.BUNDLE_KEY_LOCERRORCODE));
                        return;
                    default:
                        return;
                }
            } catch (Throwable unused) {
            }
        }
    }

    public GeoFenceManager(Context context) {
        this.f12370b = null;
        try {
            this.f12370b = context.getApplicationContext();
            m12602e();
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManger", "<init>");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static float m12617a(DPoint dPoint, List<DPoint> list) {
        float f = Float.MAX_VALUE;
        if (!(dPoint == null || list == null || list.isEmpty())) {
            for (DPoint dPoint2 : list) {
                f = Math.min(f, C2613cu.m11996a(dPoint, dPoint2));
            }
        }
        return f;
    }

    /* renamed from: a */
    private int m12615a(List<GeoFence> list) {
        try {
            if (this.f12375g == null) {
                this.f12375g = new ArrayList<>();
            }
            for (GeoFence geoFence : list) {
                m12610b(geoFence);
            }
            return 0;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "addGeoFenceList");
            m12616a("添加围栏失败", 8, th.getMessage(), new String[0]);
            return 8;
        }
    }

    /* renamed from: a */
    private static Bundle m12620a(GeoFence geoFence, String str, String str2, int i, int i2) {
        Bundle bundle = new Bundle();
        if (str == null) {
            str = "";
        }
        bundle.putString(GeoFence.BUNDLE_KEY_FENCEID, str);
        bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str2);
        bundle.putInt(GeoFence.BUNDLE_KEY_FENCESTATUS, i);
        bundle.putInt(GeoFence.BUNDLE_KEY_LOCERRORCODE, i2);
        bundle.putParcelable(GeoFence.BUNDLE_KEY_FENCE, geoFence);
        return bundle;
    }

    /* renamed from: a */
    private GeoFence m12623a(Bundle bundle, boolean z) {
        GeoFence geoFence = new GeoFence();
        ArrayList arrayList = new ArrayList();
        DPoint dPoint = new DPoint();
        if (z) {
            geoFence.setType(1);
            arrayList = bundle.getParcelableArrayList("pointList");
            if (arrayList != null) {
                dPoint = m12607b(arrayList);
            }
            geoFence.setMaxDis2Center(m12608b(dPoint, arrayList));
            geoFence.setMinDis2Center(m12617a(dPoint, arrayList));
        } else {
            geoFence.setType(0);
            dPoint = (DPoint) bundle.getParcelable("centerPoint");
            if (dPoint != null) {
                arrayList.add(dPoint);
            }
            float f = bundle.getFloat("fenceRadius", 1000.0f);
            if (f <= 0.0f) {
                f = 1000.0f;
            }
            geoFence.setRadius(f);
            geoFence.setMinDis2Center(f);
            geoFence.setMaxDis2Center(f);
        }
        geoFence.setActivatesAction(this.f12374f);
        geoFence.setCustomId(bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(arrayList);
        geoFence.setPointList(arrayList2);
        geoFence.setCenter(dPoint);
        geoFence.setPendingIntentAction(this.f12372d);
        geoFence.setExpiration(-1L);
        geoFence.setPendingIntent(this.f12371c);
        StringBuilder sb = new StringBuilder();
        sb.append(GeoFenceSearchResultParser.m12415a());
        geoFence.setFenceId(sb.toString());
        ReportUtil crVar = this.f12369a;
        if (crVar != null) {
            crVar.m12054a(this.f12370b, 2);
        }
        return geoFence;
    }

    /* renamed from: a */
    static void m12616a(String str, int i, String str2, String... strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("===========================================\n");
        stringBuffer.append("              " + str + "                ");
        stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        stringBuffer.append("-------------------------------------------\n");
        stringBuffer.append("errorCode:" + i);
        stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        stringBuffer.append("错误信息:" + str2);
        stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        if (strArr != null && strArr.length > 0) {
            for (String str3 : strArr) {
                stringBuffer.append(str3);
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
        stringBuffer.append("===========================================\n");
        Log.i("fenceErrLog", stringBuffer.toString());
    }

    /* renamed from: a */
    private static boolean m12621a(GeoFence geoFence, int i) {
        boolean z = false;
        if ((i & 1) == 1) {
            try {
                if (geoFence.getStatus() == 1) {
                    z = true;
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "Utils", "remindStatus");
                return z;
            }
        }
        if ((i & 2) == 2 && geoFence.getStatus() == 2) {
            z = true;
        }
        if ((i & 4) != 4) {
            return z;
        }
        if (geoFence.getStatus() == 3) {
            return true;
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x008a, code lost:
        if (r10 != false) goto L_0x0098;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m12618a(com.amap.api.location.AMapLocation r10, com.amap.api.fence.GeoFence r11) {
        /*
            r0 = 1
            r1 = 0
            boolean r2 = com.p232b.C2613cu.m11998a(r10)     // Catch: Throwable -> 0x008f
            if (r2 == 0) goto L_0x008d
            if (r11 == 0) goto L_0x008d
            java.util.List r2 = r11.getPointList()     // Catch: Throwable -> 0x008f
            if (r2 == 0) goto L_0x008d
            java.util.List r2 = r11.getPointList()     // Catch: Throwable -> 0x008f
            boolean r2 = r2.isEmpty()     // Catch: Throwable -> 0x008f
            if (r2 != 0) goto L_0x008d
            int r2 = r11.getType()     // Catch: Throwable -> 0x008f
            r3 = 3
            switch(r2) {
                case 0: goto L_0x005b;
                case 1: goto L_0x0024;
                case 2: goto L_0x005b;
                case 3: goto L_0x0024;
                default: goto L_0x0022;
            }     // Catch: Throwable -> 0x008f
        L_0x0022:
            goto L_0x008d
        L_0x0024:
            java.util.List r11 = r11.getPointList()     // Catch: Throwable -> 0x008f
            java.util.Iterator r11 = r11.iterator()     // Catch: Throwable -> 0x008f
            r2 = 0
        L_0x002d:
            boolean r4 = r11.hasNext()     // Catch: Throwable -> 0x0058
            if (r4 == 0) goto L_0x0056
            java.lang.Object r4 = r11.next()     // Catch: Throwable -> 0x0058
            java.util.List r4 = (java.util.List) r4     // Catch: Throwable -> 0x0058
            int r5 = r4.size()     // Catch: Throwable -> 0x0058
            if (r5 >= r3) goto L_0x0041
            r4 = 0
            goto L_0x0052
        L_0x0041:
            com.amap.api.location.DPoint r5 = new com.amap.api.location.DPoint     // Catch: Throwable -> 0x0058
            double r6 = r10.getLatitude()     // Catch: Throwable -> 0x0058
            double r8 = r10.getLongitude()     // Catch: Throwable -> 0x0058
            r5.<init>(r6, r8)     // Catch: Throwable -> 0x0058
            boolean r4 = com.p232b.C2607cm.m12096a(r5, r4)     // Catch: Throwable -> 0x0058
        L_0x0052:
            if (r4 == 0) goto L_0x002d
            r2 = 1
            goto L_0x002d
        L_0x0056:
            r0 = r2
            goto L_0x0098
        L_0x0058:
            r10 = move-exception
            r0 = r2
            goto L_0x0091
        L_0x005b:
            com.amap.api.location.DPoint r2 = r11.getCenter()     // Catch: Throwable -> 0x008f
            float r11 = r11.getRadius()     // Catch: Throwable -> 0x008f
            r4 = 4
            double[] r4 = new double[r4]     // Catch: Throwable -> 0x008f
            double r5 = r2.getLatitude()     // Catch: Throwable -> 0x008f
            r4[r1] = r5     // Catch: Throwable -> 0x008f
            double r5 = r2.getLongitude()     // Catch: Throwable -> 0x008f
            r4[r0] = r5     // Catch: Throwable -> 0x008f
            r2 = 2
            double r5 = r10.getLatitude()     // Catch: Throwable -> 0x008f
            r4[r2] = r5     // Catch: Throwable -> 0x008f
            double r5 = r10.getLongitude()     // Catch: Throwable -> 0x008f
            r4[r3] = r5     // Catch: Throwable -> 0x008f
            float r10 = com.p232b.C2613cu.m11990a(r4)     // Catch: Throwable -> 0x008f
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 > 0) goto L_0x0089
            r10 = 1
            goto L_0x008a
        L_0x0089:
            r10 = 0
        L_0x008a:
            if (r10 == 0) goto L_0x008d
            goto L_0x0098
        L_0x008d:
            r0 = 0
            goto L_0x0098
        L_0x008f:
            r10 = move-exception
            r0 = 0
        L_0x0091:
            java.lang.String r11 = "Utils"
            java.lang.String r1 = "isInGeoFence"
            com.p232b.C2607cm.m12093a(r10, r11, r1)
        L_0x0098:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.GeoFenceManager.m12618a(com.amap.api.location.AMapLocation, com.amap.api.fence.GeoFence):boolean");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static float m12608b(DPoint dPoint, List<DPoint> list) {
        float f = Float.MIN_VALUE;
        if (!(dPoint == null || list == null || list.isEmpty())) {
            for (DPoint dPoint2 : list) {
                f = Math.max(f, C2613cu.m11996a(dPoint, dPoint2));
            }
        }
        return f;
    }

    /* renamed from: b */
    private int m12610b(GeoFence geoFence) {
        try {
            if (this.f12375g == null) {
                this.f12375g = new ArrayList<>();
            }
            if (this.f12375g.contains(geoFence)) {
                return 17;
            }
            this.f12375g.add(geoFence);
            return 0;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "addGeoFence2List");
            m12616a("添加围栏失败", 8, th.getMessage(), new String[0]);
            return 8;
        }
    }

    /* renamed from: b */
    private static DPoint m12607b(List<DPoint> list) {
        DPoint dPoint = new DPoint();
        if (list == null) {
            return dPoint;
        }
        try {
            double d = 0.0d;
            double d2 = 0.0d;
            for (DPoint dPoint2 : list) {
                d += dPoint2.getLatitude();
                d2 += dPoint2.getLongitude();
            }
            return new DPoint(C2613cu.m11977c(d / list.size()), C2613cu.m11977c(d2 / list.size()));
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceUtil", "getPolygonCenter");
            return dPoint;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c7 A[Catch: Throwable -> 0x01e3, TryCatch #0 {Throwable -> 0x01e3, blocks: (B:3:0x000c, B:5:0x0013, B:7:0x0019, B:10:0x0058, B:14:0x005f, B:16:0x006c, B:18:0x0079, B:20:0x0086, B:22:0x0093, B:23:0x00bd, B:28:0x00c7, B:29:0x00e6, B:31:0x00eb, B:32:0x00f6, B:33:0x0139, B:38:0x0157, B:42:0x0162, B:45:0x016b, B:49:0x0177, B:52:0x0182, B:54:0x0188, B:59:0x0194, B:60:0x0197, B:61:0x019a, B:62:0x019d, B:69:0x01ac, B:73:0x01c7), top: B:86:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c5  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m12612b(int r24, android.os.Bundle r25) {
        /*
            Method dump skipped, instructions count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.GeoFenceManager.m12612b(int, android.os.Bundle):void");
    }

    /* renamed from: b */
    private static boolean m12609b(AMapLocation aMapLocation, GeoFence geoFence) {
        Throwable th;
        boolean z = true;
        try {
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
        if (!m12618a(aMapLocation, geoFence)) {
            if (geoFence.getStatus() != 2) {
                try {
                    geoFence.setStatus(2);
                    geoFence.setEnterTime(-1L);
                } catch (Throwable th3) {
                    th = th3;
                    C2607cm.m12093a(th, "Utils", "isFenceStatusChanged");
                    return z;
                }
                return z;
            }
            z = false;
            return z;
        } else if (geoFence.getEnterTime() == -1) {
            if (geoFence.getStatus() != 1) {
                geoFence.setEnterTime(C2613cu.m11989b());
                geoFence.setStatus(1);
                return z;
            }
            z = false;
            return z;
        } else {
            if (geoFence.getStatus() != 3 && C2613cu.m11989b() - geoFence.getEnterTime() > 600000) {
                geoFence.setStatus(3);
                return z;
            }
            z = false;
            return z;
        }
    }

    /* renamed from: e */
    private void m12602e() {
        if (!this.f12383o) {
            this.f12383o = true;
        }
        if (!this.f12382n) {
            try {
                this.f12376h = Looper.myLooper() == null ? new HandlerC2509c(this.f12370b.getMainLooper()) : new HandlerC2509c();
            } catch (Throwable th) {
                C2607cm.m12093a(th, "GeoFenceManger", "init 1");
            }
            try {
                this.f12380l = new HandlerThreadC2508b("fenceActionThread");
                this.f12380l.setPriority(5);
                this.f12380l.start();
                this.f12379k = new HandlerC2507a(this.f12380l.getLooper());
            } catch (Throwable th2) {
                C2607cm.m12093a(th2, "GeoFenceManger", "init 2");
            }
            try {
                this.f12384p = new GeoFenceNetManager(this.f12370b);
                this.f12385q = new GeoFenceSearchResultParser();
                this.f12389u = new AMapLocationClientOption();
                this.f12386r = new AMapLocationClient(this.f12370b);
                this.f12389u.setLocationCacheEnable(true);
                this.f12389u.setNeedAddress(false);
                this.f12386r.setLocationListener(this.f12391w);
                if (this.f12369a == null) {
                    this.f12369a = new ReportUtil();
                }
            } catch (Throwable th3) {
                C2607cm.m12093a(th3, "GeoFenceManger", "initBase");
            }
            this.f12382n = true;
            try {
                if (this.f12372d != null && this.f12371c == null) {
                    createPendingIntent(this.f12372d);
                }
            } catch (Throwable th4) {
                C2607cm.m12093a(th4, "GeoFenceManger", "init 4");
            }
        }
    }

    /* renamed from: f */
    private void m12600f() {
        if (!this.f12393y && this.f12379k != null) {
            boolean z = false;
            if (this.f12387s != null && C2613cu.m11998a(this.f12387s) && C2613cu.m11989b() - this.f12388t < 10000) {
                z = true;
            }
            if (z) {
                m12625a(6, null, 0L);
                m12625a(5, null, 0L);
                return;
            }
            m12627a(7);
            m12625a(7, null, 0L);
        }
    }

    /* renamed from: g */
    private void m12598g() {
        try {
            if (this.f12381m) {
                m12627a(8);
            }
            if (this.f12386r != null) {
                this.f12386r.stopLocation();
            }
            this.f12381m = false;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    final void m12628a() {
        if (this.f12382n) {
            if (this.f12375g != null) {
                this.f12375g.clear();
                this.f12375g = null;
            }
            if (!this.f12383o) {
                synchronized (this.f12377i) {
                    if (this.f12379k != null) {
                        this.f12379k.removeCallbacksAndMessages(null);
                    }
                    this.f12379k = null;
                }
                if (this.f12386r != null) {
                    this.f12386r.stopLocation();
                    this.f12386r.onDestroy();
                }
                this.f12386r = null;
                if (this.f12380l != null) {
                    if (Build.VERSION.SDK_INT >= 18) {
                        this.f12380l.quitSafely();
                    } else {
                        this.f12380l.quit();
                    }
                }
                this.f12380l = null;
                this.f12384p = null;
                synchronized (this.f12394z) {
                    if (this.f12371c != null) {
                        this.f12371c.cancel();
                    }
                    this.f12371c = null;
                }
                synchronized (this.f12378j) {
                    if (this.f12376h != null) {
                        this.f12376h.removeCallbacksAndMessages(null);
                    }
                    this.f12376h = null;
                }
                if (this.f12369a != null) {
                    this.f12369a.m12037b(this.f12370b);
                }
                this.f12381m = false;
                this.f12382n = false;
            }
        }
    }

    /* renamed from: a */
    final void m12627a(int i) {
        try {
            synchronized (this.f12377i) {
                if (this.f12379k != null) {
                    this.f12379k.removeMessages(i);
                }
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "removeActionHandlerMessage");
        }
    }

    /* renamed from: a */
    final void m12626a(int i, Bundle bundle) {
        try {
            synchronized (this.f12378j) {
                if (this.f12376h != null) {
                    Message obtainMessage = this.f12376h.obtainMessage();
                    obtainMessage.what = i;
                    obtainMessage.setData(bundle);
                    this.f12376h.sendMessage(obtainMessage);
                }
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "sendResultHandlerMessage");
        }
    }

    /* renamed from: a */
    final void m12625a(int i, Bundle bundle, long j) {
        try {
            synchronized (this.f12377i) {
                if (this.f12379k != null) {
                    Message obtainMessage = this.f12379k.obtainMessage();
                    obtainMessage.what = i;
                    obtainMessage.setData(bundle);
                    this.f12379k.sendMessageDelayed(obtainMessage, j);
                }
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "sendActionHandlerMessage");
        }
    }

    /* renamed from: a */
    final void m12624a(Bundle bundle) {
        int i = 1;
        if (bundle != null) {
            try {
                i = bundle.getInt("activatesAction", 1);
            } catch (Throwable th) {
                C2607cm.m12093a(th, "GeoFenceManager", "doSetActivatesAction");
                return;
            }
        }
        if (this.f12374f != i) {
            if (this.f12375g != null && !this.f12375g.isEmpty()) {
                Iterator<GeoFence> it2 = this.f12375g.iterator();
                while (it2.hasNext()) {
                    GeoFence next = it2.next();
                    next.setStatus(0);
                    next.setEnterTime(-1L);
                }
            }
            m12600f();
        }
        this.f12374f = i;
    }

    /* renamed from: a */
    final void m12622a(GeoFence geoFence) {
        PendingIntent pendingIntent;
        Context context;
        try {
            synchronized (this.f12394z) {
                if (this.f12370b != null) {
                    if (this.f12371c != null || geoFence.getPendingIntent() != null) {
                        Intent intent = new Intent();
                        intent.putExtras(m12620a(geoFence, geoFence.getFenceId(), geoFence.getCustomId(), geoFence.getStatus(), 0));
                        if (this.f12372d != null) {
                            intent.setAction(this.f12372d);
                        }
                        intent.setPackage(C2627dd.m11855c(this.f12370b));
                        if (geoFence.getPendingIntent() != null) {
                            pendingIntent = geoFence.getPendingIntent();
                            context = this.f12370b;
                        } else {
                            pendingIntent = this.f12371c;
                            context = this.f12370b;
                        }
                        pendingIntent.send(context, 0, intent);
                    }
                }
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "resultTriggerGeoFence");
        }
    }

    /* renamed from: a */
    final void m12619a(AMapLocation aMapLocation) {
        try {
            if (!this.f12393y && this.f12375g != null && !this.f12375g.isEmpty() && aMapLocation != null && aMapLocation.getErrorCode() == 0) {
                Iterator<GeoFence> it2 = this.f12375g.iterator();
                while (it2.hasNext()) {
                    GeoFence next = it2.next();
                    if (next.isAble() && m12609b(aMapLocation, next) && m12621a(next, this.f12374f)) {
                        next.setCurrentLocation(aMapLocation);
                        Bundle bundle = new Bundle();
                        bundle.putParcelable("geoFence", next);
                        m12626a(1001, bundle);
                    }
                }
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "doCheckFence");
        }
    }

    @Override // com.amap.api.fence.GeoFenceManagerBase
    public void addDistrictGeoFence(String str, String str2) {
        try {
            m12602e();
            Bundle bundle = new Bundle();
            bundle.putString("keyWords", str);
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str2);
            m12625a(4, bundle, 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "addDistricetGeoFence");
        }
    }

    @Override // com.amap.api.fence.GeoFenceManagerBase
    public void addKeywordGeoFence(String str, String str2, String str3, int i, String str4) {
        try {
            m12602e();
            if (i <= 0) {
                i = 10;
            }
            if (i > 25) {
                i = 25;
            }
            Bundle bundle = new Bundle();
            bundle.putString("keyWords", str);
            bundle.putString("poiType", str2);
            bundle.putString("city", str3);
            bundle.putInt("searchSize", i);
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str4);
            m12625a(2, bundle, 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "addKeywordGeoFence");
        }
    }

    @Override // com.amap.api.fence.GeoFenceManagerBase
    public void addNearbyGeoFence(String str, String str2, DPoint dPoint, float f, int i, String str3) {
        try {
            m12602e();
            if (f <= 0.0f || f > 50000.0f) {
                f = 3000.0f;
            }
            if (i <= 0) {
                i = 10;
            }
            if (i > 25) {
                i = 25;
            }
            Bundle bundle = new Bundle();
            bundle.putString("keyWords", str);
            bundle.putString("poiType", str2);
            bundle.putParcelable("centerPoint", dPoint);
            bundle.putFloat("aroundRadius", f);
            bundle.putInt("searchSize", i);
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str3);
            m12625a(3, bundle, 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "addNearbyGeoFence");
        }
    }

    @Override // com.amap.api.fence.GeoFenceManagerBase
    public void addPolygonGeoFence(List<DPoint> list, String str) {
        try {
            m12602e();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("pointList", new ArrayList<>(list));
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str);
            m12625a(1, bundle, 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "addPolygonGeoFence");
        }
    }

    @Override // com.amap.api.fence.GeoFenceManagerBase
    public void addRoundGeoFence(DPoint dPoint, float f, String str) {
        try {
            m12602e();
            Bundle bundle = new Bundle();
            bundle.putParcelable("centerPoint", dPoint);
            bundle.putFloat("fenceRadius", f);
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str);
            m12625a(0, bundle, 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "addRoundGeoFence");
        }
    }

    /* renamed from: b */
    final void m12614b() {
        try {
            if (this.f12386r != null) {
                m12598g();
                this.f12389u.setOnceLocation(true);
                this.f12386r.setLocationOption(this.f12389u);
                this.f12386r.startLocation();
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "doStartOnceLocation");
        }
    }

    /* renamed from: b */
    final void m12613b(int i) {
        try {
            if (this.f12370b != null) {
                synchronized (this.f12394z) {
                    if (this.f12371c != null) {
                        Intent intent = new Intent();
                        intent.putExtras(m12620a(null, null, null, 4, i));
                        this.f12371c.send(this.f12370b, 0, intent);
                    }
                }
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "resultRemindLocationError");
        }
    }

    /* renamed from: b */
    final void m12611b(Bundle bundle) {
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            String str = "";
            int i = 1;
            if (bundle != null && !bundle.isEmpty()) {
                DPoint dPoint = (DPoint) bundle.getParcelable("centerPoint");
                str = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
                if (dPoint != null) {
                    if (dPoint.getLatitude() <= 90.0d && dPoint.getLatitude() >= -90.0d && dPoint.getLongitude() <= 180.0d && dPoint.getLongitude() >= -180.0d) {
                        GeoFence a = m12623a(bundle, false);
                        i = m12610b(a);
                        if (i == 0) {
                            arrayList.add(a);
                        }
                    }
                    m12616a("添加围栏失败", 1, "经纬度错误，传入的纬度：" + dPoint.getLatitude() + "传入的经度:" + dPoint.getLongitude(), new String[0]);
                }
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt(MyLocationStyle.ERROR_CODE, i);
            bundle2.putParcelableArrayList("resultList", arrayList);
            bundle2.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str);
            m12626a(AidConstants.EVENT_REQUEST_STARTED, bundle2);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "doAddGeoFenceRound");
        }
    }

    /* renamed from: c */
    final void m12606c() {
        float f;
        try {
            if (!this.f12393y && C2613cu.m11998a(this.f12387s)) {
                AMapLocation aMapLocation = this.f12387s;
                ArrayList<GeoFence> arrayList = this.f12375g;
                if (aMapLocation != null && aMapLocation.getErrorCode() == 0 && arrayList != null && !arrayList.isEmpty()) {
                    DPoint dPoint = new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude());
                    Iterator<GeoFence> it2 = arrayList.iterator();
                    float f2 = Float.MAX_VALUE;
                    while (true) {
                        if (!it2.hasNext()) {
                            f = f2;
                            break;
                        }
                        GeoFence next = it2.next();
                        if (next.isAble()) {
                            float a = C2613cu.m11996a(dPoint, next.getCenter());
                            if (a > next.getMinDis2Center() && a < next.getMaxDis2Center()) {
                                f = 0.0f;
                                break;
                            }
                            if (a > next.getMaxDis2Center()) {
                                f2 = Math.min(f2, a - next.getMaxDis2Center());
                            }
                            if (a < next.getMinDis2Center()) {
                                f2 = Math.min(f2, next.getMinDis2Center() - a);
                            }
                        }
                    }
                } else {
                    f = Float.MAX_VALUE;
                }
                if (f != Float.MAX_VALUE) {
                    if (f < 1000.0f) {
                        m12627a(7);
                        Bundle bundle = new Bundle();
                        bundle.putLong("interval", 2000L);
                        m12625a(8, bundle, 500L);
                    } else if (f < 5000.0f) {
                        m12598g();
                        m12627a(7);
                        m12625a(7, null, 10000L);
                    } else {
                        m12598g();
                        m12627a(7);
                        m12625a(7, null, ((f - 4000.0f) / 100.0f) * 1000.0f);
                    }
                }
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "doCheckLocationPolicy");
        }
    }

    /* renamed from: c */
    final void m12605c(Bundle bundle) {
        GeoFence a;
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            String str = "";
            int i = 1;
            if (bundle != null && !bundle.isEmpty()) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("pointList");
                str = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
                if (parcelableArrayList != null && parcelableArrayList.size() > 2 && (i = m12610b((a = m12623a(bundle, true)))) == 0) {
                    arrayList.add(a);
                }
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str);
            bundle2.putInt(MyLocationStyle.ERROR_CODE, i);
            bundle2.putParcelableArrayList("resultList", arrayList);
            m12626a(AidConstants.EVENT_REQUEST_STARTED, bundle2);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "doAddGeoFencePolygon");
        }
    }

    @Override // com.amap.api.fence.GeoFenceManagerBase
    public PendingIntent createPendingIntent(String str) {
        synchronized (this.f12394z) {
            Intent intent = new Intent(str);
            intent.setPackage(C2627dd.m11855c(this.f12370b));
            this.f12371c = PendingIntent.getBroadcast(this.f12370b, 0, intent, 0);
            this.f12372d = str;
            if (this.f12375g != null && !this.f12375g.isEmpty()) {
                Iterator<GeoFence> it2 = this.f12375g.iterator();
                while (it2.hasNext()) {
                    GeoFence next = it2.next();
                    next.setPendingIntent(this.f12371c);
                    next.setPendingIntentAction(this.f12372d);
                }
            }
        }
        return this.f12371c;
    }

    /* renamed from: d */
    final void m12604d() {
        try {
            m12627a(7);
            m12627a(8);
            if (this.f12386r != null) {
                this.f12386r.stopLocation();
            }
            this.f12381m = false;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "doPauseGeoFence");
        }
    }

    /* renamed from: d */
    final void m12603d(Bundle bundle) {
        m12612b(2, bundle);
    }

    /* renamed from: e */
    final void m12601e(Bundle bundle) {
        m12612b(1, bundle);
    }

    /* renamed from: f */
    final void m12599f(Bundle bundle) {
        m12612b(3, bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
        m12604d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0077, code lost:
        return;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void m12597g(android.os.Bundle r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L_0x0084
            boolean r0 = r6.isEmpty()     // Catch: Throwable -> 0x007c
            if (r0 == 0) goto L_0x000a
            goto L_0x0084
        L_0x000a:
            java.lang.String r0 = "fid"
            java.lang.String r0 = r6.getString(r0)     // Catch: Throwable -> 0x007c
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: Throwable -> 0x007c
            if (r1 == 0) goto L_0x0017
            return
        L_0x0017:
            java.lang.String r1 = "ab"
            r2 = 1
            boolean r6 = r6.getBoolean(r1, r2)     // Catch: Throwable -> 0x007c
            java.util.ArrayList<com.amap.api.fence.GeoFence> r1 = r5.f12375g     // Catch: Throwable -> 0x007c
            if (r1 == 0) goto L_0x0049
            java.util.ArrayList<com.amap.api.fence.GeoFence> r1 = r5.f12375g     // Catch: Throwable -> 0x007c
            boolean r1 = r1.isEmpty()     // Catch: Throwable -> 0x007c
            if (r1 != 0) goto L_0x0049
            java.util.ArrayList<com.amap.api.fence.GeoFence> r1 = r5.f12375g     // Catch: Throwable -> 0x007c
            java.util.Iterator r1 = r1.iterator()     // Catch: Throwable -> 0x007c
        L_0x0030:
            boolean r3 = r1.hasNext()     // Catch: Throwable -> 0x007c
            if (r3 == 0) goto L_0x0049
            java.lang.Object r3 = r1.next()     // Catch: Throwable -> 0x007c
            com.amap.api.fence.GeoFence r3 = (com.amap.api.fence.GeoFence) r3     // Catch: Throwable -> 0x007c
            java.lang.String r4 = r3.getFenceId()     // Catch: Throwable -> 0x007c
            boolean r4 = r4.equals(r0)     // Catch: Throwable -> 0x007c
            if (r4 == 0) goto L_0x0030
            r3.setAble(r6)     // Catch: Throwable -> 0x007c
        L_0x0049:
            if (r6 != 0) goto L_0x0078
            java.util.ArrayList<com.amap.api.fence.GeoFence> r6 = r5.f12375g     // Catch: Throwable -> 0x007c
            if (r6 == 0) goto L_0x0072
            java.util.ArrayList<com.amap.api.fence.GeoFence> r6 = r5.f12375g     // Catch: Throwable -> 0x007c
            boolean r6 = r6.isEmpty()     // Catch: Throwable -> 0x007c
            if (r6 == 0) goto L_0x0058
            goto L_0x0072
        L_0x0058:
            java.util.ArrayList<com.amap.api.fence.GeoFence> r6 = r5.f12375g     // Catch: Throwable -> 0x007c
            java.util.Iterator r6 = r6.iterator()     // Catch: Throwable -> 0x007c
        L_0x005e:
            boolean r0 = r6.hasNext()     // Catch: Throwable -> 0x007c
            if (r0 == 0) goto L_0x0072
            java.lang.Object r0 = r6.next()     // Catch: Throwable -> 0x007c
            com.amap.api.fence.GeoFence r0 = (com.amap.api.fence.GeoFence) r0     // Catch: Throwable -> 0x007c
            boolean r0 = r0.isAble()     // Catch: Throwable -> 0x007c
            if (r0 == 0) goto L_0x005e
            r6 = 0
            r2 = 0
        L_0x0072:
            if (r2 == 0) goto L_0x007b
            r5.m12604d()     // Catch: Throwable -> 0x007c
            return
        L_0x0078:
            r5.m12600f()     // Catch: Throwable -> 0x007c
        L_0x007b:
            return
        L_0x007c:
            r6 = move-exception
            java.lang.String r0 = "GeoFenceManager"
            java.lang.String r1 = "doSetGeoFenceAble"
            com.p232b.C2607cm.m12093a(r6, r0, r1)
        L_0x0084:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.GeoFenceManager.m12597g(android.os.Bundle):void");
    }

    @Override // com.amap.api.fence.GeoFenceManagerBase
    public List<GeoFence> getAllGeoFence() {
        try {
            if (this.f12375g == null) {
                this.f12375g = new ArrayList<>();
            }
            return (ArrayList) this.f12375g.clone();
        } catch (Throwable unused) {
            return new ArrayList();
        }
    }

    /* renamed from: h */
    final void m12596h(Bundle bundle) {
        try {
            if (this.f12375g != null) {
                GeoFence geoFence = (GeoFence) bundle.getParcelable("fc");
                if (this.f12375g.contains(geoFence)) {
                    this.f12375g.remove(geoFence);
                }
                if (this.f12375g.size() <= 0) {
                    m12628a();
                } else {
                    m12600f();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: i */
    final void m12595i(Bundle bundle) {
        if (bundle != null) {
            try {
                if (!bundle.isEmpty()) {
                    int i = bundle.getInt(MyLocationStyle.ERROR_CODE);
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList("resultList");
                    if (parcelableArrayList == null) {
                        parcelableArrayList = new ArrayList();
                    }
                    String string = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
                    if (string == null) {
                        string = "";
                    }
                    if (this.f12373e != null) {
                        this.f12373e.onGeoFenceCreateFinished((ArrayList) parcelableArrayList.clone(), i, string);
                    }
                    if (i == 0) {
                        m12600f();
                    }
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "GeoFenceManager", "resultAddGeoFenceFinished");
            }
        }
    }

    @Override // com.amap.api.fence.GeoFenceManagerBase
    public boolean isPause() {
        return this.f12393y;
    }

    /* renamed from: j */
    final void m12594j(Bundle bundle) {
        try {
            if (this.f12386r != null) {
                long j = 2000;
                if (bundle != null && !bundle.isEmpty()) {
                    j = bundle.getLong("interval", 2000L);
                }
                this.f12389u.setOnceLocation(false);
                this.f12389u.setInterval(j);
                this.f12386r.setLocationOption(this.f12389u);
                if (!this.f12381m) {
                    this.f12386r.stopLocation();
                    this.f12386r.startLocation();
                    this.f12381m = true;
                }
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "doStartContinueLocation");
        }
    }

    @Override // com.amap.api.fence.GeoFenceManagerBase
    public void pauseGeoFence() {
        try {
            m12602e();
            this.f12393y = true;
            m12625a(13, null, 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "pauseGeoFence");
        }
    }

    @Override // com.amap.api.fence.GeoFenceManagerBase
    public void removeGeoFence() {
        try {
            this.f12383o = false;
            m12625a(10, null, 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "removeGeoFence");
        }
    }

    @Override // com.amap.api.fence.GeoFenceManagerBase
    public boolean removeGeoFence(GeoFence geoFence) {
        try {
            if (this.f12375g != null && !this.f12375g.isEmpty()) {
                if (!this.f12375g.contains(geoFence)) {
                    return false;
                }
                if (this.f12375g.size() == 1) {
                    this.f12383o = false;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable("fc", geoFence);
                m12625a(11, bundle, 0L);
                return true;
            }
            this.f12383o = false;
            m12625a(10, null, 0L);
            return true;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "removeGeoFence(GeoFence)");
            return false;
        }
    }

    @Override // com.amap.api.fence.GeoFenceManagerBase
    public void resumeGeoFence() {
        try {
            m12602e();
            if (this.f12393y) {
                this.f12393y = false;
                m12600f();
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "resumeGeoFence");
        }
    }

    @Override // com.amap.api.fence.GeoFenceManagerBase
    public void setActivateAction(int i) {
        try {
            m12602e();
            if (i > 7 || i <= 0) {
                i = 1;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("activatesAction", i);
            m12625a(9, bundle, 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "setActivateAction");
        }
    }

    @Override // com.amap.api.fence.GeoFenceManagerBase
    public void setGeoFenceAble(String str, boolean z) {
        try {
            m12602e();
            Bundle bundle = new Bundle();
            bundle.putString("fid", str);
            bundle.putBoolean("ab", z);
            m12625a(12, bundle, 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceManager", "setGeoFenceAble");
        }
    }

    @Override // com.amap.api.fence.GeoFenceManagerBase
    public void setGeoFenceListener(GeoFenceListener geoFenceListener) {
        try {
            this.f12373e = geoFenceListener;
        } catch (Throwable unused) {
        }
    }
}
