package b.b.a.e;

import b.b.a.n;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class a {

    /* renamed from: b  reason: collision with root package name */
    public int f105b = 0;
    public int c = 4096;

    /* renamed from: a  reason: collision with root package name */
    public final int f104a = n.c;

    public ByteBuffer a() {
        return a(this.f105b);
    }

    public ByteBuffer a(int i) {
        return n.b(Math.min(Math.max(i, this.c), this.f104a));
    }

    public void a(long j) {
        this.f105b = ((int) j) * 2;
    }
}
