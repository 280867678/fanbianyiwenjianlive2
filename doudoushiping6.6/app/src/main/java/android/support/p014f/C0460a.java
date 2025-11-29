package android.support.p014f;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.RestrictTo;
import android.support.p019v4.view.InputDeviceCompat;
import android.util.Log;
import android.util.Pair;
import com.fasterxml.jackson.core.C4781d;
import com.google.android.exoplayer2.C6011c;
import com.tencent.smtt.sdk.TbsListener;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.commonsdk.proguard.C16075n;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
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
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p477jc.cameralibrary.JCameraView;

/* renamed from: android.support.f.a */
/* loaded from: classes3.dex */
public class C0460a {

    /* renamed from: H */
    public static final String f1637H = "Gamma";
    @Deprecated

    /* renamed from: Y */
    public static final String f1654Y = "ISOSpeedRatings";

    /* renamed from: aQ */
    public static final String f1673aQ = "CameraOwnerName";

    /* renamed from: aR */
    public static final String f1674aR = "BodySerialNumber";

    /* renamed from: aS */
    public static final String f1675aS = "LensSpecification";

    /* renamed from: aT */
    public static final String f1676aT = "LensMake";

    /* renamed from: aU */
    public static final String f1677aU = "LensModel";

    /* renamed from: aV */
    public static final String f1678aV = "LensSerialNumber";

    /* renamed from: ab */
    public static final String f1684ab = "SensitivityType";

    /* renamed from: ac */
    public static final String f1685ac = "StandardOutputSensitivity";

    /* renamed from: ad */
    public static final String f1686ad = "RecommendedExposureIndex";

    /* renamed from: ae */
    public static final String f1687ae = "ISOSpeed";

    /* renamed from: af */
    public static final String f1688af = "ISOSpeedLatitudeyyy";

    /* renamed from: ag */
    public static final String f1689ag = "ISOSpeedLatitudezzz";

    /* renamed from: bB */
    public static final String f1711bB = "GPSHPositioningError";

    /* renamed from: bT */
    public static final int f1729bT = 0;

    /* renamed from: bU */
    public static final int f1730bU = 1;

    /* renamed from: bV */
    public static final int f1731bV = 2;

    /* renamed from: bW */
    public static final int f1732bW = 3;

    /* renamed from: bX */
    public static final int f1733bX = 4;

    /* renamed from: bY */
    public static final int f1734bY = 5;

    /* renamed from: bZ */
    public static final int f1735bZ = 6;

    /* renamed from: cA */
    public static final short f1763cA = 7;

    /* renamed from: cB */
    public static final short f1764cB = 0;

    /* renamed from: cC */
    public static final short f1765cC = 1;

    /* renamed from: cD */
    public static final short f1766cD = 2;

    /* renamed from: cE */
    public static final short f1767cE = 3;

    /* renamed from: cF */
    public static final short f1768cF = 4;

    /* renamed from: cG */
    public static final short f1769cG = 5;

    /* renamed from: cH */
    public static final short f1770cH = 6;

    /* renamed from: cI */
    public static final short f1771cI = 255;

    /* renamed from: cJ */
    public static final short f1772cJ = 0;

    /* renamed from: cK */
    public static final short f1773cK = 1;

    /* renamed from: cL */
    public static final short f1774cL = 2;

    /* renamed from: cM */
    public static final short f1775cM = 3;

    /* renamed from: cN */
    public static final short f1776cN = 4;

    /* renamed from: cO */
    public static final short f1777cO = 9;

    /* renamed from: cP */
    public static final short f1778cP = 10;

    /* renamed from: cQ */
    public static final short f1779cQ = 11;

    /* renamed from: cR */
    public static final short f1780cR = 12;

    /* renamed from: cS */
    public static final short f1781cS = 13;

    /* renamed from: cT */
    public static final short f1782cT = 14;

    /* renamed from: cU */
    public static final short f1783cU = 15;

    /* renamed from: cV */
    public static final short f1784cV = 16;

    /* renamed from: cW */
    public static final short f1785cW = 17;

    /* renamed from: cX */
    public static final short f1786cX = 18;

    /* renamed from: cY */
    public static final short f1787cY = 19;

    /* renamed from: cZ */
    public static final short f1788cZ = 20;

    /* renamed from: ca */
    public static final int f1789ca = 7;

    /* renamed from: cb */
    public static final int f1790cb = 8;

    /* renamed from: cc */
    public static final short f1791cc = 1;

    /* renamed from: cd */
    public static final short f1792cd = 2;

    /* renamed from: ce */
    public static final short f1793ce = 1;

    /* renamed from: cf */
    public static final short f1794cf = 2;

    /* renamed from: cg */
    public static final short f1795cg = 2;

    /* renamed from: ch */
    public static final short f1796ch = 3;

    /* renamed from: ci */
    public static final int f1797ci = 1;

    /* renamed from: cj */
    public static final int f1798cj = 65535;

    /* renamed from: ck */
    public static final short f1799ck = 0;

    /* renamed from: cl */
    public static final short f1800cl = 1;

    /* renamed from: cm */
    public static final short f1801cm = 2;

    /* renamed from: cn */
    public static final short f1802cn = 3;

    /* renamed from: co */
    public static final short f1803co = 4;

    /* renamed from: cp */
    public static final short f1804cp = 5;

    /* renamed from: cq */
    public static final short f1805cq = 6;

    /* renamed from: cr */
    public static final short f1806cr = 7;

    /* renamed from: cs */
    public static final short f1807cs = 8;

    /* renamed from: ct */
    public static final short f1808ct = 0;

    /* renamed from: cu */
    public static final short f1809cu = 1;

    /* renamed from: cv */
    public static final short f1810cv = 2;

    /* renamed from: cw */
    public static final short f1811cw = 3;

    /* renamed from: cx */
    public static final short f1812cx = 4;

    /* renamed from: cy */
    public static final short f1813cy = 5;

    /* renamed from: cz */
    public static final short f1814cz = 6;

    /* renamed from: dA */
    public static final short f1816dA = 1;

    /* renamed from: dB */
    public static final short f1817dB = 0;

    /* renamed from: dC */
    public static final short f1818dC = 1;

    /* renamed from: dD */
    public static final short f1819dD = 2;
    @Deprecated

    /* renamed from: dE */
    public static final int f1820dE = 0;
    @Deprecated

    /* renamed from: dF */
    public static final int f1821dF = 1;

    /* renamed from: dG */
    public static final short f1822dG = 0;

    /* renamed from: dH */
    public static final short f1823dH = 1;

    /* renamed from: dI */
    public static final short f1824dI = 0;

    /* renamed from: dJ */
    public static final short f1825dJ = 1;

    /* renamed from: dK */
    public static final short f1826dK = 2;

    /* renamed from: dL */
    public static final short f1827dL = 3;

    /* renamed from: dM */
    public static final short f1828dM = 0;

    /* renamed from: dN */
    public static final short f1829dN = 1;

    /* renamed from: dO */
    public static final short f1830dO = 2;

    /* renamed from: dP */
    public static final short f1831dP = 3;

    /* renamed from: dQ */
    public static final short f1832dQ = 4;

    /* renamed from: dR */
    public static final short f1833dR = 0;

    /* renamed from: dS */
    public static final short f1834dS = 1;

    /* renamed from: dT */
    public static final short f1835dT = 2;

    /* renamed from: dU */
    public static final short f1836dU = 0;

    /* renamed from: dV */
    public static final short f1837dV = 0;

    /* renamed from: dW */
    public static final short f1838dW = 0;

    /* renamed from: dX */
    public static final short f1839dX = 0;

    /* renamed from: dY */
    public static final short f1840dY = 1;

    /* renamed from: dZ */
    public static final short f1841dZ = 2;

    /* renamed from: da */
    public static final short f1842da = 21;

    /* renamed from: db */
    public static final short f1843db = 22;

    /* renamed from: dc */
    public static final short f1844dc = 23;

    /* renamed from: dd */
    public static final short f1845dd = 24;

    /* renamed from: de */
    public static final short f1846de = 255;

    /* renamed from: df */
    public static final short f1847df = 1;

    /* renamed from: dg */
    public static final short f1848dg = 4;

    /* renamed from: dh */
    public static final short f1849dh = 6;

    /* renamed from: di */
    public static final short f1850di = 8;

    /* renamed from: dj */
    public static final short f1851dj = 16;

    /* renamed from: dk */
    public static final short f1852dk = 24;

    /* renamed from: dl */
    public static final short f1853dl = 32;

    /* renamed from: dm */
    public static final short f1854dm = 64;

    /* renamed from: dn */
    public static final short f1855dn = 1;

    /* renamed from: do */
    public static final short f1856do = 2;

    /* renamed from: dp */
    public static final short f1857dp = 3;

    /* renamed from: dq */
    public static final short f1858dq = 4;

    /* renamed from: dr */
    public static final short f1859dr = 5;

    /* renamed from: ds */
    public static final short f1860ds = 7;

    /* renamed from: dt */
    public static final short f1861dt = 8;

    /* renamed from: du */
    public static final short f1862du = 0;

    /* renamed from: dv */
    public static final short f1863dv = 1;

    /* renamed from: dw */
    public static final short f1864dw = 2;

    /* renamed from: dx */
    public static final short f1865dx = 3;

    /* renamed from: dy */
    public static final short f1866dy = 1;

    /* renamed from: dz */
    public static final short f1867dz = 0;

    /* renamed from: eA */
    public static final int f1869eA = 6;

    /* renamed from: eB */
    public static final int f1870eB = 7;

    /* renamed from: eC */
    public static final int f1871eC = 8;

    /* renamed from: eD */
    public static final int f1872eD = 32773;

    /* renamed from: eE */
    public static final int f1873eE = 34892;

    /* renamed from: eI */
    public static final int f1877eI = 0;

    /* renamed from: eJ */
    public static final int f1878eJ = 1;

    /* renamed from: eK */
    public static final int f1879eK = 2;

    /* renamed from: eL */
    public static final int f1880eL = 6;

    /* renamed from: eM */
    public static final int f1881eM = 0;

    /* renamed from: eN */
    public static final int f1882eN = 1;

    /* renamed from: eP */
    static final short f1884eP = 18761;

    /* renamed from: eQ */
    static final short f1885eQ = 19789;

    /* renamed from: eR */
    static final byte f1886eR = 42;

    /* renamed from: eU */
    static final int f1889eU = 0;

    /* renamed from: eV */
    static final int f1890eV = 4;

    /* renamed from: eW */
    static final int f1891eW = 5;

    /* renamed from: eX */
    static final C0465d[][] f1892eX;

    /* renamed from: eZ */
    static final byte f1894eZ = -1;

    /* renamed from: ea */
    public static final short f1895ea = 0;

    /* renamed from: eb */
    public static final short f1896eb = 1;

    /* renamed from: ec */
    public static final short f1897ec = 2;

    /* renamed from: ed */
    public static final short f1898ed = 3;

    /* renamed from: ee */
    public static final String f1899ee = "N";

    /* renamed from: ef */
    public static final String f1900ef = "S";

    /* renamed from: eg */
    public static final String f1901eg = "E";

    /* renamed from: eh */
    public static final String f1902eh = "W";

    /* renamed from: ei */
    public static final short f1903ei = 0;

    /* renamed from: ej */
    public static final short f1904ej = 1;

    /* renamed from: ek */
    public static final String f1905ek = "A";

    /* renamed from: el */
    public static final String f1906el = "V";

    /* renamed from: em */
    public static final String f1907em = "2";

    /* renamed from: en */
    public static final String f1908en = "3";

    /* renamed from: eo */
    public static final String f1909eo = "K";

    /* renamed from: ep */
    public static final String f1910ep = "M";

    /* renamed from: eq */
    public static final String f1911eq = "N";

    /* renamed from: er */
    public static final String f1912er = "T";

    /* renamed from: es */
    public static final String f1913es = "M";

    /* renamed from: et */
    public static final String f1914et = "K";

    /* renamed from: eu */
    public static final String f1915eu = "M";

    /* renamed from: ev */
    public static final String f1916ev = "N";

    /* renamed from: ew */
    public static final short f1917ew = 0;

    /* renamed from: ex */
    public static final short f1918ex = 1;

    /* renamed from: ey */
    public static final int f1919ey = 1;

    /* renamed from: ez */
    public static final int f1920ez = 2;

    /* renamed from: fA */
    private static final int f1922fA = 8;

    /* renamed from: fB */
    private static final int f1923fB = 12;

    /* renamed from: fC */
    private static final short f1924fC = 85;

    /* renamed from: fD */
    private static final String f1925fD = "PENTAX";

    /* renamed from: fE */
    private static final int f1926fE = 6;

    /* renamed from: fG */
    private static final int f1928fG = 8;

    /* renamed from: fH */
    private static final int f1929fH = 1;

    /* renamed from: fI */
    private static final int f1930fI = 2;

    /* renamed from: fJ */
    private static final int f1931fJ = 3;

    /* renamed from: fK */
    private static final int f1932fK = 4;

    /* renamed from: fL */
    private static final int f1933fL = 5;

    /* renamed from: fM */
    private static final int f1934fM = 6;

    /* renamed from: fN */
    private static final int f1935fN = 7;

    /* renamed from: fO */
    private static final int f1936fO = 8;

    /* renamed from: fP */
    private static final int f1937fP = 9;

    /* renamed from: fQ */
    private static final int f1938fQ = 10;

    /* renamed from: fR */
    private static final int f1939fR = 11;

    /* renamed from: fS */
    private static final int f1940fS = 12;

    /* renamed from: fT */
    private static final int f1941fT = 13;

    /* renamed from: fa */
    static final byte f1948fa = -31;

    /* renamed from: fb */
    static final byte f1949fb = -39;

    /* renamed from: fc */
    private static final String f1950fc = "ExifInterface";

    /* renamed from: fd */
    private static final boolean f1951fd = false;

    /* renamed from: fk */
    private static final String f1958fk = "HasThumbnail";

    /* renamed from: fl */
    private static final String f1959fl = "ThumbnailOffset";

    /* renamed from: fm */
    private static final String f1960fm = "ThumbnailLength";

    /* renamed from: fn */
    private static final String f1961fn = "ThumbnailData";

    /* renamed from: fo */
    private static final int f1962fo = 512;

    /* renamed from: fr */
    private static final int f1965fr = 5000;

    /* renamed from: fs */
    private static final String f1966fs = "FUJIFILMCCD-RAW";

    /* renamed from: ft */
    private static final int f1967ft = 84;

    /* renamed from: fu */
    private static final int f1968fu = 160;

    /* renamed from: fv */
    private static final int f1969fv = 4;

    /* renamed from: fw */
    private static final short f1970fw = 20306;

    /* renamed from: fx */
    private static final short f1971fx = 21330;

    /* renamed from: gA */
    private static final byte f1975gA = -58;

    /* renamed from: gB */
    private static final byte f1976gB = -57;

    /* renamed from: gC */
    private static final byte f1977gC = -55;

    /* renamed from: gD */
    private static final byte f1978gD = -54;

    /* renamed from: gE */
    private static final byte f1979gE = -53;

    /* renamed from: gF */
    private static final byte f1980gF = -51;

    /* renamed from: gG */
    private static final byte f1981gG = -50;

    /* renamed from: gH */
    private static final byte f1982gH = -49;

    /* renamed from: gI */
    private static final byte f1983gI = -38;

    /* renamed from: gJ */
    private static final byte f1984gJ = -2;

    /* renamed from: gK */
    private static final int f1985gK = 0;

    /* renamed from: gL */
    private static final int f1986gL = 1;

    /* renamed from: gM */
    private static final int f1987gM = 2;

    /* renamed from: gN */
    private static final int f1988gN = 3;

    /* renamed from: gO */
    private static final int f1989gO = 4;

    /* renamed from: gP */
    private static final int f1990gP = 5;

    /* renamed from: gQ */
    private static final int f1991gQ = 6;

    /* renamed from: gR */
    private static final int f1992gR = 7;

    /* renamed from: gS */
    private static final int f1993gS = 8;

    /* renamed from: gT */
    private static final int f1994gT = 9;

    /* renamed from: gU */
    private static final int f1995gU = 10;

    /* renamed from: gV */
    private static final int f1996gV = 11;

    /* renamed from: gf */
    private static final int f2002gf = 1;

    /* renamed from: gg */
    private static final int f2003gg = 2;

    /* renamed from: gh */
    private static final int f2004gh = 3;

    /* renamed from: gi */
    private static final int f2005gi = 6;

    /* renamed from: gj */
    private static final int f2006gj = 7;

    /* renamed from: gk */
    private static final int f2007gk = 8;

    /* renamed from: gl */
    private static final int f2008gl = 9;

    /* renamed from: gp */
    private static final HashMap<Integer, C0465d>[] f2012gp;

    /* renamed from: gq */
    private static final HashMap<String, C0465d>[] f2013gq;

    /* renamed from: gv */
    private static final byte f2018gv = -64;

    /* renamed from: gw */
    private static final byte f2019gw = -63;

    /* renamed from: gx */
    private static final byte f2020gx = -62;

    /* renamed from: gy */
    private static final byte f2021gy = -61;

    /* renamed from: gz */
    private static final byte f2022gz = -59;

    /* renamed from: hm */
    private static final Pattern f2024hm;

    /* renamed from: hn */
    private static final Pattern f2025hn;

    /* renamed from: gW */
    private final String f2044gW;

    /* renamed from: gX */
    private final AssetManager.AssetInputStream f2045gX;

    /* renamed from: gY */
    private int f2046gY;

    /* renamed from: gZ */
    private final HashMap<String, C0464c>[] f2047gZ;

    /* renamed from: ha */
    private ByteOrder f2048ha;

    /* renamed from: hb */
    private boolean f2049hb;

    /* renamed from: hc */
    private int f2050hc;

    /* renamed from: hd */
    private int f2051hd;

    /* renamed from: he */
    private byte[] f2052he;

    /* renamed from: hf */
    private int f2053hf;

    /* renamed from: hg */
    private int f2054hg;

    /* renamed from: hh */
    private int f2055hh;

    /* renamed from: hi */
    private int f2056hi;

    /* renamed from: hj */
    private int f2057hj;

    /* renamed from: hk */
    private int f2058hk;

    /* renamed from: hl */
    private boolean f2059hl;

    /* renamed from: fp */
    private static final List<Integer> f1963fp = Arrays.asList(1, 6, 3, 8);

    /* renamed from: fq */
    private static final List<Integer> f1964fq = Arrays.asList(2, 7, 4, 5);

    /* renamed from: eF */
    public static final int[] f1874eF = {8, 8, 8};

    /* renamed from: eG */
    public static final int[] f1875eG = {4};

    /* renamed from: eH */
    public static final int[] f1876eH = {8};

    /* renamed from: gu */
    private static final byte f2017gu = -40;

    /* renamed from: eO */
    static final byte[] f1883eO = {-1, f2017gu, -1};

    /* renamed from: fy */
    private static final byte[] f1972fy = {79, 76, 89, 77, 80, 0};

    /* renamed from: fz */
    private static final byte[] f1973fz = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: eS */
    static final String[] f1887eS = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE"};

    /* renamed from: eT */
    static final int[] f1888eT = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: fU */
    private static final byte[] f1942fU = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: bR */
    public static final String f1727bR = "NewSubfileType";

    /* renamed from: bS */
    public static final String f1728bS = "SubfileType";

    /* renamed from: a */
    public static final String f1656a = "ImageWidth";

    /* renamed from: b */
    public static final String f1709b = "ImageLength";

    /* renamed from: c */
    public static final String f1762c = "BitsPerSample";

    /* renamed from: d */
    public static final String f1815d = "Compression";

    /* renamed from: e */
    public static final String f1868e = "PhotometricInterpretation";

    /* renamed from: y */
    public static final String f2042y = "ImageDescription";

    /* renamed from: z */
    public static final String f2043z = "Make";

    /* renamed from: A */
    public static final String f1630A = "Model";

    /* renamed from: n */
    public static final String f2031n = "StripOffsets";

    /* renamed from: f */
    public static final String f1921f = "Orientation";

    /* renamed from: g */
    public static final String f1974g = "SamplesPerPixel";

    /* renamed from: o */
    public static final String f2032o = "RowsPerStrip";

    /* renamed from: p */
    public static final String f2033p = "StripByteCounts";

    /* renamed from: k */
    public static final String f2028k = "XResolution";

    /* renamed from: l */
    public static final String f2029l = "YResolution";

    /* renamed from: h */
    public static final String f2023h = "PlanarConfiguration";

    /* renamed from: m */
    public static final String f2030m = "ResolutionUnit";

    /* renamed from: s */
    public static final String f2036s = "TransferFunction";

    /* renamed from: B */
    public static final String f1631B = "Software";

    /* renamed from: x */
    public static final String f2041x = "DateTime";

    /* renamed from: C */
    public static final String f1632C = "Artist";

    /* renamed from: t */
    public static final String f2037t = "WhitePoint";

    /* renamed from: u */
    public static final String f2038u = "PrimaryChromaticities";

    /* renamed from: fh */
    private static final String f1955fh = "SubIFDPointer";

    /* renamed from: q */
    public static final String f2034q = "JPEGInterchangeFormat";

    /* renamed from: r */
    public static final String f2035r = "JPEGInterchangeFormatLength";

    /* renamed from: v */
    public static final String f2039v = "YCbCrCoefficients";

    /* renamed from: i */
    public static final String f2026i = "YCbCrSubSampling";

    /* renamed from: j */
    public static final String f2027j = "YCbCrPositioning";

    /* renamed from: w */
    public static final String f2040w = "ReferenceBlackWhite";

    /* renamed from: D */
    public static final String f1633D = "Copyright";

    /* renamed from: fe */
    private static final String f1952fe = "ExifIFDPointer";

    /* renamed from: ff */
    private static final String f1953ff = "GPSInfoIFDPointer";

    /* renamed from: bO */
    public static final String f1724bO = "SensorTopBorder";

    /* renamed from: bM */
    public static final String f1722bM = "SensorLeftBorder";

    /* renamed from: bL */
    public static final String f1721bL = "SensorBottomBorder";

    /* renamed from: bN */
    public static final String f1723bN = "SensorRightBorder";

    /* renamed from: bP */
    public static final String f1725bP = "ISO";

    /* renamed from: bQ */
    public static final String f1726bQ = "JpgFromRaw";

    /* renamed from: fV */
    private static final C0465d[] f1943fV = {new C0465d(f1727bR, 254, 4), new C0465d(f1728bS, 255, 4), new C0465d(f1656a, 256, 3, 4), new C0465d(f1709b, 257, 3, 4), new C0465d(f1762c, (int) JCameraView.BUTTON_STATE_ONLY_RECORDER, 3), new C0465d(f1815d, (int) JCameraView.BUTTON_STATE_BOTH, 3), new C0465d(f1868e, 262, 3), new C0465d(f2042y, 270, 2), new C0465d(f2043z, 271, 2), new C0465d(f1630A, 272, 2), new C0465d(f2031n, 273, 3, 4), new C0465d(f1921f, 274, 3), new C0465d(f1974g, (int) ConstantUtils.PK_TYPE_FAIL, 3), new C0465d(f2032o, ConstantUtils.PK_TYPE_INVITE, 3, 4), new C0465d(f2033p, ConstantUtils.PK_TYPE_PK_PREPARE, 3, 4), new C0465d(f2028k, 282, 5), new C0465d(f2029l, 283, 5), new C0465d(f2023h, 284, 3), new C0465d(f2030m, 296, 3), new C0465d(f2036s, 301, 3), new C0465d(f1631B, 305, 2), new C0465d(f2041x, (int) TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, 2), new C0465d(f1632C, 315, 2), new C0465d(f2037t, (int) TbsListener.ErrorCode.ERROR_QBSDK_INIT_ISSUPPORT, 5), new C0465d(f2038u, (int) TbsListener.ErrorCode.ERROR_QBSDK_INIT_CANLOADX5, 5), new C0465d(f1955fh, (int) TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, 4), new C0465d(f2034q, (int) InputDeviceCompat.SOURCE_DPAD, 4), new C0465d(f2035r, 514, 4), new C0465d(f2039v, 529, 5), new C0465d(f2026i, 530, 3), new C0465d(f2027j, 531, 3), new C0465d(f2040w, 532, 5), new C0465d(f1633D, 33432, 2), new C0465d(f1952fe, 34665, 4), new C0465d(f1953ff, 34853, 4), new C0465d(f1724bO, 4, 4), new C0465d(f1722bM, 5, 4), new C0465d(f1721bL, 6, 4), new C0465d(f1723bN, 7, 4), new C0465d(f1725bP, 23, 3), new C0465d(f1726bQ, 46, 7)};

    /* renamed from: U */
    public static final String f1650U = "ExposureTime";

    /* renamed from: V */
    public static final String f1651V = "FNumber";

    /* renamed from: W */
    public static final String f1652W = "ExposureProgram";

    /* renamed from: X */
    public static final String f1653X = "SpectralSensitivity";

    /* renamed from: Z */
    public static final String f1655Z = "PhotographicSensitivity";

    /* renamed from: aa */
    public static final String f1683aa = "OECF";

    /* renamed from: E */
    public static final String f1634E = "ExifVersion";

    /* renamed from: P */
    public static final String f1645P = "DateTimeOriginal";

    /* renamed from: Q */
    public static final String f1646Q = "DateTimeDigitized";

    /* renamed from: K */
    public static final String f1640K = "ComponentsConfiguration";

    /* renamed from: L */
    public static final String f1641L = "CompressedBitsPerPixel";

    /* renamed from: ah */
    public static final String f1690ah = "ShutterSpeedValue";

    /* renamed from: ai */
    public static final String f1691ai = "ApertureValue";

    /* renamed from: aj */
    public static final String f1692aj = "BrightnessValue";

    /* renamed from: ak */
    public static final String f1693ak = "ExposureBiasValue";

    /* renamed from: al */
    public static final String f1694al = "MaxApertureValue";

    /* renamed from: am */
    public static final String f1695am = "SubjectDistance";

    /* renamed from: an */
    public static final String f1696an = "MeteringMode";

    /* renamed from: ao */
    public static final String f1697ao = "LightSource";

    /* renamed from: ap */
    public static final String f1698ap = "Flash";

    /* renamed from: ar */
    public static final String f1700ar = "FocalLength";

    /* renamed from: aq */
    public static final String f1699aq = "SubjectArea";

    /* renamed from: M */
    public static final String f1642M = "MakerNote";

    /* renamed from: N */
    public static final String f1643N = "UserComment";

    /* renamed from: R */
    public static final String f1647R = "SubSecTime";

    /* renamed from: S */
    public static final String f1648S = "SubSecTimeOriginal";

    /* renamed from: T */
    public static final String f1649T = "SubSecTimeDigitized";

    /* renamed from: F */
    public static final String f1635F = "FlashpixVersion";

    /* renamed from: G */
    public static final String f1636G = "ColorSpace";

    /* renamed from: I */
    public static final String f1638I = "PixelXDimension";

    /* renamed from: J */
    public static final String f1639J = "PixelYDimension";

    /* renamed from: O */
    public static final String f1644O = "RelatedSoundFile";

    /* renamed from: fg */
    private static final String f1954fg = "InteroperabilityIFDPointer";

    /* renamed from: as */
    public static final String f1701as = "FlashEnergy";

    /* renamed from: at */
    public static final String f1702at = "SpatialFrequencyResponse";

    /* renamed from: au */
    public static final String f1703au = "FocalPlaneXResolution";

    /* renamed from: av */
    public static final String f1704av = "FocalPlaneYResolution";

    /* renamed from: aw */
    public static final String f1705aw = "FocalPlaneResolutionUnit";

    /* renamed from: ax */
    public static final String f1706ax = "SubjectLocation";

    /* renamed from: ay */
    public static final String f1707ay = "ExposureIndex";

    /* renamed from: az */
    public static final String f1708az = "SensingMethod";

    /* renamed from: aA */
    public static final String f1657aA = "FileSource";

    /* renamed from: aB */
    public static final String f1658aB = "SceneType";

    /* renamed from: aC */
    public static final String f1659aC = "CFAPattern";

    /* renamed from: aD */
    public static final String f1660aD = "CustomRendered";

    /* renamed from: aE */
    public static final String f1661aE = "ExposureMode";

    /* renamed from: aF */
    public static final String f1662aF = "WhiteBalance";

    /* renamed from: aG */
    public static final String f1663aG = "DigitalZoomRatio";

    /* renamed from: aH */
    public static final String f1664aH = "FocalLengthIn35mmFilm";

    /* renamed from: aI */
    public static final String f1665aI = "SceneCaptureType";

    /* renamed from: aJ */
    public static final String f1666aJ = "GainControl";

    /* renamed from: aK */
    public static final String f1667aK = "Contrast";

    /* renamed from: aL */
    public static final String f1668aL = "Saturation";

    /* renamed from: aM */
    public static final String f1669aM = "Sharpness";

    /* renamed from: aN */
    public static final String f1670aN = "DeviceSettingDescription";

    /* renamed from: aO */
    public static final String f1671aO = "SubjectDistanceRange";

    /* renamed from: aP */
    public static final String f1672aP = "ImageUniqueID";

    /* renamed from: bF */
    public static final String f1715bF = "DNGVersion";

    /* renamed from: bG */
    public static final String f1716bG = "DefaultCropSize";

    /* renamed from: fW */
    private static final C0465d[] f1944fW = {new C0465d(f1650U, 33434, 5), new C0465d(f1651V, 33437, 5), new C0465d(f1652W, 34850, 3), new C0465d(f1653X, 34852, 2), new C0465d(f1655Z, 34855, 3), new C0465d(f1683aa, 34856, 7), new C0465d(f1634E, 36864, 2), new C0465d(f1645P, 36867, 2), new C0465d(f1646Q, 36868, 2), new C0465d(f1640K, 37121, 7), new C0465d(f1641L, 37122, 5), new C0465d(f1690ah, 37377, 10), new C0465d(f1691ai, 37378, 5), new C0465d(f1692aj, 37379, 10), new C0465d(f1693ak, 37380, 10), new C0465d(f1694al, 37381, 5), new C0465d(f1695am, 37382, 5), new C0465d(f1696an, 37383, 3), new C0465d(f1697ao, 37384, 3), new C0465d(f1698ap, 37385, 3), new C0465d(f1700ar, 37386, 5), new C0465d(f1699aq, 37396, 3), new C0465d(f1642M, 37500, 7), new C0465d(f1643N, 37510, 7), new C0465d(f1647R, 37520, 2), new C0465d(f1648S, 37521, 2), new C0465d(f1649T, 37522, 2), new C0465d(f1635F, 40960, 7), new C0465d(f1636G, 40961, 3), new C0465d(f1638I, 40962, 3, 4), new C0465d(f1639J, 40963, 3, 4), new C0465d(f1644O, 40964, 2), new C0465d(f1954fg, 40965, 4), new C0465d(f1701as, 41483, 5), new C0465d(f1702at, 41484, 7), new C0465d(f1703au, 41486, 5), new C0465d(f1704av, 41487, 5), new C0465d(f1705aw, 41488, 3), new C0465d(f1706ax, 41492, 3), new C0465d(f1707ay, 41493, 5), new C0465d(f1708az, 41495, 3), new C0465d(f1657aA, 41728, 7), new C0465d(f1658aB, 41729, 7), new C0465d(f1659aC, 41730, 7), new C0465d(f1660aD, 41985, 3), new C0465d(f1661aE, 41986, 3), new C0465d(f1662aF, 41987, 3), new C0465d(f1663aG, 41988, 5), new C0465d(f1664aH, 41989, 3), new C0465d(f1665aI, 41990, 3), new C0465d(f1666aJ, 41991, 3), new C0465d(f1667aK, 41992, 3), new C0465d(f1668aL, 41993, 3), new C0465d(f1669aM, 41994, 3), new C0465d(f1670aN, 41995, 7), new C0465d(f1671aO, 41996, 3), new C0465d(f1672aP, 42016, 2), new C0465d(f1715bF, 50706, 1), new C0465d(f1716bG, 50720, 3, 4)};

    /* renamed from: aW */
    public static final String f1679aW = "GPSVersionID";

    /* renamed from: aX */
    public static final String f1680aX = "GPSLatitudeRef";

    /* renamed from: aY */
    public static final String f1681aY = "GPSLatitude";

    /* renamed from: aZ */
    public static final String f1682aZ = "GPSLongitudeRef";

    /* renamed from: ba */
    public static final String f1736ba = "GPSLongitude";

    /* renamed from: bb */
    public static final String f1737bb = "GPSAltitudeRef";

    /* renamed from: bc */
    public static final String f1738bc = "GPSAltitude";

    /* renamed from: bd */
    public static final String f1739bd = "GPSTimeStamp";

    /* renamed from: be */
    public static final String f1740be = "GPSSatellites";

    /* renamed from: bf */
    public static final String f1741bf = "GPSStatus";

    /* renamed from: bg */
    public static final String f1742bg = "GPSMeasureMode";

    /* renamed from: bh */
    public static final String f1743bh = "GPSDOP";

    /* renamed from: bi */
    public static final String f1744bi = "GPSSpeedRef";

    /* renamed from: bj */
    public static final String f1745bj = "GPSSpeed";

    /* renamed from: bk */
    public static final String f1746bk = "GPSTrackRef";

    /* renamed from: bl */
    public static final String f1747bl = "GPSTrack";

    /* renamed from: bm */
    public static final String f1748bm = "GPSImgDirectionRef";

    /* renamed from: bn */
    public static final String f1749bn = "GPSImgDirection";

    /* renamed from: bo */
    public static final String f1750bo = "GPSMapDatum";

    /* renamed from: bp */
    public static final String f1751bp = "GPSDestLatitudeRef";

    /* renamed from: bq */
    public static final String f1752bq = "GPSDestLatitude";

    /* renamed from: br */
    public static final String f1753br = "GPSDestLongitudeRef";

    /* renamed from: bs */
    public static final String f1754bs = "GPSDestLongitude";

    /* renamed from: bt */
    public static final String f1755bt = "GPSDestBearingRef";

    /* renamed from: bu */
    public static final String f1756bu = "GPSDestBearing";

    /* renamed from: bv */
    public static final String f1757bv = "GPSDestDistanceRef";

    /* renamed from: bw */
    public static final String f1758bw = "GPSDestDistance";

    /* renamed from: bx */
    public static final String f1759bx = "GPSProcessingMethod";

    /* renamed from: by */
    public static final String f1760by = "GPSAreaInformation";

    /* renamed from: bz */
    public static final String f1761bz = "GPSDateStamp";

    /* renamed from: bA */
    public static final String f1710bA = "GPSDifferential";

    /* renamed from: fX */
    private static final C0465d[] f1945fX = {new C0465d(f1679aW, 0, 1), new C0465d(f1680aX, 1, 2), new C0465d(f1681aY, 2, 5), new C0465d(f1682aZ, 3, 2), new C0465d(f1736ba, 4, 5), new C0465d(f1737bb, 5, 1), new C0465d(f1738bc, 6, 5), new C0465d(f1739bd, 7, 5), new C0465d(f1740be, 8, 2), new C0465d(f1741bf, 9, 2), new C0465d(f1742bg, 10, 2), new C0465d(f1743bh, 11, 5), new C0465d(f1744bi, 12, 2), new C0465d(f1745bj, 13, 5), new C0465d(f1746bk, 14, 2), new C0465d(f1747bl, 15, 5), new C0465d(f1748bm, 16, 2), new C0465d(f1749bn, 17, 5), new C0465d(f1750bo, 18, 2), new C0465d(f1751bp, 19, 2), new C0465d(f1752bq, 20, 5), new C0465d(f1753br, 21, 2), new C0465d(f1754bs, 22, 5), new C0465d(f1755bt, 23, 2), new C0465d(f1756bu, 24, 5), new C0465d(f1757bv, 25, 2), new C0465d(f1758bw, 26, 5), new C0465d(f1759bx, 27, 7), new C0465d(f1760by, 28, 7), new C0465d(f1761bz, 29, 2), new C0465d(f1710bA, 30, 3)};

    /* renamed from: bC */
    public static final String f1712bC = "InteroperabilityIndex";

    /* renamed from: fY */
    private static final C0465d[] f1946fY = {new C0465d(f1712bC, 1, 2)};

    /* renamed from: bE */
    public static final String f1714bE = "ThumbnailImageWidth";

    /* renamed from: bD */
    public static final String f1713bD = "ThumbnailImageLength";

    /* renamed from: fZ */
    private static final C0465d[] f1947fZ = {new C0465d(f1727bR, 254, 4), new C0465d(f1728bS, 255, 4), new C0465d(f1714bE, 256, 3, 4), new C0465d(f1713bD, 257, 3, 4), new C0465d(f1762c, (int) JCameraView.BUTTON_STATE_ONLY_RECORDER, 3), new C0465d(f1815d, (int) JCameraView.BUTTON_STATE_BOTH, 3), new C0465d(f1868e, 262, 3), new C0465d(f2042y, 270, 2), new C0465d(f2043z, 271, 2), new C0465d(f1630A, 272, 2), new C0465d(f2031n, 273, 3, 4), new C0465d(f1921f, 274, 3), new C0465d(f1974g, (int) ConstantUtils.PK_TYPE_FAIL, 3), new C0465d(f2032o, ConstantUtils.PK_TYPE_INVITE, 3, 4), new C0465d(f2033p, ConstantUtils.PK_TYPE_PK_PREPARE, 3, 4), new C0465d(f2028k, 282, 5), new C0465d(f2029l, 283, 5), new C0465d(f2023h, 284, 3), new C0465d(f2030m, 296, 3), new C0465d(f2036s, 301, 3), new C0465d(f1631B, 305, 2), new C0465d(f2041x, (int) TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, 2), new C0465d(f1632C, 315, 2), new C0465d(f2037t, (int) TbsListener.ErrorCode.ERROR_QBSDK_INIT_ISSUPPORT, 5), new C0465d(f2038u, (int) TbsListener.ErrorCode.ERROR_QBSDK_INIT_CANLOADX5, 5), new C0465d(f1955fh, (int) TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, 4), new C0465d(f2034q, (int) InputDeviceCompat.SOURCE_DPAD, 4), new C0465d(f2035r, 514, 4), new C0465d(f2039v, 529, 5), new C0465d(f2026i, 530, 3), new C0465d(f2027j, 531, 3), new C0465d(f2040w, 532, 5), new C0465d(f1633D, 33432, 2), new C0465d(f1952fe, 34665, 4), new C0465d(f1953ff, 34853, 4), new C0465d(f1715bF, 50706, 1), new C0465d(f1716bG, 50720, 3, 4)};

    /* renamed from: ga */
    private static final C0465d f1997ga = new C0465d(f2031n, 273, 3);

    /* renamed from: bH */
    public static final String f1717bH = "ThumbnailImage";

    /* renamed from: fi */
    private static final String f1956fi = "CameraSettingsIFDPointer";

    /* renamed from: fj */
    private static final String f1957fj = "ImageProcessingIFDPointer";

    /* renamed from: gb */
    private static final C0465d[] f1998gb = {new C0465d(f1717bH, 256, 7), new C0465d(f1956fi, 8224, 4), new C0465d(f1957fj, 8256, 4)};

    /* renamed from: bI */
    public static final String f1718bI = "PreviewImageStart";

    /* renamed from: bJ */
    public static final String f1719bJ = "PreviewImageLength";

    /* renamed from: gc */
    private static final C0465d[] f1999gc = {new C0465d(f1718bI, 257, 4), new C0465d(f1719bJ, (int) JCameraView.BUTTON_STATE_ONLY_RECORDER, 4)};

    /* renamed from: bK */
    public static final String f1720bK = "AspectFrame";

    /* renamed from: gd */
    private static final C0465d[] f2000gd = {new C0465d(f1720bK, 4371, 3)};

    /* renamed from: ge */
    private static final C0465d[] f2001ge = {new C0465d(f1636G, 55, 3)};

    /* renamed from: gm */
    private static final C0465d[] f2009gm = {new C0465d(f1955fh, (int) TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, 4), new C0465d(f1952fe, 34665, 4), new C0465d(f1953ff, 34853, 4), new C0465d(f1954fg, 40965, 4), new C0465d(f1956fi, 8224, 1), new C0465d(f1957fj, 8256, 1)};

    /* renamed from: gn */
    private static final C0465d f2010gn = new C0465d(f2034q, (int) InputDeviceCompat.SOURCE_DPAD, 4);

    /* renamed from: go */
    private static final C0465d f2011go = new C0465d(f2035r, 514, 4);

    /* renamed from: gr */
    private static final HashSet<String> f2014gr = new HashSet<>(Arrays.asList(f1651V, f1663aG, f1650U, f1695am, f1739bd));

    /* renamed from: gs */
    private static final HashMap<Integer, Integer> f2015gs = new HashMap<>();

    /* renamed from: gt */
    private static final Charset f2016gt = Charset.forName(C6011c.f17781i);

    /* renamed from: eY */
    static final byte[] f1893eY = "Exif\u0000\u0000".getBytes(f2016gt);

    /* renamed from: fF */
    private static SimpleDateFormat f1927fF = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: android.support.f.a$e */
    /* loaded from: classes3.dex */
    public @interface AbstractC0466e {
    }

    static {
        C0465d[] dVarArr;
        C0465d[] dVarArr2 = f1943fV;
        f1892eX = new C0465d[][]{dVarArr2, f1944fW, f1945fX, f1946fY, f1947fZ, dVarArr2, f1998gb, f1999gc, f2000gd, f2001ge};
        C0465d[][] dVarArr3 = f1892eX;
        f2012gp = new HashMap[dVarArr3.length];
        f2013gq = new HashMap[dVarArr3.length];
        f1927fF.setTimeZone(TimeZone.getTimeZone("UTC"));
        for (int i = 0; i < f1892eX.length; i++) {
            f2012gp[i] = new HashMap<>();
            f2013gq[i] = new HashMap<>();
            for (C0465d dVar : f1892eX[i]) {
                f2012gp[i].put(Integer.valueOf(dVar.f2071a), dVar);
                f2013gq[i].put(dVar.f2072b, dVar);
            }
        }
        f2015gs.put(Integer.valueOf(f2009gm[0].f2071a), 5);
        f2015gs.put(Integer.valueOf(f2009gm[1].f2071a), 1);
        f2015gs.put(Integer.valueOf(f2009gm[2].f2071a), 2);
        f2015gs.put(Integer.valueOf(f2009gm[3].f2071a), 3);
        f2015gs.put(Integer.valueOf(f2009gm[4].f2071a), 7);
        f2015gs.put(Integer.valueOf(f2009gm[5].f2071a), 8);
        f2024hm = Pattern.compile(".*[1-9].*");
        f2025hn = Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.f.a$f */
    /* loaded from: classes3.dex */
    public static class C0467f {

        /* renamed from: a */
        public final long f2075a;

        /* renamed from: b */
        public final long f2076b;

        private C0467f(double d) {
            this((long) (d * 10000.0d), 10000L);
        }

        private C0467f(long j, long j2) {
            if (j2 == 0) {
                this.f2075a = 0L;
                this.f2076b = 1L;
                return;
            }
            this.f2075a = j;
            this.f2076b = j2;
        }

        public String toString() {
            return this.f2075a + "/" + this.f2076b;
        }

        /* renamed from: a */
        public double m71030a() {
            double d = this.f2075a;
            double d2 = this.f2076b;
            Double.isNaN(d);
            Double.isNaN(d2);
            return d / d2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.f.a$c */
    /* loaded from: classes3.dex */
    public static class C0464c {

        /* renamed from: a */
        public final int f2068a;

        /* renamed from: b */
        public final int f2069b;

        /* renamed from: c */
        public final byte[] f2070c;

        private C0464c(int i, int i2, byte[] bArr) {
            this.f2068a = i;
            this.f2069b = i2;
            this.f2070c = bArr;
        }

        /* renamed from: a */
        public static C0464c m71043a(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C0460a.f1888eT[3] * iArr.length]);
            wrap.order(byteOrder);
            for (int i : iArr) {
                wrap.putShort((short) i);
            }
            return new C0464c(3, iArr.length, wrap.array());
        }

        /* renamed from: a */
        public static C0464c m71050a(int i, ByteOrder byteOrder) {
            return m71043a(new int[]{i}, byteOrder);
        }

        /* renamed from: a */
        public static C0464c m71042a(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C0460a.f1888eT[4] * jArr.length]);
            wrap.order(byteOrder);
            for (long j : jArr) {
                wrap.putInt((int) j);
            }
            return new C0464c(4, jArr.length, wrap.array());
        }

        /* renamed from: a */
        public static C0464c m71049a(long j, ByteOrder byteOrder) {
            return m71042a(new long[]{j}, byteOrder);
        }

        /* renamed from: b */
        public static C0464c m71036b(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C0460a.f1888eT[9] * iArr.length]);
            wrap.order(byteOrder);
            for (int i : iArr) {
                wrap.putInt(i);
            }
            return new C0464c(9, iArr.length, wrap.array());
        }

        /* renamed from: b */
        public static C0464c m71040b(int i, ByteOrder byteOrder) {
            return m71036b(new int[]{i}, byteOrder);
        }

        /* renamed from: a */
        public static C0464c m71046a(String str) {
            if (str.length() != 1 || str.charAt(0) < '0' || str.charAt(0) > '1') {
                byte[] bytes = str.getBytes(C0460a.f2016gt);
                return new C0464c(1, bytes.length, bytes);
            }
            byte[] bArr = {(byte) (str.charAt(0) - '0')};
            return new C0464c(1, bArr.length, bArr);
        }

        /* renamed from: b */
        public static C0464c m71038b(String str) {
            byte[] bytes = (str + (char) 0).getBytes(C0460a.f2016gt);
            return new C0464c(2, bytes.length, bytes);
        }

        /* renamed from: a */
        public static C0464c m71041a(C0467f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C0460a.f1888eT[5] * fVarArr.length]);
            wrap.order(byteOrder);
            for (C0467f fVar : fVarArr) {
                wrap.putInt((int) fVar.f2075a);
                wrap.putInt((int) fVar.f2076b);
            }
            return new C0464c(5, fVarArr.length, wrap.array());
        }

        /* renamed from: a */
        public static C0464c m71047a(C0467f fVar, ByteOrder byteOrder) {
            return m71041a(new C0467f[]{fVar}, byteOrder);
        }

        /* renamed from: b */
        public static C0464c m71035b(C0467f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C0460a.f1888eT[10] * fVarArr.length]);
            wrap.order(byteOrder);
            for (C0467f fVar : fVarArr) {
                wrap.putInt((int) fVar.f2075a);
                wrap.putInt((int) fVar.f2076b);
            }
            return new C0464c(10, fVarArr.length, wrap.array());
        }

        /* renamed from: b */
        public static C0464c m71039b(C0467f fVar, ByteOrder byteOrder) {
            return m71035b(new C0467f[]{fVar}, byteOrder);
        }

        /* renamed from: a */
        public static C0464c m71044a(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[C0460a.f1888eT[12] * dArr.length]);
            wrap.order(byteOrder);
            for (double d : dArr) {
                wrap.putDouble(d);
            }
            return new C0464c(12, dArr.length, wrap.array());
        }

        /* renamed from: a */
        public static C0464c m71051a(double d, ByteOrder byteOrder) {
            return m71044a(new double[]{d}, byteOrder);
        }

        public String toString() {
            return "(" + C0460a.f1887eS[this.f2068a] + ", data length:" + this.f2070c.length + ")";
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:167:0x01b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object m71033d(java.nio.ByteOrder r13) {
            /*
                Method dump skipped, instructions count: 480
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.p014f.C0460a.C0464c.m71033d(java.nio.ByteOrder):java.lang.Object");
        }

        /* renamed from: a */
        public double m71045a(ByteOrder byteOrder) {
            Object d = m71033d(byteOrder);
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
                } else if (d instanceof C0467f[]) {
                    C0467f[] fVarArr = (C0467f[]) d;
                    if (fVarArr.length == 1) {
                        return fVarArr[0].m71030a();
                    }
                    throw new NumberFormatException("There are more than one component");
                } else {
                    throw new NumberFormatException("Couldn't find a double value");
                }
            }
        }

        /* renamed from: b */
        public int m71037b(ByteOrder byteOrder) {
            Object d = m71033d(byteOrder);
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
        public String m71034c(ByteOrder byteOrder) {
            Object d = m71033d(byteOrder);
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
                        sb.append(C16737c.f52602r);
                    }
                }
                return sb.toString();
            } else if (d instanceof int[]) {
                int[] iArr = (int[]) d;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(C16737c.f52602r);
                    }
                }
                return sb.toString();
            } else if (d instanceof double[]) {
                double[] dArr = (double[]) d;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(C16737c.f52602r);
                    }
                }
                return sb.toString();
            } else if (!(d instanceof C0467f[])) {
                return null;
            } else {
                C0467f[] fVarArr = (C0467f[]) d;
                while (i < fVarArr.length) {
                    sb.append(fVarArr[i].f2075a);
                    sb.append(C4781d.f14060a);
                    sb.append(fVarArr[i].f2076b);
                    i++;
                    if (i != fVarArr.length) {
                        sb.append(C16737c.f52602r);
                    }
                }
                return sb.toString();
            }
        }

        /* renamed from: a */
        public int m71052a() {
            return C0460a.f1888eT[this.f2068a] * this.f2069b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.f.a$d */
    /* loaded from: classes3.dex */
    public static class C0465d {

        /* renamed from: a */
        public final int f2071a;

        /* renamed from: b */
        public final String f2072b;

        /* renamed from: c */
        public final int f2073c;

        /* renamed from: d */
        public final int f2074d;

        private C0465d(String str, int i, int i2) {
            this.f2072b = str;
            this.f2071a = i;
            this.f2073c = i2;
            this.f2074d = -1;
        }

        private C0465d(String str, int i, int i2, int i3) {
            this.f2072b = str;
            this.f2071a = i;
            this.f2073c = i2;
            this.f2074d = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m71032a(int i) {
            int i2;
            int i3 = this.f2073c;
            if (i3 == 7 || i == 7 || i3 == i || (i2 = this.f2074d) == i) {
                return true;
            }
            if ((i3 == 4 || i2 == 4) && i == 3) {
                return true;
            }
            if ((this.f2073c == 9 || this.f2074d == 9) && i == 8) {
                return true;
            }
            return (this.f2073c == 12 || this.f2074d == 12) && i == 11;
        }
    }

    public C0460a(@AbstractC0208af String str) throws IOException {
        Throwable th;
        this.f2047gZ = new HashMap[f1892eX.length];
        this.f2048ha = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            FileInputStream fileInputStream = null;
            this.f2045gX = null;
            this.f2044gW = str;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    m71115a((InputStream) fileInputStream2);
                    m71116a((Closeable) fileInputStream2);
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    m71116a((Closeable) fileInputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            throw new IllegalArgumentException("filename cannot be null");
        }
    }

    public C0460a(@AbstractC0208af InputStream inputStream) throws IOException {
        this.f2047gZ = new HashMap[f1892eX.length];
        this.f2048ha = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f2044gW = null;
            if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f2045gX = (AssetManager.AssetInputStream) inputStream;
            } else {
                this.f2045gX = null;
            }
            m71115a(inputStream);
            return;
        }
        throw new IllegalArgumentException("inputStream cannot be null");
    }

    @AbstractC0209ag
    /* renamed from: b */
    private C0464c m71096b(@AbstractC0208af String str) {
        if (f1654Y.equals(str)) {
            str = f1655Z;
        }
        for (int i = 0; i < f1892eX.length; i++) {
            C0464c cVar = this.f2047gZ[i].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    @AbstractC0209ag
    /* renamed from: a */
    public String m71112a(@AbstractC0208af String str) {
        C0464c b = m71096b(str);
        if (b != null) {
            if (!f2014gr.contains(str)) {
                return b.m71034c(this.f2048ha);
            }
            if (!str.equals(f1739bd)) {
                try {
                    return Double.toString(b.m71045a(this.f2048ha));
                } catch (NumberFormatException unused) {
                }
            } else if (b.f2068a == 5 || b.f2068a == 10) {
                C0467f[] fVarArr = (C0467f[]) b.m71033d(this.f2048ha);
                if (fVarArr != null && fVarArr.length == 3) {
                    return String.format("%02d:%02d:%02d", Integer.valueOf((int) (((float) fVarArr[0].f2075a) / ((float) fVarArr[0].f2076b))), Integer.valueOf((int) (((float) fVarArr[1].f2075a) / ((float) fVarArr[1].f2076b))), Integer.valueOf((int) (((float) fVarArr[2].f2075a) / ((float) fVarArr[2].f2076b))));
                }
                Log.w(f1950fc, "Invalid GPS Timestamp array. array=" + Arrays.toString(fVarArr));
                return null;
            } else {
                Log.w(f1950fc, "GPS Timestamp format is not rational. format=" + b.f2068a);
                return null;
            }
        }
        return null;
    }

    /* renamed from: a */
    public int m71110a(@AbstractC0208af String str, int i) {
        C0464c b = m71096b(str);
        if (b == null) {
            return i;
        }
        try {
            return b.m71037b(this.f2048ha);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    /* renamed from: a */
    public double m71111a(@AbstractC0208af String str, double d) {
        C0464c b = m71096b(str);
        if (b == null) {
            return d;
        }
        try {
            return b.m71045a(this.f2048ha);
        } catch (NumberFormatException unused) {
            return d;
        }
    }

    /* renamed from: a */
    public void m71108a(@AbstractC0208af String str, @AbstractC0209ag String str2) {
        C0465d dVar;
        int i;
        Matcher matcher;
        String str3 = str2;
        String str4 = f1654Y.equals(str) ? f1655Z : str;
        if (str3 != null && f2014gr.contains(str4)) {
            if (str4.equals(f1739bd)) {
                if (!f2025hn.matcher(str3).find()) {
                    Log.w(f1950fc, "Invalid value for " + str4 + " : " + str3);
                    return;
                }
                str3 = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    str3 = new C0467f(Double.parseDouble(str2)).toString();
                } catch (NumberFormatException unused) {
                    Log.w(f1950fc, "Invalid value for " + str4 + " : " + str3);
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < f1892eX.length; i2++) {
            if ((i2 != 4 || this.f2049hb) && (dVar = f2013gq[i2].get(str4)) != null) {
                if (str3 == null) {
                    this.f2047gZ[i2].remove(str4);
                } else {
                    Pair<Integer, Integer> d = m71083d(str3);
                    if (dVar.f2073c == ((Integer) d.first).intValue() || dVar.f2073c == ((Integer) d.second).intValue()) {
                        i = dVar.f2073c;
                    } else if (dVar.f2074d != -1 && (dVar.f2074d == ((Integer) d.first).intValue() || dVar.f2074d == ((Integer) d.second).intValue())) {
                        i = dVar.f2074d;
                    } else if (dVar.f2073c == 1 || dVar.f2073c == 7 || dVar.f2073c == 2) {
                        i = dVar.f2073c;
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Given tag (");
                        sb.append(str4);
                        sb.append(") value didn't match with one of expected ");
                        sb.append("formats: ");
                        sb.append(f1887eS[dVar.f2073c]);
                        String str5 = "";
                        sb.append(dVar.f2074d == -1 ? str5 : ", " + f1887eS[dVar.f2074d]);
                        sb.append(" (guess: ");
                        sb.append(f1887eS[((Integer) d.first).intValue()]);
                        if (((Integer) d.second).intValue() != -1) {
                            str5 = ", " + f1887eS[((Integer) d.second).intValue()];
                        }
                        sb.append(str5);
                        sb.append(")");
                        Log.w(f1950fc, sb.toString());
                    }
                    switch (i) {
                        case 1:
                            this.f2047gZ[i2].put(str4, C0464c.m71046a(str3));
                            continue;
                        case 2:
                        case 7:
                            this.f2047gZ[i2].put(str4, C0464c.m71038b(str3));
                            continue;
                        case 3:
                            String[] split = str3.split(C16737c.f52602r);
                            int[] iArr = new int[split.length];
                            for (int i3 = 0; i3 < split.length; i3++) {
                                iArr[i3] = Integer.parseInt(split[i3]);
                            }
                            this.f2047gZ[i2].put(str4, C0464c.m71043a(iArr, this.f2048ha));
                            continue;
                        case 4:
                            String[] split2 = str3.split(C16737c.f52602r);
                            long[] jArr = new long[split2.length];
                            for (int i4 = 0; i4 < split2.length; i4++) {
                                jArr[i4] = Long.parseLong(split2[i4]);
                            }
                            this.f2047gZ[i2].put(str4, C0464c.m71042a(jArr, this.f2048ha));
                            continue;
                        case 5:
                            String[] split3 = str3.split(C16737c.f52602r);
                            C0467f[] fVarArr = new C0467f[split3.length];
                            for (int i5 = 0; i5 < split3.length; i5++) {
                                String[] split4 = split3[i5].split("/");
                                fVarArr[i5] = new C0467f((long) Double.parseDouble(split4[0]), (long) Double.parseDouble(split4[1]));
                            }
                            this.f2047gZ[i2].put(str4, C0464c.m71041a(fVarArr, this.f2048ha));
                            continue;
                        case 6:
                        case 8:
                        case 11:
                        default:
                            Log.w(f1950fc, "Data format isn't one of expected formats: " + i);
                            continue;
                        case 9:
                            String[] split5 = str3.split(C16737c.f52602r);
                            int[] iArr2 = new int[split5.length];
                            for (int i6 = 0; i6 < split5.length; i6++) {
                                iArr2[i6] = Integer.parseInt(split5[i6]);
                            }
                            this.f2047gZ[i2].put(str4, C0464c.m71036b(iArr2, this.f2048ha));
                            continue;
                        case 10:
                            String[] split6 = str3.split(C16737c.f52602r);
                            C0467f[] fVarArr2 = new C0467f[split6.length];
                            for (int i7 = 0; i7 < split6.length; i7++) {
                                String[] split7 = split6[i7].split("/");
                                fVarArr2[i7] = new C0467f((long) Double.parseDouble(split7[0]), (long) Double.parseDouble(split7[1]));
                            }
                            this.f2047gZ[i2].put(str4, C0464c.m71035b(fVarArr2, this.f2048ha));
                            continue;
                        case 12:
                            String[] split8 = str3.split(C16737c.f52602r);
                            double[] dArr = new double[split8.length];
                            for (int i8 = 0; i8 < split8.length; i8++) {
                                dArr[i8] = Double.parseDouble(split8[i8]);
                            }
                            this.f2047gZ[i2].put(str4, C0464c.m71044a(dArr, this.f2048ha));
                            continue;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m71129a() {
        m71108a(f1921f, Integer.toString(1));
    }

    /* renamed from: a */
    public void m71126a(int i) {
        if (i % 90 == 0) {
            int a = m71110a(f1921f, 1);
            int i2 = 0;
            if (f1963fp.contains(Integer.valueOf(a))) {
                int indexOf = (f1963fp.indexOf(Integer.valueOf(a)) + (i / 90)) % 4;
                if (indexOf < 0) {
                    i2 = 4;
                }
                i2 = f1963fp.get(indexOf + i2).intValue();
            } else if (f1964fq.contains(Integer.valueOf(a))) {
                int indexOf2 = (f1964fq.indexOf(Integer.valueOf(a)) + (i / 90)) % 4;
                if (indexOf2 < 0) {
                    i2 = 4;
                }
                i2 = f1964fq.get(indexOf2 + i2).intValue();
            }
            m71108a(f1921f, Integer.toString(i2));
            return;
        }
        throw new IllegalArgumentException("degree should be a multiple of 90");
    }

    /* renamed from: b */
    public void m71103b() {
        int i = 1;
        switch (m71110a(f1921f, 1)) {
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
        m71108a(f1921f, Integer.toString(i));
    }

    /* renamed from: c */
    public void m71092c() {
        int i = 1;
        switch (m71110a(f1921f, 1)) {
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
        m71108a(f1921f, Integer.toString(i));
    }

    /* renamed from: d */
    public boolean m71086d() {
        int a = m71110a(f1921f, 1);
        return a == 2 || a == 7 || a == 4 || a == 5;
    }

    /* renamed from: e */
    public int m71081e() {
        switch (m71110a(f1921f, 1)) {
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
    private boolean m71109a(String str, C0464c cVar) {
        boolean z = false;
        for (int i = 0; i < f1892eX.length; i++) {
            if (this.f2047gZ[i].containsKey(str)) {
                this.f2047gZ[i].put(str, cVar);
                z = true;
            }
        }
        return z;
    }

    /* renamed from: c */
    private void m71088c(String str) {
        for (int i = 0; i < f1892eX.length; i++) {
            this.f2047gZ[i].remove(str);
        }
    }

    /* renamed from: a */
    private void m71115a(@AbstractC0208af InputStream inputStream) throws IOException {
        for (int i = 0; i < f1892eX.length; i++) {
            try {
                try {
                    this.f2047gZ[i] = new HashMap<>();
                } catch (IOException unused) {
                    this.f2059hl = false;
                }
            } finally {
                m71065s();
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        this.f2046gY = m71117a(bufferedInputStream);
        C0462a aVar = new C0462a(bufferedInputStream);
        switch (this.f2046gY) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
                m71122a(aVar);
                break;
            case 4:
                m71120a(aVar, 0, 0);
                break;
            case 7:
                m71090c(aVar);
                break;
            case 9:
                m71101b(aVar);
                break;
            case 10:
                m71085d(aVar);
                break;
        }
        m71078f(aVar);
        this.f2059hl = true;
    }

    /* renamed from: r */
    private void m71066r() {
        for (int i = 0; i < this.f2047gZ.length; i++) {
            Log.d(f1950fc, "The size of tag group[" + i + "]: " + this.f2047gZ[i].size());
            for (Map.Entry<String, C0464c> entry : this.f2047gZ[i].entrySet()) {
                C0464c value = entry.getValue();
                Log.d(f1950fc, "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.m71034c(this.f2048ha) + "'");
            }
        }
    }

    /* renamed from: f */
    public void m71079f() throws IOException {
        Throwable th;
        FileInputStream fileInputStream;
        if (!this.f2059hl || this.f2046gY != 4) {
            throw new IOException("ExifInterface only supports saving attributes on JPEG formats.");
        } else if (this.f2044gW != null) {
            this.f2052he = m71076h();
            File file = new File(this.f2044gW + ".tmp");
            if (new File(this.f2044gW).renameTo(file)) {
                FileOutputStream fileOutputStream = null;
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(this.f2044gW);
                        try {
                            m71114a(fileInputStream, fileOutputStream2);
                            m71116a((Closeable) fileInputStream);
                            m71116a((Closeable) fileOutputStream2);
                            file.delete();
                            this.f2052he = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream2;
                            m71116a((Closeable) fileInputStream);
                            m71116a((Closeable) fileOutputStream);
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
    public boolean m71077g() {
        return this.f2049hb;
    }

    @AbstractC0209ag
    /* renamed from: h */
    public byte[] m71076h() {
        int i = this.f2053hf;
        if (i == 6 || i == 7) {
            return m71075i();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5 */
    @AbstractC0209ag
    /* renamed from: i */
    public byte[] m71075i() {
        Throwable th;
        IOException e;
        InputStream inputStream;
        if (!this.f2049hb) {
            return null;
        }
        ?? r1 = this.f2052he;
        try {
            if (r1 != 0) {
                return r1;
            }
            try {
                if (this.f2045gX != null) {
                    inputStream = this.f2045gX;
                    try {
                        if (inputStream.markSupported()) {
                            inputStream.reset();
                        } else {
                            Log.d(f1950fc, "Cannot read thumbnail from inputstream without mark/reset support");
                            m71116a((Closeable) inputStream);
                            return null;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        Log.d(f1950fc, "Encountered exception while getting thumbnail", e);
                        m71116a((Closeable) inputStream);
                        return null;
                    }
                } else {
                    inputStream = this.f2044gW != null ? new FileInputStream(this.f2044gW) : null;
                }
                if (inputStream != null) {
                    if (inputStream.skip(this.f2050hc) == this.f2050hc) {
                        byte[] bArr = new byte[this.f2051hd];
                        if (inputStream.read(bArr) == this.f2051hd) {
                            this.f2052he = bArr;
                            m71116a((Closeable) inputStream);
                            return bArr;
                        }
                        throw new IOException("Corrupted image");
                    }
                    throw new IOException("Corrupted image");
                }
                throw new FileNotFoundException();
            } catch (IOException e3) {
                e = e3;
                inputStream = null;
            } catch (Throwable th2) {
                th = th2;
                r1 = 0;
                m71116a((Closeable) r1);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @AbstractC0209ag
    /* renamed from: j */
    public Bitmap m71074j() {
        if (!this.f2049hb) {
            return null;
        }
        if (this.f2052he == null) {
            this.f2052he = m71075i();
        }
        int i = this.f2053hf;
        if (i == 6 || i == 7) {
            return BitmapFactory.decodeByteArray(this.f2052he, 0, this.f2051hd);
        }
        if (i == 1) {
            int[] iArr = new int[this.f2052he.length / 3];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                byte[] bArr = this.f2052he;
                int i3 = i2 * 3;
                iArr[i2] = (bArr[i3] << C16075n.f50007n) + 0 + (bArr[i3 + 1] << 8) + bArr[i3 + 2];
            }
            C0464c cVar = this.f2047gZ[4].get(f1709b);
            C0464c cVar2 = this.f2047gZ[4].get(f1656a);
            if (!(cVar == null || cVar2 == null)) {
                return Bitmap.createBitmap(iArr, cVar2.m71037b(this.f2048ha), cVar.m71037b(this.f2048ha), Bitmap.Config.ARGB_8888);
            }
        }
        return null;
    }

    /* renamed from: k */
    public boolean m71073k() {
        int i = this.f2053hf;
        return i == 6 || i == 7;
    }

    @AbstractC0209ag
    /* renamed from: l */
    public long[] m71072l() {
        if (!this.f2049hb) {
            return null;
        }
        return new long[]{this.f2050hc, this.f2051hd};
    }

    @Deprecated
    /* renamed from: a */
    public boolean m71104a(float[] fArr) {
        double[] m = m71071m();
        if (m == null) {
            return false;
        }
        fArr[0] = (float) m[0];
        fArr[1] = (float) m[1];
        return true;
    }

    @AbstractC0209ag
    /* renamed from: m */
    public double[] m71071m() {
        String a = m71112a(f1681aY);
        String a2 = m71112a(f1680aX);
        String a3 = m71112a(f1736ba);
        String a4 = m71112a(f1682aZ);
        if (a == null || a2 == null || a3 == null || a4 == null) {
            return null;
        }
        try {
            return new double[]{m71095b(a, a2), m71095b(a3, a4)};
        } catch (IllegalArgumentException unused) {
            Log.w(f1950fc, "Latitude/longitude values are not parseable. " + String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", a, a2, a3, a4));
            return null;
        }
    }

    /* renamed from: a */
    public void m71123a(Location location) {
        if (location != null) {
            m71108a(f1759bx, location.getProvider());
            m71127a(location.getLatitude(), location.getLongitude());
            m71102b(location.getAltitude());
            m71108a(f1744bi, "K");
            m71108a(f1745bj, new C0467f((location.getSpeed() * ((float) TimeUnit.HOURS.toSeconds(1L))) / 1000.0f).toString());
            String[] split = f1927fF.format(new Date(location.getTime())).split("\\s+");
            m71108a(f1761bz, split[0]);
            m71108a(f1739bd, split[1]);
        }
    }

    /* renamed from: a */
    public void m71127a(double d, double d2) {
        if (d < -90.0d || d > 90.0d || Double.isNaN(d)) {
            throw new IllegalArgumentException("Latitude value " + d + " is not valid.");
        } else if (d2 < -180.0d || d2 > 180.0d || Double.isNaN(d2)) {
            throw new IllegalArgumentException("Longitude value " + d2 + " is not valid.");
        } else {
            m71108a(f1680aX, d >= 0.0d ? "N" : f1900ef);
            m71108a(f1681aY, m71091c(Math.abs(d)));
            m71108a(f1682aZ, d2 >= 0.0d ? "E" : "W");
            m71108a(f1736ba, m71091c(Math.abs(d2)));
        }
    }

    /* renamed from: a */
    public double m71128a(double d) {
        double a = m71111a(f1738bc, -1.0d);
        int a2 = m71110a(f1737bb, -1);
        if (a < 0.0d || a2 < 0) {
            return d;
        }
        int i = 1;
        if (a2 == 1) {
            i = -1;
        }
        double d2 = i;
        Double.isNaN(d2);
        return a * d2;
    }

    /* renamed from: b */
    public void m71102b(double d) {
        String str = d >= 0.0d ? "0" : "1";
        m71108a(f1738bc, new C0467f(Math.abs(d)).toString());
        m71108a(f1737bb, str);
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public void m71124a(long j) {
        m71108a(f2041x, f1927fF.format(new Date(j)));
        m71108a(f1647R, Long.toString(j % 1000));
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: n */
    public long m71070n() {
        String a = m71112a(f2041x);
        if (a != null && f2024hm.matcher(a).matches()) {
            try {
                Date parse = f1927fF.parse(a, new ParsePosition(0));
                if (parse == null) {
                    return -1L;
                }
                long time = parse.getTime();
                String a2 = m71112a(f1647R);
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
            }
        }
        return -1L;
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
    /* renamed from: o */
    public long m71069o() {
        String a = m71112a(f1761bz);
        String a2 = m71112a(f1739bd);
        if (!(a == null || a2 == null || (!f2024hm.matcher(a).matches() && !f2024hm.matcher(a2).matches()))) {
            try {
                Date parse = f1927fF.parse(a + ' ' + a2, new ParsePosition(0));
                if (parse == null) {
                    return -1L;
                }
                return parse.getTime();
            } catch (IllegalArgumentException unused) {
            }
        }
        return -1L;
    }

    /* renamed from: b */
    private static double m71095b(String str, String str2) {
        try {
            String[] split = str.split(C16737c.f52602r);
            String[] split2 = split[0].split("/");
            double parseDouble = Double.parseDouble(split2[0].trim()) / Double.parseDouble(split2[1].trim());
            String[] split3 = split[1].split("/");
            double parseDouble2 = Double.parseDouble(split3[0].trim()) / Double.parseDouble(split3[1].trim());
            String[] split4 = split[2].split("/");
            double parseDouble3 = parseDouble + (parseDouble2 / 60.0d) + ((Double.parseDouble(split4[0].trim()) / Double.parseDouble(split4[1].trim())) / 3600.0d);
            if (!str2.equals(f1900ef) && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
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
    private String m71091c(double d) {
        long j = (long) d;
        double d2 = j;
        Double.isNaN(d2);
        double d3 = d - d2;
        long j2 = (long) (d3 * 60.0d);
        double d4 = j2;
        Double.isNaN(d4);
        return j + "/1," + j2 + "/1," + Math.round((d3 - (d4 / 60.0d)) * 3600.0d * 1.0E7d) + "/10000000";
    }

    /* renamed from: a */
    private int m71117a(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (m71106a(bArr)) {
            return 4;
        }
        if (m71093b(bArr)) {
            return 9;
        }
        if (m71087c(bArr)) {
            return 7;
        }
        return m71082d(bArr) ? 10 : 0;
    }

    /* renamed from: a */
    private static boolean m71106a(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = f1883eO;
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
    private boolean m71093b(byte[] bArr) throws IOException {
        byte[] bytes = f1966fs.getBytes(Charset.defaultCharset());
        for (int i = 0; i < bytes.length; i++) {
            if (bArr[i] != bytes[i]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    private boolean m71087c(byte[] bArr) throws IOException {
        C0462a aVar = new C0462a(bArr);
        this.f2048ha = m71080e(aVar);
        aVar.m71061a(this.f2048ha);
        short readShort = aVar.readShort();
        aVar.close();
        return readShort == 20306 || readShort == 21330;
    }

    /* renamed from: d */
    private boolean m71082d(byte[] bArr) throws IOException {
        C0462a aVar = new C0462a(bArr);
        this.f2048ha = m71080e(aVar);
        aVar.m71061a(this.f2048ha);
        short readShort = aVar.readShort();
        aVar.close();
        return readShort == 85;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0115, code lost:
        r10.m71061a(r9.f2048ha);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x011a, code lost:
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f7 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m71120a(android.support.p014f.C0460a.C0462a r10, int r11, int r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p014f.C0460a.m71120a(android.support.f.a$a, int, int):void");
    }

    /* renamed from: a */
    private void m71122a(C0462a aVar) throws IOException {
        C0464c cVar;
        m71121a(aVar, aVar.available());
        m71100b(aVar, 0);
        m71084d(aVar, 0);
        m71084d(aVar, 5);
        m71084d(aVar, 4);
        m71098b((InputStream) aVar);
        if (this.f2046gY == 8 && (cVar = this.f2047gZ[1].get(f1642M)) != null) {
            C0462a aVar2 = new C0462a(cVar.f2070c);
            aVar2.m71061a(this.f2048ha);
            aVar2.m71063a(6L);
            m71100b(aVar2, 9);
            C0464c cVar2 = this.f2047gZ[9].get(f1636G);
            if (cVar2 != null) {
                this.f2047gZ[1].put(f1636G, cVar2);
            }
        }
    }

    /* renamed from: b */
    private void m71101b(C0462a aVar) throws IOException {
        aVar.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        aVar.read(bArr);
        aVar.skipBytes(4);
        aVar.read(bArr2);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        m71120a(aVar, i, 5);
        aVar.m71063a(i2);
        aVar.m71061a(ByteOrder.BIG_ENDIAN);
        int readInt = aVar.readInt();
        for (int i3 = 0; i3 < readInt; i3++) {
            int readUnsignedShort = aVar.readUnsignedShort();
            int readUnsignedShort2 = aVar.readUnsignedShort();
            if (readUnsignedShort == f1997ga.f2071a) {
                short readShort = aVar.readShort();
                short readShort2 = aVar.readShort();
                C0464c a = C0464c.m71050a((int) readShort, this.f2048ha);
                C0464c a2 = C0464c.m71050a((int) readShort2, this.f2048ha);
                this.f2047gZ[0].put(f1709b, a);
                this.f2047gZ[0].put(f1656a, a2);
                return;
            }
            aVar.skipBytes(readUnsignedShort2);
        }
    }

    /* renamed from: c */
    private void m71090c(C0462a aVar) throws IOException {
        m71122a(aVar);
        C0464c cVar = this.f2047gZ[1].get(f1642M);
        if (cVar != null) {
            C0462a aVar2 = new C0462a(cVar.f2070c);
            aVar2.m71061a(this.f2048ha);
            byte[] bArr = new byte[f1972fy.length];
            aVar2.readFully(bArr);
            aVar2.m71063a(0L);
            byte[] bArr2 = new byte[f1973fz.length];
            aVar2.readFully(bArr2);
            if (Arrays.equals(bArr, f1972fy)) {
                aVar2.m71063a(8L);
            } else if (Arrays.equals(bArr2, f1973fz)) {
                aVar2.m71063a(12L);
            }
            m71100b(aVar2, 6);
            C0464c cVar2 = this.f2047gZ[7].get(f1718bI);
            C0464c cVar3 = this.f2047gZ[7].get(f1719bJ);
            if (!(cVar2 == null || cVar3 == null)) {
                this.f2047gZ[5].put(f2034q, cVar2);
                this.f2047gZ[5].put(f2035r, cVar3);
            }
            C0464c cVar4 = this.f2047gZ[8].get(f1720bK);
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.m71033d(this.f2048ha);
                if (iArr == null || iArr.length != 4) {
                    Log.w(f1950fc, "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                } else if (iArr[2] > iArr[0] && iArr[3] > iArr[1]) {
                    int i = (iArr[2] - iArr[0]) + 1;
                    int i2 = (iArr[3] - iArr[1]) + 1;
                    if (i < i2) {
                        int i3 = i + i2;
                        i2 = i3 - i2;
                        i = i3 - i2;
                    }
                    C0464c a = C0464c.m71050a(i, this.f2048ha);
                    C0464c a2 = C0464c.m71050a(i2, this.f2048ha);
                    this.f2047gZ[0].put(f1656a, a);
                    this.f2047gZ[0].put(f1709b, a2);
                }
            }
        }
    }

    /* renamed from: d */
    private void m71085d(C0462a aVar) throws IOException {
        m71122a(aVar);
        if (this.f2047gZ[0].get(f1726bQ) != null) {
            m71120a(aVar, this.f2058hk, 5);
        }
        C0464c cVar = this.f2047gZ[0].get(f1725bP);
        C0464c cVar2 = this.f2047gZ[1].get(f1655Z);
        if (cVar != null && cVar2 == null) {
            this.f2047gZ[1].put(f1655Z, cVar);
        }
    }

    /* renamed from: a */
    private void m71114a(InputStream inputStream, OutputStream outputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        C0463b bVar = new C0463b(outputStream, ByteOrder.BIG_ENDIAN);
        if (dataInputStream.readByte() == -1) {
            bVar.m71058a(-1);
            if (dataInputStream.readByte() == -40) {
                bVar.m71058a(-40);
                bVar.m71058a(-1);
                bVar.m71058a(-31);
                m71118a(bVar, 6);
                byte[] bArr = new byte[4096];
                while (dataInputStream.readByte() == -1) {
                    byte readByte = dataInputStream.readByte();
                    if (readByte == -39 || readByte == -38) {
                        bVar.m71058a(-1);
                        bVar.m71058a((int) readByte);
                        m71097b(dataInputStream, bVar);
                        return;
                    } else if (readByte != -31) {
                        bVar.m71058a(-1);
                        bVar.m71058a((int) readByte);
                        int readUnsignedShort = dataInputStream.readUnsignedShort();
                        bVar.m71053c(readUnsignedShort);
                        int i = readUnsignedShort - 2;
                        if (i >= 0) {
                            while (i > 0) {
                                int read = dataInputStream.read(bArr, 0, Math.min(i, bArr.length));
                                if (read >= 0) {
                                    bVar.write(bArr, 0, read);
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
                                } else if (Arrays.equals(bArr2, f1893eY)) {
                                    int i2 = readUnsignedShort2 - 6;
                                    if (dataInputStream.skipBytes(i2) != i2) {
                                        throw new IOException("Invalid length");
                                    }
                                }
                            }
                            bVar.m71058a(-1);
                            bVar.m71058a((int) readByte);
                            bVar.m71053c(readUnsignedShort2 + 2);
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
    private void m71105a(byte[] bArr, int i) throws IOException {
        C0462a aVar = new C0462a(bArr);
        m71121a(aVar, bArr.length);
        m71100b(aVar, i);
    }

    /* renamed from: s */
    private void m71065s() {
        String a = m71112a(f1645P);
        if (a != null && m71112a(f2041x) == null) {
            this.f2047gZ[0].put(f2041x, C0464c.m71038b(a));
        }
        if (m71112a(f1656a) == null) {
            this.f2047gZ[0].put(f1656a, C0464c.m71049a(0L, this.f2048ha));
        }
        if (m71112a(f1709b) == null) {
            this.f2047gZ[0].put(f1709b, C0464c.m71049a(0L, this.f2048ha));
        }
        if (m71112a(f1921f) == null) {
            this.f2047gZ[0].put(f1921f, C0464c.m71049a(0L, this.f2048ha));
        }
        if (m71112a(f1697ao) == null) {
            this.f2047gZ[1].put(f1697ao, C0464c.m71049a(0L, this.f2048ha));
        }
    }

    /* renamed from: e */
    private ByteOrder m71080e(C0462a aVar) throws IOException {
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
    private void m71121a(C0462a aVar, int i) throws IOException {
        this.f2048ha = m71080e(aVar);
        aVar.m71061a(this.f2048ha);
        int readUnsignedShort = aVar.readUnsignedShort();
        int i2 = this.f2046gY;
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

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ed  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m71100b(android.support.p014f.C0460a.C0462a r26, int r27) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 703
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p014f.C0460a.m71100b(android.support.f.a$a, int):void");
    }

    /* renamed from: c */
    private void m71089c(C0462a aVar, int i) throws IOException {
        C0464c cVar;
        C0464c cVar2 = this.f2047gZ[i].get(f1709b);
        C0464c cVar3 = this.f2047gZ[i].get(f1656a);
        if ((cVar2 == null || cVar3 == null) && (cVar = this.f2047gZ[i].get(f2034q)) != null) {
            m71120a(aVar, cVar.m71037b(this.f2048ha), i);
        }
    }

    /* renamed from: f */
    private void m71078f(C0462a aVar) throws IOException {
        HashMap<String, C0464c> hashMap = this.f2047gZ[4];
        C0464c cVar = hashMap.get(f1815d);
        if (cVar != null) {
            this.f2053hf = cVar.m71037b(this.f2048ha);
            int i = this.f2053hf;
            if (i != 1) {
                if (i == 6) {
                    m71119a(aVar, hashMap);
                    return;
                } else if (i != 7) {
                    return;
                }
            }
            if (m71107a((HashMap) hashMap)) {
                m71099b(aVar, hashMap);
                return;
            }
            return;
        }
        this.f2053hf = 6;
        m71119a(aVar, hashMap);
    }

    /* renamed from: a */
    private void m71119a(C0462a aVar, HashMap hashMap) throws IOException {
        int i;
        C0464c cVar = (C0464c) hashMap.get(f2034q);
        C0464c cVar2 = (C0464c) hashMap.get(f2035r);
        if (cVar != null && cVar2 != null) {
            int b = cVar.m71037b(this.f2048ha);
            int min = Math.min(cVar2.m71037b(this.f2048ha), aVar.available() - b);
            int i2 = this.f2046gY;
            if (i2 == 4 || i2 == 9 || i2 == 10) {
                i = this.f2054hg;
            } else {
                if (i2 == 7) {
                    i = this.f2055hh;
                }
                if (b > 0 && min > 0) {
                    this.f2049hb = true;
                    this.f2050hc = b;
                    this.f2051hd = min;
                    if (this.f2044gW == null && this.f2045gX == null) {
                        byte[] bArr = new byte[min];
                        aVar.m71063a(b);
                        aVar.readFully(bArr);
                        this.f2052he = bArr;
                        return;
                    }
                    return;
                }
            }
            b += i;
            if (b > 0) {
            }
        }
    }

    /* renamed from: b */
    private void m71099b(C0462a aVar, HashMap hashMap) throws IOException {
        C0464c cVar = (C0464c) hashMap.get(f2031n);
        C0464c cVar2 = (C0464c) hashMap.get(f2033p);
        if (cVar != null && cVar2 != null) {
            long[] a = m71113a(cVar.m71033d(this.f2048ha));
            long[] a2 = m71113a(cVar2.m71033d(this.f2048ha));
            if (a == null) {
                Log.w(f1950fc, "stripOffsets should not be null.");
            } else if (a2 == null) {
                Log.w(f1950fc, "stripByteCounts should not be null.");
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
                        Log.d(f1950fc, "Invalid strip offset value");
                    }
                    aVar.m71063a(i6);
                    int i7 = i + i6;
                    byte[] bArr2 = new byte[i5];
                    aVar.read(bArr2);
                    i = i7 + i5;
                    System.arraycopy(bArr2, 0, bArr, i2, bArr2.length);
                    i2 += bArr2.length;
                }
                this.f2049hb = true;
                this.f2052he = bArr;
                this.f2051hd = bArr.length;
            }
        }
    }

    /* renamed from: a */
    private boolean m71107a(HashMap hashMap) throws IOException {
        C0464c cVar;
        C0464c cVar2 = (C0464c) hashMap.get(f1762c);
        if (cVar2 == null) {
            return false;
        }
        int[] iArr = (int[]) cVar2.m71033d(this.f2048ha);
        if (Arrays.equals(f1874eF, iArr)) {
            return true;
        }
        if (this.f2046gY != 3 || (cVar = (C0464c) hashMap.get(f1868e)) == null) {
            return false;
        }
        int b = cVar.m71037b(this.f2048ha);
        return (b == 1 && Arrays.equals(iArr, f1876eH)) || (b == 6 && Arrays.equals(iArr, f1874eF));
    }

    /* renamed from: b */
    private boolean m71094b(HashMap hashMap) throws IOException {
        C0464c cVar = (C0464c) hashMap.get(f1709b);
        C0464c cVar2 = (C0464c) hashMap.get(f1656a);
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.m71037b(this.f2048ha) <= 512 && cVar2.m71037b(this.f2048ha) <= 512;
    }

    /* renamed from: b */
    private void m71098b(InputStream inputStream) throws IOException {
        m71125a(0, 5);
        m71125a(0, 4);
        m71125a(5, 4);
        C0464c cVar = this.f2047gZ[1].get(f1638I);
        C0464c cVar2 = this.f2047gZ[1].get(f1639J);
        if (!(cVar == null || cVar2 == null)) {
            this.f2047gZ[0].put(f1656a, cVar);
            this.f2047gZ[0].put(f1709b, cVar2);
        }
        if (this.f2047gZ[4].isEmpty() && m71094b(this.f2047gZ[5])) {
            HashMap<String, C0464c>[] hashMapArr = this.f2047gZ;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap<>();
        }
        if (!m71094b(this.f2047gZ[4])) {
            Log.d(f1950fc, "No image meets the size requirements of a thumbnail image.");
        }
    }

    /* renamed from: d */
    private void m71084d(C0462a aVar, int i) throws IOException {
        C0464c cVar;
        C0464c cVar2;
        C0464c cVar3 = this.f2047gZ[i].get(f1716bG);
        C0464c cVar4 = this.f2047gZ[i].get(f1724bO);
        C0464c cVar5 = this.f2047gZ[i].get(f1722bM);
        C0464c cVar6 = this.f2047gZ[i].get(f1721bL);
        C0464c cVar7 = this.f2047gZ[i].get(f1723bN);
        if (cVar3 != null) {
            if (cVar3.f2068a == 5) {
                C0467f[] fVarArr = (C0467f[]) cVar3.m71033d(this.f2048ha);
                if (fVarArr == null || fVarArr.length != 2) {
                    Log.w(f1950fc, "Invalid crop size values. cropSize=" + Arrays.toString(fVarArr));
                    return;
                }
                cVar2 = C0464c.m71047a(fVarArr[0], this.f2048ha);
                cVar = C0464c.m71047a(fVarArr[1], this.f2048ha);
            } else {
                int[] iArr = (int[]) cVar3.m71033d(this.f2048ha);
                if (iArr == null || iArr.length != 2) {
                    Log.w(f1950fc, "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                cVar2 = C0464c.m71050a(iArr[0], this.f2048ha);
                cVar = C0464c.m71050a(iArr[1], this.f2048ha);
            }
            this.f2047gZ[i].put(f1656a, cVar2);
            this.f2047gZ[i].put(f1709b, cVar);
        } else if (cVar4 == null || cVar5 == null || cVar6 == null || cVar7 == null) {
            m71089c(aVar, i);
        } else {
            int b = cVar4.m71037b(this.f2048ha);
            int b2 = cVar6.m71037b(this.f2048ha);
            int b3 = cVar7.m71037b(this.f2048ha);
            int b4 = cVar5.m71037b(this.f2048ha);
            if (b2 > b && b3 > b4) {
                C0464c a = C0464c.m71050a(b2 - b, this.f2048ha);
                C0464c a2 = C0464c.m71050a(b3 - b4, this.f2048ha);
                this.f2047gZ[i].put(f1709b, a);
                this.f2047gZ[i].put(f1656a, a2);
            }
        }
    }

    /* renamed from: a */
    private int m71118a(C0463b bVar, int i) throws IOException {
        C0465d[][] dVarArr = f1892eX;
        int[] iArr = new int[dVarArr.length];
        int[] iArr2 = new int[dVarArr.length];
        for (C0465d dVar : f2009gm) {
            m71088c(dVar.f2072b);
        }
        m71088c(f2010gn.f2072b);
        m71088c(f2011go.f2072b);
        for (int i2 = 0; i2 < f1892eX.length; i2++) {
            for (Object obj : this.f2047gZ[i2].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.f2047gZ[i2].remove(entry.getKey());
                }
            }
        }
        if (!this.f2047gZ[1].isEmpty()) {
            this.f2047gZ[0].put(f2009gm[1].f2072b, C0464c.m71049a(0L, this.f2048ha));
        }
        if (!this.f2047gZ[2].isEmpty()) {
            this.f2047gZ[0].put(f2009gm[2].f2072b, C0464c.m71049a(0L, this.f2048ha));
        }
        if (!this.f2047gZ[3].isEmpty()) {
            this.f2047gZ[1].put(f2009gm[3].f2072b, C0464c.m71049a(0L, this.f2048ha));
        }
        if (this.f2049hb) {
            this.f2047gZ[4].put(f2010gn.f2072b, C0464c.m71049a(0L, this.f2048ha));
            this.f2047gZ[4].put(f2011go.f2072b, C0464c.m71049a(this.f2051hd, this.f2048ha));
        }
        for (int i3 = 0; i3 < f1892eX.length; i3++) {
            int i4 = 0;
            for (Map.Entry<String, C0464c> entry2 : this.f2047gZ[i3].entrySet()) {
                int a = entry2.getValue().m71052a();
                if (a > 4) {
                    i4 += a;
                }
            }
            iArr2[i3] = iArr2[i3] + i4;
        }
        int i5 = 8;
        for (int i6 = 0; i6 < f1892eX.length; i6++) {
            if (!this.f2047gZ[i6].isEmpty()) {
                iArr[i6] = i5;
                i5 += (this.f2047gZ[i6].size() * 12) + 2 + 4 + iArr2[i6];
            }
        }
        if (this.f2049hb) {
            this.f2047gZ[4].put(f2010gn.f2072b, C0464c.m71049a(i5, this.f2048ha));
            this.f2050hc = i + i5;
            i5 += this.f2051hd;
        }
        int i7 = i5 + 8;
        if (!this.f2047gZ[1].isEmpty()) {
            this.f2047gZ[0].put(f2009gm[1].f2072b, C0464c.m71049a(iArr[1], this.f2048ha));
        }
        if (!this.f2047gZ[2].isEmpty()) {
            this.f2047gZ[0].put(f2009gm[2].f2072b, C0464c.m71049a(iArr[2], this.f2048ha));
        }
        if (!this.f2047gZ[3].isEmpty()) {
            this.f2047gZ[1].put(f2009gm[3].f2072b, C0464c.m71049a(iArr[3], this.f2048ha));
        }
        bVar.m71053c(i7);
        bVar.write(f1893eY);
        bVar.m71055a(this.f2048ha == ByteOrder.BIG_ENDIAN ? f1885eQ : f1884eP);
        bVar.m71056a(this.f2048ha);
        bVar.m71053c(42);
        bVar.m71057a(8L);
        for (int i8 = 0; i8 < f1892eX.length; i8++) {
            if (!this.f2047gZ[i8].isEmpty()) {
                bVar.m71053c(this.f2047gZ[i8].size());
                int size = iArr[i8] + 2 + (this.f2047gZ[i8].size() * 12) + 4;
                for (Map.Entry<String, C0464c> entry3 : this.f2047gZ[i8].entrySet()) {
                    int i9 = f2013gq[i8].get(entry3.getKey()).f2071a;
                    C0464c value = entry3.getValue();
                    int a2 = value.m71052a();
                    bVar.m71053c(i9);
                    bVar.m71053c(value.f2068a);
                    bVar.m71054b(value.f2069b);
                    if (a2 > 4) {
                        bVar.m71057a(size);
                        size += a2;
                    } else {
                        bVar.write(value.f2070c);
                        if (a2 < 4) {
                            while (a2 < 4) {
                                bVar.m71058a(0);
                                a2++;
                            }
                        }
                    }
                }
                if (i8 != 0 || this.f2047gZ[4].isEmpty()) {
                    bVar.m71057a(0L);
                } else {
                    bVar.m71057a(iArr[4]);
                }
                for (Map.Entry<String, C0464c> entry4 : this.f2047gZ[i8].entrySet()) {
                    C0464c value2 = entry4.getValue();
                    if (value2.f2070c.length > 4) {
                        bVar.write(value2.f2070c, 0, value2.f2070c.length);
                    }
                }
            }
        }
        if (this.f2049hb) {
            bVar.write(m71075i());
        }
        bVar.m71056a(ByteOrder.BIG_ENDIAN);
        return i7;
    }

    /* renamed from: d */
    private static Pair<Integer, Integer> m71083d(String str) {
        if (str.contains(C16737c.f52602r)) {
            String[] split = str.split(C16737c.f52602r);
            Pair<Integer, Integer> d = m71083d(split[0]);
            if (((Integer) d.first).intValue() == 2) {
                return d;
            }
            for (int i = 1; i < split.length; i++) {
                Pair<Integer, Integer> d2 = m71083d(split[i]);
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
            String[] split2 = str.split("/");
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
    /* renamed from: android.support.f.a$a */
    /* loaded from: classes3.dex */
    public static class C0462a extends InputStream implements DataInput {

        /* renamed from: a */
        private static final ByteOrder f2060a = ByteOrder.LITTLE_ENDIAN;

        /* renamed from: b */
        private static final ByteOrder f2061b = ByteOrder.BIG_ENDIAN;

        /* renamed from: c */
        private DataInputStream f2062c;

        /* renamed from: d */
        private ByteOrder f2063d;

        /* renamed from: e */
        private final int f2064e;

        /* renamed from: f */
        private int f2065f;

        public C0462a(InputStream inputStream) throws IOException {
            this.f2063d = ByteOrder.BIG_ENDIAN;
            this.f2062c = new DataInputStream(inputStream);
            this.f2064e = this.f2062c.available();
            this.f2065f = 0;
            this.f2062c.mark(this.f2064e);
        }

        public C0462a(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr));
        }

        /* renamed from: a */
        public void m71061a(ByteOrder byteOrder) {
            this.f2063d = byteOrder;
        }

        /* renamed from: a */
        public void m71063a(long j) throws IOException {
            int i = this.f2065f;
            if (i > j) {
                this.f2065f = 0;
                this.f2062c.reset();
                this.f2062c.mark(this.f2064e);
            } else {
                j -= i;
            }
            int i2 = (int) j;
            if (skipBytes(i2) != i2) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        /* renamed from: a */
        public int m71064a() {
            return this.f2065f;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.f2062c.available();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.f2065f++;
            return this.f2062c.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int read = this.f2062c.read(bArr, i, i2);
            this.f2065f += read;
            return read;
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.f2065f++;
            return this.f2062c.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            Log.d(C0460a.f1950fc, "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.f2065f++;
            return this.f2062c.readBoolean();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.f2065f += 2;
            return this.f2062c.readChar();
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.f2065f += 2;
            return this.f2062c.readUTF();
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) throws IOException {
            this.f2065f += i2;
            if (this.f2065f > this.f2064e) {
                throw new EOFException();
            } else if (this.f2062c.read(bArr, i, i2) != i2) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f2065f += bArr.length;
            if (this.f2065f > this.f2064e) {
                throw new EOFException();
            } else if (this.f2062c.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f2065f++;
            if (this.f2065f <= this.f2064e) {
                int read = this.f2062c.read();
                if (read >= 0) {
                    return (byte) read;
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.f2065f += 2;
            if (this.f2065f <= this.f2064e) {
                int read = this.f2062c.read();
                int read2 = this.f2062c.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.f2063d;
                    if (byteOrder == f2060a) {
                        return (short) ((read2 << 8) + read);
                    }
                    if (byteOrder == f2061b) {
                        return (short) ((read << 8) + read2);
                    }
                    throw new IOException("Invalid byte order: " + this.f2063d);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f2065f += 4;
            if (this.f2065f <= this.f2064e) {
                int read = this.f2062c.read();
                int read2 = this.f2062c.read();
                int read3 = this.f2062c.read();
                int read4 = this.f2062c.read();
                if ((read | read2 | read3 | read4) >= 0) {
                    ByteOrder byteOrder = this.f2063d;
                    if (byteOrder == f2060a) {
                        return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                    }
                    if (byteOrder == f2061b) {
                        return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
                    }
                    throw new IOException("Invalid byte order: " + this.f2063d);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) throws IOException {
            int min = Math.min(i, this.f2064e - this.f2065f);
            int i2 = 0;
            while (i2 < min) {
                i2 += this.f2062c.skipBytes(min - i2);
            }
            this.f2065f += i2;
            return i2;
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f2065f += 2;
            if (this.f2065f <= this.f2064e) {
                int read = this.f2062c.read();
                int read2 = this.f2062c.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.f2063d;
                    if (byteOrder == f2060a) {
                        return (read2 << 8) + read;
                    }
                    if (byteOrder == f2061b) {
                        return (read << 8) + read2;
                    }
                    throw new IOException("Invalid byte order: " + this.f2063d);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        /* renamed from: b */
        public long m71060b() throws IOException {
            return readInt() & 4294967295L;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f2065f += 8;
            if (this.f2065f <= this.f2064e) {
                int read = this.f2062c.read();
                int read2 = this.f2062c.read();
                int read3 = this.f2062c.read();
                int read4 = this.f2062c.read();
                int read5 = this.f2062c.read();
                int read6 = this.f2062c.read();
                int read7 = this.f2062c.read();
                int read8 = this.f2062c.read();
                if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
                    ByteOrder byteOrder = this.f2063d;
                    if (byteOrder == f2060a) {
                        return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                    }
                    if (byteOrder == f2061b) {
                        return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
                    }
                    throw new IOException("Invalid byte order: " + this.f2063d);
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
    /* renamed from: android.support.f.a$b */
    /* loaded from: classes3.dex */
    public static class C0463b extends FilterOutputStream {

        /* renamed from: a */
        private final OutputStream f2066a;

        /* renamed from: b */
        private ByteOrder f2067b;

        public C0463b(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f2066a = outputStream;
            this.f2067b = byteOrder;
        }

        /* renamed from: a */
        public void m71056a(ByteOrder byteOrder) {
            this.f2067b = byteOrder;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f2066a.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.f2066a.write(bArr, i, i2);
        }

        /* renamed from: a */
        public void m71058a(int i) throws IOException {
            this.f2066a.write(i);
        }

        /* renamed from: a */
        public void m71055a(short s) throws IOException {
            if (this.f2067b == ByteOrder.LITTLE_ENDIAN) {
                this.f2066a.write((s >>> 0) & 255);
                this.f2066a.write((s >>> 8) & 255);
            } else if (this.f2067b == ByteOrder.BIG_ENDIAN) {
                this.f2066a.write((s >>> 8) & 255);
                this.f2066a.write((s >>> 0) & 255);
            }
        }

        /* renamed from: b */
        public void m71054b(int i) throws IOException {
            if (this.f2067b == ByteOrder.LITTLE_ENDIAN) {
                this.f2066a.write((i >>> 0) & 255);
                this.f2066a.write((i >>> 8) & 255);
                this.f2066a.write((i >>> 16) & 255);
                this.f2066a.write((i >>> 24) & 255);
            } else if (this.f2067b == ByteOrder.BIG_ENDIAN) {
                this.f2066a.write((i >>> 24) & 255);
                this.f2066a.write((i >>> 16) & 255);
                this.f2066a.write((i >>> 8) & 255);
                this.f2066a.write((i >>> 0) & 255);
            }
        }

        /* renamed from: c */
        public void m71053c(int i) throws IOException {
            m71055a((short) i);
        }

        /* renamed from: a */
        public void m71057a(long j) throws IOException {
            m71054b((int) j);
        }
    }

    /* renamed from: a */
    private void m71125a(int i, int i2) throws IOException {
        if (!this.f2047gZ[i].isEmpty() && !this.f2047gZ[i2].isEmpty()) {
            C0464c cVar = this.f2047gZ[i].get(f1709b);
            C0464c cVar2 = this.f2047gZ[i].get(f1656a);
            C0464c cVar3 = this.f2047gZ[i2].get(f1709b);
            C0464c cVar4 = this.f2047gZ[i2].get(f1656a);
            if (cVar != null && cVar2 != null && cVar3 != null && cVar4 != null) {
                int b = cVar.m71037b(this.f2048ha);
                int b2 = cVar2.m71037b(this.f2048ha);
                int b3 = cVar3.m71037b(this.f2048ha);
                int b4 = cVar4.m71037b(this.f2048ha);
                if (b < b3 && b2 < b4) {
                    HashMap<String, C0464c>[] hashMapArr = this.f2047gZ;
                    HashMap<String, C0464c> hashMap = hashMapArr[i];
                    hashMapArr[i] = hashMapArr[i2];
                    hashMapArr[i2] = hashMap;
                }
            }
        }
    }

    /* renamed from: a */
    private static void m71116a(Closeable closeable) {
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
    private static int m71097b(InputStream inputStream, OutputStream outputStream) throws IOException {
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
    private static long[] m71113a(Object obj) {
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
