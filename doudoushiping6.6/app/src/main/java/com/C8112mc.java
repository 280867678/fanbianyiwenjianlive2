package com;

import android.content.res.AssetManager;
import android.support.p014f.C0460a;
import android.support.p019v4.view.InputDeviceCompat;
import arm.q0;
import com.google.android.exoplayer2.C6011c;
import com.tencent.smtt.sdk.TbsListener;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import p477jc.cameralibrary.JCameraView;

/* compiled from: ۖۖۖۖۢۖۢۖۢۖۢۢۢۢۖۢۖۖۢۢۖۖۖۖۢۢۢۖۖۢ */
/* renamed from: com.mc */
/* loaded from: classes6.dex */
public class C8112mc {

    /* renamed from: E */
    public static final C8110ma[] f26363E;

    /* renamed from: F */
    public static final C8110ma[][] f26364F;

    /* renamed from: H */
    public static final HashMap<Integer, q0.c>[] f26366H;

    /* renamed from: I */
    public static final HashMap<String, q0.c>[] f26367I;

    /* renamed from: L */
    public static final Charset f26370L;

    /* renamed from: M */
    public static final byte[] f26371M;

    /* renamed from: r */
    public static SimpleDateFormat f26377r;

    /* renamed from: a */
    public final String f26386a;

    /* renamed from: b */
    public final AssetManager.AssetInputStream f26387b;

    /* renamed from: c */
    public int f26388c;

    /* renamed from: d */
    public final HashMap<String, q0.b>[] f26389d = new HashMap[f26364F.length];

    /* renamed from: e */
    public Set<Integer> f26390e = new HashSet(f26364F.length);

    /* renamed from: f */
    public ByteOrder f26391f = ByteOrder.BIG_ENDIAN;

    /* renamed from: g */
    public int f26392g;

    /* renamed from: h */
    public int f26393h;

    /* renamed from: i */
    public int f26394i;

    /* renamed from: j */
    public int f26395j;

    /* renamed from: k */
    public int f26396k;

    /* renamed from: l */
    public int f26397l;

    /* renamed from: m */
    public static final int[] f26372m = {8, 8, 8};

    /* renamed from: n */
    public static final int[] f26373n = {8};

    /* renamed from: o */
    public static final byte[] f26374o = {-1, -40, -1};

    /* renamed from: p */
    public static final byte[] f26375p = {79, 76, 89, 77, 80, 0};

    /* renamed from: q */
    public static final byte[] f26376q = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: s */
    public static final String[] f26378s = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE"};

    /* renamed from: t */
    public static final int[] f26379t = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: u */
    public static final byte[] f26380u = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: v */
    public static final C8110ma[] f26381v = {new C8110ma(C0460a.f1727bR, 254, 4), new C8110ma(C0460a.f1728bS, 255, 4), new C8110ma(C0460a.f1656a, 256, 3, 4), new C8110ma(C0460a.f1709b, 257, 3, 4), new C8110ma(C0460a.f1762c, JCameraView.BUTTON_STATE_ONLY_RECORDER, 3), new C8110ma(C0460a.f1815d, JCameraView.BUTTON_STATE_BOTH, 3), new C8110ma(C0460a.f1868e, 262, 3), new C8110ma(C0460a.f2042y, 270, 2), new C8110ma(C0460a.f2043z, 271, 2), new C8110ma(C0460a.f1630A, 272, 2), new C8110ma(C0460a.f2031n, 273, 3, 4), new C8110ma(C0460a.f1921f, 274, 3), new C8110ma(C0460a.f1974g, ConstantUtils.PK_TYPE_FAIL, 3), new C8110ma(C0460a.f2032o, ConstantUtils.PK_TYPE_INVITE, 3, 4), new C8110ma(C0460a.f2033p, ConstantUtils.PK_TYPE_PK_PREPARE, 3, 4), new C8110ma(C0460a.f2028k, 282, 5), new C8110ma(C0460a.f2029l, 283, 5), new C8110ma(C0460a.f2023h, 284, 3), new C8110ma(C0460a.f2030m, 296, 3), new C8110ma(C0460a.f2036s, 301, 3), new C8110ma(C0460a.f1631B, 305, 2), new C8110ma(C0460a.f2041x, TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, 2), new C8110ma(C0460a.f1632C, 315, 2), new C8110ma(C0460a.f2037t, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ISSUPPORT, 5), new C8110ma(C0460a.f2038u, TbsListener.ErrorCode.ERROR_QBSDK_INIT_CANLOADX5, 5), new C8110ma("SubIFDPointer", TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, 4), new C8110ma(C0460a.f2034q, InputDeviceCompat.SOURCE_DPAD, 4), new C8110ma(C0460a.f2035r, 514, 4), new C8110ma(C0460a.f2039v, 529, 5), new C8110ma(C0460a.f2026i, 530, 3), new C8110ma(C0460a.f2027j, 531, 3), new C8110ma(C0460a.f2040w, 532, 5), new C8110ma(C0460a.f1633D, 33432, 2), new C8110ma("ExifIFDPointer", 34665, 4), new C8110ma("GPSInfoIFDPointer", 34853, 4), new C8110ma(C0460a.f1724bO, 4, 4), new C8110ma(C0460a.f1722bM, 5, 4), new C8110ma(C0460a.f1721bL, 6, 4), new C8110ma(C0460a.f1723bN, 7, 4), new C8110ma(C0460a.f1725bP, 23, 3), new C8110ma(C0460a.f1726bQ, 46, 7)};

    /* renamed from: w */
    public static final C8110ma[] f26382w = {new C8110ma(C0460a.f1650U, 33434, 5), new C8110ma(C0460a.f1651V, 33437, 5), new C8110ma(C0460a.f1652W, 34850, 3), new C8110ma(C0460a.f1653X, 34852, 2), new C8110ma(C0460a.f1655Z, 34855, 3), new C8110ma(C0460a.f1683aa, 34856, 7), new C8110ma(C0460a.f1634E, 36864, 2), new C8110ma(C0460a.f1645P, 36867, 2), new C8110ma(C0460a.f1646Q, 36868, 2), new C8110ma(C0460a.f1640K, 37121, 7), new C8110ma(C0460a.f1641L, 37122, 5), new C8110ma(C0460a.f1690ah, 37377, 10), new C8110ma(C0460a.f1691ai, 37378, 5), new C8110ma(C0460a.f1692aj, 37379, 10), new C8110ma(C0460a.f1693ak, 37380, 10), new C8110ma(C0460a.f1694al, 37381, 5), new C8110ma(C0460a.f1695am, 37382, 5), new C8110ma(C0460a.f1696an, 37383, 3), new C8110ma(C0460a.f1697ao, 37384, 3), new C8110ma(C0460a.f1698ap, 37385, 3), new C8110ma(C0460a.f1700ar, 37386, 5), new C8110ma(C0460a.f1699aq, 37396, 3), new C8110ma(C0460a.f1642M, 37500, 7), new C8110ma(C0460a.f1643N, 37510, 7), new C8110ma(C0460a.f1647R, 37520, 2), new C8110ma(C0460a.f1648S, 37521, 2), new C8110ma(C0460a.f1649T, 37522, 2), new C8110ma(C0460a.f1635F, 40960, 7), new C8110ma(C0460a.f1636G, 40961, 3), new C8110ma(C0460a.f1638I, 40962, 3, 4), new C8110ma(C0460a.f1639J, 40963, 3, 4), new C8110ma(C0460a.f1644O, 40964, 2), new C8110ma("InteroperabilityIFDPointer", 40965, 4), new C8110ma(C0460a.f1701as, 41483, 5), new C8110ma(C0460a.f1702at, 41484, 7), new C8110ma(C0460a.f1703au, 41486, 5), new C8110ma(C0460a.f1704av, 41487, 5), new C8110ma(C0460a.f1705aw, 41488, 3), new C8110ma(C0460a.f1706ax, 41492, 3), new C8110ma(C0460a.f1707ay, 41493, 5), new C8110ma(C0460a.f1708az, 41495, 3), new C8110ma(C0460a.f1657aA, 41728, 7), new C8110ma(C0460a.f1658aB, 41729, 7), new C8110ma(C0460a.f1659aC, 41730, 7), new C8110ma(C0460a.f1660aD, 41985, 3), new C8110ma(C0460a.f1661aE, 41986, 3), new C8110ma(C0460a.f1662aF, 41987, 3), new C8110ma(C0460a.f1663aG, 41988, 5), new C8110ma(C0460a.f1664aH, 41989, 3), new C8110ma(C0460a.f1665aI, 41990, 3), new C8110ma(C0460a.f1666aJ, 41991, 3), new C8110ma(C0460a.f1667aK, 41992, 3), new C8110ma(C0460a.f1668aL, 41993, 3), new C8110ma(C0460a.f1669aM, 41994, 3), new C8110ma(C0460a.f1670aN, 41995, 7), new C8110ma(C0460a.f1671aO, 41996, 3), new C8110ma(C0460a.f1672aP, 42016, 2), new C8110ma(C0460a.f1715bF, 50706, 1), new C8110ma(C0460a.f1716bG, 50720, 3, 4)};

    /* renamed from: x */
    public static final C8110ma[] f26383x = {new C8110ma(C0460a.f1679aW, 0, 1), new C8110ma(C0460a.f1680aX, 1, 2), new C8110ma(C0460a.f1681aY, 2, 5), new C8110ma(C0460a.f1682aZ, 3, 2), new C8110ma(C0460a.f1736ba, 4, 5), new C8110ma(C0460a.f1737bb, 5, 1), new C8110ma(C0460a.f1738bc, 6, 5), new C8110ma(C0460a.f1739bd, 7, 5), new C8110ma(C0460a.f1740be, 8, 2), new C8110ma(C0460a.f1741bf, 9, 2), new C8110ma(C0460a.f1742bg, 10, 2), new C8110ma(C0460a.f1743bh, 11, 5), new C8110ma(C0460a.f1744bi, 12, 2), new C8110ma(C0460a.f1745bj, 13, 5), new C8110ma(C0460a.f1746bk, 14, 2), new C8110ma(C0460a.f1747bl, 15, 5), new C8110ma(C0460a.f1748bm, 16, 2), new C8110ma(C0460a.f1749bn, 17, 5), new C8110ma(C0460a.f1750bo, 18, 2), new C8110ma(C0460a.f1751bp, 19, 2), new C8110ma(C0460a.f1752bq, 20, 5), new C8110ma(C0460a.f1753br, 21, 2), new C8110ma(C0460a.f1754bs, 22, 5), new C8110ma(C0460a.f1755bt, 23, 2), new C8110ma(C0460a.f1756bu, 24, 5), new C8110ma(C0460a.f1757bv, 25, 2), new C8110ma(C0460a.f1758bw, 26, 5), new C8110ma(C0460a.f1759bx, 27, 7), new C8110ma(C0460a.f1760by, 28, 7), new C8110ma(C0460a.f1761bz, 29, 2), new C8110ma(C0460a.f1710bA, 30, 3)};

    /* renamed from: y */
    public static final C8110ma[] f26384y = {new C8110ma(C0460a.f1712bC, 1, 2)};

    /* renamed from: z */
    public static final C8110ma[] f26385z = {new C8110ma(C0460a.f1727bR, 254, 4), new C8110ma(C0460a.f1728bS, 255, 4), new C8110ma(C0460a.f1714bE, 256, 3, 4), new C8110ma(C0460a.f1713bD, 257, 3, 4), new C8110ma(C0460a.f1762c, JCameraView.BUTTON_STATE_ONLY_RECORDER, 3), new C8110ma(C0460a.f1815d, JCameraView.BUTTON_STATE_BOTH, 3), new C8110ma(C0460a.f1868e, 262, 3), new C8110ma(C0460a.f2042y, 270, 2), new C8110ma(C0460a.f2043z, 271, 2), new C8110ma(C0460a.f1630A, 272, 2), new C8110ma(C0460a.f2031n, 273, 3, 4), new C8110ma(C0460a.f1921f, 274, 3), new C8110ma(C0460a.f1974g, ConstantUtils.PK_TYPE_FAIL, 3), new C8110ma(C0460a.f2032o, ConstantUtils.PK_TYPE_INVITE, 3, 4), new C8110ma(C0460a.f2033p, ConstantUtils.PK_TYPE_PK_PREPARE, 3, 4), new C8110ma(C0460a.f2028k, 282, 5), new C8110ma(C0460a.f2029l, 283, 5), new C8110ma(C0460a.f2023h, 284, 3), new C8110ma(C0460a.f2030m, 296, 3), new C8110ma(C0460a.f2036s, 301, 3), new C8110ma(C0460a.f1631B, 305, 2), new C8110ma(C0460a.f2041x, TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, 2), new C8110ma(C0460a.f1632C, 315, 2), new C8110ma(C0460a.f2037t, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ISSUPPORT, 5), new C8110ma(C0460a.f2038u, TbsListener.ErrorCode.ERROR_QBSDK_INIT_CANLOADX5, 5), new C8110ma("SubIFDPointer", TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, 4), new C8110ma(C0460a.f2034q, InputDeviceCompat.SOURCE_DPAD, 4), new C8110ma(C0460a.f2035r, 514, 4), new C8110ma(C0460a.f2039v, 529, 5), new C8110ma(C0460a.f2026i, 530, 3), new C8110ma(C0460a.f2027j, 531, 3), new C8110ma(C0460a.f2040w, 532, 5), new C8110ma(C0460a.f1633D, 33432, 2), new C8110ma("ExifIFDPointer", 34665, 4), new C8110ma("GPSInfoIFDPointer", 34853, 4), new C8110ma(C0460a.f1715bF, 50706, 1), new C8110ma(C0460a.f1716bG, 50720, 3, 4)};

    /* renamed from: A */
    public static final C8110ma f26359A = new C8110ma(C0460a.f2031n, 273, 3);

    /* renamed from: B */
    public static final C8110ma[] f26360B = {new C8110ma(C0460a.f1717bH, 256, 7), new C8110ma("CameraSettingsIFDPointer", 8224, 4), new C8110ma("ImageProcessingIFDPointer", 8256, 4)};

    /* renamed from: C */
    public static final C8110ma[] f26361C = {new C8110ma(C0460a.f1718bI, 257, 4), new C8110ma(C0460a.f1719bJ, JCameraView.BUTTON_STATE_ONLY_RECORDER, 4)};

    /* renamed from: D */
    public static final C8110ma[] f26362D = {new C8110ma(C0460a.f1720bK, 4371, 3)};

    /* renamed from: G */
    public static final C8110ma[] f26365G = {new C8110ma("SubIFDPointer", TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, 4), new C8110ma("ExifIFDPointer", 34665, 4), new C8110ma("GPSInfoIFDPointer", 34853, 4), new C8110ma("InteroperabilityIFDPointer", 40965, 4), new C8110ma("CameraSettingsIFDPointer", 8224, 1), new C8110ma("ImageProcessingIFDPointer", 8256, 1)};

    /* renamed from: J */
    public static final HashSet<String> f26368J = new HashSet<>(Arrays.asList(C0460a.f1651V, C0460a.f1663aG, C0460a.f1650U, C0460a.f1695am, C0460a.f1739bd));

    /* renamed from: K */
    public static final HashMap<Integer, Integer> f26369K = new HashMap<>();

    static {
        q0.c[] cVarArr;
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        C8110ma[] maVarArr = {new C8110ma(C0460a.f1636G, 55, 3)};
        f26363E = maVarArr;
        C8110ma[] maVarArr2 = f26381v;
        f26364F = new C8110ma[][]{maVarArr2, f26382w, f26383x, f26384y, f26385z, maVarArr2, f26360B, f26361C, f26362D, maVarArr};
        C8110ma[][] maVarArr3 = f26364F;
        f26366H = new HashMap[maVarArr3.length];
        f26367I = new HashMap[maVarArr3.length];
        Charset forName = Charset.forName(C6011c.f17781i);
        f26370L = forName;
        f26371M = "Exif\u0000\u0000".getBytes(forName);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
        f26377r = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        for (int i = 0; i < f26364F.length; i++) {
            f26366H[i] = new HashMap<>();
            f26367I[i] = new HashMap<>();
            for (q0.c cVar : f26364F[i]) {
                f26366H[i].put(Integer.valueOf(cVar.f26353a), cVar);
                f26367I[i].put(cVar.f26354b, cVar);
            }
        }
        f26369K.put(Integer.valueOf(f26365G[0].f26353a), 5);
        f26369K.put(Integer.valueOf(f26365G[1].f26353a), 1);
        f26369K.put(Integer.valueOf(f26365G[2].f26353a), 2);
        f26369K.put(Integer.valueOf(f26365G[3].f26353a), 3);
        f26369K.put(Integer.valueOf(f26365G[4].f26353a), 7);
        f26369K.put(Integer.valueOf(f26365G[5].f26353a), 8);
        Pattern.compile(".*[1-9].*");
        Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
    }

    public C8112mc(InputStream inputStream) {
        if (inputStream != null) {
            AssetManager.AssetInputStream assetInputStream = null;
            this.f26386a = null;
            this.f26387b = inputStream instanceof AssetManager.AssetInputStream ? (AssetManager.AssetInputStream) inputStream : assetInputStream;
            for (int i = 0; i < f26364F.length; i++) {
                try {
                    this.f26389d[i] = new HashMap<>();
                } catch (IOException unused) {
                } catch (Throwable th) {
                    m43446a();
                    throw th;
                }
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f26388c = m43440a(bufferedInputStream);
            C8055lY lYVar = new C8055lY(bufferedInputStream);
            switch (this.f26388c) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 5:
                case 6:
                case 8:
                case 11:
                    m43433c(lYVar);
                    break;
                case 4:
                    m43442a(lYVar, 0, 0);
                    break;
                case 7:
                    m43444a(lYVar);
                    break;
                case 9:
                    m43436b(lYVar);
                    break;
                case 10:
                    m43431d(lYVar);
                    break;
            }
            m43429f(lYVar);
            m43446a();
            return;
        }
        throw new IllegalArgumentException("inputStream cannot be null");
    }

    /* renamed from: a */
    public static long[] m43439a(Object obj) {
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
    public String m43438a(String str) {
        C8056lZ b = m43434b(str);
        if (b != null) {
            if (!f26368J.contains(str)) {
                return b.m43535c(this.f26391f);
            }
            if (str.equals(C0460a.f1739bd)) {
                int i = b.f26201a;
                if (i != 5 && i != 10) {
                    return null;
                }
                C8111mb[] mbVarArr = (C8111mb[]) b.m43534d(this.f26391f);
                if (mbVarArr != null && mbVarArr.length == 3) {
                    return String.format("%02d:%02d:%02d", Integer.valueOf((int) (((float) mbVarArr[0].f26357a) / ((float) mbVarArr[0].f26358b))), Integer.valueOf((int) (((float) mbVarArr[1].f26357a) / ((float) mbVarArr[1].f26358b))), Integer.valueOf((int) (((float) mbVarArr[2].f26357a) / ((float) mbVarArr[2].f26358b))));
                }
                Arrays.toString(mbVarArr);
                return null;
            }
            try {
                return Double.toString(b.m43537a(this.f26391f));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m43446a() {
        String a = m43438a(C0460a.f1645P);
        if (a != null && m43438a(C0460a.f2041x) == null) {
            this.f26389d[0].put(C0460a.f2041x, C8056lZ.m43538a(a));
        }
        if (m43438a(C0460a.f1656a) == null) {
            this.f26389d[0].put(C0460a.f1656a, C8056lZ.m43540a(0L, this.f26391f));
        }
        if (m43438a(C0460a.f1709b) == null) {
            this.f26389d[0].put(C0460a.f1709b, C8056lZ.m43540a(0L, this.f26391f));
        }
        if (m43438a(C0460a.f1921f) == null) {
            this.f26389d[0].put(C0460a.f1921f, C8056lZ.m43540a(0L, this.f26391f));
        }
        if (m43438a(C0460a.f1697ao) == null) {
            this.f26389d[1].put(C0460a.f1697ao, C8056lZ.m43540a(0L, this.f26391f));
        }
    }

    /* renamed from: a */
    public final void m43445a(int i, int i2) {
        if (!this.f26389d[i].isEmpty() && !this.f26389d[i2].isEmpty()) {
            C8056lZ lZVar = this.f26389d[i].get(C0460a.f1709b);
            C8056lZ lZVar2 = this.f26389d[i].get(C0460a.f1656a);
            C8056lZ lZVar3 = this.f26389d[i2].get(C0460a.f1709b);
            C8056lZ lZVar4 = this.f26389d[i2].get(C0460a.f1656a);
            if (lZVar != null && lZVar2 != null && lZVar3 != null && lZVar4 != null) {
                int b = lZVar.m43536b(this.f26391f);
                int b2 = lZVar2.m43536b(this.f26391f);
                int b3 = lZVar3.m43536b(this.f26391f);
                int b4 = lZVar4.m43536b(this.f26391f);
                if (b < b3 && b2 < b4) {
                    HashMap<String, q0.b>[] hashMapArr = this.f26389d;
                    HashMap<String, q0.b> hashMap = hashMapArr[i];
                    hashMapArr[i] = hashMapArr[i2];
                    hashMapArr[i2] = hashMap;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x011a, code lost:
        r9.f26198b = r8.f26391f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x011e, code lost:
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fc A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m43442a(com.C8055lY r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C8112mc.m43442a(com.lY, int, int):void");
    }

    /* renamed from: a */
    public final void m43441a(C8055lY lYVar, HashMap hashMap) {
        int i;
        C8056lZ lZVar = (C8056lZ) hashMap.get(C0460a.f2034q);
        C8056lZ lZVar2 = (C8056lZ) hashMap.get(C0460a.f2035r);
        if (lZVar != null && lZVar2 != null) {
            int b = lZVar.m43536b(this.f26391f);
            int min = Math.min(lZVar2.m43536b(this.f26391f), lYVar.available() - b);
            int i2 = this.f26388c;
            if (i2 == 4 || i2 == 9 || i2 == 10) {
                i = this.f26393h;
            } else {
                if (i2 == 7) {
                    i = this.f26394i;
                }
                if (b > 0 && min > 0 && this.f26386a == null && this.f26387b == null) {
                    lYVar.m43543e(b);
                    lYVar.readFully(new byte[min]);
                    return;
                }
                return;
            }
            b += i;
            if (b > 0) {
            }
        }
    }

    /* renamed from: a */
    public final boolean m43437a(HashMap hashMap) {
        C8056lZ lZVar = (C8056lZ) hashMap.get(C0460a.f1709b);
        C8056lZ lZVar2 = (C8056lZ) hashMap.get(C0460a.f1656a);
        if (lZVar == null || lZVar2 == null) {
            return false;
        }
        return lZVar.m43536b(this.f26391f) <= 512 && lZVar2.m43536b(this.f26391f) <= 512;
    }

    /* renamed from: b */
    public final C8056lZ m43434b(String str) {
        if (C0460a.f1654Y.equals(str)) {
            str = C0460a.f1655Z;
        }
        for (int i = 0; i < f26364F.length; i++) {
            C8056lZ lZVar = this.f26389d[i].get(str);
            if (lZVar != null) {
                return lZVar;
            }
        }
        return null;
    }

    /* renamed from: b */
    public final void m43436b(C8055lY lYVar) {
        lYVar.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        lYVar.read(bArr);
        lYVar.skipBytes(4);
        lYVar.read(bArr2);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        m43442a(lYVar, i, 5);
        lYVar.m43543e(i2);
        lYVar.f26198b = ByteOrder.BIG_ENDIAN;
        int readInt = lYVar.readInt();
        for (int i3 = 0; i3 < readInt; i3++) {
            int readUnsignedShort = lYVar.readUnsignedShort();
            int readUnsignedShort2 = lYVar.readUnsignedShort();
            if (readUnsignedShort == f26359A.f26353a) {
                short readShort = lYVar.readShort();
                short readShort2 = lYVar.readShort();
                q0.b a = C8056lZ.m43541a((int) readShort, this.f26391f);
                q0.b a2 = C8056lZ.m43541a((int) readShort2, this.f26391f);
                this.f26389d[0].put(C0460a.f1709b, a);
                this.f26389d[0].put(C0460a.f1656a, a2);
                return;
            }
            lYVar.skipBytes(readUnsignedShort2);
        }
    }

    /* renamed from: c */
    public final void m43433c(C8055lY lYVar) {
        C8056lZ lZVar;
        m43443a(lYVar, lYVar.available());
        m43435b(lYVar, 0);
        m43432c(lYVar, 0);
        m43432c(lYVar, 5);
        m43432c(lYVar, 4);
        m43445a(0, 5);
        m43445a(0, 4);
        m43445a(5, 4);
        q0.b bVar = (C8056lZ) this.f26389d[1].get(C0460a.f1638I);
        q0.b bVar2 = (C8056lZ) this.f26389d[1].get(C0460a.f1639J);
        if (!(bVar == null || bVar2 == null)) {
            this.f26389d[0].put(C0460a.f1656a, bVar);
            this.f26389d[0].put(C0460a.f1709b, bVar2);
        }
        if (this.f26389d[4].isEmpty() && m43437a((HashMap) this.f26389d[5])) {
            HashMap<String, q0.b>[] hashMapArr = this.f26389d;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap<>();
        }
        m43437a((HashMap) this.f26389d[4]);
        if (this.f26388c == 8 && (lZVar = this.f26389d[1].get(C0460a.f1642M)) != null) {
            C8055lY lYVar2 = new C8055lY(lZVar.f26203c);
            lYVar2.f26198b = this.f26391f;
            lYVar2.m43543e(6L);
            m43435b(lYVar2, 9);
            q0.b bVar3 = (C8056lZ) this.f26389d[9].get(C0460a.f1636G);
            if (bVar3 != null) {
                this.f26389d[1].put(C0460a.f1636G, bVar3);
            }
        }
    }

    /* renamed from: d */
    public final void m43431d(C8055lY lYVar) {
        m43433c(lYVar);
        if (this.f26389d[0].get(C0460a.f1726bQ) != null) {
            m43442a(lYVar, this.f26397l, 5);
        }
        q0.b bVar = (C8056lZ) this.f26389d[0].get(C0460a.f1725bP);
        C8056lZ lZVar = this.f26389d[1].get(C0460a.f1655Z);
        if (bVar != null && lZVar == null) {
            this.f26389d[1].put(C0460a.f1655Z, bVar);
        }
    }

    /* renamed from: e */
    public final ByteOrder m43430e(C8055lY lYVar) {
        short readShort = lYVar.readShort();
        if (readShort == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        StringBuilder a = C7565hQ.m44562a("Invalid byte order: ");
        a.append(Integer.toHexString(readShort));
        throw new IOException(a.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
        if (java.util.Arrays.equals(r1, com.C8112mc.f26373n) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
        if (java.util.Arrays.equals(r1, com.C8112mc.f26372m) != false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m43429f(com.C8055lY r12) {
        /*
            r11 = this;
            java.util.HashMap<java.lang.String, arm.q0$b>[] r0 = r11.f26389d
            r1 = 4
            r0 = r0[r1]
            java.lang.String r1 = "Compression"
            java.lang.Object r1 = r0.get(r1)
            com.lZ r1 = (com.C8056lZ) r1
            r2 = 6
            if (r1 == 0) goto Lc7
            java.nio.ByteOrder r3 = r11.f26391f
            int r1 = r1.m43536b(r3)
            r11.f26392g = r1
            r3 = 1
            if (r1 == r3) goto L22
            if (r1 == r2) goto Lc9
            r4 = 7
            if (r1 == r4) goto L22
            goto Lcc
        L22:
            java.lang.String r1 = "BitsPerSample"
            java.lang.Object r1 = r0.get(r1)
            com.lZ r1 = (com.C8056lZ) r1
            r4 = 0
            if (r1 == 0) goto L68
            java.nio.ByteOrder r5 = r11.f26391f
            java.lang.Object r1 = r1.m43534d(r5)
            int[] r1 = (int[]) r1
            int[] r5 = com.C8112mc.f26372m
            boolean r5 = java.util.Arrays.equals(r5, r1)
            if (r5 == 0) goto L3e
            goto L69
        L3e:
            int r5 = r11.f26388c
            r6 = 3
            if (r5 != r6) goto L68
            java.lang.String r5 = "PhotometricInterpretation"
            java.lang.Object r5 = r0.get(r5)
            com.lZ r5 = (com.C8056lZ) r5
            if (r5 == 0) goto L68
            java.nio.ByteOrder r6 = r11.f26391f
            int r5 = r5.m43536b(r6)
            if (r5 != r3) goto L5d
            int[] r6 = com.C8112mc.f26373n
            boolean r6 = java.util.Arrays.equals(r1, r6)
            if (r6 != 0) goto L69
        L5d:
            if (r5 != r2) goto L68
            int[] r2 = com.C8112mc.f26372m
            boolean r1 = java.util.Arrays.equals(r1, r2)
            if (r1 == 0) goto L68
            goto L69
        L68:
            r3 = 0
        L69:
            if (r3 == 0) goto Lcc
            java.lang.String r1 = "StripOffsets"
            java.lang.Object r1 = r0.get(r1)
            com.lZ r1 = (com.C8056lZ) r1
            java.lang.String r2 = "StripByteCounts"
            java.lang.Object r0 = r0.get(r2)
            com.lZ r0 = (com.C8056lZ) r0
            if (r1 == 0) goto Lcc
            if (r0 == 0) goto Lcc
            java.nio.ByteOrder r2 = r11.f26391f
            java.lang.Object r1 = r1.m43534d(r2)
            long[] r1 = m43439a(r1)
            java.nio.ByteOrder r2 = r11.f26391f
            java.lang.Object r0 = r0.m43534d(r2)
            long[] r0 = m43439a(r0)
            if (r1 != 0) goto L96
            goto Lcc
        L96:
            if (r0 != 0) goto L99
            goto Lcc
        L99:
            r2 = 0
            int r5 = r0.length
            r6 = 0
        L9d:
            if (r6 >= r5) goto La5
            r7 = r0[r6]
            long r2 = r2 + r7
            int r6 = r6 + 1
            goto L9d
        La5:
            int r3 = (int) r2
            byte[] r2 = new byte[r3]
            r3 = 0
            r5 = 0
            r6 = 0
        Lab:
            int r7 = r1.length
            if (r3 >= r7) goto Lcc
            r7 = r1[r3]
            int r8 = (int) r7
            r9 = r0[r3]
            int r7 = (int) r9
            int r8 = r8 - r5
            long r9 = (long) r8
            r12.m43543e(r9)
            int r5 = r5 + r8
            byte[] r8 = new byte[r7]
            r12.read(r8)
            int r5 = r5 + r7
            java.lang.System.arraycopy(r8, r4, r2, r6, r7)
            int r6 = r6 + r7
            int r3 = r3 + 1
            goto Lab
        Lc7:
            r11.f26392g = r2
        Lc9:
            r11.m43441a(r12, r0)
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C8112mc.m43429f(com.lY):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x0249, code lost:
        if (r5.m43536b(r23.f26391f) == 65535) goto L115;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0258 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ca  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m43435b(com.C8055lY r24, int r25) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C8112mc.m43435b(com.lY, int):void");
    }

    /* renamed from: c */
    public final void m43432c(C8055lY lYVar, int i) {
        C8056lZ lZVar;
        C8056lZ lZVar2;
        C8056lZ lZVar3;
        C8056lZ lZVar4 = this.f26389d[i].get(C0460a.f1716bG);
        C8056lZ lZVar5 = this.f26389d[i].get(C0460a.f1724bO);
        C8056lZ lZVar6 = this.f26389d[i].get(C0460a.f1722bM);
        C8056lZ lZVar7 = this.f26389d[i].get(C0460a.f1721bL);
        C8056lZ lZVar8 = this.f26389d[i].get(C0460a.f1723bN);
        if (lZVar4 != null) {
            if (lZVar4.f26201a == 5) {
                C8111mb[] mbVarArr = (C8111mb[]) lZVar4.m43534d(this.f26391f);
                if (mbVarArr == null || mbVarArr.length != 2) {
                    Arrays.toString(mbVarArr);
                    return;
                } else {
                    lZVar3 = C8056lZ.m43539a(mbVarArr[0], this.f26391f);
                    lZVar2 = C8056lZ.m43539a(mbVarArr[1], this.f26391f);
                }
            } else {
                int[] iArr = (int[]) lZVar4.m43534d(this.f26391f);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    lZVar3 = C8056lZ.m43541a(iArr[0], this.f26391f);
                    lZVar2 = C8056lZ.m43541a(iArr[1], this.f26391f);
                }
            }
            this.f26389d[i].put(C0460a.f1656a, lZVar3);
            this.f26389d[i].put(C0460a.f1709b, lZVar2);
        } else if (lZVar5 == null || lZVar6 == null || lZVar7 == null || lZVar8 == null) {
            C8056lZ lZVar9 = this.f26389d[i].get(C0460a.f1709b);
            C8056lZ lZVar10 = this.f26389d[i].get(C0460a.f1656a);
            if ((lZVar9 == null || lZVar10 == null) && (lZVar = this.f26389d[i].get(C0460a.f2034q)) != null) {
                m43442a(lYVar, lZVar.m43536b(this.f26391f), i);
            }
        } else {
            int b = lZVar5.m43536b(this.f26391f);
            int b2 = lZVar7.m43536b(this.f26391f);
            int b3 = lZVar8.m43536b(this.f26391f);
            int b4 = lZVar6.m43536b(this.f26391f);
            if (b2 > b && b3 > b4) {
                q0.b a = C8056lZ.m43541a(b2 - b, this.f26391f);
                q0.b a2 = C8056lZ.m43541a(b3 - b4, this.f26391f);
                this.f26389d[i].put(C0460a.f1709b, a);
                this.f26389d[i].put(C0460a.f1656a, a2);
            }
        }
    }

    /* renamed from: a */
    public final int m43440a(BufferedInputStream bufferedInputStream) {
        boolean z;
        boolean z2;
        boolean z3;
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i = 0;
        while (true) {
            byte[] bArr2 = f26374o;
            z = true;
            if (i >= bArr2.length) {
                z2 = true;
                break;
            } else if (bArr[i] != bArr2[i]) {
                z2 = false;
                break;
            } else {
                i++;
            }
        }
        if (z2) {
            return 4;
        }
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        int i2 = 0;
        while (true) {
            if (i2 >= bytes.length) {
                z3 = true;
                break;
            } else if (bArr[i2] != bytes[i2]) {
                z3 = false;
                break;
            } else {
                i2++;
            }
        }
        if (z3) {
            return 9;
        }
        C8055lY lYVar = new C8055lY(bArr);
        ByteOrder e = m43430e(lYVar);
        this.f26391f = e;
        lYVar.f26198b = e;
        short readShort = lYVar.readShort();
        lYVar.close();
        if (readShort == 20306 || readShort == 21330) {
            return 7;
        }
        C8055lY lYVar2 = new C8055lY(bArr);
        ByteOrder e2 = m43430e(lYVar2);
        this.f26391f = e2;
        lYVar2.f26198b = e2;
        short readShort2 = lYVar2.readShort();
        lYVar2.close();
        if (readShort2 != 85) {
            z = false;
        }
        return z ? 10 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m43444a(com.C8055lY r7) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C8112mc.m43444a(com.lY):void");
    }

    /* renamed from: a */
    public final void m43443a(C8055lY lYVar, int i) {
        ByteOrder e = m43430e(lYVar);
        this.f26391f = e;
        lYVar.f26198b = e;
        int readUnsignedShort = lYVar.readUnsignedShort();
        int i2 = this.f26388c;
        if (i2 == 7 || i2 == 10 || readUnsignedShort == 42) {
            int readInt = lYVar.readInt();
            if (readInt < 8 || readInt >= i) {
                throw new IOException("Invalid first Ifd offset: " + readInt);
            }
            int i3 = readInt - 8;
            if (i3 > 0 && lYVar.skipBytes(i3) != i3) {
                throw new IOException("Couldn't jump to first Ifd: " + i3);
            }
            return;
        }
        StringBuilder a = C7565hQ.m44562a("Invalid start code: ");
        a.append(Integer.toHexString(readUnsignedShort));
        throw new IOException(a.toString());
    }
}
