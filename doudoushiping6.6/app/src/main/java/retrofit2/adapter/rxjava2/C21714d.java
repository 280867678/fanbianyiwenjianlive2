package retrofit2.adapter.rxjava2;

import javax.annotation.Nullable;
import retrofit2.C21806r;

/* renamed from: retrofit2.adapter.rxjava2.d */
/* loaded from: classes3.dex */
public final class C21714d<T> {
    @Nullable

    /* renamed from: a */
    private final C21806r<T> f67412a;
    @Nullable

    /* renamed from: b */
    private final Throwable f67413b;

    /* renamed from: a */
    public static <T> C21714d<T> m413a(Throwable th) {
        if (th != null) {
            return new C21714d<>(null, th);
        }
        throw new NullPointerException("error == null");
    }

    /* renamed from: a */
    public static <T> C21714d<T> m412a(C21806r<T> rVar) {
        if (rVar != null) {
            return new C21714d<>(rVar, null);
        }
        throw new NullPointerException("response == null");
    }

    private C21714d(@Nullable C21806r<T> rVar, @Nullable Throwable th) {
        this.f67412a = rVar;
        this.f67413b = th;
    }

    @Nullable
    /* renamed from: a */
    public C21806r<T> m414a() {
        return this.f67412a;
    }

    @Nullable
    /* renamed from: b */
    public Throwable m411b() {
        return this.f67413b;
    }

    /* renamed from: c */
    public boolean m410c() {
        return this.f67413b != null;
    }
}
