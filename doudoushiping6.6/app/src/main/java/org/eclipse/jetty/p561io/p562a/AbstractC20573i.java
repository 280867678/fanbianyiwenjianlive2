package org.eclipse.jetty.p561io.p562a;

import com.google.android.exoplayer2.extractor.p200d.C6115a;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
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
import org.eclipse.jetty.p561io.AbstractC20591d;
import org.eclipse.jetty.p561io.AbstractC20602l;
import org.eclipse.jetty.p561io.AbstractC20603m;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.util.C20976v;
import org.eclipse.jetty.util.p573b.AbstractC20884a;
import org.eclipse.jetty.util.p573b.AbstractC20893e;
import org.eclipse.jetty.util.p573b.C20886b;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p579h.C20946e;

/* renamed from: org.eclipse.jetty.io.a.i */
/* loaded from: classes.dex */
public abstract class AbstractC20573i extends AbstractC20884a implements AbstractC20893e {

    /* renamed from: f */
    private int f63893f;

    /* renamed from: g */
    private int f63894g;

    /* renamed from: h */
    private long f63895h;

    /* renamed from: i */
    private C20577c[] f63896i;

    /* renamed from: j */
    private int f63897j = 1;

    /* renamed from: k */
    private volatile int f63898k = 0;

    /* renamed from: l */
    private boolean f63899l = true;

    /* renamed from: m */
    private int f63900m = 0;

    /* renamed from: c */
    public static final AbstractC20904e f63890c = C20902d.m3423e("org.eclipse.jetty.io.nio");

    /* renamed from: a */
    private static final int f63888a = Integer.getInteger("org.eclipse.jetty.io.nio.MONITOR_PERIOD", 1000).intValue();

    /* renamed from: b */
    private static final int f63889b = Integer.getInteger("org.eclipse.jetty.io.nio.MAX_SELECTS", (int) C6115a.f18327b).intValue();

    /* renamed from: d */
    private static final int f63891d = Integer.getInteger("org.eclipse.jetty.io.nio.BUSY_PAUSE", 50).intValue();

    /* renamed from: e */
    private static final int f63892e = Integer.getInteger("org.eclipse.jetty.io.nio.IDLE_TICK", 400).intValue();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.io.a.i$a */
    /* loaded from: classes.dex */
    public interface AbstractRunnableC20575a extends Runnable {
    }

    /* renamed from: a */
    public abstract AbstractC20563a mo4544a(SocketChannel socketChannel, AbstractC20591d dVar, Object obj);

    /* renamed from: a */
    protected abstract C20570h mo4545a(SocketChannel socketChannel, C20577c cVar, SelectionKey selectionKey) throws IOException;

    /* renamed from: a */
    protected abstract void mo4543a(C20570h hVar);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract void mo4542a(AbstractC20602l lVar, AbstractC20603m mVar);

    /* renamed from: a */
    public abstract boolean mo4546a(Runnable runnable);

    /* renamed from: b */
    protected abstract void mo4541b(C20570h hVar);

    /* renamed from: a */
    public void m5564a(long j) {
        this.f63893f = (int) j;
    }

    /* renamed from: a */
    public void m5565a(int i) {
        this.f63897j = i;
        this.f63895h = (this.f63895h * this.f63897j) / this.f63897j;
    }

    /* renamed from: a */
    public long m5566a() {
        return this.f63893f;
    }

    /* renamed from: b */
    public int m5557b() {
        return this.f63897j;
    }

    /* renamed from: b */
    public C20577c m5556b(int i) {
        return this.f63896i[i];
    }

    /* renamed from: a */
    public void m5561a(SocketChannel socketChannel, Object obj) {
        int i = this.f63898k;
        this.f63898k = i + 1;
        if (i < 0) {
            i = -i;
        }
        int i2 = i % this.f63897j;
        C20577c[] cVarArr = this.f63896i;
        if (cVarArr != null) {
            C20577c cVar = cVarArr[i2];
            cVar.m5539a(socketChannel, obj);
            cVar.m5529d();
        }
    }

    /* renamed from: a */
    public void m5562a(SocketChannel socketChannel) {
        int i = this.f63898k;
        this.f63898k = i + 1;
        if (i < 0) {
            i = -i;
        }
        int i2 = i % this.f63897j;
        C20577c[] cVarArr = this.f63896i;
        if (cVarArr != null) {
            C20577c cVar = cVarArr[i2];
            cVar.m5540a(socketChannel);
            cVar.m5529d();
        }
    }

    /* renamed from: a */
    public void m5563a(ServerSocketChannel serverSocketChannel) {
        int i = this.f63898k;
        this.f63898k = i + 1;
        if (i < 0) {
            i = -i;
        }
        C20577c cVar = this.f63896i[i % this.f63897j];
        cVar.m5540a(serverSocketChannel);
        cVar.m5529d();
    }

    /* renamed from: c */
    public int m5553c() {
        return this.f63900m;
    }

    /* renamed from: c */
    public void m5552c(int i) {
        this.f63900m = i;
    }

    /* renamed from: d */
    public long m5549d() {
        return this.f63895h * this.f63897j;
    }

    /* renamed from: b */
    public void m5555b(long j) {
        int i = this.f63897j;
        this.f63895h = ((j + i) - 1) / i;
    }

    /* renamed from: e */
    public long m5547e() {
        return this.f63894g;
    }

    /* renamed from: c */
    public void m5551c(long j) {
        this.f63894g = (int) j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        this.f63896i = new C20577c[this.f63897j];
        int i = 0;
        while (true) {
            C20577c[] cVarArr = this.f63896i;
            if (i >= cVarArr.length) {
                break;
            }
            cVarArr[i] = new C20577c(i);
            i++;
        }
        super.doStart();
        for (final int i2 = 0; i2 < m5557b(); i2++) {
            if (!mo4546a(new Runnable() { // from class: org.eclipse.jetty.io.a.i.1
                @Override // java.lang.Runnable
                public void run() {
                    String name = Thread.currentThread().getName();
                    int priority = Thread.currentThread().getPriority();
                    try {
                        C20577c[] cVarArr2 = AbstractC20573i.this.f63896i;
                        if (cVarArr2 == null) {
                            AbstractC20573i.f63890c.mo3394c("Stopped {} on {}", Thread.currentThread(), this);
                            Thread.currentThread().setName(name);
                            if (AbstractC20573i.this.m5553c() != 0) {
                                Thread.currentThread().setPriority(priority);
                                return;
                            }
                            return;
                        }
                        C20577c cVar = cVarArr2[i2];
                        Thread currentThread = Thread.currentThread();
                        currentThread.setName(name + " Selector" + i2);
                        if (AbstractC20573i.this.m5553c() != 0) {
                            Thread.currentThread().setPriority(Thread.currentThread().getPriority() + AbstractC20573i.this.m5553c());
                        }
                        AbstractC20573i.f63890c.mo3394c("Starting {} on {}", Thread.currentThread(), this);
                        while (AbstractC20573i.this.isRunning()) {
                            try {
                                cVar.m5541a();
                            } catch (IOException e) {
                                AbstractC20573i.f63890c.mo3390d(e);
                            } catch (Exception e2) {
                                AbstractC20573i.f63890c.mo3407a(e2);
                            }
                        }
                        AbstractC20573i.f63890c.mo3394c("Stopped {} on {}", Thread.currentThread(), this);
                        Thread.currentThread().setName(name);
                        if (AbstractC20573i.this.m5553c() != 0) {
                            Thread.currentThread().setPriority(priority);
                        }
                    } catch (Throwable th) {
                        AbstractC20573i.f63890c.mo3394c("Stopped {} on {}", Thread.currentThread(), this);
                        Thread.currentThread().setName(name);
                        if (AbstractC20573i.this.m5553c() != 0) {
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
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        C20577c[] cVarArr = this.f63896i;
        this.f63896i = null;
        if (cVarArr != null) {
            for (C20577c cVar : cVarArr) {
                if (cVar != null) {
                    cVar.m5527f();
                }
            }
        }
        super.doStop();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo5560a(SocketChannel socketChannel, Throwable th, Object obj) {
        AbstractC20904e eVar = f63890c;
        eVar.mo3414a(th + C16737c.f52602r + socketChannel + C16737c.f52602r + obj, new Object[0]);
        f63890c.mo3393c(th);
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: m */
    public String mo3150m() {
        return C20886b.m3490a((AbstractC20893e) this);
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: a */
    public void mo3151a(Appendable appendable, String str) throws IOException {
        C20886b.m3494a(appendable, this);
        C20886b.m3493a(appendable, str, C20976v.m2934a(this.f63896i));
    }

    /* renamed from: org.eclipse.jetty.io.a.i$c */
    /* loaded from: classes.dex */
    public class C20577c implements AbstractC20893e {

        /* renamed from: b */
        private final int f63906b;

        /* renamed from: f */
        private volatile Thread f63910f;

        /* renamed from: g */
        private int f63911g;

        /* renamed from: i */
        private boolean f63913i;

        /* renamed from: j */
        private boolean f63914j;

        /* renamed from: d */
        private final ConcurrentLinkedQueue<Object> f63908d = new ConcurrentLinkedQueue<>();

        /* renamed from: l */
        private ConcurrentMap<C20570h, Object> f63916l = new ConcurrentHashMap();

        /* renamed from: k */
        private volatile long f63915k = System.currentTimeMillis();

        /* renamed from: c */
        private final C20946e f63907c = new C20946e(this);

        /* renamed from: e */
        private volatile Selector f63909e = Selector.open();

        /* renamed from: h */
        private long f63912h = System.currentTimeMillis() + AbstractC20573i.f63888a;

        C20577c(int i) throws Exception {
            this.f63906b = i;
            this.f63907c.m3138a(0L);
        }

        /* renamed from: a */
        public void m5540a(Object obj) {
            this.f63908d.add(obj);
        }

        /* renamed from: a */
        public void m5539a(SelectableChannel selectableChannel, Object obj) {
            if (obj == null) {
                m5540a(selectableChannel);
            } else if (obj instanceof AbstractC20604n) {
                m5540a(obj);
            } else {
                m5540a(new C20576b(selectableChannel, obj));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:57:0x00d1, code lost:
            r2 = r1.selectNow();
            r5 = java.lang.System.currentTimeMillis();
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00dc, code lost:
            if (r2 != 0) goto L90;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00e6, code lost:
            if (r1.selectedKeys().isEmpty() == false) goto L90;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00ea, code lost:
            if (r14.f63913i == false) goto L67;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x00ec, code lost:
            java.lang.Thread.sleep(org.eclipse.jetty.p561io.p562a.AbstractC20573i.f63891d);
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00f5, code lost:
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00f6, code lost:
            org.eclipse.jetty.p561io.p562a.AbstractC20573i.f63890c.mo3390d(r2);
         */
        /* JADX WARN: Removed duplicated region for block: B:134:0x020b A[Catch: all -> 0x02cd, CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, TryCatch #1 {ClosedSelectorException -> 0x02d8, blocks: (B:3:0x0001, B:7:0x000e, B:8:0x0014, B:10:0x0019, B:12:0x0021, B:14:0x0025, B:15:0x002b, B:18:0x0034, B:20:0x0038, B:21:0x003c, B:23:0x0042, B:25:0x004b, B:26:0x005e, B:28:0x0064, B:30:0x006d, B:32:0x0071, B:33:0x0073, B:36:0x0086, B:38:0x008a, B:39:0x0090, B:41:0x0094, B:42:0x009c, B:43:0x00a5, B:46:0x00a8, B:48:0x00b0, B:49:0x00b6, B:51:0x00bd, B:53:0x00c2, B:55:0x00c9, B:57:0x00d1, B:59:0x00de, B:61:0x00e8, B:63:0x00ec, B:65:0x00f6, B:66:0x00fb, B:67:0x00ff, B:69:0x0112, B:81:0x012b, B:83:0x013d, B:85:0x0144, B:87:0x014f, B:89:0x0155, B:90:0x0162, B:92:0x0166, B:95:0x016e, B:96:0x0176, B:98:0x017c, B:99:0x0182, B:101:0x0188, B:103:0x0193, B:104:0x0197, B:106:0x019f, B:108:0x01a5, B:110:0x01ab, B:111:0x01b1, B:113:0x01b7, B:116:0x01c3, B:117:0x01d1, B:122:0x01e0, B:123:0x01e3, B:124:0x01e4, B:125:0x01ea, B:127:0x01f7, B:132:0x0203, B:134:0x020b, B:135:0x0211, B:137:0x0218, B:139:0x021d, B:141:0x0224, B:143:0x022c, B:145:0x0232, B:147:0x0238, B:148:0x023f, B:150:0x0257, B:152:0x025b, B:153:0x0262, B:154:0x0269, B:156:0x0276, B:158:0x0282, B:160:0x0295, B:162:0x02a7, B:163:0x02b1, B:165:0x02b7, B:167:0x02bd), top: B:184:0x0001, outer: #6 }] */
        /* JADX WARN: Removed duplicated region for block: B:135:0x0211 A[Catch: all -> 0x02cd, CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, TRY_LEAVE, TryCatch #1 {ClosedSelectorException -> 0x02d8, blocks: (B:3:0x0001, B:7:0x000e, B:8:0x0014, B:10:0x0019, B:12:0x0021, B:14:0x0025, B:15:0x002b, B:18:0x0034, B:20:0x0038, B:21:0x003c, B:23:0x0042, B:25:0x004b, B:26:0x005e, B:28:0x0064, B:30:0x006d, B:32:0x0071, B:33:0x0073, B:36:0x0086, B:38:0x008a, B:39:0x0090, B:41:0x0094, B:42:0x009c, B:43:0x00a5, B:46:0x00a8, B:48:0x00b0, B:49:0x00b6, B:51:0x00bd, B:53:0x00c2, B:55:0x00c9, B:57:0x00d1, B:59:0x00de, B:61:0x00e8, B:63:0x00ec, B:65:0x00f6, B:66:0x00fb, B:67:0x00ff, B:69:0x0112, B:81:0x012b, B:83:0x013d, B:85:0x0144, B:87:0x014f, B:89:0x0155, B:90:0x0162, B:92:0x0166, B:95:0x016e, B:96:0x0176, B:98:0x017c, B:99:0x0182, B:101:0x0188, B:103:0x0193, B:104:0x0197, B:106:0x019f, B:108:0x01a5, B:110:0x01ab, B:111:0x01b1, B:113:0x01b7, B:116:0x01c3, B:117:0x01d1, B:122:0x01e0, B:123:0x01e3, B:124:0x01e4, B:125:0x01ea, B:127:0x01f7, B:132:0x0203, B:134:0x020b, B:135:0x0211, B:137:0x0218, B:139:0x021d, B:141:0x0224, B:143:0x022c, B:145:0x0232, B:147:0x0238, B:148:0x023f, B:150:0x0257, B:152:0x025b, B:153:0x0262, B:154:0x0269, B:156:0x0276, B:158:0x0282, B:160:0x0295, B:162:0x02a7, B:163:0x02b1, B:165:0x02b7, B:167:0x02bd), top: B:184:0x0001, outer: #6 }] */
        /* JADX WARN: Removed duplicated region for block: B:150:0x0257 A[Catch: all -> 0x02cd, CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, TryCatch #1 {ClosedSelectorException -> 0x02d8, blocks: (B:3:0x0001, B:7:0x000e, B:8:0x0014, B:10:0x0019, B:12:0x0021, B:14:0x0025, B:15:0x002b, B:18:0x0034, B:20:0x0038, B:21:0x003c, B:23:0x0042, B:25:0x004b, B:26:0x005e, B:28:0x0064, B:30:0x006d, B:32:0x0071, B:33:0x0073, B:36:0x0086, B:38:0x008a, B:39:0x0090, B:41:0x0094, B:42:0x009c, B:43:0x00a5, B:46:0x00a8, B:48:0x00b0, B:49:0x00b6, B:51:0x00bd, B:53:0x00c2, B:55:0x00c9, B:57:0x00d1, B:59:0x00de, B:61:0x00e8, B:63:0x00ec, B:65:0x00f6, B:66:0x00fb, B:67:0x00ff, B:69:0x0112, B:81:0x012b, B:83:0x013d, B:85:0x0144, B:87:0x014f, B:89:0x0155, B:90:0x0162, B:92:0x0166, B:95:0x016e, B:96:0x0176, B:98:0x017c, B:99:0x0182, B:101:0x0188, B:103:0x0193, B:104:0x0197, B:106:0x019f, B:108:0x01a5, B:110:0x01ab, B:111:0x01b1, B:113:0x01b7, B:116:0x01c3, B:117:0x01d1, B:122:0x01e0, B:123:0x01e3, B:124:0x01e4, B:125:0x01ea, B:127:0x01f7, B:132:0x0203, B:134:0x020b, B:135:0x0211, B:137:0x0218, B:139:0x021d, B:141:0x0224, B:143:0x022c, B:145:0x0232, B:147:0x0238, B:148:0x023f, B:150:0x0257, B:152:0x025b, B:153:0x0262, B:154:0x0269, B:156:0x0276, B:158:0x0282, B:160:0x0295, B:162:0x02a7, B:163:0x02b1, B:165:0x02b7, B:167:0x02bd), top: B:184:0x0001, outer: #6 }] */
        /* JADX WARN: Removed duplicated region for block: B:156:0x0276 A[Catch: all -> 0x02cd, CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, TryCatch #1 {ClosedSelectorException -> 0x02d8, blocks: (B:3:0x0001, B:7:0x000e, B:8:0x0014, B:10:0x0019, B:12:0x0021, B:14:0x0025, B:15:0x002b, B:18:0x0034, B:20:0x0038, B:21:0x003c, B:23:0x0042, B:25:0x004b, B:26:0x005e, B:28:0x0064, B:30:0x006d, B:32:0x0071, B:33:0x0073, B:36:0x0086, B:38:0x008a, B:39:0x0090, B:41:0x0094, B:42:0x009c, B:43:0x00a5, B:46:0x00a8, B:48:0x00b0, B:49:0x00b6, B:51:0x00bd, B:53:0x00c2, B:55:0x00c9, B:57:0x00d1, B:59:0x00de, B:61:0x00e8, B:63:0x00ec, B:65:0x00f6, B:66:0x00fb, B:67:0x00ff, B:69:0x0112, B:81:0x012b, B:83:0x013d, B:85:0x0144, B:87:0x014f, B:89:0x0155, B:90:0x0162, B:92:0x0166, B:95:0x016e, B:96:0x0176, B:98:0x017c, B:99:0x0182, B:101:0x0188, B:103:0x0193, B:104:0x0197, B:106:0x019f, B:108:0x01a5, B:110:0x01ab, B:111:0x01b1, B:113:0x01b7, B:116:0x01c3, B:117:0x01d1, B:122:0x01e0, B:123:0x01e3, B:124:0x01e4, B:125:0x01ea, B:127:0x01f7, B:132:0x0203, B:134:0x020b, B:135:0x0211, B:137:0x0218, B:139:0x021d, B:141:0x0224, B:143:0x022c, B:145:0x0232, B:147:0x0238, B:148:0x023f, B:150:0x0257, B:152:0x025b, B:153:0x0262, B:154:0x0269, B:156:0x0276, B:158:0x0282, B:160:0x0295, B:162:0x02a7, B:163:0x02b1, B:165:0x02b7, B:167:0x02bd), top: B:184:0x0001, outer: #6 }] */
        /* JADX WARN: Removed duplicated region for block: B:204:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:206:0x0218 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:216:0x00ce A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00b0 A[Catch: all -> 0x02cd, CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, TryCatch #1 {ClosedSelectorException -> 0x02d8, blocks: (B:3:0x0001, B:7:0x000e, B:8:0x0014, B:10:0x0019, B:12:0x0021, B:14:0x0025, B:15:0x002b, B:18:0x0034, B:20:0x0038, B:21:0x003c, B:23:0x0042, B:25:0x004b, B:26:0x005e, B:28:0x0064, B:30:0x006d, B:32:0x0071, B:33:0x0073, B:36:0x0086, B:38:0x008a, B:39:0x0090, B:41:0x0094, B:42:0x009c, B:43:0x00a5, B:46:0x00a8, B:48:0x00b0, B:49:0x00b6, B:51:0x00bd, B:53:0x00c2, B:55:0x00c9, B:57:0x00d1, B:59:0x00de, B:61:0x00e8, B:63:0x00ec, B:65:0x00f6, B:66:0x00fb, B:67:0x00ff, B:69:0x0112, B:81:0x012b, B:83:0x013d, B:85:0x0144, B:87:0x014f, B:89:0x0155, B:90:0x0162, B:92:0x0166, B:95:0x016e, B:96:0x0176, B:98:0x017c, B:99:0x0182, B:101:0x0188, B:103:0x0193, B:104:0x0197, B:106:0x019f, B:108:0x01a5, B:110:0x01ab, B:111:0x01b1, B:113:0x01b7, B:116:0x01c3, B:117:0x01d1, B:122:0x01e0, B:123:0x01e3, B:124:0x01e4, B:125:0x01ea, B:127:0x01f7, B:132:0x0203, B:134:0x020b, B:135:0x0211, B:137:0x0218, B:139:0x021d, B:141:0x0224, B:143:0x022c, B:145:0x0232, B:147:0x0238, B:148:0x023f, B:150:0x0257, B:152:0x025b, B:153:0x0262, B:154:0x0269, B:156:0x0276, B:158:0x0282, B:160:0x0295, B:162:0x02a7, B:163:0x02b1, B:165:0x02b7, B:167:0x02bd), top: B:184:0x0001, outer: #6 }] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00b6 A[Catch: all -> 0x02cd, CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, TRY_LEAVE, TryCatch #1 {ClosedSelectorException -> 0x02d8, blocks: (B:3:0x0001, B:7:0x000e, B:8:0x0014, B:10:0x0019, B:12:0x0021, B:14:0x0025, B:15:0x002b, B:18:0x0034, B:20:0x0038, B:21:0x003c, B:23:0x0042, B:25:0x004b, B:26:0x005e, B:28:0x0064, B:30:0x006d, B:32:0x0071, B:33:0x0073, B:36:0x0086, B:38:0x008a, B:39:0x0090, B:41:0x0094, B:42:0x009c, B:43:0x00a5, B:46:0x00a8, B:48:0x00b0, B:49:0x00b6, B:51:0x00bd, B:53:0x00c2, B:55:0x00c9, B:57:0x00d1, B:59:0x00de, B:61:0x00e8, B:63:0x00ec, B:65:0x00f6, B:66:0x00fb, B:67:0x00ff, B:69:0x0112, B:81:0x012b, B:83:0x013d, B:85:0x0144, B:87:0x014f, B:89:0x0155, B:90:0x0162, B:92:0x0166, B:95:0x016e, B:96:0x0176, B:98:0x017c, B:99:0x0182, B:101:0x0188, B:103:0x0193, B:104:0x0197, B:106:0x019f, B:108:0x01a5, B:110:0x01ab, B:111:0x01b1, B:113:0x01b7, B:116:0x01c3, B:117:0x01d1, B:122:0x01e0, B:123:0x01e3, B:124:0x01e4, B:125:0x01ea, B:127:0x01f7, B:132:0x0203, B:134:0x020b, B:135:0x0211, B:137:0x0218, B:139:0x021d, B:141:0x0224, B:143:0x022c, B:145:0x0232, B:147:0x0238, B:148:0x023f, B:150:0x0257, B:152:0x025b, B:153:0x0262, B:154:0x0269, B:156:0x0276, B:158:0x0282, B:160:0x0295, B:162:0x02a7, B:163:0x02b1, B:165:0x02b7, B:167:0x02bd), top: B:184:0x0001, outer: #6 }] */
        /* JADX WARN: Removed duplicated region for block: B:98:0x017c A[Catch: all -> 0x02cd, CancelledKeyException -> 0x02cf, ClosedSelectorException -> 0x02d8, TRY_LEAVE, TryCatch #1 {ClosedSelectorException -> 0x02d8, blocks: (B:3:0x0001, B:7:0x000e, B:8:0x0014, B:10:0x0019, B:12:0x0021, B:14:0x0025, B:15:0x002b, B:18:0x0034, B:20:0x0038, B:21:0x003c, B:23:0x0042, B:25:0x004b, B:26:0x005e, B:28:0x0064, B:30:0x006d, B:32:0x0071, B:33:0x0073, B:36:0x0086, B:38:0x008a, B:39:0x0090, B:41:0x0094, B:42:0x009c, B:43:0x00a5, B:46:0x00a8, B:48:0x00b0, B:49:0x00b6, B:51:0x00bd, B:53:0x00c2, B:55:0x00c9, B:57:0x00d1, B:59:0x00de, B:61:0x00e8, B:63:0x00ec, B:65:0x00f6, B:66:0x00fb, B:67:0x00ff, B:69:0x0112, B:81:0x012b, B:83:0x013d, B:85:0x0144, B:87:0x014f, B:89:0x0155, B:90:0x0162, B:92:0x0166, B:95:0x016e, B:96:0x0176, B:98:0x017c, B:99:0x0182, B:101:0x0188, B:103:0x0193, B:104:0x0197, B:106:0x019f, B:108:0x01a5, B:110:0x01ab, B:111:0x01b1, B:113:0x01b7, B:116:0x01c3, B:117:0x01d1, B:122:0x01e0, B:123:0x01e3, B:124:0x01e4, B:125:0x01ea, B:127:0x01f7, B:132:0x0203, B:134:0x020b, B:135:0x0211, B:137:0x0218, B:139:0x021d, B:141:0x0224, B:143:0x022c, B:145:0x0232, B:147:0x0238, B:148:0x023f, B:150:0x0257, B:152:0x025b, B:153:0x0262, B:154:0x0269, B:156:0x0276, B:158:0x0282, B:160:0x0295, B:162:0x02a7, B:163:0x02b1, B:165:0x02b7, B:167:0x02bd), top: B:184:0x0001, outer: #6 }] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m5541a() throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 755
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.p561io.p562a.AbstractC20573i.C20577c.m5541a():void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public void m5526g() {
            try {
                synchronized (this) {
                    Selector selector = this.f63909e;
                    if (selector != null) {
                        Selector open = Selector.open();
                        for (SelectionKey selectionKey : selector.keys()) {
                            if (selectionKey.isValid() && selectionKey.interestOps() != 0) {
                                SelectableChannel channel = selectionKey.channel();
                                Object attachment = selectionKey.attachment();
                                if (attachment == null) {
                                    m5540a(channel);
                                } else {
                                    m5539a(channel, attachment);
                                }
                            }
                        }
                        this.f63909e.close();
                        this.f63909e = open;
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException("recreating selector", e);
            }
        }

        /* renamed from: b */
        public AbstractC20573i m5532b() {
            return AbstractC20573i.this;
        }

        /* renamed from: c */
        public long m5530c() {
            return this.f63907c.m3131c();
        }

        /* renamed from: a */
        public void m5533a(C20946e.C20947a aVar, long j) {
            if (aVar instanceof Runnable) {
                this.f63907c.m3136a(aVar, j);
                return;
            }
            throw new IllegalArgumentException("!Runnable");
        }

        /* renamed from: a */
        public void m5534a(C20946e.C20947a aVar) {
            aVar.m3115e();
        }

        /* renamed from: d */
        public void m5529d() {
            try {
                Selector selector = this.f63909e;
                if (selector != null) {
                    selector.wakeup();
                }
            } catch (Exception unused) {
                m5540a(new AbstractRunnableC20575a() { // from class: org.eclipse.jetty.io.a.i.c.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C20577c.this.m5526g();
                    }
                });
                m5526g();
            }
        }

        /* renamed from: a */
        private C20570h m5538a(SocketChannel socketChannel, SelectionKey selectionKey) throws IOException {
            C20570h a = AbstractC20573i.this.mo4545a(socketChannel, this, selectionKey);
            AbstractC20573i.f63890c.mo3394c("created {}", a);
            AbstractC20573i.this.mo4543a(a);
            this.f63916l.put(a, this);
            return a;
        }

        /* renamed from: a */
        public void m5536a(C20570h hVar) {
            AbstractC20573i.f63890c.mo3394c("destroyEndPoint {}", hVar);
            this.f63916l.remove(hVar);
            AbstractC20573i.this.mo4541b(hVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: e */
        public Selector m5528e() {
            return this.f63909e;
        }

        /* renamed from: f */
        void m5527f() throws Exception {
            for (int i = 0; i < 100; i++) {
                try {
                    if (this.f63910f == null) {
                        break;
                    }
                    m5529d();
                    Thread.sleep(10L);
                } catch (Exception e) {
                    AbstractC20573i.f63890c.mo3390d(e);
                }
            }
            synchronized (this) {
                for (SelectionKey selectionKey : this.f63909e.keys()) {
                    if (selectionKey != null) {
                        Object attachment = selectionKey.attachment();
                        if (attachment instanceof AbstractC20604n) {
                            try {
                                ((AbstractC20604n) attachment).mo4644j();
                            } catch (IOException e2) {
                                AbstractC20573i.f63890c.mo3390d(e2);
                            }
                        }
                    }
                }
                this.f63907c.m3127f();
                try {
                    Selector selector = this.f63909e;
                    if (selector != null) {
                        selector.close();
                    }
                } catch (IOException e3) {
                    AbstractC20573i.f63890c.mo3390d(e3);
                }
                this.f63909e = null;
            }
        }

        @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
        /* renamed from: m */
        public String mo3150m() {
            return C20886b.m3490a((AbstractC20893e) this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.StackTraceElement] */
        @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
        /* renamed from: a */
        public void mo3151a(Appendable appendable, String str) throws IOException {
            ?? r4;
            appendable.append(String.valueOf(this)).append(" id=").append(String.valueOf(this.f63906b)).append("\n");
            Thread thread = this.f63910f;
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
            Selector selector = this.f63909e;
            if (selector != null) {
                final ArrayList arrayList = new ArrayList(selector.keys().size() * 2);
                arrayList.add(r4);
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                m5540a(new AbstractRunnableC20575a() { // from class: org.eclipse.jetty.io.a.i.c.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C20577c.this.m5537a((List<Object>) arrayList);
                        countDownLatch.countDown();
                    }
                });
                try {
                    countDownLatch.await(5L, TimeUnit.SECONDS);
                } catch (InterruptedException e) {
                    AbstractC20573i.f63890c.mo3390d(e);
                }
                C20886b.m3493a(appendable, str, arrayList);
            }
        }

        /* renamed from: a */
        public void m5537a(List<Object> list) {
            Selector selector = this.f63909e;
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
            Selector selector = this.f63909e;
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
    /* renamed from: org.eclipse.jetty.io.a.i$b */
    /* loaded from: classes.dex */
    public static class C20576b {

        /* renamed from: a */
        final SelectableChannel f63903a;

        /* renamed from: b */
        final Object f63904b;

        public C20576b(SelectableChannel selectableChannel, Object obj) {
            this.f63903a = selectableChannel;
            this.f63904b = obj;
        }
    }

    /* renamed from: f */
    public boolean m5546f() {
        return this.f63899l;
    }

    /* renamed from: a */
    public void m5558a(boolean z) {
        this.f63899l = z;
    }
}
