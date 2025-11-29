package com.yalantis.ucrop.p395n;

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
public class C7205f {

    /* renamed from: a */
    private static final byte[] f29278a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: b */
    private static final int[] f29279b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* renamed from: c */
    private final AbstractC7207b f29280c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.n.f$a */
    /* loaded from: classes2.dex */
    public static class C7206a {

        /* renamed from: a */
        private final ByteBuffer f29281a;

        public C7206a(byte[] bArr, int i) {
            this.f29281a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        /* renamed from: a */
        public short m2782a(int i) {
            return this.f29281a.getShort(i);
        }

        /* renamed from: b */
        public int m2781b(int i) {
            return this.f29281a.getInt(i);
        }

        /* renamed from: c */
        public int m2780c() {
            return this.f29281a.remaining();
        }

        /* renamed from: d */
        public void m2779d(ByteOrder byteOrder) {
            this.f29281a.order(byteOrder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.n.f$b */
    /* loaded from: classes2.dex */
    public interface AbstractC7207b {
        /* renamed from: a */
        int mo2778a();

        /* renamed from: b */
        short mo2777b();

        int read(byte[] bArr, int i);

        long skip(long j);
    }

    /* renamed from: com.yalantis.ucrop.n.f$c */
    /* loaded from: classes2.dex */
    private static class C7208c implements AbstractC7207b {

        /* renamed from: a */
        private final InputStream f29282a;

        public C7208c(InputStream inputStream) {
            this.f29282a = inputStream;
        }

        @Override // com.yalantis.ucrop.p395n.C7205f.AbstractC7207b
        /* renamed from: a */
        public int mo2778a() {
            return ((this.f29282a.read() << 8) & 65280) | (this.f29282a.read() & 255);
        }

        @Override // com.yalantis.ucrop.p395n.C7205f.AbstractC7207b
        /* renamed from: b */
        public short mo2777b() {
            return (short) (this.f29282a.read() & 255);
        }

        @Override // com.yalantis.ucrop.p395n.C7205f.AbstractC7207b
        public int read(byte[] bArr, int i) {
            int i2 = i;
            while (i2 > 0) {
                int read = this.f29282a.read(bArr, i - i2, i2);
                if (read == -1) {
                    break;
                }
                i2 -= read;
            }
            return i - i2;
        }

        @Override // com.yalantis.ucrop.p395n.C7205f.AbstractC7207b
        public long skip(long j) {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f29282a.skip(j2);
                if (skip <= 0) {
                    if (this.f29282a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j2 -= skip;
            }
            return j - j2;
        }
    }

    public C7205f(InputStream inputStream) {
        this.f29280c = new C7208c(inputStream);
    }

    /* renamed from: a */
    private static int m2790a(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    /* renamed from: b */
    public static void m2789b(ExifInterface exifInterface, int i, int i2, String str) {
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
    private static boolean m2787d(int i) {
        return (i & 65496) == 65496 || i == 19789 || i == 18761;
    }

    /* renamed from: e */
    private boolean m2786e(byte[] bArr, int i) {
        boolean z = bArr != null && i > f29278a.length;
        if (z) {
            int i2 = 0;
            while (true) {
                byte[] bArr2 = f29278a;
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
    private int m2785f() {
        short mo2777b;
        short mo2777b2;
        int mo2778a;
        long j;
        long skip;
        do {
            if (this.f29280c.mo2777b() != 255) {
                if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Unknown segmentId=" + ((int) mo2777b));
                }
                return -1;
            }
            mo2777b2 = this.f29280c.mo2777b();
            if (mo2777b2 == 218) {
                return -1;
            }
            if (mo2777b2 == 217) {
                if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            mo2778a = this.f29280c.mo2778a() - 2;
            if (mo2777b2 == 225) {
                return mo2778a;
            }
            j = mo2778a;
            skip = this.f29280c.skip(j);
        } while (skip == j);
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Unable to skip enough data, type: " + ((int) mo2777b2) + ", wanted to skip: " + mo2778a + ", but actually skipped: " + skip);
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0042  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int m2784g(C7206a c7206a) {
        ByteOrder byteOrder;
        short m2782a;
        int i;
        StringBuilder sb;
        String str;
        String sb2;
        short m2782a2 = c7206a.m2782a(6);
        if (m2782a2 != 19789) {
            if (m2782a2 == 18761) {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
                c7206a.m2779d(byteOrder);
                int m2781b = c7206a.m2781b(10) + 6;
                m2782a = c7206a.m2782a(m2781b);
                for (i = 0; i < m2782a; i++) {
                    int m2790a = m2790a(m2781b, i);
                    short m2782a3 = c7206a.m2782a(m2790a);
                    if (m2782a3 == 274) {
                        short m2782a4 = c7206a.m2782a(m2790a + 2);
                        if (m2782a4 >= 1 && m2782a4 <= 12) {
                            int m2781b2 = c7206a.m2781b(m2790a + 4);
                            if (m2781b2 >= 0) {
                                if (Log.isLoggable("ImageHeaderParser", 3)) {
                                    Log.d("ImageHeaderParser", "Got tagIndex=" + i + " tagType=" + ((int) m2782a3) + " formatCode=" + ((int) m2782a4) + " componentCount=" + m2781b2);
                                }
                                int i2 = m2781b2 + f29279b[m2782a4];
                                if (i2 <= 4) {
                                    int i3 = m2790a + 8;
                                    if (i3 < 0 || i3 > c7206a.m2780c()) {
                                        if (Log.isLoggable("ImageHeaderParser", 3)) {
                                            sb2 = "Illegal tagValueOffset=" + i3 + " tagType=" + ((int) m2782a3);
                                            Log.d("ImageHeaderParser", sb2);
                                        }
                                    } else if (i2 >= 0 && i2 + i3 <= c7206a.m2780c()) {
                                        return c7206a.m2782a(i3);
                                    } else {
                                        if (Log.isLoggable("ImageHeaderParser", 3)) {
                                            sb = new StringBuilder();
                                            sb.append("Illegal number of bytes for TI tag data tagType=");
                                            sb.append((int) m2782a3);
                                        }
                                    }
                                } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                                    sb = new StringBuilder();
                                    str = "Got byte count > 4, not orientation, continuing, formatCode=";
                                    sb.append(str);
                                    sb.append((int) m2782a4);
                                }
                            } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                                sb2 = "Negative tiff component count";
                                Log.d("ImageHeaderParser", sb2);
                            }
                        } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                            sb = new StringBuilder();
                            str = "Got invalid format code = ";
                            sb.append(str);
                            sb.append((int) m2782a4);
                        }
                        sb2 = sb.toString();
                        Log.d("ImageHeaderParser", sb2);
                    }
                }
                return -1;
            } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Unknown endianness = " + ((int) m2782a2));
            }
        }
        byteOrder = ByteOrder.BIG_ENDIAN;
        c7206a.m2779d(byteOrder);
        int m2781b3 = c7206a.m2781b(10) + 6;
        m2782a = c7206a.m2782a(m2781b3);
        while (i < m2782a) {
        }
        return -1;
    }

    /* renamed from: h */
    private int m2783h(byte[] bArr, int i) {
        int read = this.f29280c.read(bArr, i);
        if (read == i) {
            if (m2786e(bArr, i)) {
                return m2784g(new C7206a(bArr, i));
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
    public int m2788c() {
        int mo2778a = this.f29280c.mo2778a();
        if (!m2787d(mo2778a)) {
            if (Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Parser doesn't handle magic number: " + mo2778a);
            }
            return -1;
        }
        int m2785f = m2785f();
        if (m2785f != -1) {
            return m2783h(new byte[m2785f], m2785f);
        }
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
        }
        return -1;
    }
}
