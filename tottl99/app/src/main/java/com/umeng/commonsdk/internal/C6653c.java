package com.umeng.commonsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C6430aa;
import com.umeng.analytics.pro.C6448am;
import com.umeng.analytics.pro.C6456ao;
import com.umeng.analytics.pro.C6457ap;
import com.umeng.analytics.pro.C6458aq;
import com.umeng.analytics.pro.C6547l;
import com.umeng.analytics.pro.C6553o;
import com.umeng.commonsdk.C6624a;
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
import com.umeng.commonsdk.stateless.C6681b;
import com.umeng.commonsdk.stateless.C6686d;
import com.umeng.commonsdk.statistics.C6694b;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.C6717h;
import com.umeng.commonsdk.utils.C6774b;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.commonsdk.utils.onMessageSendListener;
import com.umeng.commonsdk.vchannel.C6776b;
import com.umeng.commonsdk.vchannel.Sender;
import java.io.File;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.c */
/* loaded from: classes.dex */
public class C6653c implements UMLogDataProtocol {

    /* renamed from: a */
    public static final String f25017a = "um_policy_grant";

    /* renamed from: b */
    public static final String f25018b = "preInitInvokedFlag";

    /* renamed from: c */
    public static final String f25019c = "policyGrantInvokedFlag";

    /* renamed from: d */
    public static final String f25020d = "policyGrantResult";

    /* renamed from: f */
    private static int f25021f = 1;

    /* renamed from: g */
    private static final String f25022g = "info";

    /* renamed from: h */
    private static final String f25023h = "stat";

    /* renamed from: i */
    private static Class<?> f25024i = null;

    /* renamed from: j */
    private static Method f25025j = null;

    /* renamed from: k */
    private static Method f25026k = null;

    /* renamed from: l */
    private static Method f25027l = null;

    /* renamed from: m */
    private static boolean f25028m = false;

    /* renamed from: e */
    private Context f25029e;

    static {
        m28953c();
    }

    public C6653c(Context context) {
        if (context != null) {
            this.f25029e = context.getApplicationContext();
        }
    }

    /* renamed from: a */
    private static Class<?> m28948a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private void m28949a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C6694b.m29082a("appkey"), UMGlobalContext.getInstance(context).getAppkey());
            jSONObject.put(C6694b.m29082a("app_version"), UMGlobalContext.getInstance(context).getAppVersion());
            jSONObject.put(C6694b.m29082a(C6448am.f24061x), "Android");
            JSONObject buildZeroEnvelopeWithExtHeader = UMEnvelopeBuild.buildZeroEnvelopeWithExtHeader(context, jSONObject, null, UMServerURL.ZCFG_PATH);
            if (buildZeroEnvelopeWithExtHeader == null || !buildZeroEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文 成功!!!");
            } else {
                UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文失败.");
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static void m28950a(Context context, final OnGetOaidListener onGetOaidListener) {
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        new Thread(new Runnable() { // from class: com.umeng.commonsdk.internal.c.2
            @Override // java.lang.Runnable
            public void run() {
                String m28098a = C6430aa.m28098a(applicationContext);
                OnGetOaidListener onGetOaidListener2 = onGetOaidListener;
                if (onGetOaidListener2 != null) {
                    onGetOaidListener2.onGetOaid(m28098a);
                }
            }
        }).start();
    }

    /* renamed from: b */
    public static String m28951b() {
        Method method;
        Class<?> cls = f25024i;
        if (cls == null || (method = f25025j) == null || f25027l == null) {
            return "";
        }
        try {
            Object invoke = method.invoke(cls, new Object[0]);
            return invoke != null ? (String) f25027l.invoke(invoke, new Object[0]) : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    private static void m28952b(final Context context) {
        new Thread(new Runnable() { // from class: com.umeng.commonsdk.internal.c.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(C6717h.f25201a, 0);
                    long currentTimeMillis = System.currentTimeMillis();
                    String m28098a = C6430aa.m28098a(context);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (!TextUtils.isEmpty(m28098a) && sharedPreferences != null) {
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        edit.putString(C6717h.f25203c, (currentTimeMillis2 - currentTimeMillis) + "");
                        edit.commit();
                    }
                    if (sharedPreferences != null) {
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        edit2.putString(C6717h.f25202b, m28098a);
                        edit2.commit();
                    }
                    UMConfigureImpl.removeInterruptFlag();
                } catch (Throwable unused) {
                }
            }
        }).start();
    }

    /* renamed from: c */
    private static void m28953c() {
        try {
            Class<?> cls = Class.forName("com.umeng.umzid.ZIDManager");
            f25024i = cls;
            Method declaredMethod = cls.getDeclaredMethod("getInstance", new Class[0]);
            if (declaredMethod != null) {
                f25025j = declaredMethod;
            }
            Method declaredMethod2 = f25024i.getDeclaredMethod("getZID", Context.class);
            if (declaredMethod2 != null) {
                f25026k = declaredMethod2;
            }
            Method declaredMethod3 = f25024i.getDeclaredMethod("getSDKVersion", new Class[0]);
            if (declaredMethod3 == null) {
                return;
            }
            f25027l = declaredMethod3;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private static void m28954c(final Context context) {
        if (FieldManager.allow(C6774b.f25346G)) {
            m28950a(context, new OnGetOaidListener() { // from class: com.umeng.commonsdk.internal.c.3
                @Override // com.umeng.commonsdk.listener.OnGetOaidListener
                public void onGetOaid(String str) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    try {
                        SharedPreferences sharedPreferences = context.getSharedPreferences(C6717h.f25201a, 0);
                        if (sharedPreferences == null || sharedPreferences.getString(C6717h.f25202b, "").equalsIgnoreCase(str)) {
                            return;
                        }
                        UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 更新本地缓存OAID");
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        edit.putString(C6717h.f25202b, str);
                        edit.commit();
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    /* renamed from: d */
    private void m28955d() {
        C6456ao m28217a = C6456ao.m28217a(this.f25029e);
        C6457ap mo23597a = m28217a.mo23597a(C6458aq.f24122c);
        if (mo23597a != null) {
            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建成真正信封。");
            try {
                String str = mo23597a.f24114a;
                JSONObject mo23988a = new C6694b().mo23988a(this.f25029e.getApplicationContext(), new JSONObject(mo23597a.f24116c), new JSONObject(mo23597a.f24117d), mo23597a.f24118e, mo23597a.f24115b, mo23597a.f24119f);
                UMRTLog.m28908e(UMRTLog.RTLOG_TAG, (mo23988a == null || !mo23988a.has("exception")) ? "--->>> [有状态]二级缓存记录构建真正信封 成功! 删除二级缓存记录。" : "--->>> [有状态]二级缓存记录构建真正信封 失败。删除二级缓存记录");
                m28217a.mo23599a(C6458aq.f24122c, str);
                m28217a.mo23601b();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: d */
    private void m28956d(Context context) {
        Object invoke;
        Method declaredMethod;
        Context applicationContext = context.getApplicationContext();
        String appkey = UMUtils.getAppkey(context);
        try {
            Class<?> m28948a = m28948a("com.umeng.umzid.ZIDManager");
            Method declaredMethod2 = m28948a.getDeclaredMethod("getInstance", new Class[0]);
            if (declaredMethod2 == null || (invoke = declaredMethod2.invoke(m28948a, new Object[0])) == null || (declaredMethod = m28948a.getDeclaredMethod("init", Context.class, String.class, m28948a("com.umeng.umzid.IZIDCompletionCallback"))) == null) {
                return;
            }
            declaredMethod.invoke(invoke, applicationContext, appkey, null);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    private void m28957e() {
        if (f25028m) {
            if (FieldManager.allow(C6774b.f25346G)) {
                return;
            }
            f25028m = false;
        } else if (!FieldManager.allow(C6774b.f25346G)) {
        } else {
            f25028m = true;
            m28950a(this.f25029e, new OnGetOaidListener() { // from class: com.umeng.commonsdk.internal.c.4
                {
                    C6653c.this = this;
                }

                @Override // com.umeng.commonsdk.listener.OnGetOaidListener
                public void onGetOaid(String str) {
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> OAID云控参数更新(不采集->采集)：采集完成");
                    if (TextUtils.isEmpty(str)) {
                        UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> oaid返回null或者空串，不需要 伪冷启动。");
                        return;
                    }
                    try {
                        SharedPreferences sharedPreferences = C6653c.this.f25029e.getSharedPreferences(C6717h.f25201a, 0);
                        if (sharedPreferences != null) {
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            edit.putString(C6717h.f25202b, str);
                            edit.commit();
                        }
                    } catch (Throwable unused) {
                    }
                    UMWorkDispatch.sendEvent(C6653c.this.f25029e, C6651a.f25010w, C6652b.m28945a(C6653c.this.f25029e).mo23951a(), null);
                }
            });
        }
    }

    /* renamed from: e */
    private static void m28958e(Context context) {
        File filesDir = context.getFilesDir();
        File file = new File(filesDir.getAbsolutePath() + File.separator + C6458aq.f24131l);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: f */
    private void m28959f() {
        if (FieldManager.allow(C6774b.f25346G)) {
            f25028m = true;
            UMConfigureImpl.registerInterruptFlag();
            UMConfigureImpl.init(this.f25029e);
            f25021f++;
            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 要读取 oaid，需等待读取结果.");
            UMConfigureImpl.registerMessageSendListener(new onMessageSendListener() { // from class: com.umeng.commonsdk.internal.c.5
                {
                    C6653c.this = this;
                }

                @Override // com.umeng.commonsdk.utils.onMessageSendListener
                public void onMessageSend() {
                    if (C6653c.this.f25029e != null) {
                        UMWorkDispatch.sendEvent(C6653c.this.f25029e, C6651a.f25011x, C6652b.m28945a(C6653c.this.f25029e).mo23951a(), null);
                    }
                    UMConfigureImpl.removeMessageSendListener(this);
                }
            });
            m28952b(this.f25029e);
        }
    }

    /* renamed from: g */
    private void m28960g() {
        if (f25021f <= 0) {
            m28961h();
            m28956d(this.f25029e);
        }
    }

    /* renamed from: h */
    private void m28961h() {
        UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 真实构建条件满足，开始构建业务信封。");
        if (UMUtils.isMainProgress(this.f25029e)) {
            m28958e(this.f25029e);
            C6624a.m28877a(this.f25029e);
            Context context = this.f25029e;
            UMWorkDispatch.sendEvent(context, C6553o.C6555a.f24615x, CoreProtocol.getInstance(context), null);
            Context context2 = this.f25029e;
            UMWorkDispatch.sendEvent(context2, C6651a.f25007t, C6652b.m28945a(context2).mo23951a(), null);
        }
    }

    /* renamed from: a */
    public String mo23952a() {
        Method method;
        Class<?> cls = f25024i;
        if (cls == null || (method = f25025j) == null || f25026k == null) {
            return "";
        }
        try {
            Object invoke = method.invoke(cls, new Object[0]);
            return invoke != null ? (String) f25026k.invoke(invoke, this.f25029e) : "";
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
        ULog.m29141i("walle", "[internal] workEvent");
        try {
            switch (i) {
                case C6651a.f24993f /* 32769 */:
                    ULog.m29141i("walle", "[internal] workEvent send envelope");
                    try {
                        long currentTimeMillis = System.currentTimeMillis();
                        String m28098a = C6430aa.m28098a(this.f25029e);
                        long currentTimeMillis2 = System.currentTimeMillis();
                        if (!TextUtils.isEmpty(m28098a) && (sharedPreferences = this.f25029e.getSharedPreferences(C6717h.f25201a, 0)) != null) {
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            edit2.putString(C6717h.f25202b, m28098a);
                            edit2.putString(C6717h.f25203c, (currentTimeMillis2 - currentTimeMillis) + "");
                            edit2.commit();
                        }
                    } catch (Throwable unused) {
                    }
                    Class<?> cls = Class.forName("com.umeng.commonsdk.internal.UMInternalManagerAgent");
                    cls.getMethod("sendInternalEnvelopeByStateful2", Context.class).invoke(cls, this.f25029e);
                    return;
                case C6651a.f24994g /* 32770 */:
                case C6651a.f24996i /* 32772 */:
                case C6651a.f24997j /* 32773 */:
                case 32778:
                case 32780:
                case C6651a.f25004q /* 32782 */:
                case C6651a.f25005r /* 32783 */:
                case 32789:
                case 32794:
                case 32795:
                case 32796:
                case 32797:
                case 32798:
                case 32799:
                default:
                    return;
                case C6651a.f24995h /* 32771 */:
                    ULog.m29141i("walle", "[internal] workEvent cache battery, event is " + obj.toString());
                    Class<?> cls2 = Class.forName("com.umeng.commonsdk.internal.utils.UMInternalUtilsAgent");
                    cls2.getMethod("saveBattery", Context.class, String.class).invoke(cls2, this.f25029e, (String) obj);
                    return;
                case C6651a.f24998k /* 32774 */:
                    Class<?> cls3 = Class.forName("com.umeng.commonsdk.internal.utils.ApplicationLayerUtilAgent");
                    cls3.getMethod("wifiChange", Context.class).invoke(cls3, this.f25029e);
                    return;
                case C6651a.f24999l /* 32775 */:
                    Class<?> cls4 = Class.forName("com.umeng.commonsdk.internal.utils.InfoPreferenceAgent");
                    cls4.getMethod("saveUA", Context.class, String.class).invoke(cls4, this.f25029e, (String) obj);
                    return;
                case C6651a.f25000m /* 32776 */:
                    SharedPreferences sharedPreferences2 = this.f25029e.getApplicationContext().getSharedPreferences(f25022g, 0);
                    if (sharedPreferences2 == null) {
                        return;
                    }
                    sharedPreferences2.edit().putString(f25023h, (String) obj).commit();
                    return;
                case C6651a.f25001n /* 32777 */:
                    ULog.m29141i("walle", "[internal] workEvent send envelope");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C6448am.f23984aM, C6651a.f24992e);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(C6448am.f24018au, new JSONObject());
                    JSONObject buildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(this.f25029e, jSONObject, jSONObject2);
                    if (buildEnvelopeWithExtHeader == null || buildEnvelopeWithExtHeader.has("exception")) {
                        return;
                    }
                    ULog.m29141i("walle", "[internal] workEvent send envelope back, result is ok");
                    return;
                case C6651a.f25002o /* 32779 */:
                    Sender.handleEvent(this.f25029e, (C6776b) obj);
                    return;
                case C6651a.f25003p /* 32781 */:
                    if (UMFrUtils.hasEnvelopeFile(this.f25029e, UMLogDataProtocol.UMBusinessType.U_ZeroEnv)) {
                        UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 零号报文信封文件已存在，尝试发送之!");
                        return;
                    }
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文");
                    m28949a(this.f25029e);
                    return;
                case C6651a.f25006s /* 32784 */:
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 零号报文流程，接收到云控配置加载成功通知(成功收到零号报文应答)。");
                    m28959f();
                    break;
                case C6651a.f25007t /* 32785 */:
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> [有状态]接收到消费二级缓存数据通知.");
                    if (C6456ao.m28217a(this.f25029e).mo23603c()) {
                        UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> [有状态]已消费完毕,二级缓存数据库为空.");
                        return;
                    }
                    m28955d();
                    if (UMWorkDispatch.eventHasExist(C6651a.f25007t)) {
                        return;
                    }
                    Context context = this.f25029e;
                    UMWorkDispatch.sendEvent(context, C6651a.f25007t, C6652b.m28945a(context).mo23951a(), null);
                    return;
                case C6651a.f25008u /* 32786 */:
                    UMCrashManager.buildEnvelope(this.f25029e, obj);
                    return;
                case C6651a.f25009v /* 32787 */:
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查动作。");
                    String m29058a = C6686d.m29058a(this.f25029e, false);
                    String m29058a2 = C6686d.m29058a(this.f25029e, true);
                    if (!TextUtils.isEmpty(m29058a)) {
                        File file = new File(m29058a);
                        if (file.exists() && file.isDirectory()) {
                            z2 = true;
                        }
                    }
                    if (!TextUtils.isEmpty(m29058a2)) {
                        File file2 = new File(m29058a2);
                        if (file2.exists() && file2.isDirectory()) {
                            if (z) {
                                str = "--->>> 触发2号仓遗留信封检查，没有需要处理的目录，不需要处理。";
                            } else if (!C6681b.m29032a()) {
                                new C6681b(this.f25029e);
                                C6681b.m29034b();
                                return;
                            } else {
                                str = "--->>> 触发2号仓遗留信封检查，Sender已创建，不需要处理。";
                            }
                            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, str);
                            return;
                        }
                    }
                    z = z2;
                    if (z) {
                    }
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, str);
                    return;
                case C6651a.f25010w /* 32788 */:
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新，触发 伪冷启动。");
                    C6694b.m29086a();
                    m28957e();
                    if (FieldManager.allow(C6774b.f25344E) && !UMWorkDispatch.eventHasExist()) {
                        UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新 前台计数器功能 打开，触发 5秒周期检查机制");
                        Context context2 = this.f25029e;
                        UMWorkDispatch.sendEventEx(context2, C6553o.C6555a.f24589C, CoreProtocol.getInstance(context2), null, 5000L);
                    }
                    if (!FieldManager.allow(C6774b.f25345F)) {
                        return;
                    }
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新 FirstResume功能 打开，触发 trigger");
                    C6547l.m28620a(this.f25029e).mo23787b(this.f25029e);
                    return;
                case C6651a.f25011x /* 32790 */:
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 成功接收到(OAID)读取结束通知。");
                    break;
                case C6651a.f25012y /* 32791 */:
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 正常冷启动流程，接收到云控配置加载成功通知。");
                    m28954c(this.f25029e);
                    C6624a.m28877a(this.f25029e);
                    m28956d(this.f25029e);
                    return;
                case C6651a.f25013z /* 32792 */:
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 保存隐私授权结果.");
                    if (!(obj instanceof Integer)) {
                        return;
                    }
                    int intValue = ((Integer) obj).intValue();
                    SharedPreferences sharedPreferences3 = this.f25029e.getApplicationContext().getSharedPreferences(f25017a, 0);
                    if (sharedPreferences3 == null) {
                        return;
                    }
                    sharedPreferences3.edit().putInt("policyGrantResult", intValue).commit();
                    return;
                case C6651a.f24979A /* 32793 */:
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 保存preInit执行结果及授权API是否调用结果.");
                    if (!(obj instanceof JSONObject)) {
                        return;
                    }
                    JSONObject jSONObject3 = (JSONObject) obj;
                    if (!jSONObject3.has(C6651a.f24985G)) {
                        return;
                    }
                    int i2 = jSONObject3.getInt(C6651a.f24985G);
                    int i3 = jSONObject3.getInt(C6651a.f24986H);
                    int i4 = jSONObject3.getInt("policyGrantResult");
                    SharedPreferences sharedPreferences4 = this.f25029e.getApplicationContext().getSharedPreferences(f25017a, 0);
                    if (sharedPreferences4 != null && (edit = sharedPreferences4.edit()) != null) {
                        edit.putInt(f25018b, i2);
                        edit.putInt(f25019c, i3);
                        edit.putInt("policyGrantResult", i4);
                        edit.commit();
                    }
                    File filesDir = this.f25029e.getFilesDir();
                    File file3 = new File(filesDir.getAbsolutePath() + File.separator + C6458aq.f24132m);
                    if (file3.exists()) {
                        return;
                    }
                    file3.createNewFile();
                    return;
                case C6651a.f24980B /* 32800 */:
                    File filesDir2 = this.f25029e.getFilesDir();
                    File file4 = new File(filesDir2.getAbsolutePath() + File.separator + C6458aq.f24132m);
                    if (!file4.exists()) {
                        return;
                    }
                    file4.delete();
                    return;
                case C6651a.f24981C /* 32801 */:
                    SelfChecker.doCheck(this.f25029e);
                    return;
            }
            f25021f--;
            m28960g();
        } catch (Throwable unused2) {
        }
    }
}
