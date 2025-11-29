package f;

import d.j.b.d;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class m implements y {

    /* renamed from: b  reason: collision with root package name */
    public int f3450b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3451c;

    /* renamed from: d  reason: collision with root package name */
    public final g f3452d;

    /* renamed from: e  reason: collision with root package name */
    public final Inflater f3453e;

    public m(g gVar, Inflater inflater) {
        d.d(gVar, "source");
        d.d(inflater, "inflater");
        this.f3452d = gVar;
        this.f3453e = inflater;
    }

    @Override // f.y
    public z b() {
        return this.f3452d.b();
    }

    @Override // f.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f3451c) {
            this.f3453e.end();
            this.f3451c = true;
            this.f3452d.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c A[SYNTHETIC] */
    @Override // f.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long g(f.e r10, long r11) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f.m.g(f.e, long):long");
    }
}
