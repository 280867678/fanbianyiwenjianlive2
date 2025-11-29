package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsReaderView;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* loaded from: classes.dex */
public class ExifInterface {

    /* renamed from: O */
    public static final ExifTag[][] f4040O;

    /* renamed from: S */
    public static final HashMap<Integer, ExifTag>[] f4044S;

    /* renamed from: T */
    public static final HashMap<String, ExifTag>[] f4045T;

    /* renamed from: Z */
    public static final Pattern f4051Z;

    /* renamed from: aa */
    public static final Pattern f4053aa;

    /* renamed from: ba */
    public String f4079ba;

    /* renamed from: ca */
    public FileDescriptor f4080ca;

    /* renamed from: da */
    public AssetManager.AssetInputStream f4081da;

    /* renamed from: ea */
    public int f4082ea;

    /* renamed from: fa */
    public boolean f4083fa;

    /* renamed from: ga */
    public final HashMap<String, ExifAttribute>[] f4084ga;

    /* renamed from: ha */
    public Set<Integer> f4085ha;

    /* renamed from: ia */
    public ByteOrder f4086ia;

    /* renamed from: ja */
    public boolean f4087ja;

    /* renamed from: ka */
    public boolean f4088ka;

    /* renamed from: la */
    public boolean f4089la;

    /* renamed from: ma */
    public int f4090ma;

    /* renamed from: na */
    public int f4091na;

    /* renamed from: oa */
    public byte[] f4092oa;

    /* renamed from: pa */
    public int f4093pa;

    /* renamed from: qa */
    public int f4094qa;

    /* renamed from: ra */
    public int f4095ra;

    /* renamed from: sa */
    public int f4096sa;

    /* renamed from: ta */
    public int f4097ta;

    /* renamed from: ua */
    public int f4098ua;

    /* renamed from: va */
    public boolean f4099va;

    /* renamed from: wa */
    public boolean f4100wa;

    /* renamed from: a */
    public static final boolean f4052a = Log.isLoggable("ExifInterface", 3);

    /* renamed from: b */
    public static final List<Integer> f4054b = Arrays.asList(1, 6, 3, 8);

    /* renamed from: c */
    public static final List<Integer> f4055c = Arrays.asList(2, 7, 4, 5);

    /* renamed from: d */
    public static final int[] f4056d = {8, 8, 8};

    /* renamed from: e */
    public static final int[] f4057e = {4};

    /* renamed from: f */
    public static final int[] f4058f = {8};

    /* renamed from: g */
    public static final byte[] f4059g = {-1, -40, -1};

    /* renamed from: h */
    public static final byte[] f4060h = {102, 116, 121, 112};

    /* renamed from: i */
    public static final byte[] f4061i = {109, 105, 102, 49};

    /* renamed from: j */
    public static final byte[] f4062j = {104, 101, 105, 99};

    /* renamed from: k */
    public static final byte[] f4063k = {79, 76, 89, 77, 80, 0};

    /* renamed from: l */
    public static final byte[] f4064l = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: m */
    public static final byte[] f4065m = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* renamed from: n */
    public static final byte[] f4066n = {101, 88, 73, 102};

    /* renamed from: o */
    public static final byte[] f4067o = {73, 72, 68, 82};

    /* renamed from: p */
    public static final byte[] f4068p = {73, 69, 78, 68};

    /* renamed from: q */
    public static final byte[] f4069q = {82, 73, 70, 70};

    /* renamed from: r */
    public static final byte[] f4070r = {87, 69, 66, 80};

    /* renamed from: s */
    public static final byte[] f4071s = {69, 88, 73, 70};

    /* renamed from: t */
    public static final byte[] f4072t = {-99, 1, 42};

    /* renamed from: u */
    public static final byte[] f4073u = "VP8X".getBytes(Charset.defaultCharset());

    /* renamed from: v */
    public static final byte[] f4074v = "VP8L".getBytes(Charset.defaultCharset());

    /* renamed from: w */
    public static final byte[] f4075w = "VP8 ".getBytes(Charset.defaultCharset());

    /* renamed from: x */
    public static final byte[] f4076x = "ANIM".getBytes(Charset.defaultCharset());

    /* renamed from: y */
    public static final byte[] f4077y = "ANMF".getBytes(Charset.defaultCharset());

    /* renamed from: z */
    public static final byte[] f4078z = "XMP ".getBytes(Charset.defaultCharset());

    /* renamed from: B */
    public static final String[] f4027B = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: C */
    public static final int[] f4028C = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: D */
    public static final byte[] f4029D = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: E */
    public static final ExifTag[] f4030E = {new ExifTag("NewSubfileType", 254, 4), new ExifTag("SubfileType", 255, 4), new ExifTag("ImageWidth", 256, 3, 4), new ExifTag("ImageLength", 257, 3, 4), new ExifTag("BitsPerSample", 258, 3), new ExifTag("Compression", 259, 3), new ExifTag("PhotometricInterpretation", 262, 3), new ExifTag("ImageDescription", 270, 2), new ExifTag("Make", 271, 2), new ExifTag("Model", 272, 2), new ExifTag("StripOffsets", 273, 3, 4), new ExifTag("Orientation", 274, 3), new ExifTag("SamplesPerPixel", 277, 3), new ExifTag("RowsPerStrip", 278, 3, 4), new ExifTag("StripByteCounts", 279, 3, 4), new ExifTag("XResolution", 282, 5), new ExifTag("YResolution", 283, 5), new ExifTag("PlanarConfiguration", 284, 3), new ExifTag("ResolutionUnit", 296, 3), new ExifTag("TransferFunction", 301, 3), new ExifTag("Software", 305, 2), new ExifTag("DateTime", TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, 2), new ExifTag("Artist", 315, 2), new ExifTag("WhitePoint", TbsListener.ErrorCode.ERROR_QBSDK_INIT_ISSUPPORT, 5), new ExifTag("PrimaryChromaticities", TbsListener.ErrorCode.ERROR_QBSDK_INIT_CANLOADX5, 5), new ExifTag("SubIFDPointer", TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, 4), new ExifTag("JPEGInterchangeFormat", 513, 4), new ExifTag("JPEGInterchangeFormatLength", 514, 4), new ExifTag("YCbCrCoefficients", 529, 5), new ExifTag("YCbCrSubSampling", 530, 3), new ExifTag("YCbCrPositioning", 531, 3), new ExifTag("ReferenceBlackWhite", 532, 5), new ExifTag("Copyright", 33432, 2), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("SensorTopBorder", 4, 4), new ExifTag("SensorLeftBorder", 5, 4), new ExifTag("SensorBottomBorder", 6, 4), new ExifTag("SensorRightBorder", 7, 4), new ExifTag("ISO", 23, 3), new ExifTag("JpgFromRaw", 46, 7), new ExifTag("Xmp", 700, 1)};

    /* renamed from: F */
    public static final ExifTag[] f4031F = {new ExifTag("ExposureTime", 33434, 5), new ExifTag("FNumber", 33437, 5), new ExifTag("ExposureProgram", 34850, 3), new ExifTag("SpectralSensitivity", 34852, 2), new ExifTag("PhotographicSensitivity", 34855, 3), new ExifTag("OECF", 34856, 7), new ExifTag("SensitivityType", 34864, 3), new ExifTag("StandardOutputSensitivity", 34865, 4), new ExifTag("RecommendedExposureIndex", 34866, 4), new ExifTag("ISOSpeed", 34867, 4), new ExifTag("ISOSpeedLatitudeyyy", 34868, 4), new ExifTag("ISOSpeedLatitudezzz", 34869, 4), new ExifTag("ExifVersion", 36864, 2), new ExifTag("DateTimeOriginal", 36867, 2), new ExifTag("DateTimeDigitized", 36868, 2), new ExifTag("OffsetTime", 36880, 2), new ExifTag("OffsetTimeOriginal", 36881, 2), new ExifTag("OffsetTimeDigitized", 36882, 2), new ExifTag("ComponentsConfiguration", 37121, 7), new ExifTag("CompressedBitsPerPixel", 37122, 5), new ExifTag("ShutterSpeedValue", 37377, 10), new ExifTag("ApertureValue", 37378, 5), new ExifTag("BrightnessValue", 37379, 10), new ExifTag("ExposureBiasValue", 37380, 10), new ExifTag("MaxApertureValue", 37381, 5), new ExifTag("SubjectDistance", 37382, 5), new ExifTag("MeteringMode", 37383, 3), new ExifTag("LightSource", 37384, 3), new ExifTag("Flash", 37385, 3), new ExifTag("FocalLength", 37386, 5), new ExifTag("SubjectArea", 37396, 3), new ExifTag("MakerNote", 37500, 7), new ExifTag("UserComment", 37510, 7), new ExifTag("SubSecTime", 37520, 2), new ExifTag("SubSecTimeOriginal", 37521, 2), new ExifTag("SubSecTimeDigitized", 37522, 2), new ExifTag("FlashpixVersion", 40960, 7), new ExifTag("ColorSpace", 40961, 3), new ExifTag("PixelXDimension", 40962, 3, 4), new ExifTag("PixelYDimension", 40963, 3, 4), new ExifTag("RelatedSoundFile", 40964, 2), new ExifTag("InteroperabilityIFDPointer", 40965, 4), new ExifTag("FlashEnergy", 41483, 5), new ExifTag("SpatialFrequencyResponse", 41484, 7), new ExifTag("FocalPlaneXResolution", 41486, 5), new ExifTag("FocalPlaneYResolution", 41487, 5), new ExifTag("FocalPlaneResolutionUnit", 41488, 3), new ExifTag("SubjectLocation", 41492, 3), new ExifTag("ExposureIndex", 41493, 5), new ExifTag("SensingMethod", 41495, 3), new ExifTag("FileSource", 41728, 7), new ExifTag("SceneType", 41729, 7), new ExifTag("CFAPattern", 41730, 7), new ExifTag("CustomRendered", 41985, 3), new ExifTag("ExposureMode", 41986, 3), new ExifTag("WhiteBalance", 41987, 3), new ExifTag("DigitalZoomRatio", 41988, 5), new ExifTag("FocalLengthIn35mmFilm", 41989, 3), new ExifTag("SceneCaptureType", 41990, 3), new ExifTag("GainControl", 41991, 3), new ExifTag("Contrast", 41992, 3), new ExifTag("Saturation", 41993, 3), new ExifTag("Sharpness", 41994, 3), new ExifTag("DeviceSettingDescription", 41995, 7), new ExifTag("SubjectDistanceRange", 41996, 3), new ExifTag("ImageUniqueID", 42016, 2), new ExifTag("CameraOwnerName", 42032, 2), new ExifTag("BodySerialNumber", 42033, 2), new ExifTag("LensSpecification", 42034, 5), new ExifTag("LensMake", 42035, 2), new ExifTag("LensModel", 42036, 2), new ExifTag("Gamma", 42240, 5), new ExifTag("DNGVersion", 50706, 1), new ExifTag("DefaultCropSize", 50720, 3, 4)};

    /* renamed from: G */
    public static final ExifTag[] f4032G = {new ExifTag("GPSVersionID", 0, 1), new ExifTag("GPSLatitudeRef", 1, 2), new ExifTag("GPSLatitude", 2, 5), new ExifTag("GPSLongitudeRef", 3, 2), new ExifTag("GPSLongitude", 4, 5), new ExifTag("GPSAltitudeRef", 5, 1), new ExifTag("GPSAltitude", 6, 5), new ExifTag("GPSTimeStamp", 7, 5), new ExifTag("GPSSatellites", 8, 2), new ExifTag("GPSStatus", 9, 2), new ExifTag("GPSMeasureMode", 10, 2), new ExifTag("GPSDOP", 11, 5), new ExifTag("GPSSpeedRef", 12, 2), new ExifTag("GPSSpeed", 13, 5), new ExifTag("GPSTrackRef", 14, 2), new ExifTag("GPSTrack", 15, 5), new ExifTag("GPSImgDirectionRef", 16, 2), new ExifTag("GPSImgDirection", 17, 5), new ExifTag("GPSMapDatum", 18, 2), new ExifTag("GPSDestLatitudeRef", 19, 2), new ExifTag("GPSDestLatitude", 20, 5), new ExifTag("GPSDestLongitudeRef", 21, 2), new ExifTag("GPSDestLongitude", 22, 5), new ExifTag("GPSDestBearingRef", 23, 2), new ExifTag("GPSDestBearing", 24, 5), new ExifTag("GPSDestDistanceRef", 25, 2), new ExifTag("GPSDestDistance", 26, 5), new ExifTag("GPSProcessingMethod", 27, 7), new ExifTag("GPSAreaInformation", 28, 7), new ExifTag("GPSDateStamp", 29, 2), new ExifTag("GPSDifferential", 30, 3), new ExifTag("GPSHPositioningError", 31, 5)};

    /* renamed from: H */
    public static final ExifTag[] f4033H = {new ExifTag("InteroperabilityIndex", 1, 2)};

    /* renamed from: I */
    public static final ExifTag[] f4034I = {new ExifTag("NewSubfileType", 254, 4), new ExifTag("SubfileType", 255, 4), new ExifTag("ThumbnailImageWidth", 256, 3, 4), new ExifTag("ThumbnailImageLength", 257, 3, 4), new ExifTag("BitsPerSample", 258, 3), new ExifTag("Compression", 259, 3), new ExifTag("PhotometricInterpretation", 262, 3), new ExifTag("ImageDescription", 270, 2), new ExifTag("Make", 271, 2), new ExifTag("Model", 272, 2), new ExifTag("StripOffsets", 273, 3, 4), new ExifTag("ThumbnailOrientation", 274, 3), new ExifTag("SamplesPerPixel", 277, 3), new ExifTag("RowsPerStrip", 278, 3, 4), new ExifTag("StripByteCounts", 279, 3, 4), new ExifTag("XResolution", 282, 5), new ExifTag("YResolution", 283, 5), new ExifTag("PlanarConfiguration", 284, 3), new ExifTag("ResolutionUnit", 296, 3), new ExifTag("TransferFunction", 301, 3), new ExifTag("Software", 305, 2), new ExifTag("DateTime", TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, 2), new ExifTag("Artist", 315, 2), new ExifTag("WhitePoint", TbsListener.ErrorCode.ERROR_QBSDK_INIT_ISSUPPORT, 5), new ExifTag("PrimaryChromaticities", TbsListener.ErrorCode.ERROR_QBSDK_INIT_CANLOADX5, 5), new ExifTag("SubIFDPointer", TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, 4), new ExifTag("JPEGInterchangeFormat", 513, 4), new ExifTag("JPEGInterchangeFormatLength", 514, 4), new ExifTag("YCbCrCoefficients", 529, 5), new ExifTag("YCbCrSubSampling", 530, 3), new ExifTag("YCbCrPositioning", 531, 3), new ExifTag("ReferenceBlackWhite", 532, 5), new ExifTag("Copyright", 33432, 2), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("DNGVersion", 50706, 1), new ExifTag("DefaultCropSize", 50720, 3, 4)};

    /* renamed from: J */
    public static final ExifTag f4035J = new ExifTag("StripOffsets", 273, 3);

    /* renamed from: K */
    public static final ExifTag[] f4036K = {new ExifTag("ThumbnailImage", 256, 7), new ExifTag("CameraSettingsIFDPointer", 8224, 4), new ExifTag("ImageProcessingIFDPointer", 8256, 4)};

    /* renamed from: L */
    public static final ExifTag[] f4037L = {new ExifTag("PreviewImageStart", 257, 4), new ExifTag("PreviewImageLength", 258, 4)};

    /* renamed from: M */
    public static final ExifTag[] f4038M = {new ExifTag("AspectFrame", 4371, 3)};

    /* renamed from: N */
    public static final ExifTag[] f4039N = {new ExifTag("ColorSpace", 55, 3)};

    /* renamed from: P */
    public static final ExifTag[] f4041P = {new ExifTag("SubIFDPointer", TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, 4), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("InteroperabilityIFDPointer", 40965, 4), new ExifTag("CameraSettingsIFDPointer", 8224, 1), new ExifTag("ImageProcessingIFDPointer", 8256, 1)};

    /* renamed from: Q */
    public static final ExifTag f4042Q = new ExifTag("JPEGInterchangeFormat", 513, 4);

    /* renamed from: R */
    public static final ExifTag f4043R = new ExifTag("JPEGInterchangeFormatLength", 514, 4);

    /* renamed from: U */
    public static final HashSet<String> f4046U = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));

    /* renamed from: V */
    public static final HashMap<Integer, Integer> f4047V = new HashMap<>();

    /* renamed from: W */
    public static final Charset f4048W = Charset.forName("US-ASCII");

    /* renamed from: X */
    public static final byte[] f4049X = "Exif\u0000\u0000".getBytes(f4048W);

    /* renamed from: Y */
    public static final byte[] f4050Y = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(f4048W);

    /* renamed from: A */
    public static SimpleDateFormat f4026A = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ByteOrderedDataInputStream extends InputStream implements DataInput {

        /* renamed from: a */
        public static final ByteOrder f4103a = ByteOrder.LITTLE_ENDIAN;

        /* renamed from: b */
        public static final ByteOrder f4104b = ByteOrder.BIG_ENDIAN;

        /* renamed from: c */
        public DataInputStream f4105c;

        /* renamed from: d */
        public ByteOrder f4106d;

        /* renamed from: e */
        public final int f4107e;

        /* renamed from: f */
        public int f4108f;

        public ByteOrderedDataInputStream(InputStream inputStream) throws IOException {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        /* renamed from: a */
        public void m38883a(ByteOrder byteOrder) {
            this.f4106d = byteOrder;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.f4105c.available();
        }

        /* renamed from: b */
        public int m38882b() {
            return this.f4108f;
        }

        /* renamed from: c */
        public long m38881c() throws IOException {
            return readInt() & 4294967295L;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.f4108f++;
            return this.f4105c.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.f4108f++;
            return this.f4105c.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f4108f++;
            if (this.f4108f <= this.f4107e) {
                int read = this.f4105c.read();
                if (read >= 0) {
                    return (byte) read;
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.f4108f += 2;
            return this.f4105c.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) throws IOException {
            this.f4108f += i2;
            if (this.f4108f > this.f4107e) {
                throw new EOFException();
            } else if (this.f4105c.read(bArr, i, i2) != i2) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f4108f += 4;
            if (this.f4108f <= this.f4107e) {
                int read = this.f4105c.read();
                int read2 = this.f4105c.read();
                int read3 = this.f4105c.read();
                int read4 = this.f4105c.read();
                if ((read | read2 | read3 | read4) >= 0) {
                    ByteOrder byteOrder = this.f4106d;
                    if (byteOrder == f4103a) {
                        return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                    }
                    if (byteOrder == f4104b) {
                        return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
                    }
                    throw new IOException("Invalid byte order: " + this.f4106d);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f4108f += 8;
            if (this.f4108f <= this.f4107e) {
                int read = this.f4105c.read();
                int read2 = this.f4105c.read();
                int read3 = this.f4105c.read();
                int read4 = this.f4105c.read();
                int read5 = this.f4105c.read();
                int read6 = this.f4105c.read();
                int read7 = this.f4105c.read();
                int read8 = this.f4105c.read();
                if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
                    ByteOrder byteOrder = this.f4106d;
                    if (byteOrder == f4103a) {
                        return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                    }
                    if (byteOrder == f4104b) {
                        return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
                    }
                    throw new IOException("Invalid byte order: " + this.f4106d);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.f4108f += 2;
            if (this.f4108f <= this.f4107e) {
                int read = this.f4105c.read();
                int read2 = this.f4105c.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.f4106d;
                    if (byteOrder == f4103a) {
                        return (short) ((read2 << 8) + read);
                    }
                    if (byteOrder == f4104b) {
                        return (short) ((read << 8) + read2);
                    }
                    throw new IOException("Invalid byte order: " + this.f4106d);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.f4108f += 2;
            return this.f4105c.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.f4108f++;
            return this.f4105c.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f4108f += 2;
            if (this.f4108f <= this.f4107e) {
                int read = this.f4105c.read();
                int read2 = this.f4105c.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.f4106d;
                    if (byteOrder == f4103a) {
                        return (read2 << 8) + read;
                    }
                    if (byteOrder == f4104b) {
                        return (read << 8) + read2;
                    }
                    throw new IOException("Invalid byte order: " + this.f4106d);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) throws IOException {
            int min = Math.min(i, this.f4107e - this.f4108f);
            int i2 = 0;
            while (i2 < min) {
                i2 += this.f4105c.skipBytes(min - i2);
            }
            this.f4108f += i2;
            return i2;
        }

        public ByteOrderedDataInputStream(InputStream inputStream, ByteOrder byteOrder) throws IOException {
            this.f4106d = ByteOrder.BIG_ENDIAN;
            this.f4105c = new DataInputStream(inputStream);
            this.f4107e = this.f4105c.available();
            this.f4108f = 0;
            this.f4105c.mark(this.f4107e);
            this.f4106d = byteOrder;
        }

        /* renamed from: a */
        public void m38884a(long j) throws IOException {
            int i = this.f4108f;
            if (i > j) {
                this.f4108f = 0;
                this.f4105c.reset();
                this.f4105c.mark(this.f4107e);
            } else {
                j -= i;
            }
            int i2 = (int) j;
            if (skipBytes(i2) != i2) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int read = this.f4105c.read(bArr, i, i2);
            this.f4108f += read;
            return read;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f4108f += bArr.length;
            if (this.f4108f > this.f4107e) {
                throw new EOFException();
            } else if (this.f4105c.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        /* renamed from: a */
        public int m38885a() {
            return this.f4107e;
        }

        public ByteOrderedDataInputStream(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr));
        }
    }

    /* loaded from: classes.dex */
    private static class ByteOrderedDataOutputStream extends FilterOutputStream {

        /* renamed from: a */
        public final OutputStream f4109a;

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f4109a.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.f4109a.write(bArr, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ExifAttribute {

        /* renamed from: a */
        public final int f4110a;

        /* renamed from: b */
        public final int f4111b;

        /* renamed from: c */
        public final long f4112c;

        /* renamed from: d */
        public final byte[] f4113d;

        public ExifAttribute(int i, int i2, byte[] bArr) {
            this(i, i2, -1L, bArr);
        }

        /* renamed from: a */
        public static ExifAttribute m38875a(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f4028C[3] * iArr.length]);
            wrap.order(byteOrder);
            for (int i : iArr) {
                wrap.putShort((short) i);
            }
            return new ExifAttribute(3, iArr.length, wrap.array());
        }

        /* renamed from: b */
        public int m38872b(ByteOrder byteOrder) {
            Object d = m38870d(byteOrder);
            if (d == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            } else if (d instanceof String) {
                return Integer.parseInt((String) d);
            } else {
                if (d instanceof long[]) {
                    long[] jArr = (long[]) d;
                    if (jArr.length == 1) {
                        return (int) jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (d instanceof int[]) {
                    int[] iArr = (int[]) d;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else {
                    throw new NumberFormatException("Couldn't find a integer value");
                }
            }
        }

        /* renamed from: c */
        public String m38871c(ByteOrder byteOrder) {
            Object d = m38870d(byteOrder);
            if (d == null) {
                return null;
            }
            if (d instanceof String) {
                return (String) d;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (d instanceof long[]) {
                long[] jArr = (long[]) d;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (d instanceof int[]) {
                int[] iArr = (int[]) d;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (d instanceof double[]) {
                double[] dArr = (double[]) d;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (!(d instanceof Rational[])) {
                return null;
            } else {
                Rational[] rationalArr = (Rational[]) d;
                while (i < rationalArr.length) {
                    sb.append(rationalArr[i].f4118a);
                    sb.append('/');
                    sb.append(rationalArr[i].f4119b);
                    i++;
                    if (i != rationalArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:149:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object m38870d(java.nio.ByteOrder r11) {
            /*
                Method dump skipped, instructions count: 464
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.ExifAttribute.m38870d(java.nio.ByteOrder):java.lang.Object");
        }

        public String toString() {
            return "(" + ExifInterface.f4027B[this.f4110a] + ", data length:" + this.f4113d.length + ")";
        }

        public ExifAttribute(int i, int i2, long j, byte[] bArr) {
            this.f4110a = i;
            this.f4111b = i2;
            this.f4112c = j;
            this.f4113d = bArr;
        }

        /* renamed from: a */
        public static ExifAttribute m38880a(int i, ByteOrder byteOrder) {
            return m38875a(new int[]{i}, byteOrder);
        }

        /* renamed from: a */
        public static ExifAttribute m38874a(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f4028C[4] * jArr.length]);
            wrap.order(byteOrder);
            for (long j : jArr) {
                wrap.putInt((int) j);
            }
            return new ExifAttribute(4, jArr.length, wrap.array());
        }

        /* renamed from: a */
        public static ExifAttribute m38879a(long j, ByteOrder byteOrder) {
            return m38874a(new long[]{j}, byteOrder);
        }

        /* renamed from: a */
        public static ExifAttribute m38877a(String str) {
            byte[] bytes = (str + (char) 0).getBytes(ExifInterface.f4048W);
            return new ExifAttribute(2, bytes.length, bytes);
        }

        /* renamed from: a */
        public static ExifAttribute m38873a(Rational[] rationalArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f4028C[5] * rationalArr.length]);
            wrap.order(byteOrder);
            for (Rational rational : rationalArr) {
                wrap.putInt((int) rational.f4118a);
                wrap.putInt((int) rational.f4119b);
            }
            return new ExifAttribute(5, rationalArr.length, wrap.array());
        }

        /* renamed from: a */
        public static ExifAttribute m38878a(Rational rational, ByteOrder byteOrder) {
            return m38873a(new Rational[]{rational}, byteOrder);
        }

        /* renamed from: a */
        public double m38876a(ByteOrder byteOrder) {
            Object d = m38870d(byteOrder);
            if (d == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            } else if (d instanceof String) {
                return Double.parseDouble((String) d);
            } else {
                if (d instanceof long[]) {
                    long[] jArr = (long[]) d;
                    if (jArr.length == 1) {
                        return jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (d instanceof int[]) {
                    int[] iArr = (int[]) d;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (d instanceof double[]) {
                    double[] dArr = (double[]) d;
                    if (dArr.length == 1) {
                        return dArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (d instanceof Rational[]) {
                    Rational[] rationalArr = (Rational[]) d;
                    if (rationalArr.length == 1) {
                        return rationalArr[0].m38868a();
                    }
                    throw new NumberFormatException("There are more than one component");
                } else {
                    throw new NumberFormatException("Couldn't find a double value");
                }
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ExifStreamType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface IfdType {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Rational {

        /* renamed from: a */
        public final long f4118a;

        /* renamed from: b */
        public final long f4119b;

        public Rational(long j, long j2) {
            if (j2 == 0) {
                this.f4118a = 0L;
                this.f4119b = 1L;
                return;
            }
            this.f4118a = j;
            this.f4119b = j2;
        }

        /* renamed from: a */
        public double m38868a() {
            return this.f4118a / this.f4119b;
        }

        public String toString() {
            return this.f4118a + "/" + this.f4119b;
        }
    }

    static {
        ExifTag[] exifTagArr;
        ExifTag[] exifTagArr2 = f4030E;
        f4040O = new ExifTag[][]{exifTagArr2, f4031F, f4032G, f4033H, f4034I, exifTagArr2, f4036K, f4037L, f4038M, f4039N};
        ExifTag[][] exifTagArr3 = f4040O;
        f4044S = new HashMap[exifTagArr3.length];
        f4045T = new HashMap[exifTagArr3.length];
        f4026A.setTimeZone(TimeZone.getTimeZone("UTC"));
        for (int i = 0; i < f4040O.length; i++) {
            f4044S[i] = new HashMap<>();
            f4045T[i] = new HashMap<>();
            for (ExifTag exifTag : f4040O[i]) {
                f4044S[i].put(Integer.valueOf(exifTag.f4114a), exifTag);
                f4045T[i].put(exifTag.f4115b, exifTag);
            }
        }
        f4047V.put(Integer.valueOf(f4041P[0].f4114a), 5);
        f4047V.put(Integer.valueOf(f4041P[1].f4114a), 1);
        f4047V.put(Integer.valueOf(f4041P[2].f4114a), 2);
        f4047V.put(Integer.valueOf(f4041P[3].f4114a), 3);
        f4047V.put(Integer.valueOf(f4041P[4].f4114a), 7);
        f4047V.put(Integer.valueOf(f4041P[5].f4114a), 8);
        f4051Z = Pattern.compile(".*[1-9].*");
        f4053aa = Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
    }

    public ExifInterface(@NonNull InputStream inputStream) throws IOException {
        this(inputStream, false);
    }

    /* renamed from: c */
    public static boolean m38899c(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = f4059g;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    @Nullable
    /* renamed from: a */
    public String m38916a(@NonNull String str) {
        if (str != null) {
            ExifAttribute b = m38905b(str);
            if (b != null) {
                if (!f4046U.contains(str)) {
                    return b.m38871c(this.f4086ia);
                }
                if (str.equals("GPSTimeStamp")) {
                    int i = b.f4110a;
                    if (i == 5 || i == 10) {
                        Rational[] rationalArr = (Rational[]) b.m38870d(this.f4086ia);
                        if (rationalArr != null && rationalArr.length == 3) {
                            return String.format("%02d:%02d:%02d", Integer.valueOf((int) (((float) rationalArr[0].f4118a) / ((float) rationalArr[0].f4119b))), Integer.valueOf((int) (((float) rationalArr[1].f4118a) / ((float) rationalArr[1].f4119b))), Integer.valueOf((int) (((float) rationalArr[2].f4118a) / ((float) rationalArr[2].f4119b))));
                        }
                        Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(rationalArr));
                        return null;
                    }
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + b.f4110a);
                    return null;
                }
                try {
                    return Double.toString(b.m38876a(this.f4086ia));
                } catch (NumberFormatException unused) {
                }
            }
            return null;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    @Nullable
    /* renamed from: b */
    public final ExifAttribute m38905b(@NonNull String str) {
        if (str != null) {
            if ("ISOSpeedRatings".equals(str)) {
                if (f4052a) {
                    Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
                }
                str = "PhotographicSensitivity";
            }
            for (int i = 0; i < f4040O.length; i++) {
                ExifAttribute exifAttribute = this.f4084ga[i].get(str);
                if (exifAttribute != null) {
                    return exifAttribute;
                }
            }
            return null;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    /* renamed from: d */
    public final boolean m38896d(byte[] bArr) throws IOException {
        ByteOrderedDataInputStream byteOrderedDataInputStream;
        Throwable th;
        boolean z = false;
        try {
            byteOrderedDataInputStream = new ByteOrderedDataInputStream(bArr);
        } catch (Exception unused) {
            byteOrderedDataInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            byteOrderedDataInputStream = null;
        }
        try {
            this.f4086ia = m38887i(byteOrderedDataInputStream);
            byteOrderedDataInputStream.m38883a(this.f4086ia);
            short readShort = byteOrderedDataInputStream.readShort();
            if (readShort == 20306 || readShort == 21330) {
                z = true;
            }
            byteOrderedDataInputStream.close();
            return z;
        } catch (Exception unused2) {
            if (byteOrderedDataInputStream != null) {
                byteOrderedDataInputStream.close();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            if (byteOrderedDataInputStream != null) {
                byteOrderedDataInputStream.close();
            }
            throw th;
        }
    }

    /* renamed from: e */
    public final boolean m38894e(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = f4065m;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    /* renamed from: f */
    public final boolean m38892f(byte[] bArr) throws IOException {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i = 0; i < bytes.length; i++) {
            if (bArr[i] != bytes[i]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public final boolean m38890g(byte[] bArr) throws IOException {
        ByteOrderedDataInputStream byteOrderedDataInputStream;
        Throwable th;
        boolean z = false;
        try {
            byteOrderedDataInputStream = new ByteOrderedDataInputStream(bArr);
        } catch (Exception unused) {
            byteOrderedDataInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            byteOrderedDataInputStream = null;
        }
        try {
            this.f4086ia = m38887i(byteOrderedDataInputStream);
            byteOrderedDataInputStream.m38883a(this.f4086ia);
            if (byteOrderedDataInputStream.readShort() == 85) {
                z = true;
            }
            byteOrderedDataInputStream.close();
            return z;
        } catch (Exception unused2) {
            if (byteOrderedDataInputStream != null) {
                byteOrderedDataInputStream.close();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            if (byteOrderedDataInputStream != null) {
                byteOrderedDataInputStream.close();
            }
            throw th;
        }
    }

    /* renamed from: h */
    public final boolean m38888h(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = f4069q;
            if (i >= bArr2.length) {
                int i2 = 0;
                while (true) {
                    byte[] bArr3 = f4070r;
                    if (i2 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f4069q.length + i2 + 4] != bArr3[i2]) {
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

    /* renamed from: i */
    public final ByteOrder m38887i(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        short readShort = byteOrderedDataInputStream.readShort();
        if (readShort == 18761) {
            if (f4052a) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        } else if (readShort == 19789) {
            if (f4052a) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        } else {
            throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
        }
    }

    /* renamed from: j */
    public final void m38886j(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        HashMap<String, ExifAttribute> hashMap = this.f4084ga[4];
        ExifAttribute exifAttribute = hashMap.get("Compression");
        if (exifAttribute != null) {
            this.f4093pa = exifAttribute.m38872b(this.f4086ia);
            int i = this.f4093pa;
            if (i != 1) {
                if (i == 6) {
                    m38921a(byteOrderedDataInputStream, hashMap);
                    return;
                } else if (i != 7) {
                    return;
                }
            }
            if (m38914a((HashMap) hashMap)) {
                m38907b(byteOrderedDataInputStream, hashMap);
                return;
            }
            return;
        }
        this.f4093pa = 6;
        m38921a(byteOrderedDataInputStream, hashMap);
    }

    public ExifInterface(@NonNull InputStream inputStream, boolean z) throws IOException {
        ExifTag[][] exifTagArr = f4040O;
        this.f4084ga = new HashMap[exifTagArr.length];
        this.f4085ha = new HashSet(exifTagArr.length);
        this.f4086ia = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f4079ba = null;
            if (z) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, TbsReaderView.ReaderCallback.GET_BAR_ANIMATING);
                if (!m38906b(bufferedInputStream)) {
                    Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
                    return;
                }
                this.f4083fa = true;
                this.f4081da = null;
                this.f4080ca = null;
                inputStream = bufferedInputStream;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f4081da = (AssetManager.AssetInputStream) inputStream;
                this.f4080ca = null;
            } else {
                if (inputStream instanceof FileInputStream) {
                    FileInputStream fileInputStream = (FileInputStream) inputStream;
                    if (m38919a(fileInputStream.getFD())) {
                        this.f4081da = null;
                        this.f4080ca = fileInputStream.getFD();
                    }
                }
                this.f4081da = null;
                this.f4080ca = null;
            }
            m38918a(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }

    /* renamed from: c */
    public final void m38901c(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        if (f4052a) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + byteOrderedDataInputStream);
        }
        byteOrderedDataInputStream.m38883a(ByteOrder.BIG_ENDIAN);
        byteOrderedDataInputStream.skipBytes(f4065m.length);
        int length = f4065m.length + 0;
        while (true) {
            try {
                int readInt = byteOrderedDataInputStream.readInt();
                int i = length + 4;
                byte[] bArr = new byte[4];
                if (byteOrderedDataInputStream.read(bArr) == bArr.length) {
                    int i2 = i + 4;
                    if (i2 == 16 && !Arrays.equals(bArr, f4067o)) {
                        throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                    }
                    if (!Arrays.equals(bArr, f4068p)) {
                        if (Arrays.equals(bArr, f4066n)) {
                            byte[] bArr2 = new byte[readInt];
                            if (byteOrderedDataInputStream.read(bArr2) == readInt) {
                                int readInt2 = byteOrderedDataInputStream.readInt();
                                CRC32 crc32 = new CRC32();
                                crc32.update(bArr);
                                crc32.update(bArr2);
                                if (((int) crc32.getValue()) == readInt2) {
                                    this.f4094qa = i2;
                                    m38912a(bArr2, 0);
                                    m38902c();
                                    return;
                                }
                                throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                            }
                            throw new IOException("Failed to read given length for given PNG chunk type: " + m38913a(bArr));
                        }
                        int i3 = readInt + 4;
                        byteOrderedDataInputStream.skipBytes(i3);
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

    /* renamed from: e */
    public final void m38895e(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        ExifAttribute exifAttribute;
        m38923a(byteOrderedDataInputStream, byteOrderedDataInputStream.available());
        m38908b(byteOrderedDataInputStream, 0);
        m38897d(byteOrderedDataInputStream, 0);
        m38897d(byteOrderedDataInputStream, 5);
        m38897d(byteOrderedDataInputStream, 4);
        m38902c();
        if (this.f4082ea == 8 && (exifAttribute = this.f4084ga[1].get("MakerNote")) != null) {
            ByteOrderedDataInputStream byteOrderedDataInputStream2 = new ByteOrderedDataInputStream(exifAttribute.f4113d);
            byteOrderedDataInputStream2.m38883a(this.f4086ia);
            byteOrderedDataInputStream2.m38884a(6L);
            m38908b(byteOrderedDataInputStream2, 9);
            ExifAttribute exifAttribute2 = this.f4084ga[9].get("ColorSpace");
            if (exifAttribute2 != null) {
                this.f4084ga[1].put("ColorSpace", exifAttribute2);
            }
        }
    }

    /* renamed from: f */
    public final void m38893f(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        m38895e(byteOrderedDataInputStream);
        if (this.f4084ga[0].get("JpgFromRaw") != null) {
            m38922a(byteOrderedDataInputStream, this.f4098ua, 5);
        }
        ExifAttribute exifAttribute = this.f4084ga[0].get("ISO");
        ExifAttribute exifAttribute2 = this.f4084ga[1].get("PhotographicSensitivity");
        if (exifAttribute != null && exifAttribute2 == null) {
            this.f4084ga[1].put("PhotographicSensitivity", exifAttribute);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ExifTag {

        /* renamed from: a */
        public final int f4114a;

        /* renamed from: b */
        public final String f4115b;

        /* renamed from: c */
        public final int f4116c;

        /* renamed from: d */
        public final int f4117d;

        public ExifTag(String str, int i, int i2) {
            this.f4115b = str;
            this.f4114a = i;
            this.f4116c = i2;
            this.f4117d = -1;
        }

        /* renamed from: a */
        public boolean m38869a(int i) {
            int i2;
            int i3 = this.f4116c;
            if (i3 == 7 || i == 7 || i3 == i || (i2 = this.f4117d) == i) {
                return true;
            }
            if ((i3 == 4 || i2 == 4) && i == 3) {
                return true;
            }
            if ((this.f4116c == 9 || this.f4117d == 9) && i == 8) {
                return true;
            }
            return (this.f4116c == 12 || this.f4117d == 12) && i == 11;
        }

        public ExifTag(String str, int i, int i2, int i3) {
            this.f4115b = str;
            this.f4114a = i;
            this.f4116c = i2;
            this.f4117d = i3;
        }
    }

    /* renamed from: h */
    public final void m38889h(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        if (f4052a) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + byteOrderedDataInputStream);
        }
        byteOrderedDataInputStream.m38883a(ByteOrder.LITTLE_ENDIAN);
        byteOrderedDataInputStream.skipBytes(f4069q.length);
        int readInt = byteOrderedDataInputStream.readInt() + 8;
        int skipBytes = byteOrderedDataInputStream.skipBytes(f4070r.length) + 8;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                if (byteOrderedDataInputStream.read(bArr) == bArr.length) {
                    int readInt2 = byteOrderedDataInputStream.readInt();
                    int i = skipBytes + 4 + 4;
                    if (Arrays.equals(f4071s, bArr)) {
                        byte[] bArr2 = new byte[readInt2];
                        if (byteOrderedDataInputStream.read(bArr2) == readInt2) {
                            this.f4094qa = i;
                            m38912a(bArr2, 0);
                            this.f4094qa = i;
                            return;
                        }
                        throw new IOException("Failed to read given length for given PNG chunk type: " + m38913a(bArr));
                    }
                    if (readInt2 % 2 == 1) {
                        readInt2++;
                    }
                    int i2 = i + readInt2;
                    if (i2 != readInt) {
                        if (i2 <= readInt) {
                            int skipBytes2 = byteOrderedDataInputStream.skipBytes(readInt2);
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

    /* renamed from: b */
    public final void m38910b() {
        for (int i = 0; i < this.f4084ga.length; i++) {
            Log.d("ExifInterface", "The size of tag group[" + i + "]: " + this.f4084ga[i].size());
            for (Map.Entry<String, ExifAttribute> entry : this.f4084ga[i].entrySet()) {
                ExifAttribute value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.m38871c(this.f4086ia) + "'");
            }
        }
    }

    /* renamed from: d */
    public final void m38898d(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        byteOrderedDataInputStream.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byteOrderedDataInputStream.read(bArr);
        byteOrderedDataInputStream.skipBytes(4);
        byteOrderedDataInputStream.read(bArr2);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        m38922a(byteOrderedDataInputStream, i, 5);
        byteOrderedDataInputStream.m38884a(i2);
        byteOrderedDataInputStream.m38883a(ByteOrder.BIG_ENDIAN);
        int readInt = byteOrderedDataInputStream.readInt();
        if (f4052a) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i3 = 0; i3 < readInt; i3++) {
            int readUnsignedShort = byteOrderedDataInputStream.readUnsignedShort();
            int readUnsignedShort2 = byteOrderedDataInputStream.readUnsignedShort();
            if (readUnsignedShort == f4035J.f4114a) {
                short readShort = byteOrderedDataInputStream.readShort();
                short readShort2 = byteOrderedDataInputStream.readShort();
                ExifAttribute a = ExifAttribute.m38880a((int) readShort, this.f4086ia);
                ExifAttribute a2 = ExifAttribute.m38880a((int) readShort2, this.f4086ia);
                this.f4084ga[0].put("ImageLength", a);
                this.f4084ga[0].put("ImageWidth", a2);
                if (f4052a) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                    return;
                }
                return;
            }
            byteOrderedDataInputStream.skipBytes(readUnsignedShort2);
        }
    }

    /* renamed from: g */
    public final void m38891g(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        byteOrderedDataInputStream.skipBytes(f4049X.length);
        byte[] bArr = new byte[byteOrderedDataInputStream.available()];
        byteOrderedDataInputStream.readFully(bArr);
        this.f4094qa = f4049X.length;
        m38912a(bArr, 0);
    }

    /* renamed from: b */
    public final boolean m38903b(byte[] bArr) throws IOException {
        Throwable th;
        ByteOrderedDataInputStream byteOrderedDataInputStream;
        Exception e;
        long readInt;
        byte[] bArr2;
        ByteOrderedDataInputStream byteOrderedDataInputStream2 = null;
        try {
            try {
                byteOrderedDataInputStream = new ByteOrderedDataInputStream(bArr);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            byteOrderedDataInputStream = byteOrderedDataInputStream2;
        }
        try {
            readInt = byteOrderedDataInputStream.readInt();
            bArr2 = new byte[4];
            byteOrderedDataInputStream.read(bArr2);
        } catch (Exception e3) {
            e = e3;
            byteOrderedDataInputStream2 = byteOrderedDataInputStream;
            if (f4052a) {
                Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
            }
            if (byteOrderedDataInputStream2 != null) {
                byteOrderedDataInputStream2.close();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            if (byteOrderedDataInputStream != null) {
                byteOrderedDataInputStream.close();
            }
            throw th;
        }
        if (!Arrays.equals(bArr2, f4060h)) {
            byteOrderedDataInputStream.close();
            return false;
        }
        long j = 16;
        if (readInt == 1) {
            readInt = byteOrderedDataInputStream.readLong();
            if (readInt < 16) {
                byteOrderedDataInputStream.close();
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
            byteOrderedDataInputStream.close();
            return false;
        }
        byte[] bArr3 = new byte[4];
        boolean z = false;
        boolean z2 = false;
        for (long j3 = 0; j3 < j2 / 4; j3++) {
            if (byteOrderedDataInputStream.read(bArr3) != bArr3.length) {
                byteOrderedDataInputStream.close();
                return false;
            }
            if (j3 != 1) {
                if (Arrays.equals(bArr3, f4061i)) {
                    z = true;
                } else if (Arrays.equals(bArr3, f4062j)) {
                    z2 = true;
                }
                if (z && z2) {
                    byteOrderedDataInputStream.close();
                    return true;
                }
            }
        }
        byteOrderedDataInputStream.close();
        return false;
    }

    /* renamed from: a */
    public int m38915a(@NonNull String str, int i) {
        if (str != null) {
            ExifAttribute b = m38905b(str);
            if (b == null) {
                return i;
            }
            try {
                return b.m38872b(this.f4086ia);
            } catch (NumberFormatException unused) {
                return i;
            }
        } else {
            throw new NullPointerException("tag shouldn't be null");
        }
    }

    /* renamed from: a */
    public final void m38918a(@NonNull InputStream inputStream) {
        if (inputStream != null) {
            for (int i = 0; i < f4040O.length; i++) {
                try {
                    try {
                        this.f4084ga[i] = new HashMap<>();
                    } catch (IOException e) {
                        this.f4099va = false;
                        if (f4052a) {
                            Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                        }
                        m38926a();
                        if (!f4052a) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    m38926a();
                    if (f4052a) {
                        m38910b();
                    }
                    throw th;
                }
            }
            if (!this.f4083fa) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, TbsReaderView.ReaderCallback.GET_BAR_ANIMATING);
                this.f4082ea = m38920a(bufferedInputStream);
                inputStream = bufferedInputStream;
            }
            ByteOrderedDataInputStream byteOrderedDataInputStream = new ByteOrderedDataInputStream(inputStream);
            if (!this.f4083fa) {
                switch (this.f4082ea) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 11:
                        m38895e(byteOrderedDataInputStream);
                        break;
                    case 4:
                        m38922a(byteOrderedDataInputStream, 0, 0);
                        break;
                    case 7:
                        m38909b(byteOrderedDataInputStream);
                        break;
                    case 9:
                        m38898d(byteOrderedDataInputStream);
                        break;
                    case 10:
                        m38893f(byteOrderedDataInputStream);
                        break;
                    case 12:
                        m38924a(byteOrderedDataInputStream);
                        break;
                    case 13:
                        m38901c(byteOrderedDataInputStream);
                        break;
                    case 14:
                        m38889h(byteOrderedDataInputStream);
                        break;
                }
            } else {
                m38891g(byteOrderedDataInputStream);
            }
            m38886j(byteOrderedDataInputStream);
            this.f4099va = true;
            m38926a();
            if (!f4052a) {
                return;
            }
            m38910b();
            return;
        }
        throw new NullPointerException("inputstream shouldn't be null");
    }

    /* renamed from: c */
    public final void m38900c(ByteOrderedDataInputStream byteOrderedDataInputStream, int i) throws IOException {
        ExifAttribute exifAttribute;
        ExifAttribute exifAttribute2 = this.f4084ga[i].get("ImageLength");
        ExifAttribute exifAttribute3 = this.f4084ga[i].get("ImageWidth");
        if ((exifAttribute2 == null || exifAttribute3 == null) && (exifAttribute = this.f4084ga[i].get("JPEGInterchangeFormat")) != null) {
            m38922a(byteOrderedDataInputStream, exifAttribute.m38872b(this.f4086ia), i);
        }
    }

    /* renamed from: b */
    public static boolean m38906b(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(f4049X.length);
        byte[] bArr = new byte[f4049X.length];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i = 0;
        while (true) {
            byte[] bArr2 = f4049X;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    /* renamed from: d */
    public final void m38897d(ByteOrderedDataInputStream byteOrderedDataInputStream, int i) throws IOException {
        ExifAttribute exifAttribute;
        ExifAttribute exifAttribute2;
        ExifAttribute exifAttribute3 = this.f4084ga[i].get("DefaultCropSize");
        ExifAttribute exifAttribute4 = this.f4084ga[i].get("SensorTopBorder");
        ExifAttribute exifAttribute5 = this.f4084ga[i].get("SensorLeftBorder");
        ExifAttribute exifAttribute6 = this.f4084ga[i].get("SensorBottomBorder");
        ExifAttribute exifAttribute7 = this.f4084ga[i].get("SensorRightBorder");
        if (exifAttribute3 != null) {
            if (exifAttribute3.f4110a == 5) {
                Rational[] rationalArr = (Rational[]) exifAttribute3.m38870d(this.f4086ia);
                if (rationalArr == null || rationalArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(rationalArr));
                    return;
                }
                exifAttribute2 = ExifAttribute.m38878a(rationalArr[0], this.f4086ia);
                exifAttribute = ExifAttribute.m38878a(rationalArr[1], this.f4086ia);
            } else {
                int[] iArr = (int[]) exifAttribute3.m38870d(this.f4086ia);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                exifAttribute2 = ExifAttribute.m38880a(iArr[0], this.f4086ia);
                exifAttribute = ExifAttribute.m38880a(iArr[1], this.f4086ia);
            }
            this.f4084ga[i].put("ImageWidth", exifAttribute2);
            this.f4084ga[i].put("ImageLength", exifAttribute);
        } else if (exifAttribute4 == null || exifAttribute5 == null || exifAttribute6 == null || exifAttribute7 == null) {
            m38900c(byteOrderedDataInputStream, i);
        } else {
            int b = exifAttribute4.m38872b(this.f4086ia);
            int b2 = exifAttribute6.m38872b(this.f4086ia);
            int b3 = exifAttribute7.m38872b(this.f4086ia);
            int b4 = exifAttribute5.m38872b(this.f4086ia);
            if (b2 > b && b3 > b4) {
                ExifAttribute a = ExifAttribute.m38880a(b2 - b, this.f4086ia);
                ExifAttribute a2 = ExifAttribute.m38880a(b3 - b4, this.f4086ia);
                this.f4084ga[i].put("ImageLength", a);
                this.f4084ga[i].put("ImageWidth", a2);
            }
        }
    }

    /* renamed from: c */
    public final void m38902c() throws IOException {
        m38925a(0, 5);
        m38925a(0, 4);
        m38925a(5, 4);
        ExifAttribute exifAttribute = this.f4084ga[1].get("PixelXDimension");
        ExifAttribute exifAttribute2 = this.f4084ga[1].get("PixelYDimension");
        if (!(exifAttribute == null || exifAttribute2 == null)) {
            this.f4084ga[0].put("ImageWidth", exifAttribute);
            this.f4084ga[0].put("ImageLength", exifAttribute2);
        }
        if (this.f4084ga[4].isEmpty() && m38904b(this.f4084ga[5])) {
            HashMap<String, ExifAttribute>[] hashMapArr = this.f4084ga;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap<>();
        }
        if (!m38904b(this.f4084ga[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
    }

    /* renamed from: b */
    public final void m38909b(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        m38895e(byteOrderedDataInputStream);
        ExifAttribute exifAttribute = this.f4084ga[1].get("MakerNote");
        if (exifAttribute != null) {
            ByteOrderedDataInputStream byteOrderedDataInputStream2 = new ByteOrderedDataInputStream(exifAttribute.f4113d);
            byteOrderedDataInputStream2.m38883a(this.f4086ia);
            byte[] bArr = new byte[f4063k.length];
            byteOrderedDataInputStream2.readFully(bArr);
            byteOrderedDataInputStream2.m38884a(0L);
            byte[] bArr2 = new byte[f4064l.length];
            byteOrderedDataInputStream2.readFully(bArr2);
            if (Arrays.equals(bArr, f4063k)) {
                byteOrderedDataInputStream2.m38884a(8L);
            } else if (Arrays.equals(bArr2, f4064l)) {
                byteOrderedDataInputStream2.m38884a(12L);
            }
            m38908b(byteOrderedDataInputStream2, 6);
            ExifAttribute exifAttribute2 = this.f4084ga[7].get("PreviewImageStart");
            ExifAttribute exifAttribute3 = this.f4084ga[7].get("PreviewImageLength");
            if (!(exifAttribute2 == null || exifAttribute3 == null)) {
                this.f4084ga[5].put("JPEGInterchangeFormat", exifAttribute2);
                this.f4084ga[5].put("JPEGInterchangeFormatLength", exifAttribute3);
            }
            ExifAttribute exifAttribute4 = this.f4084ga[8].get("AspectFrame");
            if (exifAttribute4 != null) {
                int[] iArr = (int[]) exifAttribute4.m38870d(this.f4086ia);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                } else if (iArr[2] > iArr[0] && iArr[3] > iArr[1]) {
                    int i = (iArr[2] - iArr[0]) + 1;
                    int i2 = (iArr[3] - iArr[1]) + 1;
                    if (i < i2) {
                        int i3 = i + i2;
                        i2 = i3 - i2;
                        i = i3 - i2;
                    }
                    ExifAttribute a = ExifAttribute.m38880a(i, this.f4086ia);
                    ExifAttribute a2 = ExifAttribute.m38880a(i2, this.f4086ia);
                    this.f4084ga[0].put("ImageWidth", a);
                    this.f4084ga[0].put("ImageLength", a2);
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m38919a(FileDescriptor fileDescriptor) {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
                return true;
            } catch (Exception unused) {
                if (f4052a) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public final int m38920a(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(TbsReaderView.ReaderCallback.GET_BAR_ANIMATING);
        byte[] bArr = new byte[TbsReaderView.ReaderCallback.GET_BAR_ANIMATING];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (m38899c(bArr)) {
            return 4;
        }
        if (m38892f(bArr)) {
            return 9;
        }
        if (m38903b(bArr)) {
            return 12;
        }
        if (m38896d(bArr)) {
            return 7;
        }
        if (m38890g(bArr)) {
            return 10;
        }
        if (m38894e(bArr)) {
            return 13;
        }
        return m38888h(bArr) ? 14 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0196 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m38922a(androidx.exifinterface.media.ExifInterface.ByteOrderedDataInputStream r20, int r21, int r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.m38922a(androidx.exifinterface.media.ExifInterface$ByteOrderedDataInputStream, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m38908b(androidx.exifinterface.media.ExifInterface.ByteOrderedDataInputStream r28, int r29) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1080
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.m38908b(androidx.exifinterface.media.ExifInterface$ByteOrderedDataInputStream, int):void");
    }

    /* renamed from: a */
    public final void m38924a(final ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        String str;
        String str2;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                mediaMetadataRetriever.setDataSource(new MediaDataSource() { // from class: androidx.exifinterface.media.ExifInterface.1

                    /* renamed from: a */
                    public long f4101a;

                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public void close() throws IOException {
                    }

                    @Override // android.media.MediaDataSource
                    public long getSize() throws IOException {
                        return -1L;
                    }

                    @Override // android.media.MediaDataSource
                    public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
                        if (i2 == 0) {
                            return 0;
                        }
                        if (j < 0) {
                            return -1;
                        }
                        try {
                            if (this.f4101a != j) {
                                if (this.f4101a >= 0 && j >= this.f4101a + byteOrderedDataInputStream.available()) {
                                    return -1;
                                }
                                byteOrderedDataInputStream.m38884a(j);
                                this.f4101a = j;
                            }
                            if (i2 > byteOrderedDataInputStream.available()) {
                                i2 = byteOrderedDataInputStream.available();
                            }
                            int read = byteOrderedDataInputStream.read(bArr, i, i2);
                            if (read >= 0) {
                                this.f4101a += read;
                                return read;
                            }
                        } catch (IOException unused) {
                        }
                        this.f4101a = -1L;
                        return -1;
                    }
                });
            } else if (this.f4080ca != null) {
                mediaMetadataRetriever.setDataSource(this.f4080ca);
            } else if (this.f4079ba != null) {
                mediaMetadataRetriever.setDataSource(this.f4079ba);
            } else {
                return;
            }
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
                this.f4084ga[0].put("ImageWidth", ExifAttribute.m38880a(Integer.parseInt(str3), this.f4086ia));
            }
            if (str2 != null) {
                this.f4084ga[0].put("ImageLength", ExifAttribute.m38880a(Integer.parseInt(str2), this.f4086ia));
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
                this.f4084ga[0].put("Orientation", ExifAttribute.m38880a(i, this.f4086ia));
            }
            if (!(extractMetadata == null || extractMetadata2 == null)) {
                int parseInt2 = Integer.parseInt(extractMetadata);
                int parseInt3 = Integer.parseInt(extractMetadata2);
                if (parseInt3 > 6) {
                    byteOrderedDataInputStream.m38884a(parseInt2);
                    byte[] bArr = new byte[6];
                    if (byteOrderedDataInputStream.read(bArr) == 6) {
                        int i2 = parseInt2 + 6;
                        int i3 = parseInt3 - 6;
                        if (Arrays.equals(bArr, f4049X)) {
                            byte[] bArr2 = new byte[i3];
                            if (byteOrderedDataInputStream.read(bArr2) == i3) {
                                this.f4094qa = i2;
                                m38912a(bArr2, 0);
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
            if (f4052a) {
                Log.d("ExifInterface", "Heif meta: " + str3 + "x" + str2 + ", rotation " + str);
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    /* renamed from: a */
    public final void m38912a(byte[] bArr, int i) throws IOException {
        ByteOrderedDataInputStream byteOrderedDataInputStream = new ByteOrderedDataInputStream(bArr);
        m38923a(byteOrderedDataInputStream, bArr.length);
        m38908b(byteOrderedDataInputStream, i);
    }

    /* renamed from: a */
    public final void m38926a() {
        String a = m38916a("DateTimeOriginal");
        if (a != null && m38916a("DateTime") == null) {
            this.f4084ga[0].put("DateTime", ExifAttribute.m38877a(a));
        }
        if (m38916a("ImageWidth") == null) {
            this.f4084ga[0].put("ImageWidth", ExifAttribute.m38879a(0L, this.f4086ia));
        }
        if (m38916a("ImageLength") == null) {
            this.f4084ga[0].put("ImageLength", ExifAttribute.m38879a(0L, this.f4086ia));
        }
        if (m38916a("Orientation") == null) {
            this.f4084ga[0].put("Orientation", ExifAttribute.m38879a(0L, this.f4086ia));
        }
        if (m38916a("LightSource") == null) {
            this.f4084ga[1].put("LightSource", ExifAttribute.m38879a(0L, this.f4086ia));
        }
    }

    /* renamed from: b */
    public final void m38907b(ByteOrderedDataInputStream byteOrderedDataInputStream, HashMap hashMap) throws IOException {
        ExifAttribute exifAttribute = (ExifAttribute) hashMap.get("StripOffsets");
        ExifAttribute exifAttribute2 = (ExifAttribute) hashMap.get("StripByteCounts");
        if (exifAttribute != null && exifAttribute2 != null) {
            long[] a = m38917a(exifAttribute.m38870d(this.f4086ia));
            long[] a2 = m38917a(exifAttribute2.m38870d(this.f4086ia));
            if (a == null || a.length == 0) {
                Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            } else if (a2 == null || a2.length == 0) {
                Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            } else if (a.length != a2.length) {
                Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            } else {
                long j = 0;
                for (long j2 : a2) {
                    j += j2;
                }
                byte[] bArr = new byte[(int) j];
                this.f4089la = true;
                this.f4088ka = true;
                this.f4087ja = true;
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < a.length; i3++) {
                    int i4 = (int) a[i3];
                    int i5 = (int) a2[i3];
                    if (i3 < a.length - 1 && i4 + i5 != a[i3 + 1]) {
                        this.f4089la = false;
                    }
                    int i6 = i4 - i;
                    if (i6 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                    }
                    byteOrderedDataInputStream.m38884a(i6);
                    int i7 = i + i6;
                    byte[] bArr2 = new byte[i5];
                    byteOrderedDataInputStream.read(bArr2);
                    i = i7 + i5;
                    System.arraycopy(bArr2, 0, bArr, i2, bArr2.length);
                    i2 += bArr2.length;
                }
                this.f4092oa = bArr;
                if (this.f4089la) {
                    this.f4090ma = ((int) a[0]) + this.f4094qa;
                    this.f4091na = bArr.length;
                }
            }
        }
    }

    /* renamed from: a */
    public final void m38923a(ByteOrderedDataInputStream byteOrderedDataInputStream, int i) throws IOException {
        this.f4086ia = m38887i(byteOrderedDataInputStream);
        byteOrderedDataInputStream.m38883a(this.f4086ia);
        int readUnsignedShort = byteOrderedDataInputStream.readUnsignedShort();
        int i2 = this.f4082ea;
        if (i2 == 7 || i2 == 10 || readUnsignedShort == 42) {
            int readInt = byteOrderedDataInputStream.readInt();
            if (readInt < 8 || readInt >= i) {
                throw new IOException("Invalid first Ifd offset: " + readInt);
            }
            int i3 = readInt - 8;
            if (i3 > 0 && byteOrderedDataInputStream.skipBytes(i3) != i3) {
                throw new IOException("Couldn't jump to first Ifd: " + i3);
            }
            return;
        }
        throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
    }

    /* renamed from: a */
    public final void m38921a(ByteOrderedDataInputStream byteOrderedDataInputStream, HashMap hashMap) throws IOException {
        ExifAttribute exifAttribute = (ExifAttribute) hashMap.get("JPEGInterchangeFormat");
        ExifAttribute exifAttribute2 = (ExifAttribute) hashMap.get("JPEGInterchangeFormatLength");
        if (exifAttribute != null && exifAttribute2 != null) {
            int b = exifAttribute.m38872b(this.f4086ia);
            int b2 = exifAttribute2.m38872b(this.f4086ia);
            if (this.f4082ea == 7) {
                b += this.f4095ra;
            }
            int min = Math.min(b2, byteOrderedDataInputStream.m38885a() - b);
            if (b > 0 && min > 0) {
                this.f4087ja = true;
                this.f4090ma = this.f4094qa + b;
                this.f4091na = min;
                if (this.f4079ba == null && this.f4081da == null && this.f4080ca == null) {
                    byte[] bArr = new byte[this.f4091na];
                    byteOrderedDataInputStream.m38884a(this.f4090ma);
                    byteOrderedDataInputStream.readFully(bArr);
                    this.f4092oa = bArr;
                }
            }
            if (f4052a) {
                Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + b + ", length: " + min);
            }
        }
    }

    /* renamed from: a */
    public final boolean m38914a(HashMap hashMap) throws IOException {
        ExifAttribute exifAttribute;
        int b;
        ExifAttribute exifAttribute2 = (ExifAttribute) hashMap.get("BitsPerSample");
        if (exifAttribute2 != null) {
            int[] iArr = (int[]) exifAttribute2.m38870d(this.f4086ia);
            if (Arrays.equals(f4056d, iArr)) {
                return true;
            }
            if (this.f4082ea == 3 && (exifAttribute = (ExifAttribute) hashMap.get("PhotometricInterpretation")) != null && (((b = exifAttribute.m38872b(this.f4086ia)) == 1 && Arrays.equals(iArr, f4058f)) || (b == 6 && Arrays.equals(iArr, f4056d)))) {
                return true;
            }
        }
        if (!f4052a) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    /* renamed from: b */
    public final boolean m38904b(HashMap hashMap) throws IOException {
        ExifAttribute exifAttribute = (ExifAttribute) hashMap.get("ImageLength");
        ExifAttribute exifAttribute2 = (ExifAttribute) hashMap.get("ImageWidth");
        if (exifAttribute == null || exifAttribute2 == null) {
            return false;
        }
        return exifAttribute.m38872b(this.f4086ia) <= 512 && exifAttribute2.m38872b(this.f4086ia) <= 512;
    }

    /* renamed from: a */
    public final void m38925a(int i, int i2) throws IOException {
        if (!this.f4084ga[i].isEmpty() && !this.f4084ga[i2].isEmpty()) {
            ExifAttribute exifAttribute = this.f4084ga[i].get("ImageLength");
            ExifAttribute exifAttribute2 = this.f4084ga[i].get("ImageWidth");
            ExifAttribute exifAttribute3 = this.f4084ga[i2].get("ImageLength");
            ExifAttribute exifAttribute4 = this.f4084ga[i2].get("ImageWidth");
            if (exifAttribute == null || exifAttribute2 == null) {
                if (f4052a) {
                    Log.d("ExifInterface", "First image does not contain valid size information");
                }
            } else if (exifAttribute3 != null && exifAttribute4 != null) {
                int b = exifAttribute.m38872b(this.f4086ia);
                int b2 = exifAttribute2.m38872b(this.f4086ia);
                int b3 = exifAttribute3.m38872b(this.f4086ia);
                int b4 = exifAttribute4.m38872b(this.f4086ia);
                if (b < b3 && b2 < b4) {
                    HashMap<String, ExifAttribute>[] hashMapArr = this.f4084ga;
                    HashMap<String, ExifAttribute> hashMap = hashMapArr[i];
                    hashMapArr[i] = hashMapArr[i2];
                    hashMapArr[i2] = hashMap;
                }
            } else if (f4052a) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
            }
        } else if (f4052a) {
            Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
        }
    }

    /* renamed from: a */
    public static long[] m38917a(Object obj) {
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

    /* renamed from: a */
    public static boolean m38911a(byte[] bArr, byte[] bArr2) {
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

    /* renamed from: a */
    public static String m38913a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            sb.append(String.format("%02x", Byte.valueOf(bArr[i])));
        }
        return sb.toString();
    }
}
