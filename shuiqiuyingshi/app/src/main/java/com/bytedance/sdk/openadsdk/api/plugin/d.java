package com.bytedance.sdk.openadsdk.api.plugin;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.Consts;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.log.IZeusLogger;
import com.bytedance.pangle.log.IZeusReporter;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.sdk.openadsdk.TTAdEvent;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTPluginListener;
import com.umeng.analytics.pro.am;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TTPluginManager.java */
/* loaded from: classes7.dex */
public class d {
    private static volatile DexClassLoader e;
    private static volatile boolean g;
    private volatile boolean h = false;
    private final Context i;

    /* renamed from: a  reason: collision with root package name */
    private static final String f1125a = "next" + File.separator;

    /* renamed from: b  reason: collision with root package name */
    private static final CountDownLatch f1126b = new CountDownLatch(1);
    private static final HashMap<String, TTPluginListener> c = new HashMap<>();
    private static final HashMap<String, Handler> d = new HashMap<>();
    private static volatile d f = null;

    private d(Context context) {
        this.i = context.getApplicationContext();
        c.a(context);
        b(context.getApplicationContext());
    }

    public static d a(Context context) {
        if (f == null) {
            synchronized (d.class) {
                if (f == null) {
                    f = new d(context);
                }
            }
        }
        return f;
    }

    public void a() {
        g = true;
        c.a(new ArrayList());
    }

    public DexClassLoader b() throws Exception {
        if (!this.h) {
            com.bytedance.sdk.openadsdk.api.a.d("TTPluginManager", "Zeus init failed.");
            return null;
        }
        if (!Zeus.isPluginInstalled("com.byted.pangle")) {
            f1126b.await(60000L, TimeUnit.MILLISECONDS);
        }
        if (!Zeus.isPluginLoaded("com.byted.pangle") && Zeus.loadPlugin("com.byted.pangle")) {
            e = Zeus.getPlugin("com.byted.pangle").mClassLoader;
        }
        Zeus.installFromDownloadDir();
        return e;
    }

    private void b(Context context) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            IZeusReporter iZeusReporter = new IZeusReporter() { // from class: com.bytedance.sdk.openadsdk.api.plugin.d.1
                @Override // com.bytedance.pangle.log.IZeusReporter
                public void report(String str, JSONObject jSONObject) {
                    if (d.g) {
                        c.a(str, jSONObject);
                    } else {
                        c.b(str, jSONObject);
                    }
                }
            };
            GlobalParam globalParam = GlobalParam.getInstance();
            globalParam.setCloseDefaultReport(true);
            globalParam.setReporter(iZeusReporter);
            globalParam.setCheckPermission(false);
            globalParam.setDownloadDir(c(context));
            globalParam.setLogger(new a());
            Zeus.registerPluginStateListener(new ZeusPluginStateListener() { // from class: com.bytedance.sdk.openadsdk.api.plugin.d.2
                @Override // com.bytedance.pangle.ZeusPluginStateListener
                public void onPluginStateChange(String str, int i, Object... objArr) {
                    com.bytedance.sdk.openadsdk.api.a.b("TTPluginManager", str + " state changed, " + i);
                    if (i == 6 || i == 7) {
                        if ("com.byted.pangle".equals(str)) {
                            if (i == 6 && Zeus.loadPlugin(str)) {
                                DexClassLoader unused = d.e = Zeus.getPlugin(str).mClassLoader;
                            }
                            d.f1126b.countDown();
                        }
                        d.b(i == 6, str);
                    }
                }
            });
            Zeus.init((Application) context, true);
            this.h = true;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.api.a.a("TTPluginManager", "Unexpected error for init zeus.", th);
            c.a(4, th.getMessage(), System.currentTimeMillis() - currentTimeMillis);
        }
    }

    private static File c(Context context) {
        return new File(new File(context.getDir("tt_pangle_bykv_file", 0), "pangle_com.byted.pangle"), f1125a);
    }

    public Bundle a(String str, Bundle bundle) {
        Plugin plugin;
        if (Zeus.isPluginInstalled(str) && (plugin = Zeus.getPlugin(str)) != null) {
            bundle.putString(PluginConstants.KEY_PLUGIN_VERSION, a(plugin.getVersion()));
        }
        e.a(str, bundle);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(str, bundle);
        Bundle bundle3 = new Bundle();
        bundle3.putBundle(PluginConstants.KEY_PL_CONFIG_INFO, bundle2);
        return bundle3;
    }

    public void a(final TTPluginListener tTPluginListener) {
        if (!this.h) {
            com.bytedance.sdk.openadsdk.api.a.d("TTPluginManager", "Zeus init failed.");
            if (tTPluginListener == null) {
                return;
            }
            tTPluginListener.onPluginListener(1002, null, null, null);
            return;
        }
        Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.plugin.d.3
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.api.a.b("TTPluginManager", "Load plugin failed, caused by timeout.");
                tTPluginListener.onPluginListener(1001, null, null, null);
            }
        }, 180000L);
        String packageName = tTPluginListener.packageName();
        Plugin plugin = (!Zeus.isPluginInstalled(packageName) || (!Zeus.isPluginLoaded(packageName) && !Zeus.loadPlugin(packageName))) ? null : Zeus.getPlugin(packageName);
        StringBuilder sb = new StringBuilder();
        sb.append("Find plugin:");
        sb.append(plugin != null);
        com.bytedance.sdk.openadsdk.api.a.b("TTPluginManager", sb.toString());
        if (plugin != null) {
            a(plugin);
            handler.removeCallbacksAndMessages(null);
            tTPluginListener.onPluginListener(1000, plugin.mClassLoader, plugin.mResources, null);
            return;
        }
        c.put(packageName, tTPluginListener);
        d.put(packageName, handler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.bytedance.sdk.openadsdk.api.plugin.b b(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return a(new JSONObject(str));
            }
            return null;
        } catch (JSONException unused) {
            com.bytedance.sdk.openadsdk.api.a.e("TTPluginManager", "Invalid plugin info:" + str);
            return null;
        }
    }

    private static com.bytedance.sdk.openadsdk.api.plugin.b a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.api.plugin.b bVar = new com.bytedance.sdk.openadsdk.api.plugin.b();
        bVar.mPackageName = jSONObject.optString(am.o);
        bVar.mVersionCode = jSONObject.optInt("version_code");
        bVar.mUrl = jSONObject.optString("download_url");
        bVar.mMd5 = jSONObject.optString("md5");
        bVar.mApiVersionMin = jSONObject.optInt("min_version");
        bVar.mApiVersionMax = jSONObject.optInt("max_version");
        bVar.f1118a = jSONObject.optString("sign");
        bVar.mFlag = jSONObject.optBoolean("is_revert") ? 3 : 2;
        bVar.f1119b = new File(jSONObject.optString("plugin_file"));
        return bVar;
    }

    private static void a(Plugin plugin) {
        if (plugin == null) {
            com.bytedance.sdk.openadsdk.api.a.d("TTPluginManager", "plugin is null.");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("action", 0);
        bundle.putString("plugin_pkg_name", plugin.mPkgName);
        bundle.putString(PluginConstants.KEY_PLUGIN_VERSION, a(plugin.getVersion()));
        TTAdManager adManager = TTAdSdk.getAdManager();
        if (adManager == null) {
            return;
        }
        adManager.getExtra(Bundle.class, bundle);
    }

    private static String a(int i) {
        char[] charArray = String.valueOf(i).toCharArray();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            sb.append(charArray[i2]);
            if (i2 < charArray.length - 1) {
                sb.append(Consts.DOT);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(com.bytedance.sdk.openadsdk.api.plugin.b bVar) {
        if (bVar == null || bVar.f1119b == null) {
            com.bytedance.sdk.openadsdk.api.a.d("TTPluginManager", "plugin config is null");
            return false;
        }
        boolean syncInstallPlugin = Zeus.syncInstallPlugin(bVar.mPackageName, bVar.f1119b.getAbsolutePath());
        b(syncInstallPlugin, bVar.mPackageName);
        return syncInstallPlugin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(boolean z, String str) {
        HashMap<String, TTPluginListener> hashMap = c;
        TTPluginListener tTPluginListener = hashMap.get(str);
        StringBuilder sb = new StringBuilder();
        sb.append("Install dl plugin ");
        sb.append(str);
        sb.append(z ? " success" : " failed");
        sb.append(", need notify: ");
        sb.append(tTPluginListener != null);
        com.bytedance.sdk.openadsdk.api.a.b("TTPluginManager", sb.toString());
        HashMap<String, Handler> hashMap2 = d;
        Handler handler = hashMap2.get(str);
        if (!z) {
            b(str, 1003);
        } else if (tTPluginListener == null || handler == null) {
            return;
        } else {
            if (Zeus.loadPlugin(str)) {
                Plugin plugin = Zeus.getPlugin(str);
                a(plugin);
                handler.removeCallbacksAndMessages(null);
                tTPluginListener.onPluginListener(1000, plugin.mClassLoader, plugin.mResources, null);
            } else {
                b(str, 1002);
            }
        }
        hashMap.remove(str);
        hashMap2.remove(str);
    }

    public static void a(Throwable th) {
        if (th instanceof AbstractMethodError) {
            Zeus.unInstallPlugin("com.byted.pangle");
            com.bytedance.sdk.openadsdk.api.a.d("TTPluginManager", "AbstractMethodError, rollback to builtin version.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, int i) {
        com.bytedance.sdk.openadsdk.api.a.d("TTPluginManager", "plugin update failed");
        Bundle bundle = new Bundle();
        bundle.putInt(PluginConstants.KEY_ERROR_CODE, i);
        TTPluginListener tTPluginListener = c.get(str);
        if (tTPluginListener != null) {
            tTPluginListener.onPluginListener(1001, null, null, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TTPluginManager.java */
    /* loaded from: classes7.dex */
    public static final class b implements TTAdEvent {
        @Override // com.bytedance.sdk.openadsdk.TTAdEvent
        public void onEvent(int i, Bundle bundle) {
            if (i == 1) {
                String string = bundle.getString("config");
                String string2 = bundle.getString("plugin_pkg_name");
                int i2 = bundle.getInt(PluginConstants.KEY_ERROR_CODE);
                if (i2 != 0) {
                    d.b(string2, i2);
                    return;
                }
                com.bytedance.sdk.openadsdk.api.plugin.b b2 = d.b(string);
                if (b2 == null || TextUtils.isEmpty(b2.mPackageName)) {
                    com.bytedance.sdk.openadsdk.api.a.d("TTPluginManager", "plugin update received with invalid config");
                } else if (!bundle.getBoolean("success")) {
                    d.b(b2.mPackageName, 1004);
                } else {
                    com.bytedance.sdk.openadsdk.api.a.d("TTPluginManager", "plugin update received: " + b2.mPackageName);
                    if (!b2.isRevert()) {
                        if (!d.b(b2)) {
                            return;
                        }
                        bundle.putBoolean("installed", true);
                        return;
                    }
                    Zeus.unInstallPlugin(b2.mPackageName);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TTPluginManager.java */
    /* loaded from: classes7.dex */
    public static final class a implements IZeusLogger {
        private a() {
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        public void v(String str, String str2) {
            com.bytedance.sdk.openadsdk.api.a.a(str, str2);
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        public void i(String str, String str2) {
            com.bytedance.sdk.openadsdk.api.a.c(str, str2);
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        public void w(String str, String str2) {
            com.bytedance.sdk.openadsdk.api.a.a(str, str2);
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        public void w(String str, String str2, Throwable th) {
            com.bytedance.sdk.openadsdk.api.a.a(str, str2, th);
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        public void e(String str, String str2, Throwable th) {
            com.bytedance.sdk.openadsdk.api.a.b(str, str2, th);
        }
    }
}
