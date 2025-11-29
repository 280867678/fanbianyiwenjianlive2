package com.yalantis.ucrop.f;

import android.media.ExifInterface;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.p;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* compiled from: ImageHeaderParser.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: b  reason: collision with root package name */
    private static final String f9763b = "ImageHeaderParser";

    /* renamed from: c  reason: collision with root package name */
    public static final int f9764c = -1;

    /* renamed from: d  reason: collision with root package name */
    private static final int f9765d = 65496;
    private static final int e = 19789;
    private static final int f = 18761;
    private static final int i = 218;
    private static final int j = 217;
    private static final int k = 255;
    private static final int l = 225;
    private static final int m = 274;

    /* renamed from: a  reason: collision with root package name */
    private final b f9766a;
    private static final String g = "Exif\u0000\u0000";
    private static final byte[] h = g.getBytes(Charset.forName("UTF-8"));
    private static final int[] n = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ImageHeaderParser.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f9767a;

        public a(byte[] bArr, int i) {
            this.f9767a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        public void a(ByteOrder byteOrder) {
            this.f9767a.order(byteOrder);
        }

        public int b(int i) {
            return this.f9767a.getInt(i);
        }

        public int a() {
            return this.f9767a.remaining();
        }

        public short a(int i) {
            return this.f9767a.getShort(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ImageHeaderParser.java */
    /* loaded from: classes2.dex */
    public interface b {
        int a() throws IOException;

        int a(byte[] bArr, int i) throws IOException;

        short b() throws IOException;

        long skip(long j) throws IOException;
    }

    /* compiled from: ImageHeaderParser.java */
    /* loaded from: classes2.dex */
    private static class c implements b {

        /* renamed from: a  reason: collision with root package name */
        private final InputStream f9768a;

        public c(InputStream inputStream) {
            this.f9768a = inputStream;
        }

        @Override // com.yalantis.ucrop.f.f.b
        public int a() throws IOException {
            return ((this.f9768a.read() << 8) & p.f) | (this.f9768a.read() & 255);
        }

        @Override // com.yalantis.ucrop.f.f.b
        public short b() throws IOException {
            return (short) (this.f9768a.read() & 255);
        }

        @Override // com.yalantis.ucrop.f.f.b
        public long skip(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f9768a.skip(j2);
                if (skip <= 0) {
                    if (this.f9768a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j2 -= skip;
            }
            return j - j2;
        }

        @Override // com.yalantis.ucrop.f.f.b
        public int a(byte[] bArr, int i) throws IOException {
            int i2 = i;
            while (i2 > 0) {
                int read = this.f9768a.read(bArr, i - i2, i2);
                if (read == -1) {
                    break;
                }
                i2 -= read;
            }
            return i - i2;
        }
    }

    public f(InputStream inputStream) {
        this.f9766a = new c(inputStream);
    }

    private static int a(int i2, int i3) {
        return i2 + 2 + (i3 * 12);
    }

    private static boolean a(int i2) {
        return (i2 & f9765d) == f9765d || i2 == e || i2 == f;
    }

    private int b(byte[] bArr, int i2) throws IOException {
        int a2 = this.f9766a.a(bArr, i2);
        if (a2 != i2) {
            if (Log.isLoggable(f9763b, 3)) {
                Log.d(f9763b, "Unable to read exif segment data, length: " + i2 + ", actually read: " + a2);
            }
            return -1;
        } else if (a(bArr, i2)) {
            return a(new a(bArr, i2));
        } else {
            if (Log.isLoggable(f9763b, 3)) {
                Log.d(f9763b, "Missing jpeg exif preamble");
            }
            return -1;
        }
    }

    public int a() throws IOException {
        int a2 = this.f9766a.a();
        if (!a(a2)) {
            if (Log.isLoggable(f9763b, 3)) {
                Log.d(f9763b, "Parser doesn't handle magic number: " + a2);
            }
            return -1;
        }
        int b2 = b();
        if (b2 != -1) {
            return b(new byte[b2], b2);
        }
        if (Log.isLoggable(f9763b, 3)) {
            Log.d(f9763b, "Failed to parse exif segment length, or exif segment not found");
        }
        return -1;
    }

    private int b() throws IOException {
        short b2;
        short b3;
        int a2;
        long j2;
        long skip;
        do {
            if (this.f9766a.b() != 255) {
                if (Log.isLoggable(f9763b, 3)) {
                    Log.d(f9763b, "Unknown segmentId=" + ((int) b2));
                }
                return -1;
            }
            b3 = this.f9766a.b();
            if (b3 == i) {
                return -1;
            }
            if (b3 == j) {
                if (Log.isLoggable(f9763b, 3)) {
                    Log.d(f9763b, "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            a2 = this.f9766a.a() - 2;
            if (b3 == l) {
                return a2;
            }
            j2 = a2;
            skip = this.f9766a.skip(j2);
        } while (skip == j2);
        if (Log.isLoggable(f9763b, 3)) {
            Log.d(f9763b, "Unable to skip enough data, type: " + ((int) b3) + ", wanted to skip: " + a2 + ", but actually skipped: " + skip);
        }
        return -1;
    }

    private boolean a(byte[] bArr, int i2) {
        boolean z = bArr != null && i2 > h.length;
        if (!z) {
            return z;
        }
        int i3 = 0;
        while (true) {
            byte[] bArr2 = h;
            if (i3 >= bArr2.length) {
                return z;
            }
            if (bArr[i3] != bArr2[i3]) {
                return false;
            }
            i3++;
        }
    }

    private static int a(a aVar) {
        ByteOrder byteOrder;
        short a2 = aVar.a(6);
        if (a2 == e) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else if (a2 == f) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else {
            if (Log.isLoggable(f9763b, 3)) {
                Log.d(f9763b, "Unknown endianness = " + ((int) a2));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        aVar.a(byteOrder);
        int b2 = aVar.b(10) + 6;
        short a3 = aVar.a(b2);
        for (int i2 = 0; i2 < a3; i2++) {
            int a4 = a(b2, i2);
            short a5 = aVar.a(a4);
            if (a5 == m) {
                short a6 = aVar.a(a4 + 2);
                if (a6 >= 1 && a6 <= 12) {
                    int b3 = aVar.b(a4 + 4);
                    if (b3 >= 0) {
                        if (Log.isLoggable(f9763b, 3)) {
                            Log.d(f9763b, "Got tagIndex=" + i2 + " tagType=" + ((int) a5) + " formatCode=" + ((int) a6) + " componentCount=" + b3);
                        }
                        int i3 = b3 + n[a6];
                        if (i3 <= 4) {
                            int i4 = a4 + 8;
                            if (i4 < 0 || i4 > aVar.a()) {
                                if (Log.isLoggable(f9763b, 3)) {
                                    Log.d(f9763b, "Illegal tagValueOffset=" + i4 + " tagType=" + ((int) a5));
                                }
                            } else if (i3 >= 0 && i3 + i4 <= aVar.a()) {
                                return aVar.a(i4);
                            } else {
                                if (Log.isLoggable(f9763b, 3)) {
                                    Log.d(f9763b, "Illegal number of bytes for TI tag data tagType=" + ((int) a5));
                                }
                            }
                        } else if (Log.isLoggable(f9763b, 3)) {
                            Log.d(f9763b, "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) a6));
                        }
                    } else if (Log.isLoggable(f9763b, 3)) {
                        Log.d(f9763b, "Negative tiff component count");
                    }
                } else if (Log.isLoggable(f9763b, 3)) {
                    Log.d(f9763b, "Got invalid format code = " + ((int) a6));
                }
            }
        }
        return -1;
    }

    public static void a(ExifInterface exifInterface, int i2, int i3, String str) {
        String[] strArr = {androidx.exifinterface.media.ExifInterface.v0, androidx.exifinterface.media.ExifInterface.U, androidx.exifinterface.media.ExifInterface.n0, androidx.exifinterface.media.ExifInterface.u0, androidx.exifinterface.media.ExifInterface.P0, androidx.exifinterface.media.ExifInterface.R0, androidx.exifinterface.media.ExifInterface.D1, androidx.exifinterface.media.ExifInterface.C1, androidx.exifinterface.media.ExifInterface.a2, androidx.exifinterface.media.ExifInterface.z1, androidx.exifinterface.media.ExifInterface.y1, androidx.exifinterface.media.ExifInterface.B1, androidx.exifinterface.media.ExifInterface.A1, androidx.exifinterface.media.ExifInterface.Y1, androidx.exifinterface.media.ExifInterface.E1, androidx.exifinterface.media.ExifInterface.y0, androidx.exifinterface.media.ExifInterface.W, androidx.exifinterface.media.ExifInterface.X, androidx.exifinterface.media.ExifInterface.r0, androidx.exifinterface.media.ExifInterface.t0, androidx.exifinterface.media.ExifInterface.s0, androidx.exifinterface.media.ExifInterface.f1};
        try {
            ExifInterface exifInterface2 = new ExifInterface(str);
            for (String str2 : strArr) {
                String attribute = exifInterface.getAttribute(str2);
                if (!TextUtils.isEmpty(attribute)) {
                    exifInterface2.setAttribute(str2, attribute);
                }
            }
            exifInterface2.setAttribute(androidx.exifinterface.media.ExifInterface.x, String.valueOf(i2));
            exifInterface2.setAttribute(androidx.exifinterface.media.ExifInterface.y, String.valueOf(i3));
            exifInterface2.setAttribute(androidx.exifinterface.media.ExifInterface.C, "0");
            exifInterface2.saveAttributes();
        } catch (IOException e2) {
            Log.d(f9763b, e2.getMessage());
        }
    }
}
