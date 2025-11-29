package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import com.bumptech.glide.util.C2280k;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* renamed from: b */
    static final int f13846b = 65496;

    /* renamed from: d */
    static final int f13848d = 255;

    /* renamed from: e */
    static final int f13849e = 225;

    /* renamed from: f */
    private static final String f13850f = "DfltImageHeaderParser";

    /* renamed from: g */
    private static final int f13851g = 4671814;

    /* renamed from: h */
    private static final int f13852h = -1991225785;

    /* renamed from: i */
    private static final int f13853i = 19789;

    /* renamed from: j */
    private static final int f13854j = 18761;

    /* renamed from: l */
    private static final int f13856l = 218;

    /* renamed from: m */
    private static final int f13857m = 217;

    /* renamed from: n */
    private static final int f13858n = 274;

    /* renamed from: p */
    private static final int f13860p = 1380533830;

    /* renamed from: q */
    private static final int f13861q = 1464156752;

    /* renamed from: r */
    private static final int f13862r = 1448097792;

    /* renamed from: s */
    private static final int f13863s = -256;

    /* renamed from: t */
    private static final int f13864t = 255;

    /* renamed from: u */
    private static final int f13865u = 88;

    /* renamed from: v */
    private static final int f13866v = 76;

    /* renamed from: w */
    private static final int f13867w = 16;

    /* renamed from: x */
    private static final int f13868x = 8;

    /* renamed from: k */
    private static final String f13855k = "Exif\u0000\u0000";

    /* renamed from: c */
    static final byte[] f13847c = f13855k.getBytes(Charset.forName("UTF-8"));

    /* renamed from: o */
    private static final int[] f13859o = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* renamed from: a */
    private static int m27886a(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    /* renamed from: a */
    private static boolean m27887a(int i) {
        return (i & f13846b) == f13846b || i == f13853i || i == f13854j;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo27770a(@NonNull InputStream inputStream) throws IOException {
        return m27885a(new C2206c((InputStream) C2280k.m27322a(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo27768a(@NonNull ByteBuffer byteBuffer) throws IOException {
        return m27885a(new C2204a((ByteBuffer) C2280k.m27322a(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public int mo27769a(@NonNull InputStream inputStream, @NonNull ArrayPool bVar) throws IOException {
        return m27884a(new C2206c((InputStream) C2280k.m27322a(inputStream)), (ArrayPool) C2280k.m27322a(bVar));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public int mo27767a(@NonNull ByteBuffer byteBuffer, @NonNull ArrayPool bVar) throws IOException {
        return m27884a(new C2204a((ByteBuffer) C2280k.m27322a(byteBuffer)), (ArrayPool) C2280k.m27322a(bVar));
    }

    @NonNull
    /* renamed from: a */
    private ImageHeaderParser.ImageType m27885a(Reader reader) throws IOException {
        try {
            int b = reader.mo27871b();
            if (b == f13846b) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int a = (b << 8) | reader.mo27874a();
            if (a == f13851g) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int a2 = (a << 8) | reader.mo27874a();
            if (a2 == f13852h) {
                reader.mo27873a(21L);
                try {
                    return reader.mo27874a() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (Reader.EndOfFileException unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            } else if (a2 != f13860p) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            } else {
                reader.mo27873a(4L);
                if (((reader.mo27871b() << 16) | reader.mo27871b()) != f13861q) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int b2 = (reader.mo27871b() << 16) | reader.mo27871b();
                if ((b2 & (-256)) != f13862r) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int i = b2 & 255;
                if (i == 88) {
                    reader.mo27873a(4L);
                    return (reader.mo27874a() & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                } else if (i != 76) {
                    return ImageHeaderParser.ImageType.WEBP;
                } else {
                    reader.mo27873a(4L);
                    return (reader.mo27874a() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                }
            }
        } catch (Reader.EndOfFileException unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    /* renamed from: a */
    private int m27884a(Reader reader, ArrayPool bVar) throws IOException {
        try {
            int b = reader.mo27871b();
            if (!m27887a(b)) {
                if (Log.isLoggable(f13850f, 3)) {
                    Log.d(f13850f, "Parser doesn't handle magic number: " + b);
                }
                return -1;
            }
            int b2 = m27880b(reader);
            if (b2 == -1) {
                if (Log.isLoggable(f13850f, 3)) {
                    Log.d(f13850f, "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] bArr = (byte[]) bVar.mo28226a(b2, byte[].class);
            int a = m27883a(reader, bArr, b2);
            bVar.mo28221a((ArrayPool) bArr);
            return a;
        } catch (Reader.EndOfFileException unused) {
            return -1;
        }
    }

    /* renamed from: a */
    private int m27883a(Reader reader, byte[] bArr, int i) throws IOException {
        int a = reader.mo27872a(bArr, i);
        if (a != i) {
            if (Log.isLoggable(f13850f, 3)) {
                Log.d(f13850f, "Unable to read exif segment data, length: " + i + ", actually read: " + a);
            }
            return -1;
        } else if (m27881a(bArr, i)) {
            return m27882a(new C2205b(bArr, i));
        } else {
            if (Log.isLoggable(f13850f, 3)) {
                Log.d(f13850f, "Missing jpeg exif preamble");
            }
            return -1;
        }
    }

    /* renamed from: a */
    private boolean m27881a(byte[] bArr, int i) {
        boolean z = bArr != null && i > f13847c.length;
        if (!z) {
            return z;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f13847c;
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
    private int m27880b(Reader reader) throws IOException {
        short a;
        short a2;
        int b;
        long j;
        long a3;
        do {
            if (reader.mo27874a() != 255) {
                if (Log.isLoggable(f13850f, 3)) {
                    Log.d(f13850f, "Unknown segmentId=" + ((int) a));
                }
                return -1;
            }
            a2 = reader.mo27874a();
            if (a2 == f13856l) {
                return -1;
            }
            if (a2 == f13857m) {
                if (Log.isLoggable(f13850f, 3)) {
                    Log.d(f13850f, "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            b = reader.mo27871b() - 2;
            if (a2 == f13849e) {
                return b;
            }
            j = b;
            a3 = reader.mo27873a(j);
        } while (a3 == j);
        if (Log.isLoggable(f13850f, 3)) {
            Log.d(f13850f, "Unable to skip enough data, type: " + ((int) a2) + ", wanted to skip: " + b + ", but actually skipped: " + a3);
        }
        return -1;
    }

    /* renamed from: a */
    private static int m27882a(C2205b bVar) {
        ByteOrder byteOrder;
        short b = bVar.m27875b(6);
        if (b == f13854j) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else if (b != f13853i) {
            if (Log.isLoggable(f13850f, 3)) {
                Log.d(f13850f, "Unknown endianness = " + ((int) b));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        bVar.m27876a(byteOrder);
        int a = bVar.m27878a(10) + 6;
        short b2 = bVar.m27875b(a);
        for (int i = 0; i < b2; i++) {
            int a2 = m27886a(a, i);
            short b3 = bVar.m27875b(a2);
            if (b3 == f13858n) {
                short b4 = bVar.m27875b(a2 + 2);
                if (b4 >= 1 && b4 <= 12) {
                    int a3 = bVar.m27878a(a2 + 4);
                    if (a3 >= 0) {
                        if (Log.isLoggable(f13850f, 3)) {
                            Log.d(f13850f, "Got tagIndex=" + i + " tagType=" + ((int) b3) + " formatCode=" + ((int) b4) + " componentCount=" + a3);
                        }
                        int i2 = a3 + f13859o[b4];
                        if (i2 <= 4) {
                            int i3 = a2 + 8;
                            if (i3 < 0 || i3 > bVar.m27879a()) {
                                if (Log.isLoggable(f13850f, 3)) {
                                    Log.d(f13850f, "Illegal tagValueOffset=" + i3 + " tagType=" + ((int) b3));
                                }
                            } else if (i2 >= 0 && i2 + i3 <= bVar.m27879a()) {
                                return bVar.m27875b(i3);
                            } else {
                                if (Log.isLoggable(f13850f, 3)) {
                                    Log.d(f13850f, "Illegal number of bytes for TI tag data tagType=" + ((int) b3));
                                }
                            }
                        } else if (Log.isLoggable(f13850f, 3)) {
                            Log.d(f13850f, "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) b4));
                        }
                    } else if (Log.isLoggable(f13850f, 3)) {
                        Log.d(f13850f, "Negative tiff component count");
                    }
                } else if (Log.isLoggable(f13850f, 3)) {
                    Log.d(f13850f, "Got invalid format code = " + ((int) b4));
                }
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$b */
    /* loaded from: classes.dex */
    public static final class C2205b {

        /* renamed from: a */
        private final ByteBuffer f13870a;

        C2205b(byte[] bArr, int i) {
            this.f13870a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        /* renamed from: a */
        void m27876a(ByteOrder byteOrder) {
            this.f13870a.order(byteOrder);
        }

        /* renamed from: a */
        int m27879a() {
            return this.f13870a.remaining();
        }

        /* renamed from: a */
        int m27878a(int i) {
            if (m27877a(i, 4)) {
                return this.f13870a.getInt(i);
            }
            return -1;
        }

        /* renamed from: b */
        short m27875b(int i) {
            if (m27877a(i, 2)) {
                return this.f13870a.getShort(i);
            }
            return (short) -1;
        }

        /* renamed from: a */
        private boolean m27877a(int i, int i2) {
            return this.f13870a.remaining() - i >= i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface Reader {
        /* renamed from: a */
        int mo27872a(byte[] bArr, int i) throws IOException;

        /* renamed from: a */
        long mo27873a(long j) throws IOException;

        /* renamed from: a */
        short mo27874a() throws IOException;

        /* renamed from: b */
        int mo27871b() throws IOException;

        /* loaded from: classes.dex */
        public static final class EndOfFileException extends IOException {
            private static final long serialVersionUID = 1;

            EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$a */
    /* loaded from: classes.dex */
    private static final class C2204a implements Reader {

        /* renamed from: a */
        private final ByteBuffer f13869a;

        C2204a(ByteBuffer byteBuffer) {
            this.f13869a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public short mo27874a() throws Reader.EndOfFileException {
            if (this.f13869a.remaining() >= 1) {
                return (short) (this.f13869a.get() & 255);
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: b */
        public int mo27871b() throws Reader.EndOfFileException {
            return (mo27874a() << 8) | mo27874a();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public int mo27872a(byte[] bArr, int i) {
            int min = Math.min(i, this.f13869a.remaining());
            if (min == 0) {
                return -1;
            }
            this.f13869a.get(bArr, 0, min);
            return min;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public long mo27873a(long j) {
            int min = (int) Math.min(this.f13869a.remaining(), j);
            ByteBuffer byteBuffer = this.f13869a;
            byteBuffer.position(byteBuffer.position() + min);
            return min;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$c */
    /* loaded from: classes.dex */
    private static final class C2206c implements Reader {

        /* renamed from: a */
        private final InputStream f13871a;

        C2206c(InputStream inputStream) {
            this.f13871a = inputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public short mo27874a() throws IOException {
            int read = this.f13871a.read();
            if (read != -1) {
                return (short) read;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: b */
        public int mo27871b() throws IOException {
            return (mo27874a() << 8) | mo27874a();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public int mo27872a(byte[] bArr, int i) throws IOException {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.f13871a.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 != 0 || i3 != -1) {
                return i2;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public long mo27873a(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f13871a.skip(j2);
                if (skip > 0) {
                    j2 -= skip;
                } else if (this.f13871a.read() == -1) {
                    break;
                } else {
                    j2--;
                }
            }
            return j - j2;
        }
    }
}
