package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import com.alipay.sdk.app.OpenAuthTask;
import com.one.cucumber.constants.C8899c;
import com.umeng.commonsdk.framework.C15971b;
import com.umeng.commonsdk.framework.C15973d;
import com.umeng.commonsdk.internal.C15987c;
import com.umeng.commonsdk.internal.C15988d;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.commonsdk.statistics.p407a.C16113b;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p477jc.chatinput.menu.Menu;

/* renamed from: com.umeng.commonsdk.internal.utils.n */
/* loaded from: classes5.dex */
public class C16013n {

    /* renamed from: a */
    private static final String f49711a = "info";

    /* renamed from: b */
    private static final String f49712b = "stat";

    /* renamed from: c */
    private static boolean f49713c = false;

    /* renamed from: d */
    private static HandlerThread f49714d = null;

    /* renamed from: e */
    private static Context f49715e = null;

    /* renamed from: f */
    private static int f49716f = 0;

    /* renamed from: g */
    private static int f49717g = 0;

    /* renamed from: h */
    private static int f49718h = 0;

    /* renamed from: i */
    private static int f49719i = 1;

    /* renamed from: j */
    private static long f49720j = 0;

    /* renamed from: k */
    private static long f49721k = 0;

    /* renamed from: l */
    private static final int f49722l = 40;

    /* renamed from: m */
    private static final int f49723m = 50000;

    /* renamed from: n */
    private static SensorManager f49724n;

    /* renamed from: o */
    private static ArrayList<float[]> f49725o = new ArrayList<>();

    /* renamed from: p */
    private static SensorEventListener f49726p = new SensorEventListener() { // from class: com.umeng.commonsdk.internal.utils.n.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (C16013n.f49717g < 15) {
                C16013n.m24483c();
                return;
            }
            if (C16013n.f49716f < 20) {
                C16013n.m24479e();
                C16013n.f49725o.add(sensorEvent.values);
            }
            if (C16013n.f49716f == 20) {
                C16013n.m24479e();
                if (C16013n.f49719i == 1) {
                    long unused = C16013n.f49720j = System.currentTimeMillis();
                }
                if (C16013n.f49719i == 2) {
                    long unused2 = C16013n.f49721k = System.currentTimeMillis();
                }
                C16013n.m24474h();
                C16013n.m24470l();
            }
        }
    };

    /* renamed from: com.umeng.commonsdk.internal.utils.n$a */
    /* loaded from: classes5.dex */
    public static class C16016a {

        /* renamed from: a */
        public int f49729a;

        /* renamed from: b */
        public int f49730b;

        /* renamed from: c */
        public long f49731c;
    }

    /* renamed from: c */
    static /* synthetic */ int m24483c() {
        int i = f49717g;
        f49717g = i + 1;
        return i;
    }

    /* renamed from: e */
    static /* synthetic */ int m24479e() {
        int i = f49716f;
        f49716f = i + 1;
        return i;
    }

    /* renamed from: h */
    static /* synthetic */ int m24474h() {
        int i = f49719i;
        f49719i = i + 1;
        return i;
    }

    /* renamed from: a */
    public static List<Sensor> m24487a(Context context) {
        if (context == null) {
            return null;
        }
        return ((SensorManager) context.getSystemService(C16041ao.f49848aa)).getSensorList(-1);
    }

    /* renamed from: b */
    public static void m24484b(Context context) {
        if (context != null && !m24490a()) {
            f49713c = true;
            f49715e = context.getApplicationContext();
            String a = C15973d.m24674a(context);
            String packageName = context.getPackageName();
            if (a != null && a.equals(packageName)) {
                f49724n = (SensorManager) context.getSystemService(C16041ao.f49848aa);
                final Sensor defaultSensor = f49724n.getDefaultSensor(4);
                final Sensor defaultSensor2 = f49724n.getDefaultSensor(1);
                if (defaultSensor != null) {
                    f49718h = 4;
                    f49724n.registerListener(f49726p, defaultSensor, 50000);
                } else if (defaultSensor2 != null) {
                    f49718h = 1;
                    f49724n.registerListener(f49726p, defaultSensor2, 50000);
                }
                int nextInt = (new Random().nextInt(3) * 1000) + OpenAuthTask.f5402d;
                f49714d = new HandlerThread("sensor_thread");
                f49714d.start();
                new Handler(f49714d.getLooper()).postDelayed(new Runnable() { // from class: com.umeng.commonsdk.internal.utils.n.2
                    @Override // java.lang.Runnable
                    public void run() {
                        int unused = C16013n.f49716f = 0;
                        if (defaultSensor != null) {
                            C16013n.f49724n.registerListener(C16013n.f49726p, defaultSensor, 50000);
                        } else if (defaultSensor2 != null) {
                            C16013n.f49724n.registerListener(C16013n.f49726p, defaultSensor2, 50000);
                        }
                    }
                }, nextInt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static void m24470l() {
        SensorManager sensorManager = f49724n;
        if (sensorManager != null) {
            sensorManager.unregisterListener(f49726p);
        }
        if (f49725o.size() == 40) {
            m24476f(f49715e);
            ArrayList<float[]> arrayList = f49725o;
            if (arrayList != null) {
                arrayList.clear();
            }
            HandlerThread handlerThread = f49714d;
            if (handlerThread != null) {
                handlerThread.quit();
                f49714d = null;
            }
            f49715e = null;
            f49713c = false;
        }
    }

    /* renamed from: c */
    public static JSONArray m24482c(Context context) {
        String string;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f49711a, 0);
        if (sharedPreferences == null || (string = sharedPreferences.getString(f49712b, null)) == null) {
            return null;
        }
        try {
            return new JSONArray(string);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: f */
    private static void m24476f(Context context) {
        int i;
        if (context != null) {
            try {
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
                        jSONObject2.put("x", f49725o.get(i3)[0]);
                        jSONObject2.put("y", f49725o.get(i3)[1]);
                        jSONObject2.put("z", f49725o.get(i3)[2]);
                        jSONArray2.put(jSONObject2);
                        i3++;
                    }
                    if (f49718h == 4) {
                        jSONObject.put(C8899c.C8901b.f28962g, jSONArray2);
                    } else if (f49718h == 1) {
                        jSONObject.put("a", jSONArray2);
                    }
                    if (i2 == 0) {
                        jSONObject.put("ts", f49720j);
                    } else {
                        jSONObject.put("ts", f49721k);
                    }
                    jSONArray.put(jSONObject);
                    C15971b.m24681a(context, C15987c.f49628l, C15988d.m24619a(context).m24620a(), jSONArray.toString());
                }
            } catch (Exception e) {
                C16030ag.m24421a(context, e);
            }
        }
    }

    /* renamed from: d */
    public static void m24480d(Context context) {
        if (context != null) {
            context.getApplicationContext().getSharedPreferences(f49711a, 0).edit().remove(f49712b).commit();
        }
    }

    /* renamed from: a */
    public static synchronized boolean m24490a() {
        boolean z;
        synchronized (C16013n.class) {
            z = f49713c;
        }
        return z;
    }

    /* renamed from: e */
    public static List<C16016a> m24478e(Context context) {
        if (context == null || !C16113b.m24025a(context, "android.permission.CAMERA")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                CameraManager cameraManager = (CameraManager) context.getSystemService(Menu.TAG_CAMERA);
                for (String str : cameraManager.getCameraIdList()) {
                    Size size = (Size) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
                    if (size != null) {
                        C16016a aVar = new C16016a();
                        aVar.f49729a = size.getWidth();
                        aVar.f49730b = size.getHeight();
                        aVar.f49731c = System.currentTimeMillis();
                        arrayList.add(aVar);
                    }
                }
            }
        } catch (Exception unused) {
            C16138j.m23891c("camera access exception");
        }
        return arrayList;
    }
}
