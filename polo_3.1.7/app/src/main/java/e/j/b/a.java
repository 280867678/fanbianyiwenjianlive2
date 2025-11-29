package e.j.b;

import com.google.zxing.NotFoundException;
import e.j.b.o.b;

/* compiled from: Binarizer.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public final d f10992a;

    public a(d dVar) {
        this.f10992a = dVar;
    }

    public abstract e.j.b.o.a a(int i2, e.j.b.o.a aVar) throws NotFoundException;

    public abstract b a() throws NotFoundException;

    public final int b() {
        return this.f10992a.a();
    }

    public final d c() {
        return this.f10992a;
    }

    public final int d() {
        return this.f10992a.c();
    }
}
