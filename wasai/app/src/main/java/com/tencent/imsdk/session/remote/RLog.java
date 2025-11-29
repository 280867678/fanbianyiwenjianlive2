package com.tencent.imsdk.session.remote;

import android.os.RemoteException;
import android.util.Log;
import com.tencent.imsdk.log.QLog;
import com.tencent.imsdk.session.IWrapperCallback;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class RLog {
    private static final String TAG = QLog.class.getSimpleName();
    List<LogInfo> logs;
    private IWrapperCallback wrapperCallback;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class LogInfo {
        public int level;
        public String strInfo;
        public String strTag;

        LogInfo() {
        }
    }

    private RLog() {
        this.logs = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Holder {
        static RLog instance = new RLog();

        private Holder() {
        }
    }

    public static RLog getInstance() {
        return Holder.instance;
    }

    public void SetWrapperCallback(IWrapperCallback iWrapperCallback) {
        this.wrapperCallback = iWrapperCallback;
    }

    /* renamed from: v */
    public static void m5686v(String str, String str2) {
        getInstance().log(2, str, str2);
    }

    /* renamed from: d */
    public static void m5689d(String str, String str2) {
        getInstance().log(3, str, str2);
    }

    /* renamed from: i */
    public static void m5687i(String str, String str2) {
        getInstance().log(4, str, str2);
    }

    /* renamed from: w */
    public static void m5685w(String str, String str2) {
        getInstance().log(5, str, str2);
    }

    /* renamed from: e */
    public static void m5688e(String str, String str2) {
        getInstance().log(6, str, str2);
    }

    private synchronized void log(int i, String str, String str2) {
        try {
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        if (this.wrapperCallback == null) {
            Log.i("RemoteSerivce", "level:" + i + " tag:" + str + " info:" + str2);
            LogInfo logInfo = new LogInfo();
            logInfo.level = i;
            logInfo.strInfo = str2;
            logInfo.strTag = str;
            this.logs.add(logInfo);
            return;
        }
        if (this.logs.size() > 0) {
            for (LogInfo logInfo2 : this.logs) {
                this.wrapperCallback.onLog(logInfo2.level, logInfo2.strTag, logInfo2.strInfo);
            }
            this.logs.clear();
        }
        this.wrapperCallback.onLog(i, str, str2);
    }
}
