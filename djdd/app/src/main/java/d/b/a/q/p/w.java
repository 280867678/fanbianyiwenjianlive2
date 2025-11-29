package d.b.a.q.p;

import a.b.a.g0;
import d.b.a.q.h;
import d.b.a.q.k;
import d.b.a.q.n;
import d.b.a.q.p.z.b;
import d.b.a.w.g;
import d.b.a.w.l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: ResourceCacheKey.java */
/* loaded from: classes.dex */
final class w implements h {

    /* renamed from: i  reason: collision with root package name */
    private static final g<Class<?>, byte[]> f6733i = new g<>(50);

    /* renamed from: a  reason: collision with root package name */
    private final b f6734a;

    /* renamed from: b  reason: collision with root package name */
    private final h f6735b;

    /* renamed from: c  reason: collision with root package name */
    private final h f6736c;

    /* renamed from: d  reason: collision with root package name */
    private final int f6737d;

    /* renamed from: e  reason: collision with root package name */
    private final int f6738e;

    /* renamed from: f  reason: collision with root package name */
    private final Class<?> f6739f;

    /* renamed from: g  reason: collision with root package name */
    private final k f6740g;

    /* renamed from: h  reason: collision with root package name */
    private final n<?> f6741h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(b bVar, h hVar, h hVar2, int i2, int i3, n<?> nVar, Class<?> cls, k kVar) {
        this.f6734a = bVar;
        this.f6735b = hVar;
        this.f6736c = hVar2;
        this.f6737d = i2;
        this.f6738e = i3;
        this.f6741h = nVar;
        this.f6739f = cls;
        this.f6740g = kVar;
    }

    @Override // d.b.a.q.h
    public void a(@g0 MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f6734a.a(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f6737d).putInt(this.f6738e).array();
        this.f6736c.a(messageDigest);
        this.f6735b.a(messageDigest);
        messageDigest.update(bArr);
        n<?> nVar = this.f6741h;
        if (nVar != null) {
            nVar.a(messageDigest);
        }
        this.f6740g.a(messageDigest);
        messageDigest.update(a());
        this.f6734a.put(bArr);
    }

    @Override // d.b.a.q.h
    public boolean equals(Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f6738e == wVar.f6738e && this.f6737d == wVar.f6737d && l.b(this.f6741h, wVar.f6741h) && this.f6739f.equals(wVar.f6739f) && this.f6735b.equals(wVar.f6735b) && this.f6736c.equals(wVar.f6736c) && this.f6740g.equals(wVar.f6740g);
    }

    @Override // d.b.a.q.h
    public int hashCode() {
        int hashCode = (((((this.f6735b.hashCode() * 31) + this.f6736c.hashCode()) * 31) + this.f6737d) * 31) + this.f6738e;
        n<?> nVar = this.f6741h;
        if (nVar != null) {
            hashCode = (hashCode * 31) + nVar.hashCode();
        }
        return (((hashCode * 31) + this.f6739f.hashCode()) * 31) + this.f6740g.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f6735b + ", signature=" + this.f6736c + ", width=" + this.f6737d + ", height=" + this.f6738e + ", decodedResourceClass=" + this.f6739f + ", transformation='" + this.f6741h + "', options=" + this.f6740g + '}';
    }

    private byte[] a() {
        byte[] b2 = f6733i.b(this.f6739f);
        if (b2 != null) {
            return b2;
        }
        byte[] bytes = this.f6739f.getName().getBytes(h.CHARSET);
        f6733i.b(this.f6739f, bytes);
        return bytes;
    }
}
