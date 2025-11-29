package com.eclipsesource.v8.utils;

import com.eclipsesource.v8.JavaVoidCallback;
import com.eclipsesource.v8.Releasable;
import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.V8Array;
import com.eclipsesource.v8.V8Object;
import java.util.LinkedList;

public class V8Executor extends Thread {
    private Exception exception;
    private volatile boolean forceTerminating;
    private boolean longRunning;
    private String messageHandler;
    private LinkedList<String[]> messageQueue;
    private String result;
    private V8 runtime;
    private final String script;
    private volatile boolean shuttingDown;
    private volatile boolean terminated;

    /* access modifiers changed from: protected */
    public void setup(V8 v8) {
    }

    public V8Executor(String str, boolean z, String str2) {
        this.terminated = false;
        this.shuttingDown = false;
        this.forceTerminating = false;
        this.exception = null;
        this.messageQueue = new LinkedList<>();
        this.script = str;
        this.longRunning = z;
        this.messageHandler = str2;
    }

    public V8Executor(String str) {
        this(str, false, null);
    }

    public String getResult() {
        return this.result;
    }

    public void postMessage(String... strArr) {
        synchronized (this) {
            this.messageQueue.add(strArr);
            notify();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0081, code lost:
        monitor-enter(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x008c, code lost:
        if (r8.runtime.getLocker().hasLock() == false) goto L_0x0095;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x008e, code lost:
        r8.runtime.close();
        r8.runtime = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0095, code lost:
        r8.terminated = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0097, code lost:
        monitor-exit(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0098, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00a3, code lost:
        if (r8.messageQueue.isEmpty() != false) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00a5, code lost:
        r3 = 0;
        r2 = r8.messageQueue.remove(0);
        r4 = new com.eclipsesource.v8.V8Array(r8.runtime);
        r5 = new com.eclipsesource.v8.V8Array(r8.runtime);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
        r6 = r2.length;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00bd, code lost:
        if (r3 >= r6) goto L_0x00c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00bf, code lost:
        r5.push(r2[r3]);
        r3 = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00c7, code lost:
        r4.push((com.eclipsesource.v8.V8Value) r5);
        r8.runtime.executeVoidFunction(r8.messageHandler, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00d8, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00d9, code lost:
        r5.close();
        r4.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00df, code lost:
        throw r2;
     */
    public void run() {
        synchronized (this) {
            this.runtime = V8.createV8Runtime();
            this.runtime.registerJavaMethod(new ExecutorTermination(), "__j2v8__checkThreadTerminate");
            setup(this.runtime);
        }
        try {
            if (!this.forceTerminating) {
                V8 v8 = this.runtime;
                Object executeScript = v8.executeScript("__j2v8__checkThreadTerminate();\n" + this.script, getName(), -1);
                if (executeScript != null) {
                    this.result = executeScript.toString();
                }
                if (executeScript instanceof Releasable) {
                    ((Releasable) executeScript).release();
                }
                if (executeScript instanceof Releasable) {
                    ((Releasable) executeScript).release();
                }
            }
            while (!this.forceTerminating && this.longRunning) {
                synchronized (this) {
                    if (this.messageQueue.isEmpty() && !this.shuttingDown) {
                        wait();
                    }
                    if ((!this.messageQueue.isEmpty() || !this.shuttingDown) && !this.forceTerminating) {
                    }
                }
            }
            synchronized (this) {
                if (this.runtime.getLocker().hasLock()) {
                    this.runtime.close();
                    this.runtime = null;
                }
                this.terminated = true;
            }
        } catch (Exception e) {
            try {
                this.exception = e;
                synchronized (this) {
                    if (this.runtime.getLocker().hasLock()) {
                        this.runtime.close();
                        this.runtime = null;
                    }
                    this.terminated = true;
                }
            } catch (Throwable th) {
                synchronized (this) {
                    if (this.runtime.getLocker().hasLock()) {
                        this.runtime.close();
                        this.runtime = null;
                    }
                    this.terminated = true;
                    throw th;
                }
            }
        }
    }

    public boolean hasException() {
        return this.exception != null;
    }

    public Exception getException() {
        return this.exception;
    }

    public boolean hasTerminated() {
        return this.terminated;
    }

    public void forceTermination() {
        synchronized (this) {
            this.forceTerminating = true;
            this.shuttingDown = true;
            if (this.runtime != null) {
                this.runtime.terminateExecution();
            }
            notify();
        }
    }

    public void shutdown() {
        synchronized (this) {
            this.shuttingDown = true;
            notify();
        }
    }

    public boolean isShuttingDown() {
        return this.shuttingDown;
    }

    public boolean isTerminating() {
        return this.forceTerminating;
    }

    class ExecutorTermination implements JavaVoidCallback {
        ExecutorTermination() {
        }

        @Override // com.eclipsesource.v8.JavaVoidCallback
        public void invoke(V8Object v8Object, V8Array v8Array) {
            if (V8Executor.this.forceTerminating) {
                throw new RuntimeException("V8Thread Termination");
            }
        }
    }
}
