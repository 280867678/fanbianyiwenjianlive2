package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* renamed from: a */
    public static final int f2301a = 0;

    /* renamed from: b */
    public static final int f2302b = 2;

    /* renamed from: c */
    public static final int f2303c = 1;

    /* renamed from: d */
    public static final int f2304d = 3;

    /* renamed from: e */
    public static final int f2305e = 5;

    /* renamed from: f */
    public static final int f2306f = 6;

    /* renamed from: l */
    private int f2307l;

    /* renamed from: m */
    private int f2308m;

    /* renamed from: n */
    private androidx.constraintlayout.solver.widgets.Barrier f2309n;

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
        return this.f2307l;
    }

    public void setType(int i) {
        this.f2307l = i;
        this.f2308m = i;
        if (Build.VERSION.SDK_INT < 17) {
            int i2 = this.f2307l;
            if (i2 == 5) {
                this.f2308m = 0;
            } else if (i2 == 6) {
                this.f2308m = 1;
            }
        } else {
            if (1 == getResources().getConfiguration().getLayoutDirection()) {
                int i3 = this.f2307l;
                if (i3 == 5) {
                    this.f2308m = 1;
                } else if (i3 == 6) {
                    this.f2308m = 0;
                }
            } else {
                int i4 = this.f2307l;
                if (i4 == 5) {
                    this.f2308m = 0;
                } else if (i4 == 6) {
                    this.f2308m = 1;
                }
            }
        }
        this.f2309n.m36871a(this.f2308m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: a */
    public void mo36697a(AttributeSet attributeSet) {
        super.mo36697a(attributeSet);
        this.f2309n = new androidx.constraintlayout.solver.widgets.Barrier();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0312R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0312R.styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0312R.styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f2309n.m36870a(obtainStyledAttributes.getBoolean(index, true));
                }
            }
        }
        this.f2314j = this.f2309n;
        m36720b();
    }

    public void setAllowsGoneWidget(boolean z) {
        this.f2309n.m36870a(z);
    }

    /* renamed from: a */
    public boolean m36722a() {
        return this.f2309n.m36869b();
    }
}
