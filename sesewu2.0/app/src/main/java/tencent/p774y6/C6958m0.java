package tencent.p774y6;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.umeng.commonsdk.proguard.TType;
import com.umeng.commonsdk.proguard.UMCommonContent;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tencent.p060b9.C1048c;
import tencent.p583s1.outline;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: Util.java */
/* renamed from: tencent.y6.m0 */
/* loaded from: classes.dex */
public final class C6958m0 {

    /* renamed from: a */
    public static final int f26345a;

    /* renamed from: b */
    public static final String f26346b;

    /* renamed from: c */
    public static final String f26347c;

    /* renamed from: d */
    public static final String f26348d;

    /* renamed from: e */
    public static final String f26349e;

    /* renamed from: f */
    public static final byte[] f26350f;

    /* renamed from: g */
    public static final Pattern f26351g;

    /* renamed from: h */
    public static final Pattern f26352h;

    /* renamed from: i */
    public static final Pattern f26353i;

    /* renamed from: j */
    public static final Pattern f26354j;

    /* renamed from: k */
    public static HashMap<String, String> f26355k;

    /* renamed from: l */
    public static final String[] f26356l;

    /* renamed from: m */
    public static final String[] f26357m;

    /* renamed from: n */
    public static final int[] f26358n;

    /* renamed from: o */
    public static final int[] f26359o;

    static {
        int i;
        String str = Build.VERSION.CODENAME;
        if ("S".equals(str)) {
            i = 31;
        } else {
            i = "R".equals(str) ? 30 : Build.VERSION.SDK_INT;
        }
        f26345a = i;
        String str2 = Build.DEVICE;
        f26346b = str2;
        String str3 = Build.MANUFACTURER;
        f26347c = str3;
        String str4 = Build.MODEL;
        f26348d = str4;
        StringBuilder R = outline.m3648R(outline.m3657I(str3, outline.m3657I(str4, outline.m3657I(str2, 17))), str2, ", ", str4, ", ");
        R.append(str3);
        R.append(", ");
        R.append(i);
        f26349e = R.toString();
        f26350f = new byte[0];
        f26351g = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        f26352h = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f26353i = Pattern.compile("%([A-Fa-f0-9]{2})");
        f26354j = Pattern.compile(".*\\.isml?(?:/(manifest(.*))?)?");
        f26356l = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", UMCommonContent.f4340ac, "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f26357m = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f26358n = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f26359o = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, UMErrorCode.E_UM_BE_DEFLATE_FAILED, 119, 126, 121, 108, 107, 98, UMErrorCode.E_UM_BE_SAVE_FAILED, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, NeuQuant.maxnetpos, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, UMErrorCode.E_UM_BE_CREATE_FAILED, 104, 97, 102, 115, 116, 125, IjkMediaMeta.FF_PROFILE_H264_HIGH_422, 137, 142, 135, RecyclerView.AbstractC0155d0.FLAG_IGNORE, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, UMErrorCode.E_UM_BE_FILE_OVERSIZE, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, UMErrorCode.E_UM_BE_RAW_OVERSIZE, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 243};
    }

    /* renamed from: A */
    public static String m652A(StringBuilder sb, Formatter formatter, long j) {
        if (j == -9223372036854775807L) {
            j = 0;
        }
        String str = j < 0 ? "-" : "";
        long abs = (Math.abs(j) + 500) / 1000;
        long j2 = abs % 60;
        long j3 = (abs / 60) % 60;
        long j4 = abs / 3600;
        sb.setLength(0);
        return j4 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j4), Long.valueOf(j3), Long.valueOf(j2)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j3), Long.valueOf(j2)).toString();
    }

    /* renamed from: B */
    public static String m651B(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e) {
            Log.m585b("Util", str.length() != 0 ? "Failed to read system property ".concat(str) : new String("Failed to read system property "), e);
            return null;
        }
    }

    /* renamed from: C */
    public static String m650C(Context context, String str) {
        String str2;
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "?";
        }
        String str3 = Build.VERSION.RELEASE;
        return outline.m3652N(outline.m3648R(outline.m3657I(str3, outline.m3657I(str2, outline.m3657I(str, 38))), str, "/", str2, " (Linux;Android "), str3, ") ", "ExoPlayerLib/2.14.2");
    }

    /* renamed from: D */
    public static byte[] m649D(String str) {
        return str.getBytes(C1048c.f5976c);
    }

    /* renamed from: E */
    public static int m648E(String str) {
        String w0 = AnimatorSetCompat.m2309w0(str);
        if (w0.endsWith(".mpd")) {
            return 0;
        }
        if (w0.endsWith(".m3u8")) {
            return 2;
        }
        Matcher matcher = f26354j.matcher(w0);
        if (!matcher.matches()) {
            return 4;
        }
        String group = matcher.group(2);
        if (group == null) {
            return 1;
        }
        if (group.contains("format=mpd-time-csf")) {
            return 0;
        }
        return group.contains("format=m3u8-aapl") ? 2 : 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
        return false;
     */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m647F(tencent.p774y6.ParsableByteArray r3, tencent.p774y6.ParsableByteArray r4, java.util.zip.Inflater r5) {
        /*
            int r0 = r3.m730a()
            r1 = 0
            if (r0 > 0) goto L8
            return r1
        L8:
            byte[] r0 = r4.f26283a
            int r0 = r0.length
            int r2 = r3.m730a()
            if (r0 >= r2) goto L1a
            int r0 = r3.m730a()
            int r0 = r0 * 2
            r4.m729b(r0)
        L1a:
            if (r5 != 0) goto L21
            java.util.zip.Inflater r5 = new java.util.zip.Inflater
            r5.<init>()
        L21:
            byte[] r0 = r3.f26283a
            int r2 = r3.f26284b
            int r3 = r3.m730a()
            r5.setInput(r0, r2, r3)
            r3 = r1
        L2d:
            byte[] r0 = r4.f26283a     // Catch: java.lang.Throwable -> L61 java.util.zip.DataFormatException -> L66
            int r2 = r0.length     // Catch: java.lang.Throwable -> L61 java.util.zip.DataFormatException -> L66
            int r2 = r2 - r3
            int r0 = r5.inflate(r0, r3, r2)     // Catch: java.lang.Throwable -> L61 java.util.zip.DataFormatException -> L66
            int r3 = r3 + r0
            boolean r0 = r5.finished()     // Catch: java.lang.Throwable -> L61 java.util.zip.DataFormatException -> L66
            if (r0 == 0) goto L44
            r4.m733D(r3)     // Catch: java.lang.Throwable -> L61 java.util.zip.DataFormatException -> L66
            r3 = 1
            r5.reset()
            return r3
        L44:
            boolean r0 = r5.needsDictionary()     // Catch: java.lang.Throwable -> L61 java.util.zip.DataFormatException -> L66
            if (r0 != 0) goto L5d
            boolean r0 = r5.needsInput()     // Catch: java.lang.Throwable -> L61 java.util.zip.DataFormatException -> L66
            if (r0 == 0) goto L51
            goto L5d
        L51:
            byte[] r0 = r4.f26283a     // Catch: java.lang.Throwable -> L61 java.util.zip.DataFormatException -> L66
            int r2 = r0.length     // Catch: java.lang.Throwable -> L61 java.util.zip.DataFormatException -> L66
            if (r3 != r2) goto L2d
            int r0 = r0.length     // Catch: java.lang.Throwable -> L61 java.util.zip.DataFormatException -> L66
            int r0 = r0 * 2
            r4.m729b(r0)     // Catch: java.lang.Throwable -> L61 java.util.zip.DataFormatException -> L66
            goto L2d
        L5d:
            r5.reset()
            return r1
        L61:
            r3 = move-exception
            r5.reset()
            throw r3
        L66:
            r5.reset()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p774y6.C6958m0.m647F(tencent.y6.b0, tencent.y6.b0, java.util.zip.Inflater):boolean");
    }

    /* renamed from: G */
    public static boolean m646G(int i) {
        return i == 536870912 || i == 805306368 || i == 4;
    }

    /* renamed from: H */
    public static boolean m645H(int i) {
        return i == 3 || i == 2 || i == 268435456 || i == 536870912 || i == 805306368 || i == 4;
    }

    /* renamed from: I */
    public static boolean m644I(int i) {
        return i == 10 || i == 13;
    }

    /* renamed from: J */
    public static boolean m643J(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    /* renamed from: K */
    public static String m642K(String str) {
        if (str == null) {
            return null;
        }
        String replace = str.replace('_', '-');
        if (!replace.isEmpty() && !replace.equals("und")) {
            str = replace;
        }
        String w0 = AnimatorSetCompat.m2309w0(str);
        int i = 0;
        String str2 = m634S(w0, "-")[0];
        if (f26355k == null) {
            String[] iSOLanguages = Locale.getISOLanguages();
            HashMap<String, String> hashMap = new HashMap<>(iSOLanguages.length + f26356l.length);
            for (String str3 : iSOLanguages) {
                try {
                    String iSO3Language = new Locale(str3).getISO3Language();
                    if (!TextUtils.isEmpty(iSO3Language)) {
                        hashMap.put(iSO3Language, str3);
                    }
                } catch (MissingResourceException unused) {
                }
            }
            int i2 = 0;
            while (true) {
                String[] strArr = f26356l;
                if (i2 >= strArr.length) {
                    break;
                }
                hashMap.put(strArr[i2], strArr[i2 + 1]);
                i2 += 2;
            }
            f26355k = hashMap;
        }
        String str4 = f26355k.get(str2);
        if (str4 != null) {
            String valueOf = String.valueOf(w0.substring(str2.length()));
            w0 = valueOf.length() != 0 ? str4.concat(valueOf) : new String(str4);
            str2 = str4;
        }
        if (!("no".equals(str2) || UMCommonContent.f4354aq.equals(str2) || "zh".equals(str2))) {
            return w0;
        }
        while (true) {
            String[] strArr2 = f26357m;
            if (i >= strArr2.length) {
                return w0;
            }
            if (w0.startsWith(strArr2[i])) {
                String valueOf2 = String.valueOf(strArr2[i + 1]);
                String valueOf3 = String.valueOf(w0.substring(strArr2[i].length()));
                return valueOf3.length() != 0 ? valueOf2.concat(valueOf3) : new String(valueOf2);
            }
            i += 2;
        }
    }

    /* renamed from: L */
    public static <T> T[] m641L(T[] tArr, int i) {
        C5817h0.m2460f(i <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i);
    }

    /* renamed from: M */
    public static long m640M(String str) {
        Matcher matcher = f26351g.matcher(str);
        if (!matcher.matches()) {
            String valueOf = String.valueOf(str);
            throw new ParserException(valueOf.length() != 0 ? "Invalid date/time format: ".concat(valueOf) : new String("Invalid date/time format: "));
        }
        int i = 0;
        if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
            i = Integer.parseInt(matcher.group(13)) + (Integer.parseInt(matcher.group(12)) * 60);
            if ("-".equals(matcher.group(11))) {
                i *= -1;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
        gregorianCalendar.clear();
        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
        if (!TextUtils.isEmpty(matcher.group(8))) {
            String valueOf2 = String.valueOf(matcher.group(8));
            gregorianCalendar.set(14, new BigDecimal(valueOf2.length() != 0 ? "0.".concat(valueOf2) : new String("0.")).movePointRight(3).intValue());
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        return i != 0 ? timeInMillis - (i * 60000) : timeInMillis;
    }

    /* renamed from: N */
    public static boolean m639N(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    /* renamed from: O */
    public static <T> void m638O(List<T> list, int i, int i2) {
        if (i < 0 || i2 > list.size() || i > i2) {
            throw new IllegalArgumentException();
        } else if (i != i2) {
            list.subList(i, i2).clear();
        }
    }

    /* renamed from: P */
    public static long m637P(long j, long j2, long j3) {
        int i = (j3 > j2 ? 1 : (j3 == j2 ? 0 : -1));
        if (i >= 0 && j3 % j2 == 0) {
            return j / (j3 / j2);
        }
        if (i < 0 && j2 % j3 == 0) {
            return (j2 / j3) * j;
        }
        return (long) (j * (j2 / j3));
    }

    /* renamed from: Q */
    public static void m636Q(long[] jArr, long j, long j2) {
        int i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
        int i2 = 0;
        if (i >= 0 && j2 % j == 0) {
            long j3 = j2 / j;
            while (i2 < jArr.length) {
                jArr[i2] = jArr[i2] / j3;
                i2++;
            }
        } else if (i >= 0 || j % j2 != 0) {
            double d = j / j2;
            while (i2 < jArr.length) {
                jArr[i2] = (long) (jArr[i2] * d);
                i2++;
            }
        } else {
            long j4 = j / j2;
            while (i2 < jArr.length) {
                jArr[i2] = jArr[i2] * j4;
                i2++;
            }
        }
    }

    /* renamed from: R */
    public static String[] m635R(String str, String str2) {
        return str.split(str2, -1);
    }

    /* renamed from: S */
    public static String[] m634S(String str, String str2) {
        return str.split(str2, 2);
    }

    /* renamed from: T */
    public static String[] m633T(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : m635R(str.trim(), "(\\s*,\\s*)");
    }

    /* renamed from: U */
    public static boolean m632U(SQLiteDatabase sQLiteDatabase, String str) {
        return DatabaseUtils.queryNumEntries(sQLiteDatabase, "sqlite_master", "tbl_name = ?", new String[]{str}) > 0;
    }

    /* renamed from: V */
    public static byte[] m631V(InputStream inputStream) {
        byte[] bArr = new byte[RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    /* renamed from: W */
    public static String m630W(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            sb.append(Character.forDigit((bArr[i] >> 4) & 15, 16));
            sb.append(Character.forDigit(bArr[i] & TType.f4285m, 16));
        }
        return sb.toString();
    }

    /* renamed from: X */
    public static long m629X(int i) {
        return i & 4294967295L;
    }

    /* renamed from: a */
    public static boolean m628a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* renamed from: b */
    public static int m627b(long[] jArr, long j, boolean z, boolean z2) {
        int i;
        int binarySearch = Arrays.binarySearch(jArr, j);
        if (binarySearch < 0) {
            i = ~binarySearch;
        } else {
            do {
                binarySearch++;
                if (binarySearch >= jArr.length) {
                    break;
                }
            } while (jArr[binarySearch] == j);
            i = z ? binarySearch - 1 : binarySearch;
        }
        return z2 ? Math.min(jArr.length - 1, i) : i;
    }

    /* renamed from: c */
    public static int m626c(LongArray vVar, long j, boolean z, boolean z2) {
        int i;
        int i2 = vVar.f26391a - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            if (vVar.m581b(i4) < j) {
                i3 = i4 + 1;
            } else {
                i2 = i4 - 1;
            }
        }
        if (z && (i = i2 + 1) < vVar.f26391a && vVar.m581b(i) == j) {
            return i;
        }
        if (!z2 || i2 != -1) {
            return i2;
        }
        return 0;
    }

    /* renamed from: d */
    public static <T extends Comparable<? super T>> int m625d(List<? extends Comparable<? super T>> list, T t, boolean z, boolean z2) {
        int i;
        int binarySearch = Collections.binarySearch(list, t);
        if (binarySearch < 0) {
            i = -(binarySearch + 2);
        } else {
            do {
                binarySearch--;
                if (binarySearch < 0) {
                    break;
                }
            } while (list.get(binarySearch).compareTo(t) == 0);
            i = z ? binarySearch + 1 : binarySearch;
        }
        return z2 ? Math.max(0, i) : i;
    }

    /* renamed from: e */
    public static int m624e(int[] iArr, int i, boolean z, boolean z2) {
        int i2;
        int binarySearch = Arrays.binarySearch(iArr, i);
        if (binarySearch < 0) {
            i2 = -(binarySearch + 2);
        } else {
            do {
                binarySearch--;
                if (binarySearch < 0) {
                    break;
                }
            } while (iArr[binarySearch] == i);
            i2 = z ? binarySearch + 1 : binarySearch;
        }
        return z2 ? Math.max(0, i2) : i2;
    }

    /* renamed from: f */
    public static int m623f(long[] jArr, long j, boolean z, boolean z2) {
        int i;
        int binarySearch = Arrays.binarySearch(jArr, j);
        if (binarySearch < 0) {
            i = -(binarySearch + 2);
        } else {
            do {
                binarySearch--;
                if (binarySearch < 0) {
                    break;
                }
            } while (jArr[binarySearch] == j);
            i = z ? binarySearch + 1 : binarySearch;
        }
        return z2 ? Math.max(0, i) : i;
    }

    /* renamed from: g */
    public static int m622g(int i, int i2) {
        return ((i + i2) - 1) / i2;
    }

    /* renamed from: h */
    public static float m621h(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }

    /* renamed from: i */
    public static int m620i(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i, i3));
    }

    /* renamed from: j */
    public static long m619j(long j, long j2, long j3) {
        return Math.max(j2, Math.min(j, j3));
    }

    /* renamed from: k */
    public static boolean m618k(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (m628a(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public static Handler m617l() {
        return m616m(null);
    }

    /* renamed from: m */
    public static Handler m616m(Handler.Callback callback) {
        Looper myLooper = Looper.myLooper();
        C5817h0.m2418v(myLooper);
        return new Handler(myLooper, callback);
    }

    /* renamed from: n */
    public static String m615n(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: o */
    public static String m614o(byte[] bArr) {
        return new String(bArr, C1048c.f5976c);
    }

    /* renamed from: p */
    public static String m613p(byte[] bArr, int i, int i2) {
        return new String(bArr, i, i2, C1048c.f5976c);
    }

    /* renamed from: q */
    public static int m612q(int i) {
        switch (i) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                int i2 = f26345a;
                return (i2 < 23 && i2 < 21) ? 0 : 6396;
            default:
                return 0;
        }
    }

    /* renamed from: r */
    public static int m611r(String str, int i) {
        int i2 = 0;
        for (String str2 : m633T(str)) {
            if (i == MimeTypes.m569i(MimeTypes.m573e(str2))) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: s */
    public static String m610s(String str, int i) {
        String[] T = m633T(str);
        if (T.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : T) {
            if (i == MimeTypes.m569i(MimeTypes.m573e(str2))) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str2);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    /* renamed from: t */
    public static Looper m609t() {
        Looper myLooper = Looper.myLooper();
        return myLooper != null ? myLooper : Looper.getMainLooper();
    }

    /* renamed from: u */
    public static long m608u(long j, float f) {
        return f == 1.0f ? j : Math.round(j * f);
    }

    /* renamed from: v */
    public static long m607v(long j) {
        if (j == -9223372036854775807L) {
            return System.currentTimeMillis();
        }
        return j + SystemClock.elapsedRealtime();
    }

    /* renamed from: w */
    public static int m606w(int i) {
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 2;
        }
        if (i != 24) {
            return i != 32 ? 0 : 805306368;
        }
        return 536870912;
    }

    /* renamed from: x */
    public static int m605x(int i, int i2) {
        if (i != 2) {
            if (i == 3) {
                return i2;
            }
            if (i != 4) {
                if (i != 268435456) {
                    if (i == 536870912) {
                        return i2 * 3;
                    }
                    if (i != 805306368) {
                        throw new IllegalArgumentException();
                    }
                }
            }
            return i2 * 4;
        }
        return i2 * 2;
    }

    /* renamed from: y */
    public static long m604y(long j, float f) {
        return f == 1.0f ? j : Math.round(j / f);
    }

    /* renamed from: z */
    public static int m603z(int i) {
        if (i == 13) {
            return 1;
        }
        switch (i) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            default:
                return 3;
        }
    }
}
