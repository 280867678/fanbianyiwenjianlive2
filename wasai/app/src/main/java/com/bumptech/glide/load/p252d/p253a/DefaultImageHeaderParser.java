package com.bumptech.glide.load.p252d.p253a;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p245b.p246a.ArrayPool;
import com.bumptech.glide.p241g.C2725j;
import com.tencent.imsdk.TIMImageElem;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* renamed from: com.bumptech.glide.load.d.a.j */
/* loaded from: classes.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* renamed from: a */
    static final byte[] f14206a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: b */
    private static final int[] f14207b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultImageHeaderParser.java */
    /* renamed from: com.bumptech.glide.load.d.a.j$c */
    /* loaded from: classes.dex */
    public interface AbstractC2869c {
        /* renamed from: a */
        int mo10671a() throws IOException;

        /* renamed from: a */
        int mo10669a(byte[] bArr, int i) throws IOException;

        /* renamed from: a */
        long mo10670a(long j) throws IOException;

        /* renamed from: b */
        short mo10668b() throws IOException;

        /* renamed from: c */
        int mo10667c() throws IOException;
    }

    /* renamed from: a */
    private static int m10683a(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    /* renamed from: a */
    private static boolean m10684a(int i) {
        return (i & 65496) == 65496 || i == 19789 || i == 18761;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo10637a(InputStream inputStream) throws IOException {
        return m10681a(new C2870d((InputStream) C2725j.m11214a(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo10635a(ByteBuffer byteBuffer) throws IOException {
        return m10681a(new C2867a((ByteBuffer) C2725j.m11214a(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public int mo10636a(InputStream inputStream, ArrayPool bVar) throws IOException {
        return m10680a(new C2870d((InputStream) C2725j.m11214a(inputStream)), (ArrayPool) C2725j.m11214a(bVar));
    }

    /* renamed from: a */
    private ImageHeaderParser.ImageType m10681a(AbstractC2869c cVar) throws IOException {
        int a = cVar.mo10671a();
        if (a == 65496) {
            return ImageHeaderParser.ImageType.JPEG;
        }
        int a2 = ((a << 16) & (-65536)) | (cVar.mo10671a() & 65535);
        if (a2 == -1991225785) {
            cVar.mo10670a(21L);
            return cVar.mo10667c() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
        } else if ((a2 >> 8) == 4671814) {
            return ImageHeaderParser.ImageType.GIF;
        } else {
            if (a2 != 1380533830) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            cVar.mo10670a(4L);
            if ((((cVar.mo10671a() << 16) & (-65536)) | (cVar.mo10671a() & 65535)) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int a3 = ((cVar.mo10671a() << 16) & (-65536)) | (cVar.mo10671a() & 65535);
            if ((a3 & (-256)) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i = a3 & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
            if (i == 88) {
                cVar.mo10670a(4L);
                return (cVar.mo10667c() & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            } else if (i != 76) {
                return ImageHeaderParser.ImageType.WEBP;
            } else {
                cVar.mo10670a(4L);
                return (cVar.mo10667c() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
        }
    }

    /* renamed from: a */
    private int m10680a(AbstractC2869c cVar, ArrayPool bVar) throws IOException {
        int a = cVar.mo10671a();
        if (!m10684a(a)) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + a);
            }
            return -1;
        }
        int b = m10677b(cVar);
        if (b == -1) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
            }
            return -1;
        }
        byte[] bArr = (byte[]) bVar.mo11038a(b, byte[].class);
        try {
            return m10679a(cVar, bArr, b);
        } finally {
            bVar.mo11033a((ArrayPool) bArr);
        }
    }

    /* renamed from: a */
    private int m10679a(AbstractC2869c cVar, byte[] bArr, int i) throws IOException {
        int a = cVar.mo10669a(bArr, i);
        if (a != i) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i + ", actually read: " + a);
            }
            return -1;
        } else if (m10678a(bArr, i)) {
            return m10682a(new C2868b(bArr, i));
        } else {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
    }

    /* renamed from: a */
    private boolean m10678a(byte[] bArr, int i) {
        boolean z = bArr != null && i > f14206a.length;
        if (!z) {
            return z;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f14206a;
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
    private int m10677b(AbstractC2869c cVar) throws IOException {
        short b;
        short b2;
        int a;
        long j;
        long a2;
        do {
            if (cVar.mo10668b() != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) b));
                }
                return -1;
            }
            b2 = cVar.mo10668b();
            if (b2 == 218) {
                return -1;
            }
            if (b2 == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            a = cVar.mo10671a() - 2;
            if (b2 == 225) {
                return a;
            }
            j = a;
            a2 = cVar.mo10670a(j);
        } while (a2 == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + ((int) b2) + ", wanted to skip: " + a + ", but actually skipped: " + a2);
        }
        return -1;
    }

    /* renamed from: a */
    private static int m10682a(C2868b bVar) {
        ByteOrder byteOrder;
        short b = bVar.m10672b(6);
        if (b == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else if (b != 19789) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) b));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        bVar.m10673a(byteOrder);
        int a = bVar.m10675a(10) + 6;
        short b2 = bVar.m10672b(a);
        for (int i = 0; i < b2; i++) {
            int a2 = m10683a(a, i);
            short b3 = bVar.m10672b(a2);
            if (b3 == 274) {
                short b4 = bVar.m10672b(a2 + 2);
                if (b4 >= 1 && b4 <= 12) {
                    int a3 = bVar.m10675a(a2 + 4);
                    if (a3 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got tagIndex=" + i + " tagType=" + ((int) b3) + " formatCode=" + ((int) b4) + " componentCount=" + a3);
                        }
                        int i2 = a3 + f14207b[b4];
                        if (i2 <= 4) {
                            int i3 = a2 + 8;
                            if (i3 < 0 || i3 > bVar.m10676a()) {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i3 + " tagType=" + ((int) b3));
                                }
                            } else if (i2 >= 0 && i2 + i3 <= bVar.m10676a()) {
                                return bVar.m10672b(i3);
                            } else {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) b3));
                                }
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) b4));
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Negative tiff component count");
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) b4));
                }
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultImageHeaderParser.java */
    /* renamed from: com.bumptech.glide.load.d.a.j$b */
    /* loaded from: classes.dex */
    public static final class C2868b {

        /* renamed from: a */
        private final ByteBuffer f14209a;

        C2868b(byte[] bArr, int i) {
            this.f14209a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        /* renamed from: a */
        void m10673a(ByteOrder byteOrder) {
            this.f14209a.order(byteOrder);
        }

        /* renamed from: a */
        int m10676a() {
            return this.f14209a.remaining();
        }

        /* renamed from: a */
        int m10675a(int i) {
            if (m10674a(i, 4)) {
                return this.f14209a.getInt(i);
            }
            return -1;
        }

        /* renamed from: b */
        short m10672b(int i) {
            if (m10674a(i, 2)) {
                return this.f14209a.getShort(i);
            }
            return (short) -1;
        }

        /* renamed from: a */
        private boolean m10674a(int i, int i2) {
            return this.f14209a.remaining() - i >= i2;
        }
    }

    /* compiled from: DefaultImageHeaderParser.java */
    /* renamed from: com.bumptech.glide.load.d.a.j$a */
    /* loaded from: classes.dex */
    private static final class C2867a implements AbstractC2869c {

        /* renamed from: a */
        private final ByteBuffer f14208a;

        C2867a(ByteBuffer byteBuffer) {
            this.f14208a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DefaultImageHeaderParser.AbstractC2869c
        /* renamed from: a */
        public int mo10671a() {
            return ((mo10667c() << 8) & 65280) | (mo10667c() & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DefaultImageHeaderParser.AbstractC2869c
        /* renamed from: b */
        public short mo10668b() {
            return (short) (mo10667c() & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DefaultImageHeaderParser.AbstractC2869c
        /* renamed from: a */
        public long mo10670a(long j) {
            int min = (int) Math.min(this.f14208a.remaining(), j);
            ByteBuffer byteBuffer = this.f14208a;
            byteBuffer.position(byteBuffer.position() + min);
            return min;
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DefaultImageHeaderParser.AbstractC2869c
        /* renamed from: a */
        public int mo10669a(byte[] bArr, int i) {
            int min = Math.min(i, this.f14208a.remaining());
            if (min == 0) {
                return -1;
            }
            this.f14208a.get(bArr, 0, min);
            return min;
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DefaultImageHeaderParser.AbstractC2869c
        /* renamed from: c */
        public int mo10667c() {
            if (this.f14208a.remaining() < 1) {
                return -1;
            }
            return this.f14208a.get();
        }
    }

    /* compiled from: DefaultImageHeaderParser.java */
    /* renamed from: com.bumptech.glide.load.d.a.j$d */
    /* loaded from: classes.dex */
    private static final class C2870d implements AbstractC2869c {

        /* renamed from: a */
        private final InputStream f14210a;

        C2870d(InputStream inputStream) {
            this.f14210a = inputStream;
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DefaultImageHeaderParser.AbstractC2869c
        /* renamed from: a */
        public int mo10671a() throws IOException {
            return ((this.f14210a.read() << 8) & 65280) | (this.f14210a.read() & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DefaultImageHeaderParser.AbstractC2869c
        /* renamed from: b */
        public short mo10668b() throws IOException {
            return (short) (this.f14210a.read() & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DefaultImageHeaderParser.AbstractC2869c
        /* renamed from: a */
        public long mo10670a(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f14210a.skip(j2);
                if (skip > 0) {
                    j2 -= skip;
                } else if (this.f14210a.read() == -1) {
                    break;
                } else {
                    j2--;
                }
            }
            return j - j2;
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DefaultImageHeaderParser.AbstractC2869c
        /* renamed from: a */
        public int mo10669a(byte[] bArr, int i) throws IOException {
            int i2 = i;
            while (i2 > 0) {
                int read = this.f14210a.read(bArr, i - i2, i2);
                if (read == -1) {
                    break;
                }
                i2 -= read;
            }
            return i - i2;
        }

        @Override // com.bumptech.glide.load.p252d.p253a.DefaultImageHeaderParser.AbstractC2869c
        /* renamed from: c */
        public int mo10667c() throws IOException {
            return this.f14210a.read();
        }
    }
}
