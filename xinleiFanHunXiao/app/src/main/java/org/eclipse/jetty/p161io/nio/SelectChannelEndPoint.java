package org.eclipse.jetty.p161io.nio;

import java.io.IOException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.Locale;
import org.apache.commons.cli.HelpFormatter;
import org.eclipse.jetty.p161io.AsyncEndPoint;
import org.eclipse.jetty.p161io.Buffer;
import org.eclipse.jetty.p161io.ConnectedEndPoint;
import org.eclipse.jetty.p161io.Connection;
import org.eclipse.jetty.p161io.EofException;
import org.eclipse.jetty.p161io.nio.SelectorManager;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.thread.Timeout;

/* renamed from: org.eclipse.jetty.io.nio.SelectChannelEndPoint */
/* loaded from: classes6.dex */
public class SelectChannelEndPoint extends ChannelEndPoint implements AsyncEndPoint, ConnectedEndPoint {
    public static final Logger LOG = Log.getLogger("org.eclipse.jetty.io.nio");
    private static final int STATE_ASYNC = 2;
    private static final int STATE_DISPATCHED = 1;
    private static final int STATE_NEEDS_DISPATCH = -1;
    private static final int STATE_UNDISPATCHED = 0;
    private volatile boolean _checkIdle;
    private volatile AsyncConnection _connection;
    private volatile long _idleTimestamp;
    private int _interestOps;
    private boolean _ishut;
    private SelectionKey _key;
    private final SelectorManager _manager;
    private boolean _readBlocked;
    private final SelectorManager.SelectSet _selectSet;
    private boolean _writeBlocked;
    private final boolean WORK_AROUND_JVM_BUG_6346658 = System.getProperty("os.name").toLowerCase(Locale.ENGLISH).contains("win");
    private final Runnable _handler = new Runnable() { // from class: org.eclipse.jetty.io.nio.SelectChannelEndPoint.1
        @Override // java.lang.Runnable
        public void run() {
            SelectChannelEndPoint.this.handle();
        }
    };
    private volatile boolean _writable = true;
    private int _state = 0;
    private boolean _onIdle = false;
    private boolean _open = true;

    @Override // org.eclipse.jetty.p161io.AsyncEndPoint
    public boolean hasProgressed() {
        return false;
    }

    public SelectChannelEndPoint(SocketChannel socketChannel, SelectorManager.SelectSet selectSet, SelectionKey selectionKey, int i) throws IOException {
        super(socketChannel, i);
        this._manager = selectSet.getManager();
        this._selectSet = selectSet;
        this._key = selectionKey;
        setCheckForIdle(true);
    }

    public SelectionKey getSelectionKey() {
        SelectionKey selectionKey;
        synchronized (this) {
            selectionKey = this._key;
        }
        return selectionKey;
    }

    public SelectorManager getSelectManager() {
        return this._manager;
    }

    @Override // org.eclipse.jetty.p161io.ConnectedEndPoint
    public Connection getConnection() {
        return this._connection;
    }

    @Override // org.eclipse.jetty.p161io.ConnectedEndPoint
    public void setConnection(Connection connection) {
        AsyncConnection asyncConnection = this._connection;
        this._connection = (AsyncConnection) connection;
        if (asyncConnection != null && asyncConnection != this._connection) {
            this._manager.endPointUpgraded(this, asyncConnection);
        }
    }

    public long getIdleTimestamp() {
        return this._idleTimestamp;
    }

    public void schedule() {
        synchronized (this) {
            if (this._key != null && this._key.isValid()) {
                if (!this._readBlocked && !this._writeBlocked) {
                    if ((this._key.readyOps() & 4) == 4 && (this._key.interestOps() & 4) == 4) {
                        this._interestOps = this._key.interestOps() & (-5);
                        this._key.interestOps(this._interestOps);
                        this._writable = true;
                    }
                    if (this._state >= 1) {
                        this._key.interestOps(0);
                    } else {
                        dispatch();
                        if (this._state >= 1 && !this._selectSet.getManager().isDeferringInterestedOps0()) {
                            this._key.interestOps(0);
                        }
                    }
                    return;
                }
                if (this._readBlocked && this._key.isReadable()) {
                    this._readBlocked = false;
                }
                if (this._writeBlocked && this._key.isWritable()) {
                    this._writeBlocked = false;
                }
                notifyAll();
                this._key.interestOps(0);
                if (this._state < 1) {
                    updateKey();
                }
                return;
            }
            this._readBlocked = false;
            this._writeBlocked = false;
            notifyAll();
        }
    }

    @Override // org.eclipse.jetty.p161io.AsyncEndPoint
    public void asyncDispatch() {
        synchronized (this) {
            int i = this._state;
            if (i == -1 || i == 0) {
                dispatch();
            } else if (i == 1 || i == 2) {
                this._state = 2;
            }
        }
    }

    @Override // org.eclipse.jetty.p161io.AsyncEndPoint
    public void dispatch() {
        synchronized (this) {
            if (this._state <= 0) {
                if (this._onIdle) {
                    this._state = -1;
                } else {
                    this._state = 1;
                    if (!this._manager.dispatch(this._handler)) {
                        this._state = -1;
                        Logger logger = LOG;
                        logger.warn("Dispatched Failed! " + this + " to " + this._manager, new Object[0]);
                        updateKey();
                    }
                }
            }
        }
    }

    protected boolean undispatch() {
        synchronized (this) {
            if (this._state != 2) {
                this._state = 0;
                updateKey();
                return true;
            }
            this._state = 1;
            return false;
        }
    }

    @Override // org.eclipse.jetty.p161io.AsyncEndPoint
    public void cancelTimeout(Timeout.Task task) {
        getSelectSet().cancelTimeout(task);
    }

    @Override // org.eclipse.jetty.p161io.AsyncEndPoint
    public void scheduleTimeout(Timeout.Task task, long j) {
        getSelectSet().scheduleTimeout(task, j);
    }

    @Override // org.eclipse.jetty.p161io.AsyncEndPoint
    public void setCheckForIdle(boolean z) {
        if (z) {
            this._idleTimestamp = System.currentTimeMillis();
            this._checkIdle = true;
            return;
        }
        this._checkIdle = false;
    }

    @Override // org.eclipse.jetty.p161io.AsyncEndPoint
    public boolean isCheckForIdle() {
        return this._checkIdle;
    }

    protected void notIdle() {
        this._idleTimestamp = System.currentTimeMillis();
    }

    public void checkIdleTimestamp(long j) {
        if (isCheckForIdle() && this._maxIdleTime > 0) {
            final long j2 = j - this._idleTimestamp;
            if (j2 > this._maxIdleTime) {
                setCheckForIdle(false);
                this._manager.dispatch(new Runnable() { // from class: org.eclipse.jetty.io.nio.SelectChannelEndPoint.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            SelectChannelEndPoint.this.onIdleExpired(j2);
                        } finally {
                            SelectChannelEndPoint.this.setCheckForIdle(true);
                        }
                    }
                });
            }
        }
    }

    @Override // org.eclipse.jetty.p161io.AsyncEndPoint
    public void onIdleExpired(long j) {
        try {
            synchronized (this) {
                this._onIdle = true;
            }
            if (this._maxIdleTime > 0 && System.currentTimeMillis() - this._idleTimestamp > this._maxIdleTime) {
                this._connection.onIdleExpired(j);
            }
            synchronized (this) {
                this._onIdle = false;
                if (this._state == -1) {
                    dispatch();
                }
            }
        } catch (Throwable th) {
            synchronized (this) {
                this._onIdle = false;
                if (this._state == -1) {
                    dispatch();
                }
                throw th;
            }
        }
    }

    @Override // org.eclipse.jetty.p161io.nio.ChannelEndPoint, org.eclipse.jetty.p161io.EndPoint
    public int fill(Buffer buffer) throws IOException {
        int fill = super.fill(buffer);
        if (fill > 0) {
            notIdle();
        }
        return fill;
    }

    @Override // org.eclipse.jetty.p161io.nio.ChannelEndPoint, org.eclipse.jetty.p161io.EndPoint
    public int flush(Buffer buffer, Buffer buffer2, Buffer buffer3) throws IOException {
        int flush = super.flush(buffer, buffer2, buffer3);
        if (flush == 0 && ((buffer != null && buffer.hasContent()) || ((buffer2 != null && buffer2.hasContent()) || (buffer3 != null && buffer3.hasContent())))) {
            synchronized (this) {
                this._writable = false;
                if (this._state < 1) {
                    updateKey();
                }
            }
        } else if (flush > 0) {
            this._writable = true;
            notIdle();
        }
        return flush;
    }

    @Override // org.eclipse.jetty.p161io.nio.ChannelEndPoint, org.eclipse.jetty.p161io.EndPoint
    public int flush(Buffer buffer) throws IOException {
        int flush = super.flush(buffer);
        if (flush == 0 && buffer != null && buffer.hasContent()) {
            synchronized (this) {
                this._writable = false;
                if (this._state < 1) {
                    updateKey();
                }
            }
        } else if (flush > 0) {
            this._writable = true;
            notIdle();
        }
        return flush;
    }

    /* JADX WARN: Finally extract failed */
    @Override // org.eclipse.jetty.p161io.nio.ChannelEndPoint, org.eclipse.jetty.p161io.EndPoint
    public boolean blockReadable(long j) throws IOException {
        SelectorManager.SelectSet selectSet;
        synchronized (this) {
            if (!isInputShutdown()) {
                long now = this._selectSet.getNow();
                long j2 = now + j;
                boolean isCheckForIdle = isCheckForIdle();
                setCheckForIdle(true);
                this._readBlocked = true;
                while (!isInputShutdown() && this._readBlocked) {
                    try {
                        try {
                            updateKey();
                            wait(j > 0 ? j2 - now : 10000L);
                            selectSet = this._selectSet;
                        } catch (InterruptedException e) {
                            LOG.warn(e);
                            selectSet = this._selectSet;
                        }
                        now = selectSet.getNow();
                        if (this._readBlocked && j > 0 && now >= j2) {
                            this._readBlocked = false;
                            setCheckForIdle(isCheckForIdle);
                            return false;
                        }
                    } catch (Throwable th) {
                        this._selectSet.getNow();
                        throw th;
                    }
                }
                this._readBlocked = false;
                setCheckForIdle(isCheckForIdle);
                return true;
            }
            throw new EofException();
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // org.eclipse.jetty.p161io.nio.ChannelEndPoint, org.eclipse.jetty.p161io.EndPoint
    public boolean blockWritable(long j) throws IOException {
        SelectorManager.SelectSet selectSet;
        synchronized (this) {
            if (!isOutputShutdown()) {
                long now = this._selectSet.getNow();
                long j2 = now + j;
                boolean isCheckForIdle = isCheckForIdle();
                setCheckForIdle(true);
                this._writeBlocked = true;
                while (this._writeBlocked && !isOutputShutdown()) {
                    try {
                        try {
                            updateKey();
                            wait(j > 0 ? j2 - now : 10000L);
                            selectSet = this._selectSet;
                        } catch (InterruptedException e) {
                            LOG.warn(e);
                            selectSet = this._selectSet;
                        }
                        now = selectSet.getNow();
                        if (this._writeBlocked && j > 0 && now >= j2) {
                            this._writeBlocked = false;
                            setCheckForIdle(isCheckForIdle);
                            return false;
                        }
                    } catch (Throwable th) {
                        this._selectSet.getNow();
                        throw th;
                    }
                }
                this._writeBlocked = false;
                setCheckForIdle(isCheckForIdle);
                return true;
            }
            throw new EofException();
        }
    }

    @Override // org.eclipse.jetty.p161io.AsyncEndPoint
    public void scheduleWrite() {
        if (this._writable) {
            LOG.debug("Required scheduleWrite {}", this);
        }
        this._writable = false;
        updateKey();
    }

    @Override // org.eclipse.jetty.p161io.AsyncEndPoint
    public boolean isWritable() {
        return this._writable;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0047 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0053 A[Catch: Exception -> 0x0063, all -> 0x007f, TryCatch #0 {Exception -> 0x0063, blocks: (B:34:0x004f, B:36:0x0053, B:38:0x005b), top: B:53:0x004f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void updateKey() {
        /*
            r6 = this;
            monitor-enter(r6)
            java.nio.channels.ByteChannel r0 = r6.getChannel()     // Catch: java.lang.Throwable -> L7f
            boolean r0 = r0.isOpen()     // Catch: java.lang.Throwable -> L7f
            r1 = -1
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L6c
            boolean r0 = r6._readBlocked     // Catch: java.lang.Throwable -> L7f
            if (r0 != 0) goto L21
            int r0 = r6._state     // Catch: java.lang.Throwable -> L7f
            if (r0 >= r3) goto L1f
            org.eclipse.jetty.io.nio.AsyncConnection r0 = r6._connection     // Catch: java.lang.Throwable -> L7f
            boolean r0 = r0.isSuspended()     // Catch: java.lang.Throwable -> L7f
            if (r0 != 0) goto L1f
            goto L21
        L1f:
            r0 = 0
            goto L22
        L21:
            r0 = 1
        L22:
            boolean r4 = r6._writeBlocked     // Catch: java.lang.Throwable -> L7f
            if (r4 != 0) goto L31
            int r4 = r6._state     // Catch: java.lang.Throwable -> L7f
            if (r4 >= r3) goto L2f
            boolean r4 = r6._writable     // Catch: java.lang.Throwable -> L7f
            if (r4 != 0) goto L2f
            goto L31
        L2f:
            r4 = 0
            goto L32
        L31:
            r4 = 1
        L32:
            java.net.Socket r5 = r6._socket     // Catch: java.lang.Throwable -> L7f
            boolean r5 = r5.isInputShutdown()     // Catch: java.lang.Throwable -> L7f
            if (r5 != 0) goto L3e
            if (r0 == 0) goto L3e
            r0 = 1
            goto L3f
        L3e:
            r0 = 0
        L3f:
            java.net.Socket r5 = r6._socket     // Catch: java.lang.Throwable -> L7f
            boolean r5 = r5.isOutputShutdown()     // Catch: java.lang.Throwable -> L7f
            if (r5 != 0) goto L4b
            if (r4 == 0) goto L4b
            r4 = 4
            goto L4c
        L4b:
            r4 = 0
        L4c:
            r0 = r0 | r4
            r6._interestOps = r0     // Catch: java.lang.Throwable -> L7f
            java.nio.channels.SelectionKey r0 = r6._key     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> L7f
            if (r0 == 0) goto L6c
            java.nio.channels.SelectionKey r0 = r6._key     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> L7f
            boolean r0 = r0.isValid()     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> L7f
            if (r0 == 0) goto L6c
            java.nio.channels.SelectionKey r0 = r6._key     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> L7f
            int r0 = r0.interestOps()     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> L7f
            r1 = r0
            goto L6c
        L63:
            r0 = move-exception
            r4 = 0
            r6._key = r4     // Catch: java.lang.Throwable -> L7f
            org.eclipse.jetty.util.log.Logger r4 = org.eclipse.jetty.p161io.nio.SelectChannelEndPoint.LOG     // Catch: java.lang.Throwable -> L7f
            r4.ignore(r0)     // Catch: java.lang.Throwable -> L7f
        L6c:
            int r0 = r6._interestOps     // Catch: java.lang.Throwable -> L7f
            if (r0 == r1) goto L71
            r2 = 1
        L71:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7f
            if (r2 == 0) goto L7e
            org.eclipse.jetty.io.nio.SelectorManager$SelectSet r0 = r6._selectSet
            r0.addChange(r6)
            org.eclipse.jetty.io.nio.SelectorManager$SelectSet r0 = r6._selectSet
            r0.wakeup()
        L7e:
            return
        L7f:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.p161io.nio.SelectChannelEndPoint.updateKey():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void doUpdateKey() {
        synchronized (this) {
            if (!getChannel().isOpen()) {
                if (this._key != null && this._key.isValid()) {
                    this._key.cancel();
                }
                if (this._open) {
                    this._open = false;
                    this._selectSet.destroyEndPoint(this);
                }
                this._key = null;
            } else if (this._interestOps > 0) {
                if (this._key != null && this._key.isValid()) {
                    this._key.interestOps(this._interestOps);
                }
                if (((SelectableChannel) getChannel()).isRegistered()) {
                    updateKey();
                } else {
                    try {
                        this._key = ((SelectableChannel) getChannel()).register(this._selectSet.getSelector(), this._interestOps, this);
                    } catch (Exception e) {
                        LOG.ignore(e);
                        if (this._key != null && this._key.isValid()) {
                            this._key.cancel();
                        }
                        if (this._open) {
                            this._selectSet.destroyEndPoint(this);
                        }
                        this._open = false;
                        this._key = null;
                    }
                }
            } else if (this._key == null || !this._key.isValid()) {
                this._key = null;
            } else {
                this._key.interestOps(0);
            }
        }
    }

    protected void handle() {
        boolean z = true;
        while (z) {
            while (true) {
                try {
                    try {
                        try {
                            AsyncConnection asyncConnection = (AsyncConnection) this._connection.handle();
                            if (asyncConnection != this._connection) {
                                LOG.debug("{} replaced {}", asyncConnection, this._connection);
                                AsyncConnection asyncConnection2 = this._connection;
                                this._connection = asyncConnection;
                                this._manager.endPointUpgraded(this, asyncConnection2);
                            } else {
                                try {
                                    break;
                                } catch (Throwable th) {
                                    if (z) {
                                        boolean undispatch = undispatch();
                                        while (!undispatch) {
                                            LOG.warn("SCEP.run() finally DISPATCHED", new Object[0]);
                                            undispatch = undispatch();
                                        }
                                    }
                                    throw th;
                                }
                            }
                        } catch (IOException e) {
                            LOG.warn(e.toString(), new Object[0]);
                            try {
                                close();
                            } catch (IOException e2) {
                                LOG.ignore(e2);
                            }
                            if (!this._ishut && isInputShutdown() && isOpen()) {
                                this._ishut = true;
                                this._connection.onInputShutdown();
                                updateKey();
                            }
                        }
                    } catch (ClosedChannelException e3) {
                        LOG.ignore(e3);
                        if (!this._ishut && isInputShutdown() && isOpen()) {
                            this._ishut = true;
                            this._connection.onInputShutdown();
                            updateKey();
                        }
                    }
                } catch (EofException e4) {
                    LOG.debug("EOF", e4);
                    try {
                        close();
                    } catch (IOException e5) {
                        LOG.ignore(e5);
                    }
                    if (!this._ishut && isInputShutdown() && isOpen()) {
                        this._ishut = true;
                        this._connection.onInputShutdown();
                        updateKey();
                    }
                } catch (Throwable th2) {
                    LOG.warn("handle failed", th2);
                    try {
                        close();
                    } catch (IOException e6) {
                        LOG.ignore(e6);
                    }
                    if (!this._ishut && isInputShutdown() && isOpen()) {
                        this._ishut = true;
                        this._connection.onInputShutdown();
                        updateKey();
                    }
                }
            }
            if (!this._ishut && isInputShutdown() && isOpen()) {
                this._ishut = true;
                this._connection.onInputShutdown();
                updateKey();
            }
            z = !undispatch();
        }
        if (z) {
            boolean undispatch2 = undispatch();
            while (!undispatch2) {
                LOG.warn("SCEP.run() finally DISPATCHED", new Object[0]);
                undispatch2 = undispatch();
            }
        }
    }

    @Override // org.eclipse.jetty.p161io.nio.ChannelEndPoint, org.eclipse.jetty.p161io.EndPoint
    public void close() throws IOException {
        if (this.WORK_AROUND_JVM_BUG_6346658) {
            try {
                SelectionKey selectionKey = this._key;
                if (selectionKey != null) {
                    selectionKey.cancel();
                }
            } catch (Throwable th) {
                LOG.ignore(th);
            }
        }
        try {
            try {
                super.close();
            } finally {
                updateKey();
            }
        } catch (IOException e) {
            LOG.ignore(e);
        }
    }

    public String toString() {
        SelectionKey selectionKey = this._key;
        String str = "";
        if (selectionKey == null) {
            str = str + HelpFormatter.DEFAULT_OPT_PREFIX;
        } else if (selectionKey.isValid()) {
            if (selectionKey.isReadable()) {
                str = str + "r";
            }
            if (selectionKey.isWritable()) {
                str = str + "w";
            }
        } else {
            str = str + "!";
        }
        return String.format("SCEP@%x{l(%s)<->r(%s),s=%d,open=%b,ishut=%b,oshut=%b,rb=%b,wb=%b,w=%b,i=%d%s}-{%s}", Integer.valueOf(hashCode()), this._socket.getRemoteSocketAddress(), this._socket.getLocalSocketAddress(), Integer.valueOf(this._state), Boolean.valueOf(isOpen()), Boolean.valueOf(isInputShutdown()), Boolean.valueOf(isOutputShutdown()), Boolean.valueOf(this._readBlocked), Boolean.valueOf(this._writeBlocked), Boolean.valueOf(this._writable), Integer.valueOf(this._interestOps), str, this._connection);
    }

    public SelectorManager.SelectSet getSelectSet() {
        return this._selectSet;
    }

    @Override // org.eclipse.jetty.p161io.nio.ChannelEndPoint, org.eclipse.jetty.p161io.EndPoint
    public void setMaxIdleTime(int i) throws IOException {
        this._maxIdleTime = i;
    }
}
