package com.jess.arms.integration;

import android.app.Application.ActivityLifecycleCallbacks;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks;
import com.jess.arms.base.delegate.AppLifecycles;
import com.jess.arms.di.module.GlobalConfigModule.Builder;
import java.util.List;

public interface ConfigModule {
    void applyOptions(@NonNull Context context, @NonNull Builder builder);

    void injectActivityLifecycle(@NonNull Context context, @NonNull List<ActivityLifecycleCallbacks> list);

    void injectAppLifecycle(@NonNull Context context, @NonNull List<AppLifecycles> list);

    void injectFragmentLifecycle(@NonNull Context context, @NonNull List<FragmentLifecycleCallbacks> list);
}
