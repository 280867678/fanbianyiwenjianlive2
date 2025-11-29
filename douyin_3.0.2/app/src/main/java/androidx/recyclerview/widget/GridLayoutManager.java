package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: E */
    private static final boolean f5926E = false;

    /* renamed from: F */
    private static final String f5927F = "GridLayoutManager";

    /* renamed from: a */
    public static final int f5928a = -1;

    /* renamed from: d */
    int[] f5931d;

    /* renamed from: e */
    View[] f5932e;

    /* renamed from: b */
    boolean f5929b = false;

    /* renamed from: c */
    int f5930c = -1;

    /* renamed from: f */
    final SparseIntArray f5933f = new SparseIntArray();

    /* renamed from: g */
    final SparseIntArray f5934g = new SparseIntArray();

    /* renamed from: h */
    AbstractC0790b f5935h = new C0789a();

    /* renamed from: i */
    final Rect f5936i = new Rect();

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m33118a(m32799a(context, attributeSet, i, i2).f6156b);
    }

    public GridLayoutManager(Context context, int i) {
        super(context);
        m33118a(i);
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        m33118a(i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: a */
    public void mo33076a(boolean z) {
        if (!z) {
            super.mo33076a(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public int mo32545a(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        if (this.f5956n == 0) {
            return this.f5930c;
        }
        if (rVar.m32613i() < 1) {
            return 0;
        }
        return m33113a(mVar, rVar, rVar.m32613i() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: b */
    public int mo32526b(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        if (this.f5956n == 1) {
            return this.f5930c;
        }
        if (rVar.m32613i() < 1) {
            return 0;
        }
        return m33113a(mVar, rVar, rVar.m32613i() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo32544a(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, View view, AccessibilityNodeInfoCompat dVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.m32789a(view, dVar);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int a = m33113a(mVar, rVar, layoutParams2.m32849h());
        if (this.f5956n == 0) {
            dVar.m35055c(AccessibilityNodeInfoCompat.C0476c.m34963a(layoutParams2.m33100a(), layoutParams2.m33099b(), a, 1, this.f5930c > 1 && layoutParams2.m33099b() == this.f5930c, false));
        } else {
            dVar.m35055c(AccessibilityNodeInfoCompat.C0476c.m34963a(a, 1, layoutParams2.m33100a(), layoutParams2.m33099b(), this.f5930c > 1 && layoutParams2.m33099b() == this.f5930c, false));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: c */
    public void mo7748c(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        if (rVar.m32620c()) {
            m33109ac();
        }
        super.mo7748c(mVar, rVar);
        m33110ab();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11902a(RecyclerView.C0829r rVar) {
        super.mo11902a(rVar);
        this.f5929b = false;
    }

    /* renamed from: ab */
    private void m33110ab() {
        this.f5933f.clear();
        this.f5934g.clear();
    }

    /* renamed from: ac */
    private void m33109ac() {
        int G = m32825G();
        for (int i = 0; i < G; i++) {
            LayoutParams layoutParams = (LayoutParams) m32732j(i).getLayoutParams();
            int h = layoutParams.m32849h();
            this.f5933f.put(h, layoutParams.m33099b());
            this.f5934g.put(h, layoutParams.m33100a());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24149a(RecyclerView recyclerView, int i, int i2) {
        this.f5935h.m33098a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24151a(RecyclerView recyclerView) {
        this.f5935h.m33098a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: b */
    public void mo24137b(RecyclerView recyclerView, int i, int i2) {
        this.f5935h.m33098a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24147a(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.f5935h.m33098a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24148a(RecyclerView recyclerView, int i, int i2, int i3) {
        this.f5935h.m33098a();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public RecyclerView.LayoutParams mo6856a() {
        if (this.f5956n == 0) {
            return new LayoutParams(-2, -1);
        }
        return new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public RecyclerView.LayoutParams mo32554a(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public RecyclerView.LayoutParams mo32549a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public boolean mo32547a(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* renamed from: a */
    public void m33114a(AbstractC0790b bVar) {
        this.f5935h = bVar;
    }

    /* renamed from: b */
    public AbstractC0790b m33106b() {
        return this.f5935h;
    }

    /* renamed from: ad */
    private void m33108ad() {
        int i;
        if (mo11854k() == 1) {
            i = (m32822J() - m32818N()) - m32820L();
        } else {
            i = (m32821K() - m32817O()) - m32819M();
        }
        m33101n(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo32553a(Rect rect, int i, int i2) {
        int i3;
        int i4;
        if (this.f5931d == null) {
            super.mo32553a(rect, i, i2);
        }
        int L = m32820L() + m32818N();
        int M = m32819M() + m32817O();
        if (this.f5956n == 1) {
            i4 = m32806a(i2, rect.height() + M, m32809X());
            int[] iArr = this.f5931d;
            i3 = m32806a(i, iArr[iArr.length - 1] + L, m32810W());
        } else {
            i3 = m32806a(i, rect.width() + L, m32810W());
            int[] iArr2 = this.f5931d;
            i4 = m32806a(i2, iArr2[iArr2.length - 1] + M, m32809X());
        }
        mo28425g(i3, i4);
    }

    /* renamed from: n */
    private void m33101n(int i) {
        this.f5931d = m33111a(this.f5931d, this.f5930c, i);
    }

    /* renamed from: a */
    static int[] m33111a(int[] iArr, int i, int i2) {
        int i3;
        if (!(iArr != null && iArr.length == i + 1 && iArr[iArr.length - 1] == i2)) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i6 = i2 % i;
        int i7 = 0;
        for (int i8 = 1; i8 <= i; i8++) {
            i4 += i6;
            if (i4 <= 0 || i - i4 >= i6) {
                i3 = i5;
            } else {
                i3 = i5 + 1;
                i4 -= i;
            }
            i7 += i3;
            iArr[i8] = i7;
        }
        return iArr;
    }

    /* renamed from: a */
    int m33117a(int i, int i2) {
        if (this.f5956n != 1 || !m33046m()) {
            int[] iArr = this.f5931d;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.f5931d;
        int i3 = this.f5930c;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: a */
    public void mo33080a(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, LinearLayoutManager.C0792a aVar, int i) {
        super.mo33080a(mVar, rVar, aVar, i);
        m33108ad();
        if (rVar.m32613i() > 0 && !rVar.m32620c()) {
            m33104b(mVar, rVar, aVar, i);
        }
        m33107ae();
    }

    /* renamed from: ae */
    private void m33107ae() {
        View[] viewArr = this.f5932e;
        if (viewArr == null || viewArr.length != this.f5930c) {
            this.f5932e = new View[this.f5930c];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public int mo7754a(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        m33108ad();
        m33107ae();
        return super.mo7754a(i, mVar, rVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: b */
    public int mo7750b(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        m33108ad();
        m33107ae();
        return super.mo7750b(i, mVar, rVar);
    }

    /* renamed from: b */
    private void m33104b(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, LinearLayoutManager.C0792a aVar, int i) {
        boolean z = i == 1;
        int b = m33105b(mVar, rVar, aVar.f5967b);
        if (z) {
            while (b > 0 && aVar.f5967b > 0) {
                aVar.f5967b--;
                b = m33105b(mVar, rVar, aVar.f5967b);
            }
            return;
        }
        int i2 = rVar.m32613i() - 1;
        int i3 = aVar.f5967b;
        while (i3 < i2) {
            int i4 = i3 + 1;
            int b2 = m33105b(mVar, rVar, i4);
            if (b2 <= b) {
                break;
            }
            i3 = i4;
            b = b2;
        }
        aVar.f5967b = i3;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: a */
    View mo33082a(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, int i, int i2, int i3) {
        m33044n();
        int d = this.f5957o.mo31973d();
        int e = this.f5957o.mo31971e();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View j = m32732j(i);
            int e2 = m32746e(j);
            if (e2 >= 0 && e2 < i3 && m33105b(mVar, rVar, e2) == 0) {
                if (((RecyclerView.LayoutParams) j.getLayoutParams()).m32852e()) {
                    if (view2 == null) {
                        view2 = j;
                    }
                } else if (this.f5957o.mo31977a(j) < e && this.f5957o.mo31975b(j) >= d) {
                    return j;
                } else {
                    if (view == null) {
                        view = j;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    /* renamed from: a */
    private int m33113a(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, int i) {
        if (!rVar.m32620c()) {
            return this.f5935h.m33092c(i, this.f5930c);
        }
        int b = mVar.m32683b(i);
        if (b != -1) {
            return this.f5935h.m33092c(b, this.f5930c);
        }
        Log.w(f5927F, "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    /* renamed from: b */
    private int m33105b(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, int i) {
        if (!rVar.m32620c()) {
            return this.f5935h.m33093b(i, this.f5930c);
        }
        int i2 = this.f5934g.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b = mVar.m32683b(i);
        if (b != -1) {
            return this.f5935h.m33093b(b, this.f5930c);
        }
        Log.w(f5927F, "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    /* renamed from: c */
    private int m33102c(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, int i) {
        if (!rVar.m32620c()) {
            return this.f5935h.mo9814a(i);
        }
        int i2 = this.f5933f.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int b = mVar.m32683b(i);
        if (b != -1) {
            return this.f5935h.mo9814a(b);
        }
        Log.w(f5927F, "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: a */
    void mo33077a(RecyclerView.C0829r rVar, LinearLayoutManager.C0794c cVar, RecyclerView.AbstractC0811g.AbstractC0814a aVar) {
        int i = this.f5930c;
        for (int i2 = 0; i2 < this.f5930c && cVar.m33021a(rVar) && i > 0; i2++) {
            int i3 = cVar.f5985k;
            aVar.mo32113b(i3, Math.max(0, cVar.f5988n));
            i -= this.f5935h.mo9814a(i3);
            cVar.f5985k += cVar.f5986l;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a4, code lost:
        r22.f5972b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a6, code lost:
        return;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void mo33079a(androidx.recyclerview.widget.RecyclerView.C0822m r19, androidx.recyclerview.widget.RecyclerView.C0829r r20, androidx.recyclerview.widget.LinearLayoutManager.C0794c r21, androidx.recyclerview.widget.LinearLayoutManager.C0793b r22) {
        /*
            Method dump skipped, instructions count: 587
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.mo33079a(androidx.recyclerview.widget.RecyclerView$m, androidx.recyclerview.widget.RecyclerView$r, androidx.recyclerview.widget.LinearLayoutManager$c, androidx.recyclerview.widget.LinearLayoutManager$b):void");
    }

    /* renamed from: a */
    private void m33115a(View view, int i, boolean z) {
        int i2;
        int i3;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.f6130e;
        int i4 = rect.top + rect.bottom + layoutParams.topMargin + layoutParams.bottomMargin;
        int i5 = rect.left + rect.right + layoutParams.leftMargin + layoutParams.rightMargin;
        int a = m33117a(layoutParams.f5938b, layoutParams.f5939c);
        if (this.f5956n == 1) {
            i2 = m32805a(a, i, i5, layoutParams.width, false);
            i3 = m32805a(this.f5957o.mo31967g(), m32823I(), i4, layoutParams.height, true);
        } else {
            i3 = m32805a(a, i, i4, layoutParams.height, false);
            i2 = m32805a(this.f5957o.mo31967g(), m32824H(), i5, layoutParams.width, true);
        }
        m33116a(view, i2, i3, z);
    }

    /* renamed from: a */
    private void m33119a(float f, int i) {
        m33101n(Math.max(Math.round(f * this.f5930c), i));
    }

    /* renamed from: a */
    private void m33116a(View view, int i, int i2, boolean z) {
        boolean z2;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (z) {
            z2 = m32794a(view, i, i2, layoutParams);
        } else {
            z2 = m32766b(view, i, i2, layoutParams);
        }
        if (z2) {
            view.measure(i, i2);
        }
    }

    /* renamed from: a */
    private void m33112a(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, int i, int i2, boolean z) {
        int i3;
        int i4;
        int i5 = 0;
        int i6 = -1;
        if (z) {
            i6 = i;
            i4 = 0;
            i3 = 1;
        } else {
            i4 = i - 1;
            i3 = -1;
        }
        while (i4 != i6) {
            View view = this.f5932e[i4];
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.f5939c = m33102c(mVar, rVar, m32746e(view));
            layoutParams.f5938b = i5;
            i5 += layoutParams.f5939c;
            i4 += i3;
        }
    }

    /* renamed from: c */
    public int m33103c() {
        return this.f5930c;
    }

    /* renamed from: a */
    public void m33118a(int i) {
        if (i != this.f5930c) {
            this.f5929b = true;
            if (i >= 1) {
                this.f5930c = i;
                this.f5935h.m33098a();
                m32717y();
                return;
            }
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
        }
    }

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0790b {

        /* renamed from: a */
        final SparseIntArray f5940a = new SparseIntArray();

        /* renamed from: b */
        private boolean f5941b = false;

        /* renamed from: a */
        public abstract int mo9814a(int i);

        /* renamed from: a */
        public void m33096a(boolean z) {
            this.f5941b = z;
        }

        /* renamed from: a */
        public void m33098a() {
            this.f5940a.clear();
        }

        /* renamed from: b */
        public boolean m33095b() {
            return this.f5941b;
        }

        /* renamed from: b */
        int m33093b(int i, int i2) {
            if (!this.f5941b) {
                return mo33097a(i, i2);
            }
            int i3 = this.f5940a.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int a = mo33097a(i, i2);
            this.f5940a.put(i, a);
            return a;
        }

        /* renamed from: a */
        public int mo33097a(int i, int i2) {
            int i3;
            int i4;
            int b;
            int a = mo9814a(i);
            if (a == i2) {
                return 0;
            }
            if (!this.f5941b || this.f5940a.size() <= 0 || (b = m33094b(i)) < 0) {
                i4 = 0;
                i3 = 0;
            } else {
                i3 = this.f5940a.get(b) + mo9814a(b);
                i4 = b + 1;
            }
            while (i4 < i) {
                int a2 = mo9814a(i4);
                i3 += a2;
                if (i3 == i2) {
                    i3 = 0;
                } else if (i3 > i2) {
                    i3 = a2;
                }
                i4++;
            }
            if (a + i3 <= i2) {
                return i3;
            }
            return 0;
        }

        /* renamed from: b */
        int m33094b(int i) {
            int size = this.f5940a.size() - 1;
            int i2 = 0;
            while (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                if (this.f5940a.keyAt(i3) < i) {
                    i2 = i3 + 1;
                } else {
                    size = i3 - 1;
                }
            }
            int i4 = i2 - 1;
            if (i4 < 0 || i4 >= this.f5940a.size()) {
                return -1;
            }
            return this.f5940a.keyAt(i4);
        }

        /* renamed from: c */
        public int m33092c(int i, int i2) {
            int a = mo9814a(i);
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int a2 = mo9814a(i5);
                i3 += a2;
                if (i3 == i2) {
                    i4++;
                    i3 = 0;
                } else if (i3 > i2) {
                    i4++;
                    i3 = a2;
                }
            }
            return i3 + a > i2 ? i4 + 1 : i4;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public View mo11906a(View view, int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        int i2;
        int i3;
        int i4;
        View view2;
        boolean z;
        RecyclerView.C0822m mVar2 = mVar;
        RecyclerView.C0829r rVar2 = rVar;
        View g = m32738g(view);
        View view3 = null;
        if (g == null) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) g.getLayoutParams();
        int i5 = layoutParams.f5938b;
        int i6 = layoutParams.f5938b + layoutParams.f5939c;
        if (super.mo11906a(view, i, mVar, rVar) == null) {
            return null;
        }
        if ((m33058g(i) == 1) != this.f5958p) {
            i4 = m32825G() - 1;
            i3 = -1;
            i2 = -1;
        } else {
            i3 = m32825G();
            i4 = 0;
            i2 = 1;
        }
        boolean z2 = this.f5956n == 1 && m33046m();
        int a = m33113a(mVar2, rVar2, i4);
        View view4 = null;
        int i7 = -1;
        int i8 = 0;
        int i9 = 0;
        int i10 = -1;
        while (true) {
            if (i4 == i3) {
                view2 = view4;
                break;
            }
            int a2 = m33113a(mVar2, rVar2, i4);
            View j = m32732j(i4);
            if (j == g) {
                view2 = view4;
                break;
            }
            if (!j.hasFocusable() || a2 == a) {
                LayoutParams layoutParams2 = (LayoutParams) j.getLayoutParams();
                int i11 = layoutParams2.f5938b;
                g = g;
                i3 = i3;
                int i12 = layoutParams2.f5938b + layoutParams2.f5939c;
                if (j.hasFocusable() && i11 == i5 && i12 == i6) {
                    return j;
                }
                if ((!j.hasFocusable() || view3 != null) && (j.hasFocusable() || view4 != null)) {
                    int min = Math.min(i12, i6) - Math.max(i11, i5);
                    if (!j.hasFocusable()) {
                        if (view3 == null) {
                            i7 = i7;
                            view4 = view4;
                            boolean z3 = false;
                            if (m32786a(j, false, true)) {
                                i9 = i9;
                                if (min > i9) {
                                    i10 = i10;
                                    z = true;
                                } else if (min == i9) {
                                    i10 = i10;
                                    if (i11 > i10) {
                                        z3 = true;
                                    }
                                    if (z2 == z3) {
                                        z = true;
                                    }
                                } else {
                                    i10 = i10;
                                }
                            } else {
                                i9 = i9;
                                i10 = i10;
                            }
                        } else {
                            i7 = i7;
                            view4 = view4;
                            i9 = i9;
                            i10 = i10;
                        }
                        z = false;
                    } else if (min > i8) {
                        i7 = i7;
                        view4 = view4;
                        i9 = i9;
                        i10 = i10;
                        z = true;
                    } else {
                        if (min == i8) {
                            if (z2 == (i11 > i7)) {
                                i7 = i7;
                                view4 = view4;
                                i9 = i9;
                                i10 = i10;
                                z = true;
                            }
                        }
                        i7 = i7;
                        view4 = view4;
                        i9 = i9;
                        i10 = i10;
                        z = false;
                    }
                } else {
                    i7 = i7;
                    view4 = view4;
                    i9 = i9;
                    i10 = i10;
                    z = true;
                }
                if (z) {
                    if (j.hasFocusable()) {
                        int i13 = layoutParams2.f5938b;
                        i8 = Math.min(i12, i6) - Math.max(i11, i5);
                        view4 = view4;
                        i7 = i13;
                        i10 = i10;
                        view3 = j;
                    } else {
                        int i14 = layoutParams2.f5938b;
                        i9 = Math.min(i12, i6) - Math.max(i11, i5);
                        view4 = j;
                        i10 = i14;
                    }
                    i4 += i2;
                    mVar2 = mVar;
                    rVar2 = rVar;
                }
            } else if (view3 != null) {
                view2 = view4;
                break;
            } else {
                g = g;
                i7 = i7;
                view4 = view4;
                i3 = i3;
                i9 = i9;
                i10 = i10;
            }
            i4 += i2;
            mVar2 = mVar;
            rVar2 = rVar;
        }
        return view3 != null ? view3 : view2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: d */
    public boolean mo28430d() {
        return this.f5961s == null && !this.f5929b;
    }

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$a */
    /* loaded from: classes.dex */
    public static final class C0789a extends AbstractC0790b {
        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0790b
        /* renamed from: a */
        public int mo9814a(int i) {
            return 1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0790b
        /* renamed from: a */
        public int mo33097a(int i, int i2) {
            return i % i2;
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: a */
        public static final int f5937a = -1;

        /* renamed from: b */
        int f5938b = -1;

        /* renamed from: c */
        int f5939c = 0;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(RecyclerView.LayoutParams layoutParams) {
            super(layoutParams);
        }

        /* renamed from: a */
        public int m33100a() {
            return this.f5938b;
        }

        /* renamed from: b */
        public int m33099b() {
            return this.f5939c;
        }
    }
}
