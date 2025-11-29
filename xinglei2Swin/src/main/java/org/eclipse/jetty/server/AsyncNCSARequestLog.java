package org.eclipse.jetty.server;

import java.io.IOException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import org.eclipse.jetty.util.BlockingArrayQueue;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class AsyncNCSARequestLog extends NCSARequestLog {
    private static final Logger LOG = Log.getLogger(AsyncNCSARequestLog.class);
    private final BlockingQueue<String> _queue;
    private transient WriterThread _thread;
    private boolean _warnedFull;

    private class WriterThread extends Thread {
        WriterThread() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AsyncNCSARequestLog@");
            stringBuilder.append(Integer.toString(AsyncNCSARequestLog.this.hashCode(), 16));
            setName(stringBuilder.toString());
        }

        public void run() {
            while (AsyncNCSARequestLog.this.isRunning()) {
                try {
                    String str = (String) AsyncNCSARequestLog.this._queue.poll(10, TimeUnit.SECONDS);
                    if (str != null) {
                        super.write(str);
                    }
                    while (!AsyncNCSARequestLog.this._queue.isEmpty()) {
                        str = (String) AsyncNCSARequestLog.this._queue.poll();
                        if (str != null) {
                            super.write(str);
                        }
                    }
                } catch (Throwable e) {
                    AsyncNCSARequestLog.LOG.warn(e);
                } catch (Throwable e2) {
                    AsyncNCSARequestLog.LOG.ignore(e2);
                }
            }
        }
    }

    public AsyncNCSARequestLog() {
        this(null, null);
    }

    public AsyncNCSARequestLog(BlockingQueue<String> blockingQueue) {
        this(null, blockingQueue);
    }

    public AsyncNCSARequestLog(String str) {
        this(str, null);
    }

    public AsyncNCSARequestLog(String str, BlockingQueue<String> blockingQueue) {
        super(str);
        if (blockingQueue == null) {
            blockingQueue = new BlockingArrayQueue(1024);
        }
        this._queue = blockingQueue;
    }

    protected synchronized void doStart() throws Exception {
        super.doStart();
        this._thread = new WriterThread();
        this._thread.start();
    }

    protected void doStop() throws Exception {
        this._thread.interrupt();
        this._thread.join();
        super.doStop();
        this._thread = null;
    }

    protected void write(String str) throws IOException {
        if (this._queue.offer(str) == null) {
            if (this._warnedFull != null) {
                LOG.warn("Log Queue overflow", new Object[0]);
            }
            this._warnedFull = true;
        }
    }
}
