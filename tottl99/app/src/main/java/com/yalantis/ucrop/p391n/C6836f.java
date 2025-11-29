package com.yalantis.ucrop.p391n;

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
public class C6836f {

    /* renamed from: a */
    private static final byte[] f25671a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: b */
    private static final int[] f25672b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* renamed from: c */
    private final AbstractC6838b f25673c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.n.f$a */
    /* loaded from: classes2.dex */
    public static class C6837a {

        /* renamed from: a */
        private final ByteBuffer f25674a;

        public C6837a(byte[] bArr, int i) {
            this.f25674a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        /* renamed from: a */
        public short mo24400a(int i) {
            return this.f25674a.getShort(i);
        }

        /* renamed from: b */
        public int mo24401b(int i) {
            return this.f25674a.getInt(i);
        }

        /* renamed from: c */
        public int mo24402c() {
            return this.f25674a.remaining();
        }

        /* renamed from: d */
        public void mo24403d(ByteOrder byteOrder) {
            this.f25674a.order(byteOrder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yalantis.ucrop.n.f$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6838b {
        /* renamed from: a */
        int mo24404a();

        /* renamed from: b */
        short mo24405b();

        int read(byte[] bArr, int i);

        long skip(long j);
    }

    /* renamed from: com.yalantis.ucrop.n.f$c */
    /* loaded from: classes2.dex */
    private static class C6839c implements AbstractC6838b {

        /* renamed from: a */
        private final InputStream f25675a;

        public C6839c(InputStream inputStream) {
            this.f25675a = inputStream;
        }

        @Override // com.yalantis.ucrop.p391n.C6836f.AbstractC6838b
        /* renamed from: a */
        public int mo24404a() {
            return ((this.f25675a.read() << 8) & 65280) | (this.f25675a.read() & 255);
        }

        @Override // com.yalantis.ucrop.p391n.C6836f.AbstractC6838b
        /* renamed from: b */
        public short mo24405b() {
            return (short) (this.f25675a.read() & 255);
        }

        @Override // com.yalantis.ucrop.p391n.C6836f.AbstractC6838b
        public int read(byte[] bArr, int i) {
            int i2 = i;
            while (i2 > 0) {
                int read = this.f25675a.read(bArr, i - i2, i2);
                if (read == -1) {
                    break;
                }
                i2 -= read;
            }
            return i - i2;
        }

        @Override // com.yalantis.ucrop.p391n.C6836f.AbstractC6838b
        public long skip(long j) {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f25675a.skip(j2);
                if (skip <= 0) {
                    if (this.f25675a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j2 -= skip;
            }
            return j - j2;
        }
    }

    public C6836f(InputStream inputStream) {
        this.f25673c = new C6839c(inputStream);
    }

    /* renamed from: a */
    private static int m29682a(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    /* renamed from: b */
    public static void m29683b(ExifInterface exifInterface, int i, int i2, String str) {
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
    private static boolean m29684d(int i) {
        return (i & 65496) == 65496 || i == 19789 || i == 18761;
    }

    /* renamed from: e */
    private boolean m29685e(byte[] bArr, int i) {
        boolean z = bArr != null && i > f25671a.length;
        if (z) {
            int i2 = 0;
            while (true) {
                byte[] bArr2 = f25671a;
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
    private int m29686f() {
        short mo24405b;
        short mo24405b2;
        int mo24404a;
        long j;
        long skip;
        do {
            if (this.f25673c.mo24405b() != 255) {
                if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Unknown segmentId=" + ((int) mo24405b));
                }
                return -1;
            }
            mo24405b2 = this.f25673c.mo24405b();
            if (mo24405b2 == 218) {
                return -1;
            }
            if (mo24405b2 == 217) {
                if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            mo24404a = this.f25673c.mo24404a() - 2;
            if (mo24405b2 == 225) {
                return mo24404a;
            }
            j = mo24404a;
            skip = this.f25673c.skip(j);
        } while (skip == j);
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Unable to skip enough data, type: " + ((int) mo24405b2) + ", wanted to skip: " + mo24404a + ", but actually skipped: " + skip);
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0042  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int m29687g(C6837a c6837a) {
        ByteOrder byteOrder;
        short mo24400a;
        int i;
        StringBuilder sb;
        String str;
        String sb2;
        short mo24400a2 = c6837a.mo24400a(6);
        if (mo24400a2 != 19789) {
            if (mo24400a2 == 18761) {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
                c6837a.mo24403d(byteOrder);
                int mo24401b = c6837a.mo24401b(10) + 6;
                mo24400a = c6837a.mo24400a(mo24401b);
                for (i = 0; i < mo24400a; i++) {
                    int m29682a = m29682a(mo24401b, i);
                    short mo24400a3 = c6837a.mo24400a(m29682a);
                    if (mo24400a3 == 274) {
                        short mo24400a4 = c6837a.mo24400a(m29682a + 2);
                        if (mo24400a4 >= 1 && mo24400a4 <= 12) {
                            int mo24401b2 = c6837a.mo24401b(m29682a + 4);
                            if (mo24401b2 >= 0) {
                                if (Log.isLoggable("ImageHeaderParser", 3)) {
                                    Log.d("ImageHeaderParser", "Got tagIndex=" + i + " tagType=" + ((int) mo24400a3) + " formatCode=" + ((int) mo24400a4) + " componentCount=" + mo24401b2);
                                }
                                int i2 = mo24401b2 + f25672b[mo24400a4];
                                if (i2 <= 4) {
                                    int i3 = m29682a + 8;
                                    if (i3 < 0 || i3 > c6837a.mo24402c()) {
                                        if (Log.isLoggable("ImageHeaderParser", 3)) {
                                            sb2 = "Illegal tagValueOffset=" + i3 + " tagType=" + ((int) mo24400a3);
                                            Log.d("ImageHeaderParser", sb2);
                                        }
                                    } else if (i2 >= 0 && i2 + i3 <= c6837a.mo24402c()) {
                                        return c6837a.mo24400a(i3);
                                    } else {
                                        if (Log.isLoggable("ImageHeaderParser", 3)) {
                                            sb = new StringBuilder();
                                            sb.append("Illegal number of bytes for TI tag data tagType=");
                                            sb.append((int) mo24400a3);
                                        }
                                    }
                                } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                                    sb = new StringBuilder();
                                    str = "Got byte count > 4, not orientation, continuing, formatCode=";
                                    sb.append(str);
                                    sb.append((int) mo24400a4);
                                }
                            } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                                sb2 = "Negative tiff component count";
                                Log.d("ImageHeaderParser", sb2);
                            }
                        } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                            sb = new StringBuilder();
                            str = "Got invalid format code = ";
                            sb.append(str);
                            sb.append((int) mo24400a4);
                        }
                        sb2 = sb.toString();
                        Log.d("ImageHeaderParser", sb2);
                    }
                }
                return -1;
            } else if (Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Unknown endianness = " + ((int) mo24400a2));
            }
        }
        byteOrder = ByteOrder.BIG_ENDIAN;
        c6837a.mo24403d(byteOrder);
        int mo24401b3 = c6837a.mo24401b(10) + 6;
        mo24400a = c6837a.mo24400a(mo24401b3);
        while (i < mo24400a) {
        }
        return -1;
    }

    /* renamed from: h */
    private int m29688h(byte[] bArr, int i) {
        int read = this.f25673c.read(bArr, i);
        if (read == i) {
            if (m29685e(bArr, i)) {
                return m29687g(new C6837a(bArr, i));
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
    public int mo24399c() {
        int mo24404a = this.f25673c.mo24404a();
        if (!m29684d(mo24404a)) {
            if (Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Parser doesn't handle magic number: " + mo24404a);
            }
            return -1;
        }
        int m29686f = m29686f();
        if (m29686f != -1) {
            return m29688h(new byte[m29686f], m29686f);
        }
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
        }
        return -1;
    }
}
