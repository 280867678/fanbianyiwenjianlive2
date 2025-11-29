package com.umeng.commonsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C6799aa;
import com.umeng.analytics.pro.C6817am;
import com.umeng.analytics.pro.C6825ao;
import com.umeng.analytics.pro.C6826ap;
import com.umeng.analytics.pro.C6827aq;
import com.umeng.analytics.pro.C6916l;
import com.umeng.analytics.pro.C6922o;
import com.umeng.commonsdk.C6993a;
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
import com.umeng.commonsdk.stateless.C7050b;
import com.umeng.commonsdk.stateless.C7055d;
import com.umeng.commonsdk.statistics.C7063b;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.C7086h;
import com.umeng.commonsdk.utils.C7143b;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.commonsdk.utils.onMessageSendListener;
import com.umeng.commonsdk.vchannel.C7145b;
import com.umeng.commonsdk.vchannel.Sender;
import java.io.File;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.c */
/* loaded from: classes2.dex */
public class C7022c implements UMLogDataProtocol {

    /* renamed from: a */
    public static final String f28624a = "um_policy_grant";

    /* renamed from: b */
    public static final String f28625b = "preInitInvokedFlag";

    /* renamed from: c */
    public static final String f28626c = "policyGrantInvokedFlag";

    /* renamed from: d */
    public static final String f28627d = "policyGrantResult";

    /* renamed from: f */
    private static int f28628f = 1;

    /* renamed from: g */
    private static final String f28629g = "info";

    /* renamed from: h */
    private static final String f28630h = "stat";

    /* renamed from: i */
    private static Class<?> f28631i = null;

    /* renamed from: j */
    private static Method f28632j = null;

    /* renamed from: k */
    private static Method f28633k = null;

    /* renamed from: l */
    private static Method f28634l = null;

    /* renamed from: m */
    private static boolean f28635m = false;

    /* renamed from: e */
    private Context f28636e;

    static {
        m3441c();
    }

    public C7022c(Context context) {
        if (context != null) {
            this.f28636e = context.getApplicationContext();
        }
    }

    /* renamed from: a */
    private static Class<?> m3444a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private void m3447a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C7063b.m3308a("appkey"), UMGlobalContext.getInstance(context).getAppkey());
            jSONObject.put(C7063b.m3308a("app_version"), UMGlobalContext.getInstance(context).getAppVersion());
            jSONObject.put(C7063b.m3308a(C6817am.f26980x), "Android");
            JSONObject buildZeroEnvelopeWithExtHeader = UMEnvelopeBuild.buildZeroEnvelopeWithExtHeader(context, jSONObject, null, UMServerURL.ZCFG_PATH);
            if (buildZeroEnvelopeWithExtHeader == null || !buildZeroEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文 成功!!!");
            } else {
                UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文失败.");
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static void m3446a(Context context, final OnGetOaidListener onGetOaidListener) {
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        new Thread(new Runnable() { // from class: com.umeng.commonsdk.internal.c.2
            @Override // java.lang.Runnable
            public void run() {
                String m4144a = C6799aa.m4144a(applicationContext);
                OnGetOaidListener onGetOaidListener2 = onGetOaidListener;
                if (onGetOaidListener2 != null) {
                    onGetOaidListener2.onGetOaid(m4144a);
                }
            }
        }).start();
    }

    /* renamed from: b */
    public static String m3443b() {
        Method method;
        Class<?> cls = f28631i;
        if (cls == null || (method = f28632j) == null || f28634l == null) {
            return "";
        }
        try {
            Object invoke = method.invoke(cls, new Object[0]);
            return invoke != null ? (String) f28634l.invoke(invoke, new Object[0]) : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    private static void m3442b(final Context context) {
        new Thread(new Runnable() { // from class: com.umeng.commonsdk.internal.c.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(C7086h.f28808a, 0);
                    long currentTimeMillis = System.currentTimeMillis();
                    String m4144a = C6799aa.m4144a(context);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (!TextUtils.isEmpty(m4144a) && sharedPreferences != null) {
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        edit.putString(C7086h.f28810c, (currentTimeMillis2 - currentTimeMillis) + "");
                        edit.commit();
                    }
                    if (sharedPreferences != null) {
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        edit2.putString(C7086h.f28809b, m4144a);
                        edit2.commit();
                    }
                    UMConfigureImpl.removeInterruptFlag();
                } catch (Throwable unused) {
                }
            }
        }).start();
    }

    /* renamed from: c */
    private static void m3441c() {
        try {
            Class<?> cls = Class.forName("com.umeng.umzid.ZIDManager");
            f28631i = cls;
            Method declaredMethod = cls.getDeclaredMethod("getInstance", new Class[0]);
            if (declaredMethod != null) {
                f28632j = declaredMethod;
            }
            Method declaredMethod2 = f28631i.getDeclaredMethod("getZID", Context.class);
            if (declaredMethod2 != null) {
                f28633k = declaredMethod2;
            }
            Method declaredMethod3 = f28631i.getDeclaredMethod("getSDKVersion", new Class[0]);
            if (declaredMethod3 == null) {
                return;
            }
            f28634l = declaredMethod3;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private static void m3440c(final Context context) {
        if (FieldManager.allow(C7143b.f28953G)) {
            m3446a(context, new OnGetOaidListener() { // from class: com.umeng.commonsdk.internal.c.3
                @Override // com.umeng.commonsdk.listener.OnGetOaidListener
                public void onGetOaid(String str) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    try {
                        SharedPreferences sharedPreferences = context.getSharedPreferences(C7086h.f28808a, 0);
                        if (sharedPreferences == null || sharedPreferences.getString(C7086h.f28809b, "").equalsIgnoreCase(str)) {
                            return;
                        }
                        UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 更新本地缓存OAID");
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        edit.putString(C7086h.f28809b, str);
                        edit.commit();
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    /* renamed from: d */
    private void m3439d() {
        C6825ao m4042a = C6825ao.m4042a(this.f28636e);
        C6826ap m4040a = m4042a.m4040a(C6827aq.f27041c);
        if (m4040a != null) {
            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建成真正信封。");
            try {
                String str = m4040a.f27033a;
                JSONObject m3310a = new C7063b().m3310a(this.f28636e.getApplicationContext(), new JSONObject(m4040a.f27035c), new JSONObject(m4040a.f27036d), m4040a.f27037e, m4040a.f27034b, m4040a.f27038f);
                UMRTLog.m3488e(UMRTLog.RTLOG_TAG, (m3310a == null || !m3310a.has("exception")) ? "--->>> [有状态]二级缓存记录构建真正信封 成功! 删除二级缓存记录。" : "--->>> [有状态]二级缓存记录构建真正信封 失败。删除二级缓存记录");
                m4042a.m4038a(C6827aq.f27041c, str);
                m4042a.m4035b();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: d */
    private void m3438d(Context context) {
        Object invoke;
        Method declaredMethod;
        Context applicationContext = context.getApplicationContext();
        String appkey = UMUtils.getAppkey(context);
        try {
            Class<?> m3444a = m3444a("com.umeng.umzid.ZIDManager");
            Method declaredMethod2 = m3444a.getDeclaredMethod("getInstance", new Class[0]);
            if (declaredMethod2 == null || (invoke = declaredMethod2.invoke(m3444a, new Object[0])) == null || (declaredMethod = m3444a.getDeclaredMethod("init", Context.class, String.class, m3444a("com.umeng.umzid.IZIDCompletionCallback"))) == null) {
                return;
            }
            declaredMethod.invoke(invoke, applicationContext, appkey, null);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    private void m3437e() {
        if (f28635m) {
            if (FieldManager.allow(C7143b.f28953G)) {
                return;
            }
            f28635m = false;
        } else if (!FieldManager.allow(C7143b.f28953G)) {
        } else {
            f28635m = true;
            m3446a(this.f28636e, new OnGetOaidListener() { // from class: com.umeng.commonsdk.internal.c.4
                {
                    C7022c.this = this;
                }

                @Override // com.umeng.commonsdk.listener.OnGetOaidListener
                public void onGetOaid(String str) {
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> OAID云控参数更新(不采集->采集)：采集完成");
                    if (TextUtils.isEmpty(str)) {
                        UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> oaid返回null或者空串，不需要 伪冷启动。");
                        return;
                    }
                    try {
                        SharedPreferences sharedPreferences = C7022c.this.f28636e.getSharedPreferences(C7086h.f28808a, 0);
                        if (sharedPreferences != null) {
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            edit.putString(C7086h.f28809b, str);
                            edit.commit();
                        }
                    } catch (Throwable unused) {
                    }
                    UMWorkDispatch.sendEvent(C7022c.this.f28636e, C7020a.f28617w, C7021b.m3449a(C7022c.this.f28636e).m3450a(), null);
                }
            });
        }
    }

    /* renamed from: e */
    private static void m3436e(Context context) {
        File filesDir = context.getFilesDir();
        File file = new File(filesDir.getAbsolutePath() + File.separator + C6827aq.f27050l);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: f */
    private void m3435f() {
        if (FieldManager.allow(C7143b.f28953G)) {
            f28635m = true;
            UMConfigureImpl.registerInterruptFlag();
            UMConfigureImpl.init(this.f28636e);
            f28628f++;
            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 要读取 oaid，需等待读取结果.");
            UMConfigureImpl.registerMessageSendListener(new onMessageSendListener() { // from class: com.umeng.commonsdk.internal.c.5
                {
                    C7022c.this = this;
                }

                @Override // com.umeng.commonsdk.utils.onMessageSendListener
                public void onMessageSend() {
                    if (C7022c.this.f28636e != null) {
                        UMWorkDispatch.sendEvent(C7022c.this.f28636e, C7020a.f28618x, C7021b.m3449a(C7022c.this.f28636e).m3450a(), null);
                    }
                    UMConfigureImpl.removeMessageSendListener(this);
                }
            });
            m3442b(this.f28636e);
        }
    }

    /* renamed from: g */
    private void m3434g() {
        if (f28628f <= 0) {
            m3433h();
            m3438d(this.f28636e);
        }
    }

    /* renamed from: h */
    private void m3433h() {
        UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 真实构建条件满足，开始构建业务信封。");
        if (UMUtils.isMainProgress(this.f28636e)) {
            m3436e(this.f28636e);
            C6993a.m3516a(this.f28636e);
            Context context = this.f28636e;
            UMWorkDispatch.sendEvent(context, C6922o.C6924a.f27534x, CoreProtocol.getInstance(context), null);
            Context context2 = this.f28636e;
            UMWorkDispatch.sendEvent(context2, C7020a.f28614t, C7021b.m3449a(context2).m3450a(), null);
        }
    }

    /* renamed from: a */
    public String m3448a() {
        Method method;
        Class<?> cls = f28631i;
        if (cls == null || (method = f28632j) == null || f28633k == null) {
            return "";
        }
        try {
            Object invoke = method.invoke(cls, new Object[0]);
            return invoke != null ? (String) f28633k.invoke(invoke, this.f28636e) : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void removeCacheData(Object obj) {
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public JSONObject setupReportData(long j) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0194 A[Catch: all -> 0x035f, TryCatch #1 {all -> 0x035f, blocks: (B:4:0x001f, B:9:0x004f, B:16:0x0067, B:18:0x0081, B:20:0x0087, B:21:0x0097, B:23:0x00c0, B:29:0x00ca, B:31:0x00ce, B:33:0x00e0, B:52:0x0150, B:54:0x0167, B:56:0x0172, B:59:0x0179, B:61:0x017f, B:63:0x018a, B:67:0x0194, B:69:0x019a, B:72:0x01a8), top: B:2:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ad  */
    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void workEvent(Object obj, int i) {
        SharedPreferences sharedPreferences;
        String str;
        SharedPreferences.Editor edit;
        boolean z = true;
        boolean z2 = false;
        ULog.m3254i("walle", "[internal] workEvent");
        try {
            switch (i) {
                case C7020a.f28600f /* 32769 */:
                    ULog.m3254i("walle", "[internal] workEvent send envelope");
                    try {
                        long currentTimeMillis = System.currentTimeMillis();
                        String m4144a = C6799aa.m4144a(this.f28636e);
                        long currentTimeMillis2 = System.currentTimeMillis();
                        if (!TextUtils.isEmpty(m4144a) && (sharedPreferences = this.f28636e.getSharedPreferences(C7086h.f28808a, 0)) != null) {
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            edit2.putString(C7086h.f28809b, m4144a);
                            edit2.putString(C7086h.f28810c, (currentTimeMillis2 - currentTimeMillis) + "");
                            edit2.commit();
                        }
                    } catch (Throwable unused) {
                    }
                    Class<?> cls = Class.forName("com.umeng.commonsdk.internal.UMInternalManagerAgent");
                    cls.getMethod("sendInternalEnvelopeByStateful2", Context.class).invoke(cls, this.f28636e);
                    return;
                case C7020a.f28601g /* 32770 */:
                case C7020a.f28603i /* 32772 */:
                case C7020a.f28604j /* 32773 */:
                case 32778:
                case 32780:
                case C7020a.f28611q /* 32782 */:
                case C7020a.f28612r /* 32783 */:
                case 32789:
                case 32794:
                case 32795:
                case 32796:
                case 32797:
                case 32798:
                case 32799:
                default:
                    return;
                case C7020a.f28602h /* 32771 */:
                    ULog.m3254i("walle", "[internal] workEvent cache battery, event is " + obj.toString());
                    Class<?> cls2 = Class.forName("com.umeng.commonsdk.internal.utils.UMInternalUtilsAgent");
                    cls2.getMethod("saveBattery", Context.class, String.class).invoke(cls2, this.f28636e, (String) obj);
                    return;
                case C7020a.f28605k /* 32774 */:
                    Class<?> cls3 = Class.forName("com.umeng.commonsdk.internal.utils.ApplicationLayerUtilAgent");
                    cls3.getMethod("wifiChange", Context.class).invoke(cls3, this.f28636e);
                    return;
                case C7020a.f28606l /* 32775 */:
                    Class<?> cls4 = Class.forName("com.umeng.commonsdk.internal.utils.InfoPreferenceAgent");
                    cls4.getMethod("saveUA", Context.class, String.class).invoke(cls4, this.f28636e, (String) obj);
                    return;
                case C7020a.f28607m /* 32776 */:
                    SharedPreferences sharedPreferences2 = this.f28636e.getApplicationContext().getSharedPreferences(f28629g, 0);
                    if (sharedPreferences2 == null) {
                        return;
                    }
                    sharedPreferences2.edit().putString(f28630h, (String) obj).commit();
                    return;
                case C7020a.f28608n /* 32777 */:
                    ULog.m3254i("walle", "[internal] workEvent send envelope");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C6817am.f26903aM, C7020a.f28599e);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(C6817am.f26937au, new JSONObject());
                    JSONObject buildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(this.f28636e, jSONObject, jSONObject2);
                    if (buildEnvelopeWithExtHeader == null || buildEnvelopeWithExtHeader.has("exception")) {
                        return;
                    }
                    ULog.m3254i("walle", "[internal] workEvent send envelope back, result is ok");
                    return;
                case C7020a.f28609o /* 32779 */:
                    Sender.handleEvent(this.f28636e, (C7145b) obj);
                    return;
                case C7020a.f28610p /* 32781 */:
                    if (UMFrUtils.hasEnvelopeFile(this.f28636e, UMLogDataProtocol.UMBusinessType.U_ZeroEnv)) {
                        UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 零号报文信封文件已存在，尝试发送之!");
                        return;
                    }
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文");
                    m3447a(this.f28636e);
                    return;
                case C7020a.f28613s /* 32784 */:
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 零号报文流程，接收到云控配置加载成功通知(成功收到零号报文应答)。");
                    m3435f();
                    break;
                case C7020a.f28614t /* 32785 */:
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> [有状态]接收到消费二级缓存数据通知.");
                    if (C6825ao.m4042a(this.f28636e).m4032c()) {
                        UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> [有状态]已消费完毕,二级缓存数据库为空.");
                        return;
                    }
                    m3439d();
                    if (UMWorkDispatch.eventHasExist(C7020a.f28614t)) {
                        return;
                    }
                    Context context = this.f28636e;
                    UMWorkDispatch.sendEvent(context, C7020a.f28614t, C7021b.m3449a(context).m3450a(), null);
                    return;
                case C7020a.f28615u /* 32786 */:
                    UMCrashManager.buildEnvelope(this.f28636e, obj);
                    return;
                case C7020a.f28616v /* 32787 */:
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查动作。");
                    String m3334a = C7055d.m3334a(this.f28636e, false);
                    String m3334a2 = C7055d.m3334a(this.f28636e, true);
                    if (!TextUtils.isEmpty(m3334a)) {
                        File file = new File(m3334a);
                        if (file.exists() && file.isDirectory()) {
                            z2 = true;
                        }
                    }
                    if (!TextUtils.isEmpty(m3334a2)) {
                        File file2 = new File(m3334a2);
                        if (file2.exists() && file2.isDirectory()) {
                            if (z) {
                                str = "--->>> 触发2号仓遗留信封检查，没有需要处理的目录，不需要处理。";
                            } else if (!C7050b.m3365a()) {
                                new C7050b(this.f28636e);
                                C7050b.m3361b();
                                return;
                            } else {
                                str = "--->>> 触发2号仓遗留信封检查，Sender已创建，不需要处理。";
                            }
                            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, str);
                            return;
                        }
                    }
                    z = z2;
                    if (z) {
                    }
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, str);
                    return;
                case C7020a.f28617w /* 32788 */:
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新，触发 伪冷启动。");
                    C7063b.m3316a();
                    m3437e();
                    if (FieldManager.allow(C7143b.f28951E) && !UMWorkDispatch.eventHasExist()) {
                        UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新 前台计数器功能 打开，触发 5秒周期检查机制");
                        Context context2 = this.f28636e;
                        UMWorkDispatch.sendEventEx(context2, C6922o.C6924a.f27508C, CoreProtocol.getInstance(context2), null, 5000L);
                    }
                    if (!FieldManager.allow(C7143b.f28952F)) {
                        return;
                    }
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新 FirstResume功能 打开，触发 trigger");
                    C6916l.m3765a(this.f28636e).m3758b(this.f28636e);
                    return;
                case C7020a.f28618x /* 32790 */:
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 成功接收到(OAID)读取结束通知。");
                    break;
                case C7020a.f28619y /* 32791 */:
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 正常冷启动流程，接收到云控配置加载成功通知。");
                    m3440c(this.f28636e);
                    C6993a.m3516a(this.f28636e);
                    m3438d(this.f28636e);
                    return;
                case C7020a.f28620z /* 32792 */:
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 保存隐私授权结果.");
                    if (!(obj instanceof Integer)) {
                        return;
                    }
                    int intValue = ((Integer) obj).intValue();
                    SharedPreferences sharedPreferences3 = this.f28636e.getApplicationContext().getSharedPreferences(f28624a, 0);
                    if (sharedPreferences3 == null) {
                        return;
                    }
                    sharedPreferences3.edit().putInt("policyGrantResult", intValue).commit();
                    return;
                case C7020a.f28586A /* 32793 */:
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 保存preInit执行结果及授权API是否调用结果.");
                    if (!(obj instanceof JSONObject)) {
                        return;
                    }
                    JSONObject jSONObject3 = (JSONObject) obj;
                    if (!jSONObject3.has(C7020a.f28592G)) {
                        return;
                    }
                    int i2 = jSONObject3.getInt(C7020a.f28592G);
                    int i3 = jSONObject3.getInt(C7020a.f28593H);
                    int i4 = jSONObject3.getInt("policyGrantResult");
                    SharedPreferences sharedPreferences4 = this.f28636e.getApplicationContext().getSharedPreferences(f28624a, 0);
                    if (sharedPreferences4 != null && (edit = sharedPreferences4.edit()) != null) {
                        edit.putInt(f28625b, i2);
                        edit.putInt(f28626c, i3);
                        edit.putInt("policyGrantResult", i4);
                        edit.commit();
                    }
                    File filesDir = this.f28636e.getFilesDir();
                    File file3 = new File(filesDir.getAbsolutePath() + File.separator + C6827aq.f27051m);
                    if (file3.exists()) {
                        return;
                    }
                    file3.createNewFile();
                    return;
                case C7020a.f28587B /* 32800 */:
                    File filesDir2 = this.f28636e.getFilesDir();
                    File file4 = new File(filesDir2.getAbsolutePath() + File.separator + C6827aq.f27051m);
                    if (!file4.exists()) {
                        return;
                    }
                    file4.delete();
                    return;
                case C7020a.f28588C /* 32801 */:
                    SelfChecker.doCheck(this.f28636e);
                    return;
            }
            f28628f--;
            m3434g();
        } catch (Throwable unused2) {
        }
    }
}
