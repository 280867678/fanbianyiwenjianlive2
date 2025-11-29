package com.yalantis.ucrop.p390n;

import android.media.ExifInterface;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* renamed from: com.yalantis.ucrop.n.f */
/* loaded from: classes2.dex */
public class C6863f {

    /* renamed from: a */
    private static final byte[] f28520a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: b */
    private static final int[] f28521b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* renamed from: c */
    private final AbstractC6865b f28522c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.n.f$a */
    /* loaded from: classes2.dex */
    public static class C6864a {

        /* renamed from: a */
        private final ByteBuffer f28523a;

        public C6864a(byte[] bArr, int i) {
            this.f28523a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        /* renamed from: a */
        public short m2653a(int i) {
            return this.f28523a.getShort(i);
        }

        /* renamed from: b */
        public int m2652b(int i) {
            return this.f28523a.getInt(i);
        }

        /* renamed from: c */
        public int m2651c() {
            return this.f28523a.remaining();
        }

        /* renamed from: d */
        public void m2650d(ByteOrder byteOrder) {
            this.f28523a.order(byteOrder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.n.f$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6865b {
        /* renamed from: a */
        int mo2649a();

        /* renamed from: b */
        short mo2648b();

        int read(byte[] bArr, int i);

        long skip(long j);
    }

    /* renamed from: com.yalantis.ucrop.n.f$c */
    /* loaded from: classes2.dex */
    private static class C6866c implements AbstractC6865b {

        /* renamed from: a */
        private final InputStream f28524a;

        public C6866c(InputStream inputStream) {
            this.f28524a = inputStream;
        }

        @Override // com.yalantis.ucrop.p390n.C6863f.AbstractC6865b
        /* renamed from: a */
        public int mo2649a() {
            return ((this.f28524a.read() << 8) & 65280) | (this.f28524a.read() & 255);
        }

        @Override // com.yalantis.ucrop.p390n.C6863f.AbstractC6865b
        /* renamed from: b */
        public short mo2648b() {
            return (short) (this.f28524a.read() & 255);
        }

        @Override // com.yalantis.ucrop.p390n.C6863f.AbstractC6865b
        public int read(byte[] bArr, int i) {
            int i2 = i;
            while (i2 > 0) {
                int read = this.f28524a.read(bArr, i - i2, i2);
                if (read == -1) {
                    break;
                }
                i2 -= read;
            }
            return i - i2;
        }

        @Override // com.yalantis.ucrop.p390n.C6863f.AbstractC6865b
        public long skip(long j) {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f28524a.skip(j2);
                if (skip <= 0) {
                    if (this.f28524a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j2 -= skip;
            }
            return j - j2;
        }
    }

    public C6863f(InputStream inputStream) {
        this.f28522c = new C6866c(inputStream);
    }

    /* renamed from: a */
    private static int m2661a(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    /* renamed from: b */
    public static void m2660b(ExifInterface exifInterface, int i, int i2, String str) {
        String[] strArr = {"FNumber", "DateTime", "DateTimeDigitized", "ExposureTime", "Flash", "FocalLength", "GPSAltitude", "GPSAltitudeRef", "GPSDateStamp", "GPSLatitude", "GPSLatitudeRef", "GPSLongitude", "GPSLongitudeRef", "GPSProcessingMethod", "GPSTimeStamp", "ISOSpeedRatings", "Make", "Model", "SubSecTime", "SubSecTimeDigitized", "SubSecTimeOriginal", "WhiteBalance"};
        try {
            ExifInterface exifInterface2 = new ExifInterface(str);
            for (int i3 = 0; i3 < 22; i3++) {
                String str2 = strArr[i3];
                String attribute = exifInterface.getAttribute(str2);
                if (!TextUtils.isEmpty(attribute)) {
                    exifInterface2.setAttribute(str2, attribute);
                }
            }
            exifInterface2.setAttribute("ImageWidth", String.valueOf(i));
            exifInterface2.setAttribute("ImageLength", String.valueOf(i2));
            exifInterface2.setAttribute("Orientation", "0");
            exifInterface2.saveAttributes();
        } catch (IOException e) {
            Log.d("ImageHeaderParser", e.getMessage());
        }
    }

    /* renamed from: d */
    private static boolean m2658d(int i) {
        return (i & 65496) == 65496 || i == 19789 || i == 18761;
    }

    /* renamed from: e */
    private boolean m2657e(byte[] bArr, int i) {
        boolean z = bArr != null && i > f28520a.length;
        if (z) {
            int i2 = 0;
            while (true) {
                byte[] bArr2 = f28520a;
                if (i2 >= bArr2.length) {
                    break;
                } else if (bArr[i2] != bArr2[i2]) {
                    return false;
                } else {
                    i2++;
                }
            }
        }
        return z;
    }

    /* renamed from: f */
    private int m2656f() {
        short mo2648b;
        short mo2648b2;
        int mo2649a;
        long j;
        long skip;
        do {
            if (this.f28522c.mo2648b() != 255) {
                if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Unknown segmentId=" + ((int) mo2648b));
                }
                return -1;
            }
            mo2648b2 = this.f28522c.mo2648b();
            if (mo2648b2 == 218) {
                return -1;
            }
            if (mo2648b2 == 217) {
                if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            mo2649a = this.f28522c.mo2649a() - 2;
            if (mo2648b2 == 225) {
                return mo2649a;
            }
            j = mo2649a;
            skip = this.f28522c.skip(j);
        } while (skip == j);
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Unable to skip enough data, type: " + ((int) mo2648b2) + ", wanted to skip: " + mo2649a + ", but actually skipped: " + skip);
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0042  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int m2655g(C6864a c6864a) {
        ByteOrder byteOrder;
        short m2653a;
        int i;
        StringBuilder sb;
        String str;
        String sb2;
        short m2653a2 = c6864a.m2653a(6);
        if (m2653a2 != 19789) {
            if (m2653a2 == 18761) {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
                c6864a.m2650d(byteOrder);
                int m2652b = c6864a.m2652b(10) + 6;
                m2653a = c6864a.m2653a(m2652b);
                for (i = 0; i < m2653a; i++) {
                    int m2661a = m2661a(m2652b, i);
                    short m2653a3 = c6864a.m2653a(m2661a);
                    if (m2653a3 == 274) {
                        short m2653a4 = c6864a.m2653a(m2661a + 2);
                        if (m2653a4 >= 1 && m2653a4 <= 12) {
                            int m2652b2 = c6864a.m2652b(m2661a + 4);
                            if (m2652b2 >= 0) {
                                if (Log.isLoggable("ImageHeaderParser", 3)) {
                                    Log.d("ImageHeaderParser", "Got tagIndex=" + i + " tagType=" + ((int) m2653a3) + " formatCode=" + ((int) m2653a4) + " componentCount=" + m2652b2);
                                }
                                int i2 = m2652b2 + f28521b[m2653a4];
                                if (i2 <= 4) {
                                    int i3 = m2661a + 8;
                                    if (i3 < 0 || i3 > c6864a.m2651c()) {
                                        if (Log.isLoggable("ImageHeaderParser", 3)) {
                                            sb2 = "Illegal tagValueOffset=" + i3 + " tagType=" + ((int) m2653a3);
                                            Log.d("ImageHeaderParser", sb2);
                                        }
                                    } else if (i2 >= 0 && i2 + i3 <= c6864a.m2651c()) {
                                        return c6864a.m2653a(i3);
                                    } else {
                                        if (Log.isLoggable("ImageHeaderParser", 3)) {
                                            sb = new StringBuilder();
                                            sb.append("Illegal number of bytes for TI tag data tagType=");
                                            sb.append((int) m2653a3);
                                        }
                                    }
                                } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                                    sb = new StringBuilder();
                                    str = "Got byte count > 4, not orientation, continuing, formatCode=";
                                    sb.append(str);
                                    sb.append((int) m2653a4);
                                }
                            } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                                sb2 = "Negative tiff component count";
                                Log.d("ImageHeaderParser", sb2);
                            }
                        } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                            sb = new StringBuilder();
                            str = "Got invalid format code = ";
                            sb.append(str);
                            sb.append((int) m2653a4);
                        }
                        sb2 = sb.toString();
                        Log.d("ImageHeaderParser", sb2);
                    }
                }
                return -1;
            } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Unknown endianness = " + ((int) m2653a2));
            }
        }
        byteOrder = ByteOrder.BIG_ENDIAN;
        c6864a.m2650d(byteOrder);
        int m2652b3 = c6864a.m2652b(10) + 6;
        m2653a = c6864a.m2653a(m2652b3);
        while (i < m2653a) {
        }
        return -1;
    }

    /* renamed from: h */
    private int m2654h(byte[] bArr, int i) {
        int read = this.f28522c.read(bArr, i);
        if (read == i) {
            if (m2657e(bArr, i)) {
                return m2655g(new C6864a(bArr, i));
            }
            if (Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Unable to read exif segment data, length: " + i + ", actually read: " + read);
        }
        return -1;
    }

    /* renamed from: c */
    public int m2659c() {
        int mo2649a = this.f28522c.mo2649a();
        if (!m2658d(mo2649a)) {
            if (Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Parser doesn't handle magic number: " + mo2649a);
            }
            return -1;
        }
        int m2656f = m2656f();
        if (m2656f != -1) {
            return m2654h(new byte[m2656f], m2656f);
        }
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
        }
        return -1;
    }
}
