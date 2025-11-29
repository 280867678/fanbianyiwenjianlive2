package cn.jpush.android.p138aa;

import cn.jpush.android.helper.Logger;
import com.tencent.imsdk.TIMImageElem;
import java.math.BigInteger;

/* renamed from: cn.jpush.android.aa.e */
/* loaded from: classes.dex */
public class C1306e {

    /* renamed from: d */
    private static final BigInteger f6466d = BigInteger.ONE.shiftLeft(64);

    /* renamed from: a */
    private byte[] f6467a;

    /* renamed from: b */
    private int f6468b;

    /* renamed from: c */
    private int f6469c;

    public C1306e() {
        this(32);
    }

    public C1306e(int i) {
        this.f6467a = new byte[i];
        this.f6468b = 0;
        this.f6469c = -1;
    }

    /* renamed from: a */
    private void m18766a(long j, int i) {
        long j2 = 1 << i;
        if (j < 0 || j > j2) {
            Logger.m18388w("OutputDataUtil", j + " out of range for " + i + " bit value max:" + j2);
        }
    }

    /* renamed from: c */
    private void m18761c(int i) {
        byte[] bArr = this.f6467a;
        int length = bArr.length;
        int i2 = this.f6468b;
        if (length - i2 < i) {
            int length2 = bArr.length * 2;
            if (length2 < i2 + i) {
                length2 = i2 + i;
            }
            byte[] bArr2 = new byte[length2];
            System.arraycopy(this.f6467a, 0, bArr2, 0, this.f6468b);
            this.f6467a = bArr2;
        }
    }

    /* renamed from: a */
    public void m18768a(int i) {
        m18766a(i, 8);
        m18761c(1);
        byte[] bArr = this.f6467a;
        int i2 = this.f6468b;
        this.f6468b = i2 + 1;
        bArr[i2] = (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
    }

    /* renamed from: a */
    public void m18767a(long j) {
        m18761c(8);
        byte[] bArr = this.f6467a;
        int i = this.f6468b;
        this.f6468b = i + 1;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i2 = this.f6468b;
        this.f6468b = i2 + 1;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i3 = this.f6468b;
        this.f6468b = i3 + 1;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i4 = this.f6468b;
        this.f6468b = i4 + 1;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i5 = this.f6468b;
        this.f6468b = i5 + 1;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i6 = this.f6468b;
        this.f6468b = i6 + 1;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i7 = this.f6468b;
        this.f6468b = i7 + 1;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        int i8 = this.f6468b;
        this.f6468b = i8 + 1;
        bArr[i8] = (byte) (j & 255);
    }

    /* renamed from: a */
    public void m18765a(String str) {
        byte[] b = C1304c.m18774b(str);
        m18762b(b.length);
        m18763a(b, 0, b.length);
    }

    /* renamed from: a */
    public void m18764a(byte[] bArr) {
        m18762b(bArr.length);
        m18763a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public void m18763a(byte[] bArr, int i, int i2) {
        m18761c(i2);
        System.arraycopy(bArr, i, this.f6467a, this.f6468b, i2);
        this.f6468b += i2;
    }

    /* renamed from: a */
    public byte[] m18769a() {
        int i = this.f6468b;
        byte[] bArr = new byte[i];
        System.arraycopy(this.f6467a, 0, bArr, 0, i);
        return bArr;
    }

    /* renamed from: b */
    public void m18762b(int i) {
        m18766a(i, 16);
        m18761c(2);
        byte[] bArr = this.f6467a;
        int i2 = this.f6468b;
        this.f6468b = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        int i3 = this.f6468b;
        this.f6468b = i3 + 1;
        bArr[i3] = (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
    }
}
