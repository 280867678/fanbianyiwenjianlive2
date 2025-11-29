package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.widget.C0408c;
import androidx.constraintlayout.widget.ConstraintLayout;
import p006b.p021e.p024b.p025k.C0976a;
import p006b.p021e.p024b.p025k.C0982e;
import p006b.p021e.p024b.p025k.C0985f;
import p006b.p021e.p024b.p025k.C0991j;

/* loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* renamed from: j */
    private int f1868j;

    /* renamed from: k */
    private int f1869k;

    /* renamed from: l */
    private C0976a f1870l;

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
    private void m25983x(C0982e c0982e, int i, boolean z) {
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
        if (c0982e instanceof C0976a) {
            ((C0976a) c0982e).m23408n1(this.f1869k);
        }
    }

    public int getMargin() {
        return this.f1870l.m23412j1();
    }

    public int getType() {
        return this.f1868j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo25935n(AttributeSet attributeSet) {
        super.mo25935n(attributeSet);
        this.f1870l = new C0976a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416f.f2363a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416f.f2520q1) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0416f.f2511p1) {
                    this.f1870l.m23409m1(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == C0416f.f2529r1) {
                    this.f1870l.m23407o1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f1874d = this.f1870l;
        m25967v();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: o */
    public void mo25973o(C0408c.C0409a c0409a, C0991j c0991j, ConstraintLayout.C0398b c0398b, SparseArray<C0982e> sparseArray) {
        super.mo25973o(c0409a, c0991j, c0398b, sparseArray);
        if (c0991j instanceof C0976a) {
            C0976a c0976a = (C0976a) c0991j;
            m25983x(c0976a, c0409a.f2033d.f2067c0, ((C0985f) c0991j.m23358L()).m23283C1());
            c0976a.m23409m1(c0409a.f2033d.f2083k0);
            c0976a.m23407o1(c0409a.f2033d.f2069d0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: p */
    public void mo25972p(C0982e c0982e, boolean z) {
        m25983x(c0982e, this.f1868j, z);
    }

    public void setAllowsGoneWidget(boolean z) {
        this.f1870l.m23409m1(z);
    }

    public void setDpMargin(int i) {
        C0976a c0976a = this.f1870l;
        c0976a.m23407o1((int) ((i * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i) {
        this.f1870l.m23407o1(i);
    }

    public void setType(int i) {
        this.f1868j = i;
    }

    /* renamed from: w */
    public boolean m25984w() {
        return this.f1870l.m23414h1();
    }
}
