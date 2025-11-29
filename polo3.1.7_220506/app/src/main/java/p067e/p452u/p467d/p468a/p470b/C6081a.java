package p067e.p452u.p467d.p468a.p470b;

import com.flurry.android.Constants;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Random;

/* renamed from: e.u.d.a.b.a */
/* loaded from: classes2.dex */
public class C6081a {

    /* renamed from: a */
    public byte[] f20409a;

    /* renamed from: b */
    public byte[] f20410b;

    /* renamed from: c */
    public byte[] f20411c;

    /* renamed from: d */
    public int f20412d;

    /* renamed from: e */
    public int f20413e;

    /* renamed from: f */
    public int f20414f;

    /* renamed from: g */
    public int f20415g;

    /* renamed from: h */
    public byte[] f20416h;

    /* renamed from: j */
    public int f20418j;

    /* renamed from: i */
    public boolean f20417i = true;

    /* renamed from: k */
    public Random f20419k = new Random();

    /* renamed from: b */
    public static long m932b(byte[] bArr, int i, int i2) {
        long j = 0;
        int i3 = i2 > 8 ? i + 8 : i2 + i;
        while (i < i3) {
            j = (j << 8) | (bArr[i] & Constants.UNKNOWN);
            i++;
        }
        return (4294967295L & j) | (j >>> 32);
    }

    /* renamed from: a */
    public final void m940a() {
        this.f20414f = 0;
        while (true) {
            int i = this.f20414f;
            if (i >= 8) {
                break;
            }
            if (this.f20417i) {
                byte[] bArr = this.f20409a;
                bArr[i] = (byte) (bArr[i] ^ this.f20410b[i]);
            } else {
                byte[] bArr2 = this.f20409a;
                bArr2[i] = (byte) (bArr2[i] ^ this.f20411c[this.f20413e + i]);
            }
            this.f20414f++;
        }
        System.arraycopy(m933b(this.f20409a), 0, this.f20411c, this.f20412d, 8);
        this.f20414f = 0;
        while (true) {
            int i2 = this.f20414f;
            if (i2 < 8) {
                byte[] bArr3 = this.f20411c;
                int i3 = this.f20412d + i2;
                bArr3[i3] = (byte) (bArr3[i3] ^ this.f20410b[i2]);
                this.f20414f = i2 + 1;
            } else {
                System.arraycopy(this.f20409a, 0, this.f20410b, 0, 8);
                int i4 = this.f20412d;
                this.f20413e = i4;
                this.f20412d = i4 + 8;
                this.f20414f = 0;
                this.f20417i = false;
                return;
            }
        }
    }

    /* renamed from: a */
    public final boolean m937a(byte[] bArr, int i, int i2) {
        this.f20414f = 0;
        while (true) {
            int i3 = this.f20414f;
            if (i3 >= 8) {
                this.f20410b = m939a(this.f20410b);
                if (this.f20410b == null) {
                    return false;
                }
                this.f20418j += 8;
                this.f20412d += 8;
                this.f20414f = 0;
                return true;
            } else if (this.f20418j + i3 >= i2) {
                return true;
            } else {
                byte[] bArr2 = this.f20410b;
                bArr2[i3] = (byte) (bArr2[i3] ^ bArr[(this.f20412d + i) + i3]);
                this.f20414f = i3 + 1;
            }
        }
    }

    /* renamed from: a */
    public final byte[] m939a(byte[] bArr) {
        return m938a(bArr, 0);
    }

    /* renamed from: a */
    public final byte[] m938a(byte[] bArr, int i) {
        try {
            long b = m932b(bArr, i, 4);
            long b2 = m932b(bArr, i + 4, 4);
            long b3 = m932b(this.f20416h, 0, 4);
            long b4 = m932b(this.f20416h, 4, 4);
            long b5 = m932b(this.f20416h, 8, 4);
            long b6 = m932b(this.f20416h, 12, 4);
            long j = 3816266640L;
            int i2 = 16;
            while (true) {
                i2--;
                if (i2 > 0) {
                    b2 = (b2 - ((((b << 4) + b5) ^ (b + j)) ^ ((b >>> 5) + b6))) & 4294967295L;
                    b = (b - ((((b2 << 4) + b3) ^ (b2 + j)) ^ ((b2 >>> 5) + b4))) & 4294967295L;
                    j = (j - 2654435769L) & 4294967295L;
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
                    DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    dataOutputStream.writeInt((int) b);
                    dataOutputStream.writeInt((int) b2);
                    dataOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
        if (r1 == 0) goto L_0x0098;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006a, code lost:
        r4 = r9.f20414f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
        if (r4 >= 8) goto L_0x0086;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
        r9.f20411c[r0] = (byte) (r13[(r9.f20413e + r11) + r4] ^ r9.f20410b[r4]);
        r0 = r0 + 1;
        r1 = r1 - 1;
        r9.f20414f = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0088, code lost:
        if (r9.f20414f != 8) goto L_0x0068;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008a, code lost:
        r9.f20413e = r9.f20412d - 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0093, code lost:
        if (m937a(r10, r11, r12) != false) goto L_0x0096;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0095, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0096, code lost:
        r13 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0098, code lost:
        r9.f20415g = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009c, code lost:
        if (r9.f20415g >= 8) goto L_0x00ca;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009e, code lost:
        r0 = r9.f20414f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a0, code lost:
        if (r0 >= 8) goto L_0x00b4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ad, code lost:
        if ((r13[(r9.f20413e + r11) + r0] ^ r9.f20410b[r0]) == 0) goto L_0x00b0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00af, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b0, code lost:
        r9.f20414f = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b6, code lost:
        if (r9.f20414f != 8) goto L_0x00c4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b8, code lost:
        r9.f20413e = r9.f20412d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c0, code lost:
        if (m937a(r10, r11, r12) != false) goto L_0x00c3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c2, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c3, code lost:
        r13 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c4, code lost:
        r9.f20415g++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cc, code lost:
        return r9.f20411c;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] m936a(byte[] bArr, int i, int i2, byte[] bArr2) {
        int i3 = 0;
        this.f20413e = 0;
        this.f20412d = 0;
        this.f20416h = bArr2;
        byte[] bArr3 = new byte[i + 8];
        if (i2 % 8 != 0 || i2 < 16) {
            return null;
        }
        this.f20410b = m938a(bArr, i);
        this.f20414f = this.f20410b[0] & 7;
        int i4 = (i2 - this.f20414f) - 10;
        if (i4 < 0) {
            return null;
        }
        for (int i5 = i; i5 < bArr3.length; i5++) {
            bArr3[i5] = 0;
        }
        this.f20411c = new byte[i4];
        this.f20413e = 0;
        this.f20412d = 8;
        this.f20418j = 8;
        this.f20414f++;
        this.f20415g = 1;
        while (true) {
            int i6 = this.f20415g;
            if (i6 <= 2) {
                int i7 = this.f20414f;
                if (i7 < 8) {
                    this.f20414f = i7 + 1;
                    this.f20415g = i6 + 1;
                }
                if (this.f20414f == 8) {
                    if (!m937a(bArr, i, i2)) {
                        return null;
                    }
                    bArr3 = bArr;
                }
            }
        }
    }

    /* renamed from: a */
    public byte[] m935a(byte[] bArr, byte[] bArr2) {
        return m931b(bArr, 0, bArr.length, bArr2);
    }

    /* renamed from: b */
    public final int m934b() {
        return this.f20419k.nextInt();
    }

    /* renamed from: b */
    public final byte[] m933b(byte[] bArr) {
        try {
            long b = m932b(bArr, 0, 4);
            long b2 = m932b(bArr, 4, 4);
            long b3 = m932b(this.f20416h, 0, 4);
            long b4 = m932b(this.f20416h, 4, 4);
            long b5 = m932b(this.f20416h, 8, 4);
            long b6 = m932b(this.f20416h, 12, 4);
            long j = 0;
            int i = 16;
            while (true) {
                i--;
                if (i > 0) {
                    j = (j + 2654435769L) & 4294967295L;
                    b = (b + ((((b2 << 4) + b3) ^ (b2 + j)) ^ ((b2 >>> 5) + b4))) & 4294967295L;
                    b2 = (b2 + ((((b << 4) + b5) ^ (b + j)) ^ ((b >>> 5) + b6))) & 4294967295L;
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
                    DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    dataOutputStream.writeInt((int) b);
                    dataOutputStream.writeInt((int) b2);
                    dataOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public final byte[] m931b(byte[] bArr, int i, int i2, byte[] bArr2) {
        int i3;
        this.f20409a = new byte[8];
        this.f20410b = new byte[8];
        this.f20414f = 1;
        this.f20415g = 0;
        this.f20413e = 0;
        this.f20412d = 0;
        this.f20416h = bArr2;
        this.f20417i = true;
        this.f20414f = (i2 + 10) % 8;
        int i4 = this.f20414f;
        if (i4 != 0) {
            this.f20414f = 8 - i4;
        }
        this.f20411c = new byte[this.f20414f + i2 + 10];
        this.f20409a[0] = (byte) ((m934b() & 248) | this.f20414f);
        int i5 = 1;
        while (true) {
            i3 = this.f20414f;
            if (i5 > i3) {
                break;
            }
            this.f20409a[i5] = (byte) (m934b() & 255);
            i5++;
        }
        this.f20414f = i3 + 1;
        for (int i6 = 0; i6 < 8; i6++) {
            this.f20410b[i6] = 0;
        }
        this.f20415g = 1;
        while (this.f20415g <= 2) {
            int i7 = this.f20414f;
            if (i7 < 8) {
                byte[] bArr3 = this.f20409a;
                this.f20414f = i7 + 1;
                bArr3[i7] = (byte) (m934b() & 255);
                this.f20415g++;
            }
            if (this.f20414f == 8) {
                m940a();
            }
        }
        while (i2 > 0) {
            int i8 = this.f20414f;
            if (i8 < 8) {
                byte[] bArr4 = this.f20409a;
                this.f20414f = i8 + 1;
                i++;
                bArr4[i8] = bArr[i];
                i2--;
            }
            if (this.f20414f == 8) {
                m940a();
            }
        }
        this.f20415g = 1;
        while (true) {
            int i9 = this.f20415g;
            if (i9 > 7) {
                return this.f20411c;
            }
            int i10 = this.f20414f;
            if (i10 < 8) {
                byte[] bArr5 = this.f20409a;
                this.f20414f = i10 + 1;
                bArr5[i10] = 0;
                this.f20415g = i9 + 1;
            }
            if (this.f20414f == 8) {
                m940a();
            }
        }
    }
}
