package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.C0316a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p006b.p021e.p022a.p023a.C0945c;
import p006b.p021e.p024b.p025k.C0974e;
import p006b.p021e.p024b.p025k.C0983j;

/* renamed from: androidx.constraintlayout.widget.c */
/* loaded from: classes.dex */
public class C0408c {

    /* renamed from: a */
    private static final int[] f2024a = {0, 4, 8};

    /* renamed from: b */
    private static SparseIntArray f2025b;

    /* renamed from: c */
    private boolean f2026c;

    /* renamed from: d */
    private HashMap<String, C0402a> f2027d = new HashMap<>();

    /* renamed from: e */
    private boolean f2028e = true;

    /* renamed from: f */
    private HashMap<Integer, C0409a> f2029f = new HashMap<>();

    /* renamed from: androidx.constraintlayout.widget.c$a */
    /* loaded from: classes.dex */
    public static class C0409a {

        /* renamed from: a */
        int f2030a;

        /* renamed from: b */
        public final C0412d f2031b = new C0412d();

        /* renamed from: c */
        public final C0411c f2032c = new C0411c();

        /* renamed from: d */
        public final C0410b f2033d = new C0410b();

        /* renamed from: e */
        public final C0413e f2034e = new C0413e();

        /* renamed from: f */
        public HashMap<String, C0402a> f2035f = new HashMap<>();

        /* renamed from: f */
        public void m24846f(int i, ConstraintLayout.C0398b c0398b) {
            this.f2030a = i;
            C0410b c0410b = this.f2033d;
            c0410b.f2078i = c0398b.f1936d;
            c0410b.f2080j = c0398b.f1938e;
            c0410b.f2082k = c0398b.f1940f;
            c0410b.f2084l = c0398b.f1942g;
            c0410b.f2085m = c0398b.f1944h;
            c0410b.f2086n = c0398b.f1946i;
            c0410b.f2087o = c0398b.f1948j;
            c0410b.f2088p = c0398b.f1950k;
            c0410b.f2089q = c0398b.f1952l;
            c0410b.f2090r = c0398b.f1960p;
            c0410b.f2091s = c0398b.f1961q;
            c0410b.f2092t = c0398b.f1962r;
            c0410b.f2093u = c0398b.f1963s;
            c0410b.f2094v = c0398b.f1970z;
            c0410b.f2095w = c0398b.f1904A;
            c0410b.f2096x = c0398b.f1905B;
            c0410b.f2097y = c0398b.f1954m;
            c0410b.f2098z = c0398b.f1956n;
            c0410b.f2037A = c0398b.f1958o;
            c0410b.f2038B = c0398b.f1920Q;
            c0410b.f2039C = c0398b.f1921R;
            c0410b.f2040D = c0398b.f1922S;
            c0410b.f2076h = c0398b.f1934c;
            c0410b.f2072f = c0398b.f1930a;
            c0410b.f2074g = c0398b.f1932b;
            C0410b c0410b2 = this.f2033d;
            c0410b2.f2068d = ((ViewGroup.MarginLayoutParams) c0398b).width;
            c0410b2.f2070e = ((ViewGroup.MarginLayoutParams) c0398b).height;
            c0410b2.f2041E = ((ViewGroup.MarginLayoutParams) c0398b).leftMargin;
            c0410b2.f2042F = ((ViewGroup.MarginLayoutParams) c0398b).rightMargin;
            c0410b2.f2043G = ((ViewGroup.MarginLayoutParams) c0398b).topMargin;
            c0410b2.f2044H = ((ViewGroup.MarginLayoutParams) c0398b).bottomMargin;
            c0410b2.f2053Q = c0398b.f1909F;
            c0410b2.f2054R = c0398b.f1908E;
            c0410b2.f2056T = c0398b.f1911H;
            c0410b2.f2055S = c0398b.f1910G;
            c0410b2.f2079i0 = c0398b.f1923T;
            c0410b2.f2081j0 = c0398b.f1924U;
            c0410b2.f2057U = c0398b.f1912I;
            c0410b2.f2058V = c0398b.f1913J;
            c0410b2.f2059W = c0398b.f1916M;
            c0410b2.f2060X = c0398b.f1917N;
            c0410b2.f2061Y = c0398b.f1914K;
            c0410b2.f2062Z = c0398b.f1915L;
            c0410b2.f2063a0 = c0398b.f1918O;
            c0410b2.f2065b0 = c0398b.f1919P;
            c0410b2.f2077h0 = c0398b.f1925V;
            c0410b2.f2048L = c0398b.f1965u;
            c0410b2.f2050N = c0398b.f1967w;
            c0410b2.f2047K = c0398b.f1964t;
            c0410b2.f2049M = c0398b.f1966v;
            C0410b c0410b3 = this.f2033d;
            c0410b3.f2052P = c0398b.f1968x;
            c0410b3.f2051O = c0398b.f1969y;
            if (Build.VERSION.SDK_INT >= 17) {
                c0410b3.f2045I = c0398b.getMarginEnd();
                this.f2033d.f2046J = c0398b.getMarginStart();
            }
        }

        /* renamed from: g */
        public void m24845g(int i, Constraints.C0401a c0401a) {
            m24846f(i, c0401a);
            this.f2031b.f2110d = c0401a.f1983p0;
            C0413e c0413e = this.f2034e;
            c0413e.f2114c = c0401a.f1986s0;
            c0413e.f2115d = c0401a.f1987t0;
            c0413e.f2116e = c0401a.f1988u0;
            c0413e.f2117f = c0401a.f1989v0;
            c0413e.f2118g = c0401a.f1990w0;
            c0413e.f2119h = c0401a.f1991x0;
            c0413e.f2120i = c0401a.f1992y0;
            c0413e.f2121j = c0401a.f1993z0;
            c0413e.f2122k = c0401a.f1981A0;
            c0413e.f2123l = c0401a.f1982B0;
            c0413e.f2125n = c0401a.f1985r0;
            c0413e.f2124m = c0401a.f1984q0;
        }

        /* renamed from: h */
        public void m24844h(ConstraintHelper constraintHelper, int i, Constraints.C0401a c0401a) {
            m24845g(i, c0401a);
            if (constraintHelper instanceof Barrier) {
                C0410b c0410b = this.f2033d;
                c0410b.f2071e0 = 1;
                Barrier barrier = (Barrier) constraintHelper;
                c0410b.f2067c0 = barrier.getType();
                this.f2033d.f2073f0 = barrier.getReferencedIds();
                this.f2033d.f2069d0 = barrier.getMargin();
            }
        }

        /* renamed from: d */
        public void m24848d(ConstraintLayout.C0398b c0398b) {
            C0410b c0410b = this.f2033d;
            c0398b.f1936d = c0410b.f2078i;
            c0398b.f1938e = c0410b.f2080j;
            c0398b.f1940f = c0410b.f2082k;
            c0398b.f1942g = c0410b.f2084l;
            c0398b.f1944h = c0410b.f2085m;
            c0398b.f1946i = c0410b.f2086n;
            c0398b.f1948j = c0410b.f2087o;
            c0398b.f1950k = c0410b.f2088p;
            c0398b.f1952l = c0410b.f2089q;
            c0398b.f1960p = c0410b.f2090r;
            c0398b.f1961q = c0410b.f2091s;
            c0398b.f1962r = c0410b.f2092t;
            c0398b.f1963s = c0410b.f2093u;
            ((ViewGroup.MarginLayoutParams) c0398b).leftMargin = c0410b.f2041E;
            ((ViewGroup.MarginLayoutParams) c0398b).rightMargin = c0410b.f2042F;
            ((ViewGroup.MarginLayoutParams) c0398b).topMargin = c0410b.f2043G;
            ((ViewGroup.MarginLayoutParams) c0398b).bottomMargin = c0410b.f2044H;
            c0398b.f1968x = c0410b.f2052P;
            c0398b.f1969y = c0410b.f2051O;
            c0398b.f1965u = c0410b.f2048L;
            c0398b.f1967w = c0410b.f2050N;
            c0398b.f1970z = c0410b.f2094v;
            c0398b.f1904A = c0410b.f2095w;
            c0398b.f1954m = c0410b.f2097y;
            c0398b.f1956n = c0410b.f2098z;
            C0410b c0410b2 = this.f2033d;
            c0398b.f1958o = c0410b2.f2037A;
            c0398b.f1905B = c0410b2.f2096x;
            c0398b.f1920Q = c0410b2.f2038B;
            c0398b.f1921R = c0410b2.f2039C;
            c0398b.f1909F = c0410b2.f2053Q;
            c0398b.f1908E = c0410b2.f2054R;
            c0398b.f1911H = c0410b2.f2056T;
            c0398b.f1910G = c0410b2.f2055S;
            c0398b.f1923T = c0410b2.f2079i0;
            c0398b.f1924U = c0410b2.f2081j0;
            c0398b.f1912I = c0410b2.f2057U;
            c0398b.f1913J = c0410b2.f2058V;
            c0398b.f1916M = c0410b2.f2059W;
            c0398b.f1917N = c0410b2.f2060X;
            c0398b.f1914K = c0410b2.f2061Y;
            c0398b.f1915L = c0410b2.f2062Z;
            c0398b.f1918O = c0410b2.f2063a0;
            c0398b.f1919P = c0410b2.f2065b0;
            c0398b.f1922S = c0410b2.f2040D;
            c0398b.f1934c = c0410b2.f2076h;
            c0398b.f1930a = c0410b2.f2072f;
            c0398b.f1932b = c0410b2.f2074g;
            ((ViewGroup.MarginLayoutParams) c0398b).width = c0410b2.f2068d;
            ((ViewGroup.MarginLayoutParams) c0398b).height = c0410b2.f2070e;
            String str = c0410b2.f2077h0;
            if (str != null) {
                c0398b.f1925V = str;
            }
            if (Build.VERSION.SDK_INT >= 17) {
                c0398b.setMarginStart(this.f2033d.f2046J);
                c0398b.setMarginEnd(this.f2033d.f2045I);
            }
            c0398b.m24910c();
        }

        /* renamed from: e */
        public C0409a clone() {
            C0409a c0409a = new C0409a();
            c0409a.f2033d.m24843a(this.f2033d);
            c0409a.f2032c.m24841a(this.f2032c);
            c0409a.f2031b.m24839a(this.f2031b);
            c0409a.f2034e.m24837a(this.f2034e);
            c0409a.f2030a = this.f2030a;
            return c0409a;
        }
    }

    /* renamed from: androidx.constraintlayout.widget.c$b */
    /* loaded from: classes.dex */
    public static class C0410b {

        /* renamed from: a */
        private static SparseIntArray f2036a;

        /* renamed from: d */
        public int f2068d;

        /* renamed from: e */
        public int f2070e;

        /* renamed from: f0 */
        public int[] f2073f0;

        /* renamed from: g0 */
        public String f2075g0;

        /* renamed from: h0 */
        public String f2077h0;

        /* renamed from: b */
        public boolean f2064b = false;

        /* renamed from: c */
        public boolean f2066c = false;

        /* renamed from: f */
        public int f2072f = -1;

        /* renamed from: g */
        public int f2074g = -1;

        /* renamed from: h */
        public float f2076h = -1.0f;

        /* renamed from: i */
        public int f2078i = -1;

        /* renamed from: j */
        public int f2080j = -1;

        /* renamed from: k */
        public int f2082k = -1;

        /* renamed from: l */
        public int f2084l = -1;

        /* renamed from: m */
        public int f2085m = -1;

        /* renamed from: n */
        public int f2086n = -1;

        /* renamed from: o */
        public int f2087o = -1;

        /* renamed from: p */
        public int f2088p = -1;

        /* renamed from: q */
        public int f2089q = -1;

        /* renamed from: r */
        public int f2090r = -1;

        /* renamed from: s */
        public int f2091s = -1;

        /* renamed from: t */
        public int f2092t = -1;

        /* renamed from: u */
        public int f2093u = -1;

        /* renamed from: v */
        public float f2094v = 0.5f;

        /* renamed from: w */
        public float f2095w = 0.5f;

        /* renamed from: x */
        public String f2096x = null;

        /* renamed from: y */
        public int f2097y = -1;

        /* renamed from: z */
        public int f2098z = 0;

        /* renamed from: A */
        public float f2037A = 0.0f;

        /* renamed from: B */
        public int f2038B = -1;

        /* renamed from: C */
        public int f2039C = -1;

        /* renamed from: D */
        public int f2040D = -1;

        /* renamed from: E */
        public int f2041E = -1;

        /* renamed from: F */
        public int f2042F = -1;

        /* renamed from: G */
        public int f2043G = -1;

        /* renamed from: H */
        public int f2044H = -1;

        /* renamed from: I */
        public int f2045I = -1;

        /* renamed from: J */
        public int f2046J = -1;

        /* renamed from: K */
        public int f2047K = -1;

        /* renamed from: L */
        public int f2048L = -1;

        /* renamed from: M */
        public int f2049M = -1;

        /* renamed from: N */
        public int f2050N = -1;

        /* renamed from: O */
        public int f2051O = -1;

        /* renamed from: P */
        public int f2052P = -1;

        /* renamed from: Q */
        public float f2053Q = -1.0f;

        /* renamed from: R */
        public float f2054R = -1.0f;

        /* renamed from: S */
        public int f2055S = 0;

        /* renamed from: T */
        public int f2056T = 0;

        /* renamed from: U */
        public int f2057U = 0;

        /* renamed from: V */
        public int f2058V = 0;

        /* renamed from: W */
        public int f2059W = -1;

        /* renamed from: X */
        public int f2060X = -1;

        /* renamed from: Y */
        public int f2061Y = -1;

        /* renamed from: Z */
        public int f2062Z = -1;

        /* renamed from: a0 */
        public float f2063a0 = 1.0f;

        /* renamed from: b0 */
        public float f2065b0 = 1.0f;

        /* renamed from: c0 */
        public int f2067c0 = -1;

        /* renamed from: d0 */
        public int f2069d0 = 0;

        /* renamed from: e0 */
        public int f2071e0 = -1;

        /* renamed from: i0 */
        public boolean f2079i0 = false;

        /* renamed from: j0 */
        public boolean f2081j0 = false;

        /* renamed from: k0 */
        public boolean f2083k0 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2036a = sparseIntArray;
            sparseIntArray.append(C0416f.f2268P5, 24);
            f2036a.append(C0416f.f2277Q5, 25);
            f2036a.append(C0416f.f2295S5, 28);
            f2036a.append(C0416f.f2304T5, 29);
            f2036a.append(C0416f.f2349Y5, 35);
            f2036a.append(C0416f.f2340X5, 34);
            f2036a.append(C0416f.f2133A5, 4);
            f2036a.append(C0416f.f2605z5, 3);
            f2036a.append(C0416f.f2587x5, 1);
            f2036a.append(C0416f.f2398d6, 6);
            f2036a.append(C0416f.f2408e6, 7);
            f2036a.append(C0416f.f2196H5, 17);
            f2036a.append(C0416f.f2205I5, 18);
            f2036a.append(C0416f.f2214J5, 19);
            f2036a.append(C0416f.f2447i5, 26);
            f2036a.append(C0416f.f2313U5, 31);
            f2036a.append(C0416f.f2322V5, 32);
            f2036a.append(C0416f.f2187G5, 10);
            f2036a.append(C0416f.f2178F5, 9);
            f2036a.append(C0416f.f2438h6, 13);
            f2036a.append(C0416f.f2468k6, 16);
            f2036a.append(C0416f.f2448i6, 14);
            f2036a.append(C0416f.f2418f6, 11);
            f2036a.append(C0416f.f2458j6, 15);
            f2036a.append(C0416f.f2428g6, 12);
            f2036a.append(C0416f.f2378b6, 38);
            f2036a.append(C0416f.f2250N5, 37);
            f2036a.append(C0416f.f2241M5, 39);
            f2036a.append(C0416f.f2368a6, 40);
            f2036a.append(C0416f.f2232L5, 20);
            f2036a.append(C0416f.f2358Z5, 36);
            f2036a.append(C0416f.f2169E5, 5);
            f2036a.append(C0416f.f2259O5, 76);
            f2036a.append(C0416f.f2331W5, 76);
            f2036a.append(C0416f.f2286R5, 76);
            f2036a.append(C0416f.f2596y5, 76);
            f2036a.append(C0416f.f2578w5, 76);
            f2036a.append(C0416f.f2477l5, 23);
            f2036a.append(C0416f.f2497n5, 27);
            f2036a.append(C0416f.f2515p5, 30);
            f2036a.append(C0416f.f2524q5, 8);
            f2036a.append(C0416f.f2487m5, 33);
            f2036a.append(C0416f.f2506o5, 2);
            f2036a.append(C0416f.f2457j5, 22);
            f2036a.append(C0416f.f2467k5, 21);
            f2036a.append(C0416f.f2142B5, 61);
            f2036a.append(C0416f.f2160D5, 62);
            f2036a.append(C0416f.f2151C5, 63);
            f2036a.append(C0416f.f2388c6, 69);
            f2036a.append(C0416f.f2223K5, 70);
            f2036a.append(C0416f.f2560u5, 71);
            f2036a.append(C0416f.f2542s5, 72);
            f2036a.append(C0416f.f2551t5, 73);
            f2036a.append(C0416f.f2569v5, 74);
            f2036a.append(C0416f.f2533r5, 75);
        }

        /* renamed from: a */
        public void m24843a(C0410b c0410b) {
            this.f2064b = c0410b.f2064b;
            this.f2068d = c0410b.f2068d;
            this.f2066c = c0410b.f2066c;
            this.f2070e = c0410b.f2070e;
            this.f2072f = c0410b.f2072f;
            this.f2074g = c0410b.f2074g;
            this.f2076h = c0410b.f2076h;
            this.f2078i = c0410b.f2078i;
            this.f2080j = c0410b.f2080j;
            this.f2082k = c0410b.f2082k;
            this.f2084l = c0410b.f2084l;
            this.f2085m = c0410b.f2085m;
            this.f2086n = c0410b.f2086n;
            this.f2087o = c0410b.f2087o;
            this.f2088p = c0410b.f2088p;
            this.f2089q = c0410b.f2089q;
            this.f2090r = c0410b.f2090r;
            this.f2091s = c0410b.f2091s;
            this.f2092t = c0410b.f2092t;
            this.f2093u = c0410b.f2093u;
            this.f2094v = c0410b.f2094v;
            this.f2095w = c0410b.f2095w;
            this.f2096x = c0410b.f2096x;
            this.f2097y = c0410b.f2097y;
            this.f2098z = c0410b.f2098z;
            this.f2037A = c0410b.f2037A;
            this.f2038B = c0410b.f2038B;
            this.f2039C = c0410b.f2039C;
            this.f2040D = c0410b.f2040D;
            this.f2041E = c0410b.f2041E;
            this.f2042F = c0410b.f2042F;
            this.f2043G = c0410b.f2043G;
            this.f2044H = c0410b.f2044H;
            this.f2045I = c0410b.f2045I;
            this.f2046J = c0410b.f2046J;
            this.f2047K = c0410b.f2047K;
            this.f2048L = c0410b.f2048L;
            this.f2049M = c0410b.f2049M;
            this.f2050N = c0410b.f2050N;
            this.f2051O = c0410b.f2051O;
            this.f2052P = c0410b.f2052P;
            this.f2053Q = c0410b.f2053Q;
            this.f2054R = c0410b.f2054R;
            this.f2055S = c0410b.f2055S;
            this.f2056T = c0410b.f2056T;
            this.f2057U = c0410b.f2057U;
            this.f2058V = c0410b.f2058V;
            this.f2059W = c0410b.f2059W;
            this.f2060X = c0410b.f2060X;
            this.f2061Y = c0410b.f2061Y;
            this.f2062Z = c0410b.f2062Z;
            this.f2063a0 = c0410b.f2063a0;
            this.f2065b0 = c0410b.f2065b0;
            this.f2067c0 = c0410b.f2067c0;
            this.f2069d0 = c0410b.f2069d0;
            this.f2071e0 = c0410b.f2071e0;
            this.f2077h0 = c0410b.f2077h0;
            int[] iArr = c0410b.f2073f0;
            if (iArr != null) {
                this.f2073f0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f2073f0 = null;
            }
            this.f2075g0 = c0410b.f2075g0;
            this.f2079i0 = c0410b.f2079i0;
            this.f2081j0 = c0410b.f2081j0;
            this.f2083k0 = c0410b.f2083k0;
        }

        /* renamed from: b */
        void m24842b(Context context, AttributeSet attributeSet) {
            StringBuilder sb;
            String str;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416f.f2437h5);
            this.f2066c = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                int i2 = f2036a.get(index);
                if (i2 == 80) {
                    this.f2079i0 = obtainStyledAttributes.getBoolean(index, this.f2079i0);
                } else if (i2 != 81) {
                    switch (i2) {
                        case 1:
                            this.f2089q = C0408c.m24853y(obtainStyledAttributes, index, this.f2089q);
                            continue;
                        case 2:
                            this.f2044H = obtainStyledAttributes.getDimensionPixelSize(index, this.f2044H);
                            continue;
                        case 3:
                            this.f2088p = C0408c.m24853y(obtainStyledAttributes, index, this.f2088p);
                            continue;
                        case 4:
                            this.f2087o = C0408c.m24853y(obtainStyledAttributes, index, this.f2087o);
                            continue;
                        case 5:
                            this.f2096x = obtainStyledAttributes.getString(index);
                            continue;
                        case 6:
                            this.f2038B = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2038B);
                            continue;
                        case 7:
                            this.f2039C = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2039C);
                            continue;
                        case 8:
                            if (Build.VERSION.SDK_INT >= 17) {
                                this.f2045I = obtainStyledAttributes.getDimensionPixelSize(index, this.f2045I);
                                break;
                            } else {
                                continue;
                            }
                        case 9:
                            this.f2093u = C0408c.m24853y(obtainStyledAttributes, index, this.f2093u);
                            continue;
                        case 10:
                            this.f2092t = C0408c.m24853y(obtainStyledAttributes, index, this.f2092t);
                            continue;
                        case 11:
                            this.f2050N = obtainStyledAttributes.getDimensionPixelSize(index, this.f2050N);
                            continue;
                        case 12:
                            this.f2051O = obtainStyledAttributes.getDimensionPixelSize(index, this.f2051O);
                            continue;
                        case 13:
                            this.f2047K = obtainStyledAttributes.getDimensionPixelSize(index, this.f2047K);
                            continue;
                        case 14:
                            this.f2049M = obtainStyledAttributes.getDimensionPixelSize(index, this.f2049M);
                            continue;
                        case 15:
                            this.f2052P = obtainStyledAttributes.getDimensionPixelSize(index, this.f2052P);
                            continue;
                        case 16:
                            this.f2048L = obtainStyledAttributes.getDimensionPixelSize(index, this.f2048L);
                            continue;
                        case 17:
                            this.f2072f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2072f);
                            continue;
                        case 18:
                            this.f2074g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2074g);
                            continue;
                        case 19:
                            this.f2076h = obtainStyledAttributes.getFloat(index, this.f2076h);
                            continue;
                        case 20:
                            this.f2094v = obtainStyledAttributes.getFloat(index, this.f2094v);
                            continue;
                        case 21:
                            this.f2070e = obtainStyledAttributes.getLayoutDimension(index, this.f2070e);
                            continue;
                        case 22:
                            this.f2068d = obtainStyledAttributes.getLayoutDimension(index, this.f2068d);
                            continue;
                        case 23:
                            this.f2041E = obtainStyledAttributes.getDimensionPixelSize(index, this.f2041E);
                            continue;
                        case 24:
                            this.f2078i = C0408c.m24853y(obtainStyledAttributes, index, this.f2078i);
                            continue;
                        case 25:
                            this.f2080j = C0408c.m24853y(obtainStyledAttributes, index, this.f2080j);
                            continue;
                        case 26:
                            this.f2040D = obtainStyledAttributes.getInt(index, this.f2040D);
                            continue;
                        case 27:
                            this.f2042F = obtainStyledAttributes.getDimensionPixelSize(index, this.f2042F);
                            continue;
                        case 28:
                            this.f2082k = C0408c.m24853y(obtainStyledAttributes, index, this.f2082k);
                            continue;
                        case 29:
                            this.f2084l = C0408c.m24853y(obtainStyledAttributes, index, this.f2084l);
                            continue;
                        case 30:
                            if (Build.VERSION.SDK_INT >= 17) {
                                this.f2046J = obtainStyledAttributes.getDimensionPixelSize(index, this.f2046J);
                                break;
                            } else {
                                continue;
                            }
                        case 31:
                            this.f2090r = C0408c.m24853y(obtainStyledAttributes, index, this.f2090r);
                            continue;
                        case 32:
                            this.f2091s = C0408c.m24853y(obtainStyledAttributes, index, this.f2091s);
                            continue;
                        case 33:
                            this.f2043G = obtainStyledAttributes.getDimensionPixelSize(index, this.f2043G);
                            continue;
                        case 34:
                            this.f2086n = C0408c.m24853y(obtainStyledAttributes, index, this.f2086n);
                            continue;
                        case 35:
                            this.f2085m = C0408c.m24853y(obtainStyledAttributes, index, this.f2085m);
                            continue;
                        case 36:
                            this.f2095w = obtainStyledAttributes.getFloat(index, this.f2095w);
                            continue;
                        case 37:
                            this.f2054R = obtainStyledAttributes.getFloat(index, this.f2054R);
                            continue;
                        case 38:
                            this.f2053Q = obtainStyledAttributes.getFloat(index, this.f2053Q);
                            continue;
                        case 39:
                            this.f2055S = obtainStyledAttributes.getInt(index, this.f2055S);
                            continue;
                        case 40:
                            this.f2056T = obtainStyledAttributes.getInt(index, this.f2056T);
                            continue;
                        default:
                            switch (i2) {
                                case 54:
                                    this.f2057U = obtainStyledAttributes.getInt(index, this.f2057U);
                                    continue;
                                case 55:
                                    this.f2058V = obtainStyledAttributes.getInt(index, this.f2058V);
                                    continue;
                                case 56:
                                    this.f2059W = obtainStyledAttributes.getDimensionPixelSize(index, this.f2059W);
                                    continue;
                                case 57:
                                    this.f2060X = obtainStyledAttributes.getDimensionPixelSize(index, this.f2060X);
                                    continue;
                                case 58:
                                    this.f2061Y = obtainStyledAttributes.getDimensionPixelSize(index, this.f2061Y);
                                    continue;
                                case 59:
                                    this.f2062Z = obtainStyledAttributes.getDimensionPixelSize(index, this.f2062Z);
                                    continue;
                                default:
                                    switch (i2) {
                                        case 61:
                                            this.f2097y = C0408c.m24853y(obtainStyledAttributes, index, this.f2097y);
                                            continue;
                                        case 62:
                                            this.f2098z = obtainStyledAttributes.getDimensionPixelSize(index, this.f2098z);
                                            continue;
                                        case 63:
                                            this.f2037A = obtainStyledAttributes.getFloat(index, this.f2037A);
                                            continue;
                                        default:
                                            switch (i2) {
                                                case 69:
                                                    this.f2063a0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 70:
                                                    this.f2065b0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    break;
                                                case 72:
                                                    this.f2067c0 = obtainStyledAttributes.getInt(index, this.f2067c0);
                                                    break;
                                                case 73:
                                                    this.f2069d0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2069d0);
                                                    break;
                                                case 74:
                                                    this.f2075g0 = obtainStyledAttributes.getString(index);
                                                    break;
                                                case 75:
                                                    this.f2083k0 = obtainStyledAttributes.getBoolean(index, this.f2083k0);
                                                    break;
                                                case 76:
                                                    sb = new StringBuilder();
                                                    str = "unused attribute 0x";
                                                    sb.append(str);
                                                    sb.append(Integer.toHexString(index));
                                                    sb.append("   ");
                                                    sb.append(f2036a.get(index));
                                                    Log.w("ConstraintSet", sb.toString());
                                                    continue;
                                                    continue;
                                                    continue;
                                                case 77:
                                                    this.f2077h0 = obtainStyledAttributes.getString(index);
                                                    break;
                                                default:
                                                    sb = new StringBuilder();
                                                    str = "Unknown attribute 0x";
                                                    sb.append(str);
                                                    sb.append(Integer.toHexString(index));
                                                    sb.append("   ");
                                                    sb.append(f2036a.get(index));
                                                    Log.w("ConstraintSet", sb.toString());
                                                    continue;
                                                    continue;
                                                    continue;
                                            }
                                    }
                            }
                    }
                } else {
                    this.f2081j0 = obtainStyledAttributes.getBoolean(index, this.f2081j0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.constraintlayout.widget.c$c */
    /* loaded from: classes.dex */
    public static class C0411c {

        /* renamed from: a */
        private static SparseIntArray f2099a;

        /* renamed from: b */
        public boolean f2100b = false;

        /* renamed from: c */
        public int f2101c = -1;

        /* renamed from: d */
        public String f2102d = null;

        /* renamed from: e */
        public int f2103e = -1;

        /* renamed from: f */
        public int f2104f = 0;

        /* renamed from: g */
        public float f2105g = Float.NaN;

        /* renamed from: h */
        public float f2106h = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2099a = sparseIntArray;
            sparseIntArray.append(C0416f.f2143B6, 1);
            f2099a.append(C0416f.f2161D6, 2);
            f2099a.append(C0416f.f2170E6, 3);
            f2099a.append(C0416f.f2134A6, 4);
            f2099a.append(C0416f.f2606z6, 5);
            f2099a.append(C0416f.f2152C6, 6);
        }

        /* renamed from: a */
        public void m24841a(C0411c c0411c) {
            this.f2100b = c0411c.f2100b;
            this.f2101c = c0411c.f2101c;
            this.f2102d = c0411c.f2102d;
            this.f2103e = c0411c.f2103e;
            this.f2104f = c0411c.f2104f;
            this.f2106h = c0411c.f2106h;
            this.f2105g = c0411c.f2105g;
        }

        /* renamed from: b */
        void m24840b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416f.f2597y6);
            this.f2100b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                switch (f2099a.get(index)) {
                    case 1:
                        this.f2106h = obtainStyledAttributes.getFloat(index, this.f2106h);
                        break;
                    case 2:
                        this.f2103e = obtainStyledAttributes.getInt(index, this.f2103e);
                        break;
                    case 3:
                        this.f2102d = obtainStyledAttributes.peekValue(index).type == 3 ? obtainStyledAttributes.getString(index) : C0945c.f4968b[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    case 4:
                        this.f2104f = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f2101c = C0408c.m24853y(obtainStyledAttributes, index, this.f2101c);
                        break;
                    case 6:
                        this.f2105g = obtainStyledAttributes.getFloat(index, this.f2105g);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.constraintlayout.widget.c$d */
    /* loaded from: classes.dex */
    public static class C0412d {

        /* renamed from: a */
        public boolean f2107a = false;

        /* renamed from: b */
        public int f2108b = 0;

        /* renamed from: c */
        public int f2109c = 0;

        /* renamed from: d */
        public float f2110d = 1.0f;

        /* renamed from: e */
        public float f2111e = Float.NaN;

        /* renamed from: a */
        public void m24839a(C0412d c0412d) {
            this.f2107a = c0412d.f2107a;
            this.f2108b = c0412d.f2108b;
            this.f2110d = c0412d.f2110d;
            this.f2111e = c0412d.f2111e;
            this.f2109c = c0412d.f2109c;
        }

        /* renamed from: b */
        void m24838b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416f.f2508o7);
            this.f2107a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416f.f2526q7) {
                    this.f2110d = obtainStyledAttributes.getFloat(index, this.f2110d);
                } else if (index == C0416f.f2517p7) {
                    this.f2108b = obtainStyledAttributes.getInt(index, this.f2108b);
                    this.f2108b = C0408c.f2024a[this.f2108b];
                } else if (index == C0416f.f2544s7) {
                    this.f2109c = obtainStyledAttributes.getInt(index, this.f2109c);
                } else if (index == C0416f.f2535r7) {
                    this.f2111e = obtainStyledAttributes.getFloat(index, this.f2111e);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.constraintlayout.widget.c$e */
    /* loaded from: classes.dex */
    public static class C0413e {

        /* renamed from: a */
        private static SparseIntArray f2112a;

        /* renamed from: b */
        public boolean f2113b = false;

        /* renamed from: c */
        public float f2114c = 0.0f;

        /* renamed from: d */
        public float f2115d = 0.0f;

        /* renamed from: e */
        public float f2116e = 0.0f;

        /* renamed from: f */
        public float f2117f = 1.0f;

        /* renamed from: g */
        public float f2118g = 1.0f;

        /* renamed from: h */
        public float f2119h = Float.NaN;

        /* renamed from: i */
        public float f2120i = Float.NaN;

        /* renamed from: j */
        public float f2121j = 0.0f;

        /* renamed from: k */
        public float f2122k = 0.0f;

        /* renamed from: l */
        public float f2123l = 0.0f;

        /* renamed from: m */
        public boolean f2124m = false;

        /* renamed from: n */
        public float f2125n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2112a = sparseIntArray;
            sparseIntArray.append(C0416f.f2252N7, 1);
            f2112a.append(C0416f.f2261O7, 2);
            f2112a.append(C0416f.f2270P7, 3);
            f2112a.append(C0416f.f2234L7, 4);
            f2112a.append(C0416f.f2243M7, 5);
            f2112a.append(C0416f.f2198H7, 6);
            f2112a.append(C0416f.f2207I7, 7);
            f2112a.append(C0416f.f2216J7, 8);
            f2112a.append(C0416f.f2225K7, 9);
            f2112a.append(C0416f.f2279Q7, 10);
            f2112a.append(C0416f.f2288R7, 11);
        }

        /* renamed from: a */
        public void m24837a(C0413e c0413e) {
            this.f2113b = c0413e.f2113b;
            this.f2114c = c0413e.f2114c;
            this.f2115d = c0413e.f2115d;
            this.f2116e = c0413e.f2116e;
            this.f2117f = c0413e.f2117f;
            this.f2118g = c0413e.f2118g;
            this.f2119h = c0413e.f2119h;
            this.f2120i = c0413e.f2120i;
            this.f2121j = c0413e.f2121j;
            this.f2122k = c0413e.f2122k;
            this.f2123l = c0413e.f2123l;
            this.f2124m = c0413e.f2124m;
            this.f2125n = c0413e.f2125n;
        }

        /* renamed from: b */
        void m24836b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416f.f2189G7);
            this.f2113b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                switch (f2112a.get(index)) {
                    case 1:
                        this.f2114c = obtainStyledAttributes.getFloat(index, this.f2114c);
                        break;
                    case 2:
                        this.f2115d = obtainStyledAttributes.getFloat(index, this.f2115d);
                        break;
                    case 3:
                        this.f2116e = obtainStyledAttributes.getFloat(index, this.f2116e);
                        break;
                    case 4:
                        this.f2117f = obtainStyledAttributes.getFloat(index, this.f2117f);
                        break;
                    case 5:
                        this.f2118g = obtainStyledAttributes.getFloat(index, this.f2118g);
                        break;
                    case 6:
                        this.f2119h = obtainStyledAttributes.getDimension(index, this.f2119h);
                        break;
                    case 7:
                        this.f2120i = obtainStyledAttributes.getDimension(index, this.f2120i);
                        break;
                    case 8:
                        this.f2121j = obtainStyledAttributes.getDimension(index, this.f2121j);
                        break;
                    case 9:
                        this.f2122k = obtainStyledAttributes.getDimension(index, this.f2122k);
                        break;
                    case 10:
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.f2123l = obtainStyledAttributes.getDimension(index, this.f2123l);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.f2124m = true;
                            this.f2125n = obtainStyledAttributes.getDimension(index, this.f2125n);
                            break;
                        } else {
                            break;
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2025b = sparseIntArray;
        sparseIntArray.append(C0416f.f2555u0, 25);
        f2025b.append(C0416f.f2564v0, 26);
        f2025b.append(C0416f.f2582x0, 29);
        f2025b.append(C0416f.f2591y0, 30);
        f2025b.append(C0416f.f2164E0, 36);
        f2025b.append(C0416f.f2155D0, 35);
        f2025b.append(C0416f.f2382c0, 4);
        f2025b.append(C0416f.f2372b0, 3);
        f2025b.append(C0416f.f2352Z, 1);
        f2025b.append(C0416f.f2236M0, 6);
        f2025b.append(C0416f.f2245N0, 7);
        f2025b.append(C0416f.f2452j0, 17);
        f2025b.append(C0416f.f2462k0, 18);
        f2025b.append(C0416f.f2472l0, 19);
        f2025b.append(C0416f.f2536s, 27);
        f2025b.append(C0416f.f2600z0, 32);
        f2025b.append(C0416f.f2128A0, 33);
        f2025b.append(C0416f.f2442i0, 10);
        f2025b.append(C0416f.f2432h0, 9);
        f2025b.append(C0416f.f2272Q0, 13);
        f2025b.append(C0416f.f2299T0, 16);
        f2025b.append(C0416f.f2281R0, 14);
        f2025b.append(C0416f.f2254O0, 11);
        f2025b.append(C0416f.f2290S0, 15);
        f2025b.append(C0416f.f2263P0, 12);
        f2025b.append(C0416f.f2191H0, 40);
        f2025b.append(C0416f.f2537s0, 39);
        f2025b.append(C0416f.f2528r0, 41);
        f2025b.append(C0416f.f2182G0, 42);
        f2025b.append(C0416f.f2519q0, 20);
        f2025b.append(C0416f.f2173F0, 37);
        f2025b.append(C0416f.f2422g0, 5);
        f2025b.append(C0416f.f2546t0, 82);
        f2025b.append(C0416f.f2146C0, 82);
        f2025b.append(C0416f.f2573w0, 82);
        f2025b.append(C0416f.f2362a0, 82);
        f2025b.append(C0416f.f2343Y, 82);
        f2025b.append(C0416f.f2581x, 24);
        f2025b.append(C0416f.f2599z, 28);
        f2025b.append(C0416f.f2226L, 31);
        f2025b.append(C0416f.f2235M, 8);
        f2025b.append(C0416f.f2590y, 34);
        f2025b.append(C0416f.f2127A, 2);
        f2025b.append(C0416f.f2563v, 23);
        f2025b.append(C0416f.f2572w, 21);
        f2025b.append(C0416f.f2554u, 22);
        f2025b.append(C0416f.f2136B, 43);
        f2025b.append(C0416f.f2253O, 44);
        f2025b.append(C0416f.f2208J, 45);
        f2025b.append(C0416f.f2217K, 46);
        f2025b.append(C0416f.f2199I, 60);
        f2025b.append(C0416f.f2181G, 47);
        f2025b.append(C0416f.f2190H, 48);
        f2025b.append(C0416f.f2145C, 49);
        f2025b.append(C0416f.f2154D, 50);
        f2025b.append(C0416f.f2163E, 51);
        f2025b.append(C0416f.f2172F, 52);
        f2025b.append(C0416f.f2244N, 53);
        f2025b.append(C0416f.f2200I0, 54);
        f2025b.append(C0416f.f2482m0, 55);
        f2025b.append(C0416f.f2209J0, 56);
        f2025b.append(C0416f.f2492n0, 57);
        f2025b.append(C0416f.f2218K0, 58);
        f2025b.append(C0416f.f2501o0, 59);
        f2025b.append(C0416f.f2392d0, 61);
        f2025b.append(C0416f.f2412f0, 62);
        f2025b.append(C0416f.f2402e0, 63);
        f2025b.append(C0416f.f2262P, 64);
        f2025b.append(C0416f.f2335X0, 65);
        f2025b.append(C0416f.f2316V, 66);
        f2025b.append(C0416f.f2344Y0, 67);
        f2025b.append(C0416f.f2317V0, 79);
        f2025b.append(C0416f.f2545t, 38);
        f2025b.append(C0416f.f2308U0, 68);
        f2025b.append(C0416f.f2227L0, 69);
        f2025b.append(C0416f.f2510p0, 70);
        f2025b.append(C0416f.f2298T, 71);
        f2025b.append(C0416f.f2280R, 72);
        f2025b.append(C0416f.f2289S, 73);
        f2025b.append(C0416f.f2307U, 74);
        f2025b.append(C0416f.f2271Q, 75);
        f2025b.append(C0416f.f2326W0, 76);
        f2025b.append(C0416f.f2137B0, 77);
        f2025b.append(C0416f.f2353Z0, 78);
        f2025b.append(C0416f.f2334X, 80);
        f2025b.append(C0416f.f2325W, 81);
    }

    /* renamed from: m */
    private int[] m24865m(View view, String str) {
        int i;
        Object m24926h;
        String[] split = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < split.length) {
            String trim = split[i2].trim();
            try {
                i = C0415e.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (m24926h = ((ConstraintLayout) view.getParent()).m24926h(0, trim)) != null && (m24926h instanceof Integer)) {
                i = ((Integer) m24926h).intValue();
            }
            iArr[i3] = i;
            i2++;
            i3++;
        }
        return i3 != split.length ? Arrays.copyOf(iArr, i3) : iArr;
    }

    /* renamed from: n */
    private C0409a m24864n(Context context, AttributeSet attributeSet) {
        C0409a c0409a = new C0409a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416f.f2527r);
        m24852z(context, c0409a, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return c0409a;
    }

    /* renamed from: o */
    private C0409a m24863o(int i) {
        if (!this.f2029f.containsKey(Integer.valueOf(i))) {
            this.f2029f.put(Integer.valueOf(i), new C0409a());
        }
        return this.f2029f.get(Integer.valueOf(i));
    }

    /* renamed from: y */
    public static int m24853y(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* renamed from: z */
    private void m24852z(Context context, C0409a c0409a, TypedArray typedArray) {
        C0411c c0411c;
        String str;
        StringBuilder sb;
        String str2;
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            if (index != C0416f.f2545t && C0416f.f2226L != index && C0416f.f2235M != index) {
                c0409a.f2032c.f2100b = true;
                c0409a.f2033d.f2066c = true;
                c0409a.f2031b.f2107a = true;
                c0409a.f2034e.f2113b = true;
            }
            switch (f2025b.get(index)) {
                case 1:
                    C0410b c0410b = c0409a.f2033d;
                    c0410b.f2089q = m24853y(typedArray, index, c0410b.f2089q);
                    continue;
                case 2:
                    C0410b c0410b2 = c0409a.f2033d;
                    c0410b2.f2044H = typedArray.getDimensionPixelSize(index, c0410b2.f2044H);
                    continue;
                case 3:
                    C0410b c0410b3 = c0409a.f2033d;
                    c0410b3.f2088p = m24853y(typedArray, index, c0410b3.f2088p);
                    continue;
                case 4:
                    C0410b c0410b4 = c0409a.f2033d;
                    c0410b4.f2087o = m24853y(typedArray, index, c0410b4.f2087o);
                    continue;
                case 5:
                    c0409a.f2033d.f2096x = typedArray.getString(index);
                    continue;
                case 6:
                    C0410b c0410b5 = c0409a.f2033d;
                    c0410b5.f2038B = typedArray.getDimensionPixelOffset(index, c0410b5.f2038B);
                    continue;
                case 7:
                    C0410b c0410b6 = c0409a.f2033d;
                    c0410b6.f2039C = typedArray.getDimensionPixelOffset(index, c0410b6.f2039C);
                    continue;
                case 8:
                    if (Build.VERSION.SDK_INT >= 17) {
                        C0410b c0410b7 = c0409a.f2033d;
                        c0410b7.f2045I = typedArray.getDimensionPixelSize(index, c0410b7.f2045I);
                    } else {
                        continue;
                    }
                case 9:
                    C0410b c0410b8 = c0409a.f2033d;
                    c0410b8.f2093u = m24853y(typedArray, index, c0410b8.f2093u);
                    continue;
                case 10:
                    C0410b c0410b9 = c0409a.f2033d;
                    c0410b9.f2092t = m24853y(typedArray, index, c0410b9.f2092t);
                    continue;
                case 11:
                    C0410b c0410b10 = c0409a.f2033d;
                    c0410b10.f2050N = typedArray.getDimensionPixelSize(index, c0410b10.f2050N);
                    continue;
                case 12:
                    C0410b c0410b11 = c0409a.f2033d;
                    c0410b11.f2051O = typedArray.getDimensionPixelSize(index, c0410b11.f2051O);
                    continue;
                case 13:
                    C0410b c0410b12 = c0409a.f2033d;
                    c0410b12.f2047K = typedArray.getDimensionPixelSize(index, c0410b12.f2047K);
                    continue;
                case 14:
                    C0410b c0410b13 = c0409a.f2033d;
                    c0410b13.f2049M = typedArray.getDimensionPixelSize(index, c0410b13.f2049M);
                    continue;
                case 15:
                    C0410b c0410b14 = c0409a.f2033d;
                    c0410b14.f2052P = typedArray.getDimensionPixelSize(index, c0410b14.f2052P);
                    continue;
                case 16:
                    C0410b c0410b15 = c0409a.f2033d;
                    c0410b15.f2048L = typedArray.getDimensionPixelSize(index, c0410b15.f2048L);
                    continue;
                case 17:
                    C0410b c0410b16 = c0409a.f2033d;
                    c0410b16.f2072f = typedArray.getDimensionPixelOffset(index, c0410b16.f2072f);
                    continue;
                case 18:
                    C0410b c0410b17 = c0409a.f2033d;
                    c0410b17.f2074g = typedArray.getDimensionPixelOffset(index, c0410b17.f2074g);
                    continue;
                case 19:
                    C0410b c0410b18 = c0409a.f2033d;
                    c0410b18.f2076h = typedArray.getFloat(index, c0410b18.f2076h);
                    continue;
                case 20:
                    C0410b c0410b19 = c0409a.f2033d;
                    c0410b19.f2094v = typedArray.getFloat(index, c0410b19.f2094v);
                    continue;
                case 21:
                    C0410b c0410b20 = c0409a.f2033d;
                    c0410b20.f2070e = typedArray.getLayoutDimension(index, c0410b20.f2070e);
                    continue;
                case 22:
                    C0412d c0412d = c0409a.f2031b;
                    c0412d.f2108b = typedArray.getInt(index, c0412d.f2108b);
                    C0412d c0412d2 = c0409a.f2031b;
                    c0412d2.f2108b = f2024a[c0412d2.f2108b];
                    continue;
                case 23:
                    C0410b c0410b21 = c0409a.f2033d;
                    c0410b21.f2068d = typedArray.getLayoutDimension(index, c0410b21.f2068d);
                    continue;
                case 24:
                    C0410b c0410b22 = c0409a.f2033d;
                    c0410b22.f2041E = typedArray.getDimensionPixelSize(index, c0410b22.f2041E);
                    continue;
                case 25:
                    C0410b c0410b23 = c0409a.f2033d;
                    c0410b23.f2078i = m24853y(typedArray, index, c0410b23.f2078i);
                    continue;
                case 26:
                    C0410b c0410b24 = c0409a.f2033d;
                    c0410b24.f2080j = m24853y(typedArray, index, c0410b24.f2080j);
                    continue;
                case 27:
                    C0410b c0410b25 = c0409a.f2033d;
                    c0410b25.f2040D = typedArray.getInt(index, c0410b25.f2040D);
                    continue;
                case 28:
                    C0410b c0410b26 = c0409a.f2033d;
                    c0410b26.f2042F = typedArray.getDimensionPixelSize(index, c0410b26.f2042F);
                    continue;
                case 29:
                    C0410b c0410b27 = c0409a.f2033d;
                    c0410b27.f2082k = m24853y(typedArray, index, c0410b27.f2082k);
                    continue;
                case 30:
                    C0410b c0410b28 = c0409a.f2033d;
                    c0410b28.f2084l = m24853y(typedArray, index, c0410b28.f2084l);
                    continue;
                case 31:
                    if (Build.VERSION.SDK_INT >= 17) {
                        C0410b c0410b29 = c0409a.f2033d;
                        c0410b29.f2046J = typedArray.getDimensionPixelSize(index, c0410b29.f2046J);
                    } else {
                        continue;
                    }
                case 32:
                    C0410b c0410b30 = c0409a.f2033d;
                    c0410b30.f2090r = m24853y(typedArray, index, c0410b30.f2090r);
                    continue;
                case 33:
                    C0410b c0410b31 = c0409a.f2033d;
                    c0410b31.f2091s = m24853y(typedArray, index, c0410b31.f2091s);
                    continue;
                case 34:
                    C0410b c0410b32 = c0409a.f2033d;
                    c0410b32.f2043G = typedArray.getDimensionPixelSize(index, c0410b32.f2043G);
                    continue;
                case 35:
                    C0410b c0410b33 = c0409a.f2033d;
                    c0410b33.f2086n = m24853y(typedArray, index, c0410b33.f2086n);
                    continue;
                case 36:
                    C0410b c0410b34 = c0409a.f2033d;
                    c0410b34.f2085m = m24853y(typedArray, index, c0410b34.f2085m);
                    continue;
                case 37:
                    C0410b c0410b35 = c0409a.f2033d;
                    c0410b35.f2095w = typedArray.getFloat(index, c0410b35.f2095w);
                    continue;
                case 38:
                    c0409a.f2030a = typedArray.getResourceId(index, c0409a.f2030a);
                    continue;
                case 39:
                    C0410b c0410b36 = c0409a.f2033d;
                    c0410b36.f2054R = typedArray.getFloat(index, c0410b36.f2054R);
                    continue;
                case 40:
                    C0410b c0410b37 = c0409a.f2033d;
                    c0410b37.f2053Q = typedArray.getFloat(index, c0410b37.f2053Q);
                    continue;
                case 41:
                    C0410b c0410b38 = c0409a.f2033d;
                    c0410b38.f2055S = typedArray.getInt(index, c0410b38.f2055S);
                    continue;
                case 42:
                    C0410b c0410b39 = c0409a.f2033d;
                    c0410b39.f2056T = typedArray.getInt(index, c0410b39.f2056T);
                    continue;
                case 43:
                    C0412d c0412d3 = c0409a.f2031b;
                    c0412d3.f2110d = typedArray.getFloat(index, c0412d3.f2110d);
                    continue;
                case 44:
                    if (Build.VERSION.SDK_INT >= 21) {
                        C0413e c0413e = c0409a.f2034e;
                        c0413e.f2124m = true;
                        c0413e.f2125n = typedArray.getDimension(index, c0413e.f2125n);
                    } else {
                        continue;
                    }
                case 45:
                    C0413e c0413e2 = c0409a.f2034e;
                    c0413e2.f2115d = typedArray.getFloat(index, c0413e2.f2115d);
                    continue;
                case 46:
                    C0413e c0413e3 = c0409a.f2034e;
                    c0413e3.f2116e = typedArray.getFloat(index, c0413e3.f2116e);
                    continue;
                case 47:
                    C0413e c0413e4 = c0409a.f2034e;
                    c0413e4.f2117f = typedArray.getFloat(index, c0413e4.f2117f);
                    continue;
                case 48:
                    C0413e c0413e5 = c0409a.f2034e;
                    c0413e5.f2118g = typedArray.getFloat(index, c0413e5.f2118g);
                    continue;
                case 49:
                    C0413e c0413e6 = c0409a.f2034e;
                    c0413e6.f2119h = typedArray.getDimension(index, c0413e6.f2119h);
                    continue;
                case 50:
                    C0413e c0413e7 = c0409a.f2034e;
                    c0413e7.f2120i = typedArray.getDimension(index, c0413e7.f2120i);
                    continue;
                case 51:
                    C0413e c0413e8 = c0409a.f2034e;
                    c0413e8.f2121j = typedArray.getDimension(index, c0413e8.f2121j);
                    continue;
                case 52:
                    C0413e c0413e9 = c0409a.f2034e;
                    c0413e9.f2122k = typedArray.getDimension(index, c0413e9.f2122k);
                    continue;
                case 53:
                    if (Build.VERSION.SDK_INT >= 21) {
                        C0413e c0413e10 = c0409a.f2034e;
                        c0413e10.f2123l = typedArray.getDimension(index, c0413e10.f2123l);
                    } else {
                        continue;
                    }
                case 54:
                    C0410b c0410b40 = c0409a.f2033d;
                    c0410b40.f2057U = typedArray.getInt(index, c0410b40.f2057U);
                    continue;
                case 55:
                    C0410b c0410b41 = c0409a.f2033d;
                    c0410b41.f2058V = typedArray.getInt(index, c0410b41.f2058V);
                    continue;
                case 56:
                    C0410b c0410b42 = c0409a.f2033d;
                    c0410b42.f2059W = typedArray.getDimensionPixelSize(index, c0410b42.f2059W);
                    continue;
                case 57:
                    C0410b c0410b43 = c0409a.f2033d;
                    c0410b43.f2060X = typedArray.getDimensionPixelSize(index, c0410b43.f2060X);
                    continue;
                case 58:
                    C0410b c0410b44 = c0409a.f2033d;
                    c0410b44.f2061Y = typedArray.getDimensionPixelSize(index, c0410b44.f2061Y);
                    continue;
                case 59:
                    C0410b c0410b45 = c0409a.f2033d;
                    c0410b45.f2062Z = typedArray.getDimensionPixelSize(index, c0410b45.f2062Z);
                    continue;
                case 60:
                    C0413e c0413e11 = c0409a.f2034e;
                    c0413e11.f2114c = typedArray.getFloat(index, c0413e11.f2114c);
                    continue;
                case 61:
                    C0410b c0410b46 = c0409a.f2033d;
                    c0410b46.f2097y = m24853y(typedArray, index, c0410b46.f2097y);
                    continue;
                case 62:
                    C0410b c0410b47 = c0409a.f2033d;
                    c0410b47.f2098z = typedArray.getDimensionPixelSize(index, c0410b47.f2098z);
                    continue;
                case 63:
                    C0410b c0410b48 = c0409a.f2033d;
                    c0410b48.f2037A = typedArray.getFloat(index, c0410b48.f2037A);
                    continue;
                case 64:
                    C0411c c0411c2 = c0409a.f2032c;
                    c0411c2.f2101c = m24853y(typedArray, index, c0411c2.f2101c);
                    continue;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0411c = c0409a.f2032c;
                        str = typedArray.getString(index);
                    } else {
                        c0411c = c0409a.f2032c;
                        str = C0945c.f4968b[typedArray.getInteger(index, 0)];
                    }
                    c0411c.f2102d = str;
                    continue;
                case 66:
                    c0409a.f2032c.f2104f = typedArray.getInt(index, 0);
                    continue;
                case 67:
                    C0411c c0411c3 = c0409a.f2032c;
                    c0411c3.f2106h = typedArray.getFloat(index, c0411c3.f2106h);
                    continue;
                case 68:
                    C0412d c0412d4 = c0409a.f2031b;
                    c0412d4.f2111e = typedArray.getFloat(index, c0412d4.f2111e);
                    continue;
                case 69:
                    c0409a.f2033d.f2063a0 = typedArray.getFloat(index, 1.0f);
                    continue;
                case 70:
                    c0409a.f2033d.f2065b0 = typedArray.getFloat(index, 1.0f);
                    continue;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    continue;
                case 72:
                    C0410b c0410b49 = c0409a.f2033d;
                    c0410b49.f2067c0 = typedArray.getInt(index, c0410b49.f2067c0);
                    continue;
                case 73:
                    C0410b c0410b50 = c0409a.f2033d;
                    c0410b50.f2069d0 = typedArray.getDimensionPixelSize(index, c0410b50.f2069d0);
                    continue;
                case 74:
                    c0409a.f2033d.f2075g0 = typedArray.getString(index);
                    continue;
                case 75:
                    C0410b c0410b51 = c0409a.f2033d;
                    c0410b51.f2083k0 = typedArray.getBoolean(index, c0410b51.f2083k0);
                    continue;
                case 76:
                    C0411c c0411c4 = c0409a.f2032c;
                    c0411c4.f2103e = typedArray.getInt(index, c0411c4.f2103e);
                    continue;
                case 77:
                    c0409a.f2033d.f2077h0 = typedArray.getString(index);
                    continue;
                case 78:
                    C0412d c0412d5 = c0409a.f2031b;
                    c0412d5.f2109c = typedArray.getInt(index, c0412d5.f2109c);
                    continue;
                case 79:
                    C0411c c0411c5 = c0409a.f2032c;
                    c0411c5.f2105g = typedArray.getFloat(index, c0411c5.f2105g);
                    continue;
                case 80:
                    C0410b c0410b52 = c0409a.f2033d;
                    c0410b52.f2079i0 = typedArray.getBoolean(index, c0410b52.f2079i0);
                    continue;
                case 81:
                    C0410b c0410b53 = c0409a.f2033d;
                    c0410b53.f2081j0 = typedArray.getBoolean(index, c0410b53.f2081j0);
                    continue;
                case 82:
                    sb = new StringBuilder();
                    str2 = "unused attribute 0x";
                    break;
                default:
                    sb = new StringBuilder();
                    str2 = "Unknown attribute 0x";
                    break;
            }
            sb.append(str2);
            sb.append(Integer.toHexString(index));
            sb.append("   ");
            sb.append(f2025b.get(index));
            Log.w("ConstraintSet", sb.toString());
        }
    }

    /* renamed from: A */
    public void m24881A(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.C0398b c0398b = (ConstraintLayout.C0398b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f2028e && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f2029f.containsKey(Integer.valueOf(id))) {
                this.f2029f.put(Integer.valueOf(id), new C0409a());
            }
            C0409a c0409a = this.f2029f.get(Integer.valueOf(id));
            if (!c0409a.f2033d.f2066c) {
                c0409a.m24846f(id, c0398b);
                if (childAt instanceof ConstraintHelper) {
                    c0409a.f2033d.f2073f0 = ((ConstraintHelper) childAt).getReferencedIds();
                    if (childAt instanceof Barrier) {
                        Barrier barrier = (Barrier) childAt;
                        c0409a.f2033d.f2083k0 = barrier.m24949w();
                        c0409a.f2033d.f2067c0 = barrier.getType();
                        c0409a.f2033d.f2069d0 = barrier.getMargin();
                    }
                }
                c0409a.f2033d.f2066c = true;
            }
            C0412d c0412d = c0409a.f2031b;
            if (!c0412d.f2107a) {
                c0412d.f2108b = childAt.getVisibility();
                c0409a.f2031b.f2110d = childAt.getAlpha();
                c0409a.f2031b.f2107a = true;
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 17) {
                C0413e c0413e = c0409a.f2034e;
                if (!c0413e.f2113b) {
                    c0413e.f2113b = true;
                    c0413e.f2114c = childAt.getRotation();
                    c0409a.f2034e.f2115d = childAt.getRotationX();
                    c0409a.f2034e.f2116e = childAt.getRotationY();
                    c0409a.f2034e.f2117f = childAt.getScaleX();
                    c0409a.f2034e.f2118g = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        C0413e c0413e2 = c0409a.f2034e;
                        c0413e2.f2119h = pivotX;
                        c0413e2.f2120i = pivotY;
                    }
                    c0409a.f2034e.f2121j = childAt.getTranslationX();
                    c0409a.f2034e.f2122k = childAt.getTranslationY();
                    if (i2 >= 21) {
                        c0409a.f2034e.f2123l = childAt.getTranslationZ();
                        C0413e c0413e3 = c0409a.f2034e;
                        if (c0413e3.f2124m) {
                            c0413e3.f2125n = childAt.getElevation();
                        }
                    }
                }
            }
        }
    }

    /* renamed from: B */
    public void m24880B(C0408c c0408c) {
        for (Integer num : c0408c.f2029f.keySet()) {
            int intValue = num.intValue();
            C0409a c0409a = c0408c.f2029f.get(num);
            if (!this.f2029f.containsKey(Integer.valueOf(intValue))) {
                this.f2029f.put(Integer.valueOf(intValue), new C0409a());
            }
            C0409a c0409a2 = this.f2029f.get(Integer.valueOf(intValue));
            C0410b c0410b = c0409a2.f2033d;
            if (!c0410b.f2066c) {
                c0410b.m24843a(c0409a.f2033d);
            }
            C0412d c0412d = c0409a2.f2031b;
            if (!c0412d.f2107a) {
                c0412d.m24839a(c0409a.f2031b);
            }
            C0413e c0413e = c0409a2.f2034e;
            if (!c0413e.f2113b) {
                c0413e.m24837a(c0409a.f2034e);
            }
            C0411c c0411c = c0409a2.f2032c;
            if (!c0411c.f2100b) {
                c0411c.m24841a(c0409a.f2032c);
            }
            for (String str : c0409a.f2035f.keySet()) {
                if (!c0409a2.f2035f.containsKey(str)) {
                    c0409a2.f2035f.put(str, c0409a.f2035f.get(str));
                }
            }
        }
    }

    /* renamed from: C */
    public void m24879C(boolean z) {
        this.f2028e = z;
    }

    /* renamed from: D */
    public void m24878D(boolean z) {
        this.f2026c = z;
    }

    /* renamed from: c */
    public void m24875c(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.f2029f.containsKey(Integer.valueOf(id))) {
                Log.v("ConstraintSet", "id unknown " + C0316a.m25281c(childAt));
            } else if (this.f2028e && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else {
                if (this.f2029f.containsKey(Integer.valueOf(id))) {
                    C0402a.m24891h(childAt, this.f2029f.get(Integer.valueOf(id)).f2035f);
                }
            }
        }
    }

    /* renamed from: d */
    public void m24874d(ConstraintLayout constraintLayout) {
        m24872f(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* renamed from: e */
    public void m24873e(ConstraintHelper constraintHelper, C0974e c0974e, ConstraintLayout.C0398b c0398b, SparseArray<C0974e> sparseArray) {
        int id = constraintHelper.getId();
        if (this.f2029f.containsKey(Integer.valueOf(id))) {
            C0409a c0409a = this.f2029f.get(Integer.valueOf(id));
            if (!(c0974e instanceof C0983j)) {
                return;
            }
            constraintHelper.mo24938o(c0409a, (C0983j) c0974e, c0398b, sparseArray);
        }
    }

    /* renamed from: f */
    public void m24872f(ConstraintLayout constraintLayout, boolean z) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f2029f.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.f2029f.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + C0316a.m25281c(childAt));
            } else if (this.f2028e && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else {
                if (id != -1) {
                    if (this.f2029f.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        C0409a c0409a = this.f2029f.get(Integer.valueOf(id));
                        if (childAt instanceof Barrier) {
                            c0409a.f2033d.f2071e0 = 1;
                        }
                        int i2 = c0409a.f2033d.f2071e0;
                        if (i2 != -1 && i2 == 1) {
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(c0409a.f2033d.f2067c0);
                            barrier.setMargin(c0409a.f2033d.f2069d0);
                            barrier.setAllowsGoneWidget(c0409a.f2033d.f2083k0);
                            C0410b c0410b = c0409a.f2033d;
                            int[] iArr = c0410b.f2073f0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = c0410b.f2075g0;
                                if (str != null) {
                                    c0410b.f2073f0 = m24865m(barrier, str);
                                    barrier.setReferencedIds(c0409a.f2033d.f2073f0);
                                }
                            }
                        }
                        ConstraintLayout.C0398b c0398b = (ConstraintLayout.C0398b) childAt.getLayoutParams();
                        c0398b.m24910c();
                        c0409a.m24848d(c0398b);
                        if (z) {
                            C0402a.m24891h(childAt, c0409a.f2035f);
                        }
                        childAt.setLayoutParams(c0398b);
                        C0412d c0412d = c0409a.f2031b;
                        if (c0412d.f2109c == 0) {
                            childAt.setVisibility(c0412d.f2108b);
                        }
                        int i3 = Build.VERSION.SDK_INT;
                        if (i3 >= 17) {
                            childAt.setAlpha(c0409a.f2031b.f2110d);
                            childAt.setRotation(c0409a.f2034e.f2114c);
                            childAt.setRotationX(c0409a.f2034e.f2115d);
                            childAt.setRotationY(c0409a.f2034e.f2116e);
                            childAt.setScaleX(c0409a.f2034e.f2117f);
                            childAt.setScaleY(c0409a.f2034e.f2118g);
                            if (!Float.isNaN(c0409a.f2034e.f2119h)) {
                                childAt.setPivotX(c0409a.f2034e.f2119h);
                            }
                            if (!Float.isNaN(c0409a.f2034e.f2120i)) {
                                childAt.setPivotY(c0409a.f2034e.f2120i);
                            }
                            childAt.setTranslationX(c0409a.f2034e.f2121j);
                            childAt.setTranslationY(c0409a.f2034e.f2122k);
                            if (i3 >= 21) {
                                childAt.setTranslationZ(c0409a.f2034e.f2123l);
                                C0413e c0413e = c0409a.f2034e;
                                if (c0413e.f2124m) {
                                    childAt.setElevation(c0413e.f2125n);
                                }
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            C0409a c0409a2 = this.f2029f.get(num);
            int i4 = c0409a2.f2033d.f2071e0;
            if (i4 != -1 && i4 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                C0410b c0410b2 = c0409a2.f2033d;
                int[] iArr2 = c0410b2.f2073f0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = c0410b2.f2075g0;
                    if (str2 != null) {
                        c0410b2.f2073f0 = m24865m(barrier2, str2);
                        barrier2.setReferencedIds(c0409a2.f2033d.f2073f0);
                    }
                }
                barrier2.setType(c0409a2.f2033d.f2067c0);
                barrier2.setMargin(c0409a2.f2033d.f2069d0);
                ConstraintLayout.C0398b generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                barrier2.m24932v();
                c0409a2.m24848d(generateDefaultLayoutParams);
                constraintLayout.addView(barrier2, generateDefaultLayoutParams);
            }
            if (c0409a2.f2033d.f2064b) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.C0398b generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                c0409a2.m24848d(generateDefaultLayoutParams2);
                constraintLayout.addView(guideline, generateDefaultLayoutParams2);
            }
        }
    }

    /* renamed from: g */
    public void m24871g(int i, ConstraintLayout.C0398b c0398b) {
        if (this.f2029f.containsKey(Integer.valueOf(i))) {
            this.f2029f.get(Integer.valueOf(i)).m24848d(c0398b);
        }
    }

    /* renamed from: h */
    public void m24870h(int i, int i2) {
        if (this.f2029f.containsKey(Integer.valueOf(i))) {
            C0409a c0409a = this.f2029f.get(Integer.valueOf(i));
            switch (i2) {
                case 1:
                    C0410b c0410b = c0409a.f2033d;
                    c0410b.f2080j = -1;
                    c0410b.f2078i = -1;
                    c0410b.f2041E = -1;
                    c0410b.f2047K = -1;
                    return;
                case 2:
                    C0410b c0410b2 = c0409a.f2033d;
                    c0410b2.f2084l = -1;
                    c0410b2.f2082k = -1;
                    c0410b2.f2042F = -1;
                    c0410b2.f2049M = -1;
                    return;
                case 3:
                    C0410b c0410b3 = c0409a.f2033d;
                    c0410b3.f2086n = -1;
                    c0410b3.f2085m = -1;
                    c0410b3.f2043G = -1;
                    c0410b3.f2048L = -1;
                    return;
                case 4:
                    C0410b c0410b4 = c0409a.f2033d;
                    c0410b4.f2087o = -1;
                    c0410b4.f2088p = -1;
                    c0410b4.f2044H = -1;
                    c0410b4.f2050N = -1;
                    return;
                case 5:
                    c0409a.f2033d.f2089q = -1;
                    return;
                case 6:
                    C0410b c0410b5 = c0409a.f2033d;
                    c0410b5.f2090r = -1;
                    c0410b5.f2091s = -1;
                    c0410b5.f2046J = -1;
                    c0410b5.f2052P = -1;
                    return;
                case 7:
                    C0410b c0410b6 = c0409a.f2033d;
                    c0410b6.f2092t = -1;
                    c0410b6.f2093u = -1;
                    c0410b6.f2045I = -1;
                    c0410b6.f2051O = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    /* renamed from: i */
    public void m24869i(Context context, int i) {
        m24868j((ConstraintLayout) LayoutInflater.from(context).inflate(i, (ViewGroup) null));
    }

    /* renamed from: j */
    public void m24868j(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f2029f.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.C0398b c0398b = (ConstraintLayout.C0398b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f2028e && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f2029f.containsKey(Integer.valueOf(id))) {
                this.f2029f.put(Integer.valueOf(id), new C0409a());
            }
            C0409a c0409a = this.f2029f.get(Integer.valueOf(id));
            c0409a.f2035f = C0402a.m24897b(this.f2027d, childAt);
            c0409a.m24846f(id, c0398b);
            c0409a.f2031b.f2108b = childAt.getVisibility();
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 17) {
                c0409a.f2031b.f2110d = childAt.getAlpha();
                c0409a.f2034e.f2114c = childAt.getRotation();
                c0409a.f2034e.f2115d = childAt.getRotationX();
                c0409a.f2034e.f2116e = childAt.getRotationY();
                c0409a.f2034e.f2117f = childAt.getScaleX();
                c0409a.f2034e.f2118g = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    C0413e c0413e = c0409a.f2034e;
                    c0413e.f2119h = pivotX;
                    c0413e.f2120i = pivotY;
                }
                c0409a.f2034e.f2121j = childAt.getTranslationX();
                c0409a.f2034e.f2122k = childAt.getTranslationY();
                if (i2 >= 21) {
                    c0409a.f2034e.f2123l = childAt.getTranslationZ();
                    C0413e c0413e2 = c0409a.f2034e;
                    if (c0413e2.f2124m) {
                        c0413e2.f2125n = childAt.getElevation();
                    }
                }
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                c0409a.f2033d.f2083k0 = barrier.m24949w();
                c0409a.f2033d.f2073f0 = barrier.getReferencedIds();
                c0409a.f2033d.f2067c0 = barrier.getType();
                c0409a.f2033d.f2069d0 = barrier.getMargin();
            }
        }
    }

    /* renamed from: k */
    public void m24867k(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f2029f.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraints.getChildAt(i);
            Constraints.C0401a c0401a = (Constraints.C0401a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f2028e && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f2029f.containsKey(Integer.valueOf(id))) {
                this.f2029f.put(Integer.valueOf(id), new C0409a());
            }
            C0409a c0409a = this.f2029f.get(Integer.valueOf(id));
            if (childAt instanceof ConstraintHelper) {
                c0409a.m24844h((ConstraintHelper) childAt, id, c0401a);
            }
            c0409a.m24845g(id, c0401a);
        }
    }

    /* renamed from: l */
    public void m24866l(int i, int i2, int i3, float f) {
        C0410b c0410b = m24863o(i).f2033d;
        c0410b.f2097y = i2;
        c0410b.f2098z = i3;
        c0410b.f2037A = f;
    }

    /* renamed from: p */
    public C0409a m24862p(int i) {
        if (this.f2029f.containsKey(Integer.valueOf(i))) {
            return this.f2029f.get(Integer.valueOf(i));
        }
        return null;
    }

    /* renamed from: q */
    public int m24861q(int i) {
        return m24863o(i).f2033d.f2070e;
    }

    /* renamed from: r */
    public int[] m24860r() {
        Integer[] numArr = (Integer[]) this.f2029f.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = numArr[i].intValue();
        }
        return iArr;
    }

    /* renamed from: s */
    public C0409a m24859s(int i) {
        return m24863o(i);
    }

    /* renamed from: t */
    public int m24858t(int i) {
        return m24863o(i).f2031b.f2108b;
    }

    /* renamed from: u */
    public int m24857u(int i) {
        return m24863o(i).f2031b.f2109c;
    }

    /* renamed from: v */
    public int m24856v(int i) {
        return m24863o(i).f2033d.f2068d;
    }

    /* renamed from: w */
    public void m24855w(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                    continue;
                } else if (eventType != 2) {
                    continue;
                } else {
                    String name = xml.getName();
                    C0409a m24864n = m24864n(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        m24864n.f2033d.f2064b = true;
                    }
                    this.f2029f.put(Integer.valueOf(m24864n.f2030a), m24864n);
                    continue;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0179, code lost:
        continue;
     */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m24854x(Context context, XmlPullParser xmlPullParser) {
        C0409a m24864n;
        try {
            int eventType = xmlPullParser.getEventType();
            C0409a c0409a = null;
            while (eventType != 1) {
                if (eventType != 0) {
                    char c = 3;
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        switch (name.hashCode()) {
                            case -2025855158:
                                if (name.equals("Layout")) {
                                    c = 5;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1984451626:
                                if (name.equals("Motion")) {
                                    c = 6;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1269513683:
                                if (name.equals("PropertySet")) {
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1238332596:
                                if (name.equals("Transform")) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -71750448:
                                if (name.equals("Guideline")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1331510167:
                                if (name.equals("Barrier")) {
                                    c = 2;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1791837707:
                                if (name.equals("CustomAttribute")) {
                                    c = 7;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1803088381:
                                if (name.equals("Constraint")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            case 0:
                                m24864n = m24864n(context, Xml.asAttributeSet(xmlPullParser));
                                c0409a = m24864n;
                                break;
                            case 1:
                                m24864n = m24864n(context, Xml.asAttributeSet(xmlPullParser));
                                C0410b c0410b = m24864n.f2033d;
                                c0410b.f2064b = true;
                                c0410b.f2066c = true;
                                c0409a = m24864n;
                                break;
                            case 2:
                                m24864n = m24864n(context, Xml.asAttributeSet(xmlPullParser));
                                m24864n.f2033d.f2071e0 = 1;
                                c0409a = m24864n;
                                break;
                            case 3:
                                if (c0409a == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                c0409a.f2031b.m24838b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case 4:
                                if (c0409a == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                c0409a.f2034e.m24836b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case 5:
                                if (c0409a == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                c0409a.f2033d.m24842b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case 6:
                                if (c0409a == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                c0409a.f2032c.m24840b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case 7:
                                if (c0409a == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                C0402a.m24892g(context, xmlPullParser, c0409a.f2035f);
                                break;
                        }
                    } else if (eventType != 3) {
                        continue;
                    } else {
                        String name2 = xmlPullParser.getName();
                        if ("ConstraintSet".equals(name2)) {
                            return;
                        }
                        if (name2.equalsIgnoreCase("Constraint")) {
                            this.f2029f.put(Integer.valueOf(c0409a.f2030a), c0409a);
                            c0409a = null;
                        }
                    }
                } else {
                    xmlPullParser.getName();
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }
}
