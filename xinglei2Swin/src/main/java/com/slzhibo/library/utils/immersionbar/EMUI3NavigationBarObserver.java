package com.slzhibo.library.utils.immersionbar;

import android.app.Application;
import android.database.ContentObserver;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings.System;
import java.util.ArrayList;
import java.util.Iterator;

final class EMUI3NavigationBarObserver extends ContentObserver {
    private Application mApplication;
    private ArrayList<ImmersionCallback> mCallbacks;
    private Boolean mIsRegister;

    private static class NavigationBarObserverInstance {
        private static final EMUI3NavigationBarObserver INSTANCE = new EMUI3NavigationBarObserver();

        private NavigationBarObserverInstance() {
        }
    }

    static EMUI3NavigationBarObserver getInstance() {
        return NavigationBarObserverInstance.INSTANCE;
    }

    private EMUI3NavigationBarObserver() {
        super(new Handler(Looper.getMainLooper()));
        this.mIsRegister = Boolean.valueOf(false);
    }

    void register(Application application) {
        this.mApplication = application;
        if (VERSION.SDK_INT >= 17) {
            application = this.mApplication;
            if (application != null && application.getContentResolver() != null && this.mIsRegister.booleanValue() == null) {
                application = System.getUriFor("navigationbar_is_min");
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
                z = this.mCallbacks;
                if (z && !z.isEmpty()) {
                    z = System.getInt(this.mApplication.getContentResolver(), "navigationbar_is_min", 0);
                    Iterator it = this.mCallbacks.iterator();
                    while (it.hasNext()) {
                        ImmersionCallback immersionCallback = (ImmersionCallback) it.next();
                        boolean z2 = true;
                        if (z) {
                            z2 = false;
                        }
                        immersionCallback.onNavigationBarChange(z2);
                    }
                }
            }
        }
    }

    void addOnNavigationBarListener(ImmersionCallback immersionCallback) {
        if (immersionCallback != null) {
            if (this.mCallbacks == null) {
                this.mCallbacks = new ArrayList();
            }
            if (!this.mCallbacks.contains(immersionCallback)) {
                this.mCallbacks.add(immersionCallback);
            }
        }
    }

    void removeOnNavigationBarListener(ImmersionCallback immersionCallback) {
        if (immersionCallback != null) {
            ArrayList arrayList = this.mCallbacks;
            if (arrayList != null) {
                arrayList.remove(immersionCallback);
            }
        }
    }
}
