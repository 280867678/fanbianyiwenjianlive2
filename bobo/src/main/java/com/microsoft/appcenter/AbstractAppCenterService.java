package com.microsoft.appcenter;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import com.microsoft.appcenter.channel.Channel;
import com.microsoft.appcenter.ingestion.models.json.LogFactory;
import com.microsoft.appcenter.utils.AppCenterLog;
import com.microsoft.appcenter.utils.HandlerUtils;
import com.microsoft.appcenter.utils.async.AppCenterFuture;
import com.microsoft.appcenter.utils.async.DefaultAppCenterFuture;
import com.microsoft.appcenter.utils.storage.SharedPreferencesManager;
import java.util.Map;

public abstract class AbstractAppCenterService implements AppCenterService {
    private static final String PREFERENCE_KEY_SEPARATOR = "_";
    protected Channel mChannel;
    private AppCenterHandler mHandler;

    /* access modifiers changed from: protected */
    public Channel.GroupListener getChannelListener() {
        return null;
    }

    /* access modifiers changed from: protected */
    public abstract String getGroupName();

    @Override // com.microsoft.appcenter.AppCenterService
    public Map<String, LogFactory> getLogFactories() {
        return null;
    }

    /* access modifiers changed from: protected */
    public abstract String getLoggerTag();

    /* access modifiers changed from: protected */
    public int getTriggerCount() {
        return 50;
    }

    /* access modifiers changed from: protected */
    public int getTriggerInterval() {
        return 3000;
    }

    /* access modifiers changed from: protected */
    public int getTriggerMaxParallelRequests() {
        return 3;
    }

    @Override // com.microsoft.appcenter.AppCenterService
    public boolean isAppSecretRequired() {
        return true;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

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

    @Override // com.microsoft.appcenter.AppCenterService
    public void onConfigurationUpdated(String str, String str2) {
    }

    /* access modifiers changed from: protected */
    public synchronized AppCenterFuture<Boolean> isInstanceEnabledAsync() {
        final DefaultAppCenterFuture defaultAppCenterFuture;
        defaultAppCenterFuture = new DefaultAppCenterFuture();
        postAsyncGetter(new Runnable() {
            /* class com.microsoft.appcenter.AbstractAppCenterService.AnonymousClass1 */

            public void run() {
                defaultAppCenterFuture.complete(true);
            }
        }, defaultAppCenterFuture, false);
        return defaultAppCenterFuture;
    }

    /* access modifiers changed from: protected */
    public final synchronized AppCenterFuture<Void> setInstanceEnabledAsync(final boolean z) {
        final DefaultAppCenterFuture defaultAppCenterFuture;
        defaultAppCenterFuture = new DefaultAppCenterFuture();
        AnonymousClass2 r1 = new Runnable() {
            /* class com.microsoft.appcenter.AbstractAppCenterService.AnonymousClass2 */

            public void run() {
                AppCenterLog.error("AppCenter", "App Center SDK is disabled.");
                defaultAppCenterFuture.complete(null);
            }
        };
        AnonymousClass3 r2 = new Runnable() {
            /* class com.microsoft.appcenter.AbstractAppCenterService.AnonymousClass3 */

            public void run() {
                AbstractAppCenterService.this.setInstanceEnabled(z);
                defaultAppCenterFuture.complete(null);
            }
        };
        if (!post(r2, r1, r2)) {
            defaultAppCenterFuture.complete(null);
        }
        return defaultAppCenterFuture;
    }

    @Override // com.microsoft.appcenter.AppCenterService
    public synchronized boolean isInstanceEnabled() {
        return SharedPreferencesManager.getBoolean(getEnabledPreferenceKey(), true);
    }

    @Override // com.microsoft.appcenter.AppCenterService
    public synchronized void setInstanceEnabled(boolean z) {
        if (z == isInstanceEnabled()) {
            String loggerTag = getLoggerTag();
            Object[] objArr = new Object[2];
            objArr[0] = getServiceName();
            objArr[1] = z ? "enabled" : "disabled";
            AppCenterLog.info(loggerTag, String.format("%s service has already been %s.", objArr));
            return;
        }
        String groupName = getGroupName();
        if (!(this.mChannel == null || groupName == null)) {
            if (z) {
                this.mChannel.addGroup(groupName, getTriggerCount(), (long) getTriggerInterval(), getTriggerMaxParallelRequests(), null, getChannelListener());
            } else {
                this.mChannel.clear(groupName);
                this.mChannel.removeGroup(groupName);
            }
        }
        SharedPreferencesManager.putBoolean(getEnabledPreferenceKey(), z);
        String loggerTag2 = getLoggerTag();
        Object[] objArr2 = new Object[2];
        objArr2[0] = getServiceName();
        objArr2[1] = z ? "enabled" : "disabled";
        AppCenterLog.info(loggerTag2, String.format("%s service has been %s.", objArr2));
        if (this.mChannel != null) {
            applyEnabledState(z);
        }
    }

    /* access modifiers changed from: protected */
    public synchronized void applyEnabledState(boolean z) {
    }

    @Override // com.microsoft.appcenter.AppCenterService
    public final synchronized void onStarting(@NonNull AppCenterHandler appCenterHandler) {
        this.mHandler = appCenterHandler;
    }

    @Override // com.microsoft.appcenter.AppCenterService
    public synchronized void onStarted(@NonNull Context context, @NonNull Channel channel, String str, String str2, boolean z) {
        String groupName = getGroupName();
        boolean isInstanceEnabled = isInstanceEnabled();
        if (groupName != null) {
            channel.removeGroup(groupName);
            if (isInstanceEnabled) {
                channel.addGroup(groupName, getTriggerCount(), (long) getTriggerInterval(), getTriggerMaxParallelRequests(), null, getChannelListener());
            } else {
                channel.clear(groupName);
            }
        }
        this.mChannel = channel;
        applyEnabledState(isInstanceEnabled);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public String getEnabledPreferenceKey() {
        return "enabled_" + getServiceName();
    }

    /* access modifiers changed from: protected */
    public synchronized void post(Runnable runnable) {
        post(runnable, null, null);
    }

    /* access modifiers changed from: protected */
    public synchronized boolean post(final Runnable runnable, Runnable runnable2, final Runnable runnable3) {
        if (this.mHandler == null) {
            AppCenterLog.error("AppCenter", getServiceName() + " needs to be started before it can be used.");
            return false;
        }
        this.mHandler.post(new Runnable() {
            /* class com.microsoft.appcenter.AbstractAppCenterService.AnonymousClass4 */

            public void run() {
                if (AbstractAppCenterService.this.isInstanceEnabled()) {
                    runnable.run();
                    return;
                }
                Runnable runnable = runnable3;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                AppCenterLog.info("AppCenter", AbstractAppCenterService.this.getServiceName() + " service disabled, discarding calls.");
            }
        }, runnable2);
        return true;
    }

    /* access modifiers changed from: protected */
    public synchronized <T> void postAsyncGetter(final Runnable runnable, final DefaultAppCenterFuture<T> defaultAppCenterFuture, final T t) {
        AnonymousClass5 r0 = new Runnable() {
            /* class com.microsoft.appcenter.AbstractAppCenterService.AnonymousClass5 */

            public void run() {
                defaultAppCenterFuture.complete(t);
            }
        };
        if (!post(new Runnable() {
            /* class com.microsoft.appcenter.AbstractAppCenterService.AnonymousClass6 */

            public void run() {
                runnable.run();
            }
        }, r0, r0)) {
            r0.run();
        }
    }

    /* access modifiers changed from: protected */
    public synchronized void postOnUiThread(final Runnable runnable) {
        post(new Runnable() {
            /* class com.microsoft.appcenter.AbstractAppCenterService.AnonymousClass7 */

            public void run() {
                HandlerUtils.runOnUiThread(new Runnable() {
                    /* class com.microsoft.appcenter.AbstractAppCenterService.AnonymousClass7.AnonymousClass1 */

                    public void run() {
                        AbstractAppCenterService.this.runIfEnabled(runnable);
                    }
                });
            }
        }, new Runnable() {
            /* class com.microsoft.appcenter.AbstractAppCenterService.AnonymousClass8 */

            public void run() {
            }
        }, null);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private synchronized void runIfEnabled(Runnable runnable) {
        if (isInstanceEnabled()) {
            runnable.run();
        }
    }
}
