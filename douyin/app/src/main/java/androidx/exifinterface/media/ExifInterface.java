package androidx.exifinterface.media;

import android.annotation.SuppressLint;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.i;
import androidx.work.s;
import com.google.android.exoplayer2.C;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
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
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* loaded from: classes.dex */
public class ExifInterface {
    public static final short A3 = 9;
    public static final short A4 = 2;
    public static final int A5 = 0;
    private static final int A6 = 9;
    private static final byte A7 = -50;
    public static final short B3 = 10;
    public static final short B4 = 3;
    public static final int B5 = 1;
    private static final int B6 = 10;
    private static final byte B7 = -49;
    private static final int C2 = 512;
    public static final short C3 = 11;
    public static final short C4 = 4;
    private static final int C5 = 5000;
    private static final int C6 = 11;
    private static final byte C7 = -38;
    public static final int D2 = 0;
    public static final short D3 = 12;
    public static final short D4 = 0;
    private static final int D6 = 12;
    static final byte D7 = -31;
    public static final int E2 = 1;
    public static final short E3 = 13;
    public static final short E4 = 1;
    private static final String E5 = "FUJIFILMCCD-RAW";
    private static final int E6 = 13;
    private static final byte E7 = -2;
    public static final int F2 = 2;
    public static final short F3 = 14;
    public static final short F4 = 2;
    private static final int F5 = 84;
    static final byte F7 = -39;
    public static final int G2 = 3;
    public static final short G3 = 15;
    public static final short G4 = 0;
    private static final int G7 = 0;
    public static final int H2 = 4;
    public static final short H3 = 16;
    public static final short H4 = 0;
    private static final int H7 = 1;
    public static final int I2 = 5;
    public static final short I3 = 17;
    public static final short I4 = 0;
    private static final int I7 = 2;
    public static final int J2 = 6;
    public static final short J3 = 18;
    public static final short J4 = 0;
    private static final short J5 = 20306;
    private static final int J7 = 3;
    public static final int K2 = 7;
    public static final short K3 = 19;
    public static final short K4 = 1;
    private static final short K5 = 21330;
    private static final int K7 = 4;
    public static final int L2 = 8;
    public static final short L3 = 20;
    public static final short L4 = 2;
    private static final int L7 = 5;
    public static final short M3 = 21;
    public static final short M4 = 0;
    private static final int M7 = 6;
    public static final short N3 = 22;
    public static final short N4 = 1;
    private static final int N5 = 8;
    private static final int N7 = 7;
    public static final short O2 = 1;
    public static final short O3 = 23;
    public static final short O4 = 2;
    private static final int O5 = 12;
    private static final int O7 = 8;
    public static final short P2 = 2;
    public static final short P3 = 24;
    public static final short P4 = 3;
    private static final short P5 = 85;
    private static final int P7 = 9;
    public static final short Q2 = 1;
    public static final short Q3 = 255;
    public static final String Q4 = "N";
    private static final String Q5 = "PENTAX";
    private static final int Q7 = 10;
    public static final short R2 = 2;
    public static final short R3 = 1;
    public static final String R4 = "S";
    private static final int R5 = 6;
    private static final int R7 = 11;
    public static final short S2 = 2;
    public static final short S3 = 4;
    public static final String S4 = "E";
    static final int S6 = 0;
    private static final int S7 = 12;
    public static final short T2 = 3;
    public static final short T3 = 6;
    public static final String T4 = "W";
    private static final int T6 = 1;
    private static final int T7 = 13;
    public static final int U2 = 1;
    public static final short U3 = 8;
    public static final short U4 = 0;
    private static final int U6 = 2;
    private static final int U7 = 14;
    public static final int V2 = 65535;
    public static final short V3 = 16;
    public static final short V4 = 1;
    private static final int V6 = 3;
    private static final Pattern V7;
    public static final short W2 = 0;
    public static final short W3 = 24;
    public static final String W4 = "A";
    private static final int W5 = 4;
    static final int W6 = 4;
    private static final Pattern W7;
    public static final short X2 = 1;
    public static final short X3 = 32;
    public static final String X4 = "V";
    private static final int X5 = 4;
    static final int X6 = 5;
    private static final Pattern X7;
    public static final short Y2 = 2;
    public static final short Y3 = 64;
    public static final String Y4 = "2";
    private static final int Y6 = 6;
    private static final Pattern Y7;
    public static final short Z2 = 3;
    public static final short Z3 = 1;
    public static final String Z4 = "3";
    private static final int Z6 = 7;
    private static final int Z7 = 19;
    public static final short a3 = 4;
    public static final short a4 = 2;
    public static final String a5 = "K";
    private static final int a6 = 4;
    private static final int a7 = 8;
    public static final short b3 = 5;
    public static final short b4 = 3;
    public static final String b5 = "M";
    private static final int b7 = 9;
    public static final short c3 = 6;
    public static final short c4 = 4;
    public static final String c5 = "N";
    static final e[][] c7;
    public static final short d3 = 7;
    public static final short d4 = 5;
    public static final String d5 = "T";
    private static final byte d6 = 47;
    public static final short e3 = 8;
    public static final short e4 = 7;
    public static final String e5 = "M";
    public static final short f3 = 0;
    public static final short f4 = 8;
    public static final String f5 = "K";
    public static final short g3 = 1;
    public static final short g4 = 0;
    public static final String g5 = "M";
    private static final HashMap<Integer, e>[] g7;
    public static final short h3 = 2;
    public static final short h4 = 1;
    public static final String h5 = "N";
    private static final HashMap<String, e>[] h7;
    public static final short i3 = 3;
    public static final short i4 = 2;
    public static final short i5 = 0;
    public static final short j3 = 4;
    public static final short j4 = 3;
    public static final short j5 = 1;
    private static final int j6 = 10;
    public static final short k3 = 5;
    public static final short k4 = 1;
    public static final int k5 = 1;
    private static final int k6 = 4;
    public static final short l3 = 6;
    public static final short l4 = 0;
    public static final int l5 = 2;
    private static final int l6 = 4;
    public static final short m3 = 7;
    public static final short m4 = 1;
    public static final int m5 = 6;
    public static final short n3 = 0;
    public static final short n4 = 0;
    public static final int n5 = 7;
    static final byte n7 = -1;
    public static final short o3 = 1;
    public static final short o4 = 1;
    public static final int o5 = 8;
    static final short o6 = 18761;
    public static final short p3 = 2;
    public static final short p4 = 2;
    public static final int p5 = 32773;
    static final short p6 = 19789;
    private static final byte p7 = -64;
    @Deprecated
    public static final String q1 = "CameraOwnerName";
    public static final short q3 = 3;
    @Deprecated
    public static final int q4 = 0;
    public static final int q5 = 34892;
    private static final byte q7 = -63;
    public static final String r1 = "CameraOwnerName";
    public static final short r3 = 4;
    @Deprecated
    public static final int r4 = 1;
    private static final int r6 = 8;
    private static final byte r7 = -62;
    public static final short s3 = 5;
    public static final short s4 = 0;
    private static final int s6 = 1;
    private static final byte s7 = -61;
    public static final short t3 = 6;
    public static final short t4 = 1;
    private static final int t6 = 2;
    private static final byte t7 = -59;
    public static final short u3 = 255;
    public static final short u4 = 0;
    public static final int u5 = 0;
    private static final int u6 = 3;
    private static final byte u7 = -58;
    public static final short v3 = 0;
    public static final short v4 = 1;
    public static final int v5 = 1;
    private static final int v6 = 4;
    private static final byte v7 = -57;
    public static final String w1 = "LensSerialNumber";
    public static final short w3 = 1;
    public static final short w4 = 2;
    public static final int w5 = 2;
    private static final int w6 = 5;
    private static final byte w7 = -55;
    public static final short x3 = 2;
    public static final short x4 = 3;
    public static final int x5 = 6;
    private static final int x6 = 6;
    private static final byte x7 = -54;
    @Deprecated
    public static final String y0 = "ISOSpeedRatings";
    public static final short y3 = 3;
    public static final short y4 = 0;
    public static final int y5 = 0;
    private static final int y6 = 7;
    private static final byte y7 = -53;
    public static final short z3 = 4;
    public static final short z4 = 1;
    public static final int z5 = 1;
    private static final int z6 = 8;
    private static final byte z7 = -51;

    /* renamed from: a  reason: collision with root package name */
    private String f1251a;

    /* renamed from: b  reason: collision with root package name */
    private FileDescriptor f1252b;

    /* renamed from: c  reason: collision with root package name */
    private AssetManager.AssetInputStream f1253c;

    /* renamed from: d  reason: collision with root package name */
    private int f1254d;
    private boolean e;
    private final HashMap<String, d>[] f;
    private Set<Integer> g;
    private ByteOrder h;
    private boolean i;
    private boolean j;
    private boolean k;
    private int l;
    private int m;
    private byte[] n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private boolean t;
    private boolean u;
    private static final String v = "ExifInterface";
    private static final boolean w = Log.isLoggable(v, 3);
    private static final List<Integer> M2 = Arrays.asList(1, 6, 3, 8);
    private static final List<Integer> N2 = Arrays.asList(2, 7, 4, 5);
    public static final int[] r5 = {8, 8, 8};
    public static final int[] s5 = {4};
    public static final int[] t5 = {8};
    private static final byte o7 = -40;
    static final byte[] D5 = {-1, o7, -1};
    private static final byte[] G5 = {102, 116, 121, 112};
    private static final byte[] H5 = {109, 105, 102, 49};
    private static final byte[] I5 = {104, 101, 105, 99};
    private static final byte[] L5 = {79, 76, 89, 77, 80, 0};
    private static final byte[] M5 = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    private static final byte[] S5 = {-119, 80, 78, 71, 13, 10, 26, 10};
    private static final byte[] T5 = {101, 88, 73, 102};
    private static final byte[] U5 = {73, 72, 68, 82};
    private static final byte[] V5 = {73, 69, 78, 68};
    private static final byte[] Y5 = {82, 73, 70, 70};
    private static final byte[] Z5 = {87, 69, 66, 80};
    private static final byte[] b6 = {69, 88, 73, 70};
    static final byte q6 = 42;
    private static final byte[] c6 = {-99, 1, q6};
    private static final byte[] e6 = "VP8X".getBytes(Charset.defaultCharset());
    private static final byte[] f6 = "VP8L".getBytes(Charset.defaultCharset());
    private static final byte[] g6 = "VP8 ".getBytes(Charset.defaultCharset());
    private static final byte[] h6 = "ANIM".getBytes(Charset.defaultCharset());
    private static final byte[] i6 = "ANMF".getBytes(Charset.defaultCharset());
    static final String[] F6 = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    static final int[] G6 = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    static final byte[] H6 = {65, 83, 67, 73, 73, 0, 0, 0};
    public static final String u2 = "NewSubfileType";
    public static final String v2 = "SubfileType";
    public static final String x = "ImageWidth";
    public static final String y = "ImageLength";
    public static final String z = "BitsPerSample";
    public static final String A = "Compression";
    public static final String B = "PhotometricInterpretation";
    public static final String V = "ImageDescription";
    public static final String W = "Make";
    public static final String X = "Model";
    public static final String K = "StripOffsets";
    public static final String C = "Orientation";
    public static final String D = "SamplesPerPixel";
    public static final String L = "RowsPerStrip";
    public static final String M = "StripByteCounts";
    public static final String H = "XResolution";
    public static final String I = "YResolution";
    public static final String E = "PlanarConfiguration";
    public static final String J = "ResolutionUnit";
    public static final String P = "TransferFunction";
    public static final String Y = "Software";
    public static final String U = "DateTime";
    public static final String Z = "Artist";
    public static final String Q = "WhitePoint";
    public static final String R = "PrimaryChromaticities";
    private static final String z2 = "SubIFDPointer";
    public static final String N = "JPEGInterchangeFormat";
    public static final String O = "JPEGInterchangeFormatLength";
    public static final String S = "YCbCrCoefficients";
    public static final String F = "YCbCrSubSampling";
    public static final String G = "YCbCrPositioning";
    public static final String T = "ReferenceBlackWhite";
    public static final String a0 = "Copyright";
    private static final String w2 = "ExifIFDPointer";
    private static final String x2 = "GPSInfoIFDPointer";
    public static final String q2 = "SensorTopBorder";
    public static final String o2 = "SensorLeftBorder";
    public static final String n2 = "SensorBottomBorder";
    public static final String p2 = "SensorRightBorder";
    public static final String r2 = "ISO";
    public static final String s2 = "JpgFromRaw";
    public static final String t2 = "Xmp";
    private static final e[] I6 = {new e(u2, 254, 4), new e(v2, 255, 4), new e(x, 256, 3, 4), new e(y, 257, 3, 4), new e(z, 258, 3), new e(A, 259, 3), new e(B, 262, 3), new e(V, 270, 2), new e(W, 271, 2), new e(X, 272, 2), new e(K, 273, 3, 4), new e(C, 274, 3), new e(D, 277, 3), new e(L, 278, 3, 4), new e(M, 279, 3, 4), new e(H, 282, 5), new e(I, 283, 5), new e(E, 284, 3), new e(J, 296, 3), new e(P, 301, 3), new e(Y, 305, 2), new e(U, 306, 2), new e(Z, 315, 2), new e(Q, 318, 5), new e(R, 319, 5), new e(z2, 330, 4), new e(N, i.j, 4), new e(O, 514, 4), new e(S, 529, 5), new e(F, 530, 3), new e(G, 531, 3), new e(T, 532, 5), new e(a0, 33432, 2), new e(w2, 34665, 4), new e(x2, 34853, 4), new e(q2, 4, 4), new e(o2, 5, 4), new e(n2, 6, 4), new e(p2, 7, 4), new e(r2, 23, 3), new e(s2, 46, 7), new e(t2, 700, 1)};
    public static final String u0 = "ExposureTime";
    public static final String v0 = "FNumber";
    public static final String w0 = "ExposureProgram";
    public static final String x0 = "SpectralSensitivity";
    public static final String z0 = "PhotographicSensitivity";
    public static final String A0 = "OECF";
    public static final String B0 = "SensitivityType";
    public static final String C0 = "StandardOutputSensitivity";
    public static final String D0 = "RecommendedExposureIndex";
    public static final String E0 = "ISOSpeed";
    public static final String F0 = "ISOSpeedLatitudeyyy";
    public static final String G0 = "ISOSpeedLatitudezzz";
    public static final String b0 = "ExifVersion";
    public static final String m0 = "DateTimeOriginal";
    public static final String n0 = "DateTimeDigitized";
    public static final String o0 = "OffsetTime";
    public static final String p0 = "OffsetTimeOriginal";
    public static final String q0 = "OffsetTimeDigitized";
    public static final String h0 = "ComponentsConfiguration";
    public static final String i0 = "CompressedBitsPerPixel";
    public static final String H0 = "ShutterSpeedValue";
    public static final String I0 = "ApertureValue";
    public static final String J0 = "BrightnessValue";
    public static final String K0 = "ExposureBiasValue";
    public static final String L0 = "MaxApertureValue";
    public static final String M0 = "SubjectDistance";
    public static final String N0 = "MeteringMode";
    public static final String O0 = "LightSource";
    public static final String P0 = "Flash";
    public static final String R0 = "FocalLength";
    public static final String Q0 = "SubjectArea";
    public static final String j0 = "MakerNote";
    public static final String k0 = "UserComment";
    public static final String r0 = "SubSecTime";
    public static final String s0 = "SubSecTimeOriginal";
    public static final String t0 = "SubSecTimeDigitized";
    public static final String c0 = "FlashpixVersion";
    public static final String d0 = "ColorSpace";
    public static final String f0 = "PixelXDimension";
    public static final String g0 = "PixelYDimension";
    public static final String l0 = "RelatedSoundFile";
    private static final String y2 = "InteroperabilityIFDPointer";
    public static final String S0 = "FlashEnergy";
    public static final String T0 = "SpatialFrequencyResponse";
    public static final String U0 = "FocalPlaneXResolution";
    public static final String V0 = "FocalPlaneYResolution";
    public static final String W0 = "FocalPlaneResolutionUnit";
    public static final String X0 = "SubjectLocation";
    public static final String Y0 = "ExposureIndex";
    public static final String Z0 = "SensingMethod";
    public static final String a1 = "FileSource";
    public static final String b1 = "SceneType";
    public static final String c1 = "CFAPattern";
    public static final String d1 = "CustomRendered";
    public static final String e1 = "ExposureMode";
    public static final String f1 = "WhiteBalance";
    public static final String g1 = "DigitalZoomRatio";
    public static final String h1 = "FocalLengthIn35mmFilm";
    public static final String i1 = "SceneCaptureType";
    public static final String j1 = "GainControl";
    public static final String k1 = "Contrast";
    public static final String l1 = "Saturation";
    public static final String m1 = "Sharpness";
    public static final String n1 = "DeviceSettingDescription";
    public static final String o1 = "SubjectDistanceRange";
    public static final String p1 = "ImageUniqueID";
    public static final String s1 = "BodySerialNumber";
    public static final String t1 = "LensSpecification";
    public static final String u1 = "LensMake";
    public static final String v1 = "LensModel";
    public static final String e0 = "Gamma";
    public static final String h2 = "DNGVersion";
    public static final String i2 = "DefaultCropSize";
    private static final e[] J6 = {new e(u0, 33434, 5), new e(v0, 33437, 5), new e(w0, 34850, 3), new e(x0, 34852, 2), new e(z0, 34855, 3), new e(A0, 34856, 7), new e(B0, 34864, 3), new e(C0, 34865, 4), new e(D0, 34866, 4), new e(E0, 34867, 4), new e(F0, 34868, 4), new e(G0, 34869, 4), new e(b0, 36864, 2), new e(m0, 36867, 2), new e(n0, 36868, 2), new e(o0, 36880, 2), new e(p0, 36881, 2), new e(q0, 36882, 2), new e(h0, 37121, 7), new e(i0, 37122, 5), new e(H0, 37377, 10), new e(I0, 37378, 5), new e(J0, 37379, 10), new e(K0, 37380, 10), new e(L0, 37381, 5), new e(M0, 37382, 5), new e(N0, 37383, 3), new e(O0, 37384, 3), new e(P0, 37385, 3), new e(R0, 37386, 5), new e(Q0, 37396, 3), new e(j0, 37500, 7), new e(k0, 37510, 7), new e(r0, 37520, 2), new e(s0, 37521, 2), new e(t0, 37522, 2), new e(c0, 40960, 7), new e(d0, 40961, 3), new e(f0, 40962, 3, 4), new e(g0, 40963, 3, 4), new e(l0, 40964, 2), new e(y2, 40965, 4), new e(S0, 41483, 5), new e(T0, 41484, 7), new e(U0, 41486, 5), new e(V0, 41487, 5), new e(W0, 41488, 3), new e(X0, 41492, 3), new e(Y0, 41493, 5), new e(Z0, 41495, 3), new e(a1, 41728, 7), new e(b1, 41729, 7), new e(c1, 41730, 7), new e(d1, 41985, 3), new e(e1, 41986, 3), new e(f1, 41987, 3), new e(g1, 41988, 5), new e(h1, 41989, 3), new e(i1, 41990, 3), new e(j1, 41991, 3), new e(k1, 41992, 3), new e(l1, 41993, 3), new e(m1, 41994, 3), new e(n1, 41995, 7), new e(o1, 41996, 3), new e(p1, 42016, 2), new e("CameraOwnerName", 42032, 2), new e(s1, 42033, 2), new e(t1, 42034, 5), new e(u1, 42035, 2), new e(v1, 42036, 2), new e(e0, 42240, 5), new e(h2, 50706, 1), new e(i2, 50720, 3, 4)};
    public static final String x1 = "GPSVersionID";
    public static final String y1 = "GPSLatitudeRef";
    public static final String z1 = "GPSLatitude";
    public static final String A1 = "GPSLongitudeRef";
    public static final String B1 = "GPSLongitude";
    public static final String C1 = "GPSAltitudeRef";
    public static final String D1 = "GPSAltitude";
    public static final String E1 = "GPSTimeStamp";
    public static final String F1 = "GPSSatellites";
    public static final String G1 = "GPSStatus";
    public static final String H1 = "GPSMeasureMode";
    public static final String I1 = "GPSDOP";
    public static final String J1 = "GPSSpeedRef";
    public static final String K1 = "GPSSpeed";
    public static final String L1 = "GPSTrackRef";
    public static final String M1 = "GPSTrack";
    public static final String N1 = "GPSImgDirectionRef";
    public static final String O1 = "GPSImgDirection";
    public static final String P1 = "GPSMapDatum";
    public static final String Q1 = "GPSDestLatitudeRef";
    public static final String R1 = "GPSDestLatitude";
    public static final String S1 = "GPSDestLongitudeRef";
    public static final String T1 = "GPSDestLongitude";
    public static final String U1 = "GPSDestBearingRef";
    public static final String V1 = "GPSDestBearing";
    public static final String W1 = "GPSDestDistanceRef";
    public static final String X1 = "GPSDestDistance";
    public static final String Y1 = "GPSProcessingMethod";
    public static final String Z1 = "GPSAreaInformation";
    public static final String a2 = "GPSDateStamp";
    public static final String b2 = "GPSDifferential";
    public static final String c2 = "GPSHPositioningError";
    private static final e[] K6 = {new e(x1, 0, 1), new e(y1, 1, 2), new e(z1, 2, 5, 10), new e(A1, 3, 2), new e(B1, 4, 5, 10), new e(C1, 5, 1), new e(D1, 6, 5), new e(E1, 7, 5), new e(F1, 8, 2), new e(G1, 9, 2), new e(H1, 10, 2), new e(I1, 11, 5), new e(J1, 12, 2), new e(K1, 13, 5), new e(L1, 14, 2), new e(M1, 15, 5), new e(N1, 16, 2), new e(O1, 17, 5), new e(P1, 18, 2), new e(Q1, 19, 2), new e(R1, 20, 5), new e(S1, 21, 2), new e(T1, 22, 5), new e(U1, 23, 2), new e(V1, 24, 5), new e(W1, 25, 2), new e(X1, 26, 5), new e(Y1, 27, 7), new e(Z1, 28, 7), new e(a2, 29, 2), new e(b2, 30, 3), new e(c2, 31, 5)};
    public static final String d2 = "InteroperabilityIndex";
    private static final e[] L6 = {new e(d2, 1, 2)};
    public static final String f2 = "ThumbnailImageWidth";
    public static final String e2 = "ThumbnailImageLength";
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String g2 = "ThumbnailOrientation";
    private static final e[] M6 = {new e(u2, 254, 4), new e(v2, 255, 4), new e(f2, 256, 3, 4), new e(e2, 257, 3, 4), new e(z, 258, 3), new e(A, 259, 3), new e(B, 262, 3), new e(V, 270, 2), new e(W, 271, 2), new e(X, 272, 2), new e(K, 273, 3, 4), new e(g2, 274, 3), new e(D, 277, 3), new e(L, 278, 3, 4), new e(M, 279, 3, 4), new e(H, 282, 5), new e(I, 283, 5), new e(E, 284, 3), new e(J, 296, 3), new e(P, 301, 3), new e(Y, 305, 2), new e(U, 306, 2), new e(Z, 315, 2), new e(Q, 318, 5), new e(R, 319, 5), new e(z2, 330, 4), new e(N, i.j, 4), new e(O, 514, 4), new e(S, 529, 5), new e(F, 530, 3), new e(G, 531, 3), new e(T, 532, 5), new e(a0, 33432, 2), new e(w2, 34665, 4), new e(x2, 34853, 4), new e(h2, 50706, 1), new e(i2, 50720, 3, 4)};
    private static final e N6 = new e(K, 273, 3);
    public static final String j2 = "ThumbnailImage";
    private static final String A2 = "CameraSettingsIFDPointer";
    private static final String B2 = "ImageProcessingIFDPointer";
    private static final e[] O6 = {new e(j2, 256, 7), new e(A2, 8224, 4), new e(B2, 8256, 4)};
    public static final String k2 = "PreviewImageStart";
    public static final String l2 = "PreviewImageLength";
    private static final e[] P6 = {new e(k2, 257, 4), new e(l2, 258, 4)};
    public static final String m2 = "AspectFrame";
    private static final e[] Q6 = {new e(m2, 4371, 3)};
    private static final e[] R6 = {new e(d0, 55, 3)};
    private static final e[] d7 = {new e(z2, 330, 4), new e(w2, 34665, 4), new e(x2, 34853, 4), new e(y2, 40965, 4), new e(A2, 8224, 1), new e(B2, 8256, 1)};
    private static final e e7 = new e(N, i.j, 4);
    private static final e f7 = new e(O, 514, 4);
    private static final HashSet<String> i7 = new HashSet<>(Arrays.asList(v0, g1, u0, M0, E1));
    private static final HashMap<Integer, Integer> j7 = new HashMap<>();
    static final Charset k7 = Charset.forName(C.i);
    static final byte[] l7 = "Exif\u0000\u0000".getBytes(k7);
    private static final byte[] m7 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(k7);
    private static SimpleDateFormat m6 = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
    private static SimpleDateFormat n6 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public @interface ExifStreamType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public @interface IfdType {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends MediaDataSource {
        long o0;
        final /* synthetic */ b p0;

        a(b bVar) {
            this.p0 = bVar;
        }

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
                if (this.o0 != j) {
                    if (this.o0 >= 0 && j >= this.o0 + this.p0.available()) {
                        return -1;
                    }
                    this.p0.m(j);
                    this.o0 = j;
                }
                if (i2 > this.p0.available()) {
                    i2 = this.p0.available();
                }
                int read = this.p0.read(bArr, i, i2);
                if (read >= 0) {
                    this.o0 += read;
                    return read;
                }
            } catch (IOException unused) {
            }
            this.o0 = -1L;
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends InputStream implements DataInput {
        private static final ByteOrder s0 = ByteOrder.LITTLE_ENDIAN;
        private static final ByteOrder t0 = ByteOrder.BIG_ENDIAN;
        private DataInputStream o0;
        private ByteOrder p0;
        final int q0;
        int r0;

        public b(InputStream inputStream) throws IOException {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        public int Q() {
            return this.q0;
        }

        public int R() {
            return this.r0;
        }

        public long S() throws IOException {
            return readInt() & 4294967295L;
        }

        public void a(ByteOrder byteOrder) {
            this.p0 = byteOrder;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.o0.available();
        }

        public void m(long j) throws IOException {
            int i = this.r0;
            if (i > j) {
                this.r0 = 0;
                this.o0.reset();
                this.o0.mark(this.q0);
            } else {
                j -= i;
            }
            int i2 = (int) j;
            if (skipBytes(i2) != i2) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i) {
            this.o0.mark(i);
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.r0++;
            return this.o0.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.r0++;
            return this.o0.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.r0++;
            if (this.r0 <= this.q0) {
                int read = this.o0.read();
                if (read >= 0) {
                    return (byte) read;
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.r0 += 2;
            return this.o0.readChar();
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
            this.r0 += i2;
            if (this.r0 > this.q0) {
                throw new EOFException();
            } else if (this.o0.read(bArr, i, i2) != i2) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.r0 += 4;
            if (this.r0 <= this.q0) {
                int read = this.o0.read();
                int read2 = this.o0.read();
                int read3 = this.o0.read();
                int read4 = this.o0.read();
                if ((read | read2 | read3 | read4) >= 0) {
                    ByteOrder byteOrder = this.p0;
                    if (byteOrder == s0) {
                        return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                    }
                    if (byteOrder == t0) {
                        return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
                    }
                    throw new IOException("Invalid byte order: " + this.p0);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            Log.d(ExifInterface.v, "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.r0 += 8;
            if (this.r0 <= this.q0) {
                int read = this.o0.read();
                int read2 = this.o0.read();
                int read3 = this.o0.read();
                int read4 = this.o0.read();
                int read5 = this.o0.read();
                int read6 = this.o0.read();
                int read7 = this.o0.read();
                int read8 = this.o0.read();
                if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
                    ByteOrder byteOrder = this.p0;
                    if (byteOrder == s0) {
                        return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                    }
                    if (byteOrder == t0) {
                        return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
                    }
                    throw new IOException("Invalid byte order: " + this.p0);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.r0 += 2;
            if (this.r0 <= this.q0) {
                int read = this.o0.read();
                int read2 = this.o0.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.p0;
                    if (byteOrder == s0) {
                        return (short) ((read2 << 8) + read);
                    }
                    if (byteOrder == t0) {
                        return (short) ((read << 8) + read2);
                    }
                    throw new IOException("Invalid byte order: " + this.p0);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.r0 += 2;
            return this.o0.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.r0++;
            return this.o0.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.r0 += 2;
            if (this.r0 <= this.q0) {
                int read = this.o0.read();
                int read2 = this.o0.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.p0;
                    if (byteOrder == s0) {
                        return (read2 << 8) + read;
                    }
                    if (byteOrder == t0) {
                        return (read << 8) + read2;
                    }
                    throw new IOException("Invalid byte order: " + this.p0);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) throws IOException {
            int min = Math.min(i, this.q0 - this.r0);
            int i2 = 0;
            while (i2 < min) {
                i2 += this.o0.skipBytes(min - i2);
            }
            this.r0 += i2;
            return i2;
        }

        b(InputStream inputStream, ByteOrder byteOrder) throws IOException {
            this.p0 = ByteOrder.BIG_ENDIAN;
            this.o0 = new DataInputStream(inputStream);
            this.q0 = this.o0.available();
            this.r0 = 0;
            this.o0.mark(this.q0);
            this.p0 = byteOrder;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int read = this.o0.read(bArr, i, i2);
            this.r0 += read;
            return read;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.r0 += bArr.length;
            if (this.r0 > this.q0) {
                throw new EOFException();
            } else if (this.o0.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        public b(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c extends FilterOutputStream {
        final OutputStream o0;
        private ByteOrder p0;

        public c(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.o0 = outputStream;
            this.p0 = byteOrder;
        }

        public void a(ByteOrder byteOrder) {
            this.p0 = byteOrder;
        }

        public void h(int i) throws IOException {
            a((short) i);
        }

        public void m(long j) throws IOException {
            writeInt((int) j);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.o0.write(bArr);
        }

        public void writeByte(int i) throws IOException {
            this.o0.write(i);
        }

        public void writeInt(int i) throws IOException {
            ByteOrder byteOrder = this.p0;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.o0.write((i >>> 0) & 255);
                this.o0.write((i >>> 8) & 255);
                this.o0.write((i >>> 16) & 255);
                this.o0.write((i >>> 24) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.o0.write((i >>> 24) & 255);
                this.o0.write((i >>> 16) & 255);
                this.o0.write((i >>> 8) & 255);
                this.o0.write((i >>> 0) & 255);
            }
        }

        public void a(short s) throws IOException {
            ByteOrder byteOrder = this.p0;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.o0.write((s >>> 0) & 255);
                this.o0.write((s >>> 8) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.o0.write((s >>> 8) & 255);
                this.o0.write((s >>> 0) & 255);
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.o0.write(bArr, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {
        public static final long e = -1;

        /* renamed from: a  reason: collision with root package name */
        public final int f1255a;

        /* renamed from: b  reason: collision with root package name */
        public final int f1256b;

        /* renamed from: c  reason: collision with root package name */
        public final long f1257c;

        /* renamed from: d  reason: collision with root package name */
        public final byte[] f1258d;

        d(int i, int i2, byte[] bArr) {
            this(i, i2, -1L, bArr);
        }

        public static d a(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.G6[4] * jArr.length]);
            wrap.order(byteOrder);
            for (long j : jArr) {
                wrap.putInt((int) j);
            }
            return new d(4, jArr.length, wrap.array());
        }

        public static d b(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.G6[3] * iArr.length]);
            wrap.order(byteOrder);
            for (int i : iArr) {
                wrap.putShort((short) i);
            }
            return new d(3, iArr.length, wrap.array());
        }

        public String c(ByteOrder byteOrder) {
            Object d2 = d(byteOrder);
            if (d2 == null) {
                return null;
            }
            if (d2 instanceof String) {
                return (String) d2;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (d2 instanceof long[]) {
                long[] jArr = (long[]) d2;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (d2 instanceof int[]) {
                int[] iArr = (int[]) d2;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (d2 instanceof double[]) {
                double[] dArr = (double[]) d2;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (!(d2 instanceof f[])) {
                return null;
            } else {
                f[] fVarArr = (f[]) d2;
                while (i < fVarArr.length) {
                    sb.append(fVarArr[i].f1263a);
                    sb.append('/');
                    sb.append(fVarArr[i].f1264b);
                    i++;
                    if (i != fVarArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:149:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        java.lang.Object d(java.nio.ByteOrder r11) {
            /*
                Method dump skipped, instructions count: 464
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.d.d(java.nio.ByteOrder):java.lang.Object");
        }

        public String toString() {
            return "(" + ExifInterface.F6[this.f1255a] + ", data length:" + this.f1258d.length + ")";
        }

        d(int i, int i2, long j, byte[] bArr) {
            this.f1255a = i;
            this.f1256b = i2;
            this.f1257c = j;
            this.f1258d = bArr;
        }

        public static d a(long j, ByteOrder byteOrder) {
            return a(new long[]{j}, byteOrder);
        }

        public static d b(int i, ByteOrder byteOrder) {
            return b(new int[]{i}, byteOrder);
        }

        public static d a(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.G6[9] * iArr.length]);
            wrap.order(byteOrder);
            for (int i : iArr) {
                wrap.putInt(i);
            }
            return new d(9, iArr.length, wrap.array());
        }

        public static d b(String str) {
            byte[] bytes = (str + (char) 0).getBytes(ExifInterface.k7);
            return new d(2, bytes.length, bytes);
        }

        public static d b(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.G6[5] * fVarArr.length]);
            wrap.order(byteOrder);
            for (f fVar : fVarArr) {
                wrap.putInt((int) fVar.f1263a);
                wrap.putInt((int) fVar.f1264b);
            }
            return new d(5, fVarArr.length, wrap.array());
        }

        public static d a(int i, ByteOrder byteOrder) {
            return a(new int[]{i}, byteOrder);
        }

        public static d a(String str) {
            if (str.length() != 1 || str.charAt(0) < '0' || str.charAt(0) > '1') {
                byte[] bytes = str.getBytes(ExifInterface.k7);
                return new d(1, bytes.length, bytes);
            }
            byte[] bArr = {(byte) (str.charAt(0) - '0')};
            return new d(1, bArr.length, bArr);
        }

        public static d b(f fVar, ByteOrder byteOrder) {
            return b(new f[]{fVar}, byteOrder);
        }

        public int b(ByteOrder byteOrder) {
            Object d2 = d(byteOrder);
            if (d2 == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            } else if (d2 instanceof String) {
                return Integer.parseInt((String) d2);
            } else {
                if (d2 instanceof long[]) {
                    long[] jArr = (long[]) d2;
                    if (jArr.length == 1) {
                        return (int) jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (d2 instanceof int[]) {
                    int[] iArr = (int[]) d2;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else {
                    throw new NumberFormatException("Couldn't find a integer value");
                }
            }
        }

        public static d a(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.G6[10] * fVarArr.length]);
            wrap.order(byteOrder);
            for (f fVar : fVarArr) {
                wrap.putInt((int) fVar.f1263a);
                wrap.putInt((int) fVar.f1264b);
            }
            return new d(10, fVarArr.length, wrap.array());
        }

        public static d a(f fVar, ByteOrder byteOrder) {
            return a(new f[]{fVar}, byteOrder);
        }

        public static d a(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.G6[12] * dArr.length]);
            wrap.order(byteOrder);
            for (double d2 : dArr) {
                wrap.putDouble(d2);
            }
            return new d(12, dArr.length, wrap.array());
        }

        public static d a(double d2, ByteOrder byteOrder) {
            return a(new double[]{d2}, byteOrder);
        }

        public double a(ByteOrder byteOrder) {
            Object d2 = d(byteOrder);
            if (d2 == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            } else if (d2 instanceof String) {
                return Double.parseDouble((String) d2);
            } else {
                if (d2 instanceof long[]) {
                    long[] jArr = (long[]) d2;
                    if (jArr.length == 1) {
                        return jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (d2 instanceof int[]) {
                    int[] iArr = (int[]) d2;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (d2 instanceof double[]) {
                    double[] dArr = (double[]) d2;
                    if (dArr.length == 1) {
                        return dArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (d2 instanceof f[]) {
                    f[] fVarArr = (f[]) d2;
                    if (fVarArr.length == 1) {
                        return fVarArr[0].a();
                    }
                    throw new NumberFormatException("There are more than one component");
                } else {
                    throw new NumberFormatException("Couldn't find a double value");
                }
            }
        }

        public int a() {
            return ExifInterface.G6[this.f1255a] * this.f1256b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public final long f1263a;

        /* renamed from: b  reason: collision with root package name */
        public final long f1264b;

        f(double d2) {
            this((long) (d2 * 10000.0d), s.f);
        }

        public double a() {
            return this.f1263a / this.f1264b;
        }

        public String toString() {
            return this.f1263a + "/" + this.f1264b;
        }

        f(long j, long j2) {
            if (j2 == 0) {
                this.f1263a = 0L;
                this.f1264b = 1L;
                return;
            }
            this.f1263a = j;
            this.f1264b = j2;
        }
    }

    static {
        e[] eVarArr;
        e[] eVarArr2 = I6;
        c7 = new e[][]{eVarArr2, J6, K6, L6, M6, eVarArr2, O6, P6, Q6, R6};
        e[][] eVarArr3 = c7;
        g7 = new HashMap[eVarArr3.length];
        h7 = new HashMap[eVarArr3.length];
        m6.setTimeZone(TimeZone.getTimeZone("UTC"));
        n6.setTimeZone(TimeZone.getTimeZone("UTC"));
        for (int i = 0; i < c7.length; i++) {
            g7[i] = new HashMap<>();
            h7[i] = new HashMap<>();
            for (e eVar : c7[i]) {
                g7[i].put(Integer.valueOf(eVar.f1259a), eVar);
                h7[i].put(eVar.f1260b, eVar);
            }
        }
        j7.put(Integer.valueOf(d7[0].f1259a), 5);
        j7.put(Integer.valueOf(d7[1].f1259a), 1);
        j7.put(Integer.valueOf(d7[2].f1259a), 2);
        j7.put(Integer.valueOf(d7[3].f1259a), 3);
        j7.put(Integer.valueOf(d7[4].f1259a), 7);
        j7.put(Integer.valueOf(d7[5].f1259a), 8);
        V7 = Pattern.compile(".*[1-9].*");
        W7 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
        X7 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
        Y7 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    }

    public ExifInterface(@NonNull File file) throws IOException {
        e[][] eVarArr = c7;
        this.f = new HashMap[eVarArr.length];
        this.g = new HashSet(eVarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (file != null) {
            g(file.getAbsolutePath());
            return;
        }
        throw new NullPointerException("file cannot be null");
    }

    @Nullable
    private d e(@NonNull String str) {
        if (str != null) {
            if (y0.equals(str)) {
                if (w) {
                    Log.d(v, "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
                }
                str = z0;
            }
            for (int i = 0; i < c7.length; i++) {
                d dVar = this.f[i].get(str);
                if (dVar != null) {
                    return dVar;
                }
            }
            return null;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    public static boolean h(@NonNull String str) {
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            char c8 = 65535;
            switch (lowerCase.hashCode()) {
                case -1875291391:
                    if (lowerCase.equals("image/x-fuji-raf")) {
                        c8 = '\n';
                        break;
                    }
                    break;
                case -1635437028:
                    if (lowerCase.equals("image/x-samsung-srw")) {
                        c8 = '\t';
                        break;
                    }
                    break;
                case -1594371159:
                    if (lowerCase.equals("image/x-sony-arw")) {
                        c8 = 5;
                        break;
                    }
                    break;
                case -1487464693:
                    if (lowerCase.equals("image/heic")) {
                        c8 = 11;
                        break;
                    }
                    break;
                case -1487464690:
                    if (lowerCase.equals("image/heif")) {
                        c8 = '\f';
                        break;
                    }
                    break;
                case -1487394660:
                    if (lowerCase.equals("image/jpeg")) {
                        c8 = 0;
                        break;
                    }
                    break;
                case -1487018032:
                    if (lowerCase.equals("image/webp")) {
                        c8 = 14;
                        break;
                    }
                    break;
                case -1423313290:
                    if (lowerCase.equals("image/x-adobe-dng")) {
                        c8 = 1;
                        break;
                    }
                    break;
                case -985160897:
                    if (lowerCase.equals("image/x-panasonic-rw2")) {
                        c8 = 6;
                        break;
                    }
                    break;
                case -879258763:
                    if (lowerCase.equals("image/png")) {
                        c8 = '\r';
                        break;
                    }
                    break;
                case -332763809:
                    if (lowerCase.equals("image/x-pentax-pef")) {
                        c8 = '\b';
                        break;
                    }
                    break;
                case 1378106698:
                    if (lowerCase.equals("image/x-olympus-orf")) {
                        c8 = 7;
                        break;
                    }
                    break;
                case 2099152104:
                    if (lowerCase.equals("image/x-nikon-nef")) {
                        c8 = 3;
                        break;
                    }
                    break;
                case 2099152524:
                    if (lowerCase.equals("image/x-nikon-nrw")) {
                        c8 = 4;
                        break;
                    }
                    break;
                case 2111234748:
                    if (lowerCase.equals("image/x-canon-cr2")) {
                        c8 = 2;
                        break;
                    }
                    break;
            }
            switch (c8) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case '\b':
                case '\t':
                case '\n':
                case 11:
                case '\f':
                case '\r':
                case 14:
                    return true;
                default:
                    return false;
            }
        } else {
            throw new NullPointerException("mimeType shouldn't be null");
        }
    }

    private void i(String str) {
        for (int i = 0; i < c7.length; i++) {
            this.f[i].remove(str);
        }
    }

    private void r() {
        String a8 = a(m0);
        if (a8 != null && a(U) == null) {
            this.f[0].put(U, d.b(a8));
        }
        if (a(x) == null) {
            this.f[0].put(x, d.a(0L, this.h));
        }
        if (a(y) == null) {
            this.f[0].put(y, d.a(0L, this.h));
        }
        if (a(C) == null) {
            this.f[0].put(C, d.a(0L, this.h));
        }
        if (a(O0) == null) {
            this.f[1].put(O0, d.a(0L, this.h));
        }
    }

    private boolean s() {
        int i = this.f1254d;
        return i == 4 || i == 13 || i == 14;
    }

    private void t() {
        for (int i = 0; i < this.f.length; i++) {
            Log.d(v, "The size of tag group[" + i + "]: " + this.f[i].size());
            for (Map.Entry<String, d> entry : this.f[i].entrySet()) {
                d value = entry.getValue();
                Log.d(v, "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.c(this.h) + "'");
            }
        }
    }

    private void u() throws IOException {
        a(0, 5);
        a(0, 4);
        a(5, 4);
        d dVar = this.f[1].get(f0);
        d dVar2 = this.f[1].get(g0);
        if (!(dVar == null || dVar2 == null)) {
            this.f[0].put(x, dVar);
            this.f[0].put(y, dVar2);
        }
        if (this.f[4].isEmpty() && b(this.f[5])) {
            HashMap<String, d>[] hashMapArr = this.f;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap<>();
        }
        if (!b(this.f[4])) {
            Log.d(v, "No image meets the size requirements of a thumbnail image.");
        }
    }

    @Nullable
    public String a(@NonNull String str) {
        if (str != null) {
            d e8 = e(str);
            if (e8 != null) {
                if (!i7.contains(str)) {
                    return e8.c(this.h);
                }
                if (str.equals(E1)) {
                    int i = e8.f1255a;
                    if (i == 5 || i == 10) {
                        f[] fVarArr = (f[]) e8.d(this.h);
                        if (fVarArr != null && fVarArr.length == 3) {
                            return String.format("%02d:%02d:%02d", Integer.valueOf((int) (((float) fVarArr[0].f1263a) / ((float) fVarArr[0].f1264b))), Integer.valueOf((int) (((float) fVarArr[1].f1263a) / ((float) fVarArr[1].f1264b))), Integer.valueOf((int) (((float) fVarArr[2].f1263a) / ((float) fVarArr[2].f1264b))));
                        }
                        Log.w(v, "Invalid GPS Timestamp array. array=" + Arrays.toString(fVarArr));
                        return null;
                    }
                    Log.w(v, "GPS Timestamp format is not rational. format=" + e8.f1255a);
                    return null;
                }
                try {
                    return Double.toString(e8.a(this.h));
                } catch (NumberFormatException unused) {
                }
            }
            return null;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    public void b() {
        int i = 1;
        switch (a(C, 1)) {
            case 1:
                i = 4;
                break;
            case 2:
                i = 3;
                break;
            case 3:
                i = 2;
                break;
            case 4:
                break;
            case 5:
                i = 8;
                break;
            case 6:
                i = 7;
                break;
            case 7:
                i = 6;
                break;
            case 8:
                i = 5;
                break;
            default:
                i = 0;
                break;
        }
        a(C, Integer.toString(i));
    }

    @Nullable
    public long[] c(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        } else if (!this.t) {
            d e8 = e(str);
            if (e8 != null) {
                return new long[]{e8.f1257c, e8.f1258d.length};
            }
            return null;
        } else {
            throw new IllegalStateException("The underlying file has been modified since being parsed");
        }
    }

    public boolean d(@NonNull String str) {
        return e(str) != null;
    }

    @Nullable
    @SuppressLint({"AutoBoxing"})
    public Long f() {
        String a8 = a(a2);
        String a9 = a(E1);
        if (!(a8 == null || a9 == null || (!V7.matcher(a8).matches() && !V7.matcher(a9).matches()))) {
            String str = a8 + ' ' + a9;
            ParsePosition parsePosition = new ParsePosition(0);
            try {
                Date parse = m6.parse(str, parsePosition);
                if (parse == null && (parse = n6.parse(str, parsePosition)) == null) {
                    return null;
                }
                return Long.valueOf(parse.getTime());
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    @Nullable
    public double[] g() {
        String a8 = a(z1);
        String a9 = a(y1);
        String a10 = a(B1);
        String a11 = a(A1);
        if (a8 == null || a9 == null || a10 == null || a11 == null) {
            return null;
        }
        try {
            return new double[]{b(a8, a9), b(a10, a11)};
        } catch (IllegalArgumentException unused) {
            Log.w(v, "Latitude/longitude values are not parsable. " + String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", a8, a9, a10, a11));
            return null;
        }
    }

    @Nullable
    public Bitmap j() {
        if (!this.i) {
            return null;
        }
        if (this.n == null) {
            this.n = k();
        }
        int i = this.o;
        if (i == 6 || i == 7) {
            return BitmapFactory.decodeByteArray(this.n, 0, this.m);
        }
        if (i == 1) {
            int[] iArr = new int[this.n.length / 3];
            for (int i8 = 0; i8 < iArr.length; i8++) {
                byte[] bArr = this.n;
                int i9 = i8 * 3;
                iArr[i8] = (bArr[i9] << 16) + 0 + (bArr[i9 + 1] << 8) + bArr[i9 + 2];
            }
            d dVar = this.f[4].get(y);
            d dVar2 = this.f[4].get(x);
            if (!(dVar == null || dVar2 == null)) {
                return Bitmap.createBitmap(iArr, dVar2.b(this.h), dVar.b(this.h), Bitmap.Config.ARGB_8888);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066 A[Catch: Exception -> 0x009f, all -> 0x00bd, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x009f, blocks: (B:37:0x0066, B:40:0x007c, B:42:0x0088, B:47:0x0093, B:48:0x0098, B:49:0x0099, B:50:0x009e, B:53:0x00a1, B:54:0x00a6), top: B:69:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a1 A[Catch: Exception -> 0x009f, all -> 0x00bd, TryCatch #0 {Exception -> 0x009f, blocks: (B:37:0x0066, B:40:0x007c, B:42:0x0088, B:47:0x0093, B:48:0x0098, B:49:0x0099, B:50:0x009e, B:53:0x00a1, B:54:0x00a6), top: B:69:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3  */
    /* JADX WARN: Type inference failed for: r1v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v18, types: [android.content.res.AssetManager$AssetInputStream, java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Unknown variable types count: 1 */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] k() {
        /*
            Method dump skipped, instructions count: 199
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.k():byte[]");
    }

    @Nullable
    public long[] l() {
        if (this.t) {
            throw new IllegalStateException("The underlying file has been modified since being parsed");
        } else if (!this.i) {
            return null;
        } else {
            if (!this.j || this.k) {
                return new long[]{this.l + this.p, this.m};
            }
            return null;
        }
    }

    public boolean m() {
        return this.i;
    }

    public boolean n() {
        int a8 = a(C, 1);
        return a8 == 2 || a8 == 7 || a8 == 4 || a8 == 5;
    }

    public boolean o() {
        if (!this.i) {
            return false;
        }
        int i = this.o;
        return i == 6 || i == 7;
    }

    public void p() {
        a(C, Integer.toString(1));
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0136: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:80:0x0136 */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00db A[Catch: all -> 0x0107, Exception -> 0x010a, TryCatch #17 {Exception -> 0x010a, all -> 0x0107, blocks: (B:57:0x00d7, B:59:0x00db, B:61:0x00df, B:62:0x00ee, B:64:0x00f6), top: B:121:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ee A[Catch: all -> 0x0107, Exception -> 0x010a, TryCatch #17 {Exception -> 0x010a, all -> 0x0107, blocks: (B:57:0x00d7, B:59:0x00db, B:61:0x00df, B:62:0x00ee, B:64:0x00f6), top: B:121:0x00d7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.q():void");
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Long d() {
        return a(a(n0), a(t0), a(q0));
    }

    private static boolean b(FileDescriptor fileDescriptor) {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
                return true;
            } catch (Exception unused) {
                if (w) {
                    Log.d(v, "The file descriptor for the given input is not seekable");
                }
            }
        }
        return false;
    }

    public int h() {
        switch (a(C, 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    @Nullable
    public byte[] i() {
        int i = this.o;
        if (i == 6 || i == 7) {
            return k();
        }
        return null;
    }

    private boolean h(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = Y5;
            if (i >= bArr2.length) {
                int i8 = 0;
                while (true) {
                    byte[] bArr3 = Z5;
                    if (i8 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[Y5.length + i8 + 4] != bArr3[i8]) {
                        return false;
                    }
                    i8++;
                }
            } else if (bArr[i] != bArr2[i]) {
                return false;
            } else {
                i++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public final int f1259a;

        /* renamed from: b  reason: collision with root package name */
        public final String f1260b;

        /* renamed from: c  reason: collision with root package name */
        public final int f1261c;

        /* renamed from: d  reason: collision with root package name */
        public final int f1262d;

        e(String str, int i, int i2) {
            this.f1260b = str;
            this.f1259a = i;
            this.f1261c = i2;
            this.f1262d = -1;
        }

        boolean a(int i) {
            int i2;
            int i3 = this.f1261c;
            if (i3 == 7 || i == 7 || i3 == i || (i2 = this.f1262d) == i) {
                return true;
            }
            if ((i3 == 4 || i2 == 4) && i == 3) {
                return true;
            }
            if ((this.f1261c == 9 || this.f1262d == 9) && i == 8) {
                return true;
            }
            return (this.f1261c == 12 || this.f1262d == 12) && i == 11;
        }

        e(String str, int i, int i2, int i3) {
            this.f1260b = str;
            this.f1259a = i;
            this.f1261c = i2;
            this.f1262d = i3;
        }
    }

    private ByteOrder i(b bVar) throws IOException {
        short readShort = bVar.readShort();
        if (readShort == 18761) {
            if (w) {
                Log.d(v, "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        } else if (readShort == 19789) {
            if (w) {
                Log.d(v, "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        } else {
            throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
        }
    }

    private boolean d(byte[] bArr) throws IOException {
        b bVar;
        Throwable th;
        boolean z8 = false;
        try {
            bVar = new b(bArr);
        } catch (Exception unused) {
            bVar = null;
        } catch (Throwable th2) {
            th = th2;
            bVar = null;
        }
        try {
            this.h = i(bVar);
            bVar.a(this.h);
            short readShort = bVar.readShort();
            if (readShort == 20306 || readShort == 21330) {
                z8 = true;
            }
            bVar.close();
            return z8;
        } catch (Exception unused2) {
            if (bVar != null) {
                bVar.close();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            if (bVar != null) {
                bVar.close();
            }
            throw th;
        }
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Long c() {
        return a(a(U), a(r0), a(o0));
    }

    public ExifInterface(@NonNull String str) throws IOException {
        e[][] eVarArr = c7;
        this.f = new HashMap[eVarArr.length];
        this.g = new HashSet(eVarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            g(str);
            return;
        }
        throw new NullPointerException("filename cannot be null");
    }

    @Nullable
    public byte[] b(@NonNull String str) {
        if (str != null) {
            d e8 = e(str);
            if (e8 != null) {
                return e8.f1258d;
            }
            return null;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Long e() {
        return a(a(m0), a(s0), a(p0));
    }

    private void h(b bVar) throws IOException {
        if (w) {
            Log.d(v, "getWebpAttributes starting with: " + bVar);
        }
        bVar.mark(0);
        bVar.a(ByteOrder.LITTLE_ENDIAN);
        bVar.skipBytes(Y5.length);
        int readInt = bVar.readInt() + 8;
        int skipBytes = bVar.skipBytes(Z5.length) + 8;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                if (bVar.read(bArr) == bArr.length) {
                    int readInt2 = bVar.readInt();
                    int i = skipBytes + 4 + 4;
                    if (Arrays.equals(b6, bArr)) {
                        byte[] bArr2 = new byte[readInt2];
                        if (bVar.read(bArr2) == readInt2) {
                            this.p = i;
                            a(bArr2, 0);
                            j(new b(bArr2));
                            return;
                        }
                        throw new IOException("Failed to read given length for given PNG chunk type: " + a(bArr));
                    }
                    if (readInt2 % 2 == 1) {
                        readInt2++;
                    }
                    int i8 = i + readInt2;
                    if (i8 != readInt) {
                        if (i8 <= readInt) {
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

    private String c(double d8) {
        long j = (long) d8;
        double d9 = d8 - j;
        long j8 = (long) (d9 * 60.0d);
        long round = Math.round((d9 - (j8 / 60.0d)) * 3600.0d * 1.0E7d);
        return j + "/1," + j8 + "/1," + round + "/10000000";
    }

    private void g(String str) throws IOException {
        Throwable th;
        FileInputStream fileInputStream;
        if (str != null) {
            this.f1253c = null;
            this.f1251a = str;
            try {
                fileInputStream = new FileInputStream(str);
                try {
                    if (b(fileInputStream.getFD())) {
                        this.f1252b = fileInputStream.getFD();
                    } else {
                        this.f1252b = null;
                    }
                    a((InputStream) fileInputStream);
                    a((Closeable) fileInputStream);
                } catch (Throwable th2) {
                    th = th2;
                    a((Closeable) fileInputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        } else {
            throw new NullPointerException("filename cannot be null");
        }
    }

    public void b(double d8) {
        String str = d8 >= 0.0d ? "0" : "1";
        a(D1, new f(Math.abs(d8)).toString());
        a(C1, str);
    }

    private boolean e(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = S5;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    private boolean f(byte[] bArr) throws IOException {
        byte[] bytes = E5.getBytes(Charset.defaultCharset());
        for (int i = 0; i < bytes.length; i++) {
            if (bArr[i] != bytes[i]) {
                return false;
            }
        }
        return true;
    }

    private static double b(String str, String str2) {
        try {
            String[] split = str.split(",", -1);
            String[] split2 = split[0].split("/", -1);
            String[] split3 = split[1].split("/", -1);
            String[] split4 = split[2].split("/", -1);
            double parseDouble = (Double.parseDouble(split2[0].trim()) / Double.parseDouble(split2[1].trim())) + ((Double.parseDouble(split3[0].trim()) / Double.parseDouble(split3[1].trim())) / 60.0d) + ((Double.parseDouble(split4[0].trim()) / Double.parseDouble(split4[1].trim())) / 3600.0d);
            if (!str2.equals(R4) && !str2.equals(T4)) {
                if (!str2.equals("N") && !str2.equals(S4)) {
                    throw new IllegalArgumentException();
                }
                return parseDouble;
            }
            return -parseDouble;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    private static boolean c(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = D5;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    public ExifInterface(@NonNull FileDescriptor fileDescriptor) throws IOException {
        Throwable th;
        FileInputStream fileInputStream;
        e[][] eVarArr = c7;
        this.f = new HashMap[eVarArr.length];
        this.g = new HashSet(eVarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (fileDescriptor != null) {
            FileInputStream fileInputStream2 = null;
            this.f1253c = null;
            this.f1251a = null;
            boolean z8 = false;
            if (Build.VERSION.SDK_INT < 21 || !b(fileDescriptor)) {
                this.f1252b = null;
            } else {
                this.f1252b = fileDescriptor;
                try {
                    fileDescriptor = Os.dup(fileDescriptor);
                    z8 = true;
                } catch (Exception e8) {
                    throw new IOException("Failed to duplicate file descriptor", e8);
                }
            }
            try {
                fileInputStream = new FileInputStream(fileDescriptor);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                a((InputStream) fileInputStream);
                a((Closeable) fileInputStream);
                if (z8) {
                    a(fileDescriptor);
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream2 = fileInputStream;
                a((Closeable) fileInputStream2);
                if (z8) {
                    a(fileDescriptor);
                }
                throw th;
            }
        } else {
            throw new NullPointerException("fileDescriptor cannot be null");
        }
    }

    private void d(b bVar) throws IOException {
        if (w) {
            Log.d(v, "getRafAttributes starting with: " + bVar);
        }
        bVar.mark(0);
        bVar.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.read(bArr);
        bVar.read(bArr2);
        bVar.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i8 = ByteBuffer.wrap(bArr2).getInt();
        int i9 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i8];
        bVar.m(i);
        bVar.read(bArr4);
        a(new b(bArr4), i, 5);
        bVar.m(i9);
        bVar.a(ByteOrder.BIG_ENDIAN);
        int readInt = bVar.readInt();
        if (w) {
            Log.d(v, "numberOfDirectoryEntry: " + readInt);
        }
        for (int i10 = 0; i10 < readInt; i10++) {
            int readUnsignedShort = bVar.readUnsignedShort();
            int readUnsignedShort2 = bVar.readUnsignedShort();
            if (readUnsignedShort == N6.f1259a) {
                short readShort = bVar.readShort();
                short readShort2 = bVar.readShort();
                d b8 = d.b(readShort, this.h);
                d b9 = d.b(readShort2, this.h);
                this.f[0].put(y, b8);
                this.f[0].put(x, b9);
                if (w) {
                    Log.d(v, "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                    return;
                }
                return;
            }
            bVar.skipBytes(readUnsignedShort2);
        }
    }

    private void e(b bVar) throws IOException {
        d dVar;
        a(bVar, bVar.available());
        b(bVar, 0);
        d(bVar, 0);
        d(bVar, 5);
        d(bVar, 4);
        u();
        if (this.f1254d == 8 && (dVar = this.f[1].get(j0)) != null) {
            b bVar2 = new b(dVar.f1258d);
            bVar2.a(this.h);
            bVar2.m(6L);
            b(bVar2, 9);
            d dVar2 = this.f[9].get(d0);
            if (dVar2 != null) {
                this.f[1].put(d0, dVar2);
            }
        }
    }

    private void c(b bVar) throws IOException {
        if (w) {
            Log.d(v, "getPngAttributes starting with: " + bVar);
        }
        bVar.mark(0);
        bVar.a(ByteOrder.BIG_ENDIAN);
        bVar.skipBytes(S5.length);
        int length = S5.length + 0;
        while (true) {
            try {
                int readInt = bVar.readInt();
                int i = length + 4;
                byte[] bArr = new byte[4];
                if (bVar.read(bArr) == bArr.length) {
                    int i8 = i + 4;
                    if (i8 == 16 && !Arrays.equals(bArr, U5)) {
                        throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                    }
                    if (!Arrays.equals(bArr, V5)) {
                        if (Arrays.equals(bArr, T5)) {
                            byte[] bArr2 = new byte[readInt];
                            if (bVar.read(bArr2) == readInt) {
                                int readInt2 = bVar.readInt();
                                CRC32 crc32 = new CRC32();
                                crc32.update(bArr);
                                crc32.update(bArr2);
                                if (((int) crc32.getValue()) == readInt2) {
                                    this.p = i8;
                                    a(bArr2, 0);
                                    u();
                                    j(new b(bArr2));
                                    return;
                                }
                                throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                            }
                            throw new IOException("Failed to read given length for given PNG chunk type: " + a(bArr));
                        }
                        int i9 = readInt + 4;
                        bVar.skipBytes(i9);
                        length = i8 + i9;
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

    private void f(b bVar) throws IOException {
        if (w) {
            Log.d(v, "getRw2Attributes starting with: " + bVar);
        }
        e(bVar);
        d dVar = this.f[0].get(s2);
        if (dVar != null) {
            a(new b(dVar.f1258d), (int) dVar.f1257c, 5);
        }
        d dVar2 = this.f[0].get(r2);
        d dVar3 = this.f[1].get(z0);
        if (dVar2 != null && dVar3 == null) {
            this.f[1].put(z0, dVar2);
        }
    }

    private void j(b bVar) throws IOException {
        HashMap<String, d> hashMap = this.f[4];
        d dVar = hashMap.get(A);
        if (dVar != null) {
            this.o = dVar.b(this.h);
            int i = this.o;
            if (i != 1) {
                if (i == 6) {
                    a(bVar, hashMap);
                    return;
                } else if (i != 7) {
                    return;
                }
            }
            if (a((HashMap) hashMap)) {
                b(bVar, hashMap);
                return;
            }
            return;
        }
        this.o = 6;
        a(bVar, hashMap);
    }

    public int a(@NonNull String str, int i) {
        if (str != null) {
            d e8 = e(str);
            if (e8 == null) {
                return i;
            }
            try {
                return e8.b(this.h);
            } catch (NumberFormatException unused) {
                return i;
            }
        } else {
            throw new NullPointerException("tag shouldn't be null");
        }
    }

    private boolean g(byte[] bArr) throws IOException {
        b bVar;
        Throwable th;
        boolean z8 = false;
        try {
            bVar = new b(bArr);
        } catch (Exception unused) {
            bVar = null;
        } catch (Throwable th2) {
            th = th2;
            bVar = null;
        }
        try {
            this.h = i(bVar);
            bVar.a(this.h);
            if (bVar.readShort() == 85) {
                z8 = true;
            }
            bVar.close();
            return z8;
        } catch (Exception unused2) {
            if (bVar != null) {
                bVar.close();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            if (bVar != null) {
                bVar.close();
            }
            throw th;
        }
    }

    public double a(@NonNull String str, double d8) {
        if (str != null) {
            d e8 = e(str);
            if (e8 == null) {
                return d8;
            }
            try {
                return e8.a(this.h);
            } catch (NumberFormatException unused) {
                return d8;
            }
        } else {
            throw new NullPointerException("tag shouldn't be null");
        }
    }

    public void a(@NonNull String str, @Nullable String str2) {
        e eVar;
        int i;
        Matcher matcher;
        String str3 = str;
        String str4 = str2;
        if (str3 != null) {
            if ((U.equals(str3) || m0.equals(str3) || n0.equals(str3)) && str4 != null) {
                boolean find = X7.matcher(str4).find();
                boolean find2 = Y7.matcher(str4).find();
                if (str2.length() != 19 || (!find && !find2)) {
                    Log.w(v, "Invalid value for " + str3 + " : " + str4);
                    return;
                } else if (find2) {
                    str4 = str4.replaceAll("-", ":");
                }
            }
            if (y0.equals(str3)) {
                if (w) {
                    Log.d(v, "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
                }
                str3 = z0;
            }
            int i8 = 2;
            int i9 = 1;
            if (str4 != null && i7.contains(str3)) {
                if (str3.equals(E1)) {
                    if (!W7.matcher(str4).find()) {
                        Log.w(v, "Invalid value for " + str3 + " : " + str4);
                        return;
                    }
                    str4 = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
                } else {
                    try {
                        str4 = new f(Double.parseDouble(str4)).toString();
                    } catch (NumberFormatException unused) {
                        Log.w(v, "Invalid value for " + str3 + " : " + str4);
                        return;
                    }
                }
            }
            char c8 = 0;
            int i10 = 0;
            while (i10 < c7.length) {
                if ((i10 != 4 || this.i) && (eVar = h7[i10].get(str3)) != null) {
                    if (str4 != null) {
                        Pair<Integer, Integer> f8 = f(str4);
                        int i11 = -1;
                        if (eVar.f1261c == ((Integer) f8.first).intValue() || eVar.f1261c == ((Integer) f8.second).intValue()) {
                            i = eVar.f1261c;
                        } else {
                            int i12 = eVar.f1262d;
                            if (i12 == -1 || !(i12 == ((Integer) f8.first).intValue() || eVar.f1262d == ((Integer) f8.second).intValue())) {
                                int i13 = eVar.f1261c;
                                if (i13 == i9 || i13 == 7 || i13 == i8) {
                                    i = eVar.f1261c;
                                } else if (w) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("Given tag (");
                                    sb.append(str3);
                                    sb.append(") value didn't match with one of expected formats: ");
                                    sb.append(F6[eVar.f1261c]);
                                    String str5 = "";
                                    sb.append(eVar.f1262d == -1 ? str5 : ", " + F6[eVar.f1262d]);
                                    sb.append(" (guess: ");
                                    sb.append(F6[((Integer) f8.first).intValue()]);
                                    if (((Integer) f8.second).intValue() != -1) {
                                        str5 = ", " + F6[((Integer) f8.second).intValue()];
                                    }
                                    sb.append(str5);
                                    sb.append(")");
                                    Log.d(v, sb.toString());
                                }
                            } else {
                                i = eVar.f1262d;
                            }
                        }
                        switch (i) {
                            case 1:
                                this.f[i10].put(str3, d.a(str4));
                                continue;
                                i10++;
                                i8 = 2;
                                c8 = 0;
                                i9 = 1;
                            case 2:
                            case 7:
                                this.f[i10].put(str3, d.b(str4));
                                continue;
                                i10++;
                                i8 = 2;
                                c8 = 0;
                                i9 = 1;
                            case 3:
                                String[] split = str4.split(",", -1);
                                int[] iArr = new int[split.length];
                                for (int i14 = 0; i14 < split.length; i14++) {
                                    iArr[i14] = Integer.parseInt(split[i14]);
                                }
                                this.f[i10].put(str3, d.b(iArr, this.h));
                                continue;
                                i10++;
                                i8 = 2;
                                c8 = 0;
                                i9 = 1;
                            case 4:
                                String[] split2 = str4.split(",", -1);
                                long[] jArr = new long[split2.length];
                                for (int i15 = 0; i15 < split2.length; i15++) {
                                    jArr[i15] = Long.parseLong(split2[i15]);
                                }
                                this.f[i10].put(str3, d.a(jArr, this.h));
                                continue;
                                i10++;
                                i8 = 2;
                                c8 = 0;
                                i9 = 1;
                            case 5:
                                String[] split3 = str4.split(",", -1);
                                f[] fVarArr = new f[split3.length];
                                int i16 = 0;
                                while (i16 < split3.length) {
                                    String[] split4 = split3[i16].split("/", i11);
                                    fVarArr[i16] = new f((long) Double.parseDouble(split4[0]), (long) Double.parseDouble(split4[1]));
                                    i16++;
                                    i11 = -1;
                                }
                                this.f[i10].put(str3, d.b(fVarArr, this.h));
                                continue;
                                i10++;
                                i8 = 2;
                                c8 = 0;
                                i9 = 1;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (w) {
                                    Log.d(v, "Data format isn't one of expected formats: " + i);
                                } else {
                                    continue;
                                }
                                i10++;
                                i8 = 2;
                                c8 = 0;
                                i9 = 1;
                            case 9:
                                String[] split5 = str4.split(",", -1);
                                int[] iArr2 = new int[split5.length];
                                for (int i17 = 0; i17 < split5.length; i17++) {
                                    iArr2[i17] = Integer.parseInt(split5[i17]);
                                }
                                this.f[i10].put(str3, d.a(iArr2, this.h));
                                break;
                            case 10:
                                String[] split6 = str4.split(",", -1);
                                f[] fVarArr2 = new f[split6.length];
                                int i18 = 0;
                                while (i18 < split6.length) {
                                    String[] split7 = split6[i18].split("/", -1);
                                    fVarArr2[i18] = new f((long) Double.parseDouble(split7[c8]), (long) Double.parseDouble(split7[i9]));
                                    i18++;
                                    split6 = split6;
                                    c8 = 0;
                                    i9 = 1;
                                }
                                this.f[i10].put(str3, d.a(fVarArr2, this.h));
                                break;
                            case 12:
                                String[] split8 = str4.split(",", -1);
                                double[] dArr = new double[split8.length];
                                for (int i19 = 0; i19 < split8.length; i19++) {
                                    dArr[i19] = Double.parseDouble(split8[i19]);
                                }
                                this.f[i10].put(str3, d.a(dArr, this.h));
                                break;
                        }
                    } else {
                        this.f[i10].remove(str3);
                    }
                }
                i10++;
                i8 = 2;
                c8 = 0;
                i9 = 1;
            }
            return;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    private boolean b(byte[] bArr) throws IOException {
        Throwable th;
        Exception e8;
        long readInt;
        byte[] bArr2;
        b bVar = null;
        try {
            try {
                bVar = new b(bArr);
            } catch (Exception e9) {
                e8 = e9;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            readInt = bVar.readInt();
            bArr2 = new byte[4];
            bVar.read(bArr2);
        } catch (Exception e10) {
            e8 = e10;
            bVar = bVar;
            if (w) {
                Log.d(v, "Exception parsing HEIF file type box.", e8);
            }
            if (bVar != null) {
                bVar.close();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            if (bVar != null) {
                bVar.close();
            }
            throw th;
        }
        if (!Arrays.equals(bArr2, G5)) {
            bVar.close();
            return false;
        }
        long j = 16;
        if (readInt == 1) {
            readInt = bVar.readLong();
            if (readInt < 16) {
                bVar.close();
                return false;
            }
        } else {
            j = 8;
        }
        if (readInt > bArr.length) {
            readInt = bArr.length;
        }
        long j8 = readInt - j;
        if (j8 < 8) {
            bVar.close();
            return false;
        }
        byte[] bArr3 = new byte[4];
        boolean z8 = false;
        boolean z9 = false;
        for (long j9 = 0; j9 < j8 / 4; j9++) {
            if (bVar.read(bArr3) != bArr3.length) {
                bVar.close();
                return false;
            }
            if (j9 != 1) {
                if (Arrays.equals(bArr3, H5)) {
                    z8 = true;
                } else if (Arrays.equals(bArr3, I5)) {
                    z9 = true;
                }
                if (z8 && z9) {
                    bVar.close();
                    return true;
                }
            }
        }
        bVar.close();
        return false;
    }

    private static Pair<Integer, Integer> f(String str) {
        if (str.contains(",")) {
            String[] split = str.split(",", -1);
            Pair<Integer, Integer> f8 = f(split[0]);
            if (((Integer) f8.first).intValue() == 2) {
                return f8;
            }
            for (int i = 1; i < split.length; i++) {
                Pair<Integer, Integer> f9 = f(split[i]);
                int intValue = (((Integer) f9.first).equals(f8.first) || ((Integer) f9.second).equals(f8.first)) ? ((Integer) f8.first).intValue() : -1;
                int intValue2 = (((Integer) f8.second).intValue() == -1 || (!((Integer) f9.first).equals(f8.second) && !((Integer) f9.second).equals(f8.second))) ? -1 : ((Integer) f8.second).intValue();
                if (intValue == -1 && intValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (intValue == -1) {
                    f8 = new Pair<>(Integer.valueOf(intValue2), -1);
                } else if (intValue2 == -1) {
                    f8 = new Pair<>(Integer.valueOf(intValue), -1);
                }
            }
            return f8;
        } else if (str.contains("/")) {
            String[] split2 = str.split("/", -1);
            if (split2.length == 2) {
                try {
                    long parseDouble = (long) Double.parseDouble(split2[0]);
                    long parseDouble2 = (long) Double.parseDouble(split2[1]);
                    if (parseDouble >= 0 && parseDouble2 >= 0) {
                        if (parseDouble <= 2147483647L && parseDouble2 <= 2147483647L) {
                            return new Pair<>(10, 5);
                        }
                        return new Pair<>(5, -1);
                    }
                    return new Pair<>(10, -1);
                } catch (NumberFormatException unused) {
                }
            }
            return new Pair<>(2, -1);
        } else {
            try {
                try {
                    Long valueOf = Long.valueOf(Long.parseLong(str));
                    if (valueOf.longValue() >= 0 && valueOf.longValue() <= 65535) {
                        return new Pair<>(3, 4);
                    }
                    if (valueOf.longValue() < 0) {
                        return new Pair<>(9, -1);
                    }
                    return new Pair<>(4, -1);
                } catch (NumberFormatException unused2) {
                    return new Pair<>(2, -1);
                }
            } catch (NumberFormatException unused3) {
                Double.parseDouble(str);
                return new Pair<>(12, -1);
            }
        }
    }

    private void g(b bVar) throws IOException {
        bVar.skipBytes(l7.length);
        byte[] bArr = new byte[bVar.available()];
        bVar.readFully(bArr);
        this.p = l7.length;
        a(bArr, 0);
    }

    public ExifInterface(@NonNull InputStream inputStream) throws IOException {
        this(inputStream, 0);
    }

    public ExifInterface(@NonNull InputStream inputStream, int i) throws IOException {
        e[][] eVarArr = c7;
        this.f = new HashMap[eVarArr.length];
        this.g = new HashSet(eVarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f1251a = null;
            if (i == 1) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
                if (!b(bufferedInputStream)) {
                    Log.w(v, "Given data does not follow the structure of an Exif-only data.");
                    return;
                }
                this.e = true;
                this.f1253c = null;
                this.f1252b = null;
                inputStream = bufferedInputStream;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f1253c = (AssetManager.AssetInputStream) inputStream;
                this.f1252b = null;
            } else {
                if (inputStream instanceof FileInputStream) {
                    FileInputStream fileInputStream = (FileInputStream) inputStream;
                    if (b(fileInputStream.getFD())) {
                        this.f1253c = null;
                        this.f1252b = fileInputStream.getFD();
                    }
                }
                this.f1253c = null;
                this.f1252b = null;
            }
            a(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }

    private void c(InputStream inputStream, OutputStream outputStream) throws IOException {
        Throwable th;
        if (w) {
            Log.d(v, "savePngAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        c cVar = new c(outputStream, ByteOrder.BIG_ENDIAN);
        a(dataInputStream, cVar, S5.length);
        int i = this.p;
        if (i == 0) {
            int readInt = dataInputStream.readInt();
            cVar.writeInt(readInt);
            a(dataInputStream, cVar, readInt + 4 + 4);
        } else {
            a(dataInputStream, cVar, ((i - S5.length) - 4) - 4);
            dataInputStream.skipBytes(dataInputStream.readInt() + 4 + 4);
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                c cVar2 = new c(byteArrayOutputStream, ByteOrder.BIG_ENDIAN);
                a(cVar2);
                byte[] byteArray = ((ByteArrayOutputStream) cVar2.o0).toByteArray();
                cVar.write(byteArray);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArray, 4, byteArray.length - 4);
                cVar.writeInt((int) crc32.getValue());
                a((Closeable) byteArrayOutputStream);
                a(dataInputStream, cVar);
            } catch (Throwable th2) {
                th = th2;
                a((Closeable) byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static boolean b(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(l7.length);
        byte[] bArr = new byte[l7.length];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i = 0;
        while (true) {
            byte[] bArr2 = l7;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    private void d(InputStream inputStream, OutputStream outputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        Exception e8;
        int i;
        int i8;
        int i9;
        int i10;
        if (w) {
            Log.d(v, "saveWebpAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        b bVar = new b(inputStream, ByteOrder.LITTLE_ENDIAN);
        c cVar = new c(outputStream, ByteOrder.LITTLE_ENDIAN);
        a(bVar, cVar, Y5.length);
        bVar.skipBytes(Z5.length + 4);
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
            }
        } catch (Exception e9) {
            e8 = e9;
        }
        try {
            c cVar2 = new c(byteArrayOutputStream, ByteOrder.LITTLE_ENDIAN);
            if (this.p != 0) {
                a(bVar, cVar2, ((this.p - ((Y5.length + 4) + Z5.length)) - 4) - 4);
                bVar.skipBytes(4);
                bVar.skipBytes(bVar.readInt());
                a(cVar2);
            } else {
                byte[] bArr = new byte[4];
                if (bVar.read(bArr) == bArr.length) {
                    boolean z8 = true;
                    if (Arrays.equals(bArr, e6)) {
                        int readInt = bVar.readInt();
                        byte[] bArr2 = new byte[readInt % 2 == 1 ? readInt + 1 : readInt];
                        bVar.read(bArr2);
                        bArr2[0] = (byte) (8 | bArr2[0]);
                        if (((bArr2[0] >> 1) & 1) != 1) {
                            z8 = false;
                        }
                        cVar2.write(e6);
                        cVar2.writeInt(readInt);
                        cVar2.write(bArr2);
                        if (z8) {
                            a(bVar, cVar2, h6, null);
                            while (true) {
                                byte[] bArr3 = new byte[4];
                                inputStream.read(bArr3);
                                if (!Arrays.equals(bArr3, i6)) {
                                    break;
                                }
                                a(bVar, cVar2, bArr3);
                            }
                            a(cVar2);
                        } else {
                            a(bVar, cVar2, g6, f6);
                            a(cVar2);
                        }
                    } else if (Arrays.equals(bArr, g6) || Arrays.equals(bArr, f6)) {
                        int readInt2 = bVar.readInt();
                        int i11 = readInt2 % 2 == 1 ? readInt2 + 1 : readInt2;
                        byte[] bArr4 = new byte[3];
                        if (Arrays.equals(bArr, g6)) {
                            bVar.read(bArr4);
                            byte[] bArr5 = new byte[3];
                            if (bVar.read(bArr5) != bArr5.length || !Arrays.equals(c6, bArr5)) {
                                throw new IOException("Encountered error while checking VP8 signature");
                            }
                            int readInt3 = bVar.readInt();
                            i9 = (readInt3 << 18) >> 18;
                            i = (readInt3 << 2) >> 18;
                            i11 -= (bArr4.length + bArr5.length) + 4;
                            i10 = readInt3;
                            i8 = 0;
                        } else if (!Arrays.equals(bArr, f6)) {
                            i10 = 0;
                            i9 = 0;
                            i8 = 0;
                            i = 0;
                        } else if (bVar.readByte() == 47) {
                            i10 = bVar.readInt();
                            i9 = ((i10 << 18) >> 18) + 1;
                            i = 1 + ((i10 << 4) >> 18);
                            i8 = i10 & 8;
                            i11 -= 5;
                        } else {
                            throw new IOException("Encountered error while checking VP8L signature");
                        }
                        cVar2.write(e6);
                        cVar2.writeInt(10);
                        byte[] bArr6 = new byte[10];
                        bArr6[0] = (byte) (bArr6[0] | 8);
                        bArr6[0] = (byte) ((i8 << 4) | bArr6[0]);
                        int i12 = i9 - 1;
                        int i13 = i - 1;
                        bArr6[4] = (byte) i12;
                        bArr6[5] = (byte) (i12 >> 8);
                        bArr6[6] = (byte) (i12 >> 16);
                        bArr6[7] = (byte) i13;
                        bArr6[8] = (byte) (i13 >> 8);
                        bArr6[9] = (byte) (i13 >> 16);
                        cVar2.write(bArr6);
                        cVar2.write(bArr);
                        cVar2.writeInt(readInt2);
                        if (Arrays.equals(bArr, g6)) {
                            cVar2.write(bArr4);
                            cVar2.write(c6);
                            cVar2.writeInt(i10);
                        } else if (Arrays.equals(bArr, f6)) {
                            cVar2.write(47);
                            cVar2.writeInt(i10);
                        }
                        a(bVar, cVar2, i11);
                        a(cVar2);
                    }
                } else {
                    throw new IOException("Encountered invalid length while parsing WebP chunk type");
                }
            }
            a(bVar, cVar2);
            cVar.writeInt(byteArrayOutputStream.size() + Z5.length);
            cVar.write(Z5);
            byteArrayOutputStream.writeTo(cVar);
            a((Closeable) byteArrayOutputStream);
        } catch (Exception e10) {
            e8 = e10;
            throw new IOException("Failed to save WebP file", e8);
        } catch (Throwable th3) {
            th = th3;
            a((Closeable) byteArrayOutputStream);
            throw th;
        }
    }

    private void b(b bVar) throws IOException {
        e(bVar);
        d dVar = this.f[1].get(j0);
        if (dVar != null) {
            b bVar2 = new b(dVar.f1258d);
            bVar2.a(this.h);
            byte[] bArr = new byte[L5.length];
            bVar2.readFully(bArr);
            bVar2.m(0L);
            byte[] bArr2 = new byte[M5.length];
            bVar2.readFully(bArr2);
            if (Arrays.equals(bArr, L5)) {
                bVar2.m(8L);
            } else if (Arrays.equals(bArr2, M5)) {
                bVar2.m(12L);
            }
            b(bVar2, 6);
            d dVar2 = this.f[7].get(k2);
            d dVar3 = this.f[7].get(l2);
            if (!(dVar2 == null || dVar3 == null)) {
                this.f[5].put(N, dVar2);
                this.f[5].put(O, dVar3);
            }
            d dVar4 = this.f[8].get(m2);
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.d(this.h);
                if (iArr == null || iArr.length != 4) {
                    Log.w(v, "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                } else if (iArr[2] > iArr[0] && iArr[3] > iArr[1]) {
                    int i = (iArr[2] - iArr[0]) + 1;
                    int i8 = (iArr[3] - iArr[1]) + 1;
                    if (i < i8) {
                        int i9 = i + i8;
                        i8 = i9 - i8;
                        i = i9 - i8;
                    }
                    d b8 = d.b(i, this.h);
                    d b9 = d.b(i8, this.h);
                    this.f[0].put(x, b8);
                    this.f[0].put(y, b9);
                }
            }
        }
    }

    private void c(b bVar, int i) throws IOException {
        d dVar = this.f[i].get(y);
        d dVar2 = this.f[i].get(x);
        if (dVar == null || dVar2 == null) {
            d dVar3 = this.f[i].get(N);
            d dVar4 = this.f[i].get(O);
            if (dVar3 != null && dVar4 != null) {
                int b8 = dVar3.b(this.h);
                int b9 = dVar3.b(this.h);
                bVar.m(b8);
                byte[] bArr = new byte[b9];
                bVar.read(bArr);
                a(new b(bArr), b8, i);
            }
        }
    }

    private void b(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (w) {
            Log.d(v, "saveJpegAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        c cVar = new c(outputStream, ByteOrder.BIG_ENDIAN);
        if (dataInputStream.readByte() == -1) {
            cVar.writeByte(-1);
            if (dataInputStream.readByte() == -40) {
                cVar.writeByte(-40);
                d dVar = null;
                if (a(t2) != null && this.u) {
                    dVar = this.f[0].remove(t2);
                }
                cVar.writeByte(-1);
                cVar.writeByte(-31);
                a(cVar);
                if (dVar != null) {
                    this.f[0].put(t2, dVar);
                }
                byte[] bArr = new byte[4096];
                while (dataInputStream.readByte() == -1) {
                    byte readByte = dataInputStream.readByte();
                    if (readByte == -39 || readByte == -38) {
                        cVar.writeByte(-1);
                        cVar.writeByte(readByte);
                        a(dataInputStream, cVar);
                        return;
                    } else if (readByte != -31) {
                        cVar.writeByte(-1);
                        cVar.writeByte(readByte);
                        int readUnsignedShort = dataInputStream.readUnsignedShort();
                        cVar.h(readUnsignedShort);
                        int i = readUnsignedShort - 2;
                        if (i >= 0) {
                            while (i > 0) {
                                int read = dataInputStream.read(bArr, 0, Math.min(i, bArr.length));
                                if (read >= 0) {
                                    cVar.write(bArr, 0, read);
                                    i -= read;
                                }
                            }
                        } else {
                            throw new IOException("Invalid length");
                        }
                    } else {
                        int readUnsignedShort2 = dataInputStream.readUnsignedShort() - 2;
                        if (readUnsignedShort2 >= 0) {
                            byte[] bArr2 = new byte[6];
                            if (readUnsignedShort2 >= 6) {
                                if (dataInputStream.read(bArr2) != 6) {
                                    throw new IOException("Invalid exif");
                                } else if (Arrays.equals(bArr2, l7)) {
                                    int i8 = readUnsignedShort2 - 6;
                                    if (dataInputStream.skipBytes(i8) != i8) {
                                        throw new IOException("Invalid length");
                                    }
                                }
                            }
                            cVar.writeByte(-1);
                            cVar.writeByte(readByte);
                            cVar.h(readUnsignedShort2 + 2);
                            if (readUnsignedShort2 >= 6) {
                                readUnsignedShort2 -= 6;
                                cVar.write(bArr2);
                            }
                            while (readUnsignedShort2 > 0) {
                                int read2 = dataInputStream.read(bArr, 0, Math.min(readUnsignedShort2, bArr.length));
                                if (read2 >= 0) {
                                    cVar.write(bArr, 0, read2);
                                    readUnsignedShort2 -= read2;
                                }
                            }
                        } else {
                            throw new IOException("Invalid length");
                        }
                    }
                }
                throw new IOException("Invalid marker");
            }
            throw new IOException("Invalid marker");
        }
        throw new IOException("Invalid marker");
    }

    public void a(int i) {
        if (i % 90 == 0) {
            int a8 = a(C, 1);
            int i8 = 0;
            if (M2.contains(Integer.valueOf(a8))) {
                int indexOf = (M2.indexOf(Integer.valueOf(a8)) + (i / 90)) % 4;
                if (indexOf < 0) {
                    i8 = 4;
                }
                i8 = M2.get(indexOf + i8).intValue();
            } else if (N2.contains(Integer.valueOf(a8))) {
                int indexOf2 = (N2.indexOf(Integer.valueOf(a8)) + (i / 90)) % 4;
                if (indexOf2 < 0) {
                    i8 = 4;
                }
                i8 = N2.get(indexOf2 + i8).intValue();
            }
            a(C, Integer.toString(i8));
            return;
        }
        throw new IllegalArgumentException("degree should be a multiple of 90");
    }

    private void d(b bVar, int i) throws IOException {
        d dVar;
        d dVar2;
        d dVar3 = this.f[i].get(i2);
        d dVar4 = this.f[i].get(q2);
        d dVar5 = this.f[i].get(o2);
        d dVar6 = this.f[i].get(n2);
        d dVar7 = this.f[i].get(p2);
        if (dVar3 != null) {
            if (dVar3.f1255a == 5) {
                f[] fVarArr = (f[]) dVar3.d(this.h);
                if (fVarArr == null || fVarArr.length != 2) {
                    Log.w(v, "Invalid crop size values. cropSize=" + Arrays.toString(fVarArr));
                    return;
                }
                dVar2 = d.b(fVarArr[0], this.h);
                dVar = d.b(fVarArr[1], this.h);
            } else {
                int[] iArr = (int[]) dVar3.d(this.h);
                if (iArr == null || iArr.length != 2) {
                    Log.w(v, "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                dVar2 = d.b(iArr[0], this.h);
                dVar = d.b(iArr[1], this.h);
            }
            this.f[i].put(x, dVar2);
            this.f[i].put(y, dVar);
        } else if (dVar4 == null || dVar5 == null || dVar6 == null || dVar7 == null) {
            c(bVar, i);
        } else {
            int b8 = dVar4.b(this.h);
            int b9 = dVar6.b(this.h);
            int b10 = dVar7.b(this.h);
            int b11 = dVar5.b(this.h);
            if (b9 > b8 && b10 > b11) {
                d b12 = d.b(b9 - b8, this.h);
                d b13 = d.b(b10 - b11, this.h);
                this.f[i].put(y, b12);
                this.f[i].put(x, b13);
            }
        }
    }

    public void a() {
        int i = 1;
        switch (a(C, 1)) {
            case 1:
                i = 2;
                break;
            case 2:
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 3;
                break;
            case 5:
                i = 6;
                break;
            case 6:
                i = 5;
                break;
            case 7:
                i = 8;
                break;
            case 8:
                i = 7;
                break;
            default:
                i = 0;
                break;
        }
        a(C, Integer.toString(i));
    }

    private void a(@NonNull InputStream inputStream) {
        if (inputStream != null) {
            for (int i = 0; i < c7.length; i++) {
                try {
                    try {
                        this.f[i] = new HashMap<>();
                    } catch (IOException e8) {
                        if (w) {
                            Log.w(v, "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e8);
                        }
                        r();
                        if (!w) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    r();
                    if (w) {
                        t();
                    }
                    throw th;
                }
            }
            if (!this.e) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
                this.f1254d = a(bufferedInputStream);
                inputStream = bufferedInputStream;
            }
            b bVar = new b(inputStream);
            if (!this.e) {
                switch (this.f1254d) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 11:
                        e(bVar);
                        break;
                    case 4:
                        a(bVar, 0, 0);
                        r();
                        if (w) {
                            t();
                            return;
                        }
                        return;
                    case 7:
                        b(bVar);
                        break;
                    case 9:
                        d(bVar);
                        r();
                        if (w) {
                            t();
                            return;
                        }
                        return;
                    case 10:
                        f(bVar);
                        r();
                        if (w) {
                            t();
                            return;
                        }
                        return;
                    case 12:
                        a(bVar);
                        break;
                    case 13:
                        c(bVar);
                        r();
                        if (w) {
                            t();
                            return;
                        }
                        return;
                    case 14:
                        h(bVar);
                        r();
                        if (w) {
                            t();
                            return;
                        }
                        return;
                }
            } else {
                g(bVar);
            }
            bVar.m(this.p);
            j(bVar);
            r();
            if (!w) {
                return;
            }
            t();
            return;
        }
        throw new NullPointerException("inputstream shouldn't be null");
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x027f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(androidx.exifinterface.media.ExifInterface.b r28, int r29) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1055
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.b(androidx.exifinterface.media.ExifInterface$b, int):void");
    }

    @Deprecated
    public boolean a(float[] fArr) {
        double[] g = g();
        if (g == null) {
            return false;
        }
        fArr[0] = (float) g[0];
        fArr[1] = (float) g[1];
        return true;
    }

    public void a(Location location) {
        if (location != null) {
            a(Y1, location.getProvider());
            a(location.getLatitude(), location.getLongitude());
            b(location.getAltitude());
            a(J1, "K");
            a(K1, new f((location.getSpeed() * ((float) TimeUnit.HOURS.toSeconds(1L))) / 1000.0f).toString());
            String[] split = m6.format(new Date(location.getTime())).split("\\s+", -1);
            a(a2, split[0]);
            a(E1, split[1]);
        }
    }

    public void a(double d8, double d9) {
        if (d8 < -90.0d || d8 > 90.0d || Double.isNaN(d8)) {
            throw new IllegalArgumentException("Latitude value " + d8 + " is not valid.");
        } else if (d9 < -180.0d || d9 > 180.0d || Double.isNaN(d9)) {
            throw new IllegalArgumentException("Longitude value " + d9 + " is not valid.");
        } else {
            a(y1, d8 >= 0.0d ? "N" : R4);
            a(z1, c(Math.abs(d8)));
            a(A1, d9 >= 0.0d ? S4 : T4);
            a(B1, c(Math.abs(d9)));
        }
    }

    public double a(double d8) {
        double a8 = a(D1, -1.0d);
        int a9 = a(C1, -1);
        if (a8 < 0.0d || a9 < 0) {
            return d8;
        }
        int i = 1;
        if (a9 == 1) {
            i = -1;
        }
        return a8 * i;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void a(@NonNull Long l) {
        a(U, m6.format(new Date(l.longValue())));
        a(r0, Long.toString(l.longValue() % 1000));
    }

    private static Long a(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        if (str != null && V7.matcher(str).matches()) {
            ParsePosition parsePosition = new ParsePosition(0);
            try {
                Date parse = m6.parse(str, parsePosition);
                if (parse == null && (parse = n6.parse(str, parsePosition)) == null) {
                    return null;
                }
                long time = parse.getTime();
                if (str3 != null) {
                    int i = 1;
                    String substring = str3.substring(0, 1);
                    int parseInt = Integer.parseInt(str3.substring(1, 3));
                    int parseInt2 = Integer.parseInt(str3.substring(4, 6));
                    if (("+".equals(substring) || "-".equals(substring)) && ":".equals(str3.substring(3, 4)) && parseInt <= 14) {
                        int i8 = ((parseInt * 60) + parseInt2) * 60 * 1000;
                        if (!"-".equals(substring)) {
                            i = -1;
                        }
                        time += i8 * i;
                    }
                }
                if (str2 != null) {
                    try {
                        long parseLong = Long.parseLong(str2);
                        while (parseLong > 1000) {
                            parseLong /= 10;
                        }
                        time += parseLong;
                    } catch (NumberFormatException unused) {
                    }
                }
                return Long.valueOf(time);
            } catch (IllegalArgumentException unused2) {
            }
        }
        return null;
    }

    private int a(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (c(bArr)) {
            return 4;
        }
        if (f(bArr)) {
            return 9;
        }
        if (b(bArr)) {
            return 12;
        }
        if (d(bArr)) {
            return 7;
        }
        if (g(bArr)) {
            return 10;
        }
        if (e(bArr)) {
            return 13;
        }
        return h(bArr) ? 14 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c0 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(androidx.exifinterface.media.ExifInterface.b r22, int r23, int r24) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.a(androidx.exifinterface.media.ExifInterface$b, int, int):void");
    }

    private void b(b bVar, HashMap hashMap) throws IOException {
        d dVar = (d) hashMap.get(K);
        d dVar2 = (d) hashMap.get(M);
        if (dVar != null && dVar2 != null) {
            long[] a8 = a(dVar.d(this.h));
            long[] a9 = a(dVar2.d(this.h));
            if (a8 == null || a8.length == 0) {
                Log.w(v, "stripOffsets should not be null or have zero length.");
            } else if (a9 == null || a9.length == 0) {
                Log.w(v, "stripByteCounts should not be null or have zero length.");
            } else if (a8.length != a9.length) {
                Log.w(v, "stripOffsets and stripByteCounts should have same length.");
            } else {
                long j = 0;
                for (long j8 : a9) {
                    j += j8;
                }
                byte[] bArr = new byte[(int) j];
                int i = 1;
                this.k = true;
                this.j = true;
                this.i = true;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                while (i8 < a8.length) {
                    int i11 = (int) a8[i8];
                    int i12 = (int) a9[i8];
                    if (i8 < a8.length - i && i11 + i12 != a8[i8 + 1]) {
                        this.k = false;
                    }
                    int i13 = i11 - i9;
                    if (i13 < 0) {
                        Log.d(v, "Invalid strip offset value");
                        return;
                    }
                    long j9 = i13;
                    if (bVar.skip(j9) != j9) {
                        Log.d(v, "Failed to skip " + i13 + " bytes.");
                        return;
                    }
                    int i14 = i9 + i13;
                    byte[] bArr2 = new byte[i12];
                    if (bVar.read(bArr2) != i12) {
                        Log.d(v, "Failed to read " + i12 + " bytes.");
                        return;
                    }
                    i9 = i14 + i12;
                    System.arraycopy(bArr2, 0, bArr, i10, bArr2.length);
                    i10 += bArr2.length;
                    i8++;
                    i = 1;
                }
                this.n = bArr;
                if (this.k) {
                    this.l = (int) a8[0];
                    this.m = bArr.length;
                }
            }
        }
    }

    private boolean b(HashMap hashMap) throws IOException {
        d dVar = (d) hashMap.get(y);
        d dVar2 = (d) hashMap.get(x);
        if (dVar == null || dVar2 == null) {
            return false;
        }
        return dVar.b(this.h) <= 512 && dVar2.b(this.h) <= 512;
    }

    private void a(b bVar) throws IOException {
        String str;
        String str2;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                mediaMetadataRetriever.setDataSource(new a(bVar));
            } else if (this.f1252b != null) {
                mediaMetadataRetriever.setDataSource(this.f1252b);
            } else if (this.f1251a != null) {
                mediaMetadataRetriever.setDataSource(this.f1251a);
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
                this.f[0].put(x, d.b(Integer.parseInt(str3), this.h));
            }
            if (str2 != null) {
                this.f[0].put(y, d.b(Integer.parseInt(str2), this.h));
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
                this.f[0].put(C, d.b(i, this.h));
            }
            if (!(extractMetadata == null || extractMetadata2 == null)) {
                int parseInt2 = Integer.parseInt(extractMetadata);
                int parseInt3 = Integer.parseInt(extractMetadata2);
                if (parseInt3 > 6) {
                    bVar.m(parseInt2);
                    byte[] bArr = new byte[6];
                    if (bVar.read(bArr) == 6) {
                        int i8 = parseInt2 + 6;
                        int i9 = parseInt3 - 6;
                        if (Arrays.equals(bArr, l7)) {
                            byte[] bArr2 = new byte[i9];
                            if (bVar.read(bArr2) == i9) {
                                this.p = i8;
                                a(bArr2, 0);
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
            if (w) {
                Log.d(v, "Heif meta: " + str3 + "x" + str2 + ", rotation " + str);
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    private void a(b bVar, c cVar, byte[] bArr, byte[] bArr2) throws IOException {
        String str;
        while (true) {
            byte[] bArr3 = new byte[4];
            if (bVar.read(bArr3) != bArr3.length) {
                StringBuilder sb = new StringBuilder();
                sb.append("Encountered invalid length while copying WebP chunks up tochunk type ");
                sb.append(new String(bArr, k7));
                if (bArr2 == null) {
                    str = "";
                } else {
                    str = " or " + new String(bArr2, k7);
                }
                sb.append(str);
                throw new IOException(sb.toString());
            }
            a(bVar, cVar, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    private void a(b bVar, c cVar, byte[] bArr) throws IOException {
        int readInt = bVar.readInt();
        cVar.write(bArr);
        cVar.writeInt(readInt);
        if (readInt % 2 == 1) {
            readInt++;
        }
        a(bVar, cVar, readInt);
    }

    private void a(byte[] bArr, int i) throws IOException {
        b bVar = new b(bArr);
        a(bVar, bArr.length);
        b(bVar, i);
    }

    private void a(b bVar, int i) throws IOException {
        this.h = i(bVar);
        bVar.a(this.h);
        int readUnsignedShort = bVar.readUnsignedShort();
        int i8 = this.f1254d;
        if (i8 == 7 || i8 == 10 || readUnsignedShort == 42) {
            int readInt = bVar.readInt();
            if (readInt < 8 || readInt >= i) {
                throw new IOException("Invalid first Ifd offset: " + readInt);
            }
            int i9 = readInt - 8;
            if (i9 > 0 && bVar.skipBytes(i9) != i9) {
                throw new IOException("Couldn't jump to first Ifd: " + i9);
            }
            return;
        }
        throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
    }

    private void a(b bVar, HashMap hashMap) throws IOException {
        d dVar = (d) hashMap.get(N);
        d dVar2 = (d) hashMap.get(O);
        if (dVar != null && dVar2 != null) {
            int b8 = dVar.b(this.h);
            int b9 = dVar2.b(this.h);
            if (this.f1254d == 7) {
                b8 += this.q;
            }
            int min = Math.min(b9, bVar.Q() - b8);
            if (b8 > 0 && min > 0) {
                this.i = true;
                if (this.f1251a == null && this.f1253c == null && this.f1252b == null) {
                    byte[] bArr = new byte[min];
                    bVar.skip(b8);
                    bVar.read(bArr);
                    this.n = bArr;
                }
                this.l = b8;
                this.m = min;
            }
            if (w) {
                Log.d(v, "Setting thumbnail attributes with offset: " + b8 + ", length: " + min);
            }
        }
    }

    private boolean a(HashMap hashMap) throws IOException {
        d dVar;
        int b8;
        d dVar2 = (d) hashMap.get(z);
        if (dVar2 != null) {
            int[] iArr = (int[]) dVar2.d(this.h);
            if (Arrays.equals(r5, iArr)) {
                return true;
            }
            if (this.f1254d == 3 && (dVar = (d) hashMap.get(B)) != null && (((b8 = dVar.b(this.h)) == 1 && Arrays.equals(iArr, t5)) || (b8 == 6 && Arrays.equals(iArr, r5)))) {
                return true;
            }
        }
        if (!w) {
            return false;
        }
        Log.d(v, "Unsupported data type value");
        return false;
    }

    private int a(c cVar) throws IOException {
        e[][] eVarArr = c7;
        int[] iArr = new int[eVarArr.length];
        int[] iArr2 = new int[eVarArr.length];
        for (e eVar : d7) {
            i(eVar.f1260b);
        }
        i(e7.f1260b);
        i(f7.f1260b);
        for (int i = 0; i < c7.length; i++) {
            for (Object obj : this.f[i].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.f[i].remove(entry.getKey());
                }
            }
        }
        if (!this.f[1].isEmpty()) {
            this.f[0].put(d7[1].f1260b, d.a(0L, this.h));
        }
        int i8 = 2;
        if (!this.f[2].isEmpty()) {
            this.f[0].put(d7[2].f1260b, d.a(0L, this.h));
        }
        if (!this.f[3].isEmpty()) {
            this.f[1].put(d7[3].f1260b, d.a(0L, this.h));
        }
        if (this.i) {
            this.f[4].put(e7.f1260b, d.a(0L, this.h));
            this.f[4].put(f7.f1260b, d.a(this.m, this.h));
        }
        for (int i9 = 0; i9 < c7.length; i9++) {
            int i10 = 0;
            for (Map.Entry<String, d> entry2 : this.f[i9].entrySet()) {
                int a8 = entry2.getValue().a();
                if (a8 > 4) {
                    i10 += a8;
                }
            }
            iArr2[i9] = iArr2[i9] + i10;
        }
        int i11 = 8;
        for (int i12 = 0; i12 < c7.length; i12++) {
            if (!this.f[i12].isEmpty()) {
                iArr[i12] = i11;
                i11 += (this.f[i12].size() * 12) + 2 + 4 + iArr2[i12];
            }
        }
        if (this.i) {
            this.f[4].put(e7.f1260b, d.a(i11, this.h));
            this.l = i11;
            i11 += this.m;
        }
        if (this.f1254d == 4) {
            i11 += 8;
        }
        if (w) {
            for (int i13 = 0; i13 < c7.length; i13++) {
                Log.d(v, String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i13), Integer.valueOf(iArr[i13]), Integer.valueOf(this.f[i13].size()), Integer.valueOf(iArr2[i13]), Integer.valueOf(i11)));
            }
        }
        if (!this.f[1].isEmpty()) {
            this.f[0].put(d7[1].f1260b, d.a(iArr[1], this.h));
        }
        if (!this.f[2].isEmpty()) {
            this.f[0].put(d7[2].f1260b, d.a(iArr[2], this.h));
        }
        if (!this.f[3].isEmpty()) {
            this.f[1].put(d7[3].f1260b, d.a(iArr[3], this.h));
        }
        int i14 = this.f1254d;
        if (i14 == 4) {
            cVar.h(i11);
            cVar.write(l7);
        } else if (i14 == 13) {
            cVar.writeInt(i11);
            cVar.write(T5);
        } else if (i14 == 14) {
            cVar.write(b6);
            cVar.writeInt(i11);
        }
        cVar.a(this.h == ByteOrder.BIG_ENDIAN ? p6 : o6);
        cVar.a(this.h);
        cVar.h(42);
        cVar.m(8L);
        int i15 = 0;
        while (i15 < c7.length) {
            if (!this.f[i15].isEmpty()) {
                cVar.h(this.f[i15].size());
                int size = iArr[i15] + i8 + (this.f[i15].size() * 12) + 4;
                for (Map.Entry<String, d> entry3 : this.f[i15].entrySet()) {
                    int i16 = h7[i15].get(entry3.getKey()).f1259a;
                    d value = entry3.getValue();
                    int a9 = value.a();
                    cVar.h(i16);
                    cVar.h(value.f1255a);
                    cVar.writeInt(value.f1256b);
                    if (a9 > 4) {
                        cVar.m(size);
                        size += a9;
                    } else {
                        cVar.write(value.f1258d);
                        if (a9 < 4) {
                            while (a9 < 4) {
                                cVar.writeByte(0);
                                a9++;
                            }
                        }
                    }
                }
                if (i15 != 0 || this.f[4].isEmpty()) {
                    cVar.m(0L);
                } else {
                    cVar.m(iArr[4]);
                }
                for (Map.Entry<String, d> entry4 : this.f[i15].entrySet()) {
                    byte[] bArr = entry4.getValue().f1258d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
            i15++;
            i8 = 2;
        }
        if (this.i) {
            cVar.write(k());
        }
        if (this.f1254d == 14 && i11 % 2 == 1) {
            cVar.writeByte(0);
        }
        cVar.a(ByteOrder.BIG_ENDIAN);
        return i11;
    }

    private void a(int i, int i8) throws IOException {
        if (!this.f[i].isEmpty() && !this.f[i8].isEmpty()) {
            d dVar = this.f[i].get(y);
            d dVar2 = this.f[i].get(x);
            d dVar3 = this.f[i8].get(y);
            d dVar4 = this.f[i8].get(x);
            if (dVar == null || dVar2 == null) {
                if (w) {
                    Log.d(v, "First image does not contain valid size information");
                }
            } else if (dVar3 != null && dVar4 != null) {
                int b8 = dVar.b(this.h);
                int b9 = dVar2.b(this.h);
                int b10 = dVar3.b(this.h);
                int b11 = dVar4.b(this.h);
                if (b8 < b10 && b9 < b11) {
                    HashMap<String, d>[] hashMapArr = this.f;
                    HashMap<String, d> hashMap = hashMapArr[i];
                    hashMapArr[i] = hashMapArr[i8];
                    hashMapArr[i8] = hashMap;
                }
            } else if (w) {
                Log.d(v, "Second image does not contain valid size information");
            }
        } else if (w) {
            Log.d(v, "Cannot perform swap since only one image data exists");
        }
    }

    private static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e8) {
                throw e8;
            } catch (Exception unused) {
            }
        }
    }

    private static void a(FileDescriptor fileDescriptor) {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                Os.close(fileDescriptor);
            } catch (Exception unused) {
                Log.e(v, "Error closing fd.");
            }
        } else {
            Log.e(v, "closeFileDescriptor is called in API < 21, which must be wrong.");
        }
    }

    private static int a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        int i = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return i;
            }
            i += read;
            outputStream.write(bArr, 0, read);
        }
    }

    private static void a(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[8192];
        while (i > 0) {
            int min = Math.min(i, 8192);
            int read = inputStream.read(bArr, 0, min);
            if (read == min) {
                i -= read;
                outputStream.write(bArr, 0, read);
            } else {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
        }
    }

    private static long[] a(Object obj) {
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

    private static boolean a(byte[] bArr, byte[] bArr2) {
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

    private static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            sb.append(String.format("%02x", Byte.valueOf(bArr[i])));
        }
        return sb.toString();
    }
}
