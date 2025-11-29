package com.umeng.commonsdk.service;

import android.content.Context;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.proguard.UMCommonContent;
import com.umeng.commonsdk.utils.UMUtils;
import tencent.p149e2.StandardGifDecoder;
import tencent.p583s1.outline;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class UMGlobalContext {
    private static final String TAG = "UMGlobalContext";
    private String mAppVersion;
    private String mAppkey;
    private Context mApplicationContext;
    private String mChannel;
    private int mDeviceType;
    private boolean mIsDebugMode;
    private boolean mIsMainProcess;
    private String mModules;
    private String mProcessName;
    private String mPushSecret;

    /* renamed from: com.umeng.commonsdk.service.UMGlobalContext$a */
    /* loaded from: classes.dex */
    public static class C0709a {

        /* renamed from: a */
        public Context f4475a;

        /* renamed from: b */
        public int f4476b;

        /* renamed from: c */
        public String f4477c;

        /* renamed from: d */
        public String f4478d;

        /* renamed from: e */
        public String f4479e;

        /* renamed from: f */
        public String f4480f;

        /* renamed from: g */
        public boolean f4481g;

        /* renamed from: h */
        public String f4482h;

        /* renamed from: i */
        public String f4483i;

        /* renamed from: j */
        public boolean f4484j;
    }

    /* renamed from: com.umeng.commonsdk.service.UMGlobalContext$b */
    /* loaded from: classes.dex */
    public static class C0710b {

        /* renamed from: a */
        private static final UMGlobalContext f4485a = new UMGlobalContext();

        private C0710b() {
        }
    }

    public static Context getAppContext(Context context) {
        if (context == null) {
            return C0710b.f4485a.mApplicationContext;
        }
        Context context2 = C0710b.f4485a.mApplicationContext;
        return context2 != null ? context2 : context.getApplicationContext();
    }

    public static UMGlobalContext getInstance() {
        return C0710b.f4485a;
    }

    public static UMGlobalContext newUMGlobalContext(C0709a aVar) {
        getInstance();
        C0710b.f4485a.mDeviceType = aVar.f4476b;
        C0710b.f4485a.mPushSecret = aVar.f4477c;
        C0710b.f4485a.mAppkey = aVar.f4478d;
        C0710b.f4485a.mChannel = aVar.f4479e;
        C0710b.f4485a.mModules = aVar.f4480f;
        C0710b.f4485a.mIsDebugMode = aVar.f4481g;
        C0710b.f4485a.mProcessName = aVar.f4482h;
        C0710b.f4485a.mAppVersion = aVar.f4483i;
        C0710b.f4485a.mIsMainProcess = aVar.f4484j;
        if (aVar.f4475a != null) {
            C0710b.f4485a.mApplicationContext = aVar.f4475a.getApplicationContext();
        }
        return C0710b.f4485a;
    }

    public Context getAppContextDirectly() {
        return this.mApplicationContext;
    }

    public String getAppVersion() {
        return this.mAppVersion;
    }

    public String getAppkey() {
        return this.mAppkey;
    }

    public String getChannel() {
        return this.mChannel;
    }

    public int getDeviceType() {
        return this.mDeviceType;
    }

    public String getProcessName(Context context) {
        if (context == null) {
            return C0710b.f4485a.mProcessName;
        }
        if (C0710b.f4485a.mApplicationContext != null) {
            return this.mProcessName;
        }
        return UMFrUtils.getCurrentProcessName(context);
    }

    public String getPushSecret() {
        return this.mPushSecret;
    }

    public boolean hasAnalyticsSdk() {
        return this.mModules.contains("a");
    }

    public boolean hasErrorSdk() {
        return this.mModules.contains(StandardGifDecoder.f8180u);
    }

    public boolean hasInternalModule() {
        return true;
    }

    public boolean hasOplusModule() {
        return this.mModules.contains("o");
    }

    public boolean hasPushSdk() {
        return this.mModules.contains(UMCommonContent.f4352ao);
    }

    public boolean hasShareSdk() {
        return this.mModules.contains(UMCommonContent.f4353ap);
    }

    public boolean hasVisualDebugSdk() {
        return this.mModules.contains("x");
    }

    public boolean hasVisualSdk() {
        return this.mModules.contains("v");
    }

    public boolean isDebugMode() {
        return this.mIsDebugMode;
    }

    public boolean isMainProcess(Context context) {
        if (context != null && C0710b.f4485a.mApplicationContext == null) {
            return UMUtils.isMainProgress(context.getApplicationContext());
        }
        return C0710b.f4485a.mIsMainProcess;
    }

    public String toString() {
        if (C0710b.f4485a.mApplicationContext == null) {
            return "uninitialized.";
        }
        StringBuilder sb = new StringBuilder("[");
        StringBuilder T = outline.m3646T("devType:");
        T.append(this.mDeviceType);
        T.append(",");
        sb.append(T.toString());
        sb.append("appkey:" + this.mAppkey + ",");
        sb.append("channel:" + this.mChannel + ",");
        sb.append("procName:" + this.mProcessName + "]");
        return sb.toString();
    }

    private UMGlobalContext() {
        this.mProcessName = IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN;
    }
}
