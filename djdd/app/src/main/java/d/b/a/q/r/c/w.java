package d.b.a.q.r.c;

import a.b.a.g0;
import android.graphics.Bitmap;
import d.b.a.q.h;
import d.b.a.q.p.z.e;
import d.b.a.w.j;
import d.b.a.w.l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: RoundedCorners.java */
/* loaded from: classes.dex */
public final class w extends g {

    /* renamed from: b  reason: collision with root package name */
    private static final String f7003b = "com.bumptech.glide.load.resource.bitmap.RoundedCorners";

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f7004c = f7003b.getBytes(h.CHARSET);

    /* renamed from: a  reason: collision with root package name */
    private final int f7005a;

    public w(int i2) {
        j.a(i2 > 0, "roundingRadius must be greater than 0.");
        this.f7005a = i2;
    }

    @Override // d.b.a.q.r.c.g
    protected Bitmap a(@g0 e eVar, @g0 Bitmap bitmap, int i2, int i3) {
        return y.b(eVar, bitmap, this.f7005a);
    }

    @Override // d.b.a.q.h
    public boolean equals(Object obj) {
        return (obj instanceof w) && this.f7005a == ((w) obj).f7005a;
    }

    @Override // d.b.a.q.h
    public int hashCode() {
        return l.a(f7003b.hashCode(), l.b(this.f7005a));
    }

    @Override // d.b.a.q.h
    public void a(@g0 MessageDigest messageDigest) {
        messageDigest.update(f7004c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f7005a).array());
    }
}
