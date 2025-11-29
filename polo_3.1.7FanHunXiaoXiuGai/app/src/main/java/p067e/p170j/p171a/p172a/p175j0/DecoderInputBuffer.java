package p067e.p170j.p171a.p172a.p175j0;

import com.alibaba.fastjson.util.AntiCollisionHashMap;
import java.nio.ByteBuffer;

/* renamed from: e.j.a.a.j0.e */
/* loaded from: classes.dex */
public class DecoderInputBuffer extends Buffer {

    /* renamed from: c */
    public final CryptoInfo f13667c = new CryptoInfo();

    /* renamed from: d */
    public ByteBuffer f13668d;

    /* renamed from: e */
    public long f13669e;

    /* renamed from: f */
    public final int f13670f;

    public DecoderInputBuffer(int i) {
        this.f13670f = i;
    }

    /* renamed from: i */
    public static DecoderInputBuffer m8505i() {
        return new DecoderInputBuffer(0);
    }

    @Override // p067e.p170j.p171a.p172a.p175j0.Buffer
    /* renamed from: b */
    public void mo6962b() {
        super.mo6962b();
        ByteBuffer byteBuffer = this.f13668d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    /* renamed from: f */
    public final void m8510f() {
        this.f13668d.flip();
    }

    /* renamed from: g */
    public void m8507g(int i) {
        ByteBuffer byteBuffer = this.f13668d;
        if (byteBuffer == null) {
            this.f13668d = m8509f(i);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = this.f13668d.position();
        int i2 = i + position;
        if (capacity < i2) {
            ByteBuffer f = m8509f(i2);
            if (position > 0) {
                this.f13668d.position(0);
                this.f13668d.limit(position);
                f.put(this.f13668d);
            }
            this.f13668d = f;
        }
    }

    /* renamed from: h */
    public final boolean m8506h() {
        return this.f13668d == null && this.f13670f == 0;
    }

    /* renamed from: f */
    public final ByteBuffer m8509f(int i) {
        int i2 = this.f13670f;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.f13668d;
        int capacity = byteBuffer == null ? 0 : byteBuffer.capacity();
        throw new IllegalStateException("Buffer too small (" + capacity + " < " + i + ")");
    }

    /* renamed from: g */
    public final boolean m8508g() {
        return m8520d(AntiCollisionHashMap.MAXIMUM_CAPACITY);
    }
}
