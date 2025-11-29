package com.bumptech.glide.load.p279o;

import android.os.Build;
import android.util.Log;
import com.bumptech.glide.C3517e;
import com.bumptech.glide.C3557j;
import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.AbstractC3618m;
import com.bumptech.glide.load.AbstractC3619n;
import com.bumptech.glide.load.C3612i;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.EnumC3570c;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.load.data.AbstractC3578e;
import com.bumptech.glide.load.p279o.AbstractC3686f;
import com.bumptech.glide.load.p279o.C3698i;
import com.bumptech.glide.load.p279o.p281b0.AbstractC3651a;
import com.bumptech.glide.load.p285q.p286d.C3869n;
import com.bumptech.glide.p300t.C4024f;
import com.bumptech.glide.p300t.p301l.AbstractC4041c;
import com.bumptech.glide.p300t.p301l.C4032a;
import com.bumptech.glide.p300t.p301l.C4040b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p006b.p028g.p037k.AbstractC1086e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.h */
/* loaded from: classes.dex */
public class RunnableC3689h<R> implements AbstractC3686f.AbstractC3687a, Runnable, Comparable<RunnableC3689h<?>>, C4032a.AbstractC4038f {

    /* renamed from: A */
    private EnumC3568a f14411A;

    /* renamed from: B */
    private AbstractC3576d<?> f14412B;

    /* renamed from: C */
    private volatile AbstractC3686f f14413C;

    /* renamed from: D */
    private volatile boolean f14414D;

    /* renamed from: G */
    private volatile boolean f14415G;

    /* renamed from: H */
    private boolean f14416H;

    /* renamed from: d */
    private final AbstractC3694e f14420d;

    /* renamed from: e */
    private final AbstractC1086e<RunnableC3689h<?>> f14421e;

    /* renamed from: h */
    private C3517e f14424h;

    /* renamed from: i */
    private AbstractC3610g f14425i;

    /* renamed from: j */
    private EnumC3521h f14426j;

    /* renamed from: k */
    private C3720n f14427k;

    /* renamed from: l */
    private int f14428l;

    /* renamed from: m */
    private int f14429m;

    /* renamed from: n */
    private AbstractC3700j f14430n;

    /* renamed from: o */
    private C3615j f14431o;

    /* renamed from: p */
    private AbstractC3691b<R> f14432p;

    /* renamed from: q */
    private int f14433q;

    /* renamed from: r */
    private EnumC3697h f14434r;

    /* renamed from: s */
    private EnumC3696g f14435s;

    /* renamed from: t */
    private long f14436t;

    /* renamed from: u */
    private boolean f14437u;

    /* renamed from: v */
    private Object f14438v;

    /* renamed from: w */
    private Thread f14439w;

    /* renamed from: x */
    private AbstractC3610g f14440x;

    /* renamed from: y */
    private AbstractC3610g f14441y;

    /* renamed from: z */
    private Object f14442z;

    /* renamed from: a */
    private final C3688g<R> f14417a = new C3688g<>();

    /* renamed from: b */
    private final List<Throwable> f14418b = new ArrayList();

    /* renamed from: c */
    private final AbstractC4041c f14419c = AbstractC4041c.m13831a();

    /* renamed from: f */
    private final C3693d<?> f14422f = new C3693d<>();

    /* renamed from: g */
    private final C3695f f14423g = new C3695f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.h$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3690a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14443a;

        /* renamed from: b */
        static final /* synthetic */ int[] f14444b;

        /* renamed from: c */
        static final /* synthetic */ int[] f14445c;

        static {
            int[] iArr = new int[EnumC3570c.values().length];
            f14445c = iArr;
            try {
                iArr[EnumC3570c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14445c[EnumC3570c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC3697h.values().length];
            f14444b = iArr2;
            try {
                iArr2[EnumC3697h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14444b[EnumC3697h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14444b[EnumC3697h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14444b[EnumC3697h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14444b[EnumC3697h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[EnumC3696g.values().length];
            f14443a = iArr3;
            try {
                iArr3[EnumC3696g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14443a[EnumC3696g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14443a[EnumC3696g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.h$b */
    /* loaded from: classes.dex */
    public interface AbstractC3691b<R> {
        /* renamed from: a */
        void mo14621a(C3724q c3724q);

        /* renamed from: c */
        void mo14620c(AbstractC3731v<R> abstractC3731v, EnumC3568a enumC3568a, boolean z);

        /* renamed from: d */
        void mo14619d(RunnableC3689h<?> runnableC3689h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.h$c */
    /* loaded from: classes.dex */
    public final class C3692c<Z> implements C3698i.AbstractC3699a<Z> {

        /* renamed from: a */
        private final EnumC3568a f14446a;

        C3692c(EnumC3568a enumC3568a) {
            this.f14446a = enumC3568a;
        }

        @Override // com.bumptech.glide.load.p279o.C3698i.AbstractC3699a
        /* renamed from: a */
        public AbstractC3731v<Z> mo14642a(AbstractC3731v<Z> abstractC3731v) {
            return RunnableC3689h.this.m14660u(this.f14446a, abstractC3731v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.h$d */
    /* loaded from: classes.dex */
    public static class C3693d<Z> {

        /* renamed from: a */
        private AbstractC3610g f14448a;

        /* renamed from: b */
        private AbstractC3618m<Z> f14449b;

        /* renamed from: c */
        private C3729u<Z> f14450c;

        C3693d() {
        }

        /* renamed from: a */
        void m14654a() {
            this.f14448a = null;
            this.f14449b = null;
            this.f14450c = null;
        }

        /* renamed from: b */
        void m14653b(AbstractC3694e abstractC3694e, C3615j c3615j) {
            C4040b.m13835a("DecodeJob.encode");
            try {
                abstractC3694e.mo14623a().mo14744a(this.f14448a, new C3685e(this.f14449b, this.f14450c, c3615j));
            } finally {
                this.f14450c.m14568f();
                C4040b.m13832d();
            }
        }

        /* renamed from: c */
        boolean m14652c() {
            return this.f14450c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: d */
        <X> void m14651d(AbstractC3610g abstractC3610g, AbstractC3618m<X> abstractC3618m, C3729u<X> c3729u) {
            this.f14448a = abstractC3610g;
            this.f14449b = abstractC3618m;
            this.f14450c = c3729u;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.h$e */
    /* loaded from: classes.dex */
    public interface AbstractC3694e {
        /* renamed from: a */
        AbstractC3651a mo14623a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.h$f */
    /* loaded from: classes.dex */
    public static class C3695f {

        /* renamed from: a */
        private boolean f14451a;

        /* renamed from: b */
        private boolean f14452b;

        /* renamed from: c */
        private boolean f14453c;

        C3695f() {
        }

        /* renamed from: a */
        private boolean m14650a(boolean z) {
            return (this.f14453c || z || this.f14452b) && this.f14451a;
        }

        /* renamed from: b */
        synchronized boolean m14649b() {
            this.f14452b = true;
            return m14650a(false);
        }

        /* renamed from: c */
        synchronized boolean m14648c() {
            this.f14453c = true;
            return m14650a(false);
        }

        /* renamed from: d */
        synchronized boolean m14647d(boolean z) {
            this.f14451a = true;
            return m14650a(z);
        }

        /* renamed from: e */
        synchronized void m14646e() {
            this.f14452b = false;
            this.f14451a = false;
            this.f14453c = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.h$g */
    /* loaded from: classes.dex */
    public enum EnumC3696g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.h$h */
    /* loaded from: classes.dex */
    public enum EnumC3697h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3689h(AbstractC3694e abstractC3694e, AbstractC1086e<RunnableC3689h<?>> abstractC1086e) {
        this.f14420d = abstractC3694e;
        this.f14421e = abstractC1086e;
    }

    /* renamed from: A */
    private void m14678A() {
        Throwable th;
        this.f14419c.mo13829c();
        if (!this.f14414D) {
            this.f14414D = true;
            return;
        }
        if (this.f14418b.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.f14418b;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    /* renamed from: f */
    private <Data> AbstractC3731v<R> m14675f(AbstractC3576d<?> abstractC3576d, Data data, EnumC3568a enumC3568a) {
        if (data == null) {
            return null;
        }
        try {
            long m13888b = C4024f.m13888b();
            AbstractC3731v<R> m14674g = m14674g(data, enumC3568a);
            if (Log.isLoggable("DecodeJob", 2)) {
                m14667n("Decoded result " + m14674g, m13888b);
            }
            return m14674g;
        } finally {
            abstractC3576d.mo8355b();
        }
    }

    /* renamed from: g */
    private <Data> AbstractC3731v<R> m14674g(Data data, EnumC3568a enumC3568a) {
        return m14656y(data, enumC3568a, (C3728t<Data, ?, R>) this.f14417a.m14695h(data.getClass()));
    }

    /* renamed from: h */
    private void m14673h() {
        if (Log.isLoggable("DecodeJob", 2)) {
            long j = this.f14436t;
            m14666o("Retrieved data", j, "data: " + this.f14442z + ", cache key: " + this.f14440x + ", fetcher: " + this.f14412B);
        }
        AbstractC3731v<R> abstractC3731v = null;
        try {
            abstractC3731v = m14675f(this.f14412B, this.f14442z, this.f14411A);
        } catch (C3724q e) {
            e.m14581i(this.f14441y, this.f14411A);
            this.f14418b.add(e);
        }
        if (abstractC3731v != null) {
            m14664q(abstractC3731v, this.f14411A, this.f14416H);
        } else {
            m14657x();
        }
    }

    /* renamed from: i */
    private AbstractC3686f m14672i() {
        int i = C3690a.f14444b[this.f14434r.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return new C3673c(this.f14417a, this);
            }
            if (i == 3) {
                return new C3736z(this.f14417a, this);
            }
            if (i == 4) {
                return null;
            }
            throw new IllegalStateException("Unrecognized stage: " + this.f14434r);
        }
        return new C3732w(this.f14417a, this);
    }

    /* renamed from: j */
    private EnumC3697h m14671j(EnumC3697h enumC3697h) {
        int i = C3690a.f14444b[enumC3697h.ordinal()];
        if (i == 1) {
            return this.f14430n.mo14641a() ? EnumC3697h.DATA_CACHE : m14671j(EnumC3697h.DATA_CACHE);
        } else if (i == 2) {
            return this.f14437u ? EnumC3697h.FINISHED : EnumC3697h.SOURCE;
        } else if (i == 3 || i == 4) {
            return EnumC3697h.FINISHED;
        } else {
            if (i == 5) {
                return this.f14430n.mo14640b() ? EnumC3697h.RESOURCE_CACHE : m14671j(EnumC3697h.RESOURCE_CACHE);
            }
            throw new IllegalArgumentException("Unrecognized stage: " + enumC3697h);
        }
    }

    /* renamed from: k */
    private C3615j m14670k(EnumC3568a enumC3568a) {
        C3615j c3615j = this.f14431o;
        if (Build.VERSION.SDK_INT < 26) {
            return c3615j;
        }
        boolean z = enumC3568a == EnumC3568a.RESOURCE_DISK_CACHE || this.f14417a.m14680w();
        C3612i<Boolean> c3612i = C3869n.f14760e;
        Boolean bool = (Boolean) c3615j.m14837b(c3612i);
        if (bool != null && (!bool.booleanValue() || z)) {
            return c3615j;
        }
        C3615j c3615j2 = new C3615j();
        c3615j2.m14836c(this.f14431o);
        c3615j2.m14835d(c3612i, Boolean.valueOf(z));
        return c3615j2;
    }

    /* renamed from: l */
    private int m14669l() {
        return this.f14426j.ordinal();
    }

    /* renamed from: n */
    private void m14667n(String str, long j) {
        m14666o(str, j, null);
    }

    /* renamed from: o */
    private void m14666o(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(C4024f.m13889a(j));
        sb.append(", load key: ");
        sb.append(this.f14427k);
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
    private void m14665p(AbstractC3731v<R> abstractC3731v, EnumC3568a enumC3568a, boolean z) {
        m14678A();
        this.f14432p.mo14620c(abstractC3731v, enumC3568a, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    private void m14664q(AbstractC3731v<R> abstractC3731v, EnumC3568a enumC3568a, boolean z) {
        if (abstractC3731v instanceof AbstractC3726r) {
            ((AbstractC3726r) abstractC3731v).mo14281a();
        }
        C3729u c3729u = 0;
        if (this.f14422f.m14652c()) {
            abstractC3731v = C3729u.m14570d(abstractC3731v);
            c3729u = abstractC3731v;
        }
        m14665p(abstractC3731v, enumC3568a, z);
        this.f14434r = EnumC3697h.ENCODE;
        try {
            if (this.f14422f.m14652c()) {
                this.f14422f.m14653b(this.f14420d, this.f14431o);
            }
            m14662s();
        } finally {
            if (c3729u != 0) {
                c3729u.m14568f();
            }
        }
    }

    /* renamed from: r */
    private void m14663r() {
        m14678A();
        this.f14432p.mo14621a(new C3724q("Failed to load resource", new ArrayList(this.f14418b)));
        m14661t();
    }

    /* renamed from: s */
    private void m14662s() {
        if (this.f14423g.m14649b()) {
            m14658w();
        }
    }

    /* renamed from: t */
    private void m14661t() {
        if (this.f14423g.m14648c()) {
            m14658w();
        }
    }

    /* renamed from: w */
    private void m14658w() {
        this.f14423g.m14646e();
        this.f14422f.m14654a();
        this.f14417a.m14702a();
        this.f14414D = false;
        this.f14424h = null;
        this.f14425i = null;
        this.f14431o = null;
        this.f14426j = null;
        this.f14427k = null;
        this.f14432p = null;
        this.f14434r = null;
        this.f14413C = null;
        this.f14439w = null;
        this.f14440x = null;
        this.f14442z = null;
        this.f14411A = null;
        this.f14412B = null;
        this.f14436t = 0L;
        this.f14415G = false;
        this.f14438v = null;
        this.f14418b.clear();
        this.f14421e.mo13839a(this);
    }

    /* renamed from: x */
    private void m14657x() {
        this.f14439w = Thread.currentThread();
        this.f14436t = C4024f.m13888b();
        boolean z = false;
        while (!this.f14415G && this.f14413C != null && !(z = this.f14413C.mo14562b())) {
            this.f14434r = m14671j(this.f14434r);
            this.f14413C = m14672i();
            if (this.f14434r == EnumC3697h.SOURCE) {
                mo14561c();
                return;
            }
        }
        if ((this.f14434r == EnumC3697h.FINISHED || this.f14415G) && !z) {
            m14663r();
        }
    }

    /* renamed from: y */
    private <Data, ResourceType> AbstractC3731v<R> m14656y(Data data, EnumC3568a enumC3568a, C3728t<Data, ResourceType, R> c3728t) {
        C3615j m14670k = m14670k(enumC3568a);
        AbstractC3578e<Data> m14941l = this.f14424h.m15064i().m14941l(data);
        try {
            return c3728t.m14573a(m14941l, m14670k, this.f14428l, this.f14429m, new C3692c(enumC3568a));
        } finally {
            m14941l.mo14332b();
        }
    }

    /* renamed from: z */
    private void m14655z() {
        int i = C3690a.f14443a[this.f14435s.ordinal()];
        if (i == 1) {
            this.f14434r = m14671j(EnumC3697h.INITIALIZE);
            this.f14413C = m14672i();
        } else if (i != 2) {
            if (i == 3) {
                m14673h();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f14435s);
        }
        m14657x();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: B */
    public boolean m14677B() {
        EnumC3697h m14671j = m14671j(EnumC3697h.INITIALIZE);
        return m14671j == EnumC3697h.RESOURCE_CACHE || m14671j == EnumC3697h.DATA_CACHE;
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3686f.AbstractC3687a
    /* renamed from: a */
    public void mo14563a(AbstractC3610g abstractC3610g, Exception exc, AbstractC3576d<?> abstractC3576d, EnumC3568a enumC3568a) {
        abstractC3576d.mo8355b();
        C3724q c3724q = new C3724q("Fetching data failed", exc);
        c3724q.m14580j(abstractC3610g, enumC3568a, abstractC3576d.mo8356a());
        this.f14418b.add(c3724q);
        if (Thread.currentThread() == this.f14439w) {
            m14657x();
            return;
        }
        this.f14435s = EnumC3696g.SWITCH_TO_SOURCE_SERVICE;
        this.f14432p.mo14619d(this);
    }

    @Override // com.bumptech.glide.p300t.p301l.C4032a.AbstractC4038f
    /* renamed from: b */
    public AbstractC4041c mo13837b() {
        return this.f14419c;
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3686f.AbstractC3687a
    /* renamed from: c */
    public void mo14561c() {
        this.f14435s = EnumC3696g.SWITCH_TO_SOURCE_SERVICE;
        this.f14432p.mo14619d(this);
    }

    public void cancel() {
        this.f14415G = true;
        AbstractC3686f abstractC3686f = this.f14413C;
        if (abstractC3686f != null) {
            abstractC3686f.cancel();
        }
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3686f.AbstractC3687a
    /* renamed from: d */
    public void mo14560d(AbstractC3610g abstractC3610g, Object obj, AbstractC3576d<?> abstractC3576d, EnumC3568a enumC3568a, AbstractC3610g abstractC3610g2) {
        this.f14440x = abstractC3610g;
        this.f14442z = obj;
        this.f14412B = abstractC3576d;
        this.f14411A = enumC3568a;
        this.f14441y = abstractC3610g2;
        boolean z = false;
        if (abstractC3610g != this.f14417a.m14700c().get(0)) {
            z = true;
        }
        this.f14416H = z;
        if (Thread.currentThread() != this.f14439w) {
            this.f14435s = EnumC3696g.DECODE_DATA;
            this.f14432p.mo14619d(this);
            return;
        }
        C4040b.m13835a("DecodeJob.decodeFromRetrievedData");
        try {
            m14673h();
        } finally {
            C4040b.m13832d();
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: e */
    public int compareTo(RunnableC3689h<?> runnableC3689h) {
        int m14669l = m14669l() - runnableC3689h.m14669l();
        return m14669l == 0 ? this.f14433q - runnableC3689h.f14433q : m14669l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public RunnableC3689h<R> m14668m(C3517e c3517e, Object obj, C3720n c3720n, AbstractC3610g abstractC3610g, int i, int i2, Class<?> cls, Class<R> cls2, EnumC3521h enumC3521h, AbstractC3700j abstractC3700j, Map<Class<?>, AbstractC3619n<?>> map, boolean z, boolean z2, boolean z3, C3615j c3615j, AbstractC3691b<R> abstractC3691b, int i3) {
        this.f14417a.m14682u(c3517e, obj, abstractC3610g, i, i2, abstractC3700j, cls, cls2, enumC3521h, c3615j, map, z, z2, this.f14420d);
        this.f14424h = c3517e;
        this.f14425i = abstractC3610g;
        this.f14426j = enumC3521h;
        this.f14427k = c3720n;
        this.f14428l = i;
        this.f14429m = i2;
        this.f14430n = abstractC3700j;
        this.f14437u = z3;
        this.f14431o = c3615j;
        this.f14432p = abstractC3691b;
        this.f14433q = i3;
        this.f14435s = EnumC3696g.INITIALIZE;
        this.f14438v = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        C4040b.m13834b("DecodeJob#run(model=%s)", this.f14438v);
        AbstractC3576d<?> abstractC3576d = this.f14412B;
        try {
            try {
                if (this.f14415G) {
                    m14663r();
                    if (abstractC3576d != null) {
                        abstractC3576d.mo8355b();
                    }
                    C4040b.m13832d();
                    return;
                }
                m14655z();
                if (abstractC3576d != null) {
                    abstractC3576d.mo8355b();
                }
                C4040b.m13832d();
            } catch (C3650b e) {
                throw e;
            }
        }
    }

    /* renamed from: u */
    <Z> AbstractC3731v<Z> m14660u(EnumC3568a enumC3568a, AbstractC3731v<Z> abstractC3731v) {
        AbstractC3731v<Z> abstractC3731v2;
        AbstractC3619n<Z> abstractC3619n;
        EnumC3570c enumC3570c;
        AbstractC3610g c3684d;
        Class<?> cls = abstractC3731v.get().getClass();
        AbstractC3618m<Z> abstractC3618m = null;
        if (enumC3568a != EnumC3568a.RESOURCE_DISK_CACHE) {
            AbstractC3619n<Z> m14685r = this.f14417a.m14685r(cls);
            abstractC3619n = m14685r;
            abstractC3731v2 = m14685r.mo2372a(this.f14424h, abstractC3731v, this.f14428l, this.f14429m);
        } else {
            abstractC3731v2 = abstractC3731v;
            abstractC3619n = null;
        }
        if (!abstractC3731v.equals(abstractC3731v2)) {
            abstractC3731v.recycle();
        }
        if (this.f14417a.m14681v(abstractC3731v2)) {
            abstractC3618m = this.f14417a.m14689n(abstractC3731v2);
            enumC3570c = abstractC3618m.mo14283b(this.f14431o);
        } else {
            enumC3570c = EnumC3570c.NONE;
        }
        AbstractC3618m abstractC3618m2 = abstractC3618m;
        if (this.f14430n.mo14638d(!this.f14417a.m14679x(this.f14440x), enumC3568a, enumC3570c)) {
            if (abstractC3618m2 == null) {
                throw new C3557j.C3561d(abstractC3731v2.get().getClass());
            }
            int i = C3690a.f14445c[enumC3570c.ordinal()];
            if (i == 1) {
                c3684d = new C3684d(this.f14440x, this.f14425i);
            } else if (i != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + enumC3570c);
            } else {
                c3684d = new C3733x(this.f14417a.m14701b(), this.f14440x, this.f14425i, this.f14428l, this.f14429m, abstractC3619n, cls, this.f14431o);
            }
            C3729u m14570d = C3729u.m14570d(abstractC3731v2);
            this.f14422f.m14651d(c3684d, abstractC3618m2, m14570d);
            return m14570d;
        }
        return abstractC3731v2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: v */
    public void m14659v(boolean z) {
        if (this.f14423g.m14647d(z)) {
            m14658w();
        }
    }
}
