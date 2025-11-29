package i.c.j;

import android.util.Log;
import i.c.i.d;
import i.c.i.e;
import i.c.i.f;

/* compiled from: AndroidLoggerAdapter.java */
/* loaded from: classes.dex */
class a extends e {

    /* renamed from: d  reason: collision with root package name */
    private static final long f12770d = -1227274521521287937L;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str) {
        this.f12757a = str;
    }

    @Override // i.c.c
    public void a(String str, Object obj, Object obj2) {
        a(3, str, obj, obj2);
    }

    @Override // i.c.c
    public void b(String str, Object obj, Object obj2) {
        a(2, str, obj, obj2);
    }

    @Override // i.c.c
    public void c(String str, Object obj) {
        a(2, str, obj);
    }

    @Override // i.c.c
    public void d(String str, Object... objArr) {
        a(2, str, objArr);
    }

    @Override // i.c.c
    public boolean e() {
        return a(2);
    }

    @Override // i.c.c
    public void a(String str, Object obj) {
        a(4, str, obj);
    }

    @Override // i.c.c
    public boolean b() {
        return a(3);
    }

    @Override // i.c.c
    public void c(String str, Object... objArr) {
        a(3, str, objArr);
    }

    @Override // i.c.c
    public void d(String str, Throwable th) {
        a(2, str, th);
    }

    @Override // i.c.c
    public void e(String str) {
        a(2, str, (Throwable) null);
    }

    @Override // i.c.c
    public boolean a() {
        return a(5);
    }

    @Override // i.c.c
    public void b(String str) {
        a(3, str, (Throwable) null);
    }

    @Override // i.c.c
    public void c(String str) {
        a(4, str, (Throwable) null);
    }

    @Override // i.c.c
    public void d(String str, Object obj) {
        a(3, str, obj);
    }

    @Override // i.c.c
    public void e(String str, Throwable th) {
        a(2, str, th);
    }

    @Override // i.c.c
    public void a(String str, Object... objArr) {
        a(5, str, objArr);
    }

    @Override // i.c.c
    public void b(String str, Throwable th) {
        a(4, str, th);
    }

    @Override // i.c.c
    public void c(String str, Object obj, Object obj2) {
        a(5, str, obj, obj2);
    }

    @Override // i.c.c
    public boolean d() {
        return a(4);
    }

    @Override // i.c.c
    public void e(String str, Object obj, Object obj2) {
        a(4, str, obj, obj2);
    }

    @Override // i.c.c
    public void a(String str) {
        a(6, str, (Throwable) null);
    }

    @Override // i.c.c
    public void b(String str, Object obj) {
        a(5, str, obj);
    }

    @Override // i.c.c
    public void c(String str, Throwable th) {
        a(5, str, th);
    }

    @Override // i.c.c
    public void d(String str) {
        a(5, str, (Throwable) null);
    }

    @Override // i.c.c
    public void e(String str, Object... objArr) {
        a(4, str, objArr);
    }

    @Override // i.c.c
    public void a(String str, Throwable th) {
        a(6, str, th);
    }

    @Override // i.c.c
    public void b(String str, Object... objArr) {
        a(6, str, objArr);
    }

    @Override // i.c.c
    public boolean c() {
        return a(6);
    }

    @Override // i.c.c
    public void d(String str, Object obj, Object obj2) {
        a(6, str, obj, obj2);
    }

    @Override // i.c.c
    public void e(String str, Object obj) {
        a(6, str, obj);
    }

    private void a(int i2, String str, Object... objArr) {
        if (a(i2)) {
            d a2 = f.a(str, objArr);
            b(i2, a2.b(), a2.c());
        }
    }

    private void b(int i2, String str, Throwable th) {
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        Log.println(i2, this.f12757a, str);
    }

    private void a(int i2, String str, Throwable th) {
        if (a(i2)) {
            b(i2, str, th);
        }
    }

    private boolean a(int i2) {
        return Log.isLoggable(this.f12757a, i2);
    }
}
