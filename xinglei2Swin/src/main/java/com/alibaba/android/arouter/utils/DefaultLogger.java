package com.alibaba.android.arouter.utils;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.facade.template.ILogger;

public class DefaultLogger implements ILogger {
    private static boolean isMonitorMode;
    private static boolean isShowLog;
    private static boolean isShowStackTrace;
    private String defaultTag = Consts.SDK_NAME;

    public void showLog(boolean z) {
        isShowLog = z;
    }

    public void showStackTrace(boolean z) {
        isShowStackTrace = z;
    }

    public void showMonitor(boolean z) {
        isMonitorMode = z;
    }

    public DefaultLogger(String str) {
        this.defaultTag = str;
    }

    public void debug(String str, String str2) {
        if (isShowLog) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(getExtInfo(stackTraceElement));
            Log.d(str, stringBuilder.toString());
        }
    }

    public void info(String str, String str2) {
        if (isShowLog) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(getExtInfo(stackTraceElement));
            Log.i(str, stringBuilder.toString());
        }
    }

    public void warning(String str, String str2) {
        if (isShowLog) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(getExtInfo(stackTraceElement));
            Log.w(str, stringBuilder.toString());
        }
    }

    public void error(String str, String str2) {
        if (isShowLog) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(getExtInfo(stackTraceElement));
            Log.e(str, stringBuilder.toString());
        }
    }

    public void monitor(String str) {
        if (isShowLog && isMonitorMode()) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.defaultTag);
            stringBuilder.append("::monitor");
            String stringBuilder2 = stringBuilder.toString();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str);
            stringBuilder3.append(getExtInfo(stackTraceElement));
            Log.d(stringBuilder2, stringBuilder3.toString());
        }
    }

    public boolean isMonitorMode() {
        return isMonitorMode;
    }

    public String getDefaultTag() {
        return this.defaultTag;
    }

    public static String getExtInfo(StackTraceElement stackTraceElement) {
        StringBuilder stringBuilder = new StringBuilder("[");
        if (isShowStackTrace) {
            String name = Thread.currentThread().getName();
            String fileName = stackTraceElement.getFileName();
            String className = stackTraceElement.getClassName();
            String methodName = stackTraceElement.getMethodName();
            long id = Thread.currentThread().getId();
            stackTraceElement = stackTraceElement.getLineNumber();
            stringBuilder.append("ThreadId=");
            stringBuilder.append(id);
            String str = " & ";
            stringBuilder.append(str);
            stringBuilder.append("ThreadName=");
            stringBuilder.append(name);
            stringBuilder.append(str);
            stringBuilder.append("FileName=");
            stringBuilder.append(fileName);
            stringBuilder.append(str);
            stringBuilder.append("ClassName=");
            stringBuilder.append(className);
            stringBuilder.append(str);
            stringBuilder.append("MethodName=");
            stringBuilder.append(methodName);
            stringBuilder.append(str);
            stringBuilder.append("LineNumber=");
            stringBuilder.append(stackTraceElement);
        }
        stringBuilder.append(" ] ");
        return stringBuilder.toString();
    }
}
