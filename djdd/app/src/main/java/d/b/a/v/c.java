package d.b.a.v;

import a.b.a.g0;
import a.b.a.h0;
import d.b.a.q.h;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: MediaStoreSignature.java */
/* loaded from: classes.dex */
public class c implements h {
    @g0

    /* renamed from: a  reason: collision with root package name */
    private final String f7252a;

    /* renamed from: b  reason: collision with root package name */
    private final long f7253b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7254c;

    public c(@h0 String str, long j2, int i2) {
        this.f7252a = str == null ? "" : str;
        this.f7253b = j2;
        this.f7254c = i2;
    }

    @Override // d.b.a.q.h
    public void a(@g0 MessageDigest messageDigest) {
        messageDigest.update(ByteBuffer.allocate(12).putLong(this.f7253b).putInt(this.f7254c).array());
        messageDigest.update(this.f7252a.getBytes(h.CHARSET));
    }

    @Override // d.b.a.q.h
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f7253b == cVar.f7253b && this.f7254c == cVar.f7254c && this.f7252a.equals(cVar.f7252a);
    }

    @Override // d.b.a.q.h
    public int hashCode() {
        long j2 = this.f7253b;
        return (((this.f7252a.hashCode() * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f7254c;
    }
}
