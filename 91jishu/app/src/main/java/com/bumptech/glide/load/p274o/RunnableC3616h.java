package com.bumptech.glide.load.p274o;

import android.os.Build;
import android.util.Log;
import com.bumptech.glide.C3444e;
import com.bumptech.glide.C3484j;
import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.AbstractC3545m;
import com.bumptech.glide.load.AbstractC3546n;
import com.bumptech.glide.load.C3539i;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.EnumC3497c;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.load.data.AbstractC3505e;
import com.bumptech.glide.load.p274o.AbstractC3613f;
import com.bumptech.glide.load.p274o.C3625i;
import com.bumptech.glide.load.p274o.p276b0.AbstractC3578a;
import com.bumptech.glide.load.p280q.p281d.C3796n;
import com.bumptech.glide.p295t.C3951f;
import com.bumptech.glide.p295t.p296l.AbstractC3968c;
import com.bumptech.glide.p295t.p296l.C3959a;
import com.bumptech.glide.p295t.p296l.C3967b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p006b.p028g.p037k.AbstractC1078e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.h */
/* loaded from: classes.dex */
public class RunnableC3616h<R> implements AbstractC3613f.AbstractC3614a, Runnable, Comparable<RunnableC3616h<?>>, C3959a.AbstractC3965f {

    /* renamed from: A */
    private EnumC3495a f14238A;

    /* renamed from: B */
    private AbstractC3503d<?> f14239B;

    /* renamed from: C */
    private volatile AbstractC3613f f14240C;

    /* renamed from: D */
    private volatile boolean f14241D;

    /* renamed from: G */
    private volatile boolean f14242G;

    /* renamed from: H */
    private boolean f14243H;

    /* renamed from: d */
    private final AbstractC3621e f14247d;

    /* renamed from: e */
    private final AbstractC1078e<RunnableC3616h<?>> f14248e;

    /* renamed from: h */
    private C3444e f14251h;

    /* renamed from: i */
    private AbstractC3537g f14252i;

    /* renamed from: j */
    private EnumC3448h f14253j;

    /* renamed from: k */
    private C3647n f14254k;

    /* renamed from: l */
    private int f14255l;

    /* renamed from: m */
    private int f14256m;

    /* renamed from: n */
    private AbstractC3627j f14257n;

    /* renamed from: o */
    private C3542j f14258o;

    /* renamed from: p */
    private AbstractC3618b<R> f14259p;

    /* renamed from: q */
    private int f14260q;

    /* renamed from: r */
    private EnumC3624h f14261r;

    /* renamed from: s */
    private EnumC3623g f14262s;

    /* renamed from: t */
    private long f14263t;

    /* renamed from: u */
    private boolean f14264u;

    /* renamed from: v */
    private Object f14265v;

    /* renamed from: w */
    private Thread f14266w;

    /* renamed from: x */
    private AbstractC3537g f14267x;

    /* renamed from: y */
    private AbstractC3537g f14268y;

    /* renamed from: z */
    private Object f14269z;

    /* renamed from: a */
    private final C3615g<R> f14244a = new C3615g<>();

    /* renamed from: b */
    private final List<Throwable> f14245b = new ArrayList();

    /* renamed from: c */
    private final AbstractC3968c f14246c = AbstractC3968c.m12920a();

    /* renamed from: f */
    private final C3620d<?> f14249f = new C3620d<>();

    /* renamed from: g */
    private final C3622f f14250g = new C3622f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.h$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3617a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14270a;

        /* renamed from: b */
        static final /* synthetic */ int[] f14271b;

        /* renamed from: c */
        static final /* synthetic */ int[] f14272c;

        static {
            int[] iArr = new int[EnumC3497c.values().length];
            f14272c = iArr;
            try {
                iArr[EnumC3497c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14272c[EnumC3497c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC3624h.values().length];
            f14271b = iArr2;
            try {
                iArr2[EnumC3624h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14271b[EnumC3624h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14271b[EnumC3624h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14271b[EnumC3624h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14271b[EnumC3624h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[EnumC3623g.values().length];
            f14270a = iArr3;
            try {
                iArr3[EnumC3623g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14270a[EnumC3623g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14270a[EnumC3623g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.h$b */
    /* loaded from: classes.dex */
    public interface AbstractC3618b<R> {
        /* renamed from: a */
        void mo13710a(C3651q c3651q);

        /* renamed from: c */
        void mo13709c(AbstractC3658v<R> abstractC3658v, EnumC3495a enumC3495a, boolean z);

        /* renamed from: d */
        void mo13708d(RunnableC3616h<?> runnableC3616h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.h$c */
    /* loaded from: classes.dex */
    public final class C3619c<Z> implements C3625i.AbstractC3626a<Z> {

        /* renamed from: a */
        private final EnumC3495a f14273a;

        C3619c(EnumC3495a enumC3495a) {
            this.f14273a = enumC3495a;
        }

        @Override // com.bumptech.glide.load.p274o.C3625i.AbstractC3626a
        /* renamed from: a */
        public AbstractC3658v<Z> mo13731a(AbstractC3658v<Z> abstractC3658v) {
            return RunnableC3616h.this.m13749u(this.f14273a, abstractC3658v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.h$d */
    /* loaded from: classes.dex */
    public static class C3620d<Z> {

        /* renamed from: a */
        private AbstractC3537g f14275a;

        /* renamed from: b */
        private AbstractC3545m<Z> f14276b;

        /* renamed from: c */
        private C3656u<Z> f14277c;

        C3620d() {
        }

        /* renamed from: a */
        void m13743a() {
            this.f14275a = null;
            this.f14276b = null;
            this.f14277c = null;
        }

        /* renamed from: b */
        void m13742b(AbstractC3621e abstractC3621e, C3542j c3542j) {
            C3967b.m12924a("DecodeJob.encode");
            try {
                abstractC3621e.mo13712a().mo13833a(this.f14275a, new C3612e(this.f14276b, this.f14277c, c3542j));
            } finally {
                this.f14277c.m13657f();
                C3967b.m12921d();
            }
        }

        /* renamed from: c */
        boolean m13741c() {
            return this.f14277c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: d */
        <X> void m13740d(AbstractC3537g abstractC3537g, AbstractC3545m<X> abstractC3545m, C3656u<X> c3656u) {
            this.f14275a = abstractC3537g;
            this.f14276b = abstractC3545m;
            this.f14277c = c3656u;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.h$e */
    /* loaded from: classes.dex */
    public interface AbstractC3621e {
        /* renamed from: a */
        AbstractC3578a mo13712a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.h$f */
    /* loaded from: classes.dex */
    public static class C3622f {

        /* renamed from: a */
        private boolean f14278a;

        /* renamed from: b */
        private boolean f14279b;

        /* renamed from: c */
        private boolean f14280c;

        C3622f() {
        }

        /* renamed from: a */
        private boolean m13739a(boolean z) {
            return (this.f14280c || z || this.f14279b) && this.f14278a;
        }

        /* renamed from: b */
        synchronized boolean m13738b() {
            this.f14279b = true;
            return m13739a(false);
        }

        /* renamed from: c */
        synchronized boolean m13737c() {
            this.f14280c = true;
            return m13739a(false);
        }

        /* renamed from: d */
        synchronized boolean m13736d(boolean z) {
            this.f14278a = true;
            return m13739a(z);
        }

        /* renamed from: e */
        synchronized void m13735e() {
            this.f14279b = false;
            this.f14278a = false;
            this.f14280c = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.h$g */
    /* loaded from: classes.dex */
    public enum EnumC3623g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.h$h */
    /* loaded from: classes.dex */
    public enum EnumC3624h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3616h(AbstractC3621e abstractC3621e, AbstractC1078e<RunnableC3616h<?>> abstractC1078e) {
        this.f14247d = abstractC3621e;
        this.f14248e = abstractC1078e;
    }

    /* renamed from: A */
    private void m13767A() {
        Throwable th;
        this.f14246c.mo12918c();
        if (!this.f14241D) {
            this.f14241D = true;
            return;
        }
        if (this.f14245b.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.f14245b;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    /* renamed from: f */
    private <Data> AbstractC3658v<R> m13764f(AbstractC3503d<?> abstractC3503d, Data data, EnumC3495a enumC3495a) {
        if (data == null) {
            return null;
        }
        try {
            long m12977b = C3951f.m12977b();
            AbstractC3658v<R> m13763g = m13763g(data, enumC3495a);
            if (Log.isLoggable("DecodeJob", 2)) {
                m13756n("Decoded result " + m13763g, m12977b);
            }
            return m13763g;
        } finally {
            abstractC3503d.mo7546b();
        }
    }

    /* renamed from: g */
    private <Data> AbstractC3658v<R> m13763g(Data data, EnumC3495a enumC3495a) {
        return m13745y(data, enumC3495a, (C3655t<Data, ?, R>) this.f14244a.m13784h(data.getClass()));
    }

    /* renamed from: h */
    private void m13762h() {
        if (Log.isLoggable("DecodeJob", 2)) {
            long j = this.f14263t;
            m13755o("Retrieved data", j, "data: " + this.f14269z + ", cache key: " + this.f14267x + ", fetcher: " + this.f14239B);
        }
        AbstractC3658v<R> abstractC3658v = null;
        try {
            abstractC3658v = m13764f(this.f14239B, this.f14269z, this.f14238A);
        } catch (C3651q e) {
            e.m13670i(this.f14268y, this.f14238A);
            this.f14245b.add(e);
        }
        if (abstractC3658v != null) {
            m13753q(abstractC3658v, this.f14238A, this.f14243H);
        } else {
            m13746x();
        }
    }

    /* renamed from: i */
    private AbstractC3613f m13761i() {
        int i = C3617a.f14271b[this.f14261r.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return new C3600c(this.f14244a, this);
            }
            if (i == 3) {
                return new C3663z(this.f14244a, this);
            }
            if (i == 4) {
                return null;
            }
            throw new IllegalStateException("Unrecognized stage: " + this.f14261r);
        }
        return new C3659w(this.f14244a, this);
    }

    /* renamed from: j */
    private EnumC3624h m13760j(EnumC3624h enumC3624h) {
        int i = C3617a.f14271b[enumC3624h.ordinal()];
        if (i == 1) {
            return this.f14257n.mo13730a() ? EnumC3624h.DATA_CACHE : m13760j(EnumC3624h.DATA_CACHE);
        } else if (i == 2) {
            return this.f14264u ? EnumC3624h.FINISHED : EnumC3624h.SOURCE;
        } else if (i == 3 || i == 4) {
            return EnumC3624h.FINISHED;
        } else {
            if (i == 5) {
                return this.f14257n.mo13729b() ? EnumC3624h.RESOURCE_CACHE : m13760j(EnumC3624h.RESOURCE_CACHE);
            }
            throw new IllegalArgumentException("Unrecognized stage: " + enumC3624h);
        }
    }

    /* renamed from: k */
    private C3542j m13759k(EnumC3495a enumC3495a) {
        C3542j c3542j = this.f14258o;
        if (Build.VERSION.SDK_INT < 26) {
            return c3542j;
        }
        boolean z = enumC3495a == EnumC3495a.RESOURCE_DISK_CACHE || this.f14244a.m13769w();
        C3539i<Boolean> c3539i = C3796n.f14587e;
        Boolean bool = (Boolean) c3542j.m13926b(c3539i);
        if (bool != null && (!bool.booleanValue() || z)) {
            return c3542j;
        }
        C3542j c3542j2 = new C3542j();
        c3542j2.m13925c(this.f14258o);
        c3542j2.m13924d(c3539i, Boolean.valueOf(z));
        return c3542j2;
    }

    /* renamed from: l */
    private int m13758l() {
        return this.f14253j.ordinal();
    }

    /* renamed from: n */
    private void m13756n(String str, long j) {
        m13755o(str, j, null);
    }

    /* renamed from: o */
    private void m13755o(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(C3951f.m12978a(j));
        sb.append(", load key: ");
        sb.append(this.f14254k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    /* renamed from: p */
    private void m13754p(AbstractC3658v<R> abstractC3658v, EnumC3495a enumC3495a, boolean z) {
        m13767A();
        this.f14259p.mo13709c(abstractC3658v, enumC3495a, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    private void m13753q(AbstractC3658v<R> abstractC3658v, EnumC3495a enumC3495a, boolean z) {
        if (abstractC3658v instanceof AbstractC3653r) {
            ((AbstractC3653r) abstractC3658v).mo13370a();
        }
        C3656u c3656u = 0;
        if (this.f14249f.m13741c()) {
            abstractC3658v = C3656u.m13659d(abstractC3658v);
            c3656u = abstractC3658v;
        }
        m13754p(abstractC3658v, enumC3495a, z);
        this.f14261r = EnumC3624h.ENCODE;
        try {
            if (this.f14249f.m13741c()) {
                this.f14249f.m13742b(this.f14247d, this.f14258o);
            }
            m13751s();
        } finally {
            if (c3656u != 0) {
                c3656u.m13657f();
            }
        }
    }

    /* renamed from: r */
    private void m13752r() {
        m13767A();
        this.f14259p.mo13710a(new C3651q("Failed to load resource", new ArrayList(this.f14245b)));
        m13750t();
    }

    /* renamed from: s */
    private void m13751s() {
        if (this.f14250g.m13738b()) {
            m13747w();
        }
    }

    /* renamed from: t */
    private void m13750t() {
        if (this.f14250g.m13737c()) {
            m13747w();
        }
    }

    /* renamed from: w */
    private void m13747w() {
        this.f14250g.m13735e();
        this.f14249f.m13743a();
        this.f14244a.m13791a();
        this.f14241D = false;
        this.f14251h = null;
        this.f14252i = null;
        this.f14258o = null;
        this.f14253j = null;
        this.f14254k = null;
        this.f14259p = null;
        this.f14261r = null;
        this.f14240C = null;
        this.f14266w = null;
        this.f14267x = null;
        this.f14269z = null;
        this.f14238A = null;
        this.f14239B = null;
        this.f14263t = 0L;
        this.f14242G = false;
        this.f14265v = null;
        this.f14245b.clear();
        this.f14248e.mo12928a(this);
    }

    /* renamed from: x */
    private void m13746x() {
        this.f14266w = Thread.currentThread();
        this.f14263t = C3951f.m12977b();
        boolean z = false;
        while (!this.f14242G && this.f14240C != null && !(z = this.f14240C.mo13651b())) {
            this.f14261r = m13760j(this.f14261r);
            this.f14240C = m13761i();
            if (this.f14261r == EnumC3624h.SOURCE) {
                mo13650c();
                return;
            }
        }
        if ((this.f14261r == EnumC3624h.FINISHED || this.f14242G) && !z) {
            m13752r();
        }
    }

    /* renamed from: y */
    private <Data, ResourceType> AbstractC3658v<R> m13745y(Data data, EnumC3495a enumC3495a, C3655t<Data, ResourceType, R> c3655t) {
        C3542j m13759k = m13759k(enumC3495a);
        AbstractC3505e<Data> m14030l = this.f14251h.m14153i().m14030l(data);
        try {
            return c3655t.m13662a(m14030l, m13759k, this.f14255l, this.f14256m, new C3619c(enumC3495a));
        } finally {
            m14030l.mo13421b();
        }
    }

    /* renamed from: z */
    private void m13744z() {
        int i = C3617a.f14270a[this.f14262s.ordinal()];
        if (i == 1) {
            this.f14261r = m13760j(EnumC3624h.INITIALIZE);
            this.f14240C = m13761i();
        } else if (i != 2) {
            if (i == 3) {
                m13762h();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f14262s);
        }
        m13746x();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: B */
    public boolean m13766B() {
        EnumC3624h m13760j = m13760j(EnumC3624h.INITIALIZE);
        return m13760j == EnumC3624h.RESOURCE_CACHE || m13760j == EnumC3624h.DATA_CACHE;
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3613f.AbstractC3614a
    /* renamed from: a */
    public void mo13652a(AbstractC3537g abstractC3537g, Exception exc, AbstractC3503d<?> abstractC3503d, EnumC3495a enumC3495a) {
        abstractC3503d.mo7546b();
        C3651q c3651q = new C3651q("Fetching data failed", exc);
        c3651q.m13669j(abstractC3537g, enumC3495a, abstractC3503d.mo7547a());
        this.f14245b.add(c3651q);
        if (Thread.currentThread() == this.f14266w) {
            m13746x();
            return;
        }
        this.f14262s = EnumC3623g.SWITCH_TO_SOURCE_SERVICE;
        this.f14259p.mo13708d(this);
    }

    @Override // com.bumptech.glide.p295t.p296l.C3959a.AbstractC3965f
    /* renamed from: b */
    public AbstractC3968c mo12926b() {
        return this.f14246c;
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3613f.AbstractC3614a
    /* renamed from: c */
    public void mo13650c() {
        this.f14262s = EnumC3623g.SWITCH_TO_SOURCE_SERVICE;
        this.f14259p.mo13708d(this);
    }

    public void cancel() {
        this.f14242G = true;
        AbstractC3613f abstractC3613f = this.f14240C;
        if (abstractC3613f != null) {
            abstractC3613f.cancel();
        }
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3613f.AbstractC3614a
    /* renamed from: d */
    public void mo13649d(AbstractC3537g abstractC3537g, Object obj, AbstractC3503d<?> abstractC3503d, EnumC3495a enumC3495a, AbstractC3537g abstractC3537g2) {
        this.f14267x = abstractC3537g;
        this.f14269z = obj;
        this.f14239B = abstractC3503d;
        this.f14238A = enumC3495a;
        this.f14268y = abstractC3537g2;
        boolean z = false;
        if (abstractC3537g != this.f14244a.m13789c().get(0)) {
            z = true;
        }
        this.f14243H = z;
        if (Thread.currentThread() != this.f14266w) {
            this.f14262s = EnumC3623g.DECODE_DATA;
            this.f14259p.mo13708d(this);
            return;
        }
        C3967b.m12924a("DecodeJob.decodeFromRetrievedData");
        try {
            m13762h();
        } finally {
            C3967b.m12921d();
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: e */
    public int compareTo(RunnableC3616h<?> runnableC3616h) {
        int m13758l = m13758l() - runnableC3616h.m13758l();
        return m13758l == 0 ? this.f14260q - runnableC3616h.f14260q : m13758l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public RunnableC3616h<R> m13757m(C3444e c3444e, Object obj, C3647n c3647n, AbstractC3537g abstractC3537g, int i, int i2, Class<?> cls, Class<R> cls2, EnumC3448h enumC3448h, AbstractC3627j abstractC3627j, Map<Class<?>, AbstractC3546n<?>> map, boolean z, boolean z2, boolean z3, C3542j c3542j, AbstractC3618b<R> abstractC3618b, int i3) {
        this.f14244a.m13771u(c3444e, obj, abstractC3537g, i, i2, abstractC3627j, cls, cls2, enumC3448h, c3542j, map, z, z2, this.f14247d);
        this.f14251h = c3444e;
        this.f14252i = abstractC3537g;
        this.f14253j = enumC3448h;
        this.f14254k = c3647n;
        this.f14255l = i;
        this.f14256m = i2;
        this.f14257n = abstractC3627j;
        this.f14264u = z3;
        this.f14258o = c3542j;
        this.f14259p = abstractC3618b;
        this.f14260q = i3;
        this.f14262s = EnumC3623g.INITIALIZE;
        this.f14265v = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        C3967b.m12923b("DecodeJob#run(model=%s)", this.f14265v);
        AbstractC3503d<?> abstractC3503d = this.f14239B;
        try {
            try {
                if (this.f14242G) {
                    m13752r();
                    if (abstractC3503d != null) {
                        abstractC3503d.mo7546b();
                    }
                    C3967b.m12921d();
                    return;
                }
                m13744z();
                if (abstractC3503d != null) {
                    abstractC3503d.mo7546b();
                }
                C3967b.m12921d();
            } catch (C3577b e) {
                throw e;
            }
        }
    }

    /* renamed from: u */
    <Z> AbstractC3658v<Z> m13749u(EnumC3495a enumC3495a, AbstractC3658v<Z> abstractC3658v) {
        AbstractC3658v<Z> abstractC3658v2;
        AbstractC3546n<Z> abstractC3546n;
        EnumC3497c enumC3497c;
        AbstractC3537g c3611d;
        Class<?> cls = abstractC3658v.get().getClass();
        AbstractC3545m<Z> abstractC3545m = null;
        if (enumC3495a != EnumC3495a.RESOURCE_DISK_CACHE) {
            AbstractC3546n<Z> m13774r = this.f14244a.m13774r(cls);
            abstractC3546n = m13774r;
            abstractC3658v2 = m13774r.mo2243a(this.f14251h, abstractC3658v, this.f14255l, this.f14256m);
        } else {
            abstractC3658v2 = abstractC3658v;
            abstractC3546n = null;
        }
        if (!abstractC3658v.equals(abstractC3658v2)) {
            abstractC3658v.recycle();
        }
        if (this.f14244a.m13770v(abstractC3658v2)) {
            abstractC3545m = this.f14244a.m13778n(abstractC3658v2);
            enumC3497c = abstractC3545m.mo13372b(this.f14258o);
        } else {
            enumC3497c = EnumC3497c.NONE;
        }
        AbstractC3545m abstractC3545m2 = abstractC3545m;
        if (this.f14257n.mo13727d(!this.f14244a.m13768x(this.f14267x), enumC3495a, enumC3497c)) {
            if (abstractC3545m2 == null) {
                throw new C3484j.C3488d(abstractC3658v2.get().getClass());
            }
            int i = C3617a.f14272c[enumC3497c.ordinal()];
            if (i == 1) {
                c3611d = new C3611d(this.f14267x, this.f14252i);
            } else if (i != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + enumC3497c);
            } else {
                c3611d = new C3660x(this.f14244a.m13790b(), this.f14267x, this.f14252i, this.f14255l, this.f14256m, abstractC3546n, cls, this.f14258o);
            }
            C3656u m13659d = C3656u.m13659d(abstractC3658v2);
            this.f14249f.m13740d(c3611d, abstractC3545m2, m13659d);
            return m13659d;
        }
        return abstractC3658v2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: v */
    public void m13748v(boolean z) {
        if (this.f14250g.m13736d(z)) {
            m13747w();
        }
    }
}
