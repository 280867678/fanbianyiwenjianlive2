package cn.jiguang.p102bh;

import java.io.IOException;
import java.nio.ByteBuffer;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: cn.jiguang.bh.b */
/* loaded from: classes.dex */
public class C1083b {

    /* renamed from: a */
    private ByteBuffer f5744a;

    /* renamed from: b */
    private int f5745b = -1;

    /* renamed from: c */
    private int f5746c = -1;

    public C1083b(byte[] bArr) {
        this.f5744a = ByteBuffer.wrap(bArr);
    }

    /* renamed from: c */
    private void m20122c(int i) {
        if (i > m20125b()) {
            throw new IOException("end of input");
        }
    }

    /* renamed from: a */
    public int m20128a() {
        return this.f5744a.position();
    }

    /* renamed from: a */
    public void m20127a(int i) {
        if (i <= this.f5744a.capacity() - this.f5744a.position()) {
            ByteBuffer byteBuffer = this.f5744a;
            byteBuffer.limit(byteBuffer.position() + i);
            return;
        }
        throw new IllegalArgumentException("cannot set active region past end of input");
    }

    /* renamed from: a */
    public void m20126a(byte[] bArr, int i, int i2) {
        m20122c(i2);
        this.f5744a.get(bArr, i, i2);
    }

    /* renamed from: b */
    public int m20125b() {
        return this.f5744a.remaining();
    }

    /* renamed from: b */
    public void m20124b(int i) {
        if (i < this.f5744a.capacity()) {
            this.f5744a.position(i);
            ByteBuffer byteBuffer = this.f5744a;
            byteBuffer.limit(byteBuffer.capacity());
            return;
        }
        throw new IllegalArgumentException("cannot jump past end of input");
    }

    /* renamed from: c */
    public void m20123c() {
        ByteBuffer byteBuffer = this.f5744a;
        byteBuffer.limit(byteBuffer.capacity());
    }

    /* renamed from: d */
    public void m20121d() {
        this.f5745b = this.f5744a.position();
        this.f5746c = this.f5744a.limit();
    }

    /* renamed from: e */
    public void m20120e() {
        int i = this.f5745b;
        if (i >= 0) {
            this.f5744a.position(i);
            this.f5744a.limit(this.f5746c);
            this.f5745b = -1;
            this.f5746c = -1;
            return;
        }
        throw new IllegalStateException("no previous state");
    }

    /* renamed from: f */
    public int m20119f() {
        m20122c(1);
        return this.f5744a.get() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
    }

    /* renamed from: g */
    public int m20118g() {
        m20122c(2);
        return this.f5744a.getShort() & 65535;
    }

    /* renamed from: h */
    public long m20117h() {
        m20122c(4);
        return this.f5744a.getInt() & 4294967295L;
    }
}
