package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.C0408c;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;
import p006b.p021e.p024b.p025k.AbstractC0982i;
import p006b.p021e.p024b.p025k.C0974e;
import p006b.p021e.p024b.p025k.C0977f;
import p006b.p021e.p024b.p025k.C0983j;

/* loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* renamed from: a */
    protected int[] f1871a;

    /* renamed from: b */
    protected int f1872b;

    /* renamed from: c */
    protected Context f1873c;

    /* renamed from: d */
    protected AbstractC0982i f1874d;

    /* renamed from: e */
    protected boolean f1875e;

    /* renamed from: f */
    protected String f1876f;

    /* renamed from: g */
    protected String f1877g;

    /* renamed from: h */
    private View[] f1878h;

    /* renamed from: i */
    private HashMap<Integer, String> f1879i;

    public ConstraintHelper(Context context) {
        super(context);
        this.f1871a = new int[32];
        this.f1875e = false;
        this.f1878h = null;
        this.f1879i = new HashMap<>();
        this.f1873c = context;
        mo24900n(null);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1871a = new int[32];
        this.f1875e = false;
        this.f1878h = null;
        this.f1879i = new HashMap<>();
        this.f1873c = context;
        mo24900n(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1871a = new int[32];
        this.f1875e = false;
        this.f1878h = null;
        this.f1879i = new HashMap<>();
        this.f1873c = context;
        mo24900n(attributeSet);
    }

    /* renamed from: e */
    private void m24947e(String str) {
        if (str == null || str.length() == 0 || this.f1873c == null) {
            return;
        }
        String trim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
            ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
        }
        int m24940l = m24940l(trim);
        if (m24940l != 0) {
            this.f1879i.put(Integer.valueOf(m24940l), trim);
            m24946f(m24940l);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
    }

    /* renamed from: f */
    private void m24946f(int i) {
        if (i == getId()) {
            return;
        }
        int i2 = this.f1872b + 1;
        int[] iArr = this.f1871a;
        if (i2 > iArr.length) {
            this.f1871a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f1871a;
        int i3 = this.f1872b;
        iArr2[i3] = i;
        this.f1872b = i3 + 1;
    }

    /* renamed from: g */
    private void m24945g(String str) {
        if (str == null || str.length() == 0 || this.f1873c == null) {
            return;
        }
        String trim = str.trim();
        ConstraintLayout constraintLayout = null;
        if (getParent() instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) getParent();
        }
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.C0398b) && trim.equals(((ConstraintLayout.C0398b) layoutParams).f1925V)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    m24946f(childAt.getId());
                }
            }
        }
    }

    /* renamed from: j */
    private int[] m24942j(View view, String str) {
        String[] split = str.split(",");
        view.getContext();
        int[] iArr = new int[split.length];
        int i = 0;
        for (String str2 : split) {
            int m24940l = m24940l(str2.trim());
            if (m24940l != 0) {
                iArr[i] = m24940l;
                i++;
            }
        }
        return i != split.length ? Arrays.copyOf(iArr, i) : iArr;
    }

    /* renamed from: k */
    private int m24941k(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        if (str == null || constraintLayout == null || (resources = this.f1873c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            if (childAt.getId() != -1) {
                String str2 = null;
                try {
                    str2 = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                }
                if (str.equals(str2)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    /* renamed from: l */
    private int m24940l(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int i = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object m24926h = constraintLayout.m24926h(0, str);
            if (m24926h instanceof Integer) {
                i = ((Integer) m24926h).intValue();
            }
        }
        if (i == 0 && constraintLayout != null) {
            i = m24941k(constraintLayout, str);
        }
        if (i == 0) {
            try {
                i = C0415e.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return i == 0 ? this.f1873c.getResources().getIdentifier(str, "id", this.f1873c.getPackageName()) : i;
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f1871a, this.f1872b);
    }

    /* renamed from: h */
    public void m24944h() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m24943i((ConstraintLayout) parent);
    }

    /* renamed from: i */
    protected void m24943i(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = Build.VERSION.SDK_INT >= 21 ? getElevation() : 0.0f;
        for (int i = 0; i < this.f1872b; i++) {
            View m24924j = constraintLayout.m24924j(this.f1871a[i]);
            if (m24924j != null) {
                m24924j.setVisibility(visibility);
                if (elevation > 0.0f && Build.VERSION.SDK_INT >= 21) {
                    m24924j.setTranslationZ(m24924j.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* renamed from: m */
    public View[] m24939m(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f1878h;
        if (viewArr == null || viewArr.length != this.f1872b) {
            this.f1878h = new View[this.f1872b];
        }
        for (int i = 0; i < this.f1872b; i++) {
            this.f1878h[i] = constraintLayout.m24924j(this.f1871a[i]);
        }
        return this.f1878h;
    }

    /* renamed from: n */
    public void mo24900n(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416f.f2363a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416f.f2547t1) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f1876f = string;
                    setIds(string);
                } else if (index == C0416f.f2556u1) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f1877g = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: o */
    public void mo24938o(C0408c.C0409a c0409a, C0983j c0983j, ConstraintLayout.C0398b c0398b, SparseArray<C0974e> sparseArray) {
        C0408c.C0410b c0410b = c0409a.f2033d;
        int[] iArr = c0410b.f2073f0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = c0410b.f2075g0;
            if (str != null && str.length() > 0) {
                C0408c.C0410b c0410b2 = c0409a.f2033d;
                c0410b2.f2073f0 = m24942j(this, c0410b2.f2075g0);
            }
        }
        c0983j.mo22136b();
        if (c0409a.f2033d.f2073f0 != null) {
            int i = 0;
            while (true) {
                int[] iArr2 = c0409a.f2033d.f2073f0;
                if (i >= iArr2.length) {
                    return;
                }
                C0974e c0974e = sparseArray.get(iArr2[i]);
                if (c0974e != null) {
                    c0983j.mo22137a(c0974e);
                }
                i++;
            }
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f1876f;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f1877g;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f1875e) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* renamed from: p */
    public void mo24937p(C0974e c0974e, boolean z) {
    }

    /* renamed from: q */
    public void mo24904q(ConstraintLayout constraintLayout) {
    }

    /* renamed from: r */
    public void m24936r(ConstraintLayout constraintLayout) {
    }

    /* renamed from: s */
    public void mo24935s(ConstraintLayout constraintLayout) {
    }

    protected void setIds(String str) {
        this.f1876f = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.f1872b = 0;
        while (true) {
            int indexOf = str.indexOf(44, i);
            if (indexOf == -1) {
                m24947e(str.substring(i));
                return;
            } else {
                m24947e(str.substring(i, indexOf));
                i = indexOf + 1;
            }
        }
    }

    protected void setReferenceTags(String str) {
        this.f1877g = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.f1872b = 0;
        while (true) {
            int indexOf = str.indexOf(44, i);
            if (indexOf == -1) {
                m24945g(str.substring(i));
                return;
            } else {
                m24945g(str.substring(i, indexOf));
                i = indexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f1876f = null;
        this.f1872b = 0;
        for (int i : iArr) {
            m24946f(i);
        }
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        super.setTag(i, obj);
        if (obj == null && this.f1876f == null) {
            m24946f(i);
        }
    }

    /* renamed from: t */
    public void m24934t(C0977f c0977f, AbstractC0982i abstractC0982i, SparseArray<C0974e> sparseArray) {
        abstractC0982i.mo22136b();
        for (int i = 0; i < this.f1872b; i++) {
            abstractC0982i.mo22137a(sparseArray.get(this.f1871a[i]));
        }
    }

    /* renamed from: u */
    public void m24933u(ConstraintLayout constraintLayout) {
        String str;
        int m24941k;
        if (isInEditMode()) {
            setIds(this.f1876f);
        }
        AbstractC0982i abstractC0982i = this.f1874d;
        if (abstractC0982i == null) {
            return;
        }
        abstractC0982i.mo22136b();
        for (int i = 0; i < this.f1872b; i++) {
            int i2 = this.f1871a[i];
            View m24924j = constraintLayout.m24924j(i2);
            if (m24924j == null && (m24941k = m24941k(constraintLayout, (str = this.f1879i.get(Integer.valueOf(i2))))) != 0) {
                this.f1871a[i] = m24941k;
                this.f1879i.put(Integer.valueOf(m24941k), str);
                m24924j = constraintLayout.m24924j(m24941k);
            }
            if (m24924j != null) {
                this.f1874d.mo22137a(constraintLayout.m24923p(m24924j));
            }
        }
        this.f1874d.mo22129c(constraintLayout.f1882c);
    }

    /* renamed from: v */
    public void m24932v() {
        if (this.f1874d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (!(layoutParams instanceof ConstraintLayout.C0398b)) {
            return;
        }
        ((ConstraintLayout.C0398b) layoutParams).f1957n0 = (C0974e) this.f1874d;
    }
}
