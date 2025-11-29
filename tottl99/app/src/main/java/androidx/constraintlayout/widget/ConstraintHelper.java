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
import androidx.constraintlayout.widget.C0397c;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;
import p006b.p021e.p024b.p025k.AbstractC0964i;
import p006b.p021e.p024b.p025k.C0956e;
import p006b.p021e.p024b.p025k.C0959f;
import p006b.p021e.p024b.p025k.C0965j;

/* loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* renamed from: a */
    protected int[] f1871a;

    /* renamed from: b */
    protected int f1872b;

    /* renamed from: c */
    protected Context f1873c;

    /* renamed from: d */
    protected AbstractC0964i f1874d;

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
        mo2032n(null);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1871a = new int[32];
        this.f1875e = false;
        this.f1878h = null;
        this.f1879i = new HashMap<>();
        this.f1873c = context;
        mo2032n(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1871a = new int[32];
        this.f1875e = false;
        this.f1878h = null;
        this.f1879i = new HashMap<>();
        this.f1873c = context;
        mo2032n(attributeSet);
    }

    /* renamed from: e */
    private void m2132e(String str) {
        if (str == null || str.length() == 0 || this.f1873c == null) {
            return;
        }
        String trim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
            ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
        }
        int m2137l = m2137l(trim);
        if (m2137l != 0) {
            this.f1879i.put(Integer.valueOf(m2137l), trim);
            m2133f(m2137l);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
    }

    /* renamed from: f */
    private void m2133f(int i) {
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
    private void m2134g(String str) {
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
            if ((layoutParams instanceof ConstraintLayout.C0387b) && trim.equals(((ConstraintLayout.C0387b) layoutParams).f1925V)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    m2133f(childAt.getId());
                }
            }
        }
    }

    /* renamed from: j */
    private int[] m2135j(View view, String str) {
        String[] split = str.split(",");
        view.getContext();
        int[] iArr = new int[split.length];
        int i = 0;
        for (String str2 : split) {
            int m2137l = m2137l(str2.trim());
            if (m2137l != 0) {
                iArr[i] = m2137l;
                i++;
            }
        }
        return i != split.length ? Arrays.copyOf(iArr, i) : iArr;
    }

    /* renamed from: k */
    private int m2136k(ConstraintLayout constraintLayout, String str) {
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
    private int m2137l(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int i = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object mo2391h = constraintLayout.mo2391h(0, str);
            if (mo2391h instanceof Integer) {
                i = ((Integer) mo2391h).intValue();
            }
        }
        if (i == 0 && constraintLayout != null) {
            i = m2136k(constraintLayout, str);
        }
        if (i == 0) {
            try {
                i = C0404e.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return i == 0 ? this.f1873c.getResources().getIdentifier(str, "id", this.f1873c.getPackageName()) : i;
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f1871a, this.f1872b);
    }

    /* renamed from: h */
    public void mo2365h() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        mo2366i((ConstraintLayout) parent);
    }

    /* renamed from: i */
    protected void mo2366i(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = Build.VERSION.SDK_INT >= 21 ? getElevation() : 0.0f;
        for (int i = 0; i < this.f1872b; i++) {
            View mo2392j = constraintLayout.mo2392j(this.f1871a[i]);
            if (mo2392j != null) {
                mo2392j.setVisibility(visibility);
                if (elevation > 0.0f && Build.VERSION.SDK_INT >= 21) {
                    mo2392j.setTranslationZ(mo2392j.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* renamed from: m */
    public View[] mo2367m(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f1878h;
        if (viewArr == null || viewArr.length != this.f1872b) {
            this.f1878h = new View[this.f1872b];
        }
        for (int i = 0; i < this.f1872b; i++) {
            this.f1878h[i] = constraintLayout.mo2392j(this.f1871a[i]);
        }
        return this.f1878h;
    }

    /* renamed from: n */
    public void mo2032n(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0405f.f2363a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0405f.f2547t1) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f1876f = string;
                    setIds(string);
                } else if (index == C0405f.f2556u1) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f1877g = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: o */
    public void mo2033o(C0397c.C0398a c0398a, C0965j c0965j, ConstraintLayout.C0387b c0387b, SparseArray<C0956e> sparseArray) {
        C0397c.C0399b c0399b = c0398a.f2033d;
        int[] iArr = c0399b.f2073f0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = c0399b.f2075g0;
            if (str != null && str.length() > 0) {
                C0397c.C0399b c0399b2 = c0398a.f2033d;
                c0399b2.f2073f0 = m2135j(this, c0399b2.f2075g0);
            }
        }
        c0965j.mo5737b();
        if (c0398a.f2033d.f2073f0 != null) {
            int i = 0;
            while (true) {
                int[] iArr2 = c0398a.f2033d.f2073f0;
                if (i >= iArr2.length) {
                    return;
                }
                C0956e c0956e = sparseArray.get(iArr2[i]);
                if (c0956e != null) {
                    c0965j.mo5736a(c0956e);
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
    public void mo2035p(C0956e c0956e, boolean z) {
    }

    /* renamed from: q */
    public void mo2058q(ConstraintLayout constraintLayout) {
    }

    /* renamed from: r */
    public void mo2369r(ConstraintLayout constraintLayout) {
    }

    /* renamed from: s */
    public void mo2059s(ConstraintLayout constraintLayout) {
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
                m2132e(str.substring(i));
                return;
            } else {
                m2132e(str.substring(i, indexOf));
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
                m2134g(str.substring(i));
                return;
            } else {
                m2134g(str.substring(i, indexOf));
                i = indexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f1876f = null;
        this.f1872b = 0;
        for (int i : iArr) {
            m2133f(i);
        }
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        super.setTag(i, obj);
        if (obj == null && this.f1876f == null) {
            m2133f(i);
        }
    }

    /* renamed from: t */
    public void mo2374t(C0959f c0959f, AbstractC0964i abstractC0964i, SparseArray<C0956e> sparseArray) {
        abstractC0964i.mo5737b();
        for (int i = 0; i < this.f1872b; i++) {
            abstractC0964i.mo5736a(sparseArray.get(this.f1871a[i]));
        }
    }

    /* renamed from: u */
    public void mo2375u(ConstraintLayout constraintLayout) {
        String str;
        int m2136k;
        if (isInEditMode()) {
            setIds(this.f1876f);
        }
        AbstractC0964i abstractC0964i = this.f1874d;
        if (abstractC0964i == null) {
            return;
        }
        abstractC0964i.mo5737b();
        for (int i = 0; i < this.f1872b; i++) {
            int i2 = this.f1871a[i];
            View mo2392j = constraintLayout.mo2392j(i2);
            if (mo2392j == null && (m2136k = m2136k(constraintLayout, (str = this.f1879i.get(Integer.valueOf(i2))))) != 0) {
                this.f1871a[i] = m2136k;
                this.f1879i.put(Integer.valueOf(m2136k), str);
                mo2392j = constraintLayout.mo2392j(m2136k);
            }
            if (mo2392j != null) {
                this.f1874d.mo5736a(constraintLayout.mo2393p(mo2392j));
            }
        }
        this.f1874d.mo5738c(constraintLayout.f1882c);
    }

    /* renamed from: v */
    public void mo2376v() {
        if (this.f1874d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (!(layoutParams instanceof ConstraintLayout.C0387b)) {
            return;
        }
        ((ConstraintLayout.C0387b) layoutParams).f1957n0 = (C0956e) this.f1874d;
    }
}
