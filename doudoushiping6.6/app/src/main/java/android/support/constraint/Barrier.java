package android.support.constraint;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.support.constraint.solver.widgets.C0283a;
import android.util.AttributeSet;

/* loaded from: classes3.dex */
public class Barrier extends ConstraintHelper {

    /* renamed from: a */
    public static final int f231a = 0;

    /* renamed from: b */
    public static final int f232b = 2;

    /* renamed from: c */
    public static final int f233c = 1;

    /* renamed from: d */
    public static final int f234d = 3;

    /* renamed from: e */
    public static final int f235e = 5;

    /* renamed from: f */
    public static final int f236f = 6;

    /* renamed from: l */
    private int f237l = 0;

    /* renamed from: m */
    private int f238m = 0;

    /* renamed from: n */
    private C0283a f239n;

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
        return this.f237l;
    }

    public void setType(int i) {
        this.f237l = i;
        this.f238m = i;
        if (Build.VERSION.SDK_INT < 17) {
            int i2 = this.f237l;
            if (i2 == 5) {
                this.f238m = 0;
            } else if (i2 == 6) {
                this.f238m = 1;
            }
        } else {
            if (1 == getResources().getConfiguration().getLayoutDirection()) {
                int i3 = this.f237l;
                if (i3 == 5) {
                    this.f238m = 1;
                } else if (i3 == 6) {
                    this.f238m = 0;
                }
            } else {
                int i4 = this.f237l;
                if (i4 == 5) {
                    this.f238m = 0;
                } else if (i4 == 6) {
                    this.f238m = 1;
                }
            }
        }
        this.f239n.m71817a(this.f238m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.constraint.ConstraintHelper
    /* renamed from: a */
    public void mo72178a(AttributeSet attributeSet) {
        super.mo72178a(attributeSet);
        this.f239n = new C0283a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0264R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0264R.styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0264R.styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f239n.m71816a(obtainStyledAttributes.getBoolean(index, true));
                }
            }
        }
        this.f244j = this.f239n;
        m72202a();
    }
}
