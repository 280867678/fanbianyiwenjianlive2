package cn.jiguang.p068aa;

import cn.jiguang.p085ar.C0972a;
import com.tencent.imsdk.TIMImageElem;
import java.math.BigInteger;

/* renamed from: cn.jiguang.aa.a */
/* loaded from: classes.dex */
public class C0912a {

    /* renamed from: d */
    private static final BigInteger f5202d = BigInteger.ONE.shiftLeft(64);

    /* renamed from: a */
    private byte[] f5203a;

    /* renamed from: b */
    private int f5204b;

    /* renamed from: c */
    private int f5205c;

    public C0912a() {
        this(32);
    }

    public C0912a(int i) {
        this.f5203a = new byte[i];
        this.f5204b = 0;
        this.f5205c = -1;
    }

    /* renamed from: a */
    private void m20877a(long j, int i) {
        long j2 = 1 << i;
        if (j < 0 || j > j2) {
            C0972a.m20675e("JCommonPackager", j + " out of range for " + i + " bit value max:" + j2);
        }
    }

    /* renamed from: b */
    private void m20874b(int i) {
        byte[] bArr = this.f5203a;
        int length = bArr.length;
        int i2 = this.f5204b;
        if (length - i2 < i) {
            int length2 = bArr.length * 2;
            if (length2 < i2 + i) {
                length2 = i2 + i;
            }
            byte[] bArr2 = new byte[length2];
            System.arraycopy(this.f5203a, 0, bArr2, 0, this.f5204b);
            this.f5203a = bArr2;
        }
    }

    /* renamed from: a */
    public void m20879a(int i) {
        m20877a(i, 16);
        m20874b(2);
        byte[] bArr = this.f5203a;
        int i2 = this.f5204b;
        this.f5204b = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        int i3 = this.f5204b;
        this.f5204b = i3 + 1;
        bArr[i3] = (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
    }

    /* renamed from: a */
    public void m20878a(long j) {
        m20874b(8);
        byte[] bArr = this.f5203a;
        int i = this.f5204b;
        this.f5204b = i + 1;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i2 = this.f5204b;
        this.f5204b = i2 + 1;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i3 = this.f5204b;
        this.f5204b = i3 + 1;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i4 = this.f5204b;
        this.f5204b = i4 + 1;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i5 = this.f5204b;
        this.f5204b = i5 + 1;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i6 = this.f5204b;
        this.f5204b = i6 + 1;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i7 = this.f5204b;
        this.f5204b = i7 + 1;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        int i8 = this.f5204b;
        this.f5204b = i8 + 1;
        bArr[i8] = (byte) (j & 255);
    }

    /* renamed from: a */
    public void m20876a(byte[] bArr) {
        m20879a(bArr.length);
        m20875a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public void m20875a(byte[] bArr, int i, int i2) {
        m20874b(i2);
        System.arraycopy(bArr, i, this.f5203a, this.f5204b, i2);
        this.f5204b += i2;
    }

    /* renamed from: a */
    public byte[] m20880a() {
        int i = this.f5204b;
        byte[] bArr = new byte[i];
        System.arraycopy(this.f5203a, 0, bArr, 0, i);
        return bArr;
    }
}
