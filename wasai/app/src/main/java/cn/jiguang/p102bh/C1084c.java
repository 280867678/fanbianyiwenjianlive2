package cn.jiguang.p102bh;

import com.tencent.imsdk.TIMImageElem;

/* renamed from: cn.jiguang.bh.c */
/* loaded from: classes.dex */
public class C1084c {

    /* renamed from: a */
    private byte[] f5747a;

    /* renamed from: b */
    private int f5748b;

    /* renamed from: c */
    private int f5749c;

    public C1084c() {
        this(32);
    }

    public C1084c(int i) {
        this.f5747a = new byte[i];
        this.f5748b = 0;
        this.f5749c = -1;
    }

    /* renamed from: a */
    private void m20112a(long j, int i) {
        long j2 = 1 << i;
        if (j < 0 || j > j2) {
            throw new IllegalArgumentException(j + " out of range for " + i + " bit value");
        }
    }

    /* renamed from: d */
    private void m20106d(int i) {
        byte[] bArr = this.f5747a;
        int length = bArr.length;
        int i2 = this.f5748b;
        if (length - i2 < i) {
            int length2 = bArr.length * 2;
            if (length2 < i2 + i) {
                length2 = i2 + i;
            }
            byte[] bArr2 = new byte[length2];
            System.arraycopy(this.f5747a, 0, bArr2, 0, this.f5748b);
            this.f5747a = bArr2;
        }
    }

    /* renamed from: a */
    public int m20116a() {
        return this.f5748b;
    }

    /* renamed from: a */
    public void m20115a(int i) {
        if (i <= this.f5748b) {
            this.f5748b = i;
            return;
        }
        throw new IllegalArgumentException("cannot jump past end of data");
    }

    /* renamed from: a */
    public void m20114a(int i, int i2) {
        m20112a(i, 16);
        if (i2 <= this.f5748b - 2) {
            byte[] bArr = this.f5747a;
            bArr[i2] = (byte) ((i >>> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            bArr[i2 + 1] = (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            return;
        }
        throw new IllegalArgumentException("cannot write past end of data");
    }

    /* renamed from: a */
    public void m20113a(long j) {
        m20112a(j, 32);
        m20106d(4);
        byte[] bArr = this.f5747a;
        int i = this.f5748b;
        this.f5748b = i + 1;
        bArr[i] = (byte) ((j >>> 24) & 255);
        int i2 = this.f5748b;
        this.f5748b = i2 + 1;
        bArr[i2] = (byte) ((j >>> 16) & 255);
        int i3 = this.f5748b;
        this.f5748b = i3 + 1;
        bArr[i3] = (byte) ((j >>> 8) & 255);
        int i4 = this.f5748b;
        this.f5748b = i4 + 1;
        bArr[i4] = (byte) (j & 255);
    }

    /* renamed from: a */
    public void m20111a(byte[] bArr) {
        m20110a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public void m20110a(byte[] bArr, int i, int i2) {
        m20106d(i2);
        System.arraycopy(bArr, i, this.f5747a, this.f5748b, i2);
        this.f5748b += i2;
    }

    /* renamed from: b */
    public void m20108b(int i) {
        m20112a(i, 8);
        m20106d(1);
        byte[] bArr = this.f5747a;
        int i2 = this.f5748b;
        this.f5748b = i2 + 1;
        bArr[i2] = (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
    }

    /* renamed from: b */
    public byte[] m20109b() {
        int i = this.f5748b;
        byte[] bArr = new byte[i];
        System.arraycopy(this.f5747a, 0, bArr, 0, i);
        return bArr;
    }

    /* renamed from: c */
    public void m20107c(int i) {
        m20112a(i, 16);
        m20106d(2);
        byte[] bArr = this.f5747a;
        int i2 = this.f5748b;
        this.f5748b = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        int i3 = this.f5748b;
        this.f5748b = i3 + 1;
        bArr[i3] = (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
    }
}
