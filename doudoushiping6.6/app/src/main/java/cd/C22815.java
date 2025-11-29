package cd;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.support.constraint.Barrier;
import android.support.constraint.ConstraintHelper;
import android.support.constraint.ConstraintLayout;
import android.support.constraint.Constraints;
import android.support.constraint.Guideline;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̗̖̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22815 {
    private static final int ALPHA = 43;
    public static final int BOTTOM = 4;
    private static final int CIRCLE = 61;
    private static final boolean DEBUG = false;
    public static final int END = 7;
    public static final int GONE = 8;
    public static final int HORIZONTAL = 0;
    public static final int INVISIBLE = 4;
    public static final int LEFT = 1;
    private static final int LEFT_TO_RIGHT = 26;
    public static final int RIGHT = 2;
    private static final int RIGHT_TO_LEFT = 29;
    public static final int START = 6;
    private static final String TAG = "ConstraintSet";
    public static final int TOP = 3;
    public static final int UNSET = -1;
    public static final int VERTICAL = 1;
    public static final int VISIBLE = 0;
    public static final int WRAP_CONTENT = -2;

    /* renamed from: ̖̖̖̖̖  reason: not valid java name and contains not printable characters */
    private static final int f69038 = 20;

    /* renamed from: ̖̖̖̗̖  reason: not valid java name and contains not printable characters */
    private static final int f69039 = 32;

    /* renamed from: ̖̖̖̗̗  reason: not valid java name and contains not printable characters */
    private static final int f69040 = 24;

    /* renamed from: ̖̖̖̗̙  reason: not valid java name and contains not printable characters */
    private static final int f69041 = 7;

    /* renamed from: ̖̖̗̖̙  reason: not valid java name and contains not printable characters */
    private static final int f69042 = 71;

    /* renamed from: ̖̖̗̗̖  reason: not valid java name and contains not printable characters */
    private static final int f69043 = 73;

    /* renamed from: ̖̖̗̗̗  reason: not valid java name and contains not printable characters */
    private static final int f69044 = 58;

    /* renamed from: ̖̖̗̗̙  reason: not valid java name and contains not printable characters */
    private static final int f69045 = 54;

    /* renamed from: ̖̖̗̙̖  reason: not valid java name and contains not printable characters */
    private static final int f69046 = 53;

    /* renamed from: ̖̖̗̙̗  reason: not valid java name and contains not printable characters */
    private static final int f69047 = 49;

    /* renamed from: ̖̖̗̙̙  reason: not valid java name and contains not printable characters */
    private static final int f69048 = 45;

    /* renamed from: ̖̖̙̖̖  reason: not valid java name and contains not printable characters */
    private static final int f69049 = 9;

    /* renamed from: ̖̖̙̗̖  reason: not valid java name and contains not printable characters */
    private static final int f69051 = 62;

    /* renamed from: ̖̖̙̗̗  reason: not valid java name and contains not printable characters */
    private static final int f69052 = 52;

    /* renamed from: ̖̖̙̗̙  reason: not valid java name and contains not printable characters */
    private static final int f69053 = 21;

    /* renamed from: ̖̖̙̙̖  reason: not valid java name and contains not printable characters */
    private static final int f69054 = 11;

    /* renamed from: ̖̖̙̙̗  reason: not valid java name and contains not printable characters */
    private static final int f69055 = 1;

    /* renamed from: ̖̗̗̖  reason: not valid java name and contains not printable characters */
    public static final int f69056 = 1;

    /* renamed from: ̖̗̗̗  reason: not valid java name and contains not printable characters */
    public static final int f69057 = 0;

    /* renamed from: ̖̗̗̙  reason: not valid java name and contains not printable characters */
    public static final int f69058 = 0;

    /* renamed from: ̖̙̖̗̖  reason: not valid java name and contains not printable characters */
    private static final int f69059 = 63;

    /* renamed from: ̖̙̖̗̗  reason: not valid java name and contains not printable characters */
    private static final int f69060 = 47;

    /* renamed from: ̖̙̖̗̙  reason: not valid java name and contains not printable characters */
    private static final int f69061 = 38;

    /* renamed from: ̖̙̖̙̖  reason: not valid java name and contains not printable characters */
    private static final int f69062 = 37;

    /* renamed from: ̖̙̖̙̗  reason: not valid java name and contains not printable characters */
    private static final int f69063 = 15;

    /* renamed from: ̖̙̖̙̙  reason: not valid java name and contains not printable characters */
    private static final int f69064 = 6;

    /* renamed from: ̖̙̗̖̙  reason: not valid java name and contains not printable characters */
    private static final int f69065 = 44;

    /* renamed from: ̖̙̗̙̖  reason: not valid java name and contains not printable characters */
    private static final int f69066 = 70;

    /* renamed from: ̖̙̗̙̗  reason: not valid java name and contains not printable characters */
    private static final int f69067 = 42;

    /* renamed from: ̖̙̗̙̙  reason: not valid java name and contains not printable characters */
    private static final int f69068 = 41;

    /* renamed from: ̖̙̙̖̖  reason: not valid java name and contains not printable characters */
    private static final int f69069 = 8;

    /* renamed from: ̖̙̙̗̖  reason: not valid java name and contains not printable characters */
    private static final int f69071 = 36;

    /* renamed from: ̖̙̙̗̗  reason: not valid java name and contains not printable characters */
    private static final int f69072 = 22;

    /* renamed from: ̖̙̙̗̙  reason: not valid java name and contains not printable characters */
    private static final int f69073 = 10;

    /* renamed from: ̖̙̙̙̖  reason: not valid java name and contains not printable characters */
    private static final int f69074 = 5;

    /* renamed from: ̗̗̙̙̗  reason: not valid java name and contains not printable characters */
    private static final int f69075 = 75;

    /* renamed from: ̙̖̖̖̖  reason: not valid java name and contains not printable characters */
    public static final int f69076 = 0;

    /* renamed from: ̙̖̖̗̖  reason: not valid java name and contains not printable characters */
    private static final int f69077 = 12;

    /* renamed from: ̙̖̖̗̗  reason: not valid java name and contains not printable characters */
    private static final int f69078 = 4;

    /* renamed from: ̙̖̖̗̙  reason: not valid java name and contains not printable characters */
    private static final int f69079 = 3;

    /* renamed from: ̙̖̗̖  reason: not valid java name and contains not printable characters */
    public static final int f69080 = 5;

    /* renamed from: ̙̖̗̖̗  reason: not valid java name and contains not printable characters */
    private static final int f69081 = 74;

    /* renamed from: ̙̖̗̖̙  reason: not valid java name and contains not printable characters */
    private static final int f69082 = 51;

    /* renamed from: ̙̖̗̙̗  reason: not valid java name and contains not printable characters */
    private static final int f69083 = 31;

    /* renamed from: ̙̖̗̙̙  reason: not valid java name and contains not printable characters */
    private static final int f69084 = 28;

    /* renamed from: ̙̖̙̗̗  reason: not valid java name and contains not printable characters */
    private static final int f69085 = 60;

    /* renamed from: ̙̖̙̗̙  reason: not valid java name and contains not printable characters */
    private static final int f69086 = 18;

    /* renamed from: ̙̖̙̙̖  reason: not valid java name and contains not printable characters */
    private static final int f69087 = 2;

    /* renamed from: ̙̖̙̙̗  reason: not valid java name and contains not printable characters */
    public static final int f69088 = 1;

    /* renamed from: ̙̗̖̖̖  reason: not valid java name and contains not printable characters */
    private static final int f69089 = 56;

    /* renamed from: ̙̗̖̖̗  reason: not valid java name and contains not printable characters */
    private static final int f69090 = 55;

    /* renamed from: ̙̗̖̖̙  reason: not valid java name and contains not printable characters */
    private static final int f69091 = 50;

    /* renamed from: ̙̗̖̗̗  reason: not valid java name and contains not printable characters */
    private static final int f69092 = 69;

    /* renamed from: ̙̗̖̗̙  reason: not valid java name and contains not printable characters */
    private static final int f69093 = 57;

    /* renamed from: ̙̗̖̙  reason: not valid java name and contains not printable characters */
    public static final int f69094 = 2;

    /* renamed from: ̙̗̖̙̙  reason: not valid java name and contains not printable characters */
    private static final int f69095 = 72;

    /* renamed from: ̙̗̙̖̙  reason: not valid java name and contains not printable characters */
    private static final int f69096 = 59;

    /* renamed from: ̙̗̙̙  reason: not valid java name and contains not printable characters */
    public static final int f69097 = 1;

    /* renamed from: ̙̙̖̗  reason: not valid java name and contains not printable characters */
    public static final int f69098 = 0;

    /* renamed from: ̙̙̖̗̖  reason: not valid java name and contains not printable characters */
    private static final int f69099 = 25;

    /* renamed from: ̙̙̖̗̗  reason: not valid java name and contains not printable characters */
    private static final int f69100 = 13;

    /* renamed from: ̙̙̖̙  reason: not valid java name and contains not printable characters */
    public static final int f69101 = 0;

    /* renamed from: ̙̙̖̙̖  reason: not valid java name and contains not printable characters */
    private static final int f69102 = 33;

    /* renamed from: ̙̙̗̖̖  reason: not valid java name and contains not printable characters */
    private static final int f69103 = 35;

    /* renamed from: ̙̙̗̖̗  reason: not valid java name and contains not printable characters */
    private static final int f69104 = 34;

    /* renamed from: ̙̙̗̖̙  reason: not valid java name and contains not printable characters */
    private static final int f69105 = 30;

    /* renamed from: ̙̙̗̗̖  reason: not valid java name and contains not printable characters */
    private static final int f69106 = 46;

    /* renamed from: ̙̙̗̗̗  reason: not valid java name and contains not printable characters */
    private static final int f69107 = 40;

    /* renamed from: ̙̙̗̗̙  reason: not valid java name and contains not printable characters */
    private static final int f69108 = 39;

    /* renamed from: ̙̙̗̙̖  reason: not valid java name and contains not printable characters */
    private static final int f69109 = 48;

    /* renamed from: ̙̙̗̙̗  reason: not valid java name and contains not printable characters */
    private static final int f69110 = 27;

    /* renamed from: ̙̙̗̙̙  reason: not valid java name and contains not printable characters */
    private static final int f69111 = 23;

    /* renamed from: ̙̙̙̗̖  reason: not valid java name and contains not printable characters */
    private static final int f69112 = 19;

    /* renamed from: ̙̙̙̗̗  reason: not valid java name and contains not printable characters */
    private static final int f69113 = 16;

    /* renamed from: ̙̙̙̗̙  reason: not valid java name and contains not printable characters */
    private static final int f69114 = 14;

    /* renamed from: ̙̙̙̙̖  reason: not valid java name and contains not printable characters */
    private static final int f69115 = 17;

    /* renamed from: ̙̙̙̙̗  reason: not valid java name and contains not printable characters */
    private static final int f69116 = 1;

    /* renamed from: ̖̖̖̙̖  reason: not valid java name and contains not printable characters */
    private HashMap<Integer, C22833> f69117 = new HashMap<>();

    /* renamed from: ̖̖̙̖̗  reason: not valid java name and contains not printable characters */
    private static final int[] f69050 = {0, 4, 8};

    /* renamed from: ̖̙̙̖̗  reason: not valid java name and contains not printable characters */
    private static SparseIntArray f69070 = new SparseIntArray();

    /* renamed from: ̙̙ */
    private String m68989(int i) {
        switch (i) {
            case 1:
                return CryptoBox.decrypt("E1E463C8D5620874");
            case 2:
                return CryptoBox.decrypt("C71EC80BA4CF7A85");
            case 3:
                return CryptoBox.decrypt("B1BA55C77674498E");
            case 4:
                return CryptoBox.decrypt("38505D759305B3DC");
            case 5:
                return CryptoBox.decrypt("D0461F09D1DF44A27EDDD007E3890341");
            case 6:
                return CryptoBox.decrypt("447C282C35714609");
            case 7:
                return CryptoBox.decrypt("66D32D6A2CAB2133");
            default:
                return CryptoBox.decrypt("EFF7161E5D9D70C943C607116CB07FD6");
        }
    }

    /* renamed from: ̖̖̙  reason: not valid java name and contains not printable characters */
    public void m73231(int i, int i2) {
    }

    static {
        f69070.append(C22842.ConstraintSet_layout_constraintLeft_toLeftOf, 25);
        f69070.append(C22842.ConstraintSet_layout_constraintLeft_toRightOf, 26);
        f69070.append(C22842.ConstraintSet_layout_constraintRight_toLeftOf, 29);
        f69070.append(C22842.ConstraintSet_layout_constraintRight_toRightOf, 30);
        f69070.append(C22842.ConstraintSet_layout_constraintTop_toTopOf, 36);
        f69070.append(C22842.ConstraintSet_layout_constraintTop_toBottomOf, 35);
        f69070.append(C22842.ConstraintSet_layout_constraintBottom_toTopOf, 4);
        f69070.append(C22842.ConstraintSet_layout_constraintBottom_toBottomOf, 3);
        f69070.append(C22842.ConstraintSet_layout_constraintBaseline_toBaselineOf, 1);
        f69070.append(C22842.ConstraintSet_layout_editor_absoluteX, 6);
        f69070.append(C22842.ConstraintSet_layout_editor_absoluteY, 7);
        f69070.append(C22842.ConstraintSet_layout_constraintGuide_begin, 17);
        f69070.append(C22842.ConstraintSet_layout_constraintGuide_end, 18);
        f69070.append(C22842.ConstraintSet_layout_constraintGuide_percent, 19);
        f69070.append(C22842.ConstraintSet_android_orientation, 27);
        f69070.append(C22842.ConstraintSet_layout_constraintStart_toEndOf, 32);
        f69070.append(C22842.ConstraintSet_layout_constraintStart_toStartOf, 33);
        f69070.append(C22842.ConstraintSet_layout_constraintEnd_toStartOf, 10);
        f69070.append(C22842.ConstraintSet_layout_constraintEnd_toEndOf, 9);
        f69070.append(C22842.ConstraintSet_layout_goneMarginLeft, 13);
        f69070.append(C22842.ConstraintSet_layout_goneMarginTop, 16);
        f69070.append(C22842.ConstraintSet_layout_goneMarginRight, 14);
        f69070.append(C22842.ConstraintSet_layout_goneMarginBottom, 11);
        f69070.append(C22842.ConstraintSet_layout_goneMarginStart, 15);
        f69070.append(C22842.ConstraintSet_layout_goneMarginEnd, 12);
        f69070.append(C22842.ConstraintSet_layout_constraintVertical_weight, 40);
        f69070.append(C22842.ConstraintSet_layout_constraintHorizontal_weight, 39);
        f69070.append(C22842.ConstraintSet_layout_constraintHorizontal_chainStyle, 41);
        f69070.append(C22842.ConstraintSet_layout_constraintVertical_chainStyle, 42);
        f69070.append(C22842.ConstraintSet_layout_constraintHorizontal_bias, 20);
        f69070.append(C22842.ConstraintSet_layout_constraintVertical_bias, 37);
        f69070.append(C22842.ConstraintSet_layout_constraintDimensionRatio, 5);
        f69070.append(C22842.ConstraintSet_layout_constraintLeft_creator, 75);
        f69070.append(C22842.ConstraintSet_layout_constraintTop_creator, 75);
        f69070.append(C22842.ConstraintSet_layout_constraintRight_creator, 75);
        f69070.append(C22842.ConstraintSet_layout_constraintBottom_creator, 75);
        f69070.append(C22842.ConstraintSet_layout_constraintBaseline_creator, 75);
        f69070.append(C22842.ConstraintSet_android_layout_marginLeft, 24);
        f69070.append(C22842.ConstraintSet_android_layout_marginRight, 28);
        f69070.append(C22842.ConstraintSet_android_layout_marginStart, 31);
        f69070.append(C22842.ConstraintSet_android_layout_marginEnd, 8);
        f69070.append(C22842.ConstraintSet_android_layout_marginTop, 34);
        f69070.append(C22842.ConstraintSet_android_layout_marginBottom, 2);
        f69070.append(C22842.ConstraintSet_android_layout_width, 23);
        f69070.append(C22842.ConstraintSet_android_layout_height, 21);
        f69070.append(C22842.ConstraintSet_android_visibility, 22);
        f69070.append(C22842.ConstraintSet_android_alpha, 43);
        f69070.append(C22842.ConstraintSet_android_elevation, 44);
        f69070.append(C22842.ConstraintSet_android_rotationX, 45);
        f69070.append(C22842.ConstraintSet_android_rotationY, 46);
        f69070.append(C22842.ConstraintSet_android_rotation, 60);
        f69070.append(C22842.ConstraintSet_android_scaleX, 47);
        f69070.append(C22842.ConstraintSet_android_scaleY, 48);
        f69070.append(C22842.ConstraintSet_android_transformPivotX, 49);
        f69070.append(C22842.ConstraintSet_android_transformPivotY, 50);
        f69070.append(C22842.ConstraintSet_android_translationX, 51);
        f69070.append(C22842.ConstraintSet_android_translationY, 52);
        f69070.append(C22842.ConstraintSet_android_translationZ, 53);
        f69070.append(C22842.ConstraintSet_layout_constraintWidth_default, 54);
        f69070.append(C22842.ConstraintSet_layout_constraintHeight_default, 55);
        f69070.append(C22842.ConstraintSet_layout_constraintWidth_max, 56);
        f69070.append(C22842.ConstraintSet_layout_constraintHeight_max, 57);
        f69070.append(C22842.ConstraintSet_layout_constraintWidth_min, 58);
        f69070.append(C22842.ConstraintSet_layout_constraintHeight_min, 59);
        f69070.append(C22842.ConstraintSet_layout_constraintCircle, 61);
        f69070.append(C22842.ConstraintSet_layout_constraintCircleRadius, 62);
        f69070.append(C22842.ConstraintSet_layout_constraintCircleAngle, 63);
        f69070.append(C22842.ConstraintSet_android_id, 38);
        f69070.append(C22842.ConstraintSet_layout_constraintWidth_percent, 69);
        f69070.append(C22842.ConstraintSet_layout_constraintHeight_percent, 70);
        f69070.append(C22842.ConstraintSet_chainUseRtl, 71);
        f69070.append(C22842.ConstraintSet_barrierDirection, 72);
        f69070.append(C22842.ConstraintSet_constraint_referenced_ids, 73);
        f69070.append(C22842.ConstraintSet_barrierAllowsGoneWidgets, 74);
    }

    /* renamed from: ̗̙ */
    public C22833 m68998(int i) {
        return m69035(i);
    }

    /* renamed from: ̗ */
    public void m69016(Context context, int i) {
        m68999((ConstraintLayout) LayoutInflater.from(context).inflate(i, (ViewGroup) null));
    }

    /* renamed from: ̗ */
    public void m69011(C22815 r5) {
        this.f69117.clear();
        for (Integer num : r5.f69117.keySet()) {
            this.f69117.put(num, r5.f69117.get(num).clone());
        }
    }

    /* renamed from: ̗̗ */
    public void m68999(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f69117.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (id != -1) {
                if (!this.f69117.containsKey(Integer.valueOf(id))) {
                    this.f69117.put(Integer.valueOf(id), new C22833());
                }
                C22833 r5 = this.f69117.get(Integer.valueOf(id));
                r5.m68980(id, layoutParams);
                r5.visibility = childAt.getVisibility();
                if (Build.VERSION.SDK_INT >= 17) {
                    r5.alpha = childAt.getAlpha();
                    r5.f69222 = childAt.getRotation();
                    r5.f69227 = childAt.getRotationX();
                    r5.f69221 = childAt.getRotationY();
                    r5.f69220 = childAt.getScaleX();
                    r5.f69224 = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (!(pivotX == 0.0d && pivotY == 0.0d)) {
                        r5.f69223 = pivotX;
                        r5.f69226 = pivotY;
                    }
                    r5.f69271 = childAt.getTranslationX();
                    r5.f69258 = childAt.getTranslationY();
                    if (Build.VERSION.SDK_INT >= 21) {
                        r5.f69231 = childAt.getTranslationZ();
                        if (r5.f69225) {
                            r5.f69265 = childAt.getElevation();
                        }
                    }
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    r5.f69228 = barrier.̗̖̖̙();
                    r5.f69273 = barrier.getReferencedIds();
                    r5.f69274 = barrier.getType();
                }
            } else {
                throw new RuntimeException(CryptoBox.decrypt("EDA6949FC996E5273440B0A22D342C9D1F39252E026D0EE7CBE470D8883A37444419E792CFF3DF9393F095B9F1B435EAF325CDB8D5214E6AD957BC175DB56513E81DA849EC0B0C06"));
            }
        }
    }

    /* renamed from: ̗ */
    public void m69013(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f69117.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraints.getChildAt(i);
            Constraints.LayoutParams layoutParams = (Constraints.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (id != -1) {
                if (!this.f69117.containsKey(Integer.valueOf(id))) {
                    this.f69117.put(Integer.valueOf(id), new C22833());
                }
                C22833 r5 = this.f69117.get(Integer.valueOf(id));
                if (childAt instanceof ConstraintHelper) {
                    r5.m68978((ConstraintHelper) childAt, id, layoutParams);
                }
                r5.m68979(id, layoutParams);
            } else {
                throw new RuntimeException(CryptoBox.decrypt("EDA6949FC996E5273440B0A22D342C9D1F39252E026D0EE7CBE470D8883A37444419E792CFF3DF9393F095B9F1B435EAF325CDB8D5214E6AD957BC175DB56513E81DA849EC0B0C06"));
            }
        }
    }

    /* renamed from: ̗̖ */
    public void m69005(ConstraintLayout constraintLayout) {
        m69029(constraintLayout);
        constraintLayout.setConstraintSet((C22815) null);
    }

    /* renamed from: ̖̙ */
    public void m69029(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f69117.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (id != -1) {
                if (this.f69117.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    C22833 r7 = this.f69117.get(Integer.valueOf(id));
                    if (childAt instanceof Barrier) {
                        r7.f69262 = 1;
                    }
                    if (r7.f69262 != -1 && r7.f69262 == 1) {
                        Barrier barrier = (Barrier) childAt;
                        barrier.setId(id);
                        barrier.setType(r7.f69274);
                        barrier.setAllowsGoneWidget(r7.f69228);
                        if (r7.f69273 != null) {
                            barrier.setReferencedIds(r7.f69273);
                        } else if (r7.f69219 != null) {
                            r7.f69273 = m69012(barrier, r7.f69219);
                            barrier.setReferencedIds(r7.f69273);
                        }
                    }
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                    r7.m68977(layoutParams);
                    childAt.setLayoutParams(layoutParams);
                    childAt.setVisibility(r7.visibility);
                    if (Build.VERSION.SDK_INT >= 17) {
                        childAt.setAlpha(r7.alpha);
                        childAt.setRotation(r7.f69222);
                        childAt.setRotationX(r7.f69227);
                        childAt.setRotationY(r7.f69221);
                        childAt.setScaleX(r7.f69220);
                        childAt.setScaleY(r7.f69224);
                        if (!Float.isNaN(r7.f69223)) {
                            childAt.setPivotX(r7.f69223);
                        }
                        if (!Float.isNaN(r7.f69226)) {
                            childAt.setPivotY(r7.f69226);
                        }
                        childAt.setTranslationX(r7.f69271);
                        childAt.setTranslationY(r7.f69258);
                        if (Build.VERSION.SDK_INT >= 21) {
                            childAt.setTranslationZ(r7.f69231);
                            if (r7.f69225) {
                                childAt.setElevation(r7.f69265);
                            }
                        }
                    }
                }
            } else {
                throw new RuntimeException(CryptoBox.decrypt("EDA6949FC996E5273440B0A22D342C9D1F39252E026D0EE7CBE470D8883A37444419E792CFF3DF9393F095B9F1B435EAF325CDB8D5214E6AD957BC175DB56513E81DA849EC0B0C06"));
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            C22833 r2 = this.f69117.get(num);
            if (r2.f69262 != -1 && r2.f69262 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                if (r2.f69273 != null) {
                    barrier2.setReferencedIds(r2.f69273);
                } else if (r2.f69219 != null) {
                    r2.f69273 = m69012(barrier2, r2.f69219);
                    barrier2.setReferencedIds(r2.f69273);
                }
                barrier2.setType(r2.f69274);
                ConstraintLayout.LayoutParams layoutParams2 = constraintLayout.̗̖̙̙();
                barrier2.̗̙̖̗();
                r2.m68977(layoutParams2);
                constraintLayout.addView(barrier2, layoutParams2);
            }
            if (r2.f69218) {
                Guideline guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.LayoutParams layoutParams3 = constraintLayout.̗̖̙̙();
                r2.m68977(layoutParams3);
                constraintLayout.addView(guideline, layoutParams3);
            }
        }
    }

    /* renamed from: ̗ */
    public void m69022(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        if (i4 < 0) {
            throw new IllegalArgumentException(CryptoBox.decrypt("4FAE0DD6B16C36A56A97F85E8BF8A8647032A709E315CE9C"));
        } else if (i7 < 0) {
            throw new IllegalArgumentException(CryptoBox.decrypt("4FAE0DD6B16C36A56A97F85E8BF8A8647032A709E315CE9C"));
        } else if (f <= 0.0f || f > 1.0f) {
            throw new IllegalArgumentException(CryptoBox.decrypt("B0EC63A8846134C4244A272476189DDD73C1E376CA5B766F0E19E0C57A94E1743D10218DAC1C7DAA"));
        } else if (i3 == 1 || i3 == 2) {
            m69023(i, 1, i2, i3, i4);
            m69023(i, 2, i5, i6, i7);
            this.f69117.get(Integer.valueOf(i)).f69235 = f;
        } else if (i3 == 6 || i3 == 7) {
            m69023(i, 6, i2, i3, i4);
            m69023(i, 7, i5, i6, i7);
            this.f69117.get(Integer.valueOf(i)).f69235 = f;
        } else {
            m69023(i, 3, i2, i3, i4);
            m69023(i, 4, i5, i6, i7);
            this.f69117.get(Integer.valueOf(i)).f69243 = f;
        }
    }

    /* renamed from: ̖ */
    public void m69040(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        m69023(i, 1, i2, i3, i4);
        m69023(i, 2, i5, i6, i7);
        this.f69117.get(Integer.valueOf(i)).f69235 = f;
    }

    /* renamed from: ̗̙ */
    public void m68995(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        m69023(i, 6, i2, i3, i4);
        m69023(i, 7, i5, i6, i7);
        this.f69117.get(Integer.valueOf(i)).f69235 = f;
    }

    /* renamed from: ̗̗ */
    public void m69000(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        m69023(i, 3, i2, i3, i4);
        m69023(i, 4, i5, i6, i7);
        this.f69117.get(Integer.valueOf(i)).f69243 = f;
    }

    /* renamed from: ̗ */
    public void m69021(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException(CryptoBox.decrypt("4744C5249D1A4B01B1B36D08C2AA7825E9E9E5E886071DEF73A643A14D0A6883D9FB7F3623250E23"));
        } else if (fArr == null || fArr.length == iArr.length) {
            if (fArr != null) {
                m69035(iArr[0]).verticalWeight = fArr[0];
            }
            m69035(iArr[0]).f69248 = i5;
            m69023(iArr[0], 3, i, i2, 0);
            for (int i6 = 1; i6 < iArr.length; i6++) {
                int i7 = iArr[i6];
                int i8 = i6 - 1;
                m69023(iArr[i6], 3, iArr[i8], 4, 0);
                m69023(iArr[i8], 4, iArr[i6], 3, 0);
                if (fArr != null) {
                    m69035(iArr[i6]).verticalWeight = fArr[i6];
                }
            }
            m69023(iArr[iArr.length - 1], 4, i3, i4, 0);
        } else {
            throw new IllegalArgumentException(CryptoBox.decrypt("4744C5249D1A4B01B1B36D08C2AA7825E9E9E5E886071DEF73A643A14D0A6883D9FB7F3623250E23"));
        }
    }

    /* renamed from: ̖ */
    public void m69039(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        m69020(i, i2, i3, i4, iArr, fArr, i5, 1, 2);
    }

    /* renamed from: ̗̙ */
    public void m68994(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        m69020(i, i2, i3, i4, iArr, fArr, i5, 6, 7);
    }

    /* renamed from: ̗ */
    private void m69020(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5, int i6, int i7) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException(CryptoBox.decrypt("4744C5249D1A4B01B1B36D08C2AA7825E9E9E5E886071DEF73A643A14D0A6883D9FB7F3623250E23"));
        } else if (fArr == null || fArr.length == iArr.length) {
            if (fArr != null) {
                m69035(iArr[0]).horizontalWeight = fArr[0];
            }
            m69035(iArr[0]).f69249 = i5;
            m69023(iArr[0], i6, i, i2, -1);
            for (int i8 = 1; i8 < iArr.length; i8++) {
                int i9 = iArr[i8];
                int i10 = i8 - 1;
                m69023(iArr[i8], i6, iArr[i10], i7, -1);
                m69023(iArr[i10], i7, iArr[i8], i6, -1);
                if (fArr != null) {
                    m69035(iArr[i8]).horizontalWeight = fArr[i8];
                }
            }
            m69023(iArr[iArr.length - 1], i7, i3, i4, -1);
        } else {
            throw new IllegalArgumentException(CryptoBox.decrypt("4744C5249D1A4B01B1B36D08C2AA7825E9E9E5E886071DEF73A643A14D0A6883D9FB7F3623250E23"));
        }
    }

    /* renamed from: ̗ */
    public void m69023(int i, int i2, int i3, int i4, int i5) {
        if (!this.f69117.containsKey(Integer.valueOf(i))) {
            this.f69117.put(Integer.valueOf(i), new C22833());
        }
        C22833 r8 = this.f69117.get(Integer.valueOf(i));
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    r8.f69279 = i3;
                    r8.f69278 = -1;
                } else if (i4 == 2) {
                    r8.f69278 = i3;
                    r8.f69279 = -1;
                } else {
                    throw new IllegalArgumentException(CryptoBox.decrypt("343C0CBF20E769EDEB61C55A74515CBB") + m68989(i4) + CryptoBox.decrypt("CFF26D0163FB273CEFC15AE758B35B16"));
                }
                r8.leftMargin = i5;
                return;
            case 2:
                if (i4 == 1) {
                    r8.f69281 = i3;
                    r8.f69247 = -1;
                } else if (i4 == 2) {
                    r8.f69247 = i3;
                    r8.f69281 = -1;
                } else {
                    throw new IllegalArgumentException(CryptoBox.decrypt("F3E2572A14B88C8279D0C8556B192ED3") + m68989(i4) + CryptoBox.decrypt("CFF26D0163FB273CEFC15AE758B35B16"));
                }
                r8.rightMargin = i5;
                return;
            case 3:
                if (i4 == 3) {
                    r8.f69267 = i3;
                    r8.f69277 = -1;
                    r8.f69276 = -1;
                } else if (i4 == 4) {
                    r8.f69277 = i3;
                    r8.f69267 = -1;
                    r8.f69276 = -1;
                } else {
                    throw new IllegalArgumentException(CryptoBox.decrypt("F3E2572A14B88C8279D0C8556B192ED3") + m68989(i4) + CryptoBox.decrypt("CFF26D0163FB273CEFC15AE758B35B16"));
                }
                r8.topMargin = i5;
                return;
            case 4:
                if (i4 == 4) {
                    r8.f69255 = i3;
                    r8.f69256 = -1;
                    r8.f69276 = -1;
                } else if (i4 == 3) {
                    r8.f69256 = i3;
                    r8.f69255 = -1;
                    r8.f69276 = -1;
                } else {
                    throw new IllegalArgumentException(CryptoBox.decrypt("F3E2572A14B88C8279D0C8556B192ED3") + m68989(i4) + CryptoBox.decrypt("CFF26D0163FB273CEFC15AE758B35B16"));
                }
                r8.bottomMargin = i5;
                return;
            case 5:
                if (i4 == 5) {
                    r8.f69276 = i3;
                    r8.f69255 = -1;
                    r8.f69256 = -1;
                    r8.f69267 = -1;
                    r8.f69277 = -1;
                    return;
                }
                throw new IllegalArgumentException(CryptoBox.decrypt("F3E2572A14B88C8279D0C8556B192ED3") + m68989(i4) + CryptoBox.decrypt("CFF26D0163FB273CEFC15AE758B35B16"));
            case 6:
                if (i4 == 6) {
                    r8.f69241 = i3;
                    r8.f69238 = -1;
                } else if (i4 == 7) {
                    r8.f69238 = i3;
                    r8.f69241 = -1;
                } else {
                    throw new IllegalArgumentException(CryptoBox.decrypt("F3E2572A14B88C8279D0C8556B192ED3") + m68989(i4) + CryptoBox.decrypt("CFF26D0163FB273CEFC15AE758B35B16"));
                }
                r8.f69266 = i5;
                return;
            case 7:
                if (i4 == 7) {
                    r8.f69254 = i3;
                    r8.f69232 = -1;
                } else if (i4 == 6) {
                    r8.f69232 = i3;
                    r8.f69254 = -1;
                } else {
                    throw new IllegalArgumentException(CryptoBox.decrypt("F3E2572A14B88C8279D0C8556B192ED3") + m68989(i4) + CryptoBox.decrypt("CFF26D0163FB273CEFC15AE758B35B16"));
                }
                r8.f69280 = i5;
                return;
            default:
                throw new IllegalArgumentException(m68989(i2) + CryptoBox.decrypt("5BDB8DFE23A62058") + m68989(i4) + CryptoBox.decrypt("E6F6509C2B0EE2D71EEAD77A68193F49"));
        }
    }

    /* renamed from: ̗ */
    public void m69024(int i, int i2, int i3, int i4) {
        if (!this.f69117.containsKey(Integer.valueOf(i))) {
            this.f69117.put(Integer.valueOf(i), new C22833());
        }
        C22833 r8 = this.f69117.get(Integer.valueOf(i));
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    r8.f69279 = i3;
                    r8.f69278 = -1;
                    return;
                } else if (i4 == 2) {
                    r8.f69278 = i3;
                    r8.f69279 = -1;
                    return;
                } else {
                    throw new IllegalArgumentException(CryptoBox.decrypt("A90439D6C8F61927B4811D7A9F456ADB") + m68989(i4) + CryptoBox.decrypt("CFF26D0163FB273CEFC15AE758B35B16"));
                }
            case 2:
                if (i4 == 1) {
                    r8.f69281 = i3;
                    r8.f69247 = -1;
                    return;
                } else if (i4 == 2) {
                    r8.f69247 = i3;
                    r8.f69281 = -1;
                    return;
                } else {
                    throw new IllegalArgumentException(CryptoBox.decrypt("F3E2572A14B88C8279D0C8556B192ED3") + m68989(i4) + CryptoBox.decrypt("CFF26D0163FB273CEFC15AE758B35B16"));
                }
            case 3:
                if (i4 == 3) {
                    r8.f69267 = i3;
                    r8.f69277 = -1;
                    r8.f69276 = -1;
                    return;
                } else if (i4 == 4) {
                    r8.f69277 = i3;
                    r8.f69267 = -1;
                    r8.f69276 = -1;
                    return;
                } else {
                    throw new IllegalArgumentException(CryptoBox.decrypt("F3E2572A14B88C8279D0C8556B192ED3") + m68989(i4) + CryptoBox.decrypt("CFF26D0163FB273CEFC15AE758B35B16"));
                }
            case 4:
                if (i4 == 4) {
                    r8.f69255 = i3;
                    r8.f69256 = -1;
                    r8.f69276 = -1;
                    return;
                } else if (i4 == 3) {
                    r8.f69256 = i3;
                    r8.f69255 = -1;
                    r8.f69276 = -1;
                    return;
                } else {
                    throw new IllegalArgumentException(CryptoBox.decrypt("F3E2572A14B88C8279D0C8556B192ED3") + m68989(i4) + CryptoBox.decrypt("CFF26D0163FB273CEFC15AE758B35B16"));
                }
            case 5:
                if (i4 == 5) {
                    r8.f69276 = i3;
                    r8.f69255 = -1;
                    r8.f69256 = -1;
                    r8.f69267 = -1;
                    r8.f69277 = -1;
                    return;
                }
                throw new IllegalArgumentException(CryptoBox.decrypt("F3E2572A14B88C8279D0C8556B192ED3") + m68989(i4) + CryptoBox.decrypt("CFF26D0163FB273CEFC15AE758B35B16"));
            case 6:
                if (i4 == 6) {
                    r8.f69241 = i3;
                    r8.f69238 = -1;
                    return;
                } else if (i4 == 7) {
                    r8.f69238 = i3;
                    r8.f69241 = -1;
                    return;
                } else {
                    throw new IllegalArgumentException(CryptoBox.decrypt("F3E2572A14B88C8279D0C8556B192ED3") + m68989(i4) + CryptoBox.decrypt("CFF26D0163FB273CEFC15AE758B35B16"));
                }
            case 7:
                if (i4 == 7) {
                    r8.f69254 = i3;
                    r8.f69232 = -1;
                    return;
                } else if (i4 == 6) {
                    r8.f69232 = i3;
                    r8.f69254 = -1;
                    return;
                } else {
                    throw new IllegalArgumentException(CryptoBox.decrypt("F3E2572A14B88C8279D0C8556B192ED3") + m68989(i4) + CryptoBox.decrypt("CFF26D0163FB273CEFC15AE758B35B16"));
                }
            default:
                throw new IllegalArgumentException(m68989(i2) + CryptoBox.decrypt("5BDB8DFE23A62058") + m68989(i4) + CryptoBox.decrypt("E6F6509C2B0EE2D71EEAD77A68193F49"));
        }
    }

    /* renamed from: ̗̗ */
    public void m69002(int i, int i2) {
        if (i2 == 0) {
            m69022(i, 0, 1, 0, 0, 2, 0, 0.5f);
        } else {
            m69022(i, i2, 2, 0, i2, 1, 0, 0.5f);
        }
    }

    /* renamed from: ̗̖ */
    public void m69007(int i, int i2) {
        if (i2 == 0) {
            m69022(i, 0, 6, 0, 0, 7, 0, 0.5f);
        } else {
            m69022(i, i2, 7, 0, i2, 6, 0, 0.5f);
        }
    }

    /* renamed from: ̖̙ */
    public void m69030(int i, int i2) {
        if (i2 == 0) {
            m69022(i, 0, 3, 0, 0, 4, 0, 0.5f);
        } else {
            m69022(i, i2, 4, 0, i2, 3, 0, 0.5f);
        }
    }

    public void clear(int i) {
        this.f69117.remove(Integer.valueOf(i));
    }

    public void clear(int i, int i2) {
        if (this.f69117.containsKey(Integer.valueOf(i))) {
            C22833 r3 = this.f69117.get(Integer.valueOf(i));
            switch (i2) {
                case 1:
                    r3.f69278 = -1;
                    r3.f69279 = -1;
                    r3.leftMargin = -1;
                    r3.f69240 = -1;
                    return;
                case 2:
                    r3.f69247 = -1;
                    r3.f69281 = -1;
                    r3.rightMargin = -1;
                    r3.f69245 = -1;
                    return;
                case 3:
                    r3.f69277 = -1;
                    r3.f69267 = -1;
                    r3.topMargin = -1;
                    r3.f69236 = -1;
                    return;
                case 4:
                    r3.f69256 = -1;
                    r3.f69255 = -1;
                    r3.bottomMargin = -1;
                    r3.f69251 = -1;
                    return;
                case 5:
                    r3.f69276 = -1;
                    return;
                case 6:
                    r3.f69238 = -1;
                    r3.f69241 = -1;
                    r3.f69266 = -1;
                    r3.f69239 = -1;
                    return;
                case 7:
                    r3.f69232 = -1;
                    r3.f69254 = -1;
                    r3.f69280 = -1;
                    r3.f69244 = -1;
                    return;
                default:
                    throw new IllegalArgumentException(CryptoBox.decrypt("0C24273578C83E8710B40E0B998E2C3B338FFE2FC0D86C1D"));
            }
        }
    }

    /* renamed from: ̗ */
    public void m69026(int i, int i2, int i3) {
        C22833 r1 = m69035(i);
        switch (i2) {
            case 1:
                r1.leftMargin = i3;
                return;
            case 2:
                r1.rightMargin = i3;
                return;
            case 3:
                r1.topMargin = i3;
                return;
            case 4:
                r1.bottomMargin = i3;
                return;
            case 5:
                throw new IllegalArgumentException(CryptoBox.decrypt("D0461F09D1DF44A2E366906CD97AED1D37AC87F831537EE68E31679E613CB32D00FF457B2BBC942F"));
            case 6:
                r1.f69266 = i3;
                return;
            case 7:
                r1.f69280 = i3;
                return;
            default:
                throw new IllegalArgumentException(CryptoBox.decrypt("0C24273578C83E8710B40E0B998E2C3B338FFE2FC0D86C1D"));
        }
    }

    /* renamed from: ̖ */
    public void m69041(int i, int i2, int i3) {
        C22833 r1 = m69035(i);
        switch (i2) {
            case 1:
                r1.f69240 = i3;
                return;
            case 2:
                r1.f69245 = i3;
                return;
            case 3:
                r1.f69236 = i3;
                return;
            case 4:
                r1.f69251 = i3;
                return;
            case 5:
                throw new IllegalArgumentException(CryptoBox.decrypt("D0461F09D1DF44A2E366906CD97AED1D37AC87F831537EE68E31679E613CB32D00FF457B2BBC942F"));
            case 6:
                r1.f69239 = i3;
                return;
            case 7:
                r1.f69244 = i3;
                return;
            default:
                throw new IllegalArgumentException(CryptoBox.decrypt("0C24273578C83E8710B40E0B998E2C3B338FFE2FC0D86C1D"));
        }
    }

    /* renamed from: ̗ */
    public void m69028(int i, float f) {
        m69035(i).f69235 = f;
    }

    /* renamed from: ̖ */
    public void m69043(int i, float f) {
        m69035(i).f69243 = f;
    }

    /* renamed from: ̗ */
    public void m69018(int i, String str) {
        m69035(i).f69234 = str;
    }

    /* renamed from: ̙̙ */
    public void m68987(int i, int i2) {
        m69035(i).visibility = i2;
    }

    /* renamed from: ̗̙ */
    public void m68997(int i, float f) {
        m69035(i).alpha = f;
    }

    /* renamed from: ̗̗ */
    public boolean m69004(int i) {
        return m69035(i).f69225;
    }

    /* renamed from: ̗ */
    public void m69017(int i, boolean z) {
        m69035(i).f69225 = z;
    }

    /* renamed from: ̗̗ */
    public void m69003(int i, float f) {
        m69035(i).f69265 = f;
        m69035(i).f69225 = true;
    }

    /* renamed from: ̗̖ */
    public void m69008(int i, float f) {
        m69035(i).f69222 = f;
    }

    /* renamed from: ̖̙ */
    public void m69031(int i, float f) {
        m69035(i).f69227 = f;
    }

    /* renamed from: ̙̙ */
    public void m68988(int i, float f) {
        m69035(i).f69221 = f;
    }

    /* renamed from: ̖̗ */
    public void m69034(int i, float f) {
        m69035(i).f69220 = f;
    }

    /* renamed from: ̙̗ */
    public void m68991(int i, float f) {
        m69035(i).f69224 = f;
    }

    /* renamed from: ̙̖ */
    public void m68993(int i, float f) {
        m69035(i).f69223 = f;
    }

    /* renamed from: ̖̖ */
    public void m69037(int i, float f) {
        m69035(i).f69226 = f;
    }

    /* renamed from: ̗ */
    public void m69027(int i, float f, float f2) {
        C22833 r1 = m69035(i);
        r1.f69226 = f2;
        r1.f69223 = f;
    }

    /* renamed from: ̗̙̙  reason: not valid java name and contains not printable characters */
    public void m73247(int i, float f) {
        m69035(i).f69271 = f;
    }

    /* renamed from: ̗̙̗  reason: not valid java name and contains not printable characters */
    public void m73245(int i, float f) {
        m69035(i).f69258 = f;
    }

    /* renamed from: ̖ */
    public void m69042(int i, float f, float f2) {
        C22833 r1 = m69035(i);
        r1.f69271 = f;
        r1.f69258 = f2;
    }

    /* renamed from: ̗̖̙  reason: not valid java name and contains not printable characters */
    public void m73235(int i, float f) {
        m69035(i).f69231 = f;
    }

    /* renamed from: ̖̗ */
    public void m69033(int i, int i2) {
        m69035(i).f69269 = i2;
    }

    /* renamed from: ̖̖ */
    public void m69036(int i, int i2) {
        m69035(i).f69217 = i2;
    }

    /* renamed from: ̗ */
    public void m69025(int i, int i2, int i3, float f) {
        C22833 r1 = m69035(i);
        r1.f69272 = i2;
        r1.f69242 = i3;
        r1.f69246 = f;
    }

    /* renamed from: ̙̗ */
    public void m68990(int i, int i2) {
        m69035(i).f69264 = i2;
    }

    /* renamed from: ̙̖ */
    public void m68992(int i, int i2) {
        m69035(i).f69270 = i2;
    }

    /* renamed from: ̗̙̙  reason: not valid java name and contains not printable characters */
    public void m73248(int i, int i2) {
        m69035(i).f69259 = i2;
    }

    /* renamed from: ̗̖̙  reason: not valid java name and contains not printable characters */
    public void m73236(int i, int i2) {
        m69035(i).f69263 = i2;
    }

    /* renamed from: ̗̙̖  reason: not valid java name and contains not printable characters */
    public void m73243(int i, float f) {
        m69035(i).f69229 = f;
    }

    /* renamed from: ̗̗̙  reason: not valid java name and contains not printable characters */
    public void m73241(int i, float f) {
        m69035(i).f69275 = f;
    }

    /* renamed from: ̗̖̗  reason: not valid java name and contains not printable characters */
    public void m73234(int i, int i2) {
        m69035(i).f69260 = i2;
    }

    /* renamed from: ̗̖̖  reason: not valid java name and contains not printable characters */
    public void m73232(int i, int i2) {
        m69035(i).f69261 = i2;
    }

    /* renamed from: ̗̗̗  reason: not valid java name and contains not printable characters */
    public void m73239(int i, float f) {
        m69035(i).horizontalWeight = f;
    }

    /* renamed from: ̗̖̗  reason: not valid java name and contains not printable characters */
    public void m73233(int i, float f) {
        m69035(i).verticalWeight = f;
    }

    /* renamed from: ̗̗̙  reason: not valid java name and contains not printable characters */
    public void m73242(int i, int i2) {
        m69035(i).f69249 = i2;
    }

    /* renamed from: ̗̗̗  reason: not valid java name and contains not printable characters */
    public void m73240(int i, int i2) {
        m69035(i).f69248 = i2;
    }

    /* renamed from: ̗̙ */
    public void m68996(int i, int i2, int i3) {
        m69023(i, 1, i2, i2 == 0 ? 1 : 2, 0);
        m69023(i, 2, i3, i3 == 0 ? 2 : 1, 0);
        if (i2 != 0) {
            m69023(i2, 2, i, 1, 0);
        }
        if (i3 != 0) {
            m69023(i3, 1, i, 2, 0);
        }
    }

    /* renamed from: ̗̗ */
    public void m69001(int i, int i2, int i3) {
        m69023(i, 6, i2, i2 == 0 ? 6 : 7, 0);
        m69023(i, 7, i3, i3 == 0 ? 7 : 6, 0);
        if (i2 != 0) {
            m69023(i2, 7, i, 6, 0);
        }
        if (i3 != 0) {
            m69023(i3, 6, i, 7, 0);
        }
    }

    /* renamed from: ̗̖ */
    public void m69006(int i, int i2, int i3) {
        m69023(i, 3, i2, i2 == 0 ? 3 : 4, 0);
        m69023(i, 4, i3, i3 == 0 ? 4 : 3, 0);
        if (i2 != 0) {
            m69023(i2, 4, i, 3, 0);
        }
        if (i2 != 0) {
            m69023(i3, 3, i, 4, 0);
        }
    }

    /* renamed from: ̗̖ */
    public void m69009(int i) {
        if (this.f69117.containsKey(Integer.valueOf(i))) {
            C22833 r0 = this.f69117.get(Integer.valueOf(i));
            int i2 = r0.f69277;
            int i3 = r0.f69256;
            if (!(i2 == -1 && i3 == -1)) {
                if (i2 != -1 && i3 != -1) {
                    m69023(i2, 4, i3, 3, 0);
                    m69023(i3, 3, i2, 4, 0);
                } else if (!(i2 == -1 && i3 == -1)) {
                    if (r0.f69255 != -1) {
                        m69023(i2, 4, r0.f69255, 4, 0);
                    } else if (r0.f69267 != -1) {
                        m69023(i3, 3, r0.f69267, 3, 0);
                    }
                }
            }
        }
        clear(i, 3);
        clear(i, 4);
    }

    /* renamed from: ̖̙ */
    public void m69032(int i) {
        if (this.f69117.containsKey(Integer.valueOf(i))) {
            C22833 r0 = this.f69117.get(Integer.valueOf(i));
            int i2 = r0.f69278;
            int i3 = r0.f69281;
            if (i2 == -1 && i3 == -1) {
                int i4 = r0.f69238;
                int i5 = r0.f69232;
                if (!(i4 == -1 && i5 == -1)) {
                    if (i4 != -1 && i5 != -1) {
                        m69023(i4, 7, i5, 6, 0);
                        m69023(i5, 6, i2, 7, 0);
                    } else if (!(i2 == -1 && i5 == -1)) {
                        if (r0.f69247 != -1) {
                            m69023(i2, 7, r0.f69247, 7, 0);
                        } else if (r0.f69279 != -1) {
                            m69023(i5, 6, r0.f69279, 6, 0);
                        }
                    }
                }
                clear(i, 6);
                clear(i, 7);
                return;
            }
            if (i2 != -1 && i3 != -1) {
                m69023(i2, 2, i3, 1, 0);
                m69023(i3, 1, i2, 2, 0);
            } else if (!(i2 == -1 && i3 == -1)) {
                if (r0.f69247 != -1) {
                    m69023(i2, 2, r0.f69247, 2, 0);
                } else if (r0.f69279 != -1) {
                    m69023(i3, 1, r0.f69279, 1, 0);
                }
            }
            clear(i, 1);
            clear(i, 2);
        }
    }

    /* renamed from: ̗̗̖  reason: not valid java name and contains not printable characters */
    public void m73238(int i, int i2) {
        C22833 r2 = m69035(i);
        r2.f69218 = true;
        r2.orientation = i2;
    }

    /* renamed from: ̗ */
    public void m69019(int i, int i2, int... iArr) {
        C22833 r2 = m69035(i);
        r2.f69262 = 1;
        r2.f69274 = i2;
        r2.f69218 = false;
        r2.f69273 = iArr;
    }

    /* renamed from: ̗̙̗  reason: not valid java name and contains not printable characters */
    public void m73246(int i, int i2) {
        m69035(i).f69268 = i2;
        m69035(i).f69257 = -1;
        m69035(i).f69252 = -1.0f;
    }

    /* renamed from: ̗̙̖  reason: not valid java name and contains not printable characters */
    public void m73244(int i, int i2) {
        m69035(i).f69257 = i2;
        m69035(i).f69268 = -1;
        m69035(i).f69252 = -1.0f;
    }

    /* renamed from: ̗̗̖  reason: not valid java name and contains not printable characters */
    public void m73237(int i, float f) {
        m69035(i).f69252 = f;
        m69035(i).f69257 = -1;
        m69035(i).f69268 = -1;
    }

    /* renamed from: ̖̗ */
    private C22833 m69035(int i) {
        if (!this.f69117.containsKey(Integer.valueOf(i))) {
            this.f69117.put(Integer.valueOf(i), new C22833());
        }
        return this.f69117.get(Integer.valueOf(i));
    }

    /* renamed from: ̖ */
    public void m69038(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType != 0) {
                    switch (eventType) {
                        case 2:
                            String name = xml.getName();
                            C22833 r2 = m69015(context, Xml.asAttributeSet(xml));
                            if (name.equalsIgnoreCase(CryptoBox.decrypt("22005E22AE37F812F4B9DA9D8F1A8414"))) {
                                r2.f69218 = true;
                            }
                            this.f69117.put(Integer.valueOf(r2.f69230), r2);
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

    /* renamed from: ̗ */
    private static int m69014(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* renamed from: ̗ */
    private C22833 m69015(Context context, AttributeSet attributeSet) {
        C22833 r0 = new C22833();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C22842.ConstraintSet);
        m69010(r0, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return r0;
    }

    /* renamed from: ̗ */
    private void m69010(C22833 r7, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            int i2 = f69070.get(index);
            switch (i2) {
                case 1:
                    r7.f69276 = m69014(typedArray, index, r7.f69276);
                    break;
                case 2:
                    r7.bottomMargin = typedArray.getDimensionPixelSize(index, r7.bottomMargin);
                    break;
                case 3:
                    r7.f69255 = m69014(typedArray, index, r7.f69255);
                    break;
                case 4:
                    r7.f69256 = m69014(typedArray, index, r7.f69256);
                    break;
                case 5:
                    r7.f69234 = typedArray.getString(index);
                    break;
                case 6:
                    r7.f69253 = typedArray.getDimensionPixelOffset(index, r7.f69253);
                    break;
                case 7:
                    r7.f69233 = typedArray.getDimensionPixelOffset(index, r7.f69233);
                    break;
                case 8:
                    r7.f69280 = typedArray.getDimensionPixelSize(index, r7.f69280);
                    break;
                case 9:
                    r7.f69254 = m69014(typedArray, index, r7.f69254);
                    break;
                case 10:
                    r7.f69232 = m69014(typedArray, index, r7.f69232);
                    break;
                case 11:
                    r7.f69251 = typedArray.getDimensionPixelSize(index, r7.f69251);
                    break;
                case 12:
                    r7.f69244 = typedArray.getDimensionPixelSize(index, r7.f69244);
                    break;
                case 13:
                    r7.f69240 = typedArray.getDimensionPixelSize(index, r7.f69240);
                    break;
                case 14:
                    r7.f69245 = typedArray.getDimensionPixelSize(index, r7.f69245);
                    break;
                case 15:
                    r7.f69239 = typedArray.getDimensionPixelSize(index, r7.f69239);
                    break;
                case 16:
                    r7.f69236 = typedArray.getDimensionPixelSize(index, r7.f69236);
                    break;
                case 17:
                    r7.f69268 = typedArray.getDimensionPixelOffset(index, r7.f69268);
                    break;
                case 18:
                    r7.f69257 = typedArray.getDimensionPixelOffset(index, r7.f69257);
                    break;
                case 19:
                    r7.f69252 = typedArray.getFloat(index, r7.f69252);
                    break;
                case 20:
                    r7.f69235 = typedArray.getFloat(index, r7.f69235);
                    break;
                case 21:
                    r7.f69269 = typedArray.getLayoutDimension(index, r7.f69269);
                    break;
                case 22:
                    r7.visibility = typedArray.getInt(index, r7.visibility);
                    r7.visibility = f69050[r7.visibility];
                    break;
                case 23:
                    r7.f69217 = typedArray.getLayoutDimension(index, r7.f69217);
                    break;
                case 24:
                    r7.leftMargin = typedArray.getDimensionPixelSize(index, r7.leftMargin);
                    break;
                case 25:
                    r7.f69279 = m69014(typedArray, index, r7.f69279);
                    break;
                case 26:
                    r7.f69278 = m69014(typedArray, index, r7.f69278);
                    break;
                case 27:
                    r7.orientation = typedArray.getInt(index, r7.orientation);
                    break;
                case 28:
                    r7.rightMargin = typedArray.getDimensionPixelSize(index, r7.rightMargin);
                    break;
                case 29:
                    r7.f69281 = m69014(typedArray, index, r7.f69281);
                    break;
                case 30:
                    r7.f69247 = m69014(typedArray, index, r7.f69247);
                    break;
                case 31:
                    r7.f69266 = typedArray.getDimensionPixelSize(index, r7.f69266);
                    break;
                case 32:
                    r7.f69238 = m69014(typedArray, index, r7.f69238);
                    break;
                case 33:
                    r7.f69241 = m69014(typedArray, index, r7.f69241);
                    break;
                case 34:
                    r7.topMargin = typedArray.getDimensionPixelSize(index, r7.topMargin);
                    break;
                case 35:
                    r7.f69277 = m69014(typedArray, index, r7.f69277);
                    break;
                case 36:
                    r7.f69267 = m69014(typedArray, index, r7.f69267);
                    break;
                case 37:
                    r7.f69243 = typedArray.getFloat(index, r7.f69243);
                    break;
                case 38:
                    r7.f69230 = typedArray.getResourceId(index, r7.f69230);
                    break;
                case 39:
                    r7.horizontalWeight = typedArray.getFloat(index, r7.horizontalWeight);
                    break;
                case 40:
                    r7.verticalWeight = typedArray.getFloat(index, r7.verticalWeight);
                    break;
                case 41:
                    r7.f69249 = typedArray.getInt(index, r7.f69249);
                    break;
                case 42:
                    r7.f69248 = typedArray.getInt(index, r7.f69248);
                    break;
                case 43:
                    r7.alpha = typedArray.getFloat(index, r7.alpha);
                    break;
                case 44:
                    r7.f69225 = true;
                    r7.f69265 = typedArray.getDimension(index, r7.f69265);
                    break;
                case 45:
                    r7.f69227 = typedArray.getFloat(index, r7.f69227);
                    break;
                case 46:
                    r7.f69221 = typedArray.getFloat(index, r7.f69221);
                    break;
                case 47:
                    r7.f69220 = typedArray.getFloat(index, r7.f69220);
                    break;
                case 48:
                    r7.f69224 = typedArray.getFloat(index, r7.f69224);
                    break;
                case 49:
                    r7.f69223 = typedArray.getFloat(index, r7.f69223);
                    break;
                case 50:
                    r7.f69226 = typedArray.getFloat(index, r7.f69226);
                    break;
                case 51:
                    r7.f69271 = typedArray.getDimension(index, r7.f69271);
                    break;
                case 52:
                    r7.f69258 = typedArray.getDimension(index, r7.f69258);
                    break;
                case 53:
                    r7.f69231 = typedArray.getDimension(index, r7.f69231);
                    break;
                default:
                    switch (i2) {
                        case 60:
                            r7.f69222 = typedArray.getFloat(index, r7.f69222);
                            continue;
                        case 61:
                            r7.f69272 = m69014(typedArray, index, r7.f69272);
                            continue;
                        case 62:
                            r7.f69242 = typedArray.getDimensionPixelSize(index, r7.f69242);
                            continue;
                        case 63:
                            r7.f69246 = typedArray.getFloat(index, r7.f69246);
                            continue;
                        default:
                            switch (i2) {
                                case 69:
                                    r7.f69229 = typedArray.getFloat(index, 1.0f);
                                    continue;
                                case 70:
                                    r7.f69275 = typedArray.getFloat(index, 1.0f);
                                    continue;
                                case 71:
                                    Log.e(CryptoBox.decrypt("A4891A7C6443D8F152A076945550ACA3"), CryptoBox.decrypt("CDB003816AB094EC27CCAAACCC1B8275163FC32F5F2A0296"));
                                    continue;
                                case 72:
                                    r7.f69274 = typedArray.getInt(index, r7.f69274);
                                    continue;
                                case 73:
                                    r7.f69219 = typedArray.getString(index);
                                    continue;
                                case 74:
                                    r7.f69228 = typedArray.getBoolean(index, r7.f69228);
                                    continue;
                                case 75:
                                    String decrypt = CryptoBox.decrypt("A4891A7C6443D8F152A076945550ACA3");
                                    Log.w(decrypt, CryptoBox.decrypt("D7614B536FFCD44135CD00872D27DFA1DB02B16C2E961174") + Integer.toHexString(index) + CryptoBox.decrypt("6238DF771635B862") + f69070.get(index));
                                    continue;
                                default:
                                    String decrypt2 = CryptoBox.decrypt("A4891A7C6443D8F152A076945550ACA3");
                                    Log.w(decrypt2, CryptoBox.decrypt("21A6F323B289DBFF1DA32995409655F019916AAF45143FD4") + Integer.toHexString(index) + CryptoBox.decrypt("6238DF771635B862") + f69070.get(index));
                                    continue;
                                    continue;
                            }
                    }
            }
        }
    }

    /* renamed from: ̗ */
    private int[] m69012(View view, String str) {
        int i;
        Object obj;
        String[] split = str.split(CryptoBox.decrypt("070250D9A74ACCE8"));
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i2 = 0;
        for (String str2 : split) {
            String trim = str2.trim();
            try {
                i = C22846.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = context.getResources().getIdentifier(trim, CryptoBox.decrypt("2F0A0BCC6FB35D89"), context.getPackageName());
            }
            if (i == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (obj = ((ConstraintLayout) view.getParent()).̗(0, trim)) != null && (obj instanceof Integer)) {
                i = ((Integer) obj).intValue();
            }
            i2++;
            iArr[i2] = i;
        }
        return i2 != split.length ? Arrays.copyOf(iArr, i2) : iArr;
    }
}
