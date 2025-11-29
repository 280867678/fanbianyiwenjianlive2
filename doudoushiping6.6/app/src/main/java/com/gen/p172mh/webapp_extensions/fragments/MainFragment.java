package com.gen.p172mh.webapp_extensions.fragments;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2794j;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.WebApplication;
import com.gen.p172mh.webapp_extensions.activities.WebAppActivity;
import com.gen.p172mh.webapp_extensions.listener.DOWNLOAD_MODE;
import com.gen.p172mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p172mh.webapp_extensions.modules.AppInfo;
import com.gen.p172mh.webapp_extensions.utils.C5449b;
import com.gen.p172mh.webapp_extensions.utils.C5459g;
import com.gen.p172mh.webapp_extensions.utils.C5463j;
import com.gen.p172mh.webapp_extensions.views.LiquidView;
import com.gen.p172mh.webapp_extensions.views.WebViewNativeView;
import com.gen.p172mh.webapps.WebViewLaunchFragment;
import com.gen.p172mh.webapps.database.Table;
import com.gen.p172mh.webapps.listener.AppResponse;
import com.gen.p172mh.webapps.listener.IErrorInfo;
import com.gen.p172mh.webapps.listener.OnAppInfoResponse;
import com.gen.p172mh.webapps.listener.OnBackPressedListener;
import com.gen.p172mh.webapps.listener.RequestResultListener;
import com.gen.p172mh.webapps.modules.AppData;
import com.gen.p172mh.webapps.modules.C5751a;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.Request;
import com.gen.p172mh.webapps.utils.Utils;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.p262mh.webappStart.C8124a;
import com.p262mh.webappStart.DemoObject;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin.DMImagePlugin;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin.DMMediaPlugin;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin.DMSystemPlugin;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity;
import com.tencent.smtt.sdk.TbsReaderView;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.p421e.p425d.C16323b;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.fragments.MainFragment */
/* loaded from: classes3.dex */
public class MainFragment extends WebAppFragment {
    public static final String APIHOST = "apihost";
    public static final String CLOSE_EVENT = "close";
    public static int WAWindowFeature = 0;

    /* renamed from: ag */
    private static String f15582ag = "";

    /* renamed from: ah */
    private static String f15583ah;

    /* renamed from: ai */
    private static String f15584ai;

    /* renamed from: aj */
    private static List<Map> f15585aj;

    /* renamed from: a */
    protected LiquidView f15586a;

    /* renamed from: b */
    C5249a f15587b;

    /* renamed from: f */
    String f15591f;
    public Context mContext;

    /* renamed from: c */
    boolean f15588c = false;

    /* renamed from: d */
    int f15589d = 0;

    /* renamed from: e */
    List f15590e = null;

    /* renamed from: g */
    Runnable f15592g = new Runnable() { // from class: com.gen.mh.webapp_extensions.fragments.MainFragment.5
        @Override // java.lang.Runnable
        public void run() {
            MainFragment.this.f15586a.setVisibility(0);
        }
    };

    public static native String calSign(String str, String str2, String str3, String str4);

    public static native String defaultID();

    public static native String defaultKey();

    public static List<AppInfo> findAll(Context context) {
        Table.setup(context);
        WebAppFragment.appRootDir = new File(context.getFilesDir().getAbsolutePath() + "/webapps");
        return AppInfo.findAll();
    }

    public static void setApiHost(String str) {
        f15582ag = str;
    }

    public String getApiHost() {
        if (TextUtils.isEmpty(f15582ag)) {
            return getActivity().getSharedPreferences("SP_devices", 0).getString("APIHOST", "");
        }
        return f15582ag;
    }

    public static void saveApiHost(String str, Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("SP_devices", 0);
        sharedPreferences.edit().putString("APIHOST", str).commit();
        Logger.m51440i("apiHost", sharedPreferences.getString("APIHOST", ""));
    }

    public static void setWeakUpdate(DOWNLOAD_MODE download_mode) {
        WebAppFragment.download_mode = download_mode;
    }

    public static void setup(Map<String, String> map) {
        String str = map.get("id");
        String str2 = map.get(TransferTable.f7663g);
        if (str == null || str2 == null) {
            Log.e("MainFragment", "There is no id and key!");
            return;
        }
        f15583ah = str;
        f15584ai = str2;
    }

    public static void setMenuIconDatas(List<Map> list) {
        f15585aj = list;
    }

    @Override // com.gen.p172mh.webapp_extensions.fragments.WebAppFragment, com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void initializerPlugins() {
        super.initializerPlugins();
        WebApplication.getInstance().setTempRoot(getTempDir().getAbsolutePath());
        registerPlugin(new C8124a());
        registerPlugin(new DMImagePlugin());
        registerPlugin(new DMSystemPlugin());
        registerPlugin(new DMMediaPlugin());
    }

    @Override // com.gen.p172mh.webapp_extensions.fragments.WebAppFragment
    /* renamed from: a */
    protected void mo52256a() {
        super.mo52256a();
        registerUnity(DemoObject.class, "DemoObject");
        registerUnity(InnerAudioContextUnity.class, "DMAudioContext");
    }

    @Override // com.gen.p172mh.webapp_extensions.fragments.WebAppFragment
    /* renamed from: b */
    protected void mo52246b() {
        super.mo52246b();
        registerNativeView(WebViewNativeView.class, "web.view");
    }

    @Override // com.gen.p172mh.webapp_extensions.fragments.WebAppFragment, com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void initializerUnitObject() {
        super.initializerUnitObject();
        registerObject(BackgroundAudioManagerUnity.getInstance(), "DMAudioManager");
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void gotoNewWebApp(Uri uri, int i) {
        super.gotoNewWebApp(uri, i);
        goAppWithFragment(uri, i);
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void gotoNewWebApp(Map<String, Object> map, int i) {
        Intent intent = new Intent(getContext(), WebAppActivity.class);
        intent.putExtra(WebAppActivity.FRAGMENT_CLASS_KEY, getClass().getName());
        intent.putExtra(WebAppActivity.WORK_PATH_KEY, map.get("url").toString());
        if (i != -1) {
            intent.putExtra("webapp_opener_id", i);
        }
        if (map.containsKey(C17720u.f56329b)) {
            intent.putExtra(WebAppActivity.IS_ON_LINE, ((Boolean) map.get(C17720u.f56329b)).booleanValue());
            intent.putExtra(WebAppActivity.ON_LINE_CRYPTO, getWACrypto());
        }
        if (map.containsKey("configs")) {
            intent.putExtra(WebAppActivity.ON_LINE_CONFIG, (LinkedTreeMap) map.get("configs"));
        }
        intent.putExtra(WebAppActivity.DEFAULT_PATH_KEY, getDefaultsPath());
        startActivity(intent);
    }

    public void goAppWithActivity(Uri uri, int i) {
        Intent intent = new Intent(getContext(), WebAppActivity.class);
        intent.putExtra(WebAppActivity.FRAGMENT_CLASS_KEY, getClass().getName());
        intent.putExtra(WebAppActivity.APP_ID_KEY, uri.getHost());
        if (i != -1) {
            intent.putExtra("webapp_opener_id", i);
        }
        intent.addFlags(C16398a.f51297ad);
        if (uri != null) {
            try {
                String query = uri.getQuery();
                if (query != null) {
                    String[] split = query.split(C2773a.f5664b);
                    HashMap hashMap = new HashMap();
                    for (String str : split) {
                        String[] split2 = str.split("=");
                        hashMap.put(split2[0], split2[1]);
                    }
                    intent.putExtra(WebAppActivity.INIT_PARAMS, hashMap);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        startActivity(intent);
    }

    public void goAppWithFragment(Uri uri, int i) {
        goAppWithFragment(uri, i, null);
    }

    public void goAppWithFragment(Uri uri, int i, Map<String, Object> map) {
        WebAppFragment webAppFragment;
        try {
            webAppFragment = (WebAppFragment) Class.forName(getClass().getName()).newInstance();
        } catch (Exception e) {
            e.printStackTrace();
            webAppFragment = null;
        }
        if (webAppFragment == null) {
            webAppFragment = new MainFragment();
        }
        webAppFragment.setOnBackPressedListener(new OnBackPressedListener() { // from class: com.gen.mh.webapp_extensions.fragments.MainFragment.1
            @Override // com.gen.p172mh.webapps.listener.OnBackPressedListener
            public void onPressed() {
                C5463j.m52068c(MainFragment.this.getFragmentManager());
            }
        });
        webAppFragment.m52248a(this.f15622q);
        if (map != null) {
            if (map.containsKey("configs") && map.get("configs") != null) {
                LinkedTreeMap linkedTreeMap = (LinkedTreeMap) map.get("configs");
                if (linkedTreeMap.containsKey("window")) {
                    Map map2 = (Map) linkedTreeMap.get("window");
                    if (map2.containsKey("pageOrientation")) {
                        C5463j.m52070a(map2.get("pageOrientation").toString(), getActivity());
                    }
                }
                webAppFragment.setOnlineConfig(linkedTreeMap);
            }
            if (map.containsKey(C17720u.f56329b)) {
                webAppFragment.setOnline(((Boolean) map.get(C17720u.f56329b)).booleanValue());
                webAppFragment.setOnLineCrypto(getWACrypto());
            }
        }
        Bundle bundle = new Bundle();
        bundle.putInt(WebAppActivity.CONTAINER_ID, getArguments().getInt(WebAppActivity.CONTAINER_ID));
        if (i != -1) {
            bundle.putInt("webapp_opener_id", i);
        }
        webAppFragment.setArguments(bundle);
        if (webAppFragment.isOnline()) {
            webAppFragment.setWorkPath(uri.toString());
        } else {
            webAppFragment.setAppID(uri.getHost());
        }
        if (uri != null) {
            try {
                String query = uri.getQuery();
                if (query != null) {
                    String[] split = query.split(C2773a.f5664b);
                    HashMap<String, Object> hashMap = new HashMap<>();
                    for (String str : split) {
                        String[] split2 = str.split("=");
                        hashMap.put(split2[0], split2[1]);
                    }
                    webAppFragment.setInitParams(hashMap);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        C5463j.m52071a(webAppFragment, getFragmentManager(), getArguments().getInt(WebAppActivity.CONTAINER_ID));
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void dismiss(final WebViewLaunchFragment webViewLaunchFragment) {
        getHandler().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.fragments.-$$Lambda$MainFragment$ytZS8udJIk6IXlSoBoh6jerBjWE
            @Override // java.lang.Runnable
            public final void run() {
                MainFragment.this.m52257c(webViewLaunchFragment);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m52257c(WebViewLaunchFragment webViewLaunchFragment) {
        webViewLaunchFragment.closeButtonHidden(false);
        C5463j.m52073a(getFragmentManager(), this, webViewLaunchFragment);
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void display(final WebViewLaunchFragment webViewLaunchFragment) {
        getHandler().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.fragments.-$$Lambda$MainFragment$dLO622cM_slR9rfElDPPzgBhTCM
            @Override // java.lang.Runnable
            public final void run() {
                MainFragment.this.m52259b(webViewLaunchFragment);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m52259b(WebViewLaunchFragment webViewLaunchFragment) {
        closeButtonHidden(true);
        C5463j.m52072a(getFragmentManager(), webViewLaunchFragment);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        Logger.m51442e("isShow", getAppID() + C16737c.f52579I + z);
    }

    @Override // android.support.p019v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        Logger.m51442e("isShow", Boolean.valueOf(z));
    }

    public static void cleanAll() {
        Logger.m51441i("clean all start");
        File file = new File(WebApplication.getInstance().getApplication().getFilesDir().toString() + "/webapps.datas/");
        if (file.exists()) {
            Logger.m51441i("delete all cache file");
            Utils.deleteDirWithFile(file);
        }
        AppData[] fromAppID = AppData.fromAppID();
        if (fromAppID == null || fromAppID.length <= 0) {
            Logger.m51441i("db record is clean");
            return;
        }
        for (AppData appData : fromAppID) {
            if (appData != null) {
                Logger.m51441i("clean " + appData.getStorageBlobMap().toString() + " db record");
                appData.clearStorageBlob();
                appData.save();
                Logger.m51441i("clean " + appData.getAppID() + " db record");
            }
        }
    }

    public static void cleanCacheData(String str) {
        File file = new File(WebApplication.getInstance().getApplication().getFilesDir().toString() + "/webapps.datas/" + str);
        Logger.m51441i("clean " + str + " start");
        AppData fromAppID = AppData.fromAppID(str);
        if (fromAppID != null) {
            Logger.m51441i("clean " + fromAppID.getStorageBlobMap().toString() + " db record");
            fromAppID.clearStorageBlob();
            fromAppID.save();
        }
        Logger.m51441i("clean " + str + " db record");
        if (file.exists()) {
            Utils.deleteDirWithFile(file);
        }
        Logger.m51441i("delete " + str + " cache file");
    }

    @Override // com.gen.p172mh.webapp_extensions.fragments.WebAppFragment, com.gen.p172mh.webapps.WebViewLaunchFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f15587b = new C5249a();
        getContext().registerReceiver(this.f15587b, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
    }

    /* renamed from: com.gen.mh.webapp_extensions.fragments.MainFragment$a */
    /* loaded from: classes4.dex */
    class C5249a extends BroadcastReceiver {
        C5249a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            MainFragment.this.f15588c = true;
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.fragments.WebAppFragment, com.gen.p172mh.webapps.WebViewLaunchFragment, android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, @AbstractC0209ag Bundle bundle) {
        FrameLayout frameLayout = (FrameLayout) super.onCreateView(layoutInflater, viewGroup, bundle);
        frameLayout.setBackgroundColor(-1);
        frameLayout.setClickable(true);
        if (Build.VERSION.SDK_INT >= 11) {
            this.f15586a = new LiquidView(getContext());
            this.f15586a.setVisibility(4);
            frameLayout.addView(this.f15586a, frameLayout.indexOfChild(getNativeLayer()) + 1);
            SharedPreferences sharedPreferences = getContext().getSharedPreferences("SP_WEB_APP", 0);
            this.f15586a.setFirstPosition(sharedPreferences.getFloat("L_TARGET_X", 200.0f), sharedPreferences.getFloat("L_TARGET_Y", 200.0f));
            List<Map> list = f15585aj;
            if (list != null) {
                setMenuIcons(list);
            } else {
                ArrayList arrayList = new ArrayList();
                HashMap hashMap = new HashMap();
                hashMap.put("src", Integer.valueOf(C5201R.mipmap.close));
                hashMap.put(TransferTable.f7663g, "close");
                arrayList.add(hashMap);
                setMenuIcons(arrayList);
            }
        }
        return frameLayout;
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebBizOperation
    public void loadEnd() {
        super.loadEnd();
        if (!isCloseButtonHidden()) {
            getHandler().post(this.f15592g);
        }
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebBizOperation
    public void setMenuIcons(final List<Map> list) {
        super.setMenuIcons(list);
        this.f15586a.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.fragments.MainFragment.2
            @Override // java.lang.Runnable
            public void run() {
                int i;
                if (MainFragment.this.f15586a != null) {
                    LiquidView.IconButton[] iconButtonArr = new LiquidView.IconButton[list.size()];
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        iconButtonArr[i2] = new LiquidView.IconButton(MainFragment.this.getContext());
                        try {
                            i = Integer.valueOf(((Map) list.get(i2)).get("src").toString()).intValue();
                        } catch (Exception unused) {
                            Logger.m51442e("menu_icon", "icon resId error");
                            i = C5201R.mipmap.close;
                        }
                        SelectionSpec.getInstance().imageEngine.load(iconButtonArr[i2].getImageView().f16005b.getContext(), iconButtonArr[i2].getImageView().f16005b, i);
                    }
                    MainFragment.this.f15586a.setIcons(iconButtonArr);
                }
                MainFragment.this.f15586a.setOnButtonClicked(new LiquidView.OnButtonClicked() { // from class: com.gen.mh.webapp_extensions.fragments.MainFragment.2.1
                    @Override // com.gen.p172mh.webapp_extensions.views.LiquidView.OnButtonClicked
                    public void onClick(View view, int i3) {
                        String str = (String) ((Map) list.get(i3)).get(TransferTable.f7663g);
                        if (TextUtils.isEmpty(str) || !"close".equals(str)) {
                            View.OnClickListener onClickListener = (View.OnClickListener) ((Map) list.get(i3)).get("onClick");
                            if (onClickListener != null) {
                                onClickListener.onClick(view);
                                return;
                            }
                            return;
                        }
                        MainFragment.this.m51613k();
                    }
                });
            }
        });
    }

    @Override // android.support.p019v4.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.f15588c && getActivity() != null && getActivity().getCurrentFocus() != null && getActivity().getCurrentFocus().getWindowToken() != null) {
            ((InputMethodManager) this.f15614i.getSystemService("input_method")).hideSoftInputFromWindow(getActivity().getCurrentFocus().getWindowToken(), 0);
            this.f15588c = false;
            getActivity().getCurrentFocus().clearFocus();
        }
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void setScriptMenuIcons(final List<Map> list) {
        super.setScriptMenuIcons(list);
        this.f15586a.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.fragments.MainFragment.3
            @Override // java.lang.Runnable
            public void run() {
                if (MainFragment.this.f15586a != null) {
                    LiquidView.IconButton[] iconButtonArr = new LiquidView.IconButton[list.size()];
                    for (int i = 0; i < list.size(); i++) {
                        iconButtonArr[i] = new LiquidView.IconButton(MainFragment.this.getContext());
                        if (((Map) list.get(i)).get("type") == null || !"localResource".equals(((Map) list.get(i)).get("type"))) {
                            SelectionSpec.getInstance().imageEngine.load(iconButtonArr[i].getImageView().f16005b.getContext(), iconButtonArr[i].getImageView().f16005b, Uri.parse(((Map) list.get(i)).get("src").toString()));
                        } else {
                            SelectionSpec.getInstance().imageEngine.load(iconButtonArr[i].getImageView().f16005b.getContext(), iconButtonArr[i].getImageView().f16005b, Integer.valueOf(((Map) list.get(i)).get("src").toString()).intValue());
                        }
                    }
                    MainFragment.this.f15586a.m52024a(iconButtonArr);
                }
                MainFragment.this.f15586a.setOnScriptButtonClicked(new LiquidView.OnButtonClicked() { // from class: com.gen.mh.webapp_extensions.fragments.MainFragment.3.1
                    @Override // com.gen.p172mh.webapp_extensions.views.LiquidView.OnButtonClicked
                    public void onClick(View view, int i2) {
                        HashMap hashMap = new HashMap();
                        hashMap.put(TransferTable.f7663g, (String) ((Map) list.get(i2)).get(TransferTable.f7663g));
                        MainFragment.this.executeEvent("system.menu.click", hashMap, null);
                    }
                });
            }
        });
    }

    @Override // com.gen.p172mh.webapp_extensions.fragments.WebAppFragment, com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void closeButtonHidden(boolean z) {
        super.closeButtonHidden(z);
        LiquidView liquidView = this.f15586a;
        if (liquidView != null) {
            liquidView.setVisibility(z ? 0 : 4);
        }
    }

    static {
        System.loadLibrary("scan");
    }

    @Override // com.gen.p172mh.webapp_extensions.fragments.WebAppFragment, com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void requestAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
        loadAppInfo(str, onAppInfoResponse);
    }

    @Override // com.gen.p172mh.webapps.WebViewLaunchFragment, com.gen.p172mh.webapps.listener.IWebFragmentController
    public void reloadAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
        this.f15590e = null;
        loadAppInfo(str, onAppInfoResponse);
    }

    public void loadAppInfo(String str, final OnAppInfoResponse onAppInfoResponse) {
        String str2;
        byte[] bytes;
        String str3 = "";
        try {
            final boolean z = !TextUtils.isEmpty(str) && str.equals(Utils.getIoDefaultName());
            String defaultID = z ? defaultID() : f15583ah;
            String defaultKey = z ? defaultKey() : f15584ai;
            StringBuilder sb = new StringBuilder();
            sb.append("/api/app/applet/applet/queryAppletV2/");
            sb.append(f15583ah == null ? defaultID : f15583ah);
            String sb2 = sb.toString();
            if (z) {
                setDefaultsKey(defaultKey);
            } else {
                setWorkKey(defaultKey);
            }
            if (getApiHost().equals(str3)) {
                m52250a((IErrorInfo) C5751a.m51518a(201, getString(C5201R.string.no_api_host)));
                return;
            }
            if (f15583ah == null && getWorkPath() != null) {
                defaultID = defaultID();
                defaultKey = defaultKey();
            }
            String str4 = getApiHost() + sb2;
            Logger.m51441i("apiPath:" + str4);
            Logger.m51441i("aID:" + defaultID + " aKey:" + defaultKey);
            Date date = new Date();
            Request request = new Request();
            request.setUrl(new URL(str4 + "?time=" + System.currentTimeMillis()));
            request.setMethod("POST");
            long time = date.getTime() / 1000;
            final C5449b bVar = new C5449b(time);
            request.setRequestHeaders("X-Client-TimeStamp", String.valueOf(time));
            int a = C5459g.m52083a(getContext());
            if (a == 1) {
                str2 = "Wifi";
            } else if (a == 2) {
                str2 = "2G";
            } else if (a == 3) {
                str2 = "3G";
            } else if (a != 4) {
                onAppInfoResponse.onFail(C5751a.m51518a(200, getString(C5201R.string.no_net_work)));
                return;
            } else {
                str2 = "4G";
            }
            HashMap hashMap = new HashMap();
            hashMap.put("appletAlias", this.f16633K);
            hashMap.put("baseAppletAlias", Utils.getIoDefaultName());
            String json = new Gson().toJson(hashMap);
            String a2 = bVar.m52110a(json);
            if (getActivity() != null) {
                str3 = getActivity().getPackageName();
            }
            String str5 = "{\"key\":\"" + bVar.m52111a() + "\",\"data\":\"" + a2 + "\"}";
            String str6 = "APP/" + str3 + " SYS/Android;" + Build.VERSION.RELEASE + " FM/android;" + Build.MODEL + " NE/" + str2 + " LANG/" + Locale.getDefault().getLanguage() + " SDK/" + Utils.SDK_VERSION + C2794j.f5764b + Utils.getDevicesId(getContext());
            String valueOf = String.valueOf(time);
            if (f15584ai != null) {
                defaultKey = f15584ai;
            }
            request.setRequestHeaders("X-Client-Sign", calSign(sb2, valueOf, json, defaultKey));
            request.setRequestHeaders("X-Client-Identity", str6);
            Request.Body body = new Request.Body();
            body.contentType = "application/json";
            body.inputStream = new ByteArrayInputStream(str5.getBytes());
            body.contentLength = bytes.length;
            request.setBody(body);
            request.setRequestListener(new RequestResultListener() { // from class: com.gen.mh.webapp_extensions.fragments.MainFragment.4

                /* renamed from: a */
                boolean f15600a = false;

                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public void onFail(int i, String str7) {
                    onAppInfoResponse.onFail(C5751a.m51518a(i, str7));
                }

                @Override // com.gen.p172mh.webapps.listener.RequestResultListener
                public void onComplete(Request.Response response, byte[] bArr) {
                    try {
                        if (response.headers.containsKey("X-Server-Encrpt")) {
                            this.f15600a = response.headers.get("X-Server-Encrpt").get(0).equals("1");
                        }
                        String str7 = new String(bArr);
                        if (this.f15600a) {
                            str7 = bVar.m52108b(((Map) new Gson().fromJson(str7, (Class<Object>) Map.class)).get("data").toString());
                        }
                        Logger.m51445d(str7);
                        Map map = (Map) new Gson().fromJson(str7, (Class<Object>) Map.class);
                        int checkCode = MainFragment.this.checkCode(map);
                        if (map.get(C16398a.f51290X) == null || ((Boolean) map.get(C16398a.f51290X)).booleanValue()) {
                            Object obj = map.get(C16398a.f51290X);
                            MainFragment.this.f15591f = map.get("imgAddr").toString();
                            if (!(obj instanceof Boolean) || !((Boolean) obj).booleanValue()) {
                                onAppInfoResponse.onFail(C5751a.m51518a(checkCode, (String) map.get("description")));
                                return;
                            }
                            MainFragment.this.f15590e = (List) map.get("data");
                            MainFragment.this.doResponse(z, onAppInfoResponse);
                            return;
                        }
                        onAppInfoResponse.onFail(C5751a.m51518a(checkCode, (String) map.get("description")));
                    } catch (Exception e) {
                        e.printStackTrace();
                        onAppInfoResponse.onFail(C5751a.m51518a(203, MainFragment.this.getString(C5201R.string.loading_fail)));
                    }
                }
            });
            if (this.f15590e == null) {
                request.start();
            } else {
                doResponse(z, onAppInfoResponse);
            }
        } catch (Exception e) {
            e.printStackTrace();
            onAppInfoResponse.onFail(C5751a.m51518a(203, getString(C5201R.string.loading_fail)));
        }
    }

    public int checkCode(Map map) {
        if (!(map == null || !map.containsKey(C16323b.f50960t) || map.get(C16323b.f50960t) == null)) {
            if (map.get(C16323b.f50960t) instanceof String) {
                return Integer.valueOf(map.get(C16323b.f50960t).toString()).intValue();
            }
            if (map.get(C16323b.f50960t) instanceof Number) {
                return ((Number) map.get(C16323b.f50960t)).intValue();
            }
        }
        return -1;
    }

    public void doResponse(boolean z, OnAppInfoResponse onAppInfoResponse) {
        Map map;
        String str;
        AppResponse appResponse = new AppResponse();
        List list = this.f15590e;
        if (list == null || list.size() <= 1) {
            map = (Map) this.f15590e.get(0);
        } else {
            map = (Map) this.f15590e.get(!z ? 1 : 0);
        }
        appResponse.version = map.get("version").toString();
        appResponse.title = map.get("title").toString();
        appResponse.imageUrl = this.f15591f + map.get("imgPath").toString();
        appResponse.zipUrl = this.f15591f + map.get("zipPath").toString();
        String obj = map.get(TbsReaderView.KEY_FILE_PATH).toString();
        appResponse.url = this.f15591f + obj.substring(0, obj.lastIndexOf("/"));
        if (!z) {
            String str2 = null;
            if (map.get("loadingBgImg") != null) {
                if (TextUtils.isEmpty((String) map.get("loadingBgImg"))) {
                    str = null;
                } else {
                    str = this.f15591f + map.get("loadingBgImg").toString();
                }
                appResponse.loadingBgImg = str;
            }
            if (map.get("loadingBgColor") != null) {
                appResponse.loadingBgColor = TextUtils.isEmpty((String) map.get("loadingBgColor")) ? null : map.get("loadingBgColor").toString();
            }
            if (map.get("loadingImg") != null) {
                try {
                    Gson gson = new Gson();
                    AppResponse.LoadingImgBean loadingImgBean = (AppResponse.LoadingImgBean) gson.fromJson(gson.toJson(map.get("loadingImg")), (Class<Object>) AppResponse.LoadingImgBean.class);
                    if (loadingImgBean.imgPath != null) {
                        str2 = this.f15591f + loadingImgBean.imgPath;
                    }
                    loadingImgBean.imgPath = str2;
                    appResponse.loadingImg = loadingImgBean;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        onAppInfoResponse.onComplete(appResponse);
    }

    @Override // com.gen.p172mh.webapp_extensions.fragments.WebAppFragment, android.support.p019v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (!(getHandler() == null || this.f15592g == null)) {
            getHandler().removeCallbacks(this.f15592g);
            getContext().unregisterReceiver(this.f15587b);
        }
        m52258c();
    }

    /* renamed from: c */
    protected void m52258c() {
        LiquidView liquidView = this.f15586a;
        if (liquidView != null) {
            liquidView.removeAllViews();
            this.f15586a = null;
        }
        if (this.f15620o != null) {
            this.f15620o.removeAllViews();
            this.f15620o = null;
        }
    }
}
