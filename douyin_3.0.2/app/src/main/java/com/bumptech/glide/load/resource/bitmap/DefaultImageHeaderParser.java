package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import com.bumptech.glide.util.C1995k;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* renamed from: b */
    static final int f12102b = 65496;

    /* renamed from: d */
    static final int f12104d = 255;

    /* renamed from: e */
    static final int f12105e = 225;

    /* renamed from: f */
    private static final String f12106f = "DfltImageHeaderParser";

    /* renamed from: g */
    private static final int f12107g = 4671814;

    /* renamed from: h */
    private static final int f12108h = -1991225785;

    /* renamed from: i */
    private static final int f12109i = 19789;

    /* renamed from: j */
    private static final int f12110j = 18761;

    /* renamed from: l */
    private static final int f12112l = 218;

    /* renamed from: m */
    private static final int f12113m = 217;

    /* renamed from: n */
    private static final int f12114n = 274;

    /* renamed from: p */
    private static final int f12116p = 1380533830;

    /* renamed from: q */
    private static final int f12117q = 1464156752;

    /* renamed from: r */
    private static final int f12118r = 1448097792;

    /* renamed from: s */
    private static final int f12119s = -256;

    /* renamed from: t */
    private static final int f12120t = 255;

    /* renamed from: u */
    private static final int f12121u = 88;

    /* renamed from: v */
    private static final int f12122v = 76;

    /* renamed from: w */
    private static final int f12123w = 16;

    /* renamed from: x */
    private static final int f12124x = 8;

    /* renamed from: k */
    private static final String f12111k = "Exif\u0000\u0000";

    /* renamed from: c */
    static final byte[] f12103c = f12111k.getBytes(Charset.forName("UTF-8"));

    /* renamed from: o */
    private static final int[] f12115o = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* renamed from: a */
    private static int m24753a(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    /* renamed from: a */
    private static boolean m24754a(int i) {
        return (i & f12102b) == f12102b || i == f12109i || i == f12110j;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo24637a(@NonNull InputStream inputStream) throws IOException {
        return m24752a(new C1921c((InputStream) C1995k.m24189a(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo24635a(@NonNull ByteBuffer byteBuffer) throws IOException {
        return m24752a(new C1919a((ByteBuffer) C1995k.m24189a(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public int mo24636a(@NonNull InputStream inputStream, @NonNull ArrayPool bVar) throws IOException {
        return m24751a(new C1921c((InputStream) C1995k.m24189a(inputStream)), (ArrayPool) C1995k.m24189a(bVar));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public int mo24634a(@NonNull ByteBuffer byteBuffer, @NonNull ArrayPool bVar) throws IOException {
        return m24751a(new C1919a((ByteBuffer) C1995k.m24189a(byteBuffer)), (ArrayPool) C1995k.m24189a(bVar));
    }

    @NonNull
    /* renamed from: a */
    private ImageHeaderParser.ImageType m24752a(Reader reader) throws IOException {
        try {
            int b = reader.mo24738b();
            if (b == f12102b) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int a = (b << 8) | reader.mo24741a();
            if (a == f12107g) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int a2 = (a << 8) | reader.mo24741a();
            if (a2 == f12108h) {
                reader.mo24740a(21L);
                try {
                    return reader.mo24741a() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (Reader.EndOfFileException unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            } else if (a2 != f12116p) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            } else {
                reader.mo24740a(4L);
                if (((reader.mo24738b() << 16) | reader.mo24738b()) != f12117q) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int b2 = (reader.mo24738b() << 16) | reader.mo24738b();
                if ((b2 & (-256)) != f12118r) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int i = b2 & 255;
                if (i == 88) {
                    reader.mo24740a(4L);
                    return (reader.mo24741a() & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                } else if (i != 76) {
                    return ImageHeaderParser.ImageType.WEBP;
                } else {
                    reader.mo24740a(4L);
                    return (reader.mo24741a() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                }
            }
        } catch (Reader.EndOfFileException unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    /* renamed from: a */
    private int m24751a(Reader reader, ArrayPool bVar) throws IOException {
        try {
            int b = reader.mo24738b();
            if (!m24754a(b)) {
                if (Log.isLoggable(f12106f, 3)) {
                    Log.d(f12106f, "Parser doesn't handle magic number: " + b);
                }
                return -1;
            }
            int b2 = m24747b(reader);
            if (b2 == -1) {
                if (Log.isLoggable(f12106f, 3)) {
                    Log.d(f12106f, "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] bArr = (byte[]) bVar.mo25093a(b2, byte[].class);
            int a = m24750a(reader, bArr, b2);
            bVar.mo25088a((ArrayPool) bArr);
            return a;
        } catch (Reader.EndOfFileException unused) {
            return -1;
        }
    }

    /* renamed from: a */
    private int m24750a(Reader reader, byte[] bArr, int i) throws IOException {
        int a = reader.mo24739a(bArr, i);
        if (a != i) {
            if (Log.isLoggable(f12106f, 3)) {
                Log.d(f12106f, "Unable to read exif segment data, length: " + i + ", actually read: " + a);
            }
            return -1;
        } else if (m24748a(bArr, i)) {
            return m24749a(new C1920b(bArr, i));
        } else {
            if (Log.isLoggable(f12106f, 3)) {
                Log.d(f12106f, "Missing jpeg exif preamble");
            }
            return -1;
        }
    }

    /* renamed from: a */
    private boolean m24748a(byte[] bArr, int i) {
        boolean z = bArr != null && i > f12103c.length;
        if (!z) {
            return z;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f12103c;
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
    private int m24747b(Reader reader) throws IOException {
        short a;
        short a2;
        int b;
        long j;
        long a3;
        do {
            if (reader.mo24741a() != 255) {
                if (Log.isLoggable(f12106f, 3)) {
                    Log.d(f12106f, "Unknown segmentId=" + ((int) a));
                }
                return -1;
            }
            a2 = reader.mo24741a();
            if (a2 == f12112l) {
                return -1;
            }
            if (a2 == f12113m) {
                if (Log.isLoggable(f12106f, 3)) {
                    Log.d(f12106f, "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            b = reader.mo24738b() - 2;
            if (a2 == f12105e) {
                return b;
            }
            j = b;
            a3 = reader.mo24740a(j);
        } while (a3 == j);
        if (Log.isLoggable(f12106f, 3)) {
            Log.d(f12106f, "Unable to skip enough data, type: " + ((int) a2) + ", wanted to skip: " + b + ", but actually skipped: " + a3);
        }
        return -1;
    }

    /* renamed from: a */
    private static int m24749a(C1920b bVar) {
        ByteOrder byteOrder;
        short b = bVar.m24742b(6);
        if (b == f12110j) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else if (b != f12109i) {
            if (Log.isLoggable(f12106f, 3)) {
                Log.d(f12106f, "Unknown endianness = " + ((int) b));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        bVar.m24743a(byteOrder);
        int a = bVar.m24745a(10) + 6;
        short b2 = bVar.m24742b(a);
        for (int i = 0; i < b2; i++) {
            int a2 = m24753a(a, i);
            short b3 = bVar.m24742b(a2);
            if (b3 == f12114n) {
                short b4 = bVar.m24742b(a2 + 2);
                if (b4 >= 1 && b4 <= 12) {
                    int a3 = bVar.m24745a(a2 + 4);
                    if (a3 >= 0) {
                        if (Log.isLoggable(f12106f, 3)) {
                            Log.d(f12106f, "Got tagIndex=" + i + " tagType=" + ((int) b3) + " formatCode=" + ((int) b4) + " componentCount=" + a3);
                        }
                        int i2 = a3 + f12115o[b4];
                        if (i2 <= 4) {
                            int i3 = a2 + 8;
                            if (i3 < 0 || i3 > bVar.m24746a()) {
                                if (Log.isLoggable(f12106f, 3)) {
                                    Log.d(f12106f, "Illegal tagValueOffset=" + i3 + " tagType=" + ((int) b3));
                                }
                            } else if (i2 >= 0 && i2 + i3 <= bVar.m24746a()) {
                                return bVar.m24742b(i3);
                            } else {
                                if (Log.isLoggable(f12106f, 3)) {
                                    Log.d(f12106f, "Illegal number of bytes for TI tag data tagType=" + ((int) b3));
                                }
                            }
                        } else if (Log.isLoggable(f12106f, 3)) {
                            Log.d(f12106f, "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) b4));
                        }
                    } else if (Log.isLoggable(f12106f, 3)) {
                        Log.d(f12106f, "Negative tiff component count");
                    }
                } else if (Log.isLoggable(f12106f, 3)) {
                    Log.d(f12106f, "Got invalid format code = " + ((int) b4));
                }
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$b */
    /* loaded from: classes.dex */
    public static final class C1920b {

        /* renamed from: a */
        private final ByteBuffer f12126a;

        C1920b(byte[] bArr, int i) {
            this.f12126a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        /* renamed from: a */
        void m24743a(ByteOrder byteOrder) {
            this.f12126a.order(byteOrder);
        }

        /* renamed from: a */
        int m24746a() {
            return this.f12126a.remaining();
        }

        /* renamed from: a */
        int m24745a(int i) {
            if (m24744a(i, 4)) {
                return this.f12126a.getInt(i);
            }
            return -1;
        }

        /* renamed from: b */
        short m24742b(int i) {
            if (m24744a(i, 2)) {
                return this.f12126a.getShort(i);
            }
            return (short) -1;
        }

        /* renamed from: a */
        private boolean m24744a(int i, int i2) {
            return this.f12126a.remaining() - i >= i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface Reader {
        /* renamed from: a */
        int mo24739a(byte[] bArr, int i) throws IOException;

        /* renamed from: a */
        long mo24740a(long j) throws IOException;

        /* renamed from: a */
        short mo24741a() throws IOException;

        /* renamed from: b */
        int mo24738b() throws IOException;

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
    private static final class C1919a implements Reader {

        /* renamed from: a */
        private final ByteBuffer f12125a;

        C1919a(ByteBuffer byteBuffer) {
            this.f12125a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public short mo24741a() throws Reader.EndOfFileException {
            if (this.f12125a.remaining() >= 1) {
                return (short) (this.f12125a.get() & 255);
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: b */
        public int mo24738b() throws Reader.EndOfFileException {
            return (mo24741a() << 8) | mo24741a();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public int mo24739a(byte[] bArr, int i) {
            int min = Math.min(i, this.f12125a.remaining());
            if (min == 0) {
                return -1;
            }
            this.f12125a.get(bArr, 0, min);
            return min;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public long mo24740a(long j) {
            int min = (int) Math.min(this.f12125a.remaining(), j);
            ByteBuffer byteBuffer = this.f12125a;
            byteBuffer.position(byteBuffer.position() + min);
            return min;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$c */
    /* loaded from: classes.dex */
    private static final class C1921c implements Reader {

        /* renamed from: a */
        private final InputStream f12127a;

        C1921c(InputStream inputStream) {
            this.f12127a = inputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public short mo24741a() throws IOException {
            int read = this.f12127a.read();
            if (read != -1) {
                return (short) read;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: b */
        public int mo24738b() throws IOException {
            return (mo24741a() << 8) | mo24741a();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public int mo24739a(byte[] bArr, int i) throws IOException {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.f12127a.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 != 0 || i3 != -1) {
                return i2;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public long mo24740a(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f12127a.skip(j2);
                if (skip > 0) {
                    j2 -= skip;
                } else if (this.f12127a.read() == -1) {
                    break;
                } else {
                    j2--;
                }
            }
            return j - j2;
        }
    }
}
