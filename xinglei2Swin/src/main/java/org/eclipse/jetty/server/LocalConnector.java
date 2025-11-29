package org.eclipse.jetty.server;

import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.eclipse.jetty.io.ByteArrayBuffer;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class LocalConnector extends AbstractConnector {
    private static final Logger LOG = Log.getLogger(LocalConnector.class);
    private final BlockingQueue<Request> _requests = new LinkedBlockingQueue();

    private class Request implements Runnable {
        private final boolean _keepOpen;
        private final CountDownLatch _latch;
        private final ByteArrayBuffer _requestsBuffer;
        private volatile ByteArrayBuffer _responsesBuffer;

        private Request(ByteArrayBuffer byteArrayBuffer, boolean z, CountDownLatch countDownLatch) {
            this._requestsBuffer = byteArrayBuffer;
            this._keepOpen = z;
            this._latch = countDownLatch;
        }

        public void run() {
            /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r5 = this;
            r0 = new org.eclipse.jetty.server.LocalConnector$Request$1;	 Catch:{ all -> 0x0090 }
            r1 = r5._requestsBuffer;	 Catch:{ all -> 0x0090 }
            r1 = r1.asArray();	 Catch:{ all -> 0x0090 }
            r2 = 1024; // 0x400 float:1.435E-42 double:5.06E-321;	 Catch:{ all -> 0x0090 }
            r0.<init>(r1, r2);	 Catch:{ all -> 0x0090 }
            r1 = 1;	 Catch:{ all -> 0x0090 }
            r0.setGrowOutput(r1);	 Catch:{ all -> 0x0090 }
            r1 = new org.eclipse.jetty.server.BlockingHttpConnection;	 Catch:{ all -> 0x0090 }
            r2 = org.eclipse.jetty.server.LocalConnector.this;	 Catch:{ all -> 0x0090 }
            r3 = org.eclipse.jetty.server.LocalConnector.this;	 Catch:{ all -> 0x0090 }
            r3 = r3.getServer();	 Catch:{ all -> 0x0090 }
            r1.<init>(r2, r0, r3);	 Catch:{ all -> 0x0090 }
            r0.setConnection(r1);	 Catch:{ all -> 0x0090 }
            r2 = org.eclipse.jetty.server.LocalConnector.this;	 Catch:{ all -> 0x0090 }
            r2.connectionOpened(r1);	 Catch:{ all -> 0x0090 }
            r2 = r5._keepOpen;	 Catch:{ all -> 0x0090 }
        L_0x0028:
            r3 = r0.getIn();	 Catch:{ IOException -> 0x0068, Exception -> 0x0056 }
            r3 = r3.length();	 Catch:{ IOException -> 0x0068, Exception -> 0x0056 }
            if (r3 <= 0) goto L_0x0046;	 Catch:{ IOException -> 0x0068, Exception -> 0x0056 }
        L_0x0032:
            r3 = r0.isOpen();	 Catch:{ IOException -> 0x0068, Exception -> 0x0056 }
            if (r3 == 0) goto L_0x0046;	 Catch:{ IOException -> 0x0068, Exception -> 0x0056 }
        L_0x0038:
            r3 = r0.getConnection();	 Catch:{ IOException -> 0x0068, Exception -> 0x0056 }
            r4 = r3.handle();	 Catch:{ IOException -> 0x0068, Exception -> 0x0056 }
            if (r4 == r3) goto L_0x0028;	 Catch:{ IOException -> 0x0068, Exception -> 0x0056 }
        L_0x0042:
            r0.setConnection(r4);	 Catch:{ IOException -> 0x0068, Exception -> 0x0056 }
            goto L_0x0038;
        L_0x0046:
            if (r2 != 0) goto L_0x004d;
        L_0x0048:
            r2 = org.eclipse.jetty.server.LocalConnector.this;	 Catch:{ all -> 0x0090 }
            r2.connectionClosed(r1);	 Catch:{ all -> 0x0090 }
        L_0x004d:
            r0 = r0.getOut();	 Catch:{ all -> 0x0090 }
        L_0x0051:
            r5._responsesBuffer = r0;	 Catch:{ all -> 0x0090 }
            goto L_0x007a;
        L_0x0054:
            r3 = move-exception;
            goto L_0x0082;
        L_0x0056:
            r3 = move-exception;
            r4 = org.eclipse.jetty.server.LocalConnector.LOG;	 Catch:{ all -> 0x0054 }
            r4.warn(r3);	 Catch:{ all -> 0x0054 }
            r2 = org.eclipse.jetty.server.LocalConnector.this;	 Catch:{ all -> 0x0090 }
            r2.connectionClosed(r1);	 Catch:{ all -> 0x0090 }
            r0 = r0.getOut();	 Catch:{ all -> 0x0090 }
            goto L_0x0051;
        L_0x0068:
            r3 = move-exception;
            r4 = org.eclipse.jetty.server.LocalConnector.LOG;	 Catch:{ all -> 0x0054 }
            r4.debug(r3);	 Catch:{ all -> 0x0054 }
            r2 = org.eclipse.jetty.server.LocalConnector.this;	 Catch:{ all -> 0x0090 }
            r2.connectionClosed(r1);	 Catch:{ all -> 0x0090 }
            r0 = r0.getOut();	 Catch:{ all -> 0x0090 }
            goto L_0x0051;
        L_0x007a:
            r0 = r5._latch;
            if (r0 == 0) goto L_0x0081;
        L_0x007e:
            r0.countDown();
        L_0x0081:
            return;
        L_0x0082:
            if (r2 != 0) goto L_0x0089;
        L_0x0084:
            r2 = org.eclipse.jetty.server.LocalConnector.this;	 Catch:{ all -> 0x0090 }
            r2.connectionClosed(r1);	 Catch:{ all -> 0x0090 }
        L_0x0089:
            r0 = r0.getOut();	 Catch:{ all -> 0x0090 }
            r5._responsesBuffer = r0;	 Catch:{ all -> 0x0090 }
            throw r3;	 Catch:{ all -> 0x0090 }
        L_0x0090:
            r0 = move-exception;
            r1 = r5._latch;
            if (r1 == 0) goto L_0x0098;
        L_0x0095:
            r1.countDown();
        L_0x0098:
            goto L_0x009a;
        L_0x0099:
            throw r0;
        L_0x009a:
            goto L_0x0099;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.LocalConnector.Request.run():void");
        }

        public ByteArrayBuffer getResponsesBuffer() {
            return this._responsesBuffer;
        }
    }

    public void close() throws IOException {
    }

    public Object getConnection() {
        return this;
    }

    public int getLocalPort() {
        return -1;
    }

    public void open() throws IOException {
    }

    public LocalConnector() {
        setMaxIdleTime(HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT);
    }

    public String getResponses(String str) throws Exception {
        return getResponses(str, false);
    }

    public String getResponses(String str, boolean z) throws Exception {
        String str2 = "ISO-8859-1";
        str = getResponses(new ByteArrayBuffer(str, str2), z);
        if (str == null) {
            return null;
        }
        return str.toString(str2);
    }

    public ByteArrayBuffer getResponses(ByteArrayBuffer byteArrayBuffer, boolean z) throws Exception {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Request request = new Request(byteArrayBuffer, z, countDownLatch);
        this._requests.add(request);
        countDownLatch.await((long) getMaxIdleTime(), TimeUnit.MILLISECONDS);
        return request.getResponsesBuffer();
    }

    protected void accept(int i) throws IOException, InterruptedException {
        getThreadPool().dispatch((Request) this._requests.take());
    }

    public void executeRequest(String str) throws IOException {
        this._requests.add(new Request(new ByteArrayBuffer(str, "UTF-8"), true, null));
    }
}
