package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* compiled from: MimeTypes.java */
/* loaded from: classes.dex */
public final class n {
    public static final String A = "audio/eac3";
    public static final String B = "audio/eac3-joc";
    public static final String C = "audio/true-hd";
    public static final String D = "audio/vnd.dts";
    public static final String E = "audio/vnd.dts.hd";
    public static final String F = "audio/vnd.dts.hd;profile=lbr";
    public static final String G = "audio/vorbis";
    public static final String H = "audio/opus";
    public static final String I = "audio/3gpp";
    public static final String J = "audio/amr-wb";
    public static final String K = "audio/flac";
    public static final String L = "audio/alac";
    public static final String M = "audio/gsm";
    public static final String N = "audio/x-unknown";
    public static final String O = "text/vtt";
    public static final String P = "text/x-ssa";
    public static final String Q = "application/mp4";
    public static final String R = "application/webm";
    public static final String S = "application/dash+xml";
    public static final String T = "application/x-mpegURL";
    public static final String U = "application/vnd.ms-sstr+xml";
    public static final String V = "application/id3";
    public static final String W = "application/cea-608";
    public static final String X = "application/cea-708";
    public static final String Y = "application/x-subrip";
    public static final String Z = "application/ttml+xml";

    /* renamed from: a  reason: collision with root package name */
    public static final String f5661a = "video";
    public static final String a0 = "application/x-quicktime-tx3g";

    /* renamed from: b  reason: collision with root package name */
    public static final String f5662b = "audio";
    public static final String b0 = "application/x-mp4-vtt";

    /* renamed from: c  reason: collision with root package name */
    public static final String f5663c = "text";
    public static final String c0 = "application/x-mp4-cea-608";

    /* renamed from: d  reason: collision with root package name */
    public static final String f5664d = "application";
    public static final String d0 = "application/x-rawcc";
    public static final String e = "video/mp4";
    public static final String e0 = "application/vobsub";
    public static final String f = "video/webm";
    public static final String f0 = "application/pgs";
    public static final String g = "video/3gpp";
    public static final String g0 = "application/x-scte35";
    public static final String h = "video/avc";
    public static final String h0 = "application/x-camera-motion";
    public static final String i = "video/hevc";
    public static final String i0 = "application/x-emsg";
    public static final String j = "video/x-vnd.on2.vp8";
    public static final String j0 = "application/dvbsubs";
    public static final String k = "video/x-vnd.on2.vp9";
    public static final String k0 = "application/x-exif";
    public static final String l = "video/mp4v-es";
    private static final ArrayList<a> l0 = new ArrayList<>();
    public static final String m = "video/mpeg";
    public static final String n = "video/mpeg2";
    public static final String o = "video/wvc1";
    public static final String p = "video/x-unknown";
    public static final String q = "audio/mp4";
    public static final String r = "audio/mp4a-latm";
    public static final String s = "audio/webm";
    public static final String t = "audio/mpeg";
    public static final String u = "audio/mpeg-L1";
    public static final String v = "audio/mpeg-L2";
    public static final String w = "audio/raw";
    public static final String x = "audio/g711-alaw";
    public static final String y = "audio/g711-mlaw";
    public static final String z = "audio/ac3";

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MimeTypes.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f5665a;

        /* renamed from: b  reason: collision with root package name */
        public final String f5666b;

        /* renamed from: c  reason: collision with root package name */
        public final int f5667c;

        public a(String str, String str2, int i) {
            this.f5665a = str;
            this.f5666b = str2;
            this.f5667c = i;
        }
    }

    private n() {
    }

    @Nullable
    public static String a(int i2) {
        if (i2 == 32) {
            return l;
        }
        if (i2 == 33) {
            return h;
        }
        if (i2 == 35) {
            return i;
        }
        if (i2 == 64) {
            return r;
        }
        if (i2 == 163) {
            return o;
        }
        if (i2 == 177) {
            return k;
        }
        if (i2 == 165) {
            return z;
        }
        if (i2 == 166) {
            return A;
        }
        switch (i2) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return n;
            case 102:
            case 103:
            case 104:
                return r;
            case 105:
            case 107:
                return t;
            case 106:
                return m;
            default:
                switch (i2) {
                    case 169:
                    case 172:
                        return D;
                    case 170:
                    case 171:
                        return E;
                    case 173:
                        return H;
                    default:
                        return null;
                }
        }
    }

    public static void a(String str, String str2, int i2) {
        a aVar = new a(str, str2, i2);
        int size = l0.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            } else if (str.equals(l0.get(i3).f5665a)) {
                l0.remove(i3);
                break;
            } else {
                i3++;
            }
        }
        l0.add(aVar);
    }

    @Nullable
    private static String b(String str) {
        int size = l0.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = l0.get(i2);
            if (str.startsWith(aVar.f5666b)) {
                return aVar.f5665a;
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int c(String str) {
        char c2;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals(B)) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -1095064472:
                if (str.equals(D)) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 187078296:
                if (str.equals(z)) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 1504578661:
                if (str.equals(A)) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 1505942594:
                if (str.equals(E)) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 1556697186:
                if (str.equals(C)) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            return 5;
        }
        if (c2 == 1 || c2 == 2) {
            return 6;
        }
        if (c2 == 3) {
            return 7;
        }
        if (c2 != 4) {
            return c2 != 5 ? 0 : 14;
        }
        return 8;
    }

    @Nullable
    public static String d(@Nullable String str) {
        String str2 = null;
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if (trim.startsWith("avc1") || trim.startsWith("avc3")) {
            return h;
        }
        if (trim.startsWith("hev1") || trim.startsWith("hvc1")) {
            return i;
        }
        if (trim.startsWith("vp9") || trim.startsWith("vp09")) {
            return k;
        }
        if (trim.startsWith("vp8") || trim.startsWith("vp08")) {
            return j;
        }
        if (!trim.startsWith("mp4a")) {
            return (trim.startsWith("ac-3") || trim.startsWith("dac3")) ? z : (trim.startsWith("ec-3") || trim.startsWith("dec3")) ? A : trim.startsWith("ec+3") ? B : (trim.startsWith("dtsc") || trim.startsWith("dtse")) ? D : (trim.startsWith("dtsh") || trim.startsWith("dtsl")) ? E : trim.startsWith("opus") ? H : trim.startsWith("vorbis") ? G : b(trim);
        }
        if (trim.startsWith("mp4a.")) {
            String substring = trim.substring(5);
            if (substring.length() >= 2) {
                try {
                    str2 = a(Integer.parseInt(b0.l(substring.substring(0, 2)), 16));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return str2 == null ? r : str2;
    }

    @Nullable
    private static String e(@Nullable String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(47);
        if (indexOf != -1) {
            return str.substring(0, indexOf);
        }
        throw new IllegalArgumentException("Invalid mime type: " + str);
    }

    public static int f(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (k(str)) {
            return 1;
        }
        if (m(str)) {
            return 2;
        }
        if (l(str) || W.equals(str) || X.equals(str) || c0.equals(str) || Y.equals(str) || Z.equals(str) || a0.equals(str) || b0.equals(str) || d0.equals(str) || e0.equals(str) || f0.equals(str) || j0.equals(str)) {
            return 3;
        }
        if (V.equals(str) || i0.equals(str) || g0.equals(str) || h0.equals(str)) {
            return 4;
        }
        return g(str);
    }

    private static int g(String str) {
        int size = l0.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = l0.get(i2);
            if (str.equals(aVar.f5665a)) {
                return aVar.f5667c;
            }
        }
        return -1;
    }

    public static int h(String str) {
        return f(d(str));
    }

    @Nullable
    public static String i(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : b0.a(str, ",")) {
            String d2 = d(str2);
            if (d2 != null && m(d2)) {
                return d2;
            }
        }
        return null;
    }

    public static boolean j(String str) {
        return f5664d.equals(e(str));
    }

    public static boolean k(String str) {
        return "audio".equals(e(str));
    }

    public static boolean l(String str) {
        return "text".equals(e(str));
    }

    public static boolean m(String str) {
        return "video".equals(e(str));
    }

    @Nullable
    public static String a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : b0.a(str, ",")) {
            String d2 = d(str2);
            if (d2 != null && k(d2)) {
                return d2;
            }
        }
        return null;
    }
}
