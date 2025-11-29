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
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.C4859n;
import com.google.android.material.internal.C4865s;
import com.google.android.material.theme.p326a.C5011a;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1117h;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p180y.AbstractC2583c;
import p063c.p118i.p119a.p166b.p180y.C2581a;
import p063c.p118i.p119a.p166b.p180y.C2596m;

/* loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: a */
    private static final String f18280a = MaterialButtonToggleGroup.class.getSimpleName();

    /* renamed from: b */
    private static final int f18281b = C2540k.f11138D;

    /* renamed from: c */
    private final List<C4709d> f18282c;

    /* renamed from: d */
    private final C4708c f18283d;

    /* renamed from: e */
    private final C4711f f18284e;

    /* renamed from: f */
    private final LinkedHashSet<AbstractC4710e> f18285f;

    /* renamed from: g */
    private final Comparator<MaterialButton> f18286g;

    /* renamed from: h */
    private Integer[] f18287h;

    /* renamed from: i */
    private boolean f18288i;

    /* renamed from: j */
    private boolean f18289j;

    /* renamed from: k */
    private boolean f18290k;

    /* renamed from: l */
    private int f18291l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$a */
    /* loaded from: classes.dex */
    public class C4706a implements Comparator<MaterialButton> {
        C4706a() {
            MaterialButtonToggleGroup.this = r1;
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int compareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (compareTo != 0) {
                return compareTo;
            }
            int compareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return compareTo2 != 0 ? compareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$b */
    /* loaded from: classes.dex */
    class C4707b extends C1065a {
        C4707b() {
            MaterialButtonToggleGroup.this = r1;
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: g */
        public void mo2823g(View view, C1098c c1098c) {
            super.mo2823g(view, c1098c);
            c1098c.mo6024f0(C1098c.C1101c.m6181a(0, 1, MaterialButtonToggleGroup.this.m20772o(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$c */
    /* loaded from: classes.dex */
    public class C4708c implements MaterialButton.AbstractC4702a {
        private C4708c() {
            MaterialButtonToggleGroup.this = r1;
        }

        /* synthetic */ C4708c(MaterialButtonToggleGroup materialButtonToggleGroup, C4706a c4706a) {
            this();
        }

        @Override // com.google.android.material.button.MaterialButton.AbstractC4702a
        /* renamed from: a */
        public void mo16552a(MaterialButton materialButton, boolean z) {
            if (MaterialButtonToggleGroup.this.f18288i) {
                return;
            }
            if (MaterialButtonToggleGroup.this.f18289j) {
                MaterialButtonToggleGroup.this.f18291l = z ? materialButton.getId() : -1;
            }
            if (MaterialButtonToggleGroup.this.m20778v(materialButton.getId(), z)) {
                MaterialButtonToggleGroup.this.m20770m(materialButton.getId(), materialButton.isChecked());
            }
            MaterialButtonToggleGroup.this.invalidate();
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$d */
    /* loaded from: classes.dex */
    public static class C4709d {

        /* renamed from: a */
        private static final AbstractC2583c f18295a = new C2581a(0.0f);

        /* renamed from: b */
        AbstractC2583c f18296b;

        /* renamed from: c */
        AbstractC2583c f18297c;

        /* renamed from: d */
        AbstractC2583c f18298d;

        /* renamed from: e */
        AbstractC2583c f18299e;

        C4709d(AbstractC2583c abstractC2583c, AbstractC2583c abstractC2583c2, AbstractC2583c abstractC2583c3, AbstractC2583c abstractC2583c4) {
            this.f18296b = abstractC2583c;
            this.f18297c = abstractC2583c3;
            this.f18298d = abstractC2583c4;
            this.f18299e = abstractC2583c2;
        }

        /* renamed from: a */
        public static C4709d m20788a(C4709d c4709d) {
            AbstractC2583c abstractC2583c = f18295a;
            return new C4709d(abstractC2583c, c4709d.f18299e, abstractC2583c, c4709d.f18298d);
        }

        /* renamed from: b */
        public static C4709d m20789b(C4709d c4709d, View view) {
            return C4865s.m21738h(view) ? m20790c(c4709d) : m20791d(c4709d);
        }

        /* renamed from: c */
        public static C4709d m20790c(C4709d c4709d) {
            AbstractC2583c abstractC2583c = c4709d.f18296b;
            AbstractC2583c abstractC2583c2 = c4709d.f18299e;
            AbstractC2583c abstractC2583c3 = f18295a;
            return new C4709d(abstractC2583c, abstractC2583c2, abstractC2583c3, abstractC2583c3);
        }

        /* renamed from: d */
        public static C4709d m20791d(C4709d c4709d) {
            AbstractC2583c abstractC2583c = f18295a;
            return new C4709d(abstractC2583c, abstractC2583c, c4709d.f18297c, c4709d.f18298d);
        }

        /* renamed from: e */
        public static C4709d m20792e(C4709d c4709d, View view) {
            return C4865s.m21738h(view) ? m20791d(c4709d) : m20790c(c4709d);
        }

        /* renamed from: f */
        public static C4709d m20793f(C4709d c4709d) {
            AbstractC2583c abstractC2583c = c4709d.f18296b;
            AbstractC2583c abstractC2583c2 = f18295a;
            return new C4709d(abstractC2583c, abstractC2583c2, c4709d.f18297c, abstractC2583c2);
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$e */
    /* loaded from: classes.dex */
    public interface AbstractC4710e {
        /* renamed from: a */
        void mo16580a(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z);
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$f */
    /* loaded from: classes.dex */
    public class C4711f implements MaterialButton.AbstractC4703b {
        private C4711f() {
            MaterialButtonToggleGroup.this = r1;
        }

        /* synthetic */ C4711f(MaterialButtonToggleGroup materialButtonToggleGroup, C4706a c4706a) {
            this();
        }

        @Override // com.google.android.material.button.MaterialButton.AbstractC4703b
        /* renamed from: a */
        public void mo16553a(MaterialButton materialButton, boolean z) {
            MaterialButtonToggleGroup.this.invalidate();
        }
    }

    public MaterialButtonToggleGroup(Context context) {
        this(context, null);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10863B);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f18281b;
        this.f18282c = new ArrayList();
        this.f18283d = new C4708c(this, null);
        this.f18284e = new C4711f(this, null);
        this.f18285f = new LinkedHashSet<>();
        this.f18286g = new C4706a();
        this.f18288i = false;
        TypedArray m21717h = C4859n.m21717h(getContext(), attributeSet, C2541l.f11412X3, i, i2, new int[0]);
        setSingleSelection(m21717h.getBoolean(C2541l.f11443a4, false));
        this.f18291l = m21717h.getResourceId(C2541l.f11422Y3, -1);
        this.f18290k = m21717h.getBoolean(C2541l.f11432Z3, false);
        setChildrenDrawingOrderEnabled(true);
        m21717h.recycle();
        C1132w.m6341y0(this, 1);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (m20774q(i)) {
                return i;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m20774q(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if ((getChildAt(i2) instanceof MaterialButton) && m20774q(i2)) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: h */
    private void m20767h() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i = firstVisibleChildIndex + 1; i < getChildCount(); i++) {
            MaterialButton m20771n = m20771n(i);
            int min = Math.min(m20771n.getStrokeWidth(), m20771n(i - 1).getStrokeWidth());
            LinearLayout.LayoutParams m20768i = m20768i(m20771n);
            if (getOrientation() == 0) {
                C1117h.m6197c(m20768i, 0);
                C1117h.m6198d(m20768i, -min);
                m20768i.topMargin = 0;
            } else {
                m20768i.bottomMargin = 0;
                m20768i.topMargin = -min;
                C1117h.m6198d(m20768i, 0);
            }
            m20771n.setLayoutParams(m20768i);
        }
        m20775s(firstVisibleChildIndex);
    }

    /* renamed from: i */
    private LinearLayout.LayoutParams m20768i(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    /* renamed from: k */
    private void m20769k(int i) {
        m20776t(i, true);
        m20778v(i, true);
        setCheckedId(i);
    }

    /* renamed from: m */
    public void m20770m(int i, boolean z) {
        Iterator<AbstractC4710e> it = this.f18285f.iterator();
        while (it.hasNext()) {
            it.next().mo16580a(this, i, z);
        }
    }

    /* renamed from: n */
    private MaterialButton m20771n(int i) {
        return (MaterialButton) getChildAt(i);
    }

    /* renamed from: o */
    public int m20772o(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) == view) {
                return i;
            }
            if ((getChildAt(i2) instanceof MaterialButton) && m20774q(i2)) {
                i++;
            }
        }
        return -1;
    }

    /* renamed from: p */
    private C4709d m20773p(int i, int i2, int i3) {
        C4709d c4709d = this.f18282c.get(i);
        if (i2 == i3) {
            return c4709d;
        }
        boolean z = getOrientation() == 0;
        if (i == i2) {
            return z ? C4709d.m20792e(c4709d, this) : C4709d.m20793f(c4709d);
        } else if (i != i3) {
            return null;
        } else {
            return z ? C4709d.m20789b(c4709d, this) : C4709d.m20788a(c4709d);
        }
    }

    /* renamed from: q */
    private boolean m20774q(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    /* renamed from: s */
    private void m20775s(int i) {
        if (getChildCount() == 0 || i == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) m20771n(i).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
            return;
        }
        C1117h.m6197c(layoutParams, 0);
        C1117h.m6198d(layoutParams, 0);
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
    }

    private void setCheckedId(int i) {
        this.f18291l = i;
        m20770m(i, true);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(C1132w.m6312k());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.mo16497a(this.f18283d);
        materialButton.m32969x3df6d7c2(this.f18284e);
        materialButton.m32968x49284c07(true);
    }

    /* renamed from: t */
    private void m20776t(int i, boolean z) {
        View findViewById = findViewById(i);
        if (findViewById instanceof MaterialButton) {
            this.f18288i = true;
            ((MaterialButton) findViewById).setChecked(z);
            this.f18288i = false;
        }
    }

    /* renamed from: u */
    private static void m20777u(C2596m.C2598b c2598b, C4709d c4709d) {
        if (c4709d == null) {
            c2598b.mo9371o(0.0f);
        } else {
            c2598b.mo9365F(c4709d.f18296b).mo9379w(c4709d.f18299e).mo9369J(c4709d.f18297c).mo9360A(c4709d.f18298d);
        }
    }

    /* renamed from: v */
    public boolean m20778v(int i, boolean z) {
        List<Integer> checkedButtonIds = getCheckedButtonIds();
        if (this.f18290k && checkedButtonIds.isEmpty()) {
            m20776t(i, true);
            this.f18291l = i;
            return false;
        }
        if (z && this.f18289j) {
            checkedButtonIds.remove(Integer.valueOf(i));
            for (Integer num : checkedButtonIds) {
                int intValue = num.intValue();
                m20776t(intValue, false);
                m20770m(intValue, false);
            }
        }
        return true;
    }

    /* renamed from: w */
    private void m20779w() {
        TreeMap treeMap = new TreeMap(this.f18286g);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put(m20771n(i), Integer.valueOf(i));
        }
        this.f18287h = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e(f18280a, "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        if (materialButton.isChecked()) {
            m20778v(materialButton.getId(), true);
            setCheckedId(materialButton.getId());
        }
        C2596m shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f18282c.add(new C4709d(shapeAppearanceModel.mo9352r(), shapeAppearanceModel.mo9345j(), shapeAppearanceModel.mo9354t(), shapeAppearanceModel.mo9347l()));
        C1132w.m6319n0(materialButton, new C4707b());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m20779w();
        super.dispatchDraw(canvas);
    }

    /* renamed from: g */
    public void mo16562g(AbstractC4710e abstractC4710e) {
        this.f18285f.add(abstractC4710e);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return MaterialButtonToggleGroup.class.getName();
    }

    public int getCheckedButtonId() {
        if (this.f18289j) {
            return this.f18291l;
        }
        return -1;
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            MaterialButton m20771n = m20771n(i);
            if (m20771n.isChecked()) {
                arrayList.add(Integer.valueOf(m20771n.getId()));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        Integer[] numArr = this.f18287h;
        if (numArr == null || i2 >= numArr.length) {
            Log.w(f18280a, "Child order wasn't updated");
            return i2;
        }
        return numArr[i2].intValue();
    }

    /* renamed from: j */
    public void mo16567j(int i) {
        if (i == this.f18291l) {
            return;
        }
        m20769k(i);
    }

    /* renamed from: l */
    public void mo16568l() {
        this.f18288i = true;
        for (int i = 0; i < getChildCount(); i++) {
            MaterialButton m20771n = m20771n(i);
            m20771n.setChecked(false);
            m20770m(m20771n.getId(), false);
        }
        this.f18288i = false;
        setCheckedId(-1);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f18291l;
        if (i != -1) {
            m20769k(i);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1098c.m6090H0(accessibilityNodeInfo).mo6021e0(C1098c.C1100b.m6180b(1, getVisibleButtonCount(), false, mo16573r() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        mo16577x();
        m20767h();
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            MaterialButton materialButton = (MaterialButton) view;
            materialButton.mo16514h(this.f18283d);
            materialButton.m32969x3df6d7c2(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.f18282c.remove(indexOfChild);
        }
        mo16577x();
        m20767h();
    }

    /* renamed from: r */
    public boolean mo16573r() {
        return this.f18289j;
    }

    public void setSelectionRequired(boolean z) {
        this.f18290k = z;
    }

    public void setSingleSelection(int i) {
        setSingleSelection(getResources().getBoolean(i));
    }

    public void setSingleSelection(boolean z) {
        if (this.f18289j != z) {
            this.f18289j = z;
            mo16568l();
        }
    }

    /* renamed from: x */
    void mo16577x() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i = 0; i < childCount; i++) {
            MaterialButton m20771n = m20771n(i);
            if (m20771n.getVisibility() != 8) {
                C2596m.C2598b mo9356v = m20771n.getShapeAppearanceModel().mo9356v();
                m20777u(mo9356v, m20773p(i, firstVisibleChildIndex, lastVisibleChildIndex));
                m20771n.setShapeAppearanceModel(mo9356v.mo9370m());
            }
        }
    }
}
