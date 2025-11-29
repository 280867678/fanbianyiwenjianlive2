package com.eg.android.AlipayGphone.a17a0c4424e01;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.support.annotation.RequiresApi;
import android.support.multidex.MultiDex;
import android.util.Log;
import com.BV.LinearGradient.LinearGradientPackage;
import com.RNFetchBlob.RNFetchBlobPackage;
import com.airbnb.android.react.lottie.LottiePackage;
import com.api.ipfslib.IpfsApi;
import com.api.ipfslib.RNIpfsManagerPackage;
import com.avbobo.qrcode.RNBoboQrcodeManagerPackage;
import com.azendoo.reactnativesnackbar.SnackbarPackage;
import com.bobo.aes.RNBoboAesPackage;
import com.bolan9999.SpringScrollViewPackage;
import com.brentvatne.react.ReactVideoPackage;
import com.burnweb.rnsendintent.RNSendIntentPackage;
import com.chirag.RNMail.RNMail;
import com.cmcewen.blurview.BlurViewPackage;
import com.corbt.keepawake.KCKeepAwakePackage;
import com.dylanvann.fastimage.FastImageViewPackage;
import com.eg.android.AlipayGphone.a17a0c4424e01.androidApi.AndroidApiPackage;
import com.eg.android.AlipayGphone.a17a0c4424e01.apkInstall.ApkInstallPackage;
import com.eg.android.AlipayGphone.a17a0c4424e01.cache.CacheClearPackage;
import com.eg.android.AlipayGphone.a17a0c4424e01.cacheDownload.CacheDownloadPackage;
import com.eg.android.AlipayGphone.a17a0c4424e01.jinchanpay.JinChanPayPackage;
import com.eg.android.AlipayGphone.a17a0c4424e01.littleApp.LittleAppPackage;
import com.eg.android.AlipayGphone.a17a0c4424e01.live.RNLiveManagerPackage;
import com.eg.android.AlipayGphone.a17a0c4424e01.signParam.SignParamPackage;
import com.facebook.react.ReactApplication;
import com.facebook.react.ReactNativeHost;
import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.Callback;
import com.facebook.react.shell.MainReactPackage;
import com.facebook.soloader.SoLoader;
import com.futurepress.staticserver.FPStaticServerPackage;
import com.github.wumke.RNExitApp.RNExitAppPackage;
import com.horcrux.svg.SvgPackage;
import com.idehub.GoogleAnalyticsBridge.GoogleAnalyticsBridgePackage;
import com.imagepicker.ImagePickerPackage;
import com.learnium.RNDeviceInfo.RNDeviceInfo;
import com.lugg.ReactNativeConfig.ReactNativeConfigPackage;
import com.masteratul.exceptionhandler.ReactNativeExceptionHandlerPackage;
import com.microsoft.appcenter.reactnative.analytics.AppCenterReactNativeAnalyticsPackage;
import com.microsoft.appcenter.reactnative.appcenter.AppCenterReactNativePackage;
import com.microsoft.appcenter.reactnative.crashes.AppCenterReactNativeCrashesPackage;
import com.microsoft.codepush.react.CodePush;
import com.mkuczera.RNReactNativeHapticFeedbackPackage;
import com.navigationhybrid.NavigationHybridPackage;
import com.navigationhybrid.ReactBridgeManager;
import com.oblador.shimmer.RNShimmerPackage;
import com.oblador.vectoricons.VectorIconsPackage;
import com.reactnativecommunity.asyncstorage.AsyncStoragePackage;
import com.reactnativecommunity.netinfo.NetInfoPackage;
import com.reactnativecommunity.slider.ReactSliderPackage;
import com.remobile.toast.RCTToastPackage;
import com.rn.tools.RNToolManagerPackage;
import com.rnfs.RNFSPackage;
import com.slzhibo.library.SLLiveSDK;
import com.swmansion.gesturehandler.react.RNGestureHandlerPackage;
import com.swmansion.reanimated.ReanimatedPackage;
import com.taihua.hud.HUDReactPackage;
import fr.greweb.reactnativeviewshot.RNViewShotPackage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import me.listenzz.modal.TranslucentModalReactPackage;
import org.wonday.orientation.OrientationPackage;

public class MainApplication extends Application implements ReactApplication {
    private static MainApplication application;
    private static Callback callback;
    private Activity currentActivity;
    private CustomActivityLifecycleCallbacks mLisfecycleCallback;
    private final ReactNativeHost mReactNativeHost = new ReactNativeHost(this) {
        /* class com.eg.android.AlipayGphone.a17a0c4424e01.MainApplication.AnonymousClass1 */

        /* access modifiers changed from: protected */
        @Override // com.facebook.react.ReactNativeHost
        public String getJSMainModuleName() {
            return "index";
        }

        @Override // com.facebook.react.ReactNativeHost
        public boolean getUseDeveloperSupport() {
            return false;
        }

        /* access modifiers changed from: protected */
        @Override // com.facebook.react.ReactNativeHost
        public String getJSBundleFile() {
            return CodePush.getJSBundleFile();
        }

        /* access modifiers changed from: protected */
        @Override // com.facebook.react.ReactNativeHost
        public List<ReactPackage> getPackages() {
            MainApplication mainApplication = MainApplication.this;
            MainApplication mainApplication2 = MainApplication.this;
            return Arrays.asList(new MainReactPackage(), new SvgPackage(), new ReactSliderPackage(), new ImagePickerPackage(), new NetInfoPackage(), new AsyncStoragePackage(), new RNBoboAesPackage(), new LinearGradientPackage(), new RNReactNativeHapticFeedbackPackage(), new SpringScrollViewPackage(), new RNShimmerPackage(), new RNBoboQrcodeManagerPackage(), new OrientationPackage(), new HUDReactPackage(), new RNViewShotPackage(), new TranslucentModalReactPackage(), new NavigationHybridPackage(), new ReanimatedPackage(), new ReactVideoPackage(), new AppCenterReactNativeCrashesPackage(mainApplication, mainApplication.getResources().getString(R.string.appCenterCrashes_whenToSendCrashes)), new AppCenterReactNativeAnalyticsPackage(mainApplication2, mainApplication2.getResources().getString(R.string.appCenterAnalytics_whenToEnableAnalytics)), new AppCenterReactNativePackage(MainApplication.this), new RNMail(), new KCKeepAwakePackage(), new CodePush(BuildConfig.CODEPUSH_KEY, MainApplication.this.getApplicationContext(), false), new GoogleAnalyticsBridgePackage(), new SnackbarPackage(), new RNFetchBlobPackage(), new ReactNativeConfigPackage(), new RNSendIntentPackage(), new FPStaticServerPackage(), new RNExitAppPackage(), new RNFSPackage(), new ReactNativeExceptionHandlerPackage(), new RNGestureHandlerPackage(), new RNDeviceInfo(), new VectorIconsPackage(), new FastImageViewPackage(), new LottiePackage(), new BlurViewPackage(), new RCTToastPackage(), new AndroidApiPackage(), new CacheDownloadPackage(), new SignParamPackage(), new CacheClearPackage(), new LittleAppPackage(MainApplication.this), new ApkInstallPackage(), new JinChanPayPackage(), new RNLiveManagerPackage(), new RNIpfsManagerPackage(), new RNToolManagerPackage());
        }
    };
    private int mainTaskId;
    private Class topActivityClass;

    public static MainApplication getInstance() {
        MainApplication mainApplication = application;
        if (mainApplication != null) {
            return mainApplication;
        }
        return null;
    }

    private void clearTask(Activity activity) {
        if (!SplashActivity.class.getName().equals(activity.getClass().getName()) && !MainActivity.class.getName().equals(activity.getClass().getName())) {
            clearTask(-1);
        }
    }

    @RequiresApi(api = 21)
    public void clearTask(int i) {
        ActivityManager activityManager;
        if (Build.VERSION.SDK_INT <= 23) {
            activityManager = (ActivityManager) getSystemService("activity");
        } else {
            activityManager = (ActivityManager) getSystemService(ActivityManager.class);
        }
        List<ActivityManager.AppTask> appTasks = activityManager.getAppTasks();
        new ArrayList();
        for (ActivityManager.AppTask appTask : appTasks) {
            ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
            if (i > -1) {
                if (appTask.getTaskInfo().affiliatedTaskId == i) {
                    appTask.setExcludeFromRecents(true);
                    appTask.finishAndRemoveTask();
                }
            } else if (Build.VERSION.SDK_INT >= 23) {
                int i2 = taskInfo.numActivities;
                if (taskInfo.topActivity != null) {
                    Log.e("Pony", "clearTaskTopClass>>" + taskInfo.topActivity.getClassName());
                }
                if (i2 <= 0) {
                    appTask.setExcludeFromRecents(true);
                    appTask.finishAndRemoveTask();
                }
            }
        }
    }

    @Override // com.facebook.react.ReactApplication
    public ReactNativeHost getReactNativeHost() {
        return this.mReactNativeHost;
    }

    public void onCreate() {
        super.onCreate();
        application = this;
        registerApplicationCallback();
        SoLoader.init((Context) this, false);
        ReactBridgeManager.get().install(getReactNativeHost());
        SLLiveSDK.getSingleton().setApplication(this);
    }

    /* access modifiers changed from: protected */
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        MultiDex.install(this);
    }

    public static Callback getCallback() {
        return callback;
    }

    public static void setCallback(Callback callback2) {
        callback = callback2;
    }

    public Class getTopActivityClass() {
        return this.topActivityClass;
    }

    public Activity getCurrentActivity() {
        return this.currentActivity;
    }

    private void registerApplicationCallback() {
        this.mLisfecycleCallback = new CustomActivityLifecycleCallbacks();
        registerActivityLifecycleCallbacks(this.mLisfecycleCallback);
    }

    public void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        super.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    /* access modifiers changed from: private */
    public class CustomActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
        private ArrayList<String> tempActivityList;

        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        public void onActivityStarted(Activity activity) {
        }

        public void onActivityStopped(Activity activity) {
        }

        private CustomActivityLifecycleCallbacks() {
            this.tempActivityList = new ArrayList<>();
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
            Log.e("Pony", "onActivityCreated>>activityName>>" + activity.getClass().getName());
            if (SplashActivity.class.getName().equals(activity.getClass().getName()) || MainActivity.class.getName().equals(activity.getClass().getName())) {
                MainApplication.this.mainTaskId = activity.getTaskId();
            }
            if (!this.tempActivityList.contains(activity.getClass().getName()) && !SplashActivity.class.getName().equals(activity.getClass().getName()) && !MainActivity.class.getName().equals(activity.getClass().getName())) {
                this.tempActivityList.add(activity.getClass().getName());
            }
        }

        public void onActivityResumed(Activity activity) {
            MainApplication.this.currentActivity = activity;
        }

        public void onActivityPaused(Activity activity) {
            if (!SplashActivity.class.getName().equals(activity.getClass().getName()) && !MainActivity.class.getName().equals(activity.getClass().getName())) {
                MainApplication.this.topActivityClass = activity.getClass();
            }
        }

        public void onActivityDestroyed(Activity activity) {
            Log.e("Pony", "onActivityDestroyed>>activityName>>" + activity.getClass().getName());
            if (MainApplication.this.topActivityClass != null && MainApplication.this.topActivityClass.getName().equals(activity.getClass().getName())) {
                MainApplication.this.topActivityClass = null;
            }
            if (this.tempActivityList.contains(activity.getClass().getName())) {
                this.tempActivityList.remove(activity.getClass().getName());
            }
            if (Build.VERSION.SDK_INT > 23) {
                MainApplication.this.clearTask(-1);
            } else if (this.tempActivityList.size() == 0 && MainApplication.this.mainTaskId > 0 && MainApplication.this.mainTaskId != activity.getTaskId()) {
                MainApplication.this.clearTask(activity.getTaskId());
            }
            if (SplashActivity.class.getName().equals(activity.getClass().getName()) || MainActivity.class.getName().equals(activity.getClass().getName())) {
                MainApplication.this.mainTaskId = 0;
                IpfsApi.getSingleton().release();
                Process.killProcess(Process.myPid());
            }
        }
    }
}
