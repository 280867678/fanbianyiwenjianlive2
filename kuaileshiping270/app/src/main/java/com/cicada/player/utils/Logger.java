package com.cicada.player.utils;

import android.content.Context;
import com.aliyun.utils.NativeLoader;

/* loaded from: classes3.dex */
public class Logger {
    public static String TAG = "Logger";
    public static volatile Logger sInstance = null;
    public static Context sAppContext = null;
    public final Object logCallbackLock = new Object();
    public OnLogCallback mLogCallback = null;
    public boolean mEnableConsoleLog = true;
    public LogLevel mCurrentLogLevel = LogLevel.AF_LOG_LEVEL_INFO;

    /* loaded from: classes3.dex */
    public enum LogLevel {
        AF_LOG_LEVEL_NONE(0),
        AF_LOG_LEVEL_FATAL(8),
        AF_LOG_LEVEL_ERROR(16),
        AF_LOG_LEVEL_WARNING(24),
        AF_LOG_LEVEL_INFO(32),
        AF_LOG_LEVEL_DEBUG(48),
        AF_LOG_LEVEL_TRACE(56);
        
        public int mValue;

        LogLevel(int i) {
            this.mValue = i;
        }

        public static LogLevel convert(int i) {
            LogLevel[] values;
            LogLevel logLevel = AF_LOG_LEVEL_NONE;
            for (LogLevel logLevel2 : values()) {
                if (logLevel2.getValue() == i) {
                    return logLevel2;
                }
            }
            return logLevel;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    /* loaded from: classes3.dex */
    public interface OnLogCallback {
        void onLog(LogLevel logLevel, String str);
    }

    static {
        NativeLoader.loadPlayer();
    }

    private void callback(LogLevel logLevel, String str) {
        synchronized (this.logCallbackLock) {
            if (this.mLogCallback != null) {
                this.mLogCallback.onLog(logLevel, str);
            }
        }
    }

    /* renamed from: d */
    public static void m1026d(String str, String str2) {
        log(LogLevel.AF_LOG_LEVEL_DEBUG, str, str2);
    }

    /* renamed from: e */
    public static void m1025e(String str, String str2) {
        log(LogLevel.AF_LOG_LEVEL_ERROR, str, str2);
    }

    public static Logger getInstance(Context context) {
        if (sInstance == null) {
            synchronized (Logger.class) {
                if (sInstance == null) {
                    sInstance = new Logger();
                    sInstance.setLogLevel(LogLevel.AF_LOG_LEVEL_INFO);
                    if (context != null) {
                        sAppContext = context.getApplicationContext();
                    }
                }
            }
        }
        return sInstance;
    }

    public static LogLevel getLevel(int i) {
        if (i == 0) {
            return LogLevel.AF_LOG_LEVEL_NONE;
        }
        if (i == 8) {
            return LogLevel.AF_LOG_LEVEL_FATAL;
        }
        if (i == 16) {
            return LogLevel.AF_LOG_LEVEL_ERROR;
        }
        if (i == 24) {
            return LogLevel.AF_LOG_LEVEL_WARNING;
        }
        if (i == 32) {
            return LogLevel.AF_LOG_LEVEL_INFO;
        }
        if (i == 48) {
            return LogLevel.AF_LOG_LEVEL_DEBUG;
        }
        if (i != 56) {
            return LogLevel.AF_LOG_LEVEL_DEBUG;
        }
        return LogLevel.AF_LOG_LEVEL_TRACE;
    }

    /* renamed from: i */
    public static void m1024i(String str, String str2) {
        log(LogLevel.AF_LOG_LEVEL_INFO, str, str2);
    }

    public static void log(LogLevel logLevel, String str, String str2) {
        LogLevel logLevel2 = getInstance(sAppContext).mCurrentLogLevel;
        boolean z = getInstance(sAppContext).mEnableConsoleLog;
        if (logLevel2 != LogLevel.AF_LOG_LEVEL_NONE && logLevel2.getValue() >= logLevel.getValue() && z && logLevel != LogLevel.AF_LOG_LEVEL_TRACE && logLevel != LogLevel.AF_LOG_LEVEL_DEBUG && logLevel != LogLevel.AF_LOG_LEVEL_INFO && logLevel != LogLevel.AF_LOG_LEVEL_WARNING) {
            LogLevel logLevel3 = LogLevel.AF_LOG_LEVEL_ERROR;
        }
    }

    public static native void nEnableConsoleLog(boolean z);

    public static native int nGetLogLevel();

    public static void nOnLogCallback(int i, byte[] bArr) {
        LogLevel level = getLevel(i);
        String trim = new String(bArr).trim();
        Context context = sAppContext;
        if (context != null) {
            getInstance(context).callback(level, trim);
        }
    }

    public static native void nSetLogLevel(int i);

    /* renamed from: v */
    public static void m1023v(String str, String str2) {
        log(LogLevel.AF_LOG_LEVEL_TRACE, str, str2);
    }

    /* renamed from: w */
    public static void m1022w(String str, String str2) {
        log(LogLevel.AF_LOG_LEVEL_WARNING, str, str2);
    }

    public void enableConsoleLog(boolean z) {
        this.mEnableConsoleLog = z;
        nEnableConsoleLog(z);
    }

    public OnLogCallback getLogCallback() {
        OnLogCallback onLogCallback;
        synchronized (this.logCallbackLock) {
            onLogCallback = this.mLogCallback;
        }
        return onLogCallback;
    }

    public LogLevel getLogLevel() {
        return LogLevel.convert(nGetLogLevel());
    }

    public void setLogCallback(OnLogCallback onLogCallback) {
        synchronized (this.logCallbackLock) {
            this.mLogCallback = onLogCallback;
        }
    }

    public void setLogLevel(LogLevel logLevel) {
        this.mCurrentLogLevel = logLevel;
        nSetLogLevel(logLevel.getValue());
    }
}
