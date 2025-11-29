package com.google.android.exoplayer2.p322ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p151m2.C2262r0;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2421j;
import p063c.p118i.p119a.p120a.p164o2.C2405f;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView */
/* loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* renamed from: a */
    private final int f16900a;

    /* renamed from: b */
    private final LayoutInflater f16901b;

    /* renamed from: c */
    private final CheckedTextView f16902c;

    /* renamed from: d */
    private final CheckedTextView f16903d;

    /* renamed from: e */
    private final View$OnClickListenerC4410b f16904e;

    /* renamed from: f */
    private final SparseArray<C2405f.C2412f> f16905f;

    /* renamed from: g */
    private boolean f16906g;

    /* renamed from: h */
    private boolean f16907h;

    /* renamed from: i */
    private AbstractC4482v0 f16908i;

    /* renamed from: j */
    private CheckedTextView[][] f16909j;

    /* renamed from: k */
    private AbstractC2421j.C2422a f16910k;

    /* renamed from: l */
    private int f16911l;

    /* renamed from: m */
    private C2265s0 f16912m;

    /* renamed from: n */
    private boolean f16913n;

    /* renamed from: o */
    private Comparator<C4411c> f16914o;

    /* renamed from: p */
    private AbstractC4412d f16915p;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4410b implements View.OnClickListener {
        private View$OnClickListenerC4410b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.m11383d(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$c */
    /* loaded from: classes.dex */
    public static final class C4411c {

        /* renamed from: a */
        public final int f16917a;

        /* renamed from: b */
        public final int f16918b;

        /* renamed from: c */
        public final C2521v0 f16919c;

        public C4411c(int i, int i2, C2521v0 c2521v0) {
            this.f16917a = i;
            this.f16918b = i2;
            this.f16919c = c2521v0;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$d */
    /* loaded from: classes.dex */
    public interface AbstractC4412d {
        /* renamed from: a */
        void m11375a(boolean z, List<C2405f.C2412f> list);
    }

    public TrackSelectionView(Context context) {
        this(context, null);
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setOrientation(1);
        this.f16905f = new SparseArray<>();
        setSaveFromParentEnabled(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16843534});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        this.f16900a = resourceId;
        obtainStyledAttributes.recycle();
        LayoutInflater from = LayoutInflater.from(context);
        this.f16901b = from;
        View$OnClickListenerC4410b view$OnClickListenerC4410b = new View$OnClickListenerC4410b();
        this.f16904e = view$OnClickListenerC4410b;
        this.f16908i = new C4418c0(getResources());
        this.f16912m = C2265s0.f9639a;
        CheckedTextView checkedTextView = (CheckedTextView) from.inflate(17367055, (ViewGroup) this, false);
        this.f16902c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(C4440n0.f17054x);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(view$OnClickListenerC4410b);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(from.inflate(C4436l0.f17015a, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) from.inflate(17367055, (ViewGroup) this, false);
        this.f16903d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(C4440n0.f17053w);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(view$OnClickListenerC4410b);
        addView(checkedTextView2);
    }

    /* renamed from: b */
    private static int[] m11385b(int[] iArr, int i) {
        int[] copyOf = Arrays.copyOf(iArr, iArr.length + 1);
        copyOf[copyOf.length - 1] = i;
        return copyOf;
    }

    /* renamed from: c */
    private static int[] m11384c(int[] iArr, int i) {
        int[] iArr2 = new int[iArr.length - 1];
        int i2 = 0;
        for (int i3 : iArr) {
            if (i3 != i) {
                iArr2[i2] = i3;
                i2++;
            }
        }
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m11383d(View view) {
        if (view == this.f16902c) {
            m11381f();
        } else if (view == this.f16903d) {
            m11382e();
        } else {
            m11380g(view);
        }
        m11377j();
        AbstractC4412d abstractC4412d = this.f16915p;
        if (abstractC4412d != null) {
            abstractC4412d.m11375a(getIsDisabled(), getOverrides());
        }
    }

    /* renamed from: e */
    private void m11382e() {
        this.f16913n = false;
        this.f16905f.clear();
    }

    /* renamed from: f */
    private void m11381f() {
        this.f16913n = true;
        this.f16905f.clear();
    }

    /* renamed from: g */
    private void m11380g(View view) {
        SparseArray<C2405f.C2412f> sparseArray;
        C2405f.C2412f c2412f;
        SparseArray<C2405f.C2412f> sparseArray2;
        C2405f.C2412f c2412f2;
        this.f16913n = false;
        C4411c c4411c = (C4411c) C2445f.m17560e(view.getTag());
        int i = c4411c.f16917a;
        int i2 = c4411c.f16918b;
        C2405f.C2412f c2412f3 = this.f16905f.get(i);
        C2445f.m17560e(this.f16910k);
        if (c2412f3 != null) {
            int i3 = c2412f3.f10328c;
            int[] iArr = c2412f3.f10327b;
            boolean isChecked = ((CheckedTextView) view).isChecked();
            boolean m11379h = m11379h(i);
            boolean z = m11379h || m11378i();
            if (!isChecked || !z) {
                if (isChecked) {
                    return;
                }
                if (m11379h) {
                    int[] m11385b = m11385b(iArr, i2);
                    sparseArray2 = this.f16905f;
                    c2412f2 = new C2405f.C2412f(i, m11385b);
                } else {
                    sparseArray = this.f16905f;
                    c2412f = new C2405f.C2412f(i, i2);
                }
            } else if (i3 == 1) {
                this.f16905f.remove(i);
                return;
            } else {
                int[] m11384c = m11384c(iArr, i2);
                sparseArray2 = this.f16905f;
                c2412f2 = new C2405f.C2412f(i, m11384c);
            }
            sparseArray2.put(i, c2412f2);
            return;
        }
        if (!this.f16907h && this.f16905f.size() > 0) {
            this.f16905f.clear();
        }
        sparseArray = this.f16905f;
        c2412f = new C2405f.C2412f(i, i2);
        sparseArray.put(i, c2412f);
    }

    @RequiresNonNull({"mappedTrackInfo"})
    /* renamed from: h */
    private boolean m11379h(int i) {
        return this.f16906g && this.f16912m.m18258l(i).f9628a > 1 && this.f16910k.m17676a(this.f16911l, i, false) != 0;
    }

    /* renamed from: i */
    private boolean m11378i() {
        return this.f16907h && this.f16912m.f9640b > 1;
    }

    /* renamed from: j */
    private void m11377j() {
        this.f16902c.setChecked(this.f16913n);
        this.f16903d.setChecked(!this.f16913n && this.f16905f.size() == 0);
        for (int i = 0; i < this.f16909j.length; i++) {
            C2405f.C2412f c2412f = this.f16905f.get(i);
            int i2 = 0;
            while (true) {
                CheckedTextView[][] checkedTextViewArr = this.f16909j;
                if (i2 < checkedTextViewArr[i].length) {
                    if (c2412f != null) {
                        this.f16909j[i][i2].setChecked(c2412f.m17702l(((C4411c) C2445f.m17560e(checkedTextViewArr[i][i2].getTag())).f16918b));
                    } else {
                        checkedTextViewArr[i][i2].setChecked(false);
                    }
                    i2++;
                }
            }
        }
    }

    /* renamed from: k */
    private void m11376k() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f16910k == null) {
            this.f16902c.setEnabled(false);
            this.f16903d.setEnabled(false);
            return;
        }
        this.f16902c.setEnabled(true);
        this.f16903d.setEnabled(true);
        C2265s0 m17672e = this.f16910k.m17672e(this.f16911l);
        this.f16912m = m17672e;
        this.f16909j = new CheckedTextView[m17672e.f9640b];
        boolean m11378i = m11378i();
        int i = 0;
        while (true) {
            C2265s0 c2265s0 = this.f16912m;
            if (i >= c2265s0.f9640b) {
                m11377j();
                return;
            }
            C2262r0 m18258l = c2265s0.m18258l(i);
            boolean m11379h = m11379h(i);
            CheckedTextView[][] checkedTextViewArr = this.f16909j;
            int i2 = m18258l.f9628a;
            checkedTextViewArr[i] = new CheckedTextView[i2];
            C4411c[] c4411cArr = new C4411c[i2];
            for (int i3 = 0; i3 < m18258l.f9628a; i3++) {
                c4411cArr[i3] = new C4411c(i, i3, m18258l.m18264l(i3));
            }
            Comparator<C4411c> comparator = this.f16914o;
            if (comparator != null) {
                Arrays.sort(c4411cArr, comparator);
            }
            for (int i4 = 0; i4 < i2; i4++) {
                if (i4 == 0) {
                    addView(this.f16901b.inflate(C4436l0.f17015a, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f16901b.inflate((m11379h || m11378i) ? 17367056 : 17367055, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f16900a);
                checkedTextView.setText(this.f16908i.mo11250a(c4411cArr[i4].f16919c));
                checkedTextView.setTag(c4411cArr[i4]);
                if (this.f16910k.m17671f(this.f16911l, i, i4) == 4) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.f16904e);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f16909j[i][i4] = checkedTextView;
                addView(checkedTextView);
            }
            i++;
        }
    }

    public boolean getIsDisabled() {
        return this.f16913n;
    }

    public List<C2405f.C2412f> getOverrides() {
        ArrayList arrayList = new ArrayList(this.f16905f.size());
        for (int i = 0; i < this.f16905f.size(); i++) {
            arrayList.add(this.f16905f.valueAt(i));
        }
        return arrayList;
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.f16906g != z) {
            this.f16906g = z;
            m11376k();
        }
    }

    public void setAllowMultipleOverrides(boolean z) {
        if (this.f16907h != z) {
            this.f16907h = z;
            if (!z && this.f16905f.size() > 1) {
                for (int size = this.f16905f.size() - 1; size > 0; size--) {
                    this.f16905f.remove(size);
                }
            }
            m11376k();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.f16902c.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(AbstractC4482v0 abstractC4482v0) {
        this.f16908i = (AbstractC4482v0) C2445f.m17560e(abstractC4482v0);
        m11376k();
    }
}
