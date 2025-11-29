package com.bumptech.glide.load.p280q.p281d;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.p295t.C3956j;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* renamed from: com.bumptech.glide.load.q.d.l */
/* loaded from: classes.dex */
public final class C3782l implements ImageHeaderParser {

    /* renamed from: a */
    static final byte[] f14569a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: b */
    private static final int[] f14570b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* renamed from: com.bumptech.glide.load.q.d.l$a */
    /* loaded from: classes.dex */
    private static final class C3783a implements AbstractC3785c {

        /* renamed from: a */
        private final ByteBuffer f14571a;

        C3783a(ByteBuffer byteBuffer) {
            this.f14571a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.p280q.p281d.C3782l.AbstractC3785c
        /* renamed from: a */
        public int mo13490a() {
            return (mo13489b() << 8) | mo13489b();
        }

        @Override // com.bumptech.glide.load.p280q.p281d.C3782l.AbstractC3785c
        /* renamed from: b */
        public short mo13489b() {
            if (this.f14571a.remaining() >= 1) {
                return (short) (this.f14571a.get() & 255);
            }
            throw new AbstractC3785c.C3786a();
        }

        @Override // com.bumptech.glide.load.p280q.p281d.C3782l.AbstractC3785c
        public int read(byte[] bArr, int i) {
            int min = Math.min(i, this.f14571a.remaining());
            if (min == 0) {
                return -1;
            }
            this.f14571a.get(bArr, 0, min);
            return min;
        }

        @Override // com.bumptech.glide.load.p280q.p281d.C3782l.AbstractC3785c
        public long skip(long j) {
            int min = (int) Math.min(this.f14571a.remaining(), j);
            ByteBuffer byteBuffer = this.f14571a;
            byteBuffer.position(byteBuffer.position() + min);
            return min;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.q.d.l$b */
    /* loaded from: classes.dex */
    public static final class C3784b {

        /* renamed from: a */
        private final ByteBuffer f14572a;

        C3784b(byte[] bArr, int i) {
            this.f14572a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        /* renamed from: c */
        private boolean m13493c(int i, int i2) {
            return this.f14572a.remaining() - i >= i2;
        }

        /* renamed from: a */
        short m13495a(int i) {
            if (m13493c(i, 2)) {
                return this.f14572a.getShort(i);
            }
            return (short) -1;
        }

        /* renamed from: b */
        int m13494b(int i) {
            if (m13493c(i, 4)) {
                return this.f14572a.getInt(i);
            }
            return -1;
        }

        /* renamed from: d */
        int m13492d() {
            return this.f14572a.remaining();
        }

        /* renamed from: e */
        void m13491e(ByteOrder byteOrder) {
            this.f14572a.order(byteOrder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.q.d.l$c */
    /* loaded from: classes.dex */
    public interface AbstractC3785c {

        /* renamed from: com.bumptech.glide.load.q.d.l$c$a */
        /* loaded from: classes.dex */
        public static final class C3786a extends IOException {
            C3786a() {
                super("Unexpectedly reached end of a file");
            }
        }

        /* renamed from: a */
        int mo13490a();

        /* renamed from: b */
        short mo13489b();

        int read(byte[] bArr, int i);

        long skip(long j);
    }

    /* renamed from: com.bumptech.glide.load.q.d.l$d */
    /* loaded from: classes.dex */
    private static final class C3787d implements AbstractC3785c {

        /* renamed from: a */
        private final InputStream f14573a;

        C3787d(InputStream inputStream) {
            this.f14573a = inputStream;
        }

        @Override // com.bumptech.glide.load.p280q.p281d.C3782l.AbstractC3785c
        /* renamed from: a */
        public int mo13490a() {
            return (mo13489b() << 8) | mo13489b();
        }

        @Override // com.bumptech.glide.load.p280q.p281d.C3782l.AbstractC3785c
        /* renamed from: b */
        public short mo13489b() {
            int read = this.f14573a.read();
            if (read != -1) {
                return (short) read;
            }
            throw new AbstractC3785c.C3786a();
        }

        @Override // com.bumptech.glide.load.p280q.p281d.C3782l.AbstractC3785c
        public int read(byte[] bArr, int i) {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.f14573a.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 == 0 && i3 == -1) {
                throw new AbstractC3785c.C3786a();
            }
            return i2;
        }

        @Override // com.bumptech.glide.load.p280q.p281d.C3782l.AbstractC3785c
        public long skip(long j) {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f14573a.skip(j2);
                if (skip <= 0) {
                    if (this.f14573a.read() == -1) {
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
    private static int m13503d(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    /* renamed from: e */
    private int m13502e(AbstractC3785c abstractC3785c, AbstractC3554b abstractC3554b) {
        try {
            int mo13490a = abstractC3785c.mo13490a();
            if (!m13500g(mo13490a)) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + mo13490a);
                }
                return -1;
            }
            int m13498i = m13498i(abstractC3785c);
            if (m13498i == -1) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] bArr = (byte[]) abstractC3554b.mo13886e(m13498i, byte[].class);
            int m13496k = m13496k(abstractC3785c, bArr, m13498i);
            abstractC3554b.put(bArr);
            return m13496k;
        } catch (AbstractC3785c.C3786a unused) {
            return -1;
        }
    }

    /* renamed from: f */
    private ImageHeaderParser.ImageType m13501f(AbstractC3785c abstractC3785c) {
        try {
            int mo13490a = abstractC3785c.mo13490a();
            if (mo13490a == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int mo13489b = (mo13490a << 8) | abstractC3785c.mo13489b();
            if (mo13489b == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int mo13489b2 = (mo13489b << 8) | abstractC3785c.mo13489b();
            if (mo13489b2 == -1991225785) {
                abstractC3785c.skip(21L);
                try {
                    return abstractC3785c.mo13489b() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (AbstractC3785c.C3786a unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            } else if (mo13489b2 != 1380533830) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            } else {
                abstractC3785c.skip(4L);
                if (((abstractC3785c.mo13490a() << 16) | abstractC3785c.mo13490a()) != 1464156752) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int mo13490a2 = (abstractC3785c.mo13490a() << 16) | abstractC3785c.mo13490a();
                if ((mo13490a2 & (-256)) != 1448097792) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int i = mo13490a2 & 255;
                if (i == 88) {
                    abstractC3785c.skip(4L);
                    return (abstractC3785c.mo13489b() & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                } else if (i != 76) {
                    return ImageHeaderParser.ImageType.WEBP;
                } else {
                    abstractC3785c.skip(4L);
                    return (abstractC3785c.mo13489b() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                }
            }
        } catch (AbstractC3785c.C3786a unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    /* renamed from: g */
    private static boolean m13500g(int i) {
        return (i & 65496) == 65496 || i == 19789 || i == 18761;
    }

    /* renamed from: h */
    private boolean m13499h(byte[] bArr, int i) {
        boolean z = bArr != null && i > f14569a.length;
        if (z) {
            int i2 = 0;
            while (true) {
                byte[] bArr2 = f14569a;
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
    private int m13498i(AbstractC3785c abstractC3785c) {
        short mo13489b;
        short mo13489b2;
        int mo13490a;
        long j;
        long skip;
        do {
            if (abstractC3785c.mo13489b() != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) mo13489b));
                }
                return -1;
            }
            mo13489b2 = abstractC3785c.mo13489b();
            if (mo13489b2 == 218) {
                return -1;
            }
            if (mo13489b2 == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            mo13490a = abstractC3785c.mo13490a() - 2;
            if (mo13489b2 == 225) {
                return mo13490a;
            }
            j = mo13490a;
            skip = abstractC3785c.skip(j);
        } while (skip == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + ((int) mo13489b2) + ", wanted to skip: " + mo13490a + ", but actually skipped: " + skip);
        }
        return -1;
    }

    /* renamed from: j */
    private static int m13497j(C3784b c3784b) {
        ByteOrder byteOrder;
        StringBuilder sb;
        String str;
        String sb2;
        short m13495a = c3784b.m13495a(6);
        if (m13495a != 18761) {
            if (m13495a != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) m13495a));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        c3784b.m13491e(byteOrder);
        int m13494b = c3784b.m13494b(10) + 6;
        short m13495a2 = c3784b.m13495a(m13494b);
        for (int i = 0; i < m13495a2; i++) {
            int m13503d = m13503d(m13494b, i);
            short m13495a3 = c3784b.m13495a(m13503d);
            if (m13495a3 == 274) {
                short m13495a4 = c3784b.m13495a(m13503d + 2);
                if (m13495a4 >= 1 && m13495a4 <= 12) {
                    int m13494b2 = c3784b.m13494b(m13503d + 4);
                    if (m13494b2 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got tagIndex=" + i + " tagType=" + ((int) m13495a3) + " formatCode=" + ((int) m13495a4) + " componentCount=" + m13494b2);
                        }
                        int i2 = m13494b2 + f14570b[m13495a4];
                        if (i2 <= 4) {
                            int i3 = m13503d + 8;
                            if (i3 < 0 || i3 > c3784b.m13492d()) {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    sb2 = "Illegal tagValueOffset=" + i3 + " tagType=" + ((int) m13495a3);
                                    Log.d("DfltImageHeaderParser", sb2);
                                }
                            } else if (i2 >= 0 && i2 + i3 <= c3784b.m13492d()) {
                                return c3784b.m13495a(i3);
                            } else {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    sb = new StringBuilder();
                                    sb.append("Illegal number of bytes for TI tag data tagType=");
                                    sb.append((int) m13495a3);
                                }
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            sb = new StringBuilder();
                            str = "Got byte count > 4, not orientation, continuing, formatCode=";
                            sb.append(str);
                            sb.append((int) m13495a4);
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        sb2 = "Negative tiff component count";
                        Log.d("DfltImageHeaderParser", sb2);
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    sb = new StringBuilder();
                    str = "Got invalid format code = ";
                    sb.append(str);
                    sb.append((int) m13495a4);
                }
                sb2 = sb.toString();
                Log.d("DfltImageHeaderParser", sb2);
            }
        }
        return -1;
    }

    /* renamed from: k */
    private int m13496k(AbstractC3785c abstractC3785c, byte[] bArr, int i) {
        int read = abstractC3785c.read(bArr, i);
        if (read == i) {
            if (m13499h(bArr, i)) {
                return m13497j(new C3784b(bArr, i));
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
    public ImageHeaderParser.ImageType mo13455a(ByteBuffer byteBuffer) {
        return m13501f(new C3783a((ByteBuffer) C3956j.m12961d(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: b */
    public ImageHeaderParser.ImageType mo13454b(InputStream inputStream) {
        return m13501f(new C3787d((InputStream) C3956j.m12961d(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: c */
    public int mo13453c(InputStream inputStream, AbstractC3554b abstractC3554b) {
        return m13502e(new C3787d((InputStream) C3956j.m12961d(inputStream)), (AbstractC3554b) C3956j.m12961d(abstractC3554b));
    }
}
