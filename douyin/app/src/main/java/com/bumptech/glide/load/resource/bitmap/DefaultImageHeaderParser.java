package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.util.k;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* renamed from: b  reason: collision with root package name */
    private static final String f4064b = "DfltImageHeaderParser";

    /* renamed from: c  reason: collision with root package name */
    private static final int f4065c = 4671814;

    /* renamed from: d  reason: collision with root package name */
    private static final int f4066d = -1991225785;
    static final int e = 65496;
    private static final int f = 19789;
    private static final int g = 18761;
    private static final int j = 218;
    private static final int k = 217;
    static final int l = 255;
    static final int m = 225;
    private static final int n = 274;
    private static final int p = 1380533830;
    private static final int q = 1464156752;
    private static final int r = 1448097792;
    private static final int s = -256;
    private static final int t = 255;
    private static final int u = 88;
    private static final int v = 76;
    private static final int w = 16;
    private static final int x = 8;
    private static final String h = "Exif\u0000\u0000";
    static final byte[] i = h.getBytes(Charset.forName("UTF-8"));
    private static final int[] o = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface Reader {

        /* loaded from: classes.dex */
        public static final class EndOfFileException extends IOException {
            private static final long serialVersionUID = 1;

            EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }

        int a() throws IOException;

        int a(byte[] bArr, int i) throws IOException;

        short b() throws IOException;

        long skip(long j) throws IOException;
    }

    /* loaded from: classes.dex */
    private static final class a implements Reader {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f4067a;

        a(ByteBuffer byteBuffer) {
            this.f4067a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int a() throws Reader.EndOfFileException {
            return (b() << 8) | b();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public short b() throws Reader.EndOfFileException {
            if (this.f4067a.remaining() >= 1) {
                return (short) (this.f4067a.get() & 255);
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j) {
            int min = (int) Math.min(this.f4067a.remaining(), j);
            ByteBuffer byteBuffer = this.f4067a;
            byteBuffer.position(byteBuffer.position() + min);
            return min;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int a(byte[] bArr, int i) {
            int min = Math.min(i, this.f4067a.remaining());
            if (min == 0) {
                return -1;
            }
            this.f4067a.get(bArr, 0, min);
            return min;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f4068a;

        b(byte[] bArr, int i) {
            this.f4068a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        void a(ByteOrder byteOrder) {
            this.f4068a.order(byteOrder);
        }

        int b(int i) {
            if (a(i, 4)) {
                return this.f4068a.getInt(i);
            }
            return -1;
        }

        int a() {
            return this.f4068a.remaining();
        }

        short a(int i) {
            if (a(i, 2)) {
                return this.f4068a.getShort(i);
            }
            return (short) -1;
        }

        private boolean a(int i, int i2) {
            return this.f4068a.remaining() - i >= i2;
        }
    }

    /* loaded from: classes.dex */
    private static final class c implements Reader {

        /* renamed from: a  reason: collision with root package name */
        private final InputStream f4069a;

        c(InputStream inputStream) {
            this.f4069a = inputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int a() throws IOException {
            return (b() << 8) | b();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public short b() throws IOException {
            int read = this.f4069a.read();
            if (read != -1) {
                return (short) read;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f4069a.skip(j2);
                if (skip <= 0) {
                    if (this.f4069a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j2 -= skip;
            }
            return j - j2;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int a(byte[] bArr, int i) throws IOException {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.f4069a.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 != 0 || i3 != -1) {
                return i2;
            }
            throw new Reader.EndOfFileException();
        }
    }

    private static int a(int i2, int i3) {
        return i2 + 2 + (i3 * 12);
    }

    private static boolean a(int i2) {
        return (i2 & e) == e || i2 == f || i2 == g;
    }

    private int b(Reader reader) throws IOException {
        short b2;
        short b3;
        int a2;
        long j2;
        long skip;
        do {
            if (reader.b() != 255) {
                if (Log.isLoggable(f4064b, 3)) {
                    Log.d(f4064b, "Unknown segmentId=" + ((int) b2));
                }
                return -1;
            }
            b3 = reader.b();
            if (b3 == j) {
                return -1;
            }
            if (b3 == k) {
                if (Log.isLoggable(f4064b, 3)) {
                    Log.d(f4064b, "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            a2 = reader.a() - 2;
            if (b3 == m) {
                return a2;
            }
            j2 = a2;
            skip = reader.skip(j2);
        } while (skip == j2);
        if (Log.isLoggable(f4064b, 3)) {
            Log.d(f4064b, "Unable to skip enough data, type: " + ((int) b3) + ", wanted to skip: " + a2 + ", but actually skipped: " + skip);
        }
        return -1;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    public ImageHeaderParser.ImageType a(@NonNull InputStream inputStream) throws IOException {
        return a(new c((InputStream) k.a(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    public ImageHeaderParser.ImageType a(@NonNull ByteBuffer byteBuffer) throws IOException {
        return a(new a((ByteBuffer) k.a(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int a(@NonNull InputStream inputStream, @NonNull com.bumptech.glide.load.engine.z.b bVar) throws IOException {
        return a(new c((InputStream) k.a(inputStream)), (com.bumptech.glide.load.engine.z.b) k.a(bVar));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int a(@NonNull ByteBuffer byteBuffer, @NonNull com.bumptech.glide.load.engine.z.b bVar) throws IOException {
        return a(new a((ByteBuffer) k.a(byteBuffer)), (com.bumptech.glide.load.engine.z.b) k.a(bVar));
    }

    @NonNull
    private ImageHeaderParser.ImageType a(Reader reader) throws IOException {
        try {
            int a2 = reader.a();
            if (a2 == e) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int b2 = (a2 << 8) | reader.b();
            if (b2 == f4065c) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int b3 = (b2 << 8) | reader.b();
            if (b3 == f4066d) {
                reader.skip(21L);
                try {
                    return reader.b() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (Reader.EndOfFileException unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            } else if (b3 != p) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            } else {
                reader.skip(4L);
                if (((reader.a() << 16) | reader.a()) != q) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int a3 = (reader.a() << 16) | reader.a();
                if ((a3 & (-256)) != r) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int i2 = a3 & 255;
                if (i2 == 88) {
                    reader.skip(4L);
                    return (reader.b() & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                } else if (i2 != 76) {
                    return ImageHeaderParser.ImageType.WEBP;
                } else {
                    reader.skip(4L);
                    return (reader.b() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                }
            }
        } catch (Reader.EndOfFileException unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    private int a(Reader reader, com.bumptech.glide.load.engine.z.b bVar) throws IOException {
        try {
            int a2 = reader.a();
            if (!a(a2)) {
                if (Log.isLoggable(f4064b, 3)) {
                    Log.d(f4064b, "Parser doesn't handle magic number: " + a2);
                }
                return -1;
            }
            int b2 = b(reader);
            if (b2 == -1) {
                if (Log.isLoggable(f4064b, 3)) {
                    Log.d(f4064b, "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] bArr = (byte[]) bVar.b(b2, byte[].class);
            int a3 = a(reader, bArr, b2);
            bVar.put(bArr);
            return a3;
        } catch (Reader.EndOfFileException unused) {
            return -1;
        }
    }

    private int a(Reader reader, byte[] bArr, int i2) throws IOException {
        int a2 = reader.a(bArr, i2);
        if (a2 != i2) {
            if (Log.isLoggable(f4064b, 3)) {
                Log.d(f4064b, "Unable to read exif segment data, length: " + i2 + ", actually read: " + a2);
            }
            return -1;
        } else if (a(bArr, i2)) {
            return a(new b(bArr, i2));
        } else {
            if (Log.isLoggable(f4064b, 3)) {
                Log.d(f4064b, "Missing jpeg exif preamble");
            }
            return -1;
        }
    }

    private boolean a(byte[] bArr, int i2) {
        boolean z = bArr != null && i2 > i.length;
        if (!z) {
            return z;
        }
        int i3 = 0;
        while (true) {
            byte[] bArr2 = i;
            if (i3 >= bArr2.length) {
                return z;
            }
            if (bArr[i3] != bArr2[i3]) {
                return false;
            }
            i3++;
        }
    }

    private static int a(b bVar) {
        ByteOrder byteOrder;
        short a2 = bVar.a(6);
        if (a2 == g) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else if (a2 != f) {
            if (Log.isLoggable(f4064b, 3)) {
                Log.d(f4064b, "Unknown endianness = " + ((int) a2));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        bVar.a(byteOrder);
        int b2 = bVar.b(10) + 6;
        short a3 = bVar.a(b2);
        for (int i2 = 0; i2 < a3; i2++) {
            int a4 = a(b2, i2);
            short a5 = bVar.a(a4);
            if (a5 == n) {
                short a6 = bVar.a(a4 + 2);
                if (a6 >= 1 && a6 <= 12) {
                    int b3 = bVar.b(a4 + 4);
                    if (b3 >= 0) {
                        if (Log.isLoggable(f4064b, 3)) {
                            Log.d(f4064b, "Got tagIndex=" + i2 + " tagType=" + ((int) a5) + " formatCode=" + ((int) a6) + " componentCount=" + b3);
                        }
                        int i3 = b3 + o[a6];
                        if (i3 <= 4) {
                            int i4 = a4 + 8;
                            if (i4 < 0 || i4 > bVar.a()) {
                                if (Log.isLoggable(f4064b, 3)) {
                                    Log.d(f4064b, "Illegal tagValueOffset=" + i4 + " tagType=" + ((int) a5));
                                }
                            } else if (i3 >= 0 && i3 + i4 <= bVar.a()) {
                                return bVar.a(i4);
                            } else {
                                if (Log.isLoggable(f4064b, 3)) {
                                    Log.d(f4064b, "Illegal number of bytes for TI tag data tagType=" + ((int) a5));
                                }
                            }
                        } else if (Log.isLoggable(f4064b, 3)) {
                            Log.d(f4064b, "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) a6));
                        }
                    } else if (Log.isLoggable(f4064b, 3)) {
                        Log.d(f4064b, "Negative tiff component count");
                    }
                } else if (Log.isLoggable(f4064b, 3)) {
                    Log.d(f4064b, "Got invalid format code = " + ((int) a6));
                }
            }
        }
        return -1;
    }
}
