package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import p006b.p021e.p024b.p025k.C0967l;

/* loaded from: classes.dex */
public abstract class VirtualLayout extends ConstraintHelper {

    /* renamed from: j */
    private boolean f1997j;

    /* renamed from: k */
    private boolean f1998k;

    public VirtualLayout(Context context) {
        super(context);
    }

    public VirtualLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VirtualLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo2032n(AttributeSet attributeSet) {
        super.mo2032n(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0405f.f2363a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0405f.f2433h1) {
                    this.f1997j = true;
                } else if (index == C0405f.f2502o1) {
                    this.f1998k = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        ViewParent parent;
        super.onAttachedToWindow();
        if ((this.f1997j || this.f1998k) && (parent = getParent()) != null && (parent instanceof ConstraintLayout)) {
            ConstraintLayout constraintLayout = (ConstraintLayout) parent;
            int visibility = getVisibility();
            float elevation = Build.VERSION.SDK_INT >= 21 ? getElevation() : 0.0f;
            for (int i = 0; i < this.f1872b; i++) {
                View mo2392j = constraintLayout.mo2392j(this.f1871a[i]);
                if (mo2392j != null) {
                    if (this.f1997j) {
                        mo2392j.setVisibility(visibility);
                    }
                    if (this.f1998k && elevation > 0.0f && Build.VERSION.SDK_INT >= 21) {
                        mo2392j.setTranslationZ(mo2392j.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        mo2365h();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        mo2365h();
    }

    /* renamed from: w */
    public void mo2056w(C0967l c0967l, int i, int i2) {
    }
}
