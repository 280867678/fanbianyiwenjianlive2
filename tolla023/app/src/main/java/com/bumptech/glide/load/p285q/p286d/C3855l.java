package com.bumptech.glide.load.p285q.p286d;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.p300t.C4029j;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* renamed from: com.bumptech.glide.load.q.d.l */
/* loaded from: classes.dex */
public final class C3855l implements ImageHeaderParser {

    /* renamed from: a */
    static final byte[] f14742a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: b */
    private static final int[] f14743b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* renamed from: com.bumptech.glide.load.q.d.l$a */
    /* loaded from: classes.dex */
    private static final class C3856a implements AbstractC3858c {

        /* renamed from: a */
        private final ByteBuffer f14744a;

        C3856a(ByteBuffer byteBuffer) {
            this.f14744a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.p285q.p286d.C3855l.AbstractC3858c
        /* renamed from: a */
        public int mo14401a() {
            return (mo14400b() << 8) | mo14400b();
        }

        @Override // com.bumptech.glide.load.p285q.p286d.C3855l.AbstractC3858c
        /* renamed from: b */
        public short mo14400b() {
            if (this.f14744a.remaining() >= 1) {
                return (short) (this.f14744a.get() & 255);
            }
            throw new AbstractC3858c.C3859a();
        }

        @Override // com.bumptech.glide.load.p285q.p286d.C3855l.AbstractC3858c
        public int read(byte[] bArr, int i) {
            int min = Math.min(i, this.f14744a.remaining());
            if (min == 0) {
                return -1;
            }
            this.f14744a.get(bArr, 0, min);
            return min;
        }

        @Override // com.bumptech.glide.load.p285q.p286d.C3855l.AbstractC3858c
        public long skip(long j) {
            int min = (int) Math.min(this.f14744a.remaining(), j);
            ByteBuffer byteBuffer = this.f14744a;
            byteBuffer.position(byteBuffer.position() + min);
            return min;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.q.d.l$b */
    /* loaded from: classes.dex */
    public static final class C3857b {

        /* renamed from: a */
        private final ByteBuffer f14745a;

        C3857b(byte[] bArr, int i) {
            this.f14745a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        /* renamed from: c */
        private boolean m14404c(int i, int i2) {
            return this.f14745a.remaining() - i >= i2;
        }

        /* renamed from: a */
        short m14406a(int i) {
            if (m14404c(i, 2)) {
                return this.f14745a.getShort(i);
            }
            return (short) -1;
        }

        /* renamed from: b */
        int m14405b(int i) {
            if (m14404c(i, 4)) {
                return this.f14745a.getInt(i);
            }
            return -1;
        }

        /* renamed from: d */
        int m14403d() {
            return this.f14745a.remaining();
        }

        /* renamed from: e */
        void m14402e(ByteOrder byteOrder) {
            this.f14745a.order(byteOrder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.q.d.l$c */
    /* loaded from: classes.dex */
    public interface AbstractC3858c {

        /* renamed from: com.bumptech.glide.load.q.d.l$c$a */
        /* loaded from: classes.dex */
        public static final class C3859a extends IOException {
            C3859a() {
                super("Unexpectedly reached end of a file");
            }
        }

        /* renamed from: a */
        int mo14401a();

        /* renamed from: b */
        short mo14400b();

        int read(byte[] bArr, int i);

        long skip(long j);
    }

    /* renamed from: com.bumptech.glide.load.q.d.l$d */
    /* loaded from: classes.dex */
    private static final class C3860d implements AbstractC3858c {

        /* renamed from: a */
        private final InputStream f14746a;

        C3860d(InputStream inputStream) {
            this.f14746a = inputStream;
        }

        @Override // com.bumptech.glide.load.p285q.p286d.C3855l.AbstractC3858c
        /* renamed from: a */
        public int mo14401a() {
            return (mo14400b() << 8) | mo14400b();
        }

        @Override // com.bumptech.glide.load.p285q.p286d.C3855l.AbstractC3858c
        /* renamed from: b */
        public short mo14400b() {
            int read = this.f14746a.read();
            if (read != -1) {
                return (short) read;
            }
            throw new AbstractC3858c.C3859a();
        }

        @Override // com.bumptech.glide.load.p285q.p286d.C3855l.AbstractC3858c
        public int read(byte[] bArr, int i) {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.f14746a.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 == 0 && i3 == -1) {
                throw new AbstractC3858c.C3859a();
            }
            return i2;
        }

        @Override // com.bumptech.glide.load.p285q.p286d.C3855l.AbstractC3858c
        public long skip(long j) {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f14746a.skip(j2);
                if (skip <= 0) {
                    if (this.f14746a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j2 -= skip;
            }
            return j - j2;
        }
    }

    /* renamed from: d */
    private static int m14414d(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    /* renamed from: e */
    private int m14413e(AbstractC3858c abstractC3858c, AbstractC3627b abstractC3627b) {
        try {
            int mo14401a = abstractC3858c.mo14401a();
            if (!m14411g(mo14401a)) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + mo14401a);
                }
                return -1;
            }
            int m14409i = m14409i(abstractC3858c);
            if (m14409i == -1) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] bArr = (byte[]) abstractC3627b.mo14797e(m14409i, byte[].class);
            int m14407k = m14407k(abstractC3858c, bArr, m14409i);
            abstractC3627b.put(bArr);
            return m14407k;
        } catch (AbstractC3858c.C3859a unused) {
            return -1;
        }
    }

    /* renamed from: f */
    private ImageHeaderParser.ImageType m14412f(AbstractC3858c abstractC3858c) {
        try {
            int mo14401a = abstractC3858c.mo14401a();
            if (mo14401a == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int mo14400b = (mo14401a << 8) | abstractC3858c.mo14400b();
            if (mo14400b == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int mo14400b2 = (mo14400b << 8) | abstractC3858c.mo14400b();
            if (mo14400b2 == -1991225785) {
                abstractC3858c.skip(21L);
                try {
                    return abstractC3858c.mo14400b() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (AbstractC3858c.C3859a unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            } else if (mo14400b2 != 1380533830) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            } else {
                abstractC3858c.skip(4L);
                if (((abstractC3858c.mo14401a() << 16) | abstractC3858c.mo14401a()) != 1464156752) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int mo14401a2 = (abstractC3858c.mo14401a() << 16) | abstractC3858c.mo14401a();
                if ((mo14401a2 & (-256)) != 1448097792) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int i = mo14401a2 & 255;
                if (i == 88) {
                    abstractC3858c.skip(4L);
                    return (abstractC3858c.mo14400b() & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                } else if (i != 76) {
                    return ImageHeaderParser.ImageType.WEBP;
                } else {
                    abstractC3858c.skip(4L);
                    return (abstractC3858c.mo14400b() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                }
            }
        } catch (AbstractC3858c.C3859a unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    /* renamed from: g */
    private static boolean m14411g(int i) {
        return (i & 65496) == 65496 || i == 19789 || i == 18761;
    }

    /* renamed from: h */
    private boolean m14410h(byte[] bArr, int i) {
        boolean z = bArr != null && i > f14742a.length;
        if (z) {
            int i2 = 0;
            while (true) {
                byte[] bArr2 = f14742a;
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

    /* renamed from: i */
    private int m14409i(AbstractC3858c abstractC3858c) {
        short mo14400b;
        short mo14400b2;
        int mo14401a;
        long j;
        long skip;
        do {
            if (abstractC3858c.mo14400b() != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) mo14400b));
                }
                return -1;
            }
            mo14400b2 = abstractC3858c.mo14400b();
            if (mo14400b2 == 218) {
                return -1;
            }
            if (mo14400b2 == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            mo14401a = abstractC3858c.mo14401a() - 2;
            if (mo14400b2 == 225) {
                return mo14401a;
            }
            j = mo14401a;
            skip = abstractC3858c.skip(j);
        } while (skip == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + ((int) mo14400b2) + ", wanted to skip: " + mo14401a + ", but actually skipped: " + skip);
        }
        return -1;
    }

    /* renamed from: j */
    private static int m14408j(C3857b c3857b) {
        ByteOrder byteOrder;
        StringBuilder sb;
        String str;
        String sb2;
        short m14406a = c3857b.m14406a(6);
        if (m14406a != 18761) {
            if (m14406a != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) m14406a));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        c3857b.m14402e(byteOrder);
        int m14405b = c3857b.m14405b(10) + 6;
        short m14406a2 = c3857b.m14406a(m14405b);
        for (int i = 0; i < m14406a2; i++) {
            int m14414d = m14414d(m14405b, i);
            short m14406a3 = c3857b.m14406a(m14414d);
            if (m14406a3 == 274) {
                short m14406a4 = c3857b.m14406a(m14414d + 2);
                if (m14406a4 >= 1 && m14406a4 <= 12) {
                    int m14405b2 = c3857b.m14405b(m14414d + 4);
                    if (m14405b2 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got tagIndex=" + i + " tagType=" + ((int) m14406a3) + " formatCode=" + ((int) m14406a4) + " componentCount=" + m14405b2);
                        }
                        int i2 = m14405b2 + f14743b[m14406a4];
                        if (i2 <= 4) {
                            int i3 = m14414d + 8;
                            if (i3 < 0 || i3 > c3857b.m14403d()) {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    sb2 = "Illegal tagValueOffset=" + i3 + " tagType=" + ((int) m14406a3);
                                    Log.d("DfltImageHeaderParser", sb2);
                                }
                            } else if (i2 >= 0 && i2 + i3 <= c3857b.m14403d()) {
                                return c3857b.m14406a(i3);
                            } else {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    sb = new StringBuilder();
                                    sb.append("Illegal number of bytes for TI tag data tagType=");
                                    sb.append((int) m14406a3);
                                }
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            sb = new StringBuilder();
                            str = "Got byte count > 4, not orientation, continuing, formatCode=";
                            sb.append(str);
                            sb.append((int) m14406a4);
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        sb2 = "Negative tiff component count";
                        Log.d("DfltImageHeaderParser", sb2);
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    sb = new StringBuilder();
                    str = "Got invalid format code = ";
                    sb.append(str);
                    sb.append((int) m14406a4);
                }
                sb2 = sb.toString();
                Log.d("DfltImageHeaderParser", sb2);
            }
        }
        return -1;
    }

    /* renamed from: k */
    private int m14407k(AbstractC3858c abstractC3858c, byte[] bArr, int i) {
        int read = abstractC3858c.read(bArr, i);
        if (read == i) {
            if (m14410h(bArr, i)) {
                return m14408j(new C3857b(bArr, i));
            }
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i + ", actually read: " + read);
        }
        return -1;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo14366a(ByteBuffer byteBuffer) {
        return m14412f(new C3856a((ByteBuffer) C4029j.m13872d(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: b */
    public ImageHeaderParser.ImageType mo14365b(InputStream inputStream) {
        return m14412f(new C3860d((InputStream) C4029j.m13872d(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: c */
    public int mo14364c(InputStream inputStream, AbstractC3627b abstractC3627b) {
        return m14413e(new C3860d((InputStream) C4029j.m13872d(inputStream)), (AbstractC3627b) C4029j.m13872d(abstractC3627b));
    }
}
