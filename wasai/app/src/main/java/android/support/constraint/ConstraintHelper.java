package android.support.constraint;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.support.constraint.C0061g;
import android.support.constraint.ConstraintLayout;
import android.support.constraint.p012a.p013a.Helper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;

/* renamed from: android.support.constraint.b */
/* loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* renamed from: b */
    protected int f540b;

    /* renamed from: c */
    protected Context f541c;

    /* renamed from: d */
    protected Helper f542d;

    /* renamed from: f */
    private String f544f;

    /* renamed from: a */
    protected int[] f539a = new int[32];

    /* renamed from: e */
    protected boolean f543e = false;

    /* renamed from: b */
    public void m25840b(ConstraintLayout constraintLayout) {
    }

    /* renamed from: c */
    public void m25839c(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public ConstraintHelper(Context context) {
        super(context);
        this.f541c = context;
        mo25842a((AttributeSet) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo25842a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0061g.C0063b.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0061g.C0063b.ConstraintLayout_Layout_constraint_referenced_ids) {
                    this.f544f = obtainStyledAttributes.getString(index);
                    setIds(this.f544f);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f539a, this.f540b);
    }

    public void setReferencedIds(int[] iArr) {
        this.f540b = 0;
        for (int i : iArr) {
            setTag(i, null);
        }
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        int i2 = this.f540b + 1;
        int[] iArr = this.f539a;
        if (i2 > iArr.length) {
            this.f539a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f539a;
        int i3 = this.f540b;
        iArr2[i3] = i;
        this.f540b = i3 + 1;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f543e) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* renamed from: a */
    public void m25844a() {
        if (this.f542d != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.C0042a) {
                ((ConstraintLayout.C0042a) layoutParams).f217al = this.f542d;
            }
        }
    }

    /* renamed from: a */
    private void m25841a(String str) {
        int i;
        Object designInformation;
        if (str != null && this.f541c != null) {
            String trim = str.trim();
            try {
                i = C0061g.C0062a.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = this.f541c.getResources().getIdentifier(trim, "id", this.f541c.getPackageName());
            }
            if (i == 0 && isInEditMode() && (getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) getParent()).getDesignInformation(0, trim)) != null && (designInformation instanceof Integer)) {
                i = ((Integer) designInformation).intValue();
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
                    m25841a(str.substring(i));
                    return;
                } else {
                    m25841a(str.substring(i, indexOf));
                    i = indexOf + 1;
                }
            }
        }
    }

    /* renamed from: a */
    public void m25843a(ConstraintLayout constraintLayout) {
        if (isInEditMode()) {
            setIds(this.f544f);
        }
        Helper jVar = this.f542d;
        if (jVar != null) {
            jVar.m25951J();
            for (int i = 0; i < this.f540b; i++) {
                View viewById = constraintLayout.getViewById(this.f539a[i]);
                if (viewById != null) {
                    this.f542d.m25950b(constraintLayout.getViewWidget(viewById));
                }
            }
        }
    }
}
