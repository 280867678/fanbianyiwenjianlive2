package d.b.a.q;

import a.b.a.g0;
import a.b.a.h0;
import java.security.MessageDigest;

/* compiled from: Option.java */
/* loaded from: classes.dex */
public final class j<T> {

    /* renamed from: e  reason: collision with root package name */
    private static final b<Object> f6413e = new a();

    /* renamed from: a  reason: collision with root package name */
    private final T f6414a;

    /* renamed from: b  reason: collision with root package name */
    private final b<T> f6415b;

    /* renamed from: c  reason: collision with root package name */
    private final String f6416c;

    /* renamed from: d  reason: collision with root package name */
    private volatile byte[] f6417d;

    /* compiled from: Option.java */
    /* loaded from: classes.dex */
    class a implements b<Object> {
        a() {
        }

        @Override // d.b.a.q.j.b
        public void a(@g0 byte[] bArr, @g0 Object obj, @g0 MessageDigest messageDigest) {
        }
    }

    /* compiled from: Option.java */
    /* loaded from: classes.dex */
    public interface b<T> {
        void a(@g0 byte[] bArr, @g0 T t, @g0 MessageDigest messageDigest);
    }

    private j(@g0 String str, @h0 T t, @g0 b<T> bVar) {
        this.f6416c = d.b.a.w.j.a(str);
        this.f6414a = t;
        this.f6415b = (b) d.b.a.w.j.a(bVar);
    }

    @g0
    public static <T> j<T> a(@g0 String str) {
        return new j<>(str, null, b());
    }

    @g0
    private static <T> b<T> b() {
        return (b<T>) f6413e;
    }

    @g0
    private byte[] c() {
        if (this.f6417d == null) {
            this.f6417d = this.f6416c.getBytes(h.CHARSET);
        }
        return this.f6417d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f6416c.equals(((j) obj).f6416c);
        }
        return false;
    }

    public int hashCode() {
        return this.f6416c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f6416c + "'}";
    }

    @g0
    public static <T> j<T> a(@g0 String str, @g0 T t) {
        return new j<>(str, t, b());
    }

    @g0
    public static <T> j<T> a(@g0 String str, @g0 b<T> bVar) {
        return new j<>(str, null, bVar);
    }

    @g0
    public static <T> j<T> a(@g0 String str, @h0 T t, @g0 b<T> bVar) {
        return new j<>(str, t, bVar);
    }

    @h0
    public T a() {
        return this.f6414a;
    }

    public void a(@g0 T t, @g0 MessageDigest messageDigest) {
        this.f6415b.a(c(), t, messageDigest);
    }
}
