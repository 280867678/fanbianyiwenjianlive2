package com.p037io.liquidlink.p044g;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.io.liquidlink.g.g */
/* loaded from: classes7.dex */
public class C3084g implements Cloneable {

    /* renamed from: i */
    private static final byte[] f1362i = new byte[0];

    /* renamed from: a */
    public int f1363a;

    /* renamed from: b */
    public int f1364b;

    /* renamed from: c */
    public int f1365c;

    /* renamed from: d */
    public int f1366d;

    /* renamed from: e */
    public long f1367e;

    /* renamed from: f */
    public long f1368f;

    /* renamed from: g */
    public byte[] f1369g = f1362i;

    /* renamed from: h */
    public long f1370h;

    /* renamed from: a */
    public int m1338a() {
        return this.f1369g.length + 22;
    }

    /* renamed from: a */
    public ByteBuffer m1337a(long j) {
        ByteBuffer allocate = ByteBuffer.allocate(m1338a());
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putInt(101010256);
        allocate.putShort((short) this.f1363a);
        allocate.putShort((short) this.f1364b);
        allocate.putShort((short) this.f1365c);
        allocate.putShort((short) this.f1366d);
        allocate.putInt((int) this.f1367e);
        allocate.putInt((int) j);
        allocate.putShort((short) this.f1369g.length);
        allocate.put(this.f1369g);
        allocate.flip();
        return allocate;
    }

    /* renamed from: a */
    public void m1336a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            bArr = f1362i;
        }
        this.f1369g = bArr;
    }

    /* renamed from: b */
    public C3084g clone() {
        try {
            return (C3084g) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new Error(e);
        }
    }
}
