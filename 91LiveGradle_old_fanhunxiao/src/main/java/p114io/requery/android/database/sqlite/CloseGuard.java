package p114io.requery.android.database.sqlite;

import android.util.Log;

/* renamed from: io.requery.android.database.sqlite.CloseGuard */
public final class CloseGuard {
    private static volatile boolean ENABLED = true;
    private static final CloseGuard NOOP = new CloseGuard();
    private static volatile Reporter REPORTER = new DefaultReporter();
    private Throwable allocationSite;

    /* renamed from: io.requery.android.database.sqlite.CloseGuard$Reporter */
    public interface Reporter {
        void report(String str, Throwable th);
    }

    public static CloseGuard get() {
        if (!ENABLED) {
            return NOOP;
        }
        return new CloseGuard();
    }

    private CloseGuard() {
    }

    public void open(String str) {
        if (str == null) {
            throw new NullPointerException("closer == null");
        } else if (this != NOOP && ENABLED) {
            this.allocationSite = new Throwable("Explicit termination method '" + str + "' not called");
        }
    }

    public void close() {
        this.allocationSite = null;
    }

    public void warnIfOpen() {
        if (this.allocationSite != null && ENABLED) {
            REPORTER.report("A resource was acquired at attached stack trace but never released. See java.io.Closeable for information on avoiding resource leaks.", this.allocationSite);
        }
    }

    /* renamed from: io.requery.android.database.sqlite.CloseGuard$DefaultReporter */
    private static final class DefaultReporter implements Reporter {
        private DefaultReporter() {
        }

        @Override // p114io.requery.android.database.sqlite.CloseGuard.Reporter
        public void report(String str, Throwable th) {
            Log.w("SQLite", str, th);
        }
    }
}
