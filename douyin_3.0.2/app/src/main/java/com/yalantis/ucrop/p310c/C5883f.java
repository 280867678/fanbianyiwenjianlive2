package com.yalantis.ucrop.p310c;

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
public class C5883f {

    /* renamed from: a */
    public static final int f31395a = -1;

    /* renamed from: b */
    private static final String f31396b = "ImageHeaderParser";

    /* renamed from: c */
    private static final int f31397c = 65496;

    /* renamed from: d */
    private static final int f31398d = 19789;

    /* renamed from: e */
    private static final int f31399e = 18761;

    /* renamed from: h */
    private static final int f31402h = 218;

    /* renamed from: i */
    private static final int f31403i = 217;

    /* renamed from: j */
    private static final int f31404j = 255;

    /* renamed from: k */
    private static final int f31405k = 225;

    /* renamed from: l */
    private static final int f31406l = 274;

    /* renamed from: n */
    private final AbstractC5885b f31408n;

    /* renamed from: f */
    private static final String f31400f = "Exif\u0000\u0000";

    /* renamed from: g */
    private static final byte[] f31401g = f31400f.getBytes(Charset.forName("UTF-8"));

    /* renamed from: m */
    private static final int[] f31407m = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ImageHeaderParser.java */
    /* renamed from: com.yalantis.ucrop.c.f$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5885b {
        /* renamed from: a */
        int mo4201a() throws IOException;

        /* renamed from: a */
        int mo4199a(byte[] bArr, int i) throws IOException;

        /* renamed from: a */
        long mo4200a(long j) throws IOException;

        /* renamed from: b */
        short mo4198b() throws IOException;
    }

    /* renamed from: a */
    private static int m4211a(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    /* renamed from: a */
    private static boolean m4212a(int i) {
        return (i & f31397c) == f31397c || i == f31398d || i == f31399e;
    }

    public C5883f(InputStream inputStream) {
        this.f31408n = new C5886c(inputStream);
    }

    /* renamed from: a */
    public int m4213a() throws IOException {
        int a = this.f31408n.mo4201a();
        if (!m4212a(a)) {
            if (Log.isLoggable(f31396b, 3)) {
                Log.d(f31396b, "Parser doesn't handle magic number: " + a);
            }
            return -1;
        }
        int b = m4207b();
        if (b != -1) {
            return m4208a(new byte[b], b);
        }
        if (Log.isLoggable(f31396b, 3)) {
            Log.d(f31396b, "Failed to parse exif segment length, or exif segment not found");
        }
        return -1;
    }

    /* renamed from: a */
    private int m4208a(byte[] bArr, int i) throws IOException {
        int a = this.f31408n.mo4199a(bArr, i);
        if (a != i) {
            if (Log.isLoggable(f31396b, 3)) {
                Log.d(f31396b, "Unable to read exif segment data, length: " + i + ", actually read: " + a);
            }
            return -1;
        } else if (m4206b(bArr, i)) {
            return m4209a(new C5884a(bArr, i));
        } else {
            if (Log.isLoggable(f31396b, 3)) {
                Log.d(f31396b, "Missing jpeg exif preamble");
            }
            return -1;
        }
    }

    /* renamed from: b */
    private boolean m4206b(byte[] bArr, int i) {
        boolean z = bArr != null && i > f31401g.length;
        if (!z) {
            return z;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f31401g;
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
    private int m4207b() throws IOException {
        short b;
        short b2;
        int a;
        long j;
        long a2;
        do {
            if (this.f31408n.mo4198b() != 255) {
                if (Log.isLoggable(f31396b, 3)) {
                    Log.d(f31396b, "Unknown segmentId=" + ((int) b));
                }
                return -1;
            }
            b2 = this.f31408n.mo4198b();
            if (b2 == f31402h) {
                return -1;
            }
            if (b2 == f31403i) {
                if (Log.isLoggable(f31396b, 3)) {
                    Log.d(f31396b, "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            a = this.f31408n.mo4201a() - 2;
            if (b2 == f31405k) {
                return a;
            }
            j = a;
            a2 = this.f31408n.mo4200a(j);
        } while (a2 == j);
        if (Log.isLoggable(f31396b, 3)) {
            Log.d(f31396b, "Unable to skip enough data, type: " + ((int) b2) + ", wanted to skip: " + a + ", but actually skipped: " + a2);
        }
        return -1;
    }

    /* renamed from: a */
    private static int m4209a(C5884a aVar) {
        ByteOrder byteOrder;
        short b = aVar.m4202b(6);
        if (b == f31398d) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else if (b == f31399e) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else {
            if (Log.isLoggable(f31396b, 3)) {
                Log.d(f31396b, "Unknown endianness = " + ((int) b));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        aVar.m4203a(byteOrder);
        int a = aVar.m4204a(10) + 6;
        short b2 = aVar.m4202b(a);
        for (int i = 0; i < b2; i++) {
            int a2 = m4211a(a, i);
            short b3 = aVar.m4202b(a2);
            if (b3 == f31406l) {
                short b4 = aVar.m4202b(a2 + 2);
                if (b4 >= 1 && b4 <= 12) {
                    int a3 = aVar.m4204a(a2 + 4);
                    if (a3 >= 0) {
                        if (Log.isLoggable(f31396b, 3)) {
                            Log.d(f31396b, "Got tagIndex=" + i + " tagType=" + ((int) b3) + " formatCode=" + ((int) b4) + " componentCount=" + a3);
                        }
                        int i2 = a3 + f31407m[b4];
                        if (i2 <= 4) {
                            int i3 = a2 + 8;
                            if (i3 < 0 || i3 > aVar.m4205a()) {
                                if (Log.isLoggable(f31396b, 3)) {
                                    Log.d(f31396b, "Illegal tagValueOffset=" + i3 + " tagType=" + ((int) b3));
                                }
                            } else if (i2 >= 0 && i2 + i3 <= aVar.m4205a()) {
                                return aVar.m4202b(i3);
                            } else {
                                if (Log.isLoggable(f31396b, 3)) {
                                    Log.d(f31396b, "Illegal number of bytes for TI tag data tagType=" + ((int) b3));
                                }
                            }
                        } else if (Log.isLoggable(f31396b, 3)) {
                            Log.d(f31396b, "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) b4));
                        }
                    } else if (Log.isLoggable(f31396b, 3)) {
                        Log.d(f31396b, "Negative tiff component count");
                    }
                } else if (Log.isLoggable(f31396b, 3)) {
                    Log.d(f31396b, "Got invalid format code = " + ((int) b4));
                }
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ImageHeaderParser.java */
    /* renamed from: com.yalantis.ucrop.c.f$a */
    /* loaded from: classes2.dex */
    public static class C5884a {

        /* renamed from: a */
        private final ByteBuffer f31409a;

        public C5884a(byte[] bArr, int i) {
            this.f31409a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        /* renamed from: a */
        public void m4203a(ByteOrder byteOrder) {
            this.f31409a.order(byteOrder);
        }

        /* renamed from: a */
        public int m4205a() {
            return this.f31409a.remaining();
        }

        /* renamed from: a */
        public int m4204a(int i) {
            return this.f31409a.getInt(i);
        }

        /* renamed from: b */
        public short m4202b(int i) {
            return this.f31409a.getShort(i);
        }
    }

    /* compiled from: ImageHeaderParser.java */
    /* renamed from: com.yalantis.ucrop.c.f$c */
    /* loaded from: classes2.dex */
    private static class C5886c implements AbstractC5885b {

        /* renamed from: a */
        private final InputStream f31410a;

        public C5886c(InputStream inputStream) {
            this.f31410a = inputStream;
        }

        @Override // com.yalantis.ucrop.p310c.C5883f.AbstractC5885b
        /* renamed from: a */
        public int mo4201a() throws IOException {
            return ((this.f31410a.read() << 8) & MotionEventCompat.f4142f) | (this.f31410a.read() & 255);
        }

        @Override // com.yalantis.ucrop.p310c.C5883f.AbstractC5885b
        /* renamed from: b */
        public short mo4198b() throws IOException {
            return (short) (this.f31410a.read() & 255);
        }

        @Override // com.yalantis.ucrop.p310c.C5883f.AbstractC5885b
        /* renamed from: a */
        public long mo4200a(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f31410a.skip(j2);
                if (skip > 0) {
                    j2 -= skip;
                } else if (this.f31410a.read() == -1) {
                    break;
                } else {
                    j2--;
                }
            }
            return j - j2;
        }

        @Override // com.yalantis.ucrop.p310c.C5883f.AbstractC5885b
        /* renamed from: a */
        public int mo4199a(byte[] bArr, int i) throws IOException {
            int i2 = i;
            while (i2 > 0) {
                int read = this.f31410a.read(bArr, i - i2, i2);
                if (read == -1) {
                    break;
                }
                i2 -= read;
            }
            return i - i2;
        }
    }

    /* renamed from: a */
    public static void m4210a(ExifInterface exifInterface, int i, int i2, String str) {
        String[] strArr = {androidx.exifinterface.media.ExifInterface.f4492V, androidx.exifinterface.media.ExifInterface.f4882x, androidx.exifinterface.media.ExifInterface.f4487Q, androidx.exifinterface.media.ExifInterface.f4491U, androidx.exifinterface.media.ExifInterface.f4539ap, androidx.exifinterface.media.ExifInterface.f4541ar, androidx.exifinterface.media.ExifInterface.f4579bc, androidx.exifinterface.media.ExifInterface.f4578bb, androidx.exifinterface.media.ExifInterface.f4602bz, androidx.exifinterface.media.ExifInterface.f4522aY, androidx.exifinterface.media.ExifInterface.f4521aX, androidx.exifinterface.media.ExifInterface.f4577ba, androidx.exifinterface.media.ExifInterface.f4523aZ, androidx.exifinterface.media.ExifInterface.f4600bx, androidx.exifinterface.media.ExifInterface.f4580bd, androidx.exifinterface.media.ExifInterface.f4495Y, androidx.exifinterface.media.ExifInterface.f4884z, androidx.exifinterface.media.ExifInterface.f4471A, androidx.exifinterface.media.ExifInterface.f4488R, androidx.exifinterface.media.ExifInterface.f4490T, androidx.exifinterface.media.ExifInterface.f4489S, androidx.exifinterface.media.ExifInterface.f4503aF};
        try {
            ExifInterface exifInterface2 = new ExifInterface(str);
            for (String str2 : strArr) {
                String attribute = exifInterface.getAttribute(str2);
                if (!TextUtils.isEmpty(attribute)) {
                    exifInterface2.setAttribute(str2, attribute);
                }
            }
            exifInterface2.setAttribute(androidx.exifinterface.media.ExifInterface.f4497a, String.valueOf(i));
            exifInterface2.setAttribute(androidx.exifinterface.media.ExifInterface.f4550b, String.valueOf(i2));
            exifInterface2.setAttribute(androidx.exifinterface.media.ExifInterface.f4762f, "0");
            exifInterface2.saveAttributes();
        } catch (IOException e) {
            Log.d(f31396b, e.getMessage());
        }
    }
}
