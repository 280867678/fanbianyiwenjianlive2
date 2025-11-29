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
import androidx.constraintlayout.solver.widgets.d;
import androidx.constraintlayout.solver.widgets.g;
import androidx.constraintlayout.solver.widgets.h;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.c;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class ConstraintHelper extends View {
    protected int[] o0;
    protected int p0;
    protected Context q0;
    protected g r0;
    protected boolean s0;
    protected String t0;
    protected String u0;
    private View[] v0;
    private HashMap<Integer, String> w0;

    public ConstraintHelper(Context context) {
        super(context);
        this.o0 = new int[32];
        this.s0 = false;
        this.v0 = null;
        this.w0 = new HashMap<>();
        this.q0 = context;
        a((AttributeSet) null);
    }

    private int c(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int i = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object a2 = constraintLayout.a(0, str);
            if (a2 instanceof Integer) {
                i = ((Integer) a2).intValue();
            }
        }
        if (i == 0 && constraintLayout != null) {
            i = a(constraintLayout, str);
        }
        if (i == 0) {
            try {
                i = R.id.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return i == 0 ? this.q0.getResources().getIdentifier(str, "id", this.q0.getPackageName()) : i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    this.t0 = obtainStyledAttributes.getString(index);
                    setIds(this.t0);
                } else if (index == R.styleable.ConstraintLayout_Layout_constraint_referenced_tags) {
                    this.u0 = obtainStyledAttributes.getString(index);
                    setReferenceTags(this.u0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void a(ConstraintWidget constraintWidget, boolean z) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        r5 = r4.p0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
        if (r1 >= (r5 - 1)) goto L_0x0027;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
        r5 = r4.o0;
        r2 = r1 + 1;
        r5[r1] = r5[r2];
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
        r4.o0[r5 - 1] = 0;
        r4.p0 = r5 - 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.view.View r5) {
        /*
            r4 = this;
            int r5 = r5.getId()
            r0 = -1
            if (r5 != r0) goto L_0x0008
            return
        L_0x0008:
            r0 = 0
            r4.t0 = r0
            r0 = 0
            r1 = 0
        L_0x000d:
            int r2 = r4.p0
            if (r1 >= r2) goto L_0x0035
            int[] r2 = r4.o0
            r2 = r2[r1]
            if (r2 != r5) goto L_0x0032
        L_0x0017:
            int r5 = r4.p0
            int r2 = r5 + (-1)
            if (r1 >= r2) goto L_0x0027
            int[] r5 = r4.o0
            int r2 = r1 + 1
            r3 = r5[r2]
            r5[r1] = r3
            r1 = r2
            goto L_0x0017
        L_0x0027:
            int[] r1 = r4.o0
            int r2 = r5 + (-1)
            r1[r2] = r0
            int r5 = r5 + (-1)
            r4.p0 = r5
            goto L_0x0035
        L_0x0032:
            int r1 = r1 + 1
            goto L_0x000d
        L_0x0035:
            r4.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintHelper.b(android.view.View):void");
    }

    public void c(ConstraintLayout constraintLayout) {
    }

    public void d(ConstraintLayout constraintLayout) {
    }

    public void e(ConstraintLayout constraintLayout) {
    }

    public void f(ConstraintLayout constraintLayout) {
    }

    public void g(ConstraintLayout constraintLayout) {
        String str;
        int a2;
        if (isInEditMode()) {
            setIds(this.t0);
        }
        g gVar = this.r0;
        if (gVar != null) {
            gVar.a();
            for (int i = 0; i < this.p0; i++) {
                int i2 = this.o0[i];
                View a3 = constraintLayout.a(i2);
                if (a3 == null && (a2 = a(constraintLayout, (str = this.w0.get(Integer.valueOf(i2))))) != 0) {
                    this.o0[i] = a2;
                    this.w0.put(Integer.valueOf(a2), str);
                    a3 = constraintLayout.a(a2);
                }
                if (a3 != null) {
                    this.r0.a(constraintLayout.a(a3));
                }
            }
            this.r0.a(constraintLayout.q0);
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.o0, this.p0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.t0;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.u0;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.s0) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void setIds(String str) {
        this.t0 = str;
        if (str != null) {
            int i = 0;
            this.p0 = 0;
            while (true) {
                int indexOf = str.indexOf(44, i);
                if (indexOf == -1) {
                    a(str.substring(i));
                    return;
                } else {
                    a(str.substring(i, indexOf));
                    i = indexOf + 1;
                }
            }
        }
    }

    protected void setReferenceTags(String str) {
        this.u0 = str;
        if (str != null) {
            int i = 0;
            this.p0 = 0;
            while (true) {
                int indexOf = str.indexOf(44, i);
                if (indexOf == -1) {
                    b(str.substring(i));
                    return;
                } else {
                    b(str.substring(i, indexOf));
                    i = indexOf + 1;
                }
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.t0 = null;
        this.p0 = 0;
        for (int i : iArr) {
            a(i);
        }
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        super.setTag(i, obj);
        if (obj == null && this.t0 == null) {
            a(i);
        }
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0 = new int[32];
        this.s0 = false;
        this.v0 = null;
        this.w0 = new HashMap<>();
        this.q0 = context;
        a(attributeSet);
    }

    public void b() {
        if (this.r0 != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ((ConstraintLayout.LayoutParams) layoutParams).n0 = (ConstraintWidget) this.r0;
            }
        }
    }

    public void a(View view) {
        if (view != this) {
            if (view.getId() == -1) {
                Log.e("ConstraintHelper", "Views added to a ConstraintHelper need to have an id");
            } else if (view.getParent() == null) {
                Log.e("ConstraintHelper", "Views added to a ConstraintHelper need to have a parent");
            } else {
                this.t0 = null;
                a(view.getId());
                requestLayout();
            }
        }
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = new int[32];
        this.s0 = false;
        this.v0 = null;
        this.w0 = new HashMap<>();
        this.q0 = context;
        a(attributeSet);
    }

    private void b(String str) {
        if (!(str == null || str.length() == 0 || this.q0 == null)) {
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
                if ((layoutParams instanceof ConstraintLayout.LayoutParams) && trim.equals(((ConstraintLayout.LayoutParams) layoutParams).V)) {
                    if (childAt.getId() == -1) {
                        Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                    } else {
                        a(childAt.getId());
                    }
                }
            }
        }
    }

    private void a(int i) {
        if (i != getId()) {
            int i2 = this.p0 + 1;
            int[] iArr = this.o0;
            if (i2 > iArr.length) {
                this.o0 = Arrays.copyOf(iArr, iArr.length * 2);
            }
            int[] iArr2 = this.o0;
            int i3 = this.p0;
            iArr2[i3] = i;
            this.p0 = i3 + 1;
        }
    }

    private void a(String str) {
        if (str != null && str.length() != 0 && this.q0 != null) {
            String trim = str.trim();
            if (getParent() instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
            }
            int c2 = c(trim);
            if (c2 != 0) {
                this.w0.put(Integer.valueOf(c2), trim);
                a(c2);
                return;
            }
            Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public View[] b(ConstraintLayout constraintLayout) {
        View[] viewArr = this.v0;
        if (viewArr == null || viewArr.length != this.p0) {
            this.v0 = new View[this.p0];
        }
        for (int i = 0; i < this.p0; i++) {
            this.v0[i] = constraintLayout.a(this.o0[i]);
        }
        return this.v0;
    }

    private int a(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        if (str == null || constraintLayout == null || (resources = this.q0.getResources()) == null) {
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

    protected void a(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = Build.VERSION.SDK_INT >= 21 ? getElevation() : 0.0f;
        for (int i = 0; i < this.p0; i++) {
            View a2 = constraintLayout.a(this.o0[i]);
            if (a2 != null) {
                a2.setVisibility(visibility);
                if (elevation > 0.0f && Build.VERSION.SDK_INT >= 21) {
                    a2.setTranslationZ(a2.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            a((ConstraintLayout) parent);
        }
    }

    public void a(d dVar, g gVar, SparseArray<ConstraintWidget> sparseArray) {
        gVar.a();
        for (int i = 0; i < this.p0; i++) {
            gVar.a(sparseArray.get(this.o0[i]));
        }
    }

    public void a(c.a aVar, h hVar, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        c.b bVar = aVar.f601d;
        int[] iArr = bVar.e0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = bVar.f0;
            if (str != null && str.length() > 0) {
                c.b bVar2 = aVar.f601d;
                bVar2.e0 = a(this, bVar2.f0);
            }
        }
        hVar.a();
        if (aVar.f601d.e0 != null) {
            int i = 0;
            while (true) {
                int[] iArr2 = aVar.f601d.e0;
                if (i < iArr2.length) {
                    ConstraintWidget constraintWidget = sparseArray.get(iArr2[i]);
                    if (constraintWidget != null) {
                        hVar.a(constraintWidget);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    private int[] a(View view, String str) {
        String[] split = str.split(",");
        view.getContext();
        int[] iArr = new int[split.length];
        int i = 0;
        for (String str2 : split) {
            int c2 = c(str2.trim());
            if (c2 != 0) {
                i++;
                iArr[i] = c2;
            }
        }
        return i != split.length ? Arrays.copyOf(iArr, i) : iArr;
    }
}
