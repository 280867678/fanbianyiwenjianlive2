package cn.jiguang.p106bl;

import java.io.Closeable;
import java.nio.ByteBuffer;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;

/* renamed from: cn.jiguang.bl.a */
/* loaded from: classes.dex */
public abstract class AbstractC1124a implements Closeable {

    /* renamed from: b */
    protected SocketChannel f5917b;

    /* renamed from: c */
    protected int f5918c;

    /* renamed from: d */
    protected Selector f5919d;

    /* renamed from: f */
    protected int f5921f = 20;

    /* renamed from: a */
    protected ByteBuffer f5916a = ByteBuffer.allocate(49152);

    /* renamed from: e */
    protected boolean f5920e = false;

    /* renamed from: a */
    public int mo19837a(String str, int i) {
        if (this.f5916a == null) {
            this.f5916a = ByteBuffer.allocate(49152);
        }
        this.f5916a.clear();
        this.f5918c = 0;
        this.f5920e = true;
        return 0;
    }

    /* renamed from: a */
    public abstract int mo19836a(byte[] bArr);

    /* renamed from: a */
    public ByteBuffer m19842a() {
        return mo19838a(0);
    }

    /* renamed from: a */
    public abstract ByteBuffer mo19838a(int i);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public ByteBuffer m19840b(int i) {
        int i2 = this.f5918c;
        if (i2 < i) {
            return null;
        }
        this.f5918c = i2 - i;
        byte[] bArr = new byte[i];
        this.f5916a.flip();
        this.f5916a.get(bArr, 0, i);
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        this.f5916a.compact();
        return wrap;
    }

    /* renamed from: b */
    public boolean m19841b() {
        SocketChannel socketChannel;
        return this.f5920e && (socketChannel = this.f5917b) != null && socketChannel.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public int m19839c() {
        if (this.f5918c < this.f5921f) {
            return 0;
        }
        int position = this.f5916a.position();
        this.f5916a.position(0);
        int i = this.f5916a.getShort() & Short.MAX_VALUE;
        this.f5916a.position(position);
        return i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f5920e = false;
        ByteBuffer byteBuffer = this.f5916a;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        this.f5918c = 0;
    }
}
