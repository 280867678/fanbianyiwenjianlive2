package com.umeng.commonsdk.service;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* loaded from: classes.dex */
public class UMGlobalContext {
    private static final String TAG = "UMGlobalContext";
    private String mAppVersion;
    private String mAppkey;
    private Context mApplicationContext;
    private String mChannel;
    private String mProcessName;

    /* renamed from: com.umeng.commonsdk.service.UMGlobalContext$a */
    /* loaded from: classes.dex */
    public static class C6705a {

        /* renamed from: a */
        private static final UMGlobalContext f27920a = new UMGlobalContext();

        private C6705a() {
        }
    }

    private UMGlobalContext() {
        this.mProcessName = "";
    }

    public static Context getAppContext() {
        return C6705a.f27920a.mApplicationContext;
    }

    public static Context getAppContext(Context context) {
        if (C6705a.f27920a.mApplicationContext == null && context != null) {
            C6705a.f27920a.mApplicationContext = context.getApplicationContext();
        }
        return C6705a.f27920a.mApplicationContext;
    }

    public static UMGlobalContext getInstance(Context context) {
        if (C6705a.f27920a.mApplicationContext == null && context != null) {
            C6705a.f27920a.mApplicationContext = context;
        }
        return C6705a.f27920a;
    }

    public String getAppVersion() {
        if (TextUtils.isEmpty(this.mAppVersion)) {
            this.mAppVersion = UMUtils.getAppVersionName(this.mApplicationContext);
        }
        return this.mAppVersion;
    }

    public String getAppkey() {
        if (TextUtils.isEmpty(this.mAppkey)) {
            this.mAppkey = UMConfigure.sAppkey;
        }
        return this.mAppkey;
    }

    public String getChannel() {
        if (TextUtils.isEmpty(this.mChannel)) {
            this.mChannel = UMConfigure.sChannel;
        }
        return this.mChannel;
    }

    public String getProcessName(Context context) {
        String currentProcessName;
        if (TextUtils.isEmpty(this.mProcessName)) {
            if (context != null) {
                Context context2 = C6705a.f27920a.mApplicationContext;
                if (context2 != null) {
                    currentProcessName = UMFrUtils.getCurrentProcessName(context2);
                    this.mProcessName = currentProcessName;
                }
            } else {
                context = C6705a.f27920a.mApplicationContext;
            }
            currentProcessName = UMFrUtils.getCurrentProcessName(context);
            this.mProcessName = currentProcessName;
        }
        return this.mProcessName;
    }

    public boolean isMainProcess(Context context) {
        return UMUtils.isMainProgress(context);
    }

    public String toString() {
        if (C6705a.f27920a.mApplicationContext != null) {
            StringBuilder sb = new StringBuilder("[");
            sb.append("appkey:" + this.mAppkey + ",");
            sb.append("channel:" + this.mChannel + ",");
            sb.append("procName:" + this.mProcessName + "]");
            return sb.toString();
        }
        return "uninitialized.";
    }
}
