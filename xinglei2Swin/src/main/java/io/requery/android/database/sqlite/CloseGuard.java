package io.requery.android.database.sqlite;

import android.util.Log;

public final class CloseGuard {
    private static volatile boolean ENABLED = true;
    private static final CloseGuard NOOP = new CloseGuard();
    private static volatile Reporter REPORTER = new DefaultReporter();
    private Throwable allocationSite;

    public interface Reporter {
        void report(String str, Throwable th);
    }

    private static final class DefaultReporter implements Reporter {
        private DefaultReporter() {
        }

        public void report(String str, Throwable th) {
            Log.w("SQLite", str, th);
        }
    }

    public static CloseGuard get() {
        if (ENABLED) {
            return new CloseGuard();
        }
        return NOOP;
    }

    public static void setEnabled(boolean z) {
        ENABLED = z;
    }

    public static void setReporter(Reporter reporter) {
        if (reporter != null) {
            REPORTER = reporter;
            return;
        }
        throw new NullPointerException("reporter == null");
    }

    public static Reporter getReporter() {
        return REPORTER;
    }

    private CloseGuard() {
    }

    public void open(String str) {
        if (str == null) {
            throw new NullPointerException("closer == null");
        } else if (this == NOOP) {
        } else {
            if (ENABLED) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Explicit termination method '");
                stringBuilder.append(str);
                stringBuilder.append("' not called");
                this.allocationSite = new Throwable(stringBuilder.toString());
            }
        }
    }

    public void close() {
        this.allocationSite = null;
    }

    public void warnIfOpen() {
        if (this.allocationSite == null) {
            return;
        }
        if (ENABLED) {
            REPORTER.report("A resource was acquired at attached stack trace but never released. See java.io.Closeable for information on avoiding resource leaks.", this.allocationSite);
        }
    }
}
