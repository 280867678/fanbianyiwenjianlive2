package android.support.constraint;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.support.constraint.ConstraintLayout;
import android.support.constraint.Constraints;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.text.p214f.C6639b;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: android.support.constraint.b */
/* loaded from: classes3.dex */
public class C0267b {

    /* renamed from: A */
    private static final int f431A = 1;

    /* renamed from: D */
    private static final int f433D = 1;

    /* renamed from: E */
    private static final int f434E = 2;

    /* renamed from: F */
    private static final int f435F = 3;

    /* renamed from: G */
    private static final int f436G = 4;

    /* renamed from: H */
    private static final int f437H = 5;

    /* renamed from: I */
    private static final int f438I = 6;

    /* renamed from: J */
    private static final int f439J = 7;

    /* renamed from: K */
    private static final int f440K = 8;

    /* renamed from: L */
    private static final int f441L = 9;

    /* renamed from: M */
    private static final int f442M = 10;

    /* renamed from: N */
    private static final int f443N = 11;

    /* renamed from: O */
    private static final int f444O = 12;

    /* renamed from: P */
    private static final int f445P = 13;

    /* renamed from: Q */
    private static final int f446Q = 14;

    /* renamed from: R */
    private static final int f447R = 15;

    /* renamed from: S */
    private static final int f448S = 16;

    /* renamed from: T */
    private static final int f449T = 17;

    /* renamed from: U */
    private static final int f450U = 18;

    /* renamed from: V */
    private static final int f451V = 19;

    /* renamed from: W */
    private static final int f452W = 20;

    /* renamed from: X */
    private static final int f453X = 21;

    /* renamed from: Y */
    private static final int f454Y = 22;

    /* renamed from: Z */
    private static final int f455Z = 23;

    /* renamed from: a */
    public static final int f456a = -1;

    /* renamed from: aA */
    private static final int f457aA = 50;

    /* renamed from: aB */
    private static final int f458aB = 51;

    /* renamed from: aC */
    private static final int f459aC = 52;

    /* renamed from: aD */
    private static final int f460aD = 53;

    /* renamed from: aE */
    private static final int f461aE = 54;

    /* renamed from: aF */
    private static final int f462aF = 55;

    /* renamed from: aG */
    private static final int f463aG = 56;

    /* renamed from: aH */
    private static final int f464aH = 57;

    /* renamed from: aI */
    private static final int f465aI = 58;

    /* renamed from: aJ */
    private static final int f466aJ = 59;

    /* renamed from: aK */
    private static final int f467aK = 60;

    /* renamed from: aL */
    private static final int f468aL = 61;

    /* renamed from: aM */
    private static final int f469aM = 62;

    /* renamed from: aN */
    private static final int f470aN = 63;

    /* renamed from: aO */
    private static final int f471aO = 64;

    /* renamed from: aa */
    private static final int f472aa = 24;

    /* renamed from: ab */
    private static final int f473ab = 25;

    /* renamed from: ac */
    private static final int f474ac = 26;

    /* renamed from: ad */
    private static final int f475ad = 27;

    /* renamed from: ae */
    private static final int f476ae = 28;

    /* renamed from: af */
    private static final int f477af = 29;

    /* renamed from: ag */
    private static final int f478ag = 30;

    /* renamed from: ah */
    private static final int f479ah = 31;

    /* renamed from: ai */
    private static final int f480ai = 32;

    /* renamed from: aj */
    private static final int f481aj = 33;

    /* renamed from: ak */
    private static final int f482ak = 34;

    /* renamed from: al */
    private static final int f483al = 35;

    /* renamed from: am */
    private static final int f484am = 36;

    /* renamed from: an */
    private static final int f485an = 37;

    /* renamed from: ao */
    private static final int f486ao = 38;

    /* renamed from: ap */
    private static final int f487ap = 39;

    /* renamed from: aq */
    private static final int f488aq = 40;

    /* renamed from: ar */
    private static final int f489ar = 41;

    /* renamed from: as */
    private static final int f490as = 42;

    /* renamed from: at */
    private static final int f491at = 43;

    /* renamed from: au */
    private static final int f492au = 44;

    /* renamed from: av */
    private static final int f493av = 45;

    /* renamed from: aw */
    private static final int f494aw = 46;

    /* renamed from: ax */
    private static final int f495ax = 47;

    /* renamed from: ay */
    private static final int f496ay = 48;

    /* renamed from: az */
    private static final int f497az = 49;

    /* renamed from: b */
    public static final int f498b = 0;

    /* renamed from: c */
    public static final int f499c = -2;

    /* renamed from: d */
    public static final int f500d = 1;

    /* renamed from: e */
    public static final int f501e = 0;

    /* renamed from: f */
    public static final int f502f = 0;

    /* renamed from: g */
    public static final int f503g = 0;

    /* renamed from: h */
    public static final int f504h = 1;

    /* renamed from: i */
    public static final int f505i = 0;

    /* renamed from: j */
    public static final int f506j = 1;

    /* renamed from: k */
    public static final int f507k = 0;

    /* renamed from: l */
    public static final int f508l = 4;

    /* renamed from: m */
    public static final int f509m = 8;

    /* renamed from: n */
    public static final int f510n = 1;

    /* renamed from: o */
    public static final int f511o = 2;

    /* renamed from: p */
    public static final int f512p = 3;

    /* renamed from: q */
    public static final int f513q = 4;

    /* renamed from: r */
    public static final int f514r = 5;

    /* renamed from: s */
    public static final int f515s = 6;

    /* renamed from: t */
    public static final int f516t = 7;

    /* renamed from: u */
    public static final int f517u = 0;

    /* renamed from: v */
    public static final int f518v = 1;

    /* renamed from: w */
    public static final int f519w = 2;

    /* renamed from: x */
    private static final String f520x = "ConstraintSet";

    /* renamed from: y */
    private static final boolean f521y = false;

    /* renamed from: B */
    private HashMap<Integer, C0269a> f523B = new HashMap<>();

    /* renamed from: z */
    private static final int[] f522z = {0, 4, 8};

    /* renamed from: C */
    private static SparseIntArray f432C = new SparseIntArray();

    /* renamed from: f */
    private String m72127f(int i) {
        switch (i) {
            case 1:
                return C6639b.f21500I;
            case 2:
                return C6639b.f21502K;
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return C6639b.f21503L;
            case 7:
                return C6639b.f21504M;
            default:
                return "undefined";
        }
    }

    /* renamed from: s */
    public void m72099s(int i, int i2) {
    }

    static {
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintLeft_toLeftOf, 25);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintLeft_toRightOf, 26);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintRight_toLeftOf, 29);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintRight_toRightOf, 30);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintTop_toTopOf, 36);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintTop_toBottomOf, 35);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintBottom_toTopOf, 4);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintBottom_toBottomOf, 3);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintBaseline_toBaselineOf, 1);
        f432C.append(C0264R.styleable.ConstraintSet_layout_editor_absoluteX, 6);
        f432C.append(C0264R.styleable.ConstraintSet_layout_editor_absoluteY, 7);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintGuide_begin, 17);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintGuide_end, 18);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintGuide_percent, 19);
        f432C.append(C0264R.styleable.ConstraintSet_android_orientation, 27);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintStart_toEndOf, 32);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintStart_toStartOf, 33);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintEnd_toStartOf, 10);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintEnd_toEndOf, 9);
        f432C.append(C0264R.styleable.ConstraintSet_layout_goneMarginLeft, 13);
        f432C.append(C0264R.styleable.ConstraintSet_layout_goneMarginTop, 16);
        f432C.append(C0264R.styleable.ConstraintSet_layout_goneMarginRight, 14);
        f432C.append(C0264R.styleable.ConstraintSet_layout_goneMarginBottom, 11);
        f432C.append(C0264R.styleable.ConstraintSet_layout_goneMarginStart, 15);
        f432C.append(C0264R.styleable.ConstraintSet_layout_goneMarginEnd, 12);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintVertical_weight, 40);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintHorizontal_weight, 39);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintHorizontal_chainStyle, 41);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintVertical_chainStyle, 42);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintHorizontal_bias, 20);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintVertical_bias, 37);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintDimensionRatio, 5);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintLeft_creator, 64);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintTop_creator, 64);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintRight_creator, 64);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintBottom_creator, 64);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintBaseline_creator, 64);
        f432C.append(C0264R.styleable.ConstraintSet_android_layout_marginLeft, 24);
        f432C.append(C0264R.styleable.ConstraintSet_android_layout_marginRight, 28);
        f432C.append(C0264R.styleable.ConstraintSet_android_layout_marginStart, 31);
        f432C.append(C0264R.styleable.ConstraintSet_android_layout_marginEnd, 8);
        f432C.append(C0264R.styleable.ConstraintSet_android_layout_marginTop, 34);
        f432C.append(C0264R.styleable.ConstraintSet_android_layout_marginBottom, 2);
        f432C.append(C0264R.styleable.ConstraintSet_android_layout_width, 23);
        f432C.append(C0264R.styleable.ConstraintSet_android_layout_height, 21);
        f432C.append(C0264R.styleable.ConstraintSet_android_visibility, 22);
        f432C.append(C0264R.styleable.ConstraintSet_android_alpha, 43);
        f432C.append(C0264R.styleable.ConstraintSet_android_elevation, 44);
        f432C.append(C0264R.styleable.ConstraintSet_android_rotationX, 45);
        f432C.append(C0264R.styleable.ConstraintSet_android_rotationY, 46);
        f432C.append(C0264R.styleable.ConstraintSet_android_rotation, 60);
        f432C.append(C0264R.styleable.ConstraintSet_android_scaleX, 47);
        f432C.append(C0264R.styleable.ConstraintSet_android_scaleY, 48);
        f432C.append(C0264R.styleable.ConstraintSet_android_transformPivotX, 49);
        f432C.append(C0264R.styleable.ConstraintSet_android_transformPivotY, 50);
        f432C.append(C0264R.styleable.ConstraintSet_android_translationX, 51);
        f432C.append(C0264R.styleable.ConstraintSet_android_translationY, 52);
        f432C.append(C0264R.styleable.ConstraintSet_android_translationZ, 53);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintWidth_default, 54);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintHeight_default, 55);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintWidth_max, 56);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintHeight_max, 57);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintWidth_min, 58);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintHeight_min, 59);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintCircle, 61);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintCircleRadius, 62);
        f432C.append(C0264R.styleable.ConstraintSet_layout_constraintCircleAngle, 63);
        f432C.append(C0264R.styleable.ConstraintSet_android_id, 38);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.constraint.b$a */
    /* loaded from: classes3.dex */
    public static class C0269a {

        /* renamed from: e */
        static final int f524e = -1;

        /* renamed from: A */
        public float f525A;

        /* renamed from: B */
        public int f526B;

        /* renamed from: C */
        public int f527C;

        /* renamed from: D */
        public int f528D;

        /* renamed from: E */
        public int f529E;

        /* renamed from: F */
        public int f530F;

        /* renamed from: G */
        public int f531G;

        /* renamed from: H */
        public int f532H;

        /* renamed from: I */
        public int f533I;

        /* renamed from: J */
        public int f534J;

        /* renamed from: K */
        public int f535K;

        /* renamed from: L */
        public int f536L;

        /* renamed from: M */
        public int f537M;

        /* renamed from: N */
        public int f538N;

        /* renamed from: O */
        public int f539O;

        /* renamed from: P */
        public int f540P;

        /* renamed from: Q */
        public int f541Q;

        /* renamed from: R */
        public float f542R;

        /* renamed from: S */
        public float f543S;

        /* renamed from: T */
        public int f544T;

        /* renamed from: U */
        public int f545U;

        /* renamed from: V */
        public float f546V;

        /* renamed from: W */
        public boolean f547W;

        /* renamed from: X */
        public float f548X;

        /* renamed from: Y */
        public float f549Y;

        /* renamed from: Z */
        public float f550Z;

        /* renamed from: a */
        boolean f551a;

        /* renamed from: aa */
        public float f552aa;

        /* renamed from: ab */
        public float f553ab;

        /* renamed from: ac */
        public float f554ac;

        /* renamed from: ad */
        public float f555ad;

        /* renamed from: ae */
        public float f556ae;

        /* renamed from: af */
        public float f557af;

        /* renamed from: ag */
        public float f558ag;

        /* renamed from: ah */
        public float f559ah;

        /* renamed from: ai */
        public boolean f560ai;

        /* renamed from: aj */
        public boolean f561aj;

        /* renamed from: ak */
        public int f562ak;

        /* renamed from: al */
        public int f563al;

        /* renamed from: am */
        public int f564am;

        /* renamed from: an */
        public int f565an;

        /* renamed from: ao */
        public int f566ao;

        /* renamed from: ap */
        public int f567ap;

        /* renamed from: aq */
        public float f568aq;

        /* renamed from: ar */
        public float f569ar;

        /* renamed from: as */
        public int f570as;

        /* renamed from: at */
        public int f571at;

        /* renamed from: au */
        public int[] f572au;

        /* renamed from: b */
        public int f573b;

        /* renamed from: c */
        public int f574c;

        /* renamed from: d */
        int f575d;

        /* renamed from: f */
        public int f576f;

        /* renamed from: g */
        public int f577g;

        /* renamed from: h */
        public float f578h;

        /* renamed from: i */
        public int f579i;

        /* renamed from: j */
        public int f580j;

        /* renamed from: k */
        public int f581k;

        /* renamed from: l */
        public int f582l;

        /* renamed from: m */
        public int f583m;

        /* renamed from: n */
        public int f584n;

        /* renamed from: o */
        public int f585o;

        /* renamed from: p */
        public int f586p;

        /* renamed from: q */
        public int f587q;

        /* renamed from: r */
        public int f588r;

        /* renamed from: s */
        public int f589s;

        /* renamed from: t */
        public int f590t;

        /* renamed from: u */
        public int f591u;

        /* renamed from: v */
        public float f592v;

        /* renamed from: w */
        public float f593w;

        /* renamed from: x */
        public String f594x;

        /* renamed from: y */
        public int f595y;

        /* renamed from: z */
        public int f596z;

        private C0269a() {
            this.f551a = false;
            this.f576f = -1;
            this.f577g = -1;
            this.f578h = -1.0f;
            this.f579i = -1;
            this.f580j = -1;
            this.f581k = -1;
            this.f582l = -1;
            this.f583m = -1;
            this.f584n = -1;
            this.f585o = -1;
            this.f586p = -1;
            this.f587q = -1;
            this.f588r = -1;
            this.f589s = -1;
            this.f590t = -1;
            this.f591u = -1;
            this.f592v = 0.5f;
            this.f593w = 0.5f;
            this.f594x = null;
            this.f595y = -1;
            this.f596z = 0;
            this.f525A = 0.0f;
            this.f526B = -1;
            this.f527C = -1;
            this.f528D = -1;
            this.f529E = -1;
            this.f530F = -1;
            this.f531G = -1;
            this.f532H = -1;
            this.f533I = -1;
            this.f534J = -1;
            this.f535K = 0;
            this.f536L = -1;
            this.f537M = -1;
            this.f538N = -1;
            this.f539O = -1;
            this.f540P = -1;
            this.f541Q = -1;
            this.f542R = 0.0f;
            this.f543S = 0.0f;
            this.f544T = 0;
            this.f545U = 0;
            this.f546V = 1.0f;
            this.f547W = false;
            this.f548X = 0.0f;
            this.f549Y = 0.0f;
            this.f550Z = 0.0f;
            this.f552aa = 0.0f;
            this.f553ab = 1.0f;
            this.f554ac = 1.0f;
            this.f555ad = Float.NaN;
            this.f556ae = Float.NaN;
            this.f557af = 0.0f;
            this.f558ag = 0.0f;
            this.f559ah = 0.0f;
            this.f560ai = false;
            this.f561aj = false;
            this.f562ak = 0;
            this.f563al = 0;
            this.f564am = -1;
            this.f565an = -1;
            this.f566ao = -1;
            this.f567ap = -1;
            this.f568aq = 1.0f;
            this.f569ar = 1.0f;
            this.f570as = -1;
            this.f571at = -1;
        }

        /* renamed from: a */
        public C0269a clone() {
            C0269a aVar = new C0269a();
            aVar.f551a = this.f551a;
            aVar.f573b = this.f573b;
            aVar.f574c = this.f574c;
            aVar.f576f = this.f576f;
            aVar.f577g = this.f577g;
            aVar.f578h = this.f578h;
            aVar.f579i = this.f579i;
            aVar.f580j = this.f580j;
            aVar.f581k = this.f581k;
            aVar.f582l = this.f582l;
            aVar.f583m = this.f583m;
            aVar.f584n = this.f584n;
            aVar.f585o = this.f585o;
            aVar.f586p = this.f586p;
            aVar.f587q = this.f587q;
            aVar.f588r = this.f588r;
            aVar.f589s = this.f589s;
            aVar.f590t = this.f590t;
            aVar.f591u = this.f591u;
            aVar.f592v = this.f592v;
            aVar.f593w = this.f593w;
            aVar.f594x = this.f594x;
            aVar.f526B = this.f526B;
            aVar.f527C = this.f527C;
            aVar.f592v = this.f592v;
            aVar.f592v = this.f592v;
            aVar.f592v = this.f592v;
            aVar.f592v = this.f592v;
            aVar.f592v = this.f592v;
            aVar.f528D = this.f528D;
            aVar.f529E = this.f529E;
            aVar.f530F = this.f530F;
            aVar.f531G = this.f531G;
            aVar.f532H = this.f532H;
            aVar.f533I = this.f533I;
            aVar.f534J = this.f534J;
            aVar.f535K = this.f535K;
            aVar.f536L = this.f536L;
            aVar.f537M = this.f537M;
            aVar.f538N = this.f538N;
            aVar.f539O = this.f539O;
            aVar.f540P = this.f540P;
            aVar.f541Q = this.f541Q;
            aVar.f542R = this.f542R;
            aVar.f543S = this.f543S;
            aVar.f544T = this.f544T;
            aVar.f545U = this.f545U;
            aVar.f546V = this.f546V;
            aVar.f547W = this.f547W;
            aVar.f548X = this.f548X;
            aVar.f549Y = this.f549Y;
            aVar.f550Z = this.f550Z;
            aVar.f552aa = this.f552aa;
            aVar.f553ab = this.f553ab;
            aVar.f554ac = this.f554ac;
            aVar.f555ad = this.f555ad;
            aVar.f556ae = this.f556ae;
            aVar.f557af = this.f557af;
            aVar.f558ag = this.f558ag;
            aVar.f559ah = this.f559ah;
            aVar.f560ai = this.f560ai;
            aVar.f561aj = this.f561aj;
            aVar.f562ak = this.f562ak;
            aVar.f563al = this.f563al;
            aVar.f564am = this.f564am;
            aVar.f565an = this.f565an;
            aVar.f566ao = this.f566ao;
            aVar.f567ap = this.f567ap;
            aVar.f568aq = this.f568aq;
            aVar.f569ar = this.f569ar;
            aVar.f570as = this.f570as;
            aVar.f571at = this.f571at;
            int[] iArr = this.f572au;
            if (iArr != null) {
                aVar.f572au = Arrays.copyOf(iArr, iArr.length);
            }
            aVar.f595y = this.f595y;
            aVar.f596z = this.f596z;
            aVar.f525A = this.f525A;
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m72095a(ConstraintHelper constraintHelper, int i, Constraints.LayoutParams layoutParams) {
            m72096a(i, layoutParams);
            if (constraintHelper instanceof Barrier) {
                this.f571at = 1;
                Barrier barrier = (Barrier) constraintHelper;
                this.f570as = barrier.getType();
                this.f572au = barrier.getReferencedIds();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m72096a(int i, Constraints.LayoutParams layoutParams) {
            m72097a(i, (ConstraintLayout.LayoutParams) layoutParams);
            this.f546V = layoutParams.f409aF;
            this.f549Y = layoutParams.f412aI;
            this.f550Z = layoutParams.f413aJ;
            this.f552aa = layoutParams.f414aK;
            this.f553ab = layoutParams.f415aL;
            this.f554ac = layoutParams.f416aM;
            this.f555ad = layoutParams.f417aN;
            this.f556ae = layoutParams.f418aO;
            this.f557af = layoutParams.f419aP;
            this.f558ag = layoutParams.f420aQ;
            this.f559ah = layoutParams.f421aR;
            this.f548X = layoutParams.f411aH;
            this.f547W = layoutParams.f410aG;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m72097a(int i, ConstraintLayout.LayoutParams layoutParams) {
            this.f575d = i;
            this.f579i = layoutParams.f350v;
            this.f580j = layoutParams.f351w;
            this.f581k = layoutParams.f352x;
            this.f582l = layoutParams.f353y;
            this.f583m = layoutParams.f354z;
            this.f584n = layoutParams.f290A;
            this.f585o = layoutParams.f291B;
            this.f586p = layoutParams.f292C;
            this.f587q = layoutParams.f293D;
            this.f588r = layoutParams.f297H;
            this.f589s = layoutParams.f298I;
            this.f590t = layoutParams.f299J;
            this.f591u = layoutParams.f300K;
            this.f592v = layoutParams.f307R;
            this.f593w = layoutParams.f308S;
            this.f594x = layoutParams.f309T;
            this.f595y = layoutParams.f294E;
            this.f596z = layoutParams.f295F;
            this.f525A = layoutParams.f296G;
            this.f526B = layoutParams.f329ai;
            this.f527C = layoutParams.f330aj;
            this.f528D = layoutParams.f331ak;
            this.f578h = layoutParams.f349u;
            this.f576f = layoutParams.f347s;
            this.f577g = layoutParams.f348t;
            this.f573b = layoutParams.width;
            this.f574c = layoutParams.height;
            this.f529E = layoutParams.leftMargin;
            this.f530F = layoutParams.rightMargin;
            this.f531G = layoutParams.topMargin;
            this.f532H = layoutParams.bottomMargin;
            this.f542R = layoutParams.f313X;
            this.f543S = layoutParams.f312W;
            this.f545U = layoutParams.f315Z;
            this.f544T = layoutParams.f314Y;
            this.f560ai = layoutParams.f332al;
            this.f561aj = layoutParams.f333am;
            this.f562ak = layoutParams.f321aa;
            this.f563al = layoutParams.f322ab;
            this.f560ai = layoutParams.f332al;
            this.f564am = layoutParams.f325ae;
            this.f565an = layoutParams.f326af;
            this.f566ao = layoutParams.f323ac;
            this.f567ap = layoutParams.f324ad;
            this.f568aq = layoutParams.f327ag;
            this.f569ar = layoutParams.f328ah;
            if (Build.VERSION.SDK_INT >= 17) {
                this.f533I = layoutParams.getMarginEnd();
                this.f534J = layoutParams.getMarginStart();
            }
        }

        /* renamed from: a */
        public void m72094a(ConstraintLayout.LayoutParams layoutParams) {
            layoutParams.f350v = this.f579i;
            layoutParams.f351w = this.f580j;
            layoutParams.f352x = this.f581k;
            layoutParams.f353y = this.f582l;
            layoutParams.f354z = this.f583m;
            layoutParams.f290A = this.f584n;
            layoutParams.f291B = this.f585o;
            layoutParams.f292C = this.f586p;
            layoutParams.f293D = this.f587q;
            layoutParams.f297H = this.f588r;
            layoutParams.f298I = this.f589s;
            layoutParams.f299J = this.f590t;
            layoutParams.f300K = this.f591u;
            layoutParams.leftMargin = this.f529E;
            layoutParams.rightMargin = this.f530F;
            layoutParams.topMargin = this.f531G;
            layoutParams.bottomMargin = this.f532H;
            layoutParams.f305P = this.f541Q;
            layoutParams.f306Q = this.f540P;
            layoutParams.f307R = this.f592v;
            layoutParams.f308S = this.f593w;
            layoutParams.f294E = this.f595y;
            layoutParams.f295F = this.f596z;
            layoutParams.f296G = this.f525A;
            layoutParams.f309T = this.f594x;
            layoutParams.f329ai = this.f526B;
            layoutParams.f330aj = this.f527C;
            layoutParams.f313X = this.f542R;
            layoutParams.f312W = this.f543S;
            layoutParams.f315Z = this.f545U;
            layoutParams.f314Y = this.f544T;
            layoutParams.f332al = this.f560ai;
            layoutParams.f333am = this.f561aj;
            layoutParams.f321aa = this.f562ak;
            layoutParams.f322ab = this.f563al;
            layoutParams.f325ae = this.f564am;
            layoutParams.f326af = this.f565an;
            layoutParams.f323ac = this.f566ao;
            layoutParams.f324ad = this.f567ap;
            layoutParams.f327ag = this.f568aq;
            layoutParams.f328ah = this.f569ar;
            layoutParams.f331ak = this.f528D;
            layoutParams.f349u = this.f578h;
            layoutParams.f347s = this.f576f;
            layoutParams.f348t = this.f577g;
            layoutParams.width = this.f573b;
            layoutParams.height = this.f574c;
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams.setMarginStart(this.f534J);
                layoutParams.setMarginEnd(this.f533I);
            }
            layoutParams.m72183b();
        }
    }

    /* renamed from: a */
    public void m72159a(Context context, int i) {
        m72156a((ConstraintLayout) LayoutInflater.from(context).inflate(i, (ViewGroup) null));
    }

    /* renamed from: a */
    public void m72153a(C0267b bVar) {
        this.f523B.clear();
        for (Integer num : bVar.f523B.keySet()) {
            this.f523B.put(num, bVar.f523B.get(num).clone());
        }
    }

    /* renamed from: a */
    public void m72156a(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f523B.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (id != -1) {
                if (!this.f523B.containsKey(Integer.valueOf(id))) {
                    this.f523B.put(Integer.valueOf(id), new C0269a());
                }
                C0269a aVar = this.f523B.get(Integer.valueOf(id));
                aVar.m72097a(id, layoutParams);
                aVar.f535K = childAt.getVisibility();
                if (Build.VERSION.SDK_INT >= 17) {
                    aVar.f546V = childAt.getAlpha();
                    aVar.f549Y = childAt.getRotation();
                    aVar.f550Z = childAt.getRotationX();
                    aVar.f552aa = childAt.getRotationY();
                    aVar.f553ab = childAt.getScaleX();
                    aVar.f554ac = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (!(pivotX == 0.0d && pivotY == 0.0d)) {
                        aVar.f555ad = pivotX;
                        aVar.f556ae = pivotY;
                    }
                    aVar.f557af = childAt.getTranslationX();
                    aVar.f558ag = childAt.getTranslationY();
                    if (Build.VERSION.SDK_INT >= 21) {
                        aVar.f559ah = childAt.getTranslationZ();
                        if (aVar.f547W) {
                            aVar.f548X = childAt.getElevation();
                        }
                    }
                }
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    /* renamed from: a */
    public void m72155a(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f523B.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraints.getChildAt(i);
            Constraints.LayoutParams layoutParams = (Constraints.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (id != -1) {
                if (!this.f523B.containsKey(Integer.valueOf(id))) {
                    this.f523B.put(Integer.valueOf(id), new C0269a());
                }
                C0269a aVar = this.f523B.get(Integer.valueOf(id));
                if (childAt instanceof ConstraintHelper) {
                    aVar.m72095a((ConstraintHelper) childAt, id, layoutParams);
                }
                aVar.m72096a(id, layoutParams);
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    /* renamed from: b */
    public void m72144b(ConstraintLayout constraintLayout) {
        m72137c(constraintLayout);
        constraintLayout.setConstraintSet(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m72137c(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f523B.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (id != -1) {
                if (this.f523B.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    C0269a aVar = this.f523B.get(Integer.valueOf(id));
                    if (aVar.f571at != -1 && aVar.f571at == 1) {
                        Barrier barrier = (Barrier) childAt;
                        barrier.setId(id);
                        barrier.setReferencedIds(aVar.f572au);
                        barrier.setType(aVar.f570as);
                        aVar.m72094a(constraintLayout.generateDefaultLayoutParams());
                    }
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                    aVar.m72094a(layoutParams);
                    childAt.setLayoutParams(layoutParams);
                    childAt.setVisibility(aVar.f535K);
                    if (Build.VERSION.SDK_INT >= 17) {
                        childAt.setAlpha(aVar.f546V);
                        childAt.setRotation(aVar.f549Y);
                        childAt.setRotationX(aVar.f550Z);
                        childAt.setRotationY(aVar.f552aa);
                        childAt.setScaleX(aVar.f553ab);
                        childAt.setScaleY(aVar.f554ac);
                        if (!Float.isNaN(aVar.f555ad)) {
                            childAt.setPivotX(aVar.f555ad);
                        }
                        if (!Float.isNaN(aVar.f556ae)) {
                            childAt.setPivotY(aVar.f556ae);
                        }
                        childAt.setTranslationX(aVar.f557af);
                        childAt.setTranslationY(aVar.f558ag);
                        if (Build.VERSION.SDK_INT >= 21) {
                            childAt.setTranslationZ(aVar.f559ah);
                            if (aVar.f547W) {
                                childAt.setElevation(aVar.f548X);
                            }
                        }
                    }
                }
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            C0269a aVar2 = this.f523B.get(num);
            if (aVar2.f571at != -1 && aVar2.f571at == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                barrier2.setReferencedIds(aVar2.f572au);
                barrier2.setType(aVar2.f570as);
                ConstraintLayout.LayoutParams a = constraintLayout.generateDefaultLayoutParams();
                aVar2.m72094a(a);
                constraintLayout.addView(barrier2, a);
            }
            if (aVar2.f551a) {
                Guideline guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.LayoutParams a2 = constraintLayout.generateDefaultLayoutParams();
                aVar2.m72094a(a2);
                constraintLayout.addView(guideline, a2);
            }
        }
    }

    /* renamed from: a */
    public void m72165a(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        if (i4 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        } else if (i7 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        } else if (f <= 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        } else if (i3 == 1 || i3 == 2) {
            m72166a(i, 1, i2, i3, i4);
            m72166a(i, 2, i5, i6, i7);
            this.f523B.get(Integer.valueOf(i)).f592v = f;
        } else if (i3 == 6 || i3 == 7) {
            m72166a(i, 6, i2, i3, i4);
            m72166a(i, 7, i5, i6, i7);
            this.f523B.get(Integer.valueOf(i)).f592v = f;
        } else {
            m72166a(i, 3, i2, i3, i4);
            m72166a(i, 4, i5, i6, i7);
            this.f523B.get(Integer.valueOf(i)).f593w = f;
        }
    }

    /* renamed from: b */
    public void m72147b(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        m72166a(i, 1, i2, i3, i4);
        m72166a(i, 2, i5, i6, i7);
        this.f523B.get(Integer.valueOf(i)).f592v = f;
    }

    /* renamed from: c */
    public void m72139c(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        m72166a(i, 6, i2, i3, i4);
        m72166a(i, 7, i5, i6, i7);
        this.f523B.get(Integer.valueOf(i)).f592v = f;
    }

    /* renamed from: d */
    public void m72132d(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        m72166a(i, 3, i2, i3, i4);
        m72166a(i, 4, i5, i6, i7);
        this.f523B.get(Integer.valueOf(i)).f593w = f;
    }

    /* renamed from: a */
    public void m72164a(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        } else if (fArr == null || fArr.length == iArr.length) {
            if (fArr != null) {
                m72131e(iArr[0]).f542R = fArr[0];
            }
            m72131e(iArr[0]).f545U = i5;
            m72166a(iArr[0], 3, i, i2, 0);
            for (int i6 = 1; i6 < iArr.length; i6++) {
                int i7 = iArr[i6];
                int i8 = i6 - 1;
                m72166a(iArr[i6], 3, iArr[i8], 4, 0);
                m72166a(iArr[i8], 4, iArr[i6], 3, 0);
                if (fArr != null) {
                    m72131e(iArr[i6]).f542R = fArr[i6];
                }
            }
            m72166a(iArr[iArr.length - 1], 4, i3, i4, 0);
        } else {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
    }

    /* renamed from: b */
    public void m72146b(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        m72163a(i, i2, i3, i4, iArr, fArr, i5, 1, 2);
    }

    /* renamed from: c */
    public void m72138c(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        m72163a(i, i2, i3, i4, iArr, fArr, i5, 6, 7);
    }

    /* renamed from: a */
    private void m72163a(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5, int i6, int i7) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        } else if (fArr == null || fArr.length == iArr.length) {
            if (fArr != null) {
                m72131e(iArr[0]).f543S = fArr[0];
            }
            m72131e(iArr[0]).f544T = i5;
            m72166a(iArr[0], i6, i, i2, -1);
            for (int i8 = 1; i8 < iArr.length; i8++) {
                int i9 = iArr[i8];
                int i10 = i8 - 1;
                m72166a(iArr[i8], i6, iArr[i10], i7, -1);
                m72166a(iArr[i10], i7, iArr[i8], i6, -1);
                if (fArr != null) {
                    m72131e(iArr[i8]).f543S = fArr[i8];
                }
            }
            m72166a(iArr[iArr.length - 1], i7, i3, i4, -1);
        } else {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
    }

    /* renamed from: a */
    public void m72166a(int i, int i2, int i3, int i4, int i5) {
        if (!this.f523B.containsKey(Integer.valueOf(i))) {
            this.f523B.put(Integer.valueOf(i), new C0269a());
        }
        C0269a aVar = this.f523B.get(Integer.valueOf(i));
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    aVar.f579i = i3;
                    aVar.f580j = -1;
                } else if (i4 == 2) {
                    aVar.f580j = i3;
                    aVar.f579i = -1;
                } else {
                    throw new IllegalArgumentException("Left to " + m72127f(i4) + " undefined");
                }
                aVar.f529E = i5;
                return;
            case 2:
                if (i4 == 1) {
                    aVar.f581k = i3;
                    aVar.f582l = -1;
                } else if (i4 == 2) {
                    aVar.f582l = i3;
                    aVar.f581k = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m72127f(i4) + " undefined");
                }
                aVar.f530F = i5;
                return;
            case 3:
                if (i4 == 3) {
                    aVar.f583m = i3;
                    aVar.f584n = -1;
                    aVar.f587q = -1;
                } else if (i4 == 4) {
                    aVar.f584n = i3;
                    aVar.f583m = -1;
                    aVar.f587q = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m72127f(i4) + " undefined");
                }
                aVar.f531G = i5;
                return;
            case 4:
                if (i4 == 4) {
                    aVar.f586p = i3;
                    aVar.f585o = -1;
                    aVar.f587q = -1;
                } else if (i4 == 3) {
                    aVar.f585o = i3;
                    aVar.f586p = -1;
                    aVar.f587q = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m72127f(i4) + " undefined");
                }
                aVar.f532H = i5;
                return;
            case 5:
                if (i4 == 5) {
                    aVar.f587q = i3;
                    aVar.f586p = -1;
                    aVar.f585o = -1;
                    aVar.f583m = -1;
                    aVar.f584n = -1;
                    return;
                }
                throw new IllegalArgumentException("right to " + m72127f(i4) + " undefined");
            case 6:
                if (i4 == 6) {
                    aVar.f589s = i3;
                    aVar.f588r = -1;
                } else if (i4 == 7) {
                    aVar.f588r = i3;
                    aVar.f589s = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m72127f(i4) + " undefined");
                }
                aVar.f534J = i5;
                return;
            case 7:
                if (i4 == 7) {
                    aVar.f591u = i3;
                    aVar.f590t = -1;
                } else if (i4 == 6) {
                    aVar.f590t = i3;
                    aVar.f591u = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m72127f(i4) + " undefined");
                }
                aVar.f533I = i5;
                return;
            default:
                throw new IllegalArgumentException(m72127f(i2) + " to " + m72127f(i4) + " unknown");
        }
    }

    /* renamed from: a */
    public void m72167a(int i, int i2, int i3, int i4) {
        if (!this.f523B.containsKey(Integer.valueOf(i))) {
            this.f523B.put(Integer.valueOf(i), new C0269a());
        }
        C0269a aVar = this.f523B.get(Integer.valueOf(i));
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    aVar.f579i = i3;
                    aVar.f580j = -1;
                    return;
                } else if (i4 == 2) {
                    aVar.f580j = i3;
                    aVar.f579i = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + m72127f(i4) + " undefined");
                }
            case 2:
                if (i4 == 1) {
                    aVar.f581k = i3;
                    aVar.f582l = -1;
                    return;
                } else if (i4 == 2) {
                    aVar.f582l = i3;
                    aVar.f581k = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m72127f(i4) + " undefined");
                }
            case 3:
                if (i4 == 3) {
                    aVar.f583m = i3;
                    aVar.f584n = -1;
                    aVar.f587q = -1;
                    return;
                } else if (i4 == 4) {
                    aVar.f584n = i3;
                    aVar.f583m = -1;
                    aVar.f587q = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m72127f(i4) + " undefined");
                }
            case 4:
                if (i4 == 4) {
                    aVar.f586p = i3;
                    aVar.f585o = -1;
                    aVar.f587q = -1;
                    return;
                } else if (i4 == 3) {
                    aVar.f585o = i3;
                    aVar.f586p = -1;
                    aVar.f587q = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m72127f(i4) + " undefined");
                }
            case 5:
                if (i4 == 5) {
                    aVar.f587q = i3;
                    aVar.f586p = -1;
                    aVar.f585o = -1;
                    aVar.f583m = -1;
                    aVar.f584n = -1;
                    return;
                }
                throw new IllegalArgumentException("right to " + m72127f(i4) + " undefined");
            case 6:
                if (i4 == 6) {
                    aVar.f589s = i3;
                    aVar.f588r = -1;
                    return;
                } else if (i4 == 7) {
                    aVar.f588r = i3;
                    aVar.f589s = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m72127f(i4) + " undefined");
                }
            case 7:
                if (i4 == 7) {
                    aVar.f591u = i3;
                    aVar.f590t = -1;
                    return;
                } else if (i4 == 6) {
                    aVar.f590t = i3;
                    aVar.f591u = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m72127f(i4) + " undefined");
                }
            default:
                throw new IllegalArgumentException(m72127f(i2) + " to " + m72127f(i4) + " unknown");
        }
    }

    /* renamed from: a */
    public void m72170a(int i, int i2) {
        if (i2 == 0) {
            m72165a(i, 0, 1, 0, 0, 2, 0, 0.5f);
        } else {
            m72165a(i, i2, 2, 0, i2, 1, 0, 0.5f);
        }
    }

    /* renamed from: b */
    public void m72149b(int i, int i2) {
        if (i2 == 0) {
            m72165a(i, 0, 6, 0, 0, 7, 0, 0.5f);
        } else {
            m72165a(i, i2, 7, 0, i2, 6, 0, 0.5f);
        }
    }

    /* renamed from: c */
    public void m72141c(int i, int i2) {
        if (i2 == 0) {
            m72165a(i, 0, 3, 0, 0, 4, 0, 0.5f);
        } else {
            m72165a(i, i2, 4, 0, i2, 3, 0, 0.5f);
        }
    }

    /* renamed from: a */
    public void m72173a(int i) {
        this.f523B.remove(Integer.valueOf(i));
    }

    /* renamed from: d */
    public void m72134d(int i, int i2) {
        if (this.f523B.containsKey(Integer.valueOf(i))) {
            C0269a aVar = this.f523B.get(Integer.valueOf(i));
            switch (i2) {
                case 1:
                    aVar.f580j = -1;
                    aVar.f579i = -1;
                    aVar.f529E = -1;
                    aVar.f536L = -1;
                    return;
                case 2:
                    aVar.f582l = -1;
                    aVar.f581k = -1;
                    aVar.f530F = -1;
                    aVar.f538N = -1;
                    return;
                case 3:
                    aVar.f584n = -1;
                    aVar.f583m = -1;
                    aVar.f531G = -1;
                    aVar.f537M = -1;
                    return;
                case 4:
                    aVar.f585o = -1;
                    aVar.f586p = -1;
                    aVar.f532H = -1;
                    aVar.f539O = -1;
                    return;
                case 5:
                    aVar.f587q = -1;
                    return;
                case 6:
                    aVar.f588r = -1;
                    aVar.f589s = -1;
                    aVar.f534J = -1;
                    aVar.f541Q = -1;
                    return;
                case 7:
                    aVar.f590t = -1;
                    aVar.f591u = -1;
                    aVar.f533I = -1;
                    aVar.f540P = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    /* renamed from: a */
    public void m72169a(int i, int i2, int i3) {
        C0269a e = m72131e(i);
        switch (i2) {
            case 1:
                e.f529E = i3;
                return;
            case 2:
                e.f530F = i3;
                return;
            case 3:
                e.f531G = i3;
                return;
            case 4:
                e.f532H = i3;
                return;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                e.f534J = i3;
                return;
            case 7:
                e.f533I = i3;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    /* renamed from: b */
    public void m72148b(int i, int i2, int i3) {
        C0269a e = m72131e(i);
        switch (i2) {
            case 1:
                e.f536L = i3;
                return;
            case 2:
                e.f538N = i3;
                return;
            case 3:
                e.f537M = i3;
                return;
            case 4:
                e.f539O = i3;
                return;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                e.f541Q = i3;
                return;
            case 7:
                e.f540P = i3;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    /* renamed from: a */
    public void m72172a(int i, float f) {
        m72131e(i).f592v = f;
    }

    /* renamed from: b */
    public void m72151b(int i, float f) {
        m72131e(i).f593w = f;
    }

    /* renamed from: a */
    public void m72161a(int i, String str) {
        m72131e(i).f594x = str;
    }

    /* renamed from: e */
    public void m72129e(int i, int i2) {
        m72131e(i).f535K = i2;
    }

    /* renamed from: c */
    public void m72142c(int i, float f) {
        m72131e(i).f546V = f;
    }

    /* renamed from: b */
    public boolean m72152b(int i) {
        return m72131e(i).f547W;
    }

    /* renamed from: a */
    public void m72160a(int i, boolean z) {
        m72131e(i).f547W = z;
    }

    /* renamed from: d */
    public void m72135d(int i, float f) {
        m72131e(i).f548X = f;
        m72131e(i).f547W = true;
    }

    /* renamed from: e */
    public void m72130e(int i, float f) {
        m72131e(i).f549Y = f;
    }

    /* renamed from: f */
    public void m72126f(int i, float f) {
        m72131e(i).f550Z = f;
    }

    /* renamed from: g */
    public void m72124g(int i, float f) {
        m72131e(i).f552aa = f;
    }

    /* renamed from: h */
    public void m72122h(int i, float f) {
        m72131e(i).f553ab = f;
    }

    /* renamed from: i */
    public void m72120i(int i, float f) {
        m72131e(i).f554ac = f;
    }

    /* renamed from: j */
    public void m72118j(int i, float f) {
        m72131e(i).f555ad = f;
    }

    /* renamed from: k */
    public void m72116k(int i, float f) {
        m72131e(i).f556ae = f;
    }

    /* renamed from: a */
    public void m72171a(int i, float f, float f2) {
        C0269a e = m72131e(i);
        e.f556ae = f2;
        e.f555ad = f;
    }

    /* renamed from: l */
    public void m72114l(int i, float f) {
        m72131e(i).f557af = f;
    }

    /* renamed from: m */
    public void m72112m(int i, float f) {
        m72131e(i).f558ag = f;
    }

    /* renamed from: b */
    public void m72150b(int i, float f, float f2) {
        C0269a e = m72131e(i);
        e.f557af = f;
        e.f558ag = f2;
    }

    /* renamed from: n */
    public void m72110n(int i, float f) {
        m72131e(i).f559ah = f;
    }

    /* renamed from: f */
    public void m72125f(int i, int i2) {
        m72131e(i).f574c = i2;
    }

    /* renamed from: g */
    public void m72123g(int i, int i2) {
        m72131e(i).f573b = i2;
    }

    /* renamed from: a */
    public void m72168a(int i, int i2, int i3, float f) {
        C0269a e = m72131e(i);
        e.f595y = i2;
        e.f596z = i3;
        e.f525A = f;
    }

    /* renamed from: h */
    public void m72121h(int i, int i2) {
        m72131e(i).f565an = i2;
    }

    /* renamed from: i */
    public void m72119i(int i, int i2) {
        m72131e(i).f564am = i2;
    }

    /* renamed from: j */
    public void m72117j(int i, int i2) {
        m72131e(i).f567ap = i2;
    }

    /* renamed from: k */
    public void m72115k(int i, int i2) {
        m72131e(i).f566ao = i2;
    }

    /* renamed from: o */
    public void m72108o(int i, float f) {
        m72131e(i).f568aq = f;
    }

    /* renamed from: p */
    public void m72106p(int i, float f) {
        m72131e(i).f569ar = f;
    }

    /* renamed from: l */
    public void m72113l(int i, int i2) {
        m72131e(i).f563al = i2;
    }

    /* renamed from: m */
    public void m72111m(int i, int i2) {
        m72131e(i).f562ak = i2;
    }

    /* renamed from: q */
    public void m72104q(int i, float f) {
        m72131e(i).f543S = f;
    }

    /* renamed from: r */
    public void m72102r(int i, float f) {
        m72131e(i).f542R = f;
    }

    /* renamed from: n */
    public void m72109n(int i, int i2) {
        m72131e(i).f544T = i2;
    }

    /* renamed from: o */
    public void m72107o(int i, int i2) {
        m72131e(i).f545U = i2;
    }

    /* renamed from: c */
    public void m72140c(int i, int i2, int i3) {
        m72166a(i, 1, i2, i2 == 0 ? 1 : 2, 0);
        m72166a(i, 2, i3, i3 == 0 ? 2 : 1, 0);
        if (i2 != 0) {
            m72166a(i2, 2, i, 1, 0);
        }
        if (i3 != 0) {
            m72166a(i3, 1, i, 2, 0);
        }
    }

    /* renamed from: d */
    public void m72133d(int i, int i2, int i3) {
        m72166a(i, 6, i2, i2 == 0 ? 6 : 7, 0);
        m72166a(i, 7, i3, i3 == 0 ? 7 : 6, 0);
        if (i2 != 0) {
            m72166a(i2, 7, i, 6, 0);
        }
        if (i3 != 0) {
            m72166a(i3, 6, i, 7, 0);
        }
    }

    /* renamed from: e */
    public void m72128e(int i, int i2, int i3) {
        m72166a(i, 3, i2, i2 == 0 ? 3 : 4, 0);
        m72166a(i, 4, i3, i3 == 0 ? 4 : 3, 0);
        if (i2 != 0) {
            m72166a(i2, 4, i, 3, 0);
        }
        if (i2 != 0) {
            m72166a(i3, 3, i, 4, 0);
        }
    }

    /* renamed from: c */
    public void m72143c(int i) {
        if (this.f523B.containsKey(Integer.valueOf(i))) {
            C0269a aVar = this.f523B.get(Integer.valueOf(i));
            int i2 = aVar.f584n;
            int i3 = aVar.f585o;
            if (!(i2 == -1 && i3 == -1)) {
                if (i2 != -1 && i3 != -1) {
                    m72166a(i2, 4, i3, 3, 0);
                    m72166a(i3, 3, i2, 4, 0);
                } else if (!(i2 == -1 && i3 == -1)) {
                    if (aVar.f586p != -1) {
                        m72166a(i2, 4, aVar.f586p, 4, 0);
                    } else if (aVar.f583m != -1) {
                        m72166a(i3, 3, aVar.f583m, 3, 0);
                    }
                }
            }
        }
        m72134d(i, 3);
        m72134d(i, 4);
    }

    /* renamed from: d */
    public void m72136d(int i) {
        if (this.f523B.containsKey(Integer.valueOf(i))) {
            C0269a aVar = this.f523B.get(Integer.valueOf(i));
            int i2 = aVar.f580j;
            int i3 = aVar.f581k;
            if (i2 == -1 && i3 == -1) {
                int i4 = aVar.f588r;
                int i5 = aVar.f590t;
                if (!(i4 == -1 && i5 == -1)) {
                    if (i4 != -1 && i5 != -1) {
                        m72166a(i4, 7, i5, 6, 0);
                        m72166a(i5, 6, i2, 7, 0);
                    } else if (!(i2 == -1 && i5 == -1)) {
                        if (aVar.f582l != -1) {
                            m72166a(i2, 7, aVar.f582l, 7, 0);
                        } else if (aVar.f579i != -1) {
                            m72166a(i5, 6, aVar.f579i, 6, 0);
                        }
                    }
                }
                m72134d(i, 6);
                m72134d(i, 7);
                return;
            }
            if (i2 != -1 && i3 != -1) {
                m72166a(i2, 2, i3, 1, 0);
                m72166a(i3, 1, i2, 2, 0);
            } else if (!(i2 == -1 && i3 == -1)) {
                if (aVar.f582l != -1) {
                    m72166a(i2, 2, aVar.f582l, 2, 0);
                } else if (aVar.f579i != -1) {
                    m72166a(i3, 1, aVar.f579i, 1, 0);
                }
            }
            m72134d(i, 1);
            m72134d(i, 2);
        }
    }

    /* renamed from: p */
    public void m72105p(int i, int i2) {
        C0269a e = m72131e(i);
        e.f551a = true;
        e.f528D = i2;
    }

    /* renamed from: a */
    public void m72162a(int i, int i2, int... iArr) {
        C0269a e = m72131e(i);
        e.f571at = 1;
        e.f570as = i2;
        e.f551a = false;
        e.f572au = iArr;
    }

    /* renamed from: q */
    public void m72103q(int i, int i2) {
        m72131e(i).f576f = i2;
        m72131e(i).f577g = -1;
        m72131e(i).f578h = -1.0f;
    }

    /* renamed from: r */
    public void m72101r(int i, int i2) {
        m72131e(i).f577g = i2;
        m72131e(i).f576f = -1;
        m72131e(i).f578h = -1.0f;
    }

    /* renamed from: s */
    public void m72100s(int i, float f) {
        m72131e(i).f578h = f;
        m72131e(i).f577g = -1;
        m72131e(i).f576f = -1;
    }

    /* renamed from: e */
    private C0269a m72131e(int i) {
        if (!this.f523B.containsKey(Integer.valueOf(i))) {
            this.f523B.put(Integer.valueOf(i), new C0269a());
        }
        return this.f523B.get(Integer.valueOf(i));
    }

    /* renamed from: b */
    public void m72145b(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    C0269a a = m72158a(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        a.f551a = true;
                    }
                    this.f523B.put(Integer.valueOf(a.f575d), a);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private static int m72157a(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* renamed from: a */
    private C0269a m72158a(Context context, AttributeSet attributeSet) {
        C0269a aVar = new C0269a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0264R.styleable.ConstraintSet);
        m72154a(aVar, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    /* renamed from: a */
    private void m72154a(C0269a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            int i2 = f432C.get(index);
            switch (i2) {
                case 1:
                    aVar.f587q = m72157a(typedArray, index, aVar.f587q);
                    break;
                case 2:
                    aVar.f532H = typedArray.getDimensionPixelSize(index, aVar.f532H);
                    break;
                case 3:
                    aVar.f586p = m72157a(typedArray, index, aVar.f586p);
                    break;
                case 4:
                    aVar.f585o = m72157a(typedArray, index, aVar.f585o);
                    break;
                case 5:
                    aVar.f594x = typedArray.getString(index);
                    break;
                case 6:
                    aVar.f526B = typedArray.getDimensionPixelOffset(index, aVar.f526B);
                    break;
                case 7:
                    aVar.f527C = typedArray.getDimensionPixelOffset(index, aVar.f527C);
                    break;
                case 8:
                    aVar.f533I = typedArray.getDimensionPixelSize(index, aVar.f533I);
                    break;
                case 9:
                    aVar.f591u = m72157a(typedArray, index, aVar.f591u);
                    break;
                case 10:
                    aVar.f590t = m72157a(typedArray, index, aVar.f590t);
                    break;
                case 11:
                    aVar.f539O = typedArray.getDimensionPixelSize(index, aVar.f539O);
                    break;
                case 12:
                    aVar.f540P = typedArray.getDimensionPixelSize(index, aVar.f540P);
                    break;
                case 13:
                    aVar.f536L = typedArray.getDimensionPixelSize(index, aVar.f536L);
                    break;
                case 14:
                    aVar.f538N = typedArray.getDimensionPixelSize(index, aVar.f538N);
                    break;
                case 15:
                    aVar.f541Q = typedArray.getDimensionPixelSize(index, aVar.f541Q);
                    break;
                case 16:
                    aVar.f537M = typedArray.getDimensionPixelSize(index, aVar.f537M);
                    break;
                case 17:
                    aVar.f576f = typedArray.getDimensionPixelOffset(index, aVar.f576f);
                    break;
                case 18:
                    aVar.f577g = typedArray.getDimensionPixelOffset(index, aVar.f577g);
                    break;
                case 19:
                    aVar.f578h = typedArray.getFloat(index, aVar.f578h);
                    break;
                case 20:
                    aVar.f592v = typedArray.getFloat(index, aVar.f592v);
                    break;
                case 21:
                    aVar.f574c = typedArray.getLayoutDimension(index, aVar.f574c);
                    break;
                case 22:
                    aVar.f535K = typedArray.getInt(index, aVar.f535K);
                    aVar.f535K = f522z[aVar.f535K];
                    break;
                case 23:
                    aVar.f573b = typedArray.getLayoutDimension(index, aVar.f573b);
                    break;
                case 24:
                    aVar.f529E = typedArray.getDimensionPixelSize(index, aVar.f529E);
                    break;
                case 25:
                    aVar.f579i = m72157a(typedArray, index, aVar.f579i);
                    break;
                case 26:
                    aVar.f580j = m72157a(typedArray, index, aVar.f580j);
                    break;
                case 27:
                    aVar.f528D = typedArray.getInt(index, aVar.f528D);
                    break;
                case 28:
                    aVar.f530F = typedArray.getDimensionPixelSize(index, aVar.f530F);
                    break;
                case 29:
                    aVar.f581k = m72157a(typedArray, index, aVar.f581k);
                    break;
                case 30:
                    aVar.f582l = m72157a(typedArray, index, aVar.f582l);
                    break;
                case 31:
                    aVar.f534J = typedArray.getDimensionPixelSize(index, aVar.f534J);
                    break;
                case 32:
                    aVar.f588r = m72157a(typedArray, index, aVar.f588r);
                    break;
                case 33:
                    aVar.f589s = m72157a(typedArray, index, aVar.f589s);
                    break;
                case 34:
                    aVar.f531G = typedArray.getDimensionPixelSize(index, aVar.f531G);
                    break;
                case 35:
                    aVar.f584n = m72157a(typedArray, index, aVar.f584n);
                    break;
                case 36:
                    aVar.f583m = m72157a(typedArray, index, aVar.f583m);
                    break;
                case 37:
                    aVar.f593w = typedArray.getFloat(index, aVar.f593w);
                    break;
                case 38:
                    aVar.f575d = typedArray.getResourceId(index, aVar.f575d);
                    break;
                case 39:
                    aVar.f543S = typedArray.getFloat(index, aVar.f543S);
                    break;
                case 40:
                    aVar.f542R = typedArray.getFloat(index, aVar.f542R);
                    break;
                case 41:
                    aVar.f544T = typedArray.getInt(index, aVar.f544T);
                    break;
                case 42:
                    aVar.f545U = typedArray.getInt(index, aVar.f545U);
                    break;
                case 43:
                    aVar.f546V = typedArray.getFloat(index, aVar.f546V);
                    break;
                case 44:
                    aVar.f547W = true;
                    aVar.f548X = typedArray.getDimension(index, aVar.f548X);
                    break;
                case 45:
                    aVar.f550Z = typedArray.getFloat(index, aVar.f550Z);
                    break;
                case 46:
                    aVar.f552aa = typedArray.getFloat(index, aVar.f552aa);
                    break;
                case 47:
                    aVar.f553ab = typedArray.getFloat(index, aVar.f553ab);
                    break;
                case 48:
                    aVar.f554ac = typedArray.getFloat(index, aVar.f554ac);
                    break;
                case 49:
                    aVar.f555ad = typedArray.getFloat(index, aVar.f555ad);
                    break;
                case 50:
                    aVar.f556ae = typedArray.getFloat(index, aVar.f556ae);
                    break;
                case 51:
                    aVar.f557af = typedArray.getDimension(index, aVar.f557af);
                    break;
                case 52:
                    aVar.f558ag = typedArray.getDimension(index, aVar.f558ag);
                    break;
                case 53:
                    aVar.f559ah = typedArray.getDimension(index, aVar.f559ah);
                    break;
                default:
                    switch (i2) {
                        case 60:
                            aVar.f549Y = typedArray.getFloat(index, aVar.f549Y);
                            continue;
                        case 61:
                            aVar.f595y = m72157a(typedArray, index, aVar.f595y);
                            continue;
                        case 62:
                            aVar.f596z = typedArray.getDimensionPixelSize(index, aVar.f596z);
                            continue;
                        case 63:
                            aVar.f525A = typedArray.getFloat(index, aVar.f525A);
                            continue;
                        case 64:
                            Log.w(f520x, "unused attribute 0x" + Integer.toHexString(index) + "   " + f432C.get(index));
                            continue;
                        default:
                            Log.w(f520x, "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f432C.get(index));
                            continue;
                    }
            }
        }
    }
}
