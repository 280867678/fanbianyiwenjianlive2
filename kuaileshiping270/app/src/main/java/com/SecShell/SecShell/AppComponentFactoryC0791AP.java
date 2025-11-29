package com.SecShell.SecShell;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AppComponentFactory;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;

@TargetApi(28)
/* renamed from: com.SecShell.SecShell.AP */
/* loaded from: classes2.dex */
public final class AppComponentFactoryC0791AP extends AppComponentFactory {

    /* renamed from: a */
    private AppComponentFactory f78a = null;

    /* renamed from: a */
    private synchronized AppComponentFactory m1075a(ClassLoader classLoader) {
        AppComponentFactory appComponentFactory;
        try {
            int[] iArr = new int[0];
            synchronized (this) {
                if (this.f78a == null && !TextUtils.isEmpty(C0794H.ACFNAME)) {
                    try {
                        this.f78a = (AppComponentFactory) classLoader.loadClass(C0794H.ACFNAME).newInstance();
                    } catch (Exception unused) {
                    }
                }
                appComponentFactory = this.f78a;
            }
            return appComponentFactory;
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    /* renamed from: a */
    public synchronized void m1076a(AppComponentFactory appComponentFactory) {
        try {
            int[] iArr = new int[0];
            synchronized (this) {
                this.f78a = appComponentFactory;
            }
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    @Override // android.app.AppComponentFactory
    public Activity instantiateActivity(ClassLoader classLoader, String str, Intent intent) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
        try {
            int[] iArr = new int[0];
            if (Boolean.parseBoolean(ApplicationC0792AW.f82d)) {
                AppComponentFactory a = m1075a(classLoader);
                m1076a(a);
                if (a != null) {
                    return a.instantiateActivity(classLoader, str, intent);
                }
            }
            return super.instantiateActivity(classLoader, str, intent);
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    @Override // android.app.AppComponentFactory
    public Application instantiateApplication(ClassLoader classLoader, String str) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
        try {
            int[] iArr = new int[0];
            if (Boolean.parseBoolean(ApplicationC0792AW.f82d)) {
                AppComponentFactory a = m1075a(classLoader);
                m1076a(a);
                if (a != null) {
                    return a.instantiateApplication(classLoader, str);
                }
            }
            return super.instantiateApplication(classLoader, str);
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    @Override // android.app.AppComponentFactory
    @TargetApi(29)
    public ClassLoader instantiateClassLoader(ClassLoader classLoader, ApplicationInfo applicationInfo) {
        try {
            int[] iArr = new int[0];
            if (Boolean.parseBoolean(ApplicationC0792AW.f82d)) {
                AppComponentFactory a = m1075a(classLoader);
                m1076a(a);
                if (a != null) {
                    return a.instantiateClassLoader(classLoader, applicationInfo);
                }
            }
            return super.instantiateClassLoader(classLoader, applicationInfo);
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    @Override // android.app.AppComponentFactory
    public ContentProvider instantiateProvider(ClassLoader classLoader, String str) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
        try {
            int[] iArr = new int[0];
            if (Boolean.parseBoolean(ApplicationC0792AW.f82d)) {
                AppComponentFactory a = m1075a(classLoader);
                m1076a(a);
                if (a != null) {
                    return a.instantiateProvider(classLoader, str);
                }
            }
            return super.instantiateProvider(classLoader, str);
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    @Override // android.app.AppComponentFactory
    public BroadcastReceiver instantiateReceiver(ClassLoader classLoader, String str, Intent intent) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
        try {
            int[] iArr = new int[0];
            if (Boolean.parseBoolean(ApplicationC0792AW.f82d)) {
                AppComponentFactory a = m1075a(classLoader);
                m1076a(a);
                if (a != null) {
                    return a.instantiateReceiver(classLoader, str, intent);
                }
            }
            return super.instantiateReceiver(classLoader, str, intent);
        } catch (Exception ex1) {
            throw ex1;
        }
    }

    @Override // android.app.AppComponentFactory
    public Service instantiateService(ClassLoader classLoader, String str, Intent intent) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
        try {
            int[] iArr = new int[0];
            if (Boolean.parseBoolean(ApplicationC0792AW.f82d)) {
                AppComponentFactory a = m1075a(classLoader);
                m1076a(a);
                if (a != null) {
                    return a.instantiateService(classLoader, str, intent);
                }
            }
            return super.instantiateService(classLoader, str, intent);
        } catch (Exception ex1) {
            throw ex1;
        }
    }
}
