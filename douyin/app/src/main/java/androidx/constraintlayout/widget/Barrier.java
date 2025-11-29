package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.a;
import androidx.constraintlayout.solver.widgets.d;
import androidx.constraintlayout.solver.widgets.h;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;

/* loaded from: classes.dex */
public class Barrier extends ConstraintHelper {
    public static final int A0 = 0;
    public static final int B0 = 2;
    public static final int C0 = 1;
    public static final int D0 = 3;
    public static final int E0 = 5;
    public static final int F0 = 6;
    private int x0;
    private int y0;
    private a z0;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void a(ConstraintWidget constraintWidget, int i, boolean z) {
        this.y0 = i;
        if (Build.VERSION.SDK_INT < 17) {
            int i2 = this.x0;
            if (i2 == 5) {
                this.y0 = 0;
            } else if (i2 == 6) {
                this.y0 = 1;
            }
        } else if (z) {
            int i3 = this.x0;
            if (i3 == 5) {
                this.y0 = 1;
            } else if (i3 == 6) {
                this.y0 = 0;
            }
        } else {
            int i4 = this.x0;
            if (i4 == 5) {
                this.y0 = 0;
            } else if (i4 == 6) {
                this.y0 = 1;
            }
        }
        if (constraintWidget instanceof a) {
            ((a) constraintWidget).A(this.y0);
        }
    }

    public boolean c() {
        return this.z0.m0();
    }

    public int getMargin() {
        return this.z0.o0();
    }

    public int getType() {
        return this.x0;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.z0.g(z);
    }

    public void setDpMargin(int i) {
        a aVar = this.z0;
        aVar.B((int) ((i * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i) {
        this.z0.B(i);
    }

    public void setType(int i) {
        this.x0 = i;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setVisibility(8);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void a(ConstraintWidget constraintWidget, boolean z) {
        a(constraintWidget, this.x0, z);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void a(AttributeSet attributeSet) {
        super.a(attributeSet);
        this.z0 = new a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.z0.g(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == R.styleable.ConstraintLayout_Layout_barrierMargin) {
                    this.z0.B(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.r0 = this.z0;
        b();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void a(c.a aVar, h hVar, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        super.a(aVar, hVar, layoutParams, sparseArray);
        if (hVar instanceof a) {
            a aVar2 = (a) hVar;
            a(aVar2, aVar.f601d.b0, ((d) hVar.D()).z0());
            aVar2.g(aVar.f601d.j0);
            aVar2.B(aVar.f601d.c0);
        }
    }
}
