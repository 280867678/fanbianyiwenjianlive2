package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.p016a.Easing;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.widget.C0416R;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.constraintlayout.widget.c */
/* loaded from: classes.dex */
public class ConstraintSet {

    /* renamed from: A */
    private static final String f3696A = "XML parser error must be within a Constraint ";

    /* renamed from: E */
    private static final boolean f3697E = false;

    /* renamed from: G */
    private static final int f3699G = 1;

    /* renamed from: J */
    private static final int f3701J = 1;

    /* renamed from: K */
    private static final int f3702K = 2;

    /* renamed from: L */
    private static final int f3703L = 3;

    /* renamed from: M */
    private static final int f3704M = 4;

    /* renamed from: N */
    private static final int f3705N = 5;

    /* renamed from: O */
    private static final int f3706O = 6;

    /* renamed from: P */
    private static final int f3707P = 7;

    /* renamed from: Q */
    private static final int f3708Q = 8;

    /* renamed from: R */
    private static final int f3709R = 9;

    /* renamed from: S */
    private static final int f3710S = 10;

    /* renamed from: T */
    private static final int f3711T = 11;

    /* renamed from: U */
    private static final int f3712U = 12;

    /* renamed from: V */
    private static final int f3713V = 13;

    /* renamed from: W */
    private static final int f3714W = 14;

    /* renamed from: X */
    private static final int f3715X = 15;

    /* renamed from: Y */
    private static final int f3716Y = 16;

    /* renamed from: Z */
    private static final int f3717Z = 17;

    /* renamed from: a */
    public static final int f3718a = -1;

    /* renamed from: aA */
    private static final int f3719aA = 44;

    /* renamed from: aB */
    private static final int f3720aB = 45;

    /* renamed from: aC */
    private static final int f3721aC = 46;

    /* renamed from: aD */
    private static final int f3722aD = 47;

    /* renamed from: aE */
    private static final int f3723aE = 48;

    /* renamed from: aF */
    private static final int f3724aF = 49;

    /* renamed from: aG */
    private static final int f3725aG = 50;

    /* renamed from: aH */
    private static final int f3726aH = 51;

    /* renamed from: aI */
    private static final int f3727aI = 52;

    /* renamed from: aJ */
    private static final int f3728aJ = 53;

    /* renamed from: aK */
    private static final int f3729aK = 54;

    /* renamed from: aL */
    private static final int f3730aL = 55;

    /* renamed from: aM */
    private static final int f3731aM = 56;

    /* renamed from: aN */
    private static final int f3732aN = 57;

    /* renamed from: aO */
    private static final int f3733aO = 58;

    /* renamed from: aP */
    private static final int f3734aP = 59;

    /* renamed from: aQ */
    private static final int f3735aQ = 60;

    /* renamed from: aR */
    private static final int f3736aR = 61;

    /* renamed from: aS */
    private static final int f3737aS = 62;

    /* renamed from: aT */
    private static final int f3738aT = 63;

    /* renamed from: aU */
    private static final int f3739aU = 64;

    /* renamed from: aV */
    private static final int f3740aV = 65;

    /* renamed from: aW */
    private static final int f3741aW = 66;

    /* renamed from: aX */
    private static final int f3742aX = 67;

    /* renamed from: aY */
    private static final int f3743aY = 68;

    /* renamed from: aZ */
    private static final int f3744aZ = 69;

    /* renamed from: aa */
    private static final int f3745aa = 18;

    /* renamed from: ab */
    private static final int f3746ab = 19;

    /* renamed from: ac */
    private static final int f3747ac = 20;

    /* renamed from: ad */
    private static final int f3748ad = 21;

    /* renamed from: ae */
    private static final int f3749ae = 22;

    /* renamed from: af */
    private static final int f3750af = 23;

    /* renamed from: ag */
    private static final int f3751ag = 24;

    /* renamed from: ah */
    private static final int f3752ah = 25;

    /* renamed from: ai */
    private static final int f3753ai = 26;

    /* renamed from: aj */
    private static final int f3754aj = 27;

    /* renamed from: ak */
    private static final int f3755ak = 28;

    /* renamed from: al */
    private static final int f3756al = 29;

    /* renamed from: am */
    private static final int f3757am = 30;

    /* renamed from: an */
    private static final int f3758an = 31;

    /* renamed from: ao */
    private static final int f3759ao = 32;

    /* renamed from: ap */
    private static final int f3760ap = 33;

    /* renamed from: aq */
    private static final int f3761aq = 34;

    /* renamed from: ar */
    private static final int f3762ar = 35;

    /* renamed from: as */
    private static final int f3763as = 36;

    /* renamed from: at */
    private static final int f3764at = 37;

    /* renamed from: au */
    private static final int f3765au = 38;

    /* renamed from: av */
    private static final int f3766av = 39;

    /* renamed from: aw */
    private static final int f3767aw = 40;

    /* renamed from: ax */
    private static final int f3768ax = 41;

    /* renamed from: ay */
    private static final int f3769ay = 42;

    /* renamed from: az */
    private static final int f3770az = 43;

    /* renamed from: b */
    public static final int f3771b = 0;

    /* renamed from: ba */
    private static final int f3772ba = 70;

    /* renamed from: bb */
    private static final int f3773bb = 71;

    /* renamed from: bc */
    private static final int f3774bc = 72;

    /* renamed from: bd */
    private static final int f3775bd = 73;

    /* renamed from: be */
    private static final int f3776be = 74;

    /* renamed from: bf */
    private static final int f3777bf = 75;

    /* renamed from: bg */
    private static final int f3778bg = 76;

    /* renamed from: bh */
    private static final int f3779bh = 77;

    /* renamed from: bi */
    private static final int f3780bi = 78;

    /* renamed from: bj */
    private static final int f3781bj = 79;

    /* renamed from: bk */
    private static final int f3782bk = 80;

    /* renamed from: bl */
    private static final int f3783bl = 81;

    /* renamed from: bm */
    private static final int f3784bm = 82;

    /* renamed from: c */
    public static final int f3785c = -2;

    /* renamed from: d */
    public static final int f3786d = 1;

    /* renamed from: e */
    public static final int f3787e = 0;

    /* renamed from: f */
    public static final int f3788f = 0;

    /* renamed from: g */
    public static final int f3789g = 0;

    /* renamed from: h */
    public static final int f3790h = 1;

    /* renamed from: i */
    public static final int f3791i = 0;

    /* renamed from: j */
    public static final int f3792j = 1;

    /* renamed from: k */
    public static final int f3793k = 0;

    /* renamed from: l */
    public static final int f3794l = 4;

    /* renamed from: m */
    public static final int f3795m = 8;

    /* renamed from: n */
    public static final int f3796n = 1;

    /* renamed from: o */
    public static final int f3797o = 2;

    /* renamed from: p */
    public static final int f3798p = 3;

    /* renamed from: q */
    public static final int f3799q = 4;

    /* renamed from: r */
    public static final int f3800r = 5;

    /* renamed from: s */
    public static final int f3801s = 6;

    /* renamed from: t */
    public static final int f3802t = 7;

    /* renamed from: u */
    public static final int f3803u = 0;

    /* renamed from: v */
    public static final int f3804v = 1;

    /* renamed from: w */
    public static final int f3805w = 0;

    /* renamed from: x */
    public static final int f3806x = 1;

    /* renamed from: y */
    public static final int f3807y = 2;

    /* renamed from: z */
    private static final String f3808z = "ConstraintSet";

    /* renamed from: B */
    private boolean f3809B;

    /* renamed from: C */
    private HashMap<String, ConstraintAttribute> f3810C = new HashMap<>();

    /* renamed from: D */
    private boolean f3811D = true;

    /* renamed from: H */
    private HashMap<Integer, C0422a> f3812H = new HashMap<>();

    /* renamed from: F */
    private static final int[] f3698F = {0, 4, 8};

    /* renamed from: I */
    private static SparseIntArray f3700I = new SparseIntArray();

    /* renamed from: m */
    private String m40496m(int i) {
        switch (i) {
            case 1:
                return TtmlNode.f19455I;
            case 2:
                return TtmlNode.f19457K;
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return TtmlNode.f19458L;
            case 7:
                return TtmlNode.f19459M;
            default:
                return "undefined";
        }
    }

    static {
        f3700I.append(C0416R.styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintLeft_toRightOf, 26);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintRight_toLeftOf, 29);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintRight_toRightOf, 30);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintTop_toTopOf, 36);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintTop_toBottomOf, 35);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintBottom_toTopOf, 4);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        f3700I.append(C0416R.styleable.Constraint_layout_editor_absoluteX, 6);
        f3700I.append(C0416R.styleable.Constraint_layout_editor_absoluteY, 7);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintGuide_begin, 17);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintGuide_end, 18);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintGuide_percent, 19);
        f3700I.append(C0416R.styleable.Constraint_android_orientation, 27);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintStart_toEndOf, 32);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintStart_toStartOf, 33);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintEnd_toStartOf, 10);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintEnd_toEndOf, 9);
        f3700I.append(C0416R.styleable.Constraint_layout_goneMarginLeft, 13);
        f3700I.append(C0416R.styleable.Constraint_layout_goneMarginTop, 16);
        f3700I.append(C0416R.styleable.Constraint_layout_goneMarginRight, 14);
        f3700I.append(C0416R.styleable.Constraint_layout_goneMarginBottom, 11);
        f3700I.append(C0416R.styleable.Constraint_layout_goneMarginStart, 15);
        f3700I.append(C0416R.styleable.Constraint_layout_goneMarginEnd, 12);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintVertical_weight, 40);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintHorizontal_weight, 39);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintHorizontal_chainStyle, 41);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintVertical_chainStyle, 42);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintHorizontal_bias, 20);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintVertical_bias, 37);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintDimensionRatio, 5);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintLeft_creator, 82);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintTop_creator, 82);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintRight_creator, 82);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintBottom_creator, 82);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintBaseline_creator, 82);
        f3700I.append(C0416R.styleable.Constraint_android_layout_marginLeft, 24);
        f3700I.append(C0416R.styleable.Constraint_android_layout_marginRight, 28);
        f3700I.append(C0416R.styleable.Constraint_android_layout_marginStart, 31);
        f3700I.append(C0416R.styleable.Constraint_android_layout_marginEnd, 8);
        f3700I.append(C0416R.styleable.Constraint_android_layout_marginTop, 34);
        f3700I.append(C0416R.styleable.Constraint_android_layout_marginBottom, 2);
        f3700I.append(C0416R.styleable.Constraint_android_layout_width, 23);
        f3700I.append(C0416R.styleable.Constraint_android_layout_height, 21);
        f3700I.append(C0416R.styleable.Constraint_android_visibility, 22);
        f3700I.append(C0416R.styleable.Constraint_android_alpha, 43);
        f3700I.append(C0416R.styleable.Constraint_android_elevation, 44);
        f3700I.append(C0416R.styleable.Constraint_android_rotationX, 45);
        f3700I.append(C0416R.styleable.Constraint_android_rotationY, 46);
        f3700I.append(C0416R.styleable.Constraint_android_rotation, 60);
        f3700I.append(C0416R.styleable.Constraint_android_scaleX, 47);
        f3700I.append(C0416R.styleable.Constraint_android_scaleY, 48);
        f3700I.append(C0416R.styleable.Constraint_android_transformPivotX, 49);
        f3700I.append(C0416R.styleable.Constraint_android_transformPivotY, 50);
        f3700I.append(C0416R.styleable.Constraint_android_translationX, 51);
        f3700I.append(C0416R.styleable.Constraint_android_translationY, 52);
        f3700I.append(C0416R.styleable.Constraint_android_translationZ, 53);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintWidth_default, 54);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintHeight_default, 55);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintWidth_max, 56);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintHeight_max, 57);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintWidth_min, 58);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintHeight_min, 59);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintCircle, 61);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintCircleRadius, 62);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintCircleAngle, 63);
        f3700I.append(C0416R.styleable.Constraint_animate_relativeTo, 64);
        f3700I.append(C0416R.styleable.Constraint_transitionEasing, 65);
        f3700I.append(C0416R.styleable.Constraint_drawPath, 66);
        f3700I.append(C0416R.styleable.Constraint_transitionPathRotate, 67);
        f3700I.append(C0416R.styleable.Constraint_motionStagger, 79);
        f3700I.append(C0416R.styleable.Constraint_android_id, 38);
        f3700I.append(C0416R.styleable.Constraint_motionProgress, 68);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintWidth_percent, 69);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintHeight_percent, 70);
        f3700I.append(C0416R.styleable.Constraint_chainUseRtl, 71);
        f3700I.append(C0416R.styleable.Constraint_barrierDirection, 72);
        f3700I.append(C0416R.styleable.Constraint_barrierMargin, 73);
        f3700I.append(C0416R.styleable.Constraint_constraint_referenced_ids, 74);
        f3700I.append(C0416R.styleable.Constraint_barrierAllowsGoneWidgets, 75);
        f3700I.append(C0416R.styleable.Constraint_pathMotionArc, 76);
        f3700I.append(C0416R.styleable.Constraint_layout_constraintTag, 77);
        f3700I.append(C0416R.styleable.Constraint_visibilityMode, 78);
        f3700I.append(C0416R.styleable.Constraint_layout_constrainedWidth, 80);
        f3700I.append(C0416R.styleable.Constraint_layout_constrainedHeight, 81);
    }

    /* renamed from: a */
    public HashMap<String, ConstraintAttribute> m40597a() {
        return this.f3810C;
    }

    /* renamed from: a */
    public C0422a m40596a(int i) {
        return m40499l(i);
    }

    /* renamed from: a */
    public void m40564a(ConstraintSet cVar) {
        for (Integer num : cVar.f3812H.keySet()) {
            int intValue = num.intValue();
            C0422a aVar = cVar.f3812H.get(num);
            if (!this.f3812H.containsKey(Integer.valueOf(intValue))) {
                this.f3812H.put(Integer.valueOf(intValue), new C0422a());
            }
            C0422a aVar2 = this.f3812H.get(Integer.valueOf(intValue));
            if (!aVar2.f3816d.f3910b) {
                aVar2.f3816d.m40459a(aVar.f3816d);
            }
            if (!aVar2.f3814b.f3948a) {
                aVar2.f3814b.m40455a(aVar.f3814b);
            }
            if (!aVar2.f3817e.f3965a) {
                aVar2.f3817e.m40453a(aVar.f3817e);
            }
            if (!aVar2.f3815c.f3941a) {
                aVar2.f3815c.m40457a(aVar.f3815c);
            }
            for (String str : aVar.f3818f.keySet()) {
                if (!aVar2.f3818f.containsKey(str)) {
                    aVar2.f3818f.put(str, aVar.f3818f.get(str));
                }
            }
        }
    }

    /* renamed from: a */
    public void m40568a(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (!this.f3811D || id != -1) {
                if (!this.f3812H.containsKey(Integer.valueOf(id))) {
                    this.f3812H.put(Integer.valueOf(id), new C0422a());
                }
                C0422a aVar = this.f3812H.get(Integer.valueOf(id));
                if (!aVar.f3816d.f3910b) {
                    aVar.m40477a(id, layoutParams);
                    if (childAt instanceof ConstraintHelper) {
                        aVar.f3816d.f3904af = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            aVar.f3816d.f3909ak = barrier.m40730a();
                            aVar.f3816d.f3901ac = barrier.getType();
                            aVar.f3816d.f3902ad = barrier.getMargin();
                        }
                    }
                    aVar.f3816d.f3910b = true;
                }
                if (!aVar.f3814b.f3948a) {
                    aVar.f3814b.f3949b = childAt.getVisibility();
                    aVar.f3814b.f3951d = childAt.getAlpha();
                    aVar.f3814b.f3948a = true;
                }
                if (Build.VERSION.SDK_INT >= 17 && !aVar.f3817e.f3965a) {
                    aVar.f3817e.f3965a = true;
                    aVar.f3817e.f3966b = childAt.getRotation();
                    aVar.f3817e.f3967c = childAt.getRotationX();
                    aVar.f3817e.f3968d = childAt.getRotationY();
                    aVar.f3817e.f3969e = childAt.getScaleX();
                    aVar.f3817e.f3970f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (!(pivotX == 0.0d && pivotY == 0.0d)) {
                        aVar.f3817e.f3971g = pivotX;
                        aVar.f3817e.f3972h = pivotY;
                    }
                    aVar.f3817e.f3973i = childAt.getTranslationX();
                    aVar.f3817e.f3974j = childAt.getTranslationY();
                    if (Build.VERSION.SDK_INT >= 21) {
                        aVar.f3817e.f3975k = childAt.getTranslationZ();
                        if (aVar.f3817e.f3976l) {
                            aVar.f3817e.f3977m = childAt.getElevation();
                        }
                    }
                }
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    /* compiled from: ConstraintSet.java */
    /* renamed from: androidx.constraintlayout.widget.c$b */
    /* loaded from: classes.dex */
    public static class C0423b {

        /* renamed from: aA */
        private static final int f3819aA = 15;

        /* renamed from: aB */
        private static final int f3820aB = 16;

        /* renamed from: aC */
        private static final int f3821aC = 17;

        /* renamed from: aD */
        private static final int f3822aD = 18;

        /* renamed from: aE */
        private static final int f3823aE = 19;

        /* renamed from: aF */
        private static final int f3824aF = 20;

        /* renamed from: aG */
        private static final int f3825aG = 21;

        /* renamed from: aH */
        private static final int f3826aH = 22;

        /* renamed from: aI */
        private static final int f3827aI = 23;

        /* renamed from: aJ */
        private static final int f3828aJ = 24;

        /* renamed from: aK */
        private static final int f3829aK = 25;

        /* renamed from: aL */
        private static final int f3830aL = 26;

        /* renamed from: aM */
        private static final int f3831aM = 27;

        /* renamed from: aN */
        private static final int f3832aN = 28;

        /* renamed from: aO */
        private static final int f3833aO = 29;

        /* renamed from: aP */
        private static final int f3834aP = 30;

        /* renamed from: aQ */
        private static final int f3835aQ = 31;

        /* renamed from: aR */
        private static final int f3836aR = 32;

        /* renamed from: aS */
        private static final int f3837aS = 33;

        /* renamed from: aT */
        private static final int f3838aT = 34;

        /* renamed from: aU */
        private static final int f3839aU = 35;

        /* renamed from: aV */
        private static final int f3840aV = 36;

        /* renamed from: aW */
        private static final int f3841aW = 37;

        /* renamed from: aX */
        private static final int f3842aX = 38;

        /* renamed from: aY */
        private static final int f3843aY = 39;

        /* renamed from: aZ */
        private static final int f3844aZ = 40;

        /* renamed from: al */
        private static SparseIntArray f3845al = new SparseIntArray();

        /* renamed from: am */
        private static final int f3846am = 1;

        /* renamed from: an */
        private static final int f3847an = 2;

        /* renamed from: ao */
        private static final int f3848ao = 3;

        /* renamed from: ap */
        private static final int f3849ap = 4;

        /* renamed from: aq */
        private static final int f3850aq = 5;

        /* renamed from: ar */
        private static final int f3851ar = 6;

        /* renamed from: as */
        private static final int f3852as = 7;

        /* renamed from: at */
        private static final int f3853at = 8;

        /* renamed from: au */
        private static final int f3854au = 9;

        /* renamed from: av */
        private static final int f3855av = 10;

        /* renamed from: aw */
        private static final int f3856aw = 11;

        /* renamed from: ax */
        private static final int f3857ax = 12;

        /* renamed from: ay */
        private static final int f3858ay = 13;

        /* renamed from: az */
        private static final int f3859az = 14;

        /* renamed from: ba */
        private static final int f3860ba = 61;

        /* renamed from: bb */
        private static final int f3861bb = 62;

        /* renamed from: bc */
        private static final int f3862bc = 63;

        /* renamed from: bd */
        private static final int f3863bd = 69;

        /* renamed from: be */
        private static final int f3864be = 70;

        /* renamed from: bf */
        private static final int f3865bf = 71;

        /* renamed from: bg */
        private static final int f3866bg = 72;

        /* renamed from: bh */
        private static final int f3867bh = 73;

        /* renamed from: bi */
        private static final int f3868bi = 74;

        /* renamed from: bj */
        private static final int f3869bj = 75;

        /* renamed from: bk */
        private static final int f3870bk = 76;

        /* renamed from: e */
        public static final int f3871e = -1;

        /* renamed from: af */
        public int[] f3904af;

        /* renamed from: ag */
        public String f3905ag;

        /* renamed from: ah */
        public String f3906ah;

        /* renamed from: c */
        public int f3911c;

        /* renamed from: d */
        public int f3912d;

        /* renamed from: a */
        public boolean f3898a = false;

        /* renamed from: b */
        public boolean f3910b = false;

        /* renamed from: f */
        public int f3913f = -1;

        /* renamed from: g */
        public int f3914g = -1;

        /* renamed from: h */
        public float f3915h = -1.0f;

        /* renamed from: i */
        public int f3916i = -1;

        /* renamed from: j */
        public int f3917j = -1;

        /* renamed from: k */
        public int f3918k = -1;

        /* renamed from: l */
        public int f3919l = -1;

        /* renamed from: m */
        public int f3920m = -1;

        /* renamed from: n */
        public int f3921n = -1;

        /* renamed from: o */
        public int f3922o = -1;

        /* renamed from: p */
        public int f3923p = -1;

        /* renamed from: q */
        public int f3924q = -1;

        /* renamed from: r */
        public int f3925r = -1;

        /* renamed from: s */
        public int f3926s = -1;

        /* renamed from: t */
        public int f3927t = -1;

        /* renamed from: u */
        public int f3928u = -1;

        /* renamed from: v */
        public float f3929v = 0.5f;

        /* renamed from: w */
        public float f3930w = 0.5f;

        /* renamed from: x */
        public String f3931x = null;

        /* renamed from: y */
        public int f3932y = -1;

        /* renamed from: z */
        public int f3933z = 0;

        /* renamed from: A */
        public float f3872A = 0.0f;

        /* renamed from: B */
        public int f3873B = -1;

        /* renamed from: C */
        public int f3874C = -1;

        /* renamed from: D */
        public int f3875D = -1;

        /* renamed from: E */
        public int f3876E = -1;

        /* renamed from: F */
        public int f3877F = -1;

        /* renamed from: G */
        public int f3878G = -1;

        /* renamed from: H */
        public int f3879H = -1;

        /* renamed from: I */
        public int f3880I = -1;

        /* renamed from: J */
        public int f3881J = -1;

        /* renamed from: K */
        public int f3882K = -1;

        /* renamed from: L */
        public int f3883L = -1;

        /* renamed from: M */
        public int f3884M = -1;

        /* renamed from: N */
        public int f3885N = -1;

        /* renamed from: O */
        public int f3886O = -1;

        /* renamed from: P */
        public int f3887P = -1;

        /* renamed from: Q */
        public float f3888Q = -1.0f;

        /* renamed from: R */
        public float f3889R = -1.0f;

        /* renamed from: S */
        public int f3890S = 0;

        /* renamed from: T */
        public int f3891T = 0;

        /* renamed from: U */
        public int f3892U = 0;

        /* renamed from: V */
        public int f3893V = 0;

        /* renamed from: W */
        public int f3894W = -1;

        /* renamed from: X */
        public int f3895X = -1;

        /* renamed from: Y */
        public int f3896Y = -1;

        /* renamed from: Z */
        public int f3897Z = -1;

        /* renamed from: aa */
        public float f3899aa = 1.0f;

        /* renamed from: ab */
        public float f3900ab = 1.0f;

        /* renamed from: ac */
        public int f3901ac = -1;

        /* renamed from: ad */
        public int f3902ad = 0;

        /* renamed from: ae */
        public int f3903ae = -1;

        /* renamed from: ai */
        public boolean f3907ai = false;

        /* renamed from: aj */
        public boolean f3908aj = false;

        /* renamed from: ak */
        public boolean f3909ak = true;

        /* renamed from: a */
        public void m40459a(C0423b bVar) {
            this.f3898a = bVar.f3898a;
            this.f3911c = bVar.f3911c;
            this.f3910b = bVar.f3910b;
            this.f3912d = bVar.f3912d;
            this.f3913f = bVar.f3913f;
            this.f3914g = bVar.f3914g;
            this.f3915h = bVar.f3915h;
            this.f3916i = bVar.f3916i;
            this.f3917j = bVar.f3917j;
            this.f3918k = bVar.f3918k;
            this.f3919l = bVar.f3919l;
            this.f3920m = bVar.f3920m;
            this.f3921n = bVar.f3921n;
            this.f3922o = bVar.f3922o;
            this.f3923p = bVar.f3923p;
            this.f3924q = bVar.f3924q;
            this.f3925r = bVar.f3925r;
            this.f3926s = bVar.f3926s;
            this.f3927t = bVar.f3927t;
            this.f3928u = bVar.f3928u;
            this.f3929v = bVar.f3929v;
            this.f3930w = bVar.f3930w;
            this.f3931x = bVar.f3931x;
            this.f3932y = bVar.f3932y;
            this.f3933z = bVar.f3933z;
            this.f3872A = bVar.f3872A;
            this.f3873B = bVar.f3873B;
            this.f3874C = bVar.f3874C;
            this.f3875D = bVar.f3875D;
            this.f3876E = bVar.f3876E;
            this.f3877F = bVar.f3877F;
            this.f3878G = bVar.f3878G;
            this.f3879H = bVar.f3879H;
            this.f3880I = bVar.f3880I;
            this.f3881J = bVar.f3881J;
            this.f3882K = bVar.f3882K;
            this.f3883L = bVar.f3883L;
            this.f3884M = bVar.f3884M;
            this.f3885N = bVar.f3885N;
            this.f3886O = bVar.f3886O;
            this.f3887P = bVar.f3887P;
            this.f3888Q = bVar.f3888Q;
            this.f3889R = bVar.f3889R;
            this.f3890S = bVar.f3890S;
            this.f3891T = bVar.f3891T;
            this.f3892U = bVar.f3892U;
            this.f3893V = bVar.f3893V;
            this.f3894W = bVar.f3894W;
            this.f3895X = bVar.f3895X;
            this.f3896Y = bVar.f3896Y;
            this.f3897Z = bVar.f3897Z;
            this.f3899aa = bVar.f3899aa;
            this.f3900ab = bVar.f3900ab;
            this.f3901ac = bVar.f3901ac;
            this.f3902ad = bVar.f3902ad;
            this.f3903ae = bVar.f3903ae;
            this.f3906ah = bVar.f3906ah;
            int[] iArr = bVar.f3904af;
            if (iArr != null) {
                this.f3904af = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f3904af = null;
            }
            this.f3905ag = bVar.f3905ag;
            this.f3907ai = bVar.f3907ai;
            this.f3908aj = bVar.f3908aj;
            this.f3909ak = bVar.f3909ak;
        }

        static {
            f3845al.append(C0416R.styleable.Layout_layout_constraintLeft_toLeftOf, 24);
            f3845al.append(C0416R.styleable.Layout_layout_constraintLeft_toRightOf, 25);
            f3845al.append(C0416R.styleable.Layout_layout_constraintRight_toLeftOf, 28);
            f3845al.append(C0416R.styleable.Layout_layout_constraintRight_toRightOf, 29);
            f3845al.append(C0416R.styleable.Layout_layout_constraintTop_toTopOf, 35);
            f3845al.append(C0416R.styleable.Layout_layout_constraintTop_toBottomOf, 34);
            f3845al.append(C0416R.styleable.Layout_layout_constraintBottom_toTopOf, 4);
            f3845al.append(C0416R.styleable.Layout_layout_constraintBottom_toBottomOf, 3);
            f3845al.append(C0416R.styleable.Layout_layout_constraintBaseline_toBaselineOf, 1);
            f3845al.append(C0416R.styleable.Layout_layout_editor_absoluteX, 6);
            f3845al.append(C0416R.styleable.Layout_layout_editor_absoluteY, 7);
            f3845al.append(C0416R.styleable.Layout_layout_constraintGuide_begin, 17);
            f3845al.append(C0416R.styleable.Layout_layout_constraintGuide_end, 18);
            f3845al.append(C0416R.styleable.Layout_layout_constraintGuide_percent, 19);
            f3845al.append(C0416R.styleable.Layout_android_orientation, 26);
            f3845al.append(C0416R.styleable.Layout_layout_constraintStart_toEndOf, 31);
            f3845al.append(C0416R.styleable.Layout_layout_constraintStart_toStartOf, 32);
            f3845al.append(C0416R.styleable.Layout_layout_constraintEnd_toStartOf, 10);
            f3845al.append(C0416R.styleable.Layout_layout_constraintEnd_toEndOf, 9);
            f3845al.append(C0416R.styleable.Layout_layout_goneMarginLeft, 13);
            f3845al.append(C0416R.styleable.Layout_layout_goneMarginTop, 16);
            f3845al.append(C0416R.styleable.Layout_layout_goneMarginRight, 14);
            f3845al.append(C0416R.styleable.Layout_layout_goneMarginBottom, 11);
            f3845al.append(C0416R.styleable.Layout_layout_goneMarginStart, 15);
            f3845al.append(C0416R.styleable.Layout_layout_goneMarginEnd, 12);
            f3845al.append(C0416R.styleable.Layout_layout_constraintVertical_weight, 38);
            f3845al.append(C0416R.styleable.Layout_layout_constraintHorizontal_weight, 37);
            f3845al.append(C0416R.styleable.Layout_layout_constraintHorizontal_chainStyle, 39);
            f3845al.append(C0416R.styleable.Layout_layout_constraintVertical_chainStyle, 40);
            f3845al.append(C0416R.styleable.Layout_layout_constraintHorizontal_bias, 20);
            f3845al.append(C0416R.styleable.Layout_layout_constraintVertical_bias, 36);
            f3845al.append(C0416R.styleable.Layout_layout_constraintDimensionRatio, 5);
            f3845al.append(C0416R.styleable.Layout_layout_constraintLeft_creator, 76);
            f3845al.append(C0416R.styleable.Layout_layout_constraintTop_creator, 76);
            f3845al.append(C0416R.styleable.Layout_layout_constraintRight_creator, 76);
            f3845al.append(C0416R.styleable.Layout_layout_constraintBottom_creator, 76);
            f3845al.append(C0416R.styleable.Layout_layout_constraintBaseline_creator, 76);
            f3845al.append(C0416R.styleable.Layout_android_layout_marginLeft, 23);
            f3845al.append(C0416R.styleable.Layout_android_layout_marginRight, 27);
            f3845al.append(C0416R.styleable.Layout_android_layout_marginStart, 30);
            f3845al.append(C0416R.styleable.Layout_android_layout_marginEnd, 8);
            f3845al.append(C0416R.styleable.Layout_android_layout_marginTop, 33);
            f3845al.append(C0416R.styleable.Layout_android_layout_marginBottom, 2);
            f3845al.append(C0416R.styleable.Layout_android_layout_width, 22);
            f3845al.append(C0416R.styleable.Layout_android_layout_height, 21);
            f3845al.append(C0416R.styleable.Layout_layout_constraintCircle, 61);
            f3845al.append(C0416R.styleable.Layout_layout_constraintCircleRadius, 62);
            f3845al.append(C0416R.styleable.Layout_layout_constraintCircleAngle, 63);
            f3845al.append(C0416R.styleable.Layout_layout_constraintWidth_percent, 69);
            f3845al.append(C0416R.styleable.Layout_layout_constraintHeight_percent, 70);
            f3845al.append(C0416R.styleable.Layout_chainUseRtl, 71);
            f3845al.append(C0416R.styleable.Layout_barrierDirection, 72);
            f3845al.append(C0416R.styleable.Layout_barrierMargin, 73);
            f3845al.append(C0416R.styleable.Layout_constraint_referenced_ids, 74);
            f3845al.append(C0416R.styleable.Layout_barrierAllowsGoneWidgets, 75);
        }

        /* renamed from: a */
        void m40461a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416R.styleable.Layout);
            this.f3910b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                int i2 = f3845al.get(index);
                switch (i2) {
                    case 1:
                        this.f3924q = ConstraintSet.m40549b(obtainStyledAttributes, index, this.f3924q);
                        break;
                    case 2:
                        this.f3879H = obtainStyledAttributes.getDimensionPixelSize(index, this.f3879H);
                        break;
                    case 3:
                        this.f3923p = ConstraintSet.m40549b(obtainStyledAttributes, index, this.f3923p);
                        break;
                    case 4:
                        this.f3922o = ConstraintSet.m40549b(obtainStyledAttributes, index, this.f3922o);
                        break;
                    case 5:
                        this.f3931x = obtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.f3873B = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3873B);
                        break;
                    case 7:
                        this.f3874C = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3874C);
                        break;
                    case 8:
                        if (Build.VERSION.SDK_INT >= 17) {
                            this.f3880I = obtainStyledAttributes.getDimensionPixelSize(index, this.f3880I);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        this.f3928u = ConstraintSet.m40549b(obtainStyledAttributes, index, this.f3928u);
                        break;
                    case 10:
                        this.f3927t = ConstraintSet.m40549b(obtainStyledAttributes, index, this.f3927t);
                        break;
                    case 11:
                        this.f3885N = obtainStyledAttributes.getDimensionPixelSize(index, this.f3885N);
                        break;
                    case 12:
                        this.f3886O = obtainStyledAttributes.getDimensionPixelSize(index, this.f3886O);
                        break;
                    case 13:
                        this.f3882K = obtainStyledAttributes.getDimensionPixelSize(index, this.f3882K);
                        break;
                    case 14:
                        this.f3884M = obtainStyledAttributes.getDimensionPixelSize(index, this.f3884M);
                        break;
                    case 15:
                        this.f3887P = obtainStyledAttributes.getDimensionPixelSize(index, this.f3887P);
                        break;
                    case 16:
                        this.f3883L = obtainStyledAttributes.getDimensionPixelSize(index, this.f3883L);
                        break;
                    case 17:
                        this.f3913f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3913f);
                        break;
                    case 18:
                        this.f3914g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3914g);
                        break;
                    case 19:
                        this.f3915h = obtainStyledAttributes.getFloat(index, this.f3915h);
                        break;
                    case 20:
                        this.f3929v = obtainStyledAttributes.getFloat(index, this.f3929v);
                        break;
                    case 21:
                        this.f3912d = obtainStyledAttributes.getLayoutDimension(index, this.f3912d);
                        break;
                    case 22:
                        this.f3911c = obtainStyledAttributes.getLayoutDimension(index, this.f3911c);
                        break;
                    case 23:
                        this.f3876E = obtainStyledAttributes.getDimensionPixelSize(index, this.f3876E);
                        break;
                    case 24:
                        this.f3916i = ConstraintSet.m40549b(obtainStyledAttributes, index, this.f3916i);
                        break;
                    case 25:
                        this.f3917j = ConstraintSet.m40549b(obtainStyledAttributes, index, this.f3917j);
                        break;
                    case 26:
                        this.f3875D = obtainStyledAttributes.getInt(index, this.f3875D);
                        break;
                    case 27:
                        this.f3877F = obtainStyledAttributes.getDimensionPixelSize(index, this.f3877F);
                        break;
                    case 28:
                        this.f3918k = ConstraintSet.m40549b(obtainStyledAttributes, index, this.f3918k);
                        break;
                    case 29:
                        this.f3919l = ConstraintSet.m40549b(obtainStyledAttributes, index, this.f3919l);
                        break;
                    case 30:
                        if (Build.VERSION.SDK_INT >= 17) {
                            this.f3881J = obtainStyledAttributes.getDimensionPixelSize(index, this.f3881J);
                            break;
                        } else {
                            break;
                        }
                    case 31:
                        this.f3925r = ConstraintSet.m40549b(obtainStyledAttributes, index, this.f3925r);
                        break;
                    case 32:
                        this.f3926s = ConstraintSet.m40549b(obtainStyledAttributes, index, this.f3926s);
                        break;
                    case 33:
                        this.f3878G = obtainStyledAttributes.getDimensionPixelSize(index, this.f3878G);
                        break;
                    case 34:
                        this.f3921n = ConstraintSet.m40549b(obtainStyledAttributes, index, this.f3921n);
                        break;
                    case 35:
                        this.f3920m = ConstraintSet.m40549b(obtainStyledAttributes, index, this.f3920m);
                        break;
                    case 36:
                        this.f3930w = obtainStyledAttributes.getFloat(index, this.f3930w);
                        break;
                    case 37:
                        this.f3889R = obtainStyledAttributes.getFloat(index, this.f3889R);
                        break;
                    case 38:
                        this.f3888Q = obtainStyledAttributes.getFloat(index, this.f3888Q);
                        break;
                    case 39:
                        this.f3890S = obtainStyledAttributes.getInt(index, this.f3890S);
                        break;
                    case 40:
                        this.f3891T = obtainStyledAttributes.getInt(index, this.f3891T);
                        break;
                    default:
                        switch (i2) {
                            case 54:
                                this.f3892U = obtainStyledAttributes.getInt(index, this.f3892U);
                                continue;
                            case 55:
                                this.f3893V = obtainStyledAttributes.getInt(index, this.f3893V);
                                continue;
                            case 56:
                                this.f3894W = obtainStyledAttributes.getDimensionPixelSize(index, this.f3894W);
                                continue;
                            case 57:
                                this.f3895X = obtainStyledAttributes.getDimensionPixelSize(index, this.f3895X);
                                continue;
                            case 58:
                                this.f3896Y = obtainStyledAttributes.getDimensionPixelSize(index, this.f3896Y);
                                continue;
                            case 59:
                                this.f3897Z = obtainStyledAttributes.getDimensionPixelSize(index, this.f3897Z);
                                continue;
                            default:
                                switch (i2) {
                                    case 61:
                                        this.f3932y = ConstraintSet.m40549b(obtainStyledAttributes, index, this.f3932y);
                                        continue;
                                    case 62:
                                        this.f3933z = obtainStyledAttributes.getDimensionPixelSize(index, this.f3933z);
                                        continue;
                                    case 63:
                                        this.f3872A = obtainStyledAttributes.getFloat(index, this.f3872A);
                                        continue;
                                    default:
                                        switch (i2) {
                                            case 69:
                                                this.f3899aa = obtainStyledAttributes.getFloat(index, 1.0f);
                                                continue;
                                            case 70:
                                                this.f3900ab = obtainStyledAttributes.getFloat(index, 1.0f);
                                                continue;
                                            case 71:
                                                Log.e(ConstraintSet.f3808z, "CURRENTLY UNSUPPORTED");
                                                continue;
                                            case 72:
                                                this.f3901ac = obtainStyledAttributes.getInt(index, this.f3901ac);
                                                continue;
                                            case 73:
                                                this.f3902ad = obtainStyledAttributes.getDimensionPixelSize(index, this.f3902ad);
                                                continue;
                                            case 74:
                                                this.f3905ag = obtainStyledAttributes.getString(index);
                                                continue;
                                            case 75:
                                                this.f3909ak = obtainStyledAttributes.getBoolean(index, this.f3909ak);
                                                continue;
                                            case 76:
                                                Log.w(ConstraintSet.f3808z, "unused attribute 0x" + Integer.toHexString(index) + "   " + f3845al.get(index));
                                                continue;
                                            case 77:
                                                this.f3906ah = obtainStyledAttributes.getString(index);
                                                continue;
                                            default:
                                                switch (i2) {
                                                    case 80:
                                                        this.f3907ai = obtainStyledAttributes.getBoolean(index, this.f3907ai);
                                                        continue;
                                                    case 81:
                                                        this.f3908aj = obtainStyledAttributes.getBoolean(index, this.f3908aj);
                                                        continue;
                                                    default:
                                                        Log.w(ConstraintSet.f3808z, "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f3845al.get(index));
                                                        continue;
                                                        continue;
                                                        continue;
                                                        continue;
                                                }
                                        }
                                }
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public void m40460a(MotionScene sVar, StringBuilder sb) {
            Field[] declaredFields = getClass().getDeclaredFields();
            sb.append("\n");
            for (Field field : declaredFields) {
                String name = field.getName();
                if (!Modifier.isStatic(field.getModifiers())) {
                    try {
                        Object obj = field.get(this);
                        Class<?> type = field.getType();
                        if (type == Integer.TYPE) {
                            Integer num = (Integer) obj;
                            if (num.intValue() != -1) {
                                Object f = sVar.m41584f(num.intValue());
                                sb.append("    ");
                                sb.append(name);
                                sb.append(" = \"");
                                if (f == null) {
                                    f = num;
                                }
                                sb.append(f);
                                sb.append("\"\n");
                            }
                        } else if (type == Float.TYPE) {
                            Float f2 = (Float) obj;
                            if (f2.floatValue() != -1.0f) {
                                sb.append("    ");
                                sb.append(name);
                                sb.append(" = \"");
                                sb.append(f2);
                                sb.append("\"\n");
                            }
                        }
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    /* compiled from: ConstraintSet.java */
    /* renamed from: androidx.constraintlayout.widget.c$e */
    /* loaded from: classes.dex */
    public static class C0426e {

        /* renamed from: n */
        private static SparseIntArray f3953n = new SparseIntArray();

        /* renamed from: o */
        private static final int f3954o = 1;

        /* renamed from: p */
        private static final int f3955p = 2;

        /* renamed from: q */
        private static final int f3956q = 3;

        /* renamed from: r */
        private static final int f3957r = 4;

        /* renamed from: s */
        private static final int f3958s = 5;

        /* renamed from: t */
        private static final int f3959t = 6;

        /* renamed from: u */
        private static final int f3960u = 7;

        /* renamed from: v */
        private static final int f3961v = 8;

        /* renamed from: w */
        private static final int f3962w = 9;

        /* renamed from: x */
        private static final int f3963x = 10;

        /* renamed from: y */
        private static final int f3964y = 11;

        /* renamed from: a */
        public boolean f3965a = false;

        /* renamed from: b */
        public float f3966b = 0.0f;

        /* renamed from: c */
        public float f3967c = 0.0f;

        /* renamed from: d */
        public float f3968d = 0.0f;

        /* renamed from: e */
        public float f3969e = 1.0f;

        /* renamed from: f */
        public float f3970f = 1.0f;

        /* renamed from: g */
        public float f3971g = Float.NaN;

        /* renamed from: h */
        public float f3972h = Float.NaN;

        /* renamed from: i */
        public float f3973i = 0.0f;

        /* renamed from: j */
        public float f3974j = 0.0f;

        /* renamed from: k */
        public float f3975k = 0.0f;

        /* renamed from: l */
        public boolean f3976l = false;

        /* renamed from: m */
        public float f3977m = 0.0f;

        /* renamed from: a */
        public void m40453a(C0426e eVar) {
            this.f3965a = eVar.f3965a;
            this.f3966b = eVar.f3966b;
            this.f3967c = eVar.f3967c;
            this.f3968d = eVar.f3968d;
            this.f3969e = eVar.f3969e;
            this.f3970f = eVar.f3970f;
            this.f3971g = eVar.f3971g;
            this.f3972h = eVar.f3972h;
            this.f3973i = eVar.f3973i;
            this.f3974j = eVar.f3974j;
            this.f3975k = eVar.f3975k;
            this.f3976l = eVar.f3976l;
            this.f3977m = eVar.f3977m;
        }

        static {
            f3953n.append(C0416R.styleable.Transform_android_rotation, 1);
            f3953n.append(C0416R.styleable.Transform_android_rotationX, 2);
            f3953n.append(C0416R.styleable.Transform_android_rotationY, 3);
            f3953n.append(C0416R.styleable.Transform_android_scaleX, 4);
            f3953n.append(C0416R.styleable.Transform_android_scaleY, 5);
            f3953n.append(C0416R.styleable.Transform_android_transformPivotX, 6);
            f3953n.append(C0416R.styleable.Transform_android_transformPivotY, 7);
            f3953n.append(C0416R.styleable.Transform_android_translationX, 8);
            f3953n.append(C0416R.styleable.Transform_android_translationY, 9);
            f3953n.append(C0416R.styleable.Transform_android_translationZ, 10);
            f3953n.append(C0416R.styleable.Transform_android_elevation, 11);
        }

        /* renamed from: a */
        void m40454a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416R.styleable.Transform);
            this.f3965a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                switch (f3953n.get(index)) {
                    case 1:
                        this.f3966b = obtainStyledAttributes.getFloat(index, this.f3966b);
                        break;
                    case 2:
                        this.f3967c = obtainStyledAttributes.getFloat(index, this.f3967c);
                        break;
                    case 3:
                        this.f3968d = obtainStyledAttributes.getFloat(index, this.f3968d);
                        break;
                    case 4:
                        this.f3969e = obtainStyledAttributes.getFloat(index, this.f3969e);
                        break;
                    case 5:
                        this.f3970f = obtainStyledAttributes.getFloat(index, this.f3970f);
                        break;
                    case 6:
                        this.f3971g = obtainStyledAttributes.getDimension(index, this.f3971g);
                        break;
                    case 7:
                        this.f3972h = obtainStyledAttributes.getDimension(index, this.f3972h);
                        break;
                    case 8:
                        this.f3973i = obtainStyledAttributes.getDimension(index, this.f3973i);
                        break;
                    case 9:
                        this.f3974j = obtainStyledAttributes.getDimension(index, this.f3974j);
                        break;
                    case 10:
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.f3975k = obtainStyledAttributes.getDimension(index, this.f3975k);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.f3976l = true;
                            this.f3977m = obtainStyledAttributes.getDimension(index, this.f3977m);
                            break;
                        } else {
                            break;
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: ConstraintSet.java */
    /* renamed from: androidx.constraintlayout.widget.c$d */
    /* loaded from: classes.dex */
    public static class C0425d {

        /* renamed from: a */
        public boolean f3948a = false;

        /* renamed from: b */
        public int f3949b = 0;

        /* renamed from: c */
        public int f3950c = 0;

        /* renamed from: d */
        public float f3951d = 1.0f;

        /* renamed from: e */
        public float f3952e = Float.NaN;

        /* renamed from: a */
        public void m40455a(C0425d dVar) {
            this.f3948a = dVar.f3948a;
            this.f3949b = dVar.f3949b;
            this.f3951d = dVar.f3951d;
            this.f3952e = dVar.f3952e;
            this.f3950c = dVar.f3950c;
        }

        /* renamed from: a */
        void m40456a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416R.styleable.PropertySet);
            this.f3948a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.PropertySet_android_alpha) {
                    this.f3951d = obtainStyledAttributes.getFloat(index, this.f3951d);
                } else if (index == C0416R.styleable.PropertySet_android_visibility) {
                    this.f3949b = obtainStyledAttributes.getInt(index, this.f3949b);
                    this.f3949b = ConstraintSet.f3698F[this.f3949b];
                } else if (index == C0416R.styleable.PropertySet_visibilityMode) {
                    this.f3950c = obtainStyledAttributes.getInt(index, this.f3950c);
                } else if (index == C0416R.styleable.PropertySet_motionProgress) {
                    this.f3952e = obtainStyledAttributes.getFloat(index, this.f3952e);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: ConstraintSet.java */
    /* renamed from: androidx.constraintlayout.widget.c$c */
    /* loaded from: classes.dex */
    public static class C0424c {

        /* renamed from: h */
        private static SparseIntArray f3934h = new SparseIntArray();

        /* renamed from: i */
        private static final int f3935i = 1;

        /* renamed from: j */
        private static final int f3936j = 2;

        /* renamed from: k */
        private static final int f3937k = 3;

        /* renamed from: l */
        private static final int f3938l = 4;

        /* renamed from: m */
        private static final int f3939m = 5;

        /* renamed from: n */
        private static final int f3940n = 6;

        /* renamed from: a */
        public boolean f3941a = false;

        /* renamed from: b */
        public int f3942b = -1;

        /* renamed from: c */
        public String f3943c = null;

        /* renamed from: d */
        public int f3944d = -1;

        /* renamed from: e */
        public int f3945e = 0;

        /* renamed from: f */
        public float f3946f = Float.NaN;

        /* renamed from: g */
        public float f3947g = Float.NaN;

        /* renamed from: a */
        public void m40457a(C0424c cVar) {
            this.f3941a = cVar.f3941a;
            this.f3942b = cVar.f3942b;
            this.f3943c = cVar.f3943c;
            this.f3944d = cVar.f3944d;
            this.f3945e = cVar.f3945e;
            this.f3947g = cVar.f3947g;
            this.f3946f = cVar.f3946f;
        }

        static {
            f3934h.append(C0416R.styleable.Motion_motionPathRotate, 1);
            f3934h.append(C0416R.styleable.Motion_pathMotionArc, 2);
            f3934h.append(C0416R.styleable.Motion_transitionEasing, 3);
            f3934h.append(C0416R.styleable.Motion_drawPath, 4);
            f3934h.append(C0416R.styleable.Motion_animate_relativeTo, 5);
            f3934h.append(C0416R.styleable.Motion_motionStagger, 6);
        }

        /* renamed from: a */
        void m40458a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416R.styleable.Motion);
            this.f3941a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                switch (f3934h.get(index)) {
                    case 1:
                        this.f3947g = obtainStyledAttributes.getFloat(index, this.f3947g);
                        break;
                    case 2:
                        this.f3944d = obtainStyledAttributes.getInt(index, this.f3944d);
                        break;
                    case 3:
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            this.f3943c = obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            this.f3943c = Easing.f1975c[obtainStyledAttributes.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        this.f3945e = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f3942b = ConstraintSet.m40549b(obtainStyledAttributes, index, this.f3942b);
                        break;
                    case 6:
                        this.f3946f = obtainStyledAttributes.getFloat(index, this.f3946f);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: ConstraintSet.java */
    /* renamed from: androidx.constraintlayout.widget.c$a */
    /* loaded from: classes.dex */
    public static class C0422a {

        /* renamed from: a */
        int f3813a;

        /* renamed from: b */
        public final C0425d f3814b = new C0425d();

        /* renamed from: c */
        public final C0424c f3815c = new C0424c();

        /* renamed from: d */
        public final C0423b f3816d = new C0423b();

        /* renamed from: e */
        public final C0426e f3817e = new C0426e();

        /* renamed from: f */
        public HashMap<String, ConstraintAttribute> f3818f = new HashMap<>();

        /* renamed from: a */
        private ConstraintAttribute m40465a(String str, ConstraintAttribute.AttributeType attributeType) {
            if (this.f3818f.containsKey(str)) {
                ConstraintAttribute constraintAttribute = this.f3818f.get(str);
                if (constraintAttribute.m40728a() == attributeType) {
                    return constraintAttribute;
                }
                throw new IllegalArgumentException("ConstraintAttribute is already a " + constraintAttribute.m40728a().name());
            }
            ConstraintAttribute constraintAttribute2 = new ConstraintAttribute(str, attributeType);
            this.f3818f.put(str, constraintAttribute2);
            return constraintAttribute2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m40464a(String str, String str2) {
            m40465a(str, ConstraintAttribute.AttributeType.STRING_TYPE).m40720a(str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m40467a(String str, float f) {
            m40465a(str, ConstraintAttribute.AttributeType.FLOAT_TYPE).m40727a(f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m40466a(String str, int i) {
            m40465a(str, ConstraintAttribute.AttributeType.INT_TYPE).m40716b(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m40462b(String str, int i) {
            m40465a(str, ConstraintAttribute.AttributeType.COLOR_TYPE).m40726a(i);
        }

        /* renamed from: a */
        public C0422a clone() {
            C0422a aVar = new C0422a();
            aVar.f3816d.m40459a(this.f3816d);
            aVar.f3815c.m40457a(this.f3815c);
            aVar.f3814b.m40455a(this.f3814b);
            aVar.f3817e.m40453a(this.f3817e);
            aVar.f3813a = this.f3813a;
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m40475a(ConstraintHelper constraintHelper, int i, Constraints.LayoutParams layoutParams) {
            m40476a(i, layoutParams);
            if (constraintHelper instanceof Barrier) {
                C0423b bVar = this.f3816d;
                bVar.f3903ae = 1;
                Barrier barrier = (Barrier) constraintHelper;
                bVar.f3901ac = barrier.getType();
                this.f3816d.f3904af = barrier.getReferencedIds();
                this.f3816d.f3902ad = barrier.getMargin();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m40476a(int i, Constraints.LayoutParams layoutParams) {
            m40477a(i, (ConstraintLayout.LayoutParams) layoutParams);
            this.f3814b.f3951d = layoutParams.f3641aH;
            this.f3817e.f3966b = layoutParams.f3644aK;
            this.f3817e.f3967c = layoutParams.f3645aL;
            this.f3817e.f3968d = layoutParams.f3646aM;
            this.f3817e.f3969e = layoutParams.f3647aN;
            this.f3817e.f3970f = layoutParams.f3648aO;
            this.f3817e.f3971g = layoutParams.f3649aP;
            this.f3817e.f3972h = layoutParams.f3650aQ;
            this.f3817e.f3973i = layoutParams.f3651aR;
            this.f3817e.f3974j = layoutParams.f3652aS;
            this.f3817e.f3975k = layoutParams.f3653aT;
            this.f3817e.f3977m = layoutParams.f3643aJ;
            this.f3817e.f3976l = layoutParams.f3642aI;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m40477a(int i, ConstraintLayout.LayoutParams layoutParams) {
            this.f3813a = i;
            this.f3816d.f3916i = layoutParams.f3573v;
            this.f3816d.f3917j = layoutParams.f3574w;
            this.f3816d.f3918k = layoutParams.f3575x;
            this.f3816d.f3919l = layoutParams.f3576y;
            this.f3816d.f3920m = layoutParams.f3577z;
            this.f3816d.f3921n = layoutParams.f3511A;
            this.f3816d.f3922o = layoutParams.f3512B;
            this.f3816d.f3923p = layoutParams.f3513C;
            this.f3816d.f3924q = layoutParams.f3514D;
            this.f3816d.f3925r = layoutParams.f3518H;
            this.f3816d.f3926s = layoutParams.f3519I;
            this.f3816d.f3927t = layoutParams.f3520J;
            this.f3816d.f3928u = layoutParams.f3521K;
            this.f3816d.f3929v = layoutParams.f3528R;
            this.f3816d.f3930w = layoutParams.f3529S;
            this.f3816d.f3931x = layoutParams.f3530T;
            this.f3816d.f3932y = layoutParams.f3515E;
            this.f3816d.f3933z = layoutParams.f3516F;
            this.f3816d.f3872A = layoutParams.f3517G;
            this.f3816d.f3873B = layoutParams.f3552ai;
            this.f3816d.f3874C = layoutParams.f3553aj;
            this.f3816d.f3875D = layoutParams.f3554ak;
            this.f3816d.f3915h = layoutParams.f3572u;
            this.f3816d.f3913f = layoutParams.f3570s;
            this.f3816d.f3914g = layoutParams.f3571t;
            this.f3816d.f3911c = layoutParams.width;
            this.f3816d.f3912d = layoutParams.height;
            this.f3816d.f3876E = layoutParams.leftMargin;
            this.f3816d.f3877F = layoutParams.rightMargin;
            this.f3816d.f3878G = layoutParams.topMargin;
            this.f3816d.f3879H = layoutParams.bottomMargin;
            this.f3816d.f3888Q = layoutParams.f3534X;
            this.f3816d.f3889R = layoutParams.f3533W;
            this.f3816d.f3891T = layoutParams.f3536Z;
            this.f3816d.f3890S = layoutParams.f3535Y;
            this.f3816d.f3907ai = layoutParams.f3555al;
            this.f3816d.f3908aj = layoutParams.f3556am;
            this.f3816d.f3892U = layoutParams.f3544aa;
            this.f3816d.f3893V = layoutParams.f3545ab;
            this.f3816d.f3894W = layoutParams.f3548ae;
            this.f3816d.f3895X = layoutParams.f3549af;
            this.f3816d.f3896Y = layoutParams.f3546ac;
            this.f3816d.f3897Z = layoutParams.f3547ad;
            this.f3816d.f3899aa = layoutParams.f3550ag;
            this.f3816d.f3900ab = layoutParams.f3551ah;
            this.f3816d.f3906ah = layoutParams.f3557an;
            this.f3816d.f3883L = layoutParams.f3523M;
            this.f3816d.f3885N = layoutParams.f3525O;
            this.f3816d.f3882K = layoutParams.f3522L;
            this.f3816d.f3884M = layoutParams.f3524N;
            this.f3816d.f3887P = layoutParams.f3526P;
            this.f3816d.f3886O = layoutParams.f3527Q;
            if (Build.VERSION.SDK_INT >= 17) {
                this.f3816d.f3880I = layoutParams.getMarginEnd();
                this.f3816d.f3881J = layoutParams.getMarginStart();
            }
        }

        /* renamed from: a */
        public void m40474a(ConstraintLayout.LayoutParams layoutParams) {
            layoutParams.f3573v = this.f3816d.f3916i;
            layoutParams.f3574w = this.f3816d.f3917j;
            layoutParams.f3575x = this.f3816d.f3918k;
            layoutParams.f3576y = this.f3816d.f3919l;
            layoutParams.f3577z = this.f3816d.f3920m;
            layoutParams.f3511A = this.f3816d.f3921n;
            layoutParams.f3512B = this.f3816d.f3922o;
            layoutParams.f3513C = this.f3816d.f3923p;
            layoutParams.f3514D = this.f3816d.f3924q;
            layoutParams.f3518H = this.f3816d.f3925r;
            layoutParams.f3519I = this.f3816d.f3926s;
            layoutParams.f3520J = this.f3816d.f3927t;
            layoutParams.f3521K = this.f3816d.f3928u;
            layoutParams.leftMargin = this.f3816d.f3876E;
            layoutParams.rightMargin = this.f3816d.f3877F;
            layoutParams.topMargin = this.f3816d.f3878G;
            layoutParams.bottomMargin = this.f3816d.f3879H;
            layoutParams.f3526P = this.f3816d.f3887P;
            layoutParams.f3527Q = this.f3816d.f3886O;
            layoutParams.f3523M = this.f3816d.f3883L;
            layoutParams.f3525O = this.f3816d.f3885N;
            layoutParams.f3528R = this.f3816d.f3929v;
            layoutParams.f3529S = this.f3816d.f3930w;
            layoutParams.f3515E = this.f3816d.f3932y;
            layoutParams.f3516F = this.f3816d.f3933z;
            layoutParams.f3517G = this.f3816d.f3872A;
            layoutParams.f3530T = this.f3816d.f3931x;
            layoutParams.f3552ai = this.f3816d.f3873B;
            layoutParams.f3553aj = this.f3816d.f3874C;
            layoutParams.f3534X = this.f3816d.f3888Q;
            layoutParams.f3533W = this.f3816d.f3889R;
            layoutParams.f3536Z = this.f3816d.f3891T;
            layoutParams.f3535Y = this.f3816d.f3890S;
            layoutParams.f3555al = this.f3816d.f3907ai;
            layoutParams.f3556am = this.f3816d.f3908aj;
            layoutParams.f3544aa = this.f3816d.f3892U;
            layoutParams.f3545ab = this.f3816d.f3893V;
            layoutParams.f3548ae = this.f3816d.f3894W;
            layoutParams.f3549af = this.f3816d.f3895X;
            layoutParams.f3546ac = this.f3816d.f3896Y;
            layoutParams.f3547ad = this.f3816d.f3897Z;
            layoutParams.f3550ag = this.f3816d.f3899aa;
            layoutParams.f3551ah = this.f3816d.f3900ab;
            layoutParams.f3554ak = this.f3816d.f3875D;
            layoutParams.f3572u = this.f3816d.f3915h;
            layoutParams.f3570s = this.f3816d.f3913f;
            layoutParams.f3571t = this.f3816d.f3914g;
            layoutParams.width = this.f3816d.f3911c;
            layoutParams.height = this.f3816d.f3912d;
            if (this.f3816d.f3906ah != null) {
                layoutParams.f3557an = this.f3816d.f3906ah;
            }
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams.setMarginStart(this.f3816d.f3881J);
                layoutParams.setMarginEnd(this.f3816d.f3880I);
            }
            layoutParams.m40668c();
        }
    }

    /* renamed from: a */
    public void m40577a(Context context, int i) {
        m40548b((ConstraintLayout) LayoutInflater.from(context).inflate(i, (ViewGroup) null));
    }

    /* renamed from: b */
    public void m40546b(ConstraintSet cVar) {
        this.f3812H.clear();
        for (Integer num : cVar.f3812H.keySet()) {
            this.f3812H.put(num, cVar.f3812H.get(num).clone());
        }
    }

    /* renamed from: b */
    public void m40548b(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f3812H.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (!this.f3811D || id != -1) {
                if (!this.f3812H.containsKey(Integer.valueOf(id))) {
                    this.f3812H.put(Integer.valueOf(id), new C0422a());
                }
                C0422a aVar = this.f3812H.get(Integer.valueOf(id));
                aVar.f3818f = ConstraintAttribute.m40719a(this.f3810C, childAt);
                aVar.m40477a(id, layoutParams);
                aVar.f3814b.f3949b = childAt.getVisibility();
                if (Build.VERSION.SDK_INT >= 17) {
                    aVar.f3814b.f3951d = childAt.getAlpha();
                    aVar.f3817e.f3966b = childAt.getRotation();
                    aVar.f3817e.f3967c = childAt.getRotationX();
                    aVar.f3817e.f3968d = childAt.getRotationY();
                    aVar.f3817e.f3969e = childAt.getScaleX();
                    aVar.f3817e.f3970f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (!(pivotX == 0.0d && pivotY == 0.0d)) {
                        aVar.f3817e.f3971g = pivotX;
                        aVar.f3817e.f3972h = pivotY;
                    }
                    aVar.f3817e.f3973i = childAt.getTranslationX();
                    aVar.f3817e.f3974j = childAt.getTranslationY();
                    if (Build.VERSION.SDK_INT >= 21) {
                        aVar.f3817e.f3975k = childAt.getTranslationZ();
                        if (aVar.f3817e.f3976l) {
                            aVar.f3817e.f3977m = childAt.getElevation();
                        }
                    }
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f3816d.f3909ak = barrier.m40730a();
                    aVar.f3816d.f3904af = barrier.getReferencedIds();
                    aVar.f3816d.f3901ac = barrier.getType();
                    aVar.f3816d.f3902ad = barrier.getMargin();
                }
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    /* renamed from: a */
    public void m40566a(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f3812H.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraints.getChildAt(i);
            Constraints.LayoutParams layoutParams = (Constraints.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (!this.f3811D || id != -1) {
                if (!this.f3812H.containsKey(Integer.valueOf(id))) {
                    this.f3812H.put(Integer.valueOf(id), new C0422a());
                }
                C0422a aVar = this.f3812H.get(Integer.valueOf(id));
                if (childAt instanceof ConstraintHelper) {
                    aVar.m40475a((ConstraintHelper) childAt, id, layoutParams);
                }
                aVar.m40476a(id, layoutParams);
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    /* renamed from: c */
    public void m40534c(ConstraintLayout constraintLayout) {
        m40567a(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* renamed from: d */
    public void m40525d(ConstraintLayout constraintLayout) {
        m40567a(constraintLayout, false);
        constraintLayout.setConstraintSet(null);
    }

    /* renamed from: e */
    public void m40518e(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.f3812H.containsKey(Integer.valueOf(id))) {
                Log.v(f3808z, "id unknown " + Debug.m41906a(childAt));
            } else if (this.f3811D && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else if (this.f3812H.containsKey(Integer.valueOf(id))) {
                ConstraintAttribute.m40724a(childAt, this.f3812H.get(Integer.valueOf(id)).f3818f);
            }
        }
    }

    /* renamed from: a */
    public void m40569a(ConstraintHelper constraintHelper, ConstraintWidget constraintWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        int id = constraintHelper.getId();
        if (this.f3812H.containsKey(Integer.valueOf(id))) {
            C0422a aVar = this.f3812H.get(Integer.valueOf(id));
            if (constraintWidget instanceof HelperWidget) {
                constraintHelper.mo40705a(aVar, (HelperWidget) constraintWidget, layoutParams, sparseArray);
            }
        }
    }

    /* renamed from: a */
    public void m40584a(int i, ConstraintLayout.LayoutParams layoutParams) {
        if (this.f3812H.containsKey(Integer.valueOf(i))) {
            this.f3812H.get(Integer.valueOf(i)).m40474a(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m40567a(ConstraintLayout constraintLayout, boolean z) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f3812H.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.f3812H.containsKey(Integer.valueOf(id))) {
                Log.w(f3808z, "id unknown " + Debug.m41906a(childAt));
            } else if (this.f3811D && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else if (id != -1) {
                if (this.f3812H.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    C0422a aVar = this.f3812H.get(Integer.valueOf(id));
                    if (childAt instanceof Barrier) {
                        aVar.f3816d.f3903ae = 1;
                    }
                    if (aVar.f3816d.f3903ae != -1 && aVar.f3816d.f3903ae == 1) {
                        Barrier barrier = (Barrier) childAt;
                        barrier.setId(id);
                        barrier.setType(aVar.f3816d.f3901ac);
                        barrier.setMargin(aVar.f3816d.f3902ad);
                        barrier.setAllowsGoneWidget(aVar.f3816d.f3909ak);
                        if (aVar.f3816d.f3904af != null) {
                            barrier.setReferencedIds(aVar.f3816d.f3904af);
                        } else if (aVar.f3816d.f3905ag != null) {
                            aVar.f3816d.f3904af = m40572a(barrier, aVar.f3816d.f3905ag);
                            barrier.setReferencedIds(aVar.f3816d.f3904af);
                        }
                    }
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                    layoutParams.m40668c();
                    aVar.m40474a(layoutParams);
                    if (z) {
                        ConstraintAttribute.m40724a(childAt, aVar.f3818f);
                    }
                    childAt.setLayoutParams(layoutParams);
                    if (aVar.f3814b.f3950c == 0) {
                        childAt.setVisibility(aVar.f3814b.f3949b);
                    }
                    if (Build.VERSION.SDK_INT >= 17) {
                        childAt.setAlpha(aVar.f3814b.f3951d);
                        childAt.setRotation(aVar.f3817e.f3966b);
                        childAt.setRotationX(aVar.f3817e.f3967c);
                        childAt.setRotationY(aVar.f3817e.f3968d);
                        childAt.setScaleX(aVar.f3817e.f3969e);
                        childAt.setScaleY(aVar.f3817e.f3970f);
                        if (!Float.isNaN(aVar.f3817e.f3971g)) {
                            childAt.setPivotX(aVar.f3817e.f3971g);
                        }
                        if (!Float.isNaN(aVar.f3817e.f3972h)) {
                            childAt.setPivotY(aVar.f3817e.f3972h);
                        }
                        childAt.setTranslationX(aVar.f3817e.f3973i);
                        childAt.setTranslationY(aVar.f3817e.f3974j);
                        if (Build.VERSION.SDK_INT >= 21) {
                            childAt.setTranslationZ(aVar.f3817e.f3975k);
                            if (aVar.f3817e.f3976l) {
                                childAt.setElevation(aVar.f3817e.f3977m);
                            }
                        }
                    }
                } else {
                    Log.v(f3808z, "WARNING NO CONSTRAINTS for view " + id);
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            C0422a aVar2 = this.f3812H.get(num);
            if (aVar2.f3816d.f3903ae != -1 && aVar2.f3816d.f3903ae == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                if (aVar2.f3816d.f3904af != null) {
                    barrier2.setReferencedIds(aVar2.f3816d.f3904af);
                } else if (aVar2.f3816d.f3905ag != null) {
                    aVar2.f3816d.f3904af = m40572a(barrier2, aVar2.f3816d.f3905ag);
                    barrier2.setReferencedIds(aVar2.f3816d.f3904af);
                }
                barrier2.setType(aVar2.f3816d.f3901ac);
                barrier2.setMargin(aVar2.f3816d.f3902ad);
                ConstraintLayout.LayoutParams k = constraintLayout.generateDefaultLayoutParams();
                barrier2.m40701c();
                aVar2.m40474a(k);
                constraintLayout.addView(barrier2, k);
            }
            if (aVar2.f3816d.f3898a) {
                Guideline guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.LayoutParams k2 = constraintLayout.generateDefaultLayoutParams();
                aVar2.m40474a(k2);
                constraintLayout.addView(guideline, k2);
            }
        }
    }

    /* renamed from: a */
    public void m40588a(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        if (i4 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        } else if (i7 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        } else if (f <= 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        } else if (i3 == 1 || i3 == 2) {
            m40589a(i, 1, i2, i3, i4);
            m40589a(i, 2, i5, i6, i7);
            this.f3812H.get(Integer.valueOf(i)).f3816d.f3929v = f;
        } else if (i3 == 6 || i3 == 7) {
            m40589a(i, 6, i2, i3, i4);
            m40589a(i, 7, i5, i6, i7);
            this.f3812H.get(Integer.valueOf(i)).f3816d.f3929v = f;
        } else {
            m40589a(i, 3, i2, i3, i4);
            m40589a(i, 4, i5, i6, i7);
            this.f3812H.get(Integer.valueOf(i)).f3816d.f3930w = f;
        }
    }

    /* renamed from: b */
    public void m40554b(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        m40589a(i, 1, i2, i3, i4);
        m40589a(i, 2, i5, i6, i7);
        this.f3812H.get(Integer.valueOf(i)).f3816d.f3929v = f;
    }

    /* renamed from: c */
    public void m40537c(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        m40589a(i, 6, i2, i3, i4);
        m40589a(i, 7, i5, i6, i7);
        this.f3812H.get(Integer.valueOf(i)).f3816d.f3929v = f;
    }

    /* renamed from: d */
    public void m40526d(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        m40589a(i, 3, i2, i3, i4);
        m40589a(i, 4, i5, i6, i7);
        this.f3812H.get(Integer.valueOf(i)).f3816d.f3930w = f;
    }

    /* renamed from: a */
    public void m40587a(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        } else if (fArr == null || fArr.length == iArr.length) {
            if (fArr != null) {
                m40499l(iArr[0]).f3816d.f3888Q = fArr[0];
            }
            m40499l(iArr[0]).f3816d.f3891T = i5;
            m40589a(iArr[0], 3, i, i2, 0);
            for (int i6 = 1; i6 < iArr.length; i6++) {
                int i7 = iArr[i6];
                int i8 = i6 - 1;
                m40589a(iArr[i6], 3, iArr[i8], 4, 0);
                m40589a(iArr[i8], 4, iArr[i6], 3, 0);
                if (fArr != null) {
                    m40499l(iArr[i6]).f3816d.f3888Q = fArr[i6];
                }
            }
            m40589a(iArr[iArr.length - 1], 4, i3, i4, 0);
        } else {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
    }

    /* renamed from: b */
    public void m40553b(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        m40586a(i, i2, i3, i4, iArr, fArr, i5, 1, 2);
    }

    /* renamed from: c */
    public void m40536c(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        m40586a(i, i2, i3, i4, iArr, fArr, i5, 6, 7);
    }

    /* renamed from: a */
    private void m40586a(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5, int i6, int i7) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        } else if (fArr == null || fArr.length == iArr.length) {
            if (fArr != null) {
                m40499l(iArr[0]).f3816d.f3889R = fArr[0];
            }
            m40499l(iArr[0]).f3816d.f3890S = i5;
            m40589a(iArr[0], i6, i, i2, -1);
            for (int i8 = 1; i8 < iArr.length; i8++) {
                int i9 = iArr[i8];
                int i10 = i8 - 1;
                m40589a(iArr[i8], i6, iArr[i10], i7, -1);
                m40589a(iArr[i10], i7, iArr[i8], i6, -1);
                if (fArr != null) {
                    m40499l(iArr[i8]).f3816d.f3889R = fArr[i8];
                }
            }
            m40589a(iArr[iArr.length - 1], i7, i3, i4, -1);
        } else {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
    }

    /* renamed from: a */
    public void m40589a(int i, int i2, int i3, int i4, int i5) {
        if (!this.f3812H.containsKey(Integer.valueOf(i))) {
            this.f3812H.put(Integer.valueOf(i), new C0422a());
        }
        C0422a aVar = this.f3812H.get(Integer.valueOf(i));
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    aVar.f3816d.f3916i = i3;
                    aVar.f3816d.f3917j = -1;
                } else if (i4 == 2) {
                    aVar.f3816d.f3917j = i3;
                    aVar.f3816d.f3916i = -1;
                } else {
                    throw new IllegalArgumentException("Left to " + m40496m(i4) + " undefined");
                }
                aVar.f3816d.f3876E = i5;
                return;
            case 2:
                if (i4 == 1) {
                    aVar.f3816d.f3918k = i3;
                    aVar.f3816d.f3919l = -1;
                } else if (i4 == 2) {
                    aVar.f3816d.f3919l = i3;
                    aVar.f3816d.f3918k = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m40496m(i4) + " undefined");
                }
                aVar.f3816d.f3877F = i5;
                return;
            case 3:
                if (i4 == 3) {
                    aVar.f3816d.f3920m = i3;
                    aVar.f3816d.f3921n = -1;
                    aVar.f3816d.f3924q = -1;
                } else if (i4 == 4) {
                    aVar.f3816d.f3921n = i3;
                    aVar.f3816d.f3920m = -1;
                    aVar.f3816d.f3924q = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m40496m(i4) + " undefined");
                }
                aVar.f3816d.f3878G = i5;
                return;
            case 4:
                if (i4 == 4) {
                    aVar.f3816d.f3923p = i3;
                    aVar.f3816d.f3922o = -1;
                    aVar.f3816d.f3924q = -1;
                } else if (i4 == 3) {
                    aVar.f3816d.f3922o = i3;
                    aVar.f3816d.f3923p = -1;
                    aVar.f3816d.f3924q = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m40496m(i4) + " undefined");
                }
                aVar.f3816d.f3879H = i5;
                return;
            case 5:
                if (i4 == 5) {
                    aVar.f3816d.f3924q = i3;
                    aVar.f3816d.f3923p = -1;
                    aVar.f3816d.f3922o = -1;
                    aVar.f3816d.f3920m = -1;
                    aVar.f3816d.f3921n = -1;
                    return;
                }
                throw new IllegalArgumentException("right to " + m40496m(i4) + " undefined");
            case 6:
                if (i4 == 6) {
                    aVar.f3816d.f3926s = i3;
                    aVar.f3816d.f3925r = -1;
                } else if (i4 == 7) {
                    aVar.f3816d.f3925r = i3;
                    aVar.f3816d.f3926s = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m40496m(i4) + " undefined");
                }
                aVar.f3816d.f3881J = i5;
                return;
            case 7:
                if (i4 == 7) {
                    aVar.f3816d.f3928u = i3;
                    aVar.f3816d.f3927t = -1;
                } else if (i4 == 6) {
                    aVar.f3816d.f3927t = i3;
                    aVar.f3816d.f3928u = -1;
                } else {
                    throw new IllegalArgumentException("right to " + m40496m(i4) + " undefined");
                }
                aVar.f3816d.f3880I = i5;
                return;
            default:
                throw new IllegalArgumentException(m40496m(i2) + " to " + m40496m(i4) + " unknown");
        }
    }

    /* renamed from: a */
    public void m40590a(int i, int i2, int i3, int i4) {
        if (!this.f3812H.containsKey(Integer.valueOf(i))) {
            this.f3812H.put(Integer.valueOf(i), new C0422a());
        }
        C0422a aVar = this.f3812H.get(Integer.valueOf(i));
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    aVar.f3816d.f3916i = i3;
                    aVar.f3816d.f3917j = -1;
                    return;
                } else if (i4 == 2) {
                    aVar.f3816d.f3917j = i3;
                    aVar.f3816d.f3916i = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + m40496m(i4) + " undefined");
                }
            case 2:
                if (i4 == 1) {
                    aVar.f3816d.f3918k = i3;
                    aVar.f3816d.f3919l = -1;
                    return;
                } else if (i4 == 2) {
                    aVar.f3816d.f3919l = i3;
                    aVar.f3816d.f3918k = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m40496m(i4) + " undefined");
                }
            case 3:
                if (i4 == 3) {
                    aVar.f3816d.f3920m = i3;
                    aVar.f3816d.f3921n = -1;
                    aVar.f3816d.f3924q = -1;
                    return;
                } else if (i4 == 4) {
                    aVar.f3816d.f3921n = i3;
                    aVar.f3816d.f3920m = -1;
                    aVar.f3816d.f3924q = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m40496m(i4) + " undefined");
                }
            case 4:
                if (i4 == 4) {
                    aVar.f3816d.f3923p = i3;
                    aVar.f3816d.f3922o = -1;
                    aVar.f3816d.f3924q = -1;
                    return;
                } else if (i4 == 3) {
                    aVar.f3816d.f3922o = i3;
                    aVar.f3816d.f3923p = -1;
                    aVar.f3816d.f3924q = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m40496m(i4) + " undefined");
                }
            case 5:
                if (i4 == 5) {
                    aVar.f3816d.f3924q = i3;
                    aVar.f3816d.f3923p = -1;
                    aVar.f3816d.f3922o = -1;
                    aVar.f3816d.f3920m = -1;
                    aVar.f3816d.f3921n = -1;
                    return;
                }
                throw new IllegalArgumentException("right to " + m40496m(i4) + " undefined");
            case 6:
                if (i4 == 6) {
                    aVar.f3816d.f3926s = i3;
                    aVar.f3816d.f3925r = -1;
                    return;
                } else if (i4 == 7) {
                    aVar.f3816d.f3925r = i3;
                    aVar.f3816d.f3926s = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m40496m(i4) + " undefined");
                }
            case 7:
                if (i4 == 7) {
                    aVar.f3816d.f3928u = i3;
                    aVar.f3816d.f3927t = -1;
                    return;
                } else if (i4 == 6) {
                    aVar.f3816d.f3927t = i3;
                    aVar.f3816d.f3928u = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m40496m(i4) + " undefined");
                }
            default:
                throw new IllegalArgumentException(m40496m(i2) + " to " + m40496m(i4) + " unknown");
        }
    }

    /* renamed from: a */
    public void m40593a(int i, int i2) {
        if (i2 == 0) {
            m40588a(i, 0, 1, 0, 0, 2, 0, 0.5f);
        } else {
            m40588a(i, i2, 2, 0, i2, 1, 0, 0.5f);
        }
    }

    /* renamed from: b */
    public void m40556b(int i, int i2) {
        if (i2 == 0) {
            m40588a(i, 0, 6, 0, 0, 7, 0, 0.5f);
        } else {
            m40588a(i, i2, 7, 0, i2, 6, 0, 0.5f);
        }
    }

    /* renamed from: c */
    public void m40539c(int i, int i2) {
        if (i2 == 0) {
            m40588a(i, 0, 3, 0, 0, 4, 0, 0.5f);
        } else {
            m40588a(i, i2, 4, 0, i2, 3, 0, 0.5f);
        }
    }

    /* renamed from: b */
    public void m40559b(int i) {
        this.f3812H.remove(Integer.valueOf(i));
    }

    /* renamed from: d */
    public void m40528d(int i, int i2) {
        if (this.f3812H.containsKey(Integer.valueOf(i))) {
            C0422a aVar = this.f3812H.get(Integer.valueOf(i));
            switch (i2) {
                case 1:
                    aVar.f3816d.f3917j = -1;
                    aVar.f3816d.f3916i = -1;
                    aVar.f3816d.f3876E = -1;
                    aVar.f3816d.f3882K = -1;
                    return;
                case 2:
                    aVar.f3816d.f3919l = -1;
                    aVar.f3816d.f3918k = -1;
                    aVar.f3816d.f3877F = -1;
                    aVar.f3816d.f3884M = -1;
                    return;
                case 3:
                    aVar.f3816d.f3921n = -1;
                    aVar.f3816d.f3920m = -1;
                    aVar.f3816d.f3878G = -1;
                    aVar.f3816d.f3883L = -1;
                    return;
                case 4:
                    aVar.f3816d.f3922o = -1;
                    aVar.f3816d.f3923p = -1;
                    aVar.f3816d.f3879H = -1;
                    aVar.f3816d.f3885N = -1;
                    return;
                case 5:
                    aVar.f3816d.f3924q = -1;
                    return;
                case 6:
                    aVar.f3816d.f3925r = -1;
                    aVar.f3816d.f3926s = -1;
                    aVar.f3816d.f3881J = -1;
                    aVar.f3816d.f3887P = -1;
                    return;
                case 7:
                    aVar.f3816d.f3927t = -1;
                    aVar.f3816d.f3928u = -1;
                    aVar.f3816d.f3880I = -1;
                    aVar.f3816d.f3886O = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    /* renamed from: a */
    public void m40592a(int i, int i2, int i3) {
        C0422a l = m40499l(i);
        switch (i2) {
            case 1:
                l.f3816d.f3876E = i3;
                return;
            case 2:
                l.f3816d.f3877F = i3;
                return;
            case 3:
                l.f3816d.f3878G = i3;
                return;
            case 4:
                l.f3816d.f3879H = i3;
                return;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                l.f3816d.f3881J = i3;
                return;
            case 7:
                l.f3816d.f3880I = i3;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    /* renamed from: b */
    public void m40555b(int i, int i2, int i3) {
        C0422a l = m40499l(i);
        switch (i2) {
            case 1:
                l.f3816d.f3882K = i3;
                return;
            case 2:
                l.f3816d.f3884M = i3;
                return;
            case 3:
                l.f3816d.f3883L = i3;
                return;
            case 4:
                l.f3816d.f3885N = i3;
                return;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                l.f3816d.f3887P = i3;
                return;
            case 7:
                l.f3816d.f3886O = i3;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    /* renamed from: a */
    public void m40595a(int i, float f) {
        m40499l(i).f3816d.f3929v = f;
    }

    /* renamed from: b */
    public void m40558b(int i, float f) {
        m40499l(i).f3816d.f3930w = f;
    }

    /* renamed from: a */
    public void m40583a(int i, String str) {
        m40499l(i).f3816d.f3931x = str;
    }

    /* renamed from: e */
    public void m40520e(int i, int i2) {
        m40499l(i).f3814b.f3949b = i2;
    }

    /* renamed from: f */
    public void m40515f(int i, int i2) {
        m40499l(i).f3814b.f3950c = i2;
    }

    /* renamed from: c */
    public int m40541c(int i) {
        return m40499l(i).f3814b.f3950c;
    }

    /* renamed from: d */
    public int m40530d(int i) {
        return m40499l(i).f3814b.f3949b;
    }

    /* renamed from: e */
    public int m40522e(int i) {
        return m40499l(i).f3816d.f3912d;
    }

    /* renamed from: f */
    public int m40517f(int i) {
        return m40499l(i).f3816d.f3911c;
    }

    /* renamed from: c */
    public void m40540c(int i, float f) {
        m40499l(i).f3814b.f3951d = f;
    }

    /* renamed from: g */
    public boolean m40514g(int i) {
        return m40499l(i).f3817e.f3976l;
    }

    /* renamed from: a */
    public void m40579a(int i, boolean z) {
        if (Build.VERSION.SDK_INT >= 21) {
            m40499l(i).f3817e.f3976l = z;
        }
    }

    /* renamed from: d */
    public void m40529d(int i, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            m40499l(i).f3817e.f3977m = f;
            m40499l(i).f3817e.f3976l = true;
        }
    }

    /* renamed from: e */
    public void m40521e(int i, float f) {
        m40499l(i).f3817e.f3966b = f;
    }

    /* renamed from: f */
    public void m40516f(int i, float f) {
        m40499l(i).f3817e.f3967c = f;
    }

    /* renamed from: g */
    public void m40513g(int i, float f) {
        m40499l(i).f3817e.f3968d = f;
    }

    /* renamed from: h */
    public void m40510h(int i, float f) {
        m40499l(i).f3817e.f3969e = f;
    }

    /* renamed from: i */
    public void m40507i(int i, float f) {
        m40499l(i).f3817e.f3970f = f;
    }

    /* renamed from: j */
    public void m40504j(int i, float f) {
        m40499l(i).f3817e.f3971g = f;
    }

    /* renamed from: k */
    public void m40501k(int i, float f) {
        m40499l(i).f3817e.f3972h = f;
    }

    /* renamed from: a */
    public void m40594a(int i, float f, float f2) {
        C0422a l = m40499l(i);
        l.f3817e.f3972h = f2;
        l.f3817e.f3971g = f;
    }

    /* renamed from: l */
    public void m40498l(int i, float f) {
        m40499l(i).f3817e.f3973i = f;
    }

    /* renamed from: m */
    public void m40495m(int i, float f) {
        m40499l(i).f3817e.f3974j = f;
    }

    /* renamed from: b */
    public void m40557b(int i, float f, float f2) {
        C0422a l = m40499l(i);
        l.f3817e.f3973i = f;
        l.f3817e.f3974j = f2;
    }

    /* renamed from: n */
    public void m40493n(int i, float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            m40499l(i).f3817e.f3975k = f;
        }
    }

    /* renamed from: g */
    public void m40512g(int i, int i2) {
        m40499l(i).f3816d.f3873B = i2;
    }

    /* renamed from: h */
    public void m40509h(int i, int i2) {
        m40499l(i).f3816d.f3874C = i2;
    }

    /* renamed from: i */
    public void m40506i(int i, int i2) {
        m40499l(i).f3816d.f3912d = i2;
    }

    /* renamed from: j */
    public void m40503j(int i, int i2) {
        m40499l(i).f3816d.f3911c = i2;
    }

    /* renamed from: a */
    public void m40591a(int i, int i2, int i3, float f) {
        C0422a l = m40499l(i);
        l.f3816d.f3932y = i2;
        l.f3816d.f3933z = i3;
        l.f3816d.f3872A = f;
    }

    /* renamed from: k */
    public void m40500k(int i, int i2) {
        m40499l(i).f3816d.f3895X = i2;
    }

    /* renamed from: l */
    public void m40497l(int i, int i2) {
        m40499l(i).f3816d.f3894W = i2;
    }

    /* renamed from: m */
    public void m40494m(int i, int i2) {
        m40499l(i).f3816d.f3897Z = i2;
    }

    /* renamed from: n */
    public void m40492n(int i, int i2) {
        m40499l(i).f3816d.f3896Y = i2;
    }

    /* renamed from: o */
    public void m40491o(int i, float f) {
        m40499l(i).f3816d.f3899aa = f;
    }

    /* renamed from: p */
    public void m40489p(int i, float f) {
        m40499l(i).f3816d.f3900ab = f;
    }

    /* renamed from: o */
    public void m40490o(int i, int i2) {
        m40499l(i).f3816d.f3893V = i2;
    }

    /* renamed from: b */
    public void m40551b(int i, boolean z) {
        m40499l(i).f3816d.f3907ai = z;
    }

    /* renamed from: c */
    public void m40535c(int i, boolean z) {
        m40499l(i).f3816d.f3908aj = z;
    }

    /* renamed from: p */
    public void m40488p(int i, int i2) {
        m40499l(i).f3816d.f3892U = i2;
    }

    /* renamed from: q */
    public void m40487q(int i, float f) {
        m40499l(i).f3816d.f3889R = f;
    }

    /* renamed from: r */
    public void m40485r(int i, float f) {
        m40499l(i).f3816d.f3888Q = f;
    }

    /* renamed from: q */
    public void m40486q(int i, int i2) {
        m40499l(i).f3816d.f3890S = i2;
    }

    /* renamed from: r */
    public void m40484r(int i, int i2) {
        m40499l(i).f3816d.f3891T = i2;
    }

    /* renamed from: c */
    public void m40538c(int i, int i2, int i3) {
        m40589a(i, 1, i2, i2 == 0 ? 1 : 2, 0);
        m40589a(i, 2, i3, i3 == 0 ? 2 : 1, 0);
        if (i2 != 0) {
            m40589a(i2, 2, i, 1, 0);
        }
        if (i3 != 0) {
            m40589a(i3, 1, i, 2, 0);
        }
    }

    /* renamed from: d */
    public void m40527d(int i, int i2, int i3) {
        m40589a(i, 6, i2, i2 == 0 ? 6 : 7, 0);
        m40589a(i, 7, i3, i3 == 0 ? 7 : 6, 0);
        if (i2 != 0) {
            m40589a(i2, 7, i, 6, 0);
        }
        if (i3 != 0) {
            m40589a(i3, 6, i, 7, 0);
        }
    }

    /* renamed from: e */
    public void m40519e(int i, int i2, int i3) {
        m40589a(i, 3, i2, i2 == 0 ? 3 : 4, 0);
        m40589a(i, 4, i3, i3 == 0 ? 4 : 3, 0);
        if (i2 != 0) {
            m40589a(i2, 4, i, 3, 0);
        }
        if (i3 != 0) {
            m40589a(i3, 3, i, 4, 0);
        }
    }

    /* renamed from: h */
    public void m40511h(int i) {
        if (this.f3812H.containsKey(Integer.valueOf(i))) {
            C0422a aVar = this.f3812H.get(Integer.valueOf(i));
            int i2 = aVar.f3816d.f3921n;
            int i3 = aVar.f3816d.f3922o;
            if (!(i2 == -1 && i3 == -1)) {
                if (i2 != -1 && i3 != -1) {
                    m40589a(i2, 4, i3, 3, 0);
                    m40589a(i3, 3, i2, 4, 0);
                } else if (!(i2 == -1 && i3 == -1)) {
                    if (aVar.f3816d.f3923p != -1) {
                        m40589a(i2, 4, aVar.f3816d.f3923p, 4, 0);
                    } else if (aVar.f3816d.f3920m != -1) {
                        m40589a(i3, 3, aVar.f3816d.f3920m, 3, 0);
                    }
                }
            }
        }
        m40528d(i, 3);
        m40528d(i, 4);
    }

    /* renamed from: i */
    public void m40508i(int i) {
        if (this.f3812H.containsKey(Integer.valueOf(i))) {
            C0422a aVar = this.f3812H.get(Integer.valueOf(i));
            int i2 = aVar.f3816d.f3917j;
            int i3 = aVar.f3816d.f3918k;
            if (i2 == -1 && i3 == -1) {
                int i4 = aVar.f3816d.f3925r;
                int i5 = aVar.f3816d.f3927t;
                if (!(i4 == -1 && i5 == -1)) {
                    if (i4 != -1 && i5 != -1) {
                        m40589a(i4, 7, i5, 6, 0);
                        m40589a(i5, 6, i2, 7, 0);
                    } else if (!(i2 == -1 && i5 == -1)) {
                        if (aVar.f3816d.f3919l != -1) {
                            m40589a(i2, 7, aVar.f3816d.f3919l, 7, 0);
                        } else if (aVar.f3816d.f3916i != -1) {
                            m40589a(i5, 6, aVar.f3816d.f3916i, 6, 0);
                        }
                    }
                }
                m40528d(i, 6);
                m40528d(i, 7);
                return;
            }
            if (i2 != -1 && i3 != -1) {
                m40589a(i2, 2, i3, 1, 0);
                m40589a(i3, 1, i2, 2, 0);
            } else if (!(i2 == -1 && i3 == -1)) {
                if (aVar.f3816d.f3919l != -1) {
                    m40589a(i2, 2, aVar.f3816d.f3919l, 2, 0);
                } else if (aVar.f3816d.f3916i != -1) {
                    m40589a(i3, 1, aVar.f3816d.f3916i, 1, 0);
                }
            }
            m40528d(i, 1);
            m40528d(i, 2);
        }
    }

    /* renamed from: s */
    public void m40482s(int i, int i2) {
        C0422a l = m40499l(i);
        l.f3816d.f3898a = true;
        l.f3816d.f3875D = i2;
    }

    /* renamed from: a */
    public void m40585a(int i, int i2, int i3, int... iArr) {
        C0422a l = m40499l(i);
        l.f3816d.f3903ae = 1;
        l.f3816d.f3901ac = i2;
        l.f3816d.f3902ad = i3;
        l.f3816d.f3898a = false;
        l.f3816d.f3904af = iArr;
    }

    /* renamed from: t */
    public void m40481t(int i, int i2) {
        m40499l(i).f3816d.f3913f = i2;
        m40499l(i).f3816d.f3914g = -1;
        m40499l(i).f3816d.f3915h = -1.0f;
    }

    /* renamed from: u */
    public void m40480u(int i, int i2) {
        m40499l(i).f3816d.f3914g = i2;
        m40499l(i).f3816d.f3913f = -1;
        m40499l(i).f3816d.f3915h = -1.0f;
    }

    /* renamed from: s */
    public void m40483s(int i, float f) {
        m40499l(i).f3816d.f3915h = f;
        m40499l(i).f3816d.f3914g = -1;
        m40499l(i).f3816d.f3913f = -1;
    }

    /* renamed from: j */
    public int[] m40505j(int i) {
        C0422a l = m40499l(i);
        if (l.f3816d.f3904af == null) {
            return new int[0];
        }
        return Arrays.copyOf(l.f3816d.f3904af, l.f3816d.f3904af.length);
    }

    /* renamed from: a */
    public void m40578a(int i, int... iArr) {
        m40499l(i).f3816d.f3904af = iArr;
    }

    /* renamed from: v */
    public void m40479v(int i, int i2) {
        m40499l(i).f3816d.f3903ae = i2;
    }

    /* renamed from: a */
    public void m40563a(String str) {
        this.f3810C.remove(str);
    }

    /* renamed from: a */
    public void m40581a(int i, String str, int i2) {
        m40499l(i).m40466a(str, i2);
    }

    /* renamed from: b */
    public void m40552b(int i, String str, int i2) {
        m40499l(i).m40462b(str, i2);
    }

    /* renamed from: a */
    public void m40582a(int i, String str, float f) {
        m40499l(i).m40467a(str, f);
    }

    /* renamed from: a */
    public void m40580a(int i, String str, String str2) {
        m40499l(i).m40464a(str, str2);
    }

    /* renamed from: a */
    private void m40570a(ConstraintAttribute.AttributeType attributeType, String... strArr) {
        for (int i = 0; i < strArr.length; i++) {
            if (this.f3810C.containsKey(strArr[i])) {
                ConstraintAttribute constraintAttribute = this.f3810C.get(strArr[i]);
                if (constraintAttribute.m40728a() != attributeType) {
                    throw new IllegalArgumentException("ConstraintAttribute is already a " + constraintAttribute.m40728a().name());
                }
            } else {
                this.f3810C.put(strArr[i], new ConstraintAttribute(strArr[i], attributeType));
            }
        }
    }

    /* renamed from: a */
    public void m40565a(C0422a aVar, String str) {
        String[] split = str.split(",");
        for (int i = 0; i < split.length; i++) {
            String[] split2 = split[i].split("=");
            if (split2.length != 2) {
                Log.w(f3808z, " Unable to parse " + split[i]);
            } else {
                aVar.m40467a(split2[0], Integer.decode(split2[1]).intValue());
            }
        }
    }

    /* renamed from: b */
    public void m40547b(C0422a aVar, String str) {
        String[] split = str.split(",");
        for (int i = 0; i < split.length; i++) {
            String[] split2 = split[i].split("=");
            if (split2.length != 2) {
                Log.w(f3808z, " Unable to parse " + split[i]);
            } else {
                aVar.m40462b(split2[0], Color.parseColor(split2[1]));
            }
        }
    }

    /* renamed from: c */
    public void m40533c(C0422a aVar, String str) {
        String[] split = str.split(",");
        for (int i = 0; i < split.length; i++) {
            String[] split2 = split[i].split("=");
            if (split2.length != 2) {
                Log.w(f3808z, " Unable to parse " + split[i]);
            } else {
                aVar.m40467a(split2[0], Float.parseFloat(split2[1]));
            }
        }
    }

    /* renamed from: d */
    public void m40524d(C0422a aVar, String str) {
        String[] b = m40545b(str);
        for (int i = 0; i < b.length; i++) {
            String[] split = b[i].split("=");
            Log.w(f3808z, " Unable to parse " + b[i]);
            aVar.m40464a(split[0], split[1]);
        }
    }

    /* renamed from: b */
    private static String[] m40545b(String str) {
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z = false;
        for (int i2 = 0; i2 < charArray.length; i2++) {
            if (charArray[i2] == ',' && !z) {
                arrayList.add(new String(charArray, i, i2 - i));
                i = i2 + 1;
            } else if (charArray[i2] == '\"') {
                z = !z;
            }
        }
        arrayList.add(new String(charArray, i, charArray.length - i));
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* renamed from: a */
    public void m40561a(String... strArr) {
        m40570a(ConstraintAttribute.AttributeType.INT_TYPE, strArr);
    }

    /* renamed from: b */
    public void m40543b(String... strArr) {
        m40570a(ConstraintAttribute.AttributeType.COLOR_TYPE, strArr);
    }

    /* renamed from: c */
    public void m40532c(String... strArr) {
        m40570a(ConstraintAttribute.AttributeType.FLOAT_TYPE, strArr);
    }

    /* renamed from: d */
    public void m40523d(String... strArr) {
        m40570a(ConstraintAttribute.AttributeType.STRING_TYPE, strArr);
    }

    /* renamed from: l */
    private C0422a m40499l(int i) {
        if (!this.f3812H.containsKey(Integer.valueOf(i))) {
            this.f3812H.put(Integer.valueOf(i), new C0422a());
        }
        return this.f3812H.get(Integer.valueOf(i));
    }

    /* renamed from: b */
    public void m40550b(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType != 0) {
                    switch (eventType) {
                        case 2:
                            String name = xml.getName();
                            C0422a a = m40576a(context, Xml.asAttributeSet(xml));
                            if (name.equalsIgnoreCase("Guideline")) {
                                a.f3816d.f3898a = true;
                            }
                            this.f3812H.put(Integer.valueOf(a.f3813a), a);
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
    public void m40574a(Context context, XmlPullParser xmlPullParser) {
        char c;
        try {
            int eventType = xmlPullParser.getEventType();
            C0422a aVar = null;
            while (eventType != 1) {
                if (eventType != 0) {
                    switch (eventType) {
                        case 2:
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
                                        c = 3;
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
                                    aVar = m40576a(context, Xml.asAttributeSet(xmlPullParser));
                                    continue;
                                case 1:
                                    aVar = m40576a(context, Xml.asAttributeSet(xmlPullParser));
                                    aVar.f3816d.f3898a = true;
                                    aVar.f3816d.f3910b = true;
                                    continue;
                                case 2:
                                    aVar = m40576a(context, Xml.asAttributeSet(xmlPullParser));
                                    aVar.f3816d.f3903ae = 1;
                                    continue;
                                case 3:
                                    if (aVar != null) {
                                        aVar.f3814b.m40456a(context, Xml.asAttributeSet(xmlPullParser));
                                        continue;
                                    } else {
                                        throw new RuntimeException(f3696A + xmlPullParser.getLineNumber());
                                    }
                                case 4:
                                    if (aVar != null) {
                                        aVar.f3817e.m40454a(context, Xml.asAttributeSet(xmlPullParser));
                                        continue;
                                    } else {
                                        throw new RuntimeException(f3696A + xmlPullParser.getLineNumber());
                                    }
                                case 5:
                                    if (aVar != null) {
                                        aVar.f3816d.m40461a(context, Xml.asAttributeSet(xmlPullParser));
                                        continue;
                                    } else {
                                        throw new RuntimeException(f3696A + xmlPullParser.getLineNumber());
                                    }
                                case 6:
                                    if (aVar != null) {
                                        aVar.f3815c.m40458a(context, Xml.asAttributeSet(xmlPullParser));
                                        continue;
                                    } else {
                                        throw new RuntimeException(f3696A + xmlPullParser.getLineNumber());
                                    }
                                case 7:
                                    if (aVar != null) {
                                        ConstraintAttribute.m40725a(context, xmlPullParser, aVar.f3818f);
                                        continue;
                                    } else {
                                        throw new RuntimeException(f3696A + xmlPullParser.getLineNumber());
                                    }
                                default:
                                    continue;
                                    continue;
                            }
                        case 3:
                            String name2 = xmlPullParser.getName();
                            if (!f3808z.equals(name2)) {
                                if (name2.equalsIgnoreCase("Constraint")) {
                                    this.f3812H.put(Integer.valueOf(aVar.f3813a), aVar);
                                    aVar = null;
                                    break;
                                } else {
                                    continue;
                                }
                            } else {
                                return;
                            }
                        default:
                            continue;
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static int m40549b(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* renamed from: a */
    private C0422a m40576a(Context context, AttributeSet attributeSet) {
        C0422a aVar = new C0422a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416R.styleable.Constraint);
        m40575a(context, aVar, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    /* renamed from: a */
    private void m40575a(Context context, C0422a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            if (!(index == C0416R.styleable.Constraint_android_id || C0416R.styleable.Constraint_android_layout_marginStart == index || C0416R.styleable.Constraint_android_layout_marginEnd == index)) {
                aVar.f3815c.f3941a = true;
                aVar.f3816d.f3910b = true;
                aVar.f3814b.f3948a = true;
                aVar.f3817e.f3965a = true;
            }
            switch (f3700I.get(index)) {
                case 1:
                    aVar.f3816d.f3924q = m40549b(typedArray, index, aVar.f3816d.f3924q);
                    break;
                case 2:
                    aVar.f3816d.f3879H = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3879H);
                    break;
                case 3:
                    aVar.f3816d.f3923p = m40549b(typedArray, index, aVar.f3816d.f3923p);
                    break;
                case 4:
                    aVar.f3816d.f3922o = m40549b(typedArray, index, aVar.f3816d.f3922o);
                    break;
                case 5:
                    aVar.f3816d.f3931x = typedArray.getString(index);
                    break;
                case 6:
                    aVar.f3816d.f3873B = typedArray.getDimensionPixelOffset(index, aVar.f3816d.f3873B);
                    break;
                case 7:
                    aVar.f3816d.f3874C = typedArray.getDimensionPixelOffset(index, aVar.f3816d.f3874C);
                    break;
                case 8:
                    if (Build.VERSION.SDK_INT >= 17) {
                        aVar.f3816d.f3880I = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3880I);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    aVar.f3816d.f3928u = m40549b(typedArray, index, aVar.f3816d.f3928u);
                    break;
                case 10:
                    aVar.f3816d.f3927t = m40549b(typedArray, index, aVar.f3816d.f3927t);
                    break;
                case 11:
                    aVar.f3816d.f3885N = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3885N);
                    break;
                case 12:
                    aVar.f3816d.f3886O = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3886O);
                    break;
                case 13:
                    aVar.f3816d.f3882K = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3882K);
                    break;
                case 14:
                    aVar.f3816d.f3884M = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3884M);
                    break;
                case 15:
                    aVar.f3816d.f3887P = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3887P);
                    break;
                case 16:
                    aVar.f3816d.f3883L = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3883L);
                    break;
                case 17:
                    aVar.f3816d.f3913f = typedArray.getDimensionPixelOffset(index, aVar.f3816d.f3913f);
                    break;
                case 18:
                    aVar.f3816d.f3914g = typedArray.getDimensionPixelOffset(index, aVar.f3816d.f3914g);
                    break;
                case 19:
                    aVar.f3816d.f3915h = typedArray.getFloat(index, aVar.f3816d.f3915h);
                    break;
                case 20:
                    aVar.f3816d.f3929v = typedArray.getFloat(index, aVar.f3816d.f3929v);
                    break;
                case 21:
                    aVar.f3816d.f3912d = typedArray.getLayoutDimension(index, aVar.f3816d.f3912d);
                    break;
                case 22:
                    aVar.f3814b.f3949b = typedArray.getInt(index, aVar.f3814b.f3949b);
                    aVar.f3814b.f3949b = f3698F[aVar.f3814b.f3949b];
                    break;
                case 23:
                    aVar.f3816d.f3911c = typedArray.getLayoutDimension(index, aVar.f3816d.f3911c);
                    break;
                case 24:
                    aVar.f3816d.f3876E = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3876E);
                    break;
                case 25:
                    aVar.f3816d.f3916i = m40549b(typedArray, index, aVar.f3816d.f3916i);
                    break;
                case 26:
                    aVar.f3816d.f3917j = m40549b(typedArray, index, aVar.f3816d.f3917j);
                    break;
                case 27:
                    aVar.f3816d.f3875D = typedArray.getInt(index, aVar.f3816d.f3875D);
                    break;
                case 28:
                    aVar.f3816d.f3877F = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3877F);
                    break;
                case 29:
                    aVar.f3816d.f3918k = m40549b(typedArray, index, aVar.f3816d.f3918k);
                    break;
                case 30:
                    aVar.f3816d.f3919l = m40549b(typedArray, index, aVar.f3816d.f3919l);
                    break;
                case 31:
                    if (Build.VERSION.SDK_INT >= 17) {
                        aVar.f3816d.f3881J = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3881J);
                        break;
                    } else {
                        break;
                    }
                case 32:
                    aVar.f3816d.f3925r = m40549b(typedArray, index, aVar.f3816d.f3925r);
                    break;
                case 33:
                    aVar.f3816d.f3926s = m40549b(typedArray, index, aVar.f3816d.f3926s);
                    break;
                case 34:
                    aVar.f3816d.f3878G = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3878G);
                    break;
                case 35:
                    aVar.f3816d.f3921n = m40549b(typedArray, index, aVar.f3816d.f3921n);
                    break;
                case 36:
                    aVar.f3816d.f3920m = m40549b(typedArray, index, aVar.f3816d.f3920m);
                    break;
                case 37:
                    aVar.f3816d.f3930w = typedArray.getFloat(index, aVar.f3816d.f3930w);
                    break;
                case 38:
                    aVar.f3813a = typedArray.getResourceId(index, aVar.f3813a);
                    break;
                case 39:
                    aVar.f3816d.f3889R = typedArray.getFloat(index, aVar.f3816d.f3889R);
                    break;
                case 40:
                    aVar.f3816d.f3888Q = typedArray.getFloat(index, aVar.f3816d.f3888Q);
                    break;
                case 41:
                    aVar.f3816d.f3890S = typedArray.getInt(index, aVar.f3816d.f3890S);
                    break;
                case 42:
                    aVar.f3816d.f3891T = typedArray.getInt(index, aVar.f3816d.f3891T);
                    break;
                case 43:
                    aVar.f3814b.f3951d = typedArray.getFloat(index, aVar.f3814b.f3951d);
                    break;
                case 44:
                    if (Build.VERSION.SDK_INT >= 21) {
                        aVar.f3817e.f3976l = true;
                        aVar.f3817e.f3977m = typedArray.getDimension(index, aVar.f3817e.f3977m);
                        break;
                    } else {
                        break;
                    }
                case 45:
                    aVar.f3817e.f3967c = typedArray.getFloat(index, aVar.f3817e.f3967c);
                    break;
                case 46:
                    aVar.f3817e.f3968d = typedArray.getFloat(index, aVar.f3817e.f3968d);
                    break;
                case 47:
                    aVar.f3817e.f3969e = typedArray.getFloat(index, aVar.f3817e.f3969e);
                    break;
                case 48:
                    aVar.f3817e.f3970f = typedArray.getFloat(index, aVar.f3817e.f3970f);
                    break;
                case 49:
                    aVar.f3817e.f3971g = typedArray.getDimension(index, aVar.f3817e.f3971g);
                    break;
                case 50:
                    aVar.f3817e.f3972h = typedArray.getDimension(index, aVar.f3817e.f3972h);
                    break;
                case 51:
                    aVar.f3817e.f3973i = typedArray.getDimension(index, aVar.f3817e.f3973i);
                    break;
                case 52:
                    aVar.f3817e.f3974j = typedArray.getDimension(index, aVar.f3817e.f3974j);
                    break;
                case 53:
                    if (Build.VERSION.SDK_INT >= 21) {
                        aVar.f3817e.f3975k = typedArray.getDimension(index, aVar.f3817e.f3975k);
                        break;
                    } else {
                        break;
                    }
                case 54:
                    aVar.f3816d.f3892U = typedArray.getInt(index, aVar.f3816d.f3892U);
                    break;
                case 55:
                    aVar.f3816d.f3893V = typedArray.getInt(index, aVar.f3816d.f3893V);
                    break;
                case 56:
                    aVar.f3816d.f3894W = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3894W);
                    break;
                case 57:
                    aVar.f3816d.f3895X = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3895X);
                    break;
                case 58:
                    aVar.f3816d.f3896Y = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3896Y);
                    break;
                case 59:
                    aVar.f3816d.f3897Z = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3897Z);
                    break;
                case 60:
                    aVar.f3817e.f3966b = typedArray.getFloat(index, aVar.f3817e.f3966b);
                    break;
                case 61:
                    aVar.f3816d.f3932y = m40549b(typedArray, index, aVar.f3816d.f3932y);
                    break;
                case 62:
                    aVar.f3816d.f3933z = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3933z);
                    break;
                case 63:
                    aVar.f3816d.f3872A = typedArray.getFloat(index, aVar.f3816d.f3872A);
                    break;
                case 64:
                    aVar.f3815c.f3942b = m40549b(typedArray, index, aVar.f3815c.f3942b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f3815c.f3943c = typedArray.getString(index);
                        break;
                    } else {
                        aVar.f3815c.f3943c = Easing.f1975c[typedArray.getInteger(index, 0)];
                        break;
                    }
                case 66:
                    aVar.f3815c.f3945e = typedArray.getInt(index, 0);
                    break;
                case 67:
                    aVar.f3815c.f3947g = typedArray.getFloat(index, aVar.f3815c.f3947g);
                    break;
                case 68:
                    aVar.f3814b.f3952e = typedArray.getFloat(index, aVar.f3814b.f3952e);
                    break;
                case 69:
                    aVar.f3816d.f3899aa = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f3816d.f3900ab = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e(f3808z, "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    aVar.f3816d.f3901ac = typedArray.getInt(index, aVar.f3816d.f3901ac);
                    break;
                case 73:
                    aVar.f3816d.f3902ad = typedArray.getDimensionPixelSize(index, aVar.f3816d.f3902ad);
                    break;
                case 74:
                    aVar.f3816d.f3905ag = typedArray.getString(index);
                    break;
                case 75:
                    aVar.f3816d.f3909ak = typedArray.getBoolean(index, aVar.f3816d.f3909ak);
                    break;
                case 76:
                    aVar.f3815c.f3944d = typedArray.getInt(index, aVar.f3815c.f3944d);
                    break;
                case 77:
                    aVar.f3816d.f3906ah = typedArray.getString(index);
                    break;
                case 78:
                    aVar.f3814b.f3950c = typedArray.getInt(index, aVar.f3814b.f3950c);
                    break;
                case 79:
                    aVar.f3815c.f3946f = typedArray.getFloat(index, aVar.f3815c.f3946f);
                    break;
                case 80:
                    aVar.f3816d.f3907ai = typedArray.getBoolean(index, aVar.f3816d.f3907ai);
                    break;
                case 81:
                    aVar.f3816d.f3908aj = typedArray.getBoolean(index, aVar.f3816d.f3908aj);
                    break;
                case 82:
                    Log.w(f3808z, "unused attribute 0x" + Integer.toHexString(index) + "   " + f3700I.get(index));
                    break;
                default:
                    Log.w(f3808z, "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f3700I.get(index));
                    break;
            }
        }
    }

    /* renamed from: a */
    private int[] m40572a(View view, String str) {
        int i;
        Object a;
        String[] split = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i2 = 0;
        for (String str2 : split) {
            String trim = str2.trim();
            try {
                i = C0416R.C0418id.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (a = ((ConstraintLayout) view.getParent()).m40689a(0, trim)) != null && (a instanceof Integer)) {
                i = ((Integer) a).intValue();
            }
            i2++;
            iArr[i2] = i;
        }
        return i2 != split.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    /* renamed from: k */
    public C0422a m40502k(int i) {
        if (this.f3812H.containsKey(Integer.valueOf(i))) {
            return this.f3812H.get(Integer.valueOf(i));
        }
        return null;
    }

    /* renamed from: b */
    public int[] m40560b() {
        Integer[] numArr = (Integer[]) this.f3812H.keySet().toArray(new Integer[0]);
        int[] iArr = new int[numArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = numArr[i].intValue();
        }
        return iArr;
    }

    /* renamed from: c */
    public boolean m40542c() {
        return this.f3811D;
    }

    /* renamed from: a */
    public void m40562a(boolean z) {
        this.f3811D = z;
    }

    /* renamed from: b */
    public void m40544b(boolean z) {
        this.f3809B = z;
    }

    /* renamed from: a */
    public void m40571a(MotionScene sVar, int... iArr) {
        HashSet hashSet;
        Integer[] numArr;
        Set<Integer> keySet = this.f3812H.keySet();
        if (iArr.length != 0) {
            HashSet hashSet2 = new HashSet();
            for (int i : iArr) {
                hashSet2.add(Integer.valueOf(i));
            }
            hashSet = hashSet2;
        } else {
            hashSet = new HashSet(keySet);
        }
        System.out.println(hashSet.size() + " constraints");
        StringBuilder sb = new StringBuilder();
        for (Integer num : (Integer[]) hashSet.toArray(new Integer[0])) {
            sb.append("<Constraint id=");
            sb.append(num);
            sb.append(" \n");
            this.f3812H.get(num).f3816d.m40460a(sVar, sb);
            sb.append("/>\n");
        }
        System.out.println(sb.toString());
    }
}
