package android.support.constraint;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.support.constraint.C0061g;
import android.support.constraint.ConstraintLayout;
import android.support.constraint.Constraints;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: android.support.constraint.c */
/* loaded from: classes.dex */
public class ConstraintSet {

    /* renamed from: a */
    private static final int[] f545a = {0, 4, 8};

    /* renamed from: c */
    private static SparseIntArray f546c = new SparseIntArray();

    /* renamed from: b */
    private HashMap<Integer, C0058a> f547b = new HashMap<>();

    static {
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintLeft_toLeftOf, 25);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintLeft_toRightOf, 26);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintRight_toLeftOf, 29);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintRight_toRightOf, 30);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintTop_toTopOf, 36);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintTop_toBottomOf, 35);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintBottom_toTopOf, 4);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintBottom_toBottomOf, 3);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintBaseline_toBaselineOf, 1);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_editor_absoluteX, 6);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_editor_absoluteY, 7);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintGuide_begin, 17);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintGuide_end, 18);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintGuide_percent, 19);
        f546c.append(C0061g.C0063b.ConstraintSet_android_orientation, 27);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintStart_toEndOf, 32);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintStart_toStartOf, 33);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintEnd_toStartOf, 10);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintEnd_toEndOf, 9);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_goneMarginLeft, 13);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_goneMarginTop, 16);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_goneMarginRight, 14);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_goneMarginBottom, 11);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_goneMarginStart, 15);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_goneMarginEnd, 12);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintVertical_weight, 40);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintHorizontal_weight, 39);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintHorizontal_chainStyle, 41);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintVertical_chainStyle, 42);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintHorizontal_bias, 20);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintVertical_bias, 37);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintDimensionRatio, 5);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintLeft_creator, 75);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintTop_creator, 75);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintRight_creator, 75);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintBottom_creator, 75);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintBaseline_creator, 75);
        f546c.append(C0061g.C0063b.ConstraintSet_android_layout_marginLeft, 24);
        f546c.append(C0061g.C0063b.ConstraintSet_android_layout_marginRight, 28);
        f546c.append(C0061g.C0063b.ConstraintSet_android_layout_marginStart, 31);
        f546c.append(C0061g.C0063b.ConstraintSet_android_layout_marginEnd, 8);
        f546c.append(C0061g.C0063b.ConstraintSet_android_layout_marginTop, 34);
        f546c.append(C0061g.C0063b.ConstraintSet_android_layout_marginBottom, 2);
        f546c.append(C0061g.C0063b.ConstraintSet_android_layout_width, 23);
        f546c.append(C0061g.C0063b.ConstraintSet_android_layout_height, 21);
        f546c.append(C0061g.C0063b.ConstraintSet_android_visibility, 22);
        f546c.append(C0061g.C0063b.ConstraintSet_android_alpha, 43);
        f546c.append(C0061g.C0063b.ConstraintSet_android_elevation, 44);
        f546c.append(C0061g.C0063b.ConstraintSet_android_rotationX, 45);
        f546c.append(C0061g.C0063b.ConstraintSet_android_rotationY, 46);
        f546c.append(C0061g.C0063b.ConstraintSet_android_rotation, 60);
        f546c.append(C0061g.C0063b.ConstraintSet_android_scaleX, 47);
        f546c.append(C0061g.C0063b.ConstraintSet_android_scaleY, 48);
        f546c.append(C0061g.C0063b.ConstraintSet_android_transformPivotX, 49);
        f546c.append(C0061g.C0063b.ConstraintSet_android_transformPivotY, 50);
        f546c.append(C0061g.C0063b.ConstraintSet_android_translationX, 51);
        f546c.append(C0061g.C0063b.ConstraintSet_android_translationY, 52);
        f546c.append(C0061g.C0063b.ConstraintSet_android_translationZ, 53);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintWidth_default, 54);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintHeight_default, 55);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintWidth_max, 56);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintHeight_max, 57);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintWidth_min, 58);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintHeight_min, 59);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintCircle, 61);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintCircleRadius, 62);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintCircleAngle, 63);
        f546c.append(C0061g.C0063b.ConstraintSet_android_id, 38);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintWidth_percent, 69);
        f546c.append(C0061g.C0063b.ConstraintSet_layout_constraintHeight_percent, 70);
        f546c.append(C0061g.C0063b.ConstraintSet_chainUseRtl, 71);
        f546c.append(C0061g.C0063b.ConstraintSet_barrierDirection, 72);
        f546c.append(C0061g.C0063b.ConstraintSet_constraint_referenced_ids, 73);
        f546c.append(C0061g.C0063b.ConstraintSet_barrierAllowsGoneWidgets, 74);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConstraintSet.java */
    /* renamed from: android.support.constraint.c$a */
    /* loaded from: classes.dex */
    public static class C0058a {

        /* renamed from: A */
        public int f548A;

        /* renamed from: B */
        public int f549B;

        /* renamed from: C */
        public int f550C;

        /* renamed from: D */
        public int f551D;

        /* renamed from: E */
        public int f552E;

        /* renamed from: F */
        public int f553F;

        /* renamed from: G */
        public int f554G;

        /* renamed from: H */
        public int f555H;

        /* renamed from: I */
        public int f556I;

        /* renamed from: J */
        public int f557J;

        /* renamed from: K */
        public int f558K;

        /* renamed from: L */
        public int f559L;

        /* renamed from: M */
        public int f560M;

        /* renamed from: N */
        public int f561N;

        /* renamed from: O */
        public int f562O;

        /* renamed from: P */
        public int f563P;

        /* renamed from: Q */
        public float f564Q;

        /* renamed from: R */
        public float f565R;

        /* renamed from: S */
        public int f566S;

        /* renamed from: T */
        public int f567T;

        /* renamed from: U */
        public float f568U;

        /* renamed from: V */
        public boolean f569V;

        /* renamed from: W */
        public float f570W;

        /* renamed from: X */
        public float f571X;

        /* renamed from: Y */
        public float f572Y;

        /* renamed from: Z */
        public float f573Z;

        /* renamed from: a */
        boolean f574a;

        /* renamed from: aa */
        public float f575aa;

        /* renamed from: ab */
        public float f576ab;

        /* renamed from: ac */
        public float f577ac;

        /* renamed from: ad */
        public float f578ad;

        /* renamed from: ae */
        public float f579ae;

        /* renamed from: af */
        public float f580af;

        /* renamed from: ag */
        public float f581ag;

        /* renamed from: ah */
        public boolean f582ah;

        /* renamed from: ai */
        public boolean f583ai;

        /* renamed from: aj */
        public int f584aj;

        /* renamed from: ak */
        public int f585ak;

        /* renamed from: al */
        public int f586al;

        /* renamed from: am */
        public int f587am;

        /* renamed from: an */
        public int f588an;

        /* renamed from: ao */
        public int f589ao;

        /* renamed from: ap */
        public float f590ap;

        /* renamed from: aq */
        public float f591aq;

        /* renamed from: ar */
        public boolean f592ar;

        /* renamed from: as */
        public int f593as;

        /* renamed from: at */
        public int f594at;

        /* renamed from: au */
        public int[] f595au;

        /* renamed from: av */
        public String f596av;

        /* renamed from: b */
        public int f597b;

        /* renamed from: c */
        public int f598c;

        /* renamed from: d */
        int f599d;

        /* renamed from: e */
        public int f600e;

        /* renamed from: f */
        public int f601f;

        /* renamed from: g */
        public float f602g;

        /* renamed from: h */
        public int f603h;

        /* renamed from: i */
        public int f604i;

        /* renamed from: j */
        public int f605j;

        /* renamed from: k */
        public int f606k;

        /* renamed from: l */
        public int f607l;

        /* renamed from: m */
        public int f608m;

        /* renamed from: n */
        public int f609n;

        /* renamed from: o */
        public int f610o;

        /* renamed from: p */
        public int f611p;

        /* renamed from: q */
        public int f612q;

        /* renamed from: r */
        public int f613r;

        /* renamed from: s */
        public int f614s;

        /* renamed from: t */
        public int f615t;

        /* renamed from: u */
        public float f616u;

        /* renamed from: v */
        public float f617v;

        /* renamed from: w */
        public String f618w;

        /* renamed from: x */
        public int f619x;

        /* renamed from: y */
        public int f620y;

        /* renamed from: z */
        public float f621z;

        private C0058a() {
            this.f574a = false;
            this.f600e = -1;
            this.f601f = -1;
            this.f602g = -1.0f;
            this.f603h = -1;
            this.f604i = -1;
            this.f605j = -1;
            this.f606k = -1;
            this.f607l = -1;
            this.f608m = -1;
            this.f609n = -1;
            this.f610o = -1;
            this.f611p = -1;
            this.f612q = -1;
            this.f613r = -1;
            this.f614s = -1;
            this.f615t = -1;
            this.f616u = 0.5f;
            this.f617v = 0.5f;
            this.f618w = null;
            this.f619x = -1;
            this.f620y = 0;
            this.f621z = 0.0f;
            this.f548A = -1;
            this.f549B = -1;
            this.f550C = -1;
            this.f551D = -1;
            this.f552E = -1;
            this.f553F = -1;
            this.f554G = -1;
            this.f555H = -1;
            this.f556I = -1;
            this.f557J = 0;
            this.f558K = -1;
            this.f559L = -1;
            this.f560M = -1;
            this.f561N = -1;
            this.f562O = -1;
            this.f563P = -1;
            this.f564Q = 0.0f;
            this.f565R = 0.0f;
            this.f566S = 0;
            this.f567T = 0;
            this.f568U = 1.0f;
            this.f569V = false;
            this.f570W = 0.0f;
            this.f571X = 0.0f;
            this.f572Y = 0.0f;
            this.f573Z = 0.0f;
            this.f575aa = 1.0f;
            this.f576ab = 1.0f;
            this.f577ac = Float.NaN;
            this.f578ad = Float.NaN;
            this.f579ae = 0.0f;
            this.f580af = 0.0f;
            this.f581ag = 0.0f;
            this.f582ah = false;
            this.f583ai = false;
            this.f584aj = 0;
            this.f585ak = 0;
            this.f586al = -1;
            this.f587am = -1;
            this.f588an = -1;
            this.f589ao = -1;
            this.f590ap = 1.0f;
            this.f591aq = 1.0f;
            this.f592ar = false;
            this.f593as = -1;
            this.f594at = -1;
        }

        /* renamed from: a */
        public C0058a clone() {
            C0058a aVar = new C0058a();
            aVar.f574a = this.f574a;
            aVar.f597b = this.f597b;
            aVar.f598c = this.f598c;
            aVar.f600e = this.f600e;
            aVar.f601f = this.f601f;
            aVar.f602g = this.f602g;
            aVar.f603h = this.f603h;
            aVar.f604i = this.f604i;
            aVar.f605j = this.f605j;
            aVar.f606k = this.f606k;
            aVar.f607l = this.f607l;
            aVar.f608m = this.f608m;
            aVar.f609n = this.f609n;
            aVar.f610o = this.f610o;
            aVar.f611p = this.f611p;
            aVar.f612q = this.f612q;
            aVar.f613r = this.f613r;
            aVar.f614s = this.f614s;
            aVar.f615t = this.f615t;
            aVar.f616u = this.f616u;
            aVar.f617v = this.f617v;
            aVar.f618w = this.f618w;
            aVar.f548A = this.f548A;
            aVar.f549B = this.f549B;
            aVar.f616u = this.f616u;
            aVar.f616u = this.f616u;
            aVar.f616u = this.f616u;
            aVar.f616u = this.f616u;
            aVar.f616u = this.f616u;
            aVar.f550C = this.f550C;
            aVar.f551D = this.f551D;
            aVar.f552E = this.f552E;
            aVar.f553F = this.f553F;
            aVar.f554G = this.f554G;
            aVar.f555H = this.f555H;
            aVar.f556I = this.f556I;
            aVar.f557J = this.f557J;
            aVar.f558K = this.f558K;
            aVar.f559L = this.f559L;
            aVar.f560M = this.f560M;
            aVar.f561N = this.f561N;
            aVar.f562O = this.f562O;
            aVar.f563P = this.f563P;
            aVar.f564Q = this.f564Q;
            aVar.f565R = this.f565R;
            aVar.f566S = this.f566S;
            aVar.f567T = this.f567T;
            aVar.f568U = this.f568U;
            aVar.f569V = this.f569V;
            aVar.f570W = this.f570W;
            aVar.f571X = this.f571X;
            aVar.f572Y = this.f572Y;
            aVar.f573Z = this.f573Z;
            aVar.f575aa = this.f575aa;
            aVar.f576ab = this.f576ab;
            aVar.f577ac = this.f577ac;
            aVar.f578ad = this.f578ad;
            aVar.f579ae = this.f579ae;
            aVar.f580af = this.f580af;
            aVar.f581ag = this.f581ag;
            aVar.f582ah = this.f582ah;
            aVar.f583ai = this.f583ai;
            aVar.f584aj = this.f584aj;
            aVar.f585ak = this.f585ak;
            aVar.f586al = this.f586al;
            aVar.f587am = this.f587am;
            aVar.f588an = this.f588an;
            aVar.f589ao = this.f589ao;
            aVar.f590ap = this.f590ap;
            aVar.f591aq = this.f591aq;
            aVar.f593as = this.f593as;
            aVar.f594at = this.f594at;
            int[] iArr = this.f595au;
            if (iArr != null) {
                aVar.f595au = Arrays.copyOf(iArr, iArr.length);
            }
            aVar.f619x = this.f619x;
            aVar.f620y = this.f620y;
            aVar.f621z = this.f621z;
            aVar.f592ar = this.f592ar;
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m25827a(ConstraintHelper bVar, int i, Constraints.C0059a aVar) {
            m25829a(i, aVar);
            if (bVar instanceof Barrier) {
                this.f594at = 1;
                Barrier aVar2 = (Barrier) bVar;
                this.f593as = aVar2.getType();
                this.f595au = aVar2.getReferencedIds();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m25829a(int i, Constraints.C0059a aVar) {
            m25830a(i, (ConstraintLayout.C0042a) aVar);
            this.f568U = aVar.f623an;
            this.f571X = aVar.f626aq;
            this.f572Y = aVar.f627ar;
            this.f573Z = aVar.f628as;
            this.f575aa = aVar.f629at;
            this.f576ab = aVar.f630au;
            this.f577ac = aVar.f631av;
            this.f578ad = aVar.f632aw;
            this.f579ae = aVar.f633ax;
            this.f580af = aVar.f634ay;
            this.f581ag = aVar.f635az;
            this.f570W = aVar.f625ap;
            this.f569V = aVar.f624ao;
        }

        /* renamed from: a */
        private void m25830a(int i, ConstraintLayout.C0042a aVar) {
            this.f599d = i;
            this.f603h = aVar.f221d;
            this.f604i = aVar.f222e;
            this.f605j = aVar.f223f;
            this.f606k = aVar.f224g;
            this.f607l = aVar.f225h;
            this.f608m = aVar.f226i;
            this.f609n = aVar.f227j;
            this.f610o = aVar.f228k;
            this.f611p = aVar.f229l;
            this.f612q = aVar.f233p;
            this.f613r = aVar.f234q;
            this.f614s = aVar.f235r;
            this.f615t = aVar.f236s;
            this.f616u = aVar.f243z;
            this.f617v = aVar.f179A;
            this.f618w = aVar.f180B;
            this.f619x = aVar.f230m;
            this.f620y = aVar.f231n;
            this.f621z = aVar.f232o;
            this.f548A = aVar.f195Q;
            this.f549B = aVar.f196R;
            this.f550C = aVar.f197S;
            this.f602g = aVar.f220c;
            this.f600e = aVar.f205a;
            this.f601f = aVar.f219b;
            this.f597b = aVar.width;
            this.f598c = aVar.height;
            this.f551D = aVar.leftMargin;
            this.f552E = aVar.rightMargin;
            this.f553F = aVar.topMargin;
            this.f554G = aVar.bottomMargin;
            this.f564Q = aVar.f184F;
            this.f565R = aVar.f183E;
            this.f567T = aVar.f186H;
            this.f566S = aVar.f185G;
            this.f582ah = aVar.f198T;
            this.f583ai = aVar.f199U;
            this.f584aj = aVar.f187I;
            this.f585ak = aVar.f188J;
            this.f582ah = aVar.f198T;
            this.f586al = aVar.f191M;
            this.f587am = aVar.f192N;
            this.f588an = aVar.f189K;
            this.f589ao = aVar.f190L;
            this.f590ap = aVar.f193O;
            this.f591aq = aVar.f194P;
            if (Build.VERSION.SDK_INT >= 17) {
                this.f555H = aVar.getMarginEnd();
                this.f556I = aVar.getMarginStart();
            }
        }

        /* renamed from: a */
        public void m25828a(ConstraintLayout.C0042a aVar) {
            aVar.f221d = this.f603h;
            aVar.f222e = this.f604i;
            aVar.f223f = this.f605j;
            aVar.f224g = this.f606k;
            aVar.f225h = this.f607l;
            aVar.f226i = this.f608m;
            aVar.f227j = this.f609n;
            aVar.f228k = this.f610o;
            aVar.f229l = this.f611p;
            aVar.f233p = this.f612q;
            aVar.f234q = this.f613r;
            aVar.f235r = this.f614s;
            aVar.f236s = this.f615t;
            aVar.leftMargin = this.f551D;
            aVar.rightMargin = this.f552E;
            aVar.topMargin = this.f553F;
            aVar.bottomMargin = this.f554G;
            aVar.f241x = this.f563P;
            aVar.f242y = this.f562O;
            aVar.f243z = this.f616u;
            aVar.f179A = this.f617v;
            aVar.f230m = this.f619x;
            aVar.f231n = this.f620y;
            aVar.f232o = this.f621z;
            aVar.f180B = this.f618w;
            aVar.f195Q = this.f548A;
            aVar.f196R = this.f549B;
            aVar.f184F = this.f564Q;
            aVar.f183E = this.f565R;
            aVar.f186H = this.f567T;
            aVar.f185G = this.f566S;
            aVar.f198T = this.f582ah;
            aVar.f199U = this.f583ai;
            aVar.f187I = this.f584aj;
            aVar.f188J = this.f585ak;
            aVar.f191M = this.f586al;
            aVar.f192N = this.f587am;
            aVar.f189K = this.f588an;
            aVar.f190L = this.f589ao;
            aVar.f193O = this.f590ap;
            aVar.f194P = this.f591aq;
            aVar.f197S = this.f550C;
            aVar.f220c = this.f602g;
            aVar.f205a = this.f600e;
            aVar.f219b = this.f601f;
            aVar.width = this.f597b;
            aVar.height = this.f598c;
            if (Build.VERSION.SDK_INT >= 17) {
                aVar.setMarginStart(this.f556I);
                aVar.setMarginEnd(this.f555H);
            }
            aVar.m26114a();
        }
    }

    /* renamed from: a */
    public void m25833a(Constraints dVar) {
        int childCount = dVar.getChildCount();
        this.f547b.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = dVar.getChildAt(i);
            Constraints.C0059a aVar = (Constraints.C0059a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (id != -1) {
                if (!this.f547b.containsKey(Integer.valueOf(id))) {
                    this.f547b.put(Integer.valueOf(id), new C0058a());
                }
                C0058a aVar2 = this.f547b.get(Integer.valueOf(id));
                if (childAt instanceof ConstraintHelper) {
                    aVar2.m25827a((ConstraintHelper) childAt, id, aVar);
                }
                aVar2.m25829a(id, aVar);
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25835a(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f547b.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (id != -1) {
                if (this.f547b.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    C0058a aVar = this.f547b.get(Integer.valueOf(id));
                    if (childAt instanceof Barrier) {
                        aVar.f594at = 1;
                    }
                    if (aVar.f594at != -1 && aVar.f594at == 1) {
                        Barrier aVar2 = (Barrier) childAt;
                        aVar2.setId(id);
                        aVar2.setType(aVar.f593as);
                        aVar2.setAllowsGoneWidget(aVar.f592ar);
                        if (aVar.f595au != null) {
                            aVar2.setReferencedIds(aVar.f595au);
                        } else if (aVar.f596av != null) {
                            aVar.f595au = m25832a(aVar2, aVar.f596av);
                            aVar2.setReferencedIds(aVar.f595au);
                        }
                    }
                    ConstraintLayout.C0042a aVar3 = (ConstraintLayout.C0042a) childAt.getLayoutParams();
                    aVar.m25828a(aVar3);
                    childAt.setLayoutParams(aVar3);
                    childAt.setVisibility(aVar.f557J);
                    if (Build.VERSION.SDK_INT >= 17) {
                        childAt.setAlpha(aVar.f568U);
                        childAt.setRotation(aVar.f571X);
                        childAt.setRotationX(aVar.f572Y);
                        childAt.setRotationY(aVar.f573Z);
                        childAt.setScaleX(aVar.f575aa);
                        childAt.setScaleY(aVar.f576ab);
                        if (!Float.isNaN(aVar.f577ac)) {
                            childAt.setPivotX(aVar.f577ac);
                        }
                        if (!Float.isNaN(aVar.f578ad)) {
                            childAt.setPivotY(aVar.f578ad);
                        }
                        childAt.setTranslationX(aVar.f579ae);
                        childAt.setTranslationY(aVar.f580af);
                        if (Build.VERSION.SDK_INT >= 21) {
                            childAt.setTranslationZ(aVar.f581ag);
                            if (aVar.f569V) {
                                childAt.setElevation(aVar.f570W);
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
            C0058a aVar4 = this.f547b.get(num);
            if (aVar4.f594at != -1 && aVar4.f594at == 1) {
                Barrier aVar5 = new Barrier(constraintLayout.getContext());
                aVar5.setId(num.intValue());
                if (aVar4.f595au != null) {
                    aVar5.setReferencedIds(aVar4.f595au);
                } else if (aVar4.f596av != null) {
                    aVar4.f595au = m25832a(aVar5, aVar4.f596av);
                    aVar5.setReferencedIds(aVar4.f595au);
                }
                aVar5.setType(aVar4.f593as);
                ConstraintLayout.C0042a generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                aVar5.m25844a();
                aVar4.m25828a(generateDefaultLayoutParams);
                constraintLayout.addView(aVar5, generateDefaultLayoutParams);
            }
            if (aVar4.f574a) {
                C0060e eVar = new C0060e(constraintLayout.getContext());
                eVar.setId(num.intValue());
                ConstraintLayout.C0042a generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                aVar4.m25828a(generateDefaultLayoutParams2);
                constraintLayout.addView(eVar, generateDefaultLayoutParams2);
            }
        }
    }

    /* renamed from: a */
    public void m25838a(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType != 0) {
                    switch (eventType) {
                        case 2:
                            String name = xml.getName();
                            C0058a a = m25837a(context, Xml.asAttributeSet(xml));
                            if (name.equalsIgnoreCase("Guideline")) {
                                a.f574a = true;
                            }
                            this.f547b.put(Integer.valueOf(a.f599d), a);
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
    private static int m25836a(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* renamed from: a */
    private C0058a m25837a(Context context, AttributeSet attributeSet) {
        C0058a aVar = new C0058a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0061g.C0063b.ConstraintSet);
        m25834a(aVar, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    /* renamed from: a */
    private void m25834a(C0058a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            int i2 = f546c.get(index);
            switch (i2) {
                case 1:
                    aVar.f611p = m25836a(typedArray, index, aVar.f611p);
                    break;
                case 2:
                    aVar.f554G = typedArray.getDimensionPixelSize(index, aVar.f554G);
                    break;
                case 3:
                    aVar.f610o = m25836a(typedArray, index, aVar.f610o);
                    break;
                case 4:
                    aVar.f609n = m25836a(typedArray, index, aVar.f609n);
                    break;
                case 5:
                    aVar.f618w = typedArray.getString(index);
                    break;
                case 6:
                    aVar.f548A = typedArray.getDimensionPixelOffset(index, aVar.f548A);
                    break;
                case 7:
                    aVar.f549B = typedArray.getDimensionPixelOffset(index, aVar.f549B);
                    break;
                case 8:
                    aVar.f555H = typedArray.getDimensionPixelSize(index, aVar.f555H);
                    break;
                case 9:
                    aVar.f615t = m25836a(typedArray, index, aVar.f615t);
                    break;
                case 10:
                    aVar.f614s = m25836a(typedArray, index, aVar.f614s);
                    break;
                case 11:
                    aVar.f561N = typedArray.getDimensionPixelSize(index, aVar.f561N);
                    break;
                case 12:
                    aVar.f562O = typedArray.getDimensionPixelSize(index, aVar.f562O);
                    break;
                case 13:
                    aVar.f558K = typedArray.getDimensionPixelSize(index, aVar.f558K);
                    break;
                case 14:
                    aVar.f560M = typedArray.getDimensionPixelSize(index, aVar.f560M);
                    break;
                case 15:
                    aVar.f563P = typedArray.getDimensionPixelSize(index, aVar.f563P);
                    break;
                case 16:
                    aVar.f559L = typedArray.getDimensionPixelSize(index, aVar.f559L);
                    break;
                case 17:
                    aVar.f600e = typedArray.getDimensionPixelOffset(index, aVar.f600e);
                    break;
                case 18:
                    aVar.f601f = typedArray.getDimensionPixelOffset(index, aVar.f601f);
                    break;
                case 19:
                    aVar.f602g = typedArray.getFloat(index, aVar.f602g);
                    break;
                case 20:
                    aVar.f616u = typedArray.getFloat(index, aVar.f616u);
                    break;
                case 21:
                    aVar.f598c = typedArray.getLayoutDimension(index, aVar.f598c);
                    break;
                case 22:
                    aVar.f557J = typedArray.getInt(index, aVar.f557J);
                    aVar.f557J = f545a[aVar.f557J];
                    break;
                case 23:
                    aVar.f597b = typedArray.getLayoutDimension(index, aVar.f597b);
                    break;
                case 24:
                    aVar.f551D = typedArray.getDimensionPixelSize(index, aVar.f551D);
                    break;
                case 25:
                    aVar.f603h = m25836a(typedArray, index, aVar.f603h);
                    break;
                case 26:
                    aVar.f604i = m25836a(typedArray, index, aVar.f604i);
                    break;
                case 27:
                    aVar.f550C = typedArray.getInt(index, aVar.f550C);
                    break;
                case 28:
                    aVar.f552E = typedArray.getDimensionPixelSize(index, aVar.f552E);
                    break;
                case 29:
                    aVar.f605j = m25836a(typedArray, index, aVar.f605j);
                    break;
                case 30:
                    aVar.f606k = m25836a(typedArray, index, aVar.f606k);
                    break;
                case 31:
                    aVar.f556I = typedArray.getDimensionPixelSize(index, aVar.f556I);
                    break;
                case 32:
                    aVar.f612q = m25836a(typedArray, index, aVar.f612q);
                    break;
                case 33:
                    aVar.f613r = m25836a(typedArray, index, aVar.f613r);
                    break;
                case 34:
                    aVar.f553F = typedArray.getDimensionPixelSize(index, aVar.f553F);
                    break;
                case 35:
                    aVar.f608m = m25836a(typedArray, index, aVar.f608m);
                    break;
                case 36:
                    aVar.f607l = m25836a(typedArray, index, aVar.f607l);
                    break;
                case 37:
                    aVar.f617v = typedArray.getFloat(index, aVar.f617v);
                    break;
                case 38:
                    aVar.f599d = typedArray.getResourceId(index, aVar.f599d);
                    break;
                case 39:
                    aVar.f565R = typedArray.getFloat(index, aVar.f565R);
                    break;
                case 40:
                    aVar.f564Q = typedArray.getFloat(index, aVar.f564Q);
                    break;
                case 41:
                    aVar.f566S = typedArray.getInt(index, aVar.f566S);
                    break;
                case 42:
                    aVar.f567T = typedArray.getInt(index, aVar.f567T);
                    break;
                case 43:
                    aVar.f568U = typedArray.getFloat(index, aVar.f568U);
                    break;
                case 44:
                    aVar.f569V = true;
                    aVar.f570W = typedArray.getDimension(index, aVar.f570W);
                    break;
                case 45:
                    aVar.f572Y = typedArray.getFloat(index, aVar.f572Y);
                    break;
                case 46:
                    aVar.f573Z = typedArray.getFloat(index, aVar.f573Z);
                    break;
                case 47:
                    aVar.f575aa = typedArray.getFloat(index, aVar.f575aa);
                    break;
                case 48:
                    aVar.f576ab = typedArray.getFloat(index, aVar.f576ab);
                    break;
                case 49:
                    aVar.f577ac = typedArray.getFloat(index, aVar.f577ac);
                    break;
                case 50:
                    aVar.f578ad = typedArray.getFloat(index, aVar.f578ad);
                    break;
                case 51:
                    aVar.f579ae = typedArray.getDimension(index, aVar.f579ae);
                    break;
                case 52:
                    aVar.f580af = typedArray.getDimension(index, aVar.f580af);
                    break;
                case 53:
                    aVar.f581ag = typedArray.getDimension(index, aVar.f581ag);
                    break;
                default:
                    switch (i2) {
                        case 60:
                            aVar.f571X = typedArray.getFloat(index, aVar.f571X);
                            continue;
                        case 61:
                            aVar.f619x = m25836a(typedArray, index, aVar.f619x);
                            continue;
                        case 62:
                            aVar.f620y = typedArray.getDimensionPixelSize(index, aVar.f620y);
                            continue;
                        case 63:
                            aVar.f621z = typedArray.getFloat(index, aVar.f621z);
                            continue;
                        default:
                            switch (i2) {
                                case 69:
                                    aVar.f590ap = typedArray.getFloat(index, 1.0f);
                                    continue;
                                case 70:
                                    aVar.f591aq = typedArray.getFloat(index, 1.0f);
                                    continue;
                                case 71:
                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                    continue;
                                case 72:
                                    aVar.f593as = typedArray.getInt(index, aVar.f593as);
                                    continue;
                                case 73:
                                    aVar.f596av = typedArray.getString(index);
                                    continue;
                                case 74:
                                    aVar.f592ar = typedArray.getBoolean(index, aVar.f592ar);
                                    continue;
                                case 75:
                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f546c.get(index));
                                    continue;
                                default:
                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f546c.get(index));
                                    continue;
                                    continue;
                            }
                    }
            }
        }
    }

    /* renamed from: a */
    private int[] m25832a(View view, String str) {
        int i;
        Object designInformation;
        String[] split = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i2 = 0;
        for (String str2 : split) {
            String trim = str2.trim();
            try {
                i = C0061g.C0062a.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) view.getParent()).getDesignInformation(0, trim)) != null && (designInformation instanceof Integer)) {
                i = ((Integer) designInformation).intValue();
            }
            i2++;
            iArr[i2] = i;
        }
        return i2 != split.length ? Arrays.copyOf(iArr, i2) : iArr;
    }
}
