package com.yalantis.ucrop.p339c;

import android.media.ExifInterface;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* compiled from: ImageHeaderParser.java */
/* renamed from: com.yalantis.ucrop.c.f */
/* loaded from: classes2.dex */
public class C6953f {

    /* renamed from: a */
    public static final int f35021a = -1;

    /* renamed from: b */
    private static final String f35022b = "ImageHeaderParser";

    /* renamed from: c */
    private static final int f35023c = 65496;

    /* renamed from: d */
    private static final int f35024d = 19789;

    /* renamed from: e */
    private static final int f35025e = 18761;

    /* renamed from: h */
    private static final int f35028h = 218;

    /* renamed from: i */
    private static final int f35029i = 217;

    /* renamed from: j */
    private static final int f35030j = 255;

    /* renamed from: k */
    private static final int f35031k = 225;

    /* renamed from: l */
    private static final int f35032l = 274;

    /* renamed from: n */
    private final AbstractC6955b f35034n;

    /* renamed from: f */
    private static final String f35026f = "Exif\u0000\u0000";

    /* renamed from: g */
    private static final byte[] f35027g = f35026f.getBytes(Charset.forName("UTF-8"));

    /* renamed from: m */
    private static final int[] f35033m = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ImageHeaderParser.java */
    /* renamed from: com.yalantis.ucrop.c.f$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6955b {
        /* renamed from: a */
        int mo4128a() throws IOException;

        /* renamed from: a */
        int mo4126a(byte[] bArr, int i) throws IOException;

        /* renamed from: a */
        long mo4127a(long j) throws IOException;

        /* renamed from: b */
        short mo4125b() throws IOException;
    }

    /* renamed from: a */
    private static int m4138a(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    /* renamed from: a */
    private static boolean m4139a(int i) {
        return (i & f35023c) == f35023c || i == f35024d || i == f35025e;
    }

    public C6953f(InputStream inputStream) {
        this.f35034n = new C6956c(inputStream);
    }

    /* renamed from: a */
    public int m4140a() throws IOException {
        int a = this.f35034n.mo4128a();
        if (!m4139a(a)) {
            if (Log.isLoggable(f35022b, 3)) {
                Log.d(f35022b, "Parser doesn't handle magic number: " + a);
            }
            return -1;
        }
        int b = m4134b();
        if (b != -1) {
            return m4135a(new byte[b], b);
        }
        if (Log.isLoggable(f35022b, 3)) {
            Log.d(f35022b, "Failed to parse exif segment length, or exif segment not found");
        }
        return -1;
    }

    /* renamed from: a */
    private int m4135a(byte[] bArr, int i) throws IOException {
        int a = this.f35034n.mo4126a(bArr, i);
        if (a != i) {
            if (Log.isLoggable(f35022b, 3)) {
                Log.d(f35022b, "Unable to read exif segment data, length: " + i + ", actually read: " + a);
            }
            return -1;
        } else if (m4133b(bArr, i)) {
            return m4136a(new C6954a(bArr, i));
        } else {
            if (Log.isLoggable(f35022b, 3)) {
                Log.d(f35022b, "Missing jpeg exif preamble");
            }
            return -1;
        }
    }

    /* renamed from: b */
    private boolean m4133b(byte[] bArr, int i) {
        boolean z = bArr != null && i > f35027g.length;
        if (!z) {
            return z;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f35027g;
            if (i2 >= bArr2.length) {
                return z;
            }
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }

    /* renamed from: b */
    private int m4134b() throws IOException {
        short b;
        short b2;
        int a;
        long j;
        long a2;
        do {
            if (this.f35034n.mo4125b() != 255) {
                if (Log.isLoggable(f35022b, 3)) {
                    Log.d(f35022b, "Unknown segmentId=" + ((int) b));
                }
                return -1;
            }
            b2 = this.f35034n.mo4125b();
            if (b2 == f35028h) {
                return -1;
            }
            if (b2 == f35029i) {
                if (Log.isLoggable(f35022b, 3)) {
                    Log.d(f35022b, "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            a = this.f35034n.mo4128a() - 2;
            if (b2 == f35031k) {
                return a;
            }
            j = a;
            a2 = this.f35034n.mo4127a(j);
        } while (a2 == j);
        if (Log.isLoggable(f35022b, 3)) {
            Log.d(f35022b, "Unable to skip enough data, type: " + ((int) b2) + ", wanted to skip: " + a + ", but actually skipped: " + a2);
        }
        return -1;
    }

    /* renamed from: a */
    private static int m4136a(C6954a aVar) {
        ByteOrder byteOrder;
        short b = aVar.m4129b(6);
        if (b == f35024d) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else if (b == f35025e) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else {
            if (Log.isLoggable(f35022b, 3)) {
                Log.d(f35022b, "Unknown endianness = " + ((int) b));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        aVar.m4130a(byteOrder);
        int a = aVar.m4131a(10) + 6;
        short b2 = aVar.m4129b(a);
        for (int i = 0; i < b2; i++) {
            int a2 = m4138a(a, i);
            short b3 = aVar.m4129b(a2);
            if (b3 == f35032l) {
                short b4 = aVar.m4129b(a2 + 2);
                if (b4 >= 1 && b4 <= 12) {
                    int a3 = aVar.m4131a(a2 + 4);
                    if (a3 >= 0) {
                        if (Log.isLoggable(f35022b, 3)) {
                            Log.d(f35022b, "Got tagIndex=" + i + " tagType=" + ((int) b3) + " formatCode=" + ((int) b4) + " componentCount=" + a3);
                        }
                        int i2 = a3 + f35033m[b4];
                        if (i2 <= 4) {
                            int i3 = a2 + 8;
                            if (i3 < 0 || i3 > aVar.m4132a()) {
                                if (Log.isLoggable(f35022b, 3)) {
                                    Log.d(f35022b, "Illegal tagValueOffset=" + i3 + " tagType=" + ((int) b3));
                                }
                            } else if (i2 >= 0 && i2 + i3 <= aVar.m4132a()) {
                                return aVar.m4129b(i3);
                            } else {
                                if (Log.isLoggable(f35022b, 3)) {
                                    Log.d(f35022b, "Illegal number of bytes for TI tag data tagType=" + ((int) b3));
                                }
                            }
                        } else if (Log.isLoggable(f35022b, 3)) {
                            Log.d(f35022b, "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) b4));
                        }
                    } else if (Log.isLoggable(f35022b, 3)) {
                        Log.d(f35022b, "Negative tiff component count");
                    }
                } else if (Log.isLoggable(f35022b, 3)) {
                    Log.d(f35022b, "Got invalid format code = " + ((int) b4));
                }
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ImageHeaderParser.java */
    /* renamed from: com.yalantis.ucrop.c.f$a */
    /* loaded from: classes2.dex */
    public static class C6954a {

        /* renamed from: a */
        private final ByteBuffer f35035a;

        public C6954a(byte[] bArr, int i) {
            this.f35035a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        /* renamed from: a */
        public void m4130a(ByteOrder byteOrder) {
            this.f35035a.order(byteOrder);
        }

        /* renamed from: a */
        public int m4132a() {
            return this.f35035a.remaining();
        }

        /* renamed from: a */
        public int m4131a(int i) {
            return this.f35035a.getInt(i);
        }

        /* renamed from: b */
        public short m4129b(int i) {
            return this.f35035a.getShort(i);
        }
    }

    /* compiled from: ImageHeaderParser.java */
    /* renamed from: com.yalantis.ucrop.c.f$c */
    /* loaded from: classes2.dex */
    private static class C6956c implements AbstractC6955b {

        /* renamed from: a */
        private final InputStream f35036a;

        public C6956c(InputStream inputStream) {
            this.f35036a = inputStream;
        }

        @Override // com.yalantis.ucrop.p339c.C6953f.AbstractC6955b
        /* renamed from: a */
        public int mo4128a() throws IOException {
            return ((this.f35036a.read() << 8) & MotionEventCompat.f5570f) | (this.f35036a.read() & 255);
        }

        @Override // com.yalantis.ucrop.p339c.C6953f.AbstractC6955b
        /* renamed from: b */
        public short mo4125b() throws IOException {
            return (short) (this.f35036a.read() & 255);
        }

        @Override // com.yalantis.ucrop.p339c.C6953f.AbstractC6955b
        /* renamed from: a */
        public long mo4127a(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f35036a.skip(j2);
                if (skip > 0) {
                    j2 -= skip;
                } else if (this.f35036a.read() == -1) {
                    break;
                } else {
                    j2--;
                }
            }
            return j - j2;
        }

        @Override // com.yalantis.ucrop.p339c.C6953f.AbstractC6955b
        /* renamed from: a */
        public int mo4126a(byte[] bArr, int i) throws IOException {
            int i2 = i;
            while (i2 > 0) {
                int read = this.f35036a.read(bArr, i - i2, i2);
                if (read == -1) {
                    break;
                }
                i2 -= read;
            }
            return i - i2;
        }
    }

    /* renamed from: a */
    public static void m4137a(ExifInterface exifInterface, int i, int i2, String str) {
        String[] strArr = {androidx.exifinterface.media.ExifInterface.f5900Y, androidx.exifinterface.media.ExifInterface.f6320x, androidx.exifinterface.media.ExifInterface.f5892Q, androidx.exifinterface.media.ExifInterface.f5899X, androidx.exifinterface.media.ExifInterface.f5947as, androidx.exifinterface.media.ExifInterface.f5949au, androidx.exifinterface.media.ExifInterface.f5988bg, androidx.exifinterface.media.ExifInterface.f5987bf, androidx.exifinterface.media.ExifInterface.f5959bD, androidx.exifinterface.media.ExifInterface.f5984bc, androidx.exifinterface.media.ExifInterface.f5983bb, androidx.exifinterface.media.ExifInterface.f5986be, androidx.exifinterface.media.ExifInterface.f5985bd, androidx.exifinterface.media.ExifInterface.f5957bB, androidx.exifinterface.media.ExifInterface.f5989bh, androidx.exifinterface.media.ExifInterface.f5930ab, androidx.exifinterface.media.ExifInterface.f6322z, androidx.exifinterface.media.ExifInterface.f5876A, androidx.exifinterface.media.ExifInterface.f5896U, androidx.exifinterface.media.ExifInterface.f5898W, androidx.exifinterface.media.ExifInterface.f5897V, androidx.exifinterface.media.ExifInterface.f5911aI};
        try {
            ExifInterface exifInterface2 = new ExifInterface(str);
            for (String str2 : strArr) {
                String attribute = exifInterface.getAttribute(str2);
                if (!TextUtils.isEmpty(attribute)) {
                    exifInterface2.setAttribute(str2, attribute);
                }
            }
            exifInterface2.setAttribute(androidx.exifinterface.media.ExifInterface.f5902a, String.valueOf(i));
            exifInterface2.setAttribute(androidx.exifinterface.media.ExifInterface.f5955b, String.valueOf(i2));
            exifInterface2.setAttribute(androidx.exifinterface.media.ExifInterface.f6167f, "0");
            exifInterface2.saveAttributes();
        } catch (IOException e) {
            Log.d(f35022b, e.getMessage());
        }
    }
}
