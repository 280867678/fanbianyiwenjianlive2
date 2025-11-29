package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* renamed from: a */
    public static final byte[] f11954a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: b */
    public static final int[] f11955b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* loaded from: classes.dex */
    private static final class ByteBufferReader implements Reader {

        /* renamed from: a */
        public final ByteBuffer f11956a;

        public ByteBufferReader(ByteBuffer byteBuffer) {
            this.f11956a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public int mo32558a() throws Reader.EndOfFileException {
            return (mo32557b() << 8) | mo32557b();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: b */
        public short mo32557b() throws Reader.EndOfFileException {
            if (this.f11956a.remaining() >= 1) {
                return (short) (this.f11956a.get() & 255);
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int read(byte[] bArr, int i) {
            int min = Math.min(i, this.f11956a.remaining());
            if (min == 0) {
                return -1;
            }
            this.f11956a.get(bArr, 0, min);
            return min;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j) {
            int min = (int) Math.min(this.f11956a.remaining(), j);
            ByteBuffer byteBuffer = this.f11956a;
            byteBuffer.position(byteBuffer.position() + min);
            return min;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class RandomAccessReader {

        /* renamed from: a */
        public final ByteBuffer f11957a;

        public RandomAccessReader(byte[] bArr, int i) {
            this.f11957a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        /* renamed from: a */
        public void m32560a(ByteOrder byteOrder) {
            this.f11957a.order(byteOrder);
        }

        /* renamed from: b */
        public int m32559b(int i) {
            if (m32561a(i, 4)) {
                return this.f11957a.getInt(i);
            }
            return -1;
        }

        /* renamed from: a */
        public int m32563a() {
            return this.f11957a.remaining();
        }

        /* renamed from: a */
        public short m32562a(int i) {
            if (m32561a(i, 2)) {
                return this.f11957a.getShort(i);
            }
            return (short) -1;
        }

        /* renamed from: a */
        public final boolean m32561a(int i, int i2) {
            return this.f11957a.remaining() - i >= i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface Reader {

        /* loaded from: classes.dex */
        public static final class EndOfFileException extends IOException {
            public EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }

        /* renamed from: a */
        int mo32558a() throws IOException;

        /* renamed from: b */
        short mo32557b() throws IOException;

        int read(byte[] bArr, int i) throws IOException;

        long skip(long j) throws IOException;
    }

    /* loaded from: classes.dex */
    private static final class StreamReader implements Reader {

        /* renamed from: a */
        public final InputStream f11958a;

        public StreamReader(InputStream inputStream) {
            this.f11958a = inputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public int mo32558a() throws IOException {
            return (mo32557b() << 8) | mo32557b();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: b */
        public short mo32557b() throws IOException {
            int read = this.f11958a.read();
            if (read != -1) {
                return (short) read;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public int read(byte[] bArr, int i) throws IOException {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.f11958a.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 != 0 || i3 != -1) {
                return i2;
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
                long skip = this.f11958a.skip(j2);
                if (skip <= 0) {
                    if (this.f11958a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j2 -= skip;
            }
            return j - j2;
        }
    }

    /* renamed from: a */
    public static int m32570a(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    /* renamed from: a */
    public static boolean m32571a(int i) {
        return (i & 65496) == 65496 || i == 19789 || i == 18761;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo32523a(@NonNull InputStream inputStream) throws IOException {
        Preconditions.m32081a(inputStream);
        return m32568a(new StreamReader(inputStream));
    }

    /* renamed from: b */
    public final int m32564b(Reader reader) throws IOException {
        short b;
        short b2;
        int a;
        long j;
        long skip;
        do {
            if (reader.mo32557b() != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) b));
                }
                return -1;
            }
            b2 = reader.mo32557b();
            if (b2 == 218) {
                return -1;
            }
            if (b2 == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            a = reader.mo32558a() - 2;
            if (b2 == 225) {
                return a;
            }
            j = a;
            skip = reader.skip(j);
        } while (skip == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + ((int) b2) + ", wanted to skip: " + a + ", but actually skipped: " + skip);
        }
        return -1;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo32521a(@NonNull ByteBuffer byteBuffer) throws IOException {
        Preconditions.m32081a(byteBuffer);
        return m32568a(new ByteBufferReader(byteBuffer));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public int mo32522a(@NonNull InputStream inputStream, @NonNull ArrayPool arrayPool) throws IOException {
        Preconditions.m32081a(inputStream);
        StreamReader streamReader = new StreamReader(inputStream);
        Preconditions.m32081a(arrayPool);
        return m32567a(streamReader, arrayPool);
    }

    @NonNull
    /* renamed from: a */
    public final ImageHeaderParser.ImageType m32568a(Reader reader) throws IOException {
        try {
            int a = reader.mo32558a();
            if (a == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int b = (a << 8) | reader.mo32557b();
            if (b == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int b2 = (b << 8) | reader.mo32557b();
            if (b2 == -1991225785) {
                reader.skip(21L);
                try {
                    return reader.mo32557b() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (Reader.EndOfFileException unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            } else if (b2 != 1380533830) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            } else {
                reader.skip(4L);
                if (((reader.mo32558a() << 16) | reader.mo32558a()) != 1464156752) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int a2 = (reader.mo32558a() << 16) | reader.mo32558a();
                if ((a2 & (-256)) != 1448097792) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int i = a2 & 255;
                if (i == 88) {
                    reader.skip(4L);
                    return (reader.mo32557b() & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                } else if (i != 76) {
                    return ImageHeaderParser.ImageType.WEBP;
                } else {
                    reader.skip(4L);
                    return (reader.mo32557b() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                }
            }
        } catch (Reader.EndOfFileException unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    /* renamed from: a */
    public final int m32567a(Reader reader, ArrayPool arrayPool) throws IOException {
        try {
            int a = reader.mo32558a();
            if (!m32571a(a)) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + a);
                }
                return -1;
            }
            int b = m32564b(reader);
            if (b == -1) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] bArr = (byte[]) arrayPool.mo32795a(b, byte[].class);
            int a2 = m32566a(reader, bArr, b);
            arrayPool.put(bArr);
            return a2;
        } catch (Reader.EndOfFileException unused) {
            return -1;
        }
    }

    /* renamed from: a */
    public final int m32566a(Reader reader, byte[] bArr, int i) throws IOException {
        int read = reader.read(bArr, i);
        if (read != i) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i + ", actually read: " + read);
            }
            return -1;
        } else if (m32565a(bArr, i)) {
            return m32569a(new RandomAccessReader(bArr, i));
        } else {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
    }

    /* renamed from: a */
    public final boolean m32565a(byte[] bArr, int i) {
        boolean z = bArr != null && i > f11954a.length;
        if (!z) {
            return z;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f11954a;
            if (i2 >= bArr2.length) {
                return z;
            }
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }

    /* renamed from: a */
    public static int m32569a(RandomAccessReader randomAccessReader) {
        ByteOrder byteOrder;
        short a = randomAccessReader.m32562a(6);
        if (a == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else if (a != 19789) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) a));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        randomAccessReader.m32560a(byteOrder);
        int b = randomAccessReader.m32559b(10) + 6;
        short a2 = randomAccessReader.m32562a(b);
        for (int i = 0; i < a2; i++) {
            int a3 = m32570a(b, i);
            short a4 = randomAccessReader.m32562a(a3);
            if (a4 == 274) {
                short a5 = randomAccessReader.m32562a(a3 + 2);
                if (a5 >= 1 && a5 <= 12) {
                    int b2 = randomAccessReader.m32559b(a3 + 4);
                    if (b2 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got tagIndex=" + i + " tagType=" + ((int) a4) + " formatCode=" + ((int) a5) + " componentCount=" + b2);
                        }
                        int i2 = b2 + f11955b[a5];
                        if (i2 <= 4) {
                            int i3 = a3 + 8;
                            if (i3 < 0 || i3 > randomAccessReader.m32563a()) {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i3 + " tagType=" + ((int) a4));
                                }
                            } else if (i2 >= 0 && i2 + i3 <= randomAccessReader.m32563a()) {
                                return randomAccessReader.m32562a(i3);
                            } else {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) a4));
                                }
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) a5));
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Negative tiff component count");
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) a5));
                }
            }
        }
        return -1;
    }
}
