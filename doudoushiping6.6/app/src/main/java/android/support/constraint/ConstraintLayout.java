package android.support.constraint;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.support.constraint.solver.C0277f;
import android.support.constraint.solver.widgets.C0289e;
import android.support.constraint.solver.widgets.C0290f;
import android.support.constraint.solver.widgets.ConstraintAnchor;
import android.support.constraint.solver.widgets.ConstraintWidget;
import android.support.p019v4.internal.view.SupportMenu;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: a */
    static final boolean f246a = false;

    /* renamed from: b */
    public static final String f247b = "ConstraintLayout-1.1.2";

    /* renamed from: i */
    public static final int f248i = 0;

    /* renamed from: j */
    private static final String f249j = "ConstraintLayout";

    /* renamed from: k */
    private static final boolean f250k = true;

    /* renamed from: l */
    private static final boolean f251l = false;

    /* renamed from: z */
    private C0277f f271z;

    /* renamed from: c */
    SparseArray<View> f252c = new SparseArray<>();

    /* renamed from: m */
    private ArrayList<ConstraintHelper> f258m = new ArrayList<>(4);

    /* renamed from: n */
    private final ArrayList<ConstraintWidget> f259n = new ArrayList<>(100);

    /* renamed from: d */
    C0289e f253d = new C0289e();

    /* renamed from: o */
    private int f260o = 0;

    /* renamed from: p */
    private int f261p = 0;

    /* renamed from: q */
    private int f262q = Integer.MAX_VALUE;

    /* renamed from: r */
    private int f263r = Integer.MAX_VALUE;

    /* renamed from: s */
    private boolean f264s = true;

    /* renamed from: t */
    private int f265t = 3;

    /* renamed from: u */
    private C0267b f266u = null;

    /* renamed from: v */
    private int f267v = -1;

    /* renamed from: w */
    private HashMap<String, Integer> f268w = new HashMap<>();

    /* renamed from: x */
    private int f269x = -1;

    /* renamed from: y */
    private int f270y = -1;

    /* renamed from: e */
    int f254e = -1;

    /* renamed from: f */
    int f255f = -1;

    /* renamed from: g */
    int f256g = 0;

    /* renamed from: h */
    int f257h = 0;

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public void setDesignInformation(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f268w == null) {
                this.f268w = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.f268w.put(str, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    /* renamed from: a */
    public Object m72196a(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> hashMap = this.f268w;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.f268w.get(str);
    }

    public ConstraintLayout(Context context) {
        super(context);
        m72188b((AttributeSet) null);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m72188b(attributeSet);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m72188b(attributeSet);
    }

    @Override // android.view.View
    public void setId(int i) {
        this.f252c.remove(getId());
        super.setId(i);
        this.f252c.put(getId(), this);
    }

    /* renamed from: b */
    private void m72188b(AttributeSet attributeSet) {
        this.f253d.m71895a(this);
        this.f252c.put(getId(), this);
        this.f266u = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0264R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0264R.styleable.ConstraintLayout_Layout_android_minWidth) {
                    this.f260o = obtainStyledAttributes.getDimensionPixelOffset(index, this.f260o);
                } else if (index == C0264R.styleable.ConstraintLayout_Layout_android_minHeight) {
                    this.f261p = obtainStyledAttributes.getDimensionPixelOffset(index, this.f261p);
                } else if (index == C0264R.styleable.ConstraintLayout_Layout_android_maxWidth) {
                    this.f262q = obtainStyledAttributes.getDimensionPixelOffset(index, this.f262q);
                } else if (index == C0264R.styleable.ConstraintLayout_Layout_android_maxHeight) {
                    this.f263r = obtainStyledAttributes.getDimensionPixelOffset(index, this.f263r);
                } else if (index == C0264R.styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.f265t = obtainStyledAttributes.getInt(index, this.f265t);
                } else if (index == C0264R.styleable.ConstraintLayout_Layout_constraintSet) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        this.f266u = new C0267b();
                        this.f266u.m72145b(getContext(), resourceId);
                    } catch (Resources.NotFoundException unused) {
                        this.f266u = null;
                    }
                    this.f267v = resourceId;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f253d.m71780A(this.f265t);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (Build.VERSION.SDK_INT < 14) {
            onViewAdded(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
        if (Build.VERSION.SDK_INT < 14) {
            onViewRemoved(view);
        }
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewAdded(view);
        }
        ConstraintWidget a = m72193a(view);
        if ((view instanceof Guideline) && !(a instanceof C0290f)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.f319aD = new C0290f();
            layoutParams.f337aq = true;
            ((C0290f) layoutParams.f319aD).m71754a(layoutParams.f331ak);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.m72202a();
            ((LayoutParams) view.getLayoutParams()).f338ar = true;
            if (!this.f258m.contains(constraintHelper)) {
                this.f258m.add(constraintHelper);
            }
        }
        this.f252c.put(view.getId(), view);
        this.f264s = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewRemoved(view);
        }
        this.f252c.remove(view.getId());
        ConstraintWidget a = m72193a(view);
        this.f253d.m71681g(a);
        this.f258m.remove(view);
        this.f259n.remove(a);
        this.f264s = true;
    }

    public void setMinWidth(int i) {
        if (i != this.f260o) {
            this.f260o = i;
            requestLayout();
        }
    }

    public void setMinHeight(int i) {
        if (i != this.f261p) {
            this.f261p = i;
            requestLayout();
        }
    }

    public int getMinWidth() {
        return this.f260o;
    }

    public int getMinHeight() {
        return this.f261p;
    }

    public void setMaxWidth(int i) {
        if (i != this.f262q) {
            this.f262q = i;
            requestLayout();
        }
    }

    public void setMaxHeight(int i) {
        if (i != this.f263r) {
            this.f263r = i;
            requestLayout();
        }
    }

    public int getMaxWidth() {
        return this.f262q;
    }

    public int getMaxHeight() {
        return this.f263r;
    }

    /* renamed from: b */
    private void m72191b() {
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
            this.f259n.clear();
            m72187c();
        }
    }

    /* renamed from: c */
    private void m72187c() {
        int i;
        int i2;
        int i3;
        float f;
        int i4;
        ConstraintWidget b;
        ConstraintWidget b2;
        ConstraintWidget b3;
        ConstraintWidget b4;
        int i5;
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        boolean z = false;
        if (isInEditMode) {
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    m72190b(childAt.getId()).m71858c(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            ConstraintWidget a = m72193a(getChildAt(i7));
            if (a != null) {
                a.mo71680s();
            }
        }
        if (this.f267v != -1) {
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt2 = getChildAt(i8);
                if (childAt2.getId() == this.f267v && (childAt2 instanceof Constraints)) {
                    this.f266u = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        C0267b bVar = this.f266u;
        if (bVar != null) {
            bVar.m72137c(this);
        }
        this.f253d.m71686aO();
        int size = this.f258m.size();
        if (size > 0) {
            for (int i9 = 0; i9 < size; i9++) {
                this.f258m.get(i9).mo72179a(this);
            }
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt3 = getChildAt(i10);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).m72176a(this);
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt4 = getChildAt(i11);
            ConstraintWidget a2 = m72193a(childAt4);
            if (a2 != null) {
                LayoutParams layoutParams = (LayoutParams) childAt4.getLayoutParams();
                layoutParams.m72183b();
                if (layoutParams.f320aE) {
                    layoutParams.f320aE = z;
                } else if (isInEditMode) {
                    try {
                        String resourceName2 = getResources().getResourceName(childAt4.getId());
                        Object valueOf = Integer.valueOf(childAt4.getId());
                        int i12 = z ? 1 : 0;
                        int i13 = z ? 1 : 0;
                        int i14 = z ? 1 : 0;
                        int i15 = z ? 1 : 0;
                        int i16 = z ? 1 : 0;
                        int i17 = z ? 1 : 0;
                        setDesignInformation(i12, resourceName2, valueOf);
                        m72190b(childAt4.getId()).m71858c(resourceName2.substring(resourceName2.indexOf("id/") + 3));
                    } catch (Resources.NotFoundException unused2) {
                    }
                }
                a2.m71846i(childAt4.getVisibility());
                if (layoutParams.f339as) {
                    a2.m71846i(8);
                }
                a2.m71895a(childAt4);
                this.f253d.m71682f(a2);
                if (!layoutParams.f335ao || !layoutParams.f334an) {
                    this.f259n.add(a2);
                }
                if (layoutParams.f337aq) {
                    C0290f fVar = (C0290f) a2;
                    int i18 = layoutParams.f316aA;
                    int i19 = layoutParams.f317aB;
                    float f2 = layoutParams.f318aC;
                    if (Build.VERSION.SDK_INT < 17) {
                        i18 = layoutParams.f347s;
                        i19 = layoutParams.f348t;
                        f2 = layoutParams.f349u;
                    }
                    if (f2 != -1.0f) {
                        fVar.m71741e(f2);
                    } else if (i18 != -1) {
                        fVar.m71740e(i18);
                    } else if (i19 != -1) {
                        fVar.m71738f(i19);
                    }
                } else if (layoutParams.f350v != -1 || layoutParams.f351w != -1 || layoutParams.f352x != -1 || layoutParams.f353y != -1 || layoutParams.f298I != -1 || layoutParams.f297H != -1 || layoutParams.f299J != -1 || layoutParams.f300K != -1 || layoutParams.f354z != -1 || layoutParams.f290A != -1 || layoutParams.f291B != -1 || layoutParams.f292C != -1 || layoutParams.f293D != -1 || layoutParams.f329ai != -1 || layoutParams.f330aj != -1 || layoutParams.f294E != -1 || layoutParams.width == -1 || layoutParams.height == -1) {
                    int i20 = layoutParams.f340at;
                    int i21 = layoutParams.f341au;
                    int i22 = layoutParams.f342av;
                    int i23 = layoutParams.f343aw;
                    int i24 = layoutParams.f344ax;
                    int i25 = layoutParams.f345ay;
                    float f3 = layoutParams.f346az;
                    if (Build.VERSION.SDK_INT < 17) {
                        int i26 = layoutParams.f350v;
                        int i27 = layoutParams.f351w;
                        i22 = layoutParams.f352x;
                        i23 = layoutParams.f353y;
                        int i28 = layoutParams.f301L;
                        int i29 = layoutParams.f303N;
                        f3 = layoutParams.f307R;
                        if (i26 == -1 && i27 == -1) {
                            if (layoutParams.f298I != -1) {
                                i26 = layoutParams.f298I;
                            } else if (layoutParams.f297H != -1) {
                                i27 = layoutParams.f297H;
                            }
                        }
                        i3 = i27;
                        i20 = i26;
                        if (i22 == -1 && i23 == -1) {
                            if (layoutParams.f299J != -1) {
                                i22 = layoutParams.f299J;
                            } else if (layoutParams.f300K != -1) {
                                i23 = layoutParams.f300K;
                            }
                        }
                        i2 = i28;
                        i = i29;
                    } else {
                        i3 = i21;
                        i = i25;
                        i2 = i24;
                    }
                    int i30 = i23;
                    float f4 = f3;
                    int i31 = i22;
                    if (layoutParams.f294E != -1) {
                        ConstraintWidget b5 = m72190b(layoutParams.f294E);
                        if (b5 != null) {
                            a2.m71896a(b5, layoutParams.f296G, layoutParams.f295F);
                        }
                    } else {
                        if (i20 != -1) {
                            ConstraintWidget b6 = m72190b(i20);
                            if (b6 != null) {
                                f = f4;
                                i5 = i30;
                                a2.m71905a(ConstraintAnchor.Type.LEFT, b6, ConstraintAnchor.Type.LEFT, layoutParams.leftMargin, i2);
                            } else {
                                f = f4;
                                i5 = i30;
                            }
                            i4 = i5;
                        } else {
                            f = f4;
                            i4 = i30;
                            if (!(i3 == -1 || (b4 = m72190b(i3)) == null)) {
                                a2.m71905a(ConstraintAnchor.Type.LEFT, b4, ConstraintAnchor.Type.RIGHT, layoutParams.leftMargin, i2);
                            }
                        }
                        if (i31 != -1) {
                            ConstraintWidget b7 = m72190b(i31);
                            if (b7 != null) {
                                a2.m71905a(ConstraintAnchor.Type.RIGHT, b7, ConstraintAnchor.Type.LEFT, layoutParams.rightMargin, i);
                            }
                        } else if (!(i4 == -1 || (b3 = m72190b(i4)) == null)) {
                            a2.m71905a(ConstraintAnchor.Type.RIGHT, b3, ConstraintAnchor.Type.RIGHT, layoutParams.rightMargin, i);
                        }
                        if (layoutParams.f354z != -1) {
                            ConstraintWidget b8 = m72190b(layoutParams.f354z);
                            if (b8 != null) {
                                a2.m71905a(ConstraintAnchor.Type.TOP, b8, ConstraintAnchor.Type.TOP, layoutParams.topMargin, layoutParams.f302M);
                            }
                        } else if (!(layoutParams.f290A == -1 || (b2 = m72190b(layoutParams.f290A)) == null)) {
                            a2.m71905a(ConstraintAnchor.Type.TOP, b2, ConstraintAnchor.Type.BOTTOM, layoutParams.topMargin, layoutParams.f302M);
                        }
                        if (layoutParams.f291B != -1) {
                            ConstraintWidget b9 = m72190b(layoutParams.f291B);
                            if (b9 != null) {
                                a2.m71905a(ConstraintAnchor.Type.BOTTOM, b9, ConstraintAnchor.Type.TOP, layoutParams.bottomMargin, layoutParams.f304O);
                            }
                        } else if (!(layoutParams.f292C == -1 || (b = m72190b(layoutParams.f292C)) == null)) {
                            a2.m71905a(ConstraintAnchor.Type.BOTTOM, b, ConstraintAnchor.Type.BOTTOM, layoutParams.bottomMargin, layoutParams.f304O);
                        }
                        if (layoutParams.f293D != -1) {
                            View view = this.f252c.get(layoutParams.f293D);
                            ConstraintWidget b10 = m72190b(layoutParams.f293D);
                            if (!(b10 == null || view == null || !(view.getLayoutParams() instanceof LayoutParams))) {
                                layoutParams.f336ap = true;
                                ((LayoutParams) view.getLayoutParams()).f336ap = true;
                                a2.mo71752a(ConstraintAnchor.Type.BASELINE).m71963a(b10.mo71752a(ConstraintAnchor.Type.BASELINE), 0, -1, ConstraintAnchor.Strength.STRONG, 0, true);
                                a2.mo71752a(ConstraintAnchor.Type.TOP).m71946j();
                                a2.mo71752a(ConstraintAnchor.Type.BOTTOM).m71946j();
                            }
                        }
                        float f5 = f;
                        if (f5 >= 0.0f && f5 != 0.5f) {
                            a2.m71913a(f5);
                        }
                        if (layoutParams.f308S >= 0.0f && layoutParams.f308S != 0.5f) {
                            a2.m71868b(layoutParams.f308S);
                        }
                    }
                    if (isInEditMode && !(layoutParams.f329ai == -1 && layoutParams.f330aj == -1)) {
                        a2.m71867b(layoutParams.f329ai, layoutParams.f330aj);
                    }
                    if (layoutParams.f334an) {
                        a2.m71898a(ConstraintWidget.DimensionBehaviour.FIXED);
                        a2.m71837p(layoutParams.width);
                    } else if (layoutParams.width == -1) {
                        a2.m71898a(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
                        a2.mo71752a(ConstraintAnchor.Type.LEFT).f709g = layoutParams.leftMargin;
                        a2.mo71752a(ConstraintAnchor.Type.RIGHT).f709g = layoutParams.rightMargin;
                    } else {
                        a2.m71898a(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                        a2.m71837p(0);
                    }
                    if (layoutParams.f335ao) {
                        z = false;
                        a2.m71865b(ConstraintWidget.DimensionBehaviour.FIXED);
                        a2.m71835q(layoutParams.height);
                    } else if (layoutParams.height == -1) {
                        a2.m71865b(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
                        a2.mo71752a(ConstraintAnchor.Type.TOP).f709g = layoutParams.topMargin;
                        a2.mo71752a(ConstraintAnchor.Type.BOTTOM).f709g = layoutParams.bottomMargin;
                        z = false;
                    } else {
                        a2.m71865b(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                        z = false;
                        a2.m71835q(0);
                    }
                    if (layoutParams.f309T != null) {
                        a2.m71854d(layoutParams.f309T);
                    }
                    a2.m71861c(layoutParams.f312W);
                    a2.m71856d(layoutParams.f313X);
                    a2.m71822x(layoutParams.f314Y);
                    a2.m71820y(layoutParams.f315Z);
                    a2.m71911a(layoutParams.f321aa, layoutParams.f323ac, layoutParams.f325ae, layoutParams.f327ag);
                    a2.m71866b(layoutParams.f322ab, layoutParams.f324ad, layoutParams.f326af, layoutParams.f328ah);
                }
            }
        }
    }

    /* renamed from: b */
    private final ConstraintWidget m72190b(int i) {
        if (i == 0) {
            return this.f253d;
        }
        View view = this.f252c.get(i);
        if (view == this) {
            return this.f253d;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f319aD;
    }

    /* renamed from: a */
    public final ConstraintWidget m72193a(View view) {
        if (view == this) {
            return this.f253d;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f319aD;
    }

    /* renamed from: a */
    private void m72197a(int i, int i2) {
        boolean z;
        boolean z2;
        int baseline;
        int i3;
        int i4;
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                ConstraintWidget constraintWidget = layoutParams.f319aD;
                if (!layoutParams.f337aq && !layoutParams.f338ar) {
                    constraintWidget.m71846i(childAt.getVisibility());
                    int i6 = layoutParams.width;
                    int i7 = layoutParams.height;
                    if (layoutParams.f334an || layoutParams.f335ao || (!layoutParams.f334an && layoutParams.f321aa == 1) || layoutParams.width == -1 || (!layoutParams.f335ao && (layoutParams.f322ab == 1 || layoutParams.height == -1))) {
                        if (i6 == 0) {
                            i3 = getChildMeasureSpec(i, paddingLeft, -2);
                            z2 = true;
                        } else if (i6 == -1) {
                            i3 = getChildMeasureSpec(i, paddingLeft, -1);
                            z2 = false;
                        } else {
                            z2 = i6 == -2;
                            i3 = getChildMeasureSpec(i, paddingLeft, i6);
                        }
                        if (i7 == 0) {
                            i4 = getChildMeasureSpec(i2, paddingTop, -2);
                            z = true;
                        } else if (i7 == -1) {
                            i4 = getChildMeasureSpec(i2, paddingTop, -1);
                            z = false;
                        } else {
                            z = i7 == -2;
                            i4 = getChildMeasureSpec(i2, paddingTop, i7);
                        }
                        childAt.measure(i3, i4);
                        C0277f fVar = this.f271z;
                        if (fVar != null) {
                            fVar.f672a++;
                        }
                        constraintWidget.m71862b(i6 == -2);
                        constraintWidget.m71857c(i7 == -2);
                        i6 = childAt.getMeasuredWidth();
                        i7 = childAt.getMeasuredHeight();
                    } else {
                        z2 = false;
                        z = false;
                    }
                    constraintWidget.m71837p(i6);
                    constraintWidget.m71835q(i7);
                    if (z2) {
                        constraintWidget.m71830t(i6);
                    }
                    if (z) {
                        constraintWidget.m71828u(i7);
                    }
                    if (layoutParams.f336ap && (baseline = childAt.getBaseline()) != -1) {
                        constraintWidget.m71826v(baseline);
                    }
                }
            }
        }
    }

    /* renamed from: d */
    private void m72185d() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof Placeholder) {
                ((Placeholder) childAt).m72174b(this);
            }
        }
        int size = this.f258m.size();
        if (size > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                this.f258m.get(i2).m72200c(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02cc A[ADDED_TO_REGION] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m72189b(int r24, int r25) {
        /*
            Method dump skipped, instructions count: 739
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.ConstraintLayout.m72189b(int, int):void");
    }

    /* renamed from: a */
    public void m72195a(C0277f fVar) {
        this.f271z = fVar;
        this.f253d.m71777a(fVar);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        boolean z;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int baseline;
        int i9;
        int i10 = i;
        System.currentTimeMillis();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.f269x != -1) {
            int i11 = this.f270y;
        }
        if (mode == 1073741824 && mode2 == 1073741824 && size == this.f269x) {
            int i12 = this.f270y;
        }
        boolean z3 = mode == this.f256g && mode2 == this.f257h;
        if (z3 && size == this.f254e) {
            int i13 = this.f255f;
        }
        if (z3 && mode == Integer.MIN_VALUE && mode2 == 1073741824 && size >= this.f269x) {
            int i14 = this.f270y;
        }
        if (z3 && mode == 1073741824 && mode2 == Integer.MIN_VALUE && size == this.f269x) {
            int i15 = this.f270y;
        }
        this.f256g = mode;
        this.f257h = mode2;
        this.f254e = size;
        this.f255f = size2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        this.f253d.m71845j(paddingLeft);
        this.f253d.m71844k(paddingTop);
        this.f253d.m71849g(this.f262q);
        this.f253d.m71847h(this.f263r);
        if (Build.VERSION.SDK_INT >= 17) {
            this.f253d.m71763d(getLayoutDirection() == 1);
        }
        m72186c(i, i2);
        int M = this.f253d.m71927M();
        int Q = this.f253d.m71923Q();
        if (this.f264s) {
            this.f264s = false;
            m72191b();
        }
        boolean z4 = (this.f265t & 8) == 8;
        if (z4) {
            this.f253d.m71771aG();
            this.f253d.m71761h(M, Q);
            m72189b(i, i2);
        } else {
            m72197a(i, i2);
        }
        m72185d();
        if (getChildCount() > 0) {
            m72192a("First pass");
        }
        int size3 = this.f259n.size();
        int paddingBottom = paddingTop + getPaddingBottom();
        int paddingRight = paddingLeft + getPaddingRight();
        if (size3 > 0) {
            boolean z5 = this.f253d.m71873av() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            boolean z6 = this.f253d.m71872aw() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            int max = Math.max(this.f253d.m71927M(), this.f260o);
            int max2 = Math.max(this.f253d.m71923Q(), this.f261p);
            int i16 = 0;
            boolean z7 = false;
            int i17 = 0;
            while (i16 < size3) {
                ConstraintWidget constraintWidget = this.f259n.get(i16);
                View view = (View) constraintWidget.m71882ak();
                if (view == null) {
                    i4 = M;
                    i6 = Q;
                    i5 = size3;
                } else {
                    i5 = size3;
                    LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                    i6 = Q;
                    if (layoutParams.f338ar || layoutParams.f337aq) {
                        i4 = M;
                    } else {
                        i4 = M;
                        if (view.getVisibility() != 8 && (!z4 || !constraintWidget.m71827v().m71697h() || !constraintWidget.m71825w().m71697h())) {
                            if (layoutParams.width != -2 || !layoutParams.f334an) {
                                i7 = View.MeasureSpec.makeMeasureSpec(constraintWidget.m71927M(), 1073741824);
                            } else {
                                i7 = getChildMeasureSpec(i10, paddingRight, layoutParams.width);
                            }
                            if (layoutParams.height != -2 || !layoutParams.f335ao) {
                                i8 = View.MeasureSpec.makeMeasureSpec(constraintWidget.m71923Q(), 1073741824);
                            } else {
                                i8 = getChildMeasureSpec(i2, paddingBottom, layoutParams.height);
                            }
                            view.measure(i7, i8);
                            C0277f fVar = this.f271z;
                            if (fVar != null) {
                                fVar.f673b++;
                            }
                            int measuredWidth = view.getMeasuredWidth();
                            int measuredHeight = view.getMeasuredHeight();
                            if (measuredWidth != constraintWidget.m71927M()) {
                                constraintWidget.m71837p(measuredWidth);
                                if (z4) {
                                    constraintWidget.m71827v().m71706a(measuredWidth);
                                }
                                if (z5 && constraintWidget.m71888ae() > max) {
                                    max = Math.max(max, constraintWidget.m71888ae() + constraintWidget.mo71752a(ConstraintAnchor.Type.RIGHT).m71951e());
                                }
                                z7 = true;
                            }
                            if (measuredHeight != constraintWidget.m71923Q()) {
                                constraintWidget.m71835q(measuredHeight);
                                if (z4) {
                                    constraintWidget.m71825w().m71706a(measuredHeight);
                                }
                                if (z6) {
                                    i9 = max2;
                                    if (constraintWidget.m71887af() > i9) {
                                        max2 = Math.max(i9, constraintWidget.m71887af() + constraintWidget.mo71752a(ConstraintAnchor.Type.BOTTOM).m71951e());
                                        z7 = true;
                                    }
                                } else {
                                    i9 = max2;
                                }
                                max2 = i9;
                                z7 = true;
                            }
                            if (!(!layoutParams.f336ap || (baseline = view.getBaseline()) == -1 || baseline == constraintWidget.m71883aj())) {
                                constraintWidget.m71826v(baseline);
                                z7 = true;
                            }
                            if (Build.VERSION.SDK_INT >= 11) {
                                i17 = combineMeasuredStates(i17, view.getMeasuredState());
                            }
                            i16++;
                            i10 = i;
                            Q = i6;
                            size3 = i5;
                            M = i4;
                        }
                    }
                }
                max2 = max2;
                i17 = i17;
                i16++;
                i10 = i;
                Q = i6;
                size3 = i5;
                M = i4;
            }
            int i18 = M;
            int i19 = Q;
            int i20 = size3;
            int i21 = max2;
            i3 = i17;
            if (z7) {
                this.f253d.m71837p(i18);
                this.f253d.m71835q(i19);
                if (z4) {
                    this.f253d.m71770aH();
                }
                m72192a("2nd pass");
                if (this.f253d.m71927M() < max) {
                    this.f253d.m71837p(max);
                    z = true;
                } else {
                    z = false;
                }
                if (this.f253d.m71923Q() < i21) {
                    this.f253d.m71835q(i21);
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (z2) {
                    m72192a("3rd pass");
                }
            }
            for (int i22 = 0; i22 < i20; i22++) {
                ConstraintWidget constraintWidget2 = this.f259n.get(i22);
                View view2 = (View) constraintWidget2.m71882ak();
                if (view2 != null && (view2.getMeasuredWidth() != constraintWidget2.m71927M() || view2.getMeasuredHeight() != constraintWidget2.m71923Q())) {
                    if (constraintWidget2.m71935E() != 8) {
                        view2.measure(View.MeasureSpec.makeMeasureSpec(constraintWidget2.m71927M(), 1073741824), View.MeasureSpec.makeMeasureSpec(constraintWidget2.m71923Q(), 1073741824));
                        C0277f fVar2 = this.f271z;
                        if (fVar2 != null) {
                            fVar2.f673b++;
                        }
                    }
                }
            }
        } else {
            i3 = 0;
        }
        int M2 = this.f253d.m71927M() + paddingRight;
        int Q2 = this.f253d.m71923Q() + paddingBottom;
        if (Build.VERSION.SDK_INT >= 11) {
            int min = Math.min(this.f262q, resolveSizeAndState(M2, i, i3) & 16777215);
            int min2 = Math.min(this.f263r, resolveSizeAndState(Q2, i2, i3 << 16) & 16777215);
            if (this.f253d.m71774aC()) {
                min |= 16777216;
            }
            if (this.f253d.m71773aD()) {
                min2 |= 16777216;
            }
            setMeasuredDimension(min, min2);
            this.f269x = min;
            this.f270y = min2;
            return;
        }
        setMeasuredDimension(M2, Q2);
        this.f269x = M2;
        this.f270y = Q2;
    }

    /* renamed from: c */
    private void m72186c(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        getLayoutParams();
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            } else if (mode == 1073741824) {
                size = Math.min(this.f262q, size) - paddingLeft;
            }
            size = 0;
        } else {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            } else if (mode2 == 1073741824) {
                size2 = Math.min(this.f263r, size2) - paddingTop;
            }
            size2 = 0;
        } else {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        }
        this.f253d.m71833r(0);
        this.f253d.m71832s(0);
        this.f253d.m71898a(dimensionBehaviour);
        this.f253d.m71837p(size);
        this.f253d.m71865b(dimensionBehaviour2);
        this.f253d.m71835q(size2);
        this.f253d.m71833r((this.f260o - getPaddingLeft()) - getPaddingRight());
        this.f253d.m71832s((this.f261p - getPaddingTop()) - getPaddingBottom());
    }

    /* renamed from: a */
    protected void m72192a(String str) {
        this.f253d.mo71689aF();
        C0277f fVar = this.f271z;
        if (fVar != null) {
            fVar.f674c++;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = layoutParams.f319aD;
            if ((childAt.getVisibility() != 8 || layoutParams.f337aq || layoutParams.f338ar || isInEditMode) && !layoutParams.f339as) {
                int S = constraintWidget.m71921S();
                int T = constraintWidget.m71920T();
                int M = constraintWidget.m71927M() + S;
                int Q = constraintWidget.m71923Q() + T;
                childAt.layout(S, T, M, Q);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(S, T, M, Q);
                }
            }
        }
        int size = this.f258m.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.f258m.get(i6).mo72177b(this);
            }
        }
    }

    public void setOptimizationLevel(int i) {
        this.f253d.m71780A(i);
    }

    public int getOptimizationLevel() {
        return this.f253d.m71775aB();
    }

    /* renamed from: a */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void setConstraintSet(C0267b bVar) {
        this.f266u = bVar;
    }

    /* renamed from: a */
    public View m72198a(int i) {
        return this.f252c.get(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (!(childAt.getVisibility() == 8 || (tag = childAt.getTag()) == null || !(tag instanceof String))) {
                    String[] split = ((String) tag).split(C16737c.f52602r);
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i2 = (int) ((parseInt / 1080.0f) * width);
                        int i3 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(SupportMenu.CATEGORY_MASK);
                        float f = i2;
                        float f2 = i3;
                        float f3 = i2 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float parseInt4 = i3 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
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

    /* loaded from: classes3.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public static final int f272a = 0;

        /* renamed from: b */
        public static final int f273b = 0;

        /* renamed from: c */
        public static final int f274c = -1;

        /* renamed from: d */
        public static final int f275d = 0;

        /* renamed from: e */
        public static final int f276e = 1;

        /* renamed from: f */
        public static final int f277f = 1;

        /* renamed from: g */
        public static final int f278g = 2;

        /* renamed from: h */
        public static final int f279h = 3;

        /* renamed from: i */
        public static final int f280i = 4;

        /* renamed from: j */
        public static final int f281j = 5;

        /* renamed from: k */
        public static final int f282k = 6;

        /* renamed from: l */
        public static final int f283l = 7;

        /* renamed from: m */
        public static final int f284m = 1;

        /* renamed from: n */
        public static final int f285n = 0;

        /* renamed from: o */
        public static final int f286o = 2;

        /* renamed from: p */
        public static final int f287p = 0;

        /* renamed from: q */
        public static final int f288q = 1;

        /* renamed from: r */
        public static final int f289r = 2;

        /* renamed from: A */
        public int f290A;

        /* renamed from: B */
        public int f291B;

        /* renamed from: C */
        public int f292C;

        /* renamed from: D */
        public int f293D;

        /* renamed from: E */
        public int f294E;

        /* renamed from: F */
        public int f295F;

        /* renamed from: G */
        public float f296G;

        /* renamed from: H */
        public int f297H;

        /* renamed from: I */
        public int f298I;

        /* renamed from: J */
        public int f299J;

        /* renamed from: K */
        public int f300K;

        /* renamed from: L */
        public int f301L;

        /* renamed from: M */
        public int f302M;

        /* renamed from: N */
        public int f303N;

        /* renamed from: O */
        public int f304O;

        /* renamed from: P */
        public int f305P;

        /* renamed from: Q */
        public int f306Q;

        /* renamed from: R */
        public float f307R;

        /* renamed from: S */
        public float f308S;

        /* renamed from: T */
        public String f309T;

        /* renamed from: U */
        float f310U;

        /* renamed from: V */
        int f311V;

        /* renamed from: W */
        public float f312W;

        /* renamed from: X */
        public float f313X;

        /* renamed from: Y */
        public int f314Y;

        /* renamed from: Z */
        public int f315Z;

        /* renamed from: aA */
        int f316aA;

        /* renamed from: aB */
        int f317aB;

        /* renamed from: aC */
        float f318aC;

        /* renamed from: aD */
        ConstraintWidget f319aD;

        /* renamed from: aE */
        public boolean f320aE;

        /* renamed from: aa */
        public int f321aa;

        /* renamed from: ab */
        public int f322ab;

        /* renamed from: ac */
        public int f323ac;

        /* renamed from: ad */
        public int f324ad;

        /* renamed from: ae */
        public int f325ae;

        /* renamed from: af */
        public int f326af;

        /* renamed from: ag */
        public float f327ag;

        /* renamed from: ah */
        public float f328ah;

        /* renamed from: ai */
        public int f329ai;

        /* renamed from: aj */
        public int f330aj;

        /* renamed from: ak */
        public int f331ak;

        /* renamed from: al */
        public boolean f332al;

        /* renamed from: am */
        public boolean f333am;

        /* renamed from: an */
        boolean f334an;

        /* renamed from: ao */
        boolean f335ao;

        /* renamed from: ap */
        boolean f336ap;

        /* renamed from: aq */
        boolean f337aq;

        /* renamed from: ar */
        boolean f338ar;

        /* renamed from: as */
        boolean f339as;

        /* renamed from: at */
        int f340at;

        /* renamed from: au */
        int f341au;

        /* renamed from: av */
        int f342av;

        /* renamed from: aw */
        int f343aw;

        /* renamed from: ax */
        int f344ax;

        /* renamed from: ay */
        int f345ay;

        /* renamed from: az */
        float f346az;

        /* renamed from: s */
        public int f347s;

        /* renamed from: t */
        public int f348t;

        /* renamed from: u */
        public float f349u;

        /* renamed from: v */
        public int f350v;

        /* renamed from: w */
        public int f351w;

        /* renamed from: x */
        public int f352x;

        /* renamed from: y */
        public int f353y;

        /* renamed from: z */
        public int f354z;

        /* renamed from: a */
        public void m72184a() {
            ConstraintWidget constraintWidget = this.f319aD;
            if (constraintWidget != null) {
                constraintWidget.mo71680s();
            }
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f347s = -1;
            this.f348t = -1;
            this.f349u = -1.0f;
            this.f350v = -1;
            this.f351w = -1;
            this.f352x = -1;
            this.f353y = -1;
            this.f354z = -1;
            this.f290A = -1;
            this.f291B = -1;
            this.f292C = -1;
            this.f293D = -1;
            this.f294E = -1;
            this.f295F = 0;
            this.f296G = 0.0f;
            this.f297H = -1;
            this.f298I = -1;
            this.f299J = -1;
            this.f300K = -1;
            this.f301L = -1;
            this.f302M = -1;
            this.f303N = -1;
            this.f304O = -1;
            this.f305P = -1;
            this.f306Q = -1;
            this.f307R = 0.5f;
            this.f308S = 0.5f;
            this.f309T = null;
            this.f310U = 0.0f;
            this.f311V = 1;
            this.f312W = -1.0f;
            this.f313X = -1.0f;
            this.f314Y = 0;
            this.f315Z = 0;
            this.f321aa = 0;
            this.f322ab = 0;
            this.f323ac = 0;
            this.f324ad = 0;
            this.f325ae = 0;
            this.f326af = 0;
            this.f327ag = 1.0f;
            this.f328ah = 1.0f;
            this.f329ai = -1;
            this.f330aj = -1;
            this.f331ak = -1;
            this.f332al = false;
            this.f333am = false;
            this.f334an = true;
            this.f335ao = true;
            this.f336ap = false;
            this.f337aq = false;
            this.f338ar = false;
            this.f339as = false;
            this.f340at = -1;
            this.f341au = -1;
            this.f342av = -1;
            this.f343aw = -1;
            this.f344ax = -1;
            this.f345ay = -1;
            this.f346az = 0.5f;
            this.f319aD = new ConstraintWidget();
            this.f320aE = false;
            this.f347s = layoutParams.f347s;
            this.f348t = layoutParams.f348t;
            this.f349u = layoutParams.f349u;
            this.f350v = layoutParams.f350v;
            this.f351w = layoutParams.f351w;
            this.f352x = layoutParams.f352x;
            this.f353y = layoutParams.f353y;
            this.f354z = layoutParams.f354z;
            this.f290A = layoutParams.f290A;
            this.f291B = layoutParams.f291B;
            this.f292C = layoutParams.f292C;
            this.f293D = layoutParams.f293D;
            this.f294E = layoutParams.f294E;
            this.f295F = layoutParams.f295F;
            this.f296G = layoutParams.f296G;
            this.f297H = layoutParams.f297H;
            this.f298I = layoutParams.f298I;
            this.f299J = layoutParams.f299J;
            this.f300K = layoutParams.f300K;
            this.f301L = layoutParams.f301L;
            this.f302M = layoutParams.f302M;
            this.f303N = layoutParams.f303N;
            this.f304O = layoutParams.f304O;
            this.f305P = layoutParams.f305P;
            this.f306Q = layoutParams.f306Q;
            this.f307R = layoutParams.f307R;
            this.f308S = layoutParams.f308S;
            this.f309T = layoutParams.f309T;
            this.f310U = layoutParams.f310U;
            this.f311V = layoutParams.f311V;
            this.f312W = layoutParams.f312W;
            this.f313X = layoutParams.f313X;
            this.f314Y = layoutParams.f314Y;
            this.f315Z = layoutParams.f315Z;
            this.f332al = layoutParams.f332al;
            this.f333am = layoutParams.f333am;
            this.f321aa = layoutParams.f321aa;
            this.f322ab = layoutParams.f322ab;
            this.f323ac = layoutParams.f323ac;
            this.f325ae = layoutParams.f325ae;
            this.f324ad = layoutParams.f324ad;
            this.f326af = layoutParams.f326af;
            this.f327ag = layoutParams.f327ag;
            this.f328ah = layoutParams.f328ah;
            this.f329ai = layoutParams.f329ai;
            this.f330aj = layoutParams.f330aj;
            this.f331ak = layoutParams.f331ak;
            this.f334an = layoutParams.f334an;
            this.f335ao = layoutParams.f335ao;
            this.f336ap = layoutParams.f336ap;
            this.f337aq = layoutParams.f337aq;
            this.f340at = layoutParams.f340at;
            this.f341au = layoutParams.f341au;
            this.f342av = layoutParams.f342av;
            this.f343aw = layoutParams.f343aw;
            this.f344ax = layoutParams.f344ax;
            this.f345ay = layoutParams.f345ay;
            this.f346az = layoutParams.f346az;
            this.f319aD = layoutParams.f319aD;
        }

        /* renamed from: android.support.constraint.ConstraintLayout$LayoutParams$a */
        /* loaded from: classes3.dex */
        private static class C0263a {

            /* renamed from: A */
            public static final int f355A = 26;

            /* renamed from: B */
            public static final int f356B = 27;

            /* renamed from: C */
            public static final int f357C = 28;

            /* renamed from: D */
            public static final int f358D = 29;

            /* renamed from: E */
            public static final int f359E = 30;

            /* renamed from: F */
            public static final int f360F = 31;

            /* renamed from: G */
            public static final int f361G = 32;

            /* renamed from: H */
            public static final int f362H = 33;

            /* renamed from: I */
            public static final int f363I = 34;

            /* renamed from: J */
            public static final int f364J = 35;

            /* renamed from: K */
            public static final int f365K = 36;

            /* renamed from: L */
            public static final int f366L = 37;

            /* renamed from: M */
            public static final int f367M = 38;

            /* renamed from: N */
            public static final int f368N = 39;

            /* renamed from: O */
            public static final int f369O = 40;

            /* renamed from: P */
            public static final int f370P = 41;

            /* renamed from: Q */
            public static final int f371Q = 42;

            /* renamed from: R */
            public static final int f372R = 43;

            /* renamed from: S */
            public static final int f373S = 44;

            /* renamed from: T */
            public static final int f374T = 45;

            /* renamed from: U */
            public static final int f375U = 46;

            /* renamed from: V */
            public static final int f376V = 47;

            /* renamed from: W */
            public static final int f377W = 48;

            /* renamed from: X */
            public static final int f378X = 49;

            /* renamed from: Y */
            public static final int f379Y = 50;

            /* renamed from: Z */
            public static final SparseIntArray f380Z = new SparseIntArray();

            /* renamed from: a */
            public static final int f381a = 0;

            /* renamed from: b */
            public static final int f382b = 1;

            /* renamed from: c */
            public static final int f383c = 2;

            /* renamed from: d */
            public static final int f384d = 3;

            /* renamed from: e */
            public static final int f385e = 4;

            /* renamed from: f */
            public static final int f386f = 5;

            /* renamed from: g */
            public static final int f387g = 6;

            /* renamed from: h */
            public static final int f388h = 7;

            /* renamed from: i */
            public static final int f389i = 8;

            /* renamed from: j */
            public static final int f390j = 9;

            /* renamed from: k */
            public static final int f391k = 10;

            /* renamed from: l */
            public static final int f392l = 11;

            /* renamed from: m */
            public static final int f393m = 12;

            /* renamed from: n */
            public static final int f394n = 13;

            /* renamed from: o */
            public static final int f395o = 14;

            /* renamed from: p */
            public static final int f396p = 15;

            /* renamed from: q */
            public static final int f397q = 16;

            /* renamed from: r */
            public static final int f398r = 17;

            /* renamed from: s */
            public static final int f399s = 18;

            /* renamed from: t */
            public static final int f400t = 19;

            /* renamed from: u */
            public static final int f401u = 20;

            /* renamed from: v */
            public static final int f402v = 21;

            /* renamed from: w */
            public static final int f403w = 22;

            /* renamed from: x */
            public static final int f404x = 23;

            /* renamed from: y */
            public static final int f405y = 24;

            /* renamed from: z */
            public static final int f406z = 25;

            private C0263a() {
            }

            static {
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintCircle, 2);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_android_orientation, 1);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                f380Z.append(C0264R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            int i;
            this.f347s = -1;
            this.f348t = -1;
            this.f349u = -1.0f;
            this.f350v = -1;
            this.f351w = -1;
            this.f352x = -1;
            this.f353y = -1;
            this.f354z = -1;
            this.f290A = -1;
            this.f291B = -1;
            this.f292C = -1;
            this.f293D = -1;
            this.f294E = -1;
            this.f295F = 0;
            this.f296G = 0.0f;
            this.f297H = -1;
            this.f298I = -1;
            this.f299J = -1;
            this.f300K = -1;
            this.f301L = -1;
            this.f302M = -1;
            this.f303N = -1;
            this.f304O = -1;
            this.f305P = -1;
            this.f306Q = -1;
            this.f307R = 0.5f;
            this.f308S = 0.5f;
            this.f309T = null;
            this.f310U = 0.0f;
            this.f311V = 1;
            this.f312W = -1.0f;
            this.f313X = -1.0f;
            this.f314Y = 0;
            this.f315Z = 0;
            this.f321aa = 0;
            this.f322ab = 0;
            this.f323ac = 0;
            this.f324ad = 0;
            this.f325ae = 0;
            this.f326af = 0;
            this.f327ag = 1.0f;
            this.f328ah = 1.0f;
            this.f329ai = -1;
            this.f330aj = -1;
            this.f331ak = -1;
            this.f332al = false;
            this.f333am = false;
            this.f334an = true;
            this.f335ao = true;
            this.f336ap = false;
            this.f337aq = false;
            this.f338ar = false;
            this.f339as = false;
            this.f340at = -1;
            this.f341au = -1;
            this.f342av = -1;
            this.f343aw = -1;
            this.f344ax = -1;
            this.f345ay = -1;
            this.f346az = 0.5f;
            this.f319aD = new ConstraintWidget();
            this.f320aE = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0264R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                switch (C0263a.f380Z.get(index)) {
                    case 1:
                        this.f331ak = obtainStyledAttributes.getInt(index, this.f331ak);
                        break;
                    case 2:
                        this.f294E = obtainStyledAttributes.getResourceId(index, this.f294E);
                        if (this.f294E == -1) {
                            this.f294E = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f295F = obtainStyledAttributes.getDimensionPixelSize(index, this.f295F);
                        break;
                    case 4:
                        this.f296G = obtainStyledAttributes.getFloat(index, this.f296G) % 360.0f;
                        float f = this.f296G;
                        if (f < 0.0f) {
                            this.f296G = (360.0f - f) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f347s = obtainStyledAttributes.getDimensionPixelOffset(index, this.f347s);
                        break;
                    case 6:
                        this.f348t = obtainStyledAttributes.getDimensionPixelOffset(index, this.f348t);
                        break;
                    case 7:
                        this.f349u = obtainStyledAttributes.getFloat(index, this.f349u);
                        break;
                    case 8:
                        this.f350v = obtainStyledAttributes.getResourceId(index, this.f350v);
                        if (this.f350v == -1) {
                            this.f350v = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        this.f351w = obtainStyledAttributes.getResourceId(index, this.f351w);
                        if (this.f351w == -1) {
                            this.f351w = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        this.f352x = obtainStyledAttributes.getResourceId(index, this.f352x);
                        if (this.f352x == -1) {
                            this.f352x = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        this.f353y = obtainStyledAttributes.getResourceId(index, this.f353y);
                        if (this.f353y == -1) {
                            this.f353y = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        this.f354z = obtainStyledAttributes.getResourceId(index, this.f354z);
                        if (this.f354z == -1) {
                            this.f354z = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        this.f290A = obtainStyledAttributes.getResourceId(index, this.f290A);
                        if (this.f290A == -1) {
                            this.f290A = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        this.f291B = obtainStyledAttributes.getResourceId(index, this.f291B);
                        if (this.f291B == -1) {
                            this.f291B = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        this.f292C = obtainStyledAttributes.getResourceId(index, this.f292C);
                        if (this.f292C == -1) {
                            this.f292C = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        this.f293D = obtainStyledAttributes.getResourceId(index, this.f293D);
                        if (this.f293D == -1) {
                            this.f293D = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        this.f297H = obtainStyledAttributes.getResourceId(index, this.f297H);
                        if (this.f297H == -1) {
                            this.f297H = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        this.f298I = obtainStyledAttributes.getResourceId(index, this.f298I);
                        if (this.f298I == -1) {
                            this.f298I = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        this.f299J = obtainStyledAttributes.getResourceId(index, this.f299J);
                        if (this.f299J == -1) {
                            this.f299J = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        this.f300K = obtainStyledAttributes.getResourceId(index, this.f300K);
                        if (this.f300K == -1) {
                            this.f300K = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f301L = obtainStyledAttributes.getDimensionPixelSize(index, this.f301L);
                        break;
                    case 22:
                        this.f302M = obtainStyledAttributes.getDimensionPixelSize(index, this.f302M);
                        break;
                    case 23:
                        this.f303N = obtainStyledAttributes.getDimensionPixelSize(index, this.f303N);
                        break;
                    case 24:
                        this.f304O = obtainStyledAttributes.getDimensionPixelSize(index, this.f304O);
                        break;
                    case 25:
                        this.f305P = obtainStyledAttributes.getDimensionPixelSize(index, this.f305P);
                        break;
                    case 26:
                        this.f306Q = obtainStyledAttributes.getDimensionPixelSize(index, this.f306Q);
                        break;
                    case 27:
                        this.f332al = obtainStyledAttributes.getBoolean(index, this.f332al);
                        break;
                    case 28:
                        this.f333am = obtainStyledAttributes.getBoolean(index, this.f333am);
                        break;
                    case 29:
                        this.f307R = obtainStyledAttributes.getFloat(index, this.f307R);
                        break;
                    case 30:
                        this.f308S = obtainStyledAttributes.getFloat(index, this.f308S);
                        break;
                    case 31:
                        this.f321aa = obtainStyledAttributes.getInt(index, 0);
                        if (this.f321aa == 1) {
                            Log.e(ConstraintLayout.f249j, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        this.f322ab = obtainStyledAttributes.getInt(index, 0);
                        if (this.f322ab == 1) {
                            Log.e(ConstraintLayout.f249j, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 33:
                        try {
                            this.f323ac = obtainStyledAttributes.getDimensionPixelSize(index, this.f323ac);
                            break;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.f323ac) == -2) {
                                this.f323ac = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.f325ae = obtainStyledAttributes.getDimensionPixelSize(index, this.f325ae);
                            break;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.f325ae) == -2) {
                                this.f325ae = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.f327ag = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f327ag));
                        break;
                    case 36:
                        try {
                            this.f324ad = obtainStyledAttributes.getDimensionPixelSize(index, this.f324ad);
                            break;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.f324ad) == -2) {
                                this.f324ad = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.f326af = obtainStyledAttributes.getDimensionPixelSize(index, this.f326af);
                            break;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.f326af) == -2) {
                                this.f326af = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.f328ah = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f328ah));
                        break;
                    case 44:
                        this.f309T = obtainStyledAttributes.getString(index);
                        this.f310U = Float.NaN;
                        this.f311V = -1;
                        String str = this.f309T;
                        if (str != null) {
                            int length = str.length();
                            int indexOf = this.f309T.indexOf(44);
                            if (indexOf <= 0 || indexOf >= length - 1) {
                                i = 0;
                            } else {
                                String substring = this.f309T.substring(0, indexOf);
                                if (substring.equalsIgnoreCase("W")) {
                                    this.f311V = 0;
                                } else if (substring.equalsIgnoreCase("H")) {
                                    this.f311V = 1;
                                }
                                i = indexOf + 1;
                            }
                            int indexOf2 = this.f309T.indexOf(58);
                            if (indexOf2 < 0 || indexOf2 >= length - 1) {
                                String substring2 = this.f309T.substring(i);
                                if (substring2.length() > 0) {
                                    this.f310U = Float.parseFloat(substring2);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                String substring3 = this.f309T.substring(i, indexOf2);
                                String substring4 = this.f309T.substring(indexOf2 + 1);
                                if (substring3.length() > 0 && substring4.length() > 0) {
                                    try {
                                        float parseFloat = Float.parseFloat(substring3);
                                        float parseFloat2 = Float.parseFloat(substring4);
                                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                                            if (this.f311V == 1) {
                                                this.f310U = Math.abs(parseFloat2 / parseFloat);
                                                break;
                                            } else {
                                                this.f310U = Math.abs(parseFloat / parseFloat2);
                                                break;
                                            }
                                        }
                                    } catch (NumberFormatException unused5) {
                                        break;
                                    }
                                }
                            }
                        } else {
                            break;
                        }
                        break;
                    case 45:
                        this.f312W = obtainStyledAttributes.getFloat(index, this.f312W);
                        break;
                    case 46:
                        this.f313X = obtainStyledAttributes.getFloat(index, this.f313X);
                        break;
                    case 47:
                        this.f314Y = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 48:
                        this.f315Z = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 49:
                        this.f329ai = obtainStyledAttributes.getDimensionPixelOffset(index, this.f329ai);
                        break;
                    case 50:
                        this.f330aj = obtainStyledAttributes.getDimensionPixelOffset(index, this.f330aj);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
            m72183b();
        }

        /* renamed from: b */
        public void m72183b() {
            this.f337aq = false;
            this.f334an = true;
            this.f335ao = true;
            if (this.width == -2 && this.f332al) {
                this.f334an = false;
                this.f321aa = 1;
            }
            if (this.height == -2 && this.f333am) {
                this.f335ao = false;
                this.f322ab = 1;
            }
            if (this.width == 0 || this.width == -1) {
                this.f334an = false;
                if (this.width == 0 && this.f321aa == 1) {
                    this.width = -2;
                    this.f332al = true;
                }
            }
            if (this.height == 0 || this.height == -1) {
                this.f335ao = false;
                if (this.height == 0 && this.f322ab == 1) {
                    this.height = -2;
                    this.f333am = true;
                }
            }
            if (this.f349u != -1.0f || this.f347s != -1 || this.f348t != -1) {
                this.f337aq = true;
                this.f334an = true;
                this.f335ao = true;
                if (!(this.f319aD instanceof C0290f)) {
                    this.f319aD = new C0290f();
                }
                ((C0290f) this.f319aD).m71754a(this.f331ak);
            }
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f347s = -1;
            this.f348t = -1;
            this.f349u = -1.0f;
            this.f350v = -1;
            this.f351w = -1;
            this.f352x = -1;
            this.f353y = -1;
            this.f354z = -1;
            this.f290A = -1;
            this.f291B = -1;
            this.f292C = -1;
            this.f293D = -1;
            this.f294E = -1;
            this.f295F = 0;
            this.f296G = 0.0f;
            this.f297H = -1;
            this.f298I = -1;
            this.f299J = -1;
            this.f300K = -1;
            this.f301L = -1;
            this.f302M = -1;
            this.f303N = -1;
            this.f304O = -1;
            this.f305P = -1;
            this.f306Q = -1;
            this.f307R = 0.5f;
            this.f308S = 0.5f;
            this.f309T = null;
            this.f310U = 0.0f;
            this.f311V = 1;
            this.f312W = -1.0f;
            this.f313X = -1.0f;
            this.f314Y = 0;
            this.f315Z = 0;
            this.f321aa = 0;
            this.f322ab = 0;
            this.f323ac = 0;
            this.f324ad = 0;
            this.f325ae = 0;
            this.f326af = 0;
            this.f327ag = 1.0f;
            this.f328ah = 1.0f;
            this.f329ai = -1;
            this.f330aj = -1;
            this.f331ak = -1;
            this.f332al = false;
            this.f333am = false;
            this.f334an = true;
            this.f335ao = true;
            this.f336ap = false;
            this.f337aq = false;
            this.f338ar = false;
            this.f339as = false;
            this.f340at = -1;
            this.f341au = -1;
            this.f342av = -1;
            this.f343aw = -1;
            this.f344ax = -1;
            this.f345ay = -1;
            this.f346az = 0.5f;
            this.f319aD = new ConstraintWidget();
            this.f320aE = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f347s = -1;
            this.f348t = -1;
            this.f349u = -1.0f;
            this.f350v = -1;
            this.f351w = -1;
            this.f352x = -1;
            this.f353y = -1;
            this.f354z = -1;
            this.f290A = -1;
            this.f291B = -1;
            this.f292C = -1;
            this.f293D = -1;
            this.f294E = -1;
            this.f295F = 0;
            this.f296G = 0.0f;
            this.f297H = -1;
            this.f298I = -1;
            this.f299J = -1;
            this.f300K = -1;
            this.f301L = -1;
            this.f302M = -1;
            this.f303N = -1;
            this.f304O = -1;
            this.f305P = -1;
            this.f306Q = -1;
            this.f307R = 0.5f;
            this.f308S = 0.5f;
            this.f309T = null;
            this.f310U = 0.0f;
            this.f311V = 1;
            this.f312W = -1.0f;
            this.f313X = -1.0f;
            this.f314Y = 0;
            this.f315Z = 0;
            this.f321aa = 0;
            this.f322ab = 0;
            this.f323ac = 0;
            this.f324ad = 0;
            this.f325ae = 0;
            this.f326af = 0;
            this.f327ag = 1.0f;
            this.f328ah = 1.0f;
            this.f329ai = -1;
            this.f330aj = -1;
            this.f331ak = -1;
            this.f332al = false;
            this.f333am = false;
            this.f334an = true;
            this.f335ao = true;
            this.f336ap = false;
            this.f337aq = false;
            this.f338ar = false;
            this.f339as = false;
            this.f340at = -1;
            this.f341au = -1;
            this.f342av = -1;
            this.f343aw = -1;
            this.f344ax = -1;
            this.f345ay = -1;
            this.f346az = 0.5f;
            this.f319aD = new ConstraintWidget();
            this.f320aE = false;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @android.annotation.TargetApi(17)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void resolveLayoutDirection(int r7) {
            /*
                Method dump skipped, instructions count: 265
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.ConstraintLayout.LayoutParams.resolveLayoutDirection(int):void");
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        this.f264s = true;
        this.f269x = -1;
        this.f270y = -1;
        this.f254e = -1;
        this.f255f = -1;
        this.f256g = 0;
        this.f257h = 0;
    }
}
