package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;

/* loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* renamed from: a */
    public static final int f3432a = 0;

    /* renamed from: b */
    public static final int f3433b = 2;

    /* renamed from: c */
    public static final int f3434c = 1;

    /* renamed from: d */
    public static final int f3435d = 3;

    /* renamed from: e */
    public static final int f3436e = 5;

    /* renamed from: f */
    public static final int f3437f = 6;

    /* renamed from: g */
    private int f3438g;

    /* renamed from: h */
    private int f3439h;

    /* renamed from: i */
    private androidx.constraintlayout.solver.widgets.Barrier f3440i;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setVisibility(8);
    }

    public int getType() {
        return this.f3438g;
    }

    public void setType(int i) {
        this.f3438g = i;
    }

    /* renamed from: a */
    private void m40729a(ConstraintWidget constraintWidget, int i, boolean z) {
        this.f3439h = i;
        if (Build.VERSION.SDK_INT < 17) {
            int i2 = this.f3438g;
            if (i2 == 5) {
                this.f3439h = 0;
            } else if (i2 == 6) {
                this.f3439h = 1;
            }
        } else if (z) {
            int i3 = this.f3438g;
            if (i3 == 5) {
                this.f3439h = 1;
            } else if (i3 == 6) {
                this.f3439h = 0;
            }
        } else {
            int i4 = this.f3438g;
            if (i4 == 5) {
                this.f3439h = 0;
            } else if (i4 == 6) {
                this.f3439h = 1;
            }
        }
        if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.Barrier) {
            ((androidx.constraintlayout.solver.widgets.Barrier) constraintWidget).m41021a(this.f3439h);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40709a(ConstraintWidget constraintWidget, boolean z) {
        m40729a(constraintWidget, this.f3438g, z);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    protected void mo40655a(AttributeSet attributeSet) {
        super.mo40655a(attributeSet);
        this.f3440i = new androidx.constraintlayout.solver.widgets.Barrier();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f3440i.m41020a(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == C0416R.styleable.ConstraintLayout_Layout_barrierMargin) {
                    this.f3440i.m41018b(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f3456s = this.f3440i;
        m40701c();
    }

    public void setAllowsGoneWidget(boolean z) {
        this.f3440i.m41020a(z);
    }

    /* renamed from: a */
    public boolean m40730a() {
        return this.f3440i.m41017c();
    }

    public void setDpMargin(int i) {
        androidx.constraintlayout.solver.widgets.Barrier aVar = this.f3440i;
        aVar.m41018b((int) ((i * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public int getMargin() {
        return this.f3440i.m41015g();
    }

    public void setMargin(int i) {
        this.f3440i.m41018b(i);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo40705a(ConstraintSet.C0422a aVar, HelperWidget hVar, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        super.mo40705a(aVar, hVar, layoutParams, sparseArray);
        if (hVar instanceof androidx.constraintlayout.solver.widgets.Barrier) {
            androidx.constraintlayout.solver.widgets.Barrier aVar2 = (androidx.constraintlayout.solver.widgets.Barrier) hVar;
            m40729a(aVar2, aVar.f3816d.f3901ac, ((ConstraintWidgetContainer) hVar.m41150A()).m40890as());
            aVar2.m41020a(aVar.f3816d.f3909ak);
            aVar2.m41018b(aVar.f3816d.f3902ad);
        }
    }
}
