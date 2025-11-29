package com.jess.arms.base.delegate;

import android.app.Application;
import android.app.Application.ActivityLifecycleCallbacks;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import androidx.annotation.NonNull;
import com.jess.arms.base.App;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.component.DaggerAppComponent;
import com.jess.arms.di.module.GlobalConfigModule;
import com.jess.arms.di.module.GlobalConfigModule.Builder;
import com.jess.arms.integration.ConfigModule;
import com.jess.arms.integration.ManifestParser;
import com.jess.arms.integration.cache.IntelligentCache;
import com.jess.arms.utils.Preconditions;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;

public class AppDelegate implements App, AppLifecycles {
    @Inject
    @Named("ActivityLifecycle")
    protected ActivityLifecycleCallbacks mActivityLifecycle;
    @Inject
    @Named("ActivityLifecycleForRxLifecycle")
    protected ActivityLifecycleCallbacks mActivityLifecycleForRxLifecycle;
    private List<ActivityLifecycleCallbacks> mActivityLifecycles = new ArrayList();
    private AppComponent mAppComponent;
    private List<AppLifecycles> mAppLifecycles = new ArrayList();
    private Application mApplication;
    private ComponentCallbacks2 mComponentCallback;
    private List<ConfigModule> mModules;

    private static class AppComponentCallbacks implements ComponentCallbacks2 {
        private AppComponent mAppComponent;
        private Application mApplication;

        public void onConfigurationChanged(Configuration configuration) {
        }

        public void onLowMemory() {
        }

        public void onTrimMemory(int i) {
        }

        AppComponentCallbacks(Application application, AppComponent appComponent) {
            this.mApplication = application;
            this.mAppComponent = appComponent;
        }
    }

    public AppDelegate(@NonNull Context context) {
        this.mModules = new ManifestParser(context).parse();
        for (ConfigModule configModule : this.mModules) {
            configModule.injectAppLifecycle(context, this.mAppLifecycles);
            configModule.injectActivityLifecycle(context, this.mActivityLifecycles);
        }
    }

    public void attachBaseContext(@NonNull Context context) {
        for (AppLifecycles attachBaseContext : this.mAppLifecycles) {
            attachBaseContext.attachBaseContext(context);
        }
    }

    public void onCreate(@NonNull Application application) {
        this.mApplication = application;
        this.mAppComponent = DaggerAppComponent.builder().application(this.mApplication).globalConfigModule(getGlobalConfigModule(this.mApplication, this.mModules)).build();
        this.mAppComponent.inject(this);
        this.mAppComponent.extras().put(IntelligentCache.getKeyOfKeep(ConfigModule.class.getName()), this.mModules);
        this.mModules = null;
        this.mApplication.registerActivityLifecycleCallbacks(this.mActivityLifecycle);
        this.mApplication.registerActivityLifecycleCallbacks(this.mActivityLifecycleForRxLifecycle);
        for (ActivityLifecycleCallbacks registerActivityLifecycleCallbacks : this.mActivityLifecycles) {
            this.mApplication.registerActivityLifecycleCallbacks(registerActivityLifecycleCallbacks);
        }
        this.mComponentCallback = new AppComponentCallbacks(this.mApplication, this.mAppComponent);
        this.mApplication.registerComponentCallbacks(this.mComponentCallback);
        for (AppLifecycles onCreate : this.mAppLifecycles) {
            onCreate.onCreate(this.mApplication);
        }
    }

    public void onTerminate(@NonNull Application application) {
        application = this.mActivityLifecycle;
        if (application != null) {
            this.mApplication.unregisterActivityLifecycleCallbacks(application);
        }
        application = this.mActivityLifecycleForRxLifecycle;
        if (application != null) {
            this.mApplication.unregisterActivityLifecycleCallbacks(application);
        }
        application = this.mComponentCallback;
        if (application != null) {
            this.mApplication.unregisterComponentCallbacks(application);
        }
        application = this.mActivityLifecycles;
        if (application != null && application.size() > null) {
            for (ActivityLifecycleCallbacks unregisterActivityLifecycleCallbacks : this.mActivityLifecycles) {
                this.mApplication.unregisterActivityLifecycleCallbacks(unregisterActivityLifecycleCallbacks);
            }
        }
        application = this.mAppLifecycles;
        if (application != null && application.size() > null) {
            for (AppLifecycles onTerminate : this.mAppLifecycles) {
                onTerminate.onTerminate(this.mApplication);
            }
        }
        this.mAppComponent = null;
        this.mActivityLifecycle = null;
        this.mActivityLifecycleForRxLifecycle = null;
        this.mActivityLifecycles = null;
        this.mComponentCallback = null;
        this.mAppLifecycles = null;
        this.mApplication = null;
    }

    private GlobalConfigModule getGlobalConfigModule(Context context, List<ConfigModule> list) {
        Builder builder = GlobalConfigModule.builder();
        for (ConfigModule applyOptions : list) {
            applyOptions.applyOptions(context, builder);
        }
        return builder.build();
    }

    @NonNull
    public AppComponent getAppComponent() {
        Class cls;
        AppComponent appComponent = this.mAppComponent;
        Object[] objArr = new Object[3];
        objArr[0] = AppComponent.class.getName();
        objArr[1] = AppDelegate.class.getName();
        Application application = this.mApplication;
        if (application == null) {
            cls = Application.class;
        } else {
            cls = application.getClass();
        }
        objArr[2] = cls.getName();
        Preconditions.checkNotNull(appComponent, "%s == null, first call %s#onCreate(Application) in %s#onCreate()", objArr);
        return this.mAppComponent;
    }
}
