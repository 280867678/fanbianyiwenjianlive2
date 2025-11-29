package cn.jiguang.p105bk;

import java.nio.ByteBuffer;

/* renamed from: cn.jiguang.bk.c */
/* loaded from: classes.dex */
public class C1121c {

    /* renamed from: a */
    public int f5890a;

    /* renamed from: b */
    public int f5891b;

    /* renamed from: c */
    public int f5892c;

    /* renamed from: d */
    public byte f5893d;

    /* renamed from: e */
    public long f5894e;

    /* renamed from: f */
    public int f5895f;

    /* renamed from: g */
    public long f5896g;

    /* renamed from: h */
    private boolean f5897h;

    public C1121c(boolean z, byte[] bArr) {
        this.f5897h = false;
        try {
            this.f5897h = z;
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            this.f5890a = wrap.getShort();
            this.f5890a &= 32767;
            this.f5891b = wrap.get();
            this.f5892c = wrap.get();
            this.f5893d = wrap.get();
            wrap.get();
            wrap.getInt();
            this.f5894e = wrap.getShort();
            if (z) {
                this.f5895f = wrap.getInt();
            }
            this.f5896g = wrap.getLong();
        } catch (Throwable unused) {
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("[JHead] - len:");
        sb.append(this.f5890a);
        sb.append(", version:");
        sb.append(this.f5891b);
        sb.append(", command:");
        sb.append(this.f5892c);
        sb.append(", rid:");
        sb.append(this.f5894e);
        if (this.f5897h) {
            str = ", sid:" + this.f5895f;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(", juid:");
        sb.append(this.f5896g);
        return sb.toString();
    }
}
