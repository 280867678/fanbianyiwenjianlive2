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
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: u */
    public ConstraintsChangedListener f2677u;

    /* renamed from: a */
    public SparseArray<View> f2657a = new SparseArray<>();

    /* renamed from: b */
    public ArrayList<ConstraintHelper> f2658b = new ArrayList<>(4);

    /* renamed from: c */
    public ConstraintWidgetContainer f2659c = new ConstraintWidgetContainer();

    /* renamed from: d */
    public int f2660d = 0;

    /* renamed from: e */
    public int f2661e = 0;

    /* renamed from: f */
    public int f2662f = Integer.MAX_VALUE;

    /* renamed from: g */
    public int f2663g = Integer.MAX_VALUE;

    /* renamed from: h */
    public boolean f2664h = true;

    /* renamed from: i */
    public int f2665i = 263;

    /* renamed from: j */
    public ConstraintSet f2666j = null;

    /* renamed from: k */
    public ConstraintLayoutStates f2667k = null;

    /* renamed from: l */
    public int f2668l = -1;

    /* renamed from: m */
    public HashMap<String, Integer> f2669m = new HashMap<>();

    /* renamed from: n */
    public int f2670n = -1;

    /* renamed from: o */
    public int f2671o = -1;

    /* renamed from: p */
    public int f2672p = -1;

    /* renamed from: q */
    public int f2673q = -1;

    /* renamed from: r */
    public int f2674r = 0;

    /* renamed from: s */
    public int f2675s = 0;

    /* renamed from: t */
    public SparseArray<ConstraintWidget> f2676t = new SparseArray<>();

    /* renamed from: v */
    public Measurer f2678v = new Measurer(this);

    /* renamed from: w */
    public int f2679w = 0;

    /* renamed from: x */
    public int f2680x = 0;

    /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C02191 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2681a = new int[ConstraintWidget.DimensionBehaviour.values().length];

        static {
            try {
                f2681a[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2681a[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2681a[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2681a[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public ConstraintLayout(@NonNull Context context) {
        super(context);
        m40524a((AttributeSet) null, 0, 0);
    }

    private int getPaddingWidth() {
        int i = 0;
        int max = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        if (Build.VERSION.SDK_INT >= 17) {
            i = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        }
        return i > 0 ? i : max;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (Build.VERSION.SDK_INT < 14) {
            onViewAdded(view);
        }
    }

    /* renamed from: b */
    public View m40517b(int i) {
        return this.f2657a.get(i);
    }

    /* renamed from: c */
    public void mo40515c(int i) {
        this.f2667k = new ConstraintLayoutStates(getContext(), this, i);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* renamed from: d */
    public final boolean m40514d() {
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
            m40516c();
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.f2658b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                this.f2658b.get(i).mo40531e(this);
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

    @Override // android.view.View
    public void forceLayout() {
        m40518b();
        super.forceLayout();
    }

    public int getMaxHeight() {
        return this.f2663g;
    }

    public int getMaxWidth() {
        return this.f2662f;
    }

    public int getMinHeight() {
        return this.f2661e;
    }

    public int getMinWidth() {
        return this.f2660d;
    }

    public int getOptimizationLevel() {
        return this.f2659c.m40742N();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = layoutParams.f2735na;
            if ((childAt.getVisibility() != 8 || layoutParams.f2707Z || layoutParams.f2709aa || layoutParams.f2713ca || isInEditMode) && !layoutParams.f2711ba) {
                int B = constraintWidget.m40820B();
                int C = constraintWidget.m40819C();
                int A = constraintWidget.m40821A() + B;
                int k = constraintWidget.m40768k() + C;
                childAt.layout(B, C, A, k);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(B, C, A, k);
                }
            }
        }
        int size = this.f2658b.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.f2658b.get(i6).mo40452c(this);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        this.f2679w = i;
        this.f2680x = i2;
        this.f2659c.m40722f(m40529a());
        if (this.f2664h) {
            this.f2664h = false;
            if (m40514d()) {
                this.f2659c.m40734V();
            }
        }
        m40522a(this.f2659c, this.f2665i, i, i2);
        m40527a(i, i2, this.f2659c.m40821A(), this.f2659c.m40768k(), this.f2659c.m40736T(), this.f2659c.m40738R());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewAdded(view);
        }
        ConstraintWidget a = m40523a(view);
        if ((view instanceof Guideline) && !(a instanceof Guideline)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.f2735na = new Guideline();
            layoutParams.f2707Z = true;
            ((Guideline) layoutParams.f2735na).m40653v(layoutParams.f2700S);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.m40535b();
            ((LayoutParams) view.getLayoutParams()).f2709aa = true;
            if (!this.f2658b.contains(constraintHelper)) {
                this.f2658b.add(constraintHelper);
            }
        }
        this.f2657a.put(view.getId(), view);
        this.f2664h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewRemoved(view);
        }
        this.f2657a.remove(view.getId());
        this.f2659c.m40619c(m40523a(view));
        this.f2658b.remove(view);
        this.f2664h = true;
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
        m40518b();
        super.requestLayout();
    }

    public void setConstraintSet(ConstraintSet constraintSet) {
        this.f2666j = constraintSet;
    }

    @Override // android.view.View
    public void setId(int i) {
        this.f2657a.remove(getId());
        super.setId(i);
        this.f2657a.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i != this.f2663g) {
            this.f2663g = i;
            requestLayout();
        }
    }

    public void setMaxWidth(int i) {
        if (i != this.f2662f) {
            this.f2662f = i;
            requestLayout();
        }
    }

    public void setMinHeight(int i) {
        if (i != this.f2661e) {
            this.f2661e = i;
            requestLayout();
        }
    }

    public void setMinWidth(int i) {
        if (i != this.f2660d) {
            this.f2660d = i;
            requestLayout();
        }
    }

    public void setOnConstraintsChanged(ConstraintsChangedListener constraintsChangedListener) {
        this.f2677u = constraintsChangedListener;
        ConstraintLayoutStates constraintLayoutStates = this.f2667k;
        if (constraintLayoutStates != null) {
            constraintLayoutStates.m40504a(constraintsChangedListener);
        }
    }

    public void setOptimizationLevel(int i) {
        this.f2665i = i;
        this.f2659c.m40720u(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: a */
    public void m40525a(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f2669m == null) {
                this.f2669m = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.f2669m.put(str, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    /* renamed from: b */
    public final void m40518b() {
        this.f2664h = true;
        this.f2670n = -1;
        this.f2671o = -1;
        this.f2672p = -1;
        this.f2673q = -1;
        this.f2674r = 0;
        this.f2675s = 0;
    }

    /* renamed from: c */
    public final void m40516c() {
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ConstraintWidget a = m40523a(getChildAt(i));
            if (a != null) {
                a.mo40625H();
            }
        }
        if (isInEditMode) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    m40525a(0, resourceName, Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    m40528a(childAt.getId()).m40800a(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f2668l != -1) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt2 = getChildAt(i3);
                if (childAt2.getId() == this.f2668l && (childAt2 instanceof Constraints)) {
                    this.f2666j = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        ConstraintSet constraintSet = this.f2666j;
        if (constraintSet != null) {
            constraintSet.m40487a(this, true);
        }
        this.f2659c.m40622L();
        int size = this.f2658b.size();
        if (size > 0) {
            for (int i4 = 0; i4 < size; i4++) {
                this.f2658b.get(i4).m40530f(this);
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt3 = getChildAt(i5);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).m40449b(this);
            }
        }
        this.f2676t.clear();
        this.f2676t.put(0, this.f2659c);
        this.f2676t.put(getId(), this.f2659c);
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt4 = getChildAt(i6);
            this.f2676t.put(childAt4.getId(), m40523a(childAt4));
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt5 = getChildAt(i7);
            ConstraintWidget a2 = m40523a(childAt5);
            if (a2 != null) {
                LayoutParams layoutParams = (LayoutParams) childAt5.getLayoutParams();
                this.f2659c.m40620a(a2);
                m40519a(isInEditMode, childAt5, a2, layoutParams, this.f2676t);
            }
        }
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class Measurer implements BasicMeasure.Measurer {

        /* renamed from: a */
        public ConstraintLayout f2750a;

        /* renamed from: b */
        public int f2751b;

        /* renamed from: c */
        public int f2752c;

        /* renamed from: d */
        public int f2753d;

        /* renamed from: e */
        public int f2754e;

        /* renamed from: f */
        public int f2755f;

        /* renamed from: g */
        public int f2756g;

        public Measurer(ConstraintLayout constraintLayout) {
            this.f2750a = constraintLayout;
        }

        /* renamed from: a */
        public void m40509a(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f2751b = i3;
            this.f2752c = i4;
            this.f2753d = i5;
            this.f2754e = i6;
            this.f2755f = i;
            this.f2756g = i2;
        }

        /* JADX WARN: Removed duplicated region for block: B:103:0x016e A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:112:0x0187  */
        /* JADX WARN: Removed duplicated region for block: B:118:0x01a6  */
        /* JADX WARN: Removed duplicated region for block: B:119:0x01b1  */
        /* JADX WARN: Removed duplicated region for block: B:121:0x01bd  */
        /* JADX WARN: Removed duplicated region for block: B:122:0x01c7  */
        /* JADX WARN: Removed duplicated region for block: B:125:0x01d4  */
        /* JADX WARN: Removed duplicated region for block: B:126:0x01d9  */
        /* JADX WARN: Removed duplicated region for block: B:129:0x01de  */
        /* JADX WARN: Removed duplicated region for block: B:132:0x01e6  */
        /* JADX WARN: Removed duplicated region for block: B:133:0x01eb  */
        /* JADX WARN: Removed duplicated region for block: B:136:0x01f0  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x01f8 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:142:0x0205 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:146:0x0211 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:150:0x0219  */
        /* JADX WARN: Removed duplicated region for block: B:151:0x0220  */
        /* JADX WARN: Removed duplicated region for block: B:153:0x0224  */
        /* JADX WARN: Removed duplicated region for block: B:156:0x023b  */
        /* JADX WARN: Removed duplicated region for block: B:157:0x023d  */
        /* JADX WARN: Removed duplicated region for block: B:160:0x0242  */
        /* JADX WARN: Removed duplicated region for block: B:166:0x0250  */
        /* JADX WARN: Removed duplicated region for block: B:168:0x0253  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x011b  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x012b  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x012d  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0132  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0134  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0139  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0145  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x0150  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x015b  */
        @Override // androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure.Measurer
        @android.annotation.SuppressLint({"WrongCall"})
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void mo40508a(androidx.constraintlayout.solver.widgets.ConstraintWidget r20, androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure.Measure r21) {
            /*
                Method dump skipped, instructions count: 616
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.Measurer.mo40508a(androidx.constraintlayout.solver.widgets.ConstraintWidget, androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure$Measure):void");
        }

        @Override // androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure.Measurer
        /* renamed from: a */
        public final void mo40510a() {
            int childCount = this.f2750a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.f2750a.getChildAt(i);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).m40450a(this.f2750a);
                }
            }
            int size = this.f2750a.f2658b.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    ((ConstraintHelper) this.f2750a.f2658b.get(i2)).m40532d(this.f2750a);
                }
            }
        }
    }

    /* renamed from: a */
    public Object m40526a(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> hashMap = this.f2669m;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.f2669m.get(str);
    }

    /* renamed from: a */
    public final void m40524a(AttributeSet attributeSet, int i, int i2) {
        this.f2659c.m40801a(this);
        this.f2659c.m40730a((BasicMeasure.Measurer) this.f2678v);
        this.f2657a.put(getId(), this);
        this.f2666j = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0220R.styleable.ConstraintLayout_Layout, i, i2);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = obtainStyledAttributes.getIndex(i3);
                if (index == C0220R.styleable.ConstraintLayout_Layout_android_minWidth) {
                    this.f2660d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2660d);
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_android_minHeight) {
                    this.f2661e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2661e);
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_android_maxWidth) {
                    this.f2662f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2662f);
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_android_maxHeight) {
                    this.f2663g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2663g);
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.f2665i = obtainStyledAttributes.getInt(index, this.f2665i);
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            mo40515c(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f2667k = null;
                        }
                    }
                } else if (index == C0220R.styleable.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        this.f2666j = new ConstraintSet();
                        this.f2666j.m40481b(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f2666j = null;
                    }
                    this.f2668l = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f2659c.m40720u(this.f2665i);
    }

    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m40524a(attributeSet, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cc  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m40519a(boolean r20, android.view.View r21, androidx.constraintlayout.solver.widgets.ConstraintWidget r22, androidx.constraintlayout.widget.ConstraintLayout.LayoutParams r23, android.util.SparseArray<androidx.constraintlayout.solver.widgets.ConstraintWidget> r24) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.m40519a(boolean, android.view.View, androidx.constraintlayout.solver.widgets.ConstraintWidget, androidx.constraintlayout.widget.ConstraintLayout$LayoutParams, android.util.SparseArray):void");
    }

    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m40524a(attributeSet, i, 0);
    }

    @TargetApi(21)
    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m40524a(attributeSet, i, i2);
    }

    /* renamed from: a */
    public final ConstraintWidget m40528a(int i) {
        if (i == 0) {
            return this.f2659c;
        }
        View view = this.f2657a.get(i);
        if (view == null && (view = findViewById(i)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.f2659c;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f2735na;
    }

    /* renamed from: a */
    public final ConstraintWidget m40523a(View view) {
        if (view == this) {
            return this.f2659c;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f2735na;
    }

    /* renamed from: a */
    public void m40522a(ConstraintWidgetContainer constraintWidgetContainer, int i, int i2, int i3) {
        int i4;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int max = Math.max(0, getPaddingTop());
        int max2 = Math.max(0, getPaddingBottom());
        int i5 = max + max2;
        int paddingWidth = getPaddingWidth();
        this.f2678v.m40509a(i2, i3, max, max2, paddingWidth, i5);
        if (Build.VERSION.SDK_INT >= 17) {
            int max3 = Math.max(0, getPaddingStart());
            int max4 = Math.max(0, getPaddingEnd());
            if (max3 <= 0 && max4 <= 0) {
                max3 = Math.max(0, getPaddingLeft());
            } else if (m40529a()) {
                max3 = max4;
            }
            i4 = max3;
        } else {
            i4 = Math.max(0, getPaddingLeft());
        }
        int i6 = size - paddingWidth;
        int i7 = size2 - i5;
        m40521a(constraintWidgetContainer, mode, i6, mode2, i7);
        constraintWidgetContainer.m40733a(i, mode, i6, mode2, i7, this.f2670n, this.f2671o, i4, max);
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: A */
        public float f2682A;

        /* renamed from: B */
        public String f2683B;

        /* renamed from: C */
        public float f2684C;

        /* renamed from: D */
        public int f2685D;

        /* renamed from: E */
        public float f2686E;

        /* renamed from: F */
        public float f2687F;

        /* renamed from: G */
        public int f2688G;

        /* renamed from: H */
        public int f2689H;

        /* renamed from: I */
        public int f2690I;

        /* renamed from: J */
        public int f2691J;

        /* renamed from: K */
        public int f2692K;

        /* renamed from: L */
        public int f2693L;

        /* renamed from: M */
        public int f2694M;

        /* renamed from: N */
        public int f2695N;

        /* renamed from: O */
        public float f2696O;

        /* renamed from: P */
        public float f2697P;

        /* renamed from: Q */
        public int f2698Q;

        /* renamed from: R */
        public int f2699R;

        /* renamed from: S */
        public int f2700S;

        /* renamed from: T */
        public boolean f2701T;

        /* renamed from: U */
        public boolean f2702U;

        /* renamed from: V */
        public String f2703V;

        /* renamed from: W */
        public boolean f2704W;

        /* renamed from: X */
        public boolean f2705X;

        /* renamed from: Y */
        public boolean f2706Y;

        /* renamed from: Z */
        public boolean f2707Z;

        /* renamed from: a */
        public int f2708a;

        /* renamed from: aa */
        public boolean f2709aa;

        /* renamed from: b */
        public int f2710b;

        /* renamed from: ba */
        public boolean f2711ba;

        /* renamed from: c */
        public float f2712c;

        /* renamed from: ca */
        public boolean f2713ca;

        /* renamed from: d */
        public int f2714d;

        /* renamed from: da */
        public int f2715da;

        /* renamed from: e */
        public int f2716e;

        /* renamed from: ea */
        public int f2717ea;

        /* renamed from: f */
        public int f2718f;

        /* renamed from: fa */
        public int f2719fa;

        /* renamed from: g */
        public int f2720g;

        /* renamed from: ga */
        public int f2721ga;

        /* renamed from: h */
        public int f2722h;

        /* renamed from: ha */
        public int f2723ha;

        /* renamed from: i */
        public int f2724i;

        /* renamed from: ia */
        public int f2725ia;

        /* renamed from: j */
        public int f2726j;

        /* renamed from: ja */
        public float f2727ja;

        /* renamed from: k */
        public int f2728k;

        /* renamed from: ka */
        public int f2729ka;

        /* renamed from: l */
        public int f2730l;

        /* renamed from: la */
        public int f2731la;

        /* renamed from: m */
        public int f2732m;

        /* renamed from: ma */
        public float f2733ma;

        /* renamed from: n */
        public int f2734n;

        /* renamed from: na */
        public ConstraintWidget f2735na;

        /* renamed from: o */
        public float f2736o;

        /* renamed from: oa */
        public boolean f2737oa;

        /* renamed from: p */
        public int f2738p;

        /* renamed from: q */
        public int f2739q;

        /* renamed from: r */
        public int f2740r;

        /* renamed from: s */
        public int f2741s;

        /* renamed from: t */
        public int f2742t;

        /* renamed from: u */
        public int f2743u;

        /* renamed from: v */
        public int f2744v;

        /* renamed from: w */
        public int f2745w;

        /* renamed from: x */
        public int f2746x;

        /* renamed from: y */
        public int f2747y;

        /* renamed from: z */
        public float f2748z;

        /* loaded from: classes.dex */
        private static class Table {

            /* renamed from: a */
            public static final SparseIntArray f2749a = new SparseIntArray();

            static {
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintCircle, 2);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_android_orientation, 1);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
                f2749a.append(C0220R.styleable.ConstraintLayout_Layout_layout_constraintTag, 51);
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            int i;
            this.f2708a = -1;
            this.f2710b = -1;
            this.f2712c = -1.0f;
            this.f2714d = -1;
            this.f2716e = -1;
            this.f2718f = -1;
            this.f2720g = -1;
            this.f2722h = -1;
            this.f2724i = -1;
            this.f2726j = -1;
            this.f2728k = -1;
            this.f2730l = -1;
            this.f2732m = -1;
            this.f2734n = 0;
            this.f2736o = 0.0f;
            this.f2738p = -1;
            this.f2739q = -1;
            this.f2740r = -1;
            this.f2741s = -1;
            this.f2742t = -1;
            this.f2743u = -1;
            this.f2744v = -1;
            this.f2745w = -1;
            this.f2746x = -1;
            this.f2747y = -1;
            this.f2748z = 0.5f;
            this.f2682A = 0.5f;
            this.f2683B = null;
            this.f2684C = 0.0f;
            this.f2685D = 1;
            this.f2686E = -1.0f;
            this.f2687F = -1.0f;
            this.f2688G = 0;
            this.f2689H = 0;
            this.f2690I = 0;
            this.f2691J = 0;
            this.f2692K = 0;
            this.f2693L = 0;
            this.f2694M = 0;
            this.f2695N = 0;
            this.f2696O = 1.0f;
            this.f2697P = 1.0f;
            this.f2698Q = -1;
            this.f2699R = -1;
            this.f2700S = -1;
            this.f2701T = false;
            this.f2702U = false;
            this.f2703V = null;
            this.f2704W = true;
            this.f2705X = true;
            this.f2706Y = false;
            this.f2707Z = false;
            this.f2709aa = false;
            this.f2711ba = false;
            this.f2713ca = false;
            this.f2715da = -1;
            this.f2717ea = -1;
            this.f2719fa = -1;
            this.f2721ga = -1;
            this.f2723ha = -1;
            this.f2725ia = -1;
            this.f2727ja = 0.5f;
            this.f2735na = new ConstraintWidget();
            this.f2737oa = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0220R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                switch (Table.f2749a.get(index)) {
                    case 1:
                        this.f2700S = obtainStyledAttributes.getInt(index, this.f2700S);
                        break;
                    case 2:
                        this.f2732m = obtainStyledAttributes.getResourceId(index, this.f2732m);
                        if (this.f2732m == -1) {
                            this.f2732m = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f2734n = obtainStyledAttributes.getDimensionPixelSize(index, this.f2734n);
                        break;
                    case 4:
                        this.f2736o = obtainStyledAttributes.getFloat(index, this.f2736o) % 360.0f;
                        float f = this.f2736o;
                        if (f < 0.0f) {
                            this.f2736o = (360.0f - f) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f2708a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2708a);
                        break;
                    case 6:
                        this.f2710b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2710b);
                        break;
                    case 7:
                        this.f2712c = obtainStyledAttributes.getFloat(index, this.f2712c);
                        break;
                    case 8:
                        this.f2714d = obtainStyledAttributes.getResourceId(index, this.f2714d);
                        if (this.f2714d == -1) {
                            this.f2714d = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        this.f2716e = obtainStyledAttributes.getResourceId(index, this.f2716e);
                        if (this.f2716e == -1) {
                            this.f2716e = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        this.f2718f = obtainStyledAttributes.getResourceId(index, this.f2718f);
                        if (this.f2718f == -1) {
                            this.f2718f = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        this.f2720g = obtainStyledAttributes.getResourceId(index, this.f2720g);
                        if (this.f2720g == -1) {
                            this.f2720g = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        this.f2722h = obtainStyledAttributes.getResourceId(index, this.f2722h);
                        if (this.f2722h == -1) {
                            this.f2722h = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        this.f2724i = obtainStyledAttributes.getResourceId(index, this.f2724i);
                        if (this.f2724i == -1) {
                            this.f2724i = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        this.f2726j = obtainStyledAttributes.getResourceId(index, this.f2726j);
                        if (this.f2726j == -1) {
                            this.f2726j = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        this.f2728k = obtainStyledAttributes.getResourceId(index, this.f2728k);
                        if (this.f2728k == -1) {
                            this.f2728k = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        this.f2730l = obtainStyledAttributes.getResourceId(index, this.f2730l);
                        if (this.f2730l == -1) {
                            this.f2730l = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        this.f2738p = obtainStyledAttributes.getResourceId(index, this.f2738p);
                        if (this.f2738p == -1) {
                            this.f2738p = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        this.f2739q = obtainStyledAttributes.getResourceId(index, this.f2739q);
                        if (this.f2739q == -1) {
                            this.f2739q = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        this.f2740r = obtainStyledAttributes.getResourceId(index, this.f2740r);
                        if (this.f2740r == -1) {
                            this.f2740r = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        this.f2741s = obtainStyledAttributes.getResourceId(index, this.f2741s);
                        if (this.f2741s == -1) {
                            this.f2741s = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f2742t = obtainStyledAttributes.getDimensionPixelSize(index, this.f2742t);
                        break;
                    case 22:
                        this.f2743u = obtainStyledAttributes.getDimensionPixelSize(index, this.f2743u);
                        break;
                    case 23:
                        this.f2744v = obtainStyledAttributes.getDimensionPixelSize(index, this.f2744v);
                        break;
                    case 24:
                        this.f2745w = obtainStyledAttributes.getDimensionPixelSize(index, this.f2745w);
                        break;
                    case 25:
                        this.f2746x = obtainStyledAttributes.getDimensionPixelSize(index, this.f2746x);
                        break;
                    case 26:
                        this.f2747y = obtainStyledAttributes.getDimensionPixelSize(index, this.f2747y);
                        break;
                    case 27:
                        this.f2701T = obtainStyledAttributes.getBoolean(index, this.f2701T);
                        break;
                    case 28:
                        this.f2702U = obtainStyledAttributes.getBoolean(index, this.f2702U);
                        break;
                    case 29:
                        this.f2748z = obtainStyledAttributes.getFloat(index, this.f2748z);
                        break;
                    case 30:
                        this.f2682A = obtainStyledAttributes.getFloat(index, this.f2682A);
                        break;
                    case 31:
                        this.f2690I = obtainStyledAttributes.getInt(index, 0);
                        if (this.f2690I == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        this.f2691J = obtainStyledAttributes.getInt(index, 0);
                        if (this.f2691J == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 33:
                        try {
                            this.f2692K = obtainStyledAttributes.getDimensionPixelSize(index, this.f2692K);
                            break;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.f2692K) == -2) {
                                this.f2692K = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.f2694M = obtainStyledAttributes.getDimensionPixelSize(index, this.f2694M);
                            break;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.f2694M) == -2) {
                                this.f2694M = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.f2696O = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f2696O));
                        this.f2690I = 2;
                        break;
                    case 36:
                        try {
                            this.f2693L = obtainStyledAttributes.getDimensionPixelSize(index, this.f2693L);
                            break;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.f2693L) == -2) {
                                this.f2693L = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.f2695N = obtainStyledAttributes.getDimensionPixelSize(index, this.f2695N);
                            break;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.f2695N) == -2) {
                                this.f2695N = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.f2697P = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f2697P));
                        this.f2691J = 2;
                        break;
                    case 44:
                        this.f2683B = obtainStyledAttributes.getString(index);
                        this.f2684C = Float.NaN;
                        this.f2685D = -1;
                        String str = this.f2683B;
                        if (str != null) {
                            int length = str.length();
                            int indexOf = this.f2683B.indexOf(44);
                            if (indexOf <= 0 || indexOf >= length - 1) {
                                i = 0;
                            } else {
                                String substring = this.f2683B.substring(0, indexOf);
                                if (substring.equalsIgnoreCase("W")) {
                                    this.f2685D = 0;
                                } else if (substring.equalsIgnoreCase("H")) {
                                    this.f2685D = 1;
                                }
                                i = indexOf + 1;
                            }
                            int indexOf2 = this.f2683B.indexOf(58);
                            if (indexOf2 < 0 || indexOf2 >= length - 1) {
                                String substring2 = this.f2683B.substring(i);
                                if (substring2.length() > 0) {
                                    this.f2684C = Float.parseFloat(substring2);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                String substring3 = this.f2683B.substring(i, indexOf2);
                                String substring4 = this.f2683B.substring(indexOf2 + 1);
                                if (substring3.length() > 0 && substring4.length() > 0) {
                                    try {
                                        float parseFloat = Float.parseFloat(substring3);
                                        float parseFloat2 = Float.parseFloat(substring4);
                                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                                            if (this.f2685D == 1) {
                                                this.f2684C = Math.abs(parseFloat2 / parseFloat);
                                                break;
                                            } else {
                                                this.f2684C = Math.abs(parseFloat / parseFloat2);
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
                        this.f2686E = obtainStyledAttributes.getFloat(index, this.f2686E);
                        break;
                    case 46:
                        this.f2687F = obtainStyledAttributes.getFloat(index, this.f2687F);
                        break;
                    case 47:
                        this.f2688G = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 48:
                        this.f2689H = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 49:
                        this.f2698Q = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2698Q);
                        break;
                    case 50:
                        this.f2699R = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2699R);
                        break;
                    case 51:
                        this.f2703V = obtainStyledAttributes.getString(index);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
            m40511c();
        }

        /* renamed from: a */
        public String m40513a() {
            return this.f2703V;
        }

        /* renamed from: b */
        public ConstraintWidget m40512b() {
            return this.f2735na;
        }

        /* renamed from: c */
        public void m40511c() {
            this.f2707Z = false;
            this.f2704W = true;
            this.f2705X = true;
            if (((ViewGroup.MarginLayoutParams) this).width == -2 && this.f2701T) {
                this.f2704W = false;
                if (this.f2690I == 0) {
                    this.f2690I = 1;
                }
            }
            if (((ViewGroup.MarginLayoutParams) this).height == -2 && this.f2702U) {
                this.f2705X = false;
                if (this.f2691J == 0) {
                    this.f2691J = 1;
                }
            }
            if (((ViewGroup.MarginLayoutParams) this).width == 0 || ((ViewGroup.MarginLayoutParams) this).width == -1) {
                this.f2704W = false;
                if (((ViewGroup.MarginLayoutParams) this).width == 0 && this.f2690I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f2701T = true;
                }
            }
            if (((ViewGroup.MarginLayoutParams) this).height == 0 || ((ViewGroup.MarginLayoutParams) this).height == -1) {
                this.f2705X = false;
                if (((ViewGroup.MarginLayoutParams) this).height == 0 && this.f2691J == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f2702U = true;
                }
            }
            if (this.f2712c != -1.0f || this.f2708a != -1 || this.f2710b != -1) {
                this.f2707Z = true;
                this.f2704W = true;
                this.f2705X = true;
                if (!(this.f2735na instanceof Guideline)) {
                    this.f2735na = new Guideline();
                }
                ((Guideline) this.f2735na).m40653v(this.f2700S);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x008a  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00a0  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @android.annotation.TargetApi(17)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void resolveLayoutDirection(int r7) {
            /*
                Method dump skipped, instructions count: 271
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.resolveLayoutDirection(int):void");
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f2708a = -1;
            this.f2710b = -1;
            this.f2712c = -1.0f;
            this.f2714d = -1;
            this.f2716e = -1;
            this.f2718f = -1;
            this.f2720g = -1;
            this.f2722h = -1;
            this.f2724i = -1;
            this.f2726j = -1;
            this.f2728k = -1;
            this.f2730l = -1;
            this.f2732m = -1;
            this.f2734n = 0;
            this.f2736o = 0.0f;
            this.f2738p = -1;
            this.f2739q = -1;
            this.f2740r = -1;
            this.f2741s = -1;
            this.f2742t = -1;
            this.f2743u = -1;
            this.f2744v = -1;
            this.f2745w = -1;
            this.f2746x = -1;
            this.f2747y = -1;
            this.f2748z = 0.5f;
            this.f2682A = 0.5f;
            this.f2683B = null;
            this.f2684C = 0.0f;
            this.f2685D = 1;
            this.f2686E = -1.0f;
            this.f2687F = -1.0f;
            this.f2688G = 0;
            this.f2689H = 0;
            this.f2690I = 0;
            this.f2691J = 0;
            this.f2692K = 0;
            this.f2693L = 0;
            this.f2694M = 0;
            this.f2695N = 0;
            this.f2696O = 1.0f;
            this.f2697P = 1.0f;
            this.f2698Q = -1;
            this.f2699R = -1;
            this.f2700S = -1;
            this.f2701T = false;
            this.f2702U = false;
            this.f2703V = null;
            this.f2704W = true;
            this.f2705X = true;
            this.f2706Y = false;
            this.f2707Z = false;
            this.f2709aa = false;
            this.f2711ba = false;
            this.f2713ca = false;
            this.f2715da = -1;
            this.f2717ea = -1;
            this.f2719fa = -1;
            this.f2721ga = -1;
            this.f2723ha = -1;
            this.f2725ia = -1;
            this.f2727ja = 0.5f;
            this.f2735na = new ConstraintWidget();
            this.f2737oa = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2708a = -1;
            this.f2710b = -1;
            this.f2712c = -1.0f;
            this.f2714d = -1;
            this.f2716e = -1;
            this.f2718f = -1;
            this.f2720g = -1;
            this.f2722h = -1;
            this.f2724i = -1;
            this.f2726j = -1;
            this.f2728k = -1;
            this.f2730l = -1;
            this.f2732m = -1;
            this.f2734n = 0;
            this.f2736o = 0.0f;
            this.f2738p = -1;
            this.f2739q = -1;
            this.f2740r = -1;
            this.f2741s = -1;
            this.f2742t = -1;
            this.f2743u = -1;
            this.f2744v = -1;
            this.f2745w = -1;
            this.f2746x = -1;
            this.f2747y = -1;
            this.f2748z = 0.5f;
            this.f2682A = 0.5f;
            this.f2683B = null;
            this.f2684C = 0.0f;
            this.f2685D = 1;
            this.f2686E = -1.0f;
            this.f2687F = -1.0f;
            this.f2688G = 0;
            this.f2689H = 0;
            this.f2690I = 0;
            this.f2691J = 0;
            this.f2692K = 0;
            this.f2693L = 0;
            this.f2694M = 0;
            this.f2695N = 0;
            this.f2696O = 1.0f;
            this.f2697P = 1.0f;
            this.f2698Q = -1;
            this.f2699R = -1;
            this.f2700S = -1;
            this.f2701T = false;
            this.f2702U = false;
            this.f2703V = null;
            this.f2704W = true;
            this.f2705X = true;
            this.f2706Y = false;
            this.f2707Z = false;
            this.f2709aa = false;
            this.f2711ba = false;
            this.f2713ca = false;
            this.f2715da = -1;
            this.f2717ea = -1;
            this.f2719fa = -1;
            this.f2721ga = -1;
            this.f2723ha = -1;
            this.f2725ia = -1;
            this.f2727ja = 0.5f;
            this.f2735na = new ConstraintWidget();
            this.f2737oa = false;
        }
    }

    /* renamed from: a */
    public void m40527a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        Measurer measurer = this.f2678v;
        int i5 = measurer.f2754e;
        int i6 = i3 + measurer.f2753d;
        int i7 = i4 + i5;
        if (Build.VERSION.SDK_INT >= 11) {
            int resolveSizeAndState = ViewGroup.resolveSizeAndState(i6, i, 0);
            int min = Math.min(this.f2662f, resolveSizeAndState & 16777215);
            int min2 = Math.min(this.f2663g, ViewGroup.resolveSizeAndState(i7, i2, 0) & 16777215);
            if (z) {
                min |= SKWinNTUtils.MEM_RESET_UNDO;
            }
            if (z2) {
                min2 |= SKWinNTUtils.MEM_RESET_UNDO;
            }
            setMeasuredDimension(min, min2);
            this.f2670n = min;
            this.f2671o = min2;
            return;
        }
        setMeasuredDimension(i6, i7);
        this.f2670n = i6;
        this.f2671o = i7;
    }

    /* renamed from: a */
    public boolean m40529a() {
        if (Build.VERSION.SDK_INT < 17) {
            return false;
        }
        return ((getContext().getApplicationInfo().flags & SKWinNTUtils.MEM_PHYSICAL) != 0) && 1 == getLayoutDirection();
    }

    /* renamed from: a */
    public void m40521a(ConstraintWidgetContainer constraintWidgetContainer, int i, int i2, int i3, int i4) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        Measurer measurer = this.f2678v;
        int i5 = measurer.f2754e;
        int i6 = measurer.f2753d;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        int childCount = getChildCount();
        if (i == Integer.MIN_VALUE) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i2 = Math.max(0, this.f2660d);
            }
        } else if (i == 0) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i2 = Math.max(0, this.f2660d);
            }
            i2 = 0;
        } else if (i != 1073741824) {
            dimensionBehaviour = dimensionBehaviour2;
            i2 = 0;
        } else {
            i2 = Math.min(this.f2662f - i6, i2);
            dimensionBehaviour = dimensionBehaviour2;
        }
        if (i3 == Integer.MIN_VALUE) {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i4 = Math.max(0, this.f2661e);
            }
        } else if (i3 != 0) {
            if (i3 == 1073741824) {
                i4 = Math.min(this.f2663g - i5, i4);
            }
            i4 = 0;
        } else {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i4 = Math.max(0, this.f2661e);
            }
            i4 = 0;
        }
        if (!(i2 == constraintWidgetContainer.m40821A() && i4 == constraintWidgetContainer.m40768k())) {
            constraintWidgetContainer.m40739Q();
        }
        constraintWidgetContainer.m40753r(0);
        constraintWidgetContainer.m40751s(0);
        constraintWidgetContainer.m40765l(this.f2662f - i6);
        constraintWidgetContainer.m40767k(this.f2663g - i5);
        constraintWidgetContainer.m40761n(0);
        constraintWidgetContainer.m40763m(0);
        constraintWidgetContainer.m40803a(dimensionBehaviour);
        constraintWidgetContainer.m40755q(i2);
        constraintWidgetContainer.m40791b(dimensionBehaviour2);
        constraintWidgetContainer.m40771i(i4);
        constraintWidgetContainer.m40761n(this.f2660d - i6);
        constraintWidgetContainer.m40763m(this.f2661e - i5);
    }
}
