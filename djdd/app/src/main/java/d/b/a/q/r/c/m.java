package d.b.a.q.r.c;

import a.b.a.g0;
import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;
import d.b.a.q.f;
import d.b.a.w.j;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* compiled from: DefaultImageHeaderParser.java */
/* loaded from: classes.dex */
public final class m implements f {

    /* renamed from: a  reason: collision with root package name */
    private static final String f6953a = "DfltImageHeaderParser";

    /* renamed from: b  reason: collision with root package name */
    private static final int f6954b = 4671814;

    /* renamed from: c  reason: collision with root package name */
    private static final int f6955c = -1991225785;

    /* renamed from: d  reason: collision with root package name */
    static final int f6956d = 65496;

    /* renamed from: e  reason: collision with root package name */
    private static final int f6957e = 19789;

    /* renamed from: f  reason: collision with root package name */
    private static final int f6958f = 18761;

    /* renamed from: i  reason: collision with root package name */
    private static final int f6961i = 218;

    /* renamed from: j  reason: collision with root package name */
    private static final int f6962j = 217;

    /* renamed from: k  reason: collision with root package name */
    static final int f6963k = 255;
    static final int l = 225;
    private static final int m = 274;
    private static final int o = 1380533830;
    private static final int p = 1464156752;
    private static final int q = 1448097792;
    private static final int r = -256;
    private static final int s = 255;
    private static final int t = 88;
    private static final int u = 76;
    private static final int v = 16;
    private static final int w = 8;

    /* renamed from: g  reason: collision with root package name */
    private static final String f6959g = "Exif\u0000\u0000";

    /* renamed from: h  reason: collision with root package name */
    static final byte[] f6960h = f6959g.getBytes(Charset.forName("UTF-8"));
    private static final int[] n = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* compiled from: DefaultImageHeaderParser.java */
    /* loaded from: classes.dex */
    private static final class a implements c {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f6964a;

        a(ByteBuffer byteBuffer) {
            this.f6964a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // d.b.a.q.r.c.m.c
        public int a() {
            if (this.f6964a.remaining() < 1) {
                return -1;
            }
            return this.f6964a.get();
        }

        @Override // d.b.a.q.r.c.m.c
        public int getUInt16() {
            return ((a() << 8) & 65280) | (a() & ISdkLite.REGION_UNSET);
        }

        @Override // d.b.a.q.r.c.m.c
        public short getUInt8() {
            return (short) (a() & ISdkLite.REGION_UNSET);
        }

        @Override // d.b.a.q.r.c.m.c
        public int read(byte[] bArr, int i2) {
            int min = Math.min(i2, this.f6964a.remaining());
            if (min == 0) {
                return -1;
            }
            this.f6964a.get(bArr, 0, min);
            return min;
        }

        @Override // d.b.a.q.r.c.m.c
        public long skip(long j2) {
            int min = (int) Math.min(this.f6964a.remaining(), j2);
            ByteBuffer byteBuffer = this.f6964a;
            byteBuffer.position(byteBuffer.position() + min);
            return min;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultImageHeaderParser.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f6965a;

        b(byte[] bArr, int i2) {
            this.f6965a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i2);
        }

        void a(ByteOrder byteOrder) {
            this.f6965a.order(byteOrder);
        }

        int b(int i2) {
            if (a(i2, 4)) {
                return this.f6965a.getInt(i2);
            }
            return -1;
        }

        int a() {
            return this.f6965a.remaining();
        }

        short a(int i2) {
            if (a(i2, 2)) {
                return this.f6965a.getShort(i2);
            }
            return (short) -1;
        }

        private boolean a(int i2, int i3) {
            return this.f6965a.remaining() - i2 >= i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultImageHeaderParser.java */
    /* loaded from: classes.dex */
    public interface c {
        int a() throws IOException;

        int getUInt16() throws IOException;

        short getUInt8() throws IOException;

        int read(byte[] bArr, int i2) throws IOException;

        long skip(long j2) throws IOException;
    }

    /* compiled from: DefaultImageHeaderParser.java */
    /* loaded from: classes.dex */
    private static final class d implements c {

        /* renamed from: a  reason: collision with root package name */
        private final InputStream f6966a;

        d(InputStream inputStream) {
            this.f6966a = inputStream;
        }

        @Override // d.b.a.q.r.c.m.c
        public int a() throws IOException {
            return this.f6966a.read();
        }

        @Override // d.b.a.q.r.c.m.c
        public int getUInt16() throws IOException {
            return ((this.f6966a.read() << 8) & 65280) | (this.f6966a.read() & ISdkLite.REGION_UNSET);
        }

        @Override // d.b.a.q.r.c.m.c
        public short getUInt8() throws IOException {
            return (short) (this.f6966a.read() & ISdkLite.REGION_UNSET);
        }

        @Override // d.b.a.q.r.c.m.c
        public int read(byte[] bArr, int i2) throws IOException {
            int i3 = i2;
            while (i3 > 0) {
                int read = this.f6966a.read(bArr, i2 - i3, i3);
                if (read == -1) {
                    break;
                }
                i3 -= read;
            }
            return i2 - i3;
        }

        @Override // d.b.a.q.r.c.m.c
        public long skip(long j2) throws IOException {
            if (j2 < 0) {
                return 0L;
            }
            long j3 = j2;
            while (j3 > 0) {
                long skip = this.f6966a.skip(j3);
                if (skip <= 0) {
                    if (this.f6966a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j3 -= skip;
            }
            return j2 - j3;
        }
    }

    private static int a(int i2, int i3) {
        return i2 + 2 + (i3 * 12);
    }

    private static boolean a(int i2) {
        return (i2 & f6956d) == f6956d || i2 == f6957e || i2 == f6958f;
    }

    private int b(c cVar) throws IOException {
        short uInt8;
        short uInt82;
        int uInt16;
        long j2;
        long skip;
        do {
            if (cVar.getUInt8() != 255) {
                if (Log.isLoggable(f6953a, 3)) {
                    Log.d(f6953a, "Unknown segmentId=" + ((int) uInt8));
                }
                return -1;
            }
            uInt82 = cVar.getUInt8();
            if (uInt82 == f6961i) {
                return -1;
            }
            if (uInt82 == f6962j) {
                if (Log.isLoggable(f6953a, 3)) {
                    Log.d(f6953a, "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            uInt16 = cVar.getUInt16() - 2;
            if (uInt82 == l) {
                return uInt16;
            }
            j2 = uInt16;
            skip = cVar.skip(j2);
        } while (skip == j2);
        if (Log.isLoggable(f6953a, 3)) {
            Log.d(f6953a, "Unable to skip enough data, type: " + ((int) uInt82) + ", wanted to skip: " + uInt16 + ", but actually skipped: " + skip);
        }
        return -1;
    }

    @Override // d.b.a.q.f
    @g0
    public f.a a(@g0 InputStream inputStream) throws IOException {
        return a(new d((InputStream) j.a(inputStream)));
    }

    @Override // d.b.a.q.f
    @g0
    public f.a a(@g0 ByteBuffer byteBuffer) throws IOException {
        return a(new a((ByteBuffer) j.a(byteBuffer)));
    }

    @Override // d.b.a.q.f
    public int a(@g0 InputStream inputStream, @g0 d.b.a.q.p.z.b bVar) throws IOException {
        return a(new d((InputStream) j.a(inputStream)), (d.b.a.q.p.z.b) j.a(bVar));
    }

    @Override // d.b.a.q.f
    public int a(@g0 ByteBuffer byteBuffer, @g0 d.b.a.q.p.z.b bVar) throws IOException {
        return a(new a((ByteBuffer) j.a(byteBuffer)), (d.b.a.q.p.z.b) j.a(bVar));
    }

    @g0
    private f.a a(c cVar) throws IOException {
        int uInt16 = cVar.getUInt16();
        if (uInt16 == f6956d) {
            return f.a.JPEG;
        }
        int uInt162 = ((uInt16 << 16) & a.b.v.f.a.a.CATEGORY_MASK) | (cVar.getUInt16() & a.b.v.f.a.a.USER_MASK);
        if (uInt162 == f6955c) {
            cVar.skip(21L);
            return cVar.a() >= 3 ? f.a.PNG_A : f.a.PNG;
        } else if ((uInt162 >> 8) == f6954b) {
            return f.a.GIF;
        } else {
            if (uInt162 != o) {
                return f.a.UNKNOWN;
            }
            cVar.skip(4L);
            if ((((cVar.getUInt16() << 16) & a.b.v.f.a.a.CATEGORY_MASK) | (cVar.getUInt16() & a.b.v.f.a.a.USER_MASK)) != p) {
                return f.a.UNKNOWN;
            }
            int uInt163 = ((cVar.getUInt16() << 16) & a.b.v.f.a.a.CATEGORY_MASK) | (cVar.getUInt16() & a.b.v.f.a.a.USER_MASK);
            if ((uInt163 & r) != q) {
                return f.a.UNKNOWN;
            }
            int i2 = uInt163 & ISdkLite.REGION_UNSET;
            if (i2 == 88) {
                cVar.skip(4L);
                return (cVar.a() & 16) != 0 ? f.a.WEBP_A : f.a.WEBP;
            } else if (i2 != 76) {
                return f.a.WEBP;
            } else {
                cVar.skip(4L);
                return (cVar.a() & 8) != 0 ? f.a.WEBP_A : f.a.WEBP;
            }
        }
    }

    private int a(c cVar, d.b.a.q.p.z.b bVar) throws IOException {
        int uInt16 = cVar.getUInt16();
        if (!a(uInt16)) {
            if (Log.isLoggable(f6953a, 3)) {
                Log.d(f6953a, "Parser doesn't handle magic number: " + uInt16);
            }
            return -1;
        }
        int b2 = b(cVar);
        if (b2 == -1) {
            if (Log.isLoggable(f6953a, 3)) {
                Log.d(f6953a, "Failed to parse exif segment length, or exif segment not found");
            }
            return -1;
        }
        byte[] bArr = (byte[]) bVar.b(b2, byte[].class);
        try {
            return a(cVar, bArr, b2);
        } finally {
            bVar.put(bArr);
        }
    }

    private int a(c cVar, byte[] bArr, int i2) throws IOException {
        int read = cVar.read(bArr, i2);
        if (read != i2) {
            if (Log.isLoggable(f6953a, 3)) {
                Log.d(f6953a, "Unable to read exif segment data, length: " + i2 + ", actually read: " + read);
            }
            return -1;
        } else if (a(bArr, i2)) {
            return a(new b(bArr, i2));
        } else {
            if (Log.isLoggable(f6953a, 3)) {
                Log.d(f6953a, "Missing jpeg exif preamble");
            }
            return -1;
        }
    }

    private boolean a(byte[] bArr, int i2) {
        boolean z = bArr != null && i2 > f6960h.length;
        if (!z) {
            return z;
        }
        int i3 = 0;
        while (true) {
            byte[] bArr2 = f6960h;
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
        if (a2 == f6958f) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else if (a2 != f6957e) {
            if (Log.isLoggable(f6953a, 3)) {
                Log.d(f6953a, "Unknown endianness = " + ((int) a2));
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
            if (a5 == m) {
                short a6 = bVar.a(a4 + 2);
                if (a6 >= 1 && a6 <= 12) {
                    int b3 = bVar.b(a4 + 4);
                    if (b3 >= 0) {
                        if (Log.isLoggable(f6953a, 3)) {
                            Log.d(f6953a, "Got tagIndex=" + i2 + " tagType=" + ((int) a5) + " formatCode=" + ((int) a6) + " componentCount=" + b3);
                        }
                        int i3 = b3 + n[a6];
                        if (i3 <= 4) {
                            int i4 = a4 + 8;
                            if (i4 < 0 || i4 > bVar.a()) {
                                if (Log.isLoggable(f6953a, 3)) {
                                    Log.d(f6953a, "Illegal tagValueOffset=" + i4 + " tagType=" + ((int) a5));
                                }
                            } else if (i3 >= 0 && i3 + i4 <= bVar.a()) {
                                return bVar.a(i4);
                            } else {
                                if (Log.isLoggable(f6953a, 3)) {
                                    Log.d(f6953a, "Illegal number of bytes for TI tag data tagType=" + ((int) a5));
                                }
                            }
                        } else if (Log.isLoggable(f6953a, 3)) {
                            Log.d(f6953a, "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) a6));
                        }
                    } else if (Log.isLoggable(f6953a, 3)) {
                        Log.d(f6953a, "Negative tiff component count");
                    }
                } else if (Log.isLoggable(f6953a, 3)) {
                    Log.d(f6953a, "Got invalid format code = " + ((int) a6));
                }
            }
        }
        return -1;
    }
}
