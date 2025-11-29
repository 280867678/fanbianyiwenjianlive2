package p063c.p118i.p119a.p120a.p165p2;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.arialyy.aria.core.command.NormalCmdFactory;
import com.arialyy.aria.core.listener.ISchedulers;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.p381uc.crashsdk.export.CrashStatKey;
import com.taobao.sophix.PatchStatus;
import com.umeng.analytics.pro.C6448am;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p182b.p183a.C2623c;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.p2.p0 */
/* loaded from: classes.dex */
public final class C2458p0 {

    /* renamed from: a */
    public static final int f10466a;

    /* renamed from: b */
    public static final String f10467b;

    /* renamed from: c */
    public static final String f10468c;

    /* renamed from: d */
    public static final String f10469d;

    /* renamed from: e */
    public static final String f10470e;

    /* renamed from: f */
    public static final byte[] f10471f;

    /* renamed from: g */
    private static final Pattern f10472g;

    /* renamed from: h */
    private static final Pattern f10473h;

    /* renamed from: i */
    private static final Pattern f10474i;

    /* renamed from: j */
    private static final Pattern f10475j;

    /* renamed from: k */
    private static HashMap<String, String> f10476k;

    /* renamed from: l */
    private static final String[] f10477l;

    /* renamed from: m */
    private static final String[] f10478m;

    /* renamed from: n */
    private static final int[] f10479n;

    /* renamed from: o */
    private static final int[] f10480o;

    static {
        String str = Build.VERSION.CODENAME;
        int i = "S".equals(str) ? 31 : "R".equals(str) ? 30 : Build.VERSION.SDK_INT;
        f10466a = i;
        String str2 = Build.DEVICE;
        f10467b = str2;
        String str3 = Build.MANUFACTURER;
        f10468c = str3;
        String str4 = Build.MODEL;
        f10469d = str4;
        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 17 + String.valueOf(str4).length() + String.valueOf(str3).length());
        sb.append(str2);
        sb.append(", ");
        sb.append(str4);
        sb.append(", ");
        sb.append(str3);
        sb.append(", ");
        sb.append(i);
        f10470e = sb.toString();
        f10471f = new byte[0];
        f10472g = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        f10473h = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f10474i = Pattern.compile("%([A-Fa-f0-9]{2})");
        f10475j = Pattern.compile(".*\\.isml?(?:/(manifest(.*))?)?");
        f10477l = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", C6448am.f24002ae, "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f10478m = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f10479n = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f10480o = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, ISchedulers.IS_SUB_TASK, 196, 195, 202, 205, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 151, 158, 153, 140, 139, 130, PatchStatus.CODE_LOAD_LIB_JSON, 168, 175, ISchedulers.SUB_RUNNING, 161, 180, 179, NormalCmdFactory.TASK_RESTART, 189, 199, 192, CrashStatKey.LOG_UPLOAD_ENCRYPT_COUNT, 206, 219, 220, 213, ISchedulers.IS_M3U8_PEER, 255, 248, 241, 246, 227, 228, 237, 234, NormalCmdFactory.TASK_STOP_ALL, 176, NormalCmdFactory.TASK_CANCEL_ALL, 190, 171, 172, ISchedulers.SUB_FAIL, 162, 143, PatchStatus.CODE_LOAD_LIB_INJECT, 129, PatchStatus.CODE_LOAD_LIB_LOST, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, PatchStatus.CODE_LOAD_LIB_NS, 142, PatchStatus.CODE_LOAD_LIB_UNZIP, 128, 149, 146, 155, 156, 177, NormalCmdFactory.TASK_HIGHEST_PRIORITY, 191, NormalCmdFactory.TASK_RESUME_ALL, 173, 170, ISchedulers.SUB_STOP, ISchedulers.SUB_CANCEL, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, ISchedulers.SUB_COMPLETE, 178, NormalCmdFactory.TASK_STOP, 188, 187, 150, 145, 152, 159, 138, 141, PatchStatus.CODE_LOAD_LIB_CPUABIS, PatchStatus.CODE_LOAD_LIB_UNDEFINED, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, IjkMediaMeta.f31227x603ddd05, 243};
    }

    /* renamed from: A */
    private static HashMap<String, String> m11894A() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap<String, String> hashMap = new HashMap<>(iSOLanguages.length + f10477l.length);
        int i = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    hashMap.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = f10477l;
            if (i < strArr.length) {
                hashMap.put(strArr[i], strArr[i + 1]);
                i += 2;
            } else {
                return hashMap;
            }
        }
    }

    /* renamed from: A0 */
    public static <T> T[] m11895A0(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, tArr.length + tArr2.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    /* renamed from: B */
    public static Uri m11896B(Uri uri) {
        String m11935U0 = m11935U0(uri.getPath());
        if (m11935U0 == null) {
            return uri;
        }
        Matcher matcher = f10475j.matcher(m11935U0);
        return (!matcher.matches() || matcher.group(1) != null) ? uri : Uri.withAppendedPath(uri, "Manifest");
    }

    /* renamed from: B0 */
    public static <T> T[] m11897B0(T[] tArr, int i) {
        C2427f.m11762a(i <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i);
    }

    /* renamed from: C */
    public static String m11898C(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: C0 */
    public static <T> T[] m11899C0(T[] tArr, int i, int i2) {
        boolean z = true;
        C2427f.m11762a(i >= 0);
        if (i2 > tArr.length) {
            z = false;
        }
        C2427f.m11762a(z);
        return (T[]) Arrays.copyOfRange(tArr, i, i2);
    }

    /* renamed from: D */
    public static String m11900D(byte[] bArr) {
        return new String(bArr, C2623c.f11982c);
    }

    /* renamed from: D0 */
    public static long m11901D0(String str) {
        Matcher matcher = f10472g.matcher(str);
        if (!matcher.matches()) {
            String valueOf = String.valueOf(str);
            throw new C1834h1(valueOf.length() != 0 ? "Invalid date/time format: ".concat(valueOf) : new String("Invalid date/time format: "));
        }
        int i = 0;
        if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
            i = (Integer.parseInt(matcher.group(12)) * 60) + Integer.parseInt(matcher.group(13));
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

    /* renamed from: E */
    public static String m11902E(byte[] bArr, int i, int i2) {
        return new String(bArr, i, i2, C2623c.f11982c);
    }

    /* renamed from: E0 */
    public static long m11903E0(String str) {
        Matcher matcher = f10473h.matcher(str);
        if (matcher.matches()) {
            boolean isEmpty = true ^ TextUtils.isEmpty(matcher.group(1));
            String group = matcher.group(3);
            double d = 0.0d;
            double parseDouble = group != null ? Double.parseDouble(group) * 3.1556908E7d : 0.0d;
            String group2 = matcher.group(5);
            double parseDouble2 = parseDouble + (group2 != null ? Double.parseDouble(group2) * 2629739.0d : 0.0d);
            String group3 = matcher.group(7);
            double parseDouble3 = parseDouble2 + (group3 != null ? Double.parseDouble(group3) * 86400.0d : 0.0d);
            String group4 = matcher.group(10);
            double parseDouble4 = parseDouble3 + (group4 != null ? Double.parseDouble(group4) * 3600.0d : 0.0d);
            String group5 = matcher.group(12);
            double parseDouble5 = parseDouble4 + (group5 != null ? Double.parseDouble(group5) * 60.0d : 0.0d);
            String group6 = matcher.group(14);
            if (group6 != null) {
                d = Double.parseDouble(group6);
            }
            long j = (long) ((parseDouble5 + d) * 1000.0d);
            return isEmpty ? -j : j;
        }
        return (long) (Double.parseDouble(str) * 3600.0d * 1000.0d);
    }

    /* renamed from: F */
    public static int m11904F(int i) {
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
                int i2 = f10466a;
                return (i2 < 23 && i2 < 21) ? 0 : 6396;
            default:
                return 0;
        }
    }

    /* renamed from: F0 */
    public static boolean m11905F0(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    /* renamed from: G */
    public static int m11906G(ByteBuffer byteBuffer, int i) {
        int i2 = byteBuffer.getInt(i);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i2 : Integer.reverseBytes(i2);
    }

    /* renamed from: G0 */
    public static boolean m11907G0(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    /* renamed from: H */
    public static byte[] m11908H(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) ((Character.digit(str.charAt(i2), 16) << 4) + Character.digit(str.charAt(i2 + 1), 16));
        }
        return bArr;
    }

    /* renamed from: H0 */
    public static <T> void m11909H0(List<T> list, int i, int i2) {
        if (i < 0 || i2 > list.size() || i > i2) {
            throw new IllegalArgumentException();
        }
        if (i == i2) {
            return;
        }
        list.subList(i, i2).clear();
    }

    /* renamed from: I */
    public static int m11910I(String str, int i) {
        int i2 = 0;
        for (String str2 : m11925P0(str)) {
            if (i == C2470x.m12076n(str2)) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: I0 */
    public static long m11911I0(long j, long j2, long j3) {
        int i = (j3 > j2 ? 1 : (j3 == j2 ? 0 : -1));
        if (i < 0 || j3 % j2 != 0) {
            if (i < 0 && j2 % j3 == 0) {
                return j * (j2 / j3);
            }
            return (long) (j * (j2 / j3));
        }
        return j / (j3 / j2);
    }

    /* renamed from: J */
    public static String m11912J(String str, int i) {
        String[] m11925P0 = m11925P0(str);
        if (m11925P0.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : m11925P0) {
            if (i == C2470x.m12076n(str2)) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str2);
            }
        }
        if (sb.length() <= 0) {
            return null;
        }
        return sb.toString();
    }

    /* renamed from: J0 */
    public static long[] m11913J0(List<Long> list, long j, long j2) {
        int size = list.size();
        long[] jArr = new long[size];
        int i = 0;
        int i2 = (j2 > j ? 1 : (j2 == j ? 0 : -1));
        if (i2 >= 0 && j2 % j == 0) {
            long j3 = j2 / j;
            while (i < size) {
                jArr[i] = list.get(i).longValue() / j3;
                i++;
            }
        } else if (i2 >= 0 || j % j2 != 0) {
            double d = j / j2;
            while (i < size) {
                jArr[i] = (long) (list.get(i).longValue() * d);
                i++;
            }
        } else {
            long j4 = j / j2;
            while (i < size) {
                jArr[i] = list.get(i).longValue() * j4;
                i++;
            }
        }
        return jArr;
    }

    /* renamed from: K */
    public static String m11914K(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < objArr.length; i++) {
            sb.append(objArr[i].getClass().getSimpleName());
            if (i < objArr.length - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    /* renamed from: K0 */
    public static void m11915K0(long[] jArr, long j, long j2) {
        int i = 0;
        int i2 = (j2 > j ? 1 : (j2 == j ? 0 : -1));
        if (i2 >= 0 && j2 % j == 0) {
            long j3 = j2 / j;
            while (i < jArr.length) {
                jArr[i] = jArr[i] / j3;
                i++;
            }
        } else if (i2 >= 0 || j % j2 != 0) {
            double d = j / j2;
            while (i < jArr.length) {
                jArr[i] = (long) (jArr[i] * d);
                i++;
            }
        } else {
            long j4 = j / j2;
            while (i < jArr.length) {
                jArr[i] = jArr[i] * j4;
                i++;
            }
        }
    }

    /* renamed from: L */
    public static String m11916L(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return m11939W0(networkCountryIso);
            }
        }
        return m11939W0(Locale.getDefault().getCountry());
    }

    /* renamed from: L0 */
    public static void m11917L0(Throwable th) {
        m11919M0(th);
    }

    /* renamed from: M */
    public static Point m11918M(Context context) {
        return m11920N(context, ((WindowManager) C2427f.m11766e((WindowManager) context.getSystemService("window"))).getDefaultDisplay());
    }

    /* renamed from: M0 */
    private static <T extends Throwable> void m11919M0(Throwable th) {
        throw th;
    }

    /* renamed from: N */
    public static Point m11920N(Context context, Display display) {
        int i = f10466a;
        if (i <= 29 && display.getDisplayId() == 0 && m11983s0(context)) {
            if ("Sony".equals(f10468c) && f10469d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
            String m11961h0 = m11961h0(i < 28 ? "sys.display-size" : "vendor.display-size");
            if (!TextUtils.isEmpty(m11961h0)) {
                try {
                    String[] m11921N0 = m11921N0(m11961h0.trim(), "x");
                    if (m11921N0.length == 2) {
                        int parseInt = Integer.parseInt(m11921N0[0]);
                        int parseInt2 = Integer.parseInt(m11921N0[1]);
                        if (parseInt > 0 && parseInt2 > 0) {
                            return new Point(parseInt, parseInt2);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                String valueOf = String.valueOf(m11961h0);
                C2467u.m12049c("Util", valueOf.length() != 0 ? "Invalid display size: ".concat(valueOf) : new String("Invalid display size: "));
            }
        }
        Point point = new Point();
        int i2 = f10466a;
        if (i2 >= 23) {
            m11928R(display, point);
        } else if (i2 >= 17) {
            m11926Q(display, point);
        } else {
            m11924P(display, point);
        }
        return point;
    }

    /* renamed from: N0 */
    public static String[] m11921N0(String str, String str2) {
        return str.split(str2, -1);
    }

    /* renamed from: O */
    public static Looper m11922O() {
        Looper myLooper = Looper.myLooper();
        return myLooper != null ? myLooper : Looper.getMainLooper();
    }

    /* renamed from: O0 */
    public static String[] m11923O0(String str, String str2) {
        return str.split(str2, 2);
    }

    /* renamed from: P */
    private static void m11924P(Display display, Point point) {
        display.getSize(point);
    }

    /* renamed from: P0 */
    public static String[] m11925P0(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : m11921N0(str.trim(), "(\\s*,\\s*)");
    }

    /* renamed from: Q */
    private static void m11926Q(Display display, Point point) {
        display.getRealSize(point);
    }

    /* renamed from: Q0 */
    public static long m11927Q0(long j, long j2, long j3) {
        long j4 = j - j2;
        return ((j ^ j4) & (j2 ^ j)) < 0 ? j3 : j4;
    }

    /* renamed from: R */
    private static void m11928R(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    /* renamed from: R0 */
    public static boolean m11929R0(SQLiteDatabase sQLiteDatabase, String str) {
        return DatabaseUtils.queryNumEntries(sQLiteDatabase, "sqlite_master", "tbl_name = ?", new String[]{str}) > 0;
    }

    /* renamed from: S */
    public static String m11930S(Locale locale) {
        return f10466a >= 21 ? m11932T(locale) : locale.toString();
    }

    /* renamed from: S0 */
    public static byte[] m11931S0(InputStream inputStream) {
        byte[] bArr = new byte[4096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* renamed from: T */
    private static String m11932T(Locale locale) {
        return locale.toLanguageTag();
    }

    /* renamed from: T0 */
    public static long m11933T0(int i, int i2) {
        return m11937V0(i2) | (m11937V0(i) << 32);
    }

    /* renamed from: U */
    public static long m11934U(long j, float f) {
        return f == 1.0f ? j : Math.round(j * f);
    }

    /* renamed from: U0 */
    public static String m11935U0(String str) {
        return str == null ? str : str.toLowerCase(Locale.US);
    }

    /* renamed from: V */
    private static int m11936V(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return f10466a >= 29 ? 9 : 0;
        }
    }

    /* renamed from: V0 */
    public static long m11937V0(int i) {
        return i & 4294967295L;
    }

    /* renamed from: W */
    public static int m11938W(Context context) {
        ConnectivityManager connectivityManager;
        int i = 0;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type == 6) {
                            return 5;
                        }
                        return type != 9 ? 8 : 7;
                    }
                }
                return m11936V(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i;
    }

    /* renamed from: W0 */
    public static String m11939W0(String str) {
        return str == null ? str : str.toUpperCase(Locale.US);
    }

    /* renamed from: X */
    public static long m11940X(long j) {
        return j == -9223372036854775807L ? System.currentTimeMillis() : j + SystemClock.elapsedRealtime();
    }

    /* renamed from: X0 */
    public static CharSequence m11941X0(CharSequence charSequence, int i) {
        return charSequence.length() <= i ? charSequence : charSequence.subSequence(0, i);
    }

    /* renamed from: Y */
    public static int m11942Y(int i) {
        if (i != 8) {
            if (i == 16) {
                return 2;
            }
            if (i == 24) {
                return 536870912;
            }
            return i != 32 ? 0 : 805306368;
        }
        return 3;
    }

    /* renamed from: Y0 */
    public static String m11943Y0(String str) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.charAt(i3) == '%') {
                i2++;
            }
        }
        if (i2 == 0) {
            return str;
        }
        int i4 = length - (i2 * 2);
        StringBuilder sb = new StringBuilder(i4);
        Matcher matcher = f10474i.matcher(str);
        while (i2 > 0 && matcher.find()) {
            sb.append((CharSequence) str, i, matcher.start());
            sb.append((char) Integer.parseInt((String) C2427f.m11766e(matcher.group(1)), 16));
            i = matcher.end();
            i2--;
        }
        if (i < length) {
            sb.append((CharSequence) str, i, length);
        }
        if (sb.length() == i4) {
            return sb.toString();
        }
        return null;
    }

    /* renamed from: Z */
    public static C2503v0 m11944Z(int i, int i2, int i3) {
        return new C2503v0.C2505b().mo9076e0("audio/raw").mo9053H(i2).mo9077f0(i3).mo9070Y(i).mo9050E();
    }

    /* renamed from: Z0 */
    public static void m11945Z0(Parcel parcel, boolean z) {
        parcel.writeInt(z ? 1 : 0);
    }

    /* renamed from: a */
    public static long m11946a(long j, long j2, long j3) {
        long j4 = j + j2;
        return ((j ^ j4) & (j2 ^ j4)) < 0 ? j3 : j4;
    }

    /* renamed from: a0 */
    public static int m11947a0(int i, int i2) {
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

    /* renamed from: b */
    public static boolean m11948b(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: b0 */
    public static long m11949b0(long j, float f) {
        return f == 1.0f ? j : Math.round(j / f);
    }

    /* renamed from: c */
    public static <T extends Comparable<? super T>> int m11950c(List<? extends Comparable<? super T>> list, T t, boolean z, boolean z2) {
        int i;
        int binarySearch = Collections.binarySearch(list, t);
        if (binarySearch < 0) {
            i = ~binarySearch;
        } else {
            int size = list.size();
            do {
                binarySearch++;
                if (binarySearch >= size) {
                    break;
                }
            } while (list.get(binarySearch).compareTo(t) == 0);
            i = z ? binarySearch - 1 : binarySearch;
        }
        return z2 ? Math.min(list.size() - 1, i) : i;
    }

    /* renamed from: c0 */
    public static int m11951c0(int i) {
        if (i != 13) {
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
        return 1;
    }

    /* renamed from: d */
    public static int m11952d(long[] jArr, long j, boolean z, boolean z2) {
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

    /* renamed from: d0 */
    public static String m11953d0(StringBuilder sb, Formatter formatter, long j) {
        if (j == -9223372036854775807L) {
            j = 0;
        }
        String str = j < 0 ? "-" : "";
        long abs = (Math.abs(j) + 500) / 1000;
        long j2 = abs % 60;
        long j3 = (abs / 60) % 60;
        long j4 = abs / 3600;
        sb.setLength(0);
        return (j4 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j4), Long.valueOf(j3), Long.valueOf(j2)) : formatter.format("%s%02d:%02d", str, Long.valueOf(j3), Long.valueOf(j2))).toString();
    }

    /* renamed from: e */
    public static int m11954e(C2468v c2468v, long j, boolean z, boolean z2) {
        int i;
        int mo8989c = c2468v.mo8989c() - 1;
        int i2 = 0;
        while (i2 <= mo8989c) {
            int i3 = (i2 + mo8989c) >>> 1;
            if (c2468v.mo8988b(i3) < j) {
                i2 = i3 + 1;
            } else {
                mo8989c = i3 - 1;
            }
        }
        if (!z || (i = mo8989c + 1) >= c2468v.mo8989c() || c2468v.mo8988b(i) != j) {
            if (z2 && mo8989c == -1) {
                return 0;
            }
            return mo8989c;
        }
        return i;
    }

    /* renamed from: e0 */
    public static String[] m11955e0() {
        String[] m11957f0 = m11957f0();
        for (int i = 0; i < m11957f0.length; i++) {
            m11957f0[i] = m11995y0(m11957f0[i]);
        }
        return m11957f0;
    }

    /* renamed from: f */
    public static <T extends Comparable<? super T>> int m11956f(List<? extends Comparable<? super T>> list, T t, boolean z, boolean z2) {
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

    /* renamed from: f0 */
    private static String[] m11957f0() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        return f10466a >= 24 ? m11959g0(configuration) : new String[]{m11930S(configuration.locale)};
    }

    /* renamed from: g */
    public static int m11958g(int[] iArr, int i, boolean z, boolean z2) {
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

    /* renamed from: g0 */
    private static String[] m11959g0(Configuration configuration) {
        return m11921N0(configuration.getLocales().toLanguageTags(), ",");
    }

    /* renamed from: h */
    public static int m11960h(long[] jArr, long j, boolean z, boolean z2) {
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

    /* renamed from: h0 */
    private static String m11961h0(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e) {
            String valueOf = String.valueOf(str);
            C2467u.m12050d("Util", valueOf.length() != 0 ? "Failed to read system property ".concat(valueOf) : new String("Failed to read system property "), e);
            return null;
        }
    }

    @EnsuresNonNull({"#1"})
    /* renamed from: i */
    public static <T> T m11962i(T t) {
        return t;
    }

    /* renamed from: i0 */
    public static String m11963i0(Context context, String str) {
        String str2;
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "?";
        }
        String str3 = Build.VERSION.RELEASE;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 38 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        sb.append(" (Linux;Android ");
        sb.append(str3);
        sb.append(") ");
        sb.append("ExoPlayerLib/2.13.2");
        return sb.toString();
    }

    @EnsuresNonNull({"#1"})
    /* renamed from: j */
    public static <T> T[] m11964j(T[] tArr) {
        return tArr;
    }

    /* renamed from: j0 */
    public static byte[] m11965j0(String str) {
        return str.getBytes(C2623c.f11982c);
    }

    /* renamed from: k */
    public static int m11966k(int i, int i2) {
        return ((i + i2) - 1) / i2;
    }

    /* renamed from: k0 */
    public static int m11967k0(Uri uri) {
        String path = uri.getPath();
        if (path == null) {
            return 3;
        }
        return m11971m0(path);
    }

    /* renamed from: l */
    public static long m11968l(long j, long j2) {
        return ((j + j2) - 1) / j2;
    }

    /* renamed from: l0 */
    public static int m11969l0(Uri uri, String str) {
        if (TextUtils.isEmpty(str)) {
            return m11967k0(uri);
        }
        String valueOf = String.valueOf(str);
        return m11971m0(valueOf.length() != 0 ? ".".concat(valueOf) : new String("."));
    }

    /* renamed from: m */
    public static void m11970m(AbstractC4554o abstractC4554o) {
        if (abstractC4554o != null) {
            try {
                abstractC4554o.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: m0 */
    public static int m11971m0(String str) {
        String m11935U0 = m11935U0(str);
        if (m11935U0.endsWith(".mpd")) {
            return 0;
        }
        if (m11935U0.endsWith(".m3u8")) {
            return 2;
        }
        Matcher matcher = f10475j.matcher(m11935U0);
        if (!matcher.matches()) {
            return 3;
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

    /* renamed from: n */
    public static void m11972n(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: n0 */
    public static boolean m11973n0(C2419b0 c2419b0, C2419b0 c2419b02, Inflater inflater) {
        if (c2419b0.mo8867a() <= 0) {
            return false;
        }
        if (c2419b02.mo8868b() < c2419b0.mo8867a()) {
            c2419b02.mo8869c(c2419b0.mo8867a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(c2419b0.mo8870d(), c2419b0.mo8871e(), c2419b0.mo8867a());
        int i = 0;
        while (true) {
            try {
                i += inflater.inflate(c2419b02.mo8870d(), i, c2419b02.mo8868b() - i);
                if (!inflater.finished()) {
                    if (inflater.needsDictionary() || inflater.needsInput()) {
                        break;
                    } else if (i == c2419b02.mo8868b()) {
                        c2419b02.mo8869c(c2419b02.mo8868b() * 2);
                    }
                } else {
                    c2419b02.mo8864O(i);
                    return true;
                }
            } catch (DataFormatException unused) {
                return false;
            } finally {
                inflater.reset();
            }
        }
        return false;
    }

    /* renamed from: o */
    public static int m11974o(long j, long j2) {
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        return i == 0 ? 0 : 1;
    }

    /* renamed from: o0 */
    public static boolean m11975o0(int i) {
        return i == 536870912 || i == 805306368 || i == 4;
    }

    /* renamed from: p */
    public static float m11976p(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }

    /* renamed from: p0 */
    public static boolean m11977p0(int i) {
        return i == 3 || i == 2 || i == 268435456 || i == 536870912 || i == 805306368 || i == 4;
    }

    /* renamed from: q */
    public static int m11978q(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i, i3));
    }

    /* renamed from: q0 */
    public static boolean m11979q0(int i) {
        return i == 10 || i == 13;
    }

    /* renamed from: r */
    public static long m11980r(long j, long j2, long j3) {
        return Math.max(j2, Math.min(j, j3));
    }

    /* renamed from: r0 */
    public static boolean m11981r0(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || "file".equals(scheme);
    }

    /* renamed from: s */
    public static boolean m11982s(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (m11948b(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: s0 */
    public static boolean m11983s0(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    /* renamed from: t */
    public static int m11984t(byte[] bArr, int i, int i2, int i3) {
        while (i < i2) {
            i3 = f10479n[((i3 >>> 24) ^ (bArr[i] & 255)) & 255] ^ (i3 << 8);
            i++;
        }
        return i3;
    }

    /* renamed from: t0 */
    public static /* synthetic */ Thread m11985t0(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    /* renamed from: u */
    public static int m11986u(byte[] bArr, int i, int i2, int i3) {
        while (i < i2) {
            i3 = f10480o[i3 ^ (bArr[i] & 255)];
            i++;
        }
        return i3;
    }

    /* renamed from: u0 */
    public static int m11987u0(int[] iArr, int i) {
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (iArr[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: v */
    public static Handler m11988v(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    /* renamed from: v0 */
    private static String m11989v0(String str) {
        int i = 0;
        while (true) {
            String[] strArr = f10478m;
            if (i < strArr.length) {
                if (str.startsWith(strArr[i])) {
                    String valueOf = String.valueOf(strArr[i + 1]);
                    String valueOf2 = String.valueOf(str.substring(strArr[i].length()));
                    return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
                }
                i += 2;
            } else {
                return str;
            }
        }
    }

    /* renamed from: w */
    public static Handler m11990w() {
        return m11992x(null);
    }

    /* renamed from: w0 */
    public static <T> void m11991w0(List<T> list, int i, int i2, int i3) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i4 = (i2 - i) - 1; i4 >= 0; i4--) {
            arrayDeque.addFirst(list.remove(i + i4));
        }
        list.addAll(Math.min(i3, list.size()), arrayDeque);
    }

    /* renamed from: x */
    public static Handler m11992x(Handler.Callback callback) {
        return m11988v((Looper) C2427f.m11769h(Looper.myLooper()), callback);
    }

    /* renamed from: x0 */
    public static ExecutorService m11993x0(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: c.i.a.a.p2.e
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return C2458p0.m11985t0(str, runnable);
            }
        });
    }

    /* renamed from: y */
    public static Handler m11994y() {
        return m11996z(null);
    }

    /* renamed from: y0 */
    public static String m11995y0(String str) {
        if (str == null) {
            return null;
        }
        String replace = str.replace('_', '-');
        if (!replace.isEmpty() && !"und".equals(replace)) {
            str = replace;
        }
        String m11935U0 = m11935U0(str);
        String str2 = m11923O0(m11935U0, "-")[0];
        if (f10476k == null) {
            f10476k = m11894A();
        }
        String str3 = f10476k.get(str2);
        if (str3 != null) {
            String valueOf = String.valueOf(m11935U0.substring(str2.length()));
            m11935U0 = valueOf.length() != 0 ? str3.concat(valueOf) : new String(str3);
            str2 = str3;
        }
        return ("no".equals(str2) || C6448am.f23974aC.equals(str2) || "zh".equals(str2)) ? m11989v0(m11935U0) : m11935U0;
    }

    /* renamed from: z */
    public static Handler m11996z(Handler.Callback callback) {
        return m11988v(m11922O(), callback);
    }

    /* renamed from: z0 */
    public static <T> T[] m11997z0(T[] tArr, T t) {
        Object[] copyOf = Arrays.copyOf(tArr, tArr.length + 1);
        copyOf[tArr.length] = t;
        return (T[]) m11964j(copyOf);
    }
}
