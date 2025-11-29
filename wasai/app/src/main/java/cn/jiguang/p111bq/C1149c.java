package cn.jiguang.p111bq;

import cn.jiguang.p097bc.C1037c;
import com.tencent.imsdk.TIMImageElem;
import java.util.Arrays;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: cn.jiguang.bq.c */
/* loaded from: classes.dex */
public class C1149c {

    /* renamed from: a */
    private byte[] f5994a = {-42, -112, -23, -2, -52, -31, 61, -73, 22, -74, 20, -62, 40, -5, 44, 5, 43, 103, -102, 118, 42, -66, 4, -61, -86, 68, 19, 38, 73, -122, 6, -103, -100, 66, 80, -12, -111, -17, -104, 122, 51, 84, 11, 67, -19, -49, -84, 98, -28, -77, 28, -87, -55, 8, -24, -107, Byte.MIN_VALUE, -33, -108, -6, 117, -113, 63, -90, 71, 7, -89, -4, -13, 115, 23, -70, -125, 89, 60, 25, -26, -123, 79, -88, 104, 107, -127, -78, 113, 100, -38, -117, -8, -21, 15, 75, 112, 86, -99, 53, 30, 36, 14, 94, 99, 88, -47, -94, 37, 34, 124, 59, 1, 33, 120, -121, -44, 0, 70, 87, -97, -45, 39, 82, 76, 54, 2, -25, -96, -60, -56, -98, -22, -65, -118, -46, 64, -57, 56, -75, -93, -9, -14, -50, -7, 97, 21, -95, -32, -82, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_ID_NOT_CONFIRMED, -92, -101, 52, 26, 85, -83, -109, 50, 48, -11, -116, -79, -29, 29, -10, -30, 46, -126, 102, -54, 96, -64, 41, 35, -85, 13, 83, 78, 111, -43, -37, 55, 69, -34, -3, -114, 47, 3, -1, 106, 114, 109, 108, SocksProxyConstants.V4_REPLY_REQUEST_REJECTED_OR_FAILED, 81, -115, 27, -81, -110, -69, -35, -68, Byte.MAX_VALUE, 17, -39, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_NO_IDENTD, 65, 31, 16, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, -40, 10, -63, 49, -120, -91, -51, 123, -67, 45, 116, -48, 18, -72, -27, -76, -80, -119, 105, -105, 74, 12, -106, 119, 126, 101, -71, -15, 9, -59, 110, -58, -124, 24, -16, 125, -20, 58, -36, 77, 32, 121, -18, 95, 62, -41, -53, 57, 72};

    /* renamed from: b */
    private int[] f5995b = {462357, 472066609, 943670861, 1415275113, 1886879365, -1936483679, -1464879427, -993275175, -521670923, -66909679, 404694573, 876298825, 1347903077, 1819507329, -2003855715, -1532251463, -1060647211, -589042959, -117504499, 337322537, 808926789, 1280531041, 1752135293, -2071227751, -1599623499, -1128019247, -656414995, -184876535, 269950501, 741554753, 1213159005, 1684763257};

    /* renamed from: a */
    private static int m19755a(char c) {
        return (byte) "0123456789abcdef".indexOf(c);
    }

    /* renamed from: a */
    private int m19754a(int i) {
        byte[] bArr = this.f5994a;
        return (bArr[i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) | ((bArr[(i >>> 24) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 24) | ((bArr[(i >>> 16) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 16) | ((bArr[(i >>> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8);
    }

    /* renamed from: a */
    private int m19753a(int i, int i2) {
        return (i >>> (32 - i2)) | (i << i2);
    }

    /* renamed from: a */
    private static void m19748a(byte[] bArr, byte[] bArr2) {
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = (byte) (bArr[i] ^ bArr2[i]);
        }
    }

    /* renamed from: a */
    public static byte[] m19752a(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        char[] charArray = str.toLowerCase().toCharArray();
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (m19755a(charArray[i2 + 1]) | (m19755a(charArray[i2]) << 4));
        }
        return bArr;
    }

    /* renamed from: a */
    private int[] m19751a(byte[] bArr) {
        int[] iArr = new int[4];
        for (int i = 0; i < 4; i++) {
            int i2 = i * 4;
            iArr[i] = (bArr[i2 + 3] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) | ((bArr[i2] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 24) | ((bArr[i2 + 1] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 16) | ((bArr[i2 + 2] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8);
        }
        return iArr;
    }

    /* renamed from: b */
    private int m19745b(int i) {
        return m19753a(i, 24) ^ (((m19753a(i, 2) ^ i) ^ m19753a(i, 10)) ^ m19753a(i, 18));
    }

    /* renamed from: b */
    private static byte[] m19744b(byte[] bArr) {
        int length = 16 - (bArr.length % 16);
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length + length);
        for (int i = 0; i < length; i++) {
            copyOf[bArr.length + i] = (byte) length;
        }
        return copyOf;
    }

    /* renamed from: c */
    private int m19741c(int i) {
        return m19753a(i, 23) ^ (m19753a(i, 13) ^ i);
    }

    /* renamed from: c */
    private static byte[] m19740c(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length - bArr[bArr.length - 1]];
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        return bArr2;
    }

    /* renamed from: a */
    public void m19746a(byte[] bArr, byte[] bArr2, int[] iArr) {
        int[] a = m19751a(bArr);
        for (int i = 0; i < 32; i += 4) {
            a[0] = a[0] ^ m19745b(m19754a(((a[1] ^ a[2]) ^ a[3]) ^ iArr[i]));
            a[1] = a[1] ^ m19745b(m19754a(((a[2] ^ a[3]) ^ a[0]) ^ iArr[i + 1]));
            a[2] = a[2] ^ m19745b(m19754a(((a[3] ^ a[0]) ^ a[1]) ^ iArr[i + 2]));
            a[3] = a[3] ^ m19745b(m19754a(((a[1] ^ a[0]) ^ a[2]) ^ iArr[i + 3]));
        }
        for (int i2 = 0; i2 < 16; i2 += 4) {
            int i3 = 3 - (i2 / 4);
            bArr2[i2] = (byte) ((a[i3] >>> 24) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            bArr2[i2 + 1] = (byte) ((a[i3] >>> 16) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            bArr2[i2 + 2] = (byte) ((a[i3] >>> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            bArr2[i2 + 3] = (byte) (a[i3] & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        }
    }

    /* renamed from: a */
    public byte[] m19750a(byte[] bArr, String str) {
        byte[] a = m19752a(str);
        String substring = str.substring(0, 16);
        C1037c.m20344c("SM4", "seed=" + str);
        return m19747a(bArr, a, substring.getBytes("utf-8"));
    }

    /* renamed from: a */
    public byte[] m19747a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        if (bArr2 == null || bArr2.length != 16) {
            throw new IllegalArgumentException("key's length should be 16");
        }
        if (!(bArr3 == null || bArr3.length == 16)) {
            bArr3 = null;
        }
        byte[] b = m19744b(bArr);
        int[] a = m19749a(bArr2, false);
        byte[] bArr4 = new byte[16];
        byte[] bArr5 = new byte[b.length];
        int i = 0;
        while (true) {
            int i2 = i + 16;
            if (i2 > b.length) {
                return bArr5;
            }
            System.arraycopy(b, i, bArr4, 0, 16);
            if (bArr3 != null) {
                m19748a(bArr4, bArr3);
            } else {
                bArr3 = new byte[16];
            }
            m19746a(bArr4, bArr3, a);
            System.arraycopy(bArr3, 0, bArr5, i, bArr3.length);
            i = i2;
        }
    }

    /* renamed from: a */
    public int[] m19749a(byte[] bArr, boolean z) {
        int[] a = m19751a(bArr);
        a[0] = a[0] ^ (-1548633402);
        a[1] = a[1] ^ 1453994832;
        a[2] = a[2] ^ 1736282519;
        a[3] = a[3] ^ (-1301273892);
        int[] iArr = new int[32];
        for (int i = 0; i < 32; i += 4) {
            int c = a[0] ^ m19741c(m19754a(((a[1] ^ a[2]) ^ a[3]) ^ this.f5995b[i]));
            a[0] = c;
            iArr[i] = c;
            int i2 = i + 1;
            int c2 = a[1] ^ m19741c(m19754a(((a[2] ^ a[3]) ^ a[0]) ^ this.f5995b[i2]));
            a[1] = c2;
            iArr[i2] = c2;
            int i3 = i + 2;
            int c3 = a[2] ^ m19741c(m19754a(((a[3] ^ a[0]) ^ a[1]) ^ this.f5995b[i3]));
            a[2] = c3;
            iArr[i3] = c3;
            int i4 = i + 3;
            int c4 = a[3] ^ m19741c(m19754a(((a[0] ^ a[1]) ^ a[2]) ^ this.f5995b[i4]));
            a[3] = c4;
            iArr[i4] = c4;
        }
        if (z) {
            for (int i5 = 0; i5 < 16; i5++) {
                int i6 = iArr[i5];
                int i7 = 31 - i5;
                iArr[i5] = iArr[i7];
                iArr[i7] = i6;
            }
        }
        return iArr;
    }

    /* renamed from: b */
    public byte[] m19743b(byte[] bArr, String str) {
        return m19742b(bArr, m19752a(str), str.substring(0, 16).getBytes("utf-8"));
    }

    /* renamed from: b */
    public byte[] m19742b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        if (bArr2 == null || bArr2.length != 16) {
            throw new IllegalArgumentException("key's length should be 16");
        }
        if (!(bArr3 == null || bArr3.length == 16)) {
            bArr3 = null;
        }
        int[] a = m19749a(bArr2, true);
        byte[] bArr4 = new byte[16];
        byte[] bArr5 = new byte[16];
        byte[] bArr6 = new byte[bArr.length];
        int i = 0;
        while (true) {
            int i2 = i + 16;
            if (i2 > bArr.length) {
                return m19740c(bArr6);
            }
            System.arraycopy(bArr, i, bArr4, 0, 16);
            m19746a(bArr4, bArr5, a);
            if (bArr3 != null) {
                m19748a(bArr5, bArr3);
            } else {
                bArr3 = new byte[16];
            }
            System.arraycopy(bArr, i, bArr3, 0, 16);
            System.arraycopy(bArr5, 0, bArr6, i, bArr5.length);
            i = i2;
        }
    }
}
