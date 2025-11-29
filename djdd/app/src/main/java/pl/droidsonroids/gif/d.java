package pl.droidsonroids.gif;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.x;
import android.graphics.Bitmap;
import java.io.IOException;

/* compiled from: GifDecoder.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final GifInfoHandle f13169a;

    public d(@g0 l lVar) throws IOException {
        this(lVar, null);
    }

    public void a(@x(from = 0, to = 2147483647L) int i2, @g0 Bitmap bitmap) {
        a(bitmap);
        this.f13169a.a(i2, bitmap);
    }

    public String b() {
        return this.f13169a.b();
    }

    public int c() {
        return this.f13169a.f();
    }

    public int d() {
        return this.f13169a.g();
    }

    public int e() {
        return this.f13169a.h();
    }

    public int f() {
        return this.f13169a.k();
    }

    public long g() {
        return this.f13169a.m();
    }

    public int h() {
        return this.f13169a.n();
    }

    public boolean i() {
        return this.f13169a.k() > 1 && c() > 0;
    }

    public void j() {
        this.f13169a.t();
    }

    public d(@g0 l lVar, @h0 h hVar) throws IOException {
        this.f13169a = lVar.a();
        if (hVar != null) {
            this.f13169a.a(hVar.f13194a, hVar.f13195b);
        }
    }

    public void b(@x(from = 0, to = 2147483647L) int i2, @g0 Bitmap bitmap) {
        a(bitmap);
        this.f13169a.b(i2, bitmap);
    }

    public long a() {
        return this.f13169a.a();
    }

    public int a(@x(from = 0) int i2) {
        return this.f13169a.a(i2);
    }

    private void a(Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            throw new IllegalArgumentException("Bitmap is recycled");
        } else if (bitmap.getWidth() < this.f13169a.n() || bitmap.getHeight() < this.f13169a.g()) {
            throw new IllegalArgumentException("Bitmap ia too small, size must be greater than or equal to GIF size");
        }
    }
}
