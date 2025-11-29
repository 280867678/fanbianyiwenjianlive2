package com.niming.framework.base_app;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import java.util.List;

/* renamed from: com.niming.framework.base_app.e */
/* loaded from: classes2.dex */
public interface ConfigModule {
    void injectActivityLifecycle(Context context, List<Application.ActivityLifecycleCallbacks> list);

    void injectAppLifecycle(Context context, List<AppLifecycles> list);

    void injectFragmentLifecycle(Context context, List<FragmentManager.AbstractC0577b> list);
}
