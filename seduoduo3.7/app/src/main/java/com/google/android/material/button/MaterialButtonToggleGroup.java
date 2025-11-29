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
import androidx.annotation.BoolRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.C3162R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: a */
    public static final String f22478a = "MaterialButtonToggleGroup";

    /* renamed from: b */
    public static final int f22479b = C3162R.C3169style.Widget_MaterialComponents_MaterialButtonToggleGroup;

    /* renamed from: c */
    public final List<CornerData> f22480c;

    /* renamed from: d */
    public final CheckedStateTracker f22481d;

    /* renamed from: e */
    public final PressedStateTracker f22482e;

    /* renamed from: f */
    public final LinkedHashSet<OnButtonCheckedListener> f22483f;

    /* renamed from: g */
    public final Comparator<MaterialButton> f22484g;

    /* renamed from: h */
    public Integer[] f22485h;

    /* renamed from: i */
    public boolean f22486i;

    /* renamed from: j */
    public boolean f22487j;

    /* renamed from: k */
    public boolean f22488k;
    @IdRes

    /* renamed from: l */
    public int f22489l;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class CheckedStateTracker implements MaterialButton.OnCheckedChangeListener {
        public CheckedStateTracker() {
        }

        @Override // com.google.android.material.button.MaterialButton.OnCheckedChangeListener
        /* renamed from: a */
        public void mo21347a(@NonNull MaterialButton materialButton, boolean z) {
            if (!MaterialButtonToggleGroup.this.f22486i) {
                if (MaterialButtonToggleGroup.this.f22487j) {
                    MaterialButtonToggleGroup.this.f22489l = z ? materialButton.getId() : -1;
                }
                if (MaterialButtonToggleGroup.this.m21350d(materialButton.getId(), z)) {
                    MaterialButtonToggleGroup.this.m21359b(materialButton.getId(), materialButton.isChecked());
                }
                MaterialButtonToggleGroup.this.invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class CornerData {

        /* renamed from: a */
        public static final CornerSize f22490a = new AbsoluteCornerSize(0.0f);

        /* renamed from: b */
        public CornerSize f22491b;

        /* renamed from: c */
        public CornerSize f22492c;

        /* renamed from: d */
        public CornerSize f22493d;

        /* renamed from: e */
        public CornerSize f22494e;

        public CornerData(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4) {
            this.f22491b = cornerSize;
            this.f22492c = cornerSize3;
            this.f22493d = cornerSize4;
            this.f22494e = cornerSize2;
        }

        /* renamed from: a */
        public static CornerData m21345a(CornerData cornerData, View view) {
            return ViewUtils.m20474e(view) ? m21344b(cornerData) : m21342c(cornerData);
        }

        /* renamed from: b */
        public static CornerData m21343b(CornerData cornerData, View view) {
            return ViewUtils.m20474e(view) ? m21342c(cornerData) : m21344b(cornerData);
        }

        /* renamed from: c */
        public static CornerData m21342c(CornerData cornerData) {
            CornerSize cornerSize = f22490a;
            return new CornerData(cornerSize, cornerSize, cornerData.f22492c, cornerData.f22493d);
        }

        /* renamed from: d */
        public static CornerData m21341d(CornerData cornerData) {
            CornerSize cornerSize = cornerData.f22491b;
            CornerSize cornerSize2 = f22490a;
            return new CornerData(cornerSize, cornerSize2, cornerData.f22492c, cornerSize2);
        }

        /* renamed from: a */
        public static CornerData m21346a(CornerData cornerData) {
            CornerSize cornerSize = f22490a;
            return new CornerData(cornerSize, cornerData.f22494e, cornerSize, cornerData.f22493d);
        }

        /* renamed from: b */
        public static CornerData m21344b(CornerData cornerData) {
            CornerSize cornerSize = cornerData.f22491b;
            CornerSize cornerSize2 = cornerData.f22494e;
            CornerSize cornerSize3 = f22490a;
            return new CornerData(cornerSize, cornerSize2, cornerSize3, cornerSize3);
        }
    }

    /* loaded from: classes.dex */
    public interface OnButtonCheckedListener {
        /* renamed from: a */
        void mo19418a(MaterialButtonToggleGroup materialButtonToggleGroup, @IdRes int i, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class PressedStateTracker implements MaterialButton.OnPressedChangeListener {
        public PressedStateTracker() {
        }

        @Override // com.google.android.material.button.MaterialButton.OnPressedChangeListener
        /* renamed from: a */
        public void mo21340a(@NonNull MaterialButton materialButton, boolean z) {
            MaterialButtonToggleGroup.this.invalidate();
        }
    }

    public MaterialButtonToggleGroup(@NonNull Context context) {
        this(context, null);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (m21354c(i)) {
                return i;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m21354c(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if ((getChildAt(i2) instanceof MaterialButton) && m21354c(i2)) {
                i++;
            }
        }
        return i;
    }

    private void setCheckedId(int i) {
        this.f22489l = i;
        m21359b(i, true);
    }

    private void setGeneratedIdIfNeeded(@NonNull MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(ViewCompat.m39627b());
        }
    }

    private void setupButtonChild(@NonNull MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.m21418a(this.f22481d);
        materialButton.setOnPressedChangeListenerInternal(this.f22482e);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e(f22478a, "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        if (materialButton.isChecked()) {
            m21350d(materialButton.getId(), true);
            setCheckedId(materialButton.getId());
        }
        ShapeAppearanceModel shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f22480c.add(new CornerData(shapeAppearanceModel.m20115k(), shapeAppearanceModel.m20122d(), shapeAppearanceModel.m20113m(), shapeAppearanceModel.m20120f()));
        ViewCompat.m39642a(materialButton, new AccessibilityDelegateCompat() { // from class: com.google.android.material.button.MaterialButtonToggleGroup.2
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* renamed from: a */
            public void mo19505a(View view2, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo19505a(view2, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m39408b(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m39342a(0, 1, MaterialButtonToggleGroup.this.m21358b(view2), 1, false, ((MaterialButton) view2).isChecked()));
            }
        });
    }

    /* renamed from: c */
    public boolean m21355c() {
        return this.f22487j;
    }

    /* renamed from: d */
    public final void m21351d(int i) {
        if (getChildCount() != 0 && i != -1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) m21360b(i).getLayoutParams();
            if (getOrientation() == 1) {
                layoutParams.topMargin = 0;
                layoutParams.bottomMargin = 0;
                return;
            }
            MarginLayoutParamsCompat.m39723a(layoutParams, 0);
            MarginLayoutParamsCompat.m39721b(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NonNull Canvas canvas) {
        m21352d();
        super.dispatchDraw(canvas);
    }

    @VisibleForTesting
    /* renamed from: e */
    public void m21349e() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i = 0; i < childCount; i++) {
            MaterialButton b = m21360b(i);
            if (b.getVisibility() != 8) {
                ShapeAppearanceModel.Builder n = b.getShapeAppearanceModel().m20112n();
                m21362a(n, m21370a(i, firstVisibleChildIndex, lastVisibleChildIndex));
                b.setShapeAppearanceModel(n.m20111a());
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        return MaterialButtonToggleGroup.class.getName();
    }

    @IdRes
    public int getCheckedButtonId() {
        if (this.f22487j) {
            return this.f22489l;
        }
        return -1;
    }

    @NonNull
    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            MaterialButton b = m21360b(i);
            if (b.isChecked()) {
                arrayList.add(Integer.valueOf(b.getId()));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        Integer[] numArr = this.f22485h;
        if (numArr != null && i2 < numArr.length) {
            return numArr[i2].intValue();
        }
        Log.w(f22478a, "Child order wasn't updated");
        return i2;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f22489l;
        if (i != -1) {
            m21369a(i, true);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.m39424a(accessibilityNodeInfo).m39418a(AccessibilityNodeInfoCompat.CollectionInfoCompat.m39343a(1, getVisibleButtonCount(), false, m21355c() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        m21349e();
        m21372a();
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            MaterialButton materialButton = (MaterialButton) view;
            materialButton.m21415b(this.f22481d);
            materialButton.setOnPressedChangeListenerInternal(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.f22480c.remove(indexOfChild);
        }
        m21349e();
        m21372a();
    }

    public void setSelectionRequired(boolean z) {
        this.f22488k = z;
    }

    public void setSingleSelection(boolean z) {
        if (this.f22487j != z) {
            this.f22487j = z;
            m21361b();
        }
    }

    public MaterialButtonToggleGroup(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.materialButtonToggleGroupStyle);
    }

    /* renamed from: c */
    public final void m21353c(@IdRes int i, boolean z) {
        View findViewById = findViewById(i);
        if (findViewById instanceof MaterialButton) {
            this.f22486i = true;
            ((MaterialButton) findViewById).setChecked(z);
            this.f22486i = false;
        }
    }

    public MaterialButtonToggleGroup(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f22479b), attributeSet, i);
        this.f22480c = new ArrayList();
        this.f22481d = new CheckedStateTracker();
        this.f22482e = new PressedStateTracker();
        this.f22483f = new LinkedHashSet<>();
        this.f22484g = new Comparator<MaterialButton>() { // from class: com.google.android.material.button.MaterialButtonToggleGroup.1
            /* renamed from: a */
            public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
                int compareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
                if (compareTo != 0) {
                    return compareTo;
                }
                int compareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                return compareTo2 != 0 ? compareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
            }
        };
        this.f22486i = false;
        TypedArray c = ThemeEnforcement.m20497c(getContext(), attributeSet, C3162R.styleable.MaterialButtonToggleGroup, i, f22479b, new int[0]);
        setSingleSelection(c.getBoolean(C3162R.styleable.MaterialButtonToggleGroup_singleSelection, false));
        this.f22489l = c.getResourceId(C3162R.styleable.MaterialButtonToggleGroup_checkedButton, -1);
        this.f22488k = c.getBoolean(C3162R.styleable.MaterialButtonToggleGroup_selectionRequired, false);
        setChildrenDrawingOrderEnabled(true);
        c.recycle();
        ViewCompat.m39602h(this, 1);
    }

    /* renamed from: b */
    public void m21361b() {
        this.f22486i = true;
        for (int i = 0; i < getChildCount(); i++) {
            MaterialButton b = m21360b(i);
            b.setChecked(false);
            m21359b(b.getId(), false);
        }
        this.f22486i = false;
        setCheckedId(-1);
    }

    public void setSingleSelection(@BoolRes int i) {
        setSingleSelection(getResources().getBoolean(i));
    }

    /* renamed from: a */
    public void m21371a(@IdRes int i) {
        if (i != this.f22489l) {
            m21369a(i, true);
        }
    }

    /* renamed from: a */
    public void m21367a(@NonNull OnButtonCheckedListener onButtonCheckedListener) {
        this.f22483f.add(onButtonCheckedListener);
    }

    /* renamed from: c */
    public final boolean m21354c(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    /* renamed from: a */
    public final void m21372a() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex != -1) {
            for (int i = firstVisibleChildIndex + 1; i < getChildCount(); i++) {
                MaterialButton b = m21360b(i);
                int min = Math.min(b.getStrokeWidth(), m21360b(i - 1).getStrokeWidth());
                LinearLayout.LayoutParams a = m21368a(b);
                if (getOrientation() == 0) {
                    MarginLayoutParamsCompat.m39723a(a, 0);
                    MarginLayoutParamsCompat.m39721b(a, -min);
                    a.topMargin = 0;
                } else {
                    a.bottomMargin = 0;
                    a.topMargin = -min;
                    MarginLayoutParamsCompat.m39721b(a, 0);
                }
                b.setLayoutParams(a);
            }
            m21351d(firstVisibleChildIndex);
        }
    }

    /* renamed from: b */
    public final MaterialButton m21360b(int i) {
        return (MaterialButton) getChildAt(i);
    }

    /* renamed from: b */
    public final int m21358b(@Nullable View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) == view) {
                return i;
            }
            if ((getChildAt(i2) instanceof MaterialButton) && m21354c(i2)) {
                i++;
            }
        }
        return -1;
    }

    /* renamed from: d */
    public final boolean m21350d(int i, boolean z) {
        List<Integer> checkedButtonIds = getCheckedButtonIds();
        if (!this.f22488k || !checkedButtonIds.isEmpty()) {
            if (z && this.f22487j) {
                checkedButtonIds.remove(Integer.valueOf(i));
                for (Integer num : checkedButtonIds) {
                    int intValue = num.intValue();
                    m21353c(intValue, false);
                    m21359b(intValue, false);
                }
            }
            return true;
        }
        m21353c(i, true);
        this.f22489l = i;
        return false;
    }

    /* renamed from: b */
    public final void m21359b(@IdRes int i, boolean z) {
        Iterator<OnButtonCheckedListener> it = this.f22483f.iterator();
        while (it.hasNext()) {
            it.next().mo19418a(this, i, z);
        }
    }

    /* renamed from: d */
    public final void m21352d() {
        TreeMap treeMap = new TreeMap(this.f22484g);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put(m21360b(i), Integer.valueOf(i));
        }
        this.f22485h = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    @Nullable
    /* renamed from: a */
    public final CornerData m21370a(int i, int i2, int i3) {
        CornerData cornerData = this.f22480c.get(i);
        if (i2 == i3) {
            return cornerData;
        }
        boolean z = getOrientation() == 0;
        if (i == i2) {
            return z ? CornerData.m21343b(cornerData, this) : CornerData.m21341d(cornerData);
        }
        if (i == i3) {
            return z ? CornerData.m21345a(cornerData, this) : CornerData.m21346a(cornerData);
        }
        return null;
    }

    /* renamed from: a */
    public static void m21362a(ShapeAppearanceModel.Builder builder, @Nullable CornerData cornerData) {
        if (cornerData == null) {
            builder.m20110a(0.0f);
        } else {
            builder.m20090d(cornerData.f22491b).m20101b(cornerData.f22494e).m20086e(cornerData.f22492c).m20095c(cornerData.f22493d);
        }
    }

    /* renamed from: a */
    public final void m21369a(int i, boolean z) {
        MaterialButton materialButton = (MaterialButton) findViewById(i);
        if (materialButton != null) {
            materialButton.setChecked(z);
        }
    }

    @NonNull
    /* renamed from: a */
    public final LinearLayout.LayoutParams m21368a(@NonNull View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return (LinearLayout.LayoutParams) layoutParams;
        }
        return new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }
}
