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
import androidx.constraintlayout.widget.C0220R;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* renamed from: a */
    public int[] f2649a;

    /* renamed from: b */
    public int f2650b;

    /* renamed from: c */
    public Context f2651c;

    /* renamed from: d */
    public Helper f2652d;

    /* renamed from: e */
    public boolean f2653e;

    /* renamed from: f */
    public String f2654f;

    /* renamed from: g */
    public View[] f2655g;

    /* renamed from: h */
    public HashMap<Integer, String> f2656h;

    public ConstraintHelper(Context context) {
        super(context);
        this.f2649a = new int[32];
        this.f2653e = false;
        this.f2655g = null;
        this.f2656h = new HashMap<>();
        this.f2651c = context;
        mo40441a((AttributeSet) null);
    }

    /* renamed from: a */
    public void mo40441a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0220R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    this.f2654f = obtainStyledAttributes.getString(index);
                    setIds(this.f2654f);
                }
            }
        }
    }

    /* renamed from: a */
    public void mo40541a(ConstraintWidget constraintWidget, boolean z) {
    }

    /* renamed from: b */
    public void m40535b() {
        if (this.f2652d != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ((ConstraintLayout.LayoutParams) layoutParams).f2735na = (ConstraintWidget) this.f2652d;
            }
        }
    }

    /* renamed from: c */
    public void mo40452c(ConstraintLayout constraintLayout) {
    }

    /* renamed from: d */
    public void m40532d(ConstraintLayout constraintLayout) {
    }

    /* renamed from: e */
    public void mo40531e(ConstraintLayout constraintLayout) {
    }

    /* renamed from: f */
    public void m40530f(ConstraintLayout constraintLayout) {
        String str;
        int a;
        if (isInEditMode()) {
            setIds(this.f2654f);
        }
        Helper helper = this.f2652d;
        if (helper != null) {
            helper.mo40652a();
            for (int i = 0; i < this.f2650b; i++) {
                int i2 = this.f2649a[i];
                View b = constraintLayout.m40517b(i2);
                if (b == null && (a = m40538a(constraintLayout, (str = this.f2656h.get(Integer.valueOf(i2))))) != 0) {
                    this.f2649a[i] = a;
                    this.f2656h.put(Integer.valueOf(a), str);
                    b = constraintLayout.m40517b(a);
                }
                if (b != null) {
                    this.f2652d.mo40651a(constraintLayout.m40523a(b));
                }
            }
            this.f2652d.mo40637a(constraintLayout.f2659c);
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f2649a, this.f2650b);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f2654f;
        if (str != null) {
            setIds(str);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f2653e) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setIds(String str) {
        this.f2654f = str;
        if (str != null) {
            int i = 0;
            this.f2650b = 0;
            while (true) {
                int indexOf = str.indexOf(44, i);
                if (indexOf == -1) {
                    m40536a(str.substring(i));
                    return;
                } else {
                    m40536a(str.substring(i, indexOf));
                    i = indexOf + 1;
                }
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f2654f = null;
        this.f2650b = 0;
        for (int i : iArr) {
            m40543a(i);
        }
    }

    /* renamed from: b */
    public final int m40533b(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int i = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object a = constraintLayout.m40526a(0, str);
            if (a instanceof Integer) {
                i = ((Integer) a).intValue();
            }
        }
        if (i == 0 && constraintLayout != null) {
            i = m40538a(constraintLayout, str);
        }
        if (i == 0) {
            try {
                i = C0220R.C0224id.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return i == 0 ? this.f2651c.getResources().getIdentifier(str, VUserManagerService.ATTR_ID, this.f2651c.getPackageName()) : i;
    }

    /* renamed from: a */
    public final void m40543a(int i) {
        if (i != getId()) {
            int i2 = this.f2650b + 1;
            int[] iArr = this.f2649a;
            if (i2 > iArr.length) {
                this.f2649a = Arrays.copyOf(iArr, iArr.length * 2);
            }
            int[] iArr2 = this.f2649a;
            int i3 = this.f2650b;
            iArr2[i3] = i;
            this.f2650b = i3 + 1;
        }
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2649a = new int[32];
        this.f2653e = false;
        this.f2655g = null;
        this.f2656h = new HashMap<>();
        this.f2651c = context;
        mo40441a(attributeSet);
    }

    /* renamed from: a */
    public final void m40536a(String str) {
        if (str != null && str.length() != 0 && this.f2651c != null) {
            String trim = str.trim();
            if (getParent() instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
            }
            int b = m40533b(trim);
            if (b != 0) {
                this.f2656h.put(Integer.valueOf(b), trim);
                m40543a(b);
                return;
            }
            Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
        }
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2649a = new int[32];
        this.f2653e = false;
        this.f2655g = null;
        this.f2656h = new HashMap<>();
        this.f2651c = context;
        mo40441a(attributeSet);
    }

    /* renamed from: b */
    public View[] m40534b(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f2655g;
        if (viewArr == null || viewArr.length != this.f2650b) {
            this.f2655g = new View[this.f2650b];
        }
        for (int i = 0; i < this.f2650b; i++) {
            this.f2655g[i] = constraintLayout.m40517b(this.f2649a[i]);
        }
        return this.f2655g;
    }

    /* renamed from: a */
    public final int m40538a(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        if (str == null || constraintLayout == null || (resources = this.f2651c.getResources()) == null) {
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

    /* renamed from: a */
    public void m40539a(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = Build.VERSION.SDK_INT >= 21 ? getElevation() : 0.0f;
        for (int i = 0; i < this.f2650b; i++) {
            View b = constraintLayout.m40517b(this.f2649a[i]);
            if (b != null) {
                b.setVisibility(visibility);
                if (elevation > 0.0f && Build.VERSION.SDK_INT >= 21) {
                    b.setTranslationZ(b.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* renamed from: a */
    public void m40544a() {
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            m40539a((ConstraintLayout) parent);
        }
    }

    /* renamed from: a */
    public void m40540a(ConstraintWidgetContainer constraintWidgetContainer, Helper helper, SparseArray<ConstraintWidget> sparseArray) {
        helper.mo40652a();
        for (int i = 0; i < this.f2650b; i++) {
            helper.mo40651a(sparseArray.get(this.f2649a[i]));
        }
    }

    /* renamed from: a */
    public void mo40537a(ConstraintSet.Constraint constraint, HelperWidget helperWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        ConstraintSet.Layout layout = constraint.f2783d;
        int[] iArr = layout.f2823fa;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = layout.f2825ga;
            if (str != null && str.length() > 0) {
                ConstraintSet.Layout layout2 = constraint.f2783d;
                layout2.f2823fa = m40542a(this, layout2.f2825ga);
            }
        }
        helperWidget.mo40652a();
        if (constraint.f2783d.f2823fa != null) {
            int i = 0;
            while (true) {
                int[] iArr2 = constraint.f2783d.f2823fa;
                if (i < iArr2.length) {
                    ConstraintWidget constraintWidget = sparseArray.get(iArr2[i]);
                    if (constraintWidget != null) {
                        helperWidget.mo40651a(constraintWidget);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public final int[] m40542a(View view, String str) {
        String[] split = str.split(",");
        view.getContext();
        int[] iArr = new int[split.length];
        int i = 0;
        for (String str2 : split) {
            int b = m40533b(str2.trim());
            if (b != 0) {
                i++;
                iArr[i] = b;
            }
        }
        return i != split.length ? Arrays.copyOf(iArr, i) : iArr;
    }
}
