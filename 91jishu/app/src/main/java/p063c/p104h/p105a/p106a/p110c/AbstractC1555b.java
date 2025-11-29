package p063c.p104h.p105a.p106a.p110c;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.github.penfeizhou.animation.p318io.AbstractC4254e;
import com.github.penfeizhou.animation.p318io.Reader;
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
import p063c.p104h.p105a.p106a.p111d.C1566a;
import p063c.p104h.p105a.p106a.p114g.AbstractC1582b;

/* renamed from: c.h.a.a.c.b */
/* loaded from: classes.dex */
public abstract class AbstractC1555b<R extends Reader, W extends AbstractC4254e> {

    /* renamed from: a */
    private static final String f7045a = "b";

    /* renamed from: b */
    private static final Rect f7046b = new Rect();

    /* renamed from: c */
    private final int f7047c;

    /* renamed from: d */
    private final AbstractC1582b f7048d;

    /* renamed from: e */
    private final Handler f7049e;

    /* renamed from: h */
    private int f7052h;

    /* renamed from: p */
    protected ByteBuffer f7060p;

    /* renamed from: q */
    protected volatile Rect f7061q;

    /* renamed from: f */
    protected List<AbstractC1554a> f7050f = new ArrayList();

    /* renamed from: g */
    protected int f7051g = -1;

    /* renamed from: i */
    private Integer f7053i = null;

    /* renamed from: j */
    private Set<AbstractC1564i> f7054j = new HashSet();

    /* renamed from: k */
    private AtomicBoolean f7055k = new AtomicBoolean(true);

    /* renamed from: l */
    private Runnable f7056l = new RunnableC1556a();

    /* renamed from: m */
    protected int f7057m = 1;

    /* renamed from: n */
    private Set<Bitmap> f7058n = new HashSet();

    /* renamed from: o */
    protected Map<Bitmap, Canvas> f7059o = new WeakHashMap();

    /* renamed from: r */
    private W f7062r = mo12283y();

    /* renamed from: s */
    private R f7063s = null;

    /* renamed from: t */
    private boolean f7064t = false;

    /* renamed from: u */
    private volatile EnumC1565j f7065u = EnumC1565j.IDLE;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.h.a.a.c.b$a */
    /* loaded from: classes.dex */
    public class RunnableC1556a implements Runnable {
        RunnableC1556a() {
            AbstractC1555b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC1555b.this.f7055k.get()) {
                return;
            }
            if (!AbstractC1555b.this.m20400n()) {
                AbstractC1555b.this.m20415M();
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            AbstractC1555b.this.f7049e.postDelayed(this, Math.max(0L, AbstractC1555b.this.m20416L() - (System.currentTimeMillis() - currentTimeMillis)));
            for (AbstractC1564i abstractC1564i : AbstractC1555b.this.f7054j) {
                abstractC1564i.mo20390b(AbstractC1555b.this.f7060p);
            }
        }
    }

    /* renamed from: c.h.a.a.c.b$b */
    /* loaded from: classes.dex */
    public class RunnableC1557b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC1564i f7067a;

        RunnableC1557b(AbstractC1564i abstractC1564i) {
            AbstractC1555b.this = r1;
            this.f7067a = abstractC1564i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1555b.this.f7054j.add(this.f7067a);
        }
    }

    /* renamed from: c.h.a.a.c.b$c */
    /* loaded from: classes.dex */
    public class RunnableC1558c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC1564i f7069a;

        RunnableC1558c(AbstractC1564i abstractC1564i) {
            AbstractC1555b.this = r1;
            this.f7069a = abstractC1564i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1555b.this.f7054j.remove(this.f7069a);
        }
    }

    /* renamed from: c.h.a.a.c.b$d */
    /* loaded from: classes.dex */
    public class RunnableC1559d implements Runnable {
        RunnableC1559d() {
            AbstractC1555b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC1555b.this.f7054j.size() == 0) {
                AbstractC1555b.this.m20415M();
            }
        }
    }

    /* renamed from: c.h.a.a.c.b$e */
    /* loaded from: classes.dex */
    public class RunnableC1560e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Thread f7072a;

        RunnableC1560e(Thread thread) {
            AbstractC1555b.this = r1;
            this.f7072a = thread;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (AbstractC1555b.this.f7061q == null) {
                        if (AbstractC1555b.this.f7063s == null) {
                            AbstractC1555b abstractC1555b = AbstractC1555b.this;
                            abstractC1555b.f7063s = abstractC1555b.mo12284w(abstractC1555b.f7048d.mo20378a());
                        } else {
                            AbstractC1555b.this.f7063s.reset();
                        }
                        AbstractC1555b abstractC1555b2 = AbstractC1555b.this;
                        abstractC1555b2.m20392z(abstractC1555b2.mo12292E(abstractC1555b2.f7063s));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    AbstractC1555b.this.f7061q = AbstractC1555b.f7046b;
                }
            } finally {
                LockSupport.unpark(this.f7072a);
            }
        }
    }

    /* renamed from: c.h.a.a.c.b$f */
    /* loaded from: classes.dex */
    public class RunnableC1561f implements Runnable {
        RunnableC1561f() {
            AbstractC1555b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1555b.this.m20424A();
        }
    }

    /* renamed from: c.h.a.a.c.b$g */
    /* loaded from: classes.dex */
    public class RunnableC1562g implements Runnable {
        RunnableC1562g() {
            AbstractC1555b.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1555b.this.m20423B();
        }
    }

    /* renamed from: c.h.a.a.c.b$h */
    /* loaded from: classes.dex */
    public class RunnableC1563h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f7076a;

        RunnableC1563h(boolean z) {
            AbstractC1555b.this = r1;
            this.f7076a = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            AbstractC1555b.this.m20423B();
            try {
                AbstractC1555b abstractC1555b = AbstractC1555b.this;
                abstractC1555b.m20392z(abstractC1555b.mo12292E(abstractC1555b.mo12284w(abstractC1555b.f7048d.mo20378a())));
                if (!this.f7076a) {
                    return;
                }
                AbstractC1555b.this.m20424A();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: c.h.a.a.c.b$i */
    /* loaded from: classes.dex */
    public interface AbstractC1564i {
        /* renamed from: a */
        void mo20391a();

        /* renamed from: b */
        void mo20390b(ByteBuffer byteBuffer);

        /* renamed from: c */
        void mo20389c();
    }

    /* renamed from: c.h.a.a.c.b$j */
    /* loaded from: classes.dex */
    public enum EnumC1565j {
        IDLE,
        RUNNING,
        INITIALIZING,
        FINISHING
    }

    public AbstractC1555b(AbstractC1582b abstractC1582b, AbstractC1564i abstractC1564i) {
        this.f7048d = abstractC1582b;
        if (abstractC1564i != null) {
            this.f7054j.add(abstractC1564i);
        }
        int m20388a = C1566a.m20387b().m20388a();
        this.f7047c = m20388a;
        this.f7049e = new Handler(C1566a.m20387b().m20386c(m20388a));
    }

    /* renamed from: A */
    public void m20424A() {
        this.f7055k.compareAndSet(true, false);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            if (this.f7050f.size() == 0) {
                R r = this.f7063s;
                if (r == null) {
                    this.f7063s = mo12284w(this.f7048d.mo20378a());
                } else {
                    r.reset();
                }
                m20392z(mo12292E(this.f7063s));
            }
            String str = f7045a;
            Log.i(str, m20399o() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - currentTimeMillis));
            this.f7065u = EnumC1565j.RUNNING;
            if (m20394v() != 0 && this.f7064t) {
                Log.i(str, m20399o() + " No need to started");
                return;
            }
            this.f7051g = -1;
            this.f7056l.run();
            for (AbstractC1564i abstractC1564i : this.f7054j) {
                abstractC1564i.mo20391a();
            }
        } catch (Throwable th) {
            String str2 = f7045a;
            Log.i(str2, m20399o() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - currentTimeMillis));
            this.f7065u = EnumC1565j.RUNNING;
            throw th;
        }
    }

    /* renamed from: B */
    public void m20423B() {
        this.f7049e.removeCallbacks(this.f7056l);
        this.f7050f.clear();
        for (Bitmap bitmap : this.f7058n) {
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
        this.f7058n.clear();
        if (this.f7060p != null) {
            this.f7060p = null;
        }
        this.f7059o.clear();
        try {
            R r = this.f7063s;
            if (r != null) {
                r.close();
                this.f7063s = null;
            }
            W w = this.f7062r;
            if (w != null) {
                w.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        mo12291G();
        this.f7065u = EnumC1565j.IDLE;
        for (AbstractC1564i abstractC1564i : this.f7054j) {
            abstractC1564i.mo20389c();
        }
    }

    /* renamed from: L */
    public long m20416L() {
        int i = this.f7051g + 1;
        this.f7051g = i;
        if (i >= m20395t()) {
            this.f7051g = 0;
            this.f7052h++;
        }
        AbstractC1554a m20397r = m20397r(this.f7051g);
        if (m20397r == null) {
            return 0L;
        }
        mo12290I(m20397r);
        return m20397r.f7044f;
    }

    /* renamed from: n */
    public boolean m20400n() {
        if (m20422C() && this.f7050f.size() != 0) {
            if (m20394v() <= 0 || this.f7052h < m20394v() - 1) {
                return true;
            }
            if (this.f7052h == m20394v() - 1 && this.f7051g < m20395t() - 1) {
                return true;
            }
            this.f7064t = true;
            return false;
        }
        return false;
    }

    /* renamed from: o */
    private String m20399o() {
        return "";
    }

    /* renamed from: r */
    private AbstractC1554a m20397r(int i) {
        if (i < 0 || i >= this.f7050f.size()) {
            return null;
        }
        return this.f7050f.get(i);
    }

    /* renamed from: t */
    private int m20395t() {
        return this.f7050f.size();
    }

    /* renamed from: v */
    private int m20394v() {
        Integer num = this.f7053i;
        return num != null ? num.intValue() : mo12285u();
    }

    /* renamed from: z */
    public void m20392z(Rect rect) {
        this.f7061q = rect;
        int width = rect.width() * rect.height();
        int i = this.f7057m;
        this.f7060p = ByteBuffer.allocate(((width / (i * i)) + 1) * 4);
        if (this.f7062r == null) {
            this.f7062r = mo12283y();
        }
    }

    /* renamed from: C */
    public boolean m20422C() {
        return this.f7065u == EnumC1565j.RUNNING || this.f7065u == EnumC1565j.INITIALIZING;
    }

    /* renamed from: D */
    public Bitmap m20421D(int i, int i2) {
        Iterator<Bitmap> it = this.f7058n.iterator();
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
    protected abstract Rect mo12292E(R r);

    /* renamed from: F */
    public void m20420F(Bitmap bitmap) {
        if (bitmap == null || this.f7058n.contains(bitmap)) {
            return;
        }
        this.f7058n.add(bitmap);
    }

    /* renamed from: G */
    protected abstract void mo12291G();

    /* renamed from: H */
    public void m20419H(AbstractC1564i abstractC1564i) {
        this.f7049e.post(new RunnableC1558c(abstractC1564i));
    }

    /* renamed from: I */
    protected abstract void mo12290I(AbstractC1554a abstractC1554a);

    /* renamed from: J */
    public boolean m20418J(int i, int i2) {
        int mo12286q = mo12286q(i, i2);
        if (mo12286q != this.f7057m) {
            this.f7057m = mo12286q;
            boolean m20422C = m20422C();
            this.f7049e.removeCallbacks(this.f7056l);
            this.f7049e.post(new RunnableC1563h(m20422C));
            return true;
        }
        return false;
    }

    /* renamed from: K */
    public void m20417K() {
        if (this.f7061q == f7046b) {
            return;
        }
        if (this.f7065u != EnumC1565j.RUNNING) {
            EnumC1565j enumC1565j = this.f7065u;
            EnumC1565j enumC1565j2 = EnumC1565j.INITIALIZING;
            if (enumC1565j != enumC1565j2) {
                if (this.f7065u == EnumC1565j.FINISHING) {
                    String str = f7045a;
                    Log.e(str, m20399o() + " Processing,wait for finish at " + this.f7065u);
                }
                this.f7065u = enumC1565j2;
                if (Looper.myLooper() == this.f7049e.getLooper()) {
                    m20424A();
                    return;
                } else {
                    this.f7049e.post(new RunnableC1561f());
                    return;
                }
            }
        }
        String str2 = f7045a;
        Log.i(str2, m20399o() + " Already started");
    }

    /* renamed from: M */
    public void m20415M() {
        if (this.f7061q == f7046b) {
            return;
        }
        EnumC1565j enumC1565j = this.f7065u;
        EnumC1565j enumC1565j2 = EnumC1565j.FINISHING;
        if (enumC1565j == enumC1565j2 || this.f7065u == EnumC1565j.IDLE) {
            String str = f7045a;
            Log.i(str, m20399o() + "No need to stop");
            return;
        }
        if (this.f7065u == EnumC1565j.INITIALIZING) {
            String str2 = f7045a;
            Log.e(str2, m20399o() + "Processing,wait for finish at " + this.f7065u);
        }
        this.f7065u = enumC1565j2;
        if (Looper.myLooper() == this.f7049e.getLooper()) {
            m20423B();
        } else {
            this.f7049e.post(new RunnableC1562g());
        }
    }

    /* renamed from: N */
    public void m20414N() {
        this.f7049e.post(new RunnableC1559d());
    }

    /* renamed from: m */
    public void m20401m(AbstractC1564i abstractC1564i) {
        this.f7049e.post(new RunnableC1557b(abstractC1564i));
    }

    /* renamed from: p */
    public Rect m20398p() {
        if (this.f7061q == null) {
            if (this.f7065u == EnumC1565j.FINISHING) {
                Log.e(f7045a, "In finishing,do not interrupt");
            }
            Thread currentThread = Thread.currentThread();
            this.f7049e.post(new RunnableC1560e(currentThread));
            LockSupport.park(currentThread);
        }
        return this.f7061q;
    }

    /* renamed from: q */
    protected int mo12286q(int i, int i2) {
        int i3 = 1;
        if (i != 0 && i2 != 0) {
            int min = Math.min(m20398p().width() / i, m20398p().height() / i2);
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
    public Bitmap m20396s(int i) {
        if (this.f7065u != EnumC1565j.IDLE) {
            String str = f7045a;
            Log.e(str, m20399o() + ",stop first");
            return null;
        }
        this.f7065u = EnumC1565j.RUNNING;
        int i2 = 0;
        this.f7055k.compareAndSet(true, false);
        if (this.f7050f.size() == 0) {
            R r = this.f7063s;
            if (r == null) {
                this.f7063s = mo12284w(this.f7048d.mo20378a());
            } else {
                r.reset();
            }
            m20392z(mo12292E(this.f7063s));
        }
        if (i < 0) {
            i += this.f7050f.size();
        }
        if (i >= 0) {
            i2 = i;
        }
        this.f7051g = -1;
        while (this.f7051g < i2 && m20400n()) {
            m20416L();
        }
        this.f7060p.rewind();
        Bitmap createBitmap = Bitmap.createBitmap(m20398p().width() / m20393x(), m20398p().height() / m20393x(), Bitmap.Config.ARGB_8888);
        createBitmap.copyPixelsFromBuffer(this.f7060p);
        m20423B();
        return createBitmap;
    }

    /* renamed from: u */
    protected abstract int mo12285u();

    /* renamed from: w */
    protected abstract R mo12284w(Reader reader);

    /* renamed from: x */
    public int m20393x() {
        return this.f7057m;
    }

    /* renamed from: y */
    protected abstract W mo12283y();
}
