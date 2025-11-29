package android.support.constraint;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.support.constraint.C0264R;
import android.support.constraint.ConstraintLayout;
import android.support.constraint.solver.widgets.C0292g;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;

/* loaded from: classes3.dex */
public abstract class ConstraintHelper extends View {

    /* renamed from: a */
    private String f240a;

    /* renamed from: g */
    protected int[] f241g;

    /* renamed from: h */
    protected int f242h;

    /* renamed from: i */
    protected Context f243i;

    /* renamed from: j */
    protected C0292g f244j;

    /* renamed from: k */
    protected boolean f245k;

    /* renamed from: b */
    public void mo72177b(ConstraintLayout constraintLayout) {
    }

    /* renamed from: c */
    public void m72200c(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public ConstraintHelper(Context context) {
        super(context);
        this.f241g = new int[32];
        this.f242h = 0;
        this.f244j = null;
        this.f245k = false;
        this.f243i = context;
        mo72178a((AttributeSet) null);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f241g = new int[32];
        this.f242h = 0;
        this.f244j = null;
        this.f245k = false;
        this.f243i = context;
        mo72178a(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f241g = new int[32];
        this.f242h = 0;
        this.f244j = null;
        this.f245k = false;
        this.f243i = context;
        mo72178a(attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo72178a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0264R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0264R.styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    this.f240a = obtainStyledAttributes.getString(index);
                    setIds(this.f240a);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f241g, this.f242h);
    }

    public void setReferencedIds(int[] iArr) {
        this.f242h = 0;
        for (int i : iArr) {
            setTag(i, null);
        }
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        int i2 = this.f242h + 1;
        int[] iArr = this.f241g;
        if (i2 > iArr.length) {
            this.f241g = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f241g;
        int i3 = this.f242h;
        iArr2[i3] = i;
        this.f242h = i3 + 1;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f245k) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* renamed from: a */
    public void m72202a() {
        if (this.f244j != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ((ConstraintLayout.LayoutParams) layoutParams).f319aD = this.f244j;
            }
        }
    }

    /* renamed from: a */
    private void m72201a(String str) {
        int i;
        Object a;
        if (str != null && this.f243i != null) {
            String trim = str.trim();
            try {
                i = C0264R.C0265id.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = this.f243i.getResources().getIdentifier(trim, "id", this.f243i.getPackageName());
            }
            if (i == 0 && isInEditMode() && (getParent() instanceof ConstraintLayout) && (a = ((ConstraintLayout) getParent()).m72196a(0, trim)) != null && (a instanceof Integer)) {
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
                    m72201a(str.substring(i));
                    return;
                } else {
                    m72201a(str.substring(i, indexOf));
                    i = indexOf + 1;
                }
            }
        }
    }

    /* renamed from: a */
    public void mo72179a(ConstraintLayout constraintLayout) {
        if (isInEditMode()) {
            setIds(this.f240a);
        }
        C0292g gVar = this.f244j;
        if (gVar != null) {
            gVar.m71729e();
            for (int i = 0; i < this.f242h; i++) {
                View findViewById = constraintLayout.findViewById(this.f241g[i]);
                if (findViewById != null) {
                    this.f244j.m71728f(constraintLayout.m72193a(findViewById));
                }
            }
        }
    }
}
