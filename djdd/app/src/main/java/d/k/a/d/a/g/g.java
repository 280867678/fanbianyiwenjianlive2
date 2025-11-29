package d.k.a.d.a.g;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: NetTrafficManager.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: g  reason: collision with root package name */
    private static final String f9869g = "g";

    /* renamed from: a  reason: collision with root package name */
    private final d.k.a.d.a.g.b f9870a;

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f9871b;

    /* renamed from: c  reason: collision with root package name */
    private final AtomicReference<h> f9872c;

    /* renamed from: d  reason: collision with root package name */
    private AtomicReference<h> f9873d;

    /* renamed from: e  reason: collision with root package name */
    private final ArrayList<c> f9874e;

    /* renamed from: f  reason: collision with root package name */
    private int f9875f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NetTrafficManager.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9876a = new int[h.values().length];

        static {
            try {
                f9876a[h.POOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9876a[h.MODERATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9876a[h.GOOD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9876a[h.EXCELLENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: NetTrafficManager.java */
    /* loaded from: classes.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final g f9877a = new g(null);
    }

    /* compiled from: NetTrafficManager.java */
    /* loaded from: classes.dex */
    public interface c {
        void a(h hVar);
    }

    /* synthetic */ g(a aVar) {
        this();
    }

    public static g b() {
        return b.f9877a;
    }

    private boolean c() {
        if (this.f9870a == null) {
            return false;
        }
        try {
            int i2 = a.f9876a[this.f9872c.get().ordinal()];
            double d2 = 2000.0d;
            double d3 = 550.0d;
            if (i2 == 1) {
                d2 = 0.0d;
                d3 = 150.0d;
            } else if (i2 == 2) {
                d2 = 150.0d;
            } else if (i2 == 3) {
                d2 = 550.0d;
                d3 = 2000.0d;
            } else if (i2 != 4) {
                return true;
            } else {
                d3 = 3.4028234663852886E38d;
            }
            double a2 = this.f9870a.a();
            if (a2 > d3) {
                if (a2 > d3 * 1.25d) {
                    return true;
                }
            } else if (a2 < d2 * 0.8d) {
                return true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    private void d() {
        try {
            int size = this.f9874e.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.f9874e.get(i2).a(this.f9872c.get());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public synchronized void a(long j2, long j3) {
        h a2;
        double d2 = j2;
        Double.isNaN(d2);
        double d3 = j3;
        Double.isNaN(d3);
        double d4 = ((d2 * 1.0d) / d3) * 8.0d;
        if (j3 != 0 && d4 >= 3.0d) {
            try {
                this.f9870a.a(d4);
                a2 = a();
            } catch (Throwable unused) {
            }
            if (this.f9871b) {
                this.f9875f++;
                if (a2 != this.f9873d.get()) {
                    this.f9871b = false;
                    this.f9875f = 1;
                }
                if (this.f9875f >= 5.0d && c()) {
                    this.f9871b = false;
                    this.f9875f = 1;
                    this.f9872c.set(this.f9873d.get());
                    d();
                }
                return;
            }
            if (this.f9872c.get() != a2) {
                this.f9871b = true;
                this.f9873d = new AtomicReference<>(a2);
            }
        }
    }

    private g() {
        this.f9870a = new d.k.a.d.a.g.b(0.05d);
        this.f9871b = false;
        this.f9872c = new AtomicReference<>(h.UNKNOWN);
        this.f9874e = new ArrayList<>();
    }

    public synchronized h a() {
        if (this.f9870a == null) {
            return h.UNKNOWN;
        }
        return a(this.f9870a.a());
    }

    private h a(double d2) {
        if (d2 < 0.0d) {
            return h.UNKNOWN;
        }
        if (d2 < 150.0d) {
            return h.POOR;
        }
        if (d2 < 550.0d) {
            return h.MODERATE;
        }
        if (d2 < 2000.0d) {
            return h.GOOD;
        }
        return h.EXCELLENT;
    }
}
