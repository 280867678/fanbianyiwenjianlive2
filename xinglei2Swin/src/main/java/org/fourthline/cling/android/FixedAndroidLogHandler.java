package org.fourthline.cling.android;

import android.util.Log;
import com.amazonaws.services.s3.internal.Constants;
import com.seven.movie.common.utils.IOUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.logging.Formatter;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;

public class FixedAndroidLogHandler extends Handler {
    private static final Formatter THE_FORMATTER = new Formatter() {
        public String format(LogRecord logRecord) {
            Throwable thrown = logRecord.getThrown();
            if (thrown == null) {
                return logRecord.getMessage();
            }
            Writer stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            stringWriter.write(logRecord.getMessage());
            stringWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
            thrown.printStackTrace(printWriter);
            printWriter.flush();
            return stringWriter.toString();
        }
    };

    public void close() {
    }

    public void flush() {
    }

    public FixedAndroidLogHandler() {
        setFormatter(THE_FORMATTER);
    }

    public void publish(LogRecord logRecord) {
        try {
            int androidLevel = getAndroidLevel(logRecord.getLevel());
            String loggerName = logRecord.getLoggerName();
            if (loggerName == null) {
                loggerName = Constants.NULL_VERSION_ID;
            } else {
                int length = loggerName.length();
                if (length > 23) {
                    int lastIndexOf = loggerName.lastIndexOf(".");
                    loggerName = (length - lastIndexOf) + -1 <= 23 ? loggerName.substring(lastIndexOf + 1) : loggerName.substring(loggerName.length() - 23);
                }
            }
            Log.println(androidLevel, loggerName, getFormatter().format(logRecord));
        } catch (LogRecord logRecord2) {
            Log.e("AndroidHandler", "Error logging message.", logRecord2);
        }
    }

    static int getAndroidLevel(Level level) {
        level = level.intValue();
        if (level >= 1000) {
            return 6;
        }
        if (level >= 900) {
            return 5;
        }
        return level >= 800 ? 4 : 3;
    }
}
