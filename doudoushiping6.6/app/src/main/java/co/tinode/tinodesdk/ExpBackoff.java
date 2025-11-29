package co.tinode.tinodesdk;

import java.util.Random;

/* loaded from: classes2.dex */
public class ExpBackoff {
    private static final int BASE_SLEEP_MS = 500;
    private static final int MAX_SHIFT = 11;
    private static final String TAG = "ExpBackoff";
    private final Random random = new Random();
    private Thread currentThread = null;
    private int attempt = 0;

    public long getNextDelay() {
        if (this.attempt > 11) {
            this.attempt = 11;
        }
        int i = this.attempt;
        long nextInt = ((1 << i) * 500) + this.random.nextInt((1 << i) * 500);
        this.attempt++;
        return nextInt;
    }

    public boolean doSleep() {
        boolean z;
        try {
            this.currentThread = Thread.currentThread();
            Thread.sleep(getNextDelay());
            z = true;
        } catch (InterruptedException unused) {
            z = false;
        } catch (Throwable th) {
            this.currentThread = null;
            throw th;
        }
        this.currentThread = null;
        return z;
    }

    public void reset() {
        this.attempt = 0;
    }

    public int getAttemptCount() {
        return this.attempt;
    }

    public boolean wakeUp() {
        reset();
        Thread thread = this.currentThread;
        if (thread == null) {
            return false;
        }
        thread.interrupt();
        return true;
    }
}
