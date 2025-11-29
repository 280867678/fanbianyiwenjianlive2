package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.InputDeviceCompat;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C2061C;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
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
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class ExifInterface {

    /* renamed from: H */
    public static final String f4478H = "Gamma";
    @Deprecated

    /* renamed from: Y */
    public static final String f4495Y = "ISOSpeedRatings";

    /* renamed from: aQ */
    public static final String f4514aQ = "CameraOwnerName";

    /* renamed from: aR */
    public static final String f4515aR = "BodySerialNumber";

    /* renamed from: aS */
    public static final String f4516aS = "LensSpecification";

    /* renamed from: aT */
    public static final String f4517aT = "LensMake";

    /* renamed from: aU */
    public static final String f4518aU = "LensModel";

    /* renamed from: aV */
    public static final String f4519aV = "LensSerialNumber";

    /* renamed from: ab */
    public static final String f4525ab = "SensitivityType";

    /* renamed from: ac */
    public static final String f4526ac = "StandardOutputSensitivity";

    /* renamed from: ad */
    public static final String f4527ad = "RecommendedExposureIndex";

    /* renamed from: ae */
    public static final String f4528ae = "ISOSpeed";

    /* renamed from: af */
    public static final String f4529af = "ISOSpeedLatitudeyyy";

    /* renamed from: ag */
    public static final String f4530ag = "ISOSpeedLatitudezzz";

    /* renamed from: bB */
    public static final String f4552bB = "GPSHPositioningError";

    /* renamed from: bT */
    public static final int f4570bT = 0;

    /* renamed from: bU */
    public static final int f4571bU = 1;

    /* renamed from: bV */
    public static final int f4572bV = 2;

    /* renamed from: bW */
    public static final int f4573bW = 3;

    /* renamed from: bX */
    public static final int f4574bX = 4;

    /* renamed from: bY */
    public static final int f4575bY = 5;

    /* renamed from: bZ */
    public static final int f4576bZ = 6;

    /* renamed from: cA */
    public static final short f4604cA = 7;

    /* renamed from: cB */
    public static final short f4605cB = 0;

    /* renamed from: cC */
    public static final short f4606cC = 1;

    /* renamed from: cD */
    public static final short f4607cD = 2;

    /* renamed from: cE */
    public static final short f4608cE = 3;

    /* renamed from: cF */
    public static final short f4609cF = 4;

    /* renamed from: cG */
    public static final short f4610cG = 5;

    /* renamed from: cH */
    public static final short f4611cH = 6;

    /* renamed from: cI */
    public static final short f4612cI = 255;

    /* renamed from: cJ */
    public static final short f4613cJ = 0;

    /* renamed from: cK */
    public static final short f4614cK = 1;

    /* renamed from: cL */
    public static final short f4615cL = 2;

    /* renamed from: cM */
    public static final short f4616cM = 3;

    /* renamed from: cN */
    public static final short f4617cN = 4;

    /* renamed from: cO */
    public static final short f4618cO = 9;

    /* renamed from: cP */
    public static final short f4619cP = 10;

    /* renamed from: cQ */
    public static final short f4620cQ = 11;

    /* renamed from: cR */
    public static final short f4621cR = 12;

    /* renamed from: cS */
    public static final short f4622cS = 13;

    /* renamed from: cT */
    public static final short f4623cT = 14;

    /* renamed from: cU */
    public static final short f4624cU = 15;

    /* renamed from: cV */
    public static final short f4625cV = 16;

    /* renamed from: cW */
    public static final short f4626cW = 17;

    /* renamed from: cX */
    public static final short f4627cX = 18;

    /* renamed from: cY */
    public static final short f4628cY = 19;

    /* renamed from: cZ */
    public static final short f4629cZ = 20;

    /* renamed from: ca */
    public static final int f4630ca = 7;

    /* renamed from: cb */
    public static final int f4631cb = 8;

    /* renamed from: cc */
    public static final short f4632cc = 1;

    /* renamed from: cd */
    public static final short f4633cd = 2;

    /* renamed from: ce */
    public static final short f4634ce = 1;

    /* renamed from: cf */
    public static final short f4635cf = 2;

    /* renamed from: cg */
    public static final short f4636cg = 2;

    /* renamed from: ch */
    public static final short f4637ch = 3;

    /* renamed from: ci */
    public static final int f4638ci = 1;

    /* renamed from: cj */
    public static final int f4639cj = 65535;

    /* renamed from: ck */
    public static final short f4640ck = 0;

    /* renamed from: cl */
    public static final short f4641cl = 1;

    /* renamed from: cm */
    public static final short f4642cm = 2;

    /* renamed from: cn */
    public static final short f4643cn = 3;

    /* renamed from: co */
    public static final short f4644co = 4;

    /* renamed from: cp */
    public static final short f4645cp = 5;

    /* renamed from: cq */
    public static final short f4646cq = 6;

    /* renamed from: cr */
    public static final short f4647cr = 7;

    /* renamed from: cs */
    public static final short f4648cs = 8;

    /* renamed from: ct */
    public static final short f4649ct = 0;

    /* renamed from: cu */
    public static final short f4650cu = 1;

    /* renamed from: cv */
    public static final short f4651cv = 2;

    /* renamed from: cw */
    public static final short f4652cw = 3;

    /* renamed from: cx */
    public static final short f4653cx = 4;

    /* renamed from: cy */
    public static final short f4654cy = 5;

    /* renamed from: cz */
    public static final short f4655cz = 6;

    /* renamed from: dA */
    public static final short f4657dA = 1;

    /* renamed from: dB */
    public static final short f4658dB = 0;

    /* renamed from: dC */
    public static final short f4659dC = 1;

    /* renamed from: dD */
    public static final short f4660dD = 2;
    @Deprecated

    /* renamed from: dE */
    public static final int f4661dE = 0;
    @Deprecated

    /* renamed from: dF */
    public static final int f4662dF = 1;

    /* renamed from: dG */
    public static final short f4663dG = 0;

    /* renamed from: dH */
    public static final short f4664dH = 1;

    /* renamed from: dI */
    public static final short f4665dI = 0;

    /* renamed from: dJ */
    public static final short f4666dJ = 1;

    /* renamed from: dK */
    public static final short f4667dK = 2;

    /* renamed from: dL */
    public static final short f4668dL = 3;

    /* renamed from: dM */
    public static final short f4669dM = 0;

    /* renamed from: dN */
    public static final short f4670dN = 1;

    /* renamed from: dO */
    public static final short f4671dO = 2;

    /* renamed from: dP */
    public static final short f4672dP = 3;

    /* renamed from: dQ */
    public static final short f4673dQ = 4;

    /* renamed from: dR */
    public static final short f4674dR = 0;

    /* renamed from: dS */
    public static final short f4675dS = 1;

    /* renamed from: dT */
    public static final short f4676dT = 2;

    /* renamed from: dU */
    public static final short f4677dU = 0;

    /* renamed from: dV */
    public static final short f4678dV = 0;

    /* renamed from: dW */
    public static final short f4679dW = 0;

    /* renamed from: dX */
    public static final short f4680dX = 0;

    /* renamed from: dY */
    public static final short f4681dY = 1;

    /* renamed from: dZ */
    public static final short f4682dZ = 2;

    /* renamed from: da */
    public static final short f4683da = 21;

    /* renamed from: db */
    public static final short f4684db = 22;

    /* renamed from: dc */
    public static final short f4685dc = 23;

    /* renamed from: dd */
    public static final short f4686dd = 24;

    /* renamed from: de */
    public static final short f4687de = 255;

    /* renamed from: df */
    public static final short f4688df = 1;

    /* renamed from: dg */
    public static final short f4689dg = 4;

    /* renamed from: dh */
    public static final short f4690dh = 6;

    /* renamed from: di */
    public static final short f4691di = 8;

    /* renamed from: dj */
    public static final short f4692dj = 16;

    /* renamed from: dk */
    public static final short f4693dk = 24;

    /* renamed from: dl */
    public static final short f4694dl = 32;

    /* renamed from: dm */
    public static final short f4695dm = 64;

    /* renamed from: dn */
    public static final short f4696dn = 1;

    /* renamed from: do */
    public static final short f4697do = 2;

    /* renamed from: dp */
    public static final short f4698dp = 3;

    /* renamed from: dq */
    public static final short f4699dq = 4;

    /* renamed from: dr */
    public static final short f4700dr = 5;

    /* renamed from: ds */
    public static final short f4701ds = 7;

    /* renamed from: dt */
    public static final short f4702dt = 8;

    /* renamed from: du */
    public static final short f4703du = 0;

    /* renamed from: dv */
    public static final short f4704dv = 1;

    /* renamed from: dw */
    public static final short f4705dw = 2;

    /* renamed from: dx */
    public static final short f4706dx = 3;

    /* renamed from: dy */
    public static final short f4707dy = 1;

    /* renamed from: dz */
    public static final short f4708dz = 0;

    /* renamed from: eA */
    public static final int f4710eA = 6;

    /* renamed from: eB */
    public static final int f4711eB = 7;

    /* renamed from: eC */
    public static final int f4712eC = 8;

    /* renamed from: eD */
    public static final int f4713eD = 32773;

    /* renamed from: eE */
    public static final int f4714eE = 34892;

    /* renamed from: eI */
    public static final int f4718eI = 0;

    /* renamed from: eJ */
    public static final int f4719eJ = 1;

    /* renamed from: eK */
    public static final int f4720eK = 2;

    /* renamed from: eL */
    public static final int f4721eL = 6;

    /* renamed from: eM */
    public static final int f4722eM = 0;

    /* renamed from: eN */
    public static final int f4723eN = 1;

    /* renamed from: eP */
    static final short f4725eP = 18761;

    /* renamed from: eQ */
    static final short f4726eQ = 19789;

    /* renamed from: eR */
    static final byte f4727eR = 42;

    /* renamed from: eV */
    static final int f4731eV = 0;

    /* renamed from: eW */
    static final int f4732eW = 4;

    /* renamed from: eX */
    static final int f4733eX = 5;

    /* renamed from: eY */
    static final C0551d[][] f4734eY;

    /* renamed from: ea */
    public static final short f4736ea = 0;

    /* renamed from: eb */
    public static final short f4737eb = 1;

    /* renamed from: ec */
    public static final short f4738ec = 2;

    /* renamed from: ed */
    public static final short f4739ed = 3;

    /* renamed from: ee */
    public static final String f4740ee = "N";

    /* renamed from: ef */
    public static final String f4741ef = "S";

    /* renamed from: eg */
    public static final String f4742eg = "E";

    /* renamed from: eh */
    public static final String f4743eh = "W";

    /* renamed from: ei */
    public static final short f4744ei = 0;

    /* renamed from: ej */
    public static final short f4745ej = 1;

    /* renamed from: ek */
    public static final String f4746ek = "A";

    /* renamed from: el */
    public static final String f4747el = "V";

    /* renamed from: em */
    public static final String f4748em = "2";

    /* renamed from: en */
    public static final String f4749en = "3";

    /* renamed from: eo */
    public static final String f4750eo = "K";

    /* renamed from: ep */
    public static final String f4751ep = "M";

    /* renamed from: eq */
    public static final String f4752eq = "N";

    /* renamed from: er */
    public static final String f4753er = "T";

    /* renamed from: es */
    public static final String f4754es = "M";

    /* renamed from: et */
    public static final String f4755et = "K";

    /* renamed from: eu */
    public static final String f4756eu = "M";

    /* renamed from: ev */
    public static final String f4757ev = "N";

    /* renamed from: ew */
    public static final short f4758ew = 0;

    /* renamed from: ex */
    public static final short f4759ex = 1;

    /* renamed from: ey */
    public static final int f4760ey = 1;

    /* renamed from: ez */
    public static final int f4761ez = 2;

    /* renamed from: fC */
    private static final int f4765fC = 8;

    /* renamed from: fD */
    private static final int f4766fD = 12;

    /* renamed from: fE */
    private static final short f4767fE = 85;

    /* renamed from: fF */
    private static final String f4768fF = "PENTAX";

    /* renamed from: fG */
    private static final int f4769fG = 6;

    /* renamed from: fI */
    private static final int f4771fI = 8;

    /* renamed from: fJ */
    private static final int f4772fJ = 1;

    /* renamed from: fK */
    private static final int f4773fK = 2;

    /* renamed from: fL */
    private static final int f4774fL = 3;

    /* renamed from: fM */
    private static final int f4775fM = 4;

    /* renamed from: fN */
    private static final int f4776fN = 5;

    /* renamed from: fO */
    private static final int f4777fO = 6;

    /* renamed from: fP */
    private static final int f4778fP = 7;

    /* renamed from: fQ */
    private static final int f4779fQ = 8;

    /* renamed from: fR */
    private static final int f4780fR = 9;

    /* renamed from: fS */
    private static final int f4781fS = 10;

    /* renamed from: fT */
    private static final int f4782fT = 11;

    /* renamed from: fU */
    private static final int f4783fU = 12;

    /* renamed from: fV */
    private static final int f4784fV = 13;

    /* renamed from: fb */
    static final byte f4790fb = -1;

    /* renamed from: fc */
    static final byte f4791fc = -31;

    /* renamed from: fd */
    static final byte f4792fd = -39;

    /* renamed from: fe */
    private static final String f4793fe = "ExifInterface";

    /* renamed from: ff */
    private static final boolean f4794ff = false;

    /* renamed from: fm */
    private static final String f4801fm = "HasThumbnail";

    /* renamed from: fn */
    private static final String f4802fn = "ThumbnailOffset";

    /* renamed from: fo */
    private static final String f4803fo = "ThumbnailLength";

    /* renamed from: fp */
    private static final String f4804fp = "ThumbnailData";

    /* renamed from: fq */
    private static final int f4805fq = 512;

    /* renamed from: ft */
    private static final int f4808ft = 5000;

    /* renamed from: fu */
    private static final String f4809fu = "FUJIFILMCCD-RAW";

    /* renamed from: fv */
    private static final int f4810fv = 84;

    /* renamed from: fw */
    private static final int f4811fw = 160;

    /* renamed from: fx */
    private static final int f4812fx = 4;

    /* renamed from: fy */
    private static final short f4813fy = 20306;

    /* renamed from: fz */
    private static final short f4814fz = 21330;

    /* renamed from: gA */
    private static final byte f4816gA = -58;

    /* renamed from: gB */
    private static final byte f4817gB = -57;

    /* renamed from: gC */
    private static final byte f4818gC = -55;

    /* renamed from: gD */
    private static final byte f4819gD = -54;

    /* renamed from: gE */
    private static final byte f4820gE = -53;

    /* renamed from: gF */
    private static final byte f4821gF = -51;

    /* renamed from: gG */
    private static final byte f4822gG = -50;

    /* renamed from: gH */
    private static final byte f4823gH = -49;

    /* renamed from: gI */
    private static final byte f4824gI = -38;

    /* renamed from: gJ */
    private static final byte f4825gJ = -2;

    /* renamed from: gK */
    private static final int f4826gK = 0;

    /* renamed from: gL */
    private static final int f4827gL = 1;

    /* renamed from: gM */
    private static final int f4828gM = 2;

    /* renamed from: gN */
    private static final int f4829gN = 3;

    /* renamed from: gO */
    private static final int f4830gO = 4;

    /* renamed from: gP */
    private static final int f4831gP = 5;

    /* renamed from: gQ */
    private static final int f4832gQ = 6;

    /* renamed from: gR */
    private static final int f4833gR = 7;

    /* renamed from: gS */
    private static final int f4834gS = 8;

    /* renamed from: gT */
    private static final int f4835gT = 9;

    /* renamed from: gU */
    private static final int f4836gU = 10;

    /* renamed from: gV */
    private static final int f4837gV = 11;

    /* renamed from: gg */
    private static final int f4844gg = 1;

    /* renamed from: gh */
    private static final int f4845gh = 2;

    /* renamed from: gi */
    private static final int f4846gi = 3;

    /* renamed from: gj */
    private static final int f4847gj = 6;

    /* renamed from: gk */
    private static final int f4848gk = 7;

    /* renamed from: gl */
    private static final int f4849gl = 8;

    /* renamed from: gm */
    private static final int f4850gm = 9;

    /* renamed from: gq */
    private static final HashMap<Integer, C0551d>[] f4854gq;

    /* renamed from: gr */
    private static final HashMap<String, C0551d>[] f4855gr;

    /* renamed from: gv */
    private static final byte f4859gv = -64;

    /* renamed from: gw */
    private static final byte f4860gw = -63;

    /* renamed from: gx */
    private static final byte f4861gx = -62;

    /* renamed from: gy */
    private static final byte f4862gy = -61;

    /* renamed from: gz */
    private static final byte f4863gz = -59;

    /* renamed from: hn */
    private static final Pattern f4865hn;

    /* renamed from: ho */
    private static final Pattern f4866ho;

    /* renamed from: gW */
    private final String f4885gW;

    /* renamed from: gX */
    private final AssetManager.AssetInputStream f4886gX;

    /* renamed from: gY */
    private int f4887gY;

    /* renamed from: gZ */
    private final HashMap<String, C0550c>[] f4888gZ;

    /* renamed from: ha */
    private Set<Integer> f4889ha;

    /* renamed from: hb */
    private ByteOrder f4890hb = ByteOrder.BIG_ENDIAN;

    /* renamed from: hc */
    private boolean f4891hc;

    /* renamed from: hd */
    private int f4892hd;

    /* renamed from: he */
    private int f4893he;

    /* renamed from: hf */
    private byte[] f4894hf;

    /* renamed from: hg */
    private int f4895hg;

    /* renamed from: hh */
    private int f4896hh;

    /* renamed from: hi */
    private int f4897hi;

    /* renamed from: hj */
    private int f4898hj;

    /* renamed from: hk */
    private int f4899hk;

    /* renamed from: hl */
    private int f4900hl;

    /* renamed from: hm */
    private boolean f4901hm;

    /* renamed from: fr */
    private static final List<Integer> f4806fr = Arrays.asList(1, 6, 3, 8);

    /* renamed from: fs */
    private static final List<Integer> f4807fs = Arrays.asList(2, 7, 4, 5);

    /* renamed from: eF */
    public static final int[] f4715eF = {8, 8, 8};

    /* renamed from: eG */
    public static final int[] f4716eG = {4};

    /* renamed from: eH */
    public static final int[] f4717eH = {8};

    /* renamed from: gu */
    private static final byte f4858gu = -40;

    /* renamed from: eO */
    static final byte[] f4724eO = {-1, f4858gu, -1};

    /* renamed from: fA */
    private static final byte[] f4763fA = {79, 76, 89, 77, 80, 0};

    /* renamed from: fB */
    private static final byte[] f4764fB = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: eS */
    static final String[] f4728eS = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE"};

    /* renamed from: eT */
    static final int[] f4729eT = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: eU */
    static final byte[] f4730eU = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: bR */
    public static final String f4568bR = "NewSubfileType";

    /* renamed from: bS */
    public static final String f4569bS = "SubfileType";

    /* renamed from: a */
    public static final String f4497a = "ImageWidth";

    /* renamed from: b */
    public static final String f4550b = "ImageLength";

    /* renamed from: c */
    public static final String f4603c = "BitsPerSample";

    /* renamed from: d */
    public static final String f4656d = "Compression";

    /* renamed from: e */
    public static final String f4709e = "PhotometricInterpretation";

    /* renamed from: y */
    public static final String f4883y = "ImageDescription";

    /* renamed from: z */
    public static final String f4884z = "Make";

    /* renamed from: A */
    public static final String f4471A = "Model";

    /* renamed from: n */
    public static final String f4872n = "StripOffsets";

    /* renamed from: f */
    public static final String f4762f = "Orientation";

    /* renamed from: g */
    public static final String f4815g = "SamplesPerPixel";

    /* renamed from: o */
    public static final String f4873o = "RowsPerStrip";

    /* renamed from: p */
    public static final String f4874p = "StripByteCounts";

    /* renamed from: k */
    public static final String f4869k = "XResolution";

    /* renamed from: l */
    public static final String f4870l = "YResolution";

    /* renamed from: h */
    public static final String f4864h = "PlanarConfiguration";

    /* renamed from: m */
    public static final String f4871m = "ResolutionUnit";

    /* renamed from: s */
    public static final String f4877s = "TransferFunction";

    /* renamed from: B */
    public static final String f4472B = "Software";

    /* renamed from: x */
    public static final String f4882x = "DateTime";

    /* renamed from: C */
    public static final String f4473C = "Artist";

    /* renamed from: t */
    public static final String f4878t = "WhitePoint";

    /* renamed from: u */
    public static final String f4879u = "PrimaryChromaticities";

    /* renamed from: fj */
    private static final String f4798fj = "SubIFDPointer";

    /* renamed from: q */
    public static final String f4875q = "JPEGInterchangeFormat";

    /* renamed from: r */
    public static final String f4876r = "JPEGInterchangeFormatLength";

    /* renamed from: v */
    public static final String f4880v = "YCbCrCoefficients";

    /* renamed from: i */
    public static final String f4867i = "YCbCrSubSampling";

    /* renamed from: j */
    public static final String f4868j = "YCbCrPositioning";

    /* renamed from: w */
    public static final String f4881w = "ReferenceBlackWhite";

    /* renamed from: D */
    public static final String f4474D = "Copyright";

    /* renamed from: fg */
    private static final String f4795fg = "ExifIFDPointer";

    /* renamed from: fh */
    private static final String f4796fh = "GPSInfoIFDPointer";

    /* renamed from: bO */
    public static final String f4565bO = "SensorTopBorder";

    /* renamed from: bM */
    public static final String f4563bM = "SensorLeftBorder";

    /* renamed from: bL */
    public static final String f4562bL = "SensorBottomBorder";

    /* renamed from: bN */
    public static final String f4564bN = "SensorRightBorder";

    /* renamed from: bP */
    public static final String f4566bP = "ISO";

    /* renamed from: bQ */
    public static final String f4567bQ = "JpgFromRaw";

    /* renamed from: fW */
    private static final C0551d[] f4785fW = {new C0551d(f4568bR, 254, 4), new C0551d(f4569bS, 255, 4), new C0551d(f4497a, 256, 3, 4), new C0551d(f4550b, InputDeviceCompat.f4080i, 3, 4), new C0551d(f4603c, 258, 3), new C0551d(f4656d, 259, 3), new C0551d(f4709e, 262, 3), new C0551d(f4883y, 270, 2), new C0551d(f4884z, 271, 2), new C0551d(f4471A, 272, 2), new C0551d(f4872n, 273, 3, 4), new C0551d(f4762f, 274, 3), new C0551d(f4815g, 277, 3), new C0551d(f4873o, 278, 3, 4), new C0551d(f4874p, 279, 3, 4), new C0551d(f4869k, 282, 5), new C0551d(f4870l, 283, 5), new C0551d(f4864h, 284, 3), new C0551d(f4871m, 296, 3), new C0551d(f4877s, 301, 3), new C0551d(f4472B, 305, 2), new C0551d(f4882x, 306, 2), new C0551d(f4473C, 315, 2), new C0551d(f4878t, 318, 5), new C0551d(f4879u, 319, 5), new C0551d(f4798fj, 330, 4), new C0551d(f4875q, InputDeviceCompat.f4081j, 4), new C0551d(f4876r, 514, 4), new C0551d(f4880v, 529, 5), new C0551d(f4867i, 530, 3), new C0551d(f4868j, 531, 3), new C0551d(f4881w, 532, 5), new C0551d(f4474D, 33432, 2), new C0551d(f4795fg, 34665, 4), new C0551d(f4796fh, 34853, 4), new C0551d(f4565bO, 4, 4), new C0551d(f4563bM, 5, 4), new C0551d(f4562bL, 6, 4), new C0551d(f4564bN, 7, 4), new C0551d(f4566bP, 23, 3), new C0551d(f4567bQ, 46, 7)};

    /* renamed from: U */
    public static final String f4491U = "ExposureTime";

    /* renamed from: V */
    public static final String f4492V = "FNumber";

    /* renamed from: W */
    public static final String f4493W = "ExposureProgram";

    /* renamed from: X */
    public static final String f4494X = "SpectralSensitivity";

    /* renamed from: Z */
    public static final String f4496Z = "PhotographicSensitivity";

    /* renamed from: aa */
    public static final String f4524aa = "OECF";

    /* renamed from: E */
    public static final String f4475E = "ExifVersion";

    /* renamed from: P */
    public static final String f4486P = "DateTimeOriginal";

    /* renamed from: Q */
    public static final String f4487Q = "DateTimeDigitized";

    /* renamed from: K */
    public static final String f4481K = "ComponentsConfiguration";

    /* renamed from: L */
    public static final String f4482L = "CompressedBitsPerPixel";

    /* renamed from: ah */
    public static final String f4531ah = "ShutterSpeedValue";

    /* renamed from: ai */
    public static final String f4532ai = "ApertureValue";

    /* renamed from: aj */
    public static final String f4533aj = "BrightnessValue";

    /* renamed from: ak */
    public static final String f4534ak = "ExposureBiasValue";

    /* renamed from: al */
    public static final String f4535al = "MaxApertureValue";

    /* renamed from: am */
    public static final String f4536am = "SubjectDistance";

    /* renamed from: an */
    public static final String f4537an = "MeteringMode";

    /* renamed from: ao */
    public static final String f4538ao = "LightSource";

    /* renamed from: ap */
    public static final String f4539ap = "Flash";

    /* renamed from: ar */
    public static final String f4541ar = "FocalLength";

    /* renamed from: aq */
    public static final String f4540aq = "SubjectArea";

    /* renamed from: M */
    public static final String f4483M = "MakerNote";

    /* renamed from: N */
    public static final String f4484N = "UserComment";

    /* renamed from: R */
    public static final String f4488R = "SubSecTime";

    /* renamed from: S */
    public static final String f4489S = "SubSecTimeOriginal";

    /* renamed from: T */
    public static final String f4490T = "SubSecTimeDigitized";

    /* renamed from: F */
    public static final String f4476F = "FlashpixVersion";

    /* renamed from: G */
    public static final String f4477G = "ColorSpace";

    /* renamed from: I */
    public static final String f4479I = "PixelXDimension";

    /* renamed from: J */
    public static final String f4480J = "PixelYDimension";

    /* renamed from: O */
    public static final String f4485O = "RelatedSoundFile";

    /* renamed from: fi */
    private static final String f4797fi = "InteroperabilityIFDPointer";

    /* renamed from: as */
    public static final String f4542as = "FlashEnergy";

    /* renamed from: at */
    public static final String f4543at = "SpatialFrequencyResponse";

    /* renamed from: au */
    public static final String f4544au = "FocalPlaneXResolution";

    /* renamed from: av */
    public static final String f4545av = "FocalPlaneYResolution";

    /* renamed from: aw */
    public static final String f4546aw = "FocalPlaneResolutionUnit";

    /* renamed from: ax */
    public static final String f4547ax = "SubjectLocation";

    /* renamed from: ay */
    public static final String f4548ay = "ExposureIndex";

    /* renamed from: az */
    public static final String f4549az = "SensingMethod";

    /* renamed from: aA */
    public static final String f4498aA = "FileSource";

    /* renamed from: aB */
    public static final String f4499aB = "SceneType";

    /* renamed from: aC */
    public static final String f4500aC = "CFAPattern";

    /* renamed from: aD */
    public static final String f4501aD = "CustomRendered";

    /* renamed from: aE */
    public static final String f4502aE = "ExposureMode";

    /* renamed from: aF */
    public static final String f4503aF = "WhiteBalance";

    /* renamed from: aG */
    public static final String f4504aG = "DigitalZoomRatio";

    /* renamed from: aH */
    public static final String f4505aH = "FocalLengthIn35mmFilm";

    /* renamed from: aI */
    public static final String f4506aI = "SceneCaptureType";

    /* renamed from: aJ */
    public static final String f4507aJ = "GainControl";

    /* renamed from: aK */
    public static final String f4508aK = "Contrast";

    /* renamed from: aL */
    public static final String f4509aL = "Saturation";

    /* renamed from: aM */
    public static final String f4510aM = "Sharpness";

    /* renamed from: aN */
    public static final String f4511aN = "DeviceSettingDescription";

    /* renamed from: aO */
    public static final String f4512aO = "SubjectDistanceRange";

    /* renamed from: aP */
    public static final String f4513aP = "ImageUniqueID";

    /* renamed from: bF */
    public static final String f4556bF = "DNGVersion";

    /* renamed from: bG */
    public static final String f4557bG = "DefaultCropSize";

    /* renamed from: fX */
    private static final C0551d[] f4786fX = {new C0551d(f4491U, 33434, 5), new C0551d(f4492V, 33437, 5), new C0551d(f4493W, 34850, 3), new C0551d(f4494X, 34852, 2), new C0551d(f4496Z, 34855, 3), new C0551d(f4524aa, 34856, 7), new C0551d(f4475E, 36864, 2), new C0551d(f4486P, 36867, 2), new C0551d(f4487Q, 36868, 2), new C0551d(f4481K, 37121, 7), new C0551d(f4482L, 37122, 5), new C0551d(f4531ah, 37377, 10), new C0551d(f4532ai, 37378, 5), new C0551d(f4533aj, 37379, 10), new C0551d(f4534ak, 37380, 10), new C0551d(f4535al, 37381, 5), new C0551d(f4536am, 37382, 5), new C0551d(f4537an, 37383, 3), new C0551d(f4538ao, 37384, 3), new C0551d(f4539ap, 37385, 3), new C0551d(f4541ar, 37386, 5), new C0551d(f4540aq, 37396, 3), new C0551d(f4483M, 37500, 7), new C0551d(f4484N, 37510, 7), new C0551d(f4488R, 37520, 2), new C0551d(f4489S, 37521, 2), new C0551d(f4490T, 37522, 2), new C0551d(f4476F, 40960, 7), new C0551d(f4477G, 40961, 3), new C0551d(f4479I, 40962, 3, 4), new C0551d(f4480J, 40963, 3, 4), new C0551d(f4485O, 40964, 2), new C0551d(f4797fi, 40965, 4), new C0551d(f4542as, 41483, 5), new C0551d(f4543at, 41484, 7), new C0551d(f4544au, 41486, 5), new C0551d(f4545av, 41487, 5), new C0551d(f4546aw, 41488, 3), new C0551d(f4547ax, 41492, 3), new C0551d(f4548ay, 41493, 5), new C0551d(f4549az, 41495, 3), new C0551d(f4498aA, 41728, 7), new C0551d(f4499aB, 41729, 7), new C0551d(f4500aC, 41730, 7), new C0551d(f4501aD, 41985, 3), new C0551d(f4502aE, 41986, 3), new C0551d(f4503aF, 41987, 3), new C0551d(f4504aG, 41988, 5), new C0551d(f4505aH, 41989, 3), new C0551d(f4506aI, 41990, 3), new C0551d(f4507aJ, 41991, 3), new C0551d(f4508aK, 41992, 3), new C0551d(f4509aL, 41993, 3), new C0551d(f4510aM, 41994, 3), new C0551d(f4511aN, 41995, 7), new C0551d(f4512aO, 41996, 3), new C0551d(f4513aP, 42016, 2), new C0551d(f4556bF, 50706, 1), new C0551d(f4557bG, 50720, 3, 4)};

    /* renamed from: aW */
    public static final String f4520aW = "GPSVersionID";

    /* renamed from: aX */
    public static final String f4521aX = "GPSLatitudeRef";

    /* renamed from: aY */
    public static final String f4522aY = "GPSLatitude";

    /* renamed from: aZ */
    public static final String f4523aZ = "GPSLongitudeRef";

    /* renamed from: ba */
    public static final String f4577ba = "GPSLongitude";

    /* renamed from: bb */
    public static final String f4578bb = "GPSAltitudeRef";

    /* renamed from: bc */
    public static final String f4579bc = "GPSAltitude";

    /* renamed from: bd */
    public static final String f4580bd = "GPSTimeStamp";

    /* renamed from: be */
    public static final String f4581be = "GPSSatellites";

    /* renamed from: bf */
    public static final String f4582bf = "GPSStatus";

    /* renamed from: bg */
    public static final String f4583bg = "GPSMeasureMode";

    /* renamed from: bh */
    public static final String f4584bh = "GPSDOP";

    /* renamed from: bi */
    public static final String f4585bi = "GPSSpeedRef";

    /* renamed from: bj */
    public static final String f4586bj = "GPSSpeed";

    /* renamed from: bk */
    public static final String f4587bk = "GPSTrackRef";

    /* renamed from: bl */
    public static final String f4588bl = "GPSTrack";

    /* renamed from: bm */
    public static final String f4589bm = "GPSImgDirectionRef";

    /* renamed from: bn */
    public static final String f4590bn = "GPSImgDirection";

    /* renamed from: bo */
    public static final String f4591bo = "GPSMapDatum";

    /* renamed from: bp */
    public static final String f4592bp = "GPSDestLatitudeRef";

    /* renamed from: bq */
    public static final String f4593bq = "GPSDestLatitude";

    /* renamed from: br */
    public static final String f4594br = "GPSDestLongitudeRef";

    /* renamed from: bs */
    public static final String f4595bs = "GPSDestLongitude";

    /* renamed from: bt */
    public static final String f4596bt = "GPSDestBearingRef";

    /* renamed from: bu */
    public static final String f4597bu = "GPSDestBearing";

    /* renamed from: bv */
    public static final String f4598bv = "GPSDestDistanceRef";

    /* renamed from: bw */
    public static final String f4599bw = "GPSDestDistance";

    /* renamed from: bx */
    public static final String f4600bx = "GPSProcessingMethod";

    /* renamed from: by */
    public static final String f4601by = "GPSAreaInformation";

    /* renamed from: bz */
    public static final String f4602bz = "GPSDateStamp";

    /* renamed from: bA */
    public static final String f4551bA = "GPSDifferential";

    /* renamed from: fY */
    private static final C0551d[] f4787fY = {new C0551d(f4520aW, 0, 1), new C0551d(f4521aX, 1, 2), new C0551d(f4522aY, 2, 5), new C0551d(f4523aZ, 3, 2), new C0551d(f4577ba, 4, 5), new C0551d(f4578bb, 5, 1), new C0551d(f4579bc, 6, 5), new C0551d(f4580bd, 7, 5), new C0551d(f4581be, 8, 2), new C0551d(f4582bf, 9, 2), new C0551d(f4583bg, 10, 2), new C0551d(f4584bh, 11, 5), new C0551d(f4585bi, 12, 2), new C0551d(f4586bj, 13, 5), new C0551d(f4587bk, 14, 2), new C0551d(f4588bl, 15, 5), new C0551d(f4589bm, 16, 2), new C0551d(f4590bn, 17, 5), new C0551d(f4591bo, 18, 2), new C0551d(f4592bp, 19, 2), new C0551d(f4593bq, 20, 5), new C0551d(f4594br, 21, 2), new C0551d(f4595bs, 22, 5), new C0551d(f4596bt, 23, 2), new C0551d(f4597bu, 24, 5), new C0551d(f4598bv, 25, 2), new C0551d(f4599bw, 26, 5), new C0551d(f4600bx, 27, 7), new C0551d(f4601by, 28, 7), new C0551d(f4602bz, 29, 2), new C0551d(f4551bA, 30, 3)};

    /* renamed from: bC */
    public static final String f4553bC = "InteroperabilityIndex";

    /* renamed from: fZ */
    private static final C0551d[] f4788fZ = {new C0551d(f4553bC, 1, 2)};

    /* renamed from: bE */
    public static final String f4555bE = "ThumbnailImageWidth";

    /* renamed from: bD */
    public static final String f4554bD = "ThumbnailImageLength";

    /* renamed from: ga */
    private static final C0551d[] f4838ga = {new C0551d(f4568bR, 254, 4), new C0551d(f4569bS, 255, 4), new C0551d(f4555bE, 256, 3, 4), new C0551d(f4554bD, InputDeviceCompat.f4080i, 3, 4), new C0551d(f4603c, 258, 3), new C0551d(f4656d, 259, 3), new C0551d(f4709e, 262, 3), new C0551d(f4883y, 270, 2), new C0551d(f4884z, 271, 2), new C0551d(f4471A, 272, 2), new C0551d(f4872n, 273, 3, 4), new C0551d(f4762f, 274, 3), new C0551d(f4815g, 277, 3), new C0551d(f4873o, 278, 3, 4), new C0551d(f4874p, 279, 3, 4), new C0551d(f4869k, 282, 5), new C0551d(f4870l, 283, 5), new C0551d(f4864h, 284, 3), new C0551d(f4871m, 296, 3), new C0551d(f4877s, 301, 3), new C0551d(f4472B, 305, 2), new C0551d(f4882x, 306, 2), new C0551d(f4473C, 315, 2), new C0551d(f4878t, 318, 5), new C0551d(f4879u, 319, 5), new C0551d(f4798fj, 330, 4), new C0551d(f4875q, InputDeviceCompat.f4081j, 4), new C0551d(f4876r, 514, 4), new C0551d(f4880v, 529, 5), new C0551d(f4867i, 530, 3), new C0551d(f4868j, 531, 3), new C0551d(f4881w, 532, 5), new C0551d(f4474D, 33432, 2), new C0551d(f4795fg, 34665, 4), new C0551d(f4796fh, 34853, 4), new C0551d(f4556bF, 50706, 1), new C0551d(f4557bG, 50720, 3, 4)};

    /* renamed from: gb */
    private static final C0551d f4839gb = new C0551d(f4872n, 273, 3);

    /* renamed from: bH */
    public static final String f4558bH = "ThumbnailImage";

    /* renamed from: fk */
    private static final String f4799fk = "CameraSettingsIFDPointer";

    /* renamed from: fl */
    private static final String f4800fl = "ImageProcessingIFDPointer";

    /* renamed from: gc */
    private static final C0551d[] f4840gc = {new C0551d(f4558bH, 256, 7), new C0551d(f4799fk, 8224, 4), new C0551d(f4800fl, 8256, 4)};

    /* renamed from: bI */
    public static final String f4559bI = "PreviewImageStart";

    /* renamed from: bJ */
    public static final String f4560bJ = "PreviewImageLength";

    /* renamed from: gd */
    private static final C0551d[] f4841gd = {new C0551d(f4559bI, InputDeviceCompat.f4080i, 4), new C0551d(f4560bJ, 258, 4)};

    /* renamed from: bK */
    public static final String f4561bK = "AspectFrame";

    /* renamed from: ge */
    private static final C0551d[] f4842ge = {new C0551d(f4561bK, 4371, 3)};

    /* renamed from: gf */
    private static final C0551d[] f4843gf = {new C0551d(f4477G, 55, 3)};

    /* renamed from: gn */
    private static final C0551d[] f4851gn = {new C0551d(f4798fj, 330, 4), new C0551d(f4795fg, 34665, 4), new C0551d(f4796fh, 34853, 4), new C0551d(f4797fi, 40965, 4), new C0551d(f4799fk, 8224, 1), new C0551d(f4800fl, 8256, 1)};

    /* renamed from: go */
    private static final C0551d f4852go = new C0551d(f4875q, InputDeviceCompat.f4081j, 4);

    /* renamed from: gp */
    private static final C0551d f4853gp = new C0551d(f4876r, 514, 4);

    /* renamed from: gs */
    private static final HashSet<String> f4856gs = new HashSet<>(Arrays.asList(f4492V, f4504aG, f4491U, f4536am, f4580bd));

    /* renamed from: gt */
    private static final HashMap<Integer, Integer> f4857gt = new HashMap<>();

    /* renamed from: eZ */
    static final Charset f4735eZ = Charset.forName(C2061C.f13149i);

    /* renamed from: fa */
    static final byte[] f4789fa = "Exif\u0000\u0000".getBytes(f4735eZ);

    /* renamed from: fH */
    private static SimpleDateFormat f4770fH = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public @interface IfdType {
    }

    static {
        C0551d[] dVarArr;
        C0551d[] dVarArr2 = f4785fW;
        f4734eY = new C0551d[][]{dVarArr2, f4786fX, f4787fY, f4788fZ, f4838ga, dVarArr2, f4840gc, f4841gd, f4842ge, f4843gf};
        C0551d[][] dVarArr3 = f4734eY;
        f4854gq = new HashMap[dVarArr3.length];
        f4855gr = new HashMap[dVarArr3.length];
        f4770fH.setTimeZone(TimeZone.getTimeZone("UTC"));
        for (int i = 0; i < f4734eY.length; i++) {
            f4854gq[i] = new HashMap<>();
            f4855gr[i] = new HashMap<>();
            for (C0551d dVar : f4734eY[i]) {
                f4854gq[i].put(Integer.valueOf(dVar.f4913a), dVar);
                f4855gr[i].put(dVar.f4914b, dVar);
            }
        }
        f4857gt.put(Integer.valueOf(f4851gn[0].f4913a), 5);
        f4857gt.put(Integer.valueOf(f4851gn[1].f4913a), 1);
        f4857gt.put(Integer.valueOf(f4851gn[2].f4913a), 2);
        f4857gt.put(Integer.valueOf(f4851gn[3].f4913a), 3);
        f4857gt.put(Integer.valueOf(f4851gn[4].f4913a), 7);
        f4857gt.put(Integer.valueOf(f4851gn[5].f4913a), 8);
        f4865hn = Pattern.compile(".*[1-9].*");
        f4866ho = Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.exifinterface.media.ExifInterface$e */
    /* loaded from: classes.dex */
    public static class C0552e {

        /* renamed from: a */
        public final long f4917a;

        /* renamed from: b */
        public final long f4918b;

        C0552e(double d) {
            this((long) (d * 10000.0d), WorkRequest.f8541e);
        }

        C0552e(long j, long j2) {
            if (j2 == 0) {
                this.f4917a = 0L;
                this.f4918b = 1L;
                return;
            }
            this.f4917a = j;
            this.f4918b = j2;
        }

        public String toString() {
            return this.f4917a + "/" + this.f4918b;
        }

        /* renamed from: a */
        public double m34130a() {
            return this.f4917a / this.f4918b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.exifinterface.media.ExifInterface$c */
    /* loaded from: classes.dex */
    public static class C0550c {

        /* renamed from: a */
        public final int f4910a;

        /* renamed from: b */
        public final int f4911b;

        /* renamed from: c */
        public final byte[] f4912c;

        C0550c(int i, int i2, byte[] bArr) {
            this.f4910a = i;
            this.f4911b = i2;
            this.f4912c = bArr;
        }

        /* renamed from: a */
        public static C0550c m34142a(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f4729eT[3] * iArr.length]);
            wrap.order(byteOrder);
            for (int i : iArr) {
                wrap.putShort((short) i);
            }
            return new C0550c(3, iArr.length, wrap.array());
        }

        /* renamed from: a */
        public static C0550c m34148a(int i, ByteOrder byteOrder) {
            return m34142a(new int[]{i}, byteOrder);
        }

        /* renamed from: a */
        public static C0550c m34141a(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f4729eT[4] * jArr.length]);
            wrap.order(byteOrder);
            for (long j : jArr) {
                wrap.putInt((int) j);
            }
            return new C0550c(4, jArr.length, wrap.array());
        }

        /* renamed from: a */
        public static C0550c m34147a(long j, ByteOrder byteOrder) {
            return m34141a(new long[]{j}, byteOrder);
        }

        /* renamed from: b */
        public static C0550c m34135b(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f4729eT[9] * iArr.length]);
            wrap.order(byteOrder);
            for (int i : iArr) {
                wrap.putInt(i);
            }
            return new C0550c(9, iArr.length, wrap.array());
        }

        /* renamed from: b */
        public static C0550c m34139b(int i, ByteOrder byteOrder) {
            return m34135b(new int[]{i}, byteOrder);
        }

        /* renamed from: a */
        public static C0550c m34145a(String str) {
            if (str.length() != 1 || str.charAt(0) < '0' || str.charAt(0) > '1') {
                byte[] bytes = str.getBytes(ExifInterface.f4735eZ);
                return new C0550c(1, bytes.length, bytes);
            }
            byte[] bArr = {(byte) (str.charAt(0) - '0')};
            return new C0550c(1, bArr.length, bArr);
        }

        /* renamed from: b */
        public static C0550c m34137b(String str) {
            byte[] bytes = (str + (char) 0).getBytes(ExifInterface.f4735eZ);
            return new C0550c(2, bytes.length, bytes);
        }

        /* renamed from: a */
        public static C0550c m34140a(C0552e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f4729eT[5] * eVarArr.length]);
            wrap.order(byteOrder);
            for (C0552e eVar : eVarArr) {
                wrap.putInt((int) eVar.f4917a);
                wrap.putInt((int) eVar.f4918b);
            }
            return new C0550c(5, eVarArr.length, wrap.array());
        }

        /* renamed from: a */
        public static C0550c m34146a(C0552e eVar, ByteOrder byteOrder) {
            return m34140a(new C0552e[]{eVar}, byteOrder);
        }

        /* renamed from: b */
        public static C0550c m34134b(C0552e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f4729eT[10] * eVarArr.length]);
            wrap.order(byteOrder);
            for (C0552e eVar : eVarArr) {
                wrap.putInt((int) eVar.f4917a);
                wrap.putInt((int) eVar.f4918b);
            }
            return new C0550c(10, eVarArr.length, wrap.array());
        }

        /* renamed from: b */
        public static C0550c m34138b(C0552e eVar, ByteOrder byteOrder) {
            return m34134b(new C0552e[]{eVar}, byteOrder);
        }

        /* renamed from: a */
        public static C0550c m34143a(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f4729eT[12] * dArr.length]);
            wrap.order(byteOrder);
            for (double d : dArr) {
                wrap.putDouble(d);
            }
            return new C0550c(12, dArr.length, wrap.array());
        }

        /* renamed from: a */
        public static C0550c m34149a(double d, ByteOrder byteOrder) {
            return m34143a(new double[]{d}, byteOrder);
        }

        public String toString() {
            return "(" + ExifInterface.f4728eS[this.f4910a] + ", data length:" + this.f4912c.length + ")";
        }

        /* JADX WARN: Removed duplicated region for block: B:169:0x01dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        java.lang.Object m34144a(java.nio.ByteOrder r9) {
            /*
                Method dump skipped, instructions count: 518
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.C0550c.m34144a(java.nio.ByteOrder):java.lang.Object");
        }

        /* renamed from: b */
        public double m34136b(ByteOrder byteOrder) {
            Object a = m34144a(byteOrder);
            if (a == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            } else if (a instanceof String) {
                return Double.parseDouble((String) a);
            } else {
                if (a instanceof long[]) {
                    long[] jArr = (long[]) a;
                    if (jArr.length == 1) {
                        return jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (a instanceof int[]) {
                    int[] iArr = (int[]) a;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (a instanceof double[]) {
                    double[] dArr = (double[]) a;
                    if (dArr.length == 1) {
                        return dArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (a instanceof C0552e[]) {
                    C0552e[] eVarArr = (C0552e[]) a;
                    if (eVarArr.length == 1) {
                        return eVarArr[0].m34130a();
                    }
                    throw new NumberFormatException("There are more than one component");
                } else {
                    throw new NumberFormatException("Couldn't find a double value");
                }
            }
        }

        /* renamed from: c */
        public int m34133c(ByteOrder byteOrder) {
            Object a = m34144a(byteOrder);
            if (a == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            } else if (a instanceof String) {
                return Integer.parseInt((String) a);
            } else {
                if (a instanceof long[]) {
                    long[] jArr = (long[]) a;
                    if (jArr.length == 1) {
                        return (int) jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (a instanceof int[]) {
                    int[] iArr = (int[]) a;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else {
                    throw new NumberFormatException("Couldn't find a integer value");
                }
            }
        }

        /* renamed from: d */
        public String m34132d(ByteOrder byteOrder) {
            Object a = m34144a(byteOrder);
            if (a == null) {
                return null;
            }
            if (a instanceof String) {
                return (String) a;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (a instanceof long[]) {
                long[] jArr = (long[]) a;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (a instanceof int[]) {
                int[] iArr = (int[]) a;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (a instanceof double[]) {
                double[] dArr = (double[]) a;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (!(a instanceof C0552e[])) {
                return null;
            } else {
                C0552e[] eVarArr = (C0552e[]) a;
                while (i < eVarArr.length) {
                    sb.append(eVarArr[i].f4917a);
                    sb.append('/');
                    sb.append(eVarArr[i].f4918b);
                    i++;
                    if (i != eVarArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
        }

        /* renamed from: a */
        public int m34150a() {
            return ExifInterface.f4729eT[this.f4910a] * this.f4911b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.exifinterface.media.ExifInterface$d */
    /* loaded from: classes.dex */
    public static class C0551d {

        /* renamed from: a */
        public final int f4913a;

        /* renamed from: b */
        public final String f4914b;

        /* renamed from: c */
        public final int f4915c;

        /* renamed from: d */
        public final int f4916d;

        C0551d(String str, int i, int i2) {
            this.f4914b = str;
            this.f4913a = i;
            this.f4915c = i2;
            this.f4916d = -1;
        }

        C0551d(String str, int i, int i2, int i3) {
            this.f4914b = str;
            this.f4913a = i;
            this.f4915c = i2;
            this.f4916d = i3;
        }

        /* renamed from: a */
        boolean m34131a(int i) {
            int i2;
            int i3 = this.f4915c;
            if (i3 == 7 || i == 7 || i3 == i || (i2 = this.f4916d) == i) {
                return true;
            }
            if ((i3 == 4 || i2 == 4) && i == 3) {
                return true;
            }
            if ((this.f4915c == 9 || this.f4916d == 9) && i == 8) {
                return true;
            }
            return (this.f4915c == 12 || this.f4916d == 12) && i == 11;
        }
    }

    public ExifInterface(@NonNull String str) throws IOException {
        Throwable th;
        C0551d[][] dVarArr = f4734eY;
        this.f4888gZ = new HashMap[dVarArr.length];
        this.f4889ha = new HashSet(dVarArr.length);
        if (str != null) {
            FileInputStream fileInputStream = null;
            this.f4886gX = null;
            this.f4885gW = str;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    m34209a((InputStream) fileInputStream2);
                    m34210a((Closeable) fileInputStream2);
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    m34210a((Closeable) fileInputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            throw new IllegalArgumentException("filename cannot be null");
        }
    }

    public ExifInterface(@NonNull InputStream inputStream) throws IOException {
        C0551d[][] dVarArr = f4734eY;
        this.f4888gZ = new HashMap[dVarArr.length];
        this.f4889ha = new HashSet(dVarArr.length);
        if (inputStream != null) {
            this.f4885gW = null;
            if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f4886gX = (AssetManager.AssetInputStream) inputStream;
            } else {
                this.f4886gX = null;
            }
            m34209a(inputStream);
            return;
        }
        throw new IllegalArgumentException("inputStream cannot be null");
    }

    @Nullable
    /* renamed from: b */
    private C0550c m34190b(@NonNull String str) {
        if (f4495Y.equals(str)) {
            str = f4496Z;
        }
        for (int i = 0; i < f4734eY.length; i++) {
            C0550c cVar = this.f4888gZ[i].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: a */
    public String m34206a(@NonNull String str) {
        C0550c b = m34190b(str);
        if (b == null) {
            return null;
        }
        if (!f4856gs.contains(str)) {
            return b.m34132d(this.f4890hb);
        }
        if (!str.equals(f4580bd)) {
            try {
                return Double.toString(b.m34136b(this.f4890hb));
            } catch (NumberFormatException unused) {
                return null;
            }
        } else if (b.f4910a == 5 || b.f4910a == 10) {
            C0552e[] eVarArr = (C0552e[]) b.m34144a(this.f4890hb);
            if (eVarArr != null && eVarArr.length == 3) {
                return String.format("%02d:%02d:%02d", Integer.valueOf((int) (((float) eVarArr[0].f4917a) / ((float) eVarArr[0].f4918b))), Integer.valueOf((int) (((float) eVarArr[1].f4917a) / ((float) eVarArr[1].f4918b))), Integer.valueOf((int) (((float) eVarArr[2].f4917a) / ((float) eVarArr[2].f4918b))));
            }
            Log.w(f4793fe, "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
            return null;
        } else {
            Log.w(f4793fe, "GPS Timestamp format is not rational. format=" + b.f4910a);
            return null;
        }
    }

    /* renamed from: a */
    public int m34204a(@NonNull String str, int i) {
        C0550c b = m34190b(str);
        if (b == null) {
            return i;
        }
        try {
            return b.m34133c(this.f4890hb);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    /* renamed from: a */
    public double m34205a(@NonNull String str, double d) {
        C0550c b = m34190b(str);
        if (b == null) {
            return d;
        }
        try {
            return b.m34136b(this.f4890hb);
        } catch (NumberFormatException unused) {
            return d;
        }
    }

    /* renamed from: a */
    public void m34202a(@NonNull String str, @Nullable String str2) {
        C0551d dVar;
        int i;
        Matcher matcher;
        String str3 = str2;
        String str4 = f4495Y.equals(str) ? f4496Z : str;
        int i2 = 2;
        int i3 = 1;
        if (str3 != null && f4856gs.contains(str4)) {
            if (str4.equals(f4580bd)) {
                if (!f4866ho.matcher(str3).find()) {
                    Log.w(f4793fe, "Invalid value for " + str4 + " : " + str3);
                    return;
                }
                str3 = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    str3 = new C0552e(Double.parseDouble(str2)).toString();
                } catch (NumberFormatException unused) {
                    Log.w(f4793fe, "Invalid value for " + str4 + " : " + str3);
                    return;
                }
            }
        }
        int i4 = 0;
        while (i4 < f4734eY.length) {
            if ((i4 != 4 || this.f4891hc) && (dVar = f4855gr[i4].get(str4)) != null) {
                if (str3 == null) {
                    this.f4888gZ[i4].remove(str4);
                } else {
                    Pair<Integer, Integer> d = m34177d(str3);
                    if (dVar.f4915c == ((Integer) d.first).intValue() || dVar.f4915c == ((Integer) d.second).intValue()) {
                        i = dVar.f4915c;
                    } else if (dVar.f4916d != -1 && (dVar.f4916d == ((Integer) d.first).intValue() || dVar.f4916d == ((Integer) d.second).intValue())) {
                        i = dVar.f4916d;
                    } else if (dVar.f4915c == i3 || dVar.f4915c == 7 || dVar.f4915c == i2) {
                        i = dVar.f4915c;
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Given tag (");
                        sb.append(str4);
                        sb.append(") value didn't match with one of expected ");
                        sb.append("formats: ");
                        sb.append(f4728eS[dVar.f4915c]);
                        sb.append(dVar.f4916d == -1 ? "" : ", " + f4728eS[dVar.f4916d]);
                        sb.append(" (guess: ");
                        sb.append(f4728eS[((Integer) d.first).intValue()]);
                        sb.append(((Integer) d.second).intValue() == -1 ? "" : ", " + f4728eS[((Integer) d.second).intValue()]);
                        sb.append(")");
                        Log.w(f4793fe, sb.toString());
                    }
                    switch (i) {
                        case 1:
                            this.f4888gZ[i4].put(str4, C0550c.m34145a(str3));
                            continue;
                        case 2:
                        case 7:
                            this.f4888gZ[i4].put(str4, C0550c.m34137b(str3));
                            continue;
                        case 3:
                            String[] split = str3.split(",", -1);
                            int[] iArr = new int[split.length];
                            for (int i5 = 0; i5 < split.length; i5++) {
                                iArr[i5] = Integer.parseInt(split[i5]);
                            }
                            this.f4888gZ[i4].put(str4, C0550c.m34142a(iArr, this.f4890hb));
                            continue;
                        case 4:
                            String[] split2 = str3.split(",", -1);
                            long[] jArr = new long[split2.length];
                            for (int i6 = 0; i6 < split2.length; i6++) {
                                jArr[i6] = Long.parseLong(split2[i6]);
                            }
                            this.f4888gZ[i4].put(str4, C0550c.m34141a(jArr, this.f4890hb));
                            continue;
                        case 5:
                            String[] split3 = str3.split(",", -1);
                            C0552e[] eVarArr = new C0552e[split3.length];
                            for (int i7 = 0; i7 < split3.length; i7++) {
                                String[] split4 = split3[i7].split("/", -1);
                                eVarArr[i7] = new C0552e((long) Double.parseDouble(split4[0]), (long) Double.parseDouble(split4[1]));
                            }
                            this.f4888gZ[i4].put(str4, C0550c.m34140a(eVarArr, this.f4890hb));
                            continue;
                        case 6:
                        case 8:
                        case 11:
                        default:
                            Log.w(f4793fe, "Data format isn't one of expected formats: " + i);
                            continue;
                        case 9:
                            String[] split5 = str3.split(",", -1);
                            int[] iArr2 = new int[split5.length];
                            for (int i8 = 0; i8 < split5.length; i8++) {
                                iArr2[i8] = Integer.parseInt(split5[i8]);
                            }
                            this.f4888gZ[i4].put(str4, C0550c.m34135b(iArr2, this.f4890hb));
                            continue;
                        case 10:
                            String[] split6 = str3.split(",", -1);
                            C0552e[] eVarArr2 = new C0552e[split6.length];
                            int i9 = 0;
                            while (i9 < split6.length) {
                                String[] split7 = split6[i9].split("/", -1);
                                eVarArr2[i9] = new C0552e((long) Double.parseDouble(split7[0]), (long) Double.parseDouble(split7[i3]));
                                i9++;
                                i3 = 1;
                            }
                            this.f4888gZ[i4].put(str4, C0550c.m34134b(eVarArr2, this.f4890hb));
                            continue;
                        case 12:
                            String[] split8 = str3.split(",", -1);
                            double[] dArr = new double[split8.length];
                            for (int i10 = 0; i10 < split8.length; i10++) {
                                dArr[i10] = Double.parseDouble(split8[i10]);
                            }
                            this.f4888gZ[i4].put(str4, C0550c.m34143a(dArr, this.f4890hb));
                            continue;
                    }
                }
            }
            i4++;
            i2 = 2;
            i3 = 1;
        }
    }

    /* renamed from: a */
    public void m34223a() {
        m34202a(f4762f, Integer.toString(1));
    }

    /* renamed from: a */
    public void m34220a(int i) {
        if (i % 90 == 0) {
            int a = m34204a(f4762f, 1);
            int i2 = 0;
            if (f4806fr.contains(Integer.valueOf(a))) {
                int indexOf = (f4806fr.indexOf(Integer.valueOf(a)) + (i / 90)) % 4;
                if (indexOf < 0) {
                    i2 = 4;
                }
                i2 = f4806fr.get(indexOf + i2).intValue();
            } else if (f4807fs.contains(Integer.valueOf(a))) {
                int indexOf2 = (f4807fs.indexOf(Integer.valueOf(a)) + (i / 90)) % 4;
                if (indexOf2 < 0) {
                    i2 = 4;
                }
                i2 = f4807fs.get(indexOf2 + i2).intValue();
            }
            m34202a(f4762f, Integer.toString(i2));
            return;
        }
        throw new IllegalArgumentException("degree should be a multiple of 90");
    }

    /* renamed from: b */
    public void m34197b() {
        int i = 1;
        switch (m34204a(f4762f, 1)) {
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
        m34202a(f4762f, Integer.toString(i));
    }

    /* renamed from: c */
    public void m34186c() {
        int i = 1;
        switch (m34204a(f4762f, 1)) {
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
        m34202a(f4762f, Integer.toString(i));
    }

    /* renamed from: d */
    public boolean m34180d() {
        int a = m34204a(f4762f, 1);
        if (!(a == 2 || a == 7)) {
            switch (a) {
                case 4:
                case 5:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public int m34175e() {
        switch (m34204a(f4762f, 1)) {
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

    /* renamed from: a */
    private boolean m34203a(String str, C0550c cVar) {
        boolean z = false;
        for (int i = 0; i < f4734eY.length; i++) {
            if (this.f4888gZ[i].containsKey(str)) {
                this.f4888gZ[i].put(str, cVar);
                z = true;
            }
        }
        return z;
    }

    /* renamed from: c */
    private void m34182c(String str) {
        for (int i = 0; i < f4734eY.length; i++) {
            this.f4888gZ[i].remove(str);
        }
    }

    /* renamed from: a */
    private void m34209a(@NonNull InputStream inputStream) throws IOException {
        for (int i = 0; i < f4734eY.length; i++) {
            try {
                try {
                    this.f4888gZ[i] = new HashMap<>();
                } catch (IOException unused) {
                    this.f4901hm = false;
                }
            } finally {
                m34161q();
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        this.f4887gY = m34211a(bufferedInputStream);
        C0548a aVar = new C0548a(bufferedInputStream);
        switch (this.f4887gY) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
                m34216a(aVar);
                break;
            case 4:
                m34214a(aVar, 0, 0);
                break;
            case 7:
                m34184c(aVar);
                break;
            case 9:
                m34195b(aVar);
                break;
            case 10:
                m34179d(aVar);
                break;
        }
        m34172f(aVar);
        this.f4901hm = true;
    }

    /* renamed from: p */
    private void m34162p() {
        for (int i = 0; i < this.f4888gZ.length; i++) {
            Log.d(f4793fe, "The size of tag group[" + i + "]: " + this.f4888gZ[i].size());
            for (Map.Entry<String, C0550c> entry : this.f4888gZ[i].entrySet()) {
                C0550c value = entry.getValue();
                Log.d(f4793fe, "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.m34132d(this.f4890hb) + "'");
            }
        }
    }

    /* renamed from: f */
    public void m34173f() throws IOException {
        Throwable th;
        FileInputStream fileInputStream;
        if (!this.f4901hm || this.f4887gY != 4) {
            throw new IOException("ExifInterface only supports saving attributes on JPEG formats.");
        } else if (this.f4885gW != null) {
            this.f4894hf = m34170h();
            File file = new File(this.f4885gW + ".tmp");
            if (new File(this.f4885gW).renameTo(file)) {
                FileOutputStream fileOutputStream = null;
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(this.f4885gW);
                        try {
                            m34208a(fileInputStream, fileOutputStream2);
                            m34210a((Closeable) fileInputStream);
                            m34210a((Closeable) fileOutputStream2);
                            file.delete();
                            this.f4894hf = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream2;
                            m34210a((Closeable) fileInputStream);
                            m34210a((Closeable) fileOutputStream);
                            file.delete();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    fileInputStream = null;
                }
            } else {
                throw new IOException("Could not rename to " + file.getAbsolutePath());
            }
        } else {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
    }

    /* renamed from: g */
    public boolean m34171g() {
        return this.f4891hc;
    }

    @Nullable
    /* renamed from: h */
    public byte[] m34170h() {
        int i = this.f4895hg;
        if (i == 6 || i == 7) {
            return m34169i();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Unknown variable types count: 1 */
    @androidx.annotation.Nullable
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] m34169i() {
        /*
            r8 = this;
            boolean r0 = r8.f4891hc
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            byte[] r0 = r8.f4894hf
            if (r0 == 0) goto L_0x000b
            return r0
        L_0x000b:
            android.content.res.AssetManager$AssetInputStream r0 = r8.f4886gX     // Catch: all -> 0x006d, IOException -> 0x0072
            if (r0 == 0) goto L_0x0028
            android.content.res.AssetManager$AssetInputStream r0 = r8.f4886gX     // Catch: all -> 0x006d, IOException -> 0x0072
            boolean r2 = r0.markSupported()     // Catch: IOException -> 0x0026, all -> 0x007f
            if (r2 == 0) goto L_0x001b
            r0.reset()     // Catch: IOException -> 0x0026, all -> 0x007f
            goto L_0x0035
        L_0x001b:
            java.lang.String r2 = "ExifInterface"
            java.lang.String r3 = "Cannot read thumbnail from inputstream without mark/reset support"
            android.util.Log.d(r2, r3)     // Catch: IOException -> 0x0026, all -> 0x007f
            m34210a(r0)
            return r1
        L_0x0026:
            r2 = move-exception
            goto L_0x0074
        L_0x0028:
            java.lang.String r0 = r8.f4885gW     // Catch: all -> 0x006d, IOException -> 0x0072
            if (r0 == 0) goto L_0x0034
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: all -> 0x006d, IOException -> 0x0072
            java.lang.String r2 = r8.f4885gW     // Catch: all -> 0x006d, IOException -> 0x0072
            r0.<init>(r2)     // Catch: all -> 0x006d, IOException -> 0x0072
            goto L_0x0035
        L_0x0034:
            r0 = r1
        L_0x0035:
            if (r0 == 0) goto L_0x0067
            int r2 = r8.f4892hd     // Catch: IOException -> 0x0026, all -> 0x007f
            long r2 = (long) r2     // Catch: IOException -> 0x0026, all -> 0x007f
            long r2 = r0.skip(r2)     // Catch: IOException -> 0x0026, all -> 0x007f
            int r4 = r8.f4892hd     // Catch: IOException -> 0x0026, all -> 0x007f
            long r4 = (long) r4     // Catch: IOException -> 0x0026, all -> 0x007f
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto L_0x005f
            int r2 = r8.f4893he     // Catch: IOException -> 0x0026, all -> 0x007f
            byte[] r2 = new byte[r2]     // Catch: IOException -> 0x0026, all -> 0x007f
            int r3 = r0.read(r2)     // Catch: IOException -> 0x0026, all -> 0x007f
            int r4 = r8.f4893he     // Catch: IOException -> 0x0026, all -> 0x007f
            if (r3 != r4) goto L_0x0057
            r8.f4894hf = r2     // Catch: IOException -> 0x0026, all -> 0x007f
            m34210a(r0)
            return r2
        L_0x0057:
            java.io.IOException r2 = new java.io.IOException     // Catch: IOException -> 0x0026, all -> 0x007f
            java.lang.String r3 = "Corrupted image"
            r2.<init>(r3)     // Catch: IOException -> 0x0026, all -> 0x007f
            throw r2     // Catch: IOException -> 0x0026, all -> 0x007f
        L_0x005f:
            java.io.IOException r2 = new java.io.IOException     // Catch: IOException -> 0x0026, all -> 0x007f
            java.lang.String r3 = "Corrupted image"
            r2.<init>(r3)     // Catch: IOException -> 0x0026, all -> 0x007f
            throw r2     // Catch: IOException -> 0x0026, all -> 0x007f
        L_0x0067:
            java.io.FileNotFoundException r2 = new java.io.FileNotFoundException     // Catch: IOException -> 0x0026, all -> 0x007f
            r2.<init>()     // Catch: IOException -> 0x0026, all -> 0x007f
            throw r2     // Catch: IOException -> 0x0026, all -> 0x007f
        L_0x006d:
            r0 = move-exception
            r7 = r1
            r1 = r0
            r0 = r7
            goto L_0x0080
        L_0x0072:
            r2 = move-exception
            r0 = r1
        L_0x0074:
            java.lang.String r3 = "ExifInterface"
            java.lang.String r4 = "Encountered exception while getting thumbnail"
            android.util.Log.d(r3, r4, r2)     // Catch: all -> 0x007f
            m34210a(r0)
            return r1
        L_0x007f:
            r1 = move-exception
        L_0x0080:
            m34210a(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.m34169i():byte[]");
    }

    @Nullable
    /* renamed from: j */
    public Bitmap m34168j() {
        if (!this.f4891hc) {
            return null;
        }
        if (this.f4894hf == null) {
            this.f4894hf = m34169i();
        }
        int i = this.f4895hg;
        if (i == 6 || i == 7) {
            return BitmapFactory.decodeByteArray(this.f4894hf, 0, this.f4893he);
        }
        if (i == 1) {
            int[] iArr = new int[this.f4894hf.length / 3];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                byte[] bArr = this.f4894hf;
                int i3 = i2 * 3;
                iArr[i2] = (bArr[i3] << 16) + 0 + (bArr[i3 + 1] << 8) + bArr[i3 + 2];
            }
            C0550c cVar = this.f4888gZ[4].get(f4550b);
            C0550c cVar2 = this.f4888gZ[4].get(f4497a);
            if (!(cVar == null || cVar2 == null)) {
                return Bitmap.createBitmap(iArr, cVar2.m34133c(this.f4890hb), cVar.m34133c(this.f4890hb), Bitmap.Config.ARGB_8888);
            }
        }
        return null;
    }

    /* renamed from: k */
    public boolean m34167k() {
        int i = this.f4895hg;
        return i == 6 || i == 7;
    }

    @Nullable
    /* renamed from: l */
    public long[] m34166l() {
        if (!this.f4891hc) {
            return null;
        }
        return new long[]{this.f4892hd, this.f4893he};
    }

    @Deprecated
    /* renamed from: a */
    public boolean m34198a(float[] fArr) {
        double[] m = m34165m();
        if (m == null) {
            return false;
        }
        fArr[0] = (float) m[0];
        fArr[1] = (float) m[1];
        return true;
    }

    @Nullable
    /* renamed from: m */
    public double[] m34165m() {
        String a = m34206a(f4522aY);
        String a2 = m34206a(f4521aX);
        String a3 = m34206a(f4577ba);
        String a4 = m34206a(f4523aZ);
        if (a == null || a2 == null || a3 == null || a4 == null) {
            return null;
        }
        try {
            return new double[]{m34189b(a, a2), m34189b(a3, a4)};
        } catch (IllegalArgumentException unused) {
            Log.w(f4793fe, "Latitude/longitude values are not parseable. " + String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", a, a2, a3, a4));
            return null;
        }
    }

    /* renamed from: a */
    public void m34217a(Location location) {
        if (location != null) {
            m34202a(f4600bx, location.getProvider());
            m34221a(location.getLatitude(), location.getLongitude());
            m34196b(location.getAltitude());
            m34202a(f4585bi, "K");
            m34202a(f4586bj, new C0552e((location.getSpeed() * ((float) TimeUnit.HOURS.toSeconds(1L))) / 1000.0f).toString());
            String[] split = f4770fH.format(new Date(location.getTime())).split("\\s+", -1);
            m34202a(f4602bz, split[0]);
            m34202a(f4580bd, split[1]);
        }
    }

    /* renamed from: a */
    public void m34221a(double d, double d2) {
        if (d < -90.0d || d > 90.0d || Double.isNaN(d)) {
            throw new IllegalArgumentException("Latitude value " + d + " is not valid.");
        } else if (d2 < -180.0d || d2 > 180.0d || Double.isNaN(d2)) {
            throw new IllegalArgumentException("Longitude value " + d2 + " is not valid.");
        } else {
            m34202a(f4521aX, d >= 0.0d ? "N" : f4741ef);
            m34202a(f4522aY, m34185c(Math.abs(d)));
            m34202a(f4523aZ, d2 >= 0.0d ? f4742eg : f4743eh);
            m34202a(f4577ba, m34185c(Math.abs(d2)));
        }
    }

    /* renamed from: a */
    public double m34222a(double d) {
        double a = m34205a(f4579bc, -1.0d);
        int a2 = m34204a(f4578bb, -1);
        if (a < 0.0d || a2 < 0) {
            return d;
        }
        int i = 1;
        if (a2 == 1) {
            i = -1;
        }
        return a * i;
    }

    /* renamed from: b */
    public void m34196b(double d) {
        String str = d >= 0.0d ? "0" : "1";
        m34202a(f4579bc, new C0552e(Math.abs(d)).toString());
        m34202a(f4578bb, str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public void m34218a(long j) {
        m34202a(f4882x, f4770fH.format(new Date(j)));
        m34202a(f4488R, Long.toString(j % 1000));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: n */
    public long m34164n() {
        String a = m34206a(f4882x);
        if (a == null || !f4865hn.matcher(a).matches()) {
            return -1L;
        }
        try {
            Date parse = f4770fH.parse(a, new ParsePosition(0));
            if (parse == null) {
                return -1L;
            }
            long time = parse.getTime();
            String a2 = m34206a(f4488R);
            if (a2 == null) {
                return time;
            }
            try {
                long parseLong = Long.parseLong(a2);
                while (parseLong > 1000) {
                    parseLong /= 10;
                }
                return time + parseLong;
            } catch (NumberFormatException unused) {
                return time;
            }
        } catch (IllegalArgumentException unused2) {
            return -1L;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: o */
    public long m34163o() {
        String a = m34206a(f4602bz);
        String a2 = m34206a(f4580bd);
        if (a == null || a2 == null || (!f4865hn.matcher(a).matches() && !f4865hn.matcher(a2).matches())) {
            return -1L;
        }
        try {
            Date parse = f4770fH.parse(a + ' ' + a2, new ParsePosition(0));
            if (parse == null) {
                return -1L;
            }
            return parse.getTime();
        } catch (IllegalArgumentException unused) {
            return -1L;
        }
    }

    /* renamed from: b */
    private static double m34189b(String str, String str2) {
        try {
            String[] split = str.split(",", -1);
            String[] split2 = split[0].split("/", -1);
            double parseDouble = Double.parseDouble(split2[0].trim()) / Double.parseDouble(split2[1].trim());
            String[] split3 = split[1].split("/", -1);
            double parseDouble2 = Double.parseDouble(split3[0].trim()) / Double.parseDouble(split3[1].trim());
            String[] split4 = split[2].split("/", -1);
            double parseDouble3 = parseDouble + (parseDouble2 / 60.0d) + ((Double.parseDouble(split4[0].trim()) / Double.parseDouble(split4[1].trim())) / 3600.0d);
            if (!str2.equals(f4741ef) && !str2.equals(f4743eh)) {
                if (!str2.equals("N") && !str2.equals(f4742eg)) {
                    throw new IllegalArgumentException();
                }
                return parseDouble3;
            }
            return -parseDouble3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: c */
    private String m34185c(double d) {
        long j = (long) d;
        double d2 = d - j;
        long j2 = (long) (d2 * 60.0d);
        long round = Math.round((d2 - (j2 / 60.0d)) * 3600.0d * 1.0E7d);
        return j + "/1," + j2 + "/1," + round + "/10000000";
    }

    /* renamed from: a */
    private int m34211a(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (m34200a(bArr)) {
            return 4;
        }
        if (m34187b(bArr)) {
            return 9;
        }
        if (m34181c(bArr)) {
            return 7;
        }
        return m34176d(bArr) ? 10 : 0;
    }

    /* renamed from: a */
    private static boolean m34200a(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = f4724eO;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    /* renamed from: b */
    private boolean m34187b(byte[] bArr) throws IOException {
        byte[] bytes = f4809fu.getBytes(Charset.defaultCharset());
        for (int i = 0; i < bytes.length; i++) {
            if (bArr[i] != bytes[i]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    private boolean m34181c(byte[] bArr) throws IOException {
        C0548a aVar = new C0548a(bArr);
        this.f4890hb = m34174e(aVar);
        aVar.m34158a(this.f4890hb);
        short readShort = aVar.readShort();
        aVar.close();
        return readShort == 20306 || readShort == 21330;
    }

    /* renamed from: d */
    private boolean m34176d(byte[] bArr) throws IOException {
        C0548a aVar = new C0548a(bArr);
        this.f4890hb = m34174e(aVar);
        aVar.m34158a(this.f4890hb);
        short readShort = aVar.readShort();
        aVar.close();
        return readShort == 85;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x011d, code lost:
        r9.m34158a(r8.f4890hb);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0122, code lost:
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0051 A[FALL_THROUGH] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m34214a(androidx.exifinterface.media.ExifInterface.C0548a r9, int r10, int r11) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.m34214a(androidx.exifinterface.media.ExifInterface$a, int, int):void");
    }

    /* renamed from: a */
    private void m34216a(C0548a aVar) throws IOException {
        C0550c cVar;
        m34215a(aVar, aVar.available());
        m34194b(aVar, 0);
        m34178d(aVar, 0);
        m34178d(aVar, 5);
        m34178d(aVar, 4);
        m34192b((InputStream) aVar);
        if (this.f4887gY == 8 && (cVar = this.f4888gZ[1].get(f4483M)) != null) {
            C0548a aVar2 = new C0548a(cVar.f4912c);
            aVar2.m34158a(this.f4890hb);
            aVar2.m34159a(6L);
            m34194b(aVar2, 9);
            C0550c cVar2 = this.f4888gZ[9].get(f4477G);
            if (cVar2 != null) {
                this.f4888gZ[1].put(f4477G, cVar2);
            }
        }
    }

    /* renamed from: b */
    private void m34195b(C0548a aVar) throws IOException {
        aVar.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        aVar.read(bArr);
        aVar.skipBytes(4);
        aVar.read(bArr2);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        m34214a(aVar, i, 5);
        aVar.m34159a(i2);
        aVar.m34158a(ByteOrder.BIG_ENDIAN);
        int readInt = aVar.readInt();
        for (int i3 = 0; i3 < readInt; i3++) {
            int readUnsignedShort = aVar.readUnsignedShort();
            int readUnsignedShort2 = aVar.readUnsignedShort();
            if (readUnsignedShort == f4839gb.f4913a) {
                short readShort = aVar.readShort();
                short readShort2 = aVar.readShort();
                C0550c a = C0550c.m34148a((int) readShort, this.f4890hb);
                C0550c a2 = C0550c.m34148a((int) readShort2, this.f4890hb);
                this.f4888gZ[0].put(f4550b, a);
                this.f4888gZ[0].put(f4497a, a2);
                return;
            }
            aVar.skipBytes(readUnsignedShort2);
        }
    }

    /* renamed from: c */
    private void m34184c(C0548a aVar) throws IOException {
        m34216a(aVar);
        C0550c cVar = this.f4888gZ[1].get(f4483M);
        if (cVar != null) {
            C0548a aVar2 = new C0548a(cVar.f4912c);
            aVar2.m34158a(this.f4890hb);
            byte[] bArr = new byte[f4763fA.length];
            aVar2.readFully(bArr);
            aVar2.m34159a(0L);
            byte[] bArr2 = new byte[f4764fB.length];
            aVar2.readFully(bArr2);
            if (Arrays.equals(bArr, f4763fA)) {
                aVar2.m34159a(8L);
            } else if (Arrays.equals(bArr2, f4764fB)) {
                aVar2.m34159a(12L);
            }
            m34194b(aVar2, 6);
            C0550c cVar2 = this.f4888gZ[7].get(f4559bI);
            C0550c cVar3 = this.f4888gZ[7].get(f4560bJ);
            if (!(cVar2 == null || cVar3 == null)) {
                this.f4888gZ[5].put(f4875q, cVar2);
                this.f4888gZ[5].put(f4876r, cVar3);
            }
            C0550c cVar4 = this.f4888gZ[8].get(f4561bK);
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.m34144a(this.f4890hb);
                if (iArr == null || iArr.length != 4) {
                    Log.w(f4793fe, "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                } else if (iArr[2] > iArr[0] && iArr[3] > iArr[1]) {
                    int i = (iArr[2] - iArr[0]) + 1;
                    int i2 = (iArr[3] - iArr[1]) + 1;
                    if (i < i2) {
                        int i3 = i + i2;
                        i2 = i3 - i2;
                        i = i3 - i2;
                    }
                    C0550c a = C0550c.m34148a(i, this.f4890hb);
                    C0550c a2 = C0550c.m34148a(i2, this.f4890hb);
                    this.f4888gZ[0].put(f4497a, a);
                    this.f4888gZ[0].put(f4550b, a2);
                }
            }
        }
    }

    /* renamed from: d */
    private void m34179d(C0548a aVar) throws IOException {
        m34216a(aVar);
        if (this.f4888gZ[0].get(f4567bQ) != null) {
            m34214a(aVar, this.f4900hl, 5);
        }
        C0550c cVar = this.f4888gZ[0].get(f4566bP);
        C0550c cVar2 = this.f4888gZ[1].get(f4496Z);
        if (cVar != null && cVar2 == null) {
            this.f4888gZ[1].put(f4496Z, cVar);
        }
    }

    /* renamed from: a */
    private void m34208a(InputStream inputStream, OutputStream outputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        C0549b bVar = new C0549b(outputStream, ByteOrder.BIG_ENDIAN);
        if (dataInputStream.readByte() == -1) {
            bVar.m34156a(-1);
            if (dataInputStream.readByte() == -40) {
                bVar.m34156a(-40);
                bVar.m34156a(-1);
                bVar.m34156a(-31);
                m34212a(bVar, 6);
                byte[] bArr = new byte[4096];
                while (dataInputStream.readByte() == -1) {
                    byte readByte = dataInputStream.readByte();
                    if (readByte != -31) {
                        switch (readByte) {
                            case -39:
                            case -38:
                                bVar.m34156a(-1);
                                bVar.m34156a((int) readByte);
                                m34191b(dataInputStream, bVar);
                                return;
                            default:
                                bVar.m34156a(-1);
                                bVar.m34156a((int) readByte);
                                int readUnsignedShort = dataInputStream.readUnsignedShort();
                                bVar.m34151c(readUnsignedShort);
                                int i = readUnsignedShort - 2;
                                if (i >= 0) {
                                    while (i > 0) {
                                        int read = dataInputStream.read(bArr, 0, Math.min(i, bArr.length));
                                        if (read >= 0) {
                                            bVar.write(bArr, 0, read);
                                            i -= read;
                                        }
                                    }
                                    break;
                                } else {
                                    throw new IOException("Invalid length");
                                }
                        }
                    } else {
                        int readUnsignedShort2 = dataInputStream.readUnsignedShort() - 2;
                        if (readUnsignedShort2 >= 0) {
                            byte[] bArr2 = new byte[6];
                            if (readUnsignedShort2 >= 6) {
                                if (dataInputStream.read(bArr2) != 6) {
                                    throw new IOException("Invalid exif");
                                } else if (Arrays.equals(bArr2, f4789fa)) {
                                    int i2 = readUnsignedShort2 - 6;
                                    if (dataInputStream.skipBytes(i2) != i2) {
                                        throw new IOException("Invalid length");
                                    }
                                }
                            }
                            bVar.m34156a(-1);
                            bVar.m34156a((int) readByte);
                            bVar.m34151c(readUnsignedShort2 + 2);
                            if (readUnsignedShort2 >= 6) {
                                readUnsignedShort2 -= 6;
                                bVar.write(bArr2);
                            }
                            while (readUnsignedShort2 > 0) {
                                int read2 = dataInputStream.read(bArr, 0, Math.min(readUnsignedShort2, bArr.length));
                                if (read2 >= 0) {
                                    bVar.write(bArr, 0, read2);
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

    /* renamed from: a */
    private void m34199a(byte[] bArr, int i) throws IOException {
        C0548a aVar = new C0548a(bArr);
        m34215a(aVar, bArr.length);
        m34194b(aVar, i);
    }

    /* renamed from: q */
    private void m34161q() {
        String a = m34206a(f4486P);
        if (a != null && m34206a(f4882x) == null) {
            this.f4888gZ[0].put(f4882x, C0550c.m34137b(a));
        }
        if (m34206a(f4497a) == null) {
            this.f4888gZ[0].put(f4497a, C0550c.m34147a(0L, this.f4890hb));
        }
        if (m34206a(f4550b) == null) {
            this.f4888gZ[0].put(f4550b, C0550c.m34147a(0L, this.f4890hb));
        }
        if (m34206a(f4762f) == null) {
            this.f4888gZ[0].put(f4762f, C0550c.m34147a(0L, this.f4890hb));
        }
        if (m34206a(f4538ao) == null) {
            this.f4888gZ[1].put(f4538ao, C0550c.m34147a(0L, this.f4890hb));
        }
    }

    /* renamed from: e */
    private ByteOrder m34174e(C0548a aVar) throws IOException {
        short readShort = aVar.readShort();
        if (readShort == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
    }

    /* renamed from: a */
    private void m34215a(C0548a aVar, int i) throws IOException {
        this.f4890hb = m34174e(aVar);
        aVar.m34158a(this.f4890hb);
        int readUnsignedShort = aVar.readUnsignedShort();
        int i2 = this.f4887gY;
        if (i2 == 7 || i2 == 10 || readUnsignedShort == 42) {
            int readInt = aVar.readInt();
            if (readInt < 8 || readInt >= i) {
                throw new IOException("Invalid first Ifd offset: " + readInt);
            }
            int i3 = readInt - 8;
            if (i3 > 0 && aVar.skipBytes(i3) != i3) {
                throw new IOException("Couldn't jump to first Ifd: " + i3);
            }
            return;
        }
        throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f4  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m34194b(androidx.exifinterface.media.ExifInterface.C0548a r21, int r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 842
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.m34194b(androidx.exifinterface.media.ExifInterface$a, int):void");
    }

    /* renamed from: c */
    private void m34183c(C0548a aVar, int i) throws IOException {
        C0550c cVar;
        C0550c cVar2 = this.f4888gZ[i].get(f4550b);
        C0550c cVar3 = this.f4888gZ[i].get(f4497a);
        if ((cVar2 == null || cVar3 == null) && (cVar = this.f4888gZ[i].get(f4875q)) != null) {
            m34214a(aVar, cVar.m34133c(this.f4890hb), i);
        }
    }

    /* renamed from: f */
    private void m34172f(C0548a aVar) throws IOException {
        HashMap<String, C0550c> hashMap = this.f4888gZ[4];
        C0550c cVar = hashMap.get(f4656d);
        if (cVar != null) {
            this.f4895hg = cVar.m34133c(this.f4890hb);
            int i = this.f4895hg;
            if (i != 1) {
                switch (i) {
                    case 6:
                        m34213a(aVar, hashMap);
                        return;
                    case 7:
                        break;
                    default:
                        return;
                }
            }
            if (m34201a((HashMap) hashMap)) {
                m34193b(aVar, hashMap);
                return;
            }
            return;
        }
        this.f4895hg = 6;
        m34213a(aVar, hashMap);
    }

    /* renamed from: a */
    private void m34213a(C0548a aVar, HashMap hashMap) throws IOException {
        C0550c cVar = (C0550c) hashMap.get(f4875q);
        C0550c cVar2 = (C0550c) hashMap.get(f4876r);
        if (cVar != null && cVar2 != null) {
            int c = cVar.m34133c(this.f4890hb);
            int min = Math.min(cVar2.m34133c(this.f4890hb), aVar.available() - c);
            int i = this.f4887gY;
            if (i == 4 || i == 9 || i == 10) {
                c += this.f4896hh;
            } else if (i == 7) {
                c += this.f4897hi;
            }
            if (c > 0 && min > 0) {
                this.f4891hc = true;
                this.f4892hd = c;
                this.f4893he = min;
                if (this.f4885gW == null && this.f4886gX == null) {
                    byte[] bArr = new byte[min];
                    aVar.m34159a(c);
                    aVar.readFully(bArr);
                    this.f4894hf = bArr;
                }
            }
        }
    }

    /* renamed from: b */
    private void m34193b(C0548a aVar, HashMap hashMap) throws IOException {
        C0550c cVar = (C0550c) hashMap.get(f4872n);
        C0550c cVar2 = (C0550c) hashMap.get(f4874p);
        if (cVar != null && cVar2 != null) {
            long[] a = m34207a(cVar.m34144a(this.f4890hb));
            long[] a2 = m34207a(cVar2.m34144a(this.f4890hb));
            if (a == null) {
                Log.w(f4793fe, "stripOffsets should not be null.");
            } else if (a2 == null) {
                Log.w(f4793fe, "stripByteCounts should not be null.");
            } else {
                long j = 0;
                for (long j2 : a2) {
                    j += j2;
                }
                byte[] bArr = new byte[(int) j];
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < a.length; i3++) {
                    int i4 = (int) a[i3];
                    int i5 = (int) a2[i3];
                    int i6 = i4 - i;
                    if (i6 < 0) {
                        Log.d(f4793fe, "Invalid strip offset value");
                    }
                    aVar.m34159a(i6);
                    int i7 = i + i6;
                    byte[] bArr2 = new byte[i5];
                    aVar.read(bArr2);
                    i = i7 + i5;
                    System.arraycopy(bArr2, 0, bArr, i2, bArr2.length);
                    i2 += bArr2.length;
                }
                this.f4891hc = true;
                this.f4894hf = bArr;
                this.f4893he = bArr.length;
            }
        }
    }

    /* renamed from: a */
    private boolean m34201a(HashMap hashMap) throws IOException {
        C0550c cVar;
        C0550c cVar2 = (C0550c) hashMap.get(f4603c);
        if (cVar2 == null) {
            return false;
        }
        int[] iArr = (int[]) cVar2.m34144a(this.f4890hb);
        if (Arrays.equals(f4715eF, iArr)) {
            return true;
        }
        if (this.f4887gY != 3 || (cVar = (C0550c) hashMap.get(f4709e)) == null) {
            return false;
        }
        int c = cVar.m34133c(this.f4890hb);
        return (c == 1 && Arrays.equals(iArr, f4717eH)) || (c == 6 && Arrays.equals(iArr, f4715eF));
    }

    /* renamed from: b */
    private boolean m34188b(HashMap hashMap) throws IOException {
        C0550c cVar = (C0550c) hashMap.get(f4550b);
        C0550c cVar2 = (C0550c) hashMap.get(f4497a);
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.m34133c(this.f4890hb) <= 512 && cVar2.m34133c(this.f4890hb) <= 512;
    }

    /* renamed from: b */
    private void m34192b(InputStream inputStream) throws IOException {
        m34219a(0, 5);
        m34219a(0, 4);
        m34219a(5, 4);
        C0550c cVar = this.f4888gZ[1].get(f4479I);
        C0550c cVar2 = this.f4888gZ[1].get(f4480J);
        if (!(cVar == null || cVar2 == null)) {
            this.f4888gZ[0].put(f4497a, cVar);
            this.f4888gZ[0].put(f4550b, cVar2);
        }
        if (this.f4888gZ[4].isEmpty() && m34188b(this.f4888gZ[5])) {
            HashMap<String, C0550c>[] hashMapArr = this.f4888gZ;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap<>();
        }
        if (!m34188b(this.f4888gZ[4])) {
            Log.d(f4793fe, "No image meets the size requirements of a thumbnail image.");
        }
    }

    /* renamed from: d */
    private void m34178d(C0548a aVar, int i) throws IOException {
        C0550c cVar;
        C0550c cVar2;
        C0550c cVar3 = this.f4888gZ[i].get(f4557bG);
        C0550c cVar4 = this.f4888gZ[i].get(f4565bO);
        C0550c cVar5 = this.f4888gZ[i].get(f4563bM);
        C0550c cVar6 = this.f4888gZ[i].get(f4562bL);
        C0550c cVar7 = this.f4888gZ[i].get(f4564bN);
        if (cVar3 != null) {
            if (cVar3.f4910a == 5) {
                C0552e[] eVarArr = (C0552e[]) cVar3.m34144a(this.f4890hb);
                if (eVarArr == null || eVarArr.length != 2) {
                    Log.w(f4793fe, "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                    return;
                }
                cVar2 = C0550c.m34146a(eVarArr[0], this.f4890hb);
                cVar = C0550c.m34146a(eVarArr[1], this.f4890hb);
            } else {
                int[] iArr = (int[]) cVar3.m34144a(this.f4890hb);
                if (iArr == null || iArr.length != 2) {
                    Log.w(f4793fe, "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                cVar2 = C0550c.m34148a(iArr[0], this.f4890hb);
                cVar = C0550c.m34148a(iArr[1], this.f4890hb);
            }
            this.f4888gZ[i].put(f4497a, cVar2);
            this.f4888gZ[i].put(f4550b, cVar);
        } else if (cVar4 == null || cVar5 == null || cVar6 == null || cVar7 == null) {
            m34183c(aVar, i);
        } else {
            int c = cVar4.m34133c(this.f4890hb);
            int c2 = cVar6.m34133c(this.f4890hb);
            int c3 = cVar7.m34133c(this.f4890hb);
            int c4 = cVar5.m34133c(this.f4890hb);
            if (c2 > c && c3 > c4) {
                C0550c a = C0550c.m34148a(c2 - c, this.f4890hb);
                C0550c a2 = C0550c.m34148a(c3 - c4, this.f4890hb);
                this.f4888gZ[i].put(f4550b, a);
                this.f4888gZ[i].put(f4497a, a2);
            }
        }
    }

    /* renamed from: a */
    private int m34212a(C0549b bVar, int i) throws IOException {
        C0551d[][] dVarArr = f4734eY;
        int[] iArr = new int[dVarArr.length];
        int[] iArr2 = new int[dVarArr.length];
        for (C0551d dVar : f4851gn) {
            m34182c(dVar.f4914b);
        }
        m34182c(f4852go.f4914b);
        m34182c(f4853gp.f4914b);
        for (int i2 = 0; i2 < f4734eY.length; i2++) {
            for (Object obj : this.f4888gZ[i2].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.f4888gZ[i2].remove(entry.getKey());
                }
            }
        }
        if (!this.f4888gZ[1].isEmpty()) {
            this.f4888gZ[0].put(f4851gn[1].f4914b, C0550c.m34147a(0L, this.f4890hb));
        }
        if (!this.f4888gZ[2].isEmpty()) {
            this.f4888gZ[0].put(f4851gn[2].f4914b, C0550c.m34147a(0L, this.f4890hb));
        }
        if (!this.f4888gZ[3].isEmpty()) {
            this.f4888gZ[1].put(f4851gn[3].f4914b, C0550c.m34147a(0L, this.f4890hb));
        }
        if (this.f4891hc) {
            this.f4888gZ[4].put(f4852go.f4914b, C0550c.m34147a(0L, this.f4890hb));
            this.f4888gZ[4].put(f4853gp.f4914b, C0550c.m34147a(this.f4893he, this.f4890hb));
        }
        for (int i3 = 0; i3 < f4734eY.length; i3++) {
            int i4 = 0;
            for (Map.Entry<String, C0550c> entry2 : this.f4888gZ[i3].entrySet()) {
                int a = entry2.getValue().m34150a();
                if (a > 4) {
                    i4 += a;
                }
            }
            iArr2[i3] = iArr2[i3] + i4;
        }
        int i5 = 8;
        for (int i6 = 0; i6 < f4734eY.length; i6++) {
            if (!this.f4888gZ[i6].isEmpty()) {
                iArr[i6] = i5;
                i5 += (this.f4888gZ[i6].size() * 12) + 2 + 4 + iArr2[i6];
            }
        }
        if (this.f4891hc) {
            this.f4888gZ[4].put(f4852go.f4914b, C0550c.m34147a(i5, this.f4890hb));
            this.f4892hd = i + i5;
            i5 += this.f4893he;
        }
        int i7 = i5 + 8;
        if (!this.f4888gZ[1].isEmpty()) {
            this.f4888gZ[0].put(f4851gn[1].f4914b, C0550c.m34147a(iArr[1], this.f4890hb));
        }
        if (!this.f4888gZ[2].isEmpty()) {
            this.f4888gZ[0].put(f4851gn[2].f4914b, C0550c.m34147a(iArr[2], this.f4890hb));
        }
        if (!this.f4888gZ[3].isEmpty()) {
            this.f4888gZ[1].put(f4851gn[3].f4914b, C0550c.m34147a(iArr[3], this.f4890hb));
        }
        bVar.m34151c(i7);
        bVar.write(f4789fa);
        bVar.m34153a(this.f4890hb == ByteOrder.BIG_ENDIAN ? f4726eQ : f4725eP);
        bVar.m34154a(this.f4890hb);
        bVar.m34151c(42);
        bVar.m34155a(8L);
        for (int i8 = 0; i8 < f4734eY.length; i8++) {
            if (!this.f4888gZ[i8].isEmpty()) {
                bVar.m34151c(this.f4888gZ[i8].size());
                int size = iArr[i8] + 2 + (this.f4888gZ[i8].size() * 12) + 4;
                for (Map.Entry<String, C0550c> entry3 : this.f4888gZ[i8].entrySet()) {
                    int i9 = f4855gr[i8].get(entry3.getKey()).f4913a;
                    C0550c value = entry3.getValue();
                    int a2 = value.m34150a();
                    bVar.m34151c(i9);
                    bVar.m34151c(value.f4910a);
                    bVar.m34152b(value.f4911b);
                    if (a2 > 4) {
                        bVar.m34155a(size);
                        size += a2;
                    } else {
                        bVar.write(value.f4912c);
                        if (a2 < 4) {
                            while (a2 < 4) {
                                bVar.m34156a(0);
                                a2++;
                            }
                        }
                    }
                }
                if (i8 != 0 || this.f4888gZ[4].isEmpty()) {
                    bVar.m34155a(0L);
                } else {
                    bVar.m34155a(iArr[4]);
                }
                for (Map.Entry<String, C0550c> entry4 : this.f4888gZ[i8].entrySet()) {
                    C0550c value2 = entry4.getValue();
                    if (value2.f4912c.length > 4) {
                        bVar.write(value2.f4912c, 0, value2.f4912c.length);
                    }
                }
            }
        }
        if (this.f4891hc) {
            bVar.write(m34169i());
        }
        bVar.m34154a(ByteOrder.BIG_ENDIAN);
        return i7;
    }

    /* renamed from: d */
    private static Pair<Integer, Integer> m34177d(String str) {
        if (str.contains(",")) {
            String[] split = str.split(",", -1);
            Pair<Integer, Integer> d = m34177d(split[0]);
            if (((Integer) d.first).intValue() == 2) {
                return d;
            }
            for (int i = 1; i < split.length; i++) {
                Pair<Integer, Integer> d2 = m34177d(split[i]);
                int intValue = (((Integer) d2.first).equals(d.first) || ((Integer) d2.second).equals(d.first)) ? ((Integer) d.first).intValue() : -1;
                int intValue2 = (((Integer) d.second).intValue() == -1 || (!((Integer) d2.first).equals(d.second) && !((Integer) d2.second).equals(d.second))) ? -1 : ((Integer) d.second).intValue();
                if (intValue == -1 && intValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (intValue == -1) {
                    d = new Pair<>(Integer.valueOf(intValue2), -1);
                } else if (intValue2 == -1) {
                    d = new Pair<>(Integer.valueOf(intValue), -1);
                }
            }
            return d;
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.exifinterface.media.ExifInterface$a */
    /* loaded from: classes.dex */
    public static class C0548a extends InputStream implements DataInput {

        /* renamed from: c */
        private static final ByteOrder f4902c = ByteOrder.LITTLE_ENDIAN;

        /* renamed from: d */
        private static final ByteOrder f4903d = ByteOrder.BIG_ENDIAN;

        /* renamed from: a */
        final int f4904a;

        /* renamed from: b */
        int f4905b;

        /* renamed from: e */
        private DataInputStream f4906e;

        /* renamed from: f */
        private ByteOrder f4907f;

        public C0548a(InputStream inputStream) throws IOException {
            this.f4907f = ByteOrder.BIG_ENDIAN;
            this.f4906e = new DataInputStream(inputStream);
            this.f4904a = this.f4906e.available();
            this.f4905b = 0;
            this.f4906e.mark(this.f4904a);
        }

        public C0548a(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr));
        }

        /* renamed from: a */
        public void m34158a(ByteOrder byteOrder) {
            this.f4907f = byteOrder;
        }

        /* renamed from: a */
        public void m34159a(long j) throws IOException {
            int i = this.f4905b;
            if (i > j) {
                this.f4905b = 0;
                this.f4906e.reset();
                this.f4906e.mark(this.f4904a);
            } else {
                j -= i;
            }
            int i2 = (int) j;
            if (skipBytes(i2) != i2) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        /* renamed from: a */
        public int m34160a() {
            return this.f4905b;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.f4906e.available();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.f4905b++;
            return this.f4906e.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int read = this.f4906e.read(bArr, i, i2);
            this.f4905b += read;
            return read;
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.f4905b++;
            return this.f4906e.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            Log.d(ExifInterface.f4793fe, "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.f4905b++;
            return this.f4906e.readBoolean();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.f4905b += 2;
            return this.f4906e.readChar();
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.f4905b += 2;
            return this.f4906e.readUTF();
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) throws IOException {
            this.f4905b += i2;
            if (this.f4905b > this.f4904a) {
                throw new EOFException();
            } else if (this.f4906e.read(bArr, i, i2) != i2) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f4905b += bArr.length;
            if (this.f4905b > this.f4904a) {
                throw new EOFException();
            } else if (this.f4906e.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f4905b++;
            if (this.f4905b <= this.f4904a) {
                int read = this.f4906e.read();
                if (read >= 0) {
                    return (byte) read;
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.f4905b += 2;
            if (this.f4905b <= this.f4904a) {
                int read = this.f4906e.read();
                int read2 = this.f4906e.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.f4907f;
                    if (byteOrder == f4902c) {
                        return (short) ((read2 << 8) + read);
                    }
                    if (byteOrder == f4903d) {
                        return (short) ((read << 8) + read2);
                    }
                    throw new IOException("Invalid byte order: " + this.f4907f);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f4905b += 4;
            if (this.f4905b <= this.f4904a) {
                int read = this.f4906e.read();
                int read2 = this.f4906e.read();
                int read3 = this.f4906e.read();
                int read4 = this.f4906e.read();
                if ((read | read2 | read3 | read4) >= 0) {
                    ByteOrder byteOrder = this.f4907f;
                    if (byteOrder == f4902c) {
                        return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                    }
                    if (byteOrder == f4903d) {
                        return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
                    }
                    throw new IOException("Invalid byte order: " + this.f4907f);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) throws IOException {
            int min = Math.min(i, this.f4904a - this.f4905b);
            int i2 = 0;
            while (i2 < min) {
                i2 += this.f4906e.skipBytes(min - i2);
            }
            this.f4905b += i2;
            return i2;
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f4905b += 2;
            if (this.f4905b <= this.f4904a) {
                int read = this.f4906e.read();
                int read2 = this.f4906e.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.f4907f;
                    if (byteOrder == f4902c) {
                        return (read2 << 8) + read;
                    }
                    if (byteOrder == f4903d) {
                        return (read << 8) + read2;
                    }
                    throw new IOException("Invalid byte order: " + this.f4907f);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        /* renamed from: b */
        public long m34157b() throws IOException {
            return readInt() & 4294967295L;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f4905b += 8;
            if (this.f4905b <= this.f4904a) {
                int read = this.f4906e.read();
                int read2 = this.f4906e.read();
                int read3 = this.f4906e.read();
                int read4 = this.f4906e.read();
                int read5 = this.f4906e.read();
                int read6 = this.f4906e.read();
                int read7 = this.f4906e.read();
                int read8 = this.f4906e.read();
                if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
                    ByteOrder byteOrder = this.f4907f;
                    if (byteOrder == f4902c) {
                        return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                    }
                    if (byteOrder == f4903d) {
                        return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
                    }
                    throw new IOException("Invalid byte order: " + this.f4907f);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.exifinterface.media.ExifInterface$b */
    /* loaded from: classes.dex */
    public static class C0549b extends FilterOutputStream {

        /* renamed from: a */
        private final OutputStream f4908a;

        /* renamed from: b */
        private ByteOrder f4909b;

        public C0549b(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f4908a = outputStream;
            this.f4909b = byteOrder;
        }

        /* renamed from: a */
        public void m34154a(ByteOrder byteOrder) {
            this.f4909b = byteOrder;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f4908a.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.f4908a.write(bArr, i, i2);
        }

        /* renamed from: a */
        public void m34156a(int i) throws IOException {
            this.f4908a.write(i);
        }

        /* renamed from: a */
        public void m34153a(short s) throws IOException {
            if (this.f4909b == ByteOrder.LITTLE_ENDIAN) {
                this.f4908a.write((s >>> 0) & 255);
                this.f4908a.write((s >>> 8) & 255);
            } else if (this.f4909b == ByteOrder.BIG_ENDIAN) {
                this.f4908a.write((s >>> 8) & 255);
                this.f4908a.write((s >>> 0) & 255);
            }
        }

        /* renamed from: b */
        public void m34152b(int i) throws IOException {
            if (this.f4909b == ByteOrder.LITTLE_ENDIAN) {
                this.f4908a.write((i >>> 0) & 255);
                this.f4908a.write((i >>> 8) & 255);
                this.f4908a.write((i >>> 16) & 255);
                this.f4908a.write((i >>> 24) & 255);
            } else if (this.f4909b == ByteOrder.BIG_ENDIAN) {
                this.f4908a.write((i >>> 24) & 255);
                this.f4908a.write((i >>> 16) & 255);
                this.f4908a.write((i >>> 8) & 255);
                this.f4908a.write((i >>> 0) & 255);
            }
        }

        /* renamed from: c */
        public void m34151c(int i) throws IOException {
            m34153a((short) i);
        }

        /* renamed from: a */
        public void m34155a(long j) throws IOException {
            m34152b((int) j);
        }
    }

    /* renamed from: a */
    private void m34219a(int i, int i2) throws IOException {
        if (!this.f4888gZ[i].isEmpty() && !this.f4888gZ[i2].isEmpty()) {
            C0550c cVar = this.f4888gZ[i].get(f4550b);
            C0550c cVar2 = this.f4888gZ[i].get(f4497a);
            C0550c cVar3 = this.f4888gZ[i2].get(f4550b);
            C0550c cVar4 = this.f4888gZ[i2].get(f4497a);
            if (cVar != null && cVar2 != null && cVar3 != null && cVar4 != null) {
                int c = cVar.m34133c(this.f4890hb);
                int c2 = cVar2.m34133c(this.f4890hb);
                int c3 = cVar3.m34133c(this.f4890hb);
                int c4 = cVar4.m34133c(this.f4890hb);
                if (c < c3 && c2 < c4) {
                    HashMap<String, C0550c>[] hashMapArr = this.f4888gZ;
                    HashMap<String, C0550c> hashMap = hashMapArr[i];
                    hashMapArr[i] = hashMapArr[i2];
                    hashMapArr[i2] = hashMap;
                }
            }
        }
    }

    /* renamed from: a */
    private static void m34210a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: b */
    private static int m34191b(InputStream inputStream, OutputStream outputStream) throws IOException {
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

    /* renamed from: a */
    private static long[] m34207a(Object obj) {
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
}
