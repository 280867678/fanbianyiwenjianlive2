package com.google.android.exoplayer2.p323ui;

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
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p151m2.C2244r0;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2403j;
import p063c.p118i.p119a.p120a.p164o2.C2387f;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView */
/* loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* renamed from: a */
    private final int f16887a;

    /* renamed from: b */
    private final LayoutInflater f16888b;

    /* renamed from: c */
    private final CheckedTextView f16889c;

    /* renamed from: d */
    private final CheckedTextView f16890d;

    /* renamed from: e */
    private final View$OnClickListenerC4388b f16891e;

    /* renamed from: f */
    private final SparseArray<C2387f.C2394f> f16892f;

    /* renamed from: g */
    private boolean f16893g;

    /* renamed from: h */
    private boolean f16894h;

    /* renamed from: i */
    private AbstractC4460v0 f16895i;

    /* renamed from: j */
    private CheckedTextView[][] f16896j;

    /* renamed from: k */
    private AbstractC2403j.C2404a f16897k;

    /* renamed from: l */
    private int f16898l;

    /* renamed from: m */
    private C2247s0 f16899m;

    /* renamed from: n */
    private boolean f16900n;

    /* renamed from: o */
    private Comparator<C4389c> f16901o;

    /* renamed from: p */
    private AbstractC4390d f16902p;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4388b implements View.OnClickListener {
        private View$OnClickListenerC4388b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.m19283d(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$c */
    /* loaded from: classes.dex */
    public static final class C4389c {

        /* renamed from: a */
        public final int f16904a;

        /* renamed from: b */
        public final int f16905b;

        /* renamed from: c */
        public final C2503v0 f16906c;

        public C4389c(int i, int i2, C2503v0 c2503v0) {
            this.f16904a = i;
            this.f16905b = i2;
            this.f16906c = c2503v0;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$d */
    /* loaded from: classes.dex */
    public interface AbstractC4390d {
        /* renamed from: a */
        void mo15609a(boolean z, List<C2387f.C2394f> list);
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
        this.f16892f = new SparseArray<>();
        setSaveFromParentEnabled(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16843534});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        this.f16887a = resourceId;
        obtainStyledAttributes.recycle();
        LayoutInflater from = LayoutInflater.from(context);
        this.f16888b = from;
        View$OnClickListenerC4388b view$OnClickListenerC4388b = new View$OnClickListenerC4388b();
        this.f16891e = view$OnClickListenerC4388b;
        this.f16895i = new C4396c0(getResources());
        this.f16899m = C2247s0.f9633a;
        CheckedTextView checkedTextView = (CheckedTextView) from.inflate(17367055, (ViewGroup) this, false);
        this.f16889c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(C4418n0.f17041x);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(view$OnClickListenerC4388b);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(from.inflate(C4414l0.f17002a, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) from.inflate(17367055, (ViewGroup) this, false);
        this.f16890d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(C4418n0.f17040w);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(view$OnClickListenerC4388b);
        addView(checkedTextView2);
    }

    /* renamed from: b */
    private static int[] m19281b(int[] iArr, int i) {
        int[] copyOf = Arrays.copyOf(iArr, iArr.length + 1);
        copyOf[copyOf.length - 1] = i;
        return copyOf;
    }

    /* renamed from: c */
    private static int[] m19282c(int[] iArr, int i) {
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
    public void m19283d(View view) {
        if (view == this.f16889c) {
            m19285f();
        } else if (view == this.f16890d) {
            m19284e();
        } else {
            m19286g(view);
        }
        m19289j();
        AbstractC4390d abstractC4390d = this.f16902p;
        if (abstractC4390d != null) {
            abstractC4390d.mo15609a(getIsDisabled(), getOverrides());
        }
    }

    /* renamed from: e */
    private void m19284e() {
        this.f16900n = false;
        this.f16892f.clear();
    }

    /* renamed from: f */
    private void m19285f() {
        this.f16900n = true;
        this.f16892f.clear();
    }

    /* renamed from: g */
    private void m19286g(View view) {
        SparseArray<C2387f.C2394f> sparseArray;
        C2387f.C2394f c2394f;
        SparseArray<C2387f.C2394f> sparseArray2;
        C2387f.C2394f c2394f2;
        this.f16900n = false;
        C4389c c4389c = (C4389c) C2427f.m11766e(view.getTag());
        int i = c4389c.f16904a;
        int i2 = c4389c.f16905b;
        C2387f.C2394f c2394f3 = this.f16892f.get(i);
        C2427f.m11766e(this.f16897k);
        if (c2394f3 != null) {
            int i3 = c2394f3.f10322c;
            int[] iArr = c2394f3.f10321b;
            boolean isChecked = ((CheckedTextView) view).isChecked();
            boolean m19287h = m19287h(i);
            boolean z = m19287h || m19288i();
            if (!isChecked || !z) {
                if (isChecked) {
                    return;
                }
                if (m19287h) {
                    int[] m19281b = m19281b(iArr, i2);
                    sparseArray2 = this.f16892f;
                    c2394f2 = new C2387f.C2394f(i, m19281b);
                } else {
                    sparseArray = this.f16892f;
                    c2394f = new C2387f.C2394f(i, i2);
                }
            } else if (i3 == 1) {
                this.f16892f.remove(i);
                return;
            } else {
                int[] m19282c = m19282c(iArr, i2);
                sparseArray2 = this.f16892f;
                c2394f2 = new C2387f.C2394f(i, m19282c);
            }
            sparseArray2.put(i, c2394f2);
            return;
        }
        if (!this.f16894h && this.f16892f.size() > 0) {
            this.f16892f.clear();
        }
        sparseArray = this.f16892f;
        c2394f = new C2387f.C2394f(i, i2);
        sparseArray.put(i, c2394f);
    }

    @RequiresNonNull({"mappedTrackInfo"})
    /* renamed from: h */
    private boolean m19287h(int i) {
        return this.f16893g && this.f16899m.mo8468l(i).f9622a > 1 && this.f16897k.mo8808a(this.f16898l, i, false) != 0;
    }

    /* renamed from: i */
    private boolean m19288i() {
        return this.f16894h && this.f16899m.f9634b > 1;
    }

    /* renamed from: j */
    private void m19289j() {
        this.f16889c.setChecked(this.f16900n);
        this.f16890d.setChecked(!this.f16900n && this.f16892f.size() == 0);
        for (int i = 0; i < this.f16896j.length; i++) {
            C2387f.C2394f c2394f = this.f16892f.get(i);
            int i2 = 0;
            while (true) {
                CheckedTextView[][] checkedTextViewArr = this.f16896j;
                if (i2 < checkedTextViewArr[i].length) {
                    if (c2394f != null) {
                        this.f16896j[i][i2].setChecked(c2394f.mo8795l(((C4389c) C2427f.m11766e(checkedTextViewArr[i][i2].getTag())).f16905b));
                    } else {
                        checkedTextViewArr[i][i2].setChecked(false);
                    }
                    i2++;
                }
            }
        }
    }

    /* renamed from: k */
    private void m19290k() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f16897k == null) {
            this.f16889c.setEnabled(false);
            this.f16890d.setEnabled(false);
            return;
        }
        this.f16889c.setEnabled(true);
        this.f16890d.setEnabled(true);
        C2247s0 mo8812e = this.f16897k.mo8812e(this.f16898l);
        this.f16899m = mo8812e;
        this.f16896j = new CheckedTextView[mo8812e.f9634b];
        boolean m19288i = m19288i();
        int i = 0;
        while (true) {
            C2247s0 c2247s0 = this.f16899m;
            if (i >= c2247s0.f9634b) {
                m19289j();
                return;
            }
            C2244r0 mo8468l = c2247s0.mo8468l(i);
            boolean m19287h = m19287h(i);
            CheckedTextView[][] checkedTextViewArr = this.f16896j;
            int i2 = mo8468l.f9622a;
            checkedTextViewArr[i] = new CheckedTextView[i2];
            C4389c[] c4389cArr = new C4389c[i2];
            for (int i3 = 0; i3 < mo8468l.f9622a; i3++) {
                c4389cArr[i3] = new C4389c(i, i3, mo8468l.mo8457l(i3));
            }
            Comparator<C4389c> comparator = this.f16901o;
            if (comparator != null) {
                Arrays.sort(c4389cArr, comparator);
            }
            for (int i4 = 0; i4 < i2; i4++) {
                if (i4 == 0) {
                    addView(this.f16888b.inflate(C4414l0.f17002a, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f16888b.inflate((m19287h || m19288i) ? 17367056 : 17367055, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f16887a);
                checkedTextView.setText(this.f16895i.mo15615a(c4389cArr[i4].f16906c));
                checkedTextView.setTag(c4389cArr[i4]);
                if (this.f16897k.mo8813f(this.f16898l, i, i4) == 4) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.f16891e);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f16896j[i][i4] = checkedTextView;
                addView(checkedTextView);
            }
            i++;
        }
    }

    public boolean getIsDisabled() {
        return this.f16900n;
    }

    public List<C2387f.C2394f> getOverrides() {
        ArrayList arrayList = new ArrayList(this.f16892f.size());
        for (int i = 0; i < this.f16892f.size(); i++) {
            arrayList.add(this.f16892f.valueAt(i));
        }
        return arrayList;
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.f16893g != z) {
            this.f16893g = z;
            m19290k();
        }
    }

    public void setAllowMultipleOverrides(boolean z) {
        if (this.f16894h != z) {
            this.f16894h = z;
            if (!z && this.f16892f.size() > 1) {
                for (int size = this.f16892f.size() - 1; size > 0; size--) {
                    this.f16892f.remove(size);
                }
            }
            m19290k();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.f16889c.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(AbstractC4460v0 abstractC4460v0) {
        this.f16895i = (AbstractC4460v0) C2427f.m11766e(abstractC4460v0);
        m19290k();
    }
}
