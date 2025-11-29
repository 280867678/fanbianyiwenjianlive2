package com.amap.api.p213a.p214a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.HandlerThread;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.NeighboringCellInfo;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.util.ArrayList;
import java.util.List;

@SuppressLint({"NewApi"})
/* renamed from: com.amap.api.a.a.ku */
/* loaded from: classes.dex */
public final class CgiManager {

    /* renamed from: c */
    TelephonyManager f10499c;

    /* renamed from: e */
    CellLocation f10501e;

    /* renamed from: l */
    private Context f10508l;

    /* renamed from: p */
    private CellAgeEstimator f10512p;

    /* renamed from: q */
    private Object f10513q;

    /* renamed from: a */
    int f10497a = 0;

    /* renamed from: b */
    ArrayList<Cgi> f10498b = new ArrayList<>();

    /* renamed from: m */
    private String f10509m = null;

    /* renamed from: n */
    private ArrayList<Cgi> f10510n = new ArrayList<>();

    /* renamed from: o */
    private int f10511o = -113;

    /* renamed from: d */
    long f10500d = 0;

    /* renamed from: r */
    private int f10514r = 0;

    /* renamed from: s */
    private long f10515s = 0;

    /* renamed from: f */
    boolean f10502f = false;

    /* renamed from: g */
    PhoneStateListener f10503g = null;

    /* renamed from: h */
    String f10504h = null;

    /* renamed from: i */
    boolean f10505i = false;

    /* renamed from: j */
    StringBuilder f10506j = null;

    /* renamed from: k */
    HandlerThread f10507k = null;

    /* renamed from: t */
    private boolean f10516t = false;

    /* renamed from: u */
    private Object f10517u = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CgiManager.java */
    /* renamed from: com.amap.api.a.a.ku$a */
    /* loaded from: classes.dex */
    public class HandlerThreadC2182a extends HandlerThread {
        public HandlerThreadC2182a(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        protected final void onLooperPrepared() {
            try {
                super.onLooperPrepared();
                synchronized (CgiManager.this.f10517u) {
                    if (!CgiManager.this.f10516t) {
                        CgiManager.this.m14194k();
                    }
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                try {
                    super.run();
                } catch (Throwable unused) {
                    CgiManager.this.f10499c.listen(CgiManager.this.f10503g, 0);
                    CgiManager.this.f10503g = null;
                    quit();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public CgiManager(Context context) {
        this.f10499c = null;
        this.f10512p = null;
        this.f10508l = context;
        if (this.f10499c == null) {
            this.f10499c = (TelephonyManager) C2187le.m14104a(this.f10508l, "phone");
        }
        m14195j();
        this.f10512p = new CellAgeEstimator();
    }

    /* renamed from: a */
    private CellLocation m14214a(Object obj, String str, Object... objArr) {
        CellLocation cellLocation;
        if (obj == null) {
            return null;
        }
        try {
            Object a = Reflect.m14125a(obj, str, objArr);
            cellLocation = a != null ? (CellLocation) a : null;
        } catch (Throwable unused) {
        }
        if (m14210b(cellLocation)) {
            return cellLocation;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.amap.api.a.a.kt] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Unknown variable types count: 1 */
    @android.annotation.SuppressLint({"NewApi"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.telephony.CellLocation m14213a(java.util.List<android.telephony.CellInfo> r11) {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L_0x00ae
            boolean r1 = r11.isEmpty()
            if (r1 == 0) goto L_0x000b
            goto L_0x00ae
        L_0x000b:
            r1 = 0
        L_0x000c:
            int r2 = r11.size()
            if (r1 >= r2) goto L_0x0079
            java.lang.Object r2 = r11.get(r1)
            android.telephony.CellInfo r2 = (android.telephony.CellInfo) r2
            if (r2 == 0) goto L_0x0076
            boolean r3 = r2.isRegistered()     // Catch: Throwable -> 0x0076
            boolean r4 = r2 instanceof android.telephony.CellInfoCdma     // Catch: Throwable -> 0x0076
            if (r4 == 0) goto L_0x0034
            android.telephony.CellInfoCdma r2 = (android.telephony.CellInfoCdma) r2     // Catch: Throwable -> 0x0076
            android.telephony.CellIdentityCdma r4 = r2.getCellIdentity()     // Catch: Throwable -> 0x0076
            boolean r4 = m14228a(r4)     // Catch: Throwable -> 0x0076
            if (r4 != 0) goto L_0x002f
            goto L_0x0076
        L_0x002f:
            com.amap.api.a.a.kt r11 = r10.m14224a(r2, r3)     // Catch: Throwable -> 0x0076
            goto L_0x007a
        L_0x0034:
            boolean r4 = r2 instanceof android.telephony.CellInfoGsm     // Catch: Throwable -> 0x0076
            if (r4 == 0) goto L_0x004a
            android.telephony.CellInfoGsm r2 = (android.telephony.CellInfoGsm) r2     // Catch: Throwable -> 0x0076
            android.telephony.CellIdentityGsm r4 = r2.getCellIdentity()     // Catch: Throwable -> 0x0076
            boolean r4 = m14227a(r4)     // Catch: Throwable -> 0x0076
            if (r4 != 0) goto L_0x0045
            goto L_0x0076
        L_0x0045:
            com.amap.api.a.a.kt r11 = m14223a(r2, r3)     // Catch: Throwable -> 0x0076
            goto L_0x007a
        L_0x004a:
            boolean r4 = r2 instanceof android.telephony.CellInfoWcdma     // Catch: Throwable -> 0x0076
            if (r4 == 0) goto L_0x0060
            android.telephony.CellInfoWcdma r2 = (android.telephony.CellInfoWcdma) r2     // Catch: Throwable -> 0x0076
            android.telephony.CellIdentityWcdma r4 = r2.getCellIdentity()     // Catch: Throwable -> 0x0076
            boolean r4 = m14225a(r4)     // Catch: Throwable -> 0x0076
            if (r4 != 0) goto L_0x005b
            goto L_0x0076
        L_0x005b:
            com.amap.api.a.a.kt r11 = m14221a(r2, r3)     // Catch: Throwable -> 0x0076
            goto L_0x007a
        L_0x0060:
            boolean r4 = r2 instanceof android.telephony.CellInfoLte     // Catch: Throwable -> 0x0076
            if (r4 == 0) goto L_0x0079
            android.telephony.CellInfoLte r2 = (android.telephony.CellInfoLte) r2     // Catch: Throwable -> 0x0076
            android.telephony.CellIdentityLte r4 = r2.getCellIdentity()     // Catch: Throwable -> 0x0076
            boolean r4 = m14226a(r4)     // Catch: Throwable -> 0x0076
            if (r4 != 0) goto L_0x0071
            goto L_0x0076
        L_0x0071:
            com.amap.api.a.a.kt r11 = m14222a(r2, r3)     // Catch: Throwable -> 0x0076
            goto L_0x007a
        L_0x0076:
            int r1 = r1 + 1
            goto L_0x000c
        L_0x0079:
            r11 = r0
        L_0x007a:
            if (r11 == 0) goto L_0x00a6
            int r1 = r11.f10492k     // Catch: Throwable -> 0x00a4
            r2 = 2
            if (r1 != r2) goto L_0x0097
            android.telephony.cdma.CdmaCellLocation r1 = new android.telephony.cdma.CdmaCellLocation     // Catch: Throwable -> 0x00a4
            r1.<init>()     // Catch: Throwable -> 0x00a4
            int r4 = r11.f10490i     // Catch: Throwable -> 0x0095
            int r5 = r11.f10486e     // Catch: Throwable -> 0x0095
            int r6 = r11.f10487f     // Catch: Throwable -> 0x0095
            int r7 = r11.f10488g     // Catch: Throwable -> 0x0095
            int r8 = r11.f10489h     // Catch: Throwable -> 0x0095
            r3 = r1
            r3.setCellLocationData(r4, r5, r6, r7, r8)     // Catch: Throwable -> 0x0095
            goto L_0x00aa
        L_0x0095:
            goto L_0x00aa
        L_0x0097:
            android.telephony.gsm.GsmCellLocation r1 = new android.telephony.gsm.GsmCellLocation     // Catch: Throwable -> 0x00a4
            r1.<init>()     // Catch: Throwable -> 0x00a4
            int r2 = r11.f10484c     // Catch: Throwable -> 0x00a7
            int r11 = r11.f10485d     // Catch: Throwable -> 0x00a7
            r1.setLacAndCid(r2, r11)     // Catch: Throwable -> 0x00a7
            goto L_0x00a7
        L_0x00a4:
            r1 = r0
            goto L_0x00aa
        L_0x00a6:
            r1 = r0
        L_0x00a7:
            r9 = r1
            r1 = r0
            r0 = r9
        L_0x00aa:
            if (r1 != 0) goto L_0x00ad
            return r0
        L_0x00ad:
            return r1
        L_0x00ae:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.CgiManager.m14213a(java.util.List):android.telephony.CellLocation");
    }

    /* renamed from: a */
    private static Cgi m14229a(int i, boolean z, int i2, int i3, int i4, int i5, int i6) {
        Cgi ktVar = new Cgi(i, z);
        ktVar.f10482a = i2;
        ktVar.f10483b = i3;
        ktVar.f10484c = i4;
        ktVar.f10485d = i5;
        ktVar.f10491j = i6;
        return ktVar;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private Cgi m14224a(CellInfoCdma cellInfoCdma, boolean z) {
        int i;
        int i2;
        CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
        String[] a = C2187le.m14102a(this.f10499c);
        try {
            i2 = Integer.parseInt(a[0]);
        } catch (Throwable unused) {
            i2 = 0;
        }
        try {
            i = Integer.parseInt(a[1]);
            i2 = i2;
        } catch (Throwable unused2) {
            i = 0;
            Cgi a2 = m14229a(2, z, i2, i, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
            a2.f10488g = cellIdentity.getSystemId();
            a2.f10489h = cellIdentity.getNetworkId();
            a2.f10490i = cellIdentity.getBasestationId();
            a2.f10486e = cellIdentity.getLatitude();
            a2.f10487f = cellIdentity.getLongitude();
            return a2;
        }
        Cgi a22 = m14229a(2, z, i2, i, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
        a22.f10488g = cellIdentity.getSystemId();
        a22.f10489h = cellIdentity.getNetworkId();
        a22.f10490i = cellIdentity.getBasestationId();
        a22.f10486e = cellIdentity.getLatitude();
        a22.f10487f = cellIdentity.getLongitude();
        return a22;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static Cgi m14223a(CellInfoGsm cellInfoGsm, boolean z) {
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        return m14229a(1, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoGsm.getCellSignalStrength().getDbm());
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static Cgi m14222a(CellInfoLte cellInfoLte, boolean z) {
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        return m14229a(3, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getTac(), cellIdentity.getCi(), cellInfoLte.getCellSignalStrength().getDbm());
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static Cgi m14221a(CellInfoWcdma cellInfoWcdma, boolean z) {
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        return m14229a(4, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoWcdma.getCellSignalStrength().getDbm());
    }

    /* renamed from: a */
    private static Cgi m14218a(NeighboringCellInfo neighboringCellInfo, String[] strArr) {
        try {
            Cgi ktVar = new Cgi(1, false);
            ktVar.f10482a = Integer.parseInt(strArr[0]);
            ktVar.f10483b = Integer.parseInt(strArr[1]);
            ktVar.f10484c = Reflect.m14122b(neighboringCellInfo, "getLac", new Object[0]);
            ktVar.f10485d = neighboringCellInfo.getCid();
            ktVar.f10491j = C2187le.m14108a(neighboringCellInfo.getRssi());
            return ktVar;
        } catch (Throwable th) {
            C2184lb.m14130a(th, "CgiManager", "getGsm");
            return null;
        }
    }

    /* renamed from: a */
    private void m14219a(CellLocation cellLocation, String[] strArr) {
        Cgi a;
        if (!(cellLocation == null || this.f10499c == null)) {
            this.f10498b.clear();
            if (m14210b(cellLocation)) {
                this.f10497a = 1;
                this.f10498b.add(m14204c(cellLocation, strArr));
                List<NeighboringCellInfo> neighboringCellInfo = this.f10499c.getNeighboringCellInfo();
                if (!(neighboringCellInfo == null || neighboringCellInfo.isEmpty())) {
                    for (NeighboringCellInfo neighboringCellInfo2 : neighboringCellInfo) {
                        if (neighboringCellInfo2 != null && m14230a(neighboringCellInfo2.getLac(), neighboringCellInfo2.getCid()) && (a = m14218a(neighboringCellInfo2, strArr)) != null && !this.f10498b.contains(a)) {
                            this.f10498b.add(a);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m14231a(int i) {
        return i > 0 && i <= 15;
    }

    /* renamed from: a */
    private static boolean m14230a(int i, int i2) {
        return (i == -1 || i == 0 || i > 65535 || i2 == -1 || i2 == 0 || i2 == 65535 || i2 >= 268435455) ? false : true;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static boolean m14228a(CellIdentityCdma cellIdentityCdma) {
        return cellIdentityCdma != null && cellIdentityCdma.getSystemId() > 0 && cellIdentityCdma.getNetworkId() >= 0 && cellIdentityCdma.getBasestationId() >= 0;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static boolean m14227a(CellIdentityGsm cellIdentityGsm) {
        return cellIdentityGsm != null && m14206c(cellIdentityGsm.getLac()) && m14201d(cellIdentityGsm.getCid());
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static boolean m14226a(CellIdentityLte cellIdentityLte) {
        return cellIdentityLte != null && m14206c(cellIdentityLte.getTac()) && m14201d(cellIdentityLte.getCi());
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static boolean m14225a(CellIdentityWcdma cellIdentityWcdma) {
        return cellIdentityWcdma != null && m14206c(cellIdentityWcdma.getLac()) && m14201d(cellIdentityWcdma.getCid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m14211b(int i) {
        if (i == -113) {
            this.f10511o = -113;
            return;
        }
        this.f10511o = i;
        switch (this.f10497a) {
            case 1:
            case 2:
                ArrayList<Cgi> arrayList = this.f10498b;
                if (arrayList != null && !arrayList.isEmpty()) {
                    try {
                        this.f10498b.get(0).f10491j = this.f10511o;
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                } else {
                    return;
                }
            default:
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f A[RETURN] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m14209b(android.telephony.CellLocation r5, java.lang.String[] r6) {
        /*
            r4 = this;
            if (r5 != 0) goto L_0x0003
            return
        L_0x0003:
            java.util.ArrayList<com.amap.api.a.a.kt> r0 = r4.f10498b
            r0.clear()
            int r0 = com.amap.api.p213a.p214a.C2187le.m14089c()
            r1 = 5
            if (r0 >= r1) goto L_0x0010
            return
        L_0x0010:
            java.lang.Object r0 = r4.f10513q     // Catch: Throwable -> 0x00c8
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0040
            java.lang.Class r0 = r5.getClass()     // Catch: Throwable -> 0x003c
            java.lang.String r3 = "mGsmCellLoc"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r3)     // Catch: Throwable -> 0x003c
            boolean r3 = r0.isAccessible()     // Catch: Throwable -> 0x003c
            if (r3 != 0) goto L_0x0029
            r0.setAccessible(r1)     // Catch: Throwable -> 0x003c
        L_0x0029:
            java.lang.Object r0 = r0.get(r5)     // Catch: Throwable -> 0x003c
            android.telephony.gsm.GsmCellLocation r0 = (android.telephony.gsm.GsmCellLocation) r0     // Catch: Throwable -> 0x003c
            if (r0 == 0) goto L_0x003c
            boolean r3 = r4.m14210b(r0)     // Catch: Throwable -> 0x003c
            if (r3 == 0) goto L_0x003c
            r4.m14219a(r0, r6)     // Catch: Throwable -> 0x003c
            r0 = 1
            goto L_0x003d
        L_0x003c:
            r0 = 0
        L_0x003d:
            if (r0 == 0) goto L_0x0040
            return
        L_0x0040:
            boolean r0 = r4.m14210b(r5)     // Catch: Throwable -> 0x00c8
            if (r0 != 0) goto L_0x0047
            return
        L_0x0047:
            r0 = 2
            r4.f10497a = r0     // Catch: Throwable -> 0x00c8
            com.amap.api.a.a.kt r3 = new com.amap.api.a.a.kt     // Catch: Throwable -> 0x00c8
            r3.<init>(r0, r1)     // Catch: Throwable -> 0x00c8
            r0 = r6[r2]     // Catch: Throwable -> 0x00c8
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: Throwable -> 0x00c8
            r3.f10482a = r0     // Catch: Throwable -> 0x00c8
            r6 = r6[r1]     // Catch: Throwable -> 0x00c8
            int r6 = java.lang.Integer.parseInt(r6)     // Catch: Throwable -> 0x00c8
            r3.f10483b = r6     // Catch: Throwable -> 0x00c8
            java.lang.String r6 = "getSystemId"
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: Throwable -> 0x00c8
            int r6 = com.amap.api.p213a.p214a.Reflect.m14122b(r5, r6, r0)     // Catch: Throwable -> 0x00c8
            r3.f10488g = r6     // Catch: Throwable -> 0x00c8
            java.lang.String r6 = "getNetworkId"
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: Throwable -> 0x00c8
            int r6 = com.amap.api.p213a.p214a.Reflect.m14122b(r5, r6, r0)     // Catch: Throwable -> 0x00c8
            r3.f10489h = r6     // Catch: Throwable -> 0x00c8
            java.lang.String r6 = "getBaseStationId"
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: Throwable -> 0x00c8
            int r6 = com.amap.api.p213a.p214a.Reflect.m14122b(r5, r6, r0)     // Catch: Throwable -> 0x00c8
            r3.f10490i = r6     // Catch: Throwable -> 0x00c8
            int r6 = r4.f10511o     // Catch: Throwable -> 0x00c8
            r3.f10491j = r6     // Catch: Throwable -> 0x00c8
            java.lang.String r6 = "getBaseStationLatitude"
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: Throwable -> 0x00c8
            int r6 = com.amap.api.p213a.p214a.Reflect.m14122b(r5, r6, r0)     // Catch: Throwable -> 0x00c8
            r3.f10486e = r6     // Catch: Throwable -> 0x00c8
            java.lang.String r6 = "getBaseStationLongitude"
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: Throwable -> 0x00c8
            int r5 = com.amap.api.p213a.p214a.Reflect.m14122b(r5, r6, r0)     // Catch: Throwable -> 0x00c8
            r3.f10487f = r5     // Catch: Throwable -> 0x00c8
            int r5 = r3.f10486e     // Catch: Throwable -> 0x00c8
            int r6 = r3.f10487f     // Catch: Throwable -> 0x00c8
            if (r5 != r6) goto L_0x00a0
            int r5 = r3.f10486e     // Catch: Throwable -> 0x00c8
            if (r5 <= 0) goto L_0x00a0
            goto L_0x00a1
        L_0x00a0:
            r1 = 0
        L_0x00a1:
            int r5 = r3.f10486e     // Catch: Throwable -> 0x00c8
            if (r5 < 0) goto L_0x00b6
            int r5 = r3.f10487f     // Catch: Throwable -> 0x00c8
            if (r5 < 0) goto L_0x00b6
            int r5 = r3.f10486e     // Catch: Throwable -> 0x00c8
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L_0x00b6
            int r5 = r3.f10487f     // Catch: Throwable -> 0x00c8
            if (r5 == r6) goto L_0x00b6
            if (r1 == 0) goto L_0x00ba
        L_0x00b6:
            r3.f10486e = r2     // Catch: Throwable -> 0x00c8
            r3.f10487f = r2     // Catch: Throwable -> 0x00c8
        L_0x00ba:
            java.util.ArrayList<com.amap.api.a.a.kt> r5 = r4.f10498b     // Catch: Throwable -> 0x00c8
            boolean r5 = r5.contains(r3)     // Catch: Throwable -> 0x00c8
            if (r5 != 0) goto L_0x00c7
            java.util.ArrayList<com.amap.api.a.a.kt> r5 = r4.f10498b     // Catch: Throwable -> 0x00c8
            r5.add(r3)     // Catch: Throwable -> 0x00c8
        L_0x00c7:
            return
        L_0x00c8:
            r5 = move-exception
            java.lang.String r6 = "CgiManager"
            java.lang.String r0 = "hdlCdmaLocChange"
            com.amap.api.p213a.p214a.C2184lb.m14130a(r5, r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.CgiManager.m14209b(android.telephony.CellLocation, java.lang.String[]):void");
    }

    /* renamed from: b */
    private boolean m14210b(CellLocation cellLocation) {
        boolean a = m14220a(cellLocation);
        if (!a) {
            this.f10497a = 0;
        }
        return a;
    }

    /* renamed from: c */
    private int m14205c(CellLocation cellLocation) {
        if (this.f10505i || cellLocation == null) {
            return 0;
        }
        if (cellLocation instanceof GsmCellLocation) {
            return 1;
        }
        try {
            Class.forName("android.telephony.cdma.CdmaCellLocation");
            return 2;
        } catch (Throwable th) {
            C2184lb.m14130a(th, "Utils", "getCellLocT");
            return 0;
        }
    }

    /* renamed from: c */
    private Cgi m14204c(CellLocation cellLocation, String[] strArr) {
        GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
        Cgi ktVar = new Cgi(1, true);
        ktVar.f10482a = C2187le.m14084d(strArr[0]);
        ktVar.f10483b = C2187le.m14084d(strArr[1]);
        ktVar.f10484c = gsmCellLocation.getLac();
        ktVar.f10485d = gsmCellLocation.getCid();
        ktVar.f10491j = this.f10511o;
        return ktVar;
    }

    /* renamed from: c */
    private static boolean m14206c(int i) {
        return (i == -1 || i == 0 || i > 65535) ? false : true;
    }

    /* renamed from: d */
    private static boolean m14201d(int i) {
        return (i == -1 || i == 0 || i == 65535 || i >= 268435455) ? false : true;
    }

    /* renamed from: j */
    private void m14195j() {
        Object a;
        TelephonyManager telephonyManager = this.f10499c;
        if (telephonyManager != null) {
            try {
                CellLocation cellLocation = telephonyManager.getCellLocation();
                Context context = this.f10508l;
                this.f10497a = m14205c(cellLocation);
            } catch (SecurityException e) {
                this.f10504h = e.getMessage();
            } catch (Throwable th) {
                this.f10504h = null;
                C2184lb.m14130a(th, "CgiManager", "CgiManager");
                this.f10497a = 0;
            }
            try {
                this.f10514r = m14184u();
                switch (this.f10514r) {
                    case 1:
                        a = C2187le.m14104a(this.f10508l, "phone_msim");
                        break;
                    case 2:
                        a = C2187le.m14104a(this.f10508l, "phone2");
                        break;
                    default:
                        a = C2187le.m14104a(this.f10508l, "phone2");
                        break;
                }
                this.f10513q = a;
            } catch (Throwable unused) {
            }
            if (this.f10507k == null) {
                this.f10507k = new HandlerThreadC2182a("listenerPhoneStateThread");
                this.f10507k.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m14194k() {
        int i;
        this.f10503g = new PhoneStateListener() { // from class: com.amap.api.a.a.ku.1
            @Override // android.telephony.PhoneStateListener
            public final void onCellLocationChanged(CellLocation cellLocation) {
                try {
                    if (CgiManager.this.m14220a(cellLocation)) {
                        CgiManager.this.f10501e = cellLocation;
                        CgiManager.this.f10502f = true;
                        CgiManager.this.f10515s = C2187le.m14097b();
                    }
                } catch (Throwable unused) {
                }
            }

            @Override // android.telephony.PhoneStateListener
            public final void onServiceStateChanged(ServiceState serviceState) {
                try {
                    switch (serviceState.getState()) {
                        case 0:
                            CgiManager.this.m14199f();
                            return;
                        case 1:
                            CgiManager.this.m14197h();
                            return;
                        default:
                            return;
                    }
                } catch (Throwable unused) {
                }
            }

            @Override // android.telephony.PhoneStateListener
            public final void onSignalStrengthChanged(int i2) {
                int i3 = -113;
                try {
                    switch (CgiManager.this.f10497a) {
                        case 1:
                        case 2:
                            i3 = C2187le.m14108a(i2);
                            break;
                    }
                    CgiManager.this.m14211b(i3);
                } catch (Throwable unused) {
                }
            }

            @Override // android.telephony.PhoneStateListener
            public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
                if (signalStrength != null) {
                    int i2 = -113;
                    try {
                        switch (CgiManager.this.f10497a) {
                            case 1:
                                i2 = C2187le.m14108a(signalStrength.getGsmSignalStrength());
                                break;
                            case 2:
                                i2 = signalStrength.getCdmaDbm();
                                break;
                        }
                        CgiManager.this.m14211b(i2);
                    } catch (Throwable unused) {
                    }
                }
            }
        };
        try {
            i = Reflect.m14121b("android.telephony.PhoneStateListener", C2187le.m14089c() < 7 ? "LISTEN_SIGNAL_STRENGTH" : "LISTEN_SIGNAL_STRENGTHS");
        } catch (Throwable unused) {
            i = 0;
        }
        if (i == 0) {
            try {
                this.f10499c.listen(this.f10503g, 16);
            } catch (Throwable unused2) {
            }
        } else {
            try {
                this.f10499c.listen(this.f10503g, i | 16);
            } catch (Throwable unused3) {
            }
        }
    }

    /* renamed from: l */
    private CellLocation m14193l() {
        TelephonyManager telephonyManager = this.f10499c;
        if (telephonyManager != null) {
            try {
                CellLocation cellLocation = telephonyManager.getCellLocation();
                this.f10504h = null;
                if (m14210b(cellLocation)) {
                    this.f10501e = cellLocation;
                    return cellLocation;
                }
            } catch (SecurityException e) {
                this.f10504h = e.getMessage();
            } catch (Throwable th) {
                this.f10504h = null;
                C2184lb.m14130a(th, "CgiManager", "getCellLocation");
            }
        }
        return null;
    }

    /* renamed from: m */
    private boolean m14192m() {
        return !this.f10505i && C2187le.m14097b() - this.f10500d >= 10000;
    }

    /* renamed from: n */
    private void m14191n() {
        m14197h();
    }

    /* renamed from: o */
    private void m14190o() {
        switch (m14202d()) {
            case 1:
                if (this.f10498b.isEmpty()) {
                    this.f10497a = 0;
                    return;
                }
                return;
            case 2:
                if (this.f10498b.isEmpty()) {
                    this.f10497a = 0;
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: p */
    private void m14189p() {
        if (!this.f10505i && this.f10499c != null) {
            CellLocation q = m14188q();
            if (!m14210b(q)) {
                q = m14187r();
            }
            if (m14210b(q)) {
                this.f10501e = q;
                this.f10515s = C2187le.m14097b();
            } else if (C2187le.m14097b() - this.f10515s > JConstants.MIN) {
                this.f10501e = null;
                this.f10498b.clear();
                this.f10510n.clear();
            }
        }
        if (!this.f10502f) {
            CellLocation cellLocation = this.f10501e;
        }
        this.f10502f = true;
        if (m14210b(this.f10501e)) {
            String[] a = C2187le.m14102a(this.f10499c);
            CellLocation cellLocation2 = this.f10501e;
            Context context = this.f10508l;
            switch (m14205c(cellLocation2)) {
                case 1:
                    m14219a(this.f10501e, a);
                    break;
                case 2:
                    m14209b(this.f10501e, a);
                    break;
            }
        }
        try {
            if (C2187le.m14089c() >= 18) {
                m14185t();
            }
        } catch (Throwable unused) {
        }
        TelephonyManager telephonyManager = this.f10499c;
        if (telephonyManager != null) {
            this.f10509m = telephonyManager.getNetworkOperator();
            if (!TextUtils.isEmpty(this.f10509m)) {
                this.f10497a |= 8;
            }
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: q */
    private CellLocation m14188q() {
        TelephonyManager telephonyManager = this.f10499c;
        CellLocation cellLocation = null;
        if (telephonyManager == null) {
            return null;
        }
        CellLocation l = m14193l();
        if (m14210b(l)) {
            return l;
        }
        if (C2187le.m14089c() >= 18) {
            try {
                cellLocation = m14213a(telephonyManager.getAllCellInfo());
            } catch (SecurityException e) {
                this.f10504h = e.getMessage();
            }
        }
        if (cellLocation != null) {
            return cellLocation;
        }
        CellLocation a = m14214a(telephonyManager, "getCellLocationExt", 1);
        if (a != null) {
            return a;
        }
        CellLocation a2 = m14214a(telephonyManager, "getCellLocationGemini", 1);
        if (a2 != null) {
        }
        return a2;
    }

    /* renamed from: r */
    private CellLocation m14187r() {
        Object obj = this.f10513q;
        CellLocation cellLocation = null;
        if (obj == null) {
            return null;
        }
        try {
            Class<?> s = m14186s();
            if (s.isInstance(obj)) {
                Object cast = s.cast(obj);
                CellLocation a = m14214a(cast, "getCellLocation", new Object[0]);
                if (a != null) {
                    return a;
                }
                CellLocation a2 = m14214a(cast, "getCellLocation", 1);
                if (a2 != null) {
                    return a2;
                }
                CellLocation a3 = m14214a(cast, "getCellLocationGemini", 1);
                if (a3 != null) {
                    return a3;
                }
                cellLocation = m14214a(cast, "getAllCellInfo", 1);
                if (cellLocation != null) {
                    return cellLocation;
                }
            }
        } catch (Throwable th) {
            C2184lb.m14130a(th, "CgiManager", "getSim2Cgi");
        }
        return cellLocation;
    }

    /* renamed from: s */
    private Class<?> m14186s() {
        String str;
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        switch (this.f10514r) {
            case 0:
                str = "android.telephony.TelephonyManager";
                break;
            case 1:
                str = "android.telephony.MSimTelephonyManager";
                break;
            case 2:
                str = "android.telephony.TelephonyManager2";
                break;
            default:
                str = null;
                break;
        }
        try {
            return systemClassLoader.loadClass(str);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "CgiManager", "getSim2TmClass");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
    @android.annotation.SuppressLint({"NewApi"})
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m14185t() {
        /*
            r11 = this;
            android.telephony.TelephonyManager r0 = r11.f10499c
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            java.util.ArrayList<com.amap.api.a.a.kt> r1 = r11.f10510n
            com.amap.api.a.a.ks r2 = r11.f10512p
            r3 = 0
            java.util.List r0 = r0.getAllCellInfo()     // Catch: SecurityException -> 0x0016
            r11.f10504h = r3     // Catch: SecurityException -> 0x0011
            goto L_0x001e
        L_0x0011:
            r3 = move-exception
            r10 = r3
            r3 = r0
            r0 = r10
            goto L_0x0017
        L_0x0016:
            r0 = move-exception
        L_0x0017:
            java.lang.String r0 = r0.getMessage()
            r11.f10504h = r0
            r0 = r3
        L_0x001e:
            if (r0 == 0) goto L_0x00c1
            int r3 = r0.size()
            if (r3 == 0) goto L_0x00c1
            if (r1 == 0) goto L_0x002b
            r1.clear()
        L_0x002b:
            r4 = 0
        L_0x002c:
            if (r4 >= r3) goto L_0x00c1
            java.lang.Object r5 = r0.get(r4)
            android.telephony.CellInfo r5 = (android.telephony.CellInfo) r5
            if (r5 == 0) goto L_0x00bd
            boolean r6 = r5.isRegistered()     // Catch: Throwable -> 0x00bd
            boolean r7 = r5 instanceof android.telephony.CellInfoCdma     // Catch: Throwable -> 0x00bd
            r8 = 65535(0xffff, double:3.23786E-319)
            if (r7 == 0) goto L_0x0063
            android.telephony.CellInfoCdma r5 = (android.telephony.CellInfoCdma) r5     // Catch: Throwable -> 0x00bd
            android.telephony.CellIdentityCdma r7 = r5.getCellIdentity()     // Catch: Throwable -> 0x00bd
            boolean r7 = m14228a(r7)     // Catch: Throwable -> 0x00bd
            if (r7 != 0) goto L_0x004f
            goto L_0x00bd
        L_0x004f:
            com.amap.api.a.a.kt r5 = r11.m14224a(r5, r6)     // Catch: Throwable -> 0x00bd
            long r6 = r2.m14239a(r5)     // Catch: Throwable -> 0x00bd
            long r6 = java.lang.Math.min(r8, r6)     // Catch: Throwable -> 0x00bd
        L_0x005b:
            int r7 = (int) r6     // Catch: Throwable -> 0x00bd
            short r6 = (short) r7     // Catch: Throwable -> 0x00bd
            r5.f10493l = r6     // Catch: Throwable -> 0x00bd
            r1.add(r5)     // Catch: Throwable -> 0x00bd
            goto L_0x00bd
        L_0x0063:
            boolean r7 = r5 instanceof android.telephony.CellInfoGsm     // Catch: Throwable -> 0x00bd
            if (r7 == 0) goto L_0x0081
            android.telephony.CellInfoGsm r5 = (android.telephony.CellInfoGsm) r5     // Catch: Throwable -> 0x00bd
            android.telephony.CellIdentityGsm r7 = r5.getCellIdentity()     // Catch: Throwable -> 0x00bd
            boolean r7 = m14227a(r7)     // Catch: Throwable -> 0x00bd
            if (r7 != 0) goto L_0x0074
            goto L_0x00bd
        L_0x0074:
            com.amap.api.a.a.kt r5 = m14223a(r5, r6)     // Catch: Throwable -> 0x00bd
            long r6 = r2.m14239a(r5)     // Catch: Throwable -> 0x00bd
            long r6 = java.lang.Math.min(r8, r6)     // Catch: Throwable -> 0x00bd
            goto L_0x005b
        L_0x0081:
            boolean r7 = r5 instanceof android.telephony.CellInfoWcdma     // Catch: Throwable -> 0x00bd
            if (r7 == 0) goto L_0x009f
            android.telephony.CellInfoWcdma r5 = (android.telephony.CellInfoWcdma) r5     // Catch: Throwable -> 0x00bd
            android.telephony.CellIdentityWcdma r7 = r5.getCellIdentity()     // Catch: Throwable -> 0x00bd
            boolean r7 = m14225a(r7)     // Catch: Throwable -> 0x00bd
            if (r7 != 0) goto L_0x0092
            goto L_0x00bd
        L_0x0092:
            com.amap.api.a.a.kt r5 = m14221a(r5, r6)     // Catch: Throwable -> 0x00bd
            long r6 = r2.m14239a(r5)     // Catch: Throwable -> 0x00bd
            long r6 = java.lang.Math.min(r8, r6)     // Catch: Throwable -> 0x00bd
            goto L_0x005b
        L_0x009f:
            boolean r7 = r5 instanceof android.telephony.CellInfoLte     // Catch: Throwable -> 0x00bd
            if (r7 == 0) goto L_0x00bd
            android.telephony.CellInfoLte r5 = (android.telephony.CellInfoLte) r5     // Catch: Throwable -> 0x00bd
            android.telephony.CellIdentityLte r7 = r5.getCellIdentity()     // Catch: Throwable -> 0x00bd
            boolean r7 = m14226a(r7)     // Catch: Throwable -> 0x00bd
            if (r7 != 0) goto L_0x00b0
            goto L_0x00bd
        L_0x00b0:
            com.amap.api.a.a.kt r5 = m14222a(r5, r6)     // Catch: Throwable -> 0x00bd
            long r6 = r2.m14239a(r5)     // Catch: Throwable -> 0x00bd
            long r6 = java.lang.Math.min(r8, r6)     // Catch: Throwable -> 0x00bd
            goto L_0x005b
        L_0x00bd:
            int r4 = r4 + 1
            goto L_0x002c
        L_0x00c1:
            if (r1 == 0) goto L_0x00d2
            int r0 = r1.size()
            if (r0 <= 0) goto L_0x00d2
            int r0 = r11.f10497a
            r0 = r0 | 4
            r11.f10497a = r0
            r2.m14238a(r1)
        L_0x00d2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.CgiManager.m14185t():void");
    }

    /* renamed from: u */
    private int m14184u() {
        try {
            Class.forName("android.telephony.MSimTelephonyManager");
            this.f10514r = 1;
        } catch (Throwable unused) {
        }
        if (this.f10514r == 0) {
            try {
                Class.forName("android.telephony.TelephonyManager2");
                this.f10514r = 2;
            } catch (Throwable unused2) {
            }
        }
        return this.f10514r;
    }

    /* renamed from: a */
    public final ArrayList<Cgi> m14232a() {
        return this.f10498b;
    }

    /* renamed from: a */
    final boolean m14220a(CellLocation cellLocation) {
        String str;
        String str2;
        if (cellLocation == null) {
            return false;
        }
        Context context = this.f10508l;
        switch (m14205c(cellLocation)) {
            case 1:
                try {
                    GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                    return m14230a(gsmCellLocation.getLac(), gsmCellLocation.getCid());
                } catch (Throwable th) {
                    th = th;
                    str = "CgiManager";
                    str2 = "cgiUseful Cgi.I_GSM_T";
                    break;
                }
            case 2:
                try {
                    if (Reflect.m14122b(cellLocation, "getSystemId", new Object[0]) > 0 && Reflect.m14122b(cellLocation, "getNetworkId", new Object[0]) >= 0) {
                        if (Reflect.m14122b(cellLocation, "getBaseStationId", new Object[0]) >= 0) {
                            return true;
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    str = "CgiManager";
                    str2 = "cgiUseful Cgi.I_CDMA_T";
                    break;
                }
            default:
                return true;
        }
        C2184lb.m14130a(th, str, str2);
        return true;
    }

    /* renamed from: b */
    public final ArrayList<Cgi> m14212b() {
        return this.f10510n;
    }

    /* renamed from: c */
    public final int m14207c() {
        return this.f10497a;
    }

    /* renamed from: d */
    public final int m14202d() {
        return this.f10497a & 3;
    }

    /* renamed from: e */
    public final TelephonyManager m14200e() {
        return this.f10499c;
    }

    /* renamed from: f */
    public final void m14199f() {
        try {
            this.f10505i = C2187le.m14105a(this.f10508l);
            if (m14192m() || this.f10498b.isEmpty()) {
                m14189p();
                this.f10500d = C2187le.m14097b();
            }
            if (this.f10505i) {
                m14191n();
            } else {
                m14190o();
            }
        } catch (SecurityException e) {
            this.f10504h = e.getMessage();
        } catch (Throwable th) {
            C2184lb.m14130a(th, "CgiManager", "refresh");
        }
    }

    /* renamed from: g */
    public final void m14198g() {
        PhoneStateListener phoneStateListener;
        this.f10512p.m14241a();
        this.f10515s = 0L;
        synchronized (this.f10517u) {
            this.f10516t = true;
        }
        TelephonyManager telephonyManager = this.f10499c;
        if (!(telephonyManager == null || (phoneStateListener = this.f10503g) == null)) {
            try {
                telephonyManager.listen(phoneStateListener, 0);
            } catch (Throwable th) {
                C2184lb.m14130a(th, "CgiManager", "destroy");
            }
        }
        this.f10503g = null;
        HandlerThread handlerThread = this.f10507k;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f10507k = null;
        }
        this.f10511o = -113;
        this.f10499c = null;
        this.f10513q = null;
    }

    /* renamed from: h */
    final void m14197h() {
        this.f10504h = null;
        this.f10501e = null;
        this.f10497a = 0;
        this.f10498b.clear();
        this.f10510n.clear();
    }

    /* renamed from: i */
    public final String m14196i() {
        return this.f10509m;
    }
}
