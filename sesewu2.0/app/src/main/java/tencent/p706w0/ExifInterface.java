package tencent.p706w0;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.umeng.commonsdk.proguard.TType;
import com.umeng.commonsdk.stateless.UMSLNetWorkSender;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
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
import tencent.p583s1.outline;

/* renamed from: tencent.w0.a */
/* loaded from: classes.dex */
public class ExifInterface {

    /* renamed from: I */
    public static SimpleDateFormat f23100I;

    /* renamed from: M */
    public static final C6037d[] f23104M;

    /* renamed from: N */
    public static final C6037d[] f23105N;

    /* renamed from: O */
    public static final C6037d[] f23106O;

    /* renamed from: P */
    public static final C6037d[] f23107P;

    /* renamed from: Q */
    public static final C6037d[] f23108Q;

    /* renamed from: S */
    public static final C6037d[] f23110S;

    /* renamed from: T */
    public static final C6037d[] f23111T;

    /* renamed from: U */
    public static final C6037d[] f23112U;

    /* renamed from: V */
    public static final C6037d[] f23113V;

    /* renamed from: W */
    public static final C6037d[][] f23114W;

    /* renamed from: Y */
    public static final HashMap<Integer, C6037d>[] f23116Y;

    /* renamed from: Z */
    public static final HashMap<String, C6037d>[] f23117Z;

    /* renamed from: c0 */
    public static final Charset f23120c0;

    /* renamed from: d0 */
    public static final byte[] f23121d0;

    /* renamed from: e0 */
    public static final byte[] f23122e0;

    /* renamed from: a */
    public FileDescriptor f23133a;

    /* renamed from: b */
    public AssetManager.AssetInputStream f23134b;

    /* renamed from: c */
    public int f23135c;

    /* renamed from: d */
    public boolean f23136d;

    /* renamed from: e */
    public final HashMap<String, C6036c>[] f23137e;

    /* renamed from: f */
    public Set<Integer> f23138f;

    /* renamed from: g */
    public ByteOrder f23139g = ByteOrder.BIG_ENDIAN;

    /* renamed from: h */
    public boolean f23140h;

    /* renamed from: i */
    public int f23141i;

    /* renamed from: j */
    public int f23142j;

    /* renamed from: k */
    public int f23143k;

    /* renamed from: l */
    public int f23144l;

    /* renamed from: m */
    public int f23145m;

    /* renamed from: n */
    public int f23146n;

    /* renamed from: o */
    public int f23147o;

    /* renamed from: p */
    public int f23148p;

    /* renamed from: q */
    public static final boolean f23123q = Log.isLoggable("ExifInterface", 3);

    /* renamed from: r */
    public static final List<Integer> f23124r = Arrays.asList(1, 6, 3, 8);

    /* renamed from: s */
    public static final List<Integer> f23125s = Arrays.asList(2, 7, 4, 5);

    /* renamed from: t */
    public static final int[] f23126t = {8, 8, 8};

    /* renamed from: u */
    public static final int[] f23127u = {8};

    /* renamed from: v */
    public static final byte[] f23128v = {-1, -40, -1};

    /* renamed from: w */
    public static final byte[] f23129w = {102, 116, 121, 112};

    /* renamed from: x */
    public static final byte[] f23130x = {109, 105, 102, 49};

    /* renamed from: y */
    public static final byte[] f23131y = {104, 101, 105, 99};

    /* renamed from: z */
    public static final byte[] f23132z = {79, 76, 89, 77, 80, 0};

    /* renamed from: A */
    public static final byte[] f23092A = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: B */
    public static final byte[] f23093B = {-119, 80, 78, 71, TType.f4283k, 10, 26, 10};

    /* renamed from: C */
    public static final byte[] f23094C = {101, 88, 73, 102};

    /* renamed from: D */
    public static final byte[] f23095D = {73, 72, 68, 82};

    /* renamed from: E */
    public static final byte[] f23096E = {73, 69, 78, 68};

    /* renamed from: F */
    public static final byte[] f23097F = {82, 73, 70, 70};

    /* renamed from: G */
    public static final byte[] f23098G = {87, 69, 66, 80};

    /* renamed from: H */
    public static final byte[] f23099H = {69, 88, 73, 70};

    /* renamed from: J */
    public static final String[] f23101J = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: K */
    public static final int[] f23102K = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: L */
    public static final byte[] f23103L = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: R */
    public static final C6037d f23109R = new C6037d("StripOffsets", UMSLNetWorkSender.f4552a, 3);

    /* renamed from: X */
    public static final C6037d[] f23115X = {new C6037d("SubIFDPointer", 330, 4), new C6037d("ExifIFDPointer", 34665, 4), new C6037d("GPSInfoIFDPointer", 34853, 4), new C6037d("InteroperabilityIFDPointer", 40965, 4), new C6037d("CameraSettingsIFDPointer", 8224, 1), new C6037d("ImageProcessingIFDPointer", 8256, 1)};

    /* renamed from: a0 */
    public static final HashSet<String> f23118a0 = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));

    /* renamed from: b0 */
    public static final HashMap<Integer, Integer> f23119b0 = new HashMap<>();

    /* compiled from: ExifInterface.java */
    /* renamed from: tencent.w0.a$a */
    /* loaded from: classes.dex */
    public class C6034a extends MediaDataSource {

        /* renamed from: a */
        public long f23149a;

        /* renamed from: b */
        public final /* synthetic */ C6035b f23150b;

        public C6034a(ExifInterface aVar, C6035b bVar) {
            this.f23150b = bVar;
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
                long j2 = this.f23149a;
                if (j2 != j) {
                    if (j2 >= 0 && j >= j2 + this.f23150b.available()) {
                        return -1;
                    }
                    this.f23150b.m1951q(j);
                    this.f23149a = j;
                }
                if (i2 > this.f23150b.available()) {
                    i2 = this.f23150b.available();
                }
                C6035b bVar = this.f23150b;
                int read = bVar.f23153a.read(bArr, i, i2);
                bVar.f23156d += read;
                if (read >= 0) {
                    this.f23149a += read;
                    return read;
                }
            } catch (IOException unused) {
            }
            this.f23149a = -1L;
            return -1;
        }
    }

    /* compiled from: ExifInterface.java */
    /* renamed from: tencent.w0.a$e */
    /* loaded from: classes.dex */
    public static class C6038e {

        /* renamed from: a */
        public final long f23164a;

        /* renamed from: b */
        public final long f23165b;

        public C6038e(long j, long j2) {
            if (j2 == 0) {
                this.f23164a = 0L;
                this.f23165b = 1L;
                return;
            }
            this.f23164a = j;
            this.f23165b = j2;
        }

        public String toString() {
            return this.f23164a + "/" + this.f23165b;
        }
    }

    static {
        C6037d[] dVarArr;
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        "XMP ".getBytes(Charset.defaultCharset());
        C6037d[] dVarArr2 = {new C6037d("NewSubfileType", 254, 4), new C6037d("SubfileType", NeuQuant.maxnetpos, 4), new C6037d("ImageWidth", 256, 3, 4), new C6037d("ImageLength", 257, 3, 4), new C6037d("BitsPerSample", 258, 3), new C6037d("Compression", 259, 3), new C6037d("PhotometricInterpretation", 262, 3), new C6037d("ImageDescription", 270, 2), new C6037d("Make", 271, 2), new C6037d("Model", 272, 2), new C6037d("StripOffsets", UMSLNetWorkSender.f4552a, 3, 4), new C6037d("Orientation", 274, 3), new C6037d("SamplesPerPixel", 277, 3), new C6037d("RowsPerStrip", 278, 3, 4), new C6037d("StripByteCounts", 279, 3, 4), new C6037d("XResolution", 282, 5), new C6037d("YResolution", 283, 5), new C6037d("PlanarConfiguration", 284, 3), new C6037d("ResolutionUnit", 296, 3), new C6037d("TransferFunction", 301, 3), new C6037d("Software", 305, 2), new C6037d("DateTime", 306, 2), new C6037d("Artist", 315, 2), new C6037d("WhitePoint", 318, 5), new C6037d("PrimaryChromaticities", 319, 5), new C6037d("SubIFDPointer", 330, 4), new C6037d("JPEGInterchangeFormat", 513, 4), new C6037d("JPEGInterchangeFormatLength", 514, 4), new C6037d("YCbCrCoefficients", 529, 5), new C6037d("YCbCrSubSampling", 530, 3), new C6037d("YCbCrPositioning", 531, 3), new C6037d("ReferenceBlackWhite", 532, 5), new C6037d("Copyright", 33432, 2), new C6037d("ExifIFDPointer", 34665, 4), new C6037d("GPSInfoIFDPointer", 34853, 4), new C6037d("SensorTopBorder", 4, 4), new C6037d("SensorLeftBorder", 5, 4), new C6037d("SensorBottomBorder", 6, 4), new C6037d("SensorRightBorder", 7, 4), new C6037d("ISO", 23, 3), new C6037d("JpgFromRaw", 46, 7), new C6037d("Xmp", 700, 1)};
        f23104M = dVarArr2;
        C6037d[] dVarArr3 = {new C6037d("ExposureTime", 33434, 5), new C6037d("FNumber", 33437, 5), new C6037d("ExposureProgram", 34850, 3), new C6037d("SpectralSensitivity", 34852, 2), new C6037d("PhotographicSensitivity", 34855, 3), new C6037d("OECF", 34856, 7), new C6037d("SensitivityType", 34864, 3), new C6037d("StandardOutputSensitivity", 34865, 4), new C6037d("RecommendedExposureIndex", 34866, 4), new C6037d("ISOSpeed", 34867, 4), new C6037d("ISOSpeedLatitudeyyy", 34868, 4), new C6037d("ISOSpeedLatitudezzz", 34869, 4), new C6037d("ExifVersion", 36864, 2), new C6037d("DateTimeOriginal", 36867, 2), new C6037d("DateTimeDigitized", 36868, 2), new C6037d("OffsetTime", 36880, 2), new C6037d("OffsetTimeOriginal", 36881, 2), new C6037d("OffsetTimeDigitized", 36882, 2), new C6037d("ComponentsConfiguration", 37121, 7), new C6037d("CompressedBitsPerPixel", 37122, 5), new C6037d("ShutterSpeedValue", 37377, 10), new C6037d("ApertureValue", 37378, 5), new C6037d("BrightnessValue", 37379, 10), new C6037d("ExposureBiasValue", 37380, 10), new C6037d("MaxApertureValue", 37381, 5), new C6037d("SubjectDistance", 37382, 5), new C6037d("MeteringMode", 37383, 3), new C6037d("LightSource", 37384, 3), new C6037d("Flash", 37385, 3), new C6037d("FocalLength", 37386, 5), new C6037d("SubjectArea", 37396, 3), new C6037d("MakerNote", 37500, 7), new C6037d("UserComment", 37510, 7), new C6037d("SubSecTime", 37520, 2), new C6037d("SubSecTimeOriginal", 37521, 2), new C6037d("SubSecTimeDigitized", 37522, 2), new C6037d("FlashpixVersion", 40960, 7), new C6037d("ColorSpace", 40961, 3), new C6037d("PixelXDimension", 40962, 3, 4), new C6037d("PixelYDimension", 40963, 3, 4), new C6037d("RelatedSoundFile", 40964, 2), new C6037d("InteroperabilityIFDPointer", 40965, 4), new C6037d("FlashEnergy", 41483, 5), new C6037d("SpatialFrequencyResponse", 41484, 7), new C6037d("FocalPlaneXResolution", 41486, 5), new C6037d("FocalPlaneYResolution", 41487, 5), new C6037d("FocalPlaneResolutionUnit", 41488, 3), new C6037d("SubjectLocation", 41492, 3), new C6037d("ExposureIndex", 41493, 5), new C6037d("SensingMethod", 41495, 3), new C6037d("FileSource", 41728, 7), new C6037d("SceneType", 41729, 7), new C6037d("CFAPattern", 41730, 7), new C6037d("CustomRendered", 41985, 3), new C6037d("ExposureMode", 41986, 3), new C6037d("WhiteBalance", 41987, 3), new C6037d("DigitalZoomRatio", 41988, 5), new C6037d("FocalLengthIn35mmFilm", 41989, 3), new C6037d("SceneCaptureType", 41990, 3), new C6037d("GainControl", 41991, 3), new C6037d("Contrast", 41992, 3), new C6037d("Saturation", 41993, 3), new C6037d("Sharpness", 41994, 3), new C6037d("DeviceSettingDescription", 41995, 7), new C6037d("SubjectDistanceRange", 41996, 3), new C6037d("ImageUniqueID", 42016, 2), new C6037d("CameraOwnerName", 42032, 2), new C6037d("BodySerialNumber", 42033, 2), new C6037d("LensSpecification", 42034, 5), new C6037d("LensMake", 42035, 2), new C6037d("LensModel", 42036, 2), new C6037d("Gamma", 42240, 5), new C6037d("DNGVersion", 50706, 1), new C6037d("DefaultCropSize", 50720, 3, 4)};
        f23105N = dVarArr3;
        C6037d[] dVarArr4 = {new C6037d("GPSVersionID", 0, 1), new C6037d("GPSLatitudeRef", 1, 2), new C6037d("GPSLatitude", 2, 5), new C6037d("GPSLongitudeRef", 3, 2), new C6037d("GPSLongitude", 4, 5), new C6037d("GPSAltitudeRef", 5, 1), new C6037d("GPSAltitude", 6, 5), new C6037d("GPSTimeStamp", 7, 5), new C6037d("GPSSatellites", 8, 2), new C6037d("GPSStatus", 9, 2), new C6037d("GPSMeasureMode", 10, 2), new C6037d("GPSDOP", 11, 5), new C6037d("GPSSpeedRef", 12, 2), new C6037d("GPSSpeed", 13, 5), new C6037d("GPSTrackRef", 14, 2), new C6037d("GPSTrack", 15, 5), new C6037d("GPSImgDirectionRef", 16, 2), new C6037d("GPSImgDirection", 17, 5), new C6037d("GPSMapDatum", 18, 2), new C6037d("GPSDestLatitudeRef", 19, 2), new C6037d("GPSDestLatitude", 20, 5), new C6037d("GPSDestLongitudeRef", 21, 2), new C6037d("GPSDestLongitude", 22, 5), new C6037d("GPSDestBearingRef", 23, 2), new C6037d("GPSDestBearing", 24, 5), new C6037d("GPSDestDistanceRef", 25, 2), new C6037d("GPSDestDistance", 26, 5), new C6037d("GPSProcessingMethod", 27, 7), new C6037d("GPSAreaInformation", 28, 7), new C6037d("GPSDateStamp", 29, 2), new C6037d("GPSDifferential", 30, 3), new C6037d("GPSHPositioningError", 31, 5)};
        f23106O = dVarArr4;
        C6037d[] dVarArr5 = {new C6037d("InteroperabilityIndex", 1, 2)};
        f23107P = dVarArr5;
        C6037d[] dVarArr6 = {new C6037d("NewSubfileType", 254, 4), new C6037d("SubfileType", NeuQuant.maxnetpos, 4), new C6037d("ThumbnailImageWidth", 256, 3, 4), new C6037d("ThumbnailImageLength", 257, 3, 4), new C6037d("BitsPerSample", 258, 3), new C6037d("Compression", 259, 3), new C6037d("PhotometricInterpretation", 262, 3), new C6037d("ImageDescription", 270, 2), new C6037d("Make", 271, 2), new C6037d("Model", 272, 2), new C6037d("StripOffsets", UMSLNetWorkSender.f4552a, 3, 4), new C6037d("ThumbnailOrientation", 274, 3), new C6037d("SamplesPerPixel", 277, 3), new C6037d("RowsPerStrip", 278, 3, 4), new C6037d("StripByteCounts", 279, 3, 4), new C6037d("XResolution", 282, 5), new C6037d("YResolution", 283, 5), new C6037d("PlanarConfiguration", 284, 3), new C6037d("ResolutionUnit", 296, 3), new C6037d("TransferFunction", 301, 3), new C6037d("Software", 305, 2), new C6037d("DateTime", 306, 2), new C6037d("Artist", 315, 2), new C6037d("WhitePoint", 318, 5), new C6037d("PrimaryChromaticities", 319, 5), new C6037d("SubIFDPointer", 330, 4), new C6037d("JPEGInterchangeFormat", 513, 4), new C6037d("JPEGInterchangeFormatLength", 514, 4), new C6037d("YCbCrCoefficients", 529, 5), new C6037d("YCbCrSubSampling", 530, 3), new C6037d("YCbCrPositioning", 531, 3), new C6037d("ReferenceBlackWhite", 532, 5), new C6037d("Copyright", 33432, 2), new C6037d("ExifIFDPointer", 34665, 4), new C6037d("GPSInfoIFDPointer", 34853, 4), new C6037d("DNGVersion", 50706, 1), new C6037d("DefaultCropSize", 50720, 3, 4)};
        f23108Q = dVarArr6;
        C6037d[] dVarArr7 = {new C6037d("ThumbnailImage", 256, 7), new C6037d("CameraSettingsIFDPointer", 8224, 4), new C6037d("ImageProcessingIFDPointer", 8256, 4)};
        f23110S = dVarArr7;
        C6037d[] dVarArr8 = {new C6037d("PreviewImageStart", 257, 4), new C6037d("PreviewImageLength", 258, 4)};
        f23111T = dVarArr8;
        C6037d[] dVarArr9 = {new C6037d("AspectFrame", 4371, 3)};
        f23112U = dVarArr9;
        C6037d[] dVarArr10 = {new C6037d("ColorSpace", 55, 3)};
        f23113V = dVarArr10;
        C6037d[][] dVarArr11 = {dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr6, dVarArr2, dVarArr7, dVarArr8, dVarArr9, dVarArr10};
        f23114W = dVarArr11;
        f23116Y = new HashMap[dVarArr11.length];
        f23117Z = new HashMap[dVarArr11.length];
        Charset forName = Charset.forName("US-ASCII");
        f23120c0 = forName;
        f23121d0 = "Exif\u0000\u0000".getBytes(forName);
        f23122e0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
        f23100I = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            C6037d[][] dVarArr12 = f23114W;
            if (i < dVarArr12.length) {
                f23116Y[i] = new HashMap<>();
                f23117Z[i] = new HashMap<>();
                for (C6037d dVar : dVarArr12[i]) {
                    f23116Y[i].put(Integer.valueOf(dVar.f23160a), dVar);
                    f23117Z[i].put(dVar.f23161b, dVar);
                }
                i++;
            } else {
                HashMap<Integer, Integer> hashMap = f23119b0;
                C6037d[] dVarArr13 = f23115X;
                hashMap.put(Integer.valueOf(dVarArr13[0].f23160a), 5);
                hashMap.put(Integer.valueOf(dVarArr13[1].f23160a), 1);
                hashMap.put(Integer.valueOf(dVarArr13[2].f23160a), 2);
                hashMap.put(Integer.valueOf(dVarArr13[3].f23160a), 3);
                hashMap.put(Integer.valueOf(dVarArr13[4].f23160a), 7);
                hashMap.put(Integer.valueOf(dVarArr13[5].f23160a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
                return;
            }
        }
    }

    public ExifInterface(InputStream inputStream) {
        boolean z;
        C6037d[][] dVarArr = f23114W;
        this.f23137e = new HashMap[dVarArr.length];
        this.f23138f = new HashSet(dVarArr.length);
        Objects.requireNonNull(inputStream, "inputStream cannot be null");
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f23134b = (AssetManager.AssetInputStream) inputStream;
            this.f23133a = null;
        } else {
            if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                try {
                    Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                    z = true;
                } catch (Exception unused) {
                    if (f23123q) {
                        Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                    }
                    z = false;
                }
                if (z) {
                    this.f23134b = null;
                    this.f23133a = fileInputStream.getFD();
                }
            }
            this.f23134b = null;
            this.f23133a = null;
        }
        for (int i = 0; i < f23114W.length; i++) {
            try {
                try {
                    this.f23137e[i] = new HashMap<>();
                } catch (IOException e) {
                    boolean z2 = f23123q;
                    if (z2) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                    }
                    m1978a();
                    if (!z2) {
                        return;
                    }
                }
            } finally {
                m1978a();
                if (f23123q) {
                    m1960s();
                }
            }
        }
        if (!this.f23136d) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f23135c = m1971h(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        C6035b bVar = new C6035b(inputStream);
        if (!this.f23136d) {
            switch (this.f23135c) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 5:
                case 6:
                case 8:
                case 11:
                    m1967l(bVar);
                    break;
                case 4:
                    m1972g(bVar, 0, 0);
                    break;
                case 7:
                    m1970i(bVar);
                    break;
                case 9:
                    m1968k(bVar);
                    break;
                case 10:
                    m1966m(bVar);
                    break;
                case 12:
                    m1973f(bVar);
                    break;
                case 13:
                    m1969j(bVar);
                    break;
                case 14:
                    m1964o(bVar);
                    break;
            }
        } else {
            m1965n(bVar);
        }
        m1956w(bVar);
    }

    /* renamed from: b */
    public static String m1977b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            sb.append(String.format("%02x", Byte.valueOf(bArr[i])));
        }
        return sb.toString();
    }

    /* renamed from: c */
    public static long[] m1976c(Object obj) {
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            long[] jArr = new long[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                jArr[i] = iArr[i];
            }
            return jArr;
        } else if (obj instanceof long[]) {
            return (long[]) obj;
        } else {
            return null;
        }
    }

    /* renamed from: x */
    public static boolean m1955x(byte[] bArr, byte[] bArr2) {
        if (bArr2 == null || bArr.length < bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: A */
    public final void m1979A() {
        m1954y(0, 5);
        m1954y(0, 4);
        m1954y(5, 4);
        C6036c cVar = this.f23137e[1].get("PixelXDimension");
        C6036c cVar2 = this.f23137e[1].get("PixelYDimension");
        if (!(cVar == null || cVar2 == null)) {
            this.f23137e[0].put("ImageWidth", cVar);
            this.f23137e[0].put("ImageLength", cVar2);
        }
        if (this.f23137e[4].isEmpty() && m1962q(this.f23137e[5])) {
            HashMap<String, C6036c>[] hashMapArr = this.f23137e;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap<>();
        }
        if (!m1962q(this.f23137e[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
    }

    /* renamed from: a */
    public final void m1978a() {
        String d = m1975d("DateTimeOriginal");
        if (d != null && m1975d("DateTime") == null) {
            this.f23137e[0].put("DateTime", C6036c.m1950a(d));
        }
        if (m1975d("ImageWidth") == null) {
            this.f23137e[0].put("ImageWidth", C6036c.m1949b(0L, this.f23139g));
        }
        if (m1975d("ImageLength") == null) {
            this.f23137e[0].put("ImageLength", C6036c.m1949b(0L, this.f23139g));
        }
        if (m1975d("Orientation") == null) {
            this.f23137e[0].put("Orientation", C6036c.m1949b(0L, this.f23139g));
        }
        if (m1975d("LightSource") == null) {
            this.f23137e[1].put("LightSource", C6036c.m1949b(0L, this.f23139g));
        }
    }

    /* renamed from: d */
    public String m1975d(String str) {
        C6036c e = m1974e(str);
        if (e != null) {
            if (!f23118a0.contains(str)) {
                return e.m1944g(this.f23139g);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = e.f23157a;
                if (i == 5 || i == 10) {
                    C6038e[] eVarArr = (C6038e[]) e.m1943h(this.f23139g);
                    if (eVarArr != null && eVarArr.length == 3) {
                        return String.format("%02d:%02d:%02d", Integer.valueOf((int) (((float) eVarArr[0].f23164a) / ((float) eVarArr[0].f23165b))), Integer.valueOf((int) (((float) eVarArr[1].f23164a) / ((float) eVarArr[1].f23165b))), Integer.valueOf((int) (((float) eVarArr[2].f23164a) / ((float) eVarArr[2].f23165b))));
                    }
                    StringBuilder T = outline.m3646T("Invalid GPS Timestamp array. array=");
                    T.append(Arrays.toString(eVarArr));
                    Log.w("ExifInterface", T.toString());
                    return null;
                }
                StringBuilder T2 = outline.m3646T("GPS Timestamp format is not rational. format=");
                T2.append(e.f23157a);
                Log.w("ExifInterface", T2.toString());
                return null;
            }
            try {
                return Double.toString(e.m1946e(this.f23139g));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* renamed from: e */
    public final C6036c m1974e(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            if (f23123q) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < f23114W.length; i++) {
            C6036c cVar = this.f23137e[i].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    /* renamed from: f */
    public final void m1973f(C6035b bVar) {
        String str;
        String str2;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(new C6034a(this, bVar));
            String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
            String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
            String str3 = null;
            if ("yes".equals(extractMetadata3)) {
                str3 = mediaMetadataRetriever.extractMetadata(29);
                str2 = mediaMetadataRetriever.extractMetadata(30);
                str = mediaMetadataRetriever.extractMetadata(31);
            } else if ("yes".equals(extractMetadata4)) {
                str3 = mediaMetadataRetriever.extractMetadata(18);
                str2 = mediaMetadataRetriever.extractMetadata(19);
                str = mediaMetadataRetriever.extractMetadata(24);
            } else {
                str2 = null;
                str = null;
            }
            if (str3 != null) {
                this.f23137e[0].put("ImageWidth", C6036c.m1947d(Integer.parseInt(str3), this.f23139g));
            }
            if (str2 != null) {
                this.f23137e[0].put("ImageLength", C6036c.m1947d(Integer.parseInt(str2), this.f23139g));
            }
            if (str != null) {
                int i = 1;
                int parseInt = Integer.parseInt(str);
                if (parseInt == 90) {
                    i = 6;
                } else if (parseInt == 180) {
                    i = 3;
                } else if (parseInt == 270) {
                    i = 8;
                }
                this.f23137e[0].put("Orientation", C6036c.m1947d(i, this.f23139g));
            }
            if (!(extractMetadata == null || extractMetadata2 == null)) {
                int parseInt2 = Integer.parseInt(extractMetadata);
                int parseInt3 = Integer.parseInt(extractMetadata2);
                if (parseInt3 > 6) {
                    bVar.m1951q(parseInt2);
                    byte[] bArr = new byte[6];
                    if (bVar.read(bArr) == 6) {
                        int i2 = parseInt2 + 6;
                        int i3 = parseInt3 - 6;
                        if (Arrays.equals(bArr, f23121d0)) {
                            byte[] bArr2 = new byte[i3];
                            if (bVar.read(bArr2) == i3) {
                                this.f23144l = i2;
                                m1958u(bArr2, 0);
                            } else {
                                throw new IOException("Can't read exif");
                            }
                        } else {
                            throw new IOException("Invalid identifier");
                        }
                    } else {
                        throw new IOException("Can't read identifier");
                    }
                } else {
                    throw new IOException("Invalid exif length");
                }
            }
            if (f23123q) {
                Log.d("ExifInterface", "Heif meta: " + str3 + "x" + str2 + ", rotation " + str);
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0185, code lost:
        r18.f23154b = r17.f23139g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0189, code lost:
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7 A[FALL_THROUGH] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1972g(tencent.p706w0.ExifInterface.C6035b r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p706w0.ExifInterface.m1972g(tencent.w0.a$b, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00cf, code lost:
        if (r8 != null) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0143 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010f A[RETURN] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m1971h(java.io.BufferedInputStream r18) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p706w0.ExifInterface.m1971h(java.io.BufferedInputStream):int");
    }

    /* renamed from: i */
    public final void m1970i(C6035b bVar) {
        m1967l(bVar);
        C6036c cVar = this.f23137e[1].get("MakerNote");
        if (cVar != null) {
            C6035b bVar2 = new C6035b(cVar.f23159c);
            bVar2.f23154b = this.f23139g;
            byte[] bArr = f23132z;
            byte[] bArr2 = new byte[bArr.length];
            bVar2.readFully(bArr2);
            bVar2.m1951q(0L);
            byte[] bArr3 = f23092A;
            byte[] bArr4 = new byte[bArr3.length];
            bVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                bVar2.m1951q(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                bVar2.m1951q(12L);
            }
            m1957v(bVar2, 6);
            C6036c cVar2 = this.f23137e[7].get("PreviewImageStart");
            C6036c cVar3 = this.f23137e[7].get("PreviewImageLength");
            if (!(cVar2 == null || cVar3 == null)) {
                this.f23137e[5].put("JPEGInterchangeFormat", cVar2);
                this.f23137e[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            C6036c cVar4 = this.f23137e[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.m1943h(this.f23139g);
                if (iArr == null || iArr.length != 4) {
                    StringBuilder T = outline.m3646T("Invalid aspect frame values. frame=");
                    T.append(Arrays.toString(iArr));
                    Log.w("ExifInterface", T.toString());
                } else if (iArr[2] > iArr[0] && iArr[3] > iArr[1]) {
                    int i = (iArr[2] - iArr[0]) + 1;
                    int i2 = (iArr[3] - iArr[1]) + 1;
                    if (i < i2) {
                        int i3 = i + i2;
                        i2 = i3 - i2;
                        i = i3 - i2;
                    }
                    C6036c d = C6036c.m1947d(i, this.f23139g);
                    C6036c d2 = C6036c.m1947d(i2, this.f23139g);
                    this.f23137e[0].put("ImageWidth", d);
                    this.f23137e[0].put("ImageLength", d2);
                }
            }
        }
    }

    /* renamed from: j */
    public final void m1969j(C6035b bVar) {
        if (f23123q) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.f23154b = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f23093B;
        bVar.skipBytes(bArr.length);
        int length = bArr.length + 0;
        while (true) {
            try {
                int readInt = bVar.readInt();
                int i = length + 4;
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) == 4) {
                    int i2 = i + 4;
                    if (i2 == 16 && !Arrays.equals(bArr2, f23095D)) {
                        throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                    }
                    if (!Arrays.equals(bArr2, f23096E)) {
                        if (Arrays.equals(bArr2, f23094C)) {
                            byte[] bArr3 = new byte[readInt];
                            if (bVar.read(bArr3) == readInt) {
                                int readInt2 = bVar.readInt();
                                CRC32 crc32 = new CRC32();
                                crc32.update(bArr2);
                                crc32.update(bArr3);
                                if (((int) crc32.getValue()) == readInt2) {
                                    this.f23144l = i2;
                                    m1958u(bArr3, 0);
                                    m1979A();
                                    return;
                                }
                                throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                            }
                            throw new IOException("Failed to read given length for given PNG chunk type: " + m1977b(bArr2));
                        }
                        int i3 = readInt + 4;
                        bVar.skipBytes(i3);
                        length = i2 + i3;
                    } else {
                        return;
                    }
                } else {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    /* renamed from: k */
    public final void m1968k(C6035b bVar) {
        bVar.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        bVar.read(bArr);
        bVar.skipBytes(4);
        bVar.read(bArr2);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        m1972g(bVar, i, 5);
        bVar.m1951q(i2);
        bVar.f23154b = ByteOrder.BIG_ENDIAN;
        int readInt = bVar.readInt();
        if (f23123q) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i3 = 0; i3 < readInt; i3++) {
            int readUnsignedShort = bVar.readUnsignedShort();
            int readUnsignedShort2 = bVar.readUnsignedShort();
            if (readUnsignedShort == f23109R.f23160a) {
                short readShort = bVar.readShort();
                short readShort2 = bVar.readShort();
                C6036c d = C6036c.m1947d(readShort, this.f23139g);
                C6036c d2 = C6036c.m1947d(readShort2, this.f23139g);
                this.f23137e[0].put("ImageLength", d);
                this.f23137e[0].put("ImageWidth", d2);
                if (f23123q) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                    return;
                }
                return;
            }
            bVar.skipBytes(readUnsignedShort2);
        }
    }

    /* renamed from: l */
    public final void m1967l(C6035b bVar) {
        C6036c cVar;
        m1961r(bVar, bVar.available());
        m1957v(bVar, 0);
        m1953z(bVar, 0);
        m1953z(bVar, 5);
        m1953z(bVar, 4);
        m1979A();
        if (this.f23135c == 8 && (cVar = this.f23137e[1].get("MakerNote")) != null) {
            C6035b bVar2 = new C6035b(cVar.f23159c);
            bVar2.f23154b = this.f23139g;
            bVar2.m1951q(6L);
            m1957v(bVar2, 9);
            C6036c cVar2 = this.f23137e[9].get("ColorSpace");
            if (cVar2 != null) {
                this.f23137e[1].put("ColorSpace", cVar2);
            }
        }
    }

    /* renamed from: m */
    public final void m1966m(C6035b bVar) {
        m1967l(bVar);
        if (this.f23137e[0].get("JpgFromRaw") != null) {
            m1972g(bVar, this.f23148p, 5);
        }
        C6036c cVar = this.f23137e[0].get("ISO");
        C6036c cVar2 = this.f23137e[1].get("PhotographicSensitivity");
        if (cVar != null && cVar2 == null) {
            this.f23137e[1].put("PhotographicSensitivity", cVar);
        }
    }

    /* renamed from: n */
    public final void m1965n(C6035b bVar) {
        byte[] bArr = f23121d0;
        bVar.skipBytes(bArr.length);
        byte[] bArr2 = new byte[bVar.available()];
        bVar.readFully(bArr2);
        this.f23144l = bArr.length;
        m1958u(bArr2, 0);
    }

    /* renamed from: o */
    public final void m1964o(C6035b bVar) {
        if (f23123q) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.f23154b = ByteOrder.LITTLE_ENDIAN;
        bVar.skipBytes(f23097F.length);
        int readInt = bVar.readInt() + 8;
        int skipBytes = bVar.skipBytes(f23098G.length) + 8;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                if (bVar.read(bArr) == 4) {
                    int readInt2 = bVar.readInt();
                    int i = skipBytes + 4 + 4;
                    if (Arrays.equals(f23099H, bArr)) {
                        byte[] bArr2 = new byte[readInt2];
                        if (bVar.read(bArr2) == readInt2) {
                            this.f23144l = i;
                            m1958u(bArr2, 0);
                            this.f23144l = i;
                            return;
                        }
                        throw new IOException("Failed to read given length for given PNG chunk type: " + m1977b(bArr));
                    }
                    if (readInt2 % 2 == 1) {
                        readInt2++;
                    }
                    int i2 = i + readInt2;
                    if (i2 != readInt) {
                        if (i2 <= readInt) {
                            int skipBytes2 = bVar.skipBytes(readInt2);
                            if (skipBytes2 == readInt2) {
                                skipBytes = i + skipBytes2;
                            } else {
                                throw new IOException("Encountered WebP file with invalid chunk size");
                            }
                        } else {
                            throw new IOException("Encountered WebP file with invalid chunk size");
                        }
                    } else {
                        return;
                    }
                } else {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    /* renamed from: p */
    public final void m1963p(C6035b bVar, HashMap hashMap) {
        C6036c cVar = (C6036c) hashMap.get("JPEGInterchangeFormat");
        C6036c cVar2 = (C6036c) hashMap.get("JPEGInterchangeFormatLength");
        if (cVar != null && cVar2 != null) {
            int f = cVar.m1945f(this.f23139g);
            int f2 = cVar2.m1945f(this.f23139g);
            if (this.f23135c == 7) {
                f += this.f23145m;
            }
            int min = Math.min(f2, bVar.f23155c - f);
            if (f > 0 && min > 0) {
                int i = this.f23144l + f;
                this.f23141i = i;
                this.f23142j = min;
                if (this.f23134b == null && this.f23133a == null) {
                    bVar.m1951q(i);
                    bVar.readFully(new byte[min]);
                }
            }
            if (f23123q) {
                Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + f + ", length: " + min);
            }
        }
    }

    /* renamed from: q */
    public final boolean m1962q(HashMap hashMap) {
        C6036c cVar = (C6036c) hashMap.get("ImageLength");
        C6036c cVar2 = (C6036c) hashMap.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.m1945f(this.f23139g) <= 512 && cVar2.m1945f(this.f23139g) <= 512;
    }

    /* renamed from: r */
    public final void m1961r(C6035b bVar, int i) {
        ByteOrder t = m1959t(bVar);
        this.f23139g = t;
        bVar.f23154b = t;
        int readUnsignedShort = bVar.readUnsignedShort();
        int i2 = this.f23135c;
        if (i2 == 7 || i2 == 10 || readUnsignedShort == 42) {
            int readInt = bVar.readInt();
            if (readInt < 8 || readInt >= i) {
                throw new IOException(outline.m3595w("Invalid first Ifd offset: ", readInt));
            }
            int i3 = readInt - 8;
            if (i3 > 0 && bVar.skipBytes(i3) != i3) {
                throw new IOException(outline.m3595w("Couldn't jump to first Ifd: ", i3));
            }
            return;
        }
        StringBuilder T = outline.m3646T("Invalid start code: ");
        T.append(Integer.toHexString(readUnsignedShort));
        throw new IOException(T.toString());
    }

    /* renamed from: s */
    public final void m1960s() {
        for (int i = 0; i < this.f23137e.length; i++) {
            StringBuilder U = outline.m3645U("The size of tag group[", i, "]: ");
            U.append(this.f23137e[i].size());
            Log.d("ExifInterface", U.toString());
            for (Map.Entry<String, C6036c> entry : this.f23137e[i].entrySet()) {
                C6036c value = entry.getValue();
                StringBuilder T = outline.m3646T("tagName: ");
                T.append(entry.getKey());
                T.append(", tagType: ");
                T.append(value.toString());
                T.append(", tagValue: '");
                T.append(value.m1944g(this.f23139g));
                T.append("'");
                Log.d("ExifInterface", T.toString());
            }
        }
    }

    /* renamed from: t */
    public final ByteOrder m1959t(C6035b bVar) {
        short readShort = bVar.readShort();
        if (readShort == 18761) {
            if (f23123q) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        } else if (readShort == 19789) {
            if (f23123q) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        } else {
            StringBuilder T = outline.m3646T("Invalid byte order: ");
            T.append(Integer.toHexString(readShort));
            throw new IOException(T.toString());
        }
    }

    /* renamed from: u */
    public final void m1958u(byte[] bArr, int i) {
        C6035b bVar = new C6035b(bArr);
        m1961r(bVar, bArr.length);
        m1957v(bVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0177  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1957v(tencent.p706w0.ExifInterface.C6035b r24, int r25) {
        /*
            Method dump skipped, instructions count: 1064
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p706w0.ExifInterface.m1957v(tencent.w0.a$b, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1956w(tencent.p706w0.ExifInterface.C6035b r19) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p706w0.ExifInterface.m1956w(tencent.w0.a$b):void");
    }

    /* renamed from: y */
    public final void m1954y(int i, int i2) {
        if (!this.f23137e[i].isEmpty() && !this.f23137e[i2].isEmpty()) {
            C6036c cVar = this.f23137e[i].get("ImageLength");
            C6036c cVar2 = this.f23137e[i].get("ImageWidth");
            C6036c cVar3 = this.f23137e[i2].get("ImageLength");
            C6036c cVar4 = this.f23137e[i2].get("ImageWidth");
            if (cVar == null || cVar2 == null) {
                if (f23123q) {
                    Log.d("ExifInterface", "First image does not contain valid size information");
                }
            } else if (cVar3 != null && cVar4 != null) {
                int f = cVar.m1945f(this.f23139g);
                int f2 = cVar2.m1945f(this.f23139g);
                int f3 = cVar3.m1945f(this.f23139g);
                int f4 = cVar4.m1945f(this.f23139g);
                if (f < f3 && f2 < f4) {
                    HashMap<String, C6036c>[] hashMapArr = this.f23137e;
                    HashMap<String, C6036c> hashMap = hashMapArr[i];
                    hashMapArr[i] = hashMapArr[i2];
                    hashMapArr[i2] = hashMap;
                }
            } else if (f23123q) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
            }
        } else if (f23123q) {
            Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
        }
    }

    /* renamed from: z */
    public final void m1953z(C6035b bVar, int i) {
        C6036c cVar;
        C6036c cVar2;
        C6036c cVar3;
        C6036c cVar4 = this.f23137e[i].get("DefaultCropSize");
        C6036c cVar5 = this.f23137e[i].get("SensorTopBorder");
        C6036c cVar6 = this.f23137e[i].get("SensorLeftBorder");
        C6036c cVar7 = this.f23137e[i].get("SensorBottomBorder");
        C6036c cVar8 = this.f23137e[i].get("SensorRightBorder");
        if (cVar4 != null) {
            if (cVar4.f23157a == 5) {
                C6038e[] eVarArr = (C6038e[]) cVar4.m1943h(this.f23139g);
                if (eVarArr == null || eVarArr.length != 2) {
                    StringBuilder T = outline.m3646T("Invalid crop size values. cropSize=");
                    T.append(Arrays.toString(eVarArr));
                    Log.w("ExifInterface", T.toString());
                    return;
                }
                cVar3 = C6036c.m1948c(eVarArr[0], this.f23139g);
                cVar2 = C6036c.m1948c(eVarArr[1], this.f23139g);
            } else {
                int[] iArr = (int[]) cVar4.m1943h(this.f23139g);
                if (iArr == null || iArr.length != 2) {
                    StringBuilder T2 = outline.m3646T("Invalid crop size values. cropSize=");
                    T2.append(Arrays.toString(iArr));
                    Log.w("ExifInterface", T2.toString());
                    return;
                }
                cVar3 = C6036c.m1947d(iArr[0], this.f23139g);
                cVar2 = C6036c.m1947d(iArr[1], this.f23139g);
            }
            this.f23137e[i].put("ImageWidth", cVar3);
            this.f23137e[i].put("ImageLength", cVar2);
        } else if (cVar5 == null || cVar6 == null || cVar7 == null || cVar8 == null) {
            C6036c cVar9 = this.f23137e[i].get("ImageLength");
            C6036c cVar10 = this.f23137e[i].get("ImageWidth");
            if ((cVar9 == null || cVar10 == null) && (cVar = this.f23137e[i].get("JPEGInterchangeFormat")) != null) {
                m1972g(bVar, cVar.m1945f(this.f23139g), i);
            }
        } else {
            int f = cVar5.m1945f(this.f23139g);
            int f2 = cVar7.m1945f(this.f23139g);
            int f3 = cVar8.m1945f(this.f23139g);
            int f4 = cVar6.m1945f(this.f23139g);
            if (f2 > f && f3 > f4) {
                C6036c d = C6036c.m1947d(f2 - f, this.f23139g);
                C6036c d2 = C6036c.m1947d(f3 - f4, this.f23139g);
                this.f23137e[i].put("ImageLength", d);
                this.f23137e[i].put("ImageWidth", d2);
            }
        }
    }

    /* compiled from: ExifInterface.java */
    /* renamed from: tencent.w0.a$b */
    /* loaded from: classes.dex */
    public static class C6035b extends InputStream implements DataInput {

        /* renamed from: e */
        public static final ByteOrder f23151e = ByteOrder.LITTLE_ENDIAN;

        /* renamed from: f */
        public static final ByteOrder f23152f = ByteOrder.BIG_ENDIAN;

        /* renamed from: a */
        public DataInputStream f23153a;

        /* renamed from: b */
        public ByteOrder f23154b;

        /* renamed from: c */
        public final int f23155c;

        /* renamed from: d */
        public int f23156d;

        public C6035b(InputStream inputStream) {
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            this.f23154b = byteOrder;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f23153a = dataInputStream;
            int available = dataInputStream.available();
            this.f23155c = available;
            this.f23156d = 0;
            this.f23153a.mark(available);
            this.f23154b = byteOrder;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f23153a.available();
        }

        /* renamed from: b */
        public long m1952b() {
            return readInt() & 4294967295L;
        }

        /* renamed from: q */
        public void m1951q(long j) {
            int i = this.f23156d;
            if (i > j) {
                this.f23156d = 0;
                this.f23153a.reset();
                this.f23153a.mark(this.f23155c);
            } else {
                j -= i;
            }
            int i2 = (int) j;
            if (skipBytes(i2) != i2) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        @Override // java.io.InputStream
        public int read() {
            this.f23156d++;
            return this.f23153a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f23156d++;
            return this.f23153a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() {
            int i = this.f23156d + 1;
            this.f23156d = i;
            if (i <= this.f23155c) {
                int read = this.f23153a.read();
                if (read >= 0) {
                    return (byte) read;
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f23156d += 2;
            return this.f23153a.readChar();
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
        public void readFully(byte[] bArr, int i, int i2) {
            int i3 = this.f23156d + i2;
            this.f23156d = i3;
            if (i3 > this.f23155c) {
                throw new EOFException();
            } else if (this.f23153a.read(bArr, i, i2) != i2) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public int readInt() {
            int i = this.f23156d + 4;
            this.f23156d = i;
            if (i <= this.f23155c) {
                int read = this.f23153a.read();
                int read2 = this.f23153a.read();
                int read3 = this.f23153a.read();
                int read4 = this.f23153a.read();
                if ((read | read2 | read3 | read4) >= 0) {
                    ByteOrder byteOrder = this.f23154b;
                    if (byteOrder == f23151e) {
                        return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                    }
                    if (byteOrder == f23152f) {
                        return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
                    }
                    StringBuilder T = outline.m3646T("Invalid byte order: ");
                    T.append(this.f23154b);
                    throw new IOException(T.toString());
                }
                throw new EOFException();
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
            int i = this.f23156d + 8;
            this.f23156d = i;
            if (i <= this.f23155c) {
                int read = this.f23153a.read();
                int read2 = this.f23153a.read();
                int read3 = this.f23153a.read();
                int read4 = this.f23153a.read();
                int read5 = this.f23153a.read();
                int read6 = this.f23153a.read();
                int read7 = this.f23153a.read();
                int read8 = this.f23153a.read();
                if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
                    ByteOrder byteOrder = this.f23154b;
                    if (byteOrder == f23151e) {
                        return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                    }
                    if (byteOrder == f23152f) {
                        return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
                    }
                    StringBuilder T = outline.m3646T("Invalid byte order: ");
                    T.append(this.f23154b);
                    throw new IOException(T.toString());
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public short readShort() {
            int i = this.f23156d + 2;
            this.f23156d = i;
            if (i <= this.f23155c) {
                int read = this.f23153a.read();
                int read2 = this.f23153a.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.f23154b;
                    if (byteOrder == f23151e) {
                        return (short) ((read2 << 8) + read);
                    }
                    if (byteOrder == f23152f) {
                        return (short) ((read << 8) + read2);
                    }
                    StringBuilder T = outline.m3646T("Invalid byte order: ");
                    T.append(this.f23154b);
                    throw new IOException(T.toString());
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f23156d += 2;
            return this.f23153a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f23156d++;
            return this.f23153a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() {
            int i = this.f23156d + 2;
            this.f23156d = i;
            if (i <= this.f23155c) {
                int read = this.f23153a.read();
                int read2 = this.f23153a.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.f23154b;
                    if (byteOrder == f23151e) {
                        return (read2 << 8) + read;
                    }
                    if (byteOrder == f23152f) {
                        return (read << 8) + read2;
                    }
                    StringBuilder T = outline.m3646T("Invalid byte order: ");
                    T.append(this.f23154b);
                    throw new IOException(T.toString());
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) {
            int min = Math.min(i, this.f23155c - this.f23156d);
            int i2 = 0;
            while (i2 < min) {
                i2 += this.f23153a.skipBytes(min - i2);
            }
            this.f23156d += i2;
            return i2;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            int read = this.f23153a.read(bArr, i, i2);
            this.f23156d += read;
            return read;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) {
            int length = this.f23156d + bArr.length;
            this.f23156d = length;
            if (length > this.f23155c) {
                throw new EOFException();
            } else if (this.f23153a.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        public C6035b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr));
        }
    }

    /* compiled from: ExifInterface.java */
    /* renamed from: tencent.w0.a$c */
    /* loaded from: classes.dex */
    public static class C6036c {

        /* renamed from: a */
        public final int f23157a;

        /* renamed from: b */
        public final int f23158b;

        /* renamed from: c */
        public final byte[] f23159c;

        public C6036c(int i, int i2, long j, byte[] bArr) {
            this.f23157a = i;
            this.f23158b = i2;
            this.f23159c = bArr;
        }

        /* renamed from: a */
        public static C6036c m1950a(String str) {
            byte[] bytes = (str + (char) 0).getBytes(ExifInterface.f23120c0);
            return new C6036c(2, bytes.length, bytes);
        }

        /* renamed from: b */
        public static C6036c m1949b(long j, ByteOrder byteOrder) {
            long[] jArr = {j};
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f23102K[4] * 1]);
            wrap.order(byteOrder);
            for (int i = 0; i < 1; i++) {
                wrap.putInt((int) jArr[i]);
            }
            return new C6036c(4, 1, wrap.array());
        }

        /* renamed from: c */
        public static C6036c m1948c(C6038e eVar, ByteOrder byteOrder) {
            C6038e[] eVarArr = {eVar};
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f23102K[5] * 1]);
            wrap.order(byteOrder);
            for (int i = 0; i < 1; i++) {
                C6038e eVar2 = eVarArr[i];
                wrap.putInt((int) eVar2.f23164a);
                wrap.putInt((int) eVar2.f23165b);
            }
            return new C6036c(5, 1, wrap.array());
        }

        /* renamed from: d */
        public static C6036c m1947d(int i, ByteOrder byteOrder) {
            int[] iArr = {i};
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f23102K[3] * 1]);
            wrap.order(byteOrder);
            for (int i2 = 0; i2 < 1; i2++) {
                wrap.putShort((short) iArr[i2]);
            }
            return new C6036c(3, 1, wrap.array());
        }

        /* renamed from: e */
        public double m1946e(ByteOrder byteOrder) {
            Object h = m1943h(byteOrder);
            if (h == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            } else if (h instanceof String) {
                return Double.parseDouble((String) h);
            } else {
                if (h instanceof long[]) {
                    long[] jArr = (long[]) h;
                    if (jArr.length == 1) {
                        return jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (h instanceof int[]) {
                    int[] iArr = (int[]) h;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (h instanceof double[]) {
                    double[] dArr = (double[]) h;
                    if (dArr.length == 1) {
                        return dArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (h instanceof C6038e[]) {
                    C6038e[] eVarArr = (C6038e[]) h;
                    if (eVarArr.length == 1) {
                        C6038e eVar = eVarArr[0];
                        return eVar.f23164a / eVar.f23165b;
                    }
                    throw new NumberFormatException("There are more than one component");
                } else {
                    throw new NumberFormatException("Couldn't find a double value");
                }
            }
        }

        /* renamed from: f */
        public int m1945f(ByteOrder byteOrder) {
            Object h = m1943h(byteOrder);
            if (h == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            } else if (h instanceof String) {
                return Integer.parseInt((String) h);
            } else {
                if (h instanceof long[]) {
                    long[] jArr = (long[]) h;
                    if (jArr.length == 1) {
                        return (int) jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (h instanceof int[]) {
                    int[] iArr = (int[]) h;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else {
                    throw new NumberFormatException("Couldn't find a integer value");
                }
            }
        }

        /* renamed from: g */
        public String m1944g(ByteOrder byteOrder) {
            Object h = m1943h(byteOrder);
            if (h == null) {
                return null;
            }
            if (h instanceof String) {
                return (String) h;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (h instanceof long[]) {
                long[] jArr = (long[]) h;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (h instanceof int[]) {
                int[] iArr = (int[]) h;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (h instanceof double[]) {
                double[] dArr = (double[]) h;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (!(h instanceof C6038e[])) {
                return null;
            } else {
                C6038e[] eVarArr = (C6038e[]) h;
                while (i < eVarArr.length) {
                    sb.append(eVarArr[i].f23164a);
                    sb.append('/');
                    sb.append(eVarArr[i].f23165b);
                    i++;
                    if (i != eVarArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
        }

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x019f: MOVE  (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:137:0x019f */
        /* JADX WARN: Removed duplicated region for block: B:158:0x01a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* renamed from: h */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object m1943h(java.nio.ByteOrder r11) {
            /*
                Method dump skipped, instructions count: 456
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p706w0.ExifInterface.C6036c.m1943h(java.nio.ByteOrder):java.lang.Object");
        }

        public String toString() {
            StringBuilder T = outline.m3646T("(");
            T.append(ExifInterface.f23101J[this.f23157a]);
            T.append(", data length:");
            return outline.m3656J(T, this.f23159c.length, ")");
        }

        public C6036c(int i, int i2, byte[] bArr) {
            this.f23157a = i;
            this.f23158b = i2;
            this.f23159c = bArr;
        }
    }

    /* compiled from: ExifInterface.java */
    /* renamed from: tencent.w0.a$d */
    /* loaded from: classes.dex */
    public static class C6037d {

        /* renamed from: a */
        public final int f23160a;

        /* renamed from: b */
        public final String f23161b;

        /* renamed from: c */
        public final int f23162c;

        /* renamed from: d */
        public final int f23163d;

        public C6037d(String str, int i, int i2) {
            this.f23161b = str;
            this.f23160a = i;
            this.f23162c = i2;
            this.f23163d = -1;
        }

        public C6037d(String str, int i, int i2, int i3) {
            this.f23161b = str;
            this.f23160a = i;
            this.f23162c = i2;
            this.f23163d = i3;
        }
    }
}
