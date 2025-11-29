package p067e.p170j.p171a.p172a.p219w0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.RecyclerView;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferUtilityOptions;
import com.amazonaws.services.p010s3.model.InstructionFileId;
import com.google.android.exoplayer2.ParserException;
import com.tencent.smtt.sdk.TbsListener;
import java.io.Closeable;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p067e.p170j.p171a.p172a.SeekParameters;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;

/* compiled from: Util.java */
/* renamed from: e.j.a.a.w0.i0 */
/* loaded from: classes.dex */
public final class C4643i0 {

    /* renamed from: a */
    public static final int f16423a = Build.VERSION.SDK_INT;

    /* renamed from: b */
    public static final String f16424b = Build.DEVICE;

    /* renamed from: c */
    public static final String f16425c = Build.MANUFACTURER;

    /* renamed from: d */
    public static final String f16426d = Build.MODEL;

    /* renamed from: e */
    public static final String f16427e = f16424b + ", " + f16426d + ", " + f16425c + ", " + f16423a;

    /* renamed from: f */
    public static final byte[] f16428f = new byte[0];

    /* renamed from: g */
    public static final Pattern f16429g = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");

    /* renamed from: h */
    public static final Pattern f16430h = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");

    /* renamed from: i */
    public static final Pattern f16431i = Pattern.compile("%([A-Fa-f0-9]{2})");

    /* renamed from: j */
    public static final int[] f16432j = {0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};

    /* renamed from: a */
    public static long m6280a(long j, long j2, long j3) {
        long j4 = j + j2;
        return ((j ^ j4) & (j2 ^ j4)) < 0 ? j3 : j4;
    }

    /* renamed from: a */
    public static ComponentName m6277a(Context context, Intent intent) {
        if (f16423a >= 26) {
            return context.startForegroundService(intent);
        }
        return context.startService(intent);
    }

    /* renamed from: a */
    public static <T> T m6265a(@Nullable T t) {
        return t;
    }

    /* renamed from: a */
    public static <T> T[] m6247a(T[] tArr) {
        return tArr;
    }

    /* renamed from: b */
    public static int m6242b(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    /* renamed from: b */
    public static boolean m6239b(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || "file".equals(scheme);
    }

    /* renamed from: c */
    public static int m6233c(int i) {
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 2;
        }
        if (i == 24) {
            return Integer.MIN_VALUE;
        }
        if (i != 32) {
            return 0;
        }
        return AntiCollisionHashMap.MAXIMUM_CAPACITY;
    }

    /* renamed from: c */
    public static byte[] m6231c(String str) {
        return str.getBytes(Charset.forName("UTF-8"));
    }

    /* renamed from: d */
    public static int m6230d(int i) {
        switch (i) {
            case 1:
            case 12:
            case 14:
                return 3;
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
            case 11:
            default:
                return 3;
            case 13:
                return 1;
        }
    }

    /* renamed from: d */
    public static int m6228d(String str) {
        String j = m6219j(str);
        if (j.endsWith(".mpd")) {
            return 0;
        }
        if (j.endsWith(".m3u8")) {
            return 2;
        }
        return j.matches(".*\\.ism(l)?(/manifest(\\(.+\\))?)?") ? 1 : 3;
    }

    /* renamed from: d */
    public static long m6229d(long j, long j2, long j3) {
        long j4 = j - j2;
        return ((j ^ j4) & (j2 ^ j)) < 0 ? j3 : j4;
    }

    /* renamed from: e */
    public static ExecutorService m6226e(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: e.j.a.a.w0.d
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return C4643i0.m6261a(str, runnable);
            }
        });
    }

    /* renamed from: e */
    public static boolean m6227e(int i) {
        return i == Integer.MIN_VALUE || i == 1073741824;
    }

    @Nullable
    /* renamed from: f */
    public static String m6224f(@Nullable String str) {
        if (str == null) {
            return null;
        }
        try {
            return new Locale(str).getISO3Language();
        } catch (MissingResourceException unused) {
            return m6219j(str);
        }
    }

    /* renamed from: f */
    public static boolean m6225f(int i) {
        return i == 3 || i == 2 || i == Integer.MIN_VALUE || i == 1073741824 || i == 4;
    }

    /* renamed from: g */
    public static long m6222g(String str) throws ParserException {
        Matcher matcher = f16429g.matcher(str);
        if (matcher.matches()) {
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
                gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
            }
            long timeInMillis = gregorianCalendar.getTimeInMillis();
            return i != 0 ? timeInMillis - (i * TransferUtilityOptions.MILLIS_IN_MINUTE) : timeInMillis;
        }
        throw new ParserException("Invalid date/time format: " + str);
    }

    /* renamed from: g */
    public static boolean m6223g(int i) {
        return i == 10 || i == 13;
    }

    /* renamed from: h */
    public static long m6221h(String str) {
        Matcher matcher = f16430h.matcher(str);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(str) * 3600.0d * 1000.0d);
        }
        boolean isEmpty = true ^ TextUtils.isEmpty(matcher.group(1));
        String group = matcher.group(3);
        double d = 0.0d;
        double parseDouble = group != null ? Double.parseDouble(group) * 3.1556908E7d : 0.0d;
        String group2 = matcher.group(5);
        double parseDouble2 = parseDouble + (group2 != null ? Double.parseDouble(group2) * 2629739.0d : 0.0d);
        String group3 = matcher.group(7);
        double parseDouble3 = parseDouble2 + (group3 != null ? Double.parseDouble(group3) * 86400.0d : 0.0d);
        String group4 = matcher.group(10);
        double parseDouble4 = parseDouble3 + (group4 != null ? 3600.0d * Double.parseDouble(group4) : 0.0d);
        String group5 = matcher.group(12);
        double parseDouble5 = parseDouble4 + (group5 != null ? Double.parseDouble(group5) * 60.0d : 0.0d);
        String group6 = matcher.group(14);
        if (group6 != null) {
            d = Double.parseDouble(group6);
        }
        long j = (long) ((parseDouble5 + d) * 1000.0d);
        return isEmpty ? -j : j;
    }

    /* renamed from: i */
    public static String[] m6220i(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : m6260a(str.trim(), "(\\s*,\\s*)");
    }

    /* renamed from: j */
    public static String m6219j(String str) {
        return str == null ? str : str.toLowerCase(Locale.US);
    }

    /* renamed from: k */
    public static String m6218k(String str) {
        return str == null ? str : str.toUpperCase(Locale.US);
    }

    @Nullable
    /* renamed from: l */
    public static String m6217l(String str) {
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
        Matcher matcher = f16431i.matcher(str);
        while (i2 > 0 && matcher.find()) {
            sb.append((CharSequence) str, i, matcher.start());
            sb.append((char) Integer.parseInt(matcher.group(1), 16));
            i = matcher.end();
            i2--;
        }
        if (i < length) {
            sb.append((CharSequence) str, i, length);
        }
        if (sb.length() != i4) {
            return null;
        }
        return sb.toString();
    }

    /* renamed from: c */
    public static long m6232c(long j, long j2, long j3) {
        if (j3 >= j2 && j3 % j2 == 0) {
            return j / (j3 / j2);
        }
        if (j3 < j2 && j2 % j3 == 0) {
            return j * (j2 / j3);
        }
        double d = j2;
        double d2 = j3;
        Double.isNaN(d);
        Double.isNaN(d2);
        double d3 = j;
        Double.isNaN(d3);
        return (long) (d3 * (d / d2));
    }

    /* renamed from: b */
    public static String[] m6237b(String str, String str2) {
        return str.split(str2, 2);
    }

    /* renamed from: a */
    public static boolean m6264a(@Nullable Object obj, @Nullable Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* renamed from: b */
    public static long m6241b(long j, long j2, long j3) {
        return Math.max(j2, Math.min(j, j3));
    }

    /* renamed from: a */
    public static <T> void m6255a(List<T> list, int i, int i2) {
        if (i < 0 || i2 > list.size() || i > i2) {
            throw new IllegalArgumentException();
        } else if (i != i2) {
            list.subList(i, i2).clear();
        }
    }

    /* renamed from: b */
    public static int m6235b(long[] jArr, long j, boolean z, boolean z2) {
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

    /* renamed from: a */
    public static <T> T[] m6246a(T[] tArr, int i) {
        Assertions.m6343a(i <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i);
    }

    /* renamed from: b */
    public static long m6243b(long j, float f) {
        if (f == 1.0f) {
            return j;
        }
        double d = j;
        double d2 = f;
        Double.isNaN(d);
        Double.isNaN(d2);
        return Math.round(d / d2);
    }

    /* renamed from: b */
    public static int m6238b(String str) {
        int length = str.length();
        Assertions.m6343a(length <= 4);
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            i = (i << 8) | str.charAt(i2);
        }
        return i;
    }

    /* renamed from: a */
    public static Handler m6272a(Handler.Callback callback) {
        return m6271a(m6287a(), callback);
    }

    /* renamed from: a */
    public static Handler m6271a(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    /* renamed from: a */
    public static Looper m6287a() {
        Looper myLooper = Looper.myLooper();
        return myLooper != null ? myLooper : Looper.getMainLooper();
    }

    /* renamed from: b */
    public static String m6234b(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < objArr.length; i++) {
            sb.append(objArr[i].getClass().getSimpleName());
            if (i < objArr.length - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static /* synthetic */ Thread m6261a(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    /* renamed from: a */
    public static void m6268a(AbstractC4625j jVar) {
        if (jVar != null) {
            try {
                jVar.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m6266a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m6270a(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    /* renamed from: a */
    public static void m6269a(Parcel parcel, boolean z) {
        parcel.writeInt(z ? 1 : 0);
    }

    /* renamed from: b */
    public static int m6244b(int i, int i2) {
        if (i == Integer.MIN_VALUE) {
            return i2 * 3;
        }
        if (i != 1073741824) {
            if (i == 2) {
                return i2 * 2;
            }
            if (i == 3) {
                return i2;
            }
            if (i != 4) {
                throw new IllegalArgumentException();
            }
        }
        return i2 * 4;
    }

    /* renamed from: a */
    public static String m6252a(byte[] bArr) {
        return new String(bArr, Charset.forName("UTF-8"));
    }

    /* renamed from: b */
    public static int m6245b(int i) {
        switch (i) {
            case 0:
                return 16777216;
            case 1:
                return 3538944;
            case 2:
                return 13107200;
            case 3:
            case 4:
            case 5:
                return 131072;
            case 6:
                return 0;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* renamed from: a */
    public static String m6251a(byte[] bArr, int i, int i2) {
        return new String(bArr, i, i2, Charset.forName("UTF-8"));
    }

    /* renamed from: b */
    public static <T extends Throwable> void m6236b(Throwable th) throws Throwable {
        throw th;
    }

    /* renamed from: a */
    public static String[] m6260a(String str, String str2) {
        return str.split(str2, -1);
    }

    /* renamed from: b */
    public static int m6240b(@Nullable Context context) {
        ConnectivityManager connectivityManager;
        int i = 0;
        if (context == null) {
            return 0;
        }
        try {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (SecurityException unused) {
        }
        if (connectivityManager == null) {
            return 0;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        i = 1;
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            int type = activeNetworkInfo.getType();
            if (type != 0) {
                if (type == 1) {
                    return 2;
                }
                if (!(type == 4 || type == 5)) {
                    if (type != 6) {
                        return type != 9 ? 8 : 7;
                    }
                    return 5;
                }
            }
            return m6275a(activeNetworkInfo);
        }
        return i;
    }

    /* renamed from: a */
    public static String m6259a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: a */
    public static int m6284a(int i, int i2) {
        return ((i + i2) - 1) / i2;
    }

    /* renamed from: a */
    public static long m6281a(long j, long j2) {
        return ((j + j2) - 1) / j2;
    }

    /* renamed from: a */
    public static int m6283a(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i, i3));
    }

    /* renamed from: a */
    public static float m6286a(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }

    /* renamed from: a */
    public static <T extends Comparable<? super T>> int m6253a(List<? extends Comparable<? super T>> list, T t, boolean z, boolean z2) {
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
            } while (((Comparable) list.get(binarySearch)).compareTo(t) == 0);
            i = z ? binarySearch + 1 : binarySearch;
        }
        return z2 ? Math.max(0, i) : i;
    }

    /* renamed from: a */
    public static int m6248a(long[] jArr, long j, boolean z, boolean z2) {
        int i;
        int binarySearch = Arrays.binarySearch(jArr, j);
        if (binarySearch < 0) {
            i = binarySearch ^ (-1);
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

    /* renamed from: a */
    public static long[] m6254a(List<Long> list, long j, long j2) {
        long[] jArr = new long[list.size()];
        int i = 0;
        if (j2 >= j && j2 % j == 0) {
            long j3 = j2 / j;
            while (i < jArr.length) {
                jArr[i] = list.get(i).longValue() / j3;
                i++;
            }
        } else if (j2 >= j || j % j2 != 0) {
            double d = j;
            double d2 = j2;
            Double.isNaN(d);
            Double.isNaN(d2);
            double d3 = d / d2;
            while (i < jArr.length) {
                double longValue = list.get(i).longValue();
                Double.isNaN(longValue);
                jArr[i] = (long) (longValue * d3);
                i++;
            }
        } else {
            long j4 = j / j2;
            while (i < jArr.length) {
                jArr[i] = list.get(i).longValue() * j4;
                i++;
            }
        }
        return jArr;
    }

    /* renamed from: a */
    public static void m6249a(long[] jArr, long j, long j2) {
        int i = 0;
        if (j2 >= j && j2 % j == 0) {
            long j3 = j2 / j;
            while (i < jArr.length) {
                jArr[i] = jArr[i] / j3;
                i++;
            }
        } else if (j2 >= j || j % j2 != 0) {
            double d = j;
            double d2 = j2;
            Double.isNaN(d);
            Double.isNaN(d2);
            double d3 = d / d2;
            while (i < jArr.length) {
                double d4 = jArr[i];
                Double.isNaN(d4);
                jArr[i] = (long) (d4 * d3);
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

    /* renamed from: a */
    public static long m6282a(long j, float f) {
        if (f == 1.0f) {
            return j;
        }
        double d = j;
        double d2 = f;
        Double.isNaN(d);
        Double.isNaN(d2);
        return Math.round(d * d2);
    }

    /* renamed from: a */
    public static long m6279a(long j, SeekParameters e0Var, long j2, long j3) {
        if (SeekParameters.f13365c.equals(e0Var)) {
            return j;
        }
        long d = m6229d(j, e0Var.f13367a, Long.MIN_VALUE);
        long a = m6280a(j, e0Var.f13368b, (long) RecyclerView.FOREVER_NS);
        boolean z = true;
        boolean z2 = d <= j2 && j2 <= a;
        if (d > j3 || j3 > a) {
            z = false;
        }
        return (!z2 || !z) ? z2 ? j2 : z ? j3 : d : Math.abs(j2 - j) <= Math.abs(j3 - j) ? j2 : j3;
    }

    /* renamed from: a */
    public static int[] m6256a(List<Integer> list) {
        if (list == null) {
            return null;
        }
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = list.get(i).intValue();
        }
        return iArr;
    }

    /* renamed from: a */
    public static byte[] m6263a(String str) {
        byte[] bArr = new byte[str.length() / 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) ((Character.digit(str.charAt(i2), 16) << 4) + Character.digit(str.charAt(i2 + 1), 16));
        }
        return bArr;
    }

    /* renamed from: a */
    public static String m6276a(Context context, String str) {
        String str2;
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "?";
        }
        return str + "/" + str2 + " (Linux;Android " + Build.VERSION.RELEASE + ") ExoPlayerLib/2.9.3";
    }

    @Nullable
    /* renamed from: a */
    public static String m6262a(String str, int i) {
        String[] i2 = m6220i(str);
        if (i2.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : i2) {
            if (i == MimeTypes.m6166h(str2)) {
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

    /* renamed from: a */
    public static int m6285a(int i) {
        switch (i) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return TbsListener.ErrorCode.APK_INVALID;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                int i2 = f16423a;
                return (i2 < 23 && i2 < 21) ? 0 : 6396;
            default:
                return 0;
        }
    }

    /* renamed from: a */
    public static int m6273a(Uri uri, String str) {
        if (TextUtils.isEmpty(str)) {
            return m6274a(uri);
        }
        return m6228d(InstructionFileId.DOT + str);
    }

    /* renamed from: a */
    public static int m6274a(Uri uri) {
        String path = uri.getPath();
        if (path == null) {
            return 3;
        }
        return m6228d(path);
    }

    /* renamed from: a */
    public static String m6258a(StringBuilder sb, Formatter formatter, long j) {
        if (j == -9223372036854775807L) {
            j = 0;
        }
        long j2 = (j + 500) / 1000;
        long j3 = j2 % 60;
        long j4 = (j2 / 60) % 60;
        long j5 = j2 / 3600;
        sb.setLength(0);
        return j5 > 0 ? formatter.format("%d:%02d:%02d", Long.valueOf(j5), Long.valueOf(j4), Long.valueOf(j3)).toString() : formatter.format("%02d:%02d", Long.valueOf(j4), Long.valueOf(j3)).toString();
    }

    /* renamed from: a */
    public static void m6257a(Throwable th) {
        m6236b(th);
        throw null;
    }

    /* renamed from: a */
    public static int m6250a(byte[] bArr, int i, int i2, int i3) {
        while (i < i2) {
            i3 = f16432j[((i3 >>> 24) ^ (bArr[i] & 255)) & 255] ^ (i3 << 8);
            i++;
        }
        return i3;
    }

    /* renamed from: a */
    public static String m6278a(@Nullable Context context) {
        TelephonyManager telephonyManager;
        if (!(context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null)) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return m6218k(networkCountryIso);
            }
        }
        return m6218k(Locale.getDefault().getCountry());
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
        return false;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m6267a(p067e.p170j.p171a.p172a.p219w0.ParsableByteArray r4, p067e.p170j.p171a.p172a.p219w0.ParsableByteArray r5, @android.support.annotation.Nullable java.util.zip.Inflater r6) {
        /*
            int r0 = r4.m6129a()
            r1 = 0
            if (r0 > 0) goto L_0x0008
            return r1
        L_0x0008:
            byte[] r0 = r5.f16474a
            int r2 = r0.length
            int r3 = r4.m6129a()
            if (r2 >= r3) goto L_0x0019
            int r0 = r4.m6129a()
            int r0 = r0 * 2
            byte[] r0 = new byte[r0]
        L_0x0019:
            if (r6 != 0) goto L_0x0020
            java.util.zip.Inflater r6 = new java.util.zip.Inflater
            r6.<init>()
        L_0x0020:
            byte[] r2 = r4.f16474a
            int r3 = r4.m6120c()
            int r4 = r4.m6129a()
            r6.setInput(r2, r3, r4)
            r4 = 0
        L_0x002e:
            int r2 = r0.length     // Catch: all -> 0x005f, DataFormatException -> 0x0064
            int r2 = r2 - r4
            int r2 = r6.inflate(r0, r4, r2)     // Catch: all -> 0x005f, DataFormatException -> 0x0064
            int r4 = r4 + r2
            boolean r2 = r6.finished()     // Catch: all -> 0x005f, DataFormatException -> 0x0064
            if (r2 == 0) goto L_0x0043
            r5.m6124a(r0, r4)     // Catch: all -> 0x005f, DataFormatException -> 0x0064
            r4 = 1
            r6.reset()
            return r4
        L_0x0043:
            boolean r2 = r6.needsDictionary()     // Catch: all -> 0x005f, DataFormatException -> 0x0064
            if (r2 != 0) goto L_0x005b
            boolean r2 = r6.needsInput()     // Catch: all -> 0x005f, DataFormatException -> 0x0064
            if (r2 == 0) goto L_0x0050
            goto L_0x005b
        L_0x0050:
            int r2 = r0.length     // Catch: all -> 0x005f, DataFormatException -> 0x0064
            if (r4 != r2) goto L_0x002e
            int r2 = r0.length     // Catch: all -> 0x005f, DataFormatException -> 0x0064
            int r2 = r2 * 2
            byte[] r0 = java.util.Arrays.copyOf(r0, r2)     // Catch: all -> 0x005f, DataFormatException -> 0x0064
            goto L_0x002e
        L_0x005b:
            r6.reset()
            return r1
        L_0x005f:
            r4 = move-exception
            r6.reset()
            throw r4
        L_0x0064:
            r6.reset()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p219w0.C4643i0.m6267a(e.j.a.a.w0.v, e.j.a.a.w0.v, java.util.zip.Inflater):boolean");
    }

    /* renamed from: a */
    public static int m6275a(NetworkInfo networkInfo) {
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
            default:
                return 6;
            case 18:
                return 2;
        }
    }
}
