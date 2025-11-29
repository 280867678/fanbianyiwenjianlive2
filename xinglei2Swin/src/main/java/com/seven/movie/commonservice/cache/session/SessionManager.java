package com.seven.movie.commonservice.cache.session;

import android.app.Application;
import androidx.annotation.NonNull;
import com.seven.movie.commonservice.cache.MMKVSessionManager;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.ISessionNotice;
import com.seven.movie.commonservice.cache.entity.ISessionSysConfig;
import com.seven.movie.commonservice.cache.entity.ISessionToken;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public abstract class SessionManager implements ISessionUser, ISessionToken, ISessionSysConfig, ISessionBrand, ISessionNotice {
    protected static WeakReference<SessionManager> managerWeakReference;
    protected static SessionConfig sConfig;
    private boolean isSystemStartup = false;
    protected final List<SessionStateChangedListener> mSessionStateChangedListeners = new ArrayList();

    public static class Builder {
        private final SessionConfig mConfig = new SessionConfig();

        public Builder name(String str) {
            this.mConfig.setConfigName(str);
            return this;
        }

        public Builder withContext(Application application) {
            this.mConfig.setApplication(application);
            return this;
        }

        public SessionConfig build() {
            return this.mConfig;
        }
    }

    public void clear() {
    }

    public static SessionManager getDefault() {
        if (sConfig != null) {
            WeakReference weakReference = managerWeakReference;
            if (weakReference == null || weakReference.get() == null) {
                synchronized (SessionManager.class) {
                    if (managerWeakReference == null || managerWeakReference.get() == null) {
                        managerWeakReference = new WeakReference(new MMKVSessionManager(sConfig));
                    }
                }
            }
            return (SessionManager) managerWeakReference.get();
        }
        throw new NullPointerException("请初始化Session配置");
    }

    protected SessionManager() {
    }

    public static void init(SessionConfig sessionConfig) {
        if (sConfig != null) {
            sConfig = null;
            System.gc();
        }
        sConfig = sessionConfig;
    }

    public void addSessionStateChangedListener(@NonNull SessionStateChangedListener sessionStateChangedListener) {
        this.mSessionStateChangedListeners.add(sessionStateChangedListener);
    }

    public void removeSessionStateChangedListener(@NonNull SessionStateChangedListener sessionStateChangedListener) {
        this.mSessionStateChangedListeners.remove(sessionStateChangedListener);
    }

    protected void notifyUserInfoChanged() {
        for (SessionStateChangedListener onUserInfoChanged : this.mSessionStateChangedListeners) {
            onUserInfoChanged.onUserInfoChanged(this);
        }
    }

    protected void notifyTokenChanged() {
        for (SessionStateChangedListener onTokenInfoChanged : this.mSessionStateChangedListeners) {
            onTokenInfoChanged.onTokenInfoChanged(this);
        }
    }

    public boolean isSystemStartup() {
        return this.isSystemStartup;
    }

    public void systemStartupFinish() {
        this.isSystemStartup = true;
    }
}
