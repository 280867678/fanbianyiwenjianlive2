package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;
import tencent.p020a0.C0819e;
import tencent.p020a0.C0820f;
import tencent.p020a0.ConstraintSet;
import tencent.p767y.ConstraintWidget;
import tencent.p767y.Helper;
import tencent.p767y.HelperWidget;

/* loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* renamed from: a */
    public int[] f679a;

    /* renamed from: b */
    public int f680b;

    /* renamed from: c */
    public Context f681c;

    /* renamed from: d */
    public Helper f682d;

    /* renamed from: e */
    public String f683e;

    /* renamed from: f */
    public View[] f684f;

    /* renamed from: g */
    public HashMap<Integer, String> f685g;

    public ConstraintHelper(Context context) {
        super(context);
        this.f679a = new int[32];
        this.f684f = null;
        this.f685g = new HashMap<>();
        this.f681c = context;
        mo12361k(null);
    }

    /* renamed from: e */
    public final void m12390e(String str) {
        if (str != null && str.length() != 0 && this.f681c != null) {
            String trim = str.trim();
            if (getParent() instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
            }
            int i = m12386i(trim);
            if (i != 0) {
                this.f685g.put(Integer.valueOf(i), trim);
                m12389f(i);
                return;
            }
            Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
        }
    }

    /* renamed from: f */
    public final void m12389f(int i) {
        if (i != getId()) {
            int i2 = this.f680b + 1;
            int[] iArr = this.f679a;
            if (i2 > iArr.length) {
                this.f679a = Arrays.copyOf(iArr, iArr.length * 2);
            }
            int[] iArr2 = this.f679a;
            int i3 = this.f680b;
            iArr2[i3] = i;
            this.f680b = i3 + 1;
        }
    }

    /* renamed from: g */
    public void m12388g() {
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            ConstraintLayout constraintLayout = (ConstraintLayout) parent;
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i = 0; i < this.f680b; i++) {
                View f = constraintLayout.m12375f(this.f679a[i]);
                if (f != null) {
                    f.setVisibility(visibility);
                    if (elevation > 0.0f) {
                        f.setTranslationZ(f.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f679a, this.f680b);
    }

    /* renamed from: h */
    public final int m12387h(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        if (str == null || constraintLayout == null || (resources = this.f681c.getResources()) == null) {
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

    /* renamed from: i */
    public final int m12386i(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int i = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object e = constraintLayout.m12376e(0, str);
            if (e instanceof Integer) {
                i = ((Integer) e).intValue();
            }
        }
        if (i == 0 && constraintLayout != null) {
            i = m12387h(constraintLayout, str);
        }
        if (i == 0) {
            try {
                i = C0819e.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return i == 0 ? this.f681c.getResources().getIdentifier(str, "id", this.f681c.getPackageName()) : i;
    }

    /* renamed from: j */
    public View[] m12385j(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f684f;
        if (viewArr == null || viewArr.length != this.f680b) {
            this.f684f = new View[this.f680b];
        }
        for (int i = 0; i < this.f680b; i++) {
            this.f684f[i] = constraintLayout.m12375f(this.f679a[i]);
        }
        return this.f684f;
    }

    /* renamed from: k */
    public void mo12361k(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0820f.f5256b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 19) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f683e = string;
                    setIds(string);
                }
            }
        }
    }

    /* renamed from: l */
    public void mo12384l(ConstraintSet.C0814a aVar, HelperWidget iVar, ConstraintLayout.C0102a aVar2, SparseArray<ConstraintWidget> sparseArray) {
        ConstraintSet.C0815b bVar = aVar.f5162d;
        int[] iArr = bVar.f5201e0;
        int i = 0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = bVar.f5203f0;
            if (str != null && str.length() > 0) {
                ConstraintSet.C0815b bVar2 = aVar.f5162d;
                String[] split = bVar2.f5203f0.split(",");
                getContext();
                int[] iArr2 = new int[split.length];
                int i2 = 0;
                for (String str2 : split) {
                    int i3 = m12386i(str2.trim());
                    if (i3 != 0) {
                        i2++;
                        iArr2[i2] = i3;
                    }
                }
                if (i2 != split.length) {
                    iArr2 = Arrays.copyOf(iArr2, i2);
                }
                bVar2.f5201e0 = iArr2;
            }
        }
        iVar.mo1125c();
        if (aVar.f5162d.f5201e0 != null) {
            while (true) {
                int[] iArr3 = aVar.f5162d.f5201e0;
                if (i < iArr3.length) {
                    ConstraintWidget dVar = sparseArray.get(iArr3[i]);
                    if (dVar != null) {
                        iVar.mo1126a(dVar);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: m */
    public void mo12383m(ConstraintWidget dVar, boolean z) {
    }

    /* renamed from: n */
    public void mo12364n(ConstraintLayout constraintLayout) {
    }

    /* renamed from: o */
    public void m12382o() {
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f683e;
        if (str != null) {
            setIds(str);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    /* renamed from: p */
    public void mo12381p(ConstraintLayout constraintLayout) {
    }

    /* renamed from: q */
    public void m12380q(Helper hVar, SparseArray sparseArray) {
        hVar.mo1125c();
        for (int i = 0; i < this.f680b; i++) {
            hVar.mo1126a((ConstraintWidget) sparseArray.get(this.f679a[i]));
        }
    }

    /* renamed from: r */
    public void m12379r() {
        if (this.f682d != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.C0102a) {
                ((ConstraintLayout.C0102a) layoutParams).f752l0 = (ConstraintWidget) this.f682d;
            }
        }
    }

    public void setIds(String str) {
        this.f683e = str;
        if (str != null) {
            int i = 0;
            this.f680b = 0;
            while (true) {
                int indexOf = str.indexOf(44, i);
                if (indexOf == -1) {
                    m12390e(str.substring(i));
                    return;
                } else {
                    m12390e(str.substring(i, indexOf));
                    i = indexOf + 1;
                }
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f683e = null;
        this.f680b = 0;
        for (int i : iArr) {
            m12389f(i);
        }
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f679a = new int[32];
        this.f684f = null;
        this.f685g = new HashMap<>();
        this.f681c = context;
        mo12361k(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f679a = new int[32];
        this.f684f = null;
        this.f685g = new HashMap<>();
        this.f681c = context;
        mo12361k(attributeSet);
    }
}
