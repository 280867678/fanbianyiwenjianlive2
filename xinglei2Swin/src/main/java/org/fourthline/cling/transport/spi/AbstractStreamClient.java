package org.fourthline.cling.transport.spi;

import java.util.concurrent.Callable;
import java.util.logging.Logger;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.StreamResponseMessage;

public abstract class AbstractStreamClient<C extends StreamClientConfiguration, REQUEST> implements StreamClient<C> {
    private static final Logger log = Logger.getLogger(StreamClient.class.getName());

    protected abstract void abort(REQUEST request);

    protected abstract Callable<StreamResponseMessage> createCallable(StreamRequestMessage streamRequestMessage, REQUEST request);

    protected abstract REQUEST createRequest(StreamRequestMessage streamRequestMessage);

    protected abstract boolean logExecutionException(Throwable th);

    protected void onFinally(REQUEST request) {
    }

    public org.fourthline.cling.model.message.StreamResponseMessage sendRequest(org.fourthline.cling.model.message.StreamRequestMessage r9) throws java.lang.InterruptedException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = log;
        r1 = java.util.logging.Level.FINE;
        r0 = r0.isLoggable(r1);
        if (r0 == 0) goto L_0x0020;
    L_0x000a:
        r0 = log;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Preparing HTTP request: ";
        r1.append(r2);
        r1.append(r9);
        r1 = r1.toString();
        r0.fine(r1);
    L_0x0020:
        r0 = r8.createRequest(r9);
        r1 = 0;
        if (r0 != 0) goto L_0x0028;
    L_0x0027:
        return r1;
    L_0x0028:
        r2 = r8.createCallable(r9, r0);
        r3 = java.lang.System.currentTimeMillis();
        r5 = r8.getConfiguration();
        r5 = r5.getRequestExecutorService();
        r2 = r5.submit(r2);
        r5 = log;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r6 = java.util.logging.Level.FINE;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r5 = r5.isLoggable(r6);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        if (r5 == 0) goto L_0x006c;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
    L_0x0046:
        r5 = log;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r6 = new java.lang.StringBuilder;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r6.<init>();	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r7 = "Waiting ";	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r6.append(r7);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r7 = r8.getConfiguration();	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r7 = r7.getTimeoutSeconds();	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r6.append(r7);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r7 = " seconds for HTTP request to complete: ";	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r6.append(r7);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r6.append(r9);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r6 = r6.toString();	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r5.fine(r6);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
    L_0x006c:
        r5 = r8.getConfiguration();	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r5 = r5.getTimeoutSeconds();	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r5 = (long) r5;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r7 = java.util.concurrent.TimeUnit.SECONDS;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r2 = r2.get(r5, r7);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r2 = (org.fourthline.cling.model.message.StreamResponseMessage) r2;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r5 = java.lang.System.currentTimeMillis();	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r5 = r5 - r3;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r3 = log;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r4 = java.util.logging.Level.FINEST;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r3 = r3.isLoggable(r4);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        if (r3 == 0) goto L_0x00aa;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
    L_0x008c:
        r3 = log;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r4 = new java.lang.StringBuilder;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r4.<init>();	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r7 = "Got HTTP response in ";	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r4.append(r7);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r4.append(r5);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r7 = "ms: ";	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r4.append(r7);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r4.append(r9);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r4 = r4.toString();	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r3.finest(r4);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
    L_0x00aa:
        r3 = r8.getConfiguration();	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r3 = r3.getLogWarningSeconds();	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        if (r3 <= 0) goto L_0x00e1;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
    L_0x00b4:
        r3 = r8.getConfiguration();	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r3 = r3.getLogWarningSeconds();	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r3 = r3 * 1000;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r3 = (long) r3;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1));	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        if (r7 <= 0) goto L_0x00e1;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
    L_0x00c3:
        r3 = log;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r4 = new java.lang.StringBuilder;	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r4.<init>();	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r7 = "HTTP request took a long time (";	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r4.append(r7);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r4.append(r5);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r5 = "ms): ";	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r4.append(r5);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r4.append(r9);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r4 = r4.toString();	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
        r3.warning(r4);	 Catch:{ InterruptedException -> 0x0140, TimeoutException -> 0x0113, ExecutionException -> 0x00e8 }
    L_0x00e1:
        r8.onFinally(r0);
        return r2;
    L_0x00e5:
        r9 = move-exception;
        goto L_0x016b;
    L_0x00e8:
        r2 = move-exception;
        r2 = r2.getCause();	 Catch:{ all -> 0x00e5 }
        r3 = r8.logExecutionException(r2);	 Catch:{ all -> 0x00e5 }
        if (r3 != 0) goto L_0x010f;	 Catch:{ all -> 0x00e5 }
    L_0x00f3:
        r3 = log;	 Catch:{ all -> 0x00e5 }
        r4 = java.util.logging.Level.WARNING;	 Catch:{ all -> 0x00e5 }
        r5 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00e5 }
        r5.<init>();	 Catch:{ all -> 0x00e5 }
        r6 = "HTTP request failed: ";	 Catch:{ all -> 0x00e5 }
        r5.append(r6);	 Catch:{ all -> 0x00e5 }
        r5.append(r9);	 Catch:{ all -> 0x00e5 }
        r9 = r5.toString();	 Catch:{ all -> 0x00e5 }
        r2 = org.seamless.util.Exceptions.unwrap(r2);	 Catch:{ all -> 0x00e5 }
        r3.log(r4, r9, r2);	 Catch:{ all -> 0x00e5 }
    L_0x010f:
        r8.onFinally(r0);
        return r1;
    L_0x0113:
        r2 = log;	 Catch:{ all -> 0x00e5 }
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00e5 }
        r3.<init>();	 Catch:{ all -> 0x00e5 }
        r4 = "Timeout of ";	 Catch:{ all -> 0x00e5 }
        r3.append(r4);	 Catch:{ all -> 0x00e5 }
        r4 = r8.getConfiguration();	 Catch:{ all -> 0x00e5 }
        r4 = r4.getTimeoutSeconds();	 Catch:{ all -> 0x00e5 }
        r3.append(r4);	 Catch:{ all -> 0x00e5 }
        r4 = " seconds while waiting for HTTP request to complete, aborting: ";	 Catch:{ all -> 0x00e5 }
        r3.append(r4);	 Catch:{ all -> 0x00e5 }
        r3.append(r9);	 Catch:{ all -> 0x00e5 }
        r9 = r3.toString();	 Catch:{ all -> 0x00e5 }
        r2.info(r9);	 Catch:{ all -> 0x00e5 }
        r8.abort(r0);	 Catch:{ all -> 0x00e5 }
        r8.onFinally(r0);
        return r1;
    L_0x0140:
        r1 = log;	 Catch:{ all -> 0x00e5 }
        r2 = java.util.logging.Level.FINE;	 Catch:{ all -> 0x00e5 }
        r1 = r1.isLoggable(r2);	 Catch:{ all -> 0x00e5 }
        if (r1 == 0) goto L_0x0160;	 Catch:{ all -> 0x00e5 }
    L_0x014a:
        r1 = log;	 Catch:{ all -> 0x00e5 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00e5 }
        r2.<init>();	 Catch:{ all -> 0x00e5 }
        r3 = "Interruption, aborting request: ";	 Catch:{ all -> 0x00e5 }
        r2.append(r3);	 Catch:{ all -> 0x00e5 }
        r2.append(r9);	 Catch:{ all -> 0x00e5 }
        r9 = r2.toString();	 Catch:{ all -> 0x00e5 }
        r1.fine(r9);	 Catch:{ all -> 0x00e5 }
    L_0x0160:
        r8.abort(r0);	 Catch:{ all -> 0x00e5 }
        r9 = new java.lang.InterruptedException;	 Catch:{ all -> 0x00e5 }
        r1 = "HTTP request interrupted and aborted";	 Catch:{ all -> 0x00e5 }
        r9.<init>(r1);	 Catch:{ all -> 0x00e5 }
        throw r9;	 Catch:{ all -> 0x00e5 }
    L_0x016b:
        r8.onFinally(r0);
        throw r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.transport.spi.AbstractStreamClient.sendRequest(org.fourthline.cling.model.message.StreamRequestMessage):org.fourthline.cling.model.message.StreamResponseMessage");
    }
}
