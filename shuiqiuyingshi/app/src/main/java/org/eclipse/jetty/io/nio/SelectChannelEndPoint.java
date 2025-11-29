package org.eclipse.jetty.io.nio;

import com.kuaishou.weapon.p0.C0171;
import java.io.IOException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.Locale;
import org.eclipse.jetty.io.AsyncEndPoint;
import org.eclipse.jetty.io.Buffer;
import org.eclipse.jetty.io.ConnectedEndPoint;
import org.eclipse.jetty.io.Connection;
import org.eclipse.jetty.io.EofException;
import org.eclipse.jetty.io.nio.SelectorManager;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.thread.Timeout;

/* loaded from: classes5.dex */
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
        {
            SelectChannelEndPoint.this = this;
        }

        @Override // java.lang.Runnable
        public void run() {
            SelectChannelEndPoint.this.handle();
        }
    };
    private volatile boolean _writable = true;
    private int _state = 0;
    private boolean _onIdle = false;
    private boolean _open = true;

    @Override // org.eclipse.jetty.io.AsyncEndPoint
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

    @Override // org.eclipse.jetty.io.ConnectedEndPoint
    public Connection getConnection() {
        return this._connection;
    }

    @Override // org.eclipse.jetty.io.ConnectedEndPoint
    public void setConnection(Connection connection) {
        AsyncConnection asyncConnection = this._connection;
        this._connection = (AsyncConnection) connection;
        if (asyncConnection == null || asyncConnection == this._connection) {
            return;
        }
        this._manager.endPointUpgraded(this, asyncConnection);
    }

    public long getIdleTimestamp() {
        return this._idleTimestamp;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0068, code lost:
        if (r4._key.isReadable() == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006a, code lost:
        r4._readBlocked = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void schedule() {
        synchronized (this) {
            SelectionKey selectionKey = this._key;
            if (selectionKey != null && selectionKey.isValid()) {
                boolean z = this._readBlocked;
                if (!z && !this._writeBlocked) {
                    if ((this._key.readyOps() & 4) == 4 && (this._key.interestOps() & 4) == 4) {
                        int interestOps = this._key.interestOps() & (-5);
                        this._interestOps = interestOps;
                        this._key.interestOps(interestOps);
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

    @Override // org.eclipse.jetty.io.AsyncEndPoint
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

    @Override // org.eclipse.jetty.io.AsyncEndPoint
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
            if (this._state == 2) {
                this._state = 1;
                return false;
            }
            this._state = 0;
            updateKey();
            return true;
        }
    }

    @Override // org.eclipse.jetty.io.AsyncEndPoint
    public void cancelTimeout(Timeout.Task task) {
        getSelectSet().cancelTimeout(task);
    }

    @Override // org.eclipse.jetty.io.AsyncEndPoint
    public void scheduleTimeout(Timeout.Task task, long j) {
        getSelectSet().scheduleTimeout(task, j);
    }

    @Override // org.eclipse.jetty.io.AsyncEndPoint
    public void setCheckForIdle(boolean z) {
        if (z) {
            this._idleTimestamp = System.currentTimeMillis();
            this._checkIdle = true;
            return;
        }
        this._checkIdle = false;
    }

    @Override // org.eclipse.jetty.io.AsyncEndPoint
    public boolean isCheckForIdle() {
        return this._checkIdle;
    }

    protected void notIdle() {
        this._idleTimestamp = System.currentTimeMillis();
    }

    public void checkIdleTimestamp(long j) {
        if (!isCheckForIdle() || this._maxIdleTime <= 0) {
            return;
        }
        final long j2 = j - this._idleTimestamp;
        if (j2 <= this._maxIdleTime) {
            return;
        }
        setCheckForIdle(false);
        this._manager.dispatch(new Runnable() { // from class: org.eclipse.jetty.io.nio.SelectChannelEndPoint.2
            {
                SelectChannelEndPoint.this = this;
            }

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

    @Override // org.eclipse.jetty.io.AsyncEndPoint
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

    @Override // org.eclipse.jetty.io.nio.ChannelEndPoint, org.eclipse.jetty.io.EndPoint
    public int fill(Buffer buffer) throws IOException {
        int fill = super.fill(buffer);
        if (fill > 0) {
            notIdle();
        }
        return fill;
    }

    @Override // org.eclipse.jetty.io.nio.ChannelEndPoint, org.eclipse.jetty.io.EndPoint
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

    @Override // org.eclipse.jetty.io.nio.ChannelEndPoint, org.eclipse.jetty.io.EndPoint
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

    @Override // org.eclipse.jetty.io.nio.ChannelEndPoint, org.eclipse.jetty.io.EndPoint
    public boolean blockReadable(long j) throws IOException {
        SelectorManager.SelectSet selectSet;
        synchronized (this) {
            if (isInputShutdown()) {
                throw new EofException();
            }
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
    }

    @Override // org.eclipse.jetty.io.nio.ChannelEndPoint, org.eclipse.jetty.io.EndPoint
    public boolean blockWritable(long j) throws IOException {
        SelectorManager.SelectSet selectSet;
        synchronized (this) {
            if (isOutputShutdown()) {
                throw new EofException();
            }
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
    }

    @Override // org.eclipse.jetty.io.AsyncEndPoint
    public void scheduleWrite() {
        if (this._writable) {
            LOG.debug("Required scheduleWrite {}", this);
        }
        this._writable = false;
        updateKey();
    }

    @Override // org.eclipse.jetty.io.AsyncEndPoint
    public boolean isWritable() {
        return this._writable;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0047 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0053 A[Catch: Exception -> 0x0061, all -> 0x007d, TryCatch #1 {Exception -> 0x0061, blocks: (B:31:0x004f, B:33:0x0053, B:35:0x0059), top: B:30:0x004f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updateKey() {
        boolean z;
        boolean z2;
        boolean z3;
        SelectionKey selectionKey;
        synchronized (this) {
            int i = -1;
            z = false;
            if (getChannel().isOpen()) {
                try {
                    if (!this._readBlocked && (this._state >= 1 || this._connection.isSuspended())) {
                        z2 = false;
                        if (!this._writeBlocked && (this._state >= 1 || this._writable)) {
                            z3 = false;
                            this._interestOps = ((!this._socket.isInputShutdown() || !z2) ? 0 : 1) | ((!this._socket.isOutputShutdown() || !z3) ? 0 : 4);
                            selectionKey = this._key;
                            if (selectionKey != null && selectionKey.isValid()) {
                                i = this._key.interestOps();
                            }
                        }
                        z3 = true;
                        this._interestOps = ((!this._socket.isInputShutdown() || !z2) ? 0 : 1) | ((!this._socket.isOutputShutdown() || !z3) ? 0 : 4);
                        selectionKey = this._key;
                        if (selectionKey != null) {
                            i = this._key.interestOps();
                        }
                    }
                    if (!this._writeBlocked) {
                        z3 = false;
                        this._interestOps = ((!this._socket.isInputShutdown() || !z2) ? 0 : 1) | ((!this._socket.isOutputShutdown() || !z3) ? 0 : 4);
                        selectionKey = this._key;
                        if (selectionKey != null) {
                        }
                    }
                    selectionKey = this._key;
                    if (selectionKey != null) {
                    }
                } catch (Exception e) {
                    this._key = null;
                    LOG.ignore(e);
                }
                z2 = true;
                z3 = true;
                this._interestOps = ((!this._socket.isInputShutdown() || !z2) ? 0 : 1) | ((!this._socket.isOutputShutdown() || !z3) ? 0 : 4);
            }
            if (this._interestOps != i) {
                z = true;
            }
        }
        if (z) {
            this._selectSet.addChange(this);
            this._selectSet.wakeup();
        }
    }

    public void doUpdateKey() {
        synchronized (this) {
            if (getChannel().isOpen()) {
                if (this._interestOps > 0) {
                    SelectionKey selectionKey = this._key;
                    if (selectionKey != null && selectionKey.isValid()) {
                        this._key.interestOps(this._interestOps);
                    }
                    if (((SelectableChannel) getChannel()).isRegistered()) {
                        updateKey();
                    } else {
                        try {
                            this._key = ((SelectableChannel) getChannel()).register(this._selectSet.getSelector(), this._interestOps, this);
                        } catch (Exception e) {
                            LOG.ignore(e);
                            SelectionKey selectionKey2 = this._key;
                            if (selectionKey2 != null && selectionKey2.isValid()) {
                                this._key.cancel();
                            }
                            if (this._open) {
                                this._selectSet.destroyEndPoint(this);
                            }
                            this._open = false;
                            this._key = null;
                        }
                    }
                } else {
                    SelectionKey selectionKey3 = this._key;
                    if (selectionKey3 != null && selectionKey3.isValid()) {
                        this._key.interestOps(0);
                    } else {
                        this._key = null;
                    }
                }
            } else {
                SelectionKey selectionKey4 = this._key;
                if (selectionKey4 != null && selectionKey4.isValid()) {
                    this._key.cancel();
                }
                if (this._open) {
                    this._open = false;
                    this._selectSet.destroyEndPoint(this);
                }
                this._key = null;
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
                            if (asyncConnection == this._connection) {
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
                            LOG.debug("{} replaced {}", asyncConnection, this._connection);
                            AsyncConnection asyncConnection2 = this._connection;
                            this._connection = asyncConnection;
                            this._manager.endPointUpgraded(this, asyncConnection2);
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

    @Override // org.eclipse.jetty.io.nio.ChannelEndPoint, org.eclipse.jetty.io.EndPoint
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
        if (selectionKey != null) {
            if (selectionKey.isValid()) {
                if (selectionKey.isReadable()) {
                    str = str + C0171.f413;
                }
                if (selectionKey.isWritable()) {
                    str = str + "w";
                }
            } else {
                str = str + "!";
            }
        } else {
            str = str + "-";
        }
        return String.format("SCEP@%x{l(%s)<->r(%s),s=%d,open=%b,ishut=%b,oshut=%b,rb=%b,wb=%b,w=%b,i=%d%s}-{%s}", Integer.valueOf(hashCode()), this._socket.getRemoteSocketAddress(), this._socket.getLocalSocketAddress(), Integer.valueOf(this._state), Boolean.valueOf(isOpen()), Boolean.valueOf(isInputShutdown()), Boolean.valueOf(isOutputShutdown()), Boolean.valueOf(this._readBlocked), Boolean.valueOf(this._writeBlocked), Boolean.valueOf(this._writable), Integer.valueOf(this._interestOps), str, this._connection);
    }

    public SelectorManager.SelectSet getSelectSet() {
        return this._selectSet;
    }

    @Override // org.eclipse.jetty.io.nio.ChannelEndPoint, org.eclipse.jetty.io.EndPoint
    public void setMaxIdleTime(int i) throws IOException {
        this._maxIdleTime = i;
    }
}
