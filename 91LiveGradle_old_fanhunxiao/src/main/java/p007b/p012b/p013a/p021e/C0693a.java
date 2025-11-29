package p007b.p012b.p013a.p021e;

import java.nio.ByteBuffer;
import p007b.p012b.p013a.C0707n;

/* renamed from: b.b.a.e.a */
public class C0693a {

    /* renamed from: a */
    public final int f309a = C0707n.f331c;

    /* renamed from: b */
    public int f310b = 0;

    /* renamed from: c */
    public int f311c = 4096;

    /* renamed from: a */
    public ByteBuffer mo11427a() {
        return mo11428a(this.f310b);
    }

    /* renamed from: a */
    public ByteBuffer mo11428a(int i) {
        return C0707n.m343b(Math.min(Math.max(i, this.f311c), this.f309a));
    }

    /* renamed from: a */
    public void mo11429a(long j) {
        this.f310b = ((int) j) * 2;
    }
}
