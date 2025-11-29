package p063c.p106i.p107a.p108a.p112c;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.github.penfeizhou.animation.p323io.AbstractC4327e;
import com.github.penfeizhou.animation.p323io.Reader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;
import p063c.p106i.p107a.p108a.p113d.C1590a;
import p063c.p106i.p107a.p108a.p116g.AbstractC1606b;

/* renamed from: c.i.a.a.c.b */
/* loaded from: classes.dex */
public abstract class AbstractC1579b<R extends Reader, W extends AbstractC4327e> {

    /* renamed from: a */
    private static final String f7073a = "b";

    /* renamed from: b */
    private static final Rect f7074b = new Rect();

    /* renamed from: c */
    private final int f7075c;

    /* renamed from: d */
    private final AbstractC1606b f7076d;

    /* renamed from: e */
    private final Handler f7077e;

    /* renamed from: h */
    private int f7080h;

    /* renamed from: p */
    protected ByteBuffer f7088p;

    /* renamed from: q */
    protected volatile Rect f7089q;

    /* renamed from: f */
    protected List<AbstractC1578a> f7078f = new ArrayList();

    /* renamed from: g */
    protected int f7079g = -1;

    /* renamed from: i */
    private Integer f7081i = null;

    /* renamed from: j */
    private Set<AbstractC1588i> f7082j = new HashSet();

    /* renamed from: k */
    private AtomicBoolean f7083k = new AtomicBoolean(true);

    /* renamed from: l */
    private Runnable f7084l = new RunnableC1580a();

    /* renamed from: m */
    protected int f7085m = 1;

    /* renamed from: n */
    private Set<Bitmap> f7086n = new HashSet();

    /* renamed from: o */
    protected Map<Bitmap, Canvas> f7087o = new WeakHashMap();

    /* renamed from: r */
    private W f7090r = mo13193y();

    /* renamed from: s */
    private R f7091s = null;

    /* renamed from: t */
    private boolean f7092t = false;

    /* renamed from: u */
    private volatile EnumC1589j f7093u = EnumC1589j.IDLE;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.c.b$a */
    /* loaded from: classes.dex */
    public class RunnableC1580a implements Runnable {
        RunnableC1580a() {
            AbstractC1579b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC1579b.this.f7083k.get()) {
                return;
            }
            if (!AbstractC1579b.this.m21407n()) {
                AbstractC1579b.this.m21422M();
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            AbstractC1579b.this.f7077e.postDelayed(this, Math.max(0L, AbstractC1579b.this.m21423L() - (System.currentTimeMillis() - currentTimeMillis)));
            for (AbstractC1588i abstractC1588i : AbstractC1579b.this.f7082j) {
                abstractC1588i.mo21398a(AbstractC1579b.this.f7088p);
            }
        }
    }

    /* renamed from: c.i.a.a.c.b$b */
    /* loaded from: classes.dex */
    public class RunnableC1581b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC1588i f7095a;

        RunnableC1581b(AbstractC1588i abstractC1588i) {
            AbstractC1579b.this = r1;
            this.f7095a = abstractC1588i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1579b.this.f7082j.add(this.f7095a);
        }
    }

    /* renamed from: c.i.a.a.c.b$c */
    /* loaded from: classes.dex */
    public class RunnableC1582c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC1588i f7097a;

        RunnableC1582c(AbstractC1588i abstractC1588i) {
            AbstractC1579b.this = r1;
            this.f7097a = abstractC1588i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1579b.this.f7082j.remove(this.f7097a);
        }
    }

    /* renamed from: c.i.a.a.c.b$d */
    /* loaded from: classes.dex */
    public class RunnableC1583d implements Runnable {
        RunnableC1583d() {
            AbstractC1579b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC1579b.this.f7082j.size() == 0) {
                AbstractC1579b.this.m21422M();
            }
        }
    }

    /* renamed from: c.i.a.a.c.b$e */
    /* loaded from: classes.dex */
    public class RunnableC1584e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Thread f7100a;

        RunnableC1584e(Thread thread) {
            AbstractC1579b.this = r1;
            this.f7100a = thread;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (AbstractC1579b.this.f7089q == null) {
                        if (AbstractC1579b.this.f7091s == null) {
                            AbstractC1579b abstractC1579b = AbstractC1579b.this;
                            abstractC1579b.f7091s = abstractC1579b.mo13194w(abstractC1579b.f7076d.mo21385a());
                        } else {
                            AbstractC1579b.this.f7091s.reset();
                        }
                        AbstractC1579b abstractC1579b2 = AbstractC1579b.this;
                        abstractC1579b2.m21399z(abstractC1579b2.mo13202E(abstractC1579b2.f7091s));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    AbstractC1579b.this.f7089q = AbstractC1579b.f7074b;
                }
            } finally {
                LockSupport.unpark(this.f7100a);
            }
        }
    }

    /* renamed from: c.i.a.a.c.b$f */
    /* loaded from: classes.dex */
    public class RunnableC1585f implements Runnable {
        RunnableC1585f() {
            AbstractC1579b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1579b.this.m21431A();
        }
    }

    /* renamed from: c.i.a.a.c.b$g */
    /* loaded from: classes.dex */
    public class RunnableC1586g implements Runnable {
        RunnableC1586g() {
            AbstractC1579b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1579b.this.m21430B();
        }
    }

    /* renamed from: c.i.a.a.c.b$h */
    /* loaded from: classes.dex */
    public class RunnableC1587h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f7104a;

        RunnableC1587h(boolean z) {
            AbstractC1579b.this = r1;
            this.f7104a = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            AbstractC1579b.this.m21430B();
            try {
                AbstractC1579b abstractC1579b = AbstractC1579b.this;
                abstractC1579b.m21399z(abstractC1579b.mo13202E(abstractC1579b.mo13194w(abstractC1579b.f7076d.mo21385a())));
                if (!this.f7104a) {
                    return;
                }
                AbstractC1579b.this.m21431A();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: c.i.a.a.c.b$i */
    /* loaded from: classes.dex */
    public interface AbstractC1588i {
        /* renamed from: a */
        void mo21398a(ByteBuffer byteBuffer);

        /* renamed from: b */
        void mo21397b();

        /* renamed from: c */
        void mo21396c();
    }

    /* renamed from: c.i.a.a.c.b$j */
    /* loaded from: classes.dex */
    public enum EnumC1589j {
        IDLE,
        RUNNING,
        INITIALIZING,
        FINISHING
    }

    public AbstractC1579b(AbstractC1606b abstractC1606b, AbstractC1588i abstractC1588i) {
        this.f7076d = abstractC1606b;
        if (abstractC1588i != null) {
            this.f7082j.add(abstractC1588i);
        }
        int m21395a = C1590a.m21394b().m21395a();
        this.f7075c = m21395a;
        this.f7077e = new Handler(C1590a.m21394b().m21393c(m21395a));
    }

    /* renamed from: A */
    public void m21431A() {
        this.f7083k.compareAndSet(true, false);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            if (this.f7078f.size() == 0) {
                R r = this.f7091s;
                if (r == null) {
                    this.f7091s = mo13194w(this.f7076d.mo21385a());
                } else {
                    r.reset();
                }
                m21399z(mo13202E(this.f7091s));
            }
            String str = f7073a;
            Log.i(str, m21406o() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - currentTimeMillis));
            this.f7093u = EnumC1589j.RUNNING;
            if (m21401v() != 0 && this.f7092t) {
                Log.i(str, m21406o() + " No need to started");
                return;
            }
            this.f7079g = -1;
            this.f7084l.run();
            for (AbstractC1588i abstractC1588i : this.f7082j) {
                abstractC1588i.mo21397b();
            }
        } catch (Throwable th) {
            String str2 = f7073a;
            Log.i(str2, m21406o() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - currentTimeMillis));
            this.f7093u = EnumC1589j.RUNNING;
            throw th;
        }
    }

    /* renamed from: B */
    public void m21430B() {
        this.f7077e.removeCallbacks(this.f7084l);
        this.f7078f.clear();
        for (Bitmap bitmap : this.f7086n) {
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
        this.f7086n.clear();
        if (this.f7088p != null) {
            this.f7088p = null;
        }
        this.f7087o.clear();
        try {
            R r = this.f7091s;
            if (r != null) {
                r.close();
                this.f7091s = null;
            }
            W w = this.f7090r;
            if (w != null) {
                w.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        mo13201G();
        this.f7093u = EnumC1589j.IDLE;
        for (AbstractC1588i abstractC1588i : this.f7082j) {
            abstractC1588i.mo21396c();
        }
    }

    /* renamed from: L */
    public long m21423L() {
        int i = this.f7079g + 1;
        this.f7079g = i;
        if (i >= m21402t()) {
            this.f7079g = 0;
            this.f7080h++;
        }
        AbstractC1578a m21404r = m21404r(this.f7079g);
        if (m21404r == null) {
            return 0L;
        }
        mo13200I(m21404r);
        return m21404r.f7072f;
    }

    /* renamed from: n */
    public boolean m21407n() {
        if (m21429C() && this.f7078f.size() != 0) {
            if (m21401v() <= 0 || this.f7080h < m21401v() - 1) {
                return true;
            }
            if (this.f7080h == m21401v() - 1 && this.f7079g < m21402t() - 1) {
                return true;
            }
            this.f7092t = true;
            return false;
        }
        return false;
    }

    /* renamed from: o */
    private String m21406o() {
        return "";
    }

    /* renamed from: r */
    private AbstractC1578a m21404r(int i) {
        if (i < 0 || i >= this.f7078f.size()) {
            return null;
        }
        return this.f7078f.get(i);
    }

    /* renamed from: t */
    private int m21402t() {
        return this.f7078f.size();
    }

    /* renamed from: v */
    private int m21401v() {
        Integer num = this.f7081i;
        return num != null ? num.intValue() : mo13195u();
    }

    /* renamed from: z */
    public void m21399z(Rect rect) {
        this.f7089q = rect;
        int width = rect.width() * rect.height();
        int i = this.f7085m;
        this.f7088p = ByteBuffer.allocate(((width / (i * i)) + 1) * 4);
        if (this.f7090r == null) {
            this.f7090r = mo13193y();
        }
    }

    /* renamed from: C */
    public boolean m21429C() {
        return this.f7093u == EnumC1589j.RUNNING || this.f7093u == EnumC1589j.INITIALIZING;
    }

    /* renamed from: D */
    public Bitmap m21428D(int i, int i2) {
        Iterator<Bitmap> it = this.f7086n.iterator();
        Bitmap bitmap = null;
        while (it.hasNext()) {
            int i3 = i * i2 * 4;
            Bitmap next = it.next();
            if (Build.VERSION.SDK_INT >= 19) {
                if (next != null && next.getAllocationByteCount() >= i3) {
                    it.remove();
                    if (next.getWidth() != i || next.getHeight() != i2) {
                        next.reconfigure(i, i2, Bitmap.Config.ARGB_8888);
                    }
                    next.eraseColor(0);
                    return next;
                }
            } else if (next != null && next.getByteCount() >= i3) {
                if (next.getWidth() == i && next.getHeight() == i2) {
                    it.remove();
                    next.eraseColor(0);
                }
                return next;
            }
            bitmap = next;
        }
        try {
            return Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError e) {
            e.printStackTrace();
            return bitmap;
        }
    }

    /* renamed from: E */
    protected abstract Rect mo13202E(R r);

    /* renamed from: F */
    public void m21427F(Bitmap bitmap) {
        if (bitmap == null || this.f7086n.contains(bitmap)) {
            return;
        }
        this.f7086n.add(bitmap);
    }

    /* renamed from: G */
    protected abstract void mo13201G();

    /* renamed from: H */
    public void m21426H(AbstractC1588i abstractC1588i) {
        this.f7077e.post(new RunnableC1582c(abstractC1588i));
    }

    /* renamed from: I */
    protected abstract void mo13200I(AbstractC1578a abstractC1578a);

    /* renamed from: J */
    public boolean m21425J(int i, int i2) {
        int mo13196q = mo13196q(i, i2);
        if (mo13196q != this.f7085m) {
            this.f7085m = mo13196q;
            boolean m21429C = m21429C();
            this.f7077e.removeCallbacks(this.f7084l);
            this.f7077e.post(new RunnableC1587h(m21429C));
            return true;
        }
        return false;
    }

    /* renamed from: K */
    public void m21424K() {
        if (this.f7089q == f7074b) {
            return;
        }
        if (this.f7093u != EnumC1589j.RUNNING) {
            EnumC1589j enumC1589j = this.f7093u;
            EnumC1589j enumC1589j2 = EnumC1589j.INITIALIZING;
            if (enumC1589j != enumC1589j2) {
                if (this.f7093u == EnumC1589j.FINISHING) {
                    String str = f7073a;
                    Log.e(str, m21406o() + " Processing,wait for finish at " + this.f7093u);
                }
                this.f7093u = enumC1589j2;
                if (Looper.myLooper() == this.f7077e.getLooper()) {
                    m21431A();
                    return;
                } else {
                    this.f7077e.post(new RunnableC1585f());
                    return;
                }
            }
        }
        String str2 = f7073a;
        Log.i(str2, m21406o() + " Already started");
    }

    /* renamed from: M */
    public void m21422M() {
        if (this.f7089q == f7074b) {
            return;
        }
        EnumC1589j enumC1589j = this.f7093u;
        EnumC1589j enumC1589j2 = EnumC1589j.FINISHING;
        if (enumC1589j == enumC1589j2 || this.f7093u == EnumC1589j.IDLE) {
            String str = f7073a;
            Log.i(str, m21406o() + "No need to stop");
            return;
        }
        if (this.f7093u == EnumC1589j.INITIALIZING) {
            String str2 = f7073a;
            Log.e(str2, m21406o() + "Processing,wait for finish at " + this.f7093u);
        }
        this.f7093u = enumC1589j2;
        if (Looper.myLooper() == this.f7077e.getLooper()) {
            m21430B();
        } else {
            this.f7077e.post(new RunnableC1586g());
        }
    }

    /* renamed from: N */
    public void m21421N() {
        this.f7077e.post(new RunnableC1583d());
    }

    /* renamed from: m */
    public void m21408m(AbstractC1588i abstractC1588i) {
        this.f7077e.post(new RunnableC1581b(abstractC1588i));
    }

    /* renamed from: p */
    public Rect m21405p() {
        if (this.f7089q == null) {
            if (this.f7093u == EnumC1589j.FINISHING) {
                Log.e(f7073a, "In finishing,do not interrupt");
            }
            Thread currentThread = Thread.currentThread();
            this.f7077e.post(new RunnableC1584e(currentThread));
            LockSupport.park(currentThread);
        }
        return this.f7089q;
    }

    /* renamed from: q */
    protected int mo13196q(int i, int i2) {
        int i3 = 1;
        if (i != 0 && i2 != 0) {
            int min = Math.min(m21405p().width() / i, m21405p().height() / i2);
            while (true) {
                int i4 = i3 * 2;
                if (i4 > min) {
                    break;
                }
                i3 = i4;
            }
        }
        return i3;
    }

    /* renamed from: s */
    public Bitmap m21403s(int i) {
        if (this.f7093u != EnumC1589j.IDLE) {
            String str = f7073a;
            Log.e(str, m21406o() + ",stop first");
            return null;
        }
        this.f7093u = EnumC1589j.RUNNING;
        int i2 = 0;
        this.f7083k.compareAndSet(true, false);
        if (this.f7078f.size() == 0) {
            R r = this.f7091s;
            if (r == null) {
                this.f7091s = mo13194w(this.f7076d.mo21385a());
            } else {
                r.reset();
            }
            m21399z(mo13202E(this.f7091s));
        }
        if (i < 0) {
            i += this.f7078f.size();
        }
        if (i >= 0) {
            i2 = i;
        }
        this.f7079g = -1;
        while (this.f7079g < i2 && m21407n()) {
            m21423L();
        }
        this.f7088p.rewind();
        Bitmap createBitmap = Bitmap.createBitmap(m21405p().width() / m21400x(), m21405p().height() / m21400x(), Bitmap.Config.ARGB_8888);
        createBitmap.copyPixelsFromBuffer(this.f7088p);
        m21430B();
        return createBitmap;
    }

    /* renamed from: u */
    protected abstract int mo13195u();

    /* renamed from: w */
    protected abstract R mo13194w(Reader reader);

    /* renamed from: x */
    public int m21400x() {
        return this.f7085m;
    }

    /* renamed from: y */
    protected abstract W mo13193y();
}
