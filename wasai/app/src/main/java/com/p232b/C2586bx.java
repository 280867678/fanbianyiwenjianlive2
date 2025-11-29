package com.p232b;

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
import java.util.ArrayList;
import java.util.List;

/* compiled from: CgiManager.java */
@SuppressLint({"NewApi"})
/* renamed from: com.b.bx */
/* loaded from: classes.dex */
public final class C2586bx {

    /* renamed from: a */
    int f12694a;

    /* renamed from: c */
    TelephonyManager f12696c;

    /* renamed from: e */
    CellLocation f12698e;

    /* renamed from: h */
    String f12701h;

    /* renamed from: k */
    HandlerThread f12704k;

    /* renamed from: l */
    private Context f12705l;

    /* renamed from: p */
    private C2584bv f12709p;

    /* renamed from: q */
    private Object f12710q;

    /* renamed from: r */
    private int f12711r;

    /* renamed from: b */
    ArrayList<C2585bw> f12695b = new ArrayList<>();

    /* renamed from: m */
    private String f12706m = null;

    /* renamed from: n */
    private ArrayList<C2585bw> f12707n = new ArrayList<>();

    /* renamed from: o */
    private int f12708o = -113;

    /* renamed from: d */
    long f12697d = 0;

    /* renamed from: s */
    private long f12712s = 0;

    /* renamed from: f */
    boolean f12699f = false;

    /* renamed from: g */
    PhoneStateListener f12700g = null;

    /* renamed from: i */
    boolean f12702i = false;

    /* renamed from: j */
    StringBuilder f12703j = null;

    /* renamed from: t */
    private boolean f12713t = false;

    /* renamed from: u */
    private Object f12714u = new Object();

    /* compiled from: CgiManager.java */
    /* renamed from: com.b.bx$a */
    /* loaded from: classes.dex */
    class HandlerThreadC2588a extends HandlerThread {
        public HandlerThreadC2588a(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        protected final void onLooperPrepared() {
            try {
                super.onLooperPrepared();
                synchronized (C2586bx.this.f12714u) {
                    if (!C2586bx.this.f12713t) {
                        final C2586bx bxVar = C2586bx.this;
                        bxVar.f12700g = new PhoneStateListener() { // from class: com.b.bx.1
                            @Override // android.telephony.PhoneStateListener
                            public final void onCellLocationChanged(CellLocation cellLocation) {
                                try {
                                    if (C2586bx.this.m12335a(cellLocation)) {
                                        C2586bx.this.f12698e = cellLocation;
                                        C2586bx.this.f12699f = true;
                                        C2586bx.this.f12712s = C2613cu.m11989b();
                                    }
                                } catch (Throwable unused) {
                                }
                            }

                            @Override // android.telephony.PhoneStateListener
                            public final void onServiceStateChanged(ServiceState serviceState) {
                                try {
                                    switch (serviceState.getState()) {
                                        case 0:
                                            C2586bx.this.m12327a(false, false);
                                            return;
                                        case 1:
                                            C2586bx.this.m12315i();
                                            return;
                                        default:
                                            return;
                                    }
                                } catch (Throwable unused) {
                                }
                            }

                            @Override // android.telephony.PhoneStateListener
                            public final void onSignalStrengthChanged(int i) {
                                int i2 = -113;
                                try {
                                    switch (C2586bx.this.f12694a) {
                                        case 1:
                                        case 2:
                                            i2 = C2613cu.m12009a(i);
                                            break;
                                    }
                                    C2586bx.m12331a(C2586bx.this, i2);
                                } catch (Throwable unused) {
                                }
                            }

                            @Override // android.telephony.PhoneStateListener
                            public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
                                if (signalStrength != null) {
                                    int i = -113;
                                    try {
                                        switch (C2586bx.this.f12694a) {
                                            case 1:
                                                i = C2613cu.m12009a(signalStrength.getGsmSignalStrength());
                                                break;
                                            case 2:
                                                i = signalStrength.getCdmaDbm();
                                                break;
                                        }
                                        C2586bx.m12331a(C2586bx.this, i);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                        };
                        int i = 0;
                        try {
                            i = C2609cp.m12062b("android.telephony.PhoneStateListener", C2613cu.m11978c() < 7 ? "LISTEN_SIGNAL_STRENGTH" : "LISTEN_SIGNAL_STRENGTHS");
                        } catch (Throwable unused) {
                        }
                        try {
                            if (i == 0) {
                                bxVar.f12696c.listen(bxVar.f12700g, 16);
                            } else {
                                bxVar.f12696c.listen(bxVar.f12700g, 16 | i);
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                }
            } catch (Throwable unused3) {
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                try {
                    super.run();
                } catch (Throwable unused) {
                    C2586bx.this.f12696c.listen(C2586bx.this.f12700g, 0);
                    C2586bx.this.f12700g = null;
                    quit();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public C2586bx(Context context) {
        Object a;
        this.f12694a = 0;
        this.f12696c = null;
        this.f12709p = null;
        this.f12711r = 0;
        this.f12701h = null;
        this.f12704k = null;
        this.f12705l = context;
        if (this.f12696c == null) {
            this.f12696c = (TelephonyManager) C2613cu.m12003a(this.f12705l, "phone");
        }
        TelephonyManager telephonyManager = this.f12696c;
        if (telephonyManager != null) {
            try {
                CellLocation cellLocation = telephonyManager.getCellLocation();
                Context context2 = this.f12705l;
                this.f12694a = m12321c(cellLocation);
            } catch (SecurityException e) {
                this.f12701h = e.getMessage();
            } catch (Throwable th) {
                this.f12701h = null;
                C2607cm.m12093a(th, "CgiManager", "CgiManager");
                this.f12694a = 0;
            }
            try {
                this.f12711r = m12306r();
                switch (this.f12711r) {
                    case 1:
                        a = C2613cu.m12003a(this.f12705l, "phone_msim");
                        break;
                    case 2:
                        a = C2613cu.m12003a(this.f12705l, "phone2");
                        break;
                    default:
                        a = C2613cu.m12003a(this.f12705l, "phone2");
                        break;
                }
                this.f12710q = a;
            } catch (Throwable unused) {
            }
            if (this.f12704k == null) {
                this.f12704k = new HandlerThreadC2588a("listenerPhoneStateThread");
                this.f12704k.start();
            }
        }
        this.f12709p = new C2584bv();
    }

    /* renamed from: a */
    private CellLocation m12329a(Object obj, String str, Object... objArr) {
        CellLocation cellLocation;
        if (obj == null) {
            return null;
        }
        try {
            Object a = C2609cp.m12066a(obj, str, objArr);
            cellLocation = a != null ? (CellLocation) a : null;
        } catch (Throwable unused) {
        }
        if (m12324b(cellLocation)) {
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
    /* JADX WARN: Type inference failed for: r11v3, types: [com.b.bw] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Unknown variable types count: 1 */
    @android.annotation.SuppressLint({"NewApi"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.telephony.CellLocation m12328a(java.util.List<android.telephony.CellInfo> r11) {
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
            boolean r4 = m12343a(r4)     // Catch: Throwable -> 0x0076
            if (r4 != 0) goto L_0x002f
            goto L_0x0076
        L_0x002f:
            com.b.bw r11 = r10.m12339a(r2, r3)     // Catch: Throwable -> 0x0076
            goto L_0x007a
        L_0x0034:
            boolean r4 = r2 instanceof android.telephony.CellInfoGsm     // Catch: Throwable -> 0x0076
            if (r4 == 0) goto L_0x004a
            android.telephony.CellInfoGsm r2 = (android.telephony.CellInfoGsm) r2     // Catch: Throwable -> 0x0076
            android.telephony.CellIdentityGsm r4 = r2.getCellIdentity()     // Catch: Throwable -> 0x0076
            boolean r4 = m12342a(r4)     // Catch: Throwable -> 0x0076
            if (r4 != 0) goto L_0x0045
            goto L_0x0076
        L_0x0045:
            com.b.bw r11 = m12338a(r2, r3)     // Catch: Throwable -> 0x0076
            goto L_0x007a
        L_0x004a:
            boolean r4 = r2 instanceof android.telephony.CellInfoWcdma     // Catch: Throwable -> 0x0076
            if (r4 == 0) goto L_0x0060
            android.telephony.CellInfoWcdma r2 = (android.telephony.CellInfoWcdma) r2     // Catch: Throwable -> 0x0076
            android.telephony.CellIdentityWcdma r4 = r2.getCellIdentity()     // Catch: Throwable -> 0x0076
            boolean r4 = m12340a(r4)     // Catch: Throwable -> 0x0076
            if (r4 != 0) goto L_0x005b
            goto L_0x0076
        L_0x005b:
            com.b.bw r11 = m12336a(r2, r3)     // Catch: Throwable -> 0x0076
            goto L_0x007a
        L_0x0060:
            boolean r4 = r2 instanceof android.telephony.CellInfoLte     // Catch: Throwable -> 0x0076
            if (r4 == 0) goto L_0x0079
            android.telephony.CellInfoLte r2 = (android.telephony.CellInfoLte) r2     // Catch: Throwable -> 0x0076
            android.telephony.CellIdentityLte r4 = r2.getCellIdentity()     // Catch: Throwable -> 0x0076
            boolean r4 = m12341a(r4)     // Catch: Throwable -> 0x0076
            if (r4 != 0) goto L_0x0071
            goto L_0x0076
        L_0x0071:
            com.b.bw r11 = m12337a(r2, r3)     // Catch: Throwable -> 0x0076
            goto L_0x007a
        L_0x0076:
            int r1 = r1 + 1
            goto L_0x000c
        L_0x0079:
            r11 = r0
        L_0x007a:
            if (r11 == 0) goto L_0x00a6
            int r1 = r11.f12689k     // Catch: Throwable -> 0x00a4
            r2 = 2
            if (r1 != r2) goto L_0x0097
            android.telephony.cdma.CdmaCellLocation r1 = new android.telephony.cdma.CdmaCellLocation     // Catch: Throwable -> 0x00a4
            r1.<init>()     // Catch: Throwable -> 0x00a4
            int r4 = r11.f12687i     // Catch: Throwable -> 0x0095
            int r5 = r11.f12683e     // Catch: Throwable -> 0x0095
            int r6 = r11.f12684f     // Catch: Throwable -> 0x0095
            int r7 = r11.f12685g     // Catch: Throwable -> 0x0095
            int r8 = r11.f12686h     // Catch: Throwable -> 0x0095
            r3 = r1
            r3.setCellLocationData(r4, r5, r6, r7, r8)     // Catch: Throwable -> 0x0095
            goto L_0x00aa
        L_0x0095:
            goto L_0x00aa
        L_0x0097:
            android.telephony.gsm.GsmCellLocation r1 = new android.telephony.gsm.GsmCellLocation     // Catch: Throwable -> 0x00a4
            r1.<init>()     // Catch: Throwable -> 0x00a4
            int r2 = r11.f12681c     // Catch: Throwable -> 0x00a7
            int r11 = r11.f12682d     // Catch: Throwable -> 0x00a7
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
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2586bx.m12328a(java.util.List):android.telephony.CellLocation");
    }

    /* renamed from: a */
    private static C2585bw m12344a(int i, boolean z, int i2, int i3, int i4, int i5, int i6) {
        C2585bw bwVar = new C2585bw(i, z);
        bwVar.f12679a = i2;
        bwVar.f12680b = i3;
        bwVar.f12681c = i4;
        bwVar.f12682d = i5;
        bwVar.f12688j = i6;
        return bwVar;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private C2585bw m12339a(CellInfoCdma cellInfoCdma, boolean z) {
        int i;
        int i2;
        CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
        String[] a = C2613cu.m11999a(this.f12696c);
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
            C2585bw a2 = m12344a(2, z, i2, i, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
            a2.f12685g = cellIdentity.getSystemId();
            a2.f12686h = cellIdentity.getNetworkId();
            a2.f12687i = cellIdentity.getBasestationId();
            a2.f12683e = cellIdentity.getLatitude();
            a2.f12684f = cellIdentity.getLongitude();
            return a2;
        }
        C2585bw a22 = m12344a(2, z, i2, i, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
        a22.f12685g = cellIdentity.getSystemId();
        a22.f12686h = cellIdentity.getNetworkId();
        a22.f12687i = cellIdentity.getBasestationId();
        a22.f12683e = cellIdentity.getLatitude();
        a22.f12684f = cellIdentity.getLongitude();
        return a22;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static C2585bw m12338a(CellInfoGsm cellInfoGsm, boolean z) {
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        return m12344a(1, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoGsm.getCellSignalStrength().getDbm());
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static C2585bw m12337a(CellInfoLte cellInfoLte, boolean z) {
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        return m12344a(3, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getTac(), cellIdentity.getCi(), cellInfoLte.getCellSignalStrength().getDbm());
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static C2585bw m12336a(CellInfoWcdma cellInfoWcdma, boolean z) {
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        return m12344a(4, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoWcdma.getCellSignalStrength().getDbm());
    }

    /* renamed from: a */
    private static C2585bw m12333a(NeighboringCellInfo neighboringCellInfo, String[] strArr) {
        try {
            C2585bw bwVar = new C2585bw(1, false);
            bwVar.f12679a = Integer.parseInt(strArr[0]);
            bwVar.f12680b = Integer.parseInt(strArr[1]);
            bwVar.f12681c = C2609cp.m12063b(neighboringCellInfo, "getLac", new Object[0]);
            bwVar.f12682d = neighboringCellInfo.getCid();
            bwVar.f12688j = C2613cu.m12009a(neighboringCellInfo.getRssi());
            return bwVar;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "CgiManager", "getGsm");
            return null;
        }
    }

    /* renamed from: a */
    private void m12334a(CellLocation cellLocation, String[] strArr, boolean z) {
        List<NeighboringCellInfo> neighboringCellInfo;
        C2585bw a;
        if (!(cellLocation == null || this.f12696c == null)) {
            this.f12695b.clear();
            if (m12324b(cellLocation)) {
                this.f12694a = 1;
                ArrayList<C2585bw> arrayList = this.f12695b;
                GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                C2585bw bwVar = new C2585bw(1, true);
                bwVar.f12679a = C2613cu.m11957h(strArr[0]);
                bwVar.f12680b = C2613cu.m11957h(strArr[1]);
                bwVar.f12681c = gsmCellLocation.getLac();
                bwVar.f12682d = gsmCellLocation.getCid();
                bwVar.f12688j = this.f12708o;
                arrayList.add(bwVar);
                if (!z && (neighboringCellInfo = this.f12696c.getNeighboringCellInfo()) != null && !neighboringCellInfo.isEmpty()) {
                    for (NeighboringCellInfo neighboringCellInfo2 : neighboringCellInfo) {
                        if (neighboringCellInfo2 != null && m12345a(neighboringCellInfo2.getLac(), neighboringCellInfo2.getCid()) && (a = m12333a(neighboringCellInfo2, strArr)) != null && !this.f12695b.contains(a)) {
                            this.f12695b.add(a);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m12331a(C2586bx bxVar, int i) {
        if (i == -113) {
            bxVar.f12708o = -113;
            return;
        }
        bxVar.f12708o = i;
        switch (bxVar.f12694a) {
            case 1:
            case 2:
                ArrayList<C2585bw> arrayList = bxVar.f12695b;
                if (arrayList != null && !arrayList.isEmpty()) {
                    try {
                        bxVar.f12695b.get(0).f12688j = bxVar.f12708o;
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

    /* renamed from: a */
    private static boolean m12346a(int i) {
        return (i == -1 || i == 0 || i > 65535) ? false : true;
    }

    /* renamed from: a */
    private static boolean m12345a(int i, int i2) {
        return (i == -1 || i == 0 || i > 65535 || i2 == -1 || i2 == 0 || i2 == 65535 || i2 >= 268435455) ? false : true;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static boolean m12343a(CellIdentityCdma cellIdentityCdma) {
        return cellIdentityCdma != null && cellIdentityCdma.getSystemId() > 0 && cellIdentityCdma.getNetworkId() >= 0 && cellIdentityCdma.getBasestationId() >= 0;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static boolean m12342a(CellIdentityGsm cellIdentityGsm) {
        return cellIdentityGsm != null && m12346a(cellIdentityGsm.getLac()) && m12325b(cellIdentityGsm.getCid());
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static boolean m12341a(CellIdentityLte cellIdentityLte) {
        return cellIdentityLte != null && m12346a(cellIdentityLte.getTac()) && m12325b(cellIdentityLte.getCi());
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static boolean m12340a(CellIdentityWcdma cellIdentityWcdma) {
        return cellIdentityWcdma != null && m12346a(cellIdentityWcdma.getLac()) && m12325b(cellIdentityWcdma.getCid());
    }

    /* renamed from: b */
    private static boolean m12325b(int i) {
        return (i == -1 || i == 0 || i == 65535 || i >= 268435455) ? false : true;
    }

    /* renamed from: b */
    private boolean m12324b(CellLocation cellLocation) {
        boolean a = m12335a(cellLocation);
        if (!a) {
            this.f12694a = 0;
        }
        return a;
    }

    /* renamed from: c */
    private int m12321c(CellLocation cellLocation) {
        if (this.f12702i || cellLocation == null) {
            return 0;
        }
        if (cellLocation instanceof GsmCellLocation) {
            return 1;
        }
        try {
            Class.forName("android.telephony.cdma.CdmaCellLocation");
            return 2;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Utils", "getCellLocT");
            return 0;
        }
    }

    /* renamed from: n */
    private CellLocation m12310n() {
        TelephonyManager telephonyManager = this.f12696c;
        if (telephonyManager != null) {
            try {
                CellLocation cellLocation = telephonyManager.getCellLocation();
                this.f12701h = null;
                if (m12324b(cellLocation)) {
                    this.f12698e = cellLocation;
                    return cellLocation;
                }
            } catch (SecurityException e) {
                this.f12701h = e.getMessage();
            } catch (Throwable th) {
                this.f12701h = null;
                C2607cm.m12093a(th, "CgiManager", "getCellLocation");
            }
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: o */
    private CellLocation m12309o() {
        TelephonyManager telephonyManager = this.f12696c;
        CellLocation cellLocation = null;
        if (telephonyManager == null) {
            return null;
        }
        CellLocation n = m12310n();
        if (m12324b(n)) {
            return n;
        }
        if (C2613cu.m11978c() >= 18) {
            try {
                cellLocation = m12328a(telephonyManager.getAllCellInfo());
            } catch (SecurityException e) {
                this.f12701h = e.getMessage();
            }
        }
        if (cellLocation != null) {
            return cellLocation;
        }
        CellLocation a = m12329a(telephonyManager, "getCellLocationExt", 1);
        if (a != null) {
            return a;
        }
        CellLocation a2 = m12329a(telephonyManager, "getCellLocationGemini", 1);
        if (a2 != null) {
        }
        return a2;
    }

    /* renamed from: p */
    private CellLocation m12308p() {
        Object obj = this.f12710q;
        CellLocation cellLocation = null;
        if (obj == null) {
            return null;
        }
        try {
            Class<?> q = m12307q();
            if (q.isInstance(obj)) {
                Object cast = q.cast(obj);
                CellLocation a = m12329a(cast, "getCellLocation", new Object[0]);
                if (a != null) {
                    return a;
                }
                CellLocation a2 = m12329a(cast, "getCellLocation", 1);
                if (a2 != null) {
                    return a2;
                }
                CellLocation a3 = m12329a(cast, "getCellLocationGemini", 1);
                if (a3 != null) {
                    return a3;
                }
                cellLocation = m12329a(cast, "getAllCellInfo", 1);
                if (cellLocation != null) {
                    return cellLocation;
                }
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "CgiManager", "getSim2Cgi");
        }
        return cellLocation;
    }

    /* renamed from: q */
    private Class<?> m12307q() {
        String str;
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        switch (this.f12711r) {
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
            C2607cm.m12093a(th, "CgiManager", "getSim2TmClass");
            return null;
        }
    }

    /* renamed from: r */
    private int m12306r() {
        try {
            Class.forName("android.telephony.MSimTelephonyManager");
            this.f12711r = 1;
        } catch (Throwable unused) {
        }
        if (this.f12711r == 0) {
            try {
                Class.forName("android.telephony.TelephonyManager2");
                this.f12711r = 2;
            } catch (Throwable unused2) {
            }
        }
        return this.f12711r;
    }

    /* renamed from: a */
    public final ArrayList<C2585bw> m12347a() {
        return this.f12695b;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:176|2|(4:8|(12:12|(4:16|(1:18)|19|(1:21)(2:22|(1:24)))|25|(3:30|(5:31|172|32|35|(1:37)(1:177))|178)(0)|39|(2:41|42)|166|85|(7:89|168|90|164|91|(4:(1:100)|101|(3:103|(5:174|105|(2:107|(2:109|181)(1:110))(2:112|(2:114|(2:116|183)(1:117))(2:118|(2:120|(2:122|184)(1:123))(2:124|(2:126|(2:128|186)(1:129))(1:185))))|111|182)(1:180)|130)|179)|(1:134))|135|(2:137|(1:139))|140)|141|(2:143|144)(2:145|146))|4|(1:10)|12|(5:14|16|(0)|19|(0)(0))|25|(4:27|30|(5:31|172|32|35|(0)(0))|178)(0)|39|(0)|166|85|(8:87|89|168|90|164|91|(5:97|(0)|101|(0)|179)|(2:132|134))|135|(0)|140|141|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00df, code lost:
        if (r10 == false) goto L_0x00e3;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01a7 A[Catch: Throwable -> 0x025d, TryCatch #1 {Throwable -> 0x025d, blocks: (B:85:0x017a, B:87:0x0182, B:89:0x0186, B:90:0x018a, B:91:0x0190, B:95:0x0197, B:97:0x019f, B:100:0x01a7, B:103:0x01ad, B:132:0x024e, B:134:0x0254), top: B:166:0x017a }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ad A[Catch: Throwable -> 0x025d, TRY_LEAVE, TryCatch #1 {Throwable -> 0x025d, blocks: (B:85:0x017a, B:87:0x0182, B:89:0x0186, B:90:0x018a, B:91:0x0190, B:95:0x0197, B:97:0x019f, B:100:0x01a7, B:103:0x01ad, B:132:0x024e, B:134:0x0254), top: B:166:0x017a }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x024e A[Catch: Throwable -> 0x025d, TRY_ENTER, TryCatch #1 {Throwable -> 0x025d, blocks: (B:85:0x017a, B:87:0x0182, B:89:0x0186, B:90:0x018a, B:91:0x0190, B:95:0x0197, B:97:0x019f, B:100:0x01a7, B:103:0x01ad, B:132:0x024e, B:134:0x0254), top: B:166:0x017a }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0261 A[Catch: Throwable -> 0x02a3, SecurityException -> 0x02ac, TryCatch #9 {SecurityException -> 0x02ac, Throwable -> 0x02a3, blocks: (B:2:0x0000, B:5:0x0010, B:10:0x0021, B:12:0x0029, B:14:0x002e, B:16:0x0032, B:18:0x003c, B:19:0x0040, B:21:0x0046, B:22:0x004f, B:24:0x005d, B:25:0x0069, B:27:0x006d, B:32:0x0076, B:34:0x007b, B:35:0x007e, B:39:0x0087, B:41:0x0091, B:42:0x009f, B:44:0x00a4, B:46:0x00a8, B:84:0x0175, B:135:0x025d, B:137:0x0261, B:139:0x0271, B:140:0x0277, B:141:0x027d, B:143:0x0281, B:145:0x0285, B:146:0x0289, B:148:0x028d, B:150:0x0295, B:151:0x0298, B:153:0x02a0, B:49:0x00b4, B:62:0x00e3, B:65:0x00eb, B:67:0x013f, B:71:0x0145, B:73:0x0149, B:75:0x014d, B:77:0x0154, B:80:0x015a, B:81:0x015e, B:83:0x0166), top: B:176:0x0000, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0281 A[Catch: Throwable -> 0x02a3, SecurityException -> 0x02ac, TryCatch #9 {SecurityException -> 0x02ac, Throwable -> 0x02a3, blocks: (B:2:0x0000, B:5:0x0010, B:10:0x0021, B:12:0x0029, B:14:0x002e, B:16:0x0032, B:18:0x003c, B:19:0x0040, B:21:0x0046, B:22:0x004f, B:24:0x005d, B:25:0x0069, B:27:0x006d, B:32:0x0076, B:34:0x007b, B:35:0x007e, B:39:0x0087, B:41:0x0091, B:42:0x009f, B:44:0x00a4, B:46:0x00a8, B:84:0x0175, B:135:0x025d, B:137:0x0261, B:139:0x0271, B:140:0x0277, B:141:0x027d, B:143:0x0281, B:145:0x0285, B:146:0x0289, B:148:0x028d, B:150:0x0295, B:151:0x0298, B:153:0x02a0, B:49:0x00b4, B:62:0x00e3, B:65:0x00eb, B:67:0x013f, B:71:0x0145, B:73:0x0149, B:75:0x014d, B:77:0x0154, B:80:0x015a, B:81:0x015e, B:83:0x0166), top: B:176:0x0000, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0285 A[Catch: Throwable -> 0x02a3, SecurityException -> 0x02ac, TryCatch #9 {SecurityException -> 0x02ac, Throwable -> 0x02a3, blocks: (B:2:0x0000, B:5:0x0010, B:10:0x0021, B:12:0x0029, B:14:0x002e, B:16:0x0032, B:18:0x003c, B:19:0x0040, B:21:0x0046, B:22:0x004f, B:24:0x005d, B:25:0x0069, B:27:0x006d, B:32:0x0076, B:34:0x007b, B:35:0x007e, B:39:0x0087, B:41:0x0091, B:42:0x009f, B:44:0x00a4, B:46:0x00a8, B:84:0x0175, B:135:0x025d, B:137:0x0261, B:139:0x0271, B:140:0x0277, B:141:0x027d, B:143:0x0281, B:145:0x0285, B:146:0x0289, B:148:0x028d, B:150:0x0295, B:151:0x0298, B:153:0x02a0, B:49:0x00b4, B:62:0x00e3, B:65:0x00eb, B:67:0x013f, B:71:0x0145, B:73:0x0149, B:75:0x014d, B:77:0x0154, B:80:0x015a, B:81:0x015e, B:83:0x0166), top: B:176:0x0000, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0087 A[EDGE_INSN: B:177:0x0087->B:39:0x0087 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c A[Catch: Throwable -> 0x02a3, SecurityException -> 0x02ac, TryCatch #9 {SecurityException -> 0x02ac, Throwable -> 0x02a3, blocks: (B:2:0x0000, B:5:0x0010, B:10:0x0021, B:12:0x0029, B:14:0x002e, B:16:0x0032, B:18:0x003c, B:19:0x0040, B:21:0x0046, B:22:0x004f, B:24:0x005d, B:25:0x0069, B:27:0x006d, B:32:0x0076, B:34:0x007b, B:35:0x007e, B:39:0x0087, B:41:0x0091, B:42:0x009f, B:44:0x00a4, B:46:0x00a8, B:84:0x0175, B:135:0x025d, B:137:0x0261, B:139:0x0271, B:140:0x0277, B:141:0x027d, B:143:0x0281, B:145:0x0285, B:146:0x0289, B:148:0x028d, B:150:0x0295, B:151:0x0298, B:153:0x02a0, B:49:0x00b4, B:62:0x00e3, B:65:0x00eb, B:67:0x013f, B:71:0x0145, B:73:0x0149, B:75:0x014d, B:77:0x0154, B:80:0x015a, B:81:0x015e, B:83:0x0166), top: B:176:0x0000, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0046 A[Catch: Throwable -> 0x02a3, SecurityException -> 0x02ac, TryCatch #9 {SecurityException -> 0x02ac, Throwable -> 0x02a3, blocks: (B:2:0x0000, B:5:0x0010, B:10:0x0021, B:12:0x0029, B:14:0x002e, B:16:0x0032, B:18:0x003c, B:19:0x0040, B:21:0x0046, B:22:0x004f, B:24:0x005d, B:25:0x0069, B:27:0x006d, B:32:0x0076, B:34:0x007b, B:35:0x007e, B:39:0x0087, B:41:0x0091, B:42:0x009f, B:44:0x00a4, B:46:0x00a8, B:84:0x0175, B:135:0x025d, B:137:0x0261, B:139:0x0271, B:140:0x0277, B:141:0x027d, B:143:0x0281, B:145:0x0285, B:146:0x0289, B:148:0x028d, B:150:0x0295, B:151:0x0298, B:153:0x02a0, B:49:0x00b4, B:62:0x00e3, B:65:0x00eb, B:67:0x013f, B:71:0x0145, B:73:0x0149, B:75:0x014d, B:77:0x0154, B:80:0x015a, B:81:0x015e, B:83:0x0166), top: B:176:0x0000, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f A[Catch: Throwable -> 0x02a3, SecurityException -> 0x02ac, TryCatch #9 {SecurityException -> 0x02ac, Throwable -> 0x02a3, blocks: (B:2:0x0000, B:5:0x0010, B:10:0x0021, B:12:0x0029, B:14:0x002e, B:16:0x0032, B:18:0x003c, B:19:0x0040, B:21:0x0046, B:22:0x004f, B:24:0x005d, B:25:0x0069, B:27:0x006d, B:32:0x0076, B:34:0x007b, B:35:0x007e, B:39:0x0087, B:41:0x0091, B:42:0x009f, B:44:0x00a4, B:46:0x00a8, B:84:0x0175, B:135:0x025d, B:137:0x0261, B:139:0x0271, B:140:0x0277, B:141:0x027d, B:143:0x0281, B:145:0x0285, B:146:0x0289, B:148:0x028d, B:150:0x0295, B:151:0x0298, B:153:0x02a0, B:49:0x00b4, B:62:0x00e3, B:65:0x00eb, B:67:0x013f, B:71:0x0145, B:73:0x0149, B:75:0x014d, B:77:0x0154, B:80:0x015a, B:81:0x015e, B:83:0x0166), top: B:176:0x0000, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0091 A[Catch: Throwable -> 0x02a3, SecurityException -> 0x02ac, TryCatch #9 {SecurityException -> 0x02ac, Throwable -> 0x02a3, blocks: (B:2:0x0000, B:5:0x0010, B:10:0x0021, B:12:0x0029, B:14:0x002e, B:16:0x0032, B:18:0x003c, B:19:0x0040, B:21:0x0046, B:22:0x004f, B:24:0x005d, B:25:0x0069, B:27:0x006d, B:32:0x0076, B:34:0x007b, B:35:0x007e, B:39:0x0087, B:41:0x0091, B:42:0x009f, B:44:0x00a4, B:46:0x00a8, B:84:0x0175, B:135:0x025d, B:137:0x0261, B:139:0x0271, B:140:0x0277, B:141:0x027d, B:143:0x0281, B:145:0x0285, B:146:0x0289, B:148:0x028d, B:150:0x0295, B:151:0x0298, B:153:0x02a0, B:49:0x00b4, B:62:0x00e3, B:65:0x00eb, B:67:0x013f, B:71:0x0145, B:73:0x0149, B:75:0x014d, B:77:0x0154, B:80:0x015a, B:81:0x015e, B:83:0x0166), top: B:176:0x0000, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019f A[Catch: Throwable -> 0x025d, TryCatch #1 {Throwable -> 0x025d, blocks: (B:85:0x017a, B:87:0x0182, B:89:0x0186, B:90:0x018a, B:91:0x0190, B:95:0x0197, B:97:0x019f, B:100:0x01a7, B:103:0x01ad, B:132:0x024e, B:134:0x0254), top: B:166:0x017a }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12327a(boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2586bx.m12327a(boolean, boolean):void");
    }

    /* renamed from: a */
    final boolean m12335a(CellLocation cellLocation) {
        String str;
        String str2;
        if (cellLocation == null) {
            return false;
        }
        Context context = this.f12705l;
        switch (m12321c(cellLocation)) {
            case 1:
                try {
                    GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                    return m12345a(gsmCellLocation.getLac(), gsmCellLocation.getCid());
                } catch (Throwable th) {
                    th = th;
                    str = "CgiManager";
                    str2 = "cgiUseful Cgi.I_GSM_T";
                    break;
                }
            case 2:
                try {
                    if (C2609cp.m12063b(cellLocation, "getSystemId", new Object[0]) > 0 && C2609cp.m12063b(cellLocation, "getNetworkId", new Object[0]) >= 0) {
                        if (C2609cp.m12063b(cellLocation, "getBaseStationId", new Object[0]) >= 0) {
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
        C2607cm.m12093a(th, str, str2);
        return true;
    }

    /* renamed from: b */
    public final ArrayList<C2585bw> m12326b() {
        return this.f12707n;
    }

    /* renamed from: c */
    public final C2585bw m12322c() {
        if (this.f12702i) {
            return null;
        }
        ArrayList<C2585bw> arrayList = this.f12695b;
        if (arrayList.size() > 0) {
            return arrayList.get(0);
        }
        return null;
    }

    /* renamed from: d */
    public final C2585bw m12320d() {
        if (this.f12702i) {
            return null;
        }
        ArrayList<C2585bw> arrayList = this.f12707n;
        if (arrayList.size() > 0) {
            return arrayList.get(0);
        }
        return null;
    }

    /* renamed from: e */
    public final int m12319e() {
        return this.f12694a;
    }

    /* renamed from: f */
    public final int m12318f() {
        return this.f12694a & 3;
    }

    /* renamed from: g */
    public final TelephonyManager m12317g() {
        return this.f12696c;
    }

    /* renamed from: h */
    public final void m12316h() {
        PhoneStateListener phoneStateListener;
        this.f12709p.m12352a();
        this.f12712s = 0L;
        synchronized (this.f12714u) {
            this.f12713t = true;
        }
        TelephonyManager telephonyManager = this.f12696c;
        if (!(telephonyManager == null || (phoneStateListener = this.f12700g) == null)) {
            try {
                telephonyManager.listen(phoneStateListener, 0);
            } catch (Throwable th) {
                C2607cm.m12093a(th, "CgiManager", "destroy");
            }
        }
        this.f12700g = null;
        HandlerThread handlerThread = this.f12704k;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f12704k = null;
        }
        this.f12708o = -113;
        this.f12696c = null;
        this.f12710q = null;
    }

    /* renamed from: i */
    final void m12315i() {
        this.f12701h = null;
        this.f12698e = null;
        this.f12694a = 0;
        this.f12695b.clear();
        this.f12707n.clear();
    }

    /* renamed from: j */
    public final String m12314j() {
        return this.f12701h;
    }

    /* renamed from: k */
    public final String m12313k() {
        return this.f12706m;
    }

    /* renamed from: l */
    public final String m12312l() {
        if (this.f12702i) {
            m12315i();
        }
        StringBuilder sb = this.f12703j;
        if (sb == null) {
            this.f12703j = new StringBuilder();
        } else {
            sb.delete(0, sb.length());
        }
        if ((this.f12694a & 3) == 1) {
            for (int i = 1; i < this.f12695b.size(); i++) {
                StringBuilder sb2 = this.f12703j;
                sb2.append("#");
                sb2.append(this.f12695b.get(i).f12680b);
                StringBuilder sb3 = this.f12703j;
                sb3.append("|");
                sb3.append(this.f12695b.get(i).f12681c);
                StringBuilder sb4 = this.f12703j;
                sb4.append("|");
                sb4.append(this.f12695b.get(i).f12682d);
            }
        }
        if (this.f12703j.length() > 0) {
            this.f12703j.deleteCharAt(0);
        }
        return this.f12703j.toString();
    }

    /* renamed from: m */
    public final boolean m12311m() {
        try {
            if (this.f12696c != null) {
                if (!TextUtils.isEmpty(this.f12696c.getSimOperator())) {
                    return true;
                }
                if (!TextUtils.isEmpty(this.f12696c.getSimCountryIso())) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            int a = C2613cu.m12000a(C2613cu.m11975c(this.f12705l));
            return a == 0 || a == 4 || a == 2 || a == 5 || a == 3;
        } catch (Throwable unused2) {
            return false;
        }
    }
}
