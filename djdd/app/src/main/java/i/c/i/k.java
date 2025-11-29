package i.c.i;

import i.c.c;
import i.c.f;
import i.c.h.b;
import i.c.h.d;
import i.c.h.e;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;

/* compiled from: SubstituteLogger.java */
/* loaded from: classes.dex */
public class k implements c {

    /* renamed from: a  reason: collision with root package name */
    private final String f12758a;

    /* renamed from: b  reason: collision with root package name */
    private volatile c f12759b;

    /* renamed from: c  reason: collision with root package name */
    private Boolean f12760c;

    /* renamed from: d  reason: collision with root package name */
    private Method f12761d;

    /* renamed from: e  reason: collision with root package name */
    private b f12762e;

    /* renamed from: f  reason: collision with root package name */
    private Queue<e> f12763f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f12764g;

    public k(String str, Queue<e> queue, boolean z) {
        this.f12758a = str;
        this.f12763f = queue;
        this.f12764g = z;
    }

    private c j() {
        if (this.f12762e == null) {
            this.f12762e = new b(this, this.f12763f);
        }
        return this.f12762e;
    }

    @Override // i.c.c
    public void a(f fVar, String str) {
        f().a(fVar, str);
    }

    @Override // i.c.c
    public void b(String str, Object obj, Object obj2) {
        f().b(str, obj, obj2);
    }

    @Override // i.c.c
    public void c(String str, Object obj) {
        f().c(str, obj);
    }

    @Override // i.c.c
    public void d(String str, Object... objArr) {
        f().d(str, objArr);
    }

    @Override // i.c.c
    public boolean e() {
        return f().e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && k.class == obj.getClass() && this.f12758a.equals(((k) obj).f12758a);
    }

    @Override // i.c.c
    public boolean f(f fVar) {
        return f().f(fVar);
    }

    @Override // i.c.c
    public boolean g(f fVar) {
        return f().g(fVar);
    }

    @Override // i.c.c
    public String getName() {
        return this.f12758a;
    }

    @Override // i.c.c
    public boolean h(f fVar) {
        return f().h(fVar);
    }

    public int hashCode() {
        return this.f12758a.hashCode();
    }

    public boolean i() {
        return this.f12759b == null;
    }

    @Override // i.c.c
    public void a(f fVar, String str, Object obj) {
        f().a(fVar, str, obj);
    }

    @Override // i.c.c
    public void b(f fVar, String str, Object... objArr) {
        f().b(fVar, str, objArr);
    }

    @Override // i.c.c
    public void c(f fVar, String str, Object obj, Object obj2) {
        f().c(fVar, str, obj, obj2);
    }

    @Override // i.c.c
    public void d(String str, Throwable th) {
        f().d(str, th);
    }

    @Override // i.c.c
    public void e(String str) {
        f().e(str);
    }

    c f() {
        if (this.f12759b != null) {
            return this.f12759b;
        }
        if (this.f12764g) {
            return g.NOP_LOGGER;
        }
        return j();
    }

    public boolean g() {
        Boolean bool = this.f12760c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f12761d = this.f12759b.getClass().getMethod("log", d.class);
            this.f12760c = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f12760c = Boolean.FALSE;
        }
        return this.f12760c.booleanValue();
    }

    public boolean h() {
        return this.f12759b instanceof g;
    }

    @Override // i.c.c
    public void a(String str, Object obj, Object obj2) {
        f().a(str, obj, obj2);
    }

    @Override // i.c.c
    public boolean b() {
        return f().b();
    }

    @Override // i.c.c
    public void c(f fVar, String str, Throwable th) {
        f().c(fVar, str, th);
    }

    @Override // i.c.c
    public boolean d(f fVar) {
        return f().d(fVar);
    }

    @Override // i.c.c
    public void e(String str, Throwable th) {
        f().e(str, th);
    }

    @Override // i.c.c
    public void a(String str, Object obj) {
        f().a(str, obj);
    }

    @Override // i.c.c
    public void b(String str) {
        f().b(str);
    }

    @Override // i.c.c
    public void c(String str, Object... objArr) {
        f().c(str, objArr);
    }

    @Override // i.c.c
    public void d(String str, Object obj) {
        f().d(str, obj);
    }

    @Override // i.c.c
    public void e(f fVar, String str, Object... objArr) {
        f().e(fVar, str, objArr);
    }

    @Override // i.c.c
    public void a(f fVar, String str, Object... objArr) {
        f().a(fVar, str, objArr);
    }

    @Override // i.c.c
    public void b(f fVar, String str) {
        f().b(fVar, str);
    }

    @Override // i.c.c
    public void c(f fVar, String str, Object obj) {
        f().c(fVar, str, obj);
    }

    @Override // i.c.c
    public void d(f fVar, String str, Object obj, Object obj2) {
        f().d(fVar, str, obj, obj2);
    }

    @Override // i.c.c
    public void e(String str, Object obj, Object obj2) {
        f().e(str, obj, obj2);
    }

    @Override // i.c.c
    public boolean a() {
        return f().a();
    }

    @Override // i.c.c
    public void b(String str, Throwable th) {
        f().b(str, th);
    }

    @Override // i.c.c
    public void c(String str) {
        f().c(str);
    }

    @Override // i.c.c
    public void d(f fVar, String str, Throwable th) {
        f().d(fVar, str, th);
    }

    @Override // i.c.c
    public void e(String str, Object... objArr) {
        f().e(str, objArr);
    }

    @Override // i.c.c
    public void a(String str, Object... objArr) {
        f().a(str, objArr);
    }

    @Override // i.c.c
    public void b(f fVar, String str, Object obj) {
        f().b(fVar, str, obj);
    }

    @Override // i.c.c
    public void c(String str, Object obj, Object obj2) {
        f().c(str, obj, obj2);
    }

    @Override // i.c.c
    public boolean d() {
        return f().d();
    }

    @Override // i.c.c
    public void e(f fVar, String str) {
        f().e(fVar, str);
    }

    @Override // i.c.c
    public void a(f fVar, String str, Object obj, Object obj2) {
        f().a(fVar, str, obj, obj2);
    }

    @Override // i.c.c
    public void b(f fVar, String str, Throwable th) {
        f().b(fVar, str, th);
    }

    @Override // i.c.c
    public void c(String str, Throwable th) {
        f().c(str, th);
    }

    @Override // i.c.c
    public void d(String str) {
        f().d(str);
    }

    @Override // i.c.c
    public void e(f fVar, String str, Object obj, Object obj2) {
        f().e(fVar, str, obj, obj2);
    }

    @Override // i.c.c
    public void a(f fVar, String str, Throwable th) {
        f().a(fVar, str, th);
    }

    @Override // i.c.c
    public void b(String str, Object obj) {
        f().b(str, obj);
    }

    @Override // i.c.c
    public void c(f fVar, String str) {
        f().c(fVar, str);
    }

    @Override // i.c.c
    public void d(String str, Object obj, Object obj2) {
        f().d(str, obj, obj2);
    }

    @Override // i.c.c
    public void e(f fVar, String str, Object obj) {
        f().e(fVar, str, obj);
    }

    @Override // i.c.c
    public void a(String str) {
        f().a(str);
    }

    @Override // i.c.c
    public void b(String str, Object... objArr) {
        f().b(str, objArr);
    }

    @Override // i.c.c
    public void c(f fVar, String str, Object... objArr) {
        f().c(fVar, str, objArr);
    }

    @Override // i.c.c
    public void d(f fVar, String str) {
        f().d(fVar, str);
    }

    @Override // i.c.c
    public void e(String str, Object obj) {
        f().e(str, obj);
    }

    @Override // i.c.c
    public void a(String str, Throwable th) {
        f().a(str, th);
    }

    @Override // i.c.c
    public void b(f fVar, String str, Object obj, Object obj2) {
        f().b(fVar, str, obj, obj2);
    }

    @Override // i.c.c
    public boolean c() {
        return f().c();
    }

    @Override // i.c.c
    public void d(f fVar, String str, Object obj) {
        f().d(fVar, str, obj);
    }

    @Override // i.c.c
    public boolean e(f fVar) {
        return f().e(fVar);
    }

    public void a(c cVar) {
        this.f12759b = cVar;
    }

    @Override // i.c.c
    public void d(f fVar, String str, Object... objArr) {
        f().d(fVar, str, objArr);
    }

    @Override // i.c.c
    public void e(f fVar, String str, Throwable th) {
        f().e(fVar, str, th);
    }

    public void a(d dVar) {
        if (g()) {
            try {
                this.f12761d.invoke(this.f12759b, dVar);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }
}
