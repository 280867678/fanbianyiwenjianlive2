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
import com.google.android.material.internal.C4956n;
import com.google.android.material.internal.C4962s;
import com.google.android.material.theme.p330a.C5108a;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1143h;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p182y.AbstractC2625c;
import p063c.p120j.p121a.p168b.p182y.C2623a;
import p063c.p120j.p121a.p168b.p182y.C2638m;

/* loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: a */
    private static final String f18466a = MaterialButtonToggleGroup.class.getSimpleName();

    /* renamed from: b */
    private static final int f18467b = C2582k.f11172D;

    /* renamed from: c */
    private final List<C4804d> f18468c;

    /* renamed from: d */
    private final C4803c f18469d;

    /* renamed from: e */
    private final C4806f f18470e;

    /* renamed from: f */
    private final LinkedHashSet<AbstractC4805e> f18471f;

    /* renamed from: g */
    private final Comparator<MaterialButton> f18472g;

    /* renamed from: h */
    private Integer[] f18473h;

    /* renamed from: i */
    private boolean f18474i;

    /* renamed from: j */
    private boolean f18475j;

    /* renamed from: k */
    private boolean f18476k;

    /* renamed from: l */
    private int f18477l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$a */
    /* loaded from: classes.dex */
    public class C4801a implements Comparator<MaterialButton> {
        C4801a() {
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
    class C4802b extends C1091a {
        C4802b() {
            MaterialButtonToggleGroup.this = r1;
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: g */
        public void mo9474g(View view, C1124c c1124c) {
            super.mo9474g(view, c1124c);
            c1124c.m22754f0(C1124c.C1127c.m22707a(0, 1, MaterialButtonToggleGroup.this.m11060o(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$c */
    /* loaded from: classes.dex */
    public class C4803c implements MaterialButton.AbstractC4797a {
        private C4803c() {
            MaterialButtonToggleGroup.this = r1;
        }

        /* synthetic */ C4803c(MaterialButtonToggleGroup materialButtonToggleGroup, C4801a c4801a) {
            this();
        }

        @Override // com.google.android.material.button.MaterialButton.AbstractC4797a
        /* renamed from: a */
        public void mo11049a(MaterialButton materialButton, boolean z) {
            if (MaterialButtonToggleGroup.this.f18474i) {
                return;
            }
            if (MaterialButtonToggleGroup.this.f18475j) {
                MaterialButtonToggleGroup.this.f18477l = z ? materialButton.getId() : -1;
            }
            if (MaterialButtonToggleGroup.this.m11053v(materialButton.getId(), z)) {
                MaterialButtonToggleGroup.this.m11062m(materialButton.getId(), materialButton.isChecked());
            }
            MaterialButtonToggleGroup.this.invalidate();
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$d */
    /* loaded from: classes.dex */
    public static class C4804d {

        /* renamed from: a */
        private static final AbstractC2625c f18481a = new C2623a(0.0f);

        /* renamed from: b */
        AbstractC2625c f18482b;

        /* renamed from: c */
        AbstractC2625c f18483c;

        /* renamed from: d */
        AbstractC2625c f18484d;

        /* renamed from: e */
        AbstractC2625c f18485e;

        C4804d(AbstractC2625c abstractC2625c, AbstractC2625c abstractC2625c2, AbstractC2625c abstractC2625c3, AbstractC2625c abstractC2625c4) {
            this.f18482b = abstractC2625c;
            this.f18483c = abstractC2625c3;
            this.f18484d = abstractC2625c4;
            this.f18485e = abstractC2625c2;
        }

        /* renamed from: a */
        public static C4804d m11048a(C4804d c4804d) {
            AbstractC2625c abstractC2625c = f18481a;
            return new C4804d(abstractC2625c, c4804d.f18485e, abstractC2625c, c4804d.f18484d);
        }

        /* renamed from: b */
        public static C4804d m11047b(C4804d c4804d, View view) {
            return C4962s.m10197h(view) ? m11046c(c4804d) : m11045d(c4804d);
        }

        /* renamed from: c */
        public static C4804d m11046c(C4804d c4804d) {
            AbstractC2625c abstractC2625c = c4804d.f18482b;
            AbstractC2625c abstractC2625c2 = c4804d.f18485e;
            AbstractC2625c abstractC2625c3 = f18481a;
            return new C4804d(abstractC2625c, abstractC2625c2, abstractC2625c3, abstractC2625c3);
        }

        /* renamed from: d */
        public static C4804d m11045d(C4804d c4804d) {
            AbstractC2625c abstractC2625c = f18481a;
            return new C4804d(abstractC2625c, abstractC2625c, c4804d.f18483c, c4804d.f18484d);
        }

        /* renamed from: e */
        public static C4804d m11044e(C4804d c4804d, View view) {
            return C4962s.m10197h(view) ? m11045d(c4804d) : m11046c(c4804d);
        }

        /* renamed from: f */
        public static C4804d m11043f(C4804d c4804d) {
            AbstractC2625c abstractC2625c = c4804d.f18482b;
            AbstractC2625c abstractC2625c2 = f18481a;
            return new C4804d(abstractC2625c, abstractC2625c2, c4804d.f18483c, abstractC2625c2);
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$e */
    /* loaded from: classes.dex */
    public interface AbstractC4805e {
        /* renamed from: a */
        void mo9429a(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z);
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$f */
    /* loaded from: classes.dex */
    public class C4806f implements MaterialButton.AbstractC4798b {
        private C4806f() {
            MaterialButtonToggleGroup.this = r1;
        }

        /* synthetic */ C4806f(MaterialButtonToggleGroup materialButtonToggleGroup, C4801a c4801a) {
            this();
        }

        @Override // com.google.android.material.button.MaterialButton.AbstractC4798b
        /* renamed from: a */
        public void mo11042a(MaterialButton materialButton, boolean z) {
            MaterialButtonToggleGroup.this.invalidate();
        }
    }

    public MaterialButtonToggleGroup(Context context) {
        this(context, null);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10897B);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f18467b;
        this.f18468c = new ArrayList();
        this.f18469d = new C4803c(this, null);
        this.f18470e = new C4806f(this, null);
        this.f18471f = new LinkedHashSet<>();
        this.f18472g = new C4801a();
        this.f18474i = false;
        TypedArray m10214h = C4956n.m10214h(getContext(), attributeSet, C2583l.f11446X3, i, i2, new int[0]);
        setSingleSelection(m10214h.getBoolean(C2583l.f11477a4, false));
        this.f18477l = m10214h.getResourceId(C2583l.f11456Y3, -1);
        this.f18476k = m10214h.getBoolean(C2583l.f11466Z3, false);
        setChildrenDrawingOrderEnabled(true);
        m10214h.recycle();
        C1158w.m22552y0(this, 1);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (m11058q(i)) {
                return i;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m11058q(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if ((getChildAt(i2) instanceof MaterialButton) && m11058q(i2)) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: h */
    private void m11067h() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i = firstVisibleChildIndex + 1; i < getChildCount(); i++) {
            MaterialButton m11061n = m11061n(i);
            int min = Math.min(m11061n.getStrokeWidth(), m11061n(i - 1).getStrokeWidth());
            LinearLayout.LayoutParams m11066i = m11066i(m11061n);
            if (getOrientation() == 0) {
                C1143h.m22695c(m11066i, 0);
                C1143h.m22694d(m11066i, -min);
                m11066i.topMargin = 0;
            } else {
                m11066i.bottomMargin = 0;
                m11066i.topMargin = -min;
                C1143h.m22694d(m11066i, 0);
            }
            m11061n.setLayoutParams(m11066i);
        }
        m11056s(firstVisibleChildIndex);
    }

    /* renamed from: i */
    private LinearLayout.LayoutParams m11066i(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    /* renamed from: k */
    private void m11064k(int i) {
        m11055t(i, true);
        m11053v(i, true);
        setCheckedId(i);
    }

    /* renamed from: m */
    public void m11062m(int i, boolean z) {
        Iterator<AbstractC4805e> it = this.f18471f.iterator();
        while (it.hasNext()) {
            it.next().mo9429a(this, i, z);
        }
    }

    /* renamed from: n */
    private MaterialButton m11061n(int i) {
        return (MaterialButton) getChildAt(i);
    }

    /* renamed from: o */
    public int m11060o(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) == view) {
                return i;
            }
            if ((getChildAt(i2) instanceof MaterialButton) && m11058q(i2)) {
                i++;
            }
        }
        return -1;
    }

    /* renamed from: p */
    private C4804d m11059p(int i, int i2, int i3) {
        C4804d c4804d = this.f18468c.get(i);
        if (i2 == i3) {
            return c4804d;
        }
        boolean z = getOrientation() == 0;
        if (i == i2) {
            return z ? C4804d.m11044e(c4804d, this) : C4804d.m11043f(c4804d);
        } else if (i != i3) {
            return null;
        } else {
            return z ? C4804d.m11047b(c4804d, this) : C4804d.m11048a(c4804d);
        }
    }

    /* renamed from: q */
    private boolean m11058q(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    /* renamed from: s */
    private void m11056s(int i) {
        if (getChildCount() == 0 || i == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) m11061n(i).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
            return;
        }
        C1143h.m22695c(layoutParams, 0);
        C1143h.m22694d(layoutParams, 0);
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
    }

    private void setCheckedId(int i) {
        this.f18477l = i;
        m11062m(i, true);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(C1158w.m22581k());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.m11091a(this.f18469d);
        materialButton.m11080x3df6d7c2(this.f18470e);
        materialButton.m11079x49284c07(true);
    }

    /* renamed from: t */
    private void m11055t(int i, boolean z) {
        View findViewById = findViewById(i);
        if (findViewById instanceof MaterialButton) {
            this.f18474i = true;
            ((MaterialButton) findViewById).setChecked(z);
            this.f18474i = false;
        }
    }

    /* renamed from: u */
    private static void m11054u(C2638m.C2640b c2640b, C4804d c4804d) {
        if (c4804d == null) {
            c2640b.m17493o(0.0f);
        } else {
            c2640b.m17512F(c4804d.f18482b).m17485w(c4804d.f18485e).m17508J(c4804d.f18483c).m17517A(c4804d.f18484d);
        }
    }

    /* renamed from: v */
    public boolean m11053v(int i, boolean z) {
        List<Integer> checkedButtonIds = getCheckedButtonIds();
        if (this.f18476k && checkedButtonIds.isEmpty()) {
            m11055t(i, true);
            this.f18477l = i;
            return false;
        }
        if (z && this.f18475j) {
            checkedButtonIds.remove(Integer.valueOf(i));
            for (Integer num : checkedButtonIds) {
                int intValue = num.intValue();
                m11055t(intValue, false);
                m11062m(intValue, false);
            }
        }
        return true;
    }

    /* renamed from: w */
    private void m11052w() {
        TreeMap treeMap = new TreeMap(this.f18472g);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put(m11061n(i), Integer.valueOf(i));
        }
        this.f18473h = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e(f18466a, "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        if (materialButton.isChecked()) {
            m11053v(materialButton.getId(), true);
            setCheckedId(materialButton.getId());
        }
        C2638m shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f18468c.add(new C4804d(shapeAppearanceModel.m17525r(), shapeAppearanceModel.m17533j(), shapeAppearanceModel.m17523t(), shapeAppearanceModel.m17531l()));
        C1158w.m22574n0(materialButton, new C4802b());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m11052w();
        super.dispatchDraw(canvas);
    }

    /* renamed from: g */
    public void m11068g(AbstractC4805e abstractC4805e) {
        this.f18471f.add(abstractC4805e);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return MaterialButtonToggleGroup.class.getName();
    }

    public int getCheckedButtonId() {
        if (this.f18475j) {
            return this.f18477l;
        }
        return -1;
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            MaterialButton m11061n = m11061n(i);
            if (m11061n.isChecked()) {
                arrayList.add(Integer.valueOf(m11061n.getId()));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        Integer[] numArr = this.f18473h;
        if (numArr == null || i2 >= numArr.length) {
            Log.w(f18466a, "Child order wasn't updated");
            return i2;
        }
        return numArr[i2].intValue();
    }

    /* renamed from: j */
    public void m11065j(int i) {
        if (i == this.f18477l) {
            return;
        }
        m11064k(i);
    }

    /* renamed from: l */
    public void m11063l() {
        this.f18474i = true;
        for (int i = 0; i < getChildCount(); i++) {
            MaterialButton m11061n = m11061n(i);
            m11061n.setChecked(false);
            m11062m(m11061n.getId(), false);
        }
        this.f18474i = false;
        setCheckedId(-1);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f18477l;
        if (i != -1) {
            m11064k(i);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1124c.m22784H0(accessibilityNodeInfo).m22756e0(C1124c.C1126b.m22708b(1, getVisibleButtonCount(), false, m11057r() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        m11051x();
        m11067h();
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            MaterialButton materialButton = (MaterialButton) view;
            materialButton.m11084h(this.f18469d);
            materialButton.m11080x3df6d7c2(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.f18468c.remove(indexOfChild);
        }
        m11051x();
        m11067h();
    }

    /* renamed from: r */
    public boolean m11057r() {
        return this.f18475j;
    }

    public void setSelectionRequired(boolean z) {
        this.f18476k = z;
    }

    public void setSingleSelection(int i) {
        setSingleSelection(getResources().getBoolean(i));
    }

    public void setSingleSelection(boolean z) {
        if (this.f18475j != z) {
            this.f18475j = z;
            m11063l();
        }
    }

    /* renamed from: x */
    void m11051x() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i = 0; i < childCount; i++) {
            MaterialButton m11061n = m11061n(i);
            if (m11061n.getVisibility() != 8) {
                C2638m.C2640b m17521v = m11061n.getShapeAppearanceModel().m17521v();
                m11054u(m17521v, m11059p(i, firstVisibleChildIndex, lastVisibleChildIndex));
                m11061n.setShapeAppearanceModel(m17521v.m17495m());
            }
        }
    }
}
