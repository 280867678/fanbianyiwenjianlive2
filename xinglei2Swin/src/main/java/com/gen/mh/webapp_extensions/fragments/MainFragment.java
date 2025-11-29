package com.gen.mh.webapp_extensions.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.i;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapp_extensions.activities.WebAppActivity;
import com.gen.mh.webapp_extensions.listener.DOWNLOAD_MODE;
import com.gen.mh.webapp_extensions.modules.AppInfo;
import com.gen.mh.webapp_extensions.utils.CryptoHelper;
import com.gen.mh.webapp_extensions.utils.NetWorkUtils;
import com.gen.mh.webapp_extensions.utils.Tool;
import com.gen.mh.webapp_extensions.views.ICover;
import com.gen.mh.webapp_extensions.views.LiquidView;
import com.gen.mh.webapp_extensions.views.WebViewNativeView;
import com.gen.mh.webapps.WebViewLaunchFragment;
import com.gen.mh.webapps.database.Table;
import com.gen.mh.webapps.listener.AppResponse;
import com.gen.mh.webapps.listener.AppResponse.LoadingImgBean;
import com.gen.mh.webapps.listener.IWebBizOperation;
import com.gen.mh.webapps.listener.IWebFragmentController.-CC;
import com.gen.mh.webapps.listener.OnAppInfoResponse;
import com.gen.mh.webapps.listener.RequestResultListener;
import com.gen.mh.webapps.modules.AppData;
import com.gen.mh.webapps.modules.ErrorInfoImpl;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.Request;
import com.gen.mh.webapps.utils.Request.Body;
import com.gen.mh.webapps.utils.Request.Response;
import com.gen.mh.webapps.utils.Utils;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.mh.webappStart.DemoObject;
import com.mh.webappStart.MyPlugin;
import com.mh.webappStart.android_plugin_impl.plugins.plugin.DMImagePlugin;
import com.mh.webappStart.android_plugin_impl.plugins.plugin.DMMediaPlugin;
import com.mh.webappStart.android_plugin_impl.plugins.plugin.DMSystemPlugin;
import com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BackgroundAudioManagerUnity;
import com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.InnerAudioContextUnity;
import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue.Application;
import com.tencent.smtt.sdk.TbsReaderView;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.eclipse.jetty.http.HttpMethods;

public class MainFragment extends WebAppFragment {
    public static final String APIHOST = "apihost";
    public static final String CLOSE_EVENT = "close";
    public static final String RELOAD = "reload";
    public static int WAWindowFeature = 0;
    private static String aID = null;
    private static String aKey = null;
    private static String apiHost = "";
    private static List<Map> menuIcons;
    int appCount = 0;
    List dataList = null;
    String host;
    boolean isOpenSoftKeyBoard = false;
    protected LiquidView liquidView;
    public Context mContext;
    MainFragment$HomeKeyEventBroadCastReceiver receiver;
    Runnable showRunAble = new MainFragment$5(this);

    public static native String calSign(String str, String str2, String str3, String str4);

    public static native String defaultID();

    public static native String defaultKey();

    public static List<AppInfo> findAll(Context context) {
        Table.setup(context);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(context.getFilesDir().getAbsolutePath());
        stringBuilder.append("/webapps");
        WebAppFragment.appRootDir = new File(stringBuilder.toString());
        return AppInfo.findAll();
    }

    public static void setApiHost(String str) {
        apiHost = str;
    }

    public String getApiHost() {
        if (TextUtils.isEmpty(apiHost)) {
            return getActivity().getSharedPreferences("SP_devices", 0).getString("APIHOST", "");
        }
        return apiHost;
    }

    public static void saveApiHost(String str, Context context) {
        context = context.getSharedPreferences("SP_devices", 0);
        String str2 = "APIHOST";
        context.edit().putString(str2, str).commit();
        Logger.i("apiHost", context.getString(str2, ""));
    }

    public static void setWeakUpdate(DOWNLOAD_MODE download_mode) {
        WebAppFragment.download_mode = download_mode;
    }

    public static void setup(Map<String, String> map) {
        String str = (String) map.get("id");
        String str2 = (String) map.get("key");
        if (str == null || str2 == null) {
            Log.e("MainFragment", "There is no id and key!");
            return;
        }
        aID = str;
        aKey = str2;
    }

    public static void setMenuIconDatas(List<Map> list) {
        menuIcons = list;
    }

    public void initializerPlugins() {
        super.initializerPlugins();
        WebApplication.getInstance().setTempRoot(getTempDir().getAbsolutePath());
        registerPlugin(new MyPlugin());
        registerPlugin(new DMImagePlugin());
        registerPlugin(new DMSystemPlugin());
        registerPlugin(new DMMediaPlugin());
    }

    protected void registerUnityClass() {
        super.registerUnityClass();
        registerUnity(DemoObject.class, "DemoObject");
        registerUnity(InnerAudioContextUnity.class, "DMAudioContext");
    }

    protected void registerNativeViewClass() {
        super.registerNativeViewClass();
        registerNativeView(WebViewNativeView.class, "web.view");
    }

    public void initializerUnitObject() {
        super.initializerUnitObject();
        registerObject(BackgroundAudioManagerUnity.getInstance(), "DMAudioManager");
    }

    public void gotoNewWebApp(Uri uri, int i) {
        -CC.$default$gotoNewWebApp(this, uri, i);
        goAppWithFragment(uri, i);
    }

    public void gotoNewWebApp(Map<String, Object> map, int i) {
        Intent intent = new Intent(getContext(), WebAppActivity.class);
        intent.putExtra(WebAppActivity.FRAGMENT_CLASS_KEY, getClass().getName());
        intent.putExtra(WebAppActivity.WORK_PATH_KEY, map.get("url").toString());
        if (i != -1) {
            intent.putExtra("webapp_opener_id", i);
        }
        i = "app";
        if (map.containsKey(i)) {
            intent.putExtra("is_on_line", ((Boolean) map.get(i)).booleanValue());
            i = "aem";
            boolean containsKey = map.containsKey(i);
            boolean z = true;
            String str = WebAppActivity.AEM;
            if (containsKey) {
                i = (map.get(i) == null || ((Boolean) map.get(i)).booleanValue() == 0) ? 0 : 1;
                intent.putExtra(str, i);
            }
            i = "nem";
            if (map.containsKey(i)) {
                if (map.get(i) == null || ((Boolean) map.get(i)).booleanValue() == 0) {
                    z = false;
                }
                intent.putExtra(str, z);
            }
            intent.putExtra(WebAppActivity.ON_LINE_CRYPTO, getWACrypto());
        }
        i = "configs";
        if (map.containsKey(i)) {
            intent.putExtra("on_line_config", (LinkedTreeMap) map.get(i));
        }
        i = "cover";
        if (map.containsKey(i)) {
            intent.putExtra(WebAppActivity.ON_LINE_COVER, (LinkedTreeMap) map.get(i));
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
        intent.addFlags(268435456);
        if (uri != null) {
            try {
                uri = uri.getQuery();
                if (uri != null) {
                    uri = uri.split(a.b);
                    i = new HashMap();
                    for (String split : uri) {
                        String[] split2 = split.split("=");
                        i.put(split2[0], split2[1]);
                    }
                    intent.putExtra(WebAppActivity.INIT_PARAMS, i);
                }
            } catch (Uri uri2) {
                uri2.printStackTrace();
            }
        }
        startActivity(intent);
    }

    public void goAppWithFragment(Uri uri, int i) {
        goAppWithFragment(uri, i, null);
    }

    public void goAppWithFragment(Uri uri, int i, Map<String, Object> map) {
        Fragment fragment;
        String str;
        try {
            fragment = (WebAppFragment) Class.forName(getClass().getName()).newInstance();
        } catch (Exception e) {
            e.printStackTrace();
            fragment = null;
        }
        if (fragment == null) {
            fragment = new MainFragment();
        }
        fragment.setOnBackPressedListener(new MainFragment$1(this));
        fragment.setErrorEventListeners(this.errorEventListeners);
        if (map != null) {
            String str2 = "configs";
            if (map.containsKey(str2) && map.get(str2) != null) {
                LinkedTreeMap linkedTreeMap = (LinkedTreeMap) map.get(str2);
                str = "window";
                if (linkedTreeMap.containsKey(str)) {
                    Map map2 = (Map) linkedTreeMap.get(str);
                    String str3 = "pageOrientation";
                    if (map2.containsKey(str3)) {
                        Tool.checkOrientation(map2.get(str3).toString(), getActivity());
                    }
                }
                fragment.setOnlineConfig(linkedTreeMap);
            }
            str2 = "app";
            if (map.containsKey(str2)) {
                fragment.setOnline(((Boolean) map.get(str2)).booleanValue());
                fragment.setOnLineCrypto(getWACrypto());
            }
        }
        map = new Bundle();
        Bundle arguments = getArguments();
        str = WebAppActivity.CONTAINER_ID;
        map.putInt(str, arguments.getInt(str));
        if (i != -1) {
            map.putInt("webapp_opener_id", i);
        }
        fragment.setArguments(map);
        if (fragment.isOnline() != 0) {
            fragment.setWorkPath(uri.toString());
        } else {
            fragment.setAppID(uri.getHost());
        }
        if (uri != null) {
            try {
                uri = uri.getQuery();
                if (uri != null) {
                    uri = uri.split(a.b);
                    i = new HashMap();
                    for (String split : uri) {
                        String[] split2 = split.split("=");
                        i.put(split2[0], split2[1]);
                    }
                    fragment.setInitParams(i);
                }
            } catch (Uri uri2) {
                uri2.printStackTrace();
            }
        }
        Tool.addFragment(fragment, getFragmentManager(), getArguments().getInt(str));
    }

    public void dismiss(WebViewLaunchFragment webViewLaunchFragment) {
        getHandler().post(new -$$Lambda$MainFragment$bLlHvhPPfGA07wv54vJgqQ18t1Q(this, webViewLaunchFragment));
    }

    public /* synthetic */ void lambda$dismiss$0$MainFragment(WebViewLaunchFragment webViewLaunchFragment) {
        webViewLaunchFragment.closeButtonHidden(false);
        Tool.dismiss(getFragmentManager(), this, webViewLaunchFragment);
    }

    public void display(WebViewLaunchFragment webViewLaunchFragment) {
        getHandler().post(new -$$Lambda$MainFragment$NQc38b-CCiskU7WY7vVy4zCYLbY(this, webViewLaunchFragment));
    }

    public /* synthetic */ void lambda$display$1$MainFragment(WebViewLaunchFragment webViewLaunchFragment) {
        closeButtonHidden(true);
        Tool.display(getFragmentManager(), webViewLaunchFragment);
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getAppID());
        stringBuilder.append(":");
        stringBuilder.append(z);
        Logger.e("isShow", stringBuilder.toString());
    }

    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        Logger.e("isShow", Boolean.valueOf(z));
    }

    public static void cleanAll() {
        Logger.i("clean all start");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(WebApplication.getInstance().getApplication().getFilesDir().toString());
        stringBuilder.append("/webapps.datas/");
        File file = new File(stringBuilder.toString());
        if (file.exists()) {
            Logger.i("delete all cache file");
            Utils.deleteDirWithFile(file);
        }
        AppData[] fromAppID = AppData.fromAppID();
        if (fromAppID == null || fromAppID.length <= 0) {
            Logger.i("db record is clean");
            return;
        }
        for (AppData appData : fromAppID) {
            if (appData != null) {
                StringBuilder stringBuilder2 = new StringBuilder();
                String str = "clean ";
                stringBuilder2.append(str);
                stringBuilder2.append(appData.getStorageBlobMap().toString());
                String str2 = " db record";
                stringBuilder2.append(str2);
                Logger.i(stringBuilder2.toString());
                appData.clearStorageBlob();
                appData.save();
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str);
                stringBuilder2.append(appData.getAppID());
                stringBuilder2.append(str2);
                Logger.i(stringBuilder2.toString());
            }
        }
    }

    public static void cleanCacheData(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(WebApplication.getInstance().getApplication().getFilesDir().toString());
        stringBuilder.append("/webapps.datas/");
        stringBuilder.append(str);
        File file = new File(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        String str2 = "clean ";
        stringBuilder.append(str2);
        stringBuilder.append(str);
        stringBuilder.append(" start");
        Logger.i(stringBuilder.toString());
        AppData fromAppID = AppData.fromAppID(str);
        String str3 = " db record";
        if (fromAppID != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str2);
            stringBuilder2.append(fromAppID.getStorageBlobMap().toString());
            stringBuilder2.append(str3);
            Logger.i(stringBuilder2.toString());
            fromAppID.clearStorageBlob();
            fromAppID.save();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append(str);
        stringBuilder.append(str3);
        Logger.i(stringBuilder.toString());
        if (file.exists()) {
            Utils.deleteDirWithFile(file);
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("delete ");
        stringBuilder3.append(str);
        stringBuilder3.append(" cache file");
        Logger.i(stringBuilder3.toString());
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.receiver = new MainFragment$HomeKeyEventBroadCastReceiver(this);
        getContext().registerReceiver(this.receiver, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        FrameLayout frameLayout = (FrameLayout) super.onCreateView(layoutInflater, viewGroup, bundle);
        frameLayout.setBackgroundColor(-1);
        frameLayout.setClickable(true);
        if (VERSION.SDK_INT >= 11) {
            this.liquidView = new LiquidView(getContext());
            this.liquidView.setVisibility(4);
            frameLayout.addView(this.liquidView, frameLayout.indexOfChild(getNativeLayer()) + 1);
            viewGroup = getContext().getSharedPreferences("SP_WEB_APP", null);
            this.liquidView.setFirstPosition(viewGroup.getFloat("L_TARGET_X", 200.0f), viewGroup.getFloat("L_TARGET_Y", 200.0f));
            viewGroup = menuIcons;
            if (viewGroup != null) {
                setMenuIcons(viewGroup);
            } else {
                viewGroup = new ArrayList();
                bundle = new HashMap();
                bundle.put("src", Integer.valueOf(R.mipmap.close));
                bundle.put("key", "close");
                viewGroup.add(bundle);
                setMenuIcons(viewGroup);
            }
        }
        return frameLayout;
    }

    public void loadEnd() {
        IWebBizOperation.-CC.$default$loadEnd(this);
        if (!isCloseButtonHidden()) {
            getHandler().post(this.showRunAble);
        }
    }

    public void setMenuIcons(List<Map> list) {
        IWebBizOperation.-CC.$default$setMenuIcons(this, list);
        this.liquidView.post(new MainFragment$2(this, list));
    }

    public void onStart() {
        super.onStart();
        if (this.isOpenSoftKeyBoard && getActivity() != null && getActivity().getCurrentFocus() != null) {
            if (getActivity().getCurrentFocus().getWindowToken() != null) {
                ((InputMethodManager) this.context.getSystemService("input_method")).hideSoftInputFromWindow(getActivity().getCurrentFocus().getWindowToken(), 0);
                this.isOpenSoftKeyBoard = false;
                getActivity().getCurrentFocus().clearFocus();
            }
        }
    }

    public void setScriptMenuIcons(List<Map> list) {
        if (menuIcons == null) {
            -CC.$default$setScriptMenuIcons(this, list);
            this.liquidView.post(new MainFragment$3(this, list));
        }
    }

    public void closeButtonHidden(boolean z) {
        super.closeButtonHidden(z);
        RelativeLayout relativeLayout = this.liquidView;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(z ? false : true);
        }
    }

    static {
        System.loadLibrary("scan");
    }

    public void requestAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
        loadAppInfo(str, onAppInfoResponse);
    }

    public void reloadAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
        this.dataList = null;
        loadAppInfo(str, onAppInfoResponse);
    }

    public void loadAppInfo(String str, final OnAppInfoResponse onAppInfoResponse) {
        String str2 = "";
        try {
            str = (TextUtils.isEmpty(str) || str.equals(Utils.getIoDefaultName()) == null) ? null : true;
            String defaultID = str != null ? defaultID() : aID;
            String defaultKey = str != null ? defaultKey() : aKey;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("/api/app/applet/applet/queryAppletV2/");
            stringBuilder.append(aID == null ? defaultID : aID);
            String stringBuilder2 = stringBuilder.toString();
            if (str != null) {
                setDefaultsKey(defaultKey);
            } else {
                setWorkKey(defaultKey);
            }
            if (getApiHost().equals(str2)) {
                failed(ErrorInfoImpl.newInstance(201, getString(R.string.no_api_host)));
                return;
            }
            String str3;
            if (aID == null && getWorkPath() != null) {
                defaultID = defaultID();
                defaultKey = defaultKey();
            }
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(getApiHost());
            stringBuilder3.append(stringBuilder2);
            String stringBuilder4 = stringBuilder3.toString();
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("apiPath:");
            stringBuilder5.append(stringBuilder4);
            Logger.i(stringBuilder5.toString());
            stringBuilder5 = new StringBuilder();
            stringBuilder5.append("aID:");
            stringBuilder5.append(defaultID);
            stringBuilder5.append(" aKey:");
            stringBuilder5.append(defaultKey);
            Logger.i(stringBuilder5.toString());
            Date date = new Date();
            Request request = new Request();
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append(stringBuilder4);
            stringBuilder6.append("?time=");
            stringBuilder6.append(System.currentTimeMillis());
            request.setUrl(new URL(stringBuilder6.toString()));
            request.setMethod(HttpMethods.POST);
            long time = date.getTime() / 1000;
            final CryptoHelper cryptoHelper = new CryptoHelper(time);
            request.setRequestHeaders("X-Client-TimeStamp", String.valueOf(time));
            int aPNType = NetWorkUtils.getAPNType(getContext());
            if (aPNType == 1) {
                str3 = "Wifi";
            } else if (aPNType == 2) {
                str3 = "2G";
            } else if (aPNType == 3) {
                str3 = "3G";
            } else if (aPNType != 4) {
                onAppInfoResponse.onFail(ErrorInfoImpl.newInstance(200, getString(R.string.no_net_work)));
                return;
            } else {
                str3 = "4G";
            }
            Map hashMap = new HashMap();
            hashMap.put("appletAlias", this.appID);
            hashMap.put("baseAppletAlias", Utils.getIoDefaultName());
            stringBuilder4 = new Gson().toJson(hashMap);
            String cryptoBody = cryptoHelper.cryptoBody(stringBuilder4);
            if (getActivity() != null) {
                str2 = getActivity().getPackageName();
            }
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append("{\"key\":\"");
            stringBuilder7.append(cryptoHelper.rsaEncrypt());
            stringBuilder7.append("\",\"data\":\"");
            stringBuilder7.append(cryptoBody);
            stringBuilder7.append("\"}");
            cryptoBody = stringBuilder7.toString();
            stringBuilder7 = new StringBuilder();
            stringBuilder7.append("APP/");
            stringBuilder7.append(str2);
            stringBuilder7.append(" SYS/Android;");
            stringBuilder7.append(VERSION.RELEASE);
            stringBuilder7.append(" FM/android;");
            stringBuilder7.append(Build.MODEL);
            stringBuilder7.append(" NE/");
            stringBuilder7.append(str3);
            stringBuilder7.append(" LANG/");
            stringBuilder7.append(Locale.getDefault().getLanguage());
            stringBuilder7.append(" SDK/");
            stringBuilder7.append(Utils.SDK_VERSION);
            stringBuilder7.append(i.b);
            stringBuilder7.append(Utils.getDevicesId(getContext()));
            str2 = stringBuilder7.toString();
            str3 = String.valueOf(time);
            if (aKey != null) {
                defaultKey = aKey;
            }
            request.setRequestHeaders("X-Client-Sign", calSign(stringBuilder2, str3, stringBuilder4, defaultKey));
            request.setRequestHeaders("X-Client-Identity", str2);
            Body body = new Body();
            body.contentType = "application/json";
            byte[] bytes = cryptoBody.getBytes();
            body.inputStream = new ByteArrayInputStream(bytes);
            body.contentLength = (long) bytes.length;
            request.setBody(body);
            request.setRequestListener(new RequestResultListener() {
                boolean isNeedDecrypt = null;

                public void onFail(int i, String str) {
                    onAppInfoResponse.onFail(ErrorInfoImpl.newInstance(i, str));
                }

                public void onComplete(Response response, byte[] bArr) {
                    String str = "X-Server-Encrpt";
                    String str2 = "success";
                    try {
                        if (response.headers.containsKey(str)) {
                            this.isNeedDecrypt = ((String) ((List) response.headers.get(str)).get(0)).equals("1");
                        }
                        response = new String(bArr);
                        str = "data";
                        if (this.isNeedDecrypt != null) {
                            response = cryptoHelper.decryptBody(((Map) new Gson().fromJson(response, Map.class)).get(str).toString());
                        }
                        Logger.d(response);
                        Map map = (Map) new Gson().fromJson(response, Map.class);
                        bArr = MainFragment.this.checkCode(map);
                        Object obj = map.get(str2);
                        String str3 = Application.description;
                        if (obj != null) {
                            if (!((Boolean) map.get(str2)).booleanValue()) {
                                onAppInfoResponse.onFail(ErrorInfoImpl.newInstance(bArr, (String) map.get(str3)));
                                return;
                            }
                        }
                        Object obj2 = map.get(str2);
                        MainFragment.this.host = map.get("imgAddr").toString();
                        if ((obj2 instanceof Boolean) && ((Boolean) obj2).booleanValue()) {
                            MainFragment.this.dataList = (List) map.get(str);
                            MainFragment.this.doResponse(str, onAppInfoResponse);
                        }
                        onAppInfoResponse.onFail(ErrorInfoImpl.newInstance(bArr, (String) map.get(str3)));
                    } catch (Response response2) {
                        response2.printStackTrace();
                        onAppInfoResponse.onFail(ErrorInfoImpl.newInstance(203, MainFragment.this.getString(R.string.loading_fail)));
                    }
                }
            });
            if (this.dataList == null) {
                request.start();
            } else {
                doResponse(str, onAppInfoResponse);
            }
            return;
        } catch (String str4) {
            str4.printStackTrace();
            onAppInfoResponse.onFail(ErrorInfoImpl.newInstance(203, getString(R.string.loading_fail)));
        }
    }

    public int checkCode(Map map) {
        if (map != null) {
            String str = "code";
            if (map.containsKey(str) && map.get(str) != null) {
                if (map.get(str) instanceof String) {
                    return Integer.valueOf(map.get(str).toString()).intValue();
                }
                if (map.get(str) instanceof Number) {
                    return ((Number) map.get(str)).intValue();
                }
            }
        }
        return -1;
    }

    public void doResponse(boolean z, OnAppInfoResponse onAppInfoResponse) {
        Map map;
        AppResponse appResponse = new AppResponse();
        List list = this.dataList;
        if (list == null || list.size() <= 1) {
            map = (Map) this.dataList.get(0);
        } else {
            map = (Map) this.dataList.get(z ^ 1);
        }
        appResponse.version = map.get("version").toString();
        appResponse.title = map.get("title").toString();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.host);
        stringBuilder.append(map.get("imgPath").toString());
        appResponse.imageUrl = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(this.host);
        stringBuilder.append(map.get("zipPath").toString());
        appResponse.zipUrl = stringBuilder.toString();
        String obj = map.get(TbsReaderView.KEY_FILE_PATH).toString();
        String substring = obj.substring(0, obj.lastIndexOf("/"));
        stringBuilder = new StringBuilder();
        stringBuilder.append(this.host);
        stringBuilder.append(substring);
        appResponse.url = stringBuilder.toString();
        if (!z) {
            z = "loadingBgImg";
            obj = null;
            if (map.get(z) != null) {
                if (TextUtils.isEmpty((String) map.get(z))) {
                    z = false;
                } else {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(this.host);
                    stringBuilder2.append(map.get(z).toString());
                    z = stringBuilder2.toString();
                }
                appResponse.loadingBgImg = z;
            }
            z = "loadingBgColor";
            if (map.get(z) != null) {
                appResponse.loadingBgColor = TextUtils.isEmpty((String) map.get(z)) ? false : map.get(z).toString();
            }
            z = "loadingImg";
            if (map.get(z) != null) {
                try {
                    Gson gson = new Gson();
                    LoadingImgBean loadingImgBean = (LoadingImgBean) gson.fromJson(gson.toJson(map.get(z)), LoadingImgBean.class);
                    if (loadingImgBean.imgPath != null) {
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(this.host);
                        stringBuilder3.append(loadingImgBean.imgPath);
                        obj = stringBuilder3.toString();
                    }
                    loadingImgBean.imgPath = obj;
                    appResponse.loadingImg = loadingImgBean;
                } catch (boolean z2) {
                    z2.printStackTrace();
                }
            }
        }
        onAppInfoResponse.onComplete(appResponse);
    }

    public void onDestroyView() {
        super.onDestroyView();
        if (!(getHandler() == null || this.showRunAble == null)) {
            getHandler().removeCallbacks(this.showRunAble);
            getContext().unregisterReceiver(this.receiver);
        }
        releaseViews();
    }

    protected void releaseViews() {
        RelativeLayout relativeLayout = this.liquidView;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
            this.liquidView = null;
        }
        ICover iCover = this.launchCoverView;
        if (iCover != null) {
            iCover.removeAllViews();
            this.launchCoverView = null;
        }
    }
}
