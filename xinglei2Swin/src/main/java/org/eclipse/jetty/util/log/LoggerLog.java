package org.eclipse.jetty.util.log;

import com.slzhibo.library.websocket.nvwebsocket.ConnectSocketParams;
import java.lang.reflect.Method;

public class LoggerLog extends AbstractLogger {
    private volatile boolean _debug;
    private final Method _debugMAA;
    private final Method _debugMT;
    private final Method _getLoggerN;
    private final Method _getName;
    private final Method _infoMAA;
    private final Method _infoMT;
    private final Object _logger;
    private final Method _setDebugEnabledE;
    private final Method _warnMAA;
    private final Method _warnMT;

    public LoggerLog(Object obj) {
        String str = ConnectSocketParams.MESSAGE_WARN_TYPE;
        String str2 = "info";
        String str3 = "debug";
        Class cls = Object[].class;
        try {
            this._logger = obj;
            obj = obj.getClass();
            this._debugMT = obj.getMethod(str3, new Class[]{String.class, Throwable.class});
            this._debugMAA = obj.getMethod(str3, new Class[]{String.class, cls});
            this._infoMT = obj.getMethod(str2, new Class[]{String.class, Throwable.class});
            this._infoMAA = obj.getMethod(str2, new Class[]{String.class, cls});
            this._warnMT = obj.getMethod(str, new Class[]{String.class, Throwable.class});
            this._warnMAA = obj.getMethod(str, new Class[]{String.class, cls});
            Method method = obj.getMethod("isDebugEnabled", new Class[0]);
            this._setDebugEnabledE = obj.getMethod("setDebugEnabled", new Class[]{Boolean.TYPE});
            this._getLoggerN = obj.getMethod("getLogger", new Class[]{String.class});
            this._getName = obj.getMethod("getName", new Class[0]);
            this._debug = ((Boolean) method.invoke(this._logger, new Object[0])).booleanValue();
        } catch (Object obj2) {
            throw new IllegalStateException(obj2);
        }
    }

    public String getName() {
        try {
            return (String) this._getName.invoke(this._logger, new Object[0]);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void warn(String str, Object... objArr) {
        try {
            this._warnMAA.invoke(this._logger, objArr);
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    public void warn(Throwable th) {
        warn("", th);
    }

    public void warn(String str, Throwable th) {
        try {
            this._warnMT.invoke(this._logger, new Object[]{str, th});
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    public void info(String str, Object... objArr) {
        try {
            this._infoMAA.invoke(this._logger, objArr);
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    public void info(Throwable th) {
        info("", th);
    }

    public void info(String str, Throwable th) {
        try {
            this._infoMT.invoke(this._logger, new Object[]{str, th});
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    public boolean isDebugEnabled() {
        return this._debug;
    }

    public void setDebugEnabled(boolean z) {
        try {
            this._setDebugEnabledE.invoke(this._logger, new Object[]{Boolean.valueOf(z)});
            this._debug = z;
        } catch (boolean z2) {
            z2.printStackTrace();
        }
    }

    public void debug(String str, Object... objArr) {
        if (this._debug != null) {
            try {
                this._debugMAA.invoke(this._logger, objArr);
            } catch (String str2) {
                str2.printStackTrace();
            }
        }
    }

    public void debug(Throwable th) {
        debug("", th);
    }

    public void debug(String str, Throwable th) {
        if (this._debug) {
            try {
                this._debugMT.invoke(this._logger, new Object[]{str, th});
            } catch (String str2) {
                str2.printStackTrace();
            }
        }
    }

    public void ignore(Throwable th) {
        if (Log.isIgnored()) {
            warn(Log.IGNORED, th);
        }
    }

    protected Logger newLogger(String str) {
        try {
            return new LoggerLog(this._getLoggerN.invoke(this._logger, new Object[]{str}));
        } catch (String str2) {
            str2.printStackTrace();
            return this;
        }
    }
}
