package cn.jiguang.p109bo;

import cn.jiguang.api.utils.ProtocolUtil;
import java.nio.ByteBuffer;

/* renamed from: cn.jiguang.bo.c */
/* loaded from: classes.dex */
public class C1136c {

    /* renamed from: a */
    int f5967a;

    /* renamed from: b */
    int f5968b;

    /* renamed from: c */
    int f5969c;

    /* renamed from: d */
    Long f5970d;

    /* renamed from: e */
    int f5971e;

    /* renamed from: f */
    long f5972f;

    /* renamed from: g */
    private boolean f5973g;

    public C1136c(boolean z, int i, int i2, int i3, long j, int i4, long j2) {
        this.f5973g = false;
        this.f5973g = z;
        this.f5967a = i;
        this.f5968b = i2;
        this.f5969c = i3;
        this.f5970d = Long.valueOf(j);
        this.f5971e = i4;
        this.f5972f = j2;
    }

    public C1136c(boolean z, int i, int i2, long j) {
        this(z, 0, i, i2, j, 0, 0L);
    }

    public C1136c(boolean z, byte[] bArr) {
        this.f5973g = false;
        this.f5973g = z;
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        this.f5967a = wrap.getShort();
        this.f5967a &= 32767;
        this.f5968b = wrap.get();
        this.f5969c = wrap.get();
        this.f5970d = Long.valueOf(wrap.getLong());
        this.f5970d = Long.valueOf(this.f5970d.longValue() & 65535);
        if (z) {
            this.f5971e = wrap.getInt();
        }
        this.f5972f = wrap.getLong();
    }

    /* renamed from: a */
    public int m19795a() {
        return this.f5969c;
    }

    /* renamed from: a */
    public void m19794a(int i) {
        this.f5967a = i;
    }

    /* renamed from: a */
    public void m19793a(long j) {
        this.f5972f = j;
    }

    /* renamed from: b */
    public Long m19792b() {
        return this.f5970d;
    }

    /* renamed from: b */
    public void m19791b(int i) {
        this.f5971e = i;
    }

    /* renamed from: c */
    public long m19790c() {
        return this.f5972f;
    }

    /* renamed from: d */
    public int m19789d() {
        return this.f5971e;
    }

    /* renamed from: e */
    public int m19788e() {
        return this.f5968b;
    }

    /* renamed from: f */
    public byte[] m19787f() {
        if (this.f5967a != 0) {
            ByteBuffer allocate = ByteBuffer.allocate(24);
            allocate.putShort((short) this.f5967a);
            allocate.put((byte) this.f5968b);
            allocate.put((byte) this.f5969c);
            allocate.putLong(this.f5970d.longValue());
            if (this.f5973g) {
                allocate.putInt(this.f5971e);
            }
            allocate.putLong(this.f5972f);
            allocate.flip();
            return ProtocolUtil.getBytesConsumed(allocate);
        }
        throw new IllegalStateException("The head is not initialized yet.");
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("[JHead] - len:");
        sb.append(this.f5967a);
        sb.append(", version:");
        sb.append(this.f5968b);
        sb.append(", command:");
        sb.append(this.f5969c);
        sb.append(", rid:");
        sb.append(this.f5970d);
        if (this.f5973g) {
            str = ", sid:" + this.f5971e;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(", juid:");
        sb.append(this.f5972f);
        return sb.toString();
    }
}
