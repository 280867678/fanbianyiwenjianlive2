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
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.widget.C0220R;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class ConstraintSet {

    /* renamed from: a */
    public static final int[] f2774a = {0, 4, 8};

    /* renamed from: b */
    public static SparseIntArray f2775b = new SparseIntArray();

    /* renamed from: c */
    public boolean f2776c;

    /* renamed from: d */
    public HashMap<String, ConstraintAttribute> f2777d = new HashMap<>();

    /* renamed from: e */
    public boolean f2778e = true;

    /* renamed from: f */
    public HashMap<Integer, Constraint> f2779f = new HashMap<>();

    /* loaded from: classes.dex */
    public static class Constraint {

        /* renamed from: a */
        public int f2780a;

        /* renamed from: b */
        public final PropertySet f2781b = new PropertySet();

        /* renamed from: c */
        public final Motion f2782c = new Motion();

        /* renamed from: d */
        public final Layout f2783d = new Layout();

        /* renamed from: e */
        public final Transform f2784e = new Transform();

        /* renamed from: f */
        public HashMap<String, ConstraintAttribute> f2785f = new HashMap<>();

        public Constraint clone() {
            Constraint constraint = new Constraint();
            constraint.f2783d.m40462a(this.f2783d);
            constraint.f2782c.m40460a(this.f2782c);
            constraint.f2781b.m40458a(this.f2781b);
            constraint.f2784e.m40456a(this.f2784e);
            constraint.f2780a = this.f2780a;
            return constraint;
        }

        /* renamed from: a */
        public final void m40468a(ConstraintHelper constraintHelper, int i, Constraints.LayoutParams layoutParams) {
            m40469a(i, layoutParams);
            if (constraintHelper instanceof Barrier) {
                Layout layout = this.f2783d;
                layout.f2821ea = 1;
                Barrier barrier = (Barrier) constraintHelper;
                layout.f2817ca = barrier.getType();
                this.f2783d.f2823fa = barrier.getReferencedIds();
                this.f2783d.f2819da = barrier.getMargin();
            }
        }

        /* renamed from: a */
        public final void m40469a(int i, Constraints.LayoutParams layoutParams) {
            m40470a(i, (ConstraintLayout.LayoutParams) layoutParams);
            this.f2781b.f2860d = layoutParams.f2879pa;
            Transform transform = this.f2784e;
            transform.f2864c = layoutParams.f2882sa;
            transform.f2865d = layoutParams.f2883ta;
            transform.f2866e = layoutParams.f2884ua;
            transform.f2867f = layoutParams.f2885va;
            transform.f2868g = layoutParams.f2886wa;
            transform.f2869h = layoutParams.f2887xa;
            transform.f2870i = layoutParams.f2888ya;
            transform.f2871j = layoutParams.f2889za;
            transform.f2872k = layoutParams.f2877Aa;
            transform.f2873l = layoutParams.f2878Ba;
            transform.f2875n = layoutParams.f2881ra;
            transform.f2874m = layoutParams.f2880qa;
        }

        /* renamed from: a */
        public final void m40470a(int i, ConstraintLayout.LayoutParams layoutParams) {
            this.f2780a = i;
            Layout layout = this.f2783d;
            layout.f2828i = layoutParams.f2714d;
            layout.f2830j = layoutParams.f2716e;
            layout.f2832k = layoutParams.f2718f;
            layout.f2834l = layoutParams.f2720g;
            layout.f2835m = layoutParams.f2722h;
            layout.f2836n = layoutParams.f2724i;
            layout.f2837o = layoutParams.f2726j;
            layout.f2838p = layoutParams.f2728k;
            layout.f2839q = layoutParams.f2730l;
            layout.f2840r = layoutParams.f2738p;
            layout.f2841s = layoutParams.f2739q;
            layout.f2842t = layoutParams.f2740r;
            layout.f2843u = layoutParams.f2741s;
            layout.f2844v = layoutParams.f2748z;
            layout.f2845w = layoutParams.f2682A;
            layout.f2846x = layoutParams.f2683B;
            layout.f2847y = layoutParams.f2732m;
            layout.f2848z = layoutParams.f2734n;
            layout.f2787A = layoutParams.f2736o;
            layout.f2788B = layoutParams.f2698Q;
            layout.f2789C = layoutParams.f2699R;
            layout.f2790D = layoutParams.f2700S;
            layout.f2826h = layoutParams.f2712c;
            layout.f2822f = layoutParams.f2708a;
            layout.f2824g = layoutParams.f2710b;
            layout.f2818d = ((ViewGroup.MarginLayoutParams) layoutParams).width;
            this.f2783d.f2820e = ((ViewGroup.MarginLayoutParams) layoutParams).height;
            Layout layout2 = this.f2783d;
            layout2.f2791E = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            layout2.f2792F = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            layout2.f2793G = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            layout2.f2794H = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            layout2.f2803Q = layoutParams.f2687F;
            layout2.f2804R = layoutParams.f2686E;
            layout2.f2806T = layoutParams.f2689H;
            layout2.f2805S = layoutParams.f2688G;
            layout2.f2829ia = layoutParams.f2701T;
            layout2.f2831ja = layoutParams.f2702U;
            layout2.f2807U = layoutParams.f2690I;
            layout2.f2808V = layoutParams.f2691J;
            layout2.f2809W = layoutParams.f2694M;
            layout2.f2810X = layoutParams.f2695N;
            layout2.f2811Y = layoutParams.f2692K;
            layout2.f2812Z = layoutParams.f2693L;
            layout2.f2813aa = layoutParams.f2696O;
            layout2.f2815ba = layoutParams.f2697P;
            layout2.f2827ha = layoutParams.f2703V;
            layout2.f2798L = layoutParams.f2743u;
            layout2.f2800N = layoutParams.f2745w;
            layout2.f2797K = layoutParams.f2742t;
            layout2.f2799M = layoutParams.f2744v;
            layout2.f2802P = layoutParams.f2746x;
            layout2.f2801O = layoutParams.f2747y;
            if (Build.VERSION.SDK_INT >= 17) {
                layout2.f2795I = layoutParams.getMarginEnd();
                this.f2783d.f2796J = layoutParams.getMarginStart();
            }
        }

        /* renamed from: a */
        public void m40467a(ConstraintLayout.LayoutParams layoutParams) {
            Layout layout = this.f2783d;
            layoutParams.f2714d = layout.f2828i;
            layoutParams.f2716e = layout.f2830j;
            layoutParams.f2718f = layout.f2832k;
            layoutParams.f2720g = layout.f2834l;
            layoutParams.f2722h = layout.f2835m;
            layoutParams.f2724i = layout.f2836n;
            layoutParams.f2726j = layout.f2837o;
            layoutParams.f2728k = layout.f2838p;
            layoutParams.f2730l = layout.f2839q;
            layoutParams.f2738p = layout.f2840r;
            layoutParams.f2739q = layout.f2841s;
            layoutParams.f2740r = layout.f2842t;
            layoutParams.f2741s = layout.f2843u;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = layout.f2791E;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = layout.f2792F;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = layout.f2793G;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = layout.f2794H;
            layoutParams.f2746x = layout.f2802P;
            layoutParams.f2747y = layout.f2801O;
            layoutParams.f2743u = layout.f2798L;
            layoutParams.f2745w = layout.f2800N;
            layoutParams.f2748z = layout.f2844v;
            layoutParams.f2682A = layout.f2845w;
            layoutParams.f2732m = layout.f2847y;
            layoutParams.f2734n = layout.f2848z;
            layoutParams.f2736o = layout.f2787A;
            layoutParams.f2683B = layout.f2846x;
            layoutParams.f2698Q = layout.f2788B;
            layoutParams.f2699R = layout.f2789C;
            layoutParams.f2687F = layout.f2803Q;
            layoutParams.f2686E = layout.f2804R;
            layoutParams.f2689H = layout.f2806T;
            layoutParams.f2688G = layout.f2805S;
            layoutParams.f2701T = layout.f2829ia;
            layoutParams.f2702U = layout.f2831ja;
            layoutParams.f2690I = layout.f2807U;
            layoutParams.f2691J = layout.f2808V;
            layoutParams.f2694M = layout.f2809W;
            layoutParams.f2695N = layout.f2810X;
            layoutParams.f2692K = layout.f2811Y;
            layoutParams.f2693L = layout.f2812Z;
            layoutParams.f2696O = layout.f2813aa;
            layoutParams.f2697P = layout.f2815ba;
            layoutParams.f2700S = layout.f2790D;
            layoutParams.f2712c = layout.f2826h;
            layoutParams.f2708a = layout.f2822f;
            layoutParams.f2710b = layout.f2824g;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = layout.f2818d;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = layout.f2820e;
            String str = layout.f2827ha;
            if (str != null) {
                layoutParams.f2703V = str;
            }
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams.setMarginStart(this.f2783d.f2796J);
                layoutParams.setMarginEnd(this.f2783d.f2795I);
            }
            layoutParams.m40511c();
        }
    }

    static {
        f2775b.append(C0220R.styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintLeft_toRightOf, 26);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintRight_toLeftOf, 29);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintRight_toRightOf, 30);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintTop_toTopOf, 36);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintTop_toBottomOf, 35);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintBottom_toTopOf, 4);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        f2775b.append(C0220R.styleable.Constraint_layout_editor_absoluteX, 6);
        f2775b.append(C0220R.styleable.Constraint_layout_editor_absoluteY, 7);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintGuide_begin, 17);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintGuide_end, 18);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintGuide_percent, 19);
        f2775b.append(C0220R.styleable.Constraint_android_orientation, 27);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintStart_toEndOf, 32);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintStart_toStartOf, 33);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintEnd_toStartOf, 10);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintEnd_toEndOf, 9);
        f2775b.append(C0220R.styleable.Constraint_layout_goneMarginLeft, 13);
        f2775b.append(C0220R.styleable.Constraint_layout_goneMarginTop, 16);
        f2775b.append(C0220R.styleable.Constraint_layout_goneMarginRight, 14);
        f2775b.append(C0220R.styleable.Constraint_layout_goneMarginBottom, 11);
        f2775b.append(C0220R.styleable.Constraint_layout_goneMarginStart, 15);
        f2775b.append(C0220R.styleable.Constraint_layout_goneMarginEnd, 12);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintVertical_weight, 40);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintHorizontal_weight, 39);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintHorizontal_chainStyle, 41);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintVertical_chainStyle, 42);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintHorizontal_bias, 20);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintVertical_bias, 37);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintDimensionRatio, 5);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintLeft_creator, 82);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintTop_creator, 82);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintRight_creator, 82);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintBottom_creator, 82);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintBaseline_creator, 82);
        f2775b.append(C0220R.styleable.Constraint_android_layout_marginLeft, 24);
        f2775b.append(C0220R.styleable.Constraint_android_layout_marginRight, 28);
        f2775b.append(C0220R.styleable.Constraint_android_layout_marginStart, 31);
        f2775b.append(C0220R.styleable.Constraint_android_layout_marginEnd, 8);
        f2775b.append(C0220R.styleable.Constraint_android_layout_marginTop, 34);
        f2775b.append(C0220R.styleable.Constraint_android_layout_marginBottom, 2);
        f2775b.append(C0220R.styleable.Constraint_android_layout_width, 23);
        f2775b.append(C0220R.styleable.Constraint_android_layout_height, 21);
        f2775b.append(C0220R.styleable.Constraint_android_visibility, 22);
        f2775b.append(C0220R.styleable.Constraint_android_alpha, 43);
        f2775b.append(C0220R.styleable.Constraint_android_elevation, 44);
        f2775b.append(C0220R.styleable.Constraint_android_rotationX, 45);
        f2775b.append(C0220R.styleable.Constraint_android_rotationY, 46);
        f2775b.append(C0220R.styleable.Constraint_android_rotation, 60);
        f2775b.append(C0220R.styleable.Constraint_android_scaleX, 47);
        f2775b.append(C0220R.styleable.Constraint_android_scaleY, 48);
        f2775b.append(C0220R.styleable.Constraint_android_transformPivotX, 49);
        f2775b.append(C0220R.styleable.Constraint_android_transformPivotY, 50);
        f2775b.append(C0220R.styleable.Constraint_android_translationX, 51);
        f2775b.append(C0220R.styleable.Constraint_android_translationY, 52);
        f2775b.append(C0220R.styleable.Constraint_android_translationZ, 53);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintWidth_default, 54);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintHeight_default, 55);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintWidth_max, 56);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintHeight_max, 57);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintWidth_min, 58);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintHeight_min, 59);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintCircle, 61);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintCircleRadius, 62);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintCircleAngle, 63);
        f2775b.append(C0220R.styleable.Constraint_animate_relativeTo, 64);
        f2775b.append(C0220R.styleable.Constraint_transitionEasing, 65);
        f2775b.append(C0220R.styleable.Constraint_drawPath, 66);
        f2775b.append(C0220R.styleable.Constraint_transitionPathRotate, 67);
        f2775b.append(C0220R.styleable.Constraint_motionStagger, 79);
        f2775b.append(C0220R.styleable.Constraint_android_id, 38);
        f2775b.append(C0220R.styleable.Constraint_motionProgress, 68);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintWidth_percent, 69);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintHeight_percent, 70);
        f2775b.append(C0220R.styleable.Constraint_chainUseRtl, 71);
        f2775b.append(C0220R.styleable.Constraint_barrierDirection, 72);
        f2775b.append(C0220R.styleable.Constraint_barrierMargin, 73);
        f2775b.append(C0220R.styleable.Constraint_constraint_referenced_ids, 74);
        f2775b.append(C0220R.styleable.Constraint_barrierAllowsGoneWidgets, 75);
        f2775b.append(C0220R.styleable.Constraint_pathMotionArc, 76);
        f2775b.append(C0220R.styleable.Constraint_layout_constraintTag, 77);
        f2775b.append(C0220R.styleable.Constraint_visibilityMode, 78);
        f2775b.append(C0220R.styleable.Constraint_layout_constrainedWidth, 80);
        f2775b.append(C0220R.styleable.Constraint_layout_constrainedHeight, 81);
    }

    /* renamed from: b */
    public void m40479b(ConstraintLayout constraintLayout) {
        m40487a(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* renamed from: c */
    public void m40476c(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f2779f.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (!this.f2778e || id != -1) {
                if (!this.f2779f.containsKey(Integer.valueOf(id))) {
                    this.f2779f.put(Integer.valueOf(id), new Constraint());
                }
                Constraint constraint = this.f2779f.get(Integer.valueOf(id));
                constraint.f2785f = ConstraintAttribute.m40548a(this.f2777d, childAt);
                constraint.m40470a(id, layoutParams);
                constraint.f2781b.f2858b = childAt.getVisibility();
                if (Build.VERSION.SDK_INT >= 17) {
                    constraint.f2781b.f2860d = childAt.getAlpha();
                    constraint.f2784e.f2864c = childAt.getRotation();
                    constraint.f2784e.f2865d = childAt.getRotationX();
                    constraint.f2784e.f2866e = childAt.getRotationY();
                    constraint.f2784e.f2867f = childAt.getScaleX();
                    constraint.f2784e.f2868g = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (!(pivotX == 0.0d && pivotY == 0.0d)) {
                        Transform transform = constraint.f2784e;
                        transform.f2869h = pivotX;
                        transform.f2870i = pivotY;
                    }
                    constraint.f2784e.f2871j = childAt.getTranslationX();
                    constraint.f2784e.f2872k = childAt.getTranslationY();
                    if (Build.VERSION.SDK_INT >= 21) {
                        constraint.f2784e.f2873l = childAt.getTranslationZ();
                        Transform transform2 = constraint.f2784e;
                        if (transform2.f2874m) {
                            transform2.f2875n = childAt.getElevation();
                        }
                    }
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    constraint.f2783d.f2833ka = barrier.m40555c();
                    constraint.f2783d.f2823fa = barrier.getReferencedIds();
                    constraint.f2783d.f2817ca = barrier.getType();
                    constraint.f2783d.f2819da = barrier.getMargin();
                }
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    /* renamed from: d */
    public Constraint m40475d(int i) {
        return m40499a(i);
    }

    /* renamed from: e */
    public int m40473e(int i) {
        return m40499a(i).f2781b.f2858b;
    }

    /* renamed from: f */
    public int m40472f(int i) {
        return m40499a(i).f2781b.f2859c;
    }

    /* renamed from: g */
    public int m40471g(int i) {
        return m40499a(i).f2783d.f2818d;
    }

    /* renamed from: d */
    public void m40474d(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (!this.f2778e || id != -1) {
                if (!this.f2779f.containsKey(Integer.valueOf(id))) {
                    this.f2779f.put(Integer.valueOf(id), new Constraint());
                }
                Constraint constraint = this.f2779f.get(Integer.valueOf(id));
                if (!constraint.f2783d.f2816c) {
                    constraint.m40470a(id, layoutParams);
                    if (childAt instanceof ConstraintHelper) {
                        constraint.f2783d.f2823fa = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            constraint.f2783d.f2833ka = barrier.m40555c();
                            constraint.f2783d.f2817ca = barrier.getType();
                            constraint.f2783d.f2819da = barrier.getMargin();
                        }
                    }
                    constraint.f2783d.f2816c = true;
                }
                PropertySet propertySet = constraint.f2781b;
                if (!propertySet.f2857a) {
                    propertySet.f2858b = childAt.getVisibility();
                    constraint.f2781b.f2860d = childAt.getAlpha();
                    constraint.f2781b.f2857a = true;
                }
                if (Build.VERSION.SDK_INT >= 17) {
                    Transform transform = constraint.f2784e;
                    if (!transform.f2863b) {
                        transform.f2863b = true;
                        transform.f2864c = childAt.getRotation();
                        constraint.f2784e.f2865d = childAt.getRotationX();
                        constraint.f2784e.f2866e = childAt.getRotationY();
                        constraint.f2784e.f2867f = childAt.getScaleX();
                        constraint.f2784e.f2868g = childAt.getScaleY();
                        float pivotX = childAt.getPivotX();
                        float pivotY = childAt.getPivotY();
                        if (!(pivotX == 0.0d && pivotY == 0.0d)) {
                            Transform transform2 = constraint.f2784e;
                            transform2.f2869h = pivotX;
                            transform2.f2870i = pivotY;
                        }
                        constraint.f2784e.f2871j = childAt.getTranslationX();
                        constraint.f2784e.f2872k = childAt.getTranslationY();
                        if (Build.VERSION.SDK_INT >= 21) {
                            constraint.f2784e.f2873l = childAt.getTranslationZ();
                            Transform transform3 = constraint.f2784e;
                            if (transform3.f2874m) {
                                transform3.f2875n = childAt.getElevation();
                            }
                        }
                    }
                }
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    /* renamed from: a */
    public void m40486a(ConstraintSet constraintSet) {
        for (Integer num : constraintSet.f2779f.keySet()) {
            int intValue = num.intValue();
            Constraint constraint = constraintSet.f2779f.get(num);
            if (!this.f2779f.containsKey(Integer.valueOf(intValue))) {
                this.f2779f.put(Integer.valueOf(intValue), new Constraint());
            }
            Constraint constraint2 = this.f2779f.get(Integer.valueOf(intValue));
            Layout layout = constraint2.f2783d;
            if (!layout.f2816c) {
                layout.m40462a(constraint.f2783d);
            }
            PropertySet propertySet = constraint2.f2781b;
            if (!propertySet.f2857a) {
                propertySet.m40458a(constraint.f2781b);
            }
            Transform transform = constraint2.f2784e;
            if (!transform.f2863b) {
                transform.m40456a(constraint.f2784e);
            }
            Motion motion = constraint2.f2782c;
            if (!motion.f2850b) {
                motion.m40460a(constraint.f2782c);
            }
            for (String str : constraint.f2785f.keySet()) {
                if (!constraint2.f2785f.containsKey(str)) {
                    constraint2.f2785f.put(str, constraint.f2785f.get(str));
                }
            }
        }
    }

    /* renamed from: b */
    public void m40481b(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    Constraint a = m40494a(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        a.f2783d.f2814b = true;
                    }
                    this.f2779f.put(Integer.valueOf(a.f2780a), a);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* loaded from: classes.dex */
    public static class PropertySet {

        /* renamed from: a */
        public boolean f2857a = false;

        /* renamed from: b */
        public int f2858b = 0;

        /* renamed from: c */
        public int f2859c = 0;

        /* renamed from: d */
        public float f2860d = 1.0f;

        /* renamed from: e */
        public float f2861e = Float.NaN;

        /* renamed from: a */
        public void m40458a(PropertySet propertySet) {
            this.f2857a = propertySet.f2857a;
            this.f2858b = propertySet.f2858b;
            this.f2860d = propertySet.f2860d;
            this.f2861e = propertySet.f2861e;
            this.f2859c = propertySet.f2859c;
        }

        /* renamed from: a */
        public void m40459a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0220R.styleable.PropertySet);
            this.f2857a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.PropertySet_android_alpha) {
                    this.f2860d = obtainStyledAttributes.getFloat(index, this.f2860d);
                } else if (index == C0220R.styleable.PropertySet_android_visibility) {
                    this.f2858b = obtainStyledAttributes.getInt(index, this.f2858b);
                    this.f2858b = ConstraintSet.f2774a[this.f2858b];
                } else if (index == C0220R.styleable.PropertySet_visibilityMode) {
                    this.f2859c = obtainStyledAttributes.getInt(index, this.f2859c);
                } else if (index == C0220R.styleable.PropertySet_motionProgress) {
                    this.f2861e = obtainStyledAttributes.getFloat(index, this.f2861e);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    public static class Motion {

        /* renamed from: a */
        public static SparseIntArray f2849a = new SparseIntArray();

        /* renamed from: b */
        public boolean f2850b = false;

        /* renamed from: c */
        public int f2851c = -1;

        /* renamed from: d */
        public String f2852d = null;

        /* renamed from: e */
        public int f2853e = -1;

        /* renamed from: f */
        public int f2854f = 0;

        /* renamed from: g */
        public float f2855g = Float.NaN;

        /* renamed from: h */
        public float f2856h = Float.NaN;

        static {
            f2849a.append(C0220R.styleable.Motion_motionPathRotate, 1);
            f2849a.append(C0220R.styleable.Motion_pathMotionArc, 2);
            f2849a.append(C0220R.styleable.Motion_transitionEasing, 3);
            f2849a.append(C0220R.styleable.Motion_drawPath, 4);
            f2849a.append(C0220R.styleable.Motion_animate_relativeTo, 5);
            f2849a.append(C0220R.styleable.Motion_motionStagger, 6);
        }

        /* renamed from: a */
        public void m40460a(Motion motion) {
            this.f2850b = motion.f2850b;
            this.f2851c = motion.f2851c;
            this.f2852d = motion.f2852d;
            this.f2853e = motion.f2853e;
            this.f2854f = motion.f2854f;
            this.f2856h = motion.f2856h;
            this.f2855g = motion.f2855g;
        }

        /* renamed from: a */
        public void m40461a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0220R.styleable.Motion);
            this.f2850b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                switch (f2849a.get(index)) {
                    case 1:
                        this.f2856h = obtainStyledAttributes.getFloat(index, this.f2856h);
                        break;
                    case 2:
                        this.f2853e = obtainStyledAttributes.getInt(index, this.f2853e);
                        break;
                    case 3:
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            this.f2852d = obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            this.f2852d = Easing.f1618b[obtainStyledAttributes.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        this.f2854f = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f2851c = ConstraintSet.m40480b(obtainStyledAttributes, index, this.f2851c);
                        break;
                    case 6:
                        this.f2855g = obtainStyledAttributes.getFloat(index, this.f2855g);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    public static class Transform {

        /* renamed from: a */
        public static SparseIntArray f2862a = new SparseIntArray();

        /* renamed from: b */
        public boolean f2863b = false;

        /* renamed from: c */
        public float f2864c = 0.0f;

        /* renamed from: d */
        public float f2865d = 0.0f;

        /* renamed from: e */
        public float f2866e = 0.0f;

        /* renamed from: f */
        public float f2867f = 1.0f;

        /* renamed from: g */
        public float f2868g = 1.0f;

        /* renamed from: h */
        public float f2869h = Float.NaN;

        /* renamed from: i */
        public float f2870i = Float.NaN;

        /* renamed from: j */
        public float f2871j = 0.0f;

        /* renamed from: k */
        public float f2872k = 0.0f;

        /* renamed from: l */
        public float f2873l = 0.0f;

        /* renamed from: m */
        public boolean f2874m = false;

        /* renamed from: n */
        public float f2875n = 0.0f;

        static {
            f2862a.append(C0220R.styleable.Transform_android_rotation, 1);
            f2862a.append(C0220R.styleable.Transform_android_rotationX, 2);
            f2862a.append(C0220R.styleable.Transform_android_rotationY, 3);
            f2862a.append(C0220R.styleable.Transform_android_scaleX, 4);
            f2862a.append(C0220R.styleable.Transform_android_scaleY, 5);
            f2862a.append(C0220R.styleable.Transform_android_transformPivotX, 6);
            f2862a.append(C0220R.styleable.Transform_android_transformPivotY, 7);
            f2862a.append(C0220R.styleable.Transform_android_translationX, 8);
            f2862a.append(C0220R.styleable.Transform_android_translationY, 9);
            f2862a.append(C0220R.styleable.Transform_android_translationZ, 10);
            f2862a.append(C0220R.styleable.Transform_android_elevation, 11);
        }

        /* renamed from: a */
        public void m40456a(Transform transform) {
            this.f2863b = transform.f2863b;
            this.f2864c = transform.f2864c;
            this.f2865d = transform.f2865d;
            this.f2866e = transform.f2866e;
            this.f2867f = transform.f2867f;
            this.f2868g = transform.f2868g;
            this.f2869h = transform.f2869h;
            this.f2870i = transform.f2870i;
            this.f2871j = transform.f2871j;
            this.f2872k = transform.f2872k;
            this.f2873l = transform.f2873l;
            this.f2874m = transform.f2874m;
            this.f2875n = transform.f2875n;
        }

        /* renamed from: a */
        public void m40457a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0220R.styleable.Transform);
            this.f2863b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                switch (f2862a.get(index)) {
                    case 1:
                        this.f2864c = obtainStyledAttributes.getFloat(index, this.f2864c);
                        break;
                    case 2:
                        this.f2865d = obtainStyledAttributes.getFloat(index, this.f2865d);
                        break;
                    case 3:
                        this.f2866e = obtainStyledAttributes.getFloat(index, this.f2866e);
                        break;
                    case 4:
                        this.f2867f = obtainStyledAttributes.getFloat(index, this.f2867f);
                        break;
                    case 5:
                        this.f2868g = obtainStyledAttributes.getFloat(index, this.f2868g);
                        break;
                    case 6:
                        this.f2869h = obtainStyledAttributes.getDimension(index, this.f2869h);
                        break;
                    case 7:
                        this.f2870i = obtainStyledAttributes.getDimension(index, this.f2870i);
                        break;
                    case 8:
                        this.f2871j = obtainStyledAttributes.getDimension(index, this.f2871j);
                        break;
                    case 9:
                        this.f2872k = obtainStyledAttributes.getDimension(index, this.f2872k);
                        break;
                    case 10:
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.f2873l = obtainStyledAttributes.getDimension(index, this.f2873l);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.f2874m = true;
                            this.f2875n = obtainStyledAttributes.getDimension(index, this.f2875n);
                            break;
                        } else {
                            break;
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public static int m40480b(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* renamed from: b */
    public Constraint m40482b(int i) {
        if (this.f2779f.containsKey(Integer.valueOf(i))) {
            return this.f2779f.get(Integer.valueOf(i));
        }
        return null;
    }

    /* renamed from: a */
    public void m40495a(Context context, int i) {
        m40476c((ConstraintLayout) LayoutInflater.from(context).inflate(i, (ViewGroup) null));
    }

    /* renamed from: b */
    public int[] m40483b() {
        Integer[] numArr = (Integer[]) this.f2779f.keySet().toArray(new Integer[0]);
        int[] iArr = new int[numArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = numArr[i].intValue();
        }
        return iArr;
    }

    /* renamed from: a */
    public void m40485a(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f2779f.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraints.getChildAt(i);
            Constraints.LayoutParams layoutParams = (Constraints.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (!this.f2778e || id != -1) {
                if (!this.f2779f.containsKey(Integer.valueOf(id))) {
                    this.f2779f.put(Integer.valueOf(id), new Constraint());
                }
                Constraint constraint = this.f2779f.get(Integer.valueOf(id));
                if (childAt instanceof ConstraintHelper) {
                    constraint.m40468a((ConstraintHelper) childAt, id, layoutParams);
                }
                constraint.m40469a(id, layoutParams);
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    /* renamed from: b */
    public void m40478b(boolean z) {
        this.f2776c = z;
    }

    /* renamed from: a */
    public void m40488a(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.f2779f.containsKey(Integer.valueOf(id))) {
                Log.v("ConstraintSet", "id unknown " + Debug.m41360a(childAt));
            } else if (this.f2778e && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else if (this.f2779f.containsKey(Integer.valueOf(id))) {
                ConstraintAttribute.m40551a(childAt, this.f2779f.get(Integer.valueOf(id)).f2785f);
            }
        }
    }

    /* renamed from: c */
    public int m40477c(int i) {
        return m40499a(i).f2783d.f2820e;
    }

    /* renamed from: a */
    public void m40489a(ConstraintHelper constraintHelper, ConstraintWidget constraintWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        int id = constraintHelper.getId();
        if (this.f2779f.containsKey(Integer.valueOf(id))) {
            Constraint constraint = this.f2779f.get(Integer.valueOf(id));
            if (constraintWidget instanceof HelperWidget) {
                constraintHelper.mo40537a(constraint, (HelperWidget) constraintWidget, layoutParams, sparseArray);
            }
        }
    }

    /* renamed from: a */
    public void m40496a(int i, ConstraintLayout.LayoutParams layoutParams) {
        if (this.f2779f.containsKey(Integer.valueOf(i))) {
            this.f2779f.get(Integer.valueOf(i)).m40467a(layoutParams);
        }
    }

    /* renamed from: a */
    public void m40487a(ConstraintLayout constraintLayout, boolean z) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f2779f.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.f2779f.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + Debug.m41360a(childAt));
            } else if (this.f2778e && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else if (id != -1) {
                if (this.f2779f.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    Constraint constraint = this.f2779f.get(Integer.valueOf(id));
                    if (childAt instanceof Barrier) {
                        constraint.f2783d.f2821ea = 1;
                    }
                    int i2 = constraint.f2783d.f2821ea;
                    if (i2 != -1 && i2 == 1) {
                        Barrier barrier = (Barrier) childAt;
                        barrier.setId(id);
                        barrier.setType(constraint.f2783d.f2817ca);
                        barrier.setMargin(constraint.f2783d.f2819da);
                        barrier.setAllowsGoneWidget(constraint.f2783d.f2833ka);
                        Layout layout = constraint.f2783d;
                        int[] iArr = layout.f2823fa;
                        if (iArr != null) {
                            barrier.setReferencedIds(iArr);
                        } else {
                            String str = layout.f2825ga;
                            if (str != null) {
                                layout.f2823fa = m40490a(barrier, str);
                                barrier.setReferencedIds(constraint.f2783d.f2823fa);
                            }
                        }
                    }
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                    layoutParams.m40511c();
                    constraint.m40467a(layoutParams);
                    if (z) {
                        ConstraintAttribute.m40551a(childAt, constraint.f2785f);
                    }
                    childAt.setLayoutParams(layoutParams);
                    PropertySet propertySet = constraint.f2781b;
                    if (propertySet.f2859c == 0) {
                        childAt.setVisibility(propertySet.f2858b);
                    }
                    if (Build.VERSION.SDK_INT >= 17) {
                        childAt.setAlpha(constraint.f2781b.f2860d);
                        childAt.setRotation(constraint.f2784e.f2864c);
                        childAt.setRotationX(constraint.f2784e.f2865d);
                        childAt.setRotationY(constraint.f2784e.f2866e);
                        childAt.setScaleX(constraint.f2784e.f2867f);
                        childAt.setScaleY(constraint.f2784e.f2868g);
                        if (!Float.isNaN(constraint.f2784e.f2869h)) {
                            childAt.setPivotX(constraint.f2784e.f2869h);
                        }
                        if (!Float.isNaN(constraint.f2784e.f2870i)) {
                            childAt.setPivotY(constraint.f2784e.f2870i);
                        }
                        childAt.setTranslationX(constraint.f2784e.f2871j);
                        childAt.setTranslationY(constraint.f2784e.f2872k);
                        if (Build.VERSION.SDK_INT >= 21) {
                            childAt.setTranslationZ(constraint.f2784e.f2873l);
                            Transform transform = constraint.f2784e;
                            if (transform.f2874m) {
                                childAt.setElevation(transform.f2875n);
                            }
                        }
                    }
                } else {
                    Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            Constraint constraint2 = this.f2779f.get(num);
            int i3 = constraint2.f2783d.f2821ea;
            if (i3 != -1 && i3 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                Layout layout2 = constraint2.f2783d;
                int[] iArr2 = layout2.f2823fa;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = layout2.f2825ga;
                    if (str2 != null) {
                        layout2.f2823fa = m40490a(barrier2, str2);
                        barrier2.setReferencedIds(constraint2.f2783d.f2823fa);
                    }
                }
                barrier2.setType(constraint2.f2783d.f2817ca);
                barrier2.setMargin(constraint2.f2783d.f2819da);
                ConstraintLayout.LayoutParams generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                barrier2.m40535b();
                constraint2.m40467a(generateDefaultLayoutParams);
                constraintLayout.addView(barrier2, generateDefaultLayoutParams);
            }
            if (constraint2.f2783d.f2814b) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.LayoutParams generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                constraint2.m40467a(generateDefaultLayoutParams2);
                constraintLayout.addView(guideline, generateDefaultLayoutParams2);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class Layout {

        /* renamed from: a */
        public static SparseIntArray f2786a = new SparseIntArray();

        /* renamed from: d */
        public int f2818d;

        /* renamed from: e */
        public int f2820e;

        /* renamed from: fa */
        public int[] f2823fa;

        /* renamed from: ga */
        public String f2825ga;

        /* renamed from: ha */
        public String f2827ha;

        /* renamed from: b */
        public boolean f2814b = false;

        /* renamed from: c */
        public boolean f2816c = false;

        /* renamed from: f */
        public int f2822f = -1;

        /* renamed from: g */
        public int f2824g = -1;

        /* renamed from: h */
        public float f2826h = -1.0f;

        /* renamed from: i */
        public int f2828i = -1;

        /* renamed from: j */
        public int f2830j = -1;

        /* renamed from: k */
        public int f2832k = -1;

        /* renamed from: l */
        public int f2834l = -1;

        /* renamed from: m */
        public int f2835m = -1;

        /* renamed from: n */
        public int f2836n = -1;

        /* renamed from: o */
        public int f2837o = -1;

        /* renamed from: p */
        public int f2838p = -1;

        /* renamed from: q */
        public int f2839q = -1;

        /* renamed from: r */
        public int f2840r = -1;

        /* renamed from: s */
        public int f2841s = -1;

        /* renamed from: t */
        public int f2842t = -1;

        /* renamed from: u */
        public int f2843u = -1;

        /* renamed from: v */
        public float f2844v = 0.5f;

        /* renamed from: w */
        public float f2845w = 0.5f;

        /* renamed from: x */
        public String f2846x = null;

        /* renamed from: y */
        public int f2847y = -1;

        /* renamed from: z */
        public int f2848z = 0;

        /* renamed from: A */
        public float f2787A = 0.0f;

        /* renamed from: B */
        public int f2788B = -1;

        /* renamed from: C */
        public int f2789C = -1;

        /* renamed from: D */
        public int f2790D = -1;

        /* renamed from: E */
        public int f2791E = -1;

        /* renamed from: F */
        public int f2792F = -1;

        /* renamed from: G */
        public int f2793G = -1;

        /* renamed from: H */
        public int f2794H = -1;

        /* renamed from: I */
        public int f2795I = -1;

        /* renamed from: J */
        public int f2796J = -1;

        /* renamed from: K */
        public int f2797K = -1;

        /* renamed from: L */
        public int f2798L = -1;

        /* renamed from: M */
        public int f2799M = -1;

        /* renamed from: N */
        public int f2800N = -1;

        /* renamed from: O */
        public int f2801O = -1;

        /* renamed from: P */
        public int f2802P = -1;

        /* renamed from: Q */
        public float f2803Q = -1.0f;

        /* renamed from: R */
        public float f2804R = -1.0f;

        /* renamed from: S */
        public int f2805S = 0;

        /* renamed from: T */
        public int f2806T = 0;

        /* renamed from: U */
        public int f2807U = 0;

        /* renamed from: V */
        public int f2808V = 0;

        /* renamed from: W */
        public int f2809W = -1;

        /* renamed from: X */
        public int f2810X = -1;

        /* renamed from: Y */
        public int f2811Y = -1;

        /* renamed from: Z */
        public int f2812Z = -1;

        /* renamed from: aa */
        public float f2813aa = 1.0f;

        /* renamed from: ba */
        public float f2815ba = 1.0f;

        /* renamed from: ca */
        public int f2817ca = -1;

        /* renamed from: da */
        public int f2819da = 0;

        /* renamed from: ea */
        public int f2821ea = -1;

        /* renamed from: ia */
        public boolean f2829ia = false;

        /* renamed from: ja */
        public boolean f2831ja = false;

        /* renamed from: ka */
        public boolean f2833ka = true;

        static {
            f2786a.append(C0220R.styleable.Layout_layout_constraintLeft_toLeftOf, 24);
            f2786a.append(C0220R.styleable.Layout_layout_constraintLeft_toRightOf, 25);
            f2786a.append(C0220R.styleable.Layout_layout_constraintRight_toLeftOf, 28);
            f2786a.append(C0220R.styleable.Layout_layout_constraintRight_toRightOf, 29);
            f2786a.append(C0220R.styleable.Layout_layout_constraintTop_toTopOf, 35);
            f2786a.append(C0220R.styleable.Layout_layout_constraintTop_toBottomOf, 34);
            f2786a.append(C0220R.styleable.Layout_layout_constraintBottom_toTopOf, 4);
            f2786a.append(C0220R.styleable.Layout_layout_constraintBottom_toBottomOf, 3);
            f2786a.append(C0220R.styleable.Layout_layout_constraintBaseline_toBaselineOf, 1);
            f2786a.append(C0220R.styleable.Layout_layout_editor_absoluteX, 6);
            f2786a.append(C0220R.styleable.Layout_layout_editor_absoluteY, 7);
            f2786a.append(C0220R.styleable.Layout_layout_constraintGuide_begin, 17);
            f2786a.append(C0220R.styleable.Layout_layout_constraintGuide_end, 18);
            f2786a.append(C0220R.styleable.Layout_layout_constraintGuide_percent, 19);
            f2786a.append(C0220R.styleable.Layout_android_orientation, 26);
            f2786a.append(C0220R.styleable.Layout_layout_constraintStart_toEndOf, 31);
            f2786a.append(C0220R.styleable.Layout_layout_constraintStart_toStartOf, 32);
            f2786a.append(C0220R.styleable.Layout_layout_constraintEnd_toStartOf, 10);
            f2786a.append(C0220R.styleable.Layout_layout_constraintEnd_toEndOf, 9);
            f2786a.append(C0220R.styleable.Layout_layout_goneMarginLeft, 13);
            f2786a.append(C0220R.styleable.Layout_layout_goneMarginTop, 16);
            f2786a.append(C0220R.styleable.Layout_layout_goneMarginRight, 14);
            f2786a.append(C0220R.styleable.Layout_layout_goneMarginBottom, 11);
            f2786a.append(C0220R.styleable.Layout_layout_goneMarginStart, 15);
            f2786a.append(C0220R.styleable.Layout_layout_goneMarginEnd, 12);
            f2786a.append(C0220R.styleable.Layout_layout_constraintVertical_weight, 38);
            f2786a.append(C0220R.styleable.Layout_layout_constraintHorizontal_weight, 37);
            f2786a.append(C0220R.styleable.Layout_layout_constraintHorizontal_chainStyle, 39);
            f2786a.append(C0220R.styleable.Layout_layout_constraintVertical_chainStyle, 40);
            f2786a.append(C0220R.styleable.Layout_layout_constraintHorizontal_bias, 20);
            f2786a.append(C0220R.styleable.Layout_layout_constraintVertical_bias, 36);
            f2786a.append(C0220R.styleable.Layout_layout_constraintDimensionRatio, 5);
            f2786a.append(C0220R.styleable.Layout_layout_constraintLeft_creator, 76);
            f2786a.append(C0220R.styleable.Layout_layout_constraintTop_creator, 76);
            f2786a.append(C0220R.styleable.Layout_layout_constraintRight_creator, 76);
            f2786a.append(C0220R.styleable.Layout_layout_constraintBottom_creator, 76);
            f2786a.append(C0220R.styleable.Layout_layout_constraintBaseline_creator, 76);
            f2786a.append(C0220R.styleable.Layout_android_layout_marginLeft, 23);
            f2786a.append(C0220R.styleable.Layout_android_layout_marginRight, 27);
            f2786a.append(C0220R.styleable.Layout_android_layout_marginStart, 30);
            f2786a.append(C0220R.styleable.Layout_android_layout_marginEnd, 8);
            f2786a.append(C0220R.styleable.Layout_android_layout_marginTop, 33);
            f2786a.append(C0220R.styleable.Layout_android_layout_marginBottom, 2);
            f2786a.append(C0220R.styleable.Layout_android_layout_width, 22);
            f2786a.append(C0220R.styleable.Layout_android_layout_height, 21);
            f2786a.append(C0220R.styleable.Layout_layout_constraintCircle, 61);
            f2786a.append(C0220R.styleable.Layout_layout_constraintCircleRadius, 62);
            f2786a.append(C0220R.styleable.Layout_layout_constraintCircleAngle, 63);
            f2786a.append(C0220R.styleable.Layout_layout_constraintWidth_percent, 69);
            f2786a.append(C0220R.styleable.Layout_layout_constraintHeight_percent, 70);
            f2786a.append(C0220R.styleable.Layout_chainUseRtl, 71);
            f2786a.append(C0220R.styleable.Layout_barrierDirection, 72);
            f2786a.append(C0220R.styleable.Layout_barrierMargin, 73);
            f2786a.append(C0220R.styleable.Layout_constraint_referenced_ids, 74);
            f2786a.append(C0220R.styleable.Layout_barrierAllowsGoneWidgets, 75);
        }

        /* renamed from: a */
        public void m40462a(Layout layout) {
            this.f2814b = layout.f2814b;
            this.f2818d = layout.f2818d;
            this.f2816c = layout.f2816c;
            this.f2820e = layout.f2820e;
            this.f2822f = layout.f2822f;
            this.f2824g = layout.f2824g;
            this.f2826h = layout.f2826h;
            this.f2828i = layout.f2828i;
            this.f2830j = layout.f2830j;
            this.f2832k = layout.f2832k;
            this.f2834l = layout.f2834l;
            this.f2835m = layout.f2835m;
            this.f2836n = layout.f2836n;
            this.f2837o = layout.f2837o;
            this.f2838p = layout.f2838p;
            this.f2839q = layout.f2839q;
            this.f2840r = layout.f2840r;
            this.f2841s = layout.f2841s;
            this.f2842t = layout.f2842t;
            this.f2843u = layout.f2843u;
            this.f2844v = layout.f2844v;
            this.f2845w = layout.f2845w;
            this.f2846x = layout.f2846x;
            this.f2847y = layout.f2847y;
            this.f2848z = layout.f2848z;
            this.f2787A = layout.f2787A;
            this.f2788B = layout.f2788B;
            this.f2789C = layout.f2789C;
            this.f2790D = layout.f2790D;
            this.f2791E = layout.f2791E;
            this.f2792F = layout.f2792F;
            this.f2793G = layout.f2793G;
            this.f2794H = layout.f2794H;
            this.f2795I = layout.f2795I;
            this.f2796J = layout.f2796J;
            this.f2797K = layout.f2797K;
            this.f2798L = layout.f2798L;
            this.f2799M = layout.f2799M;
            this.f2800N = layout.f2800N;
            this.f2801O = layout.f2801O;
            this.f2802P = layout.f2802P;
            this.f2803Q = layout.f2803Q;
            this.f2804R = layout.f2804R;
            this.f2805S = layout.f2805S;
            this.f2806T = layout.f2806T;
            this.f2807U = layout.f2807U;
            this.f2808V = layout.f2808V;
            this.f2809W = layout.f2809W;
            this.f2810X = layout.f2810X;
            this.f2811Y = layout.f2811Y;
            this.f2812Z = layout.f2812Z;
            this.f2813aa = layout.f2813aa;
            this.f2815ba = layout.f2815ba;
            this.f2817ca = layout.f2817ca;
            this.f2819da = layout.f2819da;
            this.f2821ea = layout.f2821ea;
            this.f2827ha = layout.f2827ha;
            int[] iArr = layout.f2823fa;
            if (iArr != null) {
                this.f2823fa = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f2823fa = null;
            }
            this.f2825ga = layout.f2825ga;
            this.f2829ia = layout.f2829ia;
            this.f2831ja = layout.f2831ja;
            this.f2833ka = layout.f2833ka;
        }

        /* renamed from: a */
        public void m40463a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0220R.styleable.Layout);
            this.f2816c = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                int i2 = f2786a.get(index);
                if (i2 == 80) {
                    this.f2829ia = obtainStyledAttributes.getBoolean(index, this.f2829ia);
                } else if (i2 != 81) {
                    switch (i2) {
                        case 1:
                            this.f2839q = ConstraintSet.m40480b(obtainStyledAttributes, index, this.f2839q);
                            continue;
                        case 2:
                            this.f2794H = obtainStyledAttributes.getDimensionPixelSize(index, this.f2794H);
                            continue;
                        case 3:
                            this.f2838p = ConstraintSet.m40480b(obtainStyledAttributes, index, this.f2838p);
                            continue;
                        case 4:
                            this.f2837o = ConstraintSet.m40480b(obtainStyledAttributes, index, this.f2837o);
                            continue;
                        case 5:
                            this.f2846x = obtainStyledAttributes.getString(index);
                            continue;
                        case 6:
                            this.f2788B = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2788B);
                            continue;
                        case 7:
                            this.f2789C = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2789C);
                            continue;
                        case 8:
                            if (Build.VERSION.SDK_INT >= 17) {
                                this.f2795I = obtainStyledAttributes.getDimensionPixelSize(index, this.f2795I);
                                break;
                            } else {
                                continue;
                            }
                        case 9:
                            this.f2843u = ConstraintSet.m40480b(obtainStyledAttributes, index, this.f2843u);
                            continue;
                        case 10:
                            this.f2842t = ConstraintSet.m40480b(obtainStyledAttributes, index, this.f2842t);
                            continue;
                        case 11:
                            this.f2800N = obtainStyledAttributes.getDimensionPixelSize(index, this.f2800N);
                            continue;
                        case 12:
                            this.f2801O = obtainStyledAttributes.getDimensionPixelSize(index, this.f2801O);
                            continue;
                        case 13:
                            this.f2797K = obtainStyledAttributes.getDimensionPixelSize(index, this.f2797K);
                            continue;
                        case 14:
                            this.f2799M = obtainStyledAttributes.getDimensionPixelSize(index, this.f2799M);
                            continue;
                        case 15:
                            this.f2802P = obtainStyledAttributes.getDimensionPixelSize(index, this.f2802P);
                            continue;
                        case 16:
                            this.f2798L = obtainStyledAttributes.getDimensionPixelSize(index, this.f2798L);
                            continue;
                        case 17:
                            this.f2822f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2822f);
                            continue;
                        case 18:
                            this.f2824g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2824g);
                            continue;
                        case 19:
                            this.f2826h = obtainStyledAttributes.getFloat(index, this.f2826h);
                            continue;
                        case 20:
                            this.f2844v = obtainStyledAttributes.getFloat(index, this.f2844v);
                            continue;
                        case 21:
                            this.f2820e = obtainStyledAttributes.getLayoutDimension(index, this.f2820e);
                            continue;
                        case 22:
                            this.f2818d = obtainStyledAttributes.getLayoutDimension(index, this.f2818d);
                            continue;
                        case 23:
                            this.f2791E = obtainStyledAttributes.getDimensionPixelSize(index, this.f2791E);
                            continue;
                        case 24:
                            this.f2828i = ConstraintSet.m40480b(obtainStyledAttributes, index, this.f2828i);
                            continue;
                        case 25:
                            this.f2830j = ConstraintSet.m40480b(obtainStyledAttributes, index, this.f2830j);
                            continue;
                        case 26:
                            this.f2790D = obtainStyledAttributes.getInt(index, this.f2790D);
                            continue;
                        case 27:
                            this.f2792F = obtainStyledAttributes.getDimensionPixelSize(index, this.f2792F);
                            continue;
                        case 28:
                            this.f2832k = ConstraintSet.m40480b(obtainStyledAttributes, index, this.f2832k);
                            continue;
                        case 29:
                            this.f2834l = ConstraintSet.m40480b(obtainStyledAttributes, index, this.f2834l);
                            continue;
                        case 30:
                            if (Build.VERSION.SDK_INT >= 17) {
                                this.f2796J = obtainStyledAttributes.getDimensionPixelSize(index, this.f2796J);
                                break;
                            } else {
                                continue;
                            }
                        case 31:
                            this.f2840r = ConstraintSet.m40480b(obtainStyledAttributes, index, this.f2840r);
                            continue;
                        case 32:
                            this.f2841s = ConstraintSet.m40480b(obtainStyledAttributes, index, this.f2841s);
                            continue;
                        case 33:
                            this.f2793G = obtainStyledAttributes.getDimensionPixelSize(index, this.f2793G);
                            continue;
                        case 34:
                            this.f2836n = ConstraintSet.m40480b(obtainStyledAttributes, index, this.f2836n);
                            continue;
                        case 35:
                            this.f2835m = ConstraintSet.m40480b(obtainStyledAttributes, index, this.f2835m);
                            continue;
                        case 36:
                            this.f2845w = obtainStyledAttributes.getFloat(index, this.f2845w);
                            continue;
                        case 37:
                            this.f2804R = obtainStyledAttributes.getFloat(index, this.f2804R);
                            continue;
                        case 38:
                            this.f2803Q = obtainStyledAttributes.getFloat(index, this.f2803Q);
                            continue;
                        case 39:
                            this.f2805S = obtainStyledAttributes.getInt(index, this.f2805S);
                            continue;
                        case 40:
                            this.f2806T = obtainStyledAttributes.getInt(index, this.f2806T);
                            continue;
                        default:
                            switch (i2) {
                                case 54:
                                    this.f2807U = obtainStyledAttributes.getInt(index, this.f2807U);
                                    continue;
                                case 55:
                                    this.f2808V = obtainStyledAttributes.getInt(index, this.f2808V);
                                    continue;
                                case 56:
                                    this.f2809W = obtainStyledAttributes.getDimensionPixelSize(index, this.f2809W);
                                    continue;
                                case 57:
                                    this.f2810X = obtainStyledAttributes.getDimensionPixelSize(index, this.f2810X);
                                    continue;
                                case 58:
                                    this.f2811Y = obtainStyledAttributes.getDimensionPixelSize(index, this.f2811Y);
                                    continue;
                                case 59:
                                    this.f2812Z = obtainStyledAttributes.getDimensionPixelSize(index, this.f2812Z);
                                    continue;
                                default:
                                    switch (i2) {
                                        case 61:
                                            this.f2847y = ConstraintSet.m40480b(obtainStyledAttributes, index, this.f2847y);
                                            continue;
                                        case 62:
                                            this.f2848z = obtainStyledAttributes.getDimensionPixelSize(index, this.f2848z);
                                            continue;
                                        case 63:
                                            this.f2787A = obtainStyledAttributes.getFloat(index, this.f2787A);
                                            continue;
                                        default:
                                            switch (i2) {
                                                case 69:
                                                    this.f2813aa = obtainStyledAttributes.getFloat(index, 1.0f);
                                                    continue;
                                                case 70:
                                                    this.f2815ba = obtainStyledAttributes.getFloat(index, 1.0f);
                                                    continue;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    continue;
                                                case 72:
                                                    this.f2817ca = obtainStyledAttributes.getInt(index, this.f2817ca);
                                                    continue;
                                                case 73:
                                                    this.f2819da = obtainStyledAttributes.getDimensionPixelSize(index, this.f2819da);
                                                    continue;
                                                case 74:
                                                    this.f2825ga = obtainStyledAttributes.getString(index);
                                                    continue;
                                                case 75:
                                                    this.f2833ka = obtainStyledAttributes.getBoolean(index, this.f2833ka);
                                                    continue;
                                                case 76:
                                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f2786a.get(index));
                                                    continue;
                                                case 77:
                                                    this.f2827ha = obtainStyledAttributes.getString(index);
                                                    continue;
                                                default:
                                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f2786a.get(index));
                                                    continue;
                                                    continue;
                                                    continue;
                                                    continue;
                                            }
                                    }
                            }
                    }
                } else {
                    this.f2831ja = obtainStyledAttributes.getBoolean(index, this.f2831ja);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    public void m40498a(int i, int i2) {
        if (this.f2779f.containsKey(Integer.valueOf(i))) {
            Constraint constraint = this.f2779f.get(Integer.valueOf(i));
            switch (i2) {
                case 1:
                    Layout layout = constraint.f2783d;
                    layout.f2830j = -1;
                    layout.f2828i = -1;
                    layout.f2791E = -1;
                    layout.f2797K = -1;
                    return;
                case 2:
                    Layout layout2 = constraint.f2783d;
                    layout2.f2834l = -1;
                    layout2.f2832k = -1;
                    layout2.f2792F = -1;
                    layout2.f2799M = -1;
                    return;
                case 3:
                    Layout layout3 = constraint.f2783d;
                    layout3.f2836n = -1;
                    layout3.f2835m = -1;
                    layout3.f2793G = -1;
                    layout3.f2798L = -1;
                    return;
                case 4:
                    Layout layout4 = constraint.f2783d;
                    layout4.f2837o = -1;
                    layout4.f2838p = -1;
                    layout4.f2794H = -1;
                    layout4.f2800N = -1;
                    return;
                case 5:
                    constraint.f2783d.f2839q = -1;
                    return;
                case 6:
                    Layout layout5 = constraint.f2783d;
                    layout5.f2840r = -1;
                    layout5.f2841s = -1;
                    layout5.f2796J = -1;
                    layout5.f2802P = -1;
                    return;
                case 7:
                    Layout layout6 = constraint.f2783d;
                    layout6.f2842t = -1;
                    layout6.f2843u = -1;
                    layout6.f2795I = -1;
                    layout6.f2801O = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    /* renamed from: a */
    public void m40497a(int i, int i2, int i3, float f) {
        Layout layout = m40499a(i).f2783d;
        layout.f2847y = i2;
        layout.f2848z = i3;
        layout.f2787A = f;
    }

    /* renamed from: a */
    public final Constraint m40499a(int i) {
        if (!this.f2779f.containsKey(Integer.valueOf(i))) {
            this.f2779f.put(Integer.valueOf(i), new Constraint());
        }
        return this.f2779f.get(Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x017b, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m40492a(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintSet.m40492a(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    /* renamed from: a */
    public final Constraint m40494a(Context context, AttributeSet attributeSet) {
        Constraint constraint = new Constraint();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0220R.styleable.Constraint);
        m40493a(context, constraint, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return constraint;
    }

    /* renamed from: a */
    public final void m40493a(Context context, Constraint constraint, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            if (!(index == C0220R.styleable.Constraint_android_id || C0220R.styleable.Constraint_android_layout_marginStart == index || C0220R.styleable.Constraint_android_layout_marginEnd == index)) {
                constraint.f2782c.f2850b = true;
                constraint.f2783d.f2816c = true;
                constraint.f2781b.f2857a = true;
                constraint.f2784e.f2863b = true;
            }
            switch (f2775b.get(index)) {
                case 1:
                    Layout layout = constraint.f2783d;
                    layout.f2839q = m40480b(typedArray, index, layout.f2839q);
                    break;
                case 2:
                    Layout layout2 = constraint.f2783d;
                    layout2.f2794H = typedArray.getDimensionPixelSize(index, layout2.f2794H);
                    break;
                case 3:
                    Layout layout3 = constraint.f2783d;
                    layout3.f2838p = m40480b(typedArray, index, layout3.f2838p);
                    break;
                case 4:
                    Layout layout4 = constraint.f2783d;
                    layout4.f2837o = m40480b(typedArray, index, layout4.f2837o);
                    break;
                case 5:
                    constraint.f2783d.f2846x = typedArray.getString(index);
                    break;
                case 6:
                    Layout layout5 = constraint.f2783d;
                    layout5.f2788B = typedArray.getDimensionPixelOffset(index, layout5.f2788B);
                    break;
                case 7:
                    Layout layout6 = constraint.f2783d;
                    layout6.f2789C = typedArray.getDimensionPixelOffset(index, layout6.f2789C);
                    break;
                case 8:
                    if (Build.VERSION.SDK_INT >= 17) {
                        Layout layout7 = constraint.f2783d;
                        layout7.f2795I = typedArray.getDimensionPixelSize(index, layout7.f2795I);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    Layout layout8 = constraint.f2783d;
                    layout8.f2843u = m40480b(typedArray, index, layout8.f2843u);
                    break;
                case 10:
                    Layout layout9 = constraint.f2783d;
                    layout9.f2842t = m40480b(typedArray, index, layout9.f2842t);
                    break;
                case 11:
                    Layout layout10 = constraint.f2783d;
                    layout10.f2800N = typedArray.getDimensionPixelSize(index, layout10.f2800N);
                    break;
                case 12:
                    Layout layout11 = constraint.f2783d;
                    layout11.f2801O = typedArray.getDimensionPixelSize(index, layout11.f2801O);
                    break;
                case 13:
                    Layout layout12 = constraint.f2783d;
                    layout12.f2797K = typedArray.getDimensionPixelSize(index, layout12.f2797K);
                    break;
                case 14:
                    Layout layout13 = constraint.f2783d;
                    layout13.f2799M = typedArray.getDimensionPixelSize(index, layout13.f2799M);
                    break;
                case 15:
                    Layout layout14 = constraint.f2783d;
                    layout14.f2802P = typedArray.getDimensionPixelSize(index, layout14.f2802P);
                    break;
                case 16:
                    Layout layout15 = constraint.f2783d;
                    layout15.f2798L = typedArray.getDimensionPixelSize(index, layout15.f2798L);
                    break;
                case 17:
                    Layout layout16 = constraint.f2783d;
                    layout16.f2822f = typedArray.getDimensionPixelOffset(index, layout16.f2822f);
                    break;
                case 18:
                    Layout layout17 = constraint.f2783d;
                    layout17.f2824g = typedArray.getDimensionPixelOffset(index, layout17.f2824g);
                    break;
                case 19:
                    Layout layout18 = constraint.f2783d;
                    layout18.f2826h = typedArray.getFloat(index, layout18.f2826h);
                    break;
                case 20:
                    Layout layout19 = constraint.f2783d;
                    layout19.f2844v = typedArray.getFloat(index, layout19.f2844v);
                    break;
                case 21:
                    Layout layout20 = constraint.f2783d;
                    layout20.f2820e = typedArray.getLayoutDimension(index, layout20.f2820e);
                    break;
                case 22:
                    PropertySet propertySet = constraint.f2781b;
                    propertySet.f2858b = typedArray.getInt(index, propertySet.f2858b);
                    PropertySet propertySet2 = constraint.f2781b;
                    propertySet2.f2858b = f2774a[propertySet2.f2858b];
                    break;
                case 23:
                    Layout layout21 = constraint.f2783d;
                    layout21.f2818d = typedArray.getLayoutDimension(index, layout21.f2818d);
                    break;
                case 24:
                    Layout layout22 = constraint.f2783d;
                    layout22.f2791E = typedArray.getDimensionPixelSize(index, layout22.f2791E);
                    break;
                case 25:
                    Layout layout23 = constraint.f2783d;
                    layout23.f2828i = m40480b(typedArray, index, layout23.f2828i);
                    break;
                case 26:
                    Layout layout24 = constraint.f2783d;
                    layout24.f2830j = m40480b(typedArray, index, layout24.f2830j);
                    break;
                case 27:
                    Layout layout25 = constraint.f2783d;
                    layout25.f2790D = typedArray.getInt(index, layout25.f2790D);
                    break;
                case 28:
                    Layout layout26 = constraint.f2783d;
                    layout26.f2792F = typedArray.getDimensionPixelSize(index, layout26.f2792F);
                    break;
                case 29:
                    Layout layout27 = constraint.f2783d;
                    layout27.f2832k = m40480b(typedArray, index, layout27.f2832k);
                    break;
                case 30:
                    Layout layout28 = constraint.f2783d;
                    layout28.f2834l = m40480b(typedArray, index, layout28.f2834l);
                    break;
                case 31:
                    if (Build.VERSION.SDK_INT >= 17) {
                        Layout layout29 = constraint.f2783d;
                        layout29.f2796J = typedArray.getDimensionPixelSize(index, layout29.f2796J);
                        break;
                    } else {
                        break;
                    }
                case 32:
                    Layout layout30 = constraint.f2783d;
                    layout30.f2840r = m40480b(typedArray, index, layout30.f2840r);
                    break;
                case 33:
                    Layout layout31 = constraint.f2783d;
                    layout31.f2841s = m40480b(typedArray, index, layout31.f2841s);
                    break;
                case 34:
                    Layout layout32 = constraint.f2783d;
                    layout32.f2793G = typedArray.getDimensionPixelSize(index, layout32.f2793G);
                    break;
                case 35:
                    Layout layout33 = constraint.f2783d;
                    layout33.f2836n = m40480b(typedArray, index, layout33.f2836n);
                    break;
                case 36:
                    Layout layout34 = constraint.f2783d;
                    layout34.f2835m = m40480b(typedArray, index, layout34.f2835m);
                    break;
                case 37:
                    Layout layout35 = constraint.f2783d;
                    layout35.f2845w = typedArray.getFloat(index, layout35.f2845w);
                    break;
                case 38:
                    constraint.f2780a = typedArray.getResourceId(index, constraint.f2780a);
                    break;
                case 39:
                    Layout layout36 = constraint.f2783d;
                    layout36.f2804R = typedArray.getFloat(index, layout36.f2804R);
                    break;
                case 40:
                    Layout layout37 = constraint.f2783d;
                    layout37.f2803Q = typedArray.getFloat(index, layout37.f2803Q);
                    break;
                case 41:
                    Layout layout38 = constraint.f2783d;
                    layout38.f2805S = typedArray.getInt(index, layout38.f2805S);
                    break;
                case 42:
                    Layout layout39 = constraint.f2783d;
                    layout39.f2806T = typedArray.getInt(index, layout39.f2806T);
                    break;
                case 43:
                    PropertySet propertySet3 = constraint.f2781b;
                    propertySet3.f2860d = typedArray.getFloat(index, propertySet3.f2860d);
                    break;
                case 44:
                    if (Build.VERSION.SDK_INT >= 21) {
                        Transform transform = constraint.f2784e;
                        transform.f2874m = true;
                        transform.f2875n = typedArray.getDimension(index, transform.f2875n);
                        break;
                    } else {
                        break;
                    }
                case 45:
                    Transform transform2 = constraint.f2784e;
                    transform2.f2865d = typedArray.getFloat(index, transform2.f2865d);
                    break;
                case 46:
                    Transform transform3 = constraint.f2784e;
                    transform3.f2866e = typedArray.getFloat(index, transform3.f2866e);
                    break;
                case 47:
                    Transform transform4 = constraint.f2784e;
                    transform4.f2867f = typedArray.getFloat(index, transform4.f2867f);
                    break;
                case 48:
                    Transform transform5 = constraint.f2784e;
                    transform5.f2868g = typedArray.getFloat(index, transform5.f2868g);
                    break;
                case 49:
                    Transform transform6 = constraint.f2784e;
                    transform6.f2869h = typedArray.getDimension(index, transform6.f2869h);
                    break;
                case 50:
                    Transform transform7 = constraint.f2784e;
                    transform7.f2870i = typedArray.getDimension(index, transform7.f2870i);
                    break;
                case 51:
                    Transform transform8 = constraint.f2784e;
                    transform8.f2871j = typedArray.getDimension(index, transform8.f2871j);
                    break;
                case 52:
                    Transform transform9 = constraint.f2784e;
                    transform9.f2872k = typedArray.getDimension(index, transform9.f2872k);
                    break;
                case 53:
                    if (Build.VERSION.SDK_INT >= 21) {
                        Transform transform10 = constraint.f2784e;
                        transform10.f2873l = typedArray.getDimension(index, transform10.f2873l);
                        break;
                    } else {
                        break;
                    }
                case 54:
                    Layout layout40 = constraint.f2783d;
                    layout40.f2807U = typedArray.getInt(index, layout40.f2807U);
                    break;
                case 55:
                    Layout layout41 = constraint.f2783d;
                    layout41.f2808V = typedArray.getInt(index, layout41.f2808V);
                    break;
                case 56:
                    Layout layout42 = constraint.f2783d;
                    layout42.f2809W = typedArray.getDimensionPixelSize(index, layout42.f2809W);
                    break;
                case 57:
                    Layout layout43 = constraint.f2783d;
                    layout43.f2810X = typedArray.getDimensionPixelSize(index, layout43.f2810X);
                    break;
                case 58:
                    Layout layout44 = constraint.f2783d;
                    layout44.f2811Y = typedArray.getDimensionPixelSize(index, layout44.f2811Y);
                    break;
                case 59:
                    Layout layout45 = constraint.f2783d;
                    layout45.f2812Z = typedArray.getDimensionPixelSize(index, layout45.f2812Z);
                    break;
                case 60:
                    Transform transform11 = constraint.f2784e;
                    transform11.f2864c = typedArray.getFloat(index, transform11.f2864c);
                    break;
                case 61:
                    Layout layout46 = constraint.f2783d;
                    layout46.f2847y = m40480b(typedArray, index, layout46.f2847y);
                    break;
                case 62:
                    Layout layout47 = constraint.f2783d;
                    layout47.f2848z = typedArray.getDimensionPixelSize(index, layout47.f2848z);
                    break;
                case 63:
                    Layout layout48 = constraint.f2783d;
                    layout48.f2787A = typedArray.getFloat(index, layout48.f2787A);
                    break;
                case 64:
                    Motion motion = constraint.f2782c;
                    motion.f2851c = m40480b(typedArray, index, motion.f2851c);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        constraint.f2782c.f2852d = typedArray.getString(index);
                        break;
                    } else {
                        constraint.f2782c.f2852d = Easing.f1618b[typedArray.getInteger(index, 0)];
                        break;
                    }
                case 66:
                    constraint.f2782c.f2854f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    Motion motion2 = constraint.f2782c;
                    motion2.f2856h = typedArray.getFloat(index, motion2.f2856h);
                    break;
                case 68:
                    PropertySet propertySet4 = constraint.f2781b;
                    propertySet4.f2861e = typedArray.getFloat(index, propertySet4.f2861e);
                    break;
                case 69:
                    constraint.f2783d.f2813aa = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    constraint.f2783d.f2815ba = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    Layout layout49 = constraint.f2783d;
                    layout49.f2817ca = typedArray.getInt(index, layout49.f2817ca);
                    break;
                case 73:
                    Layout layout50 = constraint.f2783d;
                    layout50.f2819da = typedArray.getDimensionPixelSize(index, layout50.f2819da);
                    break;
                case 74:
                    constraint.f2783d.f2825ga = typedArray.getString(index);
                    break;
                case 75:
                    Layout layout51 = constraint.f2783d;
                    layout51.f2833ka = typedArray.getBoolean(index, layout51.f2833ka);
                    break;
                case 76:
                    Motion motion3 = constraint.f2782c;
                    motion3.f2853e = typedArray.getInt(index, motion3.f2853e);
                    break;
                case 77:
                    constraint.f2783d.f2827ha = typedArray.getString(index);
                    break;
                case 78:
                    PropertySet propertySet5 = constraint.f2781b;
                    propertySet5.f2859c = typedArray.getInt(index, propertySet5.f2859c);
                    break;
                case 79:
                    Motion motion4 = constraint.f2782c;
                    motion4.f2855g = typedArray.getFloat(index, motion4.f2855g);
                    break;
                case 80:
                    Layout layout52 = constraint.f2783d;
                    layout52.f2829ia = typedArray.getBoolean(index, layout52.f2829ia);
                    break;
                case 81:
                    Layout layout53 = constraint.f2783d;
                    layout53.f2831ja = typedArray.getBoolean(index, layout53.f2831ja);
                    break;
                case 82:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f2775b.get(index));
                    break;
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f2775b.get(index));
                    break;
            }
        }
    }

    /* renamed from: a */
    public final int[] m40490a(View view, String str) {
        int i;
        Object a;
        String[] split = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i2 = 0;
        for (String str2 : split) {
            String trim = str2.trim();
            try {
                i = C0220R.C0224id.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = context.getResources().getIdentifier(trim, VUserManagerService.ATTR_ID, context.getPackageName());
            }
            if (i == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (a = ((ConstraintLayout) view.getParent()).m40526a(0, trim)) != null && (a instanceof Integer)) {
                i = ((Integer) a).intValue();
            }
            i2++;
            iArr[i2] = i;
        }
        return i2 != split.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    /* renamed from: a */
    public void m40484a(boolean z) {
        this.f2778e = z;
    }
}
