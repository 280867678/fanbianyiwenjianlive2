package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.widget.C0312R;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* renamed from: a */
    private String f2310a;

    /* renamed from: g */
    protected int[] f2311g;

    /* renamed from: h */
    protected int f2312h;

    /* renamed from: i */
    protected Context f2313i;

    /* renamed from: j */
    protected Helper f2314j;

    /* renamed from: k */
    protected boolean f2315k;

    /* renamed from: b */
    public void mo36695b(ConstraintLayout constraintLayout) {
    }

    /* renamed from: c */
    public void m36719c(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public ConstraintHelper(Context context) {
        super(context);
        this.f2311g = new int[32];
        this.f2315k = false;
        this.f2313i = context;
        mo36697a((AttributeSet) null);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2311g = new int[32];
        this.f2315k = false;
        this.f2313i = context;
        mo36697a(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2311g = new int[32];
        this.f2315k = false;
        this.f2313i = context;
        mo36697a(attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo36697a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0312R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0312R.styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    this.f2310a = obtainStyledAttributes.getString(index);
                    setIds(this.f2310a);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f2311g, this.f2312h);
    }

    public void setReferencedIds(int[] iArr) {
        this.f2312h = 0;
        for (int i : iArr) {
            setTag(i, null);
        }
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        int i2 = this.f2312h + 1;
        int[] iArr = this.f2311g;
        if (i2 > iArr.length) {
            this.f2311g = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f2311g;
        int i3 = this.f2312h;
        iArr2[i3] = i;
        this.f2312h = i3 + 1;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f2315k) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* renamed from: b */
    public void m36720b() {
        if (this.f2314j != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ((ConstraintLayout.LayoutParams) layoutParams).f2390aD = this.f2314j;
            }
        }
    }

    /* renamed from: a */
    private void m36721a(String str) {
        int i;
        Object a;
        if (str != null && this.f2313i != null) {
            String trim = str.trim();
            try {
                i = C0312R.C0313id.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = this.f2313i.getResources().getIdentifier(trim, "id", this.f2313i.getPackageName());
            }
            if (i == 0 && isInEditMode() && (getParent() instanceof ConstraintLayout) && (a = ((ConstraintLayout) getParent()).m36715a(0, trim)) != null && (a instanceof Integer)) {
                i = ((Integer) a).intValue();
            }
            if (i != 0) {
                setTag(i, null);
                return;
            }
            Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
        }
    }

    private void setIds(String str) {
        if (str != null) {
            int i = 0;
            while (true) {
                int indexOf = str.indexOf(44, i);
                if (indexOf == -1) {
                    m36721a(str.substring(i));
                    return;
                } else {
                    m36721a(str.substring(i, indexOf));
                    i = indexOf + 1;
                }
            }
        }
    }

    /* renamed from: a */
    public void mo36696a(ConstraintLayout constraintLayout) {
        if (isInEditMode()) {
            setIds(this.f2310a);
        }
        Helper iVar = this.f2314j;
        if (iVar != null) {
            iVar.m36774e();
            for (int i = 0; i < this.f2312h; i++) {
                View a = constraintLayout.m36717a(this.f2311g[i]);
                if (a != null) {
                    this.f2314j.m36773f(constraintLayout.m36712a(a));
                }
            }
        }
    }
}
