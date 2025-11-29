package com.niming.framework.base_app;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ManifestParser.java */
/* renamed from: com.niming.framework.base_app.g */
/* loaded from: classes2.dex */
public final class C5146g {

    /* renamed from: a */
    private static final String f28746a = "ConfigModule";

    /* renamed from: b */
    private final Context f28747b;

    public C5146g(Context context) {
        this.f28747b = context;
    }

    /* renamed from: a */
    public List<ConfigModule> m12088a() {
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = this.f28747b.getPackageManager().getApplicationInfo(this.f28747b.getPackageName(), 128);
            if (applicationInfo.metaData != null) {
                for (String str : applicationInfo.metaData.keySet()) {
                    if (f28746a.equals(applicationInfo.metaData.get(str))) {
                        arrayList.add(m12087a(str));
                    }
                }
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("Unable to find metadata to parse ConfigModule", e);
        }
    }

    /* renamed from: a */
    private static ConfigModule m12087a(String str) {
        Object obj;
        Object obj2;
        try {
            try {
                Object newInstance = Class.forName(str).newInstance();
                if (newInstance instanceof ConfigModule) {
                    return (ConfigModule) newInstance;
                }
                throw new RuntimeException("Expected instanceof ConfigModule, but found: " + newInstance);
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Unable to instantiate ConfigModule implementation for " + obj2, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Unable to instantiate ConfigModule implementation for " + obj, e2);
            }
        } catch (ClassNotFoundException e3) {
            throw new IllegalArgumentException("Unable to find ConfigModule implementation", e3);
        }
    }
}
