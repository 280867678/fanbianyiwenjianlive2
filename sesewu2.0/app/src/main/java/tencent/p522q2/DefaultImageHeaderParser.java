package tencent.p522q2;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Objects;
import tencent.p336k2.ArrayPool;

/* renamed from: tencent.q2.l */
/* loaded from: classes.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* renamed from: a */
    public static final byte[] f17588a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: b */
    public static final int[] f17589b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* compiled from: DefaultImageHeaderParser.java */
    /* renamed from: tencent.q2.l$a */
    /* loaded from: classes.dex */
    public static final class C4438a implements AbstractC4440c {

        /* renamed from: a */
        public final ByteBuffer f17590a;

        public C4438a(ByteBuffer byteBuffer) {
            this.f17590a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // tencent.p522q2.DefaultImageHeaderParser.AbstractC4440c
        /* renamed from: a */
        public long mo4769a(long j) {
            int min = (int) Math.min(this.f17590a.remaining(), j);
            ByteBuffer byteBuffer = this.f17590a;
            byteBuffer.position(byteBuffer.position() + min);
            return min;
        }

        @Override // tencent.p522q2.DefaultImageHeaderParser.AbstractC4440c
        /* renamed from: b */
        public short mo4768b() {
            if (this.f17590a.remaining() >= 1) {
                return (short) (this.f17590a.get() & 255);
            }
            throw new AbstractC4440c.C4441a();
        }

        @Override // tencent.p522q2.DefaultImageHeaderParser.AbstractC4440c
        /* renamed from: c */
        public int mo4767c() {
            return (mo4768b() << 8) | mo4768b();
        }

        @Override // tencent.p522q2.DefaultImageHeaderParser.AbstractC4440c
        public int read(byte[] bArr, int i) {
            int min = Math.min(i, this.f17590a.remaining());
            if (min == 0) {
                return -1;
            }
            this.f17590a.get(bArr, 0, min);
            return min;
        }
    }

    /* compiled from: DefaultImageHeaderParser.java */
    /* renamed from: tencent.q2.l$b */
    /* loaded from: classes.dex */
    public static final class C4439b {

        /* renamed from: a */
        public final ByteBuffer f17591a;

        public C4439b(byte[] bArr, int i) {
            this.f17591a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        /* renamed from: a */
        public short m4771a(int i) {
            if (this.f17591a.remaining() - i >= 2) {
                return this.f17591a.getShort(i);
            }
            return (short) -1;
        }

        /* renamed from: b */
        public int m4770b(int i) {
            if (this.f17591a.remaining() - i >= 4) {
                return this.f17591a.getInt(i);
            }
            return -1;
        }
    }

    /* compiled from: DefaultImageHeaderParser.java */
    /* renamed from: tencent.q2.l$c */
    /* loaded from: classes.dex */
    public interface AbstractC4440c {

        /* compiled from: DefaultImageHeaderParser.java */
        /* renamed from: tencent.q2.l$c$a */
        /* loaded from: classes.dex */
        public static final class C4441a extends IOException {
            private static final long serialVersionUID = 1;

            public C4441a() {
                super("Unexpectedly reached end of a file");
            }
        }

        /* renamed from: a */
        long mo4769a(long j);

        /* renamed from: b */
        short mo4768b();

        /* renamed from: c */
        int mo4767c();

        int read(byte[] bArr, int i);
    }

    /* compiled from: DefaultImageHeaderParser.java */
    /* renamed from: tencent.q2.l$d */
    /* loaded from: classes.dex */
    public static final class C4442d implements AbstractC4440c {

        /* renamed from: a */
        public final InputStream f17592a;

        public C4442d(InputStream inputStream) {
            this.f17592a = inputStream;
        }

        @Override // tencent.p522q2.DefaultImageHeaderParser.AbstractC4440c
        /* renamed from: a */
        public long mo4769a(long j) {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f17592a.skip(j2);
                if (skip <= 0) {
                    if (this.f17592a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j2 -= skip;
            }
            return j - j2;
        }

        @Override // tencent.p522q2.DefaultImageHeaderParser.AbstractC4440c
        /* renamed from: b */
        public short mo4768b() {
            int read = this.f17592a.read();
            if (read != -1) {
                return (short) read;
            }
            throw new AbstractC4440c.C4441a();
        }

        @Override // tencent.p522q2.DefaultImageHeaderParser.AbstractC4440c
        /* renamed from: c */
        public int mo4767c() {
            return (mo4768b() << 8) | mo4768b();
        }

        @Override // tencent.p522q2.DefaultImageHeaderParser.AbstractC4440c
        public int read(byte[] bArr, int i) {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.f17592a.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 != 0 || i3 != -1) {
                return i2;
            }
            throw new AbstractC4440c.C4441a();
        }
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo4749a(ByteBuffer byteBuffer) {
        Objects.requireNonNull(byteBuffer, "Argument must not be null");
        return m4774d(new C4438a(byteBuffer));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: b */
    public int mo4748b(InputStream inputStream, ArrayPool bVar) {
        Objects.requireNonNull(inputStream, "Argument must not be null");
        C4442d dVar = new C4442d(inputStream);
        Objects.requireNonNull(bVar, "Argument must not be null");
        int i = -1;
        try {
            int c = dVar.mo4767c();
            if ((c & 65496) == 65496 || c == 19789 || c == 18761) {
                int e = m4773e(dVar);
                if (e != -1) {
                    byte[] bArr = (byte[]) bVar.mo7537e(e, byte[].class);
                    int f = m4772f(dVar, bArr, e);
                    bVar.mo7538d(bArr);
                    i = f;
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + c);
            }
        } catch (AbstractC4440c.C4441a unused) {
        }
        return i;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: c */
    public ImageHeaderParser.ImageType mo4747c(InputStream inputStream) {
        Objects.requireNonNull(inputStream, "Argument must not be null");
        return m4774d(new C4442d(inputStream));
    }

    /* renamed from: d */
    public final ImageHeaderParser.ImageType m4774d(AbstractC4440c cVar) {
        try {
            int c = cVar.mo4767c();
            if (c == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int b = (c << 8) | cVar.mo4768b();
            if (b == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int b2 = (b << 8) | cVar.mo4768b();
            if (b2 == -1991225785) {
                cVar.mo4769a(21L);
                try {
                    return cVar.mo4768b() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (AbstractC4440c.C4441a unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            } else if (b2 != 1380533830) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            } else {
                cVar.mo4769a(4L);
                if (((cVar.mo4767c() << 16) | cVar.mo4767c()) != 1464156752) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int c2 = (cVar.mo4767c() << 16) | cVar.mo4767c();
                if ((c2 & (-256)) != 1448097792) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int i = c2 & NeuQuant.maxnetpos;
                if (i == 88) {
                    cVar.mo4769a(4L);
                    return (cVar.mo4768b() & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                } else if (i != 76) {
                    return ImageHeaderParser.ImageType.WEBP;
                } else {
                    cVar.mo4769a(4L);
                    return (cVar.mo4768b() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                }
            }
        } catch (AbstractC4440c.C4441a unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    /* renamed from: e */
    public final int m4773e(AbstractC4440c cVar) {
        short b;
        short b2;
        int c;
        long j;
        long a;
        do {
            if (cVar.mo4768b() != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) b));
                }
                return -1;
            }
            b2 = cVar.mo4768b();
            if (b2 == 218) {
                return -1;
            }
            if (b2 == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            c = cVar.mo4767c() - 2;
            if (b2 == 225) {
                return c;
            }
            j = c;
            a = cVar.mo4769a(j);
        } while (a == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + ((int) b2) + ", wanted to skip: " + c + ", but actually skipped: " + a);
        }
        return -1;
    }

    /* renamed from: f */
    public final int m4772f(AbstractC4440c cVar, byte[] bArr, int i) {
        ByteOrder byteOrder;
        short a;
        int read = cVar.read(bArr, i);
        if (read != i) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i + ", actually read: " + read);
            }
            return -1;
        }
        boolean z = bArr != null && i > f17588a.length;
        if (z) {
            int i2 = 0;
            while (true) {
                byte[] bArr2 = f17588a;
                if (i2 >= bArr2.length) {
                    break;
                } else if (bArr[i2] != bArr2[i2]) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (z) {
            C4439b bVar = new C4439b(bArr, i);
            short a2 = bVar.m4771a(6);
            if (a2 == 18761) {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            } else if (a2 != 19789) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) a2));
                }
                byteOrder = ByteOrder.BIG_ENDIAN;
            } else {
                byteOrder = ByteOrder.BIG_ENDIAN;
            }
            bVar.f17591a.order(byteOrder);
            int b = bVar.m4770b(10) + 6;
            short a3 = bVar.m4771a(b);
            for (int i3 = 0; i3 < a3; i3++) {
                int i4 = (i3 * 12) + b + 2;
                if (bVar.m4771a(i4) == 274) {
                    short a4 = bVar.m4771a(i4 + 2);
                    if (a4 >= 1 && a4 <= 12) {
                        int b2 = bVar.m4770b(i4 + 4);
                        if (b2 >= 0) {
                            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Got tagIndex=" + i3 + " tagType=" + ((int) a) + " formatCode=" + ((int) a4) + " componentCount=" + b2);
                            }
                            int i5 = b2 + f17589b[a4];
                            if (i5 <= 4) {
                                int i6 = i4 + 8;
                                if (i6 < 0 || i6 > bVar.f17591a.remaining()) {
                                    if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                        Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i6 + " tagType=" + ((int) a));
                                    }
                                } else if (i5 >= 0 && i5 + i6 <= bVar.f17591a.remaining()) {
                                    return bVar.m4771a(i6);
                                } else {
                                    if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                        Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) a));
                                    }
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) a4));
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Negative tiff component count");
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) a4));
                    }
                }
            }
            return -1;
        }
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
        }
        return -1;
    }
}
