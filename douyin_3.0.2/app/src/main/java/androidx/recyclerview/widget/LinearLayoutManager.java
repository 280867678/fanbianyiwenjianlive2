package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.AbstractC0811g implements RecyclerView.AbstractC0826q.AbstractC0828b, ItemTouchHelper.AbstractC0898e {

    /* renamed from: a */
    private static final String f5942a = "LinearLayoutManager";

    /* renamed from: b */
    private static final float f5943b = 0.33333334f;

    /* renamed from: j */
    static final boolean f5944j = false;

    /* renamed from: k */
    public static final int f5945k = 0;

    /* renamed from: l */
    public static final int f5946l = 1;

    /* renamed from: m */
    public static final int f5947m = Integer.MIN_VALUE;

    /* renamed from: E */
    private int f5948E;

    /* renamed from: c */
    private C0794c f5949c;

    /* renamed from: d */
    private boolean f5950d;

    /* renamed from: e */
    private boolean f5951e;

    /* renamed from: f */
    private boolean f5952f;

    /* renamed from: g */
    private boolean f5953g;

    /* renamed from: h */
    private boolean f5954h;

    /* renamed from: i */
    private final C0793b f5955i;

    /* renamed from: n */
    int f5956n;

    /* renamed from: o */
    OrientationHelper f5957o;

    /* renamed from: p */
    boolean f5958p;

    /* renamed from: q */
    int f5959q;

    /* renamed from: r */
    int f5960r;

    /* renamed from: s */
    SavedState f5961s;

    /* renamed from: t */
    final C0792a f5962t;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo33080a(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, C0792a aVar, int i) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: e */
    public boolean mo32511e() {
        return true;
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public LinearLayoutManager(Context context, int i, boolean z) {
        this.f5956n = 1;
        this.f5951e = false;
        this.f5958p = false;
        this.f5952f = false;
        this.f5953g = true;
        this.f5959q = -1;
        this.f5960r = Integer.MIN_VALUE;
        this.f5961s = null;
        this.f5962t = new C0792a();
        this.f5955i = new C0793b();
        this.f5948E = 2;
        mo11877b(i);
        mo11870c(z);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f5956n = 1;
        this.f5951e = false;
        this.f5958p = false;
        this.f5952f = false;
        this.f5953g = true;
        this.f5959q = -1;
        this.f5960r = Integer.MIN_VALUE;
        this.f5961s = null;
        this.f5962t = new C0792a();
        this.f5955i = new C0793b();
        this.f5948E = 2;
        RecyclerView.AbstractC0811g.C0815b a = m32799a(context, attributeSet, i, i2);
        mo11877b(a.f6155a);
        mo11870c(a.f6157c);
        mo33076a(a.f6158d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public RecyclerView.LayoutParams mo6856a() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    /* renamed from: f */
    public boolean mo11861f() {
        return this.f5954h;
    }

    /* renamed from: b */
    public void mo11875b(boolean z) {
        this.f5954h = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11901a(RecyclerView recyclerView, RecyclerView.C0822m mVar) {
        super.mo11901a(recyclerView, mVar);
        if (this.f5954h) {
            m32754c(mVar);
            mVar.m32700a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo32548a(AccessibilityEvent accessibilityEvent) {
        super.mo32548a(accessibilityEvent);
        if (m32825G() > 0) {
            accessibilityEvent.setFromIndex(m33039t());
            accessibilityEvent.setToIndex(m33037v());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: g */
    public Parcelable mo11859g() {
        SavedState savedState = this.f5961s;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        if (m32825G() > 0) {
            m33044n();
            boolean z = this.f5950d ^ this.f5958p;
            savedState2.f5965c = z;
            if (z) {
                View ab = m33074ab();
                savedState2.f5964b = this.f5957o.mo31971e() - this.f5957o.mo31975b(ab);
                savedState2.f5963a = m32746e(ab);
            } else {
                View c = m33063c();
                savedState2.f5963a = m32746e(c);
                savedState2.f5964b = this.f5957o.mo31977a(c) - this.f5957o.mo31973d();
            }
        } else {
            savedState2.m33033b();
        }
        return savedState2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11908a(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f5961s = (SavedState) parcelable;
            m32717y();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: h */
    public boolean mo11857h() {
        return this.f5956n == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: i */
    public boolean mo7841i() {
        return this.f5956n == 1;
    }

    /* renamed from: a */
    public void mo33076a(boolean z) {
        mo32535a((String) null);
        if (this.f5952f != z) {
            this.f5952f = z;
            m32717y();
        }
    }

    /* renamed from: j */
    public boolean m33052j() {
        return this.f5952f;
    }

    /* renamed from: k */
    public int mo11854k() {
        return this.f5956n;
    }

    /* renamed from: b */
    public void mo11877b(int i) {
        if (i == 0 || i == 1) {
            mo32535a((String) null);
            if (i != this.f5956n || this.f5957o == null) {
                this.f5957o = OrientationHelper.m31982a(this, i);
                this.f5962t.f5966a = this.f5957o;
                this.f5956n = i;
                m32717y();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation:" + i);
    }

    /* renamed from: b */
    private void m33072b() {
        if (this.f5956n == 1 || !m33046m()) {
            this.f5958p = this.f5951e;
        } else {
            this.f5958p = !this.f5951e;
        }
    }

    /* renamed from: l */
    public boolean mo11852l() {
        return this.f5951e;
    }

    /* renamed from: c */
    public void mo11870c(boolean z) {
        mo32535a((String) null);
        if (z != this.f5951e) {
            this.f5951e = z;
            m32717y();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: c */
    public View mo11873c(int i) {
        int G = m32825G();
        if (G == 0) {
            return null;
        }
        int e = i - m32746e(m32732j(0));
        if (e >= 0 && e < G) {
            View j = m32732j(e);
            if (m32746e(j) == i) {
                return j;
            }
        }
        return super.mo11873c(i);
    }

    /* renamed from: b */
    protected int m33065b(RecyclerView.C0829r rVar) {
        if (rVar.m32615g()) {
            return this.f5957o.mo31967g();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11900a(RecyclerView recyclerView, RecyclerView.C0829r rVar, int i) {
        LinearSmoothScroller qVar = new LinearSmoothScroller(recyclerView.getContext());
        qVar.m32648c(i);
        m32779a(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0826q.AbstractC0828b
    /* renamed from: d */
    public PointF mo32513d(int i) {
        if (m32825G() == 0) {
            return null;
        }
        boolean z = false;
        int i2 = 1;
        if (i < m32746e(m32732j(0))) {
            z = true;
        }
        if (z != this.f5958p) {
            i2 = -1;
        }
        if (this.f5956n == 0) {
            return new PointF(i2, 0.0f);
        }
        return new PointF(0.0f, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: c */
    public void mo7748c(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        int i;
        int i2;
        int i3;
        int i4;
        View c;
        int i5;
        int i6 = -1;
        if (!(this.f5961s == null && this.f5959q == -1) && rVar.m32613i() == 0) {
            m32754c(mVar);
            return;
        }
        SavedState savedState = this.f5961s;
        if (savedState != null && savedState.m33034a()) {
            this.f5959q = this.f5961s.f5963a;
        }
        m33044n();
        this.f5949c.f5982h = false;
        m33072b();
        View T = m32812T();
        if (!this.f5962t.f5970e || this.f5959q != -1 || this.f5961s != null) {
            this.f5962t.m33030a();
            C0792a aVar = this.f5962t;
            aVar.f5969d = this.f5958p ^ this.f5952f;
            m33081a(mVar, rVar, aVar);
            this.f5962t.f5970e = true;
        } else if (T != null && (this.f5957o.mo31977a(T) >= this.f5957o.mo31971e() || this.f5957o.mo31975b(T) <= this.f5957o.mo31973d())) {
            this.f5962t.m33029a(T, m32746e(T));
        }
        int b = m33065b(rVar);
        if (this.f5949c.f5991q >= 0) {
            i = b;
            b = 0;
        } else {
            i = 0;
        }
        int d = b + this.f5957o.mo31973d();
        int h = i + this.f5957o.mo31966h();
        if (!(!rVar.m32620c() || (i4 = this.f5959q) == -1 || this.f5960r == Integer.MIN_VALUE || (c = mo11873c(i4)) == null)) {
            if (this.f5958p) {
                i5 = (this.f5957o.mo31971e() - this.f5957o.mo31975b(c)) - this.f5960r;
            } else {
                i5 = this.f5960r - (this.f5957o.mo31977a(c) - this.f5957o.mo31973d());
            }
            if (i5 > 0) {
                d += i5;
            } else {
                h -= i5;
            }
        }
        if (this.f5962t.f5969d) {
            if (this.f5958p) {
                i6 = 1;
            }
        } else if (!this.f5958p) {
            i6 = 1;
        }
        mo33080a(mVar, rVar, this.f5962t, i6);
        mo28459a(mVar);
        this.f5949c.f5993s = m33041q();
        this.f5949c.f5990p = rVar.m32620c();
        if (this.f5962t.f5969d) {
            m33069b(this.f5962t);
            C0794c cVar = this.f5949c;
            cVar.f5989o = d;
            m33083a(mVar, cVar, rVar, false);
            i3 = this.f5949c.f5983i;
            int i7 = this.f5949c.f5985k;
            if (this.f5949c.f5984j > 0) {
                h += this.f5949c.f5984j;
            }
            m33087a(this.f5962t);
            C0794c cVar2 = this.f5949c;
            cVar2.f5989o = h;
            cVar2.f5985k += this.f5949c.f5986l;
            m33083a(mVar, this.f5949c, rVar, false);
            i2 = this.f5949c.f5983i;
            if (this.f5949c.f5984j > 0) {
                int i8 = this.f5949c.f5984j;
                m33056h(i7, i3);
                C0794c cVar3 = this.f5949c;
                cVar3.f5989o = i8;
                m33083a(mVar, cVar3, rVar, false);
                i3 = this.f5949c.f5983i;
            }
        } else {
            m33087a(this.f5962t);
            C0794c cVar4 = this.f5949c;
            cVar4.f5989o = h;
            m33083a(mVar, cVar4, rVar, false);
            i2 = this.f5949c.f5983i;
            int i9 = this.f5949c.f5985k;
            if (this.f5949c.f5984j > 0) {
                d += this.f5949c.f5984j;
            }
            m33069b(this.f5962t);
            C0794c cVar5 = this.f5949c;
            cVar5.f5989o = d;
            cVar5.f5985k += this.f5949c.f5986l;
            m33083a(mVar, this.f5949c, rVar, false);
            i3 = this.f5949c.f5983i;
            if (this.f5949c.f5984j > 0) {
                int i10 = this.f5949c.f5984j;
                m33091a(i9, i2);
                C0794c cVar6 = this.f5949c;
                cVar6.f5989o = i10;
                m33083a(mVar, cVar6, rVar, false);
                i2 = this.f5949c.f5983i;
            }
        }
        if (m32825G() > 0) {
            if (this.f5958p ^ this.f5952f) {
                int a = m33088a(i2, mVar, rVar, true);
                int i11 = i3 + a;
                int i12 = i2 + a;
                int b2 = m33070b(i11, mVar, rVar, false);
                i3 = i11 + b2;
                i2 = i12 + b2;
            } else {
                int b3 = m33070b(i3, mVar, rVar, true);
                int i13 = i3 + b3;
                int i14 = i2 + b3;
                int a2 = m33088a(i14, mVar, rVar, false);
                i3 = i13 + a2;
                i2 = i14 + a2;
            }
        }
        m33067b(mVar, rVar, i3, i2);
        if (!rVar.m32620c()) {
            this.f5957o.m31981b();
        } else {
            this.f5962t.m33030a();
        }
        this.f5950d = this.f5952f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11902a(RecyclerView.C0829r rVar) {
        super.mo11902a(rVar);
        this.f5961s = null;
        this.f5959q = -1;
        this.f5960r = Integer.MIN_VALUE;
        this.f5962t.m33030a();
    }

    /* renamed from: b */
    private void m33067b(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, int i, int i2) {
        if (rVar.m32618d() && m32825G() != 0 && !rVar.m32620c() && mo28430d()) {
            List<RecyclerView.AbstractC0832u> c = mVar.m32678c();
            int size = c.size();
            int e = m32746e(m32732j(0));
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                RecyclerView.AbstractC0832u uVar = c.get(i5);
                if (!uVar.m32566s()) {
                    char c2 = 1;
                    if ((uVar.m32580e() < e) != this.f5958p) {
                        c2 = 65535;
                    }
                    if (c2 == 65535) {
                        i3 += this.f5957o.mo31970e(uVar.f6243a);
                    } else {
                        i4 += this.f5957o.mo31970e(uVar.f6243a);
                    }
                }
            }
            this.f5949c.f5992r = c;
            if (i3 > 0) {
                m33056h(m32746e(m33063c()), i);
                C0794c cVar = this.f5949c;
                cVar.f5989o = i3;
                cVar.f5984j = 0;
                cVar.m33024a();
                m33083a(mVar, this.f5949c, rVar, false);
            }
            if (i4 > 0) {
                m33091a(m32746e(m33074ab()), i2);
                C0794c cVar2 = this.f5949c;
                cVar2.f5989o = i4;
                cVar2.f5984j = 0;
                cVar2.m33024a();
                m33083a(mVar, this.f5949c, rVar, false);
            }
            this.f5949c.f5992r = null;
        }
    }

    /* renamed from: a */
    private void m33081a(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, C0792a aVar) {
        if (!m33078a(rVar, aVar) && !m33066b(mVar, rVar, aVar)) {
            aVar.m33027b();
            aVar.f5967b = this.f5952f ? rVar.m32613i() - 1 : 0;
        }
    }

    /* renamed from: b */
    private boolean m33066b(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, C0792a aVar) {
        View view;
        int i;
        boolean z = false;
        if (m32825G() == 0) {
            return false;
        }
        View T = m32812T();
        if (T != null && aVar.m33028a(T, rVar)) {
            aVar.m33029a(T, m32746e(T));
            return true;
        } else if (this.f5950d != this.f5952f) {
            return false;
        } else {
            if (aVar.f5969d) {
                view = m33059f(mVar, rVar);
            } else {
                view = m33057g(mVar, rVar);
            }
            if (view == null) {
                return false;
            }
            aVar.m33026b(view, m32746e(view));
            if (!rVar.m32620c() && mo28430d()) {
                if (this.f5957o.mo31977a(view) >= this.f5957o.mo31971e() || this.f5957o.mo31975b(view) < this.f5957o.mo31973d()) {
                    z = true;
                }
                if (z) {
                    if (aVar.f5969d) {
                        i = this.f5957o.mo31971e();
                    } else {
                        i = this.f5957o.mo31973d();
                    }
                    aVar.f5968c = i;
                }
            }
            return true;
        }
    }

    /* renamed from: a */
    private boolean m33078a(RecyclerView.C0829r rVar, C0792a aVar) {
        int i;
        int i2;
        boolean z = false;
        if (rVar.m32620c() || (i = this.f5959q) == -1) {
            return false;
        }
        if (i < 0 || i >= rVar.m32613i()) {
            this.f5959q = -1;
            this.f5960r = Integer.MIN_VALUE;
            return false;
        }
        aVar.f5967b = this.f5959q;
        SavedState savedState = this.f5961s;
        if (savedState != null && savedState.m33034a()) {
            aVar.f5969d = this.f5961s.f5965c;
            if (aVar.f5969d) {
                aVar.f5968c = this.f5957o.mo31971e() - this.f5961s.f5964b;
            } else {
                aVar.f5968c = this.f5957o.mo31973d() + this.f5961s.f5964b;
            }
            return true;
        } else if (this.f5960r == Integer.MIN_VALUE) {
            View c = mo11873c(this.f5959q);
            if (c == null) {
                if (m32825G() > 0) {
                    if ((this.f5959q < m32746e(m32732j(0))) == this.f5958p) {
                        z = true;
                    }
                    aVar.f5969d = z;
                }
                aVar.m33027b();
            } else if (this.f5957o.mo31970e(c) > this.f5957o.mo31967g()) {
                aVar.m33027b();
                return true;
            } else if (this.f5957o.mo31977a(c) - this.f5957o.mo31973d() < 0) {
                aVar.f5968c = this.f5957o.mo31973d();
                aVar.f5969d = false;
                return true;
            } else if (this.f5957o.mo31971e() - this.f5957o.mo31975b(c) < 0) {
                aVar.f5968c = this.f5957o.mo31971e();
                aVar.f5969d = true;
                return true;
            } else {
                if (aVar.f5969d) {
                    i2 = this.f5957o.mo31975b(c) + this.f5957o.m31979c();
                } else {
                    i2 = this.f5957o.mo31977a(c);
                }
                aVar.f5968c = i2;
            }
            return true;
        } else {
            boolean z2 = this.f5958p;
            aVar.f5969d = z2;
            if (z2) {
                aVar.f5968c = this.f5957o.mo31971e() - this.f5960r;
            } else {
                aVar.f5968c = this.f5957o.mo31973d() + this.f5960r;
            }
            return true;
        }
    }

    /* renamed from: a */
    private int m33088a(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, boolean z) {
        int e;
        int e2 = this.f5957o.mo31971e() - i;
        if (e2 <= 0) {
            return 0;
        }
        int i2 = -m33061c(-e2, mVar, rVar);
        int i3 = i + i2;
        if (!z || (e = this.f5957o.mo31971e() - i3) <= 0) {
            return i2;
        }
        this.f5957o.mo31978a(e);
        return e + i2;
    }

    /* renamed from: b */
    private int m33070b(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, boolean z) {
        int d;
        int d2 = i - this.f5957o.mo31973d();
        if (d2 <= 0) {
            return 0;
        }
        int i2 = -m33061c(d2, mVar, rVar);
        int i3 = i + i2;
        if (!z || (d = i3 - this.f5957o.mo31973d()) <= 0) {
            return i2;
        }
        this.f5957o.mo31978a(-d);
        return i2 - d;
    }

    /* renamed from: a */
    private void m33087a(C0792a aVar) {
        m33091a(aVar.f5967b, aVar.f5968c);
    }

    /* renamed from: a */
    private void m33091a(int i, int i2) {
        this.f5949c.f5984j = this.f5957o.mo31971e() - i2;
        this.f5949c.f5986l = this.f5958p ? -1 : 1;
        C0794c cVar = this.f5949c;
        cVar.f5985k = i;
        cVar.f5987m = 1;
        cVar.f5983i = i2;
        cVar.f5988n = Integer.MIN_VALUE;
    }

    /* renamed from: b */
    private void m33069b(C0792a aVar) {
        m33056h(aVar.f5967b, aVar.f5968c);
    }

    /* renamed from: h */
    private void m33056h(int i, int i2) {
        this.f5949c.f5984j = i2 - this.f5957o.mo31973d();
        C0794c cVar = this.f5949c;
        cVar.f5985k = i;
        cVar.f5986l = this.f5958p ? 1 : -1;
        C0794c cVar2 = this.f5949c;
        cVar2.f5987m = -1;
        cVar2.f5983i = i2;
        cVar2.f5988n = Integer.MIN_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public boolean m33046m() {
        return m32828D() == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public void m33044n() {
        if (this.f5949c == null) {
            this.f5949c = m33043o();
        }
    }

    /* renamed from: o */
    C0794c m33043o() {
        return new C0794c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: e */
    public void mo11864e(int i) {
        this.f5959q = i;
        this.f5960r = Integer.MIN_VALUE;
        SavedState savedState = this.f5961s;
        if (savedState != null) {
            savedState.m33033b();
        }
        m32717y();
    }

    /* renamed from: b */
    public void m33071b(int i, int i2) {
        this.f5959q = i;
        this.f5960r = i2;
        SavedState savedState = this.f5961s;
        if (savedState != null) {
            savedState.m33033b();
        }
        m32717y();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public int mo7754a(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        if (this.f5956n == 1) {
            return 0;
        }
        return m33061c(i, mVar, rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: b */
    public int mo7750b(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        if (this.f5956n == 0) {
            return 0;
        }
        return m33061c(i, mVar, rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: c */
    public int mo11871c(RecyclerView.C0829r rVar) {
        return m33053i(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: d */
    public int mo11866d(RecyclerView.C0829r rVar) {
        return m33053i(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: e */
    public int mo11862e(RecyclerView.C0829r rVar) {
        return m33050j(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: f */
    public int mo11860f(RecyclerView.C0829r rVar) {
        return m33050j(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: g */
    public int mo11858g(RecyclerView.C0829r rVar) {
        return m33048k(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: h */
    public int mo11856h(RecyclerView.C0829r rVar) {
        return m33048k(rVar);
    }

    /* renamed from: i */
    private int m33053i(RecyclerView.C0829r rVar) {
        if (m32825G() == 0) {
            return 0;
        }
        m33044n();
        return ScrollbarHelper.m31954a(rVar, this.f5957o, m33075a(!this.f5953g, true), m33064b(!this.f5953g, true), this, this.f5953g, this.f5958p);
    }

    /* renamed from: j */
    private int m33050j(RecyclerView.C0829r rVar) {
        if (m32825G() == 0) {
            return 0;
        }
        m33044n();
        return ScrollbarHelper.m31955a(rVar, this.f5957o, m33075a(!this.f5953g, true), m33064b(!this.f5953g, true), this, this.f5953g);
    }

    /* renamed from: k */
    private int m33048k(RecyclerView.C0829r rVar) {
        if (m32825G() == 0) {
            return 0;
        }
        m33044n();
        return ScrollbarHelper.m31953b(rVar, this.f5957o, m33075a(!this.f5953g, true), m33064b(!this.f5953g, true), this, this.f5953g);
    }

    /* renamed from: d */
    public void mo11865d(boolean z) {
        this.f5953g = z;
    }

    /* renamed from: p */
    public boolean m33042p() {
        return this.f5953g;
    }

    /* renamed from: a */
    private void m33090a(int i, int i2, boolean z, RecyclerView.C0829r rVar) {
        int i3;
        this.f5949c.f5993s = m33041q();
        this.f5949c.f5989o = m33065b(rVar);
        C0794c cVar = this.f5949c;
        cVar.f5987m = i;
        int i4 = -1;
        if (i == 1) {
            cVar.f5989o += this.f5957o.mo31966h();
            View ab = m33074ab();
            C0794c cVar2 = this.f5949c;
            if (!this.f5958p) {
                i4 = 1;
            }
            cVar2.f5986l = i4;
            this.f5949c.f5985k = m32746e(ab) + this.f5949c.f5986l;
            this.f5949c.f5983i = this.f5957o.mo31975b(ab);
            i3 = this.f5957o.mo31975b(ab) - this.f5957o.mo31971e();
        } else {
            View c = m33063c();
            this.f5949c.f5989o += this.f5957o.mo31973d();
            C0794c cVar3 = this.f5949c;
            if (this.f5958p) {
                i4 = 1;
            }
            cVar3.f5986l = i4;
            this.f5949c.f5985k = m32746e(c) + this.f5949c.f5986l;
            this.f5949c.f5983i = this.f5957o.mo31977a(c);
            i3 = (-this.f5957o.mo31977a(c)) + this.f5957o.mo31973d();
        }
        C0794c cVar4 = this.f5949c;
        cVar4.f5984j = i2;
        if (z) {
            cVar4.f5984j -= i3;
        }
        this.f5949c.f5988n = i3;
    }

    /* renamed from: q */
    boolean m33041q() {
        return this.f5957o.mo31965i() == 0 && this.f5957o.mo31969f() == 0;
    }

    /* renamed from: a */
    void mo33077a(RecyclerView.C0829r rVar, C0794c cVar, RecyclerView.AbstractC0811g.AbstractC0814a aVar) {
        int i = cVar.f5985k;
        if (i >= 0 && i < rVar.m32613i()) {
            aVar.mo32113b(i, Math.max(0, cVar.f5988n));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo32801a(int i, RecyclerView.AbstractC0811g.AbstractC0814a aVar) {
        int i2;
        boolean z;
        SavedState savedState = this.f5961s;
        int i3 = -1;
        if (savedState == null || !savedState.m33034a()) {
            m33072b();
            z = this.f5958p;
            i2 = this.f5959q;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = this.f5961s.f5965c;
            i2 = this.f5961s.f5963a;
        }
        if (!z) {
            i3 = 1;
        }
        for (int i4 = 0; i4 < this.f5948E && i2 >= 0 && i2 < i; i4++) {
            aVar.mo32113b(i2, 0);
            i2 += i3;
        }
    }

    /* renamed from: f */
    public void m33060f(int i) {
        this.f5948E = i;
    }

    /* renamed from: r */
    public int m33040r() {
        return this.f5948E;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo32556a(int i, int i2, RecyclerView.C0829r rVar, RecyclerView.AbstractC0811g.AbstractC0814a aVar) {
        if (this.f5956n != 0) {
            i = i2;
        }
        if (m32825G() != 0 && i != 0) {
            m33044n();
            m33090a(i > 0 ? 1 : -1, Math.abs(i), true, rVar);
            mo33077a(rVar, this.f5949c, aVar);
        }
    }

    /* renamed from: c */
    int m33061c(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        if (m32825G() == 0 || i == 0) {
            return 0;
        }
        this.f5949c.f5982h = true;
        m33044n();
        int i2 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        m33090a(i2, abs, true, rVar);
        int a = this.f5949c.f5988n + m33083a(mVar, this.f5949c, rVar, false);
        if (a < 0) {
            return 0;
        }
        if (abs > a) {
            i = i2 * a;
        }
        this.f5957o.mo31978a(-i);
        this.f5949c.f5991q = i;
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo32535a(String str) {
        if (this.f5961s == null) {
            super.mo32535a(str);
        }
    }

    /* renamed from: a */
    private void m33085a(RecyclerView.C0822m mVar, int i, int i2) {
        if (i != i2) {
            if (i2 > i) {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    m32771b(i3, mVar);
                }
                return;
            }
            while (i > i2) {
                m32771b(i, mVar);
                i--;
            }
        }
    }

    /* renamed from: a */
    private void m33086a(RecyclerView.C0822m mVar, int i) {
        if (i >= 0) {
            int G = m32825G();
            if (this.f5958p) {
                int i2 = G - 1;
                for (int i3 = i2; i3 >= 0; i3--) {
                    View j = m32732j(i3);
                    if (this.f5957o.mo31975b(j) > i || this.f5957o.mo31974c(j) > i) {
                        m33085a(mVar, i2, i3);
                        return;
                    }
                }
                return;
            }
            for (int i4 = 0; i4 < G; i4++) {
                View j2 = m32732j(i4);
                if (this.f5957o.mo31975b(j2) > i || this.f5957o.mo31974c(j2) > i) {
                    m33085a(mVar, 0, i4);
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    private void m33068b(RecyclerView.C0822m mVar, int i) {
        int G = m32825G();
        if (i >= 0) {
            int f = this.f5957o.mo31969f() - i;
            if (this.f5958p) {
                for (int i2 = 0; i2 < G; i2++) {
                    View j = m32732j(i2);
                    if (this.f5957o.mo31977a(j) < f || this.f5957o.mo31972d(j) < f) {
                        m33085a(mVar, 0, i2);
                        return;
                    }
                }
                return;
            }
            int i3 = G - 1;
            for (int i4 = i3; i4 >= 0; i4--) {
                View j2 = m32732j(i4);
                if (this.f5957o.mo31977a(j2) < f || this.f5957o.mo31972d(j2) < f) {
                    m33085a(mVar, i3, i4);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    private void m33084a(RecyclerView.C0822m mVar, C0794c cVar) {
        if (cVar.f5982h && !cVar.f5993s) {
            if (cVar.f5987m == -1) {
                m33068b(mVar, cVar.f5988n);
            } else {
                m33086a(mVar, cVar.f5988n);
            }
        }
    }

    /* renamed from: a */
    int m33083a(RecyclerView.C0822m mVar, C0794c cVar, RecyclerView.C0829r rVar, boolean z) {
        int i = cVar.f5984j;
        if (cVar.f5988n != Integer.MIN_VALUE) {
            if (cVar.f5984j < 0) {
                cVar.f5988n += cVar.f5984j;
            }
            m33084a(mVar, cVar);
        }
        int i2 = cVar.f5984j + cVar.f5989o;
        C0793b bVar = this.f5955i;
        while (true) {
            if ((!cVar.f5993s && i2 <= 0) || !cVar.m33021a(rVar)) {
                break;
            }
            bVar.m33025a();
            mo33079a(mVar, rVar, cVar, bVar);
            if (!bVar.f5972b) {
                cVar.f5983i += bVar.f5971a * cVar.f5987m;
                if (!bVar.f5973c || this.f5949c.f5992r != null || !rVar.m32620c()) {
                    cVar.f5984j -= bVar.f5971a;
                    i2 -= bVar.f5971a;
                }
                if (cVar.f5988n != Integer.MIN_VALUE) {
                    cVar.f5988n += bVar.f5971a;
                    if (cVar.f5984j < 0) {
                        cVar.f5988n += cVar.f5984j;
                    }
                    m33084a(mVar, cVar);
                }
                if (z && bVar.f5974d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - cVar.f5984j;
    }

    /* renamed from: a */
    void mo33079a(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar, C0794c cVar, C0793b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        View a = cVar.m33022a(mVar);
        if (a == null) {
            bVar.f5972b = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) a.getLayoutParams();
        if (cVar.f5992r == null) {
            if (this.f5958p == (cVar.f5987m == -1)) {
                m32756c(a);
            } else {
                m32769b(a, 0);
            }
        } else {
            if (this.f5958p == (cVar.f5987m == -1)) {
                m32770b(a);
            } else {
                m32797a(a, 0);
            }
        }
        m32768b(a, 0, 0);
        bVar.f5971a = this.f5957o.mo31970e(a);
        if (this.f5956n == 1) {
            if (m33046m()) {
                i5 = m32822J() - m32818N();
                i4 = i5 - this.f5957o.mo31968f(a);
            } else {
                i4 = m32820L();
                i5 = this.f5957o.mo31968f(a) + i4;
            }
            if (cVar.f5987m == -1) {
                int i6 = cVar.f5983i;
                i3 = cVar.f5983i - bVar.f5971a;
                i2 = i5;
                i = i6;
            } else {
                int i7 = cVar.f5983i;
                i = cVar.f5983i + bVar.f5971a;
                i2 = i5;
                i3 = i7;
            }
        } else {
            int M = m32819M();
            int f = this.f5957o.mo31968f(a) + M;
            if (cVar.f5987m == -1) {
                int i8 = cVar.f5983i;
                i4 = cVar.f5983i - bVar.f5971a;
                i3 = M;
                i2 = i8;
                i = f;
            } else {
                int i9 = cVar.f5983i;
                i2 = cVar.f5983i + bVar.f5971a;
                i3 = M;
                i = f;
                i4 = i9;
            }
        }
        m32767b(a, i4, i3, i2, i);
        if (layoutParams.m32852e() || layoutParams.m32851f()) {
            bVar.f5973c = true;
        }
        bVar.f5974d = a.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: s */
    boolean mo32722s() {
        return (m32823I() == 1073741824 || m32824H() == 1073741824 || !m32773aa()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m33058g(int i) {
        if (i == 17) {
            return this.f5956n == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.f5956n == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 66) {
            return this.f5956n == 0 ? 1 : Integer.MIN_VALUE;
        }
        if (i == 130) {
            return this.f5956n == 1 ? 1 : Integer.MIN_VALUE;
        }
        switch (i) {
            case 1:
                return (this.f5956n != 1 && m33046m()) ? 1 : -1;
            case 2:
                return (this.f5956n != 1 && m33046m()) ? -1 : 1;
            default:
                return Integer.MIN_VALUE;
        }
    }

    /* renamed from: c */
    private View m33063c() {
        return m32732j(this.f5958p ? m32825G() - 1 : 0);
    }

    /* renamed from: ab */
    private View m33074ab() {
        return m32732j(this.f5958p ? 0 : m32825G() - 1);
    }

    /* renamed from: a */
    private View m33075a(boolean z, boolean z2) {
        if (this.f5958p) {
            return m33089a(m32825G() - 1, -1, z, z2);
        }
        return m33089a(0, m32825G(), z, z2);
    }

    /* renamed from: b */
    private View m33064b(boolean z, boolean z2) {
        if (this.f5958p) {
            return m33089a(0, m32825G(), z, z2);
        }
        return m33089a(m32825G() - 1, -1, z, z2);
    }

    /* renamed from: f */
    private View m33059f(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        return this.f5958p ? m33055h(mVar, rVar) : m33054i(mVar, rVar);
    }

    /* renamed from: g */
    private View m33057g(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        return this.f5958p ? m33054i(mVar, rVar) : m33055h(mVar, rVar);
    }

    /* renamed from: h */
    private View m33055h(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        return mo33082a(mVar, rVar, 0, m32825G(), rVar.m32613i());
    }

    /* renamed from: i */
    private View m33054i(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        return mo33082a(mVar, rVar, m32825G() - 1, -1, rVar.m32613i());
    }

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
            if (e2 >= 0 && e2 < i3) {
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

    /* renamed from: j */
    private View m33051j(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        return this.f5958p ? m33047l(mVar, rVar) : m33045m(mVar, rVar);
    }

    /* renamed from: k */
    private View m33049k(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        return this.f5958p ? m33045m(mVar, rVar) : m33047l(mVar, rVar);
    }

    /* renamed from: l */
    private View m33047l(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        return m33062c(0, m32825G());
    }

    /* renamed from: m */
    private View m33045m(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        return m33062c(m32825G() - 1, -1);
    }

    /* renamed from: t */
    public int m33039t() {
        View a = m33089a(0, m32825G(), false, true);
        if (a == null) {
            return -1;
        }
        return m32746e(a);
    }

    /* renamed from: u */
    public int m33038u() {
        View a = m33089a(0, m32825G(), true, false);
        if (a == null) {
            return -1;
        }
        return m32746e(a);
    }

    /* renamed from: v */
    public int m33037v() {
        View a = m33089a(m32825G() - 1, -1, false, true);
        if (a == null) {
            return -1;
        }
        return m32746e(a);
    }

    /* renamed from: w */
    public int m33036w() {
        View a = m33089a(m32825G() - 1, -1, true, false);
        if (a == null) {
            return -1;
        }
        return m32746e(a);
    }

    /* renamed from: a */
    View m33089a(int i, int i2, boolean z, boolean z2) {
        m33044n();
        int i3 = 320;
        int i4 = z ? 24579 : 320;
        if (!z2) {
            i3 = 0;
        }
        if (this.f5956n == 0) {
            return this.f6149w.m32420a(i, i2, i4, i3);
        }
        return this.f6150x.m32420a(i, i2, i4, i3);
    }

    /* renamed from: c */
    View m33062c(int i, int i2) {
        int i3;
        int i4;
        m33044n();
        if ((i2 > i ? (char) 1 : i2 < i ? (char) 65535 : (char) 0) == 0) {
            return m32732j(i);
        }
        if (this.f5957o.mo31977a(m32732j(i)) < this.f5957o.mo31973d()) {
            i4 = 16644;
            i3 = 16388;
        } else {
            i4 = 4161;
            i3 = FragmentTransaction.f5137L;
        }
        if (this.f5956n == 0) {
            return this.f6149w.m32420a(i, i2, i4, i3);
        }
        return this.f6150x.m32420a(i, i2, i4, i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public View mo11906a(View view, int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        int g;
        View view2;
        View view3;
        m33072b();
        if (m32825G() == 0 || (g = m33058g(i)) == Integer.MIN_VALUE) {
            return null;
        }
        m33044n();
        m33044n();
        m33090a(g, (int) (this.f5957o.mo31967g() * f5943b), false, rVar);
        C0794c cVar = this.f5949c;
        cVar.f5988n = Integer.MIN_VALUE;
        cVar.f5982h = false;
        m33083a(mVar, cVar, rVar, true);
        if (g == -1) {
            view2 = m33049k(mVar, rVar);
        } else {
            view2 = m33051j(mVar, rVar);
        }
        if (g == -1) {
            view3 = m33063c();
        } else {
            view3 = m33074ab();
        }
        if (!view3.hasFocusable()) {
            return view2;
        }
        if (view2 == null) {
            return null;
        }
        return view3;
    }

    /* renamed from: ac */
    private void m33073ac() {
        Log.d(f5942a, "internal representation of views on the screen");
        for (int i = 0; i < m32825G(); i++) {
            View j = m32732j(i);
            Log.d(f5942a, "item " + m32746e(j) + ", coord:" + this.f5957o.mo31977a(j));
        }
        Log.d(f5942a, "==============");
    }

    /* renamed from: x */
    void m33035x() {
        Log.d(f5942a, "validating child count " + m32825G());
        if (m32825G() >= 1) {
            boolean z = false;
            int e = m32746e(m32732j(0));
            int a = this.f5957o.mo31977a(m32732j(0));
            if (this.f5958p) {
                for (int i = 1; i < m32825G(); i++) {
                    View j = m32732j(i);
                    int e2 = m32746e(j);
                    int a2 = this.f5957o.mo31977a(j);
                    if (e2 < e) {
                        m33073ac();
                        StringBuilder sb = new StringBuilder();
                        sb.append("detected invalid position. loc invalid? ");
                        if (a2 < a) {
                            z = true;
                        }
                        sb.append(z);
                        throw new RuntimeException(sb.toString());
                    } else if (a2 > a) {
                        m33073ac();
                        throw new RuntimeException("detected invalid location");
                    }
                }
                return;
            }
            for (int i2 = 1; i2 < m32825G(); i2++) {
                View j2 = m32732j(i2);
                int e3 = m32746e(j2);
                int a3 = this.f5957o.mo31977a(j2);
                if (e3 < e) {
                    m33073ac();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("detected invalid position. loc invalid? ");
                    if (a3 < a) {
                        z = true;
                    }
                    sb2.append(z);
                    throw new RuntimeException(sb2.toString());
                } else if (a3 < a) {
                    m33073ac();
                    throw new RuntimeException("detected invalid location");
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: d */
    public boolean mo28430d() {
        return this.f5961s == null && this.f5950d == this.f5952f;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.AbstractC0898e
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void mo32042a(@NonNull View view, @NonNull View view2, int i, int i2) {
        mo32535a("Cannot drop a view during a scroll or layout calculation");
        m33044n();
        m33072b();
        int e = m32746e(view);
        int e2 = m32746e(view2);
        char c = e < e2 ? (char) 1 : (char) 65535;
        if (this.f5958p) {
            if (c == 1) {
                m33071b(e2, this.f5957o.mo31971e() - (this.f5957o.mo31977a(view2) + this.f5957o.mo31970e(view)));
            } else {
                m33071b(e2, this.f5957o.mo31971e() - this.f5957o.mo31975b(view2));
            }
        } else if (c == 65535) {
            m33071b(e2, this.f5957o.mo31977a(view2));
        } else {
            m33071b(e2, this.f5957o.mo31975b(view2) - this.f5957o.mo31970e(view));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$c */
    /* loaded from: classes.dex */
    public static class C0794c {

        /* renamed from: a */
        static final String f5975a = "LLM#LayoutState";

        /* renamed from: b */
        static final int f5976b = -1;

        /* renamed from: c */
        static final int f5977c = 1;

        /* renamed from: d */
        static final int f5978d = Integer.MIN_VALUE;

        /* renamed from: e */
        static final int f5979e = -1;

        /* renamed from: f */
        static final int f5980f = 1;

        /* renamed from: g */
        static final int f5981g = Integer.MIN_VALUE;

        /* renamed from: i */
        int f5983i;

        /* renamed from: j */
        int f5984j;

        /* renamed from: k */
        int f5985k;

        /* renamed from: l */
        int f5986l;

        /* renamed from: m */
        int f5987m;

        /* renamed from: n */
        int f5988n;

        /* renamed from: q */
        int f5991q;

        /* renamed from: s */
        boolean f5993s;

        /* renamed from: h */
        boolean f5982h = true;

        /* renamed from: o */
        int f5989o = 0;

        /* renamed from: p */
        boolean f5990p = false;

        /* renamed from: r */
        List<RecyclerView.AbstractC0832u> f5992r = null;

        C0794c() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public boolean m33021a(RecyclerView.C0829r rVar) {
            int i = this.f5985k;
            return i >= 0 && i < rVar.m32613i();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public View m33022a(RecyclerView.C0822m mVar) {
            if (this.f5992r != null) {
                return m33018c();
            }
            View c = mVar.m32677c(this.f5985k);
            this.f5985k += this.f5986l;
            return c;
        }

        /* renamed from: c */
        private View m33018c() {
            int size = this.f5992r.size();
            for (int i = 0; i < size; i++) {
                View view = this.f5992r.get(i).f6243a;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (!layoutParams.m32852e() && this.f5985k == layoutParams.m32849h()) {
                    m33023a(view);
                    return view;
                }
            }
            return null;
        }

        /* renamed from: a */
        public void m33024a() {
            m33023a((View) null);
        }

        /* renamed from: a */
        public void m33023a(View view) {
            View b = m33019b(view);
            if (b == null) {
                this.f5985k = -1;
            } else {
                this.f5985k = ((RecyclerView.LayoutParams) b.getLayoutParams()).m32849h();
            }
        }

        /* renamed from: b */
        public View m33019b(View view) {
            int h;
            int size = this.f5992r.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.f5992r.get(i2).f6243a;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
                if (view3 != view && !layoutParams.m32852e() && (h = (layoutParams.m32849h() - this.f5985k) * this.f5986l) >= 0 && h < i) {
                    if (h == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i = h;
                }
            }
            return view2;
        }

        /* renamed from: b */
        void m33020b() {
            Log.d(f5975a, "avail:" + this.f5984j + ", ind:" + this.f5985k + ", dir:" + this.f5986l + ", offset:" + this.f5983i + ", layoutDir:" + this.f5987m);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.recyclerview.widget.LinearLayoutManager.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        int f5963a;

        /* renamed from: b */
        int f5964b;

        /* renamed from: c */
        boolean f5965c;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f5963a = parcel.readInt();
            this.f5964b = parcel.readInt();
            this.f5965c = parcel.readInt() != 1 ? false : true;
        }

        public SavedState(SavedState savedState) {
            this.f5963a = savedState.f5963a;
            this.f5964b = savedState.f5964b;
            this.f5965c = savedState.f5965c;
        }

        /* renamed from: a */
        boolean m33034a() {
            return this.f5963a >= 0;
        }

        /* renamed from: b */
        void m33033b() {
            this.f5963a = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f5963a);
            parcel.writeInt(this.f5964b);
            parcel.writeInt(this.f5965c ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$a */
    /* loaded from: classes.dex */
    public static class C0792a {

        /* renamed from: a */
        OrientationHelper f5966a;

        /* renamed from: b */
        int f5967b;

        /* renamed from: c */
        int f5968c;

        /* renamed from: d */
        boolean f5969d;

        /* renamed from: e */
        boolean f5970e;

        C0792a() {
            m33030a();
        }

        /* renamed from: a */
        void m33030a() {
            this.f5967b = -1;
            this.f5968c = Integer.MIN_VALUE;
            this.f5969d = false;
            this.f5970e = false;
        }

        /* renamed from: b */
        void m33027b() {
            int i;
            if (this.f5969d) {
                i = this.f5966a.mo31971e();
            } else {
                i = this.f5966a.mo31973d();
            }
            this.f5968c = i;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f5967b + ", mCoordinate=" + this.f5968c + ", mLayoutFromEnd=" + this.f5969d + ", mValid=" + this.f5970e + '}';
        }

        /* renamed from: a */
        boolean m33028a(View view, RecyclerView.C0829r rVar) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return !layoutParams.m32852e() && layoutParams.m32849h() >= 0 && layoutParams.m32849h() < rVar.m32613i();
        }

        /* renamed from: a */
        public void m33029a(View view, int i) {
            int c = this.f5966a.m31979c();
            if (c >= 0) {
                m33026b(view, i);
                return;
            }
            this.f5967b = i;
            if (this.f5969d) {
                int e = (this.f5966a.mo31971e() - c) - this.f5966a.mo31975b(view);
                this.f5968c = this.f5966a.mo31971e() - e;
                if (e > 0) {
                    int e2 = this.f5968c - this.f5966a.mo31970e(view);
                    int d = this.f5966a.mo31973d();
                    int min = e2 - (d + Math.min(this.f5966a.mo31977a(view) - d, 0));
                    if (min < 0) {
                        this.f5968c += Math.min(e, -min);
                        return;
                    }
                    return;
                }
                return;
            }
            int a = this.f5966a.mo31977a(view);
            int d2 = a - this.f5966a.mo31973d();
            this.f5968c = a;
            if (d2 > 0) {
                int e3 = (this.f5966a.mo31971e() - Math.min(0, (this.f5966a.mo31971e() - c) - this.f5966a.mo31975b(view))) - (a + this.f5966a.mo31970e(view));
                if (e3 < 0) {
                    this.f5968c -= Math.min(d2, -e3);
                }
            }
        }

        /* renamed from: b */
        public void m33026b(View view, int i) {
            if (this.f5969d) {
                this.f5968c = this.f5966a.mo31975b(view) + this.f5966a.m31979c();
            } else {
                this.f5968c = this.f5966a.mo31977a(view);
            }
            this.f5967b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$b */
    /* loaded from: classes.dex */
    public static class C0793b {

        /* renamed from: a */
        public int f5971a;

        /* renamed from: b */
        public boolean f5972b;

        /* renamed from: c */
        public boolean f5973c;

        /* renamed from: d */
        public boolean f5974d;

        protected C0793b() {
        }

        /* renamed from: a */
        void m33025a() {
            this.f5971a = 0;
            this.f5972b = false;
            this.f5973c = false;
            this.f5974d = false;
        }
    }
}
