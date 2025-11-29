package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import com.lody.virtual.p369os.VUserHandle;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.UMInternalData;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import java.util.ArrayList;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.utils.j */
/* loaded from: classes2.dex */
public class SystemLayerUtil {

    /* renamed from: a */
    public static boolean f34482a = false;

    /* renamed from: b */
    public static HandlerThread f34483b = null;

    /* renamed from: c */
    public static Context f34484c = null;

    /* renamed from: d */
    public static int f34485d = 0;

    /* renamed from: e */
    public static int f34486e = 0;

    /* renamed from: f */
    public static int f34487f = 0;

    /* renamed from: g */
    public static int f34488g = 1;

    /* renamed from: h */
    public static long f34489h;

    /* renamed from: i */
    public static long f34490i;

    /* renamed from: j */
    public static SensorManager f34491j;

    /* renamed from: k */
    public static ArrayList<float[]> f34492k = new ArrayList<>();

    /* renamed from: l */
    public static SensorEventListener f34493l = new SensorEventListener() { // from class: com.umeng.commonsdk.internal.utils.j.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (SystemLayerUtil.f34486e < 15) {
                SystemLayerUtil.m6979c();
                return;
            }
            if (SystemLayerUtil.f34485d < 20) {
                SystemLayerUtil.m6977e();
                SystemLayerUtil.f34492k.add(sensorEvent.values.clone());
            }
            if (SystemLayerUtil.f34485d == 20) {
                SystemLayerUtil.m6977e();
                if (SystemLayerUtil.f34488g == 1) {
                    long unused = SystemLayerUtil.f34489h = System.currentTimeMillis();
                }
                if (SystemLayerUtil.f34488g == 2) {
                    long unused2 = SystemLayerUtil.f34490i = System.currentTimeMillis();
                }
                SystemLayerUtil.m6974h();
                SystemLayerUtil.m6970l();
            }
        }
    };

    /* compiled from: SystemLayerUtil.java */
    /* renamed from: com.umeng.commonsdk.internal.utils.j$a */
    /* loaded from: classes2.dex */
    public static class C5022a {
    }

    /* renamed from: c */
    public static /* synthetic */ int m6979c() {
        int i = f34486e;
        f34486e = i + 1;
        return i;
    }

    /* renamed from: e */
    public static /* synthetic */ int m6977e() {
        int i = f34485d;
        f34485d = i + 1;
        return i;
    }

    /* renamed from: h */
    public static /* synthetic */ int m6974h() {
        int i = f34488g;
        f34488g = i + 1;
        return i;
    }

    /* renamed from: l */
    public static void m6970l() {
        SensorManager sensorManager = f34491j;
        if (sensorManager != null) {
            sensorManager.unregisterListener(f34493l);
        }
        if (f34492k.size() == 40) {
            m6980b(f34484c);
            ArrayList<float[]> arrayList = f34492k;
            if (arrayList != null) {
                arrayList.clear();
            }
            HandlerThread handlerThread = f34483b;
            if (handlerThread != null) {
                handlerThread.quit();
                f34483b = null;
            }
            f34484c = null;
            f34482a = false;
        }
    }

    /* renamed from: a */
    public static void m6983a(Context context) {
        if (context != null && !m6986a()) {
            f34482a = true;
            f34484c = context.getApplicationContext();
            String b = UMFrUtils.m7088b(context);
            String packageName = context.getPackageName();
            if (b != null && b.equals(packageName)) {
                f34491j = (SensorManager) context.getSystemService("sensor");
                SensorManager sensorManager = f34491j;
                if (sensorManager != null) {
                    final Sensor defaultSensor = sensorManager.getDefaultSensor(4);
                    final Sensor defaultSensor2 = f34491j.getDefaultSensor(1);
                    if (defaultSensor != null) {
                        f34487f = 4;
                        f34491j.registerListener(f34493l, defaultSensor, VUserHandle.FIRST_SHARED_APPLICATION_GID);
                    } else if (defaultSensor2 != null) {
                        f34487f = 1;
                        f34491j.registerListener(f34493l, defaultSensor2, VUserHandle.FIRST_SHARED_APPLICATION_GID);
                    }
                    f34483b = new HandlerThread("sensor_thread");
                    f34483b.start();
                    new Handler(f34483b.getLooper()).postDelayed(new Runnable() { // from class: com.umeng.commonsdk.internal.utils.j.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                int unused = SystemLayerUtil.f34485d = 0;
                                if (defaultSensor != null) {
                                    SystemLayerUtil.f34491j.registerListener(SystemLayerUtil.f34493l, defaultSensor, VUserHandle.FIRST_SHARED_APPLICATION_GID);
                                } else if (defaultSensor2 != null) {
                                    SystemLayerUtil.f34491j.registerListener(SystemLayerUtil.f34493l, defaultSensor2, VUserHandle.FIRST_SHARED_APPLICATION_GID);
                                }
                            } catch (Exception unused2) {
                                ULog.m6599c("sensor exception");
                            }
                        }
                    }, (new Random().nextInt(3) * 1000) + 4000);
                }
            }
        }
    }

    /* renamed from: b */
    public static void m6980b(Context context) {
        int i;
        if (context != null) {
            try {
                if (FieldManager.m7128b("inner_sr")) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i2 = 0; i2 < 2; i2++) {
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray2 = new JSONArray();
                        int i3 = 20;
                        if (i2 == 1) {
                            i = 40;
                        } else {
                            i3 = 0;
                            i = 20;
                        }
                        while (i3 < i) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("x", f34492k.get(i3)[0]);
                            jSONObject2.put("y", f34492k.get(i3)[1]);
                            jSONObject2.put("z", f34492k.get(i3)[2]);
                            jSONArray2.put(jSONObject2);
                            i3++;
                        }
                        if (f34487f == 4) {
                            jSONObject.put("g", jSONArray2);
                        } else if (f34487f == 1) {
                            jSONObject.put("a", jSONArray2);
                        }
                        if (i2 == 0) {
                            jSONObject.put("ts", f34489h);
                        } else {
                            jSONObject.put("ts", f34490i);
                        }
                        jSONArray.put(jSONObject);
                        UMWorkDispatch.m7065a(context, 32776, UMInternalData.m7021a(context).m7022a(), jSONArray.toString());
                    }
                }
            } catch (Exception e) {
                UMCrashManager.m7016a(context, e);
            }
        }
    }

    /* renamed from: a */
    public static synchronized boolean m6986a() {
        boolean z;
        synchronized (SystemLayerUtil.class) {
            z = f34482a;
        }
        return z;
    }
}
