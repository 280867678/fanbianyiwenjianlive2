package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;

import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p342k8.ThemeEnforcement;
import tencent.p458o0.AccessibilityDelegateCompat;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p559r8.AbsoluteCornerSize;
import tencent.p559r8.CornerSize;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: k */
    public static final String f2125k = MaterialButtonToggleGroup.class.getSimpleName();

    /* renamed from: a */
    public final List<C0373d> f2126a;

    /* renamed from: b */
    public final C0372c f2127b;

    /* renamed from: c */
    public final C0375f f2128c;

    /* renamed from: d */
    public final LinkedHashSet<AbstractC0374e> f2129d;

    /* renamed from: e */
    public final Comparator<MaterialButton> f2130e;

    /* renamed from: f */
    public Integer[] f2131f;

    /* renamed from: g */
    public boolean f2132g;

    /* renamed from: h */
    public boolean f2133h;

    /* renamed from: i */
    public boolean f2134i;

    /* renamed from: j */
    public int f2135j;

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$a */
    /* loaded from: classes.dex */
    public class C0370a implements Comparator<MaterialButton> {
        public C0370a() {
        }

        @Override // java.util.Comparator
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            MaterialButton materialButton3 = materialButton;
            MaterialButton materialButton4 = materialButton2;
            int compareTo = Boolean.valueOf(materialButton3.isChecked()).compareTo(Boolean.valueOf(materialButton4.isChecked()));
            if (compareTo != 0) {
                return compareTo;
            }
            int compareTo2 = Boolean.valueOf(materialButton3.isPressed()).compareTo(Boolean.valueOf(materialButton4.isPressed()));
            return compareTo2 != 0 ? compareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton3)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton4)));
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$b */
    /* loaded from: classes.dex */
    public class C0371b extends AccessibilityDelegateCompat {
        public C0371b() {
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: d */
        public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
            this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            String str = MaterialButtonToggleGroup.f2125k;
            Objects.requireNonNull(materialButtonToggleGroup);
            int i = -1;
            if (view instanceof MaterialButton) {
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i2 >= materialButtonToggleGroup.getChildCount()) {
                        break;
                    } else if (materialButtonToggleGroup.getChildAt(i2) == view) {
                        i = i3;
                        break;
                    } else {
                        if ((materialButtonToggleGroup.getChildAt(i2) instanceof MaterialButton) && materialButtonToggleGroup.m11810d(i2)) {
                            i3++;
                        }
                        i2++;
                    }
                }
            }
            bVar.m5040t(AccessibilityNodeInfoCompat.C4259c.m5035a(0, 1, i, 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$c */
    /* loaded from: classes.dex */
    public class C0372c implements MaterialButton.AbstractC0366a {
        public C0372c(C0370a aVar) {
        }

        @Override // com.google.android.material.button.MaterialButton.AbstractC0366a
        /* renamed from: a */
        public void mo11806a(MaterialButton materialButton, boolean z) {
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            if (!materialButtonToggleGroup.f2132g) {
                if (materialButtonToggleGroup.f2133h) {
                    materialButtonToggleGroup.f2135j = z ? materialButton.getId() : -1;
                }
                if (MaterialButtonToggleGroup.this.m11808f(materialButton.getId(), z)) {
                    MaterialButtonToggleGroup.this.m11812b(materialButton.getId(), materialButton.isChecked());
                }
                MaterialButtonToggleGroup.this.invalidate();
            }
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$d */
    /* loaded from: classes.dex */
    public static class C0373d {

        /* renamed from: e */
        public static final CornerSize f2136e = new AbsoluteCornerSize(0.0f);

        /* renamed from: a */
        public CornerSize f2137a;

        /* renamed from: b */
        public CornerSize f2138b;

        /* renamed from: c */
        public CornerSize f2139c;

        /* renamed from: d */
        public CornerSize f2140d;

        public C0373d(CornerSize cVar, CornerSize cVar2, CornerSize cVar3, CornerSize cVar4) {
            this.f2137a = cVar;
            this.f2138b = cVar3;
            this.f2139c = cVar4;
            this.f2140d = cVar2;
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$e */
    /* loaded from: classes.dex */
    public interface AbstractC0374e {
        /* renamed from: a */
        void mo555a(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z);
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$f */
    /* loaded from: classes.dex */
    public class C0375f implements MaterialButton.AbstractC0367b {
        public C0375f(C0370a aVar) {
        }
    }

    public MaterialButtonToggleGroup(Context context) {
        this(context, null);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (m11810d(i)) {
                return i;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m11810d(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if ((getChildAt(i2) instanceof MaterialButton) && m11810d(i2)) {
                i++;
            }
        }
        return i;
    }

    private void setCheckedId(int i) {
        this.f2135j = i;
        m11812b(i, true);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            materialButton.setId(View.generateViewId());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.f2112d.add(this.f2127b);
        materialButton.setOnPressedChangeListenerInternal(this.f2128c);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    /* renamed from: a */
    public final void m11813a() {
        LinearLayout.LayoutParams layoutParams;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex != -1) {
            for (int i = firstVisibleChildIndex + 1; i < getChildCount(); i++) {
                MaterialButton c = m11811c(i);
                int min = Math.min(c.getStrokeWidth(), m11811c(i - 1).getStrokeWidth());
                ViewGroup.LayoutParams layoutParams2 = c.getLayoutParams();
                if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                    layoutParams = (LinearLayout.LayoutParams) layoutParams2;
                } else {
                    layoutParams = new LinearLayout.LayoutParams(layoutParams2.width, layoutParams2.height);
                }
                if (getOrientation() == 0) {
                    layoutParams.setMarginEnd(0);
                    layoutParams.setMarginStart(-min);
                    layoutParams.topMargin = 0;
                } else {
                    layoutParams.bottomMargin = 0;
                    layoutParams.topMargin = -min;
                    layoutParams.setMarginStart(0);
                }
                c.setLayoutParams(layoutParams);
            }
            if (!(getChildCount() == 0 || firstVisibleChildIndex == -1)) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
                if (getOrientation() == 1) {
                    layoutParams3.topMargin = 0;
                    layoutParams3.bottomMargin = 0;
                    return;
                }
                layoutParams3.setMarginEnd(0);
                layoutParams3.setMarginStart(0);
                layoutParams3.leftMargin = 0;
                layoutParams3.rightMargin = 0;
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e(f2125k, "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        if (materialButton.isChecked()) {
            m11808f(materialButton.getId(), true);
            setCheckedId(materialButton.getId());
        }
        ShapeAppearanceModel shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f2126a.add(new C0373d(shapeAppearanceModel.f19667e, shapeAppearanceModel.f19670h, shapeAppearanceModel.f19668f, shapeAppearanceModel.f19669g));
        ViewCompat.m6522q(materialButton, new C0371b());
    }

    /* renamed from: b */
    public final void m11812b(int i, boolean z) {
        Iterator<AbstractC0374e> it = this.f2129d.iterator();
        while (it.hasNext()) {
            it.next().mo555a(this, i, z);
        }
    }

    /* renamed from: c */
    public final MaterialButton m11811c(int i) {
        return (MaterialButton) getChildAt(i);
    }

    /* renamed from: d */
    public final boolean m11810d(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.f2130e);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put(m11811c(i), Integer.valueOf(i));
        }
        this.f2131f = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    /* renamed from: e */
    public final void m11809e(int i, boolean z) {
        View findViewById = findViewById(i);
        if (findViewById instanceof MaterialButton) {
            this.f2132g = true;
            ((MaterialButton) findViewById).setChecked(z);
            this.f2132g = false;
        }
    }

    /* renamed from: f */
    public final boolean m11808f(int i, boolean z) {
        List<Integer> checkedButtonIds = getCheckedButtonIds();
        if (!this.f2134i || !checkedButtonIds.isEmpty()) {
            if (z && this.f2133h) {
                checkedButtonIds.remove(Integer.valueOf(i));
                for (Integer num : checkedButtonIds) {
                    int intValue = num.intValue();
                    m11809e(intValue, false);
                    m11812b(intValue, false);
                }
            }
            return true;
        }
        m11809e(i, true);
        this.f2135j = i;
        return false;
    }

    /* renamed from: g */
    public void m11807g() {
        C0373d dVar;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i = 0; i < childCount; i++) {
            MaterialButton c = m11811c(i);
            if (c.getVisibility() != 8) {
                ShapeAppearanceModel shapeAppearanceModel = c.getShapeAppearanceModel();
                Objects.requireNonNull(shapeAppearanceModel);
                ShapeAppearanceModel.C5079b bVar = new ShapeAppearanceModel.C5079b(shapeAppearanceModel);
                C0373d dVar2 = this.f2126a.get(i);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    boolean z = getOrientation() == 0;
                    if (i == firstVisibleChildIndex) {
                        if (!z) {
                            CornerSize cVar = dVar2.f2137a;
                            CornerSize cVar2 = C0373d.f2136e;
                            dVar = new C0373d(cVar, cVar2, dVar2.f2138b, cVar2);
                        } else if (AnimatorSetCompat.m2349c0(this)) {
                            CornerSize cVar3 = C0373d.f2136e;
                            dVar = new C0373d(cVar3, cVar3, dVar2.f2138b, dVar2.f2139c);
                        } else {
                            CornerSize cVar4 = dVar2.f2137a;
                            CornerSize cVar5 = dVar2.f2140d;
                            CornerSize cVar6 = C0373d.f2136e;
                            dVar = new C0373d(cVar4, cVar5, cVar6, cVar6);
                        }
                    } else if (i != lastVisibleChildIndex) {
                        dVar2 = null;
                    } else if (!z) {
                        CornerSize cVar7 = C0373d.f2136e;
                        dVar = new C0373d(cVar7, dVar2.f2140d, cVar7, dVar2.f2139c);
                    } else if (AnimatorSetCompat.m2349c0(this)) {
                        CornerSize cVar8 = dVar2.f2137a;
                        CornerSize cVar9 = dVar2.f2140d;
                        CornerSize cVar10 = C0373d.f2136e;
                        dVar = new C0373d(cVar8, cVar9, cVar10, cVar10);
                    } else {
                        CornerSize cVar11 = C0373d.f2136e;
                        dVar = new C0373d(cVar11, cVar11, dVar2.f2138b, dVar2.f2139c);
                    }
                    dVar2 = dVar;
                }
                if (dVar2 == null) {
                    bVar.m3842c(0.0f);
                } else {
                    bVar.f19679e = dVar2.f2137a;
                    bVar.f19682h = dVar2.f2140d;
                    bVar.f19680f = dVar2.f2138b;
                    bVar.f19681g = dVar2.f2139c;
                }
                c.setShapeAppearanceModel(bVar.m3844a());
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return MaterialButtonToggleGroup.class.getName();
    }

    public int getCheckedButtonId() {
        if (this.f2133h) {
            return this.f2135j;
        }
        return -1;
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            MaterialButton c = m11811c(i);
            if (c.isChecked()) {
                arrayList.add(Integer.valueOf(c.getId()));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        Integer[] numArr = this.f2131f;
        if (numArr != null && i2 < numArr.length) {
            return numArr[i2].intValue();
        }
        Log.w(f2125k, "Child order wasn't updated");
        return i2;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        MaterialButton materialButton;
        super.onFinishInflate();
        int i = this.f2135j;
        if (i != -1 && (materialButton = (MaterialButton) findViewById(i)) != null) {
            materialButton.setChecked(true);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) AccessibilityNodeInfoCompat.C4258b.m5036a(1, getVisibleButtonCount(), false, this.f2133h ? 1 : 2).f16872a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        m11807g();
        m11813a();
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            MaterialButton materialButton = (MaterialButton) view;
            materialButton.f2112d.remove(this.f2127b);
            materialButton.setOnPressedChangeListenerInternal(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.f2126a.remove(indexOfChild);
        }
        m11807g();
        m11813a();
    }

    public void setSelectionRequired(boolean z) {
        this.f2134i = z;
    }

    public void setSingleSelection(boolean z) {
        if (this.f2133h != z) {
            this.f2133h = z;
            this.f2132g = true;
            for (int i = 0; i < getChildCount(); i++) {
                MaterialButton c = m11811c(i);
                c.setChecked(false);
                m11812b(c.getId(), false);
            }
            this.f2132g = false;
            setCheckedId(-1);
        }
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialButtonToggleGroupStyle);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755777), attributeSet, i);
        this.f2126a = new ArrayList();
        this.f2127b = new C0372c(null);
        this.f2128c = new C0375f(null);
        this.f2129d = new LinkedHashSet<>();
        this.f2130e = new C0370a();
        this.f2132g = false;
        TypedArray d = ThemeEnforcement.m7401d(getContext(), attributeSet, C5582a.f21264z, i, 2131755777, new int[0]);
        setSingleSelection(d.getBoolean(2, false));
        this.f2135j = d.getResourceId(0, -1);
        this.f2134i = d.getBoolean(1, false);
        setChildrenDrawingOrderEnabled(true);
        d.recycle();
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        setImportantForAccessibility(1);
    }

    public void setSingleSelection(int i) {
        setSingleSelection(getResources().getBoolean(i));
    }
}
