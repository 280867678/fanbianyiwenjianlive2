package i.c.h;

import i.c.c;
import i.c.f;
import i.c.i.k;
import java.util.Queue;

/* compiled from: EventRecodingLogger.java */
/* loaded from: classes.dex */
public class b implements c {

    /* renamed from: a  reason: collision with root package name */
    String f12723a;

    /* renamed from: b  reason: collision with root package name */
    k f12724b;

    /* renamed from: c  reason: collision with root package name */
    Queue<e> f12725c;

    public b(k kVar, Queue<e> queue) {
        this.f12724b = kVar;
        this.f12723a = kVar.getName();
        this.f12725c = queue;
    }

    private void a(c cVar, String str, Object[] objArr, Throwable th) {
        a(cVar, null, str, objArr, th);
    }

    @Override // i.c.c
    public boolean a() {
        return true;
    }

    @Override // i.c.c
    public void b(String str, Object obj, Object obj2) {
        a(c.TRACE, str, new Object[]{obj, obj2}, (Throwable) null);
    }

    @Override // i.c.c
    public boolean b() {
        return true;
    }

    @Override // i.c.c
    public void c(String str, Object obj) {
        a(c.TRACE, str, new Object[]{obj}, (Throwable) null);
    }

    @Override // i.c.c
    public boolean c() {
        return true;
    }

    @Override // i.c.c
    public void d(String str, Object... objArr) {
        a(c.TRACE, str, objArr, (Throwable) null);
    }

    @Override // i.c.c
    public boolean d() {
        return true;
    }

    @Override // i.c.c
    public boolean d(f fVar) {
        return true;
    }

    @Override // i.c.c
    public void e(String str) {
        a(c.TRACE, str, (Object[]) null, (Throwable) null);
    }

    @Override // i.c.c
    public boolean e() {
        return true;
    }

    @Override // i.c.c
    public boolean e(f fVar) {
        return true;
    }

    @Override // i.c.c
    public boolean f(f fVar) {
        return true;
    }

    @Override // i.c.c
    public boolean g(f fVar) {
        return true;
    }

    @Override // i.c.c
    public String getName() {
        return this.f12723a;
    }

    @Override // i.c.c
    public boolean h(f fVar) {
        return true;
    }

    private void a(c cVar, f fVar, String str, Object[] objArr, Throwable th) {
        e eVar = new e();
        eVar.a(System.currentTimeMillis());
        eVar.a(cVar);
        eVar.a(this.f12724b);
        eVar.a(this.f12723a);
        eVar.b(str);
        eVar.a(objArr);
        eVar.a(th);
        eVar.c(Thread.currentThread().getName());
        this.f12725c.add(eVar);
    }

    @Override // i.c.c
    public void b(f fVar, String str, Object... objArr) {
        a(c.TRACE, fVar, str, objArr, null);
    }

    @Override // i.c.c
    public void c(f fVar, String str, Object obj, Object obj2) {
        a(c.TRACE, fVar, str, new Object[]{obj, obj2}, null);
    }

    @Override // i.c.c
    public void d(String str, Throwable th) {
        a(c.TRACE, str, (Object[]) null, th);
    }

    @Override // i.c.c
    public void e(String str, Throwable th) {
        a(c.DEBUG, str, (Object[]) null, th);
    }

    @Override // i.c.c
    public void b(String str) {
        a(c.TRACE, str, (Object[]) null, (Throwable) null);
    }

    @Override // i.c.c
    public void c(f fVar, String str, Throwable th) {
        a(c.TRACE, fVar, str, null, th);
    }

    @Override // i.c.c
    public void d(String str, Object obj) {
        a(c.DEBUG, str, new Object[]{obj}, (Throwable) null);
    }

    @Override // i.c.c
    public void e(f fVar, String str, Object... objArr) {
        a(c.DEBUG, fVar, str, objArr, null);
    }

    @Override // i.c.c
    public void b(f fVar, String str) {
        a(c.DEBUG, fVar, str, null, null);
    }

    @Override // i.c.c
    public void c(String str, Object... objArr) {
        a(c.DEBUG, str, objArr, (Throwable) null);
    }

    @Override // i.c.c
    public void d(f fVar, String str, Object obj, Object obj2) {
        a(c.DEBUG, fVar, str, new Object[]{obj, obj2}, null);
    }

    @Override // i.c.c
    public void e(String str, Object obj, Object obj2) {
        a(c.INFO, str, new Object[]{obj, obj2}, (Throwable) null);
    }

    @Override // i.c.c
    public void b(String str, Throwable th) {
        a(c.INFO, str, (Object[]) null, th);
    }

    @Override // i.c.c
    public void c(f fVar, String str, Object obj) {
        a(c.DEBUG, fVar, str, new Object[]{obj}, null);
    }

    @Override // i.c.c
    public void d(f fVar, String str, Throwable th) {
        a(c.DEBUG, fVar, str, null, th);
    }

    @Override // i.c.c
    public void e(String str, Object... objArr) {
        a(c.INFO, str, objArr, (Throwable) null);
    }

    @Override // i.c.c
    public void b(f fVar, String str, Object obj) {
        a(c.INFO, fVar, str, new Object[]{obj}, null);
    }

    @Override // i.c.c
    public void c(String str) {
        a(c.INFO, str, (Object[]) null, (Throwable) null);
    }

    @Override // i.c.c
    public void d(String str) {
        a(c.WARN, str, (Object[]) null, (Throwable) null);
    }

    @Override // i.c.c
    public void e(f fVar, String str) {
        a(c.INFO, fVar, str, null, null);
    }

    @Override // i.c.c
    public void b(f fVar, String str, Throwable th) {
        a(c.INFO, fVar, str, null, th);
    }

    @Override // i.c.c
    public void c(String str, Object obj, Object obj2) {
        a(c.WARN, str, new Object[]{obj, obj2}, (Throwable) null);
    }

    @Override // i.c.c
    public void d(String str, Object obj, Object obj2) {
        a(c.ERROR, str, new Object[]{obj, obj2}, (Throwable) null);
    }

    @Override // i.c.c
    public void e(f fVar, String str, Object obj, Object obj2) {
        a(c.INFO, fVar, str, new Object[]{obj, obj2}, null);
    }

    @Override // i.c.c
    public void b(String str, Object obj) {
        a(c.WARN, str, new Object[]{obj}, (Throwable) null);
    }

    @Override // i.c.c
    public void c(String str, Throwable th) {
        a(c.WARN, str, (Object[]) null, th);
    }

    @Override // i.c.c
    public void d(f fVar, String str) {
        a(c.ERROR, fVar, str, null, null);
    }

    @Override // i.c.c
    public void e(f fVar, String str, Object obj) {
        a(c.WARN, str, new Object[]{obj}, (Throwable) null);
    }

    @Override // i.c.c
    public void b(String str, Object... objArr) {
        a(c.ERROR, str, objArr, (Throwable) null);
    }

    @Override // i.c.c
    public void c(f fVar, String str) {
        a(c.WARN, str, (Object[]) null, (Throwable) null);
    }

    @Override // i.c.c
    public void d(f fVar, String str, Object obj) {
        a(c.ERROR, fVar, str, new Object[]{obj}, null);
    }

    @Override // i.c.c
    public void e(String str, Object obj) {
        a(c.ERROR, str, new Object[]{obj}, (Throwable) null);
    }

    @Override // i.c.c
    public void b(f fVar, String str, Object obj, Object obj2) {
        a(c.ERROR, fVar, str, new Object[]{obj, obj2}, null);
    }

    @Override // i.c.c
    public void c(f fVar, String str, Object... objArr) {
        a(c.WARN, fVar, str, objArr, null);
    }

    @Override // i.c.c
    public void d(f fVar, String str, Object... objArr) {
        a(c.ERROR, fVar, str, objArr, null);
    }

    @Override // i.c.c
    public void e(f fVar, String str, Throwable th) {
        a(c.ERROR, fVar, str, null, th);
    }

    @Override // i.c.c
    public void a(f fVar, String str) {
        a(c.TRACE, fVar, str, null, null);
    }

    @Override // i.c.c
    public void a(f fVar, String str, Object obj) {
        a(c.TRACE, fVar, str, new Object[]{obj}, null);
    }

    @Override // i.c.c
    public void a(String str, Object obj, Object obj2) {
        a(c.DEBUG, str, new Object[]{obj, obj2}, (Throwable) null);
    }

    @Override // i.c.c
    public void a(String str, Object obj) {
        a(c.INFO, str, new Object[]{obj}, (Throwable) null);
    }

    @Override // i.c.c
    public void a(f fVar, String str, Object... objArr) {
        a(c.INFO, fVar, str, objArr, null);
    }

    @Override // i.c.c
    public void a(String str, Object... objArr) {
        a(c.WARN, str, objArr, (Throwable) null);
    }

    @Override // i.c.c
    public void a(f fVar, String str, Object obj, Object obj2) {
        a(c.WARN, fVar, str, new Object[]{obj, obj2}, null);
    }

    @Override // i.c.c
    public void a(f fVar, String str, Throwable th) {
        a(c.WARN, fVar, str, null, th);
    }

    @Override // i.c.c
    public void a(String str) {
        a(c.ERROR, str, (Object[]) null, (Throwable) null);
    }

    @Override // i.c.c
    public void a(String str, Throwable th) {
        a(c.ERROR, str, (Object[]) null, th);
    }
}
