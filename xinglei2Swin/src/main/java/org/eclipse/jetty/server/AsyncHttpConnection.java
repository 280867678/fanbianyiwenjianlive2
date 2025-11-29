package org.eclipse.jetty.server;

import java.io.IOException;
import org.eclipse.jetty.io.AsyncEndPoint;
import org.eclipse.jetty.io.EndPoint;
import org.eclipse.jetty.io.nio.AsyncConnection;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class AsyncHttpConnection extends AbstractHttpConnection implements AsyncConnection {
    private static final Logger LOG = Log.getLogger(AsyncHttpConnection.class);
    private static final int NO_PROGRESS_CLOSE = Integer.getInteger("org.mortbay.jetty.NO_PROGRESS_CLOSE", 200).intValue();
    private static final int NO_PROGRESS_INFO = Integer.getInteger("org.mortbay.jetty.NO_PROGRESS_INFO", 100).intValue();
    private final AsyncEndPoint _asyncEndp;
    private boolean _readInterested = true;
    private int _total_no_progress;

    public AsyncHttpConnection(Connector connector, EndPoint endPoint, Server server) {
        super(connector, endPoint, server);
        this._asyncEndp = (AsyncEndPoint) endPoint;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.eclipse.jetty.io.Connection handle() throws java.io.IOException {
        /*
        r17 = this;
        r1 = r17;
        r2 = "EndPoint making no progress: ";
        r3 = "Closing EndPoint making no progress: ";
        r4 = "Safety net oshut!!!  IF YOU SEE THIS, PLEASE RAISE BUGZILLA";
        r5 = "suspended {}";
        r6 = "org.eclipse.jetty.io.Connection";
        r7 = "Disabled read interest while writing response {}";
        r8 = " ";
        r10 = 1;
        r11 = 0;
        org.eclipse.jetty.server.AbstractHttpConnection.setCurrentConnection(r17);	 Catch:{ all -> 0x02f1 }
        r0 = r1._asyncEndp;	 Catch:{ all -> 0x02f1 }
        r0.setCheckForIdle(r11);	 Catch:{ all -> 0x02f1 }
        r12 = r1;
        r0 = 1;
        r13 = 0;
    L_0x001d:
        if (r0 == 0) goto L_0x0250;
    L_0x001f:
        if (r12 != r1) goto L_0x0250;
    L_0x0021:
        r14 = 101; // 0x65 float:1.42E-43 double:5.0E-322;
        r0 = r1._request;	 Catch:{ HttpException -> 0x0109, all -> 0x0105 }
        r0 = r0._async;	 Catch:{ HttpException -> 0x0109, all -> 0x0105 }
        r0 = r0.isAsync();	 Catch:{ HttpException -> 0x0109, all -> 0x0105 }
        if (r0 == 0) goto L_0x003b;
    L_0x002d:
        r0 = r1._request;	 Catch:{ HttpException -> 0x0109, all -> 0x0105 }
        r0 = r0._async;	 Catch:{ HttpException -> 0x0109, all -> 0x0105 }
        r0 = r0.isDispatchable();	 Catch:{ HttpException -> 0x0109, all -> 0x0105 }
        if (r0 == 0) goto L_0x004d;
    L_0x0037:
        r17.handleRequest();	 Catch:{ HttpException -> 0x0109, all -> 0x0105 }
        goto L_0x004d;
    L_0x003b:
        r0 = r1._parser;	 Catch:{ HttpException -> 0x0109, all -> 0x0105 }
        r0 = r0.isComplete();	 Catch:{ HttpException -> 0x0109, all -> 0x0105 }
        if (r0 != 0) goto L_0x004d;
    L_0x0043:
        r0 = r1._parser;	 Catch:{ HttpException -> 0x0109, all -> 0x0105 }
        r0 = r0.parseAvailable();	 Catch:{ HttpException -> 0x0109, all -> 0x0105 }
        if (r0 == 0) goto L_0x004d;
    L_0x004b:
        r15 = 1;
        goto L_0x004e;
    L_0x004d:
        r15 = 0;
    L_0x004e:
        r0 = r1._generator;	 Catch:{ HttpException -> 0x0103 }
        r0 = r0.isCommitted();	 Catch:{ HttpException -> 0x0103 }
        if (r0 == 0) goto L_0x007b;
    L_0x0056:
        r0 = r1._generator;	 Catch:{ HttpException -> 0x0103 }
        r0 = r0.isComplete();	 Catch:{ HttpException -> 0x0103 }
        if (r0 != 0) goto L_0x007b;
    L_0x005e:
        r0 = r1._endp;	 Catch:{ HttpException -> 0x0103 }
        r0 = r0.isOutputShutdown();	 Catch:{ HttpException -> 0x0103 }
        if (r0 != 0) goto L_0x007b;
    L_0x0066:
        r0 = r1._request;	 Catch:{ HttpException -> 0x0103 }
        r0 = r0.getAsyncContinuation();	 Catch:{ HttpException -> 0x0103 }
        r0 = r0.isAsyncStarted();	 Catch:{ HttpException -> 0x0103 }
        if (r0 != 0) goto L_0x007b;
    L_0x0072:
        r0 = r1._generator;	 Catch:{ HttpException -> 0x0103 }
        r0 = r0.flushBuffer();	 Catch:{ HttpException -> 0x0103 }
        if (r0 <= 0) goto L_0x007b;
    L_0x007a:
        r15 = 1;
    L_0x007b:
        r0 = r1._endp;	 Catch:{ HttpException -> 0x0103 }
        r0.flush();	 Catch:{ HttpException -> 0x0103 }
        r0 = r1._asyncEndp;	 Catch:{ HttpException -> 0x0103 }
        r0 = r0.hasProgressed();	 Catch:{ HttpException -> 0x0103 }
        if (r0 == 0) goto L_0x0089;
    L_0x0088:
        r15 = 1;
    L_0x0089:
        r13 = r13 | r15;
        r0 = r1._parser;	 Catch:{ all -> 0x00ff }
        r0 = r0.isComplete();	 Catch:{ all -> 0x00ff }
        r9 = r1._generator;	 Catch:{ all -> 0x00ff }
        r9 = r9.isComplete();	 Catch:{ all -> 0x00ff }
        if (r0 == 0) goto L_0x009d;
    L_0x0098:
        if (r9 == 0) goto L_0x009d;
    L_0x009a:
        r16 = 1;
        goto L_0x009f;
    L_0x009d:
        r16 = 0;
    L_0x009f:
        if (r0 == 0) goto L_0x00e4;
    L_0x00a1:
        if (r9 == 0) goto L_0x00d7;
    L_0x00a3:
        r0 = r1._response;	 Catch:{ all -> 0x00ff }
        r0 = r0.getStatus();	 Catch:{ all -> 0x00ff }
        if (r0 != r14) goto L_0x00b6;
    L_0x00ab:
        r0 = r1._request;	 Catch:{ all -> 0x00ff }
        r0 = r0.getAttribute(r6);	 Catch:{ all -> 0x00ff }
        r0 = (org.eclipse.jetty.io.Connection) r0;	 Catch:{ all -> 0x00ff }
        if (r0 == 0) goto L_0x00b6;
    L_0x00b5:
        r12 = r0;
    L_0x00b6:
        r17.reset();	 Catch:{ all -> 0x00ff }
        r0 = r1._generator;	 Catch:{ all -> 0x00ff }
        r0 = r0.isPersistent();	 Catch:{ all -> 0x00ff }
        if (r0 != 0) goto L_0x00d5;
    L_0x00c1:
        r0 = r1._endp;	 Catch:{ all -> 0x00ff }
        r0 = r0.isOutputShutdown();	 Catch:{ all -> 0x00ff }
        if (r0 != 0) goto L_0x00d5;
    L_0x00c9:
        r0 = LOG;	 Catch:{ all -> 0x00ff }
        r9 = new java.lang.Object[r11];	 Catch:{ all -> 0x00ff }
        r0.warn(r4, r9);	 Catch:{ all -> 0x00ff }
        r0 = r1._endp;	 Catch:{ all -> 0x00ff }
        r0.shutdownOutput();	 Catch:{ all -> 0x00ff }
    L_0x00d5:
        r15 = 1;
        goto L_0x00e4;
    L_0x00d7:
        r1._readInterested = r11;	 Catch:{ all -> 0x00ff }
        r0 = LOG;	 Catch:{ all -> 0x00ff }
        r9 = new java.lang.Object[r10];	 Catch:{ all -> 0x00ff }
        r14 = r1._endp;	 Catch:{ all -> 0x00ff }
        r9[r11] = r14;	 Catch:{ all -> 0x00ff }
        r0.debug(r7, r9);	 Catch:{ all -> 0x00ff }
    L_0x00e4:
        if (r16 != 0) goto L_0x00fc;
    L_0x00e6:
        r0 = r1._request;	 Catch:{ all -> 0x00ff }
        r0 = r0.getAsyncContinuation();	 Catch:{ all -> 0x00ff }
        r0 = r0.isAsyncStarted();	 Catch:{ all -> 0x00ff }
        if (r0 == 0) goto L_0x00fc;
    L_0x00f2:
        r0 = LOG;	 Catch:{ all -> 0x00ff }
        r9 = new java.lang.Object[r10];	 Catch:{ all -> 0x00ff }
        r9[r11] = r1;	 Catch:{ all -> 0x00ff }
        r0.debug(r5, r9);	 Catch:{ all -> 0x00ff }
        r15 = 0;
    L_0x00fc:
        r0 = r15;
        goto L_0x01d3;
    L_0x00ff:
        r0 = move-exception;
        r9 = r13;
        goto L_0x024d;
    L_0x0103:
        r0 = move-exception;
        goto L_0x010b;
    L_0x0105:
        r0 = move-exception;
        r15 = 0;
        goto L_0x01da;
    L_0x0109:
        r0 = move-exception;
        r15 = 0;
    L_0x010b:
        r9 = LOG;	 Catch:{ all -> 0x01d9 }
        r9 = r9.isDebugEnabled();	 Catch:{ all -> 0x01d9 }
        if (r9 == 0) goto L_0x014c;
    L_0x0113:
        r9 = LOG;	 Catch:{ all -> 0x01d9 }
        r14 = new java.lang.StringBuilder;	 Catch:{ all -> 0x01d9 }
        r14.<init>();	 Catch:{ all -> 0x01d9 }
        r10 = "uri=";
        r14.append(r10);	 Catch:{ all -> 0x01d9 }
        r10 = r1._uri;	 Catch:{ all -> 0x01d9 }
        r14.append(r10);	 Catch:{ all -> 0x01d9 }
        r10 = r14.toString();	 Catch:{ all -> 0x01d9 }
        r14 = new java.lang.Object[r11];	 Catch:{ all -> 0x01d9 }
        r9.debug(r10, r14);	 Catch:{ all -> 0x01d9 }
        r9 = LOG;	 Catch:{ all -> 0x01d9 }
        r10 = new java.lang.StringBuilder;	 Catch:{ all -> 0x01d9 }
        r10.<init>();	 Catch:{ all -> 0x01d9 }
        r14 = "fields=";
        r10.append(r14);	 Catch:{ all -> 0x01d9 }
        r14 = r1._requestFields;	 Catch:{ all -> 0x01d9 }
        r10.append(r14);	 Catch:{ all -> 0x01d9 }
        r10 = r10.toString();	 Catch:{ all -> 0x01d9 }
        r14 = new java.lang.Object[r11];	 Catch:{ all -> 0x01d9 }
        r9.debug(r10, r14);	 Catch:{ all -> 0x01d9 }
        r9 = LOG;	 Catch:{ all -> 0x01d9 }
        r9.debug(r0);	 Catch:{ all -> 0x01d9 }
    L_0x014c:
        r9 = r1._generator;	 Catch:{ all -> 0x01d6 }
        r10 = r0.getStatus();	 Catch:{ all -> 0x01d6 }
        r0 = r0.getReason();	 Catch:{ all -> 0x01d6 }
        r14 = 0;
        r15 = 1;
        r9.sendError(r10, r0, r14, r15);	 Catch:{ all -> 0x01d6 }
        r9 = r13 | 1;
        r0 = r1._parser;	 Catch:{ all -> 0x024c }
        r0 = r0.isComplete();	 Catch:{ all -> 0x024c }
        r10 = r1._generator;	 Catch:{ all -> 0x024c }
        r10 = r10.isComplete();	 Catch:{ all -> 0x024c }
        if (r0 == 0) goto L_0x016f;
    L_0x016b:
        if (r10 == 0) goto L_0x016f;
    L_0x016d:
        r13 = 1;
        goto L_0x0170;
    L_0x016f:
        r13 = 0;
    L_0x0170:
        if (r0 == 0) goto L_0x01b7;
    L_0x0172:
        if (r10 == 0) goto L_0x01a9;
    L_0x0174:
        r0 = r1._response;	 Catch:{ all -> 0x024c }
        r0 = r0.getStatus();	 Catch:{ all -> 0x024c }
        r10 = 101; // 0x65 float:1.42E-43 double:5.0E-322;
        if (r0 != r10) goto L_0x0189;
    L_0x017e:
        r0 = r1._request;	 Catch:{ all -> 0x024c }
        r0 = r0.getAttribute(r6);	 Catch:{ all -> 0x024c }
        r0 = (org.eclipse.jetty.io.Connection) r0;	 Catch:{ all -> 0x024c }
        if (r0 == 0) goto L_0x0189;
    L_0x0188:
        r12 = r0;
    L_0x0189:
        r17.reset();	 Catch:{ all -> 0x024c }
        r0 = r1._generator;	 Catch:{ all -> 0x024c }
        r0 = r0.isPersistent();	 Catch:{ all -> 0x024c }
        if (r0 != 0) goto L_0x01b7;
    L_0x0194:
        r0 = r1._endp;	 Catch:{ all -> 0x024c }
        r0 = r0.isOutputShutdown();	 Catch:{ all -> 0x024c }
        if (r0 != 0) goto L_0x01b7;
    L_0x019c:
        r0 = LOG;	 Catch:{ all -> 0x024c }
        r10 = new java.lang.Object[r11];	 Catch:{ all -> 0x024c }
        r0.warn(r4, r10);	 Catch:{ all -> 0x024c }
        r0 = r1._endp;	 Catch:{ all -> 0x024c }
        r0.shutdownOutput();	 Catch:{ all -> 0x024c }
        goto L_0x01b7;
    L_0x01a9:
        r1._readInterested = r11;	 Catch:{ all -> 0x024c }
        r0 = LOG;	 Catch:{ all -> 0x024c }
        r10 = 1;
        r14 = new java.lang.Object[r10];	 Catch:{ all -> 0x024c }
        r10 = r1._endp;	 Catch:{ all -> 0x024c }
        r14[r11] = r10;	 Catch:{ all -> 0x024c }
        r0.debug(r7, r14);	 Catch:{ all -> 0x024c }
    L_0x01b7:
        if (r13 != 0) goto L_0x01d1;
    L_0x01b9:
        r0 = r1._request;	 Catch:{ all -> 0x024c }
        r0 = r0.getAsyncContinuation();	 Catch:{ all -> 0x024c }
        r0 = r0.isAsyncStarted();	 Catch:{ all -> 0x024c }
        if (r0 == 0) goto L_0x01d1;
    L_0x01c5:
        r0 = LOG;	 Catch:{ all -> 0x024c }
        r10 = 1;
        r13 = new java.lang.Object[r10];	 Catch:{ all -> 0x024c }
        r13[r11] = r1;	 Catch:{ all -> 0x024c }
        r0.debug(r5, r13);	 Catch:{ all -> 0x024c }
        r0 = 0;
        goto L_0x01d2;
    L_0x01d1:
        r0 = 1;
    L_0x01d2:
        r13 = r9;
    L_0x01d3:
        r10 = 1;
        goto L_0x001d;
    L_0x01d6:
        r0 = move-exception;
        r15 = 1;
        goto L_0x01da;
    L_0x01d9:
        r0 = move-exception;
    L_0x01da:
        r9 = r13 | r15;
        r10 = r1._parser;	 Catch:{ all -> 0x024c }
        r10 = r10.isComplete();	 Catch:{ all -> 0x024c }
        r12 = r1._generator;	 Catch:{ all -> 0x024c }
        r12 = r12.isComplete();	 Catch:{ all -> 0x024c }
        if (r10 == 0) goto L_0x01ee;
    L_0x01ea:
        if (r12 == 0) goto L_0x01ee;
    L_0x01ec:
        r13 = 1;
        goto L_0x01ef;
    L_0x01ee:
        r13 = 0;
    L_0x01ef:
        if (r10 == 0) goto L_0x0233;
    L_0x01f1:
        if (r12 == 0) goto L_0x0225;
    L_0x01f3:
        r7 = r1._response;	 Catch:{ all -> 0x024c }
        r7 = r7.getStatus();	 Catch:{ all -> 0x024c }
        r10 = 101; // 0x65 float:1.42E-43 double:5.0E-322;
        if (r7 != r10) goto L_0x0205;
    L_0x01fd:
        r7 = r1._request;	 Catch:{ all -> 0x024c }
        r6 = r7.getAttribute(r6);	 Catch:{ all -> 0x024c }
        r6 = (org.eclipse.jetty.io.Connection) r6;	 Catch:{ all -> 0x024c }
    L_0x0205:
        r17.reset();	 Catch:{ all -> 0x024c }
        r6 = r1._generator;	 Catch:{ all -> 0x024c }
        r6 = r6.isPersistent();	 Catch:{ all -> 0x024c }
        if (r6 != 0) goto L_0x0233;
    L_0x0210:
        r6 = r1._endp;	 Catch:{ all -> 0x024c }
        r6 = r6.isOutputShutdown();	 Catch:{ all -> 0x024c }
        if (r6 != 0) goto L_0x0233;
    L_0x0218:
        r6 = LOG;	 Catch:{ all -> 0x024c }
        r7 = new java.lang.Object[r11];	 Catch:{ all -> 0x024c }
        r6.warn(r4, r7);	 Catch:{ all -> 0x024c }
        r4 = r1._endp;	 Catch:{ all -> 0x024c }
        r4.shutdownOutput();	 Catch:{ all -> 0x024c }
        goto L_0x0233;
    L_0x0225:
        r1._readInterested = r11;	 Catch:{ all -> 0x024c }
        r4 = LOG;	 Catch:{ all -> 0x024c }
        r6 = 1;
        r10 = new java.lang.Object[r6];	 Catch:{ all -> 0x024c }
        r6 = r1._endp;	 Catch:{ all -> 0x024c }
        r10[r11] = r6;	 Catch:{ all -> 0x024c }
        r4.debug(r7, r10);	 Catch:{ all -> 0x024c }
    L_0x0233:
        if (r13 != 0) goto L_0x024b;
    L_0x0235:
        r4 = r1._request;	 Catch:{ all -> 0x024c }
        r4 = r4.getAsyncContinuation();	 Catch:{ all -> 0x024c }
        r4 = r4.isAsyncStarted();	 Catch:{ all -> 0x024c }
        if (r4 == 0) goto L_0x024b;
    L_0x0241:
        r4 = LOG;	 Catch:{ all -> 0x024c }
        r6 = 1;
        r7 = new java.lang.Object[r6];	 Catch:{ all -> 0x024c }
        r7[r11] = r1;	 Catch:{ all -> 0x024c }
        r4.debug(r5, r7);	 Catch:{ all -> 0x024c }
    L_0x024b:
        throw r0;	 Catch:{ all -> 0x024c }
    L_0x024c:
        r0 = move-exception;
    L_0x024d:
        r4 = 0;
        goto L_0x02f4;
    L_0x0250:
        r4 = 0;
        org.eclipse.jetty.server.AbstractHttpConnection.setCurrentConnection(r4);
        r0 = r1._request;
        r0 = r0.getAsyncContinuation();
        r0 = r0.isAsyncStarted();
        if (r0 != 0) goto L_0x0271;
    L_0x0260:
        r0 = r1._parser;
        r0.returnBuffers();
        r0 = r1._generator;
        r0.returnBuffers();
        r0 = r1._asyncEndp;
        r4 = 1;
        r0.setCheckForIdle(r4);
        goto L_0x0272;
    L_0x0271:
        r4 = 1;
    L_0x0272:
        if (r13 == 0) goto L_0x0278;
    L_0x0274:
        r1._total_no_progress = r11;
        goto L_0x02f0;
    L_0x0278:
        r0 = r1._total_no_progress;
        r0 = r0 + r4;
        r1._total_no_progress = r0;
        r0 = NO_PROGRESS_INFO;
        if (r0 <= 0) goto L_0x02b3;
    L_0x0281:
        r4 = r1._total_no_progress;
        r0 = r4 % r0;
        if (r0 != 0) goto L_0x02b3;
    L_0x0287:
        r0 = NO_PROGRESS_CLOSE;
        if (r0 <= 0) goto L_0x028d;
    L_0x028b:
        if (r4 >= r0) goto L_0x02b3;
    L_0x028d:
        r0 = LOG;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r4.append(r2);
        r2 = r1._total_no_progress;
        r4.append(r2);
        r4.append(r8);
        r2 = r1._endp;
        r4.append(r2);
        r4.append(r8);
        r4.append(r1);
        r2 = r4.toString();
        r4 = new java.lang.Object[r11];
        r0.info(r2, r4);
    L_0x02b3:
        r0 = NO_PROGRESS_CLOSE;
        if (r0 <= 0) goto L_0x02f0;
    L_0x02b7:
        r2 = r1._total_no_progress;
        if (r2 != r0) goto L_0x02f0;
    L_0x02bb:
        r0 = LOG;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r2.append(r3);
        r3 = r1._total_no_progress;
        r2.append(r3);
        r2.append(r8);
        r3 = r1._endp;
        r2.append(r3);
        r2.append(r8);
        r2.append(r1);
        r2 = r2.toString();
        r3 = new java.lang.Object[r11];
        r0.warn(r2, r3);
        r0 = r1._endp;
        r2 = r0 instanceof org.eclipse.jetty.io.nio.SelectChannelEndPoint;
        if (r2 == 0) goto L_0x02f0;
    L_0x02e7:
        r0 = (org.eclipse.jetty.io.nio.SelectChannelEndPoint) r0;
        r0 = r0.getChannel();
        r0.close();
    L_0x02f0:
        return r12;
    L_0x02f1:
        r0 = move-exception;
        r4 = 0;
        r9 = 0;
    L_0x02f4:
        org.eclipse.jetty.server.AbstractHttpConnection.setCurrentConnection(r4);
        r4 = r1._request;
        r4 = r4.getAsyncContinuation();
        r4 = r4.isAsyncStarted();
        if (r4 != 0) goto L_0x0314;
    L_0x0303:
        r4 = r1._parser;
        r4.returnBuffers();
        r4 = r1._generator;
        r4.returnBuffers();
        r4 = r1._asyncEndp;
        r5 = 1;
        r4.setCheckForIdle(r5);
        goto L_0x0315;
    L_0x0314:
        r5 = 1;
    L_0x0315:
        if (r9 != 0) goto L_0x0390;
    L_0x0317:
        r4 = r1._total_no_progress;
        r4 = r4 + r5;
        r1._total_no_progress = r4;
        r4 = NO_PROGRESS_INFO;
        if (r4 <= 0) goto L_0x0352;
    L_0x0320:
        r5 = r1._total_no_progress;
        r4 = r5 % r4;
        if (r4 != 0) goto L_0x0352;
    L_0x0326:
        r4 = NO_PROGRESS_CLOSE;
        if (r4 <= 0) goto L_0x032c;
    L_0x032a:
        if (r5 >= r4) goto L_0x0352;
    L_0x032c:
        r4 = LOG;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r5.append(r2);
        r2 = r1._total_no_progress;
        r5.append(r2);
        r5.append(r8);
        r2 = r1._endp;
        r5.append(r2);
        r5.append(r8);
        r5.append(r1);
        r2 = r5.toString();
        r5 = new java.lang.Object[r11];
        r4.info(r2, r5);
    L_0x0352:
        r2 = NO_PROGRESS_CLOSE;
        if (r2 <= 0) goto L_0x0392;
    L_0x0356:
        r4 = r1._total_no_progress;
        if (r4 != r2) goto L_0x0392;
    L_0x035a:
        r2 = LOG;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r4.append(r3);
        r3 = r1._total_no_progress;
        r4.append(r3);
        r4.append(r8);
        r3 = r1._endp;
        r4.append(r3);
        r4.append(r8);
        r4.append(r1);
        r3 = r4.toString();
        r4 = new java.lang.Object[r11];
        r2.warn(r3, r4);
        r2 = r1._endp;
        r3 = r2 instanceof org.eclipse.jetty.io.nio.SelectChannelEndPoint;
        if (r3 == 0) goto L_0x0392;
    L_0x0386:
        r2 = (org.eclipse.jetty.io.nio.SelectChannelEndPoint) r2;
        r2 = r2.getChannel();
        r2.close();
        goto L_0x0392;
    L_0x0390:
        r1._total_no_progress = r11;
    L_0x0392:
        goto L_0x0394;
    L_0x0393:
        throw r0;
    L_0x0394:
        goto L_0x0393;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.AsyncHttpConnection.handle():org.eclipse.jetty.io.Connection");
    }

    public void onInputShutdown() throws IOException {
        if (this._generator.isIdle() && !this._request.getAsyncContinuation().isSuspended()) {
            this._endp.close();
        }
        if (this._parser.isIdle()) {
            this._parser.setPersistent(false);
        }
    }

    public void reset() {
        this._readInterested = true;
        LOG.debug("Enabled read interest {}", new Object[]{this._endp});
        super.reset();
    }

    public boolean isSuspended() {
        if (this._readInterested) {
            if (!super.isSuspended()) {
                return false;
            }
        }
        return true;
    }
}
