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
import com.google.android.material.internal.C4883n;
import com.google.android.material.internal.C4889s;
import com.google.android.material.theme.p325a.C5035a;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.C1135h;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p180y.AbstractC2601c;
import p063c.p118i.p119a.p166b.p180y.C2599a;
import p063c.p118i.p119a.p166b.p180y.C2614m;

/* loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: a */
    private static final String f18293a = MaterialButtonToggleGroup.class.getSimpleName();

    /* renamed from: b */
    private static final int f18294b = C2558k.f11144D;

    /* renamed from: c */
    private final List<C4731d> f18295c;

    /* renamed from: d */
    private final C4730c f18296d;

    /* renamed from: e */
    private final C4733f f18297e;

    /* renamed from: f */
    private final LinkedHashSet<AbstractC4732e> f18298f;

    /* renamed from: g */
    private final Comparator<MaterialButton> f18299g;

    /* renamed from: h */
    private Integer[] f18300h;

    /* renamed from: i */
    private boolean f18301i;

    /* renamed from: j */
    private boolean f18302j;

    /* renamed from: k */
    private boolean f18303k;

    /* renamed from: l */
    private int f18304l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$a */
    /* loaded from: classes.dex */
    public class C4728a implements Comparator<MaterialButton> {
        C4728a() {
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
    class C4729b extends C1083a {
        C4729b() {
            MaterialButtonToggleGroup.this = r1;
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: g */
        public void mo8564g(View view, C1116c c1116c) {
            super.mo8564g(view, c1116c);
            c1116c.m21709f0(C1116c.C1119c.m21662a(0, 1, MaterialButtonToggleGroup.this.m10150o(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$c */
    /* loaded from: classes.dex */
    public class C4730c implements MaterialButton.AbstractC4724a {
        private C4730c() {
            MaterialButtonToggleGroup.this = r1;
        }

        /* synthetic */ C4730c(MaterialButtonToggleGroup materialButtonToggleGroup, C4728a c4728a) {
            this();
        }

        @Override // com.google.android.material.button.MaterialButton.AbstractC4724a
        /* renamed from: a */
        public void mo10139a(MaterialButton materialButton, boolean z) {
            if (MaterialButtonToggleGroup.this.f18301i) {
                return;
            }
            if (MaterialButtonToggleGroup.this.f18302j) {
                MaterialButtonToggleGroup.this.f18304l = z ? materialButton.getId() : -1;
            }
            if (MaterialButtonToggleGroup.this.m10143v(materialButton.getId(), z)) {
                MaterialButtonToggleGroup.this.m10152m(materialButton.getId(), materialButton.isChecked());
            }
            MaterialButtonToggleGroup.this.invalidate();
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$d */
    /* loaded from: classes.dex */
    public static class C4731d {

        /* renamed from: a */
        private static final AbstractC2601c f18308a = new C2599a(0.0f);

        /* renamed from: b */
        AbstractC2601c f18309b;

        /* renamed from: c */
        AbstractC2601c f18310c;

        /* renamed from: d */
        AbstractC2601c f18311d;

        /* renamed from: e */
        AbstractC2601c f18312e;

        C4731d(AbstractC2601c abstractC2601c, AbstractC2601c abstractC2601c2, AbstractC2601c abstractC2601c3, AbstractC2601c abstractC2601c4) {
            this.f18309b = abstractC2601c;
            this.f18310c = abstractC2601c3;
            this.f18311d = abstractC2601c4;
            this.f18312e = abstractC2601c2;
        }

        /* renamed from: a */
        public static C4731d m10138a(C4731d c4731d) {
            AbstractC2601c abstractC2601c = f18308a;
            return new C4731d(abstractC2601c, c4731d.f18312e, abstractC2601c, c4731d.f18311d);
        }

        /* renamed from: b */
        public static C4731d m10137b(C4731d c4731d, View view) {
            return C4889s.m9287h(view) ? m10136c(c4731d) : m10135d(c4731d);
        }

        /* renamed from: c */
        public static C4731d m10136c(C4731d c4731d) {
            AbstractC2601c abstractC2601c = c4731d.f18309b;
            AbstractC2601c abstractC2601c2 = c4731d.f18312e;
            AbstractC2601c abstractC2601c3 = f18308a;
            return new C4731d(abstractC2601c, abstractC2601c2, abstractC2601c3, abstractC2601c3);
        }

        /* renamed from: d */
        public static C4731d m10135d(C4731d c4731d) {
            AbstractC2601c abstractC2601c = f18308a;
            return new C4731d(abstractC2601c, abstractC2601c, c4731d.f18310c, c4731d.f18311d);
        }

        /* renamed from: e */
        public static C4731d m10134e(C4731d c4731d, View view) {
            return C4889s.m9287h(view) ? m10135d(c4731d) : m10136c(c4731d);
        }

        /* renamed from: f */
        public static C4731d m10133f(C4731d c4731d) {
            AbstractC2601c abstractC2601c = c4731d.f18309b;
            AbstractC2601c abstractC2601c2 = f18308a;
            return new C4731d(abstractC2601c, abstractC2601c2, c4731d.f18310c, abstractC2601c2);
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$e */
    /* loaded from: classes.dex */
    public interface AbstractC4732e {
        /* renamed from: a */
        void mo8519a(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z);
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$f */
    /* loaded from: classes.dex */
    public class C4733f implements MaterialButton.AbstractC4725b {
        private C4733f() {
            MaterialButtonToggleGroup.this = r1;
        }

        /* synthetic */ C4733f(MaterialButtonToggleGroup materialButtonToggleGroup, C4728a c4728a) {
            this();
        }

        @Override // com.google.android.material.button.MaterialButton.AbstractC4725b
        /* renamed from: a */
        public void mo10132a(MaterialButton materialButton, boolean z) {
            MaterialButtonToggleGroup.this.invalidate();
        }
    }

    public MaterialButtonToggleGroup(Context context) {
        this(context, null);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10869B);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f18294b;
        this.f18295c = new ArrayList();
        this.f18296d = new C4730c(this, null);
        this.f18297e = new C4733f(this, null);
        this.f18298f = new LinkedHashSet<>();
        this.f18299g = new C4728a();
        this.f18301i = false;
        TypedArray m9304h = C4883n.m9304h(getContext(), attributeSet, C2559l.f11418X3, i, i2, new int[0]);
        setSingleSelection(m9304h.getBoolean(C2559l.f11449a4, false));
        this.f18304l = m9304h.getResourceId(C2559l.f11428Y3, -1);
        this.f18303k = m9304h.getBoolean(C2559l.f11438Z3, false);
        setChildrenDrawingOrderEnabled(true);
        m9304h.recycle();
        C1150w.m21507y0(this, 1);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (m10148q(i)) {
                return i;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m10148q(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if ((getChildAt(i2) instanceof MaterialButton) && m10148q(i2)) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: h */
    private void m10157h() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i = firstVisibleChildIndex + 1; i < getChildCount(); i++) {
            MaterialButton m10151n = m10151n(i);
            int min = Math.min(m10151n.getStrokeWidth(), m10151n(i - 1).getStrokeWidth());
            LinearLayout.LayoutParams m10156i = m10156i(m10151n);
            if (getOrientation() == 0) {
                C1135h.m21650c(m10156i, 0);
                C1135h.m21649d(m10156i, -min);
                m10156i.topMargin = 0;
            } else {
                m10156i.bottomMargin = 0;
                m10156i.topMargin = -min;
                C1135h.m21649d(m10156i, 0);
            }
            m10151n.setLayoutParams(m10156i);
        }
        m10146s(firstVisibleChildIndex);
    }

    /* renamed from: i */
    private LinearLayout.LayoutParams m10156i(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    /* renamed from: k */
    private void m10154k(int i) {
        m10145t(i, true);
        m10143v(i, true);
        setCheckedId(i);
    }

    /* renamed from: m */
    public void m10152m(int i, boolean z) {
        Iterator<AbstractC4732e> it = this.f18298f.iterator();
        while (it.hasNext()) {
            it.next().mo8519a(this, i, z);
        }
    }

    /* renamed from: n */
    private MaterialButton m10151n(int i) {
        return (MaterialButton) getChildAt(i);
    }

    /* renamed from: o */
    public int m10150o(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) == view) {
                return i;
            }
            if ((getChildAt(i2) instanceof MaterialButton) && m10148q(i2)) {
                i++;
            }
        }
        return -1;
    }

    /* renamed from: p */
    private C4731d m10149p(int i, int i2, int i3) {
        C4731d c4731d = this.f18295c.get(i);
        if (i2 == i3) {
            return c4731d;
        }
        boolean z = getOrientation() == 0;
        if (i == i2) {
            return z ? C4731d.m10134e(c4731d, this) : C4731d.m10133f(c4731d);
        } else if (i != i3) {
            return null;
        } else {
            return z ? C4731d.m10137b(c4731d, this) : C4731d.m10138a(c4731d);
        }
    }

    /* renamed from: q */
    private boolean m10148q(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    /* renamed from: s */
    private void m10146s(int i) {
        if (getChildCount() == 0 || i == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) m10151n(i).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
            return;
        }
        C1135h.m21650c(layoutParams, 0);
        C1135h.m21649d(layoutParams, 0);
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
    }

    private void setCheckedId(int i) {
        this.f18304l = i;
        m10152m(i, true);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(C1150w.m21536k());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.m10181a(this.f18296d);
        materialButton.m10170x3df6d7c2(this.f18297e);
        materialButton.m10169x49284c07(true);
    }

    /* renamed from: t */
    private void m10145t(int i, boolean z) {
        View findViewById = findViewById(i);
        if (findViewById instanceof MaterialButton) {
            this.f18301i = true;
            ((MaterialButton) findViewById).setChecked(z);
            this.f18301i = false;
        }
    }

    /* renamed from: u */
    private static void m10144u(C2614m.C2616b c2616b, C4731d c4731d) {
        if (c4731d == null) {
            c2616b.m16486o(0.0f);
        } else {
            c2616b.m16505F(c4731d.f18309b).m16478w(c4731d.f18312e).m16501J(c4731d.f18310c).m16510A(c4731d.f18311d);
        }
    }

    /* renamed from: v */
    public boolean m10143v(int i, boolean z) {
        List<Integer> checkedButtonIds = getCheckedButtonIds();
        if (this.f18303k && checkedButtonIds.isEmpty()) {
            m10145t(i, true);
            this.f18304l = i;
            return false;
        }
        if (z && this.f18302j) {
            checkedButtonIds.remove(Integer.valueOf(i));
            for (Integer num : checkedButtonIds) {
                int intValue = num.intValue();
                m10145t(intValue, false);
                m10152m(intValue, false);
            }
        }
        return true;
    }

    /* renamed from: w */
    private void m10142w() {
        TreeMap treeMap = new TreeMap(this.f18299g);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put(m10151n(i), Integer.valueOf(i));
        }
        this.f18300h = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e(f18293a, "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        if (materialButton.isChecked()) {
            m10143v(materialButton.getId(), true);
            setCheckedId(materialButton.getId());
        }
        C2614m shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f18295c.add(new C4731d(shapeAppearanceModel.m16518r(), shapeAppearanceModel.m16526j(), shapeAppearanceModel.m16516t(), shapeAppearanceModel.m16524l()));
        C1150w.m21529n0(materialButton, new C4729b());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m10142w();
        super.dispatchDraw(canvas);
    }

    /* renamed from: g */
    public void m10158g(AbstractC4732e abstractC4732e) {
        this.f18298f.add(abstractC4732e);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return MaterialButtonToggleGroup.class.getName();
    }

    public int getCheckedButtonId() {
        if (this.f18302j) {
            return this.f18304l;
        }
        return -1;
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            MaterialButton m10151n = m10151n(i);
            if (m10151n.isChecked()) {
                arrayList.add(Integer.valueOf(m10151n.getId()));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        Integer[] numArr = this.f18300h;
        if (numArr == null || i2 >= numArr.length) {
            Log.w(f18293a, "Child order wasn't updated");
            return i2;
        }
        return numArr[i2].intValue();
    }

    /* renamed from: j */
    public void m10155j(int i) {
        if (i == this.f18304l) {
            return;
        }
        m10154k(i);
    }

    /* renamed from: l */
    public void m10153l() {
        this.f18301i = true;
        for (int i = 0; i < getChildCount(); i++) {
            MaterialButton m10151n = m10151n(i);
            m10151n.setChecked(false);
            m10152m(m10151n.getId(), false);
        }
        this.f18301i = false;
        setCheckedId(-1);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f18304l;
        if (i != -1) {
            m10154k(i);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1116c.m21739H0(accessibilityNodeInfo).m21711e0(C1116c.C1118b.m21663b(1, getVisibleButtonCount(), false, m10147r() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        m10141x();
        m10157h();
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            MaterialButton materialButton = (MaterialButton) view;
            materialButton.m10174h(this.f18296d);
            materialButton.m10170x3df6d7c2(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.f18295c.remove(indexOfChild);
        }
        m10141x();
        m10157h();
    }

    /* renamed from: r */
    public boolean m10147r() {
        return this.f18302j;
    }

    public void setSelectionRequired(boolean z) {
        this.f18303k = z;
    }

    public void setSingleSelection(int i) {
        setSingleSelection(getResources().getBoolean(i));
    }

    public void setSingleSelection(boolean z) {
        if (this.f18302j != z) {
            this.f18302j = z;
            m10153l();
        }
    }

    /* renamed from: x */
    void m10141x() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i = 0; i < childCount; i++) {
            MaterialButton m10151n = m10151n(i);
            if (m10151n.getVisibility() != 8) {
                C2614m.C2616b m16514v = m10151n.getShapeAppearanceModel().m16514v();
                m10144u(m16514v, m10149p(i, firstVisibleChildIndex, lastVisibleChildIndex));
                m10151n.setShapeAppearanceModel(m16514v.m16488m());
            }
        }
    }
}
