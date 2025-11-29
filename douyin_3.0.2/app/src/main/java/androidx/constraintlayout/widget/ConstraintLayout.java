package androidx.constraintlayout.widget;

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
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.widgets.Analyzer;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.ResolutionAnchor;
import androidx.core.p023d.p024a.SupportMenu;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: a */
    static final boolean f2316a = false;

    /* renamed from: b */
    public static final String f2317b = "ConstraintLayout-1.1.3";

    /* renamed from: i */
    public static final int f2318i = 0;

    /* renamed from: j */
    private static final boolean f2319j = false;

    /* renamed from: k */
    private static final String f2320k = "ConstraintLayout";

    /* renamed from: l */
    private static final boolean f2321l = true;

    /* renamed from: m */
    private static final boolean f2322m = false;

    /* renamed from: A */
    private Metrics f2323A;

    /* renamed from: c */
    SparseArray<View> f2324c = new SparseArray<>();

    /* renamed from: n */
    private ArrayList<ConstraintHelper> f2330n = new ArrayList<>(4);

    /* renamed from: o */
    private final ArrayList<ConstraintWidget> f2331o = new ArrayList<>(100);

    /* renamed from: d */
    ConstraintWidgetContainer f2325d = new ConstraintWidgetContainer();

    /* renamed from: p */
    private int f2332p = 0;

    /* renamed from: q */
    private int f2333q = 0;

    /* renamed from: r */
    private int f2334r = Integer.MAX_VALUE;

    /* renamed from: s */
    private int f2335s = Integer.MAX_VALUE;

    /* renamed from: t */
    private boolean f2336t = true;

    /* renamed from: u */
    private int f2337u = 7;

    /* renamed from: v */
    private ConstraintSet f2338v = null;

    /* renamed from: w */
    private int f2339w = -1;

    /* renamed from: x */
    private HashMap<String, Integer> f2340x = new HashMap<>();

    /* renamed from: y */
    private int f2341y = -1;

    /* renamed from: z */
    private int f2342z = -1;

    /* renamed from: e */
    int f2326e = -1;

    /* renamed from: f */
    int f2327f = -1;

    /* renamed from: g */
    int f2328g = 0;

    /* renamed from: h */
    int f2329h = 0;

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: a */
    public void m36714a(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f2340x == null) {
                this.f2340x = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.f2340x.put(str, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    /* renamed from: a */
    public Object m36715a(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> hashMap = this.f2340x;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.f2340x.get(str);
    }

    public ConstraintLayout(Context context) {
        super(context);
        m36706b((AttributeSet) null);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m36706b(attributeSet);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m36706b(attributeSet);
    }

    @Override // android.view.View
    public void setId(int i) {
        this.f2324c.remove(getId());
        super.setId(i);
        this.f2324c.put(getId(), this);
    }

    /* renamed from: b */
    private void m36706b(AttributeSet attributeSet) {
        this.f2325d.m36963a(this);
        this.f2324c.put(getId(), this);
        this.f2338v = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0312R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0312R.styleable.ConstraintLayout_Layout_android_minWidth) {
                    this.f2332p = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2332p);
                } else if (index == C0312R.styleable.ConstraintLayout_Layout_android_minHeight) {
                    this.f2333q = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2333q);
                } else if (index == C0312R.styleable.ConstraintLayout_Layout_android_maxWidth) {
                    this.f2334r = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2334r);
                } else if (index == C0312R.styleable.ConstraintLayout_Layout_android_maxHeight) {
                    this.f2335s = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2335s);
                } else if (index == C0312R.styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.f2337u = obtainStyledAttributes.getInt(index, this.f2337u);
                } else if (index == C0312R.styleable.ConstraintLayout_Layout_constraintSet) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        this.f2338v = new ConstraintSet();
                        this.f2338v.m36662b(getContext(), resourceId);
                    } catch (Resources.NotFoundException unused) {
                        this.f2338v = null;
                    }
                    this.f2339w = resourceId;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f2325d.m36833E(this.f2337u);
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
        ConstraintWidget a = m36712a(view);
        if ((view instanceof Guideline) && !(a instanceof Guideline)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.f2390aD = new Guideline();
            layoutParams.f2408aq = true;
            ((Guideline) layoutParams.f2390aD).m36799a(layoutParams.f2402ak);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.m36720b();
            ((LayoutParams) view.getLayoutParams()).f2409ar = true;
            if (!this.f2330n.contains(constraintHelper)) {
                this.f2330n.add(constraintHelper);
            }
        }
        this.f2324c.put(view.getId(), view);
        this.f2336t = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewRemoved(view);
        }
        this.f2324c.remove(view.getId());
        ConstraintWidget a = m36712a(view);
        this.f2325d.m36724g(a);
        this.f2330n.remove(view);
        this.f2331o.remove(a);
        this.f2336t = true;
    }

    public void setMinWidth(int i) {
        if (i != this.f2332p) {
            this.f2332p = i;
            requestLayout();
        }
    }

    public void setMinHeight(int i) {
        if (i != this.f2333q) {
            this.f2333q = i;
            requestLayout();
        }
    }

    public int getMinWidth() {
        return this.f2332p;
    }

    public int getMinHeight() {
        return this.f2333q;
    }

    public void setMaxWidth(int i) {
        if (i != this.f2334r) {
            this.f2334r = i;
            requestLayout();
        }
    }

    public void setMaxHeight(int i) {
        if (i != this.f2335s) {
            this.f2335s = i;
            requestLayout();
        }
    }

    public int getMaxWidth() {
        return this.f2334r;
    }

    public int getMaxHeight() {
        return this.f2335s;
    }

    /* renamed from: b */
    private void m36709b() {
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
            this.f2331o.clear();
            m36705c();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01f8  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m36705c() {
        /*
            Method dump skipped, instructions count: 1043
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.m36705c():void");
    }

    /* renamed from: b */
    private final ConstraintWidget m36708b(int i) {
        if (i == 0) {
            return this.f2325d;
        }
        View view = this.f2324c.get(i);
        if (view == null && (view = findViewById(i)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.f2325d;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f2390aD;
    }

    /* renamed from: a */
    public final ConstraintWidget m36712a(View view) {
        if (view == this) {
            return this.f2325d;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f2390aD;
    }

    /* renamed from: a */
    private void m36716a(int i, int i2) {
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
                ConstraintWidget constraintWidget = layoutParams.f2390aD;
                if (!layoutParams.f2408aq && !layoutParams.f2409ar) {
                    constraintWidget.m36913i(childAt.getVisibility());
                    int i6 = layoutParams.width;
                    int i7 = layoutParams.height;
                    if (layoutParams.f2405an || layoutParams.f2406ao || (!layoutParams.f2405an && layoutParams.f2392aa == 1) || layoutParams.width == -1 || (!layoutParams.f2406ao && (layoutParams.f2393ab == 1 || layoutParams.height == -1))) {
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
                        Metrics fVar = this.f2323A;
                        if (fVar != null) {
                            fVar.f1986a++;
                        }
                        constraintWidget.m36930b(i6 == -2);
                        constraintWidget.m36925c(i7 == -2);
                        i6 = childAt.getMeasuredWidth();
                        i7 = childAt.getMeasuredHeight();
                    } else {
                        z2 = false;
                        z = false;
                    }
                    constraintWidget.m36899r(i6);
                    constraintWidget.m36898s(i7);
                    if (z2) {
                        constraintWidget.m36892v(i6);
                    }
                    if (z) {
                        constraintWidget.m36890w(i7);
                    }
                    if (layoutParams.f2407ap && (baseline = childAt.getBaseline()) != -1) {
                        constraintWidget.m36886y(baseline);
                    }
                }
            }
        }
    }

    /* renamed from: d */
    private void m36703d() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof Placeholder) {
                ((Placeholder) childAt).m36692b(this);
            }
        }
        int size = this.f2330n.size();
        if (size > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                this.f2330n.get(i2).m36719c(this);
            }
        }
    }

    /* renamed from: b */
    private void m36707b(int i, int i2) {
        long j;
        int i3;
        int i4;
        int i5;
        boolean z;
        boolean z2;
        boolean z3;
        int i6;
        int i7;
        LayoutParams layoutParams;
        int baseline;
        int i8;
        int baseline2;
        ConstraintLayout constraintLayout = this;
        int i9 = i2;
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int childCount = getChildCount();
        int i10 = 0;
        while (true) {
            j = 1;
            i3 = 8;
            if (i10 >= childCount) {
                break;
            }
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                paddingTop = paddingTop;
            } else {
                LayoutParams layoutParams2 = (LayoutParams) childAt.getLayoutParams();
                ConstraintWidget constraintWidget = layoutParams2.f2390aD;
                if (layoutParams2.f2408aq) {
                    paddingTop = paddingTop;
                } else if (layoutParams2.f2409ar) {
                    paddingTop = paddingTop;
                } else {
                    constraintWidget.m36913i(childAt.getVisibility());
                    int i11 = layoutParams2.width;
                    int i12 = layoutParams2.height;
                    if (i11 == 0 || i12 == 0) {
                        paddingTop = paddingTop;
                        constraintWidget.m36893v().m36744e();
                        constraintWidget.m36891w().m36744e();
                    } else {
                        boolean z4 = i11 == -2;
                        int childMeasureSpec = getChildMeasureSpec(i, paddingLeft, i11);
                        boolean z5 = i12 == -2;
                        childAt.measure(childMeasureSpec, getChildMeasureSpec(i9, paddingTop, i12));
                        Metrics fVar = constraintLayout.f2323A;
                        if (fVar != null) {
                            paddingTop = paddingTop;
                            fVar.f1986a++;
                            i8 = -2;
                        } else {
                            paddingTop = paddingTop;
                            i8 = -2;
                        }
                        constraintWidget.m36930b(i11 == i8);
                        constraintWidget.m36925c(i12 == i8);
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        constraintWidget.m36899r(measuredWidth);
                        constraintWidget.m36898s(measuredHeight);
                        if (z4) {
                            constraintWidget.m36892v(measuredWidth);
                        }
                        if (z5) {
                            constraintWidget.m36890w(measuredHeight);
                        }
                        if (layoutParams2.f2407ap && (baseline2 = childAt.getBaseline()) != -1) {
                            constraintWidget.m36886y(baseline2);
                        }
                        if (layoutParams2.f2405an && layoutParams2.f2406ao) {
                            constraintWidget.m36893v().m36750a(measuredWidth);
                            constraintWidget.m36891w().m36750a(measuredHeight);
                        }
                    }
                }
            }
            i10++;
            i9 = i2;
        }
        constraintLayout.f2325d.m36823aH();
        int i13 = 0;
        while (i13 < childCount) {
            View childAt2 = constraintLayout.getChildAt(i13);
            if (childAt2.getVisibility() == i3) {
                i4 = i13;
                childCount = childCount;
                j = j;
            } else {
                LayoutParams layoutParams3 = (LayoutParams) childAt2.getLayoutParams();
                ConstraintWidget constraintWidget2 = layoutParams3.f2390aD;
                if (layoutParams3.f2408aq) {
                    i4 = i13;
                    childCount = childCount;
                    j = j;
                } else if (layoutParams3.f2409ar) {
                    i4 = i13;
                    childCount = childCount;
                    j = j;
                } else {
                    constraintWidget2.m36913i(childAt2.getVisibility());
                    int i14 = layoutParams3.width;
                    int i15 = layoutParams3.height;
                    if (i14 == 0 || i15 == 0) {
                        ResolutionAnchor a = constraintWidget2.mo36797a(ConstraintAnchor.Type.LEFT).m37045a();
                        ResolutionAnchor a2 = constraintWidget2.mo36797a(ConstraintAnchor.Type.RIGHT).m37045a();
                        boolean z6 = (constraintWidget2.mo36797a(ConstraintAnchor.Type.LEFT).m37023g() == null || constraintWidget2.mo36797a(ConstraintAnchor.Type.RIGHT).m37023g() == null) ? false : true;
                        ResolutionAnchor a3 = constraintWidget2.mo36797a(ConstraintAnchor.Type.TOP).m37045a();
                        ResolutionAnchor a4 = constraintWidget2.mo36797a(ConstraintAnchor.Type.BOTTOM).m37045a();
                        childCount = childCount;
                        boolean z7 = (constraintWidget2.mo36797a(ConstraintAnchor.Type.TOP).m37023g() == null || constraintWidget2.mo36797a(ConstraintAnchor.Type.BOTTOM).m37023g() == null) ? false : true;
                        if (i14 != 0 || i15 != 0 || !z6 || !z7) {
                            i4 = i13;
                            boolean z8 = constraintLayout.f2325d.m36941av() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            boolean z9 = constraintLayout.f2325d.m36940aw() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            if (!z8) {
                                constraintWidget2.m36893v().m36744e();
                            }
                            if (!z9) {
                                constraintWidget2.m36891w().m36744e();
                            }
                            if (i14 == 0) {
                                if (!z8 || !constraintWidget2.m36902q() || !z6 || !a.m36741h() || !a2.m36741h()) {
                                    i5 = getChildMeasureSpec(i, paddingLeft, -2);
                                    z = true;
                                    z8 = false;
                                } else {
                                    i14 = (int) (a2.m36751d() - a.m36751d());
                                    constraintWidget2.m36893v().m36750a(i14);
                                    i5 = getChildMeasureSpec(i, paddingLeft, i14);
                                    z = false;
                                }
                            } else if (i14 == -1) {
                                i5 = getChildMeasureSpec(i, paddingLeft, -1);
                                z = false;
                            } else {
                                z = i14 == -2;
                                i5 = getChildMeasureSpec(i, paddingLeft, i14);
                            }
                            if (i15 == 0) {
                                if (!z9 || !constraintWidget2.m36900r() || !z7 || !a3.m36741h() || !a4.m36741h()) {
                                    i6 = getChildMeasureSpec(i2, paddingTop, -2);
                                    z3 = true;
                                    z2 = false;
                                } else {
                                    i15 = (int) (a4.m36751d() - a3.m36751d());
                                    constraintWidget2.m36891w().m36750a(i15);
                                    z2 = z9;
                                    i6 = getChildMeasureSpec(i2, paddingTop, i15);
                                    z3 = false;
                                }
                            } else if (i15 == -1) {
                                z2 = z9;
                                i6 = getChildMeasureSpec(i2, paddingTop, -1);
                                z3 = false;
                            } else {
                                z3 = i15 == -2;
                                z2 = z9;
                                i6 = getChildMeasureSpec(i2, paddingTop, i15);
                            }
                            childAt2.measure(i5, i6);
                            constraintLayout = this;
                            Metrics fVar2 = constraintLayout.f2323A;
                            if (fVar2 != null) {
                                j = 1;
                                fVar2.f1986a++;
                                i7 = -2;
                            } else {
                                j = 1;
                                i7 = -2;
                            }
                            constraintWidget2.m36930b(i14 == i7);
                            constraintWidget2.m36925c(i15 == i7);
                            int measuredWidth2 = childAt2.getMeasuredWidth();
                            int measuredHeight2 = childAt2.getMeasuredHeight();
                            constraintWidget2.m36899r(measuredWidth2);
                            constraintWidget2.m36898s(measuredHeight2);
                            if (z) {
                                constraintWidget2.m36892v(measuredWidth2);
                            }
                            if (z3) {
                                constraintWidget2.m36890w(measuredHeight2);
                            }
                            if (z8) {
                                constraintWidget2.m36893v().m36750a(measuredWidth2);
                            } else {
                                constraintWidget2.m36893v().m36749c();
                            }
                            if (z2) {
                                constraintWidget2.m36891w().m36750a(measuredHeight2);
                                layoutParams = layoutParams3;
                            } else {
                                constraintWidget2.m36891w().m36749c();
                                layoutParams = layoutParams3;
                            }
                            if (layoutParams.f2407ap && (baseline = childAt2.getBaseline()) != -1) {
                                constraintWidget2.m36886y(baseline);
                            }
                        } else {
                            i4 = i13;
                            j = 1;
                        }
                    } else {
                        i4 = i13;
                        childCount = childCount;
                        j = j;
                    }
                }
            }
            i13 = i4 + 1;
            i3 = 8;
        }
    }

    /* renamed from: a */
    public void m36711a(Metrics fVar) {
        this.f2323A = fVar;
        this.f2325d.m36830a(fVar);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        boolean z2;
        int i4;
        int i5;
        int baseline;
        int i6 = i;
        System.currentTimeMillis();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        this.f2325d.m36909l(paddingLeft);
        this.f2325d.m36908m(paddingTop);
        this.f2325d.m36917g(this.f2334r);
        this.f2325d.m36915h(this.f2335s);
        if (Build.VERSION.SDK_INT >= 17) {
            this.f2325d.m36815d(getLayoutDirection() == 1);
        }
        m36704c(i, i2);
        int M = this.f2325d.m36997M();
        int Q = this.f2325d.m36993Q();
        if (this.f2336t) {
            this.f2336t = false;
            m36709b();
            z = true;
        } else {
            z = false;
        }
        boolean z3 = (this.f2337u & 8) == 8;
        if (z3) {
            this.f2325d.m36824aG();
            this.f2325d.m36810j(M, Q);
            m36707b(i, i2);
        } else {
            m36716a(i, i2);
        }
        m36703d();
        if (getChildCount() > 0 && z) {
            Analyzer.m36876a(this.f2325d);
        }
        if (this.f2325d.f2208bb) {
            if (this.f2325d.f2209bc && mode == Integer.MIN_VALUE) {
                if (this.f2325d.f2211be < size) {
                    ConstraintWidgetContainer fVar = this.f2325d;
                    fVar.m36899r(fVar.f2211be);
                }
                this.f2325d.m36966a(ConstraintWidget.DimensionBehaviour.FIXED);
            }
            if (this.f2325d.f2210bd && mode2 == Integer.MIN_VALUE) {
                if (this.f2325d.f2212bf < size2) {
                    ConstraintWidgetContainer fVar2 = this.f2325d;
                    fVar2.m36898s(fVar2.f2212bf);
                }
                this.f2325d.m36933b(ConstraintWidget.DimensionBehaviour.FIXED);
            }
        }
        if ((this.f2337u & 32) == 32) {
            int M2 = this.f2325d.m36997M();
            int Q2 = this.f2325d.m36993Q();
            if (this.f2341y != M2 && mode == 1073741824) {
                Analyzer.m36873a(this.f2325d.f2207ba, 0, M2);
            }
            if (this.f2342z != Q2 && mode2 == 1073741824) {
                Analyzer.m36873a(this.f2325d.f2207ba, 1, Q2);
            }
            if (this.f2325d.f2209bc && this.f2325d.f2211be > size) {
                Analyzer.m36873a(this.f2325d.f2207ba, 0, size);
            }
            if (this.f2325d.f2210bd && this.f2325d.f2212bf > size2) {
                Analyzer.m36873a(this.f2325d.f2207ba, 1, size2);
            }
        }
        if (getChildCount() > 0) {
            m36710a("First pass");
        }
        int size3 = this.f2331o.size();
        int paddingBottom = paddingTop + getPaddingBottom();
        int paddingRight = paddingLeft + getPaddingRight();
        if (size3 > 0) {
            boolean z4 = this.f2325d.m36941av() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            boolean z5 = this.f2325d.m36940aw() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            int max = Math.max(this.f2325d.m36997M(), this.f2332p);
            int max2 = Math.max(this.f2325d.m36993Q(), this.f2333q);
            int i7 = 0;
            boolean z6 = false;
            int i8 = 0;
            while (i7 < size3) {
                ConstraintWidget constraintWidget = this.f2331o.get(i7);
                View view = (View) constraintWidget.m36950ak();
                if (view == null) {
                    M = M;
                    z6 = z6;
                    Q = Q;
                    i8 = i8;
                } else {
                    Q = Q;
                    LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                    M = M;
                    if (layoutParams.f2409ar) {
                        z6 = z6;
                        i8 = i8;
                    } else if (layoutParams.f2408aq) {
                        z6 = z6;
                        i8 = i8;
                    } else {
                        z6 = z6;
                        if (view.getVisibility() == 8) {
                            i8 = i8;
                        } else if (!z3 || !constraintWidget.m36893v().m36741h() || !constraintWidget.m36891w().m36741h()) {
                            if (layoutParams.width != -2 || !layoutParams.f2405an) {
                                i4 = View.MeasureSpec.makeMeasureSpec(constraintWidget.m36997M(), 1073741824);
                            } else {
                                i4 = getChildMeasureSpec(i6, paddingRight, layoutParams.width);
                            }
                            if (layoutParams.height != -2 || !layoutParams.f2406ao) {
                                i5 = View.MeasureSpec.makeMeasureSpec(constraintWidget.m36993Q(), 1073741824);
                            } else {
                                i5 = getChildMeasureSpec(i2, paddingBottom, layoutParams.height);
                            }
                            view.measure(i4, i5);
                            Metrics fVar3 = this.f2323A;
                            if (fVar3 != null) {
                                fVar3.f1987b++;
                            }
                            int measuredWidth = view.getMeasuredWidth();
                            int measuredHeight = view.getMeasuredHeight();
                            if (measuredWidth != constraintWidget.m36997M()) {
                                constraintWidget.m36899r(measuredWidth);
                                if (z3) {
                                    constraintWidget.m36893v().m36750a(measuredWidth);
                                }
                                if (z4 && constraintWidget.m36956ae() > max) {
                                    max = Math.max(max, constraintWidget.m36956ae() + constraintWidget.mo36797a(ConstraintAnchor.Type.RIGHT).m37025e());
                                }
                                z6 = true;
                            }
                            if (measuredHeight != constraintWidget.m36993Q()) {
                                constraintWidget.m36898s(measuredHeight);
                                if (z3) {
                                    constraintWidget.m36891w().m36750a(measuredHeight);
                                }
                                if (z5 && constraintWidget.m36955af() > max2) {
                                    max2 = Math.max(max2, constraintWidget.m36955af() + constraintWidget.mo36797a(ConstraintAnchor.Type.BOTTOM).m37025e());
                                }
                                z6 = true;
                            }
                            if (!(!layoutParams.f2407ap || (baseline = view.getBaseline()) == -1 || baseline == constraintWidget.m36951aj())) {
                                constraintWidget.m36886y(baseline);
                                z6 = true;
                            }
                            if (Build.VERSION.SDK_INT >= 11) {
                                i8 = combineMeasuredStates(i8, view.getMeasuredState());
                            }
                            i7++;
                            size3 = size3;
                            i6 = i;
                        } else {
                            i8 = i8;
                        }
                    }
                }
                i7++;
                size3 = size3;
                i6 = i;
            }
            i3 = i8;
            if (z6) {
                this.f2325d.m36899r(M);
                this.f2325d.m36898s(Q);
                if (z3) {
                    this.f2325d.m36823aH();
                }
                m36710a("2nd pass");
                if (this.f2325d.m36997M() < max) {
                    this.f2325d.m36899r(max);
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.f2325d.m36993Q() < max2) {
                    this.f2325d.m36898s(max2);
                    z2 = true;
                }
                if (z2) {
                    m36710a("3rd pass");
                }
            }
            for (int i9 = 0; i9 < size3; i9++) {
                ConstraintWidget constraintWidget2 = this.f2331o.get(i9);
                View view2 = (View) constraintWidget2.m36950ak();
                if (!(view2 == null || ((view2.getMeasuredWidth() == constraintWidget2.m36997M() && view2.getMeasuredHeight() == constraintWidget2.m36993Q()) || constraintWidget2.m37005E() == 8))) {
                    view2.measure(View.MeasureSpec.makeMeasureSpec(constraintWidget2.m36997M(), 1073741824), View.MeasureSpec.makeMeasureSpec(constraintWidget2.m36993Q(), 1073741824));
                    Metrics fVar4 = this.f2323A;
                    if (fVar4 != null) {
                        fVar4.f1987b++;
                    }
                }
            }
        } else {
            i3 = 0;
        }
        int M3 = this.f2325d.m36997M() + paddingRight;
        int Q3 = this.f2325d.m36993Q() + paddingBottom;
        if (Build.VERSION.SDK_INT >= 11) {
            int resolveSizeAndState = resolveSizeAndState(M3, i, i3);
            int resolveSizeAndState2 = resolveSizeAndState(Q3, i2, i3 << 16);
            int i10 = resolveSizeAndState & ViewCompat.f3798r;
            int i11 = resolveSizeAndState2 & ViewCompat.f3798r;
            int min = Math.min(this.f2334r, i10);
            int min2 = Math.min(this.f2335s, i11);
            if (this.f2325d.m36827aC()) {
                min |= 16777216;
            }
            if (this.f2325d.m36826aD()) {
                min2 |= 16777216;
            }
            setMeasuredDimension(min, min2);
            this.f2341y = min;
            this.f2342z = min2;
            return;
        }
        setMeasuredDimension(M3, Q3);
        this.f2341y = M3;
        this.f2342z = Q3;
    }

    /* renamed from: c */
    private void m36704c(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        getLayoutParams();
        if (mode == Integer.MIN_VALUE) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        } else if (mode != 0) {
            size = mode != 1073741824 ? 0 : Math.min(this.f2334r, size) - paddingLeft;
        } else {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            size = 0;
        }
        if (mode2 == Integer.MIN_VALUE) {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        } else if (mode2 != 0) {
            size2 = mode2 != 1073741824 ? 0 : Math.min(this.f2335s, size2) - paddingTop;
        } else {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            size2 = 0;
        }
        this.f2325d.m36896t(0);
        this.f2325d.m36894u(0);
        this.f2325d.m36966a(dimensionBehaviour);
        this.f2325d.m36899r(size);
        this.f2325d.m36933b(dimensionBehaviour2);
        this.f2325d.m36898s(size2);
        this.f2325d.m36896t((this.f2332p - getPaddingLeft()) - getPaddingRight());
        this.f2325d.m36894u((this.f2333q - getPaddingTop()) - getPaddingBottom());
    }

    /* renamed from: a */
    protected void m36710a(String str) {
        this.f2325d.mo36732aF();
        Metrics fVar = this.f2323A;
        if (fVar != null) {
            fVar.f1988c++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = layoutParams.f2390aD;
            if ((childAt.getVisibility() != 8 || layoutParams.f2408aq || layoutParams.f2409ar || isInEditMode) && !layoutParams.f2410as) {
                int S = constraintWidget.m36991S();
                int T = constraintWidget.m36990T();
                int M = constraintWidget.m36997M() + S;
                int Q = constraintWidget.m36993Q() + T;
                childAt.layout(S, T, M, Q);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(S, T, M, Q);
                }
            }
        }
        int size = this.f2330n.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.f2330n.get(i6).mo36695b(this);
            }
        }
    }

    public void setOptimizationLevel(int i) {
        this.f2325d.m36833E(i);
    }

    public int getOptimizationLevel() {
        return this.f2325d.m36828aB();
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

    public void setConstraintSet(ConstraintSet aVar) {
        this.f2338v = aVar;
    }

    /* renamed from: a */
    public View m36717a(int i) {
        return this.f2324c.get(i);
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
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i2 = (int) ((parseInt / 1080.0f) * width);
                        int i3 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(SupportMenu.f3362f);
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

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public static final int f2343a = 0;

        /* renamed from: b */
        public static final int f2344b = 0;

        /* renamed from: c */
        public static final int f2345c = -1;

        /* renamed from: d */
        public static final int f2346d = 0;

        /* renamed from: e */
        public static final int f2347e = 1;

        /* renamed from: f */
        public static final int f2348f = 1;

        /* renamed from: g */
        public static final int f2349g = 2;

        /* renamed from: h */
        public static final int f2350h = 3;

        /* renamed from: i */
        public static final int f2351i = 4;

        /* renamed from: j */
        public static final int f2352j = 5;

        /* renamed from: k */
        public static final int f2353k = 6;

        /* renamed from: l */
        public static final int f2354l = 7;

        /* renamed from: m */
        public static final int f2355m = 1;

        /* renamed from: n */
        public static final int f2356n = 0;

        /* renamed from: o */
        public static final int f2357o = 2;

        /* renamed from: p */
        public static final int f2358p = 0;

        /* renamed from: q */
        public static final int f2359q = 1;

        /* renamed from: r */
        public static final int f2360r = 2;

        /* renamed from: A */
        public int f2361A;

        /* renamed from: B */
        public int f2362B;

        /* renamed from: C */
        public int f2363C;

        /* renamed from: D */
        public int f2364D;

        /* renamed from: E */
        public int f2365E;

        /* renamed from: F */
        public int f2366F;

        /* renamed from: G */
        public float f2367G;

        /* renamed from: H */
        public int f2368H;

        /* renamed from: I */
        public int f2369I;

        /* renamed from: J */
        public int f2370J;

        /* renamed from: K */
        public int f2371K;

        /* renamed from: L */
        public int f2372L;

        /* renamed from: M */
        public int f2373M;

        /* renamed from: N */
        public int f2374N;

        /* renamed from: O */
        public int f2375O;

        /* renamed from: P */
        public int f2376P;

        /* renamed from: Q */
        public int f2377Q;

        /* renamed from: R */
        public float f2378R;

        /* renamed from: S */
        public float f2379S;

        /* renamed from: T */
        public String f2380T;

        /* renamed from: U */
        float f2381U;

        /* renamed from: V */
        int f2382V;

        /* renamed from: W */
        public float f2383W;

        /* renamed from: X */
        public float f2384X;

        /* renamed from: Y */
        public int f2385Y;

        /* renamed from: Z */
        public int f2386Z;

        /* renamed from: aA */
        int f2387aA;

        /* renamed from: aB */
        int f2388aB;

        /* renamed from: aC */
        float f2389aC;

        /* renamed from: aD */
        ConstraintWidget f2390aD;

        /* renamed from: aE */
        public boolean f2391aE;

        /* renamed from: aa */
        public int f2392aa;

        /* renamed from: ab */
        public int f2393ab;

        /* renamed from: ac */
        public int f2394ac;

        /* renamed from: ad */
        public int f2395ad;

        /* renamed from: ae */
        public int f2396ae;

        /* renamed from: af */
        public int f2397af;

        /* renamed from: ag */
        public float f2398ag;

        /* renamed from: ah */
        public float f2399ah;

        /* renamed from: ai */
        public int f2400ai;

        /* renamed from: aj */
        public int f2401aj;

        /* renamed from: ak */
        public int f2402ak;

        /* renamed from: al */
        public boolean f2403al;

        /* renamed from: am */
        public boolean f2404am;

        /* renamed from: an */
        boolean f2405an;

        /* renamed from: ao */
        boolean f2406ao;

        /* renamed from: ap */
        boolean f2407ap;

        /* renamed from: aq */
        boolean f2408aq;

        /* renamed from: ar */
        boolean f2409ar;

        /* renamed from: as */
        boolean f2410as;

        /* renamed from: at */
        int f2411at;

        /* renamed from: au */
        int f2412au;

        /* renamed from: av */
        int f2413av;

        /* renamed from: aw */
        int f2414aw;

        /* renamed from: ax */
        int f2415ax;

        /* renamed from: ay */
        int f2416ay;

        /* renamed from: az */
        float f2417az;

        /* renamed from: s */
        public int f2418s;

        /* renamed from: t */
        public int f2419t;

        /* renamed from: u */
        public float f2420u;

        /* renamed from: v */
        public int f2421v;

        /* renamed from: w */
        public int f2422w;

        /* renamed from: x */
        public int f2423x;

        /* renamed from: y */
        public int f2424y;

        /* renamed from: z */
        public int f2425z;

        /* renamed from: a */
        public void m36702a() {
            ConstraintWidget constraintWidget = this.f2390aD;
            if (constraintWidget != null) {
                constraintWidget.mo36723s();
            }
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f2418s = -1;
            this.f2419t = -1;
            this.f2420u = -1.0f;
            this.f2421v = -1;
            this.f2422w = -1;
            this.f2423x = -1;
            this.f2424y = -1;
            this.f2425z = -1;
            this.f2361A = -1;
            this.f2362B = -1;
            this.f2363C = -1;
            this.f2364D = -1;
            this.f2365E = -1;
            this.f2366F = 0;
            this.f2367G = 0.0f;
            this.f2368H = -1;
            this.f2369I = -1;
            this.f2370J = -1;
            this.f2371K = -1;
            this.f2372L = -1;
            this.f2373M = -1;
            this.f2374N = -1;
            this.f2375O = -1;
            this.f2376P = -1;
            this.f2377Q = -1;
            this.f2378R = 0.5f;
            this.f2379S = 0.5f;
            this.f2380T = null;
            this.f2381U = 0.0f;
            this.f2382V = 1;
            this.f2383W = -1.0f;
            this.f2384X = -1.0f;
            this.f2385Y = 0;
            this.f2386Z = 0;
            this.f2392aa = 0;
            this.f2393ab = 0;
            this.f2394ac = 0;
            this.f2395ad = 0;
            this.f2396ae = 0;
            this.f2397af = 0;
            this.f2398ag = 1.0f;
            this.f2399ah = 1.0f;
            this.f2400ai = -1;
            this.f2401aj = -1;
            this.f2402ak = -1;
            this.f2403al = false;
            this.f2404am = false;
            this.f2405an = true;
            this.f2406ao = true;
            this.f2407ap = false;
            this.f2408aq = false;
            this.f2409ar = false;
            this.f2410as = false;
            this.f2411at = -1;
            this.f2412au = -1;
            this.f2413av = -1;
            this.f2414aw = -1;
            this.f2415ax = -1;
            this.f2416ay = -1;
            this.f2417az = 0.5f;
            this.f2390aD = new ConstraintWidget();
            this.f2391aE = false;
            this.f2418s = layoutParams.f2418s;
            this.f2419t = layoutParams.f2419t;
            this.f2420u = layoutParams.f2420u;
            this.f2421v = layoutParams.f2421v;
            this.f2422w = layoutParams.f2422w;
            this.f2423x = layoutParams.f2423x;
            this.f2424y = layoutParams.f2424y;
            this.f2425z = layoutParams.f2425z;
            this.f2361A = layoutParams.f2361A;
            this.f2362B = layoutParams.f2362B;
            this.f2363C = layoutParams.f2363C;
            this.f2364D = layoutParams.f2364D;
            this.f2365E = layoutParams.f2365E;
            this.f2366F = layoutParams.f2366F;
            this.f2367G = layoutParams.f2367G;
            this.f2368H = layoutParams.f2368H;
            this.f2369I = layoutParams.f2369I;
            this.f2370J = layoutParams.f2370J;
            this.f2371K = layoutParams.f2371K;
            this.f2372L = layoutParams.f2372L;
            this.f2373M = layoutParams.f2373M;
            this.f2374N = layoutParams.f2374N;
            this.f2375O = layoutParams.f2375O;
            this.f2376P = layoutParams.f2376P;
            this.f2377Q = layoutParams.f2377Q;
            this.f2378R = layoutParams.f2378R;
            this.f2379S = layoutParams.f2379S;
            this.f2380T = layoutParams.f2380T;
            this.f2381U = layoutParams.f2381U;
            this.f2382V = layoutParams.f2382V;
            this.f2383W = layoutParams.f2383W;
            this.f2384X = layoutParams.f2384X;
            this.f2385Y = layoutParams.f2385Y;
            this.f2386Z = layoutParams.f2386Z;
            this.f2403al = layoutParams.f2403al;
            this.f2404am = layoutParams.f2404am;
            this.f2392aa = layoutParams.f2392aa;
            this.f2393ab = layoutParams.f2393ab;
            this.f2394ac = layoutParams.f2394ac;
            this.f2396ae = layoutParams.f2396ae;
            this.f2395ad = layoutParams.f2395ad;
            this.f2397af = layoutParams.f2397af;
            this.f2398ag = layoutParams.f2398ag;
            this.f2399ah = layoutParams.f2399ah;
            this.f2400ai = layoutParams.f2400ai;
            this.f2401aj = layoutParams.f2401aj;
            this.f2402ak = layoutParams.f2402ak;
            this.f2405an = layoutParams.f2405an;
            this.f2406ao = layoutParams.f2406ao;
            this.f2407ap = layoutParams.f2407ap;
            this.f2408aq = layoutParams.f2408aq;
            this.f2411at = layoutParams.f2411at;
            this.f2412au = layoutParams.f2412au;
            this.f2413av = layoutParams.f2413av;
            this.f2414aw = layoutParams.f2414aw;
            this.f2415ax = layoutParams.f2415ax;
            this.f2416ay = layoutParams.f2416ay;
            this.f2417az = layoutParams.f2417az;
            this.f2390aD = layoutParams.f2390aD;
        }

        /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$LayoutParams$a */
        /* loaded from: classes.dex */
        private static class C0311a {

            /* renamed from: A */
            public static final int f2426A = 26;

            /* renamed from: B */
            public static final int f2427B = 27;

            /* renamed from: C */
            public static final int f2428C = 28;

            /* renamed from: D */
            public static final int f2429D = 29;

            /* renamed from: E */
            public static final int f2430E = 30;

            /* renamed from: F */
            public static final int f2431F = 31;

            /* renamed from: G */
            public static final int f2432G = 32;

            /* renamed from: H */
            public static final int f2433H = 33;

            /* renamed from: I */
            public static final int f2434I = 34;

            /* renamed from: J */
            public static final int f2435J = 35;

            /* renamed from: K */
            public static final int f2436K = 36;

            /* renamed from: L */
            public static final int f2437L = 37;

            /* renamed from: M */
            public static final int f2438M = 38;

            /* renamed from: N */
            public static final int f2439N = 39;

            /* renamed from: O */
            public static final int f2440O = 40;

            /* renamed from: P */
            public static final int f2441P = 41;

            /* renamed from: Q */
            public static final int f2442Q = 42;

            /* renamed from: R */
            public static final int f2443R = 43;

            /* renamed from: S */
            public static final int f2444S = 44;

            /* renamed from: T */
            public static final int f2445T = 45;

            /* renamed from: U */
            public static final int f2446U = 46;

            /* renamed from: V */
            public static final int f2447V = 47;

            /* renamed from: W */
            public static final int f2448W = 48;

            /* renamed from: X */
            public static final int f2449X = 49;

            /* renamed from: Y */
            public static final int f2450Y = 50;

            /* renamed from: Z */
            public static final SparseIntArray f2451Z = new SparseIntArray();

            /* renamed from: a */
            public static final int f2452a = 0;

            /* renamed from: b */
            public static final int f2453b = 1;

            /* renamed from: c */
            public static final int f2454c = 2;

            /* renamed from: d */
            public static final int f2455d = 3;

            /* renamed from: e */
            public static final int f2456e = 4;

            /* renamed from: f */
            public static final int f2457f = 5;

            /* renamed from: g */
            public static final int f2458g = 6;

            /* renamed from: h */
            public static final int f2459h = 7;

            /* renamed from: i */
            public static final int f2460i = 8;

            /* renamed from: j */
            public static final int f2461j = 9;

            /* renamed from: k */
            public static final int f2462k = 10;

            /* renamed from: l */
            public static final int f2463l = 11;

            /* renamed from: m */
            public static final int f2464m = 12;

            /* renamed from: n */
            public static final int f2465n = 13;

            /* renamed from: o */
            public static final int f2466o = 14;

            /* renamed from: p */
            public static final int f2467p = 15;

            /* renamed from: q */
            public static final int f2468q = 16;

            /* renamed from: r */
            public static final int f2469r = 17;

            /* renamed from: s */
            public static final int f2470s = 18;

            /* renamed from: t */
            public static final int f2471t = 19;

            /* renamed from: u */
            public static final int f2472u = 20;

            /* renamed from: v */
            public static final int f2473v = 21;

            /* renamed from: w */
            public static final int f2474w = 22;

            /* renamed from: x */
            public static final int f2475x = 23;

            /* renamed from: y */
            public static final int f2476y = 24;

            /* renamed from: z */
            public static final int f2477z = 25;

            private C0311a() {
            }

            static {
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintCircle, 2);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_android_orientation, 1);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                f2451Z.append(C0312R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            int i;
            this.f2418s = -1;
            this.f2419t = -1;
            this.f2420u = -1.0f;
            this.f2421v = -1;
            this.f2422w = -1;
            this.f2423x = -1;
            this.f2424y = -1;
            this.f2425z = -1;
            this.f2361A = -1;
            this.f2362B = -1;
            this.f2363C = -1;
            this.f2364D = -1;
            this.f2365E = -1;
            this.f2366F = 0;
            this.f2367G = 0.0f;
            this.f2368H = -1;
            this.f2369I = -1;
            this.f2370J = -1;
            this.f2371K = -1;
            this.f2372L = -1;
            this.f2373M = -1;
            this.f2374N = -1;
            this.f2375O = -1;
            this.f2376P = -1;
            this.f2377Q = -1;
            this.f2378R = 0.5f;
            this.f2379S = 0.5f;
            this.f2380T = null;
            this.f2381U = 0.0f;
            this.f2382V = 1;
            this.f2383W = -1.0f;
            this.f2384X = -1.0f;
            this.f2385Y = 0;
            this.f2386Z = 0;
            this.f2392aa = 0;
            this.f2393ab = 0;
            this.f2394ac = 0;
            this.f2395ad = 0;
            this.f2396ae = 0;
            this.f2397af = 0;
            this.f2398ag = 1.0f;
            this.f2399ah = 1.0f;
            this.f2400ai = -1;
            this.f2401aj = -1;
            this.f2402ak = -1;
            this.f2403al = false;
            this.f2404am = false;
            this.f2405an = true;
            this.f2406ao = true;
            this.f2407ap = false;
            this.f2408aq = false;
            this.f2409ar = false;
            this.f2410as = false;
            this.f2411at = -1;
            this.f2412au = -1;
            this.f2413av = -1;
            this.f2414aw = -1;
            this.f2415ax = -1;
            this.f2416ay = -1;
            this.f2417az = 0.5f;
            this.f2390aD = new ConstraintWidget();
            this.f2391aE = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0312R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                switch (C0311a.f2451Z.get(index)) {
                    case 1:
                        this.f2402ak = obtainStyledAttributes.getInt(index, this.f2402ak);
                        break;
                    case 2:
                        this.f2365E = obtainStyledAttributes.getResourceId(index, this.f2365E);
                        if (this.f2365E == -1) {
                            this.f2365E = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f2366F = obtainStyledAttributes.getDimensionPixelSize(index, this.f2366F);
                        break;
                    case 4:
                        this.f2367G = obtainStyledAttributes.getFloat(index, this.f2367G) % 360.0f;
                        float f = this.f2367G;
                        if (f < 0.0f) {
                            this.f2367G = (360.0f - f) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f2418s = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2418s);
                        break;
                    case 6:
                        this.f2419t = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2419t);
                        break;
                    case 7:
                        this.f2420u = obtainStyledAttributes.getFloat(index, this.f2420u);
                        break;
                    case 8:
                        this.f2421v = obtainStyledAttributes.getResourceId(index, this.f2421v);
                        if (this.f2421v == -1) {
                            this.f2421v = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        this.f2422w = obtainStyledAttributes.getResourceId(index, this.f2422w);
                        if (this.f2422w == -1) {
                            this.f2422w = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        this.f2423x = obtainStyledAttributes.getResourceId(index, this.f2423x);
                        if (this.f2423x == -1) {
                            this.f2423x = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        this.f2424y = obtainStyledAttributes.getResourceId(index, this.f2424y);
                        if (this.f2424y == -1) {
                            this.f2424y = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        this.f2425z = obtainStyledAttributes.getResourceId(index, this.f2425z);
                        if (this.f2425z == -1) {
                            this.f2425z = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        this.f2361A = obtainStyledAttributes.getResourceId(index, this.f2361A);
                        if (this.f2361A == -1) {
                            this.f2361A = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        this.f2362B = obtainStyledAttributes.getResourceId(index, this.f2362B);
                        if (this.f2362B == -1) {
                            this.f2362B = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        this.f2363C = obtainStyledAttributes.getResourceId(index, this.f2363C);
                        if (this.f2363C == -1) {
                            this.f2363C = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        this.f2364D = obtainStyledAttributes.getResourceId(index, this.f2364D);
                        if (this.f2364D == -1) {
                            this.f2364D = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        this.f2368H = obtainStyledAttributes.getResourceId(index, this.f2368H);
                        if (this.f2368H == -1) {
                            this.f2368H = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        this.f2369I = obtainStyledAttributes.getResourceId(index, this.f2369I);
                        if (this.f2369I == -1) {
                            this.f2369I = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        this.f2370J = obtainStyledAttributes.getResourceId(index, this.f2370J);
                        if (this.f2370J == -1) {
                            this.f2370J = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        this.f2371K = obtainStyledAttributes.getResourceId(index, this.f2371K);
                        if (this.f2371K == -1) {
                            this.f2371K = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f2372L = obtainStyledAttributes.getDimensionPixelSize(index, this.f2372L);
                        break;
                    case 22:
                        this.f2373M = obtainStyledAttributes.getDimensionPixelSize(index, this.f2373M);
                        break;
                    case 23:
                        this.f2374N = obtainStyledAttributes.getDimensionPixelSize(index, this.f2374N);
                        break;
                    case 24:
                        this.f2375O = obtainStyledAttributes.getDimensionPixelSize(index, this.f2375O);
                        break;
                    case 25:
                        this.f2376P = obtainStyledAttributes.getDimensionPixelSize(index, this.f2376P);
                        break;
                    case 26:
                        this.f2377Q = obtainStyledAttributes.getDimensionPixelSize(index, this.f2377Q);
                        break;
                    case 27:
                        this.f2403al = obtainStyledAttributes.getBoolean(index, this.f2403al);
                        break;
                    case 28:
                        this.f2404am = obtainStyledAttributes.getBoolean(index, this.f2404am);
                        break;
                    case 29:
                        this.f2378R = obtainStyledAttributes.getFloat(index, this.f2378R);
                        break;
                    case 30:
                        this.f2379S = obtainStyledAttributes.getFloat(index, this.f2379S);
                        break;
                    case 31:
                        this.f2392aa = obtainStyledAttributes.getInt(index, 0);
                        if (this.f2392aa == 1) {
                            Log.e(ConstraintLayout.f2320k, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        this.f2393ab = obtainStyledAttributes.getInt(index, 0);
                        if (this.f2393ab == 1) {
                            Log.e(ConstraintLayout.f2320k, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 33:
                        try {
                            this.f2394ac = obtainStyledAttributes.getDimensionPixelSize(index, this.f2394ac);
                            break;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.f2394ac) == -2) {
                                this.f2394ac = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.f2396ae = obtainStyledAttributes.getDimensionPixelSize(index, this.f2396ae);
                            break;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.f2396ae) == -2) {
                                this.f2396ae = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.f2398ag = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f2398ag));
                        break;
                    case 36:
                        try {
                            this.f2395ad = obtainStyledAttributes.getDimensionPixelSize(index, this.f2395ad);
                            break;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.f2395ad) == -2) {
                                this.f2395ad = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.f2397af = obtainStyledAttributes.getDimensionPixelSize(index, this.f2397af);
                            break;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.f2397af) == -2) {
                                this.f2397af = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.f2399ah = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f2399ah));
                        break;
                    case 44:
                        this.f2380T = obtainStyledAttributes.getString(index);
                        this.f2381U = Float.NaN;
                        this.f2382V = -1;
                        String str = this.f2380T;
                        if (str != null) {
                            int length = str.length();
                            int indexOf = this.f2380T.indexOf(44);
                            if (indexOf <= 0 || indexOf >= length - 1) {
                                i = 0;
                            } else {
                                String substring = this.f2380T.substring(0, indexOf);
                                if (substring.equalsIgnoreCase(ExifInterface.f4743eh)) {
                                    this.f2382V = 0;
                                } else if (substring.equalsIgnoreCase("H")) {
                                    this.f2382V = 1;
                                }
                                i = indexOf + 1;
                            }
                            int indexOf2 = this.f2380T.indexOf(58);
                            if (indexOf2 < 0 || indexOf2 >= length - 1) {
                                String substring2 = this.f2380T.substring(i);
                                if (substring2.length() > 0) {
                                    this.f2381U = Float.parseFloat(substring2);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                String substring3 = this.f2380T.substring(i, indexOf2);
                                String substring4 = this.f2380T.substring(indexOf2 + 1);
                                if (substring3.length() > 0 && substring4.length() > 0) {
                                    try {
                                        float parseFloat = Float.parseFloat(substring3);
                                        float parseFloat2 = Float.parseFloat(substring4);
                                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                                            if (this.f2382V == 1) {
                                                this.f2381U = Math.abs(parseFloat2 / parseFloat);
                                                break;
                                            } else {
                                                this.f2381U = Math.abs(parseFloat / parseFloat2);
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
                        this.f2383W = obtainStyledAttributes.getFloat(index, this.f2383W);
                        break;
                    case 46:
                        this.f2384X = obtainStyledAttributes.getFloat(index, this.f2384X);
                        break;
                    case 47:
                        this.f2385Y = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 48:
                        this.f2386Z = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 49:
                        this.f2400ai = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2400ai);
                        break;
                    case 50:
                        this.f2401aj = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2401aj);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
            m36701b();
        }

        /* renamed from: b */
        public void m36701b() {
            this.f2408aq = false;
            this.f2405an = true;
            this.f2406ao = true;
            if (this.width == -2 && this.f2403al) {
                this.f2405an = false;
                this.f2392aa = 1;
            }
            if (this.height == -2 && this.f2404am) {
                this.f2406ao = false;
                this.f2393ab = 1;
            }
            if (this.width == 0 || this.width == -1) {
                this.f2405an = false;
                if (this.width == 0 && this.f2392aa == 1) {
                    this.width = -2;
                    this.f2403al = true;
                }
            }
            if (this.height == 0 || this.height == -1) {
                this.f2406ao = false;
                if (this.height == 0 && this.f2393ab == 1) {
                    this.height = -2;
                    this.f2404am = true;
                }
            }
            if (this.f2420u != -1.0f || this.f2418s != -1 || this.f2419t != -1) {
                this.f2408aq = true;
                this.f2405an = true;
                this.f2406ao = true;
                if (!(this.f2390aD instanceof Guideline)) {
                    this.f2390aD = new Guideline();
                }
                ((Guideline) this.f2390aD).m36799a(this.f2402ak);
            }
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f2418s = -1;
            this.f2419t = -1;
            this.f2420u = -1.0f;
            this.f2421v = -1;
            this.f2422w = -1;
            this.f2423x = -1;
            this.f2424y = -1;
            this.f2425z = -1;
            this.f2361A = -1;
            this.f2362B = -1;
            this.f2363C = -1;
            this.f2364D = -1;
            this.f2365E = -1;
            this.f2366F = 0;
            this.f2367G = 0.0f;
            this.f2368H = -1;
            this.f2369I = -1;
            this.f2370J = -1;
            this.f2371K = -1;
            this.f2372L = -1;
            this.f2373M = -1;
            this.f2374N = -1;
            this.f2375O = -1;
            this.f2376P = -1;
            this.f2377Q = -1;
            this.f2378R = 0.5f;
            this.f2379S = 0.5f;
            this.f2380T = null;
            this.f2381U = 0.0f;
            this.f2382V = 1;
            this.f2383W = -1.0f;
            this.f2384X = -1.0f;
            this.f2385Y = 0;
            this.f2386Z = 0;
            this.f2392aa = 0;
            this.f2393ab = 0;
            this.f2394ac = 0;
            this.f2395ad = 0;
            this.f2396ae = 0;
            this.f2397af = 0;
            this.f2398ag = 1.0f;
            this.f2399ah = 1.0f;
            this.f2400ai = -1;
            this.f2401aj = -1;
            this.f2402ak = -1;
            this.f2403al = false;
            this.f2404am = false;
            this.f2405an = true;
            this.f2406ao = true;
            this.f2407ap = false;
            this.f2408aq = false;
            this.f2409ar = false;
            this.f2410as = false;
            this.f2411at = -1;
            this.f2412au = -1;
            this.f2413av = -1;
            this.f2414aw = -1;
            this.f2415ax = -1;
            this.f2416ay = -1;
            this.f2417az = 0.5f;
            this.f2390aD = new ConstraintWidget();
            this.f2391aE = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2418s = -1;
            this.f2419t = -1;
            this.f2420u = -1.0f;
            this.f2421v = -1;
            this.f2422w = -1;
            this.f2423x = -1;
            this.f2424y = -1;
            this.f2425z = -1;
            this.f2361A = -1;
            this.f2362B = -1;
            this.f2363C = -1;
            this.f2364D = -1;
            this.f2365E = -1;
            this.f2366F = 0;
            this.f2367G = 0.0f;
            this.f2368H = -1;
            this.f2369I = -1;
            this.f2370J = -1;
            this.f2371K = -1;
            this.f2372L = -1;
            this.f2373M = -1;
            this.f2374N = -1;
            this.f2375O = -1;
            this.f2376P = -1;
            this.f2377Q = -1;
            this.f2378R = 0.5f;
            this.f2379S = 0.5f;
            this.f2380T = null;
            this.f2381U = 0.0f;
            this.f2382V = 1;
            this.f2383W = -1.0f;
            this.f2384X = -1.0f;
            this.f2385Y = 0;
            this.f2386Z = 0;
            this.f2392aa = 0;
            this.f2393ab = 0;
            this.f2394ac = 0;
            this.f2395ad = 0;
            this.f2396ae = 0;
            this.f2397af = 0;
            this.f2398ag = 1.0f;
            this.f2399ah = 1.0f;
            this.f2400ai = -1;
            this.f2401aj = -1;
            this.f2402ak = -1;
            this.f2403al = false;
            this.f2404am = false;
            this.f2405an = true;
            this.f2406ao = true;
            this.f2407ap = false;
            this.f2408aq = false;
            this.f2409ar = false;
            this.f2410as = false;
            this.f2411at = -1;
            this.f2412au = -1;
            this.f2413av = -1;
            this.f2414aw = -1;
            this.f2415ax = -1;
            this.f2416ay = -1;
            this.f2417az = 0.5f;
            this.f2390aD = new ConstraintWidget();
            this.f2391aE = false;
        }

        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        public void resolveLayoutDirection(int i) {
            int i2 = this.leftMargin;
            int i3 = this.rightMargin;
            super.resolveLayoutDirection(i);
            this.f2413av = -1;
            this.f2414aw = -1;
            this.f2411at = -1;
            this.f2412au = -1;
            this.f2415ax = -1;
            this.f2416ay = -1;
            this.f2415ax = this.f2372L;
            this.f2416ay = this.f2374N;
            this.f2417az = this.f2378R;
            this.f2387aA = this.f2418s;
            this.f2388aB = this.f2419t;
            this.f2389aC = this.f2420u;
            boolean z = false;
            if (1 == getLayoutDirection()) {
                int i4 = this.f2368H;
                if (i4 != -1) {
                    this.f2413av = i4;
                    z = true;
                } else {
                    int i5 = this.f2369I;
                    if (i5 != -1) {
                        this.f2414aw = i5;
                        z = true;
                    }
                }
                int i6 = this.f2370J;
                if (i6 != -1) {
                    this.f2412au = i6;
                    z = true;
                }
                int i7 = this.f2371K;
                if (i7 != -1) {
                    this.f2411at = i7;
                    z = true;
                }
                int i8 = this.f2376P;
                if (i8 != -1) {
                    this.f2416ay = i8;
                }
                int i9 = this.f2377Q;
                if (i9 != -1) {
                    this.f2415ax = i9;
                }
                if (z) {
                    this.f2417az = 1.0f - this.f2378R;
                }
                if (this.f2408aq && this.f2402ak == 1) {
                    float f = this.f2420u;
                    if (f != -1.0f) {
                        this.f2389aC = 1.0f - f;
                        this.f2387aA = -1;
                        this.f2388aB = -1;
                    } else {
                        int i10 = this.f2418s;
                        if (i10 != -1) {
                            this.f2388aB = i10;
                            this.f2387aA = -1;
                            this.f2389aC = -1.0f;
                        } else {
                            int i11 = this.f2419t;
                            if (i11 != -1) {
                                this.f2387aA = i11;
                                this.f2388aB = -1;
                                this.f2389aC = -1.0f;
                            }
                        }
                    }
                }
            } else {
                int i12 = this.f2368H;
                if (i12 != -1) {
                    this.f2412au = i12;
                }
                int i13 = this.f2369I;
                if (i13 != -1) {
                    this.f2411at = i13;
                }
                int i14 = this.f2370J;
                if (i14 != -1) {
                    this.f2413av = i14;
                }
                int i15 = this.f2371K;
                if (i15 != -1) {
                    this.f2414aw = i15;
                }
                int i16 = this.f2376P;
                if (i16 != -1) {
                    this.f2415ax = i16;
                }
                int i17 = this.f2377Q;
                if (i17 != -1) {
                    this.f2416ay = i17;
                }
            }
            if (this.f2370J == -1 && this.f2371K == -1 && this.f2369I == -1 && this.f2368H == -1) {
                int i18 = this.f2423x;
                if (i18 != -1) {
                    this.f2413av = i18;
                    if (this.rightMargin <= 0 && i3 > 0) {
                        this.rightMargin = i3;
                    }
                } else {
                    int i19 = this.f2424y;
                    if (i19 != -1) {
                        this.f2414aw = i19;
                        if (this.rightMargin <= 0 && i3 > 0) {
                            this.rightMargin = i3;
                        }
                    }
                }
                int i20 = this.f2421v;
                if (i20 != -1) {
                    this.f2411at = i20;
                    if (this.leftMargin <= 0 && i2 > 0) {
                        this.leftMargin = i2;
                        return;
                    }
                    return;
                }
                int i21 = this.f2422w;
                if (i21 != -1) {
                    this.f2412au = i21;
                    if (this.leftMargin <= 0 && i2 > 0) {
                        this.leftMargin = i2;
                    }
                }
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        this.f2336t = true;
        this.f2341y = -1;
        this.f2342z = -1;
        this.f2326e = -1;
        this.f2327f = -1;
        this.f2328g = 0;
        this.f2329h = 0;
    }
}
