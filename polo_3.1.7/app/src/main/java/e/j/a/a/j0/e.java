package e.j.a.a.j0;

import com.alibaba.fastjson.util.AntiCollisionHashMap;
import java.nio.ByteBuffer;

/* compiled from: DecoderInputBuffer.java */
/* loaded from: classes.dex */
public class e extends a {

    /* renamed from: c  reason: collision with root package name */
    public final b f9095c = new b();

    /* renamed from: d  reason: collision with root package name */
    public ByteBuffer f9096d;

    /* renamed from: e  reason: collision with root package name */
    public long f9097e;

    /* renamed from: f  reason: collision with root package name */
    public final int f9098f;

    public e(int i2) {
        this.f9098f = i2;
    }

    public static e i() {
        return new e(0);
    }

    @Override // e.j.a.a.j0.a
    public void b() {
        super.b();
        ByteBuffer byteBuffer = this.f9096d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    public final void f() {
        this.f9096d.flip();
    }

    public void g(int i2) {
        ByteBuffer byteBuffer = this.f9096d;
        if (byteBuffer == null) {
            this.f9096d = f(i2);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = this.f9096d.position();
        int i3 = i2 + position;
        if (capacity < i3) {
            ByteBuffer f2 = f(i3);
            if (position > 0) {
                this.f9096d.position(0);
                this.f9096d.limit(position);
                f2.put(this.f9096d);
            }
            this.f9096d = f2;
        }
    }

    public final boolean h() {
        return this.f9096d == null && this.f9098f == 0;
    }

    public final ByteBuffer f(int i2) {
        int i3 = this.f9098f;
        if (i3 == 1) {
            return ByteBuffer.allocate(i2);
        }
        if (i3 == 2) {
            return ByteBuffer.allocateDirect(i2);
        }
        ByteBuffer byteBuffer = this.f9096d;
        int capacity = byteBuffer == null ? 0 : byteBuffer.capacity();
        throw new IllegalStateException("Buffer too small (" + capacity + " < " + i2 + ")");
    }

    public final boolean g() {
        return d(AntiCollisionHashMap.MAXIMUM_CAPACITY);
    }
}
