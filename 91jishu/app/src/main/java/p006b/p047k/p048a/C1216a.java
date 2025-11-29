package p006b.p047k.p048a;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.p380uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C6537cb;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* renamed from: b.k.a.a */
/* loaded from: classes.dex */
public class C1216a {

    /* renamed from: A */
    private static SimpleDateFormat f5920A;

    /* renamed from: E */
    private static final C1220d[] f5924E;

    /* renamed from: F */
    private static final C1220d[] f5925F;

    /* renamed from: G */
    private static final C1220d[] f5926G;

    /* renamed from: H */
    private static final C1220d[] f5927H;

    /* renamed from: I */
    private static final C1220d[] f5928I;

    /* renamed from: K */
    private static final C1220d[] f5930K;

    /* renamed from: L */
    private static final C1220d[] f5931L;

    /* renamed from: M */
    private static final C1220d[] f5932M;

    /* renamed from: N */
    private static final C1220d[] f5933N;

    /* renamed from: O */
    static final C1220d[][] f5934O;

    /* renamed from: S */
    private static final HashMap<Integer, C1220d>[] f5938S;

    /* renamed from: T */
    private static final HashMap<String, C1220d>[] f5939T;

    /* renamed from: W */
    static final Charset f5942W;

    /* renamed from: X */
    static final byte[] f5943X;

    /* renamed from: Y */
    private static final byte[] f5944Y;

    /* renamed from: Z */
    private static final Pattern f5945Z;

    /* renamed from: a0 */
    private static final Pattern f5947a0;

    /* renamed from: b0 */
    private String f5973b0;

    /* renamed from: c0 */
    private FileDescriptor f5974c0;

    /* renamed from: d0 */
    private AssetManager.AssetInputStream f5975d0;

    /* renamed from: e0 */
    private int f5976e0;

    /* renamed from: f0 */
    private boolean f5977f0;

    /* renamed from: g0 */
    private final HashMap<String, C1219c>[] f5978g0;

    /* renamed from: h0 */
    private Set<Integer> f5979h0;

    /* renamed from: i0 */
    private ByteOrder f5980i0;

    /* renamed from: j0 */
    private boolean f5981j0;

    /* renamed from: k0 */
    private boolean f5982k0;

    /* renamed from: l0 */
    private boolean f5983l0;

    /* renamed from: m0 */
    private int f5984m0;

    /* renamed from: n0 */
    private int f5985n0;

    /* renamed from: o0 */
    private byte[] f5986o0;

    /* renamed from: p0 */
    private int f5987p0;

    /* renamed from: q0 */
    private int f5988q0;

    /* renamed from: r0 */
    private int f5989r0;

    /* renamed from: s0 */
    private int f5990s0;

    /* renamed from: t0 */
    private int f5991t0;

    /* renamed from: u0 */
    private int f5992u0;

    /* renamed from: v0 */
    private boolean f5993v0;

    /* renamed from: w0 */
    private boolean f5994w0;

    /* renamed from: a */
    private static final boolean f5946a = Log.isLoggable("ExifInterface", 3);

    /* renamed from: b */
    private static final List<Integer> f5948b = Arrays.asList(1, 6, 3, 8);

    /* renamed from: c */
    private static final List<Integer> f5949c = Arrays.asList(2, 7, 4, 5);

    /* renamed from: d */
    public static final int[] f5950d = {8, 8, 8};

    /* renamed from: e */
    public static final int[] f5951e = {4};

    /* renamed from: f */
    public static final int[] f5952f = {8};

    /* renamed from: g */
    static final byte[] f5953g = {-1, -40, -1};

    /* renamed from: h */
    private static final byte[] f5954h = {102, 116, 121, 112};

    /* renamed from: i */
    private static final byte[] f5955i = {109, 105, 102, 49};

    /* renamed from: j */
    private static final byte[] f5956j = {104, 101, 105, 99};

    /* renamed from: k */
    private static final byte[] f5957k = {79, 76, 89, 77, 80, 0};

    /* renamed from: l */
    private static final byte[] f5958l = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: m */
    private static final byte[] f5959m = {-119, 80, 78, 71, C6537cb.f26428k, 10, 26, 10};

    /* renamed from: n */
    private static final byte[] f5960n = {101, 88, 73, 102};

    /* renamed from: o */
    private static final byte[] f5961o = {73, 72, 68, 82};

    /* renamed from: p */
    private static final byte[] f5962p = {73, 69, 78, 68};

    /* renamed from: q */
    private static final byte[] f5963q = {82, 73, 70, 70};

    /* renamed from: r */
    private static final byte[] f5964r = {87, 69, 66, 80};

    /* renamed from: s */
    private static final byte[] f5965s = {69, 88, 73, 70};

    /* renamed from: t */
    private static final byte[] f5966t = {-99, 1, 42};

    /* renamed from: u */
    private static final byte[] f5967u = "VP8X".getBytes(Charset.defaultCharset());

    /* renamed from: v */
    private static final byte[] f5968v = "VP8L".getBytes(Charset.defaultCharset());

    /* renamed from: w */
    private static final byte[] f5969w = "VP8 ".getBytes(Charset.defaultCharset());

    /* renamed from: x */
    private static final byte[] f5970x = "ANIM".getBytes(Charset.defaultCharset());

    /* renamed from: y */
    private static final byte[] f5971y = "ANMF".getBytes(Charset.defaultCharset());

    /* renamed from: z */
    private static final byte[] f5972z = "XMP ".getBytes(Charset.defaultCharset());

    /* renamed from: B */
    static final String[] f5921B = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: C */
    static final int[] f5922C = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: D */
    static final byte[] f5923D = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: J */
    private static final C1220d f5929J = new C1220d("StripOffsets", 273, 3);

    /* renamed from: P */
    private static final C1220d[] f5935P = {new C1220d("SubIFDPointer", 330, 4), new C1220d("ExifIFDPointer", 34665, 4), new C1220d("GPSInfoIFDPointer", 34853, 4), new C1220d("InteroperabilityIFDPointer", 40965, 4), new C1220d("CameraSettingsIFDPointer", 8224, 1), new C1220d("ImageProcessingIFDPointer", 8256, 1)};

    /* renamed from: Q */
    private static final C1220d f5936Q = new C1220d("JPEGInterchangeFormat", 513, 4);

    /* renamed from: R */
    private static final C1220d f5937R = new C1220d("JPEGInterchangeFormatLength", 514, 4);

    /* renamed from: U */
    private static final HashSet<String> f5940U = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));

    /* renamed from: V */
    private static final HashMap<Integer, Integer> f5941V = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.k.a.a$a */
    /* loaded from: classes.dex */
    public class C1217a extends MediaDataSource {

        /* renamed from: a */
        long f5995a;

        /* renamed from: b */
        final /* synthetic */ C1218b f5996b;

        C1217a(C1218b c1218b) {
            this.f5996b = c1218b;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // android.media.MediaDataSource
        public long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j, byte[] bArr, int i, int i2) {
            if (i2 == 0) {
                return 0;
            }
            if (j < 0) {
                return -1;
            }
            try {
                long j2 = this.f5995a;
                if (j2 != j) {
                    if (j2 >= 0 && j >= j2 + this.f5996b.available()) {
                        return -1;
                    }
                    this.f5996b.m21237B(j);
                    this.f5995a = j;
                }
                if (i2 > this.f5996b.available()) {
                    i2 = this.f5996b.available();
                }
                int read = this.f5996b.read(bArr, i, i2);
                if (read >= 0) {
                    this.f5995a += read;
                    return read;
                }
            } catch (IOException unused) {
            }
            this.f5995a = -1L;
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.k.a.a$b */
    /* loaded from: classes.dex */
    public static class C1218b extends InputStream implements DataInput {

        /* renamed from: a */
        private static final ByteOrder f5998a = ByteOrder.LITTLE_ENDIAN;

        /* renamed from: b */
        private static final ByteOrder f5999b = ByteOrder.BIG_ENDIAN;

        /* renamed from: c */
        private DataInputStream f6000c;

        /* renamed from: d */
        private ByteOrder f6001d;

        /* renamed from: e */
        final int f6002e;

        /* renamed from: f */
        int f6003f;

        public C1218b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        C1218b(InputStream inputStream, ByteOrder byteOrder) {
            this.f6001d = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f6000c = dataInputStream;
            int available = dataInputStream.available();
            this.f6002e = available;
            this.f6003f = 0;
            this.f6000c.mark(available);
            this.f6001d = byteOrder;
        }

        public C1218b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr));
        }

        /* renamed from: B */
        public void m21237B(long j) {
            int i = this.f6003f;
            if (i > j) {
                this.f6003f = 0;
                this.f6000c.reset();
                this.f6000c.mark(this.f6002e);
            } else {
                j -= i;
            }
            int i2 = (int) j;
            if (skipBytes(i2) == i2) {
                return;
            }
            throw new IOException("Couldn't seek up to the byteCount");
        }

        /* renamed from: C */
        public void m21236C(ByteOrder byteOrder) {
            this.f6001d = byteOrder;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f6000c.available();
        }

        /* renamed from: b */
        public int m21235b() {
            return this.f6002e;
        }

        /* renamed from: d */
        public int m21234d() {
            return this.f6003f;
        }

        /* renamed from: l */
        public long m21233l() {
            return readInt() & 4294967295L;
        }

        @Override // java.io.InputStream
        public int read() {
            this.f6003f++;
            return this.f6000c.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            int read = this.f6000c.read(bArr, i, i2);
            this.f6003f += read;
            return read;
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f6003f++;
            return this.f6000c.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() {
            int i = this.f6003f + 1;
            this.f6003f = i;
            if (i <= this.f6002e) {
                int read = this.f6000c.read();
                if (read < 0) {
                    throw new EOFException();
                }
                return (byte) read;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f6003f += 2;
            return this.f6000c.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) {
            int length = this.f6003f + bArr.length;
            this.f6003f = length;
            if (length <= this.f6002e) {
                if (this.f6000c.read(bArr, 0, bArr.length) != bArr.length) {
                    throw new IOException("Couldn't read up to the length of buffer");
                }
                return;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) {
            int i3 = this.f6003f + i2;
            this.f6003f = i3;
            if (i3 <= this.f6002e) {
                if (this.f6000c.read(bArr, i, i2) != i2) {
                    throw new IOException("Couldn't read up to the length of buffer");
                }
                return;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public int readInt() {
            int i = this.f6003f + 4;
            this.f6003f = i;
            if (i <= this.f6002e) {
                int read = this.f6000c.read();
                int read2 = this.f6000c.read();
                int read3 = this.f6000c.read();
                int read4 = this.f6000c.read();
                if ((read | read2 | read3 | read4) < 0) {
                    throw new EOFException();
                }
                ByteOrder byteOrder = this.f6001d;
                if (byteOrder == f5998a) {
                    return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                }
                if (byteOrder == f5999b) {
                    return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
                }
                throw new IOException("Invalid byte order: " + this.f6001d);
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() {
            int i = this.f6003f + 8;
            this.f6003f = i;
            if (i <= this.f6002e) {
                int read = this.f6000c.read();
                int read2 = this.f6000c.read();
                int read3 = this.f6000c.read();
                int read4 = this.f6000c.read();
                int read5 = this.f6000c.read();
                int read6 = this.f6000c.read();
                int read7 = this.f6000c.read();
                int read8 = this.f6000c.read();
                if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) < 0) {
                    throw new EOFException();
                }
                ByteOrder byteOrder = this.f6001d;
                if (byteOrder == f5998a) {
                    return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                }
                if (byteOrder == f5999b) {
                    return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
                }
                throw new IOException("Invalid byte order: " + this.f6001d);
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public short readShort() {
            int i = this.f6003f + 2;
            this.f6003f = i;
            if (i <= this.f6002e) {
                int read = this.f6000c.read();
                int read2 = this.f6000c.read();
                if ((read | read2) < 0) {
                    throw new EOFException();
                }
                ByteOrder byteOrder = this.f6001d;
                if (byteOrder == f5998a) {
                    return (short) ((read2 << 8) + read);
                }
                if (byteOrder == f5999b) {
                    return (short) ((read << 8) + read2);
                }
                throw new IOException("Invalid byte order: " + this.f6001d);
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f6003f += 2;
            return this.f6000c.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f6003f++;
            return this.f6000c.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() {
            int i = this.f6003f + 2;
            this.f6003f = i;
            if (i <= this.f6002e) {
                int read = this.f6000c.read();
                int read2 = this.f6000c.read();
                if ((read | read2) < 0) {
                    throw new EOFException();
                }
                ByteOrder byteOrder = this.f6001d;
                if (byteOrder == f5998a) {
                    return (read2 << 8) + read;
                }
                if (byteOrder == f5999b) {
                    return (read << 8) + read2;
                }
                throw new IOException("Invalid byte order: " + this.f6001d);
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) {
            int min = Math.min(i, this.f6002e - this.f6003f);
            int i2 = 0;
            while (i2 < min) {
                i2 += this.f6000c.skipBytes(min - i2);
            }
            this.f6003f += i2;
            return i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.k.a.a$c */
    /* loaded from: classes.dex */
    public static class C1219c {

        /* renamed from: a */
        public final int f6004a;

        /* renamed from: b */
        public final int f6005b;

        /* renamed from: c */
        public final long f6006c;

        /* renamed from: d */
        public final byte[] f6007d;

        C1219c(int i, int i2, long j, byte[] bArr) {
            this.f6004a = i;
            this.f6005b = i2;
            this.f6006c = j;
            this.f6007d = bArr;
        }

        C1219c(int i, int i2, byte[] bArr) {
            this(i, i2, -1L, bArr);
        }

        /* renamed from: a */
        public static C1219c m21232a(String str) {
            byte[] bytes = (str + (char) 0).getBytes(C1216a.f5942W);
            return new C1219c(2, bytes.length, bytes);
        }

        /* renamed from: b */
        public static C1219c m21231b(long j, ByteOrder byteOrder) {
            return m21230c(new long[]{j}, byteOrder);
        }

        /* renamed from: c */
        public static C1219c m21230c(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C1216a.f5922C[4] * jArr.length]);
            wrap.order(byteOrder);
            for (long j : jArr) {
                wrap.putInt((int) j);
            }
            return new C1219c(4, jArr.length, wrap.array());
        }

        /* renamed from: d */
        public static C1219c m21229d(C1221e c1221e, ByteOrder byteOrder) {
            return m21228e(new C1221e[]{c1221e}, byteOrder);
        }

        /* renamed from: e */
        public static C1219c m21228e(C1221e[] c1221eArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C1216a.f5922C[5] * c1221eArr.length]);
            wrap.order(byteOrder);
            for (C1221e c1221e : c1221eArr) {
                wrap.putInt((int) c1221e.f6012a);
                wrap.putInt((int) c1221e.f6013b);
            }
            return new C1219c(5, c1221eArr.length, wrap.array());
        }

        /* renamed from: f */
        public static C1219c m21227f(int i, ByteOrder byteOrder) {
            return m21226g(new int[]{i}, byteOrder);
        }

        /* renamed from: g */
        public static C1219c m21226g(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C1216a.f5922C[3] * iArr.length]);
            wrap.order(byteOrder);
            for (int i : iArr) {
                wrap.putShort((short) i);
            }
            return new C1219c(3, iArr.length, wrap.array());
        }

        /* renamed from: h */
        public double m21225h(ByteOrder byteOrder) {
            Object m21222k = m21222k(byteOrder);
            if (m21222k != null) {
                if (m21222k instanceof String) {
                    return Double.parseDouble((String) m21222k);
                }
                if (m21222k instanceof long[]) {
                    long[] jArr = (long[]) m21222k;
                    if (jArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return jArr[0];
                } else if (m21222k instanceof int[]) {
                    int[] iArr = (int[]) m21222k;
                    if (iArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return iArr[0];
                } else if (m21222k instanceof double[]) {
                    double[] dArr = (double[]) m21222k;
                    if (dArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return dArr[0];
                } else if (!(m21222k instanceof C1221e[])) {
                    throw new NumberFormatException("Couldn't find a double value");
                } else {
                    C1221e[] c1221eArr = (C1221e[]) m21222k;
                    if (c1221eArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return c1221eArr[0].m21220a();
                }
            }
            throw new NumberFormatException("NULL can't be converted to a double value");
        }

        /* renamed from: i */
        public int m21224i(ByteOrder byteOrder) {
            Object m21222k = m21222k(byteOrder);
            if (m21222k != null) {
                if (m21222k instanceof String) {
                    return Integer.parseInt((String) m21222k);
                }
                if (m21222k instanceof long[]) {
                    long[] jArr = (long[]) m21222k;
                    if (jArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return (int) jArr[0];
                } else if (!(m21222k instanceof int[])) {
                    throw new NumberFormatException("Couldn't find a integer value");
                } else {
                    int[] iArr = (int[]) m21222k;
                    if (iArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return iArr[0];
                }
            }
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }

        /* renamed from: j */
        public String m21223j(ByteOrder byteOrder) {
            Object m21222k = m21222k(byteOrder);
            if (m21222k == null) {
                return null;
            }
            if (m21222k instanceof String) {
                return (String) m21222k;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (m21222k instanceof long[]) {
                long[] jArr = (long[]) m21222k;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (m21222k instanceof int[]) {
                int[] iArr = (int[]) m21222k;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (m21222k instanceof double[]) {
                double[] dArr = (double[]) m21222k;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (!(m21222k instanceof C1221e[])) {
                return null;
            } else {
                C1221e[] c1221eArr = (C1221e[]) m21222k;
                while (i < c1221eArr.length) {
                    sb.append(c1221eArr[i].f6012a);
                    sb.append('/');
                    sb.append(c1221eArr[i].f6013b);
                    i++;
                    if (i != c1221eArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
        }

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x01a0: MOVE  (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:169:0x01a0 */
        /* JADX WARN: Removed duplicated region for block: B:172:0x01a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* renamed from: k */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        Object m21222k(ByteOrder byteOrder) {
            C1218b c1218b;
            InputStream inputStream;
            byte b;
            byte[] bArr;
            InputStream inputStream2 = null;
            try {
                try {
                    c1218b = new C1218b(this.f6007d);
                    try {
                        c1218b.m21236C(byteOrder);
                        boolean z = true;
                        int i = 0;
                        switch (this.f6004a) {
                            case 1:
                            case 6:
                                byte[] bArr2 = this.f6007d;
                                if (bArr2.length != 1 || bArr2[0] < 0 || bArr2[0] > 1) {
                                    String str = new String(this.f6007d, C1216a.f5942W);
                                    try {
                                        c1218b.close();
                                    } catch (IOException e) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (this.f6007d[0] + 48)});
                                try {
                                    c1218b.close();
                                } catch (IOException e2) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (this.f6005b >= C1216a.f5923D.length) {
                                    int i2 = 0;
                                    while (true) {
                                        bArr = C1216a.f5923D;
                                        if (i2 < bArr.length) {
                                            if (this.f6007d[i2] != bArr[i2]) {
                                                z = false;
                                            } else {
                                                i2++;
                                            }
                                        }
                                    }
                                    if (z) {
                                        i = bArr.length;
                                    }
                                }
                                StringBuilder sb = new StringBuilder();
                                while (i < this.f6005b && (b = this.f6007d[i]) != 0) {
                                    if (b >= 32) {
                                        sb.append((char) b);
                                    } else {
                                        sb.append('?');
                                    }
                                    i++;
                                }
                                String sb2 = sb.toString();
                                try {
                                    c1218b.close();
                                } catch (IOException e3) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                }
                                return sb2;
                            case 3:
                                int[] iArr = new int[this.f6005b];
                                while (i < this.f6005b) {
                                    iArr[i] = c1218b.readUnsignedShort();
                                    i++;
                                }
                                try {
                                    c1218b.close();
                                } catch (IOException e4) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                }
                                return iArr;
                            case 4:
                                long[] jArr = new long[this.f6005b];
                                while (i < this.f6005b) {
                                    jArr[i] = c1218b.m21233l();
                                    i++;
                                }
                                try {
                                    c1218b.close();
                                } catch (IOException e5) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                                }
                                return jArr;
                            case 5:
                                C1221e[] c1221eArr = new C1221e[this.f6005b];
                                while (i < this.f6005b) {
                                    c1221eArr[i] = new C1221e(c1218b.m21233l(), c1218b.m21233l());
                                    i++;
                                }
                                try {
                                    c1218b.close();
                                } catch (IOException e6) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                                }
                                return c1221eArr;
                            case 8:
                                int[] iArr2 = new int[this.f6005b];
                                while (i < this.f6005b) {
                                    iArr2[i] = c1218b.readShort();
                                    i++;
                                }
                                try {
                                    c1218b.close();
                                } catch (IOException e7) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                                }
                                return iArr2;
                            case 9:
                                int[] iArr3 = new int[this.f6005b];
                                while (i < this.f6005b) {
                                    iArr3[i] = c1218b.readInt();
                                    i++;
                                }
                                try {
                                    c1218b.close();
                                } catch (IOException e8) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e8);
                                }
                                return iArr3;
                            case 10:
                                C1221e[] c1221eArr2 = new C1221e[this.f6005b];
                                while (i < this.f6005b) {
                                    c1221eArr2[i] = new C1221e(c1218b.readInt(), c1218b.readInt());
                                    i++;
                                }
                                try {
                                    c1218b.close();
                                } catch (IOException e9) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e9);
                                }
                                return c1221eArr2;
                            case 11:
                                double[] dArr = new double[this.f6005b];
                                while (i < this.f6005b) {
                                    dArr[i] = c1218b.readFloat();
                                    i++;
                                }
                                try {
                                    c1218b.close();
                                } catch (IOException e10) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                }
                                return dArr;
                            case 12:
                                double[] dArr2 = new double[this.f6005b];
                                while (i < this.f6005b) {
                                    dArr2[i] = c1218b.readDouble();
                                    i++;
                                }
                                try {
                                    c1218b.close();
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                }
                                return dArr2;
                            default:
                                try {
                                    c1218b.close();
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                }
                                return null;
                        }
                    } catch (IOException e13) {
                        e = e13;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (c1218b != null) {
                            try {
                                c1218b.close();
                            } catch (IOException e14) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e15) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                        }
                    }
                    throw th;
                }
            } catch (IOException e16) {
                e = e16;
                c1218b = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                }
                throw th;
            }
        }

        public String toString() {
            return "(" + C1216a.f5921B[this.f6004a] + ", data length:" + this.f6007d.length + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.k.a.a$d */
    /* loaded from: classes.dex */
    public static class C1220d {

        /* renamed from: a */
        public final int f6008a;

        /* renamed from: b */
        public final String f6009b;

        /* renamed from: c */
        public final int f6010c;

        /* renamed from: d */
        public final int f6011d;

        C1220d(String str, int i, int i2) {
            this.f6009b = str;
            this.f6008a = i;
            this.f6010c = i2;
            this.f6011d = -1;
        }

        C1220d(String str, int i, int i2, int i3) {
            this.f6009b = str;
            this.f6008a = i;
            this.f6010c = i2;
            this.f6011d = i3;
        }

        /* renamed from: a */
        boolean m21221a(int i) {
            int i2;
            int i3 = this.f6010c;
            if (i3 == 7 || i == 7 || i3 == i || (i2 = this.f6011d) == i) {
                return true;
            }
            if ((i3 == 4 || i2 == 4) && i == 3) {
                return true;
            }
            if ((i3 == 9 || i2 == 9) && i == 8) {
                return true;
            }
            return (i3 == 12 || i2 == 12) && i == 11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.k.a.a$e */
    /* loaded from: classes.dex */
    public static class C1221e {

        /* renamed from: a */
        public final long f6012a;

        /* renamed from: b */
        public final long f6013b;

        C1221e(long j, long j2) {
            if (j2 == 0) {
                this.f6012a = 0L;
                this.f6013b = 1L;
                return;
            }
            this.f6012a = j;
            this.f6013b = j2;
        }

        /* renamed from: a */
        public double m21220a() {
            return this.f6012a / this.f6013b;
        }

        public String toString() {
            return this.f6012a + "/" + this.f6013b;
        }
    }

    static {
        C1220d[] c1220dArr;
        C1220d[] c1220dArr2 = {new C1220d("NewSubfileType", 254, 4), new C1220d("SubfileType", 255, 4), new C1220d("ImageWidth", LogType.UNEXP, 3, 4), new C1220d("ImageLength", 257, 3, 4), new C1220d("BitsPerSample", 258, 3), new C1220d("Compression", 259, 3), new C1220d("PhotometricInterpretation", 262, 3), new C1220d("ImageDescription", SubsamplingScaleImageView.ORIENTATION_270, 2), new C1220d("Make", 271, 2), new C1220d("Model", 272, 2), new C1220d("StripOffsets", 273, 3, 4), new C1220d("Orientation", 274, 3), new C1220d("SamplesPerPixel", 277, 3), new C1220d("RowsPerStrip", 278, 3, 4), new C1220d("StripByteCounts", 279, 3, 4), new C1220d("XResolution", 282, 5), new C1220d("YResolution", 283, 5), new C1220d("PlanarConfiguration", 284, 3), new C1220d("ResolutionUnit", 296, 3), new C1220d("TransferFunction", 301, 3), new C1220d("Software", 305, 2), new C1220d("DateTime", 306, 2), new C1220d("Artist", 315, 2), new C1220d("WhitePoint", 318, 5), new C1220d("PrimaryChromaticities", 319, 5), new C1220d("SubIFDPointer", 330, 4), new C1220d("JPEGInterchangeFormat", 513, 4), new C1220d("JPEGInterchangeFormatLength", 514, 4), new C1220d("YCbCrCoefficients", 529, 5), new C1220d("YCbCrSubSampling", 530, 3), new C1220d("YCbCrPositioning", 531, 3), new C1220d("ReferenceBlackWhite", 532, 5), new C1220d("Copyright", 33432, 2), new C1220d("ExifIFDPointer", 34665, 4), new C1220d("GPSInfoIFDPointer", 34853, 4), new C1220d("SensorTopBorder", 4, 4), new C1220d("SensorLeftBorder", 5, 4), new C1220d("SensorBottomBorder", 6, 4), new C1220d("SensorRightBorder", 7, 4), new C1220d("ISO", 23, 3), new C1220d("JpgFromRaw", 46, 7), new C1220d("Xmp", 700, 1)};
        f5924E = c1220dArr2;
        C1220d[] c1220dArr3 = {new C1220d("ExposureTime", 33434, 5), new C1220d("FNumber", 33437, 5), new C1220d("ExposureProgram", 34850, 3), new C1220d("SpectralSensitivity", 34852, 2), new C1220d("PhotographicSensitivity", 34855, 3), new C1220d("OECF", 34856, 7), new C1220d("SensitivityType", 34864, 3), new C1220d("StandardOutputSensitivity", 34865, 4), new C1220d("RecommendedExposureIndex", 34866, 4), new C1220d("ISOSpeed", 34867, 4), new C1220d("ISOSpeedLatitudeyyy", 34868, 4), new C1220d("ISOSpeedLatitudezzz", 34869, 4), new C1220d("ExifVersion", 36864, 2), new C1220d("DateTimeOriginal", 36867, 2), new C1220d("DateTimeDigitized", 36868, 2), new C1220d("OffsetTime", 36880, 2), new C1220d("OffsetTimeOriginal", 36881, 2), new C1220d("OffsetTimeDigitized", 36882, 2), new C1220d("ComponentsConfiguration", 37121, 7), new C1220d("CompressedBitsPerPixel", 37122, 5), new C1220d("ShutterSpeedValue", 37377, 10), new C1220d("ApertureValue", 37378, 5), new C1220d("BrightnessValue", 37379, 10), new C1220d("ExposureBiasValue", 37380, 10), new C1220d("MaxApertureValue", 37381, 5), new C1220d("SubjectDistance", 37382, 5), new C1220d("MeteringMode", 37383, 3), new C1220d("LightSource", 37384, 3), new C1220d("Flash", 37385, 3), new C1220d("FocalLength", 37386, 5), new C1220d("SubjectArea", 37396, 3), new C1220d("MakerNote", 37500, 7), new C1220d("UserComment", 37510, 7), new C1220d("SubSecTime", 37520, 2), new C1220d("SubSecTimeOriginal", 37521, 2), new C1220d("SubSecTimeDigitized", 37522, 2), new C1220d("FlashpixVersion", 40960, 7), new C1220d("ColorSpace", 40961, 3), new C1220d("PixelXDimension", 40962, 3, 4), new C1220d("PixelYDimension", 40963, 3, 4), new C1220d("RelatedSoundFile", 40964, 2), new C1220d("InteroperabilityIFDPointer", 40965, 4), new C1220d("FlashEnergy", 41483, 5), new C1220d("SpatialFrequencyResponse", 41484, 7), new C1220d("FocalPlaneXResolution", 41486, 5), new C1220d("FocalPlaneYResolution", 41487, 5), new C1220d("FocalPlaneResolutionUnit", 41488, 3), new C1220d("SubjectLocation", 41492, 3), new C1220d("ExposureIndex", 41493, 5), new C1220d("SensingMethod", 41495, 3), new C1220d("FileSource", 41728, 7), new C1220d("SceneType", 41729, 7), new C1220d("CFAPattern", 41730, 7), new C1220d("CustomRendered", 41985, 3), new C1220d("ExposureMode", 41986, 3), new C1220d("WhiteBalance", 41987, 3), new C1220d("DigitalZoomRatio", 41988, 5), new C1220d("FocalLengthIn35mmFilm", 41989, 3), new C1220d("SceneCaptureType", 41990, 3), new C1220d("GainControl", 41991, 3), new C1220d("Contrast", 41992, 3), new C1220d("Saturation", 41993, 3), new C1220d("Sharpness", 41994, 3), new C1220d("DeviceSettingDescription", 41995, 7), new C1220d("SubjectDistanceRange", 41996, 3), new C1220d("ImageUniqueID", 42016, 2), new C1220d("CameraOwnerName", 42032, 2), new C1220d("BodySerialNumber", 42033, 2), new C1220d("LensSpecification", 42034, 5), new C1220d("LensMake", 42035, 2), new C1220d("LensModel", 42036, 2), new C1220d("Gamma", 42240, 5), new C1220d("DNGVersion", 50706, 1), new C1220d("DefaultCropSize", 50720, 3, 4)};
        f5925F = c1220dArr3;
        C1220d[] c1220dArr4 = {new C1220d("GPSVersionID", 0, 1), new C1220d("GPSLatitudeRef", 1, 2), new C1220d("GPSLatitude", 2, 5), new C1220d("GPSLongitudeRef", 3, 2), new C1220d("GPSLongitude", 4, 5), new C1220d("GPSAltitudeRef", 5, 1), new C1220d("GPSAltitude", 6, 5), new C1220d("GPSTimeStamp", 7, 5), new C1220d("GPSSatellites", 8, 2), new C1220d("GPSStatus", 9, 2), new C1220d("GPSMeasureMode", 10, 2), new C1220d("GPSDOP", 11, 5), new C1220d("GPSSpeedRef", 12, 2), new C1220d("GPSSpeed", 13, 5), new C1220d("GPSTrackRef", 14, 2), new C1220d("GPSTrack", 15, 5), new C1220d("GPSImgDirectionRef", 16, 2), new C1220d("GPSImgDirection", 17, 5), new C1220d("GPSMapDatum", 18, 2), new C1220d("GPSDestLatitudeRef", 19, 2), new C1220d("GPSDestLatitude", 20, 5), new C1220d("GPSDestLongitudeRef", 21, 2), new C1220d("GPSDestLongitude", 22, 5), new C1220d("GPSDestBearingRef", 23, 2), new C1220d("GPSDestBearing", 24, 5), new C1220d("GPSDestDistanceRef", 25, 2), new C1220d("GPSDestDistance", 26, 5), new C1220d("GPSProcessingMethod", 27, 7), new C1220d("GPSAreaInformation", 28, 7), new C1220d("GPSDateStamp", 29, 2), new C1220d("GPSDifferential", 30, 3), new C1220d("GPSHPositioningError", 31, 5)};
        f5926G = c1220dArr4;
        C1220d[] c1220dArr5 = {new C1220d("InteroperabilityIndex", 1, 2)};
        f5927H = c1220dArr5;
        C1220d[] c1220dArr6 = {new C1220d("NewSubfileType", 254, 4), new C1220d("SubfileType", 255, 4), new C1220d("ThumbnailImageWidth", LogType.UNEXP, 3, 4), new C1220d("ThumbnailImageLength", 257, 3, 4), new C1220d("BitsPerSample", 258, 3), new C1220d("Compression", 259, 3), new C1220d("PhotometricInterpretation", 262, 3), new C1220d("ImageDescription", SubsamplingScaleImageView.ORIENTATION_270, 2), new C1220d("Make", 271, 2), new C1220d("Model", 272, 2), new C1220d("StripOffsets", 273, 3, 4), new C1220d("ThumbnailOrientation", 274, 3), new C1220d("SamplesPerPixel", 277, 3), new C1220d("RowsPerStrip", 278, 3, 4), new C1220d("StripByteCounts", 279, 3, 4), new C1220d("XResolution", 282, 5), new C1220d("YResolution", 283, 5), new C1220d("PlanarConfiguration", 284, 3), new C1220d("ResolutionUnit", 296, 3), new C1220d("TransferFunction", 301, 3), new C1220d("Software", 305, 2), new C1220d("DateTime", 306, 2), new C1220d("Artist", 315, 2), new C1220d("WhitePoint", 318, 5), new C1220d("PrimaryChromaticities", 319, 5), new C1220d("SubIFDPointer", 330, 4), new C1220d("JPEGInterchangeFormat", 513, 4), new C1220d("JPEGInterchangeFormatLength", 514, 4), new C1220d("YCbCrCoefficients", 529, 5), new C1220d("YCbCrSubSampling", 530, 3), new C1220d("YCbCrPositioning", 531, 3), new C1220d("ReferenceBlackWhite", 532, 5), new C1220d("Copyright", 33432, 2), new C1220d("ExifIFDPointer", 34665, 4), new C1220d("GPSInfoIFDPointer", 34853, 4), new C1220d("DNGVersion", 50706, 1), new C1220d("DefaultCropSize", 50720, 3, 4)};
        f5928I = c1220dArr6;
        C1220d[] c1220dArr7 = {new C1220d("ThumbnailImage", LogType.UNEXP, 7), new C1220d("CameraSettingsIFDPointer", 8224, 4), new C1220d("ImageProcessingIFDPointer", 8256, 4)};
        f5930K = c1220dArr7;
        C1220d[] c1220dArr8 = {new C1220d("PreviewImageStart", 257, 4), new C1220d("PreviewImageLength", 258, 4)};
        f5931L = c1220dArr8;
        C1220d[] c1220dArr9 = {new C1220d("AspectFrame", 4371, 3)};
        f5932M = c1220dArr9;
        C1220d[] c1220dArr10 = {new C1220d("ColorSpace", 55, 3)};
        f5933N = c1220dArr10;
        C1220d[][] c1220dArr11 = {c1220dArr2, c1220dArr3, c1220dArr4, c1220dArr5, c1220dArr6, c1220dArr2, c1220dArr7, c1220dArr8, c1220dArr9, c1220dArr10};
        f5934O = c1220dArr11;
        f5938S = new HashMap[c1220dArr11.length];
        f5939T = new HashMap[c1220dArr11.length];
        Charset forName = Charset.forName("US-ASCII");
        f5942W = forName;
        f5943X = "Exif\u0000\u0000".getBytes(forName);
        f5944Y = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
        f5920A = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            C1220d[][] c1220dArr12 = f5934O;
            if (i >= c1220dArr12.length) {
                HashMap<Integer, Integer> hashMap = f5941V;
                C1220d[] c1220dArr13 = f5935P;
                hashMap.put(Integer.valueOf(c1220dArr13[0].f6008a), 5);
                hashMap.put(Integer.valueOf(c1220dArr13[1].f6008a), 1);
                hashMap.put(Integer.valueOf(c1220dArr13[2].f6008a), 2);
                hashMap.put(Integer.valueOf(c1220dArr13[3].f6008a), 3);
                hashMap.put(Integer.valueOf(c1220dArr13[4].f6008a), 7);
                hashMap.put(Integer.valueOf(c1220dArr13[5].f6008a), 8);
                f5945Z = Pattern.compile(".*[1-9].*");
                f5947a0 = Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
                return;
            }
            f5938S[i] = new HashMap<>();
            f5939T[i] = new HashMap<>();
            for (C1220d c1220d : c1220dArr12[i]) {
                f5938S[i].put(Integer.valueOf(c1220d.f6008a), c1220d);
                f5939T[i].put(c1220d.f6009b, c1220d);
            }
            i++;
        }
    }

    public C1216a(InputStream inputStream) {
        this(inputStream, false);
    }

    private C1216a(InputStream inputStream, boolean z) {
        C1220d[][] c1220dArr = f5934O;
        this.f5978g0 = new HashMap[c1220dArr.length];
        this.f5979h0 = new HashSet(c1220dArr.length);
        this.f5980i0 = ByteOrder.BIG_ENDIAN;
        Objects.requireNonNull(inputStream, "inputStream cannot be null");
        this.f5973b0 = null;
        if (z) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            if (!m21243u(bufferedInputStream)) {
                Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
                return;
            }
            this.f5977f0 = true;
            this.f5975d0 = null;
            this.f5974c0 = null;
            inputStream = bufferedInputStream;
        } else {
            if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f5975d0 = (AssetManager.AssetInputStream) inputStream;
            } else {
                if (inputStream instanceof FileInputStream) {
                    FileInputStream fileInputStream = (FileInputStream) inputStream;
                    if (m21279B(fileInputStream.getFD())) {
                        this.f5975d0 = null;
                        this.f5974c0 = fileInputStream.getFD();
                    }
                }
                this.f5975d0 = null;
            }
            this.f5974c0 = null;
        }
        m21275F(inputStream);
    }

    public C1216a(String str) {
        C1220d[][] c1220dArr = f5934O;
        this.f5978g0 = new HashMap[c1220dArr.length];
        this.f5979h0 = new HashSet(c1220dArr.length);
        this.f5980i0 = ByteOrder.BIG_ENDIAN;
        Objects.requireNonNull(str, "filename cannot be null");
        m21244t(str);
    }

    /* renamed from: A */
    private boolean m21280A(byte[] bArr) {
        boolean z = false;
        C1218b c1218b = null;
        try {
            C1218b c1218b2 = new C1218b(bArr);
            try {
                ByteOrder m21272I = m21272I(c1218b2);
                this.f5980i0 = m21272I;
                c1218b2.m21236C(m21272I);
                if (c1218b2.readShort() == 85) {
                    z = true;
                }
                c1218b2.close();
                return z;
            } catch (Exception unused) {
                c1218b = c1218b2;
                if (c1218b != null) {
                    c1218b.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                c1218b = c1218b2;
                if (c1218b != null) {
                    c1218b.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: B */
    private static boolean m21279B(FileDescriptor fileDescriptor) {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
                return true;
            } catch (Exception unused) {
                if (f5946a) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
            }
        }
        return false;
    }

    /* renamed from: C */
    private boolean m21278C(HashMap hashMap) {
        C1219c c1219c;
        int m21224i;
        C1219c c1219c2 = (C1219c) hashMap.get("BitsPerSample");
        if (c1219c2 != null) {
            int[] iArr = (int[]) c1219c2.m21222k(this.f5980i0);
            int[] iArr2 = f5950d;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f5976e0 == 3 && (c1219c = (C1219c) hashMap.get("PhotometricInterpretation")) != null && (((m21224i = c1219c.m21224i(this.f5980i0)) == 1 && Arrays.equals(iArr, f5952f)) || (m21224i == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (f5946a) {
            Log.d("ExifInterface", "Unsupported data type value");
            return false;
        }
        return false;
    }

    /* renamed from: D */
    private boolean m21277D(HashMap hashMap) {
        C1219c c1219c = (C1219c) hashMap.get("ImageLength");
        C1219c c1219c2 = (C1219c) hashMap.get("ImageWidth");
        if (c1219c == null || c1219c2 == null) {
            return false;
        }
        return c1219c.m21224i(this.f5980i0) <= 512 && c1219c2.m21224i(this.f5980i0) <= 512;
    }

    /* renamed from: E */
    private boolean m21276E(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = f5963q;
            if (i >= bArr2.length) {
                int i2 = 0;
                while (true) {
                    byte[] bArr3 = f5964r;
                    if (i2 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f5963q.length + i2 + 4] != bArr3[i2]) {
                        return false;
                    }
                    i2++;
                }
            } else if (bArr[i] != bArr2[i]) {
                return false;
            } else {
                i++;
            }
        }
    }

    /* renamed from: F */
    private void m21275F(InputStream inputStream) {
        Objects.requireNonNull(inputStream, "inputstream shouldn't be null");
        for (int i = 0; i < f5934O.length; i++) {
            try {
                try {
                    this.f5978g0[i] = new HashMap<>();
                } catch (IOException e) {
                    this.f5993v0 = false;
                    boolean z = f5946a;
                    if (z) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                    }
                    m21263a();
                    if (!z) {
                        return;
                    }
                }
            } finally {
                m21263a();
                if (f5946a) {
                    m21273H();
                }
            }
        }
        if (!this.f5977f0) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f5976e0 = m21254j(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        C1218b c1218b = new C1218b(inputStream);
        if (!this.f5977f0) {
            switch (this.f5976e0) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 5:
                case 6:
                case 8:
                case 11:
                    m21250n(c1218b);
                    break;
                case 4:
                    m21255i(c1218b, 0, 0);
                    break;
                case 7:
                    m21253k(c1218b);
                    break;
                case 9:
                    m21251m(c1218b);
                    break;
                case 10:
                    m21249o(c1218b);
                    break;
                case 12:
                    m21256h(c1218b);
                    break;
                case 13:
                    m21252l(c1218b);
                    break;
                case 14:
                    m21247q(c1218b);
                    break;
            }
        } else {
            m21248p(c1218b);
        }
        m21268M(c1218b);
        this.f5993v0 = true;
    }

    /* renamed from: G */
    private void m21274G(C1218b c1218b, int i) {
        ByteOrder m21272I = m21272I(c1218b);
        this.f5980i0 = m21272I;
        c1218b.m21236C(m21272I);
        int readUnsignedShort = c1218b.readUnsignedShort();
        int i2 = this.f5976e0;
        if (i2 != 7 && i2 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = c1218b.readInt();
        if (readInt < 8 || readInt >= i) {
            throw new IOException("Invalid first Ifd offset: " + readInt);
        }
        int i3 = readInt - 8;
        if (i3 <= 0 || c1218b.skipBytes(i3) == i3) {
            return;
        }
        throw new IOException("Couldn't jump to first Ifd: " + i3);
    }

    /* renamed from: H */
    private void m21273H() {
        for (int i = 0; i < this.f5978g0.length; i++) {
            Log.d("ExifInterface", "The size of tag group[" + i + "]: " + this.f5978g0[i].size());
            for (Map.Entry<String, C1219c> entry : this.f5978g0[i].entrySet()) {
                C1219c value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.m21223j(this.f5980i0) + "'");
            }
        }
    }

    /* renamed from: I */
    private ByteOrder m21272I(C1218b c1218b) {
        short readShort = c1218b.readShort();
        if (readShort == 18761) {
            if (f5946a) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        } else if (readShort == 19789) {
            if (f5946a) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        } else {
            throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
        }
    }

    /* renamed from: J */
    private void m21271J(byte[] bArr, int i) {
        C1218b c1218b = new C1218b(bArr);
        m21274G(c1218b, bArr.length);
        m21270K(c1218b, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02db  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m21270K(C1218b c1218b, int i) {
        StringBuilder sb;
        String str;
        String str2;
        short s;
        int[] iArr;
        long j;
        boolean z;
        StringBuilder sb2;
        short s2;
        C1220d c1220d;
        long j2;
        int i2;
        int i3;
        int i4;
        long j3;
        int readUnsignedShort;
        String str3;
        int i5 = i;
        this.f5979h0.add(Integer.valueOf(c1218b.f6003f));
        if (c1218b.f6003f + 2 > c1218b.f6002e) {
            return;
        }
        short readShort = c1218b.readShort();
        String str4 = "ExifInterface";
        if (f5946a) {
            Log.d(str4, "numberOfDirectoryEntry: " + ((int) readShort));
        }
        if (c1218b.f6003f + (readShort * 12) > c1218b.f6002e || readShort <= 0) {
            return;
        }
        char c = 0;
        short s3 = 0;
        while (s3 < readShort) {
            int readUnsignedShort2 = c1218b.readUnsignedShort();
            int readUnsignedShort3 = c1218b.readUnsignedShort();
            int readInt = c1218b.readInt();
            long m21234d = c1218b.m21234d() + 4;
            C1220d c1220d2 = f5938S[i5].get(Integer.valueOf(readUnsignedShort2));
            boolean z2 = f5946a;
            if (z2) {
                Object[] objArr = new Object[5];
                objArr[c] = Integer.valueOf(i);
                objArr[1] = Integer.valueOf(readUnsignedShort2);
                objArr[2] = c1220d2 != null ? c1220d2.f6009b : null;
                objArr[3] = Integer.valueOf(readUnsignedShort3);
                objArr[4] = Integer.valueOf(readInt);
                Log.d(str4, String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", objArr));
            }
            if (c1220d2 == null) {
                if (z2) {
                    sb2 = new StringBuilder();
                    sb2.append("Skip the tag entry since tag number is not defined: ");
                    sb2.append(readUnsignedShort2);
                    Log.d(str4, sb2.toString());
                }
                str2 = str4;
                s = s3;
            } else {
                if (readUnsignedShort3 > 0) {
                    if (readUnsignedShort3 < f5922C.length) {
                        if (!c1220d2.m21221a(readUnsignedShort3)) {
                            if (z2) {
                                sb2 = new StringBuilder();
                                sb2.append("Skip the tag entry since data format (");
                                sb2.append(f5921B[readUnsignedShort3]);
                                sb2.append(") is unexpected for tag: ");
                                sb2.append(c1220d2.f6009b);
                                Log.d(str4, sb2.toString());
                            }
                            str2 = str4;
                            s = s3;
                        } else {
                            if (readUnsignedShort3 == 7) {
                                readUnsignedShort3 = c1220d2.f6010c;
                            }
                            str2 = str4;
                            s = s3;
                            j = readInt * iArr[readUnsignedShort3];
                            if (j < 0 || j > 2147483647L) {
                                if (z2) {
                                    Log.d(str2, "Skip the tag entry since the number of components is invalid: " + readInt);
                                }
                                z = false;
                                if (!z) {
                                    c1218b.m21237B(m21234d);
                                    s2 = readShort;
                                } else {
                                    if (j > 4) {
                                        int readInt2 = c1218b.readInt();
                                        s2 = readShort;
                                        if (z2) {
                                            StringBuilder sb3 = new StringBuilder();
                                            i3 = readUnsignedShort3;
                                            sb3.append("seek to data offset: ");
                                            sb3.append(readInt2);
                                            Log.d(str2, sb3.toString());
                                        } else {
                                            i3 = readUnsignedShort3;
                                        }
                                        int i6 = this.f5976e0;
                                        if (i6 == 7) {
                                            if ("MakerNote".equals(c1220d2.f6009b)) {
                                                this.f5989r0 = readInt2;
                                            } else if (i5 == 6 && "ThumbnailImage".equals(c1220d2.f6009b)) {
                                                this.f5990s0 = readInt2;
                                                this.f5991t0 = readInt;
                                                C1219c m21227f = C1219c.m21227f(6, this.f5980i0);
                                                i4 = readInt;
                                                C1219c m21231b = C1219c.m21231b(this.f5990s0, this.f5980i0);
                                                i2 = readUnsignedShort2;
                                                C1219c m21231b2 = C1219c.m21231b(this.f5991t0, this.f5980i0);
                                                this.f5978g0[4].put("Compression", m21227f);
                                                this.f5978g0[4].put("JPEGInterchangeFormat", m21231b);
                                                this.f5978g0[4].put("JPEGInterchangeFormatLength", m21231b2);
                                            }
                                            i2 = readUnsignedShort2;
                                            i4 = readInt;
                                        } else {
                                            i2 = readUnsignedShort2;
                                            i4 = readInt;
                                            if (i6 == 10 && "JpgFromRaw".equals(c1220d2.f6009b)) {
                                                this.f5992u0 = readInt2;
                                            }
                                        }
                                        long j4 = readInt2;
                                        c1220d = c1220d2;
                                        j2 = j;
                                        if (j4 + j <= c1218b.f6002e) {
                                            c1218b.m21237B(j4);
                                        } else {
                                            if (z2) {
                                                Log.d(str2, "Skip the tag entry since data offset is invalid: " + readInt2);
                                            }
                                            c1218b.m21237B(m21234d);
                                        }
                                    } else {
                                        s2 = readShort;
                                        c1220d = c1220d2;
                                        j2 = j;
                                        i2 = readUnsignedShort2;
                                        i3 = readUnsignedShort3;
                                        i4 = readInt;
                                    }
                                    Integer num = f5941V.get(Integer.valueOf(i2));
                                    if (z2) {
                                        StringBuilder sb4 = new StringBuilder();
                                        sb4.append("nextIfdType: ");
                                        sb4.append(num);
                                        sb4.append(" byteCount: ");
                                        j3 = j2;
                                        sb4.append(j3);
                                        Log.d(str2, sb4.toString());
                                    } else {
                                        j3 = j2;
                                    }
                                    if (num != null) {
                                        long j5 = -1;
                                        int i7 = i3;
                                        if (i7 != 3) {
                                            if (i7 == 4) {
                                                j5 = c1218b.m21233l();
                                            } else if (i7 == 8) {
                                                readUnsignedShort = c1218b.readShort();
                                            } else if (i7 == 9 || i7 == 13) {
                                                readUnsignedShort = c1218b.readInt();
                                            }
                                            if (z2) {
                                                Log.d(str2, String.format("Offset: %d, tagName: %s", Long.valueOf(j5), c1220d.f6009b));
                                            }
                                            if (j5 > 0 || j5 >= c1218b.f6002e) {
                                                if (z2) {
                                                    str3 = "Skip jump into the IFD since its offset is invalid: " + j5;
                                                    Log.d(str2, str3);
                                                }
                                            } else if (!this.f5979h0.contains(Integer.valueOf((int) j5))) {
                                                c1218b.m21237B(j5);
                                                m21270K(c1218b, num.intValue());
                                            } else if (z2) {
                                                str3 = "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")";
                                                Log.d(str2, str3);
                                            }
                                            s3 = (short) (s + 1);
                                            i5 = i;
                                            str4 = str2;
                                            readShort = s2;
                                            c = 0;
                                        } else {
                                            readUnsignedShort = c1218b.readUnsignedShort();
                                        }
                                        j5 = readUnsignedShort;
                                        if (z2) {
                                        }
                                        if (j5 > 0) {
                                        }
                                        if (z2) {
                                        }
                                    } else {
                                        C1220d c1220d3 = c1220d;
                                        int m21234d2 = c1218b.m21234d() + this.f5988q0;
                                        byte[] bArr = new byte[(int) j3];
                                        c1218b.readFully(bArr);
                                        C1219c c1219c = new C1219c(i3, i4, m21234d2, bArr);
                                        this.f5978g0[i].put(c1220d3.f6009b, c1219c);
                                        if ("DNGVersion".equals(c1220d3.f6009b)) {
                                            this.f5976e0 = 3;
                                        }
                                        if ((("Make".equals(c1220d3.f6009b) || "Model".equals(c1220d3.f6009b)) && c1219c.m21223j(this.f5980i0).contains("PENTAX")) || ("Compression".equals(c1220d3.f6009b) && c1219c.m21224i(this.f5980i0) == 65535)) {
                                            this.f5976e0 = 8;
                                        }
                                        if (c1218b.m21234d() == m21234d) {
                                            s3 = (short) (s + 1);
                                            i5 = i;
                                            str4 = str2;
                                            readShort = s2;
                                            c = 0;
                                        }
                                    }
                                    c1218b.m21237B(m21234d);
                                    s3 = (short) (s + 1);
                                    i5 = i;
                                    str4 = str2;
                                    readShort = s2;
                                    c = 0;
                                }
                                s3 = (short) (s + 1);
                                i5 = i;
                                str4 = str2;
                                readShort = s2;
                                c = 0;
                            } else {
                                z = true;
                                if (!z) {
                                }
                                s3 = (short) (s + 1);
                                i5 = i;
                                str4 = str2;
                                readShort = s2;
                                c = 0;
                            }
                        }
                    }
                }
                str2 = str4;
                s = s3;
                if (z2) {
                    Log.d(str2, "Skip the tag entry since data format is invalid: " + readUnsignedShort3);
                }
            }
            j = 0;
            z = false;
            if (!z) {
            }
            s3 = (short) (s + 1);
            i5 = i;
            str4 = str2;
            readShort = s2;
            c = 0;
        }
        String str5 = str4;
        if (c1218b.m21234d() + 4 > c1218b.f6002e) {
            return;
        }
        int readInt3 = c1218b.readInt();
        boolean z3 = f5946a;
        if (z3) {
            Log.d(str5, String.format("nextIfdOffset: %d", Integer.valueOf(readInt3)));
        }
        long j6 = readInt3;
        if (j6 <= 0 || readInt3 >= c1218b.f6002e) {
            if (!z3) {
                return;
            }
            sb = new StringBuilder();
            str = "Stop reading file since a wrong offset may cause an infinite loop: ";
        } else if (!this.f5979h0.contains(Integer.valueOf(readInt3))) {
            c1218b.m21237B(j6);
            if (this.f5978g0[4].isEmpty()) {
                m21270K(c1218b, 4);
                return;
            } else if (!this.f5978g0[5].isEmpty()) {
                return;
            } else {
                m21270K(c1218b, 5);
                return;
            }
        } else if (!z3) {
            return;
        } else {
            sb = new StringBuilder();
            str = "Stop reading file since re-reading an IFD may cause an infinite loop: ";
        }
        sb.append(str);
        sb.append(readInt3);
        Log.d(str5, sb.toString());
    }

    /* renamed from: L */
    private void m21269L(C1218b c1218b, int i) {
        C1219c c1219c;
        C1219c c1219c2 = this.f5978g0[i].get("ImageLength");
        C1219c c1219c3 = this.f5978g0[i].get("ImageWidth");
        if ((c1219c2 == null || c1219c3 == null) && (c1219c = this.f5978g0[i].get("JPEGInterchangeFormat")) != null) {
            m21255i(c1218b, c1219c.m21224i(this.f5980i0), i);
        }
    }

    /* renamed from: M */
    private void m21268M(C1218b c1218b) {
        HashMap<String, C1219c> hashMap = this.f5978g0[4];
        C1219c c1219c = hashMap.get("Compression");
        if (c1219c != null) {
            int m21224i = c1219c.m21224i(this.f5980i0);
            this.f5987p0 = m21224i;
            if (m21224i != 1) {
                if (m21224i != 6) {
                    if (m21224i != 7) {
                        return;
                    }
                }
            }
            if (!m21278C(hashMap)) {
                return;
            }
            m21245s(c1218b, hashMap);
            return;
        }
        this.f5987p0 = 6;
        m21246r(c1218b, hashMap);
    }

    /* renamed from: N */
    private static boolean m21267N(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr.length < bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: O */
    private void m21266O(int i, int i2) {
        String str;
        if (this.f5978g0[i].isEmpty() || this.f5978g0[i2].isEmpty()) {
            if (!f5946a) {
                return;
            }
            Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
            return;
        }
        C1219c c1219c = this.f5978g0[i].get("ImageLength");
        C1219c c1219c2 = this.f5978g0[i].get("ImageWidth");
        C1219c c1219c3 = this.f5978g0[i2].get("ImageLength");
        C1219c c1219c4 = this.f5978g0[i2].get("ImageWidth");
        if (c1219c == null || c1219c2 == null) {
            if (!f5946a) {
                return;
            }
            str = "First image does not contain valid size information";
        } else if (c1219c3 != null && c1219c4 != null) {
            int m21224i = c1219c.m21224i(this.f5980i0);
            int m21224i2 = c1219c2.m21224i(this.f5980i0);
            int m21224i3 = c1219c3.m21224i(this.f5980i0);
            int m21224i4 = c1219c4.m21224i(this.f5980i0);
            if (m21224i >= m21224i3 || m21224i2 >= m21224i4) {
                return;
            }
            HashMap<String, C1219c>[] hashMapArr = this.f5978g0;
            HashMap<String, C1219c> hashMap = hashMapArr[i];
            hashMapArr[i] = hashMapArr[i2];
            hashMapArr[i2] = hashMap;
            return;
        } else if (!f5946a) {
            return;
        } else {
            str = "Second image does not contain valid size information";
        }
        Log.d("ExifInterface", str);
    }

    /* renamed from: P */
    private void m21265P(C1218b c1218b, int i) {
        StringBuilder sb;
        String arrays;
        C1219c m21227f;
        C1219c m21227f2;
        C1219c c1219c = this.f5978g0[i].get("DefaultCropSize");
        C1219c c1219c2 = this.f5978g0[i].get("SensorTopBorder");
        C1219c c1219c3 = this.f5978g0[i].get("SensorLeftBorder");
        C1219c c1219c4 = this.f5978g0[i].get("SensorBottomBorder");
        C1219c c1219c5 = this.f5978g0[i].get("SensorRightBorder");
        if (c1219c == null) {
            if (c1219c2 == null || c1219c3 == null || c1219c4 == null || c1219c5 == null) {
                m21269L(c1218b, i);
                return;
            }
            int m21224i = c1219c2.m21224i(this.f5980i0);
            int m21224i2 = c1219c4.m21224i(this.f5980i0);
            int m21224i3 = c1219c5.m21224i(this.f5980i0);
            int m21224i4 = c1219c3.m21224i(this.f5980i0);
            if (m21224i2 <= m21224i || m21224i3 <= m21224i4) {
                return;
            }
            C1219c m21227f3 = C1219c.m21227f(m21224i2 - m21224i, this.f5980i0);
            C1219c m21227f4 = C1219c.m21227f(m21224i3 - m21224i4, this.f5980i0);
            this.f5978g0[i].put("ImageLength", m21227f3);
            this.f5978g0[i].put("ImageWidth", m21227f4);
        } else if (c1219c.f6004a == 5) {
            C1221e[] c1221eArr = (C1221e[]) c1219c.m21222k(this.f5980i0);
            if (c1221eArr != null && c1221eArr.length == 2) {
                m21227f = C1219c.m21229d(c1221eArr[0], this.f5980i0);
                m21227f2 = C1219c.m21229d(c1221eArr[1], this.f5980i0);
                this.f5978g0[i].put("ImageWidth", m21227f);
                this.f5978g0[i].put("ImageLength", m21227f2);
                return;
            }
            sb = new StringBuilder();
            sb.append("Invalid crop size values. cropSize=");
            arrays = Arrays.toString(c1221eArr);
            sb.append(arrays);
            Log.w("ExifInterface", sb.toString());
        } else {
            int[] iArr = (int[]) c1219c.m21222k(this.f5980i0);
            if (iArr != null && iArr.length == 2) {
                m21227f = C1219c.m21227f(iArr[0], this.f5980i0);
                m21227f2 = C1219c.m21227f(iArr[1], this.f5980i0);
                this.f5978g0[i].put("ImageWidth", m21227f);
                this.f5978g0[i].put("ImageLength", m21227f2);
                return;
            }
            sb = new StringBuilder();
            sb.append("Invalid crop size values. cropSize=");
            arrays = Arrays.toString(iArr);
            sb.append(arrays);
            Log.w("ExifInterface", sb.toString());
        }
    }

    /* renamed from: Q */
    private void m21264Q() {
        m21266O(0, 5);
        m21266O(0, 4);
        m21266O(5, 4);
        C1219c c1219c = this.f5978g0[1].get("PixelXDimension");
        C1219c c1219c2 = this.f5978g0[1].get("PixelYDimension");
        if (c1219c != null && c1219c2 != null) {
            this.f5978g0[0].put("ImageWidth", c1219c);
            this.f5978g0[0].put("ImageLength", c1219c2);
        }
        if (this.f5978g0[4].isEmpty() && m21277D(this.f5978g0[5])) {
            HashMap<String, C1219c>[] hashMapArr = this.f5978g0;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap<>();
        }
        if (!m21277D(this.f5978g0[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
    }

    /* renamed from: a */
    private void m21263a() {
        String m21259e = m21259e("DateTimeOriginal");
        if (m21259e != null && m21259e("DateTime") == null) {
            this.f5978g0[0].put("DateTime", C1219c.m21232a(m21259e));
        }
        if (m21259e("ImageWidth") == null) {
            this.f5978g0[0].put("ImageWidth", C1219c.m21231b(0L, this.f5980i0));
        }
        if (m21259e("ImageLength") == null) {
            this.f5978g0[0].put("ImageLength", C1219c.m21231b(0L, this.f5980i0));
        }
        if (m21259e("Orientation") == null) {
            this.f5978g0[0].put("Orientation", C1219c.m21231b(0L, this.f5980i0));
        }
        if (m21259e("LightSource") == null) {
            this.f5978g0[1].put("LightSource", C1219c.m21231b(0L, this.f5980i0));
        }
    }

    /* renamed from: b */
    private static String m21262b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            sb.append(String.format("%02x", Byte.valueOf(bArr[i])));
        }
        return sb.toString();
    }

    /* renamed from: c */
    private static void m21261c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: d */
    private static long[] m21260d(Object obj) {
        if (!(obj instanceof int[])) {
            if (!(obj instanceof long[])) {
                return null;
            }
            return (long[]) obj;
        }
        int[] iArr = (int[]) obj;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    /* renamed from: g */
    private C1219c m21257g(String str) {
        Objects.requireNonNull(str, "tag shouldn't be null");
        if ("ISOSpeedRatings".equals(str)) {
            if (f5946a) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < f5934O.length; i++) {
            C1219c c1219c = this.f5978g0[i].get(str);
            if (c1219c != null) {
                return c1219c;
            }
        }
        return null;
    }

    /* renamed from: h */
    private void m21256h(C1218b c1218b) {
        String str;
        String str2;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                mediaMetadataRetriever.setDataSource(new C1217a(c1218b));
            } else {
                FileDescriptor fileDescriptor = this.f5974c0;
                if (fileDescriptor != null) {
                    mediaMetadataRetriever.setDataSource(fileDescriptor);
                } else {
                    String str3 = this.f5973b0;
                    if (str3 == null) {
                        return;
                    }
                    mediaMetadataRetriever.setDataSource(str3);
                }
            }
            String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
            String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
            String str4 = null;
            if ("yes".equals(extractMetadata3)) {
                str4 = mediaMetadataRetriever.extractMetadata(29);
                str = mediaMetadataRetriever.extractMetadata(30);
                str2 = mediaMetadataRetriever.extractMetadata(31);
            } else if ("yes".equals(extractMetadata4)) {
                str4 = mediaMetadataRetriever.extractMetadata(18);
                str = mediaMetadataRetriever.extractMetadata(19);
                str2 = mediaMetadataRetriever.extractMetadata(24);
            } else {
                str = null;
                str2 = null;
            }
            if (str4 != null) {
                this.f5978g0[0].put("ImageWidth", C1219c.m21227f(Integer.parseInt(str4), this.f5980i0));
            }
            if (str != null) {
                this.f5978g0[0].put("ImageLength", C1219c.m21227f(Integer.parseInt(str), this.f5980i0));
            }
            if (str2 != null) {
                int i = 1;
                int parseInt = Integer.parseInt(str2);
                if (parseInt == 90) {
                    i = 6;
                } else if (parseInt == 180) {
                    i = 3;
                } else if (parseInt == 270) {
                    i = 8;
                }
                this.f5978g0[0].put("Orientation", C1219c.m21227f(i, this.f5980i0));
            }
            if (extractMetadata != null && extractMetadata2 != null) {
                int parseInt2 = Integer.parseInt(extractMetadata);
                int parseInt3 = Integer.parseInt(extractMetadata2);
                if (parseInt3 <= 6) {
                    throw new IOException("Invalid exif length");
                }
                c1218b.m21237B(parseInt2);
                byte[] bArr = new byte[6];
                if (c1218b.read(bArr) != 6) {
                    throw new IOException("Can't read identifier");
                }
                int i2 = parseInt2 + 6;
                int i3 = parseInt3 - 6;
                if (!Arrays.equals(bArr, f5943X)) {
                    throw new IOException("Invalid identifier");
                }
                byte[] bArr2 = new byte[i3];
                if (c1218b.read(bArr2) != i3) {
                    throw new IOException("Can't read exif");
                }
                this.f5988q0 = i2;
                m21271J(bArr2, 0);
            }
            if (f5946a) {
                Log.d("ExifInterface", "Heif meta: " + str4 + "x" + str + ", rotation " + str2);
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0199, code lost:
        r20.m21236C(r19.f5980i0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x019e, code lost:
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x018d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c2 A[FALL_THROUGH] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m21255i(C1218b c1218b, int i, int i2) {
        byte readByte;
        byte readByte2;
        int i3;
        if (f5946a) {
            Log.d("ExifInterface", "getJpegAttributes starting with: " + c1218b);
        }
        c1218b.m21236C(ByteOrder.BIG_ENDIAN);
        c1218b.m21237B(i);
        byte b = -1;
        if (c1218b.readByte() != -1) {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
        }
        int i4 = 1;
        int i5 = i + 1;
        if (c1218b.readByte() != -40) {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
        }
        int i6 = i5 + 1;
        while (true) {
            if (c1218b.readByte() != b) {
                throw new IOException("Invalid marker:" + Integer.toHexString(readByte2 & 255));
            }
            int i7 = i6 + i4;
            byte readByte3 = c1218b.readByte();
            boolean z = f5946a;
            if (z) {
                Log.d("ExifInterface", "Found JPEG segment indicator: " + Integer.toHexString(readByte3 & 255));
            }
            int i8 = i7 + i4;
            if (readByte3 != -39 && readByte3 != -38) {
                int readUnsignedShort = c1218b.readUnsignedShort() - 2;
                int i9 = i8 + 2;
                if (z) {
                    Log.d("ExifInterface", "JPEG segment: " + Integer.toHexString(readByte3 & 255) + " (length: " + (readUnsignedShort + 2) + ")");
                }
                if (readUnsignedShort < 0) {
                    throw new IOException("Invalid length");
                }
                if (readByte3 == -31) {
                    byte[] bArr = new byte[readUnsignedShort];
                    c1218b.readFully(bArr);
                    i3 = i9 + readUnsignedShort;
                    byte[] bArr2 = f5943X;
                    if (m21267N(bArr, bArr2)) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr, bArr2.length, readUnsignedShort);
                        this.f5988q0 = i9 + bArr2.length;
                        m21271J(copyOfRange, i2);
                    } else {
                        byte[] bArr3 = f5944Y;
                        if (m21267N(bArr, bArr3)) {
                            int length = i9 + bArr3.length;
                            byte[] copyOfRange2 = Arrays.copyOfRange(bArr, bArr3.length, readUnsignedShort);
                            if (m21259e("Xmp") == null) {
                                this.f5978g0[0].put("Xmp", new C1219c(1, copyOfRange2.length, length, copyOfRange2));
                                this.f5994w0 = true;
                                readUnsignedShort = 0;
                                if (readUnsignedShort < 0) {
                                }
                            }
                        }
                    }
                } else if (readByte3 != -2) {
                    switch (readByte3) {
                        default:
                            switch (readByte3) {
                                default:
                                    switch (readByte3) {
                                        default:
                                            switch (readByte3) {
                                            }
                                        case -55:
                                        case -54:
                                        case -53:
                                            if (c1218b.skipBytes(i4) != i4) {
                                                throw new IOException("Invalid SOFx");
                                            }
                                            this.f5978g0[i2].put("ImageLength", C1219c.m21231b(c1218b.readUnsignedShort(), this.f5980i0));
                                            this.f5978g0[i2].put("ImageWidth", C1219c.m21231b(c1218b.readUnsignedShort(), this.f5980i0));
                                            readUnsignedShort -= 5;
                                            break;
                                    }
                                case -59:
                                case -58:
                                case -57:
                                    break;
                            }
                        case -64:
                        case -63:
                        case -62:
                        case -61:
                            break;
                    }
                    i3 = i9;
                    if (readUnsignedShort < 0) {
                        throw new IOException("Invalid length");
                    }
                    if (c1218b.skipBytes(readUnsignedShort) != readUnsignedShort) {
                        throw new IOException("Invalid JPEG segment");
                    }
                    i6 = i3 + readUnsignedShort;
                    b = -1;
                    i4 = 1;
                } else {
                    byte[] bArr4 = new byte[readUnsignedShort];
                    if (c1218b.read(bArr4) != readUnsignedShort) {
                        throw new IOException("Invalid exif");
                    }
                    if (m21259e("UserComment") == null) {
                        this.f5978g0[i4].put("UserComment", C1219c.m21232a(new String(bArr4, f5942W)));
                    }
                    i3 = i9;
                }
                readUnsignedShort = 0;
                if (readUnsignedShort < 0) {
                }
            }
        }
    }

    /* renamed from: j */
    private int m21254j(BufferedInputStream bufferedInputStream) {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (m21241w(bArr)) {
            return 4;
        }
        if (m21238z(bArr)) {
            return 9;
        }
        if (m21242v(bArr)) {
            return 12;
        }
        if (m21240x(bArr)) {
            return 7;
        }
        if (m21280A(bArr)) {
            return 10;
        }
        if (m21239y(bArr)) {
            return 13;
        }
        return m21276E(bArr) ? 14 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m21253k(C1218b c1218b) {
        long j;
        C1219c c1219c;
        C1219c c1219c2;
        C1219c c1219c3;
        m21250n(c1218b);
        C1219c c1219c4 = this.f5978g0[1].get("MakerNote");
        if (c1219c4 != null) {
            C1218b c1218b2 = new C1218b(c1219c4.f6007d);
            c1218b2.m21236C(this.f5980i0);
            byte[] bArr = f5957k;
            byte[] bArr2 = new byte[bArr.length];
            c1218b2.readFully(bArr2);
            c1218b2.m21237B(0L);
            byte[] bArr3 = f5958l;
            byte[] bArr4 = new byte[bArr3.length];
            c1218b2.readFully(bArr4);
            if (!Arrays.equals(bArr2, bArr)) {
                if (Arrays.equals(bArr4, bArr3)) {
                    j = 12;
                }
                m21270K(c1218b2, 6);
                c1219c = this.f5978g0[7].get("PreviewImageStart");
                c1219c2 = this.f5978g0[7].get("PreviewImageLength");
                if (c1219c != null && c1219c2 != null) {
                    this.f5978g0[5].put("JPEGInterchangeFormat", c1219c);
                    this.f5978g0[5].put("JPEGInterchangeFormatLength", c1219c2);
                }
                c1219c3 = this.f5978g0[8].get("AspectFrame");
                if (c1219c3 != null) {
                    return;
                }
                int[] iArr = (int[]) c1219c3.m21222k(this.f5980i0);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                } else if (iArr[2] <= iArr[0] || iArr[3] <= iArr[1]) {
                    return;
                } else {
                    int i = (iArr[2] - iArr[0]) + 1;
                    int i2 = (iArr[3] - iArr[1]) + 1;
                    if (i < i2) {
                        int i3 = i + i2;
                        i2 = i3 - i2;
                        i = i3 - i2;
                    }
                    C1219c m21227f = C1219c.m21227f(i, this.f5980i0);
                    C1219c m21227f2 = C1219c.m21227f(i2, this.f5980i0);
                    this.f5978g0[0].put("ImageWidth", m21227f);
                    this.f5978g0[0].put("ImageLength", m21227f2);
                    return;
                }
            }
            j = 8;
            c1218b2.m21237B(j);
            m21270K(c1218b2, 6);
            c1219c = this.f5978g0[7].get("PreviewImageStart");
            c1219c2 = this.f5978g0[7].get("PreviewImageLength");
            if (c1219c != null) {
                this.f5978g0[5].put("JPEGInterchangeFormat", c1219c);
                this.f5978g0[5].put("JPEGInterchangeFormatLength", c1219c2);
            }
            c1219c3 = this.f5978g0[8].get("AspectFrame");
            if (c1219c3 != null) {
            }
        }
    }

    /* renamed from: l */
    private void m21252l(C1218b c1218b) {
        if (f5946a) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + c1218b);
        }
        c1218b.m21236C(ByteOrder.BIG_ENDIAN);
        byte[] bArr = f5959m;
        c1218b.skipBytes(bArr.length);
        int length = bArr.length + 0;
        while (true) {
            try {
                int readInt = c1218b.readInt();
                int i = length + 4;
                byte[] bArr2 = new byte[4];
                if (c1218b.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i2 = i + 4;
                if (i2 == 16 && !Arrays.equals(bArr2, f5961o)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f5962p)) {
                    return;
                }
                if (Arrays.equals(bArr2, f5960n)) {
                    byte[] bArr3 = new byte[readInt];
                    if (c1218b.read(bArr3) != readInt) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + m21262b(bArr2));
                    }
                    int readInt2 = c1218b.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == readInt2) {
                        this.f5988q0 = i2;
                        m21271J(bArr3, 0);
                        m21264Q();
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                }
                int i3 = readInt + 4;
                c1218b.skipBytes(i3);
                length = i2 + i3;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    /* renamed from: m */
    private void m21251m(C1218b c1218b) {
        c1218b.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        c1218b.read(bArr);
        c1218b.skipBytes(4);
        c1218b.read(bArr2);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        m21255i(c1218b, i, 5);
        c1218b.m21237B(i2);
        c1218b.m21236C(ByteOrder.BIG_ENDIAN);
        int readInt = c1218b.readInt();
        if (f5946a) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i3 = 0; i3 < readInt; i3++) {
            int readUnsignedShort = c1218b.readUnsignedShort();
            int readUnsignedShort2 = c1218b.readUnsignedShort();
            if (readUnsignedShort == f5929J.f6008a) {
                short readShort = c1218b.readShort();
                short readShort2 = c1218b.readShort();
                C1219c m21227f = C1219c.m21227f(readShort, this.f5980i0);
                C1219c m21227f2 = C1219c.m21227f(readShort2, this.f5980i0);
                this.f5978g0[0].put("ImageLength", m21227f);
                this.f5978g0[0].put("ImageWidth", m21227f2);
                if (!f5946a) {
                    return;
                }
                Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                return;
            }
            c1218b.skipBytes(readUnsignedShort2);
        }
    }

    /* renamed from: n */
    private void m21250n(C1218b c1218b) {
        C1219c c1219c;
        m21274G(c1218b, c1218b.available());
        m21270K(c1218b, 0);
        m21265P(c1218b, 0);
        m21265P(c1218b, 5);
        m21265P(c1218b, 4);
        m21264Q();
        if (this.f5976e0 != 8 || (c1219c = this.f5978g0[1].get("MakerNote")) == null) {
            return;
        }
        C1218b c1218b2 = new C1218b(c1219c.f6007d);
        c1218b2.m21236C(this.f5980i0);
        c1218b2.m21237B(6L);
        m21270K(c1218b2, 9);
        C1219c c1219c2 = this.f5978g0[9].get("ColorSpace");
        if (c1219c2 == null) {
            return;
        }
        this.f5978g0[1].put("ColorSpace", c1219c2);
    }

    /* renamed from: o */
    private void m21249o(C1218b c1218b) {
        m21250n(c1218b);
        if (this.f5978g0[0].get("JpgFromRaw") != null) {
            m21255i(c1218b, this.f5992u0, 5);
        }
        C1219c c1219c = this.f5978g0[0].get("ISO");
        C1219c c1219c2 = this.f5978g0[1].get("PhotographicSensitivity");
        if (c1219c == null || c1219c2 != null) {
            return;
        }
        this.f5978g0[1].put("PhotographicSensitivity", c1219c);
    }

    /* renamed from: p */
    private void m21248p(C1218b c1218b) {
        byte[] bArr = f5943X;
        c1218b.skipBytes(bArr.length);
        byte[] bArr2 = new byte[c1218b.available()];
        c1218b.readFully(bArr2);
        this.f5988q0 = bArr.length;
        m21271J(bArr2, 0);
    }

    /* renamed from: q */
    private void m21247q(C1218b c1218b) {
        if (f5946a) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + c1218b);
        }
        c1218b.m21236C(ByteOrder.LITTLE_ENDIAN);
        c1218b.skipBytes(f5963q.length);
        int readInt = c1218b.readInt() + 8;
        int skipBytes = c1218b.skipBytes(f5964r.length) + 8;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                if (c1218b.read(bArr) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int readInt2 = c1218b.readInt();
                int i = skipBytes + 4 + 4;
                if (Arrays.equals(f5965s, bArr)) {
                    byte[] bArr2 = new byte[readInt2];
                    if (c1218b.read(bArr2) == readInt2) {
                        this.f5988q0 = i;
                        m21271J(bArr2, 0);
                        this.f5988q0 = i;
                        return;
                    }
                    throw new IOException("Failed to read given length for given PNG chunk type: " + m21262b(bArr));
                }
                if (readInt2 % 2 == 1) {
                    readInt2++;
                }
                int i2 = i + readInt2;
                if (i2 == readInt) {
                    return;
                }
                if (i2 > readInt) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                int skipBytes2 = c1218b.skipBytes(readInt2);
                if (skipBytes2 != readInt2) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                skipBytes = i + skipBytes2;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    /* renamed from: r */
    private void m21246r(C1218b c1218b, HashMap hashMap) {
        C1219c c1219c = (C1219c) hashMap.get("JPEGInterchangeFormat");
        C1219c c1219c2 = (C1219c) hashMap.get("JPEGInterchangeFormatLength");
        if (c1219c == null || c1219c2 == null) {
            return;
        }
        int m21224i = c1219c.m21224i(this.f5980i0);
        int m21224i2 = c1219c2.m21224i(this.f5980i0);
        if (this.f5976e0 == 7) {
            m21224i += this.f5989r0;
        }
        int min = Math.min(m21224i2, c1218b.m21235b() - m21224i);
        if (m21224i > 0 && min > 0) {
            this.f5981j0 = true;
            int i = this.f5988q0 + m21224i;
            this.f5984m0 = i;
            this.f5985n0 = min;
            if (this.f5973b0 == null && this.f5975d0 == null && this.f5974c0 == null) {
                byte[] bArr = new byte[min];
                c1218b.m21237B(i);
                c1218b.readFully(bArr);
                this.f5986o0 = bArr;
            }
        }
        if (!f5946a) {
            return;
        }
        Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + m21224i + ", length: " + min);
    }

    /* renamed from: s */
    private void m21245s(C1218b c1218b, HashMap hashMap) {
        String str;
        C1219c c1219c = (C1219c) hashMap.get("StripOffsets");
        C1219c c1219c2 = (C1219c) hashMap.get("StripByteCounts");
        if (c1219c == null || c1219c2 == null) {
            return;
        }
        long[] m21260d = m21260d(c1219c.m21222k(this.f5980i0));
        long[] m21260d2 = m21260d(c1219c2.m21222k(this.f5980i0));
        if (m21260d == null || m21260d.length == 0) {
            str = "stripOffsets should not be null or have zero length.";
        } else if (m21260d2 == null || m21260d2.length == 0) {
            str = "stripByteCounts should not be null or have zero length.";
        } else if (m21260d.length == m21260d2.length) {
            long j = 0;
            for (long j2 : m21260d2) {
                j += j2;
            }
            int i = (int) j;
            byte[] bArr = new byte[i];
            this.f5983l0 = true;
            this.f5982k0 = true;
            this.f5981j0 = true;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < m21260d.length; i4++) {
                int i5 = (int) m21260d[i4];
                int i6 = (int) m21260d2[i4];
                if (i4 < m21260d.length - 1 && i5 + i6 != m21260d[i4 + 1]) {
                    this.f5983l0 = false;
                }
                int i7 = i5 - i2;
                if (i7 < 0) {
                    Log.d("ExifInterface", "Invalid strip offset value");
                }
                c1218b.m21237B(i7);
                int i8 = i2 + i7;
                byte[] bArr2 = new byte[i6];
                c1218b.read(bArr2);
                i2 = i8 + i6;
                System.arraycopy(bArr2, 0, bArr, i3, i6);
                i3 += i6;
            }
            this.f5986o0 = bArr;
            if (!this.f5983l0) {
                return;
            }
            this.f5984m0 = ((int) m21260d[0]) + this.f5988q0;
            this.f5985n0 = i;
            return;
        } else {
            str = "stripOffsets and stripByteCounts should have same length.";
        }
        Log.w("ExifInterface", str);
    }

    /* renamed from: t */
    private void m21244t(String str) {
        Objects.requireNonNull(str, "filename cannot be null");
        FileInputStream fileInputStream = null;
        this.f5975d0 = null;
        this.f5973b0 = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (m21279B(fileInputStream2.getFD())) {
                    this.f5974c0 = fileInputStream2.getFD();
                } else {
                    this.f5974c0 = null;
                }
                m21275F(fileInputStream2);
                m21261c(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                m21261c(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: u */
    private static boolean m21243u(BufferedInputStream bufferedInputStream) {
        byte[] bArr = f5943X;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i = 0;
        while (true) {
            byte[] bArr3 = f5943X;
            if (i < bArr3.length) {
                if (bArr2[i] != bArr3[i]) {
                    return false;
                }
                i++;
            } else {
                return true;
            }
        }
    }

    /* renamed from: v */
    private boolean m21242v(byte[] bArr) {
        C1218b c1218b;
        long readInt;
        byte[] bArr2;
        C1218b c1218b2 = null;
        try {
            try {
                c1218b = new C1218b(bArr);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            readInt = c1218b.readInt();
            bArr2 = new byte[4];
            c1218b.read(bArr2);
        } catch (Exception e2) {
            e = e2;
            c1218b2 = c1218b;
            if (f5946a) {
                Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
            }
            if (c1218b2 != null) {
                c1218b2.close();
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            c1218b2 = c1218b;
            if (c1218b2 != null) {
                c1218b2.close();
            }
            throw th;
        }
        if (!Arrays.equals(bArr2, f5954h)) {
            c1218b.close();
            return false;
        }
        long j = 16;
        if (readInt == 1) {
            readInt = c1218b.readLong();
            if (readInt < 16) {
                c1218b.close();
                return false;
            }
        } else {
            j = 8;
        }
        if (readInt > bArr.length) {
            readInt = bArr.length;
        }
        long j2 = readInt - j;
        if (j2 < 8) {
            c1218b.close();
            return false;
        }
        byte[] bArr3 = new byte[4];
        boolean z = false;
        boolean z2 = false;
        for (long j3 = 0; j3 < j2 / 4; j3++) {
            if (c1218b.read(bArr3) != 4) {
                c1218b.close();
                return false;
            }
            if (j3 != 1) {
                if (Arrays.equals(bArr3, f5955i)) {
                    z = true;
                } else if (Arrays.equals(bArr3, f5956j)) {
                    z2 = true;
                }
                if (z && z2) {
                    c1218b.close();
                    return true;
                }
            }
        }
        c1218b.close();
        return false;
    }

    /* renamed from: w */
    private static boolean m21241w(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = f5953g;
            if (i < bArr2.length) {
                if (bArr[i] != bArr2[i]) {
                    return false;
                }
                i++;
            } else {
                return true;
            }
        }
    }

    /* renamed from: x */
    private boolean m21240x(byte[] bArr) {
        boolean z = false;
        C1218b c1218b = null;
        try {
            C1218b c1218b2 = new C1218b(bArr);
            try {
                ByteOrder m21272I = m21272I(c1218b2);
                this.f5980i0 = m21272I;
                c1218b2.m21236C(m21272I);
                short readShort = c1218b2.readShort();
                if (readShort == 20306 || readShort == 21330) {
                    z = true;
                }
                c1218b2.close();
                return z;
            } catch (Exception unused) {
                c1218b = c1218b2;
                if (c1218b != null) {
                    c1218b.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                c1218b = c1218b2;
                if (c1218b != null) {
                    c1218b.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: y */
    private boolean m21239y(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = f5959m;
            if (i < bArr2.length) {
                if (bArr[i] != bArr2[i]) {
                    return false;
                }
                i++;
            } else {
                return true;
            }
        }
    }

    /* renamed from: z */
    private boolean m21238z(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i = 0; i < bytes.length; i++) {
            if (bArr[i] != bytes[i]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public String m21259e(String str) {
        String str2;
        Objects.requireNonNull(str, "tag shouldn't be null");
        C1219c m21257g = m21257g(str);
        if (m21257g != null) {
            if (!f5940U.contains(str)) {
                return m21257g.m21223j(this.f5980i0);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = m21257g.f6004a;
                if (i == 5 || i == 10) {
                    C1221e[] c1221eArr = (C1221e[]) m21257g.m21222k(this.f5980i0);
                    if (c1221eArr != null && c1221eArr.length == 3) {
                        return String.format("%02d:%02d:%02d", Integer.valueOf((int) (((float) c1221eArr[0].f6012a) / ((float) c1221eArr[0].f6013b))), Integer.valueOf((int) (((float) c1221eArr[1].f6012a) / ((float) c1221eArr[1].f6013b))), Integer.valueOf((int) (((float) c1221eArr[2].f6012a) / ((float) c1221eArr[2].f6013b))));
                    }
                    str2 = "Invalid GPS Timestamp array. array=" + Arrays.toString(c1221eArr);
                } else {
                    str2 = "GPS Timestamp format is not rational. format=" + m21257g.f6004a;
                }
                Log.w("ExifInterface", str2);
                return null;
            }
            try {
                return Double.toString(m21257g.m21225h(this.f5980i0));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* renamed from: f */
    public int m21258f(String str, int i) {
        Objects.requireNonNull(str, "tag shouldn't be null");
        C1219c m21257g = m21257g(str);
        if (m21257g == null) {
            return i;
        }
        try {
            return m21257g.m21224i(this.f5980i0);
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
