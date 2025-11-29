package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.UMInternalConfig;
import com.umeng.commonsdk.internal.UMInternalData;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.proguard.UMCommonContent;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.UMConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.umeng.commonsdk.internal.utils.j */
/* loaded from: classes.dex */
public class SystemLayerUtil {

    /* renamed from: a */
    private static final String f4161a = "info";

    /* renamed from: b */
    private static final String f4162b = "stat";

    /* renamed from: c */
    private static boolean f4163c = false;

    /* renamed from: d */
    private static HandlerThread f4164d = null;

    /* renamed from: e */
    private static Context f4165e = null;

    /* renamed from: f */
    private static int f4166f = 0;

    /* renamed from: g */
    private static int f4167g = 0;

    /* renamed from: h */
    private static int f4168h = 0;

    /* renamed from: i */
    private static int f4169i = 1;

    /* renamed from: j */
    private static long f4170j = 0;

    /* renamed from: k */
    private static long f4171k = 0;

    /* renamed from: l */
    private static final int f4172l = 40;

    /* renamed from: m */
    private static final int f4173m = 50000;

    /* renamed from: n */
    private static SensorManager f4174n;

    /* renamed from: o */
    private static ArrayList<float[]> f4175o = new ArrayList<>();

    /* renamed from: p */
    private static SensorEventListener f4176p = new SensorEventListener() { // from class: com.umeng.commonsdk.internal.utils.j.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (SystemLayerUtil.f4167g < 15) {
                SystemLayerUtil.m10810c();
                return;
            }
            if (SystemLayerUtil.f4166f < 20) {
                SystemLayerUtil.m10806e();
                SystemLayerUtil.f4175o.add(sensorEvent.values.clone());
            }
            if (SystemLayerUtil.f4166f == 20) {
                SystemLayerUtil.m10806e();
                if (SystemLayerUtil.f4169i == 1) {
                    long unused = SystemLayerUtil.f4170j = System.currentTimeMillis();
                }
                if (SystemLayerUtil.f4169i == 2) {
                    long unused2 = SystemLayerUtil.f4171k = System.currentTimeMillis();
                }
                SystemLayerUtil.m10801h();
                SystemLayerUtil.m10797l();
            }
        }
    };

    /* compiled from: SystemLayerUtil.java */
    /* renamed from: com.umeng.commonsdk.internal.utils.j$a */
    /* loaded from: classes.dex */
    public static class C0687a {

        /* renamed from: a */
        public int f4179a;

        /* renamed from: b */
        public int f4180b;

        /* renamed from: c */
        public long f4181c;
    }

    /* renamed from: c */
    public static /* synthetic */ int m10810c() {
        int i = f4167g;
        f4167g = i + 1;
        return i;
    }

    /* renamed from: e */
    public static /* synthetic */ int m10806e() {
        int i = f4166f;
        f4166f = i + 1;
        return i;
    }

    /* renamed from: h */
    public static /* synthetic */ int m10801h() {
        int i = f4169i;
        f4169i = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static void m10797l() {
        SensorManager sensorManager = f4174n;
        if (sensorManager != null) {
            sensorManager.unregisterListener(f4176p);
        }
        if (f4175o.size() == f4172l) {
            m10803f(f4165e);
            ArrayList<float[]> arrayList = f4175o;
            if (arrayList != null) {
                arrayList.clear();
            }
            HandlerThread handlerThread = f4164d;
            if (handlerThread != null) {
                handlerThread.quit();
                f4164d = null;
            }
            f4165e = null;
            f4163c = false;
        }
    }

    /* renamed from: c */
    public static JSONArray m10809c(Context context) {
        String string;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f4161a, 0);
        if (sharedPreferences == null || !FieldManager.allow(UMConstant.f4827Q) || (string = sharedPreferences.getString(f4162b, null)) == null) {
            return null;
        }
        try {
            return new JSONArray(string);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static void m10807d(Context context) {
        if (context != null) {
            context.getApplicationContext().getSharedPreferences(f4161a, 0).edit().remove(f4162b).commit();
        }
    }

    /* renamed from: e */
    public static List<C0687a> m10805e(Context context) {
        if (context == null || !DeviceConfig.checkPermission(context, "android.permission.CAMERA")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
            if (cameraManager != null) {
                for (String str : cameraManager.getCameraIdList()) {
                    Size size = (Size) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
                    if (size != null) {
                        C0687a aVar = new C0687a();
                        aVar.f4179a = size.getWidth();
                        aVar.f4180b = size.getHeight();
                        aVar.f4181c = System.currentTimeMillis();
                        arrayList.add(aVar);
                    }
                }
            }
        } catch (Exception unused) {
            ULog.m10328i("camera access exception");
        }
        return arrayList;
    }

    /* renamed from: f */
    private static void m10803f(Context context) {
        int i;
        if (context != null) {
            try {
                if (FieldManager.allow(UMConstant.f4827Q)) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i2 = 0; i2 < 2; i2++) {
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray2 = new JSONArray();
                        int i3 = 20;
                        if (i2 == 1) {
                            i = f4172l;
                        } else {
                            i = 20;
                            i3 = 0;
                        }
                        while (i3 < i) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("x", f4175o.get(i3)[0]);
                            jSONObject2.put("y", f4175o.get(i3)[1]);
                            jSONObject2.put("z", f4175o.get(i3)[2]);
                            jSONArray2.put(jSONObject2);
                            i3++;
                        }
                        int i4 = f4168h;
                        if (i4 == 4) {
                            jSONObject.put("g", jSONArray2);
                        } else if (i4 == 1) {
                            jSONObject.put("a", jSONArray2);
                        }
                        if (i2 == 0) {
                            jSONObject.put("ts", f4170j);
                        } else {
                            jSONObject.put("ts", f4171k);
                        }
                        jSONArray.put(jSONObject);
                        UMWorkDispatch.sendEvent(context, UMInternalConfig.f4073l, UMInternalData.m10932a(context).m10933a(), jSONArray.toString());
                    }
                }
            } catch (Exception e) {
                UMCrashManager.reportCrash(context, e);
            }
        }
    }

    /* renamed from: a */
    public static List<Sensor> m10814a(Context context) {
        SensorManager sensorManager;
        if (context == null || (sensorManager = (SensorManager) context.getSystemService(UMCommonContent.f4338aa)) == null) {
            return null;
        }
        return sensorManager.getSensorList(-1);
    }

    /* renamed from: b */
    public static void m10811b(Context context) {
        if (context != null && !m10817a()) {
            f4163c = true;
            f4165e = context.getApplicationContext();
            String currentProcessName = UMFrUtils.getCurrentProcessName(context);
            String packageName = context.getPackageName();
            if (currentProcessName != null && currentProcessName.equals(packageName)) {
                SensorManager sensorManager = (SensorManager) context.getSystemService(UMCommonContent.f4338aa);
                f4174n = sensorManager;
                if (sensorManager != null) {
                    final Sensor defaultSensor = sensorManager.getDefaultSensor(4);
                    final Sensor defaultSensor2 = f4174n.getDefaultSensor(1);
                    if (defaultSensor != null) {
                        f4168h = 4;
                        f4174n.registerListener(f4176p, defaultSensor, f4173m);
                    } else if (defaultSensor2 != null) {
                        f4168h = 1;
                        f4174n.registerListener(f4176p, defaultSensor2, f4173m);
                    }
                    HandlerThread handlerThread = new HandlerThread("sensor_thread");
                    f4164d = handlerThread;
                    handlerThread.start();
                    new Handler(f4164d.getLooper()).postDelayed(new Runnable() { // from class: com.umeng.commonsdk.internal.utils.j.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                int unused = SystemLayerUtil.f4166f = 0;
                                if (defaultSensor != null) {
                                    SystemLayerUtil.f4174n.registerListener(SystemLayerUtil.f4176p, defaultSensor, SystemLayerUtil.f4173m);
                                } else if (defaultSensor2 != null) {
                                    SystemLayerUtil.f4174n.registerListener(SystemLayerUtil.f4176p, defaultSensor2, SystemLayerUtil.f4173m);
                                }
                            } catch (Exception unused2) {
                                ULog.m10328i("sensor exception");
                            }
                        }
                    }, (new Random().nextInt(3) * IjkMediaCodecInfo.RANK_MAX) + 4000);
                }
            }
        }
    }

    /* renamed from: a */
    public static synchronized boolean m10817a() {
        boolean z;
        synchronized (SystemLayerUtil.class) {
            z = f4163c;
        }
        return z;
    }
}
