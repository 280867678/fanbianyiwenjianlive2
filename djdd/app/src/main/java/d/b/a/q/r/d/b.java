package d.b.a.q.r.d;

import a.b.a.g0;
import d.b.a.q.p.u;
import d.b.a.w.j;

/* compiled from: BytesResource.java */
/* loaded from: classes.dex */
public class b implements u<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7019a;

    public b(byte[] bArr) {
        this.f7019a = (byte[]) j.a(bArr);
    }

    @Override // d.b.a.q.p.u
    public void a() {
    }

    @Override // d.b.a.q.p.u
    public int b() {
        return this.f7019a.length;
    }

    @Override // d.b.a.q.p.u
    @g0
    public Class<byte[]> c() {
        return byte[].class;
    }

    @Override // d.b.a.q.p.u
    @g0
    public byte[] get() {
        return this.f7019a;
    }
}
