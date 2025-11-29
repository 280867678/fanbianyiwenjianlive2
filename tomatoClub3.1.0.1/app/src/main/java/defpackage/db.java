package defpackage;

import java.nio.ByteBuffer;

/* compiled from: DecoderInputBuffer.java */
/* renamed from: db  reason: default package */
/* loaded from: classes.dex */
public class db extends za {
    public final ab b = new ab();
    public ByteBuffer c;
    public long d;
    private final int e;

    public db(int i) {
        this.e = i;
    }

    public static db i() {
        return new db(0);
    }

    @Override // defpackage.za
    public void b() {
        super.b();
        ByteBuffer byteBuffer = this.c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    public void f(int i) throws IllegalStateException {
        ByteBuffer byteBuffer = this.c;
        if (byteBuffer == null) {
            this.c = g(i);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = this.c.position();
        int i2 = i + position;
        if (capacity < i2) {
            ByteBuffer g = g(i2);
            if (position > 0) {
                this.c.position(0);
                this.c.limit(position);
                g.put(this.c);
            }
            this.c = g;
        }
    }

    public final boolean g() {
        return d(1073741824);
    }

    public final boolean h() {
        return this.c == null && this.e == 0;
    }

    private ByteBuffer g(int i) {
        int i2 = this.e;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.c;
        int capacity = byteBuffer == null ? 0 : byteBuffer.capacity();
        throw new IllegalStateException("Buffer too small (" + capacity + " < " + i + ")");
    }

    public final void f() {
        this.c.flip();
    }
}
