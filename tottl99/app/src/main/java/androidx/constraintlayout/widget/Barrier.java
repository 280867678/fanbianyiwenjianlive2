package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.widget.C0397c;
import androidx.constraintlayout.widget.ConstraintLayout;
import p006b.p021e.p024b.p025k.C0950a;
import p006b.p021e.p024b.p025k.C0956e;
import p006b.p021e.p024b.p025k.C0959f;
import p006b.p021e.p024b.p025k.C0965j;

/* loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* renamed from: j */
    private int f1868j;

    /* renamed from: k */
    private int f1869k;

    /* renamed from: l */
    private C0950a f1870l;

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

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0013, code lost:
        if (r7 == 6) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x001f, code lost:
        if (r7 == 6) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0025, code lost:
        if (r7 == 6) goto L13;
     */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m2127x(C0956e c0956e, int i, boolean z) {
        this.f1869k = i;
        if (Build.VERSION.SDK_INT < 17) {
            int i2 = this.f1868j;
            if (i2 != 5) {
            }
            this.f1869k = 0;
        } else {
            int i3 = this.f1868j;
            if (z) {
                if (i3 != 5) {
                }
                this.f1869k = 1;
            } else {
                if (i3 != 5) {
                }
                this.f1869k = 0;
            }
        }
        if (c0956e instanceof C0950a) {
            ((C0950a) c0956e).mo5549n1(this.f1869k);
        }
    }

    public int getMargin() {
        return this.f1870l.mo5544j1();
    }

    public int getType() {
        return this.f1868j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo2032n(AttributeSet attributeSet) {
        super.mo2032n(attributeSet);
        this.f1870l = new C0950a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0405f.f2363a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0405f.f2520q1) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0405f.f2511p1) {
                    this.f1870l.mo5548m1(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == C0405f.f2529r1) {
                    this.f1870l.mo5550o1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f1874d = this.f1870l;
        mo2376v();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: o */
    public void mo2033o(C0397c.C0398a c0398a, C0965j c0965j, ConstraintLayout.C0387b c0387b, SparseArray<C0956e> sparseArray) {
        super.mo2033o(c0398a, c0965j, c0387b, sparseArray);
        if (c0965j instanceof C0950a) {
            C0950a c0950a = (C0950a) c0965j;
            m2127x(c0950a, c0398a.f2033d.f2067c0, ((C0959f) c0965j.mo5597L()).mo5674C1());
            c0950a.mo5548m1(c0398a.f2033d.f2083k0);
            c0950a.mo5550o1(c0398a.f2033d.f2069d0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: p */
    public void mo2035p(C0956e c0956e, boolean z) {
        m2127x(c0956e, this.f1868j, z);
    }

    public void setAllowsGoneWidget(boolean z) {
        this.f1870l.mo5548m1(z);
    }

    public void setDpMargin(int i) {
        C0950a c0950a = this.f1870l;
        c0950a.mo5550o1((int) ((i * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i) {
        this.f1870l.mo5550o1(i);
    }

    public void setType(int i) {
        this.f1868j = i;
    }

    /* renamed from: w */
    public boolean mo2363w() {
        return this.f1870l.mo5541h1();
    }
}
