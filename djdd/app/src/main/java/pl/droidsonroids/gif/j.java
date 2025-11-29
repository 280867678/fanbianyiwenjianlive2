package pl.droidsonroids.gif;

import a.b.a.h0;
import a.b.a.x;
import java.io.IOException;
import pl.droidsonroids.gif.u.a;

/* compiled from: GifTexImage2D.java */
@a
/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private final GifInfoHandle f13197a;

    public j(l lVar, @h0 h hVar) throws IOException {
        hVar = hVar == null ? new h() : hVar;
        this.f13197a = lVar.a();
        this.f13197a.a(hVar.f13194a, hVar.f13195b);
        this.f13197a.o();
    }

    public int a(@x(from = 0) int i2) {
        return this.f13197a.a(i2);
    }

    public void b(@x(from = 0) int i2) {
        this.f13197a.b(i2);
    }

    public int c() {
        return this.f13197a.k();
    }

    public int d() {
        return this.f13197a.n();
    }

    public void e() {
        GifInfoHandle gifInfoHandle = this.f13197a;
        if (gifInfoHandle != null) {
            gifInfoHandle.t();
        }
    }

    public void f() {
        this.f13197a.x();
    }

    protected final void finalize() throws Throwable {
        try {
            e();
        } finally {
            super.finalize();
        }
    }

    public void g() {
        this.f13197a.y();
    }

    public void a(int i2, int i3) {
        this.f13197a.a(i2, i3);
    }

    public void b(int i2, int i3) {
        this.f13197a.b(i2, i3);
    }

    public int a() {
        return this.f13197a.f();
    }

    public int b() {
        return this.f13197a.g();
    }
}
