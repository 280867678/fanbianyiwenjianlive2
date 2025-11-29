package com.bumptech.glide.load.p281q.p282d;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.p296t.C3938j;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* renamed from: com.bumptech.glide.load.q.d.l */
/* loaded from: classes.dex */
public final class C3764l implements ImageHeaderParser {

    /* renamed from: a */
    static final byte[] f14563a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: b */
    private static final int[] f14564b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* renamed from: com.bumptech.glide.load.q.d.l$a */
    /* loaded from: classes.dex */
    private static final class C3765a implements AbstractC3767c {

        /* renamed from: a */
        private final ByteBuffer f14565a;

        C3765a(ByteBuffer byteBuffer) {
            this.f14565a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.p281q.p282d.C3764l.AbstractC3767c
        /* renamed from: a */
        public int mo13375a() {
            return (mo13376b() << 8) | mo13376b();
        }

        @Override // com.bumptech.glide.load.p281q.p282d.C3764l.AbstractC3767c
        /* renamed from: b */
        public short mo13376b() {
            if (this.f14565a.remaining() >= 1) {
                return (short) (this.f14565a.get() & 255);
            }
            throw new AbstractC3767c.C3768a();
        }

        @Override // com.bumptech.glide.load.p281q.p282d.C3764l.AbstractC3767c
        public int read(byte[] bArr, int i) {
            int min = Math.min(i, this.f14565a.remaining());
            if (min == 0) {
                return -1;
            }
            this.f14565a.get(bArr, 0, min);
            return min;
        }

        @Override // com.bumptech.glide.load.p281q.p282d.C3764l.AbstractC3767c
        public long skip(long j) {
            int min = (int) Math.min(this.f14565a.remaining(), j);
            ByteBuffer byteBuffer = this.f14565a;
            byteBuffer.position(byteBuffer.position() + min);
            return min;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.q.d.l$b */
    /* loaded from: classes.dex */
    public static final class C3766b {

        /* renamed from: a */
        private final ByteBuffer f14566a;

        C3766b(byte[] bArr, int i) {
            this.f14566a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        /* renamed from: c */
        private boolean m16723c(int i, int i2) {
            return this.f14566a.remaining() - i >= i2;
        }

        /* renamed from: a */
        short mo13379a(int i) {
            if (m16723c(i, 2)) {
                return this.f14566a.getShort(i);
            }
            return (short) -1;
        }

        /* renamed from: b */
        int mo13380b(int i) {
            if (m16723c(i, 4)) {
                return this.f14566a.getInt(i);
            }
            return -1;
        }

        /* renamed from: d */
        int mo13381d() {
            return this.f14566a.remaining();
        }

        /* renamed from: e */
        void mo13382e(ByteOrder byteOrder) {
            this.f14566a.order(byteOrder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.q.d.l$c */
    /* loaded from: classes.dex */
    public interface AbstractC3767c {

        /* renamed from: com.bumptech.glide.load.q.d.l$c$a */
        /* loaded from: classes.dex */
        public static final class C3768a extends IOException {
            C3768a() {
                super("Unexpectedly reached end of a file");
            }
        }

        /* renamed from: a */
        int mo13375a();

        /* renamed from: b */
        short mo13376b();

        int read(byte[] bArr, int i);

        long skip(long j);
    }

    /* renamed from: com.bumptech.glide.load.q.d.l$d */
    /* loaded from: classes.dex */
    private static final class C3769d implements AbstractC3767c {

        /* renamed from: a */
        private final InputStream f14567a;

        C3769d(InputStream inputStream) {
            this.f14567a = inputStream;
        }

        @Override // com.bumptech.glide.load.p281q.p282d.C3764l.AbstractC3767c
        /* renamed from: a */
        public int mo13375a() {
            return (mo13376b() << 8) | mo13376b();
        }

        @Override // com.bumptech.glide.load.p281q.p282d.C3764l.AbstractC3767c
        /* renamed from: b */
        public short mo13376b() {
            int read = this.f14567a.read();
            if (read != -1) {
                return (short) read;
            }
            throw new AbstractC3767c.C3768a();
        }

        @Override // com.bumptech.glide.load.p281q.p282d.C3764l.AbstractC3767c
        public int read(byte[] bArr, int i) {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.f14567a.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 == 0 && i3 == -1) {
                throw new AbstractC3767c.C3768a();
            }
            return i2;
        }

        @Override // com.bumptech.glide.load.p281q.p282d.C3764l.AbstractC3767c
        public long skip(long j) {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f14567a.skip(j2);
                if (skip <= 0) {
                    if (this.f14567a.read() == -1) {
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
    private static int m16710d(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    /* renamed from: e */
    private int m16711e(AbstractC3767c abstractC3767c, AbstractC3536b abstractC3536b) {
        try {
            int mo13375a = abstractC3767c.mo13375a();
            if (!m16713g(mo13375a)) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + mo13375a);
                }
                return -1;
            }
            int m16715i = m16715i(abstractC3767c);
            if (m16715i == -1) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] bArr = (byte[]) abstractC3536b.mo13025e(m16715i, byte[].class);
            int m16717k = m16717k(abstractC3767c, bArr, m16715i);
            abstractC3536b.put(bArr);
            return m16717k;
        } catch (AbstractC3767c.C3768a unused) {
            return -1;
        }
    }

    /* renamed from: f */
    private ImageHeaderParser.ImageType m16712f(AbstractC3767c abstractC3767c) {
        try {
            int mo13375a = abstractC3767c.mo13375a();
            if (mo13375a == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int mo13376b = (mo13375a << 8) | abstractC3767c.mo13376b();
            if (mo13376b == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int mo13376b2 = (mo13376b << 8) | abstractC3767c.mo13376b();
            if (mo13376b2 == -1991225785) {
                abstractC3767c.skip(21L);
                try {
                    return abstractC3767c.mo13376b() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (AbstractC3767c.C3768a unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            } else if (mo13376b2 != 1380533830) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            } else {
                abstractC3767c.skip(4L);
                if (((abstractC3767c.mo13375a() << 16) | abstractC3767c.mo13375a()) != 1464156752) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int mo13375a2 = (abstractC3767c.mo13375a() << 16) | abstractC3767c.mo13375a();
                if ((mo13375a2 & (-256)) != 1448097792) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int i = mo13375a2 & 255;
                if (i == 88) {
                    abstractC3767c.skip(4L);
                    return (abstractC3767c.mo13376b() & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                } else if (i != 76) {
                    return ImageHeaderParser.ImageType.WEBP;
                } else {
                    abstractC3767c.skip(4L);
                    return (abstractC3767c.mo13376b() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
                }
            }
        } catch (AbstractC3767c.C3768a unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    /* renamed from: g */
    private static boolean m16713g(int i) {
        return (i & 65496) == 65496 || i == 19789 || i == 18761;
    }

    /* renamed from: h */
    private boolean m16714h(byte[] bArr, int i) {
        boolean z = bArr != null && i > f14563a.length;
        if (z) {
            int i2 = 0;
            while (true) {
                byte[] bArr2 = f14563a;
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
    private int m16715i(AbstractC3767c abstractC3767c) {
        short mo13376b;
        short mo13376b2;
        int mo13375a;
        long j;
        long skip;
        do {
            if (abstractC3767c.mo13376b() != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) mo13376b));
                }
                return -1;
            }
            mo13376b2 = abstractC3767c.mo13376b();
            if (mo13376b2 == 218) {
                return -1;
            }
            if (mo13376b2 == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            mo13375a = abstractC3767c.mo13375a() - 2;
            if (mo13376b2 == 225) {
                return mo13375a;
            }
            j = mo13375a;
            skip = abstractC3767c.skip(j);
        } while (skip == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + ((int) mo13376b2) + ", wanted to skip: " + mo13375a + ", but actually skipped: " + skip);
        }
        return -1;
    }

    /* renamed from: j */
    private static int m16716j(C3766b c3766b) {
        ByteOrder byteOrder;
        StringBuilder sb;
        String str;
        String sb2;
        short mo13379a = c3766b.mo13379a(6);
        if (mo13379a != 18761) {
            if (mo13379a != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) mo13379a));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        c3766b.mo13382e(byteOrder);
        int mo13380b = c3766b.mo13380b(10) + 6;
        short mo13379a2 = c3766b.mo13379a(mo13380b);
        for (int i = 0; i < mo13379a2; i++) {
            int m16710d = m16710d(mo13380b, i);
            short mo13379a3 = c3766b.mo13379a(m16710d);
            if (mo13379a3 == 274) {
                short mo13379a4 = c3766b.mo13379a(m16710d + 2);
                if (mo13379a4 >= 1 && mo13379a4 <= 12) {
                    int mo13380b2 = c3766b.mo13380b(m16710d + 4);
                    if (mo13380b2 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got tagIndex=" + i + " tagType=" + ((int) mo13379a3) + " formatCode=" + ((int) mo13379a4) + " componentCount=" + mo13380b2);
                        }
                        int i2 = mo13380b2 + f14564b[mo13379a4];
                        if (i2 <= 4) {
                            int i3 = m16710d + 8;
                            if (i3 < 0 || i3 > c3766b.mo13381d()) {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    sb2 = "Illegal tagValueOffset=" + i3 + " tagType=" + ((int) mo13379a3);
                                    Log.d("DfltImageHeaderParser", sb2);
                                }
                            } else if (i2 >= 0 && i2 + i3 <= c3766b.mo13381d()) {
                                return c3766b.mo13379a(i3);
                            } else {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    sb = new StringBuilder();
                                    sb.append("Illegal number of bytes for TI tag data tagType=");
                                    sb.append((int) mo13379a3);
                                }
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            sb = new StringBuilder();
                            str = "Got byte count > 4, not orientation, continuing, formatCode=";
                            sb.append(str);
                            sb.append((int) mo13379a4);
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        sb2 = "Negative tiff component count";
                        Log.d("DfltImageHeaderParser", sb2);
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    sb = new StringBuilder();
                    str = "Got invalid format code = ";
                    sb.append(str);
                    sb.append((int) mo13379a4);
                }
                sb2 = sb.toString();
                Log.d("DfltImageHeaderParser", sb2);
            }
        }
        return -1;
    }

    /* renamed from: k */
    private int m16717k(AbstractC3767c abstractC3767c, byte[] bArr, int i) {
        int read = abstractC3767c.read(bArr, i);
        if (read == i) {
            if (m16714h(bArr, i)) {
                return m16716j(new C3766b(bArr, i));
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
    public ImageHeaderParser.ImageType mo12938a(ByteBuffer byteBuffer) {
        return m16712f(new C3765a((ByteBuffer) C3938j.m17439d(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: b */
    public ImageHeaderParser.ImageType mo12939b(InputStream inputStream) {
        return m16712f(new C3769d((InputStream) C3938j.m17439d(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: c */
    public int mo12940c(InputStream inputStream, AbstractC3536b abstractC3536b) {
        return m16711e(new C3769d((InputStream) C3938j.m17439d(inputStream)), (AbstractC3536b) C3938j.m17439d(abstractC3536b));
    }
}
