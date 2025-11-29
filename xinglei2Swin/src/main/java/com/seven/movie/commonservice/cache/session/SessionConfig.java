package com.seven.movie.commonservice.cache.session;

import android.app.Application;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

public class SessionConfig {
    private String configName;
    private WeakReference<Application> mApplication;

    public String getConfigName() {
        return this.configName;
    }

    public void setConfigName(String str) {
        this.configName = str;
    }

    @Nullable
    public Application getApplication() {
        WeakReference weakReference = this.mApplication;
        if (weakReference == null) {
            return null;
        }
        return (Application) weakReference.get();
    }

    public void setApplication(Application application) {
        this.mApplication = new WeakReference(application);
    }
}
