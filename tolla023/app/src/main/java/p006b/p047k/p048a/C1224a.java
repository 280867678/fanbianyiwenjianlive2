package p006b.p047k.p048a;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.p385uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C6879cb;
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
public class C1224a {

    /* renamed from: A */
    private static SimpleDateFormat f5905A;

    /* renamed from: E */
    private static final C1228d[] f5909E;

    /* renamed from: F */
    private static final C1228d[] f5910F;

    /* renamed from: G */
    private static final C1228d[] f5911G;

    /* renamed from: H */
    private static final C1228d[] f5912H;

    /* renamed from: I */
    private static final C1228d[] f5913I;

    /* renamed from: K */
    private static final C1228d[] f5915K;

    /* renamed from: L */
    private static final C1228d[] f5916L;

    /* renamed from: M */
    private static final C1228d[] f5917M;

    /* renamed from: N */
    private static final C1228d[] f5918N;

    /* renamed from: O */
    static final C1228d[][] f5919O;

    /* renamed from: S */
    private static final HashMap<Integer, C1228d>[] f5923S;

    /* renamed from: T */
    private static final HashMap<String, C1228d>[] f5924T;

    /* renamed from: W */
    static final Charset f5927W;

    /* renamed from: X */
    static final byte[] f5928X;

    /* renamed from: Y */
    private static final byte[] f5929Y;

    /* renamed from: Z */
    private static final Pattern f5930Z;

    /* renamed from: a0 */
    private static final Pattern f5932a0;

    /* renamed from: b0 */
    private String f5958b0;

    /* renamed from: c0 */
    private FileDescriptor f5959c0;

    /* renamed from: d0 */
    private AssetManager.AssetInputStream f5960d0;

    /* renamed from: e0 */
    private int f5961e0;

    /* renamed from: f0 */
    private boolean f5962f0;

    /* renamed from: g0 */
    private final HashMap<String, C1227c>[] f5963g0;

    /* renamed from: h0 */
    private Set<Integer> f5964h0;

    /* renamed from: i0 */
    private ByteOrder f5965i0;

    /* renamed from: j0 */
    private boolean f5966j0;

    /* renamed from: k0 */
    private boolean f5967k0;

    /* renamed from: l0 */
    private boolean f5968l0;

    /* renamed from: m0 */
    private int f5969m0;

    /* renamed from: n0 */
    private int f5970n0;

    /* renamed from: o0 */
    private byte[] f5971o0;

    /* renamed from: p0 */
    private int f5972p0;

    /* renamed from: q0 */
    private int f5973q0;

    /* renamed from: r0 */
    private int f5974r0;

    /* renamed from: s0 */
    private int f5975s0;

    /* renamed from: t0 */
    private int f5976t0;

    /* renamed from: u0 */
    private int f5977u0;

    /* renamed from: v0 */
    private boolean f5978v0;

    /* renamed from: w0 */
    private boolean f5979w0;

    /* renamed from: a */
    private static final boolean f5931a = Log.isLoggable("ExifInterface", 3);

    /* renamed from: b */
    private static final List<Integer> f5933b = Arrays.asList(1, 6, 3, 8);

    /* renamed from: c */
    private static final List<Integer> f5934c = Arrays.asList(2, 7, 4, 5);

    /* renamed from: d */
    public static final int[] f5935d = {8, 8, 8};

    /* renamed from: e */
    public static final int[] f5936e = {4};

    /* renamed from: f */
    public static final int[] f5937f = {8};

    /* renamed from: g */
    static final byte[] f5938g = {-1, -40, -1};

    /* renamed from: h */
    private static final byte[] f5939h = {102, 116, 121, 112};

    /* renamed from: i */
    private static final byte[] f5940i = {109, 105, 102, 49};

    /* renamed from: j */
    private static final byte[] f5941j = {104, 101, 105, 99};

    /* renamed from: k */
    private static final byte[] f5942k = {79, 76, 89, 77, 80, 0};

    /* renamed from: l */
    private static final byte[] f5943l = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: m */
    private static final byte[] f5944m = {-119, 80, 78, 71, C6879cb.f27186k, 10, 26, 10};

    /* renamed from: n */
    private static final byte[] f5945n = {101, 88, 73, 102};

    /* renamed from: o */
    private static final byte[] f5946o = {73, 72, 68, 82};

    /* renamed from: p */
    private static final byte[] f5947p = {73, 69, 78, 68};

    /* renamed from: q */
    private static final byte[] f5948q = {82, 73, 70, 70};

    /* renamed from: r */
    private static final byte[] f5949r = {87, 69, 66, 80};

    /* renamed from: s */
    private static final byte[] f5950s = {69, 88, 73, 70};

    /* renamed from: t */
    private static final byte[] f5951t = {-99, 1, 42};

    /* renamed from: u */
    private static final byte[] f5952u = "VP8X".getBytes(Charset.defaultCharset());

    /* renamed from: v */
    private static final byte[] f5953v = "VP8L".getBytes(Charset.defaultCharset());

    /* renamed from: w */
    private static final byte[] f5954w = "VP8 ".getBytes(Charset.defaultCharset());

    /* renamed from: x */
    private static final byte[] f5955x = "ANIM".getBytes(Charset.defaultCharset());

    /* renamed from: y */
    private static final byte[] f5956y = "ANMF".getBytes(Charset.defaultCharset());

    /* renamed from: z */
    private static final byte[] f5957z = "XMP ".getBytes(Charset.defaultCharset());

    /* renamed from: B */
    static final String[] f5906B = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: C */
    static final int[] f5907C = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: D */
    static final byte[] f5908D = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: J */
    private static final C1228d f5914J = new C1228d("StripOffsets", 273, 3);

    /* renamed from: P */
    private static final C1228d[] f5920P = {new C1228d("SubIFDPointer", 330, 4), new C1228d("ExifIFDPointer", 34665, 4), new C1228d("GPSInfoIFDPointer", 34853, 4), new C1228d("InteroperabilityIFDPointer", 40965, 4), new C1228d("CameraSettingsIFDPointer", 8224, 1), new C1228d("ImageProcessingIFDPointer", 8256, 1)};

    /* renamed from: Q */
    private static final C1228d f5921Q = new C1228d("JPEGInterchangeFormat", 513, 4);

    /* renamed from: R */
    private static final C1228d f5922R = new C1228d("JPEGInterchangeFormatLength", 514, 4);

    /* renamed from: U */
    private static final HashSet<String> f5925U = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));

    /* renamed from: V */
    private static final HashMap<Integer, Integer> f5926V = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.k.a.a$a */
    /* loaded from: classes.dex */
    public class C1225a extends MediaDataSource {

        /* renamed from: a */
        long f5980a;

        /* renamed from: b */
        final /* synthetic */ C1226b f5981b;

        C1225a(C1226b c1226b) {
            this.f5981b = c1226b;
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
                long j2 = this.f5980a;
                if (j2 != j) {
                    if (j2 >= 0 && j >= j2 + this.f5981b.available()) {
                        return -1;
                    }
                    this.f5981b.m22282D(j);
                    this.f5980a = j;
                }
                if (i2 > this.f5981b.available()) {
                    i2 = this.f5981b.available();
                }
                int read = this.f5981b.read(bArr, i, i2);
                if (read >= 0) {
                    this.f5980a += read;
                    return read;
                }
            } catch (IOException unused) {
            }
            this.f5980a = -1L;
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.k.a.a$b */
    /* loaded from: classes.dex */
    public static class C1226b extends InputStream implements DataInput {

        /* renamed from: a */
        private static final ByteOrder f5983a = ByteOrder.LITTLE_ENDIAN;

        /* renamed from: b */
        private static final ByteOrder f5984b = ByteOrder.BIG_ENDIAN;

        /* renamed from: c */
        private DataInputStream f5985c;

        /* renamed from: d */
        private ByteOrder f5986d;

        /* renamed from: e */
        final int f5987e;

        /* renamed from: f */
        int f5988f;

        public C1226b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        C1226b(InputStream inputStream, ByteOrder byteOrder) {
            this.f5986d = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f5985c = dataInputStream;
            int available = dataInputStream.available();
            this.f5987e = available;
            this.f5988f = 0;
            this.f5985c.mark(available);
            this.f5986d = byteOrder;
        }

        public C1226b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr));
        }

        /* renamed from: D */
        public void m22282D(long j) {
            int i = this.f5988f;
            if (i > j) {
                this.f5988f = 0;
                this.f5985c.reset();
                this.f5985c.mark(this.f5987e);
            } else {
                j -= i;
            }
            int i2 = (int) j;
            if (skipBytes(i2) == i2) {
                return;
            }
            throw new IOException("Couldn't seek up to the byteCount");
        }

        /* renamed from: E */
        public void m22281E(ByteOrder byteOrder) {
            this.f5986d = byteOrder;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f5985c.available();
        }

        /* renamed from: b */
        public int m22280b() {
            return this.f5987e;
        }

        /* renamed from: d */
        public int m22279d() {
            return this.f5988f;
        }

        /* renamed from: n */
        public long m22278n() {
            return readInt() & 4294967295L;
        }

        @Override // java.io.InputStream
        public int read() {
            this.f5988f++;
            return this.f5985c.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            int read = this.f5985c.read(bArr, i, i2);
            this.f5988f += read;
            return read;
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f5988f++;
            return this.f5985c.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() {
            int i = this.f5988f + 1;
            this.f5988f = i;
            if (i <= this.f5987e) {
                int read = this.f5985c.read();
                if (read < 0) {
                    throw new EOFException();
                }
                return (byte) read;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f5988f += 2;
            return this.f5985c.readChar();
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
            int length = this.f5988f + bArr.length;
            this.f5988f = length;
            if (length <= this.f5987e) {
                if (this.f5985c.read(bArr, 0, bArr.length) != bArr.length) {
                    throw new IOException("Couldn't read up to the length of buffer");
                }
                return;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) {
            int i3 = this.f5988f + i2;
            this.f5988f = i3;
            if (i3 <= this.f5987e) {
                if (this.f5985c.read(bArr, i, i2) != i2) {
                    throw new IOException("Couldn't read up to the length of buffer");
                }
                return;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public int readInt() {
            int i = this.f5988f + 4;
            this.f5988f = i;
            if (i <= this.f5987e) {
                int read = this.f5985c.read();
                int read2 = this.f5985c.read();
                int read3 = this.f5985c.read();
                int read4 = this.f5985c.read();
                if ((read | read2 | read3 | read4) < 0) {
                    throw new EOFException();
                }
                ByteOrder byteOrder = this.f5986d;
                if (byteOrder == f5983a) {
                    return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                }
                if (byteOrder == f5984b) {
                    return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
                }
                throw new IOException("Invalid byte order: " + this.f5986d);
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
            int i = this.f5988f + 8;
            this.f5988f = i;
            if (i <= this.f5987e) {
                int read = this.f5985c.read();
                int read2 = this.f5985c.read();
                int read3 = this.f5985c.read();
                int read4 = this.f5985c.read();
                int read5 = this.f5985c.read();
                int read6 = this.f5985c.read();
                int read7 = this.f5985c.read();
                int read8 = this.f5985c.read();
                if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) < 0) {
                    throw new EOFException();
                }
                ByteOrder byteOrder = this.f5986d;
                if (byteOrder == f5983a) {
                    return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                }
                if (byteOrder == f5984b) {
                    return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
                }
                throw new IOException("Invalid byte order: " + this.f5986d);
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public short readShort() {
            int i = this.f5988f + 2;
            this.f5988f = i;
            if (i <= this.f5987e) {
                int read = this.f5985c.read();
                int read2 = this.f5985c.read();
                if ((read | read2) < 0) {
                    throw new EOFException();
                }
                ByteOrder byteOrder = this.f5986d;
                if (byteOrder == f5983a) {
                    return (short) ((read2 << 8) + read);
                }
                if (byteOrder == f5984b) {
                    return (short) ((read << 8) + read2);
                }
                throw new IOException("Invalid byte order: " + this.f5986d);
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f5988f += 2;
            return this.f5985c.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f5988f++;
            return this.f5985c.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() {
            int i = this.f5988f + 2;
            this.f5988f = i;
            if (i <= this.f5987e) {
                int read = this.f5985c.read();
                int read2 = this.f5985c.read();
                if ((read | read2) < 0) {
                    throw new EOFException();
                }
                ByteOrder byteOrder = this.f5986d;
                if (byteOrder == f5983a) {
                    return (read2 << 8) + read;
                }
                if (byteOrder == f5984b) {
                    return (read << 8) + read2;
                }
                throw new IOException("Invalid byte order: " + this.f5986d);
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) {
            int min = Math.min(i, this.f5987e - this.f5988f);
            int i2 = 0;
            while (i2 < min) {
                i2 += this.f5985c.skipBytes(min - i2);
            }
            this.f5988f += i2;
            return i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.k.a.a$c */
    /* loaded from: classes.dex */
    public static class C1227c {

        /* renamed from: a */
        public final int f5989a;

        /* renamed from: b */
        public final int f5990b;

        /* renamed from: c */
        public final long f5991c;

        /* renamed from: d */
        public final byte[] f5992d;

        C1227c(int i, int i2, long j, byte[] bArr) {
            this.f5989a = i;
            this.f5990b = i2;
            this.f5991c = j;
            this.f5992d = bArr;
        }

        C1227c(int i, int i2, byte[] bArr) {
            this(i, i2, -1L, bArr);
        }

        /* renamed from: a */
        public static C1227c m22277a(String str) {
            byte[] bytes = (str + (char) 0).getBytes(C1224a.f5927W);
            return new C1227c(2, bytes.length, bytes);
        }

        /* renamed from: b */
        public static C1227c m22276b(long j, ByteOrder byteOrder) {
            return m22275c(new long[]{j}, byteOrder);
        }

        /* renamed from: c */
        public static C1227c m22275c(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C1224a.f5907C[4] * jArr.length]);
            wrap.order(byteOrder);
            for (long j : jArr) {
                wrap.putInt((int) j);
            }
            return new C1227c(4, jArr.length, wrap.array());
        }

        /* renamed from: d */
        public static C1227c m22274d(C1229e c1229e, ByteOrder byteOrder) {
            return m22273e(new C1229e[]{c1229e}, byteOrder);
        }

        /* renamed from: e */
        public static C1227c m22273e(C1229e[] c1229eArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C1224a.f5907C[5] * c1229eArr.length]);
            wrap.order(byteOrder);
            for (C1229e c1229e : c1229eArr) {
                wrap.putInt((int) c1229e.f5997a);
                wrap.putInt((int) c1229e.f5998b);
            }
            return new C1227c(5, c1229eArr.length, wrap.array());
        }

        /* renamed from: f */
        public static C1227c m22272f(int i, ByteOrder byteOrder) {
            return m22271g(new int[]{i}, byteOrder);
        }

        /* renamed from: g */
        public static C1227c m22271g(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C1224a.f5907C[3] * iArr.length]);
            wrap.order(byteOrder);
            for (int i : iArr) {
                wrap.putShort((short) i);
            }
            return new C1227c(3, iArr.length, wrap.array());
        }

        /* renamed from: h */
        public double m22270h(ByteOrder byteOrder) {
            Object m22267k = m22267k(byteOrder);
            if (m22267k != null) {
                if (m22267k instanceof String) {
                    return Double.parseDouble((String) m22267k);
                }
                if (m22267k instanceof long[]) {
                    long[] jArr = (long[]) m22267k;
                    if (jArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return jArr[0];
                } else if (m22267k instanceof int[]) {
                    int[] iArr = (int[]) m22267k;
                    if (iArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return iArr[0];
                } else if (m22267k instanceof double[]) {
                    double[] dArr = (double[]) m22267k;
                    if (dArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return dArr[0];
                } else if (!(m22267k instanceof C1229e[])) {
                    throw new NumberFormatException("Couldn't find a double value");
                } else {
                    C1229e[] c1229eArr = (C1229e[]) m22267k;
                    if (c1229eArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return c1229eArr[0].m22265a();
                }
            }
            throw new NumberFormatException("NULL can't be converted to a double value");
        }

        /* renamed from: i */
        public int m22269i(ByteOrder byteOrder) {
            Object m22267k = m22267k(byteOrder);
            if (m22267k != null) {
                if (m22267k instanceof String) {
                    return Integer.parseInt((String) m22267k);
                }
                if (m22267k instanceof long[]) {
                    long[] jArr = (long[]) m22267k;
                    if (jArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return (int) jArr[0];
                } else if (!(m22267k instanceof int[])) {
                    throw new NumberFormatException("Couldn't find a integer value");
                } else {
                    int[] iArr = (int[]) m22267k;
                    if (iArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return iArr[0];
                }
            }
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }

        /* renamed from: j */
        public String m22268j(ByteOrder byteOrder) {
            Object m22267k = m22267k(byteOrder);
            if (m22267k == null) {
                return null;
            }
            if (m22267k instanceof String) {
                return (String) m22267k;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (m22267k instanceof long[]) {
                long[] jArr = (long[]) m22267k;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (m22267k instanceof int[]) {
                int[] iArr = (int[]) m22267k;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (m22267k instanceof double[]) {
                double[] dArr = (double[]) m22267k;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (!(m22267k instanceof C1229e[])) {
                return null;
            } else {
                C1229e[] c1229eArr = (C1229e[]) m22267k;
                while (i < c1229eArr.length) {
                    sb.append(c1229eArr[i].f5997a);
                    sb.append('/');
                    sb.append(c1229eArr[i].f5998b);
                    i++;
                    if (i != c1229eArr.length) {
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
        Object m22267k(ByteOrder byteOrder) {
            C1226b c1226b;
            InputStream inputStream;
            byte b;
            byte[] bArr;
            InputStream inputStream2 = null;
            try {
                try {
                    c1226b = new C1226b(this.f5992d);
                    try {
                        c1226b.m22281E(byteOrder);
                        boolean z = true;
                        int i = 0;
                        switch (this.f5989a) {
                            case 1:
                            case 6:
                                byte[] bArr2 = this.f5992d;
                                if (bArr2.length != 1 || bArr2[0] < 0 || bArr2[0] > 1) {
                                    String str = new String(this.f5992d, C1224a.f5927W);
                                    try {
                                        c1226b.close();
                                    } catch (IOException e) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (this.f5992d[0] + 48)});
                                try {
                                    c1226b.close();
                                } catch (IOException e2) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (this.f5990b >= C1224a.f5908D.length) {
                                    int i2 = 0;
                                    while (true) {
                                        bArr = C1224a.f5908D;
                                        if (i2 < bArr.length) {
                                            if (this.f5992d[i2] != bArr[i2]) {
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
                                while (i < this.f5990b && (b = this.f5992d[i]) != 0) {
                                    if (b >= 32) {
                                        sb.append((char) b);
                                    } else {
                                        sb.append('?');
                                    }
                                    i++;
                                }
                                String sb2 = sb.toString();
                                try {
                                    c1226b.close();
                                } catch (IOException e3) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                }
                                return sb2;
                            case 3:
                                int[] iArr = new int[this.f5990b];
                                while (i < this.f5990b) {
                                    iArr[i] = c1226b.readUnsignedShort();
                                    i++;
                                }
                                try {
                                    c1226b.close();
                                } catch (IOException e4) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                }
                                return iArr;
                            case 4:
                                long[] jArr = new long[this.f5990b];
                                while (i < this.f5990b) {
                                    jArr[i] = c1226b.m22278n();
                                    i++;
                                }
                                try {
                                    c1226b.close();
                                } catch (IOException e5) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                                }
                                return jArr;
                            case 5:
                                C1229e[] c1229eArr = new C1229e[this.f5990b];
                                while (i < this.f5990b) {
                                    c1229eArr[i] = new C1229e(c1226b.m22278n(), c1226b.m22278n());
                                    i++;
                                }
                                try {
                                    c1226b.close();
                                } catch (IOException e6) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                                }
                                return c1229eArr;
                            case 8:
                                int[] iArr2 = new int[this.f5990b];
                                while (i < this.f5990b) {
                                    iArr2[i] = c1226b.readShort();
                                    i++;
                                }
                                try {
                                    c1226b.close();
                                } catch (IOException e7) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                                }
                                return iArr2;
                            case 9:
                                int[] iArr3 = new int[this.f5990b];
                                while (i < this.f5990b) {
                                    iArr3[i] = c1226b.readInt();
                                    i++;
                                }
                                try {
                                    c1226b.close();
                                } catch (IOException e8) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e8);
                                }
                                return iArr3;
                            case 10:
                                C1229e[] c1229eArr2 = new C1229e[this.f5990b];
                                while (i < this.f5990b) {
                                    c1229eArr2[i] = new C1229e(c1226b.readInt(), c1226b.readInt());
                                    i++;
                                }
                                try {
                                    c1226b.close();
                                } catch (IOException e9) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e9);
                                }
                                return c1229eArr2;
                            case 11:
                                double[] dArr = new double[this.f5990b];
                                while (i < this.f5990b) {
                                    dArr[i] = c1226b.readFloat();
                                    i++;
                                }
                                try {
                                    c1226b.close();
                                } catch (IOException e10) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                }
                                return dArr;
                            case 12:
                                double[] dArr2 = new double[this.f5990b];
                                while (i < this.f5990b) {
                                    dArr2[i] = c1226b.readDouble();
                                    i++;
                                }
                                try {
                                    c1226b.close();
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                }
                                return dArr2;
                            default:
                                try {
                                    c1226b.close();
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                }
                                return null;
                        }
                    } catch (IOException e13) {
                        e = e13;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (c1226b != null) {
                            try {
                                c1226b.close();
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
                c1226b = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                }
                throw th;
            }
        }

        public String toString() {
            return "(" + C1224a.f5906B[this.f5989a] + ", data length:" + this.f5992d.length + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.k.a.a$d */
    /* loaded from: classes.dex */
    public static class C1228d {

        /* renamed from: a */
        public final int f5993a;

        /* renamed from: b */
        public final String f5994b;

        /* renamed from: c */
        public final int f5995c;

        /* renamed from: d */
        public final int f5996d;

        C1228d(String str, int i, int i2) {
            this.f5994b = str;
            this.f5993a = i;
            this.f5995c = i2;
            this.f5996d = -1;
        }

        C1228d(String str, int i, int i2, int i3) {
            this.f5994b = str;
            this.f5993a = i;
            this.f5995c = i2;
            this.f5996d = i3;
        }

        /* renamed from: a */
        boolean m22266a(int i) {
            int i2;
            int i3 = this.f5995c;
            if (i3 == 7 || i == 7 || i3 == i || (i2 = this.f5996d) == i) {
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
    public static class C1229e {

        /* renamed from: a */
        public final long f5997a;

        /* renamed from: b */
        public final long f5998b;

        C1229e(long j, long j2) {
            if (j2 == 0) {
                this.f5997a = 0L;
                this.f5998b = 1L;
                return;
            }
            this.f5997a = j;
            this.f5998b = j2;
        }

        /* renamed from: a */
        public double m22265a() {
            return this.f5997a / this.f5998b;
        }

        public String toString() {
            return this.f5997a + "/" + this.f5998b;
        }
    }

    static {
        C1228d[] c1228dArr;
        C1228d[] c1228dArr2 = {new C1228d("NewSubfileType", 254, 4), new C1228d("SubfileType", 255, 4), new C1228d("ImageWidth", LogType.UNEXP, 3, 4), new C1228d("ImageLength", 257, 3, 4), new C1228d("BitsPerSample", 258, 3), new C1228d("Compression", 259, 3), new C1228d("PhotometricInterpretation", 262, 3), new C1228d("ImageDescription", SubsamplingScaleImageView.ORIENTATION_270, 2), new C1228d("Make", 271, 2), new C1228d("Model", 272, 2), new C1228d("StripOffsets", 273, 3, 4), new C1228d("Orientation", 274, 3), new C1228d("SamplesPerPixel", 277, 3), new C1228d("RowsPerStrip", 278, 3, 4), new C1228d("StripByteCounts", 279, 3, 4), new C1228d("XResolution", 282, 5), new C1228d("YResolution", 283, 5), new C1228d("PlanarConfiguration", 284, 3), new C1228d("ResolutionUnit", 296, 3), new C1228d("TransferFunction", 301, 3), new C1228d("Software", 305, 2), new C1228d("DateTime", 306, 2), new C1228d("Artist", 315, 2), new C1228d("WhitePoint", 318, 5), new C1228d("PrimaryChromaticities", 319, 5), new C1228d("SubIFDPointer", 330, 4), new C1228d("JPEGInterchangeFormat", 513, 4), new C1228d("JPEGInterchangeFormatLength", 514, 4), new C1228d("YCbCrCoefficients", 529, 5), new C1228d("YCbCrSubSampling", 530, 3), new C1228d("YCbCrPositioning", 531, 3), new C1228d("ReferenceBlackWhite", 532, 5), new C1228d("Copyright", 33432, 2), new C1228d("ExifIFDPointer", 34665, 4), new C1228d("GPSInfoIFDPointer", 34853, 4), new C1228d("SensorTopBorder", 4, 4), new C1228d("SensorLeftBorder", 5, 4), new C1228d("SensorBottomBorder", 6, 4), new C1228d("SensorRightBorder", 7, 4), new C1228d("ISO", 23, 3), new C1228d("JpgFromRaw", 46, 7), new C1228d("Xmp", 700, 1)};
        f5909E = c1228dArr2;
        C1228d[] c1228dArr3 = {new C1228d("ExposureTime", 33434, 5), new C1228d("FNumber", 33437, 5), new C1228d("ExposureProgram", 34850, 3), new C1228d("SpectralSensitivity", 34852, 2), new C1228d("PhotographicSensitivity", 34855, 3), new C1228d("OECF", 34856, 7), new C1228d("SensitivityType", 34864, 3), new C1228d("StandardOutputSensitivity", 34865, 4), new C1228d("RecommendedExposureIndex", 34866, 4), new C1228d("ISOSpeed", 34867, 4), new C1228d("ISOSpeedLatitudeyyy", 34868, 4), new C1228d("ISOSpeedLatitudezzz", 34869, 4), new C1228d("ExifVersion", 36864, 2), new C1228d("DateTimeOriginal", 36867, 2), new C1228d("DateTimeDigitized", 36868, 2), new C1228d("OffsetTime", 36880, 2), new C1228d("OffsetTimeOriginal", 36881, 2), new C1228d("OffsetTimeDigitized", 36882, 2), new C1228d("ComponentsConfiguration", 37121, 7), new C1228d("CompressedBitsPerPixel", 37122, 5), new C1228d("ShutterSpeedValue", 37377, 10), new C1228d("ApertureValue", 37378, 5), new C1228d("BrightnessValue", 37379, 10), new C1228d("ExposureBiasValue", 37380, 10), new C1228d("MaxApertureValue", 37381, 5), new C1228d("SubjectDistance", 37382, 5), new C1228d("MeteringMode", 37383, 3), new C1228d("LightSource", 37384, 3), new C1228d("Flash", 37385, 3), new C1228d("FocalLength", 37386, 5), new C1228d("SubjectArea", 37396, 3), new C1228d("MakerNote", 37500, 7), new C1228d("UserComment", 37510, 7), new C1228d("SubSecTime", 37520, 2), new C1228d("SubSecTimeOriginal", 37521, 2), new C1228d("SubSecTimeDigitized", 37522, 2), new C1228d("FlashpixVersion", 40960, 7), new C1228d("ColorSpace", 40961, 3), new C1228d("PixelXDimension", 40962, 3, 4), new C1228d("PixelYDimension", 40963, 3, 4), new C1228d("RelatedSoundFile", 40964, 2), new C1228d("InteroperabilityIFDPointer", 40965, 4), new C1228d("FlashEnergy", 41483, 5), new C1228d("SpatialFrequencyResponse", 41484, 7), new C1228d("FocalPlaneXResolution", 41486, 5), new C1228d("FocalPlaneYResolution", 41487, 5), new C1228d("FocalPlaneResolutionUnit", 41488, 3), new C1228d("SubjectLocation", 41492, 3), new C1228d("ExposureIndex", 41493, 5), new C1228d("SensingMethod", 41495, 3), new C1228d("FileSource", 41728, 7), new C1228d("SceneType", 41729, 7), new C1228d("CFAPattern", 41730, 7), new C1228d("CustomRendered", 41985, 3), new C1228d("ExposureMode", 41986, 3), new C1228d("WhiteBalance", 41987, 3), new C1228d("DigitalZoomRatio", 41988, 5), new C1228d("FocalLengthIn35mmFilm", 41989, 3), new C1228d("SceneCaptureType", 41990, 3), new C1228d("GainControl", 41991, 3), new C1228d("Contrast", 41992, 3), new C1228d("Saturation", 41993, 3), new C1228d("Sharpness", 41994, 3), new C1228d("DeviceSettingDescription", 41995, 7), new C1228d("SubjectDistanceRange", 41996, 3), new C1228d("ImageUniqueID", 42016, 2), new C1228d("CameraOwnerName", 42032, 2), new C1228d("BodySerialNumber", 42033, 2), new C1228d("LensSpecification", 42034, 5), new C1228d("LensMake", 42035, 2), new C1228d("LensModel", 42036, 2), new C1228d("Gamma", 42240, 5), new C1228d("DNGVersion", 50706, 1), new C1228d("DefaultCropSize", 50720, 3, 4)};
        f5910F = c1228dArr3;
        C1228d[] c1228dArr4 = {new C1228d("GPSVersionID", 0, 1), new C1228d("GPSLatitudeRef", 1, 2), new C1228d("GPSLatitude", 2, 5), new C1228d("GPSLongitudeRef", 3, 2), new C1228d("GPSLongitude", 4, 5), new C1228d("GPSAltitudeRef", 5, 1), new C1228d("GPSAltitude", 6, 5), new C1228d("GPSTimeStamp", 7, 5), new C1228d("GPSSatellites", 8, 2), new C1228d("GPSStatus", 9, 2), new C1228d("GPSMeasureMode", 10, 2), new C1228d("GPSDOP", 11, 5), new C1228d("GPSSpeedRef", 12, 2), new C1228d("GPSSpeed", 13, 5), new C1228d("GPSTrackRef", 14, 2), new C1228d("GPSTrack", 15, 5), new C1228d("GPSImgDirectionRef", 16, 2), new C1228d("GPSImgDirection", 17, 5), new C1228d("GPSMapDatum", 18, 2), new C1228d("GPSDestLatitudeRef", 19, 2), new C1228d("GPSDestLatitude", 20, 5), new C1228d("GPSDestLongitudeRef", 21, 2), new C1228d("GPSDestLongitude", 22, 5), new C1228d("GPSDestBearingRef", 23, 2), new C1228d("GPSDestBearing", 24, 5), new C1228d("GPSDestDistanceRef", 25, 2), new C1228d("GPSDestDistance", 26, 5), new C1228d("GPSProcessingMethod", 27, 7), new C1228d("GPSAreaInformation", 28, 7), new C1228d("GPSDateStamp", 29, 2), new C1228d("GPSDifferential", 30, 3), new C1228d("GPSHPositioningError", 31, 5)};
        f5911G = c1228dArr4;
        C1228d[] c1228dArr5 = {new C1228d("InteroperabilityIndex", 1, 2)};
        f5912H = c1228dArr5;
        C1228d[] c1228dArr6 = {new C1228d("NewSubfileType", 254, 4), new C1228d("SubfileType", 255, 4), new C1228d("ThumbnailImageWidth", LogType.UNEXP, 3, 4), new C1228d("ThumbnailImageLength", 257, 3, 4), new C1228d("BitsPerSample", 258, 3), new C1228d("Compression", 259, 3), new C1228d("PhotometricInterpretation", 262, 3), new C1228d("ImageDescription", SubsamplingScaleImageView.ORIENTATION_270, 2), new C1228d("Make", 271, 2), new C1228d("Model", 272, 2), new C1228d("StripOffsets", 273, 3, 4), new C1228d("ThumbnailOrientation", 274, 3), new C1228d("SamplesPerPixel", 277, 3), new C1228d("RowsPerStrip", 278, 3, 4), new C1228d("StripByteCounts", 279, 3, 4), new C1228d("XResolution", 282, 5), new C1228d("YResolution", 283, 5), new C1228d("PlanarConfiguration", 284, 3), new C1228d("ResolutionUnit", 296, 3), new C1228d("TransferFunction", 301, 3), new C1228d("Software", 305, 2), new C1228d("DateTime", 306, 2), new C1228d("Artist", 315, 2), new C1228d("WhitePoint", 318, 5), new C1228d("PrimaryChromaticities", 319, 5), new C1228d("SubIFDPointer", 330, 4), new C1228d("JPEGInterchangeFormat", 513, 4), new C1228d("JPEGInterchangeFormatLength", 514, 4), new C1228d("YCbCrCoefficients", 529, 5), new C1228d("YCbCrSubSampling", 530, 3), new C1228d("YCbCrPositioning", 531, 3), new C1228d("ReferenceBlackWhite", 532, 5), new C1228d("Copyright", 33432, 2), new C1228d("ExifIFDPointer", 34665, 4), new C1228d("GPSInfoIFDPointer", 34853, 4), new C1228d("DNGVersion", 50706, 1), new C1228d("DefaultCropSize", 50720, 3, 4)};
        f5913I = c1228dArr6;
        C1228d[] c1228dArr7 = {new C1228d("ThumbnailImage", LogType.UNEXP, 7), new C1228d("CameraSettingsIFDPointer", 8224, 4), new C1228d("ImageProcessingIFDPointer", 8256, 4)};
        f5915K = c1228dArr7;
        C1228d[] c1228dArr8 = {new C1228d("PreviewImageStart", 257, 4), new C1228d("PreviewImageLength", 258, 4)};
        f5916L = c1228dArr8;
        C1228d[] c1228dArr9 = {new C1228d("AspectFrame", 4371, 3)};
        f5917M = c1228dArr9;
        C1228d[] c1228dArr10 = {new C1228d("ColorSpace", 55, 3)};
        f5918N = c1228dArr10;
        C1228d[][] c1228dArr11 = {c1228dArr2, c1228dArr3, c1228dArr4, c1228dArr5, c1228dArr6, c1228dArr2, c1228dArr7, c1228dArr8, c1228dArr9, c1228dArr10};
        f5919O = c1228dArr11;
        f5923S = new HashMap[c1228dArr11.length];
        f5924T = new HashMap[c1228dArr11.length];
        Charset forName = Charset.forName("US-ASCII");
        f5927W = forName;
        f5928X = "Exif\u0000\u0000".getBytes(forName);
        f5929Y = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
        f5905A = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            C1228d[][] c1228dArr12 = f5919O;
            if (i >= c1228dArr12.length) {
                HashMap<Integer, Integer> hashMap = f5926V;
                C1228d[] c1228dArr13 = f5920P;
                hashMap.put(Integer.valueOf(c1228dArr13[0].f5993a), 5);
                hashMap.put(Integer.valueOf(c1228dArr13[1].f5993a), 1);
                hashMap.put(Integer.valueOf(c1228dArr13[2].f5993a), 2);
                hashMap.put(Integer.valueOf(c1228dArr13[3].f5993a), 3);
                hashMap.put(Integer.valueOf(c1228dArr13[4].f5993a), 7);
                hashMap.put(Integer.valueOf(c1228dArr13[5].f5993a), 8);
                f5930Z = Pattern.compile(".*[1-9].*");
                f5932a0 = Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
                return;
            }
            f5923S[i] = new HashMap<>();
            f5924T[i] = new HashMap<>();
            for (C1228d c1228d : c1228dArr12[i]) {
                f5923S[i].put(Integer.valueOf(c1228d.f5993a), c1228d);
                f5924T[i].put(c1228d.f5994b, c1228d);
            }
            i++;
        }
    }

    public C1224a(InputStream inputStream) {
        this(inputStream, false);
    }

    private C1224a(InputStream inputStream, boolean z) {
        C1228d[][] c1228dArr = f5919O;
        this.f5963g0 = new HashMap[c1228dArr.length];
        this.f5964h0 = new HashSet(c1228dArr.length);
        this.f5965i0 = ByteOrder.BIG_ENDIAN;
        Objects.requireNonNull(inputStream, "inputStream cannot be null");
        this.f5958b0 = null;
        if (z) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            if (!m22288u(bufferedInputStream)) {
                Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
                return;
            }
            this.f5962f0 = true;
            this.f5960d0 = null;
            this.f5959c0 = null;
            inputStream = bufferedInputStream;
        } else {
            if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f5960d0 = (AssetManager.AssetInputStream) inputStream;
            } else {
                if (inputStream instanceof FileInputStream) {
                    FileInputStream fileInputStream = (FileInputStream) inputStream;
                    if (m22324B(fileInputStream.getFD())) {
                        this.f5960d0 = null;
                        this.f5959c0 = fileInputStream.getFD();
                    }
                }
                this.f5960d0 = null;
            }
            this.f5959c0 = null;
        }
        m22320F(inputStream);
    }

    public C1224a(String str) {
        C1228d[][] c1228dArr = f5919O;
        this.f5963g0 = new HashMap[c1228dArr.length];
        this.f5964h0 = new HashSet(c1228dArr.length);
        this.f5965i0 = ByteOrder.BIG_ENDIAN;
        Objects.requireNonNull(str, "filename cannot be null");
        m22289t(str);
    }

    /* renamed from: A */
    private boolean m22325A(byte[] bArr) {
        boolean z = false;
        C1226b c1226b = null;
        try {
            C1226b c1226b2 = new C1226b(bArr);
            try {
                ByteOrder m22317I = m22317I(c1226b2);
                this.f5965i0 = m22317I;
                c1226b2.m22281E(m22317I);
                if (c1226b2.readShort() == 85) {
                    z = true;
                }
                c1226b2.close();
                return z;
            } catch (Exception unused) {
                c1226b = c1226b2;
                if (c1226b != null) {
                    c1226b.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                c1226b = c1226b2;
                if (c1226b != null) {
                    c1226b.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: B */
    private static boolean m22324B(FileDescriptor fileDescriptor) {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
                return true;
            } catch (Exception unused) {
                if (f5931a) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
            }
        }
        return false;
    }

    /* renamed from: C */
    private boolean m22323C(HashMap hashMap) {
        C1227c c1227c;
        int m22269i;
        C1227c c1227c2 = (C1227c) hashMap.get("BitsPerSample");
        if (c1227c2 != null) {
            int[] iArr = (int[]) c1227c2.m22267k(this.f5965i0);
            int[] iArr2 = f5935d;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f5961e0 == 3 && (c1227c = (C1227c) hashMap.get("PhotometricInterpretation")) != null && (((m22269i = c1227c.m22269i(this.f5965i0)) == 1 && Arrays.equals(iArr, f5937f)) || (m22269i == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (f5931a) {
            Log.d("ExifInterface", "Unsupported data type value");
            return false;
        }
        return false;
    }

    /* renamed from: D */
    private boolean m22322D(HashMap hashMap) {
        C1227c c1227c = (C1227c) hashMap.get("ImageLength");
        C1227c c1227c2 = (C1227c) hashMap.get("ImageWidth");
        if (c1227c == null || c1227c2 == null) {
            return false;
        }
        return c1227c.m22269i(this.f5965i0) <= 512 && c1227c2.m22269i(this.f5965i0) <= 512;
    }

    /* renamed from: E */
    private boolean m22321E(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = f5948q;
            if (i >= bArr2.length) {
                int i2 = 0;
                while (true) {
                    byte[] bArr3 = f5949r;
                    if (i2 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f5948q.length + i2 + 4] != bArr3[i2]) {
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
    private void m22320F(InputStream inputStream) {
        Objects.requireNonNull(inputStream, "inputstream shouldn't be null");
        for (int i = 0; i < f5919O.length; i++) {
            try {
                try {
                    this.f5963g0[i] = new HashMap<>();
                } catch (IOException e) {
                    this.f5978v0 = false;
                    boolean z = f5931a;
                    if (z) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                    }
                    m22308a();
                    if (!z) {
                        return;
                    }
                }
            } finally {
                m22308a();
                if (f5931a) {
                    m22318H();
                }
            }
        }
        if (!this.f5962f0) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f5961e0 = m22299j(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        C1226b c1226b = new C1226b(inputStream);
        if (!this.f5962f0) {
            switch (this.f5961e0) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 5:
                case 6:
                case 8:
                case 11:
                    m22295n(c1226b);
                    break;
                case 4:
                    m22300i(c1226b, 0, 0);
                    break;
                case 7:
                    m22298k(c1226b);
                    break;
                case 9:
                    m22296m(c1226b);
                    break;
                case 10:
                    m22294o(c1226b);
                    break;
                case 12:
                    m22301h(c1226b);
                    break;
                case 13:
                    m22297l(c1226b);
                    break;
                case 14:
                    m22292q(c1226b);
                    break;
            }
        } else {
            m22293p(c1226b);
        }
        m22313M(c1226b);
        this.f5978v0 = true;
    }

    /* renamed from: G */
    private void m22319G(C1226b c1226b, int i) {
        ByteOrder m22317I = m22317I(c1226b);
        this.f5965i0 = m22317I;
        c1226b.m22281E(m22317I);
        int readUnsignedShort = c1226b.readUnsignedShort();
        int i2 = this.f5961e0;
        if (i2 != 7 && i2 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = c1226b.readInt();
        if (readInt < 8 || readInt >= i) {
            throw new IOException("Invalid first Ifd offset: " + readInt);
        }
        int i3 = readInt - 8;
        if (i3 <= 0 || c1226b.skipBytes(i3) == i3) {
            return;
        }
        throw new IOException("Couldn't jump to first Ifd: " + i3);
    }

    /* renamed from: H */
    private void m22318H() {
        for (int i = 0; i < this.f5963g0.length; i++) {
            Log.d("ExifInterface", "The size of tag group[" + i + "]: " + this.f5963g0[i].size());
            for (Map.Entry<String, C1227c> entry : this.f5963g0[i].entrySet()) {
                C1227c value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.m22268j(this.f5965i0) + "'");
            }
        }
    }

    /* renamed from: I */
    private ByteOrder m22317I(C1226b c1226b) {
        short readShort = c1226b.readShort();
        if (readShort == 18761) {
            if (f5931a) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        } else if (readShort == 19789) {
            if (f5931a) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        } else {
            throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
        }
    }

    /* renamed from: J */
    private void m22316J(byte[] bArr, int i) {
        C1226b c1226b = new C1226b(bArr);
        m22319G(c1226b, bArr.length);
        m22315K(c1226b, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02db  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m22315K(C1226b c1226b, int i) {
        StringBuilder sb;
        String str;
        String str2;
        short s;
        int[] iArr;
        long j;
        boolean z;
        StringBuilder sb2;
        short s2;
        C1228d c1228d;
        long j2;
        int i2;
        int i3;
        int i4;
        long j3;
        int readUnsignedShort;
        String str3;
        int i5 = i;
        this.f5964h0.add(Integer.valueOf(c1226b.f5988f));
        if (c1226b.f5988f + 2 > c1226b.f5987e) {
            return;
        }
        short readShort = c1226b.readShort();
        String str4 = "ExifInterface";
        if (f5931a) {
            Log.d(str4, "numberOfDirectoryEntry: " + ((int) readShort));
        }
        if (c1226b.f5988f + (readShort * 12) > c1226b.f5987e || readShort <= 0) {
            return;
        }
        char c = 0;
        short s3 = 0;
        while (s3 < readShort) {
            int readUnsignedShort2 = c1226b.readUnsignedShort();
            int readUnsignedShort3 = c1226b.readUnsignedShort();
            int readInt = c1226b.readInt();
            long m22279d = c1226b.m22279d() + 4;
            C1228d c1228d2 = f5923S[i5].get(Integer.valueOf(readUnsignedShort2));
            boolean z2 = f5931a;
            if (z2) {
                Object[] objArr = new Object[5];
                objArr[c] = Integer.valueOf(i);
                objArr[1] = Integer.valueOf(readUnsignedShort2);
                objArr[2] = c1228d2 != null ? c1228d2.f5994b : null;
                objArr[3] = Integer.valueOf(readUnsignedShort3);
                objArr[4] = Integer.valueOf(readInt);
                Log.d(str4, String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", objArr));
            }
            if (c1228d2 == null) {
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
                    if (readUnsignedShort3 < f5907C.length) {
                        if (!c1228d2.m22266a(readUnsignedShort3)) {
                            if (z2) {
                                sb2 = new StringBuilder();
                                sb2.append("Skip the tag entry since data format (");
                                sb2.append(f5906B[readUnsignedShort3]);
                                sb2.append(") is unexpected for tag: ");
                                sb2.append(c1228d2.f5994b);
                                Log.d(str4, sb2.toString());
                            }
                            str2 = str4;
                            s = s3;
                        } else {
                            if (readUnsignedShort3 == 7) {
                                readUnsignedShort3 = c1228d2.f5995c;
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
                                    c1226b.m22282D(m22279d);
                                    s2 = readShort;
                                } else {
                                    if (j > 4) {
                                        int readInt2 = c1226b.readInt();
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
                                        int i6 = this.f5961e0;
                                        if (i6 == 7) {
                                            if ("MakerNote".equals(c1228d2.f5994b)) {
                                                this.f5974r0 = readInt2;
                                            } else if (i5 == 6 && "ThumbnailImage".equals(c1228d2.f5994b)) {
                                                this.f5975s0 = readInt2;
                                                this.f5976t0 = readInt;
                                                C1227c m22272f = C1227c.m22272f(6, this.f5965i0);
                                                i4 = readInt;
                                                C1227c m22276b = C1227c.m22276b(this.f5975s0, this.f5965i0);
                                                i2 = readUnsignedShort2;
                                                C1227c m22276b2 = C1227c.m22276b(this.f5976t0, this.f5965i0);
                                                this.f5963g0[4].put("Compression", m22272f);
                                                this.f5963g0[4].put("JPEGInterchangeFormat", m22276b);
                                                this.f5963g0[4].put("JPEGInterchangeFormatLength", m22276b2);
                                            }
                                            i2 = readUnsignedShort2;
                                            i4 = readInt;
                                        } else {
                                            i2 = readUnsignedShort2;
                                            i4 = readInt;
                                            if (i6 == 10 && "JpgFromRaw".equals(c1228d2.f5994b)) {
                                                this.f5977u0 = readInt2;
                                            }
                                        }
                                        long j4 = readInt2;
                                        c1228d = c1228d2;
                                        j2 = j;
                                        if (j4 + j <= c1226b.f5987e) {
                                            c1226b.m22282D(j4);
                                        } else {
                                            if (z2) {
                                                Log.d(str2, "Skip the tag entry since data offset is invalid: " + readInt2);
                                            }
                                            c1226b.m22282D(m22279d);
                                        }
                                    } else {
                                        s2 = readShort;
                                        c1228d = c1228d2;
                                        j2 = j;
                                        i2 = readUnsignedShort2;
                                        i3 = readUnsignedShort3;
                                        i4 = readInt;
                                    }
                                    Integer num = f5926V.get(Integer.valueOf(i2));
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
                                                j5 = c1226b.m22278n();
                                            } else if (i7 == 8) {
                                                readUnsignedShort = c1226b.readShort();
                                            } else if (i7 == 9 || i7 == 13) {
                                                readUnsignedShort = c1226b.readInt();
                                            }
                                            if (z2) {
                                                Log.d(str2, String.format("Offset: %d, tagName: %s", Long.valueOf(j5), c1228d.f5994b));
                                            }
                                            if (j5 > 0 || j5 >= c1226b.f5987e) {
                                                if (z2) {
                                                    str3 = "Skip jump into the IFD since its offset is invalid: " + j5;
                                                    Log.d(str2, str3);
                                                }
                                            } else if (!this.f5964h0.contains(Integer.valueOf((int) j5))) {
                                                c1226b.m22282D(j5);
                                                m22315K(c1226b, num.intValue());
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
                                            readUnsignedShort = c1226b.readUnsignedShort();
                                        }
                                        j5 = readUnsignedShort;
                                        if (z2) {
                                        }
                                        if (j5 > 0) {
                                        }
                                        if (z2) {
                                        }
                                    } else {
                                        C1228d c1228d3 = c1228d;
                                        int m22279d2 = c1226b.m22279d() + this.f5973q0;
                                        byte[] bArr = new byte[(int) j3];
                                        c1226b.readFully(bArr);
                                        C1227c c1227c = new C1227c(i3, i4, m22279d2, bArr);
                                        this.f5963g0[i].put(c1228d3.f5994b, c1227c);
                                        if ("DNGVersion".equals(c1228d3.f5994b)) {
                                            this.f5961e0 = 3;
                                        }
                                        if ((("Make".equals(c1228d3.f5994b) || "Model".equals(c1228d3.f5994b)) && c1227c.m22268j(this.f5965i0).contains("PENTAX")) || ("Compression".equals(c1228d3.f5994b) && c1227c.m22269i(this.f5965i0) == 65535)) {
                                            this.f5961e0 = 8;
                                        }
                                        if (c1226b.m22279d() == m22279d) {
                                            s3 = (short) (s + 1);
                                            i5 = i;
                                            str4 = str2;
                                            readShort = s2;
                                            c = 0;
                                        }
                                    }
                                    c1226b.m22282D(m22279d);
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
        if (c1226b.m22279d() + 4 > c1226b.f5987e) {
            return;
        }
        int readInt3 = c1226b.readInt();
        boolean z3 = f5931a;
        if (z3) {
            Log.d(str5, String.format("nextIfdOffset: %d", Integer.valueOf(readInt3)));
        }
        long j6 = readInt3;
        if (j6 <= 0 || readInt3 >= c1226b.f5987e) {
            if (!z3) {
                return;
            }
            sb = new StringBuilder();
            str = "Stop reading file since a wrong offset may cause an infinite loop: ";
        } else if (!this.f5964h0.contains(Integer.valueOf(readInt3))) {
            c1226b.m22282D(j6);
            if (this.f5963g0[4].isEmpty()) {
                m22315K(c1226b, 4);
                return;
            } else if (!this.f5963g0[5].isEmpty()) {
                return;
            } else {
                m22315K(c1226b, 5);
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
    private void m22314L(C1226b c1226b, int i) {
        C1227c c1227c;
        C1227c c1227c2 = this.f5963g0[i].get("ImageLength");
        C1227c c1227c3 = this.f5963g0[i].get("ImageWidth");
        if ((c1227c2 == null || c1227c3 == null) && (c1227c = this.f5963g0[i].get("JPEGInterchangeFormat")) != null) {
            m22300i(c1226b, c1227c.m22269i(this.f5965i0), i);
        }
    }

    /* renamed from: M */
    private void m22313M(C1226b c1226b) {
        HashMap<String, C1227c> hashMap = this.f5963g0[4];
        C1227c c1227c = hashMap.get("Compression");
        if (c1227c != null) {
            int m22269i = c1227c.m22269i(this.f5965i0);
            this.f5972p0 = m22269i;
            if (m22269i != 1) {
                if (m22269i != 6) {
                    if (m22269i != 7) {
                        return;
                    }
                }
            }
            if (!m22323C(hashMap)) {
                return;
            }
            m22290s(c1226b, hashMap);
            return;
        }
        this.f5972p0 = 6;
        m22291r(c1226b, hashMap);
    }

    /* renamed from: N */
    private static boolean m22312N(byte[] bArr, byte[] bArr2) {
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
    private void m22311O(int i, int i2) {
        String str;
        if (this.f5963g0[i].isEmpty() || this.f5963g0[i2].isEmpty()) {
            if (!f5931a) {
                return;
            }
            Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
            return;
        }
        C1227c c1227c = this.f5963g0[i].get("ImageLength");
        C1227c c1227c2 = this.f5963g0[i].get("ImageWidth");
        C1227c c1227c3 = this.f5963g0[i2].get("ImageLength");
        C1227c c1227c4 = this.f5963g0[i2].get("ImageWidth");
        if (c1227c == null || c1227c2 == null) {
            if (!f5931a) {
                return;
            }
            str = "First image does not contain valid size information";
        } else if (c1227c3 != null && c1227c4 != null) {
            int m22269i = c1227c.m22269i(this.f5965i0);
            int m22269i2 = c1227c2.m22269i(this.f5965i0);
            int m22269i3 = c1227c3.m22269i(this.f5965i0);
            int m22269i4 = c1227c4.m22269i(this.f5965i0);
            if (m22269i >= m22269i3 || m22269i2 >= m22269i4) {
                return;
            }
            HashMap<String, C1227c>[] hashMapArr = this.f5963g0;
            HashMap<String, C1227c> hashMap = hashMapArr[i];
            hashMapArr[i] = hashMapArr[i2];
            hashMapArr[i2] = hashMap;
            return;
        } else if (!f5931a) {
            return;
        } else {
            str = "Second image does not contain valid size information";
        }
        Log.d("ExifInterface", str);
    }

    /* renamed from: P */
    private void m22310P(C1226b c1226b, int i) {
        StringBuilder sb;
        String arrays;
        C1227c m22272f;
        C1227c m22272f2;
        C1227c c1227c = this.f5963g0[i].get("DefaultCropSize");
        C1227c c1227c2 = this.f5963g0[i].get("SensorTopBorder");
        C1227c c1227c3 = this.f5963g0[i].get("SensorLeftBorder");
        C1227c c1227c4 = this.f5963g0[i].get("SensorBottomBorder");
        C1227c c1227c5 = this.f5963g0[i].get("SensorRightBorder");
        if (c1227c == null) {
            if (c1227c2 == null || c1227c3 == null || c1227c4 == null || c1227c5 == null) {
                m22314L(c1226b, i);
                return;
            }
            int m22269i = c1227c2.m22269i(this.f5965i0);
            int m22269i2 = c1227c4.m22269i(this.f5965i0);
            int m22269i3 = c1227c5.m22269i(this.f5965i0);
            int m22269i4 = c1227c3.m22269i(this.f5965i0);
            if (m22269i2 <= m22269i || m22269i3 <= m22269i4) {
                return;
            }
            C1227c m22272f3 = C1227c.m22272f(m22269i2 - m22269i, this.f5965i0);
            C1227c m22272f4 = C1227c.m22272f(m22269i3 - m22269i4, this.f5965i0);
            this.f5963g0[i].put("ImageLength", m22272f3);
            this.f5963g0[i].put("ImageWidth", m22272f4);
        } else if (c1227c.f5989a == 5) {
            C1229e[] c1229eArr = (C1229e[]) c1227c.m22267k(this.f5965i0);
            if (c1229eArr != null && c1229eArr.length == 2) {
                m22272f = C1227c.m22274d(c1229eArr[0], this.f5965i0);
                m22272f2 = C1227c.m22274d(c1229eArr[1], this.f5965i0);
                this.f5963g0[i].put("ImageWidth", m22272f);
                this.f5963g0[i].put("ImageLength", m22272f2);
                return;
            }
            sb = new StringBuilder();
            sb.append("Invalid crop size values. cropSize=");
            arrays = Arrays.toString(c1229eArr);
            sb.append(arrays);
            Log.w("ExifInterface", sb.toString());
        } else {
            int[] iArr = (int[]) c1227c.m22267k(this.f5965i0);
            if (iArr != null && iArr.length == 2) {
                m22272f = C1227c.m22272f(iArr[0], this.f5965i0);
                m22272f2 = C1227c.m22272f(iArr[1], this.f5965i0);
                this.f5963g0[i].put("ImageWidth", m22272f);
                this.f5963g0[i].put("ImageLength", m22272f2);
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
    private void m22309Q() {
        m22311O(0, 5);
        m22311O(0, 4);
        m22311O(5, 4);
        C1227c c1227c = this.f5963g0[1].get("PixelXDimension");
        C1227c c1227c2 = this.f5963g0[1].get("PixelYDimension");
        if (c1227c != null && c1227c2 != null) {
            this.f5963g0[0].put("ImageWidth", c1227c);
            this.f5963g0[0].put("ImageLength", c1227c2);
        }
        if (this.f5963g0[4].isEmpty() && m22322D(this.f5963g0[5])) {
            HashMap<String, C1227c>[] hashMapArr = this.f5963g0;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap<>();
        }
        if (!m22322D(this.f5963g0[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
    }

    /* renamed from: a */
    private void m22308a() {
        String m22304e = m22304e("DateTimeOriginal");
        if (m22304e != null && m22304e("DateTime") == null) {
            this.f5963g0[0].put("DateTime", C1227c.m22277a(m22304e));
        }
        if (m22304e("ImageWidth") == null) {
            this.f5963g0[0].put("ImageWidth", C1227c.m22276b(0L, this.f5965i0));
        }
        if (m22304e("ImageLength") == null) {
            this.f5963g0[0].put("ImageLength", C1227c.m22276b(0L, this.f5965i0));
        }
        if (m22304e("Orientation") == null) {
            this.f5963g0[0].put("Orientation", C1227c.m22276b(0L, this.f5965i0));
        }
        if (m22304e("LightSource") == null) {
            this.f5963g0[1].put("LightSource", C1227c.m22276b(0L, this.f5965i0));
        }
    }

    /* renamed from: b */
    private static String m22307b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            sb.append(String.format("%02x", Byte.valueOf(bArr[i])));
        }
        return sb.toString();
    }

    /* renamed from: c */
    private static void m22306c(Closeable closeable) {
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
    private static long[] m22305d(Object obj) {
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
    private C1227c m22302g(String str) {
        Objects.requireNonNull(str, "tag shouldn't be null");
        if ("ISOSpeedRatings".equals(str)) {
            if (f5931a) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < f5919O.length; i++) {
            C1227c c1227c = this.f5963g0[i].get(str);
            if (c1227c != null) {
                return c1227c;
            }
        }
        return null;
    }

    /* renamed from: h */
    private void m22301h(C1226b c1226b) {
        String str;
        String str2;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                mediaMetadataRetriever.setDataSource(new C1225a(c1226b));
            } else {
                FileDescriptor fileDescriptor = this.f5959c0;
                if (fileDescriptor != null) {
                    mediaMetadataRetriever.setDataSource(fileDescriptor);
                } else {
                    String str3 = this.f5958b0;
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
                this.f5963g0[0].put("ImageWidth", C1227c.m22272f(Integer.parseInt(str4), this.f5965i0));
            }
            if (str != null) {
                this.f5963g0[0].put("ImageLength", C1227c.m22272f(Integer.parseInt(str), this.f5965i0));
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
                this.f5963g0[0].put("Orientation", C1227c.m22272f(i, this.f5965i0));
            }
            if (extractMetadata != null && extractMetadata2 != null) {
                int parseInt2 = Integer.parseInt(extractMetadata);
                int parseInt3 = Integer.parseInt(extractMetadata2);
                if (parseInt3 <= 6) {
                    throw new IOException("Invalid exif length");
                }
                c1226b.m22282D(parseInt2);
                byte[] bArr = new byte[6];
                if (c1226b.read(bArr) != 6) {
                    throw new IOException("Can't read identifier");
                }
                int i2 = parseInt2 + 6;
                int i3 = parseInt3 - 6;
                if (!Arrays.equals(bArr, f5928X)) {
                    throw new IOException("Invalid identifier");
                }
                byte[] bArr2 = new byte[i3];
                if (c1226b.read(bArr2) != i3) {
                    throw new IOException("Can't read exif");
                }
                this.f5973q0 = i2;
                m22316J(bArr2, 0);
            }
            if (f5931a) {
                Log.d("ExifInterface", "Heif meta: " + str4 + "x" + str + ", rotation " + str2);
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0199, code lost:
        r20.m22281E(r19.f5965i0);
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
    private void m22300i(C1226b c1226b, int i, int i2) {
        byte readByte;
        byte readByte2;
        int i3;
        if (f5931a) {
            Log.d("ExifInterface", "getJpegAttributes starting with: " + c1226b);
        }
        c1226b.m22281E(ByteOrder.BIG_ENDIAN);
        c1226b.m22282D(i);
        byte b = -1;
        if (c1226b.readByte() != -1) {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
        }
        int i4 = 1;
        int i5 = i + 1;
        if (c1226b.readByte() != -40) {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
        }
        int i6 = i5 + 1;
        while (true) {
            if (c1226b.readByte() != b) {
                throw new IOException("Invalid marker:" + Integer.toHexString(readByte2 & 255));
            }
            int i7 = i6 + i4;
            byte readByte3 = c1226b.readByte();
            boolean z = f5931a;
            if (z) {
                Log.d("ExifInterface", "Found JPEG segment indicator: " + Integer.toHexString(readByte3 & 255));
            }
            int i8 = i7 + i4;
            if (readByte3 != -39 && readByte3 != -38) {
                int readUnsignedShort = c1226b.readUnsignedShort() - 2;
                int i9 = i8 + 2;
                if (z) {
                    Log.d("ExifInterface", "JPEG segment: " + Integer.toHexString(readByte3 & 255) + " (length: " + (readUnsignedShort + 2) + ")");
                }
                if (readUnsignedShort < 0) {
                    throw new IOException("Invalid length");
                }
                if (readByte3 == -31) {
                    byte[] bArr = new byte[readUnsignedShort];
                    c1226b.readFully(bArr);
                    i3 = i9 + readUnsignedShort;
                    byte[] bArr2 = f5928X;
                    if (m22312N(bArr, bArr2)) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr, bArr2.length, readUnsignedShort);
                        this.f5973q0 = i9 + bArr2.length;
                        m22316J(copyOfRange, i2);
                    } else {
                        byte[] bArr3 = f5929Y;
                        if (m22312N(bArr, bArr3)) {
                            int length = i9 + bArr3.length;
                            byte[] copyOfRange2 = Arrays.copyOfRange(bArr, bArr3.length, readUnsignedShort);
                            if (m22304e("Xmp") == null) {
                                this.f5963g0[0].put("Xmp", new C1227c(1, copyOfRange2.length, length, copyOfRange2));
                                this.f5979w0 = true;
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
                                            if (c1226b.skipBytes(i4) != i4) {
                                                throw new IOException("Invalid SOFx");
                                            }
                                            this.f5963g0[i2].put("ImageLength", C1227c.m22276b(c1226b.readUnsignedShort(), this.f5965i0));
                                            this.f5963g0[i2].put("ImageWidth", C1227c.m22276b(c1226b.readUnsignedShort(), this.f5965i0));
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
                    if (c1226b.skipBytes(readUnsignedShort) != readUnsignedShort) {
                        throw new IOException("Invalid JPEG segment");
                    }
                    i6 = i3 + readUnsignedShort;
                    b = -1;
                    i4 = 1;
                } else {
                    byte[] bArr4 = new byte[readUnsignedShort];
                    if (c1226b.read(bArr4) != readUnsignedShort) {
                        throw new IOException("Invalid exif");
                    }
                    if (m22304e("UserComment") == null) {
                        this.f5963g0[i4].put("UserComment", C1227c.m22277a(new String(bArr4, f5927W)));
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
    private int m22299j(BufferedInputStream bufferedInputStream) {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (m22286w(bArr)) {
            return 4;
        }
        if (m22283z(bArr)) {
            return 9;
        }
        if (m22287v(bArr)) {
            return 12;
        }
        if (m22285x(bArr)) {
            return 7;
        }
        if (m22325A(bArr)) {
            return 10;
        }
        if (m22284y(bArr)) {
            return 13;
        }
        return m22321E(bArr) ? 14 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m22298k(C1226b c1226b) {
        long j;
        C1227c c1227c;
        C1227c c1227c2;
        C1227c c1227c3;
        m22295n(c1226b);
        C1227c c1227c4 = this.f5963g0[1].get("MakerNote");
        if (c1227c4 != null) {
            C1226b c1226b2 = new C1226b(c1227c4.f5992d);
            c1226b2.m22281E(this.f5965i0);
            byte[] bArr = f5942k;
            byte[] bArr2 = new byte[bArr.length];
            c1226b2.readFully(bArr2);
            c1226b2.m22282D(0L);
            byte[] bArr3 = f5943l;
            byte[] bArr4 = new byte[bArr3.length];
            c1226b2.readFully(bArr4);
            if (!Arrays.equals(bArr2, bArr)) {
                if (Arrays.equals(bArr4, bArr3)) {
                    j = 12;
                }
                m22315K(c1226b2, 6);
                c1227c = this.f5963g0[7].get("PreviewImageStart");
                c1227c2 = this.f5963g0[7].get("PreviewImageLength");
                if (c1227c != null && c1227c2 != null) {
                    this.f5963g0[5].put("JPEGInterchangeFormat", c1227c);
                    this.f5963g0[5].put("JPEGInterchangeFormatLength", c1227c2);
                }
                c1227c3 = this.f5963g0[8].get("AspectFrame");
                if (c1227c3 != null) {
                    return;
                }
                int[] iArr = (int[]) c1227c3.m22267k(this.f5965i0);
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
                    C1227c m22272f = C1227c.m22272f(i, this.f5965i0);
                    C1227c m22272f2 = C1227c.m22272f(i2, this.f5965i0);
                    this.f5963g0[0].put("ImageWidth", m22272f);
                    this.f5963g0[0].put("ImageLength", m22272f2);
                    return;
                }
            }
            j = 8;
            c1226b2.m22282D(j);
            m22315K(c1226b2, 6);
            c1227c = this.f5963g0[7].get("PreviewImageStart");
            c1227c2 = this.f5963g0[7].get("PreviewImageLength");
            if (c1227c != null) {
                this.f5963g0[5].put("JPEGInterchangeFormat", c1227c);
                this.f5963g0[5].put("JPEGInterchangeFormatLength", c1227c2);
            }
            c1227c3 = this.f5963g0[8].get("AspectFrame");
            if (c1227c3 != null) {
            }
        }
    }

    /* renamed from: l */
    private void m22297l(C1226b c1226b) {
        if (f5931a) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + c1226b);
        }
        c1226b.m22281E(ByteOrder.BIG_ENDIAN);
        byte[] bArr = f5944m;
        c1226b.skipBytes(bArr.length);
        int length = bArr.length + 0;
        while (true) {
            try {
                int readInt = c1226b.readInt();
                int i = length + 4;
                byte[] bArr2 = new byte[4];
                if (c1226b.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i2 = i + 4;
                if (i2 == 16 && !Arrays.equals(bArr2, f5946o)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f5947p)) {
                    return;
                }
                if (Arrays.equals(bArr2, f5945n)) {
                    byte[] bArr3 = new byte[readInt];
                    if (c1226b.read(bArr3) != readInt) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + m22307b(bArr2));
                    }
                    int readInt2 = c1226b.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == readInt2) {
                        this.f5973q0 = i2;
                        m22316J(bArr3, 0);
                        m22309Q();
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                }
                int i3 = readInt + 4;
                c1226b.skipBytes(i3);
                length = i2 + i3;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    /* renamed from: m */
    private void m22296m(C1226b c1226b) {
        c1226b.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        c1226b.read(bArr);
        c1226b.skipBytes(4);
        c1226b.read(bArr2);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        m22300i(c1226b, i, 5);
        c1226b.m22282D(i2);
        c1226b.m22281E(ByteOrder.BIG_ENDIAN);
        int readInt = c1226b.readInt();
        if (f5931a) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i3 = 0; i3 < readInt; i3++) {
            int readUnsignedShort = c1226b.readUnsignedShort();
            int readUnsignedShort2 = c1226b.readUnsignedShort();
            if (readUnsignedShort == f5914J.f5993a) {
                short readShort = c1226b.readShort();
                short readShort2 = c1226b.readShort();
                C1227c m22272f = C1227c.m22272f(readShort, this.f5965i0);
                C1227c m22272f2 = C1227c.m22272f(readShort2, this.f5965i0);
                this.f5963g0[0].put("ImageLength", m22272f);
                this.f5963g0[0].put("ImageWidth", m22272f2);
                if (!f5931a) {
                    return;
                }
                Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                return;
            }
            c1226b.skipBytes(readUnsignedShort2);
        }
    }

    /* renamed from: n */
    private void m22295n(C1226b c1226b) {
        C1227c c1227c;
        m22319G(c1226b, c1226b.available());
        m22315K(c1226b, 0);
        m22310P(c1226b, 0);
        m22310P(c1226b, 5);
        m22310P(c1226b, 4);
        m22309Q();
        if (this.f5961e0 != 8 || (c1227c = this.f5963g0[1].get("MakerNote")) == null) {
            return;
        }
        C1226b c1226b2 = new C1226b(c1227c.f5992d);
        c1226b2.m22281E(this.f5965i0);
        c1226b2.m22282D(6L);
        m22315K(c1226b2, 9);
        C1227c c1227c2 = this.f5963g0[9].get("ColorSpace");
        if (c1227c2 == null) {
            return;
        }
        this.f5963g0[1].put("ColorSpace", c1227c2);
    }

    /* renamed from: o */
    private void m22294o(C1226b c1226b) {
        m22295n(c1226b);
        if (this.f5963g0[0].get("JpgFromRaw") != null) {
            m22300i(c1226b, this.f5977u0, 5);
        }
        C1227c c1227c = this.f5963g0[0].get("ISO");
        C1227c c1227c2 = this.f5963g0[1].get("PhotographicSensitivity");
        if (c1227c == null || c1227c2 != null) {
            return;
        }
        this.f5963g0[1].put("PhotographicSensitivity", c1227c);
    }

    /* renamed from: p */
    private void m22293p(C1226b c1226b) {
        byte[] bArr = f5928X;
        c1226b.skipBytes(bArr.length);
        byte[] bArr2 = new byte[c1226b.available()];
        c1226b.readFully(bArr2);
        this.f5973q0 = bArr.length;
        m22316J(bArr2, 0);
    }

    /* renamed from: q */
    private void m22292q(C1226b c1226b) {
        if (f5931a) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + c1226b);
        }
        c1226b.m22281E(ByteOrder.LITTLE_ENDIAN);
        c1226b.skipBytes(f5948q.length);
        int readInt = c1226b.readInt() + 8;
        int skipBytes = c1226b.skipBytes(f5949r.length) + 8;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                if (c1226b.read(bArr) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int readInt2 = c1226b.readInt();
                int i = skipBytes + 4 + 4;
                if (Arrays.equals(f5950s, bArr)) {
                    byte[] bArr2 = new byte[readInt2];
                    if (c1226b.read(bArr2) == readInt2) {
                        this.f5973q0 = i;
                        m22316J(bArr2, 0);
                        this.f5973q0 = i;
                        return;
                    }
                    throw new IOException("Failed to read given length for given PNG chunk type: " + m22307b(bArr));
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
                int skipBytes2 = c1226b.skipBytes(readInt2);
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
    private void m22291r(C1226b c1226b, HashMap hashMap) {
        C1227c c1227c = (C1227c) hashMap.get("JPEGInterchangeFormat");
        C1227c c1227c2 = (C1227c) hashMap.get("JPEGInterchangeFormatLength");
        if (c1227c == null || c1227c2 == null) {
            return;
        }
        int m22269i = c1227c.m22269i(this.f5965i0);
        int m22269i2 = c1227c2.m22269i(this.f5965i0);
        if (this.f5961e0 == 7) {
            m22269i += this.f5974r0;
        }
        int min = Math.min(m22269i2, c1226b.m22280b() - m22269i);
        if (m22269i > 0 && min > 0) {
            this.f5966j0 = true;
            int i = this.f5973q0 + m22269i;
            this.f5969m0 = i;
            this.f5970n0 = min;
            if (this.f5958b0 == null && this.f5960d0 == null && this.f5959c0 == null) {
                byte[] bArr = new byte[min];
                c1226b.m22282D(i);
                c1226b.readFully(bArr);
                this.f5971o0 = bArr;
            }
        }
        if (!f5931a) {
            return;
        }
        Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + m22269i + ", length: " + min);
    }

    /* renamed from: s */
    private void m22290s(C1226b c1226b, HashMap hashMap) {
        String str;
        C1227c c1227c = (C1227c) hashMap.get("StripOffsets");
        C1227c c1227c2 = (C1227c) hashMap.get("StripByteCounts");
        if (c1227c == null || c1227c2 == null) {
            return;
        }
        long[] m22305d = m22305d(c1227c.m22267k(this.f5965i0));
        long[] m22305d2 = m22305d(c1227c2.m22267k(this.f5965i0));
        if (m22305d == null || m22305d.length == 0) {
            str = "stripOffsets should not be null or have zero length.";
        } else if (m22305d2 == null || m22305d2.length == 0) {
            str = "stripByteCounts should not be null or have zero length.";
        } else if (m22305d.length == m22305d2.length) {
            long j = 0;
            for (long j2 : m22305d2) {
                j += j2;
            }
            int i = (int) j;
            byte[] bArr = new byte[i];
            this.f5968l0 = true;
            this.f5967k0 = true;
            this.f5966j0 = true;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < m22305d.length; i4++) {
                int i5 = (int) m22305d[i4];
                int i6 = (int) m22305d2[i4];
                if (i4 < m22305d.length - 1 && i5 + i6 != m22305d[i4 + 1]) {
                    this.f5968l0 = false;
                }
                int i7 = i5 - i2;
                if (i7 < 0) {
                    Log.d("ExifInterface", "Invalid strip offset value");
                }
                c1226b.m22282D(i7);
                int i8 = i2 + i7;
                byte[] bArr2 = new byte[i6];
                c1226b.read(bArr2);
                i2 = i8 + i6;
                System.arraycopy(bArr2, 0, bArr, i3, i6);
                i3 += i6;
            }
            this.f5971o0 = bArr;
            if (!this.f5968l0) {
                return;
            }
            this.f5969m0 = ((int) m22305d[0]) + this.f5973q0;
            this.f5970n0 = i;
            return;
        } else {
            str = "stripOffsets and stripByteCounts should have same length.";
        }
        Log.w("ExifInterface", str);
    }

    /* renamed from: t */
    private void m22289t(String str) {
        Objects.requireNonNull(str, "filename cannot be null");
        FileInputStream fileInputStream = null;
        this.f5960d0 = null;
        this.f5958b0 = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (m22324B(fileInputStream2.getFD())) {
                    this.f5959c0 = fileInputStream2.getFD();
                } else {
                    this.f5959c0 = null;
                }
                m22320F(fileInputStream2);
                m22306c(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                m22306c(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: u */
    private static boolean m22288u(BufferedInputStream bufferedInputStream) {
        byte[] bArr = f5928X;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i = 0;
        while (true) {
            byte[] bArr3 = f5928X;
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
    private boolean m22287v(byte[] bArr) {
        C1226b c1226b;
        long readInt;
        byte[] bArr2;
        C1226b c1226b2 = null;
        try {
            try {
                c1226b = new C1226b(bArr);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            readInt = c1226b.readInt();
            bArr2 = new byte[4];
            c1226b.read(bArr2);
        } catch (Exception e2) {
            e = e2;
            c1226b2 = c1226b;
            if (f5931a) {
                Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
            }
            if (c1226b2 != null) {
                c1226b2.close();
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            c1226b2 = c1226b;
            if (c1226b2 != null) {
                c1226b2.close();
            }
            throw th;
        }
        if (!Arrays.equals(bArr2, f5939h)) {
            c1226b.close();
            return false;
        }
        long j = 16;
        if (readInt == 1) {
            readInt = c1226b.readLong();
            if (readInt < 16) {
                c1226b.close();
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
            c1226b.close();
            return false;
        }
        byte[] bArr3 = new byte[4];
        boolean z = false;
        boolean z2 = false;
        for (long j3 = 0; j3 < j2 / 4; j3++) {
            if (c1226b.read(bArr3) != 4) {
                c1226b.close();
                return false;
            }
            if (j3 != 1) {
                if (Arrays.equals(bArr3, f5940i)) {
                    z = true;
                } else if (Arrays.equals(bArr3, f5941j)) {
                    z2 = true;
                }
                if (z && z2) {
                    c1226b.close();
                    return true;
                }
            }
        }
        c1226b.close();
        return false;
    }

    /* renamed from: w */
    private static boolean m22286w(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = f5938g;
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
    private boolean m22285x(byte[] bArr) {
        boolean z = false;
        C1226b c1226b = null;
        try {
            C1226b c1226b2 = new C1226b(bArr);
            try {
                ByteOrder m22317I = m22317I(c1226b2);
                this.f5965i0 = m22317I;
                c1226b2.m22281E(m22317I);
                short readShort = c1226b2.readShort();
                if (readShort == 20306 || readShort == 21330) {
                    z = true;
                }
                c1226b2.close();
                return z;
            } catch (Exception unused) {
                c1226b = c1226b2;
                if (c1226b != null) {
                    c1226b.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                c1226b = c1226b2;
                if (c1226b != null) {
                    c1226b.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: y */
    private boolean m22284y(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = f5944m;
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
    private boolean m22283z(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i = 0; i < bytes.length; i++) {
            if (bArr[i] != bytes[i]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public String m22304e(String str) {
        String str2;
        Objects.requireNonNull(str, "tag shouldn't be null");
        C1227c m22302g = m22302g(str);
        if (m22302g != null) {
            if (!f5925U.contains(str)) {
                return m22302g.m22268j(this.f5965i0);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = m22302g.f5989a;
                if (i == 5 || i == 10) {
                    C1229e[] c1229eArr = (C1229e[]) m22302g.m22267k(this.f5965i0);
                    if (c1229eArr != null && c1229eArr.length == 3) {
                        return String.format("%02d:%02d:%02d", Integer.valueOf((int) (((float) c1229eArr[0].f5997a) / ((float) c1229eArr[0].f5998b))), Integer.valueOf((int) (((float) c1229eArr[1].f5997a) / ((float) c1229eArr[1].f5998b))), Integer.valueOf((int) (((float) c1229eArr[2].f5997a) / ((float) c1229eArr[2].f5998b))));
                    }
                    str2 = "Invalid GPS Timestamp array. array=" + Arrays.toString(c1229eArr);
                } else {
                    str2 = "GPS Timestamp format is not rational. format=" + m22302g.f5989a;
                }
                Log.w("ExifInterface", str2);
                return null;
            }
            try {
                return Double.toString(m22302g.m22270h(this.f5965i0));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* renamed from: f */
    public int m22303f(String str, int i) {
        Objects.requireNonNull(str, "tag shouldn't be null");
        C1227c m22302g = m22302g(str);
        if (m22302g == null) {
            return i;
        }
        try {
            return m22302g.m22269i(this.f5965i0);
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
