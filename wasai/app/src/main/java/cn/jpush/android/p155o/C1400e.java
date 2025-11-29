package cn.jpush.android.p155o;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.helper.C1382g;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p138aa.C1304c;
import cn.jpush.android.p141ad.C1333i;
import com.p416ut.device.AidConstants;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.o.e */
/* loaded from: classes.dex */
public class C1400e {

    /* renamed from: a */
    private final LocationManager f6860a;

    /* renamed from: b */
    private Context f6861b;

    /* renamed from: c */
    private Handler f6862c;

    /* renamed from: e */
    private volatile C1403a f6864e;

    /* renamed from: f */
    private volatile C1404b f6865f;

    /* renamed from: d */
    private HashMap<String, JSONObject> f6863d = new HashMap<>();

    /* renamed from: g */
    private boolean f6866g = false;

    /* renamed from: cn.jpush.android.o.e$a */
    /* loaded from: classes.dex */
    public class C1403a {

        /* renamed from: a */
        public long f6869a;

        /* renamed from: b */
        public double f6870b;

        /* renamed from: c */
        public double f6871c;

        public C1403a() {
        }

        /* renamed from: a */
        public void m18228a(Context context) {
            String m = C1352a.m18452m(context);
            if (!TextUtils.isEmpty(m)) {
                Logger.m18398d("GeofencePullHelper", "last pull state:" + m);
                try {
                    m18226a(new JSONObject(m));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }

        /* renamed from: a */
        public void m18227a(Context context, JSONObject jSONObject) {
            if (jSONObject != null) {
                Logger.m18398d("GeofencePullHelper", "saveGeofenceLastPullState:" + jSONObject.toString());
                m18226a(jSONObject);
                C1352a.m18463f(C1400e.this.f6861b, jSONObject.toString());
            }
        }

        /* renamed from: a */
        public void m18226a(JSONObject jSONObject) {
            C1400e.this.f6864e.f6870b = jSONObject.optDouble("lat", 200.0d);
            C1400e.this.f6864e.f6871c = jSONObject.optDouble("lng", 200.0d);
            C1400e.this.f6864e.f6869a = jSONObject.optLong("time", 0L);
        }
    }

    /* renamed from: cn.jpush.android.o.e$b */
    /* loaded from: classes.dex */
    public class C1404b {

        /* renamed from: a */
        public int f6873a = 1800;

        /* renamed from: b */
        public int f6874b = 10800;

        /* renamed from: c */
        public int f6875c = 900;

        /* renamed from: d */
        public int f6876d = 20;

        public C1404b() {
        }

        /* renamed from: a */
        private void m18223a(JSONObject jSONObject) {
            C1400e.this.f6865f.f6873a = jSONObject.optInt("minInterval", C1400e.this.f6865f.f6873a);
            C1400e.this.f6865f.f6874b = jSONObject.optInt("nextInterval", C1400e.this.f6865f.f6874b);
            C1400e.this.f6865f.f6875c = jSONObject.optInt("minLBSInterval", C1400e.this.f6865f.f6875c);
            C1400e.this.f6865f.f6876d = jSONObject.optInt("minLBSKilo", C1400e.this.f6865f.f6876d);
        }

        /* renamed from: a */
        private void m18222a(JSONObject jSONObject, JSONObject jSONObject2, String str, int i) {
            if (jSONObject.has(str)) {
                jSONObject2.put(str, i);
            }
        }

        /* renamed from: a */
        public void m18225a(Context context) {
            String l = C1352a.m18453l(context);
            if (!TextUtils.isEmpty(l)) {
                Logger.m18398d("GeofencePullHelper", "pull limit:" + l);
                try {
                    m18223a(new JSONObject(l));
                } catch (Throwable unused) {
                }
            }
        }

        /* renamed from: a */
        public void m18224a(Context context, JSONObject jSONObject) {
            if (jSONObject != null) {
                try {
                    m18223a(jSONObject);
                    JSONObject jSONObject2 = new JSONObject();
                    m18222a(jSONObject, jSONObject2, "minInterval", C1400e.this.f6865f.f6873a);
                    m18222a(jSONObject, jSONObject2, "nextInterval", C1400e.this.f6865f.f6874b);
                    m18222a(jSONObject, jSONObject2, "minLBSInterval", C1400e.this.f6865f.f6875c);
                    m18222a(jSONObject, jSONObject2, "minLBSKilo", C1400e.this.f6865f.f6876d);
                    C1352a.m18465e(context, jSONObject2.toString());
                } catch (Throwable unused) {
                    Logger.m18398d("GeofencePullHelper", "save limit failed");
                }
            }
        }
    }

    public C1400e(Context context) {
        this.f6861b = context.getApplicationContext();
        this.f6860a = (LocationManager) this.f6861b.getSystemService("location");
        m18239c();
        m18230i();
        m18229j();
    }

    /* renamed from: a */
    private void m18249a(double d, double d2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lat", d);
            jSONObject.put("lng", d2);
            jSONObject.put("time", System.currentTimeMillis() / 1000);
            long a = C1382g.m18350a();
            Logger.m18397dd("GeofencePullHelper", "will send report geo request:" + jSONObject + ",requestid:" + a);
            HashMap<String, JSONObject> hashMap = this.f6863d;
            StringBuilder sb = new StringBuilder();
            sb.append(a);
            sb.append("");
            hashMap.put(sb.toString(), jSONObject);
            JCoreHelper.sendRequest(this.f6861b, JPushConstants.SDK_TYPE, 37, 1, a, 0L, C1304c.m18773c(jSONObject.toString()));
        } catch (Throwable th) {
            Logger.m18397dd("GeofencePullHelper", "send report geo request failed:" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18248a(long j) {
        StringBuilder sb = new StringBuilder();
        sb.append("pull geofence after ");
        long j2 = j * 1000;
        sb.append(j2);
        sb.append("ms");
        Logger.m18397dd("GeofencePullHelper", sb.toString());
        Handler handler = this.f6862c;
        if (handler != null) {
            if (handler.hasMessages(AidConstants.EVENT_REQUEST_STARTED)) {
                this.f6862c.removeMessages(AidConstants.EVENT_REQUEST_STARTED);
            }
            this.f6862c.sendEmptyMessageDelayed(AidConstants.EVENT_REQUEST_STARTED, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m18242b(long j) {
        StringBuilder sb = new StringBuilder();
        sb.append("compile loc after ");
        long j2 = j * 1000;
        sb.append(j2);
        sb.append("ms");
        Logger.m18397dd("GeofencePullHelper", sb.toString());
        Handler handler = this.f6862c;
        if (handler != null) {
            if (handler.hasMessages(1002)) {
                this.f6862c.removeMessages(1002);
            }
            this.f6862c.sendEmptyMessageDelayed(1002, j2);
        }
    }

    /* renamed from: c */
    private void m18239c() {
        try {
            HandlerThread handlerThread = new HandlerThread("jg_gph_thread") { // from class: cn.jpush.android.o.e.1
                @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        super.run();
                    } catch (RuntimeException e) {
                        Logger.m18396e("GeofencePullHelper", "handler thread run e:" + e + "  t=" + Thread.currentThread().getName() + "_" + Thread.currentThread().getId());
                    }
                }
            };
            handlerThread.start();
            this.f6862c = new Handler(handlerThread.getLooper()) { // from class: cn.jpush.android.o.e.2
                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                @Override // android.os.Handler
                @SuppressLint({"MissingPermission"})
                public void handleMessage(Message message) {
                    switch (message.what) {
                        case AidConstants.EVENT_REQUEST_STARTED /* 1000 */:
                            C1400e eVar = C1400e.this;
                            eVar.m18248a(eVar.f6865f.f6874b);
                            break;
                        case 1001:
                            break;
                        case 1002:
                            if (C1400e.this.m18232g()) {
                                C1400e.this.m18248a(0L);
                            }
                            C1400e eVar2 = C1400e.this;
                            eVar2.m18242b(eVar2.f6865f.f6875c);
                            return;
                        default:
                            return;
                    }
                    C1400e.this.m18233f();
                }
            };
        } catch (Throwable th) {
            Logger.m18387ww("GeofencePullHelper", "init geofence pull handler failed:" + th);
        }
    }

    /* renamed from: d */
    private void m18237d() {
        Logger.m18397dd("GeofencePullHelper", "start schedule geofence pull");
        m18248a((m18231h() || m18232g()) ? 0L : this.f6865f.f6874b);
        m18242b(this.f6865f.f6875c);
    }

    /* renamed from: e */
    private void m18235e() {
        Logger.m18397dd("GeofencePullHelper", "stop schedule geofence pull");
        Handler handler = this.f6862c;
        if (handler != null) {
            if (handler.hasMessages(AidConstants.EVENT_REQUEST_STARTED)) {
                this.f6862c.removeMessages(AidConstants.EVENT_REQUEST_STARTED);
            }
            if (this.f6862c.hasMessages(1001)) {
                this.f6862c.removeMessages(1001);
            }
            if (this.f6862c.hasMessages(1002)) {
                this.f6862c.removeMessages(1002);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    /* renamed from: f */
    public void m18233f() {
        Logger.m18397dd("GeofencePullHelper", "try pull...");
        Location a = C1396b.m18279a(this.f6861b, this.f6860a);
        if (a == null) {
            Logger.m18397dd("GeofencePullHelper", "stop pull,get loction failed");
        } else {
            m18249a(a.getLatitude(), a.getLongitude());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public boolean m18232g() {
        Location a = C1396b.m18279a(this.f6861b, this.f6860a);
        if (a != null) {
            double a2 = C1333i.m18581a(a.getLongitude(), a.getLatitude(), this.f6864e.f6871c, this.f6864e.f6870b);
            Logger.m18398d("GeofencePullHelper", "check current distance to last pull distance:" + a2 + ",lbsKilo:" + (this.f6865f.f6876d * AidConstants.EVENT_REQUEST_STARTED));
            if (a2 > this.f6865f.f6876d * AidConstants.EVENT_REQUEST_STARTED) {
                return true;
            }
        }
        Logger.m18397dd("GeofencePullHelper", "loc limit");
        return false;
    }

    /* renamed from: h */
    private boolean m18231h() {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        long j = this.f6864e.f6869a;
        Logger.m18397dd("GeofencePullHelper", "lastPullTime:" + j + ",currentTime:" + currentTimeMillis + ",minInterval:" + this.f6865f.f6873a);
        if (currentTimeMillis - j >= this.f6865f.f6873a) {
            return true;
        }
        Logger.m18397dd("GeofencePullHelper", "time limit");
        return false;
    }

    /* renamed from: i */
    private void m18230i() {
        this.f6864e = new C1403a();
        this.f6864e.m18228a(this.f6861b);
    }

    /* renamed from: j */
    private void m18229j() {
        this.f6865f = new C1404b();
        this.f6865f.m18225a(this.f6861b);
        this.f6866g = C1352a.m18454k(this.f6861b);
    }

    /* renamed from: a */
    public void m18250a() {
        Logger.m18398d("GeofencePullHelper", "onLogin");
        if (!this.f6866g) {
            Logger.m18397dd("GeofencePullHelper", "do not support pull");
        } else {
            m18237d();
        }
    }

    /* renamed from: a */
    public void m18247a(long j, int i, C1397c cVar) {
        HashMap<String, JSONObject> hashMap = this.f6863d;
        JSONObject remove = hashMap.remove(j + "");
        if (i == JPushInterface.ErrorCode.TIMEOUT) {
            Logger.m18397dd("GeofencePullHelper", "pull geo is timeout,requestid:" + j);
        } else if (remove == null) {
            Logger.m18397dd("GeofencePullHelper", "can not find request from requestid:" + j);
        } else {
            JSONObject a = cVar.m18277a();
            if (a == null) {
                Logger.m18397dd("GeofencePullHelper", "onPullResponse empty pull response");
                return;
            }
            this.f6865f.m18224a(this.f6861b, a);
            JSONArray b = cVar.m18276b();
            if (b == null) {
                b = new JSONArray();
            }
            Logger.m18397dd("GeofencePullHelper", "onPullResponse:" + b);
            if (b.length() == 0) {
                this.f6866g = false;
                C1352a.m18472c(this.f6861b, this.f6866g);
                m18235e();
            }
            this.f6864e.m18227a(this.f6861b, remove);
            C1398d.m18275a().m18265a(b);
        }
    }

    /* renamed from: a */
    public void m18246a(C1395a aVar) {
        if (aVar != null) {
            int a = aVar.m18280a();
            Logger.m18398d("GeofencePullHelper", "control pull geo type:" + a);
            boolean z = false;
            if (this.f6866g ^ (a == 1)) {
                if (a == 1) {
                    z = true;
                }
                this.f6866g = z;
                C1352a.m18472c(this.f6861b, this.f6866g);
                if (this.f6866g) {
                    m18237d();
                } else {
                    m18235e();
                }
            }
        }
    }

    /* renamed from: b */
    public void m18243b() {
        Logger.m18398d("GeofencePullHelper", "onTcpDisconnected");
        m18235e();
    }
}
