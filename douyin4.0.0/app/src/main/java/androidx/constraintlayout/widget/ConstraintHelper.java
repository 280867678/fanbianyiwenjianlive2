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
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.widget.C0416R;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* renamed from: a */
    private View[] f3451a;

    /* renamed from: b */
    private HashMap<Integer, String> f3452b;

    /* renamed from: p */
    protected int[] f3453p;

    /* renamed from: q */
    protected int f3454q;

    /* renamed from: r */
    protected Context f3455r;

    /* renamed from: s */
    protected Helper f3456s;

    /* renamed from: t */
    protected boolean f3457t;

    /* renamed from: u */
    protected String f3458u;

    /* renamed from: v */
    protected String f3459v;

    /* renamed from: a */
    public void mo40709a(ConstraintWidget constraintWidget, boolean z) {
    }

    /* renamed from: a */
    public void mo40707a(ConstraintLayout constraintLayout) {
    }

    /* renamed from: b */
    public void mo40659b(ConstraintLayout constraintLayout) {
    }

    /* renamed from: f */
    public void m40695f(ConstraintLayout constraintLayout) {
    }

    /* renamed from: g */
    public void m40694g(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public ConstraintHelper(Context context) {
        super(context);
        this.f3453p = new int[32];
        this.f3457t = false;
        this.f3451a = null;
        this.f3452b = new HashMap<>();
        this.f3455r = context;
        mo40655a((AttributeSet) null);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3453p = new int[32];
        this.f3457t = false;
        this.f3451a = null;
        this.f3452b = new HashMap<>();
        this.f3455r = context;
        mo40655a(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3453p = new int[32];
        this.f3457t = false;
        this.f3451a = null;
        this.f3452b = new HashMap<>();
        this.f3455r = context;
        mo40655a(attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo40655a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    this.f3458u = obtainStyledAttributes.getString(index);
                    setIds(this.f3458u);
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_constraint_referenced_tags) {
                    this.f3459v = obtainStyledAttributes.getString(index);
                    setReferenceTags(this.f3459v);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f3458u;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f3459v;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    /* renamed from: a */
    public void m40711a(View view) {
        if (view != this) {
            if (view.getId() == -1) {
                Log.e("ConstraintHelper", "Views added to a ConstraintHelper need to have an id");
            } else if (view.getParent() == null) {
                Log.e("ConstraintHelper", "Views added to a ConstraintHelper need to have a parent");
            } else {
                this.f3458u = null;
                m40712a(view.getId());
                requestLayout();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        r5 = r4.f3454q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
        if (r1 >= (r5 - 1)) goto L_0x0027;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
        r5 = r4.f3453p;
        r2 = r1 + 1;
        r5[r1] = r5[r2];
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
        r4.f3453p[r5 - 1] = 0;
        r4.f3454q = r5 - 1;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m40703b(android.view.View r5) {
        /*
            r4 = this;
            int r5 = r5.getId()
            r0 = -1
            if (r5 != r0) goto L_0x0008
            return
        L_0x0008:
            r0 = 0
            r4.f3458u = r0
            r0 = 0
            r1 = 0
        L_0x000d:
            int r2 = r4.f3454q
            if (r1 >= r2) goto L_0x0035
            int[] r2 = r4.f3453p
            r2 = r2[r1]
            if (r2 != r5) goto L_0x0032
        L_0x0017:
            int r5 = r4.f3454q
            int r2 = r5 + (-1)
            if (r1 >= r2) goto L_0x0027
            int[] r5 = r4.f3453p
            int r2 = r1 + 1
            r3 = r5[r2]
            r5[r1] = r3
            r1 = r2
            goto L_0x0017
        L_0x0027:
            int[] r1 = r4.f3453p
            int r2 = r5 + (-1)
            r1[r2] = r0
            int r5 = r5 + (-1)
            r4.f3454q = r5
            goto L_0x0035
        L_0x0032:
            int r1 = r1 + 1
            goto L_0x000d
        L_0x0035:
            r4.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintHelper.m40703b(android.view.View):void");
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f3453p, this.f3454q);
    }

    public void setReferencedIds(int[] iArr) {
        this.f3458u = null;
        this.f3454q = 0;
        for (int i : iArr) {
            m40712a(i);
        }
    }

    /* renamed from: a */
    private void m40712a(int i) {
        if (i != getId()) {
            int i2 = this.f3454q + 1;
            int[] iArr = this.f3453p;
            if (i2 > iArr.length) {
                this.f3453p = Arrays.copyOf(iArr, iArr.length * 2);
            }
            int[] iArr2 = this.f3453p;
            int i3 = this.f3454q;
            iArr2[i3] = i;
            this.f3454q = i3 + 1;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f3457t) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* renamed from: c */
    public void m40701c() {
        if (this.f3456s != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ((ConstraintLayout.LayoutParams) layoutParams).f3542aF = (ConstraintWidget) this.f3456s;
            }
        }
    }

    /* renamed from: a */
    private void m40704a(String str) {
        if (str != null && str.length() != 0 && this.f3455r != null) {
            String trim = str.trim();
            if (getParent() instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
            }
            int c = m40699c(trim);
            if (c != 0) {
                this.f3452b.put(Integer.valueOf(c), trim);
                m40712a(c);
                return;
            }
            Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
        }
    }

    /* renamed from: b */
    private void m40702b(String str) {
        if (!(str == null || str.length() == 0 || this.f3455r == null)) {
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
                if ((layoutParams instanceof ConstraintLayout.LayoutParams) && trim.equals(((ConstraintLayout.LayoutParams) layoutParams).f3557an)) {
                    if (childAt.getId() == -1) {
                        Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                    } else {
                        m40712a(childAt.getId());
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private int m40699c(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int i = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object a = constraintLayout.m40689a(0, str);
            if (a instanceof Integer) {
                i = ((Integer) a).intValue();
            }
        }
        if (i == 0 && constraintLayout != null) {
            i = m40706a(constraintLayout, str);
        }
        if (i == 0) {
            try {
                i = C0416R.C0418id.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return i == 0 ? this.f3455r.getResources().getIdentifier(str, "id", this.f3455r.getPackageName()) : i;
    }

    /* renamed from: a */
    private int m40706a(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        if (str == null || constraintLayout == null || (resources = this.f3455r.getResources()) == null) {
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

    protected void setIds(String str) {
        this.f3458u = str;
        if (str != null) {
            int i = 0;
            this.f3454q = 0;
            while (true) {
                int indexOf = str.indexOf(44, i);
                if (indexOf == -1) {
                    m40704a(str.substring(i));
                    return;
                } else {
                    m40704a(str.substring(i, indexOf));
                    i = indexOf + 1;
                }
            }
        }
    }

    protected void setReferenceTags(String str) {
        this.f3459v = str;
        if (str != null) {
            int i = 0;
            this.f3454q = 0;
            while (true) {
                int indexOf = str.indexOf(44, i);
                if (indexOf == -1) {
                    m40702b(str.substring(i));
                    return;
                } else {
                    m40702b(str.substring(i, indexOf));
                    i = indexOf + 1;
                }
            }
        }
    }

    /* renamed from: c */
    protected void m40700c(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = Build.VERSION.SDK_INT >= 21 ? getElevation() : 0.0f;
        for (int i = 0; i < this.f3454q; i++) {
            View g = constraintLayout.m40674g(this.f3453p[i]);
            if (g != null) {
                g.setVisibility(visibility);
                if (elevation > 0.0f && Build.VERSION.SDK_INT >= 21) {
                    g.setTranslationZ(g.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void m40698d() {
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            m40700c((ConstraintLayout) parent);
        }
    }

    /* renamed from: d */
    public void m40697d(ConstraintLayout constraintLayout) {
        String str;
        int a;
        if (isInEditMode()) {
            setIds(this.f3458u);
        }
        Helper gVar = this.f3456s;
        if (gVar != null) {
            gVar.mo40783j();
            for (int i = 0; i < this.f3454q; i++) {
                int i2 = this.f3453p[i];
                View g = constraintLayout.m40674g(i2);
                if (g == null && (a = m40706a(constraintLayout, (str = this.f3452b.get(Integer.valueOf(i2))))) != 0) {
                    this.f3453p[i] = a;
                    this.f3452b.put(Integer.valueOf(a), str);
                    g = constraintLayout.m40674g(a);
                }
                if (g != null) {
                    this.f3456s.mo40786a(constraintLayout.m40685a(g));
                }
            }
            this.f3456s.mo40766a(constraintLayout.f3468ad);
        }
    }

    /* renamed from: a */
    public void m40708a(ConstraintWidgetContainer dVar, Helper gVar, SparseArray<ConstraintWidget> sparseArray) {
        gVar.mo40783j();
        for (int i = 0; i < this.f3454q; i++) {
            gVar.mo40786a(sparseArray.get(this.f3453p[i]));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public View[] m40696e(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f3451a;
        if (viewArr == null || viewArr.length != this.f3454q) {
            this.f3451a = new View[this.f3454q];
        }
        for (int i = 0; i < this.f3454q; i++) {
            this.f3451a[i] = constraintLayout.m40674g(this.f3453p[i]);
        }
        return this.f3451a;
    }

    /* renamed from: a */
    public void mo40705a(ConstraintSet.C0422a aVar, HelperWidget hVar, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        if (aVar.f3816d.f3904af != null) {
            setReferencedIds(aVar.f3816d.f3904af);
        } else if (aVar.f3816d.f3905ag != null && aVar.f3816d.f3905ag.length() > 0) {
            aVar.f3816d.f3904af = m40710a(this, aVar.f3816d.f3905ag);
        }
        hVar.mo40783j();
        if (aVar.f3816d.f3904af != null) {
            for (int i = 0; i < aVar.f3816d.f3904af.length; i++) {
                ConstraintWidget constraintWidget = sparseArray.get(aVar.f3816d.f3904af[i]);
                if (constraintWidget != null) {
                    hVar.mo40786a(constraintWidget);
                }
            }
        }
    }

    /* renamed from: a */
    private int[] m40710a(View view, String str) {
        String[] split = str.split(",");
        view.getContext();
        int[] iArr = new int[split.length];
        int i = 0;
        for (String str2 : split) {
            int c = m40699c(str2.trim());
            if (c != 0) {
                i++;
                iArr[i] = c;
            }
        }
        return i != split.length ? Arrays.copyOf(iArr, i) : iArr;
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        super.setTag(i, obj);
        if (obj == null && this.f3458u == null) {
            m40712a(i);
        }
    }
}
