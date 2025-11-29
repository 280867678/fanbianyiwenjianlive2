package android.support.constraint;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.support.constraint.C0061g;
import android.support.constraint.p012a.Metrics;
import android.support.constraint.p012a.p013a.Analyzer;
import android.support.constraint.p012a.p013a.ConstraintAnchor;
import android.support.constraint.p012a.p013a.ConstraintWidget;
import android.support.constraint.p012a.p013a.ConstraintWidgetContainer;
import android.support.constraint.p012a.p013a.Guideline;
import android.support.constraint.p012a.p013a.ResolutionAnchor;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.zhihu.matisse.filter.Filter;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    static final boolean ALLOWS_EMBEDDED = false;
    private static final boolean CACHE_MEASURED_DIMENSION = false;
    private static final boolean DEBUG = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-1.1.3";
    private Metrics mMetrics;
    SparseArray<View> mChildrenByIds = new SparseArray<>();
    private ArrayList<ConstraintHelper> mConstraintHelpers = new ArrayList<>(4);
    private final ArrayList<ConstraintWidget> mVariableDimensionsWidgets = new ArrayList<>(100);
    ConstraintWidgetContainer mLayoutWidget = new ConstraintWidgetContainer();
    private int mMinWidth = 0;
    private int mMinHeight = 0;
    private int mMaxWidth = Filter.MAX;
    private int mMaxHeight = Filter.MAX;
    private boolean mDirtyHierarchy = true;
    private int mOptimizationLevel = 7;
    private ConstraintSet mConstraintSet = null;
    private int mConstraintSetId = -1;
    private HashMap<String, Integer> mDesignIds = new HashMap<>();
    private int mLastMeasureWidth = -1;
    private int mLastMeasureHeight = -1;
    int mLastMeasureWidthSize = -1;
    int mLastMeasureHeightSize = -1;
    int mLastMeasureWidthMode = 0;
    int mLastMeasureHeightMode = 0;

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public void setDesignInformation(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.mDesignIds.put(str, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    public Object getDesignInformation(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> hashMap = this.mDesignIds;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public ConstraintLayout(Context context) {
        super(context);
        init(null);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet);
    }

    @Override // android.view.View
    public void setId(int i) {
        this.mChildrenByIds.remove(getId());
        super.setId(i);
        this.mChildrenByIds.put(getId(), this);
    }

    private void init(AttributeSet attributeSet) {
        this.mLayoutWidget.m26046a(this);
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0061g.C0063b.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0061g.C0063b.ConstraintLayout_Layout_android_minWidth) {
                    this.mMinWidth = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == C0061g.C0063b.ConstraintLayout_Layout_android_minHeight) {
                    this.mMinHeight = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == C0061g.C0063b.ConstraintLayout_Layout_android_maxWidth) {
                    this.mMaxWidth = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == C0061g.C0063b.ConstraintLayout_Layout_android_maxHeight) {
                    this.mMaxHeight = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == C0061g.C0063b.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.mOptimizationLevel = obtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == C0061g.C0063b.ConstraintLayout_Layout_constraintSet) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        this.mConstraintSet = new ConstraintSet();
                        this.mConstraintSet.m25838a(getContext(), resourceId);
                    } catch (Resources.NotFoundException unused) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.mLayoutWidget.m25979a(this.mOptimizationLevel);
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
        ConstraintWidget viewWidget = getViewWidget(view);
        if ((view instanceof C0060e) && !(viewWidget instanceof Guideline)) {
            C0042a aVar = (C0042a) view.getLayoutParams();
            aVar.f217al = new Guideline();
            aVar.f203Y = true;
            ((Guideline) aVar.f217al).m25959a(aVar.f197S);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper bVar = (ConstraintHelper) view;
            bVar.m25844a();
            ((C0042a) view.getLayoutParams()).f204Z = true;
            if (!this.mConstraintHelpers.contains(bVar)) {
                this.mConstraintHelpers.add(bVar);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewRemoved(view);
        }
        this.mChildrenByIds.remove(view.getId());
        ConstraintWidget viewWidget = getViewWidget(view);
        this.mLayoutWidget.m25914c(viewWidget);
        this.mConstraintHelpers.remove(view);
        this.mVariableDimensionsWidgets.remove(viewWidget);
        this.mDirtyHierarchy = true;
    }

    public void setMinWidth(int i) {
        if (i != this.mMinWidth) {
            this.mMinWidth = i;
            requestLayout();
        }
    }

    public void setMinHeight(int i) {
        if (i != this.mMinHeight) {
            this.mMinHeight = i;
            requestLayout();
        }
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public void setMaxWidth(int i) {
        if (i != this.mMaxWidth) {
            this.mMaxWidth = i;
            requestLayout();
        }
    }

    public void setMaxHeight(int i) {
        if (i != this.mMaxHeight) {
            this.mMaxHeight = i;
            requestLayout();
        }
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    private void updateHierarchy() {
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
            this.mVariableDimensionsWidgets.clear();
            setChildrenConstraints();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void setChildrenConstraints() {
        /*
            Method dump skipped, instructions count: 1043
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.ConstraintLayout.setChildrenConstraints():void");
    }

    private final ConstraintWidget getTargetWidget(int i) {
        if (i == 0) {
            return this.mLayoutWidget;
        }
        View view = this.mChildrenByIds.get(i);
        if (view == null && (view = findViewById(i)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        return ((C0042a) view.getLayoutParams()).f217al;
    }

    public final ConstraintWidget getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        return ((C0042a) view.getLayoutParams()).f217al;
    }

    private void internalMeasureChildren(int i, int i2) {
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
                C0042a aVar = (C0042a) childAt.getLayoutParams();
                ConstraintWidget fVar = aVar.f217al;
                if (!aVar.f203Y && !aVar.f204Z) {
                    fVar.m26026e(childAt.getVisibility());
                    int i6 = aVar.width;
                    int i7 = aVar.height;
                    if (aVar.f200V || aVar.f201W || (!aVar.f200V && aVar.f187I == 1) || aVar.width == -1 || (!aVar.f201W && (aVar.f188J == 1 || aVar.height == -1))) {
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
                        Metrics fVar2 = this.mMetrics;
                        if (fVar2 != null) {
                            fVar2.f490a++;
                        }
                        fVar.m26037b(i6 == -2);
                        fVar.m26032c(i7 == -2);
                        i6 = childAt.getMeasuredWidth();
                        i7 = childAt.getMeasuredHeight();
                    } else {
                        z2 = false;
                        z = false;
                    }
                    fVar.m26016j(i6);
                    fVar.m26014k(i7);
                    if (z2) {
                        fVar.m26008n(i6);
                    }
                    if (z) {
                        fVar.m26006o(i7);
                    }
                    if (aVar.f202X && (baseline = childAt.getBaseline()) != -1) {
                        fVar.m26002q(baseline);
                    }
                }
            }
        }
    }

    private void updatePostMeasures() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof Placeholder) {
                ((Placeholder) childAt).m25821b(this);
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                this.mConstraintHelpers.get(i2).m25839c(this);
            }
        }
    }

    private void internalMeasureDimensions(int i, int i2) {
        long j;
        int i3;
        int i4;
        int i5;
        boolean z;
        boolean z2;
        boolean z3;
        int i6;
        int i7;
        C0042a aVar;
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
                C0042a aVar2 = (C0042a) childAt.getLayoutParams();
                ConstraintWidget fVar = aVar2.f217al;
                if (aVar2.f203Y) {
                    paddingTop = paddingTop;
                } else if (aVar2.f204Z) {
                    paddingTop = paddingTop;
                } else {
                    fVar.m26026e(childAt.getVisibility());
                    int i11 = aVar2.width;
                    int i12 = aVar2.height;
                    if (i11 == 0 || i12 == 0) {
                        paddingTop = paddingTop;
                        fVar.m26019i().m25928e();
                        fVar.m26017j().m25928e();
                    } else {
                        boolean z4 = i11 == -2;
                        int childMeasureSpec = getChildMeasureSpec(i, paddingLeft, i11);
                        boolean z5 = i12 == -2;
                        childAt.measure(childMeasureSpec, getChildMeasureSpec(i9, paddingTop, i12));
                        Metrics fVar2 = constraintLayout.mMetrics;
                        if (fVar2 != null) {
                            paddingTop = paddingTop;
                            fVar2.f490a++;
                            i8 = -2;
                        } else {
                            paddingTop = paddingTop;
                            i8 = -2;
                        }
                        fVar.m26037b(i11 == i8);
                        fVar.m26032c(i12 == i8);
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        fVar.m26016j(measuredWidth);
                        fVar.m26014k(measuredHeight);
                        if (z4) {
                            fVar.m26008n(measuredWidth);
                        }
                        if (z5) {
                            fVar.m26006o(measuredHeight);
                        }
                        if (aVar2.f202X && (baseline2 = childAt.getBaseline()) != -1) {
                            fVar.m26002q(baseline2);
                        }
                        if (aVar2.f200V && aVar2.f201W) {
                            fVar.m26019i().m25933a(measuredWidth);
                            fVar.m26017j().m25933a(measuredHeight);
                        }
                    }
                }
            }
            i10++;
            i9 = i2;
        }
        constraintLayout.mLayoutWidget.m25984P();
        int i13 = 0;
        while (i13 < childCount) {
            View childAt2 = constraintLayout.getChildAt(i13);
            if (childAt2.getVisibility() == i3) {
                i4 = i13;
                childCount = childCount;
                j = j;
            } else {
                C0042a aVar3 = (C0042a) childAt2.getLayoutParams();
                ConstraintWidget fVar3 = aVar3.f217al;
                if (aVar3.f203Y) {
                    i4 = i13;
                    childCount = childCount;
                    j = j;
                } else if (aVar3.f204Z) {
                    i4 = i13;
                    childCount = childCount;
                    j = j;
                } else {
                    fVar3.m26026e(childAt2.getVisibility());
                    int i14 = aVar3.width;
                    int i15 = aVar3.height;
                    if (i14 == 0 || i15 == 0) {
                        ResolutionAnchor a = fVar3.mo25958a(ConstraintAnchor.EnumC0048c.LEFT).m26079a();
                        ResolutionAnchor a2 = fVar3.mo25958a(ConstraintAnchor.EnumC0048c.RIGHT).m26079a();
                        boolean z6 = (fVar3.mo25958a(ConstraintAnchor.EnumC0048c.LEFT).m26069g() == null || fVar3.mo25958a(ConstraintAnchor.EnumC0048c.RIGHT).m26069g() == null) ? false : true;
                        ResolutionAnchor a3 = fVar3.mo25958a(ConstraintAnchor.EnumC0048c.TOP).m26079a();
                        ResolutionAnchor a4 = fVar3.mo25958a(ConstraintAnchor.EnumC0048c.BOTTOM).m26079a();
                        childCount = childCount;
                        boolean z7 = (fVar3.mo25958a(ConstraintAnchor.EnumC0048c.TOP).m26069g() == null || fVar3.mo25958a(ConstraintAnchor.EnumC0048c.BOTTOM).m26069g() == null) ? false : true;
                        if (i14 != 0 || i15 != 0 || !z6 || !z7) {
                            i4 = i13;
                            boolean z8 = constraintLayout.mLayoutWidget.m26062F() != ConstraintWidget.EnumC0050a.WRAP_CONTENT;
                            boolean z9 = constraintLayout.mLayoutWidget.m26061G() != ConstraintWidget.EnumC0050a.WRAP_CONTENT;
                            if (!z8) {
                                fVar3.m26019i().m25928e();
                            }
                            if (!z9) {
                                fVar3.m26017j().m25928e();
                            }
                            if (i14 == 0) {
                                if (!z8 || !fVar3.m26031d() || !z6 || !a.m25926g() || !a2.m25926g()) {
                                    i5 = getChildMeasureSpec(i, paddingLeft, -2);
                                    z = true;
                                    z8 = false;
                                } else {
                                    i14 = (int) (a2.m25934d() - a.m25934d());
                                    fVar3.m26019i().m25933a(i14);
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
                                if (!z9 || !fVar3.m26027e() || !z7 || !a3.m25926g() || !a4.m25926g()) {
                                    i6 = getChildMeasureSpec(i2, paddingTop, -2);
                                    z3 = true;
                                    z2 = false;
                                } else {
                                    i15 = (int) (a4.m25934d() - a3.m25934d());
                                    fVar3.m26017j().m25933a(i15);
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
                            Metrics fVar4 = constraintLayout.mMetrics;
                            if (fVar4 != null) {
                                j = 1;
                                fVar4.f490a++;
                                i7 = -2;
                            } else {
                                j = 1;
                                i7 = -2;
                            }
                            fVar3.m26037b(i14 == i7);
                            fVar3.m26032c(i15 == i7);
                            int measuredWidth2 = childAt2.getMeasuredWidth();
                            int measuredHeight2 = childAt2.getMeasuredHeight();
                            fVar3.m26016j(measuredWidth2);
                            fVar3.m26014k(measuredHeight2);
                            if (z) {
                                fVar3.m26008n(measuredWidth2);
                            }
                            if (z3) {
                                fVar3.m26006o(measuredHeight2);
                            }
                            if (z8) {
                                fVar3.m26019i().m25933a(measuredWidth2);
                            } else {
                                fVar3.m26019i().m25932c();
                            }
                            if (z2) {
                                fVar3.m26017j().m25933a(measuredHeight2);
                                aVar = aVar3;
                            } else {
                                fVar3.m26017j().m25932c();
                                aVar = aVar3;
                            }
                            if (aVar.f202X && (baseline = childAt2.getBaseline()) != -1) {
                                fVar3.m26002q(baseline);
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

    public void fillMetrics(Metrics fVar) {
        this.mMetrics = fVar;
        this.mLayoutWidget.m25976a(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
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
        this.mLayoutWidget.m26020h(paddingLeft);
        this.mLayoutWidget.m26018i(paddingTop);
        this.mLayoutWidget.m26034c(this.mMaxWidth);
        this.mLayoutWidget.m26029d(this.mMaxHeight);
        if (Build.VERSION.SDK_INT >= 17) {
            this.mLayoutWidget.m25975a(getLayoutDirection() == 1);
        }
        setSelfDimensionBehaviour(i, i2);
        int p = this.mLayoutWidget.m26005p();
        int r = this.mLayoutWidget.m26001r();
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            updateHierarchy();
            z = true;
        } else {
            z = false;
        }
        boolean z3 = (this.mOptimizationLevel & 8) == 8;
        if (z3) {
            this.mLayoutWidget.m25985O();
            this.mLayoutWidget.m25971f(p, r);
            internalMeasureDimensions(i, i2);
        } else {
            internalMeasureChildren(i, i2);
        }
        updatePostMeasures();
        if (getChildCount() > 0 && z) {
            Analyzer.m26091a(this.mLayoutWidget);
        }
        if (this.mLayoutWidget.f402as) {
            if (this.mLayoutWidget.f403at && mode == Integer.MIN_VALUE) {
                if (this.mLayoutWidget.f405av < size) {
                    ConstraintWidgetContainer gVar = this.mLayoutWidget;
                    gVar.m26016j(gVar.f405av);
                }
                this.mLayoutWidget.m26050a(ConstraintWidget.EnumC0050a.FIXED);
            }
            if (this.mLayoutWidget.f404au && mode2 == Integer.MIN_VALUE) {
                if (this.mLayoutWidget.f406aw < size2) {
                    ConstraintWidgetContainer gVar2 = this.mLayoutWidget;
                    gVar2.m26014k(gVar2.f406aw);
                }
                this.mLayoutWidget.m26040b(ConstraintWidget.EnumC0050a.FIXED);
            }
        }
        if ((this.mOptimizationLevel & 32) == 32) {
            int p2 = this.mLayoutWidget.m26005p();
            int r2 = this.mLayoutWidget.m26001r();
            if (this.mLastMeasureWidth != p2 && mode == 1073741824) {
                Analyzer.m26088a(this.mLayoutWidget.f401ar, 0, p2);
            }
            if (this.mLastMeasureHeight != r2 && mode2 == 1073741824) {
                Analyzer.m26088a(this.mLayoutWidget.f401ar, 1, r2);
            }
            if (this.mLayoutWidget.f403at && this.mLayoutWidget.f405av > size) {
                Analyzer.m26088a(this.mLayoutWidget.f401ar, 0, size);
            }
            if (this.mLayoutWidget.f404au && this.mLayoutWidget.f406aw > size2) {
                Analyzer.m26088a(this.mLayoutWidget.f401ar, 1, size2);
            }
        }
        if (getChildCount() > 0) {
            solveLinearSystem("First pass");
        }
        int size3 = this.mVariableDimensionsWidgets.size();
        int paddingBottom = paddingTop + getPaddingBottom();
        int paddingRight = paddingLeft + getPaddingRight();
        if (size3 > 0) {
            boolean z4 = this.mLayoutWidget.m26062F() == ConstraintWidget.EnumC0050a.WRAP_CONTENT;
            boolean z5 = this.mLayoutWidget.m26061G() == ConstraintWidget.EnumC0050a.WRAP_CONTENT;
            int max = Math.max(this.mLayoutWidget.m26005p(), this.mMinWidth);
            int max2 = Math.max(this.mLayoutWidget.m26001r(), this.mMinHeight);
            int i7 = 0;
            boolean z6 = false;
            int i8 = 0;
            while (i7 < size3) {
                ConstraintWidget fVar = this.mVariableDimensionsWidgets.get(i7);
                View view = (View) fVar.m26064B();
                if (view == null) {
                    p = p;
                    z6 = z6;
                    r = r;
                    i8 = i8;
                } else {
                    r = r;
                    C0042a aVar = (C0042a) view.getLayoutParams();
                    p = p;
                    if (aVar.f204Z) {
                        z6 = z6;
                        i8 = i8;
                    } else if (aVar.f203Y) {
                        z6 = z6;
                        i8 = i8;
                    } else {
                        z6 = z6;
                        if (view.getVisibility() == 8) {
                            i8 = i8;
                        } else if (!z3 || !fVar.m26019i().m25926g() || !fVar.m26017j().m25926g()) {
                            if (aVar.width != -2 || !aVar.f200V) {
                                i4 = View.MeasureSpec.makeMeasureSpec(fVar.m26005p(), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
                            } else {
                                i4 = getChildMeasureSpec(i6, paddingRight, aVar.width);
                            }
                            if (aVar.height != -2 || !aVar.f201W) {
                                i5 = View.MeasureSpec.makeMeasureSpec(fVar.m26001r(), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
                            } else {
                                i5 = getChildMeasureSpec(i2, paddingBottom, aVar.height);
                            }
                            view.measure(i4, i5);
                            Metrics fVar2 = this.mMetrics;
                            if (fVar2 != null) {
                                fVar2.f491b++;
                            }
                            int measuredWidth = view.getMeasuredWidth();
                            int measuredHeight = view.getMeasuredHeight();
                            if (measuredWidth != fVar.m26005p()) {
                                fVar.m26016j(measuredWidth);
                                if (z3) {
                                    fVar.m26019i().m25933a(measuredWidth);
                                }
                                if (z4 && fVar.m25992x() > max) {
                                    max = Math.max(max, fVar.m25992x() + fVar.mo25958a(ConstraintAnchor.EnumC0048c.RIGHT).m26071e());
                                }
                                z6 = true;
                            }
                            if (measuredHeight != fVar.m26001r()) {
                                fVar.m26014k(measuredHeight);
                                if (z3) {
                                    fVar.m26017j().m25933a(measuredHeight);
                                }
                                if (z5 && fVar.m25991y() > max2) {
                                    max2 = Math.max(max2, fVar.m25991y() + fVar.mo25958a(ConstraintAnchor.EnumC0048c.BOTTOM).m26071e());
                                }
                                z6 = true;
                            }
                            if (!(!aVar.f202X || (baseline = view.getBaseline()) == -1 || baseline == fVar.m26065A())) {
                                fVar.m26002q(baseline);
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
                this.mLayoutWidget.m26016j(p);
                this.mLayoutWidget.m26014k(r);
                if (z3) {
                    this.mLayoutWidget.m25984P();
                }
                solveLinearSystem("2nd pass");
                if (this.mLayoutWidget.m26005p() < max) {
                    this.mLayoutWidget.m26016j(max);
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.mLayoutWidget.m26001r() < max2) {
                    this.mLayoutWidget.m26014k(max2);
                    z2 = true;
                }
                if (z2) {
                    solveLinearSystem("3rd pass");
                }
            }
            for (int i9 = 0; i9 < size3; i9++) {
                ConstraintWidget fVar3 = this.mVariableDimensionsWidgets.get(i9);
                View view2 = (View) fVar3.m26064B();
                if (!(view2 == null || ((view2.getMeasuredWidth() == fVar3.m26005p() && view2.getMeasuredHeight() == fVar3.m26001r()) || fVar3.m26013l() == 8))) {
                    view2.measure(View.MeasureSpec.makeMeasureSpec(fVar3.m26005p(), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE), View.MeasureSpec.makeMeasureSpec(fVar3.m26001r(), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
                    Metrics fVar4 = this.mMetrics;
                    if (fVar4 != null) {
                        fVar4.f491b++;
                    }
                }
            }
        } else {
            i3 = 0;
        }
        int p3 = this.mLayoutWidget.m26005p() + paddingRight;
        int r3 = this.mLayoutWidget.m26001r() + paddingBottom;
        if (Build.VERSION.SDK_INT >= 11) {
            int min = Math.min(this.mMaxWidth, resolveSizeAndState(p3, i, i3) & 16777215);
            int min2 = Math.min(this.mMaxHeight, resolveSizeAndState(r3, i2, i3 << 16) & 16777215);
            if (this.mLayoutWidget.m25988K()) {
                min |= NTLMConstants.FLAG_UNIDENTIFIED_7;
            }
            if (this.mLayoutWidget.m25987L()) {
                min2 |= NTLMConstants.FLAG_UNIDENTIFIED_7;
            }
            setMeasuredDimension(min, min2);
            this.mLastMeasureWidth = min;
            this.mLastMeasureHeight = min2;
            return;
        }
        setMeasuredDimension(p3, r3);
        this.mLastMeasureWidth = p3;
        this.mLastMeasureHeight = r3;
    }

    private void setSelfDimensionBehaviour(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        ConstraintWidget.EnumC0050a aVar = ConstraintWidget.EnumC0050a.FIXED;
        ConstraintWidget.EnumC0050a aVar2 = ConstraintWidget.EnumC0050a.FIXED;
        getLayoutParams();
        if (mode == Integer.MIN_VALUE) {
            aVar = ConstraintWidget.EnumC0050a.WRAP_CONTENT;
        } else if (mode != 0) {
            size = mode != 1073741824 ? 0 : Math.min(this.mMaxWidth, size) - paddingLeft;
        } else {
            aVar = ConstraintWidget.EnumC0050a.WRAP_CONTENT;
            size = 0;
        }
        if (mode2 == Integer.MIN_VALUE) {
            aVar2 = ConstraintWidget.EnumC0050a.WRAP_CONTENT;
        } else if (mode2 != 0) {
            size2 = mode2 != 1073741824 ? 0 : Math.min(this.mMaxHeight, size2) - paddingTop;
        } else {
            aVar2 = ConstraintWidget.EnumC0050a.WRAP_CONTENT;
            size2 = 0;
        }
        this.mLayoutWidget.m26012l(0);
        this.mLayoutWidget.m26010m(0);
        this.mLayoutWidget.m26050a(aVar);
        this.mLayoutWidget.m26016j(size);
        this.mLayoutWidget.m26040b(aVar2);
        this.mLayoutWidget.m26014k(size2);
        this.mLayoutWidget.m26012l((this.mMinWidth - getPaddingLeft()) - getPaddingRight());
        this.mLayoutWidget.m26010m((this.mMinHeight - getPaddingTop()) - getPaddingBottom());
    }

    protected void solveLinearSystem(String str) {
        this.mLayoutWidget.mo25920N();
        Metrics fVar = this.mMetrics;
        if (fVar != null) {
            fVar.f492c++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            C0042a aVar = (C0042a) childAt.getLayoutParams();
            ConstraintWidget fVar = aVar.f217al;
            if ((childAt.getVisibility() != 8 || aVar.f203Y || aVar.f204Z || isInEditMode) && !aVar.f206aa) {
                int t = fVar.m25997t();
                int u = fVar.m25995u();
                int p = fVar.m26005p() + t;
                int r = fVar.m26001r() + u;
                childAt.layout(t, u, p, r);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(t, u, p, r);
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.mConstraintHelpers.get(i6).m25840b(this);
            }
        }
    }

    public void setOptimizationLevel(int i) {
        this.mLayoutWidget.m25979a(i);
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.m25989J();
    }

    @Override // android.view.ViewGroup
    public C0042a generateLayoutParams(AttributeSet attributeSet) {
        return new C0042a(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public C0042a generateDefaultLayoutParams() {
        return new C0042a(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0042a(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0042a;
    }

    public void setConstraintSet(ConstraintSet cVar) {
        this.mConstraintSet = cVar;
    }

    public View getViewById(int i) {
        return this.mChildrenByIds.get(i);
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
                        paint.setColor(-65536);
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

    /* renamed from: android.support.constraint.ConstraintLayout$a */
    /* loaded from: classes.dex */
    public static class C0042a extends ViewGroup.MarginLayoutParams {

        /* renamed from: A */
        public float f179A;

        /* renamed from: B */
        public String f180B;

        /* renamed from: C */
        float f181C;

        /* renamed from: D */
        int f182D;

        /* renamed from: E */
        public float f183E;

        /* renamed from: F */
        public float f184F;

        /* renamed from: G */
        public int f185G;

        /* renamed from: H */
        public int f186H;

        /* renamed from: I */
        public int f187I;

        /* renamed from: J */
        public int f188J;

        /* renamed from: K */
        public int f189K;

        /* renamed from: L */
        public int f190L;

        /* renamed from: M */
        public int f191M;

        /* renamed from: N */
        public int f192N;

        /* renamed from: O */
        public float f193O;

        /* renamed from: P */
        public float f194P;

        /* renamed from: Q */
        public int f195Q;

        /* renamed from: R */
        public int f196R;

        /* renamed from: S */
        public int f197S;

        /* renamed from: T */
        public boolean f198T;

        /* renamed from: U */
        public boolean f199U;

        /* renamed from: V */
        boolean f200V;

        /* renamed from: W */
        boolean f201W;

        /* renamed from: X */
        boolean f202X;

        /* renamed from: Y */
        boolean f203Y;

        /* renamed from: Z */
        boolean f204Z;

        /* renamed from: a */
        public int f205a;

        /* renamed from: aa */
        boolean f206aa;

        /* renamed from: ab */
        int f207ab;

        /* renamed from: ac */
        int f208ac;

        /* renamed from: ad */
        int f209ad;

        /* renamed from: ae */
        int f210ae;

        /* renamed from: af */
        int f211af;

        /* renamed from: ag */
        int f212ag;

        /* renamed from: ah */
        float f213ah;

        /* renamed from: ai */
        int f214ai;

        /* renamed from: aj */
        int f215aj;

        /* renamed from: ak */
        float f216ak;

        /* renamed from: al */
        ConstraintWidget f217al;

        /* renamed from: am */
        public boolean f218am;

        /* renamed from: b */
        public int f219b;

        /* renamed from: c */
        public float f220c;

        /* renamed from: d */
        public int f221d;

        /* renamed from: e */
        public int f222e;

        /* renamed from: f */
        public int f223f;

        /* renamed from: g */
        public int f224g;

        /* renamed from: h */
        public int f225h;

        /* renamed from: i */
        public int f226i;

        /* renamed from: j */
        public int f227j;

        /* renamed from: k */
        public int f228k;

        /* renamed from: l */
        public int f229l;

        /* renamed from: m */
        public int f230m;

        /* renamed from: n */
        public int f231n;

        /* renamed from: o */
        public float f232o;

        /* renamed from: p */
        public int f233p;

        /* renamed from: q */
        public int f234q;

        /* renamed from: r */
        public int f235r;

        /* renamed from: s */
        public int f236s;

        /* renamed from: t */
        public int f237t;

        /* renamed from: u */
        public int f238u;

        /* renamed from: v */
        public int f239v;

        /* renamed from: w */
        public int f240w;

        /* renamed from: x */
        public int f241x;

        /* renamed from: y */
        public int f242y;

        /* renamed from: z */
        public float f243z;

        /* renamed from: android.support.constraint.ConstraintLayout$a$a */
        /* loaded from: classes.dex */
        private static class C0043a {

            /* renamed from: a */
            public static final SparseIntArray f244a = new SparseIntArray();

            static {
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintCircle, 2);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_android_orientation, 1);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                f244a.append(C0061g.C0063b.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
            }
        }

        public C0042a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            int i;
            this.f205a = -1;
            this.f219b = -1;
            this.f220c = -1.0f;
            this.f221d = -1;
            this.f222e = -1;
            this.f223f = -1;
            this.f224g = -1;
            this.f225h = -1;
            this.f226i = -1;
            this.f227j = -1;
            this.f228k = -1;
            this.f229l = -1;
            this.f230m = -1;
            this.f231n = 0;
            this.f232o = 0.0f;
            this.f233p = -1;
            this.f234q = -1;
            this.f235r = -1;
            this.f236s = -1;
            this.f237t = -1;
            this.f238u = -1;
            this.f239v = -1;
            this.f240w = -1;
            this.f241x = -1;
            this.f242y = -1;
            this.f243z = 0.5f;
            this.f179A = 0.5f;
            this.f180B = null;
            this.f181C = 0.0f;
            this.f182D = 1;
            this.f183E = -1.0f;
            this.f184F = -1.0f;
            this.f185G = 0;
            this.f186H = 0;
            this.f187I = 0;
            this.f188J = 0;
            this.f189K = 0;
            this.f190L = 0;
            this.f191M = 0;
            this.f192N = 0;
            this.f193O = 1.0f;
            this.f194P = 1.0f;
            this.f195Q = -1;
            this.f196R = -1;
            this.f197S = -1;
            this.f198T = false;
            this.f199U = false;
            this.f200V = true;
            this.f201W = true;
            this.f202X = false;
            this.f203Y = false;
            this.f204Z = false;
            this.f206aa = false;
            this.f207ab = -1;
            this.f208ac = -1;
            this.f209ad = -1;
            this.f210ae = -1;
            this.f211af = -1;
            this.f212ag = -1;
            this.f213ah = 0.5f;
            this.f217al = new ConstraintWidget();
            this.f218am = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0061g.C0063b.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                switch (C0043a.f244a.get(index)) {
                    case 1:
                        this.f197S = obtainStyledAttributes.getInt(index, this.f197S);
                        break;
                    case 2:
                        this.f230m = obtainStyledAttributes.getResourceId(index, this.f230m);
                        if (this.f230m == -1) {
                            this.f230m = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f231n = obtainStyledAttributes.getDimensionPixelSize(index, this.f231n);
                        break;
                    case 4:
                        this.f232o = obtainStyledAttributes.getFloat(index, this.f232o) % 360.0f;
                        float f = this.f232o;
                        if (f < 0.0f) {
                            this.f232o = (360.0f - f) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f205a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f205a);
                        break;
                    case 6:
                        this.f219b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f219b);
                        break;
                    case 7:
                        this.f220c = obtainStyledAttributes.getFloat(index, this.f220c);
                        break;
                    case 8:
                        this.f221d = obtainStyledAttributes.getResourceId(index, this.f221d);
                        if (this.f221d == -1) {
                            this.f221d = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        this.f222e = obtainStyledAttributes.getResourceId(index, this.f222e);
                        if (this.f222e == -1) {
                            this.f222e = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        this.f223f = obtainStyledAttributes.getResourceId(index, this.f223f);
                        if (this.f223f == -1) {
                            this.f223f = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        this.f224g = obtainStyledAttributes.getResourceId(index, this.f224g);
                        if (this.f224g == -1) {
                            this.f224g = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        this.f225h = obtainStyledAttributes.getResourceId(index, this.f225h);
                        if (this.f225h == -1) {
                            this.f225h = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        this.f226i = obtainStyledAttributes.getResourceId(index, this.f226i);
                        if (this.f226i == -1) {
                            this.f226i = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        this.f227j = obtainStyledAttributes.getResourceId(index, this.f227j);
                        if (this.f227j == -1) {
                            this.f227j = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        this.f228k = obtainStyledAttributes.getResourceId(index, this.f228k);
                        if (this.f228k == -1) {
                            this.f228k = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        this.f229l = obtainStyledAttributes.getResourceId(index, this.f229l);
                        if (this.f229l == -1) {
                            this.f229l = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        this.f233p = obtainStyledAttributes.getResourceId(index, this.f233p);
                        if (this.f233p == -1) {
                            this.f233p = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        this.f234q = obtainStyledAttributes.getResourceId(index, this.f234q);
                        if (this.f234q == -1) {
                            this.f234q = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        this.f235r = obtainStyledAttributes.getResourceId(index, this.f235r);
                        if (this.f235r == -1) {
                            this.f235r = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        this.f236s = obtainStyledAttributes.getResourceId(index, this.f236s);
                        if (this.f236s == -1) {
                            this.f236s = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f237t = obtainStyledAttributes.getDimensionPixelSize(index, this.f237t);
                        break;
                    case 22:
                        this.f238u = obtainStyledAttributes.getDimensionPixelSize(index, this.f238u);
                        break;
                    case 23:
                        this.f239v = obtainStyledAttributes.getDimensionPixelSize(index, this.f239v);
                        break;
                    case 24:
                        this.f240w = obtainStyledAttributes.getDimensionPixelSize(index, this.f240w);
                        break;
                    case 25:
                        this.f241x = obtainStyledAttributes.getDimensionPixelSize(index, this.f241x);
                        break;
                    case 26:
                        this.f242y = obtainStyledAttributes.getDimensionPixelSize(index, this.f242y);
                        break;
                    case 27:
                        this.f198T = obtainStyledAttributes.getBoolean(index, this.f198T);
                        break;
                    case 28:
                        this.f199U = obtainStyledAttributes.getBoolean(index, this.f199U);
                        break;
                    case 29:
                        this.f243z = obtainStyledAttributes.getFloat(index, this.f243z);
                        break;
                    case 30:
                        this.f179A = obtainStyledAttributes.getFloat(index, this.f179A);
                        break;
                    case 31:
                        this.f187I = obtainStyledAttributes.getInt(index, 0);
                        if (this.f187I == 1) {
                            Log.e(ConstraintLayout.TAG, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        this.f188J = obtainStyledAttributes.getInt(index, 0);
                        if (this.f188J == 1) {
                            Log.e(ConstraintLayout.TAG, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 33:
                        try {
                            this.f189K = obtainStyledAttributes.getDimensionPixelSize(index, this.f189K);
                            break;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.f189K) == -2) {
                                this.f189K = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.f191M = obtainStyledAttributes.getDimensionPixelSize(index, this.f191M);
                            break;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.f191M) == -2) {
                                this.f191M = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.f193O = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f193O));
                        break;
                    case 36:
                        try {
                            this.f190L = obtainStyledAttributes.getDimensionPixelSize(index, this.f190L);
                            break;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.f190L) == -2) {
                                this.f190L = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.f192N = obtainStyledAttributes.getDimensionPixelSize(index, this.f192N);
                            break;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.f192N) == -2) {
                                this.f192N = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.f194P = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f194P));
                        break;
                    case 44:
                        this.f180B = obtainStyledAttributes.getString(index);
                        this.f181C = Float.NaN;
                        this.f182D = -1;
                        String str = this.f180B;
                        if (str != null) {
                            int length = str.length();
                            int indexOf = this.f180B.indexOf(44);
                            if (indexOf <= 0 || indexOf >= length - 1) {
                                i = 0;
                            } else {
                                String substring = this.f180B.substring(0, indexOf);
                                if (substring.equalsIgnoreCase("W")) {
                                    this.f182D = 0;
                                } else if (substring.equalsIgnoreCase("H")) {
                                    this.f182D = 1;
                                }
                                i = indexOf + 1;
                            }
                            int indexOf2 = this.f180B.indexOf(58);
                            if (indexOf2 < 0 || indexOf2 >= length - 1) {
                                String substring2 = this.f180B.substring(i);
                                if (substring2.length() > 0) {
                                    this.f181C = Float.parseFloat(substring2);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                String substring3 = this.f180B.substring(i, indexOf2);
                                String substring4 = this.f180B.substring(indexOf2 + 1);
                                if (substring3.length() > 0 && substring4.length() > 0) {
                                    try {
                                        float parseFloat = Float.parseFloat(substring3);
                                        float parseFloat2 = Float.parseFloat(substring4);
                                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                                            if (this.f182D == 1) {
                                                this.f181C = Math.abs(parseFloat2 / parseFloat);
                                                break;
                                            } else {
                                                this.f181C = Math.abs(parseFloat / parseFloat2);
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
                        this.f183E = obtainStyledAttributes.getFloat(index, this.f183E);
                        break;
                    case 46:
                        this.f184F = obtainStyledAttributes.getFloat(index, this.f184F);
                        break;
                    case 47:
                        this.f185G = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 48:
                        this.f186H = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 49:
                        this.f195Q = obtainStyledAttributes.getDimensionPixelOffset(index, this.f195Q);
                        break;
                    case 50:
                        this.f196R = obtainStyledAttributes.getDimensionPixelOffset(index, this.f196R);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
            m26114a();
        }

        /* renamed from: a */
        public void m26114a() {
            this.f203Y = false;
            this.f200V = true;
            this.f201W = true;
            if (this.width == -2 && this.f198T) {
                this.f200V = false;
                this.f187I = 1;
            }
            if (this.height == -2 && this.f199U) {
                this.f201W = false;
                this.f188J = 1;
            }
            if (this.width == 0 || this.width == -1) {
                this.f200V = false;
                if (this.width == 0 && this.f187I == 1) {
                    this.width = -2;
                    this.f198T = true;
                }
            }
            if (this.height == 0 || this.height == -1) {
                this.f201W = false;
                if (this.height == 0 && this.f188J == 1) {
                    this.height = -2;
                    this.f199U = true;
                }
            }
            if (this.f220c != -1.0f || this.f205a != -1 || this.f219b != -1) {
                this.f203Y = true;
                this.f200V = true;
                this.f201W = true;
                if (!(this.f217al instanceof Guideline)) {
                    this.f217al = new Guideline();
                }
                ((Guideline) this.f217al).m25959a(this.f197S);
            }
        }

        public C0042a(int i, int i2) {
            super(i, i2);
            this.f205a = -1;
            this.f219b = -1;
            this.f220c = -1.0f;
            this.f221d = -1;
            this.f222e = -1;
            this.f223f = -1;
            this.f224g = -1;
            this.f225h = -1;
            this.f226i = -1;
            this.f227j = -1;
            this.f228k = -1;
            this.f229l = -1;
            this.f230m = -1;
            this.f231n = 0;
            this.f232o = 0.0f;
            this.f233p = -1;
            this.f234q = -1;
            this.f235r = -1;
            this.f236s = -1;
            this.f237t = -1;
            this.f238u = -1;
            this.f239v = -1;
            this.f240w = -1;
            this.f241x = -1;
            this.f242y = -1;
            this.f243z = 0.5f;
            this.f179A = 0.5f;
            this.f180B = null;
            this.f181C = 0.0f;
            this.f182D = 1;
            this.f183E = -1.0f;
            this.f184F = -1.0f;
            this.f185G = 0;
            this.f186H = 0;
            this.f187I = 0;
            this.f188J = 0;
            this.f189K = 0;
            this.f190L = 0;
            this.f191M = 0;
            this.f192N = 0;
            this.f193O = 1.0f;
            this.f194P = 1.0f;
            this.f195Q = -1;
            this.f196R = -1;
            this.f197S = -1;
            this.f198T = false;
            this.f199U = false;
            this.f200V = true;
            this.f201W = true;
            this.f202X = false;
            this.f203Y = false;
            this.f204Z = false;
            this.f206aa = false;
            this.f207ab = -1;
            this.f208ac = -1;
            this.f209ad = -1;
            this.f210ae = -1;
            this.f211af = -1;
            this.f212ag = -1;
            this.f213ah = 0.5f;
            this.f217al = new ConstraintWidget();
            this.f218am = false;
        }

        public C0042a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f205a = -1;
            this.f219b = -1;
            this.f220c = -1.0f;
            this.f221d = -1;
            this.f222e = -1;
            this.f223f = -1;
            this.f224g = -1;
            this.f225h = -1;
            this.f226i = -1;
            this.f227j = -1;
            this.f228k = -1;
            this.f229l = -1;
            this.f230m = -1;
            this.f231n = 0;
            this.f232o = 0.0f;
            this.f233p = -1;
            this.f234q = -1;
            this.f235r = -1;
            this.f236s = -1;
            this.f237t = -1;
            this.f238u = -1;
            this.f239v = -1;
            this.f240w = -1;
            this.f241x = -1;
            this.f242y = -1;
            this.f243z = 0.5f;
            this.f179A = 0.5f;
            this.f180B = null;
            this.f181C = 0.0f;
            this.f182D = 1;
            this.f183E = -1.0f;
            this.f184F = -1.0f;
            this.f185G = 0;
            this.f186H = 0;
            this.f187I = 0;
            this.f188J = 0;
            this.f189K = 0;
            this.f190L = 0;
            this.f191M = 0;
            this.f192N = 0;
            this.f193O = 1.0f;
            this.f194P = 1.0f;
            this.f195Q = -1;
            this.f196R = -1;
            this.f197S = -1;
            this.f198T = false;
            this.f199U = false;
            this.f200V = true;
            this.f201W = true;
            this.f202X = false;
            this.f203Y = false;
            this.f204Z = false;
            this.f206aa = false;
            this.f207ab = -1;
            this.f208ac = -1;
            this.f209ad = -1;
            this.f210ae = -1;
            this.f211af = -1;
            this.f212ag = -1;
            this.f213ah = 0.5f;
            this.f217al = new ConstraintWidget();
            this.f218am = false;
        }

        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        public void resolveLayoutDirection(int i) {
            int i2 = this.leftMargin;
            int i3 = this.rightMargin;
            super.resolveLayoutDirection(i);
            this.f209ad = -1;
            this.f210ae = -1;
            this.f207ab = -1;
            this.f208ac = -1;
            this.f211af = -1;
            this.f212ag = -1;
            this.f211af = this.f237t;
            this.f212ag = this.f239v;
            this.f213ah = this.f243z;
            this.f214ai = this.f205a;
            this.f215aj = this.f219b;
            this.f216ak = this.f220c;
            boolean z = false;
            if (1 == getLayoutDirection()) {
                int i4 = this.f233p;
                if (i4 != -1) {
                    this.f209ad = i4;
                    z = true;
                } else {
                    int i5 = this.f234q;
                    if (i5 != -1) {
                        this.f210ae = i5;
                        z = true;
                    }
                }
                int i6 = this.f235r;
                if (i6 != -1) {
                    this.f208ac = i6;
                    z = true;
                }
                int i7 = this.f236s;
                if (i7 != -1) {
                    this.f207ab = i7;
                    z = true;
                }
                int i8 = this.f241x;
                if (i8 != -1) {
                    this.f212ag = i8;
                }
                int i9 = this.f242y;
                if (i9 != -1) {
                    this.f211af = i9;
                }
                if (z) {
                    this.f213ah = 1.0f - this.f243z;
                }
                if (this.f203Y && this.f197S == 1) {
                    float f = this.f220c;
                    if (f != -1.0f) {
                        this.f216ak = 1.0f - f;
                        this.f214ai = -1;
                        this.f215aj = -1;
                    } else {
                        int i10 = this.f205a;
                        if (i10 != -1) {
                            this.f215aj = i10;
                            this.f214ai = -1;
                            this.f216ak = -1.0f;
                        } else {
                            int i11 = this.f219b;
                            if (i11 != -1) {
                                this.f214ai = i11;
                                this.f215aj = -1;
                                this.f216ak = -1.0f;
                            }
                        }
                    }
                }
            } else {
                int i12 = this.f233p;
                if (i12 != -1) {
                    this.f208ac = i12;
                }
                int i13 = this.f234q;
                if (i13 != -1) {
                    this.f207ab = i13;
                }
                int i14 = this.f235r;
                if (i14 != -1) {
                    this.f209ad = i14;
                }
                int i15 = this.f236s;
                if (i15 != -1) {
                    this.f210ae = i15;
                }
                int i16 = this.f241x;
                if (i16 != -1) {
                    this.f211af = i16;
                }
                int i17 = this.f242y;
                if (i17 != -1) {
                    this.f212ag = i17;
                }
            }
            if (this.f235r == -1 && this.f236s == -1 && this.f234q == -1 && this.f233p == -1) {
                int i18 = this.f223f;
                if (i18 != -1) {
                    this.f209ad = i18;
                    if (this.rightMargin <= 0 && i3 > 0) {
                        this.rightMargin = i3;
                    }
                } else {
                    int i19 = this.f224g;
                    if (i19 != -1) {
                        this.f210ae = i19;
                        if (this.rightMargin <= 0 && i3 > 0) {
                            this.rightMargin = i3;
                        }
                    }
                }
                int i20 = this.f221d;
                if (i20 != -1) {
                    this.f207ab = i20;
                    if (this.leftMargin <= 0 && i2 > 0) {
                        this.leftMargin = i2;
                        return;
                    }
                    return;
                }
                int i21 = this.f222e;
                if (i21 != -1) {
                    this.f208ac = i21;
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
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
    }
}
