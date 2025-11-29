package com.google.android.exoplayer2.p327ui;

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
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p153m2.C2286r0;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2445j;
import p063c.p120j.p121a.p122a.p166o2.C2429f;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView */
/* loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* renamed from: a */
    private final int f17073a;

    /* renamed from: b */
    private final LayoutInflater f17074b;

    /* renamed from: c */
    private final CheckedTextView f17075c;

    /* renamed from: d */
    private final CheckedTextView f17076d;

    /* renamed from: e */
    private final View$OnClickListenerC4483b f17077e;

    /* renamed from: f */
    private final SparseArray<C2429f.C2436f> f17078f;

    /* renamed from: g */
    private boolean f17079g;

    /* renamed from: h */
    private boolean f17080h;

    /* renamed from: i */
    private AbstractC4555v0 f17081i;

    /* renamed from: j */
    private CheckedTextView[][] f17082j;

    /* renamed from: k */
    private AbstractC2445j.C2446a f17083k;

    /* renamed from: l */
    private int f17084l;

    /* renamed from: m */
    private C2289s0 f17085m;

    /* renamed from: n */
    private boolean f17086n;

    /* renamed from: o */
    private Comparator<C4484c> f17087o;

    /* renamed from: p */
    private AbstractC4485d f17088p;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4483b implements View.OnClickListener {
        private View$OnClickListenerC4483b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.m12293d(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$c */
    /* loaded from: classes.dex */
    public static final class C4484c {

        /* renamed from: a */
        public final int f17090a;

        /* renamed from: b */
        public final int f17091b;

        /* renamed from: c */
        public final C2545v0 f17092c;

        public C4484c(int i, int i2, C2545v0 c2545v0) {
            this.f17090a = i;
            this.f17091b = i2;
            this.f17092c = c2545v0;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$d */
    /* loaded from: classes.dex */
    public interface AbstractC4485d {
        /* renamed from: a */
        void m12285a(boolean z, List<C2429f.C2436f> list);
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
        this.f17078f = new SparseArray<>();
        setSaveFromParentEnabled(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16843534});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        this.f17073a = resourceId;
        obtainStyledAttributes.recycle();
        LayoutInflater from = LayoutInflater.from(context);
        this.f17074b = from;
        View$OnClickListenerC4483b view$OnClickListenerC4483b = new View$OnClickListenerC4483b();
        this.f17077e = view$OnClickListenerC4483b;
        this.f17081i = new C4491c0(getResources());
        this.f17085m = C2289s0.f9667a;
        CheckedTextView checkedTextView = (CheckedTextView) from.inflate(17367055, (ViewGroup) this, false);
        this.f17075c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(C4513n0.f17227x);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(view$OnClickListenerC4483b);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(from.inflate(C4509l0.f17188a, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) from.inflate(17367055, (ViewGroup) this, false);
        this.f17076d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(C4513n0.f17226w);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(view$OnClickListenerC4483b);
        addView(checkedTextView2);
    }

    /* renamed from: b */
    private static int[] m12295b(int[] iArr, int i) {
        int[] copyOf = Arrays.copyOf(iArr, iArr.length + 1);
        copyOf[copyOf.length - 1] = i;
        return copyOf;
    }

    /* renamed from: c */
    private static int[] m12294c(int[] iArr, int i) {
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
    public void m12293d(View view) {
        if (view == this.f17075c) {
            m12291f();
        } else if (view == this.f17076d) {
            m12292e();
        } else {
            m12290g(view);
        }
        m12287j();
        AbstractC4485d abstractC4485d = this.f17088p;
        if (abstractC4485d != null) {
            abstractC4485d.m12285a(getIsDisabled(), getOverrides());
        }
    }

    /* renamed from: e */
    private void m12292e() {
        this.f17086n = false;
        this.f17078f.clear();
    }

    /* renamed from: f */
    private void m12291f() {
        this.f17086n = true;
        this.f17078f.clear();
    }

    /* renamed from: g */
    private void m12290g(View view) {
        SparseArray<C2429f.C2436f> sparseArray;
        C2429f.C2436f c2436f;
        SparseArray<C2429f.C2436f> sparseArray2;
        C2429f.C2436f c2436f2;
        this.f17086n = false;
        C4484c c4484c = (C4484c) C2469f.m18567e(view.getTag());
        int i = c4484c.f17090a;
        int i2 = c4484c.f17091b;
        C2429f.C2436f c2436f3 = this.f17078f.get(i);
        C2469f.m18567e(this.f17083k);
        if (c2436f3 != null) {
            int i3 = c2436f3.f10356c;
            int[] iArr = c2436f3.f10355b;
            boolean isChecked = ((CheckedTextView) view).isChecked();
            boolean m12289h = m12289h(i);
            boolean z = m12289h || m12288i();
            if (!isChecked || !z) {
                if (isChecked) {
                    return;
                }
                if (m12289h) {
                    int[] m12295b = m12295b(iArr, i2);
                    sparseArray2 = this.f17078f;
                    c2436f2 = new C2429f.C2436f(i, m12295b);
                } else {
                    sparseArray = this.f17078f;
                    c2436f = new C2429f.C2436f(i, i2);
                }
            } else if (i3 == 1) {
                this.f17078f.remove(i);
                return;
            } else {
                int[] m12294c = m12294c(iArr, i2);
                sparseArray2 = this.f17078f;
                c2436f2 = new C2429f.C2436f(i, m12294c);
            }
            sparseArray2.put(i, c2436f2);
            return;
        }
        if (!this.f17080h && this.f17078f.size() > 0) {
            this.f17078f.clear();
        }
        sparseArray = this.f17078f;
        c2436f = new C2429f.C2436f(i, i2);
        sparseArray.put(i, c2436f);
    }

    @RequiresNonNull({"mappedTrackInfo"})
    /* renamed from: h */
    private boolean m12289h(int i) {
        return this.f17079g && this.f17085m.m19265n(i).f9656a > 1 && this.f17083k.m18683a(this.f17084l, i, false) != 0;
    }

    /* renamed from: i */
    private boolean m12288i() {
        return this.f17080h && this.f17085m.f9668b > 1;
    }

    /* renamed from: j */
    private void m12287j() {
        this.f17075c.setChecked(this.f17086n);
        this.f17076d.setChecked(!this.f17086n && this.f17078f.size() == 0);
        for (int i = 0; i < this.f17082j.length; i++) {
            C2429f.C2436f c2436f = this.f17078f.get(i);
            int i2 = 0;
            while (true) {
                CheckedTextView[][] checkedTextViewArr = this.f17082j;
                if (i2 < checkedTextViewArr[i].length) {
                    if (c2436f != null) {
                        this.f17082j[i][i2].setChecked(c2436f.m18709n(((C4484c) C2469f.m18567e(checkedTextViewArr[i][i2].getTag())).f17091b));
                    } else {
                        checkedTextViewArr[i][i2].setChecked(false);
                    }
                    i2++;
                }
            }
        }
    }

    /* renamed from: k */
    private void m12286k() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f17083k == null) {
            this.f17075c.setEnabled(false);
            this.f17076d.setEnabled(false);
            return;
        }
        this.f17075c.setEnabled(true);
        this.f17076d.setEnabled(true);
        C2289s0 m18679e = this.f17083k.m18679e(this.f17084l);
        this.f17085m = m18679e;
        this.f17082j = new CheckedTextView[m18679e.f9668b];
        boolean m12288i = m12288i();
        int i = 0;
        while (true) {
            C2289s0 c2289s0 = this.f17085m;
            if (i >= c2289s0.f9668b) {
                m12287j();
                return;
            }
            C2286r0 m19265n = c2289s0.m19265n(i);
            boolean m12289h = m12289h(i);
            CheckedTextView[][] checkedTextViewArr = this.f17082j;
            int i2 = m19265n.f9656a;
            checkedTextViewArr[i] = new CheckedTextView[i2];
            C4484c[] c4484cArr = new C4484c[i2];
            for (int i3 = 0; i3 < m19265n.f9656a; i3++) {
                c4484cArr[i3] = new C4484c(i, i3, m19265n.m19271n(i3));
            }
            Comparator<C4484c> comparator = this.f17087o;
            if (comparator != null) {
                Arrays.sort(c4484cArr, comparator);
            }
            for (int i4 = 0; i4 < i2; i4++) {
                if (i4 == 0) {
                    addView(this.f17074b.inflate(C4509l0.f17188a, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f17074b.inflate((m12289h || m12288i) ? 17367056 : 17367055, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f17073a);
                checkedTextView.setText(this.f17081i.mo12160a(c4484cArr[i4].f17092c));
                checkedTextView.setTag(c4484cArr[i4]);
                if (this.f17083k.m18678f(this.f17084l, i, i4) == 4) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.f17077e);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f17082j[i][i4] = checkedTextView;
                addView(checkedTextView);
            }
            i++;
        }
    }

    public boolean getIsDisabled() {
        return this.f17086n;
    }

    public List<C2429f.C2436f> getOverrides() {
        ArrayList arrayList = new ArrayList(this.f17078f.size());
        for (int i = 0; i < this.f17078f.size(); i++) {
            arrayList.add(this.f17078f.valueAt(i));
        }
        return arrayList;
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.f17079g != z) {
            this.f17079g = z;
            m12286k();
        }
    }

    public void setAllowMultipleOverrides(boolean z) {
        if (this.f17080h != z) {
            this.f17080h = z;
            if (!z && this.f17078f.size() > 1) {
                for (int size = this.f17078f.size() - 1; size > 0; size--) {
                    this.f17078f.remove(size);
                }
            }
            m12286k();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.f17075c.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(AbstractC4555v0 abstractC4555v0) {
        this.f17081i = (AbstractC4555v0) C2469f.m18567e(abstractC4555v0);
        m12286k();
    }
}
