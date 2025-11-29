package android.support.constraint;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.support.constraint.C0061g;
import android.support.constraint.p012a.p013a.C0044b;
import android.util.AttributeSet;

/* renamed from: android.support.constraint.a */
/* loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* renamed from: f */
    private int f245f;

    /* renamed from: g */
    private int f246g;

    /* renamed from: h */
    private C0044b f247h;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public int getType() {
        return this.f245f;
    }

    public void setType(int i) {
        this.f245f = i;
        this.f246g = i;
        if (Build.VERSION.SDK_INT < 17) {
            int i2 = this.f245f;
            if (i2 == 5) {
                this.f246g = 0;
            } else if (i2 == 6) {
                this.f246g = 1;
            }
        } else {
            if (1 == getResources().getConfiguration().getLayoutDirection()) {
                int i3 = this.f245f;
                if (i3 == 5) {
                    this.f246g = 1;
                } else if (i3 == 6) {
                    this.f246g = 0;
                }
            } else {
                int i4 = this.f245f;
                if (i4 == 5) {
                    this.f246g = 0;
                } else if (i4 == 6) {
                    this.f246g = 1;
                }
            }
        }
        this.f247h.m26086a(this.f246g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.constraint.ConstraintHelper
    /* renamed from: a */
    public void mo25842a(AttributeSet attributeSet) {
        super.mo25842a(attributeSet);
        this.f247h = new C0044b();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0061g.C0063b.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0061g.C0063b.ConstraintLayout_Layout_barrierDirection) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0061g.C0063b.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f247h.m26085a(obtainStyledAttributes.getBoolean(index, true));
                }
            }
        }
        this.f542d = this.f247h;
        m25844a();
    }

    public void setAllowsGoneWidget(boolean z) {
        this.f247h.m26085a(z);
    }
}
