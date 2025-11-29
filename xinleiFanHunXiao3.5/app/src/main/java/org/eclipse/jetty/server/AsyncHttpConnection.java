package org.eclipse.jetty.server;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import org.eclipse.jetty.http.HttpException;
import org.eclipse.jetty.p144io.AsyncEndPoint;
import org.eclipse.jetty.p144io.Connection;
import org.eclipse.jetty.p144io.EndPoint;
import org.eclipse.jetty.p144io.nio.AsyncConnection;
import org.eclipse.jetty.p144io.nio.SelectChannelEndPoint;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* loaded from: classes12.dex */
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

    /* JADX WARN: Can't wrap try/catch for region: R(7:(10:(2:10|(1:12))(2:13|(15:17|170|19|(1:29)|30|(1:32)|33|176|34|(1:38)(1:37)|(1:(5:41|(1:45)|46|(1:50)|51)(1:52))|(2:56|57)|58|183|95))|176|34|(0)|38|(0)|(3:54|56|57)|58|183|95)|170|19|(5:21|23|25|27|29)|30|(0)|33) */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01ec, code lost:
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01f1, code lost:
        if (r12 != false) goto L_0x01f3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01fb, code lost:
        if (r17._response.getStatus() == 101) goto L_0x01fd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01fd, code lost:
        r6 = (org.eclipse.jetty.p144io.Connection) r17._request.getAttribute("org.eclipse.jetty.io.Connection");
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0205, code lost:
        reset();
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x020e, code lost:
        if (r17._generator.isPersistent() == false) goto L_0x0210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0218, code lost:
        org.eclipse.jetty.server.AsyncHttpConnection.LOG.warn("Safety net oshut!!!  IF YOU SEE THIS, PLEASE RAISE BUGZILLA", new java.lang.Object[0]);
        r17._endp.shutdownOutput();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0225, code lost:
        r17._readInterested = false;
        org.eclipse.jetty.server.AsyncHttpConnection.LOG.debug("Disabled read interest while writing response {}", r17._endp);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x024c, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0303, code lost:
        r17._parser.returnBuffers();
        r17._generator.returnBuffers();
        r5 = 1;
        r17._asyncEndp.setCheckForIdle(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0314, code lost:
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0317, code lost:
        r17._total_no_progress += r5;
        r4 = org.eclipse.jetty.server.AsyncHttpConnection.NO_PROGRESS_INFO;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x031e, code lost:
        if (r4 > 0) goto L_0x0320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0320, code lost:
        r5 = r17._total_no_progress;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0324, code lost:
        if ((r5 % r4) == 0) goto L_0x0326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x032c, code lost:
        org.eclipse.jetty.server.AsyncHttpConnection.LOG.info("EndPoint making no progress: " + r17._total_no_progress + com.slzhibo.library.utils.ConstantUtils.PLACEHOLDER_STR_ONE + r17._endp + com.slzhibo.library.utils.ConstantUtils.PLACEHOLDER_STR_ONE + r17, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0352, code lost:
        r2 = org.eclipse.jetty.server.AsyncHttpConnection.NO_PROGRESS_CLOSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0354, code lost:
        if (r2 > 0) goto L_0x0356;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x035a, code lost:
        org.eclipse.jetty.server.AsyncHttpConnection.LOG.warn("Closing EndPoint making no progress: " + r17._total_no_progress + com.slzhibo.library.utils.ConstantUtils.PLACEHOLDER_STR_ONE + r17._endp + com.slzhibo.library.utils.ConstantUtils.PLACEHOLDER_STR_ONE + r17, new java.lang.Object[0]);
        r2 = r17._endp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0384, code lost:
        if ((r2 instanceof org.eclipse.jetty.p144io.nio.SelectChannelEndPoint) != false) goto L_0x0386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0386, code lost:
        ((org.eclipse.jetty.p144io.nio.SelectChannelEndPoint) r2).getChannel().close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0390, code lost:
        r17._total_no_progress = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0103, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0111, code lost:
        if (org.eclipse.jetty.server.AsyncHttpConnection.LOG.isDebugEnabled() != false) goto L_0x0113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0113, code lost:
        org.eclipse.jetty.server.AsyncHttpConnection.LOG.debug("uri=" + r17._uri, new java.lang.Object[0]);
        org.eclipse.jetty.server.AsyncHttpConnection.LOG.debug("fields=" + r17._requestFields, new java.lang.Object[0]);
        org.eclipse.jetty.server.AsyncHttpConnection.LOG.debug(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014c, code lost:
        r17._generator.sendError(r0.getStatus(), r0.getReason(), null, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x015b, code lost:
        r9 = r13 | true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015d, code lost:
        r0 = r17._parser.isComplete();
        r10 = r17._generator.isComplete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0169, code lost:
        if (r0 == false) goto L_0x016f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x016d, code lost:
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x016f, code lost:
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0170, code lost:
        if (r0 != false) goto L_0x0172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0172, code lost:
        if (r10 != false) goto L_0x0174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x017c, code lost:
        if (r17._response.getStatus() == 101) goto L_0x017e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0188, code lost:
        r12 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0189, code lost:
        reset();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0192, code lost:
        if (r17._generator.isPersistent() == false) goto L_0x0194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x019c, code lost:
        org.eclipse.jetty.server.AsyncHttpConnection.LOG.warn("Safety net oshut!!!  IF YOU SEE THIS, PLEASE RAISE BUGZILLA", new java.lang.Object[0]);
        r17._endp.shutdownOutput();
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a9, code lost:
        r17._readInterested = false;
        org.eclipse.jetty.server.AsyncHttpConnection.LOG.debug("Disabled read interest while writing response {}", r17._endp);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01b7, code lost:
        if (r13 != false) goto L_0x01d1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01c5, code lost:
        org.eclipse.jetty.server.AsyncHttpConnection.LOG.debug("suspended {}", r17);
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01d1, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01d2, code lost:
        r13 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01d6, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01d7, code lost:
        r15 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1  */
    /* JADX WARN: Type inference failed for: r0v49, types: [org.eclipse.jetty.io.Connection] */
    /* JADX WARN: Type inference failed for: r0v81, types: [org.eclipse.jetty.io.Connection] */
    /* JADX WARN: Unknown variable types count: 2 */
    @Override // org.eclipse.jetty.server.AbstractHttpConnection, org.eclipse.jetty.p144io.Connection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Connection handle() throws IOException {
        boolean z;
        AbstractHttpConnection abstractHttpConnection;
        Throwable th;
        int i;
        int i2;
        Throwable th2;
        boolean isComplete;
        boolean z2;
        ?? r0;
        int i3 = 1;
        try {
            AbstractHttpConnection.setCurrentConnection(this);
            this._asyncEndp.setCheckForIdle(false);
            AsyncHttpConnection asyncHttpConnection = this;
            boolean z3 = true;
            boolean z4 = false;
            while (z3 && asyncHttpConnection == this) {
                try {
                } catch (HttpException e) {
                    HttpException e2 = e;
                } catch (Throwable th3) {
                    th2 = th3;
                    z3 = false;
                }
                try {
                    try {
                        if (this._request._async.isAsync()) {
                            if (this._request._async.isDispatchable()) {
                                handleRequest();
                            }
                        } else if (!this._parser.isComplete() && this._parser.parseAvailable()) {
                            z3 = true;
                            if (this._generator.isCommitted() && !this._generator.isComplete() && !this._endp.isOutputShutdown() && !this._request.getAsyncContinuation().isAsyncStarted() && this._generator.flushBuffer() > 0) {
                                z3 = true;
                            }
                            this._endp.flush();
                            if (this._asyncEndp.hasProgressed()) {
                                z3 = true;
                            }
                            z4 |= z3;
                            isComplete = this._parser.isComplete();
                            boolean isComplete2 = this._generator.isComplete();
                            z2 = !isComplete && isComplete2;
                            if (isComplete) {
                                if (isComplete2) {
                                    if (this._response.getStatus() == 101 && (r0 = (Connection) this._request.getAttribute("org.eclipse.jetty.io.Connection")) != 0) {
                                        asyncHttpConnection = r0;
                                    }
                                    reset();
                                    if (!this._generator.isPersistent() && !this._endp.isOutputShutdown()) {
                                        LOG.warn("Safety net oshut!!!  IF YOU SEE THIS, PLEASE RAISE BUGZILLA", new Object[0]);
                                        this._endp.shutdownOutput();
                                    }
                                    z3 = true;
                                } else {
                                    this._readInterested = false;
                                    Logger logger = LOG;
                                    Object[] objArr = new Object[i3];
                                    objArr[0] = this._endp;
                                    logger.debug("Disabled read interest while writing response {}", objArr);
                                }
                            }
                            if (!z2 && this._request.getAsyncContinuation().isAsyncStarted()) {
                                Logger logger2 = LOG;
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = this;
                                logger2.debug("suspended {}", objArr2);
                                z3 = false;
                            }
                            i3 = 1;
                        }
                        isComplete = this._parser.isComplete();
                        boolean isComplete22 = this._generator.isComplete();
                        if (!isComplete) {
                        }
                        if (isComplete) {
                        }
                        if (!z2) {
                            Logger logger22 = LOG;
                            Object[] objArr22 = new Object[i3];
                            objArr22[0] = this;
                            logger22.debug("suspended {}", objArr22);
                            z3 = false;
                        }
                        i3 = 1;
                    } catch (Throwable th4) {
                        th = th4;
                        z = z4;
                        abstractHttpConnection = null;
                        AbstractHttpConnection.setCurrentConnection(abstractHttpConnection);
                        if (this._request.getAsyncContinuation().isAsyncStarted()) {
                        }
                        if (z) {
                        }
                        throw th;
                    }
                    if (this._generator.isCommitted()) {
                        z3 = true;
                    }
                    this._endp.flush();
                    if (this._asyncEndp.hasProgressed()) {
                    }
                    z4 |= z3;
                } catch (Throwable th5) {
                    th2 = th5;
                    z = z4 | z3;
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
                    throw th2;
                }
                z3 = false;
            }
            AbstractHttpConnection.setCurrentConnection(null);
            if (!this._request.getAsyncContinuation().isAsyncStarted()) {
                this._parser.returnBuffers();
                this._generator.returnBuffers();
                i = 1;
                this._asyncEndp.setCheckForIdle(true);
            } else {
                i = 1;
            }
            if (z4) {
                this._total_no_progress = 0;
            } else {
                this._total_no_progress += i;
                int i4 = NO_PROGRESS_INFO;
                if (i4 > 0) {
                    int i5 = this._total_no_progress;
                    if (i5 % i4 == 0 && ((i2 = NO_PROGRESS_CLOSE) <= 0 || i5 < i2)) {
                        LOG.info("EndPoint making no progress: " + this._total_no_progress + ConstantUtils.PLACEHOLDER_STR_ONE + this._endp + ConstantUtils.PLACEHOLDER_STR_ONE + this, new Object[0]);
                    }
                }
                int i6 = NO_PROGRESS_CLOSE;
                if (i6 > 0 && this._total_no_progress == i6) {
                    LOG.warn("Closing EndPoint making no progress: " + this._total_no_progress + ConstantUtils.PLACEHOLDER_STR_ONE + this._endp + ConstantUtils.PLACEHOLDER_STR_ONE + this, new Object[0]);
                    EndPoint endPoint = this._endp;
                    if (endPoint instanceof SelectChannelEndPoint) {
                        ((SelectChannelEndPoint) endPoint).getChannel().close();
                    }
                }
            }
            return asyncHttpConnection;
        } catch (Throwable th6) {
            th = th6;
            abstractHttpConnection = null;
            z = false;
        }
    }

    @Override // org.eclipse.jetty.p144io.nio.AsyncConnection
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

    @Override // org.eclipse.jetty.server.AbstractHttpConnection, org.eclipse.jetty.p144io.Connection
    public boolean isSuspended() {
        return !this._readInterested || super.isSuspended();
    }
}
