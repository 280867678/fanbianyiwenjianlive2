package com.kwad.sdk.utils;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrength;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import androidx.core.content.ContextCompat;
import com.kwad.sdk.service.ServiceProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class aq {

    /* renamed from: a  reason: collision with root package name */
    private static Context f3715a;

    /* renamed from: b  reason: collision with root package name */
    private static Map<String, i> f3716b = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class a extends i<com.kwad.sdk.g.kwai.b> {
        private static com.kwad.sdk.g.kwai.b c;

        public a(boolean z) {
            super(z);
        }

        private static int a(CellInfo cellInfo) {
            if (cellInfo == null) {
                return -1;
            }
            try {
                return ((CellSignalStrength) q.a((Object) cellInfo, "getCellSignalStrength", new Object[0])).getLevel();
            } catch (Throwable unused) {
                return -1;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.kwad.sdk.utils.i
        /* renamed from: c */
        public com.kwad.sdk.g.kwai.b b(Context context) {
            int i;
            int i2;
            if (an.a() || ((com.kwad.sdk.service.kwai.f) ServiceProvider.a(com.kwad.sdk.service.kwai.f.class)).a(64L)) {
                return c;
            }
            com.kwad.sdk.g.kwai.b bVar = c;
            if (bVar != null) {
                return bVar;
            }
            CellInfo cellInfo = null;
            if (context == null || an.a()) {
                return null;
            }
            int i3 = -1;
            if (Build.VERSION.SDK_INT >= 23 && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == -1) {
                return null;
            }
            if (av.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                CellLocation cellLocation = telephonyManager.getCellLocation();
                if (cellLocation instanceof CdmaCellLocation) {
                    CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                    i2 = cdmaCellLocation.getBaseStationId();
                    i = cdmaCellLocation.getNetworkId();
                } else if (cellLocation instanceof GsmCellLocation) {
                    GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                    i2 = gsmCellLocation.getCid();
                    i = gsmCellLocation.getLac();
                } else {
                    i = -1;
                    i2 = -1;
                }
                if (Build.VERSION.SDK_INT >= 17) {
                    Iterator<CellInfo> it = telephonyManager.getAllCellInfo().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            CellInfo next = it.next();
                            if (next != null && next.isRegistered()) {
                                cellInfo = next;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (cellInfo != null) {
                        i3 = a(cellInfo);
                    }
                }
                c = new com.kwad.sdk.g.kwai.b(i2, i, i3);
            }
            return c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class b extends i<List<com.kwad.sdk.g.kwai.e>> implements SensorEventListener {
        private d c;
        private d d;
        private d e;
        private boolean f = false;

        public b(Context context, boolean z) {
            super(z);
            if (!z || 0 != 0) {
                return;
            }
            c(context);
        }

        private List<com.kwad.sdk.g.kwai.e> a() {
            ArrayList arrayList = new ArrayList();
            d dVar = this.c;
            if (dVar != null) {
                arrayList.add(com.kwad.sdk.g.kwai.e.a(dVar.a(), this.c.b()));
            }
            d dVar2 = this.d;
            if (dVar2 != null) {
                arrayList.add(com.kwad.sdk.g.kwai.e.a(dVar2.a(), this.d.b()));
            }
            d dVar3 = this.e;
            if (dVar3 != null) {
                arrayList.add(com.kwad.sdk.g.kwai.e.a(dVar3.a(), this.e.b()));
            }
            return arrayList;
        }

        private static boolean a(SensorManager sensorManager, int i, SensorEventListener sensorEventListener) {
            Sensor defaultSensor = sensorManager.getDefaultSensor(i);
            if (defaultSensor == null) {
                return false;
            }
            return sensorManager.registerListener(sensorEventListener, defaultSensor, 3);
        }

        private void c(Context context) {
            SensorManager sensorManager = (SensorManager) context.getSystemService(com.umeng.analytics.pro.am.ac);
            boolean a2 = a(sensorManager, 1, this);
            com.kwad.sdk.core.d.b.a("SensitiveInfoCollectors", "accelerometerSensorAvailable: " + a2);
            boolean a3 = a(sensorManager, 4, this);
            com.kwad.sdk.core.d.b.a("SensitiveInfoCollectors", "gyroscopeSensorAvailable : " + a3);
            boolean a4 = a(sensorManager, 9, this);
            com.kwad.sdk.core.d.b.a("SensitiveInfoCollectors", "gravitySensorAvailable : " + a4);
        }

        private synchronized List<com.kwad.sdk.g.kwai.e> d(Context context) {
            final ArrayList arrayList;
            arrayList = new ArrayList();
            final SensorManager sensorManager = (SensorManager) context.getSystemService(com.umeng.analytics.pro.am.ac);
            final CountDownLatch countDownLatch = new CountDownLatch(3);
            if (!a(sensorManager, 1, new c() { // from class: com.kwad.sdk.utils.aq.b.1
                @Override // android.hardware.SensorEventListener
                public final void onSensorChanged(SensorEvent sensorEvent) {
                    com.kwad.sdk.core.d.b.a("SensitiveInfoCollectors", "onSensorChanged, type: " + sensorEvent.sensor.getType());
                    arrayList.add(com.kwad.sdk.g.kwai.e.a(sensorEvent, System.currentTimeMillis()));
                    countDownLatch.countDown();
                    sensorManager.unregisterListener(this);
                }
            })) {
                countDownLatch.countDown();
            }
            if (!a(sensorManager, 4, new c() { // from class: com.kwad.sdk.utils.aq.b.2
                @Override // android.hardware.SensorEventListener
                public final void onSensorChanged(SensorEvent sensorEvent) {
                    com.kwad.sdk.core.d.b.a("SensitiveInfoCollectors", "onSensorChanged, type: " + sensorEvent.sensor.getType());
                    arrayList.add(com.kwad.sdk.g.kwai.e.a(sensorEvent, System.currentTimeMillis()));
                    countDownLatch.countDown();
                    sensorManager.unregisterListener(this);
                }
            })) {
                countDownLatch.countDown();
            }
            if (!a(sensorManager, 9, new c() { // from class: com.kwad.sdk.utils.aq.b.3
                @Override // android.hardware.SensorEventListener
                public final void onSensorChanged(SensorEvent sensorEvent) {
                    com.kwad.sdk.core.d.b.a("SensitiveInfoCollectors", "onSensorChanged, type: " + sensorEvent.sensor.getType());
                    arrayList.add(com.kwad.sdk.g.kwai.e.a(sensorEvent, System.currentTimeMillis()));
                    countDownLatch.countDown();
                    sensorManager.unregisterListener(this);
                }
            })) {
                countDownLatch.countDown();
            }
            try {
                countDownLatch.await(2L, TimeUnit.SECONDS);
            } catch (InterruptedException unused) {
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.kwad.sdk.utils.i
        /* renamed from: e */
        public List<com.kwad.sdk.g.kwai.e> b(Context context) {
            if (context == null) {
                return null;
            }
            System.currentTimeMillis();
            return this.f ? d(context) : a();
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent == null) {
                return;
            }
            int type = sensorEvent.sensor.getType();
            if (type == 1) {
                this.c = new d(sensorEvent);
            } else if (type == 4) {
                this.d = new d(sensorEvent);
            } else if (type != 9) {
            } else {
                this.e = new d(sensorEvent);
            }
        }
    }

    /* loaded from: classes6.dex */
    static abstract class c implements SensorEventListener {
        c() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private SensorEvent f3723a;

        /* renamed from: b  reason: collision with root package name */
        private long f3724b = System.currentTimeMillis();

        public d(SensorEvent sensorEvent) {
            this.f3723a = sensorEvent;
        }

        public final SensorEvent a() {
            return this.f3723a;
        }

        public final long b() {
            return this.f3724b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class e extends i<com.kwad.sdk.g.kwai.f> {
        public e(boolean z) {
            super(z);
        }

        private static com.kwad.sdk.g.kwai.f c(Context context) {
            com.kwad.sdk.g.kwai.f fVar = new com.kwad.sdk.g.kwai.f();
            fVar.f3631b = ao.j(context);
            fVar.f3630a = ao.i(context);
            return fVar;
        }

        @Override // com.kwad.sdk.utils.i
        protected final /* synthetic */ com.kwad.sdk.g.kwai.f b(Context context) {
            return c(context);
        }
    }

    public static com.kwad.sdk.g.kwai.b a() {
        if (!d()) {
            return null;
        }
        return (com.kwad.sdk.g.kwai.b) a("baseStationEnable");
    }

    private static <T> T a(String str) {
        i iVar = f3716b.get(str);
        if (iVar != null) {
            return (T) iVar.a(f3715a);
        }
        return null;
    }

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        com.kwad.sdk.service.kwai.f fVar = (com.kwad.sdk.service.kwai.f) ServiceProvider.a(com.kwad.sdk.service.kwai.f.class);
        if (fVar == null) {
            com.kwad.sdk.core.d.b.a("SensitiveInfoCollectors", "init sdkConfigProvider is null");
            return;
        }
        boolean b2 = fVar.b();
        com.kwad.sdk.core.d.b.a("SensitiveInfoCollectors", "sensorEnable2: " + b2);
        if (d()) {
            if (f3716b.containsKey("baseStationEnable")) {
                boolean c2 = fVar.c();
                i iVar = f3716b.get("baseStationEnable");
                if (iVar != null) {
                    iVar.a(c2);
                }
            }
            if (f3716b.containsKey("sensorEventEnable")) {
                boolean b3 = fVar.b();
                i iVar2 = f3716b.get("sensorEventEnable");
                if (iVar2 != null) {
                    iVar2.a(b3);
                }
            }
            if (f3716b.containsKey("simCardInfoEnable")) {
                boolean a2 = fVar.a();
                i iVar3 = f3716b.get("simCardInfoEnable");
                if (iVar3 != null) {
                    iVar3.a(a2);
                }
            }
        } else {
            f3715a = context.getApplicationContext();
            f3716b.put("baseStationEnable", new a(fVar.c()));
            f3716b.put("sensorEventEnable", new b(f3715a, fVar.b()));
            f3716b.put("simCardInfoEnable", new e(fVar.a()));
            m.a(context);
        }
        for (i iVar4 : f3716b.values()) {
            com.kwad.sdk.core.d.b.a("SensitiveInfoCollectors", "collector: " + iVar4.f3766a + ", " + iVar4.getClass().getSimpleName());
        }
    }

    public static List<com.kwad.sdk.g.kwai.e> b() {
        if (!d()) {
            return null;
        }
        return (List) a("sensorEventEnable");
    }

    public static com.kwad.sdk.g.kwai.f c() {
        if (!d()) {
            return null;
        }
        return (com.kwad.sdk.g.kwai.f) a("simCardInfoEnable");
    }

    private static boolean d() {
        return f3715a != null;
    }
}
