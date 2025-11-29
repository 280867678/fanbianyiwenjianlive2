package com.io.liquidlink.p072g;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.io.liquidlink.g.g */
public class C2102g implements Cloneable {

    /* renamed from: i */
    private static final byte[] f1524i = new byte[0];

    /* renamed from: a */
    public int f1525a;

    /* renamed from: b */
    public int f1526b;

    /* renamed from: c */
    public int f1527c;

    /* renamed from: d */
    public int f1528d;

    /* renamed from: e */
    public long f1529e;

    /* renamed from: f */
    public long f1530f;

    /* renamed from: g */
    public byte[] f1531g = f1524i;

    /* renamed from: h */
    public long f1532h;

    /* renamed from: a */
    public int mo33487a() {
        return this.f1531g.length + 22;
    }

    /* renamed from: a */
    public ByteBuffer mo33488a(long j) {
        ByteBuffer allocate = ByteBuffer.allocate(mo33487a());
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putInt(101010256);
        allocate.putShort((short) this.f1525a);
        allocate.putShort((short) this.f1526b);
        allocate.putShort((short) this.f1527c);
        allocate.putShort((short) this.f1528d);
        allocate.putInt((int) this.f1529e);
        allocate.putInt((int) j);
        allocate.putShort((short) this.f1531g.length);
        allocate.put(this.f1531g);
        allocate.flip();
        return allocate;
    }

    /* renamed from: a */
    public void mo33489a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            bArr = f1524i;
        }
        this.f1531g = bArr;
    }

    /* renamed from: b */
    public C2102g clone() {
        try {
            return (C2102g) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new Error(e);
        }
    }
}
