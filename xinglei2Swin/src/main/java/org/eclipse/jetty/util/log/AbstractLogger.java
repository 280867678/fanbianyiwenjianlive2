package org.eclipse.jetty.util.log;

public abstract class AbstractLogger implements Logger {
    protected abstract Logger newLogger(String str);

    public final Logger getLogger(String str) {
        if (isBlank(str)) {
            return this;
        }
        String name = getName();
        if (!isBlank(name)) {
            if (Log.getRootLogger() != this) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(name);
                stringBuilder.append(".");
                stringBuilder.append(str);
                str = stringBuilder.toString();
            }
        }
        Logger logger = (Logger) Log.getLoggers().get(str);
        if (logger == null) {
            logger = newLogger(str);
            Logger logger2 = (Logger) Log.getMutableLoggers().putIfAbsent(str, logger);
            if (logger2 != null) {
                logger = logger2;
            }
        }
        return logger;
    }

    private static boolean isBlank(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
