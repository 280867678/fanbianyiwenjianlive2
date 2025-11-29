package com.tencent.bugly;

import com.tencent.bugly.crashreport.common.info.C12213a;
import java.util.Map;

/* loaded from: classes5.dex */
public class BuglyStrategy {

    /* renamed from: c */
    private String f41300c;

    /* renamed from: d */
    private String f41301d;

    /* renamed from: e */
    private String f41302e;

    /* renamed from: f */
    private long f41303f;

    /* renamed from: g */
    private String f41304g;

    /* renamed from: h */
    private String f41305h;

    /* renamed from: q */
    private C12196a f41314q;

    /* renamed from: i */
    private boolean f41306i = true;

    /* renamed from: j */
    private boolean f41307j = true;

    /* renamed from: k */
    private boolean f41308k = true;

    /* renamed from: l */
    private Class<?> f41309l = null;

    /* renamed from: m */
    private boolean f41310m = true;

    /* renamed from: n */
    private boolean f41311n = true;

    /* renamed from: o */
    private boolean f41312o = true;

    /* renamed from: p */
    private boolean f41313p = false;

    /* renamed from: a */
    protected int f41298a = 31;

    /* renamed from: b */
    protected boolean f41299b = false;

    public synchronized BuglyStrategy setBuglyLogUpload(boolean z) {
        this.f41310m = z;
        return this;
    }

    public synchronized BuglyStrategy setRecordUserInfoOnceADay(boolean z) {
        this.f41313p = z;
        return this;
    }

    public synchronized BuglyStrategy setUploadProcess(boolean z) {
        this.f41312o = z;
        return this;
    }

    public synchronized boolean isUploadProcess() {
        return this.f41312o;
    }

    public synchronized boolean isBuglyLogUpload() {
        return this.f41310m;
    }

    public synchronized boolean recordUserInfoOnceADay() {
        return this.f41313p;
    }

    public boolean isReplaceOldChannel() {
        return this.f41311n;
    }

    public void setReplaceOldChannel(boolean z) {
        this.f41311n = z;
    }

    public synchronized String getAppVersion() {
        if (this.f41300c == null) {
            return C12213a.m30989b().f41444k;
        }
        return this.f41300c;
    }

    public synchronized BuglyStrategy setAppVersion(String str) {
        this.f41300c = str;
        return this;
    }

    public synchronized BuglyStrategy setUserInfoActivity(Class<?> cls) {
        this.f41309l = cls;
        return this;
    }

    public synchronized Class<?> getUserInfoActivity() {
        return this.f41309l;
    }

    public synchronized String getAppChannel() {
        if (this.f41301d == null) {
            return C12213a.m30989b().f41446m;
        }
        return this.f41301d;
    }

    public synchronized BuglyStrategy setAppChannel(String str) {
        this.f41301d = str;
        return this;
    }

    public synchronized String getAppPackageName() {
        if (this.f41302e == null) {
            return C12213a.m30989b().f41436c;
        }
        return this.f41302e;
    }

    public synchronized BuglyStrategy setAppPackageName(String str) {
        this.f41302e = str;
        return this;
    }

    public synchronized long getAppReportDelay() {
        return this.f41303f;
    }

    public synchronized BuglyStrategy setAppReportDelay(long j) {
        this.f41303f = j;
        return this;
    }

    public synchronized String getLibBuglySOFilePath() {
        return this.f41304g;
    }

    public synchronized BuglyStrategy setLibBuglySOFilePath(String str) {
        this.f41304g = str;
        return this;
    }

    public synchronized String getDeviceID() {
        return this.f41305h;
    }

    public synchronized BuglyStrategy setDeviceID(String str) {
        this.f41305h = str;
        return this;
    }

    public synchronized boolean isEnableNativeCrashMonitor() {
        return this.f41306i;
    }

    public synchronized BuglyStrategy setEnableNativeCrashMonitor(boolean z) {
        this.f41306i = z;
        return this;
    }

    public synchronized BuglyStrategy setEnableUserInfo(boolean z) {
        this.f41308k = z;
        return this;
    }

    public synchronized boolean isEnableUserInfo() {
        return this.f41308k;
    }

    public synchronized boolean isEnableANRCrashMonitor() {
        return this.f41307j;
    }

    public synchronized BuglyStrategy setEnableANRCrashMonitor(boolean z) {
        this.f41307j = z;
        return this;
    }

    public synchronized C12196a getCrashHandleCallback() {
        return this.f41314q;
    }

    public synchronized BuglyStrategy setCrashHandleCallback(C12196a aVar) {
        this.f41314q = aVar;
        return this;
    }

    public synchronized void setCallBackType(int i) {
        this.f41298a = i;
    }

    public synchronized int getCallBackType() {
        return this.f41298a;
    }

    public synchronized void setCloseErrorCallback(boolean z) {
        this.f41299b = z;
    }

    public synchronized boolean getCloseErrorCallback() {
        return this.f41299b;
    }

    /* renamed from: com.tencent.bugly.BuglyStrategy$a */
    /* loaded from: classes5.dex */
    public static class C12196a {
        public static final int CRASHTYPE_ANR = 4;
        public static final int CRASHTYPE_BLOCK = 7;
        public static final int CRASHTYPE_COCOS2DX_JS = 5;
        public static final int CRASHTYPE_COCOS2DX_LUA = 6;
        public static final int CRASHTYPE_JAVA_CATCH = 1;
        public static final int CRASHTYPE_JAVA_CRASH = 0;
        public static final int CRASHTYPE_NATIVE = 2;
        public static final int CRASHTYPE_U3D = 3;
        public static final int MAX_USERDATA_KEY_LENGTH = 100;
        public static final int MAX_USERDATA_VALUE_LENGTH = 30000;

        public synchronized Map<String, String> onCrashHandleStart(int i, String str, String str2, String str3) {
            return null;
        }

        public synchronized byte[] onCrashHandleStart2GetExtraDatas(int i, String str, String str2, String str3) {
            return null;
        }
    }
}
