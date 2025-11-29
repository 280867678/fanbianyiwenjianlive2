package org.eclipse.jetty.p144io.nio;

import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonres.utils.CommonUtils;
import java.io.IOException;
import java.nio.channels.ByteChannel;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.eclipse.jetty.p144io.AsyncEndPoint;
import org.eclipse.jetty.p144io.ConnectedEndPoint;
import org.eclipse.jetty.p144io.Connection;
import org.eclipse.jetty.p144io.EndPoint;
import org.eclipse.jetty.util.TypeUtil;
import org.eclipse.jetty.util.component.AbstractLifeCycle;
import org.eclipse.jetty.util.component.AggregateLifeCycle;
import org.eclipse.jetty.util.component.Dumpable;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.thread.Timeout;

/* renamed from: org.eclipse.jetty.io.nio.SelectorManager */
/* loaded from: classes12.dex */
public abstract class SelectorManager extends AbstractLifeCycle implements Dumpable {
    private long _lowResourcesConnections;
    private int _lowResourcesMaxIdleTime;
    private int _maxIdleTime;
    private SelectSet[] _selectSet;
    public static final Logger LOG = Log.getLogger("org.eclipse.jetty.io.nio");
    private static final int __MONITOR_PERIOD = Integer.getInteger("org.eclipse.jetty.io.nio.MONITOR_PERIOD", 1000).intValue();
    private static final int __MAX_SELECTS = Integer.getInteger("org.eclipse.jetty.io.nio.MAX_SELECTS", 100000).intValue();
    private static final int __BUSY_PAUSE = Integer.getInteger("org.eclipse.jetty.io.nio.BUSY_PAUSE", 50).intValue();
    private static final int __IDLE_TICK = Integer.getInteger("org.eclipse.jetty.io.nio.IDLE_TICK", 400).intValue();
    private int _selectSets = 1;
    private volatile int _set = 0;
    private boolean _deferringInterestedOps0 = true;
    private int _selectorPriorityDelta = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.io.nio.SelectorManager$ChangeTask */
    /* loaded from: classes12.dex */
    public interface ChangeTask extends Runnable {
    }

    public abstract boolean dispatch(Runnable runnable);

    protected abstract void endPointClosed(SelectChannelEndPoint selectChannelEndPoint);

    protected abstract void endPointOpened(SelectChannelEndPoint selectChannelEndPoint);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void endPointUpgraded(ConnectedEndPoint connectedEndPoint, Connection connection);

    public abstract AsyncConnection newConnection(SocketChannel socketChannel, AsyncEndPoint asyncEndPoint, Object obj);

    protected abstract SelectChannelEndPoint newEndPoint(SocketChannel socketChannel, SelectSet selectSet, SelectionKey selectionKey) throws IOException;

    public void setMaxIdleTime(long j) {
        this._maxIdleTime = (int) j;
    }

    public void setSelectSets(int i) {
        this._selectSets = i;
        this._lowResourcesConnections = (this._lowResourcesConnections * this._selectSets) / this._selectSets;
    }

    public long getMaxIdleTime() {
        return this._maxIdleTime;
    }

    public int getSelectSets() {
        return this._selectSets;
    }

    public SelectSet getSelectSet(int i) {
        return this._selectSet[i];
    }

    public void register(SocketChannel socketChannel, Object obj) {
        int i = this._set;
        this._set = i + 1;
        if (i < 0) {
            i = -i;
        }
        int i2 = i % this._selectSets;
        SelectSet[] selectSetArr = this._selectSet;
        if (selectSetArr != null) {
            SelectSet selectSet = selectSetArr[i2];
            selectSet.addChange(socketChannel, obj);
            selectSet.wakeup();
        }
    }

    public void register(SocketChannel socketChannel) {
        int i = this._set;
        this._set = i + 1;
        if (i < 0) {
            i = -i;
        }
        int i2 = i % this._selectSets;
        SelectSet[] selectSetArr = this._selectSet;
        if (selectSetArr != null) {
            SelectSet selectSet = selectSetArr[i2];
            selectSet.addChange(socketChannel);
            selectSet.wakeup();
        }
    }

    public void register(ServerSocketChannel serverSocketChannel) {
        int i = this._set;
        this._set = i + 1;
        if (i < 0) {
            i = -i;
        }
        SelectSet selectSet = this._selectSet[i % this._selectSets];
        selectSet.addChange(serverSocketChannel);
        selectSet.wakeup();
    }

    public int getSelectorPriorityDelta() {
        return this._selectorPriorityDelta;
    }

    public void setSelectorPriorityDelta(int i) {
        this._selectorPriorityDelta = i;
    }

    public long getLowResourcesConnections() {
        return this._lowResourcesConnections * this._selectSets;
    }

    public void setLowResourcesConnections(long j) {
        int i = this._selectSets;
        this._lowResourcesConnections = ((j + i) - 1) / i;
    }

    public long getLowResourcesMaxIdleTime() {
        return this._lowResourcesMaxIdleTime;
    }

    public void setLowResourcesMaxIdleTime(long j) {
        this._lowResourcesMaxIdleTime = (int) j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.component.AbstractLifeCycle
    public void doStart() throws Exception {
        this._selectSet = new SelectSet[this._selectSets];
        int i = 0;
        while (true) {
            SelectSet[] selectSetArr = this._selectSet;
            if (i >= selectSetArr.length) {
                break;
            }
            selectSetArr[i] = new SelectSet(i);
            i++;
        }
        super.doStart();
        for (final int i2 = 0; i2 < getSelectSets(); i2++) {
            if (!dispatch(new Runnable() { // from class: org.eclipse.jetty.io.nio.SelectorManager.1
                @Override // java.lang.Runnable
                public void run() {
                    String name = Thread.currentThread().getName();
                    int priority = Thread.currentThread().getPriority();
                    try {
                        SelectSet[] selectSetArr2 = SelectorManager.this._selectSet;
                        if (selectSetArr2 == null) {
                            SelectorManager.LOG.debug("Stopped {} on {}", Thread.currentThread(), this);
                            Thread.currentThread().setName(name);
                            if (SelectorManager.this.getSelectorPriorityDelta() != 0) {
                                Thread.currentThread().setPriority(priority);
                                return;
                            }
                            return;
                        }
                        SelectSet selectSet = selectSetArr2[i2];
                        Thread currentThread = Thread.currentThread();
                        currentThread.setName(name + " Selector" + i2);
                        if (SelectorManager.this.getSelectorPriorityDelta() != 0) {
                            Thread.currentThread().setPriority(Thread.currentThread().getPriority() + SelectorManager.this.getSelectorPriorityDelta());
                        }
                        SelectorManager.LOG.debug("Starting {} on {}", Thread.currentThread(), this);
                        while (SelectorManager.this.isRunning()) {
                            try {
                                selectSet.doSelect();
                            } catch (IOException e) {
                                SelectorManager.LOG.ignore(e);
                            } catch (Exception e2) {
                                SelectorManager.LOG.warn(e2);
                            }
                        }
                        SelectorManager.LOG.debug("Stopped {} on {}", Thread.currentThread(), this);
                        Thread.currentThread().setName(name);
                        if (SelectorManager.this.getSelectorPriorityDelta() != 0) {
                            Thread.currentThread().setPriority(priority);
                        }
                    } catch (Throwable th) {
                        SelectorManager.LOG.debug("Stopped {} on {}", Thread.currentThread(), this);
                        Thread.currentThread().setName(name);
                        if (SelectorManager.this.getSelectorPriorityDelta() != 0) {
                            Thread.currentThread().setPriority(priority);
                        }
                        throw th;
                    }
                }
            })) {
                throw new IllegalStateException("!Selecting");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.component.AbstractLifeCycle
    public void doStop() throws Exception {
        SelectSet[] selectSetArr = this._selectSet;
        this._selectSet = null;
        if (selectSetArr != null) {
            for (SelectSet selectSet : selectSetArr) {
                if (selectSet != null) {
                    selectSet.stop();
                }
            }
        }
        super.doStop();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void connectionFailed(SocketChannel socketChannel, Throwable th, Object obj) {
        Logger logger = LOG;
        logger.warn(th + CommonUtils.COMMA_STR + socketChannel + CommonUtils.COMMA_STR + obj, new Object[0]);
        LOG.debug(th);
    }

    @Override // org.eclipse.jetty.util.component.Dumpable
    public String dump() {
        return AggregateLifeCycle.dump(this);
    }

    @Override // org.eclipse.jetty.util.component.Dumpable
    public void dump(Appendable appendable, String str) throws IOException {
        AggregateLifeCycle.dumpObject(appendable, this);
        AggregateLifeCycle.dump(appendable, str, TypeUtil.asList(this._selectSet));
    }

    /* renamed from: org.eclipse.jetty.io.nio.SelectorManager$SelectSet */
    /* loaded from: classes12.dex */
    public class SelectSet implements Dumpable {
        private int _busySelects;
        private boolean _paused;
        private boolean _pausing;
        private volatile Thread _selecting;
        private final int _setID;
        private final ConcurrentLinkedQueue<Object> _changes = new ConcurrentLinkedQueue<>();
        private ConcurrentMap<SelectChannelEndPoint, Object> _endPoints = new ConcurrentHashMap();
        private volatile long _idleTick = System.currentTimeMillis();
        private final Timeout _timeout = new Timeout(this);
        private volatile Selector _selector = Selector.open();
        private long _monitorNext = System.currentTimeMillis() + SelectorManager.__MONITOR_PERIOD;

        SelectSet(int i) throws Exception {
            this._setID = i;
            this._timeout.setDuration(0L);
        }

        public void addChange(Object obj) {
            this._changes.add(obj);
        }

        public void addChange(SelectableChannel selectableChannel, Object obj) {
            if (obj == null) {
                addChange(selectableChannel);
            } else if (obj instanceof EndPoint) {
                addChange(obj);
            } else {
                addChange(new ChannelAndAttachment(selectableChannel, obj));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:57:0x00d1, code lost:
            r2 = r1.selectNow();
            r5 = java.lang.System.currentTimeMillis();
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00dc, code lost:
            if (r2 != 0) goto L_0x0162;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00e6, code lost:
            if (r1.selectedKeys().isEmpty() == false) goto L_0x0162;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00ea, code lost:
            if (r14._pausing == false) goto L_0x00ff;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x00ec, code lost:
            java.lang.Thread.sleep(org.eclipse.jetty.p144io.nio.SelectorManager.__BUSY_PAUSE);
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00f5, code lost:
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00f6, code lost:
            org.eclipse.jetty.p144io.nio.SelectorManager.LOG.ignore(r2);
         */
        /* JADX WARN: Removed duplicated region for block: B:134:0x020b A[Catch: all -> 0x02cd, CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, TryCatch #17 {CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, blocks: (B:3:0x0001, B:7:0x000e, B:8:0x0014, B:10:0x0019, B:46:0x00a8, B:48:0x00b0, B:49:0x00b6, B:51:0x00bd, B:53:0x00c2, B:55:0x00c9, B:57:0x00d1, B:59:0x00de, B:61:0x00e8, B:63:0x00ec, B:65:0x00f6, B:66:0x00fb, B:67:0x00ff, B:69:0x0112, B:81:0x012b, B:83:0x013d, B:85:0x0144, B:87:0x014f, B:89:0x0155, B:90:0x0162, B:92:0x0166, B:95:0x016e, B:96:0x0176, B:98:0x017c, B:132:0x0203, B:134:0x020b, B:135:0x0211, B:137:0x0218, B:139:0x021d, B:141:0x0224, B:143:0x022c, B:145:0x0232, B:147:0x0238, B:148:0x023f, B:150:0x0257, B:152:0x025b, B:153:0x0262, B:154:0x0269, B:156:0x0276, B:158:0x0282, B:160:0x0295, B:162:0x02a7, B:163:0x02b1, B:165:0x02b7, B:167:0x02bd), top: B:191:0x0001, outer: #7 }] */
        /* JADX WARN: Removed duplicated region for block: B:135:0x0211 A[Catch: all -> 0x02cd, CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, TRY_LEAVE, TryCatch #17 {CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, blocks: (B:3:0x0001, B:7:0x000e, B:8:0x0014, B:10:0x0019, B:46:0x00a8, B:48:0x00b0, B:49:0x00b6, B:51:0x00bd, B:53:0x00c2, B:55:0x00c9, B:57:0x00d1, B:59:0x00de, B:61:0x00e8, B:63:0x00ec, B:65:0x00f6, B:66:0x00fb, B:67:0x00ff, B:69:0x0112, B:81:0x012b, B:83:0x013d, B:85:0x0144, B:87:0x014f, B:89:0x0155, B:90:0x0162, B:92:0x0166, B:95:0x016e, B:96:0x0176, B:98:0x017c, B:132:0x0203, B:134:0x020b, B:135:0x0211, B:137:0x0218, B:139:0x021d, B:141:0x0224, B:143:0x022c, B:145:0x0232, B:147:0x0238, B:148:0x023f, B:150:0x0257, B:152:0x025b, B:153:0x0262, B:154:0x0269, B:156:0x0276, B:158:0x0282, B:160:0x0295, B:162:0x02a7, B:163:0x02b1, B:165:0x02b7, B:167:0x02bd), top: B:191:0x0001, outer: #7 }] */
        /* JADX WARN: Removed duplicated region for block: B:150:0x0257 A[Catch: all -> 0x02cd, CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, TryCatch #17 {CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, blocks: (B:3:0x0001, B:7:0x000e, B:8:0x0014, B:10:0x0019, B:46:0x00a8, B:48:0x00b0, B:49:0x00b6, B:51:0x00bd, B:53:0x00c2, B:55:0x00c9, B:57:0x00d1, B:59:0x00de, B:61:0x00e8, B:63:0x00ec, B:65:0x00f6, B:66:0x00fb, B:67:0x00ff, B:69:0x0112, B:81:0x012b, B:83:0x013d, B:85:0x0144, B:87:0x014f, B:89:0x0155, B:90:0x0162, B:92:0x0166, B:95:0x016e, B:96:0x0176, B:98:0x017c, B:132:0x0203, B:134:0x020b, B:135:0x0211, B:137:0x0218, B:139:0x021d, B:141:0x0224, B:143:0x022c, B:145:0x0232, B:147:0x0238, B:148:0x023f, B:150:0x0257, B:152:0x025b, B:153:0x0262, B:154:0x0269, B:156:0x0276, B:158:0x0282, B:160:0x0295, B:162:0x02a7, B:163:0x02b1, B:165:0x02b7, B:167:0x02bd), top: B:191:0x0001, outer: #7 }] */
        /* JADX WARN: Removed duplicated region for block: B:156:0x0276 A[Catch: all -> 0x02cd, CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, TryCatch #17 {CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, blocks: (B:3:0x0001, B:7:0x000e, B:8:0x0014, B:10:0x0019, B:46:0x00a8, B:48:0x00b0, B:49:0x00b6, B:51:0x00bd, B:53:0x00c2, B:55:0x00c9, B:57:0x00d1, B:59:0x00de, B:61:0x00e8, B:63:0x00ec, B:65:0x00f6, B:66:0x00fb, B:67:0x00ff, B:69:0x0112, B:81:0x012b, B:83:0x013d, B:85:0x0144, B:87:0x014f, B:89:0x0155, B:90:0x0162, B:92:0x0166, B:95:0x016e, B:96:0x0176, B:98:0x017c, B:132:0x0203, B:134:0x020b, B:135:0x0211, B:137:0x0218, B:139:0x021d, B:141:0x0224, B:143:0x022c, B:145:0x0232, B:147:0x0238, B:148:0x023f, B:150:0x0257, B:152:0x025b, B:153:0x0262, B:154:0x0269, B:156:0x0276, B:158:0x0282, B:160:0x0295, B:162:0x02a7, B:163:0x02b1, B:165:0x02b7, B:167:0x02bd), top: B:191:0x0001, outer: #7 }] */
        /* JADX WARN: Removed duplicated region for block: B:202:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:204:0x0218 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:215:0x00ce A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00b0 A[Catch: all -> 0x02cd, CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, TryCatch #17 {CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, blocks: (B:3:0x0001, B:7:0x000e, B:8:0x0014, B:10:0x0019, B:46:0x00a8, B:48:0x00b0, B:49:0x00b6, B:51:0x00bd, B:53:0x00c2, B:55:0x00c9, B:57:0x00d1, B:59:0x00de, B:61:0x00e8, B:63:0x00ec, B:65:0x00f6, B:66:0x00fb, B:67:0x00ff, B:69:0x0112, B:81:0x012b, B:83:0x013d, B:85:0x0144, B:87:0x014f, B:89:0x0155, B:90:0x0162, B:92:0x0166, B:95:0x016e, B:96:0x0176, B:98:0x017c, B:132:0x0203, B:134:0x020b, B:135:0x0211, B:137:0x0218, B:139:0x021d, B:141:0x0224, B:143:0x022c, B:145:0x0232, B:147:0x0238, B:148:0x023f, B:150:0x0257, B:152:0x025b, B:153:0x0262, B:154:0x0269, B:156:0x0276, B:158:0x0282, B:160:0x0295, B:162:0x02a7, B:163:0x02b1, B:165:0x02b7, B:167:0x02bd), top: B:191:0x0001, outer: #7 }] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00b6 A[Catch: all -> 0x02cd, CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, TRY_LEAVE, TryCatch #17 {CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, blocks: (B:3:0x0001, B:7:0x000e, B:8:0x0014, B:10:0x0019, B:46:0x00a8, B:48:0x00b0, B:49:0x00b6, B:51:0x00bd, B:53:0x00c2, B:55:0x00c9, B:57:0x00d1, B:59:0x00de, B:61:0x00e8, B:63:0x00ec, B:65:0x00f6, B:66:0x00fb, B:67:0x00ff, B:69:0x0112, B:81:0x012b, B:83:0x013d, B:85:0x0144, B:87:0x014f, B:89:0x0155, B:90:0x0162, B:92:0x0166, B:95:0x016e, B:96:0x0176, B:98:0x017c, B:132:0x0203, B:134:0x020b, B:135:0x0211, B:137:0x0218, B:139:0x021d, B:141:0x0224, B:143:0x022c, B:145:0x0232, B:147:0x0238, B:148:0x023f, B:150:0x0257, B:152:0x025b, B:153:0x0262, B:154:0x0269, B:156:0x0276, B:158:0x0282, B:160:0x0295, B:162:0x02a7, B:163:0x02b1, B:165:0x02b7, B:167:0x02bd), top: B:191:0x0001, outer: #7 }] */
        /* JADX WARN: Removed duplicated region for block: B:98:0x017c A[Catch: all -> 0x02cd, CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, TRY_LEAVE, TryCatch #17 {CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, blocks: (B:3:0x0001, B:7:0x000e, B:8:0x0014, B:10:0x0019, B:46:0x00a8, B:48:0x00b0, B:49:0x00b6, B:51:0x00bd, B:53:0x00c2, B:55:0x00c9, B:57:0x00d1, B:59:0x00de, B:61:0x00e8, B:63:0x00ec, B:65:0x00f6, B:66:0x00fb, B:67:0x00ff, B:69:0x0112, B:81:0x012b, B:83:0x013d, B:85:0x0144, B:87:0x014f, B:89:0x0155, B:90:0x0162, B:92:0x0166, B:95:0x016e, B:96:0x0176, B:98:0x017c, B:132:0x0203, B:134:0x020b, B:135:0x0211, B:137:0x0218, B:139:0x021d, B:141:0x0224, B:143:0x022c, B:145:0x0232, B:147:0x0238, B:148:0x023f, B:150:0x0257, B:152:0x025b, B:153:0x0262, B:154:0x0269, B:156:0x0276, B:158:0x0282, B:160:0x0295, B:162:0x02a7, B:163:0x02b1, B:165:0x02b7, B:167:0x02bd), top: B:191:0x0001, outer: #7 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void doSelect() throws IOException {
            Selector selector;
            long currentTimeMillis;
            Timeout.Task expired;
            SocketChannel socketChannel;
            Exception e;
            Object poll;
            SelectableChannel selectableChannel;
            Throwable th;
            try {
                try {
                    this._selecting = Thread.currentThread();
                    selector = this._selector;
                    if (selector != null) {
                        int size = this._changes.size();
                        while (true) {
                            size--;
                            if (size <= 0 || (poll = this._changes.poll()) == null) {
                                break;
                            }
                            try {
                                try {
                                } catch (CancelledKeyException e2) {
                                    SelectorManager.LOG.ignore(e2);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                selectableChannel = null;
                            }
                            if (poll instanceof EndPoint) {
                                SelectChannelEndPoint selectChannelEndPoint = (SelectChannelEndPoint) poll;
                                ByteChannel channel = selectChannelEndPoint.getChannel();
                                try {
                                    selectChannelEndPoint.doUpdateKey();
                                } catch (Throwable th3) {
                                    th = th3;
                                    selectableChannel = channel;
                                    if (SelectorManager.this.isRunning()) {
                                    }
                                    if (selectableChannel != null) {
                                    }
                                }
                            } else if (poll instanceof ChannelAndAttachment) {
                                ChannelAndAttachment channelAndAttachment = (ChannelAndAttachment) poll;
                                selectableChannel = channelAndAttachment._channel;
                                try {
                                    Object obj = channelAndAttachment._attachment;
                                    if ((selectableChannel instanceof SocketChannel) && ((SocketChannel) selectableChannel).isConnected()) {
                                        SelectionKey register = selectableChannel.register(selector, 1, obj);
                                        SelectChannelEndPoint createEndPoint = createEndPoint((SocketChannel) selectableChannel, register);
                                        register.attach(createEndPoint);
                                        createEndPoint.schedule();
                                    } else if (selectableChannel.isOpen()) {
                                        selectableChannel.register(selector, 8, obj);
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    if (SelectorManager.this.isRunning()) {
                                    }
                                    if (selectableChannel != null) {
                                    }
                                }
                            } else if (poll instanceof SocketChannel) {
                                SocketChannel socketChannel2 = (SocketChannel) poll;
                                try {
                                    SelectionKey register2 = socketChannel2.register(selector, 1, null);
                                    SelectChannelEndPoint createEndPoint2 = createEndPoint(socketChannel2, register2);
                                    register2.attach(createEndPoint2);
                                    createEndPoint2.schedule();
                                } catch (Throwable th5) {
                                    th = th5;
                                    selectableChannel = socketChannel2;
                                    if (SelectorManager.this.isRunning()) {
                                        SelectorManager.LOG.warn(th);
                                    } else {
                                        SelectorManager.LOG.debug(th);
                                    }
                                    if (selectableChannel != null) {
                                        try {
                                            selectableChannel.close();
                                        } catch (IOException e3) {
                                            SelectorManager.LOG.debug(e3);
                                        }
                                    }
                                }
                            } else if (!(poll instanceof ChangeTask)) {
                                if (!(poll instanceof Runnable)) {
                                    throw new IllegalArgumentException(poll.toString());
                                    break;
                                }
                                SelectorManager.this.dispatch((Runnable) poll);
                            } else {
                                ((Runnable) poll).run();
                            }
                        }
                    } else {
                        return;
                    }
                } finally {
                    this._selecting = null;
                }
            } catch (CancelledKeyException e4) {
                SelectorManager.LOG.ignore(e4);
            } catch (ClosedSelectorException e5) {
                if (SelectorManager.this.isRunning()) {
                    SelectorManager.LOG.warn(e5);
                } else {
                    SelectorManager.LOG.ignore(e5);
                }
            }
            r5.cancel();
            for (SelectionKey selectionKey : selector.selectedKeys()) {
                try {
                    try {
                        if (!selectionKey.isValid()) {
                            selectionKey.cancel();
                            SelectChannelEndPoint selectChannelEndPoint2 = (SelectChannelEndPoint) selectionKey.attachment();
                            if (selectChannelEndPoint2 != null) {
                                selectChannelEndPoint2.doUpdateKey();
                            }
                        } else {
                            Object attachment = selectionKey.attachment();
                            if (attachment instanceof SelectChannelEndPoint) {
                                if (selectionKey.isReadable() || selectionKey.isWritable()) {
                                    ((SelectChannelEndPoint) attachment).schedule();
                                }
                            } else if (selectionKey.isConnectable()) {
                                socketChannel = (SocketChannel) selectionKey.channel();
                                try {
                                    try {
                                    } catch (Exception e6) {
                                        SelectorManager.this.connectionFailed(socketChannel, e6, attachment);
                                    }
                                    if (socketChannel.finishConnect()) {
                                        try {
                                            selectionKey.interestOps(1);
                                            SelectChannelEndPoint createEndPoint3 = createEndPoint(socketChannel, selectionKey);
                                            selectionKey.attach(createEndPoint3);
                                            createEndPoint3.schedule();
                                        } catch (Exception e7) {
                                            e = e7;
                                            if (!SelectorManager.this.isRunning()) {
                                                SelectorManager.LOG.warn(e);
                                            } else {
                                                SelectorManager.LOG.ignore(e);
                                            }
                                            if (socketChannel != null) {
                                                try {
                                                    socketChannel.close();
                                                } catch (IOException e8) {
                                                    SelectorManager.LOG.debug(e8);
                                                }
                                            }
                                            if (selectionKey != null && !(selectionKey.channel() instanceof ServerSocketChannel) && selectionKey.isValid()) {
                                                selectionKey.cancel();
                                            }
                                        }
                                    } else {
                                        selectionKey.cancel();
                                    }
                                } catch (Throwable th6) {
                                    selectionKey.cancel();
                                    throw th6;
                                    break;
                                }
                            } else {
                                SocketChannel socketChannel3 = (SocketChannel) selectionKey.channel();
                                try {
                                    SelectChannelEndPoint createEndPoint4 = createEndPoint(socketChannel3, selectionKey);
                                    selectionKey.attach(createEndPoint4);
                                    if (selectionKey.isReadable()) {
                                        createEndPoint4.schedule();
                                    }
                                } catch (Exception e9) {
                                    e = e9;
                                    socketChannel = socketChannel3;
                                    if (!SelectorManager.this.isRunning()) {
                                    }
                                    if (socketChannel != null) {
                                    }
                                    if (selectionKey != null) {
                                        selectionKey.cancel();
                                    }
                                }
                            }
                        }
                    } catch (CancelledKeyException e10) {
                        SelectorManager.LOG.ignore(e10);
                    }
                } catch (Exception e11) {
                    e = e11;
                    socketChannel = null;
                }
            }
            selector.selectedKeys().clear();
            currentTimeMillis = System.currentTimeMillis();
            this._timeout.setNow(currentTimeMillis);
            expired = this._timeout.expired();
            while (expired != null) {
                if (expired instanceof Runnable) {
                    SelectorManager.this.dispatch((Runnable) expired);
                }
                expired = this._timeout.expired();
            }
            if (currentTimeMillis - this._idleTick > SelectorManager.__IDLE_TICK) {
                this._idleTick = currentTimeMillis;
                final long j = (SelectorManager.this._lowResourcesConnections <= 0 || ((long) selector.keys().size()) <= SelectorManager.this._lowResourcesConnections) ? currentTimeMillis : (SelectorManager.this._maxIdleTime + currentTimeMillis) - SelectorManager.this._lowResourcesMaxIdleTime;
                SelectorManager.this.dispatch(new Runnable() { // from class: org.eclipse.jetty.io.nio.SelectorManager.SelectSet.1
                    @Override // java.lang.Runnable
                    public void run() {
                        for (SelectChannelEndPoint selectChannelEndPoint3 : SelectSet.this._endPoints.keySet()) {
                            selectChannelEndPoint3.checkIdleTimestamp(j);
                        }
                    }

                    public String toString() {
                        return "Idle-" + super.toString();
                    }
                });
            }
            if (SelectorManager.__MONITOR_PERIOD > 0 && currentTimeMillis > this._monitorNext) {
                this._busySelects = 0;
                this._pausing = false;
                this._monitorNext = currentTimeMillis + SelectorManager.__MONITOR_PERIOD;
            }
            long currentTimeMillis2 = System.currentTimeMillis();
            this._timeout.setNow(currentTimeMillis2);
            long timeToNext = this._timeout.getTimeToNext();
            long j2 = this._changes.size() == 0 ? SelectorManager.__IDLE_TICK : 0L;
            if (j2 <= 0 || timeToNext < 0 || j2 <= timeToNext) {
                timeToNext = j2;
            }
            if (timeToNext > 0) {
                selector.select(timeToNext);
                long currentTimeMillis3 = System.currentTimeMillis();
                this._timeout.setNow(currentTimeMillis3);
                if (SelectorManager.__MONITOR_PERIOD > 0 && currentTimeMillis3 - currentTimeMillis2 <= 1) {
                    int i = this._busySelects + 1;
                    this._busySelects = i;
                    if (i > SelectorManager.__MAX_SELECTS) {
                        this._pausing = true;
                        if (!this._paused) {
                            this._paused = true;
                            SelectorManager.LOG.warn("Selector {} is too busy, pausing!", this);
                        }
                    }
                }
            }
            if (this._selector != null && selector.isOpen()) {
                while (r2.hasNext()) {
                }
                selector.selectedKeys().clear();
                currentTimeMillis = System.currentTimeMillis();
                this._timeout.setNow(currentTimeMillis);
                expired = this._timeout.expired();
                while (expired != null) {
                }
                if (currentTimeMillis - this._idleTick > SelectorManager.__IDLE_TICK) {
                }
                if (SelectorManager.__MONITOR_PERIOD > 0) {
                    this._busySelects = 0;
                    this._pausing = false;
                    this._monitorNext = currentTimeMillis + SelectorManager.__MONITOR_PERIOD;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void renewSelector() {
            try {
                synchronized (this) {
                    Selector selector = this._selector;
                    if (selector != null) {
                        Selector open = Selector.open();
                        for (SelectionKey selectionKey : selector.keys()) {
                            if (selectionKey.isValid() && selectionKey.interestOps() != 0) {
                                SelectableChannel channel = selectionKey.channel();
                                Object attachment = selectionKey.attachment();
                                if (attachment == null) {
                                    addChange(channel);
                                } else {
                                    addChange(channel, attachment);
                                }
                            }
                        }
                        this._selector.close();
                        this._selector = open;
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException("recreating selector", e);
            }
        }

        public SelectorManager getManager() {
            return SelectorManager.this;
        }

        public long getNow() {
            return this._timeout.getNow();
        }

        public void scheduleTimeout(Timeout.Task task, long j) {
            if (task instanceof Runnable) {
                this._timeout.schedule(task, j);
                return;
            }
            throw new IllegalArgumentException("!Runnable");
        }

        public void cancelTimeout(Timeout.Task task) {
            task.cancel();
        }

        public void wakeup() {
            try {
                Selector selector = this._selector;
                if (selector != null) {
                    selector.wakeup();
                }
            } catch (Exception unused) {
                addChange(new ChangeTask() { // from class: org.eclipse.jetty.io.nio.SelectorManager.SelectSet.2
                    @Override // java.lang.Runnable
                    public void run() {
                        SelectSet.this.renewSelector();
                    }
                });
                renewSelector();
            }
        }

        private SelectChannelEndPoint createEndPoint(SocketChannel socketChannel, SelectionKey selectionKey) throws IOException {
            SelectChannelEndPoint newEndPoint = SelectorManager.this.newEndPoint(socketChannel, this, selectionKey);
            SelectorManager.LOG.debug("created {}", newEndPoint);
            SelectorManager.this.endPointOpened(newEndPoint);
            this._endPoints.put(newEndPoint, this);
            return newEndPoint;
        }

        public void destroyEndPoint(SelectChannelEndPoint selectChannelEndPoint) {
            SelectorManager.LOG.debug("destroyEndPoint {}", selectChannelEndPoint);
            this._endPoints.remove(selectChannelEndPoint);
            SelectorManager.this.endPointClosed(selectChannelEndPoint);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Selector getSelector() {
            return this._selector;
        }

        void stop() throws Exception {
            for (int i = 0; i < 100; i++) {
                try {
                    if (this._selecting == null) {
                        break;
                    }
                    wakeup();
                    Thread.sleep(10L);
                } catch (Exception e) {
                    SelectorManager.LOG.ignore(e);
                }
            }
            synchronized (this) {
                for (SelectionKey selectionKey : this._selector.keys()) {
                    if (selectionKey != null) {
                        Object attachment = selectionKey.attachment();
                        if (attachment instanceof EndPoint) {
                            try {
                                ((EndPoint) attachment).close();
                            } catch (IOException e2) {
                                SelectorManager.LOG.ignore(e2);
                            }
                        }
                    }
                }
                this._timeout.cancelAll();
                try {
                    Selector selector = this._selector;
                    if (selector != null) {
                        selector.close();
                    }
                } catch (IOException e3) {
                    SelectorManager.LOG.ignore(e3);
                }
                this._selector = null;
            }
        }

        @Override // org.eclipse.jetty.util.component.Dumpable
        public String dump() {
            return AggregateLifeCycle.dump(this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.StackTraceElement] */
        /* JADX WARN: Unknown variable types count: 1 */
        @Override // org.eclipse.jetty.util.component.Dumpable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void dump(Appendable appendable, String str) throws IOException {
            ?? r4;
            appendable.append(String.valueOf(this)).append(" id=").append(String.valueOf(this._setID)).append(IOUtils.LINE_SEPARATOR_UNIX);
            Thread thread = this._selecting;
            StackTraceElement[] stackTrace = thread == null ? null : thread.getStackTrace();
            if (stackTrace != null) {
                int length = stackTrace.length;
                for (int i = 0; i < length; i++) {
                    r4 = stackTrace[i];
                    if (r4.getClassName().startsWith("org.eclipse.jetty.")) {
                        break;
                    }
                }
            }
            r4 = "not selecting";
            Selector selector = this._selector;
            if (selector != null) {
                final ArrayList arrayList = new ArrayList(selector.keys().size() * 2);
                arrayList.add(r4);
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                addChange(new ChangeTask() { // from class: org.eclipse.jetty.io.nio.SelectorManager.SelectSet.3
                    @Override // java.lang.Runnable
                    public void run() {
                        SelectSet.this.dumpKeyState(arrayList);
                        countDownLatch.countDown();
                    }
                });
                try {
                    countDownLatch.await(5L, TimeUnit.SECONDS);
                } catch (InterruptedException e) {
                    SelectorManager.LOG.ignore(e);
                }
                AggregateLifeCycle.dump(appendable, str, arrayList);
            }
        }

        public void dumpKeyState(List<Object> list) {
            Selector selector = this._selector;
            Set<SelectionKey> keys = selector.keys();
            list.add(selector + " keys=" + keys.size());
            for (SelectionKey selectionKey : keys) {
                if (selectionKey.isValid()) {
                    list.add(selectionKey.attachment() + " iOps=" + selectionKey.interestOps() + " rOps=" + selectionKey.readyOps());
                } else {
                    list.add(selectionKey.attachment() + " iOps=-1 rOps=-1");
                }
            }
        }

        public String toString() {
            Selector selector = this._selector;
            Object[] objArr = new Object[3];
            objArr[0] = super.toString();
            int i = -1;
            objArr[1] = Integer.valueOf((selector == null || !selector.isOpen()) ? -1 : selector.keys().size());
            if (selector != null && selector.isOpen()) {
                i = selector.selectedKeys().size();
            }
            objArr[2] = Integer.valueOf(i);
            return String.format("%s keys=%d selected=%d", objArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.io.nio.SelectorManager$ChannelAndAttachment */
    /* loaded from: classes12.dex */
    public static class ChannelAndAttachment {
        final Object _attachment;
        final SelectableChannel _channel;

        public ChannelAndAttachment(SelectableChannel selectableChannel, Object obj) {
            this._channel = selectableChannel;
            this._attachment = obj;
        }
    }

    public boolean isDeferringInterestedOps0() {
        return this._deferringInterestedOps0;
    }

    public void setDeferringInterestedOps0(boolean z) {
        this._deferringInterestedOps0 = z;
    }
}
