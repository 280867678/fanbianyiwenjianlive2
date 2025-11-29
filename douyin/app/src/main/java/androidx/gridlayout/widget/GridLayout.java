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
import androidx.core.view.g0;
import androidx.gridlayout.R;
import androidx.legacy.widget.Space;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class GridLayout extends ViewGroup {
    public static final int A0 = 1;
    static final int B0 = 100000;
    static final int C0 = 0;
    static final int D0 = 0;
    private static final int G0 = 0;
    private static final int H0 = Integer.MIN_VALUE;
    private static final boolean I0 = false;
    static final boolean J0 = true;
    private static final int K0 = 1;
    public static final i V0;
    public static final i W0;
    public static final i X0;
    public static final i Y0;
    public static final i Z0;
    public static final i a1;
    static final int e1 = 0;
    static final int f1 = 2;
    public static final int w0 = 0;
    public static final int x0 = 1;
    public static final int y0 = Integer.MIN_VALUE;
    public static final int z0 = 0;
    final l o0;
    final l p0;
    int q0;
    boolean r0;
    int s0;
    int t0;
    int u0;
    Printer v0;
    static final Printer E0 = new LogPrinter(3, GridLayout.class.getName());
    static final Printer F0 = new a();
    private static final int L0 = R.styleable.GridLayout_orientation;
    private static final int M0 = R.styleable.GridLayout_rowCount;
    private static final int N0 = R.styleable.GridLayout_columnCount;
    private static final int O0 = R.styleable.GridLayout_useDefaultMargins;
    private static final int P0 = R.styleable.GridLayout_alignmentMode;
    private static final int Q0 = R.styleable.GridLayout_rowOrderPreserved;
    private static final int R0 = R.styleable.GridLayout_columnOrderPreserved;
    static final i S0 = new b();
    private static final i T0 = new c();
    private static final i U0 = new d();
    public static final i b1 = new f();
    public static final i c1 = new g();
    public static final i d1 = new h();

    /* loaded from: classes.dex */
    static class a implements Printer {
        a() {
        }

        @Override // android.util.Printer
        public void println(String str) {
        }
    }

    /* loaded from: classes.dex */
    static class b extends i {
        b() {
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        int a(View view, int i) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        public int a(View view, int i, int i2) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        String b() {
            return "UNDEFINED";
        }
    }

    /* loaded from: classes.dex */
    static class c extends i {
        c() {
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        int a(View view, int i) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        public int a(View view, int i, int i2) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        String b() {
            return "LEADING";
        }
    }

    /* loaded from: classes.dex */
    static class d extends i {
        d() {
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        int a(View view, int i) {
            return i;
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        public int a(View view, int i, int i2) {
            return i;
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        String b() {
            return "TRAILING";
        }
    }

    /* loaded from: classes.dex */
    static class f extends i {
        f() {
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        int a(View view, int i) {
            return i >> 1;
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        public int a(View view, int i, int i2) {
            return i >> 1;
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        String b() {
            return "CENTER";
        }
    }

    /* loaded from: classes.dex */
    static class g extends i {
        g() {
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        int a(View view, int i) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        public int a(View view, int i, int i2) {
            if (view.getVisibility() == 8) {
                return 0;
            }
            int baseline = view.getBaseline();
            if (baseline == -1) {
                return Integer.MIN_VALUE;
            }
            return baseline;
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        String b() {
            return "BASELINE";
        }

        /* loaded from: classes.dex */
        class a extends m {

            /* renamed from: d  reason: collision with root package name */
            private int f1335d;

            a() {
            }

            @Override // androidx.gridlayout.widget.GridLayout.m
            protected void a() {
                super.a();
                this.f1335d = Integer.MIN_VALUE;
            }

            @Override // androidx.gridlayout.widget.GridLayout.m
            protected void a(int i, int i2) {
                super.a(i, i2);
                this.f1335d = Math.max(this.f1335d, i + i2);
            }

            @Override // androidx.gridlayout.widget.GridLayout.m
            protected int a(boolean z) {
                return Math.max(super.a(z), this.f1335d);
            }

            @Override // androidx.gridlayout.widget.GridLayout.m
            protected int a(GridLayout gridLayout, View view, i iVar, int i, boolean z) {
                return Math.max(0, super.a(gridLayout, view, iVar, i, z));
            }
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        public m a() {
            return new a();
        }
    }

    /* loaded from: classes.dex */
    static class h extends i {
        h() {
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        int a(View view, int i) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        public int a(View view, int i, int i2) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        public int b(View view, int i, int i2) {
            return i2;
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        String b() {
            return "FILL";
        }
    }

    /* loaded from: classes.dex */
    public static abstract class i {
        i() {
        }

        abstract int a(View view, int i);

        abstract int a(View view, int i, int i2);

        m a() {
            return new m();
        }

        int b(View view, int i, int i2) {
            return i;
        }

        abstract String b();

        public String toString() {
            return "Alignment:" + b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class j {

        /* renamed from: a  reason: collision with root package name */
        public final n f1336a;

        /* renamed from: b  reason: collision with root package name */
        public final o f1337b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f1338c = true;

        public j(n nVar, o oVar) {
            this.f1336a = nVar;
            this.f1337b = oVar;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f1336a);
            sb.append(" ");
            sb.append(!this.f1338c ? "+>" : "->");
            sb.append(" ");
            sb.append(this.f1337b);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class k<K, V> extends ArrayList<Pair<K, V>> {
        private final Class<K> keyType;
        private final Class<V> valueType;

        private k(Class<K> cls, Class<V> cls2) {
            this.keyType = cls;
            this.valueType = cls2;
        }

        public static <K, V> k<K, V> a(Class<K> cls, Class<V> cls2) {
            return new k<>(cls, cls2);
        }

        public p<K, V> c() {
            int size = size();
            Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.keyType, size);
            Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) this.valueType, size);
            for (int i = 0; i < size; i++) {
                objArr[i] = get(i).first;
                objArr2[i] = get(i).second;
            }
            return new p<>(objArr, objArr2);
        }

        public void a(K k, V v) {
            add(Pair.create(k, v));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class l {
        static final int A = 2;
        static final /* synthetic */ boolean B = false;
        static final int y = 0;
        static final int z = 1;

        /* renamed from: a  reason: collision with root package name */
        public final boolean f1339a;

        /* renamed from: d  reason: collision with root package name */
        p<q, m> f1342d;
        p<n, o> f;
        p<n, o> h;
        public int[] j;
        public int[] l;
        public j[] n;
        public int[] p;
        public boolean r;
        public int[] t;

        /* renamed from: b  reason: collision with root package name */
        public int f1340b = Integer.MIN_VALUE;

        /* renamed from: c  reason: collision with root package name */
        private int f1341c = Integer.MIN_VALUE;
        public boolean e = false;
        public boolean g = false;
        public boolean i = false;
        public boolean k = false;
        public boolean m = false;
        public boolean o = false;
        public boolean q = false;
        public boolean s = false;
        boolean u = true;
        private o v = new o(0);
        private o w = new o(-100000);

        l(boolean z2) {
            this.f1339a = z2;
        }

        private int k() {
            int childCount = GridLayout.this.getChildCount();
            int i = -1;
            for (int i2 = 0; i2 < childCount; i2++) {
                LayoutParams a2 = GridLayout.this.a(GridLayout.this.getChildAt(i2));
                n nVar = (this.f1339a ? a2.f1332b : a2.f1331a).f1357b;
                i = Math.max(Math.max(Math.max(i, nVar.f1350a), nVar.f1351b), nVar.b());
            }
            if (i == -1) {
                return Integer.MIN_VALUE;
            }
            return i;
        }

        private float l() {
            int childCount = GridLayout.this.getChildCount();
            float f = 0.0f;
            for (int i = 0; i < childCount; i++) {
                View childAt = GridLayout.this.getChildAt(i);
                if (childAt.getVisibility() != 8) {
                    LayoutParams a2 = GridLayout.this.a(childAt);
                    f += (this.f1339a ? a2.f1332b : a2.f1331a).f1359d;
                }
            }
            return f;
        }

        private void m() {
            s();
            r();
        }

        private void n() {
            for (m mVar : this.f1342d.f1355c) {
                mVar.a();
            }
            int childCount = GridLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = GridLayout.this.getChildAt(i);
                LayoutParams a2 = GridLayout.this.a(childAt);
                q qVar = this.f1339a ? a2.f1332b : a2.f1331a;
                this.f1342d.a(i).a(GridLayout.this, childAt, qVar, this, GridLayout.this.a(childAt, this.f1339a) + (qVar.f1359d == 0.0f ? 0 : c()[i]));
            }
        }

        private boolean o() {
            int childCount = GridLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = GridLayout.this.getChildAt(i);
                if (childAt.getVisibility() != 8) {
                    LayoutParams a2 = GridLayout.this.a(childAt);
                    if ((this.f1339a ? a2.f1332b : a2.f1331a).f1359d != 0.0f) {
                        return true;
                    }
                }
            }
            return false;
        }

        private j[] p() {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            a(arrayList, s());
            a(arrayList2, r());
            if (this.u) {
                int i = 0;
                while (i < b()) {
                    int i2 = i + 1;
                    a(arrayList, new n(i, i2), new o(0));
                    i = i2;
                }
            }
            int b2 = b();
            a(arrayList, new n(0, b2), this.v, false);
            a(arrayList2, new n(b2, 0), this.w, false);
            return (j[]) GridLayout.a(b(arrayList), b(arrayList2));
        }

        private p<q, m> q() {
            k a2 = k.a(q.class, m.class);
            int childCount = GridLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                LayoutParams a3 = GridLayout.this.a(GridLayout.this.getChildAt(i));
                q qVar = this.f1339a ? a3.f1332b : a3.f1331a;
                a2.a((k) qVar, (q) qVar.a(this.f1339a).a());
            }
            return a2.c();
        }

        private p<n, o> r() {
            if (this.h == null) {
                this.h = c(false);
            }
            if (!this.i) {
                a(this.h, false);
                this.i = true;
            }
            return this.h;
        }

        private p<n, o> s() {
            if (this.f == null) {
                this.f = c(true);
            }
            if (!this.g) {
                a(this.f, true);
                this.g = true;
            }
            return this.f;
        }

        private int t() {
            if (this.f1341c == Integer.MIN_VALUE) {
                this.f1341c = Math.max(0, k());
            }
            return this.f1341c;
        }

        private boolean u() {
            if (!this.s) {
                this.r = o();
                this.s = true;
            }
            return this.r;
        }

        public void a(boolean z2) {
            this.u = z2;
            h();
        }

        public int b() {
            return Math.max(this.f1340b, t());
        }

        public void c(int i) {
            if (i != Integer.MIN_VALUE && i < t()) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.f1339a ? "column" : "row");
                sb.append("Count must be greater than or equal to the maximum of all grid indices ");
                sb.append("(and spans) defined in the LayoutParams of each child");
                GridLayout.a(sb.toString());
            }
            this.f1340b = i;
        }

        public p<q, m> d() {
            if (this.f1342d == null) {
                this.f1342d = q();
            }
            if (!this.e) {
                n();
                this.e = true;
            }
            return this.f1342d;
        }

        public int[] e() {
            if (this.j == null) {
                this.j = new int[b() + 1];
            }
            if (!this.k) {
                b(true);
                this.k = true;
            }
            return this.j;
        }

        public int[] f() {
            if (this.p == null) {
                this.p = new int[b() + 1];
            }
            if (!this.q) {
                a(this.p);
                this.q = true;
            }
            return this.p;
        }

        public int[] g() {
            if (this.l == null) {
                this.l = new int[b() + 1];
            }
            if (!this.m) {
                b(false);
                this.m = true;
            }
            return this.l;
        }

        public void h() {
            this.f1341c = Integer.MIN_VALUE;
            this.f1342d = null;
            this.f = null;
            this.h = null;
            this.j = null;
            this.l = null;
            this.n = null;
            this.p = null;
            this.t = null;
            this.s = false;
            i();
        }

        public void i() {
            this.e = false;
            this.g = false;
            this.i = false;
            this.k = false;
            this.m = false;
            this.o = false;
            this.q = false;
        }

        public boolean j() {
            return this.u;
        }

        private j[] b(j[] jVarArr) {
            return new a(jVarArr).a();
        }

        private void a(p<n, o> pVar, boolean z2) {
            for (o oVar : pVar.f1355c) {
                oVar.a();
            }
            m[] mVarArr = d().f1355c;
            for (int i = 0; i < mVarArr.length; i++) {
                int a2 = mVarArr[i].a(z2);
                o a3 = pVar.a(i);
                int i2 = a3.f1352a;
                if (!z2) {
                    a2 = -a2;
                }
                a3.f1352a = Math.max(i2, a2);
            }
        }

        private j[] b(List<j> list) {
            return b((j[]) list.toArray(new j[list.size()]));
        }

        private p<n, o> c(boolean z2) {
            k a2 = k.a(n.class, o.class);
            q[] qVarArr = d().f1354b;
            int length = qVarArr.length;
            for (int i = 0; i < length; i++) {
                a2.a((k) (z2 ? qVarArr[i].f1357b : qVarArr[i].f1357b.a()), (n) new o());
            }
            return a2.c();
        }

        private void b(int[] iArr) {
            Arrays.fill(iArr, 0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a {
            static final /* synthetic */ boolean g = false;

            /* renamed from: a  reason: collision with root package name */
            j[] f1343a;

            /* renamed from: b  reason: collision with root package name */
            int f1344b;

            /* renamed from: c  reason: collision with root package name */
            j[][] f1345c;

            /* renamed from: d  reason: collision with root package name */
            int[] f1346d;
            final /* synthetic */ j[] e;

            a(j[] jVarArr) {
                this.e = jVarArr;
                j[] jVarArr2 = this.e;
                this.f1343a = new j[jVarArr2.length];
                this.f1344b = this.f1343a.length - 1;
                this.f1345c = l.this.a(jVarArr2);
                this.f1346d = new int[l.this.b() + 1];
            }

            void a(int i) {
                j[] jVarArr;
                int[] iArr = this.f1346d;
                if (iArr[i] == 0) {
                    iArr[i] = 1;
                    for (j jVar : this.f1345c[i]) {
                        a(jVar.f1336a.f1351b);
                        j[] jVarArr2 = this.f1343a;
                        int i2 = this.f1344b;
                        this.f1344b = i2 - 1;
                        jVarArr2[i2] = jVar;
                    }
                    this.f1346d[i] = 2;
                }
            }

            j[] a() {
                int length = this.f1345c.length;
                for (int i = 0; i < length; i++) {
                    a(i);
                }
                return this.f1343a;
            }
        }

        private void b(boolean z2) {
            int[] iArr = z2 ? this.j : this.l;
            int childCount = GridLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = GridLayout.this.getChildAt(i);
                if (childAt.getVisibility() != 8) {
                    LayoutParams a2 = GridLayout.this.a(childAt);
                    n nVar = (this.f1339a ? a2.f1332b : a2.f1331a).f1357b;
                    int i2 = z2 ? nVar.f1350a : nVar.f1351b;
                    iArr[i2] = Math.max(iArr[i2], GridLayout.this.a(childAt, this.f1339a, z2));
                }
            }
        }

        private boolean d(int[] iArr) {
            return a(a(), iArr);
        }

        private void e(int[] iArr) {
            Arrays.fill(c(), 0);
            d(iArr);
            int childCount = (this.v.f1352a * GridLayout.this.getChildCount()) + 1;
            if (childCount >= 2) {
                float l = l();
                int i = -1;
                int i2 = childCount;
                int i3 = 0;
                boolean z2 = true;
                while (i3 < i2) {
                    int i4 = (int) ((i3 + i2) / 2);
                    i();
                    a(i4, l);
                    z2 = a(a(), iArr, false);
                    if (z2) {
                        i3 = i4 + 1;
                        i = i4;
                    } else {
                        i2 = i4;
                    }
                }
                if (i > 0 && !z2) {
                    i();
                    a(i, l);
                    d(iArr);
                }
            }
        }

        public int[] c() {
            if (this.t == null) {
                this.t = new int[GridLayout.this.getChildCount()];
            }
            return this.t;
        }

        private void a(List<j> list, n nVar, o oVar, boolean z2) {
            if (nVar.b() != 0) {
                if (z2) {
                    for (j jVar : list) {
                        if (jVar.f1336a.equals(nVar)) {
                            return;
                        }
                    }
                }
                list.add(new j(nVar, oVar));
            }
        }

        private int c(int[] iArr) {
            return iArr[b()];
        }

        private void b(int i, int i2) {
            this.v.f1352a = i;
            this.w.f1352a = -i2;
            this.q = false;
        }

        private void a(List<j> list, n nVar, o oVar) {
            a(list, nVar, oVar, true);
        }

        j[][] a(j[] jVarArr) {
            int b2 = b() + 1;
            j[][] jVarArr2 = new j[b2];
            int[] iArr = new int[b2];
            for (j jVar : jVarArr) {
                int i = jVar.f1336a.f1350a;
                iArr[i] = iArr[i] + 1;
            }
            for (int i2 = 0; i2 < iArr.length; i2++) {
                jVarArr2[i2] = new j[iArr[i2]];
            }
            Arrays.fill(iArr, 0);
            for (j jVar2 : jVarArr) {
                int i3 = jVar2.f1336a.f1350a;
                j[] jVarArr3 = jVarArr2[i3];
                int i4 = iArr[i3];
                iArr[i3] = i4 + 1;
                jVarArr3[i4] = jVar2;
            }
            return jVarArr2;
        }

        public void b(int i) {
            b(i, i);
            f();
        }

        private void a(List<j> list, p<n, o> pVar) {
            int i = 0;
            while (true) {
                n[] nVarArr = pVar.f1354b;
                if (i < nVarArr.length) {
                    a(list, nVarArr[i], pVar.f1355c[i], false);
                    i++;
                } else {
                    return;
                }
            }
        }

        public j[] a() {
            if (this.n == null) {
                this.n = p();
            }
            if (!this.o) {
                m();
                this.o = true;
            }
            return this.n;
        }

        private boolean a(int[] iArr, j jVar) {
            if (!jVar.f1338c) {
                return false;
            }
            n nVar = jVar.f1336a;
            int i = nVar.f1350a;
            int i2 = nVar.f1351b;
            int i3 = iArr[i] + jVar.f1337b.f1352a;
            if (i3 <= iArr[i2]) {
                return false;
            }
            iArr[i2] = i3;
            return true;
        }

        private String a(List<j> list) {
            StringBuilder sb;
            String str = this.f1339a ? "x" : "y";
            StringBuilder sb2 = new StringBuilder();
            boolean z2 = true;
            for (j jVar : list) {
                if (z2) {
                    z2 = false;
                } else {
                    sb2.append(", ");
                }
                n nVar = jVar.f1336a;
                int i = nVar.f1350a;
                int i2 = nVar.f1351b;
                int i3 = jVar.f1337b.f1352a;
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

        private void a(String str, j[] jVarArr, boolean[] zArr) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < jVarArr.length; i++) {
                j jVar = jVarArr[i];
                if (zArr[i]) {
                    arrayList.add(jVar);
                }
                if (!jVar.f1338c) {
                    arrayList2.add(jVar);
                }
            }
            Printer printer = GridLayout.this.v0;
            printer.println(str + " constraints: " + a(arrayList) + " are inconsistent; permanently removing: " + a(arrayList2) + ". ");
        }

        private boolean a(j[] jVarArr, int[] iArr) {
            return a(jVarArr, iArr, true);
        }

        private boolean a(j[] jVarArr, int[] iArr, boolean z2) {
            String str = this.f1339a ? "horizontal" : "vertical";
            int b2 = b() + 1;
            boolean[] zArr = null;
            for (int i = 0; i < jVarArr.length; i++) {
                b(iArr);
                for (int i2 = 0; i2 < b2; i2++) {
                    boolean z3 = false;
                    for (j jVar : jVarArr) {
                        z3 |= a(iArr, jVar);
                    }
                    if (!z3) {
                        if (zArr != null) {
                            a(str, jVarArr, zArr);
                        }
                        return true;
                    }
                }
                if (!z2) {
                    return false;
                }
                boolean[] zArr2 = new boolean[jVarArr.length];
                for (int i3 = 0; i3 < b2; i3++) {
                    int length = jVarArr.length;
                    for (int i4 = 0; i4 < length; i4++) {
                        zArr2[i4] = zArr2[i4] | a(iArr, jVarArr[i4]);
                    }
                }
                if (i == 0) {
                    zArr = zArr2;
                }
                int i5 = 0;
                while (true) {
                    if (i5 >= jVarArr.length) {
                        break;
                    }
                    if (zArr2[i5]) {
                        j jVar2 = jVarArr[i5];
                        n nVar = jVar2.f1336a;
                        if (nVar.f1350a >= nVar.f1351b) {
                            jVar2.f1338c = false;
                            break;
                        }
                    }
                    i5++;
                }
            }
            return true;
        }

        private void a(int i, float f) {
            Arrays.fill(this.t, 0);
            int childCount = GridLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = GridLayout.this.getChildAt(i2);
                if (childAt.getVisibility() != 8) {
                    LayoutParams a2 = GridLayout.this.a(childAt);
                    float f2 = (this.f1339a ? a2.f1332b : a2.f1331a).f1359d;
                    if (f2 != 0.0f) {
                        int round = Math.round((i * f2) / f);
                        this.t[i2] = round;
                        i -= round;
                        f -= f2;
                    }
                }
            }
        }

        private void a(int[] iArr) {
            if (!u()) {
                d(iArr);
            } else {
                e(iArr);
            }
            if (!this.u) {
                int i = iArr[0];
                int length = iArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    iArr[i2] = iArr[i2] - i;
                }
            }
        }

        private int a(int i, int i2) {
            b(i, i2);
            return c(f());
        }

        public int a(int i) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode == Integer.MIN_VALUE) {
                return a(0, size);
            }
            if (mode == 0) {
                return a(0, 100000);
            }
            if (mode != 1073741824) {
                return 0;
            }
            return a(size, size);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class n {

        /* renamed from: a  reason: collision with root package name */
        public final int f1350a;

        /* renamed from: b  reason: collision with root package name */
        public final int f1351b;

        public n(int i, int i2) {
            this.f1350a = i;
            this.f1351b = i2;
        }

        n a() {
            return new n(this.f1351b, this.f1350a);
        }

        int b() {
            return this.f1351b - this.f1350a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || n.class != obj.getClass()) {
                return false;
            }
            n nVar = (n) obj;
            return this.f1351b == nVar.f1351b && this.f1350a == nVar.f1350a;
        }

        public int hashCode() {
            return (this.f1350a * 31) + this.f1351b;
        }

        public String toString() {
            return "[" + this.f1350a + ", " + this.f1351b + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class p<K, V> {

        /* renamed from: a  reason: collision with root package name */
        public final int[] f1353a;

        /* renamed from: b  reason: collision with root package name */
        public final K[] f1354b;

        /* renamed from: c  reason: collision with root package name */
        public final V[] f1355c;

        p(K[] kArr, V[] vArr) {
            this.f1353a = a(kArr);
            this.f1354b = (K[]) a(kArr, this.f1353a);
            this.f1355c = (V[]) a(vArr, this.f1353a);
        }

        public V a(int i) {
            return this.f1355c[this.f1353a[i]];
        }

        private static <K> int[] a(K[] kArr) {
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

        private static <K> K[] a(K[] kArr, int[] iArr) {
            int length = kArr.length;
            K[] kArr2 = (K[]) ((Object[]) Array.newInstance(kArr.getClass().getComponentType(), GridLayout.a(iArr, -1) + 1));
            for (int i = 0; i < length; i++) {
                kArr2[iArr[i]] = kArr[i];
            }
            return kArr2;
        }
    }

    static {
        i iVar = T0;
        V0 = iVar;
        i iVar2 = U0;
        W0 = iVar2;
        X0 = iVar;
        Y0 = iVar2;
        Z0 = a(X0, Y0);
        a1 = a(Y0, X0);
    }

    public GridLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.o0 = new l(true);
        this.p0 = new l(false);
        this.q0 = 0;
        this.r0 = false;
        this.s0 = 1;
        this.u0 = 0;
        this.v0 = E0;
        this.t0 = context.getResources().getDimensionPixelOffset(R.dimen.default_gap);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.GridLayout);
        try {
            setRowCount(obtainStyledAttributes.getInt(M0, Integer.MIN_VALUE));
            setColumnCount(obtainStyledAttributes.getInt(N0, Integer.MIN_VALUE));
            setOrientation(obtainStyledAttributes.getInt(L0, 0));
            setUseDefaultMargins(obtainStyledAttributes.getBoolean(O0, false));
            setAlignmentMode(obtainStyledAttributes.getInt(P0, 1));
            setRowOrderPreserved(obtainStyledAttributes.getBoolean(Q0, true));
            setColumnOrderPreserved(obtainStyledAttributes.getBoolean(R0, true));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    static boolean a(int i2) {
        return (i2 & 2) != 0;
    }

    private int c(View view, boolean z, boolean z2) {
        if (this.s0 == 1) {
            return a(view, z, z2);
        }
        l lVar = z ? this.o0 : this.p0;
        int[] e2 = z2 ? lVar.e() : lVar.g();
        LayoutParams a2 = a(view);
        n nVar = (z ? a2.f1332b : a2.f1331a).f1357b;
        return e2[z2 ? nVar.f1350a : nVar.f1351b];
    }

    private void d() {
        int i2 = this.u0;
        if (i2 == 0) {
            h();
            this.u0 = c();
        } else if (i2 != c()) {
            this.v0.println("The fields of some layout parameters were modified in between layout operations. Check the javadoc for GridLayout.LayoutParams#rowSpec.");
            e();
            d();
        }
    }

    private void e() {
        this.u0 = 0;
        l lVar = this.o0;
        if (lVar != null) {
            lVar.h();
        }
        l lVar2 = this.p0;
        if (lVar2 != null) {
            lVar2.h();
        }
        f();
    }

    private void f() {
        l lVar = this.o0;
        if (lVar != null && this.p0 != null) {
            lVar.i();
            this.p0.i();
        }
    }

    private boolean g() {
        return ViewCompat.y(this) == 1;
    }

    private void h() {
        boolean z = this.q0 == 0;
        int i2 = (z ? this.o0 : this.p0).f1340b;
        if (i2 == Integer.MIN_VALUE) {
            i2 = 0;
        }
        int[] iArr = new int[i2];
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i5).getLayoutParams();
            q qVar = z ? layoutParams.f1331a : layoutParams.f1332b;
            n nVar = qVar.f1357b;
            boolean z2 = qVar.f1356a;
            int b2 = nVar.b();
            if (z2) {
                i3 = nVar.f1350a;
            }
            q qVar2 = z ? layoutParams.f1332b : layoutParams.f1331a;
            n nVar2 = qVar2.f1357b;
            boolean z3 = qVar2.f1356a;
            int a2 = a(nVar2, z3, i2);
            if (z3) {
                i4 = nVar2.f1350a;
            }
            if (i2 != 0) {
                if (!z2 || !z3) {
                    while (true) {
                        int i6 = i4 + a2;
                        if (a(iArr, i3, i4, i6)) {
                            break;
                        } else if (z3) {
                            i3++;
                        } else if (i6 <= i2) {
                            i4++;
                        } else {
                            i3++;
                            i4 = 0;
                        }
                    }
                }
                b(iArr, i4, i4 + a2, i3 + b2);
            }
            if (z) {
                a(layoutParams, i3, b2, i4, a2);
            } else {
                a(layoutParams, i4, a2, i3, b2);
            }
            i4 += a2;
        }
    }

    public boolean a() {
        return this.o0.j();
    }

    public boolean b() {
        return this.p0.j();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof LayoutParams)) {
            return false;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        a(layoutParams2, true);
        a(layoutParams2, false);
        return true;
    }

    public int getAlignmentMode() {
        return this.s0;
    }

    public int getColumnCount() {
        return this.o0.b();
    }

    public int getOrientation() {
        return this.q0;
    }

    public Printer getPrinter() {
        return this.v0;
    }

    public int getRowCount() {
        return this.p0.b();
    }

    public boolean getUseDefaultMargins() {
        return this.r0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        GridLayout gridLayout = this;
        d();
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        gridLayout.o0.b((i6 - paddingLeft) - paddingRight);
        gridLayout.p0.b(((i5 - i3) - paddingTop) - paddingBottom);
        int[] f2 = gridLayout.o0.f();
        int[] f3 = gridLayout.p0.f();
        int childCount = getChildCount();
        boolean z2 = false;
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = gridLayout.getChildAt(i7);
            if (childAt.getVisibility() == 8) {
                f2 = f2;
                f3 = f3;
            } else {
                LayoutParams a2 = gridLayout.a(childAt);
                q qVar = a2.f1332b;
                q qVar2 = a2.f1331a;
                n nVar = qVar.f1357b;
                n nVar2 = qVar2.f1357b;
                int i8 = f2[nVar.f1350a];
                int i9 = f3[nVar2.f1350a];
                int i10 = f2[nVar.f1351b] - i8;
                int i11 = f3[nVar2.f1351b] - i9;
                int b2 = gridLayout.b(childAt, true);
                int b3 = gridLayout.b(childAt, z2);
                i a3 = qVar.a(true);
                i a4 = qVar2.a(z2);
                m a5 = gridLayout.o0.d().a(i7);
                m a6 = gridLayout.p0.d().a(i7);
                f2 = f2;
                int a7 = a3.a(childAt, i10 - a5.a(true));
                int a8 = a4.a(childAt, i11 - a6.a(true));
                int c2 = gridLayout.c(childAt, true, true);
                int c3 = gridLayout.c(childAt, false, true);
                int c4 = gridLayout.c(childAt, true, false);
                int i12 = c2 + c4;
                int c5 = c3 + gridLayout.c(childAt, false, false);
                int a9 = a5.a(this, childAt, a3, b2 + i12, true);
                f3 = f3;
                int a10 = a6.a(this, childAt, a4, b3 + c5, false);
                int b4 = a3.b(childAt, b2, i10 - i12);
                int b5 = a4.b(childAt, b3, i11 - c5);
                int i13 = i8 + a7 + a9;
                int i14 = !g() ? paddingLeft + c2 + i13 : (((i6 - b4) - paddingRight) - c4) - i13;
                int i15 = paddingTop + i9 + a8 + a10 + c3;
                if (!(b4 == childAt.getMeasuredWidth() && b5 == childAt.getMeasuredHeight())) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(b4, 1073741824), View.MeasureSpec.makeMeasureSpec(b5, 1073741824));
                }
                childAt.layout(i14, i15, b4 + i14, b5 + i15);
            }
            i7++;
            gridLayout = this;
            z2 = false;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        d();
        f();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int a2 = a(i2, -paddingLeft);
        int a3 = a(i3, -paddingTop);
        a(a2, a3, true);
        if (this.q0 == 0) {
            i5 = this.o0.a(a2);
            a(a2, a3, false);
            i4 = this.p0.a(a3);
        } else {
            i4 = this.p0.a(a3);
            a(a2, a3, false);
            i5 = this.o0.a(a2);
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i5 + paddingLeft, getSuggestedMinimumWidth()), i2, 0), View.resolveSizeAndState(Math.max(i4 + paddingTop, getSuggestedMinimumHeight()), i3, 0));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        e();
    }

    public void setAlignmentMode(int i2) {
        this.s0 = i2;
        requestLayout();
    }

    public void setColumnCount(int i2) {
        this.o0.c(i2);
        e();
        requestLayout();
    }

    public void setColumnOrderPreserved(boolean z) {
        this.o0.a(z);
        e();
        requestLayout();
    }

    public void setOrientation(int i2) {
        if (this.q0 != i2) {
            this.q0 = i2;
            e();
            requestLayout();
        }
    }

    public void setPrinter(Printer printer) {
        if (printer == null) {
            printer = F0;
        }
        this.v0 = printer;
    }

    public void setRowCount(int i2) {
        this.p0.c(i2);
        e();
        requestLayout();
    }

    public void setRowOrderPreserved(boolean z) {
        this.p0.a(z);
        e();
        requestLayout();
    }

    public void setUseDefaultMargins(boolean z) {
        this.r0 = z;
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e extends i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f1333a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ i f1334b;

        e(i iVar, i iVar2) {
            this.f1333a = iVar;
            this.f1334b = iVar2;
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        int a(View view, int i) {
            boolean z = true;
            if (ViewCompat.y(view) != 1) {
                z = false;
            }
            return (!z ? this.f1333a : this.f1334b).a(view, i);
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        String b() {
            return "SWITCHING[L:" + this.f1333a.b() + ", R:" + this.f1334b.b() + "]";
        }

        @Override // androidx.gridlayout.widget.GridLayout.i
        public int a(View view, int i, int i2) {
            boolean z = true;
            if (ViewCompat.y(view) != 1) {
                z = false;
            }
            return (!z ? this.f1333a : this.f1334b).a(view, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class o {

        /* renamed from: a  reason: collision with root package name */
        public int f1352a;

        public o() {
            a();
        }

        public void a() {
            this.f1352a = Integer.MIN_VALUE;
        }

        public String toString() {
            return Integer.toString(this.f1352a);
        }

        public o(int i) {
            this.f1352a = i;
        }
    }

    static int a(int[] iArr, int i2) {
        for (int i3 : iArr) {
            i2 = Math.max(i2, i3);
        }
        return i2;
    }

    private int b(View view, boolean z, boolean z2) {
        if (view.getClass() == Space.class || view.getClass() == android.widget.Space.class) {
            return 0;
        }
        return this.t0 / 2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class m {

        /* renamed from: a  reason: collision with root package name */
        public int f1347a;

        /* renamed from: b  reason: collision with root package name */
        public int f1348b;

        /* renamed from: c  reason: collision with root package name */
        public int f1349c;

        m() {
            a();
        }

        protected void a() {
            this.f1347a = Integer.MIN_VALUE;
            this.f1348b = Integer.MIN_VALUE;
            this.f1349c = 2;
        }

        public String toString() {
            return "Bounds{before=" + this.f1347a + ", after=" + this.f1348b + '}';
        }

        protected void a(int i, int i2) {
            this.f1347a = Math.max(this.f1347a, i);
            this.f1348b = Math.max(this.f1348b, i2);
        }

        protected int a(boolean z) {
            if (z || !GridLayout.a(this.f1349c)) {
                return this.f1347a + this.f1348b;
            }
            return 100000;
        }

        protected int a(GridLayout gridLayout, View view, i iVar, int i, boolean z) {
            return this.f1347a - iVar.a(view, i, g0.a(gridLayout));
        }

        protected final void a(GridLayout gridLayout, View view, q qVar, l lVar, int i) {
            this.f1349c &= qVar.a();
            int a2 = qVar.a(lVar.f1339a).a(view, i, g0.a(gridLayout));
            a(a2, i - a2);
        }
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* loaded from: classes.dex */
    public static class q {
        static final q e = GridLayout.b(Integer.MIN_VALUE);
        static final float f = 0.0f;

        /* renamed from: a  reason: collision with root package name */
        final boolean f1356a;

        /* renamed from: b  reason: collision with root package name */
        final n f1357b;

        /* renamed from: c  reason: collision with root package name */
        final i f1358c;

        /* renamed from: d  reason: collision with root package name */
        final float f1359d;

        private q(boolean z, n nVar, i iVar, float f2) {
            this.f1356a = z;
            this.f1357b = nVar;
            this.f1358c = iVar;
            this.f1359d = f2;
        }

        public i a(boolean z) {
            i iVar = this.f1358c;
            if (iVar != GridLayout.S0) {
                return iVar;
            }
            if (this.f1359d == 0.0f) {
                return z ? GridLayout.X0 : GridLayout.c1;
            }
            return GridLayout.d1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || q.class != obj.getClass()) {
                return false;
            }
            q qVar = (q) obj;
            return this.f1358c.equals(qVar.f1358c) && this.f1357b.equals(qVar.f1357b);
        }

        public int hashCode() {
            return (this.f1357b.hashCode() * 31) + this.f1358c.hashCode();
        }

        final q a(n nVar) {
            return new q(this.f1356a, nVar, this.f1358c, this.f1359d);
        }

        q(boolean z, int i, int i2, i iVar, float f2) {
            this(z, new n(i, i2 + i), iVar, f2);
        }

        final q a(i iVar) {
            return new q(this.f1356a, this.f1357b, iVar, this.f1359d);
        }

        final int a() {
            return (this.f1358c == GridLayout.S0 && this.f1359d == 0.0f) ? 0 : 2;
        }
    }

    static <T> T[] a(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), tArr.length + tArr2.length));
        System.arraycopy(tArr, 0, tArr3, 0, tArr.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    private static void b(int[] iArr, int i2, int i3, int i4) {
        int length = iArr.length;
        Arrays.fill(iArr, Math.min(i2, length), Math.min(i3, length), i4);
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: c  reason: collision with root package name */
        private static final int f1329c = -2;

        /* renamed from: d  reason: collision with root package name */
        private static final int f1330d = -2;
        private static final int e = Integer.MIN_VALUE;
        private static final int f = Integer.MIN_VALUE;
        private static final int g = Integer.MIN_VALUE;
        private static final n h = new n(Integer.MIN_VALUE, -2147483647);
        private static final int i = h.b();
        private static final int j = R.styleable.GridLayout_Layout_android_layout_margin;
        private static final int k = R.styleable.GridLayout_Layout_android_layout_marginLeft;
        private static final int l = R.styleable.GridLayout_Layout_android_layout_marginTop;
        private static final int m = R.styleable.GridLayout_Layout_android_layout_marginRight;
        private static final int n = R.styleable.GridLayout_Layout_android_layout_marginBottom;
        private static final int o = R.styleable.GridLayout_Layout_layout_column;
        private static final int p = R.styleable.GridLayout_Layout_layout_columnSpan;
        private static final int q = R.styleable.GridLayout_Layout_layout_columnWeight;
        private static final int r = R.styleable.GridLayout_Layout_layout_row;
        private static final int s = R.styleable.GridLayout_Layout_layout_rowSpan;
        private static final int t = R.styleable.GridLayout_Layout_layout_rowWeight;
        private static final int u = R.styleable.GridLayout_Layout_layout_gravity;

        /* renamed from: a  reason: collision with root package name */
        public q f1331a;

        /* renamed from: b  reason: collision with root package name */
        public q f1332b;

        private LayoutParams(int i2, int i3, int i4, int i5, int i6, int i7, q qVar, q qVar2) {
            super(i2, i3);
            q qVar3 = q.e;
            this.f1331a = qVar3;
            this.f1332b = qVar3;
            setMargins(i4, i5, i6, i7);
            this.f1331a = qVar;
            this.f1332b = qVar2;
        }

        private void a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.GridLayout_Layout);
            try {
                int i2 = obtainStyledAttributes.getInt(u, 0);
                this.f1332b = GridLayout.a(obtainStyledAttributes.getInt(o, Integer.MIN_VALUE), obtainStyledAttributes.getInt(p, i), GridLayout.a(i2, true), obtainStyledAttributes.getFloat(q, 0.0f));
                this.f1331a = GridLayout.a(obtainStyledAttributes.getInt(r, Integer.MIN_VALUE), obtainStyledAttributes.getInt(s, i), GridLayout.a(i2, false), obtainStyledAttributes.getFloat(t, 0.0f));
            } finally {
                obtainStyledAttributes.recycle();
            }
        }

        private void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.GridLayout_Layout);
            try {
                int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(j, Integer.MIN_VALUE);
                ((ViewGroup.MarginLayoutParams) this).leftMargin = obtainStyledAttributes.getDimensionPixelSize(k, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).topMargin = obtainStyledAttributes.getDimensionPixelSize(l, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).rightMargin = obtainStyledAttributes.getDimensionPixelSize(m, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = obtainStyledAttributes.getDimensionPixelSize(n, dimensionPixelSize);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || LayoutParams.class != obj.getClass()) {
                return false;
            }
            LayoutParams layoutParams = (LayoutParams) obj;
            return this.f1332b.equals(layoutParams.f1332b) && this.f1331a.equals(layoutParams.f1331a);
        }

        public int hashCode() {
            return (this.f1331a.hashCode() * 31) + this.f1332b.hashCode();
        }

        @Override // android.view.ViewGroup.LayoutParams
        protected void setBaseAttributes(TypedArray typedArray, int i2, int i3) {
            ((ViewGroup.MarginLayoutParams) this).width = typedArray.getLayoutDimension(i2, -2);
            ((ViewGroup.MarginLayoutParams) this).height = typedArray.getLayoutDimension(i3, -2);
        }

        public LayoutParams(q qVar, q qVar2) {
            this(-2, -2, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, qVar, qVar2);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public LayoutParams() {
            /*
                r1 = this;
                androidx.gridlayout.widget.GridLayout$q r0 = androidx.gridlayout.widget.GridLayout.q.e
                r1.<init>(r0, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.gridlayout.widget.GridLayout.LayoutParams.<init>():void");
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            q qVar = q.e;
            this.f1331a = qVar;
            this.f1332b = qVar;
        }

        final void b(n nVar) {
            this.f1331a = this.f1331a.a(nVar);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            q qVar = q.e;
            this.f1331a = qVar;
            this.f1332b = qVar;
        }

        public void a(int i2) {
            this.f1331a = this.f1331a.a(GridLayout.a(i2, false));
            this.f1332b = this.f1332b.a(GridLayout.a(i2, true));
        }

        final void a(n nVar) {
            this.f1332b = this.f1332b.a(nVar);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            q qVar = q.e;
            this.f1331a = qVar;
            this.f1332b = qVar;
            this.f1331a = layoutParams.f1331a;
            this.f1332b = layoutParams.f1332b;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            q qVar = q.e;
            this.f1331a = qVar;
            this.f1332b = qVar;
            b(context, attributeSet);
            a(context, attributeSet);
        }
    }

    static i a(int i2, boolean z) {
        int i3 = (i2 & (z ? 7 : 112)) >> (z ? 0 : 4);
        if (i3 == 1) {
            return b1;
        }
        if (i3 == 3) {
            return z ? Z0 : V0;
        }
        if (i3 == 5) {
            return z ? a1 : W0;
        }
        if (i3 == 7) {
            return d1;
        }
        if (i3 == 8388611) {
            return X0;
        }
        if (i3 != 8388613) {
            return S0;
        }
        return Y0;
    }

    private int b(View view, boolean z) {
        return z ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    public static q b(int i2, int i3) {
        return a(i2, i3, S0);
    }

    public static q b(int i2) {
        return b(i2, 1);
    }

    private int c(View view, boolean z) {
        return c(view, z, true) + c(view, z, false);
    }

    private int c() {
        int childCount = getChildCount();
        int i2 = 1;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                i2 = (i2 * 31) + ((LayoutParams) childAt.getLayoutParams()).hashCode();
            }
        }
        return i2;
    }

    private int a(View view, boolean z, boolean z2, boolean z3) {
        return b(view, z2, z3);
    }

    private int a(View view, LayoutParams layoutParams, boolean z, boolean z2) {
        boolean z3 = false;
        if (!this.r0) {
            return 0;
        }
        q qVar = z ? layoutParams.f1332b : layoutParams.f1331a;
        l lVar = z ? this.o0 : this.p0;
        n nVar = qVar.f1357b;
        if (!((!z || !g()) ? z2 : !z2) ? nVar.f1351b == lVar.b() : nVar.f1350a == 0) {
            z3 = true;
        }
        return a(view, z3, z, z2);
    }

    public GridLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GridLayout(Context context) {
        this(context, null);
    }

    int a(View view, boolean z, boolean z2) {
        int i2;
        LayoutParams a2 = a(view);
        if (z) {
            i2 = z2 ? ((ViewGroup.MarginLayoutParams) a2).leftMargin : ((ViewGroup.MarginLayoutParams) a2).rightMargin;
        } else {
            i2 = z2 ? ((ViewGroup.MarginLayoutParams) a2).topMargin : ((ViewGroup.MarginLayoutParams) a2).bottomMargin;
        }
        return i2 == Integer.MIN_VALUE ? a(view, a2, z, z2) : i2;
    }

    private static boolean a(int[] iArr, int i2, int i3, int i4) {
        if (i4 > iArr.length) {
            return false;
        }
        while (i3 < i4) {
            if (iArr[i3] > i2) {
                return false;
            }
            i3++;
        }
        return true;
    }

    private static void a(LayoutParams layoutParams, int i2, int i3, int i4, int i5) {
        layoutParams.b(new n(i2, i3 + i2));
        layoutParams.a(new n(i4, i5 + i4));
    }

    private static int a(n nVar, boolean z, int i2) {
        int b2 = nVar.b();
        if (i2 == 0) {
            return b2;
        }
        return Math.min(b2, i2 - (z ? Math.min(nVar.f1350a, i2) : 0));
    }

    final LayoutParams a(View view) {
        return (LayoutParams) view.getLayoutParams();
    }

    static void a(String str) {
        throw new IllegalArgumentException(str + ". ");
    }

    private void a(LayoutParams layoutParams, boolean z) {
        String str = z ? "column" : "row";
        n nVar = (z ? layoutParams.f1332b : layoutParams.f1331a).f1357b;
        int i2 = nVar.f1350a;
        if (i2 != Integer.MIN_VALUE && i2 < 0) {
            a(str + " indices must be positive");
        }
        int i3 = (z ? this.o0 : this.p0).f1340b;
        if (i3 != Integer.MIN_VALUE) {
            if (nVar.f1351b > i3) {
                a(str + " indices (start + span) mustn't exceed the " + str + " count");
            }
            if (nVar.b() > i3) {
                a(str + " span mustn't exceed the " + str + " count");
            }
        }
    }

    private void a(Canvas canvas, int i2, int i3, int i4, int i5, Paint paint) {
        if (g()) {
            int width = getWidth();
            canvas.drawLine(width - i2, i3, width - i4, i5, paint);
            return;
        }
        canvas.drawLine(i2, i3, i4, i5, paint);
    }

    private void a(View view, int i2, int i3, int i4, int i5) {
        view.measure(ViewGroup.getChildMeasureSpec(i2, c(view, true), i4), ViewGroup.getChildMeasureSpec(i3, c(view, false), i5));
    }

    private void a(int i2, int i3, boolean z) {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                LayoutParams a2 = a(childAt);
                if (z) {
                    a(childAt, i2, i3, ((ViewGroup.MarginLayoutParams) a2).width, ((ViewGroup.MarginLayoutParams) a2).height);
                } else {
                    boolean z2 = this.q0 == 0;
                    q qVar = z2 ? a2.f1332b : a2.f1331a;
                    if (qVar.a(z2) == d1) {
                        n nVar = qVar.f1357b;
                        int[] f2 = (z2 ? this.o0 : this.p0).f();
                        int c2 = (f2[nVar.f1351b] - f2[nVar.f1350a]) - c(childAt, z2);
                        if (z2) {
                            a(childAt, i2, i3, c2, ((ViewGroup.MarginLayoutParams) a2).height);
                        } else {
                            a(childAt, i2, i3, ((ViewGroup.MarginLayoutParams) a2).width, c2);
                        }
                    }
                }
            }
        }
    }

    static int a(int i2, int i3) {
        return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3 + i2), View.MeasureSpec.getMode(i2));
    }

    final int a(View view, boolean z) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        return b(view, z) + c(view, z);
    }

    public static q a(int i2, int i3, i iVar, float f2) {
        return new q(i2 != Integer.MIN_VALUE, i2, i3, iVar, f2);
    }

    public static q a(int i2, i iVar, float f2) {
        return a(i2, 1, iVar, f2);
    }

    public static q a(int i2, int i3, float f2) {
        return a(i2, i3, S0, f2);
    }

    public static q a(int i2, float f2) {
        return a(i2, 1, f2);
    }

    public static q a(int i2, int i3, i iVar) {
        return a(i2, i3, iVar, 0.0f);
    }

    public static q a(int i2, i iVar) {
        return a(i2, 1, iVar);
    }

    private static i a(i iVar, i iVar2) {
        return new e(iVar, iVar2);
    }
}
