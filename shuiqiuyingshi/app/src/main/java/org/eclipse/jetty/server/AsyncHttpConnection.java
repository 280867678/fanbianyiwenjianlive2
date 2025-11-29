package org.eclipse.jetty.server;

import java.io.IOException;
import org.eclipse.jetty.http.HttpException;
import org.eclipse.jetty.io.AsyncEndPoint;
import org.eclipse.jetty.io.Connection;
import org.eclipse.jetty.io.EndPoint;
import org.eclipse.jetty.io.nio.AsyncConnection;
import org.eclipse.jetty.io.nio.SelectChannelEndPoint;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* loaded from: classes5.dex */
public class AsyncHttpConnection extends AbstractHttpConnection implements AsyncConnection {
    private final AsyncEndPoint _asyncEndp;
    private boolean _readInterested = true;
    private int _total_no_progress;
    private static final int NO_PROGRESS_INFO = Integer.getInteger("org.mortbay.jetty.NO_PROGRESS_INFO", 100).intValue();
    private static final int NO_PROGRESS_CLOSE = Integer.getInteger("org.mortbay.jetty.NO_PROGRESS_CLOSE", 200).intValue();
    private static final Logger LOG = Log.getLogger(AsyncHttpConnection.class);

    public AsyncHttpConnection(Connector connector, EndPoint endPoint, Server server) {
        super(connector, endPoint, server);
        this._asyncEndp = (AsyncEndPoint) endPoint;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:(2:11|(1:13))(2:143|(15:147|15|16|(1:26)|27|(1:29)|30|31|32|(1:58)(1:35)|(1:(5:38|(1:42)|43|(1:47)|48)(1:49))|(2:53|54)|55|56|57))|15|16|(5:18|20|22|24|26)|27|(0)|30|31|32|(0)|58|(0)|(3:51|53|54)|55|56|57) */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x017e, code lost:
        r12 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x017f, code lost:
        reset();
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0188, code lost:
        if (r17._generator.isPersistent() == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0192, code lost:
        r9.warn("Safety net oshut!!!  IF YOU SEE THIS, PLEASE RAISE BUGZILLA", new java.lang.Object[0]);
        r17._endp.shutdownOutput();
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x019e, code lost:
        r17._readInterested = false;
        r9.debug("Disabled read interest while writing response {}", r17._endp);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01ab, code lost:
        if (r11 != false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01b9, code lost:
        r9.debug("suspended {}", r17);
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01c4, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0165, code lost:
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01c9, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01ca, code lost:
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01de, code lost:
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01e3, code lost:
        if (r10 != false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01ed, code lost:
        if (r17._response.getStatus() == 101) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01ef, code lost:
        r6 = (org.eclipse.jetty.io.Connection) r17._request.getAttribute("org.eclipse.jetty.io.Connection");
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x01f7, code lost:
        reset();
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0200, code lost:
        if (r17._generator.isPersistent() == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x020a, code lost:
        org.eclipse.jetty.server.AsyncHttpConnection.LOG.warn("Safety net oshut!!!  IF YOU SEE THIS, PLEASE RAISE BUGZILLA", new java.lang.Object[0]);
        r17._endp.shutdownOutput();
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0218, code lost:
        r17._readInterested = false;
        org.eclipse.jetty.server.AsyncHttpConnection.LOG.debug("Disabled read interest while writing response {}", r17._endp);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00ff, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0107, code lost:
        r9 = org.eclipse.jetty.server.AsyncHttpConnection.LOG;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x010d, code lost:
        if (r9.isDebugEnabled() != false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x010f, code lost:
        r9.debug("uri=" + r17._uri, new java.lang.Object[r11]);
        r9.debug("fields=" + r17._requestFields, new java.lang.Object[r11]);
        r9.debug(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0142, code lost:
        r17._generator.sendError(r0.getStatus(), r0.getReason(), null, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0151, code lost:
        r13 = r13 | true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0153, code lost:
        r0 = r17._parser.isComplete();
        r10 = r17._generator.isComplete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x015f, code lost:
        if (r0 == false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0163, code lost:
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0166, code lost:
        if (r0 != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0168, code lost:
        if (r10 != false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0172, code lost:
        if (r17._response.getStatus() == 101) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Type inference failed for: r0v46, types: [org.eclipse.jetty.io.Connection] */
    /* JADX WARN: Type inference failed for: r0v81, types: [org.eclipse.jetty.io.Connection] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v9 */
    @Override // org.eclipse.jetty.server.AbstractHttpConnection, org.eclipse.jetty.io.Connection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Connection handle() throws IOException {
        AbstractHttpConnection abstractHttpConnection;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean isComplete;
        boolean z3;
        ?? r0;
        int i5 = 1;
        int i6 = 0;
        try {
            setCurrentConnection(this);
            this._asyncEndp.setCheckForIdle(false);
            AsyncHttpConnection asyncHttpConnection = this;
            boolean z4 = true;
            z = false;
            while (z4 && asyncHttpConnection == this) {
                try {
                } catch (HttpException e) {
                    e = e;
                } catch (Throwable th) {
                    th = th;
                    z2 = false;
                }
                try {
                    try {
                        if (this._request._async.isAsync()) {
                            if (this._request._async.isDispatchable()) {
                                handleRequest();
                            }
                        } else if (!this._parser.isComplete() && this._parser.parseAvailable()) {
                            z2 = true;
                            if (this._generator.isCommitted() && !this._generator.isComplete() && !this._endp.isOutputShutdown() && !this._request.getAsyncContinuation().isAsyncStarted() && this._generator.flushBuffer() > 0) {
                                z2 = true;
                            }
                            this._endp.flush();
                            if (this._asyncEndp.hasProgressed()) {
                                z2 = true;
                            }
                            z |= z2;
                            isComplete = this._parser.isComplete();
                            boolean isComplete2 = this._generator.isComplete();
                            z3 = !isComplete && isComplete2;
                            if (isComplete) {
                                if (isComplete2) {
                                    if (this._response.getStatus() == 101 && (r0 = (Connection) this._request.getAttribute("org.eclipse.jetty.io.Connection")) != 0) {
                                        asyncHttpConnection = r0;
                                    }
                                    reset();
                                    if (!this._generator.isPersistent() && !this._endp.isOutputShutdown()) {
                                        LOG.warn("Safety net oshut!!!  IF YOU SEE THIS, PLEASE RAISE BUGZILLA", new Object[i6]);
                                        this._endp.shutdownOutput();
                                    }
                                    z2 = true;
                                } else {
                                    this._readInterested = i6;
                                    Logger logger = LOG;
                                    Object[] objArr = new Object[i5];
                                    objArr[i6] = this._endp;
                                    logger.debug("Disabled read interest while writing response {}", objArr);
                                }
                            }
                            if (!z3 && this._request.getAsyncContinuation().isAsyncStarted()) {
                                Logger logger2 = LOG;
                                Object[] objArr2 = new Object[i5];
                                objArr2[i6] = this;
                                logger2.debug("suspended {}", objArr2);
                                z2 = false;
                            }
                            z4 = z2;
                            i5 = 1;
                            i6 = 0;
                        }
                        isComplete = this._parser.isComplete();
                        boolean isComplete22 = this._generator.isComplete();
                        if (!isComplete) {
                        }
                        if (isComplete) {
                        }
                        if (!z3) {
                            Logger logger22 = LOG;
                            Object[] objArr22 = new Object[i5];
                            objArr22[i6] = this;
                            logger22.debug("suspended {}", objArr22);
                            z2 = false;
                        }
                        z4 = z2;
                        i5 = 1;
                        i6 = 0;
                    } catch (Throwable th2) {
                        th = th2;
                        abstractHttpConnection = null;
                        setCurrentConnection(abstractHttpConnection);
                        if (!this._request.getAsyncContinuation().isAsyncStarted()) {
                            this._parser.returnBuffers();
                            this._generator.returnBuffers();
                            i = 1;
                            this._asyncEndp.setCheckForIdle(true);
                        } else {
                            i = 1;
                        }
                        if (z) {
                            this._total_no_progress = 0;
                        } else {
                            int i7 = this._total_no_progress + i;
                            this._total_no_progress = i7;
                            int i8 = NO_PROGRESS_INFO;
                            if (i8 > 0 && i7 % i8 == 0 && ((i2 = NO_PROGRESS_CLOSE) <= 0 || i7 < i2)) {
                                Logger logger3 = LOG;
                                logger3.info("EndPoint making no progress: " + this._total_no_progress + " " + this._endp + " " + this, new Object[0]);
                            }
                            int i9 = NO_PROGRESS_CLOSE;
                            if (i9 > 0 && this._total_no_progress == i9) {
                                Logger logger4 = LOG;
                                logger4.warn("Closing EndPoint making no progress: " + this._total_no_progress + " " + this._endp + " " + this, new Object[0]);
                                if (this._endp instanceof SelectChannelEndPoint) {
                                    ((SelectChannelEndPoint) this._endp).getChannel().close();
                                }
                            }
                        }
                        throw th;
                    }
                    if (this._generator.isCommitted()) {
                        z2 = true;
                    }
                    this._endp.flush();
                    if (this._asyncEndp.hasProgressed()) {
                    }
                    z |= z2;
                } catch (Throwable th3) {
                    th = th3;
                    z |= z2;
                    boolean isComplete3 = this._parser.isComplete();
                    boolean isComplete4 = this._generator.isComplete();
                    if (isComplete3) {
                    }
                    boolean z5 = false;
                    if (isComplete3) {
                    }
                    if (!z5) {
                        LOG.debug("suspended {}", this);
                    }
                    throw th;
                }
                z2 = false;
            }
            setCurrentConnection(null);
            if (!this._request.getAsyncContinuation().isAsyncStarted()) {
                this._parser.returnBuffers();
                this._generator.returnBuffers();
                i3 = 1;
                this._asyncEndp.setCheckForIdle(true);
            } else {
                i3 = 1;
            }
            if (z) {
                this._total_no_progress = 0;
            } else {
                int i10 = this._total_no_progress + i3;
                this._total_no_progress = i10;
                int i11 = NO_PROGRESS_INFO;
                if (i11 > 0 && i10 % i11 == 0 && ((i4 = NO_PROGRESS_CLOSE) <= 0 || i10 < i4)) {
                    Logger logger5 = LOG;
                    logger5.info("EndPoint making no progress: " + this._total_no_progress + " " + this._endp + " " + this, new Object[0]);
                }
                int i12 = NO_PROGRESS_CLOSE;
                if (i12 > 0 && this._total_no_progress == i12) {
                    Logger logger6 = LOG;
                    logger6.warn("Closing EndPoint making no progress: " + this._total_no_progress + " " + this._endp + " " + this, new Object[0]);
                    if (this._endp instanceof SelectChannelEndPoint) {
                        ((SelectChannelEndPoint) this._endp).getChannel().close();
                    }
                }
            }
            return asyncHttpConnection;
        } catch (Throwable th4) {
            th = th4;
            abstractHttpConnection = null;
            z = false;
        }
    }

    @Override // org.eclipse.jetty.io.nio.AsyncConnection
    public void onInputShutdown() throws IOException {
        if (this._generator.isIdle() && !this._request.getAsyncContinuation().isSuspended()) {
            this._endp.close();
        }
        if (this._parser.isIdle()) {
            this._parser.setPersistent(false);
        }
    }

    @Override // org.eclipse.jetty.server.AbstractHttpConnection
    public void reset() {
        this._readInterested = true;
        LOG.debug("Enabled read interest {}", this._endp);
        super.reset();
    }

    @Override // org.eclipse.jetty.server.AbstractHttpConnection, org.eclipse.jetty.io.Connection
    public boolean isSuspended() {
        return !this._readInterested || super.isSuspended();
    }
}
