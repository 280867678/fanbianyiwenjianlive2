package p063c.p104h.p105a.p106a.p110c;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.github.penfeizhou.animation.p319io.AbstractC4232e;
import com.github.penfeizhou.animation.p319io.Reader;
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
import p063c.p104h.p105a.p106a.p111d.C1548a;
import p063c.p104h.p105a.p106a.p114g.AbstractC1564b;

/* renamed from: c.h.a.a.c.b */
/* loaded from: classes.dex */
public abstract class AbstractC1537b<R extends Reader, W extends AbstractC4232e> {

    /* renamed from: a */
    private static final String f7039a = "b";

    /* renamed from: b */
    private static final Rect f7040b = new Rect();

    /* renamed from: c */
    private final int f7041c;

    /* renamed from: d */
    private final AbstractC1564b f7042d;

    /* renamed from: e */
    private final Handler f7043e;

    /* renamed from: h */
    private int f7046h;

    /* renamed from: p */
    protected ByteBuffer f7054p;

    /* renamed from: q */
    protected volatile Rect f7055q;

    /* renamed from: f */
    protected List<AbstractC1536a> f7044f = new ArrayList();

    /* renamed from: g */
    protected int f7045g = -1;

    /* renamed from: i */
    private Integer f7047i = null;

    /* renamed from: j */
    private Set<AbstractC1546i> f7048j = new HashSet();

    /* renamed from: k */
    private AtomicBoolean f7049k = new AtomicBoolean(true);

    /* renamed from: l */
    private Runnable f7050l = new RunnableC1538a();

    /* renamed from: m */
    protected int f7051m = 1;

    /* renamed from: n */
    private Set<Bitmap> f7052n = new HashSet();

    /* renamed from: o */
    protected Map<Bitmap, Canvas> f7053o = new WeakHashMap();

    /* renamed from: r */
    private W f7056r = mo6889y();

    /* renamed from: s */
    private R f7057s = null;

    /* renamed from: t */
    private boolean f7058t = false;

    /* renamed from: u */
    private volatile EnumC1547j f7059u = EnumC1547j.IDLE;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.h.a.a.c.b$a */
    /* loaded from: classes.dex */
    public class RunnableC1538a implements Runnable {
        RunnableC1538a() {
            AbstractC1537b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC1537b.this.f7049k.get()) {
                return;
            }
            if (!AbstractC1537b.this.m7672n()) {
                AbstractC1537b.this.mo6907M();
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            AbstractC1537b.this.f7043e.postDelayed(this, Math.max(0L, AbstractC1537b.this.m7659L() - (System.currentTimeMillis() - currentTimeMillis)));
            for (AbstractC1546i abstractC1546i : AbstractC1537b.this.f7048j) {
                abstractC1546i.mo6864b(AbstractC1537b.this.f7054p);
            }
        }
    }

    /* renamed from: c.h.a.a.c.b$b */
    /* loaded from: classes.dex */
    public class RunnableC1539b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC1546i f7061a;

        RunnableC1539b(AbstractC1546i abstractC1546i) {
            AbstractC1537b.this = r1;
            this.f7061a = abstractC1546i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1537b.this.f7048j.add(this.f7061a);
        }
    }

    /* renamed from: c.h.a.a.c.b$c */
    /* loaded from: classes.dex */
    public class RunnableC1540c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC1546i f7063a;

        RunnableC1540c(AbstractC1546i abstractC1546i) {
            AbstractC1537b.this = r1;
            this.f7063a = abstractC1546i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1537b.this.f7048j.remove(this.f7063a);
        }
    }

    /* renamed from: c.h.a.a.c.b$d */
    /* loaded from: classes.dex */
    public class RunnableC1541d implements Runnable {
        RunnableC1541d() {
            AbstractC1537b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC1537b.this.f7048j.size() == 0) {
                AbstractC1537b.this.mo6907M();
            }
        }
    }

    /* renamed from: c.h.a.a.c.b$e */
    /* loaded from: classes.dex */
    public class RunnableC1542e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Thread f7066a;

        RunnableC1542e(Thread thread) {
            AbstractC1537b.this = r1;
            this.f7066a = thread;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (AbstractC1537b.this.f7055q == null) {
                        if (AbstractC1537b.this.f7057s == null) {
                            AbstractC1537b abstractC1537b = AbstractC1537b.this;
                            abstractC1537b.f7057s = abstractC1537b.mo6888w(abstractC1537b.f7042d.mo6939a());
                        } else {
                            AbstractC1537b.this.f7057s.reset();
                        }
                        AbstractC1537b abstractC1537b2 = AbstractC1537b.this;
                        abstractC1537b2.m7677z(abstractC1537b2.mo6881E(abstractC1537b2.f7057s));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    AbstractC1537b.this.f7055q = AbstractC1537b.f7040b;
                }
            } finally {
                LockSupport.unpark(this.f7066a);
            }
        }
    }

    /* renamed from: c.h.a.a.c.b$f */
    /* loaded from: classes.dex */
    public class RunnableC1543f implements Runnable {
        RunnableC1543f() {
            AbstractC1537b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1537b.this.m7657A();
        }
    }

    /* renamed from: c.h.a.a.c.b$g */
    /* loaded from: classes.dex */
    public class RunnableC1544g implements Runnable {
        RunnableC1544g() {
            AbstractC1537b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1537b.this.m7658B();
        }
    }

    /* renamed from: c.h.a.a.c.b$h */
    /* loaded from: classes.dex */
    public class RunnableC1545h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f7070a;

        RunnableC1545h(boolean z) {
            AbstractC1537b.this = r1;
            this.f7070a = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            AbstractC1537b.this.m7658B();
            try {
                AbstractC1537b abstractC1537b = AbstractC1537b.this;
                abstractC1537b.m7677z(abstractC1537b.mo6881E(abstractC1537b.mo6888w(abstractC1537b.f7042d.mo6939a())));
                if (!this.f7070a) {
                    return;
                }
                AbstractC1537b.this.m7657A();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: c.h.a.a.c.b$i */
    /* loaded from: classes.dex */
    public interface AbstractC1546i {
        /* renamed from: a */
        void mo6863a();

        /* renamed from: b */
        void mo6864b(ByteBuffer byteBuffer);

        /* renamed from: c */
        void mo6865c();
    }

    /* renamed from: c.h.a.a.c.b$j */
    /* loaded from: classes.dex */
    public enum EnumC1547j {
        IDLE,
        RUNNING,
        INITIALIZING,
        FINISHING
    }

    public AbstractC1537b(AbstractC1564b abstractC1564b, AbstractC1546i abstractC1546i) {
        this.f7042d = abstractC1564b;
        if (abstractC1546i != null) {
            this.f7048j.add(abstractC1546i);
        }
        int mo6922a = C1548a.m7700b().mo6922a();
        this.f7041c = mo6922a;
        this.f7043e = new Handler(C1548a.m7700b().mo6923c(mo6922a));
    }

    /* renamed from: A */
    public void m7657A() {
        this.f7049k.compareAndSet(true, false);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            if (this.f7044f.size() == 0) {
                R r = this.f7057s;
                if (r == null) {
                    this.f7057s = mo6888w(this.f7042d.mo6939a());
                } else {
                    r.reset();
                }
                m7677z(mo6881E(this.f7057s));
            }
            String str = f7039a;
            Log.i(str, m7673o() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - currentTimeMillis));
            this.f7059u = EnumC1547j.RUNNING;
            if (m7676v() != 0 && this.f7058t) {
                Log.i(str, m7673o() + " No need to started");
                return;
            }
            this.f7045g = -1;
            this.f7050l.run();
            for (AbstractC1546i abstractC1546i : this.f7048j) {
                abstractC1546i.mo6863a();
            }
        } catch (Throwable th) {
            String str2 = f7039a;
            Log.i(str2, m7673o() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - currentTimeMillis));
            this.f7059u = EnumC1547j.RUNNING;
            throw th;
        }
    }

    /* renamed from: B */
    public void m7658B() {
        this.f7043e.removeCallbacks(this.f7050l);
        this.f7044f.clear();
        for (Bitmap bitmap : this.f7052n) {
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
        this.f7052n.clear();
        if (this.f7054p != null) {
            this.f7054p = null;
        }
        this.f7053o.clear();
        try {
            R r = this.f7057s;
            if (r != null) {
                r.close();
                this.f7057s = null;
            }
            W w = this.f7056r;
            if (w != null) {
                w.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        mo6882G();
        this.f7059u = EnumC1547j.IDLE;
        for (AbstractC1546i abstractC1546i : this.f7048j) {
            abstractC1546i.mo6865c();
        }
    }

    /* renamed from: L */
    public long m7659L() {
        int i = this.f7045g + 1;
        this.f7045g = i;
        if (i >= m7675t()) {
            this.f7045g = 0;
            this.f7046h++;
        }
        AbstractC1536a m7674r = m7674r(this.f7045g);
        if (m7674r == null) {
            return 0L;
        }
        mo6883I(m7674r);
        return m7674r.f7038f;
    }

    /* renamed from: n */
    public boolean m7672n() {
        if (mo6901C() && this.f7044f.size() != 0) {
            if (m7676v() <= 0 || this.f7046h < m7676v() - 1) {
                return true;
            }
            if (this.f7046h == m7676v() - 1 && this.f7045g < m7675t() - 1) {
                return true;
            }
            this.f7058t = true;
            return false;
        }
        return false;
    }

    /* renamed from: o */
    private String m7673o() {
        return "";
    }

    /* renamed from: r */
    private AbstractC1536a m7674r(int i) {
        if (i < 0 || i >= this.f7044f.size()) {
            return null;
        }
        return this.f7044f.get(i);
    }

    /* renamed from: t */
    private int m7675t() {
        return this.f7044f.size();
    }

    /* renamed from: v */
    private int m7676v() {
        Integer num = this.f7047i;
        return num != null ? num.intValue() : mo6887u();
    }

    /* renamed from: z */
    public void m7677z(Rect rect) {
        this.f7055q = rect;
        int width = rect.width() * rect.height();
        int i = this.f7051m;
        this.f7054p = ByteBuffer.allocate(((width / (i * i)) + 1) * 4);
        if (this.f7056r == null) {
            this.f7056r = mo6889y();
        }
    }

    /* renamed from: C */
    public boolean mo6901C() {
        return this.f7059u == EnumC1547j.RUNNING || this.f7059u == EnumC1547j.INITIALIZING;
    }

    /* renamed from: D */
    public Bitmap mo6902D(int i, int i2) {
        Iterator<Bitmap> it = this.f7052n.iterator();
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
    protected abstract Rect mo6881E(R r);

    /* renamed from: F */
    public void mo6903F(Bitmap bitmap) {
        if (bitmap == null || this.f7052n.contains(bitmap)) {
            return;
        }
        this.f7052n.add(bitmap);
    }

    /* renamed from: G */
    protected abstract void mo6882G();

    /* renamed from: H */
    public void mo6904H(AbstractC1546i abstractC1546i) {
        this.f7043e.post(new RunnableC1540c(abstractC1546i));
    }

    /* renamed from: I */
    protected abstract void mo6883I(AbstractC1536a abstractC1536a);

    /* renamed from: J */
    public boolean mo6905J(int i, int i2) {
        int mo6911q = mo6911q(i, i2);
        if (mo6911q != this.f7051m) {
            this.f7051m = mo6911q;
            boolean mo6901C = mo6901C();
            this.f7043e.removeCallbacks(this.f7050l);
            this.f7043e.post(new RunnableC1545h(mo6901C));
            return true;
        }
        return false;
    }

    /* renamed from: K */
    public void mo6906K() {
        if (this.f7055q == f7040b) {
            return;
        }
        if (this.f7059u != EnumC1547j.RUNNING) {
            EnumC1547j enumC1547j = this.f7059u;
            EnumC1547j enumC1547j2 = EnumC1547j.INITIALIZING;
            if (enumC1547j != enumC1547j2) {
                if (this.f7059u == EnumC1547j.FINISHING) {
                    String str = f7039a;
                    Log.e(str, m7673o() + " Processing,wait for finish at " + this.f7059u);
                }
                this.f7059u = enumC1547j2;
                if (Looper.myLooper() == this.f7043e.getLooper()) {
                    m7657A();
                    return;
                } else {
                    this.f7043e.post(new RunnableC1543f());
                    return;
                }
            }
        }
        String str2 = f7039a;
        Log.i(str2, m7673o() + " Already started");
    }

    /* renamed from: M */
    public void mo6907M() {
        if (this.f7055q == f7040b) {
            return;
        }
        EnumC1547j enumC1547j = this.f7059u;
        EnumC1547j enumC1547j2 = EnumC1547j.FINISHING;
        if (enumC1547j == enumC1547j2 || this.f7059u == EnumC1547j.IDLE) {
            String str = f7039a;
            Log.i(str, m7673o() + "No need to stop");
            return;
        }
        if (this.f7059u == EnumC1547j.INITIALIZING) {
            String str2 = f7039a;
            Log.e(str2, m7673o() + "Processing,wait for finish at " + this.f7059u);
        }
        this.f7059u = enumC1547j2;
        if (Looper.myLooper() == this.f7043e.getLooper()) {
            m7658B();
        } else {
            this.f7043e.post(new RunnableC1544g());
        }
    }

    /* renamed from: N */
    public void mo6908N() {
        this.f7043e.post(new RunnableC1541d());
    }

    /* renamed from: m */
    public void mo6909m(AbstractC1546i abstractC1546i) {
        this.f7043e.post(new RunnableC1539b(abstractC1546i));
    }

    /* renamed from: p */
    public Rect mo6910p() {
        if (this.f7055q == null) {
            if (this.f7059u == EnumC1547j.FINISHING) {
                Log.e(f7039a, "In finishing,do not interrupt");
            }
            Thread currentThread = Thread.currentThread();
            this.f7043e.post(new RunnableC1542e(currentThread));
            LockSupport.park(currentThread);
        }
        return this.f7055q;
    }

    /* renamed from: q */
    protected int mo6911q(int i, int i2) {
        int i3 = 1;
        if (i != 0 && i2 != 0) {
            int min = Math.min(mo6910p().width() / i, mo6910p().height() / i2);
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
    public Bitmap mo6912s(int i) {
        if (this.f7059u != EnumC1547j.IDLE) {
            String str = f7039a;
            Log.e(str, m7673o() + ",stop first");
            return null;
        }
        this.f7059u = EnumC1547j.RUNNING;
        int i2 = 0;
        this.f7049k.compareAndSet(true, false);
        if (this.f7044f.size() == 0) {
            R r = this.f7057s;
            if (r == null) {
                this.f7057s = mo6888w(this.f7042d.mo6939a());
            } else {
                r.reset();
            }
            m7677z(mo6881E(this.f7057s));
        }
        if (i < 0) {
            i += this.f7044f.size();
        }
        if (i >= 0) {
            i2 = i;
        }
        this.f7045g = -1;
        while (this.f7045g < i2 && m7672n()) {
            m7659L();
        }
        this.f7054p.rewind();
        Bitmap createBitmap = Bitmap.createBitmap(mo6910p().width() / mo6913x(), mo6910p().height() / mo6913x(), Bitmap.Config.ARGB_8888);
        createBitmap.copyPixelsFromBuffer(this.f7054p);
        m7658B();
        return createBitmap;
    }

    /* renamed from: u */
    protected abstract int mo6887u();

    /* renamed from: w */
    protected abstract R mo6888w(Reader reader);

    /* renamed from: x */
    public int mo6913x() {
        return this.f7051m;
    }

    /* renamed from: y */
    protected abstract W mo6889y();
}
