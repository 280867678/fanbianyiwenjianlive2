package org.eclipse.jetty.server;

import java.io.IOException;
import org.eclipse.jetty.io.AsyncEndPoint;
import org.eclipse.jetty.io.EndPoint;
import org.eclipse.jetty.io.nio.AsyncConnection;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* loaded from: classes10.dex */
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
        r6 = (org.eclipse.jetty.io.Connection) r17._request.getAttribute("org.eclipse.jetty.io.Connection");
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
        if ((r2 instanceof org.eclipse.jetty.io.nio.SelectChannelEndPoint) != false) goto L_0x0386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0386, code lost:
        ((org.eclipse.jetty.io.nio.SelectChannelEndPoint) r2).getChannel().close();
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
    @Override // org.eclipse.jetty.server.AbstractHttpConnection, org.eclipse.jetty.io.Connection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.eclipse.jetty.io.Connection handle() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 917
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.AsyncHttpConnection.handle():org.eclipse.jetty.io.Connection");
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
