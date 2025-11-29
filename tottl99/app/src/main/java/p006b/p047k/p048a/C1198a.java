package p006b.p047k.p048a;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.p381uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C6510cb;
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
public class C1198a {

    /* renamed from: A */
    private static SimpleDateFormat f5914A;

    /* renamed from: E */
    private static final C1202d[] f5918E;

    /* renamed from: F */
    private static final C1202d[] f5919F;

    /* renamed from: G */
    private static final C1202d[] f5920G;

    /* renamed from: H */
    private static final C1202d[] f5921H;

    /* renamed from: I */
    private static final C1202d[] f5922I;

    /* renamed from: K */
    private static final C1202d[] f5924K;

    /* renamed from: L */
    private static final C1202d[] f5925L;

    /* renamed from: M */
    private static final C1202d[] f5926M;

    /* renamed from: N */
    private static final C1202d[] f5927N;

    /* renamed from: O */
    static final C1202d[][] f5928O;

    /* renamed from: S */
    private static final HashMap<Integer, C1202d>[] f5932S;

    /* renamed from: T */
    private static final HashMap<String, C1202d>[] f5933T;

    /* renamed from: W */
    static final Charset f5936W;

    /* renamed from: X */
    static final byte[] f5937X;

    /* renamed from: Y */
    private static final byte[] f5938Y;

    /* renamed from: Z */
    private static final Pattern f5939Z;

    /* renamed from: a0 */
    private static final Pattern f5941a0;

    /* renamed from: b0 */
    private String f5967b0;

    /* renamed from: c0 */
    private FileDescriptor f5968c0;

    /* renamed from: d0 */
    private AssetManager.AssetInputStream f5969d0;

    /* renamed from: e0 */
    private int f5970e0;

    /* renamed from: f0 */
    private boolean f5971f0;

    /* renamed from: g0 */
    private final HashMap<String, C1201c>[] f5972g0;

    /* renamed from: h0 */
    private Set<Integer> f5973h0;

    /* renamed from: i0 */
    private ByteOrder f5974i0;

    /* renamed from: j0 */
    private boolean f5975j0;

    /* renamed from: k0 */
    private boolean f5976k0;

    /* renamed from: l0 */
    private boolean f5977l0;

    /* renamed from: m0 */
    private int f5978m0;

    /* renamed from: n0 */
    private int f5979n0;

    /* renamed from: o0 */
    private byte[] f5980o0;

    /* renamed from: p0 */
    private int f5981p0;

    /* renamed from: q0 */
    private int f5982q0;

    /* renamed from: r0 */
    private int f5983r0;

    /* renamed from: s0 */
    private int f5984s0;

    /* renamed from: t0 */
    private int f5985t0;

    /* renamed from: u0 */
    private int f5986u0;

    /* renamed from: v0 */
    private boolean f5987v0;

    /* renamed from: w0 */
    private boolean f5988w0;

    /* renamed from: a */
    private static final boolean f5940a = Log.isLoggable("ExifInterface", 3);

    /* renamed from: b */
    private static final List<Integer> f5942b = Arrays.asList(1, 6, 3, 8);

    /* renamed from: c */
    private static final List<Integer> f5943c = Arrays.asList(2, 7, 4, 5);

    /* renamed from: d */
    public static final int[] f5944d = {8, 8, 8};

    /* renamed from: e */
    public static final int[] f5945e = {4};

    /* renamed from: f */
    public static final int[] f5946f = {8};

    /* renamed from: g */
    static final byte[] f5947g = {-1, -40, -1};

    /* renamed from: h */
    private static final byte[] f5948h = {102, 116, 121, 112};

    /* renamed from: i */
    private static final byte[] f5949i = {109, 105, 102, 49};

    /* renamed from: j */
    private static final byte[] f5950j = {104, 101, 105, 99};

    /* renamed from: k */
    private static final byte[] f5951k = {79, 76, 89, 77, 80, 0};

    /* renamed from: l */
    private static final byte[] f5952l = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: m */
    private static final byte[] f5953m = {-119, 80, 78, 71, C6510cb.f24267k, 10, 26, 10};

    /* renamed from: n */
    private static final byte[] f5954n = {101, 88, 73, 102};

    /* renamed from: o */
    private static final byte[] f5955o = {73, 72, 68, 82};

    /* renamed from: p */
    private static final byte[] f5956p = {73, 69, 78, 68};

    /* renamed from: q */
    private static final byte[] f5957q = {82, 73, 70, 70};

    /* renamed from: r */
    private static final byte[] f5958r = {87, 69, 66, 80};

    /* renamed from: s */
    private static final byte[] f5959s = {69, 88, 73, 70};

    /* renamed from: t */
    private static final byte[] f5960t = {-99, 1, 42};

    /* renamed from: u */
    private static final byte[] f5961u = "VP8X".getBytes(Charset.defaultCharset());

    /* renamed from: v */
    private static final byte[] f5962v = "VP8L".getBytes(Charset.defaultCharset());

    /* renamed from: w */
    private static final byte[] f5963w = "VP8 ".getBytes(Charset.defaultCharset());

    /* renamed from: x */
    private static final byte[] f5964x = "ANIM".getBytes(Charset.defaultCharset());

    /* renamed from: y */
    private static final byte[] f5965y = "ANMF".getBytes(Charset.defaultCharset());

    /* renamed from: z */
    private static final byte[] f5966z = "XMP ".getBytes(Charset.defaultCharset());

    /* renamed from: B */
    static final String[] f5915B = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: C */
    static final int[] f5916C = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: D */
    static final byte[] f5917D = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: J */
    private static final C1202d f5923J = new C1202d("StripOffsets", 273, 3);

    /* renamed from: P */
    private static final C1202d[] f5929P = {new C1202d("SubIFDPointer", 330, 4), new C1202d("ExifIFDPointer", 34665, 4), new C1202d("GPSInfoIFDPointer", 34853, 4), new C1202d("InteroperabilityIFDPointer", 40965, 4), new C1202d("CameraSettingsIFDPointer", 8224, 1), new C1202d("ImageProcessingIFDPointer", 8256, 1)};

    /* renamed from: Q */
    private static final C1202d f5930Q = new C1202d("JPEGInterchangeFormat", 513, 4);

    /* renamed from: R */
    private static final C1202d f5931R = new C1202d("JPEGInterchangeFormatLength", 514, 4);

    /* renamed from: U */
    private static final HashSet<String> f5934U = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));

    /* renamed from: V */
    private static final HashMap<Integer, Integer> f5935V = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.k.a.a$a */
    /* loaded from: classes.dex */
    public class C1199a extends MediaDataSource {

        /* renamed from: a */
        long f5989a;

        /* renamed from: b */
        final /* synthetic */ C1200b f5990b;

        C1199a(C1200b c1200b) {
            this.f5990b = c1200b;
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
                long j2 = this.f5989a;
                if (j2 != j) {
                    if (j2 >= 0 && j >= j2 + this.f5990b.available()) {
                        return -1;
                    }
                    this.f5990b.mo6261B(j);
                    this.f5989a = j;
                }
                if (i2 > this.f5990b.available()) {
                    i2 = this.f5990b.available();
                }
                int read = this.f5990b.read(bArr, i, i2);
                if (read >= 0) {
                    this.f5989a += read;
                    return read;
                }
            } catch (IOException unused) {
            }
            this.f5989a = -1L;
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.k.a.a$b */
    /* loaded from: classes.dex */
    public static class C1200b extends InputStream implements DataInput {

        /* renamed from: a */
        private static final ByteOrder f5992a = ByteOrder.LITTLE_ENDIAN;

        /* renamed from: b */
        private static final ByteOrder f5993b = ByteOrder.BIG_ENDIAN;

        /* renamed from: c */
        private DataInputStream f5994c;

        /* renamed from: d */
        private ByteOrder f5995d;

        /* renamed from: e */
        final int f5996e;

        /* renamed from: f */
        int f5997f;

        public C1200b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        C1200b(InputStream inputStream, ByteOrder byteOrder) {
            this.f5995d = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f5994c = dataInputStream;
            int available = dataInputStream.available();
            this.f5996e = available;
            this.f5997f = 0;
            this.f5994c.mark(available);
            this.f5995d = byteOrder;
        }

        public C1200b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr));
        }

        /* renamed from: B */
        public void mo6261B(long j) {
            int i = this.f5997f;
            if (i > j) {
                this.f5997f = 0;
                this.f5994c.reset();
                this.f5994c.mark(this.f5996e);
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
        public void mo6262C(ByteOrder byteOrder) {
            this.f5995d = byteOrder;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f5994c.available();
        }

        /* renamed from: b */
        public int mo6264b() {
            return this.f5996e;
        }

        /* renamed from: d */
        public int mo6265d() {
            return this.f5997f;
        }

        /* renamed from: l */
        public long mo6266l() {
            return readInt() & 4294967295L;
        }

        @Override // java.io.InputStream
        public int read() {
            this.f5997f++;
            return this.f5994c.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            int read = this.f5994c.read(bArr, i, i2);
            this.f5997f += read;
            return read;
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f5997f++;
            return this.f5994c.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() {
            int i = this.f5997f + 1;
            this.f5997f = i;
            if (i <= this.f5996e) {
                int read = this.f5994c.read();
                if (read < 0) {
                    throw new EOFException();
                }
                return (byte) read;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f5997f += 2;
            return this.f5994c.readChar();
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
            int length = this.f5997f + bArr.length;
            this.f5997f = length;
            if (length <= this.f5996e) {
                if (this.f5994c.read(bArr, 0, bArr.length) != bArr.length) {
                    throw new IOException("Couldn't read up to the length of buffer");
                }
                return;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) {
            int i3 = this.f5997f + i2;
            this.f5997f = i3;
            if (i3 <= this.f5996e) {
                if (this.f5994c.read(bArr, i, i2) != i2) {
                    throw new IOException("Couldn't read up to the length of buffer");
                }
                return;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public int readInt() {
            int i = this.f5997f + 4;
            this.f5997f = i;
            if (i <= this.f5996e) {
                int read = this.f5994c.read();
                int read2 = this.f5994c.read();
                int read3 = this.f5994c.read();
                int read4 = this.f5994c.read();
                if ((read | read2 | read3 | read4) < 0) {
                    throw new EOFException();
                }
                ByteOrder byteOrder = this.f5995d;
                if (byteOrder == f5992a) {
                    return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                }
                if (byteOrder == f5993b) {
                    return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
                }
                throw new IOException("Invalid byte order: " + this.f5995d);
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
            int i = this.f5997f + 8;
            this.f5997f = i;
            if (i <= this.f5996e) {
                int read = this.f5994c.read();
                int read2 = this.f5994c.read();
                int read3 = this.f5994c.read();
                int read4 = this.f5994c.read();
                int read5 = this.f5994c.read();
                int read6 = this.f5994c.read();
                int read7 = this.f5994c.read();
                int read8 = this.f5994c.read();
                if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) < 0) {
                    throw new EOFException();
                }
                ByteOrder byteOrder = this.f5995d;
                if (byteOrder == f5992a) {
                    return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                }
                if (byteOrder == f5993b) {
                    return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
                }
                throw new IOException("Invalid byte order: " + this.f5995d);
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public short readShort() {
            int i = this.f5997f + 2;
            this.f5997f = i;
            if (i <= this.f5996e) {
                int read = this.f5994c.read();
                int read2 = this.f5994c.read();
                if ((read | read2) < 0) {
                    throw new EOFException();
                }
                ByteOrder byteOrder = this.f5995d;
                if (byteOrder == f5992a) {
                    return (short) ((read2 << 8) + read);
                }
                if (byteOrder == f5993b) {
                    return (short) ((read << 8) + read2);
                }
                throw new IOException("Invalid byte order: " + this.f5995d);
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f5997f += 2;
            return this.f5994c.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f5997f++;
            return this.f5994c.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() {
            int i = this.f5997f + 2;
            this.f5997f = i;
            if (i <= this.f5996e) {
                int read = this.f5994c.read();
                int read2 = this.f5994c.read();
                if ((read | read2) < 0) {
                    throw new EOFException();
                }
                ByteOrder byteOrder = this.f5995d;
                if (byteOrder == f5992a) {
                    return (read2 << 8) + read;
                }
                if (byteOrder == f5993b) {
                    return (read << 8) + read2;
                }
                throw new IOException("Invalid byte order: " + this.f5995d);
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) {
            int min = Math.min(i, this.f5996e - this.f5997f);
            int i2 = 0;
            while (i2 < min) {
                i2 += this.f5994c.skipBytes(min - i2);
            }
            this.f5997f += i2;
            return i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.k.a.a$c */
    /* loaded from: classes.dex */
    public static class C1201c {

        /* renamed from: a */
        public final int f5998a;

        /* renamed from: b */
        public final int f5999b;

        /* renamed from: c */
        public final long f6000c;

        /* renamed from: d */
        public final byte[] f6001d;

        C1201c(int i, int i2, long j, byte[] bArr) {
            this.f5998a = i;
            this.f5999b = i2;
            this.f6000c = j;
            this.f6001d = bArr;
        }

        C1201c(int i, int i2, byte[] bArr) {
            this(i, i2, -1L, bArr);
        }

        /* renamed from: a */
        public static C1201c m6685a(String str) {
            byte[] bytes = (str + (char) 0).getBytes(C1198a.f5936W);
            return new C1201c(2, bytes.length, bytes);
        }

        /* renamed from: b */
        public static C1201c m6686b(long j, ByteOrder byteOrder) {
            return m6687c(new long[]{j}, byteOrder);
        }

        /* renamed from: c */
        public static C1201c m6687c(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C1198a.f5916C[4] * jArr.length]);
            wrap.order(byteOrder);
            for (long j : jArr) {
                wrap.putInt((int) j);
            }
            return new C1201c(4, jArr.length, wrap.array());
        }

        /* renamed from: d */
        public static C1201c m6688d(C1203e c1203e, ByteOrder byteOrder) {
            return m6689e(new C1203e[]{c1203e}, byteOrder);
        }

        /* renamed from: e */
        public static C1201c m6689e(C1203e[] c1203eArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C1198a.f5916C[5] * c1203eArr.length]);
            wrap.order(byteOrder);
            for (C1203e c1203e : c1203eArr) {
                wrap.putInt((int) c1203e.f6006a);
                wrap.putInt((int) c1203e.f6007b);
            }
            return new C1201c(5, c1203eArr.length, wrap.array());
        }

        /* renamed from: f */
        public static C1201c m6690f(int i, ByteOrder byteOrder) {
            return m6691g(new int[]{i}, byteOrder);
        }

        /* renamed from: g */
        public static C1201c m6691g(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C1198a.f5916C[3] * iArr.length]);
            wrap.order(byteOrder);
            for (int i : iArr) {
                wrap.putShort((short) i);
            }
            return new C1201c(3, iArr.length, wrap.array());
        }

        /* renamed from: h */
        public double mo6284h(ByteOrder byteOrder) {
            Object mo6287k = mo6287k(byteOrder);
            if (mo6287k != null) {
                if (mo6287k instanceof String) {
                    return Double.parseDouble((String) mo6287k);
                }
                if (mo6287k instanceof long[]) {
                    long[] jArr = (long[]) mo6287k;
                    if (jArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return jArr[0];
                } else if (mo6287k instanceof int[]) {
                    int[] iArr = (int[]) mo6287k;
                    if (iArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return iArr[0];
                } else if (mo6287k instanceof double[]) {
                    double[] dArr = (double[]) mo6287k;
                    if (dArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return dArr[0];
                } else if (!(mo6287k instanceof C1203e[])) {
                    throw new NumberFormatException("Couldn't find a double value");
                } else {
                    C1203e[] c1203eArr = (C1203e[]) mo6287k;
                    if (c1203eArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return c1203eArr[0].mo6290a();
                }
            }
            throw new NumberFormatException("NULL can't be converted to a double value");
        }

        /* renamed from: i */
        public int mo6285i(ByteOrder byteOrder) {
            Object mo6287k = mo6287k(byteOrder);
            if (mo6287k != null) {
                if (mo6287k instanceof String) {
                    return Integer.parseInt((String) mo6287k);
                }
                if (mo6287k instanceof long[]) {
                    long[] jArr = (long[]) mo6287k;
                    if (jArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return (int) jArr[0];
                } else if (!(mo6287k instanceof int[])) {
                    throw new NumberFormatException("Couldn't find a integer value");
                } else {
                    int[] iArr = (int[]) mo6287k;
                    if (iArr.length != 1) {
                        throw new NumberFormatException("There are more than one component");
                    }
                    return iArr[0];
                }
            }
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }

        /* renamed from: j */
        public String mo6286j(ByteOrder byteOrder) {
            Object mo6287k = mo6287k(byteOrder);
            if (mo6287k == null) {
                return null;
            }
            if (mo6287k instanceof String) {
                return (String) mo6287k;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (mo6287k instanceof long[]) {
                long[] jArr = (long[]) mo6287k;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (mo6287k instanceof int[]) {
                int[] iArr = (int[]) mo6287k;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (mo6287k instanceof double[]) {
                double[] dArr = (double[]) mo6287k;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (!(mo6287k instanceof C1203e[])) {
                return null;
            } else {
                C1203e[] c1203eArr = (C1203e[]) mo6287k;
                while (i < c1203eArr.length) {
                    sb.append(c1203eArr[i].f6006a);
                    sb.append('/');
                    sb.append(c1203eArr[i].f6007b);
                    i++;
                    if (i != c1203eArr.length) {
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
        Object mo6287k(ByteOrder byteOrder) {
            C1200b c1200b;
            InputStream inputStream;
            byte b;
            byte[] bArr;
            InputStream inputStream2 = null;
            try {
                try {
                    c1200b = new C1200b(this.f6001d);
                    try {
                        c1200b.mo6262C(byteOrder);
                        boolean z = true;
                        int i = 0;
                        switch (this.f5998a) {
                            case 1:
                            case 6:
                                byte[] bArr2 = this.f6001d;
                                if (bArr2.length != 1 || bArr2[0] < 0 || bArr2[0] > 1) {
                                    String str = new String(this.f6001d, C1198a.f5936W);
                                    try {
                                        c1200b.close();
                                    } catch (IOException e) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (this.f6001d[0] + 48)});
                                try {
                                    c1200b.close();
                                } catch (IOException e2) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (this.f5999b >= C1198a.f5917D.length) {
                                    int i2 = 0;
                                    while (true) {
                                        bArr = C1198a.f5917D;
                                        if (i2 < bArr.length) {
                                            if (this.f6001d[i2] != bArr[i2]) {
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
                                while (i < this.f5999b && (b = this.f6001d[i]) != 0) {
                                    if (b >= 32) {
                                        sb.append((char) b);
                                    } else {
                                        sb.append('?');
                                    }
                                    i++;
                                }
                                String sb2 = sb.toString();
                                try {
                                    c1200b.close();
                                } catch (IOException e3) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                }
                                return sb2;
                            case 3:
                                int[] iArr = new int[this.f5999b];
                                while (i < this.f5999b) {
                                    iArr[i] = c1200b.readUnsignedShort();
                                    i++;
                                }
                                try {
                                    c1200b.close();
                                } catch (IOException e4) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                }
                                return iArr;
                            case 4:
                                long[] jArr = new long[this.f5999b];
                                while (i < this.f5999b) {
                                    jArr[i] = c1200b.mo6266l();
                                    i++;
                                }
                                try {
                                    c1200b.close();
                                } catch (IOException e5) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                                }
                                return jArr;
                            case 5:
                                C1203e[] c1203eArr = new C1203e[this.f5999b];
                                while (i < this.f5999b) {
                                    c1203eArr[i] = new C1203e(c1200b.mo6266l(), c1200b.mo6266l());
                                    i++;
                                }
                                try {
                                    c1200b.close();
                                } catch (IOException e6) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                                }
                                return c1203eArr;
                            case 8:
                                int[] iArr2 = new int[this.f5999b];
                                while (i < this.f5999b) {
                                    iArr2[i] = c1200b.readShort();
                                    i++;
                                }
                                try {
                                    c1200b.close();
                                } catch (IOException e7) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                                }
                                return iArr2;
                            case 9:
                                int[] iArr3 = new int[this.f5999b];
                                while (i < this.f5999b) {
                                    iArr3[i] = c1200b.readInt();
                                    i++;
                                }
                                try {
                                    c1200b.close();
                                } catch (IOException e8) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e8);
                                }
                                return iArr3;
                            case 10:
                                C1203e[] c1203eArr2 = new C1203e[this.f5999b];
                                while (i < this.f5999b) {
                                    c1203eArr2[i] = new C1203e(c1200b.readInt(), c1200b.readInt());
                                    i++;
                                }
                                try {
                                    c1200b.close();
                                } catch (IOException e9) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e9);
                                }
                                return c1203eArr2;
                            case 11:
                                double[] dArr = new double[this.f5999b];
                                while (i < this.f5999b) {
                                    dArr[i] = c1200b.readFloat();
                                    i++;
                                }
                                try {
                                    c1200b.close();
                                } catch (IOException e10) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                }
                                return dArr;
                            case 12:
                                double[] dArr2 = new double[this.f5999b];
                                while (i < this.f5999b) {
                                    dArr2[i] = c1200b.readDouble();
                                    i++;
                                }
                                try {
                                    c1200b.close();
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                }
                                return dArr2;
                            default:
                                try {
                                    c1200b.close();
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                }
                                return null;
                        }
                    } catch (IOException e13) {
                        e = e13;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (c1200b != null) {
                            try {
                                c1200b.close();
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
                c1200b = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                }
                throw th;
            }
        }

        public String toString() {
            return "(" + C1198a.f5915B[this.f5998a] + ", data length:" + this.f6001d.length + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.k.a.a$d */
    /* loaded from: classes.dex */
    public static class C1202d {

        /* renamed from: a */
        public final int f6002a;

        /* renamed from: b */
        public final String f6003b;

        /* renamed from: c */
        public final int f6004c;

        /* renamed from: d */
        public final int f6005d;

        C1202d(String str, int i, int i2) {
            this.f6003b = str;
            this.f6002a = i;
            this.f6004c = i2;
            this.f6005d = -1;
        }

        C1202d(String str, int i, int i2, int i3) {
            this.f6003b = str;
            this.f6002a = i;
            this.f6004c = i2;
            this.f6005d = i3;
        }

        /* renamed from: a */
        boolean mo6289a(int i) {
            int i2;
            int i3 = this.f6004c;
            if (i3 == 7 || i == 7 || i3 == i || (i2 = this.f6005d) == i) {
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
    public static class C1203e {

        /* renamed from: a */
        public final long f6006a;

        /* renamed from: b */
        public final long f6007b;

        C1203e(long j, long j2) {
            if (j2 == 0) {
                this.f6006a = 0L;
                this.f6007b = 1L;
                return;
            }
            this.f6006a = j;
            this.f6007b = j2;
        }

        /* renamed from: a */
        public double mo6290a() {
            return this.f6006a / this.f6007b;
        }

        public String toString() {
            return this.f6006a + "/" + this.f6007b;
        }
    }

    static {
        C1202d[] c1202dArr;
        C1202d[] c1202dArr2 = {new C1202d("NewSubfileType", 254, 4), new C1202d("SubfileType", 255, 4), new C1202d("ImageWidth", LogType.UNEXP, 3, 4), new C1202d("ImageLength", 257, 3, 4), new C1202d("BitsPerSample", 258, 3), new C1202d("Compression", 259, 3), new C1202d("PhotometricInterpretation", 262, 3), new C1202d("ImageDescription", SubsamplingScaleImageView.ORIENTATION_270, 2), new C1202d("Make", 271, 2), new C1202d("Model", 272, 2), new C1202d("StripOffsets", 273, 3, 4), new C1202d("Orientation", 274, 3), new C1202d("SamplesPerPixel", 277, 3), new C1202d("RowsPerStrip", 278, 3, 4), new C1202d("StripByteCounts", 279, 3, 4), new C1202d("XResolution", 282, 5), new C1202d("YResolution", 283, 5), new C1202d("PlanarConfiguration", 284, 3), new C1202d("ResolutionUnit", 296, 3), new C1202d("TransferFunction", 301, 3), new C1202d("Software", 305, 2), new C1202d("DateTime", 306, 2), new C1202d("Artist", 315, 2), new C1202d("WhitePoint", 318, 5), new C1202d("PrimaryChromaticities", 319, 5), new C1202d("SubIFDPointer", 330, 4), new C1202d("JPEGInterchangeFormat", 513, 4), new C1202d("JPEGInterchangeFormatLength", 514, 4), new C1202d("YCbCrCoefficients", 529, 5), new C1202d("YCbCrSubSampling", 530, 3), new C1202d("YCbCrPositioning", 531, 3), new C1202d("ReferenceBlackWhite", 532, 5), new C1202d("Copyright", 33432, 2), new C1202d("ExifIFDPointer", 34665, 4), new C1202d("GPSInfoIFDPointer", 34853, 4), new C1202d("SensorTopBorder", 4, 4), new C1202d("SensorLeftBorder", 5, 4), new C1202d("SensorBottomBorder", 6, 4), new C1202d("SensorRightBorder", 7, 4), new C1202d("ISO", 23, 3), new C1202d("JpgFromRaw", 46, 7), new C1202d("Xmp", 700, 1)};
        f5918E = c1202dArr2;
        C1202d[] c1202dArr3 = {new C1202d("ExposureTime", 33434, 5), new C1202d("FNumber", 33437, 5), new C1202d("ExposureProgram", 34850, 3), new C1202d("SpectralSensitivity", 34852, 2), new C1202d("PhotographicSensitivity", 34855, 3), new C1202d("OECF", 34856, 7), new C1202d("SensitivityType", 34864, 3), new C1202d("StandardOutputSensitivity", 34865, 4), new C1202d("RecommendedExposureIndex", 34866, 4), new C1202d("ISOSpeed", 34867, 4), new C1202d("ISOSpeedLatitudeyyy", 34868, 4), new C1202d("ISOSpeedLatitudezzz", 34869, 4), new C1202d("ExifVersion", 36864, 2), new C1202d("DateTimeOriginal", 36867, 2), new C1202d("DateTimeDigitized", 36868, 2), new C1202d("OffsetTime", 36880, 2), new C1202d("OffsetTimeOriginal", 36881, 2), new C1202d("OffsetTimeDigitized", 36882, 2), new C1202d("ComponentsConfiguration", 37121, 7), new C1202d("CompressedBitsPerPixel", 37122, 5), new C1202d("ShutterSpeedValue", 37377, 10), new C1202d("ApertureValue", 37378, 5), new C1202d("BrightnessValue", 37379, 10), new C1202d("ExposureBiasValue", 37380, 10), new C1202d("MaxApertureValue", 37381, 5), new C1202d("SubjectDistance", 37382, 5), new C1202d("MeteringMode", 37383, 3), new C1202d("LightSource", 37384, 3), new C1202d("Flash", 37385, 3), new C1202d("FocalLength", 37386, 5), new C1202d("SubjectArea", 37396, 3), new C1202d("MakerNote", 37500, 7), new C1202d("UserComment", 37510, 7), new C1202d("SubSecTime", 37520, 2), new C1202d("SubSecTimeOriginal", 37521, 2), new C1202d("SubSecTimeDigitized", 37522, 2), new C1202d("FlashpixVersion", 40960, 7), new C1202d("ColorSpace", 40961, 3), new C1202d("PixelXDimension", 40962, 3, 4), new C1202d("PixelYDimension", 40963, 3, 4), new C1202d("RelatedSoundFile", 40964, 2), new C1202d("InteroperabilityIFDPointer", 40965, 4), new C1202d("FlashEnergy", 41483, 5), new C1202d("SpatialFrequencyResponse", 41484, 7), new C1202d("FocalPlaneXResolution", 41486, 5), new C1202d("FocalPlaneYResolution", 41487, 5), new C1202d("FocalPlaneResolutionUnit", 41488, 3), new C1202d("SubjectLocation", 41492, 3), new C1202d("ExposureIndex", 41493, 5), new C1202d("SensingMethod", 41495, 3), new C1202d("FileSource", 41728, 7), new C1202d("SceneType", 41729, 7), new C1202d("CFAPattern", 41730, 7), new C1202d("CustomRendered", 41985, 3), new C1202d("ExposureMode", 41986, 3), new C1202d("WhiteBalance", 41987, 3), new C1202d("DigitalZoomRatio", 41988, 5), new C1202d("FocalLengthIn35mmFilm", 41989, 3), new C1202d("SceneCaptureType", 41990, 3), new C1202d("GainControl", 41991, 3), new C1202d("Contrast", 41992, 3), new C1202d("Saturation", 41993, 3), new C1202d("Sharpness", 41994, 3), new C1202d("DeviceSettingDescription", 41995, 7), new C1202d("SubjectDistanceRange", 41996, 3), new C1202d("ImageUniqueID", 42016, 2), new C1202d("CameraOwnerName", 42032, 2), new C1202d("BodySerialNumber", 42033, 2), new C1202d("LensSpecification", 42034, 5), new C1202d("LensMake", 42035, 2), new C1202d("LensModel", 42036, 2), new C1202d("Gamma", 42240, 5), new C1202d("DNGVersion", 50706, 1), new C1202d("DefaultCropSize", 50720, 3, 4)};
        f5919F = c1202dArr3;
        C1202d[] c1202dArr4 = {new C1202d("GPSVersionID", 0, 1), new C1202d("GPSLatitudeRef", 1, 2), new C1202d("GPSLatitude", 2, 5), new C1202d("GPSLongitudeRef", 3, 2), new C1202d("GPSLongitude", 4, 5), new C1202d("GPSAltitudeRef", 5, 1), new C1202d("GPSAltitude", 6, 5), new C1202d("GPSTimeStamp", 7, 5), new C1202d("GPSSatellites", 8, 2), new C1202d("GPSStatus", 9, 2), new C1202d("GPSMeasureMode", 10, 2), new C1202d("GPSDOP", 11, 5), new C1202d("GPSSpeedRef", 12, 2), new C1202d("GPSSpeed", 13, 5), new C1202d("GPSTrackRef", 14, 2), new C1202d("GPSTrack", 15, 5), new C1202d("GPSImgDirectionRef", 16, 2), new C1202d("GPSImgDirection", 17, 5), new C1202d("GPSMapDatum", 18, 2), new C1202d("GPSDestLatitudeRef", 19, 2), new C1202d("GPSDestLatitude", 20, 5), new C1202d("GPSDestLongitudeRef", 21, 2), new C1202d("GPSDestLongitude", 22, 5), new C1202d("GPSDestBearingRef", 23, 2), new C1202d("GPSDestBearing", 24, 5), new C1202d("GPSDestDistanceRef", 25, 2), new C1202d("GPSDestDistance", 26, 5), new C1202d("GPSProcessingMethod", 27, 7), new C1202d("GPSAreaInformation", 28, 7), new C1202d("GPSDateStamp", 29, 2), new C1202d("GPSDifferential", 30, 3), new C1202d("GPSHPositioningError", 31, 5)};
        f5920G = c1202dArr4;
        C1202d[] c1202dArr5 = {new C1202d("InteroperabilityIndex", 1, 2)};
        f5921H = c1202dArr5;
        C1202d[] c1202dArr6 = {new C1202d("NewSubfileType", 254, 4), new C1202d("SubfileType", 255, 4), new C1202d("ThumbnailImageWidth", LogType.UNEXP, 3, 4), new C1202d("ThumbnailImageLength", 257, 3, 4), new C1202d("BitsPerSample", 258, 3), new C1202d("Compression", 259, 3), new C1202d("PhotometricInterpretation", 262, 3), new C1202d("ImageDescription", SubsamplingScaleImageView.ORIENTATION_270, 2), new C1202d("Make", 271, 2), new C1202d("Model", 272, 2), new C1202d("StripOffsets", 273, 3, 4), new C1202d("ThumbnailOrientation", 274, 3), new C1202d("SamplesPerPixel", 277, 3), new C1202d("RowsPerStrip", 278, 3, 4), new C1202d("StripByteCounts", 279, 3, 4), new C1202d("XResolution", 282, 5), new C1202d("YResolution", 283, 5), new C1202d("PlanarConfiguration", 284, 3), new C1202d("ResolutionUnit", 296, 3), new C1202d("TransferFunction", 301, 3), new C1202d("Software", 305, 2), new C1202d("DateTime", 306, 2), new C1202d("Artist", 315, 2), new C1202d("WhitePoint", 318, 5), new C1202d("PrimaryChromaticities", 319, 5), new C1202d("SubIFDPointer", 330, 4), new C1202d("JPEGInterchangeFormat", 513, 4), new C1202d("JPEGInterchangeFormatLength", 514, 4), new C1202d("YCbCrCoefficients", 529, 5), new C1202d("YCbCrSubSampling", 530, 3), new C1202d("YCbCrPositioning", 531, 3), new C1202d("ReferenceBlackWhite", 532, 5), new C1202d("Copyright", 33432, 2), new C1202d("ExifIFDPointer", 34665, 4), new C1202d("GPSInfoIFDPointer", 34853, 4), new C1202d("DNGVersion", 50706, 1), new C1202d("DefaultCropSize", 50720, 3, 4)};
        f5922I = c1202dArr6;
        C1202d[] c1202dArr7 = {new C1202d("ThumbnailImage", LogType.UNEXP, 7), new C1202d("CameraSettingsIFDPointer", 8224, 4), new C1202d("ImageProcessingIFDPointer", 8256, 4)};
        f5924K = c1202dArr7;
        C1202d[] c1202dArr8 = {new C1202d("PreviewImageStart", 257, 4), new C1202d("PreviewImageLength", 258, 4)};
        f5925L = c1202dArr8;
        C1202d[] c1202dArr9 = {new C1202d("AspectFrame", 4371, 3)};
        f5926M = c1202dArr9;
        C1202d[] c1202dArr10 = {new C1202d("ColorSpace", 55, 3)};
        f5927N = c1202dArr10;
        C1202d[][] c1202dArr11 = {c1202dArr2, c1202dArr3, c1202dArr4, c1202dArr5, c1202dArr6, c1202dArr2, c1202dArr7, c1202dArr8, c1202dArr9, c1202dArr10};
        f5928O = c1202dArr11;
        f5932S = new HashMap[c1202dArr11.length];
        f5933T = new HashMap[c1202dArr11.length];
        Charset forName = Charset.forName("US-ASCII");
        f5936W = forName;
        f5937X = "Exif\u0000\u0000".getBytes(forName);
        f5938Y = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
        f5914A = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            C1202d[][] c1202dArr12 = f5928O;
            if (i >= c1202dArr12.length) {
                HashMap<Integer, Integer> hashMap = f5935V;
                C1202d[] c1202dArr13 = f5929P;
                hashMap.put(Integer.valueOf(c1202dArr13[0].f6002a), 5);
                hashMap.put(Integer.valueOf(c1202dArr13[1].f6002a), 1);
                hashMap.put(Integer.valueOf(c1202dArr13[2].f6002a), 2);
                hashMap.put(Integer.valueOf(c1202dArr13[3].f6002a), 3);
                hashMap.put(Integer.valueOf(c1202dArr13[4].f6002a), 7);
                hashMap.put(Integer.valueOf(c1202dArr13[5].f6002a), 8);
                f5939Z = Pattern.compile(".*[1-9].*");
                f5941a0 = Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
                return;
            }
            f5932S[i] = new HashMap<>();
            f5933T[i] = new HashMap<>();
            for (C1202d c1202d : c1202dArr12[i]) {
                f5932S[i].put(Integer.valueOf(c1202d.f6002a), c1202d);
                f5933T[i].put(c1202d.f6003b, c1202d);
            }
            i++;
        }
    }

    public C1198a(InputStream inputStream) {
        this(inputStream, false);
    }

    private C1198a(InputStream inputStream, boolean z) {
        C1202d[][] c1202dArr = f5928O;
        this.f5972g0 = new HashMap[c1202dArr.length];
        this.f5973h0 = new HashSet(c1202dArr.length);
        this.f5974i0 = ByteOrder.BIG_ENDIAN;
        Objects.requireNonNull(inputStream, "inputStream cannot be null");
        this.f5967b0 = null;
        if (z) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            if (!m6672u(bufferedInputStream)) {
                Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
                return;
            }
            this.f5971f0 = true;
            this.f5969d0 = null;
            this.f5968c0 = null;
            inputStream = bufferedInputStream;
        } else {
            if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f5969d0 = (AssetManager.AssetInputStream) inputStream;
            } else {
                if (inputStream instanceof FileInputStream) {
                    FileInputStream fileInputStream = (FileInputStream) inputStream;
                    if (m6638B(fileInputStream.getFD())) {
                        this.f5969d0 = null;
                        this.f5968c0 = fileInputStream.getFD();
                    }
                }
                this.f5969d0 = null;
            }
            this.f5968c0 = null;
        }
        m6642F(inputStream);
    }

    public C1198a(String str) {
        C1202d[][] c1202dArr = f5928O;
        this.f5972g0 = new HashMap[c1202dArr.length];
        this.f5973h0 = new HashSet(c1202dArr.length);
        this.f5974i0 = ByteOrder.BIG_ENDIAN;
        Objects.requireNonNull(str, "filename cannot be null");
        m6671t(str);
    }

    /* renamed from: A */
    private boolean m6637A(byte[] bArr) {
        boolean z = false;
        C1200b c1200b = null;
        try {
            C1200b c1200b2 = new C1200b(bArr);
            try {
                ByteOrder m6645I = m6645I(c1200b2);
                this.f5974i0 = m6645I;
                c1200b2.mo6262C(m6645I);
                if (c1200b2.readShort() == 85) {
                    z = true;
                }
                c1200b2.close();
                return z;
            } catch (Exception unused) {
                c1200b = c1200b2;
                if (c1200b != null) {
                    c1200b.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                c1200b = c1200b2;
                if (c1200b != null) {
                    c1200b.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: B */
    private static boolean m6638B(FileDescriptor fileDescriptor) {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
                return true;
            } catch (Exception unused) {
                if (f5940a) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
            }
        }
        return false;
    }

    /* renamed from: C */
    private boolean m6639C(HashMap hashMap) {
        C1201c c1201c;
        int mo6285i;
        C1201c c1201c2 = (C1201c) hashMap.get("BitsPerSample");
        if (c1201c2 != null) {
            int[] iArr = (int[]) c1201c2.mo6287k(this.f5974i0);
            int[] iArr2 = f5944d;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f5970e0 == 3 && (c1201c = (C1201c) hashMap.get("PhotometricInterpretation")) != null && (((mo6285i = c1201c.mo6285i(this.f5974i0)) == 1 && Arrays.equals(iArr, f5946f)) || (mo6285i == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (f5940a) {
            Log.d("ExifInterface", "Unsupported data type value");
            return false;
        }
        return false;
    }

    /* renamed from: D */
    private boolean m6640D(HashMap hashMap) {
        C1201c c1201c = (C1201c) hashMap.get("ImageLength");
        C1201c c1201c2 = (C1201c) hashMap.get("ImageWidth");
        if (c1201c == null || c1201c2 == null) {
            return false;
        }
        return c1201c.mo6285i(this.f5974i0) <= 512 && c1201c2.mo6285i(this.f5974i0) <= 512;
    }

    /* renamed from: E */
    private boolean m6641E(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = f5957q;
            if (i >= bArr2.length) {
                int i2 = 0;
                while (true) {
                    byte[] bArr3 = f5958r;
                    if (i2 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f5957q.length + i2 + 4] != bArr3[i2]) {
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
    private void m6642F(InputStream inputStream) {
        Objects.requireNonNull(inputStream, "inputstream shouldn't be null");
        for (int i = 0; i < f5928O.length; i++) {
            try {
                try {
                    this.f5972g0[i] = new HashMap<>();
                } catch (IOException e) {
                    this.f5987v0 = false;
                    boolean z = f5940a;
                    if (z) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                    }
                    m6654a();
                    if (!z) {
                        return;
                    }
                }
            } finally {
                m6654a();
                if (f5940a) {
                    m6644H();
                }
            }
        }
        if (!this.f5971f0) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f5970e0 = m6661j(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        C1200b c1200b = new C1200b(inputStream);
        if (!this.f5971f0) {
            switch (this.f5970e0) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 5:
                case 6:
                case 8:
                case 11:
                    m6665n(c1200b);
                    break;
                case 4:
                    m6660i(c1200b, 0, 0);
                    break;
                case 7:
                    m6662k(c1200b);
                    break;
                case 9:
                    m6664m(c1200b);
                    break;
                case 10:
                    m6666o(c1200b);
                    break;
                case 12:
                    m6659h(c1200b);
                    break;
                case 13:
                    m6663l(c1200b);
                    break;
                case 14:
                    m6668q(c1200b);
                    break;
            }
        } else {
            m6667p(c1200b);
        }
        m6649M(c1200b);
        this.f5987v0 = true;
    }

    /* renamed from: G */
    private void m6643G(C1200b c1200b, int i) {
        ByteOrder m6645I = m6645I(c1200b);
        this.f5974i0 = m6645I;
        c1200b.mo6262C(m6645I);
        int readUnsignedShort = c1200b.readUnsignedShort();
        int i2 = this.f5970e0;
        if (i2 != 7 && i2 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = c1200b.readInt();
        if (readInt < 8 || readInt >= i) {
            throw new IOException("Invalid first Ifd offset: " + readInt);
        }
        int i3 = readInt - 8;
        if (i3 <= 0 || c1200b.skipBytes(i3) == i3) {
            return;
        }
        throw new IOException("Couldn't jump to first Ifd: " + i3);
    }

    /* renamed from: H */
    private void m6644H() {
        for (int i = 0; i < this.f5972g0.length; i++) {
            Log.d("ExifInterface", "The size of tag group[" + i + "]: " + this.f5972g0[i].size());
            for (Map.Entry<String, C1201c> entry : this.f5972g0[i].entrySet()) {
                C1201c value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.mo6286j(this.f5974i0) + "'");
            }
        }
    }

    /* renamed from: I */
    private ByteOrder m6645I(C1200b c1200b) {
        short readShort = c1200b.readShort();
        if (readShort == 18761) {
            if (f5940a) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        } else if (readShort == 19789) {
            if (f5940a) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        } else {
            throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
        }
    }

    /* renamed from: J */
    private void m6646J(byte[] bArr, int i) {
        C1200b c1200b = new C1200b(bArr);
        m6643G(c1200b, bArr.length);
        m6647K(c1200b, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02db  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m6647K(C1200b c1200b, int i) {
        StringBuilder sb;
        String str;
        String str2;
        short s;
        int[] iArr;
        long j;
        boolean z;
        StringBuilder sb2;
        short s2;
        C1202d c1202d;
        long j2;
        int i2;
        int i3;
        int i4;
        long j3;
        int readUnsignedShort;
        String str3;
        int i5 = i;
        this.f5973h0.add(Integer.valueOf(c1200b.f5997f));
        if (c1200b.f5997f + 2 > c1200b.f5996e) {
            return;
        }
        short readShort = c1200b.readShort();
        String str4 = "ExifInterface";
        if (f5940a) {
            Log.d(str4, "numberOfDirectoryEntry: " + ((int) readShort));
        }
        if (c1200b.f5997f + (readShort * 12) > c1200b.f5996e || readShort <= 0) {
            return;
        }
        char c = 0;
        short s3 = 0;
        while (s3 < readShort) {
            int readUnsignedShort2 = c1200b.readUnsignedShort();
            int readUnsignedShort3 = c1200b.readUnsignedShort();
            int readInt = c1200b.readInt();
            long mo6265d = c1200b.mo6265d() + 4;
            C1202d c1202d2 = f5932S[i5].get(Integer.valueOf(readUnsignedShort2));
            boolean z2 = f5940a;
            if (z2) {
                Object[] objArr = new Object[5];
                objArr[c] = Integer.valueOf(i);
                objArr[1] = Integer.valueOf(readUnsignedShort2);
                objArr[2] = c1202d2 != null ? c1202d2.f6003b : null;
                objArr[3] = Integer.valueOf(readUnsignedShort3);
                objArr[4] = Integer.valueOf(readInt);
                Log.d(str4, String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", objArr));
            }
            if (c1202d2 == null) {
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
                    if (readUnsignedShort3 < f5916C.length) {
                        if (!c1202d2.mo6289a(readUnsignedShort3)) {
                            if (z2) {
                                sb2 = new StringBuilder();
                                sb2.append("Skip the tag entry since data format (");
                                sb2.append(f5915B[readUnsignedShort3]);
                                sb2.append(") is unexpected for tag: ");
                                sb2.append(c1202d2.f6003b);
                                Log.d(str4, sb2.toString());
                            }
                            str2 = str4;
                            s = s3;
                        } else {
                            if (readUnsignedShort3 == 7) {
                                readUnsignedShort3 = c1202d2.f6004c;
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
                                    c1200b.mo6261B(mo6265d);
                                    s2 = readShort;
                                } else {
                                    if (j > 4) {
                                        int readInt2 = c1200b.readInt();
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
                                        int i6 = this.f5970e0;
                                        if (i6 == 7) {
                                            if ("MakerNote".equals(c1202d2.f6003b)) {
                                                this.f5983r0 = readInt2;
                                            } else if (i5 == 6 && "ThumbnailImage".equals(c1202d2.f6003b)) {
                                                this.f5984s0 = readInt2;
                                                this.f5985t0 = readInt;
                                                C1201c m6690f = C1201c.m6690f(6, this.f5974i0);
                                                i4 = readInt;
                                                C1201c m6686b = C1201c.m6686b(this.f5984s0, this.f5974i0);
                                                i2 = readUnsignedShort2;
                                                C1201c m6686b2 = C1201c.m6686b(this.f5985t0, this.f5974i0);
                                                this.f5972g0[4].put("Compression", m6690f);
                                                this.f5972g0[4].put("JPEGInterchangeFormat", m6686b);
                                                this.f5972g0[4].put("JPEGInterchangeFormatLength", m6686b2);
                                            }
                                            i2 = readUnsignedShort2;
                                            i4 = readInt;
                                        } else {
                                            i2 = readUnsignedShort2;
                                            i4 = readInt;
                                            if (i6 == 10 && "JpgFromRaw".equals(c1202d2.f6003b)) {
                                                this.f5986u0 = readInt2;
                                            }
                                        }
                                        long j4 = readInt2;
                                        c1202d = c1202d2;
                                        j2 = j;
                                        if (j4 + j <= c1200b.f5996e) {
                                            c1200b.mo6261B(j4);
                                        } else {
                                            if (z2) {
                                                Log.d(str2, "Skip the tag entry since data offset is invalid: " + readInt2);
                                            }
                                            c1200b.mo6261B(mo6265d);
                                        }
                                    } else {
                                        s2 = readShort;
                                        c1202d = c1202d2;
                                        j2 = j;
                                        i2 = readUnsignedShort2;
                                        i3 = readUnsignedShort3;
                                        i4 = readInt;
                                    }
                                    Integer num = f5935V.get(Integer.valueOf(i2));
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
                                                j5 = c1200b.mo6266l();
                                            } else if (i7 == 8) {
                                                readUnsignedShort = c1200b.readShort();
                                            } else if (i7 == 9 || i7 == 13) {
                                                readUnsignedShort = c1200b.readInt();
                                            }
                                            if (z2) {
                                                Log.d(str2, String.format("Offset: %d, tagName: %s", Long.valueOf(j5), c1202d.f6003b));
                                            }
                                            if (j5 > 0 || j5 >= c1200b.f5996e) {
                                                if (z2) {
                                                    str3 = "Skip jump into the IFD since its offset is invalid: " + j5;
                                                    Log.d(str2, str3);
                                                }
                                            } else if (!this.f5973h0.contains(Integer.valueOf((int) j5))) {
                                                c1200b.mo6261B(j5);
                                                m6647K(c1200b, num.intValue());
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
                                            readUnsignedShort = c1200b.readUnsignedShort();
                                        }
                                        j5 = readUnsignedShort;
                                        if (z2) {
                                        }
                                        if (j5 > 0) {
                                        }
                                        if (z2) {
                                        }
                                    } else {
                                        C1202d c1202d3 = c1202d;
                                        int mo6265d2 = c1200b.mo6265d() + this.f5982q0;
                                        byte[] bArr = new byte[(int) j3];
                                        c1200b.readFully(bArr);
                                        C1201c c1201c = new C1201c(i3, i4, mo6265d2, bArr);
                                        this.f5972g0[i].put(c1202d3.f6003b, c1201c);
                                        if ("DNGVersion".equals(c1202d3.f6003b)) {
                                            this.f5970e0 = 3;
                                        }
                                        if ((("Make".equals(c1202d3.f6003b) || "Model".equals(c1202d3.f6003b)) && c1201c.mo6286j(this.f5974i0).contains("PENTAX")) || ("Compression".equals(c1202d3.f6003b) && c1201c.mo6285i(this.f5974i0) == 65535)) {
                                            this.f5970e0 = 8;
                                        }
                                        if (c1200b.mo6265d() == mo6265d) {
                                            s3 = (short) (s + 1);
                                            i5 = i;
                                            str4 = str2;
                                            readShort = s2;
                                            c = 0;
                                        }
                                    }
                                    c1200b.mo6261B(mo6265d);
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
        if (c1200b.mo6265d() + 4 > c1200b.f5996e) {
            return;
        }
        int readInt3 = c1200b.readInt();
        boolean z3 = f5940a;
        if (z3) {
            Log.d(str5, String.format("nextIfdOffset: %d", Integer.valueOf(readInt3)));
        }
        long j6 = readInt3;
        if (j6 <= 0 || readInt3 >= c1200b.f5996e) {
            if (!z3) {
                return;
            }
            sb = new StringBuilder();
            str = "Stop reading file since a wrong offset may cause an infinite loop: ";
        } else if (!this.f5973h0.contains(Integer.valueOf(readInt3))) {
            c1200b.mo6261B(j6);
            if (this.f5972g0[4].isEmpty()) {
                m6647K(c1200b, 4);
                return;
            } else if (!this.f5972g0[5].isEmpty()) {
                return;
            } else {
                m6647K(c1200b, 5);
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
    private void m6648L(C1200b c1200b, int i) {
        C1201c c1201c;
        C1201c c1201c2 = this.f5972g0[i].get("ImageLength");
        C1201c c1201c3 = this.f5972g0[i].get("ImageWidth");
        if ((c1201c2 == null || c1201c3 == null) && (c1201c = this.f5972g0[i].get("JPEGInterchangeFormat")) != null) {
            m6660i(c1200b, c1201c.mo6285i(this.f5974i0), i);
        }
    }

    /* renamed from: M */
    private void m6649M(C1200b c1200b) {
        HashMap<String, C1201c> hashMap = this.f5972g0[4];
        C1201c c1201c = hashMap.get("Compression");
        if (c1201c != null) {
            int mo6285i = c1201c.mo6285i(this.f5974i0);
            this.f5981p0 = mo6285i;
            if (mo6285i != 1) {
                if (mo6285i != 6) {
                    if (mo6285i != 7) {
                        return;
                    }
                }
            }
            if (!m6639C(hashMap)) {
                return;
            }
            m6670s(c1200b, hashMap);
            return;
        }
        this.f5981p0 = 6;
        m6669r(c1200b, hashMap);
    }

    /* renamed from: N */
    private static boolean m6650N(byte[] bArr, byte[] bArr2) {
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
    private void m6651O(int i, int i2) {
        String str;
        if (this.f5972g0[i].isEmpty() || this.f5972g0[i2].isEmpty()) {
            if (!f5940a) {
                return;
            }
            Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
            return;
        }
        C1201c c1201c = this.f5972g0[i].get("ImageLength");
        C1201c c1201c2 = this.f5972g0[i].get("ImageWidth");
        C1201c c1201c3 = this.f5972g0[i2].get("ImageLength");
        C1201c c1201c4 = this.f5972g0[i2].get("ImageWidth");
        if (c1201c == null || c1201c2 == null) {
            if (!f5940a) {
                return;
            }
            str = "First image does not contain valid size information";
        } else if (c1201c3 != null && c1201c4 != null) {
            int mo6285i = c1201c.mo6285i(this.f5974i0);
            int mo6285i2 = c1201c2.mo6285i(this.f5974i0);
            int mo6285i3 = c1201c3.mo6285i(this.f5974i0);
            int mo6285i4 = c1201c4.mo6285i(this.f5974i0);
            if (mo6285i >= mo6285i3 || mo6285i2 >= mo6285i4) {
                return;
            }
            HashMap<String, C1201c>[] hashMapArr = this.f5972g0;
            HashMap<String, C1201c> hashMap = hashMapArr[i];
            hashMapArr[i] = hashMapArr[i2];
            hashMapArr[i2] = hashMap;
            return;
        } else if (!f5940a) {
            return;
        } else {
            str = "Second image does not contain valid size information";
        }
        Log.d("ExifInterface", str);
    }

    /* renamed from: P */
    private void m6652P(C1200b c1200b, int i) {
        StringBuilder sb;
        String arrays;
        C1201c m6690f;
        C1201c m6690f2;
        C1201c c1201c = this.f5972g0[i].get("DefaultCropSize");
        C1201c c1201c2 = this.f5972g0[i].get("SensorTopBorder");
        C1201c c1201c3 = this.f5972g0[i].get("SensorLeftBorder");
        C1201c c1201c4 = this.f5972g0[i].get("SensorBottomBorder");
        C1201c c1201c5 = this.f5972g0[i].get("SensorRightBorder");
        if (c1201c == null) {
            if (c1201c2 == null || c1201c3 == null || c1201c4 == null || c1201c5 == null) {
                m6648L(c1200b, i);
                return;
            }
            int mo6285i = c1201c2.mo6285i(this.f5974i0);
            int mo6285i2 = c1201c4.mo6285i(this.f5974i0);
            int mo6285i3 = c1201c5.mo6285i(this.f5974i0);
            int mo6285i4 = c1201c3.mo6285i(this.f5974i0);
            if (mo6285i2 <= mo6285i || mo6285i3 <= mo6285i4) {
                return;
            }
            C1201c m6690f3 = C1201c.m6690f(mo6285i2 - mo6285i, this.f5974i0);
            C1201c m6690f4 = C1201c.m6690f(mo6285i3 - mo6285i4, this.f5974i0);
            this.f5972g0[i].put("ImageLength", m6690f3);
            this.f5972g0[i].put("ImageWidth", m6690f4);
        } else if (c1201c.f5998a == 5) {
            C1203e[] c1203eArr = (C1203e[]) c1201c.mo6287k(this.f5974i0);
            if (c1203eArr != null && c1203eArr.length == 2) {
                m6690f = C1201c.m6688d(c1203eArr[0], this.f5974i0);
                m6690f2 = C1201c.m6688d(c1203eArr[1], this.f5974i0);
                this.f5972g0[i].put("ImageWidth", m6690f);
                this.f5972g0[i].put("ImageLength", m6690f2);
                return;
            }
            sb = new StringBuilder();
            sb.append("Invalid crop size values. cropSize=");
            arrays = Arrays.toString(c1203eArr);
            sb.append(arrays);
            Log.w("ExifInterface", sb.toString());
        } else {
            int[] iArr = (int[]) c1201c.mo6287k(this.f5974i0);
            if (iArr != null && iArr.length == 2) {
                m6690f = C1201c.m6690f(iArr[0], this.f5974i0);
                m6690f2 = C1201c.m6690f(iArr[1], this.f5974i0);
                this.f5972g0[i].put("ImageWidth", m6690f);
                this.f5972g0[i].put("ImageLength", m6690f2);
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
    private void m6653Q() {
        m6651O(0, 5);
        m6651O(0, 4);
        m6651O(5, 4);
        C1201c c1201c = this.f5972g0[1].get("PixelXDimension");
        C1201c c1201c2 = this.f5972g0[1].get("PixelYDimension");
        if (c1201c != null && c1201c2 != null) {
            this.f5972g0[0].put("ImageWidth", c1201c);
            this.f5972g0[0].put("ImageLength", c1201c2);
        }
        if (this.f5972g0[4].isEmpty() && m6640D(this.f5972g0[5])) {
            HashMap<String, C1201c>[] hashMapArr = this.f5972g0;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap<>();
        }
        if (!m6640D(this.f5972g0[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
    }

    /* renamed from: a */
    private void m6654a() {
        String mo6256e = mo6256e("DateTimeOriginal");
        if (mo6256e != null && mo6256e("DateTime") == null) {
            this.f5972g0[0].put("DateTime", C1201c.m6685a(mo6256e));
        }
        if (mo6256e("ImageWidth") == null) {
            this.f5972g0[0].put("ImageWidth", C1201c.m6686b(0L, this.f5974i0));
        }
        if (mo6256e("ImageLength") == null) {
            this.f5972g0[0].put("ImageLength", C1201c.m6686b(0L, this.f5974i0));
        }
        if (mo6256e("Orientation") == null) {
            this.f5972g0[0].put("Orientation", C1201c.m6686b(0L, this.f5974i0));
        }
        if (mo6256e("LightSource") == null) {
            this.f5972g0[1].put("LightSource", C1201c.m6686b(0L, this.f5974i0));
        }
    }

    /* renamed from: b */
    private static String m6655b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            sb.append(String.format("%02x", Byte.valueOf(bArr[i])));
        }
        return sb.toString();
    }

    /* renamed from: c */
    private static void m6656c(Closeable closeable) {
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
    private static long[] m6657d(Object obj) {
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
    private C1201c m6658g(String str) {
        Objects.requireNonNull(str, "tag shouldn't be null");
        if ("ISOSpeedRatings".equals(str)) {
            if (f5940a) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < f5928O.length; i++) {
            C1201c c1201c = this.f5972g0[i].get(str);
            if (c1201c != null) {
                return c1201c;
            }
        }
        return null;
    }

    /* renamed from: h */
    private void m6659h(C1200b c1200b) {
        String str;
        String str2;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                mediaMetadataRetriever.setDataSource(new C1199a(c1200b));
            } else {
                FileDescriptor fileDescriptor = this.f5968c0;
                if (fileDescriptor != null) {
                    mediaMetadataRetriever.setDataSource(fileDescriptor);
                } else {
                    String str3 = this.f5967b0;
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
                this.f5972g0[0].put("ImageWidth", C1201c.m6690f(Integer.parseInt(str4), this.f5974i0));
            }
            if (str != null) {
                this.f5972g0[0].put("ImageLength", C1201c.m6690f(Integer.parseInt(str), this.f5974i0));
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
                this.f5972g0[0].put("Orientation", C1201c.m6690f(i, this.f5974i0));
            }
            if (extractMetadata != null && extractMetadata2 != null) {
                int parseInt2 = Integer.parseInt(extractMetadata);
                int parseInt3 = Integer.parseInt(extractMetadata2);
                if (parseInt3 <= 6) {
                    throw new IOException("Invalid exif length");
                }
                c1200b.mo6261B(parseInt2);
                byte[] bArr = new byte[6];
                if (c1200b.read(bArr) != 6) {
                    throw new IOException("Can't read identifier");
                }
                int i2 = parseInt2 + 6;
                int i3 = parseInt3 - 6;
                if (!Arrays.equals(bArr, f5937X)) {
                    throw new IOException("Invalid identifier");
                }
                byte[] bArr2 = new byte[i3];
                if (c1200b.read(bArr2) != i3) {
                    throw new IOException("Can't read exif");
                }
                this.f5982q0 = i2;
                m6646J(bArr2, 0);
            }
            if (f5940a) {
                Log.d("ExifInterface", "Heif meta: " + str4 + "x" + str + ", rotation " + str2);
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0199, code lost:
        r20.mo6262C(r19.f5974i0);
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
    private void m6660i(C1200b c1200b, int i, int i2) {
        byte readByte;
        byte readByte2;
        int i3;
        if (f5940a) {
            Log.d("ExifInterface", "getJpegAttributes starting with: " + c1200b);
        }
        c1200b.mo6262C(ByteOrder.BIG_ENDIAN);
        c1200b.mo6261B(i);
        byte b = -1;
        if (c1200b.readByte() != -1) {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
        }
        int i4 = 1;
        int i5 = i + 1;
        if (c1200b.readByte() != -40) {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
        }
        int i6 = i5 + 1;
        while (true) {
            if (c1200b.readByte() != b) {
                throw new IOException("Invalid marker:" + Integer.toHexString(readByte2 & 255));
            }
            int i7 = i6 + i4;
            byte readByte3 = c1200b.readByte();
            boolean z = f5940a;
            if (z) {
                Log.d("ExifInterface", "Found JPEG segment indicator: " + Integer.toHexString(readByte3 & 255));
            }
            int i8 = i7 + i4;
            if (readByte3 != -39 && readByte3 != -38) {
                int readUnsignedShort = c1200b.readUnsignedShort() - 2;
                int i9 = i8 + 2;
                if (z) {
                    Log.d("ExifInterface", "JPEG segment: " + Integer.toHexString(readByte3 & 255) + " (length: " + (readUnsignedShort + 2) + ")");
                }
                if (readUnsignedShort < 0) {
                    throw new IOException("Invalid length");
                }
                if (readByte3 == -31) {
                    byte[] bArr = new byte[readUnsignedShort];
                    c1200b.readFully(bArr);
                    i3 = i9 + readUnsignedShort;
                    byte[] bArr2 = f5937X;
                    if (m6650N(bArr, bArr2)) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr, bArr2.length, readUnsignedShort);
                        this.f5982q0 = i9 + bArr2.length;
                        m6646J(copyOfRange, i2);
                    } else {
                        byte[] bArr3 = f5938Y;
                        if (m6650N(bArr, bArr3)) {
                            int length = i9 + bArr3.length;
                            byte[] copyOfRange2 = Arrays.copyOfRange(bArr, bArr3.length, readUnsignedShort);
                            if (mo6256e("Xmp") == null) {
                                this.f5972g0[0].put("Xmp", new C1201c(1, copyOfRange2.length, length, copyOfRange2));
                                this.f5988w0 = true;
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
                                            if (c1200b.skipBytes(i4) != i4) {
                                                throw new IOException("Invalid SOFx");
                                            }
                                            this.f5972g0[i2].put("ImageLength", C1201c.m6686b(c1200b.readUnsignedShort(), this.f5974i0));
                                            this.f5972g0[i2].put("ImageWidth", C1201c.m6686b(c1200b.readUnsignedShort(), this.f5974i0));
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
                    if (c1200b.skipBytes(readUnsignedShort) != readUnsignedShort) {
                        throw new IOException("Invalid JPEG segment");
                    }
                    i6 = i3 + readUnsignedShort;
                    b = -1;
                    i4 = 1;
                } else {
                    byte[] bArr4 = new byte[readUnsignedShort];
                    if (c1200b.read(bArr4) != readUnsignedShort) {
                        throw new IOException("Invalid exif");
                    }
                    if (mo6256e("UserComment") == null) {
                        this.f5972g0[i4].put("UserComment", C1201c.m6685a(new String(bArr4, f5936W)));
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
    private int m6661j(BufferedInputStream bufferedInputStream) {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (m6674w(bArr)) {
            return 4;
        }
        if (m6677z(bArr)) {
            return 9;
        }
        if (m6673v(bArr)) {
            return 12;
        }
        if (m6675x(bArr)) {
            return 7;
        }
        if (m6637A(bArr)) {
            return 10;
        }
        if (m6676y(bArr)) {
            return 13;
        }
        return m6641E(bArr) ? 14 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m6662k(C1200b c1200b) {
        long j;
        C1201c c1201c;
        C1201c c1201c2;
        C1201c c1201c3;
        m6665n(c1200b);
        C1201c c1201c4 = this.f5972g0[1].get("MakerNote");
        if (c1201c4 != null) {
            C1200b c1200b2 = new C1200b(c1201c4.f6001d);
            c1200b2.mo6262C(this.f5974i0);
            byte[] bArr = f5951k;
            byte[] bArr2 = new byte[bArr.length];
            c1200b2.readFully(bArr2);
            c1200b2.mo6261B(0L);
            byte[] bArr3 = f5952l;
            byte[] bArr4 = new byte[bArr3.length];
            c1200b2.readFully(bArr4);
            if (!Arrays.equals(bArr2, bArr)) {
                if (Arrays.equals(bArr4, bArr3)) {
                    j = 12;
                }
                m6647K(c1200b2, 6);
                c1201c = this.f5972g0[7].get("PreviewImageStart");
                c1201c2 = this.f5972g0[7].get("PreviewImageLength");
                if (c1201c != null && c1201c2 != null) {
                    this.f5972g0[5].put("JPEGInterchangeFormat", c1201c);
                    this.f5972g0[5].put("JPEGInterchangeFormatLength", c1201c2);
                }
                c1201c3 = this.f5972g0[8].get("AspectFrame");
                if (c1201c3 != null) {
                    return;
                }
                int[] iArr = (int[]) c1201c3.mo6287k(this.f5974i0);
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
                    C1201c m6690f = C1201c.m6690f(i, this.f5974i0);
                    C1201c m6690f2 = C1201c.m6690f(i2, this.f5974i0);
                    this.f5972g0[0].put("ImageWidth", m6690f);
                    this.f5972g0[0].put("ImageLength", m6690f2);
                    return;
                }
            }
            j = 8;
            c1200b2.mo6261B(j);
            m6647K(c1200b2, 6);
            c1201c = this.f5972g0[7].get("PreviewImageStart");
            c1201c2 = this.f5972g0[7].get("PreviewImageLength");
            if (c1201c != null) {
                this.f5972g0[5].put("JPEGInterchangeFormat", c1201c);
                this.f5972g0[5].put("JPEGInterchangeFormatLength", c1201c2);
            }
            c1201c3 = this.f5972g0[8].get("AspectFrame");
            if (c1201c3 != null) {
            }
        }
    }

    /* renamed from: l */
    private void m6663l(C1200b c1200b) {
        if (f5940a) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + c1200b);
        }
        c1200b.mo6262C(ByteOrder.BIG_ENDIAN);
        byte[] bArr = f5953m;
        c1200b.skipBytes(bArr.length);
        int length = bArr.length + 0;
        while (true) {
            try {
                int readInt = c1200b.readInt();
                int i = length + 4;
                byte[] bArr2 = new byte[4];
                if (c1200b.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i2 = i + 4;
                if (i2 == 16 && !Arrays.equals(bArr2, f5955o)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f5956p)) {
                    return;
                }
                if (Arrays.equals(bArr2, f5954n)) {
                    byte[] bArr3 = new byte[readInt];
                    if (c1200b.read(bArr3) != readInt) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + m6655b(bArr2));
                    }
                    int readInt2 = c1200b.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == readInt2) {
                        this.f5982q0 = i2;
                        m6646J(bArr3, 0);
                        m6653Q();
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                }
                int i3 = readInt + 4;
                c1200b.skipBytes(i3);
                length = i2 + i3;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    /* renamed from: m */
    private void m6664m(C1200b c1200b) {
        c1200b.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        c1200b.read(bArr);
        c1200b.skipBytes(4);
        c1200b.read(bArr2);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        m6660i(c1200b, i, 5);
        c1200b.mo6261B(i2);
        c1200b.mo6262C(ByteOrder.BIG_ENDIAN);
        int readInt = c1200b.readInt();
        if (f5940a) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i3 = 0; i3 < readInt; i3++) {
            int readUnsignedShort = c1200b.readUnsignedShort();
            int readUnsignedShort2 = c1200b.readUnsignedShort();
            if (readUnsignedShort == f5923J.f6002a) {
                short readShort = c1200b.readShort();
                short readShort2 = c1200b.readShort();
                C1201c m6690f = C1201c.m6690f(readShort, this.f5974i0);
                C1201c m6690f2 = C1201c.m6690f(readShort2, this.f5974i0);
                this.f5972g0[0].put("ImageLength", m6690f);
                this.f5972g0[0].put("ImageWidth", m6690f2);
                if (!f5940a) {
                    return;
                }
                Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                return;
            }
            c1200b.skipBytes(readUnsignedShort2);
        }
    }

    /* renamed from: n */
    private void m6665n(C1200b c1200b) {
        C1201c c1201c;
        m6643G(c1200b, c1200b.available());
        m6647K(c1200b, 0);
        m6652P(c1200b, 0);
        m6652P(c1200b, 5);
        m6652P(c1200b, 4);
        m6653Q();
        if (this.f5970e0 != 8 || (c1201c = this.f5972g0[1].get("MakerNote")) == null) {
            return;
        }
        C1200b c1200b2 = new C1200b(c1201c.f6001d);
        c1200b2.mo6262C(this.f5974i0);
        c1200b2.mo6261B(6L);
        m6647K(c1200b2, 9);
        C1201c c1201c2 = this.f5972g0[9].get("ColorSpace");
        if (c1201c2 == null) {
            return;
        }
        this.f5972g0[1].put("ColorSpace", c1201c2);
    }

    /* renamed from: o */
    private void m6666o(C1200b c1200b) {
        m6665n(c1200b);
        if (this.f5972g0[0].get("JpgFromRaw") != null) {
            m6660i(c1200b, this.f5986u0, 5);
        }
        C1201c c1201c = this.f5972g0[0].get("ISO");
        C1201c c1201c2 = this.f5972g0[1].get("PhotographicSensitivity");
        if (c1201c == null || c1201c2 != null) {
            return;
        }
        this.f5972g0[1].put("PhotographicSensitivity", c1201c);
    }

    /* renamed from: p */
    private void m6667p(C1200b c1200b) {
        byte[] bArr = f5937X;
        c1200b.skipBytes(bArr.length);
        byte[] bArr2 = new byte[c1200b.available()];
        c1200b.readFully(bArr2);
        this.f5982q0 = bArr.length;
        m6646J(bArr2, 0);
    }

    /* renamed from: q */
    private void m6668q(C1200b c1200b) {
        if (f5940a) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + c1200b);
        }
        c1200b.mo6262C(ByteOrder.LITTLE_ENDIAN);
        c1200b.skipBytes(f5957q.length);
        int readInt = c1200b.readInt() + 8;
        int skipBytes = c1200b.skipBytes(f5958r.length) + 8;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                if (c1200b.read(bArr) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int readInt2 = c1200b.readInt();
                int i = skipBytes + 4 + 4;
                if (Arrays.equals(f5959s, bArr)) {
                    byte[] bArr2 = new byte[readInt2];
                    if (c1200b.read(bArr2) == readInt2) {
                        this.f5982q0 = i;
                        m6646J(bArr2, 0);
                        this.f5982q0 = i;
                        return;
                    }
                    throw new IOException("Failed to read given length for given PNG chunk type: " + m6655b(bArr));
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
                int skipBytes2 = c1200b.skipBytes(readInt2);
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
    private void m6669r(C1200b c1200b, HashMap hashMap) {
        C1201c c1201c = (C1201c) hashMap.get("JPEGInterchangeFormat");
        C1201c c1201c2 = (C1201c) hashMap.get("JPEGInterchangeFormatLength");
        if (c1201c == null || c1201c2 == null) {
            return;
        }
        int mo6285i = c1201c.mo6285i(this.f5974i0);
        int mo6285i2 = c1201c2.mo6285i(this.f5974i0);
        if (this.f5970e0 == 7) {
            mo6285i += this.f5983r0;
        }
        int min = Math.min(mo6285i2, c1200b.mo6264b() - mo6285i);
        if (mo6285i > 0 && min > 0) {
            this.f5975j0 = true;
            int i = this.f5982q0 + mo6285i;
            this.f5978m0 = i;
            this.f5979n0 = min;
            if (this.f5967b0 == null && this.f5969d0 == null && this.f5968c0 == null) {
                byte[] bArr = new byte[min];
                c1200b.mo6261B(i);
                c1200b.readFully(bArr);
                this.f5980o0 = bArr;
            }
        }
        if (!f5940a) {
            return;
        }
        Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + mo6285i + ", length: " + min);
    }

    /* renamed from: s */
    private void m6670s(C1200b c1200b, HashMap hashMap) {
        String str;
        C1201c c1201c = (C1201c) hashMap.get("StripOffsets");
        C1201c c1201c2 = (C1201c) hashMap.get("StripByteCounts");
        if (c1201c == null || c1201c2 == null) {
            return;
        }
        long[] m6657d = m6657d(c1201c.mo6287k(this.f5974i0));
        long[] m6657d2 = m6657d(c1201c2.mo6287k(this.f5974i0));
        if (m6657d == null || m6657d.length == 0) {
            str = "stripOffsets should not be null or have zero length.";
        } else if (m6657d2 == null || m6657d2.length == 0) {
            str = "stripByteCounts should not be null or have zero length.";
        } else if (m6657d.length == m6657d2.length) {
            long j = 0;
            for (long j2 : m6657d2) {
                j += j2;
            }
            int i = (int) j;
            byte[] bArr = new byte[i];
            this.f5977l0 = true;
            this.f5976k0 = true;
            this.f5975j0 = true;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < m6657d.length; i4++) {
                int i5 = (int) m6657d[i4];
                int i6 = (int) m6657d2[i4];
                if (i4 < m6657d.length - 1 && i5 + i6 != m6657d[i4 + 1]) {
                    this.f5977l0 = false;
                }
                int i7 = i5 - i2;
                if (i7 < 0) {
                    Log.d("ExifInterface", "Invalid strip offset value");
                }
                c1200b.mo6261B(i7);
                int i8 = i2 + i7;
                byte[] bArr2 = new byte[i6];
                c1200b.read(bArr2);
                i2 = i8 + i6;
                System.arraycopy(bArr2, 0, bArr, i3, i6);
                i3 += i6;
            }
            this.f5980o0 = bArr;
            if (!this.f5977l0) {
                return;
            }
            this.f5978m0 = ((int) m6657d[0]) + this.f5982q0;
            this.f5979n0 = i;
            return;
        } else {
            str = "stripOffsets and stripByteCounts should have same length.";
        }
        Log.w("ExifInterface", str);
    }

    /* renamed from: t */
    private void m6671t(String str) {
        Objects.requireNonNull(str, "filename cannot be null");
        FileInputStream fileInputStream = null;
        this.f5969d0 = null;
        this.f5967b0 = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (m6638B(fileInputStream2.getFD())) {
                    this.f5968c0 = fileInputStream2.getFD();
                } else {
                    this.f5968c0 = null;
                }
                m6642F(fileInputStream2);
                m6656c(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                m6656c(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: u */
    private static boolean m6672u(BufferedInputStream bufferedInputStream) {
        byte[] bArr = f5937X;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i = 0;
        while (true) {
            byte[] bArr3 = f5937X;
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
    private boolean m6673v(byte[] bArr) {
        C1200b c1200b;
        long readInt;
        byte[] bArr2;
        C1200b c1200b2 = null;
        try {
            try {
                c1200b = new C1200b(bArr);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            readInt = c1200b.readInt();
            bArr2 = new byte[4];
            c1200b.read(bArr2);
        } catch (Exception e2) {
            e = e2;
            c1200b2 = c1200b;
            if (f5940a) {
                Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
            }
            if (c1200b2 != null) {
                c1200b2.close();
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            c1200b2 = c1200b;
            if (c1200b2 != null) {
                c1200b2.close();
            }
            throw th;
        }
        if (!Arrays.equals(bArr2, f5948h)) {
            c1200b.close();
            return false;
        }
        long j = 16;
        if (readInt == 1) {
            readInt = c1200b.readLong();
            if (readInt < 16) {
                c1200b.close();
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
            c1200b.close();
            return false;
        }
        byte[] bArr3 = new byte[4];
        boolean z = false;
        boolean z2 = false;
        for (long j3 = 0; j3 < j2 / 4; j3++) {
            if (c1200b.read(bArr3) != 4) {
                c1200b.close();
                return false;
            }
            if (j3 != 1) {
                if (Arrays.equals(bArr3, f5949i)) {
                    z = true;
                } else if (Arrays.equals(bArr3, f5950j)) {
                    z2 = true;
                }
                if (z && z2) {
                    c1200b.close();
                    return true;
                }
            }
        }
        c1200b.close();
        return false;
    }

    /* renamed from: w */
    private static boolean m6674w(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = f5947g;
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
    private boolean m6675x(byte[] bArr) {
        boolean z = false;
        C1200b c1200b = null;
        try {
            C1200b c1200b2 = new C1200b(bArr);
            try {
                ByteOrder m6645I = m6645I(c1200b2);
                this.f5974i0 = m6645I;
                c1200b2.mo6262C(m6645I);
                short readShort = c1200b2.readShort();
                if (readShort == 20306 || readShort == 21330) {
                    z = true;
                }
                c1200b2.close();
                return z;
            } catch (Exception unused) {
                c1200b = c1200b2;
                if (c1200b != null) {
                    c1200b.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                c1200b = c1200b2;
                if (c1200b != null) {
                    c1200b.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: y */
    private boolean m6676y(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = f5953m;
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
    private boolean m6677z(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i = 0; i < bytes.length; i++) {
            if (bArr[i] != bytes[i]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public String mo6256e(String str) {
        String str2;
        Objects.requireNonNull(str, "tag shouldn't be null");
        C1201c m6658g = m6658g(str);
        if (m6658g != null) {
            if (!f5934U.contains(str)) {
                return m6658g.mo6286j(this.f5974i0);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = m6658g.f5998a;
                if (i == 5 || i == 10) {
                    C1203e[] c1203eArr = (C1203e[]) m6658g.mo6287k(this.f5974i0);
                    if (c1203eArr != null && c1203eArr.length == 3) {
                        return String.format("%02d:%02d:%02d", Integer.valueOf((int) (((float) c1203eArr[0].f6006a) / ((float) c1203eArr[0].f6007b))), Integer.valueOf((int) (((float) c1203eArr[1].f6006a) / ((float) c1203eArr[1].f6007b))), Integer.valueOf((int) (((float) c1203eArr[2].f6006a) / ((float) c1203eArr[2].f6007b))));
                    }
                    str2 = "Invalid GPS Timestamp array. array=" + Arrays.toString(c1203eArr);
                } else {
                    str2 = "GPS Timestamp format is not rational. format=" + m6658g.f5998a;
                }
                Log.w("ExifInterface", str2);
                return null;
            }
            try {
                return Double.toString(m6658g.mo6284h(this.f5974i0));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* renamed from: f */
    public int mo6257f(String str, int i) {
        Objects.requireNonNull(str, "tag shouldn't be null");
        C1201c m6658g = m6658g(str);
        if (m6658g == null) {
            return i;
        }
        try {
            return m6658g.mo6285i(this.f5974i0);
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
