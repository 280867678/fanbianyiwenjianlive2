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
import androidx.core.view.InputDeviceCompat;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C2423C;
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
    @Deprecated

    /* renamed from: aT */
    public static final String f5922aT = "CameraOwnerName";

    /* renamed from: aU */
    public static final String f5923aU = "CameraOwnerName";

    /* renamed from: aZ */
    public static final String f5928aZ = "LensSerialNumber";
    @Deprecated

    /* renamed from: ab */
    public static final String f5930ab = "ISOSpeedRatings";

    /* renamed from: bZ */
    public static final int f5981bZ = 0;

    /* renamed from: cA */
    public static final short f6009cA = 1;

    /* renamed from: cB */
    public static final short f6010cB = 2;

    /* renamed from: cC */
    public static final short f6011cC = 3;

    /* renamed from: cD */
    public static final short f6012cD = 4;

    /* renamed from: cE */
    public static final short f6013cE = 5;

    /* renamed from: cF */
    public static final short f6014cF = 6;

    /* renamed from: cG */
    public static final short f6015cG = 7;

    /* renamed from: cH */
    public static final short f6016cH = 0;

    /* renamed from: cI */
    public static final short f6017cI = 1;

    /* renamed from: cJ */
    public static final short f6018cJ = 2;

    /* renamed from: cK */
    public static final short f6019cK = 3;

    /* renamed from: cL */
    public static final short f6020cL = 4;

    /* renamed from: cM */
    public static final short f6021cM = 5;

    /* renamed from: cN */
    public static final short f6022cN = 6;

    /* renamed from: cO */
    public static final short f6023cO = 255;

    /* renamed from: cP */
    public static final short f6024cP = 0;

    /* renamed from: cQ */
    public static final short f6025cQ = 1;

    /* renamed from: cR */
    public static final short f6026cR = 2;

    /* renamed from: cS */
    public static final short f6027cS = 3;

    /* renamed from: cT */
    public static final short f6028cT = 4;

    /* renamed from: cU */
    public static final short f6029cU = 9;

    /* renamed from: cV */
    public static final short f6030cV = 10;

    /* renamed from: cW */
    public static final short f6031cW = 11;

    /* renamed from: cX */
    public static final short f6032cX = 12;

    /* renamed from: cY */
    public static final short f6033cY = 13;

    /* renamed from: cZ */
    public static final short f6034cZ = 14;

    /* renamed from: ca */
    public static final int f6035ca = 1;

    /* renamed from: cb */
    public static final int f6036cb = 2;

    /* renamed from: cc */
    public static final int f6037cc = 3;

    /* renamed from: cd */
    public static final int f6038cd = 4;

    /* renamed from: ce */
    public static final int f6039ce = 5;

    /* renamed from: cf */
    public static final int f6040cf = 6;

    /* renamed from: cg */
    public static final int f6041cg = 7;

    /* renamed from: ch */
    public static final int f6042ch = 8;

    /* renamed from: ci */
    public static final short f6043ci = 1;

    /* renamed from: cj */
    public static final short f6044cj = 2;

    /* renamed from: ck */
    public static final short f6045ck = 1;

    /* renamed from: cl */
    public static final short f6046cl = 2;

    /* renamed from: cm */
    public static final short f6047cm = 2;

    /* renamed from: cn */
    public static final short f6048cn = 3;

    /* renamed from: co */
    public static final int f6049co = 1;

    /* renamed from: cp */
    public static final int f6050cp = 65535;

    /* renamed from: cq */
    public static final short f6051cq = 0;

    /* renamed from: cr */
    public static final short f6052cr = 1;

    /* renamed from: cs */
    public static final short f6053cs = 2;

    /* renamed from: ct */
    public static final short f6054ct = 3;

    /* renamed from: cu */
    public static final short f6055cu = 4;

    /* renamed from: cv */
    public static final short f6056cv = 5;

    /* renamed from: cw */
    public static final short f6057cw = 6;

    /* renamed from: cx */
    public static final short f6058cx = 7;

    /* renamed from: cy */
    public static final short f6059cy = 8;

    /* renamed from: cz */
    public static final short f6060cz = 0;

    /* renamed from: dA */
    public static final short f6062dA = 0;

    /* renamed from: dB */
    public static final short f6063dB = 1;

    /* renamed from: dC */
    public static final short f6064dC = 2;

    /* renamed from: dD */
    public static final short f6065dD = 3;

    /* renamed from: dE */
    public static final short f6066dE = 1;

    /* renamed from: dF */
    public static final short f6067dF = 0;

    /* renamed from: dG */
    public static final short f6068dG = 1;

    /* renamed from: dH */
    public static final short f6069dH = 0;

    /* renamed from: dI */
    public static final short f6070dI = 1;

    /* renamed from: dJ */
    public static final short f6071dJ = 2;
    @Deprecated

    /* renamed from: dK */
    public static final int f6072dK = 0;
    @Deprecated

    /* renamed from: dL */
    public static final int f6073dL = 1;

    /* renamed from: dM */
    public static final short f6074dM = 0;

    /* renamed from: dN */
    public static final short f6075dN = 1;

    /* renamed from: dO */
    public static final short f6076dO = 0;

    /* renamed from: dP */
    public static final short f6077dP = 1;

    /* renamed from: dQ */
    public static final short f6078dQ = 2;

    /* renamed from: dR */
    public static final short f6079dR = 3;

    /* renamed from: dS */
    public static final short f6080dS = 0;

    /* renamed from: dT */
    public static final short f6081dT = 1;

    /* renamed from: dU */
    public static final short f6082dU = 2;

    /* renamed from: dV */
    public static final short f6083dV = 3;

    /* renamed from: dW */
    public static final short f6084dW = 4;

    /* renamed from: dX */
    public static final short f6085dX = 0;

    /* renamed from: dY */
    public static final short f6086dY = 1;

    /* renamed from: dZ */
    public static final short f6087dZ = 2;

    /* renamed from: da */
    public static final short f6088da = 15;

    /* renamed from: db */
    public static final short f6089db = 16;

    /* renamed from: dc */
    public static final short f6090dc = 17;

    /* renamed from: dd */
    public static final short f6091dd = 18;

    /* renamed from: de */
    public static final short f6092de = 19;

    /* renamed from: df */
    public static final short f6093df = 20;

    /* renamed from: dg */
    public static final short f6094dg = 21;

    /* renamed from: dh */
    public static final short f6095dh = 22;

    /* renamed from: di */
    public static final short f6096di = 23;

    /* renamed from: dj */
    public static final short f6097dj = 24;

    /* renamed from: dk */
    public static final short f6098dk = 255;

    /* renamed from: dl */
    public static final short f6099dl = 1;

    /* renamed from: dm */
    public static final short f6100dm = 4;

    /* renamed from: dn */
    public static final short f6101dn = 6;

    /* renamed from: do */
    public static final short f6102do = 8;

    /* renamed from: dp */
    public static final short f6103dp = 16;

    /* renamed from: dq */
    public static final short f6104dq = 24;

    /* renamed from: dr */
    public static final short f6105dr = 32;

    /* renamed from: ds */
    public static final short f6106ds = 64;

    /* renamed from: dt */
    public static final short f6107dt = 1;

    /* renamed from: du */
    public static final short f6108du = 2;

    /* renamed from: dv */
    public static final short f6109dv = 3;

    /* renamed from: dw */
    public static final short f6110dw = 4;

    /* renamed from: dx */
    public static final short f6111dx = 5;

    /* renamed from: dy */
    public static final short f6112dy = 7;

    /* renamed from: dz */
    public static final short f6113dz = 8;

    /* renamed from: eA */
    public static final String f6115eA = "M";

    /* renamed from: eB */
    public static final String f6116eB = "N";

    /* renamed from: eC */
    public static final short f6117eC = 0;

    /* renamed from: eD */
    public static final short f6118eD = 1;

    /* renamed from: eE */
    public static final int f6119eE = 1;

    /* renamed from: eF */
    public static final int f6120eF = 2;

    /* renamed from: eG */
    public static final int f6121eG = 6;

    /* renamed from: eH */
    public static final int f6122eH = 7;

    /* renamed from: eI */
    public static final int f6123eI = 8;

    /* renamed from: eJ */
    public static final int f6124eJ = 32773;

    /* renamed from: eK */
    public static final int f6125eK = 34892;

    /* renamed from: eO */
    public static final int f6129eO = 0;

    /* renamed from: eP */
    public static final int f6130eP = 1;

    /* renamed from: eQ */
    public static final int f6131eQ = 2;

    /* renamed from: eR */
    public static final int f6132eR = 6;

    /* renamed from: eS */
    public static final int f6133eS = 0;

    /* renamed from: eT */
    public static final int f6134eT = 1;

    /* renamed from: eU */
    public static final int f6135eU = 0;

    /* renamed from: eV */
    public static final int f6136eV = 1;

    /* renamed from: eX */
    static final short f6138eX = 18761;

    /* renamed from: eY */
    static final short f6139eY = 19789;

    /* renamed from: ea */
    public static final short f6141ea = 0;

    /* renamed from: eb */
    public static final short f6142eb = 0;

    /* renamed from: ec */
    public static final short f6143ec = 0;

    /* renamed from: ed */
    public static final short f6144ed = 0;

    /* renamed from: ee */
    public static final short f6145ee = 1;

    /* renamed from: ef */
    public static final short f6146ef = 2;

    /* renamed from: eg */
    public static final short f6147eg = 0;

    /* renamed from: eh */
    public static final short f6148eh = 1;

    /* renamed from: ei */
    public static final short f6149ei = 2;

    /* renamed from: ej */
    public static final short f6150ej = 3;

    /* renamed from: ek */
    public static final String f6151ek = "N";

    /* renamed from: el */
    public static final String f6152el = "S";

    /* renamed from: em */
    public static final String f6153em = "E";

    /* renamed from: en */
    public static final String f6154en = "W";

    /* renamed from: eo */
    public static final short f6155eo = 0;

    /* renamed from: ep */
    public static final short f6156ep = 1;

    /* renamed from: eq */
    public static final String f6157eq = "A";

    /* renamed from: er */
    public static final String f6158er = "V";

    /* renamed from: es */
    public static final String f6159es = "2";

    /* renamed from: et */
    public static final String f6160et = "3";

    /* renamed from: eu */
    public static final String f6161eu = "K";

    /* renamed from: ev */
    public static final String f6162ev = "M";

    /* renamed from: ew */
    public static final String f6163ew = "N";

    /* renamed from: ex */
    public static final String f6164ex = "T";

    /* renamed from: ey */
    public static final String f6165ey = "M";

    /* renamed from: ez */
    public static final String f6166ez = "K";

    /* renamed from: fD */
    private static final short f6171fD = 20306;

    /* renamed from: fE */
    private static final short f6172fE = 21330;

    /* renamed from: fH */
    private static final int f6175fH = 8;

    /* renamed from: fI */
    private static final int f6176fI = 12;

    /* renamed from: fJ */
    private static final short f6177fJ = 85;

    /* renamed from: fK */
    private static final String f6178fK = "PENTAX";

    /* renamed from: fL */
    private static final int f6179fL = 6;

    /* renamed from: fQ */
    private static final int f6184fQ = 4;

    /* renamed from: fR */
    private static final int f6185fR = 4;

    /* renamed from: fU */
    private static final int f6188fU = 4;

    /* renamed from: fX */
    private static final byte f6191fX = 47;

    /* renamed from: fd */
    static final int f6197fd = 0;

    /* renamed from: fe */
    static final int f6198fe = 4;

    /* renamed from: ff */
    static final int f6199ff = 5;

    /* renamed from: fg */
    static final C0686d[][] f6200fg;

    /* renamed from: fj */
    static final byte f6203fj = -1;

    /* renamed from: fk */
    static final byte f6204fk = -31;

    /* renamed from: fl */
    static final byte f6205fl = -39;

    /* renamed from: fu */
    private static final int f6214fu = 512;

    /* renamed from: fx */
    private static final int f6217fx = 5000;

    /* renamed from: fy */
    private static final String f6218fy = "FUJIFILMCCD-RAW";

    /* renamed from: fz */
    private static final int f6219fz = 84;

    /* renamed from: gG */
    private static final int f6227gG = 1;

    /* renamed from: gH */
    private static final int f6228gH = 2;

    /* renamed from: gI */
    private static final int f6229gI = 3;

    /* renamed from: gJ */
    private static final int f6230gJ = 6;

    /* renamed from: gK */
    private static final int f6231gK = 7;

    /* renamed from: gL */
    private static final int f6232gL = 8;

    /* renamed from: gM */
    private static final int f6233gM = 9;

    /* renamed from: gQ */
    private static final HashMap<Integer, C0686d>[] f6237gQ;

    /* renamed from: gR */
    private static final HashMap<String, C0686d>[] f6238gR;

    /* renamed from: gW */
    private static final byte f6243gW = -64;

    /* renamed from: gX */
    private static final byte f6244gX = -63;

    /* renamed from: gY */
    private static final byte f6245gY = -62;

    /* renamed from: gZ */
    private static final byte f6246gZ = -61;

    /* renamed from: gd */
    private static final int f6250gd = 10;

    /* renamed from: ge */
    private static final int f6251ge = 4;

    /* renamed from: gf */
    private static final int f6252gf = 4;

    /* renamed from: gi */
    private static final int f6255gi = 8;

    /* renamed from: gj */
    private static final int f6256gj = 1;

    /* renamed from: gk */
    private static final int f6257gk = 2;

    /* renamed from: gl */
    private static final int f6258gl = 3;

    /* renamed from: gm */
    private static final int f6259gm = 4;

    /* renamed from: gn */
    private static final int f6260gn = 5;

    /* renamed from: go */
    private static final int f6261go = 6;

    /* renamed from: gp */
    private static final int f6262gp = 7;

    /* renamed from: gq */
    private static final int f6263gq = 8;

    /* renamed from: gr */
    private static final int f6264gr = 9;

    /* renamed from: gs */
    private static final int f6265gs = 10;

    /* renamed from: gt */
    private static final int f6266gt = 11;

    /* renamed from: gu */
    private static final int f6267gu = 12;

    /* renamed from: gv */
    private static final int f6268gv = 13;

    /* renamed from: hV */
    private static final Pattern f6274hV;

    /* renamed from: hW */
    private static final Pattern f6275hW;

    /* renamed from: hX */
    private static final Pattern f6276hX;

    /* renamed from: hY */
    private static final Pattern f6277hY;

    /* renamed from: hZ */
    private static final int f6278hZ = 19;

    /* renamed from: ha */
    private static final byte f6279ha = -59;

    /* renamed from: hb */
    private static final byte f6280hb = -58;

    /* renamed from: hc */
    private static final byte f6281hc = -57;

    /* renamed from: hd */
    private static final byte f6282hd = -55;

    /* renamed from: he */
    private static final byte f6283he = -54;

    /* renamed from: hf */
    private static final byte f6284hf = -53;

    /* renamed from: hg */
    private static final byte f6285hg = -51;

    /* renamed from: hh */
    private static final byte f6286hh = -50;

    /* renamed from: hi */
    private static final byte f6287hi = -49;

    /* renamed from: hj */
    private static final byte f6288hj = -38;

    /* renamed from: hk */
    private static final byte f6289hk = -2;

    /* renamed from: hl */
    private static final int f6290hl = 0;

    /* renamed from: hm */
    private static final int f6291hm = 1;

    /* renamed from: hn */
    private static final int f6292hn = 2;

    /* renamed from: ho */
    private static final int f6293ho = 3;

    /* renamed from: hp */
    private static final int f6294hp = 4;

    /* renamed from: hq */
    private static final int f6295hq = 5;

    /* renamed from: hr */
    private static final int f6296hr = 6;

    /* renamed from: hs */
    private static final int f6297hs = 7;

    /* renamed from: ht */
    private static final int f6298ht = 8;

    /* renamed from: hu */
    private static final int f6299hu = 9;

    /* renamed from: hv */
    private static final int f6300hv = 10;

    /* renamed from: hw */
    private static final int f6301hw = 11;

    /* renamed from: hx */
    private static final int f6302hx = 12;

    /* renamed from: hy */
    private static final int f6303hy = 13;

    /* renamed from: hz */
    private static final int f6304hz = 14;

    /* renamed from: hA */
    private String f6323hA;

    /* renamed from: hB */
    private FileDescriptor f6324hB;

    /* renamed from: hC */
    private AssetManager.AssetInputStream f6325hC;

    /* renamed from: hD */
    private int f6326hD;

    /* renamed from: hE */
    private boolean f6327hE;

    /* renamed from: hF */
    private final HashMap<String, C0685c>[] f6328hF;

    /* renamed from: hG */
    private Set<Integer> f6329hG;

    /* renamed from: hH */
    private ByteOrder f6330hH;

    /* renamed from: hI */
    private boolean f6331hI;

    /* renamed from: hJ */
    private boolean f6332hJ;

    /* renamed from: hK */
    private boolean f6333hK;

    /* renamed from: hL */
    private int f6334hL;

    /* renamed from: hM */
    private int f6335hM;

    /* renamed from: hN */
    private byte[] f6336hN;

    /* renamed from: hO */
    private int f6337hO;

    /* renamed from: hP */
    private int f6338hP;

    /* renamed from: hQ */
    private int f6339hQ;

    /* renamed from: hR */
    private int f6340hR;

    /* renamed from: hS */
    private int f6341hS;

    /* renamed from: hT */
    private boolean f6342hT;

    /* renamed from: hU */
    private boolean f6343hU;

    /* renamed from: fm */
    private static final String f6206fm = "ExifInterface";

    /* renamed from: fn */
    private static final boolean f6207fn = Log.isLoggable(f6206fm, 3);

    /* renamed from: fv */
    private static final List<Integer> f6215fv = Arrays.asList(1, 6, 3, 8);

    /* renamed from: fw */
    private static final List<Integer> f6216fw = Arrays.asList(2, 7, 4, 5);

    /* renamed from: eL */
    public static final int[] f6126eL = {8, 8, 8};

    /* renamed from: eM */
    public static final int[] f6127eM = {4};

    /* renamed from: eN */
    public static final int[] f6128eN = {8};

    /* renamed from: gV */
    private static final byte f6242gV = -40;

    /* renamed from: eW */
    static final byte[] f6137eW = {-1, f6242gV, -1};

    /* renamed from: fA */
    private static final byte[] f6168fA = {102, 116, 121, 112};

    /* renamed from: fB */
    private static final byte[] f6169fB = {109, 105, 102, 49};

    /* renamed from: fC */
    private static final byte[] f6170fC = {104, 101, 105, 99};

    /* renamed from: fF */
    private static final byte[] f6173fF = {79, 76, 89, 77, 80, 0};

    /* renamed from: fG */
    private static final byte[] f6174fG = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: fM */
    private static final byte[] f6180fM = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* renamed from: fN */
    private static final byte[] f6181fN = {101, 88, 73, 102};

    /* renamed from: fO */
    private static final byte[] f6182fO = {73, 72, 68, 82};

    /* renamed from: fP */
    private static final byte[] f6183fP = {73, 69, 78, 68};

    /* renamed from: fS */
    private static final byte[] f6186fS = {82, 73, 70, 70};

    /* renamed from: fT */
    private static final byte[] f6187fT = {87, 69, 66, 80};

    /* renamed from: fV */
    private static final byte[] f6189fV = {69, 88, 73, 70};

    /* renamed from: eZ */
    static final byte f6140eZ = 42;

    /* renamed from: fW */
    private static final byte[] f6190fW = {-99, 1, f6140eZ};

    /* renamed from: fY */
    private static final byte[] f6192fY = "VP8X".getBytes(Charset.defaultCharset());

    /* renamed from: fZ */
    private static final byte[] f6193fZ = "VP8L".getBytes(Charset.defaultCharset());

    /* renamed from: ga */
    private static final byte[] f6247ga = "VP8 ".getBytes(Charset.defaultCharset());

    /* renamed from: gb */
    private static final byte[] f6248gb = "ANIM".getBytes(Charset.defaultCharset());

    /* renamed from: gc */
    private static final byte[] f6249gc = "ANMF".getBytes(Charset.defaultCharset());

    /* renamed from: fa */
    static final String[] f6194fa = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: fb */
    static final int[] f6195fb = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: fc */
    static final byte[] f6196fc = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: bX */
    public static final String f5979bX = "NewSubfileType";

    /* renamed from: bY */
    public static final String f5980bY = "SubfileType";

    /* renamed from: a */
    public static final String f5902a = "ImageWidth";

    /* renamed from: b */
    public static final String f5955b = "ImageLength";

    /* renamed from: c */
    public static final String f6008c = "BitsPerSample";

    /* renamed from: d */
    public static final String f6061d = "Compression";

    /* renamed from: e */
    public static final String f6114e = "PhotometricInterpretation";

    /* renamed from: y */
    public static final String f6321y = "ImageDescription";

    /* renamed from: z */
    public static final String f6322z = "Make";

    /* renamed from: A */
    public static final String f5876A = "Model";

    /* renamed from: n */
    public static final String f6310n = "StripOffsets";

    /* renamed from: f */
    public static final String f6167f = "Orientation";

    /* renamed from: g */
    public static final String f6220g = "SamplesPerPixel";

    /* renamed from: o */
    public static final String f6311o = "RowsPerStrip";

    /* renamed from: p */
    public static final String f6312p = "StripByteCounts";

    /* renamed from: k */
    public static final String f6307k = "XResolution";

    /* renamed from: l */
    public static final String f6308l = "YResolution";

    /* renamed from: h */
    public static final String f6273h = "PlanarConfiguration";

    /* renamed from: m */
    public static final String f6309m = "ResolutionUnit";

    /* renamed from: s */
    public static final String f6315s = "TransferFunction";

    /* renamed from: B */
    public static final String f5877B = "Software";

    /* renamed from: x */
    public static final String f6320x = "DateTime";

    /* renamed from: C */
    public static final String f5878C = "Artist";

    /* renamed from: t */
    public static final String f6316t = "WhitePoint";

    /* renamed from: u */
    public static final String f6317u = "PrimaryChromaticities";

    /* renamed from: fr */
    private static final String f6211fr = "SubIFDPointer";

    /* renamed from: q */
    public static final String f6313q = "JPEGInterchangeFormat";

    /* renamed from: r */
    public static final String f6314r = "JPEGInterchangeFormatLength";

    /* renamed from: v */
    public static final String f6318v = "YCbCrCoefficients";

    /* renamed from: i */
    public static final String f6305i = "YCbCrSubSampling";

    /* renamed from: j */
    public static final String f6306j = "YCbCrPositioning";

    /* renamed from: w */
    public static final String f6319w = "ReferenceBlackWhite";

    /* renamed from: D */
    public static final String f5879D = "Copyright";

    /* renamed from: fo */
    private static final String f6208fo = "ExifIFDPointer";

    /* renamed from: fp */
    private static final String f6209fp = "GPSInfoIFDPointer";

    /* renamed from: bT */
    public static final String f5975bT = "SensorTopBorder";

    /* renamed from: bR */
    public static final String f5973bR = "SensorLeftBorder";

    /* renamed from: bQ */
    public static final String f5972bQ = "SensorBottomBorder";

    /* renamed from: bS */
    public static final String f5974bS = "SensorRightBorder";

    /* renamed from: bU */
    public static final String f5976bU = "ISO";

    /* renamed from: bV */
    public static final String f5977bV = "JpgFromRaw";

    /* renamed from: bW */
    public static final String f5978bW = "Xmp";

    /* renamed from: gw */
    private static final C0686d[] f6269gw = {new C0686d(f5979bX, 254, 4), new C0686d(f5980bY, 255, 4), new C0686d(f5902a, 256, 3, 4), new C0686d(f5955b, 257, 3, 4), new C0686d(f6008c, 258, 3), new C0686d(f6061d, 259, 3), new C0686d(f6114e, 262, 3), new C0686d(f6321y, 270, 2), new C0686d(f6322z, 271, 2), new C0686d(f5876A, 272, 2), new C0686d(f6310n, 273, 3, 4), new C0686d(f6167f, 274, 3), new C0686d(f6220g, 277, 3), new C0686d(f6311o, 278, 3, 4), new C0686d(f6312p, 279, 3, 4), new C0686d(f6307k, 282, 5), new C0686d(f6308l, 283, 5), new C0686d(f6273h, 284, 3), new C0686d(f6309m, 296, 3), new C0686d(f6315s, 301, 3), new C0686d(f5877B, 305, 2), new C0686d(f6320x, 306, 2), new C0686d(f5878C, 315, 2), new C0686d(f6316t, 318, 5), new C0686d(f6317u, 319, 5), new C0686d(f6211fr, 330, 4), new C0686d(f6313q, InputDeviceCompat.f5509j, 4), new C0686d(f6314r, 514, 4), new C0686d(f6318v, 529, 5), new C0686d(f6305i, 530, 3), new C0686d(f6306j, 531, 3), new C0686d(f6319w, 532, 5), new C0686d(f5879D, 33432, 2), new C0686d(f6208fo, 34665, 4), new C0686d(f6209fp, 34853, 4), new C0686d(f5975bT, 4, 4), new C0686d(f5973bR, 5, 4), new C0686d(f5972bQ, 6, 4), new C0686d(f5974bS, 7, 4), new C0686d(f5976bU, 23, 3), new C0686d(f5977bV, 46, 7), new C0686d(f5978bW, 700, 1)};

    /* renamed from: X */
    public static final String f5899X = "ExposureTime";

    /* renamed from: Y */
    public static final String f5900Y = "FNumber";

    /* renamed from: Z */
    public static final String f5901Z = "ExposureProgram";

    /* renamed from: aa */
    public static final String f5929aa = "SpectralSensitivity";

    /* renamed from: ac */
    public static final String f5931ac = "PhotographicSensitivity";

    /* renamed from: ad */
    public static final String f5932ad = "OECF";

    /* renamed from: ae */
    public static final String f5933ae = "SensitivityType";

    /* renamed from: af */
    public static final String f5934af = "StandardOutputSensitivity";

    /* renamed from: ag */
    public static final String f5935ag = "RecommendedExposureIndex";

    /* renamed from: ah */
    public static final String f5936ah = "ISOSpeed";

    /* renamed from: ai */
    public static final String f5937ai = "ISOSpeedLatitudeyyy";

    /* renamed from: aj */
    public static final String f5938aj = "ISOSpeedLatitudezzz";

    /* renamed from: E */
    public static final String f5880E = "ExifVersion";

    /* renamed from: P */
    public static final String f5891P = "DateTimeOriginal";

    /* renamed from: Q */
    public static final String f5892Q = "DateTimeDigitized";

    /* renamed from: R */
    public static final String f5893R = "OffsetTime";

    /* renamed from: S */
    public static final String f5894S = "OffsetTimeOriginal";

    /* renamed from: T */
    public static final String f5895T = "OffsetTimeDigitized";

    /* renamed from: K */
    public static final String f5886K = "ComponentsConfiguration";

    /* renamed from: L */
    public static final String f5887L = "CompressedBitsPerPixel";

    /* renamed from: ak */
    public static final String f5939ak = "ShutterSpeedValue";

    /* renamed from: al */
    public static final String f5940al = "ApertureValue";

    /* renamed from: am */
    public static final String f5941am = "BrightnessValue";

    /* renamed from: an */
    public static final String f5942an = "ExposureBiasValue";

    /* renamed from: ao */
    public static final String f5943ao = "MaxApertureValue";

    /* renamed from: ap */
    public static final String f5944ap = "SubjectDistance";

    /* renamed from: aq */
    public static final String f5945aq = "MeteringMode";

    /* renamed from: ar */
    public static final String f5946ar = "LightSource";

    /* renamed from: as */
    public static final String f5947as = "Flash";

    /* renamed from: au */
    public static final String f5949au = "FocalLength";

    /* renamed from: at */
    public static final String f5948at = "SubjectArea";

    /* renamed from: M */
    public static final String f5888M = "MakerNote";

    /* renamed from: N */
    public static final String f5889N = "UserComment";

    /* renamed from: U */
    public static final String f5896U = "SubSecTime";

    /* renamed from: V */
    public static final String f5897V = "SubSecTimeOriginal";

    /* renamed from: W */
    public static final String f5898W = "SubSecTimeDigitized";

    /* renamed from: F */
    public static final String f5881F = "FlashpixVersion";

    /* renamed from: G */
    public static final String f5882G = "ColorSpace";

    /* renamed from: I */
    public static final String f5884I = "PixelXDimension";

    /* renamed from: J */
    public static final String f5885J = "PixelYDimension";

    /* renamed from: O */
    public static final String f5890O = "RelatedSoundFile";

    /* renamed from: fq */
    private static final String f6210fq = "InteroperabilityIFDPointer";

    /* renamed from: av */
    public static final String f5950av = "FlashEnergy";

    /* renamed from: aw */
    public static final String f5951aw = "SpatialFrequencyResponse";

    /* renamed from: ax */
    public static final String f5952ax = "FocalPlaneXResolution";

    /* renamed from: ay */
    public static final String f5953ay = "FocalPlaneYResolution";

    /* renamed from: az */
    public static final String f5954az = "FocalPlaneResolutionUnit";

    /* renamed from: aA */
    public static final String f5903aA = "SubjectLocation";

    /* renamed from: aB */
    public static final String f5904aB = "ExposureIndex";

    /* renamed from: aC */
    public static final String f5905aC = "SensingMethod";

    /* renamed from: aD */
    public static final String f5906aD = "FileSource";

    /* renamed from: aE */
    public static final String f5907aE = "SceneType";

    /* renamed from: aF */
    public static final String f5908aF = "CFAPattern";

    /* renamed from: aG */
    public static final String f5909aG = "CustomRendered";

    /* renamed from: aH */
    public static final String f5910aH = "ExposureMode";

    /* renamed from: aI */
    public static final String f5911aI = "WhiteBalance";

    /* renamed from: aJ */
    public static final String f5912aJ = "DigitalZoomRatio";

    /* renamed from: aK */
    public static final String f5913aK = "FocalLengthIn35mmFilm";

    /* renamed from: aL */
    public static final String f5914aL = "SceneCaptureType";

    /* renamed from: aM */
    public static final String f5915aM = "GainControl";

    /* renamed from: aN */
    public static final String f5916aN = "Contrast";

    /* renamed from: aO */
    public static final String f5917aO = "Saturation";

    /* renamed from: aP */
    public static final String f5918aP = "Sharpness";

    /* renamed from: aQ */
    public static final String f5919aQ = "DeviceSettingDescription";

    /* renamed from: aR */
    public static final String f5920aR = "SubjectDistanceRange";

    /* renamed from: aS */
    public static final String f5921aS = "ImageUniqueID";

    /* renamed from: aV */
    public static final String f5924aV = "BodySerialNumber";

    /* renamed from: aW */
    public static final String f5925aW = "LensSpecification";

    /* renamed from: aX */
    public static final String f5926aX = "LensMake";

    /* renamed from: aY */
    public static final String f5927aY = "LensModel";

    /* renamed from: H */
    public static final String f5883H = "Gamma";

    /* renamed from: bK */
    public static final String f5966bK = "DNGVersion";

    /* renamed from: bL */
    public static final String f5967bL = "DefaultCropSize";

    /* renamed from: gx */
    private static final C0686d[] f6270gx = {new C0686d(f5899X, 33434, 5), new C0686d(f5900Y, 33437, 5), new C0686d(f5901Z, 34850, 3), new C0686d(f5929aa, 34852, 2), new C0686d(f5931ac, 34855, 3), new C0686d(f5932ad, 34856, 7), new C0686d(f5933ae, 34864, 3), new C0686d(f5934af, 34865, 4), new C0686d(f5935ag, 34866, 4), new C0686d(f5936ah, 34867, 4), new C0686d(f5937ai, 34868, 4), new C0686d(f5938aj, 34869, 4), new C0686d(f5880E, 36864, 2), new C0686d(f5891P, 36867, 2), new C0686d(f5892Q, 36868, 2), new C0686d(f5893R, 36880, 2), new C0686d(f5894S, 36881, 2), new C0686d(f5895T, 36882, 2), new C0686d(f5886K, 37121, 7), new C0686d(f5887L, 37122, 5), new C0686d(f5939ak, 37377, 10), new C0686d(f5940al, 37378, 5), new C0686d(f5941am, 37379, 10), new C0686d(f5942an, 37380, 10), new C0686d(f5943ao, 37381, 5), new C0686d(f5944ap, 37382, 5), new C0686d(f5945aq, 37383, 3), new C0686d(f5946ar, 37384, 3), new C0686d(f5947as, 37385, 3), new C0686d(f5949au, 37386, 5), new C0686d(f5948at, 37396, 3), new C0686d(f5888M, 37500, 7), new C0686d(f5889N, 37510, 7), new C0686d(f5896U, 37520, 2), new C0686d(f5897V, 37521, 2), new C0686d(f5898W, 37522, 2), new C0686d(f5881F, 40960, 7), new C0686d(f5882G, 40961, 3), new C0686d(f5884I, 40962, 3, 4), new C0686d(f5885J, 40963, 3, 4), new C0686d(f5890O, 40964, 2), new C0686d(f6210fq, 40965, 4), new C0686d(f5950av, 41483, 5), new C0686d(f5951aw, 41484, 7), new C0686d(f5952ax, 41486, 5), new C0686d(f5953ay, 41487, 5), new C0686d(f5954az, 41488, 3), new C0686d(f5903aA, 41492, 3), new C0686d(f5904aB, 41493, 5), new C0686d(f5905aC, 41495, 3), new C0686d(f5906aD, 41728, 7), new C0686d(f5907aE, 41729, 7), new C0686d(f5908aF, 41730, 7), new C0686d(f5909aG, 41985, 3), new C0686d(f5910aH, 41986, 3), new C0686d(f5911aI, 41987, 3), new C0686d(f5912aJ, 41988, 5), new C0686d(f5913aK, 41989, 3), new C0686d(f5914aL, 41990, 3), new C0686d(f5915aM, 41991, 3), new C0686d(f5916aN, 41992, 3), new C0686d(f5917aO, 41993, 3), new C0686d(f5918aP, 41994, 3), new C0686d(f5919aQ, 41995, 7), new C0686d(f5920aR, 41996, 3), new C0686d(f5921aS, 42016, 2), new C0686d("CameraOwnerName", 42032, 2), new C0686d(f5924aV, 42033, 2), new C0686d(f5925aW, 42034, 5), new C0686d(f5926aX, 42035, 2), new C0686d(f5927aY, 42036, 2), new C0686d(f5883H, 42240, 5), new C0686d(f5966bK, 50706, 1), new C0686d(f5967bL, 50720, 3, 4)};

    /* renamed from: ba */
    public static final String f5982ba = "GPSVersionID";

    /* renamed from: bb */
    public static final String f5983bb = "GPSLatitudeRef";

    /* renamed from: bc */
    public static final String f5984bc = "GPSLatitude";

    /* renamed from: bd */
    public static final String f5985bd = "GPSLongitudeRef";

    /* renamed from: be */
    public static final String f5986be = "GPSLongitude";

    /* renamed from: bf */
    public static final String f5987bf = "GPSAltitudeRef";

    /* renamed from: bg */
    public static final String f5988bg = "GPSAltitude";

    /* renamed from: bh */
    public static final String f5989bh = "GPSTimeStamp";

    /* renamed from: bi */
    public static final String f5990bi = "GPSSatellites";

    /* renamed from: bj */
    public static final String f5991bj = "GPSStatus";

    /* renamed from: bk */
    public static final String f5992bk = "GPSMeasureMode";

    /* renamed from: bl */
    public static final String f5993bl = "GPSDOP";

    /* renamed from: bm */
    public static final String f5994bm = "GPSSpeedRef";

    /* renamed from: bn */
    public static final String f5995bn = "GPSSpeed";

    /* renamed from: bo */
    public static final String f5996bo = "GPSTrackRef";

    /* renamed from: bp */
    public static final String f5997bp = "GPSTrack";

    /* renamed from: bq */
    public static final String f5998bq = "GPSImgDirectionRef";

    /* renamed from: br */
    public static final String f5999br = "GPSImgDirection";

    /* renamed from: bs */
    public static final String f6000bs = "GPSMapDatum";

    /* renamed from: bt */
    public static final String f6001bt = "GPSDestLatitudeRef";

    /* renamed from: bu */
    public static final String f6002bu = "GPSDestLatitude";

    /* renamed from: bv */
    public static final String f6003bv = "GPSDestLongitudeRef";

    /* renamed from: bw */
    public static final String f6004bw = "GPSDestLongitude";

    /* renamed from: bx */
    public static final String f6005bx = "GPSDestBearingRef";

    /* renamed from: by */
    public static final String f6006by = "GPSDestBearing";

    /* renamed from: bz */
    public static final String f6007bz = "GPSDestDistanceRef";

    /* renamed from: bA */
    public static final String f5956bA = "GPSDestDistance";

    /* renamed from: bB */
    public static final String f5957bB = "GPSProcessingMethod";

    /* renamed from: bC */
    public static final String f5958bC = "GPSAreaInformation";

    /* renamed from: bD */
    public static final String f5959bD = "GPSDateStamp";

    /* renamed from: bE */
    public static final String f5960bE = "GPSDifferential";

    /* renamed from: bF */
    public static final String f5961bF = "GPSHPositioningError";

    /* renamed from: gy */
    private static final C0686d[] f6271gy = {new C0686d(f5982ba, 0, 1), new C0686d(f5983bb, 1, 2), new C0686d(f5984bc, 2, 5, 10), new C0686d(f5985bd, 3, 2), new C0686d(f5986be, 4, 5, 10), new C0686d(f5987bf, 5, 1), new C0686d(f5988bg, 6, 5), new C0686d(f5989bh, 7, 5), new C0686d(f5990bi, 8, 2), new C0686d(f5991bj, 9, 2), new C0686d(f5992bk, 10, 2), new C0686d(f5993bl, 11, 5), new C0686d(f5994bm, 12, 2), new C0686d(f5995bn, 13, 5), new C0686d(f5996bo, 14, 2), new C0686d(f5997bp, 15, 5), new C0686d(f5998bq, 16, 2), new C0686d(f5999br, 17, 5), new C0686d(f6000bs, 18, 2), new C0686d(f6001bt, 19, 2), new C0686d(f6002bu, 20, 5), new C0686d(f6003bv, 21, 2), new C0686d(f6004bw, 22, 5), new C0686d(f6005bx, 23, 2), new C0686d(f6006by, 24, 5), new C0686d(f6007bz, 25, 2), new C0686d(f5956bA, 26, 5), new C0686d(f5957bB, 27, 7), new C0686d(f5958bC, 28, 7), new C0686d(f5959bD, 29, 2), new C0686d(f5960bE, 30, 3), new C0686d(f5961bF, 31, 5)};

    /* renamed from: bG */
    public static final String f5962bG = "InteroperabilityIndex";

    /* renamed from: gz */
    private static final C0686d[] f6272gz = {new C0686d(f5962bG, 1, 2)};

    /* renamed from: bI */
    public static final String f5964bI = "ThumbnailImageWidth";

    /* renamed from: bH */
    public static final String f5963bH = "ThumbnailImageLength";
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: bJ */
    public static final String f5965bJ = "ThumbnailOrientation";

    /* renamed from: gA */
    private static final C0686d[] f6221gA = {new C0686d(f5979bX, 254, 4), new C0686d(f5980bY, 255, 4), new C0686d(f5964bI, 256, 3, 4), new C0686d(f5963bH, 257, 3, 4), new C0686d(f6008c, 258, 3), new C0686d(f6061d, 259, 3), new C0686d(f6114e, 262, 3), new C0686d(f6321y, 270, 2), new C0686d(f6322z, 271, 2), new C0686d(f5876A, 272, 2), new C0686d(f6310n, 273, 3, 4), new C0686d(f5965bJ, 274, 3), new C0686d(f6220g, 277, 3), new C0686d(f6311o, 278, 3, 4), new C0686d(f6312p, 279, 3, 4), new C0686d(f6307k, 282, 5), new C0686d(f6308l, 283, 5), new C0686d(f6273h, 284, 3), new C0686d(f6309m, 296, 3), new C0686d(f6315s, 301, 3), new C0686d(f5877B, 305, 2), new C0686d(f6320x, 306, 2), new C0686d(f5878C, 315, 2), new C0686d(f6316t, 318, 5), new C0686d(f6317u, 319, 5), new C0686d(f6211fr, 330, 4), new C0686d(f6313q, InputDeviceCompat.f5509j, 4), new C0686d(f6314r, 514, 4), new C0686d(f6318v, 529, 5), new C0686d(f6305i, 530, 3), new C0686d(f6306j, 531, 3), new C0686d(f6319w, 532, 5), new C0686d(f5879D, 33432, 2), new C0686d(f6208fo, 34665, 4), new C0686d(f6209fp, 34853, 4), new C0686d(f5966bK, 50706, 1), new C0686d(f5967bL, 50720, 3, 4)};

    /* renamed from: gB */
    private static final C0686d f6222gB = new C0686d(f6310n, 273, 3);

    /* renamed from: bM */
    public static final String f5968bM = "ThumbnailImage";

    /* renamed from: fs */
    private static final String f6212fs = "CameraSettingsIFDPointer";

    /* renamed from: ft */
    private static final String f6213ft = "ImageProcessingIFDPointer";

    /* renamed from: gC */
    private static final C0686d[] f6223gC = {new C0686d(f5968bM, 256, 7), new C0686d(f6212fs, 8224, 4), new C0686d(f6213ft, 8256, 4)};

    /* renamed from: bN */
    public static final String f5969bN = "PreviewImageStart";

    /* renamed from: bO */
    public static final String f5970bO = "PreviewImageLength";

    /* renamed from: gD */
    private static final C0686d[] f6224gD = {new C0686d(f5969bN, 257, 4), new C0686d(f5970bO, 258, 4)};

    /* renamed from: bP */
    public static final String f5971bP = "AspectFrame";

    /* renamed from: gE */
    private static final C0686d[] f6225gE = {new C0686d(f5971bP, 4371, 3)};

    /* renamed from: gF */
    private static final C0686d[] f6226gF = {new C0686d(f5882G, 55, 3)};

    /* renamed from: gN */
    private static final C0686d[] f6234gN = {new C0686d(f6211fr, 330, 4), new C0686d(f6208fo, 34665, 4), new C0686d(f6209fp, 34853, 4), new C0686d(f6210fq, 40965, 4), new C0686d(f6212fs, 8224, 1), new C0686d(f6213ft, 8256, 1)};

    /* renamed from: gO */
    private static final C0686d f6235gO = new C0686d(f6313q, InputDeviceCompat.f5509j, 4);

    /* renamed from: gP */
    private static final C0686d f6236gP = new C0686d(f6314r, 514, 4);

    /* renamed from: gS */
    private static final HashSet<String> f6239gS = new HashSet<>(Arrays.asList(f5900Y, f5912aJ, f5899X, f5944ap, f5989bh));

    /* renamed from: gT */
    private static final HashMap<Integer, Integer> f6240gT = new HashMap<>();

    /* renamed from: fh */
    static final Charset f6201fh = Charset.forName(C2423C.f15175i);

    /* renamed from: fi */
    static final byte[] f6202fi = "Exif\u0000\u0000".getBytes(f6201fh);

    /* renamed from: gU */
    private static final byte[] f6241gU = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(f6201fh);

    /* renamed from: gg */
    private static SimpleDateFormat f6253gg = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);

    /* renamed from: gh */
    private static SimpleDateFormat f6254gh = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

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

    static {
        C0686d[] dVarArr;
        C0686d[] dVarArr2 = f6269gw;
        f6200fg = new C0686d[][]{dVarArr2, f6270gx, f6271gy, f6272gz, f6221gA, dVarArr2, f6223gC, f6224gD, f6225gE, f6226gF};
        C0686d[][] dVarArr3 = f6200fg;
        f6237gQ = new HashMap[dVarArr3.length];
        f6238gR = new HashMap[dVarArr3.length];
        f6253gg.setTimeZone(TimeZone.getTimeZone("UTC"));
        f6254gh.setTimeZone(TimeZone.getTimeZone("UTC"));
        for (int i = 0; i < f6200fg.length; i++) {
            f6237gQ[i] = new HashMap<>();
            f6238gR[i] = new HashMap<>();
            for (C0686d dVar : f6200fg[i]) {
                f6237gQ[i].put(Integer.valueOf(dVar.f6360a), dVar);
                f6238gR[i].put(dVar.f6361b, dVar);
            }
        }
        f6240gT.put(Integer.valueOf(f6234gN[0].f6360a), 5);
        f6240gT.put(Integer.valueOf(f6234gN[1].f6360a), 1);
        f6240gT.put(Integer.valueOf(f6234gN[2].f6360a), 2);
        f6240gT.put(Integer.valueOf(f6234gN[3].f6360a), 3);
        f6240gT.put(Integer.valueOf(f6234gN[4].f6360a), 7);
        f6240gT.put(Integer.valueOf(f6234gN[5].f6360a), 8);
        f6274hV = Pattern.compile(".*[1-9].*");
        f6275hW = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
        f6276hX = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
        f6277hY = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.exifinterface.media.ExifInterface$e */
    /* loaded from: classes.dex */
    public static class C0687e {

        /* renamed from: a */
        public final long f6364a;

        /* renamed from: b */
        public final long f6365b;

        C0687e(double d) {
            this((long) (d * 10000.0d), WorkRequest.f10064e);
        }

        C0687e(long j, long j2) {
            if (j2 == 0) {
                this.f6364a = 0L;
                this.f6365b = 1L;
                return;
            }
            this.f6364a = j;
            this.f6365b = j2;
        }

        public String toString() {
            return this.f6364a + "/" + this.f6365b;
        }

        /* renamed from: a */
        public double m37808a() {
            return this.f6364a / this.f6365b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.exifinterface.media.ExifInterface$c */
    /* loaded from: classes.dex */
    public static class C0685c {

        /* renamed from: a */
        public static final long f6355a = -1;

        /* renamed from: b */
        public final int f6356b;

        /* renamed from: c */
        public final int f6357c;

        /* renamed from: d */
        public final long f6358d;

        /* renamed from: e */
        public final byte[] f6359e;

        C0685c(int i, int i2, byte[] bArr) {
            this(i, i2, -1L, bArr);
        }

        C0685c(int i, int i2, long j, byte[] bArr) {
            this.f6356b = i;
            this.f6357c = i2;
            this.f6358d = j;
            this.f6359e = bArr;
        }

        /* renamed from: a */
        public static C0685c m37820a(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f6195fb[3] * iArr.length]);
            wrap.order(byteOrder);
            for (int i : iArr) {
                wrap.putShort((short) i);
            }
            return new C0685c(3, iArr.length, wrap.array());
        }

        /* renamed from: a */
        public static C0685c m37826a(int i, ByteOrder byteOrder) {
            return m37820a(new int[]{i}, byteOrder);
        }

        /* renamed from: a */
        public static C0685c m37819a(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f6195fb[4] * jArr.length]);
            wrap.order(byteOrder);
            for (long j : jArr) {
                wrap.putInt((int) j);
            }
            return new C0685c(4, jArr.length, wrap.array());
        }

        /* renamed from: a */
        public static C0685c m37825a(long j, ByteOrder byteOrder) {
            return m37819a(new long[]{j}, byteOrder);
        }

        /* renamed from: b */
        public static C0685c m37813b(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f6195fb[9] * iArr.length]);
            wrap.order(byteOrder);
            for (int i : iArr) {
                wrap.putInt(i);
            }
            return new C0685c(9, iArr.length, wrap.array());
        }

        /* renamed from: b */
        public static C0685c m37817b(int i, ByteOrder byteOrder) {
            return m37813b(new int[]{i}, byteOrder);
        }

        /* renamed from: a */
        public static C0685c m37823a(String str) {
            if (str.length() != 1 || str.charAt(0) < '0' || str.charAt(0) > '1') {
                byte[] bytes = str.getBytes(ExifInterface.f6201fh);
                return new C0685c(1, bytes.length, bytes);
            }
            byte[] bArr = {(byte) (str.charAt(0) - '0')};
            return new C0685c(1, bArr.length, bArr);
        }

        /* renamed from: b */
        public static C0685c m37815b(String str) {
            byte[] bytes = (str + (char) 0).getBytes(ExifInterface.f6201fh);
            return new C0685c(2, bytes.length, bytes);
        }

        /* renamed from: a */
        public static C0685c m37818a(C0687e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f6195fb[5] * eVarArr.length]);
            wrap.order(byteOrder);
            for (C0687e eVar : eVarArr) {
                wrap.putInt((int) eVar.f6364a);
                wrap.putInt((int) eVar.f6365b);
            }
            return new C0685c(5, eVarArr.length, wrap.array());
        }

        /* renamed from: a */
        public static C0685c m37824a(C0687e eVar, ByteOrder byteOrder) {
            return m37818a(new C0687e[]{eVar}, byteOrder);
        }

        /* renamed from: b */
        public static C0685c m37812b(C0687e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f6195fb[10] * eVarArr.length]);
            wrap.order(byteOrder);
            for (C0687e eVar : eVarArr) {
                wrap.putInt((int) eVar.f6364a);
                wrap.putInt((int) eVar.f6365b);
            }
            return new C0685c(10, eVarArr.length, wrap.array());
        }

        /* renamed from: b */
        public static C0685c m37816b(C0687e eVar, ByteOrder byteOrder) {
            return m37812b(new C0687e[]{eVar}, byteOrder);
        }

        /* renamed from: a */
        public static C0685c m37821a(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[ExifInterface.f6195fb[12] * dArr.length]);
            wrap.order(byteOrder);
            for (double d : dArr) {
                wrap.putDouble(d);
            }
            return new C0685c(12, dArr.length, wrap.array());
        }

        /* renamed from: a */
        public static C0685c m37827a(double d, ByteOrder byteOrder) {
            return m37821a(new double[]{d}, byteOrder);
        }

        public String toString() {
            return "(" + ExifInterface.f6194fa[this.f6356b] + ", data length:" + this.f6359e.length + ")";
        }

        /* JADX WARN: Removed duplicated region for block: B:169:0x01dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        java.lang.Object m37822a(java.nio.ByteOrder r9) {
            /*
                Method dump skipped, instructions count: 518
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.C0685c.m37822a(java.nio.ByteOrder):java.lang.Object");
        }

        /* renamed from: b */
        public double m37814b(ByteOrder byteOrder) {
            Object a = m37822a(byteOrder);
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
                } else if (a instanceof C0687e[]) {
                    C0687e[] eVarArr = (C0687e[]) a;
                    if (eVarArr.length == 1) {
                        return eVarArr[0].m37808a();
                    }
                    throw new NumberFormatException("There are more than one component");
                } else {
                    throw new NumberFormatException("Couldn't find a double value");
                }
            }
        }

        /* renamed from: c */
        public int m37811c(ByteOrder byteOrder) {
            Object a = m37822a(byteOrder);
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
        public String m37810d(ByteOrder byteOrder) {
            Object a = m37822a(byteOrder);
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
            } else if (!(a instanceof C0687e[])) {
                return null;
            } else {
                C0687e[] eVarArr = (C0687e[]) a;
                while (i < eVarArr.length) {
                    sb.append(eVarArr[i].f6364a);
                    sb.append('/');
                    sb.append(eVarArr[i].f6365b);
                    i++;
                    if (i != eVarArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
        }

        /* renamed from: a */
        public int m37828a() {
            return ExifInterface.f6195fb[this.f6356b] * this.f6357c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.exifinterface.media.ExifInterface$d */
    /* loaded from: classes.dex */
    public static class C0686d {

        /* renamed from: a */
        public final int f6360a;

        /* renamed from: b */
        public final String f6361b;

        /* renamed from: c */
        public final int f6362c;

        /* renamed from: d */
        public final int f6363d;

        C0686d(String str, int i, int i2) {
            this.f6361b = str;
            this.f6360a = i;
            this.f6362c = i2;
            this.f6363d = -1;
        }

        C0686d(String str, int i, int i2, int i3) {
            this.f6361b = str;
            this.f6360a = i;
            this.f6362c = i2;
            this.f6363d = i3;
        }

        /* renamed from: a */
        boolean m37809a(int i) {
            int i2;
            int i3 = this.f6362c;
            if (i3 == 7 || i == 7 || i3 == i || (i2 = this.f6363d) == i) {
                return true;
            }
            if ((i3 == 4 || i2 == 4) && i == 3) {
                return true;
            }
            if ((this.f6362c == 9 || this.f6363d == 9) && i == 8) {
                return true;
            }
            return (this.f6362c == 12 || this.f6363d == 12) && i == 11;
        }
    }

    public ExifInterface(@NonNull File file) throws IOException {
        C0686d[][] dVarArr = f6200fg;
        this.f6328hF = new HashMap[dVarArr.length];
        this.f6329hG = new HashSet(dVarArr.length);
        this.f6330hH = ByteOrder.BIG_ENDIAN;
        if (file != null) {
            m37857h(file.getAbsolutePath());
            return;
        }
        throw new NullPointerException("file cannot be null");
    }

    public ExifInterface(@NonNull String str) throws IOException {
        C0686d[][] dVarArr = f6200fg;
        this.f6328hF = new HashMap[dVarArr.length];
        this.f6329hG = new HashSet(dVarArr.length);
        this.f6330hH = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            m37857h(str);
            return;
        }
        throw new NullPointerException("filename cannot be null");
    }

    public ExifInterface(@NonNull FileDescriptor fileDescriptor) throws IOException {
        Throwable th;
        FileInputStream fileInputStream;
        C0686d[][] dVarArr = f6200fg;
        this.f6328hF = new HashMap[dVarArr.length];
        this.f6329hG = new HashSet(dVarArr.length);
        this.f6330hH = ByteOrder.BIG_ENDIAN;
        if (fileDescriptor != null) {
            FileInputStream fileInputStream2 = null;
            this.f6325hC = null;
            this.f6323hA = null;
            boolean z = false;
            if (Build.VERSION.SDK_INT < 21 || !m37912a(fileDescriptor)) {
                this.f6324hB = null;
            } else {
                this.f6324hB = fileDescriptor;
                try {
                    fileDescriptor = Os.dup(fileDescriptor);
                    z = true;
                } catch (Exception e) {
                    throw new IOException("Failed to duplicate file descriptor", e);
                }
            }
            try {
                fileInputStream = new FileInputStream(fileDescriptor);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                m37911a((InputStream) fileInputStream);
                m37913a((Closeable) fileInputStream);
                if (z) {
                    m37890b(fileDescriptor);
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream2 = fileInputStream;
                m37913a((Closeable) fileInputStream2);
                if (z) {
                    m37890b(fileDescriptor);
                }
                throw th;
            }
        } else {
            throw new NullPointerException("fileDescriptor cannot be null");
        }
    }

    public ExifInterface(@NonNull InputStream inputStream) throws IOException {
        this(inputStream, 0);
    }

    public ExifInterface(@NonNull InputStream inputStream, int i) throws IOException {
        C0686d[][] dVarArr = f6200fg;
        this.f6328hF = new HashMap[dVarArr.length];
        this.f6329hG = new HashSet(dVarArr.length);
        this.f6330hH = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f6323hA = null;
            if (i == 1) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
                if (!m37891b(bufferedInputStream)) {
                    Log.w(f6206fm, "Given data does not follow the structure of an Exif-only data.");
                    return;
                }
                this.f6327hE = true;
                this.f6325hC = null;
                this.f6324hB = null;
                inputStream = bufferedInputStream;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f6325hC = (AssetManager.AssetInputStream) inputStream;
                this.f6324hB = null;
            } else {
                if (inputStream instanceof FileInputStream) {
                    FileInputStream fileInputStream = (FileInputStream) inputStream;
                    if (m37912a(fileInputStream.getFD())) {
                        this.f6325hC = null;
                        this.f6324hB = fileInputStream.getFD();
                    }
                }
                this.f6325hC = null;
                this.f6324hB = null;
            }
            m37911a(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }

    /* renamed from: a */
    public static boolean m37906a(@NonNull String str) {
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            char c = 65535;
            switch (lowerCase.hashCode()) {
                case -1875291391:
                    if (lowerCase.equals("image/x-fuji-raf")) {
                        c = '\n';
                        break;
                    }
                    break;
                case -1635437028:
                    if (lowerCase.equals("image/x-samsung-srw")) {
                        c = '\t';
                        break;
                    }
                    break;
                case -1594371159:
                    if (lowerCase.equals("image/x-sony-arw")) {
                        c = 5;
                        break;
                    }
                    break;
                case -1487464693:
                    if (lowerCase.equals("image/heic")) {
                        c = 11;
                        break;
                    }
                    break;
                case -1487464690:
                    if (lowerCase.equals("image/heif")) {
                        c = '\f';
                        break;
                    }
                    break;
                case -1487394660:
                    if (lowerCase.equals("image/jpeg")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1487018032:
                    if (lowerCase.equals("image/webp")) {
                        c = 14;
                        break;
                    }
                    break;
                case -1423313290:
                    if (lowerCase.equals("image/x-adobe-dng")) {
                        c = 1;
                        break;
                    }
                    break;
                case -985160897:
                    if (lowerCase.equals("image/x-panasonic-rw2")) {
                        c = 6;
                        break;
                    }
                    break;
                case -879258763:
                    if (lowerCase.equals("image/png")) {
                        c = '\r';
                        break;
                    }
                    break;
                case -332763809:
                    if (lowerCase.equals("image/x-pentax-pef")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 1378106698:
                    if (lowerCase.equals("image/x-olympus-orf")) {
                        c = 7;
                        break;
                    }
                    break;
                case 2099152104:
                    if (lowerCase.equals("image/x-nikon-nef")) {
                        c = 3;
                        break;
                    }
                    break;
                case 2099152524:
                    if (lowerCase.equals("image/x-nikon-nrw")) {
                        c = 4;
                        break;
                    }
                    break;
                case 2111234748:
                    if (lowerCase.equals("image/x-canon-cr2")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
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

    @Nullable
    /* renamed from: f */
    private C0685c m37865f(@NonNull String str) {
        if (str != null) {
            if (f5930ab.equals(str)) {
                if (f6207fn) {
                    Log.d(f6206fm, "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
                }
                str = f5931ac;
            }
            for (int i = 0; i < f6200fg.length; i++) {
                C0685c cVar = this.f6328hF[i].get(str);
                if (cVar != null) {
                    return cVar;
                }
            }
            return null;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    @Nullable
    /* renamed from: b */
    public String m37888b(@NonNull String str) {
        if (str != null) {
            C0685c f = m37865f(str);
            if (f == null) {
                return null;
            }
            if (!f6239gS.contains(str)) {
                return f.m37810d(this.f6330hH);
            }
            if (!str.equals(f5989bh)) {
                try {
                    return Double.toString(f.m37814b(this.f6330hH));
                } catch (NumberFormatException unused) {
                    return null;
                }
            } else if (f.f6356b == 5 || f.f6356b == 10) {
                C0687e[] eVarArr = (C0687e[]) f.m37822a(this.f6330hH);
                if (eVarArr != null && eVarArr.length == 3) {
                    return String.format("%02d:%02d:%02d", Integer.valueOf((int) (((float) eVarArr[0].f6364a) / ((float) eVarArr[0].f6365b))), Integer.valueOf((int) (((float) eVarArr[1].f6364a) / ((float) eVarArr[1].f6365b))), Integer.valueOf((int) (((float) eVarArr[2].f6364a) / ((float) eVarArr[2].f6365b))));
                }
                Log.w(f6206fm, "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
                return null;
            } else {
                Log.w(f6206fm, "GPS Timestamp format is not rational. format=" + f.f6356b);
                return null;
            }
        } else {
            throw new NullPointerException("tag shouldn't be null");
        }
    }

    /* renamed from: a */
    public int m37904a(@NonNull String str, int i) {
        if (str != null) {
            C0685c f = m37865f(str);
            if (f == null) {
                return i;
            }
            try {
                return f.m37811c(this.f6330hH);
            } catch (NumberFormatException unused) {
                return i;
            }
        } else {
            throw new NullPointerException("tag shouldn't be null");
        }
    }

    /* renamed from: a */
    public double m37905a(@NonNull String str, double d) {
        if (str != null) {
            C0685c f = m37865f(str);
            if (f == null) {
                return d;
            }
            try {
                return f.m37814b(this.f6330hH);
            } catch (NumberFormatException unused) {
                return d;
            }
        } else {
            throw new NullPointerException("tag shouldn't be null");
        }
    }

    /* renamed from: a */
    public void m37903a(@NonNull String str, @Nullable String str2) {
        C0686d dVar;
        int i;
        Matcher matcher;
        String str3 = str;
        String str4 = str2;
        if (str3 != null) {
            if ((f6320x.equals(str3) || f5891P.equals(str3) || f5892Q.equals(str3)) && str4 != null) {
                boolean find = f6276hX.matcher(str4).find();
                boolean find2 = f6277hY.matcher(str4).find();
                if (str2.length() != 19 || (!find && !find2)) {
                    Log.w(f6206fm, "Invalid value for " + str3 + " : " + str4);
                    return;
                } else if (find2) {
                    str4 = str4.replaceAll("-", ":");
                }
            }
            if (f5930ab.equals(str3)) {
                if (f6207fn) {
                    Log.d(f6206fm, "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
                }
                str3 = f5931ac;
            }
            int i2 = 2;
            int i3 = 1;
            if (str4 != null && f6239gS.contains(str3)) {
                if (str3.equals(f5989bh)) {
                    if (!f6275hW.matcher(str4).find()) {
                        Log.w(f6206fm, "Invalid value for " + str3 + " : " + str4);
                        return;
                    }
                    str4 = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
                } else {
                    try {
                        str4 = new C0687e(Double.parseDouble(str4)).toString();
                    } catch (NumberFormatException unused) {
                        Log.w(f6206fm, "Invalid value for " + str3 + " : " + str4);
                        return;
                    }
                }
            }
            int i4 = 0;
            while (i4 < f6200fg.length) {
                if ((i4 != 4 || this.f6331hI) && (dVar = f6238gR[i4].get(str3)) != null) {
                    if (str4 == null) {
                        this.f6328hF[i4].remove(str3);
                    } else {
                        Pair<Integer, Integer> i5 = m37853i(str4);
                        if (dVar.f6362c == ((Integer) i5.first).intValue() || dVar.f6362c == ((Integer) i5.second).intValue()) {
                            i = dVar.f6362c;
                        } else if (dVar.f6363d != -1 && (dVar.f6363d == ((Integer) i5.first).intValue() || dVar.f6363d == ((Integer) i5.second).intValue())) {
                            i = dVar.f6363d;
                        } else if (dVar.f6362c == i3 || dVar.f6362c == 7 || dVar.f6362c == i2) {
                            i = dVar.f6362c;
                        } else if (f6207fn) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Given tag (");
                            sb.append(str3);
                            sb.append(") value didn't match with one of expected formats: ");
                            sb.append(f6194fa[dVar.f6362c]);
                            sb.append(dVar.f6363d == -1 ? "" : ", " + f6194fa[dVar.f6363d]);
                            sb.append(" (guess: ");
                            sb.append(f6194fa[((Integer) i5.first).intValue()]);
                            sb.append(((Integer) i5.second).intValue() == -1 ? "" : ", " + f6194fa[((Integer) i5.second).intValue()]);
                            sb.append(")");
                            Log.d(f6206fm, sb.toString());
                        }
                        switch (i) {
                            case 1:
                                this.f6328hF[i4].put(str3, C0685c.m37823a(str4));
                                continue;
                            case 2:
                            case 7:
                                this.f6328hF[i4].put(str3, C0685c.m37815b(str4));
                                continue;
                            case 3:
                                String[] split = str4.split(",", -1);
                                int[] iArr = new int[split.length];
                                for (int i6 = 0; i6 < split.length; i6++) {
                                    iArr[i6] = Integer.parseInt(split[i6]);
                                }
                                this.f6328hF[i4].put(str3, C0685c.m37820a(iArr, this.f6330hH));
                                continue;
                            case 4:
                                String[] split2 = str4.split(",", -1);
                                long[] jArr = new long[split2.length];
                                for (int i7 = 0; i7 < split2.length; i7++) {
                                    jArr[i7] = Long.parseLong(split2[i7]);
                                }
                                this.f6328hF[i4].put(str3, C0685c.m37819a(jArr, this.f6330hH));
                                continue;
                            case 5:
                                String[] split3 = str4.split(",", -1);
                                C0687e[] eVarArr = new C0687e[split3.length];
                                for (int i8 = 0; i8 < split3.length; i8++) {
                                    String[] split4 = split3[i8].split("/", -1);
                                    eVarArr[i8] = new C0687e((long) Double.parseDouble(split4[0]), (long) Double.parseDouble(split4[1]));
                                }
                                this.f6328hF[i4].put(str3, C0685c.m37818a(eVarArr, this.f6330hH));
                                continue;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (f6207fn) {
                                    Log.d(f6206fm, "Data format isn't one of expected formats: " + i);
                                    break;
                                } else {
                                    continue;
                                }
                            case 9:
                                String[] split5 = str4.split(",", -1);
                                int[] iArr2 = new int[split5.length];
                                for (int i9 = 0; i9 < split5.length; i9++) {
                                    iArr2[i9] = Integer.parseInt(split5[i9]);
                                }
                                this.f6328hF[i4].put(str3, C0685c.m37813b(iArr2, this.f6330hH));
                                continue;
                            case 10:
                                String[] split6 = str4.split(",", -1);
                                C0687e[] eVarArr2 = new C0687e[split6.length];
                                int i10 = 0;
                                while (i10 < split6.length) {
                                    String[] split7 = split6[i10].split("/", -1);
                                    eVarArr2[i10] = new C0687e((long) Double.parseDouble(split7[0]), (long) Double.parseDouble(split7[i3]));
                                    i10++;
                                    i3 = 1;
                                }
                                this.f6328hF[i4].put(str3, C0685c.m37812b(eVarArr2, this.f6330hH));
                                continue;
                            case 12:
                                String[] split8 = str4.split(",", -1);
                                double[] dArr = new double[split8.length];
                                for (int i11 = 0; i11 < split8.length; i11++) {
                                    dArr[i11] = Double.parseDouble(split8[i11]);
                                }
                                this.f6328hF[i4].put(str3, C0685c.m37821a(dArr, this.f6330hH));
                                continue;
                        }
                    }
                }
                i4++;
                i2 = 2;
                i3 = 1;
            }
            return;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    /* renamed from: a */
    public void m37927a() {
        m37903a(f6167f, Integer.toString(1));
    }

    /* renamed from: a */
    public void m37924a(int i) {
        if (i % 90 == 0) {
            int a = m37904a(f6167f, 1);
            int i2 = 0;
            if (f6215fv.contains(Integer.valueOf(a))) {
                int indexOf = (f6215fv.indexOf(Integer.valueOf(a)) + (i / 90)) % 4;
                if (indexOf < 0) {
                    i2 = 4;
                }
                i2 = f6215fv.get(indexOf + i2).intValue();
            } else if (f6216fw.contains(Integer.valueOf(a))) {
                int indexOf2 = (f6216fw.indexOf(Integer.valueOf(a)) + (i / 90)) % 4;
                if (indexOf2 < 0) {
                    i2 = 4;
                }
                i2 = f6216fw.get(indexOf2 + i2).intValue();
            }
            m37903a(f6167f, Integer.toString(i2));
            return;
        }
        throw new IllegalArgumentException("degree should be a multiple of 90");
    }

    /* renamed from: b */
    public void m37896b() {
        int i = 1;
        switch (m37904a(f6167f, 1)) {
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
        m37903a(f6167f, Integer.toString(i));
    }

    /* renamed from: c */
    public void m37884c() {
        int i = 1;
        switch (m37904a(f6167f, 1)) {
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
        m37903a(f6167f, Integer.toString(i));
    }

    /* renamed from: d */
    public boolean m37877d() {
        int a = m37904a(f6167f, 1);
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
    public int m37871e() {
        switch (m37904a(f6167f, 1)) {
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

    /* renamed from: g */
    private void m37861g(String str) {
        for (int i = 0; i < f6200fg.length; i++) {
            this.f6328hF[i].remove(str);
        }
    }

    /* renamed from: a */
    private void m37911a(@NonNull InputStream inputStream) {
        if (inputStream != null) {
            for (int i = 0; i < f6200fg.length; i++) {
                try {
                    try {
                        this.f6328hF[i] = new HashMap<>();
                    } catch (IOException e) {
                        if (f6207fn) {
                            Log.w(f6206fm, "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                        }
                        m37842s();
                        if (!f6207fn) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    m37842s();
                    if (f6207fn) {
                        m37843r();
                    }
                    throw th;
                }
            }
            if (!this.f6327hE) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
                this.f6326hD = m37914a(bufferedInputStream);
                inputStream = bufferedInputStream;
            }
            C0683a aVar = new C0683a(inputStream);
            if (!this.f6327hE) {
                switch (this.f6326hD) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 11:
                        m37921a(aVar);
                        break;
                    case 4:
                        m37919a(aVar, 0, 0);
                        m37842s();
                        if (f6207fn) {
                            m37843r();
                            return;
                        }
                        return;
                    case 7:
                        m37870e(aVar);
                        break;
                    case 9:
                        m37894b(aVar);
                        m37842s();
                        if (f6207fn) {
                            m37843r();
                            return;
                        }
                        return;
                    case 10:
                        m37866f(aVar);
                        m37842s();
                        if (f6207fn) {
                            m37843r();
                            return;
                        }
                        return;
                    case 12:
                        m37882c(aVar);
                        break;
                    case 13:
                        m37862g(aVar);
                        m37842s();
                        if (f6207fn) {
                            m37843r();
                            return;
                        }
                        return;
                    case 14:
                        m37858h(aVar);
                        m37842s();
                        if (f6207fn) {
                            m37843r();
                            return;
                        }
                        return;
                }
            } else {
                m37876d(aVar);
            }
            aVar.m37838a(this.f6338hP);
            m37851j(aVar);
            m37842s();
            if (!f6207fn) {
                return;
            }
            m37843r();
            return;
        }
        throw new NullPointerException("inputstream shouldn't be null");
    }

    /* renamed from: a */
    private static boolean m37912a(FileDescriptor fileDescriptor) {
        if (Build.VERSION.SDK_INT < 21) {
            return false;
        }
        try {
            Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (f6207fn) {
                Log.d(f6206fm, "The file descriptor for the given input is not seekable");
            }
            return false;
        }
    }

    /* renamed from: r */
    private void m37843r() {
        for (int i = 0; i < this.f6328hF.length; i++) {
            Log.d(f6206fm, "The size of tag group[" + i + "]: " + this.f6328hF[i].size());
            for (Map.Entry<String, C0685c> entry : this.f6328hF[i].entrySet()) {
                C0685c value = entry.getValue();
                Log.d(f6206fm, "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.m37810d(this.f6330hH) + "'");
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0137: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:79:0x0137 */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00db A[Catch: all -> 0x0108, Exception -> 0x010b, TryCatch #17 {Exception -> 0x010b, all -> 0x0108, blocks: (B:57:0x00d7, B:59:0x00db, B:61:0x00df, B:62:0x00ef, B:63:0x00f7), top: B:120:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ef A[Catch: all -> 0x0108, Exception -> 0x010b, TryCatch #17 {Exception -> 0x010b, all -> 0x0108, blocks: (B:57:0x00d7, B:59:0x00db, B:61:0x00df, B:62:0x00ef, B:63:0x00f7), top: B:120:0x00d7 }] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m37867f() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.m37867f():void");
    }

    /* renamed from: g */
    public boolean m37863g() {
        return this.f6331hI;
    }

    /* renamed from: c */
    public boolean m37879c(@NonNull String str) {
        return m37865f(str) != null;
    }

    @Nullable
    /* renamed from: h */
    public byte[] m37859h() {
        int i = this.f6337hO;
        if (i == 6 || i == 7) {
            return m37855i();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cb  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Unknown variable types count: 1 */
    @androidx.annotation.Nullable
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] m37855i() {
        /*
            Method dump skipped, instructions count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.m37855i():byte[]");
    }

    @Nullable
    /* renamed from: j */
    public Bitmap m37852j() {
        if (!this.f6331hI) {
            return null;
        }
        if (this.f6336hN == null) {
            this.f6336hN = m37855i();
        }
        int i = this.f6337hO;
        if (i == 6 || i == 7) {
            return BitmapFactory.decodeByteArray(this.f6336hN, 0, this.f6335hM);
        }
        if (i == 1) {
            int[] iArr = new int[this.f6336hN.length / 3];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                byte[] bArr = this.f6336hN;
                int i3 = i2 * 3;
                iArr[i2] = (bArr[i3] << 16) + 0 + (bArr[i3 + 1] << 8) + bArr[i3 + 2];
            }
            C0685c cVar = this.f6328hF[4].get(f5955b);
            C0685c cVar2 = this.f6328hF[4].get(f5902a);
            if (!(cVar == null || cVar2 == null)) {
                return Bitmap.createBitmap(iArr, cVar2.m37811c(this.f6330hH), cVar.m37811c(this.f6330hH), Bitmap.Config.ARGB_8888);
            }
        }
        return null;
    }

    /* renamed from: k */
    public boolean m37850k() {
        if (!this.f6331hI) {
            return false;
        }
        int i = this.f6337hO;
        return i == 6 || i == 7;
    }

    @Nullable
    /* renamed from: l */
    public long[] m37849l() {
        if (this.f6342hT) {
            throw new IllegalStateException("The underlying file has been modified since being parsed");
        } else if (!this.f6331hI) {
            return null;
        } else {
            if (!this.f6332hJ || this.f6333hK) {
                return new long[]{this.f6334hL + this.f6338hP, this.f6335hM};
            }
            return null;
        }
    }

    @Nullable
    /* renamed from: d */
    public long[] m37873d(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        } else if (!this.f6342hT) {
            C0685c f = m37865f(str);
            if (f != null) {
                return new long[]{f.f6358d, f.f6359e.length};
            }
            return null;
        } else {
            throw new IllegalStateException("The underlying file has been modified since being parsed");
        }
    }

    @Nullable
    /* renamed from: e */
    public byte[] m37869e(@NonNull String str) {
        if (str != null) {
            C0685c f = m37865f(str);
            if (f != null) {
                return f.f6359e;
            }
            return null;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    @Deprecated
    /* renamed from: a */
    public boolean m37897a(float[] fArr) {
        double[] m = m37848m();
        if (m == null) {
            return false;
        }
        fArr[0] = (float) m[0];
        fArr[1] = (float) m[1];
        return true;
    }

    @Nullable
    /* renamed from: m */
    public double[] m37848m() {
        String b = m37888b(f5984bc);
        String b2 = m37888b(f5983bb);
        String b3 = m37888b(f5986be);
        String b4 = m37888b(f5985bd);
        if (b == null || b2 == null || b3 == null || b4 == null) {
            return null;
        }
        try {
            return new double[]{m37887b(b, b2), m37887b(b3, b4)};
        } catch (IllegalArgumentException unused) {
            Log.w(f6206fm, "Latitude/longitude values are not parsable. " + String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", b, b2, b3, b4));
            return null;
        }
    }

    /* renamed from: a */
    public void m37922a(Location location) {
        if (location != null) {
            m37903a(f5957bB, location.getProvider());
            m37925a(location.getLatitude(), location.getLongitude());
            m37895b(location.getAltitude());
            m37903a(f5994bm, "K");
            m37903a(f5995bn, new C0687e((location.getSpeed() * ((float) TimeUnit.HOURS.toSeconds(1L))) / 1000.0f).toString());
            String[] split = f6253gg.format(new Date(location.getTime())).split("\\s+", -1);
            m37903a(f5959bD, split[0]);
            m37903a(f5989bh, split[1]);
        }
    }

    /* renamed from: a */
    public void m37925a(double d, double d2) {
        if (d < -90.0d || d > 90.0d || Double.isNaN(d)) {
            throw new IllegalArgumentException("Latitude value " + d + " is not valid.");
        } else if (d2 < -180.0d || d2 > 180.0d || Double.isNaN(d2)) {
            throw new IllegalArgumentException("Longitude value " + d2 + " is not valid.");
        } else {
            m37903a(f5983bb, d >= 0.0d ? "N" : f6152el);
            m37903a(f5984bc, m37883c(Math.abs(d)));
            m37903a(f5985bd, d2 >= 0.0d ? f6153em : f6154en);
            m37903a(f5986be, m37883c(Math.abs(d2)));
        }
    }

    /* renamed from: a */
    public double m37926a(double d) {
        double a = m37905a(f5988bg, -1.0d);
        int a2 = m37904a(f5987bf, -1);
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
    public void m37895b(double d) {
        String str = d >= 0.0d ? "0" : "1";
        m37903a(f5988bg, new C0687e(Math.abs(d)).toString());
        m37903a(f5987bf, str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public void m37908a(@NonNull Long l) {
        m37903a(f6320x, f6253gg.format(new Date(l.longValue())));
        m37903a(f5896U, Long.toString(l.longValue() % 1000));
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: n */
    public Long m37847n() {
        return m37902a(m37888b(f6320x), m37888b(f5896U), m37888b(f5893R));
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: o */
    public Long m37846o() {
        return m37902a(m37888b(f5892Q), m37888b(f5898W), m37888b(f5895T));
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: p */
    public Long m37845p() {
        return m37902a(m37888b(f5891P), m37888b(f5897V), m37888b(f5894S));
    }

    /* renamed from: a */
    private static Long m37902a(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        if (str == null || !f6274hV.matcher(str).matches()) {
            return null;
        }
        ParsePosition parsePosition = new ParsePosition(0);
        try {
            Date parse = f6253gg.parse(str, parsePosition);
            if (parse == null && (parse = f6254gh.parse(str, parsePosition)) == null) {
                return null;
            }
            long time = parse.getTime();
            if (str3 != null) {
                int i = 1;
                String substring = str3.substring(0, 1);
                int parseInt = Integer.parseInt(str3.substring(1, 3));
                int parseInt2 = Integer.parseInt(str3.substring(4, 6));
                if (("+".equals(substring) || "-".equals(substring)) && ":".equals(str3.substring(3, 4)) && parseInt <= 14) {
                    int i2 = ((parseInt * 60) + parseInt2) * 60 * 1000;
                    if (!"-".equals(substring)) {
                        i = -1;
                    }
                    time += i2 * i;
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
            return null;
        }
    }

    @Nullable
    @SuppressLint({"AutoBoxing"})
    /* renamed from: q */
    public Long m37844q() {
        String b = m37888b(f5959bD);
        String b2 = m37888b(f5989bh);
        if (b == null || b2 == null || (!f6274hV.matcher(b).matches() && !f6274hV.matcher(b2).matches())) {
            return null;
        }
        String str = b + ' ' + b2;
        ParsePosition parsePosition = new ParsePosition(0);
        try {
            Date parse = f6253gg.parse(str, parsePosition);
            if (parse == null && (parse = f6254gh.parse(str, parsePosition)) == null) {
                return null;
            }
            return Long.valueOf(parse.getTime());
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: h */
    private void m37857h(String str) throws IOException {
        Throwable th;
        FileInputStream fileInputStream;
        if (str != null) {
            this.f6325hC = null;
            this.f6323hA = str;
            try {
                fileInputStream = new FileInputStream(str);
                try {
                    if (m37912a(fileInputStream.getFD())) {
                        this.f6324hB = fileInputStream.getFD();
                    } else {
                        this.f6324hB = null;
                    }
                    m37911a((InputStream) fileInputStream);
                    m37913a((Closeable) fileInputStream);
                } catch (Throwable th2) {
                    th = th2;
                    m37913a((Closeable) fileInputStream);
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

    /* renamed from: b */
    private static double m37887b(String str, String str2) {
        try {
            String[] split = str.split(",", -1);
            String[] split2 = split[0].split("/", -1);
            double parseDouble = Double.parseDouble(split2[0].trim()) / Double.parseDouble(split2[1].trim());
            String[] split3 = split[1].split("/", -1);
            double parseDouble2 = Double.parseDouble(split3[0].trim()) / Double.parseDouble(split3[1].trim());
            String[] split4 = split[2].split("/", -1);
            double parseDouble3 = parseDouble + (parseDouble2 / 60.0d) + ((Double.parseDouble(split4[0].trim()) / Double.parseDouble(split4[1].trim())) / 3600.0d);
            if (!str2.equals(f6152el) && !str2.equals(f6154en)) {
                if (!str2.equals("N") && !str2.equals(f6153em)) {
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
    private String m37883c(double d) {
        long j = (long) d;
        double d2 = d - j;
        long j2 = (long) (d2 * 60.0d);
        long round = Math.round((d2 - (j2 / 60.0d)) * 3600.0d * 1.0E7d);
        return j + "/1," + j2 + "/1," + round + "/10000000";
    }

    /* renamed from: a */
    private int m37914a(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (m37900a(bArr)) {
            return 4;
        }
        if (m37885b(bArr)) {
            return 9;
        }
        if (m37878c(bArr)) {
            return 12;
        }
        if (m37872d(bArr)) {
            return 7;
        }
        if (m37868e(bArr)) {
            return 10;
        }
        if (m37864f(bArr)) {
            return 13;
        }
        return m37860g(bArr) ? 14 : 0;
    }

    /* renamed from: a */
    private static boolean m37900a(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = f6137eW;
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
    private boolean m37885b(byte[] bArr) throws IOException {
        byte[] bytes = f6218fy.getBytes(Charset.defaultCharset());
        for (int i = 0; i < bytes.length; i++) {
            if (bArr[i] != bytes[i]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    private boolean m37878c(byte[] bArr) throws IOException {
        Throwable th;
        Exception e;
        long readInt;
        byte[] bArr2;
        C0683a aVar = null;
        try {
            try {
                aVar = new C0683a(bArr);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            readInt = aVar.readInt();
            bArr2 = new byte[4];
            aVar.read(bArr2);
        } catch (Exception e3) {
            e = e3;
            aVar = aVar;
            if (f6207fn) {
                Log.d(f6206fm, "Exception parsing HEIF file type box.", e);
            }
            if (aVar != null) {
                aVar.close();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            if (aVar != null) {
                aVar.close();
            }
            throw th;
        }
        if (!Arrays.equals(bArr2, f6168fA)) {
            aVar.close();
            return false;
        }
        long j = 16;
        if (readInt == 1) {
            readInt = aVar.readLong();
            if (readInt < 16) {
                aVar.close();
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
            aVar.close();
            return false;
        }
        byte[] bArr3 = new byte[4];
        boolean z = false;
        boolean z2 = false;
        for (long j3 = 0; j3 < j2 / 4; j3++) {
            if (aVar.read(bArr3) != bArr3.length) {
                aVar.close();
                return false;
            }
            if (j3 != 1) {
                if (Arrays.equals(bArr3, f6169fB)) {
                    z = true;
                } else if (Arrays.equals(bArr3, f6170fC)) {
                    z2 = true;
                }
                if (z && z2) {
                    aVar.close();
                    return true;
                }
            }
        }
        aVar.close();
        return false;
    }

    /* renamed from: d */
    private boolean m37872d(byte[] bArr) throws IOException {
        C0683a aVar;
        Throwable th;
        boolean z = false;
        try {
            aVar = new C0683a(bArr);
        } catch (Exception unused) {
            aVar = null;
        } catch (Throwable th2) {
            th = th2;
            aVar = null;
        }
        try {
            this.f6330hH = m37854i(aVar);
            aVar.m37837a(this.f6330hH);
            short readShort = aVar.readShort();
            if (readShort == 20306 || readShort == 21330) {
                z = true;
            }
            aVar.close();
            return z;
        } catch (Exception unused2) {
            if (aVar != null) {
                aVar.close();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            if (aVar != null) {
                aVar.close();
            }
            throw th;
        }
    }

    /* renamed from: e */
    private boolean m37868e(byte[] bArr) throws IOException {
        C0683a aVar;
        Throwable th;
        boolean z = false;
        try {
            aVar = new C0683a(bArr);
        } catch (Exception unused) {
            aVar = null;
        } catch (Throwable th2) {
            th = th2;
            aVar = null;
        }
        try {
            this.f6330hH = m37854i(aVar);
            aVar.m37837a(this.f6330hH);
            if (aVar.readShort() == 85) {
                z = true;
            }
            aVar.close();
            return z;
        } catch (Exception unused2) {
            if (aVar != null) {
                aVar.close();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            if (aVar != null) {
                aVar.close();
            }
            throw th;
        }
    }

    /* renamed from: f */
    private boolean m37864f(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = f6180fM;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    /* renamed from: g */
    private boolean m37860g(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = f6186fS;
            if (i >= bArr2.length) {
                int i2 = 0;
                while (true) {
                    byte[] bArr3 = f6187fT;
                    if (i2 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f6186fS.length + i2 + 4] != bArr3[i2]) {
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

    /* renamed from: b */
    private static boolean m37891b(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(f6202fi.length);
        byte[] bArr = new byte[f6202fi.length];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i = 0;
        while (true) {
            byte[] bArr2 = f6202fi;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x01a9, code lost:
        r19.m37837a(r18.f6330hH);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01ae, code lost:
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be A[FALL_THROUGH] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m37919a(androidx.exifinterface.media.ExifInterface.C0683a r19, int r20, int r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.m37919a(androidx.exifinterface.media.ExifInterface$a, int, int):void");
    }

    /* renamed from: a */
    private void m37921a(C0683a aVar) throws IOException {
        C0685c cVar;
        m37920a(aVar, aVar.available());
        m37893b(aVar, 0);
        m37875d(aVar, 0);
        m37875d(aVar, 5);
        m37875d(aVar, 4);
        m37841t();
        if (this.f6326hD == 8 && (cVar = this.f6328hF[1].get(f5888M)) != null) {
            C0683a aVar2 = new C0683a(cVar.f6359e);
            aVar2.m37837a(this.f6330hH);
            aVar2.m37838a(6L);
            m37893b(aVar2, 9);
            C0685c cVar2 = this.f6328hF[9].get(f5882G);
            if (cVar2 != null) {
                this.f6328hF[1].put(f5882G, cVar2);
            }
        }
    }

    /* renamed from: b */
    private void m37894b(C0683a aVar) throws IOException {
        if (f6207fn) {
            Log.d(f6206fm, "getRafAttributes starting with: " + aVar);
        }
        aVar.mark(0);
        aVar.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        aVar.read(bArr);
        aVar.read(bArr2);
        aVar.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        aVar.m37838a(i);
        aVar.read(bArr4);
        m37919a(new C0683a(bArr4), i, 5);
        aVar.m37838a(i3);
        aVar.m37837a(ByteOrder.BIG_ENDIAN);
        int readInt = aVar.readInt();
        if (f6207fn) {
            Log.d(f6206fm, "numberOfDirectoryEntry: " + readInt);
        }
        for (int i4 = 0; i4 < readInt; i4++) {
            int readUnsignedShort = aVar.readUnsignedShort();
            int readUnsignedShort2 = aVar.readUnsignedShort();
            if (readUnsignedShort == f6222gB.f6360a) {
                short readShort = aVar.readShort();
                short readShort2 = aVar.readShort();
                C0685c a = C0685c.m37826a((int) readShort, this.f6330hH);
                C0685c a2 = C0685c.m37826a((int) readShort2, this.f6330hH);
                this.f6328hF[0].put(f5955b, a);
                this.f6328hF[0].put(f5902a, a2);
                if (f6207fn) {
                    Log.d(f6206fm, "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                    return;
                }
                return;
            }
            aVar.skipBytes(readUnsignedShort2);
        }
    }

    /* renamed from: c */
    private void m37882c(final C0683a aVar) throws IOException {
        String str;
        String str2;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                mediaMetadataRetriever.setDataSource(new MediaDataSource() { // from class: androidx.exifinterface.media.ExifInterface.1

                    /* renamed from: a */
                    long f6344a;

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
                            if (this.f6344a != j) {
                                if (this.f6344a >= 0 && j >= this.f6344a + aVar.available()) {
                                    return -1;
                                }
                                aVar.m37838a(j);
                                this.f6344a = j;
                            }
                            if (i2 > aVar.available()) {
                                i2 = aVar.available();
                            }
                            int read = aVar.read(bArr, i, i2);
                            if (read >= 0) {
                                this.f6344a += read;
                                return read;
                            }
                        } catch (IOException unused) {
                        }
                        this.f6344a = -1L;
                        return -1;
                    }
                });
            } else if (this.f6324hB != null) {
                mediaMetadataRetriever.setDataSource(this.f6324hB);
            } else if (this.f6323hA != null) {
                mediaMetadataRetriever.setDataSource(this.f6323hA);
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
                this.f6328hF[0].put(f5902a, C0685c.m37826a(Integer.parseInt(str3), this.f6330hH));
            }
            if (str2 != null) {
                this.f6328hF[0].put(f5955b, C0685c.m37826a(Integer.parseInt(str2), this.f6330hH));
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
                this.f6328hF[0].put(f6167f, C0685c.m37826a(i, this.f6330hH));
            }
            if (!(extractMetadata == null || extractMetadata2 == null)) {
                int parseInt2 = Integer.parseInt(extractMetadata);
                int parseInt3 = Integer.parseInt(extractMetadata2);
                if (parseInt3 > 6) {
                    aVar.m37838a(parseInt2);
                    byte[] bArr = new byte[6];
                    if (aVar.read(bArr) == 6) {
                        int i2 = parseInt2 + 6;
                        int i3 = parseInt3 - 6;
                        if (Arrays.equals(bArr, f6202fi)) {
                            byte[] bArr2 = new byte[i3];
                            if (aVar.read(bArr2) == i3) {
                                this.f6338hP = i2;
                                m37899a(bArr2, 0);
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
            if (f6207fn) {
                Log.d(f6206fm, "Heif meta: " + str3 + "x" + str2 + ", rotation " + str);
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    /* renamed from: d */
    private void m37876d(C0683a aVar) throws IOException {
        aVar.skipBytes(f6202fi.length);
        byte[] bArr = new byte[aVar.available()];
        aVar.readFully(bArr);
        this.f6338hP = f6202fi.length;
        m37899a(bArr, 0);
    }

    /* renamed from: e */
    private void m37870e(C0683a aVar) throws IOException {
        m37921a(aVar);
        C0685c cVar = this.f6328hF[1].get(f5888M);
        if (cVar != null) {
            C0683a aVar2 = new C0683a(cVar.f6359e);
            aVar2.m37837a(this.f6330hH);
            byte[] bArr = new byte[f6173fF.length];
            aVar2.readFully(bArr);
            aVar2.m37838a(0L);
            byte[] bArr2 = new byte[f6174fG.length];
            aVar2.readFully(bArr2);
            if (Arrays.equals(bArr, f6173fF)) {
                aVar2.m37838a(8L);
            } else if (Arrays.equals(bArr2, f6174fG)) {
                aVar2.m37838a(12L);
            }
            m37893b(aVar2, 6);
            C0685c cVar2 = this.f6328hF[7].get(f5969bN);
            C0685c cVar3 = this.f6328hF[7].get(f5970bO);
            if (!(cVar2 == null || cVar3 == null)) {
                this.f6328hF[5].put(f6313q, cVar2);
                this.f6328hF[5].put(f6314r, cVar3);
            }
            C0685c cVar4 = this.f6328hF[8].get(f5971bP);
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.m37822a(this.f6330hH);
                if (iArr == null || iArr.length != 4) {
                    Log.w(f6206fm, "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                } else if (iArr[2] > iArr[0] && iArr[3] > iArr[1]) {
                    int i = (iArr[2] - iArr[0]) + 1;
                    int i2 = (iArr[3] - iArr[1]) + 1;
                    if (i < i2) {
                        int i3 = i + i2;
                        i2 = i3 - i2;
                        i = i3 - i2;
                    }
                    C0685c a = C0685c.m37826a(i, this.f6330hH);
                    C0685c a2 = C0685c.m37826a(i2, this.f6330hH);
                    this.f6328hF[0].put(f5902a, a);
                    this.f6328hF[0].put(f5955b, a2);
                }
            }
        }
    }

    /* renamed from: f */
    private void m37866f(C0683a aVar) throws IOException {
        if (f6207fn) {
            Log.d(f6206fm, "getRw2Attributes starting with: " + aVar);
        }
        m37921a(aVar);
        C0685c cVar = this.f6328hF[0].get(f5977bV);
        if (cVar != null) {
            m37919a(new C0683a(cVar.f6359e), (int) cVar.f6358d, 5);
        }
        C0685c cVar2 = this.f6328hF[0].get(f5976bU);
        C0685c cVar3 = this.f6328hF[1].get(f5931ac);
        if (cVar2 != null && cVar3 == null) {
            this.f6328hF[1].put(f5931ac, cVar2);
        }
    }

    /* renamed from: g */
    private void m37862g(C0683a aVar) throws IOException {
        if (f6207fn) {
            Log.d(f6206fm, "getPngAttributes starting with: " + aVar);
        }
        aVar.mark(0);
        aVar.m37837a(ByteOrder.BIG_ENDIAN);
        aVar.skipBytes(f6180fM.length);
        int length = f6180fM.length + 0;
        while (true) {
            try {
                int readInt = aVar.readInt();
                int i = length + 4;
                byte[] bArr = new byte[4];
                if (aVar.read(bArr) == bArr.length) {
                    int i2 = i + 4;
                    if (i2 == 16 && !Arrays.equals(bArr, f6182fO)) {
                        throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                    }
                    if (!Arrays.equals(bArr, f6183fP)) {
                        if (Arrays.equals(bArr, f6181fN)) {
                            byte[] bArr2 = new byte[readInt];
                            if (aVar.read(bArr2) == readInt) {
                                int readInt2 = aVar.readInt();
                                CRC32 crc32 = new CRC32();
                                crc32.update(bArr);
                                crc32.update(bArr2);
                                if (((int) crc32.getValue()) == readInt2) {
                                    this.f6338hP = i2;
                                    m37899a(bArr2, 0);
                                    m37841t();
                                    m37851j(new C0683a(bArr2));
                                    return;
                                }
                                throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                            }
                            throw new IOException("Failed to read given length for given PNG chunk type: " + m37856h(bArr));
                        }
                        int i3 = readInt + 4;
                        aVar.skipBytes(i3);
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

    /* renamed from: h */
    private void m37858h(C0683a aVar) throws IOException {
        if (f6207fn) {
            Log.d(f6206fm, "getWebpAttributes starting with: " + aVar);
        }
        aVar.mark(0);
        aVar.m37837a(ByteOrder.LITTLE_ENDIAN);
        aVar.skipBytes(f6186fS.length);
        int readInt = aVar.readInt() + 8;
        int skipBytes = aVar.skipBytes(f6187fT.length) + 8;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                if (aVar.read(bArr) == bArr.length) {
                    int readInt2 = aVar.readInt();
                    int i = skipBytes + 4 + 4;
                    if (Arrays.equals(f6189fV, bArr)) {
                        byte[] bArr2 = new byte[readInt2];
                        if (aVar.read(bArr2) == readInt2) {
                            this.f6338hP = i;
                            m37899a(bArr2, 0);
                            m37851j(new C0683a(bArr2));
                            return;
                        }
                        throw new IOException("Failed to read given length for given PNG chunk type: " + m37856h(bArr));
                    }
                    if (readInt2 % 2 == 1) {
                        readInt2++;
                    }
                    int i2 = i + readInt2;
                    if (i2 != readInt) {
                        if (i2 <= readInt) {
                            int skipBytes2 = aVar.skipBytes(readInt2);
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

    /* renamed from: a */
    private void m37910a(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (f6207fn) {
            Log.d(f6206fm, "saveJpegAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        C0684b bVar = new C0684b(outputStream, ByteOrder.BIG_ENDIAN);
        if (dataInputStream.readByte() == -1) {
            bVar.m37834a(-1);
            if (dataInputStream.readByte() == -40) {
                bVar.m37834a(-40);
                C0685c cVar = null;
                if (m37888b(f5978bW) != null && this.f6343hU) {
                    cVar = this.f6328hF[0].remove(f5978bW);
                }
                bVar.m37834a(-1);
                bVar.m37834a(-31);
                m37915a(bVar);
                if (cVar != null) {
                    this.f6328hF[0].put(f5978bW, cVar);
                }
                byte[] bArr = new byte[4096];
                while (dataInputStream.readByte() == -1) {
                    byte readByte = dataInputStream.readByte();
                    if (readByte != -31) {
                        switch (readByte) {
                            case -39:
                            case -38:
                                bVar.m37834a(-1);
                                bVar.m37834a((int) readByte);
                                m37874d(dataInputStream, bVar);
                                return;
                            default:
                                bVar.m37834a(-1);
                                bVar.m37834a((int) readByte);
                                int readUnsignedShort = dataInputStream.readUnsignedShort();
                                bVar.m37829c(readUnsignedShort);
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
                                break;
                        }
                    } else {
                        int readUnsignedShort2 = dataInputStream.readUnsignedShort() - 2;
                        if (readUnsignedShort2 >= 0) {
                            byte[] bArr2 = new byte[6];
                            if (readUnsignedShort2 >= 6) {
                                if (dataInputStream.read(bArr2) != 6) {
                                    throw new IOException("Invalid exif");
                                } else if (Arrays.equals(bArr2, f6202fi)) {
                                    int i2 = readUnsignedShort2 - 6;
                                    if (dataInputStream.skipBytes(i2) != i2) {
                                        throw new IOException("Invalid length");
                                    }
                                }
                            }
                            bVar.m37834a(-1);
                            bVar.m37834a((int) readByte);
                            bVar.m37829c(readUnsignedShort2 + 2);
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

    /* renamed from: b */
    private void m37889b(InputStream inputStream, OutputStream outputStream) throws IOException {
        Throwable th;
        if (f6207fn) {
            Log.d(f6206fm, "savePngAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        C0684b bVar = new C0684b(outputStream, ByteOrder.BIG_ENDIAN);
        m37909a(dataInputStream, bVar, f6180fM.length);
        int i = this.f6338hP;
        if (i == 0) {
            int readInt = dataInputStream.readInt();
            bVar.m37830b(readInt);
            m37909a(dataInputStream, bVar, readInt + 4 + 4);
        } else {
            m37909a(dataInputStream, bVar, ((i - f6180fM.length) - 4) - 4);
            dataInputStream.skipBytes(dataInputStream.readInt() + 4 + 4);
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                C0684b bVar2 = new C0684b(byteArrayOutputStream, ByteOrder.BIG_ENDIAN);
                m37915a(bVar2);
                byte[] byteArray = ((ByteArrayOutputStream) bVar2.f6353a).toByteArray();
                bVar.write(byteArray);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArray, 4, byteArray.length - 4);
                bVar.m37830b((int) crc32.getValue());
                m37913a((Closeable) byteArrayOutputStream);
                m37874d(dataInputStream, bVar);
            } catch (Throwable th2) {
                th = th2;
                m37913a((Closeable) byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: c */
    private void m37880c(InputStream inputStream, OutputStream outputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        Exception e;
        int i;
        int i2;
        int i3;
        int i4;
        if (f6207fn) {
            Log.d(f6206fm, "saveWebpAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        C0683a aVar = new C0683a(inputStream, ByteOrder.LITTLE_ENDIAN);
        C0684b bVar = new C0684b(outputStream, ByteOrder.LITTLE_ENDIAN);
        m37909a(aVar, bVar, f6186fS.length);
        aVar.skipBytes(f6187fT.length + 4);
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            C0684b bVar2 = new C0684b(byteArrayOutputStream, ByteOrder.LITTLE_ENDIAN);
            if (this.f6338hP != 0) {
                m37909a(aVar, bVar2, ((this.f6338hP - ((f6186fS.length + 4) + f6187fT.length)) - 4) - 4);
                aVar.skipBytes(4);
                aVar.skipBytes(aVar.readInt());
                m37915a(bVar2);
            } else {
                byte[] bArr = new byte[4];
                if (aVar.read(bArr) == bArr.length) {
                    boolean z = true;
                    if (Arrays.equals(bArr, f6192fY)) {
                        int readInt = aVar.readInt();
                        byte[] bArr2 = new byte[readInt % 2 == 1 ? readInt + 1 : readInt];
                        aVar.read(bArr2);
                        bArr2[0] = (byte) (8 | bArr2[0]);
                        if (((bArr2[0] >> 1) & 1) != 1) {
                            z = false;
                        }
                        bVar2.write(f6192fY);
                        bVar2.m37830b(readInt);
                        bVar2.write(bArr2);
                        if (z) {
                            m37917a(aVar, bVar2, f6248gb, null);
                            while (true) {
                                byte[] bArr3 = new byte[4];
                                inputStream.read(bArr3);
                                if (!Arrays.equals(bArr3, f6249gc)) {
                                    break;
                                }
                                m37918a(aVar, bVar2, bArr3);
                            }
                            m37915a(bVar2);
                        } else {
                            m37917a(aVar, bVar2, f6247ga, f6193fZ);
                            m37915a(bVar2);
                        }
                    } else if (Arrays.equals(bArr, f6247ga) || Arrays.equals(bArr, f6193fZ)) {
                        int readInt2 = aVar.readInt();
                        int i5 = readInt2 % 2 == 1 ? readInt2 + 1 : readInt2;
                        byte[] bArr4 = new byte[3];
                        if (Arrays.equals(bArr, f6247ga)) {
                            aVar.read(bArr4);
                            byte[] bArr5 = new byte[3];
                            if (aVar.read(bArr5) != bArr5.length || !Arrays.equals(f6190fW, bArr5)) {
                                throw new IOException("Encountered error while checking VP8 signature");
                            }
                            int readInt3 = aVar.readInt();
                            i3 = (readInt3 << 18) >> 18;
                            i = (readInt3 << 2) >> 18;
                            i5 -= (bArr4.length + bArr5.length) + 4;
                            i4 = readInt3;
                            i2 = 0;
                        } else if (!Arrays.equals(bArr, f6193fZ)) {
                            i4 = 0;
                            i3 = 0;
                            i2 = 0;
                            i = 0;
                        } else if (aVar.readByte() == 47) {
                            i4 = aVar.readInt();
                            i3 = ((i4 << 18) >> 18) + 1;
                            i = 1 + ((i4 << 4) >> 18);
                            i2 = i4 & 8;
                            i5 -= 5;
                        } else {
                            throw new IOException("Encountered error while checking VP8L signature");
                        }
                        bVar2.write(f6192fY);
                        bVar2.m37830b(10);
                        byte[] bArr6 = new byte[10];
                        bArr6[0] = (byte) (bArr6[0] | 8);
                        bArr6[0] = (byte) ((i2 << 4) | bArr6[0]);
                        int i6 = i3 - 1;
                        int i7 = i - 1;
                        bArr6[4] = (byte) i6;
                        bArr6[5] = (byte) (i6 >> 8);
                        bArr6[6] = (byte) (i6 >> 16);
                        bArr6[7] = (byte) i7;
                        bArr6[8] = (byte) (i7 >> 8);
                        bArr6[9] = (byte) (i7 >> 16);
                        bVar2.write(bArr6);
                        bVar2.write(bArr);
                        bVar2.m37830b(readInt2);
                        if (Arrays.equals(bArr, f6247ga)) {
                            bVar2.write(bArr4);
                            bVar2.write(f6190fW);
                            bVar2.m37830b(i4);
                        } else if (Arrays.equals(bArr, f6193fZ)) {
                            bVar2.write(47);
                            bVar2.m37830b(i4);
                        }
                        m37909a(aVar, bVar2, i5);
                        m37915a(bVar2);
                    }
                } else {
                    throw new IOException("Encountered invalid length while parsing WebP chunk type");
                }
            }
            m37874d(aVar, bVar2);
            bVar.m37830b(byteArrayOutputStream.size() + f6187fT.length);
            bVar.write(f6187fT);
            byteArrayOutputStream.writeTo(bVar);
            m37913a((Closeable) byteArrayOutputStream);
        } catch (Exception e3) {
            e = e3;
            throw new IOException("Failed to save WebP file", e);
        } catch (Throwable th3) {
            th = th3;
            m37913a((Closeable) byteArrayOutputStream);
            throw th;
        }
    }

    /* renamed from: a */
    private void m37917a(C0683a aVar, C0684b bVar, byte[] bArr, byte[] bArr2) throws IOException {
        String str;
        while (true) {
            byte[] bArr3 = new byte[4];
            if (aVar.read(bArr3) != bArr3.length) {
                StringBuilder sb = new StringBuilder();
                sb.append("Encountered invalid length while copying WebP chunks up tochunk type ");
                sb.append(new String(bArr, f6201fh));
                if (bArr2 == null) {
                    str = "";
                } else {
                    str = " or " + new String(bArr2, f6201fh);
                }
                sb.append(str);
                throw new IOException(sb.toString());
            }
            m37918a(aVar, bVar, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    /* renamed from: a */
    private void m37918a(C0683a aVar, C0684b bVar, byte[] bArr) throws IOException {
        int readInt = aVar.readInt();
        bVar.write(bArr);
        bVar.m37830b(readInt);
        if (readInt % 2 == 1) {
            readInt++;
        }
        m37909a(aVar, bVar, readInt);
    }

    /* renamed from: a */
    private void m37899a(byte[] bArr, int i) throws IOException {
        C0683a aVar = new C0683a(bArr);
        m37920a(aVar, bArr.length);
        m37893b(aVar, i);
    }

    /* renamed from: s */
    private void m37842s() {
        String b = m37888b(f5891P);
        if (b != null && m37888b(f6320x) == null) {
            this.f6328hF[0].put(f6320x, C0685c.m37815b(b));
        }
        if (m37888b(f5902a) == null) {
            this.f6328hF[0].put(f5902a, C0685c.m37825a(0L, this.f6330hH));
        }
        if (m37888b(f5955b) == null) {
            this.f6328hF[0].put(f5955b, C0685c.m37825a(0L, this.f6330hH));
        }
        if (m37888b(f6167f) == null) {
            this.f6328hF[0].put(f6167f, C0685c.m37825a(0L, this.f6330hH));
        }
        if (m37888b(f5946ar) == null) {
            this.f6328hF[1].put(f5946ar, C0685c.m37825a(0L, this.f6330hH));
        }
    }

    /* renamed from: i */
    private ByteOrder m37854i(C0683a aVar) throws IOException {
        short readShort = aVar.readShort();
        if (readShort == 18761) {
            if (f6207fn) {
                Log.d(f6206fm, "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        } else if (readShort == 19789) {
            if (f6207fn) {
                Log.d(f6206fm, "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        } else {
            throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
        }
    }

    /* renamed from: a */
    private void m37920a(C0683a aVar, int i) throws IOException {
        this.f6330hH = m37854i(aVar);
        aVar.m37837a(this.f6330hH);
        int readUnsignedShort = aVar.readUnsignedShort();
        int i2 = this.f6326hD;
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

    /* JADX WARN: Removed duplicated region for block: B:53:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m37893b(androidx.exifinterface.media.ExifInterface.C0683a r28, int r29) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1108
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.m37893b(androidx.exifinterface.media.ExifInterface$a, int):void");
    }

    /* renamed from: c */
    private void m37881c(C0683a aVar, int i) throws IOException {
        C0685c cVar = this.f6328hF[i].get(f5955b);
        C0685c cVar2 = this.f6328hF[i].get(f5902a);
        if (cVar == null || cVar2 == null) {
            C0685c cVar3 = this.f6328hF[i].get(f6313q);
            C0685c cVar4 = this.f6328hF[i].get(f6314r);
            if (cVar3 != null && cVar4 != null) {
                int c = cVar3.m37811c(this.f6330hH);
                int c2 = cVar3.m37811c(this.f6330hH);
                aVar.m37838a(c);
                byte[] bArr = new byte[c2];
                aVar.read(bArr);
                m37919a(new C0683a(bArr), c, i);
            }
        }
    }

    /* renamed from: j */
    private void m37851j(C0683a aVar) throws IOException {
        HashMap<String, C0685c> hashMap = this.f6328hF[4];
        C0685c cVar = hashMap.get(f6061d);
        if (cVar != null) {
            this.f6337hO = cVar.m37811c(this.f6330hH);
            int i = this.f6337hO;
            if (i != 1) {
                switch (i) {
                    case 6:
                        m37916a(aVar, hashMap);
                        return;
                    case 7:
                        break;
                    default:
                        return;
                }
            }
            if (m37901a((HashMap) hashMap)) {
                m37892b(aVar, hashMap);
                return;
            }
            return;
        }
        this.f6337hO = 6;
        m37916a(aVar, hashMap);
    }

    /* renamed from: a */
    private void m37916a(C0683a aVar, HashMap hashMap) throws IOException {
        C0685c cVar = (C0685c) hashMap.get(f6313q);
        C0685c cVar2 = (C0685c) hashMap.get(f6314r);
        if (cVar != null && cVar2 != null) {
            int c = cVar.m37811c(this.f6330hH);
            int c2 = cVar2.m37811c(this.f6330hH);
            if (this.f6326hD == 7) {
                c += this.f6339hQ;
            }
            int min = Math.min(c2, aVar.m37835c() - c);
            if (c > 0 && min > 0) {
                this.f6331hI = true;
                if (this.f6323hA == null && this.f6325hC == null && this.f6324hB == null) {
                    byte[] bArr = new byte[min];
                    aVar.skip(c);
                    aVar.read(bArr);
                    this.f6336hN = bArr;
                }
                this.f6334hL = c;
                this.f6335hM = min;
            }
            if (f6207fn) {
                Log.d(f6206fm, "Setting thumbnail attributes with offset: " + c + ", length: " + min);
            }
        }
    }

    /* renamed from: b */
    private void m37892b(C0683a aVar, HashMap hashMap) throws IOException {
        C0685c cVar = (C0685c) hashMap.get(f6310n);
        C0685c cVar2 = (C0685c) hashMap.get(f6312p);
        if (cVar != null && cVar2 != null) {
            long[] a = m37907a(cVar.m37822a(this.f6330hH));
            long[] a2 = m37907a(cVar2.m37822a(this.f6330hH));
            if (a == null || a.length == 0) {
                Log.w(f6206fm, "stripOffsets should not be null or have zero length.");
            } else if (a2 == null || a2.length == 0) {
                Log.w(f6206fm, "stripByteCounts should not be null or have zero length.");
            } else if (a.length != a2.length) {
                Log.w(f6206fm, "stripOffsets and stripByteCounts should have same length.");
            } else {
                long j = 0;
                for (long j2 : a2) {
                    j += j2;
                }
                byte[] bArr = new byte[(int) j];
                this.f6333hK = true;
                this.f6332hJ = true;
                this.f6331hI = true;
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < a.length; i3++) {
                    int i4 = (int) a[i3];
                    int i5 = (int) a2[i3];
                    if (i3 < a.length - 1 && i4 + i5 != a[i3 + 1]) {
                        this.f6333hK = false;
                    }
                    int i6 = i4 - i;
                    if (i6 < 0) {
                        Log.d(f6206fm, "Invalid strip offset value");
                        return;
                    }
                    long j3 = i6;
                    if (aVar.skip(j3) != j3) {
                        Log.d(f6206fm, "Failed to skip " + i6 + " bytes.");
                        return;
                    }
                    int i7 = i + i6;
                    byte[] bArr2 = new byte[i5];
                    if (aVar.read(bArr2) != i5) {
                        Log.d(f6206fm, "Failed to read " + i5 + " bytes.");
                        return;
                    }
                    i = i7 + i5;
                    System.arraycopy(bArr2, 0, bArr, i2, bArr2.length);
                    i2 += bArr2.length;
                }
                this.f6336hN = bArr;
                if (this.f6333hK) {
                    this.f6334hL = (int) a[0];
                    this.f6335hM = bArr.length;
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m37901a(HashMap hashMap) throws IOException {
        C0685c cVar;
        int c;
        C0685c cVar2 = (C0685c) hashMap.get(f6008c);
        if (cVar2 != null) {
            int[] iArr = (int[]) cVar2.m37822a(this.f6330hH);
            if (Arrays.equals(f6126eL, iArr)) {
                return true;
            }
            if (this.f6326hD == 3 && (cVar = (C0685c) hashMap.get(f6114e)) != null && (((c = cVar.m37811c(this.f6330hH)) == 1 && Arrays.equals(iArr, f6128eN)) || (c == 6 && Arrays.equals(iArr, f6126eL)))) {
                return true;
            }
        }
        if (!f6207fn) {
            return false;
        }
        Log.d(f6206fm, "Unsupported data type value");
        return false;
    }

    /* renamed from: b */
    private boolean m37886b(HashMap hashMap) throws IOException {
        C0685c cVar = (C0685c) hashMap.get(f5955b);
        C0685c cVar2 = (C0685c) hashMap.get(f5902a);
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.m37811c(this.f6330hH) <= 512 && cVar2.m37811c(this.f6330hH) <= 512;
    }

    /* renamed from: t */
    private void m37841t() throws IOException {
        m37923a(0, 5);
        m37923a(0, 4);
        m37923a(5, 4);
        C0685c cVar = this.f6328hF[1].get(f5884I);
        C0685c cVar2 = this.f6328hF[1].get(f5885J);
        if (!(cVar == null || cVar2 == null)) {
            this.f6328hF[0].put(f5902a, cVar);
            this.f6328hF[0].put(f5955b, cVar2);
        }
        if (this.f6328hF[4].isEmpty() && m37886b(this.f6328hF[5])) {
            HashMap<String, C0685c>[] hashMapArr = this.f6328hF;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap<>();
        }
        if (!m37886b(this.f6328hF[4])) {
            Log.d(f6206fm, "No image meets the size requirements of a thumbnail image.");
        }
    }

    /* renamed from: d */
    private void m37875d(C0683a aVar, int i) throws IOException {
        C0685c cVar;
        C0685c cVar2;
        C0685c cVar3 = this.f6328hF[i].get(f5967bL);
        C0685c cVar4 = this.f6328hF[i].get(f5975bT);
        C0685c cVar5 = this.f6328hF[i].get(f5973bR);
        C0685c cVar6 = this.f6328hF[i].get(f5972bQ);
        C0685c cVar7 = this.f6328hF[i].get(f5974bS);
        if (cVar3 != null) {
            if (cVar3.f6356b == 5) {
                C0687e[] eVarArr = (C0687e[]) cVar3.m37822a(this.f6330hH);
                if (eVarArr == null || eVarArr.length != 2) {
                    Log.w(f6206fm, "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                    return;
                }
                cVar2 = C0685c.m37824a(eVarArr[0], this.f6330hH);
                cVar = C0685c.m37824a(eVarArr[1], this.f6330hH);
            } else {
                int[] iArr = (int[]) cVar3.m37822a(this.f6330hH);
                if (iArr == null || iArr.length != 2) {
                    Log.w(f6206fm, "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                cVar2 = C0685c.m37826a(iArr[0], this.f6330hH);
                cVar = C0685c.m37826a(iArr[1], this.f6330hH);
            }
            this.f6328hF[i].put(f5902a, cVar2);
            this.f6328hF[i].put(f5955b, cVar);
        } else if (cVar4 == null || cVar5 == null || cVar6 == null || cVar7 == null) {
            m37881c(aVar, i);
        } else {
            int c = cVar4.m37811c(this.f6330hH);
            int c2 = cVar6.m37811c(this.f6330hH);
            int c3 = cVar7.m37811c(this.f6330hH);
            int c4 = cVar5.m37811c(this.f6330hH);
            if (c2 > c && c3 > c4) {
                C0685c a = C0685c.m37826a(c2 - c, this.f6330hH);
                C0685c a2 = C0685c.m37826a(c3 - c4, this.f6330hH);
                this.f6328hF[i].put(f5955b, a);
                this.f6328hF[i].put(f5902a, a2);
            }
        }
    }

    /* renamed from: a */
    private int m37915a(C0684b bVar) throws IOException {
        C0686d[][] dVarArr = f6200fg;
        int[] iArr = new int[dVarArr.length];
        int[] iArr2 = new int[dVarArr.length];
        for (C0686d dVar : f6234gN) {
            m37861g(dVar.f6361b);
        }
        m37861g(f6235gO.f6361b);
        m37861g(f6236gP.f6361b);
        for (int i = 0; i < f6200fg.length; i++) {
            for (Object obj : this.f6328hF[i].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.f6328hF[i].remove(entry.getKey());
                }
            }
        }
        if (!this.f6328hF[1].isEmpty()) {
            this.f6328hF[0].put(f6234gN[1].f6361b, C0685c.m37825a(0L, this.f6330hH));
        }
        if (!this.f6328hF[2].isEmpty()) {
            this.f6328hF[0].put(f6234gN[2].f6361b, C0685c.m37825a(0L, this.f6330hH));
        }
        if (!this.f6328hF[3].isEmpty()) {
            this.f6328hF[1].put(f6234gN[3].f6361b, C0685c.m37825a(0L, this.f6330hH));
        }
        if (this.f6331hI) {
            this.f6328hF[4].put(f6235gO.f6361b, C0685c.m37825a(0L, this.f6330hH));
            this.f6328hF[4].put(f6236gP.f6361b, C0685c.m37825a(this.f6335hM, this.f6330hH));
        }
        for (int i2 = 0; i2 < f6200fg.length; i2++) {
            int i3 = 0;
            for (Map.Entry<String, C0685c> entry2 : this.f6328hF[i2].entrySet()) {
                int a = entry2.getValue().m37828a();
                if (a > 4) {
                    i3 += a;
                }
            }
            iArr2[i2] = iArr2[i2] + i3;
        }
        int i4 = 8;
        for (int i5 = 0; i5 < f6200fg.length; i5++) {
            if (!this.f6328hF[i5].isEmpty()) {
                iArr[i5] = i4;
                i4 += (this.f6328hF[i5].size() * 12) + 2 + 4 + iArr2[i5];
            }
        }
        if (this.f6331hI) {
            this.f6328hF[4].put(f6235gO.f6361b, C0685c.m37825a(i4, this.f6330hH));
            this.f6334hL = i4;
            i4 += this.f6335hM;
        }
        if (this.f6326hD == 4) {
            i4 += 8;
        }
        if (f6207fn) {
            for (int i6 = 0; i6 < f6200fg.length; i6++) {
                Log.d(f6206fm, String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i6), Integer.valueOf(iArr[i6]), Integer.valueOf(this.f6328hF[i6].size()), Integer.valueOf(iArr2[i6]), Integer.valueOf(i4)));
            }
        }
        if (!this.f6328hF[1].isEmpty()) {
            this.f6328hF[0].put(f6234gN[1].f6361b, C0685c.m37825a(iArr[1], this.f6330hH));
        }
        if (!this.f6328hF[2].isEmpty()) {
            this.f6328hF[0].put(f6234gN[2].f6361b, C0685c.m37825a(iArr[2], this.f6330hH));
        }
        if (!this.f6328hF[3].isEmpty()) {
            this.f6328hF[1].put(f6234gN[3].f6361b, C0685c.m37825a(iArr[3], this.f6330hH));
        }
        int i7 = this.f6326hD;
        if (i7 != 4) {
            switch (i7) {
                case 13:
                    bVar.m37830b(i4);
                    bVar.write(f6181fN);
                    break;
                case 14:
                    bVar.write(f6189fV);
                    bVar.m37830b(i4);
                    break;
            }
        } else {
            bVar.m37829c(i4);
            bVar.write(f6202fi);
        }
        bVar.m37831a(this.f6330hH == ByteOrder.BIG_ENDIAN ? f6139eY : f6138eX);
        bVar.m37832a(this.f6330hH);
        bVar.m37829c(42);
        bVar.m37833a(8L);
        for (int i8 = 0; i8 < f6200fg.length; i8++) {
            if (!this.f6328hF[i8].isEmpty()) {
                bVar.m37829c(this.f6328hF[i8].size());
                int size = iArr[i8] + 2 + (this.f6328hF[i8].size() * 12) + 4;
                for (Map.Entry<String, C0685c> entry3 : this.f6328hF[i8].entrySet()) {
                    int i9 = f6238gR[i8].get(entry3.getKey()).f6360a;
                    C0685c value = entry3.getValue();
                    int a2 = value.m37828a();
                    bVar.m37829c(i9);
                    bVar.m37829c(value.f6356b);
                    bVar.m37830b(value.f6357c);
                    if (a2 > 4) {
                        bVar.m37833a(size);
                        size += a2;
                    } else {
                        bVar.write(value.f6359e);
                        if (a2 < 4) {
                            while (a2 < 4) {
                                bVar.m37834a(0);
                                a2++;
                            }
                        }
                    }
                }
                if (i8 != 0 || this.f6328hF[4].isEmpty()) {
                    bVar.m37833a(0L);
                } else {
                    bVar.m37833a(iArr[4]);
                }
                for (Map.Entry<String, C0685c> entry4 : this.f6328hF[i8].entrySet()) {
                    C0685c value2 = entry4.getValue();
                    if (value2.f6359e.length > 4) {
                        bVar.write(value2.f6359e, 0, value2.f6359e.length);
                    }
                }
            }
        }
        if (this.f6331hI) {
            bVar.write(m37855i());
        }
        if (this.f6326hD == 14 && i4 % 2 == 1) {
            bVar.m37834a(0);
        }
        bVar.m37832a(ByteOrder.BIG_ENDIAN);
        return i4;
    }

    /* renamed from: i */
    private static Pair<Integer, Integer> m37853i(String str) {
        if (str.contains(",")) {
            String[] split = str.split(",", -1);
            Pair<Integer, Integer> i = m37853i(split[0]);
            if (((Integer) i.first).intValue() == 2) {
                return i;
            }
            for (int i2 = 1; i2 < split.length; i2++) {
                Pair<Integer, Integer> i3 = m37853i(split[i2]);
                int intValue = (((Integer) i3.first).equals(i.first) || ((Integer) i3.second).equals(i.first)) ? ((Integer) i.first).intValue() : -1;
                int intValue2 = (((Integer) i.second).intValue() == -1 || (!((Integer) i3.first).equals(i.second) && !((Integer) i3.second).equals(i.second))) ? -1 : ((Integer) i.second).intValue();
                if (intValue == -1 && intValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (intValue == -1) {
                    i = new Pair<>(Integer.valueOf(intValue2), -1);
                } else if (intValue2 == -1) {
                    i = new Pair<>(Integer.valueOf(intValue), -1);
                }
            }
            return i;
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
    public static class C0683a extends InputStream implements DataInput {

        /* renamed from: c */
        private static final ByteOrder f6347c = ByteOrder.LITTLE_ENDIAN;

        /* renamed from: d */
        private static final ByteOrder f6348d = ByteOrder.BIG_ENDIAN;

        /* renamed from: a */
        final int f6349a;

        /* renamed from: b */
        int f6350b;

        /* renamed from: e */
        private DataInputStream f6351e;

        /* renamed from: f */
        private ByteOrder f6352f;

        public C0683a(InputStream inputStream) throws IOException {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        C0683a(InputStream inputStream, ByteOrder byteOrder) throws IOException {
            this.f6352f = ByteOrder.BIG_ENDIAN;
            this.f6351e = new DataInputStream(inputStream);
            this.f6349a = this.f6351e.available();
            this.f6350b = 0;
            this.f6351e.mark(this.f6349a);
            this.f6352f = byteOrder;
        }

        public C0683a(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr));
        }

        /* renamed from: a */
        public void m37837a(ByteOrder byteOrder) {
            this.f6352f = byteOrder;
        }

        /* renamed from: a */
        public void m37838a(long j) throws IOException {
            int i = this.f6350b;
            if (i > j) {
                this.f6350b = 0;
                this.f6351e.reset();
                this.f6351e.mark(this.f6349a);
            } else {
                j -= i;
            }
            int i2 = (int) j;
            if (skipBytes(i2) != i2) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        /* renamed from: a */
        public int m37839a() {
            return this.f6350b;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.f6351e.available();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.f6350b++;
            return this.f6351e.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int read = this.f6351e.read(bArr, i, i2);
            this.f6350b += read;
            return read;
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.f6350b++;
            return this.f6351e.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            Log.d(ExifInterface.f6206fm, "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.f6350b++;
            return this.f6351e.readBoolean();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.f6350b += 2;
            return this.f6351e.readChar();
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.f6350b += 2;
            return this.f6351e.readUTF();
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) throws IOException {
            this.f6350b += i2;
            if (this.f6350b > this.f6349a) {
                throw new EOFException();
            } else if (this.f6351e.read(bArr, i, i2) != i2) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f6350b += bArr.length;
            if (this.f6350b > this.f6349a) {
                throw new EOFException();
            } else if (this.f6351e.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f6350b++;
            if (this.f6350b <= this.f6349a) {
                int read = this.f6351e.read();
                if (read >= 0) {
                    return (byte) read;
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.f6350b += 2;
            if (this.f6350b <= this.f6349a) {
                int read = this.f6351e.read();
                int read2 = this.f6351e.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.f6352f;
                    if (byteOrder == f6347c) {
                        return (short) ((read2 << 8) + read);
                    }
                    if (byteOrder == f6348d) {
                        return (short) ((read << 8) + read2);
                    }
                    throw new IOException("Invalid byte order: " + this.f6352f);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f6350b += 4;
            if (this.f6350b <= this.f6349a) {
                int read = this.f6351e.read();
                int read2 = this.f6351e.read();
                int read3 = this.f6351e.read();
                int read4 = this.f6351e.read();
                if ((read | read2 | read3 | read4) >= 0) {
                    ByteOrder byteOrder = this.f6352f;
                    if (byteOrder == f6347c) {
                        return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                    }
                    if (byteOrder == f6348d) {
                        return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
                    }
                    throw new IOException("Invalid byte order: " + this.f6352f);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) throws IOException {
            int min = Math.min(i, this.f6349a - this.f6350b);
            int i2 = 0;
            while (i2 < min) {
                i2 += this.f6351e.skipBytes(min - i2);
            }
            this.f6350b += i2;
            return i2;
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f6350b += 2;
            if (this.f6350b <= this.f6349a) {
                int read = this.f6351e.read();
                int read2 = this.f6351e.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.f6352f;
                    if (byteOrder == f6347c) {
                        return (read2 << 8) + read;
                    }
                    if (byteOrder == f6348d) {
                        return (read << 8) + read2;
                    }
                    throw new IOException("Invalid byte order: " + this.f6352f);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        /* renamed from: b */
        public long m37836b() throws IOException {
            return readInt() & 4294967295L;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f6350b += 8;
            if (this.f6350b <= this.f6349a) {
                int read = this.f6351e.read();
                int read2 = this.f6351e.read();
                int read3 = this.f6351e.read();
                int read4 = this.f6351e.read();
                int read5 = this.f6351e.read();
                int read6 = this.f6351e.read();
                int read7 = this.f6351e.read();
                int read8 = this.f6351e.read();
                if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
                    ByteOrder byteOrder = this.f6352f;
                    if (byteOrder == f6347c) {
                        return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                    }
                    if (byteOrder == f6348d) {
                        return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
                    }
                    throw new IOException("Invalid byte order: " + this.f6352f);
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

        @Override // java.io.InputStream
        public synchronized void mark(int i) {
            this.f6351e.mark(i);
        }

        /* renamed from: c */
        public int m37835c() {
            return this.f6349a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.exifinterface.media.ExifInterface$b */
    /* loaded from: classes.dex */
    public static class C0684b extends FilterOutputStream {

        /* renamed from: a */
        final OutputStream f6353a;

        /* renamed from: b */
        private ByteOrder f6354b;

        public C0684b(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f6353a = outputStream;
            this.f6354b = byteOrder;
        }

        /* renamed from: a */
        public void m37832a(ByteOrder byteOrder) {
            this.f6354b = byteOrder;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f6353a.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.f6353a.write(bArr, i, i2);
        }

        /* renamed from: a */
        public void m37834a(int i) throws IOException {
            this.f6353a.write(i);
        }

        /* renamed from: a */
        public void m37831a(short s) throws IOException {
            if (this.f6354b == ByteOrder.LITTLE_ENDIAN) {
                this.f6353a.write((s >>> 0) & 255);
                this.f6353a.write((s >>> 8) & 255);
            } else if (this.f6354b == ByteOrder.BIG_ENDIAN) {
                this.f6353a.write((s >>> 8) & 255);
                this.f6353a.write((s >>> 0) & 255);
            }
        }

        /* renamed from: b */
        public void m37830b(int i) throws IOException {
            if (this.f6354b == ByteOrder.LITTLE_ENDIAN) {
                this.f6353a.write((i >>> 0) & 255);
                this.f6353a.write((i >>> 8) & 255);
                this.f6353a.write((i >>> 16) & 255);
                this.f6353a.write((i >>> 24) & 255);
            } else if (this.f6354b == ByteOrder.BIG_ENDIAN) {
                this.f6353a.write((i >>> 24) & 255);
                this.f6353a.write((i >>> 16) & 255);
                this.f6353a.write((i >>> 8) & 255);
                this.f6353a.write((i >>> 0) & 255);
            }
        }

        /* renamed from: c */
        public void m37829c(int i) throws IOException {
            m37831a((short) i);
        }

        /* renamed from: a */
        public void m37833a(long j) throws IOException {
            m37830b((int) j);
        }
    }

    /* renamed from: a */
    private void m37923a(int i, int i2) throws IOException {
        if (!this.f6328hF[i].isEmpty() && !this.f6328hF[i2].isEmpty()) {
            C0685c cVar = this.f6328hF[i].get(f5955b);
            C0685c cVar2 = this.f6328hF[i].get(f5902a);
            C0685c cVar3 = this.f6328hF[i2].get(f5955b);
            C0685c cVar4 = this.f6328hF[i2].get(f5902a);
            if (cVar == null || cVar2 == null) {
                if (f6207fn) {
                    Log.d(f6206fm, "First image does not contain valid size information");
                }
            } else if (cVar3 != null && cVar4 != null) {
                int c = cVar.m37811c(this.f6330hH);
                int c2 = cVar2.m37811c(this.f6330hH);
                int c3 = cVar3.m37811c(this.f6330hH);
                int c4 = cVar4.m37811c(this.f6330hH);
                if (c < c3 && c2 < c4) {
                    HashMap<String, C0685c>[] hashMapArr = this.f6328hF;
                    HashMap<String, C0685c> hashMap = hashMapArr[i];
                    hashMapArr[i] = hashMapArr[i2];
                    hashMapArr[i2] = hashMap;
                }
            } else if (f6207fn) {
                Log.d(f6206fm, "Second image does not contain valid size information");
            }
        } else if (f6207fn) {
            Log.d(f6206fm, "Cannot perform swap since only one image data exists");
        }
    }

    /* renamed from: a */
    private static void m37913a(Closeable closeable) {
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
    private static void m37890b(FileDescriptor fileDescriptor) {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                Os.close(fileDescriptor);
            } catch (Exception unused) {
                Log.e(f6206fm, "Error closing fd.");
            }
        } else {
            Log.e(f6206fm, "closeFileDescriptor is called in API < 21, which must be wrong.");
        }
    }

    /* renamed from: d */
    private static int m37874d(InputStream inputStream, OutputStream outputStream) throws IOException {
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
    private static void m37909a(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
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

    /* renamed from: a */
    private static long[] m37907a(Object obj) {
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
    private static boolean m37898a(byte[] bArr, byte[] bArr2) {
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

    /* renamed from: h */
    private static String m37856h(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            sb.append(String.format("%02x", Byte.valueOf(bArr[i])));
        }
        return sb.toString();
    }

    /* renamed from: u */
    private boolean m37840u() {
        int i = this.f6326hD;
        return i == 4 || i == 13 || i == 14;
    }
}
