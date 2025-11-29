package com.bumptech.glide.load.p275o;

import android.os.Build;
import android.util.Log;
import com.bumptech.glide.C3426e;
import com.bumptech.glide.C3466j;
import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.AbstractC3527m;
import com.bumptech.glide.load.AbstractC3528n;
import com.bumptech.glide.load.C3521i;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.EnumC3479c;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.load.data.AbstractC3487e;
import com.bumptech.glide.load.p275o.AbstractC3595f;
import com.bumptech.glide.load.p275o.C3607i;
import com.bumptech.glide.load.p275o.p277b0.AbstractC3560a;
import com.bumptech.glide.load.p281q.p282d.C3778n;
import com.bumptech.glide.p296t.C3933f;
import com.bumptech.glide.p296t.p297l.AbstractC3950c;
import com.bumptech.glide.p296t.p297l.C3941a;
import com.bumptech.glide.p296t.p297l.C3949b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p006b.p028g.p037k.AbstractC1060e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.h */
/* loaded from: classes.dex */
public class RunnableC3598h<R> implements AbstractC3595f.AbstractC3596a, Runnable, Comparable<RunnableC3598h<?>>, C3941a.AbstractC3947f {

    /* renamed from: A */
    private EnumC3477a f14232A;

    /* renamed from: B */
    private AbstractC3485d<?> f14233B;

    /* renamed from: C */
    private volatile AbstractC3595f f14234C;

    /* renamed from: D */
    private volatile boolean f14235D;

    /* renamed from: G */
    private volatile boolean f14236G;

    /* renamed from: H */
    private boolean f14237H;

    /* renamed from: d */
    private final AbstractC3603e f14241d;

    /* renamed from: e */
    private final AbstractC1060e<RunnableC3598h<?>> f14242e;

    /* renamed from: h */
    private C3426e f14245h;

    /* renamed from: i */
    private AbstractC3519g f14246i;

    /* renamed from: j */
    private EnumC3430h f14247j;

    /* renamed from: k */
    private C3629n f14248k;

    /* renamed from: l */
    private int f14249l;

    /* renamed from: m */
    private int f14250m;

    /* renamed from: n */
    private AbstractC3609j f14251n;

    /* renamed from: o */
    private C3524j f14252o;

    /* renamed from: p */
    private AbstractC3600b<R> f14253p;

    /* renamed from: q */
    private int f14254q;

    /* renamed from: r */
    private EnumC3606h f14255r;

    /* renamed from: s */
    private EnumC3605g f14256s;

    /* renamed from: t */
    private long f14257t;

    /* renamed from: u */
    private boolean f14258u;

    /* renamed from: v */
    private Object f14259v;

    /* renamed from: w */
    private Thread f14260w;

    /* renamed from: x */
    private AbstractC3519g f14261x;

    /* renamed from: y */
    private AbstractC3519g f14262y;

    /* renamed from: z */
    private Object f14263z;

    /* renamed from: a */
    private final C3597g<R> f14238a = new C3597g<>();

    /* renamed from: b */
    private final List<Throwable> f14239b = new ArrayList();

    /* renamed from: c */
    private final AbstractC3950c f14240c = AbstractC3950c.m17482a();

    /* renamed from: f */
    private final C3602d<?> f14243f = new C3602d<>();

    /* renamed from: g */
    private final C3604f f14244g = new C3604f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.h$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3599a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14264a;

        /* renamed from: b */
        static final /* synthetic */ int[] f14265b;

        /* renamed from: c */
        static final /* synthetic */ int[] f14266c;

        static {
            int[] iArr = new int[EnumC3479c.values().length];
            f14266c = iArr;
            try {
                iArr[EnumC3479c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14266c[EnumC3479c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC3606h.values().length];
            f14265b = iArr2;
            try {
                iArr2[EnumC3606h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14265b[EnumC3606h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14265b[EnumC3606h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14265b[EnumC3606h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14265b[EnumC3606h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[EnumC3605g.values().length];
            f14264a = iArr3;
            try {
                iArr3[EnumC3605g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14264a[EnumC3605g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14264a[EnumC3605g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.h$b */
    /* loaded from: classes.dex */
    public interface AbstractC3600b<R> {
        /* renamed from: a */
        void mo13166a(C3633q c3633q);

        /* renamed from: c */
        void mo13167c(AbstractC3640v<R> abstractC3640v, EnumC3477a enumC3477a, boolean z);

        /* renamed from: d */
        void mo13168d(RunnableC3598h<?> runnableC3598h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.h$c */
    /* loaded from: classes.dex */
    public final class C3601c<Z> implements C3607i.AbstractC3608a<Z> {

        /* renamed from: a */
        private final EnumC3477a f14267a;

        C3601c(EnumC3477a enumC3477a) {
            this.f14267a = enumC3477a;
        }

        @Override // com.bumptech.glide.load.p275o.C3607i.AbstractC3608a
        /* renamed from: a */
        public AbstractC3640v<Z> mo13169a(AbstractC3640v<Z> abstractC3640v) {
            return RunnableC3598h.this.mo13164u(this.f14267a, abstractC3640v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.h$d */
    /* loaded from: classes.dex */
    public static class C3602d<Z> {

        /* renamed from: a */
        private AbstractC3519g f14269a;

        /* renamed from: b */
        private AbstractC3527m<Z> f14270b;

        /* renamed from: c */
        private C3638u<Z> f14271c;

        C3602d() {
        }

        /* renamed from: a */
        void mo13170a() {
            this.f14269a = null;
            this.f14270b = null;
            this.f14271c = null;
        }

        /* renamed from: b */
        void mo13171b(AbstractC3603e abstractC3603e, C3524j c3524j) {
            C3949b.m17478a("DecodeJob.encode");
            try {
                abstractC3603e.mo13174a().mo13076a(this.f14269a, new C3594e(this.f14270b, this.f14271c, c3524j));
            } finally {
                this.f14271c.mo13247f();
                C3949b.m17481d();
            }
        }

        /* renamed from: c */
        boolean mo13172c() {
            return this.f14271c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: d */
        <X> void mo13173d(AbstractC3519g abstractC3519g, AbstractC3527m<X> abstractC3527m, C3638u<X> c3638u) {
            this.f14269a = abstractC3519g;
            this.f14270b = abstractC3527m;
            this.f14271c = c3638u;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.h$e */
    /* loaded from: classes.dex */
    public interface AbstractC3603e {
        /* renamed from: a */
        AbstractC3560a mo13174a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.h$f */
    /* loaded from: classes.dex */
    public static class C3604f {

        /* renamed from: a */
        private boolean f14272a;

        /* renamed from: b */
        private boolean f14273b;

        /* renamed from: c */
        private boolean f14274c;

        C3604f() {
        }

        /* renamed from: a */
        private boolean m16297a(boolean z) {
            return (this.f14274c || z || this.f14273b) && this.f14272a;
        }

        /* renamed from: b */
        synchronized boolean mo13175b() {
            this.f14273b = true;
            return m16297a(false);
        }

        /* renamed from: c */
        synchronized boolean mo13176c() {
            this.f14274c = true;
            return m16297a(false);
        }

        /* renamed from: d */
        synchronized boolean mo13177d(boolean z) {
            this.f14272a = true;
            return m16297a(z);
        }

        /* renamed from: e */
        synchronized void mo13178e() {
            this.f14273b = false;
            this.f14272a = false;
            this.f14274c = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.h$g */
    /* loaded from: classes.dex */
    public enum EnumC3605g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.h$h */
    /* loaded from: classes.dex */
    public enum EnumC3606h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3598h(AbstractC3603e abstractC3603e, AbstractC1060e<RunnableC3598h<?>> abstractC1060e) {
        this.f14241d = abstractC3603e;
        this.f14242e = abstractC1060e;
    }

    /* renamed from: A */
    private void m16260A() {
        Throwable th;
        this.f14240c.mo13746c();
        if (!this.f14235D) {
            this.f14235D = true;
            return;
        }
        if (this.f14239b.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.f14239b;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    /* renamed from: f */
    private <Data> AbstractC3640v<R> m16261f(AbstractC3485d<?> abstractC3485d, Data data, EnumC3477a enumC3477a) {
        if (data == null) {
            return null;
        }
        try {
            long m17423b = C3933f.m17423b();
            AbstractC3640v<R> m16262g = m16262g(data, enumC3477a);
            if (Log.isLoggable("DecodeJob", 2)) {
                m16268n("Decoded result " + m16262g, m17423b);
            }
            return m16262g;
        } finally {
            abstractC3485d.mo12954b();
        }
    }

    /* renamed from: g */
    private <Data> AbstractC3640v<R> m16262g(Data data, EnumC3477a enumC3477a) {
        return m16277y(data, enumC3477a, (C3637t<Data, ?, R>) this.f14238a.mo13141h(data.getClass()));
    }

    /* renamed from: h */
    private void m16263h() {
        if (Log.isLoggable("DecodeJob", 2)) {
            long j = this.f14257t;
            m16269o("Retrieved data", j, "data: " + this.f14263z + ", cache key: " + this.f14261x + ", fetcher: " + this.f14233B);
        }
        AbstractC3640v<R> abstractC3640v = null;
        try {
            abstractC3640v = m16261f(this.f14233B, this.f14263z, this.f14232A);
        } catch (C3633q e) {
            e.mo13233i(this.f14262y, this.f14232A);
            this.f14239b.add(e);
        }
        if (abstractC3640v != null) {
            m16271q(abstractC3640v, this.f14232A, this.f14237H);
        } else {
            m16276x();
        }
    }

    /* renamed from: i */
    private AbstractC3595f m16264i() {
        int i = C3599a.f14265b[this.f14255r.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return new C3582c(this.f14238a, this);
            }
            if (i == 3) {
                return new C3645z(this.f14238a, this);
            }
            if (i == 4) {
                return null;
            }
            throw new IllegalStateException("Unrecognized stage: " + this.f14255r);
        }
        return new C3641w(this.f14238a, this);
    }

    /* renamed from: j */
    private EnumC3606h m16265j(EnumC3606h enumC3606h) {
        int i = C3599a.f14265b[enumC3606h.ordinal()];
        if (i == 1) {
            return this.f14251n.mo13181a() ? EnumC3606h.DATA_CACHE : m16265j(EnumC3606h.DATA_CACHE);
        } else if (i == 2) {
            return this.f14258u ? EnumC3606h.FINISHED : EnumC3606h.SOURCE;
        } else if (i == 3 || i == 4) {
            return EnumC3606h.FINISHED;
        } else {
            if (i == 5) {
                return this.f14251n.mo13182b() ? EnumC3606h.RESOURCE_CACHE : m16265j(EnumC3606h.RESOURCE_CACHE);
            }
            throw new IllegalArgumentException("Unrecognized stage: " + enumC3606h);
        }
    }

    /* renamed from: k */
    private C3524j m16266k(EnumC3477a enumC3477a) {
        C3524j c3524j = this.f14252o;
        if (Build.VERSION.SDK_INT < 26) {
            return c3524j;
        }
        boolean z = enumC3477a == EnumC3477a.RESOURCE_DISK_CACHE || this.f14238a.mo13156w();
        C3521i<Boolean> c3521i = C3778n.f14581e;
        Boolean bool = (Boolean) c3524j.mo13002b(c3521i);
        if (bool != null && (!bool.booleanValue() || z)) {
            return c3524j;
        }
        C3524j c3524j2 = new C3524j();
        c3524j2.mo13003c(this.f14252o);
        c3524j2.mo13004d(c3521i, Boolean.valueOf(z));
        return c3524j2;
    }

    /* renamed from: l */
    private int m16267l() {
        return this.f14247j.ordinal();
    }

    /* renamed from: n */
    private void m16268n(String str, long j) {
        m16269o(str, j, null);
    }

    /* renamed from: o */
    private void m16269o(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(C3933f.m17422a(j));
        sb.append(", load key: ");
        sb.append(this.f14248k);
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
    private void m16270p(AbstractC3640v<R> abstractC3640v, EnumC3477a enumC3477a, boolean z) {
        m16260A();
        this.f14253p.mo13167c(abstractC3640v, enumC3477a, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    private void m16271q(AbstractC3640v<R> abstractC3640v, EnumC3477a enumC3477a, boolean z) {
        if (abstractC3640v instanceof AbstractC3635r) {
            ((AbstractC3635r) abstractC3640v).mo6935a();
        }
        C3638u c3638u = 0;
        if (this.f14243f.mo13172c()) {
            abstractC3640v = C3638u.m16403d(abstractC3640v);
            c3638u = abstractC3640v;
        }
        m16270p(abstractC3640v, enumC3477a, z);
        this.f14255r = EnumC3606h.ENCODE;
        try {
            if (this.f14243f.mo13172c()) {
                this.f14243f.mo13171b(this.f14241d, this.f14252o);
            }
            m16273s();
        } finally {
            if (c3638u != 0) {
                c3638u.mo13247f();
            }
        }
    }

    /* renamed from: r */
    private void m16272r() {
        m16260A();
        this.f14253p.mo13166a(new C3633q("Failed to load resource", new ArrayList(this.f14239b)));
        m16274t();
    }

    /* renamed from: s */
    private void m16273s() {
        if (this.f14244g.mo13175b()) {
            m16275w();
        }
    }

    /* renamed from: t */
    private void m16274t() {
        if (this.f14244g.mo13176c()) {
            m16275w();
        }
    }

    /* renamed from: w */
    private void m16275w() {
        this.f14244g.mo13178e();
        this.f14243f.mo13170a();
        this.f14238a.mo13134a();
        this.f14235D = false;
        this.f14245h = null;
        this.f14246i = null;
        this.f14252o = null;
        this.f14247j = null;
        this.f14248k = null;
        this.f14253p = null;
        this.f14255r = null;
        this.f14234C = null;
        this.f14260w = null;
        this.f14261x = null;
        this.f14263z = null;
        this.f14232A = null;
        this.f14233B = null;
        this.f14257t = 0L;
        this.f14236G = false;
        this.f14259v = null;
        this.f14239b.clear();
        this.f14242e.mo5914a(this);
    }

    /* renamed from: x */
    private void m16276x() {
        this.f14260w = Thread.currentThread();
        this.f14257t = C3933f.m17423b();
        boolean z = false;
        while (!this.f14236G && this.f14234C != null && !(z = this.f14234C.mo13106b())) {
            this.f14255r = m16265j(this.f14255r);
            this.f14234C = m16264i();
            if (this.f14255r == EnumC3606h.SOURCE) {
                mo13132c();
                return;
            }
        }
        if ((this.f14255r == EnumC3606h.FINISHED || this.f14236G) && !z) {
            m16272r();
        }
    }

    /* renamed from: y */
    private <Data, ResourceType> AbstractC3640v<R> m16277y(Data data, EnumC3477a enumC3477a, C3637t<Data, ResourceType, R> c3637t) {
        C3524j m16266k = m16266k(enumC3477a);
        AbstractC3487e<Data> mo12880l = this.f14245h.mo12744i().mo12880l(data);
        try {
            return c3637t.mo13245a(mo12880l, m16266k, this.f14249l, this.f14250m, new C3601c(enumC3477a));
        } finally {
            mo12880l.mo12943b();
        }
    }

    /* renamed from: z */
    private void m16278z() {
        int i = C3599a.f14264a[this.f14256s.ordinal()];
        if (i == 1) {
            this.f14255r = m16265j(EnumC3606h.INITIALIZE);
            this.f14234C = m16264i();
        } else if (i != 2) {
            if (i == 3) {
                m16263h();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f14256s);
        }
        m16276x();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: B */
    public boolean mo13158B() {
        EnumC3606h m16265j = m16265j(EnumC3606h.INITIALIZE);
        return m16265j == EnumC3606h.RESOURCE_CACHE || m16265j == EnumC3606h.DATA_CACHE;
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3595f.AbstractC3596a
    /* renamed from: a */
    public void mo13131a(AbstractC3519g abstractC3519g, Exception exc, AbstractC3485d<?> abstractC3485d, EnumC3477a enumC3477a) {
        abstractC3485d.mo12954b();
        C3633q c3633q = new C3633q("Fetching data failed", exc);
        c3633q.mo13234j(abstractC3519g, enumC3477a, abstractC3485d.mo12949a());
        this.f14239b.add(c3633q);
        if (Thread.currentThread() == this.f14260w) {
            m16276x();
            return;
        }
        this.f14256s = EnumC3605g.SWITCH_TO_SOURCE_SERVICE;
        this.f14253p.mo13168d(this);
    }

    @Override // com.bumptech.glide.p296t.p297l.C3941a.AbstractC3947f
    /* renamed from: b */
    public AbstractC3950c mo13105b() {
        return this.f14240c;
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3595f.AbstractC3596a
    /* renamed from: c */
    public void mo13132c() {
        this.f14256s = EnumC3605g.SWITCH_TO_SOURCE_SERVICE;
        this.f14253p.mo13168d(this);
    }

    public void cancel() {
        this.f14236G = true;
        AbstractC3595f abstractC3595f = this.f14234C;
        if (abstractC3595f != null) {
            abstractC3595f.cancel();
        }
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3595f.AbstractC3596a
    /* renamed from: d */
    public void mo13133d(AbstractC3519g abstractC3519g, Object obj, AbstractC3485d<?> abstractC3485d, EnumC3477a enumC3477a, AbstractC3519g abstractC3519g2) {
        this.f14261x = abstractC3519g;
        this.f14263z = obj;
        this.f14233B = abstractC3485d;
        this.f14232A = enumC3477a;
        this.f14262y = abstractC3519g2;
        boolean z = false;
        if (abstractC3519g != this.f14238a.mo13136c().get(0)) {
            z = true;
        }
        this.f14237H = z;
        if (Thread.currentThread() != this.f14260w) {
            this.f14256s = EnumC3605g.DECODE_DATA;
            this.f14253p.mo13168d(this);
            return;
        }
        C3949b.m17478a("DecodeJob.decodeFromRetrievedData");
        try {
            m16263h();
        } finally {
            C3949b.m17481d();
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: e */
    public int compareTo(RunnableC3598h<?> runnableC3598h) {
        int m16267l = m16267l() - runnableC3598h.m16267l();
        return m16267l == 0 ? this.f14254q - runnableC3598h.f14254q : m16267l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public RunnableC3598h<R> mo13162m(C3426e c3426e, Object obj, C3629n c3629n, AbstractC3519g abstractC3519g, int i, int i2, Class<?> cls, Class<R> cls2, EnumC3430h enumC3430h, AbstractC3609j abstractC3609j, Map<Class<?>, AbstractC3528n<?>> map, boolean z, boolean z2, boolean z3, C3524j c3524j, AbstractC3600b<R> abstractC3600b, int i3) {
        this.f14238a.mo13154u(c3426e, obj, abstractC3519g, i, i2, abstractC3609j, cls, cls2, enumC3430h, c3524j, map, z, z2, this.f14241d);
        this.f14245h = c3426e;
        this.f14246i = abstractC3519g;
        this.f14247j = enumC3430h;
        this.f14248k = c3629n;
        this.f14249l = i;
        this.f14250m = i2;
        this.f14251n = abstractC3609j;
        this.f14258u = z3;
        this.f14252o = c3524j;
        this.f14253p = abstractC3600b;
        this.f14254q = i3;
        this.f14256s = EnumC3605g.INITIALIZE;
        this.f14259v = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        C3949b.m17479b("DecodeJob#run(model=%s)", this.f14259v);
        AbstractC3485d<?> abstractC3485d = this.f14233B;
        try {
            try {
                if (this.f14236G) {
                    m16272r();
                    if (abstractC3485d != null) {
                        abstractC3485d.mo12954b();
                    }
                    C3949b.m17481d();
                    return;
                }
                m16278z();
                if (abstractC3485d != null) {
                    abstractC3485d.mo12954b();
                }
                C3949b.m17481d();
            } catch (C3559b e) {
                throw e;
            }
        }
    }

    /* renamed from: u */
    <Z> AbstractC3640v<Z> mo13164u(EnumC3477a enumC3477a, AbstractC3640v<Z> abstractC3640v) {
        AbstractC3640v<Z> abstractC3640v2;
        AbstractC3528n<Z> abstractC3528n;
        EnumC3479c enumC3479c;
        AbstractC3519g c3593d;
        Class<?> cls = abstractC3640v.get().getClass();
        AbstractC3527m<Z> abstractC3527m = null;
        if (enumC3477a != EnumC3477a.RESOURCE_DISK_CACHE) {
            AbstractC3528n<Z> mo13151r = this.f14238a.mo13151r(cls);
            abstractC3528n = mo13151r;
            abstractC3640v2 = mo13151r.mo12995a(this.f14245h, abstractC3640v, this.f14249l, this.f14250m);
        } else {
            abstractC3640v2 = abstractC3640v;
            abstractC3528n = null;
        }
        if (!abstractC3640v.equals(abstractC3640v2)) {
            abstractC3640v.recycle();
        }
        if (this.f14238a.mo13155v(abstractC3640v2)) {
            abstractC3527m = this.f14238a.mo13147n(abstractC3640v2);
            enumC3479c = abstractC3527m.mo12839b(this.f14252o);
        } else {
            enumC3479c = EnumC3479c.NONE;
        }
        AbstractC3527m abstractC3527m2 = abstractC3527m;
        if (this.f14251n.mo13184d(!this.f14238a.mo13157x(this.f14261x), enumC3477a, enumC3479c)) {
            if (abstractC3527m2 == null) {
                throw new C3466j.C3470d(abstractC3640v2.get().getClass());
            }
            int i = C3599a.f14266c[enumC3479c.ordinal()];
            if (i == 1) {
                c3593d = new C3593d(this.f14261x, this.f14246i);
            } else if (i != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + enumC3479c);
            } else {
                c3593d = new C3642x(this.f14238a.mo13135b(), this.f14261x, this.f14246i, this.f14249l, this.f14250m, abstractC3528n, cls, this.f14252o);
            }
            C3638u m16403d = C3638u.m16403d(abstractC3640v2);
            this.f14243f.mo13173d(c3593d, abstractC3527m2, m16403d);
            return m16403d;
        }
        return abstractC3640v2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: v */
    public void mo13165v(boolean z) {
        if (this.f14244g.mo13177d(z)) {
            m16275w();
        }
    }
}
