package org.eclipse.jetty.util.p579h;

import com.alipay.sdk.util.C2794j;
import com.blankj.utilcode.p116a.C3550e;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.eclipse.jetty.util.BlockingQueueC20929f;
import org.eclipse.jetty.util.p573b.AbstractC20884a;
import org.eclipse.jetty.util.p573b.AbstractC20893e;
import org.eclipse.jetty.util.p573b.C20886b;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p579h.AbstractC20944d;

/* renamed from: org.eclipse.jetty.util.h.b */
/* loaded from: classes.dex */
public class ExecutorC20939b extends AbstractC20884a implements Executor, AbstractC20893e, AbstractC20944d.AbstractC20945a {

    /* renamed from: a */
    private static final AbstractC20904e f65233a = C20902d.m3444a(ExecutorC20939b.class);

    /* renamed from: b */
    private final AtomicInteger f65234b;

    /* renamed from: c */
    private final AtomicInteger f65235c;

    /* renamed from: d */
    private final AtomicLong f65236d;

    /* renamed from: e */
    private final ConcurrentLinkedQueue<Thread> f65237e;

    /* renamed from: f */
    private final Object f65238f;

    /* renamed from: g */
    private BlockingQueue<Runnable> f65239g;

    /* renamed from: h */
    private String f65240h;

    /* renamed from: i */
    private int f65241i;

    /* renamed from: j */
    private int f65242j;

    /* renamed from: k */
    private int f65243k;

    /* renamed from: l */
    private int f65244l;

    /* renamed from: m */
    private int f65245m;

    /* renamed from: n */
    private boolean f65246n;

    /* renamed from: o */
    private int f65247o;

    /* renamed from: p */
    private boolean f65248p;

    /* renamed from: q */
    private Runnable f65249q;

    public ExecutorC20939b() {
        this.f65234b = new AtomicInteger();
        this.f65235c = new AtomicInteger();
        this.f65236d = new AtomicLong();
        this.f65237e = new ConcurrentLinkedQueue<>();
        this.f65238f = new Object();
        this.f65241i = C3550e.f10643c;
        this.f65242j = 254;
        this.f65243k = 8;
        this.f65244l = -1;
        this.f65245m = 5;
        this.f65246n = false;
        this.f65247o = 100;
        this.f65248p = false;
        this.f65249q = new Runnable() { // from class: org.eclipse.jetty.util.h.b.3
            /* JADX WARN: Code restructure failed: missing block: B:41:0x00ed, code lost:
                if (r1 == false) goto L55;
             */
            /* JADX WARN: Code restructure failed: missing block: B:54:0x010f, code lost:
                if (r1 != false) goto L56;
             */
            /* JADX WARN: Removed duplicated region for block: B:60:0x012b  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 324
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.p579h.ExecutorC20939b.RunnableC209423.run():void");
            }
        };
        this.f65240h = "qtp" + super.hashCode();
    }

    public ExecutorC20939b(int i) {
        this();
        mo3143c(i);
    }

    public ExecutorC20939b(BlockingQueue<Runnable> blockingQueue) {
        this();
        this.f65239g = blockingQueue;
        this.f65239g.clear();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        BlockingQueue<Runnable> blockingQueue;
        super.doStart();
        this.f65234b.set(0);
        if (this.f65239g == null) {
            int i = this.f65244l;
            if (i > 0) {
                blockingQueue = new ArrayBlockingQueue<>(i);
            } else {
                int i2 = this.f65243k;
                blockingQueue = new BlockingQueueC20929f<>(i2, i2);
            }
            this.f65239g = blockingQueue;
        }
        int i3 = this.f65234b.get();
        while (isRunning() && i3 < this.f65243k) {
            m3159g(i3);
            i3 = this.f65234b.get();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        StackTraceElement[] stackTrace;
        super.doStop();
        long currentTimeMillis = System.currentTimeMillis();
        while (this.f65234b.get() > 0 && System.currentTimeMillis() - currentTimeMillis < this.f65247o / 2) {
            Thread.sleep(1L);
        }
        this.f65239g.clear();
        Runnable runnable = new Runnable() { // from class: org.eclipse.jetty.util.h.b.1
            @Override // java.lang.Runnable
            public void run() {
            }
        };
        int i = this.f65235c.get();
        while (true) {
            i--;
            if (i <= 0) {
                break;
            }
            this.f65239g.offer(runnable);
        }
        Thread.yield();
        if (this.f65234b.get() > 0) {
            Iterator<Thread> it2 = this.f65237e.iterator();
            while (it2.hasNext()) {
                it2.next().interrupt();
            }
        }
        while (this.f65234b.get() > 0 && System.currentTimeMillis() - currentTimeMillis < this.f65247o) {
            Thread.sleep(1L);
        }
        Thread.yield();
        int size = this.f65237e.size();
        if (size > 0) {
            f65233a.mo3414a(size + " threads could not be stopped", new Object[0]);
            if (size == 1 || f65233a.mo3403b()) {
                Iterator<Thread> it3 = this.f65237e.iterator();
                while (it3.hasNext()) {
                    Thread next = it3.next();
                    f65233a.mo3400b("Couldn't stop " + next, new Object[0]);
                    for (StackTraceElement stackTraceElement : next.getStackTrace()) {
                        f65233a.mo3400b(" at " + stackTraceElement, new Object[0]);
                    }
                }
            }
        }
        synchronized (this.f65238f) {
            this.f65238f.notifyAll();
        }
    }

    /* renamed from: a */
    public void m3176a(boolean z) {
        this.f65246n = z;
    }

    /* renamed from: a */
    public void m3181a(int i) {
        this.f65241i = i;
    }

    /* renamed from: b */
    public void m3174b(int i) {
        this.f65247o = i;
    }

    @Override // org.eclipse.jetty.util.p579h.AbstractC20944d.AbstractC20945a
    /* renamed from: c */
    public void mo3143c(int i) {
        this.f65242j = i;
        int i2 = this.f65243k;
        int i3 = this.f65242j;
        if (i2 > i3) {
            this.f65243k = i3;
        }
    }

    @Override // org.eclipse.jetty.util.p579h.AbstractC20944d.AbstractC20945a
    /* renamed from: d */
    public void mo3141d(int i) {
        this.f65243k = i;
        int i2 = this.f65243k;
        if (i2 > this.f65242j) {
            this.f65242j = i2;
        }
        int i3 = this.f65234b.get();
        while (isStarted() && i3 < this.f65243k) {
            m3159g(i3);
            i3 = this.f65234b.get();
        }
    }

    /* renamed from: a */
    public void m3178a(String str) {
        if (!isRunning()) {
            this.f65240h = str;
            return;
        }
        throw new IllegalStateException("started");
    }

    /* renamed from: e */
    public void m3165e(int i) {
        this.f65245m = i;
    }

    /* renamed from: a */
    public int m3182a() {
        return this.f65244l;
    }

    /* renamed from: f */
    public void m3162f(int i) {
        if (!isRunning()) {
            this.f65244l = i;
            return;
        }
        throw new IllegalStateException("started");
    }

    /* renamed from: b */
    public int m3175b() {
        return this.f65241i;
    }

    /* renamed from: c */
    public int m3169c() {
        return this.f65247o;
    }

    @Override // org.eclipse.jetty.util.p579h.AbstractC20944d.AbstractC20945a
    /* renamed from: d */
    public int mo3142d() {
        return this.f65242j;
    }

    @Override // org.eclipse.jetty.util.p579h.AbstractC20944d.AbstractC20945a
    /* renamed from: e */
    public int mo3140e() {
        return this.f65243k;
    }

    /* renamed from: f */
    public String m3163f() {
        return this.f65240h;
    }

    /* renamed from: g */
    public int m3160g() {
        return this.f65245m;
    }

    /* renamed from: h */
    public boolean m3157h() {
        return this.f65246n;
    }

    /* renamed from: i */
    public boolean m3155i() {
        return this.f65248p;
    }

    /* renamed from: b */
    public void m3170b(boolean z) {
        this.f65248p = z;
    }

    @Override // org.eclipse.jetty.util.p579h.AbstractC20944d
    public boolean dispatch(Runnable runnable) {
        int i;
        if (isRunning()) {
            int size = this.f65239g.size();
            int idleThreads = getIdleThreads();
            if (this.f65239g.offer(runnable)) {
                if ((idleThreads == 0 || size > idleThreads) && (i = this.f65234b.get()) < this.f65242j) {
                    m3159g(i);
                }
                return true;
            }
        }
        f65233a.mo3394c("Dispatched {} to stopped {}", runnable, this);
        return false;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (!dispatch(runnable)) {
            throw new RejectedExecutionException();
        }
    }

    @Override // org.eclipse.jetty.util.p579h.AbstractC20944d
    public void join() throws InterruptedException {
        synchronized (this.f65238f) {
            while (isRunning()) {
                this.f65238f.wait();
            }
        }
        while (isStopping()) {
            Thread.sleep(1L);
        }
    }

    @Override // org.eclipse.jetty.util.p579h.AbstractC20944d
    public int getThreads() {
        return this.f65234b.get();
    }

    @Override // org.eclipse.jetty.util.p579h.AbstractC20944d
    public int getIdleThreads() {
        return this.f65235c.get();
    }

    @Override // org.eclipse.jetty.util.p579h.AbstractC20944d
    public boolean isLowOnThreads() {
        return this.f65234b.get() == this.f65242j && this.f65239g.size() >= this.f65235c.get();
    }

    /* renamed from: g */
    private boolean m3159g(int i) {
        if (!this.f65234b.compareAndSet(i, i + 1)) {
            return false;
        }
        try {
            Thread a = m3179a(this.f65249q);
            a.setDaemon(this.f65246n);
            a.setPriority(this.f65245m);
            a.setName(this.f65240h + C16737c.f52603s + a.getId());
            this.f65237e.add(a);
            a.start();
            return true;
        } catch (Throwable th) {
            this.f65234b.decrementAndGet();
            throw th;
        }
    }

    /* renamed from: a */
    protected Thread m3179a(Runnable runnable) {
        return new Thread(runnable);
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: m */
    public String mo3150m() {
        return C20886b.m3490a((AbstractC20893e) this);
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: a */
    public void mo3151a(Appendable appendable, String str) throws IOException {
        ArrayList arrayList = new ArrayList(mo3142d());
        Iterator<Thread> it2 = this.f65237e.iterator();
        while (true) {
            final boolean z = true;
            if (it2.hasNext()) {
                final Thread next = it2.next();
                final StackTraceElement[] stackTrace = next.getStackTrace();
                if (stackTrace != null) {
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        if ("idleJobPoll".equals(stackTraceElement.getMethodName())) {
                            break;
                        }
                    }
                }
                z = false;
                if (this.f65248p) {
                    arrayList.add(new AbstractC20893e() { // from class: org.eclipse.jetty.util.h.b.2
                        @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
                        /* renamed from: m */
                        public String mo3150m() {
                            return null;
                        }

                        @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
                        /* renamed from: a */
                        public void mo3151a(Appendable appendable2, String str2) throws IOException {
                            appendable2.append(String.valueOf(next.getId())).append(' ').append(next.getName()).append(' ').append(next.getState().toString()).append(z ? " IDLE" : "").append('\n');
                            if (!z) {
                                C20886b.m3493a(appendable2, str2, Arrays.asList(stackTrace));
                            }
                        }
                    });
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(next.getId());
                    sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    sb.append(next.getName());
                    sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    sb.append(next.getState());
                    sb.append(" @ ");
                    sb.append(stackTrace.length > 0 ? stackTrace[0] : "???");
                    sb.append(z ? " IDLE" : "");
                    arrayList.add(sb.toString());
                }
            } else {
                C20886b.m3494a(appendable, this);
                C20886b.m3493a(appendable, str, arrayList);
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f65240h);
        sb.append("{");
        sb.append(mo3140e());
        sb.append("<=");
        sb.append(getIdleThreads());
        sb.append("<=");
        sb.append(getThreads());
        sb.append("/");
        sb.append(mo3142d());
        sb.append(C16737c.f52602r);
        BlockingQueue<Runnable> blockingQueue = this.f65239g;
        sb.append(blockingQueue == null ? -1 : blockingQueue.size());
        sb.append(C2794j.f5766d);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public Runnable m3152l() throws InterruptedException {
        return this.f65239g.poll(this.f65241i, TimeUnit.MILLISECONDS);
    }

    /* renamed from: b */
    protected void m3172b(Runnable runnable) {
        runnable.run();
    }

    /* renamed from: j */
    protected BlockingQueue<Runnable> m3154j() {
        return this.f65239g;
    }

    @Deprecated
    /* renamed from: a */
    public boolean m3180a(long j) {
        Iterator<Thread> it2 = this.f65237e.iterator();
        while (it2.hasNext()) {
            Thread next = it2.next();
            if (next.getId() == j) {
                next.stop();
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m3173b(long j) {
        Iterator<Thread> it2 = this.f65237e.iterator();
        while (it2.hasNext()) {
            Thread next = it2.next();
            if (next.getId() == j) {
                next.interrupt();
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public String m3168c(long j) {
        Iterator<Thread> it2 = this.f65237e.iterator();
        while (it2.hasNext()) {
            Thread next = it2.next();
            if (next.getId() == j) {
                StringBuilder sb = new StringBuilder();
                sb.append(next.getId());
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(next.getName());
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(next.getState());
                sb.append(":\n");
                StackTraceElement[] stackTrace = next.getStackTrace();
                for (StackTraceElement stackTraceElement : stackTrace) {
                    sb.append("  at ");
                    sb.append(stackTraceElement.toString());
                    sb.append('\n');
                }
                return sb.toString();
            }
        }
        return null;
    }
}
