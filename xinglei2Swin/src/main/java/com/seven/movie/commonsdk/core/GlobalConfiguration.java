package com.seven.movie.commonsdk.core;

import android.app.Application;
import android.app.Application.ActivityLifecycleCallbacks;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks;
import com.alibaba.android.arouter.launcher.ARouter;
import com.jess.arms.base.delegate.AppLifecycles;
import com.jess.arms.di.module.GlobalConfigModule.Builder;
import com.jess.arms.http.log.RequestInterceptor$Level;
import com.jess.arms.integration.ConfigModule;
import com.seven.movie.commonsdk.utils.CrashUtils;
import com.yanzhenjie.permission.Permission;
import java.util.List;

public class GlobalConfiguration implements ConfigModule {
    public void applyOptions(Context context, Builder builder) {
        builder.printHttpLogLevel(RequestInterceptor$Level.NONE);
    }

    public void injectAppLifecycle(final Context context, List<AppLifecycles> list) {
        list.add(new AppLifecycles() {
            public void attachBaseContext(@NonNull Context context) {
            }

            public void onTerminate(@NonNull Application application) {
            }

            public void onCreate(@NonNull Application application) {
                ARouter.init(application);
                if (ContextCompat.checkSelfPermission(context, Permission.WRITE_EXTERNAL_STORAGE) == null) {
                    CrashUtils.init("/sdcard/h/");
                }
            }
        });
    }

    public void injectActivityLifecycle(Context context, List<ActivityLifecycleCallbacks> list) {
        list.add(new ActivityLifecycleCallbacksImpl());
    }

    public void injectFragmentLifecycle(@NonNull Context context, @NonNull List<FragmentLifecycleCallbacks> list) {
        list.add(new FragmentLifecycleCallbacksImpl());
    }
}
