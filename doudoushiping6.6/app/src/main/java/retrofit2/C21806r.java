package retrofit2;

import javax.annotation.Nullable;
import okhttp3.AbstractC19979ae;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20154u;
import okhttp3.Protocol;

/* renamed from: retrofit2.r */
/* loaded from: classes3.dex */
public final class C21806r<T> {

    /* renamed from: a */
    private final C19977ad f67560a;
    @Nullable

    /* renamed from: b */
    private final T f67561b;
    @Nullable

    /* renamed from: c */
    private final AbstractC19979ae f67562c;

    /* renamed from: a */
    public static <T> C21806r<T> m296a(@Nullable T t) {
        return m295a(t, new C19977ad.C19978a().m8520a(200).m8518a("OK").m8515a(Protocol.HTTP_1_1).m8514a(new C19971ab.C19972a().m8558a("http://localhost/").m8544d()).m8521a());
    }

    /* renamed from: a */
    public static <T> C21806r<T> m298a(int i, @Nullable T t) {
        if (i >= 200 && i < 300) {
            return m295a(t, new C19977ad.C19978a().m8520a(i).m8518a("Response.success()").m8515a(Protocol.HTTP_1_1).m8514a(new C19971ab.C19972a().m8558a("http://localhost/").m8544d()).m8521a());
        }
        throw new IllegalArgumentException("code < 200 or >= 300: " + i);
    }

    /* renamed from: a */
    public static <T> C21806r<T> m294a(@Nullable T t, C20154u uVar) {
        C21811u.m255a(uVar, "headers == null");
        return m295a(t, new C19977ad.C19978a().m8520a(200).m8518a("OK").m8515a(Protocol.HTTP_1_1).m8510a(uVar).m8514a(new C19971ab.C19972a().m8558a("http://localhost/").m8544d()).m8521a());
    }

    /* renamed from: a */
    public static <T> C21806r<T> m295a(@Nullable T t, C19977ad adVar) {
        C21811u.m255a(adVar, "rawResponse == null");
        if (adVar.m8535d()) {
            return new C21806r<>(adVar, t, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    /* renamed from: a */
    public static <T> C21806r<T> m297a(int i, AbstractC19979ae aeVar) {
        if (i >= 400) {
            return m293a(aeVar, new C19977ad.C19978a().m8520a(i).m8518a("Response.error()").m8515a(Protocol.HTTP_1_1).m8514a(new C19971ab.C19972a().m8558a("http://localhost/").m8544d()).m8521a());
        }
        throw new IllegalArgumentException("code < 400: " + i);
    }

    /* renamed from: a */
    public static <T> C21806r<T> m293a(AbstractC19979ae aeVar, C19977ad adVar) {
        C21811u.m255a(aeVar, "body == null");
        C21811u.m255a(adVar, "rawResponse == null");
        if (!adVar.m8535d()) {
            return new C21806r<>(adVar, null, aeVar);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    private C21806r(C19977ad adVar, @Nullable T t, @Nullable AbstractC19979ae aeVar) {
        this.f67560a = adVar;
        this.f67561b = t;
        this.f67562c = aeVar;
    }

    /* renamed from: a */
    public C19977ad m299a() {
        return this.f67560a;
    }

    /* renamed from: b */
    public int m292b() {
        return this.f67560a.m8536c();
    }

    /* renamed from: c */
    public String m291c() {
        return this.f67560a.m8534e();
    }

    /* renamed from: d */
    public C20154u m290d() {
        return this.f67560a.m8532g();
    }

    /* renamed from: e */
    public boolean m289e() {
        return this.f67560a.m8535d();
    }

    @Nullable
    /* renamed from: f */
    public T m288f() {
        return this.f67561b;
    }

    @Nullable
    /* renamed from: g */
    public AbstractC19979ae m287g() {
        return this.f67562c;
    }

    public String toString() {
        return this.f67560a.toString();
    }
}
