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

/* loaded from: classes10.dex */
public class LocalConnector extends AbstractConnector {
    private static final Logger LOG = Log.getLogger(LocalConnector.class);
    private final BlockingQueue<Request> _requests = new LinkedBlockingQueue();

    @Override // org.eclipse.jetty.server.Connector
    public void close() throws IOException {
    }

    @Override // org.eclipse.jetty.server.Connector
    public Object getConnection() {
        return this;
    }

    @Override // org.eclipse.jetty.server.Connector
    public int getLocalPort() {
        return -1;
    }

    @Override // org.eclipse.jetty.server.Connector
    public void open() throws IOException {
    }

    public LocalConnector() {
        setMaxIdleTime(HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT);
    }

    public String getResponses(String str) throws Exception {
        return getResponses(str, false);
    }

    public String getResponses(String str, boolean z) throws Exception {
        ByteArrayBuffer responses = getResponses(new ByteArrayBuffer(str, "ISO-8859-1"), z);
        if (responses == null) {
            return null;
        }
        return responses.toString("ISO-8859-1");
    }

    public ByteArrayBuffer getResponses(ByteArrayBuffer byteArrayBuffer, boolean z) throws Exception {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Request request = new Request(byteArrayBuffer, z, countDownLatch);
        this._requests.add(request);
        countDownLatch.await(getMaxIdleTime(), TimeUnit.MILLISECONDS);
        return request.getResponsesBuffer();
    }

    @Override // org.eclipse.jetty.server.AbstractConnector
    protected void accept(int i) throws IOException, InterruptedException {
        getThreadPool().dispatch(this._requests.take());
    }

    public void executeRequest(String str) throws IOException {
        this._requests.add(new Request(new ByteArrayBuffer(str, "UTF-8"), true, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes10.dex */
    public class Request implements Runnable {
        private final boolean _keepOpen;
        private final CountDownLatch _latch;
        private final ByteArrayBuffer _requestsBuffer;
        private volatile ByteArrayBuffer _responsesBuffer;

        private Request(ByteArrayBuffer byteArrayBuffer, boolean z, CountDownLatch countDownLatch) {
            this._requestsBuffer = byteArrayBuffer;
            this._keepOpen = z;
            this._latch = countDownLatch;
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x0046 A[ADDED_TO_REGION, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:5:0x0032 A[Catch: all -> 0x0054, Exception -> 0x0056, IOException -> 0x0068, TryCatch #1 {IOException -> 0x0068, blocks: (B:3:0x0028, B:5:0x0032, B:7:0x0038, B:9:0x0042), top: B:29:0x0028, outer: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0042 A[Catch: all -> 0x0054, Exception -> 0x0056, IOException -> 0x0068, LOOP:0: B:7:0x0038->B:9:0x0042, LOOP_END, TRY_LEAVE, TryCatch #1 {IOException -> 0x0068, blocks: (B:3:0x0028, B:5:0x0032, B:7:0x0038, B:9:0x0042), top: B:29:0x0028, outer: #0 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r5 = this;
                org.eclipse.jetty.server.LocalConnector$Request$1 r0 = new org.eclipse.jetty.server.LocalConnector$Request$1     // Catch: all -> 0x0090
                org.eclipse.jetty.io.ByteArrayBuffer r1 = r5._requestsBuffer     // Catch: all -> 0x0090
                byte[] r1 = r1.asArray()     // Catch: all -> 0x0090
                r2 = 1024(0x400, float:1.435E-42)
                r0.<init>(r1, r2)     // Catch: all -> 0x0090
                r1 = 1
                r0.setGrowOutput(r1)     // Catch: all -> 0x0090
                org.eclipse.jetty.server.BlockingHttpConnection r1 = new org.eclipse.jetty.server.BlockingHttpConnection     // Catch: all -> 0x0090
                org.eclipse.jetty.server.LocalConnector r2 = org.eclipse.jetty.server.LocalConnector.this     // Catch: all -> 0x0090
                org.eclipse.jetty.server.LocalConnector r3 = org.eclipse.jetty.server.LocalConnector.this     // Catch: all -> 0x0090
                org.eclipse.jetty.server.Server r3 = r3.getServer()     // Catch: all -> 0x0090
                r1.<init>(r2, r0, r3)     // Catch: all -> 0x0090
                r0.setConnection(r1)     // Catch: all -> 0x0090
                org.eclipse.jetty.server.LocalConnector r2 = org.eclipse.jetty.server.LocalConnector.this     // Catch: all -> 0x0090
                r2.connectionOpened(r1)     // Catch: all -> 0x0090
                boolean r2 = r5._keepOpen     // Catch: all -> 0x0090
            L_0x0028:
                org.eclipse.jetty.io.ByteArrayBuffer r3 = r0.getIn()     // Catch: all -> 0x0054, Exception -> 0x0056, IOException -> 0x0068
                int r3 = r3.length()     // Catch: all -> 0x0054, Exception -> 0x0056, IOException -> 0x0068
                if (r3 <= 0) goto L_0x0046
                boolean r3 = r0.isOpen()     // Catch: all -> 0x0054, Exception -> 0x0056, IOException -> 0x0068
                if (r3 == 0) goto L_0x0046
            L_0x0038:
                org.eclipse.jetty.io.Connection r3 = r0.getConnection()     // Catch: all -> 0x0054, Exception -> 0x0056, IOException -> 0x0068
                org.eclipse.jetty.io.Connection r4 = r3.handle()     // Catch: all -> 0x0054, Exception -> 0x0056, IOException -> 0x0068
                if (r4 == r3) goto L_0x0028
                r0.setConnection(r4)     // Catch: all -> 0x0054, Exception -> 0x0056, IOException -> 0x0068
                goto L_0x0038
            L_0x0046:
                if (r2 != 0) goto L_0x004d
                org.eclipse.jetty.server.LocalConnector r2 = org.eclipse.jetty.server.LocalConnector.this     // Catch: all -> 0x0090
                r2.connectionClosed(r1)     // Catch: all -> 0x0090
            L_0x004d:
                org.eclipse.jetty.io.ByteArrayBuffer r0 = r0.getOut()     // Catch: all -> 0x0090
            L_0x0051:
                r5._responsesBuffer = r0     // Catch: all -> 0x0090
                goto L_0x007a
            L_0x0054:
                r3 = move-exception
                goto L_0x0082
            L_0x0056:
                r3 = move-exception
                org.eclipse.jetty.util.log.Logger r4 = org.eclipse.jetty.server.LocalConnector.access$100()     // Catch: all -> 0x0054
                r4.warn(r3)     // Catch: all -> 0x0054
                org.eclipse.jetty.server.LocalConnector r2 = org.eclipse.jetty.server.LocalConnector.this     // Catch: all -> 0x0090
                r2.connectionClosed(r1)     // Catch: all -> 0x0090
                org.eclipse.jetty.io.ByteArrayBuffer r0 = r0.getOut()     // Catch: all -> 0x0090
                goto L_0x0051
            L_0x0068:
                r3 = move-exception
                org.eclipse.jetty.util.log.Logger r4 = org.eclipse.jetty.server.LocalConnector.access$100()     // Catch: all -> 0x0054
                r4.debug(r3)     // Catch: all -> 0x0054
                org.eclipse.jetty.server.LocalConnector r2 = org.eclipse.jetty.server.LocalConnector.this     // Catch: all -> 0x0090
                r2.connectionClosed(r1)     // Catch: all -> 0x0090
                org.eclipse.jetty.io.ByteArrayBuffer r0 = r0.getOut()     // Catch: all -> 0x0090
                goto L_0x0051
            L_0x007a:
                java.util.concurrent.CountDownLatch r0 = r5._latch
                if (r0 == 0) goto L_0x0081
                r0.countDown()
            L_0x0081:
                return
            L_0x0082:
                if (r2 != 0) goto L_0x0089
                org.eclipse.jetty.server.LocalConnector r2 = org.eclipse.jetty.server.LocalConnector.this     // Catch: all -> 0x0090
                r2.connectionClosed(r1)     // Catch: all -> 0x0090
            L_0x0089:
                org.eclipse.jetty.io.ByteArrayBuffer r0 = r0.getOut()     // Catch: all -> 0x0090
                r5._responsesBuffer = r0     // Catch: all -> 0x0090
                throw r3     // Catch: all -> 0x0090
            L_0x0090:
                r0 = move-exception
                java.util.concurrent.CountDownLatch r1 = r5._latch
                if (r1 == 0) goto L_0x0098
                r1.countDown()
            L_0x0098:
                goto L_0x009a
            L_0x0099:
                throw r0
            L_0x009a:
                goto L_0x0099
            */
            throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.LocalConnector.Request.run():void");
        }

        public ByteArrayBuffer getResponsesBuffer() {
            return this._responsesBuffer;
        }
    }
}
