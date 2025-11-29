package com.slzhibo.library.utils.immersionbar;

import android.app.Application;
import android.database.ContentObserver;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings.Global;
import android.provider.Settings.System;
import java.util.ArrayList;
import java.util.Iterator;

final class NavigationBarObserver extends ContentObserver {
    private Application mApplication;
    private Boolean mIsRegister;
    private ArrayList<OnNavigationBarListener> mListeners;

    private static class NavigationBarObserverInstance {
        private static final NavigationBarObserver INSTANCE = new NavigationBarObserver();

        private NavigationBarObserverInstance() {
        }
    }

    static NavigationBarObserver getInstance() {
        return NavigationBarObserverInstance.INSTANCE;
    }

    private NavigationBarObserver() {
        super(new Handler(Looper.getMainLooper()));
        this.mIsRegister = Boolean.valueOf(false);
    }

    void register(Application application) {
        this.mApplication = application;
        if (VERSION.SDK_INT >= 17) {
            application = this.mApplication;
            if (application != null && application.getContentResolver() != null && this.mIsRegister.booleanValue() == null) {
                application = null;
                if (OSUtils.isMIUI()) {
                    application = Global.getUriFor("force_fsg_nav_bar");
                } else if (OSUtils.isEMUI()) {
                    String str = "navigationbar_is_min";
                    if (OSUtils.isEMUI3_x() == null) {
                        if (VERSION.SDK_INT >= 21) {
                            application = Global.getUriFor(str);
                        }
                    }
                    application = System.getUriFor(str);
                }
                if (application != null) {
                    this.mApplication.getContentResolver().registerContentObserver(application, true, this);
                    this.mIsRegister = Boolean.valueOf(true);
                }
            }
        }
    }

    public void onChange(boolean z) {
        super.onChange(z);
        if (VERSION.SDK_INT >= true) {
            z = this.mApplication;
            if (z && z.getContentResolver()) {
                z = this.mListeners;
                if (z && !z.isEmpty()) {
                    if (OSUtils.isMIUI()) {
                        z = Global.getInt(this.mApplication.getContentResolver(), "force_fsg_nav_bar", 0);
                    } else if (OSUtils.isEMUI()) {
                        String str = "navigationbar_is_min";
                        if (!OSUtils.isEMUI3_x()) {
                            if (VERSION.SDK_INT >= true) {
                                z = Global.getInt(this.mApplication.getContentResolver(), str, 0);
                            }
                        }
                        z = System.getInt(this.mApplication.getContentResolver(), str, 0);
                    } else {
                        z = false;
                    }
                    Iterator it = this.mListeners.iterator();
                    while (it.hasNext()) {
                        OnNavigationBarListener onNavigationBarListener = (OnNavigationBarListener) it.next();
                        boolean z2 = true;
                        if (z) {
                            z2 = false;
                        }
                        onNavigationBarListener.onNavigationBarChange(z2);
                    }
                }
            }
        }
    }

    void addOnNavigationBarListener(OnNavigationBarListener onNavigationBarListener) {
        if (onNavigationBarListener != null) {
            if (this.mListeners == null) {
                this.mListeners = new ArrayList();
            }
            if (!this.mListeners.contains(onNavigationBarListener)) {
                this.mListeners.add(onNavigationBarListener);
            }
        }
    }

    void removeOnNavigationBarListener(OnNavigationBarListener onNavigationBarListener) {
        if (onNavigationBarListener != null) {
            ArrayList arrayList = this.mListeners;
            if (arrayList != null) {
                arrayList.remove(onNavigationBarListener);
            }
        }
    }
}
