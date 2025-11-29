package d.b.a.q.r.g;

import a.b.a.g0;
import a.b.a.h0;
import android.graphics.Bitmap;
import d.b.a.p.a;
import d.b.a.q.p.z.e;

/* compiled from: GifBitmapProvider.java */
/* loaded from: classes.dex */
public final class b implements a.AbstractC0164a {

    /* renamed from: a  reason: collision with root package name */
    private final e f7037a;
    @h0

    /* renamed from: b  reason: collision with root package name */
    private final d.b.a.q.p.z.b f7038b;

    public b(e eVar) {
        this(eVar, null);
    }

    @Override // d.b.a.p.a.AbstractC0164a
    @g0
    public Bitmap a(int i2, int i3, @g0 Bitmap.Config config) {
        return this.f7037a.b(i2, i3, config);
    }

    @Override // d.b.a.p.a.AbstractC0164a
    @g0
    public byte[] b(int i2) {
        d.b.a.q.p.z.b bVar = this.f7038b;
        if (bVar == null) {
            return new byte[i2];
        }
        return (byte[]) bVar.b(i2, byte[].class);
    }

    public b(e eVar, @h0 d.b.a.q.p.z.b bVar) {
        this.f7037a = eVar;
        this.f7038b = bVar;
    }

    @Override // d.b.a.p.a.AbstractC0164a
    public void a(@g0 Bitmap bitmap) {
        this.f7037a.a(bitmap);
    }

    @Override // d.b.a.p.a.AbstractC0164a
    public void a(@g0 byte[] bArr) {
        d.b.a.q.p.z.b bVar = this.f7038b;
        if (bVar != null) {
            bVar.put(bArr);
        }
    }

    @Override // d.b.a.p.a.AbstractC0164a
    @g0
    public int[] a(int i2) {
        d.b.a.q.p.z.b bVar = this.f7038b;
        if (bVar == null) {
            return new int[i2];
        }
        return (int[]) bVar.b(i2, int[].class);
    }

    @Override // d.b.a.p.a.AbstractC0164a
    public void a(@g0 int[] iArr) {
        d.b.a.q.p.z.b bVar = this.f7038b;
        if (bVar != null) {
            bVar.put(iArr);
        }
    }
}
