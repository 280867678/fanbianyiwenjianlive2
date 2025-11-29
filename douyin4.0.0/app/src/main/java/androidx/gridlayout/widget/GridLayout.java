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
import androidx.gridlayout.C0751R;
import androidx.legacy.widget.Space;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class GridLayout extends ViewGroup {

    /* renamed from: D */
    static final int f6751D = 0;

    /* renamed from: E */
    static final int f6752E = 2;

    /* renamed from: F */
    private static final int f6753F = 0;

    /* renamed from: G */
    private static final int f6754G = Integer.MIN_VALUE;

    /* renamed from: H */
    private static final boolean f6755H = false;

    /* renamed from: I */
    private static final int f6756I = 1;

    /* renamed from: a */
    public static final int f6766a = 0;

    /* renamed from: b */
    public static final int f6767b = 1;

    /* renamed from: c */
    public static final int f6768c = Integer.MIN_VALUE;

    /* renamed from: d */
    public static final int f6769d = 0;

    /* renamed from: e */
    public static final int f6770e = 1;

    /* renamed from: f */
    static final int f6771f = 100000;

    /* renamed from: g */
    static final int f6772g = 0;

    /* renamed from: h */
    static final int f6773h = 0;

    /* renamed from: k */
    static final boolean f6776k = true;

    /* renamed from: u */
    public static final AbstractC0764a f6778u;

    /* renamed from: v */
    public static final AbstractC0764a f6779v;

    /* renamed from: w */
    public static final AbstractC0764a f6780w;

    /* renamed from: x */
    public static final AbstractC0764a f6781x;

    /* renamed from: y */
    public static final AbstractC0764a f6782y;

    /* renamed from: z */
    public static final AbstractC0764a f6783z;

    /* renamed from: l */
    final C0767d f6784l;

    /* renamed from: m */
    final C0767d f6785m;

    /* renamed from: n */
    int f6786n;

    /* renamed from: o */
    boolean f6787o;

    /* renamed from: p */
    int f6788p;

    /* renamed from: q */
    int f6789q;

    /* renamed from: r */
    int f6790r;

    /* renamed from: s */
    Printer f6791s;

    /* renamed from: i */
    static final Printer f6774i = new LogPrinter(3, GridLayout.class.getName());

    /* renamed from: j */
    static final Printer f6775j = new Printer() { // from class: androidx.gridlayout.widget.GridLayout.1
        @Override // android.util.Printer
        public void println(String str) {
        }
    };

    /* renamed from: J */
    private static final int f6757J = C0751R.styleable.GridLayout_orientation;

    /* renamed from: K */
    private static final int f6758K = C0751R.styleable.GridLayout_rowCount;

    /* renamed from: L */
    private static final int f6759L = C0751R.styleable.GridLayout_columnCount;

    /* renamed from: M */
    private static final int f6760M = C0751R.styleable.GridLayout_useDefaultMargins;

    /* renamed from: N */
    private static final int f6761N = C0751R.styleable.GridLayout_alignmentMode;

    /* renamed from: O */
    private static final int f6762O = C0751R.styleable.GridLayout_rowOrderPreserved;

    /* renamed from: P */
    private static final int f6763P = C0751R.styleable.GridLayout_columnOrderPreserved;

    /* renamed from: t */
    static final AbstractC0764a f6777t = new AbstractC0764a() { // from class: androidx.gridlayout.widget.GridLayout.2
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        int mo37365a(View view, int i) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        public int mo37364a(View view, int i, int i2) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        String mo37366a() {
            return "UNDEFINED";
        }
    };

    /* renamed from: Q */
    private static final AbstractC0764a f6764Q = new AbstractC0764a() { // from class: androidx.gridlayout.widget.GridLayout.3
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        int mo37365a(View view, int i) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        public int mo37364a(View view, int i, int i2) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        String mo37366a() {
            return "LEADING";
        }
    };

    /* renamed from: R */
    private static final AbstractC0764a f6765R = new AbstractC0764a() { // from class: androidx.gridlayout.widget.GridLayout.4
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        int mo37365a(View view, int i) {
            return i;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        public int mo37364a(View view, int i, int i2) {
            return i;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        String mo37366a() {
            return "TRAILING";
        }
    };

    /* renamed from: A */
    public static final AbstractC0764a f6748A = new AbstractC0764a() { // from class: androidx.gridlayout.widget.GridLayout.6
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        int mo37365a(View view, int i) {
            return i >> 1;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        public int mo37364a(View view, int i, int i2) {
            return i >> 1;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        String mo37366a() {
            return "CENTER";
        }
    };

    /* renamed from: B */
    public static final AbstractC0764a f6749B = new AbstractC0764a() { // from class: androidx.gridlayout.widget.GridLayout.7
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        int mo37365a(View view, int i) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        String mo37366a() {
            return "BASELINE";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        public int mo37364a(View view, int i, int i2) {
            if (view.getVisibility() == 8) {
                return 0;
            }
            int baseline = view.getBaseline();
            if (baseline == -1) {
                return Integer.MIN_VALUE;
            }
            return baseline;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: b */
        public C0769e mo37363b() {
            return new C0769e() { // from class: androidx.gridlayout.widget.GridLayout.7.1

                /* renamed from: e */
                private int f6795e;

                @Override // androidx.gridlayout.widget.GridLayout.C0769e
                /* renamed from: a */
                protected void mo37309a() {
                    super.mo37309a();
                    this.f6795e = Integer.MIN_VALUE;
                }

                @Override // androidx.gridlayout.widget.GridLayout.C0769e
                /* renamed from: a */
                protected void mo37308a(int i, int i2) {
                    super.mo37308a(i, i2);
                    this.f6795e = Math.max(this.f6795e, i + i2);
                }

                @Override // androidx.gridlayout.widget.GridLayout.C0769e
                /* renamed from: a */
                protected int mo37305a(boolean z) {
                    return Math.max(super.mo37305a(z), this.f6795e);
                }

                @Override // androidx.gridlayout.widget.GridLayout.C0769e
                /* renamed from: a */
                protected int mo37307a(GridLayout gridLayout, View view, AbstractC0764a aVar, int i, boolean z) {
                    return Math.max(0, super.mo37307a(gridLayout, view, aVar, i, z));
                }
            };
        }
    };

    /* renamed from: C */
    public static final AbstractC0764a f6750C = new AbstractC0764a() { // from class: androidx.gridlayout.widget.GridLayout.8
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        int mo37365a(View view, int i) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        public int mo37364a(View view, int i, int i2) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: a */
        String mo37366a() {
            return "FILL";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
        /* renamed from: b */
        public int mo37362b(View view, int i, int i2) {
            return i2;
        }
    };

    /* renamed from: b */
    static boolean m37385b(int i) {
        return (i & 2) != 0;
    }

    static {
        AbstractC0764a aVar = f6764Q;
        f6778u = aVar;
        AbstractC0764a aVar2 = f6765R;
        f6779v = aVar2;
        f6780w = aVar;
        f6781x = aVar2;
        f6782y = m37392a(f6780w, f6781x);
        f6783z = m37392a(f6781x, f6780w);
    }

    public GridLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6784l = new C0767d(true);
        this.f6785m = new C0767d(false);
        this.f6786n = 0;
        this.f6787o = false;
        this.f6788p = 1;
        this.f6790r = 0;
        this.f6791s = f6774i;
        this.f6789q = context.getResources().getDimensionPixelOffset(C0751R.dimen.default_gap);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0751R.styleable.GridLayout);
        try {
            setRowCount(obtainStyledAttributes.getInt(f6758K, Integer.MIN_VALUE));
            setColumnCount(obtainStyledAttributes.getInt(f6759L, Integer.MIN_VALUE));
            setOrientation(obtainStyledAttributes.getInt(f6757J, 0));
            setUseDefaultMargins(obtainStyledAttributes.getBoolean(f6760M, false));
            setAlignmentMode(obtainStyledAttributes.getInt(f6761N, 1));
            setRowOrderPreserved(obtainStyledAttributes.getBoolean(f6762O, true));
            setColumnOrderPreserved(obtainStyledAttributes.getBoolean(f6763P, true));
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
        return this.f6786n;
    }

    public void setOrientation(int i) {
        if (this.f6786n != i) {
            this.f6786n = i;
            m37375f();
            requestLayout();
        }
    }

    public int getRowCount() {
        return this.f6785m.m37358a();
    }

    public void setRowCount(int i) {
        this.f6785m.m37357a(i);
        m37375f();
        requestLayout();
    }

    public int getColumnCount() {
        return this.f6784l.m37358a();
    }

    public void setColumnCount(int i) {
        this.f6784l.m37357a(i);
        m37375f();
        requestLayout();
    }

    public boolean getUseDefaultMargins() {
        return this.f6787o;
    }

    public void setUseDefaultMargins(boolean z) {
        this.f6787o = z;
        requestLayout();
    }

    public int getAlignmentMode() {
        return this.f6788p;
    }

    public void setAlignmentMode(int i) {
        this.f6788p = i;
        requestLayout();
    }

    /* renamed from: a */
    public boolean m37414a() {
        return this.f6785m.m37342b();
    }

    public void setRowOrderPreserved(boolean z) {
        this.f6785m.m37348a(z);
        m37375f();
        requestLayout();
    }

    /* renamed from: b */
    public boolean m37386b() {
        return this.f6784l.m37342b();
    }

    public void setColumnOrderPreserved(boolean z) {
        this.f6784l.m37348a(z);
        m37375f();
        requestLayout();
    }

    public Printer getPrinter() {
        return this.f6791s;
    }

    public void setPrinter(Printer printer) {
        if (printer == null) {
            printer = f6775j;
        }
        this.f6791s = printer;
    }

    /* renamed from: a */
    static int m37389a(int[] iArr, int i) {
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        return i;
    }

    /* renamed from: a */
    static <T> T[] m37387a(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), tArr.length + tArr2.length));
        System.arraycopy(tArr, 0, tArr3, 0, tArr.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    /* renamed from: a */
    static AbstractC0764a m37404a(int i, boolean z) {
        int i2 = (i & (z ? 7 : 112)) >> (z ? 0 : 4);
        if (i2 == 1) {
            return f6748A;
        }
        if (i2 == 3) {
            return z ? f6782y : f6778u;
        }
        if (i2 == 5) {
            return z ? f6783z : f6779v;
        }
        if (i2 == 7) {
            return f6750C;
        }
        if (i2 == 8388611) {
            return f6780w;
        }
        if (i2 != 8388613) {
            return f6777t;
        }
        return f6781x;
    }

    /* renamed from: b */
    private int m37382b(View view, boolean z, boolean z2) {
        if (view.getClass() == Space.class || view.getClass() == android.widget.Space.class) {
            return 0;
        }
        return this.f6789q / 2;
    }

    /* renamed from: a */
    private int m37396a(View view, boolean z, boolean z2, boolean z3) {
        return m37382b(view, z2, z3);
    }

    /* renamed from: a */
    private int m37399a(View view, LayoutParams layoutParams, boolean z, boolean z2) {
        boolean z3 = false;
        if (!this.f6787o) {
            return 0;
        }
        C0773i iVar = z ? layoutParams.f6816b : layoutParams.f6815a;
        C0767d dVar = z ? this.f6784l : this.f6785m;
        C0770f fVar = iVar.f6867d;
        if (!((!z || !m37377d()) ? z2 : !z2) ? fVar.f6859b == dVar.m37358a() : fVar.f6858a == 0) {
            z3 = true;
        }
        return m37396a(view, z3, z, z2);
    }

    /* renamed from: a */
    int m37397a(View view, boolean z, boolean z2) {
        int i;
        LayoutParams a = m37401a(view);
        if (z) {
            i = z2 ? a.leftMargin : a.rightMargin;
        } else {
            i = z2 ? a.topMargin : a.bottomMargin;
        }
        return i == Integer.MIN_VALUE ? m37399a(view, a, z, z2) : i;
    }

    /* renamed from: d */
    private boolean m37377d() {
        return ViewCompat.m38953p(this) == 1;
    }

    /* renamed from: c */
    private int m37378c(View view, boolean z, boolean z2) {
        if (this.f6788p == 1) {
            return m37397a(view, z, z2);
        }
        C0767d dVar = z ? this.f6784l : this.f6785m;
        int[] e = z2 ? dVar.m37329e() : dVar.m37327f();
        LayoutParams a = m37401a(view);
        C0773i iVar = z ? a.f6816b : a.f6815a;
        return e[z2 ? iVar.f6867d.f6858a : iVar.f6867d.f6859b];
    }

    /* renamed from: b */
    private int m37383b(View view, boolean z) {
        return m37378c(view, z, true) + m37378c(view, z, false);
    }

    /* renamed from: a */
    private static boolean m37388a(int[] iArr, int i, int i2, int i3) {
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
    private static void m37381b(int[] iArr, int i, int i2, int i3) {
        int length = iArr.length;
        Arrays.fill(iArr, Math.min(i, length), Math.min(i2, length), i3);
    }

    /* renamed from: a */
    private static void m37394a(LayoutParams layoutParams, int i, int i2, int i3, int i4) {
        layoutParams.m37369a(new C0770f(i, i2 + i));
        layoutParams.m37367b(new C0770f(i3, i4 + i3));
    }

    /* renamed from: a */
    private static int m37391a(C0770f fVar, boolean z, int i) {
        int a = fVar.m37304a();
        if (i == 0) {
            return a;
        }
        return Math.min(a, i - (z ? Math.min(fVar.f6858a, i) : 0));
    }

    /* renamed from: e */
    private void m37376e() {
        boolean z = this.f6786n == 0;
        C0767d dVar = z ? this.f6784l : this.f6785m;
        int i = dVar.f6827e != Integer.MIN_VALUE ? dVar.f6827e : 0;
        int[] iArr = new int[i];
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i4).getLayoutParams();
            C0773i iVar = z ? layoutParams.f6815a : layoutParams.f6816b;
            C0770f fVar = iVar.f6867d;
            boolean z2 = iVar.f6866c;
            int a = fVar.m37304a();
            if (z2) {
                i2 = fVar.f6858a;
            }
            C0773i iVar2 = z ? layoutParams.f6816b : layoutParams.f6815a;
            C0770f fVar2 = iVar2.f6867d;
            boolean z3 = iVar2.f6866c;
            int a2 = m37391a(fVar2, z3, i);
            if (z3) {
                i3 = fVar2.f6858a;
            }
            if (i != 0) {
                if (!z2 || !z3) {
                    while (true) {
                        int i5 = i3 + a2;
                        if (m37388a(iArr, i2, i3, i5)) {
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
                m37381b(iArr, i3, i3 + a2, i2 + a);
            }
            if (z) {
                m37394a(layoutParams, i2, a, i3, a2);
            } else {
                m37394a(layoutParams, i3, a2, i2, a);
            }
            i3 += a2;
        }
    }

    /* renamed from: f */
    private void m37375f() {
        this.f6790r = 0;
        C0767d dVar = this.f6784l;
        if (dVar != null) {
            dVar.m37324i();
        }
        C0767d dVar2 = this.f6785m;
        if (dVar2 != null) {
            dVar2.m37324i();
        }
        m37374g();
    }

    /* renamed from: g */
    private void m37374g() {
        C0767d dVar = this.f6784l;
        if (dVar != null && this.f6785m != null) {
            dVar.m37323j();
            this.f6785m.m37323j();
        }
    }

    /* renamed from: a */
    final LayoutParams m37401a(View view) {
        return (LayoutParams) view.getLayoutParams();
    }

    /* renamed from: a */
    static void m37390a(String str) {
        throw new IllegalArgumentException(str + ". ");
    }

    /* renamed from: a */
    private void m37393a(LayoutParams layoutParams, boolean z) {
        String str = z ? "column" : "row";
        C0770f fVar = (z ? layoutParams.f6816b : layoutParams.f6815a).f6867d;
        if (fVar.f6858a != Integer.MIN_VALUE && fVar.f6858a < 0) {
            m37390a(str + " indices must be positive");
        }
        int i = (z ? this.f6784l : this.f6785m).f6827e;
        if (i != Integer.MIN_VALUE) {
            if (fVar.f6859b > i) {
                m37390a(str + " indices (start + span) mustn't exceed the " + str + " count");
            }
            if (fVar.m37304a() > i) {
                m37390a(str + " span mustn't exceed the " + str + " count");
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof LayoutParams)) {
            return false;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        m37393a(layoutParams2, true);
        m37393a(layoutParams2, false);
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
    private void m37403a(Canvas canvas, int i, int i2, int i3, int i4, Paint paint) {
        if (m37377d()) {
            int width = getWidth();
            canvas.drawLine(width - i, i2, width - i3, i4, paint);
            return;
        }
        canvas.drawLine(i, i2, i3, i4, paint);
    }

    /* renamed from: h */
    private int m37373h() {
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
    private void m37372i() {
        int i = this.f6790r;
        if (i == 0) {
            m37376e();
            this.f6790r = m37373h();
        } else if (i != m37373h()) {
            this.f6791s.println("The fields of some layout parameters were modified in between layout operations. Check the javadoc for GridLayout.LayoutParams#rowSpec.");
            m37375f();
            m37372i();
        }
    }

    /* renamed from: a */
    private void m37400a(View view, int i, int i2, int i3, int i4) {
        view.measure(getChildMeasureSpec(i, m37383b(view, true), i3), getChildMeasureSpec(i2, m37383b(view, false), i4));
    }

    /* renamed from: a */
    private void m37407a(int i, int i2, boolean z) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                LayoutParams a = m37401a(childAt);
                if (z) {
                    m37400a(childAt, i, i2, a.width, a.height);
                } else {
                    boolean z2 = this.f6786n == 0;
                    C0773i iVar = z2 ? a.f6816b : a.f6815a;
                    if (iVar.m37295a(z2) == f6750C) {
                        C0770f fVar = iVar.f6867d;
                        int[] h = (z2 ? this.f6784l : this.f6785m).m37325h();
                        int b = (h[fVar.f6859b] - h[fVar.f6858a]) - m37383b(childAt, z2);
                        if (z2) {
                            m37400a(childAt, i, i2, b, a.height);
                        } else {
                            m37400a(childAt, i, i2, a.width, b);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    static int m37411a(int i, int i2) {
        return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2 + i), View.MeasureSpec.getMode(i));
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int i4;
        m37372i();
        m37374g();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int a = m37411a(i, -paddingLeft);
        int a2 = m37411a(i2, -paddingTop);
        m37407a(a, a2, true);
        if (this.f6786n == 0) {
            i4 = this.f6784l.m37341b(a);
            m37407a(a, a2, false);
            i3 = this.f6785m.m37341b(a2);
        } else {
            i3 = this.f6785m.m37341b(a2);
            m37407a(a, a2, false);
            i4 = this.f6784l.m37341b(a);
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i4 + paddingLeft, getSuggestedMinimumWidth()), i, 0), View.resolveSizeAndState(Math.max(i3 + paddingTop, getSuggestedMinimumHeight()), i2, 0));
    }

    /* renamed from: c */
    private int m37379c(View view, boolean z) {
        return z ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    /* renamed from: a */
    final int m37398a(View view, boolean z) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        return m37379c(view, z) + m37383b(view, z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        m37375f();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        GridLayout gridLayout = this;
        m37372i();
        int i5 = i3 - i;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        gridLayout.f6784l.m37334c((i5 - paddingLeft) - paddingRight);
        gridLayout.f6785m.m37334c(((i4 - i2) - paddingTop) - paddingBottom);
        int[] h = gridLayout.f6784l.m37325h();
        int[] h2 = gridLayout.f6785m.m37325h();
        int childCount = getChildCount();
        boolean z2 = false;
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = gridLayout.getChildAt(i6);
            if (childAt.getVisibility() == 8) {
                h = h;
                h2 = h2;
            } else {
                LayoutParams a = gridLayout.m37401a(childAt);
                C0773i iVar = a.f6816b;
                C0773i iVar2 = a.f6815a;
                C0770f fVar = iVar.f6867d;
                C0770f fVar2 = iVar2.f6867d;
                int i7 = h[fVar.f6858a];
                int i8 = h2[fVar2.f6858a];
                int i9 = h[fVar.f6859b] - i7;
                int i10 = h2[fVar2.f6859b] - i8;
                int c = gridLayout.m37379c(childAt, true);
                int c2 = gridLayout.m37379c(childAt, z2);
                AbstractC0764a a2 = iVar.m37295a(true);
                AbstractC0764a a3 = iVar2.m37295a(z2);
                C0769e a4 = gridLayout.f6784l.m37335c().m37301a(i6);
                C0769e a5 = gridLayout.f6785m.m37335c().m37301a(i6);
                h = h;
                int a6 = a2.mo37365a(childAt, i9 - a4.mo37305a(true));
                int a7 = a3.mo37365a(childAt, i10 - a5.mo37305a(true));
                int c3 = gridLayout.m37378c(childAt, true, true);
                int c4 = gridLayout.m37378c(childAt, false, true);
                int c5 = gridLayout.m37378c(childAt, true, false);
                int i11 = c3 + c5;
                int c6 = c4 + gridLayout.m37378c(childAt, false, false);
                int a8 = a4.mo37307a(this, childAt, a2, c + i11, true);
                h2 = h2;
                int a9 = a5.mo37307a(this, childAt, a3, c2 + c6, false);
                int b = a2.mo37362b(childAt, c, i9 - i11);
                int b2 = a3.mo37362b(childAt, c2, i10 - c6);
                int i12 = i7 + a6 + a8;
                int i13 = !m37377d() ? paddingLeft + c3 + i12 : (((i5 - b) - paddingRight) - c5) - i12;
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
    public final class C0767d {

        /* renamed from: a */
        static final int f6820a = 0;

        /* renamed from: b */
        static final int f6821b = 1;

        /* renamed from: c */
        static final int f6822c = 2;

        /* renamed from: x */
        static final /* synthetic */ boolean f6823x = !GridLayout.class.desiredAssertionStatus();

        /* renamed from: d */
        public final boolean f6826d;

        /* renamed from: f */
        C0772h<C0773i, C0769e> f6828f;

        /* renamed from: h */
        C0772h<C0770f, C0771g> f6830h;

        /* renamed from: j */
        C0772h<C0770f, C0771g> f6832j;

        /* renamed from: l */
        public int[] f6834l;

        /* renamed from: n */
        public int[] f6836n;

        /* renamed from: p */
        public C0765b[] f6838p;

        /* renamed from: r */
        public int[] f6840r;

        /* renamed from: t */
        public boolean f6842t;

        /* renamed from: v */
        public int[] f6844v;

        /* renamed from: e */
        public int f6827e = Integer.MIN_VALUE;

        /* renamed from: z */
        private int f6847z = Integer.MIN_VALUE;

        /* renamed from: g */
        public boolean f6829g = false;

        /* renamed from: i */
        public boolean f6831i = false;

        /* renamed from: k */
        public boolean f6833k = false;

        /* renamed from: m */
        public boolean f6835m = false;

        /* renamed from: o */
        public boolean f6837o = false;

        /* renamed from: q */
        public boolean f6839q = false;

        /* renamed from: s */
        public boolean f6841s = false;

        /* renamed from: u */
        public boolean f6843u = false;

        /* renamed from: w */
        boolean f6845w = true;

        /* renamed from: A */
        private C0771g f6824A = new C0771g(0);

        /* renamed from: B */
        private C0771g f6825B = new C0771g(-100000);

        C0767d(boolean z) {
            this.f6826d = z;
        }

        /* renamed from: k */
        private int m37322k() {
            int childCount = GridLayout.this.getChildCount();
            int i = -1;
            for (int i2 = 0; i2 < childCount; i2++) {
                LayoutParams a = GridLayout.this.m37401a(GridLayout.this.getChildAt(i2));
                C0770f fVar = (this.f6826d ? a.f6816b : a.f6815a).f6867d;
                i = Math.max(Math.max(Math.max(i, fVar.f6858a), fVar.f6859b), fVar.m37304a());
            }
            if (i == -1) {
                return Integer.MIN_VALUE;
            }
            return i;
        }

        /* renamed from: l */
        private int m37321l() {
            if (this.f6847z == Integer.MIN_VALUE) {
                this.f6847z = Math.max(0, m37322k());
            }
            return this.f6847z;
        }

        /* renamed from: a */
        public int m37358a() {
            return Math.max(this.f6827e, m37321l());
        }

        /* renamed from: a */
        public void m37357a(int i) {
            if (i != Integer.MIN_VALUE && i < m37321l()) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.f6826d ? "column" : "row");
                sb.append("Count must be greater than or equal to the maximum of all grid indices ");
                sb.append("(and spans) defined in the LayoutParams of each child");
                GridLayout.m37390a(sb.toString());
            }
            this.f6827e = i;
        }

        /* renamed from: b */
        public boolean m37342b() {
            return this.f6845w;
        }

        /* renamed from: a */
        public void m37348a(boolean z) {
            this.f6845w = z;
            m37324i();
        }

        /* renamed from: m */
        private C0772h<C0773i, C0769e> m37320m() {
            C0766c a = C0766c.m37360a(C0773i.class, C0769e.class);
            int childCount = GridLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                LayoutParams a2 = GridLayout.this.m37401a(GridLayout.this.getChildAt(i));
                C0773i iVar = this.f6826d ? a2.f6816b : a2.f6815a;
                a.m37359a((C0766c) iVar, (C0773i) iVar.m37295a(this.f6826d).mo37363b());
            }
            return a.m37361a();
        }

        /* renamed from: n */
        private void m37319n() {
            for (C0769e eVar : this.f6828f.f6863c) {
                eVar.mo37309a();
            }
            int childCount = GridLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = GridLayout.this.getChildAt(i);
                LayoutParams a = GridLayout.this.m37401a(childAt);
                C0773i iVar = this.f6826d ? a.f6816b : a.f6815a;
                this.f6828f.m37301a(i).m37306a(GridLayout.this, childAt, iVar, this, GridLayout.this.m37398a(childAt, this.f6826d) + (iVar.f6869f == 0.0f ? 0 : m37326g()[i]));
            }
        }

        /* renamed from: c */
        public C0772h<C0773i, C0769e> m37335c() {
            if (this.f6828f == null) {
                this.f6828f = m37320m();
            }
            if (!this.f6829g) {
                m37319n();
                this.f6829g = true;
            }
            return this.f6828f;
        }

        /* renamed from: b */
        private C0772h<C0770f, C0771g> m37338b(boolean z) {
            C0766c a = C0766c.m37360a(C0770f.class, C0771g.class);
            C0773i[] iVarArr = m37335c().f6862b;
            int length = iVarArr.length;
            for (int i = 0; i < length; i++) {
                a.m37359a((C0766c) (z ? iVarArr[i].f6867d : iVarArr[i].f6867d.m37303b()), (C0770f) new C0771g());
            }
            return a.m37361a();
        }

        /* renamed from: a */
        private void m37354a(C0772h<C0770f, C0771g> hVar, boolean z) {
            for (C0771g gVar : hVar.f6863c) {
                gVar.m37302a();
            }
            C0769e[] eVarArr = m37335c().f6863c;
            for (int i = 0; i < eVarArr.length; i++) {
                int a = eVarArr[i].mo37305a(z);
                C0771g a2 = hVar.m37301a(i);
                int i2 = a2.f6860a;
                if (!z) {
                    a = -a;
                }
                a2.f6860a = Math.max(i2, a);
            }
        }

        /* renamed from: o */
        private C0772h<C0770f, C0771g> m37318o() {
            if (this.f6830h == null) {
                this.f6830h = m37338b(true);
            }
            if (!this.f6831i) {
                m37354a(this.f6830h, true);
                this.f6831i = true;
            }
            return this.f6830h;
        }

        /* renamed from: p */
        private C0772h<C0770f, C0771g> m37317p() {
            if (this.f6832j == null) {
                this.f6832j = m37338b(false);
            }
            if (!this.f6833k) {
                m37354a(this.f6832j, false);
                this.f6833k = true;
            }
            return this.f6832j;
        }

        /* renamed from: a */
        private void m37350a(List<C0765b> list, C0770f fVar, C0771g gVar, boolean z) {
            if (fVar.m37304a() != 0) {
                if (z) {
                    for (C0765b bVar : list) {
                        if (bVar.f6817a.equals(fVar)) {
                            return;
                        }
                    }
                }
                list.add(new C0765b(fVar, gVar));
            }
        }

        /* renamed from: a */
        private void m37351a(List<C0765b> list, C0770f fVar, C0771g gVar) {
            m37350a(list, fVar, gVar, true);
        }

        /* renamed from: a */
        C0765b[][] m37345a(C0765b[] bVarArr) {
            int a = m37358a() + 1;
            C0765b[][] bVarArr2 = new C0765b[a];
            int[] iArr = new int[a];
            for (C0765b bVar : bVarArr) {
                int i = bVar.f6817a.f6858a;
                iArr[i] = iArr[i] + 1;
            }
            for (int i2 = 0; i2 < iArr.length; i2++) {
                bVarArr2[i2] = new C0765b[iArr[i2]];
            }
            Arrays.fill(iArr, 0);
            for (C0765b bVar2 : bVarArr) {
                int i3 = bVar2.f6817a.f6858a;
                C0765b[] bVarArr3 = bVarArr2[i3];
                int i4 = iArr[i3];
                iArr[i3] = i4 + 1;
                bVarArr3[i4] = bVar2;
            }
            return bVarArr2;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [androidx.gridlayout.widget.GridLayout$d$1] */
        /* renamed from: b */
        private C0765b[] m37336b(final C0765b[] bVarArr) {
            return new Object() { // from class: androidx.gridlayout.widget.GridLayout.d.1

                /* renamed from: e */
                static final /* synthetic */ boolean f6848e = !GridLayout.class.desiredAssertionStatus();

                /* renamed from: a */
                C0765b[] f6849a;

                /* renamed from: b */
                int f6850b;

                /* renamed from: c */
                C0765b[][] f6851c;

                /* renamed from: d */
                int[] f6852d;

                {
                    C0765b[] bVarArr2 = bVarArr;
                    this.f6849a = new C0765b[bVarArr2.length];
                    this.f6850b = this.f6849a.length - 1;
                    this.f6851c = C0767d.this.m37345a(bVarArr2);
                    this.f6852d = new int[C0767d.this.m37358a() + 1];
                }

                /* renamed from: a */
                void m37310a(int i) {
                    C0765b[] bVarArr2;
                    int[] iArr = this.f6852d;
                    switch (iArr[i]) {
                        case 0:
                            iArr[i] = 1;
                            for (C0765b bVar : this.f6851c[i]) {
                                m37310a(bVar.f6817a.f6859b);
                                C0765b[] bVarArr3 = this.f6849a;
                                int i2 = this.f6850b;
                                this.f6850b = i2 - 1;
                                bVarArr3[i2] = bVar;
                            }
                            this.f6852d[i] = 2;
                            return;
                        case 1:
                            if (!f6848e) {
                                throw new AssertionError();
                            }
                            return;
                        default:
                            return;
                    }
                }

                /* renamed from: a */
                C0765b[] m37311a() {
                    int length = this.f6851c.length;
                    for (int i = 0; i < length; i++) {
                        m37310a(i);
                    }
                    if (f6848e || this.f6850b == -1) {
                        return this.f6849a;
                    }
                    throw new AssertionError();
                }
            }.m37311a();
        }

        /* renamed from: a */
        private C0765b[] m37352a(List<C0765b> list) {
            return m37336b((C0765b[]) list.toArray(new C0765b[list.size()]));
        }

        /* renamed from: a */
        private void m37349a(List<C0765b> list, C0772h<C0770f, C0771g> hVar) {
            for (int i = 0; i < hVar.f6862b.length; i++) {
                m37350a(list, hVar.f6862b[i], hVar.f6863c[i], false);
            }
        }

        /* renamed from: q */
        private C0765b[] m37316q() {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            m37349a(arrayList, m37318o());
            m37349a(arrayList2, m37317p());
            if (this.f6845w) {
                int i = 0;
                while (i < m37358a()) {
                    int i2 = i + 1;
                    m37351a(arrayList, new C0770f(i, i2), new C0771g(0));
                    i = i2;
                }
            }
            int a = m37358a();
            m37350a(arrayList, new C0770f(0, a), this.f6824A, false);
            m37350a(arrayList2, new C0770f(a, 0), this.f6825B, false);
            return (C0765b[]) GridLayout.m37387a(m37352a(arrayList), m37352a(arrayList2));
        }

        /* renamed from: r */
        private void m37315r() {
            m37318o();
            m37317p();
        }

        /* renamed from: d */
        public C0765b[] m37331d() {
            if (this.f6838p == null) {
                this.f6838p = m37316q();
            }
            if (!this.f6839q) {
                m37315r();
                this.f6839q = true;
            }
            return this.f6838p;
        }

        /* renamed from: a */
        private boolean m37346a(int[] iArr, C0765b bVar) {
            if (!bVar.f6819c) {
                return false;
            }
            C0770f fVar = bVar.f6817a;
            int i = fVar.f6858a;
            int i2 = fVar.f6859b;
            int i3 = iArr[i] + bVar.f6818b.f6860a;
            if (i3 <= iArr[i2]) {
                return false;
            }
            iArr[i2] = i3;
            return true;
        }

        /* renamed from: a */
        private void m37347a(int[] iArr) {
            Arrays.fill(iArr, 0);
        }

        /* renamed from: b */
        private String m37339b(List<C0765b> list) {
            StringBuilder sb;
            String str = this.f6826d ? "x" : "y";
            StringBuilder sb2 = new StringBuilder();
            boolean z = true;
            for (C0765b bVar : list) {
                if (z) {
                    z = false;
                } else {
                    sb2.append(", ");
                }
                int i = bVar.f6817a.f6858a;
                int i2 = bVar.f6817a.f6859b;
                int i3 = bVar.f6818b.f6860a;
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
        private void m37353a(String str, C0765b[] bVarArr, boolean[] zArr) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < bVarArr.length; i++) {
                C0765b bVar = bVarArr[i];
                if (zArr[i]) {
                    arrayList.add(bVar);
                }
                if (!bVar.f6819c) {
                    arrayList2.add(bVar);
                }
            }
            Printer printer = GridLayout.this.f6791s;
            printer.println(str + " constraints: " + m37339b(arrayList) + " are inconsistent; permanently removing: " + m37339b(arrayList2) + ". ");
        }

        /* renamed from: a */
        private boolean m37344a(C0765b[] bVarArr, int[] iArr) {
            return m37343a(bVarArr, iArr, true);
        }

        /* renamed from: a */
        private boolean m37343a(C0765b[] bVarArr, int[] iArr, boolean z) {
            String str = this.f6826d ? "horizontal" : "vertical";
            int a = m37358a() + 1;
            boolean[] zArr = null;
            for (int i = 0; i < bVarArr.length; i++) {
                m37347a(iArr);
                for (int i2 = 0; i2 < a; i2++) {
                    boolean z2 = false;
                    for (C0765b bVar : bVarArr) {
                        z2 |= m37346a(iArr, bVar);
                    }
                    if (!z2) {
                        if (zArr != null) {
                            m37353a(str, bVarArr, zArr);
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
                        zArr2[i4] = zArr2[i4] | m37346a(iArr, bVarArr[i4]);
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
                        C0765b bVar2 = bVarArr[i5];
                        if (bVar2.f6817a.f6858a >= bVar2.f6817a.f6859b) {
                            bVar2.f6819c = false;
                            break;
                        }
                    }
                    i5++;
                }
            }
            return true;
        }

        /* renamed from: c */
        private void m37333c(boolean z) {
            int[] iArr = z ? this.f6834l : this.f6836n;
            int childCount = GridLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = GridLayout.this.getChildAt(i);
                if (childAt.getVisibility() != 8) {
                    LayoutParams a = GridLayout.this.m37401a(childAt);
                    C0770f fVar = (this.f6826d ? a.f6816b : a.f6815a).f6867d;
                    int i2 = z ? fVar.f6858a : fVar.f6859b;
                    iArr[i2] = Math.max(iArr[i2], GridLayout.this.m37397a(childAt, this.f6826d, z));
                }
            }
        }

        /* renamed from: e */
        public int[] m37329e() {
            if (this.f6834l == null) {
                this.f6834l = new int[m37358a() + 1];
            }
            if (!this.f6835m) {
                m37333c(true);
                this.f6835m = true;
            }
            return this.f6834l;
        }

        /* renamed from: f */
        public int[] m37327f() {
            if (this.f6836n == null) {
                this.f6836n = new int[m37358a() + 1];
            }
            if (!this.f6837o) {
                m37333c(false);
                this.f6837o = true;
            }
            return this.f6836n;
        }

        /* renamed from: b */
        private boolean m37337b(int[] iArr) {
            return m37344a(m37331d(), iArr);
        }

        /* renamed from: s */
        private boolean m37314s() {
            int childCount = GridLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = GridLayout.this.getChildAt(i);
                if (childAt.getVisibility() != 8) {
                    LayoutParams a = GridLayout.this.m37401a(childAt);
                    if ((this.f6826d ? a.f6816b : a.f6815a).f6869f != 0.0f) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* renamed from: t */
        private boolean m37313t() {
            if (!this.f6843u) {
                this.f6842t = m37314s();
                this.f6843u = true;
            }
            return this.f6842t;
        }

        /* renamed from: g */
        public int[] m37326g() {
            if (this.f6844v == null) {
                this.f6844v = new int[GridLayout.this.getChildCount()];
            }
            return this.f6844v;
        }

        /* renamed from: a */
        private void m37356a(int i, float f) {
            Arrays.fill(this.f6844v, 0);
            int childCount = GridLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = GridLayout.this.getChildAt(i2);
                if (childAt.getVisibility() != 8) {
                    LayoutParams a = GridLayout.this.m37401a(childAt);
                    float f2 = (this.f6826d ? a.f6816b : a.f6815a).f6869f;
                    if (f2 != 0.0f) {
                        int round = Math.round((i * f2) / f);
                        this.f6844v[i2] = round;
                        i -= round;
                        f -= f2;
                    }
                }
            }
        }

        /* renamed from: c */
        private void m37332c(int[] iArr) {
            Arrays.fill(m37326g(), 0);
            m37337b(iArr);
            int childCount = (this.f6824A.f6860a * GridLayout.this.getChildCount()) + 1;
            if (childCount >= 2) {
                float u = m37312u();
                int i = -1;
                int i2 = childCount;
                int i3 = 0;
                boolean z = true;
                while (i3 < i2) {
                    int i4 = (int) ((i3 + i2) / 2);
                    m37323j();
                    m37356a(i4, u);
                    z = m37343a(m37331d(), iArr, false);
                    if (z) {
                        i3 = i4 + 1;
                        i = i4;
                    } else {
                        i2 = i4;
                    }
                }
                if (i > 0 && !z) {
                    m37323j();
                    m37356a(i, u);
                    m37337b(iArr);
                }
            }
        }

        /* renamed from: u */
        private float m37312u() {
            int childCount = GridLayout.this.getChildCount();
            float f = 0.0f;
            for (int i = 0; i < childCount; i++) {
                View childAt = GridLayout.this.getChildAt(i);
                if (childAt.getVisibility() != 8) {
                    LayoutParams a = GridLayout.this.m37401a(childAt);
                    f += (this.f6826d ? a.f6816b : a.f6815a).f6869f;
                }
            }
            return f;
        }

        /* renamed from: d */
        private void m37330d(int[] iArr) {
            if (!m37313t()) {
                m37337b(iArr);
            } else {
                m37332c(iArr);
            }
            if (!this.f6845w) {
                int i = iArr[0];
                int length = iArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    iArr[i2] = iArr[i2] - i;
                }
            }
        }

        /* renamed from: h */
        public int[] m37325h() {
            if (this.f6840r == null) {
                this.f6840r = new int[m37358a() + 1];
            }
            if (!this.f6841s) {
                m37330d(this.f6840r);
                this.f6841s = true;
            }
            return this.f6840r;
        }

        /* renamed from: e */
        private int m37328e(int[] iArr) {
            return iArr[m37358a()];
        }

        /* renamed from: a */
        private void m37355a(int i, int i2) {
            this.f6824A.f6860a = i;
            this.f6825B.f6860a = -i2;
            this.f6841s = false;
        }

        /* renamed from: b */
        private int m37340b(int i, int i2) {
            m37355a(i, i2);
            return m37328e(m37325h());
        }

        /* renamed from: b */
        public int m37341b(int i) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode == Integer.MIN_VALUE) {
                return m37340b(0, size);
            }
            if (mode == 0) {
                return m37340b(0, 100000);
            }
            if (mode == 1073741824) {
                return m37340b(size, size);
            }
            if (f6823x) {
                return 0;
            }
            throw new AssertionError();
        }

        /* renamed from: c */
        public void m37334c(int i) {
            m37355a(i, i);
            m37325h();
        }

        /* renamed from: i */
        public void m37324i() {
            this.f6847z = Integer.MIN_VALUE;
            this.f6828f = null;
            this.f6830h = null;
            this.f6832j = null;
            this.f6834l = null;
            this.f6836n = null;
            this.f6838p = null;
            this.f6840r = null;
            this.f6844v = null;
            this.f6843u = false;
            m37323j();
        }

        /* renamed from: j */
        public void m37323j() {
            this.f6829g = false;
            this.f6831i = false;
            this.f6833k = false;
            this.f6835m = false;
            this.f6837o = false;
            this.f6839q = false;
            this.f6841s = false;
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: c */
        private static final int f6796c = -2;

        /* renamed from: d */
        private static final int f6797d = -2;

        /* renamed from: e */
        private static final int f6798e = Integer.MIN_VALUE;

        /* renamed from: f */
        private static final int f6799f = Integer.MIN_VALUE;

        /* renamed from: g */
        private static final int f6800g = Integer.MIN_VALUE;

        /* renamed from: h */
        private static final C0770f f6801h = new C0770f(Integer.MIN_VALUE, -2147483647);

        /* renamed from: i */
        private static final int f6802i = f6801h.m37304a();

        /* renamed from: j */
        private static final int f6803j = C0751R.styleable.GridLayout_Layout_android_layout_margin;

        /* renamed from: k */
        private static final int f6804k = C0751R.styleable.GridLayout_Layout_android_layout_marginLeft;

        /* renamed from: l */
        private static final int f6805l = C0751R.styleable.GridLayout_Layout_android_layout_marginTop;

        /* renamed from: m */
        private static final int f6806m = C0751R.styleable.GridLayout_Layout_android_layout_marginRight;

        /* renamed from: n */
        private static final int f6807n = C0751R.styleable.GridLayout_Layout_android_layout_marginBottom;

        /* renamed from: o */
        private static final int f6808o = C0751R.styleable.GridLayout_Layout_layout_column;

        /* renamed from: p */
        private static final int f6809p = C0751R.styleable.GridLayout_Layout_layout_columnSpan;

        /* renamed from: q */
        private static final int f6810q = C0751R.styleable.GridLayout_Layout_layout_columnWeight;

        /* renamed from: r */
        private static final int f6811r = C0751R.styleable.GridLayout_Layout_layout_row;

        /* renamed from: s */
        private static final int f6812s = C0751R.styleable.GridLayout_Layout_layout_rowSpan;

        /* renamed from: t */
        private static final int f6813t = C0751R.styleable.GridLayout_Layout_layout_rowWeight;

        /* renamed from: u */
        private static final int f6814u = C0751R.styleable.GridLayout_Layout_layout_gravity;

        /* renamed from: a */
        public C0773i f6815a;

        /* renamed from: b */
        public C0773i f6816b;

        private LayoutParams(int i, int i2, int i3, int i4, int i5, int i6, C0773i iVar, C0773i iVar2) {
            super(i, i2);
            this.f6815a = C0773i.f6864a;
            this.f6816b = C0773i.f6864a;
            setMargins(i3, i4, i5, i6);
            this.f6815a = iVar;
            this.f6816b = iVar2;
        }

        public LayoutParams(C0773i iVar, C0773i iVar2) {
            this(-2, -2, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, iVar, iVar2);
        }

        public LayoutParams() {
            this(C0773i.f6864a, C0773i.f6864a);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6815a = C0773i.f6864a;
            this.f6816b = C0773i.f6864a;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f6815a = C0773i.f6864a;
            this.f6816b = C0773i.f6864a;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f6815a = C0773i.f6864a;
            this.f6816b = C0773i.f6864a;
            this.f6815a = layoutParams.f6815a;
            this.f6816b = layoutParams.f6816b;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6815a = C0773i.f6864a;
            this.f6816b = C0773i.f6864a;
            m37370a(context, attributeSet);
            m37368b(context, attributeSet);
        }

        /* renamed from: a */
        private void m37370a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0751R.styleable.GridLayout_Layout);
            try {
                int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(f6803j, Integer.MIN_VALUE);
                this.leftMargin = obtainStyledAttributes.getDimensionPixelSize(f6804k, dimensionPixelSize);
                this.topMargin = obtainStyledAttributes.getDimensionPixelSize(f6805l, dimensionPixelSize);
                this.rightMargin = obtainStyledAttributes.getDimensionPixelSize(f6806m, dimensionPixelSize);
                this.bottomMargin = obtainStyledAttributes.getDimensionPixelSize(f6807n, dimensionPixelSize);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }

        /* renamed from: b */
        private void m37368b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0751R.styleable.GridLayout_Layout);
            try {
                int i = obtainStyledAttributes.getInt(f6814u, 0);
                this.f6816b = GridLayout.m37408a(obtainStyledAttributes.getInt(f6808o, Integer.MIN_VALUE), obtainStyledAttributes.getInt(f6809p, f6802i), GridLayout.m37404a(i, true), obtainStyledAttributes.getFloat(f6810q, 0.0f));
                this.f6815a = GridLayout.m37408a(obtainStyledAttributes.getInt(f6811r, Integer.MIN_VALUE), obtainStyledAttributes.getInt(f6812s, f6802i), GridLayout.m37404a(i, false), obtainStyledAttributes.getFloat(f6813t, 0.0f));
            } finally {
                obtainStyledAttributes.recycle();
            }
        }

        /* renamed from: a */
        public void m37371a(int i) {
            this.f6815a = this.f6815a.m37297a(GridLayout.m37404a(i, false));
            this.f6816b = this.f6816b.m37297a(GridLayout.m37404a(i, true));
        }

        @Override // android.view.ViewGroup.LayoutParams
        protected void setBaseAttributes(TypedArray typedArray, int i, int i2) {
            this.width = typedArray.getLayoutDimension(i, -2);
            this.height = typedArray.getLayoutDimension(i2, -2);
        }

        /* renamed from: a */
        final void m37369a(C0770f fVar) {
            this.f6815a = this.f6815a.m37296a(fVar);
        }

        /* renamed from: b */
        final void m37367b(C0770f fVar) {
            this.f6816b = this.f6816b.m37296a(fVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            LayoutParams layoutParams = (LayoutParams) obj;
            return this.f6816b.equals(layoutParams.f6816b) && this.f6815a.equals(layoutParams.f6815a);
        }

        public int hashCode() {
            return (this.f6815a.hashCode() * 31) + this.f6816b.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.gridlayout.widget.GridLayout$b */
    /* loaded from: classes.dex */
    public static final class C0765b {

        /* renamed from: a */
        public final C0770f f6817a;

        /* renamed from: b */
        public final C0771g f6818b;

        /* renamed from: c */
        public boolean f6819c = true;

        public C0765b(C0770f fVar, C0771g gVar) {
            this.f6817a = fVar;
            this.f6818b = gVar;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f6817a);
            sb.append(" ");
            sb.append(!this.f6819c ? "+>" : "->");
            sb.append(" ");
            sb.append(this.f6818b);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.gridlayout.widget.GridLayout$g */
    /* loaded from: classes.dex */
    public static final class C0771g {

        /* renamed from: a */
        public int f6860a;

        public C0771g() {
            m37302a();
        }

        public C0771g(int i) {
            this.f6860a = i;
        }

        /* renamed from: a */
        public void m37302a() {
            this.f6860a = Integer.MIN_VALUE;
        }

        public String toString() {
            return Integer.toString(this.f6860a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.gridlayout.widget.GridLayout$c */
    /* loaded from: classes.dex */
    public static final class C0766c<K, V> extends ArrayList<Pair<K, V>> {
        private final Class<K> keyType;
        private final Class<V> valueType;

        private C0766c(Class<K> cls, Class<V> cls2) {
            this.keyType = cls;
            this.valueType = cls2;
        }

        /* renamed from: a */
        public static <K, V> C0766c<K, V> m37360a(Class<K> cls, Class<V> cls2) {
            return new C0766c<>(cls, cls2);
        }

        /* renamed from: a */
        public void m37359a(K k, V v) {
            add(Pair.create(k, v));
        }

        /* renamed from: a */
        public C0772h<K, V> m37361a() {
            int size = size();
            Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.keyType, size);
            Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) this.valueType, size);
            for (int i = 0; i < size; i++) {
                objArr[i] = get(i).first;
                objArr2[i] = get(i).second;
            }
            return new C0772h<>(objArr, objArr2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.gridlayout.widget.GridLayout$h */
    /* loaded from: classes.dex */
    public static final class C0772h<K, V> {

        /* renamed from: a */
        public final int[] f6861a;

        /* renamed from: b */
        public final K[] f6862b;

        /* renamed from: c */
        public final V[] f6863c;

        C0772h(K[] kArr, V[] vArr) {
            this.f6861a = m37300a(kArr);
            this.f6862b = (K[]) m37299a(kArr, this.f6861a);
            this.f6863c = (V[]) m37299a(vArr, this.f6861a);
        }

        /* renamed from: a */
        public V m37301a(int i) {
            return this.f6863c[this.f6861a[i]];
        }

        /* renamed from: a */
        private static <K> int[] m37300a(K[] kArr) {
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
        private static <K> K[] m37299a(K[] kArr, int[] iArr) {
            int length = kArr.length;
            K[] kArr2 = (K[]) ((Object[]) Array.newInstance(kArr.getClass().getComponentType(), GridLayout.m37389a(iArr, -1) + 1));
            for (int i = 0; i < length; i++) {
                kArr2[iArr[i]] = kArr[i];
            }
            return kArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.gridlayout.widget.GridLayout$e */
    /* loaded from: classes.dex */
    public static class C0769e {

        /* renamed from: b */
        public int f6855b;

        /* renamed from: c */
        public int f6856c;

        /* renamed from: d */
        public int f6857d;

        C0769e() {
            mo37309a();
        }

        /* renamed from: a */
        protected void mo37309a() {
            this.f6855b = Integer.MIN_VALUE;
            this.f6856c = Integer.MIN_VALUE;
            this.f6857d = 2;
        }

        /* renamed from: a */
        protected void mo37308a(int i, int i2) {
            this.f6855b = Math.max(this.f6855b, i);
            this.f6856c = Math.max(this.f6856c, i2);
        }

        /* renamed from: a */
        protected int mo37305a(boolean z) {
            if (z || !GridLayout.m37385b(this.f6857d)) {
                return this.f6855b + this.f6856c;
            }
            return 100000;
        }

        /* renamed from: a */
        protected int mo37307a(GridLayout gridLayout, View view, AbstractC0764a aVar, int i, boolean z) {
            return this.f6855b - aVar.mo37364a(view, i, ViewGroupCompat.m38606a(gridLayout));
        }

        /* renamed from: a */
        protected final void m37306a(GridLayout gridLayout, View view, C0773i iVar, C0767d dVar, int i) {
            this.f6857d &= iVar.m37298a();
            int a = iVar.m37295a(dVar.f6826d).mo37364a(view, i, ViewGroupCompat.m38606a(gridLayout));
            mo37308a(a, i - a);
        }

        public String toString() {
            return "Bounds{before=" + this.f6855b + ", after=" + this.f6856c + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.gridlayout.widget.GridLayout$f */
    /* loaded from: classes.dex */
    public static final class C0770f {

        /* renamed from: a */
        public final int f6858a;

        /* renamed from: b */
        public final int f6859b;

        public C0770f(int i, int i2) {
            this.f6858a = i;
            this.f6859b = i2;
        }

        /* renamed from: a */
        int m37304a() {
            return this.f6859b - this.f6858a;
        }

        /* renamed from: b */
        C0770f m37303b() {
            return new C0770f(this.f6859b, this.f6858a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0770f fVar = (C0770f) obj;
            return this.f6859b == fVar.f6859b && this.f6858a == fVar.f6858a;
        }

        public int hashCode() {
            return (this.f6858a * 31) + this.f6859b;
        }

        public String toString() {
            return "[" + this.f6858a + ", " + this.f6859b + "]";
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$i */
    /* loaded from: classes.dex */
    public static class C0773i {

        /* renamed from: a */
        static final C0773i f6864a = GridLayout.m37413a(Integer.MIN_VALUE);

        /* renamed from: b */
        static final float f6865b = 0.0f;

        /* renamed from: c */
        final boolean f6866c;

        /* renamed from: d */
        final C0770f f6867d;

        /* renamed from: e */
        final AbstractC0764a f6868e;

        /* renamed from: f */
        final float f6869f;

        private C0773i(boolean z, C0770f fVar, AbstractC0764a aVar, float f) {
            this.f6866c = z;
            this.f6867d = fVar;
            this.f6868e = aVar;
            this.f6869f = f;
        }

        C0773i(boolean z, int i, int i2, AbstractC0764a aVar, float f) {
            this(z, new C0770f(i, i2 + i), aVar, f);
        }

        /* renamed from: a */
        public AbstractC0764a m37295a(boolean z) {
            if (this.f6868e != GridLayout.f6777t) {
                return this.f6868e;
            }
            if (this.f6869f == 0.0f) {
                return z ? GridLayout.f6780w : GridLayout.f6749B;
            }
            return GridLayout.f6750C;
        }

        /* renamed from: a */
        final C0773i m37296a(C0770f fVar) {
            return new C0773i(this.f6866c, fVar, this.f6868e, this.f6869f);
        }

        /* renamed from: a */
        final C0773i m37297a(AbstractC0764a aVar) {
            return new C0773i(this.f6866c, this.f6867d, aVar, this.f6869f);
        }

        /* renamed from: a */
        final int m37298a() {
            return (this.f6868e == GridLayout.f6777t && this.f6869f == 0.0f) ? 0 : 2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0773i iVar = (C0773i) obj;
            return this.f6868e.equals(iVar.f6868e) && this.f6867d.equals(iVar.f6867d);
        }

        public int hashCode() {
            return (this.f6867d.hashCode() * 31) + this.f6868e.hashCode();
        }
    }

    /* renamed from: a */
    public static C0773i m37408a(int i, int i2, AbstractC0764a aVar, float f) {
        return new C0773i(i != Integer.MIN_VALUE, i, i2, aVar, f);
    }

    /* renamed from: a */
    public static C0773i m37405a(int i, AbstractC0764a aVar, float f) {
        return m37408a(i, 1, aVar, f);
    }

    /* renamed from: a */
    public static C0773i m37410a(int i, int i2, float f) {
        return m37408a(i, i2, f6777t, f);
    }

    /* renamed from: a */
    public static C0773i m37412a(int i, float f) {
        return m37410a(i, 1, f);
    }

    /* renamed from: a */
    public static C0773i m37409a(int i, int i2, AbstractC0764a aVar) {
        return m37408a(i, i2, aVar, 0.0f);
    }

    /* renamed from: a */
    public static C0773i m37406a(int i, AbstractC0764a aVar) {
        return m37409a(i, 1, aVar);
    }

    /* renamed from: b */
    public static C0773i m37384b(int i, int i2) {
        return m37409a(i, i2, f6777t);
    }

    /* renamed from: a */
    public static C0773i m37413a(int i) {
        return m37384b(i, 1);
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0764a {
        /* renamed from: a */
        abstract int mo37365a(View view, int i);

        /* renamed from: a */
        abstract int mo37364a(View view, int i, int i2);

        /* renamed from: a */
        abstract String mo37366a();

        /* renamed from: b */
        int mo37362b(View view, int i, int i2) {
            return i;
        }

        AbstractC0764a() {
        }

        /* renamed from: b */
        C0769e mo37363b() {
            return new C0769e();
        }

        public String toString() {
            return "Alignment:" + mo37366a();
        }
    }

    /* renamed from: a */
    private static AbstractC0764a m37392a(final AbstractC0764a aVar, final AbstractC0764a aVar2) {
        return new AbstractC0764a() { // from class: androidx.gridlayout.widget.GridLayout.5
            @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
            /* renamed from: a */
            int mo37365a(View view, int i) {
                boolean z = true;
                if (ViewCompat.m38953p(view) != 1) {
                    z = false;
                }
                return (!z ? AbstractC0764a.this : aVar2).mo37365a(view, i);
            }

            @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
            /* renamed from: a */
            public int mo37364a(View view, int i, int i2) {
                boolean z = true;
                if (ViewCompat.m38953p(view) != 1) {
                    z = false;
                }
                return (!z ? AbstractC0764a.this : aVar2).mo37364a(view, i, i2);
            }

            @Override // androidx.gridlayout.widget.GridLayout.AbstractC0764a
            /* renamed from: a */
            String mo37366a() {
                return "SWITCHING[L:" + AbstractC0764a.this.mo37366a() + ", R:" + aVar2.mo37366a() + "]";
            }
        };
    }
}
