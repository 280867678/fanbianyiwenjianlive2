package e.j.b;

import com.google.zxing.NotFoundException;
import e.j.b.o.a;

/* compiled from: BinaryBitmap.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final a f10993a;

    /* renamed from: b  reason: collision with root package name */
    public e.j.b.o.b f10994b;

    public b(a aVar) {
        if (aVar != null) {
            this.f10993a = aVar;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    public a a(int i2, a aVar) throws NotFoundException {
        return this.f10993a.a(i2, aVar);
    }

    public int b() {
        return this.f10993a.b();
    }

    public int c() {
        return this.f10993a.d();
    }

    public boolean d() {
        return this.f10993a.c().d();
    }

    public b e() {
        this.f10993a.c().e();
        throw null;
    }

    public String toString() {
        try {
            return a().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }

    public e.j.b.o.b a() throws NotFoundException {
        if (this.f10994b == null) {
            this.f10994b = this.f10993a.a();
        }
        return this.f10994b;
    }
}
