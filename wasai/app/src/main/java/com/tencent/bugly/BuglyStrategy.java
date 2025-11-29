package com.tencent.bugly;

import com.tencent.bugly.crashreport.common.info.C3888a;
import java.util.Map;

/* compiled from: BUGLY */
/* loaded from: classes.dex */
public class BuglyStrategy {

    /* renamed from: c */
    private String f17974c;

    /* renamed from: d */
    private String f17975d;

    /* renamed from: e */
    private String f17976e;

    /* renamed from: f */
    private long f17977f;

    /* renamed from: g */
    private String f17978g;

    /* renamed from: h */
    private String f17979h;

    /* renamed from: i */
    private String f17980i;

    /* renamed from: t */
    private C3872a f17991t;

    /* renamed from: j */
    private boolean f17981j = true;

    /* renamed from: k */
    private boolean f17982k = true;

    /* renamed from: l */
    private boolean f17983l = false;

    /* renamed from: m */
    private boolean f17984m = true;

    /* renamed from: n */
    private Class<?> f17985n = null;

    /* renamed from: o */
    private boolean f17986o = true;

    /* renamed from: p */
    private boolean f17987p = true;

    /* renamed from: q */
    private boolean f17988q = true;

    /* renamed from: r */
    private boolean f17989r = true;

    /* renamed from: s */
    private boolean f17990s = false;

    /* renamed from: a */
    protected int f17972a = 31;

    /* renamed from: b */
    protected boolean f17973b = false;

    /* renamed from: u */
    private boolean f17992u = true;

    public synchronized BuglyStrategy setBuglyLogUpload(boolean z) {
        this.f17986o = z;
        return this;
    }

    public synchronized BuglyStrategy setRecordUserInfoOnceADay(boolean z) {
        this.f17990s = z;
        return this;
    }

    public synchronized BuglyStrategy setUploadProcess(boolean z) {
        this.f17988q = z;
        return this;
    }

    public synchronized boolean isUploadProcess() {
        return this.f17988q;
    }

    public synchronized boolean isBuglyLogUpload() {
        return this.f17986o;
    }

    public synchronized boolean recordUserInfoOnceADay() {
        return this.f17990s;
    }

    public boolean isReplaceOldChannel() {
        return this.f17987p;
    }

    public void setReplaceOldChannel(boolean z) {
        this.f17987p = z;
    }

    public synchronized String getAppVersion() {
        if (this.f17974c == null) {
            return C3888a.m6258b().f18108j;
        }
        return this.f17974c;
    }

    public synchronized BuglyStrategy setAppVersion(String str) {
        this.f17974c = str;
        return this;
    }

    public synchronized BuglyStrategy setUserInfoActivity(Class<?> cls) {
        this.f17985n = cls;
        return this;
    }

    public synchronized Class<?> getUserInfoActivity() {
        return this.f17985n;
    }

    public synchronized String getAppChannel() {
        if (this.f17975d == null) {
            return C3888a.m6258b().f18110l;
        }
        return this.f17975d;
    }

    public synchronized BuglyStrategy setAppChannel(String str) {
        this.f17975d = str;
        return this;
    }

    public synchronized String getAppPackageName() {
        if (this.f17976e == null) {
            return C3888a.m6258b().f18101c;
        }
        return this.f17976e;
    }

    public synchronized BuglyStrategy setAppPackageName(String str) {
        this.f17976e = str;
        return this;
    }

    public synchronized long getAppReportDelay() {
        return this.f17977f;
    }

    public synchronized BuglyStrategy setAppReportDelay(long j) {
        this.f17977f = j;
        return this;
    }

    public synchronized String getLibBuglySOFilePath() {
        return this.f17978g;
    }

    public synchronized BuglyStrategy setLibBuglySOFilePath(String str) {
        this.f17978g = str;
        return this;
    }

    public synchronized String getDeviceID() {
        return this.f17979h;
    }

    public synchronized BuglyStrategy setDeviceID(String str) {
        this.f17979h = str;
        return this;
    }

    public synchronized String getDeviceModel() {
        return this.f17980i;
    }

    public synchronized BuglyStrategy setDeviceModel(String str) {
        this.f17980i = str;
        return this;
    }

    public synchronized boolean isEnableNativeCrashMonitor() {
        return this.f17981j;
    }

    public synchronized BuglyStrategy setEnableNativeCrashMonitor(boolean z) {
        this.f17981j = z;
        return this;
    }

    public synchronized BuglyStrategy setEnableUserInfo(boolean z) {
        this.f17984m = z;
        return this;
    }

    public synchronized boolean isEnableUserInfo() {
        return this.f17984m;
    }

    public synchronized boolean isEnableCatchAnrTrace() {
        return this.f17983l;
    }

    public void setEnableCatchAnrTrace(boolean z) {
        this.f17983l = z;
    }

    public synchronized boolean isEnableANRCrashMonitor() {
        return this.f17982k;
    }

    public synchronized BuglyStrategy setEnableANRCrashMonitor(boolean z) {
        this.f17982k = z;
        return this;
    }

    public synchronized C3872a getCrashHandleCallback() {
        return this.f17991t;
    }

    public synchronized BuglyStrategy setCrashHandleCallback(C3872a aVar) {
        this.f17991t = aVar;
        return this;
    }

    public synchronized void setCallBackType(int i) {
        this.f17972a = i;
    }

    public synchronized int getCallBackType() {
        return this.f17972a;
    }

    public synchronized void setCloseErrorCallback(boolean z) {
        this.f17973b = z;
    }

    public synchronized boolean getCloseErrorCallback() {
        return this.f17973b;
    }

    public boolean isMerged() {
        return this.f17992u;
    }

    public void setMerged(boolean z) {
        this.f17992u = z;
    }

    public synchronized void setUploadSpotCrash(boolean z) {
        this.f17989r = z;
    }

    public synchronized boolean isUploadSpotCrash() {
        return this.f17989r;
    }

    /* compiled from: BUGLY */
    /* renamed from: com.tencent.bugly.BuglyStrategy$a */
    /* loaded from: classes.dex */
    public static class C3872a {
        public static final int CRASHTYPE_ANR = 4;
        public static final int CRASHTYPE_BLOCK = 7;
        public static final int CRASHTYPE_COCOS2DX_JS = 5;
        public static final int CRASHTYPE_COCOS2DX_LUA = 6;
        public static final int CRASHTYPE_JAVA_CATCH = 1;
        public static final int CRASHTYPE_JAVA_CRASH = 0;
        public static final int CRASHTYPE_NATIVE = 2;
        public static final int CRASHTYPE_U3D = 3;
        public static final int MAX_USERDATA_KEY_LENGTH = 100;
        public static final int MAX_USERDATA_VALUE_LENGTH = 100000;

        public synchronized Map<String, String> onCrashHandleStart(int i, String str, String str2, String str3) {
            return null;
        }

        public synchronized byte[] onCrashHandleStart2GetExtraDatas(int i, String str, String str2, String str3) {
            return null;
        }
    }
}
