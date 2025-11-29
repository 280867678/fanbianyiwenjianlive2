package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.C0312R;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.constraintlayout.widget.a */
/* loaded from: classes.dex */
public class ConstraintSet {

    /* renamed from: A */
    private static final int f2496A = 1;

    /* renamed from: D */
    private static final int f2498D = 1;

    /* renamed from: E */
    private static final int f2499E = 2;

    /* renamed from: F */
    private static final int f2500F = 3;

    /* renamed from: G */
    private static final int f2501G = 4;

    /* renamed from: H */
    private static final int f2502H = 5;

    /* renamed from: I */
    private static final int f2503I = 6;

    /* renamed from: J */
    private static final int f2504J = 7;

    /* renamed from: K */
    private static final int f2505K = 8;

    /* renamed from: L */
    private static final int f2506L = 9;

    /* renamed from: M */
    private static final int f2507M = 10;

    /* renamed from: N */
    private static final int f2508N = 11;

    /* renamed from: O */
    private static final int f2509O = 12;

    /* renamed from: P */
    private static final int f2510P = 13;

    /* renamed from: Q */
    private static final int f2511Q = 14;

    /* renamed from: R */
    private static final int f2512R = 15;

    /* renamed from: S */
    private static final int f2513S = 16;

    /* renamed from: T */
    private static final int f2514T = 17;

    /* renamed from: U */
    private static final int f2515U = 18;

    /* renamed from: V */
    private static final int f2516V = 19;

    /* renamed from: W */
    private static final int f2517W = 20;

    /* renamed from: X */
    private static final int f2518X = 21;

    /* renamed from: Y */
    private static final int f2519Y = 22;

    /* renamed from: Z */
    private static final int f2520Z = 23;

    /* renamed from: a */
    public static final int f2521a = -1;

    /* renamed from: aA */
    private static final int f2522aA = 50;

    /* renamed from: aB */
    private static final int f2523aB = 51;

    /* renamed from: aC */
    private static final int f2524aC = 52;

    /* renamed from: aD */
    private static final int f2525aD = 53;

    /* renamed from: aE */
    private static final int f2526aE = 54;

    /* renamed from: aF */
    private static final int f2527aF = 55;

    /* renamed from: aG */
    private static final int f2528aG = 56;

    /* renamed from: aH */
    private static final int f2529aH = 57;

    /* renamed from: aI */
    private static final int f2530aI = 58;

    /* renamed from: aJ */
    private static final int f2531aJ = 59;

    /* renamed from: aK */
    private static final int f2532aK = 60;

    /* renamed from: aL */
    private static final int f2533aL = 61;

    /* renamed from: aM */
    private static final int f2534aM = 62;

    /* renamed from: aN */
    private static final int f2535aN = 63;

    /* renamed from: aO */
    private static final int f2536aO = 69;

    /* renamed from: aP */
    private static final int f2537aP = 70;

    /* renamed from: aQ */
    private static final int f2538aQ = 71;

    /* renamed from: aR */
    private static final int f2539aR = 72;

    /* renamed from: aS */
    private static final int f2540aS = 73;

    /* renamed from: aT */
    private static final int f2541aT = 74;

    /* renamed from: aU */
    private static final int f2542aU = 75;

    /* renamed from: aa */
    private static final int f2543aa = 24;

    /* renamed from: ab */
    private static final int f2544ab = 25;

    /* renamed from: ac */
    private static final int f2545ac = 26;

    /* renamed from: ad */
    private static final int f2546ad = 27;

    /* renamed from: ae */
    private static final int f2547ae = 28;

    /* renamed from: af */
    private static final int f2548af = 29;

    /* renamed from: ag */
    private static final int f2549ag = 30;

    /* renamed from: ah */
    private static final int f2550ah = 31;

    /* renamed from: ai */
    private static final int f2551ai = 32;

    /* renamed from: aj */
    private static final int f2552aj = 33;

    /* renamed from: ak */
    private static final int f2553ak = 34;

    /* renamed from: al */
    private static final int f2554al = 35;

    /* renamed from: am */
    private static final int f2555am = 36;

    /* renamed from: an */
    private static final int f2556an = 37;

    /* renamed from: ao */
    private static final int f2557ao = 38;

    /* renamed from: ap */
    private static final int f2558ap = 39;

    /* renamed from: aq */
    private static final int f2559aq = 40;

    /* renamed from: ar */
    private static final int f2560ar = 41;

    /* renamed from: as */
    private static final int f2561as = 42;

    /* renamed from: at */
    private static final int f2562at = 43;

    /* renamed from: au */
    private static final int f2563au = 44;

    /* renamed from: av */
    private static final int f2564av = 45;

    /* renamed from: aw */
    private static final int f2565aw = 46;

    /* renamed from: ax */
    private static final int f2566ax = 47;

    /* renamed from: ay */
    private static final int f2567ay = 48;

    /* renamed from: az */
    private static final int f2568az = 49;

    /* renamed from: b */
    public static final int f2569b = 0;

    /* renamed from: c */
    public static final int f2570c = -2;

    /* renamed from: d */
    public static final int f2571d = 1;

    /* renamed from: e */
    public static final int f2572e = 0;

    /* renamed from: f */
    public static final int f2573f = 0;

    /* renamed from: g */
    public static final int f2574g = 0;

    /* renamed from: h */
    public static final int f2575h = 1;

    /* renamed from: i */
    public static final int f2576i = 0;

    /* renamed from: j */
    public static final int f2577j = 1;

    /* renamed from: k */
    public static final int f2578k = 0;

    /* renamed from: l */
    public static final int f2579l = 4;

    /* renamed from: m */
    public static final int f2580m = 8;

    /* renamed from: n */
    public static final int f2581n = 1;

    /* renamed from: o */
    public static final int f2582o = 2;

    /* renamed from: p */
    public static final int f2583p = 3;

    /* renamed from: q */
    public static final int f2584q = 4;

    /* renamed from: r */
    public static final int f2585r = 5;

    /* renamed from: s */
    public static final int f2586s = 6;

    /* renamed from: t */
    public static final int f2587t = 7;

    /* renamed from: u */
    public static final int f2588u = 0;

    /* renamed from: v */
    public static final int f2589v = 1;

    /* renamed from: w */
    public static final int f2590w = 2;

    /* renamed from: x */
    private static final String f2591x = "ConstraintSet";

    /* renamed from: y */
    private static final boolean f2592y = false;

    /* renamed from: B */
    private HashMap<Integer, C0315a> f2594B = new HashMap<>();

    /* renamed from: z */
    private static final int[] f2593z = {0, 4, 8};

    /* renamed from: C */
    private static SparseIntArray f2497C = new SparseIntArray();

    /* renamed from: g */
    private String m36641g(int i) {
        switch (i) {
            case 1:
                return TtmlNode.f17429I;
            case 2:
                return TtmlNode.f17431K;
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return TtmlNode.f17432L;
            case 7:
                return TtmlNode.f17433M;
            default:
                return "undefined";
        }
    }

    /* renamed from: s */
    public void m36615s(int i, int i2) {
    }

    static {
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintLeft_toLeftOf, 25);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintLeft_toRightOf, 26);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintRight_toLeftOf, 29);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintRight_toRightOf, 30);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintTop_toTopOf, 36);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintTop_toBottomOf, 35);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintBottom_toTopOf, 4);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintBottom_toBottomOf, 3);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintBaseline_toBaselineOf, 1);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_editor_absoluteX, 6);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_editor_absoluteY, 7);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintGuide_begin, 17);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintGuide_end, 18);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintGuide_percent, 19);
        f2497C.append(C0312R.styleable.ConstraintSet_android_orientation, 27);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintStart_toEndOf, 32);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintStart_toStartOf, 33);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintEnd_toStartOf, 10);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintEnd_toEndOf, 9);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_goneMarginLeft, 13);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_goneMarginTop, 16);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_goneMarginRight, 14);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_goneMarginBottom, 11);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_goneMarginStart, 15);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_goneMarginEnd, 12);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintVertical_weight, 40);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintHorizontal_weight, 39);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintHorizontal_chainStyle, 41);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintVertical_chainStyle, 42);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintHorizontal_bias, 20);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintVertical_bias, 37);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintDimensionRatio, 5);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintLeft_creator, 75);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintTop_creator, 75);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintRight_creator, 75);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintBottom_creator, 75);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintBaseline_creator, 75);
        f2497C.append(C0312R.styleable.ConstraintSet_android_layout_marginLeft, 24);
        f2497C.append(C0312R.styleable.ConstraintSet_android_layout_marginRight, 28);
        f2497C.append(C0312R.styleable.ConstraintSet_android_layout_marginStart, 31);
        f2497C.append(C0312R.styleable.ConstraintSet_android_layout_marginEnd, 8);
        f2497C.append(C0312R.styleable.ConstraintSet_android_layout_marginTop, 34);
        f2497C.append(C0312R.styleable.ConstraintSet_android_layout_marginBottom, 2);
        f2497C.append(C0312R.styleable.ConstraintSet_android_layout_width, 23);
        f2497C.append(C0312R.styleable.ConstraintSet_android_layout_height, 21);
        f2497C.append(C0312R.styleable.ConstraintSet_android_visibility, 22);
        f2497C.append(C0312R.styleable.ConstraintSet_android_alpha, 43);
        f2497C.append(C0312R.styleable.ConstraintSet_android_elevation, 44);
        f2497C.append(C0312R.styleable.ConstraintSet_android_rotationX, 45);
        f2497C.append(C0312R.styleable.ConstraintSet_android_rotationY, 46);
        f2497C.append(C0312R.styleable.ConstraintSet_android_rotation, 60);
        f2497C.append(C0312R.styleable.ConstraintSet_android_scaleX, 47);
        f2497C.append(C0312R.styleable.ConstraintSet_android_scaleY, 48);
        f2497C.append(C0312R.styleable.ConstraintSet_android_transformPivotX, 49);
        f2497C.append(C0312R.styleable.ConstraintSet_android_transformPivotY, 50);
        f2497C.append(C0312R.styleable.ConstraintSet_android_translationX, 51);
        f2497C.append(C0312R.styleable.ConstraintSet_android_translationY, 52);
        f2497C.append(C0312R.styleable.ConstraintSet_android_translationZ, 53);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintWidth_default, 54);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintHeight_default, 55);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintWidth_max, 56);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintHeight_max, 57);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintWidth_min, 58);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintHeight_min, 59);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintCircle, 61);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintCircleRadius, 62);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintCircleAngle, 63);
        f2497C.append(C0312R.styleable.ConstraintSet_android_id, 38);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintWidth_percent, 69);
        f2497C.append(C0312R.styleable.ConstraintSet_layout_constraintHeight_percent, 70);
        f2497C.append(C0312R.styleable.ConstraintSet_chainUseRtl, 71);
        f2497C.append(C0312R.styleable.ConstraintSet_barrierDirection, 72);
        f2497C.append(C0312R.styleable.ConstraintSet_constraint_referenced_ids, 73);
        f2497C.append(C0312R.styleable.ConstraintSet_barrierAllowsGoneWidgets, 74);
    }

    /* renamed from: a */
    public C0315a m36691a(int i) {
        return m36644f(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConstraintSet.java */
    /* renamed from: androidx.constraintlayout.widget.a$a */
    /* loaded from: classes.dex */
    public static class C0315a {

        /* renamed from: e */
        static final int f2595e = -1;

        /* renamed from: A */
        public float f2596A;

        /* renamed from: B */
        public int f2597B;

        /* renamed from: C */
        public int f2598C;

        /* renamed from: D */
        public int f2599D;

        /* renamed from: E */
        public int f2600E;

        /* renamed from: F */
        public int f2601F;

        /* renamed from: G */
        public int f2602G;

        /* renamed from: H */
        public int f2603H;

        /* renamed from: I */
        public int f2604I;

        /* renamed from: J */
        public int f2605J;

        /* renamed from: K */
        public int f2606K;

        /* renamed from: L */
        public int f2607L;

        /* renamed from: M */
        public int f2608M;

        /* renamed from: N */
        public int f2609N;

        /* renamed from: O */
        public int f2610O;

        /* renamed from: P */
        public int f2611P;

        /* renamed from: Q */
        public int f2612Q;

        /* renamed from: R */
        public float f2613R;

        /* renamed from: S */
        public float f2614S;

        /* renamed from: T */
        public int f2615T;

        /* renamed from: U */
        public int f2616U;

        /* renamed from: V */
        public float f2617V;

        /* renamed from: W */
        public boolean f2618W;

        /* renamed from: X */
        public float f2619X;

        /* renamed from: Y */
        public float f2620Y;

        /* renamed from: Z */
        public float f2621Z;

        /* renamed from: a */
        boolean f2622a;

        /* renamed from: aa */
        public float f2623aa;

        /* renamed from: ab */
        public float f2624ab;

        /* renamed from: ac */
        public float f2625ac;

        /* renamed from: ad */
        public float f2626ad;

        /* renamed from: ae */
        public float f2627ae;

        /* renamed from: af */
        public float f2628af;

        /* renamed from: ag */
        public float f2629ag;

        /* renamed from: ah */
        public float f2630ah;

        /* renamed from: ai */
        public boolean f2631ai;

        /* renamed from: aj */
        public boolean f2632aj;

        /* renamed from: ak */
        public int f2633ak;

        /* renamed from: al */
        public int f2634al;

        /* renamed from: am */
        public int f2635am;

        /* renamed from: an */
        public int f2636an;

        /* renamed from: ao */
        public int f2637ao;

        /* renamed from: ap */
        public int f2638ap;

        /* renamed from: aq */
        public float f2639aq;

        /* renamed from: ar */
        public float f2640ar;

        /* renamed from: as */
        public boolean f2641as;

        /* renamed from: at */
        public int f2642at;

        /* renamed from: au */
        public int f2643au;

        /* renamed from: av */
        public int[] f2644av;

        /* renamed from: aw */
        public String f2645aw;

        /* renamed from: b */
        public int f2646b;

        /* renamed from: c */
        public int f2647c;

        /* renamed from: d */
        int f2648d;

        /* renamed from: f */
        public int f2649f;

        /* renamed from: g */
        public int f2650g;

        /* renamed from: h */
        public float f2651h;

        /* renamed from: i */
        public int f2652i;

        /* renamed from: j */
        public int f2653j;

        /* renamed from: k */
        public int f2654k;

        /* renamed from: l */
        public int f2655l;

        /* renamed from: m */
        public int f2656m;

        /* renamed from: n */
        public int f2657n;

        /* renamed from: o */
        public int f2658o;

        /* renamed from: p */
        public int f2659p;

        /* renamed from: q */
        public int f2660q;

        /* renamed from: r */
        public int f2661r;

        /* renamed from: s */
        public int f2662s;

        /* renamed from: t */
        public int f2663t;

        /* renamed from: u */
        public int f2664u;

        /* renamed from: v */
        public float f2665v;

        /* renamed from: w */
        public float f2666w;

        /* renamed from: x */
        public String f2667x;

        /* renamed from: y */
        public int f2668y;

        /* renamed from: z */
        public int f2669z;

        private C0315a() {
            this.f2622a = false;
            this.f2649f = -1;
            this.f2650g = -1;
            this.f2651h = -1.0f;
            this.f2652i = -1;
            this.f2653j = -1;
            this.f2654k = -1;
            this.f2655l = -1;
            this.f2656m = -1;
            this.f2657n = -1;
            this.f2658o = -1;
            this.f2659p = -1;
            this.f2660q = -1;
            this.f2661r = -1;
            this.f2662s = -1;
            this.f2663t = -1;
            this.f2664u = -1;
            this.f2665v = 0.5f;
            this.f2666w = 0.5f;
            this.f2667x = null;
            this.f2668y = -1;
            this.f2669z = 0;
            this.f2596A = 0.0f;
            this.f2597B = -1;
            this.f2598C = -1;
            this.f2599D = -1;
            this.f2600E = -1;
            this.f2601F = -1;
            this.f2602G = -1;
            this.f2603H = -1;
            this.f2604I = -1;
            this.f2605J = -1;
            this.f2606K = 0;
            this.f2607L = -1;
            this.f2608M = -1;
            this.f2609N = -1;
            this.f2610O = -1;
            this.f2611P = -1;
            this.f2612Q = -1;
            this.f2613R = 0.0f;
            this.f2614S = 0.0f;
            this.f2615T = 0;
            this.f2616U = 0;
            this.f2617V = 1.0f;
            this.f2618W = false;
            this.f2619X = 0.0f;
            this.f2620Y = 0.0f;
            this.f2621Z = 0.0f;
            this.f2623aa = 0.0f;
            this.f2624ab = 1.0f;
            this.f2625ac = 1.0f;
            this.f2626ad = Float.NaN;
            this.f2627ae = Float.NaN;
            this.f2628af = 0.0f;
            this.f2629ag = 0.0f;
            this.f2630ah = 0.0f;
            this.f2631ai = false;
            this.f2632aj = false;
            this.f2633ak = 0;
            this.f2634al = 0;
            this.f2635am = -1;
            this.f2636an = -1;
            this.f2637ao = -1;
            this.f2638ap = -1;
            this.f2639aq = 1.0f;
            this.f2640ar = 1.0f;
            this.f2641as = false;
            this.f2642at = -1;
            this.f2643au = -1;
        }

        /* renamed from: a */
        public C0315a clone() {
            C0315a aVar = new C0315a();
            aVar.f2622a = this.f2622a;
            aVar.f2646b = this.f2646b;
            aVar.f2647c = this.f2647c;
            aVar.f2649f = this.f2649f;
            aVar.f2650g = this.f2650g;
            aVar.f2651h = this.f2651h;
            aVar.f2652i = this.f2652i;
            aVar.f2653j = this.f2653j;
            aVar.f2654k = this.f2654k;
            aVar.f2655l = this.f2655l;
            aVar.f2656m = this.f2656m;
            aVar.f2657n = this.f2657n;
            aVar.f2658o = this.f2658o;
            aVar.f2659p = this.f2659p;
            aVar.f2660q = this.f2660q;
            aVar.f2661r = this.f2661r;
            aVar.f2662s = this.f2662s;
            aVar.f2663t = this.f2663t;
            aVar.f2664u = this.f2664u;
            aVar.f2665v = this.f2665v;
            aVar.f2666w = this.f2666w;
            aVar.f2667x = this.f2667x;
            aVar.f2597B = this.f2597B;
            aVar.f2598C = this.f2598C;
            aVar.f2665v = this.f2665v;
            aVar.f2665v = this.f2665v;
            aVar.f2665v = this.f2665v;
            aVar.f2665v = this.f2665v;
            aVar.f2665v = this.f2665v;
            aVar.f2599D = this.f2599D;
            aVar.f2600E = this.f2600E;
            aVar.f2601F = this.f2601F;
            aVar.f2602G = this.f2602G;
            aVar.f2603H = this.f2603H;
            aVar.f2604I = this.f2604I;
            aVar.f2605J = this.f2605J;
            aVar.f2606K = this.f2606K;
            aVar.f2607L = this.f2607L;
            aVar.f2608M = this.f2608M;
            aVar.f2609N = this.f2609N;
            aVar.f2610O = this.f2610O;
            aVar.f2611P = this.f2611P;
            aVar.f2612Q = this.f2612Q;
            aVar.f2613R = this.f2613R;
            aVar.f2614S = this.f2614S;
            aVar.f2615T = this.f2615T;
            aVar.f2616U = this.f2616U;
            aVar.f2617V = this.f2617V;
            aVar.f2618W = this.f2618W;
            aVar.f2619X = this.f2619X;
            aVar.f2620Y = this.f2620Y;
            aVar.f2621Z = this.f2621Z;
            aVar.f2623aa = this.f2623aa;
            aVar.f2624ab = this.f2624ab;
            aVar.f2625ac = this.f2625ac;
            aVar.f2626ad = this.f2626ad;
            aVar.f2627ae = this.f2627ae;
            aVar.f2628af = this.f2628af;
            aVar.f2629ag = this.f2629ag;
            aVar.f2630ah = this.f2630ah;
            aVar.f2631ai = this.f2631ai;
            aVar.f2632aj = this.f2632aj;
            aVar.f2633ak = this.f2633ak;
            aVar.f2634al = this.f2634al;
            aVar.f2635am = this.f2635am;
            aVar.f2636an = this.f2636an;
            aVar.f2637ao = this.f2637ao;
            aVar.f2638ap = this.f2638ap;
            aVar.f2639aq = this.f2639aq;
            aVar.f2640ar = this.f2640ar;
            aVar.f2642at = this.f2642at;
            aVar.f2643au = this.f2643au;
            int[] iArr = this.f2644av;
            if (iArr != null) {
                aVar.f2644av = Arrays.copyOf(iArr, iArr.length);
            }
            aVar.f2668y = this.f2668y;
            aVar.f2669z = this.f2669z;
            aVar.f2596A = this.f2596A;
            aVar.f2641as = this.f2641as;
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m36611a(ConstraintHelper constraintHelper, int i, Constraints.LayoutParams layoutParams) {
            m36612a(i, layoutParams);
            if (constraintHelper instanceof Barrier) {
                this.f2643au = 1;
                Barrier barrier = (Barrier) constraintHelper;
                this.f2642at = barrier.getType();
                this.f2644av = barrier.getReferencedIds();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m36612a(int i, Constraints.LayoutParams layoutParams) {
            m36613a(i, (ConstraintLayout.LayoutParams) layoutParams);
            this.f2617V = layoutParams.f2480aF;
            this.f2620Y = layoutParams.f2483aI;
            this.f2621Z = layoutParams.f2484aJ;
            this.f2623aa = layoutParams.f2485aK;
            this.f2624ab = layoutParams.f2486aL;
            this.f2625ac = layoutParams.f2487aM;
            this.f2626ad = layoutParams.f2488aN;
            this.f2627ae = layoutParams.f2489aO;
            this.f2628af = layoutParams.f2490aP;
            this.f2629ag = layoutParams.f2491aQ;
            this.f2630ah = layoutParams.f2492aR;
            this.f2619X = layoutParams.f2482aH;
            this.f2618W = layoutParams.f2481aG;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m36613a(int i, ConstraintLayout.LayoutParams layoutParams) {
            this.f2648d = i;
            this.f2652i = layoutParams.f2421v;
            this.f2653j = layoutParams.f2422w;
            this.f2654k = layoutParams.f2423x;
            this.f2655l = layoutParams.f2424y;
            this.f2656m = layoutParams.f2425z;
            this.f2657n = layoutParams.f2361A;
            this.f2658o = layoutParams.f2362B;
            this.f2659p = layoutParams.f2363C;
            this.f2660q = layoutParams.f2364D;
            this.f2661r = layoutParams.f2368H;
            this.f2662s = layoutParams.f2369I;
            this.f2663t = layoutParams.f2370J;
            this.f2664u = layoutParams.f2371K;
            this.f2665v = layoutParams.f2378R;
            this.f2666w = layoutParams.f2379S;
            this.f2667x = layoutParams.f2380T;
            this.f2668y = layoutParams.f2365E;
            this.f2669z = layoutParams.f2366F;
            this.f2596A = layoutParams.f2367G;
            this.f2597B = layoutParams.f2400ai;
            this.f2598C = layoutParams.f2401aj;
            this.f2599D = layoutParams.f2402ak;
            this.f2651h = layoutParams.f2420u;
            this.f2649f = layoutParams.f2418s;
            this.f2650g = layoutParams.f2419t;
            this.f2646b = layoutParams.width;
            this.f2647c = layoutParams.height;
            this.f2600E = layoutParams.leftMargin;
            this.f2601F = layoutParams.rightMargin;
            this.f2602G = layoutParams.topMargin;
            this.f2603H = layoutParams.bottomMargin;
            this.f2613R = layoutParams.f2384X;
            this.f2614S = layoutParams.f2383W;
            this.f2616U = layoutParams.f2386Z;
            this.f2615T = layoutParams.f2385Y;
            this.f2631ai = layoutParams.f2403al;
            this.f2632aj = layoutParams.f2404am;
            this.f2633ak = layoutParams.f2392aa;
            this.f2634al = layoutParams.f2393ab;
            this.f2631ai = layoutParams.f2403al;
            this.f2635am = layoutParams.f2396ae;
            this.f2636an = layoutParams.f2397af;
            this.f2637ao = layoutParams.f2394ac;
            this.f2638ap = layoutParams.f2395ad;
            this.f2639aq = layoutParams.f2398ag;
            this.f2640ar = layoutParams.f2399ah;
            if (Build.VERSION.SDK_INT >= 17) {
                this.f2604I = layoutParams.getMarginEnd();
                this.f2605J = layoutParams.getMarginStart();
            }
        }

        /* renamed from: a */
        public void m36610a(ConstraintLayout.LayoutParams layoutParams) {
            layoutParams.f2421v = this.f2652i;
            layoutParams.f2422w = this.f2653j;
            layoutParams.f2423x = this.f2654k;
            layoutParams.f2424y = this.f2655l;
            layoutParams.f2425z = this.f2656m;
            layoutParams.f2361A = this.f2657n;
            layoutParams.f2362B = this.f2658o;
            layoutParams.f2363C = this.f2659p;
            layoutParams.f2364D = this.f2660q;
            layoutParams.f2368H = this.f2661r;
            layoutParams.f2369I = this.f2662s;
            layoutParams.f2370J = this.f2663t;
            layoutParams.f2371K = this.f2664u;
            layoutParams.leftMargin = this.f2600E;
            layoutParams.rightMargin = this.f2601F;
            layoutParams.topMargin = this.f2602G;
            layoutParams.bottomMargin = this.f2603H;
            layoutParams.f2376P = this.f2612Q;
            layoutParams.f2377Q = this.f2611P;
            layoutParams.f2378R = this.f2665v;
            layoutParams.f2379S = this.f2666w;
            layoutParams.f2365E = this.f2668y;
            layoutParams.f2366F = this.f2669z;
            layoutParams.f2367G = this.f2596A;
            layoutParams.f2380T = this.f2667x;
            layoutParams.f2400ai = this.f2597B;
            layoutParams.f2401aj = this.f2598C;
            layoutParams.f2384X = this.f2613R;
            layoutParams.f2383W = this.f2614S;
            layoutParams.f2386Z = this.f2616U;
            layoutParams.f2385Y = this.f2615T;
            layoutParams.f2403al = this.f2631ai;
            layoutParams.f2404am = this.f2632aj;
            layoutParams.f2392aa = this.f2633ak;
            layoutParams.f2393ab = this.f2634al;
            layoutParams.f2396ae = this.f2635am;
            layoutParams.f2397af = this.f2636an;
            layoutParams.f2394ac = this.f2637ao;
            layoutParams.f2395ad = this.f2638ap;
            layoutParams.f2398ag = this.f2639aq;
            layoutParams.f2399ah = this.f2640ar;
            layoutParams.f2402ak = this.f2599D;
            layoutParams.f2420u = this.f2651h;
            layoutParams.f2418s = this.f2649f;
            layoutParams.f2419t = this.f2650g;
            layoutParams.width = this.f2646b;
            layoutParams.height = this.f2647c;
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams.setMarginStart(this.f2605J);
                layoutParams.setMarginEnd(this.f2604I);
            }
            layoutParams.m36701b();
        }
    }

    /* renamed from: a */
    public void m36677a(Context context, int i) {
        m36673a((ConstraintLayout) LayoutInflater.from(context).inflate(i, (ViewGroup) null));
    }

    /* renamed from: a */
    public void m36670a(ConstraintSet aVar) {
        this.f2594B.clear();
        for (Integer num : aVar.f2594B.keySet()) {
            this.f2594B.put(num, aVar.f2594B.get(num).clone());
        }
    }

    /* renamed from: a */
    public void m36673a(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f2594B.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (id != -1) {
                if (!this.f2594B.containsKey(Integer.valueOf(id))) {
                    this.f2594B.put(Integer.valueOf(id), new C0315a());
                }
                C0315a aVar = this.f2594B.get(Integer.valueOf(id));
                aVar.m36613a(id, layoutParams);
                aVar.f2606K = childAt.getVisibility();
                if (Build.VERSION.SDK_INT >= 17) {
                    aVar.f2617V = childAt.getAlpha();
                    aVar.f2620Y = childAt.getRotation();
                    aVar.f2621Z = childAt.getRotationX();
                    aVar.f2623aa = childAt.getRotationY();
                    aVar.f2624ab = childAt.getScaleX();
                    aVar.f2625ac = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (!(pivotX == 0.0d && pivotY == 0.0d)) {
                        aVar.f2626ad = pivotX;
                        aVar.f2627ae = pivotY;
                    }
                    aVar.f2628af = childAt.getTranslationX();
                    aVar.f2629ag = childAt.getTranslationY();
                    if (Build.VERSION.SDK_INT >= 21) {
                        aVar.f2630ah = childAt.getTranslationZ();
                        if (aVar.f2618W) {
                            aVar.f2619X = childAt.getElevation();
                        }
                    }
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f2641as = barrier.m36722a();
                    aVar.f2644av = barrier.getReferencedIds();
                    aVar.f2642at = barrier.getType();
                }
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    /* renamed from: a */
    public void m36672a(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f2594B.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraints.getChildAt(i);
            Constraints.LayoutParams layoutParams = (Constraints.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (id != -1) {
                if (!this.f2594B.containsKey(Integer.valueOf(id))) {
                    this.f2594B.put(Integer.valueOf(id), new C0315a());
                }
                C0315a aVar = this.f2594B.get(Integer.valueOf(id));
                if (childAt instanceof ConstraintHelper) {
                    aVar.m36611a((ConstraintHelper) childAt, id, layoutParams);
                }
                aVar.m36612a(id, layoutParams);
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    /* renamed from: b */
    public void m36661b(ConstraintLayout constraintLayout) {
        m36654c(constraintLayout);
        constraintLayout.setConstraintSet(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m36654c(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f2594B.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (id != -1) {
                if (this.f2594B.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    C0315a aVar = this.f2594B.get(Integer.valueOf(id));
                    if (childAt instanceof Barrier) {
                        aVar.f2643au = 1;
                    }
                    if (aVar.f2643au != -1 && aVar.f2643au == 1) {
                        Barrier barrier = (Barrier) childAt;
                        barrier.setId(id);
                        barrier.setType(aVar.f2642at);
                        barrier.setAllowsGoneWidget(aVar.f2641as);
                        if (aVar.f2644av != null) {
                            barrier.setReferencedIds(aVar.f2644av);
                        } else if (aVar.f2645aw != null) {
                            aVar.f2644av = m36674a(barrier, aVar.f2645aw);
                            barrier.setReferencedIds(aVar.f2644av);
                        }
                    }
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                    aVar.m36610a(layoutParams);
                    childAt.setLayoutParams(layoutParams);
                    childAt.setVisibility(aVar.f2606K);
                    if (Build.VERSION.SDK_INT >= 17) {
                        childAt.setAlpha(aVar.f2617V);
                        childAt.setRotation(aVar.f2620Y);
                        childAt.setRotationX(aVar.f2621Z);
                        childAt.setRotationY(aVar.f2623aa);
                        childAt.setScaleX(aVar.f2624ab);
                        childAt.setScaleY(aVar.f2625ac);
                        if (!Float.isNaN(aVar.f2626ad)) {
                            childAt.setPivotX(aVar.f2626ad);
                        }
                        if (!Float.isNaN(aVar.f2627ae)) {
                            childAt.setPivotY(aVar.f2627ae);
                        }
                        childAt.setTranslationX(aVar.f2628af);
                        childAt.setTranslationY(aVar.f2629ag);
                        if (Build.VERSION.SDK_INT >= 21) {
                            childAt.setTranslationZ(aVar.f2630ah);
                            if (aVar.f2618W) {
                                childAt.setElevation(aVar.f2619X);
                            }
                        }
                    }
                }
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            C0315a aVar2 = this.f2594B.get(num);
            if (aVar2.f2643au != -1 && aVar2.f2643au == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                if (aVar2.f2644av != null) {
                    barrier2.setReferencedIds(aVar2.f2644av);
                } else if (aVar2.f2645aw != null) {
                    aVar2.f2644av = m36674a(barrier2, aVar2.f2645aw);
                    barrier2.setReferencedIds(aVar2.f2644av);
                }
                barrier2.setType(aVar2.f2642at);
                ConstraintLayout.LayoutParams a = constraintLayout.generateDefaultLayoutParams();
                barrier2.m36720b();
                aVar2.m36610a(a);
                constraintLayout.addView(barrier2, a);
            }
            if (aVar2.f2622a) {
                Guideline guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.LayoutParams a2 = constraintLayout.generateDefaultLayoutParams();
                aVar2.m36610a(a2);
                constraintLayout.addView(guideline, a2);
            }
        }
    }

    /* renamed from: a */
    public void m36683a(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        if (i4 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        } else if (i7 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        } else if (f <= 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        } else if (i3 == 1 || i3 == 2) {
            m36684a(i, 1, i2, i3, i4);
            m36684a(i, 2, i5, i6, i7);
            this.f2594B.get(Integer.valueOf(i)).f2665v = f;
        } else if (i3 == 6 || i3 == 7) {
            m36684a(i, 6, i2, i3, i4);
            m36684a(i, 7, i5, i6, i7);
            this.f2594B.get(Integer.valueOf(i)).f2665v = f;
        } else {
            m36684a(i, 3, i2, i3, i4);
            m36684a(i, 4, i5, i6, i7);
            this.f2594B.get(Integer.valueOf(i)).f2666w = f;
        }
    }

    /* renamed from: b */
    public void m36664b(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        m36684a(i, 1, i2, i3, i4);
        m36684a(i, 2, i5, i6, i7);
        this.f2594B.get(Integer.valueOf(i)).f2665v = f;
    }

    /* renamed from: c */
    public void m36656c(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        m36684a(i, 6, i2, i3, i4);
        m36684a(i, 7, i5, i6, i7);
        this.f2594B.get(Integer.valueOf(i)).f2665v = f;
    }

    /* renamed from: d */
    public void m36649d(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        m36684a(i, 3, i2, i3, i4);
        m36684a(i, 4, i5, i6, i7);
        this.f2594B.get(Integer.valueOf(i)).f2666w = f;
    }

    /* renamed from: a */
    public void m36682a(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        } else if (fArr == null || fArr.length == iArr.length) {
            if (fArr != null) {
                m36644f(iArr[0]).f2613R = fArr[0];
            }
            m36644f(iArr[0]).f2616U = i5;
            m36684a(iArr[0], 3, i, i2, 0);
            for (int i6 = 1; i6 < iArr.length; i6++) {
                int i7 = iArr[i6];
                int i8 = i6 - 1;
                m36684a(iArr[i6], 3, iArr[i8], 4, 0);
                m36684a(iArr[i8], 4, iArr[i6], 3, 0);
                if (fArr != null) {
                    m36644f(iArr[i6]).f2613R = fArr[i6];
                }
            }
            m36684a(iArr[iArr.length - 1], 4, i3, i4, 0);
        } else {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
    }

    /* renamed from: b */
    public void m36663b(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        m36681a(i, i2, i3, i4, iArr, fArr, i5, 1, 2);
    }

    /* renamed from: c */
    public void m36655c(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        m36681a(i, i2, i3, i4, iArr, fArr, i5, 6, 7);
    }

    /* renamed from: a */
    private void m36681a(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5, int i6, int i7) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        } else if (fArr == null || fArr.length == iArr.length) {
            if (fArr != null) {
                m36644f(iArr[0]).f2614S = fArr[0];
            }
            m36644f(iArr[0]).f2615T = i5;
            m36684a(iArr[0], i6, i, i2, -1);
            for (int i8 = 1; i8 < iArr.length; i8++) {
                int i9 = iArr[i8];
                int i10 = i8 - 1;
                m36684a(iArr[i8], i6, iArr[i10], i7, -1);
                m36684a(iArr[i10], i7, iArr[i8], i6, -1);
                if (fArr != null) {
                    m36644f(iArr[i8]).f2614S = fArr[i8];
                }
            }
            m36684a(iArr[iArr.length - 1], i7, i3, i4, -1);
        } else {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
    }

    /* renamed from: a */
    public void m36684a(int i, int i2, int i3, int i4, int i5) {
        if (!this.f2594B.containsKey(Integer.valueOf(i))) {
            this.f2594B.put(Integer.valueOf(i), new C0315a());
        }
        C0315a aVar = this.f2594B.get(Integer.valueOf(i));
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    aVar.f2652i = i3;
                    aVar.f2653j = -1;
                } else if (i4 == 2) {
                    aVar.f2653j = i3;
                    aVar.f2652i = -1;
                } else {
                    throw new IllegalArgumentException("Left to " + m36641g(i4) + " undefined");
                }
                aVar.f2600E = i5;
                return;
            case 2:
                if (i4 == 1) {
                    aVar.f2654k = i3;
                    aVar.f2655l = -1;
                } else if (i4 == 2) {
                    aVar.f2655l = i3;
                    aVar.f2654k = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m36641g(i4) + " undefined");
                }
                aVar.f2601F = i5;
                return;
            case 3:
                if (i4 == 3) {
                    aVar.f2656m = i3;
                    aVar.f2657n = -1;
                    aVar.f2660q = -1;
                } else if (i4 == 4) {
                    aVar.f2657n = i3;
                    aVar.f2656m = -1;
                    aVar.f2660q = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m36641g(i4) + " undefined");
                }
                aVar.f2602G = i5;
                return;
            case 4:
                if (i4 == 4) {
                    aVar.f2659p = i3;
                    aVar.f2658o = -1;
                    aVar.f2660q = -1;
                } else if (i4 == 3) {
                    aVar.f2658o = i3;
                    aVar.f2659p = -1;
                    aVar.f2660q = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m36641g(i4) + " undefined");
                }
                aVar.f2603H = i5;
                return;
            case 5:
                if (i4 == 5) {
                    aVar.f2660q = i3;
                    aVar.f2659p = -1;
                    aVar.f2658o = -1;
                    aVar.f2656m = -1;
                    aVar.f2657n = -1;
                    return;
                }
                throw new IllegalArgumentException("right to " + m36641g(i4) + " undefined");
            case 6:
                if (i4 == 6) {
                    aVar.f2662s = i3;
                    aVar.f2661r = -1;
                } else if (i4 == 7) {
                    aVar.f2661r = i3;
                    aVar.f2662s = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m36641g(i4) + " undefined");
                }
                aVar.f2605J = i5;
                return;
            case 7:
                if (i4 == 7) {
                    aVar.f2664u = i3;
                    aVar.f2663t = -1;
                } else if (i4 == 6) {
                    aVar.f2663t = i3;
                    aVar.f2664u = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m36641g(i4) + " undefined");
                }
                aVar.f2604I = i5;
                return;
            default:
                throw new IllegalArgumentException(m36641g(i2) + " to " + m36641g(i4) + " unknown");
        }
    }

    /* renamed from: a */
    public void m36685a(int i, int i2, int i3, int i4) {
        if (!this.f2594B.containsKey(Integer.valueOf(i))) {
            this.f2594B.put(Integer.valueOf(i), new C0315a());
        }
        C0315a aVar = this.f2594B.get(Integer.valueOf(i));
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    aVar.f2652i = i3;
                    aVar.f2653j = -1;
                    return;
                } else if (i4 == 2) {
                    aVar.f2653j = i3;
                    aVar.f2652i = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + m36641g(i4) + " undefined");
                }
            case 2:
                if (i4 == 1) {
                    aVar.f2654k = i3;
                    aVar.f2655l = -1;
                    return;
                } else if (i4 == 2) {
                    aVar.f2655l = i3;
                    aVar.f2654k = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m36641g(i4) + " undefined");
                }
            case 3:
                if (i4 == 3) {
                    aVar.f2656m = i3;
                    aVar.f2657n = -1;
                    aVar.f2660q = -1;
                    return;
                } else if (i4 == 4) {
                    aVar.f2657n = i3;
                    aVar.f2656m = -1;
                    aVar.f2660q = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m36641g(i4) + " undefined");
                }
            case 4:
                if (i4 == 4) {
                    aVar.f2659p = i3;
                    aVar.f2658o = -1;
                    aVar.f2660q = -1;
                    return;
                } else if (i4 == 3) {
                    aVar.f2658o = i3;
                    aVar.f2659p = -1;
                    aVar.f2660q = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m36641g(i4) + " undefined");
                }
            case 5:
                if (i4 == 5) {
                    aVar.f2660q = i3;
                    aVar.f2659p = -1;
                    aVar.f2658o = -1;
                    aVar.f2656m = -1;
                    aVar.f2657n = -1;
                    return;
                }
                throw new IllegalArgumentException("right to " + m36641g(i4) + " undefined");
            case 6:
                if (i4 == 6) {
                    aVar.f2662s = i3;
                    aVar.f2661r = -1;
                    return;
                } else if (i4 == 7) {
                    aVar.f2661r = i3;
                    aVar.f2662s = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m36641g(i4) + " undefined");
                }
            case 7:
                if (i4 == 7) {
                    aVar.f2664u = i3;
                    aVar.f2663t = -1;
                    return;
                } else if (i4 == 6) {
                    aVar.f2663t = i3;
                    aVar.f2664u = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m36641g(i4) + " undefined");
                }
            default:
                throw new IllegalArgumentException(m36641g(i2) + " to " + m36641g(i4) + " unknown");
        }
    }

    /* renamed from: a */
    public void m36688a(int i, int i2) {
        if (i2 == 0) {
            m36683a(i, 0, 1, 0, 0, 2, 0, 0.5f);
        } else {
            m36683a(i, i2, 2, 0, i2, 1, 0, 0.5f);
        }
    }

    /* renamed from: b */
    public void m36666b(int i, int i2) {
        if (i2 == 0) {
            m36683a(i, 0, 6, 0, 0, 7, 0, 0.5f);
        } else {
            m36683a(i, i2, 7, 0, i2, 6, 0, 0.5f);
        }
    }

    /* renamed from: c */
    public void m36658c(int i, int i2) {
        if (i2 == 0) {
            m36683a(i, 0, 3, 0, 0, 4, 0, 0.5f);
        } else {
            m36683a(i, i2, 4, 0, i2, 3, 0, 0.5f);
        }
    }

    /* renamed from: b */
    public void m36669b(int i) {
        this.f2594B.remove(Integer.valueOf(i));
    }

    /* renamed from: d */
    public void m36651d(int i, int i2) {
        if (this.f2594B.containsKey(Integer.valueOf(i))) {
            C0315a aVar = this.f2594B.get(Integer.valueOf(i));
            switch (i2) {
                case 1:
                    aVar.f2653j = -1;
                    aVar.f2652i = -1;
                    aVar.f2600E = -1;
                    aVar.f2607L = -1;
                    return;
                case 2:
                    aVar.f2655l = -1;
                    aVar.f2654k = -1;
                    aVar.f2601F = -1;
                    aVar.f2609N = -1;
                    return;
                case 3:
                    aVar.f2657n = -1;
                    aVar.f2656m = -1;
                    aVar.f2602G = -1;
                    aVar.f2608M = -1;
                    return;
                case 4:
                    aVar.f2658o = -1;
                    aVar.f2659p = -1;
                    aVar.f2603H = -1;
                    aVar.f2610O = -1;
                    return;
                case 5:
                    aVar.f2660q = -1;
                    return;
                case 6:
                    aVar.f2661r = -1;
                    aVar.f2662s = -1;
                    aVar.f2605J = -1;
                    aVar.f2612Q = -1;
                    return;
                case 7:
                    aVar.f2663t = -1;
                    aVar.f2664u = -1;
                    aVar.f2604I = -1;
                    aVar.f2611P = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    /* renamed from: a */
    public void m36687a(int i, int i2, int i3) {
        C0315a f = m36644f(i);
        switch (i2) {
            case 1:
                f.f2600E = i3;
                return;
            case 2:
                f.f2601F = i3;
                return;
            case 3:
                f.f2602G = i3;
                return;
            case 4:
                f.f2603H = i3;
                return;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                f.f2605J = i3;
                return;
            case 7:
                f.f2604I = i3;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    /* renamed from: b */
    public void m36665b(int i, int i2, int i3) {
        C0315a f = m36644f(i);
        switch (i2) {
            case 1:
                f.f2607L = i3;
                return;
            case 2:
                f.f2609N = i3;
                return;
            case 3:
                f.f2608M = i3;
                return;
            case 4:
                f.f2610O = i3;
                return;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                f.f2612Q = i3;
                return;
            case 7:
                f.f2611P = i3;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    /* renamed from: a */
    public void m36690a(int i, float f) {
        m36644f(i).f2665v = f;
    }

    /* renamed from: b */
    public void m36668b(int i, float f) {
        m36644f(i).f2666w = f;
    }

    /* renamed from: a */
    public void m36679a(int i, String str) {
        m36644f(i).f2667x = str;
    }

    /* renamed from: e */
    public void m36646e(int i, int i2) {
        m36644f(i).f2606K = i2;
    }

    /* renamed from: c */
    public void m36659c(int i, float f) {
        m36644f(i).f2617V = f;
    }

    /* renamed from: c */
    public boolean m36660c(int i) {
        return m36644f(i).f2618W;
    }

    /* renamed from: a */
    public void m36678a(int i, boolean z) {
        m36644f(i).f2618W = z;
    }

    /* renamed from: d */
    public void m36652d(int i, float f) {
        m36644f(i).f2619X = f;
        m36644f(i).f2618W = true;
    }

    /* renamed from: e */
    public void m36647e(int i, float f) {
        m36644f(i).f2620Y = f;
    }

    /* renamed from: f */
    public void m36643f(int i, float f) {
        m36644f(i).f2621Z = f;
    }

    /* renamed from: g */
    public void m36640g(int i, float f) {
        m36644f(i).f2623aa = f;
    }

    /* renamed from: h */
    public void m36638h(int i, float f) {
        m36644f(i).f2624ab = f;
    }

    /* renamed from: i */
    public void m36636i(int i, float f) {
        m36644f(i).f2625ac = f;
    }

    /* renamed from: j */
    public void m36634j(int i, float f) {
        m36644f(i).f2626ad = f;
    }

    /* renamed from: k */
    public void m36632k(int i, float f) {
        m36644f(i).f2627ae = f;
    }

    /* renamed from: a */
    public void m36689a(int i, float f, float f2) {
        C0315a f3 = m36644f(i);
        f3.f2627ae = f2;
        f3.f2626ad = f;
    }

    /* renamed from: l */
    public void m36630l(int i, float f) {
        m36644f(i).f2628af = f;
    }

    /* renamed from: m */
    public void m36628m(int i, float f) {
        m36644f(i).f2629ag = f;
    }

    /* renamed from: b */
    public void m36667b(int i, float f, float f2) {
        C0315a f3 = m36644f(i);
        f3.f2628af = f;
        f3.f2629ag = f2;
    }

    /* renamed from: n */
    public void m36626n(int i, float f) {
        m36644f(i).f2630ah = f;
    }

    /* renamed from: f */
    public void m36642f(int i, int i2) {
        m36644f(i).f2647c = i2;
    }

    /* renamed from: g */
    public void m36639g(int i, int i2) {
        m36644f(i).f2646b = i2;
    }

    /* renamed from: a */
    public void m36686a(int i, int i2, int i3, float f) {
        C0315a f2 = m36644f(i);
        f2.f2668y = i2;
        f2.f2669z = i3;
        f2.f2596A = f;
    }

    /* renamed from: h */
    public void m36637h(int i, int i2) {
        m36644f(i).f2636an = i2;
    }

    /* renamed from: i */
    public void m36635i(int i, int i2) {
        m36644f(i).f2635am = i2;
    }

    /* renamed from: j */
    public void m36633j(int i, int i2) {
        m36644f(i).f2638ap = i2;
    }

    /* renamed from: k */
    public void m36631k(int i, int i2) {
        m36644f(i).f2637ao = i2;
    }

    /* renamed from: o */
    public void m36624o(int i, float f) {
        m36644f(i).f2639aq = f;
    }

    /* renamed from: p */
    public void m36622p(int i, float f) {
        m36644f(i).f2640ar = f;
    }

    /* renamed from: l */
    public void m36629l(int i, int i2) {
        m36644f(i).f2634al = i2;
    }

    /* renamed from: m */
    public void m36627m(int i, int i2) {
        m36644f(i).f2633ak = i2;
    }

    /* renamed from: q */
    public void m36620q(int i, float f) {
        m36644f(i).f2614S = f;
    }

    /* renamed from: r */
    public void m36618r(int i, float f) {
        m36644f(i).f2613R = f;
    }

    /* renamed from: n */
    public void m36625n(int i, int i2) {
        m36644f(i).f2615T = i2;
    }

    /* renamed from: o */
    public void m36623o(int i, int i2) {
        m36644f(i).f2616U = i2;
    }

    /* renamed from: c */
    public void m36657c(int i, int i2, int i3) {
        m36684a(i, 1, i2, i2 == 0 ? 1 : 2, 0);
        m36684a(i, 2, i3, i3 == 0 ? 2 : 1, 0);
        if (i2 != 0) {
            m36684a(i2, 2, i, 1, 0);
        }
        if (i3 != 0) {
            m36684a(i3, 1, i, 2, 0);
        }
    }

    /* renamed from: d */
    public void m36650d(int i, int i2, int i3) {
        m36684a(i, 6, i2, i2 == 0 ? 6 : 7, 0);
        m36684a(i, 7, i3, i3 == 0 ? 7 : 6, 0);
        if (i2 != 0) {
            m36684a(i2, 7, i, 6, 0);
        }
        if (i3 != 0) {
            m36684a(i3, 6, i, 7, 0);
        }
    }

    /* renamed from: e */
    public void m36645e(int i, int i2, int i3) {
        m36684a(i, 3, i2, i2 == 0 ? 3 : 4, 0);
        m36684a(i, 4, i3, i3 == 0 ? 4 : 3, 0);
        if (i2 != 0) {
            m36684a(i2, 4, i, 3, 0);
        }
        if (i2 != 0) {
            m36684a(i3, 3, i, 4, 0);
        }
    }

    /* renamed from: d */
    public void m36653d(int i) {
        if (this.f2594B.containsKey(Integer.valueOf(i))) {
            C0315a aVar = this.f2594B.get(Integer.valueOf(i));
            int i2 = aVar.f2657n;
            int i3 = aVar.f2658o;
            if (!(i2 == -1 && i3 == -1)) {
                if (i2 != -1 && i3 != -1) {
                    m36684a(i2, 4, i3, 3, 0);
                    m36684a(i3, 3, i2, 4, 0);
                } else if (!(i2 == -1 && i3 == -1)) {
                    if (aVar.f2659p != -1) {
                        m36684a(i2, 4, aVar.f2659p, 4, 0);
                    } else if (aVar.f2656m != -1) {
                        m36684a(i3, 3, aVar.f2656m, 3, 0);
                    }
                }
            }
        }
        m36651d(i, 3);
        m36651d(i, 4);
    }

    /* renamed from: e */
    public void m36648e(int i) {
        if (this.f2594B.containsKey(Integer.valueOf(i))) {
            C0315a aVar = this.f2594B.get(Integer.valueOf(i));
            int i2 = aVar.f2653j;
            int i3 = aVar.f2654k;
            if (i2 == -1 && i3 == -1) {
                int i4 = aVar.f2661r;
                int i5 = aVar.f2663t;
                if (!(i4 == -1 && i5 == -1)) {
                    if (i4 != -1 && i5 != -1) {
                        m36684a(i4, 7, i5, 6, 0);
                        m36684a(i5, 6, i2, 7, 0);
                    } else if (!(i2 == -1 && i5 == -1)) {
                        if (aVar.f2655l != -1) {
                            m36684a(i2, 7, aVar.f2655l, 7, 0);
                        } else if (aVar.f2652i != -1) {
                            m36684a(i5, 6, aVar.f2652i, 6, 0);
                        }
                    }
                }
                m36651d(i, 6);
                m36651d(i, 7);
                return;
            }
            if (i2 != -1 && i3 != -1) {
                m36684a(i2, 2, i3, 1, 0);
                m36684a(i3, 1, i2, 2, 0);
            } else if (!(i2 == -1 && i3 == -1)) {
                if (aVar.f2655l != -1) {
                    m36684a(i2, 2, aVar.f2655l, 2, 0);
                } else if (aVar.f2652i != -1) {
                    m36684a(i3, 1, aVar.f2652i, 1, 0);
                }
            }
            m36651d(i, 1);
            m36651d(i, 2);
        }
    }

    /* renamed from: p */
    public void m36621p(int i, int i2) {
        C0315a f = m36644f(i);
        f.f2622a = true;
        f.f2599D = i2;
    }

    /* renamed from: a */
    public void m36680a(int i, int i2, int... iArr) {
        C0315a f = m36644f(i);
        f.f2643au = 1;
        f.f2642at = i2;
        f.f2622a = false;
        f.f2644av = iArr;
    }

    /* renamed from: q */
    public void m36619q(int i, int i2) {
        m36644f(i).f2649f = i2;
        m36644f(i).f2650g = -1;
        m36644f(i).f2651h = -1.0f;
    }

    /* renamed from: r */
    public void m36617r(int i, int i2) {
        m36644f(i).f2650g = i2;
        m36644f(i).f2649f = -1;
        m36644f(i).f2651h = -1.0f;
    }

    /* renamed from: s */
    public void m36616s(int i, float f) {
        m36644f(i).f2651h = f;
        m36644f(i).f2650g = -1;
        m36644f(i).f2649f = -1;
    }

    /* renamed from: f */
    private C0315a m36644f(int i) {
        if (!this.f2594B.containsKey(Integer.valueOf(i))) {
            this.f2594B.put(Integer.valueOf(i), new C0315a());
        }
        return this.f2594B.get(Integer.valueOf(i));
    }

    /* renamed from: b */
    public void m36662b(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType != 0) {
                    switch (eventType) {
                        case 2:
                            String name = xml.getName();
                            C0315a a = m36676a(context, Xml.asAttributeSet(xml));
                            if (name.equalsIgnoreCase("Guideline")) {
                                a.f2622a = true;
                            }
                            this.f2594B.put(Integer.valueOf(a.f2648d), a);
                            continue;
                        case 3:
                            continue;
                        default:
                            continue;
                    }
                } else {
                    xml.getName();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private static int m36675a(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* renamed from: a */
    private C0315a m36676a(Context context, AttributeSet attributeSet) {
        C0315a aVar = new C0315a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0312R.styleable.ConstraintSet);
        m36671a(aVar, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    /* renamed from: a */
    private void m36671a(C0315a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            int i2 = f2497C.get(index);
            switch (i2) {
                case 1:
                    aVar.f2660q = m36675a(typedArray, index, aVar.f2660q);
                    break;
                case 2:
                    aVar.f2603H = typedArray.getDimensionPixelSize(index, aVar.f2603H);
                    break;
                case 3:
                    aVar.f2659p = m36675a(typedArray, index, aVar.f2659p);
                    break;
                case 4:
                    aVar.f2658o = m36675a(typedArray, index, aVar.f2658o);
                    break;
                case 5:
                    aVar.f2667x = typedArray.getString(index);
                    break;
                case 6:
                    aVar.f2597B = typedArray.getDimensionPixelOffset(index, aVar.f2597B);
                    break;
                case 7:
                    aVar.f2598C = typedArray.getDimensionPixelOffset(index, aVar.f2598C);
                    break;
                case 8:
                    aVar.f2604I = typedArray.getDimensionPixelSize(index, aVar.f2604I);
                    break;
                case 9:
                    aVar.f2664u = m36675a(typedArray, index, aVar.f2664u);
                    break;
                case 10:
                    aVar.f2663t = m36675a(typedArray, index, aVar.f2663t);
                    break;
                case 11:
                    aVar.f2610O = typedArray.getDimensionPixelSize(index, aVar.f2610O);
                    break;
                case 12:
                    aVar.f2611P = typedArray.getDimensionPixelSize(index, aVar.f2611P);
                    break;
                case 13:
                    aVar.f2607L = typedArray.getDimensionPixelSize(index, aVar.f2607L);
                    break;
                case 14:
                    aVar.f2609N = typedArray.getDimensionPixelSize(index, aVar.f2609N);
                    break;
                case 15:
                    aVar.f2612Q = typedArray.getDimensionPixelSize(index, aVar.f2612Q);
                    break;
                case 16:
                    aVar.f2608M = typedArray.getDimensionPixelSize(index, aVar.f2608M);
                    break;
                case 17:
                    aVar.f2649f = typedArray.getDimensionPixelOffset(index, aVar.f2649f);
                    break;
                case 18:
                    aVar.f2650g = typedArray.getDimensionPixelOffset(index, aVar.f2650g);
                    break;
                case 19:
                    aVar.f2651h = typedArray.getFloat(index, aVar.f2651h);
                    break;
                case 20:
                    aVar.f2665v = typedArray.getFloat(index, aVar.f2665v);
                    break;
                case 21:
                    aVar.f2647c = typedArray.getLayoutDimension(index, aVar.f2647c);
                    break;
                case 22:
                    aVar.f2606K = typedArray.getInt(index, aVar.f2606K);
                    aVar.f2606K = f2593z[aVar.f2606K];
                    break;
                case 23:
                    aVar.f2646b = typedArray.getLayoutDimension(index, aVar.f2646b);
                    break;
                case 24:
                    aVar.f2600E = typedArray.getDimensionPixelSize(index, aVar.f2600E);
                    break;
                case 25:
                    aVar.f2652i = m36675a(typedArray, index, aVar.f2652i);
                    break;
                case 26:
                    aVar.f2653j = m36675a(typedArray, index, aVar.f2653j);
                    break;
                case 27:
                    aVar.f2599D = typedArray.getInt(index, aVar.f2599D);
                    break;
                case 28:
                    aVar.f2601F = typedArray.getDimensionPixelSize(index, aVar.f2601F);
                    break;
                case 29:
                    aVar.f2654k = m36675a(typedArray, index, aVar.f2654k);
                    break;
                case 30:
                    aVar.f2655l = m36675a(typedArray, index, aVar.f2655l);
                    break;
                case 31:
                    aVar.f2605J = typedArray.getDimensionPixelSize(index, aVar.f2605J);
                    break;
                case 32:
                    aVar.f2661r = m36675a(typedArray, index, aVar.f2661r);
                    break;
                case 33:
                    aVar.f2662s = m36675a(typedArray, index, aVar.f2662s);
                    break;
                case 34:
                    aVar.f2602G = typedArray.getDimensionPixelSize(index, aVar.f2602G);
                    break;
                case 35:
                    aVar.f2657n = m36675a(typedArray, index, aVar.f2657n);
                    break;
                case 36:
                    aVar.f2656m = m36675a(typedArray, index, aVar.f2656m);
                    break;
                case 37:
                    aVar.f2666w = typedArray.getFloat(index, aVar.f2666w);
                    break;
                case 38:
                    aVar.f2648d = typedArray.getResourceId(index, aVar.f2648d);
                    break;
                case 39:
                    aVar.f2614S = typedArray.getFloat(index, aVar.f2614S);
                    break;
                case 40:
                    aVar.f2613R = typedArray.getFloat(index, aVar.f2613R);
                    break;
                case 41:
                    aVar.f2615T = typedArray.getInt(index, aVar.f2615T);
                    break;
                case 42:
                    aVar.f2616U = typedArray.getInt(index, aVar.f2616U);
                    break;
                case 43:
                    aVar.f2617V = typedArray.getFloat(index, aVar.f2617V);
                    break;
                case 44:
                    aVar.f2618W = true;
                    aVar.f2619X = typedArray.getDimension(index, aVar.f2619X);
                    break;
                case 45:
                    aVar.f2621Z = typedArray.getFloat(index, aVar.f2621Z);
                    break;
                case 46:
                    aVar.f2623aa = typedArray.getFloat(index, aVar.f2623aa);
                    break;
                case 47:
                    aVar.f2624ab = typedArray.getFloat(index, aVar.f2624ab);
                    break;
                case 48:
                    aVar.f2625ac = typedArray.getFloat(index, aVar.f2625ac);
                    break;
                case 49:
                    aVar.f2626ad = typedArray.getFloat(index, aVar.f2626ad);
                    break;
                case 50:
                    aVar.f2627ae = typedArray.getFloat(index, aVar.f2627ae);
                    break;
                case 51:
                    aVar.f2628af = typedArray.getDimension(index, aVar.f2628af);
                    break;
                case 52:
                    aVar.f2629ag = typedArray.getDimension(index, aVar.f2629ag);
                    break;
                case 53:
                    aVar.f2630ah = typedArray.getDimension(index, aVar.f2630ah);
                    break;
                default:
                    switch (i2) {
                        case 60:
                            aVar.f2620Y = typedArray.getFloat(index, aVar.f2620Y);
                            continue;
                        case 61:
                            aVar.f2668y = m36675a(typedArray, index, aVar.f2668y);
                            continue;
                        case 62:
                            aVar.f2669z = typedArray.getDimensionPixelSize(index, aVar.f2669z);
                            continue;
                        case 63:
                            aVar.f2596A = typedArray.getFloat(index, aVar.f2596A);
                            continue;
                        default:
                            switch (i2) {
                                case 69:
                                    aVar.f2639aq = typedArray.getFloat(index, 1.0f);
                                    continue;
                                case 70:
                                    aVar.f2640ar = typedArray.getFloat(index, 1.0f);
                                    continue;
                                case 71:
                                    Log.e(f2591x, "CURRENTLY UNSUPPORTED");
                                    continue;
                                case 72:
                                    aVar.f2642at = typedArray.getInt(index, aVar.f2642at);
                                    continue;
                                case 73:
                                    aVar.f2645aw = typedArray.getString(index);
                                    continue;
                                case 74:
                                    aVar.f2641as = typedArray.getBoolean(index, aVar.f2641as);
                                    continue;
                                case 75:
                                    Log.w(f2591x, "unused attribute 0x" + Integer.toHexString(index) + "   " + f2497C.get(index));
                                    continue;
                                default:
                                    Log.w(f2591x, "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f2497C.get(index));
                                    continue;
                                    continue;
                            }
                    }
            }
        }
    }

    /* renamed from: a */
    private int[] m36674a(View view, String str) {
        int i;
        Object a;
        String[] split = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i2 = 0;
        for (String str2 : split) {
            String trim = str2.trim();
            try {
                i = C0312R.C0313id.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (a = ((ConstraintLayout) view.getParent()).m36715a(0, trim)) != null && (a instanceof Integer)) {
                i = ((Integer) a).intValue();
            }
            i2++;
            iArr[i2] = i;
        }
        return i2 != split.length ? Arrays.copyOf(iArr, i2) : iArr;
    }
}
