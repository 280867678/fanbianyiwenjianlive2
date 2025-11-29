package com.umeng.commonsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.aa;
import com.umeng.analytics.pro.am;
import com.umeng.analytics.pro.ao;
import com.umeng.analytics.pro.ap;
import com.umeng.analytics.pro.aq;
import com.umeng.analytics.pro.l;
import com.umeng.analytics.pro.o;
import com.umeng.commonsdk.UMConfigureImpl;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.SelfChecker;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.listener.OnGetOaidListener;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.h;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.commonsdk.utils.onMessageSendListener;
import com.umeng.commonsdk.vchannel.Sender;
import java.io.File;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* compiled from: UMInternalDataProtocol.java */
/* loaded from: classes6.dex */
public class c implements UMLogDataProtocol {

    /* renamed from: a */
    public static final String f5170a = "um_policy_grant";

    /* renamed from: b */
    public static final String f5171b = "preInitInvokedFlag";
    public static final String c = "policyGrantInvokedFlag";
    public static final String d = "policyGrantResult";
    private static int f = 1;
    private static final String g = "info";
    private static final String h = "stat";
    private static Class<?> i;
    private static Method j;
    private static Method k;
    private static Method l;
    private static boolean m;
    private Context e;

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void removeCacheData(Object obj) {
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public JSONObject setupReportData(long j2) {
        return null;
    }

    static {
        c();
    }

    private static void c() {
        try {
            Class<?> cls = Class.forName("com.umeng.umzid.ZIDManager");
            if (cls == null) {
                return;
            }
            i = cls;
            Method declaredMethod = cls.getDeclaredMethod("getInstance", new Class[0]);
            if (declaredMethod != null) {
                j = declaredMethod;
            }
            Method declaredMethod2 = i.getDeclaredMethod("getZID", Context.class);
            if (declaredMethod2 != null) {
                k = declaredMethod2;
            }
            Method declaredMethod3 = i.getDeclaredMethod("getSDKVersion", new Class[0]);
            if (declaredMethod3 == null) {
                return;
            }
            l = declaredMethod3;
        } catch (Throwable unused) {
        }
    }

    public String a() {
        Method method;
        Class<?> cls = i;
        if (cls == null || (method = j) == null || k == null) {
            return "";
        }
        try {
            Object invoke = method.invoke(cls, new Object[0]);
            return invoke != null ? (String) k.invoke(invoke, this.e) : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String b() {
        Method method;
        Class<?> cls = i;
        if (cls == null || (method = j) == null || l == null) {
            return "";
        }
        try {
            Object invoke = method.invoke(cls, new Object[0]);
            return invoke != null ? (String) l.invoke(invoke, new Object[0]) : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public c(Context context) {
        if (context != null) {
            this.e = context.getApplicationContext();
        }
    }

    private void a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.umeng.commonsdk.statistics.b.a("appkey"), UMGlobalContext.getInstance(context).getAppkey());
            jSONObject.put(com.umeng.commonsdk.statistics.b.a("app_version"), UMGlobalContext.getInstance(context).getAppVersion());
            jSONObject.put(com.umeng.commonsdk.statistics.b.a(am.x), "Android");
            JSONObject buildZeroEnvelopeWithExtHeader = UMEnvelopeBuild.buildZeroEnvelopeWithExtHeader(context, jSONObject, null, UMServerURL.ZCFG_PATH);
            if (buildZeroEnvelopeWithExtHeader != null && buildZeroEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文失败.");
            } else {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文 成功!!!");
            }
        } catch (Throwable unused) {
        }
    }

    private void b(Context context) {
        try {
            String imprintProperty = UMEnvelopeBuild.imprintProperty(context, am.g, "");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.umeng.commonsdk.statistics.b.a("appkey"), UMGlobalContext.getInstance(context).getAppkey());
            jSONObject.put(com.umeng.commonsdk.statistics.b.a(am.g), imprintProperty);
            JSONObject buildSilentEnvelopeWithExtHeader = UMEnvelopeBuild.buildSilentEnvelopeWithExtHeader(context, jSONObject, null, UMServerURL.SILENT_HEART_BEAT);
            if (buildSilentEnvelopeWithExtHeader != null && buildSilentEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 构建心跳报文失败.");
            } else {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 构建心跳报文 成功!!!");
            }
        } catch (Throwable unused) {
        }
    }

    private void d() {
        ao a2 = ao.a(this.e);
        ap a3 = a2.a(aq.c);
        if (a3 != null) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建成真正信封。");
            try {
                String str = a3.f4974a;
                String str2 = a3.f4975b;
                JSONObject a4 = new com.umeng.commonsdk.statistics.b().a(this.e.getApplicationContext(), new JSONObject(a3.c), new JSONObject(a3.d), a3.e, str2, a3.f);
                if (a4 != null && a4.has("exception")) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建真正信封 失败。删除二级缓存记录");
                } else {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建真正信封 成功! 删除二级缓存记录。");
                }
                a2.a(aq.c, str);
                a2.b();
            } catch (Throwable unused) {
            }
        }
    }

    private static void c(final Context context) {
        new Thread(new Runnable() { // from class: com.umeng.commonsdk.internal.c.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(h.f5246a, 0);
                    long currentTimeMillis = System.currentTimeMillis();
                    String a2 = aa.a(context);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (!TextUtils.isEmpty(a2) && sharedPreferences != null) {
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        edit.putString(h.c, (currentTimeMillis2 - currentTimeMillis) + "");
                        edit.commit();
                    }
                    if (sharedPreferences != null) {
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        edit2.putString(h.f5247b, a2);
                        edit2.commit();
                    }
                    UMConfigureImpl.removeInterruptFlag();
                } catch (Throwable unused) {
                }
            }
        }).start();
    }

    private static void a(Context context, final OnGetOaidListener onGetOaidListener) {
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        new Thread(new Runnable() { // from class: com.umeng.commonsdk.internal.c.2
            @Override // java.lang.Runnable
            public void run() {
                String a2 = aa.a(applicationContext);
                OnGetOaidListener onGetOaidListener2 = onGetOaidListener;
                if (onGetOaidListener2 != null) {
                    onGetOaidListener2.onGetOaid(a2);
                }
            }
        }).start();
    }

    private static void d(final Context context) {
        if (FieldManager.allow(com.umeng.commonsdk.utils.c.G)) {
            a(context, new OnGetOaidListener() { // from class: com.umeng.commonsdk.internal.c.3
                @Override // com.umeng.commonsdk.listener.OnGetOaidListener
                public void onGetOaid(String str) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    try {
                        SharedPreferences sharedPreferences = context.getSharedPreferences(h.f5246a, 0);
                        if (sharedPreferences == null || sharedPreferences.getString(h.f5247b, "").equalsIgnoreCase(str)) {
                            return;
                        }
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 更新本地缓存OAID");
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        edit.putString(h.f5247b, str);
                        edit.commit();
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    private void e() {
        if (!m) {
            if (!FieldManager.allow(com.umeng.commonsdk.utils.c.G)) {
                return;
            }
            m = true;
            a(this.e, new OnGetOaidListener() { // from class: com.umeng.commonsdk.internal.c.4
                {
                    c.this = this;
                }

                @Override // com.umeng.commonsdk.listener.OnGetOaidListener
                public void onGetOaid(String str) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> OAID云控参数更新(不采集->采集)：采集完成");
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            SharedPreferences sharedPreferences = c.this.e.getSharedPreferences(h.f5246a, 0);
                            if (sharedPreferences != null) {
                                SharedPreferences.Editor edit = sharedPreferences.edit();
                                edit.putString(h.f5247b, str);
                                edit.commit();
                            }
                        } catch (Throwable unused) {
                        }
                        UMWorkDispatch.sendEvent(c.this.e, a.w, b.a(c.this.e).a(), null);
                        return;
                    }
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> oaid返回null或者空串，不需要 伪冷启动。");
                }
            });
        } else if (FieldManager.allow(com.umeng.commonsdk.utils.c.G)) {
        } else {
            m = false;
        }
    }

    private void f() {
        if (FieldManager.allow(com.umeng.commonsdk.utils.c.G)) {
            m = true;
            UMConfigureImpl.registerInterruptFlag();
            UMConfigureImpl.init(this.e);
            f++;
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 要读取 oaid，需等待读取结果.");
            UMConfigureImpl.registerMessageSendListener(new onMessageSendListener() { // from class: com.umeng.commonsdk.internal.c.5
                {
                    c.this = this;
                }

                @Override // com.umeng.commonsdk.utils.onMessageSendListener
                public void onMessageSend() {
                    if (c.this.e != null) {
                        UMWorkDispatch.sendEvent(c.this.e, a.x, b.a(c.this.e).a(), null);
                    }
                    UMConfigureImpl.removeMessageSendListener(this);
                }
            });
            c(this.e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x01fb A[Catch: all -> 0x03d6, TryCatch #0 {all -> 0x03d6, blocks: (B:21:0x007e, B:25:0x00ae, B:32:0x00c6, B:34:0x00e0, B:36:0x00e6, B:37:0x00f6, B:39:0x011f, B:45:0x0129, B:47:0x012d, B:49:0x013f, B:67:0x01b7, B:69:0x01ce, B:71:0x01d9, B:74:0x01e0, B:76:0x01e6, B:78:0x01f1, B:82:0x01fb, B:84:0x0201, B:86:0x020d, B:88:0x0214), top: B:19:0x0079 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0214 A[Catch: all -> 0x03d6, TRY_LEAVE, TryCatch #0 {all -> 0x03d6, blocks: (B:21:0x007e, B:25:0x00ae, B:32:0x00c6, B:34:0x00e0, B:36:0x00e6, B:37:0x00f6, B:39:0x011f, B:45:0x0129, B:47:0x012d, B:49:0x013f, B:67:0x01b7, B:69:0x01ce, B:71:0x01d9, B:74:0x01e0, B:76:0x01e6, B:78:0x01f1, B:82:0x01fb, B:84:0x0201, B:86:0x020d, B:88:0x0214), top: B:19:0x0079 }] */
    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void workEvent(Object obj, int i2) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor edit;
        boolean z = true;
        boolean z2 = false;
        ULog.i("walle", "[internal] workEvent");
        if (com.umeng.commonsdk.utils.b.a()) {
            if (32802 != i2) {
                return;
            }
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 静默模式：进入心跳处理逻辑!");
            long currentTimeMillis = System.currentTimeMillis();
            long b2 = com.umeng.commonsdk.utils.b.b(this.e);
            boolean e = com.umeng.commonsdk.utils.b.e(this.e);
            if (com.umeng.commonsdk.utils.b.a(b2, currentTimeMillis, com.umeng.commonsdk.utils.b.a(this.e))) {
                if (!UMFrUtils.hasEnvelopeFile(this.e, UMLogDataProtocol.UMBusinessType.U_Silent)) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 构建静默心跳信封.");
                    b(this.e);
                } else {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 静默心跳信封文件已存在，尝试发送之!");
                }
                UMEnvelopeBuild.registerNetReceiver(this.e);
            }
            if (e) {
                return;
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> send REBUILD_DB msg in silent mode.");
            Context context = this.e;
            UMWorkDispatch.sendEvent(context, o.a.p, CoreProtocol.getInstance(context), null, 2000L);
            return;
        }
        try {
            switch (i2) {
                case a.f /* 32769 */:
                    ULog.i("walle", "[internal] workEvent send envelope");
                    try {
                        long currentTimeMillis2 = System.currentTimeMillis();
                        String a2 = aa.a(this.e);
                        long currentTimeMillis3 = System.currentTimeMillis();
                        if (!TextUtils.isEmpty(a2) && (sharedPreferences = this.e.getSharedPreferences(h.f5246a, 0)) != null) {
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            edit2.putString(h.f5247b, a2);
                            edit2.putString(h.c, (currentTimeMillis3 - currentTimeMillis2) + "");
                            edit2.commit();
                        }
                    } catch (Throwable unused) {
                    }
                    Class<?> cls = Class.forName("com.umeng.commonsdk.internal.UMInternalManagerAgent");
                    if (cls == null) {
                        return;
                    }
                    cls.getMethod("sendInternalEnvelopeByStateful2", Context.class).invoke(cls, this.e);
                    return;
                case a.g /* 32770 */:
                case a.i /* 32772 */:
                case 32773:
                case 32778:
                case 32780:
                case a.q /* 32782 */:
                case a.r /* 32783 */:
                case 32789:
                case 32794:
                case 32795:
                case 32796:
                case 32797:
                case 32798:
                case 32799:
                default:
                    return;
                case a.h /* 32771 */:
                    ULog.i("walle", "[internal] workEvent cache battery, event is " + obj.toString());
                    Class<?> cls2 = Class.forName("com.umeng.commonsdk.internal.utils.UMInternalUtilsAgent");
                    if (cls2 == null) {
                        return;
                    }
                    cls2.getMethod("saveBattery", Context.class, String.class).invoke(cls2, this.e, (String) obj);
                    return;
                case a.k /* 32774 */:
                    Class<?> cls3 = Class.forName("com.umeng.commonsdk.internal.utils.ApplicationLayerUtilAgent");
                    if (cls3 == null) {
                        return;
                    }
                    cls3.getMethod("wifiChange", Context.class).invoke(cls3, this.e);
                    return;
                case a.l /* 32775 */:
                    Class<?> cls4 = Class.forName("com.umeng.commonsdk.internal.utils.InfoPreferenceAgent");
                    if (cls4 == null) {
                        return;
                    }
                    cls4.getMethod("saveUA", Context.class, String.class).invoke(cls4, this.e, (String) obj);
                    return;
                case a.m /* 32776 */:
                    SharedPreferences sharedPreferences2 = this.e.getApplicationContext().getSharedPreferences(g, 0);
                    if (sharedPreferences2 == null) {
                        return;
                    }
                    sharedPreferences2.edit().putString(h, (String) obj).commit();
                    return;
                case a.n /* 32777 */:
                    ULog.i("walle", "[internal] workEvent send envelope");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(am.aN, a.e);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(am.au, new JSONObject());
                    JSONObject buildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(this.e, jSONObject, jSONObject2);
                    if (buildEnvelopeWithExtHeader == null || buildEnvelopeWithExtHeader.has("exception")) {
                        return;
                    }
                    ULog.i("walle", "[internal] workEvent send envelope back, result is ok");
                    return;
                case a.o /* 32779 */:
                    Sender.handleEvent(this.e, (com.umeng.commonsdk.vchannel.b) obj);
                    return;
                case a.p /* 32781 */:
                    if (!UMFrUtils.hasEnvelopeFile(this.e, UMLogDataProtocol.UMBusinessType.U_ZeroEnv)) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文");
                        a(this.e);
                        return;
                    }
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 零号报文信封文件已存在，尝试发送之!");
                    return;
                case a.s /* 32784 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 零号报文流程，接收到云控配置加载成功通知(成功收到零号报文应答)。");
                    f();
                    f--;
                    g();
                    return;
                case a.t /* 32785 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [有状态]接收到消费二级缓存数据通知.");
                    if (ao.a(this.e).c()) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [有状态]已消费完毕,二级缓存数据库为空.");
                        return;
                    }
                    d();
                    if (UMWorkDispatch.eventHasExist(a.t)) {
                        return;
                    }
                    Context context2 = this.e;
                    UMWorkDispatch.sendEvent(context2, a.t, b.a(context2).a(), null);
                    return;
                case a.u /* 32786 */:
                    UMCrashManager.buildEnvelope(this.e, obj);
                    return;
                case a.v /* 32787 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查动作。");
                    String a3 = com.umeng.commonsdk.stateless.d.a(this.e, false);
                    String a4 = com.umeng.commonsdk.stateless.d.a(this.e, true);
                    if (!TextUtils.isEmpty(a3)) {
                        File file = new File(a3);
                        if (file.exists() && file.isDirectory()) {
                            z2 = true;
                        }
                    }
                    if (!TextUtils.isEmpty(a4)) {
                        File file2 = new File(a4);
                        if (file2.exists() && file2.isDirectory()) {
                            if (!z) {
                                if (!com.umeng.commonsdk.stateless.b.a()) {
                                    new com.umeng.commonsdk.stateless.b(this.e);
                                    com.umeng.commonsdk.stateless.b.b();
                                    return;
                                }
                                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查，Sender已创建，不需要处理。");
                                return;
                            }
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查，没有需要处理的目录，不需要处理。");
                            return;
                        }
                    }
                    z = z2;
                    if (!z) {
                    }
                    break;
                case a.w /* 32788 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新，触发 伪冷启动。");
                    com.umeng.commonsdk.statistics.b.a();
                    e();
                    if (FieldManager.allow(com.umeng.commonsdk.utils.c.E) && !UMWorkDispatch.eventHasExist()) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新 前台计数器功能 打开，触发 5秒周期检查机制");
                        Context context3 = this.e;
                        UMWorkDispatch.sendEventEx(context3, o.a.D, CoreProtocol.getInstance(context3), null, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                    }
                    if (!FieldManager.allow(com.umeng.commonsdk.utils.c.F)) {
                        return;
                    }
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新 FirstResume功能 打开，触发 trigger");
                    l.a(this.e).b(this.e);
                    return;
                case a.x /* 32790 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 成功接收到(OAID)读取结束通知。");
                    f--;
                    g();
                    return;
                case a.y /* 32791 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 正常冷启动流程，接收到云控配置加载成功通知。");
                    d(this.e);
                    com.umeng.commonsdk.a.a(this.e);
                    e(this.e);
                    return;
                case a.z /* 32792 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 保存隐私授权结果.");
                    if (!(obj instanceof Integer)) {
                        return;
                    }
                    int intValue = ((Integer) obj).intValue();
                    SharedPreferences sharedPreferences3 = this.e.getApplicationContext().getSharedPreferences(f5170a, 0);
                    if (sharedPreferences3 == null) {
                        return;
                    }
                    sharedPreferences3.edit().putInt("policyGrantResult", intValue).commit();
                    return;
                case a.A /* 32793 */:
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 保存preInit执行结果及授权API是否调用结果.");
                    if (!(obj instanceof JSONObject)) {
                        return;
                    }
                    JSONObject jSONObject3 = (JSONObject) obj;
                    if (!jSONObject3.has(a.H)) {
                        return;
                    }
                    int i3 = jSONObject3.getInt(a.H);
                    int i4 = jSONObject3.getInt(a.I);
                    int i5 = jSONObject3.getInt("policyGrantResult");
                    SharedPreferences sharedPreferences4 = this.e.getApplicationContext().getSharedPreferences(f5170a, 0);
                    if (sharedPreferences4 != null && (edit = sharedPreferences4.edit()) != null) {
                        edit.putInt(f5171b, i3);
                        edit.putInt(c, i4);
                        edit.putInt("policyGrantResult", i5);
                        edit.commit();
                    }
                    File filesDir = this.e.getFilesDir();
                    File file3 = new File(filesDir.getAbsolutePath() + File.separator + aq.m);
                    if (file3.exists()) {
                        return;
                    }
                    file3.createNewFile();
                    return;
                case a.B /* 32800 */:
                    File filesDir2 = this.e.getFilesDir();
                    File file4 = new File(filesDir2.getAbsolutePath() + File.separator + aq.m);
                    if (!file4.exists()) {
                        return;
                    }
                    file4.delete();
                    return;
                case a.C /* 32801 */:
                    SelfChecker.doCheck(this.e);
                    return;
            }
        } catch (Throwable unused2) {
        }
    }

    private static Class<?> a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    private void e(Context context) {
        Object invoke;
        Method declaredMethod;
        Context applicationContext = context.getApplicationContext();
        String appkey = UMUtils.getAppkey(context);
        try {
            Class<?> a2 = a("com.umeng.umzid.ZIDManager");
            Method declaredMethod2 = a2.getDeclaredMethod("getInstance", new Class[0]);
            if (declaredMethod2 == null || (invoke = declaredMethod2.invoke(a2, new Object[0])) == null || (declaredMethod = a2.getDeclaredMethod("init", Context.class, String.class, a("com.umeng.umzid.IZIDCompletionCallback"))) == null) {
                return;
            }
            declaredMethod.invoke(invoke, applicationContext, appkey, null);
        } catch (Throwable unused) {
        }
    }

    private void g() {
        if (f <= 0) {
            h();
            e(this.e);
        }
    }

    private static void f(Context context) {
        File filesDir = context.getFilesDir();
        File file = new File(filesDir.getAbsolutePath() + File.separator + aq.l);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (Throwable unused) {
            }
        }
    }

    private void h() {
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 真实构建条件满足，开始构建业务信封。");
        if (UMUtils.isMainProgress(this.e)) {
            f(this.e);
            com.umeng.commonsdk.a.a(this.e);
            Context context = this.e;
            UMWorkDispatch.sendEvent(context, o.a.y, CoreProtocol.getInstance(context), null);
            Context context2 = this.e;
            UMWorkDispatch.sendEvent(context2, a.t, b.a(context2).a(), null);
        }
    }
}
