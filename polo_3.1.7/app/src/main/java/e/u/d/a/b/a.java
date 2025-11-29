package e.u.d.a.b;

import com.flurry.android.Constants;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Random;

/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f14148a;

    /* renamed from: b  reason: collision with root package name */
    public byte[] f14149b;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f14150c;

    /* renamed from: d  reason: collision with root package name */
    public int f14151d;

    /* renamed from: e  reason: collision with root package name */
    public int f14152e;

    /* renamed from: f  reason: collision with root package name */
    public int f14153f;

    /* renamed from: g  reason: collision with root package name */
    public int f14154g;

    /* renamed from: h  reason: collision with root package name */
    public byte[] f14155h;
    public int j;

    /* renamed from: i  reason: collision with root package name */
    public boolean f14156i = true;
    public Random k = new Random();

    public static long b(byte[] bArr, int i2, int i3) {
        long j = 0;
        int i4 = i3 > 8 ? i2 + 8 : i3 + i2;
        while (i2 < i4) {
            j = (j << 8) | (bArr[i2] & Constants.UNKNOWN);
            i2++;
        }
        return (4294967295L & j) | (j >>> 32);
    }

    public final void a() {
        this.f14153f = 0;
        while (true) {
            int i2 = this.f14153f;
            if (i2 >= 8) {
                break;
            }
            if (this.f14156i) {
                byte[] bArr = this.f14148a;
                bArr[i2] = (byte) (bArr[i2] ^ this.f14149b[i2]);
            } else {
                byte[] bArr2 = this.f14148a;
                bArr2[i2] = (byte) (bArr2[i2] ^ this.f14150c[this.f14152e + i2]);
            }
            this.f14153f++;
        }
        System.arraycopy(b(this.f14148a), 0, this.f14150c, this.f14151d, 8);
        this.f14153f = 0;
        while (true) {
            int i3 = this.f14153f;
            if (i3 < 8) {
                byte[] bArr3 = this.f14150c;
                int i4 = this.f14151d + i3;
                bArr3[i4] = (byte) (bArr3[i4] ^ this.f14149b[i3]);
                this.f14153f = i3 + 1;
            } else {
                System.arraycopy(this.f14148a, 0, this.f14149b, 0, 8);
                int i5 = this.f14151d;
                this.f14152e = i5;
                this.f14151d = i5 + 8;
                this.f14153f = 0;
                this.f14156i = false;
                return;
            }
        }
    }

    public final boolean a(byte[] bArr, int i2, int i3) {
        this.f14153f = 0;
        while (true) {
            int i4 = this.f14153f;
            if (i4 >= 8) {
                this.f14149b = a(this.f14149b);
                if (this.f14149b == null) {
                    return false;
                }
                this.j += 8;
                this.f14151d += 8;
                this.f14153f = 0;
                return true;
            } else if (this.j + i4 >= i3) {
                return true;
            } else {
                byte[] bArr2 = this.f14149b;
                bArr2[i4] = (byte) (bArr2[i4] ^ bArr[(this.f14151d + i2) + i4]);
                this.f14153f = i4 + 1;
            }
        }
    }

    public final byte[] a(byte[] bArr) {
        return a(bArr, 0);
    }

    public final byte[] a(byte[] bArr, int i2) {
        try {
            long b2 = b(bArr, i2, 4);
            long b3 = b(bArr, i2 + 4, 4);
            long b4 = b(this.f14155h, 0, 4);
            long b5 = b(this.f14155h, 4, 4);
            long b6 = b(this.f14155h, 8, 4);
            long b7 = b(this.f14155h, 12, 4);
            long j = 3816266640L;
            int i3 = 16;
            while (true) {
                i3--;
                if (i3 > 0) {
                    b3 = (b3 - ((((b2 << 4) + b6) ^ (b2 + j)) ^ ((b2 >>> 5) + b7))) & 4294967295L;
                    b2 = (b2 - ((((b3 << 4) + b4) ^ (b3 + j)) ^ ((b3 >>> 5) + b5))) & 4294967295L;
                    j = (j - 2654435769L) & 4294967295L;
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
                    DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    dataOutputStream.writeInt((int) b2);
                    dataOutputStream.writeInt((int) b3);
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
        r4 = r9.f14153f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
        if (r4 >= 8) goto L_0x0086;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
        r9.f14150c[r0] = (byte) (r13[(r9.f14152e + r11) + r4] ^ r9.f14149b[r4]);
        r0 = r0 + 1;
        r1 = r1 - 1;
        r9.f14153f = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0088, code lost:
        if (r9.f14153f != 8) goto L_0x0068;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008a, code lost:
        r9.f14152e = r9.f14151d - 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0093, code lost:
        if (a(r10, r11, r12) != false) goto L_0x0096;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0095, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0096, code lost:
        r13 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0098, code lost:
        r9.f14154g = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009c, code lost:
        if (r9.f14154g >= 8) goto L_0x00ca;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009e, code lost:
        r0 = r9.f14153f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a0, code lost:
        if (r0 >= 8) goto L_0x00b4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ad, code lost:
        if ((r13[(r9.f14152e + r11) + r0] ^ r9.f14149b[r0]) == 0) goto L_0x00b0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00af, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b0, code lost:
        r9.f14153f = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b6, code lost:
        if (r9.f14153f != 8) goto L_0x00c4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b8, code lost:
        r9.f14152e = r9.f14151d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c0, code lost:
        if (a(r10, r11, r12) != false) goto L_0x00c3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c2, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c3, code lost:
        r13 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c4, code lost:
        r9.f14154g++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cc, code lost:
        return r9.f14150c;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] a(byte[] r10, int r11, int r12, byte[] r13) {
        /*
            Method dump skipped, instructions count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.u.d.a.b.a.a(byte[], int, int, byte[]):byte[]");
    }

    public byte[] a(byte[] bArr, byte[] bArr2) {
        return b(bArr, 0, bArr.length, bArr2);
    }

    public final int b() {
        return this.k.nextInt();
    }

    public final byte[] b(byte[] bArr) {
        try {
            long b2 = b(bArr, 0, 4);
            long b3 = b(bArr, 4, 4);
            long b4 = b(this.f14155h, 0, 4);
            long b5 = b(this.f14155h, 4, 4);
            long b6 = b(this.f14155h, 8, 4);
            long b7 = b(this.f14155h, 12, 4);
            long j = 0;
            int i2 = 16;
            while (true) {
                i2--;
                if (i2 > 0) {
                    j = (j + 2654435769L) & 4294967295L;
                    b2 = (b2 + ((((b3 << 4) + b4) ^ (b3 + j)) ^ ((b3 >>> 5) + b5))) & 4294967295L;
                    b3 = (b3 + ((((b2 << 4) + b6) ^ (b2 + j)) ^ ((b2 >>> 5) + b7))) & 4294967295L;
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8);
                    DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    dataOutputStream.writeInt((int) b2);
                    dataOutputStream.writeInt((int) b3);
                    dataOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public final byte[] b(byte[] bArr, int i2, int i3, byte[] bArr2) {
        int i4;
        this.f14148a = new byte[8];
        this.f14149b = new byte[8];
        this.f14153f = 1;
        this.f14154g = 0;
        this.f14152e = 0;
        this.f14151d = 0;
        this.f14155h = bArr2;
        this.f14156i = true;
        this.f14153f = (i3 + 10) % 8;
        int i5 = this.f14153f;
        if (i5 != 0) {
            this.f14153f = 8 - i5;
        }
        this.f14150c = new byte[this.f14153f + i3 + 10];
        this.f14148a[0] = (byte) ((b() & 248) | this.f14153f);
        int i6 = 1;
        while (true) {
            i4 = this.f14153f;
            if (i6 > i4) {
                break;
            }
            this.f14148a[i6] = (byte) (b() & 255);
            i6++;
        }
        this.f14153f = i4 + 1;
        for (int i7 = 0; i7 < 8; i7++) {
            this.f14149b[i7] = 0;
        }
        this.f14154g = 1;
        while (this.f14154g <= 2) {
            int i8 = this.f14153f;
            if (i8 < 8) {
                byte[] bArr3 = this.f14148a;
                this.f14153f = i8 + 1;
                bArr3[i8] = (byte) (b() & 255);
                this.f14154g++;
            }
            if (this.f14153f == 8) {
                a();
            }
        }
        while (i3 > 0) {
            int i9 = this.f14153f;
            if (i9 < 8) {
                byte[] bArr4 = this.f14148a;
                this.f14153f = i9 + 1;
                i2++;
                bArr4[i9] = bArr[i2];
                i3--;
            }
            if (this.f14153f == 8) {
                a();
            }
        }
        this.f14154g = 1;
        while (true) {
            int i10 = this.f14154g;
            if (i10 > 7) {
                return this.f14150c;
            }
            int i11 = this.f14153f;
            if (i11 < 8) {
                byte[] bArr5 = this.f14148a;
                this.f14153f = i11 + 1;
                bArr5[i11] = 0;
                this.f14154g = i10 + 1;
            }
            if (this.f14153f == 8) {
                a();
            }
        }
    }
}
