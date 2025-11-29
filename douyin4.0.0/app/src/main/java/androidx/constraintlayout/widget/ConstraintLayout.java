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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.p018a.BasicMeasure;
import androidx.core.p026d.p027a.SupportMenu;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: a */
    private static final String f3460a = "ConstraintLayout";

    /* renamed from: ab */
    public static final String f3461ab = "ConstraintLayout-2.0.4";

    /* renamed from: ak */
    public static final int f3462ak = 0;

    /* renamed from: b */
    private static final boolean f3463b = true;

    /* renamed from: c */
    private static final boolean f3464c = false;

    /* renamed from: d */
    private static final boolean f3465d = false;

    /* renamed from: e */
    private static final boolean f3466e = false;

    /* renamed from: r */
    private ConstraintsChangedListener f3488r;

    /* renamed from: s */
    private Metrics f3489s;

    /* renamed from: ac */
    SparseArray<View> f3467ac = new SparseArray<>();

    /* renamed from: f */
    private ArrayList<ConstraintHelper> f3476f = new ArrayList<>(4);

    /* renamed from: ad */
    protected ConstraintWidgetContainer f3468ad = new ConstraintWidgetContainer();

    /* renamed from: g */
    private int f3477g = 0;

    /* renamed from: h */
    private int f3478h = 0;

    /* renamed from: i */
    private int f3479i = Integer.MAX_VALUE;

    /* renamed from: j */
    private int f3480j = Integer.MAX_VALUE;

    /* renamed from: ae */
    protected boolean f3469ae = true;

    /* renamed from: k */
    private int f3481k = 257;

    /* renamed from: l */
    private ConstraintSet f3482l = null;

    /* renamed from: af */
    protected ConstraintLayoutStates f3470af = null;

    /* renamed from: m */
    private int f3483m = -1;

    /* renamed from: n */
    private HashMap<String, Integer> f3484n = new HashMap<>();

    /* renamed from: o */
    private int f3485o = -1;

    /* renamed from: p */
    private int f3486p = -1;

    /* renamed from: ag */
    int f3471ag = -1;

    /* renamed from: ah */
    int f3472ah = -1;

    /* renamed from: ai */
    int f3473ai = 0;

    /* renamed from: aj */
    int f3474aj = 0;

    /* renamed from: q */
    private SparseArray<ConstraintWidget> f3487q = new SparseArray<>();

    /* renamed from: al */
    C0415a f3475al = new C0415a(this);

    /* renamed from: t */
    private int f3490t = 0;

    /* renamed from: u */
    private int f3491u = 0;

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: a */
    public void m40688a(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f3484n == null) {
                this.f3484n = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.f3484n.put(str, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    /* renamed from: a */
    public Object m40689a(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> hashMap = this.f3484n;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.f3484n.get(str);
    }

    public ConstraintLayout(@NonNull Context context) {
        super(context);
        m40686a((AttributeSet) null, 0, 0);
    }

    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m40686a(attributeSet, 0, 0);
    }

    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m40686a(attributeSet, i, 0);
    }

    @TargetApi(21)
    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m40686a(attributeSet, i, i2);
    }

    @Override // android.view.View
    public void setId(int i) {
        this.f3467ac.remove(getId());
        super.setId(i);
        this.f3467ac.put(getId(), this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$a */
    /* loaded from: classes.dex */
    public class C0415a implements BasicMeasure.AbstractC0397b {

        /* renamed from: a */
        ConstraintLayout f3631a;

        /* renamed from: b */
        int f3632b;

        /* renamed from: c */
        int f3633c;

        /* renamed from: d */
        int f3634d;

        /* renamed from: e */
        int f3635e;

        /* renamed from: f */
        int f3636f;

        /* renamed from: g */
        int f3637g;

        /* renamed from: a */
        public void m40664a(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f3632b = i3;
            this.f3633c = i4;
            this.f3634d = i5;
            this.f3635e = i6;
            this.f3636f = i;
            this.f3637g = i2;
        }

        public C0415a(ConstraintLayout constraintLayout) {
            this.f3631a = constraintLayout;
        }

        /* JADX WARN: Removed duplicated region for block: B:180:0x0291  */
        /* JADX WARN: Removed duplicated region for block: B:181:0x0298  */
        /* JADX WARN: Removed duplicated region for block: B:183:0x029e  */
        @Override // androidx.constraintlayout.solver.widgets.p018a.BasicMeasure.AbstractC0397b
        @android.annotation.SuppressLint({"WrongCall"})
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void mo40663a(androidx.constraintlayout.solver.widgets.ConstraintWidget r18, androidx.constraintlayout.solver.widgets.p018a.BasicMeasure.C0396a r19) {
            /*
                Method dump skipped, instructions count: 766
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.C0415a.mo40663a(androidx.constraintlayout.solver.widgets.ConstraintWidget, androidx.constraintlayout.solver.widgets.a.b$a):void");
        }

        /* renamed from: a */
        private boolean m40665a(int i, int i2, int i3) {
            if (i == i2) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i);
            View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
            }
            return false;
        }

        @Override // androidx.constraintlayout.solver.widgets.p018a.BasicMeasure.AbstractC0397b
        /* renamed from: a */
        public final void mo40666a() {
            int childCount = this.f3631a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.f3631a.getChildAt(i);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).m40656b(this.f3631a);
                }
            }
            int size = this.f3631a.f3476f.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    ((ConstraintHelper) this.f3631a.f3476f.get(i2)).m40695f(this.f3631a);
                }
            }
        }
    }

    /* renamed from: a */
    private void m40686a(AttributeSet attributeSet, int i, int i2) {
        this.f3468ad.m41103a(this);
        this.f3468ad.m40897a((BasicMeasure.AbstractC0397b) this.f3475al);
        this.f3467ac.put(getId(), this);
        this.f3482l = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416R.styleable.ConstraintLayout_Layout, i, i2);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = obtainStyledAttributes.getIndex(i3);
                if (index == C0416R.styleable.ConstraintLayout_Layout_android_minWidth) {
                    this.f3477g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3477g);
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_android_minHeight) {
                    this.f3478h = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3478h);
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_android_maxWidth) {
                    this.f3479i = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3479i);
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_android_maxHeight) {
                    this.f3480j = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3480j);
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.f3481k = obtainStyledAttributes.getInt(index, this.f3481k);
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            mo40675c(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f3470af = null;
                        }
                    }
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        this.f3482l = new ConstraintSet();
                        this.f3482l.m40550b(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f3482l = null;
                    }
                    this.f3483m = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f3468ad.m40904a(this.f3481k);
    }

    /* renamed from: c */
    protected void mo40675c(int i) {
        this.f3470af = new ConstraintLayoutStates(getContext(), this, i);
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
        ConstraintWidget a = m40685a(view);
        if ((view instanceof Guideline) && !(a instanceof Guideline)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.f3542aF = new Guideline();
            layoutParams.f3561ar = true;
            ((Guideline) layoutParams.f3542aF).m40806a(layoutParams.f3554ak);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.m40701c();
            ((LayoutParams) view.getLayoutParams()).f3562as = true;
            if (!this.f3476f.contains(constraintHelper)) {
                this.f3476f.add(constraintHelper);
            }
        }
        this.f3467ac.put(view.getId(), view);
        this.f3469ae = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewRemoved(view);
        }
        this.f3467ac.remove(view.getId());
        this.f3468ad.m40745c(m40685a(view));
        this.f3476f.remove(view);
        this.f3469ae = true;
    }

    public void setMinWidth(int i) {
        if (i != this.f3477g) {
            this.f3477g = i;
            requestLayout();
        }
    }

    public void setMinHeight(int i) {
        if (i != this.f3478h) {
            this.f3478h = i;
            requestLayout();
        }
    }

    public int getMinWidth() {
        return this.f3477g;
    }

    public int getMinHeight() {
        return this.f3478h;
    }

    public void setMaxWidth(int i) {
        if (i != this.f3479i) {
            this.f3479i = i;
            requestLayout();
        }
    }

    public void setMaxHeight(int i) {
        if (i != this.f3480j) {
            this.f3480j = i;
            requestLayout();
        }
    }

    public int getMaxWidth() {
        return this.f3479i;
    }

    public int getMaxHeight() {
        return this.f3480j;
    }

    /* renamed from: a */
    private boolean m40693a() {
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
            m40679b();
        }
        return z;
    }

    /* renamed from: b */
    private void m40679b() {
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ConstraintWidget a = m40685a(getChildAt(i));
            if (a != null) {
                a.mo40743w();
            }
        }
        if (isInEditMode) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    m40688a(0, resourceName, Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    m40678b(childAt.getId()).m41078b(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f3483m != -1) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt2 = getChildAt(i3);
                if (childAt2.getId() == this.f3483m && (childAt2 instanceof Constraints)) {
                    this.f3482l = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        ConstraintSet cVar = this.f3482l;
        if (cVar != null) {
            cVar.m40567a(this, true);
        }
        this.f3468ad.m40750aA();
        int size = this.f3476f.size();
        if (size > 0) {
            for (int i4 = 0; i4 < size; i4++) {
                this.f3476f.get(i4).m40697d(this);
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt3 = getChildAt(i5);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).m40657a(this);
            }
        }
        this.f3487q.clear();
        this.f3487q.put(0, this.f3468ad);
        this.f3487q.put(getId(), this.f3468ad);
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt4 = getChildAt(i6);
            this.f3487q.put(childAt4.getId(), m40685a(childAt4));
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt5 = getChildAt(i7);
            ConstraintWidget a2 = m40685a(childAt5);
            if (a2 != null) {
                LayoutParams layoutParams = (LayoutParams) childAt5.getLayoutParams();
                this.f3468ad.m40746b(a2);
                m40680a(isInEditMode, childAt5, a2, layoutParams, this.f3487q);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m40680a(boolean z, View view, ConstraintWidget constraintWidget, LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        int i;
        int i2;
        int i3;
        float f;
        int i4;
        float f2;
        ConstraintWidget constraintWidget2;
        ConstraintWidget constraintWidget3;
        ConstraintWidget constraintWidget4;
        ConstraintWidget constraintWidget5;
        layoutParams.m40668c();
        layoutParams.f3543aG = false;
        constraintWidget.m41051k(view.getVisibility());
        if (layoutParams.f3563at) {
            constraintWidget.m41067d(true);
            constraintWidget.m41051k(8);
        }
        constraintWidget.m41103a(view);
        if (view instanceof ConstraintHelper) {
            ((ConstraintHelper) view).mo40709a(constraintWidget, this.f3468ad.m40890as());
        }
        if (layoutParams.f3561ar) {
            Guideline fVar = (Guideline) constraintWidget;
            int i5 = layoutParams.f3539aC;
            int i6 = layoutParams.f3540aD;
            float f3 = layoutParams.f3541aE;
            if (Build.VERSION.SDK_INT < 17) {
                i5 = layoutParams.f3570s;
                i6 = layoutParams.f3571t;
                f3 = layoutParams.f3572u;
            }
            if (f3 != -1.0f) {
                fVar.m40792e(f3);
            } else if (i5 != -1) {
                fVar.m40811C(i5);
            } else if (i6 != -1) {
                fVar.m40809D(i6);
            }
        } else {
            int i7 = layoutParams.f3565av;
            int i8 = layoutParams.f3566aw;
            int i9 = layoutParams.f3567ax;
            int i10 = layoutParams.f3568ay;
            int i11 = layoutParams.f3569az;
            int i12 = layoutParams.f3537aA;
            float f4 = layoutParams.f3538aB;
            if (Build.VERSION.SDK_INT < 17) {
                i7 = layoutParams.f3573v;
                i4 = layoutParams.f3574w;
                int i13 = layoutParams.f3575x;
                int i14 = layoutParams.f3576y;
                int i15 = layoutParams.f3522L;
                int i16 = layoutParams.f3524N;
                float f5 = layoutParams.f3528R;
                if (i7 == -1 && i4 == -1) {
                    if (layoutParams.f3519I != -1) {
                        i7 = layoutParams.f3519I;
                    } else if (layoutParams.f3518H != -1) {
                        i4 = layoutParams.f3518H;
                    }
                }
                if (i13 == -1 && i14 == -1) {
                    if (layoutParams.f3520J != -1) {
                        i3 = layoutParams.f3520J;
                        i = i16;
                        i11 = i15;
                        i2 = i14;
                        f = f5;
                    } else if (layoutParams.f3521K != -1) {
                        i3 = i13;
                        i = i16;
                        i11 = i15;
                        i2 = layoutParams.f3521K;
                        f = f5;
                    }
                }
                i3 = i13;
                i = i16;
                i11 = i15;
                i2 = i14;
                f = f5;
            } else {
                i4 = i8;
                i = i12;
                i3 = i9;
                i2 = i10;
                f = f4;
            }
            if (layoutParams.f3515E != -1) {
                ConstraintWidget constraintWidget6 = sparseArray.get(layoutParams.f3515E);
                if (constraintWidget6 != null) {
                    constraintWidget.m41105a(constraintWidget6, layoutParams.f3517G, layoutParams.f3516F);
                }
            } else {
                if (i7 != -1) {
                    ConstraintWidget constraintWidget7 = sparseArray.get(i7);
                    if (constraintWidget7 != null) {
                        f2 = f;
                        constraintWidget.m41109a(ConstraintAnchor.Type.LEFT, constraintWidget7, ConstraintAnchor.Type.LEFT, layoutParams.leftMargin, i11);
                    } else {
                        f2 = f;
                    }
                } else {
                    f2 = f;
                    if (!(i4 == -1 || (constraintWidget5 = sparseArray.get(i4)) == null)) {
                        constraintWidget.m41109a(ConstraintAnchor.Type.LEFT, constraintWidget5, ConstraintAnchor.Type.RIGHT, layoutParams.leftMargin, i11);
                    }
                }
                if (i3 != -1) {
                    ConstraintWidget constraintWidget8 = sparseArray.get(i3);
                    if (constraintWidget8 != null) {
                        constraintWidget.m41109a(ConstraintAnchor.Type.RIGHT, constraintWidget8, ConstraintAnchor.Type.LEFT, layoutParams.rightMargin, i);
                    }
                } else if (!(i2 == -1 || (constraintWidget4 = sparseArray.get(i2)) == null)) {
                    constraintWidget.m41109a(ConstraintAnchor.Type.RIGHT, constraintWidget4, ConstraintAnchor.Type.RIGHT, layoutParams.rightMargin, i);
                }
                if (layoutParams.f3577z != -1) {
                    ConstraintWidget constraintWidget9 = sparseArray.get(layoutParams.f3577z);
                    if (constraintWidget9 != null) {
                        constraintWidget.m41109a(ConstraintAnchor.Type.TOP, constraintWidget9, ConstraintAnchor.Type.TOP, layoutParams.topMargin, layoutParams.f3523M);
                    }
                } else if (!(layoutParams.f3511A == -1 || (constraintWidget3 = sparseArray.get(layoutParams.f3511A)) == null)) {
                    constraintWidget.m41109a(ConstraintAnchor.Type.TOP, constraintWidget3, ConstraintAnchor.Type.BOTTOM, layoutParams.topMargin, layoutParams.f3523M);
                }
                if (layoutParams.f3512B != -1) {
                    ConstraintWidget constraintWidget10 = sparseArray.get(layoutParams.f3512B);
                    if (constraintWidget10 != null) {
                        constraintWidget.m41109a(ConstraintAnchor.Type.BOTTOM, constraintWidget10, ConstraintAnchor.Type.TOP, layoutParams.bottomMargin, layoutParams.f3525O);
                    }
                } else if (!(layoutParams.f3513C == -1 || (constraintWidget2 = sparseArray.get(layoutParams.f3513C)) == null)) {
                    constraintWidget.m41109a(ConstraintAnchor.Type.BOTTOM, constraintWidget2, ConstraintAnchor.Type.BOTTOM, layoutParams.bottomMargin, layoutParams.f3525O);
                }
                if (layoutParams.f3514D != -1) {
                    View view2 = this.f3467ac.get(layoutParams.f3514D);
                    ConstraintWidget constraintWidget11 = sparseArray.get(layoutParams.f3514D);
                    if (!(constraintWidget11 == null || view2 == null || !(view2.getLayoutParams() instanceof LayoutParams))) {
                        LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
                        layoutParams.f3560aq = true;
                        layoutParams2.f3560aq = true;
                        constraintWidget.mo40804a(ConstraintAnchor.Type.BASELINE).m41173a(constraintWidget11.mo40804a(ConstraintAnchor.Type.BASELINE), 0, -1, true);
                        constraintWidget.m41072c(true);
                        layoutParams2.f3542aF.m41072c(true);
                        constraintWidget.mo40804a(ConstraintAnchor.Type.TOP).m41155l();
                        constraintWidget.mo40804a(ConstraintAnchor.Type.BOTTOM).m41155l();
                    }
                }
                if (f2 >= 0.0f) {
                    constraintWidget.m41124a(f2);
                }
                if (layoutParams.f3529S >= 0.0f) {
                    constraintWidget.m41082b(layoutParams.f3529S);
                }
            }
            if (z && !(layoutParams.f3552ai == -1 && layoutParams.f3553aj == -1)) {
                constraintWidget.m41068d(layoutParams.f3552ai, layoutParams.f3553aj);
            }
            if (layoutParams.f3558ao) {
                constraintWidget.m41106a(ConstraintWidget.DimensionBehaviour.FIXED);
                constraintWidget.m41041p(layoutParams.width);
                if (layoutParams.width == -2) {
                    constraintWidget.m41106a(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                }
            } else if (layoutParams.width == -1) {
                if (layoutParams.f3555al) {
                    constraintWidget.m41106a(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                } else {
                    constraintWidget.m41106a(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
                }
                constraintWidget.mo40804a(ConstraintAnchor.Type.LEFT).f2970d = layoutParams.leftMargin;
                constraintWidget.mo40804a(ConstraintAnchor.Type.RIGHT).f2970d = layoutParams.rightMargin;
            } else {
                constraintWidget.m41106a(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                constraintWidget.m41041p(0);
            }
            if (layoutParams.f3559ap) {
                constraintWidget.m41079b(ConstraintWidget.DimensionBehaviour.FIXED);
                constraintWidget.m41039q(layoutParams.height);
                if (layoutParams.height == -2) {
                    constraintWidget.m41079b(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                }
            } else if (layoutParams.height == -1) {
                if (layoutParams.f3556am) {
                    constraintWidget.m41079b(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                } else {
                    constraintWidget.m41079b(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
                }
                constraintWidget.mo40804a(ConstraintAnchor.Type.TOP).f2970d = layoutParams.topMargin;
                constraintWidget.mo40804a(ConstraintAnchor.Type.BOTTOM).f2970d = layoutParams.bottomMargin;
            } else {
                constraintWidget.m41079b(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                constraintWidget.m41039q(0);
            }
            constraintWidget.m41073c(layoutParams.f3530T);
            constraintWidget.m41076c(layoutParams.f3533W);
            constraintWidget.m41070d(layoutParams.f3534X);
            constraintWidget.m41028w(layoutParams.f3535Y);
            constraintWidget.m41026x(layoutParams.f3536Z);
            constraintWidget.m41119a(layoutParams.f3544aa, layoutParams.f3546ac, layoutParams.f3548ae, layoutParams.f3550ag);
            constraintWidget.m41080b(layoutParams.f3545ab, layoutParams.f3547ad, layoutParams.f3549af, layoutParams.f3551ah);
        }
    }

    /* renamed from: b */
    private final ConstraintWidget m40678b(int i) {
        if (i == 0) {
            return this.f3468ad;
        }
        View view = this.f3467ac.get(i);
        if (view == null && (view = findViewById(i)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.f3468ad;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f3542aF;
    }

    /* renamed from: a */
    public final ConstraintWidget m40685a(View view) {
        if (view == this) {
            return this.f3468ad;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f3542aF;
    }

    /* renamed from: a */
    public void m40684a(Metrics fVar) {
        this.f3489s = fVar;
        this.f3468ad.m40901a(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m40683a(ConstraintWidgetContainer dVar, int i, int i2, int i3) {
        int i4;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int max = Math.max(0, getPaddingTop());
        int max2 = Math.max(0, getPaddingBottom());
        int i5 = max + max2;
        int paddingWidth = getPaddingWidth();
        this.f3475al.m40664a(i2, i3, max, max2, paddingWidth, i5);
        if (Build.VERSION.SDK_INT >= 17) {
            i4 = Math.max(0, getPaddingStart());
            int max3 = Math.max(0, getPaddingEnd());
            if (i4 <= 0 && max3 <= 0) {
                i4 = Math.max(0, getPaddingLeft());
            } else if (m40673j()) {
                i4 = max3;
            }
        } else {
            i4 = Math.max(0, getPaddingLeft());
        }
        int i6 = size - paddingWidth;
        int i7 = size2 - i5;
        m40682a(dVar, mode, i6, mode2, i7);
        dVar.m40903a(i, mode, i6, mode2, i7, this.f3485o, this.f3486p, i4, max);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m40690a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        int i5 = this.f3475al.f3635e;
        int i6 = i3 + this.f3475al.f3634d;
        int i7 = i4 + i5;
        if (Build.VERSION.SDK_INT >= 11) {
            int resolveSizeAndState = resolveSizeAndState(i6, i, 0);
            int resolveSizeAndState2 = resolveSizeAndState(i7, i2, 0);
            int i8 = resolveSizeAndState & ViewCompat.f5178r;
            int i9 = resolveSizeAndState2 & ViewCompat.f5178r;
            int min = Math.min(this.f3479i, i8);
            int min2 = Math.min(this.f3480j, i9);
            if (z) {
                min |= 16777216;
            }
            if (z2) {
                min2 |= 16777216;
            }
            setMeasuredDimension(min, min2);
            this.f3485o = min;
            this.f3486p = min2;
            return;
        }
        setMeasuredDimension(i6, i7);
        this.f3485o = i6;
        this.f3486p = i7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.f3469ae) {
            int childCount = getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    break;
                } else if (getChildAt(i3).isLayoutRequested()) {
                    this.f3469ae = true;
                    break;
                } else {
                    i3++;
                }
            }
        }
        if (!this.f3469ae) {
            if (this.f3490t == i && this.f3491u == i2) {
                m40690a(i, i2, this.f3468ad.m41142I(), this.f3468ad.m41139L(), this.f3468ad.m40892aq(), this.f3468ad.m40891ar());
                return;
            } else if (this.f3490t == i && View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && View.MeasureSpec.getMode(this.f3491u) == Integer.MIN_VALUE && View.MeasureSpec.getSize(i2) >= this.f3468ad.m41139L()) {
                this.f3490t = i;
                this.f3491u = i2;
                m40690a(i, i2, this.f3468ad.m41142I(), this.f3468ad.m41139L(), this.f3468ad.m40892aq(), this.f3468ad.m40891ar());
                return;
            }
        }
        this.f3490t = i;
        this.f3491u = i2;
        this.f3468ad.m40868i(m40673j());
        if (this.f3469ae) {
            this.f3469ae = false;
            if (m40693a()) {
                this.f3468ad.m40872g();
            }
        }
        m40683a(this.f3468ad, this.f3481k, i, i2);
        m40690a(i, i2, this.f3468ad.m41142I(), this.f3468ad.m41139L(), this.f3468ad.m40892aq(), this.f3468ad.m40891ar());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public boolean m40673j() {
        if (Build.VERSION.SDK_INT < 17) {
            return false;
        }
        return ((getContext().getApplicationInfo().flags & 4194304) != 0) && 1 == getLayoutDirection();
    }

    private int getPaddingWidth() {
        int i = 0;
        int max = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        if (Build.VERSION.SDK_INT >= 17) {
            i = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        }
        return i > 0 ? i : max;
    }

    /* renamed from: a */
    protected void m40682a(ConstraintWidgetContainer dVar, int i, int i2, int i3, int i4) {
        int i5 = this.f3475al.f3635e;
        int i6 = this.f3475al.f3634d;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        int childCount = getChildCount();
        if (i == Integer.MIN_VALUE) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i2 = Math.max(0, this.f3477g);
            }
        } else if (i != 0) {
            i2 = i != 1073741824 ? 0 : Math.min(this.f3479i - i6, i2);
        } else {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            i2 = childCount == 0 ? Math.max(0, this.f3477g) : 0;
        }
        if (i3 == Integer.MIN_VALUE) {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i4 = Math.max(0, this.f3478h);
            }
        } else if (i3 != 0) {
            i4 = i3 != 1073741824 ? 0 : Math.min(this.f3480j - i5, i4);
        } else {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            i4 = childCount == 0 ? Math.max(0, this.f3478h) : 0;
        }
        if (!(i2 == dVar.m41142I() && i4 == dVar.m41139L())) {
            dVar.m40879c();
        }
        dVar.m41045n(0);
        dVar.m41043o(0);
        dVar.m41058h(this.f3479i - i6);
        dVar.m41056i(this.f3480j - i5);
        dVar.m41037r(0);
        dVar.m41035s(0);
        dVar.m41106a(dimensionBehaviour);
        dVar.m41041p(i2);
        dVar.m41079b(dimensionBehaviour2);
        dVar.m41039q(i4);
        dVar.m41037r(this.f3477g - i6);
        dVar.m41035s(this.f3478h - i5);
    }

    /* renamed from: a */
    public void mo40691a(int i, int i2, int i3) {
        ConstraintLayoutStates aVar = this.f3470af;
        if (aVar != null) {
            aVar.m40649b(i, i2, i3);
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
            ConstraintWidget constraintWidget = layoutParams.f3542aF;
            if ((childAt.getVisibility() != 8 || layoutParams.f3561ar || layoutParams.f3562as || layoutParams.f3564au || isInEditMode) && !layoutParams.f3563at) {
                int G = constraintWidget.m41144G();
                int H = constraintWidget.m41143H();
                int I = constraintWidget.m41142I() + G;
                int L = constraintWidget.m41139L() + H;
                childAt.layout(G, H, I, L);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(G, H, I, L);
                }
            }
        }
        int size = this.f3476f.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.f3476f.get(i6).mo40659b(this);
            }
        }
    }

    public void setOptimizationLevel(int i) {
        this.f3481k = i;
        this.f3468ad.m40904a(i);
    }

    public int getOptimizationLevel() {
        return this.f3468ad.m40869i();
    }

    /* renamed from: a */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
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

    public void setConstraintSet(ConstraintSet cVar) {
        this.f3482l = cVar;
    }

    /* renamed from: g */
    public View m40674g(int i) {
        return this.f3467ac.get(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.f3476f;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                this.f3476f.get(i).mo40707a(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (!(childAt.getVisibility() == 8 || (tag = childAt.getTag()) == null || !(tag instanceof String))) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i3 = (int) ((parseInt / 1080.0f) * width);
                        int i4 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(SupportMenu.f4723f);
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

    public void setOnConstraintsChanged(ConstraintsChangedListener dVar) {
        this.f3488r = dVar;
        ConstraintLayoutStates aVar = this.f3470af;
        if (aVar != null) {
            aVar.m40650a(dVar);
        }
    }

    /* renamed from: a */
    public void mo40692a(int i) {
        if (i != 0) {
            try {
                this.f3470af = new ConstraintLayoutStates(getContext(), this, i);
            } catch (Resources.NotFoundException unused) {
                this.f3470af = null;
            }
        } else {
            this.f3470af = null;
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public static final int f3493a = 0;

        /* renamed from: b */
        public static final int f3494b = 0;

        /* renamed from: c */
        public static final int f3495c = -1;

        /* renamed from: d */
        public static final int f3496d = 0;

        /* renamed from: e */
        public static final int f3497e = 1;

        /* renamed from: f */
        public static final int f3498f = 1;

        /* renamed from: g */
        public static final int f3499g = 2;

        /* renamed from: h */
        public static final int f3500h = 3;

        /* renamed from: i */
        public static final int f3501i = 4;

        /* renamed from: j */
        public static final int f3502j = 5;

        /* renamed from: k */
        public static final int f3503k = 6;

        /* renamed from: l */
        public static final int f3504l = 7;

        /* renamed from: m */
        public static final int f3505m = 1;

        /* renamed from: n */
        public static final int f3506n = 0;

        /* renamed from: o */
        public static final int f3507o = 2;

        /* renamed from: p */
        public static final int f3508p = 0;

        /* renamed from: q */
        public static final int f3509q = 1;

        /* renamed from: r */
        public static final int f3510r = 2;

        /* renamed from: A */
        public int f3511A;

        /* renamed from: B */
        public int f3512B;

        /* renamed from: C */
        public int f3513C;

        /* renamed from: D */
        public int f3514D;

        /* renamed from: E */
        public int f3515E;

        /* renamed from: F */
        public int f3516F;

        /* renamed from: G */
        public float f3517G;

        /* renamed from: H */
        public int f3518H;

        /* renamed from: I */
        public int f3519I;

        /* renamed from: J */
        public int f3520J;

        /* renamed from: K */
        public int f3521K;

        /* renamed from: L */
        public int f3522L;

        /* renamed from: M */
        public int f3523M;

        /* renamed from: N */
        public int f3524N;

        /* renamed from: O */
        public int f3525O;

        /* renamed from: P */
        public int f3526P;

        /* renamed from: Q */
        public int f3527Q;

        /* renamed from: R */
        public float f3528R;

        /* renamed from: S */
        public float f3529S;

        /* renamed from: T */
        public String f3530T;

        /* renamed from: U */
        float f3531U;

        /* renamed from: V */
        int f3532V;

        /* renamed from: W */
        public float f3533W;

        /* renamed from: X */
        public float f3534X;

        /* renamed from: Y */
        public int f3535Y;

        /* renamed from: Z */
        public int f3536Z;

        /* renamed from: aA */
        int f3537aA;

        /* renamed from: aB */
        float f3538aB;

        /* renamed from: aC */
        int f3539aC;

        /* renamed from: aD */
        int f3540aD;

        /* renamed from: aE */
        float f3541aE;

        /* renamed from: aF */
        ConstraintWidget f3542aF;

        /* renamed from: aG */
        public boolean f3543aG;

        /* renamed from: aa */
        public int f3544aa;

        /* renamed from: ab */
        public int f3545ab;

        /* renamed from: ac */
        public int f3546ac;

        /* renamed from: ad */
        public int f3547ad;

        /* renamed from: ae */
        public int f3548ae;

        /* renamed from: af */
        public int f3549af;

        /* renamed from: ag */
        public float f3550ag;

        /* renamed from: ah */
        public float f3551ah;

        /* renamed from: ai */
        public int f3552ai;

        /* renamed from: aj */
        public int f3553aj;

        /* renamed from: ak */
        public int f3554ak;

        /* renamed from: al */
        public boolean f3555al;

        /* renamed from: am */
        public boolean f3556am;

        /* renamed from: an */
        public String f3557an;

        /* renamed from: ao */
        boolean f3558ao;

        /* renamed from: ap */
        boolean f3559ap;

        /* renamed from: aq */
        boolean f3560aq;

        /* renamed from: ar */
        boolean f3561ar;

        /* renamed from: as */
        boolean f3562as;

        /* renamed from: at */
        boolean f3563at;

        /* renamed from: au */
        boolean f3564au;

        /* renamed from: av */
        int f3565av;

        /* renamed from: aw */
        int f3566aw;

        /* renamed from: ax */
        int f3567ax;

        /* renamed from: ay */
        int f3568ay;

        /* renamed from: az */
        int f3569az;

        /* renamed from: s */
        public int f3570s;

        /* renamed from: t */
        public int f3571t;

        /* renamed from: u */
        public float f3572u;

        /* renamed from: v */
        public int f3573v;

        /* renamed from: w */
        public int f3574w;

        /* renamed from: x */
        public int f3575x;

        /* renamed from: y */
        public int f3576y;

        /* renamed from: z */
        public int f3577z;

        /* renamed from: a */
        public ConstraintWidget m40671a() {
            return this.f3542aF;
        }

        /* renamed from: a */
        public void m40670a(String str) {
            this.f3542aF.m41078b(str);
        }

        /* renamed from: b */
        public void m40669b() {
            ConstraintWidget constraintWidget = this.f3542aF;
            if (constraintWidget != null) {
                constraintWidget.mo40743w();
            }
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f3570s = -1;
            this.f3571t = -1;
            this.f3572u = -1.0f;
            this.f3573v = -1;
            this.f3574w = -1;
            this.f3575x = -1;
            this.f3576y = -1;
            this.f3577z = -1;
            this.f3511A = -1;
            this.f3512B = -1;
            this.f3513C = -1;
            this.f3514D = -1;
            this.f3515E = -1;
            this.f3516F = 0;
            this.f3517G = 0.0f;
            this.f3518H = -1;
            this.f3519I = -1;
            this.f3520J = -1;
            this.f3521K = -1;
            this.f3522L = -1;
            this.f3523M = -1;
            this.f3524N = -1;
            this.f3525O = -1;
            this.f3526P = -1;
            this.f3527Q = -1;
            this.f3528R = 0.5f;
            this.f3529S = 0.5f;
            this.f3530T = null;
            this.f3531U = 0.0f;
            this.f3532V = 1;
            this.f3533W = -1.0f;
            this.f3534X = -1.0f;
            this.f3535Y = 0;
            this.f3536Z = 0;
            this.f3544aa = 0;
            this.f3545ab = 0;
            this.f3546ac = 0;
            this.f3547ad = 0;
            this.f3548ae = 0;
            this.f3549af = 0;
            this.f3550ag = 1.0f;
            this.f3551ah = 1.0f;
            this.f3552ai = -1;
            this.f3553aj = -1;
            this.f3554ak = -1;
            this.f3555al = false;
            this.f3556am = false;
            this.f3557an = null;
            this.f3558ao = true;
            this.f3559ap = true;
            this.f3560aq = false;
            this.f3561ar = false;
            this.f3562as = false;
            this.f3563at = false;
            this.f3564au = false;
            this.f3565av = -1;
            this.f3566aw = -1;
            this.f3567ax = -1;
            this.f3568ay = -1;
            this.f3569az = -1;
            this.f3537aA = -1;
            this.f3538aB = 0.5f;
            this.f3542aF = new ConstraintWidget();
            this.f3543aG = false;
            this.f3570s = layoutParams.f3570s;
            this.f3571t = layoutParams.f3571t;
            this.f3572u = layoutParams.f3572u;
            this.f3573v = layoutParams.f3573v;
            this.f3574w = layoutParams.f3574w;
            this.f3575x = layoutParams.f3575x;
            this.f3576y = layoutParams.f3576y;
            this.f3577z = layoutParams.f3577z;
            this.f3511A = layoutParams.f3511A;
            this.f3512B = layoutParams.f3512B;
            this.f3513C = layoutParams.f3513C;
            this.f3514D = layoutParams.f3514D;
            this.f3515E = layoutParams.f3515E;
            this.f3516F = layoutParams.f3516F;
            this.f3517G = layoutParams.f3517G;
            this.f3518H = layoutParams.f3518H;
            this.f3519I = layoutParams.f3519I;
            this.f3520J = layoutParams.f3520J;
            this.f3521K = layoutParams.f3521K;
            this.f3522L = layoutParams.f3522L;
            this.f3523M = layoutParams.f3523M;
            this.f3524N = layoutParams.f3524N;
            this.f3525O = layoutParams.f3525O;
            this.f3526P = layoutParams.f3526P;
            this.f3527Q = layoutParams.f3527Q;
            this.f3528R = layoutParams.f3528R;
            this.f3529S = layoutParams.f3529S;
            this.f3530T = layoutParams.f3530T;
            this.f3531U = layoutParams.f3531U;
            this.f3532V = layoutParams.f3532V;
            this.f3533W = layoutParams.f3533W;
            this.f3534X = layoutParams.f3534X;
            this.f3535Y = layoutParams.f3535Y;
            this.f3536Z = layoutParams.f3536Z;
            this.f3555al = layoutParams.f3555al;
            this.f3556am = layoutParams.f3556am;
            this.f3544aa = layoutParams.f3544aa;
            this.f3545ab = layoutParams.f3545ab;
            this.f3546ac = layoutParams.f3546ac;
            this.f3548ae = layoutParams.f3548ae;
            this.f3547ad = layoutParams.f3547ad;
            this.f3549af = layoutParams.f3549af;
            this.f3550ag = layoutParams.f3550ag;
            this.f3551ah = layoutParams.f3551ah;
            this.f3552ai = layoutParams.f3552ai;
            this.f3553aj = layoutParams.f3553aj;
            this.f3554ak = layoutParams.f3554ak;
            this.f3558ao = layoutParams.f3558ao;
            this.f3559ap = layoutParams.f3559ap;
            this.f3560aq = layoutParams.f3560aq;
            this.f3561ar = layoutParams.f3561ar;
            this.f3565av = layoutParams.f3565av;
            this.f3566aw = layoutParams.f3566aw;
            this.f3567ax = layoutParams.f3567ax;
            this.f3568ay = layoutParams.f3568ay;
            this.f3569az = layoutParams.f3569az;
            this.f3537aA = layoutParams.f3537aA;
            this.f3538aB = layoutParams.f3538aB;
            this.f3557an = layoutParams.f3557an;
            this.f3542aF = layoutParams.f3542aF;
        }

        /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$LayoutParams$a */
        /* loaded from: classes.dex */
        private static class C0414a {

            /* renamed from: A */
            public static final int f3578A = 26;

            /* renamed from: B */
            public static final int f3579B = 27;

            /* renamed from: C */
            public static final int f3580C = 28;

            /* renamed from: D */
            public static final int f3581D = 29;

            /* renamed from: E */
            public static final int f3582E = 30;

            /* renamed from: F */
            public static final int f3583F = 31;

            /* renamed from: G */
            public static final int f3584G = 32;

            /* renamed from: H */
            public static final int f3585H = 33;

            /* renamed from: I */
            public static final int f3586I = 34;

            /* renamed from: J */
            public static final int f3587J = 35;

            /* renamed from: K */
            public static final int f3588K = 36;

            /* renamed from: L */
            public static final int f3589L = 37;

            /* renamed from: M */
            public static final int f3590M = 38;

            /* renamed from: N */
            public static final int f3591N = 39;

            /* renamed from: O */
            public static final int f3592O = 40;

            /* renamed from: P */
            public static final int f3593P = 41;

            /* renamed from: Q */
            public static final int f3594Q = 42;

            /* renamed from: R */
            public static final int f3595R = 43;

            /* renamed from: S */
            public static final int f3596S = 44;

            /* renamed from: T */
            public static final int f3597T = 45;

            /* renamed from: U */
            public static final int f3598U = 46;

            /* renamed from: V */
            public static final int f3599V = 47;

            /* renamed from: W */
            public static final int f3600W = 48;

            /* renamed from: X */
            public static final int f3601X = 49;

            /* renamed from: Y */
            public static final int f3602Y = 50;

            /* renamed from: Z */
            public static final int f3603Z = 51;

            /* renamed from: a */
            public static final int f3604a = 0;

            /* renamed from: aa */
            public static final SparseIntArray f3605aa = new SparseIntArray();

            /* renamed from: b */
            public static final int f3606b = 1;

            /* renamed from: c */
            public static final int f3607c = 2;

            /* renamed from: d */
            public static final int f3608d = 3;

            /* renamed from: e */
            public static final int f3609e = 4;

            /* renamed from: f */
            public static final int f3610f = 5;

            /* renamed from: g */
            public static final int f3611g = 6;

            /* renamed from: h */
            public static final int f3612h = 7;

            /* renamed from: i */
            public static final int f3613i = 8;

            /* renamed from: j */
            public static final int f3614j = 9;

            /* renamed from: k */
            public static final int f3615k = 10;

            /* renamed from: l */
            public static final int f3616l = 11;

            /* renamed from: m */
            public static final int f3617m = 12;

            /* renamed from: n */
            public static final int f3618n = 13;

            /* renamed from: o */
            public static final int f3619o = 14;

            /* renamed from: p */
            public static final int f3620p = 15;

            /* renamed from: q */
            public static final int f3621q = 16;

            /* renamed from: r */
            public static final int f3622r = 17;

            /* renamed from: s */
            public static final int f3623s = 18;

            /* renamed from: t */
            public static final int f3624t = 19;

            /* renamed from: u */
            public static final int f3625u = 20;

            /* renamed from: v */
            public static final int f3626v = 21;

            /* renamed from: w */
            public static final int f3627w = 22;

            /* renamed from: x */
            public static final int f3628x = 23;

            /* renamed from: y */
            public static final int f3629y = 24;

            /* renamed from: z */
            public static final int f3630z = 25;

            private C0414a() {
            }

            static {
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintCircle, 2);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_android_orientation, 1);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
                f3605aa.append(C0416R.styleable.ConstraintLayout_Layout_layout_constraintTag, 51);
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            int i;
            this.f3570s = -1;
            this.f3571t = -1;
            this.f3572u = -1.0f;
            this.f3573v = -1;
            this.f3574w = -1;
            this.f3575x = -1;
            this.f3576y = -1;
            this.f3577z = -1;
            this.f3511A = -1;
            this.f3512B = -1;
            this.f3513C = -1;
            this.f3514D = -1;
            this.f3515E = -1;
            this.f3516F = 0;
            this.f3517G = 0.0f;
            this.f3518H = -1;
            this.f3519I = -1;
            this.f3520J = -1;
            this.f3521K = -1;
            this.f3522L = -1;
            this.f3523M = -1;
            this.f3524N = -1;
            this.f3525O = -1;
            this.f3526P = -1;
            this.f3527Q = -1;
            this.f3528R = 0.5f;
            this.f3529S = 0.5f;
            this.f3530T = null;
            this.f3531U = 0.0f;
            this.f3532V = 1;
            this.f3533W = -1.0f;
            this.f3534X = -1.0f;
            this.f3535Y = 0;
            this.f3536Z = 0;
            this.f3544aa = 0;
            this.f3545ab = 0;
            this.f3546ac = 0;
            this.f3547ad = 0;
            this.f3548ae = 0;
            this.f3549af = 0;
            this.f3550ag = 1.0f;
            this.f3551ah = 1.0f;
            this.f3552ai = -1;
            this.f3553aj = -1;
            this.f3554ak = -1;
            this.f3555al = false;
            this.f3556am = false;
            this.f3557an = null;
            this.f3558ao = true;
            this.f3559ap = true;
            this.f3560aq = false;
            this.f3561ar = false;
            this.f3562as = false;
            this.f3563at = false;
            this.f3564au = false;
            this.f3565av = -1;
            this.f3566aw = -1;
            this.f3567ax = -1;
            this.f3568ay = -1;
            this.f3569az = -1;
            this.f3537aA = -1;
            this.f3538aB = 0.5f;
            this.f3542aF = new ConstraintWidget();
            this.f3543aG = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                switch (C0414a.f3605aa.get(index)) {
                    case 1:
                        this.f3554ak = obtainStyledAttributes.getInt(index, this.f3554ak);
                        break;
                    case 2:
                        this.f3515E = obtainStyledAttributes.getResourceId(index, this.f3515E);
                        if (this.f3515E == -1) {
                            this.f3515E = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f3516F = obtainStyledAttributes.getDimensionPixelSize(index, this.f3516F);
                        break;
                    case 4:
                        this.f3517G = obtainStyledAttributes.getFloat(index, this.f3517G) % 360.0f;
                        float f = this.f3517G;
                        if (f < 0.0f) {
                            this.f3517G = (360.0f - f) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f3570s = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3570s);
                        break;
                    case 6:
                        this.f3571t = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3571t);
                        break;
                    case 7:
                        this.f3572u = obtainStyledAttributes.getFloat(index, this.f3572u);
                        break;
                    case 8:
                        this.f3573v = obtainStyledAttributes.getResourceId(index, this.f3573v);
                        if (this.f3573v == -1) {
                            this.f3573v = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        this.f3574w = obtainStyledAttributes.getResourceId(index, this.f3574w);
                        if (this.f3574w == -1) {
                            this.f3574w = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        this.f3575x = obtainStyledAttributes.getResourceId(index, this.f3575x);
                        if (this.f3575x == -1) {
                            this.f3575x = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        this.f3576y = obtainStyledAttributes.getResourceId(index, this.f3576y);
                        if (this.f3576y == -1) {
                            this.f3576y = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        this.f3577z = obtainStyledAttributes.getResourceId(index, this.f3577z);
                        if (this.f3577z == -1) {
                            this.f3577z = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        this.f3511A = obtainStyledAttributes.getResourceId(index, this.f3511A);
                        if (this.f3511A == -1) {
                            this.f3511A = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        this.f3512B = obtainStyledAttributes.getResourceId(index, this.f3512B);
                        if (this.f3512B == -1) {
                            this.f3512B = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        this.f3513C = obtainStyledAttributes.getResourceId(index, this.f3513C);
                        if (this.f3513C == -1) {
                            this.f3513C = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        this.f3514D = obtainStyledAttributes.getResourceId(index, this.f3514D);
                        if (this.f3514D == -1) {
                            this.f3514D = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        this.f3518H = obtainStyledAttributes.getResourceId(index, this.f3518H);
                        if (this.f3518H == -1) {
                            this.f3518H = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        this.f3519I = obtainStyledAttributes.getResourceId(index, this.f3519I);
                        if (this.f3519I == -1) {
                            this.f3519I = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        this.f3520J = obtainStyledAttributes.getResourceId(index, this.f3520J);
                        if (this.f3520J == -1) {
                            this.f3520J = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        this.f3521K = obtainStyledAttributes.getResourceId(index, this.f3521K);
                        if (this.f3521K == -1) {
                            this.f3521K = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f3522L = obtainStyledAttributes.getDimensionPixelSize(index, this.f3522L);
                        break;
                    case 22:
                        this.f3523M = obtainStyledAttributes.getDimensionPixelSize(index, this.f3523M);
                        break;
                    case 23:
                        this.f3524N = obtainStyledAttributes.getDimensionPixelSize(index, this.f3524N);
                        break;
                    case 24:
                        this.f3525O = obtainStyledAttributes.getDimensionPixelSize(index, this.f3525O);
                        break;
                    case 25:
                        this.f3526P = obtainStyledAttributes.getDimensionPixelSize(index, this.f3526P);
                        break;
                    case 26:
                        this.f3527Q = obtainStyledAttributes.getDimensionPixelSize(index, this.f3527Q);
                        break;
                    case 27:
                        this.f3555al = obtainStyledAttributes.getBoolean(index, this.f3555al);
                        break;
                    case 28:
                        this.f3556am = obtainStyledAttributes.getBoolean(index, this.f3556am);
                        break;
                    case 29:
                        this.f3528R = obtainStyledAttributes.getFloat(index, this.f3528R);
                        break;
                    case 30:
                        this.f3529S = obtainStyledAttributes.getFloat(index, this.f3529S);
                        break;
                    case 31:
                        this.f3544aa = obtainStyledAttributes.getInt(index, 0);
                        if (this.f3544aa == 1) {
                            Log.e(ConstraintLayout.f3460a, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        this.f3545ab = obtainStyledAttributes.getInt(index, 0);
                        if (this.f3545ab == 1) {
                            Log.e(ConstraintLayout.f3460a, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 33:
                        try {
                            this.f3546ac = obtainStyledAttributes.getDimensionPixelSize(index, this.f3546ac);
                            break;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.f3546ac) == -2) {
                                this.f3546ac = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.f3548ae = obtainStyledAttributes.getDimensionPixelSize(index, this.f3548ae);
                            break;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.f3548ae) == -2) {
                                this.f3548ae = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.f3550ag = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f3550ag));
                        this.f3544aa = 2;
                        break;
                    case 36:
                        try {
                            this.f3547ad = obtainStyledAttributes.getDimensionPixelSize(index, this.f3547ad);
                            break;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.f3547ad) == -2) {
                                this.f3547ad = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.f3549af = obtainStyledAttributes.getDimensionPixelSize(index, this.f3549af);
                            break;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.f3549af) == -2) {
                                this.f3549af = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.f3551ah = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f3551ah));
                        this.f3545ab = 2;
                        break;
                    case 44:
                        this.f3530T = obtainStyledAttributes.getString(index);
                        this.f3531U = Float.NaN;
                        this.f3532V = -1;
                        String str = this.f3530T;
                        if (str != null) {
                            int length = str.length();
                            int indexOf = this.f3530T.indexOf(44);
                            if (indexOf <= 0 || indexOf >= length - 1) {
                                i = 0;
                            } else {
                                String substring = this.f3530T.substring(0, indexOf);
                                if (substring.equalsIgnoreCase(ExifInterface.f6154en)) {
                                    this.f3532V = 0;
                                } else if (substring.equalsIgnoreCase("H")) {
                                    this.f3532V = 1;
                                }
                                i = indexOf + 1;
                            }
                            int indexOf2 = this.f3530T.indexOf(58);
                            if (indexOf2 < 0 || indexOf2 >= length - 1) {
                                String substring2 = this.f3530T.substring(i);
                                if (substring2.length() > 0) {
                                    this.f3531U = Float.parseFloat(substring2);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                String substring3 = this.f3530T.substring(i, indexOf2);
                                String substring4 = this.f3530T.substring(indexOf2 + 1);
                                if (substring3.length() > 0 && substring4.length() > 0) {
                                    try {
                                        float parseFloat = Float.parseFloat(substring3);
                                        float parseFloat2 = Float.parseFloat(substring4);
                                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                                            if (this.f3532V == 1) {
                                                this.f3531U = Math.abs(parseFloat2 / parseFloat);
                                                break;
                                            } else {
                                                this.f3531U = Math.abs(parseFloat / parseFloat2);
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
                        this.f3533W = obtainStyledAttributes.getFloat(index, this.f3533W);
                        break;
                    case 46:
                        this.f3534X = obtainStyledAttributes.getFloat(index, this.f3534X);
                        break;
                    case 47:
                        this.f3535Y = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 48:
                        this.f3536Z = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 49:
                        this.f3552ai = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3552ai);
                        break;
                    case 50:
                        this.f3553aj = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3553aj);
                        break;
                    case 51:
                        this.f3557an = obtainStyledAttributes.getString(index);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
            m40668c();
        }

        /* renamed from: c */
        public void m40668c() {
            this.f3561ar = false;
            this.f3558ao = true;
            this.f3559ap = true;
            if (this.width == -2 && this.f3555al) {
                this.f3558ao = false;
                if (this.f3544aa == 0) {
                    this.f3544aa = 1;
                }
            }
            if (this.height == -2 && this.f3556am) {
                this.f3559ap = false;
                if (this.f3545ab == 0) {
                    this.f3545ab = 1;
                }
            }
            if (this.width == 0 || this.width == -1) {
                this.f3558ao = false;
                if (this.width == 0 && this.f3544aa == 1) {
                    this.width = -2;
                    this.f3555al = true;
                }
            }
            if (this.height == 0 || this.height == -1) {
                this.f3559ap = false;
                if (this.height == 0 && this.f3545ab == 1) {
                    this.height = -2;
                    this.f3556am = true;
                }
            }
            if (this.f3572u != -1.0f || this.f3570s != -1 || this.f3571t != -1) {
                this.f3561ar = true;
                this.f3558ao = true;
                this.f3559ap = true;
                if (!(this.f3542aF instanceof Guideline)) {
                    this.f3542aF = new Guideline();
                }
                ((Guideline) this.f3542aF).m40806a(this.f3554ak);
            }
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f3570s = -1;
            this.f3571t = -1;
            this.f3572u = -1.0f;
            this.f3573v = -1;
            this.f3574w = -1;
            this.f3575x = -1;
            this.f3576y = -1;
            this.f3577z = -1;
            this.f3511A = -1;
            this.f3512B = -1;
            this.f3513C = -1;
            this.f3514D = -1;
            this.f3515E = -1;
            this.f3516F = 0;
            this.f3517G = 0.0f;
            this.f3518H = -1;
            this.f3519I = -1;
            this.f3520J = -1;
            this.f3521K = -1;
            this.f3522L = -1;
            this.f3523M = -1;
            this.f3524N = -1;
            this.f3525O = -1;
            this.f3526P = -1;
            this.f3527Q = -1;
            this.f3528R = 0.5f;
            this.f3529S = 0.5f;
            this.f3530T = null;
            this.f3531U = 0.0f;
            this.f3532V = 1;
            this.f3533W = -1.0f;
            this.f3534X = -1.0f;
            this.f3535Y = 0;
            this.f3536Z = 0;
            this.f3544aa = 0;
            this.f3545ab = 0;
            this.f3546ac = 0;
            this.f3547ad = 0;
            this.f3548ae = 0;
            this.f3549af = 0;
            this.f3550ag = 1.0f;
            this.f3551ah = 1.0f;
            this.f3552ai = -1;
            this.f3553aj = -1;
            this.f3554ak = -1;
            this.f3555al = false;
            this.f3556am = false;
            this.f3557an = null;
            this.f3558ao = true;
            this.f3559ap = true;
            this.f3560aq = false;
            this.f3561ar = false;
            this.f3562as = false;
            this.f3563at = false;
            this.f3564au = false;
            this.f3565av = -1;
            this.f3566aw = -1;
            this.f3567ax = -1;
            this.f3568ay = -1;
            this.f3569az = -1;
            this.f3537aA = -1;
            this.f3538aB = 0.5f;
            this.f3542aF = new ConstraintWidget();
            this.f3543aG = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3570s = -1;
            this.f3571t = -1;
            this.f3572u = -1.0f;
            this.f3573v = -1;
            this.f3574w = -1;
            this.f3575x = -1;
            this.f3576y = -1;
            this.f3577z = -1;
            this.f3511A = -1;
            this.f3512B = -1;
            this.f3513C = -1;
            this.f3514D = -1;
            this.f3515E = -1;
            this.f3516F = 0;
            this.f3517G = 0.0f;
            this.f3518H = -1;
            this.f3519I = -1;
            this.f3520J = -1;
            this.f3521K = -1;
            this.f3522L = -1;
            this.f3523M = -1;
            this.f3524N = -1;
            this.f3525O = -1;
            this.f3526P = -1;
            this.f3527Q = -1;
            this.f3528R = 0.5f;
            this.f3529S = 0.5f;
            this.f3530T = null;
            this.f3531U = 0.0f;
            this.f3532V = 1;
            this.f3533W = -1.0f;
            this.f3534X = -1.0f;
            this.f3535Y = 0;
            this.f3536Z = 0;
            this.f3544aa = 0;
            this.f3545ab = 0;
            this.f3546ac = 0;
            this.f3547ad = 0;
            this.f3548ae = 0;
            this.f3549af = 0;
            this.f3550ag = 1.0f;
            this.f3551ah = 1.0f;
            this.f3552ai = -1;
            this.f3553aj = -1;
            this.f3554ak = -1;
            this.f3555al = false;
            this.f3556am = false;
            this.f3557an = null;
            this.f3558ao = true;
            this.f3559ap = true;
            this.f3560aq = false;
            this.f3561ar = false;
            this.f3562as = false;
            this.f3563at = false;
            this.f3564au = false;
            this.f3565av = -1;
            this.f3566aw = -1;
            this.f3567ax = -1;
            this.f3568ay = -1;
            this.f3569az = -1;
            this.f3537aA = -1;
            this.f3538aB = 0.5f;
            this.f3542aF = new ConstraintWidget();
            this.f3543aG = false;
        }

        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        public void resolveLayoutDirection(int i) {
            boolean z;
            int i2 = this.leftMargin;
            int i3 = this.rightMargin;
            boolean z2 = false;
            if (Build.VERSION.SDK_INT >= 17) {
                super.resolveLayoutDirection(i);
                z = 1 == getLayoutDirection();
            } else {
                z = false;
            }
            this.f3567ax = -1;
            this.f3568ay = -1;
            this.f3565av = -1;
            this.f3566aw = -1;
            this.f3569az = -1;
            this.f3537aA = -1;
            this.f3569az = this.f3522L;
            this.f3537aA = this.f3524N;
            this.f3538aB = this.f3528R;
            this.f3539aC = this.f3570s;
            this.f3540aD = this.f3571t;
            this.f3541aE = this.f3572u;
            if (z) {
                int i4 = this.f3518H;
                if (i4 != -1) {
                    this.f3567ax = i4;
                    z2 = true;
                } else {
                    int i5 = this.f3519I;
                    if (i5 != -1) {
                        this.f3568ay = i5;
                        z2 = true;
                    }
                }
                int i6 = this.f3520J;
                if (i6 != -1) {
                    this.f3566aw = i6;
                    z2 = true;
                }
                int i7 = this.f3521K;
                if (i7 != -1) {
                    this.f3565av = i7;
                    z2 = true;
                }
                int i8 = this.f3526P;
                if (i8 != -1) {
                    this.f3537aA = i8;
                }
                int i9 = this.f3527Q;
                if (i9 != -1) {
                    this.f3569az = i9;
                }
                if (z2) {
                    this.f3538aB = 1.0f - this.f3528R;
                }
                if (this.f3561ar && this.f3554ak == 1) {
                    float f = this.f3572u;
                    if (f != -1.0f) {
                        this.f3541aE = 1.0f - f;
                        this.f3539aC = -1;
                        this.f3540aD = -1;
                    } else {
                        int i10 = this.f3570s;
                        if (i10 != -1) {
                            this.f3540aD = i10;
                            this.f3539aC = -1;
                            this.f3541aE = -1.0f;
                        } else {
                            int i11 = this.f3571t;
                            if (i11 != -1) {
                                this.f3539aC = i11;
                                this.f3540aD = -1;
                                this.f3541aE = -1.0f;
                            }
                        }
                    }
                }
            } else {
                int i12 = this.f3518H;
                if (i12 != -1) {
                    this.f3566aw = i12;
                }
                int i13 = this.f3519I;
                if (i13 != -1) {
                    this.f3565av = i13;
                }
                int i14 = this.f3520J;
                if (i14 != -1) {
                    this.f3567ax = i14;
                }
                int i15 = this.f3521K;
                if (i15 != -1) {
                    this.f3568ay = i15;
                }
                int i16 = this.f3526P;
                if (i16 != -1) {
                    this.f3569az = i16;
                }
                int i17 = this.f3527Q;
                if (i17 != -1) {
                    this.f3537aA = i17;
                }
            }
            if (this.f3520J == -1 && this.f3521K == -1 && this.f3519I == -1 && this.f3518H == -1) {
                int i18 = this.f3575x;
                if (i18 != -1) {
                    this.f3567ax = i18;
                    if (this.rightMargin <= 0 && i3 > 0) {
                        this.rightMargin = i3;
                    }
                } else {
                    int i19 = this.f3576y;
                    if (i19 != -1) {
                        this.f3568ay = i19;
                        if (this.rightMargin <= 0 && i3 > 0) {
                            this.rightMargin = i3;
                        }
                    }
                }
                int i20 = this.f3573v;
                if (i20 != -1) {
                    this.f3565av = i20;
                    if (this.leftMargin <= 0 && i2 > 0) {
                        this.leftMargin = i2;
                        return;
                    }
                    return;
                }
                int i21 = this.f3574w;
                if (i21 != -1) {
                    this.f3566aw = i21;
                    if (this.leftMargin <= 0 && i2 > 0) {
                        this.leftMargin = i2;
                    }
                }
            }
        }

        /* renamed from: d */
        public String m40667d() {
            return this.f3557an;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        m40676c();
        super.requestLayout();
    }

    @Override // android.view.View
    public void forceLayout() {
        m40676c();
        super.forceLayout();
    }

    /* renamed from: c */
    private void m40676c() {
        this.f3469ae = true;
        this.f3485o = -1;
        this.f3486p = -1;
        this.f3471ag = -1;
        this.f3472ah = -1;
        this.f3473ai = 0;
        this.f3474aj = 0;
    }
}
