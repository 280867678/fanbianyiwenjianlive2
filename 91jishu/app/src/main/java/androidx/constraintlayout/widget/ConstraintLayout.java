package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.p380uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.HashMap;
import p006b.p021e.p024b.p025k.C0971d;
import p006b.p021e.p024b.p025k.C0974e;
import p006b.p021e.p024b.p025k.C0977f;
import p006b.p021e.p024b.p025k.C0980h;
import p006b.p021e.p024b.p025k.C0984k;
import p006b.p021e.p024b.p025k.C0985l;
import p006b.p021e.p024b.p025k.p026n.C0988b;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: a */
    SparseArray<View> f1880a = new SparseArray<>();

    /* renamed from: b */
    private ArrayList<ConstraintHelper> f1881b = new ArrayList<>(4);

    /* renamed from: c */
    protected C0977f f1882c = new C0977f();

    /* renamed from: d */
    private int f1883d = 0;

    /* renamed from: e */
    private int f1884e = 0;

    /* renamed from: f */
    private int f1885f = SubsamplingScaleImageView.TILE_SIZE_AUTO;

    /* renamed from: g */
    private int f1886g = SubsamplingScaleImageView.TILE_SIZE_AUTO;

    /* renamed from: h */
    protected boolean f1887h = true;

    /* renamed from: i */
    private int f1888i = 257;

    /* renamed from: j */
    private C0408c f1889j = null;

    /* renamed from: k */
    protected C0405b f1890k = null;

    /* renamed from: l */
    private int f1891l = -1;

    /* renamed from: m */
    private HashMap<String, Integer> f1892m = new HashMap<>();

    /* renamed from: n */
    private int f1893n = -1;

    /* renamed from: o */
    private int f1894o = -1;

    /* renamed from: p */
    int f1895p = -1;

    /* renamed from: q */
    int f1896q = -1;

    /* renamed from: r */
    int f1897r = 0;

    /* renamed from: s */
    int f1898s = 0;

    /* renamed from: t */
    private SparseArray<C0974e> f1899t = new SparseArray<>();

    /* renamed from: u */
    C0400c f1900u = new C0400c(this);

    /* renamed from: v */
    private int f1901v = 0;

    /* renamed from: w */
    private int f1902w = 0;

    /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C0397a {

        /* renamed from: a */
        static final /* synthetic */ int[] f1903a;

        static {
            int[] iArr = new int[C0974e.EnumC0976b.values().length];
            f1903a = iArr;
            try {
                iArr[C0974e.EnumC0976b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1903a[C0974e.EnumC0976b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1903a[C0974e.EnumC0976b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1903a[C0974e.EnumC0976b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$b */
    /* loaded from: classes.dex */
    public static class C0398b extends ViewGroup.MarginLayoutParams {

        /* renamed from: A */
        public float f1904A;

        /* renamed from: B */
        public String f1905B;

        /* renamed from: C */
        float f1906C;

        /* renamed from: D */
        int f1907D;

        /* renamed from: E */
        public float f1908E;

        /* renamed from: F */
        public float f1909F;

        /* renamed from: G */
        public int f1910G;

        /* renamed from: H */
        public int f1911H;

        /* renamed from: I */
        public int f1912I;

        /* renamed from: J */
        public int f1913J;

        /* renamed from: K */
        public int f1914K;

        /* renamed from: L */
        public int f1915L;

        /* renamed from: M */
        public int f1916M;

        /* renamed from: N */
        public int f1917N;

        /* renamed from: O */
        public float f1918O;

        /* renamed from: P */
        public float f1919P;

        /* renamed from: Q */
        public int f1920Q;

        /* renamed from: R */
        public int f1921R;

        /* renamed from: S */
        public int f1922S;

        /* renamed from: T */
        public boolean f1923T;

        /* renamed from: U */
        public boolean f1924U;

        /* renamed from: V */
        public String f1925V;

        /* renamed from: W */
        boolean f1926W;

        /* renamed from: X */
        boolean f1927X;

        /* renamed from: Y */
        boolean f1928Y;

        /* renamed from: Z */
        boolean f1929Z;

        /* renamed from: a */
        public int f1930a;

        /* renamed from: a0 */
        boolean f1931a0;

        /* renamed from: b */
        public int f1932b;

        /* renamed from: b0 */
        boolean f1933b0;

        /* renamed from: c */
        public float f1934c;

        /* renamed from: c0 */
        boolean f1935c0;

        /* renamed from: d */
        public int f1936d;

        /* renamed from: d0 */
        int f1937d0;

        /* renamed from: e */
        public int f1938e;

        /* renamed from: e0 */
        int f1939e0;

        /* renamed from: f */
        public int f1940f;

        /* renamed from: f0 */
        int f1941f0;

        /* renamed from: g */
        public int f1942g;

        /* renamed from: g0 */
        int f1943g0;

        /* renamed from: h */
        public int f1944h;

        /* renamed from: h0 */
        int f1945h0;

        /* renamed from: i */
        public int f1946i;

        /* renamed from: i0 */
        int f1947i0;

        /* renamed from: j */
        public int f1948j;

        /* renamed from: j0 */
        float f1949j0;

        /* renamed from: k */
        public int f1950k;

        /* renamed from: k0 */
        int f1951k0;

        /* renamed from: l */
        public int f1952l;

        /* renamed from: l0 */
        int f1953l0;

        /* renamed from: m */
        public int f1954m;

        /* renamed from: m0 */
        float f1955m0;

        /* renamed from: n */
        public int f1956n;

        /* renamed from: n0 */
        C0974e f1957n0;

        /* renamed from: o */
        public float f1958o;

        /* renamed from: o0 */
        public boolean f1959o0;

        /* renamed from: p */
        public int f1960p;

        /* renamed from: q */
        public int f1961q;

        /* renamed from: r */
        public int f1962r;

        /* renamed from: s */
        public int f1963s;

        /* renamed from: t */
        public int f1964t;

        /* renamed from: u */
        public int f1965u;

        /* renamed from: v */
        public int f1966v;

        /* renamed from: w */
        public int f1967w;

        /* renamed from: x */
        public int f1968x;

        /* renamed from: y */
        public int f1969y;

        /* renamed from: z */
        public float f1970z;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$b$a */
        /* loaded from: classes.dex */
        public static class C0399a {

            /* renamed from: a */
            public static final SparseIntArray f1971a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f1971a = sparseIntArray;
                sparseIntArray.append(C0416f.f2484m2, 8);
                sparseIntArray.append(C0416f.f2494n2, 9);
                sparseIntArray.append(C0416f.f2512p2, 10);
                sparseIntArray.append(C0416f.f2521q2, 11);
                sparseIntArray.append(C0416f.f2575w2, 12);
                sparseIntArray.append(C0416f.f2566v2, 13);
                sparseIntArray.append(C0416f.f2309U1, 14);
                sparseIntArray.append(C0416f.f2300T1, 15);
                sparseIntArray.append(C0416f.f2282R1, 16);
                sparseIntArray.append(C0416f.f2318V1, 2);
                sparseIntArray.append(C0416f.f2336X1, 3);
                sparseIntArray.append(C0416f.f2327W1, 4);
                sparseIntArray.append(C0416f.f2166E2, 49);
                sparseIntArray.append(C0416f.f2175F2, 50);
                sparseIntArray.append(C0416f.f2374b2, 5);
                sparseIntArray.append(C0416f.f2384c2, 6);
                sparseIntArray.append(C0416f.f2394d2, 7);
                sparseIntArray.append(C0416f.f2373b1, 1);
                sparseIntArray.append(C0416f.f2530r2, 17);
                sparseIntArray.append(C0416f.f2539s2, 18);
                sparseIntArray.append(C0416f.f2364a2, 19);
                sparseIntArray.append(C0416f.f2354Z1, 20);
                sparseIntArray.append(C0416f.f2202I2, 21);
                sparseIntArray.append(C0416f.f2229L2, 22);
                sparseIntArray.append(C0416f.f2211J2, 23);
                sparseIntArray.append(C0416f.f2184G2, 24);
                sparseIntArray.append(C0416f.f2220K2, 25);
                sparseIntArray.append(C0416f.f2193H2, 26);
                sparseIntArray.append(C0416f.f2444i2, 29);
                sparseIntArray.append(C0416f.f2584x2, 30);
                sparseIntArray.append(C0416f.f2345Y1, 44);
                sparseIntArray.append(C0416f.f2464k2, 45);
                sparseIntArray.append(C0416f.f2602z2, 46);
                sparseIntArray.append(C0416f.f2454j2, 47);
                sparseIntArray.append(C0416f.f2593y2, 48);
                sparseIntArray.append(C0416f.f2264P1, 27);
                sparseIntArray.append(C0416f.f2255O1, 28);
                sparseIntArray.append(C0416f.f2130A2, 31);
                sparseIntArray.append(C0416f.f2404e2, 32);
                sparseIntArray.append(C0416f.f2148C2, 33);
                sparseIntArray.append(C0416f.f2139B2, 34);
                sparseIntArray.append(C0416f.f2157D2, 35);
                sparseIntArray.append(C0416f.f2424g2, 36);
                sparseIntArray.append(C0416f.f2414f2, 37);
                sparseIntArray.append(C0416f.f2434h2, 38);
                sparseIntArray.append(C0416f.f2474l2, 39);
                sparseIntArray.append(C0416f.f2557u2, 40);
                sparseIntArray.append(C0416f.f2503o2, 41);
                sparseIntArray.append(C0416f.f2291S1, 42);
                sparseIntArray.append(C0416f.f2273Q1, 43);
                f1971a.append(C0416f.f2548t2, 51);
            }
        }

        public C0398b(int i, int i2) {
            super(i, i2);
            this.f1930a = -1;
            this.f1932b = -1;
            this.f1934c = -1.0f;
            this.f1936d = -1;
            this.f1938e = -1;
            this.f1940f = -1;
            this.f1942g = -1;
            this.f1944h = -1;
            this.f1946i = -1;
            this.f1948j = -1;
            this.f1950k = -1;
            this.f1952l = -1;
            this.f1954m = -1;
            this.f1956n = 0;
            this.f1958o = 0.0f;
            this.f1960p = -1;
            this.f1961q = -1;
            this.f1962r = -1;
            this.f1963s = -1;
            this.f1964t = -1;
            this.f1965u = -1;
            this.f1966v = -1;
            this.f1967w = -1;
            this.f1968x = -1;
            this.f1969y = -1;
            this.f1970z = 0.5f;
            this.f1904A = 0.5f;
            this.f1905B = null;
            this.f1906C = 0.0f;
            this.f1907D = 1;
            this.f1908E = -1.0f;
            this.f1909F = -1.0f;
            this.f1910G = 0;
            this.f1911H = 0;
            this.f1912I = 0;
            this.f1913J = 0;
            this.f1914K = 0;
            this.f1915L = 0;
            this.f1916M = 0;
            this.f1917N = 0;
            this.f1918O = 1.0f;
            this.f1919P = 1.0f;
            this.f1920Q = -1;
            this.f1921R = -1;
            this.f1922S = -1;
            this.f1923T = false;
            this.f1924U = false;
            this.f1925V = null;
            this.f1926W = true;
            this.f1927X = true;
            this.f1928Y = false;
            this.f1929Z = false;
            this.f1931a0 = false;
            this.f1933b0 = false;
            this.f1935c0 = false;
            this.f1937d0 = -1;
            this.f1939e0 = -1;
            this.f1941f0 = -1;
            this.f1943g0 = -1;
            this.f1945h0 = -1;
            this.f1947i0 = -1;
            this.f1949j0 = 0.5f;
            this.f1957n0 = new C0974e();
            this.f1959o0 = false;
        }

        public C0398b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            String str;
            int i;
            float parseFloat;
            this.f1930a = -1;
            this.f1932b = -1;
            this.f1934c = -1.0f;
            this.f1936d = -1;
            this.f1938e = -1;
            this.f1940f = -1;
            this.f1942g = -1;
            this.f1944h = -1;
            this.f1946i = -1;
            this.f1948j = -1;
            this.f1950k = -1;
            this.f1952l = -1;
            this.f1954m = -1;
            this.f1956n = 0;
            this.f1958o = 0.0f;
            this.f1960p = -1;
            this.f1961q = -1;
            this.f1962r = -1;
            this.f1963s = -1;
            this.f1964t = -1;
            this.f1965u = -1;
            this.f1966v = -1;
            this.f1967w = -1;
            this.f1968x = -1;
            this.f1969y = -1;
            this.f1970z = 0.5f;
            this.f1904A = 0.5f;
            this.f1905B = null;
            this.f1906C = 0.0f;
            this.f1907D = 1;
            this.f1908E = -1.0f;
            this.f1909F = -1.0f;
            this.f1910G = 0;
            this.f1911H = 0;
            this.f1912I = 0;
            this.f1913J = 0;
            this.f1914K = 0;
            this.f1915L = 0;
            this.f1916M = 0;
            this.f1917N = 0;
            this.f1918O = 1.0f;
            this.f1919P = 1.0f;
            this.f1920Q = -1;
            this.f1921R = -1;
            this.f1922S = -1;
            this.f1923T = false;
            this.f1924U = false;
            this.f1925V = null;
            this.f1926W = true;
            this.f1927X = true;
            this.f1928Y = false;
            this.f1929Z = false;
            this.f1931a0 = false;
            this.f1933b0 = false;
            this.f1935c0 = false;
            this.f1937d0 = -1;
            this.f1939e0 = -1;
            this.f1941f0 = -1;
            this.f1943g0 = -1;
            this.f1945h0 = -1;
            this.f1947i0 = -1;
            this.f1949j0 = 0.5f;
            this.f1957n0 = new C0974e();
            this.f1959o0 = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416f.f2363a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                int i3 = C0399a.f1971a.get(index);
                switch (i3) {
                    case 1:
                        this.f1922S = obtainStyledAttributes.getInt(index, this.f1922S);
                        continue;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f1954m);
                        this.f1954m = resourceId;
                        if (resourceId == -1) {
                            this.f1954m = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 3:
                        this.f1956n = obtainStyledAttributes.getDimensionPixelSize(index, this.f1956n);
                        continue;
                    case 4:
                        float f = obtainStyledAttributes.getFloat(index, this.f1958o) % 360.0f;
                        this.f1958o = f;
                        if (f < 0.0f) {
                            this.f1958o = (360.0f - f) % 360.0f;
                        } else {
                            continue;
                        }
                    case 5:
                        this.f1930a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f1930a);
                        continue;
                    case 6:
                        this.f1932b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f1932b);
                        continue;
                    case 7:
                        this.f1934c = obtainStyledAttributes.getFloat(index, this.f1934c);
                        continue;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f1936d);
                        this.f1936d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f1936d = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f1938e);
                        this.f1938e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f1938e = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 10:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f1940f);
                        this.f1940f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f1940f = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.f1942g);
                        this.f1942g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f1942g = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f1944h);
                        this.f1944h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f1944h = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f1946i);
                        this.f1946i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f1946i = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f1948j);
                        this.f1948j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f1948j = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f1950k);
                        this.f1950k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f1950k = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f1952l);
                        this.f1952l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f1952l = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f1960p);
                        this.f1960p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f1960p = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f1961q);
                        this.f1961q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f1961q = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.f1962r);
                        this.f1962r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f1962r = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.f1963s);
                        this.f1963s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f1963s = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 21:
                        this.f1964t = obtainStyledAttributes.getDimensionPixelSize(index, this.f1964t);
                        continue;
                    case 22:
                        this.f1965u = obtainStyledAttributes.getDimensionPixelSize(index, this.f1965u);
                        continue;
                    case 23:
                        this.f1966v = obtainStyledAttributes.getDimensionPixelSize(index, this.f1966v);
                        continue;
                    case 24:
                        this.f1967w = obtainStyledAttributes.getDimensionPixelSize(index, this.f1967w);
                        continue;
                    case 25:
                        this.f1968x = obtainStyledAttributes.getDimensionPixelSize(index, this.f1968x);
                        continue;
                    case 26:
                        this.f1969y = obtainStyledAttributes.getDimensionPixelSize(index, this.f1969y);
                        continue;
                    case 27:
                        this.f1923T = obtainStyledAttributes.getBoolean(index, this.f1923T);
                        continue;
                    case 28:
                        this.f1924U = obtainStyledAttributes.getBoolean(index, this.f1924U);
                        continue;
                    case 29:
                        this.f1970z = obtainStyledAttributes.getFloat(index, this.f1970z);
                        continue;
                    case 30:
                        this.f1904A = obtainStyledAttributes.getFloat(index, this.f1904A);
                        continue;
                    case 31:
                        int i4 = obtainStyledAttributes.getInt(index, 0);
                        this.f1912I = i4;
                        if (i4 == 1) {
                            str = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.";
                            break;
                        } else {
                            continue;
                        }
                    case 32:
                        int i5 = obtainStyledAttributes.getInt(index, 0);
                        this.f1913J = i5;
                        if (i5 == 1) {
                            str = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.";
                            break;
                        } else {
                            continue;
                        }
                    case 33:
                        try {
                            this.f1914K = obtainStyledAttributes.getDimensionPixelSize(index, this.f1914K);
                            continue;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.f1914K) == -2) {
                                this.f1914K = -2;
                            }
                        }
                    case 34:
                        try {
                            this.f1916M = obtainStyledAttributes.getDimensionPixelSize(index, this.f1916M);
                            continue;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.f1916M) == -2) {
                                this.f1916M = -2;
                            }
                        }
                    case 35:
                        this.f1918O = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f1918O));
                        this.f1912I = 2;
                        continue;
                    case 36:
                        try {
                            this.f1915L = obtainStyledAttributes.getDimensionPixelSize(index, this.f1915L);
                            continue;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.f1915L) == -2) {
                                this.f1915L = -2;
                            }
                        }
                    case 37:
                        try {
                            this.f1917N = obtainStyledAttributes.getDimensionPixelSize(index, this.f1917N);
                            continue;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.f1917N) == -2) {
                                this.f1917N = -2;
                            }
                        }
                    case 38:
                        this.f1919P = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f1919P));
                        this.f1913J = 2;
                        continue;
                    default:
                        switch (i3) {
                            case 44:
                                String string = obtainStyledAttributes.getString(index);
                                this.f1905B = string;
                                this.f1906C = Float.NaN;
                                this.f1907D = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int indexOf = this.f1905B.indexOf(44);
                                    if (indexOf <= 0 || indexOf >= length - 1) {
                                        i = 0;
                                    } else {
                                        String substring = this.f1905B.substring(0, indexOf);
                                        if (substring.equalsIgnoreCase("W")) {
                                            this.f1907D = 0;
                                        } else if (substring.equalsIgnoreCase("H")) {
                                            this.f1907D = 1;
                                        }
                                        i = indexOf + 1;
                                    }
                                    int indexOf2 = this.f1905B.indexOf(58);
                                    if (indexOf2 >= 0 && indexOf2 < length - 1) {
                                        String substring2 = this.f1905B.substring(i, indexOf2);
                                        String substring3 = this.f1905B.substring(indexOf2 + 1);
                                        if (substring2.length() > 0 && substring3.length() > 0) {
                                            try {
                                                float parseFloat2 = Float.parseFloat(substring2);
                                                float parseFloat3 = Float.parseFloat(substring3);
                                                parseFloat = (parseFloat2 > 0.0f && parseFloat3 > 0.0f) ? this.f1907D == 1 ? Math.abs(parseFloat3 / parseFloat2) : Math.abs(parseFloat2 / parseFloat3) : parseFloat;
                                            } catch (NumberFormatException unused5) {
                                                break;
                                            }
                                        }
                                    } else {
                                        String substring4 = this.f1905B.substring(i);
                                        if (substring4.length() <= 0) {
                                            break;
                                        } else {
                                            parseFloat = Float.parseFloat(substring4);
                                        }
                                    }
                                    this.f1906C = parseFloat;
                                    break;
                                } else {
                                    continue;
                                }
                            case 45:
                                this.f1908E = obtainStyledAttributes.getFloat(index, this.f1908E);
                                continue;
                            case 46:
                                this.f1909F = obtainStyledAttributes.getFloat(index, this.f1909F);
                                continue;
                            case 47:
                                this.f1910G = obtainStyledAttributes.getInt(index, 0);
                                continue;
                            case 48:
                                this.f1911H = obtainStyledAttributes.getInt(index, 0);
                                continue;
                            case 49:
                                this.f1920Q = obtainStyledAttributes.getDimensionPixelOffset(index, this.f1920Q);
                                continue;
                            case 50:
                                this.f1921R = obtainStyledAttributes.getDimensionPixelOffset(index, this.f1921R);
                                continue;
                            case 51:
                                this.f1925V = obtainStyledAttributes.getString(index);
                                continue;
                                continue;
                        }
                        break;
                }
                Log.e("ConstraintLayout", str);
            }
            obtainStyledAttributes.recycle();
            m24910c();
        }

        public C0398b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1930a = -1;
            this.f1932b = -1;
            this.f1934c = -1.0f;
            this.f1936d = -1;
            this.f1938e = -1;
            this.f1940f = -1;
            this.f1942g = -1;
            this.f1944h = -1;
            this.f1946i = -1;
            this.f1948j = -1;
            this.f1950k = -1;
            this.f1952l = -1;
            this.f1954m = -1;
            this.f1956n = 0;
            this.f1958o = 0.0f;
            this.f1960p = -1;
            this.f1961q = -1;
            this.f1962r = -1;
            this.f1963s = -1;
            this.f1964t = -1;
            this.f1965u = -1;
            this.f1966v = -1;
            this.f1967w = -1;
            this.f1968x = -1;
            this.f1969y = -1;
            this.f1970z = 0.5f;
            this.f1904A = 0.5f;
            this.f1905B = null;
            this.f1906C = 0.0f;
            this.f1907D = 1;
            this.f1908E = -1.0f;
            this.f1909F = -1.0f;
            this.f1910G = 0;
            this.f1911H = 0;
            this.f1912I = 0;
            this.f1913J = 0;
            this.f1914K = 0;
            this.f1915L = 0;
            this.f1916M = 0;
            this.f1917N = 0;
            this.f1918O = 1.0f;
            this.f1919P = 1.0f;
            this.f1920Q = -1;
            this.f1921R = -1;
            this.f1922S = -1;
            this.f1923T = false;
            this.f1924U = false;
            this.f1925V = null;
            this.f1926W = true;
            this.f1927X = true;
            this.f1928Y = false;
            this.f1929Z = false;
            this.f1931a0 = false;
            this.f1933b0 = false;
            this.f1935c0 = false;
            this.f1937d0 = -1;
            this.f1939e0 = -1;
            this.f1941f0 = -1;
            this.f1943g0 = -1;
            this.f1945h0 = -1;
            this.f1947i0 = -1;
            this.f1949j0 = 0.5f;
            this.f1957n0 = new C0974e();
            this.f1959o0 = false;
        }

        /* renamed from: a */
        public String m24912a() {
            return this.f1925V;
        }

        /* renamed from: b */
        public C0974e m24911b() {
            return this.f1957n0;
        }

        /* renamed from: c */
        public void m24910c() {
            this.f1929Z = false;
            this.f1926W = true;
            this.f1927X = true;
            int i = ((ViewGroup.MarginLayoutParams) this).width;
            if (i == -2 && this.f1923T) {
                this.f1926W = false;
                if (this.f1912I == 0) {
                    this.f1912I = 1;
                }
            }
            int i2 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i2 == -2 && this.f1924U) {
                this.f1927X = false;
                if (this.f1913J == 0) {
                    this.f1913J = 1;
                }
            }
            if (i == 0 || i == -1) {
                this.f1926W = false;
                if (i == 0 && this.f1912I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f1923T = true;
                }
            }
            if (i2 == 0 || i2 == -1) {
                this.f1927X = false;
                if (i2 == 0 && this.f1913J == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f1924U = true;
                }
            }
            if (this.f1934c == -1.0f && this.f1930a == -1 && this.f1932b == -1) {
                return;
            }
            this.f1929Z = true;
            this.f1926W = true;
            this.f1927X = true;
            if (!(this.f1957n0 instanceof C0980h)) {
                this.f1957n0 = new C0980h();
            }
            ((C0980h) this.f1957n0).m22139n1(this.f1922S);
        }

        /* JADX WARN: Code restructure failed: missing block: B:51:0x00d4, code lost:
            if (r1 > 0) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00d6, code lost:
            ((android.view.ViewGroup.MarginLayoutParams) r9).rightMargin = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x00e3, code lost:
            if (r1 > 0) goto L52;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0086  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00ea  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x00f5  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x0096  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x003f  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void resolveLayoutDirection(int i) {
            boolean z;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i8 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            boolean z2 = false;
            if (Build.VERSION.SDK_INT >= 17) {
                super.resolveLayoutDirection(i);
                if (1 == getLayoutDirection()) {
                    z = true;
                    this.f1941f0 = -1;
                    this.f1943g0 = -1;
                    this.f1937d0 = -1;
                    this.f1939e0 = -1;
                    this.f1945h0 = -1;
                    this.f1947i0 = -1;
                    this.f1945h0 = this.f1964t;
                    this.f1947i0 = this.f1966v;
                    float f = this.f1970z;
                    this.f1949j0 = f;
                    int i9 = this.f1930a;
                    this.f1951k0 = i9;
                    int i10 = this.f1932b;
                    this.f1953l0 = i10;
                    float f2 = this.f1934c;
                    this.f1955m0 = f2;
                    if (!z) {
                        int i11 = this.f1960p;
                        if (i11 != -1) {
                            this.f1941f0 = i11;
                        } else {
                            int i12 = this.f1961q;
                            if (i12 != -1) {
                                this.f1943g0 = i12;
                            }
                            i3 = this.f1962r;
                            if (i3 != -1) {
                                this.f1939e0 = i3;
                                z2 = true;
                            }
                            i4 = this.f1963s;
                            if (i4 != -1) {
                                this.f1937d0 = i4;
                                z2 = true;
                            }
                            i5 = this.f1968x;
                            if (i5 != -1) {
                                this.f1947i0 = i5;
                            }
                            i6 = this.f1969y;
                            if (i6 != -1) {
                                this.f1945h0 = i6;
                            }
                            if (z2) {
                                this.f1949j0 = 1.0f - f;
                            }
                            if (this.f1929Z && this.f1922S == 1) {
                                if (f2 == -1.0f) {
                                    this.f1955m0 = 1.0f - f2;
                                    this.f1951k0 = -1;
                                    this.f1953l0 = -1;
                                } else {
                                    if (i9 != -1) {
                                        this.f1953l0 = i9;
                                        this.f1951k0 = -1;
                                    } else if (i10 != -1) {
                                        this.f1951k0 = i10;
                                        this.f1953l0 = -1;
                                    }
                                    this.f1955m0 = -1.0f;
                                }
                            }
                        }
                        z2 = true;
                        i3 = this.f1962r;
                        if (i3 != -1) {
                        }
                        i4 = this.f1963s;
                        if (i4 != -1) {
                        }
                        i5 = this.f1968x;
                        if (i5 != -1) {
                        }
                        i6 = this.f1969y;
                        if (i6 != -1) {
                        }
                        if (z2) {
                        }
                        if (this.f1929Z) {
                            if (f2 == -1.0f) {
                            }
                        }
                    } else {
                        int i13 = this.f1960p;
                        if (i13 != -1) {
                            this.f1939e0 = i13;
                        }
                        int i14 = this.f1961q;
                        if (i14 != -1) {
                            this.f1937d0 = i14;
                        }
                        int i15 = this.f1962r;
                        if (i15 != -1) {
                            this.f1941f0 = i15;
                        }
                        int i16 = this.f1963s;
                        if (i16 != -1) {
                            this.f1943g0 = i16;
                        }
                        int i17 = this.f1968x;
                        if (i17 != -1) {
                            this.f1945h0 = i17;
                        }
                        int i18 = this.f1969y;
                        if (i18 != -1) {
                            this.f1947i0 = i18;
                        }
                    }
                    if (this.f1962r == -1 || this.f1963s != -1 || this.f1961q != -1 || this.f1960p != -1) {
                        return;
                    }
                    int i19 = this.f1940f;
                    if (i19 == -1) {
                        int i20 = this.f1942g;
                        if (i20 != -1) {
                            this.f1943g0 = i20;
                            if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0) {
                            }
                        }
                        i2 = this.f1936d;
                        if (i2 == -1) {
                        }
                        ((ViewGroup.MarginLayoutParams) this).leftMargin = i7;
                        return;
                    }
                    this.f1941f0 = i19;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0) {
                    }
                    i2 = this.f1936d;
                    if (i2 == -1) {
                        this.f1937d0 = i2;
                        if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i7 <= 0) {
                            return;
                        }
                    } else {
                        int i21 = this.f1938e;
                        if (i21 == -1) {
                            return;
                        }
                        this.f1939e0 = i21;
                        if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i7 <= 0) {
                            return;
                        }
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i7;
                    return;
                }
            }
            z = false;
            this.f1941f0 = -1;
            this.f1943g0 = -1;
            this.f1937d0 = -1;
            this.f1939e0 = -1;
            this.f1945h0 = -1;
            this.f1947i0 = -1;
            this.f1945h0 = this.f1964t;
            this.f1947i0 = this.f1966v;
            float f3 = this.f1970z;
            this.f1949j0 = f3;
            int i92 = this.f1930a;
            this.f1951k0 = i92;
            int i102 = this.f1932b;
            this.f1953l0 = i102;
            float f22 = this.f1934c;
            this.f1955m0 = f22;
            if (!z) {
            }
            if (this.f1962r == -1) {
            }
        }
    }

    /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$c */
    /* loaded from: classes.dex */
    public class C0400c implements C0988b.AbstractC0990b {

        /* renamed from: a */
        ConstraintLayout f1972a;

        /* renamed from: b */
        int f1973b;

        /* renamed from: c */
        int f1974c;

        /* renamed from: d */
        int f1975d;

        /* renamed from: e */
        int f1976e;

        /* renamed from: f */
        int f1977f;

        /* renamed from: g */
        int f1978g;

        public C0400c(ConstraintLayout constraintLayout) {
            ConstraintLayout.this = r1;
            this.f1972a = constraintLayout;
        }

        /* renamed from: d */
        private boolean m24908d(int i, int i2, int i3) {
            if (i == i2) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i);
            View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                return false;
            }
            return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
        }

        @Override // p006b.p021e.p024b.p025k.p026n.C0988b.AbstractC0990b
        /* renamed from: a */
        public final void mo22096a() {
            int childCount = this.f1972a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.f1972a.getChildAt(i);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).m24902b(this.f1972a);
                }
            }
            int size = this.f1972a.f1881b.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    ((ConstraintHelper) this.f1972a.f1881b.get(i2)).m24936r(this.f1972a);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:152:0x01aa  */
        /* JADX WARN: Removed duplicated region for block: B:153:0x01a5  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0125  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x018c  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x01a3  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x01a8  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x01af  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x01b9  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x01c4  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x01cf  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x01da A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:78:0x01db  */
        @Override // p006b.p021e.p024b.p025k.p026n.C0988b.AbstractC0990b
        @SuppressLint({"WrongCall"})
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void mo22095b(C0974e c0974e, C0988b.C0989a c0989a) {
            int makeMeasureSpec;
            int i;
            int makeMeasureSpec2;
            C0977f c0977f;
            int baseline;
            int max;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            if (c0974e == null) {
                return;
            }
            if (c0974e.m22297T() == 8 && !c0974e.m22277d0()) {
                c0989a.f5337h = 0;
                c0989a.f5338i = 0;
                c0989a.f5339j = 0;
            } else if (c0974e.m22313L() == null) {
            } else {
                C0974e.EnumC0976b enumC0976b = c0989a.f5333d;
                C0974e.EnumC0976b enumC0976b2 = c0989a.f5334e;
                int i9 = c0989a.f5335f;
                int i10 = c0989a.f5336g;
                int i11 = this.f1973b + this.f1974c;
                int i12 = this.f1975d;
                View view = (View) c0974e.m22254t();
                int[] iArr = C0397a.f1903a;
                int i13 = iArr[enumC0976b.ordinal()];
                if (i13 != 1) {
                    if (i13 == 2) {
                        i7 = this.f1977f;
                        i8 = -2;
                    } else if (i13 != 3) {
                        if (i13 != 4) {
                            makeMeasureSpec = 0;
                        } else {
                            makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1977f, i12, -2);
                            boolean z = c0974e.f5208q == 1;
                            int i14 = c0989a.f5342m;
                            if (i14 == C0988b.C0989a.f5331b || i14 == C0988b.C0989a.f5332c) {
                                if (c0989a.f5342m == C0988b.C0989a.f5332c || !z || (z && (view.getMeasuredHeight() == c0974e.m22244y())) || (view instanceof Placeholder) || c0974e.mo22147h0()) {
                                    i9 = c0974e.m22295U();
                                }
                            }
                        }
                        i = iArr[enumC0976b2.ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                i5 = this.f1978g;
                                i6 = -2;
                            } else if (i != 3) {
                                if (i != 4) {
                                    makeMeasureSpec2 = 0;
                                } else {
                                    makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f1978g, i11, -2);
                                    boolean z2 = c0974e.f5210r == 1;
                                    int i15 = c0989a.f5342m;
                                    if (i15 == C0988b.C0989a.f5331b || i15 == C0988b.C0989a.f5332c) {
                                        if (c0989a.f5342m == C0988b.C0989a.f5332c || !z2 || (z2 && (view.getMeasuredWidth() == c0974e.m22295U())) || (view instanceof Placeholder) || c0974e.mo22145i0()) {
                                            i10 = c0974e.m22244y();
                                        }
                                    }
                                }
                                c0977f = (C0977f) c0974e.m22313L();
                                if (c0977f != null && C0984k.m22131b(ConstraintLayout.this.f1888i, LogType.UNEXP) && view.getMeasuredWidth() == c0974e.m22295U() && view.getMeasuredWidth() < c0977f.m22295U() && view.getMeasuredHeight() == c0974e.m22244y() && view.getMeasuredHeight() < c0977f.m22244y() && view.getBaseline() == c0974e.m22260q() && !c0974e.m22272g0()) {
                                    if (!m24908d(c0974e.m22329D(), makeMeasureSpec, c0974e.m22295U()) && m24908d(c0974e.m22327E(), makeMeasureSpec2, c0974e.m22244y())) {
                                        c0989a.f5337h = c0974e.m22295U();
                                        c0989a.f5338i = c0974e.m22244y();
                                        c0989a.f5339j = c0974e.m22260q();
                                        return;
                                    }
                                }
                                C0974e.EnumC0976b enumC0976b3 = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                                boolean z3 = enumC0976b == enumC0976b3;
                                boolean z4 = enumC0976b2 == enumC0976b3;
                                C0974e.EnumC0976b enumC0976b4 = C0974e.EnumC0976b.MATCH_PARENT;
                                boolean z5 = enumC0976b2 != enumC0976b4 || enumC0976b2 == C0974e.EnumC0976b.FIXED;
                                boolean z6 = enumC0976b != enumC0976b4 || enumC0976b == C0974e.EnumC0976b.FIXED;
                                boolean z7 = !z3 && c0974e.f5176Z > 0.0f;
                                boolean z8 = !z4 && c0974e.f5176Z > 0.0f;
                                if (view == null) {
                                    return;
                                }
                                C0398b c0398b = (C0398b) view.getLayoutParams();
                                int i16 = c0989a.f5342m;
                                if (i16 == C0988b.C0989a.f5331b || i16 == C0988b.C0989a.f5332c || !z3 || c0974e.f5208q != 0 || !z4 || c0974e.f5210r != 0) {
                                    if (!(view instanceof VirtualLayout) || !(c0974e instanceof C0985l)) {
                                        view.measure(makeMeasureSpec, makeMeasureSpec2);
                                    } else {
                                        ((VirtualLayout) view).mo24899w((C0985l) c0974e, makeMeasureSpec, makeMeasureSpec2);
                                    }
                                    c0974e.m22316J0(makeMeasureSpec, makeMeasureSpec2);
                                    int measuredWidth = view.getMeasuredWidth();
                                    int measuredHeight = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                    int i17 = c0974e.f5214t;
                                    max = i17 > 0 ? Math.max(i17, measuredWidth) : measuredWidth;
                                    int i18 = c0974e.f5216u;
                                    if (i18 > 0) {
                                        max = Math.min(i18, max);
                                    }
                                    int i19 = c0974e.f5220w;
                                    if (i19 > 0) {
                                        i3 = Math.max(i19, measuredHeight);
                                        i2 = makeMeasureSpec;
                                    } else {
                                        i2 = makeMeasureSpec;
                                        i3 = measuredHeight;
                                    }
                                    int i20 = c0974e.f5222x;
                                    if (i20 > 0) {
                                        i3 = Math.min(i20, i3);
                                    }
                                    if (!C0984k.m22131b(ConstraintLayout.this.f1888i, 1)) {
                                        if (z7 && z5) {
                                            max = (int) ((i3 * c0974e.f5176Z) + 0.5f);
                                        } else if (z8 && z6) {
                                            i3 = (int) ((max / c0974e.f5176Z) + 0.5f);
                                        }
                                    }
                                    if (measuredWidth != max || measuredHeight != i3) {
                                        int makeMeasureSpec3 = measuredWidth != max ? View.MeasureSpec.makeMeasureSpec(max, 1073741824) : i2;
                                        if (measuredHeight != i3) {
                                            makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                                        }
                                        view.measure(makeMeasureSpec3, makeMeasureSpec2);
                                        c0974e.m22316J0(makeMeasureSpec3, makeMeasureSpec2);
                                        max = view.getMeasuredWidth();
                                        i3 = view.getMeasuredHeight();
                                        baseline = view.getBaseline();
                                    }
                                    i4 = -1;
                                } else {
                                    i4 = -1;
                                    i3 = 0;
                                    baseline = 0;
                                    max = 0;
                                }
                                boolean z9 = baseline != i4;
                                c0989a.f5341l = (max == c0989a.f5335f && i3 == c0989a.f5336g) ? false : true;
                                if (c0398b.f1928Y) {
                                    z9 = true;
                                }
                                if (z9 && baseline != -1 && c0974e.m22260q() != baseline) {
                                    c0989a.f5341l = true;
                                }
                                c0989a.f5337h = max;
                                c0989a.f5338i = i3;
                                c0989a.f5340k = z9;
                                c0989a.f5339j = baseline;
                                return;
                            } else {
                                i5 = this.f1978g;
                                i11 += c0974e.m22299S();
                                i6 = -1;
                            }
                            makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i5, i11, i6);
                            c0977f = (C0977f) c0974e.m22313L();
                            if (c0977f != null) {
                                if (!m24908d(c0974e.m22329D(), makeMeasureSpec, c0974e.m22295U()) && m24908d(c0974e.m22327E(), makeMeasureSpec2, c0974e.m22244y())) {
                                }
                            }
                            C0974e.EnumC0976b enumC0976b32 = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                            if (enumC0976b == enumC0976b32) {
                            }
                            if (enumC0976b2 == enumC0976b32) {
                            }
                            C0974e.EnumC0976b enumC0976b42 = C0974e.EnumC0976b.MATCH_PARENT;
                            if (enumC0976b2 != enumC0976b42) {
                            }
                            if (enumC0976b != enumC0976b42) {
                            }
                            if (!z3) {
                            }
                            if (!z4) {
                            }
                            if (view == null) {
                            }
                        }
                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
                        c0977f = (C0977f) c0974e.m22313L();
                        if (c0977f != null) {
                        }
                        C0974e.EnumC0976b enumC0976b322 = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                        if (enumC0976b == enumC0976b322) {
                        }
                        if (enumC0976b2 == enumC0976b322) {
                        }
                        C0974e.EnumC0976b enumC0976b422 = C0974e.EnumC0976b.MATCH_PARENT;
                        if (enumC0976b2 != enumC0976b422) {
                        }
                        if (enumC0976b != enumC0976b422) {
                        }
                        if (!z3) {
                        }
                        if (!z4) {
                        }
                        if (view == null) {
                        }
                    } else {
                        i7 = this.f1977f;
                        i12 += c0974e.m22331C();
                        i8 = -1;
                    }
                    makeMeasureSpec = ViewGroup.getChildMeasureSpec(i7, i12, i8);
                    i = iArr[enumC0976b2.ordinal()];
                    if (i != 1) {
                    }
                    makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
                    c0977f = (C0977f) c0974e.m22313L();
                    if (c0977f != null) {
                    }
                    C0974e.EnumC0976b enumC0976b3222 = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                    if (enumC0976b == enumC0976b3222) {
                    }
                    if (enumC0976b2 == enumC0976b3222) {
                    }
                    C0974e.EnumC0976b enumC0976b4222 = C0974e.EnumC0976b.MATCH_PARENT;
                    if (enumC0976b2 != enumC0976b4222) {
                    }
                    if (enumC0976b != enumC0976b4222) {
                    }
                    if (!z3) {
                    }
                    if (!z4) {
                    }
                    if (view == null) {
                    }
                }
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
                i = iArr[enumC0976b2.ordinal()];
                if (i != 1) {
                }
                makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
                c0977f = (C0977f) c0974e.m22313L();
                if (c0977f != null) {
                }
                C0974e.EnumC0976b enumC0976b32222 = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                if (enumC0976b == enumC0976b32222) {
                }
                if (enumC0976b2 == enumC0976b32222) {
                }
                C0974e.EnumC0976b enumC0976b42222 = C0974e.EnumC0976b.MATCH_PARENT;
                if (enumC0976b2 != enumC0976b42222) {
                }
                if (enumC0976b != enumC0976b42222) {
                }
                if (!z3) {
                }
                if (!z4) {
                }
                if (view == null) {
                }
            }
        }

        /* renamed from: c */
        public void m24909c(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f1973b = i3;
            this.f1974c = i4;
            this.f1975d = i5;
            this.f1976e = i6;
            this.f1977f = i;
            this.f1978g = i2;
        }
    }

    public ConstraintLayout(Context context) {
        super(context);
        m24922q(null, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m24922q(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m24922q(attributeSet, i, 0);
    }

    private int getPaddingWidth() {
        int i = 0;
        int max = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        if (Build.VERSION.SDK_INT >= 17) {
            i = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        }
        return i > 0 ? i : max;
    }

    /* renamed from: i */
    private final C0974e m24925i(int i) {
        if (i == 0) {
            return this.f1882c;
        }
        View view = this.f1880a.get(i);
        if (view == null && (view = findViewById(i)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.f1882c;
        }
        if (view != null) {
            return ((C0398b) view.getLayoutParams()).f1957n0;
        }
        return null;
    }

    /* renamed from: q */
    private void m24922q(AttributeSet attributeSet, int i, int i2) {
        this.f1882c.m22261p0(this);
        this.f1882c.m22232I1(this.f1900u);
        this.f1880a.put(getId(), this);
        this.f1889j = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416f.f2363a1, i, i2);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = obtainStyledAttributes.getIndex(i3);
                if (index == C0416f.f2463k1) {
                    this.f1883d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f1883d);
                } else if (index == C0416f.f2473l1) {
                    this.f1884e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f1884e);
                } else if (index == C0416f.f2443i1) {
                    this.f1885f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f1885f);
                } else if (index == C0416f.f2453j1) {
                    this.f1886g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f1886g);
                } else if (index == C0416f.f2238M2) {
                    this.f1888i = obtainStyledAttributes.getInt(index, this.f1888i);
                } else if (index == C0416f.f2246N1) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            mo24919t(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f1890k = null;
                        }
                    }
                } else if (index == C0416f.f2538s1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        C0408c c0408c = new C0408c();
                        this.f1889j = c0408c;
                        c0408c.m24855w(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f1889j = null;
                    }
                    this.f1891l = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f1882c.m22231J1(this.f1888i);
    }

    /* renamed from: s */
    private void m24920s() {
        this.f1887h = true;
        this.f1893n = -1;
        this.f1894o = -1;
        this.f1895p = -1;
        this.f1896q = -1;
        this.f1897r = 0;
        this.f1898s = 0;
    }

    /* renamed from: w */
    private void m24916w() {
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            C0974e m24923p = m24923p(getChildAt(i));
            if (m24923p != null) {
                m24923p.mo22103k0();
            }
        }
        if (isInEditMode) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    m24915x(0, resourceName, Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    m24925i(childAt.getId()).m22259q0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f1891l != -1) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt2 = getChildAt(i3);
                if (childAt2.getId() == this.f1891l && (childAt2 instanceof Constraints)) {
                    this.f1889j = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        C0408c c0408c = this.f1889j;
        if (c0408c != null) {
            c0408c.m24872f(this, true);
        }
        this.f1882c.m22104h1();
        int size = this.f1881b.size();
        if (size > 0) {
            for (int i4 = 0; i4 < size; i4++) {
                this.f1881b.get(i4).m24933u(this);
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt3 = getChildAt(i5);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).m24901c(this);
            }
        }
        this.f1899t.clear();
        this.f1899t.put(0, this.f1882c);
        this.f1899t.put(getId(), this.f1882c);
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt4 = getChildAt(i6);
            this.f1899t.put(childAt4.getId(), m24923p(childAt4));
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt5 = getChildAt(i7);
            C0974e m24923p2 = m24923p(childAt5);
            if (m24923p2 != null) {
                C0398b c0398b = (C0398b) childAt5.getLayoutParams();
                this.f1882c.m22108a(m24923p2);
                m24929d(isInEditMode, childAt5, m24923p2, c0398b, this.f1899t);
            }
        }
    }

    /* renamed from: z */
    private boolean m24913z() {
        int childCount = getChildCount();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            } else if (getChildAt(i).isLayoutRequested()) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (z) {
            m24916w();
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (Build.VERSION.SDK_INT < 14) {
            onViewAdded(view);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0398b;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0160  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m24929d(boolean z, View view, C0974e c0974e, C0398b c0398b, SparseArray<C0974e> sparseArray) {
        int i;
        int i2;
        int i3;
        float f;
        int i4;
        float f2;
        C0974e c0974e2;
        C0971d.EnumC0973b enumC0973b;
        C0971d.EnumC0973b enumC0973b2;
        int i5;
        C0974e c0974e3;
        C0974e c0974e4;
        C0971d.EnumC0973b enumC0973b3;
        int i6;
        C0974e c0974e5;
        C0971d.EnumC0973b enumC0973b4;
        int i7;
        C0974e c0974e6;
        C0971d.EnumC0973b enumC0973b5;
        C0971d.EnumC0973b enumC0973b6;
        int i8;
        int i9;
        C0974e c0974e7;
        int i10;
        C0974e c0974e8;
        C0971d.EnumC0973b enumC0973b7;
        int i11;
        int i12;
        C0974e c0974e9;
        C0971d.EnumC0973b enumC0973b8;
        int i13;
        float f3;
        float f4;
        int i14;
        c0398b.m24910c();
        c0398b.f1959o0 = false;
        c0974e.m22288X0(view.getVisibility());
        if (c0398b.f1933b0) {
            c0974e.m22320H0(true);
            c0974e.m22288X0(8);
        }
        c0974e.m22261p0(view);
        if (view instanceof ConstraintHelper) {
            ((ConstraintHelper) view).mo24937p(c0974e, this.f1882c.m22238C1());
        }
        if (c0398b.f1929Z) {
            C0980h c0980h = (C0980h) c0974e;
            int i15 = c0398b.f1951k0;
            int i16 = c0398b.f1953l0;
            float f5 = c0398b.f1955m0;
            if (Build.VERSION.SDK_INT < 17) {
                i15 = c0398b.f1930a;
                i16 = c0398b.f1932b;
                f5 = c0398b.f1934c;
            }
            if (f5 != -1.0f) {
                c0980h.m22140m1(f5);
                return;
            } else if (i15 != -1) {
                c0980h.m22142k1(i15);
                return;
            } else if (i16 == -1) {
                return;
            } else {
                c0980h.m22141l1(i16);
                return;
            }
        }
        int i17 = c0398b.f1937d0;
        int i18 = c0398b.f1939e0;
        int i19 = c0398b.f1941f0;
        int i20 = c0398b.f1943g0;
        int i21 = c0398b.f1945h0;
        int i22 = c0398b.f1947i0;
        float f6 = c0398b.f1949j0;
        if (Build.VERSION.SDK_INT < 17) {
            i17 = c0398b.f1936d;
            int i23 = c0398b.f1938e;
            int i24 = c0398b.f1940f;
            i20 = c0398b.f1942g;
            int i25 = c0398b.f1964t;
            int i26 = c0398b.f1966v;
            f6 = c0398b.f1970z;
            if (i17 == -1 && i23 == -1) {
                int i27 = c0398b.f1961q;
                if (i27 != -1) {
                    i17 = i27;
                } else {
                    int i28 = c0398b.f1960p;
                    if (i28 != -1) {
                        i23 = i28;
                    }
                }
            }
            if (i24 == -1 && i20 == -1) {
                i2 = c0398b.f1962r;
                if (i2 == -1) {
                    int i29 = c0398b.f1963s;
                    if (i29 != -1) {
                        i = i26;
                        f = f6;
                        i21 = i25;
                        i3 = i29;
                        i18 = i23;
                        i2 = i24;
                        i4 = c0398b.f1954m;
                        if (i4 == -1) {
                            C0974e c0974e10 = sparseArray.get(i4);
                            if (c0974e10 != null) {
                                c0974e.m22267l(c0974e10, c0398b.f1958o, c0398b.f1956n);
                            }
                        } else if (i17 != -1) {
                            c0974e2 = sparseArray.get(i17);
                            if (c0974e2 != null) {
                                enumC0973b2 = C0971d.EnumC0973b.LEFT;
                                c0974e3 = c0974e;
                                enumC0973b = enumC0973b2;
                                f2 = f;
                                i5 = ((ViewGroup.MarginLayoutParams) c0398b).leftMargin;
                                c0974e3.m22283a0(enumC0973b, c0974e2, enumC0973b2, i5, i21);
                                if (i2 != -1) {
                                    c0974e4 = sparseArray.get(i2);
                                    if (c0974e4 != null) {
                                        enumC0973b4 = C0971d.EnumC0973b.RIGHT;
                                        enumC0973b3 = C0971d.EnumC0973b.LEFT;
                                        i6 = ((ViewGroup.MarginLayoutParams) c0398b).rightMargin;
                                        c0974e5 = c0974e;
                                        c0974e5.m22283a0(enumC0973b4, c0974e4, enumC0973b3, i6, i);
                                    }
                                    i7 = c0398b.f1944h;
                                    if (i7 == -1) {
                                        c0974e6 = sparseArray.get(i7);
                                        if (c0974e6 != null) {
                                            enumC0973b6 = C0971d.EnumC0973b.TOP;
                                            i8 = ((ViewGroup.MarginLayoutParams) c0398b).topMargin;
                                            i9 = c0398b.f1965u;
                                            c0974e7 = c0974e;
                                            enumC0973b5 = enumC0973b6;
                                            c0974e7.m22283a0(enumC0973b5, c0974e6, enumC0973b6, i8, i9);
                                        }
                                        i10 = c0398b.f1948j;
                                        if (i10 == -1) {
                                            c0974e8 = sparseArray.get(i10);
                                            if (c0974e8 != null) {
                                                enumC0973b8 = C0971d.EnumC0973b.BOTTOM;
                                                enumC0973b7 = C0971d.EnumC0973b.TOP;
                                                i11 = ((ViewGroup.MarginLayoutParams) c0398b).bottomMargin;
                                                i12 = c0398b.f1967w;
                                                c0974e9 = c0974e;
                                                c0974e9.m22283a0(enumC0973b8, c0974e8, enumC0973b7, i11, i12);
                                            }
                                            i13 = c0398b.f1952l;
                                            if (i13 != -1) {
                                                View view2 = this.f1880a.get(i13);
                                                C0974e c0974e11 = sparseArray.get(c0398b.f1952l);
                                                if (c0974e11 != null && view2 != null && (view2.getLayoutParams() instanceof C0398b)) {
                                                    C0398b c0398b2 = (C0398b) view2.getLayoutParams();
                                                    c0398b.f1928Y = true;
                                                    c0398b2.f1928Y = true;
                                                    C0971d.EnumC0973b enumC0973b9 = C0971d.EnumC0973b.BASELINE;
                                                    c0974e.mo22138p(enumC0973b9).m22355b(c0974e11.mo22138p(enumC0973b9), 0, -1, true);
                                                    c0974e.m22243y0(true);
                                                    c0398b2.f1957n0.m22243y0(true);
                                                    c0974e.mo22138p(C0971d.EnumC0973b.TOP).m22340q();
                                                    c0974e.mo22138p(C0971d.EnumC0973b.BOTTOM).m22340q();
                                                }
                                            }
                                            f3 = f2;
                                            if (f3 >= 0.0f) {
                                                c0974e.m22334A0(f3);
                                            }
                                            f4 = c0398b.f1904A;
                                            if (f4 >= 0.0f) {
                                                c0974e.m22300R0(f4);
                                            }
                                        } else {
                                            int i30 = c0398b.f1950k;
                                            if (i30 != -1 && (c0974e8 = sparseArray.get(i30)) != null) {
                                                enumC0973b7 = C0971d.EnumC0973b.BOTTOM;
                                                i11 = ((ViewGroup.MarginLayoutParams) c0398b).bottomMargin;
                                                i12 = c0398b.f1967w;
                                                c0974e9 = c0974e;
                                                enumC0973b8 = enumC0973b7;
                                                c0974e9.m22283a0(enumC0973b8, c0974e8, enumC0973b7, i11, i12);
                                            }
                                            i13 = c0398b.f1952l;
                                            if (i13 != -1) {
                                            }
                                            f3 = f2;
                                            if (f3 >= 0.0f) {
                                            }
                                            f4 = c0398b.f1904A;
                                            if (f4 >= 0.0f) {
                                            }
                                        }
                                    } else {
                                        int i31 = c0398b.f1946i;
                                        if (i31 != -1 && (c0974e6 = sparseArray.get(i31)) != null) {
                                            enumC0973b5 = C0971d.EnumC0973b.TOP;
                                            enumC0973b6 = C0971d.EnumC0973b.BOTTOM;
                                            i8 = ((ViewGroup.MarginLayoutParams) c0398b).topMargin;
                                            i9 = c0398b.f1965u;
                                            c0974e7 = c0974e;
                                            c0974e7.m22283a0(enumC0973b5, c0974e6, enumC0973b6, i8, i9);
                                        }
                                        i10 = c0398b.f1948j;
                                        if (i10 == -1) {
                                        }
                                    }
                                } else {
                                    if (i3 != -1 && (c0974e4 = sparseArray.get(i3)) != null) {
                                        enumC0973b3 = C0971d.EnumC0973b.RIGHT;
                                        i6 = ((ViewGroup.MarginLayoutParams) c0398b).rightMargin;
                                        c0974e5 = c0974e;
                                        enumC0973b4 = enumC0973b3;
                                        c0974e5.m22283a0(enumC0973b4, c0974e4, enumC0973b3, i6, i);
                                    }
                                    i7 = c0398b.f1944h;
                                    if (i7 == -1) {
                                    }
                                }
                            } else {
                                f2 = f;
                                if (i2 != -1) {
                                }
                            }
                        } else {
                            f2 = f;
                            if (i18 != -1 && (c0974e2 = sparseArray.get(i18)) != null) {
                                enumC0973b = C0971d.EnumC0973b.LEFT;
                                enumC0973b2 = C0971d.EnumC0973b.RIGHT;
                                i5 = ((ViewGroup.MarginLayoutParams) c0398b).leftMargin;
                                c0974e3 = c0974e;
                                c0974e3.m22283a0(enumC0973b, c0974e2, enumC0973b2, i5, i21);
                            }
                            if (i2 != -1) {
                            }
                        }
                        if (z && ((i14 = c0398b.f1920Q) != -1 || c0398b.f1921R != -1)) {
                            c0974e.m22304P0(i14, c0398b.f1921R);
                        }
                        if (!c0398b.f1926W) {
                            c0974e.m22328D0(C0974e.EnumC0976b.FIXED);
                            c0974e.m22286Y0(((ViewGroup.MarginLayoutParams) c0398b).width);
                            if (((ViewGroup.MarginLayoutParams) c0398b).width == -2) {
                                c0974e.m22328D0(C0974e.EnumC0976b.WRAP_CONTENT);
                            }
                        } else if (((ViewGroup.MarginLayoutParams) c0398b).width == -1) {
                            c0974e.m22328D0(c0398b.f1923T ? C0974e.EnumC0976b.MATCH_CONSTRAINT : C0974e.EnumC0976b.MATCH_PARENT);
                            c0974e.mo22138p(C0971d.EnumC0973b.LEFT).f5133g = ((ViewGroup.MarginLayoutParams) c0398b).leftMargin;
                            c0974e.mo22138p(C0971d.EnumC0973b.RIGHT).f5133g = ((ViewGroup.MarginLayoutParams) c0398b).rightMargin;
                        } else {
                            c0974e.m22328D0(C0974e.EnumC0976b.MATCH_CONSTRAINT);
                            c0974e.m22286Y0(0);
                        }
                        if (!c0398b.f1927X) {
                            c0974e.m22294U0(C0974e.EnumC0976b.FIXED);
                            c0974e.m22241z0(((ViewGroup.MarginLayoutParams) c0398b).height);
                            if (((ViewGroup.MarginLayoutParams) c0398b).height == -2) {
                                c0974e.m22294U0(C0974e.EnumC0976b.WRAP_CONTENT);
                            }
                        } else if (((ViewGroup.MarginLayoutParams) c0398b).height == -1) {
                            c0974e.m22294U0(c0398b.f1924U ? C0974e.EnumC0976b.MATCH_CONSTRAINT : C0974e.EnumC0976b.MATCH_PARENT);
                            c0974e.mo22138p(C0971d.EnumC0973b.TOP).f5133g = ((ViewGroup.MarginLayoutParams) c0398b).topMargin;
                            c0974e.mo22138p(C0971d.EnumC0973b.BOTTOM).f5133g = ((ViewGroup.MarginLayoutParams) c0398b).bottomMargin;
                        } else {
                            c0974e.m22294U0(C0974e.EnumC0976b.MATCH_CONSTRAINT);
                            c0974e.m22241z0(0);
                        }
                        c0974e.m22257r0(c0398b.f1905B);
                        c0974e.m22324F0(c0398b.f1908E);
                        c0974e.m22290W0(c0398b.f1909F);
                        c0974e.m22332B0(c0398b.f1910G);
                        c0974e.m22298S0(c0398b.f1911H);
                        c0974e.m22326E0(c0398b.f1912I, c0398b.f1914K, c0398b.f1916M, c0398b.f1918O);
                        c0974e.m22292V0(c0398b.f1913J, c0398b.f1915L, c0398b.f1917N, c0398b.f1919P);
                    }
                }
                i = i26;
                i21 = i25;
                i18 = i23;
            }
            i2 = i24;
            i = i26;
            i21 = i25;
            i18 = i23;
        } else {
            i = i22;
            i2 = i19;
        }
        float f7 = f6;
        i3 = i20;
        f = f7;
        i4 = c0398b.f1954m;
        if (i4 == -1) {
        }
        if (z) {
            c0974e.m22304P0(i14, c0398b.f1921R);
        }
        if (!c0398b.f1926W) {
        }
        if (!c0398b.f1927X) {
        }
        c0974e.m22257r0(c0398b.f1905B);
        c0974e.m22324F0(c0398b.f1908E);
        c0974e.m22290W0(c0398b.f1909F);
        c0974e.m22332B0(c0398b.f1910G);
        c0974e.m22298S0(c0398b.f1911H);
        c0974e.m22326E0(c0398b.f1912I, c0398b.f1914K, c0398b.f1916M, c0398b.f1918O);
        c0974e.m22292V0(c0398b.f1913J, c0398b.f1915L, c0398b.f1917N, c0398b.f1919P);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.f1881b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                this.f1881b.get(i).mo24935s(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i3 = (int) ((parseInt / 1080.0f) * width);
                        int i4 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i3;
                        float f2 = i4;
                        float f3 = i3 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float parseInt4 = i4 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f3, f2, f3, parseInt4, paint);
                        canvas.drawLine(f3, parseInt4, f, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: f */
    public C0398b generateDefaultLayoutParams() {
        return new C0398b(-2, -2);
    }

    @Override // android.view.View
    public void forceLayout() {
        m24920s();
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    /* renamed from: g */
    public C0398b generateLayoutParams(AttributeSet attributeSet) {
        return new C0398b(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0398b(layoutParams);
    }

    public int getMaxHeight() {
        return this.f1886g;
    }

    public int getMaxWidth() {
        return this.f1885f;
    }

    public int getMinHeight() {
        return this.f1884e;
    }

    public int getMinWidth() {
        return this.f1883d;
    }

    public int getOptimizationLevel() {
        return this.f1882c.m22212w1();
    }

    /* renamed from: h */
    public Object m24926h(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> hashMap = this.f1892m;
        if (hashMap != null && hashMap.containsKey(str)) {
            return this.f1892m.get(str);
        }
        return null;
    }

    /* renamed from: j */
    public View m24924j(int i) {
        return this.f1880a.get(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            C0398b c0398b = (C0398b) childAt.getLayoutParams();
            C0974e c0974e = c0398b.f1957n0;
            if ((childAt.getVisibility() != 8 || c0398b.f1929Z || c0398b.f1931a0 || c0398b.f1935c0 || isInEditMode) && !c0398b.f1933b0) {
                int m22293V = c0974e.m22293V();
                int m22291W = c0974e.m22291W();
                int m22295U = c0974e.m22295U() + m22293V;
                int m22244y = c0974e.m22244y() + m22291W;
                childAt.layout(m22293V, m22291W, m22295U, m22244y);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(m22293V, m22291W, m22295U, m22244y);
                }
            }
        }
        int size = this.f1881b.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.f1881b.get(i6).mo24904q(this);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.f1887h) {
            int childCount = getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    break;
                } else if (getChildAt(i3).isLayoutRequested()) {
                    this.f1887h = true;
                    break;
                } else {
                    i3++;
                }
            }
        }
        if (!this.f1887h) {
            int i4 = this.f1901v;
            if (i4 != i || this.f1902w != i2) {
                if (i4 == i && View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && View.MeasureSpec.getMode(this.f1902w) == Integer.MIN_VALUE && View.MeasureSpec.getSize(i2) >= this.f1882c.m22244y()) {
                    this.f1901v = i;
                    this.f1902w = i2;
                }
            }
            m24918u(i, i2, this.f1882c.m22295U(), this.f1882c.m22244y(), this.f1882c.m22237D1(), this.f1882c.m22239B1());
        }
        this.f1901v = i;
        this.f1902w = i2;
        this.f1882c.m22230K1(m24921r());
        if (this.f1887h) {
            this.f1887h = false;
            if (m24913z()) {
                this.f1882c.m22228M1();
            }
        }
        m24917v(this.f1882c, this.f1888i, i, i2);
        m24918u(i, i2, this.f1882c.m22295U(), this.f1882c.m22244y(), this.f1882c.m22237D1(), this.f1882c.m22239B1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewAdded(view);
        }
        C0974e m24923p = m24923p(view);
        if ((view instanceof Guideline) && !(m24923p instanceof C0980h)) {
            C0398b c0398b = (C0398b) view.getLayoutParams();
            C0980h c0980h = new C0980h();
            c0398b.f1957n0 = c0980h;
            c0398b.f1929Z = true;
            c0980h.m22139n1(c0398b.f1922S);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.m24932v();
            ((C0398b) view.getLayoutParams()).f1931a0 = true;
            if (!this.f1881b.contains(constraintHelper)) {
                this.f1881b.add(constraintHelper);
            }
        }
        this.f1880a.put(view.getId(), view);
        this.f1887h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewRemoved(view);
        }
        this.f1880a.remove(view.getId());
        this.f1882c.m22105g1(m24923p(view));
        this.f1881b.remove(view);
        this.f1887h = true;
    }

    /* renamed from: p */
    public final C0974e m24923p(View view) {
        if (view == this) {
            return this.f1882c;
        }
        if (view != null) {
            return ((C0398b) view.getLayoutParams()).f1957n0;
        }
        return null;
    }

    /* renamed from: r */
    public boolean m24921r() {
        if (Build.VERSION.SDK_INT >= 17) {
            return ((getContext().getApplicationInfo().flags & 4194304) != 0) && 1 == getLayoutDirection();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
        if (Build.VERSION.SDK_INT < 14) {
            onViewRemoved(view);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        m24920s();
        super.requestLayout();
    }

    public void setConstraintSet(C0408c c0408c) {
        this.f1889j = c0408c;
    }

    @Override // android.view.View
    public void setId(int i) {
        this.f1880a.remove(getId());
        super.setId(i);
        this.f1880a.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.f1886g) {
            return;
        }
        this.f1886g = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.f1885f) {
            return;
        }
        this.f1885f = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.f1884e) {
            return;
        }
        this.f1884e = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.f1883d) {
            return;
        }
        this.f1883d = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(AbstractC0414d abstractC0414d) {
        C0405b c0405b = this.f1890k;
        if (c0405b != null) {
            c0405b.m24886c(abstractC0414d);
        }
    }

    public void setOptimizationLevel(int i) {
        this.f1888i = i;
        this.f1882c.m22231J1(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: t */
    protected void mo24919t(int i) {
        this.f1890k = new C0405b(getContext(), this, i);
    }

    /* renamed from: u */
    public void m24918u(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        C0400c c0400c = this.f1900u;
        int i5 = c0400c.f1976e;
        int i6 = i3 + c0400c.f1975d;
        int i7 = i4 + i5;
        if (Build.VERSION.SDK_INT < 11) {
            setMeasuredDimension(i6, i7);
            this.f1893n = i6;
            this.f1894o = i7;
            return;
        }
        int resolveSizeAndState = ViewGroup.resolveSizeAndState(i6, i, 0);
        int min = Math.min(this.f1885f, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.f1886g, ViewGroup.resolveSizeAndState(i7, i2, 0) & 16777215);
        if (z) {
            min |= 16777216;
        }
        if (z2) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
        this.f1893n = min;
        this.f1894o = min2;
    }

    /* renamed from: v */
    public void m24917v(C0977f c0977f, int i, int i2, int i3) {
        int max;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int max2 = Math.max(0, getPaddingTop());
        int max3 = Math.max(0, getPaddingBottom());
        int i4 = max2 + max3;
        int paddingWidth = getPaddingWidth();
        this.f1900u.m24909c(i2, i3, max2, max3, paddingWidth, i4);
        if (Build.VERSION.SDK_INT >= 17) {
            int max4 = Math.max(0, getPaddingStart());
            int max5 = Math.max(0, getPaddingEnd());
            if (max4 <= 0 && max5 <= 0) {
                max4 = Math.max(0, getPaddingLeft());
            } else if (m24921r()) {
                max4 = max5;
            }
            max = max4;
        } else {
            max = Math.max(0, getPaddingLeft());
        }
        int i5 = size - paddingWidth;
        int i6 = size2 - i4;
        m24914y(c0977f, mode, i5, mode2, i6);
        c0977f.m22236E1(i, mode, i5, mode2, i6, this.f1893n, this.f1894o, max, max2);
    }

    /* renamed from: x */
    public void m24915x(int i, Object obj, Object obj2) {
        if (i != 0 || !(obj instanceof String) || !(obj2 instanceof Integer)) {
            return;
        }
        if (this.f1892m == null) {
            this.f1892m = new HashMap<>();
        }
        String str = (String) obj;
        int indexOf = str.indexOf("/");
        if (indexOf != -1) {
            str = str.substring(indexOf + 1);
        }
        this.f1892m.put(str, Integer.valueOf(((Integer) obj2).intValue()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
        if (r3 == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
        r12 = java.lang.Math.max(0, r7.f1884e);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
        if (r3 == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0025, code lost:
        if (r3 == 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x002c, code lost:
        r10 = java.lang.Math.max(0, r7.f1883d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x002a, code lost:
        if (r3 == 0) goto L28;
     */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m24914y(C0977f c0977f, int i, int i2, int i3, int i4) {
        C0974e.EnumC0976b enumC0976b;
        C0400c c0400c = this.f1900u;
        int i5 = c0400c.f1976e;
        int i6 = c0400c.f1975d;
        C0974e.EnumC0976b enumC0976b2 = C0974e.EnumC0976b.FIXED;
        int childCount = getChildCount();
        if (i != Integer.MIN_VALUE) {
            if (i == 0) {
                enumC0976b = C0974e.EnumC0976b.WRAP_CONTENT;
            } else if (i != 1073741824) {
                enumC0976b = enumC0976b2;
            } else {
                i2 = Math.min(this.f1885f - i6, i2);
                enumC0976b = enumC0976b2;
            }
            i2 = 0;
        } else {
            enumC0976b = C0974e.EnumC0976b.WRAP_CONTENT;
        }
        if (i3 != Integer.MIN_VALUE) {
            if (i3 == 0) {
                enumC0976b2 = C0974e.EnumC0976b.WRAP_CONTENT;
            } else if (i3 == 1073741824) {
                i4 = Math.min(this.f1886g - i5, i4);
            }
            i4 = 0;
        } else {
            enumC0976b2 = C0974e.EnumC0976b.WRAP_CONTENT;
        }
        if (i2 != c0977f.m22295U() || i4 != c0977f.m22244y()) {
            c0977f.m22240A1();
        }
        c0977f.m22284Z0(0);
        c0977f.m22282a1(0);
        c0977f.m22312L0(this.f1885f - i6);
        c0977f.m22314K0(this.f1886g - i5);
        c0977f.m22306O0(0);
        c0977f.m22308N0(0);
        c0977f.m22328D0(enumC0976b);
        c0977f.m22286Y0(i2);
        c0977f.m22294U0(enumC0976b2);
        c0977f.m22241z0(i4);
        c0977f.m22306O0(this.f1883d - i6);
        c0977f.m22308N0(this.f1884e - i5);
    }
}
