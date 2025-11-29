package org.eclipse.jetty.util.log;

import com.amazonaws.services.s3.internal.Constants;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import java.io.PrintStream;
import java.util.Properties;
import kotlin.text.Typography;
import org.eclipse.jetty.util.DateCache;

public class StdErrLog extends AbstractLogger {
    private static final String EOL = System.getProperty("line.separator");
    public static final int LEVEL_ALL = 0;
    public static final int LEVEL_DEBUG = 1;
    public static final int LEVEL_INFO = 2;
    public static final int LEVEL_WARN = 3;
    private static final boolean __long;
    private static final Properties __props = new Properties();
    private static final boolean __source;
    private static DateCache _dateCache;
    private final String _abbrevname;
    private int _configuredLevel;
    private boolean _hideStacks;
    private int _level;
    private final String _name;
    private boolean _printLongNames;
    private boolean _source;
    private PrintStream _stderr;

    static {
        Properties properties = Log.__props;
        String str = "false";
        __source = Boolean.parseBoolean(properties.getProperty("org.eclipse.jetty.util.log.SOURCE", properties.getProperty("org.eclipse.jetty.util.log.stderr.SOURCE", str)));
        __long = Boolean.parseBoolean(Log.__props.getProperty("org.eclipse.jetty.util.log.stderr.LONG", str));
        __props.putAll(Log.__props);
        for (String property : new String[]{"DEBUG", "org.eclipse.jetty.util.log.DEBUG", "org.eclipse.jetty.util.log.stderr.DEBUG"}) {
            if (System.getProperty(property) != null) {
                System.err.printf("System Property [%s] has been deprecated! (Use org.eclipse.jetty.LEVEL=DEBUG instead)%n", new Object[]{r0[r3]});
            }
        }
        try {
            _dateCache = new DateCache(DateUtils.C_TIME_PATTON_DEFAULT);
        } catch (Exception e) {
            e.printStackTrace(System.err);
        }
    }

    public StdErrLog() {
        this(null);
    }

    public StdErrLog(String str) {
        this(str, __props);
    }

    public StdErrLog(java.lang.String r2, java.util.Properties r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r1.<init>();
        r0 = 2;
        r1._level = r0;
        r0 = 0;
        r1._stderr = r0;
        r0 = __source;
        r1._source = r0;
        r0 = __long;
        r1._printLongNames = r0;
        r0 = 0;
        r1._hideStacks = r0;
        if (r3 == 0) goto L_0x001d;
    L_0x0016:
        r0 = __props;
        if (r3 == r0) goto L_0x001d;
    L_0x001a:
        r0.putAll(r3);
    L_0x001d:
        if (r2 != 0) goto L_0x0021;
    L_0x001f:
        r2 = "";
    L_0x0021:
        r1._name = r2;
        r2 = r1._name;
        r2 = condensePackageString(r2);
        r1._abbrevname = r2;
        r2 = r1._name;
        r2 = getLoggingLevel(r3, r2);
        r1._level = r2;
        r2 = r1._level;
        r1._configuredLevel = r2;
        r2 = new java.lang.StringBuilder;	 Catch:{ AccessControlException -> 0x005b }
        r2.<init>();	 Catch:{ AccessControlException -> 0x005b }
        r0 = r1._name;	 Catch:{ AccessControlException -> 0x005b }
        r2.append(r0);	 Catch:{ AccessControlException -> 0x005b }
        r0 = ".SOURCE";	 Catch:{ AccessControlException -> 0x005b }
        r2.append(r0);	 Catch:{ AccessControlException -> 0x005b }
        r2 = r2.toString();	 Catch:{ AccessControlException -> 0x005b }
        r0 = r1._source;	 Catch:{ AccessControlException -> 0x005b }
        r0 = java.lang.Boolean.toString(r0);	 Catch:{ AccessControlException -> 0x005b }
        r2 = r3.getProperty(r2, r0);	 Catch:{ AccessControlException -> 0x005b }
        r2 = java.lang.Boolean.parseBoolean(r2);	 Catch:{ AccessControlException -> 0x005b }
        r1._source = r2;	 Catch:{ AccessControlException -> 0x005b }
        goto L_0x005f;
    L_0x005b:
        r2 = __source;
        r1._source = r2;
    L_0x005f:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.log.StdErrLog.<init>(java.lang.String, java.util.Properties):void");
    }

    public static int getLoggingLevel(Properties properties, String str) {
        while (str != null && str.length() > 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            String str2 = ".LEVEL";
            stringBuilder.append(str2);
            String property = properties.getProperty(stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append(str2);
            int levelId = getLevelId(stringBuilder2.toString(), property);
            if (levelId != -1) {
                return levelId;
            }
            levelId = str.lastIndexOf(46);
            str = levelId >= 0 ? str.substring(0, levelId) : null;
        }
        str = "log.LEVEL";
        return getLevelId(str, properties.getProperty(str, "INFO"));
    }

    protected static int getLevelId(String str, String str2) {
        if (str2 == null) {
            return -1;
        }
        str2 = str2.trim();
        if ("ALL".equalsIgnoreCase(str2)) {
            return null;
        }
        if ("DEBUG".equalsIgnoreCase(str2)) {
            return 1;
        }
        if ("INFO".equalsIgnoreCase(str2)) {
            return 2;
        }
        if ("WARN".equalsIgnoreCase(str2)) {
            return 3;
        }
        PrintStream printStream = System.err;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown StdErrLog level [");
        stringBuilder.append(str);
        stringBuilder.append("]=[");
        stringBuilder.append(str2);
        stringBuilder.append("], expecting only [ALL, DEBUG, INFO, WARN] as values.");
        printStream.println(stringBuilder.toString());
        return -1;
    }

    protected static String condensePackageString(String str) {
        str = str.split("\\.");
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < str.length - 1; i++) {
            stringBuilder.append(str[i].charAt(0));
        }
        if (stringBuilder.length() > 0) {
            stringBuilder.append('.');
        }
        stringBuilder.append(str[str.length - 1]);
        return stringBuilder.toString();
    }

    public String getName() {
        return this._name;
    }

    public void setPrintLongNames(boolean z) {
        this._printLongNames = z;
    }

    public boolean isPrintLongNames() {
        return this._printLongNames;
    }

    public boolean isHideStacks() {
        return this._hideStacks;
    }

    public void setHideStacks(boolean z) {
        this._hideStacks = z;
    }

    public boolean isSource() {
        return this._source;
    }

    public void setSource(boolean z) {
        this._source = z;
    }

    public void warn(String str, Object... objArr) {
        if (this._level <= 3) {
            StringBuilder stringBuilder = new StringBuilder(64);
            format(stringBuilder, ":WARN:", str, objArr);
            str = this._stderr;
            if (str == null) {
                str = System.err;
            }
            str.println(stringBuilder);
        }
    }

    public void warn(Throwable th) {
        warn("", th);
    }

    public void warn(String str, Throwable th) {
        if (this._level <= 3) {
            StringBuilder stringBuilder = new StringBuilder(64);
            format(stringBuilder, ":WARN:", str, th);
            str = this._stderr;
            if (str == null) {
                str = System.err;
            }
            str.println(stringBuilder);
        }
    }

    public void info(String str, Object... objArr) {
        if (this._level <= 2) {
            StringBuilder stringBuilder = new StringBuilder(64);
            format(stringBuilder, ":INFO:", str, objArr);
            str = this._stderr;
            if (str == null) {
                str = System.err;
            }
            str.println(stringBuilder);
        }
    }

    public void info(Throwable th) {
        info("", th);
    }

    public void info(String str, Throwable th) {
        if (this._level <= 2) {
            StringBuilder stringBuilder = new StringBuilder(64);
            format(stringBuilder, ":INFO:", str, th);
            str = this._stderr;
            if (str == null) {
                str = System.err;
            }
            str.println(stringBuilder);
        }
    }

    public boolean isDebugEnabled() {
        return this._level <= 1;
    }

    public void setDebugEnabled(boolean z) {
        if (z) {
            this._level = 1;
            for (Logger logger : Log.getLoggers().values()) {
                if (logger.getName().startsWith(getName()) && (logger instanceof StdErrLog)) {
                    ((StdErrLog) logger).setLevel(1);
                }
            }
            return;
        }
        this._level = this._configuredLevel;
        for (Logger logger2 : Log.getLoggers().values()) {
            if (logger2.getName().startsWith(getName()) && (logger2 instanceof StdErrLog)) {
                StdErrLog stdErrLog = (StdErrLog) logger2;
                stdErrLog.setLevel(stdErrLog._configuredLevel);
            }
        }
    }

    public int getLevel() {
        return this._level;
    }

    public void setLevel(int i) {
        this._level = i;
    }

    public void setStdErrStream(PrintStream printStream) {
        if (printStream == System.err) {
            printStream = null;
        }
        this._stderr = printStream;
    }

    public void debug(String str, Object... objArr) {
        if (this._level <= 1) {
            StringBuilder stringBuilder = new StringBuilder(64);
            format(stringBuilder, ":DBUG:", str, objArr);
            str = this._stderr;
            if (str == null) {
                str = System.err;
            }
            str.println(stringBuilder);
        }
    }

    public void debug(Throwable th) {
        debug("", th);
    }

    public void debug(String str, Throwable th) {
        if (this._level <= 1) {
            StringBuilder stringBuilder = new StringBuilder(64);
            format(stringBuilder, ":DBUG:", str, th);
            str = this._stderr;
            if (str == null) {
                str = System.err;
            }
            str.println(stringBuilder);
        }
    }

    private void format(StringBuilder stringBuilder, String str, String str2, Object... objArr) {
        tag(stringBuilder, _dateCache.now(), _dateCache.lastMs(), str);
        format(stringBuilder, str2, objArr);
    }

    private void format(StringBuilder stringBuilder, String str, String str2, Throwable th) {
        format(stringBuilder, str, str2, new Object[0]);
        if (isHideStacks() != null) {
            format(stringBuilder, String.valueOf(th), new Object[0]);
        } else {
            format(stringBuilder, th);
        }
    }

    private void tag(StringBuilder stringBuilder, String str, int i, String str2) {
        int i2 = 0;
        stringBuilder.setLength(0);
        stringBuilder.append(str);
        if (i > 99) {
            stringBuilder.append('.');
        } else if (i > 9) {
            stringBuilder.append(".0");
        } else {
            stringBuilder.append(".00");
        }
        stringBuilder.append(i);
        stringBuilder.append(str2);
        if (this._printLongNames != null) {
            stringBuilder.append(this._name);
        } else {
            stringBuilder.append(this._abbrevname);
        }
        stringBuilder.append(':');
        if (this._source != 0) {
            i = new Throwable().getStackTrace();
            while (i2 < i.length) {
                str2 = i[i2];
                String className = str2.getClassName();
                if (!className.equals(StdErrLog.class.getName())) {
                    if (!className.equals(Log.class.getName())) {
                        if (this._printLongNames != 0 || className.startsWith("org.eclipse.jetty.") == 0) {
                            stringBuilder.append(className);
                        } else {
                            stringBuilder.append(condensePackageString(className));
                        }
                        stringBuilder.append(35);
                        stringBuilder.append(str2.getMethodName());
                        if (str2.getFileName() != 0) {
                            stringBuilder.append(40);
                            stringBuilder.append(str2.getFileName());
                            stringBuilder.append(':');
                            stringBuilder.append(str2.getLineNumber());
                            stringBuilder.append(41);
                        }
                        stringBuilder.append(':');
                        return;
                    }
                }
                i2++;
            }
        }
    }

    private void format(StringBuilder stringBuilder, String str, Object... objArr) {
        if (str == null) {
            String str2 = "";
            for (str = null; str < objArr.length; str++) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str2);
                stringBuilder2.append("{} ");
                str2 = stringBuilder2.toString();
            }
            str = str2;
        }
        int i = 0;
        for (Object obj : objArr) {
            int indexOf = str.indexOf("{}", i);
            if (indexOf < 0) {
                escape(stringBuilder, str.substring(i));
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                stringBuilder.append(obj);
                i = str.length();
            } else {
                escape(stringBuilder, str.substring(i, indexOf));
                stringBuilder.append(String.valueOf(obj));
                i = indexOf + 2;
            }
        }
        escape(stringBuilder, str.substring(i));
    }

    private void escape(StringBuilder stringBuilder, String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!Character.isISOControl(charAt)) {
                stringBuilder.append(charAt);
            } else if (charAt == '\n') {
                stringBuilder.append('|');
            } else if (charAt == '\r') {
                stringBuilder.append(Typography.less);
            } else {
                stringBuilder.append('?');
            }
        }
    }

    private void format(StringBuilder stringBuilder, Throwable th) {
        if (th == null) {
            stringBuilder.append(Constants.NULL_VERSION_ID);
            return;
        }
        stringBuilder.append(EOL);
        format(stringBuilder, th.toString(), new Object[0]);
        StackTraceElement[] stackTrace = th.getStackTrace();
        int i = 0;
        while (stackTrace != null && i < stackTrace.length) {
            stringBuilder.append(EOL);
            stringBuilder.append("\tat ");
            format(stringBuilder, stackTrace[i].toString(), new Object[0]);
            i++;
        }
        Throwable cause = th.getCause();
        if (cause != null && cause != th) {
            stringBuilder.append(EOL);
            stringBuilder.append("Caused by: ");
            format(stringBuilder, cause);
        }
    }

    protected Logger newLogger(String str) {
        Logger stdErrLog = new StdErrLog(str);
        stdErrLog.setPrintLongNames(this._printLongNames);
        stdErrLog.setSource(this._source);
        stdErrLog._stderr = this._stderr;
        str = this._level;
        if (str != this._configuredLevel) {
            stdErrLog._level = str;
        }
        return stdErrLog;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("StdErrLog:");
        stringBuilder.append(this._name);
        stringBuilder.append(":LEVEL=");
        int i = this._level;
        if (i == 0) {
            stringBuilder.append("ALL");
        } else if (i == 1) {
            stringBuilder.append("DEBUG");
        } else if (i == 2) {
            stringBuilder.append("INFO");
        } else if (i != 3) {
            stringBuilder.append("?");
        } else {
            stringBuilder.append("WARN");
        }
        return stringBuilder.toString();
    }

    public static void setProperties(Properties properties) {
        __props.clear();
        __props.putAll(properties);
    }

    public void ignore(Throwable th) {
        if (this._level <= 0) {
            StringBuilder stringBuilder = new StringBuilder(64);
            format(stringBuilder, ":IGNORED:", "", th);
            th = this._stderr;
            if (th == null) {
                th = System.err;
            }
            th.println(stringBuilder);
        }
    }
}
