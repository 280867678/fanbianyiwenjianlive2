package androidx.gridlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.LogPrinter;
import android.util.Pair;
import android.util.Printer;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import androidx.gridlayout.C0616R;
import androidx.legacy.widget.Space;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class GridLayout extends ViewGroup {

    /* renamed from: D */
    static final int f5304D = 0;

    /* renamed from: E */
    static final int f5305E = 2;

    /* renamed from: F */
    private static final int f5306F = 0;

    /* renamed from: G */
    private static final int f5307G = Integer.MIN_VALUE;

    /* renamed from: H */
    private static final boolean f5308H = false;

    /* renamed from: I */
    private static final int f5309I = 1;

    /* renamed from: a */
    public static final int f5319a = 0;

    /* renamed from: b */
    public static final int f5320b = 1;

    /* renamed from: c */
    public static final int f5321c = Integer.MIN_VALUE;

    /* renamed from: d */
    public static final int f5322d = 0;

    /* renamed from: e */
    public static final int f5323e = 1;

    /* renamed from: f */
    static final int f5324f = 100000;

    /* renamed from: g */
    static final int f5325g = 0;

    /* renamed from: h */
    static final int f5326h = 0;

    /* renamed from: k */
    static final boolean f5329k = true;

    /* renamed from: u */
    public static final AbstractC0629a f5331u;

    /* renamed from: v */
    public static final AbstractC0629a f5332v;

    /* renamed from: w */
    public static final AbstractC0629a f5333w;

    /* renamed from: x */
    public static final AbstractC0629a f5334x;

    /* renamed from: y */
    public static final AbstractC0629a f5335y;

    /* renamed from: z */
    public static final AbstractC0629a f5336z;

    /* renamed from: l */
    final C0632d f5337l;

    /* renamed from: m */
    final C0632d f5338m;

    /* renamed from: n */
    int f5339n;

    /* renamed from: o */
    boolean f5340o;

    /* renamed from: p */
    int f5341p;

    /* renamed from: q */
    int f5342q;

    /* renamed from: r */
    int f5343r;

    /* renamed from: s */
    Printer f5344s;

    /* renamed from: i */
    static final Printer f5327i = new LogPrinter(3, GridLayout.class.getName());

    /* renamed from: j */
    static final Printer f5328j = new Printer() { // from class: androidx.gridlayout.widget.GridLayout.1
        @Override // android.util.Printer
        public void println(String str) {
        }
    };

    /* renamed from: J */
    private static final int f5310J = C0616R.styleable.GridLayout_orientation;

    /* renamed from: K */
    private static final int f5311K = C0616R.styleable.GridLayout_rowCount;

    /* renamed from: L */
    private static final int f5312L = C0616R.styleable.GridLayout_columnCount;

    /* renamed from: M */
    private static final int f5313M = C0616R.styleable.GridLayout_useDefaultMargins;

    /* renamed from: N */
    private static final int f5314N = C0616R.styleable.GridLayout_alignmentMode;

    /* renamed from: O */
    private static final int f5315O = C0616R.styleable.GridLayout_rowOrderPreserved;

    /* renamed from: P */
    private static final int f5316P = C0616R.styleable.GridLayout_columnOrderPreserved;

    /* renamed from: t */
    static final AbstractC0629a f5330t = new AbstractC0629a() { // from class: androidx.gridlayout.widget.GridLayout.2
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        int mo33687a(View view, int i) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        public int mo33686a(View view, int i, int i2) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        String mo33688a() {
            return "UNDEFINED";
        }
    };

    /* renamed from: Q */
    private static final AbstractC0629a f5317Q = new AbstractC0629a() { // from class: androidx.gridlayout.widget.GridLayout.3
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        int mo33687a(View view, int i) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        public int mo33686a(View view, int i, int i2) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        String mo33688a() {
            return "LEADING";
        }
    };

    /* renamed from: R */
    private static final AbstractC0629a f5318R = new AbstractC0629a() { // from class: androidx.gridlayout.widget.GridLayout.4
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        int mo33687a(View view, int i) {
            return i;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        public int mo33686a(View view, int i, int i2) {
            return i;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        String mo33688a() {
            return "TRAILING";
        }
    };

    /* renamed from: A */
    public static final AbstractC0629a f5301A = new AbstractC0629a() { // from class: androidx.gridlayout.widget.GridLayout.6
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        int mo33687a(View view, int i) {
            return i >> 1;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        public int mo33686a(View view, int i, int i2) {
            return i >> 1;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        String mo33688a() {
            return "CENTER";
        }
    };

    /* renamed from: B */
    public static final AbstractC0629a f5302B = new AbstractC0629a() { // from class: androidx.gridlayout.widget.GridLayout.7
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        int mo33687a(View view, int i) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        String mo33688a() {
            return "BASELINE";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        public int mo33686a(View view, int i, int i2) {
            if (view.getVisibility() == 8) {
                return 0;
            }
            int baseline = view.getBaseline();
            if (baseline == -1) {
                return Integer.MIN_VALUE;
            }
            return baseline;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: b */
        public C0634e mo33685b() {
            return new C0634e() { // from class: androidx.gridlayout.widget.GridLayout.7.1

                /* renamed from: e */
                private int f5348e;

                @Override // androidx.gridlayout.widget.GridLayout.C0634e
                /* renamed from: a */
                protected void mo33631a() {
                    super.mo33631a();
                    this.f5348e = Integer.MIN_VALUE;
                }

                @Override // androidx.gridlayout.widget.GridLayout.C0634e
                /* renamed from: a */
                protected void mo33630a(int i, int i2) {
                    super.mo33630a(i, i2);
                    this.f5348e = Math.max(this.f5348e, i + i2);
                }

                @Override // androidx.gridlayout.widget.GridLayout.C0634e
                /* renamed from: a */
                protected int mo33627a(boolean z) {
                    return Math.max(super.mo33627a(z), this.f5348e);
                }

                @Override // androidx.gridlayout.widget.GridLayout.C0634e
                /* renamed from: a */
                protected int mo33629a(GridLayout gridLayout, View view, AbstractC0629a aVar, int i, boolean z) {
                    return Math.max(0, super.mo33629a(gridLayout, view, aVar, i, z));
                }
            };
        }
    };

    /* renamed from: C */
    public static final AbstractC0629a f5303C = new AbstractC0629a() { // from class: androidx.gridlayout.widget.GridLayout.8
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        int mo33687a(View view, int i) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        public int mo33686a(View view, int i, int i2) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: a */
        String mo33688a() {
            return "FILL";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
        /* renamed from: b */
        public int mo33684b(View view, int i, int i2) {
            return i2;
        }
    };

    /* renamed from: b */
    static boolean m33707b(int i) {
        return (i & 2) != 0;
    }

    static {
        AbstractC0629a aVar = f5317Q;
        f5331u = aVar;
        AbstractC0629a aVar2 = f5318R;
        f5332v = aVar2;
        f5333w = aVar;
        f5334x = aVar2;
        f5335y = m33714a(f5333w, f5334x);
        f5336z = m33714a(f5334x, f5333w);
    }

    public GridLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f5337l = new C0632d(true);
        this.f5338m = new C0632d(false);
        this.f5339n = 0;
        this.f5340o = false;
        this.f5341p = 1;
        this.f5343r = 0;
        this.f5344s = f5327i;
        this.f5342q = context.getResources().getDimensionPixelOffset(C0616R.dimen.default_gap);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0616R.styleable.GridLayout);
        try {
            setRowCount(obtainStyledAttributes.getInt(f5311K, Integer.MIN_VALUE));
            setColumnCount(obtainStyledAttributes.getInt(f5312L, Integer.MIN_VALUE));
            setOrientation(obtainStyledAttributes.getInt(f5310J, 0));
            setUseDefaultMargins(obtainStyledAttributes.getBoolean(f5313M, false));
            setAlignmentMode(obtainStyledAttributes.getInt(f5314N, 1));
            setRowOrderPreserved(obtainStyledAttributes.getBoolean(f5315O, true));
            setColumnOrderPreserved(obtainStyledAttributes.getBoolean(f5316P, true));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public GridLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GridLayout(Context context) {
        this(context, null);
    }

    public int getOrientation() {
        return this.f5339n;
    }

    public void setOrientation(int i) {
        if (this.f5339n != i) {
            this.f5339n = i;
            m33697f();
            requestLayout();
        }
    }

    public int getRowCount() {
        return this.f5338m.m33680a();
    }

    public void setRowCount(int i) {
        this.f5338m.m33679a(i);
        m33697f();
        requestLayout();
    }

    public int getColumnCount() {
        return this.f5337l.m33680a();
    }

    public void setColumnCount(int i) {
        this.f5337l.m33679a(i);
        m33697f();
        requestLayout();
    }

    public boolean getUseDefaultMargins() {
        return this.f5340o;
    }

    public void setUseDefaultMargins(boolean z) {
        this.f5340o = z;
        requestLayout();
    }

    public int getAlignmentMode() {
        return this.f5341p;
    }

    public void setAlignmentMode(int i) {
        this.f5341p = i;
        requestLayout();
    }

    /* renamed from: a */
    public boolean m33736a() {
        return this.f5338m.m33664b();
    }

    public void setRowOrderPreserved(boolean z) {
        this.f5338m.m33670a(z);
        m33697f();
        requestLayout();
    }

    /* renamed from: b */
    public boolean m33708b() {
        return this.f5337l.m33664b();
    }

    public void setColumnOrderPreserved(boolean z) {
        this.f5337l.m33670a(z);
        m33697f();
        requestLayout();
    }

    public Printer getPrinter() {
        return this.f5344s;
    }

    public void setPrinter(Printer printer) {
        if (printer == null) {
            printer = f5328j;
        }
        this.f5344s = printer;
    }

    /* renamed from: a */
    static int m33711a(int[] iArr, int i) {
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        return i;
    }

    /* renamed from: a */
    static <T> T[] m33709a(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), tArr.length + tArr2.length));
        System.arraycopy(tArr, 0, tArr3, 0, tArr.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    /* renamed from: a */
    static AbstractC0629a m33726a(int i, boolean z) {
        int i2 = (i & (z ? 7 : 112)) >> (z ? 0 : 4);
        if (i2 == 1) {
            return f5301A;
        }
        if (i2 == 3) {
            return z ? f5335y : f5331u;
        }
        if (i2 == 5) {
            return z ? f5336z : f5332v;
        }
        if (i2 == 7) {
            return f5303C;
        }
        if (i2 == 8388611) {
            return f5333w;
        }
        if (i2 != 8388613) {
            return f5330t;
        }
        return f5334x;
    }

    /* renamed from: b */
    private int m33704b(View view, boolean z, boolean z2) {
        if (view.getClass() == Space.class || view.getClass() == android.widget.Space.class) {
            return 0;
        }
        return this.f5342q / 2;
    }

    /* renamed from: a */
    private int m33718a(View view, boolean z, boolean z2, boolean z3) {
        return m33704b(view, z2, z3);
    }

    /* renamed from: a */
    private int m33721a(View view, LayoutParams layoutParams, boolean z, boolean z2) {
        boolean z3 = false;
        if (!this.f5340o) {
            return 0;
        }
        C0638i iVar = z ? layoutParams.f5369b : layoutParams.f5368a;
        C0632d dVar = z ? this.f5337l : this.f5338m;
        C0635f fVar = iVar.f5420d;
        if (!((!z || !m33699d()) ? z2 : !z2) ? fVar.f5412b == dVar.m33680a() : fVar.f5411a == 0) {
            z3 = true;
        }
        return m33718a(view, z3, z, z2);
    }

    /* renamed from: a */
    int m33719a(View view, boolean z, boolean z2) {
        int i;
        LayoutParams a = m33723a(view);
        if (z) {
            i = z2 ? a.leftMargin : a.rightMargin;
        } else {
            i = z2 ? a.topMargin : a.bottomMargin;
        }
        return i == Integer.MIN_VALUE ? m33721a(view, a, z, z2) : i;
    }

    /* renamed from: d */
    private boolean m33699d() {
        return ViewCompat.m35191p(this) == 1;
    }

    /* renamed from: c */
    private int m33700c(View view, boolean z, boolean z2) {
        if (this.f5341p == 1) {
            return m33719a(view, z, z2);
        }
        C0632d dVar = z ? this.f5337l : this.f5338m;
        int[] e = z2 ? dVar.m33651e() : dVar.m33649f();
        LayoutParams a = m33723a(view);
        C0638i iVar = z ? a.f5369b : a.f5368a;
        return e[z2 ? iVar.f5420d.f5411a : iVar.f5420d.f5412b];
    }

    /* renamed from: b */
    private int m33705b(View view, boolean z) {
        return m33700c(view, z, true) + m33700c(view, z, false);
    }

    /* renamed from: a */
    private static boolean m33710a(int[] iArr, int i, int i2, int i3) {
        if (i3 > iArr.length) {
            return false;
        }
        while (i2 < i3) {
            if (iArr[i2] > i) {
                return false;
            }
            i2++;
        }
        return true;
    }

    /* renamed from: b */
    private static void m33703b(int[] iArr, int i, int i2, int i3) {
        int length = iArr.length;
        Arrays.fill(iArr, Math.min(i, length), Math.min(i2, length), i3);
    }

    /* renamed from: a */
    private static void m33716a(LayoutParams layoutParams, int i, int i2, int i3, int i4) {
        layoutParams.m33691a(new C0635f(i, i2 + i));
        layoutParams.m33689b(new C0635f(i3, i4 + i3));
    }

    /* renamed from: a */
    private static int m33713a(C0635f fVar, boolean z, int i) {
        int a = fVar.m33626a();
        if (i == 0) {
            return a;
        }
        return Math.min(a, i - (z ? Math.min(fVar.f5411a, i) : 0));
    }

    /* renamed from: e */
    private void m33698e() {
        boolean z = this.f5339n == 0;
        C0632d dVar = z ? this.f5337l : this.f5338m;
        int i = dVar.f5380e != Integer.MIN_VALUE ? dVar.f5380e : 0;
        int[] iArr = new int[i];
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i4).getLayoutParams();
            C0638i iVar = z ? layoutParams.f5368a : layoutParams.f5369b;
            C0635f fVar = iVar.f5420d;
            boolean z2 = iVar.f5419c;
            int a = fVar.m33626a();
            if (z2) {
                i2 = fVar.f5411a;
            }
            C0638i iVar2 = z ? layoutParams.f5369b : layoutParams.f5368a;
            C0635f fVar2 = iVar2.f5420d;
            boolean z3 = iVar2.f5419c;
            int a2 = m33713a(fVar2, z3, i);
            if (z3) {
                i3 = fVar2.f5411a;
            }
            if (i != 0) {
                if (!z2 || !z3) {
                    while (true) {
                        int i5 = i3 + a2;
                        if (m33710a(iArr, i2, i3, i5)) {
                            break;
                        } else if (z3) {
                            i2++;
                        } else if (i5 <= i) {
                            i3++;
                        } else {
                            i2++;
                            i3 = 0;
                        }
                    }
                }
                m33703b(iArr, i3, i3 + a2, i2 + a);
            }
            if (z) {
                m33716a(layoutParams, i2, a, i3, a2);
            } else {
                m33716a(layoutParams, i3, a2, i2, a);
            }
            i3 += a2;
        }
    }

    /* renamed from: f */
    private void m33697f() {
        this.f5343r = 0;
        C0632d dVar = this.f5337l;
        if (dVar != null) {
            dVar.m33646i();
        }
        C0632d dVar2 = this.f5338m;
        if (dVar2 != null) {
            dVar2.m33646i();
        }
        m33696g();
    }

    /* renamed from: g */
    private void m33696g() {
        C0632d dVar = this.f5337l;
        if (dVar != null && this.f5338m != null) {
            dVar.m33645j();
            this.f5338m.m33645j();
        }
    }

    /* renamed from: a */
    final LayoutParams m33723a(View view) {
        return (LayoutParams) view.getLayoutParams();
    }

    /* renamed from: a */
    static void m33712a(String str) {
        throw new IllegalArgumentException(str + ". ");
    }

    /* renamed from: a */
    private void m33715a(LayoutParams layoutParams, boolean z) {
        String str = z ? "column" : "row";
        C0635f fVar = (z ? layoutParams.f5369b : layoutParams.f5368a).f5420d;
        if (fVar.f5411a != Integer.MIN_VALUE && fVar.f5411a < 0) {
            m33712a(str + " indices must be positive");
        }
        int i = (z ? this.f5337l : this.f5338m).f5380e;
        if (i != Integer.MIN_VALUE) {
            if (fVar.f5412b > i) {
                m33712a(str + " indices (start + span) mustn't exceed the " + str + " count");
            }
            if (fVar.m33626a() > i) {
                m33712a(str + " span mustn't exceed the " + str + " count");
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof LayoutParams)) {
            return false;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        m33715a(layoutParams2, true);
        m33715a(layoutParams2, false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    /* renamed from: a */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    /* renamed from: a */
    private void m33725a(Canvas canvas, int i, int i2, int i3, int i4, Paint paint) {
        if (m33699d()) {
            int width = getWidth();
            canvas.drawLine(width - i, i2, width - i3, i4, paint);
            return;
        }
        canvas.drawLine(i, i2, i3, i4, paint);
    }

    /* renamed from: h */
    private int m33695h() {
        int childCount = getChildCount();
        int i = 1;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                i = (i * 31) + ((LayoutParams) childAt.getLayoutParams()).hashCode();
            }
        }
        return i;
    }

    /* renamed from: i */
    private void m33694i() {
        int i = this.f5343r;
        if (i == 0) {
            m33698e();
            this.f5343r = m33695h();
        } else if (i != m33695h()) {
            this.f5344s.println("The fields of some layout parameters were modified in between layout operations. Check the javadoc for GridLayout.LayoutParams#rowSpec.");
            m33697f();
            m33694i();
        }
    }

    /* renamed from: a */
    private void m33722a(View view, int i, int i2, int i3, int i4) {
        view.measure(getChildMeasureSpec(i, m33705b(view, true), i3), getChildMeasureSpec(i2, m33705b(view, false), i4));
    }

    /* renamed from: a */
    private void m33729a(int i, int i2, boolean z) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                LayoutParams a = m33723a(childAt);
                if (z) {
                    m33722a(childAt, i, i2, a.width, a.height);
                } else {
                    boolean z2 = this.f5339n == 0;
                    C0638i iVar = z2 ? a.f5369b : a.f5368a;
                    if (iVar.m33617a(z2) == f5303C) {
                        C0635f fVar = iVar.f5420d;
                        int[] h = (z2 ? this.f5337l : this.f5338m).m33647h();
                        int b = (h[fVar.f5412b] - h[fVar.f5411a]) - m33705b(childAt, z2);
                        if (z2) {
                            m33722a(childAt, i, i2, b, a.height);
                        } else {
                            m33722a(childAt, i, i2, a.width, b);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    static int m33733a(int i, int i2) {
        return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2 + i), View.MeasureSpec.getMode(i));
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int i4;
        m33694i();
        m33696g();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int a = m33733a(i, -paddingLeft);
        int a2 = m33733a(i2, -paddingTop);
        m33729a(a, a2, true);
        if (this.f5339n == 0) {
            i4 = this.f5337l.m33663b(a);
            m33729a(a, a2, false);
            i3 = this.f5338m.m33663b(a2);
        } else {
            i3 = this.f5338m.m33663b(a2);
            m33729a(a, a2, false);
            i4 = this.f5337l.m33663b(a);
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i4 + paddingLeft, getSuggestedMinimumWidth()), i, 0), View.resolveSizeAndState(Math.max(i3 + paddingTop, getSuggestedMinimumHeight()), i2, 0));
    }

    /* renamed from: c */
    private int m33701c(View view, boolean z) {
        return z ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    /* renamed from: a */
    final int m33720a(View view, boolean z) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        return m33701c(view, z) + m33705b(view, z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        m33697f();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        GridLayout gridLayout = this;
        m33694i();
        int i5 = i3 - i;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        gridLayout.f5337l.m33656c((i5 - paddingLeft) - paddingRight);
        gridLayout.f5338m.m33656c(((i4 - i2) - paddingTop) - paddingBottom);
        int[] h = gridLayout.f5337l.m33647h();
        int[] h2 = gridLayout.f5338m.m33647h();
        int childCount = getChildCount();
        boolean z2 = false;
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = gridLayout.getChildAt(i6);
            if (childAt.getVisibility() == 8) {
                h = h;
                h2 = h2;
            } else {
                LayoutParams a = gridLayout.m33723a(childAt);
                C0638i iVar = a.f5369b;
                C0638i iVar2 = a.f5368a;
                C0635f fVar = iVar.f5420d;
                C0635f fVar2 = iVar2.f5420d;
                int i7 = h[fVar.f5411a];
                int i8 = h2[fVar2.f5411a];
                int i9 = h[fVar.f5412b] - i7;
                int i10 = h2[fVar2.f5412b] - i8;
                int c = gridLayout.m33701c(childAt, true);
                int c2 = gridLayout.m33701c(childAt, z2);
                AbstractC0629a a2 = iVar.m33617a(true);
                AbstractC0629a a3 = iVar2.m33617a(z2);
                C0634e a4 = gridLayout.f5337l.m33657c().m33623a(i6);
                C0634e a5 = gridLayout.f5338m.m33657c().m33623a(i6);
                h = h;
                int a6 = a2.mo33687a(childAt, i9 - a4.mo33627a(true));
                int a7 = a3.mo33687a(childAt, i10 - a5.mo33627a(true));
                int c3 = gridLayout.m33700c(childAt, true, true);
                int c4 = gridLayout.m33700c(childAt, false, true);
                int c5 = gridLayout.m33700c(childAt, true, false);
                int i11 = c3 + c5;
                int c6 = c4 + gridLayout.m33700c(childAt, false, false);
                int a8 = a4.mo33629a(this, childAt, a2, c + i11, true);
                h2 = h2;
                int a9 = a5.mo33629a(this, childAt, a3, c2 + c6, false);
                int b = a2.mo33684b(childAt, c, i9 - i11);
                int b2 = a3.mo33684b(childAt, c2, i10 - c6);
                int i12 = i7 + a6 + a8;
                int i13 = !m33699d() ? paddingLeft + c3 + i12 : (((i5 - b) - paddingRight) - c5) - i12;
                int i14 = paddingTop + i8 + a7 + a9 + c4;
                if (!(b == childAt.getMeasuredWidth() && b2 == childAt.getMeasuredHeight())) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(b, 1073741824), View.MeasureSpec.makeMeasureSpec(b2, 1073741824));
                }
                childAt.layout(i13, i14, b + i13, b2 + i14);
            }
            i6++;
            gridLayout = this;
            z2 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.gridlayout.widget.GridLayout$d */
    /* loaded from: classes.dex */
    public final class C0632d {

        /* renamed from: a */
        static final int f5373a = 0;

        /* renamed from: b */
        static final int f5374b = 1;

        /* renamed from: c */
        static final int f5375c = 2;

        /* renamed from: x */
        static final /* synthetic */ boolean f5376x = !GridLayout.class.desiredAssertionStatus();

        /* renamed from: d */
        public final boolean f5379d;

        /* renamed from: f */
        C0637h<C0638i, C0634e> f5381f;

        /* renamed from: h */
        C0637h<C0635f, C0636g> f5383h;

        /* renamed from: j */
        C0637h<C0635f, C0636g> f5385j;

        /* renamed from: l */
        public int[] f5387l;

        /* renamed from: n */
        public int[] f5389n;

        /* renamed from: p */
        public C0630b[] f5391p;

        /* renamed from: r */
        public int[] f5393r;

        /* renamed from: t */
        public boolean f5395t;

        /* renamed from: v */
        public int[] f5397v;

        /* renamed from: e */
        public int f5380e = Integer.MIN_VALUE;

        /* renamed from: z */
        private int f5400z = Integer.MIN_VALUE;

        /* renamed from: g */
        public boolean f5382g = false;

        /* renamed from: i */
        public boolean f5384i = false;

        /* renamed from: k */
        public boolean f5386k = false;

        /* renamed from: m */
        public boolean f5388m = false;

        /* renamed from: o */
        public boolean f5390o = false;

        /* renamed from: q */
        public boolean f5392q = false;

        /* renamed from: s */
        public boolean f5394s = false;

        /* renamed from: u */
        public boolean f5396u = false;

        /* renamed from: w */
        boolean f5398w = true;

        /* renamed from: A */
        private C0636g f5377A = new C0636g(0);

        /* renamed from: B */
        private C0636g f5378B = new C0636g(-100000);

        C0632d(boolean z) {
            this.f5379d = z;
        }

        /* renamed from: k */
        private int m33644k() {
            int childCount = GridLayout.this.getChildCount();
            int i = -1;
            for (int i2 = 0; i2 < childCount; i2++) {
                LayoutParams a = GridLayout.this.m33723a(GridLayout.this.getChildAt(i2));
                C0635f fVar = (this.f5379d ? a.f5369b : a.f5368a).f5420d;
                i = Math.max(Math.max(Math.max(i, fVar.f5411a), fVar.f5412b), fVar.m33626a());
            }
            if (i == -1) {
                return Integer.MIN_VALUE;
            }
            return i;
        }

        /* renamed from: l */
        private int m33643l() {
            if (this.f5400z == Integer.MIN_VALUE) {
                this.f5400z = Math.max(0, m33644k());
            }
            return this.f5400z;
        }

        /* renamed from: a */
        public int m33680a() {
            return Math.max(this.f5380e, m33643l());
        }

        /* renamed from: a */
        public void m33679a(int i) {
            if (i != Integer.MIN_VALUE && i < m33643l()) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.f5379d ? "column" : "row");
                sb.append("Count must be greater than or equal to the maximum of all grid indices ");
                sb.append("(and spans) defined in the LayoutParams of each child");
                GridLayout.m33712a(sb.toString());
            }
            this.f5380e = i;
        }

        /* renamed from: b */
        public boolean m33664b() {
            return this.f5398w;
        }

        /* renamed from: a */
        public void m33670a(boolean z) {
            this.f5398w = z;
            m33646i();
        }

        /* renamed from: m */
        private C0637h<C0638i, C0634e> m33642m() {
            C0631c a = C0631c.m33682a(C0638i.class, C0634e.class);
            int childCount = GridLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                LayoutParams a2 = GridLayout.this.m33723a(GridLayout.this.getChildAt(i));
                C0638i iVar = this.f5379d ? a2.f5369b : a2.f5368a;
                a.m33681a((C0631c) iVar, (C0638i) iVar.m33617a(this.f5379d).mo33685b());
            }
            return a.m33683a();
        }

        /* renamed from: n */
        private void m33641n() {
            for (C0634e eVar : this.f5381f.f5416c) {
                eVar.mo33631a();
            }
            int childCount = GridLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = GridLayout.this.getChildAt(i);
                LayoutParams a = GridLayout.this.m33723a(childAt);
                C0638i iVar = this.f5379d ? a.f5369b : a.f5368a;
                this.f5381f.m33623a(i).m33628a(GridLayout.this, childAt, iVar, this, GridLayout.this.m33720a(childAt, this.f5379d) + (iVar.f5422f == 0.0f ? 0 : m33648g()[i]));
            }
        }

        /* renamed from: c */
        public C0637h<C0638i, C0634e> m33657c() {
            if (this.f5381f == null) {
                this.f5381f = m33642m();
            }
            if (!this.f5382g) {
                m33641n();
                this.f5382g = true;
            }
            return this.f5381f;
        }

        /* renamed from: b */
        private C0637h<C0635f, C0636g> m33660b(boolean z) {
            C0631c a = C0631c.m33682a(C0635f.class, C0636g.class);
            C0638i[] iVarArr = m33657c().f5415b;
            int length = iVarArr.length;
            for (int i = 0; i < length; i++) {
                a.m33681a((C0631c) (z ? iVarArr[i].f5420d : iVarArr[i].f5420d.m33625b()), (C0635f) new C0636g());
            }
            return a.m33683a();
        }

        /* renamed from: a */
        private void m33676a(C0637h<C0635f, C0636g> hVar, boolean z) {
            for (C0636g gVar : hVar.f5416c) {
                gVar.m33624a();
            }
            C0634e[] eVarArr = m33657c().f5416c;
            for (int i = 0; i < eVarArr.length; i++) {
                int a = eVarArr[i].mo33627a(z);
                C0636g a2 = hVar.m33623a(i);
                int i2 = a2.f5413a;
                if (!z) {
                    a = -a;
                }
                a2.f5413a = Math.max(i2, a);
            }
        }

        /* renamed from: o */
        private C0637h<C0635f, C0636g> m33640o() {
            if (this.f5383h == null) {
                this.f5383h = m33660b(true);
            }
            if (!this.f5384i) {
                m33676a(this.f5383h, true);
                this.f5384i = true;
            }
            return this.f5383h;
        }

        /* renamed from: p */
        private C0637h<C0635f, C0636g> m33639p() {
            if (this.f5385j == null) {
                this.f5385j = m33660b(false);
            }
            if (!this.f5386k) {
                m33676a(this.f5385j, false);
                this.f5386k = true;
            }
            return this.f5385j;
        }

        /* renamed from: a */
        private void m33672a(List<C0630b> list, C0635f fVar, C0636g gVar, boolean z) {
            if (fVar.m33626a() != 0) {
                if (z) {
                    for (C0630b bVar : list) {
                        if (bVar.f5370a.equals(fVar)) {
                            return;
                        }
                    }
                }
                list.add(new C0630b(fVar, gVar));
            }
        }

        /* renamed from: a */
        private void m33673a(List<C0630b> list, C0635f fVar, C0636g gVar) {
            m33672a(list, fVar, gVar, true);
        }

        /* renamed from: a */
        C0630b[][] m33667a(C0630b[] bVarArr) {
            int a = m33680a() + 1;
            C0630b[][] bVarArr2 = new C0630b[a];
            int[] iArr = new int[a];
            for (C0630b bVar : bVarArr) {
                int i = bVar.f5370a.f5411a;
                iArr[i] = iArr[i] + 1;
            }
            for (int i2 = 0; i2 < iArr.length; i2++) {
                bVarArr2[i2] = new C0630b[iArr[i2]];
            }
            Arrays.fill(iArr, 0);
            for (C0630b bVar2 : bVarArr) {
                int i3 = bVar2.f5370a.f5411a;
                C0630b[] bVarArr3 = bVarArr2[i3];
                int i4 = iArr[i3];
                iArr[i3] = i4 + 1;
                bVarArr3[i4] = bVar2;
            }
            return bVarArr2;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [androidx.gridlayout.widget.GridLayout$d$1] */
        /* renamed from: b */
        private C0630b[] m33658b(final C0630b[] bVarArr) {
            return new Object() { // from class: androidx.gridlayout.widget.GridLayout.d.1

                /* renamed from: e */
                static final /* synthetic */ boolean f5401e = !GridLayout.class.desiredAssertionStatus();

                /* renamed from: a */
                C0630b[] f5402a;

                /* renamed from: b */
                int f5403b;

                /* renamed from: c */
                C0630b[][] f5404c;

                /* renamed from: d */
                int[] f5405d;

                {
                    C0630b[] bVarArr2 = bVarArr;
                    this.f5402a = new C0630b[bVarArr2.length];
                    this.f5403b = this.f5402a.length - 1;
                    this.f5404c = C0632d.this.m33667a(bVarArr2);
                    this.f5405d = new int[C0632d.this.m33680a() + 1];
                }

                /* renamed from: a */
                void m33632a(int i) {
                    C0630b[] bVarArr2;
                    int[] iArr = this.f5405d;
                    switch (iArr[i]) {
                        case 0:
                            iArr[i] = 1;
                            for (C0630b bVar : this.f5404c[i]) {
                                m33632a(bVar.f5370a.f5412b);
                                C0630b[] bVarArr3 = this.f5402a;
                                int i2 = this.f5403b;
                                this.f5403b = i2 - 1;
                                bVarArr3[i2] = bVar;
                            }
                            this.f5405d[i] = 2;
                            return;
                        case 1:
                            if (!f5401e) {
                                throw new AssertionError();
                            }
                            return;
                        default:
                            return;
                    }
                }

                /* renamed from: a */
                C0630b[] m33633a() {
                    int length = this.f5404c.length;
                    for (int i = 0; i < length; i++) {
                        m33632a(i);
                    }
                    if (f5401e || this.f5403b == -1) {
                        return this.f5402a;
                    }
                    throw new AssertionError();
                }
            }.m33633a();
        }

        /* renamed from: a */
        private C0630b[] m33674a(List<C0630b> list) {
            return m33658b((C0630b[]) list.toArray(new C0630b[list.size()]));
        }

        /* renamed from: a */
        private void m33671a(List<C0630b> list, C0637h<C0635f, C0636g> hVar) {
            for (int i = 0; i < hVar.f5415b.length; i++) {
                m33672a(list, hVar.f5415b[i], hVar.f5416c[i], false);
            }
        }

        /* renamed from: q */
        private C0630b[] m33638q() {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            m33671a(arrayList, m33640o());
            m33671a(arrayList2, m33639p());
            if (this.f5398w) {
                int i = 0;
                while (i < m33680a()) {
                    int i2 = i + 1;
                    m33673a(arrayList, new C0635f(i, i2), new C0636g(0));
                    i = i2;
                }
            }
            int a = m33680a();
            m33672a(arrayList, new C0635f(0, a), this.f5377A, false);
            m33672a(arrayList2, new C0635f(a, 0), this.f5378B, false);
            return (C0630b[]) GridLayout.m33709a(m33674a(arrayList), m33674a(arrayList2));
        }

        /* renamed from: r */
        private void m33637r() {
            m33640o();
            m33639p();
        }

        /* renamed from: d */
        public C0630b[] m33653d() {
            if (this.f5391p == null) {
                this.f5391p = m33638q();
            }
            if (!this.f5392q) {
                m33637r();
                this.f5392q = true;
            }
            return this.f5391p;
        }

        /* renamed from: a */
        private boolean m33668a(int[] iArr, C0630b bVar) {
            if (!bVar.f5372c) {
                return false;
            }
            C0635f fVar = bVar.f5370a;
            int i = fVar.f5411a;
            int i2 = fVar.f5412b;
            int i3 = iArr[i] + bVar.f5371b.f5413a;
            if (i3 <= iArr[i2]) {
                return false;
            }
            iArr[i2] = i3;
            return true;
        }

        /* renamed from: a */
        private void m33669a(int[] iArr) {
            Arrays.fill(iArr, 0);
        }

        /* renamed from: b */
        private String m33661b(List<C0630b> list) {
            StringBuilder sb;
            String str = this.f5379d ? "x" : "y";
            StringBuilder sb2 = new StringBuilder();
            boolean z = true;
            for (C0630b bVar : list) {
                if (z) {
                    z = false;
                } else {
                    sb2.append(", ");
                }
                int i = bVar.f5370a.f5411a;
                int i2 = bVar.f5370a.f5412b;
                int i3 = bVar.f5371b.f5413a;
                if (i < i2) {
                    sb = new StringBuilder();
                    sb.append(str);
                    sb.append(i2);
                    sb.append("-");
                    sb.append(str);
                    sb.append(i);
                    sb.append(">=");
                } else {
                    sb = new StringBuilder();
                    sb.append(str);
                    sb.append(i);
                    sb.append("-");
                    sb.append(str);
                    sb.append(i2);
                    sb.append("<=");
                    i3 = -i3;
                }
                sb.append(i3);
                sb2.append(sb.toString());
            }
            return sb2.toString();
        }

        /* renamed from: a */
        private void m33675a(String str, C0630b[] bVarArr, boolean[] zArr) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < bVarArr.length; i++) {
                C0630b bVar = bVarArr[i];
                if (zArr[i]) {
                    arrayList.add(bVar);
                }
                if (!bVar.f5372c) {
                    arrayList2.add(bVar);
                }
            }
            Printer printer = GridLayout.this.f5344s;
            printer.println(str + " constraints: " + m33661b(arrayList) + " are inconsistent; permanently removing: " + m33661b(arrayList2) + ". ");
        }

        /* renamed from: a */
        private boolean m33666a(C0630b[] bVarArr, int[] iArr) {
            return m33665a(bVarArr, iArr, true);
        }

        /* renamed from: a */
        private boolean m33665a(C0630b[] bVarArr, int[] iArr, boolean z) {
            String str = this.f5379d ? "horizontal" : "vertical";
            int a = m33680a() + 1;
            boolean[] zArr = null;
            for (int i = 0; i < bVarArr.length; i++) {
                m33669a(iArr);
                for (int i2 = 0; i2 < a; i2++) {
                    boolean z2 = false;
                    for (C0630b bVar : bVarArr) {
                        z2 |= m33668a(iArr, bVar);
                    }
                    if (!z2) {
                        if (zArr != null) {
                            m33675a(str, bVarArr, zArr);
                        }
                        return true;
                    }
                }
                if (!z) {
                    return false;
                }
                boolean[] zArr2 = new boolean[bVarArr.length];
                for (int i3 = 0; i3 < a; i3++) {
                    int length = bVarArr.length;
                    for (int i4 = 0; i4 < length; i4++) {
                        zArr2[i4] = zArr2[i4] | m33668a(iArr, bVarArr[i4]);
                    }
                }
                if (i == 0) {
                    zArr = zArr2;
                }
                int i5 = 0;
                while (true) {
                    if (i5 >= bVarArr.length) {
                        break;
                    }
                    if (zArr2[i5]) {
                        C0630b bVar2 = bVarArr[i5];
                        if (bVar2.f5370a.f5411a >= bVar2.f5370a.f5412b) {
                            bVar2.f5372c = false;
                            break;
                        }
                    }
                    i5++;
                }
            }
            return true;
        }

        /* renamed from: c */
        private void m33655c(boolean z) {
            int[] iArr = z ? this.f5387l : this.f5389n;
            int childCount = GridLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = GridLayout.this.getChildAt(i);
                if (childAt.getVisibility() != 8) {
                    LayoutParams a = GridLayout.this.m33723a(childAt);
                    C0635f fVar = (this.f5379d ? a.f5369b : a.f5368a).f5420d;
                    int i2 = z ? fVar.f5411a : fVar.f5412b;
                    iArr[i2] = Math.max(iArr[i2], GridLayout.this.m33719a(childAt, this.f5379d, z));
                }
            }
        }

        /* renamed from: e */
        public int[] m33651e() {
            if (this.f5387l == null) {
                this.f5387l = new int[m33680a() + 1];
            }
            if (!this.f5388m) {
                m33655c(true);
                this.f5388m = true;
            }
            return this.f5387l;
        }

        /* renamed from: f */
        public int[] m33649f() {
            if (this.f5389n == null) {
                this.f5389n = new int[m33680a() + 1];
            }
            if (!this.f5390o) {
                m33655c(false);
                this.f5390o = true;
            }
            return this.f5389n;
        }

        /* renamed from: b */
        private boolean m33659b(int[] iArr) {
            return m33666a(m33653d(), iArr);
        }

        /* renamed from: s */
        private boolean m33636s() {
            int childCount = GridLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = GridLayout.this.getChildAt(i);
                if (childAt.getVisibility() != 8) {
                    LayoutParams a = GridLayout.this.m33723a(childAt);
                    if ((this.f5379d ? a.f5369b : a.f5368a).f5422f != 0.0f) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* renamed from: t */
        private boolean m33635t() {
            if (!this.f5396u) {
                this.f5395t = m33636s();
                this.f5396u = true;
            }
            return this.f5395t;
        }

        /* renamed from: g */
        public int[] m33648g() {
            if (this.f5397v == null) {
                this.f5397v = new int[GridLayout.this.getChildCount()];
            }
            return this.f5397v;
        }

        /* renamed from: a */
        private void m33678a(int i, float f) {
            Arrays.fill(this.f5397v, 0);
            int childCount = GridLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = GridLayout.this.getChildAt(i2);
                if (childAt.getVisibility() != 8) {
                    LayoutParams a = GridLayout.this.m33723a(childAt);
                    float f2 = (this.f5379d ? a.f5369b : a.f5368a).f5422f;
                    if (f2 != 0.0f) {
                        int round = Math.round((i * f2) / f);
                        this.f5397v[i2] = round;
                        i -= round;
                        f -= f2;
                    }
                }
            }
        }

        /* renamed from: c */
        private void m33654c(int[] iArr) {
            Arrays.fill(m33648g(), 0);
            m33659b(iArr);
            int childCount = (this.f5377A.f5413a * GridLayout.this.getChildCount()) + 1;
            if (childCount >= 2) {
                float u = m33634u();
                int i = -1;
                int i2 = childCount;
                int i3 = 0;
                boolean z = true;
                while (i3 < i2) {
                    int i4 = (int) ((i3 + i2) / 2);
                    m33645j();
                    m33678a(i4, u);
                    z = m33665a(m33653d(), iArr, false);
                    if (z) {
                        i3 = i4 + 1;
                        i = i4;
                    } else {
                        i2 = i4;
                    }
                }
                if (i > 0 && !z) {
                    m33645j();
                    m33678a(i, u);
                    m33659b(iArr);
                }
            }
        }

        /* renamed from: u */
        private float m33634u() {
            int childCount = GridLayout.this.getChildCount();
            float f = 0.0f;
            for (int i = 0; i < childCount; i++) {
                View childAt = GridLayout.this.getChildAt(i);
                if (childAt.getVisibility() != 8) {
                    LayoutParams a = GridLayout.this.m33723a(childAt);
                    f += (this.f5379d ? a.f5369b : a.f5368a).f5422f;
                }
            }
            return f;
        }

        /* renamed from: d */
        private void m33652d(int[] iArr) {
            if (!m33635t()) {
                m33659b(iArr);
            } else {
                m33654c(iArr);
            }
            if (!this.f5398w) {
                int i = iArr[0];
                int length = iArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    iArr[i2] = iArr[i2] - i;
                }
            }
        }

        /* renamed from: h */
        public int[] m33647h() {
            if (this.f5393r == null) {
                this.f5393r = new int[m33680a() + 1];
            }
            if (!this.f5394s) {
                m33652d(this.f5393r);
                this.f5394s = true;
            }
            return this.f5393r;
        }

        /* renamed from: e */
        private int m33650e(int[] iArr) {
            return iArr[m33680a()];
        }

        /* renamed from: a */
        private void m33677a(int i, int i2) {
            this.f5377A.f5413a = i;
            this.f5378B.f5413a = -i2;
            this.f5394s = false;
        }

        /* renamed from: b */
        private int m33662b(int i, int i2) {
            m33677a(i, i2);
            return m33650e(m33647h());
        }

        /* renamed from: b */
        public int m33663b(int i) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode == Integer.MIN_VALUE) {
                return m33662b(0, size);
            }
            if (mode == 0) {
                return m33662b(0, 100000);
            }
            if (mode == 1073741824) {
                return m33662b(size, size);
            }
            if (f5376x) {
                return 0;
            }
            throw new AssertionError();
        }

        /* renamed from: c */
        public void m33656c(int i) {
            m33677a(i, i);
            m33647h();
        }

        /* renamed from: i */
        public void m33646i() {
            this.f5400z = Integer.MIN_VALUE;
            this.f5381f = null;
            this.f5383h = null;
            this.f5385j = null;
            this.f5387l = null;
            this.f5389n = null;
            this.f5391p = null;
            this.f5393r = null;
            this.f5397v = null;
            this.f5396u = false;
            m33645j();
        }

        /* renamed from: j */
        public void m33645j() {
            this.f5382g = false;
            this.f5384i = false;
            this.f5386k = false;
            this.f5388m = false;
            this.f5390o = false;
            this.f5392q = false;
            this.f5394s = false;
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: c */
        private static final int f5349c = -2;

        /* renamed from: d */
        private static final int f5350d = -2;

        /* renamed from: e */
        private static final int f5351e = Integer.MIN_VALUE;

        /* renamed from: f */
        private static final int f5352f = Integer.MIN_VALUE;

        /* renamed from: g */
        private static final int f5353g = Integer.MIN_VALUE;

        /* renamed from: h */
        private static final C0635f f5354h = new C0635f(Integer.MIN_VALUE, -2147483647);

        /* renamed from: i */
        private static final int f5355i = f5354h.m33626a();

        /* renamed from: j */
        private static final int f5356j = C0616R.styleable.GridLayout_Layout_android_layout_margin;

        /* renamed from: k */
        private static final int f5357k = C0616R.styleable.GridLayout_Layout_android_layout_marginLeft;

        /* renamed from: l */
        private static final int f5358l = C0616R.styleable.GridLayout_Layout_android_layout_marginTop;

        /* renamed from: m */
        private static final int f5359m = C0616R.styleable.GridLayout_Layout_android_layout_marginRight;

        /* renamed from: n */
        private static final int f5360n = C0616R.styleable.GridLayout_Layout_android_layout_marginBottom;

        /* renamed from: o */
        private static final int f5361o = C0616R.styleable.GridLayout_Layout_layout_column;

        /* renamed from: p */
        private static final int f5362p = C0616R.styleable.GridLayout_Layout_layout_columnSpan;

        /* renamed from: q */
        private static final int f5363q = C0616R.styleable.GridLayout_Layout_layout_columnWeight;

        /* renamed from: r */
        private static final int f5364r = C0616R.styleable.GridLayout_Layout_layout_row;

        /* renamed from: s */
        private static final int f5365s = C0616R.styleable.GridLayout_Layout_layout_rowSpan;

        /* renamed from: t */
        private static final int f5366t = C0616R.styleable.GridLayout_Layout_layout_rowWeight;

        /* renamed from: u */
        private static final int f5367u = C0616R.styleable.GridLayout_Layout_layout_gravity;

        /* renamed from: a */
        public C0638i f5368a;

        /* renamed from: b */
        public C0638i f5369b;

        private LayoutParams(int i, int i2, int i3, int i4, int i5, int i6, C0638i iVar, C0638i iVar2) {
            super(i, i2);
            this.f5368a = C0638i.f5417a;
            this.f5369b = C0638i.f5417a;
            setMargins(i3, i4, i5, i6);
            this.f5368a = iVar;
            this.f5369b = iVar2;
        }

        public LayoutParams(C0638i iVar, C0638i iVar2) {
            this(-2, -2, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, iVar, iVar2);
        }

        public LayoutParams() {
            this(C0638i.f5417a, C0638i.f5417a);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5368a = C0638i.f5417a;
            this.f5369b = C0638i.f5417a;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5368a = C0638i.f5417a;
            this.f5369b = C0638i.f5417a;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f5368a = C0638i.f5417a;
            this.f5369b = C0638i.f5417a;
            this.f5368a = layoutParams.f5368a;
            this.f5369b = layoutParams.f5369b;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5368a = C0638i.f5417a;
            this.f5369b = C0638i.f5417a;
            m33692a(context, attributeSet);
            m33690b(context, attributeSet);
        }

        /* renamed from: a */
        private void m33692a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0616R.styleable.GridLayout_Layout);
            try {
                int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(f5356j, Integer.MIN_VALUE);
                this.leftMargin = obtainStyledAttributes.getDimensionPixelSize(f5357k, dimensionPixelSize);
                this.topMargin = obtainStyledAttributes.getDimensionPixelSize(f5358l, dimensionPixelSize);
                this.rightMargin = obtainStyledAttributes.getDimensionPixelSize(f5359m, dimensionPixelSize);
                this.bottomMargin = obtainStyledAttributes.getDimensionPixelSize(f5360n, dimensionPixelSize);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }

        /* renamed from: b */
        private void m33690b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0616R.styleable.GridLayout_Layout);
            try {
                int i = obtainStyledAttributes.getInt(f5367u, 0);
                this.f5369b = GridLayout.m33730a(obtainStyledAttributes.getInt(f5361o, Integer.MIN_VALUE), obtainStyledAttributes.getInt(f5362p, f5355i), GridLayout.m33726a(i, true), obtainStyledAttributes.getFloat(f5363q, 0.0f));
                this.f5368a = GridLayout.m33730a(obtainStyledAttributes.getInt(f5364r, Integer.MIN_VALUE), obtainStyledAttributes.getInt(f5365s, f5355i), GridLayout.m33726a(i, false), obtainStyledAttributes.getFloat(f5366t, 0.0f));
            } finally {
                obtainStyledAttributes.recycle();
            }
        }

        /* renamed from: a */
        public void m33693a(int i) {
            this.f5368a = this.f5368a.m33619a(GridLayout.m33726a(i, false));
            this.f5369b = this.f5369b.m33619a(GridLayout.m33726a(i, true));
        }

        @Override // android.view.ViewGroup.LayoutParams
        protected void setBaseAttributes(TypedArray typedArray, int i, int i2) {
            this.width = typedArray.getLayoutDimension(i, -2);
            this.height = typedArray.getLayoutDimension(i2, -2);
        }

        /* renamed from: a */
        final void m33691a(C0635f fVar) {
            this.f5368a = this.f5368a.m33618a(fVar);
        }

        /* renamed from: b */
        final void m33689b(C0635f fVar) {
            this.f5369b = this.f5369b.m33618a(fVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            LayoutParams layoutParams = (LayoutParams) obj;
            return this.f5369b.equals(layoutParams.f5369b) && this.f5368a.equals(layoutParams.f5368a);
        }

        public int hashCode() {
            return (this.f5368a.hashCode() * 31) + this.f5369b.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.gridlayout.widget.GridLayout$b */
    /* loaded from: classes.dex */
    public static final class C0630b {

        /* renamed from: a */
        public final C0635f f5370a;

        /* renamed from: b */
        public final C0636g f5371b;

        /* renamed from: c */
        public boolean f5372c = true;

        public C0630b(C0635f fVar, C0636g gVar) {
            this.f5370a = fVar;
            this.f5371b = gVar;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f5370a);
            sb.append(" ");
            sb.append(!this.f5372c ? "+>" : "->");
            sb.append(" ");
            sb.append(this.f5371b);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.gridlayout.widget.GridLayout$g */
    /* loaded from: classes.dex */
    public static final class C0636g {

        /* renamed from: a */
        public int f5413a;

        public C0636g() {
            m33624a();
        }

        public C0636g(int i) {
            this.f5413a = i;
        }

        /* renamed from: a */
        public void m33624a() {
            this.f5413a = Integer.MIN_VALUE;
        }

        public String toString() {
            return Integer.toString(this.f5413a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.gridlayout.widget.GridLayout$c */
    /* loaded from: classes.dex */
    public static final class C0631c<K, V> extends ArrayList<Pair<K, V>> {
        private final Class<K> keyType;
        private final Class<V> valueType;

        private C0631c(Class<K> cls, Class<V> cls2) {
            this.keyType = cls;
            this.valueType = cls2;
        }

        /* renamed from: a */
        public static <K, V> C0631c<K, V> m33682a(Class<K> cls, Class<V> cls2) {
            return new C0631c<>(cls, cls2);
        }

        /* renamed from: a */
        public void m33681a(K k, V v) {
            add(Pair.create(k, v));
        }

        /* renamed from: a */
        public C0637h<K, V> m33683a() {
            int size = size();
            Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.keyType, size);
            Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) this.valueType, size);
            for (int i = 0; i < size; i++) {
                objArr[i] = get(i).first;
                objArr2[i] = get(i).second;
            }
            return new C0637h<>(objArr, objArr2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.gridlayout.widget.GridLayout$h */
    /* loaded from: classes.dex */
    public static final class C0637h<K, V> {

        /* renamed from: a */
        public final int[] f5414a;

        /* renamed from: b */
        public final K[] f5415b;

        /* renamed from: c */
        public final V[] f5416c;

        C0637h(K[] kArr, V[] vArr) {
            this.f5414a = m33622a(kArr);
            this.f5415b = (K[]) m33621a(kArr, this.f5414a);
            this.f5416c = (V[]) m33621a(vArr, this.f5414a);
        }

        /* renamed from: a */
        public V m33623a(int i) {
            return this.f5416c[this.f5414a[i]];
        }

        /* renamed from: a */
        private static <K> int[] m33622a(K[] kArr) {
            int length = kArr.length;
            int[] iArr = new int[length];
            HashMap hashMap = new HashMap();
            for (int i = 0; i < length; i++) {
                K k = kArr[i];
                Integer num = (Integer) hashMap.get(k);
                if (num == null) {
                    num = Integer.valueOf(hashMap.size());
                    hashMap.put(k, num);
                }
                iArr[i] = num.intValue();
            }
            return iArr;
        }

        /* renamed from: a */
        private static <K> K[] m33621a(K[] kArr, int[] iArr) {
            int length = kArr.length;
            K[] kArr2 = (K[]) ((Object[]) Array.newInstance(kArr.getClass().getComponentType(), GridLayout.m33711a(iArr, -1) + 1));
            for (int i = 0; i < length; i++) {
                kArr2[iArr[i]] = kArr[i];
            }
            return kArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.gridlayout.widget.GridLayout$e */
    /* loaded from: classes.dex */
    public static class C0634e {

        /* renamed from: b */
        public int f5408b;

        /* renamed from: c */
        public int f5409c;

        /* renamed from: d */
        public int f5410d;

        C0634e() {
            mo33631a();
        }

        /* renamed from: a */
        protected void mo33631a() {
            this.f5408b = Integer.MIN_VALUE;
            this.f5409c = Integer.MIN_VALUE;
            this.f5410d = 2;
        }

        /* renamed from: a */
        protected void mo33630a(int i, int i2) {
            this.f5408b = Math.max(this.f5408b, i);
            this.f5409c = Math.max(this.f5409c, i2);
        }

        /* renamed from: a */
        protected int mo33627a(boolean z) {
            if (z || !GridLayout.m33707b(this.f5410d)) {
                return this.f5408b + this.f5409c;
            }
            return 100000;
        }

        /* renamed from: a */
        protected int mo33629a(GridLayout gridLayout, View view, AbstractC0629a aVar, int i, boolean z) {
            return this.f5408b - aVar.mo33686a(view, i, ViewGroupCompat.m34854a(gridLayout));
        }

        /* renamed from: a */
        protected final void m33628a(GridLayout gridLayout, View view, C0638i iVar, C0632d dVar, int i) {
            this.f5410d &= iVar.m33620a();
            int a = iVar.m33617a(dVar.f5379d).mo33686a(view, i, ViewGroupCompat.m34854a(gridLayout));
            mo33630a(a, i - a);
        }

        public String toString() {
            return "Bounds{before=" + this.f5408b + ", after=" + this.f5409c + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.gridlayout.widget.GridLayout$f */
    /* loaded from: classes.dex */
    public static final class C0635f {

        /* renamed from: a */
        public final int f5411a;

        /* renamed from: b */
        public final int f5412b;

        public C0635f(int i, int i2) {
            this.f5411a = i;
            this.f5412b = i2;
        }

        /* renamed from: a */
        int m33626a() {
            return this.f5412b - this.f5411a;
        }

        /* renamed from: b */
        C0635f m33625b() {
            return new C0635f(this.f5412b, this.f5411a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0635f fVar = (C0635f) obj;
            return this.f5412b == fVar.f5412b && this.f5411a == fVar.f5411a;
        }

        public int hashCode() {
            return (this.f5411a * 31) + this.f5412b;
        }

        public String toString() {
            return "[" + this.f5411a + ", " + this.f5412b + "]";
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$i */
    /* loaded from: classes.dex */
    public static class C0638i {

        /* renamed from: a */
        static final C0638i f5417a = GridLayout.m33735a(Integer.MIN_VALUE);

        /* renamed from: b */
        static final float f5418b = 0.0f;

        /* renamed from: c */
        final boolean f5419c;

        /* renamed from: d */
        final C0635f f5420d;

        /* renamed from: e */
        final AbstractC0629a f5421e;

        /* renamed from: f */
        final float f5422f;

        private C0638i(boolean z, C0635f fVar, AbstractC0629a aVar, float f) {
            this.f5419c = z;
            this.f5420d = fVar;
            this.f5421e = aVar;
            this.f5422f = f;
        }

        C0638i(boolean z, int i, int i2, AbstractC0629a aVar, float f) {
            this(z, new C0635f(i, i2 + i), aVar, f);
        }

        /* renamed from: a */
        public AbstractC0629a m33617a(boolean z) {
            if (this.f5421e != GridLayout.f5330t) {
                return this.f5421e;
            }
            if (this.f5422f == 0.0f) {
                return z ? GridLayout.f5333w : GridLayout.f5302B;
            }
            return GridLayout.f5303C;
        }

        /* renamed from: a */
        final C0638i m33618a(C0635f fVar) {
            return new C0638i(this.f5419c, fVar, this.f5421e, this.f5422f);
        }

        /* renamed from: a */
        final C0638i m33619a(AbstractC0629a aVar) {
            return new C0638i(this.f5419c, this.f5420d, aVar, this.f5422f);
        }

        /* renamed from: a */
        final int m33620a() {
            return (this.f5421e == GridLayout.f5330t && this.f5422f == 0.0f) ? 0 : 2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0638i iVar = (C0638i) obj;
            return this.f5421e.equals(iVar.f5421e) && this.f5420d.equals(iVar.f5420d);
        }

        public int hashCode() {
            return (this.f5420d.hashCode() * 31) + this.f5421e.hashCode();
        }
    }

    /* renamed from: a */
    public static C0638i m33730a(int i, int i2, AbstractC0629a aVar, float f) {
        return new C0638i(i != Integer.MIN_VALUE, i, i2, aVar, f);
    }

    /* renamed from: a */
    public static C0638i m33727a(int i, AbstractC0629a aVar, float f) {
        return m33730a(i, 1, aVar, f);
    }

    /* renamed from: a */
    public static C0638i m33732a(int i, int i2, float f) {
        return m33730a(i, i2, f5330t, f);
    }

    /* renamed from: a */
    public static C0638i m33734a(int i, float f) {
        return m33732a(i, 1, f);
    }

    /* renamed from: a */
    public static C0638i m33731a(int i, int i2, AbstractC0629a aVar) {
        return m33730a(i, i2, aVar, 0.0f);
    }

    /* renamed from: a */
    public static C0638i m33728a(int i, AbstractC0629a aVar) {
        return m33731a(i, 1, aVar);
    }

    /* renamed from: b */
    public static C0638i m33706b(int i, int i2) {
        return m33731a(i, i2, f5330t);
    }

    /* renamed from: a */
    public static C0638i m33735a(int i) {
        return m33706b(i, 1);
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0629a {
        /* renamed from: a */
        abstract int mo33687a(View view, int i);

        /* renamed from: a */
        abstract int mo33686a(View view, int i, int i2);

        /* renamed from: a */
        abstract String mo33688a();

        /* renamed from: b */
        int mo33684b(View view, int i, int i2) {
            return i;
        }

        AbstractC0629a() {
        }

        /* renamed from: b */
        C0634e mo33685b() {
            return new C0634e();
        }

        public String toString() {
            return "Alignment:" + mo33688a();
        }
    }

    /* renamed from: a */
    private static AbstractC0629a m33714a(final AbstractC0629a aVar, final AbstractC0629a aVar2) {
        return new AbstractC0629a() { // from class: androidx.gridlayout.widget.GridLayout.5
            @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
            /* renamed from: a */
            int mo33687a(View view, int i) {
                boolean z = true;
                if (ViewCompat.m35191p(view) != 1) {
                    z = false;
                }
                return (!z ? AbstractC0629a.this : aVar2).mo33687a(view, i);
            }

            @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
            /* renamed from: a */
            public int mo33686a(View view, int i, int i2) {
                boolean z = true;
                if (ViewCompat.m35191p(view) != 1) {
                    z = false;
                }
                return (!z ? AbstractC0629a.this : aVar2).mo33686a(view, i, i2);
            }

            @Override // androidx.gridlayout.widget.GridLayout.AbstractC0629a
            /* renamed from: a */
            String mo33688a() {
                return "SWITCHING[L:" + AbstractC0629a.this.mo33688a() + ", R:" + aVar2.mo33688a() + "]";
            }
        };
    }
}
