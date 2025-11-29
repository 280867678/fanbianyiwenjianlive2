package org.eclipse.jetty.io.nio;

import com.google.android.exoplayer2.audio.AacUtil;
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
import org.eclipse.jetty.io.AsyncEndPoint;
import org.eclipse.jetty.io.ConnectedEndPoint;
import org.eclipse.jetty.io.Connection;
import org.eclipse.jetty.io.EndPoint;
import org.eclipse.jetty.util.TypeUtil;
import org.eclipse.jetty.util.component.AbstractLifeCycle;
import org.eclipse.jetty.util.component.AggregateLifeCycle;
import org.eclipse.jetty.util.component.Dumpable;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.thread.Timeout;

/* loaded from: classes5.dex */
public abstract class SelectorManager extends AbstractLifeCycle implements Dumpable {
    private long _lowResourcesConnections;
    private int _lowResourcesMaxIdleTime;
    private int _maxIdleTime;
    private SelectSet[] _selectSet;
    public static final Logger LOG = Log.getLogger("org.eclipse.jetty.io.nio");
    private static final int __MONITOR_PERIOD = Integer.getInteger("org.eclipse.jetty.io.nio.MONITOR_PERIOD", 1000).intValue();
    private static final int __MAX_SELECTS = Integer.getInteger("org.eclipse.jetty.io.nio.MAX_SELECTS", (int) AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND).intValue();
    private static final int __BUSY_PAUSE = Integer.getInteger("org.eclipse.jetty.io.nio.BUSY_PAUSE", 50).intValue();
    private static final int __IDLE_TICK = Integer.getInteger("org.eclipse.jetty.io.nio.IDLE_TICK", 400).intValue();
    private int _selectSets = 1;
    private volatile int _set = 0;
    private boolean _deferringInterestedOps0 = true;
    private int _selectorPriorityDelta = 0;

    /* loaded from: classes5.dex */
    public interface ChangeTask extends Runnable {
    }

    public abstract boolean dispatch(Runnable runnable);

    protected abstract void endPointClosed(SelectChannelEndPoint selectChannelEndPoint);

    protected abstract void endPointOpened(SelectChannelEndPoint selectChannelEndPoint);

    public abstract void endPointUpgraded(ConnectedEndPoint connectedEndPoint, Connection connection);

    public abstract AsyncConnection newConnection(SocketChannel socketChannel, AsyncEndPoint asyncEndPoint, Object obj);

    protected abstract SelectChannelEndPoint newEndPoint(SocketChannel socketChannel, SelectSet selectSet, SelectionKey selectionKey) throws IOException;

    public void setMaxIdleTime(long j) {
        this._maxIdleTime = (int) j;
    }

    public void setSelectSets(int i) {
        this._selectSets = i;
        this._lowResourcesConnections = (this._lowResourcesConnections * this._selectSets) / i;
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
                {
                    SelectorManager.this = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    String name = Thread.currentThread().getName();
                    int priority = Thread.currentThread().getPriority();
                    try {
                        SelectSet[] selectSetArr2 = SelectorManager.this._selectSet;
                        if (selectSetArr2 != null) {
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
                            if (SelectorManager.this.getSelectorPriorityDelta() == 0) {
                                return;
                            }
                            Thread.currentThread().setPriority(priority);
                            return;
                        }
                        SelectorManager.LOG.debug("Stopped {} on {}", Thread.currentThread(), this);
                        Thread.currentThread().setName(name);
                        if (SelectorManager.this.getSelectorPriorityDelta() == 0) {
                            return;
                        }
                        Thread.currentThread().setPriority(priority);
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

    public void connectionFailed(SocketChannel socketChannel, Throwable th, Object obj) {
        Logger logger = LOG;
        logger.warn(th + "," + socketChannel + "," + obj, new Object[0]);
        logger.debug(th);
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

    /* loaded from: classes5.dex */
    public class SelectSet implements Dumpable {
        private int _busySelects;
        private boolean _paused;
        private boolean _pausing;
        private volatile Thread _selecting;
        private final int _setID;
        private final Timeout _timeout;
        private final ConcurrentLinkedQueue<Object> _changes = new ConcurrentLinkedQueue<>();
        private ConcurrentMap<SelectChannelEndPoint, Object> _endPoints = new ConcurrentHashMap();
        private volatile long _idleTick = System.currentTimeMillis();
        private volatile Selector _selector = Selector.open();
        private long _monitorNext = System.currentTimeMillis() + SelectorManager.__MONITOR_PERIOD;

        SelectSet(int i) throws Exception {
            SelectorManager.this = r3;
            this._setID = i;
            Timeout timeout = new Timeout(this);
            this._timeout = timeout;
            timeout.setDuration(0L);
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

        /* JADX WARN: Code restructure failed: missing block: B:113:0x00ed, code lost:
            java.lang.Thread.sleep(org.eclipse.jetty.io.nio.SelectorManager.__BUSY_PAUSE);
         */
        /* JADX WARN: Code restructure failed: missing block: B:116:0x00f6, code lost:
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:117:0x00f7, code lost:
            org.eclipse.jetty.io.nio.SelectorManager.LOG.ignore(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x00d2, code lost:
            r2 = r1.selectNow();
            r5 = java.lang.System.currentTimeMillis();
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x00dd, code lost:
            if (r2 != 0) goto L118;
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x00e7, code lost:
            if (r1.selectedKeys().isEmpty() == false) goto L118;
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x00eb, code lost:
            if (r14._pausing == false) goto L89;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:126:0x017d A[Catch: all -> 0x02ca, CancelledKeyException -> 0x02cc, ClosedSelectorException -> 0x02d5, TRY_LEAVE, TryCatch #3 {ClosedSelectorException -> 0x02d5, blocks: (B:4:0x0001, B:9:0x000e, B:10:0x0014, B:12:0x0019, B:24:0x00a9, B:26:0x00b1, B:29:0x00be, B:33:0x00c3, B:36:0x00b7, B:78:0x00ca, B:83:0x00d2, B:85:0x00df, B:87:0x00e9, B:113:0x00ed, B:114:0x00fc, B:89:0x0100, B:91:0x0113, B:101:0x012c, B:103:0x013e, B:105:0x0145, B:107:0x0150, B:109:0x0156, B:117:0x00f7, B:118:0x0163, B:120:0x0167, B:123:0x016f, B:124:0x0177, B:126:0x017d, B:128:0x0183, B:201:0x0189, B:204:0x0194, B:131:0x0198, B:191:0x01a0, B:193:0x01a6, B:196:0x01ac, B:134:0x01b2, B:146:0x01b8, B:153:0x01c4, B:181:0x01d2, B:157:0x0200, B:159:0x0208, B:175:0x0215, B:163:0x0221, B:166:0x0229, B:169:0x022f, B:178:0x021a, B:179:0x020e, B:186:0x01df, B:187:0x01e2, B:137:0x01e3, B:138:0x01ea, B:141:0x01f7, B:209:0x0235, B:214:0x023c, B:216:0x0254, B:218:0x0258, B:220:0x025f, B:223:0x0266, B:225:0x0273, B:227:0x027f, B:229:0x0292, B:230:0x02a4, B:232:0x02ae, B:234:0x02b4, B:236:0x02ba), top: B:3:0x0001, outer: #8 }] */
        /* JADX WARN: Removed duplicated region for block: B:216:0x0254 A[Catch: all -> 0x02ca, CancelledKeyException -> 0x02cc, ClosedSelectorException -> 0x02d5, TryCatch #3 {ClosedSelectorException -> 0x02d5, blocks: (B:4:0x0001, B:9:0x000e, B:10:0x0014, B:12:0x0019, B:24:0x00a9, B:26:0x00b1, B:29:0x00be, B:33:0x00c3, B:36:0x00b7, B:78:0x00ca, B:83:0x00d2, B:85:0x00df, B:87:0x00e9, B:113:0x00ed, B:114:0x00fc, B:89:0x0100, B:91:0x0113, B:101:0x012c, B:103:0x013e, B:105:0x0145, B:107:0x0150, B:109:0x0156, B:117:0x00f7, B:118:0x0163, B:120:0x0167, B:123:0x016f, B:124:0x0177, B:126:0x017d, B:128:0x0183, B:201:0x0189, B:204:0x0194, B:131:0x0198, B:191:0x01a0, B:193:0x01a6, B:196:0x01ac, B:134:0x01b2, B:146:0x01b8, B:153:0x01c4, B:181:0x01d2, B:157:0x0200, B:159:0x0208, B:175:0x0215, B:163:0x0221, B:166:0x0229, B:169:0x022f, B:178:0x021a, B:179:0x020e, B:186:0x01df, B:187:0x01e2, B:137:0x01e3, B:138:0x01ea, B:141:0x01f7, B:209:0x0235, B:214:0x023c, B:216:0x0254, B:218:0x0258, B:220:0x025f, B:223:0x0266, B:225:0x0273, B:227:0x027f, B:229:0x0292, B:230:0x02a4, B:232:0x02ae, B:234:0x02b4, B:236:0x02ba), top: B:3:0x0001, outer: #8 }] */
        /* JADX WARN: Removed duplicated region for block: B:225:0x0273 A[Catch: all -> 0x02ca, CancelledKeyException -> 0x02cc, ClosedSelectorException -> 0x02d5, TryCatch #3 {ClosedSelectorException -> 0x02d5, blocks: (B:4:0x0001, B:9:0x000e, B:10:0x0014, B:12:0x0019, B:24:0x00a9, B:26:0x00b1, B:29:0x00be, B:33:0x00c3, B:36:0x00b7, B:78:0x00ca, B:83:0x00d2, B:85:0x00df, B:87:0x00e9, B:113:0x00ed, B:114:0x00fc, B:89:0x0100, B:91:0x0113, B:101:0x012c, B:103:0x013e, B:105:0x0145, B:107:0x0150, B:109:0x0156, B:117:0x00f7, B:118:0x0163, B:120:0x0167, B:123:0x016f, B:124:0x0177, B:126:0x017d, B:128:0x0183, B:201:0x0189, B:204:0x0194, B:131:0x0198, B:191:0x01a0, B:193:0x01a6, B:196:0x01ac, B:134:0x01b2, B:146:0x01b8, B:153:0x01c4, B:181:0x01d2, B:157:0x0200, B:159:0x0208, B:175:0x0215, B:163:0x0221, B:166:0x0229, B:169:0x022f, B:178:0x021a, B:179:0x020e, B:186:0x01df, B:187:0x01e2, B:137:0x01e3, B:138:0x01ea, B:141:0x01f7, B:209:0x0235, B:214:0x023c, B:216:0x0254, B:218:0x0258, B:220:0x025f, B:223:0x0266, B:225:0x0273, B:227:0x027f, B:229:0x0292, B:230:0x02a4, B:232:0x02ae, B:234:0x02b4, B:236:0x02ba), top: B:3:0x0001, outer: #8 }] */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00b1 A[Catch: all -> 0x02ca, CancelledKeyException -> 0x02cc, ClosedSelectorException -> 0x02d5, TryCatch #3 {ClosedSelectorException -> 0x02d5, blocks: (B:4:0x0001, B:9:0x000e, B:10:0x0014, B:12:0x0019, B:24:0x00a9, B:26:0x00b1, B:29:0x00be, B:33:0x00c3, B:36:0x00b7, B:78:0x00ca, B:83:0x00d2, B:85:0x00df, B:87:0x00e9, B:113:0x00ed, B:114:0x00fc, B:89:0x0100, B:91:0x0113, B:101:0x012c, B:103:0x013e, B:105:0x0145, B:107:0x0150, B:109:0x0156, B:117:0x00f7, B:118:0x0163, B:120:0x0167, B:123:0x016f, B:124:0x0177, B:126:0x017d, B:128:0x0183, B:201:0x0189, B:204:0x0194, B:131:0x0198, B:191:0x01a0, B:193:0x01a6, B:196:0x01ac, B:134:0x01b2, B:146:0x01b8, B:153:0x01c4, B:181:0x01d2, B:157:0x0200, B:159:0x0208, B:175:0x0215, B:163:0x0221, B:166:0x0229, B:169:0x022f, B:178:0x021a, B:179:0x020e, B:186:0x01df, B:187:0x01e2, B:137:0x01e3, B:138:0x01ea, B:141:0x01f7, B:209:0x0235, B:214:0x023c, B:216:0x0254, B:218:0x0258, B:220:0x025f, B:223:0x0266, B:225:0x0273, B:227:0x027f, B:229:0x0292, B:230:0x02a4, B:232:0x02ae, B:234:0x02b4, B:236:0x02ba), top: B:3:0x0001, outer: #8 }] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00cf A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00b7 A[Catch: all -> 0x02ca, CancelledKeyException -> 0x02cc, ClosedSelectorException -> 0x02d5, TRY_LEAVE, TryCatch #3 {ClosedSelectorException -> 0x02d5, blocks: (B:4:0x0001, B:9:0x000e, B:10:0x0014, B:12:0x0019, B:24:0x00a9, B:26:0x00b1, B:29:0x00be, B:33:0x00c3, B:36:0x00b7, B:78:0x00ca, B:83:0x00d2, B:85:0x00df, B:87:0x00e9, B:113:0x00ed, B:114:0x00fc, B:89:0x0100, B:91:0x0113, B:101:0x012c, B:103:0x013e, B:105:0x0145, B:107:0x0150, B:109:0x0156, B:117:0x00f7, B:118:0x0163, B:120:0x0167, B:123:0x016f, B:124:0x0177, B:126:0x017d, B:128:0x0183, B:201:0x0189, B:204:0x0194, B:131:0x0198, B:191:0x01a0, B:193:0x01a6, B:196:0x01ac, B:134:0x01b2, B:146:0x01b8, B:153:0x01c4, B:181:0x01d2, B:157:0x0200, B:159:0x0208, B:175:0x0215, B:163:0x0221, B:166:0x0229, B:169:0x022f, B:178:0x021a, B:179:0x020e, B:186:0x01df, B:187:0x01e2, B:137:0x01e3, B:138:0x01ea, B:141:0x01f7, B:209:0x0235, B:214:0x023c, B:216:0x0254, B:218:0x0258, B:220:0x025f, B:223:0x0266, B:225:0x0273, B:227:0x027f, B:229:0x0292, B:230:0x02a4, B:232:0x02ae, B:234:0x02b4, B:236:0x02ba), top: B:3:0x0001, outer: #8 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void doSelect() throws IOException {
            Selector selector;
            long currentTimeMillis;
            Timeout.Task expired;
            SocketChannel socketChannel;
            Object poll;
            ByteChannel byteChannel;
            try {
                try {
                    try {
                        this._selecting = Thread.currentThread();
                        selector = this._selector;
                        if (selector == null) {
                            return;
                        }
                        int size = this._changes.size();
                        while (true) {
                            int i = size - 1;
                            if (size <= 0 || (poll = this._changes.poll()) == null) {
                                break;
                            }
                            try {
                                try {
                                } catch (CancelledKeyException e) {
                                    SelectorManager.LOG.ignore(e);
                                }
                            } catch (Throwable th) {
                                th = th;
                                byteChannel = null;
                            }
                            if (poll instanceof EndPoint) {
                                SelectChannelEndPoint selectChannelEndPoint = (SelectChannelEndPoint) poll;
                                byteChannel = selectChannelEndPoint.getChannel();
                                try {
                                    selectChannelEndPoint.doUpdateKey();
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (SelectorManager.this.isRunning()) {
                                    }
                                    if (byteChannel != null) {
                                    }
                                    size = i;
                                }
                                size = i;
                            } else if (poll instanceof ChannelAndAttachment) {
                                ChannelAndAttachment channelAndAttachment = (ChannelAndAttachment) poll;
                                SelectableChannel selectableChannel = channelAndAttachment._channel;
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
                                } catch (Throwable th3) {
                                    th = th3;
                                    byteChannel = selectableChannel;
                                    if (SelectorManager.this.isRunning()) {
                                    }
                                    if (byteChannel != null) {
                                    }
                                    size = i;
                                }
                                size = i;
                            } else {
                                if (poll instanceof SocketChannel) {
                                    SocketChannel socketChannel2 = (SocketChannel) poll;
                                    try {
                                        SelectionKey register2 = socketChannel2.register(selector, 1, null);
                                        SelectChannelEndPoint createEndPoint2 = createEndPoint(socketChannel2, register2);
                                        register2.attach(createEndPoint2);
                                        createEndPoint2.schedule();
                                    } catch (Throwable th4) {
                                        byteChannel = socketChannel2;
                                        th = th4;
                                        if (SelectorManager.this.isRunning()) {
                                            SelectorManager.LOG.warn(th);
                                        } else {
                                            SelectorManager.LOG.debug(th);
                                        }
                                        if (byteChannel != null) {
                                            try {
                                                byteChannel.close();
                                            } catch (IOException e2) {
                                                SelectorManager.LOG.debug(e2);
                                            }
                                        }
                                        size = i;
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
                                size = i;
                            }
                        }
                    } catch (ClosedSelectorException e3) {
                        if (SelectorManager.this.isRunning()) {
                            SelectorManager.LOG.warn(e3);
                        } else {
                            SelectorManager.LOG.ignore(e3);
                        }
                    }
                } catch (CancelledKeyException e4) {
                    SelectorManager.LOG.ignore(e4);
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
                                        } catch (Exception e5) {
                                            SelectorManager.this.connectionFailed(socketChannel, e5, attachment);
                                        }
                                        if (socketChannel.finishConnect()) {
                                            try {
                                                selectionKey.interestOps(1);
                                                SelectChannelEndPoint createEndPoint3 = createEndPoint(socketChannel, selectionKey);
                                                selectionKey.attach(createEndPoint3);
                                                createEndPoint3.schedule();
                                            } catch (Exception e6) {
                                                e = e6;
                                                if (SelectorManager.this.isRunning()) {
                                                    SelectorManager.LOG.warn(e);
                                                } else {
                                                    SelectorManager.LOG.ignore(e);
                                                }
                                                if (socketChannel != null) {
                                                    try {
                                                        socketChannel.close();
                                                    } catch (IOException e7) {
                                                        SelectorManager.LOG.debug(e7);
                                                    }
                                                }
                                                if (selectionKey != null && !(selectionKey.channel() instanceof ServerSocketChannel) && selectionKey.isValid()) {
                                                    selectionKey.cancel();
                                                }
                                            }
                                        } else {
                                            selectionKey.cancel();
                                        }
                                    } catch (Throwable th5) {
                                        selectionKey.cancel();
                                        throw th5;
                                        break;
                                    }
                                } else {
                                    SelectChannelEndPoint createEndPoint4 = createEndPoint((SocketChannel) selectionKey.channel(), selectionKey);
                                    selectionKey.attach(createEndPoint4);
                                    if (selectionKey.isReadable()) {
                                        createEndPoint4.schedule();
                                    }
                                }
                            }
                        } catch (CancelledKeyException e8) {
                            SelectorManager.LOG.ignore(e8);
                        }
                    } catch (Exception e9) {
                        e = e9;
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
                        {
                            SelectSet.this = this;
                        }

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
                        int i2 = this._busySelects + 1;
                        this._busySelects = i2;
                        if (i2 > SelectorManager.__MAX_SELECTS) {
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
            } finally {
                this._selecting = null;
            }
        }

        public void renewSelector() {
            try {
                synchronized (this) {
                    Selector selector = this._selector;
                    if (selector == null) {
                        return;
                    }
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
            if (!(task instanceof Runnable)) {
                throw new IllegalArgumentException("!Runnable");
            }
            this._timeout.schedule(task, j);
        }

        public void cancelTimeout(Timeout.Task task) {
            task.cancel();
        }

        public void wakeup() {
            try {
                Selector selector = this._selector;
                if (selector == null) {
                    return;
                }
                selector.wakeup();
            } catch (Exception unused) {
                addChange(new ChangeTask() { // from class: org.eclipse.jetty.io.nio.SelectorManager.SelectSet.2
                    {
                        SelectSet.this = this;
                    }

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
        /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.StackTraceElement] */
        @Override // org.eclipse.jetty.util.component.Dumpable
        public void dump(Appendable appendable, String str) throws IOException {
            ?? r4;
            appendable.append(String.valueOf(this)).append(" id=").append(String.valueOf(this._setID)).append("\n");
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
                    {
                        SelectSet.this = this;
                    }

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

    /* loaded from: classes5.dex */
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
