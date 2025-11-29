package cn.jiguang.p108bn;

import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p116f.C1189g;
import com.tencent.imsdk.TIMImageElem;
import java.math.BigInteger;

/* renamed from: cn.jiguang.bn.b */
/* loaded from: classes.dex */
public class C1131b {

    /* renamed from: d */
    private static final BigInteger f5956d = BigInteger.ONE.shiftLeft(64);

    /* renamed from: a */
    private byte[] f5957a;

    /* renamed from: b */
    private int f5958b;

    /* renamed from: c */
    private int f5959c;

    public C1131b() {
        this(32);
    }

    public C1131b(int i) {
        this.f5957a = new byte[i];
        this.f5958b = 0;
        this.f5959c = -1;
    }

    /* renamed from: a */
    private void m19819a(long j, int i) {
        long j2 = 1 << i;
        if (j < 0 || j > j2) {
            C1037c.m20337g("Outputer", j + " out of range for " + i + " bit value max:" + j2);
        }
    }

    /* renamed from: c */
    private void m19811c(int i) {
        byte[] bArr = this.f5957a;
        int length = bArr.length;
        int i2 = this.f5958b;
        if (length - i2 < i) {
            int length2 = bArr.length * 2;
            if (length2 < i2 + i) {
                length2 = i2 + i;
            }
            byte[] bArr2 = new byte[length2];
            System.arraycopy(this.f5957a, 0, bArr2, 0, this.f5958b);
            this.f5957a = bArr2;
        }
    }

    /* renamed from: a */
    public int m19823a() {
        return this.f5958b;
    }

    /* renamed from: a */
    public void m19822a(int i) {
        m19819a(i, 8);
        m19811c(1);
        byte[] bArr = this.f5957a;
        int i2 = this.f5958b;
        this.f5958b = i2 + 1;
        bArr[i2] = (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
    }

    /* renamed from: a */
    public void m19821a(int i, int i2) {
        m19819a(i, 8);
        if (i2 <= this.f5958b - 1) {
            this.f5957a[i2] = (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            return;
        }
        throw new IllegalArgumentException("cannot write past end of data");
    }

    /* renamed from: a */
    public void m19820a(long j) {
        m19819a(j, 32);
        m19811c(4);
        byte[] bArr = this.f5957a;
        int i = this.f5958b;
        this.f5958b = i + 1;
        bArr[i] = (byte) ((j >>> 24) & 255);
        int i2 = this.f5958b;
        this.f5958b = i2 + 1;
        bArr[i2] = (byte) ((j >>> 16) & 255);
        int i3 = this.f5958b;
        this.f5958b = i3 + 1;
        bArr[i3] = (byte) ((j >>> 8) & 255);
        int i4 = this.f5958b;
        this.f5958b = i4 + 1;
        bArr[i4] = (byte) (j & 255);
    }

    /* renamed from: a */
    public void m19818a(String str) {
        byte[] j = C1189g.m19409j(str);
        m19814b(j.length);
        m19816a(j, 0, j.length);
    }

    /* renamed from: a */
    public void m19817a(byte[] bArr) {
        m19816a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public void m19816a(byte[] bArr, int i, int i2) {
        m19811c(i2);
        System.arraycopy(bArr, i, this.f5957a, this.f5958b, i2);
        this.f5958b += i2;
    }

    /* renamed from: b */
    public void m19814b(int i) {
        m19819a(i, 16);
        m19811c(2);
        byte[] bArr = this.f5957a;
        int i2 = this.f5958b;
        this.f5958b = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        int i3 = this.f5958b;
        this.f5958b = i3 + 1;
        bArr[i3] = (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
    }

    /* renamed from: b */
    public void m19813b(int i, int i2) {
        m19819a(i, 16);
        if (i2 <= this.f5958b - 2) {
            byte[] bArr = this.f5957a;
            bArr[i2] = (byte) ((i >>> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            bArr[i2 + 1] = (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            return;
        }
        throw new IllegalArgumentException("cannot write past end of data");
    }

    /* renamed from: b */
    public void m19812b(long j) {
        m19811c(8);
        byte[] bArr = this.f5957a;
        int i = this.f5958b;
        this.f5958b = i + 1;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i2 = this.f5958b;
        this.f5958b = i2 + 1;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i3 = this.f5958b;
        this.f5958b = i3 + 1;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i4 = this.f5958b;
        this.f5958b = i4 + 1;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i5 = this.f5958b;
        this.f5958b = i5 + 1;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i6 = this.f5958b;
        this.f5958b = i6 + 1;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i7 = this.f5958b;
        this.f5958b = i7 + 1;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        int i8 = this.f5958b;
        this.f5958b = i8 + 1;
        bArr[i8] = (byte) (j & 255);
    }

    /* renamed from: b */
    public byte[] m19815b() {
        int i = this.f5958b;
        byte[] bArr = new byte[i];
        System.arraycopy(this.f5957a, 0, bArr, 0, i);
        return bArr;
    }
}
