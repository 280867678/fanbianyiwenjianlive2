package com.one.tomato.mvp.base;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.one.tomato.thirdpart.domain.DomainRequest;
import com.one.tomato.thirdpart.tomatolive.TomatoLiveSDKUtils;
import com.one.tomato.thirdpart.webapp.WebAppUtil;
import com.one.tomato.utils.CrashHandler;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.LanguageSwithUtils;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.PreferencesUtil;
import com.one.tomato.utils.foreground.ForegroundCallbacks;
import com.pm.liquidlink.LiquidLink;
import com.security.sdk.open.Security;
import java.util.Locale;
import org.litepal.LitePal;
import org.xutils.C5236x;

public class BaseApplication extends Application {
    public static Gson gson;
    public static BaseApplication instance;
    private static int isMyMessageHave;
    private String apkChannelId;
    private String apkSortId;
    private Application.ActivityLifecycleCallbacks callbacks = new Application.ActivityLifecycleCallbacks(this) {
        /* class com.one.tomato.mvp.base.BaseApplication.C23951 */

        public void onActivityDestroyed(Activity activity) {
        }

        public void onActivityPaused(Activity activity) {
        }

        public void onActivityResumed(Activity activity) {
        }

        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        public void onActivityStarted(Activity activity) {
        }

        public void onActivityStopped(Activity activity) {
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
            String string = PreferencesUtil.getInstance().getString("language_lan");
            String string2 = PreferencesUtil.getInstance().getString("language_country");
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && !LanguageSwithUtils.INSTANCE.isSameWithSetting(activity)) {
                LanguageSwithUtils.INSTANCE.changeAppLanguage(activity, new Locale(string, string2), false);
            }
        }
    };
    private String channelId;
    private String channelSubId;

    public void onCreate() {
        super.onCreate();
        instance = (BaseApplication) getApplicationContext();
        registerActivityLifecycleCallbacks(this.callbacks);
        init();
    }

    private void init() {
        gson = new Gson();
        LogUtil.init(false);
        C5236x.Ext.setDebug(false);
        CrashHandler.getInstance().init(instance);
        DomainRequest.getInstance();
        LitePal.initialize(instance);
        C5236x.Ext.init(instance);
        initAppChannel();
        ForegroundCallbacks.init(this);
        TomatoLiveSDKUtils.getSingleton().initSDK(instance);
        Security.init(instance);
        if (TextUtils.isEmpty(PreferencesUtil.getInstance().getString("language_country"))) {
            PreferencesUtil.getInstance().putString("language_country", "TW");
            PreferencesUtil.getInstance().putString("language_lan", "zh");
        }
        if (isMainProcess() && isLiquidLink()) {
            LiquidLink.init(this);
        }
        WebAppUtil.init(this);
    }

    public static BaseApplication getApplication() {
        return instance;
    }

    public static Gson getGson() {
        return gson;
    }

    public static int isMyMessageHave() {
        return isMyMessageHave;
    }

    public static void setIsMyMessageHave(int i) {
        isMyMessageHave = i;
    }

    public boolean isMainProcess() {
        int myPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == myPid) {
                return getApplicationInfo().packageName.equals(runningAppProcessInfo.processName);
            }
        }
        return false;
    }

    private void initAppChannel() {
        try {
            String[] split = getPackageManager().getApplicationInfo(getPackageName(), 128).metaData.getString("CHANNEL_KEY").split("_");
            this.channelId = split[0];
            this.apkSortId = split[1];
            this.apkChannelId = this.channelId;
            LogUtil.m2060i("启动的时候读取渠道，channelId ：" + this.channelId + "，apkSortId：" + this.apkSortId);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
    }

    public String getApkChannelId() {
        if (TextUtils.isEmpty(this.apkChannelId)) {
            initAppChannel();
        }
        return this.apkChannelId;
    }

    public String getChannelId() {
        if (TextUtils.isEmpty(this.channelId)) {
            this.channelId = DBUtil.getInitAppInfo().getChannelId();
        }
        if (TextUtils.isEmpty(this.channelId)) {
            initAppChannel();
        }
        return this.channelId;
    }

    public String getChannelSubId() {
        return this.channelSubId;
    }

    public void setChannelInfo(String str, String str2) {
        this.channelId = str;
        this.channelSubId = str2;
        LogUtil.m2060i("BaseApplication重新设置渠道信息，channelId ：" + str + "，channelSubId：" + str2);
    }

    public String getApkSortId() {
        if (TextUtils.isEmpty(this.apkSortId)) {
            initAppChannel();
        }
        return this.apkSortId;
    }

    public boolean isLiquidLink() {
        return "A013".equals(getApkSortId()) || "A016".equals(getApkSortId()) || "A017".equals(getApkSortId()) || "A018".equals(getApkSortId());
    }

    /* access modifiers changed from: protected */
    public void attachBaseContext(Context context) {
        super.attachBaseContext(LanguageSwithUtils.INSTANCE.attachBaseContext(context));
    }
}
