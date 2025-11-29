package cn.jiguang.p112c;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import cn.jiguang.analytics.page.PushSA;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.api.ReportCallBack;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.internal.JCoreHelperAction;
import cn.jiguang.p067a.C0909a;
import cn.jiguang.p094b.C1002a;
import cn.jiguang.p094b.C1009d;
import cn.jiguang.p094b.C1011f;
import cn.jiguang.p096bb.C1026a;
import cn.jiguang.p096bb.C1027b;
import cn.jiguang.p096bb.C1029c;
import cn.jiguang.p096bb.C1030d;
import cn.jiguang.p096bb.C1031e;
import cn.jiguang.p096bb.C1032f;
import cn.jiguang.p097bc.C1034a;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p098bd.C1041d;
import cn.jiguang.p098bd.C1050f;
import cn.jiguang.p103bi.C1102e;
import cn.jiguang.p103bi.C1106h;
import cn.jiguang.p104bj.C1118c;
import cn.jiguang.p107bm.C1127b;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p111bq.C1148b;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p113d.C1171b;
import cn.jiguang.p114dy.C1173b;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1184c;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.io.File;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.c.b */
/* loaded from: classes.dex */
public class C1152b extends JCoreHelperAction {

    /* renamed from: b */
    private static final String[] f5997b = {"JDevice", "JWakeCmd", "JWake", "JCommon", "JArp", "JLocation"};

    /* renamed from: c */
    private boolean f5999c = false;

    /* renamed from: a */
    public boolean f5998a = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jiguang.c.b$a */
    /* loaded from: classes.dex */
    public class CallableC1153a implements Callable<Map<String, String>> {

        /* renamed from: b */
        private Context f6001b;

        /* renamed from: c */
        private Integer f6002c;

        public CallableC1153a(Context context, Integer num) {
            this.f6001b = context;
            this.f6002c = num;
        }

        /* renamed from: a */
        public Map<String, String> call() {
            return C1173b.m19566b(this.f6001b, this.f6002c.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.c.b$b */
    /* loaded from: classes.dex */
    public class C1154b extends AbstractRunnableC1142b {

        /* renamed from: b */
        private Context f6004b;

        /* renamed from: c */
        private Intent f6005c;

        /* renamed from: d */
        private String f6006d;

        public C1154b(Context context, Intent intent, String str) {
            this.f6004b = context;
            this.f6006d = str;
            this.f6005c = intent;
            this.f5980h = "JCoreHelper#PushReceiverAction";
        }

        @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
        /* renamed from: a */
        public void mo19294a() {
            try {
                ActionManager.getInstance().handleMessage(this.f6004b, this.f6006d, this.f6005c);
                C1152b.this.m19719a(this.f6004b, this.f6005c);
            } catch (Throwable th) {
                C1037c.m20335i("JCoreHelper", "[PushReceiverAction failed:]" + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    private static Bundle m19720a(Context context, int i, Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            if (i == 4096) {
                if (bundle != null) {
                    m19717a(context, C1026a.m20416a(bundle, "arg1"));
                }
                return bundle2;
            } else if (i != 4098) {
                switch (i) {
                    case 36864:
                        m19711a(bundle);
                        return null;
                    case 36865:
                        if (JCoreManager.isInternal()) {
                            JConstants.testAndroidQ();
                        }
                        return null;
                    default:
                        return null;
                }
            } else {
                JCoreManager.init(context);
                return bundle2;
            }
        } catch (Throwable th) {
            C1037c.m20335i("JCoreHelper", "si e:" + th);
            return null;
        }
    }

    /* renamed from: a */
    public static Object m19721a(Context context) {
        return C1102e.m19972a(context, "deviceinfo", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m19719a(Context context, Intent intent) {
        boolean z;
        Method declaredMethod;
        Boolean bool;
        C1037c.m20344c("JCoreHelper", "[handleReceiverIntent]:" + intent.getAction());
        C1102e.m19972a(context, "get_receiver", intent);
        String action = intent.getAction();
        if (action == null) {
            C1037c.m20337g("JCoreHelper", "onReceive empty action");
        } else if (action.equals("android.intent.action.USER_PRESENT")) {
            C1037c.m20340e("JCoreHelper", "onReceiveandroid.intent.action.USER_PRESENT");
            C0909a.m20886a(context, true, 0L);
            m19713a(context, JConstants.SDK_TYPE, "user_present", (Bundle) null);
        } else if (action.equals("android.intent.action.SCREEN_ON")) {
            C0909a.m20886a(context, false, 0L);
        } else if (action.equalsIgnoreCase("android.net.conn.CONNECTIVITY_CHANGE")) {
            NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
            if (networkInfo == null) {
                C1037c.m20337g("JCoreHelper", "Not found networkInfo");
                return;
            }
            C1037c.m20344c("JCoreHelper", "Connection state changed to - " + networkInfo.toString());
            if (2 == networkInfo.getType() || 3 == networkInfo.getType()) {
                C1037c.m20344c("JCoreHelper", "MMS or SUPL network state change, to do nothing!");
                return;
            }
            boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
            Bundle extras = intent.getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            if (booleanExtra) {
                C1037c.m20344c("JCoreHelper", "No any network is connected");
                extras.putBoolean("connected", false);
            } else {
                try {
                    if (NetworkInfo.State.CONNECTED == networkInfo.getState()) {
                        C1037c.m20344c("JCoreHelper", "Network is connected.");
                        extras.putBoolean("connected", true);
                    } else if (NetworkInfo.State.DISCONNECTED == networkInfo.getState()) {
                        C1037c.m20344c("JCoreHelper", "Network is disconnected.");
                        extras.putBoolean("connected", false);
                    } else {
                        C1037c.m20344c("JCoreHelper", "other network state - " + networkInfo.getState() + ". Do nothing.");
                    }
                } catch (Throwable unused) {
                    extras.putBoolean("connected", C1180a.m19486d(context));
                }
            }
            C0909a.m20887a(context, "tcp_a15", extras);
        } else if (action.equals("android.os.action.DEVICE_IDLE_MODE_CHANGED") || action.equals("android.os.action.POWER_SAVE_MODE_CHANGED")) {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager != null) {
                try {
                    Class<?> cls = Class.forName("android.os.PowerManager");
                    if (cls != null) {
                        if (action.equals("android.os.action.DEVICE_IDLE_MODE_CHANGED")) {
                            Method declaredMethod2 = cls.getDeclaredMethod("isDeviceIdleMode", new Class[0]);
                            if (declaredMethod2 != null) {
                                bool = (Boolean) declaredMethod2.invoke(powerManager, new Object[0]);
                                z = bool.booleanValue();
                            }
                            z = true;
                        } else {
                            if (action.equals("android.os.action.POWER_SAVE_MODE_CHANGED") && (declaredMethod = cls.getDeclaredMethod("isPowerSaveMode", new Class[0])) != null) {
                                bool = (Boolean) declaredMethod.invoke(powerManager, new Object[0]);
                                z = bool.booleanValue();
                            }
                            z = true;
                        }
                        if (!z) {
                            C1037c.m20344c("JCoreHelper", "doze or powersave mode exit.");
                            C0909a.m20886a(context, true, 0L);
                        }
                    }
                } catch (Throwable th) {
                    C1037c.m20335i("JCoreHelper", "handle DEVICE_IDLE_MODE_CHANGED or POWER_SAVE_MODE_CHANGED fail:" + th);
                }
            }
        } else if (action.equals("noti_open_proxy") && intent.getBooleanExtra("debug_notification", false)) {
            String stringExtra = intent.getStringExtra("toastText");
            if (!TextUtils.isEmpty(stringExtra)) {
                Toast makeText = Toast.makeText(context, stringExtra, 0);
                try {
                    View view = makeText.getView();
                    if (view instanceof LinearLayout) {
                        View childAt = ((LinearLayout) view).getChildAt(0);
                        if (childAt instanceof TextView) {
                            TextView textView = (TextView) childAt;
                            if (!C1189g.m19424a(stringExtra)) {
                                textView.setText(stringExtra);
                            }
                            textView.setTextSize(13.0f);
                        }
                    }
                } catch (Exception unused2) {
                }
                makeText.show();
            }
        }
    }

    /* renamed from: a */
    private static void m19718a(Context context, Bundle bundle) {
        if (bundle != null && !bundle.isEmpty()) {
            try {
                C1037c.m20344c("JCoreHelper", "setSDKConfigs");
                int i = 86400;
                try {
                    int i2 = bundle.getInt("heartbeat_interval", JConstants.DEFAULT_HEARTBEAT_INTERVAL);
                    if (i2 < 30) {
                        i2 = 30;
                    } else if (i2 > 86400) {
                        i2 = 86400;
                    }
                    JConstants.DEFAULT_HEARTBEAT_INTERVAL = i2;
                    C1037c.m20344c("JCoreHelper", "set heartbeat interval=" + i2);
                } catch (Throwable unused) {
                }
                try {
                    int i3 = bundle.getInt("alarm_delay", JConstants.DEFAULT_ALARM_DELAY);
                    if (i3 <= 86400) {
                        i = i3;
                    }
                    if (i < JConstants.DEFAULT_HEARTBEAT_INTERVAL + 5) {
                        i = JConstants.DEFAULT_HEARTBEAT_INTERVAL + 5;
                    }
                    JConstants.DEFAULT_ALARM_DELAY = i;
                    C1037c.m20344c("JCoreHelper", "set alarm delay=" + i);
                } catch (Throwable unused2) {
                }
                byte b = (byte) bundle.getInt("tcp_algorithm", -1);
                if (b >= 0) {
                    JConstants.tcpAlgorithm = b;
                    C1037c.m20344c("JCoreHelper", "set tcp algorithm=" + ((int) b));
                }
                if (bundle.containsKey("tcp_report")) {
                    C1050f.f5630b = bundle.getBoolean("tcp_report");
                }
                if (bundle.containsKey("plugin_report_switch")) {
                    context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putBoolean("plugin_report_switch", bundle.getBoolean("plugin_report_switch")).apply();
                }
                if (bundle.containsKey("plugin_multi_switch")) {
                    context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putBoolean("plugin_multi_switch", bundle.getBoolean("plugin_multi_switch")).apply();
                }
                int i4 = bundle.getInt("ipv_config", -1);
                C1118c.m19864a(i4);
                if (!(i4 == 2 || i4 == 3)) {
                    if (i4 == 0 || i4 == 1) {
                        C1050f.f5631c = true;
                        return;
                    }
                    return;
                }
                C1050f.f5631c = false;
            } catch (Throwable unused3) {
            }
        }
    }

    /* renamed from: a */
    public static void m19717a(Context context, String str) {
        C1026a.m20417a(context, str);
    }

    /* renamed from: a */
    public static void m19716a(Context context, String str, int i, int i2, int i3) {
        Bundle bundle = new Bundle();
        bundle.putString("name", str);
        bundle.putInt("custom", i);
        bundle.putInt("dynamic", i2);
        bundle.putInt("sdk_v", i3);
        C1102e.m19972a(context, "set_sdktype_info", bundle);
    }

    /* renamed from: a */
    public static void m19715a(Context context, String str, Bundle bundle) {
        C0909a.m20887a(context, str, bundle);
    }

    /* renamed from: a */
    private static void m19714a(Context context, String str, Bundle bundle, String str2) {
        if (bundle != null) {
            bundle.putString("sdk_type", str);
            C0909a.m20887a(context, str2, bundle);
        }
    }

    /* renamed from: a */
    public static void m19713a(Context context, String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        C1037c.m20342d("JCoreHelper", "runActionWithService action:" + str2);
        bundle.putString("sdk_type", str);
        bundle.putString("internal_action", str2);
        C0909a.m20887a(context, "a3", bundle);
    }

    /* renamed from: a */
    public static void m19711a(Bundle bundle) {
    }

    /* renamed from: a */
    private static void m19709a(String str, String str2, boolean z, int i, String str3, Throwable th) {
        C1034a.m20356a(str, str2, z, i, str3, th);
    }

    /* renamed from: b */
    private static void m19707b(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("sdk_type", str);
        C0909a.m20887a(context, "tcp_a8", bundle);
    }

    /* renamed from: c */
    public static Pair<String, Integer> m19705c(Context context) {
        return C1026a.m20413d(context);
    }

    /* renamed from: c */
    private static void m19704c(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("sdk_type", str);
        C0909a.m20887a(context, "tcp_a9", bundle);
    }

    /* renamed from: c */
    private static void m19703c(Context context, String str, Bundle bundle) {
        if (bundle != null) {
            try {
                boolean z = bundle.getBoolean("sdk_banned");
                C1037c.m20344c("JCoreHelper", "[handleSdkBannedStatusChanged] sdk banned: " + z);
                if (z) {
                    m19707b(context, str);
                    C1127b.m19834a().m19829b(8000);
                } else {
                    m19704c(context, str);
                }
            } catch (Throwable th) {
                C1037c.m20337g("JCoreHelper", "network change handler error, " + th.getMessage());
            }
        }
    }

    /* renamed from: d */
    private static void m19702d(Context context, String str, Bundle bundle) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (bundle != null) {
            try {
                C1037c.m20344c("JCoreHelper", "[handleConnectionChanged] connected: " + bundle.getBoolean("connected"));
            } catch (Throwable th) {
                C1037c.m20337g("JCoreHelper", "network change handler error, " + th.getMessage());
                return;
            }
        }
        Intent intent = new Intent();
        intent.setAction("android.net.conn.CONNECTIVITY_CHANGE");
        if (!(context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null)) {
            intent.putExtra("networkInfo", activeNetworkInfo);
            C1037c.m20344c("JCoreHelper", "networkInfo, available: " + activeNetworkInfo.isAvailable() + ", type: " + activeNetworkInfo.getType());
        }
        ActionManager.getInstance().handleMessage(context, str, intent);
        C0909a.m20887a(context, "tcp_a15", bundle);
    }

    /* renamed from: a */
    public void m19712a(Context context, boolean z, int i) {
        C1037c.m20344c("JCoreHelper", "changeForegroudStat:" + z + ", userActiveType:" + i);
        this.f5998a = z;
        Bundle bundle = new Bundle();
        bundle.putBoolean("foreground", this.f5998a);
        bundle.putInt("user_type", i);
        C0909a.m20887a(context, "a4", bundle);
        if (!this.f5998a) {
            this.f5999c = true;
            C1002a.m20531d(context);
        } else if (this.f5999c) {
            C1002a.m20539a(context, 3);
        }
    }

    /* renamed from: b */
    public void m19706b(Context context, String str, Bundle bundle) {
        C0909a.m20884b(context, str, bundle);
    }

    /* renamed from: b */
    public boolean m19708b(Context context) {
        try {
            Bundle a = C1031e.m20374a().m20370a(context, "INTERNAL_API", "isTcpLoggedIn", null, C1030d.m20378a(context));
            return (a == null || !a.containsKey("state")) ? C1106h.m19962a().m19940d() : a.getBoolean("state");
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // cn.jiguang.internal.JCoreHelperAction
    public Bundle directHandle(Context context, String str, String str2, Bundle bundle) {
        return C1031e.m20374a().m20368b(context, str, str2, bundle);
    }

    @Override // cn.jiguang.internal.JCoreHelperAction
    public Object onCommonMethod(Context context, String str, Object obj) {
        return C1102e.m19972a(context, str, obj);
    }

    @Override // cn.jiguang.internal.JCoreHelperAction
    public Object onEvent(Context context, String str, int i, String str2, Bundle bundle, Object... objArr) {
        boolean z;
        Runnable runnable;
        String str3;
        C1192a[] aVarArr;
        Bundle bundle2;
        String str4;
        String str5;
        String str6;
        boolean z2;
        try {
            z = true;
        } catch (Throwable th) {
            C1037c.m20337g("JCoreHelper", "onEvent:" + th);
        }
        if (C1032f.m20366a()) {
            return i == 82 ? true : null;
        }
        Context appContext = JConstants.getAppContext(context);
        boolean z3 = false;
        switch (i) {
            case 0:
                m19707b(appContext, str);
                break;
            case 1:
                m19704c(appContext, str);
                break;
            case 2:
                m19706b(appContext, str2, bundle);
                break;
            case 3:
                m19713a(appContext, str, str2, bundle);
                break;
            case 4:
                return C1170a.m19591b(appContext);
            case 5:
                return C1170a.m19589d(appContext);
            case 6:
                return C1170a.m19586g(appContext);
            case 7:
                return C1170a.m19588e(appContext);
            case 8:
                return C1170a.m19585h(appContext);
            case 9:
                m19717a(appContext, str2);
                break;
            case 10:
                m19715a(appContext, str2, bundle);
                C1002a.m20532c(appContext);
                C1011f.m20483a(appContext);
                break;
            case 11:
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Runnable)) {
                    if (!TextUtils.isEmpty(str) && str.toLowerCase().equals("jpush")) {
                        str2 = "MAJOR_TASK";
                    } else if (Arrays.asList(f5997b).contains(str2)) {
                        str2 = "SCHEDULE_TASK";
                    }
                    runnable = (Runnable) objArr[0];
                    C1146d.m19769a(str2, runnable);
                    break;
                }
                break;
            case 12:
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Runnable)) {
                    str2 = "NORMAL_TASK";
                    if (!TextUtils.isEmpty(str) && str.toLowerCase().equals("jpush")) {
                        str2 = "MAJOR_TASK";
                    }
                    runnable = (Runnable) objArr[0];
                    C1146d.m19769a(str2, runnable);
                    break;
                }
                break;
            case 14:
                if (objArr != null && objArr.length > 0) {
                    C1050f.m20284a(appContext, str, objArr[0]);
                    break;
                }
                C1050f.m20284a(appContext, str, (Object) null);
                break;
            case 15:
                if (objArr != null && objArr.length > 1 && (objArr[1] instanceof ReportCallBack)) {
                    C1050f.m20277a(appContext, (JSONObject) objArr[0], (ReportCallBack) objArr[1]);
                    break;
                }
                break;
            case 16:
                str3 = "tcp_a3";
                m19714a(appContext, str, bundle, str3);
                break;
            case 17:
                str3 = "tcp_a5";
                m19714a(appContext, str, bundle, str3);
                break;
            case 18:
                if (objArr != null && objArr.length > 2) {
                    m19709a(str, str2, ((Boolean) objArr[1]).booleanValue(), ((Integer) objArr[0]).intValue(), (String) objArr[2], (objArr.length <= 3 || !(objArr[3] instanceof Throwable)) ? null : (Throwable) objArr[3]);
                    break;
                }
                break;
            case 19:
                return (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Long)) ? Long.valueOf(C1171b.m19577b(appContext)) : Long.valueOf(C1171b.m19578a(appContext, ((Long) objArr[0]).longValue()));
            case 20:
                return Long.valueOf(C1170a.m19587f(appContext));
            case 21:
                return Boolean.valueOf(C1171b.m19579a(appContext));
            case 22:
                aVarArr = new C1192a[]{C1192a.m19337p().m19365a((C1192a<String>) str2)};
                C1193b.m19321a(appContext, aVarArr);
                break;
            case 23:
                if (JConstants.INTERNAL_USE) {
                    JConstants.testCountry = str2;
                    break;
                }
                break;
            case 24:
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Integer)) {
                    new Bundle().putInt("cmd", ((Integer) objArr[0]).intValue());
                    m19713a(appContext, JConstants.SDK_TYPE, "old_cmd", (Bundle) null);
                    break;
                }
                break;
            case 25:
                return Integer.valueOf(C0909a.f5193c);
            case 26:
                if (objArr != null && objArr.length > 1 && (objArr[0] instanceof JSONObject) && (objArr[1] == null || (objArr[1] instanceof String))) {
                    return C1170a.m19593a(appContext, (JSONObject) objArr[0], (String) objArr[1]);
                }
                break;
            case 27:
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Boolean)) {
                    bundle2 = new Bundle();
                    bundle2.putBoolean("enable", ((Boolean) objArr[0]).booleanValue());
                    str4 = JConstants.SDK_TYPE;
                    str5 = "lbsenable";
                    m19713a(appContext, str4, str5, bundle2);
                    break;
                }
                break;
            case 28:
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Long)) {
                    bundle2 = new Bundle();
                    bundle2.putLong("forenry", ((Long) objArr[0]).longValue());
                    str4 = JConstants.SDK_TYPE;
                    str5 = "lbsforenry";
                    m19713a(appContext, str4, str5, bundle2);
                    break;
                }
                break;
            case 29:
                if (objArr != null) {
                    if (objArr.length <= 0) {
                        z = false;
                    }
                    if ((objArr[0] instanceof Integer) && z) {
                        bundle2 = new Bundle();
                        bundle2.putInt("scence", ((Integer) objArr[0]).intValue());
                        str4 = JConstants.SDK_TYPE;
                        str5 = "notification_state";
                        m19713a(appContext, str4, str5, bundle2);
                        break;
                    }
                }
                break;
            case 30:
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Integer)) {
                    return m19720a(appContext, ((Integer) objArr[0]).intValue(), bundle);
                }
                break;
            case 31:
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Intent)) {
                    C1146d.m19769a("MAJOR_TASK", new C1154b(appContext, (Intent) objArr[0], str));
                    break;
                }
                break;
            case 34:
                return C1170a.m19584i(appContext);
            case 35:
                if (objArr != null && objArr.length > 2 && (objArr[0] instanceof Long) && (objArr[1] instanceof String) && (objArr[2] instanceof String)) {
                    C1193b.m19316b(appContext, C1192a.m19351f().m19365a((C1192a<Long>) Long.valueOf(((Long) objArr[0]).longValue())), C1192a.m19347h().m19365a((C1192a<String>) ((String) objArr[1])), C1192a.m19349g().m19365a((C1192a<String>) ((String) objArr[2])));
                    break;
                }
                break;
            case 36:
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof String)) {
                    C1148b.m19760a(appContext, (String) objArr[0]);
                    break;
                }
                break;
            case 37:
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Long)) {
                    C1171b.m19576b(appContext, ((Long) objArr[0]).longValue());
                    break;
                }
                break;
            case 38:
                C1193b.m19323a(appContext, "cn.jiguang.sdk.user.profile");
                break;
            case 39:
                C1050f.m20285a(appContext, objArr != null ? objArr[0] : null);
                break;
            case 40:
                if (objArr != null && objArr.length > 1 && (objArr[0] instanceof Boolean) && (objArr[1] instanceof Long)) {
                    C0909a.m20886a(appContext, ((Boolean) objArr[0]).booleanValue(), ((Long) objArr[1]).longValue());
                    break;
                }
                break;
            case 41:
                if (objArr != null && objArr.length > 1 && (objArr[0] instanceof String) && (objArr[1] instanceof JSONObject)) {
                    return Boolean.valueOf(C1050f.m20281a(appContext, (String) objArr[0], (JSONObject) objArr[1]));
                }
                break;
            case 42:
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof String)) {
                    return C1170a.m19594a(appContext, (String) objArr[0]);
                }
                break;
            case 43:
                return C1170a.m19598a();
            case 44:
                if (objArr != null && objArr.length > 1 && (objArr[0] instanceof String) && (objArr[1] instanceof Long)) {
                    aVarArr = new C1192a[]{C1192a.m19341l().m19365a((C1192a<String>) ((String) objArr[0])), C1192a.m19340m().m19365a((C1192a<Long>) Long.valueOf(((Long) objArr[1]).longValue()))};
                    C1193b.m19321a(appContext, aVarArr);
                    break;
                }
                break;
            case 45:
                return C1170a.m19583j(appContext);
            case 46:
                return Integer.valueOf(C1170a.m19582k(appContext));
            case 47:
                return Integer.valueOf(C1170a.m19580m(appContext));
            case 48:
                C1041d.m20316a(appContext);
                break;
            case 49:
                return true;
            case 50:
                str3 = "tcp_a4";
                m19714a(appContext, str, bundle, str3);
                break;
            case 51:
                if (objArr != null && objArr.length == 1 && (objArr[0] instanceof Integer)) {
                    aVarArr = new C1192a[]{C1192a.m19345i().m19365a((C1192a<Integer>) Integer.valueOf(((Integer) objArr[0]).intValue()))};
                    C1193b.m19321a(appContext, aVarArr);
                    break;
                }
                break;
            case 52:
                m19711a(bundle);
                break;
            case 53:
                return Boolean.valueOf(C1029c.m20392a().m20391a(appContext));
            case 54:
                if (objArr != null && objArr.length > 2) {
                    int intValue = ((Integer) objArr[1]).intValue();
                    int intValue2 = ((Integer) objArr[2]).intValue();
                    bundle = new Bundle();
                    bundle.putString("name", (String) objArr[0]);
                    bundle.putInt("custom", intValue);
                    bundle.putInt("dynamic", intValue2);
                    str6 = "set_sdktype_info";
                    C1102e.m19972a(appContext, str6, bundle);
                    break;
                }
                break;
            case 55:
                m19718a(appContext, bundle);
                break;
            case 56:
                if (!"resume".equals(str2)) {
                    if (!"pause".equals(str2)) {
                        if (!"kill".equals(str2)) {
                            if (!"enable".equals(str2)) {
                                if (!"s_timeout".equals(str2)) {
                                    if (!"f_resume".equals(str2)) {
                                        if ("f_pause".equals(str2) && objArr != null && objArr.length > 0 && (objArr[0] instanceof String)) {
                                            PushSA.getInstance().onFragmentPause(appContext, (String) objArr[0]);
                                            break;
                                        }
                                    } else if (objArr != null && objArr.length > 0 && (objArr[0] instanceof String)) {
                                        PushSA.getInstance().onFragmentResume(appContext, (String) objArr[0]);
                                        break;
                                    }
                                } else if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Long)) {
                                    PushSA.getInstance().setInterval(((Long) objArr[0]).longValue());
                                    break;
                                }
                            } else if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Boolean)) {
                                PushSA.getInstance().setStatEnable(((Boolean) objArr[0]).booleanValue());
                                break;
                            }
                        } else {
                            PushSA.getInstance().onKillProcess(appContext);
                            break;
                        }
                    } else if (JConstants.isInstrumentationHookFailed) {
                        PushSA.getInstance().onPause(appContext);
                        break;
                    }
                } else if (JConstants.isInstrumentationHookFailed) {
                    PushSA.getInstance().onResume(appContext);
                    break;
                }
                break;
            case 57:
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Integer)) {
                    C1037c.m20344c("JCoreHelper", "SET_SHARE_PROCESS_STATE state:" + objArr[0]);
                    aVarArr = new C1192a[]{C1192a.m19339n().m19365a((C1192a<Integer>) Integer.valueOf(((Integer) objArr[0]).intValue()))};
                    C1193b.m19321a(appContext, aVarArr);
                    break;
                }
                break;
            case 58:
                return Boolean.valueOf(C1170a.m19581l(appContext));
            case 59:
                str3 = "tcp_a20";
                m19714a(appContext, str, bundle, str3);
                break;
            case 60:
                String str7 = "unknown msg";
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Boolean)) {
                    z3 = ((Boolean) objArr[0]).booleanValue();
                }
                if (objArr != null && objArr.length > 1 && (objArr[1] instanceof String)) {
                    str7 = (String) objArr[1];
                }
                return Boolean.valueOf(JConstants.isAndroidQ(appContext, z3, str7));
            case 61:
                if (objArr != null && objArr.length > 6) {
                    C1050f.m20286a(appContext, ((Integer) objArr[0]).intValue(), (JSONObject) objArr[1], (byte[]) objArr[2], ((Integer) objArr[3]).intValue(), (File) objArr[4], (Set) objArr[5], (ReportCallBack) objArr[6]);
                    break;
                }
                break;
            case 62:
                if (objArr != null && objArr.length > 0) {
                    C1031e.m20374a().m20371a(appContext, (String) objArr[0], str2, bundle);
                    break;
                }
                break;
            case 63:
                if (objArr != null && objArr.length > 1) {
                    return C1031e.m20374a().m20370a(appContext, (String) objArr[0], str2, bundle, (String) objArr[1]);
                }
                break;
            case 64:
                if (C0909a.m20889a() && objArr != null && objArr.length == 1 && (objArr[0] instanceof Integer)) {
                    try {
                        FutureTask futureTask = new FutureTask(new CallableC1153a(appContext, (Integer) objArr[0]));
                        C1146d.m19769a("FUTURE_TASK", futureTask);
                        return futureTask.get(2L, TimeUnit.SECONDS);
                    } catch (TimeoutException unused) {
                        C1037c.m20344c("JCoreHelper", "get plugin path timeout");
                        return null;
                    }
                }
                break;
            case 65:
                if (C0909a.m20889a() && objArr != null && objArr.length == 1 && (objArr[0] instanceof Integer)) {
                    C1173b.m19574a().m19571a(appContext, ((Integer) objArr[0]).intValue(), "");
                    break;
                }
                break;
            case 66:
                if (objArr != null && objArr.length > 0) {
                    if (JConstants.SDK_VERSION_INT < 250 && (objArr[0] instanceof Boolean)) {
                        z2 = ((Boolean) objArr[0]).booleanValue();
                        C1037c.m20344c("JCoreHelper", "old change fore:" + z2);
                        m19712a(appContext, z2, -1);
                    } else if (JConstants.SDK_VERSION_INT < 250 || !(objArr[0] instanceof Integer)) {
                        C1037c.m20344c("JCoreHelper", "unkown change fore");
                        return null;
                    } else {
                        int intValue3 = ((Integer) objArr[0]).intValue();
                        C1037c.m20344c("JCoreHelper", "new change fore:" + intValue3);
                        boolean z4 = intValue3 != 0;
                        m19712a(appContext, z4, intValue3);
                        z2 = z4;
                    }
                    if (!z2) {
                        C1050f.m20285a(appContext, (Object) null);
                        C1050f.m20284a(appContext, str, (Object) null);
                        break;
                    } else {
                        C0909a.m20886a(appContext, false, 0L);
                        bundle2 = new Bundle();
                        bundle2.putInt("scence", 1);
                        str4 = JConstants.SDK_TYPE;
                        str5 = "notification_state";
                        m19713a(appContext, str4, str5, bundle2);
                        break;
                    }
                }
                break;
            case 67:
                return Boolean.valueOf(m19708b(appContext));
            case 68:
                return C1102e.m19972a(appContext, "deviceinfo", null);
            case 69:
                if (C0909a.m20889a() && objArr != null && objArr.length == 1 && (objArr[0] instanceof Integer)) {
                    C1173b.m19574a().m19573a(appContext, ((Integer) objArr[0]).intValue());
                    break;
                }
                break;
            case 70:
                C1009d.m20498a().m20496a(appContext);
                break;
            case 71:
                C1009d.m20498a().m20490b(appContext);
                break;
            case 72:
                if (objArr != null && objArr.length == 4 && (objArr[0] instanceof String) && (objArr[1] instanceof Integer) && (objArr[2] instanceof Integer)) {
                    m19716a(appContext, (String) objArr[0], ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue());
                    break;
                }
                break;
            case 73:
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Boolean)) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putBoolean("enable", ((Boolean) objArr[0]).booleanValue());
                    m19713a(appContext, JConstants.SDK_TYPE, "set_wake_enable", bundle3);
                }
                break;
            case 74:
                if (bundle != null) {
                    str6 = "waked";
                    C1102e.m19972a(appContext, str6, bundle);
                    break;
                }
                break;
            case 75:
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Runnable)) {
                    str2 = "MAJOR_TASK";
                    runnable = (Runnable) objArr[0];
                    C1146d.m19769a(str2, runnable);
                    break;
                }
                break;
            case 76:
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Runnable)) {
                    str2 = "FUTURE_TASK";
                    runnable = (Runnable) objArr[0];
                    C1146d.m19769a(str2, runnable);
                    break;
                }
                break;
            case 77:
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Runnable)) {
                    str2 = "NORMAL_TASK";
                    runnable = (Runnable) objArr[0];
                    C1146d.m19769a(str2, runnable);
                    break;
                }
                break;
            case 78:
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Runnable)) {
                    str2 = "SCHEDULE_TASK";
                    runnable = (Runnable) objArr[0];
                    C1146d.m19769a(str2, runnable);
                    break;
                }
                break;
            case 79:
                if (objArr != null && objArr.length > 1 && (objArr[0] instanceof String) && (objArr[1] instanceof String)) {
                    return Boolean.valueOf(C1184c.m19459a(appContext, (String) objArr[0], (String) objArr[1]));
                }
                break;
            case 80:
                m19702d(appContext, str, bundle);
                break;
            case 81:
                m19703c(appContext, str, bundle);
                break;
            case 82:
                return false;
            case 83:
                if (objArr != null && objArr.length > 1 && (objArr[0] instanceof Runnable) && (objArr[1] instanceof Integer)) {
                    C1146d.m19768a("DELAY_TASK", (Runnable) objArr[0], ((Integer) objArr[1]).intValue());
                    break;
                }
                break;
            case 84:
                return C1027b.m20403b(appContext);
            case 85:
                return C1027b.m20400c(appContext);
            case 86:
                return C1027b.m20398d(appContext);
            case 87:
                if (objArr != null && objArr.length > 0) {
                    C1002a.m20536a(appContext, bundle, objArr[0]);
                    break;
                } else {
                    C1002a.m20536a(appContext, bundle, (Object) null);
                    break;
                }
        }
        return null;
    }
}
